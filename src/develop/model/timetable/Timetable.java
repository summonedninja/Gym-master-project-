package develop.model.timetable;

import develop.model.*;

import java.util.*;

public class Timetable {
    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();

        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);

        if (daySchedule == null) {
            daySchedule = new TreeMap<>();
            timetable.put(dayOfWeek, daySchedule);
        }

        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        List<TrainingSession> trainingSessions = daySchedule.get(timeOfDay);

        if (trainingSessions == null) {
            trainingSessions = new ArrayList<>();
            daySchedule.put(timeOfDay, trainingSessions);
        }
        trainingSessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);

        if (daySchedule == null) {
            return List.of();
        }

        List<TrainingSession> result = new ArrayList<>();

        for (TimeOfDay session : daySchedule.navigableKeySet()) {
            List<TrainingSession> sessions = daySchedule.get(session);
            result.addAll(sessions);
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);

        if (daySchedule == null) {
            return List.of();
        }

        return daySchedule.getOrDefault(timeOfDay, List.of());
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counters = new HashMap<>();

        for (Map<TimeOfDay, List<TrainingSession>> daySchedule : timetable.values()) {
            for (List<TrainingSession> sessions : daySchedule.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    if (counters.containsKey(coach)) {
                        int counter = counters.get(coach);
                        counters.put(coach, counter + 1);
                    } else {
                        counters.put(coach, 1);
                    }
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : counters.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }
        result.sort(new Comparator<CounterOfTrainings>() {

            @Override
            public int compare(CounterOfTrainings first, CounterOfTrainings second) {
                return Integer.compare(second.getCount(), first.getCount());
            }
        });
        return result;
    }
}
