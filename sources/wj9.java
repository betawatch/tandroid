// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wj9(hl9 hl9Var, int i, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.g4(i);
                break;
            case 1:
                hl9Var.f4(i);
                break;
            case 2:
                hl9Var.h4(i);
                break;
            default:
                hl9Var.scrollBy(0, i);
                break;
        }
    }
}
