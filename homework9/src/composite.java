import java.util.ArrayList;
import java.util.List;

abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public abstract void display(String indent);
    public abstract int getSize();
}

class File extends FileSystemComponent {
    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- Файл: " + name + " (" + size + " КБ)");
    }

    @Override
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
        if (components.contains(component)) {
            System.out.println("Папка \"" + name + "\" уже содержит " + component.name);
        } else {
            components.add(component);
            System.out.println("Добавлен компонент: " + component.name + " в папку " + name);
        }
    }

    public void remove(FileSystemComponent component) {
        if (components.contains(component)) {
            components.remove(component);
            System.out.println("Удален компонент: " + component.name + " из папки " + name);
        } else {
            System.out.println("Компонент \"" + component.name + "\" не найден в папке " + name);
        }
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "[Папка] " + name);
        for (FileSystemComponent c : components) {
            c.display(indent + "   ");
        }
    }

    @Override
    public int getSize() {
        int total = 0;
        for (FileSystemComponent c : components) {
            total += c.getSize();
        }
        return total;
    }
}

public class composite {
    public static void main(String[] args) {
        System.out.println("========================");
        System.out.println("создаем структуру файловой системы...");
        System.out.println("========================");

        Directory root = new Directory("Root");
        Directory docs = new Directory("Документы");
        Directory games = new Directory("Игры");
        Directory images = new Directory("Изображения");

        File file1 = new File("Отчет.docx", 120);
        File file2 = new File("Фото.png", 800);
        File file3 = new File("Музыка.mp3", 3200);
        File file4 = new File("Game.exe", 15000);
        File file5 = new File("Readme.txt", 15);

        docs.add(file1);
        docs.add(file5);
        images.add(file2);
        games.add(file4);

        root.add(docs);
        root.add(images);
        root.add(games);
        root.add(file3);

        System.out.println();
        System.out.println("========================");
        System.out.println("структура файловой системы:");
        System.out.println("========================");

        root.display("");

        System.out.println();
        System.out.println("========================");
        System.out.println("общий размер корневой папки: " + root.getSize() + " КБ");
        System.out.println("========================");

        System.out.println();
        System.out.println("попробуем удалить файл Фото.png из папки Изображения:");
        images.remove(file2);
        System.out.println("текущий размер папки Изображения: " + images.getSize() + " КБ");

        System.out.println("========================");
        System.out.println("итоговый размер всей системы: " + root.getSize() + " КБ");
        System.out.println("========================");
    }
}