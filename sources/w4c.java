// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w4c {
    public static final w4c b;
    public static final String c;
    public final op5 a;

    static {
        mp5 mp5Var = op5.b;
        b = new w4c(rb9.e);
        String str = xec.a;
        c = "0";
    }

    public w4c(rb9 rb9Var) {
        this.a = op5.q(rb9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            op5 op5Var = this.a;
            if (i2 >= op5Var.size()) {
                return false;
            }
            v4c v4cVar = (v4c) op5Var.get(i2);
            boolean[] zArr = v4cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (v4cVar.b.c == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w4c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((w4c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
