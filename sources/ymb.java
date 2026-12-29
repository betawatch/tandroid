// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ymb {
    public float A;
    public final vmb B;
    public jn C;
    public jn D;
    private final Path E;
    public float F;
    public float G;
    public float H;
    public int I;
    public StaticLayout J;
    public final Paint K;
    public LinearGradient L;
    public float M;
    public float N;
    public final vmb O;
    public final vmb P;
    public boolean Q;
    public final wmb R;
    public final View a;
    public final TextPaint b;
    public final ao c;
    public final ed6 d;
    public final uh6 e;
    private final Path f;
    public final Paint g;
    public final TextPaint h;
    public final Paint i;
    public final sn j;
    public float k;
    public int l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public CharSequence q;
    public StaticLayout r;
    public final ArrayList s;
    public CharSequence t;
    public StaticLayout u;
    public int v;
    public final vmb w;
    public final vmb x;
    public long y;
    public boolean z;

    public ymb(View view, TextPaint textPaint) {
        ao aoVar = new ao();
        this.c = aoVar;
        ed6 ed6Var = new ed6(true);
        this.d = ed6Var;
        uh6 uh6Var = new uh6();
        this.e = uh6Var;
        Path path = new Path();
        this.f = path;
        Paint paint = new Paint();
        this.g = paint;
        this.h = new TextPaint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.k = 0.4f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.p = false;
        this.q = "";
        this.s = new ArrayList();
        this.v = -1;
        this.w = new vmb();
        this.x = new vmb(80L);
        this.B = new vmb();
        this.E = new Path();
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = Float.NaN;
        this.I = -2;
        this.K = new Paint(1);
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = new vmb();
        this.P = new vmb();
        this.R = new wmb();
        this.a = view;
        this.b = textPaint;
        i63 i63Var = i63.h;
        this.j = new sn(view, 0L, 320L, i63Var);
        aoVar.b = textPaint;
        aoVar.l = 0.3f;
        aoVar.i = (short) 420;
        aoVar.n = i63Var;
        aoVar.m = 0.15f;
        aoVar.j = (byte) 7;
        aoVar.k = (short) 160;
        wo woVar = new wo(view, (byte) 12);
        aoVar.setCallback(woVar);
        ed6Var.c = true;
        uh6Var.l(path);
        uh6Var.u = 0.65f;
        uh6Var.h(0.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setPathEffect(new CornerPathEffect(nm.M(4.0f)));
        uh6Var.setCallback(woVar);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public static float a(StaticLayout staticLayout, int i) {
        return staticLayout.getLineBottom(i) - (i == staticLayout.getLineCount() + (-1) ? staticLayout.getBottomPadding() : 0);
    }

    public static StaticLayout h(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, int i2) {
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, i)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setLineSpacing(f, f2).setBreakStrategy(i2).setHyphenationFrequency(0);
        if (Build.VERSION.SDK_INT >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(z);
        }
        return hyphenationFrequency.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        StaticLayout staticLayout;
        float f5;
        float f6;
        vmb vmbVar;
        ymb ymbVar;
        Canvas canvas2;
        ao aoVar;
        jn jnVar;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        vmb vmbVar2;
        long uptimeMillis = SystemClock.uptimeMillis();
        l(true);
        int i2 = i();
        float M = f - nm.M(8.0f);
        float max = Math.max(i, this.l) + f + nm.M(8.0f);
        if (this.y != 0 && !this.z) {
            float f14 = (uptimeMillis - r11) / 360.0f;
            if (f14 < 1.0f) {
                f4 = 1.0f - i63.g.getInterpolation(f14);
                float e = this.j.e(this.u == null && !this.z);
                staticLayout = this.u;
                View view = this.a;
                vmb vmbVar3 = this.w;
                if (staticLayout != null) {
                    f5 = f;
                    f6 = f2;
                    vmbVar = vmbVar3;
                    ymbVar = this;
                } else {
                    if (!this.z && f4 > 0.0f && staticLayout != null) {
                        float a = this.v >= 0 ? vmbVar3.a() : 0.0f;
                        float height = this.u.getHeight() + f2 + a + nm.M(4.0f);
                        if (e > 0.0f) {
                            StaticLayout staticLayout2 = this.J;
                            f9 = 0.0f;
                            StaticLayout staticLayout3 = this.u;
                            uh6 uh6Var = this.e;
                            if (staticLayout2 != staticLayout3 || this.I != this.v || Math.abs(this.F - f2) >= 0.5f || Math.abs(this.G - a) >= 0.5f || Math.abs(this.H - f) >= 0.5f) {
                                this.J = this.u;
                                this.H = f;
                                this.F = f2;
                                this.G = a;
                                this.I = this.v;
                                ed6 ed6Var = this.d;
                                ed6Var.rewind();
                                StaticLayout staticLayout4 = this.u;
                                if (staticLayout4 != null) {
                                    int length = staticLayout4.getText().length();
                                    f7 = f4;
                                    int i3 = this.v;
                                    f8 = e;
                                    int min = i3 >= 0 ? Math.min(length, this.u.getLineStart(i3)) : length;
                                    vmbVar = vmbVar3;
                                    ed6Var.e(this.u, 0, f, f2);
                                    this.u.getSelectionPath(0, min, ed6Var);
                                    if (min < length) {
                                        ed6Var.e(this.u, min, f, f2 + a);
                                        this.u.getSelectionPath(min, length, ed6Var);
                                    }
                                    ed6Var.a();
                                } else {
                                    f7 = f4;
                                    f8 = e;
                                    vmbVar = vmbVar3;
                                }
                                this.f.rewind();
                                this.g.getFillPath(ed6Var, this.f);
                                uh6Var.k();
                            } else {
                                f7 = f4;
                                f8 = e;
                                vmbVar = vmbVar3;
                            }
                            uh6Var.setBounds((int) M, (int) (f2 - nm.M(4.0f)), (int) max, (int) Math.ceil(height));
                        } else {
                            f7 = f4;
                            f8 = e;
                            vmbVar = vmbVar3;
                            f9 = 0.0f;
                        }
                        float f15 = f8 * f7;
                        float f16 = this.k * f7;
                        vmb vmbVar4 = this.P;
                        if (f3 > f9) {
                            vmbVar4.c(this.Q, f3);
                            int lineCount = this.u.getLineCount() - 1;
                            float a2 = a(this.u, lineCount);
                            int i4 = this.v;
                            float f17 = a2 + ((i4 < 0 || lineCount < i4) ? f9 : a);
                            if (f17 > f3 + nm.M(2.0f)) {
                                float f18 = f9;
                                if (e(f18, f18, a).a < f17) {
                                    f13 = 1.0f;
                                    boolean z = !this.Q || this.q.length() == 0;
                                    vmbVar2 = this.O;
                                    vmbVar2.c(z, f13);
                                    this.Q = true;
                                    float a3 = vmbVar2.a();
                                    if (!vmbVar2.b() || vmbVar4.b()) {
                                        view.invalidate();
                                    }
                                    f10 = a3;
                                }
                            }
                            f13 = 0.0f;
                            if (this.Q) {
                            }
                            vmbVar2 = this.O;
                            vmbVar2.c(z, f13);
                            this.Q = true;
                            float a32 = vmbVar2.a();
                            if (!vmbVar2.b()) {
                            }
                            view.invalidate();
                            f10 = a32;
                        } else {
                            f10 = 0.0f;
                        }
                        if (f10 <= 0.0f) {
                            d(canvas, f, f2, a, M, max, f15, f16);
                            ymbVar = this;
                            f5 = f;
                            f6 = f2;
                            canvas2 = canvas;
                        } else {
                            float f19 = a;
                            float a4 = vmbVar4.a();
                            float f20 = f2 + a4;
                            float min2 = f20 - Math.min(nm.M(24.0f), a4);
                            int save = canvas.save();
                            canvas.clipRect(M, f2 - nm.M(8.0f), max, min2);
                            d(canvas, f, f2, f19, M, max, f15, f16);
                            canvas.restoreToCount(save);
                            int saveLayerAlpha = canvas.saveLayerAlpha(M, min2, max, f20, ex7.d4);
                            canvas.clipRect(M, min2, max, f20);
                            d(canvas, f, f2, f19, M, max, f15, f16);
                            ymbVar = this;
                            f6 = f2;
                            f5 = f;
                            LinearGradient linearGradient = ymbVar.L;
                            Paint paint = ymbVar.K;
                            if (linearGradient != null && ymbVar.M == min2 && ymbVar.N == f20) {
                                f12 = f20;
                                f11 = min2;
                            } else {
                                ymbVar.M = min2;
                                ymbVar.N = f20;
                                LinearGradient linearGradient2 = new LinearGradient(0.0f, min2, 0.0f, f20, 0, -16777216, Shader.TileMode.CLAMP);
                                f11 = min2;
                                f12 = f20;
                                ymbVar.L = linearGradient2;
                                paint.setShader(linearGradient2);
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            }
                            paint.setAlpha(Math.round(f10 * 255.0f));
                            canvas2 = canvas;
                            canvas2.drawRect(M, f11, max, f12, paint);
                            canvas2.restoreToCount(saveLayerAlpha);
                        }
                        canvas2.save();
                        canvas2.translate(f5, f6);
                        aoVar = ymbVar.c;
                        aoVar.draw(canvas2);
                        jnVar = ymbVar.C;
                        if (jnVar != null && !jnVar.a.isEmpty() && i2 > 0 && ymbVar.r != null) {
                            ymbVar.E.rewind();
                            ymbVar.r.getSelectionPath(0, i2, ymbVar.E);
                            canvas2.clipPath(ymbVar.E);
                            nn.drawAnimatedEmojis(canvas2, ymbVar.r, ymbVar.C, 0.0f, null, 0.0f, r1.getHeight(), 0.0f, 1.0f);
                        }
                        canvas.restore();
                        if (!aoVar.g() || vmbVar.b() || ymbVar.x.b() || ymbVar.B.b() || !(ymbVar.y == 0 || ymbVar.z)) {
                            view.invalidate();
                        }
                        return;
                    }
                    ymbVar = this;
                    f5 = f;
                    f6 = f2;
                    vmbVar = vmbVar3;
                }
                canvas2 = canvas;
                canvas2.save();
                canvas2.translate(f5, f6);
                aoVar = ymbVar.c;
                aoVar.draw(canvas2);
                jnVar = ymbVar.C;
                if (jnVar != null) {
                    ymbVar.E.rewind();
                    ymbVar.r.getSelectionPath(0, i2, ymbVar.E);
                    canvas2.clipPath(ymbVar.E);
                    nn.drawAnimatedEmojis(canvas2, ymbVar.r, ymbVar.C, 0.0f, null, 0.0f, r1.getHeight(), 0.0f, 1.0f);
                }
                canvas.restore();
                if (aoVar.g()) {
                }
                view.invalidate();
            }
            this.z = true;
        }
        f4 = 1.0f;
        float e2 = this.j.e(this.u == null && !this.z);
        staticLayout = this.u;
        View view2 = this.a;
        vmb vmbVar32 = this.w;
        if (staticLayout != null) {
        }
        canvas2 = canvas;
        canvas2.save();
        canvas2.translate(f5, f6);
        aoVar = ymbVar.c;
        aoVar.draw(canvas2);
        jnVar = ymbVar.C;
        if (jnVar != null) {
        }
        canvas.restore();
        if (aoVar.g()) {
        }
        view2.invalidate();
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        if (f7 <= f6) {
            return;
        }
        int save = canvas.save();
        canvas.clipRect(f4, f6, f5, f7);
        if (f8 > 0.0f) {
            int i = (int) (255.0f * f8);
            uh6 uh6Var = this.e;
            if (uh6Var.w.getAlpha() != i) {
                uh6Var.setAlpha(i);
            }
            uh6Var.draw(canvas);
        }
        if (f9 > 0.0f) {
            int i2 = this.v;
            StaticLayout staticLayout = this.u;
            float lineTop = i2 >= 0 ? staticLayout.getLineTop(i2) : staticLayout.getHeight();
            float min = Math.min(1.0f, Math.max(0.0f, f9));
            TextPaint textPaint = this.h;
            TextPaint textPaint2 = this.b;
            textPaint.set(textPaint2);
            textPaint.setColor((textPaint2.getColor() & 16777215) | (Math.round(Color.alpha(r3) * min) << 24));
            textPaint.linkColor = (16777215 & textPaint2.linkColor) | (Math.round(Color.alpha(r2) * min) << 24);
            try {
                canvas.save();
                canvas.translate(f, f2);
                canvas.clipRect(-nm.M(4.0f), -nm.M(4.0f), this.l + nm.M(4.0f), lineTop);
                this.u.draw(canvas);
                nn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, 0.0f, lineTop, 0.0f, f9);
                canvas.restore();
                if (this.v >= 0) {
                    canvas.save();
                    canvas.translate(f, f2 + f3);
                    canvas.clipRect(-nm.M(4.0f), lineTop, this.l + nm.M(4.0f), this.u.getHeight() + nm.M(4.0f));
                    this.u.draw(canvas);
                    nn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, lineTop, r2.getHeight(), 0.0f, f9);
                    canvas.restore();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        canvas.restoreToCount(save);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8;
        float height = this.u.getHeight() + f2 + f3 + nm.M(4.0f);
        float M = nm.M(48.0f);
        wmb e = e(f, f2, f3);
        float f9 = e.a;
        if (e.b) {
            canvas.saveLayerAlpha(f4, e.c, f5, e.d, ex7.d4);
            c(canvas, f, f2, f3, f4, f5, e.c, e.d, f6, f7);
            float M2 = nm.M(10.0f);
            boolean z = e.f;
            Paint paint = this.i;
            if (z) {
                float f10 = e.e - M2;
                paint.setShader(new LinearGradient(f10, 0.0f, f10 - M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                canvas.drawRect(Math.max(f4, (e.e - M2) - M), e.c, f5, e.d, paint);
                f8 = f5;
            } else {
                float f11 = e.e + M2;
                paint.setShader(new LinearGradient(f11, 0.0f, f11 + M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                f8 = f5;
                canvas.drawRect(f4, e.c, Math.min(f8, e.e + M2 + M), e.d, paint);
            }
            canvas.restore();
            f9 = e.d;
        } else {
            f8 = f5;
        }
        float f12 = f9;
        if (f12 < height) {
            c(canvas, f, f2, f3, f4, f8, f12, height, f6, f7);
        }
    }

    public final wmb e(float f, float f2, float f3) {
        float f4 = 4.0f;
        wmb wmbVar = this.R;
        wmbVar.a = f2 - nm.M(4.0f);
        int i = 0;
        wmbVar.b = false;
        if (this.r != null && this.u != null) {
            float a = this.x.a();
            if (a > 0.0f) {
                int floor = (int) Math.floor(a);
                float f5 = a - floor;
                int lineCount = this.r.getLineCount();
                if (floor >= lineCount) {
                    floor = lineCount - 1;
                    f5 = 1.0f;
                }
                float lineTop = f2 + this.r.getLineTop(floor);
                float lineBottom = f2 + this.r.getLineBottom(floor);
                wmbVar.f = this.r.getParagraphDirection(floor) == -1;
                int lineCount2 = this.u.getLineCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= lineCount2) {
                        break;
                    }
                    int i3 = this.v;
                    float f6 = f2 + ((i3 < 0 || i2 < i3) ? 0.0f : f3);
                    float lineTop2 = (this.u.getLineTop(i2) + f6) - (i2 == 0 ? nm.M(f4) : i);
                    float f7 = f4;
                    float lineBottom2 = this.u.getLineBottom(i2) + f6 + (i2 == lineCount2 + (-1) ? nm.M(f7) : i);
                    float lineBottom3 = ((this.u.getLineBottom(i2) + this.u.getLineTop(i2)) / 2.0f) + f6;
                    if (lineBottom3 < lineTop) {
                        wmbVar.a = lineBottom2;
                        i2++;
                        f4 = f7;
                        i = 0;
                    } else if (lineBottom3 < lineBottom && f5 > 0.0f) {
                        wmbVar.b = true;
                        wmbVar.c = lineTop2;
                        wmbVar.d = lineBottom2;
                        boolean z = wmbVar.f;
                        float f8 = this.l;
                        wmbVar.e = z ? sh4.z(1.0f, f5, f8, f) : (f8 * f5) + f;
                    }
                }
            }
        }
        return wmbVar;
    }

    public final boolean f() {
        if ((!this.z && this.u != null) || this.c.g() || this.w.b() || this.x.b() || this.B.b() || i() < this.q.length()) {
            return false;
        }
        ArrayList arrayList = this.s;
        return !arrayList.isEmpty() && ((xmb) h50.g(1, arrayList)).b == null;
    }

    public final void g() {
        this.J = null;
        if (this.t == null || this.l <= 0) {
            this.u = null;
            return;
        }
        TextPaint textPaint = this.b;
        TextPaint textPaint2 = this.h;
        textPaint2.set(textPaint);
        StaticLayout h = h(this.t, textPaint2, this.l, this.m, this.n, this.o, this.p ? 1 : 0);
        this.u = h;
        this.D = nn.update(0, this.a, this.D, h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i() {
        int length = this.q.length();
        ao aoVar = this.c;
        ArrayList arrayList = aoVar.e;
        CharSequence charSequence = aoVar.d;
        int length2 = charSequence == null ? 0 : charSequence.length();
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        loop0: while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            zn znVar = (zn) arrayList.get(i);
            if (znVar.q != null) {
                if (uptimeMillis < znVar.p) {
                    int i2 = 0;
                    while (true) {
                        xn[] xnVarArr = znVar.q;
                        if (i2 < xnVarArr.length) {
                            xn xnVar = xnVarArr[i2];
                            if (xnVar.g > uptimeMillis) {
                                length2 = xnVar.a;
                                break loop0;
                            }
                            i2++;
                        }
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (znVar.o > 0 && znVar.n > uptimeMillis && znVar.l <= 0.01f) {
                    length2 = znVar.d;
                    break;
                }
                i++;
            }
        }
        return Math.min(length, length2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
    
        if ((r10.b == null) == (r9.b == null)) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(CharSequence charSequence, int i, CharSequence charSequence2, int i2, boolean z) {
        int i3;
        CharSequence charSequence3;
        CharSequence charSequence4;
        View view = this.a;
        boolean z2 = false;
        boolean z3 = z && this.r != null && this.l > 0 && view.isAttachedToWindow();
        int length = charSequence.length();
        boolean z4 = charSequence2 != null && charSequence2.length() > 0;
        int max = Math.max(0, Math.min(length, i));
        if (z4) {
            i3 = Math.max(0, Math.min(i2, charSequence2.length()));
            charSequence3 = charSequence2;
        } else {
            i3 = 0;
            charSequence3 = null;
        }
        xmb xmbVar = new xmb(max, i3, charSequence3);
        ArrayList arrayList = this.s;
        if (!z3) {
            arrayList.clear();
            this.A = 0.0f;
            this.v = -1;
            this.w.c(false, 0.0f);
            this.x.c(false, 0.0f);
            this.y = 0L;
            this.z = !z4;
            if (z4) {
                if (i > 0 && (charSequence4 = this.t) != null && charSequence2.length() <= charSequence4.length()) {
                    int length2 = charSequence4.length() - charSequence2.length();
                    for (int i4 = 0; i4 < charSequence2.length(); i4++) {
                        if (charSequence4.charAt(length2 + i4) == charSequence2.charAt(i4)) {
                        }
                    }
                }
                this.t = charSequence2;
                break;
            }
            if (!z4) {
                this.t = null;
            }
            g();
        }
        xmb xmbVar2 = arrayList.isEmpty() ? null : (xmb) h50.g(1, arrayList);
        if (xmbVar2 != null && xmbVar2.a == xmbVar.a) {
        }
        arrayList.add(xmbVar);
        this.q = charSequence;
        int i5 = this.l;
        if (i5 > 0) {
            StaticLayout h = h(charSequence, this.b, i5, this.m, this.n, this.o, 0);
            this.r = h;
            this.C = nn.update(0, view, this.C, h);
            this.c.m(this.r, z3);
            l(z3);
        }
        if (!z3) {
            if (this.u != null && !this.z) {
                z2 = true;
            }
            this.j.g(z2, true);
        }
        view.invalidate();
    }

    public final void k(int i) {
        int max = Math.max(1, i);
        if (this.l == max) {
            return;
        }
        this.l = max;
        boolean z = false;
        this.Q = false;
        this.A = 0.0f;
        this.v = -1;
        this.w.c(false, 0.0f);
        StaticLayout h = h(this.q, this.b, this.l, this.m, this.n, this.o, 0);
        this.r = h;
        this.C = nn.update(0, this.a, this.C, h);
        this.c.m(this.r, false);
        g();
        l(false);
        if (this.u != null && !this.z) {
            z = true;
        }
        this.j.g(z, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z) {
        float f;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.r == null) {
            return;
        }
        int i = z ? i() : this.q.length();
        xmb xmbVar = null;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (((xmb) arrayList.get(i2)).a <= i) {
                xmbVar = (xmb) arrayList.get(i2);
            }
            i2++;
        }
        int i3 = i;
        while (true) {
            if (i3 <= 0) {
                f = 0.0f;
                break;
            } else {
                if (this.q.charAt(i3 - 1) != '\n') {
                    StaticLayout staticLayout = this.r;
                    f = staticLayout.getLineBottom(staticLayout.getLineForOffset(i3));
                    break;
                }
                i3--;
            }
        }
        vmb vmbVar = this.w;
        boolean z3 = true;
        if (xmbVar != null) {
            CharSequence charSequence = xmbVar.b;
            if (charSequence == null) {
                if (!this.z) {
                    if (!z || this.u == null) {
                        this.z = true;
                    } else if (this.y == 0) {
                        this.y = SystemClock.uptimeMillis();
                    }
                }
            } else if (this.u != null && this.t != null && charSequence.length() <= this.t.length()) {
                int length = this.t.length() - charSequence.length();
                int min = Math.min(xmbVar.c, charSequence.length());
                int min2 = Math.min(i, this.q.length());
                int i4 = xmbVar.a;
                loop2: while (true) {
                    z2 = z3;
                    if (i4 >= min2) {
                        break;
                    }
                    if (this.q.charAt(i4) == '\n') {
                        while (i4 < min2) {
                            if (this.q.charAt(i4) == '\n') {
                                i4++;
                            } else {
                                while (min < charSequence.length() && charSequence.charAt(min) == '\n') {
                                    min++;
                                }
                                while (min < charSequence.length() && charSequence.charAt(min) != '\n') {
                                    min++;
                                }
                            }
                        }
                        break loop2;
                    }
                    i4++;
                    z3 = z2;
                }
                int i5 = length + min;
                int i6 = i5;
                while (i6 < this.t.length() && this.t.charAt(i6) == '\n') {
                    i6++;
                }
                if (i6 < this.t.length() && i5 > 0) {
                    int lineForOffset = this.u.getLineForOffset(i5 - 1);
                    int lineForOffset2 = this.u.getLineForOffset(i6);
                    if (i3 > 0) {
                        StaticLayout staticLayout2 = this.r;
                        f5 = a(staticLayout2, staticLayout2.getLineForOffset(i3));
                    } else {
                        f5 = 0.0f;
                    }
                    if (f5 - a(this.u, lineForOffset) > vmbVar.c + 0.5f && lineForOffset2 > lineForOffset) {
                        if (this.v < 0) {
                            this.v = lineForOffset2;
                        }
                        vmbVar.c(z, Math.round(r5));
                    }
                }
                if (i <= 0) {
                    int lineForOffset3 = this.r.getLineForOffset(i);
                    int lineStart = this.r.getLineStart(lineForOffset3);
                    if (i >= this.r.getLineEnd(lineForOffset3) && lineForOffset3 < this.r.getLineCount() - 1) {
                        f4 = 1.0f;
                    } else if (i <= lineStart) {
                        f4 = 0.0f;
                    } else {
                        float primaryHorizontal = this.r.getPrimaryHorizontal(i);
                        StaticLayout staticLayout3 = this.r;
                        int paragraphDirection = staticLayout3.getParagraphDirection(staticLayout3.getLineForOffset(i));
                        int i7 = this.l;
                        if (paragraphDirection == -1) {
                            f3 = i7;
                            primaryHorizontal = f3 - primaryHorizontal;
                        } else {
                            f3 = i7;
                        }
                        f4 = primaryHorizontal / f3;
                    }
                    f2 = Math.max(0.0f, Math.min(1.0f, f4)) + lineForOffset3;
                } else {
                    f2 = 0.0f;
                }
                vmb vmbVar2 = this.x;
                if (z) {
                    vmbVar2.c(false, f2);
                } else if (f2 > vmbVar2.c) {
                    vmbVar2.c(z2, f2);
                }
                if (xmbVar != null && xmbVar.b == null) {
                    f = this.r.getHeight();
                }
                if (this.u != null) {
                    f = Math.max(f, r2.getHeight() + (this.v >= 0 ? vmbVar.c : 0.0f));
                }
                float max = Math.max(f, this.A);
                this.A = max;
                this.B.c(z, max);
            }
        }
        z2 = true;
        if (i <= 0) {
        }
        vmb vmbVar22 = this.x;
        if (z) {
        }
        if (xmbVar != null) {
            f = this.r.getHeight();
        }
        if (this.u != null) {
        }
        float max2 = Math.max(f, this.A);
        this.A = max2;
        this.B.c(z, max2);
    }
}
