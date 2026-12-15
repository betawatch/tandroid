// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs7 b;

    public /* synthetic */ zr7(fs7 fs7Var, byte b) {
        this.a = b;
        this.b = fs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs7 fs7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(fs7Var.h1);
                break;
            default:
                bm.H3(fs7Var.i1.getEditText());
                break;
        }
    }
}
