package develop.model.test;

import develop.model.*;
import org.junit.jupiter.api.Test;
import develop.model.timetable.Timetable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimetableTest {
    @Test
    public void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession trainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(trainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySessions.size());

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySessions.size());

        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        assertEquals(2, thursdaySessions.size());

        assertEquals(new TimeOfDay(13, 0), thursdaySessions.get(0).getTimeOfDay());
        assertEquals(new TimeOfDay(20, 0), thursdaySessions.get(1).getTimeOfDay());

        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    public void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> sessionMonday13 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        assertEquals(1, sessionMonday13.size());

        assertEquals(singleTrainingSession, sessionMonday13.getFirst());

        List<TrainingSession> sessionMonday14 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));

        assertTrue(sessionMonday14.isEmpty());
    }

    @Test
    public void testSeveralTrainingSessionsAtSameTime() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group groupChild = new Group(
                "Акробатика дети",
                Age.CHILD,
                60
        );

        Group groupAdult = new Group(
                "Акробатика взрослые",
                Age.ADULT,
                90
        );

        TrainingSession childTraining =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0)
                );

        TrainingSession adultTraining =
                new TrainingSession(
                        groupAdult,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0)
                );

        timetable.addNewTrainingSession(childTraining);
        timetable.addNewTrainingSession(adultTraining);

        List<TrainingSession> sessions = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY,
                new TimeOfDay(18, 0)
        );
        assertEquals(2, sessions.size());
        assertEquals(childTraining, sessions.getFirst());
        assertEquals(adultTraining, sessions.get(1));
    }

    @Test
    public void testTrainingSessionsSortedByTime() {
        Timetable timetable = new Timetable();
        Group group =
                new Group(
                        "Акробатика",
                        Age.CHILD,
                        60
                );
        Coach coach =
                new Coach(
                        "Иванов",
                        "Иван",
                        "Иванович"
                );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(20, 0)
                )
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(15, 0)
                )
        );

        List<TrainingSession> sessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(10, sessions.getFirst().getTimeOfDay().getHours());
        assertEquals(15, sessions.get(1).getTimeOfDay().getHours());
        assertEquals(20, sessions.get(2).getTimeOfDay().getHours());
    }

    @Test
    public void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDay(
                        DayOfWeek.MONDAY
                );

        assertNotNull(sessions);
        assertTrue(sessions.isEmpty());
    }

    @Test
    void testGetTrainingByTimeWrongDay() {

        Timetable timetable = new Timetable();


        Group group =
                new Group(
                        "Акробатика",
                        Age.CHILD,
                        60
                );


        Coach coach =
                new Coach(
                        "Петров",
                        "Петр",
                        "Петрович"
                );


        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                )
        );


        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(13, 0)
                );


        assertTrue(sessions.isEmpty());

    }

    @Test
    public void shouldReturnOneTrainingForCoach() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group group = new Group(
                "Акробатика для детей",
                Age.CHILD,
                60
        );

        TrainingSession trainingSession =
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );
        timetable.addNewTrainingSession(trainingSession);

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        assertEquals(1, result.size());
        assertEquals(coach, result.getFirst().getCoach());
        assertEquals(1, result.getFirst().getCount());
    }

    @Test
    public void shouldCountTrainingsAndSortCoachesByCount() {
        Timetable timetable = new Timetable();
        Coach coach1 = new Coach(
                "Иванов",
                "Иван",
                "Иванович"
        );

        Coach coach2 = new Coach(
                "Петров",
                "Пётр",
                "Петрович"
        );

        Coach coach3 = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group group = new Group(
                "Акробатика",
                Age.ADULT,
                60
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach1,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach2,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(11, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach2,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(12, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach3,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach3,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(14, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach3,
                        DayOfWeek.WEDNESDAY,
                        new TimeOfDay(15, 0)
                )
        );

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(3, result.size());

        assertEquals(coach3, result.getFirst().getCoach());
        assertEquals(3, result.getFirst().getCount());

        assertEquals(coach2, result.get(1).getCoach());
        assertEquals(2, result.get(1).getCount());

        assertEquals(coach1, result.get(2).getCoach());
        assertEquals(1, result.get(2).getCount());
    }

    @Test
    public void shouldCountSeveralTrainingsForSameCoach() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );
        Group group = new Group(
                "Акробатика",
                Age.ADULT,
                60
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(12, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.WEDNESDAY,
                        new TimeOfDay(18, 0)
                )
        );

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        assertEquals(1, result.size());
        assertEquals(coach, result.getFirst().getCoach());
        assertEquals(3, result.getFirst().getCount());

    }

    @Test
    void shouldReturnEmptyListWhenTimetableIsEmpty() {

        Timetable timetable = new Timetable();

        List<CounterOfTrainings> result =
                timetable.getCountByCoaches();

        assertTrue(result.isEmpty());
    }
}
