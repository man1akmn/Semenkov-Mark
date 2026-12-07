package app;

import phones.BasicPhone;
import phones.CallCapable;
import phones.EcoPhone;
import phones.Phone;
import phones.PhotoCapable;

public class Main {
    public static void main(String[] args) {
        BasicPhone basic = new BasicPhone("Basic", 35);
        EcoPhone eco = new EcoPhone("Eco", 20);
        basic.printInfo();
        eco.printInfo();

        Phone phone = basic;
        CallCapable caller = basic;
        PhotoCapable camera = basic;
        System.out.println("\nЗвонок с Basic: " + caller.call());
        System.out.println("Снимок с Basic: " + camera.takePhoto());
        System.out.println("Заряд Basic после звонка и снимка: " + phone.getBattery() + "%");

        CallCapable[] callers = {caller, eco};
        PhotoCapable[] cameras = {camera, eco};
        System.out.println("\nУспешных звонков: " + callAll(callers));
        System.out.println("Успешных снимков: " + takePhotos(cameras));
        basic.printInfo();
        eco.printInfo();

        System.out.println("\nПроверка недостатка заряда у Basic:");
        int batteryBeforeCall;
        boolean callSucceeded;
        do {
            batteryBeforeCall = phone.getBattery();
            callSucceeded = caller.call();
            System.out.printf("Звонок: %b, заряд до и после: %d%% → %d%%%n",
                    callSucceeded, batteryBeforeCall, phone.getBattery());
        } while (callSucceeded);

        int batteryBeforePhoto = phone.getBattery();
        System.out.printf("Снимок: %b, заряд до и после: %d%% → %d%%%n",
                camera.takePhoto(), batteryBeforePhoto, phone.getBattery());

        basic.charge(20);
        eco.charge(20);
        System.out.println("\nУспешных звонков после зарядки: " + callAll(callers));
        System.out.println("Успешных снимков после зарядки: " + takePhotos(cameras));
        basic.printInfo();
        eco.printInfo();

        phone.charge(200);
        System.out.println("\nЗаряд Basic после попытки добавить 200%: " + phone.getBattery() + "%");
    }

    public static int callAll(CallCapable[] phones) {
        int successfulCalls = 0;
        for (CallCapable phone : phones) {
            if (phone.call()) {
                successfulCalls++;
            }
        }
        return successfulCalls;
    }

    public static int takePhotos(PhotoCapable[] phones) {
        int successfulPhotos = 0;
        for (PhotoCapable phone : phones) {
            if (phone.takePhoto()) {
                successfulPhotos++;
            }
        }
        return successfulPhotos;
    }
}
