class Tool {
    private String privateName = "Private Tool";
    protected String protectedName = "Protected Tool";
    public String publicName = "Public Tool";

    public String getPrivateName() {
        return privateName;
    }
}

class Hammer extends Tool {
    public void testAccess() {
      
        System.out.println(getPrivateName()); 
        System.out.println(protectedName);   
        System.out.println(publicName);      
    }
}

public class TestTool {
    public static void main(String[] args) {
        new Hammer().testAccess();
    }
}
