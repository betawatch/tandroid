// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
