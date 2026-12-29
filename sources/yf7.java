// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ p7d c;

    public /* synthetic */ yf7(mk7 mk7Var, p7d p7dVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = p7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p7d p7dVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                if (p7dVar != null) {
                    mk7Var.w5 = p7dVar;
                    mk7Var.getNotificationCenter().k(ex7.a6, new Object[0]);
                    break;
                }
                break;
            default:
                ei7 ei7Var = mk7Var.v5;
                if (p7dVar != null) {
                    mk7Var.w5 = p7dVar;
                    mk7Var.getNotificationCenter().k(ex7.a6, new Object[0]);
                }
                nm.r(ei7Var);
                nm.i3(ei7Var, 3600010L);
                break;
        }
    }
}
