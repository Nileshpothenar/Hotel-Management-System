package Service;

import java.util.List;
import dao.AdminDAO;
import Model.Admin;

public class AdminServiceImpl implements IAdminService {

    private AdminDAO adminDAO = new AdminDAO();

    @Override
    public boolean addAdmin(Admin admin) {
        return adminDAO.addAdmin(admin);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminDAO.getAdmins();
    }

    @Override
    public boolean deleteAdmin(int adminId) {
        return adminDAO.deleteAdmin(adminId);
    }
}
