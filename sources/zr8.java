// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs8 b;

    public /* synthetic */ zr8(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs8 fs8Var = this.b;
        switch (b) {
            case 0:
                kk2 kk2Var = fs8Var.h;
                if (kk2Var != null) {
                    kk2Var.close();
                    break;
                }
                break;
            default:
                fs8Var.a();
                break;
        }
    }
}
