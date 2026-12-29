// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i49 b;

    public /* synthetic */ y39(i49 i49Var, byte b) {
        this.a = b;
        this.b = i49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i49 i49Var = this.b;
        switch (b) {
            case 0:
                i49Var.c();
                break;
            case 1:
                i49Var.d();
                break;
            case 2:
                i49Var.g(false);
                break;
            default:
                i49Var.e();
                break;
        }
    }
}
