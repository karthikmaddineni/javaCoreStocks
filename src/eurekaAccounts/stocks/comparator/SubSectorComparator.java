package eurekaAccounts.stocks.comparator;

import eurekaAccounts.stocks.vo.SubSectorVO;

import java.util.Comparator;

public class SubSectorComparator implements Comparator<SubSectorVO> {
    @Override
    public int compare(SubSectorVO o1, SubSectorVO o2) {
        if(o1.getSubSectorName() == o2.getSubSectorName()){
            return 0;
        }else if(o2.getSubSectorName().equals(o1.getSubSectorName())){
            return -1;
        }else {
            return 1;
        }
    }
}
