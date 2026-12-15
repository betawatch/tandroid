// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ybc {
    public static final String c;
    public static final String d;
    public final sbc a;
    public final wu5 b;

    static {
        String str = gmc.a;
        c = "0";
        d = "1";
    }

    public ybc(sbc sbcVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= sbcVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = sbcVar;
        this.b = wu5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ybc.class == obj.getClass()) {
            ybc ybcVar = (ybc) obj;
            if (this.a.equals(ybcVar.a) && this.b.equals(ybcVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public ybc(sbc sbcVar, int i) {
        this(sbcVar, wu5.u(Integer.valueOf(i)));
    }
}
