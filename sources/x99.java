// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba9 b;

    public /* synthetic */ x99(ba9 ba9Var, byte b) {
        this.a = b;
        this.b = ba9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ba9 ba9Var = this.b;
        switch (b) {
            case 0:
                if (ba9Var.h == null && ba9Var.d != null && !ba9Var.isFinished && ba9Var.getParentActivity() != null) {
                    ba9Var.o0(ba9Var.d.H0(), 0.0f, true);
                    ba9Var.h.setVisibility(4);
                    h24 h24Var = ba9Var.y;
                    if (h24Var != null) {
                        h24Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                h24 h24Var2 = ba9Var.y;
                if (h24Var2 != null) {
                    h24Var2.invalidate();
                }
                ba9Var.v0();
                break;
            default:
                ba9Var.t0();
                break;
        }
    }
}
