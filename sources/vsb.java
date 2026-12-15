// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vsb extends View {
    public static final hsb U = new hsb(0);
    public static final hsb V = new hsb(1);
    public static final hsb W = new hsb(3);
    public static final hsb a0 = new hsb(4);
    public int E;
    public int F;
    public int[] G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    private Path M;
    private Path N;
    public final RectF O;
    public final float[] P;
    public final usb Q;
    public final ArrayList R;
    public boolean S;
    public final tsb T;
    public final yvb a;
    public int b;
    public final lsb c;
    public final lsb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public vsb(Context context, usb usbVar, yvb yvbVar) {
        super(context);
        this.c = new lsb(this, true);
        this.d = new lsb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = bm.M(8.0f);
        this.s = bm.M(9.0f);
        this.w = bm.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = yvbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = usbVar;
        tsb tsbVar = new tsb(this, this);
        this.T = tsbVar;
        jrc.l(this, tsbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(qsb qsbVar, int i, int i2, int i3, int i4) {
        psb psbVar = new psb(i, i2 + i);
        ssb ssbVar = qsbVar.a;
        qsbVar.a = new ssb(ssbVar.a, psbVar, ssbVar.c, ssbVar.d);
        psb psbVar2 = new psb(i3, i4 + i3);
        ssb ssbVar2 = qsbVar.b;
        qsbVar.b = new ssb(ssbVar2.a, psbVar2, ssbVar2.c, ssbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        osb osbVar = new osb(this, arrayList.size());
        qsb qsbVar = new qsb();
        psb psbVar = new psb(i2, i4 + i2);
        hsb hsbVar = a0;
        qsbVar.a = new ssb(false, psbVar, hsbVar, 0.0f);
        qsbVar.b = new ssb(false, new psb(i, i3 + i), hsbVar, 0.0f);
        osbVar.a = qsbVar;
        osbVar.j = i2;
        arrayList.add(osbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        osb osbVar = new osb(this, arrayList.size());
        osbVar.c = pagetablecell;
        qsb qsbVar = new qsb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        psb psbVar = new psb(i2, i4 + i2);
        hsb hsbVar = a0;
        qsbVar.a = new ssb(false, psbVar, hsbVar, 0.0f);
        qsbVar.b = new ssb(false, new psb(i, i3 + i), hsbVar, 1.0f);
        osbVar.a = qsbVar;
        osbVar.j = i2;
        arrayList.add(osbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + r10));
        }
        i();
    }

    public final void d() {
        Throwable th;
        int i = this.n;
        if (i != 0) {
            int childCount = getChildCount();
            int i2 = 1;
            for (int i3 = 0; i3 < childCount; i3++) {
                i2 = (i2 * 31) + e(i3).a.hashCode();
            }
            if (i != i2) {
                i();
                d();
                return;
            }
            return;
        }
        boolean z = this.e == 0;
        int i4 = (z ? this.c : this.d).b;
        if (i4 == Integer.MIN_VALUE) {
            i4 = 0;
        }
        if (i4 < 0 || i4 > 1024) {
            h("Table grid count out of bounds");
            throw null;
        }
        int[] iArr = new int[i4];
        int childCount2 = getChildCount();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount2; i7++) {
            qsb qsbVar = e(i7).a;
            ssb ssbVar = z ? qsbVar.a : qsbVar.b;
            psb psbVar = ssbVar.b;
            boolean z2 = ssbVar.a;
            int a = psbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = psbVar.a;
            }
            ssb ssbVar2 = z ? qsbVar.b : qsbVar.a;
            psb psbVar2 = ssbVar2.b;
            int a2 = psbVar2.a();
            int i8 = psbVar2.a;
            if (a2 > 0) {
                th = null;
                if (psbVar2.a() <= 1024) {
                    boolean z3 = ssbVar2.a;
                    int a3 = psbVar2.a();
                    if (i4 != 0) {
                        a3 = Math.min(a3, i4 - (z3 ? Math.min(i8, i4) : 0));
                    }
                    if (z3) {
                        i6 = i8;
                    }
                    if (i4 != 0) {
                        if (!z2 || !z3) {
                            while (true) {
                                int i9 = i6 + a3;
                                if (i9 <= i4) {
                                    for (int i10 = i6; i10 < i9; i10++) {
                                        if (iArr[i10] <= i5) {
                                        }
                                    }
                                    break;
                                }
                                if (z3) {
                                    i5++;
                                } else if (i9 <= i4) {
                                    i6++;
                                } else {
                                    i5++;
                                    i6 = 0;
                                }
                            }
                        }
                        Arrays.fill(iArr, Math.min(i6, i4), Math.min(i6 + a3, i4), i5 + a);
                    }
                    if (z) {
                        l(qsbVar, i5, a, i6, a3);
                    } else {
                        l(qsbVar, i6, a3, i5, a);
                    }
                    i6 += a3;
                }
            } else {
                th = null;
            }
            h("Table row or column span out of bounds");
            throw th;
        }
        int childCount3 = getChildCount();
        int i11 = 1;
        for (int i12 = 0; i12 < childCount3; i12++) {
            i11 = (i11 * 31) + e(i12).a.hashCode();
        }
        this.n = i11;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tsb tsbVar = this.T;
        if (tsbVar == null || !tsbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final osb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (osb) arrayList.get(i);
        }
        return null;
    }

    public final int f(osb osbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(osbVar, z, z2);
        }
        lsb lsbVar = z ? this.c : this.d;
        if (z2) {
            if (lsbVar.j == null) {
                lsbVar.j = new int[lsbVar.e() + 1];
            }
            if (!lsbVar.k) {
                lsbVar.b(true);
                lsbVar.k = true;
            }
            iArr = lsbVar.j;
        } else {
            if (lsbVar.l == null) {
                lsbVar.l = new int[lsbVar.e() + 1];
            }
            if (!lsbVar.m) {
                lsbVar.b(false);
                lsbVar.m = true;
            }
            iArr = lsbVar.l;
        }
        qsb qsbVar = osbVar.a;
        psb psbVar = (z ? qsbVar.b : qsbVar.a).b;
        return iArr[z2 ? psbVar.a : psbVar.b];
    }

    public final int g(osb osbVar, boolean z, boolean z2) {
        ssb ssbVar;
        lsb lsbVar;
        qsb qsbVar = osbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) qsbVar).leftMargin : ((ViewGroup.MarginLayoutParams) qsbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) qsbVar).topMargin : ((ViewGroup.MarginLayoutParams) qsbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            ssbVar = qsbVar.b;
            lsbVar = this.c;
        } else {
            ssbVar = qsbVar.a;
            lsbVar = this.d;
        }
        psb psbVar = ssbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        lsbVar.e();
        return 0;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.R.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.F;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        lsb lsbVar = this.c;
        lsbVar.k();
        lsb lsbVar2 = this.d;
        lsbVar2.k();
        if (lsbVar == null || lsbVar2 == null) {
            return;
        }
        lsbVar.l();
        lsbVar2.l();
    }

    public final void j(osb osbVar, int i, int i2, boolean z) {
        osbVar.d(f(osbVar, true, false) + f(osbVar, true, true) + i, f(osbVar, false, false) + f(osbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        fsb b;
        usb usbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                osb e = e(i5);
                qsb qsbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(usbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) qsbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) qsbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) qsbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) qsbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) qsbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) qsbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    ssb ssbVar = z2 ? qsbVar.b : qsbVar.a;
                    ssb ssbVar2 = ssb.e;
                    if (ssbVar.a(z2) == a0) {
                        psb psbVar = ssbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[psbVar.b] - g[psbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            nsb nsbVar = e.b;
                            int b3 = nsbVar != null ? nsbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) qsbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) qsbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) qsbVar).width, f, false);
                        }
                    }
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        int size2 = View.MeasureSpec.getSize(i);
        int i6 = this.w << 1;
        int max2 = Math.max(1, (this.b > 1 ? Math.round(size2 * 0.8f) : size2) - i6);
        ArrayList arrayList = new ArrayList(childCount2);
        fsb[] fsbVarArr = new fsb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            osb e2 = e(i7);
            qsb qsbVar2 = e2.a;
            psb psbVar2 = qsbVar2.b.b;
            e2.e(usbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) qsbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) qsbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) qsbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = psbVar2.a;
                    int a = psbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) qsbVar2).height * b4;
                    b = new fsb();
                    b.a = i8;
                    b.b = Math.max(1, a);
                    b.g = true;
                    int max3 = Math.max(0, i9);
                    b.e = max3;
                    b.d = max3;
                } else {
                    Layout a2 = e2.b.a();
                    if (a2 != null) {
                        CharSequence text = a2.getText();
                        textPaint = a2.getPaint();
                        charSequence = text;
                    } else {
                        textPaint = null;
                        charSequence = null;
                    }
                    b = raf.b(charSequence, textPaint, psbVar2.a, psbVar2.a(), i6, max2, e2.e);
                }
                fsbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = raf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            osb e3 = e(i10);
            fsb fsbVar = fsbVarArr[i10];
            if (fsbVar != null) {
                qsb qsbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = fsbVar.e;
                    ((ViewGroup.MarginLayoutParams) qsbVar3).width = i3;
                } else {
                    psb psbVar3 = qsbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, psbVar3.a); max4 < Math.min(this.b, psbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(usbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) qsbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) qsbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) qsbVar3).height, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            e(i).a(canvas, this, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        vsb vsbVar = this;
        vsbVar.d();
        lsb lsbVar = vsbVar.d;
        lsb lsbVar2 = vsbVar.c;
        if (lsbVar2 != null && lsbVar != null) {
            lsbVar2.l();
            lsbVar.l();
        }
        vsbVar.b = 0;
        int childCount = vsbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            vsbVar.b = Math.max(vsbVar.b, vsbVar.e(i7).a.b.b.b);
        }
        vsbVar.k(i, true);
        if (vsbVar.e == 0) {
            i3 = lsbVar2.i(i);
            if (vsbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                lsbVar2.v.a = i3;
                lsbVar2.w.a = -i3;
                lsbVar2.q = false;
                lsbVar2.g();
            }
            vsbVar.k(i, false);
            i4 = lsbVar.i(i2);
        } else {
            int i8 = lsbVar.i(i2);
            vsbVar.k(i, false);
            i3 = lsbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, vsbVar.getSuggestedMinimumHeight());
        vsbVar.setMeasuredDimension(i3, max);
        lsbVar2.v.a = i3;
        lsbVar2.w.a = -i3;
        lsbVar2.q = false;
        lsbVar2.g();
        lsbVar.v.a = max;
        lsbVar.w.a = -max;
        lsbVar.q = false;
        lsbVar.g();
        int[] g = lsbVar2.g();
        int[] g2 = lsbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = vsbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = vsbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            osb e = vsbVar.e(i11);
            qsb qsbVar = e.a;
            ssb ssbVar = qsbVar.b;
            ssb ssbVar2 = qsbVar.a;
            psb psbVar = ssbVar.b;
            psb psbVar2 = ssbVar2.b;
            int i12 = childCount2;
            int i13 = g[psbVar.a];
            int i14 = g2[psbVar2.a];
            int i15 = g[psbVar.b];
            int i16 = g2[psbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            lsb lsbVar3 = lsbVar;
            int i20 = e.l;
            hsb a = ssbVar.a(true);
            hsb a2 = ssbVar2.a(false);
            ym9 f = lsbVar2.f();
            msb msbVar = (msb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            ym9 f2 = lsbVar3.f();
            lsb lsbVar4 = lsbVar2;
            msb msbVar2 = (msb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - msbVar.d(true));
            int b2 = a2.b(e, i18 - msbVar2.d(true));
            int f3 = vsbVar.f(e, true, true);
            int f4 = vsbVar.f(e, false, true);
            int f5 = vsbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + vsbVar.f(e, false, false);
            int a3 = msbVar.a(vsbVar, e, a, i19 + i21, true);
            vsbVar = this;
            int a4 = msbVar2.a(vsbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !vsbVar.J ? f3 + i22 : ((i9 - c) - f5) - i22;
            int i24 = i14 + b2 + a4 + f4;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i25 = e.m;
                if (i25 != 0 && i25 != c2) {
                    psb psbVar3 = e.a.a.b;
                    if (psbVar3.b - psbVar3.a <= 1) {
                        ArrayList arrayList2 = vsbVar.L;
                        int size = arrayList2.size();
                        int i26 = i6;
                        while (true) {
                            if (i26 >= size) {
                                arrayList.add(e);
                                break;
                            }
                            PointF pointF = (PointF) arrayList2.get(i26);
                            float f7 = pointF.x;
                            float f8 = e.a.a.b.a;
                            if (f7 > f8 || pointF.y <= f8) {
                                i26++;
                            }
                        }
                    }
                }
            }
            e.p = i23;
            e.q = i24;
            i10 = i11 + 1;
            lsbVar = lsbVar3;
            childCount2 = i12;
            lsbVar2 = lsbVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            osb osbVar = (osb) arrayList.get(i27);
            int i28 = osbVar.l;
            int i29 = osbVar.d;
            int i30 = i28 - osbVar.m;
            ArrayList arrayList3 = vsbVar.R;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                osb osbVar2 = (osb) arrayList3.get(i31);
                if (osbVar.a.a.b.a != osbVar2.a.a.b.a) {
                    break;
                }
                int i32 = osbVar.m;
                int i33 = osbVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = osbVar2.l - i33;
                if (i34 > 0) {
                    i30 = Math.min(i30, i34);
                }
            }
            z = false;
            if (!z) {
                int i35 = i29 - 1;
                while (true) {
                    if (i35 < 0) {
                        break;
                    }
                    osb osbVar3 = (osb) arrayList3.get(i35);
                    if (osbVar.a.a.b.a != osbVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = osbVar.m;
                    int i37 = osbVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = osbVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                osbVar.l = osbVar.m;
                osbVar.g();
                max -= i30;
                int i39 = osbVar.a.a.b.a;
                while (true) {
                    i39++;
                    if (i39 >= copyOf.length) {
                        break;
                    } else {
                        copyOf[i39] = copyOf[i39] - i30;
                    }
                }
                int size4 = arrayList3.size();
                int i40 = size2;
                int i41 = i27;
                int i42 = 0;
                while (i42 < size4) {
                    osb osbVar4 = (osb) arrayList3.get(i42);
                    if (osbVar == osbVar4) {
                        i5 = i42;
                    } else {
                        int i43 = osbVar.a.a.b.a;
                        int i44 = osbVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (osbVar4.m != osbVar4.l) {
                                arrayList.remove(osbVar4);
                                if (osbVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = osbVar4.l - i30;
                            osbVar4.l = i45;
                            i5 = i42;
                            osbVar4.d(osbVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                osbVar4.q -= i30;
                            }
                        }
                    }
                    i42 = i5 + 1;
                }
                i27 = i41;
                size2 = i40;
            }
            i27++;
        }
        int childCount3 = vsbVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            osb e2 = vsbVar.e(i46);
            vsbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        vsbVar.E = i9;
        vsbVar.F = max;
        vsbVar.G = copyOf;
        vsbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        lsb lsbVar;
        super.requestLayout();
        lsb lsbVar2 = this.c;
        if (lsbVar2 == null || (lsbVar = this.d) == null) {
            return;
        }
        lsbVar2.l();
        lsbVar.l();
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        lsb lsbVar = this.c;
        lsbVar.u = z;
        lsbVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.H = z;
    }

    public void setFillWidth(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        requestLayout();
    }

    public void setMinimumCellHeight(int i) {
        this.x = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (this.e != i) {
            this.e = i;
            i();
            requestLayout();
        }
    }

    public void setRenderWidth(int i) {
        int i2;
        int measuredWidth = getMeasuredWidth();
        this.E = Math.max(measuredWidth, i);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            osb e = e(i3);
            if (measuredWidth <= 0 || (i2 = this.E) == measuredWidth) {
                int i4 = e.n;
                int i5 = e.o + i4;
                e.p = i4;
                e.k = Math.max(0, i5 - i4);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            } else {
                float f = measuredWidth;
                int round = Math.round((e.n * i2) / f);
                int round2 = Math.round(((e.n + e.o) * this.E) / f);
                e.p = round;
                e.k = Math.max(0, round2 - round);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            }
        }
        int[] iArr = this.G;
        if (iArr.length < 2) {
            this.F = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.G;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                osb e2 = e(i9);
                nsb nsbVar = e2.b;
                int b = nsbVar != null ? nsbVar.b() : 0;
                if (b > 0) {
                    psb psbVar = e2.a.a.b;
                    int max = Math.max(0, psbVar.a);
                    int min = Math.min(i6, psbVar.b);
                    if (max < min) {
                        int i10 = 0;
                        for (int i11 = max; i11 < min; i11++) {
                            i10 += iArr2[i11];
                        }
                        int max2 = Math.max(1, Math.round(e2.k / b)) - i10;
                        while (max < min && max2 > 0) {
                            int i12 = min - max;
                            int i13 = ((max2 + i12) - 1) / i12;
                            iArr2[max] = iArr2[max] + i13;
                            max2 -= i13;
                            max++;
                        }
                    }
                }
            }
            int[] iArr4 = new int[length];
            int i14 = 0;
            while (i14 < i6) {
                int i15 = i14 + 1;
                iArr4[i15] = iArr4[i14] + iArr2[i14];
                i14 = i15;
            }
            this.F = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                osb e3 = e(i16);
                psb psbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, psbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, psbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.k(e3.b, e3.c());
            }
        }
        invalidate();
    }

    public void setRowCount(int i) {
        this.d.n(i);
        i();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        lsb lsbVar = this.d;
        lsbVar.u = z;
        lsbVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.J = z;
    }

    public void setStriped(boolean z) {
        this.I = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
