// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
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
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y08 extends e implements kw6, a38, t8f {
    public static final oi4 K0 = new oi4(null, 0, null);
    public qj9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public ns5 F0;
    public final HashMap G0;
    public mp3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public go0 J0;
    public int K;
    public k79 L;
    public z71 M;
    public Boolean N;
    public o08 O;
    public u4b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public yz7 V;
    public t4b W;
    public boolean X;
    public final v08 Y;
    public final HashMap Z;
    public bb5 a;
    public final HashMap a0;
    public final u08[] b;
    public final q08[] b0;
    public final ArrayList c;
    public final mi4[] c0;
    public final HashSet d;
    public final yz7 d0;
    public final HashSet e;
    public final xi4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public boolean t0;
    public final e28 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public zt1 x;
    public final HashSet x0;
    public m08 y;
    public final a18[] y0;
    public qj9 z0;

    public y08() {
        super(null);
        byte b = 1;
        this.b = new u08[]{new u08(), new u08(), new u08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = pxa.S0;
        this.U = "";
        boolean z = kq7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new v08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new q08[3];
        this.c0 = new mi4[3];
        this.d0 = new yz7(this, (byte) 12);
        this.e0 = new xi4(new bv3((byte) 27), new hg3(ni4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new e28(this.currentAccount, new zz7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new a18[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, vh7 vh7Var) {
        return i + "_" + vh7.E0(vh7Var.k) + "_" + vh7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(vh7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(u08 u08Var, int i) {
        ArrayList arrayList = u08Var.a;
        HashSet hashSet = u08Var.b;
        vh7 vh7Var = (vh7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) u08Var.c.remove(vh7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                vh7 vh7Var2 = (vh7) obj;
                if (vh7Var2 != null && vh7Var2.k != null) {
                    hashSet.remove(vh7.E0(vh7Var2.k) + ":" + vh7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(vh7.E0(vh7Var.k) + ":" + vh7Var.k.id);
        }
        String M1 = M1(vh7Var.k);
        u08Var.d.remove(M1);
        u08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e3c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof vh7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof qh4) {
            qh4 qh4Var = (qh4) view;
            if (f < 0.0f) {
                f = qh4Var.getProgress();
            }
            height = an.Y1(Math.max(0.0f, Math.min(1.0f, f)), qh4Var.k0, qh4Var.l0);
        } else {
            if (view instanceof zg4) {
                zg4 zg4Var = (zg4) view;
                if (f < 0.0f) {
                    f = zg4Var.getProgress();
                }
                return (1.0f - zg4Var.j0) * an.Y1(Math.max(0.0f, Math.min(1.0f, f)), zg4Var.V.p, zg4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(h3c h3cVar, h3c h3cVar2) {
        int i;
        int i2;
        if (h3cVar2 == null || (i = h3cVar.date) > (i2 = h3cVar2.date)) {
            return true;
        }
        return i == i2 && h3cVar.id > h3cVar2.id;
    }

    public static void f2(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof vh7) && (i2 = i2 + 1) > 300) {
                N1(u08Var, i);
                i--;
            }
            i++;
        }
    }

    public static void p0(di4 di4Var, int i, HashSet hashSet) {
        ArrayList arrayList = di4Var.i;
        String l = e28.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = e28.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = l9e.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = e28.i(((d9e) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        String lowerCase = TextUtils.isEmpty(language) ? "en" : language.toLowerCase();
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String H0 = a8e.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new bi4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                di4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131747830, null).concat(" ￼"));
        hr2 hr2Var = new hr2(R.drawable.news_chevron_down, 2);
        hr2Var.c(an.M(12.0f));
        spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new bi4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(d93.h).withEndAction(z ? null : new c57(viewGroup, (byte) 22)).start();
    }

    public static void w0(u08 u08Var, List list, oi4 oi4Var) {
        HashMap hashMap = u08Var.d;
        if (oi4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), oi4Var);
                }
            }
        }
    }

    public final q08 A0(int i) {
        int U;
        t08 t08Var = this.b[i].h;
        if (t08Var == null || t08Var.getChildCount() == 0 || !t08Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (t08Var.getHeight() - t08Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < t08Var.getChildCount(); i2++) {
            View childAt = t08Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                q08 q08Var = new q08();
                q08Var.e = U;
                q08Var.f = height;
                q08Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return q08Var;
            }
        }
        return null;
    }

    public final void A1(int i) {
        if (this.h) {
            return;
        }
        if (i == 0) {
            G1();
            return;
        }
        if (i == 1) {
            u08[] u08VarArr = this.b;
            u08 u08Var = u08VarArr[1];
            if (!u08Var.E) {
                u08Var.G = true;
                return;
            }
            u08Var.G = false;
            if (!X0(u08Var) || u08Var.t || u08Var.F) {
                return;
            }
            u08 u08Var2 = u08VarArr[1];
            u08Var2.F = true;
            a2d a2dVar = new a2d();
            a2dVar.limit = 30;
            a2dVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(a2dVar, new pk7(this, u08Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void B0(int i, vh7 vh7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        e28 e28Var = this.u0;
        if (i != 0 || vh7Var == null || e28Var.k(vh7Var.k) != 2 || (j = e28Var.j(vh7Var.k)) == null || "?".equals(j)) {
            return;
        }
        l9e l9eVar = getMessagesController().o4;
        String l = e28.l(this.currentAccount);
        l9eVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (vh7Var == null) {
            str = null;
        } else {
            str = vh7.E0(vh7Var.k) + "_" + vh7Var.i1();
        }
        qz6.w(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((vh7Var == null || vh7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(vh7Var != null ? vh7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(vh7Var == null ? 0 : vh7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (vh7Var == null || vh7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = vh7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = vh7.E0(vh7Var.k);
        e9e e9eVar = new e9e();
        e9eVar.a = message.edit_date;
        e9eVar.b = j;
        e9eVar.c = l;
        e9eVar.d = message.translatedText;
        synchronized (l9eVar.w) {
            l9eVar.w.put(E0 + "_" + message.id, e9eVar);
        }
        Log.d("NEWSTR", "premium=" + l9eVar.getUserConfig().p() + " chatTr=" + l9eVar.s() + " avail=" + l9eVar.w(E0) + " hasSetting=" + l9eVar.a.indexOfKey(E0) + " hidden=" + l9eVar.A(E0) + " restricted=" + l9eVar.x(j) + " chatTo=" + l9eVar.m(E0));
        kq7 messagesController = l9eVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && l9eVar.s() && !l9eVar.A(E0) && !l9eVar.x(j)) {
            boolean C = l9eVar.C(E0);
            l9eVar.x.add(Long.valueOf(E0));
            if (l9eVar.a.indexOfKey(E0) >= 0) {
                if (C || !l9eVar.C(E0)) {
                    return;
                }
                e38.f(l9eVar.currentAccount).k(e38.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (l9eVar) {
                l9eVar.b.add(Long.valueOf(E0));
                l9eVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(l9eVar.m(E0))) {
                    l9eVar.d.put(Long.valueOf(E0), l);
                }
                l9eVar.a.put(E0, Boolean.TRUE);
            }
            l9eVar.J();
            ArrayList arrayList = (ArrayList) l9eVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vh7 vh7Var2 = (vh7) obj;
                    if (vh7Var2 != null && l9eVar.a(vh7Var2.k) && vh7Var2.u6(false)) {
                        e38.f(l9eVar.currentAccount).k(2, 0);
                    }
                }
            }
            e38.f(l9eVar.currentAccount).k(e38.R1, Long.valueOf(E0), Boolean.TRUE);
        }
    }

    public final void B1() {
        int i = 0;
        u08 u08Var = this.b[0];
        while (true) {
            t08 t08Var = u08Var.h;
            if (t08Var == null || i >= t08Var.getChildCount()) {
                return;
            }
            View childAt = u08Var.h.getChildAt(i);
            if (childAt instanceof qh4) {
                qh4 qh4Var = (qh4) childAt;
                if (qh4Var.getMessage() != null) {
                    u08Var.g.add(M1(qh4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = pxa.S0;
        if (i != i2) {
            this.w = i2;
            for (u08 u08Var : this.b) {
                t08 t08Var = u08Var.h;
                if (t08Var != null) {
                    t08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < u08Var.h.getChildCount(); i3++) {
                        View childAt = u08Var.h.getChildAt(i3);
                        if (childAt instanceof qh4) {
                            qh4 qh4Var = (qh4) childAt;
                            if (qh4Var.J0 != pxa.S0) {
                                vh7 vh7Var = qh4Var.U;
                                if (vh7Var != null) {
                                    qh4Var.x(vh7Var, qh4Var.V);
                                } else {
                                    qh4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C1() {
        if (this.h) {
            return;
        }
        D1();
        v08 v08Var = this.Y;
        if (v08Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            v08 v08Var2 = (v08) it.next();
            if (v08Var2.b()) {
                z = true;
            } else if (v08Var2.b == v08Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((v08) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        u08[] u08VarArr = this.b;
        for (u08 u08Var : u08VarArr) {
            t08 t08Var = u08Var.h;
            if (g19.B(t08Var)) {
                int i = t08.G3;
                t08Var.U1();
            }
        }
        for (int i2 = 0; i2 < u08VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        u08 u08Var = this.b[i];
        u08Var.a.clear();
        u08Var.b.clear();
        u08Var.c.clear();
        u08Var.d.clear();
        u08Var.e.clear();
        u08Var.g.clear();
        u08Var.q = null;
        u08Var.s = Utilities.b.nextInt(3);
        u08Var.I = null;
        u08Var.v = false;
        u08Var.L.clear();
        a18 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            u08[] u08VarArr = this.b;
            if (i >= u08VarArr.length) {
                return;
            }
            t08 t08Var = u08VarArr[i].h;
            if (t08Var != null) {
                for (int i2 = 0; i2 < t08Var.getChildCount(); i2++) {
                    View childAt = t08Var.getChildAt(i2);
                    if (childAt instanceof qh4) {
                        ((qh4) childAt).B();
                    } else if (childAt instanceof zg4) {
                        ((zg4) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    @Override // kw6
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        mp3 mp3Var = this.H;
        if (mp3Var == null || !this.Q) {
            return;
        }
        mp3Var.post(new c57(mp3Var, (byte) 24));
        this.H.r.getText().clear();
        an.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            u08 u08Var = this.b[i];
            if (!u08Var.H) {
                u08Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                u08Var.A = i == 0;
                u08Var.C = true;
                u08Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    public final void F0(String str) {
        if (an.g(str)) {
            x51.b0(this).i(qo6.M0(2131743643, null)).j();
        }
    }

    public final void F1(z08 z08Var) {
        a18 a18Var;
        if (TextUtils.isEmpty(z08Var.f) || getParentActivity() == null) {
            return;
        }
        a18[] a18VarArr = this.y0;
        int length = a18VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                a18Var = null;
                break;
            }
            a18Var = a18VarArr[i];
            if (a18Var != null && (a18Var.d.contains(z08Var) || a18Var.c.contains(z08Var))) {
                break;
            } else {
                i++;
            }
        }
        if (a18Var != null) {
            u3d u3dVar = new u3d();
            u3dVar.random_id = z08Var.b.random_id;
            u3dVar.media = false;
            ConnectionsManager.getInstance(a18Var.a).sendRequest(u3dVar, null);
        }
        g31.t(getParentActivity(), Uri.parse(z08Var.f), true, false, false, null, null, false, getMessagesController().r4.R2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(an.M(24.0f), an.M(24.0f), an.M(24.0f), an.M(24.0f));
        frameLayout.addView(linearLayout, tzg.e(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        linearLayout.addView(vg0Var, tzg.r(e38.N1, e38.N1, 1));
        q57.e0(this.currentAccount).g2(vg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(i == 1 ? 2131747878 : i == 2 ? 2131747879 : 2131747880, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(qo6.M0(i == 1 ? 2131747881 : i == 2 ? 2131747882 : 2131747883, null));
        l.setTextSize(14.0f);
        qsd.X(l, ord.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        u08 u08Var = this.b[0];
        if (u08Var.E && !u08Var.y && X0(u08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    u08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                u08Var.u = false;
                u08Var.w = false;
                u08Var.H = false;
                u08Var.A = true;
                u08Var.B = u08Var.t;
                this.b0[0] = null;
                t08 t08Var = u08Var.h;
                if (t08Var != null) {
                    t08Var.I0();
                    u08Var.h.j3.O(false);
                    u08Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                z0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final zk2 H0(Context context) {
        tj9 tj9Var = new tj9(context);
        tj9Var.f(R.raw.utyan_empty, e38.N1, e38.N1, null);
        tj9Var.d();
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(qo6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        qsd.X(textView2, ord.s6, getResourceProvider());
        textView2.setGravity(17);
        zk2 zk2Var = new zk2(context, textView, textView2, tj9Var);
        zk2Var.setOrientation(1);
        zk2Var.setGravity(17);
        zk2Var.setPadding(an.M(24.0f), an.M(12.0f), an.M(24.0f), an.M(12.0f));
        zk2Var.addView(tj9Var, tzg.t(e38.N1, e38.N1, 1, 0, 0, 0, 16));
        zk2Var.addView(textView, tzg.o(-1, -2));
        zk2Var.addView(textView2, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return zk2Var;
    }

    public final void H1(int i) {
        t08 t08Var;
        int height;
        int i2;
        int i3;
        a18 a18Var;
        View view;
        Integer num;
        a18 o0 = o0(i);
        u08 u08Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (this.h) {
                return;
            }
            t08 t08Var2 = u08Var.h;
            HashMap hashMap = u08Var.L;
            if (t08Var2 == null || !u08Var.u) {
                return;
            }
            if ((u08Var.t && u08Var.y) || u08Var.w || c1() || (height = (t08Var = u08Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < t08Var.getChildCount(); i4++) {
                View childAt = t08Var.getChildAt(i4);
                if (childAt instanceof qh4) {
                    qh4 qh4Var = (qh4) childAt;
                    if (qh4Var.getMessage() != null) {
                        String M1 = M1(qh4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = u08Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof vh7) {
                    arrayList3.add(M1(((vh7) obj).k));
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
                z08 z08Var = arrayList.isEmpty() ? null : (z08) w50.g(i6, arrayList);
                int indexOf = z08Var == null ? -1 : arrayList3.indexOf(z08Var.i);
                if (z08Var == null) {
                    i2 = i6;
                    i3 = o0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = o0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (z08Var == null || !u08Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    a18Var = o0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && z08Var != null) {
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
                    if (i10 >= i9 && (z08Var == null || f2 >= (height << 1))) {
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
                    o0 = a18Var;
                }
                i10 = -1;
                if (i10 < 0 && z08Var == null && u08Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                z08 z08Var2 = (z08) arrayList2.remove(0);
                z08Var2.i = (String) arrayList3.get(i10);
                arrayList.add(z08Var2);
                i6 = i2;
                i8 = i6;
                o0 = a18Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(u08Var);
            }
            z08 z08Var3 = arrayList.isEmpty() ? null : (z08) w50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (z08Var3 == null || (arrayList3.indexOf(z08Var3.i) <= i7 && !u08Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final t08 I0(Context context, int i) {
        u08 u08Var = this.b[i];
        t08 t08Var = new t08(this, context, i, new e((Object) this, i, (Object) u08Var, (Object) context, (byte) 7), new wg((Object) this, i, (Object) u08Var, (byte) 10), new qi((Object) this, i, (byte) 17));
        t08Var.setClipToPadding(false);
        t08Var.setPadding(0, R0(), 0, S0(i));
        t08Var.l(new p08(this, i, t08Var, u08Var));
        this.glassEngine.b(t08Var);
        return t08Var;
    }

    @Override // kw6
    public final void J() {
        C0();
        zt1 zt1Var = this.x;
        if (zt1Var != null) {
            A1(zt1Var.getCurrentPosition());
        }
    }

    public final void J0(Context context, int i) {
        u08 u08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        w08 w08Var = new w08(context);
        go0 go0Var = this.J0;
        go0 go0Var2 = go0Var;
        if (go0Var == null) {
            bb5 bb5Var = new bb5();
            this.a = bb5Var;
            bb5Var.a(getThemedColor(ord.X5));
            go0 go0Var3 = new go0(bb5Var, bb5Var, bb5Var);
            this.J0 = go0Var3;
            go0Var2 = go0Var3;
        }
        eo0 c = go0Var2.c(w08Var, new xn0(ord.X5, this.resourceProvider), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        w08Var.setBackground(c);
        w08Var.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
        m6h.b(w08Var, 0.02f, 1.2f);
        int i2 = ord.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = an.M(19.0f);
        int themedColor2 = getThemedColor(ord.xi);
        int q1 = ord.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(ord.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, tzg.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(qo6.M0(2131747865, null));
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 5, 0, 0, 0));
        w08Var.addView(linearLayout, tzg.e(-2, -1, 17));
        w08Var.setOnClickListener(new v0(this, i, (byte) 14));
        w08Var.setVisibility(4);
        w08Var.setAlpha(0.0f);
        frameLayout.addView(w08Var, tzg.e(-2, -1, 17));
        u08Var.k = frameLayout;
        u08Var.l = w08Var;
        u08Var.m = linearLayout;
        u08Var.n = imageView;
        u08Var.o = textView;
        u08Var.p = Boolean.FALSE;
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
    public final void J1(int i) {
        wde wdeVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<vh7> arrayList;
        TLRPC.PhotoSize y;
        oh4 oh4Var;
        if (this.h || i < 0) {
            return;
        }
        u08[] u08VarArr = this.b;
        if (i < u08VarArr.length) {
            u08 u08Var = u08VarArr[i];
            t08 t08Var = u08Var.h;
            ArrayList arrayList2 = u08Var.a;
            if (t08Var == null || (wdeVar = t08Var.j3) == null || arrayList2.isEmpty() || (M0 = t08Var.i3.M0()) < 0) {
                return;
            }
            int[] iArr = this.H0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    lce G = wdeVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof vh7) {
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
                hk4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof vh7) {
                        i4++;
                        vh7 vh7Var = (vh7) obj2;
                        ArrayList arrayList3 = (ArrayList) u08Var.c.get(vh7Var);
                        v08 v08Var = (v08) this.Z.get(I1(i, vh7Var));
                        if (v08Var == null) {
                            v08Var = this.Y;
                        }
                        boolean z2 = v08Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(vh7Var);
                        ?? r9 = z;
                        for (vh7 vh7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = qh4.V0;
                                int b1 = z2 ? an.b1(z) : an.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = qh4.s(vh7Var2);
                                u08 u08Var2 = u08Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = hk4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        oh4Var = new oh4(oz5.i(y2, s), y2);
                                    }
                                    oh4Var = null;
                                } else {
                                    TLRPC.Document I0 = vh7Var2.I0();
                                    if (I0 != null && (y = hk4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        oh4Var = new oh4(oz5.c(y, I0), y);
                                    }
                                    oh4Var = null;
                                }
                                if (oh4Var == null) {
                                    u08Var = u08Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = oh4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = hk4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!hk4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new x08(vh7Var, photoSize, i));
                                                fileLoader.Y(oh4Var.a, vh7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    u08Var = u08Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    u08Var = u08Var;
                    z = false;
                }
            }
        }
    }

    public final void K0(String str) {
        HashSet g = p18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            p18.o(this.currentAccount, g);
            p18.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        x51.b0(this).K(R.raw.msg_translate, a8e.A0(an.X2(qo6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, a8e.G0(str, zArr, null)))), qo6.M0(2131745051, null), new yz7(this, (byte) 13)).j();
    }

    public final void K1(rx1 rx1Var, int i, vh7 vh7Var) {
        qi4 M0 = M0(i, vh7Var, "open_post", null);
        oi4 oi4Var = M0.f;
        if (oi4Var != null) {
            rx1Var.Rb = new k11(oi4Var, new int[]{M0.d}, vh7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        rx1Var.Sb = M0;
    }

    public final String L0(int i, vh7 vh7Var) {
        String j;
        if (i == 0 && vh7Var != null && e28.f(this.currentAccount)) {
            TLRPC.Message message = vh7Var.k;
            e28 e28Var = this.u0;
            if (e28Var.k(message) != 0 && (j = e28Var.j(vh7Var.k)) != null && !"?".equals(j) && a8e.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(e38.p2);
        c8Var.setOnClickListener(new j46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final qi4 M0(int i, vh7 vh7Var, String str, String str2) {
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k)));
        long E0 = vh7.E0(vh7Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        u08[] u08VarArr = this.b;
        Integer num = (Integer) u08VarArr[i].e.get(M1(vh7Var.k));
        return new qi4(E0, j, num != null ? num.intValue() : vh7Var.i1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (oi4) u08VarArr[i].d.get(M1(vh7Var.k)), ni4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(an.M(220.0f));
        linearLayout.setMinimumHeight(an.M(64.0f));
        int themedColor = getThemedColor(ord.z8);
        int themedColor2 = getThemedColor(ord.y8);
        int themedColor3 = getThemedColor(ord.C5);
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
            linearLayout2.addView(imageView, tzg.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(qo6.M0(z ? 2131747870 : 2131747863, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, tzg.t(-2, -2, 1, 0, 3, 0, 0));
            float M = an.M(i);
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
            linearLayout2.setOnClickListener(new x03(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, tzg.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (kq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        kq7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        u08[] u08VarArr = this.b;
        g2(u08VarArr[0]);
        g2(u08VarArr[1]);
    }

    public final void O1(qi4 qi4Var) {
        this.e0.b();
        String i = ni4.i(this.currentAccount);
        if (i != null) {
            ni4.e.postRunnable(new hi4(i, qi4Var, (byte) 0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int P0() {
        if (!this.Q) {
            zt1 zt1Var = this.x;
            int currentPosition = zt1Var != null ? zt1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (W0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.v0 && !this.w0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.n0 == 0 && this.r0 && b2() == 2 && !this.o0.equals(this.p0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void P1(int i) {
        a18 o0 = o0(i);
        if (o0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        xz7 xz7Var = new xz7(this, i, (byte) 1);
        if (o0.g || o0.h || !o0.c.isEmpty()) {
            return;
        }
        o0.g = true;
        e2d e2dVar = new e2d();
        e2dVar.for_you = o0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(e2dVar, new oc((byte) 0), new en7(o0, xz7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, vh7 vh7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k)));
        if (TextUtils.isEmpty(yg2.K(O0, false))) {
            sb = null;
        } else {
            String K = yg2.K(getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k))), false);
            String k = w50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = w50.l(k, "c/");
                l.append(-vh7.E0(vh7Var.k));
                l.append("/");
                l.append(vh7Var.i1());
                sb = l.toString();
            } else {
                StringBuilder p = g19.p(k, K, "/");
                p.append(vh7Var.i1());
                sb = p.toString();
            }
        }
        bxa bxaVar = new bxa(getParentActivity(), arrayList, null, yg2.V(O0), sb, false, this.resourceProvider);
        bxaVar.m2 = new jr((Object) this, i, (Object) vh7Var, (byte) 11);
        showDialog(bxaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            u08 u08Var = this.b[i];
            at7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = u08Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof vh7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    vh7 vh7Var = (vh7) obj;
                    ArrayList arrayList3 = (ArrayList) u08Var.c.get(vh7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = vh7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            vh7 vh7Var2 = (vh7) obj2;
                            if (vh7Var2 != null && (message = vh7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            h3c h3cVar = u08Var.I;
            h3c h3cVar2 = u08Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new tk7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) h3cVar, (Object) h3cVar2, (byte) 23));
        }
    }

    public final int R0() {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (n4bVar.getOccupyStatusBar() ? an.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        t08 t08Var = this.b[0].h;
        String str = null;
        if (t08Var != null && t08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < t08Var.getChildCount()) {
                View childAt = t08Var.getChildAt(i);
                if (childAt instanceof qh4) {
                    qh4 qh4Var = (qh4) childAt;
                    if (qh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > t08Var.getPaddingTop()) {
                        str2 = M1(qh4Var.getMessage().k);
                        i3 = childAt.getTop() - t08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        kq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = an.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        u08 u08Var;
        t08 t08Var;
        if (i >= 0) {
            u08[] u08VarArr = this.b;
            if (i >= u08VarArr.length || (t08Var = (u08Var = u08VarArr[i]).h) == null) {
                return;
            }
            if (t08Var.i3.K0() < 2) {
                u08Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            j97 j97Var = u08Var.i;
            if (j97Var == null) {
                t08 t08Var2 = u08Var.h;
                j97Var = new j97(t08Var2, t08Var2.i3);
                u08Var.i = j97Var;
                j97Var.h = new vz7(this);
                j97Var.i = new z24(this, (byte) 1);
            }
            j97Var.e(1);
            u08Var.i.d(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((an.M(48.0f) + (R0() - an.M(9.0f))) - an.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        u08[] u08VarArr = this.b;
        u08 u08Var = u08VarArr[2];
        yz7 yz7Var = this.V;
        if (yz7Var != null) {
            an.r(yz7Var);
        }
        this.V = null;
        u08Var.a.clear();
        u08Var.b.clear();
        u08Var.c.clear();
        u08Var.d.clear();
        z0(2);
        u08Var.e.clear();
        u08Var.q = null;
        u08Var.u = false;
        u08Var.w = false;
        u08Var.v = false;
        u08Var.x = false;
        g2(u08Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            t08 t08Var = u08VarArr[2].h;
            r0(this.x, !z);
            r0(t08Var, z);
            if (z) {
                t08Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new b08(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        yz7 yz7Var2 = new yz7(this, b);
        this.V = yz7Var2;
        an.i3(yz7Var2, 500L);
    }

    public final int U0() {
        n4b n4bVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - an.M(48.0f)) / 2) + ((n4bVar == null || !n4bVar.getOccupyStatusBar()) ? 0 : an.m);
    }

    public final float U1(int i) {
        t08 t08Var;
        View m;
        int M = an.M(48.0f);
        if (i < 0 || i >= 2 || (t08Var = this.b[i].h) == null || t08Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (t08Var.i3.K0() > 0 || (m = t08Var.i3.m(0)) == null || (t08Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, t08Var.getPaddingTop() - m.getY()));
    }

    @Override // t8f
    public final void V() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, vh7 vh7Var, boolean z) {
        if (z) {
            O1(M0(i, vh7Var, "feed.likePost", null));
            sw2.v(null, 2131747869, x51.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        vq7 vq7Var = new vq7(new WeakReference(this), new int[]{2}, (byte) 23);
        this.e0.b();
        int i2 = this.currentAccount;
        qi4 M0 = M0(i, vh7Var, "feed.dislikePost", null);
        String i3 = ni4.i(i2);
        if (i3 != null) {
            ni4.e.postRunnable(new p33(M0, vq7Var, i3));
        }
        p18.m(this.currentAccount, -vh7.E0(vh7Var.k), new ee5((Object) this, (Object) vq7Var, (byte) 15), true);
        u08 u08Var = this.b[i];
        if (u08Var.a.remove(vh7Var)) {
            u08Var.c.remove(vh7Var);
            g2(u08Var);
        }
        sw2.v(null, 2131747862, x51.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void W1(boolean z, boolean z2) {
        u08[] u08VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            kq7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                u08VarArr = this.b;
                if (i >= u08VarArr.length) {
                    break;
                }
                q08[] q08VarArr = this.b0;
                if (z2) {
                    q08 q08Var = q08VarArr[i];
                    if (q08Var != null) {
                        q08Var.d = false;
                    }
                } else {
                    q08VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((v08) it.next()).a(f);
            }
            this.Y.a(f);
            if (kq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(u08VarArr[i2]);
            }
        }
    }

    @Override // t8f
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof lw6) {
                    ((lw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final jo0 Y0(boolean z) {
        jo0 jo0Var = new jo0(this.resourceProvider);
        jo0Var.e = new bt7((byte) 5);
        jo0Var.f(285212672, 117440511);
        jo0Var.e(TLObject.FLAG_29, 301989887);
        jo0Var.d(TLObject.FLAG_29, 83886079);
        float O = an.O(z ? 1.75f : 2.667f);
        float O2 = an.O(z ? 0.6f : 0.85f);
        jo0Var.n = O;
        jo0Var.r = O2;
        float O3 = an.O(0.4f);
        float O4 = an.O(0.4f);
        jo0Var.f = O3;
        jo0Var.h = O4;
        return jo0Var;
    }

    public final void Y1(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new b08(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(d93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(zg4 zg4Var) {
        final z08 ad = zg4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final y66 L = y66.L(this, zg4Var);
                y66 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, qo6.M0(2131753710, null), new sq1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = g31.x(parse, null, null, g31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: g08
                        public final /* synthetic */ y08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            z08 z08Var = ad;
                            y66 y66Var = L;
                            y08 y08Var = this.b;
                            switch (b3) {
                                case 0:
                                    y66Var.v();
                                    y08Var.F1(z08Var);
                                    break;
                                default:
                                    y08Var.s1(y66Var, z08Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        zn textView = c8Var2.getTextView();
                        textView.setMaxWidth(an.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new h08(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new h08(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, qo6.M0(2131744701, null), new s30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, qo6.M0(2131751690, null), new h08(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, qo6.M0(2131754939, null), new yz7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, qo6.M0(2131745792, null), new Runnable(this) { // from class: g08
                        public final /* synthetic */ y08 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            z08 z08Var = ad;
                            y66 y66Var = L;
                            y08 y08Var = this.b;
                            switch (b32) {
                                case 0:
                                    y66Var.v();
                                    y08Var.F1(z08Var);
                                    break;
                                default:
                                    y08Var.s1(y66Var, z08Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i);
                        }
                    }
                    if (c8Var != null) {
                        c8Var.n(12, true, c8Var == c8Var3);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = an.M(16.0f) + an.M(8.0f) + (an.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = an.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = zg4Var.getWidth();
                int height2 = zg4Var.getHeight();
                float M4 = width - an.M(16.0f);
                float f = width;
                float y = qz6.y((height - M2) - an.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = an.M(22.0f) / y;
                V0();
                L.Z(new r08(M5, y, getThemedColor(ord.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = y;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - y) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        wb wbVar = this.I0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.I0.setVisibility(8);
        this.I0.setBackground(null);
        X1(true);
    }

    public final void a2() {
        n4b n4bVar;
        View backButton;
        t08 t08Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (n4bVar = this.simpleActionBar) == null || (backButton = n4bVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ns5 ns5Var = this.F0;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        ns5 ns5Var2 = new ns5(getParentActivity(), 1);
        ns5Var2.r(true);
        ns5Var2.d = 3500L;
        ns5Var2.a0 = true;
        ns5Var2.e = true;
        ns5Var2.s(12.0f);
        ns5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        ns5Var2.x(14.0f);
        ns5Var2.j1 = an.O(16.0f);
        ns5Var2.H = an.O(7.0f);
        ns5Var2.I = an.O(6.0f);
        ns5Var2.k1 = an.O(2.5f);
        ns5Var2.l1 = an.O(4.0f);
        this.F0 = ns5Var2;
        ns5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, an.M(8.0f), 0);
        zt1 zt1Var = this.x;
        u08 u08Var = this.b[zt1Var != null ? zt1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (t08Var = u08Var.h) == null) {
            ns5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            ns5Var2.Y0 = t08Var;
            ns5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131747847, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) qo6.M0(2131747846, null));
        ns5Var2.v(spannableStringBuilder);
        ns5Var2.u0 = new vq7(this, ns5Var2, (byte) 21);
        ((FrameLayout) this.fragmentView).addView(ns5Var2, tzg.e(-1, e38.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ns5Var2.q(0.0f, scaleX - ns5Var2.getPaddingLeft());
        ns5Var2.setTranslationY((height - an.O(1.67f)) + an.M(4.0f));
        ns5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        u08 u08Var = this.b[i];
        if ((i != 2 && !u08Var.E) || !u08Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !u08Var.y) {
            return u08Var.t || !u08Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (kq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || p18.b(this.currentAccount) <= 0) {
            return (kq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || p18.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((v08) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((v08) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof vh7) {
                long E0 = vh7.E0(((vh7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && p18.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 11));
        t4b E = this.simpleActionBar.E();
        this.W = E;
        byte b2 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(qo6.M0(2131747857, null));
        af6 af6Var = new af6((byte) 5, context, this);
        vz7 vz7Var = new vz7(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, vz7Var);
        int i = ord.X5;
        qsd.h(i, getResourceProvider(), af6Var);
        this.fragmentView = af6Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        zt1 zt1Var = new zt1((byte) 4, context, this);
        this.x = zt1Var;
        zt1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new wp0((byte) 3, context, this));
        af6Var.addView(this.x, tzg.e(-1, -1, e38.D1));
        u08[] u08VarArr = this.b;
        u08VarArr[2].h = I0(context, 2);
        u08VarArr[2].h.setAlpha(0.0f);
        u08VarArr[2].h.setVisibility(8);
        af6Var.addView(u08VarArr[2].h, tzg.c(-1.0f, -1));
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        zt1 zt1Var2 = this.x;
        n4b n4bVar = this.simpleActionBar;
        krd krdVar = this.resourceProvider;
        baseSimpleGlass.n = af6Var;
        baseSimpleGlass.o = zt1Var2;
        baseSimpleGlass.a.c(zt1Var2);
        baseSimpleGlass.l(af6Var, n4bVar, krdVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new vi0(this, af6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        o08 o08Var = new o08(this, context);
        this.O = o08Var;
        o08Var.setImportantForAccessibility(2);
        af6Var.addView(this.O, af6Var.indexOfChild(this.simpleActionBar), tzg.e(-1, 0, 48));
        mp3 mp3Var = new mp3(context, this.resourceProvider, b2);
        mp3Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        mp3Var.setPivotX(0.0f);
        mp3Var.setPivotY(0.0f);
        String M0 = qo6.M0(2131745398, null);
        n7 n7Var = mp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(qo6.M0(2131745398, null));
        eo0 c = getBaseSimpleGlass().c.c(mp3Var, null, false);
        c.q(Y0(false));
        mp3Var.setupBlurredBackground(c);
        mp3Var.setBlurredBackgroundVisibility(0.0f);
        byte b3 = 15;
        n7Var.setOnFocusChangeListener(new lv0(this, b3));
        mp3Var.setCloseButtonOnClickListener(new yz7(this, b));
        mp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new is6(this, (byte) 6));
        this.H = mp3Var;
        af6Var.addView(mp3Var, af6Var.indexOfChild(this.O), tzg.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        m08 m08Var = new m08(context, this.resourceProvider);
        eo0 c2 = getBaseSimpleGlass().c.c(m08Var, null, false);
        c2.q(Y0(true));
        c2.s(an.M(18.0f));
        c2.r(an.M(6.666f));
        m08Var.setBlurredBackground(c2);
        m08Var.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        m08Var.setDelegate(new zo4((Object) this, (byte) 22));
        m08Var.a(0, 0, qo6.M0(2131747872, null));
        m08Var.a(1, 1, qo6.M0(2131754355, null));
        m08Var.J.setItemAnimator(null);
        m08Var.M.f();
        m08Var.j(1.0f, 0);
        this.y = m08Var;
        this.simpleActionBar.addView(m08Var, tzg.e(-2, -2, 1));
        go0 go0Var = this.J0;
        if (go0Var == null) {
            bb5 bb5Var = new bb5();
            this.a = bb5Var;
            bb5Var.a(getThemedColor(i));
            go0 go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
            this.J0 = go0Var2;
            go0Var = go0Var2;
        }
        k79 k79Var = new k79(context);
        this.L = k79Var;
        eo0 c3 = go0Var.c(k79Var, new xn0(i, this.resourceProvider), false);
        c3.r(an.M(8.0f));
        c3.s(an.M(22.0f));
        this.L.setBackground(c3);
        m6h.b(this.L, 0.02f, 1.2f);
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.M = z71Var;
        z71Var.setUseWrapContent(true);
        this.M.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(qo6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, tzg.e(-2, -1, 17));
        this.L.setOnClickListener(new wz7(this, b));
        af6Var.addView(this.L, tzg.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new i00(this, b3));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return af6Var;
    }

    @Override // org.telegram.ui.ActionBar.e, kw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            u08[] u08VarArr = this.b;
            int length = u08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    t08 t08Var = u08VarArr[i].h;
                    if (g19.B(t08Var) && t08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        zt1 zt1Var = this.x;
                        if (zt1Var != null && !zt1Var.r()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + r0[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void d2(int i) {
        t08 t08Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        zt1 zt1Var = this.x;
        if (zt1Var == null || zt1Var.getCurrentPosition() == i) {
            u08 u08Var = this.b[i];
            HashSet hashSet = u08Var.f;
            if (hashSet.isEmpty() || (t08Var = u08Var.h) == null || t08Var.getChildCount() == 0) {
                return;
            }
            t08 t08Var2 = u08Var.h;
            int round = Math.round(T0(i));
            int height = t08Var2.getHeight() - t08Var2.getPaddingBottom();
            View m = t08Var2.i3.m(0);
            if (m == null || m.getTop() < round - an.M(1.0f)) {
                int i2 = -1;
                if (t08Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < t08Var2.getChildCount(); i3++) {
                        View childAt = t08Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - an.M(1.0f) && childAt.getBottom() <= an.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            lce G = t08Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof vh7) {
                                    String M1 = M1(((vh7) obj).k);
                                    if (hashSet.contains(M1)) {
                                        hashSet2.add(M1);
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

    /* JADX WARN: Removed duplicated region for block: B:115:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0154  */
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        t08 t08Var;
        t08 t08Var2;
        h3c h3cVar;
        if (i == e38.Q) {
            y1(1, true);
            return;
        }
        int i7 = e38.R;
        u08[] u08VarArr = this.b;
        if (i == i7) {
            g2(u08VarArr[0]);
            g2(u08VarArr[1]);
            v0();
            boolean z = p18.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            zt1 zt1Var = this.x;
            if (zt1Var == null || zt1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == e38.W3) {
            boolean L3 = getMessagesController().L3();
            if (this.t0 != L3) {
                this.t0 = L3;
                g2(u08VarArr[0]);
                v0();
                return;
            }
            return;
        }
        if (i == e38.S) {
            iec iecVar = (iec) objArr[0];
            if (iecVar.filter_id != 0 || (h3cVar = iecVar.max_position) == null) {
                return;
            }
            u08 u08Var = u08VarArr[1];
            if (d1(h3cVar, u08Var.J)) {
                u08Var.J = iecVar.max_position;
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new rn7(messagesStorage, u08Var.I, u08Var.J, (byte) 9));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == e38.r) {
            if (kq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = p18.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(u08VarArr[1]);
            }
            w1();
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!yg2.V(O0) || yg2.r0(O0)) {
            return;
        }
        u08 u08Var2 = u08VarArr[1];
        boolean z2 = u08Var2.u;
        ArrayList arrayList = u08Var2.a;
        if (!z2) {
            return;
        }
        if (u08Var2.t && u08Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (t08Var2 = u08Var2.h) == null || t08Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = u08Var2.h.i3.K0();
            View m = i3 >= 0 ? u08Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - u08Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((vh7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && q0(u08Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && u08Var2.J == null) {
                            u08Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (t08Var = u08Var2.h) == null) {
                        g2(u08Var2);
                    } else {
                        t08Var.j3.O(false);
                        if (i3 >= 0) {
                            u08Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(u08Var2);
                    Q1(1);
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

    public final boolean e1(int i, vh7 vh7Var) {
        v08 v08Var = (v08) this.Z.get(I1(i, vh7Var));
        return (v08Var != null ? v08Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        u08 u08Var;
        t08 t08Var;
        e28 e28Var;
        if (i != 0 || !e28.f(this.currentAccount) || (t08Var = (u08Var = this.b[i]).h) == null || t08Var.j3 == null) {
            return;
        }
        int K02 = t08Var.i3.K0();
        int M0 = u08Var.h.i3.M0();
        if (K02 >= 0) {
            int size = u08Var.h.j3.H.size();
            while (true) {
                e28Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                lce G = u08Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof vh7) {
                        TLRPC.Message message = ((vh7) obj).k;
                        int i2 = e28Var.a;
                        if (e28.d(message) && e28.f(i2) && !e28Var.l) {
                            c28.b(i2).c(new z18(e28Var, message, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                lce G2 = u08Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof vh7) {
                        TLRPC.Message message2 = ((vh7) obj2).k;
                        int i5 = e28Var.a;
                        if (e28.d(message2) && e28.f(i5) && !e28Var.l) {
                            String g = e28.g(message2);
                            if (!e28Var.c.containsKey(g) && !e28Var.d.containsKey(g)) {
                                c28.b(i5).c(new z18(e28Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        t08 t08Var;
        u08 u08Var;
        if (qo6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        u08[] u08VarArr = this.b;
        if (z2) {
            u08Var = u08VarArr[2];
        } else {
            zt1 zt1Var = this.x;
            if (zt1Var == null) {
                t08Var = null;
                return g19.B(t08Var) && t08Var.r3;
            }
            u08Var = u08VarArr[zt1Var.getCurrentPosition()];
        }
        t08Var = u08Var.h;
        if (g19.B(t08Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(t08 t08Var) {
        this.s0 = null;
        if (this.b[1].h != t08Var) {
            return;
        }
        t08Var.j3.O(false);
        t08Var.B0(0);
        t08Var.setTranslationY(an.M(12.0f));
        t08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(d93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(u08 u08Var) {
        t08 t08Var = u08Var.h;
        if (t08Var != null) {
            t08Var.j3.O(true);
        }
        if (u08Var.h == null || !e28.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            u08[] u08VarArr = this.b;
            if (i >= u08VarArr.length) {
                i = -1;
                break;
            } else if (u08VarArr[i] == u08Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            u08Var.h.post(new xz7(this, i, b));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x038d, code lost:
    
        if (r7.booleanValue() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04fc, code lost:
    
        if (r28 != 2) goto L225;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h1(int i, u08 u08Var, Context context, ArrayList arrayList) {
        boolean z;
        di4 di4Var;
        di4 di4Var2;
        di4 di4Var3;
        di4 di4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        di4 di4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        a18 o0 = o0(i);
        boolean z4 = o0 != null;
        HashMap hashMap = new HashMap();
        if (o0 != null) {
            ArrayList arrayList2 = o0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                z08 z08Var = (z08) obj;
                if (!z08Var.j && (str = z08Var.i) != null) {
                    hashMap.put(str, z08Var);
                }
            }
        }
        yg4 yg4Var = new yg4();
        yg4Var.a = z4;
        yg4Var.c = snf.a[0];
        yg4Var.d = false;
        yg4Var.b = (byte) 4;
        boolean z5 = X0(u08Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                di4Var = null;
            } else {
                if (b2 == 1) {
                    di4Var = new di4("news_sources", "archive");
                    int max = Math.max(1, p18.b(this.currentAccount));
                    di4Var.c = qo6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    zh4 zh4Var = new zh4(new yz7(this, (byte) 14), qo6.M0(2131747832, null), true);
                    ArrayList arrayList3 = di4Var.l;
                    arrayList3.add(zh4Var);
                    arrayList3.add(new zh4(new yz7(this, (byte) 15), qo6.M0(2131747833, null), false));
                    z = z4;
                } else {
                    di4 di4Var6 = new di4("news_sources", "folders");
                    di4Var6.c = qo6.M0(2131747835, null);
                    ArrayList d = p18.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (kq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(p18.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.p0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        qp7 qp7Var = (qp7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        di4Var6.i.add(new bi4(qp7Var.b, String.valueOf(qp7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(qp7Var.a))) {
                            di4Var6.j.add(String.valueOf(qp7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    di4Var6.k = new zz7(this, (byte) 4);
                    di4Var = di4Var6;
                }
                if (this.n0 != 0) {
                    di4Var.m = new yz7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            di4Var = null;
        }
        if (di4Var != null) {
            arrayList.add(ci4.i(di4Var));
        }
        if (!z5 || i == 2 || (kq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            di4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            di4Var2 = new di4("news_pinch", "hint");
            di4Var2.c = qo6.M0(z8 ? 2131747861 : 2131747860, null);
            di4Var2.g = "pinch";
            di4Var2.f = Boolean.valueOf(!z8);
            di4Var2.e = new k08(this, z8);
            di4Var2.h = new yz7(this, (byte) 7);
            if (this.C0) {
                di4Var2.m = new yz7(this, (byte) 8);
            }
        }
        if (di4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(p18.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!kq7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().L3()))) {
            di4Var4 = new di4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                di4Var3 = di4Var2;
                di4Var4.c = qo6.M0(2131747826, null);
                p0(di4Var4, this.currentAccount, this.x0);
                di4Var4.k = new zz7(this, (byte) 3);
            } else {
                String l = e28.l(this.currentAccount);
                String H0 = a8e.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                di4Var4.c = qo6.a0(null, null, 2131747828, l);
                di4Var3 = di4Var2;
                zh4 zh4Var2 = new zh4(new yz7(this, (byte) 9), qo6.M0(2131747825, null), true);
                ArrayList arrayList5 = di4Var4.l;
                arrayList5.add(zh4Var2);
                arrayList5.add(new zh4(new yz7(this, (byte) 10), qo6.M0(2131747829, null), false));
            }
            if (this.w0) {
                di4Var4.m = new yz7(this, (byte) 11);
            }
        } else {
            di4Var3 = di4Var2;
            di4Var4 = null;
        }
        ArrayList arrayList6 = u08Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof vh7) {
                vh7 vh7Var = (vh7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-vh7.E0(vh7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (di4Var3 != null && i7 == this.E0) {
                    arrayList.add(ci4.i(di4Var3));
                    di4Var3 = null;
                }
                if (di4Var4 != null && i7 == 3) {
                    arrayList.add(ci4.i(di4Var4));
                    di4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = vh7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(vh7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(vh7.E0(vh7Var.k));
                            hashSet2 = hashSet5;
                            di4Var5 = di4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(p18.h(this.currentAccount, vh7.E0(vh7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            di4Var5 = di4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(vh7.E0(message)))) {
                        hashSet2 = hashSet5;
                        di4Var5 = di4Var4;
                        z3 = z5;
                    }
                    di4Var4 = di4Var5;
                }
                hashSet2 = hashSet5;
                di4Var5 = di4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) u08Var.c.get(vh7Var);
                int i9 = jh4.b;
                lce M = lce.M(jh4.class);
                M.H = vh7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = vh7Var.i1();
                M.C = vh7.E0(vh7Var.k);
                arrayList.add(M);
                i7++;
                z08 z08Var2 = (!z || hashMap.isEmpty()) ? null : (z08) hashMap.get(M1(vh7Var.k));
                if (z08Var2 != null) {
                    int i10 = vg4.b;
                    lce M2 = lce.M(vg4.class);
                    M2.H = z08Var2;
                    M2.I = yg4Var;
                    M2.d = (int) (-(z08Var2.a + 1000));
                    arrayList.add(M2);
                }
                di4Var4 = di4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = p18.j(arrayList9);
                    zz7 zz7Var = new zz7(this, (byte) 2);
                    int i11 = ah4.b;
                    lce M3 = lce.M(ah4.class);
                    M3.H = new bh4(j, this.d, zz7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(lce.e(-2, qo6.M0(2131745613, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (u08Var.r == null) {
                it4 it4Var = new it4(context, this.resourceProvider);
                u08Var.r = it4Var;
                it4Var.setViewType(39);
                z2 = false;
                u08Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(lce.r(u08Var.r, z2));
        } else if ((i == 2 || (!u08Var.y && u08Var.E)) && (u08Var.t || !u08Var.u)) {
            arrayList.add(lce.q(-10, 39));
        } else if (u08Var.w) {
            ViewGroup viewGroup = u08Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, u08Var.s);
                u08Var.q = viewGroup;
            }
            arrayList.add(lce.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !u08Var.t && u08Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((lce) obj4).H instanceof vh7) {
                    }
                }
                ViewGroup viewGroup2 = u08Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, u08Var.s);
                    u08Var.q = viewGroup2;
                }
                lce lceVar = new lce(-1);
                lceVar.c = viewGroup2;
                lceVar.A = -2;
                arrayList.add(lceVar);
            }
            if (!u08Var.t && u08Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = u08Var.v ? 2 : 2;
                }
                if (u08Var.q == null) {
                    u08Var.q = i == i2 ? H0(context) : G0(context, u08Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(lce.r(u08Var.q, true));
                } else {
                    ((lce) w50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = u08Var.q;
                    lce lceVar2 = new lce(-1);
                    lceVar2.c = viewGroup3;
                    lceVar2.A = -2;
                    arrayList.add(lceVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((lce) w50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((lce) obj5).H;
                if (obj6 instanceof vh7) {
                    hashSet7.add(e28.g(((vh7) obj6).k));
                }
            }
            e28 e28Var = this.u0;
            HashSet hashSet8 = e28Var.e;
            ArrayList arrayList10 = e28Var.g;
            int i14 = e28Var.a;
            String l2 = e28.l(i14);
            ArrayList arrayList11 = e28Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(e28.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(e28.a(message2, l2));
                    int i15 = e28Var.k;
                    String str2 = message2.message;
                    e28Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                e28Var.k = 0;
                c57 c57Var = e28Var.j;
                if (c57Var != null) {
                    an.r(c57Var);
                    e28Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                a28 a28Var = (a28) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = a28Var.a;
                    hashSet = a28Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = a28Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(e28.g((TLRPC.Message) a28Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    a28Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(a28Var.d, true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r12.L.getVisibility() != (r0 ? 0 : 8)) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h2(boolean z) {
        int S0;
        int P0;
        boolean z2 = P0() != 0;
        if (this.L != null) {
            Boolean bool = this.N;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.L.setEnabled((z2 || this.f) ? false : true);
                this.M.setLoading(this.f);
                P0 = P0();
                if (P0 != 0) {
                    this.q0 = P0;
                }
                int i = this.q0;
                int size = (i != 2 ? this.o0 : i == 3 ? this.x0 : this.d).size();
                int i2 = this.q0;
                String M0 = qo6.M0((i2 != 2 || i2 == 3) ? 2131747834 : 2131747858, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = an.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                k79 k79Var = this.L;
                if (z2) {
                    if (k79Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(an.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(d93.h).withEndAction(null).start();
                } else {
                    k79Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(an.M(10.0f)).setDuration(320L).setInterpolator(d93.h).withEndAction(new yz7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : an.M(10.0f));
                this.L.setVisibility(z2 ? 0 : 8);
            }
            this.L.setEnabled((z2 || this.f) ? false : true);
            this.M.setLoading(this.f);
            P0 = P0();
            if (P0 != 0) {
            }
            int i3 = this.q0;
            int size2 = (i3 != 2 ? this.o0 : i3 == 3 ? this.x0 : this.d).size();
            int i22 = this.q0;
            String M02 = qo6.M0((i22 != 2 || i22 == 3) ? 2131747834 : 2131747858, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = an.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            u08[] u08VarArr = this.b;
            if (i4 >= u08VarArr.length) {
                return;
            }
            u08 u08Var = u08VarArr[i4];
            if (u08Var.h != null && u08Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                t08 t08Var = u08Var.h;
                t08Var.setPadding(0, t08Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = u08Var.q;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i1(int i, u08 u08Var, lce lceVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof zg4) {
            zg4 zg4Var = (zg4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = zg4Var.T;
            wg4 wg4Var = zg4Var.V;
            float f4 = wg4Var.i;
            wg4 wg4Var2 = zg4Var.W;
            float V1 = an.V1(f4, wg4Var2.i, f3);
            float V12 = an.V1(wg4Var.j, wg4Var2.j, f3);
            RectF rectF = zg4Var.y;
            rectF.set(V1 - an.M(8.0f), V12 - an.M(16.0f), V1 + zg4Var.e0 + an.M(8.0f), V12 + an.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && zg4Var.N.b != 4) {
                zg4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!zg4Var.a() || zg4Var.N.b != 3 || !zg4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = wg4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        zg4.l(f3, rectF, wg4Var.e[i3], rectFArr[i3]);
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
                Z1(zg4Var);
                return;
            }
            if (i2 == 1) {
                zp5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            z08 ad = zg4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = lceVar.H;
        int i4 = -1;
        if (!(obj instanceof vh7)) {
            int i5 = lceVar.d;
            if (i5 == -1) {
                y1(i, u08Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        vh7 vh7Var = (vh7) obj;
        qh4 qh4Var = view instanceof qh4 ? (qh4) view : null;
        if (qh4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            hh4 hh4Var = qh4Var.O;
            if (qh4Var.h0 >= 1.0f && hh4Var.getVisibility() == 0 && floatValue4 >= hh4Var.getTop() && floatValue4 <= hh4Var.getBottom()) {
                float scrollX = (floatValue3 + hh4Var.getScrollX()) - qh4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = qh4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + qh4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(qh4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = ni4.f((vh7) arrayList.get(i4));
            vh7 message = qh4Var.getMessage();
            qi4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            vh7 vh7Var2 = (vh7) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, vh7.E0(vh7Var2.k), 0L, 0L, new l08(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (qh4Var != null && qh4Var.h0 > 0.5f && qh4Var.b0 && qh4Var.G0 > qh4Var.H0 && qh4Var.i0 < 1.0f) {
            if (qh4Var.getParent() instanceof View) {
                View view2 = (View) qh4Var.getParent();
                float showMoreBottom = qh4Var.getShowMoreBottom() + qh4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, vh7Var);
            HashMap hashMap = this.a0;
            v08 v08Var = (v08) hashMap.get(I1);
            if (v08Var == null || v08Var.b < 1.0f) {
                O1(M0(i, vh7Var, "expand", null));
            }
            if (v08Var == null) {
                v08Var = new v08(this, 0.0f, 0.0f);
                hashMap.put(I1, v08Var);
            }
            v08Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = vh7.E0(vh7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", vh7Var.i1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, vh7Var);
            rx1 rx1Var = new rx1(bundle);
            rx1Var.Kb = vh7Var;
            this.e0.b();
            K1(rx1Var, i, vh7Var);
            presentFragment(rx1Var);
        }
    }

    public final void i2(boolean z) {
        u4b u4bVar = this.P;
        if (u4bVar != null) {
            u4bVar.setContentDescription(qo6.M0(this.X ? 2131747876 : 2131747873, null));
            tj9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                qj9 qj9Var = new qj9(R.raw.media_shrink, an.M(24.0f), an.M(24.0f));
                qj9Var.N(iconView);
                qj9Var.F(true);
                qj9Var.h = true;
                qj9Var.G(0);
                this.z0 = qj9Var;
                qj9 qj9Var2 = new qj9(R.raw.media_enlarge, an.M(24.0f), an.M(24.0f));
                qj9Var2.N(iconView);
                qj9Var2.F(true);
                qj9Var2.h = true;
                qj9Var2.G(0);
                this.A0 = qj9Var2;
            }
            qj9 qj9Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                qj9Var3.stop();
                qj9Var3.J(qj9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(qj9Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(qj9Var3);
                qj9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, lce lceVar, View view) {
        final vh7 vh7Var;
        y66 y66Var;
        final int i2;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final y08 y08Var = this;
        if (view instanceof zg4) {
            y08Var.Z1((zg4) view);
            return Boolean.TRUE;
        }
        Object obj = lceVar.H;
        if (!(obj instanceof vh7) || !(view instanceof qh4)) {
            return Boolean.FALSE;
        }
        qh4 qh4Var = (qh4) view;
        final vh7 vh7Var2 = (vh7) obj;
        ArrayList arrayList = (ArrayList) lceVar.I;
        v08 v08Var = (v08) y08Var.Z.get(I1(i, vh7Var2));
        if (v08Var == null) {
            v08Var = y08Var.Y;
        }
        if (!v08Var.b() && y08Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(vh7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            byte b3 = 22;
            if (y08Var.e1(i, vh7Var2)) {
                final y66 K = y66.K(y08Var, qh4Var);
                if (z) {
                    final byte b4 = 0;
                    Runnable runnable = new Runnable(y08Var) { // from class: d08
                        public final /* synthetic */ y08 b;

                        {
                            this.b = y08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            vh7 vh7Var3 = vh7Var2;
                            int i4 = i;
                            y66 y66Var2 = K;
                            y08 y08Var2 = this.b;
                            y08Var2.getClass();
                            switch (b5) {
                                case 0:
                                    y66Var2.v();
                                    y08Var2.V1(i4, vh7Var3, true);
                                    break;
                                default:
                                    y66Var2.B = true;
                                    y66Var2.v();
                                    y08Var2.V1(i4, vh7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b5 = 1;
                    y08Var = this;
                    Runnable runnable2 = new Runnable(y08Var) { // from class: d08
                        public final /* synthetic */ y08 b;

                        {
                            this.b = y08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            vh7 vh7Var3 = vh7Var2;
                            int i4 = i;
                            y66 y66Var2 = K;
                            y08 y08Var2 = this.b;
                            y08Var2.getClass();
                            switch (b52) {
                                case 0:
                                    y66Var2.v();
                                    y08Var2.V1(i4, vh7Var3, true);
                                    break;
                                default:
                                    y66Var2.B = true;
                                    y66Var2.v();
                                    y08Var2.V1(i4, vh7Var3, false);
                                    break;
                            }
                        }
                    };
                    y66Var = K;
                    i2 = i;
                    vh7Var = vh7Var2;
                    y66Var.q(y08Var.N0(22, runnable, runnable2));
                    y66Var.k();
                } else {
                    vh7Var = vh7Var2;
                    y66Var = K;
                    i2 = i;
                }
                final String L0 = y08Var.L0(i2, vh7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    y66Var.b(R.drawable.msg_block2, qo6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, a8e.G0(L0, zArr, null)), new Runnable(y08Var) { // from class: e08
                        public final /* synthetic */ y08 b;

                        {
                            this.b = y08Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b6 = b2;
                            String str2 = L0;
                            y08 y08Var2 = this.b;
                            switch (b6) {
                                case 0:
                                    y08Var2.K0(str2);
                                    break;
                                default:
                                    y08Var2.K0(str2);
                                    break;
                            }
                        }
                    }, false);
                    y66Var.H();
                }
                final byte b6 = 0;
                y66Var.b(R.drawable.msg_share, qo6.M0(2131745015, null), new Runnable(y08Var) { // from class: f08
                    public final /* synthetic */ y08 b;

                    {
                        this.b = y08Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                this.b.Q0(i2, vh7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, vh7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                y08Var.fragmentView.getLocationInWindow(iArr);
                int R0 = y08Var.R0() + iArr[1];
                int M = an.M(72.0f) + ((y08Var.fragmentView.getRootView().getHeight() - iArr[1]) - y08Var.fragmentView.getHeight()) + y08Var.K;
                float M2 = (r2 - an.M(16.0f)) / qh4Var.getWidth();
                float M3 = an.M(22.0f) / M2;
                y66Var.Z(new r08(M3, M2, y08Var.getThemedColor(ord.X5)));
                y66Var.C = an.M(22.0f);
                y66Var.y = true;
                y66Var.z = true;
                y66Var.D = 0.5f;
                y66Var.l = (int) M3;
                y66Var.k = 0;
                y66Var.u = true;
                y66Var.v = true;
                y66Var.S = true;
                y66Var.b0 = M2;
                y66Var.c0 = true;
                y66Var.a0 = true;
                y66Var.W = R0;
                y66Var.X = M;
                y66Var.o0 = true;
                y66Var.g0 = true;
                y66Var.c0();
            } else if (y08Var.getParentActivity() != null) {
                Point point = an.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -vh7.E0(vh7Var2.k));
                    bundle2.putInt("message_id", vh7Var2.i1());
                    if (y08Var.getMessagesController().C(bundle2, y08Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, y08Var.resourceProvider, y08Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(y08Var.N0(12, new Runnable(y08Var) { // from class: j08
                                public final /* synthetic */ y08 b;

                                {
                                    this.b = y08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b2;
                                    vh7 vh7Var3 = vh7Var2;
                                    int i4 = i;
                                    y08 y08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            y08Var2.finishPreviewFragment();
                                            y08Var2.V1(i4, vh7Var3, true);
                                            break;
                                        default:
                                            y08Var2.finishPreviewFragment();
                                            y08Var2.V1(i4, vh7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(y08Var) { // from class: j08
                                public final /* synthetic */ y08 b;

                                {
                                    this.b = y08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    vh7 vh7Var3 = vh7Var2;
                                    int i4 = i;
                                    y08 y08Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            y08Var2.finishPreviewFragment();
                                            y08Var2.V1(i4, vh7Var3, true);
                                            break;
                                        default:
                                            y08Var2.finishPreviewFragment();
                                            y08Var2.V1(i4, vh7Var3, false);
                                            break;
                                    }
                                }
                            }), tzg.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(y08Var.getParentActivity(), y08Var.resourceProvider), tzg.o(-1, 8));
                        }
                        final String L02 = y08Var.L0(i, vh7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = qo6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, a8e.G0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(y08Var) { // from class: e08
                                public final /* synthetic */ y08 b;

                                {
                                    this.b = y08Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b;
                                    String str2 = L02;
                                    y08 y08Var2 = this.b;
                                    switch (b62) {
                                        case 0:
                                            y08Var2.K0(str2);
                                            break;
                                        default:
                                            y08Var2.K0(str2);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131745015;
                            bundle = bundle2;
                            str = null;
                            c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            str = null;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131745015;
                        }
                        final byte b7 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, qo6.M0(i3, str), new Runnable(this) { // from class: f08
                            public final /* synthetic */ y08 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b7) {
                                    case 0:
                                        this.b.Q0(i, vh7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, vh7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.I0 == null) {
                                wb wbVar = new wb(b3, getParentActivity(), this);
                                this.I0 = wbVar;
                                wbVar.setForeground(new ColorDrawable(gr2.p(getThemedColor(ord.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new wz7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, tzg.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(ord.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / e38.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        B0(i, vh7Var2);
                        rx1 rx1Var = new rx1(bundle);
                        if (presentFragmentAsPreviewWithMenu(rx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            rx1Var.sa = true;
                        } else {
                            a1();
                        }
                    }
                }
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        if (i != 0 && i != 1) {
            return;
        }
        u08[] u08VarArr = this.b;
        u08 u08Var = u08VarArr[i];
        if (u08Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = u08Var.H;
            if (i == 0) {
                if (z3) {
                    str = qo6.M0(2131747865, null);
                }
            } else if (z3) {
                str = qo6.M0(2131747865, null);
            } else if (u08Var.h != null) {
                u08 u08Var2 = u08VarArr[1];
                t08 t08Var = u08Var2.h;
                int i2 = -1;
                if (t08Var != null && t08Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < u08Var2.h.getChildCount(); i3++) {
                        View childAt = u08Var2.h.getChildAt(i3);
                        u08Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > an.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        lce G = u08Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof vh7) {
                                TLRPC.Message message = ((vh7) obj).k;
                                if (u08Var.J != null) {
                                    h3c h3cVar = new h3c();
                                    h3cVar.date = message.date;
                                    h3cVar.id = message.id;
                                    if (!d1(h3cVar, u08Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!u08Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = qo6.a0(null, null, 2131747864, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = u08Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    u08Var.o.setText(str);
                    w08 w08Var = u08Var.l;
                    if (w08Var.isInLayout()) {
                        w08Var.post(new c57(w08Var, (byte) 21));
                    }
                }
                u08Var.l.setContentDescription(str);
            }
            bool = u08Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            u08Var.p = Boolean.valueOf(z2);
            u08Var.l.animate().cancel();
            w08 w08Var2 = u08Var.l;
            if (z) {
                w08Var2.setAlpha(z2 ? 1.0f : 0.0f);
                u08Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                u08Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                u08Var.l.setTranslationY(z2 ? 0.0f : -an.M(10.0f));
                u08Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                w08Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-an.M(10.0f)).setDuration(320L).setInterpolator(d93.h).withEndAction(new c57(u08Var, (byte) 23)).start();
                return;
            }
            if (w08Var2.getVisibility() != 0) {
                u08Var.l.setAlpha(0.0f);
                u08Var.l.setScaleX(0.7f);
                u08Var.l.setScaleY(0.7f);
                u08Var.l.setTranslationY(-an.M(10.0f));
            }
            u08Var.l.setVisibility(0);
            u08Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(d93.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = u08Var.p;
        if (bool == null) {
        }
        u08Var.p = Boolean.valueOf(z2);
        u08Var.l.animate().cancel();
        w08 w08Var22 = u08Var.l;
        if (z) {
        }
    }

    @Override // kw6
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        byte b = 1;
        if (P0 != 2) {
            if (P0 == 3) {
                t0(true);
                return;
            }
            if (this.f) {
                return;
            }
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return;
            }
            this.f = true;
            h2(true);
            j2d j2dVar = new j2d();
            j2dVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(j2dVar, new pk7(this, j2dVar, (byte) 4)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = p18.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((qp7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            p18.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            p18.l(this.currentAccount, new zz7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - an.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, u08 u08Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        t08 t08Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof tjc) {
            p18.a(this.currentAccount, p18.p((tjc) tLObject));
        }
        u08Var.F = false;
        ArrayList arrayList2 = u08Var.a;
        if (u08Var.t && u08Var.y) {
            return;
        }
        boolean X0 = X0(u08Var);
        if (X0 && (t08Var = u08Var.h) != null) {
            if (t08Var.getChildCount() > 0) {
                i = u08Var.h.i3.K0();
                View m = i >= 0 ? u08Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - u08Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof ujc) {
                return;
            }
            ujc ujcVar = (ujc) tLObject;
            y0(ujcVar.users, ujcVar.chats);
            h3c h3cVar = ujcVar.read_max_position;
            if (h3cVar != null && d1(h3cVar, u08Var.J)) {
                u08Var.J = ujcVar.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = ujcVar.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList = arrayList2;
                    z = false;
                    break;
                }
                TLRPC.Message message = arrayList3.get(i3);
                i3++;
                TLRPC.Message message2 = message;
                if (message2 == null || message2.peer_id == null) {
                    arrayList = arrayList2;
                } else {
                    HashSet hashSet = u08Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(vh7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && ujcVar.messages.size() >= 30) {
                u08Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = ujcVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (q0(u08Var, message4, i4)) {
                    if (arrayList.size() > size3) {
                        i4++;
                    }
                    arrayList4.add(M1(message4));
                }
            }
            if (i4 <= 0) {
                j2(1, true);
                return;
            }
            if (X0 && u08Var.J == null) {
                u08Var.f.addAll(arrayList4);
            }
            f2(u08Var);
            Q1(1);
            t08 t08Var2 = u08Var.h;
            if (t08Var2 != null) {
                t08Var2.j3.O(false);
                if (X0 && i >= 0) {
                    u08Var.h.i3.g1(i + i4, i2);
                }
                u08Var.h.post(new yz7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof ujc) {
        }
    }

    public final void l2(int i) {
        u08 u08Var;
        String str;
        u08 u08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        t08 t08Var = u08Var2.h;
        int i2 = 0;
        while (t08Var != null && i2 < t08Var.getChildCount()) {
            View childAt = t08Var.getChildAt(i2);
            if (childAt instanceof qh4) {
                qh4 qh4Var = (qh4) childAt;
                if (qh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    vh7 message = qh4Var.getMessage();
                    float y = childAt.getY() + t08Var.getTranslationY();
                    oi4 oi4Var = (oi4) u08Var2.d.get(M1(message.k));
                    long E0 = vh7.E0(message.k);
                    Integer num = (Integer) u08Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.i1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = t08Var.getPaddingTop();
                    u08Var = u08Var2;
                    float height2 = t08Var.getHeight() - Math.max(t08Var.getPaddingBottom(), this.S);
                    if (oi4Var == null) {
                        oi4Var = K0;
                    }
                    vh7 message2 = qh4Var.getMessage();
                    if (e1(i, message2)) {
                        v08 v08Var = (v08) this.a0.get(I1(i, message2));
                        str = (!qh4Var.b0 || qh4Var.G0 <= qh4Var.H0 || (v08Var != null && v08Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    pi4 a = wtg.a(E0, intValue, j, y, height, paddingTop, height2, new oi4(oi4Var.a, oi4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    u08Var2 = u08Var;
                }
            }
            u08Var = u08Var2;
            i2++;
            u08Var2 = u08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        u08[] u08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(u08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        p18 e = p18.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        h2(false);
        g2(u08VarArr[0]);
    }

    public final void m2() {
        zt1 zt1Var;
        if (this.H == null || (zt1Var = this.x) == null) {
            return;
        }
        int currentPosition = zt1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = an.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = an.M(48.0f);
        float R0 = (R0() - an.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(an.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = an.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? an.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        m08 m08Var = this.y;
        if (m08Var != null) {
            m08Var.setAlpha(f2);
        }
        t4b t4bVar = this.W;
        if (t4bVar != null) {
            t4bVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar != null) {
                n4bVar.setMenuPillAlpha(f2);
            }
        }
        View backButton = this.simpleActionBar.getBackButton();
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        k2(0);
        k2(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLObject tLObject, u08 u08Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        t08 t08Var;
        n08 n08Var;
        t08 t08Var2;
        t08 t08Var3;
        ArrayList<d3c> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof tjc) {
            p18.a(this.currentAccount, p18.p((tjc) tLObject));
        }
        boolean z5 = false;
        u08Var.t = false;
        if (u08Var.x) {
            u08Var.x = false;
            y1(i, true);
            return;
        }
        if (u08Var.B) {
            u08Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(u08Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !u08Var.u;
        u08Var.u = true;
        u08Var.y = false;
        if (z2 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof ujc))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            y0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<d3c> arrayList2 = forYouFeed.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                d3c d3cVar = arrayList2.get(i8);
                i8++;
                d3c d3cVar2 = d3cVar;
                if (d3cVar2 instanceof f3c) {
                    f3c f3cVar = (f3c) d3cVar2;
                    i7++;
                    w0(u08Var, Collections.singletonList(f3cVar.message), new oi4(valueOf, i7, "preview"));
                    if (q0(u08Var, f3cVar.message, i6)) {
                        i3++;
                    }
                } else if (d3cVar2 instanceof g3c) {
                    ArrayList<TLRPC.Message> arrayList3 = ((g3c) d3cVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(u08Var, arrayList3, new oi4(valueOf, i7, "preview"));
                    }
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        i5 = -1;
                        message = null;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                message = arrayList3.get(0);
                                break;
                            }
                            TLRPC.Message message2 = arrayList3.get(i9);
                            i9++;
                            message = message2;
                            if (message != null && !TextUtils.isEmpty(message.message)) {
                                break;
                            }
                        }
                        i5 = -1;
                    }
                    if (q0(u08Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<d3c> arrayList4 = arrayList2;
                            if (message4 != message) {
                                q0(u08Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((d3cVar2 instanceof e3c) && i == 0 && !this.s && !W0(u08Var)) {
                        u08Var.a.add(d3cVar2);
                    }
                    arrayList2 = arrayList;
                    z5 = false;
                    i6 = -1;
                }
                arrayList = arrayList2;
                arrayList2 = arrayList;
                z5 = false;
                i6 = -1;
            }
            z3 = z5;
        } else if (tLObject instanceof ujc) {
            ujc ujcVar = (ujc) tLObject;
            y0(ujcVar.users, ujcVar.chats);
            h3c h3cVar = ujcVar.read_max_position;
            if (h3cVar != null && d1(h3cVar, u08Var.J)) {
                u08Var.J = ujcVar.read_max_position;
            }
            i2 = ujcVar.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = ujcVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (q0(u08Var, message5, -1)) {
                    i3++;
                }
            }
            h3c h3cVar2 = ujcVar.min_position;
            if (h3cVar2 != null) {
                u08Var.I = h3cVar2;
            } else if (!ujcVar.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) w50.g(1, ujcVar.messages);
                h3c h3cVar3 = new h3c();
                u08Var.I = h3cVar3;
                h3cVar3.date = message6.date;
                h3cVar3.peer = message6.peer_id;
                h3cVar3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof vjc)) {
                u08Var.w = true;
                u08Var.A = z;
                if (u08Var.C) {
                    u08Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        u08Var.C = z3;
        if (!u08Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                u08Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            u08Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((u08Var.w || u08Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            u08Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(u08Var);
        }
        if (z2 && !u08Var.w && (t08Var3 = u08Var.h) != null) {
            t08Var3.B0(i4);
        }
        if (i == 0 && !u08Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            kq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (t08Var2 = u08Var.h) != null) {
            t08Var2.getViewTreeObserver().addOnPreDrawListener(new jb(t08Var2, (byte) 6));
            t08Var2.invalidate();
        }
        if (!z2 || (n08Var = u08Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            n08Var.setRefreshing(false);
        }
        if (i == 1 && (t08Var = u08Var.h) != null) {
            t08Var.post(new i08(this, u08Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(u08Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z4 = true;
            h2(true);
        } else {
            z4 = true;
        }
        if (i == 0 || i == z4) {
            j2(i, z4);
        }
        if (z2) {
            z0(i);
        }
        t08 t08Var4 = u08Var.h;
        if (t08Var4 != null) {
            t08Var4.post(new xz7(this, i, (byte) 3));
        }
    }

    public final a18 o0(int i) {
        if (i < 0) {
            return null;
        }
        a18[] a18VarArr = this.y0;
        if (i >= a18VarArr.length) {
            return null;
        }
        if (a18VarArr[i] == null) {
            a18VarArr[i] = new a18(this.currentAccount, i == 0);
        }
        return a18VarArr[i];
    }

    public final void o1(u08 u08Var, int i, vs7 vs7Var) {
        if (this.h) {
            return;
        }
        u08Var.D = false;
        u08Var.E = true;
        if (vs7Var != null) {
            ArrayList arrayList = vs7Var.c;
            ArrayList arrayList2 = vs7Var.b;
            ArrayList arrayList3 = vs7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().q4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().j4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = vs7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !u08Var.u) {
                u08Var.A = true;
            }
            if (u08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    q0(u08Var, (TLRPC.Message) obj, -1);
                }
                u08Var.I = vs7Var.d;
                u08Var.J = vs7Var.e;
                u08Var.u = true;
                t08 t08Var = u08Var.h;
                if (t08Var != null) {
                    t08Var.j3.O(false);
                    if (i == 0) {
                        t08 t08Var2 = this.b[0].h;
                        String string = kq7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (t08Var2 != null) {
                            wde wdeVar = t08Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= wdeVar.H.size()) {
                                        break;
                                    }
                                    lce G = wdeVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof vh7) && string.equals(M1(((vh7) obj2).k))) {
                                            t08Var2.i3.g1(i3, kq7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    u08Var.h.post(new xz7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!u08Var.u) {
            y1(i, false);
        } else if (u08Var.G) {
            A1(i);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        E0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null || !((ActionBarLayout) yw5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, e38.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, e38.R);
        getNotificationCenter().b(this, e38.S);
        getNotificationCenter().b(this, e38.W3);
        this.t0 = getMessagesController().L3();
        getNotificationCenter().b(this, e38.r);
        w1();
        this.k0 = p18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new asc((byte) 16), new vy0(i2, (byte) 3));
        this.i0 = kq7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            mi4[] mi4VarArr = this.c0;
            if (i >= mi4VarArr.length) {
                break;
            }
            mi4VarArr[i] = new mi4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        an.i3(this.d0, 100L);
        String i3 = ni4.i(this.currentAccount);
        if (i3 != null) {
            ni4.e.postRunnable(new hz2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((x08) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        an.r(this.d0);
        xi4 xi4Var = this.e0;
        xi4Var.e &= xi4Var.d;
        xi4Var.b();
        for (mi4 mi4Var : this.c0) {
            mi4Var.a.b(false);
            mi4Var.a();
        }
        z8b z8bVar = this.Y.c;
        if (z8bVar != null) {
            z8bVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            z8b z8bVar2 = ((v08) it2.next()).c;
            if (z8bVar2 != null) {
                z8bVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            z8b z8bVar3 = ((v08) it3.next()).c;
            if (z8bVar3 != null) {
                z8bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        yz7 yz7Var = this.V;
        if (yz7Var != null) {
            an.r(yz7Var);
        }
        getNotificationCenter().n(this, e38.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, e38.R);
        getNotificationCenter().n(this, e38.S);
        getNotificationCenter().n(this, e38.W3);
        getNotificationCenter().n(this, e38.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (u08 u08Var : this.b) {
            i08 i08Var = u08Var.K;
            if (i08Var != null) {
                an.r(i08Var);
                u08Var.K.run();
            }
            u08Var.h = null;
            u08Var.i = null;
            u08Var.j = null;
            u08Var.k = null;
            u08Var.l = null;
            u08Var.m = null;
            u08Var.n = null;
            u08Var.o = null;
            u08Var.p = null;
            u08Var.q = null;
            u08Var.r = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        zt1 zt1Var;
        super.onResume();
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null || !((ActionBarLayout) yw5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (zt1Var = this.x) == null) {
            return;
        }
        A1(zt1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            bb5 bb5Var = this.a;
            if (bb5Var != null) {
                bb5Var.a(getThemedColor(ord.X5));
            }
            mp3 mp3Var = this.H;
            if (mp3Var != null) {
                mp3Var.updateColors();
            }
            getThemedColor(ord.h6);
            for (int i = 0; i < 2; i++) {
                u08 u08Var = this.b[i];
                int i2 = ord.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = u08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = u08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = u08Var.m;
                if (linearLayout != null) {
                    int M = an.M(19.0f);
                    int themedColor2 = getThemedColor(ord.xi);
                    int q1 = ord.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(ord.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.I0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.I0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    public final /* synthetic */ rh4 p1(Context context, boolean z) {
        return new rh4(this.resourceProvider, context, !z);
    }

    @Override // t8f
    public final void q(w9f w9fVar) {
        int i = w9fVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final boolean q0(u08 u08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = vh7.E0(message) + ":" + message.id;
            HashSet hashSet = u08Var.b;
            ArrayList arrayList = u08Var.a;
            if (hashSet.add(str)) {
                vh7 vh7Var = new vh7(this.currentAccount, message, false, false);
                byte b = 1;
                if (u08Var == this.b[2]) {
                    vh7Var.Y5(this.U, true);
                }
                HashMap hashMap = u08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = vh7.E0(vh7Var.k);
                    long j = vh7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = u08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof vh7) {
                            vh7 vh7Var2 = (vh7) obj;
                            TLRPC.Message message2 = vh7Var2.k;
                            if (message2.grouped_id == j && vh7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(vh7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = qz6.s(vh7Var2);
                                }
                                arrayList2.add(vh7Var);
                                Collections.sort(arrayList2, new sv7(b));
                                if (!TextUtils.isEmpty(vh7Var2.k.message) || TextUtils.isEmpty(vh7Var.k.message)) {
                                    vh7Var = vh7Var2;
                                } else {
                                    identityHashMap.remove(vh7Var2);
                                    arrayList.set(i2, vh7Var);
                                }
                                identityHashMap.put(vh7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(vh7Var);
                    return true;
                }
                arrayList.add(i, vh7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, j2d j2dVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(j2dVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = j2dVar.category_ids;
            TL_feed.TL_interestCategories f = p18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                p18.e(i).r(i);
            }
            this.s = true;
            u08[] u08VarArr = this.b;
            for (int size = u08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (u08VarArr[0].a.get(size) instanceof e3c) {
                    u08VarArr[0].a.remove(size);
                }
            }
            g2(u08VarArr[0]);
            q51 Q = x51.b0(this).Q(R.raw.contact_check, 36, qo6.M0(2131747866, null));
            u41 u41Var = Q.e;
            Q.l = true;
            u41Var.pillStyle = true;
            u41Var.f();
            if (u41Var instanceof x41) {
                int themedColor = getThemedColor(ord.qj);
                ((x41) u41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            ayb.v(null, 2131747867, x51.b0(this), null);
        }
        h2(true);
    }

    public final void r1() {
        zp5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!kq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            kq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        p18 e = p18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        p18.l(this.currentAccount, new zz7(this, b));
    }

    public final void s1(y66 y66Var, z08 z08Var) {
        y66Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = z08Var.b;
            x51 b0 = x51.b0(this);
            krd krdVar = this.resourceProvider;
            yz7 yz7Var = new yz7(this, (byte) 6);
            h08 h08Var = new h08(this, z08Var, (byte) 3);
            int i2 = zs9.u1;
            if (parentActivity == null) {
                return;
            }
            dad dadVar = new dad();
            byte[] bArr = tL_sponsoredMessage.random_id;
            dadVar.random_id = bArr;
            dadVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(dadVar, new gd5(parentActivity, krdVar, 0L, bArr, h08Var, b0, yz7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            p18.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!kq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            kq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        p18 e = p18.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            p18.k(this.currentAccount, new zz7(this, b));
        } else {
            an.i3(new yz7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final /* synthetic */ void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = p18.g(this.currentAccount);
        if (g == null) {
            g = p18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(e28.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        q08 q08Var = this.b0[i];
        t08 t08Var = this.b[i].h;
        if (q08Var == null || t08Var == null || (m = t08Var.i3.m(q08Var.e)) == null) {
            return;
        }
        boolean z = q08Var.h;
        v08 v08Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = q08Var.i - (q08Var.j * Z02);
            float f2 = q08Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (v08Var.a - f2) / (1.0f - f2)));
            float f3 = q08Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - q08Var.l) * f4);
            float f5 = q08Var.o;
            float max2 = (Math.max(0.0f, q08Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!q08Var.d) {
                q08Var.b = Math.round(r2) - ((q08Var.f + q08Var.g) - (Z0(m, v08Var.b) / 2.0f));
                q08Var.d = true;
            }
            Z0 = ((q08Var.f + q08Var.g) - (Z0(m, -1.0f) / 2.0f)) + q08Var.b;
        }
        q08Var.a = Z0;
        q08Var.c = true;
        t08Var.i3.g1(q08Var.e, Math.round(Z0) - t08Var.getPaddingTop());
    }

    public final void u1(String str) {
        if (str.equals(e28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            l2h.b(this, fi4.S, e28.l(this.currentAccount), new HashSet(hashSet), null, new zz7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        for (u08 u08Var : this.b) {
            if (u08Var.h != null) {
                for (int i = 0; i < u08Var.h.getChildCount(); i++) {
                    View childAt = u08Var.h.getChildAt(i);
                    if (childAt instanceof qh4) {
                        ((qh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final /* synthetic */ void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (this.h || kq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        kq7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.Y0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.i3(1, -1, 100, z2, null);
    }

    @Override // kw6
    public final void x() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            zt1 zt1Var = this.x;
            currentPosition = zt1Var != null ? zt1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            u08[] u08VarArr = this.b;
            if (u08VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && u08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void x0(qi4 qi4Var, boolean z, String str) {
        this.e0.a(qi4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        ni4.c(this.currentAccount, qi4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new d2d(), new c08(this, (byte) 0)), this.classGuid);
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().q4(arrayList, false);
        getMessagesController().j4(arrayList2, false);
        getMessagesStorage().r1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        b2d b2dVar;
        n08 n08Var;
        u08 u08Var = this.b[i];
        if (this.h) {
            return;
        }
        if (u08Var.t) {
            u08Var.x |= z;
            return;
        }
        if (z || !u08Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !u08Var.u)) {
                    return;
                }
            }
            String str = this.U;
            u08Var.y = z;
            u08Var.z = z;
            if (z) {
                u08Var.f.clear();
                u08Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (n08Var = u08Var.j) != null) {
                n08Var.setRefreshing(true);
            }
            u08Var.t = true;
            u08Var.B = false;
            u08Var.w = false;
            g2(u08Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && u08Var.A;
            if (i == 0 || i == 2) {
                b2d b2dVar2 = new b2d();
                b2dVar2.limit = 30;
                if (i == 2) {
                    b2dVar2.query = str;
                }
                b2dVar2.refresh = z2;
                u08Var.A = false;
                b2dVar = b2dVar2;
            } else {
                a2d a2dVar = new a2d();
                a2dVar.limit = 30;
                a2dVar.offset_position = z ? null : u08Var.I;
                b2dVar = a2dVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(b2dVar, new kh1(this, u08Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        u08 u08Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            x08 x08Var = (x08) ((Map.Entry) it.next()).getValue();
            if (x08Var.c == i) {
                ArrayList arrayList = u08Var.a;
                vh7 vh7Var = x08Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == vh7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(x08Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(u08 u08Var) {
        t08 t08Var;
        int i;
        int i2;
        if (this.h || (t08Var = u08Var.h) == null) {
            return;
        }
        int K02 = t08Var.i3.K0();
        int M0 = u08Var.h.i3.M0();
        if (K02 >= 0) {
            TLRPC.Message message = null;
            while (K02 <= M0) {
                lce G = u08Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof vh7) {
                        TLRPC.Message message2 = ((vh7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K02++;
            }
            if (message != null) {
                h3c h3cVar = new h3c();
                h3cVar.date = message.date;
                h3cVar.peer = message.peer_id;
                h3cVar.id = message.id;
                if (d1(h3cVar, u08Var.J)) {
                    u08Var.J = h3cVar;
                    at7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new rn7(messagesStorage, u08Var.I, u08Var.J, (byte) 9));
                    byte b = 1;
                    j2(1, true);
                    i08 i08Var = u08Var.K;
                    if (i08Var != null) {
                        an.r(i08Var);
                    }
                    i08 i08Var2 = new i08(this, u08Var, b);
                    u08Var.K = i08Var2;
                    an.i3(i08Var2, 500L);
                }
            }
        }
    }

    @Override // t8f
    public final void y() {
    }
}
