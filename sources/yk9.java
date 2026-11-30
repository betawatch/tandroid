// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ yk9(em9 em9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.c3(mk0Var);
                break;
            case 1:
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof aq9) {
                    aq9 aq9Var = (aq9) F1;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                em9Var.c3(mk0Var);
                break;
            case 3:
                em9Var.b3(mk0Var, true);
                break;
            case 4:
                em9Var.b3(mk0Var, false);
                break;
            case 5:
                em9Var.b3(mk0Var, true);
                break;
            case 6:
                em9Var.c3(mk0Var);
                break;
            case 7:
                em9Var.a3(mk0Var, false);
                break;
            case 8:
                em9Var.a3(mk0Var, true);
                break;
            case 9:
                em9Var.a3(mk0Var, true);
                break;
            case 10:
                em9Var.c3(mk0Var);
                break;
            case 11:
                em9Var.b3(mk0Var, false);
                break;
            case 12:
                em9Var.a3(mk0Var, true);
                break;
            case 13:
                KeyEvent.Callback F12 = em9Var.F1(mk0Var);
                if (F12 instanceof xpb) {
                    em9Var.v3.a0(0, 0, (xpb) F12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback F13 = em9Var.F1(mk0Var);
                if (F13 instanceof xpb) {
                    em9Var.v3.a0(0, F13 instanceof aq9 ? ((aq9) F13).getEditText().length() : 0, (xpb) F13);
                    break;
                }
                break;
            case 15:
                em9Var.e3(mk0Var);
                break;
            case 16:
                em9Var.c3(mk0Var);
                break;
            case 17:
                View F14 = em9Var.F1(mk0Var);
                if (!(F14 instanceof aq9)) {
                    if (F14 instanceof np9) {
                        np9 np9Var = (np9) F14;
                        if (np9Var.getGrid().getChildCount() > 0) {
                            View childAt = np9Var.getGrid().getChildAt(0);
                            if (childAt instanceof qp9) {
                                ((qp9) childAt).a.O();
                                break;
                            }
                        }
                    }
                } else {
                    aq9 aq9Var2 = (aq9) F14;
                    aq9Var2.A();
                    aq9Var2.getEditText().setSelection(aq9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                em9Var.d3(mk0Var);
                break;
            case 19:
                View F15 = em9Var.F1(mk0Var);
                if (F15 instanceof hj9) {
                    ((hj9) F15).d.O();
                    break;
                }
                break;
            case 20:
                em9Var.d3(mk0Var);
                break;
            case 21:
                View F16 = em9Var.F1(mk0Var);
                if (F16 instanceof aq9) {
                    aq9 aq9Var3 = (aq9) F16;
                    aq9Var3.A();
                    aq9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                em9Var.g5(mk0Var, "");
                break;
            case 23:
                em9Var.d3(mk0Var);
                break;
            case 24:
                View F17 = em9Var.F1(mk0Var);
                if (F17 instanceof aq9) {
                    aq9 aq9Var4 = (aq9) F17;
                    aq9Var4.A();
                    aq9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                em9Var.c3(mk0Var);
                break;
            case 26:
                em9Var.c3(mk0Var);
                break;
            case 27:
                em9Var.c3(mk0Var);
                break;
            case 28:
                em9Var.c3(mk0Var);
                break;
            default:
                em9Var.c3(mk0Var);
                break;
        }
    }
}
