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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ykc extends FrameLayout implements r28, fg4, w6c {
    public final xkc H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final okc N;
    public long O;
    public long P;
    public final ep0 Q;
    public ho0 R;
    public ho0 S;
    public float T;
    public float U;
    public zr1 V;
    public boolean W;
    public final ep0 a;
    public boolean a0;
    public final ep0 b;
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
    public final z6c h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public vwc k0;
    public Runnable l0;
    public vwc m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final wx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final mkc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [lkc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [lkc] */
    public ykc(Activity activity, wx1 wx1Var, int i, long j, boolean z, z6c z6cVar) {
        super(activity);
        ViewGroup viewGroup;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, true);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.Q = new ep0(0, new fkc(this), k93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = wx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = z6cVar;
        long j2 = -j;
        this.n = fh2.p0(cq7.w1(i).O0(Long.valueOf(j2)));
        boolean x = lvc.x(cq7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !jz6.x("topics_end_reached_", j2, yuc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, eff.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, eff.d(64, -1.0f, v28.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        mkc mkcVar = new mkc(this, activity, i, new vwc(this) { // from class: lkc
            public final /* synthetic */ ykc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                gic gicVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                ykc ykcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z6 = ykcVar.r;
                        int i3 = ykcVar.e;
                        cq7 w1 = cq7.w1(i3);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b22 = cq7.w1(i3).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i3).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z7 = ykcVar.n;
                        int i4 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jtcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yrc) y50.g(1, arrayList)).z |= 8;
                                        }
                                        jtcVar.L();
                                        z3 = false;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z7) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        gic gicVar3 = gicVar2;
                        if (z3) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b22)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jz6.f(((yrc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z9 = ykcVar.n;
                        int i9 = ykcVar.e;
                        cq7 w12 = cq7.w1(i9);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = cq7.w1(i9).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i9).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z10 = ykcVar.r;
                        if (!z10) {
                            int i10 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jtcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jtcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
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
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i13 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i14 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        }, new fkc(this), new fkc(this), z6cVar);
        this.y = mkcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        mkcVar.N1(new vwc(this) { // from class: lkc
            public final /* synthetic */ ykc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                gic gicVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                ykc ykcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z6 = ykcVar.r;
                        int i3 = ykcVar.e;
                        cq7 w1 = cq7.w1(i3);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = cq7.w1(i3).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i3).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z7 = ykcVar.n;
                        int i4 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jtcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yrc) y50.g(1, arrayList)).z |= 8;
                                        }
                                        jtcVar.L();
                                        z3 = false;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z7) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        gic gicVar3 = gicVar2;
                        if (z3) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b222)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jz6.f(((yrc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z9 = ykcVar.n;
                        int i9 = ykcVar.e;
                        cq7 w12 = cq7.w1(i9);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = cq7.w1(i9).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i9).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z10 = ykcVar.r;
                        if (!z10) {
                            int i10 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jtcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jtcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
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
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i13 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i14 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        mkcVar.setWillNotDraw(false);
        mkcVar.j3.r = false;
        mkcVar.getContext();
        bk2 bk2Var = new bk2((ViewGroup) mkcVar, (byte) 8);
        mkcVar.i3 = bk2Var;
        mkcVar.setLayoutManager(bk2Var);
        frameLayout.addView(mkcVar, eff.d(-1, -1.0f, v28.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        mkcVar.l(new nkc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            xkc xkcVar = new xkc(i, z6cVar, activity);
            this.H = xkcVar;
            xkcVar.c(true, false, this.i0 == 0);
            xkcVar.setOnClickListener(new View.OnClickListener(this) { // from class: jkc
                public final /* synthetic */ ykc b;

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
                    ykc ykcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = ykcVar.a0;
                            if (!z4 && ykcVar.W && ykcVar.g0 == null && !ykcVar.c0) {
                                if (!ykcVar.d) {
                                    ykcVar.d = true;
                                    ykcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = ykcVar.g0) != null) {
                                ykcVar.a(z3);
                                break;
                            } else {
                                ykcVar.a(z3);
                            }
                            break;
                        case 1:
                            okc okcVar = ykcVar.N;
                            okcVar.I1(false);
                            mkc mkcVar2 = ykcVar.y;
                            mkcVar2.I1(false);
                            ykcVar.Q.a(false, true);
                            cn.Z3(okcVar);
                            cn.Z3(mkcVar2);
                            break;
                        default:
                            ykcVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(xkcVar, eff.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        okc okcVar = new okc(activity, i, new vwc(this) { // from class: lkc
            public final /* synthetic */ ykc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                gic gicVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                ykc ykcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z6 = ykcVar.r;
                        int i3 = ykcVar.e;
                        cq7 w1 = cq7.w1(i3);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = cq7.w1(i3).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i3).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z7 = ykcVar.n;
                        int i4 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jtcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yrc) y50.g(1, arrayList)).z |= 8;
                                        }
                                        jtcVar.L();
                                        z3 = false;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z7) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        gic gicVar3 = gicVar2;
                        if (z3) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b222)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jz6.f(((yrc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z9 = ykcVar.n;
                        int i9 = ykcVar.e;
                        cq7 w12 = cq7.w1(i9);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = cq7.w1(i9).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i9).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z10 = ykcVar.r;
                        if (!z10) {
                            int i10 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jtcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jtcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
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
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i13 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i14 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        }, new fkc(this), new fkc(this), z6cVar);
        this.N = okcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        okcVar.N1(new vwc(this) { // from class: lkc
            public final /* synthetic */ ykc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                gic gicVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                ykc ykcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z6 = ykcVar.r;
                        int i3 = ykcVar.e;
                        cq7 w1 = cq7.w1(i3);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = cq7.w1(i3).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i3).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z7 = ykcVar.n;
                        int i4 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jtcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yrc) y50.g(1, arrayList)).z |= 8;
                                        }
                                        jtcVar.L();
                                        z3 = false;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z7) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        gic gicVar3 = gicVar2;
                        if (z3) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b222)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jz6.f(((yrc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z9 = ykcVar.n;
                        int i9 = ykcVar.e;
                        cq7 w12 = cq7.w1(i9);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = cq7.w1(i9).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i9).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z10 = ykcVar.r;
                        if (!z10) {
                            int i10 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ykcVar.i0 == 0);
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
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jtcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jtcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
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
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i13 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i14 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        okcVar.j3.r = false;
        okcVar.setClipToPadding(false);
        okcVar.setClipChildren(false);
        viewGroup2.addView(okcVar, eff.d(-1, -1.0f, v28.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        okcVar.l(new nkc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: jkc
            public final /* synthetic */ ykc b;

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
                ykc ykcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ykcVar.a0;
                        if (!z4 && ykcVar.W && ykcVar.g0 == null && !ykcVar.c0) {
                            if (!ykcVar.d) {
                                ykcVar.d = true;
                                ykcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ykcVar.g0) != null) {
                            ykcVar.a(z3);
                            break;
                        } else {
                            ykcVar.a(z3);
                        }
                        break;
                    case 1:
                        okc okcVar2 = ykcVar.N;
                        okcVar2.I1(false);
                        mkc mkcVar2 = ykcVar.y;
                        mkcVar2.I1(false);
                        ykcVar.Q.a(false, true);
                        cn.Z3(okcVar2);
                        cn.Z3(mkcVar2);
                        break;
                    default:
                        ykcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: jkc
            public final /* synthetic */ ykc b;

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
                ykc ykcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ykcVar.a0;
                        if (!z4 && ykcVar.W && ykcVar.g0 == null && !ykcVar.c0) {
                            if (!ykcVar.d) {
                                ykcVar.d = true;
                                ykcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ykcVar.g0) != null) {
                            ykcVar.a(z3);
                            break;
                        } else {
                            ykcVar.a(z3);
                        }
                        break;
                    case 1:
                        okc okcVar2 = ykcVar.N;
                        okcVar2.I1(false);
                        mkc mkcVar2 = ykcVar.y;
                        mkcVar2.I1(false);
                        ykcVar.Q.a(false, true);
                        cn.Z3(okcVar2);
                        cn.Z3(mkcVar2);
                        break;
                    default:
                        ykcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, eff.e(44, 36, 51));
        viewGroup2.addView(g2, eff.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: jkc
            public final /* synthetic */ ykc b;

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
                ykc ykcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ykcVar.a0;
                        if (!z4 && ykcVar.W && ykcVar.g0 == null && !ykcVar.c0) {
                            if (!ykcVar.d) {
                                ykcVar.d = true;
                                ykcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ykcVar.g0) != null) {
                            ykcVar.a(z3);
                            break;
                        } else {
                            ykcVar.a(z3);
                        }
                        break;
                    case 1:
                        okc okcVar2 = ykcVar.N;
                        okcVar2.I1(false);
                        mkc mkcVar2 = ykcVar.y;
                        mkcVar2.I1(false);
                        ykcVar.Q.a(false, true);
                        cn.Z3(okcVar2);
                        cn.Z3(mkcVar2);
                        break;
                    default:
                        ykcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: jkc
            public final /* synthetic */ ykc b;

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
                ykc ykcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ykcVar.a0;
                        if (!z4 && ykcVar.W && ykcVar.g0 == null && !ykcVar.c0) {
                            if (!ykcVar.d) {
                                ykcVar.d = true;
                                ykcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ykcVar.g0) != null) {
                            ykcVar.a(z3);
                            break;
                        } else {
                            ykcVar.a(z3);
                        }
                        break;
                    case 1:
                        okc okcVar2 = ykcVar.N;
                        okcVar2.I1(false);
                        mkc mkcVar2 = ykcVar.y;
                        mkcVar2.I1(false);
                        ykcVar.Q.a(false, true);
                        cn.Z3(okcVar2);
                        cn.Z3(mkcVar2);
                        break;
                    default:
                        ykcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, eff.e(44, 36, 51));
        viewGroup2.addView(g4, eff.e(64, 48, 51));
        cq7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = cq7.w1(i).d4;
        if (z && jz6.x("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && jz6.x("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        slf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = v28.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = cq7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            v28.f(i2).n(this, i);
            v28.f(i2).n(this, 2);
            return;
        }
        v28.f(i2).b(this, i);
        v28.f(i2).b(this, 2);
        gic gicVar = cq7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = gicVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        gicVar.z(j3, true);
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
        ofFloat.addUpdateListener(new grb(this, (byte) 16));
        this.h0.addListener(new kta((byte) 8, this, z));
        this.h0.setInterpolator(ff2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
    }

    public final void b() {
        int i = d7c.t6;
        z6c z6cVar = this.h;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.xi, z6cVar);
        int f = mr2.f(1.0f - this.b0, u0, u02);
        int f2 = mr2.f(this.b0, u0, u02);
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
        ArrayList m = cq7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = cq7.A5;
            if ((intValue & 512) > 0) {
                cq7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + cn.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + cn.M(50.0f)));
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
        ep0 ep0Var = this.Q;
        float f = ep0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView.setScaleY(cn.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(cn.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - ep0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(cn.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(cn.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float V1 = cn.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - cn.M(50.0f)) - this.T) + cn.Y1(h(ukc.c), cn.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + cn.Y1(h(ukc.a), -cn.M(43.0f), 0));
        }
    }

    public ukc getCurrentTabsPosition() {
        return this.a0 ? ukc.b : this.W ? ukc.c : ukc.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(ukc ukcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (ukcVar == ukc.b) {
            return this.b0 * f;
        }
        if ((ukcVar != ukc.a || this.W) && !(ukcVar == ukc.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                mkc mkcVar = this.y;
                if (i >= mkcVar.getChildCount()) {
                    break;
                }
                yrc G = mkcVar.j3.G(RecyclerView.U(mkcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                okc okcVar = this.N;
                if (i2 >= okcVar.getChildCount()) {
                    break;
                }
                yrc G2 = okcVar.j3.G(RecyclerView.U(okcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        gic gicVar = cq7.w1(this.e).m4;
        long j = this.f;
        if (gicVar.f(-j)) {
            return;
        }
        gicVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            vwc vwcVar = this.m0;
            if (vwcVar != null) {
                vwcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        vwc vwcVar2 = this.k0;
        if (vwcVar2 != null) {
            vwcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        wx1 wx1Var;
        TLRPC.Chat chat;
        final ykc ykcVar;
        ykc ykcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final ykc ykcVar3;
        final d76 d76Var;
        String M02;
        int i4;
        int i5 = this.e;
        final cq7 w1 = cq7.w1(i5);
        long j = this.f;
        TLRPC.Chat O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        TLRPC.User b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        wx1 wx1Var2 = this.s;
        final d76 L = d76.L(wx1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (fh2.p0(O0)) {
            long n = im3.n(tL_forumTopic.from_id);
            if (n == 0 || !fh2.A(i5, O0, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = O0;
            d76Var = L;
            d76Var.b(R.drawable.msg_clear, uo6.M0(2131752012, null), new th9((Object) this, (Object) d76Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (fh2.p0(chat2) && fh2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat O02 = cq7.w1(i5).O0(Long.valueOf(j2));
            TLRPC.User b22 = cq7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && fh2.w(2, O02)) {
                d76Var.b(R.drawable.msg_remove, uo6.M0(2131753680, null), null, false);
                c8 B = d76Var.B();
                B.setVisibility(8);
                cq7 w12 = cq7.w1(i5);
                g56 g56Var = new g56(this, B, d76Var, j2, b22, O02, (byte) 3);
                d76Var = d76Var;
                w12.M0(O02, b22, g56Var);
            }
            ykcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = O0;
            if (fh2.y(15, chat3) || lvc.x(b2)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = uo6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                wx1Var = wx1Var2;
                chat = chat3;
                ykcVar = this;
                L.b(i6, M03, new Runnable(ykcVar) { // from class: hkc
                    public final /* synthetic */ ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var2 = L;
                        ykc ykcVar4 = this.b;
                        switch (b5) {
                            case 0:
                                d76Var2.v();
                                w1.m4.u(-ykcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ykcVar4.s);
                                break;
                            default:
                                d76Var2.v();
                                long j4 = ykcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                cq7 cq7Var = w1;
                                cq7Var.B3(j4, j5);
                                long j6 = ykcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                cq7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                qs7.a0(ykcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, uo6.M0(2131750628, null), new gkc(ykcVar, b), false);
                }
            } else {
                ykcVar = this;
                wx1Var = wx1Var2;
                chat = chat3;
            }
            if (fh2.y(15, chat) || lvc.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, uo6.M0(2131751139, null), new Runnable(ykcVar) { // from class: ikc
                    public final /* synthetic */ ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var2 = L;
                        switch (b5) {
                            case 0:
                                d76Var2.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                d76Var2.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                d76Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = uo6.M0(2131748320, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(ykcVar) { // from class: hkc
                    public final /* synthetic */ ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var2 = L;
                        ykc ykcVar4 = this.b;
                        switch (b52) {
                            case 0:
                                d76Var2.v();
                                w1.m4.u(-ykcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ykcVar4.s);
                                break;
                            default:
                                d76Var2.v();
                                long j4 = ykcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                cq7 cq7Var = w1;
                                cq7Var.B3(j4, j5);
                                long j6 = ykcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                cq7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                qs7.a0(ykcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                ykcVar2 = ykcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                ykcVar2 = ykcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = wx1Var.getCurrentAccount();
            z6c resourceProvider = wx1Var.getResourceProvider();
            long j5 = ykcVar2.f;
            pg2 pg2Var = new pg2(L, currentAccount, j5, j4, wx1Var, resourceProvider);
            d76 M = L.M();
            M.b(R.drawable.msg_arrow_back, uo6.M0(2131753710, null), new wq1(L, b3), false);
            wx1 wx1Var3 = wx1Var;
            M.b(R.drawable.msg_tone_on, uo6.M0(2131744802, null), new hn7(L, currentAccount, j5, j4, M, wx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, uo6.M0(2131747942, null), new g27((Object) L, (Object) resourceProvider, currentAccount, (Object) pg2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, uo6.M0(2131747482, null), new d55((Object) L, j5, j4, (Object) wx1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new qg2(L, currentAccount, j5, j4, wx1Var3, resourceProvider), false);
            new rg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(ykcVar2.f, tL_forumTopic2.id, null)) {
                M0 = uo6.M0(2131743298, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = uo6.M0(2131747948, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            ykcVar3 = this;
            d76Var = L;
            d76Var.b(i7, M0, new web(ykcVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (fh2.i(i5, chat4, tL_forumTopic) && !lvc.w(b2)) {
                if (tL_forumTopic.closed) {
                    M02 = uo6.M0(2131745645, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = uo6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                d76Var.b(i4, M02, new Runnable(ykcVar3) { // from class: ikc
                    public final /* synthetic */ ykc b;

                    {
                        this.b = ykcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b6;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var2 = d76Var;
                        switch (b52) {
                            case 0:
                                d76Var2.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                d76Var2.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                d76Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (fh2.e(i5, chat4, tL_forumTopic)) {
                final byte b7 = 2;
                d76Var.b(R.drawable.msg_delete, uo6.J0(1, "DeleteTopics"), new Runnable(ykcVar3) { // from class: ikc
                    public final /* synthetic */ ykc b;

                    {
                        this.b = ykcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b7;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var2 = d76Var;
                        switch (b52) {
                            case 0:
                                d76Var2.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                d76Var2.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                d76Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof tkc;
        z6c z6cVar = ykcVar3.h;
        if (z2) {
            pkc pkcVar = new pkc();
            Paint paint = new Paint((int) r15);
            pkcVar.a = paint;
            pkcVar.b = new RectF();
            paint.setColor(d7c.u0(d7c.A8, z6cVar));
            d76Var.Z(pkcVar);
            d76Var.d0(cn.M(16.0f), 0.0f);
        } else if (z) {
            d76Var.Z(d7c.Z(cn.M(16.0f), d7c.u0(d7c.X5, z6cVar)));
            d76Var.Y(5);
        } else {
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            int u0 = d7c.u0(d7c.X5, z6cVar);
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
            d76Var.Z(shapeDrawable);
        }
        d76Var.c0();
        return r15;
    }

    public final void m() {
        zr1 zr1Var = this.V;
        if (zr1Var != null) {
            zr1Var.run();
        }
        f();
        float h = h(ukc.b);
        float Y1 = cn.Y1(h, -cn.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = d7c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        z6c z6cVar = this.h;
        f8c.s(imageView, i, z6cVar, mode);
        f8c.s(this.J, i, z6cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        mkc mkcVar = this.y;
        boolean canScrollHorizontally = mkcVar.canScrollHorizontally(-1);
        mkcVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            mkcVar.B0(0);
        }
        okc okcVar = this.N;
        boolean canScrollVertically = okcVar.canScrollVertically(-1);
        okcVar.j3.O(true);
        if (!canScrollVertically) {
            okcVar.B0(0);
        }
        cn.g3(new gkc(this, b));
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
        mkc mkcVar = this.y;
        mkcVar.j3.O(true);
        mkcVar.invalidate();
        this.N.j3.O(true);
        xkc xkcVar = this.H;
        if (xkcVar != null) {
            xkcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(vwc vwcVar) {
        this.m0 = vwcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(vwc vwcVar) {
        this.k0 = vwcVar;
    }

    public void setSideMenuBackgroundDrawable(ho0 ho0Var) {
        this.R = ho0Var;
        ho0Var.s(cn.M(16.0f));
        this.R.r(cn.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(ho0 ho0Var) {
        this.S = ho0Var;
        ho0Var.s(cn.M(18.0f));
        this.S.r(cn.M(7.0f));
    }

    @Override // fg4
    public final void u0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            cq7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override // w6c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        m();
    }
}
