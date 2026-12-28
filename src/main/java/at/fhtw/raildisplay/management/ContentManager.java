package at.fhtw.raildisplay.management;

import at.fhtw.raildisplay.model.DisplayContent;
import java.util.ArrayList;
import java.util.List;

public class ContentManager {


        private final List<DisplayContent> contents = new ArrayList<>();

        public List<DisplayContent> getContents() {
            return contents;
        }

        public void addContent(DisplayContent content) {
            contents.add(content);
        }

        public void removeContent(DisplayContent content) {
            contents.remove(content);
        }

        public void setContents(List<DisplayContent> contents) {
            List<DisplayContent> newContents = new ArrayList<>(contents);
            this.contents.clear();
            this.contents.addAll(newContents);
        }
    }