// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v95 {
    public final /* synthetic */ da5 a;

    public v95(da5 da5Var) {
        this.a = da5Var;
    }

    public final void a() {
        int i;
        da5 da5Var = this.a;
        ArrayList arrayList = da5Var.c;
        ArrayList arrayList2 = da5Var.G;
        long j = da5Var.v;
        long j2 = da5.I;
        if (j != j2) {
            da5Var.v = j2;
            da5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = fqd.wm + hrd.b;
        if (da5Var.u != j3) {
            da5Var.u = j3;
            i |= 16;
        }
        Iterator it = da5Var.n.iterator();
        while (it.hasNext()) {
            if (((pn9) it.next()).f0()) {
                da5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (wzf.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ba5 ba5Var = (ba5) arrayList2.get(i2);
                ba5Var.a.a(ba5Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ca5 ca5Var = (ca5) arrayList.get(i3);
            if (wzf.a(i, 32)) {
                t95 t95Var = ca5Var.b;
                ua5 ua5Var = da5.H;
                if (!Objects.equals(t95Var.b, ua5Var)) {
                    t95Var.b = ua5Var;
                    t95Var.g(ua5Var);
                }
            }
            if (wzf.a(i, 16)) {
                ca5Var.b.updateColors();
            }
            ca5Var.b.invalidateSelf();
            ca5Var.a.invalidate();
            ca5Var.h = true;
        }
        da5Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        hs hsVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        da5 da5Var = this.a;
        ArrayList arrayList2 = da5Var.o;
        Trace.beginSection("G.CheckPositions");
        da5Var.A = false;
        RectF rectF = da5Var.e;
        Rect rect2 = da5Var.z;
        Rect rect3 = da5Var.y;
        na5 na5Var = da5Var.D;
        ArrayList arrayList3 = da5Var.c;
        RectF rectF2 = da5Var.x;
        int width = da5Var.m.getWidth();
        int height = da5Var.m.getHeight();
        if (da5Var.B == width && da5Var.C == height) {
            z = false;
        } else {
            da5Var.B = width;
            da5Var.C = height;
            z = true;
        }
        if (da5Var.f) {
            da5Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            ca5 ca5Var = (ca5) arrayList3.get(i2);
            View view = ca5Var.a;
            RectF rectF3 = ca5Var.g;
            boolean z6 = z;
            RectF rectF4 = ca5Var.f;
            int i3 = size;
            RectF rectF5 = ca5Var.d;
            int i4 = i2;
            RectF rectF6 = ca5Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = ca5Var.e;
            RectF rectF8 = rectF;
            t95 t95Var = ca5Var.b;
            ArrayList arrayList5 = arrayList3;
            if (tne.c(view, da5Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    ca5Var.h = true;
                    t95Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                t95Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    ca5Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    ca5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-t95Var.c(), -t95Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    ca5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = t95Var.a;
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
                rectF2.inset(-t95Var.c(), -t95Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = ca5Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && t95Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != da5Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = ca5Var.i == z4 || (z4 && !(!z4 && t95Var.e()));
                            if (z5) {
                                ca5Var.i = z4;
                                ca5Var.h = true;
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
                                da5Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (ca5Var.i == z4) {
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
            na5Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                ca5 ca5Var2 = (ca5) arrayList.get(i5);
                if (ca5Var2.i && ca5Var2.b.j()) {
                    RectF rectF10 = ca5Var2.g;
                    na5Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                na5Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            pa5 pa5Var = da5Var.d;
            na5 na5Var2 = da5Var.E;
            pa5Var.getClass();
            if (na5Var == na5Var2) {
                no6.j("positions and output must be different arrays");
                return;
            }
            na5Var2.b = 0;
            oa5 oa5Var = pa5Var.a;
            boolean z8 = oa5Var.b;
            float f6 = oa5Var.a;
            if (z8) {
                f6 *= an.p;
            }
            pa5Var.c = f6;
            oa5 oa5Var2 = pa5Var.b;
            boolean z9 = oa5Var2.b;
            float f7 = oa5Var2.a;
            if (z9) {
                f7 *= an.p;
            }
            pa5Var.d = f7;
            int i6 = na5Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = na5Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < na5Var2.b) {
                    RectF c2 = na5Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = pa5Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = pa5Var.d;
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
                            na5Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                na5Var2.a(f12, f11, f10, f13);
            }
            int i9 = na5Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = na5Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = na5Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        na5Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                na5Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = da5Var.w;
        da5Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                jx3 jx3Var = (jx3) arrayList8.get(i13);
                if (jx3Var.e) {
                    jx3Var.e = false;
                    da5Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        v22 v22Var = da5Var.p;
        if (v22Var != null && (hsVar = da5Var.q) != null) {
            hsVar.a = 0;
            s42 s42Var = v22Var.b;
            ArrayList arrayList9 = s42Var.h4;
            if (s42Var.d != null) {
                hsVar.a(s42Var.i3.a);
                int childCount = s42Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = s42Var.d.getChildAt(i14);
                    if (childAt instanceof g42) {
                        g42 g42Var = (g42) childAt;
                        hsVar.a(i14);
                        hsVar.c(g42Var);
                        if (g42Var.getVisibility() == 0 && g42Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            g42Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                hsVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            g42Var.b0(hsVar);
                        }
                    }
                }
            }
            hs hsVar2 = da5Var.q;
            boolean z10 = hsVar2.a != hsVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= hsVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) hsVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) hsVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) hsVar2.d;
            float[] fArr2 = (float[]) hsVar2.c;
            hsVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            hsVar2.c = fArr;
            hsVar2.b = hsVar2.a;
            if (z10) {
                da5Var.i++;
            }
        }
        long j = da5Var.t;
        long j2 = da5Var.i;
        if (j != j2) {
            da5Var.t = j2;
            i12 |= 8;
        }
        long j3 = da5Var.s;
        long j4 = da5Var.h;
        if (j3 != j4) {
            da5Var.s = j4;
            i12 |= 2;
        }
        long j5 = da5Var.r;
        long j6 = da5Var.g;
        if (j5 != j6) {
            da5Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            z95 z95Var = da5Var.a;
            if (z95Var != null) {
                z95Var.r(i12);
            }
            Trace.endSection();
        } else if (!da5Var.A) {
            return;
        }
        boolean a = wzf.a(i12, 4);
        boolean z11 = wzf.a(i12, 1) || wzf.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            ca5 ca5Var3 = (ca5) arrayList.get(i17);
            boolean z12 = ca5Var3.i;
            t95 t95Var2 = ca5Var3.b;
            if (z12 && (ca5Var3.h || a || z11)) {
                ca5Var3.h = false;
                if (t95Var2.j()) {
                    t95Var2.a();
                } else {
                    t95Var2.invalidateSelf();
                    ca5Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
