// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zy9 extends FrameLayout implements ypd {
    public final LinearLayout H;
    public final ImageView I;
    public final io3 J;
    public final tqd K;
    public final FrameLayout L;
    public final ti9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final ax9 S;
    public final ax9 T;
    public final ax9 U;
    public final ax9 V;
    public final ax9 W;
    public final vv6 a;
    public final ArrayList a0;
    public final bqd b;
    public final ArrayList b0;
    public final View c;
    public final ArrayList c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public int e0;
    public final ImageView f;
    public int f0;
    public boolean g0;
    public final LinearLayout h;
    public final GradientDrawable h0;
    public final GradientDrawable i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public final ImageView n;
    public final ArrayList n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final ImageView r;
    public boolean r0;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final g22 y;

    public zy9(Context context, final vv6 vv6Var) {
        super(context);
        this.O = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.e0 = -1;
        this.f0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.a = vv6Var;
        bqd bqdVar = ((hb2) vv6Var.a).c;
        this.b = bqdVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = fqd.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{fqd.u0(i, bqdVar), fqd.q1(0.0f, fqd.u0(i, bqdVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, hyg.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{fqd.q1(0.0f, fqd.u0(i, bqdVar)), fqd.u0(i, bqdVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, hyg.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, hyg.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = fqd.Hl;
        int u0 = fqd.u0(i2, bqdVar);
        int u02 = fqd.u0(i2, bqdVar);
        int i3 = fqd.c6;
        Drawable X = fqd.X(u0, fqd.s(u02, fqd.u0(i3, bqdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new ex9(X));
        int i4 = fqd.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView, i4, bqdVar, mode);
        y4h.a(imageView);
        imageView.setContentDescription(oo6.M0(2131754874, null));
        imageView.setOnClickListener(new o30(vv6Var, (byte) 14));
        frameLayout.addView(imageView, hyg.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new ex9(Z));
        frameLayout.addView(linearLayout, hyg.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, -1);
        drd M = hrd.M(i3);
        imageView2.setBackground(d0);
        hrd.j(imageView2, d0, null, M, bqdVar);
        hrd.s(imageView2, i4, bqdVar, mode);
        y4h.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                vv6 vv6Var2 = vv6Var;
                switch (b2) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, hyg.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        f3a d02 = fqd.d0(fqd.u0(i3, bqdVar), 1, -1);
        drd M2 = hrd.M(i3);
        imageView3.setBackground(d02);
        hrd.j(imageView3, d02, null, M2, bqdVar);
        hrd.s(imageView3, i4, bqdVar, mode);
        y4h.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, hyg.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, hyg.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, hyg.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout3.addView(linearLayout2, hyg.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        hrd.s(imageView4, i4, bqdVar, mode);
        Drawable X2 = fqd.X(fqd.u0(i2, bqdVar), fqd.s(fqd.u0(i2, bqdVar), fqd.u0(i3, bqdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new ex9(X2));
        linearLayout2.addView(imageView4, hyg.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        y4h.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = fqd.Z(an.M(22.0f), fqd.u0(i, bqdVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new ex9(Z2));
        frameLayout4.addView(frameLayout5, hyg.e(-2, 44, 81));
        gh4 gh4Var = new gh4(context, (byte) 2);
        gh4Var.setClipToOutline(true);
        gh4Var.setOutlineProvider(new sk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        gh4Var.addView(linearLayout3);
        frameLayout5.addView(gh4Var, hyg.c(-1.0f, -1));
        g22 g22Var = new g22(context, 24);
        this.y = g22Var;
        g22Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        hrd.s(g22Var, i4, bqdVar, mode);
        f3a X3 = fqd.X(fqd.u0(i, bqdVar), fqd.u0(i3, bqdVar), an.M(20.0f), an.M(20.0f));
        drd M3 = hrd.M(i);
        drd M4 = hrd.M(i3);
        g22Var.setBackground(X3);
        hrd.j(g22Var, X3, M3, M4, bqdVar);
        g22Var.j(e22.e, false);
        linearLayout3.addView(g22Var, hyg.r(38, 38, 16));
        y4h.a(g22Var);
        g22Var.setContentDescription("Emoji");
        final byte b4 = 10;
        g22Var.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        a(R.drawable.iv_text, 1, false);
        a(R.drawable.iv_lists, 2, true);
        a(R.drawable.iv_table, 4, true);
        a(R.drawable.iv_math, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.I = imageView5;
        imageView5.setImageResource(R.drawable.outline_poll_attach_24);
        imageView5.setScaleType(scaleType);
        hrd.s(imageView5, i4, bqdVar, mode);
        f3a X4 = fqd.X(fqd.u0(i, bqdVar), fqd.u0(i3, bqdVar), an.M(20.0f), an.M(20.0f));
        drd M5 = hrd.M(i);
        drd M6 = hrd.M(i3);
        imageView5.setBackground(X4);
        hrd.j(imageView5, X4, M5, M6, bqdVar);
        linearLayout3.addView(imageView5, hyg.t(38, 38, 16, 2, 0, 0, 0));
        y4h.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, hyg.l(1.0f, 0, 44));
        tqd tqdVar = new tqd((byte) 14, context, this);
        this.K = tqdVar;
        tqdVar.setOrientation(0);
        tqdVar.setClipToPadding(false);
        tqdVar.setClipChildren(false);
        tqdVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(tqdVar, hyg.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(frameLayout6, hyg.e(80, 60, 81));
        ti9 ti9Var = new ti9(context);
        this.M = ti9Var;
        ti9Var.f(R.raw.group_pip_delete_icon, an.M(16.0f), an.M(16.0f), null);
        qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        ti9Var.setScaleType(scaleType);
        ti9Var.setColorFilter(new PorterDuffColorFilter(fqd.u0(i4, bqdVar), mode));
        Drawable Z3 = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(ti9Var, i2, Z3);
        ti9Var.setBackground(new ex9(Z3));
        frameLayout6.addView(ti9Var, hyg.e(-1, -1, q28.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new ex9(Z4));
        tqdVar.addView(frameLayout7, hyg.c(44.0f, -2));
        yy9 yy9Var = new yy9(this, context, (byte) 0);
        yy9Var.setHorizontalScrollBarEnabled(false);
        yy9Var.setClipToOutline(true);
        yy9Var.setOutlineProvider(new sk((byte) 14));
        frameLayout7.addView(yy9Var, hyg.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        yy9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        ax9 ax9Var = new ax9(R.drawable.iv_quote, bqdVar, context);
        this.W = ax9Var;
        ax9Var.c(i2);
        ax9Var.setContentDescription(oo6.M0(2131746004, null));
        final byte b6 = 0;
        ax9Var.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(ax9Var, hyg.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        ax9 ax9Var2 = new ax9(R.drawable.iv_button, bqdVar, context);
        this.T = ax9Var2;
        ax9Var2.c(i2);
        ax9Var2.setContentDescription(oo6.M0(2131745572, null));
        final byte b7 = 1;
        ax9Var2.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(ax9Var2, hyg.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z5 = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new ex9(Z5));
        tqdVar.addView(linearLayout5, hyg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ax9 ax9Var3 = new ax9(R.drawable.media_link_24, bqdVar, context);
        this.S = ax9Var3;
        ax9Var3.c(i2);
        ax9Var3.setContentDescription(oo6.M0(2131751667, null));
        final byte b8 = 2;
        ax9Var3.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(ax9Var3, hyg.r(38, 38, 16));
        ax9 ax9Var4 = new ax9(R.drawable.msg_calendar2, bqdVar, context);
        this.U = ax9Var4;
        ax9Var4.c(i2);
        ax9Var4.setContentDescription(oo6.M0(2131754857, null));
        final byte b9 = 3;
        ax9Var4.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(ax9Var4, hyg.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z6 = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new ex9(Z6));
        tqdVar.addView(linearLayout6, hyg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ax9 ax9Var5 = new ax9(R.drawable.iv_math, bqdVar, context);
        this.V = ax9Var5;
        ax9Var5.c(i2);
        ax9Var5.d();
        arrayList.add(ax9Var5);
        ax9Var5.setContentDescription(oo6.M0(2131754859, null));
        final byte b10 = 4;
        ax9Var5.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(ax9Var5, hyg.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z7 = fqd.Z(an.M(22.0f), fqd.u0(i2, bqdVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new ex9(Z7));
        tqdVar.addView(linearLayout7, 0, hyg.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        ax9 ax9Var6 = new ax9(R.drawable.input_ai, bqdVar, context);
        ax9Var6.setImageDrawable(new ud(context));
        ax9Var6.c(i2);
        ax9Var6.setContentDescription(oo6.M0(2131755003, null));
        final byte b11 = 5;
        ax9Var6.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(ax9Var6, hyg.r(38, 38, 16));
        io3 io3Var = new io3(this, context, bqdVar);
        this.J = io3Var;
        int i5 = fqd.Je;
        Drawable Z8 = fqd.Z(an.M(22.0f), fqd.u0(i5, bqdVar));
        f(io3Var, i5, Z8);
        io3Var.setBackground(new ex9(Z8));
        y4h.a(io3Var);
        linearLayout2.addView(io3Var, hyg.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        io3Var.setContentDescription("Send");
        final byte b12 = 6;
        io3Var.setOnClickListener(new View.OnClickListener() { // from class: vy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                vv6 vv6Var2 = vv6Var;
                switch (b22) {
                    case 0:
                        hb2 hb2Var = (hb2) vv6Var2.a;
                        hb2Var.N.c5();
                        hb2Var.u0();
                        break;
                    case 1:
                        ((hb2) vv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((hb2) vv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((hb2) vv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((hb2) vv6Var2.a).N.k4();
                        break;
                    case 5:
                        hb2 hb2Var2 = (hb2) vv6Var2.a;
                        ly9 l2 = hb2Var2.N.l2();
                        if (l2 != null) {
                            j6c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(hb2Var2.getContext(), hb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new xi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((hb2) vv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        jx9 jx9Var = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var != null) {
                            jx9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        jx9 jx9Var2 = ((hb2) vv6Var2.a).N.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        hb2 hb2Var3 = (hb2) vv6Var2.a;
                        new dv9(hb2Var3.M, hb2Var3.c, new xi2(vv6Var2, (byte) 21), hb2Var3.getContext()).show();
                        break;
                    case 10:
                        ((hb2) vv6Var2.a).r0();
                        break;
                    default:
                        hb2 hb2Var4 = (hb2) vv6Var2.a;
                        hb2Var4.N.m4 = null;
                        hb2Var4.l0(90, 0);
                        break;
                }
            }
        });
        io3Var.setOnLongClickListener(new yu(vv6Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        ax9 ax9Var = new ax9(i, this.b, linearLayout.getContext());
        ax9Var.c(fqd.X5);
        if (z) {
            ax9Var.d();
            this.c0.add(ax9Var);
        }
        ax9Var.setTag(Integer.valueOf(i2));
        ax9Var.setContentDescription(fx9.l0(i2));
        ax9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(ax9Var);
        linearLayout.addView(ax9Var, hyg.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        ax9 ax9Var = new ax9(i, this.b, getContext());
        ax9Var.c(fqd.Hl);
        if (z) {
            ax9Var.d();
            this.c0.add(ax9Var);
        }
        ax9Var.setTag(Integer.valueOf(i2));
        ax9Var.setContentDescription(fx9.n0(i2));
        ax9Var.setOnClickListener(new View.OnClickListener() { // from class: wy9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((hb2) zy9.this.a.a).N.h4(i2);
            }
        });
        this.b0.add(ax9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(ax9Var, hyg.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ax9 ax9Var = (ax9) obj;
            int intValue = ((Integer) ax9Var.getTag()).intValue();
            ax9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                ax9Var.setEnabled(z5);
            }
        }
        ax9 ax9Var2 = this.S;
        ax9Var2.setSelected(z);
        ax9 ax9Var3 = this.U;
        ax9Var3.setSelected(z2);
        ax9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        ax9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ax9 ax9Var = (ax9) obj;
            boolean z = i == ((Integer) ax9Var.getTag()).intValue();
            ax9Var.setSelected(z);
            if (!z || i2 == 0) {
                ax9Var.a();
            } else {
                ax9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        ti9 ti9Var = this.M;
        if (z2) {
            ti9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(c93.h).start();
        } else {
            ti9Var.animate().cancel();
            ti9Var.setScaleX(f);
            ti9Var.setScaleY(f);
        }
        ti9Var.setColorFilter(new PorterDuffColorFilter(fqd.u0(z ? fqd.k7 : fqd.A6, this.b), PorterDuff.Mode.SRC_IN));
        qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void f(View view, int i, Drawable drawable) {
        this.j0.add(view);
        this.k0.add(drawable);
        this.l0.add(Integer.valueOf(i));
        bqd bqdVar = this.b;
        this.m0.add(Integer.valueOf(fqd.u0(i, bqdVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? fqd.s(fqd.u0(i, bqdVar), fqd.u0(fqd.c6, bqdVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        tqd tqdVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : an.M(30.0f)).setDuration(420L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xy9
                public final /* synthetic */ zy9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    zy9 zy9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zy9Var.e0 != 0) {
                                zy9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zy9Var.e0 != 1) {
                                zy9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zy9Var.e0 != 2) {
                                zy9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            tqdVar.setVisibility(0);
            tqdVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : an.M(30.0f)).setDuration(420L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xy9
                public final /* synthetic */ zy9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    zy9 zy9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zy9Var.e0 != 0) {
                                zy9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zy9Var.e0 != 1) {
                                zy9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zy9Var.e0 != 2) {
                                zy9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xy9
                public final /* synthetic */ zy9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    zy9 zy9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zy9Var.e0 != 0) {
                                zy9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zy9Var.e0 != 1) {
                                zy9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zy9Var.e0 != 2) {
                                zy9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        linearLayout.setAlpha(i == 0 ? 1.0f : 0.0f);
        linearLayout.setScaleX(i == 0 ? 1.0f : 0.8f);
        linearLayout.setScaleY(i == 0 ? 1.0f : 0.8f);
        linearLayout.setTranslationY(i == 0 ? 0.0f : an.M(30.0f));
        tqdVar.setVisibility(i == 1 ? 0 : 8);
        tqdVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        tqdVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        tqdVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        tqdVar.setTranslationY(i == 1 ? 0.0f : an.M(30.0f));
        frameLayout.setVisibility(i != 2 ? (byte) 8 : (byte) 0);
        frameLayout.setAlpha(i == 2 ? 1.0f : 0.0f);
        frameLayout.setScaleX(i == 2 ? 1.0f : 0.8f);
        frameLayout.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public ImageView getAddButton() {
        return this.I;
    }

    public FrameLayout getBottomContainer() {
        return this.s;
    }

    public FrameLayout getBottomInnerContainer() {
        return this.w;
    }

    public LinearLayout getBottomPanel() {
        return this.x;
    }

    public View getEmojiButton() {
        return this.y;
    }

    public y12 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        e22 e22Var = z ? e22.d : e22.e;
        g22 g22Var = this.y;
        g22Var.j(e22Var, true);
        g22Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ax9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.W.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        this.J.setResourceId(z ? R.drawable.input_done : R.drawable.send_plane_24);
    }

    public void setSendEnabled(boolean z) {
        io3 io3Var = this.J;
        if (io3Var.isEnabled() == z) {
            return;
        }
        io3Var.setEnabled(z);
        g09.t(io3Var.animate(), z ? 1.0f : 0.5f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        this.J.invalidate();
    }

    public void setTopButtonsOffset(int i) {
        LinearLayout linearLayout = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.topMargin != i) {
            layoutParams.topMargin = i;
            linearLayout.setLayoutParams(layoutParams);
        }
        ImageView imageView = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (layoutParams2.topMargin != i) {
            layoutParams2.topMargin = i;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    public void setTopButtonsTranslationY(float f) {
        this.h.setTranslationY(f);
        this.f.setTranslationY(f);
    }

    public void setTopGradientVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public void setTopPanelVisible(boolean z) {
        this.e.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:3:0x0007, B:5:0x0011, B:8:0x003a, B:10:0x0040, B:13:0x005c, B:15:0x0072, B:16:0x0078, B:18:0x0084, B:20:0x00a1, B:22:0x00aa, B:24:0x00b4, B:30:0x008f, B:32:0x009b, B:37:0x00be, B:39:0x00c2, B:40:0x00c7, B:42:0x00cf, B:46:0x00d3, B:49:0x00c5, B:51:0x0015, B:53:0x001e, B:54:0x0029, B:56:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7 A[ADDED_TO_REGION, SYNTHETIC] */
    @Override // ypd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        bqd bqdVar = this.b;
        try {
            int u0 = fqd.u0(fqd.X5, bqdVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, fqd.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{fqd.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = fqd.u0(((Integer) this.l0.get(i)).intValue(), bqdVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = fqd.s(u02, fqd.u0(fqd.c6, bqdVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        fqd.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        fqd.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    fqd.B1(u02, drawable);
                    z = true;
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z) {
                        view.invalidate();
                    }
                } else {
                    z = false;
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z) {
                    }
                }
            }
            ti9 ti9Var = this.M;
            if (ti9Var != null) {
                int u03 = fqd.u0(this.g0 ? fqd.k7 : fqd.A6, bqdVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                ti9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
