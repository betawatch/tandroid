// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class wo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ wo5(yo5 yo5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = yo5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        yo5 yo5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                yo5Var.h.u.remove(yo5Var.a.e);
                hm.c3(new wo5(yo5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                ro5 ro5Var = yo5Var.a;
                if (!booleanValue) {
                    op7.f(ro5Var.o).k(op7.Z1, ro5Var.e, 2);
                    break;
                } else {
                    op7.f(ro5Var.o).k(op7.Y1, ro5Var.e, ro5Var.p);
                    break;
                }
        }
    }
}
