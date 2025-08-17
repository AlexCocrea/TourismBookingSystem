package Tema1;

import Tema1.MyMessage;

public class ServicesImpl implements IServices {
    @Override
    public MyMessage handleMessage(MyMessage message) {
        System.out.println("Received: " + message.getContent());
        return new MyMessage("Raspuns: " + message.getContent());
    }
}
