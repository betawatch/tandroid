// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xl9(in9 in9Var, int i, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.k4(i);
                break;
            case 1:
                in9Var.j4(i);
                break;
            case 2:
                in9Var.l4(i);
                break;
            default:
                in9Var.scrollBy(0, i);
                break;
        }
    }
}
