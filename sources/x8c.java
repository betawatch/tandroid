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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x8c extends FrameLayout implements nt7, sa4, evb {
    public final w8c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final n8c K;
    public long L;
    public long M;
    public final dn0 N;
    public hm0 O;
    public hm0 P;
    public float Q;
    public float R;
    public bq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final dn0 a;
    public boolean a0;
    public final dn0 b;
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
    public final hvb h;
    public yjc h0;
    public Runnable i0;
    public yjc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final bw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final l8c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [k8c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [k8c] */
    public x8c(Activity activity, bw1 bw1Var, int i, long j, boolean z, hvb hvbVar) {
        super(activity);
        ViewGroup viewGroup;
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 380L, true);
        this.b = new dn0(1, this, j63Var, 380L, false);
        this.N = new dn0(0, new f8c(this), j63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = bw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = hvbVar;
        long j2 = -j;
        this.n = ne2.p0(kh7.s1(i).M0(Long.valueOf(j2)));
        boolean x = bjc.x(kh7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !wx6.w("topics_end_reached_", j2, nic.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, j0f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, j0f.d(64, -1.0f, rt7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        l8c l8cVar = new l8c(this, activity, i, new yjc(this) { // from class: k8c
            public final /* synthetic */ x8c b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                e6c e6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                x8c x8cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ahc ahcVar = (ahc) obj2;
                        boolean z6 = x8cVar.r;
                        int i3 = x8cVar.e;
                        kh7 s1 = kh7.s1(i3);
                        long j8 = x8cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(j8));
                        e6c e6cVar2 = kh7.s1(i3).j4;
                        ArrayList l = e6cVar2.l(j9);
                        boolean z7 = x8cVar.n;
                        int i4 = r8c.b;
                        rfc L = rfc.L(r8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x8cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            ahcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((rfc) a10.g(1, arrayList)).z |= 8;
                                        }
                                        ahcVar.L();
                                        z3 = false;
                                    }
                                    rfc L2 = rfc.L(r8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x8cVar.f0;
                                    if (z7) {
                                        e6cVar = e6cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        e6cVar = e6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    e6cVar2 = e6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        e6c e6cVar3 = e6cVar2;
                        if (z3) {
                            ahcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !e6cVar3.e(j9) && x8cVar.w) {
                            rfc L3 = rfc.L(r8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            rfc L4 = rfc.L(r8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            rfc L5 = rfc.L(r8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ne2.w(15, M0)) || bjc.x(X1)) {
                                rfc L6 = rfc.L(r8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x8cVar.f;
                        e6c e6cVar4 = kh7.s1(x8cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tg4.g(((rfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        e6cVar4.w(arrayList3, j12);
                        e6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ahc ahcVar2 = (ahc) obj2;
                        boolean z9 = x8cVar.n;
                        int i9 = x8cVar.e;
                        kh7 s12 = kh7.s1(i9);
                        long j13 = x8cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = kh7.s1(i9).X1(Long.valueOf(j13));
                        e6c e6cVar5 = kh7.s1(i9).j4;
                        ArrayList l2 = e6cVar5.l(j14);
                        boolean z10 = x8cVar.r;
                        if (!z10) {
                            int i10 = v8c.b;
                            rfc L7 = rfc.L(v8c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x8cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            ahcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        ahcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v8c.b;
                                    rfc L8 = rfc.L(v8c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x8cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            ahcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !e6cVar5.e(j14) && x8cVar.w) {
                            int i13 = v8c.b;
                            rfc L9 = rfc.L(v8c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            rfc L10 = rfc.L(v8c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            rfc L11 = rfc.L(v8c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ne2.w(15, M02)) || bjc.x(user2)) {
                                int i14 = v8c.b;
                                rfc L12 = rfc.L(v8c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new f8c(this), new f8c(this), hvbVar);
        this.y = l8cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        l8cVar.K1(new yjc(this) { // from class: k8c
            public final /* synthetic */ x8c b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                e6c e6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                x8c x8cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ahc ahcVar = (ahc) obj2;
                        boolean z6 = x8cVar.r;
                        int i3 = x8cVar.e;
                        kh7 s1 = kh7.s1(i3);
                        long j8 = x8cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(j8));
                        e6c e6cVar2 = kh7.s1(i3).j4;
                        ArrayList l = e6cVar2.l(j9);
                        boolean z7 = x8cVar.n;
                        int i4 = r8c.b;
                        rfc L = rfc.L(r8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x8cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            ahcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((rfc) a10.g(1, arrayList)).z |= 8;
                                        }
                                        ahcVar.L();
                                        z3 = false;
                                    }
                                    rfc L2 = rfc.L(r8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x8cVar.f0;
                                    if (z7) {
                                        e6cVar = e6cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        e6cVar = e6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    e6cVar2 = e6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        e6c e6cVar3 = e6cVar2;
                        if (z3) {
                            ahcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !e6cVar3.e(j9) && x8cVar.w) {
                            rfc L3 = rfc.L(r8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            rfc L4 = rfc.L(r8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            rfc L5 = rfc.L(r8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ne2.w(15, M0)) || bjc.x(X1)) {
                                rfc L6 = rfc.L(r8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x8cVar.f;
                        e6c e6cVar4 = kh7.s1(x8cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tg4.g(((rfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        e6cVar4.w(arrayList3, j12);
                        e6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ahc ahcVar2 = (ahc) obj2;
                        boolean z9 = x8cVar.n;
                        int i9 = x8cVar.e;
                        kh7 s12 = kh7.s1(i9);
                        long j13 = x8cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = kh7.s1(i9).X1(Long.valueOf(j13));
                        e6c e6cVar5 = kh7.s1(i9).j4;
                        ArrayList l2 = e6cVar5.l(j14);
                        boolean z10 = x8cVar.r;
                        if (!z10) {
                            int i10 = v8c.b;
                            rfc L7 = rfc.L(v8c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x8cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            ahcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        ahcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v8c.b;
                                    rfc L8 = rfc.L(v8c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x8cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            ahcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !e6cVar5.e(j14) && x8cVar.w) {
                            int i13 = v8c.b;
                            rfc L9 = rfc.L(v8c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            rfc L10 = rfc.L(v8c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            rfc L11 = rfc.L(v8c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ne2.w(15, M02)) || bjc.x(user2)) {
                                int i14 = v8c.b;
                                rfc L12 = rfc.L(v8c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        l8cVar.setWillNotDraw(false);
        l8cVar.g3.r = false;
        l8cVar.getContext();
        eh2 eh2Var = new eh2((ViewGroup) l8cVar, (byte) 8);
        l8cVar.f3 = eh2Var;
        l8cVar.setLayoutManager(eh2Var);
        frameLayout.addView(l8cVar, j0f.d(-1, -1.0f, rt7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        l8cVar.j(new m8c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            w8c w8cVar = new w8c(i, hvbVar, activity);
            this.E = w8cVar;
            w8cVar.c(true, false, this.f0 == 0);
            w8cVar.setOnClickListener(new View.OnClickListener(this) { // from class: i8c
                public final /* synthetic */ x8c b;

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
                    x8c x8cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = x8cVar.U;
                            if (!z4 && x8cVar.T && x8cVar.d0 == null && !x8cVar.W) {
                                if (!x8cVar.d) {
                                    x8cVar.d = true;
                                    x8cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = x8cVar.d0) != null) {
                                x8cVar.a(z3);
                                break;
                            } else {
                                x8cVar.a(z3);
                            }
                            break;
                        case 1:
                            n8c n8cVar = x8cVar.K;
                            n8cVar.F1(false);
                            l8c l8cVar2 = x8cVar.y;
                            l8cVar2.F1(false);
                            x8cVar.N.a(false, true);
                            pl.X3(n8cVar);
                            pl.X3(l8cVar2);
                            break;
                        default:
                            x8cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(w8cVar, j0f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        n8c n8cVar = new n8c(activity, i, new yjc(this) { // from class: k8c
            public final /* synthetic */ x8c b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                e6c e6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                x8c x8cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ahc ahcVar = (ahc) obj2;
                        boolean z6 = x8cVar.r;
                        int i3 = x8cVar.e;
                        kh7 s1 = kh7.s1(i3);
                        long j8 = x8cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(j8));
                        e6c e6cVar2 = kh7.s1(i3).j4;
                        ArrayList l = e6cVar2.l(j9);
                        boolean z7 = x8cVar.n;
                        int i4 = r8c.b;
                        rfc L = rfc.L(r8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x8cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            ahcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((rfc) a10.g(1, arrayList)).z |= 8;
                                        }
                                        ahcVar.L();
                                        z3 = false;
                                    }
                                    rfc L2 = rfc.L(r8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x8cVar.f0;
                                    if (z7) {
                                        e6cVar = e6cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        e6cVar = e6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    e6cVar2 = e6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        e6c e6cVar3 = e6cVar2;
                        if (z3) {
                            ahcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !e6cVar3.e(j9) && x8cVar.w) {
                            rfc L3 = rfc.L(r8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            rfc L4 = rfc.L(r8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            rfc L5 = rfc.L(r8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ne2.w(15, M0)) || bjc.x(X1)) {
                                rfc L6 = rfc.L(r8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x8cVar.f;
                        e6c e6cVar4 = kh7.s1(x8cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tg4.g(((rfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        e6cVar4.w(arrayList3, j12);
                        e6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ahc ahcVar2 = (ahc) obj2;
                        boolean z9 = x8cVar.n;
                        int i9 = x8cVar.e;
                        kh7 s12 = kh7.s1(i9);
                        long j13 = x8cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = kh7.s1(i9).X1(Long.valueOf(j13));
                        e6c e6cVar5 = kh7.s1(i9).j4;
                        ArrayList l2 = e6cVar5.l(j14);
                        boolean z10 = x8cVar.r;
                        if (!z10) {
                            int i10 = v8c.b;
                            rfc L7 = rfc.L(v8c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x8cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            ahcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        ahcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v8c.b;
                                    rfc L8 = rfc.L(v8c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x8cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            ahcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !e6cVar5.e(j14) && x8cVar.w) {
                            int i13 = v8c.b;
                            rfc L9 = rfc.L(v8c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            rfc L10 = rfc.L(v8c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            rfc L11 = rfc.L(v8c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ne2.w(15, M02)) || bjc.x(user2)) {
                                int i14 = v8c.b;
                                rfc L12 = rfc.L(v8c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new f8c(this), new f8c(this), hvbVar);
        this.K = n8cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        n8cVar.K1(new yjc(this) { // from class: k8c
            public final /* synthetic */ x8c b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                e6c e6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                x8c x8cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ahc ahcVar = (ahc) obj2;
                        boolean z6 = x8cVar.r;
                        int i3 = x8cVar.e;
                        kh7 s1 = kh7.s1(i3);
                        long j8 = x8cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(j8));
                        e6c e6cVar2 = kh7.s1(i3).j4;
                        ArrayList l = e6cVar2.l(j9);
                        boolean z7 = x8cVar.n;
                        int i4 = r8c.b;
                        rfc L = rfc.L(r8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x8cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            ahcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((rfc) a10.g(1, arrayList)).z |= 8;
                                        }
                                        ahcVar.L();
                                        z3 = false;
                                    }
                                    rfc L2 = rfc.L(r8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x8cVar.f0;
                                    if (z7) {
                                        e6cVar = e6cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        e6cVar = e6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    e6cVar2 = e6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        e6c e6cVar3 = e6cVar2;
                        if (z3) {
                            ahcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !e6cVar3.e(j9) && x8cVar.w) {
                            rfc L3 = rfc.L(r8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            rfc L4 = rfc.L(r8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            rfc L5 = rfc.L(r8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ne2.w(15, M0)) || bjc.x(X1)) {
                                rfc L6 = rfc.L(r8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x8cVar.f;
                        e6c e6cVar4 = kh7.s1(x8cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tg4.g(((rfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        e6cVar4.w(arrayList3, j12);
                        e6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ahc ahcVar2 = (ahc) obj2;
                        boolean z9 = x8cVar.n;
                        int i9 = x8cVar.e;
                        kh7 s12 = kh7.s1(i9);
                        long j13 = x8cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = kh7.s1(i9).X1(Long.valueOf(j13));
                        e6c e6cVar5 = kh7.s1(i9).j4;
                        ArrayList l2 = e6cVar5.l(j14);
                        boolean z10 = x8cVar.r;
                        if (!z10) {
                            int i10 = v8c.b;
                            rfc L7 = rfc.L(v8c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x8cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (x8cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            ahcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        ahcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v8c.b;
                                    rfc L8 = rfc.L(v8c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x8cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            ahcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !e6cVar5.e(j14) && x8cVar.w) {
                            int i13 = v8c.b;
                            rfc L9 = rfc.L(v8c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            rfc L10 = rfc.L(v8c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            rfc L11 = rfc.L(v8c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ne2.w(15, M02)) || bjc.x(user2)) {
                                int i14 = v8c.b;
                                rfc L12 = rfc.L(v8c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        n8cVar.g3.r = false;
        n8cVar.setClipToPadding(false);
        n8cVar.setClipChildren(false);
        viewGroup2.addView(n8cVar, j0f.d(-1, -1.0f, rt7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        n8cVar.j(new m8c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: i8c
            public final /* synthetic */ x8c b;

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
                x8c x8cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x8cVar.U;
                        if (!z4 && x8cVar.T && x8cVar.d0 == null && !x8cVar.W) {
                            if (!x8cVar.d) {
                                x8cVar.d = true;
                                x8cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x8cVar.d0) != null) {
                            x8cVar.a(z3);
                            break;
                        } else {
                            x8cVar.a(z3);
                        }
                        break;
                    case 1:
                        n8c n8cVar2 = x8cVar.K;
                        n8cVar2.F1(false);
                        l8c l8cVar2 = x8cVar.y;
                        l8cVar2.F1(false);
                        x8cVar.N.a(false, true);
                        pl.X3(n8cVar2);
                        pl.X3(l8cVar2);
                        break;
                    default:
                        x8cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: i8c
            public final /* synthetic */ x8c b;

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
                x8c x8cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x8cVar.U;
                        if (!z4 && x8cVar.T && x8cVar.d0 == null && !x8cVar.W) {
                            if (!x8cVar.d) {
                                x8cVar.d = true;
                                x8cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x8cVar.d0) != null) {
                            x8cVar.a(z3);
                            break;
                        } else {
                            x8cVar.a(z3);
                        }
                        break;
                    case 1:
                        n8c n8cVar2 = x8cVar.K;
                        n8cVar2.F1(false);
                        l8c l8cVar2 = x8cVar.y;
                        l8cVar2.F1(false);
                        x8cVar.N.a(false, true);
                        pl.X3(n8cVar2);
                        pl.X3(l8cVar2);
                        break;
                    default:
                        x8cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, j0f.e(44, 36, 51));
        viewGroup2.addView(g2, j0f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: i8c
            public final /* synthetic */ x8c b;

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
                x8c x8cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x8cVar.U;
                        if (!z4 && x8cVar.T && x8cVar.d0 == null && !x8cVar.W) {
                            if (!x8cVar.d) {
                                x8cVar.d = true;
                                x8cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x8cVar.d0) != null) {
                            x8cVar.a(z3);
                            break;
                        } else {
                            x8cVar.a(z3);
                        }
                        break;
                    case 1:
                        n8c n8cVar2 = x8cVar.K;
                        n8cVar2.F1(false);
                        l8c l8cVar2 = x8cVar.y;
                        l8cVar2.F1(false);
                        x8cVar.N.a(false, true);
                        pl.X3(n8cVar2);
                        pl.X3(l8cVar2);
                        break;
                    default:
                        x8cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: i8c
            public final /* synthetic */ x8c b;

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
                x8c x8cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x8cVar.U;
                        if (!z4 && x8cVar.T && x8cVar.d0 == null && !x8cVar.W) {
                            if (!x8cVar.d) {
                                x8cVar.d = true;
                                x8cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x8cVar.d0) != null) {
                            x8cVar.a(z3);
                            break;
                        } else {
                            x8cVar.a(z3);
                        }
                        break;
                    case 1:
                        n8c n8cVar2 = x8cVar.K;
                        n8cVar2.F1(false);
                        l8c l8cVar2 = x8cVar.y;
                        l8cVar2.F1(false);
                        x8cVar.N.a(false, true);
                        pl.X3(n8cVar2);
                        pl.X3(l8cVar2);
                        break;
                    default:
                        x8cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, j0f.e(44, 36, 51));
        viewGroup2.addView(g4, j0f.e(64, 48, 51));
        kh7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = kh7.s1(i).a4;
        if (z && wx6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && wx6.w("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        x6f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = rt7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = kh7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            rt7.f(i2).n(this, i);
            rt7.f(i2).n(this, 2);
            return;
        }
        rt7.f(i2).b(this, i);
        rt7.f(i2).b(this, 2);
        e6c e6cVar = kh7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = e6cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        e6cVar.y(j3, true);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        m();
    }

    @Override // sa4
    public final void J(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            kh7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        byte b = 9;
        ofFloat.addUpdateListener(new wwb(this, b));
        this.e0.addListener(new b8a(b, this, z));
        this.e0.setInterpolator(pc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z6));
    }

    public final void b() {
        int i = lvb.z6;
        hvb hvbVar = this.h;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.Fi, hvbVar);
        int f = mo2.f(1.0f - this.V, v0, v02);
        int f2 = mo2.f(this.V, v0, v02);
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
        ArrayList l = kh7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kh7.u5;
            if ((intValue & 512) > 0) {
                kh7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + pl.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + pl.M(50.0f)));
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
        dn0 dn0Var = this.N;
        float f = dn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(pl.T1(0.4f, 1.0f, f));
        imageView.setScaleY(pl.T1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(pl.T1(0.4f, 1.0f, f));
        imageView2.setScaleY(pl.T1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - dn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(pl.T1(0.4f, 1.0f, f2));
        imageView3.setScaleY(pl.T1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(pl.T1(0.4f, 1.0f, f2));
        imageView4.setScaleY(pl.T1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float T1 = pl.T1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(T1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - pl.M(50.0f)) - this.Q) + pl.W1(h(t8c.c), pl.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + pl.W1(h(t8c.a), -pl.M(43.0f), 0));
        }
    }

    public t8c getCurrentTabsPosition() {
        return this.U ? t8c.b : this.T ? t8c.c : t8c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(t8c t8cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (t8cVar == t8c.b) {
            return this.V * f;
        }
        if ((t8cVar != t8c.a || this.T) && !(t8cVar == t8c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                l8c l8cVar = this.y;
                if (i >= l8cVar.getChildCount()) {
                    break;
                }
                rfc G = l8cVar.g3.G(RecyclerView.S(l8cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                n8c n8cVar = this.K;
                if (i2 >= n8cVar.getChildCount()) {
                    break;
                }
                rfc G2 = n8cVar.g3.G(RecyclerView.S(n8cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        e6c e6cVar = kh7.s1(this.e).j4;
        long j = this.f;
        if (e6cVar.e(-j)) {
            return;
        }
        e6cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            yjc yjcVar = this.j0;
            if (yjcVar != null) {
                yjcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        yjc yjcVar2 = this.h0;
        if (yjcVar2 != null) {
            yjcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        kh7 kh7Var;
        final x8c x8cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final x8c x8cVar2;
        final ny5 ny5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        kh7 s1 = kh7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        bw1 bw1Var = this.s;
        final ny5 L = ny5.L(bw1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (ne2.p0(M03)) {
            long n = uh3.n(tL_forumTopic.from_id);
            if (n == 0 || !ne2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            ny5Var = L;
            ny5Var.b(R.drawable.msg_clear, ag6.M0(2131752046, null), new s79((Object) this, (Object) ny5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (ne2.p0(chat) && ne2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = kh7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = kh7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && ne2.w(2, M04)) {
                ny5Var.b(R.drawable.msg_remove, ag6.M0(2131753711, null), null, false);
                b8 B = ny5Var.B();
                B.setVisibility(8);
                kh7 s12 = kh7.s1(i6);
                pw5 pw5Var = new pw5(this, B, ny5Var, j2, X12, M04, (byte) 3);
                ny5Var = ny5Var;
                s12.K0(M04, X12, pw5Var);
            }
            x8cVar2 = this;
        } else {
            if (ne2.y(15, M03) || bjc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751409;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751410;
                }
                kh7Var = s1;
                x8cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, ag6.M0(i2, null), new qza((Object) this, (Object) L, (Object) kh7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, ag6.M0(2131750662, null), new g8c(x8cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                kh7Var = s1;
                x8cVar = this;
            }
            if (ne2.y(i3, M03) || bjc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, ag6.M0(2131751173, null), new Runnable(x8cVar) { // from class: h8c
                    public final /* synthetic */ x8c b;

                    {
                        this.b = x8cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        x8c x8cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        ny5 ny5Var2 = L;
                        switch (b4) {
                            case 0:
                                ny5Var2.v();
                                x8cVar3.s.presentFragment(k5c.f0(-x8cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                ny5Var2.v();
                                kh7.s1(x8cVar3.e).j4.z(tL_forumTopic3.id, -x8cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                ny5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                x8c x8cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8cVar4.getContext());
                                String J0 = ag6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = x8cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = ag6.a0(null, null, 2131751455, kh7.s1(x8cVar4.e).j4.f(-x8cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = ag6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ag6.M0(2131751555, null), new qp1(x8cVar4, arrayList, j4, hashSet, scVar));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), new xob((byte) 21));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = bw1Var.getCurrentAccount();
            hvb resourceProvider = bw1Var.getResourceProvider();
            long j5 = x8cVar.f;
            wd2 wd2Var = new wd2(L, currentAccount, j5, j4, bw1Var, resourceProvider);
            ny5 M = L.M();
            M.b(R.drawable.msg_arrow_back, ag6.M0(2131753741, null), new oo1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, ag6.M0(2131744947, null), new se7(L, currentAccount, j5, j4, M, bw1Var, resourceProvider), false);
            b8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, ag6.M0(2131748051, null), new pt6((Object) L, (Object) resourceProvider, currentAccount, (Object) wd2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, ag6.M0(2131747591, null), new zy4((Object) L, j5, j4, (Object) bw1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new xd2(L, currentAccount, j5, j4, bw1Var, resourceProvider), false);
            new yd2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = x8cVar.f;
            kh7 kh7Var2 = kh7Var;
            if (kh7Var2.p2(j7, j6, null)) {
                M0 = ag6.M0(2131743445, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = ag6.M0(2131748057, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            x8cVar2 = this;
            ny5Var = L;
            ny5Var.b(i7, M0, new y3b((Object) x8cVar2, (Object) kh7Var2, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (!ne2.i(i6, chat2, tL_forumTopic) || bjc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = ag6.M0(2131745755, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = ag6.M0(2131751996, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                ny5Var.b(i5, M02, new Runnable(x8cVar2) { // from class: h8c
                    public final /* synthetic */ x8c b;

                    {
                        this.b = x8cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        x8c x8cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        ny5 ny5Var2 = ny5Var;
                        switch (b4) {
                            case 0:
                                ny5Var2.v();
                                x8cVar3.s.presentFragment(k5c.f0(-x8cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                ny5Var2.v();
                                kh7.s1(x8cVar3.e).j4.z(tL_forumTopic3.id, -x8cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                ny5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                x8c x8cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8cVar4.getContext());
                                String J0 = ag6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x8cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = ag6.a0(null, null, 2131751455, kh7.s1(x8cVar4.e).j4.f(-x8cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = ag6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ag6.M0(2131751555, null), new qp1(x8cVar4, arrayList, j42, hashSet, scVar));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), new xob((byte) 21));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (ne2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                ny5Var.b(R.drawable.msg_delete, ag6.J0(b, "DeleteTopics"), new Runnable(x8cVar2) { // from class: h8c
                    public final /* synthetic */ x8c b;

                    {
                        this.b = x8cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        x8c x8cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        ny5 ny5Var2 = ny5Var;
                        switch (b42) {
                            case 0:
                                ny5Var2.v();
                                x8cVar3.s.presentFragment(k5c.f0(-x8cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                ny5Var2.v();
                                kh7.s1(x8cVar3.e).j4.z(tL_forumTopic3.id, -x8cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                ny5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                x8c x8cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8cVar4.getContext());
                                String J0 = ag6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x8cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = ag6.a0(null, null, 2131751455, kh7.s1(x8cVar4.e).j4.f(-x8cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = ag6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ag6.M0(2131751555, null), new qp1(x8cVar4, arrayList, j42, hashSet, scVar));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), new xob((byte) 21));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof s8c;
        hvb hvbVar = x8cVar2.h;
        if (z3) {
            o8c o8cVar = new o8c();
            Paint paint = new Paint(1);
            o8cVar.a = paint;
            o8cVar.b = new RectF();
            paint.setColor(lvb.v0(lvb.G8, hvbVar));
            ny5Var.Z(o8cVar);
            ny5Var.d0(pl.M(16.0f), 0.0f);
        } else if (z) {
            ny5Var.Z(lvb.b0(pl.M(16.0f), lvb.v0(lvb.d6, hvbVar)));
            ny5Var.Y(5);
        } else {
            int M2 = pl.M(5.0f);
            int M3 = pl.M(5.0f);
            int v0 = lvb.v0(lvb.d6, hvbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            ny5Var.Z(shapeDrawable);
        }
        ny5Var.c0();
        return true;
    }

    public final void m() {
        bq1 bq1Var = this.S;
        if (bq1Var != null) {
            bq1Var.run();
        }
        f();
        float h = h(t8c.b);
        float W1 = pl.W1(h, -pl.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(W1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = lvb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        hvb hvbVar = this.h;
        jwb.s(imageView, i, hvbVar, mode);
        jwb.s(this.G, i, hvbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        l8c l8cVar = this.y;
        boolean canScrollHorizontally = l8cVar.canScrollHorizontally(-1);
        l8cVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            l8cVar.z0(0);
        }
        n8c n8cVar = this.K;
        boolean canScrollVertically = n8cVar.canScrollVertically(-1);
        n8cVar.g3.O(true);
        if (!canScrollVertically) {
            n8cVar.z0(0);
        }
        pl.e3(new g8c(this, b));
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
        l8c l8cVar = this.y;
        l8cVar.g3.O(true);
        l8cVar.invalidate();
        this.K.g3.O(true);
        w8c w8cVar = this.E;
        if (w8cVar != null) {
            w8cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(yjc yjcVar) {
        this.j0 = yjcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(yjc yjcVar) {
        this.h0 = yjcVar;
    }

    public void setSideMenuBackgroundDrawable(hm0 hm0Var) {
        this.O = hm0Var;
        hm0Var.s(pl.M(16.0f));
        this.O.r(pl.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(hm0 hm0Var) {
        this.P = hm0Var;
        hm0Var.s(pl.M(18.0f));
        this.P.r(pl.M(7.0f));
    }

    @Override // evb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
