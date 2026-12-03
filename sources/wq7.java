// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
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
import androidx.recyclerview.widget.RecyclerView;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wq7 extends e implements dn6, zr7, a8d {
    public static final wc4 l0 = new wc4(null, 0, null);
    public el3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public rw8 I;
    public a61 J;
    public Boolean K;
    public mq7 L;
    public hra M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public zp7 S;
    public gra T;
    public boolean U;
    public final uq7 V;
    public final HashMap W;
    public final HashMap X;
    public final pq7[] Y;
    public final uc4[] Z;
    public x25 a;
    public final zp7 a0;
    public final tq7[] b;
    public final fd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final yq7[] f0;
    public k79 g0;
    public boolean h;
    public k79 h0;
    public final HashMap i0;
    public final int[] j0;
    public tb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public is1 x;
    public kq7 y;

    public wq7() {
        super(null);
        byte b = 0;
        this.b = new tq7[]{new tq7(), new tq7(), new tq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = lka.R0;
        this.R = "";
        boolean z = yg7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new uq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new pq7[3];
        this.Z = new uc4[3];
        this.a0 = new zp7(this, (byte) 7);
        this.b0 = new fd4(new xt3((byte) 23), new pc4(vc4.i(this.currentAccount), b));
        this.e0 = -1;
        this.f0 = new yq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static boolean C0(tq7 tq7Var) {
        ArrayList arrayList = tq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static float D0(View view, float f) {
        int height;
        if (view instanceof gc4) {
            gc4 gc4Var = (gc4) view;
            if (f < 0.0f) {
                f = gc4Var.getProgress();
            }
            height = ol.V1(Math.max(0.0f, Math.min(1.0f, f)), gc4Var.W, gc4Var.a0);
        } else {
            if (view instanceof rb4) {
                rb4 rb4Var = (rb4) view;
                if (f < 0.0f) {
                    f = rb4Var.getProgress();
                }
                return (1.0f - rb4Var.g0) * ol.V1(Math.max(0.0f, Math.min(1.0f, f)), rb4Var.S.p, rb4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean I0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static TLRPC.Message Y0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.Message message = (TLRPC.Message) obj;
            if (message != null && !TextUtils.isEmpty(message.message)) {
                return message;
            }
        }
        return (TLRPC.Message) arrayList.get(0);
    }

    public static String a1(int i, s87 s87Var) {
        return i + "_" + s87.B0(s87Var.k) + "_" + s87Var.e1();
    }

    public static String d1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(s87.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void h0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(j63.h).withEndAction(z ? null : new nf7(viewGroup, (byte) 9)).start();
    }

    public static void i0(tq7 tq7Var, List list, wc4 wc4Var) {
        HashMap hashMap = tq7Var.d;
        if (wc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(d1(message))) {
                    hashMap.put(d1(message), wc4Var);
                }
            }
        }
    }

    public static void q1(tq7 tq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = tq7Var.a;
            HashSet hashSet = tq7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof s87) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                s87 s87Var = (s87) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) tq7Var.c.remove(s87Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        s87 s87Var2 = (s87) obj;
                        if (s87Var2 != null && s87Var2.k != null) {
                            hashSet.remove(s87.B0(s87Var2.k) + ":" + s87Var2.k.id);
                        }
                    }
                } else if (s87Var.k != null) {
                    hashSet.remove(s87.B0(s87Var.k) + ":" + s87Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static void r1(tq7 tq7Var) {
        sq7 sq7Var = tq7Var.g;
        if (sq7Var != null) {
            sq7Var.g3.O(true);
        }
    }

    @Override // dn6
    public final a35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        ara araVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - ol.M(48.0f)) / 2) + ((araVar == null || !araVar.getOccupyStatusBar()) ? 0 : ol.m);
    }

    public final void B0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void E0() {
        tb tbVar = this.k0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        this.k0.setVisibility(8);
        this.k0.setBackground(null);
        m1(true);
    }

    public final boolean F0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        tq7 tq7Var = this.b[i];
        if ((i != 2 && !tq7Var.A) || !tq7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !tq7Var.x) {
            return tq7Var.s || !tq7Var.t;
        }
        return false;
    }

    public final boolean G0() {
        is1 is1Var;
        if (!this.N && ((is1Var = this.x) == null || is1Var.getCurrentPosition() == 0)) {
            if (this.f) {
                return true;
            }
            if (C0(this.b[0]) && !this.c.isEmpty()) {
                HashSet hashSet = this.d;
                if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dn6
    public final void H() {
        m0();
        is1 is1Var = this.x;
        if (is1Var != null) {
            U0(is1Var.getCurrentPosition());
        }
    }

    public final boolean H0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((uq7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((uq7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean J0(int i, s87 s87Var) {
        uq7 uq7Var = (uq7) this.W.get(a1(i, s87Var));
        return (uq7Var != null ? uq7Var.b : this.V.b) > 0.5f;
    }

    public final boolean K0(boolean z) {
        sq7 sq7Var;
        tq7 tq7Var;
        if (of6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        tq7[] tq7VarArr = this.b;
        if (z2) {
            tq7Var = tq7VarArr[2];
        } else {
            is1 is1Var = this.x;
            if (is1Var == null) {
                sq7Var = null;
                return np8.A(sq7Var) && sq7Var.o3;
            }
            tq7Var = tq7VarArr[is1Var.getCurrentPosition()];
        }
        sq7Var = tq7Var.g;
        if (np8.A(sq7Var)) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0185, code lost:
    
        if (r19 != 2) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(int i, tq7 tq7Var, Context context, ArrayList arrayList) {
        int i2;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        yq7 f0 = f0(i);
        boolean z3 = f0 != null;
        HashMap hashMap = new HashMap();
        if (f0 != null) {
            ArrayList arrayList3 = f0.d;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                xq7 xq7Var = (xq7) obj;
                if (!xq7Var.j && (str = xq7Var.i) != null) {
                    hashMap.put(str, xq7Var);
                }
            }
        }
        qb4 qb4Var = new qb4();
        qb4Var.a = z3;
        qb4Var.c = mmd.c[0];
        qb4Var.d = false;
        qb4Var.b = (byte) 4;
        ArrayList arrayList4 = tq7Var.a;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            if (obj2 instanceof s87) {
                s87 s87Var = (s87) obj2;
                ArrayList arrayList5 = (ArrayList) tq7Var.c.get(s87Var);
                int i5 = bc4.b;
                bec L = bec.L(bc4.class);
                L.H = s87Var;
                L.I = arrayList5 == null ? null : new ArrayList(arrayList5);
                L.d = s87Var.e1();
                arrayList2 = arrayList4;
                L.C = s87.B0(s87Var.k);
                arrayList.add(L);
                xq7 xq7Var2 = (!z3 || hashMap.isEmpty()) ? null : (xq7) hashMap.get(d1(s87Var.k));
                if (xq7Var2 != null) {
                    int i6 = nb4.b;
                    bec L2 = bec.L(nb4.class);
                    L2.H = xq7Var2;
                    L2.I = qb4Var;
                    z2 = z3;
                    L2.d = (int) (-(xq7Var2.a + 1000));
                    arrayList.add(L2);
                } else {
                    z2 = z3;
                }
            } else {
                z2 = z3;
                arrayList2 = arrayList4;
                ArrayList arrayList6 = this.c;
                if (!arrayList6.isEmpty()) {
                    km7 km7Var = new km7(this, (byte) 4);
                    int i7 = sb4.b;
                    bec L3 = bec.L(sb4.class);
                    L3.H = new tb4(arrayList6, this.d, km7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(bec.e(-2, of6.M0(2131745766, null)));
                }
            }
            arrayList4 = arrayList2;
            z3 = z2;
        }
        if (F0(i)) {
            if (tq7Var.q == null) {
                kn4 kn4Var = new kn4(context, this.resourceProvider);
                tq7Var.q = kn4Var;
                kn4Var.setViewType(39);
                z = false;
                tq7Var.q.setIsSingleCell(false);
            } else {
                z = false;
            }
            arrayList.add(bec.r(tq7Var.q, z));
        } else if ((i == 2 || (!tq7Var.x && tq7Var.A)) && (tq7Var.s || !tq7Var.t)) {
            arrayList.add(bec.q(-10, 39));
        } else if (tq7Var.v) {
            ViewGroup viewGroup = tq7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? q0(context) : p0(context, tq7Var.r);
                tq7Var.p = viewGroup;
            }
            arrayList.add(bec.r(viewGroup, true));
        } else if (!tq7Var.s && tq7Var.t) {
            if (!arrayList.isEmpty()) {
                i2 = tq7Var.u ? 2 : 2;
            }
            if (tq7Var.p == null) {
                tq7Var.p = i == i2 ? q0(context) : p0(context, tq7Var.r);
            }
            if (arrayList.isEmpty()) {
                arrayList.add(bec.r(tq7Var.p, true));
            } else {
                ((bec) z00.g(1, arrayList)).j = true;
                ViewGroup viewGroup2 = tq7Var.p;
                bec becVar = new bec(-1);
                becVar.c = viewGroup2;
                becVar.A = -2;
                arrayList.add(becVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((bec) z00.g(1, arrayList)).j = true;
    }

    public final void M0(int i, tq7 tq7Var, bec becVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof rb4) {
            rb4 rb4Var = (rb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = rb4Var.Q;
            ob4 ob4Var = rb4Var.S;
            float f4 = ob4Var.i;
            ob4 ob4Var2 = rb4Var.T;
            float S1 = ol.S1(f4, ob4Var2.i, f3);
            float S12 = ol.S1(ob4Var.j, ob4Var2.j, f3);
            RectF rectF = rb4Var.y;
            rectF.set(S1 - ol.M(8.0f), S12 - ol.M(16.0f), S1 + rb4Var.b0 + ol.M(8.0f), S12 + ol.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && rb4Var.K.b != 4) {
                rb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!rb4Var.a() || rb4Var.K.b != 3 || !rb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = ob4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        rb4.l(f3, rectF, ob4Var.e[i3], rectFArr[i3]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i2 = i3 + 10;
                            break;
                        }
                        i3++;
                    }
                } else {
                    i2 = 2;
                }
            }
            if (i2 == 1) {
                o1(rb4Var);
                return;
            }
            if (i2 == 1) {
                qh5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            xq7 ad = rb4Var.getAd();
            if (ad != null) {
                X0(ad);
                return;
            }
            return;
        }
        Object obj = becVar.H;
        int i4 = -1;
        if (!(obj instanceof s87)) {
            int i5 = becVar.d;
            if (i5 == -1) {
                S0(i, tq7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    R0();
                    return;
                }
                return;
            }
        }
        s87 s87Var = (s87) obj;
        gc4 gc4Var = view instanceof gc4 ? (gc4) view : null;
        if (gc4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            zb4 zb4Var = gc4Var.E;
            if (gc4Var.T >= 1.0f && zb4Var.getVisibility() == 0 && floatValue4 >= zb4Var.getTop() && floatValue4 <= zb4Var.getBottom()) {
                float scrollX = (floatValue3 + zb4Var.getScrollX()) - gc4.j();
                int i6 = 0;
                while (true) {
                    int[] iArr = gc4Var.h0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + gc4Var.i0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(gc4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = vc4.f((s87) arrayList.get(i4));
            s87 message = gc4Var.getMessage();
            yc4 t0 = f5 != null ? t0(i, message, "open_media", f5) : null;
            s87 s87Var2 = (s87) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, s87.B0(s87Var2.k), 0L, 0L, new jq7(this, i, message)) || t0 == null) {
                return;
            }
            j0(t0, true, null);
            return;
        }
        if (gc4Var != null && gc4Var.T > 0.5f && gc4Var.N && gc4Var.d0 > gc4Var.e0 && gc4Var.U < 1.0f) {
            String a1 = a1(i, s87Var);
            HashMap hashMap = this.X;
            uq7 uq7Var = (uq7) hashMap.get(a1);
            if (uq7Var == null || uq7Var.b < 1.0f) {
                e1(t0(i, s87Var, "expand", null));
            }
            if (uq7Var == null) {
                uq7Var = new uq7(this, 0.0f, 0.0f);
                hashMap.put(a1, uq7Var);
            }
            uq7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = s87.B0(s87Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", s87Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            bw1 bw1Var = new bw1(bundle);
            bw1Var.vb = s87Var;
            this.b0.b();
            c1(bw1Var, i, s87Var);
            presentFragment(bw1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean N0(final int i, bec becVar, View view) {
        by5 by5Var;
        boolean z;
        byte b;
        final wq7 wq7Var = this;
        final byte b2 = 1;
        final byte b3 = 0;
        if (view instanceof rb4) {
            wq7Var.o1((rb4) view);
        } else {
            Object obj = becVar.H;
            if (!(obj instanceof s87) || !(view instanceof gc4)) {
                return Boolean.FALSE;
            }
            gc4 gc4Var = (gc4) view;
            final s87 s87Var = (s87) obj;
            ArrayList arrayList = (ArrayList) becVar.I;
            uq7 uq7Var = (uq7) wq7Var.W.get(a1(i, s87Var));
            if (uq7Var == null) {
                uq7Var = wq7Var.V;
            }
            if (!uq7Var.b() && wq7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(s87Var));
                }
                ArrayList arrayList2 = arrayList;
                if (wq7Var.J0(i, s87Var)) {
                    final by5 K = by5.K(wq7Var, gc4Var);
                    if (z2) {
                        final byte b4 = 0;
                        Runnable runnable = new Runnable(wq7Var) { // from class: eq7
                            public final /* synthetic */ wq7 b;

                            {
                                this.b = wq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                s87 s87Var2 = s87Var;
                                int i2 = i;
                                by5 by5Var2 = K;
                                wq7 wq7Var2 = this.b;
                                wq7Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        by5Var2.v();
                                        wq7Var2.l1(i2, s87Var2, true);
                                        break;
                                    default:
                                        by5Var2.v();
                                        wq7Var2.l1(i2, s87Var2, false);
                                        break;
                                }
                            }
                        };
                        final byte b5 = 1;
                        wq7Var = this;
                        Runnable runnable2 = new Runnable(wq7Var) { // from class: eq7
                            public final /* synthetic */ wq7 b;

                            {
                                this.b = wq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                s87 s87Var2 = s87Var;
                                int i2 = i;
                                by5 by5Var2 = K;
                                wq7 wq7Var2 = this.b;
                                wq7Var2.getClass();
                                switch (b52) {
                                    case 0:
                                        by5Var2.v();
                                        wq7Var2.l1(i2, s87Var2, true);
                                        break;
                                    default:
                                        by5Var2.v();
                                        wq7Var2.l1(i2, s87Var2, false);
                                        break;
                                }
                            }
                        };
                        by5Var = K;
                        s87Var = s87Var;
                        by5Var.q(wq7Var.u0(22, runnable, runnable2));
                        by5Var.k();
                    } else {
                        by5Var = K;
                    }
                    by5Var.b(R.drawable.msg_share, of6.M0(2131745174, null), new fq7(wq7Var, i, s87Var, arrayList2, (byte) 0), false);
                    int M = ol.M(16.0f) + ol.M(48.0f) + (z2 ? ol.M(72.0f) : 0);
                    int[] iArr = new int[2];
                    wq7Var.fragmentView.getLocationInWindow(iArr);
                    int x0 = wq7Var.x0() + iArr[1];
                    int M2 = ol.M(72.0f) + ((wq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - wq7Var.fragmentView.getHeight()) + wq7Var.H;
                    int height = (wq7Var.fragmentView.getRootView().getHeight() - x0) - M2;
                    float w = my6.w((height - M) - ol.M(16.0f), gc4Var.getHeight(), (r5 - ol.M(16.0f)) / gc4Var.getWidth(), 0.3f);
                    float M3 = ol.M(22.0f) / w;
                    by5Var.Z(new qq7(M3, w, wq7Var.getThemedColor(wtb.d6)));
                    by5Var.A = ol.M(22.0f);
                    z = true;
                    by5Var.x = true;
                    by5Var.y = true;
                    by5Var.B = 0.5f;
                    by5Var.l = (int) M3;
                    by5Var.k = 0;
                    by5Var.u = true;
                    by5Var.v = true;
                    by5Var.Q = true;
                    by5Var.Z = w;
                    by5Var.Y = true;
                    by5Var.U = x0;
                    by5Var.V = M2;
                    by5Var.h0 = true;
                    by5Var.a0 = true;
                    by5Var.c0();
                } else if (wq7Var.getParentActivity() != null) {
                    Point point = ol.q;
                    if (point.x <= point.y) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -s87.B0(s87Var.k));
                        bundle.putInt("message_id", s87Var.e1());
                        if (wq7Var.getMessagesController().C(bundle, wq7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, wq7Var.resourceProvider, wq7Var.getParentActivity());
                            byte b6 = 12;
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(wq7Var.u0(12, new Runnable(wq7Var) { // from class: iq7
                                    public final /* synthetic */ wq7 b;

                                    {
                                        this.b = wq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b3;
                                        s87 s87Var2 = s87Var;
                                        int i2 = i;
                                        wq7 wq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                wq7Var2.finishPreviewFragment();
                                                wq7Var2.l1(i2, s87Var2, true);
                                                break;
                                            default:
                                                wq7Var2.finishPreviewFragment();
                                                wq7Var2.l1(i2, s87Var2, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(wq7Var) { // from class: iq7
                                    public final /* synthetic */ wq7 b;

                                    {
                                        this.b = wq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b2;
                                        s87 s87Var2 = s87Var;
                                        int i2 = i;
                                        wq7 wq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                wq7Var2.finishPreviewFragment();
                                                wq7Var2.l1(i2, s87Var2, true);
                                                break;
                                            default:
                                                wq7Var2.finishPreviewFragment();
                                                wq7Var2.l1(i2, s87Var2, false);
                                                break;
                                        }
                                    }
                                }), sye.o(-1, 64));
                                b = 1;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(wq7Var.getParentActivity(), wq7Var.resourceProvider), sye.o(-1, 8));
                            } else {
                                b = 1;
                            }
                            String M0 = of6.M0(2131745174, null);
                            fq7 fq7Var = new fq7(wq7Var, i, s87Var, arrayList2, (byte) 1);
                            a8 a8Var = new a8(0, wq7Var.resourceProvider, wq7Var.getParentActivity(), !z2, true);
                            a8Var.j(M0, R.drawable.msg_share, null);
                            a8Var.setMinimumWidth(ds7.p2);
                            a8Var.setOnClickListener(new qz5(wq7Var, fq7Var, b6));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                            wq7Var.B0();
                            View view2 = wq7Var.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (wq7Var.k0 == null) {
                                    tb tbVar = new tb((byte) 22, wq7Var.getParentActivity(), wq7Var);
                                    wq7Var.k0 = tbVar;
                                    tbVar.setForeground(new ColorDrawable(lo2.o(wq7Var.getThemedColor(wtb.d6), 100)));
                                    wq7Var.k0.setImportantForAccessibility(2);
                                    wq7Var.k0.setOnClickListener(new yp7(wq7Var, b));
                                    ((FrameLayout) wq7Var.fragmentView).addView(wq7Var.k0, sye.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (wq7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (wq7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(wq7Var.getThemedColor(wtb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                wq7Var.k0.setVisibility(8);
                                wq7Var.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ds7.J2));
                                wq7Var.k0.setBackground(new BitmapDrawable(wq7Var.getParentActivity().getResources(), createBitmap));
                                wq7Var.k0.setAlpha(0.0f);
                                wq7Var.k0.setVisibility(0);
                                wq7Var.k0.bringToFront();
                                wq7Var.m1(false);
                            }
                            bw1 bw1Var = new bw1(bundle);
                            if (wq7Var.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                z = true;
                                bw1Var.ia = true;
                            } else {
                                wq7Var.E0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof sq7) {
                    sq7 sq7Var = (sq7) view.getParent();
                    sq7Var.t3 = z;
                    sq7Var.u3 = false;
                    sq7Var.G0();
                    if (sq7Var.getParent() != null) {
                        sq7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof sq7) {
        }
        return Boolean.TRUE;
    }

    public final void O0() {
        qh5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void P0(by5 by5Var, xq7 xq7Var) {
        by5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = xq7Var.b;
            b41 b0 = b41.b0(this);
            rtb rtbVar = this.resourceProvider;
            zp7 zp7Var = new zp7(this, (byte) 6);
            hq7 hq7Var = new hq7(this, xq7Var, (byte) 3);
            int i2 = xg9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new z45(parentActivity, rtbVar, 0L, bArr, hq7Var, b0, zp7Var, i));
        }
    }

    @Override // a8d
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        s1(false);
    }

    public final /* synthetic */ void Q0() {
        this.glassEngine.g();
    }

    public final void R0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new cq7(this, (byte) 0)), this.classGuid);
    }

    @Override // a8d
    public final View S() {
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        lq7 lq7Var;
        tq7 tq7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (tq7Var.s) {
            tq7Var.w |= z;
            return;
        }
        if (z || !tq7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !tq7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            tq7Var.x = z;
            tq7Var.y = z;
            if (z) {
                tq7Var.f.clear();
                tq7Var.D = false;
                if (i == 0 || i == 1) {
                    tq7Var.E = System.currentTimeMillis();
                    u1(i, true);
                }
            } else if (!tq7Var.t && (i == 0 || i == 1)) {
                tq7Var.E = System.currentTimeMillis();
            }
            if (z && (lq7Var = tq7Var.i) != null) {
                lq7Var.setRefreshing(true);
            }
            tq7Var.s = true;
            tq7Var.v = false;
            r1(tq7Var);
            if (z) {
                f1(i);
            }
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
                tL_feed_getFeed.offset_position = z ? null : tq7Var.F;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new te7(this, tq7Var, i, str, z)), this.classGuid);
        }
    }

    public final void T0(tq7 tq7Var) {
        sq7 sq7Var;
        int i;
        int i2;
        if (this.h || (sq7Var = tq7Var.g) == null) {
            return;
        }
        int K0 = sq7Var.f3.K0();
        int M0 = tq7Var.g.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                bec G = tq7Var.g.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof s87) {
                        TLRPC.Message message2 = ((s87) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                feedPosition.date = message.date;
                feedPosition.peer = message.peer_id;
                feedPosition.id = message.id;
                if (I0(feedPosition, tq7Var.G)) {
                    tq7Var.G = feedPosition;
                    oj7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.c(new th7(messagesStorage, tq7Var.F, tq7Var.G, (byte) 5));
                    byte b = 1;
                    u1(1, true);
                    dq7 dq7Var = tq7Var.H;
                    if (dq7Var != null) {
                        ol.r(dq7Var);
                    }
                    dq7 dq7Var2 = new dq7(this, tq7Var, b);
                    tq7Var.H = dq7Var2;
                    ol.e3(dq7Var2, 500L);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            tq7[] tq7VarArr = this.b;
            tq7 tq7Var = tq7VarArr[i];
            if (!tq7Var.A) {
                tq7Var.C = true;
                return;
            }
            ArrayList arrayList = tq7Var.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj instanceof s87) {
                    if (tq7Var.s || tq7Var.B) {
                        tq7Var.C = false;
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = tq7Var.E;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            tq7Var.C = false;
                            return;
                        }
                    }
                    tq7Var.C = false;
                    tq7Var.E = currentTimeMillis;
                    if (this.h) {
                        return;
                    }
                    if (i == 0 || i == 1) {
                        tq7 tq7Var2 = tq7VarArr[i];
                        if (tq7Var2.B || tq7Var2.s) {
                            return;
                        }
                        tq7Var2.B = true;
                        if (i == 0) {
                            TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                            tL_feed_getForYou.limit = 30;
                            tL_feed_getFeed = tL_feed_getForYou;
                        } else {
                            TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                            tL_feed_getFeed2.limit = 30;
                            tL_feed_getFeed2.offset_position = null;
                            tL_feed_getFeed = tL_feed_getFeed2;
                        }
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new kf7(this, tq7Var2, i)), this.classGuid);
                        return;
                    }
                    return;
                }
            }
            tq7Var.C = false;
            tq7Var.E = System.currentTimeMillis();
        }
    }

    public final void V0() {
        View m;
        int i = 0;
        while (true) {
            tq7[] tq7VarArr = this.b;
            if (i >= tq7VarArr.length) {
                return;
            }
            sq7 sq7Var = tq7VarArr[i].g;
            if (sq7Var != null) {
                for (int i2 = 0; i2 < sq7Var.getChildCount(); i2++) {
                    View childAt = sq7Var.getChildAt(i2);
                    if (childAt instanceof gc4) {
                        ((gc4) childAt).u();
                    } else if (childAt instanceof rb4) {
                        ((rb4) childAt).p();
                    }
                }
                pq7 pq7Var = this.Y[i];
                sq7 sq7Var2 = tq7VarArr[i].g;
                if (pq7Var != null && sq7Var2 != null && (m = sq7Var2.f3.m(pq7Var.e)) != null) {
                    if (!pq7Var.d) {
                        pq7Var.b = Math.round(r5) - ((pq7Var.f + pq7Var.g) - (D0(m, this.V.b) / 2.0f));
                        pq7Var.d = true;
                    }
                    float D0 = ((pq7Var.f + pq7Var.g) - (D0(m, -1.0f) / 2.0f)) + pq7Var.b;
                    pq7Var.a = D0;
                    pq7Var.c = true;
                    sq7Var2.f3.g1(pq7Var.e, Math.round(D0));
                }
            }
            i++;
        }
    }

    public final void W0(int i) {
        if (i == 0 || i == 1) {
            tq7 tq7Var = this.b[i];
            if (i == 1 && tq7Var.D) {
                tq7Var.D = false;
                u1(1, true);
                S0(1, true);
            } else {
                tq7Var.f.clear();
                u1(i, true);
                i1(i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e, dn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (K0(z)) {
            return false;
        }
        if (!this.O) {
            is1 is1Var = this.x;
            if (is1Var == null || is1Var.q()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.x.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final void X0(xq7 xq7Var) {
        yq7 yq7Var;
        if (TextUtils.isEmpty(xq7Var.f) || getParentActivity() == null) {
            return;
        }
        yq7[] yq7VarArr = this.f0;
        int length = yq7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                yq7Var = null;
                break;
            }
            yq7Var = yq7VarArr[i];
            if (yq7Var != null && (yq7Var.d.contains(xq7Var) || yq7Var.c.contains(xq7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (yq7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = xq7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(yq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        k11.t(getParentActivity(), Uri.parse(xq7Var.f), true, false, false, null, null, false, getMessagesController().l4.K2.f, false, false);
    }

    public final void Z0(int i) {
        sq7 sq7Var;
        int height;
        int i2;
        int i3;
        View view;
        Integer num;
        yq7 f0 = f0(i);
        tq7 tq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (this.h) {
                return;
            }
            sq7 sq7Var2 = tq7Var.g;
            HashMap hashMap = tq7Var.I;
            if (sq7Var2 == null || !tq7Var.t) {
                return;
            }
            if ((tq7Var.s && tq7Var.x) || tq7Var.v || H0() || (height = (sq7Var = tq7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < sq7Var.getChildCount(); i4++) {
                View childAt = sq7Var.getChildAt(i4);
                if (childAt instanceof gc4) {
                    gc4 gc4Var = (gc4) childAt;
                    if (gc4Var.getMessage() != null) {
                        String d1 = d1(gc4Var.getMessage().k);
                        hashMap2.put(d1, childAt);
                        hashMap.put(d1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = tq7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof s87) {
                    arrayList3.add(d1(((s87) obj).k));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i6 = 1;
            int i7 = -1;
            for (int size2 = arrayList3.size() - 1; size2 >= 0 && i7 < 0; size2--) {
                if (hashMap2.containsKey(arrayList3.get(size2))) {
                    i7 = size2;
                }
            }
            float f = 0.0f;
            while (hashMap.values().iterator().hasNext()) {
                f += ((Integer) r10.next()).intValue();
            }
            float size3 = hashMap.isEmpty() ? height / 4.0f : f / hashMap.size();
            int i8 = 0;
            while (true) {
                if (arrayList2.isEmpty()) {
                    break;
                }
                xq7 xq7Var = arrayList.isEmpty() ? null : (xq7) z00.g(i6, arrayList);
                int indexOf = xq7Var == null ? -1 : arrayList3.indexOf(xq7Var.i);
                if (xq7Var == null) {
                    i2 = i6;
                    i3 = f0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = f0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (xq7Var == null || !tq7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (i10 < size4) {
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && xq7Var != null) {
                        break;
                    }
                    if (view2 != null) {
                        view = view2;
                        num = Integer.valueOf(view2.getHeight());
                    } else {
                        view = view2;
                        num = (Integer) hashMap.get(arrayList3.get(i10));
                    }
                    f2 += num != null ? num.intValue() : size3;
                    if (i10 >= i9 && (xq7Var == null || f2 >= (height << 1))) {
                        if (view != null) {
                            if (view.getBottom() >= height) {
                                break;
                            }
                        } else {
                            if (i11 != 0) {
                                break;
                            }
                        }
                    }
                    i10++;
                }
                i10 = -1;
                if (i10 < 0 && xq7Var == null && tq7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                xq7 xq7Var2 = (xq7) arrayList2.remove(0);
                xq7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(xq7Var2);
                i6 = i2;
                i8 = i6;
            }
            i2 = i6;
            if (i8 != 0) {
                r1(tq7Var);
            }
            xq7 xq7Var3 = arrayList.isEmpty() ? null : (xq7) z00.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (xq7Var3 == null || (arrayList3.indexOf(xq7Var3.i) <= i7 && !tq7Var.u)) {
                    f1(i);
                }
            }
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
    public final void b1(int i) {
        kfc kfcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<s87> arrayList;
        TLRPC.PhotoSize x;
        fc4 fc4Var;
        if (this.h || i < 0) {
            return;
        }
        tq7[] tq7VarArr = this.b;
        if (i < tq7VarArr.length) {
            tq7 tq7Var = tq7VarArr[i];
            sq7 sq7Var = tq7Var.g;
            ArrayList arrayList2 = tq7Var.a;
            if (sq7Var == null || (kfcVar = sq7Var.g3) == null || arrayList2.isEmpty() || (M0 = sq7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.j0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    bec G = kfcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof s87) {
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
                pe4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof s87) {
                        i4++;
                        s87 s87Var = (s87) obj2;
                        ArrayList arrayList3 = (ArrayList) tq7Var.c.get(s87Var);
                        uq7 uq7Var = (uq7) this.W.get(a1(i, s87Var));
                        if (uq7Var == null) {
                            uq7Var = this.V;
                        }
                        boolean z2 = uq7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(s87Var);
                        ?? r9 = z;
                        for (s87 s87Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = gc4.s0;
                                int Z0 = z2 ? ol.Z0(z) : ol.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo o = gc4.o(s87Var2);
                                tq7 tq7Var2 = tq7Var;
                                if (o != null) {
                                    TLRPC.PhotoSize x2 = pe4.x(o.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        fc4Var = new fc4(cr5.i(x2, o), x2);
                                    }
                                    fc4Var = null;
                                } else {
                                    TLRPC.Document F0 = s87Var2.F0();
                                    if (F0 != null && (x = pe4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        fc4Var = new fc4(cr5.c(x, F0), x);
                                    }
                                    fc4Var = null;
                                }
                                if (fc4Var == null) {
                                    tq7Var = tq7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = fc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = pe4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.i0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!pe4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new vq7(s87Var, photoSize, i));
                                                fileLoader.X(fc4Var.a, s87Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    tq7Var = tq7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    tq7Var = tq7Var;
                    z = false;
                }
            }
        }
    }

    public final void c1(bw1 bw1Var, int i, s87 s87Var) {
        yc4 t0 = t0(i, s87Var, "open_post", null);
        wc4 wc4Var = t0.f;
        if (wc4Var != null) {
            bw1Var.Cb = new rz0(wc4Var, new int[]{t0.d}, s87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        bw1Var.Db = t0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 11));
        gra E = this.simpleActionBar.E();
        this.T = E;
        byte b2 = 1;
        this.M = E.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        t1(false);
        z56 z56Var = new z56((byte) 5, context, this);
        xp7 xp7Var = new xp7(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, xp7Var);
        int i = wtb.d6;
        uub.h(i, getResourceProvider(), z56Var);
        this.fragmentView = z56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        is1 is1Var = new is1((byte) 4, context, this);
        this.x = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.x.setAdapter(new yn0(b3, context, this));
        z56Var.addView(this.x, sye.e(-1, -1, ds7.D1));
        tq7[] tq7VarArr = this.b;
        tq7VarArr[2].g = r0(context, 2);
        tq7VarArr[2].g.setAlpha(0.0f);
        tq7VarArr[2].g.setVisibility(8);
        z56Var.addView(tq7VarArr[2].g, sye.c(-1.0f, -1));
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        is1 is1Var2 = this.x;
        ara araVar = this.simpleActionBar;
        rtb rtbVar = this.resourceProvider;
        baseSimpleGlass.m = z56Var;
        baseSimpleGlass.n = is1Var2;
        baseSimpleGlass.a.c(is1Var2);
        baseSimpleGlass.l(z56Var, araVar, rtbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(h0e.n(this.resourceProvider));
        getBaseSimpleGlass().o = new bh0(this, z56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        mq7 mq7Var = new mq7(this, context);
        this.L = mq7Var;
        mq7Var.setImportantForAccessibility(2);
        z56Var.addView(this.L, z56Var.indexOfChild(this.simpleActionBar), sye.e(-1, 0, 48));
        el3 el3Var = new el3(context, this.resourceProvider, b2);
        el3Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        el3Var.setPivotX(0.0f);
        el3Var.setPivotY(0.0f);
        String M0 = of6.M0(2131745551, null);
        l7 l7Var = el3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(of6.M0(2131745551, null));
        gm0 c = getBaseSimpleGlass().c.c(el3Var, null, false);
        c.q(h0e.n(this.resourceProvider));
        el3Var.setupBlurredBackground(c);
        el3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new rt0(this, (byte) 15));
        el3Var.setCloseButtonOnClickListener(new zp7(this, b));
        el3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new ol6(this, b3));
        this.E = el3Var;
        z56Var.addView(el3Var, z56Var.indexOfChild(this.L), sye.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        kq7 kq7Var = new kq7(context, this.resourceProvider);
        gm0 c2 = getBaseSimpleGlass().c.c(kq7Var, null, false);
        c2.q(h0e.r(this.resourceProvider));
        c2.s(ol.M(18.0f));
        c2.r(ol.M(6.666f));
        kq7Var.setBlurredBackground(c2);
        kq7Var.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
        kq7Var.setDelegate(new fj4((Object) this, (byte) 19));
        kq7Var.a(0, 0, of6.M0(2131747981, null));
        kq7Var.a(1, 1, of6.M0(2131754355, null));
        kq7Var.G.setItemAnimator(null);
        kq7Var.J.f();
        kq7Var.j(1.0f, 0);
        this.y = kq7Var;
        this.simpleActionBar.addView(kq7Var, sye.e(-2, -2, 1));
        x25 x25Var = new x25();
        this.a = x25Var;
        x25Var.a(getThemedColor(i));
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        rw8 rw8Var = new rw8(context);
        this.I = rw8Var;
        gm0 c3 = im0Var.c(rw8Var, new zl0(i, this.resourceProvider), false);
        c3.r(ol.M(8.0f));
        c3.s(ol.M(22.0f));
        this.I.setBackground(c3);
        d5f.b(this.I, 0.02f, 1.2f);
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.J = a61Var;
        a61Var.setUseWrapContent(true);
        this.J.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(of6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, sye.e(-2, -1, 17));
        this.I.setOnClickListener(new yp7(this, b));
        z56Var.addView(this.I, sye.e(-2, 60, 81));
        this.K = null;
        s1(false);
        R0();
        setBulletinDelegate(new sy(this, (byte) 13));
        return z56Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // zr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        sq7 sq7Var;
        sq7 sq7Var2;
        if (i == ds7.Q) {
            S0(1, true);
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
        if (!ne2.V(M0) || ne2.r0(M0)) {
            return;
        }
        tq7 tq7Var = this.b[1];
        boolean z = tq7Var.t;
        ArrayList arrayList = tq7Var.a;
        if (!z) {
            return;
        }
        if (tq7Var.s && tq7Var.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (sq7Var2 = tq7Var.g) == null || sq7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = tq7Var.g.f3.K0();
            View m = i3 >= 0 ? tq7Var.g.f3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - tq7Var.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((s87) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && g0(tq7Var, message, 0)) {
                        i5++;
                        if (!isEmpty && tq7Var.G == null) {
                            tq7Var.f.add(d1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (sq7Var = tq7Var.g) == null) {
                        r1(tq7Var);
                    } else {
                        sq7Var.g3.O(false);
                        if (i3 >= 0) {
                            tq7Var.g.f3.g1(i3 + size3, i4);
                        }
                        x1();
                        u1(1, true);
                    }
                    q1(tq7Var);
                    h1(1);
                    return;
                }
                return;
            }
        }
        i4 = 0;
        int size22 = arrayList.size();
        size = arrayList2.size();
        i5 = 0;
        i6 = 0;
        while (i6 < size) {
        }
        if (i5 <= 0) {
        }
    }

    public final void e1(yc4 yc4Var) {
        this.b0.b();
        String i = vc4.i(this.currentAccount);
        if (i != null) {
            vc4.e.postRunnable(new oc4(i, yc4Var, (byte) 0));
        }
    }

    public final yq7 f0(int i) {
        if (i < 0) {
            return null;
        }
        yq7[] yq7VarArr = this.f0;
        if (i >= yq7VarArr.length) {
            return null;
        }
        if (yq7VarArr[i] == null) {
            yq7VarArr[i] = new yq7(this.currentAccount, i == 0);
        }
        return yq7VarArr[i];
    }

    public final void f1(int i) {
        yq7 f0 = f0(i);
        if (f0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        byte b = 0;
        aq7 aq7Var = new aq7(this, i, b);
        if (f0.g || f0.h || !f0.c.isEmpty()) {
            return;
        }
        f0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = f0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new pc(b), new le7(f0, aq7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final boolean g0(tq7 tq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = s87.B0(message) + ":" + message.id;
            HashSet hashSet = tq7Var.b;
            ArrayList arrayList = tq7Var.a;
            if (hashSet.add(str)) {
                s87 s87Var = new s87(this.currentAccount, message, false, false);
                if (tq7Var == this.b[2]) {
                    s87Var.K5(this.R, true);
                }
                HashMap hashMap = tq7Var.e;
                String d1 = d1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(d1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(d1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = s87.B0(s87Var.k);
                    long j = s87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = tq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof s87) {
                            s87 s87Var2 = (s87) obj;
                            TLRPC.Message message2 = s87Var2.k;
                            if (message2.grouped_id == j && s87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(s87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ig4.t(s87Var2);
                                }
                                arrayList2.add(s87Var);
                                Collections.sort(arrayList2, new cd6((byte) 29));
                                if (!TextUtils.isEmpty(s87Var2.k.message) || TextUtils.isEmpty(s87Var.k.message)) {
                                    s87Var = s87Var2;
                                } else {
                                    identityHashMap.remove(s87Var2);
                                    arrayList.set(i2, s87Var);
                                }
                                identityHashMap.put(s87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(s87Var);
                    return true;
                }
                arrayList.add(i, s87Var);
                return true;
            }
        }
        return false;
    }

    public final void g1() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        s1(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new qp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    public final void h1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            tq7 tq7Var = this.b[i];
            oj7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = tq7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof s87) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    s87 s87Var = (s87) obj;
                    ArrayList arrayList3 = (ArrayList) tq7Var.c.get(s87Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = s87Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            s87 s87Var2 = (s87) obj2;
                            if (s87Var2 != null && (message = s87Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = tq7Var.F;
            TL_feed.FeedPosition feedPosition2 = tq7Var.G;
            messagesStorage.getClass();
            messagesStorage.a.c(new nb7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final void i1(int i) {
        tq7 tq7Var;
        sq7 sq7Var;
        if (i >= 0) {
            tq7[] tq7VarArr = this.b;
            if (i >= tq7VarArr.length || (sq7Var = (tq7Var = tq7VarArr[i]).g) == null) {
                return;
            }
            if (sq7Var.f3.K0() < 2) {
                tq7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            d07 d07Var = tq7Var.h;
            if (d07Var == null) {
                sq7 sq7Var2 = tq7Var.g;
                d07Var = new d07(sq7Var2, sq7Var2.f3);
                tq7Var.h = d07Var;
                d07Var.n = new xp7(this);
                d07Var.r = new dy3(this, (byte) 1);
            }
            d07Var.p(1);
            tq7Var.h.o(0, 0, false, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // dn6
    public final a35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(yc4 yc4Var, boolean z, String str) {
        this.b0.a(yc4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        vc4.c(this.currentAccount, yc4Var, str);
    }

    public final void j1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        tq7[] tq7VarArr = this.b;
        tq7 tq7Var = tq7VarArr[2];
        zp7 zp7Var = this.S;
        if (zp7Var != null) {
            ol.r(zp7Var);
        }
        this.S = null;
        tq7Var.a.clear();
        tq7Var.b.clear();
        tq7Var.c.clear();
        tq7Var.d.clear();
        l0(2);
        tq7Var.e.clear();
        tq7Var.p = null;
        tq7Var.t = false;
        tq7Var.v = false;
        tq7Var.u = false;
        tq7Var.w = false;
        r1(tq7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            sq7 sq7Var = tq7VarArr[2].g;
            h0(this.x, !z);
            h0(sq7Var, z);
            if (z) {
                sq7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new bq7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zp7 zp7Var2 = new zp7(this, b);
        this.S = zp7Var2;
        ol.e3(zp7Var2, 500L);
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().i4(arrayList, false);
        getMessagesController().b4(arrayList2, false);
        getMessagesStorage().n1(arrayList, arrayList2, true, true);
    }

    public final float k1(int i) {
        sq7 sq7Var;
        View m;
        int M = ol.M(48.0f);
        if (i < 0 || i >= 2 || (sq7Var = this.b[i].g) == null || sq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (sq7Var.f3.K0() > 0 || (m = sq7Var.f3.m(0)) == null || (sq7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, sq7Var.getPaddingTop() - m.getY()));
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        tq7 tq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            vq7 vq7Var = (vq7) ((Map.Entry) it.next()).getValue();
            if (vq7Var.c == i) {
                ArrayList arrayList = tq7Var.a;
                s87 s87Var = vq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == s87Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(vq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(int i, s87 s87Var, boolean z) {
        e1(t0(i, s87Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            wt2.v(null, 2131747979, b41.b0(this), R.raw.news_thumb_up, 36);
        } else {
            ol.e3(new th7(this, this.b[i], s87Var, (byte) 11), 420L);
            wt2.v(null, 2131747972, b41.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void m0() {
        int i = this.w;
        int i2 = lka.R0;
        if (i != i2) {
            this.w = i2;
            for (tq7 tq7Var : this.b) {
                sq7 sq7Var = tq7Var.g;
                if (sq7Var != null) {
                    sq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < tq7Var.g.getChildCount(); i3++) {
                        View childAt = tq7Var.g.getChildAt(i3);
                        if (childAt instanceof gc4) {
                            gc4 gc4Var = (gc4) childAt;
                            if (gc4Var.g0 != lka.R0) {
                                s87 s87Var = gc4Var.K;
                                if (s87Var != null) {
                                    gc4Var.r(s87Var, gc4Var.L);
                                } else {
                                    gc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof en6) {
                    ((en6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void n0() {
        el3 el3Var = this.E;
        if (el3Var == null || !this.N) {
            return;
        }
        el3Var.post(new nf7(el3Var, (byte) 11));
        this.E.r.getText().clear();
        ol.u1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        n1(false);
    }

    public final void n1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            j1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new bq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(j63.h);
        this.G.start();
        u1(0, true);
        u1(1, true);
        s1(true);
    }

    public final void o0(String str) {
        if (ol.g(str)) {
            b41.b0(this).i(of6.M0(2131743833, null)).j();
        }
    }

    public final void o1(rb4 rb4Var) {
        final xq7 ad = rb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final by5 L = by5.L(this, rb4Var);
                by5 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, of6.M0(2131753741, null), new wo1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = k11.x(parse, null, null, k11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: gq7
                        public final /* synthetic */ wq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            xq7 xq7Var = ad;
                            by5 by5Var = L;
                            wq7 wq7Var = this.b;
                            switch (b3) {
                                case 0:
                                    by5Var.v();
                                    wq7Var.X0(xq7Var);
                                    break;
                                default:
                                    wq7Var.P0(by5Var, xq7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        nm textView = a8Var2.getTextView();
                        textView.setMaxWidth(ol.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new hq7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new hq7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, of6.M0(2131744891, null), new z10(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, of6.M0(2131751724, null), new hq7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, of6.M0(2131754939, null), new zp7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, of6.M0(2131745944, null), new Runnable(this) { // from class: gq7
                        public final /* synthetic */ wq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            xq7 xq7Var = ad;
                            by5 by5Var = L;
                            wq7 wq7Var = this.b;
                            switch (b32) {
                                case 0:
                                    by5Var.v();
                                    wq7Var.X0(xq7Var);
                                    break;
                                default:
                                    wq7Var.P0(by5Var, xq7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.G;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i);
                        }
                    }
                    if (a8Var != null) {
                        a8Var.m(12, true, a8Var == a8Var3);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.m(12, false, true);
                    }
                }
                int M2 = ol.M(16.0f) + ol.M(8.0f) + (ol.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int x0 = x0() + iArr[1];
                int M3 = ol.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - x0) - M3;
                int width = rb4Var.getWidth();
                int height2 = rb4Var.getHeight();
                float M4 = width - ol.M(16.0f);
                float f = width;
                float w = my6.w((height - M2) - ol.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = ol.M(22.0f) / w;
                B0();
                L.Z(new qq7(M5, w, getThemedColor(wtb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = w;
                L.Y = true;
                L.U = x0;
                L.V = M3;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        n0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || !((ActionBarLayout) qo5Var).w()) {
            E0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ds7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            uc4[] uc4VarArr = this.Z;
            if (i >= uc4VarArr.length) {
                break;
            }
            uc4VarArr[i] = new uc4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        ol.e3(this.a0, 100L);
        String i2 = vc4.i(this.currentAccount);
        if (i2 != null) {
            vc4.e.postRunnable(new nw2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.i0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((vq7) it.next()).b);
        }
        hashMap.clear();
        E0();
        this.h = true;
        ol.r(this.a0);
        fd4 fd4Var = this.b0;
        fd4Var.e &= fd4Var.d;
        fd4Var.b();
        for (uc4 uc4Var : this.Z) {
            uc4Var.a.b(false);
            uc4Var.a();
        }
        mva mvaVar = this.V.c;
        if (mvaVar != null) {
            mvaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            mva mvaVar2 = ((uq7) it2.next()).c;
            if (mvaVar2 != null) {
                mvaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            mva mvaVar3 = ((uq7) it3.next()).c;
            if (mvaVar3 != null) {
                mvaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        zp7 zp7Var = this.S;
        if (zp7Var != null) {
            ol.r(zp7Var);
        }
        getNotificationCenter().n(this, ds7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (tq7 tq7Var : this.b) {
            dq7 dq7Var = tq7Var.H;
            if (dq7Var != null) {
                ol.r(dq7Var);
                tq7Var.H.run();
            }
            tq7Var.g = null;
            tq7Var.h = null;
            tq7Var.i = null;
            tq7Var.j = null;
            tq7Var.k = null;
            tq7Var.l = null;
            tq7Var.m = null;
            tq7Var.n = null;
            tq7Var.o = null;
            tq7Var.p = null;
            tq7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        is1 is1Var;
        super.onResume();
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || !((ActionBarLayout) qo5Var).w()) {
            E0();
        }
        m0();
        if (!this.d0 || (is1Var = this.x) == null) {
            return;
        }
        U0(is1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            x25 x25Var = this.a;
            if (x25Var != null) {
                x25Var.a(getThemedColor(wtb.d6));
            }
            el3 el3Var = this.E;
            if (el3Var != null) {
                el3Var.updateColors();
            }
            int themedColor = getThemedColor(wtb.n6);
            for (int i = 0; i < 2; i++) {
                tq7 tq7Var = this.b[i];
                TextView textView = tq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = tq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = tq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            E0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        tb tbVar = this.k0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        tb tbVar2 = this.k0;
        if (z) {
            f = 1.0f - f;
        }
        tbVar2.setAlpha(f);
    }

    @Override // a8d
    public final void p(d9d d9dVar) {
        int i = d9dVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        s1(false);
    }

    public final FrameLayout p0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(ol.M(24.0f), ol.M(24.0f), ol.M(24.0f), ol.M(24.0f));
        frameLayout.addView(linearLayout, sye.e(-1, -2, 17));
        af0 af0Var = new af0(context);
        linearLayout.addView(af0Var, sye.r(ds7.N1, ds7.N1, 1));
        gw6.d0(this.currentAccount).f2(af0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(of6.M0(i == 1 ? 2131747987 : i == 2 ? 2131747988 : 2131747989, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = np8.m(linearLayout, textView, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(of6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        m.setTextSize(14.0f);
        uub.X(m, wtb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void p1(int i) {
        sq7 sq7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            is1 is1Var = this.x;
            if (is1Var == null || is1Var.getCurrentPosition() == i) {
                tq7 tq7Var = this.b[i];
                HashSet hashSet = tq7Var.f;
                if (hashSet.isEmpty() || (sq7Var = tq7Var.g) == null || sq7Var.getChildCount() == 0) {
                    return;
                }
                sq7 sq7Var2 = tq7Var.g;
                int round = Math.round(z0(i));
                int height = sq7Var2.getHeight() - sq7Var2.getPaddingBottom();
                View m = sq7Var2.f3.m(0);
                if (m == null || m.getTop() < round - ol.M(1.0f)) {
                    int i2 = -1;
                    if (sq7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < sq7Var2.getChildCount(); i3++) {
                            View childAt = sq7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - ol.M(1.0f) && childAt.getBottom() <= ol.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                bec G = sq7Var2.g3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof s87) {
                                        String d1 = d1(((s87) obj).k);
                                        if (hashSet.contains(d1)) {
                                            hashSet2.add(d1);
                                        }
                                    }
                                }
                            }
                            hashSet.retainAll(hashSet2);
                            return;
                        }
                        return;
                    }
                }
                hashSet.clear();
            }
        }
    }

    public final hi2 q0(Context context) {
        n79 n79Var = new n79(context);
        n79Var.f(R.raw.utyan_empty, ds7.N1, ds7.N1, null);
        n79Var.d();
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131745515, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(of6.M0(2131745522, null));
        textView2.setTextSize(14.0f);
        uub.X(textView2, wtb.y6, getResourceProvider());
        textView2.setGravity(17);
        hi2 hi2Var = new hi2(context, textView, textView2, n79Var);
        hi2Var.setOrientation(1);
        hi2Var.setGravity(17);
        hi2Var.setPadding(ol.M(24.0f), ol.M(12.0f), ol.M(24.0f), ol.M(12.0f));
        hi2Var.addView(n79Var, sye.t(ds7.N1, ds7.N1, 1, 0, 0, 0, 16));
        hi2Var.addView(textView, sye.o(-1, -2));
        hi2Var.addView(textView2, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return hi2Var;
    }

    public final sq7 r0(Context context, int i) {
        tq7 tq7Var = this.b[i];
        sq7 sq7Var = new sq7(this, context, i, new f((Object) this, i, (Object) tq7Var, (Object) context, (byte) 7), new jf((Object) this, i, (Object) tq7Var, (byte) 10), new dh((Object) this, i, (byte) 16));
        sq7Var.setClipToPadding(false);
        sq7Var.setPadding(0, x0(), 0, y0(i));
        sq7Var.j(new nq7(this, i, sq7Var, tq7Var));
        this.glassEngine.b(sq7Var);
        return sq7Var;
    }

    public final void s0(Context context, int i) {
        tq7 tq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        rw8 rw8Var = new rw8(context);
        gm0 c = getBaseSimpleGlass().c.c(rw8Var, h0e.n(this.resourceProvider), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(18.0f));
        rw8Var.setBackground(c);
        rw8Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        d5f.b(rw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(wtb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
        ImageView k = ig4.k(context, R.drawable.news_arrow_up);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, sye.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(ol.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(of6.M0(2131747975, null));
        linearLayout.addView(textView, sye.t(-2, -2, 16, 5, 0, 0, 0));
        rw8Var.addView(linearLayout, sye.e(-2, -1, 17));
        rw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        rw8Var.setVisibility(8);
        rw8Var.setAlpha(0.0f);
        frameLayout.addView(rw8Var, sye.e(-2, -1, 17));
        tq7Var.j = frameLayout;
        tq7Var.k = rw8Var;
        tq7Var.l = linearLayout;
        tq7Var.m = k;
        tq7Var.n = textView;
        tq7Var.o = Boolean.FALSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r12.I.getVisibility() != (r0 ? 0 : 8)) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(boolean z) {
        int y0;
        boolean G0 = G0();
        if (this.I != null) {
            Boolean bool = this.K;
            boolean z2 = bool == null || bool.booleanValue() != G0;
            if (!z2) {
                if (!z) {
                }
                this.I.setEnabled((G0 || this.f) ? false : true);
                this.J.setLoading(this.f);
                a61 a61Var = this.J;
                HashSet hashSet = this.d;
                a61Var.c(hashSet.size(), z);
                this.I.setContentDescription(of6.M0(2131747970, null) + ", " + hashSet.size());
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = ol.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(G0);
            this.I.animate().cancel();
            if (z && z2) {
                rw8 rw8Var = this.I;
                if (G0) {
                    if (rw8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(ol.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
                } else {
                    rw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(ol.M(10.0f)).setDuration(320L).setInterpolator(j63.h).withEndAction(new zp7(this, r5)).start();
                }
            } else {
                this.I.setAlpha(G0 ? 1.0f : 0.0f);
                this.I.setScaleX(G0 ? 1.0f : 0.7f);
                this.I.setScaleY(G0 ? 1.0f : 0.7f);
                this.I.setTranslationY(G0 ? 0.0f : ol.M(10.0f));
                this.I.setVisibility(G0 ? (byte) 0 : (byte) 8);
            }
            this.I.setEnabled((G0 || this.f) ? false : true);
            this.J.setLoading(this.f);
            a61 a61Var2 = this.J;
            HashSet hashSet2 = this.d;
            a61Var2.c(hashSet2.size(), z);
            this.I.setContentDescription(of6.M0(2131747970, null) + ", " + hashSet2.size());
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = ol.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i = 0;
        while (true) {
            tq7[] tq7VarArr = this.b;
            if (i >= tq7VarArr.length) {
                return;
            }
            tq7 tq7Var = tq7VarArr[i];
            if (tq7Var.g != null && tq7Var.g.getPaddingBottom() != (y0 = y0(i))) {
                sq7 sq7Var = tq7Var.g;
                sq7Var.setPadding(0, sq7Var.getPaddingTop(), 0, y0);
                ViewGroup viewGroup = tq7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final yc4 t0(int i, s87 s87Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k)));
        long B0 = s87.B0(s87Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        tq7[] tq7VarArr = this.b;
        Integer num = (Integer) tq7VarArr[i].e.get(d1(s87Var.k));
        return new yc4(B0, j, num != null ? num.intValue() : s87Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (wc4) tq7VarArr[i].d.get(d1(s87Var.k)), vc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void t1(boolean z) {
        hra hraVar = this.M;
        if (hraVar != null) {
            hraVar.setContentDescription(of6.M0(this.U ? 2131747985 : 2131747982, null));
            n79 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                k79 k79Var = new k79(R.raw.media_shrink, ol.M(24.0f), ol.M(24.0f));
                k79Var.N(iconView);
                k79Var.F(true);
                k79Var.h = true;
                k79Var.G(0);
                this.g0 = k79Var;
                k79 k79Var2 = new k79(R.raw.media_enlarge, ol.M(24.0f), ol.M(24.0f));
                k79Var2.N(iconView);
                k79Var2.F(true);
                k79Var2.h = true;
                k79Var2.G(0);
                this.h0 = k79Var2;
            }
            k79 k79Var3 = this.U ? this.h0 : this.g0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                k79Var3.stop();
                k79Var3.J(k79Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(k79Var3);
            } else {
                this.g0.I(0);
                this.h0.I(0);
                iconView.setImageDrawable(k79Var3);
                k79Var3.start();
            }
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(ol.M(220.0f));
        linearLayout.setMinimumHeight(ol.M(64.0f));
        int themedColor = getThemedColor(wtb.F8);
        int themedColor2 = getThemedColor(wtb.E8);
        int themedColor3 = getThemedColor(wtb.I5);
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
            linearLayout2.addView(imageView, sye.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(of6.M0(z ? 2131747980 : 2131747973, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, sye.t(-2, -2, 1, 0, 3, 0, 0));
            float M = ol.M(i);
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
            linearLayout2.setOnClickListener(new ey2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, sye.l(1.0f, 0, -1));
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int v0;
        int v02;
        if (i != 0 && i != 1) {
            return;
        }
        tq7 tq7Var = this.b[i];
        rw8 rw8Var = tq7Var.k;
        HashSet hashSet = tq7Var.f;
        if (rw8Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && tq7Var.g != null && (v02 = v0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < v02; i3++) {
                        bec G = tq7Var.g.g3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof s87) && hashSet.contains(d1(((s87) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = of6.M0(2131747975, null);
                    }
                }
            } else if (tq7Var.D) {
                str = of6.M0(2131747975, null);
            } else if (tq7Var.g != null && (v0 = v0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < v0; i5++) {
                    bec G2 = tq7Var.g.g3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof s87) {
                            TLRPC.Message message = ((s87) obj2).k;
                            if (tq7Var.G != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!I0(feedPosition, tq7Var.G)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(d1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = of6.a0(null, null, 2131747974, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = tq7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    tq7Var.n.setText(str);
                }
                tq7Var.k.setContentDescription(str);
            }
            bool = tq7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            tq7Var.o = Boolean.valueOf(z2);
            tq7Var.k.animate().cancel();
            rw8 rw8Var2 = tq7Var.k;
            if (z) {
                rw8Var2.setAlpha(z2 ? 1.0f : 0.0f);
                tq7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                tq7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                tq7Var.k.setTranslationY(z2 ? 0.0f : -ol.M(10.0f));
                tq7Var.k.setVisibility(z2 ? 0 : 8);
                return;
            }
            if (!z2) {
                rw8Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-ol.M(10.0f)).setDuration(320L).setInterpolator(j63.h).withEndAction(new nf7(tq7Var, (byte) 10)).start();
                return;
            }
            if (rw8Var2.getVisibility() != 0) {
                tq7Var.k.setAlpha(0.0f);
                tq7Var.k.setScaleX(0.7f);
                tq7Var.k.setScaleY(0.7f);
                tq7Var.k.setTranslationY(-ol.M(10.0f));
            }
            tq7Var.k.setVisibility(0);
            tq7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = tq7Var.o;
        if (bool == null) {
        }
        tq7Var.o = Boolean.valueOf(z2);
        tq7Var.k.animate().cancel();
        rw8 rw8Var22 = tq7Var.k;
        if (z) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // dn6
    public final void v() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            is1 is1Var = this.x;
            currentPosition = is1Var != null ? is1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            tq7[] tq7VarArr = this.b;
            if (tq7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && tq7VarArr[1].D) {
                    W0(1);
                } else {
                    i1(currentPosition);
                }
            }
        }
    }

    public final int v0(int i) {
        tq7 tq7Var = this.b[i];
        sq7 sq7Var = tq7Var.g;
        int i2 = -1;
        if (sq7Var != null && sq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < tq7Var.g.getChildCount(); i3++) {
                View childAt = tq7Var.g.getChildAt(i3);
                tq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > ol.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void v1(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(z0(i));
        }
    }

    public final void w0(int i, s87 s87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k)));
        if (TextUtils.isEmpty(ne2.K(M0, false))) {
            sb = null;
        } else {
            String K = ne2.K(getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k))), false);
            String k = z00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = z00.l(k, "c/");
                l.append(-s87.B0(s87Var.k));
                l.append("/");
                l.append(s87Var.e1());
                sb = l.toString();
            } else {
                StringBuilder p = np8.p(k, K, "/");
                p.append(s87Var.e1());
                sb = p.toString();
            }
        }
        yja yjaVar = new yja(getParentActivity(), arrayList, null, ne2.V(M0), sb, false, this.resourceProvider);
        yjaVar.j2 = new wp((Object) this, i, (Object) s87Var, (byte) 10);
        showDialog(yjaVar);
    }

    public final void w1(int i) {
        tq7 tq7Var;
        String str;
        tq7 tq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        sq7 sq7Var = tq7Var2.g;
        int i2 = 0;
        while (sq7Var != null && i2 < sq7Var.getChildCount()) {
            View childAt = sq7Var.getChildAt(i2);
            if (childAt instanceof gc4) {
                gc4 gc4Var = (gc4) childAt;
                if (gc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    s87 message = gc4Var.getMessage();
                    float y = childAt.getY() + sq7Var.getTranslationY();
                    wc4 wc4Var = (wc4) tq7Var2.d.get(d1(message.k));
                    long B0 = s87.B0(message.k);
                    Integer num = (Integer) tq7Var2.e.get(d1(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = sq7Var.getPaddingTop();
                    tq7Var = tq7Var2;
                    float height2 = sq7Var.getHeight() - Math.max(sq7Var.getPaddingBottom(), this.P);
                    if (wc4Var == null) {
                        wc4Var = l0;
                    }
                    s87 message2 = gc4Var.getMessage();
                    if (J0(i, message2)) {
                        uq7 uq7Var = (uq7) this.X.get(a1(i, message2));
                        str = (!gc4Var.N || gc4Var.d0 <= gc4Var.e0 || (uq7Var != null && uq7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    xc4 a = xre.a(B0, intValue, j, y, height, paddingTop, height2, new wc4(wc4Var.a, wc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    tq7Var2 = tq7Var;
                }
            }
            tq7Var = tq7Var2;
            i2++;
            tq7Var2 = tq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final int x0() {
        ara araVar = this.simpleActionBar;
        if (araVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (araVar.getOccupyStatusBar() ? ol.m : 0);
    }

    public final void x1() {
        is1 is1Var;
        if (this.E == null || (is1Var = this.x) == null) {
            return;
        }
        int currentPosition = is1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float S1 = ol.S1(k1(currentPosition), k1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = ol.M(48.0f);
        float x0 = (x0() - ol.M(9.0f)) - S1;
        float A0 = A0();
        this.E.setTranslationY(ol.S1(x0, A0, this.F));
        this.x.setTranslationY((A0 - x0) * this.F);
        float S12 = ol.S1(1.0f - (S1 / M), 1.0f, this.F);
        this.E.setAlpha(S12);
        this.E.setVisibility(S12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? ol.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        kq7 kq7Var = this.y;
        if (kq7Var != null) {
            kq7Var.setAlpha(f2);
        }
        gra graVar = this.T;
        if (graVar != null) {
            graVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
        v1(0);
        v1(1);
    }

    public final int y0(int i) {
        int M = ol.M((G0() ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final float z0(int i) {
        return Math.max(x0(), ((ol.M(48.0f) + (x0() - ol.M(9.0f))) - ol.M(4.0f)) - k1(i));
    }

    @Override // a8d
    public final void w() {
    }
}
