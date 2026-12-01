// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wz8(zz8 zz8Var, int i, byte b) {
        this.a = b;
        this.b = zz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zz8 zz8Var = this.b;
        switch (b) {
            case 0:
                zz8Var.b.e(i, zz8Var.d.i(i));
                break;
            default:
                zz8Var.b.e(i, zz8Var.d.i(i));
                break;
        }
    }
}
