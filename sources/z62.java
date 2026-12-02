// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z62 {
    public TextPaint B;
    public TextPaint C;
    public final /* synthetic */ a72 O;
    public a72 a;
    public rr6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public lua s;
    public Bitmap v;
    public RectF f = null;
    public final RectF g = new RectF();
    public long h = 0;
    public int i = 0;
    public float j = 1.0f;
    public float k = 0.0f;
    public RectF p = null;
    public final RectF q = new RectF();
    public String r = null;
    private Path t = new Path();
    public final float[] u = new float[8];
    public float w = 1.0f;
    public final Paint x = new Paint(1);
    public final RectF y = new RectF();
    public final Paint z = new Paint(1);
    public final Paint A = new Paint(1);
    public final Paint D = new Paint(1);
    public Bitmap E = null;
    public String F = null;
    public Bitmap G = null;
    public String H = null;
    public final Rect I = new Rect();
    public final Rect J = new Rect();
    public final Rect K = new Rect();
    public final Rect L = new Rect();
    public float M = 1.0f;
    public long N = 0;

    public z62(a72 a72Var) {
        this.O = a72Var;
        this.a = a72Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x050c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x050e A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, boolean z) {
        float f;
        b72 b72Var;
        char c;
        char c2;
        float f2;
        float f3;
        String str;
        int indexOf;
        String str2;
        boolean z2;
        float M;
        float M2;
        float f4;
        float f5;
        boolean z3;
        float f6;
        float f7;
        Bitmap bitmap;
        String str3;
        float f8;
        String str4;
        String str5;
        char c3;
        char c4;
        lua luaVar;
        RectF rectF;
        float c5 = c();
        if (this.g == null || this.c == null) {
            return false;
        }
        a72 a72Var = this.O;
        b72 b72Var2 = a72Var.z;
        c72 c72Var = b72Var2.Q;
        float f9 = b72Var2.Q.V == this ? b72Var2.H : 0.0f;
        float S1 = gl.S1(this.j, this.k, c5);
        if (S1 <= 0.0f) {
            return false;
        }
        RectF b = b();
        float M3 = gl.M(wja.U0 - 1);
        RectF rectF2 = this.q;
        float f10 = rectF2.left;
        float f11 = rectF2.top;
        float f12 = rectF2.right;
        float f13 = rectF2.bottom;
        if (c5 < 1.0f && (rectF = this.p) != null) {
            f10 = gl.S1(rectF.left, f10, c5);
            f11 = gl.S1(this.p.top, f11, c5);
            f12 = gl.S1(this.p.right, f12, c5);
            f13 = gl.S1(this.p.bottom, f13, c5);
        }
        float S12 = gl.S1(f10, M3, f9);
        float S13 = gl.S1(f11, M3, f9);
        float S14 = gl.S1(f12, M3, f9);
        float S15 = gl.S1(f13, M3, f9);
        if (z) {
            canvas.save();
            canvas.translate(-b.centerX(), -b.centerY());
        }
        int i = (int) S12;
        int i2 = (int) S13;
        int i3 = (int) S14;
        int i4 = (int) S15;
        this.c.r0(i, i2, i3, i4);
        this.c.i0(b.left, b.top, b.width(), b.height());
        this.c.setAlpha(S1);
        this.c.h(canvas, null);
        rr6 rr6Var = this.b;
        float[] fArr = this.u;
        if (rr6Var == null) {
            f = S13;
            b72Var = b72Var2;
            c = 3;
        } else if (!rr6Var.M || rr6Var.R) {
            f = S13;
            b72Var = b72Var2;
            c = 3;
        } else {
            if (this.e || this.d.n() != null || this.c.n() == null) {
                c3 = 2;
                if (!this.e && this.d.n() != null) {
                    c4 = 1;
                    this.e = true;
                    fArr[c4] = S12;
                    fArr[0] = S12;
                    fArr[3] = S13;
                    fArr[c3] = S13;
                    fArr[5] = S14;
                    fArr[4] = S14;
                    fArr[7] = S15;
                    fArr[6] = S15;
                    canvas.save();
                    this.t.rewind();
                    Path path = this.t;
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(b, fArr, direction);
                    canvas.clipPath(this.t);
                    if (this.l == 0.0f) {
                        this.t.rewind();
                        f = S13;
                        this.t.addCircle(this.m, this.n, this.l * this.o, direction);
                        canvas.clipPath(this.t, Region.Op.DIFFERENCE);
                    } else {
                        f = S13;
                    }
                    this.d.r0(i, i2, i3, i4);
                    this.d.i0(b.left, b.top, b.width(), b.height());
                    this.d.setAlpha(S1);
                    this.d.h(canvas, null);
                    luaVar = this.s;
                    if (luaVar == null) {
                        luaVar = lua.e(b72Var2);
                        this.s = luaVar;
                    }
                    int width = b72Var2.getWidth();
                    int height = b72Var2.getHeight();
                    b72Var = b72Var2;
                    c = 3;
                    c2 = c3;
                    luaVar.c(canvas, b72Var, width, height, 1.0f, false);
                    canvas.restore();
                    b72Var.invalidate();
                    b72Var.invalidate();
                    f2 = this.w;
                    Bitmap bitmap2 = this.v;
                    if (f2 == 1.0f) {
                        f3 = 255.0f;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            str = null;
                            this.v = null;
                            b72Var.invalidate();
                            indexOf = ((ArrayList) a72Var.k.f).indexOf(this.b) + a72Var.b;
                            if (indexOf < 0) {
                                str2 = (indexOf + 1) + "";
                            } else {
                                str2 = str;
                            }
                            float f14 = !this.c.R0 ? 1.0f : 0.0f;
                            z2 = Math.abs(this.M - f14) <= 0.01f;
                            if (z2) {
                                long min = Math.min(17L, SystemClock.elapsedRealtime() - this.N);
                                this.N = SystemClock.elapsedRealtime();
                                float f15 = min / 100.0f;
                                float f16 = this.M;
                                if (f14 < f16) {
                                    this.M = Math.max(0.0f, f16 - f15);
                                } else {
                                    this.M = Math.min(1.0f, f16 + f15);
                                }
                            }
                            M = b.top + gl.M(10.0f);
                            M2 = b.right - gl.M(10.0f);
                            f4 = this.M * S1;
                            int M4 = gl.M(12.0f);
                            int M5 = gl.M(1.2f);
                            float f17 = f3;
                            int i5 = (M4 + M5) << 1;
                            int i6 = M5 << 2;
                            Rect rect = this.I;
                            if (str2 == null && (this.E == null || (str5 = this.F) == null || !str5.equals(str2))) {
                                if (this.E == null) {
                                    this.E = Bitmap.createBitmap(i5, i5, Bitmap.Config.ARGB_8888);
                                }
                                f5 = M;
                                Canvas canvas2 = new Canvas(this.E);
                                canvas2.drawColor(0);
                                if (this.B == null) {
                                    z3 = z2;
                                    TextPaint textPaint = new TextPaint(1);
                                    this.B = textPaint;
                                    textPaint.setTypeface(gl.o());
                                } else {
                                    z3 = z2;
                                }
                                TextPaint textPaint2 = this.B;
                                int i7 = etb.V9;
                                f6 = M2;
                                textPaint2.setColor(etb.v0(i7, c72Var.c));
                                int length = str2.length();
                                float f18 = (length == 0 || length == 1 || length == 2) ? 14.0f : length != 3 ? 8.0f : 10.0f;
                                this.B.setTextSize(gl.M(f18));
                                float f19 = i5 / 2.0f;
                                f7 = f4;
                                int v0 = etb.v0(etb.W9, c72Var.c);
                                Paint paint = this.z;
                                paint.setColor(v0);
                                float f20 = (int) f19;
                                float f21 = M4;
                                canvas2.drawCircle(f20, f20, f21, paint);
                                int S0 = gl.S0(1.0f, 1.0f, -1, etb.v0(i7, c72Var.c));
                                Paint paint2 = this.A;
                                paint2.setColor(S0);
                                paint2.setStyle(Paint.Style.STROKE);
                                paint2.setStrokeWidth(M5);
                                canvas2.drawCircle(f20, f20, f21, paint2);
                                canvas2.drawText(str2, f19 - (this.B.measureText(str2) / 2.0f), f19 + gl.M(1.0f) + gl.M(f18 / 4.0f), this.B);
                                rect.set(0, 0, i5, i5);
                                this.F = str2;
                            } else {
                                f5 = M;
                                z3 = z2;
                                f6 = M2;
                                f7 = f4;
                            }
                            bitmap = this.E;
                            Paint paint3 = this.D;
                            if (bitmap != null) {
                                float f22 = i5 * S1;
                                float f23 = i6;
                                float f24 = f5 - f23;
                                int i8 = (int) (f24 + f22);
                                Rect rect2 = this.J;
                                rect2.set((int) ((f6 - f22) + f23), (int) f24, (int) (f6 + f23), i8);
                                paint3.setAlpha((int) (f7 * f17));
                                canvas.drawBitmap(this.E, rect, rect2, paint3);
                            }
                            float M6 = b.left + gl.M(4.0f);
                            float M7 = b.bottom - gl.M(4.0f);
                            str3 = this.r;
                            float f25 = this.M * S1;
                            if (str3 != null) {
                                Bitmap bitmap3 = this.G;
                                Rect rect3 = this.K;
                                if (bitmap3 == null || (str4 = this.H) == null || !str4.equals(str3)) {
                                    if (this.C == null) {
                                        TextPaint textPaint3 = new TextPaint(1);
                                        this.C = textPaint3;
                                        textPaint3.setTypeface(gl.o());
                                        this.C.setColor(-1);
                                    }
                                    float M8 = gl.M(12.0f);
                                    this.C.setTextSize(M8);
                                    float intrinsicWidth = c72Var.c0.getIntrinsicWidth() + this.C.measureText(str3) + gl.M(15.0f);
                                    Drawable drawable = c72Var.c0;
                                    float max = Math.max(M8, gl.M(4.0f) + c72Var.c0.getIntrinsicHeight());
                                    int ceil = (int) Math.ceil(intrinsicWidth);
                                    int ceil2 = (int) Math.ceil(max);
                                    Bitmap bitmap4 = this.G;
                                    if (bitmap4 == null || bitmap4.getWidth() != ceil || this.G.getHeight() != ceil2) {
                                        Bitmap bitmap5 = this.G;
                                        if (bitmap5 != null) {
                                            bitmap5.recycle();
                                        }
                                        this.G = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                    }
                                    f8 = f25;
                                    Canvas canvas3 = new Canvas(this.G);
                                    RectF rectF3 = gl.P;
                                    rectF3.set(0.0f, 0.0f, intrinsicWidth, max);
                                    canvas3.drawRoundRect(rectF3, gl.M(4.0f), gl.M(4.0f), etb.i2);
                                    int M9 = gl.M(5.0f);
                                    int intrinsicHeight = (int) ((max - drawable.getIntrinsicHeight()) / 2.0f);
                                    drawable.setBounds(M9, intrinsicHeight, drawable.getIntrinsicWidth() + M9, drawable.getIntrinsicHeight() + intrinsicHeight);
                                    drawable.draw(canvas3);
                                    canvas3.drawText(str3, gl.M(18.0f), M8 + gl.M(-0.7f), this.C);
                                    rect3.set(0, 0, ceil, ceil2);
                                    this.H = str3;
                                } else {
                                    f8 = f25;
                                }
                                int width2 = this.G.getWidth();
                                Rect rect4 = this.L;
                                rect4.set((int) M6, (int) (M7 - (this.G.getHeight() * S1)), (int) ((width2 * S1) + M6), (int) M7);
                                paint3.setAlpha((int) (f8 * f17));
                                canvas.drawBitmap(this.G, rect3, rect4, paint3);
                            }
                            if (z) {
                                canvas.restore();
                            }
                            return c5 < 1.0f || z3;
                        }
                    } else if (bitmap2 != null) {
                        fArr[1] = S12;
                        fArr[0] = S12;
                        fArr[c] = f;
                        fArr[c2] = f;
                        fArr[5] = S14;
                        fArr[4] = S14;
                        fArr[7] = S15;
                        fArr[6] = S15;
                        canvas.save();
                        this.t.rewind();
                        this.t.addRoundRect(b, fArr, Path.Direction.CW);
                        canvas.clipPath(this.t);
                        f3 = 255.0f;
                        float A = rw6.A(Math.min(16L, SystemClock.elapsedRealtime() - this.h), 250.0f, this.w, 1.0f);
                        this.w = A;
                        Paint paint4 = this.x;
                        paint4.setAlpha((int) ((1.0f - A) * 255.0f));
                        canvas.drawBitmap(this.v, b.left, b.top, paint4);
                        canvas.restore();
                        b72Var.invalidate();
                    } else {
                        f3 = 255.0f;
                    }
                    str = null;
                    indexOf = ((ArrayList) a72Var.k.f).indexOf(this.b) + a72Var.b;
                    if (indexOf < 0) {
                    }
                    if (!this.c.R0) {
                    }
                    if (Math.abs(this.M - f14) <= 0.01f) {
                    }
                    if (z2) {
                    }
                    M = b.top + gl.M(10.0f);
                    M2 = b.right - gl.M(10.0f);
                    f4 = this.M * S1;
                    int M42 = gl.M(12.0f);
                    int M52 = gl.M(1.2f);
                    float f172 = f3;
                    int i52 = (M42 + M52) << 1;
                    int i62 = M52 << 2;
                    Rect rect5 = this.I;
                    if (str2 == null) {
                    }
                    f5 = M;
                    z3 = z2;
                    f6 = M2;
                    f7 = f4;
                    bitmap = this.E;
                    Paint paint32 = this.D;
                    if (bitmap != null) {
                    }
                    float M62 = b.left + gl.M(4.0f);
                    float M72 = b.bottom - gl.M(4.0f);
                    str3 = this.r;
                    float f252 = this.M * S1;
                    if (str3 != null) {
                    }
                    if (z) {
                    }
                    if (c5 < 1.0f) {
                        return true;
                    }
                }
            } else {
                this.e = true;
                c3 = 2;
                this.d.f0(Utilities.D(this.c.n(), false));
            }
            c4 = 1;
            fArr[c4] = S12;
            fArr[0] = S12;
            fArr[3] = S13;
            fArr[c3] = S13;
            fArr[5] = S14;
            fArr[4] = S14;
            fArr[7] = S15;
            fArr[6] = S15;
            canvas.save();
            this.t.rewind();
            Path path2 = this.t;
            Path.Direction direction2 = Path.Direction.CW;
            path2.addRoundRect(b, fArr, direction2);
            canvas.clipPath(this.t);
            if (this.l == 0.0f) {
            }
            this.d.r0(i, i2, i3, i4);
            this.d.i0(b.left, b.top, b.width(), b.height());
            this.d.setAlpha(S1);
            this.d.h(canvas, null);
            luaVar = this.s;
            if (luaVar == null) {
            }
            int width3 = b72Var2.getWidth();
            int height2 = b72Var2.getHeight();
            b72Var = b72Var2;
            c = 3;
            c2 = c3;
            luaVar.c(canvas, b72Var, width3, height2, 1.0f, false);
            canvas.restore();
            b72Var.invalidate();
            b72Var.invalidate();
            f2 = this.w;
            Bitmap bitmap22 = this.v;
            if (f2 == 1.0f) {
            }
            str = null;
            indexOf = ((ArrayList) a72Var.k.f).indexOf(this.b) + a72Var.b;
            if (indexOf < 0) {
            }
            if (!this.c.R0) {
            }
            if (Math.abs(this.M - f14) <= 0.01f) {
            }
            if (z2) {
            }
            M = b.top + gl.M(10.0f);
            M2 = b.right - gl.M(10.0f);
            f4 = this.M * S1;
            int M422 = gl.M(12.0f);
            int M522 = gl.M(1.2f);
            float f1722 = f3;
            int i522 = (M422 + M522) << 1;
            int i622 = M522 << 2;
            Rect rect52 = this.I;
            if (str2 == null) {
            }
            f5 = M;
            z3 = z2;
            f6 = M2;
            f7 = f4;
            bitmap = this.E;
            Paint paint322 = this.D;
            if (bitmap != null) {
            }
            float M622 = b.left + gl.M(4.0f);
            float M722 = b.bottom - gl.M(4.0f);
            str3 = this.r;
            float f2522 = this.M * S1;
            if (str3 != null) {
            }
            if (z) {
            }
            if (c5 < 1.0f) {
            }
        }
        c2 = 2;
        f2 = this.w;
        Bitmap bitmap222 = this.v;
        if (f2 == 1.0f) {
        }
        str = null;
        indexOf = ((ArrayList) a72Var.k.f).indexOf(this.b) + a72Var.b;
        if (indexOf < 0) {
        }
        if (!this.c.R0) {
        }
        if (Math.abs(this.M - f14) <= 0.01f) {
        }
        if (z2) {
        }
        M = b.top + gl.M(10.0f);
        M2 = b.right - gl.M(10.0f);
        f4 = this.M * S1;
        int M4222 = gl.M(12.0f);
        int M5222 = gl.M(1.2f);
        float f17222 = f3;
        int i5222 = (M4222 + M5222) << 1;
        int i6222 = M5222 << 2;
        Rect rect522 = this.I;
        if (str2 == null) {
        }
        f5 = M;
        z3 = z2;
        f6 = M2;
        f7 = f4;
        bitmap = this.E;
        Paint paint3222 = this.D;
        if (bitmap != null) {
        }
        float M6222 = b.left + gl.M(4.0f);
        float M7222 = b.bottom - gl.M(4.0f);
        str3 = this.r;
        float f25222 = this.M * S1;
        if (str3 != null) {
        }
        if (z) {
        }
        if (c5 < 1.0f) {
        }
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g == null || this.c == null) {
            RectF rectF = this.y;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF;
        }
        b72 b72Var = this.O.z;
        z62 z62Var = b72Var.Q.V;
        if (z62Var != null && z62Var.b == this.b) {
            f = b72Var.H;
        }
        float S1 = (((1.0f - f) * 0.2f) + 0.8f) * gl.S1(this.j, this.k, c());
        RectF e = e(c());
        float f2 = 1.0f - S1;
        float f3 = S1 + 1.0f;
        e.set(rw6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, rw6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
        return e;
    }

    public final float c() {
        return this.O.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.h) / 200.0f));
    }

    public final Object clone() {
        z62 z62Var = new z62(this.O);
        z62Var.g.set(this.g);
        z62Var.c = this.c;
        z62Var.b = this.b;
        return z62Var;
    }

    public final void d(w62 w62Var, r77 r77Var, boolean z) {
        RectF rectF = this.g;
        if (w62Var == null || r77Var == null) {
            if (!z) {
                this.j = 0.0f;
                this.k = 0.0f;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.j = gl.S1(this.j, this.k, c());
            RectF rectF2 = this.f;
            if (rectF2 != null) {
                gl.W1(c(), rectF2, rectF, this.f);
            }
            this.k = 0.0f;
            this.h = elapsedRealtime;
            return;
        }
        this.i = r77Var.l;
        RectF rectF3 = this.q;
        if (z) {
            float c = c();
            RectF rectF4 = this.f;
            if (rectF4 != null) {
                gl.W1(c, rectF4, rectF, rectF4);
            }
            RectF rectF5 = this.p;
            if (rectF5 != null) {
                gl.W1(c, rectF5, rectF3, rectF5);
            }
            this.j = gl.S1(this.j, this.k, c);
            this.h = SystemClock.elapsedRealtime();
        }
        float f = r77Var.o;
        float f2 = w62Var.b;
        float f3 = f / f2;
        float f4 = r77Var.n;
        float f5 = w62Var.a;
        float f6 = f4 / f5;
        float f7 = r77Var.e / f2;
        float f8 = r77Var.f / f5;
        this.k = 1.0f;
        rectF.set(f3, f6, f7 + f3, f8 + f6);
        float M = gl.M(2.0f);
        float M2 = gl.M(wja.U0 - 1);
        int i = this.i;
        float f9 = (i & 5) == 5 ? M2 : M;
        float f10 = (i & 6) == 6 ? M2 : M;
        float f11 = (i & 10) == 10 ? M2 : M;
        if ((i & 9) == 9) {
            M = M2;
        }
        rectF3.set(f9, f10, f11, M);
        if (this.f == null) {
            RectF rectF6 = new RectF();
            this.f = rectF6;
            rectF6.set(rectF);
        }
        if (this.p == null) {
            RectF rectF7 = new RectF();
            this.p = rectF7;
            rectF7.set(rectF3);
        }
    }

    public final RectF e(float f) {
        RectF rectF;
        a72 a72Var = this.O;
        int i = a72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 == null || this.c == null) {
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF2;
        }
        float f2 = (rectF3.left * a72Var.r) + a72Var.n;
        float f3 = (rectF3.top * a72Var.s) + a72Var.p;
        float width = rectF3.width() * a72Var.r;
        float height = rectF3.height() * a72Var.s;
        if (f < 1.0f && (rectF = this.f) != null) {
            f2 = gl.S1((rectF.left * a72Var.r) + a72Var.n, f2, f);
            f3 = gl.S1((this.f.top * a72Var.s) + a72Var.p, f3, f);
            width = gl.S1(this.f.width() * a72Var.r, width, f);
            height = gl.S1(this.f.height() * a72Var.s, height, f);
        }
        int i2 = this.i;
        if ((i2 & 4) == 0) {
            float f4 = i;
            f3 += f4;
            height -= f4;
        }
        if ((i2 & 8) == 0) {
            height -= i;
        }
        if ((i2 & 1) == 0) {
            float f5 = i;
            f2 += f5;
            width -= f5;
        }
        if ((i2 & 2) == 0) {
            width -= i;
        }
        rectF2.set(f2, f3, width + f2, height + f3);
        return rectF2;
    }

    public final void f(rr6 rr6Var) {
        b72 b72Var = this.O.z;
        this.b = rr6Var;
        if (rr6Var.b) {
            this.r = gl.h0(rr6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(b72Var);
            this.d = new ImageReceiver(b72Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new t01((Object) this, (Object) rr6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = rr6Var.C;
        String str = rr6Var.c;
        if (str != null) {
            imageReceiver2.Z(iq5.g(str), null, null, null, etb.R4, 0L, null, null, 0);
            return;
        }
        if (rr6Var.I == null) {
            imageReceiver2.g0(etb.R4);
            return;
        }
        if (rr6Var.b) {
            StringBuilder l = nm9.l(i, "vthumb://", ":");
            l.append(rr6Var.I);
            imageReceiver2.Z(iq5.g(l.toString()), null, null, null, etb.R4, 0L, null, null, 0);
            this.c.u0 = true;
            return;
        }
        imageReceiver2.o0(rr6Var.J, 0, true);
        ImageReceiver imageReceiver3 = this.c;
        StringBuilder l2 = nm9.l(i, "thumb://", ":");
        l2.append(rr6Var.I);
        imageReceiver3.Z(iq5.g(l2.toString()), null, null, null, etb.R4, 0L, null, null, 0);
    }
}
