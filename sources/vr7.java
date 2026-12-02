// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es7 b;

    public /* synthetic */ vr7(es7 es7Var, byte b) {
        this.a = b;
        this.b = es7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                es7Var.c();
                break;
            case 1:
                es7Var.getClass();
                es7Var.i = new vr7(es7Var, (byte) 2);
                break;
            default:
                es7Var.o();
                break;
        }
    }
}
