// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn7 b;

    public /* synthetic */ wn7(yn7 yn7Var, byte b) {
        this.a = b;
        this.b = yn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn7 yn7Var = this.b;
        switch (b) {
            case 0:
                yn7Var.A();
                break;
            case 1:
                yn7Var.a();
                break;
            default:
                yn7Var.p(true);
                break;
        }
    }
}
