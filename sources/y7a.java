// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y7a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ewb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ e9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7a(e9a e9aVar, Context context, boolean z, boolean z2, ewb ewbVar, Integer num) {
        super(context);
        this.h = e9aVar;
        this.c = z;
        this.d = z2;
        this.e = ewbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        e9a e9aVar = this.h;
        if (!e9aVar.R0) {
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
            jwb.m(paint);
        }
        paint.setColor(jwb.w0(jwb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + am.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (e9aVar.m()) {
            rectF = am.P;
            rectF.set((width - (e9aVar.b1 * width)) + getPaddingLeft(), ah4.A(1.0f, e9aVar.c1, height, getPaddingTop()), ((width2 - width) * e9aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = am.P;
            rectF.set((width - (e9aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * e9aVar.b1) + getPaddingLeft() + width, (height * e9aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, am.M(12.0f), am.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
