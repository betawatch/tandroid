// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xo4 extends ImageButton {
    public final /* synthetic */ cp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(cp4 cp4Var, Context context) {
        super(context);
        this.a = cp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
