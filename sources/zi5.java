// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class zi5 extends e implements kv7, nb4, View.OnClickListener, bcd {
    public tt4 E;
    public boolean F;
    public p91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public ro6 K;
    public final int L;
    public String M;
    public final int N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public final int V;
    public final boolean W;
    public final boolean X;
    public gj5 Y;
    public gj5 Z;
    public final byte a;
    public ro6 a0;
    public final ob4 b;
    public ArrayList b0;
    public final on0 c;
    public gj5 c0;
    public ls1 d;
    public int d0;
    public n91 e;
    public jf8 e0;
    public mu4 f;
    public boolean f0;
    public final HashSet g0;
    public qi5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public ag9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final qt3 q0;
    public lb6 r;
    public final k55 r0;
    public tcb s;
    public mrc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public xi5 w;
    public ui5 x;
    public ti5 y;

    public zi5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        f73 f73Var = f73.h;
        this.b = new ob4(3, this, f73Var, 350L);
        this.c = new on0(4, this, f73Var, 350L, false);
        this.a0 = new ro6();
        this.b0 = new ArrayList();
        this.g0 = new HashSet();
        this.m0 = -4;
        this.p0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.t0 = arrayList;
        RectF rectF = new RectF();
        this.u0 = rectF;
        RectF rectF2 = new RectF();
        this.v0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i2 = bundle.getInt("chatType", 0);
        this.N = i2;
        this.O = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.P = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.Q = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.R = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.S = z4;
        this.V = bundle.getInt("chatAddType", 0);
        this.W = bundle.getBoolean("allowPremium", false);
        this.X = bundle.getBoolean("allowMiniapps", false);
        this.H = bundle.getLong("chatId");
        this.I = bundle.getLong("channelId");
        if (z || z2 || z4) {
            this.L = 0;
        } else if (z3) {
            this.L = getMessagesController().n4.F3.f() - 1;
        } else {
            this.L = i2 == 0 ? getMessagesController().S2 : getMessagesController().R2;
        }
        if (i >= 31) {
            this.q0 = new qt3(false);
            this.r0 = new k55(null);
        } else {
            this.q0 = null;
            this.r0 = null;
        }
    }

    @Override // bcd
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.Ki));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.h6));
        hashSet.add(Integer.valueOf(vxb.Ji));
        hashSet.add(Integer.valueOf(vxb.Ii));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return i0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.U = false;
        this.T = false;
        this.b0.clear();
        this.a0.b();
        this.c0 = null;
        boolean z = this.S;
        byte b2 = 1;
        int i = this.N;
        byte b3 = 2;
        if (i == 2) {
            this.F = true;
        } else {
            this.F = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i == 2) {
            this.actionBar.setTitle(fi6.M0(2131752501, null));
        } else if (z4) {
            this.actionBar.setTitle(fi6.M0(2131747999, null));
        } else if (z) {
            long j = this.I;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(fi6.M0(2131752501, null));
            } else {
                aVar.setTitle(fi6.M0(2131749221, null));
            }
        } else {
            int i2 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(fi6.M0(2131750764, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(fi6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(fi6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(fi6.M0(2131750688, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(fi6.M0(2131748003, null));
                } else {
                    aVar3.setTitle(fi6.M0(2131748001, null));
                }
            } else {
                this.actionBar.setTitle(fi6.M0(i == 0 ? 2131747984 : 2131748000, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 24));
        this.f = new mu4(context, this.resourceProvider);
        byte b4 = 26;
        kd kdVar = new kd(b4, context, this);
        this.fragmentView = kdVar;
        kdVar.setFocusableInTouchMode(true);
        kdVar.setDescendantFocusability(131072);
        qi5 qi5Var = new qi5(this, context, this.currentAccount);
        this.h = qi5Var;
        qi5Var.setDelegate(new mi5(this, b));
        this.h.getSpansContainer().setOnClickListener(new ni5(this, b2));
        qi5 qi5Var2 = this.h;
        this.a0 = qi5Var2.b;
        this.b0 = qi5Var2.c;
        x0();
        byte b5 = 13;
        this.f.r.setOnEditorActionListener(new t6(this, b5));
        this.f.r.setOnKeyListener(new ri5(this, b));
        this.f.r.addTextChangedListener(new d7(this, b4));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            u0(arrayList, this.k0, this.l0);
        }
        oo4 oo4Var = new oo4(context, null);
        oo4Var.setViewType(6);
        oo4Var.x = false;
        tcb tcbVar = new tcb(context, oo4Var, 1, null);
        this.s = tcbVar;
        tcbVar.addView(oo4Var);
        this.s.e(true, false);
        this.s.d.setText(fi6.M0(2131747813, null));
        this.r = new lb6(1, false);
        ag9 ag9Var = new ag9(context, null);
        this.n = ag9Var;
        ag9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ag9 ag9Var2 = this.n;
        xi5 xi5Var = new xi5(this, context);
        this.w = xi5Var;
        ag9Var2.setAdapter(xi5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(fi6.a0 ? 1 : 2);
        ag9 ag9Var3 = this.n;
        float f = -this.a;
        kdVar.addView(ag9Var3, x2f.d(-1, -1.0f, ov7.D1, 0.0f, f, 0.0f, f));
        kdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, b5));
        this.n.setOnScrollListener(new br2(this, (byte) 19));
        ag9 ag9Var4 = this.n;
        ag9Var4.X1 = true;
        ag9Var4.Y1 = false;
        tt4 tt4Var = new tt4(this.resourceProvider, context, false);
        this.E = tt4Var;
        if (z2 || z3 || z) {
            tt4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            pe0 pe0Var = new pe0(false);
            pe0Var.l = (short) 180;
            pe0Var.invalidateSelf();
            this.E.c.setImageDrawable(pe0Var);
        }
        if (!z4) {
            kdVar.addView(this.E, tt4.b());
        }
        this.E.setOnClickListener(new ni5(this, b3));
        this.E.e(this.F, false);
        this.E.setContentDescription(fi6.M0(2131747896, null));
        byte b6 = 3;
        if (z4) {
            this.G = new p91(this, context);
            View view = new View(context);
            xyb.h(vxb.X6, this.resourceProvider, view);
            this.G.addView(view, x2f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
            this.G.addView(linearLayout, x2f.e(-1, -2, 87));
            o61 o61Var = new o61(this.resourceProvider, context, true);
            o61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new ip2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fi6.M0(2131749202, null));
            o61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(o61Var, x2f.q(-1, 48, 1.0f, ov7.D1, 0, 0, 6, 0));
            o61Var.setOnClickListener(new ni5(this, b6));
            o61 o61Var2 = new o61(this.resourceProvider, context, true);
            o61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new ip2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fi6.M0(2131749203, null));
            o61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(o61Var2, x2f.q(-1, 48, 1.0f, ov7.D1, 6, 0, 0, 0));
            o61Var2.setOnClickListener(new ni5(this, (byte) 4));
            kdVar.addView(this.G, x2f.e(-1, -2, 87));
            j0();
        }
        y0();
        ls1 ls1Var = new ls1(this, context);
        this.d = ls1Var;
        kdVar.addView(ls1Var, x2f.e(-1, 0, 48));
        kdVar.addView(this.actionBar);
        kdVar.addView(this.f, x2f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        kdVar.addView(this.h);
        ag9 ag9Var5 = this.n;
        Objects.requireNonNull(ag9Var5);
        this.s0 = new mrc(ag9Var5, kdVar, new pi5(ag9Var5, (byte) 0));
        this.n.I0(new oi5(this, b6));
        n91 n91Var = new n91(context, this.parentLayout);
        this.e = n91Var;
        ((on0) n91Var.c).a(false, false);
        kdVar.addView(this.e, x2f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        mi5 mi5Var = new mi5(this, b6);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(view2, mi5Var);
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.N) {
            xi5 xi5Var = this.w;
            if (xi5Var != null) {
                xi5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ov7.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = ij7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof hj5) {
                    ((hj5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
        arrayList.add(new zyb(this.n, 4, new Class[]{hj5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.Ji));
        arrayList.add(new zyb(this.n, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.c7));
        arrayList.add(new zyb(this.n, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.d7));
        arrayList.add(new zyb(this.n, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.e7));
        arrayList.add(new zyb(this.h.getSpansContainer(), 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Li));
        arrayList.add(new zyb(this.h.getSpansContainer(), 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Mi));
        arrayList.add(new zyb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
        arrayList.add(new zyb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final void h0() {
        qt3 qt3Var;
        if (Build.VERSION.SDK_INT < 31 || (qt3Var = this.q0) == null) {
            return;
        }
        int M = bm.M(48.0f);
        int M2 = bm.M(48.0f) + this.d0;
        float measuredWidth = this.fragmentView.getMeasuredWidth();
        float measuredHeight = this.actionBar.getMeasuredHeight() + M2;
        RectF rectF = this.u0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        float f = -M;
        rectF.inset(0.0f, f);
        if (this.G != null) {
            float measuredHeight2 = this.fragmentView.getMeasuredHeight() - this.G.getMeasuredHeight();
            float measuredWidth2 = this.fragmentView.getMeasuredWidth();
            float measuredHeight3 = this.fragmentView.getMeasuredHeight();
            RectF rectF2 = this.v0;
            rectF2.set(0.0f, measuredHeight2, measuredWidth2, measuredHeight3);
            rectF2.inset(0.0f, f);
        }
        qt3Var.g((this.G == null || this.c.e <= 0.0f) ? 1 : 2, this.t0);
        qt3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(boolean z) {
        boolean z2;
        byte b = 1;
        if (this.f0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < this.a0.m(); i++) {
                hashSet.add(Long.valueOf(this.a0.j(i)));
            }
            boolean z3 = this.h0;
            boolean z4 = this.Y == null;
            HashSet hashSet2 = this.g0;
            if (z3 != z4) {
                if (this.i0 != (this.Z == null) && hashSet.size() == hashSet2.size()) {
                    z2 = false;
                    if (!z2) {
                        Iterator it = hashSet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Long l = (Long) it.next();
                            l.getClass();
                            if (!hashSet2.contains(l)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = fi6.M0(2131743284, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = fi6.M0(2131746414, null);
                            alertDialog$Builder.j(fi6.M0(2131754201, null), new mi5(this, b));
                            alertDialog$Builder.g(fi6.M0(2131747222, null), new mi5(this, (byte) 2));
                            showDialog(deVar);
                        }
                        return false;
                    }
                }
            }
            z2 = true;
            if (!z2) {
            }
            if (z2) {
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        p91 p91Var = this.G;
        if (p91Var == null) {
            return;
        }
        float f = this.c.e;
        p91Var.setTranslationY((1.0f - f) * bm.M(12.0f));
        this.G.setAlpha(f);
        this.G.setVisibility(f > 0.0f ? 0 : 8);
    }

    public final void k0() {
        tt4 tt4Var = this.E;
        if (tt4Var != null) {
            tt4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void l0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((bm.M(76.0f) + this.n0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + bm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = a37.x(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void m0() {
        int M = this.R ? bm.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + bm.M(r3 + 48) + ((int) this.b.f), 0, bm.M(this.a) + this.n0 + M);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void n0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof hj5) {
                hj5 hj5Var = (hj5) childAt;
                Object object = hj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            hj5Var.c(this.Y != null, true);
                            hj5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            hj5Var.c(this.Z != null, true);
                            hj5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    ro6 ro6Var = this.K;
                    if (ro6Var == null || ro6Var.h(j) < 0) {
                        hj5Var.c(this.a0.h(j) >= 0, true);
                        hj5Var.setCheckBoxEnabled(true);
                    } else {
                        hj5Var.c(true, false);
                        hj5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof sb5) {
                this.n.getClass();
                if (RecyclerView.T(childAt) == this.w.w) {
                    ((sb5) childAt).a((this.Y == null && this.a0.i()) ? "" : fi6.M0(2131751416, null), new ni5(this, b));
                }
            }
        }
    }

    public final void o0(Canvas canvas, RectF rectF, Paint paint) {
        k55 k55Var;
        canvas.drawRect(rectF, paint);
        if (!doa.f() || (k55Var = this.r0) == null) {
            return;
        }
        k55Var.J(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(ov7.H2);
        canvas.drawRect(rectF, paint);
        paint.setAlpha(alpha);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (i0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gj5 gj5Var = (gj5) view;
        if (gj5Var.E) {
            this.c0 = null;
            this.h.c(gj5Var);
            y0();
            n0();
            return;
        }
        gj5 gj5Var2 = this.c0;
        if (gj5Var2 != null) {
            gj5Var2.a();
        }
        this.c0 = gj5Var;
        gj5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ov7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ov7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mu4 mu4Var = this.f;
            if (mu4Var != null) {
                mu4Var.updateColors();
            }
            tt4 tt4Var = this.E;
            if (tt4Var != null) {
                tt4Var.updateColors();
            }
            z0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // bcd
    public final void p(edd eddVar) {
        this.o0 = eddVar.a.f(8).d;
        k0();
    }

    public final HashSet p0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    public final void q0(Context context, View view, int i) {
        long j;
        xi5 xi5Var = this.w;
        byte b = 0;
        if (i == xi5Var.x) {
            int i2 = this.currentAccount;
            rxb rxbVar = this.resourceProvider;
            oi5 oi5Var = new oi5(this, b);
            de deVar = new de(3, null, context);
            deVar.r(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new nv0(i2, (Object) deVar, (Object) context, (Object) rxbVar, (Object) oi5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && xi5Var.G != 0 && !xi5Var.n) {
            jf8 jf8Var = new jf8(context, this, this.J, this.H, j2 != 0);
            this.e0 = jf8Var;
            showDialog(jf8Var);
            return;
        }
        if (view instanceof hj5) {
            hj5 hj5Var = (hj5) view;
            if (hj5Var.r) {
                gj5 gj5Var = this.Y;
                if (gj5Var == null) {
                    gj5 gj5Var2 = new gj5(this.f.r.getContext(), "premium");
                    this.Y = gj5Var2;
                    this.h.a(gj5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(gj5Var);
                    this.Y = null;
                }
                n0();
                return;
            }
            if (hj5Var.s) {
                gj5 gj5Var3 = this.Z;
                if (gj5Var3 == null) {
                    gj5 gj5Var4 = new gj5(this.f.r.getContext(), "miniapps");
                    this.Z = gj5Var4;
                    this.h.a(gj5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(gj5Var3);
                    this.Z = null;
                }
                n0();
                return;
            }
            Object object = hj5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            ro6 ro6Var = this.K;
            if (ro6Var == null || ro6Var.h(j) < 0) {
                if (hj5Var.P) {
                    int i3 = -this.m0;
                    this.m0 = i3;
                    bm.D3(i3, hj5Var, null);
                    gy0.E.a();
                    String r = j >= 0 ? klc.r(ij7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
                    (ij7.s1(this.currentAccount).N3() ? m41.b0(this).Q(R.raw.star_premium_2, 36, bm.V2(fi6.a0(null, null, 2131743318, r))) : m41.b0(this).K(R.raw.star_premium_2, bm.V2(fi6.a0(null, null, 2131743318, r)), fi6.M0(2131743317, null), new oi5(this, (byte) 2))).j();
                    return;
                }
                gj5 gj5Var5 = (gj5) this.a0.f(j);
                if (gj5Var5 != null) {
                    this.h.c(gj5Var5);
                } else {
                    int i4 = this.L;
                    if (i4 != 0 && this.a0.m() == i4) {
                        return;
                    }
                    if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fi6.M0(R.string.AppName, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = fi6.M0(2131744928, null);
                        alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                        showDialog(deVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.S && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = bf2.w(4, M02);
                                de deVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    deVar3.S = fi6.M0(2131754454, null);
                                    deVar3.U = fi6.M0(2131754453, null);
                                    alertDialog$Builder2.j(fi6.M0(2131754459, null), new s64(this, user, (byte) 7));
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                } else {
                                    deVar3.U = fi6.M0(2131752541, null);
                                    alertDialog$Builder2.j(fi6.M0(2131747473, null), null);
                                }
                                showDialog(deVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    m41.b0(this).t(fi6.M0(2131753095, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().j4(user, !this.U, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().b4((TLRPC.Chat) object, !this.U);
                    }
                    gj5 gj5Var6 = new gj5(this.f.r.getContext(), object);
                    this.h.a(gj5Var6);
                    gj5Var6.setOnClickListener(this);
                }
                y0();
                if (this.U || this.T) {
                    bm.H3(this.f.r);
                } else {
                    n0();
                }
                if (this.f.r.length() > 0) {
                    this.f.r.setText((CharSequence) null);
                }
            }
        }
    }

    public final void r0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        ti5 ti5Var = this.y;
        if (ti5Var != null) {
            ti5Var.f(i, arrayList);
        }
        finishFragment();
    }

    public final boolean t0() {
        boolean i = this.a0.i();
        boolean z = this.S;
        int i2 = this.N;
        if (!i || i2 == 2 || !z) {
            long j = this.H;
            if (!z) {
                if (i2 == 2) {
                    ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i3)))));
                    }
                    ij7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                        tL_channels_inviteToChannel.channel = messagesController.h1(j);
                        tL_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new af7((Object) messagesController, (Object) tL_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(ov7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new gw1(bundle), true);
                    return true;
                }
                if (this.F) {
                    if (z) {
                        r0(0);
                        return true;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < this.a0.m(); i4++) {
                        arrayList2.add(Long.valueOf(this.a0.j(i4)));
                    }
                    if (this.P || this.Q) {
                        ui5 ui5Var = this.x;
                        if (ui5Var != null) {
                            ui5Var.b(arrayList2, this.Y != null, this.Z != null);
                        }
                        finishFragment();
                        return true;
                    }
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i5 = 0; i5 < size; i5++) {
                        jArr[i5] = ((Long) arrayList2.get(i5)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.O);
                    presentFragment(new ej5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = fi6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                de deVar = alertDialog$Builder.a;
                deVar.S = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.a0.m(); i6++) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i6)));
                    if (X1 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(by2.m(0, X1.first_name, X1.last_name));
                        sb.append("**");
                    }
                }
                ij7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.I;
                }
                TLRPC.Chat M0 = messagesController2.M0(Long.valueOf(j));
                if (this.a0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(fi6.G(this.a0.m(), "AddManyMembersAlertNamesText", M0 != null ? M0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.a0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new whc(bm.o()), indexOf, format.length() + indexOf, 33);
                    }
                    deVar.U = spannableStringBuilder;
                } else {
                    deVar.U = bm.V2(fi6.a0(null, null, 2131754392, sb, M0 != null ? M0.title : ""));
                }
                dj2[] dj2VarArr = new dj2[1];
                if (!bf2.T(M0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    dj2 dj2Var = new dj2(1, this.resourceProvider, getParentActivity());
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackground(vxb.K0(false));
                    dj2VarArr[0].setMultiline(true);
                    if (this.a0.m() == 1) {
                        dj2VarArr[0].e(bm.V2(fi6.a0(null, null, 2131754386, klc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                    } else {
                        dj2VarArr[0].e(fi6.M0(2131754391, null), "", true, false, false);
                    }
                    dj2VarArr[0].setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    linearLayout.addView(dj2VarArr[0], x2f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fi6.M0(2131754479, null), new s64(this, dj2VarArr, (byte) 8));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                showDialog(deVar);
                return true;
            }
        }
        return false;
    }

    public final void u0(ArrayList arrayList, boolean z, boolean z2) {
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        qi5 qi5Var = this.h;
        if (qi5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        gj5 gj5Var = this.Y;
        if (z) {
            if (gj5Var == null) {
                gj5 gj5Var2 = new gj5(getParentActivity(), "premium");
                this.Y = gj5Var2;
                this.h.a(gj5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (gj5Var != null) {
            qi5Var.c(gj5Var);
            this.Y = null;
        }
        gj5 gj5Var3 = this.Z;
        if (z2) {
            if (gj5Var3 == null) {
                gj5 gj5Var4 = new gj5(getParentActivity(), "miniApps");
                this.Z = gj5Var4;
                this.h.a(gj5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (gj5Var3 != null) {
            this.h.c(gj5Var3);
            this.Z = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            Object M0 = longValue < 0 ? getMessagesController().M0(Long.valueOf(-longValue)) : getMessagesController().X1(l);
            if (M0 != null) {
                gj5 gj5Var5 = new gj5(getParentActivity(), M0);
                this.h.a(gj5Var5);
                gj5Var5.setOnClickListener(this);
            }
        }
        pu4 pu4Var = this.h.d;
        AnimatorSet animatorSet = pu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pu4Var.a.setupEndValues();
            pu4Var.a.cancel();
        }
        bm.Y3(this.n);
    }

    public final void v0(int i) {
        if (this.isPaused) {
            return;
        }
        bm.L(this.n, new f33((Object) this, i, (byte) 17));
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i != 3) {
            if (i == 4) {
                j0();
                l0();
                return;
            }
            return;
        }
        int paddingTop = this.n.getPaddingTop();
        m0();
        mu4 mu4Var = this.f;
        ob4 ob4Var2 = this.b;
        mu4Var.setTranslationY(ob4Var2.f);
        l0();
        this.e.setTranslationY(bm.M(48.0f) + ob4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((on0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    public final void w0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void x0() {
        xi5 xi5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(fi6.M0(2131754389, null));
            return;
        }
        if (this.S || ((xi5Var = this.w) != null && xi5Var.H == 0)) {
            n7Var.setHint(fi6.M0(2131745409, null));
            return;
        }
        if (this.P || this.Q) {
            n7Var.setHint(fi6.M0(2131745408, null));
        } else if (this.R) {
            n7Var.setHint(fi6.M0(2131747998, null));
        } else {
            n7Var.setHint(fi6.M0(2131745229, null));
        }
    }

    public final void y0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(fi6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(fi6.a0(null, null, 2131748337, fi6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(fi6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i == 2 || !z2) {
            return;
        }
        if (this.F && this.b0.isEmpty()) {
            this.E.e(false, true);
            this.F = false;
        } else {
            if (this.F || this.b0.isEmpty()) {
                return;
            }
            this.E.e(true, true);
            this.F = true;
        }
    }

    public final void z0() {
        try {
            ag9 ag9Var = this.n;
            if (ag9Var != null) {
                ag9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            qi5 qi5Var = this.h;
            if (qi5Var == null || qi5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof gj5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // bcd
    public final void Q() {
    }

    public void s0(HashSet hashSet) {
    }

    @Override // bcd
    public final void x() {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
