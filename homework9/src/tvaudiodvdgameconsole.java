class TV {
    public void on() {
        System.out.println("телевизор включен");
    }

    public void off() {
        System.out.println("телевизор выключен");
    }

    public void setChannel(int ch) {
        System.out.println("настроен канал №" + ch);
    }
}

class AudioSystem {
    private int volume = 10;

    public void on() {
        System.out.println("аудиосистема включена");
    }

    public void off() {
        System.out.println("аудиосистема выключена");
    }

    public void setVolume(int v) {
        volume = v;
        System.out.println("громкость установлена на " + v);
    }
}

class DVDPlayer {
    public void on() {
        System.out.println("dvd-проигрыватель включен");
    }

    public void play() {
        System.out.println("запущено воспроизведение фильма");
    }

    public void pause() {
        System.out.println("фильм поставлен на паузу");
    }

    public void stop() {
        System.out.println("воспроизведение остановлено");
    }

    public void off() {
        System.out.println("dvd-проигрыватель выключен");
    }
}

class GameConsole {
    public void on() {
        System.out.println("игровая консоль включена");
    }

    public void playGame(String name) {
        System.out.println("запущена игра: " + name);
    }

    public void off() {
        System.out.println("игровая консоль выключена");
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

    public void watchMovie(String name) {
        System.out.println("========================");
        System.out.println("подготовка к просмотру фильма...");
        tv.on();
        audio.on();
        audio.setVolume(12);
        dvd.on();
        dvd.play();
        System.out.println("приятного просмотра фильма: " + name);
    }

    public void stopMovie() {
        System.out.println("========================");
        System.out.println("завершение просмотра...");
        dvd.stop();
        dvd.off();
        audio.off();
        tv.off();
        System.out.println("все устройства выключены");
    }

    public void playGame(String game) {
        System.out.println("========================");
        System.out.println("режим игры активирован...");
        tv.on();
        audio.on();
        audio.setVolume(15);
        console.on();
        console.playGame(game);
        System.out.println("играем в: " + game);
    }

    public void listenMusic() {
        System.out.println("========================");
        System.out.println("режим прослушивания музыки...");
        tv.on();
        audio.on();
        audio.setVolume(10);
        System.out.println("воспроизводится музыка через аудиосистему");
    }

    public void setVolume(int level) {
        System.out.println("========================");
        audio.setVolume(level);
    }

    public void powerOffAll() {
        System.out.println("========================");
        dvd.off();
        console.off();
        audio.off();
        tv.off();
        System.out.println("все устройства успешно выключены");
    }
}

public class tvaudiodvdgameconsole {
    public static void main(String[] args) {
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade center = new HomeTheaterFacade(tv, audio, dvd, console);

        center.watchMovie("Убить Билла");
        center.setVolume(8);
        center.stopMovie();

        center.playGame("Heroes of Might and Magic III");
        center.setVolume(18);
        center.powerOffAll();

        center.listenMusic();
        center.setVolume(14);
        center.powerOffAll();

        System.out.println("========================");
        System.out.println("сеанс завершен, все системы в ожидании");
    }
}