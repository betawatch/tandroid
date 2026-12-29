// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe8 b;

    public /* synthetic */ vd8(fe8 fe8Var, byte b) {
        this.a = b;
        this.b = fe8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fe8 fe8Var = this.b;
        switch (b) {
            case 0:
                if (fe8Var.K) {
                    fe8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                fe8Var.h();
                break;
            default:
                int i = fe8.u0;
                fe8Var.h();
                break;
        }
    }
}
