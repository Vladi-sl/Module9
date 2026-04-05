import java.util.ArrayList;
import java.util.List;

class TV {
    public void on() {
        System.out.println("Телевизор включен");
    }

    public void off() {
        System.out.println("Телевизор выключен");
    }

    public void setChannel(int channel) {
        System.out.println("Выбран канал: " + channel);
    }
}

class AudioSystem {
    public void on() {
        System.out.println("Аудиосистема включена");
    }

    public void off() {
        System.out.println("Аудиосистема выключена");
    }

    public void setVolume(int volume) {
        System.out.println("Громкость: " + volume);
    }
}

class DVDPlayer {
    public void play() {
        System.out.println("DVD воспроизводится");
    }

    public void pause() {
        System.out.println("DVD на паузе");
    }

    public void stop() {
        System.out.println("DVD остановлен");
    }
}

class GameConsole {
    public void on() {
        System.out.println("Игровая консоль включена");
    }

    public void startGame() {
        System.out.println("Игра запущена");
    }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    public void watchMovie() {
        System.out.println("Просмотр фильма");
        tv.on();
        audio.on();
        audio.setVolume(20);
        dvd.play();
    }

    public void playGame() {
        System.out.println("Запуск игры");
        tv.on();
        console.on();
        console.startGame();
    }

    public void listenMusic() {
        System.out.println("Прослушивание музыки");
        tv.on();
        audio.on();
        audio.setVolume(15);
    }

    public void setVolume(int volume) {
        audio.setVolume(volume);
    }

    public void shutdown() {
        System.out.println("Выключение системы");
        dvd.stop();
        audio.off();
        tv.off();
    }
}

abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public abstract void display();

    public abstract int getSize();
}

class MyFile extends FileSystemComponent {
    private int size;

    public MyFile(String name, int size) {
        super(name);
        this.size = size;
    }

    public void display() {
        System.out.println("Файл: " + name + " (" + size + " KB)");
    }

    public int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        } else {
            System.out.println("Компонент уже существует");
        }
    }

    public void remove(FileSystemComponent component) {
        if (components.contains(component)) {
            components.remove(component);
        } else {
            System.out.println("Компонент не найден");
        }
    }

    public void display() {
        System.out.println("Папка: " + name);

        for (FileSystemComponent component : components) {
            component.display();
        }
    }

    public int getSize() {
        int total = 0;

        for (FileSystemComponent component : components) {
            total += component.getSize();
        }

        return total;
    }
}

public class hw {
    public static void main(String[] args) {

        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.playGame();
        home.listenMusic();
        home.setVolume(25);
        home.shutdown();

        System.out.println("\nФайловая система");

        Directory root = new Directory("Главная папка");

        MyFile file1 = new MyFile("Документ.txt", 200);
        MyFile file2 = new MyFile("Фото.jpg", 300);

        Directory subFolder = new Directory("Подпапка");
        MyFile file3 = new MyFile("Видео.mp4", 400);

        subFolder.add(file3);

        root.add(file1);
        root.add(file2);
        root.add(subFolder);

        root.display();

        System.out.println("Общий размер: " + root.getSize() + " KB");
    }
}