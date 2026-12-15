// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zp4 extends ImageButton {
    public final /* synthetic */ eq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp4(eq4 eq4Var, Context context) {
        super(context);
        this.a = eq4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
