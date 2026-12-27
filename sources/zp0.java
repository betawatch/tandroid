// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq0 b;

    public /* synthetic */ zp0(oq0 oq0Var, byte b) {
        this.a = b;
        this.b = oq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq0 oq0Var = this.b;
        switch (b) {
            case 0:
                oq0Var.a(null);
                break;
            default:
                an.h3(new zp0(oq0Var, (byte) 0));
                break;
        }
    }
}
