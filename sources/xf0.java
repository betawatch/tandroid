// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xf0(sz4 sz4Var, Object obj, byte b) {
        this.a = b;
        this.b = sz4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sz4 sz4Var = this.b;
        switch (b) {
            case 0:
                if (sz4Var.a == 0) {
                    sz4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = sz4Var.a - 1;
                sz4Var.a = i;
                if (i == 0) {
                    sz4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
