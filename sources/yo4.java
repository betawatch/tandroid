// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yo4 extends ImageButton {
    public final /* synthetic */ dp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(dp4 dp4Var, Context context) {
        super(context);
        this.a = dp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
