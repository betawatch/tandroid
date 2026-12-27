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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z3e extends FrameLayout implements m28, zf4, ypd {
    public final y3e H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final p3e N;
    public long O;
    public long P;
    public final bp0 Q;
    public eo0 R;
    public eo0 S;
    public float T;
    public float U;
    public ur1 V;
    public boolean W;
    public final bp0 a;
    public boolean a0;
    public final bp0 b;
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
    public final bqd h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public xfe k0;
    public Runnable l0;
    public xfe m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final qx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final n3e y;

    /* JADX WARN: Type inference failed for: r3v10, types: [m3e] */
    /* JADX WARN: Type inference failed for: r4v3, types: [m3e] */
    public z3e(Activity activity, qx1 qx1Var, int i, long j, boolean z, bqd bqdVar) {
        super(activity);
        ViewGroup viewGroup;
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 380L, true);
        this.b = new bp0(1, this, c93Var, 380L, false);
        this.Q = new bp0(0, new g3e(this), c93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = qx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = bqdVar;
        long j2 = -j;
        this.n = xg2.p0(wp7.w1(i).O0(Long.valueOf(j2)));
        boolean x = nee.x(wp7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !cz6.x("topics_end_reached_", j2, aee.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, hyg.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, hyg.d(64, -1.0f, q28.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        n3e n3eVar = new n3e(this, activity, i, new xfe(this) { // from class: m3e
            public final /* synthetic */ z3e b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1e h1eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                z3e z3eVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kce kceVar = (kce) obj2;
                        boolean z6 = z3eVar.r;
                        int i3 = z3eVar.e;
                        wp7 w1 = wp7.w1(i3);
                        long j8 = z3eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b22 = wp7.w1(i3).b2(Long.valueOf(j8));
                        h1e h1eVar2 = wp7.w1(i3).m4;
                        ArrayList m = h1eVar2.m(j9);
                        boolean z7 = z3eVar.n;
                        int i4 = t3e.b;
                        zae M = zae.M(t3e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z3eVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kceVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zae) w50.g(1, arrayList)).z |= 8;
                                        }
                                        kceVar.L();
                                        z3 = false;
                                    }
                                    zae M2 = zae.M(t3e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = cm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z3eVar.i0;
                                    if (z7) {
                                        h1eVar = h1eVar2;
                                        j4 = cm3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1eVar = h1eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1eVar2 = h1eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1e h1eVar3 = h1eVar2;
                        if (z3) {
                            kceVar.L();
                        }
                        if (m != null && !m.isEmpty() && !h1eVar3.f(j9) && z3eVar.w) {
                            zae M3 = zae.M(t3e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zae M4 = zae.M(t3e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zae M5 = zae.M(t3e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && xg2.w(15, O0)) || nee.x(b22)) {
                                zae M6 = zae.M(t3e.class);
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
                        long j11 = z3eVar.f;
                        h1e h1eVar4 = wp7.w1(z3eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = cz6.f(((zae) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1eVar4.x(arrayList3, j12);
                        h1eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kce kceVar2 = (kce) obj2;
                        boolean z9 = z3eVar.n;
                        int i9 = z3eVar.e;
                        wp7 w12 = wp7.w1(i9);
                        long j13 = z3eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = wp7.w1(i9).b2(Long.valueOf(j13));
                        h1e h1eVar5 = wp7.w1(i9).m4;
                        ArrayList m2 = h1eVar5.m(j14);
                        boolean z10 = z3eVar.r;
                        if (!z10) {
                            int i10 = x3e.b;
                            zae M7 = zae.M(x3e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z3eVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kceVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kceVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x3e.b;
                                    zae M8 = zae.M(x3e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = cm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z3eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = cm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            kceVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !h1eVar5.f(j14) && z3eVar.w) {
                            int i13 = x3e.b;
                            zae M9 = zae.M(x3e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zae M10 = zae.M(x3e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zae M11 = zae.M(x3e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && xg2.w(15, O02)) || nee.x(user2)) {
                                int i14 = x3e.b;
                                zae M12 = zae.M(x3e.class);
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
        }, new g3e(this), new g3e(this), bqdVar);
        this.y = n3eVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        n3eVar.N1(new xfe(this) { // from class: m3e
            public final /* synthetic */ z3e b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1e h1eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                z3e z3eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kce kceVar = (kce) obj2;
                        boolean z6 = z3eVar.r;
                        int i3 = z3eVar.e;
                        wp7 w1 = wp7.w1(i3);
                        long j8 = z3eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = wp7.w1(i3).b2(Long.valueOf(j8));
                        h1e h1eVar2 = wp7.w1(i3).m4;
                        ArrayList m = h1eVar2.m(j9);
                        boolean z7 = z3eVar.n;
                        int i4 = t3e.b;
                        zae M = zae.M(t3e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z3eVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kceVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zae) w50.g(1, arrayList)).z |= 8;
                                        }
                                        kceVar.L();
                                        z3 = false;
                                    }
                                    zae M2 = zae.M(t3e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = cm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z3eVar.i0;
                                    if (z7) {
                                        h1eVar = h1eVar2;
                                        j4 = cm3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1eVar = h1eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1eVar2 = h1eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1e h1eVar3 = h1eVar2;
                        if (z3) {
                            kceVar.L();
                        }
                        if (m != null && !m.isEmpty() && !h1eVar3.f(j9) && z3eVar.w) {
                            zae M3 = zae.M(t3e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zae M4 = zae.M(t3e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zae M5 = zae.M(t3e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && xg2.w(15, O0)) || nee.x(b222)) {
                                zae M6 = zae.M(t3e.class);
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
                        long j11 = z3eVar.f;
                        h1e h1eVar4 = wp7.w1(z3eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = cz6.f(((zae) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1eVar4.x(arrayList3, j12);
                        h1eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kce kceVar2 = (kce) obj2;
                        boolean z9 = z3eVar.n;
                        int i9 = z3eVar.e;
                        wp7 w12 = wp7.w1(i9);
                        long j13 = z3eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = wp7.w1(i9).b2(Long.valueOf(j13));
                        h1e h1eVar5 = wp7.w1(i9).m4;
                        ArrayList m2 = h1eVar5.m(j14);
                        boolean z10 = z3eVar.r;
                        if (!z10) {
                            int i10 = x3e.b;
                            zae M7 = zae.M(x3e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z3eVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kceVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kceVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x3e.b;
                                    zae M8 = zae.M(x3e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = cm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z3eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = cm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            kceVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !h1eVar5.f(j14) && z3eVar.w) {
                            int i13 = x3e.b;
                            zae M9 = zae.M(x3e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zae M10 = zae.M(x3e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zae M11 = zae.M(x3e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && xg2.w(15, O02)) || nee.x(user2)) {
                                int i14 = x3e.b;
                                zae M12 = zae.M(x3e.class);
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
        n3eVar.setWillNotDraw(false);
        n3eVar.j3.r = false;
        n3eVar.getContext();
        tj2 tj2Var = new tj2((ViewGroup) n3eVar, (byte) 8);
        n3eVar.i3 = tj2Var;
        n3eVar.setLayoutManager(tj2Var);
        frameLayout.addView(n3eVar, hyg.d(-1, -1.0f, q28.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        n3eVar.l(new o3e(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            y3e y3eVar = new y3e(i, bqdVar, activity);
            this.H = y3eVar;
            y3eVar.c(true, false, this.i0 == 0);
            y3eVar.setOnClickListener(new View.OnClickListener(this) { // from class: k3e
                public final /* synthetic */ z3e b;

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
                    z3e z3eVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = z3eVar.a0;
                            if (!z4 && z3eVar.W && z3eVar.g0 == null && !z3eVar.c0) {
                                if (!z3eVar.d) {
                                    z3eVar.d = true;
                                    z3eVar.o(true);
                                    break;
                                }
                            } else if ((r2 = z3eVar.g0) != null) {
                                z3eVar.a(z3);
                                break;
                            } else {
                                z3eVar.a(z3);
                            }
                            break;
                        case 1:
                            p3e p3eVar = z3eVar.N;
                            p3eVar.I1(false);
                            n3e n3eVar2 = z3eVar.y;
                            n3eVar2.I1(false);
                            z3eVar.Q.a(false, true);
                            an.a4(p3eVar);
                            an.a4(n3eVar2);
                            break;
                        default:
                            z3eVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(y3eVar, hyg.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        p3e p3eVar = new p3e(activity, i, new xfe(this) { // from class: m3e
            public final /* synthetic */ z3e b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1e h1eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                z3e z3eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kce kceVar = (kce) obj2;
                        boolean z6 = z3eVar.r;
                        int i3 = z3eVar.e;
                        wp7 w1 = wp7.w1(i3);
                        long j8 = z3eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = wp7.w1(i3).b2(Long.valueOf(j8));
                        h1e h1eVar2 = wp7.w1(i3).m4;
                        ArrayList m = h1eVar2.m(j9);
                        boolean z7 = z3eVar.n;
                        int i4 = t3e.b;
                        zae M = zae.M(t3e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z3eVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kceVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zae) w50.g(1, arrayList)).z |= 8;
                                        }
                                        kceVar.L();
                                        z3 = false;
                                    }
                                    zae M2 = zae.M(t3e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = cm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z3eVar.i0;
                                    if (z7) {
                                        h1eVar = h1eVar2;
                                        j4 = cm3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1eVar = h1eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1eVar2 = h1eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1e h1eVar3 = h1eVar2;
                        if (z3) {
                            kceVar.L();
                        }
                        if (m != null && !m.isEmpty() && !h1eVar3.f(j9) && z3eVar.w) {
                            zae M3 = zae.M(t3e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zae M4 = zae.M(t3e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zae M5 = zae.M(t3e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && xg2.w(15, O0)) || nee.x(b222)) {
                                zae M6 = zae.M(t3e.class);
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
                        long j11 = z3eVar.f;
                        h1e h1eVar4 = wp7.w1(z3eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = cz6.f(((zae) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1eVar4.x(arrayList3, j12);
                        h1eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kce kceVar2 = (kce) obj2;
                        boolean z9 = z3eVar.n;
                        int i9 = z3eVar.e;
                        wp7 w12 = wp7.w1(i9);
                        long j13 = z3eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = wp7.w1(i9).b2(Long.valueOf(j13));
                        h1e h1eVar5 = wp7.w1(i9).m4;
                        ArrayList m2 = h1eVar5.m(j14);
                        boolean z10 = z3eVar.r;
                        if (!z10) {
                            int i10 = x3e.b;
                            zae M7 = zae.M(x3e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z3eVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kceVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kceVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x3e.b;
                                    zae M8 = zae.M(x3e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = cm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z3eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = cm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            kceVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !h1eVar5.f(j14) && z3eVar.w) {
                            int i13 = x3e.b;
                            zae M9 = zae.M(x3e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zae M10 = zae.M(x3e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zae M11 = zae.M(x3e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && xg2.w(15, O02)) || nee.x(user2)) {
                                int i14 = x3e.b;
                                zae M12 = zae.M(x3e.class);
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
        }, new g3e(this), new g3e(this), bqdVar);
        this.N = p3eVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        p3eVar.N1(new xfe(this) { // from class: m3e
            public final /* synthetic */ z3e b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1e h1eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                z3e z3eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kce kceVar = (kce) obj2;
                        boolean z6 = z3eVar.r;
                        int i3 = z3eVar.e;
                        wp7 w1 = wp7.w1(i3);
                        long j8 = z3eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = wp7.w1(i3).b2(Long.valueOf(j8));
                        h1e h1eVar2 = wp7.w1(i3).m4;
                        ArrayList m = h1eVar2.m(j9);
                        boolean z7 = z3eVar.n;
                        int i4 = t3e.b;
                        zae M = zae.M(t3e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(z3eVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kceVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zae) w50.g(1, arrayList)).z |= 8;
                                        }
                                        kceVar.L();
                                        z3 = false;
                                    }
                                    zae M2 = zae.M(t3e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = cm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z3eVar.i0;
                                    if (z7) {
                                        h1eVar = h1eVar2;
                                        j4 = cm3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1eVar = h1eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1eVar2 = h1eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1e h1eVar3 = h1eVar2;
                        if (z3) {
                            kceVar.L();
                        }
                        if (m != null && !m.isEmpty() && !h1eVar3.f(j9) && z3eVar.w) {
                            zae M3 = zae.M(t3e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zae M4 = zae.M(t3e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zae M5 = zae.M(t3e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && xg2.w(15, O0)) || nee.x(b222)) {
                                zae M6 = zae.M(t3e.class);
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
                        long j11 = z3eVar.f;
                        h1e h1eVar4 = wp7.w1(z3eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = cz6.f(((zae) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1eVar4.x(arrayList3, j12);
                        h1eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kce kceVar2 = (kce) obj2;
                        boolean z9 = z3eVar.n;
                        int i9 = z3eVar.e;
                        wp7 w12 = wp7.w1(i9);
                        long j13 = z3eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = wp7.w1(i9).b2(Long.valueOf(j13));
                        h1e h1eVar5 = wp7.w1(i9).m4;
                        ArrayList m2 = h1eVar5.m(j14);
                        boolean z10 = z3eVar.r;
                        if (!z10) {
                            int i10 = x3e.b;
                            zae M7 = zae.M(x3e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(z3eVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (z3eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kceVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kceVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = x3e.b;
                                    zae M8 = zae.M(x3e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = cm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z3eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = cm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            kceVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !h1eVar5.f(j14) && z3eVar.w) {
                            int i13 = x3e.b;
                            zae M9 = zae.M(x3e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zae M10 = zae.M(x3e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zae M11 = zae.M(x3e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && xg2.w(15, O02)) || nee.x(user2)) {
                                int i14 = x3e.b;
                                zae M12 = zae.M(x3e.class);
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
        p3eVar.j3.r = false;
        p3eVar.setClipToPadding(false);
        p3eVar.setClipChildren(false);
        viewGroup2.addView(p3eVar, hyg.d(-1, -1.0f, q28.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        p3eVar.l(new o3e(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: k3e
            public final /* synthetic */ z3e b;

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
                z3e z3eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z3eVar.a0;
                        if (!z4 && z3eVar.W && z3eVar.g0 == null && !z3eVar.c0) {
                            if (!z3eVar.d) {
                                z3eVar.d = true;
                                z3eVar.o(true);
                                break;
                            }
                        } else if ((r2 = z3eVar.g0) != null) {
                            z3eVar.a(z3);
                            break;
                        } else {
                            z3eVar.a(z3);
                        }
                        break;
                    case 1:
                        p3e p3eVar2 = z3eVar.N;
                        p3eVar2.I1(false);
                        n3e n3eVar2 = z3eVar.y;
                        n3eVar2.I1(false);
                        z3eVar.Q.a(false, true);
                        an.a4(p3eVar2);
                        an.a4(n3eVar2);
                        break;
                    default:
                        z3eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: k3e
            public final /* synthetic */ z3e b;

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
                z3e z3eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z3eVar.a0;
                        if (!z4 && z3eVar.W && z3eVar.g0 == null && !z3eVar.c0) {
                            if (!z3eVar.d) {
                                z3eVar.d = true;
                                z3eVar.o(true);
                                break;
                            }
                        } else if ((r2 = z3eVar.g0) != null) {
                            z3eVar.a(z3);
                            break;
                        } else {
                            z3eVar.a(z3);
                        }
                        break;
                    case 1:
                        p3e p3eVar2 = z3eVar.N;
                        p3eVar2.I1(false);
                        n3e n3eVar2 = z3eVar.y;
                        n3eVar2.I1(false);
                        z3eVar.Q.a(false, true);
                        an.a4(p3eVar2);
                        an.a4(n3eVar2);
                        break;
                    default:
                        z3eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, hyg.e(44, 36, 51));
        viewGroup2.addView(g2, hyg.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: k3e
            public final /* synthetic */ z3e b;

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
                z3e z3eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z3eVar.a0;
                        if (!z4 && z3eVar.W && z3eVar.g0 == null && !z3eVar.c0) {
                            if (!z3eVar.d) {
                                z3eVar.d = true;
                                z3eVar.o(true);
                                break;
                            }
                        } else if ((r2 = z3eVar.g0) != null) {
                            z3eVar.a(z3);
                            break;
                        } else {
                            z3eVar.a(z3);
                        }
                        break;
                    case 1:
                        p3e p3eVar2 = z3eVar.N;
                        p3eVar2.I1(false);
                        n3e n3eVar2 = z3eVar.y;
                        n3eVar2.I1(false);
                        z3eVar.Q.a(false, true);
                        an.a4(p3eVar2);
                        an.a4(n3eVar2);
                        break;
                    default:
                        z3eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: k3e
            public final /* synthetic */ z3e b;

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
                z3e z3eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = z3eVar.a0;
                        if (!z4 && z3eVar.W && z3eVar.g0 == null && !z3eVar.c0) {
                            if (!z3eVar.d) {
                                z3eVar.d = true;
                                z3eVar.o(true);
                                break;
                            }
                        } else if ((r2 = z3eVar.g0) != null) {
                            z3eVar.a(z3);
                            break;
                        } else {
                            z3eVar.a(z3);
                        }
                        break;
                    case 1:
                        p3e p3eVar2 = z3eVar.N;
                        p3eVar2.I1(false);
                        n3e n3eVar2 = z3eVar.y;
                        n3eVar2.I1(false);
                        z3eVar.Q.a(false, true);
                        an.a4(p3eVar2);
                        an.a4(n3eVar2);
                        break;
                    default:
                        z3eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, hyg.e(44, 36, 51));
        viewGroup2.addView(g4, hyg.e(64, 48, 51));
        wp7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = wp7.w1(i).d4;
        if (z && cz6.x("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && cz6.x("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        y4h.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = q28.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = wp7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            q28.f(i2).n(this, i);
            q28.f(i2).n(this, 2);
            return;
        }
        q28.f(i2).b(this, i);
        q28.f(i2).b(this, 2);
        h1e h1eVar = wp7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = h1eVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        h1eVar.z(j3, true);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        ofFloat.addUpdateListener(new zqb(this, (byte) 16));
        this.h0.addListener(new tya((byte) 7, this, z));
        this.h0.setInterpolator(xe2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t6));
    }

    public final void b() {
        int i = fqd.t6;
        bqd bqdVar = this.h;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.xi, bqdVar);
        int f = fr2.f(1.0f - this.b0, u0, u02);
        int f2 = fr2.f(this.b0, u0, u02);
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
        ArrayList m = wp7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = wp7.A5;
            if ((intValue & 512) > 0) {
                wp7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + an.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + an.M(50.0f)));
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
        bp0 bp0Var = this.Q;
        float f = bp0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView.setScaleY(an.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(an.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - bp0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(an.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(an.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    @Override // zf4
    public final void e0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            wp7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void f() {
        float V1 = an.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - an.M(50.0f)) - this.T) + an.Y1(h(v3e.c), an.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + an.Y1(h(v3e.a), -an.M(43.0f), 0));
        }
    }

    public v3e getCurrentTabsPosition() {
        return this.a0 ? v3e.b : this.W ? v3e.c : v3e.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(v3e v3eVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (v3eVar == v3e.b) {
            return this.b0 * f;
        }
        if ((v3eVar != v3e.a || this.W) && !(v3eVar == v3e.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                n3e n3eVar = this.y;
                if (i >= n3eVar.getChildCount()) {
                    break;
                }
                zae G = n3eVar.j3.G(RecyclerView.U(n3eVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                p3e p3eVar = this.N;
                if (i2 >= p3eVar.getChildCount()) {
                    break;
                }
                zae G2 = p3eVar.j3.G(RecyclerView.U(p3eVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        h1e h1eVar = wp7.w1(this.e).m4;
        long j = this.f;
        if (h1eVar.f(-j)) {
            return;
        }
        h1eVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            xfe xfeVar = this.m0;
            if (xfeVar != null) {
                xfeVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        xfe xfeVar2 = this.k0;
        if (xfeVar2 != null) {
            xfeVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        qx1 qx1Var;
        TLRPC.Chat chat;
        final z3e z3eVar;
        z3e z3eVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final z3e z3eVar3;
        final w66 w66Var;
        String M02;
        int i4;
        int i5 = this.e;
        final wp7 w1 = wp7.w1(i5);
        long j = this.f;
        TLRPC.Chat O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        TLRPC.User b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        qx1 qx1Var2 = this.s;
        final w66 L = w66.L(qx1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (xg2.p0(O0)) {
            long n = cm3.n(tL_forumTopic.from_id);
            if (n == 0 || !xg2.A(i5, O0, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = O0;
            w66Var = L;
            w66Var.b(R.drawable.msg_clear, oo6.M0(2131752012, null), new oh9((Object) this, (Object) w66Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (xg2.p0(chat2) && xg2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat O02 = wp7.w1(i5).O0(Long.valueOf(j2));
            TLRPC.User b22 = wp7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && xg2.w(2, O02)) {
                w66Var.b(R.drawable.msg_remove, oo6.M0(2131753680, null), null, false);
                c8 B = w66Var.B();
                B.setVisibility(8);
                wp7 w12 = wp7.w1(i5);
                z46 z46Var = new z46(this, B, w66Var, j2, b22, O02, (byte) 3);
                w66Var = w66Var;
                w12.M0(O02, b22, z46Var);
            }
            z3eVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = O0;
            if (xg2.y(15, chat3) || nee.x(b2)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = oo6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                qx1Var = qx1Var2;
                chat = chat3;
                z3eVar = this;
                L.b(i6, M03, new Runnable(z3eVar) { // from class: i3e
                    public final /* synthetic */ z3e b;

                    {
                        this.b = z3eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        w66 w66Var2 = L;
                        z3e z3eVar4 = this.b;
                        switch (b5) {
                            case 0:
                                w66Var2.v();
                                w1.m4.u(-z3eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, z3eVar4.s);
                                break;
                            default:
                                w66Var2.v();
                                long j4 = z3eVar4.f;
                                long j5 = tL_forumTopic3.id;
                                wp7 wp7Var = w1;
                                wp7Var.B3(j4, j5);
                                long j6 = z3eVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                wp7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                ms7.b0(z3eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, oo6.M0(2131750628, null), new h3e(z3eVar, b), false);
                }
            } else {
                z3eVar = this;
                qx1Var = qx1Var2;
                chat = chat3;
            }
            if (xg2.y(15, chat) || nee.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, oo6.M0(2131751139, null), new Runnable(z3eVar) { // from class: j3e
                    public final /* synthetic */ z3e b;

                    {
                        this.b = z3eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        z3e z3eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        w66 w66Var2 = L;
                        switch (b5) {
                            case 0:
                                w66Var2.v();
                                z3eVar4.s.presentFragment(n0e.n0(-z3eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                w66Var2.v();
                                wp7.w1(z3eVar4.e).m4.A(tL_forumTopic3.id, -z3eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                w66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                z3e z3eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z3eVar5.getContext());
                                String J0 = oo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = z3eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = oo6.a0(null, null, 2131751421, wp7.w1(z3eVar5.e).m4.g(-z3eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = oo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new kr1(z3eVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), new mvd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = oo6.M0(2131748320, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(z3eVar) { // from class: i3e
                    public final /* synthetic */ z3e b;

                    {
                        this.b = z3eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        w66 w66Var2 = L;
                        z3e z3eVar4 = this.b;
                        switch (b52) {
                            case 0:
                                w66Var2.v();
                                w1.m4.u(-z3eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, z3eVar4.s);
                                break;
                            default:
                                w66Var2.v();
                                long j4 = z3eVar4.f;
                                long j5 = tL_forumTopic3.id;
                                wp7 wp7Var = w1;
                                wp7Var.B3(j4, j5);
                                long j6 = z3eVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                wp7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                ms7.b0(z3eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                z3eVar2 = z3eVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                z3eVar2 = z3eVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = qx1Var.getCurrentAccount();
            bqd resourceProvider = qx1Var.getResourceProvider();
            long j5 = z3eVar2.f;
            hg2 hg2Var = new hg2(L, currentAccount, j5, j4, qx1Var, resourceProvider);
            w66 M = L.M();
            M.b(R.drawable.msg_arrow_back, oo6.M0(2131753710, null), new rq1(L, b3), false);
            qx1 qx1Var3 = qx1Var;
            M.b(R.drawable.msg_tone_on, oo6.M0(2131744802, null), new sm7(L, currentAccount, j5, j4, M, qx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, oo6.M0(2131747942, null), new z17((Object) L, (Object) resourceProvider, currentAccount, (Object) hg2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, oo6.M0(2131747482, null), new z45((Object) L, j5, j4, (Object) qx1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new ig2(L, currentAccount, j5, j4, qx1Var3, resourceProvider), false);
            new jg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(z3eVar2.f, tL_forumTopic2.id, null)) {
                M0 = oo6.M0(2131743298, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = oo6.M0(2131747948, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            z3eVar3 = this;
            w66Var = L;
            w66Var.b(i7, M0, new qeb(z3eVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (xg2.i(i5, chat4, tL_forumTopic) && !nee.w(b2)) {
                if (tL_forumTopic.closed) {
                    M02 = oo6.M0(2131745645, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = oo6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                w66Var.b(i4, M02, new Runnable(z3eVar3) { // from class: j3e
                    public final /* synthetic */ z3e b;

                    {
                        this.b = z3eVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b6;
                        z3e z3eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        w66 w66Var2 = w66Var;
                        switch (b52) {
                            case 0:
                                w66Var2.v();
                                z3eVar4.s.presentFragment(n0e.n0(-z3eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                w66Var2.v();
                                wp7.w1(z3eVar4.e).m4.A(tL_forumTopic3.id, -z3eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                w66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                z3e z3eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z3eVar5.getContext());
                                String J0 = oo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z3eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = oo6.a0(null, null, 2131751421, wp7.w1(z3eVar5.e).m4.g(-z3eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = oo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new kr1(z3eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), new mvd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (xg2.e(i5, chat4, tL_forumTopic)) {
                final byte b7 = 2;
                w66Var.b(R.drawable.msg_delete, oo6.J0(1, "DeleteTopics"), new Runnable(z3eVar3) { // from class: j3e
                    public final /* synthetic */ z3e b;

                    {
                        this.b = z3eVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b7;
                        z3e z3eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        w66 w66Var2 = w66Var;
                        switch (b52) {
                            case 0:
                                w66Var2.v();
                                z3eVar4.s.presentFragment(n0e.n0(-z3eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                w66Var2.v();
                                wp7.w1(z3eVar4.e).m4.A(tL_forumTopic3.id, -z3eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                w66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                z3e z3eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z3eVar5.getContext());
                                String J0 = oo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z3eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = oo6.a0(null, null, 2131751421, wp7.w1(z3eVar5.e).m4.g(-z3eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = oo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new kr1(z3eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), new mvd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof u3e;
        bqd bqdVar = z3eVar3.h;
        if (z2) {
            q3e q3eVar = new q3e();
            Paint paint = new Paint((int) r15);
            q3eVar.a = paint;
            q3eVar.b = new RectF();
            paint.setColor(fqd.u0(fqd.A8, bqdVar));
            w66Var.Z(q3eVar);
            w66Var.d0(an.M(16.0f), 0.0f);
        } else if (z) {
            w66Var.Z(fqd.Z(an.M(16.0f), fqd.u0(fqd.X5, bqdVar)));
            w66Var.Y(5);
        } else {
            int M2 = an.M(5.0f);
            int M3 = an.M(5.0f);
            int u0 = fqd.u0(fqd.X5, bqdVar);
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
            w66Var.Z(shapeDrawable);
        }
        w66Var.c0();
        return r15;
    }

    public final void m() {
        ur1 ur1Var = this.V;
        if (ur1Var != null) {
            ur1Var.run();
        }
        f();
        float h = h(v3e.b);
        float Y1 = an.Y1(h, -an.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = fqd.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        bqd bqdVar = this.h;
        hrd.s(imageView, i, bqdVar, mode);
        hrd.s(this.J, i, bqdVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        n3e n3eVar = this.y;
        boolean canScrollHorizontally = n3eVar.canScrollHorizontally(-1);
        n3eVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            n3eVar.B0(0);
        }
        p3e p3eVar = this.N;
        boolean canScrollVertically = p3eVar.canScrollVertically(-1);
        p3eVar.j3.O(true);
        if (!canScrollVertically) {
            p3eVar.B0(0);
        }
        an.h3(new h3e(this, b));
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
        n3e n3eVar = this.y;
        n3eVar.j3.O(true);
        n3eVar.invalidate();
        this.N.j3.O(true);
        y3e y3eVar = this.H;
        if (y3eVar != null) {
            y3eVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(xfe xfeVar) {
        this.m0 = xfeVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(xfe xfeVar) {
        this.k0 = xfeVar;
    }

    public void setSideMenuBackgroundDrawable(eo0 eo0Var) {
        this.R = eo0Var;
        eo0Var.s(an.M(16.0f));
        this.R.r(an.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(eo0 eo0Var) {
        this.S = eo0Var;
        eo0Var.s(an.M(18.0f));
        this.S.r(an.M(7.0f));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
