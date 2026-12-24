// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ x51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.performHapticFeedback(3, 2);
                break;
            default:
                d51Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
