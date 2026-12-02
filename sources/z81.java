// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ z81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.l0(false);
                break;
            default:
                w91Var.c0();
                break;
        }
    }
}
