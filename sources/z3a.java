// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z3a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ trb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ f5a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3a(f5a f5aVar, Context context, boolean z, boolean z2, trb trbVar, Integer num) {
        super(context);
        this.h = f5aVar;
        this.c = z;
        this.d = z2;
        this.e = trbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        f5a f5aVar = this.h;
        if (!f5aVar.R0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (!this.c) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        boolean z = this.d;
        Paint paint = this.b;
        if (z) {
            xrb.m(paint);
        }
        paint.setColor(xrb.v0(xrb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + hl.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (f5aVar.m()) {
            rectF = hl.P;
            rectF.set((width - (f5aVar.b1 * width)) + getPaddingLeft(), se4.A(1.0f, f5aVar.c1, height, getPaddingTop()), ((width2 - width) * f5aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = hl.P;
            rectF.set((width - (f5aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * f5aVar.b1) + getPaddingLeft() + width, (height * f5aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
