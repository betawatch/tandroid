// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei4 b;

    public /* synthetic */ zh4(ei4 ei4Var, byte b) {
        this.a = b;
        this.b = ei4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ei4 ei4Var = this.b;
        switch (b) {
            case 0:
                ei4Var.a0 = false;
                ei4Var.W = true;
                ei4Var.g();
                break;
            default:
                ei4Var.post(new zh4(ei4Var, b2));
                break;
        }
    }
}
