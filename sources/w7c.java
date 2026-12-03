// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w7c {
    public static final String c;
    public static final String d;
    public final q7c a;
    public final is5 b;

    static {
        String str = gic.a;
        c = "0";
        d = "1";
    }

    public w7c(q7c q7cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= q7cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = q7cVar;
        this.b = is5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w7c.class == obj.getClass()) {
            w7c w7cVar = (w7c) obj;
            if (this.a.equals(w7cVar.a) && this.b.equals(w7cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public w7c(q7c q7cVar, int i) {
        this(q7cVar, is5.u(Integer.valueOf(i)));
    }
}
