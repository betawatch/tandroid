// default package

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class x25 extends qr2 {
    public ysb c;
    public ysb d;
    public final fn e;
    private Path f;
    private final Path h;
    public final Paint n;
    public final Paint r;
    public final float s;
    public e8b w;
    public boolean x;
    public int y;

    public x25(View view, float f) {
        super(view);
        this.e = new fn(new wk4(this, (byte) 22), 320L, r63.h, 0);
        this.f = new Path();
        this.h = new Path();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.y = -1;
        Path path = this.f;
        this.s = f;
        d(path, f, false);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        ((Paint) this.b).setColor(-698031);
        ((Paint) this.b).setPathEffect(new CornerPathEffect(am.M(2.33f)));
        paint2.setColor(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public static void d(Path path, float f, final boolean z) {
        ykc ykcVar = new ykc() { // from class: w25
            @Override // ykc
            public final Object a(Object obj) {
                Float f2 = (Float) obj;
                return Float.valueOf(z ? 48.0f - f2.floatValue() : f2.floatValue());
            }
        };
        path.rewind();
        float f2 = f * 24.5f;
        path.moveTo(ah4.i((Float) ykcVar.a(Float.valueOf(46.83f)), f), am.M(f2));
        path.lineTo(ah4.i((Float) ykcVar.a(Float.valueOf(23.5f)), f), am.M(1.17f * f));
        path.cubicTo(ah4.i((Float) ykcVar.a(Float.valueOf(22.75f)), f), am.M(0.42f * f), ah4.i((Float) ykcVar.a(Float.valueOf(21.73f)), f), 0.0f, ah4.i((Float) ykcVar.a(Float.valueOf(20.68f)), f), 0.0f);
        float f3 = f * 0.05f;
        path.cubicTo(ah4.i((Float) ykcVar.a(Float.valueOf(19.62f)), f), 0.0f, ah4.i((Float) ykcVar.a(Float.valueOf(2.73f)), f), am.M(f3), ah4.i((Float) ykcVar.a(Float.valueOf(1.55f)), f), am.M(f3));
        path.cubicTo(ah4.i((Float) ykcVar.a(Float.valueOf(0.36f)), f), am.M(f3), ah4.i((Float) ykcVar.a(Float.valueOf(-0.23f)), f), am.M(1.4885f * f), ah4.i((Float) ykcVar.a(Float.valueOf(0.6f)), f), am.M(2.32f * f));
        path.lineTo(ah4.i((Float) ykcVar.a(Float.valueOf(45.72f)), f), am.M(47.44f * f));
        float i = ah4.i((Float) ykcVar.a(Float.valueOf(46.56f)), f);
        float M = am.M(48.28f * f);
        Float valueOf = Float.valueOf(48.0f);
        path.cubicTo(i, M, ah4.i((Float) ykcVar.a(valueOf), f), am.M(47.68f * f), ah4.i((Float) ykcVar.a(valueOf), f), am.M(46.5f * f));
        path.cubicTo(ah4.i((Float) ykcVar.a(valueOf), f), am.M(45.31f * f), ah4.i((Float) ykcVar.a(valueOf), f), am.M(28.38f * f), ah4.i((Float) ykcVar.a(valueOf), f), am.M(27.32f * f));
        path.cubicTo(ah4.i((Float) ykcVar.a(valueOf), f), am.M(26.26f * f), ah4.i((Float) ykcVar.a(Float.valueOf(47.5f)), f), am.M(25.24f * f), ah4.i((Float) ykcVar.a(Float.valueOf(46.82f)), f), am.M(f2));
        path.close();
    }

    public final void c(Canvas canvas, ysb ysbVar, float f) {
        canvas.save();
        canvas.translate(f, f);
        float width = (getBounds().width() / 2.0f) + am.M(this.x ? -7.0f : 6.0f);
        float height = (getBounds().height() / 2.0f) - am.M(this.x ? 5.0f : 6.0f);
        canvas.rotate(this.x ? -45.0f : 45.0f, width, height);
        float min = Math.min(1.0f, am.M(40.0f) / ysbVar.c);
        canvas.scale(min, min, width, height);
        ysbVar.c(width - (ysbVar.j() / 2.0f), height + am.M(1.0f), 1.0f, this.y, canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(getBounds().right - am.M(48.0f), getBounds().top);
        Paint paint = this.r;
        if (paint.getAlpha() > 0) {
            paint.setStrokeWidth(am.M(1.33f) << 1);
            canvas.drawPath(this.f, paint);
        }
        canvas.drawPath(this.f, (Paint) this.b);
        e8b e8bVar = this.w;
        float f = this.s;
        if (e8bVar != null) {
            float f2 = f * 48.0f;
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, am.M(f2), am.M(f2), null);
            this.w.f(0, 0, am.M(48.0f), am.M(48.0f));
            this.w.d();
            this.w.a(canvas2, -1);
            this.h.set(this.f);
            this.h.toggleInverseFillType();
            canvas2.drawPath(this.h, this.n);
            canvas2.restore();
            invalidateSelf();
        } else {
            canvas2 = canvas;
        }
        if (this.c != null) {
            fn fnVar = this.e;
            float e = fnVar.e(false, 1.0f);
            if (!fnVar.i) {
                this.d = null;
            }
            canvas2.save();
            if (this.d == null || !fnVar.i) {
                c(canvas2, this.c, 0.0f);
            } else {
                canvas2.clipPath(this.f);
                float M = am.M(f * 64.0f);
                c(canvas2, this.d, M * e);
                c(canvas2, this.c, (1.0f - e) * (-M));
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void e(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop, boolean z, boolean z2) {
        float f;
        float f2;
        Paint paint = (Paint) this.b;
        if (stargiftattributebackdrop == null) {
            paint.setShader(null);
            return;
        }
        boolean z3 = this.x ? !z : z;
        float M = am.M(48.0f);
        float M2 = am.M(48.0f);
        int i = stargiftattributebackdrop.center_color | (-16777216);
        float f3 = -0.1f;
        float f4 = 0.05f;
        if (z3) {
            f = -0.15f;
            f2 = 0.07f;
        } else {
            f = -0.1f;
            f2 = 0.05f;
        }
        float f5 = 0.0f;
        int a = jwb.a(f2, f - (z2 ? 0.125f : 0.0f), i);
        int i2 = stargiftattributebackdrop.edge_color | (-16777216);
        if (z3) {
            f3 = -0.15f;
            f4 = 0.07f;
        }
        int[] iArr = {a, jwb.a(f4, f3 - (z2 ? 0.125f : 0.0f), i2)};
        float f6 = 1.0f;
        if (!z3) {
            f5 = 1.0f;
            f6 = 0.0f;
        }
        paint.setShader(new LinearGradient(0.0f, 0.0f, M, M2, iArr, new float[]{f6, f5}, Shader.TileMode.CLAMP));
    }

    public final void f(int i) {
        Paint paint = (Paint) this.b;
        paint.setShader(null);
        paint.setColor(i);
    }

    public final void g() {
        Path path = this.f;
        this.x = true;
        d(path, this.s, true);
    }

    public final void h(int i, String str, boolean z) {
        this.d = null;
        this.e.e(true, 1.0f);
        this.c = new ysb(str, i, z ? am.o() : null);
        invalidateSelf();
    }

    public final void i(int i, String str) {
        ysb ysbVar = this.c;
        if (ysbVar == null) {
            h(i, str, true);
        } else {
            if (TextUtils.equals(ysbVar.i(), str)) {
                return;
            }
            this.d = this.c;
            this.c = new ysb(str, i, am.o());
            this.e.e(true, 0.0f);
            invalidateSelf();
        }
    }
}
