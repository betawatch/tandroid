// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class x1 {
    public boolean b(zl0 zl0Var) {
        return this instanceof dm0;
    }

    public boolean c() {
        return this instanceof mpe;
    }

    public abstract zl0 e();

    public boolean f() {
        return this instanceof dm0;
    }

    public ck2 h(cq3 cq3Var) {
        char charAt;
        int i = cq3Var.e;
        String str = cq3Var.a;
        if (cq3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = cq3Var.c + cq3Var.g;
        int i3 = i2 + 1;
        String str2 = cq3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new ck2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(dr5 dr5Var) {
    }
}
