// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yv5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ zv5 b;

    public yv5(zv5 zv5Var) {
        this.b = zv5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        z89 W;
        if (this.a) {
            zv5 zv5Var = this.b;
            View m = zv5Var.m(motionEvent);
            xv5 xv5Var = zv5Var.y;
            if (m == null || (W = zv5Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = zv5Var.L;
            int f = xv5Var.f(recyclerView, W);
            WeakHashMap weakHashMap = eqf.a;
            if ((xv5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = zv5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    zv5Var.d = x;
                    zv5Var.e = y;
                    zv5Var.r = 0.0f;
                    zv5Var.n = 0.0f;
                    if (xv5Var.l()) {
                        zv5Var.q(W, 2);
                    }
                }
            }
        }
    }
}
