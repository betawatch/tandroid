// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ l4a c;
    public final /* synthetic */ String d;

    public /* synthetic */ xn1(yv1 yv1Var, l4a l4aVar, String str, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = l4aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        l4a l4aVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131745866, null)).j();
                break;
            case 1:
                yv1Var.getClass();
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131742610, null)).j();
                break;
            case 2:
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131752496, null)).j();
                break;
            default:
                l4aVar.dismiss();
                nm.g("@".concat(str));
                v41.b0(yv1Var).i(fj6.M0(2131743080, null)).j();
                break;
        }
    }
}
