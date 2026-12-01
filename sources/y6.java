// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ y6(r7 r7Var, int i, byte b) {
        this.a = b;
        this.b = r7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r7 r7Var = this.b;
        switch (b) {
            case 0:
                if (r7Var.b.getSwipeBack() != null) {
                    r7Var.b.getSwipeBack().e(i);
                    break;
                }
                break;
            default:
                if (r7Var.b.getSwipeBack() != null) {
                    r7Var.b.getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }
}
