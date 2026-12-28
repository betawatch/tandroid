// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        kg9 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                ze zeVar = (ze) obj2;
                xg xgVar = (xg) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && zeVar.isShowing()) {
                    xgVar.u(zeVar, 0);
                    break;
                }
                break;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                z9b z9bVar = (z9b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    fk1 fk1Var = new fk1(yk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = fk1Var;
                    yk1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new gk1(yk1Var, z9bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                l82 l82Var = (l82) obj;
                o82 o82Var = (o82) ((m82) obj2).e;
                qje qjeVar = o82Var.O;
                if (i == 5) {
                    View I = qjeVar.I(l82Var);
                    W = I != null ? qjeVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - o82Var.I0;
                        int i3 = o82Var.e0;
                        if (i2 != i3 - 1) {
                            kg9 N = qjeVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof lq8) {
                                    ((lq8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < o82Var.b0) {
                            o82Var.d0();
                        } else {
                            o82Var.d.j(l82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                fq8 fq8Var = (fq8) obj;
                iq8 iq8Var = ((gq8) obj2).d;
                if (i == 5) {
                    qje qjeVar2 = iq8Var.c;
                    View I2 = qjeVar2.I(fq8Var);
                    W = I2 != null ? qjeVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - iq8Var.r0;
                        int i5 = iq8Var.H;
                        if (i4 != i5 - 1) {
                            kg9 N2 = iq8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof lq8) {
                                    ((lq8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < iq8Var.n) {
                            iq8Var.p0();
                        } else {
                            nm.x1(fq8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
