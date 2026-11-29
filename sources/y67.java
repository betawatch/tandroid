// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y67 extends xlc {
    public final /* synthetic */ t77 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y67(t77 t77Var, Context context, p77 p77Var) {
        super(context, p77Var);
        this.W = t77Var;
    }

    @Override // xlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.W.f.e;
            if (i >= viewArr.length) {
                z = false;
                break;
            }
            View view = viewArr[i];
            if (view != null) {
                n77 n77Var = (n77) view;
                if (n77Var.a == 0) {
                    z = n77Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return C(motionEvent);
    }

    @Override // xlc
    public final void v() {
        View view = this.e[0];
        if (view instanceof n77) {
            ((n77) view).e.U();
        }
    }

    @Override // xlc
    public final void x(boolean z) {
        t77 t77Var = this.W;
        t77Var.e.setSelectedTab(t77Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof n77) {
            ((n77) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof n77) {
            ((n77) view2).e.F();
        }
    }
}
