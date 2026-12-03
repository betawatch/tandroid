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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public mm0 V;
    public o25 W;
    public ei2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final dn0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final pi9 e;
    public qic f;
    public h54 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public sw8 x;
    public boolean y;

    public yi9(long j, String str, long j2, stb stbVar) {
        super(null);
        this.a = new dn0(0, this, k63.h, 380L, false);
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
        qfcVar.setFadingEdgeLength(pl.M(24.0f));
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.s.setTranslationY((-pl.M(52.0f)) * f);
            ss4.d(this.r, f);
        }
    }

    public final void Z(hi9 hi9Var, boolean z) {
        int M = pl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        hm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(pl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(hi9Var, sye.c(40.0f, -2));
        frameLayout.setOnClickListener(new xs8(hi9Var, (byte) 8));
        d5f.a(frameLayout);
        this.F.addView(frameLayout, sye.t(-2, -2, 16, 0, 0, z ? 0 : -4, 0));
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
        return (pi9Var.z || pi9Var.A || !(this.h.getLayoutManager() instanceof w86) || (M0 = ((w86) this.h.getLayoutManager()).M0()) == -1 || M0 < pi9Var.e.size() - 1) ? false : true;
    }

    public final void c0() {
        if (this.Y) {
            this.simpleActionBar.U(true, true);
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
        ira a = this.simpleActionBar.C().a(0, R.drawable.outline_header_search);
        this.J = a;
        a.setVisibility(8);
        ira iraVar = this.J;
        iraVar.N();
        iraVar.E0 = new p20(this, (byte) 20);
        this.J.setSearchFieldHint(qf6.M0(2131749945, null));
        psa psaVar = new psa(context, null);
        uub.h(wtb.a7, getResourceProvider(), psaVar);
        this.fragmentView = psaVar;
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        h54 h54Var = new h54(this, new rn8(this, (byte) 9), new wh9(this), new zf8(this, (byte) 18), (byte) 2);
        this.h = h54Var;
        h54Var.g3.r = false;
        final byte b2 = 3;
        h54Var.setSpanCount(3);
        this.h.j(new mu7(this, (byte) 12));
        psaVar.addView(this.h, sye.e(-1, -1, es7.D1));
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
        psaVar.addView(this.x, sye.e(-1, -1, es7.D1));
        pi9 pi9Var = this.e;
        if (pi9Var.e.isEmpty() && !pi9Var.z && pi9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        psaVar.addView(view, sye.e(-1, 0, 48));
        baseSimpleGlass.j(psaVar, this.h, this.simpleActionBar, this.resourceProvider);
        jm0 jm0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        bi9 bi9Var = new bi9(this.currentAccount, this.resourceProvider, context);
        hm0 c = jm0Var.c(bi9Var, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.s(pl.M(23.0f));
        c.r(pl.M(6.0f));
        bi9Var.setBackground(c);
        d5f.a(bi9Var);
        bi9Var.setOnClickListener(new w29(this, bi9Var, (byte) 4));
        bi9Var.setOnWidthChanged(new nh9(this, b));
        this.simpleActionBar.addView(bi9Var, sye.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(bi9Var);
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
        psaVar.addView(this.E, sye.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pl.M(4.0f), 0, pl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final ei2 ei2Var = new ei2(24, this.resourceProvider, context);
        this.X = ei2Var;
        ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(pi9Var.m(), false);
        ei2Var.setDrawBackgroundAsArc(10);
        ei2Var.setTranslationX(pl.M(4.0f));
        ei2Var.setScaleX(0.8f);
        ei2Var.setScaleY(0.8f);
        linearLayout2.addView(ei2Var, sye.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = wtb.G6;
        uub.X(textView, i, this.resourceProvider);
        zt2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        int M = pl.M(20.0f);
        int i2 = wtb.Fi;
        int p1 = wtb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(wtb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        View view3 = this.s;
        hm0 c2 = jm0Var.c(view3, null, false);
        c2.q(h0e.l(this.resourceProvider));
        c2.r(pl.M(8.0f));
        c2.s(pl.M(20.0f));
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
                            ei2Var.a(pi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final yi9 yi9Var = this.b;
                        pi9 pi9Var3 = yi9Var.e;
                        if (yi9Var.Y) {
                            dy5 K = dy5.K(yi9Var, yi9Var.H);
                            K.b(R.drawable.menu_sort_value, qf6.M0(2131745850, null), new mh9(yi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, qf6.M0(2131745854, null), new mh9(yi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, qf6.M0(2131745852, null), new mh9(yi9Var, (byte) 3), false);
                            boolean h = pi9Var3.h();
                            int i3 = (pi9Var3.f() ? 1 : 0) + (pi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final uu8 uu8Var = new uu8((Object) yi9Var, (Object) K, (Object) ei2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && pi9Var3.h()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749393, null), pi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.g()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749395, null), pi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.f()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749392, null), pi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, pl.M(-8.0f));
                            yi9Var.q0(yi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(linearLayout2, sye.c(-1.0f, -2));
        d5f.b(this.s, 0.04f, 1.5f);
        psaVar.addView(this.s, sye.e(-2, 56, 81));
        if (!pi9Var.g() || (!pi9Var.h() && !pi9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        View view4 = this.r;
        hm0 c3 = jm0Var.c(view4, null, false);
        c3.q(h0e.l(this.resourceProvider));
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        view4.setBackground(c3);
        psaVar.addView(this.r, sye.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new no2(R.drawable.msg_clearcache, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        uub.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(pl.o());
        this.w.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = pl.M(22.0f);
        int p12 = wtb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(wtb.i0(M2, M2, M2, M2, 0, p12, p12));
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
        this.r.addView(this.w, sye.c(-1.0f, -2));
        this.r.setVisibility(8);
        d5f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = pl.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        hm0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(pl.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.outline_header_search);
        uub.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, sye.c(40.0f, 40));
        frameLayout3.setContentDescription(qf6.M0(2131745548, null));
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
        d5f.a(frameLayout3);
        this.F.addView(frameLayout3, sye.t(-2, -2, 16, 0, 0, -4, 0));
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
                            ei2Var.a(pi9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final yi9 yi9Var = this.b;
                        pi9 pi9Var3 = yi9Var.e;
                        if (yi9Var.Y) {
                            dy5 K = dy5.K(yi9Var, yi9Var.H);
                            K.b(R.drawable.menu_sort_value, qf6.M0(2131745850, null), new mh9(yi9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, qf6.M0(2131745854, null), new mh9(yi9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, qf6.M0(2131745852, null), new mh9(yi9Var, (byte) 3), false);
                            boolean h = pi9Var3.h();
                            int i3 = (pi9Var3.f() ? 1 : 0) + (pi9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final uu8 uu8Var = new uu8((Object) yi9Var, (Object) K, (Object) ei2Var, (Object) a8VarArr, (byte) 11);
                            if (i3 > 1 && pi9Var3.h()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b32;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749393, null), pi9Var3.t);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.g()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b42;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749395, null), pi9Var3.s);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && pi9Var3.f()) {
                                K.h(new Runnable() { // from class: vh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        uu8 uu8Var2 = uu8Var;
                                        yi9 yi9Var2 = yi9Var;
                                        switch (b6) {
                                            case 0:
                                                pi9 pi9Var4 = yi9Var2.e;
                                                pi9Var4.r(pi9Var4.s, !pi9Var4.t, pi9Var4.u);
                                                uu8Var2.run();
                                                break;
                                            case 1:
                                                pi9 pi9Var5 = yi9Var2.e;
                                                pi9Var5.r(!pi9Var5.s, pi9Var5.t, pi9Var5.u);
                                                uu8Var2.run();
                                                break;
                                            default:
                                                pi9 pi9Var6 = yi9Var2.e;
                                                pi9Var6.r(pi9Var6.s, pi9Var6.t, !pi9Var6.u);
                                                uu8Var2.run();
                                                break;
                                        }
                                    }
                                }, qf6.M0(2131749392, null), pi9Var3.u);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, pl.M(-8.0f));
                            yi9Var.q0(yi9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        hi9 hi9Var3 = new hi9(this.resourceProvider, context, true);
        this.I = hi9Var3;
        hi9Var3.setValue(qf6.M0(2131750340, null));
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
        hi9Var4.setValue(qf6.M0(2131750341, null));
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
        hi9Var5.setValue(qf6.M0(2131750333, null));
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
        psaVar.addView(mm4Var, sye.c(-1.0f, -1));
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
            pl.r(this.L);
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
        ei2 ei2Var = this.X;
        if (ei2Var != null) {
            ei2Var.a(pi9Var.m(), true);
        }
        pi9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            pi9 pi9Var = this.e;
            if (pi9Var.g.isEmpty()) {
                return;
            }
            dy5 dy5Var = new dy5(this, this.I, false, false);
            dy5Var.t = false;
            byte b = 1;
            dy5Var.j0 = true;
            dy5Var.d0(0.0f, pl.M(-8.0f));
            dy5Var.c0 = true;
            dy5Var.p = new jo1(dy5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.g);
            Collections.sort(arrayList, new qh9(this, b));
            h54 h54Var = new h54(this, new rh9(this, strArr, arrayList, b), new sh9(this, r13, b), null, (byte) 3);
            h54Var.g3.r = false;
            qfc[] qfcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            aw3 aw3Var = new aw3(context, this.resourceProvider);
            aw3Var.setTextSize(1, 16.0f);
            aw3Var.setInputType(573441);
            aw3Var.setRawInputType(573441);
            uub.D(aw3Var, wtb.A6, this.resourceProvider);
            uub.l(aw3Var, 30, wtb.G6, this.resourceProvider);
            aw3Var.setCursorSize(pl.M(19.0f));
            aw3Var.setCursorWidth(1.5f);
            aw3Var.setHint(qf6.M0(2131749948, null));
            uub.X(aw3Var, wtb.E8, this.resourceProvider);
            aw3Var.setBackground(null);
            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            aw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                dy5Var.r(frameLayout, sye.o(-1, 44));
                dy5Var.k();
            }
            if (!pi9Var.k.isEmpty()) {
                dy5Var.b(R.drawable.msg_select, qf6.M0(2131745382, null), new th9(this, qfcVarArr, dy5Var, b), false);
            }
            dy5Var.q(h54Var);
            q0(this.I, dy5Var);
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
            dy5 dy5Var = new dy5(this, this.M, false, false);
            dy5Var.t = false;
            dy5Var.j0 = true;
            dy5Var.d0(0.0f, pl.M(-8.0f));
            dy5Var.c0 = true;
            dy5Var.p = new jo1(dy5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.h);
            Collections.sort(arrayList, new qh9(this, (byte) 0));
            h54 h54Var = new h54(this, new rh9(this, strArr, arrayList, 0 == true ? 1 : 0), new sh9(this, r13, 0 == true ? 1 : 0), null, (byte) 4);
            h54Var.g3.r = false;
            qfc[] qfcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            aw3 aw3Var = new aw3(context, this.resourceProvider);
            aw3Var.setTextSize(1, 16.0f);
            aw3Var.setInputType(573441);
            aw3Var.setRawInputType(573441);
            uub.D(aw3Var, wtb.A6, this.resourceProvider);
            uub.l(aw3Var, 30, wtb.G6, this.resourceProvider);
            aw3Var.setCursorSize(pl.M(19.0f));
            aw3Var.setCursorWidth(1.5f);
            aw3Var.setHint(qf6.M0(2131749948, null));
            uub.X(aw3Var, wtb.E8, this.resourceProvider);
            aw3Var.setBackground(null);
            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            aw3Var.addTextChangedListener(new qz(strArr, h54Var, 0 == true ? 1 : 0, (byte) 14));
            if (arrayList.size() > 8) {
                dy5Var.r(frameLayout, sye.o(-1, 44));
                dy5Var.k();
            }
            if (!pi9Var.l.isEmpty()) {
                dy5Var.b(R.drawable.msg_select, qf6.M0(2131745382, null), new th9(this, qfcVarArr, dy5Var, objArr == true ? 1 : 0), false);
            }
            dy5Var.q(h54Var);
            q0(this.M, dy5Var);
        }
    }

    public final void g0(bi9 bi9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        dy5 K = dy5.K(this, bi9Var);
        bi9Var.b(K, new nh9(this, (byte) 2), new bb8((Object) this, (Object) bi9Var, (Object) K, (byte) 23));
    }

    public final void h0(Context context) {
        if (this.Y) {
            pi9 pi9Var = this.e;
            if (pi9Var.i.isEmpty()) {
                return;
            }
            dy5 dy5Var = new dy5(this, this.N, false, false);
            dy5Var.t = false;
            dy5Var.j0 = true;
            dy5Var.d0(0.0f, pl.M(-8.0f));
            dy5Var.c0 = true;
            dy5Var.p = new jo1(dy5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(pi9Var.i);
            Collections.sort(arrayList, new qh9(this, (byte) 2));
            byte b = 3;
            h54 h54Var = new h54(this, new rh9(this, strArr, arrayList, b), new sh9(this, r14, b), null, (byte) 5);
            h54Var.g3.r = false;
            qfc[] qfcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            aw3 aw3Var = new aw3(context, this.resourceProvider);
            aw3Var.setTextSize(1, 16.0f);
            aw3Var.setInputType(573441);
            aw3Var.setRawInputType(573441);
            uub.D(aw3Var, wtb.A6, this.resourceProvider);
            uub.l(aw3Var, 30, wtb.G6, this.resourceProvider);
            aw3Var.setCursorSize(pl.M(19.0f));
            aw3Var.setCursorWidth(1.5f);
            aw3Var.setHint(qf6.M0(2131749948, null));
            uub.X(aw3Var, wtb.E8, this.resourceProvider);
            aw3Var.setBackground(null);
            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            aw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                dy5Var.r(frameLayout, sye.o(-1, 44));
                dy5Var.k();
            }
            if (!pi9Var.m.isEmpty()) {
                dy5Var.b(R.drawable.msg_select, qf6.M0(2131745382, null), new th9(this, qfcVarArr, dy5Var, (byte) 2), false);
            }
            dy5Var.q(h54Var);
            q0(this.N, dy5Var);
        }
    }

    public final /* synthetic */ void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(pl.M(6.0f) + num.intValue());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && mo2.h(getThemedColor(wtb.a7)) > 0.699999988079071d;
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
                dy5 dy5Var = new dy5(this, this.G, false, false);
                dy5Var.t = false;
                dy5Var.j0 = true;
                dy5Var.d0(0.0f, pl.M(-8.0f));
                dy5Var.c0 = true;
                dy5Var.p = new jo1(dy5Var, (byte) 5);
                String[] strArr = {""};
                byte b = 2;
                h54 h54Var = new h54(this, new rh9(this, strArr, a0, b), new sh9(this, r12, b), null, (byte) 1);
                h54Var.g3.r = false;
                qfc[] qfcVarArr = {h54Var};
                o0(h54Var);
                if (a0.size() > 8) {
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.smiles_inputsearch);
                    uub.s(imageView, wtb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                    aw3 aw3Var = new aw3(parentActivity, this.resourceProvider);
                    aw3Var.setTextSize(1, 16.0f);
                    aw3Var.setInputType(573441);
                    aw3Var.setRawInputType(573441);
                    uub.D(aw3Var, wtb.A6, this.resourceProvider);
                    uub.l(aw3Var, 30, wtb.G6, this.resourceProvider);
                    aw3Var.setCursorSize(pl.M(19.0f));
                    aw3Var.setCursorWidth(1.5f);
                    aw3Var.setHint(qf6.M0(2131749948, null));
                    uub.X(aw3Var, wtb.E8, this.resourceProvider);
                    aw3Var.setBackground(null);
                    frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                    aw3Var.addTextChangedListener(new qz(strArr, h54Var, z, (byte) 12));
                    dy5Var.r(frameLayout, sye.o(-1, 44));
                    dy5Var.k();
                }
                dy5Var.q(h54Var);
                q0(this.G, dy5Var);
            }
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == ygc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == ygc.h(this.currentAccount).e()) {
                c41 b0 = c41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = qf6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                u31 O = b0.O(document, M0, qf6.a0(null, null, 2131752861, x07.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                u31 O2 = c41.b0(this).O(tL_starGiftUnique.getDocument(), qf6.M0(2131752858, null), qf6.a0(null, null, 2131752859, vh3.r(this.currentAccount, j)));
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
        so5 so5Var = this.parentLayout;
        if (so5Var == null || !((ActionBarLayout) so5Var).b) {
            presentFragment(yh9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ly0) && z) {
                ((ly0) dialog).M0 = true;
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
                int f = ah7.s1(this.currentAccount).n4.w.f();
                if (arrayList.size() >= f) {
                    pl.C3(-3.0f, view, null);
                    c41.b0(this).Q(R.raw.chats_infotip, 36, qf6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                if (arrayList.size() <= 1) {
                    pl.C3(-3.0f, view, null);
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
        this.Z.setInterpolator(k63.h);
        this.Z.setDuration(420L);
        this.Z.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        bra braVar = this.simpleActionBar;
        if (braVar != null && braVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, pl.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, pl.n);
        if (this.h == null) {
            return;
        }
        int M = pl.M(40.0f) + dh0.h(this.P);
        int M2 = pl.M(47.0f);
        int i5 = -dh0.g(this.P);
        int i6 = (-dh0.g(this.Q)) - M2;
        pl.x3(this.h, pl.M(7.33f), i5, pl.M(7.33f), i6);
        this.h.setPadding(0, (pl.M(4.0f) + M) - i5, 0, (pl.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = pl.M(6.0f) + M;
        this.n.requestLayout();
        pl.x3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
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
        this.T.setInterpolator(k63.f);
        this.T.start();
    }

    public final void q0(hi9 hi9Var, dy5 dy5Var) {
        if (hi9Var.getParent() instanceof FrameLayout) {
            r0((FrameLayout) hi9Var.getParent(), hi9Var, true, dy5Var);
        } else {
            dy5Var.c0();
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, dy5 dy5Var) {
        kra simpleMenuOverlay = getSimpleMenuOverlay();
        o25 o25Var = this.W;
        if (o25Var == null) {
            o25Var = new o25(getBaseSimpleGlass(), this.V, this.resourceProvider, pl.M(6.0f));
            this.W = o25Var;
        }
        if (o25Var.f(frameLayout, view, z, simpleMenuOverlay, dy5Var)) {
            simpleMenuOverlay.setOnClosed(new dd(dy5Var.F, (byte) 5));
        } else {
            dy5Var.c0();
        }
    }

    public final void s0() {
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        this.G.setValue(size <= 1 ? qf6.M0(2131749967, null) : qf6.H(',', "Gift2ResaleFilterCollections", size));
    }

    public final void t0(boolean z) {
        sw8 sw8Var = this.x;
        if (sw8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        sw8Var.setVisibility(0);
        this.x.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(k63.h).setDuration(320L).setListener(new ai4((byte) 27, this, z)).start();
    }

    public final void u0() {
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = pl.M(47.0f) * f;
        this.E.setTranslationY((dh0.h(this.P) - pl.M(6.0f)) - M);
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
        braVar.setSubtitle(i <= 0 ? qf6.M0(2131749946, null) : qf6.H(',', "Gift2ListingsCount", i));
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
                str2 = qf6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
