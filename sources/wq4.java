// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wq4 extends ImageButton {
    public final /* synthetic */ br4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(br4 br4Var, Context context) {
        super(context);
        this.a = br4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
