// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp4 b;

    public /* synthetic */ wp4(xp4 xp4Var, byte b) {
        this.a = b;
        this.b = xp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xp4 xp4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = xp4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                xp4Var.a();
                View view = xp4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && xp4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    xp4Var.h = true;
                    break;
                }
                break;
        }
    }
}
