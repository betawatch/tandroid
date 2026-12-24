// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c49 b;

    public /* synthetic */ x39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                to2 to2Var = c49Var.h;
                if (to2Var != null) {
                    to2Var.close();
                    break;
                }
                break;
            default:
                c49Var.a();
                break;
        }
    }
}
