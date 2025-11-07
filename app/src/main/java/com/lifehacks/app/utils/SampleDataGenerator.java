package com.lifehacks.app.utils;

import com.lifehacks.app.database.DatabaseHelper;

public class SampleDataGenerator {
    
    public static void generateSampleData(DatabaseHelper db) {
        // Add categories
        long healthId = db.addCategory("Здоровье", "💪");
        long productivityId = db.addCategory("Продуктивность", "⚡");
        long homeId = db.addCategory("Дом", "🏠");
        long financeId = db.addCategory("Финансы", "💰");
        long techId = db.addCategory("Технологии", "💻");

        // Add lifehacks for Health
        db.addLifehack("Правило 20-20-20",
                "Каждые 20 минут работы за компьютером смотрите на объект на расстоянии 20 футов (6 метров) в течение 20 секунд. Это снижает усталость глаз.",
                (int) healthId);
        
        db.addLifehack("Стакан воды утром",
                "Выпивайте стакан воды сразу после пробуждения. Это запускает метаболизм и помогает организму проснуться.",
                (int) healthId);
        
        db.addLifehack("Прогулка после еды",
                "15-минутная прогулка после еды улучшает пищеварение и снижает уровень сахара в крови.",
                (int) healthId);

        db.addLifehack("Растяжка каждый час",
                "Делайте простую растяжку каждый час сидячей работы. Это предотвращает боли в спине и улучшает кровообращение.",
                (int) healthId);

        // Add lifehacks for Productivity
        db.addLifehack("Метод Помодоро",
                "Работайте 25 минут, затем делайте 5-минутный перерыв. После 4 циклов сделайте длинный перерыв 15-30 минут.",
                (int) productivityId);
        
        db.addLifehack("Правило двух минут",
                "Если задача занимает менее 2 минут, сделайте её сразу. Не откладывайте на потом.",
                (int) productivityId);
        
        db.addLifehack("Планирование с вечера",
                "Составляйте список задач на завтра вечером. Утром вы сразу знаете, с чего начать.",
                (int) productivityId);

        db.addLifehack("Метод «Съешь лягушку»",
                "Начинайте день с самой сложной или неприятной задачи. Остальной день будет легче.",
                (int) productivityId);

        db.addLifehack("Группировка похожих задач",
                "Объединяйте похожие задачи и выполняйте их блоками. Это экономит время на переключение контекста.",
                (int) productivityId);

        // Add lifehacks for Home
        db.addLifehack("Уксус для чистки",
                "Смесь уксуса и воды (1:1) отлично очищает стекла, зеркала и удаляет известковый налет.",
                (int) homeId);
        
        db.addLifehack("Сода против запахов",
                "Поставьте открытую коробку соды в холодильник для устранения неприятных запахов.",
                (int) homeId);
        
        db.addLifehack("Лимон для микроволновки",
                "Нагрейте миску с водой и лимоном в микроволновке 3 минуты. Грязь легко отмоется.",
                (int) homeId);

        db.addLifehack("Резинка для открывания банок",
                "Оберните крышку банки резинкой для лучшего захвата при открывании.",
                (int) homeId);

        // Add lifehacks for Finance
        db.addLifehack("Правило 50/30/20",
                "Распределяйте доход: 50% на необходимое, 30% на желаемое, 20% на сбережения и долги.",
                (int) financeId);
        
        db.addLifehack("Автоматические переводы",
                "Настройте автоматический перевод части зарплаты на сберегательный счет в день получения.",
                (int) financeId);
        
        db.addLifehack("Правило 24 часов",
                "Перед крупной покупкой подождите 24 часа. Это помогает избежать импульсивных трат.",
                (int) financeId);

        db.addLifehack("Отслеживание расходов",
                "Записывайте все расходы в течение месяца. Вы удивитесь, куда уходят деньги.",
                (int) financeId);

        // Add lifehacks for Technology
        db.addLifehack("Горячие клавиши",
                "Изучите 10 основных горячих клавиш вашей ОС. Это сэкономит часы времени.",
                (int) techId);
        
        db.addLifehack("Режим «Не беспокоить»",
                "Используйте режим «Не беспокоить» на телефоне во время важной работы.",
                (int) techId);
        
        db.addLifehack("Резервное копирование",
                "Настройте автоматическое резервное копирование важных файлов в облако.",
                (int) techId);

        db.addLifehack("Очистка кэша",
                "Регулярно очищайте кэш браузера и приложений для освобождения места и ускорения работы.",
                (int) techId);

        db.addLifehack("Двухфакторная аутентификация",
                "Включите 2FA на всех важных аккаунтах для повышения безопасности.",
                (int) techId);

        // Add checklists
        long morningRoutineId = db.addChecklist("Утренняя рутина",
                "Идеальное начало продуктивного дня");
        db.addChecklistItem((int) morningRoutineId, "Выпить стакан воды");
        db.addChecklistItem((int) morningRoutineId, "Сделать зарядку 10 минут");
        db.addChecklistItem((int) morningRoutineId, "Принять душ");
        db.addChecklistItem((int) morningRoutineId, "Позавтракать");
        db.addChecklistItem((int) morningRoutineId, "Просмотреть план на день");

        long workspaceId = db.addChecklist("Организация рабочего места",
                "Создайте комфортное пространство для работы");
        db.addChecklistItem((int) workspaceId, "Убрать лишние предметы со стола");
        db.addChecklistItem((int) workspaceId, "Настроить освещение");
        db.addChecklistItem((int) workspaceId, "Отрегулировать высоту стула");
        db.addChecklistItem((int) workspaceId, "Подготовить канцелярию");
        db.addChecklistItem((int) workspaceId, "Проветрить помещение");

        long cleaningId = db.addChecklist("Еженедельная уборка",
                "Поддерживайте чистоту в доме");
        db.addChecklistItem((int) cleaningId, "Пропылесосить все комнаты");
        db.addChecklistItem((int) cleaningId, "Протереть пыль");
        db.addChecklistItem((int) cleaningId, "Помыть полы");
        db.addChecklistItem((int) cleaningId, "Почистить ванную");
        db.addChecklistItem((int) cleaningId, "Поменять постельное белье");
        db.addChecklistItem((int) cleaningId, "Вынести мусор");

        long shoppingId = db.addChecklist("Список покупок",
                "Основные продукты на неделю");
        db.addChecklistItem((int) shoppingId, "Молоко и молочные продукты");
        db.addChecklistItem((int) shoppingId, "Хлеб");
        db.addChecklistItem((int) shoppingId, "Овощи и фрукты");
        db.addChecklistItem((int) shoppingId, "Мясо/Рыба");
        db.addChecklistItem((int) shoppingId, "Крупы и макароны");

        long travelId = db.addChecklist("Подготовка к поездке",
                "Не забудьте важные вещи");
        db.addChecklistItem((int) travelId, "Документы и билеты");
        db.addChecklistItem((int) travelId, "Деньги и карты");
        db.addChecklistItem((int) travelId, "Зарядные устройства");
        db.addChecklistItem((int) travelId, "Лекарства");
        db.addChecklistItem((int) travelId, "Одежда по погоде");
        db.addChecklistItem((int) travelId, "Средства гигиены");
    }
}
