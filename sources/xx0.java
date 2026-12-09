// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xx0 extends zw0 {
    public final /* synthetic */ byte U0;
    public final /* synthetic */ Object V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xx0(Object obj, Context context, iwb iwbVar, int i, byte b) {
        super(i, iwbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override // zw0
    public final void B(boolean z, String str) {
        switch (this.U0) {
            case 0:
                fy0 fy0Var = (fy0) this.V0;
                Paint paint = fy0Var.R;
                if (z) {
                    fy0Var.j();
                    fy0Var.Z0.a(fy0Var.o() ? fy0Var.x0.e : bkc.r(xi7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J))), str);
                    fy0Var.Z0.b(bm.B(paint.getColor()) <= 0.721f, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                    fy0Var.Y0 = str;
                }
                zw zwVar = fy0Var.Z0;
                fy0Var.X0 = z;
                bm.W3(zwVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // zw0
    public final void H(vw0 vw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                fy0Var.x.setWebView(vw0Var);
                ft0 ft0Var = fy0Var.D0;
                if (ft0Var != null) {
                    ft0Var.k = vw0Var;
                }
                fy0Var.o0.setWebView(vw0Var);
                fy0Var.K();
                break;
            default:
                ((a42) obj).U.setWebView(vw0Var);
                break;
        }
    }

    @Override // zw0
    public final void I(vw0 vw0Var) {
        switch (this.U0) {
            case 0:
                fy0 fy0Var = (fy0) this.V0;
                ft0 ft0Var = fy0Var.D0;
                if (ft0Var != null && ft0Var.k == vw0Var) {
                    ft0Var.k = null;
                    ft0Var.b();
                }
                fy0Var.o0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    a42 a42Var = (a42) this.V0;
                    if (!a42Var.c0) {
                        a42Var.c0 = true;
                        a42Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
