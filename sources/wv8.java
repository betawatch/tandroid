// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw8 b;

    public /* synthetic */ wv8(gw8 gw8Var, byte b) {
        this.a = b;
        this.b = gw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw8 gw8Var = this.b;
        switch (b) {
            case 0:
                gw8Var.b();
                break;
            case 1:
                gw8Var.c();
                break;
            case 2:
                gw8Var.f(false);
                break;
            default:
                gw8Var.d();
                break;
        }
    }
}
