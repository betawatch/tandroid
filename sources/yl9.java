// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm9 b;

    public /* synthetic */ yl9(cm9 cm9Var, byte b) {
        this.a = b;
        this.b = cm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm9 cm9Var = this.b;
        switch (b) {
            case 0:
                ul9 ul9Var = cm9Var.c;
                if (!ul9Var.k.isEmpty()) {
                    ul9Var.k.clear();
                    ul9Var.r();
                    break;
                }
                break;
            case 1:
                ul9 ul9Var2 = cm9Var.c;
                if (!ul9Var2.l.isEmpty()) {
                    ul9Var2.l.clear();
                    ul9Var2.r();
                    break;
                }
                break;
            case 2:
                ul9 ul9Var3 = cm9Var.c;
                if (!ul9Var3.m.isEmpty()) {
                    ul9Var3.m.clear();
                    ul9Var3.r();
                    break;
                }
                break;
            case 3:
                cm9Var.c.w(tl9.b);
                break;
            case 4:
                cm9Var.c.w(tl9.d);
                break;
            default:
                cm9Var.c.w(tl9.e);
                break;
        }
    }
}
