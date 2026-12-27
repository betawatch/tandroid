// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class x1 {
    public boolean b(en0 en0Var) {
        return this instanceof in0;
    }

    public boolean c() {
        return this instanceof hkd;
    }

    public abstract en0 e();

    public boolean f() {
        return this instanceof in0;
    }

    public yo2 h(bw3 bw3Var) {
        char charAt;
        int i = bw3Var.e;
        String str = bw3Var.a;
        if (bw3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = bw3Var.c + bw3Var.g;
        int i3 = i2 + 1;
        String str2 = bw3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new yo2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(x16 x16Var) {
    }
}
