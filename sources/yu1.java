// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu1 b;

    public /* synthetic */ yu1(zu1 zu1Var, byte b) {
        this.a = b;
        this.b = zu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu1 zu1Var = this.b;
        switch (b) {
            case 0:
                du1 du1Var = zu1Var.L.e0;
                if (du1Var != null) {
                    du1Var.X0 = false;
                    i12 i12Var = du1Var.Y0;
                    if (i12Var != null) {
                        i12Var.s(false);
                        break;
                    }
                }
                break;
            default:
                du1 du1Var2 = zu1Var.L.e0;
                if (du1Var2 != null) {
                    du1Var2.u1();
                    break;
                }
                break;
        }
    }
}
