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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wob extends View {
    public static final iob U = new iob(0);
    public static final iob V = new iob(1);
    public static final iob W = new iob(3);
    public static final iob a0 = new iob(4);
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
    public final vob Q;
    public final ArrayList R;
    public boolean S;
    public final uob T;
    public final zrb a;
    public int b;
    public final mob c;
    public final mob d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public wob(Context context, vob vobVar, zrb zrbVar) {
        super(context);
        this.c = new mob(this, true);
        this.d = new mob(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = ol.M(8.0f);
        this.s = ol.M(9.0f);
        this.w = ol.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = zrbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = vobVar;
        uob uobVar = new uob(this, this);
        this.T = uobVar;
        knc.l(this, uobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(rob robVar, int i, int i2, int i3, int i4) {
        qob qobVar = new qob(i, i2 + i);
        tob tobVar = robVar.a;
        robVar.a = new tob(tobVar.a, qobVar, tobVar.c, tobVar.d);
        qob qobVar2 = new qob(i3, i4 + i3);
        tob tobVar2 = robVar.b;
        robVar.b = new tob(tobVar2.a, qobVar2, tobVar2.c, tobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        pob pobVar = new pob(this, arrayList.size());
        rob robVar = new rob();
        qob qobVar = new qob(i2, i4 + i2);
        iob iobVar = a0;
        robVar.a = new tob(false, qobVar, iobVar, 0.0f);
        robVar.b = new tob(false, new qob(i, i3 + i), iobVar, 0.0f);
        pobVar.a = robVar;
        pobVar.j = i2;
        arrayList.add(pobVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        pob pobVar = new pob(this, arrayList.size());
        pobVar.c = pagetablecell;
        rob robVar = new rob();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        qob qobVar = new qob(i2, i4 + i2);
        iob iobVar = a0;
        robVar.a = new tob(false, qobVar, iobVar, 0.0f);
        robVar.b = new tob(false, new qob(i, i3 + i), iobVar, 1.0f);
        pobVar.a = robVar;
        pobVar.j = i2;
        arrayList.add(pobVar);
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
            rob robVar = e(i7).a;
            tob tobVar = z ? robVar.a : robVar.b;
            qob qobVar = tobVar.b;
            boolean z2 = tobVar.a;
            int a = qobVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = qobVar.a;
            }
            tob tobVar2 = z ? robVar.b : robVar.a;
            qob qobVar2 = tobVar2.b;
            int a2 = qobVar2.a();
            int i8 = qobVar2.a;
            if (a2 > 0) {
                th = null;
                if (qobVar2.a() <= 1024) {
                    boolean z3 = tobVar2.a;
                    int a3 = qobVar2.a();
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
                        l(robVar, i5, a, i6, a3);
                    } else {
                        l(robVar, i6, a3, i5, a);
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
        uob uobVar = this.T;
        if (uobVar == null || !uobVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final pob e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (pob) arrayList.get(i);
        }
        return null;
    }

    public final int f(pob pobVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(pobVar, z, z2);
        }
        mob mobVar = z ? this.c : this.d;
        if (z2) {
            if (mobVar.j == null) {
                mobVar.j = new int[mobVar.e() + 1];
            }
            if (!mobVar.k) {
                mobVar.b(true);
                mobVar.k = true;
            }
            iArr = mobVar.j;
        } else {
            if (mobVar.l == null) {
                mobVar.l = new int[mobVar.e() + 1];
            }
            if (!mobVar.m) {
                mobVar.b(false);
                mobVar.m = true;
            }
            iArr = mobVar.l;
        }
        rob robVar = pobVar.a;
        qob qobVar = (z ? robVar.b : robVar.a).b;
        return iArr[z2 ? qobVar.a : qobVar.b];
    }

    public final int g(pob pobVar, boolean z, boolean z2) {
        tob tobVar;
        mob mobVar;
        rob robVar = pobVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) robVar).leftMargin : ((ViewGroup.MarginLayoutParams) robVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) robVar).topMargin : ((ViewGroup.MarginLayoutParams) robVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            tobVar = robVar.b;
            mobVar = this.c;
        } else {
            tobVar = robVar.a;
            mobVar = this.d;
        }
        qob qobVar = tobVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        mobVar.e();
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
        mob mobVar = this.c;
        mobVar.k();
        mob mobVar2 = this.d;
        mobVar2.k();
        if (mobVar == null || mobVar2 == null) {
            return;
        }
        mobVar.l();
        mobVar2.l();
    }

    public final void j(pob pobVar, int i, int i2, boolean z) {
        pobVar.d(f(pobVar, true, false) + f(pobVar, true, true) + i, f(pobVar, false, false) + f(pobVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        gob b;
        vob vobVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                pob e = e(i5);
                rob robVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(vobVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) robVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) robVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) robVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) robVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) robVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) robVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    tob tobVar = z2 ? robVar.b : robVar.a;
                    tob tobVar2 = tob.e;
                    if (tobVar.a(z2) == a0) {
                        qob qobVar = tobVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[qobVar.b] - g[qobVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            oob oobVar = e.b;
                            int b3 = oobVar != null ? oobVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) robVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) robVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) robVar).width, f, false);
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
        gob[] gobVarArr = new gob[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            pob e2 = e(i7);
            rob robVar2 = e2.a;
            qob qobVar2 = robVar2.b.b;
            e2.e(vobVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) robVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) robVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) robVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = qobVar2.a;
                    int a = qobVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) robVar2).height * b4;
                    b = new gob();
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
                    b = n6f.b(charSequence, textPaint, qobVar2.a, qobVar2.a(), i6, max2, e2.e);
                }
                gobVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = n6f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            pob e3 = e(i10);
            gob gobVar = gobVarArr[i10];
            if (gobVar != null) {
                rob robVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = gobVar.e;
                    ((ViewGroup.MarginLayoutParams) robVar3).width = i3;
                } else {
                    qob qobVar3 = robVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, qobVar3.a); max4 < Math.min(this.b, qobVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(vobVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) robVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) robVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) robVar3).height, true);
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
        wob wobVar = this;
        wobVar.d();
        mob mobVar = wobVar.d;
        mob mobVar2 = wobVar.c;
        if (mobVar2 != null && mobVar != null) {
            mobVar2.l();
            mobVar.l();
        }
        wobVar.b = 0;
        int childCount = wobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            wobVar.b = Math.max(wobVar.b, wobVar.e(i7).a.b.b.b);
        }
        wobVar.k(i, true);
        if (wobVar.e == 0) {
            i3 = mobVar2.i(i);
            if (wobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                mobVar2.v.a = i3;
                mobVar2.w.a = -i3;
                mobVar2.q = false;
                mobVar2.g();
            }
            wobVar.k(i, false);
            i4 = mobVar.i(i2);
        } else {
            int i8 = mobVar.i(i2);
            wobVar.k(i, false);
            i3 = mobVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, wobVar.getSuggestedMinimumHeight());
        wobVar.setMeasuredDimension(i3, max);
        mobVar2.v.a = i3;
        mobVar2.w.a = -i3;
        mobVar2.q = false;
        mobVar2.g();
        mobVar.v.a = max;
        mobVar.w.a = -max;
        mobVar.q = false;
        mobVar.g();
        int[] g = mobVar2.g();
        int[] g2 = mobVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = wobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = wobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            pob e = wobVar.e(i11);
            rob robVar = e.a;
            tob tobVar = robVar.b;
            tob tobVar2 = robVar.a;
            qob qobVar = tobVar.b;
            qob qobVar2 = tobVar2.b;
            int i12 = childCount2;
            int i13 = g[qobVar.a];
            int i14 = g2[qobVar2.a];
            int i15 = g[qobVar.b];
            int i16 = g2[qobVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            mob mobVar3 = mobVar;
            int i20 = e.l;
            iob a = tobVar.a(true);
            iob a2 = tobVar2.a(false);
            ys9 f = mobVar2.f();
            nob nobVar = (nob) ((Object[]) f.d)[((int[]) f.b)[i11]];
            ys9 f2 = mobVar3.f();
            mob mobVar4 = mobVar2;
            nob nobVar2 = (nob) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - nobVar.d(true));
            int b2 = a2.b(e, i18 - nobVar2.d(true));
            int f3 = wobVar.f(e, true, true);
            int f4 = wobVar.f(e, false, true);
            int f5 = wobVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + wobVar.f(e, false, false);
            int a3 = nobVar.a(wobVar, e, a, i19 + i21, true);
            wobVar = this;
            int a4 = nobVar2.a(wobVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !wobVar.J ? f3 + i22 : jg4.f(i9, c, f5, i22);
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
                    qob qobVar3 = e.a.a.b;
                    if (qobVar3.b - qobVar3.a <= 1) {
                        ArrayList arrayList2 = wobVar.L;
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
            mobVar = mobVar3;
            childCount2 = i12;
            mobVar2 = mobVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            pob pobVar = (pob) arrayList.get(i26);
            int i27 = pobVar.l;
            int i28 = pobVar.d;
            int i29 = i27 - pobVar.m;
            ArrayList arrayList3 = wobVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                pob pobVar2 = (pob) arrayList3.get(i30);
                if (pobVar.a.a.b.a != pobVar2.a.a.b.a) {
                    break;
                }
                int i31 = pobVar.m;
                int i32 = pobVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = pobVar2.l - i32;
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
                    pob pobVar3 = (pob) arrayList3.get(i34);
                    if (pobVar.a.a.b.a != pobVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = pobVar.m;
                    int i36 = pobVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = pobVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                pobVar.l = pobVar.m;
                pobVar.g();
                max -= i29;
                int i38 = pobVar.a.a.b.a;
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
                    pob pobVar4 = (pob) arrayList3.get(i41);
                    if (pobVar == pobVar4) {
                        i5 = i41;
                    } else {
                        int i42 = pobVar.a.a.b.a;
                        int i43 = pobVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (pobVar4.m != pobVar4.l) {
                                arrayList.remove(pobVar4);
                                if (pobVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = pobVar4.l - i29;
                            pobVar4.l = i44;
                            i5 = i41;
                            pobVar4.d(pobVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                pobVar4.q -= i29;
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
        int childCount3 = wobVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            pob e2 = wobVar.e(i45);
            wobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        wobVar.E = i9;
        wobVar.F = max;
        wobVar.G = copyOf;
        wobVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        mob mobVar;
        super.requestLayout();
        mob mobVar2 = this.c;
        if (mobVar2 == null || (mobVar = this.d) == null) {
            return;
        }
        mobVar2.l();
        mobVar.l();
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
        mob mobVar = this.c;
        mobVar.u = z;
        mobVar.k();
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
            pob e = e(i3);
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
                pob e2 = e(i9);
                oob oobVar = e2.b;
                int b = oobVar != null ? oobVar.b() : 0;
                if (b > 0) {
                    qob qobVar = e2.a.a.b;
                    int max = Math.max(0, qobVar.a);
                    int min = Math.min(i6, qobVar.b);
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
                pob e3 = e(i16);
                qob qobVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, qobVar2.a));
                int max4 = Math.max(max3, Math.min(i6, qobVar2.b));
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
        mob mobVar = this.d;
        mobVar.u = z;
        mobVar.k();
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
