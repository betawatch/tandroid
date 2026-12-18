// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vt4 extends ImageButton {
    public final /* synthetic */ au4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt4(au4 au4Var, Context context) {
        super(context);
        this.a = au4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
