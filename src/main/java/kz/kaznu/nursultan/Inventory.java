package kz.kaznu.nursultan;

public class Inventory {
    static String[] items = new String[5];

    public static void main(String[] args) {
        print();
        add("фонарик");
        add("ручка");
        add("банан");
        add("банан");
        add("банан");
        drop("ручка");
        use("фонарик");
        use("банан");
        use("ручка");
        use("кошелек");
        clear();
        print();
    }


    public static void clear() {
        for (int i = 0; i < items.length; i++) {
            items[i] = null;
        }
        System.out.println("Вы выбросили все из рюкзака");
    }


    public static void use(String item) {
        for (int i = 0; i < items.length; i++) {
            if (item.equals(items[i])) {
                items[i] = null;
                if (item.equals("банан")) {
                    System.out.println("Вы съели банан");
                } else if (item.equals("ручка")) {
                    System.out.println("Вы подписали документ");
                } else if (item.equals("фонарик")) {
                    System.out.println("У вас сгорел фонарик");
                } else {
                    System.out.println("Лучше выбросить");
                }
                return;
            }
        }
        System.out.println("Невозможно применить, предмет " + item + " не в рюкзаке");
    }


    public static void add(String item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                System.out.println("Вы положили: " + item);
                return;
            }
        }
        System.out.println("В рюкзаке нет места для предмета " + item);
    }

    public static void drop(String item) {
        for (int i = 0; i < items.length; i++) {
            if (item.equals(items[i])) {
                items[i] = null;
                System.out.println("Вы выбросили: " + item);
                return;
            }
        }
        System.out.println("В рюкзаке нет предмета" + item);
    }


    public static void print() {
        System.out.println("Рюкзак:");
        for (int i = 0; i < items.length; i++) {
            System.out.println(items[i]);
        }
        System.out.println();
    }
}
