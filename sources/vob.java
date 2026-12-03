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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vob extends View {
    public static final hob U = new hob(0);
    public static final hob V = new hob(1);
    public static final hob W = new hob(3);
    public static final hob a0 = new hob(4);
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
    public final uob Q;
    public final ArrayList R;
    public boolean S;
    public final tob T;
    public final yrb a;
    public int b;
    public final lob c;
    public final lob d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public vob(Context context, uob uobVar, yrb yrbVar) {
        super(context);
        this.c = new lob(this, true);
        this.d = new lob(this, false);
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
        this.a = yrbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = uobVar;
        tob tobVar = new tob(this, this);
        this.T = tobVar;
        jnc.l(this, tobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(qob qobVar, int i, int i2, int i3, int i4) {
        pob pobVar = new pob(i, i2 + i);
        sob sobVar = qobVar.a;
        qobVar.a = new sob(sobVar.a, pobVar, sobVar.c, sobVar.d);
        pob pobVar2 = new pob(i3, i4 + i3);
        sob sobVar2 = qobVar.b;
        qobVar.b = new sob(sobVar2.a, pobVar2, sobVar2.c, sobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        oob oobVar = new oob(this, arrayList.size());
        qob qobVar = new qob();
        pob pobVar = new pob(i2, i4 + i2);
        hob hobVar = a0;
        qobVar.a = new sob(false, pobVar, hobVar, 0.0f);
        qobVar.b = new sob(false, new pob(i, i3 + i), hobVar, 0.0f);
        oobVar.a = qobVar;
        oobVar.j = i2;
        arrayList.add(oobVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        oob oobVar = new oob(this, arrayList.size());
        oobVar.c = pagetablecell;
        qob qobVar = new qob();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        pob pobVar = new pob(i2, i4 + i2);
        hob hobVar = a0;
        qobVar.a = new sob(false, pobVar, hobVar, 0.0f);
        qobVar.b = new sob(false, new pob(i, i3 + i), hobVar, 1.0f);
        oobVar.a = qobVar;
        oobVar.j = i2;
        arrayList.add(oobVar);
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
            qob qobVar = e(i7).a;
            sob sobVar = z ? qobVar.a : qobVar.b;
            pob pobVar = sobVar.b;
            boolean z2 = sobVar.a;
            int a = pobVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = pobVar.a;
            }
            sob sobVar2 = z ? qobVar.b : qobVar.a;
            pob pobVar2 = sobVar2.b;
            int a2 = pobVar2.a();
            int i8 = pobVar2.a;
            if (a2 > 0) {
                th = null;
                if (pobVar2.a() <= 1024) {
                    boolean z3 = sobVar2.a;
                    int a3 = pobVar2.a();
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
                        l(qobVar, i5, a, i6, a3);
                    } else {
                        l(qobVar, i6, a3, i5, a);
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
        tob tobVar = this.T;
        if (tobVar == null || !tobVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final oob e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (oob) arrayList.get(i);
        }
        return null;
    }

    public final int f(oob oobVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(oobVar, z, z2);
        }
        lob lobVar = z ? this.c : this.d;
        if (z2) {
            if (lobVar.j == null) {
                lobVar.j = new int[lobVar.e() + 1];
            }
            if (!lobVar.k) {
                lobVar.b(true);
                lobVar.k = true;
            }
            iArr = lobVar.j;
        } else {
            if (lobVar.l == null) {
                lobVar.l = new int[lobVar.e() + 1];
            }
            if (!lobVar.m) {
                lobVar.b(false);
                lobVar.m = true;
            }
            iArr = lobVar.l;
        }
        qob qobVar = oobVar.a;
        pob pobVar = (z ? qobVar.b : qobVar.a).b;
        return iArr[z2 ? pobVar.a : pobVar.b];
    }

    public final int g(oob oobVar, boolean z, boolean z2) {
        sob sobVar;
        lob lobVar;
        qob qobVar = oobVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) qobVar).leftMargin : ((ViewGroup.MarginLayoutParams) qobVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) qobVar).topMargin : ((ViewGroup.MarginLayoutParams) qobVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            sobVar = qobVar.b;
            lobVar = this.c;
        } else {
            sobVar = qobVar.a;
            lobVar = this.d;
        }
        pob pobVar = sobVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        lobVar.e();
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
        lob lobVar = this.c;
        lobVar.k();
        lob lobVar2 = this.d;
        lobVar2.k();
        if (lobVar == null || lobVar2 == null) {
            return;
        }
        lobVar.l();
        lobVar2.l();
    }

    public final void j(oob oobVar, int i, int i2, boolean z) {
        oobVar.d(f(oobVar, true, false) + f(oobVar, true, true) + i, f(oobVar, false, false) + f(oobVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        fob b;
        uob uobVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                oob e = e(i5);
                qob qobVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(uobVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) qobVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) qobVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) qobVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) qobVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) qobVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) qobVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    sob sobVar = z2 ? qobVar.b : qobVar.a;
                    sob sobVar2 = sob.e;
                    if (sobVar.a(z2) == a0) {
                        pob pobVar = sobVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[pobVar.b] - g[pobVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            nob nobVar = e.b;
                            int b3 = nobVar != null ? nobVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) qobVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) qobVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) qobVar).width, f, false);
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
        fob[] fobVarArr = new fob[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            oob e2 = e(i7);
            qob qobVar2 = e2.a;
            pob pobVar2 = qobVar2.b.b;
            e2.e(uobVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) qobVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) qobVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) qobVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = pobVar2.a;
                    int a = pobVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) qobVar2).height * b4;
                    b = new fob();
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
                    b = m6f.b(charSequence, textPaint, pobVar2.a, pobVar2.a(), i6, max2, e2.e);
                }
                fobVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = m6f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            oob e3 = e(i10);
            fob fobVar = fobVarArr[i10];
            if (fobVar != null) {
                qob qobVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = fobVar.e;
                    ((ViewGroup.MarginLayoutParams) qobVar3).width = i3;
                } else {
                    pob pobVar3 = qobVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, pobVar3.a); max4 < Math.min(this.b, pobVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(uobVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) qobVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) qobVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) qobVar3).height, true);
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
        vob vobVar = this;
        vobVar.d();
        lob lobVar = vobVar.d;
        lob lobVar2 = vobVar.c;
        if (lobVar2 != null && lobVar != null) {
            lobVar2.l();
            lobVar.l();
        }
        vobVar.b = 0;
        int childCount = vobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            vobVar.b = Math.max(vobVar.b, vobVar.e(i7).a.b.b.b);
        }
        vobVar.k(i, true);
        if (vobVar.e == 0) {
            i3 = lobVar2.i(i);
            if (vobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                lobVar2.v.a = i3;
                lobVar2.w.a = -i3;
                lobVar2.q = false;
                lobVar2.g();
            }
            vobVar.k(i, false);
            i4 = lobVar.i(i2);
        } else {
            int i8 = lobVar.i(i2);
            vobVar.k(i, false);
            i3 = lobVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, vobVar.getSuggestedMinimumHeight());
        vobVar.setMeasuredDimension(i3, max);
        lobVar2.v.a = i3;
        lobVar2.w.a = -i3;
        lobVar2.q = false;
        lobVar2.g();
        lobVar.v.a = max;
        lobVar.w.a = -max;
        lobVar.q = false;
        lobVar.g();
        int[] g = lobVar2.g();
        int[] g2 = lobVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = vobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = vobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            oob e = vobVar.e(i11);
            qob qobVar = e.a;
            sob sobVar = qobVar.b;
            sob sobVar2 = qobVar.a;
            pob pobVar = sobVar.b;
            pob pobVar2 = sobVar2.b;
            int i12 = childCount2;
            int i13 = g[pobVar.a];
            int i14 = g2[pobVar2.a];
            int i15 = g[pobVar.b];
            int i16 = g2[pobVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            lob lobVar3 = lobVar;
            int i20 = e.l;
            hob a = sobVar.a(true);
            hob a2 = sobVar2.a(false);
            xs9 f = lobVar2.f();
            mob mobVar = (mob) ((Object[]) f.d)[((int[]) f.b)[i11]];
            xs9 f2 = lobVar3.f();
            lob lobVar4 = lobVar2;
            mob mobVar2 = (mob) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - mobVar.d(true));
            int b2 = a2.b(e, i18 - mobVar2.d(true));
            int f3 = vobVar.f(e, true, true);
            int f4 = vobVar.f(e, false, true);
            int f5 = vobVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + vobVar.f(e, false, false);
            int a3 = mobVar.a(vobVar, e, a, i19 + i21, true);
            vobVar = this;
            int a4 = mobVar2.a(vobVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !vobVar.J ? f3 + i22 : ig4.f(i9, c, f5, i22);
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
                    pob pobVar3 = e.a.a.b;
                    if (pobVar3.b - pobVar3.a <= 1) {
                        ArrayList arrayList2 = vobVar.L;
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
            lobVar = lobVar3;
            childCount2 = i12;
            lobVar2 = lobVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            oob oobVar = (oob) arrayList.get(i26);
            int i27 = oobVar.l;
            int i28 = oobVar.d;
            int i29 = i27 - oobVar.m;
            ArrayList arrayList3 = vobVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                oob oobVar2 = (oob) arrayList3.get(i30);
                if (oobVar.a.a.b.a != oobVar2.a.a.b.a) {
                    break;
                }
                int i31 = oobVar.m;
                int i32 = oobVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = oobVar2.l - i32;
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
                    oob oobVar3 = (oob) arrayList3.get(i34);
                    if (oobVar.a.a.b.a != oobVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = oobVar.m;
                    int i36 = oobVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = oobVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                oobVar.l = oobVar.m;
                oobVar.g();
                max -= i29;
                int i38 = oobVar.a.a.b.a;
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
                    oob oobVar4 = (oob) arrayList3.get(i41);
                    if (oobVar == oobVar4) {
                        i5 = i41;
                    } else {
                        int i42 = oobVar.a.a.b.a;
                        int i43 = oobVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (oobVar4.m != oobVar4.l) {
                                arrayList.remove(oobVar4);
                                if (oobVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = oobVar4.l - i29;
                            oobVar4.l = i44;
                            i5 = i41;
                            oobVar4.d(oobVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                oobVar4.q -= i29;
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
        int childCount3 = vobVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            oob e2 = vobVar.e(i45);
            vobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        vobVar.E = i9;
        vobVar.F = max;
        vobVar.G = copyOf;
        vobVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        lob lobVar;
        super.requestLayout();
        lob lobVar2 = this.c;
        if (lobVar2 == null || (lobVar = this.d) == null) {
            return;
        }
        lobVar2.l();
        lobVar.l();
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
        lob lobVar = this.c;
        lobVar.u = z;
        lobVar.k();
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
            oob e = e(i3);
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
                oob e2 = e(i9);
                nob nobVar = e2.b;
                int b = nobVar != null ? nobVar.b() : 0;
                if (b > 0) {
                    pob pobVar = e2.a.a.b;
                    int max = Math.max(0, pobVar.a);
                    int min = Math.min(i6, pobVar.b);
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
                oob e3 = e(i16);
                pob pobVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, pobVar2.a));
                int max4 = Math.max(max3, Math.min(i6, pobVar2.b));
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
        lob lobVar = this.d;
        lobVar.u = z;
        lobVar.k();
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
