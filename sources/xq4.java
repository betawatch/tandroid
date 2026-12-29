// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xq4 extends ImageButton {
    public final /* synthetic */ cr4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq4(cr4 cr4Var, Context context) {
        super(context);
        this.a = cr4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
