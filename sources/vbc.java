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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vbc extends FrameLayout implements qv7, qb4, zxb {
    public final ubc E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final lbc K;
    public long L;
    public long M;
    public final on0 N;
    public rm0 O;
    public rm0 P;
    public float Q;
    public float R;
    public iq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final on0 a;
    public boolean a0;
    public final on0 b;
    public int b0;
    public boolean c;
    public int c0;
    public boolean d;
    public Boolean d0;
    public final int e;
    public ValueAnimator e0;
    public final long f;
    public long f0;
    public boolean g0;
    public final cyb h;
    public vmc h0;
    public Runnable i0;
    public vmc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final jbc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [ibc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ibc] */
    public vbc(Activity activity, gw1 gw1Var, int i, long j, boolean z, cyb cybVar) {
        super(activity);
        ViewGroup viewGroup;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.N = new on0(0, new cbc(this), f73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = cybVar;
        long j2 = -j;
        this.n = bf2.p0(oj7.s1(i).M0(Long.valueOf(j2)));
        boolean x = wlc.x(oj7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !g37.v("topics_end_reached_", j2, ilc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, l3f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, l3f.d(64, -1.0f, uv7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        jbc jbcVar = new jbc(this, activity, i, new vmc(this) { // from class: ibc
            public final /* synthetic */ vbc b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                d9c d9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                vbc vbcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        vjc vjcVar = (vjc) obj2;
                        boolean z6 = vbcVar.r;
                        int i3 = vbcVar.e;
                        oj7 s1 = oj7.s1(i3);
                        long j8 = vbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(j8));
                        d9c d9cVar2 = oj7.s1(i3).j4;
                        ArrayList l = d9cVar2.l(j9);
                        boolean z7 = vbcVar.n;
                        int i4 = pbc.b;
                        kic M = kic.M(pbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(vbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            vjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((kic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        vjcVar.L();
                                        z3 = false;
                                    }
                                    kic M2 = kic.M(pbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = vbcVar.f0;
                                    if (z7) {
                                        d9cVar = d9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        d9cVar = d9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    d9cVar2 = d9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        d9c d9cVar3 = d9cVar2;
                        if (z3) {
                            vjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !d9cVar3.e(j9) && vbcVar.w) {
                            kic M3 = kic.M(pbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            kic M4 = kic.M(pbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            kic M5 = kic.M(pbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || wlc.x(X1)) {
                                kic M6 = kic.M(pbc.class);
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
                        long j11 = vbcVar.f;
                        d9c d9cVar4 = oj7.s1(vbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((kic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        d9cVar4.w(arrayList3, j12);
                        d9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        vjc vjcVar2 = (vjc) obj2;
                        boolean z9 = vbcVar.n;
                        int i9 = vbcVar.e;
                        oj7 s12 = oj7.s1(i9);
                        long j13 = vbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = oj7.s1(i9).X1(Long.valueOf(j13));
                        d9c d9cVar5 = oj7.s1(i9).j4;
                        ArrayList l2 = d9cVar5.l(j14);
                        boolean z10 = vbcVar.r;
                        if (!z10) {
                            int i10 = tbc.b;
                            kic M7 = kic.M(tbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(vbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            vjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        vjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = tbc.b;
                                    kic M8 = kic.M(tbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = vbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            vjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !d9cVar5.e(j14) && vbcVar.w) {
                            int i13 = tbc.b;
                            kic M9 = kic.M(tbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            kic M10 = kic.M(tbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            kic M11 = kic.M(tbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || wlc.x(user2)) {
                                int i14 = tbc.b;
                                kic M12 = kic.M(tbc.class);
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
        }, new cbc(this), new cbc(this), cybVar);
        this.y = jbcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        jbcVar.L1(new vmc(this) { // from class: ibc
            public final /* synthetic */ vbc b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                d9c d9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                vbc vbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        vjc vjcVar = (vjc) obj2;
                        boolean z6 = vbcVar.r;
                        int i3 = vbcVar.e;
                        oj7 s1 = oj7.s1(i3);
                        long j8 = vbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(j8));
                        d9c d9cVar2 = oj7.s1(i3).j4;
                        ArrayList l = d9cVar2.l(j9);
                        boolean z7 = vbcVar.n;
                        int i4 = pbc.b;
                        kic M = kic.M(pbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(vbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            vjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((kic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        vjcVar.L();
                                        z3 = false;
                                    }
                                    kic M2 = kic.M(pbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = vbcVar.f0;
                                    if (z7) {
                                        d9cVar = d9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        d9cVar = d9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    d9cVar2 = d9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        d9c d9cVar3 = d9cVar2;
                        if (z3) {
                            vjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !d9cVar3.e(j9) && vbcVar.w) {
                            kic M3 = kic.M(pbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            kic M4 = kic.M(pbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            kic M5 = kic.M(pbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || wlc.x(X1)) {
                                kic M6 = kic.M(pbc.class);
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
                        long j11 = vbcVar.f;
                        d9c d9cVar4 = oj7.s1(vbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((kic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        d9cVar4.w(arrayList3, j12);
                        d9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        vjc vjcVar2 = (vjc) obj2;
                        boolean z9 = vbcVar.n;
                        int i9 = vbcVar.e;
                        oj7 s12 = oj7.s1(i9);
                        long j13 = vbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = oj7.s1(i9).X1(Long.valueOf(j13));
                        d9c d9cVar5 = oj7.s1(i9).j4;
                        ArrayList l2 = d9cVar5.l(j14);
                        boolean z10 = vbcVar.r;
                        if (!z10) {
                            int i10 = tbc.b;
                            kic M7 = kic.M(tbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(vbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            vjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        vjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = tbc.b;
                                    kic M8 = kic.M(tbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = vbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            vjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !d9cVar5.e(j14) && vbcVar.w) {
                            int i13 = tbc.b;
                            kic M9 = kic.M(tbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            kic M10 = kic.M(tbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            kic M11 = kic.M(tbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || wlc.x(user2)) {
                                int i14 = tbc.b;
                                kic M12 = kic.M(tbc.class);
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
        jbcVar.setWillNotDraw(false);
        jbcVar.h3.r = false;
        jbcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) jbcVar, (byte) 8);
        jbcVar.g3 = wh2Var;
        jbcVar.setLayoutManager(wh2Var);
        frameLayout.addView(jbcVar, l3f.d(-1, -1.0f, uv7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        jbcVar.k(new kbc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            ubc ubcVar = new ubc(i, cybVar, activity);
            this.E = ubcVar;
            ubcVar.c(true, false, this.f0 == 0);
            ubcVar.setOnClickListener(new View.OnClickListener(this) { // from class: gbc
                public final /* synthetic */ vbc b;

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
                    vbc vbcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = vbcVar.U;
                            if (!z4 && vbcVar.T && vbcVar.d0 == null && !vbcVar.W) {
                                if (!vbcVar.d) {
                                    vbcVar.d = true;
                                    vbcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = vbcVar.d0) != null) {
                                vbcVar.a(z3);
                                break;
                            } else {
                                vbcVar.a(z3);
                            }
                            break;
                        case 1:
                            lbc lbcVar = vbcVar.K;
                            lbcVar.G1(false);
                            jbc jbcVar2 = vbcVar.y;
                            jbcVar2.G1(false);
                            vbcVar.N.a(false, true);
                            bm.Y3(lbcVar);
                            bm.Y3(jbcVar2);
                            break;
                        default:
                            vbcVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(ubcVar, l3f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        lbc lbcVar = new lbc(activity, i, new vmc(this) { // from class: ibc
            public final /* synthetic */ vbc b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                d9c d9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                vbc vbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        vjc vjcVar = (vjc) obj2;
                        boolean z6 = vbcVar.r;
                        int i3 = vbcVar.e;
                        oj7 s1 = oj7.s1(i3);
                        long j8 = vbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(j8));
                        d9c d9cVar2 = oj7.s1(i3).j4;
                        ArrayList l = d9cVar2.l(j9);
                        boolean z7 = vbcVar.n;
                        int i4 = pbc.b;
                        kic M = kic.M(pbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(vbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            vjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((kic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        vjcVar.L();
                                        z3 = false;
                                    }
                                    kic M2 = kic.M(pbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = vbcVar.f0;
                                    if (z7) {
                                        d9cVar = d9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        d9cVar = d9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    d9cVar2 = d9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        d9c d9cVar3 = d9cVar2;
                        if (z3) {
                            vjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !d9cVar3.e(j9) && vbcVar.w) {
                            kic M3 = kic.M(pbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            kic M4 = kic.M(pbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            kic M5 = kic.M(pbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || wlc.x(X1)) {
                                kic M6 = kic.M(pbc.class);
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
                        long j11 = vbcVar.f;
                        d9c d9cVar4 = oj7.s1(vbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((kic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        d9cVar4.w(arrayList3, j12);
                        d9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        vjc vjcVar2 = (vjc) obj2;
                        boolean z9 = vbcVar.n;
                        int i9 = vbcVar.e;
                        oj7 s12 = oj7.s1(i9);
                        long j13 = vbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = oj7.s1(i9).X1(Long.valueOf(j13));
                        d9c d9cVar5 = oj7.s1(i9).j4;
                        ArrayList l2 = d9cVar5.l(j14);
                        boolean z10 = vbcVar.r;
                        if (!z10) {
                            int i10 = tbc.b;
                            kic M7 = kic.M(tbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(vbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            vjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        vjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = tbc.b;
                                    kic M8 = kic.M(tbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = vbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            vjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !d9cVar5.e(j14) && vbcVar.w) {
                            int i13 = tbc.b;
                            kic M9 = kic.M(tbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            kic M10 = kic.M(tbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            kic M11 = kic.M(tbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || wlc.x(user2)) {
                                int i14 = tbc.b;
                                kic M12 = kic.M(tbc.class);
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
        }, new cbc(this), new cbc(this), cybVar);
        this.K = lbcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        lbcVar.L1(new vmc(this) { // from class: ibc
            public final /* synthetic */ vbc b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                d9c d9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                vbc vbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        vjc vjcVar = (vjc) obj2;
                        boolean z6 = vbcVar.r;
                        int i3 = vbcVar.e;
                        oj7 s1 = oj7.s1(i3);
                        long j8 = vbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(j8));
                        d9c d9cVar2 = oj7.s1(i3).j4;
                        ArrayList l = d9cVar2.l(j9);
                        boolean z7 = vbcVar.n;
                        int i4 = pbc.b;
                        kic M = kic.M(pbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(vbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            vjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((kic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        vjcVar.L();
                                        z3 = false;
                                    }
                                    kic M2 = kic.M(pbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = vbcVar.f0;
                                    if (z7) {
                                        d9cVar = d9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        d9cVar = d9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    d9cVar2 = d9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        d9c d9cVar3 = d9cVar2;
                        if (z3) {
                            vjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !d9cVar3.e(j9) && vbcVar.w) {
                            kic M3 = kic.M(pbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            kic M4 = kic.M(pbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            kic M5 = kic.M(pbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || wlc.x(X1)) {
                                kic M6 = kic.M(pbc.class);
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
                        long j11 = vbcVar.f;
                        d9c d9cVar4 = oj7.s1(vbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((kic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        d9cVar4.w(arrayList3, j12);
                        d9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        vjc vjcVar2 = (vjc) obj2;
                        boolean z9 = vbcVar.n;
                        int i9 = vbcVar.e;
                        oj7 s12 = oj7.s1(i9);
                        long j13 = vbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = oj7.s1(i9).X1(Long.valueOf(j13));
                        d9c d9cVar5 = oj7.s1(i9).j4;
                        ArrayList l2 = d9cVar5.l(j14);
                        boolean z10 = vbcVar.r;
                        if (!z10) {
                            int i10 = tbc.b;
                            kic M7 = kic.M(tbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(vbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (vbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            vjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        vjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = tbc.b;
                                    kic M8 = kic.M(tbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = vbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            vjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !d9cVar5.e(j14) && vbcVar.w) {
                            int i13 = tbc.b;
                            kic M9 = kic.M(tbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            kic M10 = kic.M(tbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            kic M11 = kic.M(tbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || wlc.x(user2)) {
                                int i14 = tbc.b;
                                kic M12 = kic.M(tbc.class);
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
        lbcVar.h3.r = false;
        lbcVar.setClipToPadding(false);
        lbcVar.setClipChildren(false);
        viewGroup2.addView(lbcVar, l3f.d(-1, -1.0f, uv7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        lbcVar.k(new kbc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: gbc
            public final /* synthetic */ vbc b;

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
                vbc vbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = vbcVar.U;
                        if (!z4 && vbcVar.T && vbcVar.d0 == null && !vbcVar.W) {
                            if (!vbcVar.d) {
                                vbcVar.d = true;
                                vbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = vbcVar.d0) != null) {
                            vbcVar.a(z3);
                            break;
                        } else {
                            vbcVar.a(z3);
                        }
                        break;
                    case 1:
                        lbc lbcVar2 = vbcVar.K;
                        lbcVar2.G1(false);
                        jbc jbcVar2 = vbcVar.y;
                        jbcVar2.G1(false);
                        vbcVar.N.a(false, true);
                        bm.Y3(lbcVar2);
                        bm.Y3(jbcVar2);
                        break;
                    default:
                        vbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: gbc
            public final /* synthetic */ vbc b;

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
                vbc vbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = vbcVar.U;
                        if (!z4 && vbcVar.T && vbcVar.d0 == null && !vbcVar.W) {
                            if (!vbcVar.d) {
                                vbcVar.d = true;
                                vbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = vbcVar.d0) != null) {
                            vbcVar.a(z3);
                            break;
                        } else {
                            vbcVar.a(z3);
                        }
                        break;
                    case 1:
                        lbc lbcVar2 = vbcVar.K;
                        lbcVar2.G1(false);
                        jbc jbcVar2 = vbcVar.y;
                        jbcVar2.G1(false);
                        vbcVar.N.a(false, true);
                        bm.Y3(lbcVar2);
                        bm.Y3(jbcVar2);
                        break;
                    default:
                        vbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, l3f.e(44, 36, 51));
        viewGroup2.addView(g2, l3f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: gbc
            public final /* synthetic */ vbc b;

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
                vbc vbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = vbcVar.U;
                        if (!z4 && vbcVar.T && vbcVar.d0 == null && !vbcVar.W) {
                            if (!vbcVar.d) {
                                vbcVar.d = true;
                                vbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = vbcVar.d0) != null) {
                            vbcVar.a(z3);
                            break;
                        } else {
                            vbcVar.a(z3);
                        }
                        break;
                    case 1:
                        lbc lbcVar2 = vbcVar.K;
                        lbcVar2.G1(false);
                        jbc jbcVar2 = vbcVar.y;
                        jbcVar2.G1(false);
                        vbcVar.N.a(false, true);
                        bm.Y3(lbcVar2);
                        bm.Y3(jbcVar2);
                        break;
                    default:
                        vbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: gbc
            public final /* synthetic */ vbc b;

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
                vbc vbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = vbcVar.U;
                        if (!z4 && vbcVar.T && vbcVar.d0 == null && !vbcVar.W) {
                            if (!vbcVar.d) {
                                vbcVar.d = true;
                                vbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = vbcVar.d0) != null) {
                            vbcVar.a(z3);
                            break;
                        } else {
                            vbcVar.a(z3);
                        }
                        break;
                    case 1:
                        lbc lbcVar2 = vbcVar.K;
                        lbcVar2.G1(false);
                        jbc jbcVar2 = vbcVar.y;
                        jbcVar2.G1(false);
                        vbcVar.N.a(false, true);
                        bm.Y3(lbcVar2);
                        bm.Y3(jbcVar2);
                        break;
                    default:
                        vbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, l3f.e(44, 36, 51));
        viewGroup2.addView(g4, l3f.e(64, 48, 51));
        oj7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = oj7.s1(i).a4;
        if (z && g37.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && g37.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
        this.T = z2;
        g2.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
        o(false);
        g.setImageResource(!this.T ? R.drawable.menu_sidebar_left : R.drawable.menu_sidebar_top);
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
        v9f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = uv7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = oj7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            uv7.f(i2).n(this, i);
            uv7.f(i2).n(this, 2);
            return;
        }
        uv7.f(i2).b(this, i);
        uv7.f(i2).b(this, 2);
        d9c d9cVar = oj7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = d9cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        d9cVar.y(j3, true);
    }

    @Override // qb4
    public final void E(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            oj7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void a(boolean z) {
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.W) {
                this.d0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new yjb(this, (byte) 13));
        this.e0.addListener(new kaa((byte) 9, this, z));
        this.e0.setInterpolator(cd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.t6));
    }

    public final void b() {
        int i = gyb.t6;
        cyb cybVar = this.h;
        int u0 = gyb.u0(i, cybVar);
        int u02 = gyb.u0(gyb.xi, cybVar);
        int f = hp2.f(1.0f - this.V, u0, u02);
        int f2 = hp2.f(this.V, u0, u02);
        boolean z = this.a0;
        this.a0 = true;
        ImageView imageView = this.H;
        if (imageView != null && (!z || f != this.b0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.b0 = f;
        ImageView imageView2 = this.I;
        if (imageView2 != null && (!z || f2 != this.c0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.c0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.J;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.Q + this.R);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        ArrayList l = oj7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = oj7.w5;
            if ((intValue & 512) > 0) {
                oj7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + bm.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + bm.M(50.0f)));
            this.P.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.J) {
            canvas.clipPath(this.O.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.P.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        on0 on0Var = this.N;
        float f = on0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.U1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.U1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - on0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.U1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.U1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float U1 = bm.U1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(rbc.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.X1(h(rbc.a), -bm.M(43.0f), 0));
        }
    }

    public rbc getCurrentTabsPosition() {
        return this.U ? rbc.b : this.T ? rbc.c : rbc.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(rbc rbcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (rbcVar == rbc.b) {
            return this.V * f;
        }
        if ((rbcVar != rbc.a || this.T) && !(rbcVar == rbc.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                jbc jbcVar = this.y;
                if (i >= jbcVar.getChildCount()) {
                    break;
                }
                kic G = jbcVar.h3.G(RecyclerView.T(jbcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                lbc lbcVar = this.K;
                if (i2 >= lbcVar.getChildCount()) {
                    break;
                }
                kic G2 = lbcVar.h3.G(RecyclerView.T(lbcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        d9c d9cVar = oj7.s1(this.e).j4;
        long j = this.f;
        if (d9cVar.e(-j)) {
            return;
        }
        d9cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            vmc vmcVar = this.j0;
            if (vmcVar != null) {
                vmcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        vmc vmcVar2 = this.h0;
        if (vmcVar2 != null) {
            vmcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        gw1 gw1Var;
        TLRPC.Chat chat;
        final vbc vbcVar;
        vbc vbcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final vbc vbcVar3;
        final v06 v06Var;
        String M02;
        int i4;
        int i5 = this.e;
        final oj7 s1 = oj7.s1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        gw1 gw1Var2 = this.s;
        final v06 L = v06.L(gw1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (bf2.p0(M03)) {
            long n = si3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            v06Var = L;
            v06Var.b(R.drawable.msg_clear, ki6.M0(2131752048, null), new ea9((Object) this, (Object) v06Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (bf2.p0(chat2) && bf2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = oj7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X12 = oj7.s1(i5).X1(Long.valueOf(n));
            if (X12 != null && bf2.w(2, M04)) {
                v06Var.b(R.drawable.msg_remove, ki6.M0(2131753712, null), null, false);
                c8 B = v06Var.B();
                B.setVisibility(8);
                oj7 s12 = oj7.s1(i5);
                yy5 yy5Var = new yy5(this, B, v06Var, j2, X12, M04, (byte) 3);
                v06Var = v06Var;
                s12.K0(M04, X12, yy5Var);
            }
            vbcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (bf2.y(15, chat3) || wlc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751411;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751412;
                }
                String M05 = ki6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                gw1Var = gw1Var2;
                chat = chat3;
                vbcVar = this;
                L.b(i6, M05, new Runnable(vbcVar) { // from class: ebc
                    public final /* synthetic */ vbc b;

                    {
                        this.b = vbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        v06 v06Var2 = L;
                        vbc vbcVar4 = this.b;
                        switch (b4) {
                            case 0:
                                v06Var2.v();
                                s1.j4.t(-vbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, vbcVar4.s);
                                break;
                            default:
                                v06Var2.v();
                                long j4 = vbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                oj7 oj7Var = s1;
                                oj7Var.w3(j4, j5);
                                long j6 = vbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                oj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                cm7.a0(vbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, ki6.M0(2131750664, null), new dbc(vbcVar, b), false);
                }
            } else {
                vbcVar = this;
                gw1Var = gw1Var2;
                chat = chat3;
            }
            if (bf2.y(15, chat) || wlc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, ki6.M0(2131751175, null), new Runnable(vbcVar) { // from class: fbc
                    public final /* synthetic */ vbc b;

                    {
                        this.b = vbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        vbc vbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        v06 v06Var2 = L;
                        switch (b4) {
                            case 0:
                                v06Var2.v();
                                vbcVar4.s.presentFragment(j8c.g0(-vbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                v06Var2.v();
                                oj7.s1(vbcVar4.e).j4.z(tL_forumTopic3.id, -vbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                v06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                vbc vbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vbcVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = vbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ki6.a0(null, null, 2131751457, oj7.s1(vbcVar5.e).j4.f(-vbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ki6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751557, null), new xp1(vbcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), new vrb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = ki6.M0(2131748399, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(vbcVar) { // from class: ebc
                    public final /* synthetic */ vbc b;

                    {
                        this.b = vbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        v06 v06Var2 = L;
                        vbc vbcVar4 = this.b;
                        switch (b42) {
                            case 0:
                                v06Var2.v();
                                s1.j4.t(-vbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, vbcVar4.s);
                                break;
                            default:
                                v06Var2.v();
                                long j4 = vbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                oj7 oj7Var = s1;
                                oj7Var.w3(j4, j5);
                                long j6 = vbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                oj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                cm7.a0(vbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                vbcVar2 = vbcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                vbcVar2 = vbcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            cyb resourceProvider = gw1Var.getResourceProvider();
            long j5 = vbcVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            v06 M = L.M();
            M.b(R.drawable.msg_arrow_back, ki6.M0(2131753742, null), new uo1(L, b2), false);
            gw1 gw1Var3 = gw1Var;
            M.b(R.drawable.msg_tone_on, ki6.M0(2131744909, null), new xg7(L, currentAccount, j5, j4, M, gw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, ki6.M0(2131748019, null), new pv6((Object) L, (Object) resourceProvider, currentAccount, (Object) ke2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, ki6.M0(2131747559, null), new a05((Object) L, j5, j4, (Object) gw1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, gw1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(vbcVar2.f, tL_forumTopic2.id, null)) {
                M0 = ki6.M0(2131743407, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = ki6.M0(2131748025, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            vbcVar3 = this;
            v06Var = L;
            v06Var.b(i7, M0, new q6b((Object) vbcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (bf2.i(i5, chat4, tL_forumTopic) && !wlc.w(X1)) {
                if (tL_forumTopic.closed) {
                    M02 = ki6.M0(2131745723, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = ki6.M0(2131751998, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                v06Var.b(i4, M02, new Runnable(vbcVar3) { // from class: fbc
                    public final /* synthetic */ vbc b;

                    {
                        this.b = vbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        vbc vbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        v06 v06Var2 = v06Var;
                        switch (b42) {
                            case 0:
                                v06Var2.v();
                                vbcVar4.s.presentFragment(j8c.g0(-vbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                v06Var2.v();
                                oj7.s1(vbcVar4.e).j4.z(tL_forumTopic3.id, -vbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                v06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                vbc vbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vbcVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = vbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ki6.a0(null, null, 2131751457, oj7.s1(vbcVar5.e).j4.f(-vbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ki6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751557, null), new xp1(vbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), new vrb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (bf2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                v06Var.b(R.drawable.msg_delete, ki6.J0(1, "DeleteTopics"), new Runnable(vbcVar3) { // from class: fbc
                    public final /* synthetic */ vbc b;

                    {
                        this.b = vbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        vbc vbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        v06 v06Var2 = v06Var;
                        switch (b42) {
                            case 0:
                                v06Var2.v();
                                vbcVar4.s.presentFragment(j8c.g0(-vbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                v06Var2.v();
                                oj7.s1(vbcVar4.e).j4.z(tL_forumTopic3.id, -vbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                v06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                vbc vbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vbcVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = vbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ki6.a0(null, null, 2131751457, oj7.s1(vbcVar5.e).j4.f(-vbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ki6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751557, null), new xp1(vbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), new vrb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof qbc;
        cyb cybVar = vbcVar3.h;
        if (z2) {
            mbc mbcVar = new mbc();
            Paint paint = new Paint((int) r15);
            mbcVar.a = paint;
            mbcVar.b = new RectF();
            paint.setColor(gyb.u0(gyb.A8, cybVar));
            v06Var.Z(mbcVar);
            v06Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            v06Var.Z(gyb.Y(bm.M(16.0f), gyb.u0(gyb.X5, cybVar)));
            v06Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = gyb.u0(gyb.X5, cybVar);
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
            v06Var.Z(shapeDrawable);
        }
        v06Var.c0();
        return r15;
    }

    public final void m() {
        iq1 iq1Var = this.S;
        if (iq1Var != null) {
            iq1Var.run();
        }
        f();
        float h = h(rbc.b);
        float X1 = bm.X1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = gyb.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        cyb cybVar = this.h;
        izb.s(imageView, i, cybVar, mode);
        izb.s(this.G, i, cybVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        jbc jbcVar = this.y;
        boolean canScrollHorizontally = jbcVar.canScrollHorizontally(-1);
        jbcVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            jbcVar.A0(0);
        }
        lbc lbcVar = this.K;
        boolean canScrollVertically = lbcVar.canScrollVertically(-1);
        lbcVar.h3.O(true);
        if (!canScrollVertically) {
            lbcVar.A0(0);
        }
        bm.f3(new dbc(this, b));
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
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.f0 = j;
        jbc jbcVar = this.y;
        jbcVar.h3.O(true);
        jbcVar.invalidate();
        this.K.h3.O(true);
        ubc ubcVar = this.E;
        if (ubcVar != null) {
            ubcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(vmc vmcVar) {
        this.j0 = vmcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(vmc vmcVar) {
        this.h0 = vmcVar;
    }

    public void setSideMenuBackgroundDrawable(rm0 rm0Var) {
        this.O = rm0Var;
        rm0Var.s(bm.M(16.0f));
        this.O.r(bm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.Q = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.R = f;
        this.J.setTranslationY(f);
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

    public void setTopMenuBackgroundDrawable(rm0 rm0Var) {
        this.P = rm0Var;
        rm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        m();
    }

    @Override // zxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
