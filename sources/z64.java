// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z64 extends ImageView {
    public final /* synthetic */ i94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z64(i94 i94Var, Context context) {
        super(context);
        this.a = i94Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j84 j84Var;
        int action = motionEvent.getAction();
        i94 i94Var = this.a;
        if (action == 0) {
            i94Var.T1 = true;
            i94Var.U1 = false;
            an.i3(new e53((Object) i94Var, q28.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            i94Var.T1 = false;
            if (!i94Var.U1 && (j84Var = i94Var.x1) != null && j84Var.l()) {
                try {
                    i94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
