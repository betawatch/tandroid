// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec4 b;

    public /* synthetic */ zb4(ec4 ec4Var, byte b) {
        this.a = b;
        this.b = ec4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ec4 ec4Var = this.b;
        switch (b) {
            case 0:
                ec4Var.a0 = false;
                ec4Var.W = true;
                ec4Var.h();
                break;
            default:
                ec4Var.post(new zb4(ec4Var, b2));
                break;
        }
    }
}
