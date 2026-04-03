class YouTube {

    String videoTitleNames[] = new String[15];
    int index;

    public boolean addVideoTitle(String title) {
        boolean isTitleAdded = false;

        if (index < videoTitleNames.length) {
            if (title != null && !title.isEmpty()) {
                videoTitleNames[index++] = title;
                isTitleAdded = true;
            } else {
                System.out.println(title + " is invalid");
            }
        } else {
            System.out.println("YouTube is filled with video titles");
        }

        return isTitleAdded;
    }

    public void getVideoTitles() {
        System.out.println("The available video titles are:");

        for (String title : videoTitleNames) {
            if (title != null) {
                System.out.println(title);
            }
        }
    }
}