// default package

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z05 extends Drawable {
    public static g15 F = new g15();
    public Integer A;
    public long B;
    public Bitmap C;
    public Paint D;
    public int E;
    public final ViewGroup a;
    public final stb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final y05 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final um s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public z05(ViewGroup viewGroup, stb stbVar, boolean z) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new RectF();
        this.f = new Path();
        this.k = new Matrix();
        this.o = new Path();
        this.p = new Matrix();
        Paint paint3 = new Paint(1);
        this.r = paint3;
        this.s = new um(new vl4(this, (byte) 19), 320L, k63.h);
        this.t = pl.M(11.0f);
        this.w = true;
        this.x = false;
        int i = wtb.d6;
        this.z = i;
        this.a = viewGroup;
        this.b = stbVar;
        y05 y05Var = new y05(this, viewGroup, pl.M(28.0f));
        this.l = y05Var;
        viewGroup.addOnAttachStateChangeListener(new fd(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            y05Var.a();
        }
        this.g = z;
        int v0 = wtb.v0(i, stbVar);
        this.y = v0;
        paint.setColor(v0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int v0 = z ? wtb.v0(wtb.a6, this.b) : 0;
        if (this.u != z || (z && this.v != v0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = pl.M(1.66f);
            float M2 = pl.M(0.33f);
            this.v = v0;
            paint.setShadowLayer(M, 0.0f, M2, v0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x02d4, code lost:
    
        if (r6 != null) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02de  */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, float f) {
        ?? r23;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        Bitmap bitmap;
        Paint a;
        boolean z3;
        BlendMode blendMode;
        Bitmap bitmap2;
        NinePatchDrawable ninePatchDrawable;
        boolean z4;
        boolean z5;
        int v0;
        Canvas canvas2 = canvas;
        Paint paint = this.c;
        int color = paint.getColor();
        int i = this.y;
        stb stbVar = this.b;
        if (color == i && (v0 = wtb.v0(wtb.d6, stbVar)) != this.y) {
            this.y = v0;
            paint.setColor(v0);
        }
        Rect bounds = getBounds();
        float d = this.s.d(this.q);
        RectF rectF = this.e;
        rectF.set(bounds);
        if (this.w) {
            rectF.inset(pl.M(3.33f), pl.M(4.0f));
        }
        if (this.h != null) {
            int W1 = pl.W1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != W1) {
                this.i = W1;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.h;
                int i2 = stargiftattributebackdrop.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, W1, new int[]{i2, i2, stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(pl.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            paint.setShader(null);
        }
        int i3 = wtb.a6;
        int v02 = wtb.v0(i3, stbVar);
        int i4 = wtb.d6;
        int v03 = wtb.v0(i4, stbVar);
        boolean z6 = this.t == ((float) pl.M(11.0f)) && v02 == wtb.w0(null, i3, false) && v03 == wtb.w0(null, i4, false);
        boolean z7 = this.g;
        a(z7 && !z6);
        if (z6) {
            if (F == null) {
                F = new g15();
            }
            Rect rect = pl.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z7) {
                    g15 g15Var = F;
                    NinePatchDrawable ninePatchDrawable2 = g15Var.b;
                    if (ninePatchDrawable2 == null || g15Var.h != v02) {
                        g15Var.h = v02;
                        z5 = false;
                        z = true;
                        ninePatchDrawable2 = h1f.b(g15Var.a, 0, g15Var.g, pl.M(1.66f), v02, pl.M(0.33f), 0);
                        g15Var.b = ninePatchDrawable2;
                    } else {
                        z5 = false;
                        z = true;
                    }
                    dt3.h(ninePatchDrawable2, rect);
                    ninePatchDrawable2.draw(canvas2);
                    z4 = z5;
                } else {
                    z4 = false;
                    z = true;
                }
                float f4 = this.t;
                canvas2.drawRoundRect(rectF, f4, f4, paint);
                r23 = z4;
            } else {
                r23 = 0;
                z = true;
                g15 g15Var2 = F;
                if (z7) {
                    ninePatchDrawable = g15Var2.f;
                    if (ninePatchDrawable == null || (g15Var2.j != v03 && g15Var2.k != v02)) {
                        g15Var2.j = v03;
                        g15Var2.k = v02;
                        ninePatchDrawable = h1f.b(g15Var2.e, v03, g15Var2.g, pl.M(1.66f), v02, pl.M(0.33f), v03);
                        g15Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = g15Var2.d;
                    if (ninePatchDrawable3 == null || g15Var2.i != v03) {
                        g15Var2.i = v03;
                        ninePatchDrawable3 = h1f.b(g15Var2.c, v03, g15Var2.g, 0.0f, 0, 0.0f, v03);
                        g15Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                dt3.h(ninePatchDrawable, rect);
                ninePatchDrawable.draw(canvas2);
            }
        } else {
            r23 = 0;
            z = true;
            float f5 = this.t;
            canvas2.drawRoundRect(rectF, f5, f5, paint);
        }
        int[] iArr = this.m;
        y05 y05Var = this.l;
        boolean z8 = (iArr == null && (this.h == null || y05Var.d())) ? r23 : z;
        if (z8) {
            canvas2.save();
            this.f.rewind();
            Path path = this.f;
            float f6 = this.t;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
            canvas2.clipPath(this.f);
        }
        if (this.m != null) {
            if (this.n == null) {
                this.n = new LinearGradient(0.0f, 0.0f, 100.0f, 0.0f, this.m, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix2 = this.p;
            matrix2.reset();
            matrix2.postTranslate(bounds.left, bounds.top);
            matrix2.postRotate((float) ((Math.atan2(bounds.height(), bounds.width()) / 3.141592653589793d) * 180.0d));
            float sqrt = ((float) Math.sqrt(Math.pow(bounds.height(), 2.0d) + Math.pow(bounds.width(), 2.0d))) / 100.0f;
            matrix2.postScale(sqrt, sqrt);
            this.n.setLocalMatrix(matrix2);
            LinearGradient linearGradient = this.n;
            Paint paint2 = this.d;
            paint2.setShader(linearGradient);
            paint2.setStrokeWidth(pl.M(4.66f));
            float f7 = this.t;
            canvas2.drawRoundRect(rectF, f7, f7, paint2);
        }
        if (this.h == null || y05Var.d()) {
            z2 = z8;
        } else {
            int i5 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                Drawable drawable = y05Var.f[r23];
                f2 = 1.0f;
                if (drawable != null && y05Var.d.c == 1.0f && (drawable instanceof em)) {
                    em emVar = (em) drawable;
                    vl vlVar = emVar.k;
                    long h = emVar.h();
                    if (vlVar != null) {
                        z2 = z8;
                        f3 = -31.0f;
                        if (h == this.B) {
                            bitmap = vlVar.n();
                        }
                        bitmap = null;
                        if (bitmap != null) {
                            if (this.C != bitmap || (a = this.D) == null) {
                                this.C = bitmap;
                                a = t4.a(bitmap);
                                this.D = a;
                                z3 = z;
                            } else {
                                z3 = r23;
                            }
                            if (this.E != i5 || z3) {
                                this.E = i5;
                                if (i6 >= 29) {
                                    xl1.l();
                                    blendMode = BlendMode.SRC_IN;
                                    a.setColorFilter(new BlendModeColorFilter(i5, blendMode));
                                } else {
                                    a.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < 1.0f) {
                                bitmap2 = bitmap;
                                pwa.b(canvas2, 2, this.D, bitmap2, bounds.width(), bounds.height(), 1.0f - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > 0.0f) {
                                canvas2.translate(0.0f, pl.M(f3));
                                pwa.b(canvas2, 0, this.D, bitmap2, bounds.width(), bounds.height(), f);
                            }
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                    }
                }
                z2 = z8;
                f3 = -31.0f;
                bitmap = null;
                if (bitmap != null) {
                }
            } else {
                z2 = z8;
                f2 = 1.0f;
                f3 = -31.0f;
            }
            y05Var.k(Integer.valueOf(i5));
            if (f < f2) {
                canvas2 = canvas;
                pwa.a(canvas2, 2, y05Var, bounds.width(), bounds.height(), f2 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, pl.M(f3));
                pwa.a(canvas2, 0, y05Var, bounds.width(), bounds.height(), f, 1.0f);
            }
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        if (d > 0.0f) {
            boolean z9 = this.x;
            Paint paint3 = this.r;
            if (!z9) {
                Integer num = this.A;
                paint3.setColor(num != null ? num.intValue() : wtb.v0(this.z, stbVar));
                paint3.setStrokeWidth(pl.T1(0.0f, pl.O(1.667f), d));
                RectF rectF2 = pl.P;
                rectF2.set(rectF);
                float T1 = pl.T1(-pl.O(2.33f), pl.O(3.33f), d);
                rectF2.inset(T1, T1);
                float T12 = pl.T1(this.t, pl.O(7.33f), d);
                canvas2.drawRoundRect(rectF2, T12, T12, paint3);
                return;
            }
            if (z9 == z) {
                Integer num2 = this.A;
                paint3.setColor(num2 != null ? num2.intValue() : wtb.v0(this.z, stbVar));
                paint3.setStrokeWidth(pl.T1(0.0f, pl.O(3.0f), d));
                RectF rectF3 = pl.P;
                rectF3.set(rectF);
                float T13 = pl.T1(0.0f, pl.O(3.0f) / 2.0f, d);
                rectF3.inset(T13, T13);
                float T14 = pl.T1(this.t, pl.O(10.0f), d);
                canvas2.drawRoundRect(rectF3, T14, T14, paint3);
            }
        }
    }

    public final void c() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final void d(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (this.h != stargiftattributebackdrop) {
            this.j = null;
        }
        this.h = stargiftattributebackdrop;
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.B = 0L;
        y05 y05Var = this.l;
        if (stargiftattributepattern == null) {
            y05Var.g(null, false);
            return;
        }
        y05Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.B = document.id;
        }
    }

    public final void f(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        c();
    }

    public final void g(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(pl.M(3.33f), pl.M(4.0f), pl.M(3.33f), pl.M(4.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
