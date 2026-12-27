// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class w95 {
    public final /* synthetic */ ea5 a;

    public w95(ea5 ea5Var) {
        this.a = ea5Var;
    }

    public final void a() {
        int i;
        ea5 ea5Var = this.a;
        ArrayList arrayList = ea5Var.c;
        ArrayList arrayList2 = ea5Var.G;
        long j = ea5Var.v;
        long j2 = ea5.I;
        if (j != j2) {
            ea5Var.v = j2;
            ea5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ord.wm + qsd.b;
        if (ea5Var.u != j3) {
            ea5Var.u = j3;
            i |= 16;
        }
        Iterator it = ea5Var.n.iterator();
        while (it.hasNext()) {
            if (((oo9) it.next()).f0()) {
                ea5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (e1g.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ca5 ca5Var = (ca5) arrayList2.get(i2);
                ca5Var.a.a(ca5Var.b.c());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            da5 da5Var = (da5) arrayList.get(i3);
            if (e1g.a(i, 32)) {
                u95 u95Var = da5Var.b;
                va5 va5Var = ea5.H;
                if (!Objects.equals(u95Var.b, va5Var)) {
                    u95Var.b = va5Var;
                    u95Var.g(va5Var);
                }
            }
            if (e1g.a(i, 16)) {
                da5Var.b.updateColors();
            }
            da5Var.b.invalidateSelf();
            da5Var.a.invalidate();
            da5Var.h = true;
        }
        ea5Var.w |= i;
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
        ea5 ea5Var = this.a;
        ArrayList arrayList2 = ea5Var.o;
        Trace.beginSection("G.CheckPositions");
        ea5Var.A = false;
        RectF rectF = ea5Var.e;
        Rect rect2 = ea5Var.z;
        Rect rect3 = ea5Var.y;
        oa5 oa5Var = ea5Var.D;
        ArrayList arrayList3 = ea5Var.c;
        RectF rectF2 = ea5Var.x;
        int width = ea5Var.m.getWidth();
        int height = ea5Var.m.getHeight();
        if (ea5Var.B == width && ea5Var.C == height) {
            z = false;
        } else {
            ea5Var.B = width;
            ea5Var.C = height;
            z = true;
        }
        if (ea5Var.f) {
            ea5Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            da5 da5Var = (da5) arrayList3.get(i2);
            View view = da5Var.a;
            RectF rectF3 = da5Var.g;
            boolean z6 = z;
            RectF rectF4 = da5Var.f;
            int i3 = size;
            RectF rectF5 = da5Var.d;
            int i4 = i2;
            RectF rectF6 = da5Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = da5Var.e;
            RectF rectF8 = rectF;
            u95 u95Var = da5Var.b;
            ArrayList arrayList5 = arrayList3;
            if (ipe.c(view, ea5Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    da5Var.h = true;
                    u95Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                u95Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    da5Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    da5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-u95Var.c(), -u95Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    da5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = u95Var.a;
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
                rectF2.inset(-u95Var.c(), -u95Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = da5Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && u95Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != ea5Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = da5Var.i == z4 || (z4 && !(!z4 && u95Var.e()));
                            if (z5) {
                                da5Var.i = z4;
                                da5Var.h = true;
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
                                ea5Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (da5Var.i == z4) {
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
            oa5Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                da5 da5Var2 = (da5) arrayList.get(i5);
                if (da5Var2.i && da5Var2.b.j()) {
                    RectF rectF10 = da5Var2.g;
                    oa5Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                oa5Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            qa5 qa5Var = ea5Var.d;
            oa5 oa5Var2 = ea5Var.E;
            qa5Var.getClass();
            if (oa5Var == oa5Var2) {
                po6.j("positions and output must be different arrays");
                return;
            }
            oa5Var2.b = 0;
            pa5 pa5Var = qa5Var.a;
            boolean z8 = pa5Var.b;
            float f6 = pa5Var.a;
            if (z8) {
                f6 *= an.p;
            }
            qa5Var.c = f6;
            pa5 pa5Var2 = qa5Var.b;
            boolean z9 = pa5Var2.b;
            float f7 = pa5Var2.a;
            if (z9) {
                f7 *= an.p;
            }
            qa5Var.d = f7;
            int i6 = oa5Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = oa5Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < oa5Var2.b) {
                    RectF c2 = oa5Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = qa5Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = qa5Var.d;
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
                            oa5Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                oa5Var2.a(f12, f11, f10, f13);
            }
            int i9 = oa5Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = oa5Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = oa5Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        oa5Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                oa5Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = ea5Var.w;
        ea5Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                kx3 kx3Var = (kx3) arrayList8.get(i13);
                if (kx3Var.e) {
                    kx3Var.e = false;
                    ea5Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        w22 w22Var = ea5Var.p;
        if (w22Var != null && (hsVar = ea5Var.q) != null) {
            hsVar.a = 0;
            t42 t42Var = w22Var.b;
            ArrayList arrayList9 = t42Var.h4;
            if (t42Var.d != null) {
                hsVar.a(t42Var.i3.a);
                int childCount = t42Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = t42Var.d.getChildAt(i14);
                    if (childAt instanceof h42) {
                        h42 h42Var = (h42) childAt;
                        hsVar.a(i14);
                        hsVar.c(h42Var);
                        if (h42Var.getVisibility() == 0 && h42Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            h42Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                hsVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            h42Var.b0(hsVar);
                        }
                    }
                }
            }
            hs hsVar2 = ea5Var.q;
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
                ea5Var.i++;
            }
        }
        long j = ea5Var.t;
        long j2 = ea5Var.i;
        if (j != j2) {
            ea5Var.t = j2;
            i12 |= 8;
        }
        long j3 = ea5Var.s;
        long j4 = ea5Var.h;
        if (j3 != j4) {
            ea5Var.s = j4;
            i12 |= 2;
        }
        long j5 = ea5Var.r;
        long j6 = ea5Var.g;
        if (j5 != j6) {
            ea5Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            aa5 aa5Var = ea5Var.a;
            if (aa5Var != null) {
                aa5Var.r(i12);
            }
            Trace.endSection();
        } else if (!ea5Var.A) {
            return;
        }
        boolean a = e1g.a(i12, 4);
        boolean z11 = e1g.a(i12, 1) || e1g.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            da5 da5Var3 = (da5) arrayList.get(i17);
            boolean z12 = da5Var3.i;
            u95 u95Var2 = da5Var3.b;
            if (z12 && (da5Var3.h || a || z11)) {
                da5Var3.h = false;
                if (u95Var2.j()) {
                    u95Var2.a();
                } else {
                    u95Var2.invalidateSelf();
                    da5Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
