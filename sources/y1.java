// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class y1 {
    public boolean b(el0 el0Var) {
        return this instanceof il0;
    }

    public boolean c() {
        return this instanceof wnb;
    }

    public abstract el0 e();

    public boolean f() {
        return this instanceof il0;
    }

    public hm2 h(nr3 nr3Var) {
        char charAt;
        int i = nr3Var.e;
        String str = nr3Var.a;
        if (nr3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = nr3Var.c + nr3Var.g;
        int i3 = i2 + 1;
        String str2 = nr3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new hm2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(mt5 mt5Var) {
    }
}
