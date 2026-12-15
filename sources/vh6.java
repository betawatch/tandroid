// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz5 b;
    public final /* synthetic */ ei6 c;

    public /* synthetic */ vh6(sz5 sz5Var, ei6 ei6Var, byte b) {
        this.a = b;
        this.b = sz5Var;
        this.c = ei6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei6 ei6Var = this.c;
        sz5 sz5Var = this.b;
        switch (b) {
            case 0:
                sz5Var.run();
                ei6Var.a();
                break;
            default:
                sz5Var.run();
                ei6Var.a();
                break;
        }
    }
}
