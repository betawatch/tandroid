// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp0 b;

    public /* synthetic */ yo0(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                bp0Var.dismiss();
                break;
            default:
                bp0Var.onBackPressed();
                break;
        }
    }
}
