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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wmb extends View {
    public static final imb U = new imb(0);
    public static final imb V = new imb(1);
    public static final imb W = new imb(3);
    public static final imb a0 = new imb(4);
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
    public final vmb Q;
    public final ArrayList R;
    public boolean S;
    public final umb T;
    public final ypb a;
    public int b;
    public final mmb c;
    public final mmb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public wmb(Context context, vmb vmbVar, ypb ypbVar) {
        super(context);
        this.c = new mmb(this, true);
        this.d = new mmb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = hl.M(8.0f);
        this.s = hl.M(9.0f);
        this.w = hl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = ypbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = vmbVar;
        umb umbVar = new umb(this, this);
        this.T = umbVar;
        hlc.l(this, umbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(rmb rmbVar, int i, int i2, int i3, int i4) {
        qmb qmbVar = new qmb(i, i2 + i);
        tmb tmbVar = rmbVar.a;
        rmbVar.a = new tmb(tmbVar.a, qmbVar, tmbVar.c, tmbVar.d);
        qmb qmbVar2 = new qmb(i3, i4 + i3);
        tmb tmbVar2 = rmbVar.b;
        rmbVar.b = new tmb(tmbVar2.a, qmbVar2, tmbVar2.c, tmbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        pmb pmbVar = new pmb(this, arrayList.size());
        rmb rmbVar = new rmb();
        qmb qmbVar = new qmb(i2, i4 + i2);
        imb imbVar = a0;
        rmbVar.a = new tmb(false, qmbVar, imbVar, 0.0f);
        rmbVar.b = new tmb(false, new qmb(i, i3 + i), imbVar, 0.0f);
        pmbVar.a = rmbVar;
        pmbVar.j = i2;
        arrayList.add(pmbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        pmb pmbVar = new pmb(this, arrayList.size());
        pmbVar.c = pagetablecell;
        rmb rmbVar = new rmb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        qmb qmbVar = new qmb(i2, i4 + i2);
        imb imbVar = a0;
        rmbVar.a = new tmb(false, qmbVar, imbVar, 0.0f);
        rmbVar.b = new tmb(false, new qmb(i, i3 + i), imbVar, 1.0f);
        pmbVar.a = rmbVar;
        pmbVar.j = i2;
        arrayList.add(pmbVar);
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
            rmb rmbVar = e(i7).a;
            tmb tmbVar = z ? rmbVar.a : rmbVar.b;
            qmb qmbVar = tmbVar.b;
            boolean z2 = tmbVar.a;
            int a = qmbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = qmbVar.a;
            }
            tmb tmbVar2 = z ? rmbVar.b : rmbVar.a;
            qmb qmbVar2 = tmbVar2.b;
            int a2 = qmbVar2.a();
            int i8 = qmbVar2.a;
            if (a2 > 0) {
                th = null;
                if (qmbVar2.a() <= 1024) {
                    boolean z3 = tmbVar2.a;
                    int a3 = qmbVar2.a();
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
                        l(rmbVar, i5, a, i6, a3);
                    } else {
                        l(rmbVar, i6, a3, i5, a);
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
        umb umbVar = this.T;
        if (umbVar == null || !umbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final pmb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (pmb) arrayList.get(i);
        }
        return null;
    }

    public final int f(pmb pmbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(pmbVar, z, z2);
        }
        mmb mmbVar = z ? this.c : this.d;
        if (z2) {
            if (mmbVar.j == null) {
                mmbVar.j = new int[mmbVar.e() + 1];
            }
            if (!mmbVar.k) {
                mmbVar.b(true);
                mmbVar.k = true;
            }
            iArr = mmbVar.j;
        } else {
            if (mmbVar.l == null) {
                mmbVar.l = new int[mmbVar.e() + 1];
            }
            if (!mmbVar.m) {
                mmbVar.b(false);
                mmbVar.m = true;
            }
            iArr = mmbVar.l;
        }
        rmb rmbVar = pmbVar.a;
        qmb qmbVar = (z ? rmbVar.b : rmbVar.a).b;
        return iArr[z2 ? qmbVar.a : qmbVar.b];
    }

    public final int g(pmb pmbVar, boolean z, boolean z2) {
        tmb tmbVar;
        mmb mmbVar;
        rmb rmbVar = pmbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) rmbVar).leftMargin : ((ViewGroup.MarginLayoutParams) rmbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) rmbVar).topMargin : ((ViewGroup.MarginLayoutParams) rmbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            tmbVar = rmbVar.b;
            mmbVar = this.c;
        } else {
            tmbVar = rmbVar.a;
            mmbVar = this.d;
        }
        qmb qmbVar = tmbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        mmbVar.e();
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
        mmb mmbVar = this.c;
        mmbVar.k();
        mmb mmbVar2 = this.d;
        mmbVar2.k();
        if (mmbVar == null || mmbVar2 == null) {
            return;
        }
        mmbVar.l();
        mmbVar2.l();
    }

    public final void j(pmb pmbVar, int i, int i2, boolean z) {
        pmbVar.d(f(pmbVar, true, false) + f(pmbVar, true, true) + i, f(pmbVar, false, false) + f(pmbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        gmb b;
        vmb vmbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                pmb e = e(i5);
                rmb rmbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(vmbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) rmbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) rmbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) rmbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) rmbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) rmbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) rmbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    tmb tmbVar = z2 ? rmbVar.b : rmbVar.a;
                    tmb tmbVar2 = tmb.e;
                    if (tmbVar.a(z2) == a0) {
                        qmb qmbVar = tmbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[qmbVar.b] - g[qmbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            omb ombVar = e.b;
                            int b3 = ombVar != null ? ombVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) rmbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) rmbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) rmbVar).width, f, false);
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
        gmb[] gmbVarArr = new gmb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            pmb e2 = e(i7);
            rmb rmbVar2 = e2.a;
            qmb qmbVar2 = rmbVar2.b.b;
            e2.e(vmbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) rmbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) rmbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) rmbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = qmbVar2.a;
                    int a = qmbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) rmbVar2).height * b4;
                    b = new gmb();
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
                    b = k4f.b(charSequence, textPaint, qmbVar2.a, qmbVar2.a(), i6, max2, e2.e);
                }
                gmbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = k4f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            pmb e3 = e(i10);
            gmb gmbVar = gmbVarArr[i10];
            if (gmbVar != null) {
                rmb rmbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = gmbVar.e;
                    ((ViewGroup.MarginLayoutParams) rmbVar3).width = i3;
                } else {
                    qmb qmbVar3 = rmbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, qmbVar3.a); max4 < Math.min(this.b, qmbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(vmbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) rmbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) rmbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) rmbVar3).height, true);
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
        wmb wmbVar = this;
        wmbVar.d();
        mmb mmbVar = wmbVar.d;
        mmb mmbVar2 = wmbVar.c;
        if (mmbVar2 != null && mmbVar != null) {
            mmbVar2.l();
            mmbVar.l();
        }
        wmbVar.b = 0;
        int childCount = wmbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            wmbVar.b = Math.max(wmbVar.b, wmbVar.e(i7).a.b.b.b);
        }
        wmbVar.k(i, true);
        if (wmbVar.e == 0) {
            i3 = mmbVar2.i(i);
            if (wmbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                mmbVar2.v.a = i3;
                mmbVar2.w.a = -i3;
                mmbVar2.q = false;
                mmbVar2.g();
            }
            wmbVar.k(i, false);
            i4 = mmbVar.i(i2);
        } else {
            int i8 = mmbVar.i(i2);
            wmbVar.k(i, false);
            i3 = mmbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, wmbVar.getSuggestedMinimumHeight());
        wmbVar.setMeasuredDimension(i3, max);
        mmbVar2.v.a = i3;
        mmbVar2.w.a = -i3;
        mmbVar2.q = false;
        mmbVar2.g();
        mmbVar.v.a = max;
        mmbVar.w.a = -max;
        mmbVar.q = false;
        mmbVar.g();
        int[] g = mmbVar2.g();
        int[] g2 = mmbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = wmbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = wmbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            pmb e = wmbVar.e(i11);
            rmb rmbVar = e.a;
            tmb tmbVar = rmbVar.b;
            tmb tmbVar2 = rmbVar.a;
            qmb qmbVar = tmbVar.b;
            qmb qmbVar2 = tmbVar2.b;
            int i12 = childCount2;
            int i13 = g[qmbVar.a];
            int i14 = g2[qmbVar2.a];
            int i15 = g[qmbVar.b];
            int i16 = g2[qmbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            mmb mmbVar3 = mmbVar;
            int i20 = e.l;
            imb a = tmbVar.a(true);
            imb a2 = tmbVar2.a(false);
            er9 f = mmbVar2.f();
            nmb nmbVar = (nmb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            er9 f2 = mmbVar3.f();
            mmb mmbVar4 = mmbVar2;
            nmb nmbVar2 = (nmb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - nmbVar.d(true));
            int b2 = a2.b(e, i18 - nmbVar2.d(true));
            int f3 = wmbVar.f(e, true, true);
            int f4 = wmbVar.f(e, false, true);
            int f5 = wmbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + wmbVar.f(e, false, false);
            int a3 = nmbVar.a(wmbVar, e, a, i19 + i21, true);
            wmbVar = this;
            int a4 = nmbVar2.a(wmbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !wmbVar.J ? f3 + i22 : se4.f(i9, c, f5, i22);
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
                    qmb qmbVar3 = e.a.a.b;
                    if (qmbVar3.b - qmbVar3.a <= 1) {
                        ArrayList arrayList2 = wmbVar.L;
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
            mmbVar = mmbVar3;
            childCount2 = i12;
            mmbVar2 = mmbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            pmb pmbVar = (pmb) arrayList.get(i26);
            int i27 = pmbVar.l;
            int i28 = pmbVar.d;
            int i29 = i27 - pmbVar.m;
            ArrayList arrayList3 = wmbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                pmb pmbVar2 = (pmb) arrayList3.get(i30);
                if (pmbVar.a.a.b.a != pmbVar2.a.a.b.a) {
                    break;
                }
                int i31 = pmbVar.m;
                int i32 = pmbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = pmbVar2.l - i32;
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
                    pmb pmbVar3 = (pmb) arrayList3.get(i34);
                    if (pmbVar.a.a.b.a != pmbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = pmbVar.m;
                    int i36 = pmbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = pmbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                pmbVar.l = pmbVar.m;
                pmbVar.g();
                max -= i29;
                int i38 = pmbVar.a.a.b.a;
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
                    pmb pmbVar4 = (pmb) arrayList3.get(i41);
                    if (pmbVar == pmbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = pmbVar.a.a.b.a;
                        int i43 = pmbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (pmbVar4.m != pmbVar4.l) {
                                arrayList.remove(pmbVar4);
                                if (pmbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = pmbVar4.l - i29;
                            pmbVar4.l = i44;
                            i5 = i41;
                            pmbVar4.d(pmbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                pmbVar4.q -= i29;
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
        int childCount3 = wmbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            pmb e2 = wmbVar.e(i45);
            wmbVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        wmbVar.E = i9;
        wmbVar.F = max;
        wmbVar.G = copyOf;
        wmbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        mmb mmbVar;
        super.requestLayout();
        mmb mmbVar2 = this.c;
        if (mmbVar2 == null || (mmbVar = this.d) == null) {
            return;
        }
        mmbVar2.l();
        mmbVar.l();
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
        mmb mmbVar = this.c;
        mmbVar.u = z;
        mmbVar.k();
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
            pmb e = e(i3);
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
                pmb e2 = e(i9);
                omb ombVar = e2.b;
                int b = ombVar != null ? ombVar.b() : 0;
                if (b > 0) {
                    qmb qmbVar = e2.a.a.b;
                    int max = Math.max(0, qmbVar.a);
                    int min = Math.min(i6, qmbVar.b);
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
                pmb e3 = e(i16);
                qmb qmbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, qmbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, qmbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.j(e3.b, e3.c());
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
        mmb mmbVar = this.d;
        mmbVar.u = z;
        mmbVar.k();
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
