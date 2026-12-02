// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vy0 extends a {
    public final /* synthetic */ wra I1;
    public final /* synthetic */ zy0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy0(zy0 zy0Var, Context context, wra wraVar) {
        super(context, null);
        this.J1 = zy0Var;
        this.I1 = wraVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zy0 zy0Var = this.J1;
        if (zy0Var.B1 && zy0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.Q0();
    }
}
