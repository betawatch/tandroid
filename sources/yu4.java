// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yu4 extends ImageButton {
    public final /* synthetic */ dv4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu4(dv4 dv4Var, Context context) {
        super(context);
        this.a = dv4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
