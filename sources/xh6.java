// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xh6(ii6 ii6Var, int i, byte b) {
        this.a = b;
        this.b = ii6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ii6 ii6Var = this.b;
        switch (b) {
            case 0:
                ii6Var.P = false;
                ii6Var.j(i);
                break;
            case 1:
                ii6Var.P = false;
                ii6Var.j(i);
                break;
            case 2:
                ii6Var.Z0(i, null, true, null);
                break;
            default:
                ii6Var.Z0(i, null, true, null);
                break;
        }
    }
}
