// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta1 b;

    public /* synthetic */ x91(ta1 ta1Var, byte b) {
        this.a = b;
        this.b = ta1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ta1 ta1Var = this.b;
        switch (b) {
            case 0:
                ta1Var.m0(false);
                break;
            default:
                ta1Var.d0();
                break;
        }
    }
}
