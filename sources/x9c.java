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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x9c extends FrameLayout implements zu7, ab4, fwb {
    public final w9c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final n9c K;
    public long L;
    public long M;
    public final nn0 N;
    public qm0 O;
    public qm0 P;
    public float Q;
    public float R;
    public mq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final nn0 a;
    public boolean a0;
    public final nn0 b;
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
    public final iwb h;
    public zkc h0;
    public Runnable i0;
    public zkc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final kw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final l9c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [k9c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [k9c] */
    public x9c(Activity activity, kw1 kw1Var, int i, long j, boolean z, iwb iwbVar) {
        super(activity);
        ViewGroup viewGroup;
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, true);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.N = new nn0(0, new f9c(this), t63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = kw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = iwbVar;
        long j2 = -j;
        this.n = we2.p0(xi7.s1(i).M0(Long.valueOf(j2)));
        boolean x = bkc.x(xi7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !j07.v("topics_end_reached_", j2, njc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, k1f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, k1f.d(64, -1.0f, dv7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        l9c l9cVar = new l9c(this, activity, i, new zkc(this) { // from class: k9c
            public final /* synthetic */ x9c b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                f7c f7cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                x9c x9cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z6 = x9cVar.r;
                        int i3 = x9cVar.e;
                        xi7 s1 = xi7.s1(i3);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i3).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z7 = x9cVar.n;
                        int i4 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            bicVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((sgc) k10.g(1, arrayList)).z |= 8;
                                        }
                                        bicVar.L();
                                        z3 = false;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z7) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        f7c f7cVar3 = f7cVar2;
                        if (z3) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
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
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = bh4.g(((sgc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z9 = x9cVar.n;
                        int i9 = x9cVar.e;
                        xi7 s12 = xi7.s1(i9);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i9).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i9).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z10 = x9cVar.r;
                        if (!z10) {
                            int i10 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            bicVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        bicVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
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
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i13 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i14 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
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
        }, new f9c(this), new f9c(this), iwbVar);
        this.y = l9cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        l9cVar.L1(new zkc(this) { // from class: k9c
            public final /* synthetic */ x9c b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                f7c f7cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                x9c x9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z6 = x9cVar.r;
                        int i3 = x9cVar.e;
                        xi7 s1 = xi7.s1(i3);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i3).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z7 = x9cVar.n;
                        int i4 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            bicVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((sgc) k10.g(1, arrayList)).z |= 8;
                                        }
                                        bicVar.L();
                                        z3 = false;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z7) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        f7c f7cVar3 = f7cVar2;
                        if (z3) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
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
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = bh4.g(((sgc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z9 = x9cVar.n;
                        int i9 = x9cVar.e;
                        xi7 s12 = xi7.s1(i9);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i9).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i9).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z10 = x9cVar.r;
                        if (!z10) {
                            int i10 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            bicVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        bicVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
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
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i13 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i14 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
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
        l9cVar.setWillNotDraw(false);
        l9cVar.h3.r = false;
        l9cVar.getContext();
        nh2 nh2Var = new nh2((ViewGroup) l9cVar, (byte) 8);
        l9cVar.g3 = nh2Var;
        l9cVar.setLayoutManager(nh2Var);
        frameLayout.addView(l9cVar, k1f.d(-1, -1.0f, dv7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        l9cVar.j(new m9c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            w9c w9cVar = new w9c(i, iwbVar, activity);
            this.E = w9cVar;
            w9cVar.c(true, false, this.f0 == 0);
            w9cVar.setOnClickListener(new View.OnClickListener(this) { // from class: i9c
                public final /* synthetic */ x9c b;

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
                    x9c x9cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = x9cVar.U;
                            if (!z4 && x9cVar.T && x9cVar.d0 == null && !x9cVar.W) {
                                if (!x9cVar.d) {
                                    x9cVar.d = true;
                                    x9cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = x9cVar.d0) != null) {
                                x9cVar.a(z3);
                                break;
                            } else {
                                x9cVar.a(z3);
                            }
                            break;
                        case 1:
                            n9c n9cVar = x9cVar.K;
                            n9cVar.G1(false);
                            l9c l9cVar2 = x9cVar.y;
                            l9cVar2.G1(false);
                            x9cVar.N.a(false, true);
                            bm.Y3(n9cVar);
                            bm.Y3(l9cVar2);
                            break;
                        default:
                            x9cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(w9cVar, k1f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        n9c n9cVar = new n9c(activity, i, new zkc(this) { // from class: k9c
            public final /* synthetic */ x9c b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                f7c f7cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                x9c x9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z6 = x9cVar.r;
                        int i3 = x9cVar.e;
                        xi7 s1 = xi7.s1(i3);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i3).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z7 = x9cVar.n;
                        int i4 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            bicVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((sgc) k10.g(1, arrayList)).z |= 8;
                                        }
                                        bicVar.L();
                                        z3 = false;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z7) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        f7c f7cVar3 = f7cVar2;
                        if (z3) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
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
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = bh4.g(((sgc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z9 = x9cVar.n;
                        int i9 = x9cVar.e;
                        xi7 s12 = xi7.s1(i9);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i9).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i9).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z10 = x9cVar.r;
                        if (!z10) {
                            int i10 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            bicVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        bicVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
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
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i13 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i14 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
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
        }, new f9c(this), new f9c(this), iwbVar);
        this.K = n9cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        n9cVar.L1(new zkc(this) { // from class: k9c
            public final /* synthetic */ x9c b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                f7c f7cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                x9c x9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z6 = x9cVar.r;
                        int i3 = x9cVar.e;
                        xi7 s1 = xi7.s1(i3);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i3).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z7 = x9cVar.n;
                        int i4 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            bicVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((sgc) k10.g(1, arrayList)).z |= 8;
                                        }
                                        bicVar.L();
                                        z3 = false;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z7) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        f7c f7cVar3 = f7cVar2;
                        if (z3) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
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
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = bh4.g(((sgc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z9 = x9cVar.n;
                        int i9 = x9cVar.e;
                        xi7 s12 = xi7.s1(i9);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i9).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i9).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z10 = x9cVar.r;
                        if (!z10) {
                            int i10 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(x9cVar.f0 == 0);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            bicVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        bicVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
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
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i13 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i14 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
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
        n9cVar.h3.r = false;
        n9cVar.setClipToPadding(false);
        n9cVar.setClipChildren(false);
        viewGroup2.addView(n9cVar, k1f.d(-1, -1.0f, dv7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        n9cVar.j(new m9c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ x9c b;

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
                x9c x9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x9cVar.U;
                        if (!z4 && x9cVar.T && x9cVar.d0 == null && !x9cVar.W) {
                            if (!x9cVar.d) {
                                x9cVar.d = true;
                                x9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x9cVar.d0) != null) {
                            x9cVar.a(z3);
                            break;
                        } else {
                            x9cVar.a(z3);
                        }
                        break;
                    case 1:
                        n9c n9cVar2 = x9cVar.K;
                        n9cVar2.G1(false);
                        l9c l9cVar2 = x9cVar.y;
                        l9cVar2.G1(false);
                        x9cVar.N.a(false, true);
                        bm.Y3(n9cVar2);
                        bm.Y3(l9cVar2);
                        break;
                    default:
                        x9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ x9c b;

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
                x9c x9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x9cVar.U;
                        if (!z4 && x9cVar.T && x9cVar.d0 == null && !x9cVar.W) {
                            if (!x9cVar.d) {
                                x9cVar.d = true;
                                x9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x9cVar.d0) != null) {
                            x9cVar.a(z3);
                            break;
                        } else {
                            x9cVar.a(z3);
                        }
                        break;
                    case 1:
                        n9c n9cVar2 = x9cVar.K;
                        n9cVar2.G1(false);
                        l9c l9cVar2 = x9cVar.y;
                        l9cVar2.G1(false);
                        x9cVar.N.a(false, true);
                        bm.Y3(n9cVar2);
                        bm.Y3(l9cVar2);
                        break;
                    default:
                        x9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, k1f.e(44, 36, 51));
        viewGroup2.addView(g2, k1f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ x9c b;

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
                x9c x9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x9cVar.U;
                        if (!z4 && x9cVar.T && x9cVar.d0 == null && !x9cVar.W) {
                            if (!x9cVar.d) {
                                x9cVar.d = true;
                                x9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x9cVar.d0) != null) {
                            x9cVar.a(z3);
                            break;
                        } else {
                            x9cVar.a(z3);
                        }
                        break;
                    case 1:
                        n9c n9cVar2 = x9cVar.K;
                        n9cVar2.G1(false);
                        l9c l9cVar2 = x9cVar.y;
                        l9cVar2.G1(false);
                        x9cVar.N.a(false, true);
                        bm.Y3(n9cVar2);
                        bm.Y3(l9cVar2);
                        break;
                    default:
                        x9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ x9c b;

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
                x9c x9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = x9cVar.U;
                        if (!z4 && x9cVar.T && x9cVar.d0 == null && !x9cVar.W) {
                            if (!x9cVar.d) {
                                x9cVar.d = true;
                                x9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = x9cVar.d0) != null) {
                            x9cVar.a(z3);
                            break;
                        } else {
                            x9cVar.a(z3);
                        }
                        break;
                    case 1:
                        n9c n9cVar2 = x9cVar.K;
                        n9cVar2.G1(false);
                        l9c l9cVar2 = x9cVar.y;
                        l9cVar2.G1(false);
                        x9cVar.N.a(false, true);
                        bm.Y3(n9cVar2);
                        bm.Y3(l9cVar2);
                        break;
                    default:
                        x9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, k1f.e(44, 36, 51));
        viewGroup2.addView(g4, k1f.e(64, 48, 51));
        xi7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = xi7.s1(i).a4;
        if (z && j07.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && j07.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        w7f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = dv7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = xi7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            dv7.f(i2).n(this, i);
            dv7.f(i2).n(this, 2);
            return;
        }
        dv7.f(i2).b(this, i);
        dv7.f(i2).b(this, 2);
        f7c f7cVar = xi7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = f7cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        f7cVar.y(j3, true);
    }

    @Override // ab4
    public final void D(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            xi7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        ofFloat.addUpdateListener(new whb(this, (byte) 13));
        this.e0.addListener(new h9a((byte) 9, this, z));
        this.e0.setInterpolator(zc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z6));
    }

    public final void b() {
        int i = nwb.z6;
        iwb iwbVar = this.h;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(nwb.Di, iwbVar);
        int f = vo2.f(1.0f - this.V, w0, w02);
        int f2 = vo2.f(this.V, w0, w02);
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
        ArrayList l = xi7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = xi7.w5;
            if ((intValue & 512) > 0) {
                xi7.s1(this.e).j4.y(-j, false);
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
        nn0 nn0Var = this.N;
        float f = nn0Var.e;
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
        float f2 = 1.0f - nn0Var.e;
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
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(t9c.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.X1(h(t9c.a), -bm.M(43.0f), 0));
        }
    }

    public t9c getCurrentTabsPosition() {
        return this.U ? t9c.b : this.T ? t9c.c : t9c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(t9c t9cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (t9cVar == t9c.b) {
            return this.V * f;
        }
        if ((t9cVar != t9c.a || this.T) && !(t9cVar == t9c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                l9c l9cVar = this.y;
                if (i >= l9cVar.getChildCount()) {
                    break;
                }
                sgc G = l9cVar.h3.G(RecyclerView.S(l9cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                n9c n9cVar = this.K;
                if (i2 >= n9cVar.getChildCount()) {
                    break;
                }
                sgc G2 = n9cVar.h3.G(RecyclerView.S(n9cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        f7c f7cVar = xi7.s1(this.e).j4;
        long j = this.f;
        if (f7cVar.e(-j)) {
            return;
        }
        f7cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            zkc zkcVar = this.j0;
            if (zkcVar != null) {
                zkcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        zkc zkcVar2 = this.h0;
        if (zkcVar2 != null) {
            zkcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        xi7 xi7Var;
        final x9c x9cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final x9c x9cVar2;
        final wz5 wz5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        xi7 s1 = xi7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        kw1 kw1Var = this.s;
        final wz5 L = wz5.L(kw1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (we2.p0(M03)) {
            long n = gi3.n(tL_forumTopic.from_id);
            if (n == 0 || !we2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            wz5Var = L;
            wz5Var.b(R.drawable.msg_clear, kh6.M0(2131752047, null), new g99((Object) this, (Object) wz5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (we2.p0(chat) && we2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = xi7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = xi7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && we2.w(2, M04)) {
                wz5Var.b(R.drawable.msg_remove, kh6.M0(2131753711, null), null, false);
                c8 B = wz5Var.B();
                B.setVisibility(8);
                xi7 s12 = xi7.s1(i6);
                zx5 zx5Var = new zx5(this, B, wz5Var, j2, X12, M04, (byte) 3);
                wz5Var = wz5Var;
                s12.K0(M04, X12, zx5Var);
            }
            x9cVar2 = this;
        } else {
            if (we2.y(15, M03) || bkc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751410;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751411;
                }
                xi7Var = s1;
                x9cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, kh6.M0(i2, null), new x0b((Object) this, (Object) L, (Object) xi7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, kh6.M0(2131750663, null), new g9c(x9cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                xi7Var = s1;
                x9cVar = this;
            }
            if (we2.y(i3, M03) || bkc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, kh6.M0(2131751174, null), new Runnable(x9cVar) { // from class: h9c
                    public final /* synthetic */ x9c b;

                    {
                        this.b = x9cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        wz5 wz5Var2 = L;
                        switch (b4) {
                            case 0:
                                wz5Var2.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                wz5Var2.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                wz5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = kw1Var.getCurrentAccount();
            iwb resourceProvider = kw1Var.getResourceProvider();
            long j5 = x9cVar.f;
            ge2 ge2Var = new ge2(L, currentAccount, j5, j4, kw1Var, resourceProvider);
            wz5 M = L.M();
            M.b(R.drawable.msg_arrow_back, kh6.M0(2131753741, null), new zo1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, kh6.M0(2131744939, null), new hg7(L, currentAccount, j5, j4, M, kw1Var, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, kh6.M0(2131748043, null), new av6((Object) L, (Object) resourceProvider, currentAccount, (Object) ge2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, kh6.M0(2131747583, null), new jz4((Object) L, j5, j4, (Object) kw1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new he2(L, currentAccount, j5, j4, kw1Var, resourceProvider), false);
            new ie2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = x9cVar.f;
            xi7 xi7Var2 = xi7Var;
            if (xi7Var2.p2(j7, j6, null)) {
                M0 = kh6.M0(2131743437, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = kh6.M0(2131748049, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            x9cVar2 = this;
            wz5Var = L;
            wz5Var.b(i7, M0, new q4b(x9cVar2, xi7Var2, tL_forumTopic, L, M, (byte) 10), false);
            if (!we2.i(i6, chat2, tL_forumTopic) || bkc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = kh6.M0(2131745747, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = kh6.M0(2131751997, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                wz5Var.b(i5, M02, new Runnable(x9cVar2) { // from class: h9c
                    public final /* synthetic */ x9c b;

                    {
                        this.b = x9cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        wz5 wz5Var2 = wz5Var;
                        switch (b4) {
                            case 0:
                                wz5Var2.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                wz5Var2.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                wz5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (we2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                wz5Var.b(R.drawable.msg_delete, kh6.J0(b, "DeleteTopics"), new Runnable(x9cVar2) { // from class: h9c
                    public final /* synthetic */ x9c b;

                    {
                        this.b = x9cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        wz5 wz5Var2 = wz5Var;
                        switch (b42) {
                            case 0:
                                wz5Var2.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                wz5Var2.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                wz5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof s9c;
        iwb iwbVar = x9cVar2.h;
        if (z3) {
            o9c o9cVar = new o9c();
            Paint paint = new Paint(1);
            o9cVar.a = paint;
            o9cVar.b = new RectF();
            paint.setColor(nwb.w0(nwb.G8, iwbVar));
            wz5Var.Z(o9cVar);
            wz5Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            wz5Var.Z(nwb.b0(bm.M(16.0f), nwb.w0(nwb.d6, iwbVar)));
            wz5Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int w0 = nwb.w0(nwb.d6, iwbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(w0);
            wz5Var.Z(shapeDrawable);
        }
        wz5Var.c0();
        return true;
    }

    public final void m() {
        mq1 mq1Var = this.S;
        if (mq1Var != null) {
            mq1Var.run();
        }
        f();
        float h = h(t9c.b);
        float X1 = bm.X1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = nwb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        iwb iwbVar = this.h;
        lxb.s(imageView, i, iwbVar, mode);
        lxb.s(this.G, i, iwbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        l9c l9cVar = this.y;
        boolean canScrollHorizontally = l9cVar.canScrollHorizontally(-1);
        l9cVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            l9cVar.z0(0);
        }
        n9c n9cVar = this.K;
        boolean canScrollVertically = n9cVar.canScrollVertically(-1);
        n9cVar.h3.O(true);
        if (!canScrollVertically) {
            n9cVar.z0(0);
        }
        bm.f3(new g9c(this, b));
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
        l9c l9cVar = this.y;
        l9cVar.h3.O(true);
        l9cVar.invalidate();
        this.K.h3.O(true);
        w9c w9cVar = this.E;
        if (w9cVar != null) {
            w9cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(zkc zkcVar) {
        this.j0 = zkcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(zkc zkcVar) {
        this.h0 = zkcVar;
    }

    public void setSideMenuBackgroundDrawable(qm0 qm0Var) {
        this.O = qm0Var;
        qm0Var.s(bm.M(16.0f));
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

    public void setTopMenuBackgroundDrawable(qm0 qm0Var) {
        this.P = qm0Var;
        qm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        m();
    }

    @Override // fwb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
