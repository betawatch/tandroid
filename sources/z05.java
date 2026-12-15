// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;

    public /* synthetic */ z05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.n.setVisibility(8);
                break;
            case 1:
                if (!i15Var.B) {
                    i15Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                i15Var.b.presentFragment(new j9b());
                break;
            case 3:
                i15Var.b.presentFragment(new urb());
                break;
            case 4:
                if (!i15Var.A) {
                    i15Var.i.setVisibility(8);
                }
                i15Var.f.a.z0();
                break;
            default:
                i15Var.f();
                break;
        }
    }
}
