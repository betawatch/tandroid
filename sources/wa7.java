// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wa7 extends mrc {
    public final /* synthetic */ rb7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa7(rb7 rb7Var, Context context, nb7 nb7Var) {
        super(context, nb7Var);
        this.W = rb7Var;
    }

    @Override // mrc, android.view.View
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
                lb7 lb7Var = (lb7) view;
                if (lb7Var.a == 0) {
                    z = lb7Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return B(motionEvent);
    }

    @Override // mrc
    public final void t() {
        View view = this.e[0];
        if (view instanceof lb7) {
            ((lb7) view).e.U();
        }
    }

    @Override // mrc
    public final void v(boolean z) {
        rb7 rb7Var = this.W;
        rb7Var.e.setSelectedTab(rb7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof lb7) {
            ((lb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof lb7) {
            ((lb7) view2).e.F();
        }
    }
}
