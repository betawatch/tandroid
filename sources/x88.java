// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class x88 extends rpa implements kp7 {
    public static final /* synthetic */ int U3 = 0;
    public final h88 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final k78 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final c40 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final qo D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final w88 E1;
    public final mn E2;
    public final c78 E3;
    public final x78 F0;
    public final eq F1;
    public final mn F2;
    public int F3;
    public io G0;
    public s88 G1;
    public float G2;
    public final c78 G3;
    public io H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public mn I0;
    public z8b I1;
    public boolean I2;
    public final ArrayList I3;
    public mn J0;
    public boolean J1;
    public boolean J2;
    public boolean J3;
    public boolean K0;
    public boolean K1;
    public boolean K2;
    public boolean K3;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final pk7 L3;
    public long M0;
    public x78 M1;
    public fi5 M2;
    public final mn M3;
    public long N0;
    public jo2 N1;
    public final og8 N2;
    public final mn N3;
    public boolean O0;
    public ix7 O1;
    public boolean O2;
    public final mn O3;
    public boolean P0;
    public jx7 P1;
    public v78 P2;
    public float P3;
    public boolean Q0;
    public yl7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public p78 R1;
    public xb R2;
    public boolean R3;
    public final c88 S0;
    public u02 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public ei5 T1;
    public r78 T2;
    public float T3;
    public final nm U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public x69 V1;
    public boolean V2;
    public final ImageReceiver W0;
    public LinearLayout W1;
    public boolean W2;
    public final ArrayList X0;
    public TextView X1;
    public boolean X2;
    public Runnable Y0;
    public TextView Y1;
    public boolean Y2;
    public final a88 Z0;
    public abb Z1;
    public boolean Z2;
    public final yw3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public y5a b1;
    public final jm0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final jm0 c2;
    public ym c3;
    public final rc0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final u88 e1;
    public int e2;
    public wm e3;
    public final bbb f1;
    public ValueAnimator f2;
    public boolean f3;
    public hof g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public x69 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public r88 j1;
    public int j2;
    public float j3;
    public TL_stories.PeerStories k1;
    public boolean k2;
    public boolean k3;
    public final ArrayList l1;
    public boolean l2;
    public float l3;
    public final ImageView m0;
    public final ArrayList m1;
    public boolean m2;
    public int m3;
    public final ImageView n0;
    public final v88 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final vp9 o1;
    public int o2;
    public int o3;
    public final t49 p0;
    public ArrayList p1;
    public final int p2;
    public c78 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final f73 r0;
    public long r1;
    public l02 r2;
    public boolean r3;
    public final xcb s0;
    public boolean s1;
    public int s2;
    public oz6 s3;
    public final x78 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public e9b u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public ei5 v0;
    public boolean v1;
    public b91 v2;
    public final lm0 v3;
    public ei5 w0;
    public boolean w1;
    public boolean w2;
    public final k15 w3;
    public ei5 x0;
    public long x1;
    public float x2;
    public final cm0 x3;
    public int y0;
    public final float y1;
    public f51 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final lfb z0;
    public int z1;
    public r z2;
    public wh1 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public x88(Context context, final lfb lfbVar, v88 v88Var, f73 f73Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        w88 w88Var = new w88(this);
        this.E1 = w88Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new mn(this);
        this.F2 = new mn(this);
        og8 og8Var = new og8();
        this.N2 = og8Var;
        this.U2 = 1.0f;
        this.E3 = new c78(this, (byte) 0);
        this.G3 = new c78(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new pk7(this, (byte) 6);
        this.M3 = new mn(this);
        this.N3 = new mn(this);
        this.O3 = new mn(this);
        this.Q3 = new Path();
        og8Var.E = new ci4((Object) this, (byte) 22);
        c40 c40Var = new c40();
        c40Var.g = new ArrayList();
        this.C2 = c40Var;
        this.D2 = new qo((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        nm nmVar = new nm(this, (byte) 5);
        this.U0 = nmVar;
        nmVar.B0 = false;
        nmVar.A1 = true;
        nmVar.y = true;
        nmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.d3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.V0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.W0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        nmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new rc0((wqb) null);
        this.z0 = lfbVar;
        this.n1 = v88Var;
        this.F1 = v88Var.g;
        this.I1 = ye7.t1(aec.t0).P1();
        v88Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = f73Var;
        setClipChildren(false);
        a88 a88Var = new a88(this, context, this.S0, f73Var, lfbVar);
        this.Z0 = a88Var;
        cm0 cm0Var = new cm0(f73Var, brb.Je, 0.8f);
        this.x3 = cm0Var;
        h15 h15Var = new h15();
        h15Var.a(co2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !rha.e()) {
            this.w3 = null;
        } else {
            k15 k15Var = new k15(h15Var);
            this.w3 = k15Var;
            k15Var.l(hm.L(8.0f));
            h15Var = k15Var;
        }
        amc amcVar = new amc(this);
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        lm0Var.h = amcVar;
        lm0Var.i = this;
        this.v3 = lm0Var;
        this.b2 = lm0Var.c(this, cm0Var, false);
        jm0 c = lm0Var.c(this, cm0Var, false);
        this.c2 = c;
        c.v(hm.L(32.0f));
        c88 c88Var = new c88(this, context, v88Var, lfbVar);
        this.S0 = c88Var;
        c88Var.setClipChildren(false);
        this.a1 = new yw3(this.s2, c88Var);
        c88Var.addView(a88Var, dve.c(-1.0f, -1));
        h88 h88Var = new h88(this, getContext(), lfbVar.E, lfbVar, f73Var);
        this.A0 = h88Var;
        h88Var.b0.setOnClickListener(new d78(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(v88Var.m);
        int L = hm.L(8.0f);
        imageView.setPadding(L, L, L, L);
        imageView.setOnClickListener(new d78(this, (byte) 2));
        imageView.setContentDescription(nd6.M0(2131745155, null));
        s1f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(v88Var.n);
        imageView2.setPadding(L, L, L, L);
        x78 x78Var = new x78(this, getContext(), (byte) 1);
        this.F0 = x78Var;
        io ioVar = this.H0;
        if (ioVar != null) {
            ioVar.setCallback(x78Var);
        }
        x78Var.setWillNotDraw(false);
        x78Var.setOnClickListener(new d78(this, (byte) 3));
        x78 x78Var2 = new x78(this, getContext(), (byte) 2);
        this.t0 = x78Var2;
        io ioVar2 = this.G0;
        if (ioVar2 != null) {
            ioVar2.setCallback(x78Var2);
        }
        x78Var2.setWillNotDraw(false);
        x78Var2.setOnClickListener(new d78(this, (byte) 4));
        x78Var2.setOnLongClickListener(new v0(this, lfbVar, (byte) 3));
        e9b e9bVar = new e9b(context, v88Var);
        this.u0 = e9bVar;
        e9bVar.setPadding(L, L, L, L);
        x78Var2.addView(this.u0, dve.e(40, 40, 3));
        x78Var.addView(imageView2, dve.e(40, 40, 3));
        s1f.b(x78Var2, 0.3f, 5.0f);
        s1f.b(x78Var, 0.3f, 5.0f);
        final byte b = 1;
        nmVar.A1 = true;
        nmVar.p0(c88Var);
        vp9 vp9Var = new vp9(10);
        this.o1 = vp9Var;
        c88Var.setOutlineProvider(vp9Var);
        c88Var.setClipToOutline(true);
        addView(c88Var);
        u88 u88Var = new u88(context, w88Var);
        this.e1 = u88Var;
        u88Var.setOnClickListener(new View.OnClickListener(this) { // from class: e78
            public final /* synthetic */ x88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                lfb lfbVar2 = lfbVar;
                x88 x88Var = this.b;
                switch (b2) {
                    case 0:
                        if (!x88Var.E1.h()) {
                            x88Var.X0(true);
                            break;
                        } else {
                            lfbVar2.T();
                            if (!lfb.D1) {
                                ye7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            x88Var.o0.setContentDescription(nd6.M0(!lfb.D1 ? 2131748036 : 2131743472, null));
                            break;
                        }
                    default:
                        long j = aec.h(x88Var.s2).n;
                        long j2 = x88Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lfbVar2.L(zv1.ha(j2));
                                break;
                            } else {
                                lfbVar2.L(ProfileActivity.S2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ow6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", x88Var.r1);
                            lfbVar2.L(new co6(j3, null));
                            break;
                        }
                }
            }
        });
        c88Var.addView(u88Var, dve.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.E0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, dve.r(40, 40, 5));
        linearLayout.addView(x78Var, dve.r(40, 40, 5));
        linearLayout.addView(x78Var2, dve.r(40, 40, 5));
        addView(linearLayout, dve.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(v88Var.q);
        imageView3.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        imageView3.setBackground(brb.f0(-1, 1, -1));
        imageView3.setContentDescription(nd6.M0(2131754834, null));
        c88Var.addView(imageView3, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(v88Var.r);
        imageView4.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        imageView4.setBackground(brb.f0(-1, 1, -1));
        imageView4.setContentDescription(nd6.M0(2131754803, null));
        c88Var.addView(imageView4, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new b97(lfbVar, (byte) 10));
        imageView3.setOnClickListener(new ni(this, f73Var, lfbVar, context, v88Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        c88Var.addView(b6Var, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        t49 t49Var = new t49(context);
        this.p0 = t49Var;
        t49Var.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        b6Var.addView(t49Var);
        ImageView imageView5 = new ImageView(context);
        this.q0 = imageView5;
        imageView5.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        imageView5.setImageDrawable(v88Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        xcb xcbVar = new xcb(context);
        this.s0 = xcbVar;
        xcbVar.setOnClickListener(new d78(this, (byte) 0));
        c88Var.addView(xcbVar, dve.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: e78
            public final /* synthetic */ x88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                lfb lfbVar2 = lfbVar;
                x88 x88Var = this.b;
                switch (b22) {
                    case 0:
                        if (!x88Var.E1.h()) {
                            x88Var.X0(true);
                            break;
                        } else {
                            lfbVar2.T();
                            if (!lfb.D1) {
                                ye7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            x88Var.o0.setContentDescription(nd6.M0(!lfb.D1 ? 2131748036 : 2131743472, null));
                            break;
                        }
                    default:
                        long j = aec.h(x88Var.s2).n;
                        long j2 = x88Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lfbVar2.L(zv1.ha(j2));
                                break;
                            } else {
                                lfbVar2.L(ProfileActivity.S2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ow6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", x88Var.r1);
                            lfbVar2.L(new co6(j3, null));
                            break;
                        }
                }
            }
        });
        this.f1 = new bbb(this, v88Var);
        c88Var.addView(h88Var, dve.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        k78 k78Var = new k78(this, context, lfbVar, lfbVar.w, view, frameLayout, lfbVar);
        this.B0 = k78Var;
        c88Var.addView(view, dve.e(-1, op7.d3, 87));
        c88Var.addView(k78Var, dve.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        c88Var.addView(frameLayout, dve.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int L2 = hm.L(20.0f);
        int p = co2.p(-1, 100);
        b6Var.setBackground(brb.i0(L2, L2, L2, L2, 0, p, p));
        int L3 = hm.L(20.0f);
        int p2 = co2.p(-1, 100);
        imageView3.setBackground(brb.i0(L3, L3, L3, L3, 0, p2, p2));
        int L4 = hm.L(20.0f);
        int p3 = co2.p(-1, 100);
        imageView4.setBackground(brb.i0(L4, L4, L4, L4, 0, p3, p3));
        int L5 = hm.L(20.0f);
        int p4 = co2.p(-1, 100);
        imageView.setBackground(brb.i0(L5, L5, L5, L5, 0, p4, p4));
        int L6 = hm.L(20.0f);
        int p5 = co2.p(-1, 100);
        x78Var2.setBackground(brb.i0(L6, L6, L6, L6, 0, p5, p5));
        int L7 = hm.L(20.0f);
        int p6 = co2.p(-1, 100);
        x78Var.setBackground(brb.i0(L7, L7, L7, L7, 0, p6, p6));
        lpb lpbVar = h88Var.W;
        View m = lpbVar.m(context);
        hm.B2(m);
        addView(m);
        lpbVar.D = new us1(this, (byte) 2);
        lpbVar.Q(this);
    }

    public static void Q0(y8b y8bVar, ImageReceiver imageReceiver, String str) {
        if (y8bVar.s) {
            imageReceiver.Y(null, null, ep5.g(y8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(ep5.g(y8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.E2.c;
        y6a y6aVar = this.z0.x;
        return (1.0f - (y6aVar == null ? 0.0f : y6aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        lfb lfbVar;
        if (!this.E1.f || (lfbVar = this.z0) == null || lfbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return lfbVar.B0.m();
    }

    public final boolean A0() {
        s8b s8bVar;
        lfb lfbVar = this.z0;
        return (lfbVar == null || (s8bVar = lfbVar.O0) == null || s8bVar.e != 4) ? false : true;
    }

    public final boolean B0() {
        TLRPC.User Y1;
        return A0() && (Y1 = ye7.t1(this.s2).Y1(Long.valueOf(this.z0.O0.d))) != null && Y1.bot && Y1.bot_can_edit;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-hm.L(8.0f)) * this.T3;
        u88 u88Var = this.e1;
        u88Var.setTranslationY(f);
        u88Var.setAlpha(1.0f - this.T3);
        float f2 = (-hm.L(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.T3);
        float f3 = (-hm.L(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.T3);
        float f4 = (-hm.L(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        x78 x78Var = this.M1;
        if (x78Var != null) {
            x78Var.setTranslationY(hm.L(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        xcb xcbVar = this.s0;
        if (xcbVar != null) {
            xcbVar.setTranslationY((-hm.L(8.0f)) * this.T3);
            xcbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        s88 s88Var = this.G1;
        float f5 = s88Var == null ? 0.0f : ((cfb) s88Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        x78 x78Var2 = this.t0;
        if (x78Var2 != null) {
            x78Var2.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        x78 x78Var3 = this.F0;
        if (x78Var3 != null) {
            x78Var3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(l79 l79Var) {
        boolean z;
        TLRPC.Reaction reaction;
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && l79Var == null) {
            b0();
            this.I1.i0(this.r1, w88Var.a, null);
        } else if (l79Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = h79.a();
                ep5 b = ep5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, w88Var.a, l79.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, w88Var.a, l79Var);
        }
        TL_stories.StoryItem storyItem2 = w88Var.a;
        x78 x78Var = this.t0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.u0.setReaction(null);
            x78Var.setContentDescription(nd6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.u0.setReaction(l79.d(reaction));
            x78Var.setContentDescription(nd6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.t1 && z2) {
            TL_stories.StoryItem storyItem3 = w88Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = w88Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = w88Var.a;
        o79.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        wb6 wb6Var;
        if (this.D3 == null) {
            lfb lfbVar = this.z0;
            if (lfbVar != null && (wb6Var = lfbVar.B0) != null) {
                if (wb6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers M1 = ye7.t1(this.s2).M1(this.r1, true);
            this.D3 = M1;
            p78 p78Var = this.R1;
            if (p78Var == null || M1 == null) {
                return;
            }
            p78Var.M2(true);
        }
    }

    public final boolean G0() {
        p78 p78Var = this.R1;
        if (p78Var == null) {
            return false;
        }
        boolean z = p78Var.o3;
        if (z) {
            p78Var.j2();
        }
        hm.d3(new c78(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        j78 j78Var;
        my0 my0Var;
        int i;
        ye7.f1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = aec.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = fh3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = fh3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.A3;
        j78 j78Var2 = new j78(this, (byte) 0);
        f73 f73Var = new f73();
        my0 my0Var2 = new my0(1, (wqb) f73Var, context, false);
        my0Var2.J();
        my0Var2.w0 = false;
        LinearLayout j3 = mk9.j(context, 1);
        my0Var2.O = j3;
        int[] iArr = ye7.t1(i2).U3;
        CharSequence j0 = s67.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            j78Var = j78Var2;
            my0Var = my0Var2;
            i = ((hn[]) spannable.getSpans(0, j0.length(), hn.class)).length + ((rw3[]) spannable.getSpans(0, j0.length(), rw3.class)).length;
        } else {
            j = j2;
            j78Var = j78Var2;
            my0Var = my0Var2;
            i = 0;
        }
        int max = (int) Math.max(messageMinPrice, j <= 0 ? 100L : j);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i3 = length * 7;
            int i4 = iArr[i3];
            int[] iArr2 = iArr;
            int i5 = iArr2[i3 + 2];
            if (i <= iArr2[i3 + 3] && j0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        c61 c61Var = new c61(null, context, true);
        mb6 mb6Var = new mb6();
        mb6Var.c = e;
        mb6Var.f = textWithEntities;
        mb6Var.g = jArr[0];
        hb6 hb6Var = new hb6(i2, context, true);
        LinearLayout j4 = mk9.j(context, 0);
        zd zdVar = new zd(context, nd6.M0(2131748536, null), f73Var);
        j4.addView(zdVar, dve.q(-1, -1, 1.0f, op7.w1, 0, 0, 5, 0));
        zd zdVar2 = new zd(context, nd6.M0(2131748537, null), f73Var);
        j4.addView(zdVar2, dve.q(-1, -1, 1.0f, op7.w1, 5, 0, 5, 0));
        zd zdVar3 = new zd(context, nd6.M0(2131748538, null), f73Var);
        j4.addView(zdVar3, dve.q(-1, -1, 1.0f, op7.w1, 5, 0, 0, 0));
        wh5 wh5Var = new wh5(context, f73Var, r6);
        j78 j78Var3 = j78Var;
        rfc[] rfcVarArr = {new vh5(jArr, c61Var, new do2[1], mb6Var, hb6Var, i2, zdVar, zdVar2, zdVar3, wh5Var, new boolean[]{true})};
        hb6Var.set(mb6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ye7.t1(i2).m4.T2.f();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i7] >= messageMinPrice) {
                if (i7 > 0 && arrayList.isEmpty() && iArr4[i7] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i8 = iArr4[i7];
                if (i8 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                } else {
                    arrayList.add(Integer.valueOf(i8));
                    if (iArr4[i7] == f) {
                        break;
                    }
                }
            }
            i7++;
            iArr3 = iArr4;
            i6 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) b10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        wh5Var.f0 = iArr5;
        wh5Var.setValue((int) jArr[0]);
        j3.addView(wh5Var, dve.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        rfcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, dve.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = brb.j5;
        TextView b = k3f.b(context, 20.0f, i10, true, f73Var);
        mk9.q(b, 17, null, 2131748533);
        j3.addView(b, dve.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = k3f.b(context, 14.0f, i10, false, f73Var);
        b2.setGravity(17);
        mk9.r(null, null, 2131748534, new Object[]{r}, b2);
        j3.addView(b2, dve.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(hb6Var, dve.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(c61Var, dve.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        my0Var.show();
        c61Var.setOnClickListener(new ey4(j78Var3, jArr, my0Var, (byte) 4));
    }

    public final void I0() {
        w88 w88Var = this.E1;
        if (w88Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = w88Var.a.id;
        tL_stories_exportStoryLink.peer = ye7.t1(this.s2).k1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new w78());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.y2.u1(-1, true);
        f51 f51Var = this.y2;
        f51Var.T1 = this.r1;
        f51Var.a1();
        this.y2.V0().setText(this.R1.getFieldText());
        ((cfb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog T0 = ye7.t1(this.s2).T0(this.r1);
        if (T0 != null) {
            bundle.putInt("message_id", T0.top_message);
        }
        this.z0.L(new zv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((ct9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((vs9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        wb6 wb6Var;
        xg8 xg8Var;
        xg8 xg8Var2;
        if (!this.A1) {
            this.C2.e = null;
            return;
        }
        w88 w88Var = this.E1;
        if (!w88Var.f) {
            if (!w88Var.e) {
                fd4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((cfb) this.G1).c(null, null, 0L, this.C2);
                c40 c40Var = this.C2;
                c40Var.e = null;
                c40Var.a = false;
                return;
            }
            if (w88Var.c() == null || !new File(this.E1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.E1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.r1;
                    try {
                        document2 = z8b.B(this.s2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.E1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = ad4.G(this.s2).F(this.E1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.s2);
                            sb.append("&id=");
                            sb.append(document2.id);
                            sb.append("&hash=");
                            sb.append(document2.access_hash);
                            sb.append("&dc=");
                            sb.append(document2.dc_id);
                            sb.append("&size=");
                            sb.append(document2.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(document2.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(this.E1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(ad4.B(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.E1.a.id);
                            sb.append("&did=");
                            sb.append(this.E1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + ad4.r(null, document2) + sb.toString());
                            fd4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.H2 = (long) (s67.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((cfb) this.G1).c(document, uri, j, this.C2);
                            this.S0.invalidate();
                            return;
                        }
                    } catch (Exception unused2) {
                        document2 = null;
                    }
                } else {
                    document = null;
                    uri = null;
                }
            } else {
                Uri fromFile = Uri.fromFile(new File(this.E1.c()));
                fd4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.H2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                fd4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((cfb) this.G1).c(document, uri, j, this.C2);
            this.S0.invalidate();
            return;
        }
        s88 s88Var = this.G1;
        TL_stories.StoryItem storyItem3 = w88Var.a;
        long j2 = this.r1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        c40 c40Var2 = this.C2;
        cfb cfbVar = (cfb) s88Var;
        cfbVar.i(true, true);
        wb6 wb6Var2 = cfbVar.d.B0;
        if (wb6Var2 == null || wb6Var2.b != j2 || !wb6Var2.i(inputGroupCall)) {
            xb6 xb6Var = cfbVar.d.E0;
            if (xb6Var != null) {
                xb6Var.e(j2, null);
                xb6 xb6Var2 = cfbVar.d.E0;
                xb6Var2.getClass();
                cqb cqbVar = xb6Var2.c;
                if (cqbVar != null) {
                    cqbVar.a();
                }
                dc6 dc6Var = xb6Var2.e;
                if (dc6Var != null) {
                    if (dc6Var.d != 0 || dc6Var.e != 0) {
                        dc6Var.e = 0;
                        dc6Var.d = 0;
                        dc6Var.requestLayout();
                    }
                    b91 b91Var = xb6Var2.f;
                    b91Var.c = null;
                    b91Var.invalidate();
                }
                xb6Var2.y = false;
                xb6Var2.f(false, false);
            }
            ac6 ac6Var = ac6.E;
            if (ac6Var == null || ac6Var.b == null || (xg8Var2 = ac6Var.a) == null || !xg8Var2.g() || !ac6Var.b.i(inputGroupCall)) {
                wb6Var = null;
            } else {
                wb6Var = ac6Var.b;
                if (ac6Var.a != null) {
                    vg8 vg8Var = ac6Var.e;
                    ac6Var.e = null;
                    zb6 zb6Var = ac6Var.d;
                    if (zb6Var != null) {
                        zb6Var.a = null;
                    }
                    cc6 cc6Var = ac6Var.f;
                    ac6Var.f = null;
                    ac6Var.a.a(new i45(vg8Var, cc6Var, (byte) 8));
                }
            }
            lfb lfbVar = cfbVar.d;
            wb6 wb6Var3 = lfbVar.B0;
            if (wb6Var3 != null && wb6Var3 != wb6Var) {
                if (wb6Var3.n || ac6.a(wb6Var3)) {
                    if (wb6Var == null) {
                        lfb lfbVar2 = cfbVar.d;
                        xb6 xb6Var3 = lfbVar2.E0;
                        wb6 wb6Var4 = lfbVar2.B0;
                        if (wb6Var4 instanceof ct9) {
                            dc6 dc6Var2 = xb6Var3.e;
                            if (dc6Var2 != null) {
                            }
                        } else if (wb6Var4 instanceof vs9) {
                            cqb cqbVar2 = xb6Var3.c;
                            if (cqbVar2 == null) {
                                cqbVar2 = null;
                            }
                            if (cqbVar2 != null) {
                            }
                        } else {
                            xb6Var3.getClass();
                        }
                    }
                    cfbVar.d.B0.d();
                } else {
                    cfbVar.d.B0.h();
                }
                lfbVar = cfbVar.d;
                lfbVar.B0 = null;
            }
            if (wb6Var != null) {
                lfbVar.B0 = wb6Var;
            }
            ac6 ac6Var2 = ac6.E;
            if (ac6Var2 != null && (xg8Var = ac6Var2.a) != null && xg8Var.g()) {
                ac6Var2.a.b();
            }
            lfb lfbVar3 = cfbVar.d;
            kfb kfbVar = lfbVar3.A0;
            if (kfbVar != null) {
                kfbVar.release(null);
                lfbVar3 = cfbVar.d;
                lfbVar3.A0 = null;
            }
            c40 c40Var3 = lfbVar3.G0;
            if (c40Var3 != null) {
                c40Var3.c = null;
                c40Var3.b = null;
                c40Var3.a = false;
                c40Var3.e = null;
                c40Var3.f = null;
                c40Var3.d = null;
                c40Var3.m();
                lfbVar3 = cfbVar.d;
                lfbVar3.G0 = null;
            }
            if (lfbVar3.B0 == null) {
                wb6 wb6Var5 = wb6.N;
                if (wb6Var5 == null || !wb6Var5.i(inputGroupCall)) {
                    lfb lfbVar4 = cfbVar.d;
                    lfbVar4.B0 = wb6.g(cfbVar.c, lfbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    cfbVar.d.B0 = wb6.N;
                }
            }
            lfb lfbVar5 = cfbVar.d;
            lfbVar5.E0.a(lfbVar5.B0);
            lfb lfbVar6 = cfbVar.d;
            wb6 wb6Var6 = lfbVar6.B0;
            ac6 ac6Var3 = ac6.E;
            if (ac6Var3 == null) {
                ac6Var3 = new ac6();
                ac6.E = ac6Var3;
            }
            xg8 xg8Var3 = ac6Var3.a;
            if (xg8Var3 != null && xg8Var3.f()) {
                xg8 xg8Var4 = ac6Var3.a;
                if (xg8Var4.c != 0) {
                    if (ac6Var3.b != wb6Var6) {
                        xg8Var4.b();
                    }
                    lfb lfbVar7 = cfbVar.d;
                    lfbVar7.G0 = c40Var2;
                    c40Var2.a = false;
                    c40Var2.e = lfbVar7.z0;
                    c40Var2.f = lfbVar7.E0.getVideoTextureView();
                    lfb lfbVar8 = cfbVar.d;
                    c40 c40Var4 = lfbVar8.G0;
                    xb6 xb6Var4 = lfbVar8.E0;
                    xb6Var4.getClass();
                    c40Var4.d = null;
                    c40Var4.b = lfbVar8.B0;
                    xb6Var4.e(j2, c40Var4);
                    cfbVar.d.G0.m();
                }
            }
            ac6Var3.c = lfbVar6;
            ac6Var3.c(wb6Var6);
            xg8 xg8Var5 = ac6Var3.a;
            if (xg8Var5 == null || !xg8Var5.f()) {
                ac6Var3.a = nd3.b().k(ac6Var3);
            }
            yb6 yb6Var = ac6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = ac6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(yb6Var);
                }
                ac6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(yb6Var);
                }
            }
            ac6Var3.a.e();
            lfb lfbVar72 = cfbVar.d;
            lfbVar72.G0 = c40Var2;
            c40Var2.a = false;
            c40Var2.e = lfbVar72.z0;
            c40Var2.f = lfbVar72.E0.getVideoTextureView();
            lfb lfbVar82 = cfbVar.d;
            c40 c40Var42 = lfbVar82.G0;
            xb6 xb6Var42 = lfbVar82.E0;
            xb6Var42.getClass();
            c40Var42.d = null;
            c40Var42.b = lfbVar82.B0;
            xb6Var42.e(j2, c40Var42);
            cfbVar.d.G0.m();
        }
        this.S0.invalidate();
    }

    public final void M0() {
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if ((storyItem == null && w88Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = w88Var.f();
        boolean z = w88Var.e;
        if (f == null || !f.exists()) {
            V0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String S0 = hm.S0(parse);
                if (f21.b) {
                    if (S0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            U0();
                            return;
                        }
                        str2 = uri3;
                        S0 = q;
                        z = false;
                        if (z) {
                            jaa.S(getAccountInstance(), null, null, parse, null, null, this.r1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            jaa.S(getAccountInstance(), S0, str2, null, null, null, this.r1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = S0;
                if (z) {
                }
            }
        }
        parse = uri;
        String S02 = hm.S0(parse);
        if (f21.b) {
        }
        str2 = S02;
        if (z) {
        }
    }

    public final void O0(long j, boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            t49 t49Var = this.p0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    lfb lfbVar = ((cfb) this.G1).d;
                    lfbVar.l1 = true;
                    lfbVar.U();
                    pk7 pk7Var = this.L3;
                    hm.r(pk7Var);
                    hm.d3(pk7Var, 100L);
                }
                L0(j);
                d1();
                t49Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                w88 w88Var = this.E1;
                if (w88Var.a != null) {
                    fd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + w88Var.a.id + " " + w88Var.d());
                }
            } else {
                f0();
                t49Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                lfb lfbVar2 = ((cfb) this.G1).d;
                lfbVar2.I0 = false;
                lfbVar2.U();
            }
            this.U0.T(this.A1 ? 3 : 2);
            this.V0.T(this.A1 ? 2 : 0);
            this.W0.T(this.A1 ? 2 : 0);
            if (this.s1 || this.t1) {
                z8b z8bVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                zj6 zj6Var = z8bVar.m;
                jmc jmcVar = (jmc) zj6Var.f(j2);
                if (jmcVar == null) {
                    jmcVar = new jmc(z8bVar.a, j2, z8bVar);
                    zj6Var.k(j2, jmcVar);
                }
                jmcVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            w88 w88Var = this.E1;
            w88Var.b = null;
            w88Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        z8b z8bVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            z8bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = z8bVar.x(j);
        if (x == null) {
            x = z8bVar.y(j);
        } else {
            z = false;
        }
        z8bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        u88 u88Var = this.e1;
        if (j < 0) {
            TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-j));
            fg0 fg0Var = u88Var.b;
            fg0 fg0Var2 = u88Var.b;
            fg0Var.l(hm.A2(N0 == null ? "" : N0.title), false);
            if (N0 == null || !N0.verified) {
                fg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(op7.d4);
            go2 go2Var = new go2(mutate, null);
            go2Var.x = true;
            int L = hm.L(16.0f);
            int L2 = hm.L(16.0f);
            go2Var.h = L;
            go2Var.n = L2;
            fg0Var2.i(go2Var);
            return;
        }
        if (this.s1 && !z2) {
            u88Var.b.l(nd6.M0(2131745337, null), false);
            u88Var.b.i(null);
            return;
        }
        TLRPC.User Y1 = ye7.t1(this.s2).Y1(Long.valueOf(j));
        if (Y1 == null || !Y1.verified) {
            u88Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(op7.d4);
            go2 go2Var2 = new go2(mutate2, null);
            go2Var2.x = true;
            int L3 = hm.L(16.0f);
            int L4 = hm.L(16.0f);
            go2Var2.h = L3;
            go2Var2.n = L4;
            u88Var.b.i(go2Var2);
        }
        if (Y1 != null) {
            u88Var.b.l(uw3.m(hm.A2(rw2.p(Y1)), u88Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            u88Var.b.l(null, false);
        }
    }

    public final void S0(float f, float f2, y5a y5aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != y5aVar) {
            this.b1 = y5aVar;
            if (y5aVar != null) {
                ImageReceiver imageReceiver = y5aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    nm nmVar = this.U0;
                    nmVar.d0 = null;
                    nmVar.a1.setShader(null);
                    nmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        w88 w88Var = this.E1;
        if (w88Var.a != null) {
            lfb lfbVar = this.z0;
            if (lfbVar.f != null) {
                String b = w88Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131744471, null)), 500);
                    return;
                }
                v78 v78Var = new v78(this, lfbVar.f.getContext(), b, b, ye7.t1(this.s2).l5() && (!(this.t1 || nec.C(this.r1)) || de2.t0(this.t1 ? ye7.t1(this.s2).N0(Long.valueOf(-this.r1)) : null)), new pv0(this.r0, (byte) 5));
                this.P2 = v78Var;
                v78Var.d2 = true;
                TL_stories.StoryItem storyItem = w88Var.a;
                storyItem.dialogId = this.r1;
                v78Var.A2 = storyItem;
                v78Var.n2 = new dj4((Object) this, (byte) 24);
                ((cfb) this.G1).h(v78Var);
            }
        }
    }

    public final void U0() {
        c88 c88Var = this.S0;
        f73 f73Var = this.r0;
        new d41(c88Var, f73Var).t(nd6.M0(2131743456, null), f73Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = nd6.M0(R.string.AppName, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        ieVar.U = nd6.M0(2131746913, null);
        ((cfb) this.G1).h(ieVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            w88 w88Var = this.E1;
            if (w88Var.a != null) {
                this.i3 = z;
                byte b = 0;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(w88Var.a);
                lfb lfbVar = ((cfb) this.G1).d;
                lfbVar.p1 = z;
                lfbVar.U();
                if (!z) {
                    if (this.h3.getReactionsWindow() != null) {
                        this.h3.getReactionsWindow().e();
                    }
                    this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new n78(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j3, z ? 1.0f : 0.0f);
                this.h3.setTransitionProgress(this.j3);
                ofFloat.addUpdateListener(new g78(this, (byte) 1));
                ofFloat.addListener(new m78(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(r53.g);
                ofFloat.start();
            }
        }
    }

    public final void X0(boolean z) {
        if (this.w0 == null) {
            ei5 ei5Var = new ei5(getContext(), 1);
            ei5Var.o(1.0f, -56.0f);
            this.w0 = ei5Var;
            ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
            this.S0.addView(this.w0, dve.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.w0.u(nd6.M0(z ? 2131744229 : 2131744079, null));
        this.w0.w();
    }

    public final void Y0() {
        if (this.w1) {
            return;
        }
        byte b = 1;
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                j66.o1(new qv0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            lfb lfbVar = this.z0;
            if (lfbVar != null) {
                lfbVar.k1 = true;
                lfbVar.U();
            }
            ye7.t1(this.s2).H0().a(this.r1, new j78(this, b));
            return;
        }
        p78 p78Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        hm.A3(i, p78Var, null);
        xx0.E.a();
        String r = this.r1 >= 0 ? nec.r(ye7.t1(this.s2).Y1(Long.valueOf(this.r1))) : "";
        boolean N3 = ye7.t1(this.s2).N3();
        f73 f73Var = this.r0;
        c88 c88Var = this.S0;
        (N3 ? new d41(c88Var, f73Var).Q(R.raw.star_premium_2, 36, hm.S2(nd6.a0(null, null, 2131743381, r))) : new d41(c88Var, f73Var).K(R.raw.star_premium_2, hm.S2(nd6.a0(null, null, 2131743381, r)), nd6.M0(2131743382, null), new c78(this, (byte) 11))).j();
    }

    public final boolean Z0(boolean z) {
        if (this.z0.R0) {
            z = !z;
        }
        int i = this.z1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.z1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.z1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        x88 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        lfb lfbVar = this.z0;
        lfbVar.getClass();
        if (j != 0 && storyItem != null) {
            lfb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        bfb bfbVar = lfbVar.o0;
        if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            v31 J = new d41(this.S0, this.r0).J(R.raw.forward, nd6.M0(2131748205, null), nd6.M0(2131743172, null), 5000, false, new c78(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ye7.t1(this.s2).r0(this.r1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.s2;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            str = Y1.first_name;
            z = Y1.stories_hidden;
            chat = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            str = N0.title;
            z = N0.stories_hidden;
            chat = N0;
        }
        hm.d3(new vt0(this, ye7.t1(this.s2), j, !z, str, chat), 200L);
    }

    public final void b0() {
        e9b e9bVar = this.u0;
        e9bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new vl(e9bVar, (byte) 1)).setDuration(150L).start();
        int L = hm.L(8.0f);
        e9b e9bVar2 = new e9b(getContext(), this.n1);
        this.u0 = e9bVar2;
        e9bVar2.setPadding(L, L, L, L);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, dve.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (ye7.t1(this.s2).l5()) {
            File f = this.E1.f();
            if (f == null || !f.exists()) {
                V0();
                return;
            }
            v78 v78Var = this.P2;
            if (v78Var != null) {
                v78Var.dismiss();
            }
            hm.d3(new c78(this, (byte) 8), 120L);
        }
    }

    public final void c0(boolean z) {
        ValueAnimator valueAnimator = this.S3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T3, z ? 1.0f : 0.0f);
        this.S3 = ofFloat;
        ofFloat.addUpdateListener(new g78(this, (byte) 2));
        this.S3.addListener(new m78(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(r53.h);
        this.S3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, s6c.H0()))) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0c11  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0c58  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0dbc A[EDGE_INSN: B:315:0x0dbc->B:316:0x0dbc BREAK  A[LOOP:0: B:304:0x0d96->B:313:0x0db9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0dcc  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0ddb  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0e8a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0e99  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0ebe  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0f5c  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0f93  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0fa8  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0fce  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0fef  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x1024  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x1042  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x1004  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0f06  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0e93  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0e58  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0e3c  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0d27  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(boolean z) {
        TL_stories.StoryItem storyItem;
        y8b y8bVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ifb ifbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        y8b y8bVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        zab zabVar;
        zab zabVar2;
        lfb lfbVar;
        boolean z7;
        p78 p78Var;
        y8b y8bVar3;
        v31 v31Var;
        TL_stories.StoryItem storyItem5;
        y8b y8bVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        wb6 wb6Var;
        TLRPC.MessageMedia messageMedia2;
        ei5 ei5Var;
        ei5 ei5Var2;
        s8b s8bVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        w88 w88Var;
        s88 s88Var;
        boolean z8;
        LinearLayout linearLayout;
        p78 p78Var2;
        byte b3;
        p78 p78Var3;
        u02 u02Var;
        jo2 jo2Var;
        yl7 yl7Var;
        w88 w88Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        y8b y8bVar5;
        y8b y8bVar6;
        ei5 ei5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        w88 w88Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        wb6 wb6Var2;
        lfb lfbVar2;
        wb6 wb6Var3;
        String str;
        wb6 wb6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        y8b y8bVar7;
        TLRPC.MessageMedia messageMedia3;
        s8b s8bVar2;
        if (this.l1.isEmpty() && this.m1.isEmpty()) {
            return;
        }
        this.L2 = true;
        w88 w88Var4 = this.E1;
        TL_stories.StoryItem storyItem12 = w88Var4.a;
        y8b y8bVar8 = w88Var4.b;
        String s = q9b.s();
        this.P0 = false;
        this.S2 = false;
        int i7 = this.z1;
        boolean z12 = this.J1;
        boolean z13 = this.K1;
        boolean z14 = this.L1;
        lfb lfbVar3 = this.z0;
        if (lfbVar3 == null || (s8bVar2 = lfbVar3.O0) == null || s8bVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(i7);
            int size = i7 - this.l1.size();
            y8bVar = (size < 0 || size >= this.m1.size()) ? null : (y8b) this.m1.get(size);
        } else {
            y8bVar = (i7 < 0 || i7 >= this.m1.size()) ? null : (y8b) this.m1.get(i7);
            int size2 = i7 - this.m1.size();
            storyItem = (size2 < 0 || size2 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.E1.c = null;
        if (y8bVar != null) {
            this.K1 = false;
            boolean z15 = y8bVar.J;
            this.L1 = z15;
            this.J1 = !z15;
            nm nmVar = this.U0;
            nmVar.B0 = false;
            nmVar.t1 = (short) 150;
            Bitmap bitmap = y8bVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (y8bVar.s || y8bVar.I) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                y8bVar7 = y8bVar;
                this.U0.Y(null, null, ep5.g(y8bVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                y8bVar7 = y8bVar;
                this.U0.Y(null, null, ep5.g(y8bVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            w88 w88Var5 = this.E1;
            w88Var5.b = y8bVar7;
            w88Var5.j = null;
            w88Var5.i = null;
            w88Var5.a = null;
            w88Var5.d = false;
            w88Var5.e = w88Var5.j();
            TL_stories.StoryItem storyItem14 = w88Var5.a;
            w88Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.Z0.d(null, sbb.a(y8bVar7.c), this.a1);
            this.K2 = false;
            this.J2 = false;
            this.I2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.J1 = false;
            this.K1 = false;
            this.L1 = false;
            if (storyItem13 == null) {
                lfb lfbVar4 = this.z0;
                if (lfbVar4 != null) {
                    lfbVar4.o(true);
                    return;
                }
                return;
            }
            y8b s2 = this.I1.s(this.r1, storyItem13);
            if (s2 != null) {
                this.K1 = true;
                nm nmVar2 = this.U0;
                nmVar2.B0 = false;
                nmVar2.t1 = this.Y0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    y8bVar2 = s2;
                    nmVar2.Z(null, null, ep5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    y8bVar2 = s2;
                    nmVar2.Z(null, null, ep5.g(str2), s, null, 0L, null, null, 0);
                }
                w88 w88Var6 = this.E1;
                w88Var6.b = y8bVar2;
                w88Var6.j = null;
                w88Var6.i = null;
                w88Var6.a = null;
                w88Var6.d = false;
                w88Var6.e = w88Var6.j();
                TL_stories.StoryItem storyItem15 = w88Var6.a;
                w88Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.Z0.d(null, sbb.a(y8bVar2.c), this.a1);
                this.E1.c = storyItem13;
                this.K2 = false;
                this.J2 = false;
                this.I2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z17 = messageMedia4 != null && s67.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.r1;
                nm nmVar3 = this.U0;
                nmVar3.B0 = z3;
                nmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.S2 = true;
                    ye7.t1(this.s2).P1().o(storyItem13.id, this.r1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z17) {
                            BitmapDrawable i8 = messageMedia6 != null ? dp5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (dp5.z().F(ep5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.U0.Y(null, null, ep5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.U0.Y(null, null, ep5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? dp5.i(photo.sizes) : null;
                            nm nmVar4 = this.U0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                nmVar4.Z(ep5.g(str4), s, ep5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                nmVar4.Z(ep5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        lfb lfbVar5 = this.z0;
                        Drawable t = ((lfbVar5.O0 != null || lfbVar5.N0) && (ifbVar = lfbVar5.t0) != null && (imageReceiver = ifbVar.c) != null && ifbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.r1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z17) {
                            TLRPC.PhotoSize u = ad4.u(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = dp5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.U0.Y(null, null, ep5.b(z8b.B(this.s2, storyItem13)), s.concat("_pframe"), ep5.c(u, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.U0.f();
                            } else {
                                if (t == null) {
                                    t = dp5.i(arrayList);
                                }
                                TLRPC.PhotoSize u2 = ad4.u(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                ad4.u(800, photo2.sizes);
                                nm nmVar5 = this.U0;
                                ep5 i10 = ep5.i(u2, photo2);
                                z6 = z5;
                                nmVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.r1;
                this.Z0.c(z ? null : storyItem13, this.a1);
                this.E1.k(storyItem13);
                boolean z18 = (this.S2 || (storyItem3 = this.E1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.K2 = z18;
                this.I2 = z18;
                if (z18) {
                    z18 = this.E1.a() && this.E1.a.isPublic;
                    this.I2 = z18;
                }
                if (z18) {
                    TL_stories.StoryItem storyItem16 = this.E1.a;
                    z18 = storyItem16.pinned || !q9b.w(this.s2, storyItem16);
                    this.I2 = z18;
                }
                this.J2 = z18;
                if (z18 && this.t1) {
                    TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                    this.J2 = N0 != null && de2.t0(N0);
                }
                if (this.K2) {
                    boolean z19 = this.t1;
                    int i11 = this.s2;
                    if (z19) {
                        TLRPC.Chat N02 = ye7.t1(i11).N0(Long.valueOf(-this.r1));
                        this.K2 = (N02 == null || de2.K(N02, false) == null) ? false : true;
                    } else {
                        TLRPC.User Y1 = ye7.t1(i11).Y1(Long.valueOf(this.r1));
                        this.K2 = (Y1 == null || nec.p(Y1) == null || !this.E1.a.isPublic) ? false : true;
                    }
                }
                nr7.l0.c(new dr7(nr7.n(this.s2), this.r1, storyItem13.id, (byte) 1));
                storyItem4 = this.E1.a;
                if (storyItem4 != null && !z) {
                    this.z0.P0 = storyItem4.id;
                }
                this.z0.o0.A();
                this.O2 = true;
                if (!this.s1 || this.t1) {
                    i1(false);
                }
                w88 w88Var7 = this.E1;
                TL_stories.StoryItem storyItem17 = w88Var7.a;
                y8b y8bVar9 = w88Var7.b;
                boolean z20 = ((storyItem17 == null ? storyItem17.id : (y8bVar9 == null || (zabVar = y8bVar9.c) == null) ? 0 : zabVar.f) == (storyItem12 == null ? storyItem12.id : (y8bVar8 == null || (zabVar2 = y8bVar8.c) == null) ? 0 : zabVar2.f) && (y8bVar8 == null || storyItem17 == null || !TextUtils.equals(y8bVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.K1 == z6 && this.J1 == z2 && this.L1 == z4)) ? false : true;
                lfbVar = this.z0;
                if (lfbVar != null && (wb6Var4 = lfbVar.B0) != null) {
                    i6 = this.F3;
                    groupCall = wb6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((y8bVar8 != null || (str = y8bVar8.e) == null || !str.equals(this.E1.c())) && (storyItem12 == null || (storyItem5 = this.E1.a) == null || storyItem12.id != storyItem5.id)) {
                            p78Var = this.R1;
                            if (p78Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(p78Var.getEditField().getText())) {
                                    lfb lfbVar6 = this.z0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.R1.getEditField().getText();
                                    lfbVar6.getClass();
                                    lfb.N(j2, storyItem12, text);
                                }
                                gv3 editField = this.R1.getEditField();
                                lfb lfbVar7 = this.z0;
                                long j3 = this.r1;
                                TL_stories.StoryItem storyItem18 = this.E1.a;
                                lfbVar7.getClass();
                                editField.setText(lfb.x(j3, storyItem18));
                                boolean z22 = this.E1.f;
                                p78 p78Var4 = this.R1;
                                if (z22) {
                                    p78Var4.I1(false, false, false);
                                } else {
                                    p78Var4.I1(true, true, false);
                                }
                            }
                            if (this.E1.f) {
                                F0();
                            }
                            this.a1.c();
                            this.M0 = 0L;
                            this.O0 = false;
                            y8bVar3 = this.E1.b;
                            if (y8bVar3 != null) {
                                v49 v49Var = this.e1.d;
                                if (v49Var != null) {
                                    v49Var.e(false, y8bVar3.h);
                                }
                                this.e1.a.invalidate();
                            } else if (!z21) {
                                this.e1.h = 0.0f;
                            }
                            c88 c88Var = this.S0;
                            v31Var = v31.x;
                            if (v31Var != null && v31Var.h == c88Var) {
                                v31Var.b();
                            }
                            this.A0.J();
                            g0();
                            z7 = true;
                        }
                        if (!z7 || (y8bVar8 != null && this.E1.b == null)) {
                            this.e1.setOnSubtitleClick(null);
                            this.F3 = 0;
                            R0(this.r1, false, this.E1.f);
                            y8bVar4 = this.E1.b;
                            if (y8bVar4 != null) {
                                charSequence2 = y8bVar4.J ? nd6.L0(2131750777) : q9b.u(this.e1.c[0], this.K1);
                            } else {
                                boolean A0 = A0();
                                w88 w88Var8 = this.E1;
                                if (A0) {
                                    TL_stories.StoryItem storyItem19 = w88Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = nd6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = nd6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        lfb lfbVar8 = this.z0;
                                        if (lfbVar8 != null && (s8bVar = lfbVar8.O0) != null && (storyItem7 = this.E1.a) != null && s8bVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new do2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.e1.b(charSequence, z21);
                                    }
                                    ei5Var = this.v0;
                                    if (ei5Var != null) {
                                        ei5Var.f(false);
                                    }
                                    ei5Var2 = this.w0;
                                    if (ei5Var2 != null) {
                                        ei5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = w88Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.L0(2131748547));
                                        spannableStringBuilder.setSpan(new eb6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        lfb lfbVar9 = this.z0;
                                        if (lfbVar9 == null || (wb6Var = lfbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = wb6Var.s;
                                            i2 = 1;
                                            this.F3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) nd6.I(Math.max(i2, this.F3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = nd6.L0(2131752593);
                                    } else {
                                        b2 = 2;
                                        if (w88Var8.g() != null) {
                                            y9b g = this.E1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new do2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                gd0 gd0Var = new gd0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(gd0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.s2;
                                                if (longValue > 0) {
                                                    TLRPC.User Y12 = ye7.t1(i12).Y1(g.b);
                                                    gd0Var.e(Y12);
                                                    spannableStringBuilder2.append((CharSequence) nec.r(Y12));
                                                } else {
                                                    TLRPC.Chat N03 = ye7.t1(i12).N0(Long.valueOf(-g.b.longValue()));
                                                    gd0Var.b(N03);
                                                    if (N03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) N03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.E1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.e1.setOnSubtitleClick(new qx5(this, g, (byte) 17));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            uq3 uq3Var = new uq3();
                                            uq3Var.b = hm.L(1.5f);
                                            uq3Var.c = 5.0f;
                                            spannableString4.setSpan(uq3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) nd6.P(this.E1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.u1 || (storyItem6 = this.E1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = nd6.X(this.E1.a.date);
                                                String str6 = X;
                                                if (this.E1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    uq3 uq3Var2 = new uq3();
                                                    uq3Var2.b = hm.L(1.5f);
                                                    uq3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(uq3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) nd6.L0(2131751143));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                gd0 gd0Var2 = new gd0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(gd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = fh3.n(this.E1.a.from_id);
                                                int i13 = this.s2;
                                                if (n > 0) {
                                                    TLRPC.User Y13 = ye7.t1(i13).Y1(Long.valueOf(n));
                                                    gd0Var2.e(Y13);
                                                    spannableStringBuilder3.append((CharSequence) nec.r(Y13));
                                                } else {
                                                    TLRPC.Chat N04 = ye7.t1(i13).N0(Long.valueOf(-n));
                                                    gd0Var2.b(N04);
                                                    if (N04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) N04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.e1.setOnSubtitleClick(new lz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                uq3 uq3Var3 = new uq3();
                                                uq3Var3.b = hm.L(1.5f);
                                                uq3Var3.c = 5.0f;
                                                spannableString6.setSpan(uq3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) nd6.P(this.E1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ei5Var = this.v0;
                                    if (ei5Var != null) {
                                    }
                                    ei5Var2 = this.w0;
                                    if (ei5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ei5Var = this.v0;
                            if (ei5Var != null) {
                            }
                            ei5Var2 = this.w0;
                            if (ei5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        w88 w88Var9 = this.E1;
                        storyItem8 = w88Var9.a;
                        if (storyItem12 == storyItem8 && y8bVar8 == w88Var9.b) {
                        }
                        this.E1.l();
                        w88Var = this.E1;
                        if ((!w88Var.g || storyItem12 != w88Var.a) && (s88Var = this.G1) != null) {
                            lfb lfbVar10 = ((cfb) s88Var).d;
                            lfbVar10.Z0 = false;
                            lfbVar10.U();
                        }
                        w88 w88Var10 = this.E1;
                        z8 = (w88Var10.f || (lfbVar2 = this.z0) == null || (wb6Var3 = lfbVar2.B0) == null || !w88Var10.i(wb6Var3.j()) || !this.z0.B0.e()) ? false : true;
                        if (z8 != this.w1) {
                            this.w1 = z8;
                            if (z8) {
                                p0();
                            }
                            if (this.W1 != null && (this.v1 || this.w1)) {
                                e1();
                            }
                            p78 p78Var5 = this.R1;
                            if (p78Var5 != null) {
                                p78Var5.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                                this.R1.L2();
                            }
                            h0(true);
                        }
                        linearLayout = this.W1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.v1 || this.E1.f) && !this.w1) ? 8 : 0);
                        }
                        if (this.S2) {
                            t0();
                            q0();
                            this.Q2.setVisibility(0);
                            this.R2.setVisibility(0);
                            this.K2 = false;
                            this.J2 = false;
                            this.I2 = false;
                            p78 p78Var6 = this.R1;
                            if (p78Var6 != null) {
                                p78Var6.setVisibility(8);
                            }
                            x78 x78Var = this.M1;
                            if (x78Var != null) {
                                x78Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.E0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat N05 = this.r1 < j ? ye7.t1(this.s2).N0(Long.valueOf(-this.r1)) : null;
                            if (this.E1.f) {
                                if (this.R1 == null) {
                                    l0();
                                }
                                k0();
                                o0();
                                n0();
                                b3 = 0;
                                this.R1.setVisibility(0);
                            } else {
                                if ((nec.C(this.r1) || A0()) && (p78Var2 = this.R1) != null) {
                                    p78Var2.setVisibility(8);
                                } else if (!this.s1 && ((!this.t1 || (this.u1 && (de2.q(N05) || de2.s0(N05)))) && (p78Var3 = this.R1) != null)) {
                                    b3 = 0;
                                    p78Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            p78 p78Var7 = this.R1;
                            if (p78Var7 != null) {
                                p78Var7.setOnSendButtonLongClick(this.E1.f ? new f78(this, b3) : null);
                                p78 p78Var8 = this.R1;
                                boolean z23 = this.E1.f;
                                v0(true);
                                p78Var8.W1(z23);
                                this.R1.d2(this.E1.f && !v0(true) && (this.l2 || this.R1.X0), true);
                            }
                            if (this.v1 && this.W1 == null) {
                                p0();
                            }
                            if (this.W1 != null) {
                                if (this.v1 || this.w1) {
                                    e1();
                                }
                                this.W1.setVisibility(((!this.v1 || this.E1.f) && !this.w1) ? 8 : 0);
                            }
                            p78 p78Var9 = this.R1;
                            if (p78Var9 != null) {
                                p78Var9.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                            }
                            x78 x78Var2 = this.M1;
                            if (x78Var2 != null) {
                                x78Var2.setVisibility((!this.s1 || this.E1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.Q2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (nec.C(this.r1)) {
                                q0();
                                this.R2.setVisibility(0);
                            } else {
                                xb xbVar = this.R2;
                                if (xbVar != null) {
                                    xbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.E0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(A0() ? 8 : 0);
                            }
                        }
                        u02Var = this.S1;
                        if (u02Var != null) {
                            p78 p78Var10 = this.R1;
                            u02Var.setVisibility((p78Var10 == null || p78Var10.getVisibility() != 0 || this.E1.f) ? 8 : 0);
                        }
                        jo2Var = this.N1;
                        if (jo2Var != null) {
                            jo2Var.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.N1.a(this.B0.g0, false);
                            this.N1.setCount(this.B0.getUnreadMessagesCount());
                        }
                        yl7Var = this.Q1;
                        if (yl7Var != null) {
                            if (!this.S2) {
                                w88 w88Var11 = this.E1;
                                if (w88Var11.f && (wb6Var2 = wb6.N) != null && w88Var11.i(wb6Var2.j())) {
                                    i5 = 0;
                                    yl7Var.setVisibility(i5);
                                    yl7 yl7Var2 = this.Q1;
                                    wb6 wb6Var5 = wb6.N;
                                    yl7Var2.b(wb6Var5 == null && wb6Var5.r(), true);
                                    yl7 yl7Var3 = this.Q1;
                                    wb6 wb6Var6 = wb6.N;
                                    yl7Var3.a(wb6Var6 != null || wb6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            yl7Var.setVisibility(i5);
                            yl7 yl7Var22 = this.Q1;
                            wb6 wb6Var52 = wb6.N;
                            yl7Var22.b(wb6Var52 == null && wb6Var52.r(), true);
                            yl7 yl7Var32 = this.Q1;
                            wb6 wb6Var62 = wb6.N;
                            yl7Var32.a(wb6Var62 != null || wb6Var62.G, true);
                        }
                        if (this.P1 != null) {
                            this.O1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.P1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P1.getLayoutParams();
                            yl7 yl7Var4 = this.Q1;
                            int L = hm.L((yl7Var4 == null || yl7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != L) {
                                layoutParams.rightMargin = L;
                                this.P1.setLayoutParams(layoutParams);
                            }
                        }
                        w88Var2 = this.E1;
                        if (!w88Var2.f || ((w88Var2.h == null && w88Var2.g() == null && this.E1.e() == null) || this.S2)) {
                            if (this.A1) {
                                lfb lfbVar11 = ((cfb) this.G1).d;
                                lfbVar11.L0 = false;
                                lfbVar11.U();
                                s88 s88Var2 = this.G1;
                                this.Z2 = false;
                                ((cfb) s88Var2).e();
                            }
                            this.A0.setVisibility(8);
                        } else {
                            dab dabVar = this.A0.b0;
                            w88 w88Var12 = this.E1;
                            CharSequence charSequence3 = w88Var12.h;
                            y9b g2 = w88Var12.g();
                            y9b e = this.E1.e();
                            if (this.z0.Z0) {
                                w88 w88Var13 = this.E1;
                                if (!w88Var13.g && (storyItem11 = w88Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    dabVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                                    this.A0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            dabVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                            this.A0.setVisibility(0);
                        }
                        storyItem9 = this.E1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.B0.q(this.r1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.B0.p(false, false);
                                    this.A3 = j;
                                    p78 p78Var11 = this.R1;
                                    if (p78Var11 != null) {
                                        p78Var11.P(true);
                                        this.R1.O2();
                                        h0(true);
                                    }
                                }
                                this.B0.setVisibility(0);
                                this.S0.invalidate();
                                if (this.G1 != null && C0()) {
                                    ((cfb) this.G1).a(this.z1, this.r1);
                                }
                                z9 = this.t1;
                                ImageView imageView3 = this.D0;
                                boolean z24 = this.I2;
                                if (z9) {
                                    if (z24 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    x78 x78Var3 = this.F0;
                                    if (x78Var3 != null) {
                                        x78Var3.setVisibility(8);
                                    }
                                    this.t0.setVisibility((this.s1 || this.E1.f) ? 8 : 0);
                                    this.t0.getLayoutParams().width = hm.L(40.0f);
                                } else {
                                    if (z24 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    x78 x78Var4 = this.F0;
                                    if (x78Var4 != null) {
                                        x78Var4.setVisibility((!this.J2 || this.E1.f) ? 8 : 0);
                                    }
                                    this.t0.setVisibility((this.L1 || this.E1.f) ? 8 : 0);
                                }
                                this.t0.requestLayout();
                                this.z0.e1.append(this.r1, i);
                                if (this.A1) {
                                    L0(0L);
                                    d1();
                                    this.U0.b();
                                }
                                this.B0.setLivePlayer(this.z0.B0);
                                this.B1 = 0;
                                if (this.z0.O0 != null && (storyItem10 = this.E1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.z0.O0.i.size()) {
                                            s67 s67Var = (s67) this.z0.O0.i.get(i4);
                                            if (s67Var != null && s67Var.e1() == i14) {
                                                this.B1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.z1;
                                this.C1 = i15;
                                int i16 = this.q1;
                                this.D1 = i16;
                                if (this.z0.R0) {
                                    this.C1 = (i16 - 1) - i15;
                                }
                                z10 = this.E1.e;
                                b6 b6Var = this.o0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.U2 = this.E1.h() ? 1.0f : 0.5f;
                                    boolean h = this.E1.h();
                                    t49 t49Var = this.p0;
                                    if (h) {
                                        t49Var.setVisibility(0);
                                        this.q0.setVisibility(8);
                                        b6 b6Var2 = this.o0;
                                        this.z0.getClass();
                                        b6Var2.setContentDescription(nd6.L0(!lfb.D1 ? 2131748036 : 2131743472));
                                    } else {
                                        t49Var.setVisibility(8);
                                        this.q0.setVisibility(0);
                                        this.o0.setContentDescription(nd6.L0(2131747850));
                                    }
                                    this.o0.setAlpha((1.0f - this.T3) * this.U2);
                                }
                                w88 w88Var14 = this.E1;
                                y8bVar5 = w88Var14.b;
                                if (y8bVar5 == null) {
                                    this.s0.a(this.s1, y8bVar5, z20 && this.R3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = w88Var14.a;
                                    xcb xcbVar = this.s0;
                                    boolean z25 = this.s1;
                                    if (storyItem21 != null) {
                                        xcbVar.b(z25, storyItem21, z20 && this.R3);
                                    } else {
                                        xcbVar.b(z25, null, z20 && this.R3);
                                    }
                                }
                                this.R3 = false;
                                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hm.L(44.0f) : 0.0f);
                                if (z7) {
                                    this.g3 = false;
                                    TL_stories.StoryItem storyItem22 = this.E1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.u0.setReaction(null);
                                    } else {
                                        this.u0.setReaction(l79.d(reaction));
                                    }
                                }
                                y8bVar6 = this.E1.b;
                                if (y8bVar6 == null && y8bVar6.J) {
                                    m0();
                                    this.Z1.set(this.E1.b.c.x);
                                    this.Z1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.a2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.a2 = null;
                                    }
                                    abb abbVar = this.Z1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = abbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(r53.h);
                                        this.a2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        abbVar.setAlpha(1.0f);
                                    }
                                } else if (this.Z1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.a2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.a2 = null;
                                    }
                                    if (z20 && this.Z1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.Z1.animate().alpha(0.0f).setDuration(180L).setInterpolator(r53.h).withEndAction(new c78(this, b2));
                                        this.a2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.Z1.setAlpha(0.0f);
                                        this.Z1.setVisibility(8);
                                    }
                                }
                                v88 v88Var = this.n1;
                                this.z0.getClass();
                                v88Var.a(lfb.D1, false);
                                if (this.A1 && this.E1.a != null) {
                                    fd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                                }
                                if (this.s1) {
                                    r6a.d(this.s2, this.r1, this.E1.a);
                                }
                                fg0 fg0Var = this.e1.b;
                                s8b s8bVar3 = this.z0.O0;
                                fg0Var.setPadding(0, 0, (s8bVar3 != null || s8bVar3.g() == this.D1) ? 0 : hm.L(56.0f), 0);
                                ye7.t1(this.s2).j4.k(this.E1.a);
                                if (!z && !this.s1 && this.p3 == null && !rha.S && rha.T) {
                                    c78 c78Var = new c78(this, (byte) 3);
                                    this.p3 = c78Var;
                                    hm.d3(c78Var, 500L);
                                }
                                ei5Var3 = this.w0;
                                if ((ei5Var3 != null || !ei5Var3.W) && this.E1.h()) {
                                    this.z0.getClass();
                                    if (lfb.D1) {
                                        i3 = 0;
                                        if (ye7.f1().getInt("taptostorysoundhint", 0) < 2) {
                                            hm.r(this.G3);
                                            hm.d3(this.G3, 250L);
                                        }
                                        imageView = this.m0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!A0() || B0() || ((w88Var3 = this.E1) != null && w88Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.n0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.E1.f || this.s0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.m0;
                                if (imageView != null) {
                                }
                                imageView2 = this.n0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.B0.q(this.r1, null);
                        this.B0.setVisibility(8);
                        this.S0.invalidate();
                        if (this.G1 != null) {
                            ((cfb) this.G1).a(this.z1, this.r1);
                        }
                        z9 = this.t1;
                        ImageView imageView32 = this.D0;
                        boolean z242 = this.I2;
                        if (z9) {
                        }
                        this.t0.requestLayout();
                        this.z0.e1.append(this.r1, i);
                        if (this.A1) {
                        }
                        this.B0.setLivePlayer(this.z0.B0);
                        this.B1 = 0;
                        if (this.z0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.z0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.z1;
                        this.C1 = i152;
                        int i162 = this.q1;
                        this.D1 = i162;
                        if (this.z0.R0) {
                        }
                        z10 = this.E1.e;
                        b6 b6Var3 = this.o0;
                        if (z10) {
                        }
                        w88 w88Var142 = this.E1;
                        y8bVar5 = w88Var142.b;
                        if (y8bVar5 == null) {
                        }
                        this.R3 = false;
                        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hm.L(44.0f) : 0.0f);
                        if (z7) {
                        }
                        y8bVar6 = this.E1.b;
                        if (y8bVar6 == null) {
                        }
                        if (this.Z1 != null) {
                        }
                        v88 v88Var2 = this.n1;
                        this.z0.getClass();
                        v88Var2.a(lfb.D1, false);
                        if (this.A1) {
                            fd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                        }
                        if (this.s1) {
                        }
                        fg0 fg0Var2 = this.e1.b;
                        s8b s8bVar32 = this.z0.O0;
                        fg0Var2.setPadding(0, 0, (s8bVar32 != null || s8bVar32.g() == this.D1) ? 0 : hm.L(56.0f), 0);
                        ye7.t1(this.s2).j4.k(this.E1.a);
                        if (!z) {
                            c78 c78Var2 = new c78(this, (byte) 3);
                            this.p3 = c78Var2;
                            hm.d3(c78Var2, 500L);
                        }
                        ei5Var3 = this.w0;
                        if (ei5Var3 != null) {
                        }
                        this.z0.getClass();
                        if (lfb.D1) {
                        }
                        i3 = 0;
                        imageView = this.m0;
                        if (imageView != null) {
                        }
                        imageView2 = this.n0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (y8bVar8 != null) {
                }
                p78Var = this.R1;
                if (p78Var != null) {
                }
                if (this.E1.f) {
                }
                this.a1.c();
                this.M0 = 0L;
                this.O0 = false;
                y8bVar3 = this.E1.b;
                if (y8bVar3 != null) {
                }
                c88 c88Var2 = this.S0;
                v31Var = v31.x;
                if (v31Var != null) {
                    v31Var.b();
                }
                this.A0.J();
                g0();
                z7 = true;
                if (z7) {
                }
                this.e1.setOnSubtitleClick(null);
                this.F3 = 0;
                R0(this.r1, false, this.E1.f);
                y8bVar4 = this.E1.b;
                if (y8bVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ei5Var = this.v0;
                if (ei5Var != null) {
                }
                ei5Var2 = this.w0;
                if (ei5Var2 != null) {
                }
                w88 w88Var92 = this.E1;
                storyItem8 = w88Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.E1.l();
                w88Var = this.E1;
                if (!w88Var.g) {
                }
                lfb lfbVar102 = ((cfb) s88Var).d;
                lfbVar102.Z0 = false;
                lfbVar102.U();
                w88 w88Var102 = this.E1;
                if (w88Var102.f) {
                }
                if (z8 != this.w1) {
                }
                linearLayout = this.W1;
                if (linearLayout != null) {
                }
                if (this.S2) {
                }
                u02Var = this.S1;
                if (u02Var != null) {
                }
                jo2Var = this.N1;
                if (jo2Var != null) {
                }
                yl7Var = this.Q1;
                if (yl7Var != null) {
                }
                if (this.P1 != null) {
                }
                w88Var2 = this.E1;
                if (w88Var2.f) {
                }
                if (this.A1) {
                }
                this.A0.setVisibility(8);
                storyItem9 = this.E1.a;
                if (storyItem9 != null) {
                }
                this.B0.q(this.r1, null);
                this.B0.setVisibility(8);
                this.S0.invalidate();
                if (this.G1 != null) {
                }
                z9 = this.t1;
                ImageView imageView322 = this.D0;
                boolean z2422 = this.I2;
                if (z9) {
                }
                this.t0.requestLayout();
                this.z0.e1.append(this.r1, i);
                if (this.A1) {
                }
                this.B0.setLivePlayer(this.z0.B0);
                this.B1 = 0;
                if (this.z0.O0 != null) {
                }
                int i1522 = this.z1;
                this.C1 = i1522;
                int i1622 = this.q1;
                this.D1 = i1622;
                if (this.z0.R0) {
                }
                z10 = this.E1.e;
                b6 b6Var32 = this.o0;
                if (z10) {
                }
                w88 w88Var1422 = this.E1;
                y8bVar5 = w88Var1422.b;
                if (y8bVar5 == null) {
                }
                this.R3 = false;
                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hm.L(44.0f) : 0.0f);
                if (z7) {
                }
                y8bVar6 = this.E1.b;
                if (y8bVar6 == null) {
                }
                if (this.Z1 != null) {
                }
                v88 v88Var22 = this.n1;
                this.z0.getClass();
                v88Var22.a(lfb.D1, false);
                if (this.A1) {
                }
                if (this.s1) {
                }
                fg0 fg0Var22 = this.e1.b;
                s8b s8bVar322 = this.z0.O0;
                fg0Var22.setPadding(0, 0, (s8bVar322 != null || s8bVar322.g() == this.D1) ? 0 : hm.L(56.0f), 0);
                ye7.t1(this.s2).j4.k(this.E1.a);
                if (!z) {
                }
                ei5Var3 = this.w0;
                if (ei5Var3 != null) {
                }
                this.z0.getClass();
                if (lfb.D1) {
                }
                i3 = 0;
                imageView = this.m0;
                if (imageView != null) {
                }
                imageView2 = this.n0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.E1.a;
        if (storyItem4 != null) {
            this.z0.P0 = storyItem4.id;
        }
        this.z0.o0.A();
        this.O2 = true;
        if (!this.s1) {
        }
        i1(false);
        w88 w88Var72 = this.E1;
        TL_stories.StoryItem storyItem172 = w88Var72.a;
        y8b y8bVar92 = w88Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (y8bVar92 == null || (zabVar = y8bVar92.c) == null) ? 0 : zabVar.f) == (storyItem12 == null ? storyItem12.id : (y8bVar8 == null || (zabVar2 = y8bVar8.c) == null) ? 0 : zabVar2.f)) {
        }
        if (z20) {
        }
        lfbVar = this.z0;
        if (lfbVar != null) {
            i6 = this.F3;
            groupCall = wb6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (y8bVar8 != null) {
        }
        p78Var = this.R1;
        if (p78Var != null) {
        }
        if (this.E1.f) {
        }
        this.a1.c();
        this.M0 = 0L;
        this.O0 = false;
        y8bVar3 = this.E1.b;
        if (y8bVar3 != null) {
        }
        c88 c88Var22 = this.S0;
        v31Var = v31.x;
        if (v31Var != null) {
        }
        this.A0.J();
        g0();
        z7 = true;
        if (z7) {
        }
        this.e1.setOnSubtitleClick(null);
        this.F3 = 0;
        R0(this.r1, false, this.E1.f);
        y8bVar4 = this.E1.b;
        if (y8bVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ei5Var = this.v0;
        if (ei5Var != null) {
        }
        ei5Var2 = this.w0;
        if (ei5Var2 != null) {
        }
        w88 w88Var922 = this.E1;
        storyItem8 = w88Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.E1.l();
        w88Var = this.E1;
        if (!w88Var.g) {
        }
        lfb lfbVar1022 = ((cfb) s88Var).d;
        lfbVar1022.Z0 = false;
        lfbVar1022.U();
        w88 w88Var1022 = this.E1;
        if (w88Var1022.f) {
        }
        if (z8 != this.w1) {
        }
        linearLayout = this.W1;
        if (linearLayout != null) {
        }
        if (this.S2) {
        }
        u02Var = this.S1;
        if (u02Var != null) {
        }
        jo2Var = this.N1;
        if (jo2Var != null) {
        }
        yl7Var = this.Q1;
        if (yl7Var != null) {
        }
        if (this.P1 != null) {
        }
        w88Var2 = this.E1;
        if (w88Var2.f) {
        }
        if (this.A1) {
        }
        this.A0.setVisibility(8);
        storyItem9 = this.E1.a;
        if (storyItem9 != null) {
        }
        this.B0.q(this.r1, null);
        this.B0.setVisibility(8);
        this.S0.invalidate();
        if (this.G1 != null) {
        }
        z9 = this.t1;
        ImageView imageView3222 = this.D0;
        boolean z24222 = this.I2;
        if (z9) {
        }
        this.t0.requestLayout();
        this.z0.e1.append(this.r1, i);
        if (this.A1) {
        }
        this.B0.setLivePlayer(this.z0.B0);
        this.B1 = 0;
        if (this.z0.O0 != null) {
        }
        int i15222 = this.z1;
        this.C1 = i15222;
        int i16222 = this.q1;
        this.D1 = i16222;
        if (this.z0.R0) {
        }
        z10 = this.E1.e;
        b6 b6Var322 = this.o0;
        if (z10) {
        }
        w88 w88Var14222 = this.E1;
        y8bVar5 = w88Var14222.b;
        if (y8bVar5 == null) {
        }
        this.R3 = false;
        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hm.L(44.0f) : 0.0f);
        if (z7) {
        }
        y8bVar6 = this.E1.b;
        if (y8bVar6 == null) {
        }
        if (this.Z1 != null) {
        }
        v88 v88Var222 = this.n1;
        this.z0.getClass();
        v88Var222.a(lfb.D1, false);
        if (this.A1) {
        }
        if (this.s1) {
        }
        fg0 fg0Var222 = this.e1.b;
        s8b s8bVar3222 = this.z0.O0;
        fg0Var222.setPadding(0, 0, (s8bVar3222 != null || s8bVar3222.g() == this.D1) ? 0 : hm.L(56.0f), 0);
        ye7.t1(this.s2).j4.k(this.E1.a);
        if (!z) {
        }
        ei5Var3 = this.w0;
        if (ei5Var3 != null) {
        }
        this.z0.getClass();
        if (lfb.D1) {
        }
        i3 = 0;
        imageView = this.m0;
        if (imageView != null) {
        }
        imageView2 = this.n0;
        if (imageView2 != null) {
        }
    }

    public final void d0(Runnable runnable) {
        if (ye7.t1(this.s2).y2()) {
            i5.b(this.s2);
            return;
        }
        int i = rha.b0;
        if (i <= 0 || !this.a3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        rha.b0 = i2;
        rha.Q(i2);
        ie ieVar = new ie(0, this.r0, getContext());
        ieVar.setTitle(nd6.M0(2131744510, null));
        ieVar.m(nd6.M0(2131744511, null));
        String M0 = nd6.M0(2131746440, null);
        te teVar = new te(runnable, (byte) 15);
        ieVar.m0 = M0;
        ieVar.n0 = teVar;
        String M02 = nd6.M0(2131752538, null);
        pw7 pw7Var = new pw7((byte) 23);
        ieVar.o0 = M02;
        ieVar.p0 = pw7Var;
        ieVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1() {
        ArrayList arrayList;
        int i;
        ImageReceiver imageReceiver;
        boolean isEmpty;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i2;
        String str;
        TL_stories.StoryItem storyItem;
        ArrayList<TLRPC.PhotoSize> arrayList6;
        int i3;
        String str2;
        TL_stories.StoryItem storyItem2;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        String sb;
        int max = (int) (Math.max(hm.b1().x, hm.b1().y) / hm.p);
        String m = te4.m(max, max, "_");
        ArrayList arrayList11 = this.H3;
        arrayList11.clear();
        ArrayList arrayList12 = this.I3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.X0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((f69) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.z1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.V0;
                if (i < 0) {
                    imageReceiver.f();
                    int i9 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                ArrayList arrayList14 = this.m1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.l1;
                if (isEmpty && i >= arrayList2.size()) {
                    Q0((y8b) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.r1;
                    storyItem3.dialogId = j;
                    y8b s = this.I1.s(j, storyItem3);
                    if (s != null) {
                        Q0(s, imageReceiver, m);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !s67.J4(messageMedia.getDocument())) ? i5 : 1;
                        String str3 = storyItem3.attachPath;
                        TLRPC.MessageMedia messageMedia2 = storyItem3.media;
                        int i11 = i10;
                        if (str3 != null) {
                            if (messageMedia2 == null) {
                                i11 = str3.toLowerCase().endsWith(".mp4");
                            }
                            String str4 = storyItem3.attachPath;
                            if (i11 != 0) {
                                str2 = null;
                                arrayList3 = arrayList11;
                                i2 = i7;
                                arrayList4 = arrayList12;
                                storyItem2 = storyItem3;
                                arrayList5 = arrayList;
                                i3 = i5;
                                imageReceiver.Y(ep5.g(str4), m.concat("_pframe"), ep5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(ep5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                m = str5;
                            }
                            str = str2;
                            storyItem = storyItem2;
                            i4 = i3;
                        } else {
                            arrayList3 = arrayList11;
                            arrayList4 = arrayList12;
                            boolean z = i5;
                            arrayList5 = arrayList;
                            i2 = i7;
                            ImageReceiver imageReceiver2 = imageReceiver;
                            if (i10 != 0) {
                                TLRPC.PhotoSize w = ad4.w(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                ep5 b = ep5.b(z8b.B(this.s2, storyItem3));
                                String concat = m.concat("_pframe");
                                ep5 c = ep5.c(w, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.Y(b, concat, c, m, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize w2 = ad4.w(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    ad4.u(800, photo.sizes);
                                    imageReceiver2.Y(null, null, ep5.i(w2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !s67.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = z8b.B(this.s2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = ad4.G(this.s2).F(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.s2);
                            sb2.append("&id=");
                            sb2.append(B.id);
                            sb2.append("&hash=");
                            sb2.append(B.access_hash);
                            sb2.append("&dc=");
                            sb2.append(B.dc_id);
                            sb2.append("&size=");
                            sb2.append(B.size);
                            sb2.append("&mime=");
                            sb2.append(URLEncoder.encode(B.mime_type, "UTF-8"));
                            sb2.append("&rid=");
                            sb2.append(storyItem.fileReference);
                            sb2.append("&name=");
                            sb2.append(URLEncoder.encode(ad4.B(B), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb2.append(Utilities.f(bArr));
                            sb2.append("&sid=");
                            sb2.append(storyItem.id);
                            sb2.append("&did=");
                            sb2.append(storyItem.dialogId);
                            sb = sb2.toString();
                            arrayList7 = arrayList3;
                        } catch (UnsupportedEncodingException e) {
                            e = e;
                            arrayList7 = arrayList3;
                        }
                        try {
                            arrayList7.add(Uri.parse("tg://" + ad4.r(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (wr3.d()) {
                                            ad4.G(this.s2).X(B, storyItem, 1, 1);
                                        }
                                    } catch (UnsupportedEncodingException e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (storyItem.media_areas != null) {
                                        }
                                        arrayList9 = arrayList5;
                                        i7++;
                                        ArrayList arrayList132 = arrayList7;
                                        i5 = i4;
                                        arrayList11 = arrayList132;
                                        arrayList12 = arrayList8;
                                        arrayList = arrayList9;
                                    }
                                }
                            } catch (UnsupportedEncodingException e3) {
                                e = e3;
                                i7 = i2;
                            }
                        } catch (UnsupportedEncodingException e4) {
                            e = e4;
                            i7 = i2;
                            arrayList8 = arrayList4;
                            e.printStackTrace();
                            if (storyItem.media_areas != null) {
                            }
                            arrayList9 = arrayList5;
                            i7++;
                            ArrayList arrayList1322 = arrayList7;
                            i5 = i4;
                            arrayList11 = arrayList1322;
                            arrayList12 = arrayList8;
                            arrayList = arrayList9;
                        }
                    }
                    if (storyItem.media_areas != null) {
                        int i12 = i4;
                        while (i12 < storyItem.media_areas.size()) {
                            if (storyItem.media_areas.get(i12) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = (TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i12);
                                f69 f69Var = new f69(this);
                                f69Var.e(l79.d(tL_mediaAreaSuggestedReaction.reaction));
                                f69Var.b(this.Q0);
                                arrayList10 = arrayList5;
                                arrayList10.add(f69Var);
                            } else {
                                arrayList10 = arrayList5;
                            }
                            i12++;
                            arrayList5 = arrayList10;
                        }
                    }
                    arrayList9 = arrayList5;
                    i7++;
                    ArrayList arrayList13222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                int i92 = i5;
                arrayList7 = arrayList11;
                i4 = i92;
                arrayList9 = arrayList;
                arrayList8 = arrayList12;
                i7++;
                ArrayList arrayList132222 = arrayList7;
                i5 = i4;
                arrayList11 = arrayList132222;
                arrayList12 = arrayList8;
                arrayList = arrayList9;
            } else {
                i = i8 + 1;
                int storiesCount = getStoriesCount();
                ImageReceiver imageReceiver3 = this.W0;
                if (i >= storiesCount) {
                    imageReceiver3.f();
                    int i922 = i5;
                    arrayList7 = arrayList11;
                    i4 = i922;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList1322222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList1322222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                } else {
                    imageReceiver = imageReceiver3;
                    ArrayList arrayList142 = this.m1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.l1;
                    if (isEmpty) {
                    }
                    if (!arrayList2.isEmpty()) {
                    }
                    int i9222 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9222;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13222222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
            }
        }
        int i13 = i5;
        ArrayList arrayList15 = arrayList11;
        ArrayList arrayList16 = arrayList12;
        cfb cfbVar = (cfb) this.G1;
        lfb lfbVar = cfbVar.d;
        if (rha.j() && rha.b()) {
            boolean z2 = lfbVar.H0;
            ArrayList arrayList17 = lfbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((kfb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                kfb kfbVar = new kfb(lfbVar, lfbVar.D0, lfbVar.C0);
                kfbVar.setOnSeekUpdate(new wbb((Object) cfbVar, (Object) kfbVar, (byte) 3));
                kfbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                kfbVar.document = document;
                if (document != null) {
                    ke4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = ke4.I;
                }
                kfbVar.preparePlayer(uri, lfb.D1, lfb.B1);
                arrayList17.add(kfbVar);
                if (arrayList17.size() > 2) {
                    ((kfb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb6 wb6Var;
        int i3 = op7.y5;
        lfb lfbVar = this.z0;
        boolean z = false;
        if (i == i3 || (i == op7.A5 && lfbVar.O0 == objArr[0])) {
            s88 s88Var = this.G1;
            if (s88Var == null || !((cfb) s88Var).d.H0) {
                if (this.A1) {
                    h1();
                    if (this.q1 == 0) {
                        if (this.u2) {
                            return;
                        }
                        this.u2 = true;
                        ((cfb) this.G1).j();
                        return;
                    }
                    int i4 = this.z1;
                    ArrayList arrayList = this.l1;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.m1;
                    if (i4 >= arrayList2.size() + size) {
                        this.z1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    c1(false);
                    if (this.s1 || this.t1) {
                        i1(true);
                    }
                }
                TL_stories.PeerStories peerStories = lfbVar.Q0;
                if (peerStories != null) {
                    this.I1.U(peerStories, true);
                } else {
                    long j = this.r1;
                    if (j != 0) {
                        z8b z8bVar = this.I1;
                        TL_stories.PeerStories x = z8bVar.x(j);
                        if (x == null) {
                            x = z8bVar.y(j);
                            z = true;
                        }
                        z8bVar.U(x, z);
                    }
                }
                a8 a8Var = this.i1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.I1.L(this.r1) && this.E1.e && !rha.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.n3) {
            c1(false);
            return;
        }
        if (i == op7.l4) {
            this.A0.b0.invalidate();
            return;
        }
        if (i == op7.G5) {
            h0(true);
            return;
        }
        if (i == op7.c3) {
            xy n = ye7.t1(this.s2).P1().n();
            if (n == null || !n.a(this.s2, 1) || this.G1 == null) {
                return;
            }
            qv0 qv0Var = new qv0(this, (byte) 9);
            Context W = hm.W(getContext());
            if (W == null) {
                W = LaunchActivity.H1;
            }
            ((cfb) this.G1).h(new j66(n.b(), this.s2, null, W, qv0Var));
            return;
        }
        if (i == op7.j3) {
            TL_account.RequirementToContact Q2 = ye7.t1(this.s2).Q2(this.r1);
            boolean z2 = this.r1 >= 0 && !aec.h(this.s2).p() && (Q2 instanceof TL_account.requirementToContactPremium);
            if (this.v1 == z2 && this.x1 == fh3.j(Q2)) {
                return;
            }
            this.v1 = z2;
            this.x1 = fh3.j(Q2);
            c1(false);
            h0(true);
            return;
        }
        if (i == op7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                c1(false);
                return;
            }
            return;
        }
        if (i != op7.F2) {
            if (i == op7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (lfbVar == null || (wb6Var = lfbVar.B0) == null || wb6Var.j() != longValue) {
            return;
        }
        c1(false);
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.P(true);
            this.R1.M2(true);
            h0(true);
        }
        k78 k78Var = this.B0;
        if (k78Var != null) {
            wb6 wb6Var2 = k78Var.Q;
            if (k78Var.I != (wb6Var2 != null ? wb6Var2.m() : 0L)) {
                k78Var.e.O(true);
            }
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sx1 sx1Var;
        Canvas canvas2;
        io ioVar;
        io ioVar2;
        j1();
        if (this.t1 && (ioVar2 = this.G0) != null) {
            ioVar2.setBounds(0, 0, getMeasuredWidth(), hm.L(40.0f));
        }
        if (this.t1 && (ioVar = this.H0) != null) {
            ioVar.setBounds(0, 0, getMeasuredWidth(), hm.L(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        x78 x78Var = this.t0;
        if (z) {
            float measuredWidth = (x78Var.getMeasuredWidth() / 2.0f) + x78Var.getX() + linearLayout.getX();
            float measuredHeight = (x78Var.getMeasuredHeight() / 2.0f) + x78Var.getY() + linearLayout.getY();
            int L = hm.L(24.0f);
            float f = L / 2.0f;
            float R1 = hm.R1(this.m3, measuredWidth - f, r53.g.getInterpolation(this.l3));
            float R12 = hm.R1(this.n3, measuredHeight - f, this.l3);
            int U1 = hm.U1(this.l3, this.o3, L);
            if (this.f3) {
                wm wmVar = this.e3;
                if (wmVar != null) {
                    float f2 = U1;
                    wmVar.setBounds((int) R1, (int) R12, (int) (R1 + f2), (int) (R12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = U1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(R1, R12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (x78Var.getMeasuredWidth() / 2.0f) + x78Var.getX() + linearLayout.getX();
            float measuredHeight2 = (x78Var.getMeasuredHeight() / 2.0f) + x78Var.getY() + linearLayout.getY();
            int L2 = hm.L(120.0f);
            if (this.f3) {
                ym ymVar = this.c3;
                if (ymVar != null) {
                    float f4 = L2 / 2.0f;
                    ymVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.c3.b(canvas);
                    if (this.c3.c()) {
                        this.c3.d(this);
                        this.c3 = null;
                        this.g3 = false;
                    }
                } else {
                    this.g3 = false;
                }
            } else {
                float f5 = L2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.b3;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.g3 = false;
                }
            }
        }
        p78 p78Var = this.R1;
        if (p78Var != null) {
            sx1 sx1Var2 = p78Var.n2;
            sx1 sx1Var3 = p78Var.o2;
            if (p78Var.getAlpha() == 0.0f || (sx1Var = p78Var.f1) == null || sx1Var.getParent() == null || p78Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(p78Var.f1.getX() + sx1Var2.getX() + sx1Var3.getX() + p78Var.getX(), p78Var.f1.getY() + sx1Var2.getY() + sx1Var3.getY() + p78Var.getY());
            if (p78Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, p78Var.getMeasuredWidth(), p78Var.getMeasuredHeight(), (int) (p78Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            p78Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k15 k15Var;
        float L;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        p78 p78Var = this.R1;
        Paint paint = this.d2;
        x78 x78Var = this.t0;
        v88 v88Var = this.n1;
        if (view == p78Var) {
            float f = this.g2;
            w88 w88Var = this.E1;
            if (f > 0.0f && !w88Var.f) {
                v88Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v88Var.l);
            }
            RectF rectF = v88Var.h;
            RectF rectF2 = v88Var.i;
            RectF rectF3 = v88Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + hm.L(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float L2 = hm.L(40.0f);
            if (w88Var.f) {
                L = hm.L(46.0f);
                L2 = hm.L(46.0f);
                yl7 yl7Var = this.Q1;
                if (yl7Var != null && yl7Var.getVisibility() == 0) {
                    L2 += hm.L(46.0f);
                }
            } else {
                if (this.I2) {
                    L2 += hm.L(46.0f);
                }
                if (this.J2 && this.t1) {
                    L2 += hm.L(46.0f);
                }
                if (x78Var != null && x78Var.getVisibility() == 0) {
                    L2 = (L2 - hm.L(40.0f)) + x78Var.getLayoutParams().width;
                }
                L = 0.0f;
            }
            rectF2.set(hm.L(10.0f) + L, ((this.R1.getY() + this.R1.getMeasuredHeight()) - hm.L(5.0f)) - hm.L(38.0f), (getMeasuredWidth() - hm.L(10.0f)) - L2, (this.R1.getY() + this.R1.getMeasuredHeight()) - hm.L(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * L);
            this.R1.getEditField().setTranslationY(te4.A(1.0f, this.g2, -hm.L(2.0f), this.R1.getMeasuredHeight() > hm.L(50.0f) ? ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - hm.L(50.0f))) + 0.0f : 0.0f));
            float L3 = hm.L(50.0f) / 2.0f;
            hm.X1(rectF2, v88Var.h, this.g2, rectF3);
            jm0 jm0Var = this.b2;
            if (jm0Var != null) {
                jm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jm0Var.s(L3);
                jm0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                jm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, L3, L3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (p78Var != null && p78Var.W0(view)) {
                float L4 = hm.L(30.0f);
                RectF rectF4 = v88Var.k;
                RectF rectF5 = v88Var.k;
                rectF4.set(0.0f, view.getY() + hm.L(1.0f), getWidth(), hm.L(20.0f) + getHeight());
                this.Q3.rewind();
                this.Q3.addRoundRect(rectF5, L4, L4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.Q3);
                jm0 jm0Var2 = this.c2;
                if (jm0Var2 != null) {
                    jm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    jm0Var2.t(L4, L4, L4, L4);
                    jm0Var2.setAlpha(op7.d4);
                    jm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, L4, L4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.V1 || this.R1 == null) {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (x78Var.getY() + (-(r2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - hm.L(18.0f));
                } else {
                    c88 c88Var = this.S0;
                    if (view == c88Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k15Var = this.w3) != null && !k15Var.r) {
                        RecordingCanvas i = k15Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(co2.f(0.2f, -16777216, -1));
                        i.translate(c88Var.getX(), c88Var.getY());
                        view.draw(i);
                        k15Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - hm.L(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        this.u2 = false;
        this.L2 = true;
        this.r3 = false;
        this.t1 = false;
        this.u1 = false;
        long j = this.r1;
        u88 u88Var = this.e1;
        rc0 rc0Var = this.d1;
        if (j >= 0) {
            this.s1 = j == aec.h(this.s2).e();
            TLRPC.User Y1 = ye7.t1(this.s2).Y1(Long.valueOf(this.r1));
            TL_account.RequirementToContact Q2 = ye7.t1(this.s2).Q2(this.r1);
            this.v1 = !aec.h(this.s2).p() && (Q2 instanceof TL_account.requirementToContactPremium);
            this.x1 = fh3.j(Q2);
            rc0Var.q(Y1);
            u88Var.a.getImageReceiver().U(Y1, rc0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (this.I1.g(j)) {
                this.r3 = true;
            } else {
                boolean z = f21.a;
            }
            TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
            boolean V = de2.V(N0);
            this.u1 = !V;
            if (!V && ye7.t1(this.s2).O0(-this.r1) == null) {
                nh7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            this.v1 = this.u1 && !de2.q(N0);
            this.x1 = ye7.t1(this.s2).N1(this.r1);
            rc0Var.p(N0);
            u88Var.a.getImageReceiver().U(N0, rc0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            z8b z8bVar = this.I1;
            long j2 = this.r1;
            zj6 zj6Var = z8bVar.m;
            jmc jmcVar = (jmc) zj6Var.f(j2);
            if (jmcVar == null) {
                jmcVar = new jmc(z8bVar.a, j2, z8bVar);
                zj6Var.k(j2, jmcVar);
            }
            jmcVar.b(true);
        }
        h1();
        this.z1 = i;
        if (i < 0) {
            this.z1 = 0;
        }
        this.M0 = 0L;
        this.O0 = false;
        this.y3 = null;
        this.z3 = null;
        boolean z2 = this.t1;
        c88 c88Var = this.S0;
        lfb lfbVar = this.z0;
        int i2 = 8;
        w88 w88Var = this.E1;
        if (z2) {
            r0();
            if (this.R1 == null && (this.u1 || w88Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat N02 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                p78 p78Var = this.R1;
                if (w88Var.f || (!A0() && this.u1 && (de2.q(N02) || de2.s0(N02)))) {
                    i2 = 0;
                }
                p78Var.setVisibility(i2);
                p78 p78Var2 = this.R1;
                boolean z3 = w88Var.f;
                v0(true);
                p78Var2.W1(z3);
                this.R1.d2(w88Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                gv3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = w88Var.a;
                lfbVar.getClass();
                editField.setText(lfb.x(j3, storyItem));
                this.R1.O1(this.s2, this.r1);
                this.R1.G2(N02, null);
            }
            io ioVar = this.G0;
            f73 f73Var = this.r0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.G0 = ioVar2;
                x78 x78Var = this.t0;
                ioVar2.setCallback(x78Var);
                this.G0.u(f73Var.h(brb.G6));
                this.G0.w(hm.L(14.0f));
                this.I0 = new mn(x78Var);
            }
            x78 x78Var2 = this.F0;
            if (x78Var2 != null && this.H0 == null) {
                io ioVar3 = new io(false, false, false);
                this.H0 = ioVar3;
                ioVar3.setCallback(x78Var2);
                this.H0.u(f73Var.h(brb.G6));
                this.H0.w(hm.L(14.0f));
                this.J0 = new mn(x78Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            c88Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z4 = w88Var.f;
            x78 x78Var3 = this.M1;
            if (z4) {
                x78Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                x78Var3.setVisibility(0);
                p78 p78Var3 = this.R1;
                if (p78Var3 != null) {
                    p78Var3.setVisibility(8);
                }
            }
            p78 p78Var4 = this.R1;
            if (p78Var4 != null) {
                boolean z5 = w88Var.f;
                v0(true);
                p78Var4.W1(z5);
                this.R1.d2(w88Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lfbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (lfbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lfbVar.P0 < ((Integer) b10.g(1, this.p1)).intValue()) {
                            indexOf = this.p1.size() - 1;
                        }
                    }
                    this.z1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.m1.isEmpty();
                    ArrayList arrayList2 = this.l1;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.I1.f.get(this.r1)) {
                                this.z1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.z1 = arrayList2.size();
                    }
                }
            }
            c1(false);
            c88Var.invalidate();
            invalidate();
        } else {
            if (this.R1 == null) {
                l0();
            }
            if (this.v1 && this.W1 == null) {
                p0();
            }
            if (this.W1 != null) {
                if (this.v1 || this.w1) {
                    e1();
                }
                this.W1.setVisibility(((!this.v1 || w88Var.f) && !this.w1) ? 8 : 0);
            }
            abb abbVar = this.Z1;
            if (abbVar != null) {
                abbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            p78 p78Var5 = this.R1;
            if (p78Var5 != null) {
                p78Var5.setVisibility((A0() || nec.C(this.r1)) ? 8 : 0);
                p78 p78Var6 = this.R1;
                boolean z6 = w88Var.f;
                v0(true);
                p78Var6.W1(z6);
                this.R1.d2(w88Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                gv3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = w88Var.a;
                lfbVar.getClass();
                editField2.setText(lfb.x(j4, storyItem2));
                this.R1.O1(this.s2, this.r1);
                TLRPC.UserFull Z1 = ye7.t1(this.s2).Z1(this.r1);
                if (Z1 != null) {
                    this.R1.G2(null, Z1);
                } else {
                    ye7.t1(this.s2).g3(ye7.t1(this.s2).Y1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            x78 x78Var4 = this.M1;
            if (x78Var4 != null) {
                x78Var4.setVisibility(8);
            }
            c88Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        boolean z = this.w1;
        TextView textView = this.X1;
        if (z) {
            if (textView != null) {
                textView.setText(nd6.M0(2131748545, null));
            }
            TextView textView2 = this.Y1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(nd6.M0(this.u1 ? 2131744287 : 2131744115, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(nd6.M0(2131744114, null));
        }
    }

    public final void f0() {
        h88 h88Var = this.A0;
        if (h88Var.W.w()) {
            h88Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        lfb lfbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((y8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lfbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(lfbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (lfbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lfbVar.P0 < ((Integer) b10.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = lfbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !lfbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.l1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.k1.max_read_id) {
                        this.z1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.z1 == -1) {
            this.z1 = 0;
        }
    }

    public final void g0() {
        if (this.A1) {
            ((cfb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var == null || this.s3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(lfb.B1 - 0.2f) < 0.05f) {
                this.t3.setSubtext(nd6.M0(2131743194, null));
            } else if (Math.abs(lfb.B1 - 0.5f) < 0.05f) {
                this.t3.setSubtext(nd6.M0(2131743196, null));
            } else if (Math.abs(lfb.B1 - 1.0f) < 0.05f) {
                this.t3.setSubtext(nd6.M0(2131743197, null));
            } else if (Math.abs(lfb.B1 - 1.5f) < 0.05f) {
                this.t3.setSubtext(nd6.M0(2131743198, null));
            } else {
                float abs = Math.abs(lfb.B1 - 2.0f);
                a8 a8Var2 = this.t3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(nd6.M0(2131743195, null));
                } else {
                    a8Var2.setSubtext(nd6.a0(null, null, 2131743199, ura.a(lfb.B1).concat("x")));
                }
            }
        }
        this.s3.A0(z, lfb.B1);
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.p1;
    }

    public long getCurrentPeer() {
        return this.r1;
    }

    public int getListPosition() {
        return this.B1;
    }

    public Bitmap getPlayingBitmap() {
        c88 c88Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(c88Var.getWidth(), c88Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public z8b getStoriesController() {
        return ye7.t1(this.s2).P1();
    }

    public int getStoriesCount() {
        return Math.max(this.t2, this.l1.size()) + this.m1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.l1;
    }

    public final void h0(boolean z) {
        if (this.R1 != null && this.V2 && this.Q0) {
            c78 c78Var = this.E3;
            hm.r(c78Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.P(true);
            boolean z2 = this.v1;
            w88 w88Var = this.E1;
            if ((z2 && !w88Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.Y1(" ", z);
                return;
            }
            if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.Y1(h2b.T0(nd6.a0(null, null, 2131743549, nd6.E(this.x1, ','))), z);
                return;
            }
            if (!w88Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.a3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.R1.getEditField().getPaint().measureText(nd6.a0(null, null, 2131744513, String.format(locale, "%02d:%02d", 99, 99)));
                    this.R1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.R1.getEditField().getMeasuredWidth();
                    p78 p78Var = this.R1;
                    if (f >= measuredWidth) {
                        String a0 = nd6.a0(null, null, 2131744513, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        p78Var.e = a0;
                        p78Var.f = format;
                        p78Var.C2(z);
                    } else {
                        p78Var.Y1(nd6.a0(null, null, 2131744514, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    hm.d3(c78Var, 1000L);
                    return;
                }
            }
            this.a3 = false;
            this.R1.setEnabled(true);
            boolean z3 = w88Var.f;
            p78 p78Var2 = this.R1;
            if (!z3) {
                p78Var2.Y1(nd6.M0(this.u1 ? 2131745945 : 2131745950, null), z);
                return;
            }
            long starsPrice = p78Var2.getStarsPrice();
            p78 p78Var3 = this.R1;
            if (starsPrice <= 0) {
                p78Var3.Y1(nd6.M0(2131751938, null), z);
                return;
            }
            p78Var3.Y1(h2b.Z0(false, nd6.a0(null, null, 2131751937, nd6.E((int) starsPrice, ',')), this.R1.r7), z);
            do2 do2Var = this.R1.r7[0];
            if (do2Var != null) {
                do2Var.H = 0.9f;
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        s8b s8bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        lfb lfbVar = this.z0;
        if (!lfbVar.N0) {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (s8bVar = lfbVar.O0) != null) {
                if (s8bVar instanceof m8b) {
                    arrayList3.clear();
                    ArrayList E = ye7.t1(this.s2).P1().E(this.r1);
                    String str = ((m8b) lfbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            y8b y8bVar = (y8b) E.get(i2);
                            zab zabVar = y8bVar.c;
                            if (zabVar != null && !zabVar.g && TextUtils.equals(zabVar.K0, str)) {
                                arrayList3.add(y8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    s67 f = lfbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lfbVar.O0 != null) {
                while (i < lfbVar.O0.i.size()) {
                    arrayList.add(((s67) lfbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = lfbVar.Q0;
                if (peerStories == null || fh3.n(peerStories.peer) != this.r1) {
                    x = this.I1.x(this.r1);
                    this.k1 = x;
                    if (x == null) {
                        x = this.I1.y(this.r1);
                        this.k1 = x;
                    }
                } else {
                    x = lfbVar.Q0;
                    this.k1 = x;
                }
                this.t2 = 0;
                if (x != null) {
                    this.t2 = x.stories.size();
                    arrayList.addAll(this.k1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.I1.E(this.r1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!lfbVar.S0) {
            arrayList.add(lfbVar.T0);
        }
        this.q1 = getStoriesCount();
    }

    public final boolean i0() {
        byte b = 1;
        if (this.i3) {
            if (this.h3.getReactionsWindow() == null) {
                W0(false);
                return true;
            }
            int i = this.o2;
            x69 x69Var = this.h3;
            if (i > 0) {
                hm.t1(x69Var.getReactionsWindow().c);
                return true;
            }
            x69Var.getReactionsWindow().d();
            return true;
        }
        a88 a88Var = this.Z0;
        if (a88Var != null) {
            ei5 ei5Var = a88Var.c;
            if (ei5Var != null) {
                ei5Var.f(true);
                a88Var.c = null;
            }
            a88Var.b = null;
            a88Var.invalidate();
            a88Var.b(false);
        }
        h88 h88Var = this.A0;
        if (h88Var.W.w()) {
            h88Var.W.e(false);
            return true;
        }
        ei5 ei5Var2 = this.v0;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        ei5 ei5Var3 = this.w0;
        if (ei5Var3 != null) {
            ei5Var3.f(true);
        }
        fi5 fi5Var = this.M2;
        if (fi5Var != null) {
            fi5Var.a();
        }
        r88 r88Var = this.j1;
        if (r88Var != null && r88Var.a) {
            r88Var.a();
            return true;
        }
        p78 p78Var = this.R1;
        if (p78Var != null && p78Var.X0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            ie ieVar = alertDialog$Builder.a;
            if (z) {
                ieVar.S = nd6.M0(2131751328, null);
                ieVar.U = nd6.M0(2131751329, null);
            } else {
                ieVar.S = nd6.M0(2131751325, null);
                ieVar.U = nd6.M0(2131751326, null);
            }
            alertDialog$Builder.j(nd6.M0(2131751327, null), new a78(this, b));
            alertDialog$Builder.g(nd6.M0(2131751704, null), null);
            ((cfb) this.G1).h(ieVar);
            return true;
        }
        x69 x69Var2 = this.V1;
        if (x69Var2 != null && x69Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        p78 p78Var2 = this.R1;
        if (p78Var2 != null && p78Var2.V0()) {
            int i2 = this.o2;
            p78 p78Var3 = this.R1;
            if (i2 > 0) {
                hm.t1(p78Var3.getEmojiView());
                return true;
            }
            p78Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < hm.L(20.0f)) {
            if (h88Var.getVisibility() != 0 || h88Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            h88Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
        p78 p78Var4 = this.R1;
        if (p78Var4 != null) {
            long j = this.r1;
            TL_stories.StoryItem storyItem = this.E1.a;
            Editable editText = p78Var4.getEditText();
            this.z0.getClass();
            lfb.N(j, storyItem, editText);
        }
        hm.t1(this.R1);
        return true;
    }

    public final void i1(boolean z) {
        int i;
        l02 l02Var;
        boolean z2;
        int i2;
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem == null) {
            storyItem = w88Var.c;
        }
        boolean z3 = this.t1;
        if (z3 || this.s1) {
            if (storyItem == null) {
                this.q2.setText("");
                this.v2.setVisibility(8);
                this.r2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            lfb lfbVar = this.z0;
            x78 x78Var = this.t0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.q2.setText(lfbVar.O0 == null ? nd6.M0(2131747822, null) : nd6.M0(2131747821, null));
                    this.q2.setTranslationX(hm.L(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject c2 = ye7.t1(this.s2).c2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (c2 != null) {
                            this.r2.b(i5, this.s2, c2);
                            i5++;
                        }
                        i = i3;
                        if (i5 >= i) {
                            break;
                        }
                        i4++;
                        i3 = i;
                    }
                    int i6 = i5;
                    while (true) {
                        l02Var = this.r2;
                        if (i6 >= i) {
                            break;
                        }
                        l02Var.b(i6, this.s2, null);
                        i6++;
                    }
                    l02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        do2 do2Var = new do2(R.drawable.mini_views_likes, 0);
                        do2Var.y = -53704;
                        do2Var.n = hm.L(0.2f);
                        spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        do2 do2Var2 = new do2(R.drawable.mini_repost_story, 0);
                        do2Var2.y = -14161823;
                        do2Var2.n = hm.L(0.2f);
                        spannableStringBuilder.setSpan(do2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder);
                    l02 l02Var2 = this.r2;
                    if (i5 == 0) {
                        l02Var2.setVisibility(8);
                        this.q2.setTranslationX(hm.L(16.0f));
                    } else {
                        l02Var2.setVisibility(0);
                        this.q2.setTranslationX(hm.L(10.0f) + bq1.h(i5, 1, hm.L(20.0f), hm.L(24.0f) + hm.L(13.0f)));
                    }
                    this.v2.setVisibility(0);
                }
                x78Var.getLayoutParams().width = hm.L(40.0f);
                this.E0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            io ioVar = this.H0;
            if (ioVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.L0 = false;
            } else {
                ioVar.t(Integer.toString(i2), z && this.L0, true);
                this.L0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.G0.t(Integer.toString(i7), z && this.K0, true);
                this.K0 = true;
                z2 = true;
            } else {
                this.K0 = false;
                z2 = false;
            }
            if (!z) {
                this.I0.e(true, z2 ? 1.0f : 0.0f);
                mn mnVar = this.J0;
                if (mnVar != null) {
                    mnVar.e(true, this.L0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
            if (!(this.u1 && (de2.q(N0) || de2.s0(N0))) && storyItem.views.views_count > 0) {
                this.q2.setText(lfbVar.O0 == null ? nd6.M0(2131747822, null) : nd6.M0(2131747821, null));
                this.q2.setTranslationX(hm.L(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new do2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) hm.o0(storyItem.views.views_count, 0));
                this.q2.setText(spannableStringBuilder2);
            } else {
                this.q2.setText("");
            }
            x78Var.getLayoutParams().width = (int) (hm.L(40.0f) + (this.K0 ? this.G0.d + hm.L(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = hm.L(40.0f) + x78Var.getLayoutParams().width;
            x78 x78Var2 = this.F0;
            if (x78Var2 != null) {
                x78Var2.getLayoutParams().width = (int) (hm.L(40.0f) + (this.L0 ? this.H0.d + hm.L(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += x78Var2.getLayoutParams().width;
                x78Var2.requestLayout();
            }
            this.M1.requestLayout();
            x78Var.requestLayout();
            this.r2.setVisibility(8);
            this.v2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = w88Var.a;
            a88 a88Var = this.Z0;
            if (storyItem2 == null) {
                a88Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < a88Var.getChildCount(); i8++) {
                if (a88Var.getChildAt(i8) instanceof adb) {
                    ((adb) a88Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void j0() {
        if (this.y2 == null) {
            f51 f51Var = new f51(this, getContext(), this.r0);
            this.y2 = f51Var;
            f51Var.W3 = new t78(this);
            f51Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            f51 f51Var2 = this.y2;
            f51Var2.Q1 = true;
            f51Var2.a1();
            f51 f51Var3 = this.y2;
            f51Var3.R1 = new u78(this);
            f51Var3.V0().setText(this.R1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void j1() {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x88.j1():void");
    }

    public final void k0() {
        if (this.N1 != null || getContext() == null) {
            return;
        }
        jo2 jo2Var = new jo2(getContext(), this.x3);
        this.N1 = jo2Var;
        jo2Var.setOnClickListener(new d78(this, (byte) 5));
        addView(this.N1, dve.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void l0() {
        f73 f73Var = this.r0;
        p78 p78Var = new p78(this, hm.W(getContext()), this, new pv0(f73Var, (byte) 4));
        this.R1 = p78Var;
        gv3 editField = p78Var.getEditField();
        editField.getClass();
        yu3 yu3Var = new yu3(editField, (byte) 0);
        editField.u0 = yu3Var;
        yu3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        yu3 yu3Var2 = new yu3(editField, (byte) 1);
        editField.v0 = yu3Var2;
        yu3Var2.b = 5;
        yu3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new q78(this));
        setDelegate(this.R1);
        p78 p78Var2 = this.R1;
        p78Var2.i6 = false;
        p78Var2.j6 = true;
        if (this.E1.f) {
            p78Var2.I1(false, false, false);
        } else {
            p78Var2.I1(true, true, false);
        }
        this.R1.updateColors();
        p78 p78Var3 = this.R1;
        p78Var3.k6 = true;
        addView(p78Var3, dve.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.M2(false);
        }
        this.R1.v3 = this.p2;
        c40 c40Var = this.C2;
        ((ArrayList) c40Var.g).add(this.S0);
        ((ArrayList) c40Var.g).add(this);
        if (this.Q0) {
            this.R1.l1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        u02 u02Var = new u02(getContext(), f73Var, this.x3, this.v3);
        this.S1 = u02Var;
        u02Var.setOnClickListener(new a78(this, (byte) 2));
        addView(this.S1, dve.e(57, op7.W4, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        abb abbVar = new abb(getContext(), this.r0);
        this.Z1 = abbVar;
        abbVar.setOnClickListener(new d78(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        if (this.Q1 != null || getContext() == null) {
            return;
        }
        yl7 yl7Var = new yl7(getContext(), this.x3);
        this.Q1 = yl7Var;
        yl7Var.setOnClickListener(new d78(this, (byte) 9));
        yl7 yl7Var2 = this.Q1;
        wb6 wb6Var = wb6.N;
        boolean z = true;
        yl7Var2.b(wb6Var != null && wb6Var.r(), false);
        yl7 yl7Var3 = this.Q1;
        wb6 wb6Var2 = wb6.N;
        if (wb6Var2 != null && !wb6Var2.G) {
            z = false;
        }
        yl7Var3.a(z, false);
        addView(this.Q1, dve.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void o0() {
        if (this.P1 != null || getContext() == null) {
            return;
        }
        this.O1 = new ix7(getContext(), this.s2);
        jx7 jx7Var = new jx7(getContext(), this.O1, this.x3);
        this.P1 = jx7Var;
        jx7Var.setOnClickListener(new d78(this, (byte) 10));
        this.P1.setOnLongClickListener(new f78(this, (byte) 1));
        addView(this.P1, dve.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.O1, dve.d(op7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q0 = true;
        this.U0.I();
        this.W0.I();
        this.V0.I();
        this.b3.I();
        this.d3.I();
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.l1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                op7.f(this.s2).b(this, op7.T);
                op7.f(this.s2).b(this, op7.F2);
                op7.f(this.s2).b(this, op7.y5);
                op7.f(this.s2).b(this, op7.n3);
                op7.f(this.s2).b(this, op7.A5);
                op7.f(this.s2).b(this, op7.G5);
                op7.f(this.s2).b(this, op7.c3);
                op7.f(this.s2).b(this, op7.j3);
                op7.f(this.s2).b(this, op7.E);
                op7.e().b(this, op7.l4);
                return;
            }
            ((f69) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q0 = false;
        this.U0.K();
        this.W0.K();
        this.V0.K();
        this.b3.K();
        this.d3.K();
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.k1();
        }
        wm wmVar = this.e3;
        if (wmVar != null) {
            wmVar.o(this);
            this.e3 = null;
        }
        ym ymVar = this.c3;
        if (ymVar != null) {
            ymVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                op7.f(this.s2).n(this, op7.T);
                op7.f(this.s2).n(this, op7.F2);
                op7.f(this.s2).n(this, op7.y5);
                op7.f(this.s2).n(this, op7.n3);
                op7.f(this.s2).n(this, op7.A5);
                op7.f(this.s2).n(this, op7.G5);
                op7.f(this.s2).n(this, op7.c3);
                op7.f(this.s2).n(this, op7.j3);
                op7.f(this.s2).n(this, op7.E);
                op7.e().n(this, op7.l4);
                return;
            }
            ((f69) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), hm.L(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        r rVar;
        boolean z;
        float L;
        FrameLayout.LayoutParams layoutParams;
        x69 x69Var;
        r78 r78Var;
        lfb lfbVar = this.z0;
        if (lfbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = hm.m;
        }
        byte b = 0;
        if (this.A1 && this.P2 == null) {
            this.o2 = ((cfb) this.G1).d.q0;
        } else {
            this.o2 = 0;
        }
        int size = lfbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.o2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.o2 < hm.L(20.0f)) {
            this.o2 = 0;
        }
        int i3 = this.o2;
        x69 x69Var2 = this.h3;
        if (x69Var2 == null || x69Var2.getReactionsWindow() == null || this.h3.getReactionsWindow().r) {
            p78 p78Var = this.R1;
            if (p78Var != null && (p78Var.V0() || this.R1.Z3)) {
                int measuredHeight = this.R1.getEmojiView().getMeasuredHeight();
                p78 p78Var2 = this.R1;
                if (measuredHeight == 0) {
                    i3 = p78Var2.getEmojiPadding();
                } else if (p78Var2.o4) {
                    p78Var2.Q();
                    i3 = this.R1.getStickersExpandedHeight();
                } else {
                    i3 = p78Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.h3.getReactionsWindow().c.animate().translationY(-this.o2).setDuration(250L).setInterpolator(hb.w).start();
            i3 = 0;
        }
        boolean z2 = this.l2;
        int i4 = this.e2;
        u88 u88Var = this.e1;
        byte b2 = 1;
        if (i4 != i3) {
            this.l2 = false;
            w88 w88Var = this.E1;
            if (i3 <= 0 || !this.A1) {
                f = 8.0f;
                p78 p78Var3 = this.R1;
                if (p78Var3 != null) {
                    lfb.N(this.r1, w88Var.a, p78Var3.getEditText());
                }
            } else {
                this.l2 = true;
                this.Y2 = false;
                this.j2 = i3;
                if (this.V1 == null) {
                    f = 8.0f;
                    x69 x69Var3 = new x69(1, this.s2, new pv0(this.r0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.V1 = x69Var3;
                    x69Var3.setHint(nd6.M0(this.u1 ? 2131744288 : 2131744125, null));
                    x69 x69Var4 = this.V1;
                    x69Var4.O0 = true;
                    addView(x69Var4, this.y0, dve.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.V1.setDelegate(new z78(this));
                    this.V1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.V1.setFragment(LaunchActivity.Q());
                this.V1.setHint(nd6.M0(this.u1 ? 2131744288 : 2131744125, null));
                h79 h79Var = h79.B;
                if (h79Var != null) {
                    h79Var.l = true;
                }
                h79 h79Var2 = h79.C;
                if (h79Var2 != null) {
                    h79Var2.l = true;
                }
            }
            p78 p78Var4 = this.R1;
            if (p78Var4 != null) {
                p78Var4.d2(w88Var.f && !v0(true) && this.l2, true);
            }
            if (this.l2 && (r78Var = this.T2) != null) {
                r78Var.setVisibility(0);
            }
            if (!this.l2 && (x69Var = this.V1) != null) {
                x69Var.k();
            }
            u88Var.setEnabled(!this.l2);
            if (this.R1 != null) {
                hm.T3(null, !this.l2, 0.1f, true, true);
            }
            if (this.A1 && this.l2) {
                lfb lfbVar2 = ((cfb) this.G1).d;
                if (!lfbVar2.y) {
                    lfbVar2.y = true;
                    lfbVar2.U();
                }
            }
            this.e2 = i3;
            ValueAnimator valueAnimator = this.f2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.D2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x2, i3);
            this.f2 = ofFloat;
            ofFloat.addUpdateListener(new g78(this, b));
            this.f2.addListener(new n78(this, b2));
            boolean z3 = this.l2;
            ValueAnimator valueAnimator2 = this.f2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.f2.setInterpolator(hb.w);
                lfbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.f2.setInterpolator(r53.h);
            }
            this.f2.start();
            boolean z4 = this.l2;
            if (z4 != z2) {
                if (z4) {
                    eq eqVar = this.F1;
                    Canvas canvas = (Canvas) eqVar.b;
                    Bitmap bitmap = (Bitmap) eqVar.c;
                    w0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (hm.B(hm.I0(bitmap)) < 0.15f) {
                        canvas.drawColor(co2.p(-1, op7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (w88Var.f) {
                        ei5 ei5Var = this.T1;
                        if (ei5Var != null) {
                            if (!ei5Var.W) {
                                removeView(ei5Var);
                            }
                        }
                        if (!v0(true) && ye7.f1().getInt("taptostoryhighlighthint", 0) < 3) {
                            ye7.f1().edit().putInt("taptostoryhighlighthint", ye7.f1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ei5 ei5Var2 = new ei5(getContext(), 3);
                            this.T1 = ei5Var2;
                            ei5Var2.u(nd6.M0(2131748535, null));
                            this.T1.setPadding(hm.L(f), 0, hm.L(f), 0);
                            ei5 ei5Var3 = this.T1;
                            ei5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            ei5Var3.r0 = new h78(this, ei5Var2, b);
                            addView(ei5Var3, dve.e(-1, 100, 87));
                            this.T1.w();
                            j1();
                        }
                    }
                } else {
                    p78 p78Var5 = this.R1;
                    if (p78Var5 != null) {
                        p78Var5.getEditField().clearFocus();
                    }
                    ei5 ei5Var4 = this.T1;
                    if (ei5Var4 != null) {
                        ei5Var4.f(true);
                    }
                }
                this.k2 = true;
            } else {
                this.k2 = false;
            }
        } else {
            f = 8.0f;
        }
        p78 p78Var6 = this.R1;
        if (p78Var6 != null && p78Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.R1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        c88 c88Var = this.S0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c88Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > hm.L(64.0f);
        this.n2 = z5;
        int L2 = (size - ((z5 ? hm.L(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = L2;
        if (this.n2) {
            this.A2 = (((-L2) + size) - size2) - hm.L(64.0f);
        } else {
            this.A2 = ((-L2) + size) - size2;
        }
        if (this.n2 != this.m2) {
            c88Var.setLayoutParams(layoutParams2);
        }
        x78 x78Var = this.M1;
        if (x78Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) x78Var.getLayoutParams();
            if (this.n2) {
                layoutParams3.topMargin = hm.L(f) + L2 + size2;
            } else {
                layoutParams3.topMargin = (L2 + size2) - hm.L(48.0f);
            }
        }
        xb xbVar = this.R2;
        if (xbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xbVar.getLayoutParams();
            boolean z6 = this.n2;
            xb xbVar2 = this.R2;
            if (z6) {
                c = 0;
                xbVar2.setTextColor(co2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = hm.L(12.0f) + L2 + size2;
                rVar = this.z2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = mk9.f(64.0f, L2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = hm.L(64.0f) + i3;
                    }
                }
                z = this.n2;
                h88 h88Var = this.A0;
                LinearLayout linearLayout = this.E0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((L2 + size2) - hm.L(12.0f)) - hm.L(40.0f);
                    int L3 = this.s1 ? hm.L(40.0f) : hm.L(56.0f);
                    ((FrameLayout.LayoutParams) h88Var.getLayoutParams()).bottomMargin = L3;
                    if (this.m2 != this.n2) {
                        h88Var.setLayoutParams((FrameLayout.LayoutParams) h88Var.getLayoutParams());
                    }
                    h88Var.u0 = L3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = hm.L(12.0f) + L2 + size2;
                    ((FrameLayout.LayoutParams) h88Var.getLayoutParams()).bottomMargin = hm.L(f);
                    if (this.m2 != this.n2) {
                        h88Var.setLayoutParams((FrameLayout.LayoutParams) h88Var.getLayoutParams());
                    }
                    h88Var.u0 = hm.L(f);
                }
                this.L2 = true;
                L = hm.L(48.0f);
                if (this.s0.getVisibility() == 0) {
                    L += hm.L(60.0f);
                }
                if (this.o0.getVisibility() == 0) {
                    L += hm.L(40.0f);
                }
                fg0 fg0Var = u88Var.b;
                TextView[] textViewArr = u88Var.c;
                layoutParams = (FrameLayout.LayoutParams) fg0Var.getLayoutParams();
                if (layoutParams.rightMargin != L) {
                    int i5 = (int) L;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    u88Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.m2 = this.n2;
            }
            xbVar2.setTextColor(co2.p(-1, op7.U2));
            layoutParams4.topMargin = ((L2 + size2) - hm.L(12.0f)) - hm.L(40.0f);
        }
        c = 0;
        rVar = this.z2;
        if (rVar != null) {
        }
        z = this.n2;
        h88 h88Var2 = this.A0;
        LinearLayout linearLayout2 = this.E0;
        if (z) {
        }
        this.L2 = true;
        L = hm.L(48.0f);
        if (this.s0.getVisibility() == 0) {
        }
        if (this.o0.getVisibility() == 0) {
        }
        fg0 fg0Var2 = u88Var.b;
        TextView[] textViewArr2 = u88Var.c;
        layoutParams = (FrameLayout.LayoutParams) fg0Var2.getLayoutParams();
        if (layoutParams.rightMargin != L) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.m2 = this.n2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.g2 = -1.0f;
        this.L2 = true;
        invalidate();
    }

    public final void p0() {
        if (this.W1 != null) {
            return;
        }
        if (this.R1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.W1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextColor(-8026747);
        this.X1.setTextSize(1, 16.0f);
        this.X1.setText(nd6.M0(this.u1 ? 2131744287 : 2131744115, null));
        TextView textView2 = new TextView(getContext());
        this.Y1 = textView2;
        textView2.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView3 = this.Y1;
        int L = hm.L(40.0f);
        textView3.setBackground(brb.i0(L, L, L, L, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        s1f.a(this.Y1);
        this.Y1.setText(nd6.M0(2131744114, null));
        this.Y1.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
        this.W1.addView(imageView, dve.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, dve.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, dve.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, dve.d(-1, -1.0f, op7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.R2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(co2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(nd6.M0(2131744113, null));
        addView(this.R2, dve.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        x78 x78Var = new x78(this, getContext(), (byte) 0);
        this.M1 = x78Var;
        x78Var.setClickable(true);
        addView(this.M1, dve.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b91 b91Var = new b91(this, getContext());
        this.v2 = b91Var;
        b91Var.setOnClickListener(new d78(this, (byte) 8));
        this.M1.addView(this.v2, dve.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        l02 l02Var = new l02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.r2 = l02Var;
        l02Var.setAvatarsTextSize(hm.L(18.0f));
        this.M1.addView(this.r2, dve.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, dve.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        b91 b91Var2 = this.v2;
        int L = hm.L(15.0f);
        int p = co2.p(-1, op7.E1);
        b91Var2.setBackground(brb.i0(L, L, L, L, 0, p, p));
        imageView.setBackground(brb.N(co2.p(-1, op7.E1), -hm.L(2.0f), -hm.L(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (A0() || this.E1.f) {
            return;
        }
        boolean p = aec.h(this.s2).p();
        f73 f73Var = this.r0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, nd6.M0(2131744512, null), false, f73Var).setOnClickListener(new d78(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        l78 l78Var = new l78(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, nd6.M0(2131744512, null), false, f73Var);
        c.setOnClickListener(new d78(this, (byte) 13));
        c.setIcon(l78Var);
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = ye7.t1(i).e0;
        this.a1.b = i;
        x69 x69Var = this.V1;
        if (x69Var != null) {
            x69Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        x69 x69Var2 = this.h3;
        if (x69Var2 != null) {
            x69Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(s88 s88Var) {
        this.G1 = s88Var;
    }

    public void setIsVisible(boolean z) {
        if (this.V2 != z) {
            this.V2 = z;
            if (z) {
                this.U0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.A1) {
            this.B2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.R0 != z) {
            this.R0 = z;
            this.S0.invalidate();
            if (this.A1 && this.z0.a && Build.VERSION.SDK_INT < 33) {
                pk7 pk7Var = this.L3;
                if (z) {
                    hm.r(pk7Var);
                    hm.d3(pk7Var, 250L);
                } else {
                    hm.r(pk7Var);
                    lfb lfbVar = ((cfb) this.G1).d;
                    lfbVar.l1 = true;
                    lfbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            nm nmVar = this.U0;
            if (z) {
                nmVar.x0();
                nmVar.u0 = false;
            } else {
                nmVar.w0(false);
                nmVar.u0 = true;
            }
            this.N0 = 0L;
            this.S0.invalidate();
        }
    }

    public final void t0() {
        if (this.Q2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131744075, null));
        int i = brb.G6;
        f73 f73Var = this.r0;
        asb.X(textView, i, f73Var);
        TextView textView2 = new TextView(getContext());
        s1f.a(textView2);
        textView2.setText(nd6.M0(2131754191, null));
        int i2 = brb.Ji;
        asb.X(textView2, i2, f73Var);
        textView2.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 15.0f);
        int L = hm.L(8.0f);
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, f73Var);
        int p = co2.p(brb.v0(i2, f73Var), 30);
        hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
        wrb M = asb.M(i3);
        wrb g = asb.g(i2, 30);
        textView2.setBackground(i0);
        asb.j(textView2, i0, M, g, f73Var);
        textView2.setOnClickListener(new d78(this, (byte) 6));
        linearLayout.addView(textView, dve.o(-1, -2));
        linearLayout.addView(textView2, dve.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, dve.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = nd6.M0(A0() ? 2131751497 : 2131751420, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(A0() ? 2131751498 : 2131751421, null);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new a78(this, b));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new pw7((byte) 22));
        ((cfb) this.G1).h(ieVar);
        ieVar.h();
    }

    public final boolean v0(boolean z) {
        wb6 wb6Var;
        TLRPC.Peer l;
        long e = aec.h(this.s2).e();
        long j = this.r1;
        lfb lfbVar = this.z0;
        if (j >= 0) {
            if (lfbVar == null || (wb6Var = lfbVar.B0) == null || !wb6Var.o()) {
                return false;
            }
            return !z || (l = lfbVar.B0.l()) == null || this.r1 == fh3.n(l) || fh3.n(l) == e || this.r1 == e;
        }
        wb6 wb6Var2 = lfbVar.B0;
        if (wb6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = wb6Var2.l();
        TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
        if (lfbVar.B0.o() || de2.w(14, N0)) {
            return l2 == null || this.r1 == fh3.n(l2) || fh3.n(l2) == aec.h(this.s2).e();
        }
        return false;
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c40 c40Var = this.C2;
        if (((jy) c40Var.e) != null) {
            if (((SurfaceView) c40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    hm.y0((SurfaceView) c40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) c40Var.f;
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap(i, i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
        }
        canvas.save();
        c88 c88Var = this.S0;
        canvas.scale(i / c88Var.getMeasuredWidth(), i2 / c88Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(ucb ucbVar, TL_stories.StoryItem storyItem) {
        s88 s88Var = this.G1;
        wcb wcbVar = new wcb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.r0);
        wcbVar.S0(ucbVar);
        is1 is1Var = wcbVar.l1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof rcb) {
                    ((rcb) view).f(false);
                }
            }
        }
        wcbVar.M0(true);
        wcbVar.N1 = new qo6(this, storyItem, (byte) 27);
        ((cfb) s88Var).h(wcbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.V1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ei5 ei5Var;
        c40 c40Var;
        jy jyVar;
        if (viewGroup != null) {
            ei5 ei5Var2 = this.v0;
            if ((ei5Var2 == null || !ei5Var2.W) && ((ei5Var = this.w0) == null || !ei5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        h88 h88Var = this.A0;
                        if (childAt == h88Var) {
                            Rect rect = hm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                dab dabVar = h88Var.b0;
                                if (dabVar.x == 1.0f && !h88Var.s0) {
                                    if (top > dabVar.getTranslationY() + (h88Var.r0.getTop() - h88Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = hm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.S0 || (c40Var = this.C2) == null || (jyVar = (jy) c40Var.e) == null || !y0(jyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            a88 a88Var = this.Z0;
                            if (childAt == a88Var && a88Var.b == null && (f < hm.L(60.0f) || f > viewGroup.getMeasuredWidth() - hm.L(60.0f))) {
                                Matrix matrix = a88Var.e;
                                float[] fArr = a88Var.f;
                                for (int i2 = 0; i2 < a88Var.getChildCount(); i2++) {
                                    View childAt2 = a88Var.getChildAt(i2);
                                    if (childAt2 != a88Var.d && (childAt2 instanceof adb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                k78 k78Var = this.B0;
                                if (childAt == k78Var) {
                                    srb srbVar = k78Var.f;
                                    fv fvVar = k78Var.c;
                                    srb srbVar2 = k78Var.f;
                                    srbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - k78Var.getX()) - srbVar2.getX()), (int) ((f2 - k78Var.getY()) - srbVar2.getY()))) {
                                        if (k78Var.g0) {
                                            continue;
                                        } else if (!this.l2) {
                                            if (f2 <= k78Var.r() + k78Var.getY() && fvVar.F(f, (f2 - k78Var.getY()) - fvVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.l2) {
                                        if (childAt == this.R1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            p78 p78Var = this.R1;
                                            if (p78Var != null && childAt == p78Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && y0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        c88 c88Var = this.S0;
        float x2 = view.getX() + c88Var.getX() + x;
        float y = view.getY() + c88Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }
}
