// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zn7 extends e implements jk6, ap7, f4d {
    public static final bb4 i0 = new bb4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public ot8 H;
    public d51 I;
    public Boolean J;
    public qn7 K;
    public doa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public hn7 R;
    public coa S;
    public boolean T;
    public final xn7 U;
    public final HashMap V;
    public final HashMap W;
    public final tn7[] X;
    public final za4[] Y;
    public final hn7 Z;
    public l05 a;
    public final jb4 a0;
    public final wn7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public j49 d0;
    public final HashSet e;
    public j49 e0;
    public boolean f;
    public final HashMap f0;
    public final int[] g0;
    public boolean h;
    public sb h0;
    public boolean n;
    public boolean r;
    public boolean s;
    public kr1 w;
    public pn7 x;
    public qj3 y;

    public zn7() {
        super(null);
        byte b = 0;
        byte b2 = 2;
        this.b = new wn7[]{new wn7(), new wn7(), new wn7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = ce7.e1().getBoolean("news_expanded", false);
        this.T = z;
        float f = z ? 1.0f : 0.0f;
        this.U = new xn7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new tn7[3];
        this.Y = new za4[3];
        this.Z = new hn7(this, b2);
        this.a0 = new jb4(new bv3((byte) 21), new ua4(ab4.i(this.currentAccount), b));
        this.f0 = new HashMap();
        this.g0 = new int[]{-1, -1, -1};
    }

    public static String E0(int i, y57 y57Var) {
        return i + "_" + y57.B0(y57Var.k) + "_" + y57Var.e1();
    }

    public static String H0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(y57.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void P0(wn7 wn7Var) {
        vn7 vn7Var = wn7Var.f;
        if (vn7Var != null) {
            vn7Var.g3.O(true);
        }
    }

    public static void e0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t43.h).withEndAction(z ? null : new vi7(viewGroup, (byte) 6)).start();
    }

    public static void f0(wn7 wn7Var, List list, bb4 bb4Var) {
        HashMap hashMap = wn7Var.d;
        if (bb4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H0(message))) {
                    hashMap.put(H0(message), bb4Var);
                }
            }
        }
    }

    public static float s0(View view, float f) {
        int height;
        if (view instanceof la4) {
            la4 la4Var = (la4) view;
            if (f < 0.0f) {
                f = la4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), la4Var.V, la4Var.W);
        } else {
            if (view instanceof w94) {
                w94 w94Var = (w94) view;
                if (f < 0.0f) {
                    w94Var.b();
                }
                throw null;
            }
            height = view.getHeight();
        }
        return height;
    }

    @Override // jk6
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    public final void A0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new in7(this, (byte) 0)), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        sa4 sa4Var;
        wn7 wn7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (wn7Var.k) {
            wn7Var.o |= z;
            return;
        }
        if (z || !wn7Var.m) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.Q)) {
                    return;
                }
                if (!z && (this.R != null || !wn7Var.l)) {
                    return;
                }
            }
            String str = this.Q;
            wn7Var.p = z;
            wn7Var.q = z;
            if (z && (sa4Var = wn7Var.h) != null) {
                sa4Var.setRefreshing(true);
            }
            wn7Var.k = true;
            wn7Var.n = false;
            P0(wn7Var);
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : wn7Var.r;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new yb7(this, wn7Var, i, str, z)), this.classGuid);
        }
    }

    public final void C0(wn7 wn7Var) {
        vn7 vn7Var;
        int i;
        int i2;
        int i3;
        if (this.h || (vn7Var = wn7Var.f) == null) {
            return;
        }
        int K0 = vn7Var.f3.K0();
        int M0 = wn7Var.f.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                tac G = wn7Var.f.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof y57) {
                        TLRPC.Message message2 = ((y57) obj).k;
                        if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                int i4 = message.date;
                feedPosition.date = i4;
                feedPosition.peer = message.peer_id;
                int i5 = message.id;
                feedPosition.id = i5;
                TL_feed.FeedPosition feedPosition2 = wn7Var.s;
                if (feedPosition2 == null || i4 > (i = feedPosition2.date) || (i4 == i && i5 > feedPosition2.id)) {
                    wn7Var.s = feedPosition;
                    jn7 jn7Var = wn7Var.t;
                    if (jn7Var != null) {
                        gl.r(jn7Var);
                    }
                    jn7 jn7Var2 = new jn7(this, wn7Var, (byte) 1);
                    wn7Var.t = jn7Var2;
                    gl.e3(jn7Var2, 500L);
                }
            }
        }
    }

    public final void D0() {
        View m;
        int i = 0;
        while (true) {
            wn7[] wn7VarArr = this.b;
            if (i >= wn7VarArr.length) {
                return;
            }
            vn7 vn7Var = wn7VarArr[i].f;
            if (vn7Var != null) {
                for (int i2 = 0; i2 < vn7Var.getChildCount(); i2++) {
                    View childAt = vn7Var.getChildAt(i2);
                    if (childAt instanceof la4) {
                        ((la4) childAt).s();
                    }
                }
                tn7 tn7Var = this.X[i];
                vn7 vn7Var2 = wn7VarArr[i].f;
                if (tn7Var != null && vn7Var2 != null && (m = vn7Var2.f3.m(tn7Var.e)) != null) {
                    if (!tn7Var.d) {
                        tn7Var.b = Math.round(r5) - ((tn7Var.f + tn7Var.g) - (s0(m, this.U.b) / 2.0f));
                        tn7Var.d = true;
                    }
                    float s0 = ((tn7Var.f + tn7Var.g) - (s0(m, -1.0f) / 2.0f)) + tn7Var.b;
                    tn7Var.a = s0;
                    tn7Var.c = true;
                    vn7Var2.f3.g1(tn7Var.e, Math.round(s0));
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(int i) {
        ccc cccVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<y57> arrayList;
        TLRPC.PhotoSize x;
        ka4 ka4Var;
        if (this.h || i < 0) {
            return;
        }
        wn7[] wn7VarArr = this.b;
        if (i < wn7VarArr.length) {
            wn7 wn7Var = wn7VarArr[i];
            vn7 vn7Var = wn7Var.f;
            ArrayList arrayList2 = wn7Var.a;
            if (vn7Var == null || (cccVar = vn7Var.g3) == null || arrayList2.isEmpty() || (M0 = vn7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.g0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    tac G = cccVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof y57) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    i3 = -1;
                                    break;
                                } else if (arrayList2.get(i3) == obj) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 >= 0) {
                                i2 = i3 + 1;
                            }
                        }
                    }
                    M0--;
                }
                i2 = 0;
                tc4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof y57) {
                        i4++;
                        y57 y57Var = (y57) obj2;
                        ArrayList arrayList3 = (ArrayList) wn7Var.c.get(y57Var);
                        xn7 xn7Var = (xn7) this.V.get(E0(i, y57Var));
                        if (xn7Var == null) {
                            xn7Var = this.U;
                        }
                        boolean z2 = xn7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(y57Var);
                        ?? r9 = z;
                        for (y57 y57Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = la4.o0;
                                int Z0 = z2 ? gl.Z0(z) : gl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo m = la4.m(y57Var2);
                                wn7 wn7Var2 = wn7Var;
                                if (m != null) {
                                    TLRPC.PhotoSize x2 = tc4.x(m.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        ka4Var = new ka4(io5.i(x2, m), x2);
                                    }
                                    ka4Var = null;
                                } else {
                                    TLRPC.Document F0 = y57Var2.F0();
                                    if (F0 != null && (x = tc4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        ka4Var = new ka4(io5.c(x, F0), x);
                                    }
                                    ka4Var = null;
                                }
                                if (ka4Var == null) {
                                    wn7Var = wn7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = ka4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = tc4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.f0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!tc4.K(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new yn7(y57Var, photoSize, i));
                                                fileLoader.W(ka4Var.a, y57Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    wn7Var = wn7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    wn7Var = wn7Var;
                    z = false;
                }
            }
        }
    }

    public final void G0(cv1 cv1Var, int i, y57 y57Var) {
        db4 m0 = m0(i, y57Var, "open_post", null);
        bb4 bb4Var = m0.f;
        if (bb4Var != null) {
            cv1Var.zb = new uy0(bb4Var, new int[]{m0.d}, y57Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cv1Var.Ab = m0;
    }

    public final void I0(db4 db4Var) {
        this.a0.b();
        String i = ab4.i(this.currentAccount);
        if (i != null) {
            ab4.e.postRunnable(new ta4(i, db4Var, (byte) 0));
        }
    }

    public final void J0() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        Q0(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new zm7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    public final void K0(String str) {
        if (str.equals(this.Q)) {
            return;
        }
        this.Q = str;
        wn7[] wn7VarArr = this.b;
        wn7 wn7Var = wn7VarArr[2];
        hn7 hn7Var = this.R;
        if (hn7Var != null) {
            gl.r(hn7Var);
        }
        this.R = null;
        wn7Var.a.clear();
        wn7Var.b.clear();
        wn7Var.c.clear();
        wn7Var.d.clear();
        h0(2);
        wn7Var.e.clear();
        wn7Var.i = null;
        byte b = 0;
        wn7Var.l = false;
        wn7Var.n = false;
        wn7Var.m = false;
        wn7Var.o = false;
        P0(wn7Var);
        boolean z = this.M && !TextUtils.isEmpty(this.Q);
        if (this.N != z) {
            this.N = z;
            vn7 vn7Var = wn7VarArr[2].f;
            e0(this.w, !z);
            e0(vn7Var, z);
            if (z) {
                vn7Var.y0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new gn7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hn7 hn7Var2 = new hn7(this, b);
        this.R = hn7Var2;
        gl.e3(hn7Var2, 500L);
    }

    public final float L0(int i) {
        vn7 vn7Var;
        View m;
        int M = gl.M(48.0f);
        if (i < 0 || i >= 2 || (vn7Var = this.b[i].f) == null || vn7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (vn7Var.f3.K0() > 0 || (m = vn7Var.f3.m(0)) == null) ? M : Math.max(0, Math.min(M, vn7Var.getPaddingTop() - m.getTop()));
    }

    public final void M0(int i, y57 y57Var, boolean z) {
        I0(m0(i, y57Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            ks2.v(null, 2131747982, e31.b0(this), R.raw.news_thumb_up, 36);
        } else {
            gl.e3(new oe7((Object) this, (Object) this.b[i], (Object) y57Var, (byte) 11), 420L);
            ks2.v(null, 2131747977, e31.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void N0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof kk6) {
                    ((kk6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override // f4d
    public final void O() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        Q0(false);
    }

    public final void O0(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            K0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new gn7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(t43.h);
        this.F.start();
    }

    @Override // f4d
    public final View Q() {
        return this.fragmentView;
    }

    public final void Q0(boolean z) {
        int q0;
        boolean u0 = u0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != u0) {
                this.J = Boolean.valueOf(u0);
                this.H.animate().cancel();
                ot8 ot8Var = this.H;
                if (!z) {
                    ot8Var.setAlpha(u0 ? 1.0f : 0.0f);
                    this.H.setScaleX(u0 ? 1.0f : 0.7f);
                    this.H.setScaleY(u0 ? 1.0f : 0.7f);
                    this.H.setTranslationY(u0 ? 0.0f : gl.M(10.0f));
                    this.H.setVisibility(u0 ? 0 : 8);
                } else if (u0) {
                    if (ot8Var.getVisibility() != 0) {
                        this.H.setAlpha(0.0f);
                        this.H.setScaleX(0.7f);
                        this.H.setScaleY(0.7f);
                        this.H.setTranslationY(gl.M(10.0f));
                    }
                    this.H.setVisibility(0);
                    this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
                } else {
                    ot8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(t43.h).withEndAction(new hn7(this, (byte) 3)).start();
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            d51 d51Var = this.I;
            HashSet hashSet = this.d;
            d51Var.c(hashSet.size(), z);
            this.H.setContentDescription(sc6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i = 0;
        while (true) {
            wn7[] wn7VarArr = this.b;
            if (i >= wn7VarArr.length) {
                return;
            }
            wn7 wn7Var = wn7VarArr[i];
            if (wn7Var.f != null && wn7Var.f.getPaddingBottom() != (q0 = q0(i))) {
                vn7 vn7Var = wn7Var.f;
                vn7Var.setPadding(0, vn7Var.getPaddingTop(), 0, q0);
                ViewGroup viewGroup = wn7Var.i;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final void R0(boolean z) {
        doa doaVar = this.L;
        if (doaVar != null) {
            doaVar.setContentDescription(sc6.M0(this.T ? 2131747988 : 2131747985, null));
            m49 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.d0 == null) {
                j49 j49Var = new j49(R.raw.media_shrink, gl.M(24.0f), gl.M(24.0f));
                j49Var.M(iconView);
                j49Var.E(true);
                j49Var.h = true;
                j49Var.F(0);
                this.d0 = j49Var;
                j49 j49Var2 = new j49(R.raw.media_enlarge, gl.M(24.0f), gl.M(24.0f));
                j49Var2.M(iconView);
                j49Var2.E(true);
                j49Var2.h = true;
                j49Var2.F(0);
                this.e0 = j49Var2;
            }
            j49 j49Var3 = this.T ? this.e0 : this.d0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                j49Var3.stop();
                j49Var3.I(j49Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(j49Var3);
            } else {
                this.d0.H(0);
                this.e0.H(0);
                iconView.setImageDrawable(j49Var3);
                j49Var3.start();
            }
        }
    }

    public final void S0(int i) {
        wn7 wn7Var;
        String str;
        wn7 wn7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        vn7 vn7Var = wn7Var2.f;
        int i2 = 0;
        while (vn7Var != null && i2 < vn7Var.getChildCount()) {
            View childAt = vn7Var.getChildAt(i2);
            if (childAt instanceof la4) {
                la4 la4Var = (la4) childAt;
                if (la4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    y57 message = la4Var.getMessage();
                    float y = childAt.getY() + vn7Var.getTranslationY();
                    bb4 bb4Var = (bb4) wn7Var2.d.get(H0(message.k));
                    long B0 = y57.B0(message.k);
                    Integer num = (Integer) wn7Var2.e.get(H0(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = vn7Var.getPaddingTop();
                    wn7Var = wn7Var2;
                    float height2 = vn7Var.getHeight() - Math.max(vn7Var.getPaddingBottom(), this.O);
                    if (bb4Var == null) {
                        bb4Var = i0;
                    }
                    y57 message2 = la4Var.getMessage();
                    if (w0(i, message2)) {
                        xn7 xn7Var = (xn7) this.W.get(E0(i, message2));
                        str = (!la4Var.M || la4Var.b0 <= la4Var.c0 || (xn7Var != null && xn7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    cb4 a = sne.a(B0, intValue, j, y, height, paddingTop, height2, new bb4(bb4Var.a, bb4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    wn7Var2 = wn7Var;
                }
            }
            wn7Var = wn7Var2;
            i2++;
            wn7Var2 = wn7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    public final void T0() {
        kr1 kr1Var;
        if (this.y == null || (kr1Var = this.w) == null) {
            return;
        }
        int currentPosition = kr1Var.getCurrentPosition();
        float positionAnimated = this.w.getPositionAnimated();
        float f = currentPosition;
        float S1 = gl.S1(L0(currentPosition), L0(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = gl.M(48.0f);
        float p0 = (p0() - gl.M(9.0f)) - S1;
        float r0 = r0();
        this.y.setTranslationY(gl.S1(p0, r0, this.E));
        this.w.setTranslationY((r0 - p0) * this.E);
        float S12 = gl.S1(1.0f - (S1 / M), 1.0f, this.E);
        this.y.setAlpha(S12);
        this.y.setVisibility(S12 > 0.0f ? 0 : 4);
        this.y.setBlurredBackgroundVisibility(this.E);
        this.y.setTranslationZ(this.E > 0.0f ? gl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.E;
        pn7 pn7Var = this.x;
        if (pn7Var != null) {
            pn7Var.setAlpha(f2);
        }
        coa coaVar = this.S;
        if (coaVar != null) {
            coaVar.setAlpha(f2);
            this.S.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, jk6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        if (x0(z)) {
            return false;
        }
        if (!this.N) {
            kr1 kr1Var = this.w;
            if (kr1Var == null || kr1Var.s()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.w.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 12));
        coa v = this.simpleActionBar.v();
        this.S = v;
        byte b = 1;
        this.L = v.a(1, this.T ? R.drawable.news_compact : R.drawable.news_expanded);
        R0(false);
        f36 f36Var = new f36((byte) 5, context, this);
        gn6 gn6Var = new gn6(this, (byte) 18);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, gn6Var);
        int i = pqb.d6;
        nrb.h(i, getResourceProvider(), f36Var);
        this.fragmentView = f36Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        byte b2 = 4;
        kr1 kr1Var = new kr1(b2, context, this);
        this.w = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.w.setAdapter(new bn0(b3, context, this));
        f36Var.addView(this.w, que.e(-1, -1, ep7.D1));
        wn7[] wn7VarArr = this.b;
        wn7VarArr[2].f = l0(context, 2);
        wn7VarArr[2].f.setAlpha(0.0f);
        wn7VarArr[2].f.setVisibility(8);
        f36Var.addView(wn7VarArr[2].f, que.c(-1.0f, -1));
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        kr1 kr1Var2 = this.w;
        vna vnaVar = this.simpleActionBar;
        kqb kqbVar = this.resourceProvider;
        baseSimpleGlass.m = f36Var;
        baseSimpleGlass.n = kr1Var2;
        baseSimpleGlass.a.c(kr1Var2);
        baseSimpleGlass.j(f36Var, vnaVar, kqbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(awd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new dg0(this, f36Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        qn7 qn7Var = new qn7(this, context);
        this.K = qn7Var;
        qn7Var.setImportantForAccessibility(2);
        f36Var.addView(this.K, f36Var.indexOfChild(this.simpleActionBar), que.e(-1, 0, 48));
        qj3 qj3Var = new qj3(context, this.resourceProvider, b);
        qj3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        qj3Var.setPivotX(0.0f);
        qj3Var.setPivotY(0.0f);
        String M0 = sc6.M0(2131745556, null);
        l7 l7Var = qj3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(sc6.M0(2131745556, null));
        jl0 c = getBaseSimpleGlass().c.c(qj3Var, null, false);
        c.q(awd.n(this.resourceProvider));
        qj3Var.setupBlurredBackground(c);
        qj3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ts0(this, (byte) 15));
        qj3Var.setCloseButtonOnClickListener(new hn7(this, b2));
        qj3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new si6(this, b3));
        this.y = qj3Var;
        f36Var.addView(qj3Var, f36Var.indexOfChild(this.K), que.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        pn7 pn7Var = new pn7(context, this.resourceProvider);
        jl0 c2 = getBaseSimpleGlass().c.c(pn7Var, null, false);
        c2.q(awd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        pn7Var.setBlurredBackground(c2);
        pn7Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        pn7Var.setDelegate(new ui4((Object) this, (byte) 17));
        pn7Var.a(0, 0, sc6.M0(2131747984, null));
        pn7Var.a(1, 1, sc6.M0(2131754355, null));
        pn7Var.G.setItemAnimator(null);
        pn7Var.J.f();
        pn7Var.j(1.0f, 0);
        this.x = pn7Var;
        this.simpleActionBar.addView(pn7Var, que.e(-2, -2, 1));
        l05 l05Var = new l05();
        this.a = l05Var;
        l05Var.a(getThemedColor(i));
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        ot8 ot8Var = new ot8(context);
        this.H = ot8Var;
        jl0 c3 = ll0Var.c(ot8Var, new cl0(i, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.H.setBackground(c3);
        g1f.b(this.H, 0.02f, 1.2f);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.I = d51Var;
        d51Var.setUseWrapContent(true);
        this.I.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(sc6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, que.e(-2, -1, 17));
        this.H.setOnClickListener(new nn7(this, b));
        f36Var.addView(this.H, que.e(-2, 60, 81));
        Q0(false);
        A0();
        setBulletinDelegate(new s10(this, (byte) 13));
        return f36Var;
    }

    public final boolean d0(wn7 wn7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = y57.B0(message) + ":" + message.id;
            HashSet hashSet = wn7Var.b;
            ArrayList arrayList = wn7Var.a;
            if (hashSet.add(str)) {
                y57 y57Var = new y57(this.currentAccount, message, false, false);
                if (wn7Var == this.b[2]) {
                    y57Var.J5(this.Q, true);
                }
                HashMap hashMap = wn7Var.e;
                String H0 = H0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(H0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(H0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = y57.B0(y57Var.k);
                    long j = y57Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = wn7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof y57) {
                            y57 y57Var2 = (y57) obj;
                            TLRPC.Message message2 = y57Var2.k;
                            if (message2.grouped_id == j && y57.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(y57Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = me4.t(y57Var2);
                                }
                                arrayList2.add(y57Var);
                                Collections.sort(arrayList2, new am6((byte) 29));
                                if (!TextUtils.isEmpty(y57Var2.k.message) || TextUtils.isEmpty(y57Var.k.message)) {
                                    y57Var = y57Var2;
                                } else {
                                    identityHashMap.remove(y57Var2);
                                    arrayList.set(i2, y57Var);
                                }
                                identityHashMap.put(y57Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(y57Var);
                    return true;
                }
                arrayList.add(i, y57Var);
                return true;
            }
        }
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.Q) {
            B0(1, true);
            return;
        }
        if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
                return;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
            if (!fd2.V(M0) || fd2.r0(M0)) {
                return;
            }
            wn7 wn7Var = this.b[1];
            if (wn7Var.l) {
                if (wn7Var.k && wn7Var.p) {
                    return;
                }
                ArrayList arrayList = (ArrayList) objArr[1];
                vn7 vn7Var = wn7Var.f;
                boolean z = (vn7Var == null || vn7Var.canScrollVertically(-1)) ? false : true;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message = ((y57) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && d0(wn7Var, message, 0)) {
                        i3++;
                    }
                }
                if (i3 > 0) {
                    P0(wn7Var);
                    if (z) {
                        wn7Var.f.y0(0);
                    }
                }
            }
        }
    }

    public final void g0(db4 db4Var, boolean z, String str) {
        this.a0.a(db4Var, z, PhotoViewer.C0() && PhotoViewer.q0().V0());
        ab4.c(this.currentAccount, db4Var, str);
    }

    public final void h0(int i) {
        this.g0[i] = -1;
        wn7 wn7Var = this.b[i];
        Iterator it = this.f0.entrySet().iterator();
        while (it.hasNext()) {
            yn7 yn7Var = (yn7) ((Map.Entry) it.next()).getValue();
            if (yn7Var.c == i) {
                ArrayList arrayList = wn7Var.a;
                y57 y57Var = yn7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == y57Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(yn7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void i0() {
        qj3 qj3Var = this.y;
        if (qj3Var == null || !this.M) {
            return;
        }
        qj3Var.post(new vi7(qj3Var, (byte) 7));
        this.y.r.getText().clear();
        gl.u1(this.y.r);
        this.y.r.clearFocus();
        this.y.setCloseButtonVisible(false);
        O0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // jk6
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final FrameLayout j0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, que.e(-1, -2, 17));
        de0 de0Var = new de0(context);
        linearLayout.addView(de0Var, que.r(ep7.N1, ep7.N1, 1));
        ot6.d0(this.currentAccount).f2(de0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = km8.m(linearLayout, textView, que.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(sc6.M0(i == 1 ? 2131747993 : i == 2 ? 2131747994 : 2131747995, null));
        m.setTextSize(14.0f);
        nrb.X(m, pqb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, que.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final ah2 k0(Context context) {
        m49 m49Var = new m49(context);
        m49Var.f(R.raw.utyan_empty, ep7.N1, ep7.N1, null);
        m49Var.d();
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(sc6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        nrb.X(textView2, pqb.y6, getResourceProvider());
        textView2.setGravity(17);
        ah2 ah2Var = new ah2(context, textView, textView2, m49Var);
        ah2Var.setOrientation(1);
        ah2Var.setGravity(17);
        ah2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        ah2Var.addView(m49Var, que.t(ep7.N1, ep7.N1, 1, 0, 0, 0, 16));
        ah2Var.addView(textView, que.o(-1, -2));
        ah2Var.addView(textView2, que.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ah2Var;
    }

    public final vn7 l0(Context context, int i) {
        wn7 wn7Var = this.b[i];
        vn7 vn7Var = new vn7(this, context, i, new f((Object) this, i, (Object) wn7Var, (Object) context, (byte) 7), new af((Object) this, i, (Object) wn7Var, (byte) 10), new vg((Object) this, i, (byte) 16));
        vn7Var.setClipToPadding(false);
        vn7Var.setPadding(0, p0(), 0, q0(i));
        vn7Var.j(new rn7(this, i, vn7Var, wn7Var));
        this.glassEngine.b(vn7Var);
        return vn7Var;
    }

    public final db4 m0(int i, y57 y57Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k)));
        long B0 = y57.B0(y57Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        wn7[] wn7VarArr = this.b;
        Integer num = (Integer) wn7VarArr[i].e.get(H0(y57Var.k));
        return new db4(B0, j, num != null ? num.intValue() : y57Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (bb4) wn7VarArr[i].d.get(H0(y57Var.k)), ab4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout n0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(pqb.F8);
        int themedColor2 = getThemedColor(pqb.E8);
        int themedColor3 = getThemedColor(pqb.I5);
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 2) {
                return linearLayout;
            }
            boolean z = i2 == 0;
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(z ? R.drawable.msg_rate_up : R.drawable.msg_rate_down);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, que.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(sc6.M0(z ? 2131747983 : 2131747978, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, que.t(-2, -2, 1, 0, 3, 0, 0));
            float M = gl.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new qw2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, que.l(1.0f, 0, -1));
            i2++;
        }
    }

    @Override // f4d
    public final void o(i5d i5dVar) {
        int i = i5dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        Q0(false);
    }

    public final void o0(int i, y57 y57Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k)));
        if (TextUtils.isEmpty(fd2.K(M0, false))) {
            sb = null;
        } else {
            String K = fd2.K(getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k))), false);
            String k = b00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = b00.l(k, "c/");
                l.append(-y57.B0(y57Var.k));
                l.append("/");
                l.append(y57Var.e1());
                sb = l.toString();
            } else {
                StringBuilder p = km8.p(k, K, "/");
                p.append(y57Var.e1());
                sb = p.toString();
            }
        }
        xga xgaVar = new xga(getParentActivity(), arrayList, null, fd2.V(M0), sb, false, this.resourceProvider);
        xgaVar.n2 = new kp((Object) this, i, (Object) y57Var, (byte) 11);
        showDialog(xgaVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.M) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        i0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ep7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            za4[] za4VarArr = this.Y;
            if (i >= za4VarArr.length) {
                break;
            }
            za4VarArr[i] = new za4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        gl.e3(this.Z, 100L);
        String i2 = ab4.i(this.currentAccount);
        if (i2 != null) {
            ab4.e.postRunnable(new zu2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.f0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((yn7) it.next()).b);
        }
        hashMap.clear();
        t0();
        this.h = true;
        gl.r(this.Z);
        jb4 jb4Var = this.a0;
        jb4Var.e &= jb4Var.d;
        jb4Var.b();
        for (za4 za4Var : this.Y) {
            za4Var.a.b(false);
            za4Var.a();
        }
        hsa hsaVar = this.U.c;
        if (hsaVar != null) {
            hsaVar.d();
        }
        Iterator it2 = this.V.values().iterator();
        while (it2.hasNext()) {
            hsa hsaVar2 = ((xn7) it2.next()).c;
            if (hsaVar2 != null) {
                hsaVar2.d();
            }
        }
        Iterator it3 = this.W.values().iterator();
        while (it3.hasNext()) {
            hsa hsaVar3 = ((xn7) it3.next()).c;
            if (hsaVar3 != null) {
                hsaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        hn7 hn7Var = this.R;
        if (hn7Var != null) {
            gl.r(hn7Var);
        }
        getNotificationCenter().n(this, ep7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (wn7 wn7Var : this.b) {
            jn7 jn7Var = wn7Var.t;
            if (jn7Var != null) {
                gl.r(jn7Var);
                wn7Var.t.run();
            }
            wn7Var.f = null;
            wn7Var.g = null;
            wn7Var.h = null;
            wn7Var.i = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            l05 l05Var = this.a;
            if (l05Var != null) {
                l05Var.a(getThemedColor(pqb.d6));
            }
            qj3 qj3Var = this.y;
            if (qj3Var != null) {
                qj3Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            t0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.h0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        sb sbVar2 = this.h0;
        if (z) {
            f = 1.0f - f;
        }
        sbVar2.setAlpha(f);
    }

    public final int p0() {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (vnaVar.getOccupyStatusBar() ? gl.m : 0);
    }

    public final int q0(int i) {
        int M = gl.M((u0() ? 60 : 0) + 72) + this.G;
        return i == 2 ? Math.max(M, this.O) : M;
    }

    public final int r0() {
        vna vnaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + ((vnaVar == null || !vnaVar.getOccupyStatusBar()) ? 0 : gl.m);
    }

    public final void t0() {
        sb sbVar = this.h0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        this.h0.setVisibility(8);
        this.h0.setBackground(null);
        N0(true);
    }

    public final boolean u0() {
        if (this.f) {
            return true;
        }
        HashSet hashSet = this.d;
        return (hashSet.isEmpty() || hashSet.equals(this.e)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // jk6
    public final void v() {
        int currentPosition;
        wn7 wn7Var;
        vn7 vn7Var;
        if (this.N) {
            currentPosition = 2;
        } else {
            kr1 kr1Var = this.w;
            currentPosition = kr1Var != null ? kr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition < 0 || (vn7Var = (wn7Var = this.b[currentPosition]).f) == null) {
            return;
        }
        if (vn7Var.f3.K0() < 2) {
            wn7Var.f.B0(0);
            return;
        }
        this.X[currentPosition] = null;
        lx6 lx6Var = wn7Var.g;
        if (lx6Var == null) {
            vn7 vn7Var2 = wn7Var.f;
            lx6Var = new lx6(vn7Var2, vn7Var2.f3);
            wn7Var.g = lx6Var;
        }
        lx6Var.l(1);
        wn7Var.g.k(0, 0, false, false);
    }

    public final boolean w0(int i, y57 y57Var) {
        xn7 xn7Var = (xn7) this.V.get(E0(i, y57Var));
        return (xn7Var != null ? xn7Var.b : this.U.b) > 0.5f;
    }

    public final boolean x0(boolean z) {
        vn7 vn7Var;
        wn7 wn7Var;
        if (sc6.a0 != z) {
            return false;
        }
        boolean z2 = this.N;
        wn7[] wn7VarArr = this.b;
        if (z2) {
            wn7Var = wn7VarArr[2];
        } else {
            kr1 kr1Var = this.w;
            if (kr1Var == null) {
                vn7Var = null;
                return km8.A(vn7Var) && vn7Var.o3;
            }
            wn7Var = wn7VarArr[kr1Var.getCurrentPosition()];
        }
        vn7Var = wn7Var.f;
        if (km8.A(vn7Var)) {
            return false;
        }
    }

    public final Boolean y0(final int i, tac tacVar, View view) {
        gv5 gv5Var;
        boolean z;
        final zn7 zn7Var = this;
        if (view instanceof w94) {
            ((w94) view).a();
            return Boolean.TRUE;
        }
        Object obj = tacVar.H;
        if (!(obj instanceof y57) || !(view instanceof la4)) {
            return Boolean.FALSE;
        }
        la4 la4Var = (la4) view;
        final y57 y57Var = (y57) obj;
        ArrayList arrayList = (ArrayList) tacVar.I;
        xn7 xn7Var = (xn7) zn7Var.V.get(E0(i, y57Var));
        if (xn7Var == null) {
            xn7Var = zn7Var.U;
        }
        if (!xn7Var.b() && zn7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z2 = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(y57Var));
            }
            ArrayList arrayList2 = arrayList;
            if (zn7Var.w0(i, y57Var)) {
                final gv5 K = gv5.K(zn7Var, la4Var);
                if (z2) {
                    final byte b3 = 0;
                    Runnable runnable = new Runnable(zn7Var) { // from class: kn7
                        public final /* synthetic */ zn7 b;

                        {
                            this.b = zn7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            y57 y57Var2 = y57Var;
                            int i2 = i;
                            gv5 gv5Var2 = K;
                            zn7 zn7Var2 = this.b;
                            zn7Var2.getClass();
                            switch (b4) {
                                case 0:
                                    gv5Var2.v();
                                    zn7Var2.M0(i2, y57Var2, true);
                                    break;
                                default:
                                    gv5Var2.v();
                                    zn7Var2.M0(i2, y57Var2, false);
                                    break;
                            }
                        }
                    };
                    final byte b4 = 1;
                    zn7Var = this;
                    Runnable runnable2 = new Runnable(zn7Var) { // from class: kn7
                        public final /* synthetic */ zn7 b;

                        {
                            this.b = zn7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            y57 y57Var2 = y57Var;
                            int i2 = i;
                            gv5 gv5Var2 = K;
                            zn7 zn7Var2 = this.b;
                            zn7Var2.getClass();
                            switch (b42) {
                                case 0:
                                    gv5Var2.v();
                                    zn7Var2.M0(i2, y57Var2, true);
                                    break;
                                default:
                                    gv5Var2.v();
                                    zn7Var2.M0(i2, y57Var2, false);
                                    break;
                            }
                        }
                    };
                    gv5Var = K;
                    y57Var = y57Var;
                    gv5Var.q(zn7Var.n0(22, runnable, runnable2));
                    gv5Var.k();
                } else {
                    gv5Var = K;
                }
                gv5Var.b(R.drawable.msg_share, sc6.M0(2131745179, null), new ln7(zn7Var, i, y57Var, arrayList2, (byte) 0), false);
                int M = gl.M(16.0f) + gl.M(48.0f) + (z2 ? gl.M(72.0f) : 0);
                int[] iArr = new int[2];
                zn7Var.fragmentView.getLocationInWindow(iArr);
                int p0 = zn7Var.p0() + iArr[1];
                int M2 = gl.M(72.0f) + ((zn7Var.fragmentView.getRootView().getHeight() - iArr[1]) - zn7Var.fragmentView.getHeight()) + zn7Var.G;
                int height = (zn7Var.fragmentView.getRootView().getHeight() - p0) - M2;
                float w = uv6.w((height - M) - gl.M(16.0f), la4Var.getHeight(), (r5 - gl.M(16.0f)) / la4Var.getWidth(), 0.3f);
                float M3 = gl.M(22.0f) / w;
                gv5Var.Z(new un7(M3, w, zn7Var.getThemedColor(pqb.d6)));
                gv5Var.A = gl.M(22.0f);
                gv5Var.x = true;
                gv5Var.y = true;
                gv5Var.B = 0.5f;
                gv5Var.l = (int) M3;
                gv5Var.k = 0;
                gv5Var.u = true;
                gv5Var.v = true;
                gv5Var.Q = true;
                gv5Var.Z = w;
                gv5Var.Y = true;
                gv5Var.U = p0;
                gv5Var.V = M2;
                gv5Var.h0 = true;
                gv5Var.a0 = true;
                gv5Var.c0();
            } else if (zn7Var.getParentActivity() != null) {
                Point point = gl.q;
                if (point.x <= point.y) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -y57.B0(y57Var.k));
                    bundle.putInt("message_id", y57Var.e1());
                    if (zn7Var.getMessagesController().C(bundle, zn7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, zn7Var.resourceProvider, zn7Var.getParentActivity());
                        byte b5 = 12;
                        if (z2) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(zn7Var.n0(12, new Runnable(zn7Var) { // from class: mn7
                                public final /* synthetic */ zn7 b;

                                {
                                    this.b = zn7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b2;
                                    y57 y57Var2 = y57Var;
                                    int i2 = i;
                                    zn7 zn7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            zn7Var2.finishPreviewFragment();
                                            zn7Var2.M0(i2, y57Var2, true);
                                            break;
                                        default:
                                            zn7Var2.finishPreviewFragment();
                                            zn7Var2.M0(i2, y57Var2, false);
                                            break;
                                    }
                                }
                            }, new Runnable(zn7Var) { // from class: mn7
                                public final /* synthetic */ zn7 b;

                                {
                                    this.b = zn7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    y57 y57Var2 = y57Var;
                                    int i2 = i;
                                    zn7 zn7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            zn7Var2.finishPreviewFragment();
                                            zn7Var2.M0(i2, y57Var2, true);
                                            break;
                                        default:
                                            zn7Var2.finishPreviewFragment();
                                            zn7Var2.M0(i2, y57Var2, false);
                                            break;
                                    }
                                }
                            }), que.o(-1, 64));
                            z = true;
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(zn7Var.getParentActivity(), zn7Var.resourceProvider), que.o(-1, 8));
                        } else {
                            z = true;
                        }
                        String M0 = sc6.M0(2131745179, null);
                        ln7 ln7Var = new ln7(zn7Var, i, y57Var, arrayList2, (byte) 1);
                        a8 a8Var = new a8(0, zn7Var.resourceProvider, zn7Var.getParentActivity(), !z2, true);
                        a8Var.j(M0, R.drawable.msg_share, null);
                        a8Var.setMinimumWidth(ep7.p2);
                        a8Var.setOnClickListener(new vw5(zn7Var, ln7Var, b5));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        try {
                            View view2 = zn7Var.fragmentView;
                            if (view2 != null) {
                                view2.performHapticFeedback(3, 2);
                            }
                        } catch (Exception unused) {
                        }
                        View view3 = zn7Var.fragmentView;
                        if (view3 != null && view3.getWidth() != 0) {
                            if (zn7Var.h0 == null) {
                                sb sbVar = new sb((byte) 22, zn7Var.getParentActivity(), zn7Var);
                                zn7Var.h0 = sbVar;
                                sbVar.setForeground(new ColorDrawable(en2.o(zn7Var.getThemedColor(pqb.d6), 100)));
                                zn7Var.h0.setImportantForAccessibility(2);
                                zn7Var.h0.setOnClickListener(new nn7(zn7Var, (byte) 0));
                                ((FrameLayout) zn7Var.fragmentView).addView(zn7Var.h0, que.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (zn7Var.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (zn7Var.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(zn7Var.getThemedColor(pqb.d6));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            zn7Var.h0.setVisibility(8);
                            zn7Var.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ep7.J2));
                            zn7Var.h0.setBackground(new BitmapDrawable(zn7Var.getParentActivity().getResources(), createBitmap));
                            zn7Var.h0.setAlpha(0.0f);
                            zn7Var.h0.setVisibility(0);
                            zn7Var.h0.bringToFront();
                            zn7Var.N0(false);
                        }
                        cv1 cv1Var = new cv1(bundle);
                        if (zn7Var.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                            cv1Var.ha = z;
                        } else {
                            zn7Var.t0();
                        }
                    }
                }
            }
        }
        return Boolean.TRUE;
    }

    public final /* synthetic */ void z0() {
        this.glassEngine.g();
    }

    @Override // f4d
    public final void w() {
    }
}
