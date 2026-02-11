import com.george.dao.impl.AdmissionDaoImpl;
import com.george.dao.impl.NoticeDaoImpl;
import com.george.model.AdmissionRequest;
import com.george.model.Notice;

public class test {
    public static void main(String args[]){
        AdmissionDaoImpl admissionDao = new AdmissionDaoImpl();
        AdmissionRequest admissionRequest = new AdmissionRequest(0,"aalok","kumar","singh","2/2/2002","male",4,"skdjfla","kdj","djd","9812","dafjla","dkjfjs","pending");
        System.out.println(admissionDao.save(admissionRequest));
    }
}
