// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al9 b;

    public /* synthetic */ xk9(al9 al9Var, byte b) {
        this.a = b;
        this.b = al9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        al9 al9Var = this.b;
        switch (b) {
            case 0:
                al9Var.T0();
                break;
            default:
                al9Var.Z1.O(true);
                am.g3(new xk9(al9Var, (byte) 0), 150L);
                break;
        }
    }
}
