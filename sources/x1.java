// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class x1 {
    public boolean b(im0 im0Var) {
        return this instanceof mm0;
    }

    public boolean c() {
        return this instanceof ege;
    }

    public abstract im0 e();

    public boolean f() {
        return this instanceof mm0;
    }

    public lm2 h(ct3 ct3Var) {
        char charAt;
        int i = ct3Var.e;
        String str = ct3Var.a;
        if (ct3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = ct3Var.c + ct3Var.g;
        int i3 = i2 + 1;
        String str2 = ct3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new lm2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(lw5 lw5Var) {
    }
}
