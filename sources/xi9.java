// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class xi9 extends e implements sa4 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public gi9 G;
    public gi9 H;
    public gi9 I;
    public hra J;
    public String K;
    public final lh9 L;
    public gi9 M;
    public gi9 N;
    public lm4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public lm0 V;
    public m25 W;
    public di2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final cn0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final oi9 e;
    public pic f;
    public g54 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public rw8 x;
    public boolean y;

    public xi9(long j, String str, long j2, rtb rtbVar) {
        super(null);
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.L = new lh9(this, (byte) 0);
        this.U = 1.0f;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = rtbVar;
        oi9 oi9Var = new oi9(this.currentAccount, j2, new mh9(this, 1 == true ? 1 : 0));
        boolean z = (j == 0 || j == xgc.h(oi9Var.a).e()) ? false : true;
        oi9Var.w = z;
        if (z) {
            oi9Var.j();
        }
        this.e = oi9Var;
        oi9Var.o(false);
    }

    public static void o0(pfc pfcVar) {
        pfcVar.setVerticalFadingEdgeEnabled(true);
        pfcVar.setFadingEdgeLength(ol.M(24.0f));
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            this.s.setTranslationY((-ol.M(52.0f)) * f);
            qs4.d(this.r, f);
        }
    }

    public final void Z(gi9 gi9Var, boolean z) {
        int M = ol.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        gm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(ol.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(gi9Var, sye.c(40.0f, -2));
        frameLayout.setOnClickListener(new ws8(gi9Var, (byte) 8));
        d5f.a(frameLayout);
        this.F.addView(frameLayout, sye.t(-2, -2, 16, 0, 0, z ? 0 : -4, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = b3b.v(this.currentAccount, false).H;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift instanceof TL_stars.TL_starGift) {
                if (this.e.b.contains(Long.valueOf(starGift.id))) {
                    arrayList.add(starGift);
                } else if (starGift.availability_resale > 0) {
                    arrayList2.add(starGift);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean b0() {
        int M0;
        oi9 oi9Var = this.e;
        return (oi9Var.z || oi9Var.A || !(this.h.getLayoutManager() instanceof u86) || (M0 = ((u86) this.h.getLayoutManager()).M0()) == -1 || M0 < oi9Var.e.size() - 1) ? false : true;
    }

    public final void c0() {
        if (this.Y) {
            this.simpleActionBar.V(true, true);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [oh9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 8));
        w0();
        v0();
        final byte b = 0;
        b3b.v(this.currentAccount, false).U();
        hra a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.J = a;
        a.setVisibility(8);
        hra hraVar = this.J;
        hraVar.N();
        hraVar.E0 = new o20(this, (byte) 20);
        this.J.setSearchFieldHint(of6.M0(2131749945, null));
        osa osaVar = new osa(context, null);
        uub.h(wtb.a7, getResourceProvider(), osaVar);
        this.fragmentView = osaVar;
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        g54 g54Var = new g54(this, new qn8(this, (byte) 9), new vh9(this), new yf8(this, (byte) 18), (byte) 2);
        this.h = g54Var;
        g54Var.g3.r = false;
        final byte b2 = 3;
        g54Var.setSpanCount(3);
        this.h.j(new lu7(this, (byte) 12));
        osaVar.addView(this.h, sye.e(-1, -1, ds7.D1));
        rw8 rw8Var = new rw8(context, new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xi9 xi9Var = this.b;
                switch (b3) {
                    case 0:
                        oi9 oi9Var = xi9Var.e;
                        oi9Var.l.clear();
                        oi9Var.k.clear();
                        oi9Var.m.clear();
                        oi9Var.p();
                        break;
                    case 1:
                        xi9Var.j0();
                        break;
                    case 2:
                        xi9Var.c0();
                        break;
                    default:
                        xi9Var.d0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.x = rw8Var;
        this.y = false;
        rw8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        osaVar.addView(this.x, sye.e(-1, -1, ds7.D1));
        oi9 oi9Var = this.e;
        if (oi9Var.e.isEmpty() && !oi9Var.z && oi9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        osaVar.addView(view, sye.e(-1, 0, 48));
        baseSimpleGlass.j(osaVar, this.h, this.simpleActionBar, this.resourceProvider);
        im0 im0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        ai9 ai9Var = new ai9(this.currentAccount, this.resourceProvider, context);
        gm0 c = im0Var.c(ai9Var, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.s(ol.M(23.0f));
        c.r(ol.M(6.0f));
        ai9Var.setBackground(c);
        d5f.a(ai9Var);
        ai9Var.setOnClickListener(new v29(this, ai9Var, (byte) 4));
        ai9Var.setOnWidthChanged(new mh9(this, b));
        this.simpleActionBar.addView(ai9Var, sye.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(ai9Var);
        this.V = h0e.l(this.resourceProvider);
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setOrientation(0);
        this.F.setClipChildren(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.E = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.E.setOverScrollMode(2);
        this.E.addView(this.F);
        this.E.setClipChildren(false);
        osaVar.addView(this.E, sye.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final di2 di2Var = new di2(24, this.resourceProvider, context);
        this.X = di2Var;
        di2Var.b(wtb.h7, wtb.j7, wtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(oi9Var.m(), false);
        di2Var.setDrawBackgroundAsArc(10);
        di2Var.setTranslationX(ol.M(4.0f));
        di2Var.setScaleX(0.8f);
        di2Var.setScaleY(0.8f);
        linearLayout2.addView(di2Var, sye.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = wtb.G6;
        uub.X(textView, i, this.resourceProvider);
        wt2.r(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        int M = ol.M(20.0f);
        int i2 = wtb.Fi;
        int p1 = wtb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(wtb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        View view3 = this.s;
        gm0 c2 = im0Var.c(view3, null, false);
        c2.q(h0e.l(this.resourceProvider));
        c2.r(ol.M(8.0f));
        c2.s(ol.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: nh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                final byte b3 = 0;
                final byte b4 = 1;
                switch (b) {
                    case 0:
                        oi9 oi9Var2 = this.b.e;
                        if (oi9Var2 != null) {
                            if (oi9Var2.m()) {
                                oi9Var2.r(true, true, true);
                            } else {
                                oi9Var2.r(true, false, false);
                            }
                            di2Var.a(oi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final xi9 xi9Var = this.b;
                        oi9 oi9Var3 = xi9Var.e;
                        if (xi9Var.Y) {
                            by5 K = by5.K(xi9Var, xi9Var.H);
                            K.b(R.drawable.menu_sort_value, of6.M0(2131745853, null), new lh9(xi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, of6.M0(2131745857, null), new lh9(xi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, of6.M0(2131745855, null), new lh9(xi9Var, (byte) 3), false);
                            boolean h = oi9Var3.h();
                            int i3 = (oi9Var3.f() ? 1 : 0) + (oi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final uu8 uu8Var = new uu8((Object) xi9Var, (Object) K, (Object) di2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && oi9Var3.h()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749393, null), oi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && oi9Var3.g()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749395, null), oi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && oi9Var3.f()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749392, null), oi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, ol.M(-8.0f));
                            xi9Var.q0(xi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(linearLayout2, sye.c(-1.0f, -2));
        d5f.b(this.s, 0.04f, 1.5f);
        osaVar.addView(this.s, sye.e(-2, 56, 81));
        if (!oi9Var.g() || (!oi9Var.h() && !oi9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        View view4 = this.r;
        gm0 c3 = im0Var.c(view4, null, false);
        c3.q(h0e.l(this.resourceProvider));
        c3.r(ol.M(8.0f));
        c3.s(ol.M(22.0f));
        view4.setBackground(c3);
        osaVar.addView(this.r, sye.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new mo2(R.drawable.msg_clearcache, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        uub.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(ol.o());
        this.w.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = ol.M(22.0f);
        int p12 = wtb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(wtb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b3 = b;
                xi9 xi9Var = this.b;
                switch (b3) {
                    case 0:
                        oi9 oi9Var2 = xi9Var.e;
                        oi9Var2.l.clear();
                        oi9Var2.k.clear();
                        oi9Var2.m.clear();
                        oi9Var2.p();
                        break;
                    case 1:
                        xi9Var.j0();
                        break;
                    case 2:
                        xi9Var.c0();
                        break;
                    default:
                        xi9Var.d0();
                        break;
                }
            }
        });
        this.r.addView(this.w, sye.c(-1.0f, -2));
        this.r.setVisibility(8);
        d5f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = ol.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        gm0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(ol.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.outline_header_search);
        uub.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, sye.c(40.0f, 40));
        frameLayout3.setContentDescription(of6.M0(2131745551, null));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b3;
                xi9 xi9Var = this.b;
                switch (b32) {
                    case 0:
                        oi9 oi9Var2 = xi9Var.e;
                        oi9Var2.l.clear();
                        oi9Var2.k.clear();
                        oi9Var2.m.clear();
                        oi9Var2.p();
                        break;
                    case 1:
                        xi9Var.j0();
                        break;
                    case 2:
                        xi9Var.c0();
                        break;
                    default:
                        xi9Var.d0();
                        break;
                }
            }
        });
        d5f.a(frameLayout3);
        this.F.addView(frameLayout3, sye.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        final byte b4 = 1;
        gi9 gi9Var = new gi9(this.resourceProvider, context, true);
        this.G = gi9Var;
        Z(gi9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b4;
                xi9 xi9Var = this.b;
                switch (b32) {
                    case 0:
                        oi9 oi9Var2 = xi9Var.e;
                        oi9Var2.l.clear();
                        oi9Var2.k.clear();
                        oi9Var2.m.clear();
                        oi9Var2.p();
                        break;
                    case 1:
                        xi9Var.j0();
                        break;
                    case 2:
                        xi9Var.c0();
                        break;
                    default:
                        xi9Var.d0();
                        break;
                }
            }
        });
        s0();
        gi9 gi9Var2 = new gi9(this.resourceProvider, context, true);
        this.H = gi9Var2;
        gi9Var2.setSorting(oi9Var.q);
        Z(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: nh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view42) {
                final byte b32 = 0;
                final byte b42 = 1;
                switch (b4) {
                    case 0:
                        oi9 oi9Var2 = this.b.e;
                        if (oi9Var2 != null) {
                            if (oi9Var2.m()) {
                                oi9Var2.r(true, true, true);
                            } else {
                                oi9Var2.r(true, false, false);
                            }
                            di2Var.a(oi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final xi9 xi9Var = this.b;
                        oi9 oi9Var3 = xi9Var.e;
                        if (xi9Var.Y) {
                            by5 K = by5.K(xi9Var, xi9Var.H);
                            K.b(R.drawable.menu_sort_value, of6.M0(2131745853, null), new lh9(xi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, of6.M0(2131745857, null), new lh9(xi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, of6.M0(2131745855, null), new lh9(xi9Var, (byte) 3), false);
                            boolean h = oi9Var3.h();
                            int i3 = (oi9Var3.f() ? 1 : 0) + (oi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final uu8 uu8Var = new uu8((Object) xi9Var, (Object) K, (Object) di2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && oi9Var3.h()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b32;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749393, null), oi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && oi9Var3.g()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b42;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749395, null), oi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && oi9Var3.f()) {
                                K.h(new Runnable() { // from class: uh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        uu8 uu8Var2 = uu8Var;
                                        xi9 xi9Var2 = xi9Var;
                                        switch (b6) {
                                            case 0:
                                                oi9 oi9Var4 = xi9Var2.e;
                                                oi9Var4.r(oi9Var4.s, !oi9Var4.t, oi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                oi9 oi9Var5 = xi9Var2.e;
                                                oi9Var5.r(!oi9Var5.s, oi9Var5.t, oi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                oi9 oi9Var6 = xi9Var2.e;
                                                oi9Var6.r(oi9Var6.s, oi9Var6.t, !oi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, of6.M0(2131749392, null), oi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, ol.M(-8.0f));
                            xi9Var.q0(xi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        gi9 gi9Var3 = new gi9(this.resourceProvider, context, true);
        this.I = gi9Var3;
        gi9Var3.setValue(of6.M0(2131750340, null));
        Z(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: wh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b5 = b;
                Context context2 = context;
                xi9 xi9Var = this.b;
                switch (b5) {
                    case 0:
                        xi9Var.e0(context2);
                        break;
                    case 1:
                        xi9Var.f0(context2);
                        break;
                    default:
                        xi9Var.h0(context2);
                        break;
                }
            }
        });
        final byte b5 = 1;
        gi9 gi9Var4 = new gi9(this.resourceProvider, context, true);
        this.M = gi9Var4;
        gi9Var4.setValue(of6.M0(2131750341, null));
        Z(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: wh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b5;
                Context context2 = context;
                xi9 xi9Var = this.b;
                switch (b52) {
                    case 0:
                        xi9Var.e0(context2);
                        break;
                    case 1:
                        xi9Var.f0(context2);
                        break;
                    default:
                        xi9Var.h0(context2);
                        break;
                }
            }
        });
        gi9 gi9Var5 = new gi9(this.resourceProvider, context, true);
        this.N = gi9Var5;
        gi9Var5.setValue(of6.M0(2131750333, null));
        Z(this.N, true);
        final byte b6 = 2;
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: wh9
            public final /* synthetic */ xi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b6;
                Context context2 = context;
                xi9 xi9Var = this.b;
                switch (b52) {
                    case 0:
                        xi9Var.e0(context2);
                        break;
                    case 1:
                        xi9Var.f0(context2);
                        break;
                    default:
                        xi9Var.h0(context2);
                        break;
                }
            }
        });
        lm4 lm4Var = new lm4(getParentActivity());
        this.O = lm4Var;
        osaVar.addView(lm4Var, sye.c(-1.0f, -1));
        n0(false, false);
        return osaVar;
    }

    public final void d0() {
        oi9 oi9Var = this.e;
        HashSet hashSet = oi9Var.l;
        HashSet hashSet2 = oi9Var.m;
        HashSet hashSet3 = oi9Var.k;
        boolean z = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z2 = oi9Var.s;
            boolean z3 = oi9Var.t;
            boolean z4 = oi9Var.u;
            oi9Var.j();
            boolean z5 = (z2 == oi9Var.s && z3 == oi9Var.t && z4 == oi9Var.u) ? false : true;
            oi9Var.s = z2;
            oi9Var.t = z3;
            oi9Var.u = z4;
            if (!z5 && TextUtils.isEmpty(oi9Var.c)) {
                z = true;
            }
        }
        if (this.simpleActionBar.N) {
            ol.r(this.L);
            this.K = null;
            this.simpleActionBar.w(true);
        }
        oi9Var.s(null);
        oi9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z) {
            oi9Var.s = oi9Var.g();
            oi9Var.t = oi9Var.h();
            oi9Var.u = oi9Var.f();
        } else {
            oi9Var.j();
        }
        di2 di2Var = this.X;
        if (di2Var != null) {
            di2Var.a(oi9Var.m(), true);
        }
        oi9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            oi9 oi9Var = this.e;
            if (oi9Var.g.isEmpty()) {
                return;
            }
            by5 by5Var = new by5(this, this.I, false, false);
            by5Var.t = false;
            byte b = 1;
            by5Var.j0 = true;
            by5Var.d0(0.0f, ol.M(-8.0f));
            by5Var.c0 = true;
            by5Var.p = new wo1(by5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(oi9Var.g);
            Collections.sort(arrayList, new ph9(this, b));
            g54 g54Var = new g54(this, new qh9(this, strArr, arrayList, b), new rh9(this, r13, b), null, (byte) 3);
            g54Var.g3.r = false;
            pfc[] pfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            uub.D(zv3Var, wtb.A6, this.resourceProvider);
            uub.l(zv3Var, 30, wtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(of6.M0(2131749948, null));
            uub.X(zv3Var, wtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                by5Var.r(frameLayout, sye.o(-1, 44));
                by5Var.k();
            }
            if (!oi9Var.k.isEmpty()) {
                by5Var.b(R.drawable.msg_select, of6.M0(2131745385, null), new sh9(this, pfcVarArr, by5Var, b), false);
            }
            by5Var.q(g54Var);
            q0(this.I, by5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(Context context) {
        if (this.Y) {
            oi9 oi9Var = this.e;
            if (oi9Var.h.isEmpty()) {
                return;
            }
            Object[] objArr = 0;
            by5 by5Var = new by5(this, this.M, false, false);
            by5Var.t = false;
            by5Var.j0 = true;
            by5Var.d0(0.0f, ol.M(-8.0f));
            by5Var.c0 = true;
            by5Var.p = new wo1(by5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(oi9Var.h);
            Collections.sort(arrayList, new ph9(this, (byte) 0));
            g54 g54Var = new g54(this, new qh9(this, strArr, arrayList, 0 == true ? 1 : 0), new rh9(this, r13, 0 == true ? 1 : 0), null, (byte) 4);
            g54Var.g3.r = false;
            pfc[] pfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            uub.D(zv3Var, wtb.A6, this.resourceProvider);
            uub.l(zv3Var, 30, wtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(of6.M0(2131749948, null));
            uub.X(zv3Var, wtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, 0 == true ? 1 : 0, (byte) 14));
            if (arrayList.size() > 8) {
                by5Var.r(frameLayout, sye.o(-1, 44));
                by5Var.k();
            }
            if (!oi9Var.l.isEmpty()) {
                by5Var.b(R.drawable.msg_select, of6.M0(2131745385, null), new sh9(this, pfcVarArr, by5Var, objArr == true ? 1 : 0), false);
            }
            by5Var.q(g54Var);
            q0(this.M, by5Var);
        }
    }

    public final void g0(ai9 ai9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        by5 K = by5.K(this, ai9Var);
        ai9Var.b(K, new mh9(this, (byte) 2), new ab8((Object) this, (Object) ai9Var, (Object) K, (byte) 23));
    }

    public final void h0(Context context) {
        if (this.Y) {
            oi9 oi9Var = this.e;
            if (oi9Var.i.isEmpty()) {
                return;
            }
            by5 by5Var = new by5(this, this.N, false, false);
            by5Var.t = false;
            by5Var.j0 = true;
            by5Var.d0(0.0f, ol.M(-8.0f));
            by5Var.c0 = true;
            by5Var.p = new wo1(by5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(oi9Var.i);
            Collections.sort(arrayList, new ph9(this, (byte) 2));
            byte b = 3;
            g54 g54Var = new g54(this, new qh9(this, strArr, arrayList, b), new rh9(this, r14, b), null, (byte) 5);
            g54Var.g3.r = false;
            pfc[] pfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            uub.D(zv3Var, wtb.A6, this.resourceProvider);
            uub.l(zv3Var, 30, wtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(of6.M0(2131749948, null));
            uub.X(zv3Var, wtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                by5Var.r(frameLayout, sye.o(-1, 44));
                by5Var.k();
            }
            if (!oi9Var.m.isEmpty()) {
                by5Var.b(R.drawable.msg_select, of6.M0(2131745385, null), new sh9(this, pfcVarArr, by5Var, (byte) 2), false);
            }
            by5Var.q(g54Var);
            q0(this.N, by5Var);
        }
    }

    public final /* synthetic */ void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(ol.M(6.0f) + num.intValue());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && lo2.h(getThemedColor(wtb.a7)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.Y) {
            ArrayList a0 = a0();
            if (a0.size() > 1 || this.e.b.size() > 1) {
                Activity parentActivity = getParentActivity();
                boolean z = false;
                by5 by5Var = new by5(this, this.G, false, false);
                by5Var.t = false;
                by5Var.j0 = true;
                by5Var.d0(0.0f, ol.M(-8.0f));
                by5Var.c0 = true;
                by5Var.p = new wo1(by5Var, (byte) 5);
                String[] strArr = {""};
                byte b = 2;
                g54 g54Var = new g54(this, new qh9(this, strArr, a0, b), new rh9(this, r12, b), null, (byte) 1);
                g54Var.g3.r = false;
                pfc[] pfcVarArr = {g54Var};
                o0(g54Var);
                if (a0.size() > 8) {
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.smiles_inputsearch);
                    uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                    zv3 zv3Var = new zv3(parentActivity, this.resourceProvider);
                    zv3Var.setTextSize(1, 16.0f);
                    zv3Var.setInputType(573441);
                    zv3Var.setRawInputType(573441);
                    uub.D(zv3Var, wtb.A6, this.resourceProvider);
                    uub.l(zv3Var, 30, wtb.G6, this.resourceProvider);
                    zv3Var.setCursorSize(ol.M(19.0f));
                    zv3Var.setCursorWidth(1.5f);
                    zv3Var.setHint(of6.M0(2131749948, null));
                    uub.X(zv3Var, wtb.E8, this.resourceProvider);
                    zv3Var.setBackground(null);
                    frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                    zv3Var.addTextChangedListener(new pz(strArr, g54Var, z, (byte) 12));
                    by5Var.r(frameLayout, sye.o(-1, 44));
                    by5Var.k();
                }
                by5Var.q(g54Var);
                q0(this.G, by5Var);
            }
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == xgc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == xgc.h(this.currentAccount).e()) {
                b41 b0 = b41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = of6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                t31 O = b0.O(document, M0, of6.a0(null, null, 2131752861, my6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                t31 O2 = b41.b0(this).O(tL_starGiftUnique.getDocument(), of6.M0(2131752858, null), of6.a0(null, null, 2131752859, uh3.r(this.currentAccount, j)));
                O2.s = false;
                O2.j();
            }
            this.O.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        xh9 xh9Var = new xh9(bundle, tL_starGiftUnique, j);
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || !((ActionBarLayout) qo5Var).b) {
            presentFragment(xh9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ky0) && z) {
                ((ky0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(xh9Var, false, z);
            }
        }
        pic picVar = this.f;
        if (picVar != null) {
            picVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(pfc[] pfcVarArr, bec becVar, View view) {
        Object obj = becVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            oi9 oi9Var = this.e;
            ArrayList arrayList = new ArrayList(oi9Var.b);
            if (!arrayList.contains(Long.valueOf(j))) {
                int f = yg7.s1(this.currentAccount).l4.w.f();
                if (arrayList.size() >= f) {
                    ol.B3(-3.0f, view, null);
                    b41.b0(this).Q(R.raw.chats_infotip, 36, of6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                if (arrayList.size() <= 1) {
                    ol.B3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            }
            ArrayList arrayList2 = oi9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                oi9Var.g.clear();
                oi9Var.h.clear();
                oi9Var.i.clear();
                oi9Var.k.clear();
                oi9Var.l.clear();
                oi9Var.m.clear();
                oi9Var.j = 0L;
                oi9Var.n();
                oi9Var.p();
            }
            w0();
            s0();
            pfc pfcVar = pfcVarArr[0];
            if (pfcVar != null) {
                pfcVar.g3.O(true);
            }
        }
    }

    public final void m0(bec becVar) {
        Object obj = becVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            p0b p0bVar = new p0b(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            p0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            p0bVar.I2 = new vh9(this);
            showDialog(p0bVar);
        }
    }

    public final void n0(boolean z, boolean z2) {
        if (this.Y == z) {
            return;
        }
        this.Y = z;
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        float f = z ? 0.0f : 1.0f;
        if (!z2) {
            this.R = f;
            u0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R, f);
        this.Z = ofFloat;
        ofFloat.addUpdateListener(new th9(this, (byte) 0));
        this.Z.setInterpolator(j63.h);
        this.Z.setDuration(420L);
        this.Z.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ara araVar = this.simpleActionBar;
        if (araVar != null && araVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, ol.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, ol.n);
        if (this.h == null) {
            return;
        }
        int M = ol.M(40.0f) + ch0.h(this.P);
        int M2 = ol.M(47.0f);
        int i5 = -ch0.g(this.P);
        int i6 = (-ch0.g(this.Q)) - M2;
        ol.w3(this.h, ol.M(7.33f), i5, ol.M(7.33f), i6);
        this.h.setPadding(0, (ol.M(4.0f) + M) - i5, 0, (ol.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = ol.M(6.0f) + M;
        this.n.requestLayout();
        ol.w3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
        ((FrameLayout.LayoutParams) this.s.getLayoutParams()).bottomMargin = this.Q;
        ((FrameLayout.LayoutParams) this.r.getLayoutParams()).bottomMargin = this.Q;
        this.s.requestLayout();
        this.r.requestLayout();
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int p1 = wtb.p1(0.1f, getThemedColor(wtb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    wtb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    wtb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        if (this.S == null) {
            return;
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, z ? 1.0f : 0.0f);
        this.T = ofFloat;
        ofFloat.addUpdateListener(new th9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(j63.f);
        this.T.start();
    }

    public final void q0(gi9 gi9Var, by5 by5Var) {
        if (gi9Var.getParent() instanceof FrameLayout) {
            r0((FrameLayout) gi9Var.getParent(), gi9Var, true, by5Var);
        } else {
            by5Var.c0();
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, by5 by5Var) {
        jra simpleMenuOverlay = getSimpleMenuOverlay();
        m25 m25Var = this.W;
        if (m25Var == null) {
            m25Var = new m25(getBaseSimpleGlass(), this.V, this.resourceProvider, ol.M(6.0f));
            this.W = m25Var;
        }
        if (m25Var.f(frameLayout, view, z, simpleMenuOverlay, by5Var)) {
            simpleMenuOverlay.setOnClosed(new cd(by5Var.F, (byte) 5));
        } else {
            by5Var.c0();
        }
    }

    public final void s0() {
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        this.G.setValue(size <= 1 ? of6.M0(2131749967, null) : of6.H(',', "Gift2ResaleFilterCollections", size));
    }

    public final void t0(boolean z) {
        rw8 rw8Var = this.x;
        if (rw8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        rw8Var.setVisibility(0);
        this.x.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(j63.h).setDuration(320L).setListener(new zh4((byte) 27, this, z)).start();
    }

    public final void u0() {
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = ol.M(47.0f) * f;
        this.E.setTranslationY((ch0.h(this.P) - ol.M(6.0f)) - M);
        this.E.setAlpha(1.0f - f);
        this.E.setVisibility(f >= 1.0f ? 8 : 0);
        float f2 = -M;
        this.h.setTranslationY(f2);
        this.n.setTranslationY(f2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ara araVar = this.simpleActionBar;
        if (araVar == null) {
            return;
        }
        int i = this.e.f;
        araVar.setSubtitle(i <= 0 ? of6.M0(2131749946, null) : of6.H(',', "Gift2ListingsCount", i));
    }

    public final void w0() {
        if (this.simpleActionBar == null) {
            return;
        }
        ArrayList arrayList = this.e.b;
        int size = arrayList.size();
        String str = null;
        String str2 = this.d;
        if (size == 1) {
            int i = 0;
            long longValue = ((Long) arrayList.get(0)).longValue();
            ArrayList arrayList2 = b3b.v(this.currentAccount, false).H;
            int size2 = arrayList2.size();
            while (true) {
                if (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (starGift.id == longValue && !TextUtils.isEmpty(starGift.title)) {
                        str = starGift.title;
                        break;
                    }
                } else if (longValue == this.c) {
                    str = str2;
                }
            }
        }
        if (str == null) {
            if (arrayList.size() != 1) {
                str2 = of6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
