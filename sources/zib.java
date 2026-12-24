// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class zib {
    public vd6 a;
    public bn b;
    public final rd6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public xib[] h;
    public final ArrayList i;
    public final Stack j;
    public final wl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public wib o;
    public wib p;
    public boolean q;
    public final gn r;
    public final ci6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ ajb v;

    public zib(ajb ajbVar) {
        this.v = ajbVar;
        this.c = new rd6(ajbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(ajbVar.L, 0L, 400L, a73.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new wl0(ajbVar, arrayList, new eea(this, (byte) 24));
        ci6 ci6Var = new ci6();
        this.s = ci6Var;
        ci6Var.m(this.t);
        ci6Var.k(4.0f);
        ci6Var.h(p0c.p1(0.3f, -1), p0c.p1(0.1f, -1), p0c.p1(0.2f, -1), p0c.p1(0.7f, -1));
        ci6Var.setCallback(ajbVar);
    }

    public final int a(int i) {
        int i2;
        wib wibVar = this.o;
        int i3 = 0;
        if (wibVar != null) {
            i2 = bm.M(8.0f) + wibVar.b();
        } else {
            i2 = 0;
        }
        wib wibVar2 = this.p;
        if (wibVar2 != null) {
            i3 = bm.M(8.0f) + wibVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ajb ajbVar = this.v;
        if (staticLayout == null) {
            return i - ((ajbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ajbVar.b) {
            return i - ((ajbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ajbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ajb ajbVar = this.v;
        bjb bjbVar = ajbVar.L;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = bm.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bjbVar.getWidth(), bjbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e > 0.0f || this.q) {
                ci6 ci6Var = this.s;
                ci6Var.setAlpha((int) (e * 255.0f * V1));
                ci6Var.draw(canvas2);
                ajbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ajb ajbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ajbVar.a;
        bjb bjbVar = ajbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ajbVar.G, ajbVar.H);
            wib wibVar = this.o;
            int width = ajbVar.getWidth();
            int i3 = ajbVar.G;
            wibVar.a(canvas, (width - i3) - i3);
            int M = bm.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ajbVar.G, ajbVar.H + i);
        if (this.c.g(canvas)) {
            ajbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (bjbVar.W.w()) {
                canvas.save();
                canvas.translate(ajbVar.G, ajbVar.H + i);
                bjbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ajbVar.G, ajbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, ajbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ajbVar.G, ajbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xib[] xibVarArr = this.h;
                    if (i4 >= xibVarArr.length) {
                        break;
                    }
                    xib xibVar = xibVarArr[i4];
                    if (xibVar != null) {
                        canvas.save();
                        float f3 = xibVar.c;
                        float f4 = xibVar.e;
                        float f5 = ajbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = bm.V1(f3, f4, f5);
                            float V12 = bm.V1(xibVar.d, xibVar.f, a73.g.getInterpolation(ajbVar.x));
                            canvas.translate(ajbVar.G + V1, ajbVar.H + i + V12);
                            if (z) {
                                f(xibVar.b, ajbVar.G + V1, ajbVar.H + i + V12);
                            }
                            xibVar.b.draw(canvas);
                            xm update2 = bn.update(0, ajbVar, xibVar.a, xibVar.b);
                            xibVar.a = update2;
                            bn.drawAnimatedEmojis(canvas, xibVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(ajbVar.G + f4, ajbVar.H + i + xibVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, xibVar.b.getWidth(), xibVar.b.getHeight(), (int) (ajbVar.x * 255.0f), 31);
                            d(xibVar.b, canvas, arrayList);
                            if (z) {
                                f(xibVar.b, ajbVar.G + xibVar.e, ajbVar.H + i + xibVar.f);
                            }
                            xibVar.b.draw(canvas);
                            xm update3 = bn.update(0, ajbVar, xibVar.a, xibVar.b);
                            xibVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            bn.drawAnimatedEmojis(canvas, xibVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ajbVar.x, porterDuffColorFilter);
                            canvas.restore();
                        }
                        canvas.restore();
                        i4 = i2 + 1;
                        arrayList = arrayList2;
                        f2 = 0.0f;
                    }
                    arrayList2 = arrayList;
                    i2 = i4;
                    i4 = i2 + 1;
                    arrayList = arrayList2;
                    f2 = 0.0f;
                }
            }
        } else if (this.e != null) {
            canvas.save();
            canvas.translate(ajbVar.G, ajbVar.H + i);
            if (bjbVar.W.w()) {
                bjbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, ajbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ajbVar.G, ajbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ajbVar.G, (bm.Y1(ajbVar.x, this.m, this.l) + ajbVar.H) - this.p.b());
            wib wibVar2 = this.p;
            int width2 = ajbVar.getWidth();
            int i5 = ajbVar.G;
            wibVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            d1b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        ajb ajbVar = this.v;
        bjb bjbVar = ajbVar.L;
        TextPaint textPaint = ajbVar.d;
        zib[] zibVarArr = ajbVar.r;
        TextPaint textPaint2 = ajbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            wib wibVar = this.o;
            if (wibVar != null) {
                i3 = bm.M(4.0f) + wibVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            wib wibVar2 = this.p;
            if (wibVar2 != null) {
                i3 = nu9.w(4.0f, wibVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == zibVarArr[0]) {
                ajbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ajb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        wib wibVar3 = this.o;
        int M = wibVar3 != null ? bm.M(8.0f) + wibVar3.b() : 0;
        wib wibVar4 = this.p;
        if (wibVar4 != null) {
            this.l = nu9.w(8.0f, wibVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        ajbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ajbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (ajbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == zibVarArr[0]) {
                String M0 = wi6.M0(2131744923, null);
                ajbVar.w = ajb.a(i, textPaint, M0);
                ajbVar.h = ((ajbVar.H + M) + topPadding) - bm.O(0.3f);
                ajbVar.n = (ajbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            wib wibVar5 = this.o;
            int M2 = topPadding2 + (wibVar5 != null ? bm.M(8.0f) + wibVar5.b() : 0);
            wib wibVar6 = this.p;
            this.m = M2 + (wibVar6 != null ? bm.M(8.0f) + wibVar6.b() : 0);
            this.g = ajb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            d1b.c(bjbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xib[] xibVarArr = this.h;
                    if (i4 >= xibVarArr.length) {
                        break;
                    }
                    xib xibVar = xibVarArr[i4];
                    if (xibVar != null) {
                        bn.release(bjbVar, xibVar.a);
                    }
                    i4++;
                }
            }
            this.h = new xib[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = ajb.a(i, textPaint2, subSequence);
                        xib xibVar2 = new xib();
                        this.h[i5 - 3] = xibVar2;
                        xibVar2.b = a2;
                        xibVar2.e = this.e.getLineLeft(i5);
                        xibVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < ajbVar.n - bm.M(16.0f)) {
                            xibVar2.d = topPadding;
                            xibVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            xibVar2.d = xibVar2.f;
                            xibVar2.c = xibVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == zibVarArr[0]) {
                ajbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            d1b.c(ajbVar, this.e, stack, arrayList);
        }
        int i6 = ajbVar.G;
        int i7 = ajbVar.H;
        wl0 wl0Var = this.k;
        wl0Var.b = i6;
        wl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            ajb ajbVar = this.v;
            float f4 = lineLeft - (ajbVar.G / 3.0f);
            float lineRight = (ajbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (ajbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (ajbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, wib wibVar, wib wibVar2) {
        this.n = charSequence;
        this.o = wibVar;
        this.p = wibVar2;
        byte b = 0;
        ajb ajbVar = this.v;
        if (wibVar != null) {
            yib yibVar = new yib(this, b);
            wibVar.r = ajbVar;
            wibVar.s = yibVar;
            new yl9(ajbVar);
            wibVar.j.setCallback(ajbVar);
            wibVar.h.a = ajbVar;
            wibVar.i.a = ajbVar;
            wibVar.c();
        }
        wib wibVar3 = this.p;
        if (wibVar3 != null) {
            yib yibVar2 = new yib(this, (byte) 1);
            wibVar3.r = ajbVar;
            wibVar3.s = yibVar2;
            new yl9(ajbVar);
            wibVar3.j.setCallback(ajbVar);
            wibVar3.h.a = ajbVar;
            wibVar3.i.a = ajbVar;
            wibVar3.c();
        }
        ajbVar.s = 0;
        ajbVar.requestLayout();
    }
}
