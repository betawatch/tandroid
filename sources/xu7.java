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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xu7 extends e implements xq6, ax7, x2g {
    public static final we4 K0 = new we4(null, 0, null);
    public ic9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public an5 F0;
    public final HashMap G0;
    public nm3 H;
    public final int[] H0;
    public float I;
    public ub I0;
    public ValueAnimator J;
    public kn0 J0;
    public int K;
    public sn8 L;
    public w61 M;
    public Boolean N;
    public nu7 O;
    public nva P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public xt7 V;
    public mva W;
    public boolean X;
    public final uu7 Y;
    public final HashMap Z;
    public a75 a;
    public final HashMap a0;
    public final tu7[] b;
    public final pu7[] b0;
    public final ArrayList c;
    public final ue4[] c0;
    public final HashSet d;
    public final xt7 d0;
    public final HashSet e;
    public final ff4 e0;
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
    public final fw7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public os1 x;
    public final HashSet x0;
    public lu7 y;
    public final zu7[] y0;
    public ic9 z0;

    public xu7() {
        super(null);
        byte b = 1;
        this.b = new tu7[]{new tu7(), new tu7(), new tu7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = apa.S0;
        this.U = "";
        boolean z = mk7.g1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new uu7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new pu7[3];
        this.c0 = new ue4[3];
        this.d0 = new xt7(this, (byte) 12);
        this.e0 = new ff4(new bs3((byte) 27), new ld3(ve4.i(this.currentAccount), b));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new fw7(this.currentAccount, new yt7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new zu7[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, dc7 dc7Var) {
        return i + "_" + dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(dc7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(tu7 tu7Var, int i) {
        ArrayList arrayList = tu7Var.a;
        HashSet hashSet = tu7Var.b;
        dc7 dc7Var = (dc7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) tu7Var.c.remove(dc7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                dc7 dc7Var2 = (dc7) obj;
                if (dc7Var2 != null && dc7Var2.k != null) {
                    hashSet.remove(dc7.E0(dc7Var2.k) + ":" + dc7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(dc7.E0(dc7Var.k) + ":" + dc7Var.k.id);
        }
        String M1 = M1(dc7Var.k);
        tu7Var.d.remove(M1);
        tu7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof z2c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof dc7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof yd4) {
            yd4 yd4Var = (yd4) view;
            if (f < 0.0f) {
                f = yd4Var.getProgress();
            }
            height = nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), yd4Var.k0, yd4Var.l0);
        } else {
            if (view instanceof hd4) {
                hd4 hd4Var = (hd4) view;
                if (f < 0.0f) {
                    f = hd4Var.getProgress();
                }
                return (1.0f - hd4Var.j0) * nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), hd4Var.V.p, hd4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(c3c c3cVar, c3c c3cVar2) {
        int i;
        int i2;
        if (c3cVar2 == null || (i = c3cVar.date) > (i2 = c3cVar2.date)) {
            return true;
        }
        return i == i2 && c3cVar.id > c3cVar2.id;
    }

    public static void f2(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof dc7) && (i2 = i2 + 1) > 300) {
                N1(tu7Var, i);
                i--;
            }
            i++;
        }
    }

    public static void p0(le4 le4Var, int i, HashSet hashSet) {
        ArrayList arrayList = le4Var.i;
        String l = fw7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = fw7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList q = x3f.q(l2);
        int size = q.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = q.get(i3);
            i3++;
            String i4 = fw7.i(((p3f) obj).a);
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
            String I0 = h2f.I0(str3);
            if (I0 == null) {
                I0 = str3;
            }
            arrayList.add(new je4(I0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                le4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747797, null).concat(" ￼"));
        to2 to2Var = new to2(R.drawable.news_chevron_down, 2);
        to2Var.c(nm.M(12.0f));
        spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new je4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i63.h).withEndAction(z ? null : new yv6(viewGroup, (byte) 26)).start();
    }

    public static void w0(tu7 tu7Var, List list, we4 we4Var) {
        HashMap hashMap = tu7Var.d;
        if (we4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), we4Var);
                }
            }
        }
    }

    public final pu7 A0(int i) {
        int U;
        su7 su7Var = this.b[i].h;
        if (su7Var == null || su7Var.getChildCount() == 0 || !su7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (su7Var.getHeight() - su7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < su7Var.getChildCount(); i2++) {
            View childAt = su7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                pu7 pu7Var = new pu7();
                pu7Var.e = U;
                pu7Var.f = height;
                pu7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return pu7Var;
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
            tu7[] tu7VarArr = this.b;
            tu7 tu7Var = tu7VarArr[1];
            if (!tu7Var.E) {
                tu7Var.G = true;
                return;
            }
            tu7Var.G = false;
            if (!X0(tu7Var) || tu7Var.t || tu7Var.F) {
                return;
            }
            tu7 tu7Var2 = tu7VarArr[1];
            tu7Var2.F = true;
            ywd ywdVar = new ywd();
            ywdVar.limit = 30;
            ywdVar.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(ywdVar, new se7(this, tu7Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void B0(int i, dc7 dc7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fw7 fw7Var = this.u0;
        if (i != 0 || dc7Var == null || fw7Var.k(dc7Var.k) != 2 || (j = fw7Var.j(dc7Var.k)) == null || "?".equals(j)) {
            return;
        }
        x3f x3fVar = getMessagesController().o4;
        String l = fw7.l(this.currentAccount);
        x3fVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (dc7Var == null) {
            str = null;
        } else {
            str = dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
        }
        zt6.x(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((dc7Var == null || dc7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(dc7Var != null ? dc7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(dc7Var == null ? 0 : dc7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (dc7Var == null || dc7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = dc7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        q3f q3fVar = new q3f();
        q3fVar.a = message.edit_date;
        q3fVar.b = j;
        q3fVar.c = l;
        q3fVar.d = message.translatedText;
        synchronized (x3fVar.w) {
            x3fVar.w.put(E0 + "_" + message.id, q3fVar);
        }
        Log.d("NEWSTR", "premium=" + x3fVar.getUserConfig().p() + " chatTr=" + x3fVar.v() + " avail=" + x3fVar.z(E0) + " hasSetting=" + x3fVar.a.indexOfKey(E0) + " hidden=" + x3fVar.D(E0) + " restricted=" + x3fVar.A(j) + " chatTo=" + x3fVar.o(E0));
        mk7 messagesController = x3fVar.getMessagesController();
        if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && x3fVar.v() && !x3fVar.D(E0) && !x3fVar.A(j)) {
            boolean F = x3fVar.F(E0);
            x3fVar.x.add(Long.valueOf(E0));
            if (x3fVar.a.indexOfKey(E0) >= 0) {
                if (F || !x3fVar.F(E0)) {
                    return;
                }
                ex7.f(x3fVar.currentAccount).k(ex7.R1, Long.valueOf(E0), Boolean.TRUE);
                return;
            }
            synchronized (x3fVar) {
                x3fVar.b.add(Long.valueOf(E0));
                x3fVar.e.put(Long.valueOf(E0), j);
                if (!l.equals(x3fVar.o(E0))) {
                    x3fVar.d.put(Long.valueOf(E0), l);
                }
                x3fVar.a.put(E0, Boolean.TRUE);
            }
            x3fVar.P();
            ArrayList arrayList = (ArrayList) x3fVar.n.X.f(E0);
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dc7 dc7Var2 = (dc7) obj;
                    if (dc7Var2 != null && x3fVar.b(dc7Var2.k) && dc7Var2.w6(false)) {
                        ex7.f(x3fVar.currentAccount).k(2, 0);
                    }
                }
            }
            ex7.f(x3fVar.currentAccount).k(ex7.R1, Long.valueOf(E0), Boolean.TRUE);
        }
    }

    public final void B1() {
        int i = 0;
        tu7 tu7Var = this.b[0];
        while (true) {
            su7 su7Var = tu7Var.h;
            if (su7Var == null || i >= su7Var.getChildCount()) {
                return;
            }
            View childAt = tu7Var.h.getChildAt(i);
            if (childAt instanceof yd4) {
                yd4 yd4Var = (yd4) childAt;
                if (yd4Var.getMessage() != null) {
                    tu7Var.g.add(M1(yd4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    public final void C0() {
        int i = this.w;
        int i2 = apa.S0;
        if (i != i2) {
            this.w = i2;
            for (tu7 tu7Var : this.b) {
                su7 su7Var = tu7Var.h;
                if (su7Var != null) {
                    su7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < tu7Var.h.getChildCount(); i3++) {
                        View childAt = tu7Var.h.getChildAt(i3);
                        if (childAt instanceof yd4) {
                            yd4 yd4Var = (yd4) childAt;
                            if (yd4Var.J0 != apa.S0) {
                                dc7 dc7Var = yd4Var.U;
                                if (dc7Var != null) {
                                    yd4Var.x(dc7Var, yd4Var.V);
                                } else {
                                    yd4Var.a();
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
        uu7 uu7Var = this.Y;
        if (uu7Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            uu7 uu7Var2 = (uu7) it.next();
            if (uu7Var2.b()) {
                z = true;
            } else if (uu7Var2.b == uu7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((uu7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        tu7[] tu7VarArr = this.b;
        for (tu7 tu7Var : tu7VarArr) {
            su7 su7Var = tu7Var.h;
            if (nu8.B(su7Var)) {
                int i = su7.G3;
                su7Var.U1();
            }
        }
        for (int i2 = 0; i2 < tu7VarArr.length; i2++) {
            J1(i2);
            H1(i2);
        }
    }

    public final void D0(int i) {
        tu7 tu7Var = this.b[i];
        tu7Var.a.clear();
        tu7Var.b.clear();
        tu7Var.c.clear();
        tu7Var.d.clear();
        tu7Var.e.clear();
        tu7Var.g.clear();
        tu7Var.q = null;
        tu7Var.s = Utilities.b.nextInt(3);
        tu7Var.I = null;
        tu7Var.v = false;
        tu7Var.L.clear();
        zu7 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            tu7[] tu7VarArr = this.b;
            if (i >= tu7VarArr.length) {
                return;
            }
            su7 su7Var = tu7VarArr[i].h;
            if (su7Var != null) {
                for (int i2 = 0; i2 < su7Var.getChildCount(); i2++) {
                    View childAt = su7Var.getChildAt(i2);
                    if (childAt instanceof yd4) {
                        ((yd4) childAt).B();
                    } else if (childAt instanceof hd4) {
                        ((hd4) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    public final void E0() {
        nm3 nm3Var = this.H;
        if (nm3Var == null || !this.Q) {
            return;
        }
        nm3Var.post(new yv6(nm3Var, (byte) 28));
        this.H.r.getText().clear();
        nm.x1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void E1(int i) {
        if (i == 0 || i == 1) {
            tu7 tu7Var = this.b[i];
            if (!tu7Var.H) {
                tu7Var.f.clear();
                j2(i, true);
                S1(i);
            } else {
                tu7Var.A = i == 0;
                tu7Var.C = true;
                tu7Var.H = false;
                j2(i, true);
                y1(i, true);
            }
        }
    }

    @Override // xq6
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (nm.g(str)) {
            v41.b0(this).i(fj6.M0(2131743609, null)).j();
        }
    }

    public final void F1(yu7 yu7Var) {
        zu7 zu7Var;
        if (TextUtils.isEmpty(yu7Var.f) || getParentActivity() == null) {
            return;
        }
        zu7[] zu7VarArr = this.y0;
        int length = zu7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                zu7Var = null;
                break;
            }
            zu7Var = zu7VarArr[i];
            if (zu7Var != null && (zu7Var.d.contains(yu7Var) || zu7Var.c.contains(yu7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (zu7Var != null) {
            ryd rydVar = new ryd();
            rydVar.random_id = yu7Var.b.random_id;
            rydVar.media = false;
            ConnectionsManager.getInstance(zu7Var.a).sendRequest(rydVar, null);
        }
        f21.t(getParentActivity(), Uri.parse(yu7Var.f), true, false, false, null, null, false, getMessagesController().r4.S2.f, false, false);
    }

    public final FrameLayout G0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(nm.M(24.0f), nm.M(24.0f), nm.M(24.0f), nm.M(24.0f));
        frameLayout.addView(linearLayout, euh.e(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        linearLayout.addView(cg0Var, euh.r(ex7.N1, ex7.N1, 1));
        zz6.e0(this.currentAccount).g2(cg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(i == 1 ? 2131747845 : i == 2 ? 2131747846 : 2131747847, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = y69.l(linearLayout, textView, euh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        l.setText(fj6.M0(i == 1 ? 2131747848 : i == 2 ? 2131747849 : 2131747850, null));
        l.setTextSize(14.0f);
        ane.X(l, yle.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        tu7 tu7Var = this.b[0];
        if (tu7Var.E && !tu7Var.y && X0(tu7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    tu7Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                tu7Var.u = false;
                tu7Var.w = false;
                tu7Var.H = false;
                tu7Var.A = true;
                tu7Var.B = tu7Var.t;
                this.b0[0] = null;
                su7 su7Var = tu7Var.h;
                if (su7Var != null) {
                    su7Var.I0();
                    tu7Var.h.j3.O(false);
                    tu7Var.h.B0(0);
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

    public final ni2 H0(Context context) {
        lc9 lc9Var = new lc9(context);
        lc9Var.f(R.raw.utyan_empty, ex7.N1, ex7.N1, null);
        lc9Var.d();
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131745329, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fj6.M0(2131745336, null));
        textView2.setTextSize(14.0f);
        ane.X(textView2, yle.s6, getResourceProvider());
        textView2.setGravity(17);
        ni2 ni2Var = new ni2(context, textView, textView2, lc9Var);
        ni2Var.setOrientation(1);
        ni2Var.setGravity(17);
        ni2Var.setPadding(nm.M(24.0f), nm.M(12.0f), nm.M(24.0f), nm.M(12.0f));
        ni2Var.addView(lc9Var, euh.t(ex7.N1, ex7.N1, 1, 0, 0, 0, 16));
        ni2Var.addView(textView, euh.o(-1, -2));
        ni2Var.addView(textView2, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ni2Var;
    }

    public final void H1(int i) {
        su7 su7Var;
        int height;
        int i2;
        int i3;
        zu7 zu7Var;
        View view;
        Integer num;
        zu7 o0 = o0(i);
        tu7 tu7Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (this.h) {
                return;
            }
            su7 su7Var2 = tu7Var.h;
            HashMap hashMap = tu7Var.L;
            if (su7Var2 == null || !tu7Var.u) {
                return;
            }
            if ((tu7Var.t && tu7Var.y) || tu7Var.w || c1() || (height = (su7Var = tu7Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < su7Var.getChildCount(); i4++) {
                View childAt = su7Var.getChildAt(i4);
                if (childAt instanceof yd4) {
                    yd4 yd4Var = (yd4) childAt;
                    if (yd4Var.getMessage() != null) {
                        String M1 = M1(yd4Var.getMessage().k);
                        hashMap2.put(M1, childAt);
                        hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = tu7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof dc7) {
                    arrayList3.add(M1(((dc7) obj).k));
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
                yu7 yu7Var = arrayList.isEmpty() ? null : (yu7) h50.g(i6, arrayList);
                int indexOf = yu7Var == null ? -1 : arrayList3.indexOf(yu7Var.i);
                if (yu7Var == null) {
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
                int size4 = (yu7Var == null || !tu7Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    zu7Var = o0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && yu7Var != null) {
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
                    if (i10 >= i9 && (yu7Var == null || f2 >= (height << 1))) {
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
                    o0 = zu7Var;
                }
                i10 = -1;
                if (i10 < 0 && yu7Var == null && tu7Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                yu7 yu7Var2 = (yu7) arrayList2.remove(0);
                yu7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(yu7Var2);
                i6 = i2;
                i8 = i6;
                o0 = zu7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(tu7Var);
            }
            yu7 yu7Var3 = arrayList.isEmpty() ? null : (yu7) h50.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (yu7Var3 == null || (arrayList3.indexOf(yu7Var3.i) <= i7 && !tu7Var.v)) {
                    P1(i);
                }
            }
        }
    }

    public final su7 I0(Context context, int i) {
        tu7 tu7Var = this.b[i];
        su7 su7Var = new su7(this, context, i, new e((Object) this, i, (Object) tu7Var, (Object) context, (byte) 7), new tg((Object) this, i, (Object) tu7Var, (byte) 10), new oi((Object) this, i, (byte) 17));
        su7Var.setClipToPadding(false);
        su7Var.setPadding(0, R0(), 0, S0(i));
        su7Var.l(new ou7(this, i, su7Var, tu7Var));
        this.glassEngine.b(su7Var);
        return su7Var;
    }

    public final void J0(Context context, int i) {
        tu7 tu7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        vu7 vu7Var = new vu7(context);
        kn0 kn0Var = this.J0;
        kn0 kn0Var2 = kn0Var;
        if (kn0Var == null) {
            a75 a75Var = new a75();
            this.a = a75Var;
            a75Var.a(getThemedColor(yle.X5));
            kn0 kn0Var3 = new kn0(a75Var, a75Var, a75Var);
            this.J0 = kn0Var3;
            kn0Var2 = kn0Var3;
        }
        in0 c = kn0Var2.c(vu7Var, new bn0(yle.X5, this.resourceProvider), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        vu7Var.setBackground(c);
        vu7Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        u0i.b(vu7Var, 0.02f, 1.2f);
        int i2 = yle.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = nm.M(19.0f);
        int themedColor2 = getThemedColor(yle.xi);
        int q1 = yle.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(yle.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, euh.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fj6.M0(2131747832, null));
        linearLayout.addView(textView, euh.t(-2, -2, 16, 5, 0, 0, 0));
        vu7Var.addView(linearLayout, euh.e(-2, -1, 17));
        vu7Var.setOnClickListener(new v0(this, i, (byte) 14));
        vu7Var.setVisibility(4);
        vu7Var.setAlpha(0.0f);
        frameLayout.addView(vu7Var, euh.e(-2, -1, 17));
        tu7Var.k = frameLayout;
        tu7Var.l = vu7Var;
        tu7Var.m = linearLayout;
        tu7Var.n = imageView;
        tu7Var.o = textView;
        tu7Var.p = Boolean.FALSE;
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
        f8f f8fVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<dc7> arrayList;
        TLRPC.PhotoSize y;
        wd4 wd4Var;
        if (this.h || i < 0) {
            return;
        }
        tu7[] tu7VarArr = this.b;
        if (i < tu7VarArr.length) {
            tu7 tu7Var = tu7VarArr[i];
            su7 su7Var = tu7Var.h;
            ArrayList arrayList2 = tu7Var.a;
            if (su7Var == null || (f8fVar = su7Var.j3) == null || arrayList2.isEmpty() || (M0 = su7Var.i3.M0()) < 0) {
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
                    v6f G = f8fVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof dc7) {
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
                pg4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof dc7) {
                        i4++;
                        dc7 dc7Var = (dc7) obj2;
                        ArrayList arrayList3 = (ArrayList) tu7Var.c.get(dc7Var);
                        uu7 uu7Var = (uu7) this.Z.get(I1(i, dc7Var));
                        if (uu7Var == null) {
                            uu7Var = this.Y;
                        }
                        boolean z2 = uu7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(dc7Var);
                        ?? r9 = z;
                        for (dc7 dc7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = yd4.V0;
                                int b1 = z2 ? nm.b1(z) : nm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = yd4.s(dc7Var2);
                                tu7 tu7Var2 = tu7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = pg4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        wd4Var = new wd4(au5.i(y2, s), y2);
                                    }
                                    wd4Var = null;
                                } else {
                                    TLRPC.Document I0 = dc7Var2.I0();
                                    if (I0 != null && (y = pg4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        wd4Var = new wd4(au5.c(y, I0), y);
                                    }
                                    wd4Var = null;
                                }
                                if (wd4Var == null) {
                                    tu7Var = tu7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = wd4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = pg4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.G0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!pg4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new wu7(dc7Var, photoSize, i));
                                                fileLoader.Y(wd4Var.a, dc7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    tu7Var = tu7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    tu7Var = tu7Var;
                    z = false;
                }
            }
        }
    }

    public final void K0(String str) {
        HashSet g = rv7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            rv7.o(this.currentAccount, g);
            rv7.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        v41.b0(this).K(R.raw.msg_translate, h2f.A0(nm.X2(fj6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, h2f.H0(str, zArr, null)))), fj6.M0(2131745018, null), new xt7(this, (byte) 13)).j();
    }

    public final void K1(yv1 yv1Var, int i, dc7 dc7Var) {
        ye4 M0 = M0(i, dc7Var, "open_post", null);
        we4 we4Var = M0.f;
        if (we4Var != null) {
            yv1Var.Rb = new j01(we4Var, new int[]{M0.d}, dc7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yv1Var.Sb = M0;
    }

    @Override // xq6
    public final void L() {
        C0();
        os1 os1Var = this.x;
        if (os1Var != null) {
            A1(os1Var.getCurrentPosition());
        }
    }

    public final String L0(int i, dc7 dc7Var) {
        String j;
        if (i == 0 && dc7Var != null && fw7.f(this.currentAccount)) {
            TLRPC.Message message = dc7Var.k;
            fw7 fw7Var = this.u0;
            if (fw7Var.k(message) != 0 && (j = fw7Var.j(dc7Var.k)) != null && !"?".equals(j) && h2f.H0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final a8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        a8 a8Var = new a8(0, this.resourceProvider, getParentActivity(), z, z2);
        a8Var.k(str, i, null);
        a8Var.setMinimumWidth(ex7.p2);
        a8Var.setOnClickListener(new wy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        return a8Var;
    }

    public final ye4 M0(int i, dc7 dc7Var, String str, String str2) {
        bxb O0 = getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k)));
        long E0 = dc7.E0(dc7Var.k);
        long j = (O0 == null || O0.min) ? 0L : O0.access_hash;
        tu7[] tu7VarArr = this.b;
        Integer num = (Integer) tu7VarArr[i].e.get(M1(dc7Var.k));
        return new ye4(E0, j, num != null ? num.intValue() : dc7Var.j1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (we4) tu7VarArr[i].d.get(M1(dc7Var.k)), ve4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(nm.M(220.0f));
        linearLayout.setMinimumHeight(nm.M(64.0f));
        int themedColor = getThemedColor(yle.z8);
        int themedColor2 = getThemedColor(yle.y8);
        int themedColor3 = getThemedColor(yle.C5);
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
            linearLayout2.addView(imageView, euh.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(fj6.M0(z ? 2131747837 : 2131747830, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, euh.t(-2, -2, 1, 0, 3, 0, 0));
            float M = nm.M(i);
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
            linearLayout.addView(linearLayout2, euh.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void O0() {
        if (mk7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        mk7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        this.D0 = this.Y.b > 0.5f;
        tu7[] tu7VarArr = this.b;
        g2(tu7VarArr[0]);
        g2(tu7VarArr[1]);
    }

    public final void O1(ye4 ye4Var) {
        this.e0.b();
        String i = ve4.i(this.currentAccount);
        if (i != null) {
            ve4.e.postRunnable(new pe4(i, ye4Var, (byte) 0));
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
            os1 os1Var = this.x;
            int currentPosition = os1Var != null ? os1Var.getCurrentPosition() : 0;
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
        zu7 o0 = o0(i);
        if (o0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        wt7 wt7Var = new wt7(this, i, (byte) 1);
        if (o0.g || o0.h || !o0.c.isEmpty()) {
            return;
        }
        o0.g = true;
        cxd cxdVar = new cxd();
        cxdVar.for_you = o0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(cxdVar, new lc((byte) 0), new fh7(o0, wt7Var, (byte) 4));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void Q0(int i, dc7 dc7Var, ArrayList arrayList) {
        String sb;
        bxb O0 = getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k)));
        if (TextUtils.isEmpty(qe2.K(O0, false))) {
            sb = null;
        } else {
            String K = qe2.K(getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k))), false);
            String k = h50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = h50.l(k, "c/");
                l.append(-dc7.E0(dc7Var.k));
                l.append("/");
                l.append(dc7Var.j1());
                sb = l.toString();
            } else {
                StringBuilder p = nu8.p(k, K, "/");
                p.append(dc7Var.j1());
                sb = p.toString();
            }
        }
        noa noaVar = new noa(getParentActivity(), arrayList, null, qe2.V(O0), sb, false, this.resourceProvider);
        noaVar.m2 = new wq((Object) this, i, (Object) dc7Var, (byte) 11);
        showDialog(noaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            tu7 tu7Var = this.b[i];
            cn7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = tu7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof dc7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    dc7 dc7Var = (dc7) obj;
                    ArrayList arrayList3 = (ArrayList) tu7Var.c.get(dc7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = dc7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            dc7 dc7Var2 = (dc7) obj2;
                            if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            c3c c3cVar = tu7Var.I;
            c3c c3cVar2 = tu7Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new xe7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) c3cVar, (Object) c3cVar2, (byte) 23));
        }
    }

    public final int R0() {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (gvaVar.getOccupyStatusBar() ? nm.m : 0);
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        su7 su7Var = this.b[0].h;
        String str = null;
        if (su7Var != null && su7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < su7Var.getChildCount()) {
                View childAt = su7Var.getChildAt(i);
                if (childAt instanceof yd4) {
                    yd4 yd4Var = (yd4) childAt;
                    if (yd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > su7Var.getPaddingTop()) {
                        str2 = M1(yd4Var.getMessage().k);
                        i3 = childAt.getTop() - su7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        mk7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int M = nm.M((P0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void S1(int i) {
        tu7 tu7Var;
        su7 su7Var;
        if (i >= 0) {
            tu7[] tu7VarArr = this.b;
            if (i >= tu7VarArr.length || (su7Var = (tu7Var = tu7VarArr[i]).h) == null) {
                return;
            }
            if (su7Var.i3.K0() < 2) {
                tu7Var.h.E0(0);
                return;
            }
            this.b0[i] = null;
            t37 t37Var = tu7Var.i;
            if (t37Var == null) {
                su7 su7Var2 = tu7Var.h;
                t37Var = new t37(su7Var2, su7Var2.i3);
                tu7Var.i = t37Var;
                t37Var.h = new ut7(this);
                t37Var.i = new yz3(this, (byte) 2);
            }
            t37Var.e(1);
            tu7Var.i.d(0, 0, false, false);
        }
    }

    public final float T0(int i) {
        return Math.max(R0(), ((nm.M(48.0f) + (R0() - nm.M(9.0f))) - nm.M(4.0f)) - U1(i));
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        tu7[] tu7VarArr = this.b;
        tu7 tu7Var = tu7VarArr[2];
        xt7 xt7Var = this.V;
        if (xt7Var != null) {
            nm.r(xt7Var);
        }
        this.V = null;
        tu7Var.a.clear();
        tu7Var.b.clear();
        tu7Var.c.clear();
        tu7Var.d.clear();
        z0(2);
        tu7Var.e.clear();
        tu7Var.q = null;
        tu7Var.u = false;
        tu7Var.w = false;
        tu7Var.v = false;
        tu7Var.x = false;
        g2(tu7Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            su7 su7Var = tu7VarArr[2].h;
            r0(this.x, !z);
            r0(su7Var, z);
            if (z) {
                su7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new au7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        xt7 xt7Var2 = new xt7(this, b);
        this.V = xt7Var2;
        nm.i3(xt7Var2, 500L);
    }

    public final int U0() {
        gva gvaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - nm.M(48.0f)) / 2) + ((gvaVar == null || !gvaVar.getOccupyStatusBar()) ? 0 : nm.m);
    }

    public final float U1(int i) {
        su7 su7Var;
        View m;
        int M = nm.M(48.0f);
        if (i < 0 || i >= 2 || (su7Var = this.b[i].h) == null || su7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (su7Var.i3.K0() > 0 || (m = su7Var.i3.m(0)) == null || (su7Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, su7Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, dc7 dc7Var, boolean z) {
        if (z) {
            O1(M0(i, dc7Var, "feed.likePost", null));
            eu2.v(null, 2131747836, v41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        fk7 fk7Var = new fk7(new WeakReference(this), new int[]{2}, (byte) 25);
        this.e0.b();
        int i2 = this.currentAccount;
        ye4 M0 = M0(i, dc7Var, "feed.dislikePost", null);
        String i3 = ve4.i(i2);
        if (i3 != null) {
            ve4.e.postRunnable(new ex2(M0, fk7Var, i3, (byte) 24));
        }
        rv7.m(this.currentAccount, -dc7.E0(dc7Var.k), new ca5((Object) this, (Object) fk7Var, (byte) 14), true);
        tu7 tu7Var = this.b[i];
        if (tu7Var.a.remove(dc7Var)) {
            tu7Var.c.remove(dc7Var);
            g2(tu7Var);
        }
        eu2.v(null, 2131747829, v41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void W1(boolean z, boolean z2) {
        tu7[] tu7VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            mk7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                tu7VarArr = this.b;
                if (i >= tu7VarArr.length) {
                    break;
                }
                pu7[] pu7VarArr = this.b0;
                if (z2) {
                    pu7 pu7Var = pu7VarArr[i];
                    if (pu7Var != null) {
                        pu7Var.d = false;
                    }
                } else {
                    pu7VarArr[i] = A0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((uu7) it.next()).a(f);
            }
            this.Y.a(f);
            if (mk7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.C0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(tu7VarArr[i2]);
            }
        }
    }

    @Override // x2g
    public final void X() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof yq6) {
                    ((yq6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final nn0 Y0(boolean z) {
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new dn7((byte) 5);
        nn0Var.f(285212672, 117440511);
        nn0Var.e(TLObject.FLAG_29, 301989887);
        nn0Var.d(TLObject.FLAG_29, 83886079);
        float O = nm.O(z ? 1.75f : 2.667f);
        float O2 = nm.O(z ? 0.6f : 0.85f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(0.4f);
        float O4 = nm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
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
        ofFloat.addUpdateListener(new au7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(i63.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    @Override // x2g
    public final View Z() {
        return this.fragmentView;
    }

    public final void Z1(hd4 hd4Var) {
        final yu7 ad = hd4Var.getAd();
        if (ad != null) {
            trc trcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final h16 L = h16.L(this, hd4Var);
                h16 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, fj6.M0(2131753710, null), new hp1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = f21.x(parse, null, null, f21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: fu7
                        public final /* synthetic */ xu7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            yu7 yu7Var = ad;
                            h16 h16Var = L;
                            xu7 xu7Var = this.b;
                            switch (b3) {
                                case 0:
                                    h16Var.v();
                                    xu7Var.F1(yu7Var);
                                    break;
                                default:
                                    xu7Var.s1(h16Var, yu7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        mn textView = a8Var2.getTextView();
                        textView.setMaxWidth(nm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new gu7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new gu7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, fj6.M0(2131744668, null), new d30(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new gu7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, fj6.M0(2131754939, null), new xt7(this, b2), false);
                if (trcVar.can_report) {
                    L.b(R.drawable.msg_block2, fj6.M0(2131745759, null), new Runnable(this) { // from class: fu7
                        public final /* synthetic */ xu7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            yu7 yu7Var = ad;
                            h16 h16Var = L;
                            xu7 xu7Var = this.b;
                            switch (b32) {
                                case 0:
                                    h16Var.v();
                                    xu7Var.F1(yu7Var);
                                    break;
                                default:
                                    xu7Var.s1(h16Var, yu7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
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
                        a8Var.n(12, true, a8Var == a8Var3);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.n(12, false, true);
                    }
                }
                int M2 = nm.M(16.0f) + nm.M(8.0f) + (nm.M(48.0f) * (trcVar.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M3 = nm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - R0) - M3;
                int width = hd4Var.getWidth();
                int height2 = hd4Var.getHeight();
                float M4 = width - nm.M(16.0f);
                float f = width;
                float z = zt6.z((height - M2) - nm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = nm.M(22.0f) / z;
                V0();
                L.Z(new qu7(M5, z, getThemedColor(yle.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = z;
                L.a0 = true;
                L.W = R0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - z) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        ub ubVar = this.I0;
        if (ubVar == null || ubVar.getVisibility() != 0) {
            return;
        }
        this.I0.setVisibility(8);
        this.I0.setBackground(null);
        X1(true);
    }

    public final void a2() {
        gva gvaVar;
        View backButton;
        su7 su7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (gvaVar = this.simpleActionBar) == null || (backButton = gvaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        an5 an5Var = this.F0;
        if (an5Var != null) {
            an5Var.f(true);
        }
        an5 an5Var2 = new an5(getParentActivity(), 1);
        an5Var2.r(true);
        an5Var2.d = 3500L;
        an5Var2.a0 = true;
        an5Var2.e = true;
        an5Var2.s(12.0f);
        an5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        an5Var2.x(14.0f);
        an5Var2.j1 = nm.O(16.0f);
        an5Var2.H = nm.O(7.0f);
        an5Var2.I = nm.O(6.0f);
        an5Var2.k1 = nm.O(2.5f);
        an5Var2.l1 = nm.O(4.0f);
        this.F0 = an5Var2;
        an5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, nm.M(8.0f), 0);
        os1 os1Var = this.x;
        tu7 tu7Var = this.b[os1Var != null ? os1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (su7Var = tu7Var.h) == null) {
            an5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            an5Var2.Y0 = su7Var;
            an5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747814, null));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) fj6.M0(2131747813, null));
        an5Var2.v(spannableStringBuilder);
        an5Var2.u0 = new fk7(this, an5Var2, (byte) 23);
        ((FrameLayout) this.fragmentView).addView(an5Var2, euh.e(-1, ex7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        an5Var2.q(0.0f, scaleX - an5Var2.getPaddingLeft());
        an5Var2.setTranslationY((height - nm.O(1.67f)) + nm.M(4.0f));
        an5Var2.y();
    }

    public final boolean b1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        tu7 tu7Var = this.b[i];
        if ((i != 2 && !tu7Var.E) || !tu7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !tu7Var.y) {
            return tu7Var.t || !tu7Var.u;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (mk7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || rv7.b(this.currentAccount) <= 0) {
            return (mk7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || rv7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean c1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((uu7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((uu7) it2.next()).b()) {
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
            if (obj instanceof dc7) {
                long E0 = dc7.E0(((dc7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && rv7.h(this.currentAccount, E0)) {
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
        byte b2 = 11;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, b2));
        mva E = this.simpleActionBar.E();
        this.W = E;
        byte b3 = 1;
        this.P = E.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(fj6.M0(2131747824, null));
        tx5 tx5Var = new tx5((byte) 8, context, this);
        ut7 ut7Var = new ut7(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(tx5Var, ut7Var);
        int i = yle.X5;
        ane.h(i, getResourceProvider(), tx5Var);
        this.fragmentView = tx5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        os1 os1Var = new os1((byte) 5, context, this);
        this.x = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 4, context, this));
        tx5Var.addView(this.x, euh.e(-1, -1, ex7.D1));
        tu7[] tu7VarArr = this.b;
        tu7VarArr[2].h = I0(context, 2);
        tu7VarArr[2].h.setAlpha(0.0f);
        tu7VarArr[2].h.setVisibility(8);
        tx5Var.addView(tu7VarArr[2].h, euh.c(-1.0f, -1));
        di0 baseSimpleGlass = getBaseSimpleGlass();
        os1 os1Var2 = this.x;
        gva gvaVar = this.simpleActionBar;
        ule uleVar = this.resourceProvider;
        baseSimpleGlass.n = tx5Var;
        baseSimpleGlass.o = os1Var2;
        baseSimpleGlass.a.c(os1Var2);
        baseSimpleGlass.l(tx5Var, gvaVar, uleVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new ci0(this, tx5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        nu7 nu7Var = new nu7(this, context);
        this.O = nu7Var;
        nu7Var.setImportantForAccessibility(2);
        tx5Var.addView(this.O, tx5Var.indexOfChild(this.simpleActionBar), euh.e(-1, 0, 48));
        nm3 nm3Var = new nm3(context, this.resourceProvider, b3);
        nm3Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        nm3Var.setPivotX(0.0f);
        nm3Var.setPivotY(0.0f);
        String M0 = fj6.M0(2131745365, null);
        l7 l7Var = nm3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(fj6.M0(2131745365, null));
        in0 c = getBaseSimpleGlass().c.c(nm3Var, null, false);
        c.q(Y0(false));
        nm3Var.setupBlurredBackground(c);
        nm3Var.setBlurredBackgroundVisibility(0.0f);
        byte b4 = 15;
        l7Var.setOnFocusChangeListener(new lu0(this, b4));
        nm3Var.setCloseButtonOnClickListener(new xt7(this, b));
        nm3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new i25(this, b2));
        this.H = nm3Var;
        tx5Var.addView(nm3Var, tx5Var.indexOfChild(this.O), euh.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        lu7 lu7Var = new lu7(context, this.resourceProvider);
        in0 c2 = getBaseSimpleGlass().c.c(lu7Var, null, false);
        c2.q(Y0(true));
        c2.s(nm.M(18.0f));
        c2.r(nm.M(6.666f));
        lu7Var.setBlurredBackground(c2);
        lu7Var.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        lu7Var.setDelegate(new be3((Object) this, (byte) 27));
        lu7Var.a(0, 0, fj6.M0(2131747839, null));
        lu7Var.a(1, 1, fj6.M0(2131754355, null));
        lu7Var.J.setItemAnimator(null);
        lu7Var.M.f();
        lu7Var.j(1.0f, 0);
        this.y = lu7Var;
        this.simpleActionBar.addView(lu7Var, euh.e(-2, -2, 1));
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            a75 a75Var = new a75();
            this.a = a75Var;
            a75Var.a(getThemedColor(i));
            kn0 kn0Var2 = new kn0(a75Var, a75Var, a75Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        sn8 sn8Var = new sn8(context);
        this.L = sn8Var;
        in0 c3 = kn0Var.c(sn8Var, new bn0(i, this.resourceProvider), false);
        c3.r(nm.M(8.0f));
        c3.s(nm.M(22.0f));
        this.L.setBackground(c3);
        u0i.b(this.L, 0.02f, 1.2f);
        w61 w61Var = new w61(this.resourceProvider, context, true);
        this.M = w61Var;
        w61Var.setUseWrapContent(true);
        this.M.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(fj6.M0(2131747825, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, euh.e(-2, -1, 17));
        this.L.setOnClickListener(new vt7(this, b));
        tx5Var.addView(this.L, euh.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new tz(this, b4));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.k0;
        if (currentPosition != i2) {
            this.l0 = true;
            this.x.setPosition(i2);
            this.l0 = false;
        }
        return tx5Var;
    }

    public final void d2(int i) {
        su7 su7Var;
        if (this.h || this.Q || i != 1) {
            return;
        }
        os1 os1Var = this.x;
        if (os1Var == null || os1Var.getCurrentPosition() == i) {
            tu7 tu7Var = this.b[i];
            HashSet hashSet = tu7Var.f;
            if (hashSet.isEmpty() || (su7Var = tu7Var.h) == null || su7Var.getChildCount() == 0) {
                return;
            }
            su7 su7Var2 = tu7Var.h;
            int round = Math.round(T0(i));
            int height = su7Var2.getHeight() - su7Var2.getPaddingBottom();
            View m = su7Var2.i3.m(0);
            if (m == null || m.getTop() < round - nm.M(1.0f)) {
                int i2 = -1;
                if (su7Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < su7Var2.getChildCount(); i3++) {
                        View childAt = su7Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - nm.M(1.0f) && childAt.getBottom() <= nm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            v6f G = su7Var2.j3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof dc7) {
                                    String M1 = M1(((dc7) obj).k);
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
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        su7 su7Var;
        su7 su7Var2;
        c3c c3cVar;
        if (i == ex7.Q) {
            y1(1, true);
            return;
        }
        int i7 = ex7.R;
        tu7[] tu7VarArr = this.b;
        if (i == i7) {
            g2(tu7VarArr[0]);
            g2(tu7VarArr[1]);
            v0();
            boolean z = rv7.e(this.currentAccount).c;
            if (this.m0 || this.g0 || z == this.k0) {
                return;
            }
            this.k0 = z ? 1 : 0;
            os1 os1Var = this.x;
            if (os1Var == null || os1Var.getCurrentPosition() == z) {
                return;
            }
            this.l0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.l0 = false;
            return;
        }
        if (i == ex7.W3) {
            boolean J3 = getMessagesController().J3();
            if (this.t0 != J3) {
                this.t0 = J3;
                g2(tu7VarArr[0]);
                v0();
                return;
            }
            return;
        }
        if (i == ex7.S) {
            d0d d0dVar = (d0d) objArr[0];
            if (d0dVar.filter_id != 0 || (c3cVar = d0dVar.max_position) == null) {
                return;
            }
            tu7 tu7Var = tu7VarArr[1];
            if (d1(c3cVar, tu7Var.J)) {
                tu7Var.J = d0dVar.max_position;
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new kh7(messagesStorage, tu7Var.I, tu7Var.J, (byte) 10));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == ex7.r) {
            if (mk7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = rv7.b(this.currentAccount);
            if (b != this.B0) {
                this.B0 = b;
                g2(tu7VarArr[1]);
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
        bxb O0 = getMessagesController().O0(Long.valueOf(-longValue));
        if (!qe2.V(O0) || qe2.r0(O0)) {
            return;
        }
        tu7 tu7Var2 = tu7VarArr[1];
        boolean z2 = tu7Var2.u;
        ArrayList arrayList = tu7Var2.a;
        if (!z2) {
            return;
        }
        if (tu7Var2.t && tu7Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (su7Var2 = tu7Var2.h) == null || su7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = tu7Var2.h.i3.K0();
            View m = i3 >= 0 ? tu7Var2.h.i3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - tu7Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((dc7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && q0(tu7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && tu7Var2.J == null) {
                            tu7Var2.f.add(M1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (su7Var = tu7Var2.h) == null) {
                        g2(tu7Var2);
                    } else {
                        su7Var.j3.O(false);
                        if (i3 >= 0) {
                            tu7Var2.h.i3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(tu7Var2);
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

    @Override // org.telegram.ui.ActionBar.e, xq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        if (!f1(z)) {
            tu7[] tu7VarArr = this.b;
            int length = tu7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    su7 su7Var = tu7VarArr[i].h;
                    if (nu8.B(su7Var) && su7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        os1 os1Var = this.x;
                        if (os1Var != null && !os1Var.s()) {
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

    public final boolean e1(int i, dc7 dc7Var) {
        uu7 uu7Var = (uu7) this.Z.get(I1(i, dc7Var));
        return (uu7Var != null ? uu7Var.b : this.Y.b) > 0.5f;
    }

    public final void e2(int i) {
        tu7 tu7Var;
        su7 su7Var;
        fw7 fw7Var;
        if (i != 0 || !fw7.f(this.currentAccount) || (su7Var = (tu7Var = this.b[i]).h) == null || su7Var.j3 == null) {
            return;
        }
        int K02 = su7Var.i3.K0();
        int M0 = tu7Var.h.i3.M0();
        if (K02 >= 0) {
            int size = tu7Var.h.j3.H.size();
            while (true) {
                fw7Var = this.u0;
                byte b = 1;
                if (K02 > M0 || K02 >= size) {
                    break;
                }
                v6f G = tu7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof dc7) {
                        TLRPC.Message message = ((dc7) obj).k;
                        int i2 = fw7Var.a;
                        if (fw7.d(message) && fw7.f(i2) && !fw7Var.l) {
                            dw7.b(i2).c(new aw7(fw7Var, message, b));
                        }
                    }
                }
                K02++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                v6f G2 = tu7Var.h.j3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof dc7) {
                        TLRPC.Message message2 = ((dc7) obj2).k;
                        int i5 = fw7Var.a;
                        if (fw7.d(message2) && fw7.f(i5) && !fw7Var.l) {
                            String g = fw7.g(message2);
                            if (!fw7Var.c.containsKey(g) && !fw7Var.d.containsKey(g)) {
                                dw7.b(i5).c(new aw7(fw7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        su7 su7Var;
        tu7 tu7Var;
        if (fj6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        tu7[] tu7VarArr = this.b;
        if (z2) {
            tu7Var = tu7VarArr[2];
        } else {
            os1 os1Var = this.x;
            if (os1Var == null) {
                su7Var = null;
                return nu8.B(su7Var) && su7Var.r3;
            }
            tu7Var = tu7VarArr[os1Var.getCurrentPosition()];
        }
        su7Var = tu7Var.h;
        if (nu8.B(su7Var)) {
            return false;
        }
    }

    public final /* synthetic */ void g1(su7 su7Var) {
        this.s0 = null;
        if (this.b[1].h != su7Var) {
            return;
        }
        su7Var.j3.O(false);
        su7Var.B0(0);
        su7Var.setTranslationY(nm.M(12.0f));
        su7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(tu7 tu7Var) {
        su7 su7Var = tu7Var.h;
        if (su7Var != null) {
            su7Var.j3.O(true);
        }
        if (tu7Var.h == null || !fw7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            tu7[] tu7VarArr = this.b;
            if (i >= tu7VarArr.length) {
                i = -1;
                break;
            } else if (tu7VarArr[i] == tu7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            tu7Var.h.post(new wt7(this, i, b));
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
    public final void h1(int i, tu7 tu7Var, Context context, ArrayList arrayList) {
        boolean z;
        le4 le4Var;
        le4 le4Var2;
        le4 le4Var3;
        le4 le4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        le4 le4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        zu7 o0 = o0(i);
        boolean z4 = o0 != null;
        HashMap hashMap = new HashMap();
        if (o0 != null) {
            ArrayList arrayList2 = o0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                yu7 yu7Var = (yu7) obj;
                if (!yu7Var.j && (str = yu7Var.i) != null) {
                    hashMap.put(str, yu7Var);
                }
            }
        }
        gd4 gd4Var = new gd4();
        gd4Var.a = z4;
        gd4Var.c = uhg.a[0];
        gd4Var.d = false;
        gd4Var.b = (byte) 4;
        boolean z5 = X0(tu7Var) && !b1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                le4Var = null;
            } else {
                if (b2 == 1) {
                    le4Var = new le4("news_sources", "archive");
                    int max = Math.max(1, rv7.b(this.currentAccount));
                    le4Var.c = fj6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    he4 he4Var = new he4(new xt7(this, (byte) 14), fj6.M0(2131747799, null), true);
                    ArrayList arrayList3 = le4Var.l;
                    arrayList3.add(he4Var);
                    arrayList3.add(new he4(new xt7(this, (byte) 15), fj6.M0(2131747800, null), false));
                    z = z4;
                } else {
                    le4 le4Var6 = new le4("news_sources", "folders");
                    le4Var6.c = fj6.M0(2131747802, null);
                    ArrayList d = rv7.d(this.currentAccount);
                    boolean z6 = this.r0;
                    HashSet hashSet3 = this.o0;
                    if (!z6) {
                        this.r0 = true;
                        hashSet3.clear();
                        if (mk7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(rv7.e(this.currentAccount).b));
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
                        sj7 sj7Var = (sj7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        le4Var6.i.add(new je4(sj7Var.b, String.valueOf(sj7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(sj7Var.a))) {
                            le4Var6.j.add(String.valueOf(sj7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    le4Var6.k = new yt7(this, (byte) 4);
                    le4Var = le4Var6;
                }
                if (this.n0 != 0) {
                    le4Var.m = new xt7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            le4Var = null;
        }
        if (le4Var != null) {
            arrayList.add(ke4.i(le4Var));
        }
        if (!z5 || i == 2 || (mk7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0)) {
            le4Var2 = null;
        } else {
            boolean z8 = this.C0 ? this.D0 : this.Y.b > 0.5f;
            le4Var2 = new le4("news_pinch", "hint");
            le4Var2.c = fj6.M0(z8 ? 2131747828 : 2131747827, null);
            le4Var2.g = "pinch";
            le4Var2.f = Boolean.valueOf(!z8);
            le4Var2.e = new ju7(this, z8);
            le4Var2.h = new xt7(this, (byte) 7);
            if (this.C0) {
                le4Var2.m = new xt7(this, (byte) 8);
            }
        }
        if (le4Var2 != null && this.E0 < 0) {
            this.E0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(rv7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!mk7.w1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.w0) && (this.w0 || getMessagesController().J3()))) {
            le4Var4 = new le4("news_translate", !this.v0 ? "ask" : "languages");
            if (this.v0) {
                le4Var3 = le4Var2;
                le4Var4.c = fj6.M0(2131747793, null);
                p0(le4Var4, this.currentAccount, this.x0);
                le4Var4.k = new yt7(this, (byte) 3);
            } else {
                String l = fw7.l(this.currentAccount);
                String I0 = h2f.I0(l);
                if (I0 != null) {
                    l = I0;
                }
                le4Var4.c = fj6.a0(null, null, 2131747795, l);
                le4Var3 = le4Var2;
                he4 he4Var2 = new he4(new xt7(this, (byte) 9), fj6.M0(2131747792, null), true);
                ArrayList arrayList5 = le4Var4.l;
                arrayList5.add(he4Var2);
                arrayList5.add(new he4(new xt7(this, (byte) 10), fj6.M0(2131747796, null), false));
            }
            if (this.w0) {
                le4Var4.m = new xt7(this, (byte) 11);
            }
        } else {
            le4Var3 = le4Var2;
            le4Var4 = null;
        }
        ArrayList arrayList6 = tu7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof dc7) {
                dc7 dc7Var = (dc7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-dc7.E0(dc7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (le4Var3 != null && i7 == this.E0) {
                    arrayList.add(ke4.i(le4Var3));
                    le4Var3 = null;
                }
                if (le4Var4 != null && i7 == 3) {
                    arrayList.add(ke4.i(le4Var4));
                    le4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.s0;
                    TLRPC.Message message = dc7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(dc7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(dc7.E0(dc7Var.k));
                            hashSet2 = hashSet5;
                            le4Var5 = le4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(rv7.h(this.currentAccount, dc7.E0(dc7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            le4Var5 = le4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(dc7.E0(message)))) {
                        hashSet2 = hashSet5;
                        le4Var5 = le4Var4;
                        z3 = z5;
                    }
                    le4Var4 = le4Var5;
                }
                hashSet2 = hashSet5;
                le4Var5 = le4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) tu7Var.c.get(dc7Var);
                int i9 = rd4.b;
                v6f M = v6f.M(rd4.class);
                M.H = dc7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = dc7Var.j1();
                M.C = dc7.E0(dc7Var.k);
                arrayList.add(M);
                i7++;
                yu7 yu7Var2 = (!z || hashMap.isEmpty()) ? null : (yu7) hashMap.get(M1(dc7Var.k));
                if (yu7Var2 != null) {
                    int i10 = dd4.b;
                    v6f M2 = v6f.M(dd4.class);
                    M2.H = yu7Var2;
                    M2.I = gd4Var;
                    M2.d = (int) (-(yu7Var2.a + 1000));
                    arrayList.add(M2);
                }
                le4Var4 = le4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = rv7.j(arrayList9);
                    yt7 yt7Var = new yt7(this, (byte) 2);
                    int i11 = id4.b;
                    v6f M3 = v6f.M(id4.class);
                    M3.H = new jd4(j, this.d, yt7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(v6f.e(-2, fj6.M0(2131745580, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (b1(i)) {
            if (tu7Var.r == null) {
                lp4 lp4Var = new lp4(context, this.resourceProvider);
                tu7Var.r = lp4Var;
                lp4Var.setViewType(39);
                z2 = false;
                tu7Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(v6f.r(tu7Var.r, z2));
        } else if ((i == 2 || (!tu7Var.y && tu7Var.E)) && (tu7Var.t || !tu7Var.u)) {
            arrayList.add(v6f.q(-10, 39));
        } else if (tu7Var.w) {
            ViewGroup viewGroup = tu7Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? H0(context) : G0(context, tu7Var.s);
                tu7Var.q = viewGroup;
            }
            arrayList.add(v6f.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !tu7Var.t && tu7Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((v6f) obj4).H instanceof dc7) {
                    }
                }
                ViewGroup viewGroup2 = tu7Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = G0(context, tu7Var.s);
                    tu7Var.q = viewGroup2;
                }
                v6f v6fVar = new v6f(-1);
                v6fVar.c = viewGroup2;
                v6fVar.A = -2;
                arrayList.add(v6fVar);
            }
            if (!tu7Var.t && tu7Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = tu7Var.v ? 2 : 2;
                }
                if (tu7Var.q == null) {
                    tu7Var.q = i == i2 ? H0(context) : G0(context, tu7Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(v6f.r(tu7Var.q, true));
                } else {
                    ((v6f) h50.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = tu7Var.q;
                    v6f v6fVar2 = new v6f(-1);
                    v6fVar2.c = viewGroup3;
                    v6fVar2.A = -2;
                    arrayList.add(v6fVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((v6f) h50.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((v6f) obj5).H;
                if (obj6 instanceof dc7) {
                    hashSet7.add(fw7.g(((dc7) obj6).k));
                }
            }
            fw7 fw7Var = this.u0;
            HashSet hashSet8 = fw7Var.e;
            ArrayList arrayList10 = fw7Var.g;
            int i14 = fw7Var.a;
            String l2 = fw7.l(i14);
            ArrayList arrayList11 = fw7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(fw7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(fw7.a(message2, l2));
                    int i15 = fw7Var.k;
                    String str2 = message2.message;
                    fw7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                fw7Var.k = 0;
                kv7 kv7Var = fw7Var.j;
                if (kv7Var != null) {
                    nm.r(kv7Var);
                    fw7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                bw7 bw7Var = (bw7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = bw7Var.a;
                    hashSet = bw7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = bw7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(fw7.g((TLRPC.Message) bw7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    bw7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(bw7Var.d, true);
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
                String M0 = fj6.M0((i2 != 2 || i2 == 3) ? 2131747801 : 2131747825, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = nm.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                sn8 sn8Var = this.L;
                if (z2) {
                    if (sn8Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(nm.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i63.h).withEndAction(null).start();
                } else {
                    sn8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(nm.M(10.0f)).setDuration(320L).setInterpolator(i63.h).withEndAction(new xt7(this, (byte) 17)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : nm.M(10.0f));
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
            String M02 = fj6.M0((i22 != 2 || i22 == 3) ? 2131747801 : 2131747825, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = nm.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            tu7[] tu7VarArr = this.b;
            if (i4 >= tu7VarArr.length) {
                return;
            }
            tu7 tu7Var = tu7VarArr[i4];
            if (tu7Var.h != null && tu7Var.h.getPaddingBottom() != (S0 = S0(i4))) {
                su7 su7Var = tu7Var.h;
                su7Var.setPadding(0, su7Var.getPaddingTop(), 0, S0);
                ViewGroup viewGroup = tu7Var.q;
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
    public final void i1(int i, tu7 tu7Var, v6f v6fVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof hd4) {
            hd4 hd4Var = (hd4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = hd4Var.T;
            ed4 ed4Var = hd4Var.V;
            float f4 = ed4Var.i;
            ed4 ed4Var2 = hd4Var.W;
            float V1 = nm.V1(f4, ed4Var2.i, f3);
            float V12 = nm.V1(ed4Var.j, ed4Var2.j, f3);
            RectF rectF = hd4Var.y;
            rectF.set(V1 - nm.M(8.0f), V12 - nm.M(16.0f), V1 + hd4Var.e0 + nm.M(8.0f), V12 + nm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && hd4Var.N.b != 4) {
                hd4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!hd4Var.a() || hd4Var.N.b != 3 || !hd4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = ed4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        hd4.l(f3, rectF, ed4Var.e[i3], rectFArr[i3]);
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
                Z1(hd4Var);
                return;
            }
            if (i2 == 1) {
                nk5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            yu7 ad = hd4Var.getAd();
            if (ad != null) {
                F1(ad);
                return;
            }
            return;
        }
        Object obj = v6fVar.H;
        int i4 = -1;
        if (!(obj instanceof dc7)) {
            int i5 = v6fVar.d;
            if (i5 == -1) {
                y1(i, tu7Var.z);
                return;
            } else {
                if (i5 == -2) {
                    x1();
                    return;
                }
                return;
            }
        }
        dc7 dc7Var = (dc7) obj;
        yd4 yd4Var = view instanceof yd4 ? (yd4) view : null;
        if (yd4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            pd4 pd4Var = yd4Var.O;
            if (yd4Var.h0 >= 1.0f && pd4Var.getVisibility() == 0 && floatValue4 >= pd4Var.getTop() && floatValue4 <= pd4Var.getBottom()) {
                float scrollX = (floatValue3 + pd4Var.getScrollX()) - yd4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = yd4Var.K0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + yd4Var.L0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(yd4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = ve4.f((dc7) arrayList.get(i4));
            dc7 message = yd4Var.getMessage();
            ye4 M0 = f5 != null ? M0(i, message, "open_media", f5) : null;
            dc7 dc7Var2 = (dc7) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, dc7.E0(dc7Var2.k), 0L, 0L, new ku7(this, i, message)) || M0 == null) {
                return;
            }
            x0(M0, true, null);
            return;
        }
        if (yd4Var != null && yd4Var.h0 > 0.5f && yd4Var.b0 && yd4Var.G0 > yd4Var.H0 && yd4Var.i0 < 1.0f) {
            if (yd4Var.getParent() instanceof View) {
                View view2 = (View) yd4Var.getParent();
                float showMoreBottom = yd4Var.getShowMoreBottom() + yd4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String I1 = I1(i, dc7Var);
            HashMap hashMap = this.a0;
            uu7 uu7Var = (uu7) hashMap.get(I1);
            if (uu7Var == null || uu7Var.b < 1.0f) {
                O1(M0(i, dc7Var, "expand", null));
            }
            if (uu7Var == null) {
                uu7Var = new uu7(this, 0.0f, 0.0f);
                hashMap.put(I1, uu7Var);
            }
            uu7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = dc7.E0(dc7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", dc7Var.j1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            B0(i, dc7Var);
            yv1 yv1Var = new yv1(bundle);
            yv1Var.Kb = dc7Var;
            this.e0.b();
            K1(yv1Var, i, dc7Var);
            presentFragment(yv1Var);
        }
    }

    public final void i2(boolean z) {
        nva nvaVar = this.P;
        if (nvaVar != null) {
            nvaVar.setContentDescription(fj6.M0(this.X ? 2131747843 : 2131747840, null));
            lc9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                ic9 ic9Var = new ic9(R.raw.media_shrink, nm.M(24.0f), nm.M(24.0f));
                ic9Var.N(iconView);
                ic9Var.F(true);
                ic9Var.h = true;
                ic9Var.G(0);
                this.z0 = ic9Var;
                ic9 ic9Var2 = new ic9(R.raw.media_enlarge, nm.M(24.0f), nm.M(24.0f));
                ic9Var2.N(iconView);
                ic9Var2.F(true);
                ic9Var2.h = true;
                ic9Var2.G(0);
                this.A0 = ic9Var2;
            }
            ic9 ic9Var3 = this.X ? this.A0 : this.z0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                ic9Var3.stop();
                ic9Var3.J(ic9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(ic9Var3);
            } else {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(ic9Var3);
                ic9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, v6f v6fVar, View view) {
        final dc7 dc7Var;
        h16 h16Var;
        final int i2;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final xu7 xu7Var = this;
        if (view instanceof hd4) {
            xu7Var.Z1((hd4) view);
            return Boolean.TRUE;
        }
        Object obj = v6fVar.H;
        if (!(obj instanceof dc7) || !(view instanceof yd4)) {
            return Boolean.FALSE;
        }
        yd4 yd4Var = (yd4) view;
        final dc7 dc7Var2 = (dc7) obj;
        ArrayList arrayList = (ArrayList) v6fVar.I;
        uu7 uu7Var = (uu7) xu7Var.Z.get(I1(i, dc7Var2));
        if (uu7Var == null) {
            uu7Var = xu7Var.Y;
        }
        if (!uu7Var.b() && xu7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(dc7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            if (xu7Var.e1(i, dc7Var2)) {
                final h16 K = h16.K(xu7Var, yd4Var);
                if (z) {
                    final byte b3 = 0;
                    Runnable runnable = new Runnable(xu7Var) { // from class: cu7
                        public final /* synthetic */ xu7 b;

                        {
                            this.b = xu7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            dc7 dc7Var3 = dc7Var2;
                            int i4 = i;
                            h16 h16Var2 = K;
                            xu7 xu7Var2 = this.b;
                            xu7Var2.getClass();
                            switch (b4) {
                                case 0:
                                    h16Var2.v();
                                    xu7Var2.V1(i4, dc7Var3, true);
                                    break;
                                default:
                                    h16Var2.B = true;
                                    h16Var2.v();
                                    xu7Var2.V1(i4, dc7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b4 = 1;
                    xu7Var = this;
                    Runnable runnable2 = new Runnable(xu7Var) { // from class: cu7
                        public final /* synthetic */ xu7 b;

                        {
                            this.b = xu7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            dc7 dc7Var3 = dc7Var2;
                            int i4 = i;
                            h16 h16Var2 = K;
                            xu7 xu7Var2 = this.b;
                            xu7Var2.getClass();
                            switch (b42) {
                                case 0:
                                    h16Var2.v();
                                    xu7Var2.V1(i4, dc7Var3, true);
                                    break;
                                default:
                                    h16Var2.B = true;
                                    h16Var2.v();
                                    xu7Var2.V1(i4, dc7Var3, false);
                                    break;
                            }
                        }
                    };
                    h16Var = K;
                    i2 = i;
                    dc7Var = dc7Var2;
                    h16Var.q(xu7Var.N0(22, runnable, runnable2));
                    h16Var.k();
                } else {
                    dc7Var = dc7Var2;
                    h16Var = K;
                    i2 = i;
                }
                final String L0 = xu7Var.L0(i2, dc7Var);
                if (L0 != null) {
                    boolean[] zArr = new boolean[1];
                    h16Var.b(R.drawable.msg_block2, fj6.a0(null, null, zArr[0] ? 2131751280 : 2131751279, h2f.H0(L0, zArr, null)), new Runnable(xu7Var) { // from class: du7
                        public final /* synthetic */ xu7 b;

                        {
                            this.b = xu7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            String str = L0;
                            xu7 xu7Var2 = this.b;
                            switch (b5) {
                                case 0:
                                    xu7Var2.K0(str);
                                    break;
                                default:
                                    xu7Var2.K0(str);
                                    break;
                            }
                        }
                    }, false);
                    h16Var.H();
                }
                final byte b5 = 0;
                h16Var.b(R.drawable.msg_share, fj6.M0(2131744982, null), new Runnable(xu7Var) { // from class: eu7
                    public final /* synthetic */ xu7 b;

                    {
                        this.b = xu7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                this.b.Q0(i2, dc7Var, arrayList2);
                                break;
                            default:
                                this.b.Q0(i2, dc7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                xu7Var.fragmentView.getLocationInWindow(iArr);
                int R0 = xu7Var.R0() + iArr[1];
                int M = nm.M(72.0f) + ((xu7Var.fragmentView.getRootView().getHeight() - iArr[1]) - xu7Var.fragmentView.getHeight()) + xu7Var.K;
                float M2 = (r2 - nm.M(16.0f)) / yd4Var.getWidth();
                float M3 = nm.M(22.0f) / M2;
                h16Var.Z(new qu7(M3, M2, xu7Var.getThemedColor(yle.X5)));
                h16Var.C = nm.M(22.0f);
                h16Var.y = true;
                h16Var.z = true;
                h16Var.D = 0.5f;
                h16Var.l = (int) M3;
                h16Var.k = 0;
                h16Var.u = true;
                h16Var.v = true;
                h16Var.S = true;
                h16Var.b0 = M2;
                h16Var.c0 = true;
                h16Var.a0 = true;
                h16Var.W = R0;
                h16Var.X = M;
                h16Var.o0 = true;
                h16Var.g0 = true;
                h16Var.c0();
            } else if (xu7Var.getParentActivity() != null) {
                Point point = nm.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -dc7.E0(dc7Var2.k));
                    bundle2.putInt("message_id", dc7Var2.j1());
                    if (xu7Var.getMessagesController().C(bundle2, xu7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, xu7Var.resourceProvider, xu7Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(xu7Var.N0(12, new Runnable(xu7Var) { // from class: iu7
                                public final /* synthetic */ xu7 b;

                                {
                                    this.b = xu7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b2;
                                    dc7 dc7Var3 = dc7Var2;
                                    int i4 = i;
                                    xu7 xu7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            xu7Var2.finishPreviewFragment();
                                            xu7Var2.V1(i4, dc7Var3, true);
                                            break;
                                        default:
                                            xu7Var2.finishPreviewFragment();
                                            xu7Var2.V1(i4, dc7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(xu7Var) { // from class: iu7
                                public final /* synthetic */ xu7 b;

                                {
                                    this.b = xu7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    dc7 dc7Var3 = dc7Var2;
                                    int i4 = i;
                                    xu7 xu7Var2 = this.b;
                                    switch (b6) {
                                        case 0:
                                            xu7Var2.finishPreviewFragment();
                                            xu7Var2.V1(i4, dc7Var3, true);
                                            break;
                                        default:
                                            xu7Var2.finishPreviewFragment();
                                            xu7Var2.V1(i4, dc7Var3, false);
                                            break;
                                    }
                                }
                            }), euh.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(xu7Var.getParentActivity(), xu7Var.resourceProvider), euh.o(-1, 8));
                        }
                        final String L02 = xu7Var.L0(i, dc7Var2);
                        if (L02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = fj6.a0(null, null, zArr2[0] ? 2131751280 : 2131751279, h2f.H0(L02, zArr2, null));
                            Runnable runnable3 = new Runnable(xu7Var) { // from class: du7
                                public final /* synthetic */ xu7 b;

                                {
                                    this.b = xu7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b;
                                    String str = L02;
                                    xu7 xu7Var2 = this.b;
                                    switch (b52) {
                                        case 0:
                                            xu7Var2.K0(str);
                                            break;
                                        default:
                                            xu7Var2.K0(str);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131744982;
                            bundle = bundle2;
                            a8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            L1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131744982;
                        }
                        final byte b6 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && L02 == null, true, R.drawable.msg_share, fj6.M0(i3, null), new Runnable(this) { // from class: eu7
                            public final /* synthetic */ xu7 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b6) {
                                    case 0:
                                        this.b.Q0(i, dc7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.Q0(i, dc7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        V0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.I0 == null) {
                                ub ubVar = new ub((byte) 23, getParentActivity(), this);
                                this.I0 = ubVar;
                                ubVar.setForeground(new ColorDrawable(so2.p(getThemedColor(yle.X5), 100)));
                                this.I0.setImportantForAccessibility(2);
                                this.I0.setOnClickListener(new vt7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.I0, euh.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(yle.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.I0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ex7.J2));
                            this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.I0.setAlpha(0.0f);
                            this.I0.setVisibility(0);
                            this.I0.bringToFront();
                            X1(false);
                        }
                        B0(i, dc7Var2);
                        yv1 yv1Var = new yv1(bundle);
                        if (presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            yv1Var.sa = true;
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
        tu7[] tu7VarArr = this.b;
        tu7 tu7Var = tu7VarArr[i];
        if (tu7Var.l == null) {
            return;
        }
        if (!this.Q) {
            boolean z3 = tu7Var.H;
            if (i == 0) {
                if (z3) {
                    str = fj6.M0(2131747832, null);
                }
            } else if (z3) {
                str = fj6.M0(2131747832, null);
            } else if (tu7Var.h != null) {
                tu7 tu7Var2 = tu7VarArr[1];
                su7 su7Var = tu7Var2.h;
                int i2 = -1;
                if (su7Var != null && su7Var.getChildCount() != 0) {
                    int round = Math.round(T0(1));
                    for (int i3 = 0; i3 < tu7Var2.h.getChildCount(); i3++) {
                        View childAt = tu7Var2.h.getChildAt(i3);
                        tu7Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > nm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        v6f G = tu7Var.h.j3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof dc7) {
                                TLRPC.Message message = ((dc7) obj).k;
                                if (tu7Var.J != null) {
                                    c3c c3cVar = new c3c();
                                    c3cVar.date = message.date;
                                    c3cVar.id = message.id;
                                    if (!d1(c3cVar, tu7Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!tu7Var.f.contains(M1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = fj6.a0(null, null, 2131747831, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = tu7Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    tu7Var.o.setText(str);
                    vu7 vu7Var = tu7Var.l;
                    if (vu7Var.isInLayout()) {
                        vu7Var.post(new yv6(vu7Var, (byte) 25));
                    }
                }
                tu7Var.l.setContentDescription(str);
            }
            bool = tu7Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            tu7Var.p = Boolean.valueOf(z2);
            tu7Var.l.animate().cancel();
            vu7 vu7Var2 = tu7Var.l;
            if (z) {
                vu7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                tu7Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                tu7Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                tu7Var.l.setTranslationY(z2 ? 0.0f : -nm.M(10.0f));
                tu7Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                vu7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-nm.M(10.0f)).setDuration(320L).setInterpolator(i63.h).withEndAction(new yv6(tu7Var, (byte) 27)).start();
                return;
            }
            if (vu7Var2.getVisibility() != 0) {
                tu7Var.l.setAlpha(0.0f);
                tu7Var.l.setScaleX(0.7f);
                tu7Var.l.setScaleY(0.7f);
                tu7Var.l.setTranslationY(-nm.M(10.0f));
            }
            tu7Var.l.setVisibility(0);
            tu7Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = tu7Var.p;
        if (bool == null) {
        }
        tu7Var.p = Boolean.valueOf(z2);
        tu7Var.l.animate().cancel();
        vu7 vu7Var22 = tu7Var.l;
        if (z) {
        }
    }

    @Override // xq6
    public final e75 k() {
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
            hxd hxdVar = new hxd();
            hxdVar.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(hxdVar, new se7(this, hxdVar, (byte) 4)), this.classGuid);
            return;
        }
        if (this.n0 == 0) {
            if (this.s0 == null) {
                this.s0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = rv7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((sj7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.o0);
            hashSet3.retainAll(hashSet2);
            rv7.n(this.currentAccount, hashSet2, hashSet3);
            this.n0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            rv7.l(this.currentAccount, new yt7(this, b));
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(T0(i) - nm.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void l1(TLObject tLObject, tu7 tu7Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        su7 su7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof qad) {
            rv7.a(this.currentAccount, rv7.p((qad) tLObject));
        }
        tu7Var.F = false;
        ArrayList arrayList2 = tu7Var.a;
        if (tu7Var.t && tu7Var.y) {
            return;
        }
        boolean X0 = X0(tu7Var);
        if (X0 && (su7Var = tu7Var.h) != null) {
            if (su7Var.getChildCount() > 0) {
                i = tu7Var.h.i3.K0();
                View m = i >= 0 ? tu7Var.h.i3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - tu7Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof rad) {
                return;
            }
            rad radVar = (rad) tLObject;
            y0(radVar.users, radVar.chats);
            c3c c3cVar = radVar.read_max_position;
            if (c3cVar != null && d1(c3cVar, tu7Var.J)) {
                tu7Var.J = radVar.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = radVar.messages;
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
                    HashSet hashSet = tu7Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(dc7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (X0 && !z && radVar.messages.size() >= 30) {
                tu7Var.H = true;
                j2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = radVar.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (q0(tu7Var, message4, i4)) {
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
            if (X0 && tu7Var.J == null) {
                tu7Var.f.addAll(arrayList4);
            }
            f2(tu7Var);
            Q1(1);
            su7 su7Var2 = tu7Var.h;
            if (su7Var2 != null) {
                su7Var2.j3.O(false);
                if (X0 && i >= 0) {
                    tu7Var.h.i3.g1(i + i4, i2);
                }
                tu7Var.h.post(new xt7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof rad) {
        }
    }

    public final void l2(int i) {
        tu7 tu7Var;
        String str;
        tu7 tu7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        su7 su7Var = tu7Var2.h;
        int i2 = 0;
        while (su7Var != null && i2 < su7Var.getChildCount()) {
            View childAt = su7Var.getChildAt(i2);
            if (childAt instanceof yd4) {
                yd4 yd4Var = (yd4) childAt;
                if (yd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    dc7 message = yd4Var.getMessage();
                    float y = childAt.getY() + su7Var.getTranslationY();
                    we4 we4Var = (we4) tu7Var2.d.get(M1(message.k));
                    long E0 = dc7.E0(message.k);
                    Integer num = (Integer) tu7Var2.e.get(M1(message.k));
                    int intValue = num != null ? num.intValue() : message.j1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = su7Var.getPaddingTop();
                    tu7Var = tu7Var2;
                    float height2 = su7Var.getHeight() - Math.max(su7Var.getPaddingBottom(), this.S);
                    if (we4Var == null) {
                        we4Var = K0;
                    }
                    dc7 message2 = yd4Var.getMessage();
                    if (e1(i, message2)) {
                        uu7 uu7Var = (uu7) this.a0.get(I1(i, message2));
                        str = (!yd4Var.b0 || yd4Var.G0 <= yd4Var.H0 || (uu7Var != null && uu7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    xe4 a = koh.a(E0, intValue, j, y, height, paddingTop, height2, new we4(we4Var.a, we4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    tu7Var2 = tu7Var;
                }
            }
            tu7Var = tu7Var2;
            i2++;
            tu7Var2 = tu7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof xad;
        tu7[] tu7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(tu7VarArr[0]);
            return;
        }
        xad xadVar = (xad) tLObject;
        int i = this.currentAccount;
        rv7 e = rv7.e(i);
        e.i = true;
        e.h = xadVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(xadVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(xadVar.selected);
                hashSet2.clear();
                hashSet2.addAll(xadVar.selected);
            }
        }
        h2(false);
        g2(tu7VarArr[0]);
    }

    public final void m2() {
        os1 os1Var;
        if (this.H == null || (os1Var = this.x) == null || this.simpleActionBar == null) {
            return;
        }
        int currentPosition = os1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = nm.V1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = nm.M(48.0f);
        float R0 = (R0() - nm.M(9.0f)) - V1;
        float U0 = U0();
        this.H.setTranslationY(nm.V1(R0, U0, this.I));
        this.x.setTranslationY((U0 - R0) * this.I);
        float V12 = nm.V1(1.0f - (V1 / M), 1.0f, this.I);
        this.H.setAlpha(V12);
        this.H.setVisibility(V12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? nm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        lu7 lu7Var = this.y;
        if (lu7Var != null) {
            lu7Var.setAlpha(f2);
        }
        mva mvaVar = this.W;
        if (mvaVar != null) {
            mvaVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null) {
                gvaVar.setMenuPillAlpha(f2);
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
    public final void n1(TLObject tLObject, tu7 tu7Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        su7 su7Var;
        mu7 mu7Var;
        su7 su7Var2;
        su7 su7Var3;
        ArrayList<y2c> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof qad) {
            rv7.a(this.currentAccount, rv7.p((qad) tLObject));
        }
        boolean z5 = false;
        tu7Var.t = false;
        if (tu7Var.x) {
            tu7Var.x = false;
            y1(i, true);
            return;
        }
        if (tu7Var.B) {
            tu7Var.A |= z;
            y1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(tu7Var);
                return;
            } else {
                y1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !tu7Var.u;
        tu7Var.u = true;
        tu7Var.y = false;
        if (z2 && ((tLObject instanceof tad) || (tLObject instanceof rad))) {
            D0(i);
        }
        int i6 = -1;
        if (tLObject instanceof tad) {
            tad tadVar = (tad) tLObject;
            Long valueOf = (tadVar.flags & 1) != 0 ? Long.valueOf(tadVar.recommendation_id) : null;
            y0(tadVar.users, tadVar.chats);
            i2 = tadVar.items.size();
            ArrayList<y2c> arrayList2 = tadVar.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                y2c y2cVar = arrayList2.get(i8);
                i8++;
                y2c y2cVar2 = y2cVar;
                if (y2cVar2 instanceof a3c) {
                    a3c a3cVar = (a3c) y2cVar2;
                    i7++;
                    w0(tu7Var, Collections.singletonList(a3cVar.message), new we4(valueOf, i7, "preview"));
                    if (q0(tu7Var, a3cVar.message, i6)) {
                        i3++;
                    }
                } else if (y2cVar2 instanceof b3c) {
                    ArrayList<TLRPC.Message> arrayList3 = ((b3c) y2cVar2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        w0(tu7Var, arrayList3, new we4(valueOf, i7, "preview"));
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
                    if (q0(tu7Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<y2c> arrayList4 = arrayList2;
                            if (message4 != message) {
                                q0(tu7Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((y2cVar2 instanceof z2c) && i == 0 && !this.s && !W0(tu7Var)) {
                        tu7Var.a.add(y2cVar2);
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
        } else if (tLObject instanceof rad) {
            rad radVar = (rad) tLObject;
            y0(radVar.users, radVar.chats);
            c3c c3cVar = radVar.read_max_position;
            if (c3cVar != null && d1(c3cVar, tu7Var.J)) {
                tu7Var.J = radVar.read_max_position;
            }
            i2 = radVar.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = radVar.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (q0(tu7Var, message5, -1)) {
                    i3++;
                }
            }
            c3c c3cVar2 = radVar.min_position;
            if (c3cVar2 != null) {
                tu7Var.I = c3cVar2;
            } else if (!radVar.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) h50.g(1, radVar.messages);
                c3c c3cVar3 = new c3c();
                tu7Var.I = c3cVar3;
                c3cVar3.date = message6.date;
                c3cVar3.peer = message6.peer_id;
                c3cVar3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof sad)) {
                tu7Var.w = true;
                tu7Var.A = z;
                if (tu7Var.C) {
                    tu7Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        tu7Var.C = z3;
        if (!tu7Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                tu7Var.v = r1;
                if (i != 0 || i == 1) {
                    Q1(i);
                }
            }
            boolean z7 = true;
            tu7Var.v = z7;
            if (i != 0) {
            }
            Q1(i);
        }
        boolean z8 = z6 & ((tu7Var.w || tu7Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            tu7Var.h.j3.O(false);
        } else {
            i4 = 0;
            g2(tu7Var);
        }
        if (z2 && !tu7Var.w && (su7Var3 = tu7Var.h) != null) {
            su7Var3.B0(i4);
        }
        if (i == 0 && !tu7Var.w && (z2 || z8)) {
            this.i0 = System.currentTimeMillis();
            mk7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).remove("news_for_you_post").apply();
        }
        if (z8 && (su7Var2 = tu7Var.h) != null) {
            su7Var2.getViewTreeObserver().addOnPreDrawListener(new hb(su7Var2, (byte) 6));
            su7Var2.invalidate();
        }
        if (!z2 || (mu7Var = tu7Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            mu7Var.setRefreshing(false);
        }
        if (i == 1 && (su7Var = tu7Var.h) != null) {
            su7Var.post(new hu7(this, tu7Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !W0(tu7Var)) {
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
        su7 su7Var4 = tu7Var.h;
        if (su7Var4 != null) {
            su7Var4.post(new wt7(this, i, (byte) 3));
        }
    }

    public final zu7 o0(int i) {
        if (i < 0) {
            return null;
        }
        zu7[] zu7VarArr = this.y0;
        if (i >= zu7VarArr.length) {
            return null;
        }
        if (zu7VarArr[i] == null) {
            zu7VarArr[i] = new zu7(this.currentAccount, i == 0);
        }
        return zu7VarArr[i];
    }

    public final void o1(tu7 tu7Var, int i, xm7 xm7Var) {
        if (this.h) {
            return;
        }
        tu7Var.D = false;
        tu7Var.E = true;
        if (xm7Var != null) {
            ArrayList arrayList = xm7Var.c;
            ArrayList arrayList2 = xm7Var.b;
            ArrayList arrayList3 = xm7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().o4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().h4(arrayList, true);
            }
            if (i == 0 && this.i0 == 0) {
                this.i0 = xm7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000;
            if (z && !tu7Var.u) {
                tu7Var.A = true;
            }
            if (tu7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    q0(tu7Var, (TLRPC.Message) obj, -1);
                }
                tu7Var.I = xm7Var.d;
                tu7Var.J = xm7Var.e;
                tu7Var.u = true;
                su7 su7Var = tu7Var.h;
                if (su7Var != null) {
                    su7Var.j3.O(false);
                    if (i == 0) {
                        su7 su7Var2 = this.b[0].h;
                        String string = mk7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                        if (su7Var2 != null) {
                            f8f f8fVar = su7Var2.j3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= f8fVar.H.size()) {
                                        break;
                                    }
                                    v6f G = f8fVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof dc7) && string.equals(M1(((dc7) obj2).k))) {
                                            su7Var2.i3.g1(i3, mk7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    tu7Var.h.post(new wt7(this, i, (byte) 4));
                }
                A1(i);
                return;
            }
        }
        if (!tu7Var.u) {
            y1(i, false);
        } else if (tu7Var.G) {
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || !((ActionBarLayout) lr5Var).w()) {
            a1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ex7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ex7.R);
        getNotificationCenter().b(this, ex7.S);
        getNotificationCenter().b(this, ex7.W3);
        this.t0 = getMessagesController().J3();
        getNotificationCenter().b(this, ex7.r);
        w1();
        this.k0 = rv7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new cnd((byte) 23), new vx0(i2, (byte) 3));
        this.i0 = mk7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ue4[] ue4VarArr = this.c0;
            if (i >= ue4VarArr.length) {
                break;
            }
            ue4VarArr[i] = new ue4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        nm.i3(this.d0, 100L);
        String i3 = ve4.i(this.currentAccount);
        if (i3 != null) {
            ve4.e.postRunnable(new ow2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.G0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((wu7) it.next()).b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        nm.r(this.d0);
        ff4 ff4Var = this.e0;
        ff4Var.e &= ff4Var.d;
        ff4Var.b();
        for (ue4 ue4Var : this.c0) {
            ue4Var.a.b(false);
            ue4Var.a();
        }
        sza szaVar = this.Y.c;
        if (szaVar != null) {
            szaVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            sza szaVar2 = ((uu7) it2.next()).c;
            if (szaVar2 != null) {
                szaVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            sza szaVar3 = ((uu7) it3.next()).c;
            if (szaVar3 != null) {
                szaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        xt7 xt7Var = this.V;
        if (xt7Var != null) {
            nm.r(xt7Var);
        }
        getNotificationCenter().n(this, ex7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.R);
        getNotificationCenter().n(this, ex7.S);
        getNotificationCenter().n(this, ex7.W3);
        getNotificationCenter().n(this, ex7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (tu7 tu7Var : this.b) {
            hu7 hu7Var = tu7Var.K;
            if (hu7Var != null) {
                nm.r(hu7Var);
                tu7Var.K.run();
            }
            tu7Var.h = null;
            tu7Var.i = null;
            tu7Var.j = null;
            tu7Var.k = null;
            tu7Var.l = null;
            tu7Var.m = null;
            tu7Var.n = null;
            tu7Var.o = null;
            tu7Var.p = null;
            tu7Var.q = null;
            tu7Var.r = null;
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
        os1 os1Var;
        super.onResume();
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || !((ActionBarLayout) lr5Var).w()) {
            a1();
        }
        C0();
        if (!this.g0 || (os1Var = this.x) == null) {
            return;
        }
        A1(os1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            a75 a75Var = this.a;
            if (a75Var != null) {
                a75Var.a(getThemedColor(yle.X5));
            }
            nm3 nm3Var = this.H;
            if (nm3Var != null) {
                nm3Var.updateColors();
            }
            getThemedColor(yle.h6);
            for (int i = 0; i < 2; i++) {
                tu7 tu7Var = this.b[i];
                int i2 = yle.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = tu7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = tu7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = tu7Var.m;
                if (linearLayout != null) {
                    int M = nm.M(19.0f);
                    int themedColor2 = getThemedColor(yle.xi);
                    int q1 = yle.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(yle.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
        ub ubVar = this.I0;
        if (ubVar == null || ubVar.getVisibility() != 0) {
            return;
        }
        ub ubVar2 = this.I0;
        if (z) {
            f = 1.0f - f;
        }
        ubVar2.setAlpha(f);
    }

    public final /* synthetic */ zd4 p1(Context context, boolean z) {
        return new zd4(this.resourceProvider, context, !z);
    }

    public final boolean q0(tu7 tu7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = dc7.E0(message) + ":" + message.id;
            HashSet hashSet = tu7Var.b;
            ArrayList arrayList = tu7Var.a;
            if (hashSet.add(str)) {
                dc7 dc7Var = new dc7(this.currentAccount, message, false, false);
                if (tu7Var == this.b[2]) {
                    dc7Var.a6(this.U, true);
                }
                HashMap hashMap = tu7Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = dc7.E0(dc7Var.k);
                    long j = dc7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = tu7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof dc7) {
                            dc7 dc7Var2 = (dc7) obj;
                            TLRPC.Message message2 = dc7Var2.k;
                            if (message2.grouped_id == j && dc7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(dc7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = zt6.t(dc7Var2);
                                }
                                arrayList2.add(dc7Var);
                                Collections.sort(arrayList2, new il7((byte) 5));
                                if (!TextUtils.isEmpty(dc7Var2.k.message) || TextUtils.isEmpty(dc7Var.k.message)) {
                                    dc7Var = dc7Var2;
                                } else {
                                    identityHashMap.remove(dc7Var2);
                                    arrayList.set(i2, dc7Var);
                                }
                                identityHashMap.put(dc7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(dc7Var);
                    return true;
                }
                arrayList.add(i, dc7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, hxd hxdVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (mob.d(psb.b, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(hxdVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = hxdVar.category_ids;
            xad f = rv7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                rv7.e(i).r(i);
            }
            this.s = true;
            tu7[] tu7VarArr = this.b;
            for (int size = tu7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (tu7VarArr[0].a.get(size) instanceof z2c) {
                    tu7VarArr[0].a.remove(size);
                }
            }
            g2(tu7VarArr[0]);
            o41 Q = v41.b0(this).Q(R.raw.contact_check, 36, fj6.M0(2131747833, null));
            t31 t31Var = Q.e;
            Q.l = true;
            t31Var.pillStyle = true;
            t31Var.f();
            if (t31Var instanceof v31) {
                int themedColor = getThemedColor(yle.qj);
                ((v31) t31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            mob.w(null, 2131747834, v41.b0(this), null);
        }
        h2(true);
    }

    @Override // x2g
    public final void r(b4g b4gVar) {
        int i = b4gVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void r1() {
        nk5.V0(getParentActivity(), this, this.resourceProvider, null);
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
        if (!mk7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            mk7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        rv7 e = rv7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        rv7.l(this.currentAccount, new yt7(this, b));
    }

    public final void s1(h16 h16Var, yu7 yu7Var) {
        h16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            trc trcVar = yu7Var.b;
            v41 b0 = v41.b0(this);
            ule uleVar = this.resourceProvider;
            xt7 xt7Var = new xt7(this, (byte) 6);
            gu7 gu7Var = new gu7(this, yu7Var, (byte) 3);
            int i2 = ml9.u1;
            if (parentActivity == null) {
                return;
            }
            y4e y4eVar = new y4e();
            byte[] bArr = trcVar.random_id;
            y4eVar.random_id = bArr;
            y4eVar.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(y4eVar, new e95(parentActivity, uleVar, 0L, bArr, gu7Var, b0, xt7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            rv7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!mk7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            mk7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        rv7 e = rv7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            rv7.k(this.currentAccount, new yt7(this, b));
        } else {
            nm.i3(new xt7(this, (byte) 4), 420L);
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
        HashSet g = rv7.g(this.currentAccount);
        if (g == null) {
            g = rv7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(fw7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        pu7 pu7Var = this.b0[i];
        su7 su7Var = this.b[i].h;
        if (pu7Var == null || su7Var == null || (m = su7Var.i3.m(pu7Var.e)) == null) {
            return;
        }
        boolean z = pu7Var.h;
        uu7 uu7Var = this.Y;
        if (z) {
            float Z02 = Z0(m, -1.0f);
            float f = pu7Var.i - (pu7Var.j * Z02);
            float f2 = pu7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (uu7Var.a - f2) / (1.0f - f2)));
            float f3 = pu7Var.n;
            float f4 = 1.0f - max;
            Z0 = f3 - (Math.max(0.0f, f3 - pu7Var.l) * f4);
            float f5 = pu7Var.o;
            float max2 = (Math.max(0.0f, pu7Var.m - f5) * f4) + f5;
            if (f + Z02 > max2) {
                f = max2 - Z02;
            }
            if (f >= Z0) {
                Z0 = f;
            }
        } else {
            if (!pu7Var.d) {
                pu7Var.b = Math.round(r2) - ((pu7Var.f + pu7Var.g) - (Z0(m, uu7Var.b) / 2.0f));
                pu7Var.d = true;
            }
            Z0 = ((pu7Var.f + pu7Var.g) - (Z0(m, -1.0f) / 2.0f)) + pu7Var.b;
        }
        pu7Var.a = Z0;
        pu7Var.c = true;
        su7Var.i3.g1(pu7Var.e, Math.round(Z0) - su7Var.getPaddingTop());
    }

    public final void u1(String str) {
        if (str.equals(fw7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            wwh.b(this, ne4.S, fw7.l(this.currentAccount), new HashSet(hashSet), null, new yt7(this, (byte) 6));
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
        for (tu7 tu7Var : this.b) {
            if (tu7Var.h != null) {
                for (int i = 0; i < tu7Var.h.getChildCount(); i++) {
                    View childAt = tu7Var.h.getChildAt(i);
                    if (childAt instanceof yd4) {
                        ((yd4) childAt).D(true);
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
        if (this.h || mk7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        mk7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.Y0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.g3(1, -1, 100, z2, null);
    }

    public final void x0(ye4 ye4Var, boolean z, String str) {
        this.e0.a(ye4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        ve4.c(this.currentAccount, ye4Var, str);
    }

    public final void x1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new bxd(), new bu7(this, (byte) 0)), this.classGuid);
    }

    @Override // xq6
    public final void y() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            os1 os1Var = this.x;
            currentPosition = os1Var != null ? os1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            tu7[] tu7VarArr = this.b;
            if (tu7VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && tu7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().s1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int i, boolean z) {
        zwd zwdVar;
        mu7 mu7Var;
        tu7 tu7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (tu7Var.t) {
            tu7Var.x |= z;
            return;
        }
        if (z || !tu7Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !tu7Var.u)) {
                    return;
                }
            }
            String str = this.U;
            tu7Var.y = z;
            tu7Var.z = z;
            if (z) {
                tu7Var.f.clear();
                tu7Var.H = false;
                if (i == 0 || i == 1) {
                    j2(i, true);
                }
            }
            if (z && (mu7Var = tu7Var.j) != null) {
                mu7Var.setRefreshing(true);
            }
            tu7Var.t = true;
            tu7Var.B = false;
            tu7Var.w = false;
            g2(tu7Var);
            if (z) {
                P1(i);
            }
            boolean z2 = i == 0 && tu7Var.A;
            if (i == 0 || i == 2) {
                zwd zwdVar2 = new zwd();
                zwdVar2.limit = 30;
                if (i == 2) {
                    zwdVar2.query = str;
                }
                zwdVar2.refresh = z2;
                tu7Var.A = false;
                zwdVar = zwdVar2;
            } else {
                ywd ywdVar = new ywd();
                ywdVar.limit = 30;
                ywdVar.offset_position = z ? null : tu7Var.I;
                zwdVar = ywdVar;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(zwdVar, new dg1(this, tu7Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        tu7 tu7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            wu7 wu7Var = (wu7) ((Map.Entry) it.next()).getValue();
            if (wu7Var.c == i) {
                ArrayList arrayList = tu7Var.a;
                dc7 dc7Var = wu7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == dc7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(wu7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(tu7 tu7Var) {
        su7 su7Var;
        int i;
        int i2;
        if (this.h || (su7Var = tu7Var.h) == null) {
            return;
        }
        int K02 = su7Var.i3.K0();
        int M0 = tu7Var.h.i3.M0();
        if (K02 >= 0) {
            TLRPC.Message message = null;
            while (K02 <= M0) {
                v6f G = tu7Var.h.j3.G(K02);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof dc7) {
                        TLRPC.Message message2 = ((dc7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K02++;
            }
            if (message != null) {
                c3c c3cVar = new c3c();
                c3cVar.date = message.date;
                c3cVar.peer = message.peer_id;
                c3cVar.id = message.id;
                if (d1(c3cVar, tu7Var.J)) {
                    tu7Var.J = c3cVar;
                    cn7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new kh7(messagesStorage, tu7Var.I, tu7Var.J, (byte) 10));
                    byte b = 1;
                    j2(1, true);
                    hu7 hu7Var = tu7Var.K;
                    if (hu7Var != null) {
                        nm.r(hu7Var);
                    }
                    hu7 hu7Var2 = new hu7(this, tu7Var, b);
                    tu7Var.K = hu7Var2;
                    nm.i3(hu7Var2, 500L);
                }
            }
        }
    }

    @Override // x2g
    public final void z() {
    }
}
