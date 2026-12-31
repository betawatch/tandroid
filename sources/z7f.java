// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z7f extends FrameLayout implements ss7, ka4, tue {
    public final y7f H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final q7f N;
    public long O;
    public long P;
    public final zn0 Q;
    public cn0 R;
    public cn0 S;
    public float T;
    public float U;
    public tp1 V;
    public boolean W;
    public final zn0 a;
    public boolean a0;
    public final zn0 b;
    public float b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int e;
    public int e0;
    public final long f;
    public int f0;
    public Boolean g0;
    public final wue h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public rjf k0;
    public Runnable l0;
    public rjf m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final wu1 s;
    public final boolean w;
    public final FrameLayout x;
    public final o7f y;

    /* JADX WARN: Type inference failed for: r3v10, types: [n7f] */
    /* JADX WARN: Type inference failed for: r4v3, types: [n7f] */
    public z7f(Activity activity, wu1 wu1Var, int i, long j, boolean z, wue wueVar) {
        super(activity);
        ViewGroup viewGroup;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, true);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.Q = new zn0(0, new h7f(this), t43Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = wu1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = wueVar;
        long j2 = -j;
        this.n = gd2.p0(gg7.w1(i).O0(Long.valueOf(j2)));
        boolean x = iif.x(gg7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !zo6.y("topics_end_reached_", j2, zhf.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, g2i.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, g2i.d(64, -1.0f, ws7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        o7f o7fVar = new o7f(this, activity, i, new rjf(this) { // from class: n7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                z7f z7fVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z6 = z7fVar.r;
                        int i3 = z7fVar.e;
                        gg7 w1 = gg7.w1(i3);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b22 = gg7.w1(i3).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i3).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z7 = z7fVar.n;
                        int i4 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z7fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (fybVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (fybVar.pinned) {
                                        if (!z3) {
                                            kgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((aff) c50.g(1, arrayList)).z |= 8;
                                        }
                                        kgfVar.L();
                                        z3 = false;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z7) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        r5f r5fVar3 = r5fVar2;
                        if (z3) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b22)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zo6.h(((aff) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z9 = z7fVar.n;
                        int i9 = z7fVar.e;
                        gg7 w12 = gg7.w1(i9);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b23 = gg7.w1(i9).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i9).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z10 = z7fVar.r;
                        if (!z10) {
                            int i10 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z7fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (fybVar2.id == 1) {
                                        b23 = s8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b23 = s8dVar;
                                    size2 = i2;
                                } else {
                                    if (fybVar2.pinned) {
                                        if (!z5) {
                                            kgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = s8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        s8d s8dVar2 = b23;
                        if (z5) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i13 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i14 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new h7f(this), new h7f(this), wueVar);
        this.y = o7fVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        o7fVar.N1(new rjf(this) { // from class: n7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                z7f z7fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z6 = z7fVar.r;
                        int i3 = z7fVar.e;
                        gg7 w1 = gg7.w1(i3);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b222 = gg7.w1(i3).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i3).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z7 = z7fVar.n;
                        int i4 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z7fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (fybVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (fybVar.pinned) {
                                        if (!z3) {
                                            kgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((aff) c50.g(1, arrayList)).z |= 8;
                                        }
                                        kgfVar.L();
                                        z3 = false;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z7) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        r5f r5fVar3 = r5fVar2;
                        if (z3) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b222)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zo6.h(((aff) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z9 = z7fVar.n;
                        int i9 = z7fVar.e;
                        gg7 w12 = gg7.w1(i9);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b23 = gg7.w1(i9).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i9).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z10 = z7fVar.r;
                        if (!z10) {
                            int i10 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z7fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (fybVar2.id == 1) {
                                        b23 = s8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b23 = s8dVar;
                                    size2 = i2;
                                } else {
                                    if (fybVar2.pinned) {
                                        if (!z5) {
                                            kgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = s8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        s8d s8dVar2 = b23;
                        if (z5) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i13 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i14 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        o7fVar.setWillNotDraw(false);
        o7fVar.j3.r = false;
        o7fVar.getContext();
        wf2 wf2Var = new wf2((ViewGroup) o7fVar, (byte) 8);
        o7fVar.i3 = wf2Var;
        o7fVar.setLayoutManager(wf2Var);
        frameLayout.addView(o7fVar, g2i.d(-1, -1.0f, ws7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        o7fVar.l(new p7f(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            y7f y7fVar = new y7f(i, wueVar, activity);
            this.H = y7fVar;
            y7fVar.c(true, false, this.i0 == 0);
            y7fVar.setOnClickListener(new View.OnClickListener(this) { // from class: l7f
                public final /* synthetic */ z7f b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
                
                    r0 = false;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view) {
                    byte b4 = b3;
                    boolean z3 = true;
                    z7f z7fVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = z7fVar.a0;
                            if (!z4 && z7fVar.W && z7fVar.g0 == null && !z7fVar.c0) {
                                if (!z7fVar.d) {
                                    z7fVar.d = true;
                                    z7fVar.o(true);
                                    break;
                                }
                            } else if ((r2 = z7fVar.g0) != null) {
                                z7fVar.a(z3);
                                break;
                            } else {
                                z7fVar.a(z3);
                            }
                            break;
                        case 1:
                            q7f q7fVar = z7fVar.N;
                            q7fVar.I1(false);
                            o7f o7fVar2 = z7fVar.y;
                            o7fVar2.I1(false);
                            z7fVar.Q.a(false, true);
                            pm.a4(q7fVar);
                            pm.a4(o7fVar2);
                            break;
                        default:
                            z7fVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(y7fVar, g2i.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        q7f q7fVar = new q7f(activity, i, new rjf(this) { // from class: n7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                z7f z7fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z6 = z7fVar.r;
                        int i3 = z7fVar.e;
                        gg7 w1 = gg7.w1(i3);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b222 = gg7.w1(i3).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i3).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z7 = z7fVar.n;
                        int i4 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z7fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (fybVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (fybVar.pinned) {
                                        if (!z3) {
                                            kgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((aff) c50.g(1, arrayList)).z |= 8;
                                        }
                                        kgfVar.L();
                                        z3 = false;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z7) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        r5f r5fVar3 = r5fVar2;
                        if (z3) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b222)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zo6.h(((aff) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z9 = z7fVar.n;
                        int i9 = z7fVar.e;
                        gg7 w12 = gg7.w1(i9);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b23 = gg7.w1(i9).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i9).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z10 = z7fVar.r;
                        if (!z10) {
                            int i10 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z7fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (fybVar2.id == 1) {
                                        b23 = s8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b23 = s8dVar;
                                    size2 = i2;
                                } else {
                                    if (fybVar2.pinned) {
                                        if (!z5) {
                                            kgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = s8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        s8d s8dVar2 = b23;
                        if (z5) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i13 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i14 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new h7f(this), new h7f(this), wueVar);
        this.N = q7fVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        q7fVar.N1(new rjf(this) { // from class: n7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                z7f z7fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z6 = z7fVar.r;
                        int i3 = z7fVar.e;
                        gg7 w1 = gg7.w1(i3);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b222 = gg7.w1(i3).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i3).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z7 = z7fVar.n;
                        int i4 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z7fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (fybVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (fybVar.pinned) {
                                        if (!z3) {
                                            kgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((aff) c50.g(1, arrayList)).z |= 8;
                                        }
                                        kgfVar.L();
                                        z3 = false;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z7) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        r5f r5fVar3 = r5fVar2;
                        if (z3) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b222)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zo6.h(((aff) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z9 = z7fVar.n;
                        int i9 = z7fVar.e;
                        gg7 w12 = gg7.w1(i9);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b23 = gg7.w1(i9).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i9).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z10 = z7fVar.r;
                        if (!z10) {
                            int i10 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z7fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (fybVar2.id == 1) {
                                        b23 = s8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b23 = s8dVar;
                                    size2 = i2;
                                } else {
                                    if (fybVar2.pinned) {
                                        if (!z5) {
                                            kgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = s8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        s8d s8dVar2 = b23;
                        if (z5) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i13 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i14 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        q7fVar.j3.r = false;
        q7fVar.setClipToPadding(false);
        q7fVar.setClipChildren(false);
        viewGroup2.addView(q7fVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        q7fVar.l(new p7f(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b5;
                boolean z3 = true;
                z7f z7fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z7fVar.a0;
                        if (!z4 && z7fVar.W && z7fVar.g0 == null && !z7fVar.c0) {
                            if (!z7fVar.d) {
                                z7fVar.d = true;
                                z7fVar.o(true);
                                break;
                            }
                        } else if ((r2 = z7fVar.g0) != null) {
                            z7fVar.a(z3);
                            break;
                        } else {
                            z7fVar.a(z3);
                        }
                        break;
                    case 1:
                        q7f q7fVar2 = z7fVar.N;
                        q7fVar2.I1(false);
                        o7f o7fVar2 = z7fVar.y;
                        o7fVar2.I1(false);
                        z7fVar.Q.a(false, true);
                        pm.a4(q7fVar2);
                        pm.a4(o7fVar2);
                        break;
                    default:
                        z7fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b5;
                boolean z3 = true;
                z7f z7fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z7fVar.a0;
                        if (!z4 && z7fVar.W && z7fVar.g0 == null && !z7fVar.c0) {
                            if (!z7fVar.d) {
                                z7fVar.d = true;
                                z7fVar.o(true);
                                break;
                            }
                        } else if ((r2 = z7fVar.g0) != null) {
                            z7fVar.a(z3);
                            break;
                        } else {
                            z7fVar.a(z3);
                        }
                        break;
                    case 1:
                        q7f q7fVar2 = z7fVar.N;
                        q7fVar2.I1(false);
                        o7f o7fVar2 = z7fVar.y;
                        o7fVar2.I1(false);
                        z7fVar.Q.a(false, true);
                        pm.a4(q7fVar2);
                        pm.a4(o7fVar2);
                        break;
                    default:
                        z7fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, g2i.e(44, 36, 51));
        viewGroup2.addView(g2, g2i.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b6;
                boolean z3 = true;
                z7f z7fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z7fVar.a0;
                        if (!z4 && z7fVar.W && z7fVar.g0 == null && !z7fVar.c0) {
                            if (!z7fVar.d) {
                                z7fVar.d = true;
                                z7fVar.o(true);
                                break;
                            }
                        } else if ((r2 = z7fVar.g0) != null) {
                            z7fVar.a(z3);
                            break;
                        } else {
                            z7fVar.a(z3);
                        }
                        break;
                    case 1:
                        q7f q7fVar2 = z7fVar.N;
                        q7fVar2.I1(false);
                        o7f o7fVar2 = z7fVar.y;
                        o7fVar2.I1(false);
                        z7fVar.Q.a(false, true);
                        pm.a4(q7fVar2);
                        pm.a4(o7fVar2);
                        break;
                    default:
                        z7fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: l7f
            public final /* synthetic */ z7f b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b7;
                boolean z3 = true;
                z7f z7fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z7fVar.a0;
                        if (!z4 && z7fVar.W && z7fVar.g0 == null && !z7fVar.c0) {
                            if (!z7fVar.d) {
                                z7fVar.d = true;
                                z7fVar.o(true);
                                break;
                            }
                        } else if ((r2 = z7fVar.g0) != null) {
                            z7fVar.a(z3);
                            break;
                        } else {
                            z7fVar.a(z3);
                        }
                        break;
                    case 1:
                        q7f q7fVar2 = z7fVar.N;
                        q7fVar2.I1(false);
                        o7f o7fVar2 = z7fVar.y;
                        o7fVar2.I1(false);
                        z7fVar.Q.a(false, true);
                        pm.a4(q7fVar2);
                        pm.a4(o7fVar2);
                        break;
                    default:
                        z7fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, g2i.e(44, 36, 51));
        viewGroup2.addView(g4, g2i.e(64, 48, 51));
        gg7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = gg7.w1(i).d4;
        if (z && zo6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && zo6.y("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
        this.W = z2;
        g2.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
        o(false);
        g.setImageResource(!this.W ? R.drawable.menu_sidebar_left : R.drawable.menu_sidebar_top);
        d(false);
        e();
        m();
        n();
    }

    public static ImageView g(Activity activity, int i, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setOnClickListener(onClickListener);
        u8i.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = ws7.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = gg7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            ws7.f(i2).n(this, i);
            ws7.f(i2).n(this, 2);
            return;
        }
        ws7.f(i2).b(this, i);
        ws7.f(i2).b(this, 2);
        r5f r5fVar = gg7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = r5fVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        r5fVar.z(j3, true);
    }

    @Override // ka4
    public final void G0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            gg7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        m();
    }

    public final void a(boolean z) {
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.c0) {
                this.g0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.W = !this.W;
        }
        this.a0 = z;
        this.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new fbb(this, (byte) 16));
        this.h0.addListener(new gka(this, z, (byte) 7));
        this.h0.setInterpolator(jb2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t6));
    }

    public final void b() {
        int i = ave.t6;
        wue wueVar = this.h;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.xi, wueVar);
        int f = en2.f(1.0f - this.b0, u0, u02);
        int f2 = en2.f(this.b0, u0, u02);
        boolean z = this.d0;
        this.d0 = true;
        ImageView imageView = this.K;
        if (imageView != null && (!z || f != this.e0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.e0 = f;
        ImageView imageView2 = this.L;
        if (imageView2 != null && (!z || f2 != this.f0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.f0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.M;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.T + this.U);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        ArrayList m = gg7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gg7.A5;
            if ((intValue & 512) > 0) {
                gg7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + pm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + pm.M(50.0f)));
            this.S.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.M) {
            canvas.clipPath(this.R.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.S.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        zn0 zn0Var = this.Q;
        float f = zn0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(pm.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(pm.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - zn0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(pm.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(pm.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float V1 = pm.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - pm.M(50.0f)) - this.T) + pm.Y1(h(v7f.c), pm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + pm.Y1(h(v7f.a), -pm.M(43.0f), 0));
        }
    }

    public v7f getCurrentTabsPosition() {
        return this.a0 ? v7f.b : this.W ? v7f.c : v7f.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(v7f v7fVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (v7fVar == v7f.b) {
            return this.b0 * f;
        }
        if ((v7fVar != v7f.a || this.W) && !(v7fVar == v7f.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                o7f o7fVar = this.y;
                if (i >= o7fVar.getChildCount()) {
                    break;
                }
                aff G = o7fVar.j3.G(RecyclerView.U(o7fVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                q7f q7fVar = this.N;
                if (i2 >= q7fVar.getChildCount()) {
                    break;
                }
                aff G2 = q7fVar.j3.G(RecyclerView.U(q7fVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        r5f r5fVar = gg7.w1(this.e).m4;
        long j = this.f;
        if (r5fVar.f(-j)) {
            return;
        }
        r5fVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            rjf rjfVar = this.m0;
            if (rjfVar != null) {
                rjfVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        rjf rjfVar2 = this.k0;
        if (rjfVar2 != null) {
            rjfVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final fyb fybVar, View view, boolean z) {
        int i;
        int i2;
        wu1 wu1Var;
        iqb iqbVar;
        final z7f z7fVar;
        z7f z7fVar2;
        fyb fybVar2;
        ?? r15;
        String M0;
        int i3;
        final z7f z7fVar3;
        final wx5 wx5Var;
        String M02;
        int i4;
        int i5 = this.e;
        final gg7 w1 = gg7.w1(i5);
        long j = this.f;
        iqb O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        s8d b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        wu1 wu1Var2 = this.s;
        final wx5 L = wx5.L(wu1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (gd2.p0(O0)) {
            long n = nth.n(fybVar.from_id);
            if (n == 0 || !gd2.A(i5, O0, 24)) {
                return false;
            }
            iqb iqbVar2 = O0;
            wx5Var = L;
            wx5Var.b(R.drawable.msg_clear, rf6.M0(2131752012, null), new a69((Object) this, (Object) wx5Var, n, (Object) iqbVar2, (byte) 17), false);
            long j2 = iqbVar2.id;
            if (gd2.p0(iqbVar2) && gd2.A(i5, iqbVar2, 24)) {
                long j3 = iqbVar2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            iqb O02 = gg7.w1(i5).O0(Long.valueOf(j2));
            s8d b22 = gg7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && gd2.w(2, O02)) {
                wx5Var.b(R.drawable.msg_remove, rf6.M0(2131753680, null), null, false);
                c8 B = wx5Var.B();
                B.setVisibility(8);
                gg7 w12 = gg7.w1(i5);
                ew5 ew5Var = new ew5(this, B, wx5Var, j2, b22, O02, (byte) 3);
                wx5Var = wx5Var;
                w12.M0(O02, b22, ew5Var);
            }
            z7fVar3 = this;
            r15 = 1;
        } else {
            iqb iqbVar3 = O0;
            if (gd2.y(15, iqbVar3) || iif.x(b2)) {
                if (fybVar.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = rf6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                wu1Var = wu1Var2;
                iqbVar = iqbVar3;
                z7fVar = this;
                L.b(i6, M03, new Runnable(z7fVar) { // from class: j7f
                    public final /* synthetic */ z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        z7f z7fVar4 = this.b;
                        switch (b5) {
                            case 0:
                                wx5Var2.v();
                                w1.m4.u(-z7fVar4.f, fybVar3.id, !fybVar3.pinned, z7fVar4.s);
                                break;
                            default:
                                wx5Var2.v();
                                long j4 = z7fVar4.f;
                                long j5 = fybVar3.id;
                                gg7 gg7Var = w1;
                                gg7Var.z3(j4, j5);
                                long j6 = z7fVar4.f;
                                int i7 = fybVar3.top_message;
                                fac facVar = fybVar3.topMessage;
                                gg7Var.u3(j6, i7, 0, facVar != null ? facVar.date : 0, false, fybVar3.id, 0, true, 0);
                                wi7.c0(z7fVar4.e).l2(fybVar3.top_message, 0, -j4, fybVar3.id);
                                break;
                        }
                    }
                }, false);
                if (fybVar.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, rf6.M0(2131750628, null), new i7f(z7fVar, b), false);
                }
            } else {
                z7fVar = this;
                wu1Var = wu1Var2;
                iqbVar = iqbVar3;
            }
            if (gd2.y(15, iqbVar) || iif.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, rf6.M0(2131751139, null), new Runnable(z7fVar) { // from class: k7f
                    public final /* synthetic */ z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        switch (b5) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                break;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                break;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j4, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (fybVar.unread_count != 0) {
                String M04 = rf6.M0(2131748287, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(z7fVar) { // from class: j7f
                    public final /* synthetic */ z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        z7f z7fVar4 = this.b;
                        switch (b52) {
                            case 0:
                                wx5Var2.v();
                                w1.m4.u(-z7fVar4.f, fybVar3.id, !fybVar3.pinned, z7fVar4.s);
                                break;
                            default:
                                wx5Var2.v();
                                long j4 = z7fVar4.f;
                                long j5 = fybVar3.id;
                                gg7 gg7Var = w1;
                                gg7Var.z3(j4, j5);
                                long j6 = z7fVar4.f;
                                int i7 = fybVar3.top_message;
                                fac facVar = fybVar3.topMessage;
                                gg7Var.u3(j6, i7, 0, facVar != null ? facVar.date : 0, false, fybVar3.id, 0, true, 0);
                                wi7.c0(z7fVar4.e).l2(fybVar3.top_message, 0, -j4, fybVar3.id);
                                break;
                        }
                    }
                };
                z7fVar2 = z7fVar;
                fybVar2 = fybVar;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                z7fVar2 = z7fVar;
                fybVar2 = fybVar;
            }
            long j4 = fybVar2.id;
            int currentAccount = wu1Var.getCurrentAccount();
            wue resourceProvider = wu1Var.getResourceProvider();
            long j5 = z7fVar2.f;
            rc2 rc2Var = new rc2(L, currentAccount, j5, j4, wu1Var, resourceProvider);
            wx5 M = L.M();
            M.b(R.drawable.msg_arrow_back, rf6.M0(2131753710, null), new po1(L, b3), false);
            wu1 wu1Var3 = wu1Var;
            M.b(R.drawable.msg_tone_on, rf6.M0(2131744767, null), new pd7(L, currentAccount, j5, j4, M, wu1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, rf6.M0(2131747909, null), new jt6((Object) L, (Object) resourceProvider, currentAccount, (Object) rc2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, rf6.M0(2131747449, null), new ky4((Object) L, j5, j4, (Object) wu1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new sc2(L, currentAccount, j5, j4, wu1Var3, resourceProvider), false);
            new tc2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(z7fVar2.f, fybVar2.id, null)) {
                M0 = rf6.M0(2131743262, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = rf6.M0(2131747915, null);
                i3 = R.drawable.msg_mute;
            }
            iqb iqbVar4 = iqbVar;
            int i7 = i3;
            z7fVar3 = this;
            wx5Var = L;
            wx5Var.b(i7, M0, new iza(z7fVar3, w1, fybVar, L, M, (byte) 10), false);
            if (gd2.i(i5, iqbVar4, fybVar) && !iif.w(b2)) {
                if (fybVar.closed) {
                    M02 = rf6.M0(2131745612, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = rf6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                wx5Var.b(i4, M02, new Runnable(z7fVar3) { // from class: k7f
                    public final /* synthetic */ z7f b;

                    {
                        this.b = z7fVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b6;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = wx5Var;
                        switch (b52) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                break;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                break;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (gd2.e(i5, iqbVar4, fybVar)) {
                final byte b7 = 2;
                wx5Var.b(R.drawable.msg_delete, rf6.J0(1, "DeleteTopics"), new Runnable(z7fVar3) { // from class: k7f
                    public final /* synthetic */ z7f b;

                    {
                        this.b = z7fVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b7;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = wx5Var;
                        switch (b52) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                break;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                break;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof u7f;
        byte b8 = 3;
        wue wueVar = z7fVar3.h;
        if (z2) {
            al3 al3Var = new al3(b8);
            Paint paint = new Paint((int) r15);
            al3Var.b = paint;
            al3Var.c = new RectF();
            paint.setColor(ave.u0(ave.A8, wueVar));
            wx5Var.Z(al3Var);
            wx5Var.d0(pm.M(16.0f), 0.0f);
        } else if (z) {
            wx5Var.Z(ave.Z(pm.M(16.0f), ave.u0(ave.X5, wueVar)));
            wx5Var.Y(5);
        } else {
            int M2 = pm.M(5.0f);
            int M3 = pm.M(5.0f);
            int u0 = ave.u0(ave.X5, wueVar);
            float f = M2;
            float f2 = M3;
            float[] fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[r15] = 0.0f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(u0);
            wx5Var.Z(shapeDrawable);
        }
        wx5Var.c0();
        return r15;
    }

    public final void m() {
        tp1 tp1Var = this.V;
        if (tp1Var != null) {
            tp1Var.run();
        }
        f();
        float h = h(v7f.b);
        float Y1 = pm.Y1(h, -pm.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = ave.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        wue wueVar = this.h;
        bwe.s(imageView, i, wueVar, mode);
        bwe.s(this.J, i, wueVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        o7f o7fVar = this.y;
        boolean canScrollHorizontally = o7fVar.canScrollHorizontally(-1);
        o7fVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            o7fVar.B0(0);
        }
        q7f q7fVar = this.N;
        boolean canScrollVertically = q7fVar.canScrollVertically(-1);
        q7fVar.j3.O(true);
        if (!canScrollVertically) {
            q7fVar.B0(0);
        }
        pm.h3(new i7f(this, b));
    }

    public final void o(boolean z) {
        this.b.a(!this.c || this.d, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.i0 = j;
        o7f o7fVar = this.y;
        o7fVar.j3.O(true);
        o7fVar.invalidate();
        this.N.j3.O(true);
        y7f y7fVar = this.H;
        if (y7fVar != null) {
            y7fVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(rjf rjfVar) {
        this.m0 = rjfVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(rjf rjfVar) {
        this.k0 = rjfVar;
    }

    public void setSideMenuBackgroundDrawable(cn0 cn0Var) {
        this.R = cn0Var;
        cn0Var.s(pm.M(16.0f));
        this.R.r(pm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.T = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.U = f;
        this.M.setTranslationY(f);
        f();
        c();
        invalidate();
    }

    public void setTabsEnabled(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (!z) {
            a(false);
        }
        o(true);
    }

    public void setTopMenuBackgroundDrawable(cn0 cn0Var) {
        this.S = cn0Var;
        cn0Var.s(pm.M(18.0f));
        this.S.r(pm.M(7.0f));
    }

    @Override // tue
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
