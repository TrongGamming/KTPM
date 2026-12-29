package fpoly;

public class ChuoiTienIch {
    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        return s.equalsIgnoreCase(daoNguoc(s));
    }

    public int demNguyenAm(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if ("aeiouyAEIOUY".indexOf(c) >= 0) count++;
        }
        return count;
    }
}
