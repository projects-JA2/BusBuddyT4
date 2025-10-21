package za.ca.cput.service.shuttleOperatorService;

import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.IService;

import java.util.List;

public interface IShuttleOperatorService extends IService<ShuttleOperator, Long> {
    List<ShuttleOperator> getAll();
}
