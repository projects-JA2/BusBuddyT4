package za.ca.cput.service.adminService;

import za.ca.cput.domain.Admin;
import za.ca.cput.service.IService;

import java.util.List;


public interface IAdminService extends IService<Admin, Long> {
    List<Admin> getAll();
}

