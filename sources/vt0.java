// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vt0 extends iz7 {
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
                    int H1 = zt0Var.e.H1(1);
                    if (H1 >= 0 && H1 < zt0Var.e.g3.E.size()) {
                        zt0Var.e.G0();
                        zt0Var.e.C0(H1);
                    }
                    zt0Var.a0.requestFocus();
                }
                break;
            default:
                kk1 kk1Var = (kk1) obj;
                qfc qfcVar = kk1Var.X0;
                wt0 wt0Var2 = kk1Var.O0;
                if (wt0Var2 != null && !wt0Var2.isFocusable()) {
                    wt0Var2.setFocusable(true);
                    wt0Var2.setFocusableInTouchMode(true);
                    int H12 = qfcVar.H1(3);
                    if (H12 >= 0 && H12 < qfcVar.g3.E.size()) {
                        qfcVar.G0();
                        qfcVar.C0(H12);
                    }
                    wt0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
