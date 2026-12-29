// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex8 b;

    public /* synthetic */ yw8(ex8 ex8Var, byte b) {
        this.a = b;
        this.b = ex8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex8 ex8Var = this.b;
        switch (b) {
            case 0:
                xl2 xl2Var = ex8Var.h;
                if (xl2Var != null) {
                    xl2Var.close();
                    break;
                }
                break;
            default:
                ex8Var.a();
                break;
        }
    }
}
