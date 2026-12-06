// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w71 extends View implements kvb {
    public Paint a;
    public Paint b;
    public float c;
    public zm d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), this.a);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = svb.N6;
            paint.setColor(svb.x0(null, i, false));
            this.b.setColor(svb.r1(0.2f, svb.x0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
