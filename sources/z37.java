// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;

    public /* synthetic */ z37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.e();
                break;
            case 1:
                i47.k(i47Var.q, true, true);
                break;
            default:
                i47Var.e();
                break;
        }
    }
}
