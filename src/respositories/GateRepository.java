package respositories;

import models.Gate;
import models.GateTypes;
import models.Operator;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class GateRepository {
    Map<Integer, Gate> gates;

    public GateRepository() {
        gates = new TreeMap<>();
        Gate dummyGate = new Gate("1", GateTypes.ENTRY, new Operator("ABC", 101));
        gates.put(dummyGate.getId(), dummyGate);
    }

    public Optional<Gate> findById(int gateId) {
        return Optional.ofNullable(gates.get(gateId));
    }

}
