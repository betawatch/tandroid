// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x9c {
    public static final x9c b;
    public static final String c;
    public final ys5 a;

    static {
        ws5 ws5Var = ys5.b;
        b = new x9c(ig9.e);
        String str = dkc.a;
        c = "0";
    }

    public x9c(ig9 ig9Var) {
        this.a = ys5.q(ig9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            ys5 ys5Var = this.a;
            if (i2 >= ys5Var.size()) {
                return false;
            }
            w9c w9cVar = (w9c) ys5Var.get(i2);
            boolean[] zArr = w9cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (w9cVar.b.c == i) {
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
        if (obj == null || x9c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((x9c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
