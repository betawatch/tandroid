// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm7 b;

    public /* synthetic */ vm7(xm7 xm7Var, byte b) {
        this.a = b;
        this.b = xm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm7 xm7Var = this.b;
        switch (b) {
            case 0:
                xm7Var.z();
                break;
            case 1:
                xm7Var.a();
                break;
            default:
                xm7Var.o(true);
                break;
        }
    }
}
