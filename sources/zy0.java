// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zy0 extends View implements bwb {
    public final /* synthetic */ bz0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy0(bz0 bz0Var, Context context) {
        super(context);
        this.a = bz0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.n);
        setTranslationY(am.n);
    }

    @Override // bwb
    public final void updateColors() {
        bz0 bz0Var = this.a;
        Paint paint = bz0Var.d;
        try {
            mz0 mz0Var = bz0Var.a;
            if (mz0Var != null) {
                int e = mz0Var.e(jwb.x0(null, jwb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    am.r3(bz0Var, e, true, null);
                    am.l3(bz0Var, am.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
