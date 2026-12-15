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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class zgb {
    public ed6 a;
    public bn b;
    public final ad6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public xgb[] h;
    public final ArrayList i;
    public final Stack j;
    public final xl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public wgb o;
    public wgb p;
    public boolean q;
    public final gn r;
    public final lh6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ ahb v;

    public zgb(ahb ahbVar) {
        this.v = ahbVar;
        this.c = new ad6(ahbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(ahbVar.L, 0L, 400L, f73.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new xl0(ahbVar, arrayList, new jpa(this, (byte) 20));
        lh6 lh6Var = new lh6();
        this.s = lh6Var;
        lh6Var.m(this.t);
        lh6Var.k(4.0f);
        lh6Var.h(vxb.p1(0.3f, -1), vxb.p1(0.1f, -1), vxb.p1(0.2f, -1), vxb.p1(0.7f, -1));
        lh6Var.setCallback(ahbVar);
    }

    public final int a(int i) {
        int i2;
        wgb wgbVar = this.o;
        int i3 = 0;
        if (wgbVar != null) {
            i2 = bm.M(8.0f) + wgbVar.b();
        } else {
            i2 = 0;
        }
        wgb wgbVar2 = this.p;
        if (wgbVar2 != null) {
            i3 = bm.M(8.0f) + wgbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ahb ahbVar = this.v;
        if (staticLayout == null) {
            return i - ((ahbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ahbVar.b) {
            return i - ((ahbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ahbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ahb ahbVar = this.v;
        bhb bhbVar = ahbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = bm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bhbVar.getWidth(), bhbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                lh6 lh6Var = this.s;
                lh6Var.setAlpha((int) (d * 255.0f * U1));
                lh6Var.draw(canvas2);
                ahbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ahb ahbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ahbVar.a;
        bhb bhbVar = ahbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ahbVar.G, ahbVar.H);
            wgb wgbVar = this.o;
            int width = ahbVar.getWidth();
            int i3 = ahbVar.G;
            wgbVar.a(canvas, (width - i3) - i3);
            int M = bm.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ahbVar.G, ahbVar.H + i);
        if (this.c.g(canvas)) {
            ahbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (bhbVar.W.w()) {
                canvas.save();
                canvas.translate(ahbVar.G, ahbVar.H + i);
                bhbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ahbVar.G, ahbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, ahbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ahbVar.G, ahbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xgb[] xgbVarArr = this.h;
                    if (i4 >= xgbVarArr.length) {
                        break;
                    }
                    xgb xgbVar = xgbVarArr[i4];
                    if (xgbVar != null) {
                        canvas.save();
                        float f3 = xgbVar.c;
                        float f4 = xgbVar.e;
                        float f5 = ahbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = bm.U1(f3, f4, f5);
                            float U12 = bm.U1(xgbVar.d, xgbVar.f, f73.g.getInterpolation(ahbVar.x));
                            canvas.translate(ahbVar.G + U1, ahbVar.H + i + U12);
                            if (z) {
                                f(xgbVar.b, ahbVar.G + U1, ahbVar.H + i + U12);
                            }
                            xgbVar.b.draw(canvas);
                            xm update2 = bn.update(0, ahbVar, xgbVar.a, xgbVar.b);
                            xgbVar.a = update2;
                            bn.drawAnimatedEmojis(canvas, xgbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(ahbVar.G + f4, ahbVar.H + i + xgbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, xgbVar.b.getWidth(), xgbVar.b.getHeight(), (int) (ahbVar.x * 255.0f), 31);
                            d(xgbVar.b, canvas, arrayList);
                            if (z) {
                                f(xgbVar.b, ahbVar.G + xgbVar.e, ahbVar.H + i + xgbVar.f);
                            }
                            xgbVar.b.draw(canvas);
                            xm update3 = bn.update(0, ahbVar, xgbVar.a, xgbVar.b);
                            xgbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            bn.drawAnimatedEmojis(canvas, xgbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ahbVar.x, porterDuffColorFilter);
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
            canvas.translate(ahbVar.G, ahbVar.H + i);
            if (bhbVar.W.w()) {
                bhbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, ahbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ahbVar.G, ahbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ahbVar.G, (bm.X1(ahbVar.x, this.m, this.l) + ahbVar.H) - this.p.b());
            wgb wgbVar2 = this.p;
            int width2 = ahbVar.getWidth();
            int i5 = ahbVar.G;
            wgbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            zya.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        ahb ahbVar = this.v;
        bhb bhbVar = ahbVar.L;
        TextPaint textPaint = ahbVar.d;
        zgb[] zgbVarArr = ahbVar.r;
        TextPaint textPaint2 = ahbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            wgb wgbVar = this.o;
            if (wgbVar != null) {
                i3 = bm.M(4.0f) + wgbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            wgb wgbVar2 = this.p;
            if (wgbVar2 != null) {
                i3 = ms9.v(4.0f, wgbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == zgbVarArr[0]) {
                ahbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ahb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        wgb wgbVar3 = this.o;
        int M = wgbVar3 != null ? bm.M(8.0f) + wgbVar3.b() : 0;
        wgb wgbVar4 = this.p;
        if (wgbVar4 != null) {
            this.l = ms9.v(8.0f, wgbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        ahbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ahbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (ahbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == zgbVarArr[0]) {
                String M0 = fi6.M0(2131744973, null);
                ahbVar.w = ahb.a(i, textPaint, M0);
                ahbVar.h = ((ahbVar.H + M) + topPadding) - bm.O(0.3f);
                ahbVar.n = (ahbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            wgb wgbVar5 = this.o;
            int M2 = topPadding2 + (wgbVar5 != null ? bm.M(8.0f) + wgbVar5.b() : 0);
            wgb wgbVar6 = this.p;
            this.m = M2 + (wgbVar6 != null ? bm.M(8.0f) + wgbVar6.b() : 0);
            this.g = ahb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            zya.c(bhbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xgb[] xgbVarArr = this.h;
                    if (i4 >= xgbVarArr.length) {
                        break;
                    }
                    xgb xgbVar = xgbVarArr[i4];
                    if (xgbVar != null) {
                        bn.release(bhbVar, xgbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new xgb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = ahb.a(i, textPaint2, subSequence);
                        xgb xgbVar2 = new xgb();
                        this.h[i5 - 3] = xgbVar2;
                        xgbVar2.b = a2;
                        xgbVar2.e = this.e.getLineLeft(i5);
                        xgbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < ahbVar.n - bm.M(16.0f)) {
                            xgbVar2.d = topPadding;
                            xgbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            xgbVar2.d = xgbVar2.f;
                            xgbVar2.c = xgbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == zgbVarArr[0]) {
                ahbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            zya.c(ahbVar, this.e, stack, arrayList);
        }
        int i6 = ahbVar.G;
        int i7 = ahbVar.H;
        xl0 xl0Var = this.k;
        xl0Var.b = i6;
        xl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            ahb ahbVar = this.v;
            float f4 = lineLeft - (ahbVar.G / 3.0f);
            float lineRight = (ahbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (ahbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (ahbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, wgb wgbVar, wgb wgbVar2) {
        this.n = charSequence;
        this.o = wgbVar;
        this.p = wgbVar2;
        byte b = 0;
        ahb ahbVar = this.v;
        if (wgbVar != null) {
            ygb ygbVar = new ygb(this, b);
            wgbVar.r = ahbVar;
            wgbVar.s = ygbVar;
            new wj9(ahbVar);
            wgbVar.j.setCallback(ahbVar);
            wgbVar.h.a = ahbVar;
            wgbVar.i.a = ahbVar;
            wgbVar.c();
        }
        wgb wgbVar3 = this.p;
        if (wgbVar3 != null) {
            ygb ygbVar2 = new ygb(this, (byte) 1);
            wgbVar3.r = ahbVar;
            wgbVar3.s = ygbVar2;
            new wj9(ahbVar);
            wgbVar3.j.setCallback(ahbVar);
            wgbVar3.h.a = ahbVar;
            wgbVar3.i.a = ahbVar;
            wgbVar3.c();
        }
        ahbVar.s = 0;
        ahbVar.requestLayout();
    }
}
