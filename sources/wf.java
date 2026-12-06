// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        ef9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                wd wdVar = (wd) obj2;
                uf ufVar = (uf) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && wdVar.isShowing()) {
                    ufVar.r(wdVar, 0);
                    break;
                }
                break;
            case 1:
                pk1 pk1Var = (pk1) obj2;
                l9b l9bVar = (l9b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    wj1 wj1Var = new wj1(pk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = wj1Var;
                    pk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new xj1(pk1Var, l9bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                r82 r82Var = (r82) obj;
                t82 t82Var = (t82) ((v30) obj2).e;
                iwb iwbVar = t82Var.L;
                if (i == 5) {
                    View G = iwbVar.G(r82Var);
                    U = G != null ? iwbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - t82Var.F0;
                        int i3 = t82Var.b0;
                        if (i2 != i3 - 1) {
                            ef9 L = iwbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof to8) {
                                    ((to8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < t82Var.V) {
                            t82Var.c0();
                        } else {
                            t82Var.d.j(r82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                no8 no8Var = (no8) obj;
                qo8 qo8Var = ((oo8) obj2).d;
                if (i == 5) {
                    iwb iwbVar2 = qo8Var.c;
                    View G2 = iwbVar2.G(no8Var);
                    U = G2 != null ? iwbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - qo8Var.o0;
                        int i5 = qo8Var.E;
                        if (i4 != i5 - 1) {
                            ef9 L2 = qo8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof to8) {
                                    ((to8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < qo8Var.n) {
                            qo8Var.h0();
                        } else {
                            ul.v1(no8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
