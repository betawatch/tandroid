// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z54 extends ImageView {
    public final /* synthetic */ i84 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z54(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j74 j74Var;
        int action = motionEvent.getAction();
        i84 i84Var = this.a;
        if (action == 0) {
            i84Var.T1 = true;
            i84Var.U1 = false;
            cm.g3(new k43((Object) i84Var, v18.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            i84Var.T1 = false;
            if (!i84Var.U1 && (j74Var = i84Var.x1) != null && j74Var.l()) {
                try {
                    i84Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
