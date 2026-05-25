class Wonders{
    void location(){
        System.out.println("It is located in");
    }

    void famousFor(){
        System.out.println("It is famous for");
    }
}

class GreatChinaWall extends Wonders{
    void location(){
        System.out.println("Great Wall of China is in China");
    }

    void famousFor(){
        System.out.println("It is famous for being the world's longest wall and a symbol of ancient Chinese defense");
    }
}

class Petra extends Wonders{
    void location(){
        System.out.println("Petra is in Jordan");
    }

    void famousFor(){
        System.out.println("It is famous for its rock-cut architecture and ancient archaeological significance");
    }
}

class Colosseum extends Wonders{
    void location(){
        System.out.println("Colosseum is in Italy");
    }

    void famousFor(){
        System.out.println("It is famous for gladiator battles and ancient Roman entertainment");
    }
}

class ChichenItza extends Wonders{
    void location(){
        System.out.println("Chichen Itza is in Mexico");
    }

    void famousFor(){
        System.out.println("It is famous for the Pyramid of Kukulcan and Mayan civilization");
    }
}

class MachuPicchu extends Wonders{
    void location(){
        System.out.println("Machu Picchu is in Peru");
    }

    void famousFor(){
        System.out.println("It is famous for its ancient Incan ruins and mountain scenery");
    }
}

class TajMahal extends Wonders{
    void location(){
        System.out.println("Taj Mahal is in India");
    }

    void famousFor(){
        System.out.println("It is famous for its white marble architecture and symbol of love");
    }
}

class ChristTheRedeemer extends Wonders{
    void location(){
        System.out.println("Christ the Redeemer is in Brazil");
    }

    void famousFor(){
        System.out.println("It is famous for the massive statue of Jesus Christ overlooking Rio de Janeiro");
    }
}

class Main{
    public static void main(String[] args){

        Wonders china = new GreatChinaWall();
        Wonders jordan = new Petra();
        Wonders italy = new Colosseum();
        Wonders mexico = new ChichenItza();
        Wonders peru = new MachuPicchu();
        Wonders india = new TajMahal();
        Wonders brazil = new ChristTheRedeemer();

        china.location();
        china.famousFor();

        System.out.println();

        jordan.location();
        jordan.famousFor();

        System.out.println();

        italy.location();
        italy.famousFor();

        System.out.println();

        mexico.location();
        mexico.famousFor();

        System.out.println();

        peru.location();
        peru.famousFor();

        System.out.println();

        india.location();
        india.famousFor();

        System.out.println();

        brazil.location();
        brazil.famousFor();
    }
}