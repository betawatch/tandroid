// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yn0 implements ry5 {
    public static final yn0 a = new yn0();
    public static final to8 b = new to8("kotlin.Boolean", so8.b);

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (x40Var.a) {
            x40Var.k(String.valueOf(booleanValue));
        } else {
            ((mk1) ((n41) x40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        boolean z;
        boolean z2;
        hm6 hm6Var = (hm6) gtiVar.d;
        int H = hm6Var.H();
        String str = (String) hm6Var.f;
        if (H == str.length()) {
            hm6.s(hm6Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(H) == '\"') {
            H++;
            z = true;
        } else {
            z = false;
        }
        int D = hm6Var.D(H);
        if (D >= str.length() || D == -1) {
            hm6.s(hm6Var, "EOF", 0, 6);
            throw null;
        }
        int i = D + 1;
        int charAt = str.charAt(D) | ' ';
        if (charAt == 102) {
            hm6Var.i(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                hm6.s(hm6Var, "Expected valid boolean literal prefix, but had '" + hm6Var.p() + '\'', 0, 6);
                throw null;
            }
            hm6Var.i(i, "rue");
            z2 = true;
        }
        if (z) {
            if (hm6Var.b == str.length()) {
                hm6.s(hm6Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(hm6Var.b) != '\"') {
                hm6.s(hm6Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            hm6Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // ry5
    public final u7a d() {
        return b;
    }
}
