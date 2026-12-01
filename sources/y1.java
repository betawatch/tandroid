// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class y1 {
    public boolean b(sk0 sk0Var) {
        return this instanceof wk0;
    }

    public boolean c() {
        return this instanceof dnb;
    }

    public abstract sk0 e();

    public boolean f() {
        return this instanceof wk0;
    }

    public tl2 h(uq3 uq3Var) {
        char charAt;
        int i = uq3Var.e;
        String str = uq3Var.a;
        if (uq3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = uq3Var.c + uq3Var.g;
        int i3 = i2 + 1;
        String str2 = uq3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new tl2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(ts5 ts5Var) {
    }
}
