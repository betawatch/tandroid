// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ vy9(iz9 iz9Var, Exception exc, byte b) {
        this.a = b;
        this.b = iz9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        iz9 iz9Var = this.b;
        switch (b) {
            case 0:
                iz9Var.l(exc);
                break;
            case 1:
                iz9Var.l(exc);
                break;
            case 2:
                iz9Var.l(exc);
                break;
            default:
                iz9Var.l(exc);
                break;
        }
    }
}
