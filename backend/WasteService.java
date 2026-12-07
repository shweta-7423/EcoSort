import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WasteService {

    private final List<WasteItem> items = new ArrayList<>();

    public WasteService() {

        // =====================================
        // WET WASTE
        // =====================================

        // Fruits and fruit waste
        addItems("Wet Waste", false,
            "Place in wet waste or compost where accepted.",
            "banana", "banana peel", "apple", "apple peel",
            "apple core", "orange", "orange peel", "mango",
            "mango peel", "grapes", "papaya", "watermelon",
            "pineapple", "guava", "lemon", "fruit waste",
            "fruit peel", "strawberry", "cherry", "kiwi",
            "pear", "pomegranate", "sweet lime", "jackfruit",
            "muskmelon", "sapota", "fruit seeds",
            "pineapple peel", "watermelon peel",
            "fruit", "fruits", "fruit peels");

        // Vegetables and vegetable waste
        addItems("Wet Waste", false,
            "Place in wet waste or compost where accepted.",
            "vegetable waste", "vegetable scraps",
            "vegetable peel", "potato", "potato peel",
            "onion", "onion peel", "carrot", "tomato",
            "cucumber", "cabbage", "spinach", "coriander",
            "pumpkin", "beans", "beetroot", "radish",
            "cauliflower", "broccoli", "green chilli",
            "ginger", "garlic", "garlic peel", "corn husk",
            "curry leaves", "mint leaves", "brinjal",
            "capsicum", "green peas", "sweet potato",
            "vegetable", "vegetables", "vegetable peels",
            "peels", "peel");

        // Cooked food and leftovers
        addItems("Wet Waste", false,
            "Place in wet waste collection. Compost only where accepted.",
            "rice", "cooked rice", "bread", "chapati",
            "roti", "idli", "dosa", "food leftovers",
            "leftover food", "food waste", "spoiled food",
            "cooked food", "upma", "poha", "pasta",
            "noodles", "sandwich", "pizza", "cake",
            "biscuits", "sambar", "dal", "curd",
            "spoiled vegetables", "biryani", "puri",
            "paratha", "vada", "fried rice", "sweets",
            "cooked vegetables", "potato chips",
            "food", "leftovers", "snacks", "chocolate",
            "ice cream", "biscuit", "cheese");

        // Other organic waste
        addItems("Wet Waste", false,
            "Place in wet waste or compost where accepted.",
            "coconut flesh", "flowers", "dry leaves",
            "tea leaves", "coffee grounds", "eggshell",
            "egg shell", "garden waste", "grass",
            "plant leaves", "wilted flowers",
            "used tea leaves", "vegetable stems",
            "leaves", "leaf", "flower", "plants",
            "seeds", "organic waste");

        // Animal-based food waste
        addItems("Wet Waste", false,
            "Use wet waste collection where accepted. Avoid ordinary home composting.",
            "meat waste", "fish waste", "chicken waste",
            "fish bones", "chicken bones", "egg",
            "spoiled meat", "spoiled fish",
            "meat", "fish", "chicken", "bones");


        // =====================================
        // RECYCLABLE DRY WASTE
        // =====================================

        // Paper waste
        addItems("Dry Waste", true,
            "Keep clean and dry. Hand over to a paper recycler.",
            "newspaper", "paper", "notebook", "books",
            "book", "magazine", "cardboard", "paper bag",
            "cardboard box", "office paper", "envelope",
            "calendar", "drawing paper", "exam paper",
            "textbook", "shoebox", "packing box",
            "chart paper", "printer paper", "paper sheet",
            "old newspaper", "old notebook",
            "paper carton", "paper roll",
            "papers", "notebooks", "newspapers",
            "magazines", "paper waste");

        // Plastic waste
        addItems("Dry Waste", true,
            "Empty, clean and dry before recycling where accepted.",
            "plastic bottle", "water bottle", "juice bottle",
            "shampoo bottle", "plastic container",
            "plastic jar", "detergent bottle",
            "plastic bucket", "plastic box",
            "plastic mug", "plastic tray", "oil bottle",
            "plastic lid", "bottle cap", "plastic chair",
            "plastic stool", "plastic basket",
            "plastic lunch box", "soap bottle",
            "plastic bottles", "plastic containers");

        // Metal waste
        addItems("Dry Waste", true,
            "Keep clean and hand over to a metal recycling collector.",
            "metal can", "tin can", "aluminium can",
            "aluminum can", "soda can", "steel container",
            "iron scrap", "metal spoon", "metal lid",
            "steel plate", "steel bowl", "aluminium foil",
            "metal fork", "metal box", "steel bottle",
            "copper wire", "metal wire", "iron rod",
            "steel cup", "metal utensils", "old utensils",
            "metal", "steel", "iron", "copper",
            "aluminium", "aluminum", "can", "cans",
            "metal waste");

        // Glass containers
        addItems("Dry Waste", true,
            "Keep separate and recycle where glass is accepted.",
            "glass bottle", "glass jar", "glass container",
            "pickle jar", "jam bottle",
            "perfume bottle", "sauce bottle",
            "glass bottles", "glass jars");


        // =====================================
        // GENERAL DRY WASTE
        // =====================================

        // Generic names
        addItems("Dry Waste", false,
            "Keep separate from wet waste. Check the material and local recycling guidelines.",
            "wrapper", "wrappers", "packet", "packets",
            "plastic", "bottle", "bottles",
            "box", "boxes", "container", "containers",
            "bag", "bags", "cup", "cups",
            "plate", "plates", "spoon", "spoons",
            "fork", "forks", "jar", "jars",
            "glass", "lid", "cap", "packaging",
            "plastic waste", "dry waste",
            "glass cup", "glass bowl", "glass tumbler");

        // Wrappers and disposable items
        addItems("Dry Waste", false,
            "Keep separate from wet waste and follow local disposal rules.",
            "chocolate wrapper", "chips packet",
            "biscuit wrapper", "candy wrapper",
            "plastic straw", "thermocol", "styrofoam",
            "plastic spoon", "plastic fork",
            "plastic plate", "disposable cup",
            "gift wrapper", "laminated paper",
            "snack packet", "noodle packet",
            "ice cream wrapper", "plastic wrapper",
            "paper cup", "disposable plate",
            "food wrapper", "food packet",
            "chips wrapper", "biscuit packet",
            "chocolate packet", "candy packet",
            "toffee wrapper", "sweet wrapper",
            "plastic packaging", "straw");

        // Plastic items requiring recycling checks
        addItems("Dry Waste", false,
            "Check whether your local recycling collector accepts this item.",
            "plastic bag", "carry bag", "milk packet",
            "plastic cover", "toothbrush", "toothpaste tube",
            "plastic toy", "comb", "hair clip",
            "shampoo sachet", "detergent packet",
            "plastic pouch", "bubble wrap",
            "plastic hanger", "plastic pipe",
            "cover", "sachet", "pouch",
            "toy", "toys", "hanger");

        // Stationery and rubber waste
        addItems("Dry Waste", false,
            "Check local collection and recycling guidelines.",
            "rubber band", "eraser", "pencil", "pen",
            "marker", "tape", "sticker", "balloon",
            "sponge", "rubber gloves", "sketch pen",
            "crayon", "scale", "ruler", "pen cap",
            "pencil sharpener", "highlighter",
            "rubber sheet", "glue stick",
            "pens", "pencils", "rubber",
            "stationery", "glue", "sharpener");

        // Broken and sharp items
        addItems("Dry Waste", false,
            "Pack securely in a sturdy labelled container and inform the collector.",
            "broken glass", "broken mirror",
            "broken ceramic", "broken plate",
            "broken cup", "broken bottle",
            "broken glass jar", "broken tile",
            "broken flower pot", "broken crockery",
            "mirror", "ceramic", "crockery",
            "tile", "sharp glass");

        // Clothes and textile waste
        addItems("Dry Waste", false,
            "Donate if reusable or give to an appropriate textile collector.",
            "old clothes", "shirt", "jeans", "cloth",
            "shoes", "slippers", "socks", "old bag",
            "t shirt", "t-shirt", "dress", "saree",
            "jacket", "sweater", "towel", "bedsheet",
            "curtain", "handkerchief", "scarf",
            "school bag", "handbag", "belt",
            "old blanket", "old pillow", "cap",
            "clothes", "clothing", "fabric",
            "textile", "shoe", "slipper",
            "blanket", "pillow", "sandals");


        // =====================================
        // E-WASTE
        // =====================================

        // Electronic devices
        addItems("E-Waste", false,
            "Hand over to an authorised e-waste collection centre.",
            "mobile phone", "mobile", "phone", "smartphone",
            "laptop", "computer", "keyboard", "mouse",
            "monitor", "television", "tv", "printer",
            "charger", "old charger", "earphones",
            "headphones", "usb cable", "data cable",
            "pendrive", "pen drive", "hard disk",
            "tablet", "calculator", "remote",
            "speaker", "camera", "router",
            "smartwatch", "electric fan",
            "gaming console", "joystick", "webcam",
            "microphone", "projector", "circuit board",
            "motherboard", "graphics card", "memory card",
            "dvd player", "scanner", "extension board",
            "wifi router", "modem", "landline phone",
            "digital clock", "bluetooth speaker",
            "wireless mouse", "wireless keyboard",
            "old mobile", "old laptop", "old computer",
            "broken phone", "broken charger",
            "usb drive", "computer cable", "hdmi cable",
            "earbuds", "cable", "cables",
            "chargers", "phones", "laptops",
            "computers", "electronics",
            "electronic waste", "e-waste");

        // Electrical appliances
        addItems("E-Waste", false,
            "Hand over to an authorised e-waste recycler.",
            "washing machine", "refrigerator",
            "microwave", "mixer grinder", "electric kettle",
            "hair dryer", "electric iron", "air conditioner",
            "electric toothbrush", "toaster",
            "rice cooker", "induction stove",
            "water heater", "vacuum cleaner",
            "air cooler", "table fan", "ceiling fan",
            "electric oven", "coffee maker",
            "electric shaver", "trimmer",
            "water purifier", "air fryer",
            "fridge", "mixer", "grinder",
            "fan", "ac", "oven", "kettle",
            "geyser", "cooler", "electrical appliances");

        // Batteries
        addItems("E-Waste", false,
            "Keep separate from household waste and take to an authorised battery collection point.",
            "battery", "used battery", "batteries",
            "mobile battery", "laptop battery", "power bank",
            "button battery", "watch battery",
            "rechargeable battery", "aa battery",
            "aaa battery", "car battery",
            "lithium battery", "dry cell",
            "dead battery", "old battery",
            "battery cell", "button cell");

        // Bulbs and lighting equipment
        addItems("E-Waste", false,
            "Keep intact and take to an authorised collection facility.",
            "led bulb", "tube light", "cfl bulb",
            "light bulb", "bulb", "led light",
            "fluorescent lamp", "fluorescent tube",
            "emergency light", "electric lamp",
            "bulbs", "lights", "led", "cfl",
            "torch", "flashlight");
    }


    // =====================================
    // METHOD TO ADD MULTIPLE WASTE ITEMS
    // =====================================

    private void addItems(String category,
                          boolean recyclable,
                          String instruction,
                          String... names) {

        for (String name : names) {

            items.add(new WasteItem(
                name,
                category,
                recyclable,
                instruction
            ));
        }
    }


    // =====================================
    // IMPROVED SEARCH METHOD
    // =====================================

    public WasteItem search(String query) {

        if (query == null || query.trim().isEmpty()) {
            return null;
        }

        String searchText = query.trim()
            .toLowerCase(Locale.ROOT)
            .replaceAll("\\s+", " ");

        // Step 1: Exact matching

        for (WasteItem item : items) {

            if (item.getName().equalsIgnoreCase(searchText)) {
                return item;
            }
        }

        // Step 2: Partial matching

        WasteItem match = null;

        for (WasteItem item : items) {

            if (item.getName().contains(searchText)) {

                // Avoid returning an ambiguous result

                if (match != null) {
                    return null;
                }

                match = item;
            }
        }

        return match;
    }
}