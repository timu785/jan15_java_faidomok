package program;

import hu.szamalk.idomok.FaIdom;
import hu.szamalk.idomok.Gomb;
import hu.szamalk.idomok.Hasab;

import java.util.ArrayList;
import java.util.List;

public class FaIdomok {
    private List<FaIdom> idomok = new ArrayList<FaIdom>();

    public FaIdomok() {
        idomok.add(new Gomb(2));
        idomok.add(new Hasab(4, 2, 5));
    }

    public void run() {
        //System.out.println(osszSuly());
    }

    public void ujIdom(FaIdom idom) {
        idomok.add(new Gomb(20));
    }

    public double osszSuly() {
        double ossz = 0;

        for (FaIdom faIdom : idomok)
        {
            ossz += faIdom.suly();
        }
        return ossz;
    }

    public double osszGombSuly() {
        return 0.0;
    }

    public FaIdom minV() {
        return null;
    }

    public FaIdom maxV() {
        return null;
    }

    public List<FaIdom> getIdomok() {
        return idomok;
    }
}
