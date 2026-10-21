package bankBranch;

public class BankBranch {
    private int branchId;
    private String branchName;
    private String branchCode;
    private String branchLocation;
    private String branchManager;

    public BankBranch(int branchId, String branchName, String branchCode, String branchLocation, String branchManager) {
        this.branchId = branchId;
        this.branchName = branchName;
        this.branchCode = branchCode;
        this.branchLocation = branchLocation;
        this.branchManager = branchManager;
    }

    //setter and getter for branchid
    public int getBranchId() {
        return branchId;
    }
    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    //setter and getter for branchName
    public String getBranchName() {
        return branchName;
    }
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    //setter and getters for branchCode
    public String getBranchCode() {
        return branchCode;
    }
    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    //setters and getter for branchLocation
    public String getBranchLocation() {
        return branchLocation;
    }
    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }

    //setters and getter for branchManager
    public String getBranchManager() {
        return branchManager;
    }
    public void setBranchManager(String branchManager) {
        this.branchManager = branchManager;
    }

    public void getBranchInformation(){
        System.out.println("================================");
        System.out.println("Branch Id: " + branchId);
        System.out.println("Branch Name: " + branchName);
        System.out.println("Branch Code: " + branchCode);
        System.out.println("Branch Location: " + branchLocation);
        System.out.println("Branch Manager: " + branchManager);
        System.out.println("=================================");
    }

}
