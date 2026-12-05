// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vt0 extends q08 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt0(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                zt0 zt0Var = (zt0) obj;
                wt0 wt0Var = zt0Var.a0;
                if (wt0Var != null && !wt0Var.isFocusable()) {
                    zt0Var.a0.setFocusable(true);
                    zt0Var.a0.setFocusableInTouchMode(true);
                    int G1 = zt0Var.e.G1(1);
                    if (G1 >= 0 && G1 < zt0Var.e.g3.E.size()) {
                        zt0Var.e.G0();
                        zt0Var.e.C0(G1);
                    }
                    zt0Var.a0.requestFocus();
                }
                break;
            default:
                jk1 jk1Var = (jk1) obj;
                fhc fhcVar = jk1Var.X0;
                wt0 wt0Var2 = jk1Var.O0;
                if (wt0Var2 != null && !wt0Var2.isFocusable()) {
                    wt0Var2.setFocusable(true);
                    wt0Var2.setFocusableInTouchMode(true);
                    int G12 = fhcVar.G1(3);
                    if (G12 >= 0 && G12 < fhcVar.g3.E.size()) {
                        fhcVar.G0();
                        fhcVar.C0(G12);
                    }
                    wt0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
