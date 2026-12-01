// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di8 b;

    public /* synthetic */ zh8(di8 di8Var, byte b) {
        this.a = b;
        this.b = di8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di8 di8Var = this.b;
        switch (b) {
            case 0:
                di8Var.d();
                break;
            default:
                di8Var.f();
                break;
        }
    }
}
