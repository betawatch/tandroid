// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zy0 extends View implements xxb {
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.n);
        setTranslationY(bm.n);
    }

    @Override // xxb
    public final void updateColors() {
        bz0 bz0Var = this.a;
        Paint paint = bz0Var.d;
        try {
            mz0 mz0Var = bz0Var.a;
            if (mz0Var != null) {
                int e = mz0Var.e(eyb.v0(null, eyb.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    bm.r3(bz0Var, e, true, null);
                    bm.l3(bz0Var, bm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
