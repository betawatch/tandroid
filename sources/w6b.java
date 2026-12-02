// default package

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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w6b extends e implements kr7 {
    public boolean A0;
    public boolean B0;
    public j6b C0;
    public xab D0;
    public i6b E;
    public int E0;
    public i6b F;
    public final apa F0;
    public i6b G;
    public sda G0;
    public s6b H;
    public PorterDuffColorFilter H0;
    public i6b I;
    public int I0;
    public i6b J;
    public i6b K;
    public i6b L;
    public i6b M;
    public i6b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public g92 S;
    public v5b T;
    public a86 U;
    public final hq V;
    public w69 W;
    public b6b X;
    public w5b Y;
    public v6b Z;
    public TLRPC.ChatFull a;
    public yf0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public i6b d;
    public final boolean d0;
    public i6b e;
    public final boolean e0;
    public r6b f;
    public long f0;
    public long g0;
    public i6b h;
    public final hd[] h0;
    public t5b i0;
    public hh1 j0;
    public wj1 k0;
    public View l0;
    public FrameLayout m0;
    public i6b n;
    public qm0 n0;
    public final boolean o0;
    public nm6 p0;
    public FrameLayout q0;
    public i6b r;
    public j25[] r0;
    public i6b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public i6b w;
    public final ArrayList w0;
    public i6b x;
    public final ArrayList x0;
    public i6b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public w6b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new hq(50);
        this.h0 = new hd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new apa((Object) this, (byte) 4);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e e0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = fg7.s1(dgc.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new wo0(-chat.id) : new w6b(bundle);
    }

    public static cl1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new cl1(jSONObject);
        }
        if (i == 1) {
            return new zq3(jSONObject);
        }
        if (i == 2) {
            dva dvaVar = new dva(jSONObject);
            int length = ((bl1) dvaVar.d.get(0)).a.length;
            int size = dvaVar.d.size();
            dvaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = dvaVar.l;
                if (i2 >= length) {
                    dvaVar.m = new jl4(jArr);
                    return dvaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = dvaVar.l;
                    jArr2[i2] = jArr2[i2] + ((bl1) dvaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            hva hvaVar = new hva(jSONObject);
            if (z) {
                long[] jArr3 = new long[hvaVar.d.size()];
                int[] iArr = new int[hvaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < hvaVar.d.size(); i4++) {
                    int length2 = hvaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((bl1) hvaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < hvaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > hvaVar.a.length / 2.0f) {
                        arrayList.add((bl1) hvaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    hvaVar.d.remove((bl1) obj);
                }
            }
            int length3 = ((bl1) hvaVar.d.get(0)).a.length;
            int size3 = hvaVar.d.size();
            hvaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = hvaVar.l;
                if (i8 >= length3) {
                    new jl4(jArr4);
                    return hvaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = hvaVar.l;
                    jArr5[i8] = jArr5[i8] + ((bl1) hvaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static i6b g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        i6b i6bVar = new i6b(str, i);
        i6bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                cl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                i6bVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                i6bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    i6bVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    i6bVar.e = new hva(f0, j);
                    i6bVar.c = j;
                    return i6bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            i6bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return i6bVar;
    }

    public static void n0(i6b i6bVar, ArrayList arrayList, dub dubVar) {
        cl1 cl1Var;
        if (i6bVar == null || (cl1Var = i6bVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = cl1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bl1 bl1Var = (bl1) obj;
            int i2 = bl1Var.g;
            if (i2 >= 0) {
                if (!etb.d1(i2)) {
                    etb.y1(bl1Var.g, etb.I == etb.J ? bl1Var.i : bl1Var.h, false);
                    etb.hm[bl1Var.g] = bl1Var.h;
                }
                arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, bl1Var.g));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.p7));
        hashSet.add(Integer.valueOf(etb.v6));
        hashSet.add(Integer.valueOf(etb.u6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.ik));
        hashSet.add(Integer.valueOf(etb.x6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.h5));
        hashSet.add(Integer.valueOf(etb.Uj));
        hashSet.add(Integer.valueOf(etb.Tj));
        hashSet.add(Integer.valueOf(etb.Sj));
        hashSet.add(Integer.valueOf(etb.Rj));
        hashSet.add(Integer.valueOf(etb.Qj));
        hashSet.add(Integer.valueOf(etb.Pj));
        hashSet.add(Integer.valueOf(etb.j5));
        hashSet.add(Integer.valueOf(etb.A6));
    }

    public final void c0() {
        v6b v6bVar = this.Z;
        if (v6bVar != null) {
            v6bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof h6b) {
                ((h6b) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        w6b w6bVar = this;
        byte b = 1;
        w6bVar.setHasOwnBackground(true);
        w6bVar.a0 = new yf0((atb) null);
        fg7 s1 = fg7.s1(w6bVar.currentAccount);
        long j = w6bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = fg7.s1(w6bVar.currentAccount).N0(j);
        byte b2 = 0;
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = ae2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(j25.c(context, w6bVar.resourceProvider, i25.K, 2131744536));
        }
        arrayList.add(j25.c(context, w6bVar.resourceProvider, i25.Q, 2131753148));
        if (z2) {
            arrayList.add(j25.c(context, w6bVar.resourceProvider, i25.R, 2131748150));
        }
        w6bVar.r0 = (j25[]) arrayList.toArray(new j25[0]);
        nm6 nm6Var = new nm6(context, w6bVar.resourceProvider);
        w6bVar.p0 = nm6Var;
        nm6Var.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        w6bVar.p0.setMaxWidth(gl.M(344.0f));
        w6bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        w6bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new i10(b));
        w6bVar.q0.addView(w6bVar.p0, vxe.e(-1, 72, 81));
        w6bVar.q0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = w6bVar.r0;
            if (i2 >= j25VarArr.length) {
                break;
            }
            j25 j25Var = j25VarArr[i2];
            j25Var.setOnClickListener(new w0(w6bVar, i2, (byte) 27));
            w6bVar.p0.addView(w6bVar.r0[i2]);
            w6bVar.p0.j(j25Var, true, false);
            i2++;
        }
        w6bVar.i0 = new t5b(w6bVar, w6bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            hh1 hh1Var = new hh1(w6bVar, -j, w6bVar.getResourceProvider());
            w6bVar.j0 = hh1Var;
            hh1Var.G.setCaptureSectionsDecoratorAllowed(true);
            w6bVar.glassEngine.b(w6bVar.j0.G);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            wj1 wj1Var = new wj1(w6bVar.getParentActivity(), w6bVar, w6bVar.currentAccount, -j, w6bVar.getResourceProvider(), w6bVar.glassEngine, ae2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            w6bVar = w6bVar;
            w6bVar.k0 = wj1Var;
            wj1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        w6bVar.i0.setAdapter(new u5b(w6bVar, z3, R, z2, frameLayout4));
        boolean z4 = w6bVar.o0;
        boolean z5 = R && !z4;
        w6bVar.c = z5;
        if (z5) {
            if (w6bVar.d0) {
                w6bVar.i0.setPosition(z3 ? 1 : 0);
            } else if (w6bVar.e0) {
                w6bVar.i0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        w6bVar.p0(w6bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(w6bVar.getParentActivity());
        frameLayout5.addView(w6bVar.i0, vxe.g());
        View view = new View(context);
        w6bVar.l0 = view;
        frameLayout5.addView(view, vxe.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        w6bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(w6bVar.m0, vxe.g());
        frameLayout5.addView(w6bVar.simpleActionBar);
        if (w6bVar.c) {
            w6bVar.setBulletinDelegate(new az((byte) 13));
            w6bVar.q0.setBackground(w6bVar.getBaseSimpleGlass().d(w6bVar.q0));
            frameLayout5.addView(w6bVar.q0, vxe.e(i, -2, 80));
        }
        w6bVar.fragmentView = frameLayout5;
        v5b v5bVar = new v5b(w6bVar, context);
        w6bVar.T = v5bVar;
        v5bVar.setCaptureSectionsDecoratorAllowed(true);
        w6bVar.T.setSections(true);
        w6bVar.T.setClipToPadding(false);
        w6bVar.glassEngine.b(w6bVar.T);
        w6bVar.T.x1();
        LinearLayout linearLayout = new LinearLayout(context);
        w6bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        w69 w69Var = new w69(context);
        w6bVar.W = w69Var;
        w69Var.setAutoRepeat(true);
        w6bVar.W.f(R.raw.statistic_preload, or7.E1, or7.E1, null);
        w6bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = etb.Fj;
        cub.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(ue6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = etb.Gj;
        cub.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(ue6.M0(2131748519, null));
        textView2.setGravity(1);
        w6bVar.b0.addView(w6bVar.W, vxe.t(or7.E1, or7.E1, 1, 0, 0, 0, 20));
        w6bVar.b0.addView(textView, vxe.t(-2, -2, 1, 0, 0, 0, 10));
        w6bVar.b0.addView(textView2, vxe.r(-2, -2, 1));
        frameLayout4.addView(w6bVar.b0, vxe.d(or7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        b6b b6bVar = w6bVar.X;
        if (b6bVar == null) {
            b6bVar = new b6b(w6bVar);
            w6bVar.X = b6bVar;
        }
        w6bVar.T.setAdapter(b6bVar);
        a86 a86Var = new a86();
        w6bVar.U = a86Var;
        w6bVar.T.setLayoutManager(a86Var);
        w6bVar.Y = new w5b();
        w6bVar.T.setItemAnimator(null);
        w6bVar.T.j(new x5b(w6bVar, b2));
        w6bVar.T.setOnItemClickListener(new l89(w6bVar, (byte) 15));
        w6bVar.T.setOnItemLongClickListener(new s5b(w6bVar));
        frameLayout4.addView(w6bVar.T);
        w6bVar.S = new g92(context, null, false, null);
        TLRPC.Chat M02 = w6bVar.getMessagesController().M0(Long.valueOf(j));
        w6bVar.S.setChatAvatar(M02);
        w6bVar.simpleActionBar.setBackButtonDrawable(new qd0(false));
        w6bVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        w6bVar.simpleActionBar.setActionBarMenuOnItemClick(new ms8(w6bVar, (byte) 16));
        w6bVar.S.i(etb.w0(null, i3, false), etb.w0(null, i4, false));
        boolean z6 = w6bVar.B0;
        apa apaVar = w6bVar.F0;
        if (z6) {
            w6bVar.b0.setAlpha(0.0f);
            gl.e3(apaVar, 500L);
            w6bVar.b0.setVisibility(0);
            w6bVar.T.setVisibility(8);
        } else {
            gl.r(apaVar);
            w6bVar.b0.setVisibility(8);
            w6bVar.T.setVisibility(0);
        }
        ul0 c = w6bVar.getBaseSimpleGlass().c.c(w6bVar.p0, izd.g(w6bVar.resourceProvider), false);
        zo8.r(c, gl.M(28.0f), 7.666f);
        w6bVar.p0.setBackground(c);
        w6bVar.glassEngine.c(w6bVar.i0);
        pg0 baseSimpleGlass = w6bVar.getBaseSimpleGlass();
        t5b t5bVar = w6bVar.i0;
        lqa lqaVar = w6bVar.simpleActionBar;
        atb atbVar = w6bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = t5bVar;
        baseSimpleGlass.a.c(t5bVar);
        baseSimpleGlass.l(frameLayout5, lqaVar, atbVar);
        w6bVar.n0 = new qm0(0, new s5b(w6bVar), q53.h, 380L, false);
        wj1 wj1Var2 = w6bVar.k0;
        if (wj1Var2 != null) {
            pg0 baseSimpleGlass2 = w6bVar.getBaseSimpleGlass();
            View view2 = wj1Var2.a1.d;
            ul0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(izd.l(wj1Var2.n0));
            c2.r(gl.M(9.66f));
            c2.s(gl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = w6bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            gl.C2(transactionTabs);
            w6bVar.m0.addView(transactionTabs, layoutParams);
            w6bVar.k0.setTabsPinnedChangedListener(new ona((Object) w6bVar, (byte) 21));
            w6bVar.n0.a(w6bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new rs1(w6bVar, (byte) 7));
        w6bVar.getBaseSimpleGlass().o = new pi3(w6bVar, frameLayout5, new jd(frameLayout5, (byte) 2), b);
        w6bVar.getBaseSimpleGlass().n = null;
        w6bVar.simpleActionBar.setBackground(null);
        w6bVar.l0.setBackground(w6bVar.getBaseSimpleGlass().b(w6bVar.l0));
        gl.C2(w6bVar.S.e);
        frameLayout5.addView(w6bVar.S.e, vxe.e(42, 42, 53));
        w6bVar.d0();
        w6bVar.fragmentView.setBackgroundColor(w6bVar.getThemedColor(etb.a7));
        w6bVar.C0 = new j6b(w6bVar.X, w6bVar.U);
        return w6bVar.fragmentView;
    }

    public final void d0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            t0();
        }
        int M2 = this.c ? gl.M(72.0f) : 0;
        gl.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        v5b v5bVar = this.T;
        if (v5bVar != null) {
            kt5 kt5Var = this.mSystemInsets;
            pg0.i(v5bVar, kt5Var.b, kt5Var.d, currentActionBarHeight, M2);
        }
        hh1 hh1Var = this.j0;
        if (hh1Var != null) {
            ub9 ub9Var = hh1Var.G;
            kt5 kt5Var2 = this.mSystemInsets;
            pg0.i(ub9Var, kt5Var2.b, kt5Var2.d, currentActionBarHeight, M2);
        }
        wj1 wj1Var = this.k0;
        if (wj1Var != null) {
            kt5 kt5Var3 = this.mSystemInsets;
            int i = kt5Var3.b;
            int i2 = kt5Var3.d;
            wj1Var.U0 = i;
            wj1Var.V0 = i2;
            wj1Var.W0 = M2;
            int y = m00.y(48.0f, i, -gl.M(8.0f));
            int y2 = m00.y(48.0f, i2, -gl.M(8.0f));
            vec vecVar = wj1Var.X0;
            gl.w3(vecVar, 0, y, 0, y2);
            vecVar.setPadding(vecVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - y, vecVar.getPaddingRight(), (i2 + M2) - y2);
            wj1Var.A(-y, -y2);
            wj1Var.C();
            wj1Var.requestLayout();
            wj1Var.invalidate();
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == or7.A5) {
            if (((xab) objArr[0]) == this.D0) {
                m0();
                r0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) pp1.m(2, fragmentStack) : null;
                if (eVar instanceof ha2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) pp1.m(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        jn0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) pp1.m(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof ov1) {
                    jn0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != or7.C) {
            if (i == or7.T) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    l0();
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
                z77 z77Var = (z77) arrayList2.get(i4);
                int i5 = this.t0.get(z77Var.e1(), -1);
                if (i5 >= 0 && ((t6b) arrayList.get(i5)).b() == z77Var.e1()) {
                    if (z77Var.Z) {
                        arrayList3.add((t6b) arrayList.get(i5));
                    } else {
                        ((t6b) arrayList.get(i5)).b = z77Var;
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
                t6b t6bVar = (t6b) arrayList.get(i3);
                if (t6bVar.b == null) {
                    this.s0 = t6bVar.b();
                    break;
                } else {
                    arrayList4.add(t6bVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                k0();
            }
            r0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        e10 e10Var = new e10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new eub(this.T, 0, new Class[]{el1.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.j5));
        if (this.c0) {
            while (i < 6) {
                n0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, e10Var);
                i++;
            }
        } else {
            while (i < 12) {
                n0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, e10Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(i6b[] i6bVarArr) {
        b6b b6bVar = this.X;
        if (b6bVar != null) {
            b6bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        gl.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new za9((Object) this, (byte) 22));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (i6b i6bVar : i6bVarArr) {
            if (i6bVar != null && i6bVar.d == null && i6bVar.f != null) {
                i6bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new jp1(this, i6bVar, (byte) 1));
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new z77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        gl.d3(new p5b(this, arrayList, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(etb.w0(null, etb.d6, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        t5b t5bVar;
        if (motionEvent != null && this.k0 != null && (t5bVar = this.i0) != null) {
            View currentView = t5bVar.getCurrentView();
            wj1 wj1Var = this.k0;
            if (currentView == wj1Var && wj1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        t5b t5bVar2 = this.i0;
        if (t5bVar2 == null || (t5bVar2.b == 0 && t5bVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void j0(TLObject tLObject) {
        final w6b w6bVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final i6b[] i6bVarArr = {g0(tL_broadcastStats.iv_interactions_graph, ue6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, ue6.M0(2131750562, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, ue6.M0(2131743674, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, ue6.M0(2131743169, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, ue6.M0(2131749121, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, ue6.M0(2131743168, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, ue6.M0(2131748017, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, ue6.M0(2131748784, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, ue6.M0(2131747634, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, ue6.M0(2131746099, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, ue6.M0(2131744300, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, ue6.M0(2131744145, "StoryReactionsByEmotionChartTitle"), 2, false)};
            i6b i6bVar = i6bVarArr[2];
            if (i6bVar != null) {
                i6bVar.n = true;
            }
            r6b r6bVar = new r6b();
            e4d a = r6b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            r6bVar.o = ue6.M0(2131746092, "ReactionsPerPost");
            r6bVar.p = (String) a.b;
            r6bVar.q = (String) a.c;
            r6bVar.r = ((Boolean) a.d).booleanValue();
            r6bVar.s = ((Boolean) a.e).booleanValue();
            e4d a2 = r6b.a(tL_broadcastStats.reactions_per_story);
            r6bVar.t = ue6.M0(2131746091, "ReactionsPerStory");
            r6bVar.u = (String) a2.b;
            r6bVar.v = (String) a2.c;
            r6bVar.w = ((Boolean) a2.d).booleanValue();
            r6bVar.x = ((Boolean) a2.e).booleanValue();
            e4d a3 = r6b.a(tL_broadcastStats.views_per_story);
            r6bVar.y = ue6.M0(2131743166, "ViewsPerStory");
            r6bVar.z = (String) a3.b;
            r6bVar.A = (String) a3.c;
            r6bVar.B = ((Boolean) a3.d).booleanValue();
            r6bVar.C = ((Boolean) a3.e).booleanValue();
            e4d a4 = r6b.a(tL_broadcastStats.shares_per_story);
            r6bVar.D = ue6.M0(2131745112, "SharesPerStory");
            r6bVar.E = (String) a4.b;
            r6bVar.F = (String) a4.c;
            r6bVar.G = ((Boolean) a4.d).booleanValue();
            r6bVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            r6bVar.a = ue6.M0(2131750562, "FollowersChartTitle");
            r6bVar.b = gl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                r6bVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    r6bVar.c = ((i2 > 0 ? str2 : "") + gl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    r6bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + gl.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            r6bVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            r6bVar.i = ue6.M0(2131745113, "SharesPerPost");
            r6bVar.j = gl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                r6bVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    r6bVar.k = ((i4 > 0 ? str2 : "") + gl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    r6bVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + gl.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            r6bVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            r6bVar.e = ue6.M0(2131743167, "ViewsPerPost");
            r6bVar.f = gl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                r6bVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    r6bVar.g = ((i6 > 0 ? str2 : "") + gl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    r6bVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + gl.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            r6bVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            r6bVar.m = ue6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                r6bVar.n = pp1.n(i8, "%");
            } else {
                r6bVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            w6bVar = this;
            w6bVar.f = r6bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            w6bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            w6bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = w6bVar.v0;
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
                t6b t6bVar = new t6b();
                t6bVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(t6bVar);
                    str3 = str4;
                    w6bVar.t0.put(t6bVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(t6bVar.b()));
                    w6bVar.x0.add(t6bVar);
                    w6bVar.u0.put(t6bVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            gl.d3(new p5b(w6bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((t6b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                vi7 messagesStorage = w6bVar.getMessagesStorage();
                long j = -w6bVar.b;
                int i14 = w6bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new qh7(messagesStorage, vxb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            gl.d3(new Runnable(w6bVar) { // from class: q5b
                public final /* synthetic */ w6b b;

                {
                    this.b = w6bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    i6b[] i6bVarArr2 = i6bVarArr;
                    w6b w6bVar2 = this.b;
                    w6bVar2.getClass();
                    switch (b2) {
                        case 0:
                            w6bVar2.r = i6bVarArr2[0];
                            w6bVar2.h = i6bVarArr2[1];
                            w6bVar2.e = i6bVarArr2[2];
                            w6bVar2.n = i6bVarArr2[3];
                            w6bVar2.d = i6bVarArr2[4];
                            w6bVar2.s = i6bVarArr2[5];
                            w6bVar2.w = i6bVarArr2[6];
                            w6bVar2.x = i6bVarArr2[7];
                            w6bVar2.y = i6bVarArr2[8];
                            w6bVar2.E = i6bVarArr2[9];
                            w6bVar2.F = i6bVarArr2[10];
                            w6bVar2.G = i6bVarArr2[11];
                            w6bVar2.h0(i6bVarArr2);
                            break;
                        default:
                            w6bVar2.d = i6bVarArr2[0];
                            w6bVar2.I = i6bVarArr2[1];
                            w6bVar2.J = i6bVarArr2[2];
                            w6bVar2.K = i6bVarArr2[3];
                            w6bVar2.L = i6bVarArr2[4];
                            w6bVar2.M = i6bVarArr2[5];
                            w6bVar2.e = i6bVarArr2[6];
                            w6bVar2.N = i6bVarArr2[7];
                            w6bVar2.h0(i6bVarArr2);
                            break;
                    }
                }
            });
        } else {
            w6bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            i6b g0 = g0(tL_megagroupStats.growth_graph, ue6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            i6b g02 = g0(tL_megagroupStats.members_graph, ue6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            i6b g03 = g0(tL_megagroupStats.new_members_by_source_graph, ue6.M0(2131748014, "NewMembersBySourceChartTitle"), 2, r10);
            i6b g04 = g0(tL_megagroupStats.languages_graph, ue6.M0(2131748361, "MembersLanguageChartTitle"), 4, true);
            i6b g05 = g0(tL_megagroupStats.messages_graph, ue6.M0(2131748205, "MessagesChartTitle"), 2, r10);
            i6b g06 = g0(tL_megagroupStats.actions_graph, ue6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            i6b g07 = g0(tL_megagroupStats.top_hours_graph, ue6.M0(2131743674, str), r10, r10);
            i6b g08 = g0(tL_megagroupStats.weekdays_graph, ue6.M0(2131743675, "TopDaysOfWeekChartTitle"), 4, r10);
            final i6b[] i6bVarArr2 = new i6b[8];
            i6bVarArr2[r10] = g0;
            i6bVarArr2[1] = g02;
            i6bVarArr2[2] = g03;
            i6bVarArr2[3] = g04;
            i6bVarArr2[4] = g05;
            i6bVarArr2[5] = g06;
            i6bVarArr2[6] = g07;
            i6bVarArr2[7] = g08;
            i6b i6bVar2 = i6bVarArr2[6];
            if (i6bVar2 != null) {
                i6bVar2.n = true;
            }
            i6b i6bVar3 = i6bVarArr2[7];
            if (i6bVar3 != null) {
                i6bVar3.o = true;
            }
            s6b s6bVar = new s6b();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            s6bVar.a = ue6.M0(2131748360, "MembersOverviewTitle");
            s6bVar.b = gl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                s6bVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    s6bVar.c = ((i15 > 0 ? str2 : "") + gl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    s6bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + gl.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            s6bVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            s6bVar.i = ue6.M0(2131743171, "ViewingMembers");
            s6bVar.j = gl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                s6bVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                s6bVar.k = (i17 > 0 ? str2 : "") + gl.p0(i17, 0);
            }
            s6bVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            s6bVar.m = ue6.M0(2131746783, "PostingMembers");
            s6bVar.n = gl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                s6bVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                s6bVar.o = (i18 > 0 ? str2 : "") + gl.p0(i18, 0);
            }
            s6bVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            s6bVar.e = ue6.M0(2131748196, "MessagesOverview");
            s6bVar.f = gl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                s6bVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                s6bVar.g = (i19 > 0 ? str2 : "") + gl.p0(i19, 0);
            }
            s6bVar.h = i19 >= 0;
            w6bVar.H = s6bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            w6bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            w6bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = w6bVar.O;
                    arrayList2 = w6bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    p6b p6bVar = new p6b();
                    p6bVar.a = p6b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(ue6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.a0("CharactersPerMessage", null, 2131752211, ue6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    p6bVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(p6bVar);
                    }
                    arrayList.add(p6bVar);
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
                    p6b p6bVar2 = new p6b();
                    p6bVar2.a = p6b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(ue6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ue6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ue6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    p6bVar2.b = sb2.toString();
                    w6bVar.R.add(p6bVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    p6b p6bVar3 = new p6b();
                    p6bVar3.a = p6b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        p6bVar3.b = ue6.G(i26, "Invitations", new Object[0]);
                    } else {
                        p6bVar3.b = "";
                    }
                    w6bVar.Q.add(p6bVar3);
                }
            }
            final byte b2 = 1;
            gl.d3(new Runnable(w6bVar) { // from class: q5b
                public final /* synthetic */ w6b b;

                {
                    this.b = w6bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    i6b[] i6bVarArr22 = i6bVarArr2;
                    w6b w6bVar2 = this.b;
                    w6bVar2.getClass();
                    switch (b22) {
                        case 0:
                            w6bVar2.r = i6bVarArr22[0];
                            w6bVar2.h = i6bVarArr22[1];
                            w6bVar2.e = i6bVarArr22[2];
                            w6bVar2.n = i6bVarArr22[3];
                            w6bVar2.d = i6bVarArr22[4];
                            w6bVar2.s = i6bVarArr22[5];
                            w6bVar2.w = i6bVarArr22[6];
                            w6bVar2.x = i6bVarArr22[7];
                            w6bVar2.y = i6bVarArr22[8];
                            w6bVar2.E = i6bVarArr22[9];
                            w6bVar2.F = i6bVarArr22[10];
                            w6bVar2.G = i6bVarArr22[11];
                            w6bVar2.h0(i6bVarArr22);
                            break;
                        default:
                            w6bVar2.d = i6bVarArr22[0];
                            w6bVar2.I = i6bVarArr22[1];
                            w6bVar2.J = i6bVarArr22[2];
                            w6bVar2.K = i6bVarArr22[3];
                            w6bVar2.L = i6bVarArr22[4];
                            w6bVar2.M = i6bVarArr22[5];
                            w6bVar2.e = i6bVarArr22[6];
                            w6bVar2.N = i6bVarArr22[7];
                            w6bVar2.h0(i6bVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void k0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((t6b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((t6b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = fg7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new o5b(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = fg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = fg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new o5b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void m0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            t6b t6bVar = (t6b) obj;
            z77 f = this.D0.f(t6bVar.b());
            if (f != null) {
                t6bVar.b = f;
                arrayList.add(t6bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void o0(View view) {
        if (view instanceof h6b) {
            return;
        }
        if (!(view instanceof pha) || this.T.g1()) {
            if (view instanceof el1) {
                ((el1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof co2) {
            co2 co2Var = (co2) background;
            if ((co2Var.a instanceof ColorDrawable) && co2Var.b != null) {
                int w0 = etb.w0(null, etb.b7, false);
                if (this.H0 == null || this.I0 != w0) {
                    this.I0 = w0;
                    this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) co2Var.a).setColor(etb.w0(null, etb.a7, false));
                co2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        co2 co2Var2 = new co2(new ColorDrawable(etb.w0(null, etb.a7, false)), etb.W0(org.telegram.messenger.a.b, R.drawable.greydivider, etb.b7), 0, 0);
        co2Var2.x = true;
        view.setBackground(co2Var2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        sda sdaVar = this.G0;
        if (sdaVar != null) {
            sdaVar.a();
            this.G0 = null;
        }
        or7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar2 = new sda(notificationCenter, this);
        sdaVar2.b(or7.C);
        sdaVar2.b(or7.T);
        sdaVar2.b(or7.W2);
        sdaVar2.b(or7.A5);
        this.G0 = sdaVar2;
        ebb O1 = getMessagesController().O1();
        long j = this.b;
        xab z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            fg7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        sda sdaVar = this.G0;
        if (sdaVar != null) {
            sdaVar.a();
            this.G0 = null;
        }
        hd[] hdVarArr = this.h0;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
            hdVarArr[0] = null;
        }
        xab xabVar = this.D0;
        if (xabVar != null) {
            xabVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g92 g92Var = this.S;
            if (g92Var != null) {
                g92Var.i(etb.w0(null, etb.Fj, false), etb.w0(null, etb.Gj, false));
            }
            s0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.r0;
            if (i2 >= j25VarArr.length) {
                return;
            }
            j25VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void q0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            j25 j25Var = this.r0[i];
            j25Var.K = max;
            j25Var.J = z;
            j25Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void r0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new eh((byte) 4))));
    }

    public final void s0() {
        v5b v5bVar;
        v5b v5bVar2;
        v5b v5bVar3;
        v5b v5bVar4;
        v5b v5bVar5 = this.T;
        if (v5bVar5 != null) {
            int childCount = v5bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                v5bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                o0(v5bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = v5bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                v5bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                o0(v5bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = v5bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                v5bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                o0(v5bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = v5bVar3.getAttachedScrapChildCount();
            while (true) {
                v5bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                o0(v5bVar4.P(i));
                i++;
            }
            v5bVar4.getRecycledViewPool().a();
        }
        yf0 yf0Var = this.a0;
        if (yf0Var != null) {
            yf0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        boolean z;
        float f;
        if (this.l0 == null || this.m0 == null) {
            return;
        }
        wj1 wj1Var = this.k0;
        if (wj1Var != null && wj1Var.getParent() == this.i0) {
            wj1 wj1Var2 = this.k0;
            if (wj1Var2.getVisibility() == 0 && wj1Var2.Y0.getVisibility() != 0) {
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
                qm0 qm0Var = this.n0;
                this.l0.setTranslationY((-(1.0f - ((qm0Var != null ? qm0Var.e : 0.0f) * f))) * gl.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        qm0 qm0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((qm0Var2 != null ? qm0Var2.e : 0.0f) * f))) * gl.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
