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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zlb extends View {
    public static final llb U = new llb(0);
    public static final llb V = new llb(1);
    public static final llb W = new llb(3);
    public static final llb a0 = new llb(4);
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
    public final ylb Q;
    public final ArrayList R;
    public boolean S;
    public final xlb T;
    public final cpb a;
    public int b;
    public final plb c;
    public final plb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public zlb(Context context, ylb ylbVar, cpb cpbVar) {
        super(context);
        this.c = new plb(this, true);
        this.d = new plb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = hm.L(8.0f);
        this.s = hm.L(9.0f);
        this.w = hm.L(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = cpbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = ylbVar;
        xlb xlbVar = new xlb(this, this);
        this.T = xlbVar;
        lkc.l(this, xlbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(ulb ulbVar, int i, int i2, int i3, int i4) {
        tlb tlbVar = new tlb(i, i2 + i);
        wlb wlbVar = ulbVar.a;
        ulbVar.a = new wlb(wlbVar.a, tlbVar, wlbVar.c, wlbVar.d);
        tlb tlbVar2 = new tlb(i3, i4 + i3);
        wlb wlbVar2 = ulbVar.b;
        ulbVar.b = new wlb(wlbVar2.a, tlbVar2, wlbVar2.c, wlbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        slb slbVar = new slb(this, arrayList.size());
        ulb ulbVar = new ulb();
        tlb tlbVar = new tlb(i2, i4 + i2);
        llb llbVar = a0;
        ulbVar.a = new wlb(false, tlbVar, llbVar, 0.0f);
        ulbVar.b = new wlb(false, new tlb(i, i3 + i), llbVar, 0.0f);
        slbVar.a = ulbVar;
        slbVar.j = i2;
        arrayList.add(slbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        slb slbVar = new slb(this, arrayList.size());
        slbVar.c = pagetablecell;
        ulb ulbVar = new ulb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        tlb tlbVar = new tlb(i2, i4 + i2);
        llb llbVar = a0;
        ulbVar.a = new wlb(false, tlbVar, llbVar, 0.0f);
        ulbVar.b = new wlb(false, new tlb(i, i3 + i), llbVar, 1.0f);
        slbVar.a = ulbVar;
        slbVar.j = i2;
        arrayList.add(slbVar);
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
            ulb ulbVar = e(i7).a;
            wlb wlbVar = z ? ulbVar.a : ulbVar.b;
            tlb tlbVar = wlbVar.b;
            boolean z2 = wlbVar.a;
            int a = tlbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = tlbVar.a;
            }
            wlb wlbVar2 = z ? ulbVar.b : ulbVar.a;
            tlb tlbVar2 = wlbVar2.b;
            int a2 = tlbVar2.a();
            int i8 = tlbVar2.a;
            if (a2 > 0) {
                th = null;
                if (tlbVar2.a() <= 1024) {
                    boolean z3 = wlbVar2.a;
                    int a3 = tlbVar2.a();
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
                        l(ulbVar, i5, a, i6, a3);
                    } else {
                        l(ulbVar, i6, a3, i5, a);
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
        xlb xlbVar = this.T;
        if (xlbVar == null || !xlbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final slb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (slb) arrayList.get(i);
        }
        return null;
    }

    public final int f(slb slbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(slbVar, z, z2);
        }
        plb plbVar = z ? this.c : this.d;
        if (z2) {
            if (plbVar.j == null) {
                plbVar.j = new int[plbVar.e() + 1];
            }
            if (!plbVar.k) {
                plbVar.b(true);
                plbVar.k = true;
            }
            iArr = plbVar.j;
        } else {
            if (plbVar.l == null) {
                plbVar.l = new int[plbVar.e() + 1];
            }
            if (!plbVar.m) {
                plbVar.b(false);
                plbVar.m = true;
            }
            iArr = plbVar.l;
        }
        ulb ulbVar = slbVar.a;
        tlb tlbVar = (z ? ulbVar.b : ulbVar.a).b;
        return iArr[z2 ? tlbVar.a : tlbVar.b];
    }

    public final int g(slb slbVar, boolean z, boolean z2) {
        wlb wlbVar;
        plb plbVar;
        ulb ulbVar = slbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) ulbVar).leftMargin : ((ViewGroup.MarginLayoutParams) ulbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) ulbVar).topMargin : ((ViewGroup.MarginLayoutParams) ulbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            wlbVar = ulbVar.b;
            plbVar = this.c;
        } else {
            wlbVar = ulbVar.a;
            plbVar = this.d;
        }
        tlb tlbVar = wlbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        plbVar.e();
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
        plb plbVar = this.c;
        plbVar.k();
        plb plbVar2 = this.d;
        plbVar2.k();
        if (plbVar == null || plbVar2 == null) {
            return;
        }
        plbVar.l();
        plbVar2.l();
    }

    public final void j(slb slbVar, int i, int i2, boolean z) {
        slbVar.d(f(slbVar, true, false) + f(slbVar, true, true) + i, f(slbVar, false, false) + f(slbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        jlb b;
        ylb ylbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                slb e = e(i5);
                ulb ulbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(ylbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) ulbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) ulbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) ulbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ulbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) ulbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) ulbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    wlb wlbVar = z2 ? ulbVar.b : ulbVar.a;
                    wlb wlbVar2 = wlb.e;
                    if (wlbVar.a(z2) == a0) {
                        tlb tlbVar = wlbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[tlbVar.b] - g[tlbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            rlb rlbVar = e.b;
                            int b3 = rlbVar != null ? rlbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) ulbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) ulbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) ulbVar).width, f, false);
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
        jlb[] jlbVarArr = new jlb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            slb e2 = e(i7);
            ulb ulbVar2 = e2.a;
            tlb tlbVar2 = ulbVar2.b.b;
            e2.e(ylbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) ulbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) ulbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) ulbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = tlbVar2.a;
                    int a = tlbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) ulbVar2).height * b4;
                    b = new jlb();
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
                    b = c3f.b(charSequence, textPaint, tlbVar2.a, tlbVar2.a(), i6, max2, e2.e);
                }
                jlbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = c3f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            slb e3 = e(i10);
            jlb jlbVar = jlbVarArr[i10];
            if (jlbVar != null) {
                ulb ulbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = jlbVar.e;
                    ((ViewGroup.MarginLayoutParams) ulbVar3).width = i3;
                } else {
                    tlb tlbVar3 = ulbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, tlbVar3.a); max4 < Math.min(this.b, tlbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(ylbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) ulbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) ulbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) ulbVar3).height, true);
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
        zlb zlbVar = this;
        zlbVar.d();
        plb plbVar = zlbVar.d;
        plb plbVar2 = zlbVar.c;
        if (plbVar2 != null && plbVar != null) {
            plbVar2.l();
            plbVar.l();
        }
        zlbVar.b = 0;
        int childCount = zlbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            zlbVar.b = Math.max(zlbVar.b, zlbVar.e(i7).a.b.b.b);
        }
        zlbVar.k(i, true);
        if (zlbVar.e == 0) {
            i3 = plbVar2.i(i);
            if (zlbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                plbVar2.v.a = i3;
                plbVar2.w.a = -i3;
                plbVar2.q = false;
                plbVar2.g();
            }
            zlbVar.k(i, false);
            i4 = plbVar.i(i2);
        } else {
            int i8 = plbVar.i(i2);
            zlbVar.k(i, false);
            i3 = plbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, zlbVar.getSuggestedMinimumHeight());
        zlbVar.setMeasuredDimension(i3, max);
        plbVar2.v.a = i3;
        plbVar2.w.a = -i3;
        plbVar2.q = false;
        plbVar2.g();
        plbVar.v.a = max;
        plbVar.w.a = -max;
        plbVar.q = false;
        plbVar.g();
        int[] g = plbVar2.g();
        int[] g2 = plbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = zlbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = zlbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            slb e = zlbVar.e(i11);
            ulb ulbVar = e.a;
            wlb wlbVar = ulbVar.b;
            wlb wlbVar2 = ulbVar.a;
            tlb tlbVar = wlbVar.b;
            tlb tlbVar2 = wlbVar2.b;
            int i12 = childCount2;
            int i13 = g[tlbVar.a];
            int i14 = g2[tlbVar2.a];
            int i15 = g[tlbVar.b];
            int i16 = g2[tlbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            plb plbVar3 = plbVar;
            int i20 = e.l;
            llb a = wlbVar.a(true);
            llb a2 = wlbVar2.a(false);
            gq9 f = plbVar2.f();
            qlb qlbVar = (qlb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            gq9 f2 = plbVar3.f();
            plb plbVar4 = plbVar2;
            qlb qlbVar2 = (qlb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - qlbVar.d(true));
            int b2 = a2.b(e, i18 - qlbVar2.d(true));
            int f3 = zlbVar.f(e, true, true);
            int f4 = zlbVar.f(e, false, true);
            int f5 = zlbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + zlbVar.f(e, false, false);
            int a3 = qlbVar.a(zlbVar, e, a, i19 + i21, true);
            zlbVar = this;
            int a4 = qlbVar2.a(zlbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !zlbVar.J ? f3 + i22 : te4.f(i9, c, f5, i22);
            int i23 = i14 + b2 + a4 + f4;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i24 = e.m;
                if (i24 != 0 && i24 != c2) {
                    tlb tlbVar3 = e.a.a.b;
                    if (tlbVar3.b - tlbVar3.a <= 1) {
                        ArrayList arrayList2 = zlbVar.L;
                        int size = arrayList2.size();
                        int i25 = i6;
                        while (true) {
                            if (i25 >= size) {
                                arrayList.add(e);
                                break;
                            }
                            PointF pointF = (PointF) arrayList2.get(i25);
                            float f8 = pointF.x;
                            float f9 = e.a.a.b.a;
                            if (f8 > f9 || pointF.y <= f9) {
                                i25++;
                            }
                        }
                    }
                }
            }
            e.p = f7;
            e.q = i23;
            i10 = i11 + 1;
            plbVar = plbVar3;
            childCount2 = i12;
            plbVar2 = plbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            slb slbVar = (slb) arrayList.get(i26);
            int i27 = slbVar.l;
            int i28 = slbVar.d;
            int i29 = i27 - slbVar.m;
            ArrayList arrayList3 = zlbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                slb slbVar2 = (slb) arrayList3.get(i30);
                if (slbVar.a.a.b.a != slbVar2.a.a.b.a) {
                    break;
                }
                int i31 = slbVar.m;
                int i32 = slbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = slbVar2.l - i32;
                if (i33 > 0) {
                    i29 = Math.min(i29, i33);
                }
            }
            z = false;
            if (!z) {
                int i34 = i28 - 1;
                while (true) {
                    if (i34 < 0) {
                        break;
                    }
                    slb slbVar3 = (slb) arrayList3.get(i34);
                    if (slbVar.a.a.b.a != slbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = slbVar.m;
                    int i36 = slbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = slbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                slbVar.l = slbVar.m;
                slbVar.g();
                max -= i29;
                int i38 = slbVar.a.a.b.a;
                while (true) {
                    i38++;
                    if (i38 >= copyOf.length) {
                        break;
                    } else {
                        copyOf[i38] = copyOf[i38] - i29;
                    }
                }
                int size4 = arrayList3.size();
                int i39 = size2;
                int i40 = i26;
                int i41 = 0;
                while (i41 < size4) {
                    slb slbVar4 = (slb) arrayList3.get(i41);
                    if (slbVar == slbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = slbVar.a.a.b.a;
                        int i43 = slbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (slbVar4.m != slbVar4.l) {
                                arrayList.remove(slbVar4);
                                if (slbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = slbVar4.l - i29;
                            slbVar4.l = i44;
                            i5 = i41;
                            slbVar4.d(slbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                slbVar4.q -= i29;
                            }
                        }
                    }
                    i41 = i5 + 1;
                }
                i26 = i40;
                size2 = i39;
            }
            i26++;
        }
        int childCount3 = zlbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            slb e2 = zlbVar.e(i45);
            zlbVar.Q.g(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        zlbVar.E = i9;
        zlbVar.F = max;
        zlbVar.G = copyOf;
        zlbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        plb plbVar;
        super.requestLayout();
        plb plbVar2 = this.c;
        if (plbVar2 == null || (plbVar = this.d) == null) {
            return;
        }
        plbVar2.l();
        plbVar.l();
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
        plb plbVar = this.c;
        plbVar.u = z;
        plbVar.k();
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
            slb e = e(i3);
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
                slb e2 = e(i9);
                rlb rlbVar = e2.b;
                int b = rlbVar != null ? rlbVar.b() : 0;
                if (b > 0) {
                    tlb tlbVar = e2.a.a.b;
                    int max = Math.max(0, tlbVar.a);
                    int min = Math.min(i6, tlbVar.b);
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
                slb e3 = e(i16);
                tlb tlbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, tlbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, tlbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.g(e3.b, e3.c());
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
        plb plbVar = this.d;
        plbVar.u = z;
        plbVar.k();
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
