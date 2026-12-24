// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vy0 extends View implements h0c {
    public final /* synthetic */ xy0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy0(xy0 xy0Var, Context context) {
        super(context);
        this.a = xy0Var;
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

    @Override // h0c
    public final void updateColors() {
        xy0 xy0Var = this.a;
        Paint paint = xy0Var.d;
        try {
            iz0 iz0Var = xy0Var.a;
            if (iz0Var != null) {
                int e = iz0Var.e(p0c.v0(null, p0c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    bm.s3(xy0Var, e, true, null);
                    bm.m3(xy0Var, bm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
