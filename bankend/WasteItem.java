public class WasteItem {

    private final String name;
    private final String category;
    private final boolean recyclable;
    private final String instruction;

    public WasteItem(String name, String category,
                     boolean recyclable, String instruction) {

        this.name = name;
        this.category = category;
        this.recyclable = recyclable;
        this.instruction = instruction;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isRecyclable() {
        return recyclable;
    }

    public String getInstruction() {
        return instruction;
    }
}