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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xq7 extends e implements fn6, as7, a8d {
    public static final xc4 l0 = new xc4(null, 0, null);
    public fl3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public sw8 I;
    public b61 J;
    public Boolean K;
    public nq7 L;
    public ira M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public aq7 S;
    public hra T;
    public boolean U;
    public final vq7 V;
    public final HashMap W;
    public final HashMap X;
    public final qq7[] Y;
    public final vc4[] Z;
    public z25 a;
    public final aq7 a0;
    public final uq7[] b;
    public final gd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final zq7[] f0;
    public l79 g0;
    public boolean h;
    public l79 h0;
    public final HashMap i0;
    public final int[] j0;
    public tb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public js1 x;
    public lq7 y;

    public xq7() {
        super(null);
        byte b = 0;
        this.b = new uq7[]{new uq7(), new uq7(), new uq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = mka.R0;
        this.R = "";
        boolean z = ah7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new vq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new qq7[3];
        this.Z = new vc4[3];
        this.a0 = new aq7(this, (byte) 7);
        this.b0 = new gd4(new yt3((byte) 23), new qc4(wc4.i(this.currentAccount), b));
        this.e0 = -1;
        this.f0 = new zq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static boolean C0(uq7 uq7Var) {
        ArrayList arrayList = uq7Var.a;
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
        if (view instanceof hc4) {
            hc4 hc4Var = (hc4) view;
            if (f < 0.0f) {
                f = hc4Var.getProgress();
            }
            height = pl.W1(Math.max(0.0f, Math.min(1.0f, f)), hc4Var.W, hc4Var.a0);
        } else {
            if (view instanceof sb4) {
                sb4 sb4Var = (sb4) view;
                if (f < 0.0f) {
                    f = sb4Var.getProgress();
                }
                return (1.0f - sb4Var.g0) * pl.W1(Math.max(0.0f, Math.min(1.0f, f)), sb4Var.S.p, sb4Var.T.p);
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

    public static String a1(int i, u87 u87Var) {
        return i + "_" + u87.B0(u87Var.k) + "_" + u87Var.f1();
    }

    public static String d1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(u87.B0(message));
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
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(k63.h).withEndAction(z ? null : new pf7(viewGroup, (byte) 9)).start();
    }

    public static void i0(uq7 uq7Var, List list, xc4 xc4Var) {
        HashMap hashMap = uq7Var.d;
        if (xc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(d1(message))) {
                    hashMap.put(d1(message), xc4Var);
                }
            }
        }
    }

    public static void q1(uq7 uq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = uq7Var.a;
            HashSet hashSet = uq7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof u87) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                u87 u87Var = (u87) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) uq7Var.c.remove(u87Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        u87 u87Var2 = (u87) obj;
                        if (u87Var2 != null && u87Var2.k != null) {
                            hashSet.remove(u87.B0(u87Var2.k) + ":" + u87Var2.k.id);
                        }
                    }
                } else if (u87Var.k != null) {
                    hashSet.remove(u87.B0(u87Var.k) + ":" + u87Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static void r1(uq7 uq7Var) {
        tq7 tq7Var = uq7Var.g;
        if (tq7Var != null) {
            tq7Var.g3.O(true);
        }
    }

    @Override // fn6
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        bra braVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - pl.M(48.0f)) / 2) + ((braVar == null || !braVar.getOccupyStatusBar()) ? 0 : pl.m);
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
        uq7 uq7Var = this.b[i];
        if ((i != 2 && !uq7Var.A) || !uq7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !uq7Var.x) {
            return uq7Var.s || !uq7Var.t;
        }
        return false;
    }

    public final boolean G0() {
        js1 js1Var;
        if (!this.N && ((js1Var = this.x) == null || js1Var.getCurrentPosition() == 0)) {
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

    @Override // fn6
    public final void H() {
        m0();
        js1 js1Var = this.x;
        if (js1Var != null) {
            U0(js1Var.getCurrentPosition());
        }
    }

    public final boolean H0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((vq7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((vq7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean J0(int i, u87 u87Var) {
        vq7 vq7Var = (vq7) this.W.get(a1(i, u87Var));
        return (vq7Var != null ? vq7Var.b : this.V.b) > 0.5f;
    }

    public final boolean K0(boolean z) {
        tq7 tq7Var;
        uq7 uq7Var;
        if (qf6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        uq7[] uq7VarArr = this.b;
        if (z2) {
            uq7Var = uq7VarArr[2];
        } else {
            js1 js1Var = this.x;
            if (js1Var == null) {
                tq7Var = null;
                return op8.A(tq7Var) && tq7Var.o3;
            }
            uq7Var = uq7VarArr[js1Var.getCurrentPosition()];
        }
        tq7Var = uq7Var.g;
        if (op8.A(tq7Var)) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0185, code lost:
    
        if (r19 != 2) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(int i, uq7 uq7Var, Context context, ArrayList arrayList) {
        int i2;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        zq7 f0 = f0(i);
        boolean z3 = f0 != null;
        HashMap hashMap = new HashMap();
        if (f0 != null) {
            ArrayList arrayList3 = f0.d;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                yq7 yq7Var = (yq7) obj;
                if (!yq7Var.j && (str = yq7Var.i) != null) {
                    hashMap.put(str, yq7Var);
                }
            }
        }
        rb4 rb4Var = new rb4();
        rb4Var.a = z3;
        rb4Var.c = mmd.c[0];
        rb4Var.d = false;
        rb4Var.b = (byte) 4;
        ArrayList arrayList4 = uq7Var.a;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            if (obj2 instanceof u87) {
                u87 u87Var = (u87) obj2;
                ArrayList arrayList5 = (ArrayList) uq7Var.c.get(u87Var);
                int i5 = cc4.b;
                cec L = cec.L(cc4.class);
                L.H = u87Var;
                L.I = arrayList5 == null ? null : new ArrayList(arrayList5);
                L.d = u87Var.f1();
                arrayList2 = arrayList4;
                L.C = u87.B0(u87Var.k);
                arrayList.add(L);
                yq7 yq7Var2 = (!z3 || hashMap.isEmpty()) ? null : (yq7) hashMap.get(d1(u87Var.k));
                if (yq7Var2 != null) {
                    int i6 = ob4.b;
                    cec L2 = cec.L(ob4.class);
                    L2.H = yq7Var2;
                    L2.I = rb4Var;
                    z2 = z3;
                    L2.d = (int) (-(yq7Var2.a + 1000));
                    arrayList.add(L2);
                } else {
                    z2 = z3;
                }
            } else {
                z2 = z3;
                arrayList2 = arrayList4;
                ArrayList arrayList6 = this.c;
                if (!arrayList6.isEmpty()) {
                    lm7 lm7Var = new lm7(this, (byte) 4);
                    int i7 = tb4.b;
                    cec L3 = cec.L(tb4.class);
                    L3.H = new ub4(arrayList6, this.d, lm7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(cec.e(-2, qf6.M0(2131745764, null)));
                }
            }
            arrayList4 = arrayList2;
            z3 = z2;
        }
        if (F0(i)) {
            if (uq7Var.q == null) {
                mn4 mn4Var = new mn4(context, this.resourceProvider);
                uq7Var.q = mn4Var;
                mn4Var.setViewType(39);
                z = false;
                uq7Var.q.setIsSingleCell(false);
            } else {
                z = false;
            }
            arrayList.add(cec.r(uq7Var.q, z));
        } else if ((i == 2 || (!uq7Var.x && uq7Var.A)) && (uq7Var.s || !uq7Var.t)) {
            arrayList.add(cec.q(-10, 39));
        } else if (uq7Var.v) {
            ViewGroup viewGroup = uq7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? q0(context) : p0(context, uq7Var.r);
                uq7Var.p = viewGroup;
            }
            arrayList.add(cec.r(viewGroup, true));
        } else if (!uq7Var.s && uq7Var.t) {
            if (!arrayList.isEmpty()) {
                i2 = uq7Var.u ? 2 : 2;
            }
            if (uq7Var.p == null) {
                uq7Var.p = i == i2 ? q0(context) : p0(context, uq7Var.r);
            }
            if (arrayList.isEmpty()) {
                arrayList.add(cec.r(uq7Var.p, true));
            } else {
                ((cec) a10.g(1, arrayList)).j = true;
                ViewGroup viewGroup2 = uq7Var.p;
                cec cecVar = new cec(-1);
                cecVar.c = viewGroup2;
                cecVar.A = -2;
                arrayList.add(cecVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((cec) a10.g(1, arrayList)).j = true;
    }

    public final void M0(int i, uq7 uq7Var, cec cecVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof sb4) {
            sb4 sb4Var = (sb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = sb4Var.Q;
            pb4 pb4Var = sb4Var.S;
            float f4 = pb4Var.i;
            pb4 pb4Var2 = sb4Var.T;
            float T1 = pl.T1(f4, pb4Var2.i, f3);
            float T12 = pl.T1(pb4Var.j, pb4Var2.j, f3);
            RectF rectF = sb4Var.y;
            rectF.set(T1 - pl.M(8.0f), T12 - pl.M(16.0f), T1 + sb4Var.b0 + pl.M(8.0f), T12 + pl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && sb4Var.K.b != 4) {
                sb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!sb4Var.a() || sb4Var.K.b != 3 || !sb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = pb4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        sb4.l(f3, rectF, pb4Var.e[i3], rectFArr[i3]);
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
                o1(sb4Var);
                return;
            }
            if (i2 == 1) {
                sh5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            yq7 ad = sb4Var.getAd();
            if (ad != null) {
                X0(ad);
                return;
            }
            return;
        }
        Object obj = cecVar.H;
        int i4 = -1;
        if (!(obj instanceof u87)) {
            int i5 = cecVar.d;
            if (i5 == -1) {
                S0(i, uq7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    R0();
                    return;
                }
                return;
            }
        }
        u87 u87Var = (u87) obj;
        hc4 hc4Var = view instanceof hc4 ? (hc4) view : null;
        if (hc4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            ac4 ac4Var = hc4Var.E;
            if (hc4Var.T >= 1.0f && ac4Var.getVisibility() == 0 && floatValue4 >= ac4Var.getTop() && floatValue4 <= ac4Var.getBottom()) {
                float scrollX = (floatValue3 + ac4Var.getScrollX()) - hc4.j();
                int i6 = 0;
                while (true) {
                    int[] iArr = hc4Var.h0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + hc4Var.i0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(hc4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = wc4.f((u87) arrayList.get(i4));
            u87 message = hc4Var.getMessage();
            zc4 t0 = f5 != null ? t0(i, message, "open_media", f5) : null;
            u87 u87Var2 = (u87) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, u87.B0(u87Var2.k), 0L, 0L, new kq7(this, i, message)) || t0 == null) {
                return;
            }
            j0(t0, true, null);
            return;
        }
        if (hc4Var != null && hc4Var.T > 0.5f && hc4Var.N && hc4Var.d0 > hc4Var.e0 && hc4Var.U < 1.0f) {
            String a1 = a1(i, u87Var);
            HashMap hashMap = this.X;
            vq7 vq7Var = (vq7) hashMap.get(a1);
            if (vq7Var == null || vq7Var.b < 1.0f) {
                e1(t0(i, u87Var, "expand", null));
            }
            if (vq7Var == null) {
                vq7Var = new vq7(this, 0.0f, 0.0f);
                hashMap.put(a1, vq7Var);
            }
            vq7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = u87.B0(u87Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", u87Var.f1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            cw1 cw1Var = new cw1(bundle);
            cw1Var.vb = u87Var;
            this.b0.b();
            c1(cw1Var, i, u87Var);
            presentFragment(cw1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean N0(final int i, cec cecVar, View view) {
        dy5 dy5Var;
        boolean z;
        byte b;
        final xq7 xq7Var = this;
        final byte b2 = 1;
        final byte b3 = 0;
        if (view instanceof sb4) {
            xq7Var.o1((sb4) view);
        } else {
            Object obj = cecVar.H;
            if (!(obj instanceof u87) || !(view instanceof hc4)) {
                return Boolean.FALSE;
            }
            hc4 hc4Var = (hc4) view;
            final u87 u87Var = (u87) obj;
            ArrayList arrayList = (ArrayList) cecVar.I;
            vq7 vq7Var = (vq7) xq7Var.W.get(a1(i, u87Var));
            if (vq7Var == null) {
                vq7Var = xq7Var.V;
            }
            if (!vq7Var.b() && xq7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(u87Var));
                }
                ArrayList arrayList2 = arrayList;
                if (xq7Var.J0(i, u87Var)) {
                    final dy5 K = dy5.K(xq7Var, hc4Var);
                    if (z2) {
                        final byte b4 = 0;
                        Runnable runnable = new Runnable(xq7Var) { // from class: fq7
                            public final /* synthetic */ xq7 b;

                            {
                                this.b = xq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                u87 u87Var2 = u87Var;
                                int i2 = i;
                                dy5 dy5Var2 = K;
                                xq7 xq7Var2 = this.b;
                                xq7Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        dy5Var2.v();
                                        xq7Var2.l1(i2, u87Var2, true);
                                        break;
                                    default:
                                        dy5Var2.v();
                                        xq7Var2.l1(i2, u87Var2, false);
                                        break;
                                }
                            }
                        };
                        final byte b5 = 1;
                        xq7Var = this;
                        Runnable runnable2 = new Runnable(xq7Var) { // from class: fq7
                            public final /* synthetic */ xq7 b;

                            {
                                this.b = xq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                u87 u87Var2 = u87Var;
                                int i2 = i;
                                dy5 dy5Var2 = K;
                                xq7 xq7Var2 = this.b;
                                xq7Var2.getClass();
                                switch (b52) {
                                    case 0:
                                        dy5Var2.v();
                                        xq7Var2.l1(i2, u87Var2, true);
                                        break;
                                    default:
                                        dy5Var2.v();
                                        xq7Var2.l1(i2, u87Var2, false);
                                        break;
                                }
                            }
                        };
                        dy5Var = K;
                        u87Var = u87Var;
                        dy5Var.q(xq7Var.u0(22, runnable, runnable2));
                        dy5Var.k();
                    } else {
                        dy5Var = K;
                    }
                    dy5Var.b(R.drawable.msg_share, qf6.M0(2131745172, null), new gq7(xq7Var, i, u87Var, arrayList2, (byte) 0), false);
                    int M = pl.M(16.0f) + pl.M(48.0f) + (z2 ? pl.M(72.0f) : 0);
                    int[] iArr = new int[2];
                    xq7Var.fragmentView.getLocationInWindow(iArr);
                    int x0 = xq7Var.x0() + iArr[1];
                    int M2 = pl.M(72.0f) + ((xq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - xq7Var.fragmentView.getHeight()) + xq7Var.H;
                    int height = (xq7Var.fragmentView.getRootView().getHeight() - x0) - M2;
                    float d = x07.d((height - M) - pl.M(16.0f), hc4Var.getHeight(), (r5 - pl.M(16.0f)) / hc4Var.getWidth(), 0.3f);
                    float M3 = pl.M(22.0f) / d;
                    dy5Var.Z(new rq7(M3, d, xq7Var.getThemedColor(wtb.d6)));
                    dy5Var.A = pl.M(22.0f);
                    z = true;
                    dy5Var.x = true;
                    dy5Var.y = true;
                    dy5Var.B = 0.5f;
                    dy5Var.l = (int) M3;
                    dy5Var.k = 0;
                    dy5Var.u = true;
                    dy5Var.v = true;
                    dy5Var.Q = true;
                    dy5Var.Z = d;
                    dy5Var.Y = true;
                    dy5Var.U = x0;
                    dy5Var.V = M2;
                    dy5Var.h0 = true;
                    dy5Var.a0 = true;
                    dy5Var.c0();
                } else if (xq7Var.getParentActivity() != null) {
                    Point point = pl.q;
                    if (point.x <= point.y) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -u87.B0(u87Var.k));
                        bundle.putInt("message_id", u87Var.f1());
                        if (xq7Var.getMessagesController().C(bundle, xq7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, xq7Var.resourceProvider, xq7Var.getParentActivity());
                            byte b6 = 12;
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(xq7Var.u0(12, new Runnable(xq7Var) { // from class: jq7
                                    public final /* synthetic */ xq7 b;

                                    {
                                        this.b = xq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b3;
                                        u87 u87Var2 = u87Var;
                                        int i2 = i;
                                        xq7 xq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                xq7Var2.finishPreviewFragment();
                                                xq7Var2.l1(i2, u87Var2, true);
                                                break;
                                            default:
                                                xq7Var2.finishPreviewFragment();
                                                xq7Var2.l1(i2, u87Var2, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(xq7Var) { // from class: jq7
                                    public final /* synthetic */ xq7 b;

                                    {
                                        this.b = xq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b2;
                                        u87 u87Var2 = u87Var;
                                        int i2 = i;
                                        xq7 xq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                xq7Var2.finishPreviewFragment();
                                                xq7Var2.l1(i2, u87Var2, true);
                                                break;
                                            default:
                                                xq7Var2.finishPreviewFragment();
                                                xq7Var2.l1(i2, u87Var2, false);
                                                break;
                                        }
                                    }
                                }), sye.o(-1, 64));
                                b = 1;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(xq7Var.getParentActivity(), xq7Var.resourceProvider), sye.o(-1, 8));
                            } else {
                                b = 1;
                            }
                            String M0 = qf6.M0(2131745172, null);
                            gq7 gq7Var = new gq7(xq7Var, i, u87Var, arrayList2, (byte) 1);
                            a8 a8Var = new a8(0, xq7Var.resourceProvider, xq7Var.getParentActivity(), !z2, true);
                            a8Var.j(M0, R.drawable.msg_share, null);
                            a8Var.setMinimumWidth(es7.p2);
                            a8Var.setOnClickListener(new sz5(xq7Var, gq7Var, b6));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                            xq7Var.B0();
                            View view2 = xq7Var.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (xq7Var.k0 == null) {
                                    tb tbVar = new tb((byte) 22, xq7Var.getParentActivity(), xq7Var);
                                    xq7Var.k0 = tbVar;
                                    tbVar.setForeground(new ColorDrawable(mo2.o(xq7Var.getThemedColor(wtb.d6), 100)));
                                    xq7Var.k0.setImportantForAccessibility(2);
                                    xq7Var.k0.setOnClickListener(new zp7(xq7Var, b));
                                    ((FrameLayout) xq7Var.fragmentView).addView(xq7Var.k0, sye.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (xq7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (xq7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(xq7Var.getThemedColor(wtb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                xq7Var.k0.setVisibility(8);
                                xq7Var.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / es7.J2));
                                xq7Var.k0.setBackground(new BitmapDrawable(xq7Var.getParentActivity().getResources(), createBitmap));
                                xq7Var.k0.setAlpha(0.0f);
                                xq7Var.k0.setVisibility(0);
                                xq7Var.k0.bringToFront();
                                xq7Var.m1(false);
                            }
                            cw1 cw1Var = new cw1(bundle);
                            if (xq7Var.presentFragmentAsPreviewWithMenu(cw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                z = true;
                                cw1Var.ia = true;
                            } else {
                                xq7Var.E0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof tq7) {
                    tq7 tq7Var = (tq7) view.getParent();
                    tq7Var.t3 = z;
                    tq7Var.u3 = false;
                    tq7Var.G0();
                    if (tq7Var.getParent() != null) {
                        tq7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof tq7) {
        }
        return Boolean.TRUE;
    }

    public final void O0() {
        sh5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void P0(dy5 dy5Var, yq7 yq7Var) {
        dy5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = yq7Var.b;
            c41 b0 = c41.b0(this);
            stb stbVar = this.resourceProvider;
            aq7 aq7Var = new aq7(this, (byte) 6);
            iq7 iq7Var = new iq7(this, yq7Var, (byte) 3);
            int i2 = yg9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new b55(parentActivity, stbVar, 0L, bArr, iq7Var, b0, aq7Var, i));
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new dq7(this, (byte) 0)), this.classGuid);
    }

    @Override // a8d
    public final View S() {
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        mq7 mq7Var;
        uq7 uq7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (uq7Var.s) {
            uq7Var.w |= z;
            return;
        }
        if (z || !uq7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !uq7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            uq7Var.x = z;
            uq7Var.y = z;
            if (z) {
                uq7Var.f.clear();
                uq7Var.D = false;
                if (i == 0 || i == 1) {
                    uq7Var.E = System.currentTimeMillis();
                    u1(i, true);
                }
            } else if (!uq7Var.t && (i == 0 || i == 1)) {
                uq7Var.E = System.currentTimeMillis();
            }
            if (z && (mq7Var = uq7Var.i) != null) {
                mq7Var.setRefreshing(true);
            }
            uq7Var.s = true;
            uq7Var.v = false;
            r1(uq7Var);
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
                tL_feed_getFeed.offset_position = z ? null : uq7Var.F;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ve7(this, uq7Var, i, str, z)), this.classGuid);
        }
    }

    public final void T0(uq7 uq7Var) {
        tq7 tq7Var;
        int i;
        int i2;
        if (this.h || (tq7Var = uq7Var.g) == null) {
            return;
        }
        int K0 = tq7Var.f3.K0();
        int M0 = uq7Var.g.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                cec G = uq7Var.g.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof u87) {
                        TLRPC.Message message2 = ((u87) obj).k;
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
                if (I0(feedPosition, uq7Var.G)) {
                    uq7Var.G = feedPosition;
                    pj7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new vh7(messagesStorage, uq7Var.F, uq7Var.G, (byte) 5));
                    byte b = 1;
                    u1(1, true);
                    eq7 eq7Var = uq7Var.H;
                    if (eq7Var != null) {
                        pl.r(eq7Var);
                    }
                    eq7 eq7Var2 = new eq7(this, uq7Var, b);
                    uq7Var.H = eq7Var2;
                    pl.f3(eq7Var2, 500L);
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
            uq7[] uq7VarArr = this.b;
            uq7 uq7Var = uq7VarArr[i];
            if (!uq7Var.A) {
                uq7Var.C = true;
                return;
            }
            ArrayList arrayList = uq7Var.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj instanceof u87) {
                    if (uq7Var.s || uq7Var.B) {
                        uq7Var.C = false;
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = uq7Var.E;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            uq7Var.C = false;
                            return;
                        }
                    }
                    uq7Var.C = false;
                    uq7Var.E = currentTimeMillis;
                    if (this.h) {
                        return;
                    }
                    if (i == 0 || i == 1) {
                        uq7 uq7Var2 = uq7VarArr[i];
                        if (uq7Var2.B || uq7Var2.s) {
                            return;
                        }
                        uq7Var2.B = true;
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
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new mf7(this, uq7Var2, i)), this.classGuid);
                        return;
                    }
                    return;
                }
            }
            uq7Var.C = false;
            uq7Var.E = System.currentTimeMillis();
        }
    }

    public final void V0() {
        View m;
        int i = 0;
        while (true) {
            uq7[] uq7VarArr = this.b;
            if (i >= uq7VarArr.length) {
                return;
            }
            tq7 tq7Var = uq7VarArr[i].g;
            if (tq7Var != null) {
                for (int i2 = 0; i2 < tq7Var.getChildCount(); i2++) {
                    View childAt = tq7Var.getChildAt(i2);
                    if (childAt instanceof hc4) {
                        ((hc4) childAt).u();
                    } else if (childAt instanceof sb4) {
                        ((sb4) childAt).p();
                    }
                }
                qq7 qq7Var = this.Y[i];
                tq7 tq7Var2 = uq7VarArr[i].g;
                if (qq7Var != null && tq7Var2 != null && (m = tq7Var2.f3.m(qq7Var.e)) != null) {
                    if (!qq7Var.d) {
                        qq7Var.b = Math.round(r5) - ((qq7Var.f + qq7Var.g) - (D0(m, this.V.b) / 2.0f));
                        qq7Var.d = true;
                    }
                    float D0 = ((qq7Var.f + qq7Var.g) - (D0(m, -1.0f) / 2.0f)) + qq7Var.b;
                    qq7Var.a = D0;
                    qq7Var.c = true;
                    tq7Var2.f3.g1(qq7Var.e, Math.round(D0));
                }
            }
            i++;
        }
    }

    public final void W0(int i) {
        if (i == 0 || i == 1) {
            uq7 uq7Var = this.b[i];
            if (i == 1 && uq7Var.D) {
                uq7Var.D = false;
                u1(1, true);
                S0(1, true);
            } else {
                uq7Var.f.clear();
                u1(i, true);
                i1(i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e, fn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (K0(z)) {
            return false;
        }
        if (!this.O) {
            js1 js1Var = this.x;
            if (js1Var == null || this.simpleActionBar == null || js1Var.q()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.x.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final void X0(yq7 yq7Var) {
        zq7 zq7Var;
        if (TextUtils.isEmpty(yq7Var.f) || getParentActivity() == null) {
            return;
        }
        zq7[] zq7VarArr = this.f0;
        int length = zq7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                zq7Var = null;
                break;
            }
            zq7Var = zq7VarArr[i];
            if (zq7Var != null && (zq7Var.d.contains(yq7Var) || zq7Var.c.contains(yq7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (zq7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = yq7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(zq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        l11.t(getParentActivity(), Uri.parse(yq7Var.f), true, false, false, null, null, false, getMessagesController().n4.K2.f, false, false);
    }

    public final void Z0(int i) {
        tq7 tq7Var;
        int height;
        int i2;
        int i3;
        View view;
        Integer num;
        zq7 f0 = f0(i);
        uq7 uq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (this.h) {
                return;
            }
            tq7 tq7Var2 = uq7Var.g;
            HashMap hashMap = uq7Var.I;
            if (tq7Var2 == null || !uq7Var.t) {
                return;
            }
            if ((uq7Var.s && uq7Var.x) || uq7Var.v || H0() || (height = (tq7Var = uq7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < tq7Var.getChildCount(); i4++) {
                View childAt = tq7Var.getChildAt(i4);
                if (childAt instanceof hc4) {
                    hc4 hc4Var = (hc4) childAt;
                    if (hc4Var.getMessage() != null) {
                        String d1 = d1(hc4Var.getMessage().k);
                        hashMap2.put(d1, childAt);
                        hashMap.put(d1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = uq7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof u87) {
                    arrayList3.add(d1(((u87) obj).k));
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
                yq7 yq7Var = arrayList.isEmpty() ? null : (yq7) a10.g(i6, arrayList);
                int indexOf = yq7Var == null ? -1 : arrayList3.indexOf(yq7Var.i);
                if (yq7Var == null) {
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
                int size4 = (yq7Var == null || !uq7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (i10 < size4) {
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && yq7Var != null) {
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
                    if (i10 >= i9 && (yq7Var == null || f2 >= (height << 1))) {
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
                if (i10 < 0 && yq7Var == null && uq7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                yq7 yq7Var2 = (yq7) arrayList2.remove(0);
                yq7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(yq7Var2);
                i6 = i2;
                i8 = i6;
            }
            i2 = i6;
            if (i8 != 0) {
                r1(uq7Var);
            }
            yq7 yq7Var3 = arrayList.isEmpty() ? null : (yq7) a10.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (yq7Var3 == null || (arrayList3.indexOf(yq7Var3.i) <= i7 && !uq7Var.u)) {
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
        lfc lfcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<u87> arrayList;
        TLRPC.PhotoSize x;
        gc4 gc4Var;
        if (this.h || i < 0) {
            return;
        }
        uq7[] uq7VarArr = this.b;
        if (i < uq7VarArr.length) {
            uq7 uq7Var = uq7VarArr[i];
            tq7 tq7Var = uq7Var.g;
            ArrayList arrayList2 = uq7Var.a;
            if (tq7Var == null || (lfcVar = tq7Var.g3) == null || arrayList2.isEmpty() || (M0 = tq7Var.f3.M0()) < 0) {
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
                    cec G = lfcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof u87) {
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
                qe4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof u87) {
                        i4++;
                        u87 u87Var = (u87) obj2;
                        ArrayList arrayList3 = (ArrayList) uq7Var.c.get(u87Var);
                        vq7 vq7Var = (vq7) this.W.get(a1(i, u87Var));
                        if (vq7Var == null) {
                            vq7Var = this.V;
                        }
                        boolean z2 = vq7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(u87Var);
                        ?? r9 = z;
                        for (u87 u87Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = hc4.s0;
                                int Z0 = z2 ? pl.Z0(z) : pl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo o = hc4.o(u87Var2);
                                uq7 uq7Var2 = uq7Var;
                                if (o != null) {
                                    TLRPC.PhotoSize x2 = qe4.x(o.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        gc4Var = new gc4(er5.i(x2, o), x2);
                                    }
                                    gc4Var = null;
                                } else {
                                    TLRPC.Document F0 = u87Var2.F0();
                                    if (F0 != null && (x = qe4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        gc4Var = new gc4(er5.c(x, F0), x);
                                    }
                                    gc4Var = null;
                                }
                                if (gc4Var == null) {
                                    uq7Var = uq7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = gc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = qe4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.i0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!qe4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new wq7(u87Var, photoSize, i));
                                                fileLoader.X(gc4Var.a, u87Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    uq7Var = uq7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    uq7Var = uq7Var;
                    z = false;
                }
            }
        }
    }

    public final void c1(cw1 cw1Var, int i, u87 u87Var) {
        zc4 t0 = t0(i, u87Var, "open_post", null);
        xc4 xc4Var = t0.f;
        if (xc4Var != null) {
            cw1Var.Cb = new sz0(xc4Var, new int[]{t0.d}, u87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cw1Var.Db = t0;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 11));
        hra C = this.simpleActionBar.C();
        this.T = C;
        byte b2 = 1;
        this.M = C.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        t1(false);
        b66 b66Var = new b66((byte) 5, context, this);
        yp7 yp7Var = new yp7(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(b66Var, yp7Var);
        int i = wtb.d6;
        uub.h(i, getResourceProvider(), b66Var);
        this.fragmentView = b66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        js1 js1Var = new js1((byte) 4, context, this);
        this.x = js1Var;
        js1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.x.setAdapter(new zn0(b3, context, this));
        b66Var.addView(this.x, sye.e(-1, -1, es7.D1));
        uq7[] uq7VarArr = this.b;
        uq7VarArr[2].g = r0(context, 2);
        uq7VarArr[2].g.setAlpha(0.0f);
        uq7VarArr[2].g.setVisibility(8);
        b66Var.addView(uq7VarArr[2].g, sye.c(-1.0f, -1));
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        js1 js1Var2 = this.x;
        bra braVar = this.simpleActionBar;
        stb stbVar = this.resourceProvider;
        baseSimpleGlass.m = b66Var;
        baseSimpleGlass.n = js1Var2;
        baseSimpleGlass.a.c(js1Var2);
        baseSimpleGlass.l(b66Var, braVar, stbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(h0e.n(this.resourceProvider));
        getBaseSimpleGlass().o = new ch0(this, b66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        nq7 nq7Var = new nq7(this, context);
        this.L = nq7Var;
        nq7Var.setImportantForAccessibility(2);
        b66Var.addView(this.L, b66Var.indexOfChild(this.simpleActionBar), sye.e(-1, 0, 48));
        fl3 fl3Var = new fl3(context, this.resourceProvider, b2);
        fl3Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        fl3Var.setPivotX(0.0f);
        fl3Var.setPivotY(0.0f);
        String M0 = qf6.M0(2131745549, null);
        l7 l7Var = fl3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(qf6.M0(2131745549, null));
        hm0 c = getBaseSimpleGlass().c.c(fl3Var, null, false);
        c.q(h0e.n(this.resourceProvider));
        fl3Var.setupBlurredBackground(c);
        fl3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new st0(this, (byte) 15));
        fl3Var.setCloseButtonOnClickListener(new aq7(this, b));
        fl3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new ql6(this, b3));
        this.E = fl3Var;
        b66Var.addView(fl3Var, b66Var.indexOfChild(this.L), sye.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        lq7 lq7Var = new lq7(context, this.resourceProvider);
        hm0 c2 = getBaseSimpleGlass().c.c(lq7Var, null, false);
        c2.q(h0e.r(this.resourceProvider));
        c2.s(pl.M(18.0f));
        c2.r(pl.M(6.666f));
        lq7Var.setBlurredBackground(c2);
        lq7Var.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        lq7Var.setDelegate(new gj4((Object) this, (byte) 19));
        lq7Var.a(0, 0, qf6.M0(2131747981, null));
        lq7Var.a(1, 1, qf6.M0(2131754355, null));
        lq7Var.G.setItemAnimator(null);
        lq7Var.J.f();
        lq7Var.j(1.0f, 0);
        this.y = lq7Var;
        this.simpleActionBar.addView(lq7Var, sye.e(-2, -2, 1));
        z25 z25Var = new z25();
        this.a = z25Var;
        z25Var.a(getThemedColor(i));
        jm0 jm0Var = new jm0(z25Var, z25Var, z25Var);
        sw8 sw8Var = new sw8(context);
        this.I = sw8Var;
        hm0 c3 = jm0Var.c(sw8Var, new am0(i, this.resourceProvider), false);
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        this.I.setBackground(c3);
        d5f.b(this.I, 0.02f, 1.2f);
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.J = b61Var;
        b61Var.setUseWrapContent(true);
        this.J.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(qf6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, sye.e(-2, -1, 17));
        this.I.setOnClickListener(new zp7(this, b));
        b66Var.addView(this.I, sye.e(-2, 60, 81));
        this.K = null;
        s1(false);
        R0();
        setBulletinDelegate(new ty(this, (byte) 13));
        return b66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        tq7 tq7Var;
        tq7 tq7Var2;
        if (i == es7.Q) {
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
        if (!oe2.V(M0) || oe2.r0(M0)) {
            return;
        }
        uq7 uq7Var = this.b[1];
        boolean z = uq7Var.t;
        ArrayList arrayList = uq7Var.a;
        if (!z) {
            return;
        }
        if (uq7Var.s && uq7Var.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (tq7Var2 = uq7Var.g) == null || tq7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = uq7Var.g.f3.K0();
            View m = i3 >= 0 ? uq7Var.g.f3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - uq7Var.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((u87) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && g0(uq7Var, message, 0)) {
                        i5++;
                        if (!isEmpty && uq7Var.G == null) {
                            uq7Var.f.add(d1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (tq7Var = uq7Var.g) == null) {
                        r1(uq7Var);
                    } else {
                        tq7Var.g3.O(false);
                        if (i3 >= 0) {
                            uq7Var.g.f3.g1(i3 + size3, i4);
                        }
                        x1();
                        u1(1, true);
                    }
                    q1(uq7Var);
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

    public final void e1(zc4 zc4Var) {
        this.b0.b();
        String i = wc4.i(this.currentAccount);
        if (i != null) {
            wc4.e.postRunnable(new pc4(i, zc4Var, (byte) 0));
        }
    }

    public final zq7 f0(int i) {
        if (i < 0) {
            return null;
        }
        zq7[] zq7VarArr = this.f0;
        if (i >= zq7VarArr.length) {
            return null;
        }
        if (zq7VarArr[i] == null) {
            zq7VarArr[i] = new zq7(this.currentAccount, i == 0);
        }
        return zq7VarArr[i];
    }

    public final void f1(int i) {
        zq7 f0 = f0(i);
        if (f0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        byte b = 0;
        bq7 bq7Var = new bq7(this, i, b);
        if (f0.g || f0.h || !f0.c.isEmpty()) {
            return;
        }
        f0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = f0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new qc(b), new ne7(f0, bq7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final boolean g0(uq7 uq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = u87.B0(message) + ":" + message.id;
            HashSet hashSet = uq7Var.b;
            ArrayList arrayList = uq7Var.a;
            if (hashSet.add(str)) {
                u87 u87Var = new u87(this.currentAccount, message, false, false);
                if (uq7Var == this.b[2]) {
                    u87Var.L5(this.R, true);
                }
                HashMap hashMap = uq7Var.e;
                String d1 = d1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(d1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(d1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = u87.B0(u87Var.k);
                    long j = u87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = uq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof u87) {
                            u87 u87Var2 = (u87) obj;
                            TLRPC.Message message2 = u87Var2.k;
                            if (message2.grouped_id == j && u87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(u87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = en4.t(u87Var2);
                                }
                                arrayList2.add(u87Var);
                                Collections.sort(arrayList2, new ed6((byte) 29));
                                if (!TextUtils.isEmpty(u87Var2.k.message) || TextUtils.isEmpty(u87Var.k.message)) {
                                    u87Var = u87Var2;
                                } else {
                                    identityHashMap.remove(u87Var2);
                                    arrayList.set(i2, u87Var);
                                }
                                identityHashMap.put(u87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(u87Var);
                    return true;
                }
                arrayList.add(i, u87Var);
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new rp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    public final void h1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            uq7 uq7Var = this.b[i];
            pj7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = uq7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof u87) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    u87 u87Var = (u87) obj;
                    ArrayList arrayList3 = (ArrayList) uq7Var.c.get(u87Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = u87Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            u87 u87Var2 = (u87) obj2;
                            if (u87Var2 != null && (message = u87Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = uq7Var.F;
            TL_feed.FeedPosition feedPosition2 = uq7Var.G;
            messagesStorage.getClass();
            messagesStorage.a.b(new ob7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final void i1(int i) {
        uq7 uq7Var;
        tq7 tq7Var;
        if (i >= 0) {
            uq7[] uq7VarArr = this.b;
            if (i >= uq7VarArr.length || (tq7Var = (uq7Var = uq7VarArr[i]).g) == null) {
                return;
            }
            if (tq7Var.f3.K0() < 2) {
                uq7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            e07 e07Var = uq7Var.h;
            if (e07Var == null) {
                tq7 tq7Var2 = uq7Var.g;
                e07Var = new e07(tq7Var2, tq7Var2.f3);
                uq7Var.h = e07Var;
                e07Var.n = new yp7(this);
                e07Var.r = new ey3(this, (byte) 1);
            }
            e07Var.p(1);
            uq7Var.h.o(0, 0, false, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // fn6
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(zc4 zc4Var, boolean z, String str) {
        this.b0.a(zc4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        wc4.c(this.currentAccount, zc4Var, str);
    }

    public final void j1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        uq7[] uq7VarArr = this.b;
        uq7 uq7Var = uq7VarArr[2];
        aq7 aq7Var = this.S;
        if (aq7Var != null) {
            pl.r(aq7Var);
        }
        this.S = null;
        uq7Var.a.clear();
        uq7Var.b.clear();
        uq7Var.c.clear();
        uq7Var.d.clear();
        l0(2);
        uq7Var.e.clear();
        uq7Var.p = null;
        uq7Var.t = false;
        uq7Var.v = false;
        uq7Var.u = false;
        uq7Var.w = false;
        r1(uq7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            tq7 tq7Var = uq7VarArr[2].g;
            h0(this.x, !z);
            h0(tq7Var, z);
            if (z) {
                tq7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new cq7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aq7 aq7Var2 = new aq7(this, b);
        this.S = aq7Var2;
        pl.f3(aq7Var2, 500L);
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final float k1(int i) {
        tq7 tq7Var;
        View m;
        int M = pl.M(48.0f);
        if (i < 0 || i >= 2 || (tq7Var = this.b[i].g) == null || tq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (tq7Var.f3.K0() > 0 || (m = tq7Var.f3.m(0)) == null || (tq7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, tq7Var.getPaddingTop() - m.getY()));
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        uq7 uq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            wq7 wq7Var = (wq7) ((Map.Entry) it.next()).getValue();
            if (wq7Var.c == i) {
                ArrayList arrayList = uq7Var.a;
                u87 u87Var = wq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == u87Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(wq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(int i, u87 u87Var, boolean z) {
        e1(t0(i, u87Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            zt2.v(null, 2131747979, c41.b0(this), R.raw.news_thumb_up, 36);
        } else {
            pl.f3(new vh7(this, this.b[i], u87Var, (byte) 11), 420L);
            zt2.v(null, 2131747972, c41.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void m0() {
        int i = this.w;
        int i2 = mka.R0;
        if (i != i2) {
            this.w = i2;
            for (uq7 uq7Var : this.b) {
                tq7 tq7Var = uq7Var.g;
                if (tq7Var != null) {
                    tq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < uq7Var.g.getChildCount(); i3++) {
                        View childAt = uq7Var.g.getChildAt(i3);
                        if (childAt instanceof hc4) {
                            hc4 hc4Var = (hc4) childAt;
                            if (hc4Var.g0 != mka.R0) {
                                u87 u87Var = hc4Var.K;
                                if (u87Var != null) {
                                    hc4Var.r(u87Var, hc4Var.L);
                                } else {
                                    hc4Var.a();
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
                if (eVar instanceof gn6) {
                    ((gn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void n0() {
        fl3 fl3Var = this.E;
        if (fl3Var == null || !this.N) {
            return;
        }
        fl3Var.post(new pf7(fl3Var, (byte) 11));
        this.E.r.getText().clear();
        pl.v1(this.E.r);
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
        ofFloat.addUpdateListener(new cq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(k63.h);
        this.G.start();
        u1(0, true);
        u1(1, true);
        s1(true);
    }

    public final void o0(String str) {
        if (pl.g(str)) {
            c41.b0(this).i(qf6.M0(2131743831, null)).j();
        }
    }

    public final void o1(sb4 sb4Var) {
        final yq7 ad = sb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final dy5 L = dy5.L(this, sb4Var);
                dy5 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, qf6.M0(2131753741, null), new jo1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: hq7
                        public final /* synthetic */ xq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            yq7 yq7Var = ad;
                            dy5 dy5Var = L;
                            xq7 xq7Var = this.b;
                            switch (b3) {
                                case 0:
                                    dy5Var.v();
                                    xq7Var.X0(yq7Var);
                                    break;
                                default:
                                    xq7Var.P0(dy5Var, yq7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        om textView = a8Var2.getTextView();
                        textView.setMaxWidth(pl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new iq7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new iq7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, qf6.M0(2131744889, null), new a20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, qf6.M0(2131751724, null), new iq7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, qf6.M0(2131754939, null), new aq7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, qf6.M0(2131745942, null), new Runnable(this) { // from class: hq7
                        public final /* synthetic */ xq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            yq7 yq7Var = ad;
                            dy5 dy5Var = L;
                            xq7 xq7Var = this.b;
                            switch (b32) {
                                case 0:
                                    dy5Var.v();
                                    xq7Var.X0(yq7Var);
                                    break;
                                default:
                                    xq7Var.P0(dy5Var, yq7Var);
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
                int M2 = pl.M(16.0f) + pl.M(8.0f) + (pl.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int x0 = x0() + iArr[1];
                int M3 = pl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - x0) - M3;
                int width = sb4Var.getWidth();
                int height2 = sb4Var.getHeight();
                float M4 = width - pl.M(16.0f);
                float f = width;
                float d = x07.d((height - M2) - pl.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = pl.M(22.0f) / d;
                B0();
                L.Z(new rq7(M5, d, getThemedColor(wtb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = d;
                L.Y = true;
                L.U = x0;
                L.V = M3;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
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
        so5 so5Var = this.parentLayout;
        if (so5Var == null || !((ActionBarLayout) so5Var).w()) {
            E0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, es7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            vc4[] vc4VarArr = this.Z;
            if (i >= vc4VarArr.length) {
                break;
            }
            vc4VarArr[i] = new vc4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        pl.f3(this.a0, 100L);
        String i2 = wc4.i(this.currentAccount);
        if (i2 != null) {
            wc4.e.postRunnable(new ow2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.i0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((wq7) it.next()).b);
        }
        hashMap.clear();
        E0();
        this.h = true;
        pl.r(this.a0);
        gd4 gd4Var = this.b0;
        gd4Var.e &= gd4Var.d;
        gd4Var.b();
        for (vc4 vc4Var : this.Z) {
            vc4Var.a.b(false);
            vc4Var.a();
        }
        nva nvaVar = this.V.c;
        if (nvaVar != null) {
            nvaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            nva nvaVar2 = ((vq7) it2.next()).c;
            if (nvaVar2 != null) {
                nvaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            nva nvaVar3 = ((vq7) it3.next()).c;
            if (nvaVar3 != null) {
                nvaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        aq7 aq7Var = this.S;
        if (aq7Var != null) {
            pl.r(aq7Var);
        }
        getNotificationCenter().n(this, es7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (uq7 uq7Var : this.b) {
            eq7 eq7Var = uq7Var.H;
            if (eq7Var != null) {
                pl.r(eq7Var);
                uq7Var.H.run();
            }
            uq7Var.g = null;
            uq7Var.h = null;
            uq7Var.i = null;
            uq7Var.j = null;
            uq7Var.k = null;
            uq7Var.l = null;
            uq7Var.m = null;
            uq7Var.n = null;
            uq7Var.o = null;
            uq7Var.p = null;
            uq7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        js1 js1Var;
        super.onResume();
        so5 so5Var = this.parentLayout;
        if (so5Var == null || !((ActionBarLayout) so5Var).w()) {
            E0();
        }
        m0();
        if (!this.d0 || (js1Var = this.x) == null) {
            return;
        }
        U0(js1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z25 z25Var = this.a;
            if (z25Var != null) {
                z25Var.a(getThemedColor(wtb.d6));
            }
            fl3 fl3Var = this.E;
            if (fl3Var != null) {
                fl3Var.updateColors();
            }
            int themedColor = getThemedColor(wtb.n6);
            for (int i = 0; i < 2; i++) {
                uq7 uq7Var = this.b[i];
                TextView textView = uq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = uq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = uq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        linearLayout.setPadding(pl.M(24.0f), pl.M(24.0f), pl.M(24.0f), pl.M(24.0f));
        frameLayout.addView(linearLayout, sye.e(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        linearLayout.addView(bf0Var, sye.r(es7.N1, es7.N1, 1));
        iw6.d0(this.currentAccount).f2(bf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(i == 1 ? 2131747987 : i == 2 ? 2131747988 : 2131747989, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = op8.m(linearLayout, textView, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(qf6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        m.setTextSize(14.0f);
        uub.X(m, wtb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void p1(int i) {
        tq7 tq7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            js1 js1Var = this.x;
            if (js1Var == null || js1Var.getCurrentPosition() == i) {
                uq7 uq7Var = this.b[i];
                HashSet hashSet = uq7Var.f;
                if (hashSet.isEmpty() || (tq7Var = uq7Var.g) == null || tq7Var.getChildCount() == 0) {
                    return;
                }
                tq7 tq7Var2 = uq7Var.g;
                int round = Math.round(z0(i));
                int height = tq7Var2.getHeight() - tq7Var2.getPaddingBottom();
                View m = tq7Var2.f3.m(0);
                if (m == null || m.getTop() < round - pl.M(1.0f)) {
                    int i2 = -1;
                    if (tq7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < tq7Var2.getChildCount(); i3++) {
                            View childAt = tq7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - pl.M(1.0f) && childAt.getBottom() <= pl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                cec G = tq7Var2.g3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof u87) {
                                        String d1 = d1(((u87) obj).k);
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

    public final ii2 q0(Context context) {
        o79 o79Var = new o79(context);
        o79Var.f(R.raw.utyan_empty, es7.N1, es7.N1, null);
        o79Var.d();
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131745513, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(qf6.M0(2131745520, null));
        textView2.setTextSize(14.0f);
        uub.X(textView2, wtb.y6, getResourceProvider());
        textView2.setGravity(17);
        ii2 ii2Var = new ii2(context, textView, textView2, o79Var);
        ii2Var.setOrientation(1);
        ii2Var.setGravity(17);
        ii2Var.setPadding(pl.M(24.0f), pl.M(12.0f), pl.M(24.0f), pl.M(12.0f));
        ii2Var.addView(o79Var, sye.t(es7.N1, es7.N1, 1, 0, 0, 0, 16));
        ii2Var.addView(textView, sye.o(-1, -2));
        ii2Var.addView(textView2, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ii2Var;
    }

    public final tq7 r0(Context context, int i) {
        uq7 uq7Var = this.b[i];
        tq7 tq7Var = new tq7(this, context, i, new f((Object) this, i, (Object) uq7Var, (Object) context, (byte) 7), new kf((Object) this, i, (Object) uq7Var, (byte) 10), new eh((Object) this, i, (byte) 16));
        tq7Var.setClipToPadding(false);
        tq7Var.setPadding(0, x0(), 0, y0(i));
        tq7Var.j(new oq7(this, i, tq7Var, uq7Var));
        this.glassEngine.b(tq7Var);
        return tq7Var;
    }

    public final void s0(Context context, int i) {
        uq7 uq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        sw8 sw8Var = new sw8(context);
        hm0 c = getBaseSimpleGlass().c.c(sw8Var, h0e.n(this.resourceProvider), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(18.0f));
        sw8Var.setBackground(c);
        sw8Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        d5f.b(sw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(wtb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
        ImageView k = en4.k(context, R.drawable.news_arrow_up);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, sye.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(qf6.M0(2131747975, null));
        linearLayout.addView(textView, sye.t(-2, -2, 16, 5, 0, 0, 0));
        sw8Var.addView(linearLayout, sye.e(-2, -1, 17));
        sw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        sw8Var.setVisibility(8);
        sw8Var.setAlpha(0.0f);
        frameLayout.addView(sw8Var, sye.e(-2, -1, 17));
        uq7Var.j = frameLayout;
        uq7Var.k = sw8Var;
        uq7Var.l = linearLayout;
        uq7Var.m = k;
        uq7Var.n = textView;
        uq7Var.o = Boolean.FALSE;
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
                b61 b61Var = this.J;
                HashSet hashSet = this.d;
                b61Var.c(hashSet.size(), z);
                this.I.setContentDescription(qf6.M0(2131747970, null) + ", " + hashSet.size());
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = pl.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(G0);
            this.I.animate().cancel();
            if (z && z2) {
                sw8 sw8Var = this.I;
                if (G0) {
                    if (sw8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(pl.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k63.h).withEndAction(null).start();
                } else {
                    sw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(pl.M(10.0f)).setDuration(320L).setInterpolator(k63.h).withEndAction(new aq7(this, r5)).start();
                }
            } else {
                this.I.setAlpha(G0 ? 1.0f : 0.0f);
                this.I.setScaleX(G0 ? 1.0f : 0.7f);
                this.I.setScaleY(G0 ? 1.0f : 0.7f);
                this.I.setTranslationY(G0 ? 0.0f : pl.M(10.0f));
                this.I.setVisibility(G0 ? (byte) 0 : (byte) 8);
            }
            this.I.setEnabled((G0 || this.f) ? false : true);
            this.J.setLoading(this.f);
            b61 b61Var2 = this.J;
            HashSet hashSet2 = this.d;
            b61Var2.c(hashSet2.size(), z);
            this.I.setContentDescription(qf6.M0(2131747970, null) + ", " + hashSet2.size());
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = pl.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i = 0;
        while (true) {
            uq7[] uq7VarArr = this.b;
            if (i >= uq7VarArr.length) {
                return;
            }
            uq7 uq7Var = uq7VarArr[i];
            if (uq7Var.g != null && uq7Var.g.getPaddingBottom() != (y0 = y0(i))) {
                tq7 tq7Var = uq7Var.g;
                tq7Var.setPadding(0, tq7Var.getPaddingTop(), 0, y0);
                ViewGroup viewGroup = uq7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final zc4 t0(int i, u87 u87Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k)));
        long B0 = u87.B0(u87Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        uq7[] uq7VarArr = this.b;
        Integer num = (Integer) uq7VarArr[i].e.get(d1(u87Var.k));
        return new zc4(B0, j, num != null ? num.intValue() : u87Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (xc4) uq7VarArr[i].d.get(d1(u87Var.k)), wc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void t1(boolean z) {
        ira iraVar = this.M;
        if (iraVar != null) {
            iraVar.setContentDescription(qf6.M0(this.U ? 2131747985 : 2131747982, null));
            o79 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                l79 l79Var = new l79(R.raw.media_shrink, pl.M(24.0f), pl.M(24.0f));
                l79Var.N(iconView);
                l79Var.F(true);
                l79Var.h = true;
                l79Var.G(0);
                this.g0 = l79Var;
                l79 l79Var2 = new l79(R.raw.media_enlarge, pl.M(24.0f), pl.M(24.0f));
                l79Var2.N(iconView);
                l79Var2.F(true);
                l79Var2.h = true;
                l79Var2.G(0);
                this.h0 = l79Var2;
            }
            l79 l79Var3 = this.U ? this.h0 : this.g0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                l79Var3.stop();
                l79Var3.J(l79Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(l79Var3);
            } else {
                this.g0.I(0);
                this.h0.I(0);
                iconView.setImageDrawable(l79Var3);
                l79Var3.start();
            }
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pl.M(220.0f));
        linearLayout.setMinimumHeight(pl.M(64.0f));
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
            textView.setText(qf6.M0(z ? 2131747980 : 2131747973, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, sye.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pl.M(i);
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
            linearLayout2.setOnClickListener(new fy2(z, runnable, runnable2, b));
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
        uq7 uq7Var = this.b[i];
        sw8 sw8Var = uq7Var.k;
        HashSet hashSet = uq7Var.f;
        if (sw8Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && uq7Var.g != null && (v02 = v0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < v02; i3++) {
                        cec G = uq7Var.g.g3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof u87) && hashSet.contains(d1(((u87) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = qf6.M0(2131747975, null);
                    }
                }
            } else if (uq7Var.D) {
                str = qf6.M0(2131747975, null);
            } else if (uq7Var.g != null && (v0 = v0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < v0; i5++) {
                    cec G2 = uq7Var.g.g3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof u87) {
                            TLRPC.Message message = ((u87) obj2).k;
                            if (uq7Var.G != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!I0(feedPosition, uq7Var.G)) {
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
                    str = qf6.a0(null, null, 2131747974, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = uq7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    uq7Var.n.setText(str);
                }
                uq7Var.k.setContentDescription(str);
            }
            bool = uq7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            uq7Var.o = Boolean.valueOf(z2);
            uq7Var.k.animate().cancel();
            sw8 sw8Var2 = uq7Var.k;
            if (z) {
                sw8Var2.setAlpha(z2 ? 1.0f : 0.0f);
                uq7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                uq7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                uq7Var.k.setTranslationY(z2 ? 0.0f : -pl.M(10.0f));
                uq7Var.k.setVisibility(z2 ? 0 : 8);
                return;
            }
            if (!z2) {
                sw8Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-pl.M(10.0f)).setDuration(320L).setInterpolator(k63.h).withEndAction(new pf7(uq7Var, (byte) 10)).start();
                return;
            }
            if (sw8Var2.getVisibility() != 0) {
                uq7Var.k.setAlpha(0.0f);
                uq7Var.k.setScaleX(0.7f);
                uq7Var.k.setScaleY(0.7f);
                uq7Var.k.setTranslationY(-pl.M(10.0f));
            }
            uq7Var.k.setVisibility(0);
            uq7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = uq7Var.o;
        if (bool == null) {
        }
        uq7Var.o = Boolean.valueOf(z2);
        uq7Var.k.animate().cancel();
        sw8 sw8Var22 = uq7Var.k;
        if (z) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // fn6
    public final void v() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            js1 js1Var = this.x;
            currentPosition = js1Var != null ? js1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            uq7[] uq7VarArr = this.b;
            if (uq7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && uq7VarArr[1].D) {
                    W0(1);
                } else {
                    i1(currentPosition);
                }
            }
        }
    }

    public final int v0(int i) {
        uq7 uq7Var = this.b[i];
        tq7 tq7Var = uq7Var.g;
        int i2 = -1;
        if (tq7Var != null && tq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < uq7Var.g.getChildCount(); i3++) {
                View childAt = uq7Var.g.getChildAt(i3);
                uq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > pl.M(1.0f) + round && (i2 < 0 || S < i2)) {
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

    public final void w0(int i, u87 u87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k)));
        if (TextUtils.isEmpty(oe2.K(M0, false))) {
            sb = null;
        } else {
            String K = oe2.K(getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k))), false);
            String k = a10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = a10.l(k, "c/");
                l.append(-u87.B0(u87Var.k));
                l.append("/");
                l.append(u87Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = op8.p(k, K, "/");
                p.append(u87Var.f1());
                sb = p.toString();
            }
        }
        zja zjaVar = new zja(getParentActivity(), arrayList, null, oe2.V(M0), sb, false, this.resourceProvider);
        zjaVar.j2 = new xp((Object) this, i, (Object) u87Var, (byte) 10);
        showDialog(zjaVar);
    }

    public final void w1(int i) {
        uq7 uq7Var;
        String str;
        uq7 uq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        tq7 tq7Var = uq7Var2.g;
        int i2 = 0;
        while (tq7Var != null && i2 < tq7Var.getChildCount()) {
            View childAt = tq7Var.getChildAt(i2);
            if (childAt instanceof hc4) {
                hc4 hc4Var = (hc4) childAt;
                if (hc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    u87 message = hc4Var.getMessage();
                    float y = childAt.getY() + tq7Var.getTranslationY();
                    xc4 xc4Var = (xc4) uq7Var2.d.get(d1(message.k));
                    long B0 = u87.B0(message.k);
                    Integer num = (Integer) uq7Var2.e.get(d1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = tq7Var.getPaddingTop();
                    uq7Var = uq7Var2;
                    float height2 = tq7Var.getHeight() - Math.max(tq7Var.getPaddingBottom(), this.P);
                    if (xc4Var == null) {
                        xc4Var = l0;
                    }
                    u87 message2 = hc4Var.getMessage();
                    if (J0(i, message2)) {
                        vq7 vq7Var = (vq7) this.X.get(a1(i, message2));
                        str = (!hc4Var.N || hc4Var.d0 <= hc4Var.e0 || (vq7Var != null && vq7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    yc4 a = xre.a(B0, intValue, j, y, height, paddingTop, height2, new xc4(xc4Var.a, xc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    uq7Var2 = uq7Var;
                }
            }
            uq7Var = uq7Var2;
            i2++;
            uq7Var2 = uq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final int x0() {
        bra braVar = this.simpleActionBar;
        if (braVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (braVar.getOccupyStatusBar() ? pl.m : 0);
    }

    public final void x1() {
        js1 js1Var;
        if (this.E == null || (js1Var = this.x) == null) {
            return;
        }
        int currentPosition = js1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float T1 = pl.T1(k1(currentPosition), k1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = pl.M(48.0f);
        float x0 = (x0() - pl.M(9.0f)) - T1;
        float A0 = A0();
        this.E.setTranslationY(pl.T1(x0, A0, this.F));
        this.x.setTranslationY((A0 - x0) * this.F);
        float T12 = pl.T1(1.0f - (T1 / M), 1.0f, this.F);
        this.E.setAlpha(T12);
        this.E.setVisibility(T12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? pl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        lq7 lq7Var = this.y;
        if (lq7Var != null) {
            lq7Var.setAlpha(f2);
        }
        hra hraVar = this.T;
        if (hraVar != null) {
            hraVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            bra braVar = this.simpleActionBar;
            if (braVar != null) {
                braVar.setMenuPillAlpha(f2);
            }
        }
        v1(0);
        v1(1);
    }

    public final int y0(int i) {
        int M = pl.M((G0() ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final float z0(int i) {
        return Math.max(x0(), ((pl.M(48.0f) + (x0() - pl.M(9.0f))) - pl.M(4.0f)) - k1(i));
    }

    @Override // a8d
    public final void w() {
    }
}
