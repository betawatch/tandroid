// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;
    public final /* synthetic */ cz c;

    public /* synthetic */ y78(a88 a88Var, cz czVar, byte b) {
        this.a = b;
        this.b = a88Var;
        this.c = czVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz czVar = this.c;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.p(czVar, true);
                break;
            default:
                a88Var.f.f(new y78(a88Var, czVar, (byte) 0));
                break;
        }
    }
}
