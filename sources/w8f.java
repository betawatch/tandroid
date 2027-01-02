// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w8f {
    public static final w8f b;
    public static final String c;
    public final xp5 a;

    static {
        sn4 sn4Var = xp5.b;
        b = new w8f(da9.e);
        String str = ojf.a;
        c = "0";
    }

    public w8f(da9 da9Var) {
        this.a = xp5.q(da9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            xp5 xp5Var = this.a;
            if (i2 >= xp5Var.size()) {
                return false;
            }
            v8f v8fVar = (v8f) xp5Var.get(i2);
            boolean[] zArr = v8fVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (v8fVar.b.c == i) {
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
        if (obj == null || w8f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((w8f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
