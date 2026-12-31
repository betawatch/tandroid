// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp0 b;

    public /* synthetic */ vo0(kp0 kp0Var, byte b) {
        this.a = b;
        this.b = kp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp0 kp0Var = this.b;
        switch (b) {
            case 0:
                kp0Var.a(null);
                break;
            default:
                pm.h3(new vo0(kp0Var, (byte) 0));
                break;
        }
    }
}
