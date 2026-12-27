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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zz9 extends FrameLayout implements hrd {
    public final LinearLayout H;
    public final ImageView I;
    public final jo3 J;
    public final csd K;
    public final FrameLayout L;
    public final tj9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final zx9 S;
    public final zx9 T;
    public final zx9 U;
    public final zx9 V;
    public final zx9 W;
    public final xv6 a;
    public final ArrayList a0;
    public final krd b;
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
    public final h22 y;

    public zz9(Context context, final xv6 xv6Var) {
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
        this.a = xv6Var;
        krd krdVar = ((ib2) xv6Var.a).c;
        this.b = krdVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ord.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ord.u0(i, krdVar), ord.q1(0.0f, ord.u0(i, krdVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, tzg.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ord.q1(0.0f, ord.u0(i, krdVar)), ord.u0(i, krdVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, tzg.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, tzg.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = ord.Hl;
        int u0 = ord.u0(i2, krdVar);
        int u02 = ord.u0(i2, krdVar);
        int i3 = ord.c6;
        Drawable X = ord.X(u0, ord.s(u02, ord.u0(i3, krdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new dy9(X));
        int i4 = ord.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i4, krdVar, mode);
        m6h.a(imageView);
        imageView.setContentDescription(qo6.M0(2131754874, null));
        imageView.setOnClickListener(new o30(xv6Var, (byte) 15));
        frameLayout.addView(imageView, tzg.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new dy9(Z));
        frameLayout.addView(linearLayout, tzg.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M = qsd.M(i3);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M, krdVar);
        qsd.s(imageView2, i4, krdVar, mode);
        m6h.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                xv6 xv6Var2 = xv6Var;
                switch (b2) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, tzg.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        e4a d02 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M2 = qsd.M(i3);
        imageView3.setBackground(d02);
        qsd.j(imageView3, d02, null, M2, krdVar);
        qsd.s(imageView3, i4, krdVar, mode);
        m6h.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, tzg.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, tzg.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, tzg.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout3.addView(linearLayout2, tzg.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, i4, krdVar, mode);
        Drawable X2 = ord.X(ord.u0(i2, krdVar), ord.s(ord.u0(i2, krdVar), ord.u0(i3, krdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new dy9(X2));
        linearLayout2.addView(imageView4, tzg.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        m6h.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = ord.Z(an.M(22.0f), ord.u0(i, krdVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new dy9(Z2));
        frameLayout4.addView(frameLayout5, tzg.e(-2, 44, 81));
        hh4 hh4Var = new hh4(context, (byte) 2);
        hh4Var.setClipToOutline(true);
        hh4Var.setOutlineProvider(new sk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        hh4Var.addView(linearLayout3);
        frameLayout5.addView(hh4Var, tzg.c(-1.0f, -1));
        h22 h22Var = new h22(context, 24);
        this.y = h22Var;
        h22Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        qsd.s(h22Var, i4, krdVar, mode);
        e4a X3 = ord.X(ord.u0(i, krdVar), ord.u0(i3, krdVar), an.M(20.0f), an.M(20.0f));
        msd M3 = qsd.M(i);
        msd M4 = qsd.M(i3);
        h22Var.setBackground(X3);
        qsd.j(h22Var, X3, M3, M4, krdVar);
        h22Var.j(f22.e, false);
        linearLayout3.addView(h22Var, tzg.r(38, 38, 16));
        m6h.a(h22Var);
        h22Var.setContentDescription("Emoji");
        final byte b4 = 10;
        h22Var.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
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
        qsd.s(imageView5, i4, krdVar, mode);
        e4a X4 = ord.X(ord.u0(i, krdVar), ord.u0(i3, krdVar), an.M(20.0f), an.M(20.0f));
        msd M5 = qsd.M(i);
        msd M6 = qsd.M(i3);
        imageView5.setBackground(X4);
        qsd.j(imageView5, X4, M5, M6, krdVar);
        linearLayout3.addView(imageView5, tzg.t(38, 38, 16, 2, 0, 0, 0));
        m6h.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, tzg.l(1.0f, 0, 44));
        csd csdVar = new csd((byte) 14, context, this);
        this.K = csdVar;
        csdVar.setOrientation(0);
        csdVar.setClipToPadding(false);
        csdVar.setClipChildren(false);
        csdVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(csdVar, tzg.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(frameLayout6, tzg.e(80, 60, 81));
        tj9 tj9Var = new tj9(context);
        this.M = tj9Var;
        tj9Var.f(R.raw.group_pip_delete_icon, an.M(16.0f), an.M(16.0f), null);
        qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        tj9Var.setScaleType(scaleType);
        tj9Var.setColorFilter(new PorterDuffColorFilter(ord.u0(i4, krdVar), mode));
        Drawable Z3 = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(tj9Var, i2, Z3);
        tj9Var.setBackground(new dy9(Z3));
        frameLayout6.addView(tj9Var, tzg.e(-1, -1, e38.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new dy9(Z4));
        csdVar.addView(frameLayout7, tzg.c(44.0f, -2));
        yz9 yz9Var = new yz9(this, context, (byte) 0);
        yz9Var.setHorizontalScrollBarEnabled(false);
        yz9Var.setClipToOutline(true);
        yz9Var.setOutlineProvider(new sk((byte) 14));
        frameLayout7.addView(yz9Var, tzg.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        yz9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        zx9 zx9Var = new zx9(R.drawable.iv_quote, krdVar, context);
        this.W = zx9Var;
        zx9Var.c(i2);
        zx9Var.setContentDescription(qo6.M0(2131746004, null));
        final byte b6 = 0;
        zx9Var.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(zx9Var, tzg.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        zx9 zx9Var2 = new zx9(R.drawable.iv_button, krdVar, context);
        this.T = zx9Var2;
        zx9Var2.c(i2);
        zx9Var2.setContentDescription(qo6.M0(2131745572, null));
        final byte b7 = 1;
        zx9Var2.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(zx9Var2, tzg.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z5 = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new dy9(Z5));
        csdVar.addView(linearLayout5, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var3 = new zx9(R.drawable.media_link_24, krdVar, context);
        this.S = zx9Var3;
        zx9Var3.c(i2);
        zx9Var3.setContentDescription(qo6.M0(2131751667, null));
        final byte b8 = 2;
        zx9Var3.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(zx9Var3, tzg.r(38, 38, 16));
        zx9 zx9Var4 = new zx9(R.drawable.msg_calendar2, krdVar, context);
        this.U = zx9Var4;
        zx9Var4.c(i2);
        zx9Var4.setContentDescription(qo6.M0(2131754857, null));
        final byte b9 = 3;
        zx9Var4.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(zx9Var4, tzg.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z6 = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new dy9(Z6));
        csdVar.addView(linearLayout6, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var5 = new zx9(R.drawable.iv_math, krdVar, context);
        this.V = zx9Var5;
        zx9Var5.c(i2);
        zx9Var5.d();
        arrayList.add(zx9Var5);
        zx9Var5.setContentDescription(qo6.M0(2131754859, null));
        final byte b10 = 4;
        zx9Var5.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(zx9Var5, tzg.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        Drawable Z7 = ord.Z(an.M(22.0f), ord.u0(i2, krdVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new dy9(Z7));
        csdVar.addView(linearLayout7, 0, tzg.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        zx9 zx9Var6 = new zx9(R.drawable.input_ai, krdVar, context);
        zx9Var6.setImageDrawable(new ud(context));
        zx9Var6.c(i2);
        zx9Var6.setContentDescription(qo6.M0(2131755003, null));
        final byte b11 = 5;
        zx9Var6.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(zx9Var6, tzg.r(38, 38, 16));
        jo3 jo3Var = new jo3(this, context, krdVar);
        this.J = jo3Var;
        int i5 = ord.Je;
        Drawable Z8 = ord.Z(an.M(22.0f), ord.u0(i5, krdVar));
        f(jo3Var, i5, Z8);
        jo3Var.setBackground(new dy9(Z8));
        m6h.a(jo3Var);
        linearLayout2.addView(jo3Var, tzg.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        jo3Var.setContentDescription("Send");
        final byte b12 = 6;
        jo3Var.setOnClickListener(new View.OnClickListener() { // from class: vz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                xv6 xv6Var2 = xv6Var;
                switch (b22) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        break;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        break;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        break;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        break;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        break;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        break;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        break;
                }
            }
        });
        jo3Var.setOnLongClickListener(new yu(xv6Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        zx9 zx9Var = new zx9(i, this.b, linearLayout.getContext());
        zx9Var.c(ord.X5);
        if (z) {
            zx9Var.d();
            this.c0.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(ey9.l0(i2));
        zx9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(zx9Var);
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        zx9 zx9Var = new zx9(i, this.b, getContext());
        zx9Var.c(ord.Hl);
        if (z) {
            zx9Var.d();
            this.c0.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(ey9.n0(i2));
        zx9Var.setOnClickListener(new View.OnClickListener() { // from class: wz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((ib2) zz9.this.a.a).N.h4(i2);
            }
        });
        this.b0.add(zx9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zx9 zx9Var = (zx9) obj;
            int intValue = ((Integer) zx9Var.getTag()).intValue();
            zx9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                zx9Var.setEnabled(z5);
            }
        }
        zx9 zx9Var2 = this.S;
        zx9Var2.setSelected(z);
        zx9 zx9Var3 = this.U;
        zx9Var3.setSelected(z2);
        zx9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        zx9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zx9 zx9Var = (zx9) obj;
            boolean z = i == ((Integer) zx9Var.getTag()).intValue();
            zx9Var.setSelected(z);
            if (!z || i2 == 0) {
                zx9Var.a();
            } else {
                zx9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        tj9 tj9Var = this.M;
        if (z2) {
            tj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(d93.h).start();
        } else {
            tj9Var.animate().cancel();
            tj9Var.setScaleX(f);
            tj9Var.setScaleY(f);
        }
        tj9Var.setColorFilter(new PorterDuffColorFilter(ord.u0(z ? ord.k7 : ord.A6, this.b), PorterDuff.Mode.SRC_IN));
        qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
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
        krd krdVar = this.b;
        this.m0.add(Integer.valueOf(ord.u0(i, krdVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? ord.s(ord.u0(i, krdVar), ord.u0(ord.c6, krdVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        csd csdVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : an.M(30.0f)).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: xz9
                public final /* synthetic */ zz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    zz9 zz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            csdVar.setVisibility(0);
            csdVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : an.M(30.0f)).setDuration(420L).setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: xz9
                public final /* synthetic */ zz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    zz9 zz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: xz9
                public final /* synthetic */ zz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    zz9 zz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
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
        csdVar.setVisibility(i == 1 ? 0 : 8);
        csdVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        csdVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        csdVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        csdVar.setTranslationY(i == 1 ? 0.0f : an.M(30.0f));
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

    public z12 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        f22 f22Var = z ? f22.d : f22.e;
        h22 h22Var = this.y;
        h22Var.j(f22Var, true);
        h22Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zx9) obj).setPremiumLocked(z);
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
        jo3 jo3Var = this.J;
        if (jo3Var.isEnabled() == z) {
            return;
        }
        jo3Var.setEnabled(z);
        g19.t(jo3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // hrd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        krd krdVar = this.b;
        try {
            int u0 = ord.u0(ord.X5, krdVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, ord.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{ord.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = ord.u0(((Integer) this.l0.get(i)).intValue(), krdVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = ord.s(u02, ord.u0(ord.c6, krdVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        ord.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        ord.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    ord.B1(u02, drawable);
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
            tj9 tj9Var = this.M;
            if (tj9Var != null) {
                int u03 = ord.u0(this.g0 ? ord.k7 : ord.A6, krdVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                tj9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
