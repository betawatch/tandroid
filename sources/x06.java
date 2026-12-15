// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x06 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ z06 b;

    public x06(z06 z06Var) {
        this.b = z06Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        fh9 V;
        if (this.a) {
            z06 z06Var = this.b;
            View m = z06Var.m(motionEvent);
            w06 w06Var = z06Var.y;
            if (m == null || (V = z06Var.I.V(m)) == null) {
                return;
            }
            RecyclerView recyclerView = z06Var.I;
            int f = w06Var.f(recyclerView, V);
            WeakHashMap weakHashMap = trc.a;
            if ((w06Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = z06Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    z06Var.d = x;
                    z06Var.e = y;
                    z06Var.r = 0.0f;
                    z06Var.n = 0.0f;
                    if (w06Var.l()) {
                        z06Var.q(V, 2);
                    }
                }
            }
        }
    }
}
