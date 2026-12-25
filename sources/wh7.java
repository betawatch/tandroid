// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wh7 extends o4d {
    public final /* synthetic */ si7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh7(si7 si7Var, Context context, oi7 oi7Var) {
        super(context, oi7Var);
        this.c0 = si7Var;
    }

    @Override // o4d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.c0.f.e;
            if (i >= viewArr.length) {
                z = false;
                break;
            }
            View view = viewArr[i];
            if (view != null) {
                mi7 mi7Var = (mi7) view;
                if (mi7Var.a == 0) {
                    z = mi7Var.e.i;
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

    @Override // o4d
    public final void u() {
        View view = this.e[0];
        if (view instanceof mi7) {
            ((mi7) view).e.U();
        }
    }

    @Override // o4d
    public final void w(boolean z) {
        si7 si7Var = this.c0;
        si7Var.e.setSelectedTab(si7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof mi7) {
            ((mi7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof mi7) {
            ((mi7) view2).e.F();
        }
    }
}
