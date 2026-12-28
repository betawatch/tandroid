// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ q2a c;
    public final /* synthetic */ String d;

    public /* synthetic */ wn1(yv1 yv1Var, q2a q2aVar, String str, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = q2aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        q2a q2aVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(yv1Var).i(ki6.M0(2131745899, null)).j();
                break;
            case 1:
                yv1Var.getClass();
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(yv1Var).i(ki6.M0(2131742645, null)).j();
                break;
            case 2:
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(yv1Var).i(ki6.M0(2131752496, null)).j();
                break;
            default:
                q2aVar.dismiss();
                nm.g("@".concat(str));
                u41.b0(yv1Var).i(ki6.M0(2131743114, null)).j();
                break;
        }
    }
}
