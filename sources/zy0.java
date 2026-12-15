// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zy0 extends View implements zxb {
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

    @Override // zxb
    public final void updateColors() {
        bz0 bz0Var = this.a;
        Paint paint = bz0Var.d;
        try {
            mz0 mz0Var = bz0Var.a;
            if (mz0Var != null) {
                int e = mz0Var.e(gyb.v0(null, gyb.U6, false));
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

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
