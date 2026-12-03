// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z87 extends voc {
    public final /* synthetic */ u97 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z87(u97 u97Var, Context context, q97 q97Var) {
        super(context, q97Var);
        this.W = u97Var;
    }

    @Override // voc, android.view.View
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
                o97 o97Var = (o97) view;
                if (o97Var.a == 0) {
                    z = o97Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // voc
    public final void t() {
        View view = this.e[0];
        if (view instanceof o97) {
            ((o97) view).e.U();
        }
    }

    @Override // voc
    public final void v(boolean z) {
        u97 u97Var = this.W;
        u97Var.e.setSelectedTab(u97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof o97) {
            ((o97) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof o97) {
            ((o97) view2).e.F();
        }
    }
}
