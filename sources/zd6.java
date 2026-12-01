// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class zd6 extends qmc {
    public static final qi5 d = new qi5(21);
    public final jta b = new jta();
    public boolean c = false;

    @Override // qmc
    public final void b() {
        jta jtaVar = this.b;
        int i = jtaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            yd6 yd6Var = (yd6) jtaVar.b[i2];
            eed eedVar = yd6Var.l;
            eedVar.b();
            eedVar.c = true;
            z31 z31Var = yd6Var.n;
            if (z31Var != null) {
                yd6Var.h(z31Var);
            }
            yd6 yd6Var2 = eedVar.a;
            if (yd6Var2 == null) {
                qmb.g("No listener register");
                return;
            }
            if (yd6Var2 != yd6Var) {
                ue6.j("Attempting to unregister the wrong listener");
                return;
            }
            eedVar.a = null;
            eedVar.d = true;
            eedVar.b = false;
            eedVar.c = false;
            eedVar.e = false;
        }
        int i3 = jtaVar.c;
        Object[] objArr = jtaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        jtaVar.c = 0;
    }
}
