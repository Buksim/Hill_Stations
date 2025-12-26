// Guess is it Runtime or Compile time polymorphism?
class HillStations {
    void location() {
        System.out.println("Hill Stations Location is:");
    }
        void famousfor() {
        System.out.println("Hill Stations are famous for:");
}
}

class Manali extends HillStations {
    void location() {
        System.out.println("Manali is located in Himachal Pradesh.");
    }
        void famousfor() {
        System.out.println("Manali is Famous for its Scenic Beauty e.g Hadimba Temple etc and Adventure Sports.");
}
    }

class Mussoorie extends HillStations {
    void location() {
        System.out.println("Mussoorie is located in Uttarakhand.");
    }
        void famousfor() {
        System.out.println("Mussoorie is Famous for its Scenic Beauty e.g Kempty Falls, Himalayan peaks etc and Pleasant Climate.It is also Famous for Educational Institutions.");
}
    }

class Gulmarg extends HillStations {
    void location() {
        System.out.println("Gulmarg is located in Jammu and Kashmir.");
    }
        void famousfor() {
        System.out.println("Gulmarg is Famous for its Scenic Beauty e.g Gulmarg Gondola etc and Skiing. It is also known for the Highest Cable Car in the world.");
}
    }

class Main {
    public static void main(String args[]) {
        HillStations A = new HillStations();
        HillStations M = new Manali();
        HillStations Mu = new Mussoorie();
        HillStations G = new Gulmarg();

    A.location();
    A.famousfor();

    M.location();
    M.famousfor();

    Mu.location();
    Mu.famousfor();

    G.location();
    G.famousfor();

}
    }