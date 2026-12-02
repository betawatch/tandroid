// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
