// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class y1 {
    public boolean b(ql0 ql0Var) {
        return this instanceof ul0;
    }

    public boolean c() {
        return this instanceof oqb;
    }

    public abstract ql0 e();

    public boolean f() {
        return this instanceof ul0;
    }

    public qm2 h(xr3 xr3Var) {
        char charAt;
        int i = xr3Var.e;
        String str = xr3Var.a;
        if (xr3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = xr3Var.c + xr3Var.g;
        int i3 = i2 + 1;
        String str2 = xr3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new qm2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(gv5 gv5Var) {
    }
}
