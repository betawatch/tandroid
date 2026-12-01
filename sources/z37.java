// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
