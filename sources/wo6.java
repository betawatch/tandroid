// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp6 b;

    public /* synthetic */ wo6(bp6 bp6Var, byte b) {
        this.a = b;
        this.b = bp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v45 v45Var;
        y45[] y45VarArr;
        byte b = this.a;
        bp6 bp6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (v45Var = bp6Var.X) != null) {
                    v45Var.c.d = 0L;
                    bp6Var.Y.c.d = 0L;
                    bp6Var.e0();
                    break;
                }
                break;
            case 1:
                am.E2(bp6Var.U);
                break;
            case 2:
                bp6Var.q0();
                break;
            case 3:
                ta1.l0(bp6Var);
                break;
            case 4:
                bp6Var.r0();
                break;
            case 5:
                new fr7(bp6Var, bp6Var.getParentActivity()).show();
                break;
            case 6:
                bp6Var.presentFragment(new ta1(ku2.k("needFinishFragment", false)));
                break;
            case 7:
                bp6Var.i0();
                break;
            case 8:
                bp6Var.j0(false);
                break;
            default:
                if (bp6Var.getParentActivity() != null && (y45VarArr = bp6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (bp6Var.b.getWidth() - ((y45VarArr[5].getX() + bp6Var.J.getX()) + r0.getWidth()))) / am.p;
                    xl5 xl5Var = new xl5(bp6Var.getParentActivity(), 3);
                    bp6Var.U = xl5Var;
                    xl5Var.setTranslationY(am.M(4.0f) + (-bp6Var.P));
                    bp6Var.U.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                    bp6Var.U.q(false);
                    bp6Var.U.j(true);
                    bp6Var.U.u(jh6.M0(2131743873, null));
                    bp6Var.U.o(1.0f, (-width) + 7.33f);
                    bp6Var.b.addView(bp6Var.U, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    xl5 xl5Var2 = bp6Var.U;
                    xl5Var2.r0 = new wo6(bp6Var, (byte) 1);
                    xl5Var2.d = 8000L;
                    xl5Var2.w();
                    zl5.r.b();
                    break;
                }
                break;
        }
    }
}
