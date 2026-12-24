// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class yi1 extends i6b {
    public final /* synthetic */ aj1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi1(aj1 aj1Var, Context context) {
        super(context, null);
        this.a0 = aj1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        aj1 aj1Var = this.a0;
        if (aj1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, aj1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, aj1Var.w.getY());
        aj1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = aj1Var.w.getChildCount();
            ew ewVar = aj1Var.w;
            if (i >= childCount) {
                ewVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = ewVar.getChildAt(i);
            RectF rectF2 = aj1Var.T0;
            if (rectF == null || aj1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), aj1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), aj1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof eg2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    eg2 eg2Var = (eg2) childAt;
                    if (eg2Var.M0()) {
                        canvas.save();
                        canvas.translate(0.0f, eg2Var.c0);
                        eg2Var.N0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    aj1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (eg2Var.s2()) {
                        canvas.save();
                        canvas.translate(eg2Var.getX(), eg2Var.getY());
                        eg2Var.j1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof fo1;
                    ew ewVar2 = aj1Var.w;
                    if (z2) {
                        ewVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((fo1) childAt).I(canvas);
                        canvas.restore();
                    } else {
                        ewVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }
}
