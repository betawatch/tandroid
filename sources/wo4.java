// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wo4 extends ImageButton {
    public final /* synthetic */ bp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo4(bp4 bp4Var, Context context) {
        super(context);
        this.a = bp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
