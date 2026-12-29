// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp7 b;

    public /* synthetic */ zo7(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.A();
                break;
            case 1:
                bp7Var.a();
                break;
            default:
                bp7Var.p(true);
                break;
        }
    }
}
