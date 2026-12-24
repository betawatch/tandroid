// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;

    public /* synthetic */ zr9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                es9 es9Var = fs9Var.a;
                if (es9Var != null) {
                    es9Var.D();
                    break;
                }
                break;
            case 1:
                fs9Var.c.a(fs9Var.r);
                ds9 ds9Var = fs9Var.d;
                ds9Var.getClass();
                ds9Var.postRunnable(new cs9(ds9Var, (byte) 1));
                fs9Var.d = null;
                break;
            default:
                fs9Var.c.q(fs9Var.y);
                break;
        }
    }
}
