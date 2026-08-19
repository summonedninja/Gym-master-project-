import develop.model.*;
import develop.model.timetable.Timetable;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession trainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(trainingSession);

        List<TrainingSession> sessionsMonday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        for (TrainingSession session : sessionsMonday) {
            System.out.println(session);
        }
    }
}