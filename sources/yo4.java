// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
