// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class x5a implements GestureDetector.OnGestureListener {
    public final /* synthetic */ s6a a;

    public x5a(s6a s6aVar) {
        this.a = s6aVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        s6a s6aVar = this.a;
        s6aVar.d.abortAnimation();
        ValueAnimator valueAnimator = s6aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            s6aVar.N.cancel();
            s6aVar.N = null;
        }
        s6aVar.M = false;
        s6aVar.P.x = false;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s6a s6aVar = this.a;
        s6aVar.d.fling((int) s6aVar.e, 0, (int) (-f), 0, (int) s6aVar.f, (int) s6aVar.h, 0, 0);
        s6aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s6a s6aVar = this.a;
        float f3 = s6aVar.e + f;
        s6aVar.e = f3;
        float f4 = s6aVar.f;
        if (f3 < f4) {
            s6aVar.e = f4;
            f3 = f4;
        }
        float f5 = s6aVar.h;
        if (f3 > f5) {
            s6aVar.e = f5;
        }
        s6aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        s6a s6aVar = this.a;
        ArrayList arrayList = s6aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            y5a y5aVar = (y5a) arrayList.get(i);
            if (((y5a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = s6aVar.L;
                int i3 = y5aVar.b;
                if (i2 != i3) {
                    s6aVar.c(i3, true, false);
                } else {
                    s6aVar.O.k(false);
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
