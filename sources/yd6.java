// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class yd6 extends umc {
    public static final pi5 d = new pi5(21);
    public final kta b = new kta();
    public boolean c = false;

    @Override // umc
    public final void b() {
        kta ktaVar = this.b;
        int i = ktaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            xd6 xd6Var = (xd6) ktaVar.b[i2];
            fed fedVar = xd6Var.l;
            fedVar.b();
            fedVar.c = true;
            z31 z31Var = xd6Var.n;
            if (z31Var != null) {
                xd6Var.h(z31Var);
            }
            xd6 xd6Var2 = fedVar.a;
            if (xd6Var2 == null) {
                rmb.g("No listener register");
                return;
            }
            if (xd6Var2 != xd6Var) {
                te6.i("Attempting to unregister the wrong listener");
                return;
            }
            fedVar.a = null;
            fedVar.d = true;
            fedVar.b = false;
            fedVar.c = false;
            fedVar.e = false;
        }
        int i3 = ktaVar.c;
        Object[] objArr = ktaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        ktaVar.c = 0;
    }
}
