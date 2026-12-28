package at.fhtw.raildisplay.management;

import at.fhtw.raildisplay.model.PassengerInformation;

public class ContentManagerTest {



        public static void main(String[] args) {

            ContentManager manager = new ContentManager();

            PassengerInformation info =
                    new PassengerInformation("Testhinweis");

            manager.addContent(info);
            System.out.println(manager.getContents().size());

            manager.removeContent(info);
            System.out.println(manager.getContents().size());

            manager.addContent(info);
            manager.setContents(manager.getContents());
            System.out.println(manager.getContents().size());
        }
    }








