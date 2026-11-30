// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xz9 extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ g0a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz9(g0a g0aVar, Context context) {
        super(context);
        this.d = g0aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = xrb.p1(0.15f, xrb.v0(xrb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = l89.S;
        l89.h(rectF, hl.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            g0a g0aVar = this.d;
            if (i5 >= g0aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, g0aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, g0aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
