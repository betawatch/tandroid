// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip3 b;

    public /* synthetic */ zo3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                ip3Var.d(null);
                break;
            case 1:
                ip3Var.g = true;
                ip3Var.d(null);
                break;
            case 2:
                ip3Var.d(null);
                break;
            default:
                ip3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
