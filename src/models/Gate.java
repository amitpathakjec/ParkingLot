package models;

import java.util.List;
import java.util.Optional;

public class Gate extends BaseModel {
    private int id;
    private String gateNumber;
    private GateTypes gateType;
    private Operator operator;

    public Gate() {
    }

    public Gate(String gateNumber, GateTypes gateType, Operator operator) {
        this.gateNumber = gateNumber;
        this.gateType = gateType;
        this.operator = operator;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getGateNumber() {
        return gateNumber;
    }

    public void setGateNumber(String gateNumber) {
        this.gateNumber = gateNumber;
    }

    public GateTypes getGateType() {
        return gateType;
    }

    public void setGateType(GateTypes gateType) {
        this.gateType = gateType;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }
}
