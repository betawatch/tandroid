// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k88 b;

    public /* synthetic */ z78(k88 k88Var, byte b) {
        this.a = b;
        this.b = k88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k88 k88Var = this.b;
        switch (b) {
            case 0:
                if (k88Var.H) {
                    k88Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                k88Var.h();
                break;
            default:
                int i = k88.r0;
                k88Var.h();
                break;
        }
    }
}
