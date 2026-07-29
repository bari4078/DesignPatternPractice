interface DataTransmitter{
    public void send(String s);
}

class BaseTransmitter implements DataTransmitter{
    public void send(String s){
        System.out.println("Sending Data: "+s);
    }
}

abstract class TransmitterDecorator implements DataTransmitter{
    DataTransmitter wrappedTransmitter;

    public TransmitterDecorator(DataTransmitter t){
        wrappedTransmitter = t;
    }

    public void send(String s){
        wrappedTransmitter.send(s);
    }
}

class Compressor extends TransmitterDecorator{
    public Compressor(DataTransmitter t){
        super(t);
    }

    @Override
    public void send(String s){
        s = compress(s);
        super.send(s);
    }

    private String compress(String s){
        return "[Compressed]" + s;
    }
}

class Encoder extends TransmitterDecorator{
    public Encoder(DataTransmitter t){
        super(t);
    }

    @Override
    public void send(String s){
        s = encode(s);
        super.send(s);
    }

    private String encode(String s){
        return "[Encoded]" + s;
    }
}

class Encryptor extends TransmitterDecorator{
    public Encryptor(DataTransmitter t){
        super(t);
    }

    @Override
    public void send(String s){
        s = encode(s);
        super.send(s);
    }

    private String encode(String s){
        return "[Encrypted]" + s;
    }
}
class Main {
    public static void main(String[] args) {
        String rawData = "Confidential_Transaction_Data";

        // 1. Basic Transmission (No modifications)
        DataTransmitter basic = new BaseTransmitter();
        System.out.println("--- Basic ---");
        basic.send(rawData);

        // 2. Encrypted and Encoded
        DataTransmitter secure = new Encoder(new Encryptor(new BaseTransmitter()));
        System.out.println("\n--- Secure ---");
        secure.send(rawData);

        // 3. Compressed, Encrypted, and Encoded (Maximum Security)
        DataTransmitter maxSecure = new Encoder(new Encryptor(new Compressor(new BaseTransmitter())));
        System.out.println("\n--- Max Secure ---");
        maxSecure.send(rawData);
    }
}
