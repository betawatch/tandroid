// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        ci9 W;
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
                zk1 zk1Var = (zk1) obj2;
                sbb sbbVar = (sbb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    gk1 gk1Var = new gk1(zk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = gk1Var;
                    zk1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new hk1(zk1Var, sbbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                m82 m82Var = (m82) obj;
                p82 p82Var = (p82) ((n82) obj2).e;
                ome omeVar = p82Var.O;
                if (i == 5) {
                    View I = omeVar.I(m82Var);
                    W = I != null ? omeVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - p82Var.I0;
                        int i3 = p82Var.e0;
                        if (i2 != i3 - 1) {
                            ci9 N = omeVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof ds8) {
                                    ((ds8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < p82Var.b0) {
                            p82Var.d0();
                        } else {
                            p82Var.d.j(m82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                xr8 xr8Var = (xr8) obj;
                as8 as8Var = ((yr8) obj2).d;
                if (i == 5) {
                    ome omeVar2 = as8Var.c;
                    View I2 = omeVar2.I(xr8Var);
                    W = I2 != null ? omeVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - as8Var.r0;
                        int i5 = as8Var.H;
                        if (i4 != i5 - 1) {
                            ci9 N2 = as8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof ds8) {
                                    ((ds8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < as8Var.n) {
                            as8Var.p0();
                        } else {
                            nm.x1(xr8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
