// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class wf1 extends jpa {
    public final /* synthetic */ yf1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(yf1 yf1Var, Context context) {
        super(context, null);
        this.g0 = yf1Var;
    }

    public final void X(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        yf1 yf1Var = this.g0;
        if (yf1Var.w.c1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, yf1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, yf1Var.w.getY());
        yf1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = yf1Var.w.getChildCount();
            fu fuVar = yf1Var.w;
            if (i >= childCount) {
                fuVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = fuVar.getChildAt(i);
            RectF rectF2 = yf1Var.Q0;
            if (rectF == null || yf1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), yf1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), yf1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof ec2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    ec2 ec2Var = (ec2) childAt;
                    if (ec2Var.L0()) {
                        canvas.save();
                        canvas.translate(0.0f, ec2Var.W);
                        ec2Var.M0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    yf1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (ec2Var.l2()) {
                        canvas.save();
                        canvas.translate(ec2Var.getX(), ec2Var.getY());
                        ec2Var.i1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof fl1;
                    fu fuVar2 = yf1Var.w;
                    if (z2) {
                        fuVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((fl1) childAt).K(canvas);
                        canvas.restore();
                    } else {
                        fuVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }
}
