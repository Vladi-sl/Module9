import java.util.ArrayList;
import java.util.List;

class RoomBookingSystem {
    public void bookRoom() {
        System.out.println("Номер забронирован");
    }

    public void cancelRoom() {
        System.out.println("Бронирование номера отменено");
    }

    public void checkAvailability() {
        System.out.println("Номер доступен");
    }
}

class RestaurantSystem {
    public void bookTable() {
        System.out.println("Столик забронирован");
    }

    public void orderFood() {
        System.out.println("Еда заказана");
    }
}

class EventManagementSystem {
    public void bookHall() {
        System.out.println("Конференц-зал забронирован");
    }

    public void orderEquipment() {
        System.out.println("Оборудование заказано");
    }
}

class CleaningService {
    public void scheduleCleaning() {
        System.out.println("Уборка запланирована");
    }

    public void cleanRoom() {
        System.out.println("Уборка выполнена");
    }
}

class TaxiService {
    public void callTaxi() {
        System.out.println("Такси вызвано");
    }
}

class HotelFacade {
    private RoomBookingSystem room;
    private RestaurantSystem restaurant;
    private EventManagementSystem event;
    private CleaningService cleaning;
    private TaxiService taxi;

    public HotelFacade(RoomBookingSystem room, RestaurantSystem restaurant,
                       EventManagementSystem event, CleaningService cleaning,
                       TaxiService taxi) {
        this.room = room;
        this.restaurant = restaurant;
        this.event = event;
        this.cleaning = cleaning;
        this.taxi = taxi;
    }

    public void bookRoomWithServices() {
        System.out.println("Бронирование номера");
        room.bookRoom();
        restaurant.orderFood();
        cleaning.scheduleCleaning();
    }

    public void organizeEvent() {
        System.out.println("Организация мероприятия");
        event.bookHall();
        event.orderEquipment();
        room.bookRoom();
    }

    public void restaurantWithTaxi() {
        System.out.println("Ресторан + такси");
        restaurant.bookTable();
        taxi.callTaxi();
    }

    public void cancelBooking() {
        room.cancelRoom();
    }

    public void requestCleaning() {
        cleaning.cleanRoom();
    }
}

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void display();

    public abstract int getBudget();

    public abstract int getEmployeeCount();
}

class Employee extends OrganizationComponent {
    private String position;
    private int salary;

    public Employee(String name, String position, int salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void display() {
        System.out.println("Сотрудник: " + name + ", " + position + ", зарплата: " + salary);
    }

    public int getBudget() {
        return salary;
    }

    public int getEmployeeCount() {
        return 1;
    }
}

class Contractor extends OrganizationComponent {
    private String position;
    private int payment;

    public Contractor(String name, String position, int payment) {
        super(name);
        this.position = position;
        this.payment = payment;
    }

    public void display() {
        System.out.println("Контрактор: " + name + ", " + position + ", оплата: " + payment);
    }

    public int getBudget() {
        return 0;
    }

    public int getEmployeeCount() {
        return 1;
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    public void add(OrganizationComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        }
    }

    public void remove(OrganizationComponent component) {
        components.remove(component);
    }

    public void display() {
        System.out.println("\nОтдел: " + name);
        for (OrganizationComponent component : components) {
            component.display();
        }
    }

    public int getBudget() {
        int total = 0;
        for (OrganizationComponent component : components) {
            total += component.getBudget();
        }
        return total;
    }

    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent component : components) {
            count += component.getEmployeeCount();
        }
        return count;
    }

    public void findEmployee(String employeeName) {
        for (OrganizationComponent component : components) {
            if (component.name.equals(employeeName)) {
                component.display();
            }
        }
    }
}

public class practic {
    public static void main(String[] args) {

        RoomBookingSystem room = new RoomBookingSystem();
        RestaurantSystem restaurant = new RestaurantSystem();
        EventManagementSystem event = new EventManagementSystem();
        CleaningService cleaning = new CleaningService();
        TaxiService taxi = new TaxiService();

        HotelFacade hotel = new HotelFacade(room, restaurant, event, cleaning, taxi);

        hotel.bookRoomWithServices();
        hotel.organizeEvent();
        hotel.restaurantWithTaxi();
        hotel.cancelBooking();
        hotel.requestCleaning();

        Department mainDept = new Department("Главный отдел");

        Employee emp1 = new Employee("Марина", "HR", 200000);
        Employee emp2 = new Employee("Гена", "Разработчик", 200000);

        Contractor contractor = new Contractor("Юлий", "Конь Царя", 500000);

        Department subDept = new Department("IT отдел");
        Employee emp3 = new Employee("Лютик", "Менеджер", 100000);

        subDept.add(emp3);

        mainDept.add(emp1);
        mainDept.add(emp2);
        mainDept.add(contractor);
        mainDept.add(subDept);

        mainDept.display();

        System.out.println("\nОбщий бюджет: " + mainDept.getBudget());
        System.out.println("Количество сотрудников: " + mainDept.getEmployeeCount());

        System.out.println("\nПоиск сотрудника:");
        mainDept.findEmployee("Юлий");

        emp2.setSalary(270000);

        System.out.println("\nБюджет после изменения зарплаты: " + mainDept.getBudget());
    }
}