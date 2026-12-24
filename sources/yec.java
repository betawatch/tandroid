// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yec {
    public static final String c;
    public static final String d;
    public final sec a;
    public final lv5 b;

    static {
        String str = spc.a;
        c = "0";
        d = "1";
    }

    public yec(sec secVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= secVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = secVar;
        this.b = lv5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yec.class == obj.getClass()) {
            yec yecVar = (yec) obj;
            if (this.a.equals(yecVar.a) && this.b.equals(yecVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public yec(sec secVar, int i) {
        this(secVar, lv5.u(Integer.valueOf(i)));
    }
}
