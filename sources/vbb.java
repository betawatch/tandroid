// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vbb extends e implements qv7 {
    public boolean A0;
    public boolean B0;
    public ibb C0;
    public xfb D0;
    public hbb E;
    public int E0;
    public hbb F;
    public final dua F0;
    public hbb G;
    public s9d G0;
    public rbb H;
    public PorterDuffColorFilter H0;
    public hbb I;
    public int I0;
    public hbb J;
    public hbb K;
    public hbb L;
    public hbb M;
    public hbb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public vab T;
    public qb6 U;
    public final ir V;
    public jb9 W;
    public abb X;
    public wab Y;
    public ubb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public hbb d;
    public final boolean d0;
    public hbb e;
    public final boolean e0;
    public qbb f;
    public long f0;
    public long g0;
    public hbb h;
    public final de[] h0;
    public tab i0;
    public fi1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public hbb n;
    public on0 n0;
    public final boolean o0;
    public dq6 p0;
    public FrameLayout q0;
    public hbb r;
    public s55[] r0;
    public hbb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public hbb w;
    public final ArrayList w0;
    public hbb x;
    public final ArrayList x0;
    public hbb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public vbb(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new ir(50);
        this.h0 = new de[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new dua((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e f0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = oj7.s1(ilc.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new up0(-chat.id) : new vbb(bundle);
    }

    public static am1 g0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new am1(jSONObject);
        }
        if (i == 1) {
            return new ss3(jSONObject);
        }
        if (i == 2) {
            yza yzaVar = new yza(jSONObject);
            int length = ((zl1) yzaVar.d.get(0)).a.length;
            int size = yzaVar.d.size();
            yzaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = yzaVar.l;
                if (i2 >= length) {
                    yzaVar.m = new yt4(jArr);
                    return yzaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = yzaVar.l;
                    jArr2[i2] = jArr2[i2] + ((zl1) yzaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            c0b c0bVar = new c0b(jSONObject);
            if (z) {
                long[] jArr3 = new long[c0bVar.d.size()];
                int[] iArr = new int[c0bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < c0bVar.d.size(); i4++) {
                    int length2 = c0bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((zl1) c0bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < c0bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > c0bVar.a.length / 2.0f) {
                        arrayList.add((zl1) c0bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    c0bVar.d.remove((zl1) obj);
                }
            }
            int length3 = ((zl1) c0bVar.d.get(0)).a.length;
            int size3 = c0bVar.d.size();
            c0bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = c0bVar.l;
                if (i8 >= length3) {
                    new yt4(jArr4);
                    return c0bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = c0bVar.l;
                    jArr5[i8] = jArr5[i8] + ((zl1) c0bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static hbb h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        hbb hbbVar = new hbb(str, i);
        hbbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                hbbVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                hbbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    hbbVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    hbbVar.e = new c0b(g0, j);
                    hbbVar.c = j;
                    return hbbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            hbbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return hbbVar;
    }

    public static void o0(hbb hbbVar, ArrayList arrayList, jzb jzbVar) {
        am1 am1Var;
        if (hbbVar == null || (am1Var = hbbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = am1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            zl1 zl1Var = (zl1) obj;
            int i2 = zl1Var.g;
            if (i2 >= 0) {
                if (!gyb.d1(i2)) {
                    gyb.y1(zl1Var.g, gyb.I == gyb.J ? zl1Var.i : zl1Var.h, false);
                    gyb.Zl[zl1Var.g] = zl1Var.h;
                }
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, zl1Var.g));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.j7));
        hashSet.add(Integer.valueOf(gyb.p6));
        hashSet.add(Integer.valueOf(gyb.o6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.ak));
        hashSet.add(Integer.valueOf(gyb.r6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.b5));
        hashSet.add(Integer.valueOf(gyb.Mj));
        hashSet.add(Integer.valueOf(gyb.Lj));
        hashSet.add(Integer.valueOf(gyb.Kj));
        hashSet.add(Integer.valueOf(gyb.Jj));
        hashSet.add(Integer.valueOf(gyb.Ij));
        hashSet.add(Integer.valueOf(gyb.Hj));
        hashSet.add(Integer.valueOf(gyb.d5));
        hashSet.add(Integer.valueOf(gyb.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        int i2;
        boolean z;
        vbb vbbVar = this;
        byte b = 1;
        vbbVar.setHasOwnBackground(true);
        vbbVar.a0 = new wg0((cyb) null);
        oj7 s1 = oj7.s1(vbbVar.currentAccount);
        long j = vbbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = oj7.s1(vbbVar.currentAccount).N0(j);
        boolean z2 = N0 != null && N0.can_view_stats;
        boolean R = bf2.R(M0);
        boolean z3 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z2) {
            arrayList.add(s55.c(context, vbbVar.resourceProvider, r55.K, 2131744452));
        }
        arrayList.add(s55.c(context, vbbVar.resourceProvider, r55.Q, 2131753150));
        if (z3) {
            arrayList.add(s55.c(context, vbbVar.resourceProvider, r55.R, 2131748118));
        }
        vbbVar.r0 = (s55[]) arrayList.toArray(new s55[0]);
        dq6 dq6Var = new dq6(context, vbbVar.resourceProvider);
        vbbVar.p0 = dq6Var;
        dq6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        vbbVar.p0.setMaxWidth(bm.M(344.0f));
        vbbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        vbbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20(b));
        vbbVar.q0.addView(vbbVar.p0, l3f.e(-1, 72, 81));
        vbbVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            s55[] s55VarArr = vbbVar.r0;
            if (i3 >= s55VarArr.length) {
                break;
            }
            s55 s55Var = s55VarArr[i3];
            s55Var.setOnClickListener(new w0(vbbVar, i3, (byte) 28));
            vbbVar.p0.addView(vbbVar.r0[i3]);
            vbbVar.p0.j(s55Var, true, false);
            i3++;
        }
        vbbVar.i0 = new tab(vbbVar, vbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            fi1 fi1Var = new fi1(vbbVar, -j, vbbVar.getResourceProvider());
            vbbVar.j0 = fi1Var;
            fi1Var.G.setCaptureSectionsDecoratorAllowed(true);
            vbbVar.glassEngine.b(vbbVar.j0.G);
        }
        if (z3) {
            Activity parentActivity = vbbVar.getParentActivity();
            int i4 = vbbVar.currentAccount;
            long j2 = -j;
            cyb resourceProvider = vbbVar.getResourceProvider();
            frameLayout = frameLayout3;
            o45 o45Var = vbbVar.glassEngine;
            if (bf2.V(M0) && N0.can_view_revenue) {
                i2 = -1;
                z = true;
            } else {
                i2 = -1;
                z = false;
            }
            i = i2;
            vk1 vk1Var = new vk1(parentActivity, vbbVar, i4, j2, resourceProvider, o45Var, z, N0.can_view_stars_revenue);
            vbbVar = vbbVar;
            vbbVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z4 = z2;
        FrameLayout frameLayout4 = frameLayout;
        vbbVar.i0.setAdapter(new uab(vbbVar, z4, R, z3, frameLayout4));
        boolean z5 = vbbVar.o0;
        boolean z6 = R && !z5;
        vbbVar.c = z6;
        if (z6) {
            if (vbbVar.d0) {
                vbbVar.i0.setPosition(z4 ? 1 : 0);
            } else if (vbbVar.e0) {
                vbbVar.i0.setPosition(((z5 || !R) ? 0 : 1) + (z4 ? 1 : 0));
            }
        }
        vbbVar.q0(vbbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(vbbVar.getParentActivity());
        frameLayout5.addView(vbbVar.i0, l3f.g());
        View view = new View(context);
        vbbVar.l0 = view;
        frameLayout5.addView(view, l3f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        vbbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(vbbVar.m0, l3f.g());
        frameLayout5.addView(vbbVar.simpleActionBar);
        if (vbbVar.c) {
            vbbVar.setBulletinDelegate(new zz((byte) 13));
            vbbVar.q0.setBackground(vbbVar.getBaseSimpleGlass().d(vbbVar.q0));
            frameLayout5.addView(vbbVar.q0, l3f.e(i, -2, 80));
        }
        vbbVar.fragmentView = frameLayout5;
        vab vabVar = new vab(vbbVar, context);
        vbbVar.T = vabVar;
        vabVar.setCaptureSectionsDecoratorAllowed(true);
        vbbVar.T.setSections(true);
        vbbVar.T.setClipToPadding(false);
        vbbVar.glassEngine.b(vbbVar.T);
        vbbVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        vbbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        jb9 jb9Var = new jb9(context);
        vbbVar.W = jb9Var;
        jb9Var.setAutoRepeat(true);
        vbbVar.W.f(R.raw.statistic_preload, uv7.E1, uv7.E1, null);
        vbbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = gyb.xj;
        izb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ki6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = gyb.yj;
        izb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ki6.M0(2131748494, null));
        textView2.setGravity(1);
        vbbVar.b0.addView(vbbVar.W, l3f.t(uv7.E1, uv7.E1, 1, 0, 0, 0, 20));
        vbbVar.b0.addView(textView, l3f.t(-2, -2, 1, 0, 0, 0, 10));
        vbbVar.b0.addView(textView2, l3f.r(-2, -2, 1));
        frameLayout4.addView(vbbVar.b0, l3f.d(uv7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        abb abbVar = vbbVar.X;
        if (abbVar == null) {
            abbVar = new abb(vbbVar);
            vbbVar.X = abbVar;
        }
        vbbVar.T.setAdapter(abbVar);
        qb6 qb6Var = new qb6();
        vbbVar.U = qb6Var;
        vbbVar.T.setLayoutManager(qb6Var);
        vbbVar.Y = new wab();
        vbbVar.T.setItemAnimator(null);
        byte b2 = 2;
        vbbVar.T.k(new r8b(vbbVar, b2));
        byte b3 = 16;
        vbbVar.T.setOnItemClickListener(new jc9(vbbVar, b3));
        vbbVar.T.setOnItemLongClickListener(new sab(vbbVar));
        frameLayout4.addView(vbbVar.T);
        vbbVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = vbbVar.getMessagesController().M0(Long.valueOf(j));
        vbbVar.S.setChatAvatar(M02);
        vbbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        vbbVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        vbbVar.simpleActionBar.setActionBarMenuOnItemClick(new rw8(vbbVar, b3));
        vbbVar.S.i(gyb.v0(null, i5, false), gyb.v0(null, i6, false));
        boolean z7 = vbbVar.B0;
        dua duaVar = vbbVar.F0;
        if (z7) {
            vbbVar.b0.setAlpha(0.0f);
            bm.g3(duaVar, 500L);
            vbbVar.b0.setVisibility(0);
            vbbVar.T.setVisibility(8);
        } else {
            bm.r(duaVar);
            vbbVar.b0.setVisibility(8);
            vbbVar.T.setVisibility(0);
        }
        rm0 c = vbbVar.getBaseSimpleGlass().c.c(vbbVar.p0, u4e.g(vbbVar.resourceProvider), false);
        ft8.s(c, bm.M(28.0f), 7.666f);
        vbbVar.p0.setBackground(c);
        vbbVar.glassEngine.c(vbbVar.i0);
        oh0 baseSimpleGlass = vbbVar.getBaseSimpleGlass();
        tab tabVar = vbbVar.i0;
        eva evaVar = vbbVar.simpleActionBar;
        cyb cybVar = vbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = tabVar;
        baseSimpleGlass.a.c(tabVar);
        baseSimpleGlass.l(frameLayout5, evaVar, cybVar);
        vbbVar.n0 = new on0(0, new sab(vbbVar), f73.h, 380L, false);
        vk1 vk1Var2 = vbbVar.k0;
        if (vk1Var2 != null) {
            oh0 baseSimpleGlass2 = vbbVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(u4e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = vbbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            vbbVar.m0.addView(transactionTabs, layoutParams);
            vbbVar.k0.setTabsPinnedChangedListener(new g8b((Object) vbbVar, (byte) 3));
            vbbVar.n0.a(vbbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(vbbVar, (byte) 9));
        vbbVar.getBaseSimpleGlass().p = new gk3(vbbVar, frameLayout5, new fe(frameLayout5, b2), b);
        vbbVar.getBaseSimpleGlass().o = null;
        vbbVar.simpleActionBar.setBackground(null);
        vbbVar.l0.setBackground(vbbVar.getBaseSimpleGlass().b(vbbVar.l0));
        bm.E2(vbbVar.S.e);
        frameLayout5.addView(vbbVar.S.e, l3f.e(42, 42, 53));
        vbbVar.e0();
        vbbVar.fragmentView.setBackgroundColor(vbbVar.getThemedColor(gyb.U6));
        vbbVar.C0 = new ibb(vbbVar.X, vbbVar.U);
        return vbbVar.fragmentView;
    }

    public final void d0() {
        ubb ubbVar = this.Z;
        if (ubbVar != null) {
            ubbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof gbb) {
                ((gbb) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == uv7.C5) {
            if (((xfb) objArr[0]) == this.D0) {
                n0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == uv7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) ds1.p(2, fragmentStack) : null;
                if (eVar instanceof fb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) ds1.p(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        ho0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) ds1.p(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof gw1) {
                    ho0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != uv7.C) {
            if (i == uv7.V) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    m0();
                    return;
                }
                return;
            }
            return;
        }
        if (((Integer) objArr[10]).intValue() == this.classGuid) {
            ArrayList arrayList2 = (ArrayList) objArr[2];
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i4 = 0;
            while (true) {
                arrayList = this.v0;
                if (i4 >= size) {
                    break;
                }
                db7 db7Var = (db7) arrayList2.get(i4);
                int i5 = this.t0.get(db7Var.f1(), -1);
                if (i5 >= 0 && ((sbb) arrayList.get(i5)).b() == db7Var.f1()) {
                    if (db7Var.Z) {
                        arrayList3.add((sbb) arrayList.get(i5));
                    } else {
                        ((sbb) arrayList.get(i5)).b = db7Var;
                    }
                }
                i4++;
            }
            arrayList.removeAll(arrayList3);
            ArrayList arrayList4 = this.w0;
            arrayList4.clear();
            int size2 = arrayList.size();
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                sbb sbbVar = (sbb) arrayList.get(i3);
                if (sbbVar.b == null) {
                    this.s0 = sbbVar.b();
                    break;
                } else {
                    arrayList4.add(sbbVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                l0();
            }
            s0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    public final void e0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            u0();
        }
        int M2 = this.c ? bm.M(72.0f) : 0;
        bm.y3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        vab vabVar = this.T;
        if (vabVar != null) {
            xw5 xw5Var = this.mSystemInsets;
            oh0.i(vabVar, xw5Var.b, xw5Var.d, currentActionBarHeight, M2);
        }
        fi1 fi1Var = this.j0;
        if (fi1Var != null) {
            gg9 gg9Var = fi1Var.G;
            xw5 xw5Var2 = this.mSystemInsets;
            oh0.i(gg9Var, xw5Var2.b, xw5Var2.d, currentActionBarHeight, M2);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            xw5 xw5Var3 = this.mSystemInsets;
            int i = xw5Var3.b;
            int i2 = xw5Var3.d;
            vk1Var.U0 = i;
            vk1Var.V0 = i2;
            vk1Var.W0 = M2;
            int z = o40.z(48.0f, i, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i2, -bm.M(8.0f));
            akc akcVar = vk1Var.X0;
            bm.y3(akcVar, 0, z, 0, z2);
            akcVar.setPadding(akcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, akcVar.getPaddingRight(), (i2 + M2) - z2);
            vk1Var.A(-z, -z2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new kzb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.d5));
        if (this.c0) {
            while (i < 6) {
                o0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                o0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(hbb[] hbbVarArr) {
        abb abbVar = this.X;
        if (abbVar != null) {
            abbVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        bm.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new c19((Object) this, (byte) 29));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (hbb hbbVar : hbbVarArr) {
            if (hbbVar != null && hbbVar.d == null && hbbVar.f != null) {
                hbbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new eq1(this, hbbVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(gyb.v0(null, gyb.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tab tabVar;
        if (motionEvent != null && this.k0 != null && (tabVar = this.i0) != null) {
            View currentView = tabVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        tab tabVar2 = this.i0;
        if (tabVar2 == null || (tabVar2.b == 0 && tabVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new db7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new pab(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void k0(TLObject tLObject) {
        final vbb vbbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final hbb[] hbbVarArr = {h0(tL_broadcastStats.iv_interactions_graph, ki6.M0(2131748994, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, ki6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, ki6.M0(2131743590, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, ki6.M0(2131743085, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, ki6.M0(2131749096, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, ki6.M0(2131743084, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, ki6.M0(2131747985, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, ki6.M0(2131748759, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, ki6.M0(2131747562, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, ki6.M0(2131746027, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, ki6.M0(2131744216, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, ki6.M0(2131744061, "StoryReactionsByEmotionChartTitle"), 2, false)};
            hbb hbbVar = hbbVarArr[2];
            if (hbbVar != null) {
                hbbVar.n = true;
            }
            qbb qbbVar = new qbb();
            cia a = qbb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            qbbVar.o = ki6.M0(2131746020, "ReactionsPerPost");
            qbbVar.p = (String) a.b;
            qbbVar.q = (String) a.e;
            qbbVar.r = ((Boolean) a.c).booleanValue();
            qbbVar.s = ((Boolean) a.d).booleanValue();
            cia a2 = qbb.a(tL_broadcastStats.reactions_per_story);
            qbbVar.t = ki6.M0(2131746019, "ReactionsPerStory");
            qbbVar.u = (String) a2.b;
            qbbVar.v = (String) a2.e;
            qbbVar.w = ((Boolean) a2.c).booleanValue();
            qbbVar.x = ((Boolean) a2.d).booleanValue();
            cia a3 = qbb.a(tL_broadcastStats.views_per_story);
            qbbVar.y = ki6.M0(2131743082, "ViewsPerStory");
            qbbVar.z = (String) a3.b;
            qbbVar.A = (String) a3.e;
            qbbVar.B = ((Boolean) a3.c).booleanValue();
            qbbVar.C = ((Boolean) a3.d).booleanValue();
            cia a4 = qbb.a(tL_broadcastStats.shares_per_story);
            qbbVar.D = ki6.M0(2131745031, "SharesPerStory");
            qbbVar.E = (String) a4.b;
            qbbVar.F = (String) a4.e;
            qbbVar.G = ((Boolean) a4.c).booleanValue();
            qbbVar.H = ((Boolean) a4.d).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            qbbVar.a = ki6.M0(2131750564, "FollowersChartTitle");
            qbbVar.b = bm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                qbbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    qbbVar.c = ((i2 > 0 ? str2 : "") + bm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    qbbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + bm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            qbbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            qbbVar.i = ki6.M0(2131745032, "SharesPerPost");
            qbbVar.j = bm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                qbbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    qbbVar.k = ((i4 > 0 ? str2 : "") + bm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    qbbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + bm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            qbbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            qbbVar.e = ki6.M0(2131743083, "ViewsPerPost");
            qbbVar.f = bm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                qbbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    qbbVar.g = ((i6 > 0 ? str2 : "") + bm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    qbbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + bm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            qbbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            qbbVar.m = ki6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                qbbVar.n = ds1.q(i8, "%");
            } else {
                qbbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            vbbVar = this;
            vbbVar.f = qbbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            vbbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            vbbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = vbbVar.v0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TL_stats.PostInteractionCounters> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                TL_stats.PostInteractionCounters postInteractionCounters = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<TL_stats.PostInteractionCounters> arrayList6 = arrayList5;
                TL_stats.PostInteractionCounters postInteractionCounters2 = postInteractionCounters;
                int i13 = size;
                sbb sbbVar = new sbb();
                sbbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(sbbVar);
                    str3 = str4;
                    vbbVar.t0.put(sbbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(sbbVar.b()));
                    vbbVar.x0.add(sbbVar);
                    vbbVar.u0.put(sbbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            bm.f3(new pab(vbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((sbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                cm7 messagesStorage = vbbVar.getMessagesStorage();
                long j = -vbbVar.b;
                int i14 = vbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new ok7(messagesStorage, c3c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            bm.f3(new Runnable(vbbVar) { // from class: qab
                public final /* synthetic */ vbb b;

                {
                    this.b = vbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    hbb[] hbbVarArr2 = hbbVarArr;
                    vbb vbbVar2 = this.b;
                    vbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            vbbVar2.r = hbbVarArr2[0];
                            vbbVar2.h = hbbVarArr2[1];
                            vbbVar2.e = hbbVarArr2[2];
                            vbbVar2.n = hbbVarArr2[3];
                            vbbVar2.d = hbbVarArr2[4];
                            vbbVar2.s = hbbVarArr2[5];
                            vbbVar2.w = hbbVarArr2[6];
                            vbbVar2.x = hbbVarArr2[7];
                            vbbVar2.y = hbbVarArr2[8];
                            vbbVar2.E = hbbVarArr2[9];
                            vbbVar2.F = hbbVarArr2[10];
                            vbbVar2.G = hbbVarArr2[11];
                            vbbVar2.i0(hbbVarArr2);
                            break;
                        default:
                            vbbVar2.d = hbbVarArr2[0];
                            vbbVar2.I = hbbVarArr2[1];
                            vbbVar2.J = hbbVarArr2[2];
                            vbbVar2.K = hbbVarArr2[3];
                            vbbVar2.L = hbbVarArr2[4];
                            vbbVar2.M = hbbVarArr2[5];
                            vbbVar2.e = hbbVarArr2[6];
                            vbbVar2.N = hbbVarArr2[7];
                            vbbVar2.i0(hbbVarArr2);
                            break;
                    }
                }
            });
        } else {
            vbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            hbb h0 = h0(tL_megagroupStats.growth_graph, ki6.M0(2131749096, "GrowthChartTitle"), r10, r10);
            hbb h02 = h0(tL_megagroupStats.members_graph, ki6.M0(2131749148, "GroupMembersChartTitle"), r10, r10);
            hbb h03 = h0(tL_megagroupStats.new_members_by_source_graph, ki6.M0(2131747982, "NewMembersBySourceChartTitle"), 2, r10);
            hbb h04 = h0(tL_megagroupStats.languages_graph, ki6.M0(2131748336, "MembersLanguageChartTitle"), 4, true);
            hbb h05 = h0(tL_megagroupStats.messages_graph, ki6.M0(2131748173, "MessagesChartTitle"), 2, r10);
            hbb h06 = h0(tL_megagroupStats.actions_graph, ki6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            hbb h07 = h0(tL_megagroupStats.top_hours_graph, ki6.M0(2131743590, str), r10, r10);
            hbb h08 = h0(tL_megagroupStats.weekdays_graph, ki6.M0(2131743591, "TopDaysOfWeekChartTitle"), 4, r10);
            final hbb[] hbbVarArr2 = new hbb[8];
            hbbVarArr2[r10] = h0;
            hbbVarArr2[1] = h02;
            hbbVarArr2[2] = h03;
            hbbVarArr2[3] = h04;
            hbbVarArr2[4] = h05;
            hbbVarArr2[5] = h06;
            hbbVarArr2[6] = h07;
            hbbVarArr2[7] = h08;
            hbb hbbVar2 = hbbVarArr2[6];
            if (hbbVar2 != null) {
                hbbVar2.n = true;
            }
            hbb hbbVar3 = hbbVarArr2[7];
            if (hbbVar3 != null) {
                hbbVar3.o = true;
            }
            rbb rbbVar = new rbb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            rbbVar.a = ki6.M0(2131748335, "MembersOverviewTitle");
            rbbVar.b = bm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                rbbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    rbbVar.c = ((i15 > 0 ? str2 : "") + bm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    rbbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + bm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            rbbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            rbbVar.i = ki6.M0(2131743087, "ViewingMembers");
            rbbVar.j = bm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                rbbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                rbbVar.k = (i17 > 0 ? str2 : "") + bm.p0(i17, 0);
            }
            rbbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            rbbVar.m = ki6.M0(2131746711, "PostingMembers");
            rbbVar.n = bm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                rbbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                rbbVar.o = (i18 > 0 ? str2 : "") + bm.p0(i18, 0);
            }
            rbbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            rbbVar.e = ki6.M0(2131748164, "MessagesOverview");
            rbbVar.f = bm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                rbbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                rbbVar.g = (i19 > 0 ? str2 : "") + bm.p0(i19, 0);
            }
            rbbVar.h = i19 >= 0;
            vbbVar.H = rbbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            vbbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            vbbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = vbbVar.O;
                    arrayList2 = vbbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    obb obbVar = new obb();
                    obbVar.a = obb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(ki6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.a0("CharactersPerMessage", null, 2131752213, ki6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    obbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(obbVar);
                    }
                    arrayList.add(obbVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = tL_megagroupStats.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < tL_megagroupStats.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = tL_megagroupStats.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = tL_megagroupStats.users;
                    obb obbVar2 = new obb();
                    obbVar2.a = obb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(ki6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ki6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ki6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obbVar2.b = sb2.toString();
                    vbbVar.R.add(obbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    obb obbVar3 = new obb();
                    obbVar3.a = obb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obbVar3.b = ki6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obbVar3.b = "";
                    }
                    vbbVar.Q.add(obbVar3);
                }
            }
            final byte b2 = 1;
            bm.f3(new Runnable(vbbVar) { // from class: qab
                public final /* synthetic */ vbb b;

                {
                    this.b = vbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    hbb[] hbbVarArr22 = hbbVarArr2;
                    vbb vbbVar2 = this.b;
                    vbbVar2.getClass();
                    switch (b22) {
                        case 0:
                            vbbVar2.r = hbbVarArr22[0];
                            vbbVar2.h = hbbVarArr22[1];
                            vbbVar2.e = hbbVarArr22[2];
                            vbbVar2.n = hbbVarArr22[3];
                            vbbVar2.d = hbbVarArr22[4];
                            vbbVar2.s = hbbVarArr22[5];
                            vbbVar2.w = hbbVarArr22[6];
                            vbbVar2.x = hbbVarArr22[7];
                            vbbVar2.y = hbbVarArr22[8];
                            vbbVar2.E = hbbVarArr22[9];
                            vbbVar2.F = hbbVarArr22[10];
                            vbbVar2.G = hbbVarArr22[11];
                            vbbVar2.i0(hbbVarArr22);
                            break;
                        default:
                            vbbVar2.d = hbbVarArr22[0];
                            vbbVar2.I = hbbVarArr22[1];
                            vbbVar2.J = hbbVarArr22[2];
                            vbbVar2.K = hbbVarArr22[3];
                            vbbVar2.L = hbbVarArr22[4];
                            vbbVar2.M = hbbVarArr22[5];
                            vbbVar2.e = hbbVarArr22[6];
                            vbbVar2.N = hbbVarArr22[7];
                            vbbVar2.i0(hbbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void l0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((sbb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((sbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = oj7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new oab(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = oj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = oj7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new oab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void n0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            sbb sbbVar = (sbb) obj;
            db7 f = this.D0.f(sbbVar.b());
            if (f != null) {
                sbbVar.b = f;
                arrayList.add(sbbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        s9d s9dVar = this.G0;
        if (s9dVar != null) {
            s9dVar.a();
            this.G0 = null;
        }
        uv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        s9d s9dVar2 = new s9d(notificationCenter, this);
        s9dVar2.b(uv7.C);
        s9dVar2.b(uv7.V);
        s9dVar2.b(uv7.Y2);
        s9dVar2.b(uv7.C5);
        this.G0 = s9dVar2;
        egb O1 = getMessagesController().O1();
        long j = this.b;
        xfb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            oj7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        s9d s9dVar = this.G0;
        if (s9dVar != null) {
            s9dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        xfb xfbVar = this.D0;
        if (xfbVar != null) {
            xfbVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa2 aa2Var = this.S;
            if (aa2Var != null) {
                aa2Var.i(gyb.v0(null, gyb.xj, false), gyb.v0(null, gyb.yj, false));
            }
            t0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof gbb) {
            return;
        }
        if (!(view instanceof cma) || this.T.g1()) {
            if (view instanceof cm1) {
                ((cm1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof lp2) {
            lp2 lp2Var = (lp2) background;
            if ((lp2Var.a instanceof ColorDrawable) && lp2Var.b != null) {
                int v0 = gyb.v0(null, gyb.V6, false);
                if (this.H0 == null || this.I0 != v0) {
                    this.I0 = v0;
                    this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) lp2Var.a).setColor(gyb.v0(null, gyb.U6, false));
                lp2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        lp2 lp2Var2 = new lp2(new ColorDrawable(gyb.v0(null, gyb.U6, false)), gyb.W0(org.telegram.messenger.a.b, R.drawable.greydivider, gyb.V6), 0, 0);
        lp2Var2.x = true;
        view.setBackground(lp2Var2);
    }

    public final void q0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            s55[] s55VarArr = this.r0;
            if (i2 >= s55VarArr.length) {
                return;
            }
            s55VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            s55 s55Var = this.r0[i];
            s55Var.K = max;
            s55Var.J = z;
            s55Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void s0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new zh((byte) 4))));
    }

    public final void t0() {
        vab vabVar;
        vab vabVar2;
        vab vabVar3;
        vab vabVar4;
        vab vabVar5 = this.T;
        if (vabVar5 != null) {
            int childCount = vabVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                vabVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(vabVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = vabVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                vabVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(vabVar2.Y(i3));
                i3++;
            }
            int cachedChildCount = vabVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                vabVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(vabVar3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = vabVar3.getAttachedScrapChildCount();
            while (true) {
                vabVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(vabVar4.Q(i));
                i++;
            }
            vabVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0() {
        boolean z;
        float f;
        if (this.l0 == null || this.m0 == null) {
            return;
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null && vk1Var.getParent() == this.i0) {
            vk1 vk1Var2 = this.k0;
            if (vk1Var2.getVisibility() == 0 && vk1Var2.Y0.getVisibility() != 0) {
                z = true;
                if (z) {
                    f = 0.0f;
                } else {
                    float x = this.k0.getX();
                    float width = this.k0.getWidth();
                    f = width > 0.0f ? Math.max(0.0f, Math.min(this.i0.getWidth(), x + width) - Math.max(0.0f, x)) / width : 0.0f;
                    this.m0.setTranslationX(this.i0.getX() + x);
                    this.m0.setTranslationY(this.k0.getY() + this.i0.getY());
                }
                this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
                on0 on0Var = this.n0;
                this.l0.setTranslationY((-(1.0f - ((on0Var != null ? on0Var.e : 0.0f) * f))) * bm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        on0 on0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((on0Var2 != null ? on0Var2.e : 0.0f) * f))) * bm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
