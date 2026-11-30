// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class vq5 {
    public lm6 a;
    public dk6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        lm6 lm6Var = this.a;
        lm6Var.g = this.d;
        String c = lm6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public dk6 b() {
        String a = a(ua0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String n = ks2.n(1, 1, a);
            dn5 dn5Var = new dn5("mailto:".concat(n), str, b);
            dn5Var.b(new fnb(n));
            return dn5Var;
        }
        String a2 = a(ua0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = ks2.n(1, 1, a2);
        dn5 dn5Var2 = new dn5(n2, str, b);
        dn5Var2.b(new fnb(n2));
        return dn5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        lm6 lm6Var = this.a;
        lm6Var.g = this.d;
        lm6Var.c(lm6.k);
        this.d = this.a.g;
    }

    public final fnb e(String str) {
        this.a.getClass();
        return new fnb(str);
    }
}
