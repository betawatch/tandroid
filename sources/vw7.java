// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw7 b;

    public /* synthetic */ vw7(yw7 yw7Var, byte b) {
        this.a = b;
        this.b = yw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yw7 yw7Var = this.b;
        switch (b) {
            case 0:
                yw7Var.j0();
                break;
            default:
                yw7Var.i0();
                break;
        }
    }
}
