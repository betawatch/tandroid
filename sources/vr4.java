// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr4 b;

    public /* synthetic */ vr4(wr4 wr4Var, byte b) {
        this.a = b;
        this.b = wr4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wr4 wr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = wr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                wr4Var.a();
                View view = wr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && wr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    wr4Var.h = true;
                    break;
                }
                break;
        }
    }
}
