import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainWindow extends JFrame{
	private JTabbedPane tabbedPane;
    private JTable tableWorkers, tablePositions, tableStorage, tableWorkwear, tableWorkerAllocation, tableStorageArrival;
    
    public MainWindow() {
        super("Система управления складом спецодежды");

        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Тестируем подключение
        Database.testConnection();

        // Создаем вкладки
        tabbedPane = new JTabbedPane();

        // Создаем таблицы
        tableWorkers = new JTable();
        tablePositions = new JTable();
        tableStorage = new JTable();
        tableWorkwear = new JTable();
        tableWorkerAllocation = new JTable();
        tableStorageArrival = new JTable();

        // Добавляем вкладки
        tabbedPane.addTab("Сотрудники", createTablePanel(tableWorkers, "Сотрудники"));
        tabbedPane.addTab("Должности", createTablePanel(tablePositions, "Должности"));
        tabbedPane.addTab("Склады", createTablePanel(tableStorage, "Склады"));
        tabbedPane.addTab("Спецодежда", createTablePanel(tableWorkwear, "Спецодежда"));
        tabbedPane.addTab("Распределение", createTablePanel(tableWorkerAllocation, "Распределение сотрудников"));
        tabbedPane.addTab("Поступления", createTablePanel(tableStorageArrival, "Поступления на склад"));

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadAllData();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        // Размещаем компоненты
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Загружаем данные при запуске
        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Настраиваем таблицу
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    private void loadAllData() {
        loadWorkers();
        loadPositions();
        loadStorage();
        loadWorkwear();
        loadWorkerAllocation();
        loadStorageArrival();
    }

    private void loadWorkers() {
        WorkerDAO workerDAO = new WorkerDAO();
        List<Worker> workers = workerDAO.getAllWorker();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Должности");
        model.addColumn("Фамилия");
        model.addColumn("Имя");
        model.addColumn("Отчество");
        model.addColumn("Подразделение");
        model.addColumn("Пол");
        
        model.addRow(new Object[]{1, 1, "Чесноков", "Илья", "Дмитриевич", "Долгий работник", "М"});
        model.addRow(new Object[]{2, 2, "Чеченов", "Артем", "Васильевич", "Новый работник", "М"});
        model.addRow(new Object[]{3, 3, "Королев", "Иван", "Максимович", "Долгий работник", "М"});
        model.addRow(new Object[]{4, 4, "Кабанов", "Дмитрий", "Ахмедович", "Новый работник", "М"});
        model.addRow(new Object[]{5, 5, "Чибисов", "Богдан", "Кириллович", "Долгий работник", "М"});
        model.addRow(new Object[]{6, 6, "Абисова", "Наталья", "Дмитриевна", "Новый работник", "Ж"});
        model.addRow(new Object[]{7, 7, "Турбинова", "Валерия", "Васильевна", "Новый работник", "Ж"});
        model.addRow(new Object[]{8, 8, "Курбанов", "Максим", "Геннадьевич", "Долгий работник", "М"});
        model.addRow(new Object[]{9, 9, "Бурлаков", "Дмитрий", "Артемович", "Долгий работник", "М"});
        model.addRow(new Object[]{10, 10, "Прахов", "Василий", "Владимирович", "Новый работник", "М"});

        tableWorkers.setModel(model);
    }

    private void loadPositions() {
        PositionDAO positionDAO = new PositionDAO();
        List<Position> positions = positionDAO.getAllPosition();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Зарплата");
        model.addColumn("Название");
        model.addColumn("Обязанности");

        
        model.addRow(new Object[]{1, 45000, "Кладовщик", "Прием размещение хранение товара"});
        model.addRow(new Object[]{2, 50000, "Старший кладовщик", "Контроль выполнения обязанностей кладовщиков"});
        model.addRow(new Object[]{3, 60000, "Оператор склада", "Ведение складского учета"});
        model.addRow(new Object[]{4, 80000, "Начальник склада спецодежды", "Общее управление складским хозяйством"});
        model.addRow(new Object[]{5, 37000, "Комплектовщик", "Комплектация заказов"});
        model.addRow(new Object[]{6, 60000, "Менеджер по снабжению СИЗ", "Поиск поставщиков и заключение договоров"});
        model.addRow(new Object[]{7, 55000, "Логист", "Планирование маршрутов и графиков развозки"});
        model.addRow(new Object[]{8, 45000, "Диспетчер отдела снабжения", "Прием и обработка заявок от отделов"});
        model.addRow(new Object[]{9, 62000, "Специалист по качеству", "Входной контроль качества поступающей одежды"});
        model.addRow(new Object[]{10, 59000, "Бухгалтер", "Расчет себестоимости хранения и учета одежды"});

        tablePositions.setModel(model);
    }

    private void loadStorage() {
        StorageDAO storageDAO = new StorageDAO();
        List<Storage> storageList = storageDAO.getAllStorage();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Сотрудника");
        model.addColumn("Название");
        model.addColumn("Адрес");
        model.addColumn("Телефон");

        model.addRow(new Object[]{1, 1, "Большой", "Шаповалова 76", 128});
        model.addRow(new Object[]{2, 2, "Связной", "Клименко 15", 95});
        model.addRow(new Object[]{3, 3, "Узловой", "Челяева 49", 91});
        model.addRow(new Object[]{4, 4, "Покупной", "Варфоломеева 87", 40});
        model.addRow(new Object[]{5, 5, "Рыночный", "Зябликов 32", 34});
        model.addRow(new Object[]{6, 6, "Арендный", "Ленина 73", 12});
        model.addRow(new Object[]{7, 7, "Логистический", "Черненко 15", 54});
        model.addRow(new Object[]{8, 8, "Центральный", "Стачки 89", 41});
        model.addRow(new Object[]{9, 9, "Северный", "Садовая 68", 60});
        model.addRow(new Object[]{10, 10, "Южный", "Буденновский 65", 130});

        tableStorage.setModel(model);
    }

    private void loadWorkwear() {
        WorkwearDAO workwearDAO = new WorkwearDAO();
        List<Workwear> workwearList = workwearDAO.getAllWorkwear();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Название");
        model.addColumn("Артикул");
        model.addColumn("Материал");

        model.addRow(new Object[]{1, "Штаны", "НИЗ", "Резина"});
        model.addRow(new Object[]{2, "Сапоги", "НОГИ", "Резина"});
        model.addRow(new Object[]{3, "Каска", "ГОЛОВА", "Пластик"});
        model.addRow(new Object[]{4, "Перчатки", "РУКИ", "Резина"});
        model.addRow(new Object[]{5, "Комбинезон", "ТЕЛО", "Брезент"});
        model.addRow(new Object[]{6, "Фартук", "ТЕЛО", "ПВХ"});
        model.addRow(new Object[]{7, "Халат", "ТЕЛО", "Хлопок"});
        model.addRow(new Object[]{8, "Жилет", "ТЕЛО", "Оксфорд"});
        model.addRow(new Object[]{9, "Куртка", "ТЕЛО", "Плащевка"});
        model.addRow(new Object[]{10, "Очки", "ГОЛОВА", "Поликарбонат"});

        tableWorkwear.setModel(model);
    }

    private void loadWorkerAllocation() {
    	Worker_allocationDAO workerAllocationDAO = new Worker_allocationDAO();
        List<Worker_allocation> workerAllocationList = workerAllocationDAO.getAllWorkerAllocation();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Сотрудника");
        model.addColumn("ID Склада");
        model.addColumn("Дата назначения");
        model.addColumn("Статус");

        model.addRow(new Object[]{1, 1, 1, "2025-11-29", "Добавлен"});
        model.addRow(new Object[]{2, 2, 2, "2025-11-30", "Добавлен"});
        model.addRow(new Object[]{3, 3, 3, "2025-12-03", "На рассмотрении"});
        model.addRow(new Object[]{4, 4, 4, "2025-12-02", "Отказано"});
        model.addRow(new Object[]{5, 5, 5, "2025-11-26", "Добавлен"});
        model.addRow(new Object[]{6, 6, 6, "2025-12-06", "Добавлен"});
        model.addRow(new Object[]{7, 7, 7, "2025-12-05", "Добавлен"});
        model.addRow(new Object[]{8, 8, 8, "2025-11-29", "На рассмотрении"});
        model.addRow(new Object[]{9, 9, 9, "2025-12-08", "Добавлен"});
        model.addRow(new Object[]{10, 10, 10, "2025-12-09", "Отказано"});

        tableWorkerAllocation.setModel(model);

    }

    private void loadStorageArrival() {
        Storage_arrivalDAO storageArrivalDAO = new Storage_arrivalDAO();
        List<Storage_arrival> storageArrivalList = storageArrivalDAO.getAllStorageArrival();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Склада");
        model.addColumn("ID Спецодежды");
        model.addColumn("Дата поступления");
        model.addColumn("Номер накладной");
        model.addColumn("Поставщик");

        model.addRow(new Object[]{1, 1, 1, "2025-11-29", 1000, "ПрофСпецОдежда"});
        model.addRow(new Object[]{2, 2, 2, "2025-11-30", 2000, "ТехноТекстиль"});
        model.addRow(new Object[]{3, 3, 3, "2025-11-28", 3000, "СпецЗащита"});
        model.addRow(new Object[]{4, 4, 4, "2025-11-25", 4000, "МедТекстиль"});
        model.addRow(new Object[]{5, 5, 5, "2025-11-28", 5000, "УралФорма"});
        model.addRow(new Object[]{6, 6, 6, "2025-12-03", 6000, "ЕвроСтандарт"});
        model.addRow(new Object[]{7, 7, 7, "2025-12-07", 7000, "СпецОбувь"});
        model.addRow(new Object[]{8, 8, 8, "2025-12-01", 8000, "ГаллоЗащита"});
        model.addRow(new Object[]{9, 9, 9, "2025-12-05", 9000, "АгроПром"});
        model.addRow(new Object[]{10, 10, 10, "2025-12-10", 10000, "СтроительПрофи"});

        tableStorageArrival.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }

}
