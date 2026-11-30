// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
