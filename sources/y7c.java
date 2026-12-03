// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y7c {
    public static final y7c d = new y7c(new w02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = hic.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public y7c(w02 w02Var) {
        this.a = w02Var.a;
        this.b = w02Var.b;
        this.c = w02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y7c.class == obj.getClass()) {
            y7c y7cVar = (y7c) obj;
            if (this.a == y7cVar.a && this.b == y7cVar.b && this.c == y7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
