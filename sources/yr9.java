// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yr9(ht9 ht9Var, int i, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.m4(i);
                break;
            case 1:
                ht9Var.l4(i);
                break;
            case 2:
                ht9Var.n4(i);
                break;
            default:
                ht9Var.scrollBy(0, i);
                break;
        }
    }
}
