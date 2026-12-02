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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class yi9 extends e implements ta4 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public hi9 G;
    public hi9 H;
    public hi9 I;
    public ira J;
    public String K;
    public final mh9 L;
    public hi9 M;
    public hi9 N;
    public mm4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public lm0 V;
    public n25 W;
    public di2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final cn0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final pi9 e;
    public qic f;
    public g54 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public sw8 x;
    public boolean y;

    public yi9(long j, String str, long j2, stb stbVar) {
        super(null);
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.L = new mh9(this, (byte) 0);
        this.U = 1.0f;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = stbVar;
        pi9 pi9Var = new pi9(this.currentAccount, j2, new nh9(this, 1 == true ? 1 : 0));
        boolean z = (j == 0 || j == ygc.h(pi9Var.a).e()) ? false : true;
        pi9Var.w = z;
        if (z) {
            pi9Var.j();
        }
        this.e = pi9Var;
        pi9Var.o(false);
    }

    public static void o0(qfc qfcVar) {
        qfcVar.setVerticalFadingEdgeEnabled(true);
        qfcVar.setFadingEdgeLength(ol.M(24.0f));
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.s.setTranslationY((-ol.M(52.0f)) * f);
            rs4.d(this.r, f);
        }
    }

    public final void Z(hi9 hi9Var, boolean z) {
        int M = ol.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        gm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(ol.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(hi9Var, tye.c(40.0f, -2));
        frameLayout.setOnClickListener(new xs8(hi9Var, (byte) 8));
        e5f.a(frameLayout);
        this.F.addView(frameLayout, tye.t(-2, -2, 16, 0, 0, z ? 0 : -4, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = c3b.v(this.currentAccount, false).H;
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
        pi9 pi9Var = this.e;
        return (pi9Var.z || pi9Var.A || !(this.h.getLayoutManager() instanceof v86) || (M0 = ((v86) this.h.getLayoutManager()).M0()) == -1 || M0 < pi9Var.e.size() - 1) ? false : true;
    }

    public final void c0() {
        if (this.Y) {
            this.simpleActionBar.V(true, true);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [ph9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 8));
        w0();
        v0();
        final byte b = 0;
        c3b.v(this.currentAccount, false).U();
        ira a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.J = a;
        a.setVisibility(8);
        ira iraVar = this.J;
        iraVar.N();
        iraVar.E0 = new o20(this, (byte) 20);
        this.J.setSearchFieldHint(pf6.M0(2131749945, null));
        psa psaVar = new psa(context, null);
        vub.h(xtb.a7, getResourceProvider(), psaVar);
        this.fragmentView = psaVar;
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        g54 g54Var = new g54(this, new rn8(this, (byte) 9), new wh9(this), new zf8(this, (byte) 18), (byte) 2);
        this.h = g54Var;
        g54Var.g3.r = false;
        final byte b2 = 3;
        g54Var.setSpanCount(3);
        this.h.j(new mu7(this, (byte) 12));
        psaVar.addView(this.h, tye.e(-1, -1, es7.D1));
        sw8 sw8Var = new sw8(context, new View.OnClickListener(this) { // from class: ph9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yi9 yi9Var = this.b;
                switch (b3) {
                    case 0:
                        pi9 pi9Var = yi9Var.e;
                        pi9Var.l.clear();
                        pi9Var.k.clear();
                        pi9Var.m.clear();
                        pi9Var.p();
                        break;
                    case 1:
                        yi9Var.j0();
                        break;
                    case 2:
                        yi9Var.c0();
                        break;
                    default:
                        yi9Var.d0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.x = sw8Var;
        this.y = false;
        sw8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        psaVar.addView(this.x, tye.e(-1, -1, es7.D1));
        pi9 pi9Var = this.e;
        if (pi9Var.e.isEmpty() && !pi9Var.z && pi9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        psaVar.addView(view, tye.e(-1, 0, 48));
        baseSimpleGlass.j(psaVar, this.h, this.simpleActionBar, this.resourceProvider);
        im0 im0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        bi9 bi9Var = new bi9(this.currentAccount, this.resourceProvider, context);
        gm0 c = im0Var.c(bi9Var, null, false);
        c.q(i0e.l(this.resourceProvider));
        c.s(ol.M(23.0f));
        c.r(ol.M(6.0f));
        bi9Var.setBackground(c);
        e5f.a(bi9Var);
        bi9Var.setOnClickListener(new w29(this, bi9Var, (byte) 4));
        bi9Var.setOnWidthChanged(new nh9(this, b));
        this.simpleActionBar.addView(bi9Var, tye.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(bi9Var);
        this.V = i0e.l(this.resourceProvider);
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
        psaVar.addView(this.E, tye.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final di2 di2Var = new di2(24, this.resourceProvider, context);
        this.X = di2Var;
        di2Var.b(xtb.h7, xtb.j7, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(pi9Var.m(), false);
        di2Var.setDrawBackgroundAsArc(10);
        di2Var.setTranslationX(ol.M(4.0f));
        di2Var.setScaleX(0.8f);
        di2Var.setScaleY(0.8f);
        linearLayout2.addView(di2Var, tye.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = xtb.G6;
        vub.X(textView, i, this.resourceProvider);
        wt2.r(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, tye.t(-2, -2, 16, 9, 0, 0, 0));
        int M = ol.M(20.0f);
        int i2 = xtb.Fi;
        int p1 = xtb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(xtb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        View view3 = this.s;
        gm0 c2 = im0Var.c(view3, null, false);
        c2.q(i0e.l(this.resourceProvider));
        c2.r(ol.M(8.0f));
        c2.s(ol.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                final byte b3 = 0;
                final byte b4 = 1;
                switch (b) {
                    case 0:
                        pi9 pi9Var2 = this.b.e;
                        if (pi9Var2 != null) {
                            if (pi9Var2.m()) {
                                pi9Var2.r(true, true, true);
                            } else {
                                pi9Var2.r(true, false, false);
                            }
                            di2Var.a(pi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final yi9 yi9Var = this.b;
                        pi9 pi9Var3 = yi9Var.e;
                        if (yi9Var.Y) {
                            cy5 K = cy5.K(yi9Var, yi9Var.H);
                            K.b(R.drawable.menu_sort_value, pf6.M0(2131745853, null), new mh9(yi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, pf6.M0(2131745857, null), new mh9(yi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, pf6.M0(2131745855, null), new mh9(yi9Var, (byte) 3), false);
                            boolean h = pi9Var3.h();
                            int i3 = (pi9Var3.f() ? 1 : 0) + (pi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final vu8 vu8Var = new vu8((Object) yi9Var, (Object) K, (Object) di2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && pi9Var3.h()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749393, null), pi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.g()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749395, null), pi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.f()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749392, null), pi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, ol.M(-8.0f));
                            yi9Var.q0(yi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(linearLayout2, tye.c(-1.0f, -2));
        e5f.b(this.s, 0.04f, 1.5f);
        psaVar.addView(this.s, tye.e(-2, 56, 81));
        if (!pi9Var.g() || (!pi9Var.h() && !pi9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        View view4 = this.r;
        gm0 c3 = im0Var.c(view4, null, false);
        c3.q(i0e.l(this.resourceProvider));
        c3.r(ol.M(8.0f));
        c3.s(ol.M(22.0f));
        view4.setBackground(c3);
        psaVar.addView(this.r, tye.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new mo2(R.drawable.msg_clearcache, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) pf6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        vub.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(ol.o());
        this.w.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = ol.M(22.0f);
        int p12 = xtb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(xtb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ph9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b3 = b;
                yi9 yi9Var = this.b;
                switch (b3) {
                    case 0:
                        pi9 pi9Var2 = yi9Var.e;
                        pi9Var2.l.clear();
                        pi9Var2.k.clear();
                        pi9Var2.m.clear();
                        pi9Var2.p();
                        break;
                    case 1:
                        yi9Var.j0();
                        break;
                    case 2:
                        yi9Var.c0();
                        break;
                    default:
                        yi9Var.d0();
                        break;
                }
            }
        });
        this.r.addView(this.w, tye.c(-1.0f, -2));
        this.r.setVisibility(8);
        e5f.b(this.r, 0.05f, 1.5f);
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
        vub.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, tye.c(40.0f, 40));
        frameLayout3.setContentDescription(pf6.M0(2131745551, null));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: ph9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b3;
                yi9 yi9Var = this.b;
                switch (b32) {
                    case 0:
                        pi9 pi9Var2 = yi9Var.e;
                        pi9Var2.l.clear();
                        pi9Var2.k.clear();
                        pi9Var2.m.clear();
                        pi9Var2.p();
                        break;
                    case 1:
                        yi9Var.j0();
                        break;
                    case 2:
                        yi9Var.c0();
                        break;
                    default:
                        yi9Var.d0();
                        break;
                }
            }
        });
        e5f.a(frameLayout3);
        this.F.addView(frameLayout3, tye.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        final byte b4 = 1;
        hi9 hi9Var = new hi9(this.resourceProvider, context, true);
        this.G = hi9Var;
        Z(hi9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: ph9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b4;
                yi9 yi9Var = this.b;
                switch (b32) {
                    case 0:
                        pi9 pi9Var2 = yi9Var.e;
                        pi9Var2.l.clear();
                        pi9Var2.k.clear();
                        pi9Var2.m.clear();
                        pi9Var2.p();
                        break;
                    case 1:
                        yi9Var.j0();
                        break;
                    case 2:
                        yi9Var.c0();
                        break;
                    default:
                        yi9Var.d0();
                        break;
                }
            }
        });
        s0();
        hi9 hi9Var2 = new hi9(this.resourceProvider, context, true);
        this.H = hi9Var2;
        hi9Var2.setSorting(pi9Var.q);
        Z(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: oh9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view42) {
                final byte b32 = 0;
                final byte b42 = 1;
                switch (b4) {
                    case 0:
                        pi9 pi9Var2 = this.b.e;
                        if (pi9Var2 != null) {
                            if (pi9Var2.m()) {
                                pi9Var2.r(true, true, true);
                            } else {
                                pi9Var2.r(true, false, false);
                            }
                            di2Var.a(pi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final yi9 yi9Var = this.b;
                        pi9 pi9Var3 = yi9Var.e;
                        if (yi9Var.Y) {
                            cy5 K = cy5.K(yi9Var, yi9Var.H);
                            K.b(R.drawable.menu_sort_value, pf6.M0(2131745853, null), new mh9(yi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, pf6.M0(2131745857, null), new mh9(yi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, pf6.M0(2131745855, null), new mh9(yi9Var, (byte) 3), false);
                            boolean h = pi9Var3.h();
                            int i3 = (pi9Var3.f() ? 1 : 0) + (pi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final vu8 vu8Var = new vu8((Object) yi9Var, (Object) K, (Object) di2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && pi9Var3.h()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b32;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749393, null), pi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.g()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b42;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749395, null), pi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.f()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        vu8 vu8Var2 = vu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                vu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                vu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                vu8Var2.run();
                                                break;
                                        }
                                    }
                                }, pf6.M0(2131749392, null), pi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, ol.M(-8.0f));
                            yi9Var.q0(yi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        hi9 hi9Var3 = new hi9(this.resourceProvider, context, true);
        this.I = hi9Var3;
        hi9Var3.setValue(pf6.M0(2131750340, null));
        Z(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: xh9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b5 = b;
                Context context2 = context;
                yi9 yi9Var = this.b;
                switch (b5) {
                    case 0:
                        yi9Var.e0(context2);
                        break;
                    case 1:
                        yi9Var.f0(context2);
                        break;
                    default:
                        yi9Var.h0(context2);
                        break;
                }
            }
        });
        final byte b5 = 1;
        hi9 hi9Var4 = new hi9(this.resourceProvider, context, true);
        this.M = hi9Var4;
        hi9Var4.setValue(pf6.M0(2131750341, null));
        Z(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: xh9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b5;
                Context context2 = context;
                yi9 yi9Var = this.b;
                switch (b52) {
                    case 0:
                        yi9Var.e0(context2);
                        break;
                    case 1:
                        yi9Var.f0(context2);
                        break;
                    default:
                        yi9Var.h0(context2);
                        break;
                }
            }
        });
        hi9 hi9Var5 = new hi9(this.resourceProvider, context, true);
        this.N = hi9Var5;
        hi9Var5.setValue(pf6.M0(2131750333, null));
        Z(this.N, true);
        final byte b6 = 2;
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: xh9
            public final /* synthetic */ yi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b6;
                Context context2 = context;
                yi9 yi9Var = this.b;
                switch (b52) {
                    case 0:
                        yi9Var.e0(context2);
                        break;
                    case 1:
                        yi9Var.f0(context2);
                        break;
                    default:
                        yi9Var.h0(context2);
                        break;
                }
            }
        });
        mm4 mm4Var = new mm4(getParentActivity());
        this.O = mm4Var;
        psaVar.addView(mm4Var, tye.c(-1.0f, -1));
        n0(false, false);
        return psaVar;
    }

    public final void d0() {
        pi9 pi9Var = this.e;
        HashSet hashSet = pi9Var.l;
        HashSet hashSet2 = pi9Var.m;
        HashSet hashSet3 = pi9Var.k;
        boolean z = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z2 = pi9Var.s;
            boolean z3 = pi9Var.t;
            boolean z4 = pi9Var.u;
            pi9Var.j();
            boolean z5 = (z2 == pi9Var.s && z3 == pi9Var.t && z4 == pi9Var.u) ? false : true;
            pi9Var.s = z2;
            pi9Var.t = z3;
            pi9Var.u = z4;
            if (!z5 && TextUtils.isEmpty(pi9Var.c)) {
                z = true;
            }
        }
        if (this.simpleActionBar.N) {
            ol.r(this.L);
            this.K = null;
            this.simpleActionBar.w(true);
        }
        pi9Var.s(null);
        pi9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z) {
            pi9Var.s = pi9Var.g();
            pi9Var.t = pi9Var.h();
            pi9Var.u = pi9Var.f();
        } else {
            pi9Var.j();
        }
        di2 di2Var = this.X;
        if (di2Var != null) {
            di2Var.a(pi9Var.m(), true);
        }
        pi9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            pi9 pi9Var = this.e;
            if (pi9Var.g.isEmpty()) {
                return;
            }
            cy5 cy5Var = new cy5(this, this.I, false, false);
            cy5Var.t = false;
            byte b = 1;
            cy5Var.j0 = true;
            cy5Var.d0(0.0f, ol.M(-8.0f));
            cy5Var.c0 = true;
            cy5Var.p = new wo1(cy5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.g);
            Collections.sort(arrayList, new qh9(this, b));
            g54 g54Var = new g54(this, new rh9(this, strArr, arrayList, b), new sh9(this, r13, b), null, (byte) 3);
            g54Var.g3.r = false;
            qfc[] qfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            vub.s(imageView, xtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, tye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            vub.D(zv3Var, xtb.A6, this.resourceProvider);
            vub.l(zv3Var, 30, xtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(pf6.M0(2131749948, null));
            vub.X(zv3Var, xtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, tye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                cy5Var.r(frameLayout, tye.o(-1, 44));
                cy5Var.k();
            }
            if (!pi9Var.k.isEmpty()) {
                cy5Var.b(R.drawable.msg_select, pf6.M0(2131745385, null), new th9(this, qfcVarArr, cy5Var, b), false);
            }
            cy5Var.q(g54Var);
            q0(this.I, cy5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(Context context) {
        if (this.Y) {
            pi9 pi9Var = this.e;
            if (pi9Var.h.isEmpty()) {
                return;
            }
            Object[] objArr = 0;
            cy5 cy5Var = new cy5(this, this.M, false, false);
            cy5Var.t = false;
            cy5Var.j0 = true;
            cy5Var.d0(0.0f, ol.M(-8.0f));
            cy5Var.c0 = true;
            cy5Var.p = new wo1(cy5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.h);
            Collections.sort(arrayList, new qh9(this, (byte) 0));
            g54 g54Var = new g54(this, new rh9(this, strArr, arrayList, 0 == true ? 1 : 0), new sh9(this, r13, 0 == true ? 1 : 0), null, (byte) 4);
            g54Var.g3.r = false;
            qfc[] qfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            vub.s(imageView, xtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, tye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            vub.D(zv3Var, xtb.A6, this.resourceProvider);
            vub.l(zv3Var, 30, xtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(pf6.M0(2131749948, null));
            vub.X(zv3Var, xtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, tye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, 0 == true ? 1 : 0, (byte) 14));
            if (arrayList.size() > 8) {
                cy5Var.r(frameLayout, tye.o(-1, 44));
                cy5Var.k();
            }
            if (!pi9Var.l.isEmpty()) {
                cy5Var.b(R.drawable.msg_select, pf6.M0(2131745385, null), new th9(this, qfcVarArr, cy5Var, objArr == true ? 1 : 0), false);
            }
            cy5Var.q(g54Var);
            q0(this.M, cy5Var);
        }
    }

    public final void g0(bi9 bi9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        cy5 K = cy5.K(this, bi9Var);
        bi9Var.b(K, new nh9(this, (byte) 2), new bb8((Object) this, (Object) bi9Var, (Object) K, (byte) 23));
    }

    public final void h0(Context context) {
        if (this.Y) {
            pi9 pi9Var = this.e;
            if (pi9Var.i.isEmpty()) {
                return;
            }
            cy5 cy5Var = new cy5(this, this.N, false, false);
            cy5Var.t = false;
            cy5Var.j0 = true;
            cy5Var.d0(0.0f, ol.M(-8.0f));
            cy5Var.c0 = true;
            cy5Var.p = new wo1(cy5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.i);
            Collections.sort(arrayList, new qh9(this, (byte) 2));
            byte b = 3;
            g54 g54Var = new g54(this, new rh9(this, strArr, arrayList, b), new sh9(this, r14, b), null, (byte) 5);
            g54Var.g3.r = false;
            qfc[] qfcVarArr = {g54Var};
            o0(g54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            vub.s(imageView, xtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, tye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            zv3 zv3Var = new zv3(context, this.resourceProvider);
            zv3Var.setTextSize(1, 16.0f);
            zv3Var.setInputType(573441);
            zv3Var.setRawInputType(573441);
            vub.D(zv3Var, xtb.A6, this.resourceProvider);
            vub.l(zv3Var, 30, xtb.G6, this.resourceProvider);
            zv3Var.setCursorSize(ol.M(19.0f));
            zv3Var.setCursorWidth(1.5f);
            zv3Var.setHint(pf6.M0(2131749948, null));
            vub.X(zv3Var, xtb.E8, this.resourceProvider);
            zv3Var.setBackground(null);
            frameLayout.addView(zv3Var, tye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                cy5Var.r(frameLayout, tye.o(-1, 44));
                cy5Var.k();
            }
            if (!pi9Var.m.isEmpty()) {
                cy5Var.b(R.drawable.msg_select, pf6.M0(2131745385, null), new th9(this, qfcVarArr, cy5Var, (byte) 2), false);
            }
            cy5Var.q(g54Var);
            q0(this.N, cy5Var);
        }
    }

    public final /* synthetic */ void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(ol.M(6.0f) + num.intValue());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && lo2.h(getThemedColor(xtb.a7)) > 0.699999988079071d;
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
                cy5 cy5Var = new cy5(this, this.G, false, false);
                cy5Var.t = false;
                cy5Var.j0 = true;
                cy5Var.d0(0.0f, ol.M(-8.0f));
                cy5Var.c0 = true;
                cy5Var.p = new wo1(cy5Var, (byte) 5);
                String[] strArr = {""};
                byte b = 2;
                g54 g54Var = new g54(this, new rh9(this, strArr, a0, b), new sh9(this, r12, b), null, (byte) 1);
                g54Var.g3.r = false;
                qfc[] qfcVarArr = {g54Var};
                o0(g54Var);
                if (a0.size() > 8) {
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.smiles_inputsearch);
                    vub.s(imageView, xtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, tye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                    zv3 zv3Var = new zv3(parentActivity, this.resourceProvider);
                    zv3Var.setTextSize(1, 16.0f);
                    zv3Var.setInputType(573441);
                    zv3Var.setRawInputType(573441);
                    vub.D(zv3Var, xtb.A6, this.resourceProvider);
                    vub.l(zv3Var, 30, xtb.G6, this.resourceProvider);
                    zv3Var.setCursorSize(ol.M(19.0f));
                    zv3Var.setCursorWidth(1.5f);
                    zv3Var.setHint(pf6.M0(2131749948, null));
                    vub.X(zv3Var, xtb.E8, this.resourceProvider);
                    zv3Var.setBackground(null);
                    frameLayout.addView(zv3Var, tye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                    zv3Var.addTextChangedListener(new pz(strArr, g54Var, z, (byte) 12));
                    cy5Var.r(frameLayout, tye.o(-1, 44));
                    cy5Var.k();
                }
                cy5Var.q(g54Var);
                q0(this.G, cy5Var);
            }
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == ygc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == ygc.h(this.currentAccount).e()) {
                b41 b0 = b41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = pf6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                t31 O = b0.O(document, M0, pf6.a0(null, null, 2131752861, ny6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                t31 O2 = b41.b0(this).O(tL_starGiftUnique.getDocument(), pf6.M0(2131752858, null), pf6.a0(null, null, 2131752859, uh3.r(this.currentAccount, j)));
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
        yh9 yh9Var = new yh9(bundle, tL_starGiftUnique, j);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var == null || !((ActionBarLayout) ro5Var).b) {
            presentFragment(yh9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ky0) && z) {
                ((ky0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(yh9Var, false, z);
            }
        }
        qic qicVar = this.f;
        if (qicVar != null) {
            qicVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(qfc[] qfcVarArr, cec cecVar, View view) {
        Object obj = cecVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            pi9 pi9Var = this.e;
            ArrayList arrayList = new ArrayList(pi9Var.b);
            if (!arrayList.contains(Long.valueOf(j))) {
                int f = zg7.s1(this.currentAccount).l4.w.f();
                if (arrayList.size() >= f) {
                    ol.B3(-3.0f, view, null);
                    b41.b0(this).Q(R.raw.chats_infotip, 36, pf6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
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
            ArrayList arrayList2 = pi9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                pi9Var.g.clear();
                pi9Var.h.clear();
                pi9Var.i.clear();
                pi9Var.k.clear();
                pi9Var.l.clear();
                pi9Var.m.clear();
                pi9Var.j = 0L;
                pi9Var.n();
                pi9Var.p();
            }
            w0();
            s0();
            qfc qfcVar = qfcVarArr[0];
            if (qfcVar != null) {
                qfcVar.g3.O(true);
            }
        }
    }

    public final void m0(cec cecVar) {
        Object obj = cecVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            q0b q0bVar = new q0b(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            q0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            q0bVar.I2 = new wh9(this);
            showDialog(q0bVar);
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
        ofFloat.addUpdateListener(new uh9(this, (byte) 0));
        this.Z.setInterpolator(j63.h);
        this.Z.setDuration(420L);
        this.Z.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        bra braVar = this.simpleActionBar;
        if (braVar != null && braVar.getOccupyStatusBar()) {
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
            int p1 = xtb.p1(0.1f, getThemedColor(xtb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    xtb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    xtb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        ofFloat.addUpdateListener(new uh9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(j63.f);
        this.T.start();
    }

    public final void q0(hi9 hi9Var, cy5 cy5Var) {
        if (hi9Var.getParent() instanceof FrameLayout) {
            r0((FrameLayout) hi9Var.getParent(), hi9Var, true, cy5Var);
        } else {
            cy5Var.c0();
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, cy5 cy5Var) {
        kra simpleMenuOverlay = getSimpleMenuOverlay();
        n25 n25Var = this.W;
        if (n25Var == null) {
            n25Var = new n25(getBaseSimpleGlass(), this.V, this.resourceProvider, ol.M(6.0f));
            this.W = n25Var;
        }
        if (n25Var.f(frameLayout, view, z, simpleMenuOverlay, cy5Var)) {
            simpleMenuOverlay.setOnClosed(new cd(cy5Var.F, (byte) 5));
        } else {
            cy5Var.c0();
        }
    }

    public final void s0() {
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        this.G.setValue(size <= 1 ? pf6.M0(2131749967, null) : pf6.H(',', "Gift2ResaleFilterCollections", size));
    }

    public final void t0(boolean z) {
        sw8 sw8Var = this.x;
        if (sw8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        sw8Var.setVisibility(0);
        this.x.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(j63.h).setDuration(320L).setListener(new ai4((byte) 27, this, z)).start();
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
        bra braVar = this.simpleActionBar;
        if (braVar == null) {
            return;
        }
        int i = this.e.f;
        braVar.setSubtitle(i <= 0 ? pf6.M0(2131749946, null) : pf6.H(',', "Gift2ListingsCount", i));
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
            ArrayList arrayList2 = c3b.v(this.currentAccount, false).H;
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
                str2 = pf6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
