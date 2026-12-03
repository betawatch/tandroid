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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class zcb {
    public oa6 a;
    public om b;
    public final ka6 c;
    public km d;
    public StaticLayout e;
    public km f;
    public StaticLayout g;
    public xcb[] h;
    public final ArrayList i;
    public final Stack j;
    public final kl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public wcb o;
    public wcb p;
    public boolean q;
    public final tm r;
    public final ve6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ adb v;

    public zcb(adb adbVar) {
        this.v = adbVar;
        this.c = new ka6(adbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new tm(adbVar.L, 0L, 400L, j63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new kl0(adbVar, arrayList, new xoa(this, (byte) 19));
        ve6 ve6Var = new ve6();
        this.s = ve6Var;
        ve6Var.l(this.t);
        ve6Var.j(4.0f);
        ve6Var.g(xtb.p1(0.3f, -1), xtb.p1(0.1f, -1), xtb.p1(0.2f, -1), xtb.p1(0.7f, -1));
        ve6Var.setCallback(adbVar);
    }

    public final int a(int i) {
        int i2;
        wcb wcbVar = this.o;
        int i3 = 0;
        if (wcbVar != null) {
            i2 = ol.M(8.0f) + wcbVar.b();
        } else {
            i2 = 0;
        }
        wcb wcbVar2 = this.p;
        if (wcbVar2 != null) {
            i3 = ol.M(8.0f) + wcbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        adb adbVar = this.v;
        if (staticLayout == null) {
            return i - ((adbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!adbVar.b) {
            return i - ((adbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * adbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        adb adbVar = this.v;
        bdb bdbVar = adbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = ol.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bdbVar.getWidth(), bdbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                ve6 ve6Var = this.s;
                ve6Var.setAlpha((int) (d * 255.0f * S1));
                ve6Var.draw(canvas2);
                adbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        adb adbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = adbVar.a;
        bdb bdbVar = adbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(adbVar.G, adbVar.H);
            wcb wcbVar = this.o;
            int width = adbVar.getWidth();
            int i3 = adbVar.G;
            wcbVar.a(canvas, (width - i3) - i3);
            int M = ol.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(adbVar.G, adbVar.H + i);
        if (this.c.g(canvas)) {
            adbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (bdbVar.W.w()) {
                canvas.save();
                canvas.translate(adbVar.G, adbVar.H + i);
                bdbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(adbVar.G, adbVar.H + i);
                d(this.g, canvas, arrayList3);
                km update = om.update(0, adbVar, this.f, this.g);
                this.f = update;
                om.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, adbVar.G, adbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xcb[] xcbVarArr = this.h;
                    if (i4 >= xcbVarArr.length) {
                        break;
                    }
                    xcb xcbVar = xcbVarArr[i4];
                    if (xcbVar != null) {
                        canvas.save();
                        float f3 = xcbVar.c;
                        float f4 = xcbVar.e;
                        float f5 = adbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = ol.S1(f3, f4, f5);
                            float S12 = ol.S1(xcbVar.d, xcbVar.f, j63.g.getInterpolation(adbVar.x));
                            canvas.translate(adbVar.G + S1, adbVar.H + i + S12);
                            if (z) {
                                f(xcbVar.b, adbVar.G + S1, adbVar.H + i + S12);
                            }
                            xcbVar.b.draw(canvas);
                            km update2 = om.update(0, adbVar, xcbVar.a, xcbVar.b);
                            xcbVar.a = update2;
                            om.drawAnimatedEmojis(canvas, xcbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(adbVar.G + f4, adbVar.H + i + xcbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, xcbVar.b.getWidth(), xcbVar.b.getHeight(), (int) (adbVar.x * 255.0f), 31);
                            d(xcbVar.b, canvas, arrayList);
                            if (z) {
                                f(xcbVar.b, adbVar.G + xcbVar.e, adbVar.H + i + xcbVar.f);
                            }
                            xcbVar.b.draw(canvas);
                            km update3 = om.update(0, adbVar, xcbVar.a, xcbVar.b);
                            xcbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            om.drawAnimatedEmojis(canvas, xcbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, adbVar.x, porterDuffColorFilter);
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
            canvas.translate(adbVar.G, adbVar.H + i);
            if (bdbVar.W.w()) {
                bdbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            km update4 = om.update(0, adbVar, this.d, this.e);
            this.d = update4;
            om.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, adbVar.G, adbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(adbVar.G, (ol.V1(adbVar.x, this.m, this.l) + adbVar.H) - this.p.b());
            wcb wcbVar2 = this.p;
            int width2 = adbVar.getWidth();
            int i5 = adbVar.G;
            wcbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            fva.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        adb adbVar = this.v;
        bdb bdbVar = adbVar.L;
        TextPaint textPaint = adbVar.d;
        zcb[] zcbVarArr = adbVar.r;
        TextPaint textPaint2 = adbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            wcb wcbVar = this.o;
            if (wcbVar != null) {
                i3 = ol.M(4.0f) + wcbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            wcb wcbVar2 = this.p;
            if (wcbVar2 != null) {
                i3 = dn9.w(4.0f, wcbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == zcbVarArr[0]) {
                adbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = adb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        wcb wcbVar3 = this.o;
        int M = wcbVar3 != null ? ol.M(8.0f) + wcbVar3.b() : 0;
        wcb wcbVar4 = this.p;
        if (wcbVar4 != null) {
            this.l = dn9.w(8.0f, wcbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        adbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    adbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (adbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == zcbVarArr[0]) {
                String M0 = pf6.M0(2131745054, null);
                adbVar.w = adb.a(i, textPaint, M0);
                adbVar.h = ((adbVar.H + M) + topPadding) - ol.O(0.3f);
                adbVar.n = (adbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            wcb wcbVar5 = this.o;
            int M2 = topPadding2 + (wcbVar5 != null ? ol.M(8.0f) + wcbVar5.b() : 0);
            wcb wcbVar6 = this.p;
            this.m = M2 + (wcbVar6 != null ? ol.M(8.0f) + wcbVar6.b() : 0);
            this.g = adb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            fva.c(bdbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xcb[] xcbVarArr = this.h;
                    if (i4 >= xcbVarArr.length) {
                        break;
                    }
                    xcb xcbVar = xcbVarArr[i4];
                    if (xcbVar != null) {
                        om.release(bdbVar, xcbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new xcb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = adb.a(i, textPaint2, subSequence);
                        xcb xcbVar2 = new xcb();
                        this.h[i5 - 3] = xcbVar2;
                        xcbVar2.b = a2;
                        xcbVar2.e = this.e.getLineLeft(i5);
                        xcbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < adbVar.n - ol.M(16.0f)) {
                            xcbVar2.d = topPadding;
                            xcbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            xcbVar2.d = xcbVar2.f;
                            xcbVar2.c = xcbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == zcbVarArr[0]) {
                adbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            fva.c(adbVar, this.e, stack, arrayList);
        }
        int i6 = adbVar.G;
        int i7 = adbVar.H;
        kl0 kl0Var = this.k;
        kl0Var.b = i6;
        kl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            adb adbVar = this.v;
            float f4 = lineLeft - (adbVar.G / 3.0f);
            float lineRight = (adbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (adbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (adbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, wcb wcbVar, wcb wcbVar2) {
        this.n = charSequence;
        this.o = wcbVar;
        this.p = wcbVar2;
        byte b = 0;
        adb adbVar = this.v;
        if (wcbVar != null) {
            ycb ycbVar = new ycb(this, b);
            wcbVar.r = adbVar;
            wcbVar.s = ycbVar;
            new kg9(adbVar);
            wcbVar.j.setCallback(adbVar);
            wcbVar.h.a = adbVar;
            wcbVar.i.a = adbVar;
            wcbVar.c();
        }
        wcb wcbVar3 = this.p;
        if (wcbVar3 != null) {
            ycb ycbVar2 = new ycb(this, (byte) 1);
            wcbVar3.r = adbVar;
            wcbVar3.s = ycbVar2;
            new kg9(adbVar);
            wcbVar3.j.setCallback(adbVar);
            wcbVar3.h.a = adbVar;
            wcbVar3.i.a = adbVar;
            wcbVar3.c();
        }
        adbVar.s = 0;
        adbVar.requestLayout();
    }
}
