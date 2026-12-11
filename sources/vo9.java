// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ vo9(cq9 cq9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                cq9Var.g3(wl0Var);
                break;
            case 1:
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof xt9) {
                    xt9 xt9Var = (xt9) J1;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                cq9Var.g3(wl0Var);
                break;
            case 3:
                cq9Var.f3(wl0Var, true);
                break;
            case 4:
                cq9Var.f3(wl0Var, false);
                break;
            case 5:
                cq9Var.f3(wl0Var, true);
                break;
            case 6:
                cq9Var.g3(wl0Var);
                break;
            case 7:
                cq9Var.e3(wl0Var, false);
                break;
            case 8:
                cq9Var.e3(wl0Var, true);
                break;
            case 9:
                cq9Var.e3(wl0Var, true);
                break;
            case 10:
                cq9Var.g3(wl0Var);
                break;
            case 11:
                cq9Var.f3(wl0Var, false);
                break;
            case 12:
                cq9Var.e3(wl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = cq9Var.J1(wl0Var);
                if (J12 instanceof kub) {
                    cq9Var.w3.a0(0, 0, (kub) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = cq9Var.J1(wl0Var);
                if (J13 instanceof kub) {
                    cq9Var.w3.a0(0, J13 instanceof xt9 ? ((xt9) J13).getEditText().length() : 0, (kub) J13);
                    break;
                }
                break;
            case 15:
                cq9Var.i3(wl0Var);
                break;
            case 16:
                cq9Var.g3(wl0Var);
                break;
            case 17:
                View J14 = cq9Var.J1(wl0Var);
                if (!(J14 instanceof xt9)) {
                    if (J14 instanceof kt9) {
                        kt9 kt9Var = (kt9) J14;
                        if (kt9Var.getGrid().getChildCount() > 0) {
                            View childAt = kt9Var.getGrid().getChildAt(0);
                            if (childAt instanceof nt9) {
                                ((nt9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    xt9 xt9Var2 = (xt9) J14;
                    xt9Var2.A();
                    xt9Var2.getEditText().setSelection(xt9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                cq9Var.h3(wl0Var);
                break;
            case 19:
                View J15 = cq9Var.J1(wl0Var);
                if (J15 instanceof dn9) {
                    ((dn9) J15).d.P();
                    break;
                }
                break;
            case 20:
                cq9Var.h3(wl0Var);
                break;
            case 21:
                View J16 = cq9Var.J1(wl0Var);
                if (J16 instanceof xt9) {
                    xt9 xt9Var3 = (xt9) J16;
                    xt9Var3.A();
                    xt9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                cq9Var.k5(wl0Var, "");
                break;
            case 23:
                cq9Var.h3(wl0Var);
                break;
            case 24:
                View J17 = cq9Var.J1(wl0Var);
                if (J17 instanceof xt9) {
                    xt9 xt9Var4 = (xt9) J17;
                    xt9Var4.A();
                    xt9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                cq9Var.g3(wl0Var);
                break;
            case 26:
                cq9Var.g3(wl0Var);
                break;
            case 27:
                cq9Var.g3(wl0Var);
                break;
            case 28:
                cq9Var.g3(wl0Var);
                break;
            default:
                cq9Var.g3(wl0Var);
                break;
        }
    }
}
