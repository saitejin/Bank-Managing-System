package entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Details {

    @Id
    private long accountnumber;

    private double accountbalance;

    private String customername;

    private String branchname;


    public long getaccountnumber() {
        return accountnumber;
    }

    public void setaccountnumber(long accountnumber) {
        this.accountnumber = accountnumber;
    }

    public double getaccountbalance() {
        return accountbalance;
    }

    public void setaccountbalance(double accountbalance) {
        this.accountbalance = accountbalance;
    }

    public String getcustomername() {
        return customername;
    }

    public void setcustomername(String customername) {
        this.customername = customername;
    }

    public String getBranchname() {
        return branchname;
    }

    public void setBranchname(String branchname) {
        this.branchname = branchname;
    }
}