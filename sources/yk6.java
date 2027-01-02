// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl6 b;

    public /* synthetic */ yk6(dl6 dl6Var, byte b) {
        this.a = b;
        this.b = dl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o25 o25Var;
        r25[] r25VarArr;
        byte b = this.a;
        dl6 dl6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (o25Var = dl6Var.a0) != null) {
                    o25Var.c.d = 0L;
                    dl6Var.b0.c.d = 0L;
                    dl6Var.e0();
                    break;
                }
                break;
            case 1:
                pm.F2(dl6Var.X);
                break;
            case 2:
                dl6Var.x0();
                break;
            case 3:
                fa1.s0(dl6Var);
                break;
            case 4:
                dl6Var.y0();
                break;
            case 5:
                new xm7(dl6Var, dl6Var.getParentActivity()).show();
                break;
            case 6:
                dl6Var.presentFragment(new fa1(sr2.m("needFinishFragment", false)));
                break;
            case 7:
                dl6Var.k0();
                break;
            case 8:
                dl6Var.l0(false);
                break;
            default:
                if (dl6Var.getParentActivity() != null && (r25VarArr = dl6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (dl6Var.b.getWidth() - ((r25VarArr[5].getX() + dl6Var.M.getX()) + r0.getWidth()))) / pm.p;
                    yh5 yh5Var = new yh5(dl6Var.getParentActivity(), 3);
                    dl6Var.X = yh5Var;
                    yh5Var.setTranslationY(pm.M(4.0f) + (-dl6Var.S));
                    dl6Var.X.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                    dl6Var.X.r(false);
                    dl6Var.X.j(true);
                    dl6Var.X.v(md6.M0(2131743652, null));
                    dl6Var.X.p(1.0f, (-width) + 7.33f);
                    dl6Var.b.addView(dl6Var.X, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    yh5 yh5Var2 = dl6Var.X;
                    yh5Var2.u0 = new yk6(dl6Var, (byte) 1);
                    yh5Var2.d = 8000L;
                    yh5Var2.y();
                    ai5.r.b();
                    break;
                }
                break;
        }
    }
}
