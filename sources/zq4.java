// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar4 b;

    public /* synthetic */ zq4(ar4 ar4Var, byte b) {
        this.a = b;
        this.b = ar4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar4 ar4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ar4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ar4Var.a();
                View view = ar4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ar4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ar4Var.h = true;
                    break;
                }
                break;
        }
    }
}
