// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j92 b;

    public /* synthetic */ z82(j92 j92Var, byte b) {
        this.a = b;
        this.b = j92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                j92 j92Var2 = this.b;
                j92Var2.W(true, 2147483646, 0, 0L, false);
                ta7 ta7Var = j92Var2.l0;
                if (ta7Var != null) {
                    ta7Var.f(false);
                    j92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                j92 j92Var3 = this.b;
                j92Var3.W(false, 0, 0, 0L, false);
                ta7 ta7Var2 = j92Var3.l0;
                if (ta7Var2 != null) {
                    ta7Var2.f(true);
                    j92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!ygc.h(j92Var.J).p()) {
                    new dq8(j92Var.d.k1, j92Var.getContext(), j92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (j92Var.a0 && j92Var.c0 == null && j92Var.d0 == 0) {
                    j92Var.p0();
                    break;
                }
                break;
            case 4:
                do9 do9Var = j92Var.L;
                if (do9Var != null) {
                    do9Var.setSendEnabled(j92Var.K.P3());
                    break;
                }
                break;
            default:
                j92Var.x0();
                break;
        }
    }
}
