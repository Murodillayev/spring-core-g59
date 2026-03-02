package uz.pdp.config;


public class DevSmsServiceImpl implements SmsService {


    @Override
    public void send(String message) {
        System.out.println(message);
    }


}
