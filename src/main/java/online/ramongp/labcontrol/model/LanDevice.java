package online.ramongp.labcontrol.model;

public class LanDevice {
    private String ipAddress;
    private String macAddress;
    private Boolean registered;
    private Boolean sshEnabled;
    private String computerName;
    private Boolean connected;

    public LanDevice(String ipAddress, String macAddress, Boolean registered, Boolean sshEnabled, String computerName) {
        this.ipAddress = ipAddress;
        this.macAddress = macAddress;
        this.registered = registered;
        this.sshEnabled = sshEnabled;
        this.computerName = computerName;
        this.connected = false;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public Boolean getRegistered() {
        return registered;
    }

    public void setRegistered(Boolean registered) {
        this.registered = registered;
    }

    public Boolean getSshEnabled() {
        return sshEnabled;
    }

    public void setSshEnabled(Boolean sshEnabled) {
        this.sshEnabled = sshEnabled;
    }

    public String getComputerName() {
        return computerName;
    }

    public void setComputerName(String computerName) {
        this.computerName = computerName;
    }

    public Boolean getConnected() {
        return connected;
    }

    public void setConnected(Boolean connected) {
        this.connected = connected;
    }
}
