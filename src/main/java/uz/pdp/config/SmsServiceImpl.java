package uz.pdp.config;

public class SmsServiceImpl implements SmsService {
    @Override
    public void send(String message) {
        System.out.println("balnasingizdan 95 sum pul yechildi");

        // SMS GATeWAY
        System.out.println(message);
    }
}
