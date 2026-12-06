// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr4 b;

    public /* synthetic */ xr4(yr4 yr4Var, byte b) {
        this.a = b;
        this.b = yr4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yr4 yr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = yr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                yr4Var.a();
                View view = yr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && yr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    yr4Var.h = true;
                    break;
                }
                break;
        }
    }
}
