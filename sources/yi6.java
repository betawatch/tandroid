// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;

    public /* synthetic */ yi6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                cj6Var.b();
                break;
            case 1:
                cj6Var.v(new bwe(), false);
                break;
            default:
                cj6Var.c();
                break;
        }
    }
}
