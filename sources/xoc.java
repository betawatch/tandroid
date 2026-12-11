// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xoc extends View {
    public ShapeDrawable a;
    public Drawable b;
    public StaticLayout c;
    public TextPaint d;
    public long e;
    public float f;
    public float h;
    public boolean n;
    public int r;

    public final void a(boolean z) {
        this.n = z;
        invalidate();
    }

    public final void b() {
        int i;
        Drawable drawable = this.b;
        this.d.setColor(jwb.x0(null, jwb.gg, false));
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            i = jwb.hg;
            jwb.C1(jwb.x0(null, i, false), shapeDrawable);
        } else {
            int M = am.M(5.0f);
            i = jwb.hg;
            this.a = jwb.b0(M, jwb.x0(null, i, false));
        }
        int x0 = jwb.x0(null, i, false);
        if (x0 != this.r || drawable.getColorFilter() == null) {
            this.r = x0;
            drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.b;
        if (this.c != null) {
            boolean z = this.n;
            float f = this.h;
            if (!z) {
                if (f != 0.0f) {
                    float f2 = f - 0.12f;
                    this.h = f2;
                    if (f2 < 0.0f) {
                        this.h = 0.0f;
                    }
                    invalidate();
                }
                if (this.h == 0.0f) {
                    return;
                }
            } else if (f != 1.0f) {
                float f3 = f + 0.12f;
                this.h = f3;
                if (f3 > 1.0f) {
                    this.h = 1.0f;
                }
                invalidate();
            }
            float f4 = this.h;
            int i = (int) ((f4 > 0.5f ? 1.0f : f4 / 0.5f) * 255.0f);
            canvas.save();
            float f5 = this.h;
            canvas.scale(f5, f5, this.f, getMeasuredHeight());
            canvas.translate(this.f - (this.c.getWidth() / 2.0f), 0.0f);
            this.a.setBounds(-am.M(8.0f), 0, am.M(8.0f) + this.c.getWidth(), (int) (am.O(4.0f) + this.c.getHeight()));
            drawable.setBounds(kq1.A(2, this.c.getWidth() / 2, drawable), (int) (am.O(4.0f) + this.c.getHeight()), kq1.x(2, this.c.getWidth() / 2, drawable), drawable.getIntrinsicHeight() + ((int) (am.O(4.0f) + this.c.getHeight())));
            drawable.setAlpha(i);
            this.a.setAlpha(i);
            this.d.setAlpha(i);
            drawable.draw(canvas);
            this.a.draw(canvas);
            canvas.translate(0.0f, am.O(1.0f));
            this.c.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.getIntrinsicHeight() + am.M(4.0f) + this.c.getHeight(), TLObject.FLAG_30));
    }

    public void setCx(float f) {
        this.f = f;
        invalidate();
    }

    public void setTime(int i) {
        long j = i;
        if (j != this.e) {
            this.e = j;
            String h0 = am.h0(i, false, false);
            TextPaint textPaint = this.d;
            this.c = new StaticLayout(h0, textPaint, (int) textPaint.measureText(h0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
    }
}
