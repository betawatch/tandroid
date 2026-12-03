// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class w15 {
    public final /* synthetic */ f25 a;

    public w15(f25 f25Var) {
        this.a = f25Var;
    }

    public final void a() {
        int i;
        f25 f25Var = this.a;
        ArrayList arrayList = f25Var.c;
        ArrayList arrayList2 = f25Var.G;
        long j = f25Var.v;
        long j2 = f25.I;
        if (j != j2) {
            f25Var.v = j2;
            f25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = wtb.Em + uub.b;
        if (f25Var.u != j3) {
            f25Var.u = j3;
            i |= 16;
        }
        Iterator it = f25Var.n.iterator();
        while (it.hasNext()) {
            if (((mc9) it.next()).d0()) {
                f25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (a0e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                d25 d25Var = (d25) arrayList2.get(i2);
                d25Var.a.a(d25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            e25 e25Var = (e25) arrayList.get(i3);
            if (a0e.a(i, 32)) {
                u15 u15Var = e25Var.b;
                w25 w25Var = f25.H;
                if (!Objects.equals(u15Var.b, w25Var)) {
                    u15Var.b = w25Var;
                    u15Var.g(w25Var);
                }
            }
            if (a0e.a(i, 16)) {
                e25Var.b.updateColors();
            }
            e25Var.b.invalidateSelf();
            e25Var.a.invalidate();
            e25Var.h = true;
        }
        f25Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        vq vqVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        f25 f25Var = this.a;
        ArrayList arrayList2 = f25Var.o;
        Trace.beginSection("G.CheckPositions");
        f25Var.A = false;
        RectF rectF = f25Var.e;
        Rect rect2 = f25Var.z;
        Rect rect3 = f25Var.y;
        p25 p25Var = f25Var.D;
        ArrayList arrayList3 = f25Var.c;
        RectF rectF2 = f25Var.x;
        int width = f25Var.m.getWidth();
        int height = f25Var.m.getHeight();
        if (f25Var.B == width && f25Var.C == height) {
            z = false;
        } else {
            f25Var.B = width;
            f25Var.C = height;
            z = true;
        }
        if (f25Var.f) {
            f25Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            e25 e25Var = (e25) arrayList3.get(i2);
            View view = e25Var.a;
            RectF rectF3 = e25Var.g;
            boolean z6 = z;
            RectF rectF4 = e25Var.f;
            int i3 = size;
            RectF rectF5 = e25Var.d;
            int i4 = i2;
            RectF rectF6 = e25Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = e25Var.e;
            RectF rectF8 = rectF;
            u15 u15Var = e25Var.b;
            ArrayList arrayList5 = arrayList3;
            if (zoc.c(view, f25Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    e25Var.h = true;
                    u15Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                u15Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    e25Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    e25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-u15Var.c(), -u15Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    e25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = u15Var.a;
                rect2.set(rect4);
                if (rect4.isEmpty()) {
                    rect = rect3;
                } else {
                    float f = rect2.left;
                    float f2 = rectF6.left;
                    float f3 = rect2.top;
                    float f4 = rectF6.top;
                    rect = rect3;
                    rectF2.union(f + f2, f3 + f4, rect2.right + f2, rect2.bottom + f4);
                }
                rectF2.inset(-u15Var.c(), -u15Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = e25Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && u15Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != f25Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = e25Var.i == z4 || (z4 && !(!z4 && u15Var.e()));
                            if (z5) {
                                e25Var.i = z4;
                                e25Var.h = true;
                                z3 = true;
                                z2 = true;
                            }
                            if ((!z4 || z5) && z3) {
                                z = true;
                                i2 = i4 + 1;
                                size = i3;
                                arrayList2 = arrayList4;
                                rectF = rectF8;
                                arrayList3 = arrayList5;
                                rect3 = rect;
                            } else if (z4 && z2) {
                                f25Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (e25Var.i == z4) {
                }
                if (z5) {
                }
                if (z4) {
                }
                z = true;
                i2 = i4 + 1;
                size = i3;
                arrayList2 = arrayList4;
                rectF = rectF8;
                arrayList3 = arrayList5;
                rect3 = rect;
            } else {
                rect = rect3;
            }
            z = z6;
            i2 = i4 + 1;
            size = i3;
            arrayList2 = arrayList4;
            rectF = rectF8;
            arrayList3 = arrayList5;
            rect3 = rect;
        }
        ArrayList arrayList6 = arrayList2;
        RectF rectF9 = rectF;
        ArrayList arrayList7 = arrayList3;
        boolean z7 = z;
        if (z7) {
            p25Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                e25 e25Var2 = (e25) arrayList.get(i5);
                if (e25Var2.i && e25Var2.b.j()) {
                    RectF rectF10 = e25Var2.g;
                    p25Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                p25Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            r25 r25Var = f25Var.d;
            p25 p25Var2 = f25Var.E;
            r25Var.getClass();
            if (p25Var == p25Var2) {
                pf6.i("positions and output must be different arrays");
                return;
            }
            p25Var2.b = 0;
            q25 q25Var = r25Var.a;
            boolean z8 = q25Var.b;
            float f6 = q25Var.a;
            if (z8) {
                f6 *= pl.p;
            }
            r25Var.c = f6;
            q25 q25Var2 = r25Var.b;
            boolean z9 = q25Var2.b;
            float f7 = q25Var2.a;
            if (z9) {
                f7 *= pl.p;
            }
            r25Var.d = f7;
            int i6 = p25Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = p25Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < p25Var2.b) {
                    RectF c2 = p25Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = r25Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = r25Var.d;
                        if (f13 >= f17 ? f18 >= f11 || f11 - f18 <= f19 : f17 - f13 <= f19) {
                            if (f14 < f12) {
                                f12 = f14;
                            }
                            if (f17 < f11) {
                                f11 = f17;
                            }
                            if (f15 > f10) {
                                f10 = f15;
                            }
                            if (f18 > f13) {
                                f13 = f18;
                            }
                            p25Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                p25Var2.a(f12, f11, f10, f13);
            }
            int i9 = p25Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = p25Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = p25Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        p25Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                p25Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = f25Var.w;
        f25Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                vs3 vs3Var = (vs3) arrayList8.get(i13);
                if (vs3Var.e) {
                    vs3Var.e = false;
                    f25Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        z02 z02Var = f25Var.p;
        if (z02Var != null && (vqVar = f25Var.q) != null) {
            vqVar.a = 0;
            x22 x22Var = z02Var.b;
            ArrayList arrayList9 = x22Var.e4;
            if (x22Var.d != null) {
                vqVar.a(x22Var.f3.a);
                int childCount = x22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = x22Var.d.getChildAt(i14);
                    if (childAt instanceof l22) {
                        l22 l22Var = (l22) childAt;
                        vqVar.a(i14);
                        vqVar.c(l22Var);
                        if (l22Var.getVisibility() == 0 && l22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            l22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                vqVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            l22Var.b0(vqVar);
                        }
                    }
                }
            }
            vq vqVar2 = f25Var.q;
            boolean z10 = vqVar2.a != vqVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= vqVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) vqVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) vqVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) vqVar2.d;
            float[] fArr2 = (float[]) vqVar2.c;
            vqVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            vqVar2.c = fArr;
            vqVar2.b = vqVar2.a;
            if (z10) {
                f25Var.i++;
            }
        }
        long j = f25Var.t;
        long j2 = f25Var.i;
        if (j != j2) {
            f25Var.t = j2;
            i12 |= 8;
        }
        long j3 = f25Var.s;
        long j4 = f25Var.h;
        if (j3 != j4) {
            f25Var.s = j4;
            i12 |= 2;
        }
        long j5 = f25Var.r;
        long j6 = f25Var.g;
        if (j5 != j6) {
            f25Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            b25 b25Var = f25Var.a;
            if (b25Var != null) {
                b25Var.o(i12);
            }
            Trace.endSection();
        } else if (!f25Var.A) {
            return;
        }
        boolean a = a0e.a(i12, 4);
        boolean z11 = a0e.a(i12, 1) || a0e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            e25 e25Var3 = (e25) arrayList.get(i17);
            boolean z12 = e25Var3.i;
            u15 u15Var2 = e25Var3.b;
            if (z12 && (e25Var3.h || a || z11)) {
                e25Var3.h = false;
                if (u15Var2.j()) {
                    u15Var2.a();
                } else {
                    u15Var2.invalidateSelf();
                    e25Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
