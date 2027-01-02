// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zz9 extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ave e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ d1a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz9(d1a d1aVar, Context context, boolean z, boolean z2, ave aveVar, Integer num) {
        super(context);
        this.h = d1aVar;
        this.c = z;
        this.d = z2;
        this.e = aveVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        d1a d1aVar = this.h;
        if (!d1aVar.U0) {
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
            eve.m(paint);
        }
        paint.setColor(eve.u0(eve.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + pm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (d1aVar.l()) {
            rectF = pm.P;
            rectF.set((width - (d1aVar.e1 * width)) + getPaddingLeft(), vd4.A(1.0f, d1aVar.f1, height, getPaddingTop()), ((width2 - width) * d1aVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = pm.P;
            rectF.set((width - (d1aVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * d1aVar.e1) + getPaddingLeft() + width, (height * d1aVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
