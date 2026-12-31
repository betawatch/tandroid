// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vy0 extends View implements tue {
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.n);
        setTranslationY(pm.n);
    }

    @Override // tue
    public final void updateColors() {
        xy0 xy0Var = this.a;
        Paint paint = xy0Var.d;
        try {
            jz0 jz0Var = xy0Var.a;
            if (jz0Var != null) {
                int e = jz0Var.e(ave.v0(null, ave.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    pm.t3(xy0Var, e, true, null);
                    pm.n3(xy0Var, pm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
