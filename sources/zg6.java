// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zg6(kh6 kh6Var, int i, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.P = false;
                kh6Var.j(i);
                break;
            case 1:
                kh6Var.P = false;
                kh6Var.j(i);
                break;
            case 2:
                kh6Var.Z0(i, null, true, null);
                break;
            default:
                kh6Var.Z0(i, null, true, null);
                break;
        }
    }
}
