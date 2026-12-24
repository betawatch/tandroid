// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class y1 {
    public boolean b(ql0 ql0Var) {
        return this instanceof ul0;
    }

    public boolean c() {
        return this instanceof pub;
    }

    public abstract ql0 e();

    public boolean f() {
        return this instanceof ul0;
    }

    public an2 h(ps3 ps3Var) {
        char charAt;
        int i = ps3Var.e;
        String str = ps3Var.a;
        if (ps3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = ps3Var.c + ps3Var.g;
        int i3 = i2 + 1;
        String str2 = ps3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new an2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(pw5 pw5Var) {
    }
}
