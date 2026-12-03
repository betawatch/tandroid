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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ycb {
    public na6 a;
    public om b;
    public final ja6 c;
    public km d;
    public StaticLayout e;
    public km f;
    public StaticLayout g;
    public wcb[] h;
    public final ArrayList i;
    public final Stack j;
    public final kl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public vcb o;
    public vcb p;
    public boolean q;
    public final tm r;
    public final ue6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ zcb v;

    public ycb(zcb zcbVar) {
        this.v = zcbVar;
        this.c = new ja6(zcbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new tm(zcbVar.L, 0L, 400L, j63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new kl0(zcbVar, arrayList, new woa(this, (byte) 19));
        ue6 ue6Var = new ue6();
        this.s = ue6Var;
        ue6Var.l(this.t);
        ue6Var.j(4.0f);
        ue6Var.g(wtb.p1(0.3f, -1), wtb.p1(0.1f, -1), wtb.p1(0.2f, -1), wtb.p1(0.7f, -1));
        ue6Var.setCallback(zcbVar);
    }

    public final int a(int i) {
        int i2;
        vcb vcbVar = this.o;
        int i3 = 0;
        if (vcbVar != null) {
            i2 = ol.M(8.0f) + vcbVar.b();
        } else {
            i2 = 0;
        }
        vcb vcbVar2 = this.p;
        if (vcbVar2 != null) {
            i3 = ol.M(8.0f) + vcbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        zcb zcbVar = this.v;
        if (staticLayout == null) {
            return i - ((zcbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!zcbVar.b) {
            return i - ((zcbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * zcbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        zcb zcbVar = this.v;
        adb adbVar = zcbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = ol.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, adbVar.getWidth(), adbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                ue6 ue6Var = this.s;
                ue6Var.setAlpha((int) (d * 255.0f * S1));
                ue6Var.draw(canvas2);
                zcbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        zcb zcbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = zcbVar.a;
        adb adbVar = zcbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(zcbVar.G, zcbVar.H);
            vcb vcbVar = this.o;
            int width = zcbVar.getWidth();
            int i3 = zcbVar.G;
            vcbVar.a(canvas, (width - i3) - i3);
            int M = ol.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(zcbVar.G, zcbVar.H + i);
        if (this.c.g(canvas)) {
            zcbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (adbVar.W.w()) {
                canvas.save();
                canvas.translate(zcbVar.G, zcbVar.H + i);
                adbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(zcbVar.G, zcbVar.H + i);
                d(this.g, canvas, arrayList3);
                km update = om.update(0, zcbVar, this.f, this.g);
                this.f = update;
                om.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, zcbVar.G, zcbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    wcb[] wcbVarArr = this.h;
                    if (i4 >= wcbVarArr.length) {
                        break;
                    }
                    wcb wcbVar = wcbVarArr[i4];
                    if (wcbVar != null) {
                        canvas.save();
                        float f3 = wcbVar.c;
                        float f4 = wcbVar.e;
                        float f5 = zcbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = ol.S1(f3, f4, f5);
                            float S12 = ol.S1(wcbVar.d, wcbVar.f, j63.g.getInterpolation(zcbVar.x));
                            canvas.translate(zcbVar.G + S1, zcbVar.H + i + S12);
                            if (z) {
                                f(wcbVar.b, zcbVar.G + S1, zcbVar.H + i + S12);
                            }
                            wcbVar.b.draw(canvas);
                            km update2 = om.update(0, zcbVar, wcbVar.a, wcbVar.b);
                            wcbVar.a = update2;
                            om.drawAnimatedEmojis(canvas, wcbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(zcbVar.G + f4, zcbVar.H + i + wcbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, wcbVar.b.getWidth(), wcbVar.b.getHeight(), (int) (zcbVar.x * 255.0f), 31);
                            d(wcbVar.b, canvas, arrayList);
                            if (z) {
                                f(wcbVar.b, zcbVar.G + wcbVar.e, zcbVar.H + i + wcbVar.f);
                            }
                            wcbVar.b.draw(canvas);
                            km update3 = om.update(0, zcbVar, wcbVar.a, wcbVar.b);
                            wcbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            om.drawAnimatedEmojis(canvas, wcbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, zcbVar.x, porterDuffColorFilter);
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
            canvas.translate(zcbVar.G, zcbVar.H + i);
            if (adbVar.W.w()) {
                adbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            km update4 = om.update(0, zcbVar, this.d, this.e);
            this.d = update4;
            om.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, zcbVar.G, zcbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(zcbVar.G, (ol.V1(zcbVar.x, this.m, this.l) + zcbVar.H) - this.p.b());
            vcb vcbVar2 = this.p;
            int width2 = zcbVar.getWidth();
            int i5 = zcbVar.G;
            vcbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            eva.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        zcb zcbVar = this.v;
        adb adbVar = zcbVar.L;
        TextPaint textPaint = zcbVar.d;
        ycb[] ycbVarArr = zcbVar.r;
        TextPaint textPaint2 = zcbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            vcb vcbVar = this.o;
            if (vcbVar != null) {
                i3 = ol.M(4.0f) + vcbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            vcb vcbVar2 = this.p;
            if (vcbVar2 != null) {
                i3 = cn9.w(4.0f, vcbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == ycbVarArr[0]) {
                zcbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = zcb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        vcb vcbVar3 = this.o;
        int M = vcbVar3 != null ? ol.M(8.0f) + vcbVar3.b() : 0;
        vcb vcbVar4 = this.p;
        if (vcbVar4 != null) {
            this.l = cn9.w(8.0f, vcbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        zcbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    zcbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (zcbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == ycbVarArr[0]) {
                String M0 = of6.M0(2131745054, null);
                zcbVar.w = zcb.a(i, textPaint, M0);
                zcbVar.h = ((zcbVar.H + M) + topPadding) - ol.O(0.3f);
                zcbVar.n = (zcbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            vcb vcbVar5 = this.o;
            int M2 = topPadding2 + (vcbVar5 != null ? ol.M(8.0f) + vcbVar5.b() : 0);
            vcb vcbVar6 = this.p;
            this.m = M2 + (vcbVar6 != null ? ol.M(8.0f) + vcbVar6.b() : 0);
            this.g = zcb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            eva.c(adbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    wcb[] wcbVarArr = this.h;
                    if (i4 >= wcbVarArr.length) {
                        break;
                    }
                    wcb wcbVar = wcbVarArr[i4];
                    if (wcbVar != null) {
                        om.release(adbVar, wcbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new wcb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = zcb.a(i, textPaint2, subSequence);
                        wcb wcbVar2 = new wcb();
                        this.h[i5 - 3] = wcbVar2;
                        wcbVar2.b = a2;
                        wcbVar2.e = this.e.getLineLeft(i5);
                        wcbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < zcbVar.n - ol.M(16.0f)) {
                            wcbVar2.d = topPadding;
                            wcbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            wcbVar2.d = wcbVar2.f;
                            wcbVar2.c = wcbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == ycbVarArr[0]) {
                zcbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            eva.c(zcbVar, this.e, stack, arrayList);
        }
        int i6 = zcbVar.G;
        int i7 = zcbVar.H;
        kl0 kl0Var = this.k;
        kl0Var.b = i6;
        kl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            zcb zcbVar = this.v;
            float f4 = lineLeft - (zcbVar.G / 3.0f);
            float lineRight = (zcbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (zcbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (zcbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, vcb vcbVar, vcb vcbVar2) {
        this.n = charSequence;
        this.o = vcbVar;
        this.p = vcbVar2;
        byte b = 0;
        zcb zcbVar = this.v;
        if (vcbVar != null) {
            xcb xcbVar = new xcb(this, b);
            vcbVar.r = zcbVar;
            vcbVar.s = xcbVar;
            new jg9(zcbVar);
            vcbVar.j.setCallback(zcbVar);
            vcbVar.h.a = zcbVar;
            vcbVar.i.a = zcbVar;
            vcbVar.c();
        }
        vcb vcbVar3 = this.p;
        if (vcbVar3 != null) {
            xcb xcbVar2 = new xcb(this, (byte) 1);
            vcbVar3.r = zcbVar;
            vcbVar3.s = xcbVar2;
            new jg9(zcbVar);
            vcbVar3.j.setCallback(zcbVar);
            vcbVar3.h.a = zcbVar;
            vcbVar3.i.a = zcbVar;
            vcbVar3.c();
        }
        zcbVar.s = 0;
        zcbVar.requestLayout();
    }
}
