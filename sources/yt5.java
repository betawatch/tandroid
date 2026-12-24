// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ yt5(au5 au5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = au5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        au5 au5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                au5Var.h.u.remove(au5Var.a.e);
                bm.g3(new yt5(au5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                tt5 tt5Var = au5Var.a;
                if (!booleanValue) {
                    xw7.f(tt5Var.o).k(xw7.b2, tt5Var.e, 2);
                    break;
                } else {
                    xw7.f(tt5Var.o).k(xw7.a2, tt5Var.e, tt5Var.p);
                    break;
                }
        }
    }
}
