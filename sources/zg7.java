// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zg7(fw2 fw2Var, int i, byte b) {
        this.a = b;
        this.b = fw2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.accept(Integer.valueOf(i));
                break;
            default:
                fw2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
