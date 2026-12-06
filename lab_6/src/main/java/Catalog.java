
import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final List<Good> goodList = new ArrayList<>();

    public Catalog() {
        goodList.add(new Good("Периферия", "Logitech", "Мышь M330", 1890));
        goodList.add(new Good("Накопители", "Samsung", "SSD 980 500GB", 4590));
        goodList.add(new Good("Периферия", "Logitech", "Клавиатура K380", 1890));
        goodList.add(new Good("Кабели", "Ugreen", "Кабель USB-C 1 м", 490));
        goodList.add(new Good("Мониторы", "LG", "Монитор 24MP60", 11900));
        goodList.add(new Good("Кабели", "Ugreen", "Хаб USB 4 порта", 1890));
        goodList.add(new Good("Накопители", "Kingston", "Флешка DT50 64GB", 790));
        goodList.add(new Good("Мониторы", "LG", "Монитор 27QN880", 24900));
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    // Проверка полей: возвращает null, если ошибок нет, или Result.fail(...) с причиной
    private static Result check(String _category, String _supplier, String _title, String _price) {
        if (isBlank(_category) || isBlank(_supplier) || isBlank(_title) || isBlank(_price)) {
            return Result.fail("Поля не заполнены");
        }
        try {
            int price = Integer.parseInt(_price.trim());
        } catch (NumberFormatException e) {
            return Result.fail("Цена должна быть числом");
        }
        return null; // Ошибок нет
    }

    public Result addGood(String _category, String _supplier, String _title, String _price) {
        Result error = check(_category, _supplier, _title, _price);
        if (error != null) {
            return error;
        }

        int price = Integer.parseInt(_price.trim());
        Good good = new Good(_category.trim(), _supplier.trim(), _title.trim(), price);
        goodList.add(good);
        return Result.ok("Добавлено: " + good, good);
    }

    public Result removeGood(int index) {
        if (index < 0 || index >= goodList.size()) {
            return Result.fail("Ничего не выбрано");
        }
        Good good = goodList.remove(index);
        return Result.ok("Удалено: " + good, good);
    }

    public Result changeGood(int index, String _category, String _supplier, String _title, String _price) {
        Result error = check(_category, _supplier, _title, _price);
        if(index <= 0 || index >= goodList.size()){
            throw new IndexOutOfBoundsException("");
        }
        if (error != null) {
            return error;
        }

        int price = Integer.parseInt(_price.trim());
        Good good = goodList.get(index);
        good.setCategory(_category.trim());
        good.setSupplier(_supplier.trim());
        good.setTitle(_title.trim());
        good.setPrice(price);

        return Result.ok("Изменено: " + good, good);
    }

    public List<Good> getAll() {
        return goodList;
    }

    public Result setStatusGood(int index, GoodStatus new_status) {
        if(index <= 0 || index >= goodList.size()){
            throw new IndexOutOfBoundsException("");
        }
        Good good = goodList.get(index);
        good.setStatus(new_status);
        return Result.ok("Статус изменён: " + good, good);
    }
    public static void selfTest() {
        Catalog catalog = new Catalog();

        System.out.println("1) Позиций в начале: " + catalog.getAll().size());

        Result r2 = catalog.addGood("Периферия", "Apple", "Мышь Magic Mouse", "8500");
        System.out.println("2) Добавили: " + (r2.success ? "успех" : "отказ — " + r2.message)
                + "; позиций: " + catalog.getAll().size());

        Result r3 = catalog.changeGood(3, "Кабели", "Ugreen", "Кабель HDMI 2 м", "1200");
        System.out.println("3) Изменили запись 3: " + (r3.success ? "успех" : "отказ — " + r3.message)
                + "; строка: " + catalog.getAll().get(3));

        Result r4 = catalog.removeGood(0);
        System.out.println("4) Удалили запись 0: " + (r4.success ? "успех" : "отказ — " + r4.message)
                + "; позиций: " + catalog.getAll().size()
                + "; первая: " + catalog.getAll().get(0));

        Result r5 = catalog.setStatusGood(1, GoodStatus.WRITTEN_OFF);
        System.out.println("5) Списали запись 1: " + (r5.success ? "успех" : "отказ — " + r5.message)
                + "; строка: " + catalog.getAll().get(1));

        Result r6 = catalog.setStatusGood(1, GoodStatus.IN_STOCK);
        System.out.println("6) Приняли запись 1: " + (r6.success ? "успех" : "отказ — " + r6.message)
                + "; строка: " + catalog.getAll().get(1));

        Result r7 = catalog.addGood("Категория", "Поставщик", "", "1000");
        System.out.println("7) Пустое название: " + (r7.success ? "успех" : "отказ - " + r7.message)
                + "; позиций: " + catalog.getAll().size());

        Result r8 = catalog.removeGood(-1);
        System.out.println("8) Удаление без выбора: " + (r8.success ? "успех" : "отказ - " + r8.message)
                + "; позиций: " + catalog.getAll().size());

        Result r9 = catalog.addGood("Категория", "Поставщик", "Тестовый товар", "abc");
        System.out.println("9) Цена не число: " + (r9.success ? "успех" : "отказ - " + r9.message)
                + "; позиций: " + catalog.getAll().size());
    }

}
