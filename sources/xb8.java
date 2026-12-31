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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class xb8 extends cqa implements ss7 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public za8 A1;
    public xj5 A2;
    public final un A3;
    public long B0;
    public ln2 B1;
    public final mj8 B2;
    public final un B3;
    public boolean C0;
    public e18 C1;
    public boolean C2;
    public final un C3;
    public boolean D0;
    public f18 D1;
    public v D2;
    public float D3;
    public boolean E0;
    public kn7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public wa8 F1;
    public s47 F2;
    public boolean F3;
    public final eb8 G0;
    public wz1 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public wj5 H1;
    public xa8 H2;
    public float H3;
    public final vm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public c99 J1;
    public boolean J2;
    public final ImageReceiver K0;
    public LinearLayout K1;
    public boolean K2;
    public final ArrayList L0;
    public TextView L1;
    public boolean L2;
    public Runnable M0;
    public TextView M1;
    public boolean M2;
    public final cb8 N0;
    public cbb N1;
    public boolean N2;
    public final by3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public d7a P0;
    public final cn0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final cn0 Q1;
    public gn Q2;
    public final nd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ub8 S0;
    public int S1;
    public en S2;
    public final dbb T0;
    public ValueAnimator T1;
    public boolean T2;
    public nti U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public c99 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public sb8 X0;
    public int X1;
    public float X2;
    public qnc Y0;
    public boolean Y1;
    public boolean Y2;
    public final ArrayList Z0;
    public boolean Z1;
    public float Z2;
    public final ImageView a0;
    public final ArrayList a1;
    public boolean a2;
    public int a3;
    public final ImageView b0;
    public final vb8 b1;
    public boolean b2;
    public int b3;
    public final c6 c0;
    public final vq9 c1;
    public int c2;
    public int c3;
    public final d79 d0;
    public ArrayList d1;
    public final int d2;
    public ka8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final j63 f0;
    public long f1;
    public nz1 f2;
    public boolean f3;
    public final ucb g0;
    public boolean g1;
    public int g2;
    public oh2 g3;
    public final za8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public x8b i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public wj5 j0;
    public boolean j1;
    public i91 j2;
    public final en0 j3;
    public wj5 k0;
    public boolean k1;
    public boolean k2;
    public final k45 k3;
    public wj5 l0;
    public long l1;
    public float l2;
    public final vm0 l3;
    public int m0;
    public final float m1;
    public l51 m2;
    public osd m3;
    public final efb n0;
    public int n1;
    public s n2;
    public vh1 n3;
    public final ib8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final ra8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final y40 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final ep r2;
    public khd r3;
    public final LinearLayout s0;
    public final wb8 s1;
    public final un s2;
    public final ka8 s3;
    public final za8 t0;
    public final sq t1;
    public final un t2;
    public int t3;
    public wo u0;
    public tb8 u1;
    public float u2;
    public final ka8 u3;
    public wo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public un w0;
    public t8b w1;
    public boolean w2;
    public final ArrayList w3;
    public un x0;
    public boolean x1;
    public boolean x2;
    public boolean x3;
    public boolean y0;
    public boolean y1;
    public boolean y2;
    public boolean y3;
    public boolean z0;
    public boolean z1;
    public boolean z2;
    public final js6 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public xb8(Context context, final efb efbVar, vb8 vb8Var, j63 j63Var) {
        super(context, null);
        byte b = 1;
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        wb8 wb8Var = new wb8(this);
        this.s1 = wb8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new un(this);
        this.t2 = new un(this);
        mj8 mj8Var = new mj8();
        this.B2 = mj8Var;
        this.I2 = 1.0f;
        this.s3 = new ka8(this, (byte) 0);
        this.u3 = new ka8(this, b);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new js6(this, (byte) 11);
        this.A3 = new un(this);
        this.B3 = new un(this);
        this.C3 = new un(this);
        this.E3 = new Path();
        mj8Var.E = new g88(this, b);
        y40 y40Var = new y40();
        y40Var.g = new ArrayList();
        this.q2 = y40Var;
        this.r2 = new ep((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        vm vmVar = new vm(this, (byte) 4);
        this.I0 = vmVar;
        vmVar.E0 = false;
        vmVar.C1 = true;
        vmVar.y = true;
        vmVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.P2 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.R2 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.J0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.K0 = imageReceiver4;
        imageReceiver4.C1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        vmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new nd0((wue) null);
        this.n0 = efbVar;
        this.b1 = vb8Var;
        this.t1 = vb8Var.g;
        this.w1 = gg7.w1(zhf.w0).S1();
        vb8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = j63Var;
        setClipChildren(false);
        cb8 cb8Var = new cb8(this, context, this.G0, j63Var, efbVar);
        this.N0 = cb8Var;
        vm0 vm0Var = new vm0(0.8f, ave.De, j63Var);
        this.l3 = vm0Var;
        g45 g45Var = new g45();
        g45Var.a(en2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !oia.e()) {
            this.k3 = null;
        } else {
            k45 k45Var = new k45(g45Var);
            this.k3 = k45Var;
            k45Var.m(pm.M(8.0f));
            g45Var = k45Var;
        }
        xrf xrfVar = new xrf(this);
        en0 en0Var = new en0(g45Var, g45Var, g45Var);
        en0Var.h = xrfVar;
        en0Var.i = this;
        this.j3 = en0Var;
        this.P1 = en0Var.c(this, vm0Var, false);
        cn0 c = en0Var.c(this, vm0Var, false);
        this.Q1 = c;
        c.v(pm.M(32.0f));
        eb8 eb8Var = new eb8(this, context, vb8Var, efbVar);
        this.G0 = eb8Var;
        eb8Var.setClipChildren(false);
        this.O0 = new by3(this.g2, eb8Var);
        eb8Var.addView(cb8Var, g2i.c(-1.0f, -1));
        ib8 ib8Var = new ib8(this, getContext(), efbVar.H, efbVar, j63Var);
        this.o0 = ib8Var;
        ib8Var.e0.setOnClickListener(new la8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(vb8Var.m);
        int M = pm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new la8(this, (byte) 2));
        imageView.setContentDescription(rf6.M0(2131744982, null));
        u8i.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(vb8Var.n);
        imageView2.setPadding(M, M, M, M);
        za8 za8Var = new za8(this, getContext(), (byte) 1);
        this.t0 = za8Var;
        wo woVar = this.v0;
        if (woVar != null) {
            woVar.setCallback(za8Var);
        }
        za8Var.setWillNotDraw(false);
        za8Var.setOnClickListener(new la8(this, (byte) 3));
        za8 za8Var2 = new za8(this, getContext(), (byte) 2);
        this.h0 = za8Var2;
        wo woVar2 = this.u0;
        if (woVar2 != null) {
            woVar2.setCallback(za8Var2);
        }
        za8Var2.setWillNotDraw(false);
        za8Var2.setOnClickListener(new la8(this, (byte) 4));
        za8Var2.setOnLongClickListener(new u0(this, efbVar, (byte) 6));
        x8b x8bVar = new x8b(context, vb8Var);
        this.i0 = x8bVar;
        x8bVar.setPadding(M, M, M, M);
        za8Var2.addView(this.i0, g2i.e(40, 40, 3));
        za8Var.addView(imageView2, g2i.e(40, 40, 3));
        u8i.b(za8Var2, 0.3f, 5.0f);
        u8i.b(za8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        vmVar.C1 = true;
        vmVar.n0(eb8Var);
        vq9 vq9Var = new vq9(10);
        this.c1 = vq9Var;
        eb8Var.setOutlineProvider(vq9Var);
        eb8Var.setClipToOutline(true);
        addView(eb8Var);
        ub8 ub8Var = new ub8(context, wb8Var);
        this.S0 = ub8Var;
        ub8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ma8
            public final /* synthetic */ xb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                efb efbVar2 = efbVar;
                xb8 xb8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!xb8Var.s1.h()) {
                            xb8Var.R0(true);
                            break;
                        } else {
                            efbVar2.T();
                            if (!efb.G1) {
                                gg7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            xb8Var.c0.setContentDescription(rf6.M0(!efb.G1 ? 2131747915 : 2131743262, null));
                            break;
                        }
                    default:
                        long j = zhf.h(xb8Var.g2).n;
                        long j2 = xb8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                efbVar2.L(wu1.ra(j2));
                                break;
                            } else {
                                efbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle h = dd8.h(1, TeXSymbolParser.TYPE_ATTR);
                            h.putLong("dialog_id", xb8Var.f1);
                            efbVar2.L(new jq6(h, null));
                            break;
                        }
                }
            }
        });
        eb8Var.addView(ub8Var, g2i.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.H0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.s0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, g2i.r(40, 40, 5));
        linearLayout.addView(za8Var, g2i.r(40, 40, 5));
        linearLayout.addView(za8Var2, g2i.r(40, 40, 5));
        addView(linearLayout, g2i.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(vb8Var.q);
        imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView3.setBackground(ave.d0(-1, 1, -1));
        imageView3.setContentDescription(rf6.M0(2131754834, null));
        eb8Var.addView(imageView3, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(vb8Var.r);
        imageView4.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView4.setBackground(ave.d0(-1, 1, -1));
        imageView4.setContentDescription(rf6.M0(2131754803, null));
        eb8Var.addView(imageView4, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ln6(efbVar, (byte) 15));
        imageView3.setOnClickListener(new bj(this, j63Var, efbVar, context, vb8Var, (byte) 11));
        c6 c6Var = new c6(context, (byte) 27);
        this.c0 = c6Var;
        eb8Var.addView(c6Var, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        d79 d79Var = new d79(context);
        this.d0 = d79Var;
        d79Var.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        c6Var.addView(d79Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        imageView5.setImageDrawable(vb8Var.t);
        c6Var.addView(imageView5);
        imageView5.setVisibility(8);
        ucb ucbVar = new ucb(context);
        this.g0 = ucbVar;
        ucbVar.setOnClickListener(new la8(this, (byte) 0));
        eb8Var.addView(ucbVar, g2i.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        c6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ma8
            public final /* synthetic */ xb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                efb efbVar2 = efbVar;
                xb8 xb8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!xb8Var.s1.h()) {
                            xb8Var.R0(true);
                            break;
                        } else {
                            efbVar2.T();
                            if (!efb.G1) {
                                gg7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            xb8Var.c0.setContentDescription(rf6.M0(!efb.G1 ? 2131747915 : 2131743262, null));
                            break;
                        }
                    default:
                        long j = zhf.h(xb8Var.g2).n;
                        long j2 = xb8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                efbVar2.L(wu1.ra(j2));
                                break;
                            } else {
                                efbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle h = dd8.h(1, TeXSymbolParser.TYPE_ATTR);
                            h.putLong("dialog_id", xb8Var.f1);
                            efbVar2.L(new jq6(h, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new dbb(this, vb8Var);
        eb8Var.addView(ib8Var, g2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        ra8 ra8Var = new ra8(this, context, efbVar, efbVar.w, view, frameLayout, efbVar);
        this.p0 = ra8Var;
        eb8Var.addView(view, g2i.e(-1, ws7.d3, 87));
        eb8Var.addView(ra8Var, g2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        eb8Var.addView(frameLayout, g2i.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = pm.M(20.0f);
        int p = en2.p(-1, 100);
        c6Var.setBackground(ave.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = pm.M(20.0f);
        int p2 = en2.p(-1, 100);
        imageView3.setBackground(ave.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = pm.M(20.0f);
        int p3 = en2.p(-1, 100);
        imageView4.setBackground(ave.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = pm.M(20.0f);
        int p4 = en2.p(-1, 100);
        imageView.setBackground(ave.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = pm.M(20.0f);
        int p5 = en2.p(-1, 100);
        za8Var2.setBackground(ave.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = pm.M(20.0f);
        int p6 = en2.p(-1, 100);
        za8Var.setBackground(ave.h0(M7, M7, M7, M7, 0, p6, p6));
        jte jteVar = ib8Var.c0;
        View m = jteVar.m(context);
        pm.F2(m);
        addView(m);
        jteVar.D = new ds1(this, (byte) 2);
        jteVar.Q(this);
    }

    public static void K0(s8b s8bVar, ImageReceiver imageReceiver, String str) {
        if (s8bVar.s) {
            imageReceiver.W(null, null, tq5.g(s8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(tq5.g(s8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l5 getAccountInstance() {
        return l5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        b8a b8aVar = this.n0.x;
        return (1.0f - (b8aVar == null ? 0.0f : b8aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        efb efbVar;
        if (!this.s1.f || (efbVar = this.n0) == null || efbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return efbVar.E0.m();
    }

    public final boolean A0() {
        wa8 wa8Var = this.F1;
        if (wa8Var == null) {
            return false;
        }
        boolean z = wa8Var.r3;
        if (z) {
            wa8Var.o2();
        }
        pm.i3(new ka8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        qa8 qa8Var;
        sy0 sy0Var;
        int i;
        gg7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = zhf.h(this.g2).e();
        bnc l = this.n0.E0.l();
        if (l != null) {
            e = nth.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = nth.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        qa8 qa8Var2 = new qa8(this, (byte) 0);
        j63 j63Var = new j63();
        sy0 sy0Var2 = new sy0(1, (wue) j63Var, context, false);
        sy0Var2.D();
        sy0Var2.x0 = false;
        LinearLayout j3 = dd8.j(context, 1);
        sy0Var2.Q = j3;
        int[] iArr = gg7.w1(i2).Z3;
        CharSequence k0 = z77.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            qa8Var = qa8Var2;
            sy0Var = sy0Var2;
            i = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((tx3[]) spannable.getSpans(0, k0.length(), tx3.class)).length;
        } else {
            j = j2;
            qa8Var = qa8Var2;
            sy0Var = sy0Var2;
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
            if (i <= iArr2[i3 + 3] && k0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View k61Var = new k61(null, context, true);
        yc6 yc6Var = new yc6();
        yc6Var.c = e;
        yc6Var.f = textWithEntities;
        yc6Var.g = jArr[0];
        tc6 tc6Var = new tc6(i2, context, true);
        LinearLayout j4 = dd8.j(context, 0);
        ke keVar = new ke(context, rf6.M0(2131748450, null), j63Var);
        j4.addView(keVar, g2i.q(-1, -1, 1.0f, ws7.w1, 0, 0, 5, 0));
        ke keVar2 = new ke(context, rf6.M0(2131748451, null), j63Var);
        j4.addView(keVar2, g2i.q(-1, -1, 1.0f, ws7.w1, 5, 0, 5, 0));
        ke keVar3 = new ke(context, rf6.M0(2131748452, null), j63Var);
        j4.addView(keVar3, g2i.q(-1, -1, 1.0f, ws7.w1, 5, 0, 0, 0));
        oj5 oj5Var = new oj5(context, j63Var, r6);
        qa8 qa8Var3 = qa8Var;
        yjf[] yjfVarArr = {new nj5(jArr, k61Var, new fn2[1], yc6Var, tc6Var, i2, keVar, keVar2, keVar3, oj5Var, new boolean[]{true}, (byte) 0)};
        tc6Var.set(yc6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = gg7.w1(i2).r4.d3.f();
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
        if (arrayList.isEmpty() || ((Integer) c50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        oj5Var.i0 = iArr5;
        oj5Var.setValue((int) jArr[0]);
        j3.addView(oj5Var, g2i.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        yjfVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, g2i.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = ave.d5;
        TextView b = nci.b(context, 20.0f, i10, true, j63Var);
        dd8.o(b, 17, null, 2131748447);
        j3.addView(b, g2i.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = nci.b(context, 14.0f, i10, false, j63Var);
        b2.setGravity(17);
        dd8.p(null, null, 2131748448, new Object[]{r}, b2);
        j3.addView(b2, g2i.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(tc6Var, g2i.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(k61Var, g2i.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        sy0Var.show();
        k61Var.setOnClickListener(new v05(qa8Var3, jArr, sy0Var, (byte) 4));
    }

    public final void C0() {
        wb8 wb8Var = this.s1;
        if (wb8Var.a == null) {
            return;
        }
        dme dmeVar = new dme();
        dmeVar.id = wb8Var.a.id;
        dmeVar.peer = gg7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(dmeVar, new r80((byte) 1));
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        this.m2.X0(-1, true);
        l51 l51Var = this.m2;
        l51Var.d1 = this.f1;
        l51Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((web) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        qub U0 = gg7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new wu1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((ou9) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((iu9) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        id6 id6Var;
        vj8 vj8Var;
        vj8 vj8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        wb8 wb8Var = this.s1;
        if (!wb8Var.f) {
            if (!wb8Var.e) {
                qe4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((web) this.u1).c(null, null, 0L, this.q2);
                y40 y40Var = this.q2;
                y40Var.e = null;
                y40Var.a = false;
                return;
            }
            if (wb8Var.c() == null || !new File(this.s1.c()).exists()) {
                e0d e0dVar = this.s1.a;
                if (e0dVar != null) {
                    e0dVar.dialogId = this.f1;
                    try {
                        document2 = t8b.B(this.g2, e0dVar);
                        try {
                            e0d e0dVar2 = this.s1.a;
                            if (e0dVar2.fileReference == 0) {
                                e0dVar2.fileReference = le4.I(this.g2).H(this.s1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.g2);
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
                            sb.append(this.s1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(le4.D(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.s1.a.id);
                            sb.append("&did=");
                            sb.append(this.s1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + le4.t(null, document2) + sb.toString());
                            qe4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (z77.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((web) this.u1).c(document, uri, j, this.q2);
                            this.G0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.s1.c()));
                qe4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                qe4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((web) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        tb8 tb8Var = this.u1;
        e0d e0dVar3 = wb8Var.a;
        long j2 = this.f1;
        int i = e0dVar3.id;
        ngc ngcVar = (ngc) e0dVar3.media;
        boolean z = ngcVar.rtmp_stream;
        c2c c2cVar = ngcVar.call;
        y40 y40Var2 = this.q2;
        web webVar = (web) tb8Var;
        webVar.i(true, true);
        id6 id6Var2 = webVar.d.E0;
        if (id6Var2 == null || id6Var2.b != j2 || !id6Var2.i(c2cVar)) {
            jd6 jd6Var = webVar.d.H0;
            if (jd6Var != null) {
                jd6Var.e(j2, null);
                jd6 jd6Var2 = webVar.d.H0;
                jd6Var2.getClass();
                due dueVar = jd6Var2.c;
                if (dueVar != null) {
                    dueVar.a();
                }
                pd6 pd6Var = jd6Var2.e;
                if (pd6Var != null) {
                    if (pd6Var.d != 0 || pd6Var.e != 0) {
                        pd6Var.e = 0;
                        pd6Var.d = 0;
                        pd6Var.requestLayout();
                    }
                    i91 i91Var = jd6Var2.f;
                    i91Var.c = null;
                    i91Var.invalidate();
                }
                jd6Var2.y = false;
                jd6Var2.f(false, false);
            }
            md6 md6Var = md6.H;
            if (md6Var == null || md6Var.b == null || (vj8Var2 = md6Var.a) == null || !vj8Var2.g() || !md6Var.b.i(c2cVar)) {
                id6Var = null;
            } else {
                id6Var = md6Var.b;
                if (md6Var.a != null) {
                    tj8 tj8Var = md6Var.e;
                    md6Var.e = null;
                    ld6 ld6Var = md6Var.d;
                    if (ld6Var != null) {
                        ld6Var.a = null;
                    }
                    od6 od6Var = md6Var.f;
                    md6Var.f = null;
                    md6Var.a.a(new i75((Object) tj8Var, (Object) od6Var, (byte) 10));
                }
            }
            efb efbVar = webVar.d;
            id6 id6Var3 = efbVar.E0;
            if (id6Var3 != null && id6Var3 != id6Var) {
                if (id6Var3.n || md6.a(id6Var3)) {
                    if (id6Var == null) {
                        efb efbVar2 = webVar.d;
                        jd6 jd6Var3 = efbVar2.H0;
                        id6 id6Var4 = efbVar2.E0;
                        if (id6Var4 instanceof ou9) {
                            pd6 pd6Var2 = jd6Var3.e;
                            if (pd6Var2 != null) {
                            }
                        } else if (id6Var4 instanceof iu9) {
                            due dueVar2 = jd6Var3.c;
                            if (dueVar2 == null) {
                                dueVar2 = null;
                            }
                            if (dueVar2 != null) {
                            }
                        } else {
                            jd6Var3.getClass();
                        }
                    }
                    webVar.d.E0.d();
                } else {
                    webVar.d.E0.h();
                }
                efbVar = webVar.d;
                efbVar.E0 = null;
            }
            if (id6Var != null) {
                efbVar.E0 = id6Var;
            }
            md6 md6Var2 = md6.H;
            if (md6Var2 != null && (vj8Var = md6Var2.a) != null && vj8Var.g()) {
                md6Var2.a.b();
            }
            efb efbVar3 = webVar.d;
            dfb dfbVar = efbVar3.D0;
            if (dfbVar != null) {
                dfbVar.release(null);
                efbVar3 = webVar.d;
                efbVar3.D0 = null;
            }
            y40 y40Var3 = efbVar3.J0;
            if (y40Var3 != null) {
                y40Var3.c = null;
                y40Var3.b = null;
                y40Var3.a = false;
                y40Var3.e = null;
                y40Var3.f = null;
                y40Var3.d = null;
                y40Var3.m();
                efbVar3 = webVar.d;
                efbVar3.J0 = null;
            }
            if (efbVar3.E0 == null) {
                id6 id6Var5 = id6.Q;
                if (id6Var5 == null || !id6Var5.i(c2cVar)) {
                    efb efbVar4 = webVar.d;
                    efbVar4.E0 = id6.g(webVar.c, efbVar4.h, e0dVar3, j2, i, z, c2cVar, false, false);
                } else {
                    webVar.d.E0 = id6.Q;
                }
            }
            efb efbVar5 = webVar.d;
            efbVar5.H0.a(efbVar5.E0);
            efb efbVar6 = webVar.d;
            id6 id6Var6 = efbVar6.E0;
            md6 md6Var3 = md6.H;
            if (md6Var3 == null) {
                md6Var3 = new md6();
                md6.H = md6Var3;
            }
            vj8 vj8Var3 = md6Var3.a;
            if (vj8Var3 != null && vj8Var3.f()) {
                vj8 vj8Var4 = md6Var3.a;
                if (vj8Var4.c != 0) {
                    if (md6Var3.b != id6Var6) {
                        vj8Var4.b();
                    }
                    efb efbVar7 = webVar.d;
                    efbVar7.J0 = y40Var2;
                    y40Var2.a = false;
                    y40Var2.e = efbVar7.C0;
                    y40Var2.f = efbVar7.H0.getVideoTextureView();
                    efb efbVar8 = webVar.d;
                    y40 y40Var4 = efbVar8.J0;
                    jd6 jd6Var4 = efbVar8.H0;
                    jd6Var4.getClass();
                    y40Var4.d = null;
                    y40Var4.b = efbVar8.E0;
                    jd6Var4.e(j2, y40Var4);
                    webVar.d.J0.m();
                }
            }
            md6Var3.c = efbVar6;
            md6Var3.b(id6Var6);
            vj8 vj8Var5 = md6Var3.a;
            if (vj8Var5 == null || !vj8Var5.f()) {
                md6Var3.a = gd3.c().h(md6Var3);
            }
            kd6 kd6Var = md6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = md6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(kd6Var);
                }
                md6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(kd6Var);
                }
            }
            md6Var3.a.e();
            efb efbVar72 = webVar.d;
            efbVar72.J0 = y40Var2;
            y40Var2.a = false;
            y40Var2.e = efbVar72.C0;
            y40Var2.f = efbVar72.H0.getVideoTextureView();
            efb efbVar82 = webVar.d;
            y40 y40Var42 = efbVar82.J0;
            jd6 jd6Var42 = efbVar82.H0;
            jd6Var42.getClass();
            y40Var42.d = null;
            y40Var42.b = efbVar82.E0;
            jd6Var42.e(j2, y40Var42);
            webVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if ((e0dVar == null && wb8Var.b == null) || (e0dVar instanceof h0d)) {
            return;
        }
        File f = wb8Var.f();
        boolean z = wb8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va(this, z, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Uri uri) {
        e0d e0dVar;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (e0dVar = this.s1.a) == null || (e0dVar instanceof h0d)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = pm.V0(parse);
                if (n21.b) {
                    if (V0 == null) {
                        String uri3 = parse.toString();
                        String o = MediaController.o(-1L, parse, "file");
                        if (o == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        V0 = o;
                        z = false;
                        if (z) {
                            hba.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, e0dVar, null, true, null, null);
                            return;
                        } else {
                            hba.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, e0dVar, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = V0;
                if (z) {
                }
            }
        }
        parse = uri;
        String V02 = pm.V0(parse);
        if (n21.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            d79 d79Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    efb efbVar = ((web) this.u1).d;
                    efbVar.o1 = true;
                    efbVar.U();
                    js6 js6Var = this.z3;
                    pm.r(js6Var);
                    pm.i3(js6Var, 100L);
                }
                F0(j);
                X0();
                d79Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                wb8 wb8Var = this.s1;
                if (wb8Var.a != null) {
                    qe4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + wb8Var.a.id + " " + wb8Var.d());
                }
            } else {
                Z();
                d79Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                efb efbVar2 = ((web) this.u1).d;
                efbVar2.L0 = false;
                efbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                t8b t8bVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                bm6 bm6Var = t8bVar.m;
                gsf gsfVar = (gsf) bm6Var.f(j2);
                if (gsfVar == null) {
                    gsfVar = new gsf(t8bVar.a, j2, t8bVar);
                    bm6Var.k(j2, gsfVar);
                }
                gsfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            wb8 wb8Var = this.s1;
            wb8Var.b = null;
            wb8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        qnc qncVar = this.n0.T0;
        t8b t8bVar = this.w1;
        boolean z = true;
        if (qncVar != null) {
            t8bVar.U(qncVar, true);
            return;
        }
        qnc x = t8bVar.x(j);
        if (x == null) {
            x = t8bVar.y(j);
        } else {
            z = false;
        }
        t8bVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        ub8 ub8Var = this.S0;
        if (j < 0) {
            iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-j));
            yg0 yg0Var = ub8Var.b;
            yg0 yg0Var2 = ub8Var.b;
            yg0Var.l(pm.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                yg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ws7.d4);
            in2 in2Var = new in2(mutate, null);
            in2Var.x = true;
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            in2Var.h = M;
            in2Var.n = M2;
            yg0Var2.i(in2Var);
            return;
        }
        if (this.g1 && !z2) {
            ub8Var.b.l(rf6.M0(2131745164, null), false);
            ub8Var.b.i(null);
            return;
        }
        s8d b2 = gg7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            ub8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ws7.d4);
            in2 in2Var2 = new in2(mutate2, null);
            in2Var2.x = true;
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            in2Var2.h = M3;
            in2Var2.n = M4;
            ub8Var.b.i(in2Var2);
        }
        if (b2 != null) {
            ub8Var.b.l(wx3.m(pm.E2(uv2.n(b2)), ub8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            ub8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, d7a d7aVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != d7aVar) {
            this.P0 = d7aVar;
            if (d7aVar != null) {
                ImageReceiver imageReceiver = d7aVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    vm vmVar = this.I0;
                    vmVar.g0 = null;
                    vmVar.d1.setShader(null);
                    vmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        wb8 wb8Var = this.s1;
        if (wb8Var.a != null) {
            efb efbVar = this.n0;
            if (efbVar.f != null) {
                String b = wb8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                    return;
                }
                v vVar = new v(this, efbVar.f.getContext(), b, b, gg7.w1(this.g2).p5() && (!(this.h1 || iif.C(this.f1)) || gd2.t0(this.h1 ? gg7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new vv0(this.f0, (byte) 5));
                this.D2 = vVar;
                vVar.c2 = true;
                e0d e0dVar = wb8Var.a;
                e0dVar.dialogId = this.f1;
                vVar.z2 = e0dVar;
                vVar.m2 = new bn3((Object) this, (byte) 29);
                ((web) this.u1).h(vVar);
            }
        }
    }

    public final void O0() {
        eb8 eb8Var = this.G0;
        j63 j63Var = this.f0;
        new j41(eb8Var, j63Var).t(rf6.M0(2131743246, null), j63Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = rf6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bfVar.X = rf6.M0(2131746749, null);
        ((web) this.u1).h(bfVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            wb8 wb8Var = this.s1;
            if (wb8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(wb8Var.a);
                efb efbVar = ((web) this.u1).d;
                efbVar.s1 = z;
                efbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new ua8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new oa8(this, (byte) 1));
                ofFloat.addListener(new ta8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(t43.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            wj5 wj5Var = new wj5(getContext(), 1);
            wj5Var.p(1.0f, -56.0f);
            this.k0 = wj5Var;
            wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.G0.addView(this.k0, g2i.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(rf6.M0(z ? 2131744021 : 2131743871, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                z76.j1(new wv0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            efb efbVar = this.n0;
            if (efbVar != null) {
                efbVar.n1 = true;
                efbVar.U();
            }
            gg7.w1(this.g2).I0().j(this.f1, new qa8(this, b));
            return;
        }
        wa8 wa8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        pm.F3(i, wa8Var, null);
        dy0.H.a();
        String r = this.f1 >= 0 ? iif.r(gg7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean R3 = gg7.w1(this.g2).R3();
        j63 j63Var = this.f0;
        eb8 eb8Var = this.G0;
        (R3 ? new j41(eb8Var, j63Var).Q(R.raw.star_premium_2, 36, pm.X2(rf6.a0(null, null, 2131743171, r))) : new j41(eb8Var, j63Var).K(R.raw.star_premium_2, pm.X2(rf6.a0(null, null, 2131743171, r)), rf6.M0(2131743172, null), new ka8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.n0.U0) {
            z = !z;
        }
        int i = this.n1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.n1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.n1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        xb8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        e0d e0dVar = this.s1.a;
        efb efbVar = this.n0;
        efbVar.getClass();
        if (j != 0 && e0dVar != null) {
            efb.H1.remove(j + (j >> 16) + (e0dVar.id << 16));
        }
        this.M2 = true;
        veb vebVar = efbVar.r0;
        if (vebVar != null && (currentPeerView = vebVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            c41 J = new j41(this.G0, this.f0).J(R.raw.forward, rf6.M0(2131748089, null), rf6.M0(2131742961, null), 5000, false, new ka8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        gg7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        iqb iqbVar;
        int i = this.g2;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            iqbVar = b2;
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            iqbVar = O0;
        }
        pm.i3(new bu0(this, gg7.w1(this.g2), j, !z, str, iqbVar), 200L);
    }

    public final void V() {
        x8b x8bVar = this.i0;
        x8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dm(x8bVar, (byte) 1)).setDuration(150L).start();
        int M = pm.M(8.0f);
        x8b x8bVar2 = new x8b(getContext(), this.b1);
        this.i0 = x8bVar2;
        x8bVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, g2i.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (gg7.w1(this.g2).p5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            v vVar = this.D2;
            if (vVar != null) {
                vVar.dismiss();
            }
            pm.i3(new ka8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new oa8(this, (byte) 2));
        this.G3.addListener(new ta8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(t43.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, paf.D0()))) goto L413;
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
    public final void W0(boolean z) {
        e0d e0dVar;
        s8b s8bVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        bfb bfbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        e0d e0dVar2;
        e0d e0dVar3;
        s8b s8bVar2;
        mfc mfcVar;
        e0d e0dVar4;
        bbb bbbVar;
        bbb bbbVar2;
        efb efbVar;
        boolean z7;
        wa8 wa8Var;
        s8b s8bVar3;
        c41 c41Var;
        e0d e0dVar5;
        s8b s8bVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        e0d e0dVar6;
        int i2;
        id6 id6Var;
        mfc mfcVar2;
        wj5 wj5Var;
        wj5 wj5Var2;
        l8b l8bVar;
        e0d e0dVar7;
        CharSequence charSequence2;
        e0d e0dVar8;
        wb8 wb8Var;
        tb8 tb8Var;
        boolean z8;
        LinearLayout linearLayout;
        wa8 wa8Var2;
        byte b3;
        wa8 wa8Var3;
        wz1 wz1Var;
        ln2 ln2Var;
        kn7 kn7Var;
        wb8 wb8Var2;
        e0d e0dVar9;
        boolean z9;
        boolean z10;
        s8b s8bVar5;
        s8b s8bVar6;
        wj5 wj5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        wb8 wb8Var3;
        qqc qqcVar;
        e0d e0dVar10;
        int i4;
        boolean z11;
        e0d e0dVar11;
        int i5;
        id6 id6Var2;
        efb efbVar2;
        id6 id6Var3;
        String str;
        id6 id6Var4;
        int i6;
        tyb tybVar;
        BitmapDrawable bitmapDrawable;
        s8b s8bVar7;
        mfc mfcVar3;
        l8b l8bVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        wb8 wb8Var4 = this.s1;
        e0d e0dVar12 = wb8Var4.a;
        s8b s8bVar8 = wb8Var4.b;
        String s = h9b.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z12 = this.x1;
        boolean z13 = this.y1;
        boolean z14 = this.z1;
        efb efbVar3 = this.n0;
        if (efbVar3 == null || (l8bVar2 = efbVar3.R0) == null || l8bVar2.e != 4) {
            e0dVar = (i7 < 0 || i7 >= this.Z0.size()) ? null : (e0d) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            s8bVar = (size < 0 || size >= this.a1.size()) ? null : (s8b) this.a1.get(size);
        } else {
            s8bVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (s8b) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            e0dVar = (size2 < 0 || size2 >= this.Z0.size()) ? null : (e0d) this.Z0.get(size2);
        }
        e0d e0dVar13 = e0dVar;
        this.s1.c = null;
        if (s8bVar != null) {
            this.y1 = false;
            boolean z15 = s8bVar.M;
            this.z1 = z15;
            this.x1 = !z15;
            vm vmVar = this.I0;
            vmVar.E0 = false;
            vmVar.v1 = (short) 150;
            Bitmap bitmap = s8bVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (s8bVar.s || s8bVar.L) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                s8bVar7 = s8bVar;
                this.I0.W(null, null, tq5.g(s8bVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                s8bVar7 = s8bVar;
                this.I0.W(null, null, tq5.g(s8bVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            wb8 wb8Var5 = this.s1;
            wb8Var5.b = s8bVar7;
            wb8Var5.j = null;
            wb8Var5.i = null;
            wb8Var5.a = null;
            wb8Var5.d = false;
            wb8Var5.e = wb8Var5.j();
            e0d e0dVar14 = wb8Var5.a;
            wb8Var5.f = (e0dVar14 == null || (mfcVar3 = e0dVar14.media) == null || !(mfcVar3 instanceof ngc)) ? false : true;
            this.N0.d(null, tbb.a(s8bVar7.c), this.O0);
            this.y2 = false;
            this.x2 = false;
            this.w2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.x1 = false;
            this.y1 = false;
            this.z1 = false;
            if (e0dVar13 == null) {
                efb efbVar4 = this.n0;
                if (efbVar4 != null) {
                    efbVar4.o(true);
                    return;
                }
                return;
            }
            s8b s2 = this.w1.s(this.f1, e0dVar13);
            if (s2 != null) {
                this.y1 = true;
                vm vmVar2 = this.I0;
                vmVar2.E0 = false;
                vmVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    s8bVar2 = s2;
                    vmVar2.X(null, null, tq5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    s8bVar2 = s2;
                    vmVar2.X(null, null, tq5.g(str2), s, null, 0L, null, null, 0);
                }
                wb8 wb8Var6 = this.s1;
                wb8Var6.b = s8bVar2;
                wb8Var6.j = null;
                wb8Var6.i = null;
                wb8Var6.a = null;
                wb8Var6.d = false;
                wb8Var6.e = wb8Var6.j();
                e0d e0dVar15 = wb8Var6.a;
                wb8Var6.f = (e0dVar15 == null || (mfcVar = e0dVar15.media) == null || !(mfcVar instanceof ngc)) ? false : true;
                this.N0.d(null, tbb.a(s8bVar2.c), this.O0);
                this.s1.c = e0dVar13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                mfc mfcVar4 = e0dVar13.media;
                boolean z17 = mfcVar4 != null && z77.Y4(lvd.b(mfcVar4));
                e0dVar13.dialogId = this.f1;
                vm vmVar3 = this.I0;
                vmVar3.E0 = z3;
                vmVar3.v1 = (short) 150;
                mfc mfcVar5 = e0dVar13.media;
                if (mfcVar5 instanceof lgc) {
                    this.G2 = true;
                    gg7.w1(this.g2).S1().o(e0dVar13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = e0dVar13.attachPath;
                    if (str3 != null) {
                        if (mfcVar5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        mfc mfcVar6 = e0dVar13.media;
                        if (z17) {
                            BitmapDrawable i8 = mfcVar6 != null ? sq5.i(lvd.b(mfcVar6).thumbs) : null;
                            if (e0dVar13.firstFramePath != null) {
                                if (sq5.z().F(tq5.g(e0dVar13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    e0dVar2 = e0dVar13;
                                    this.I0.W(null, null, tq5.g(e0dVar13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    e0dVar13 = e0dVar2;
                                }
                            }
                            z5 = z3;
                            e0dVar2 = e0dVar13;
                            this.I0.W(null, null, tq5.g(e0dVar2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            e0dVar13 = e0dVar2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = mfcVar6 != null ? mfcVar6.photo : null;
                            BitmapDrawable i9 = photo != null ? sq5.i(photo.sizes) : null;
                            vm vmVar4 = this.I0;
                            String str4 = e0dVar13.attachPath;
                            if (z5) {
                                vmVar4.X(tq5.g(str4), s, tq5.g(e0dVar13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                vmVar4.X(tq5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        efb efbVar5 = this.n0;
                        Drawable s3 = ((efbVar5.R0 != null || efbVar5.Q0) && (bfbVar = efbVar5.w0) != null && (imageReceiver = bfbVar.c) != null && bfbVar.o == e0dVar13.id) ? imageReceiver.s() : null;
                        e0dVar13.dialogId = this.f1;
                        mfc mfcVar7 = e0dVar13.media;
                        if (z17) {
                            TLRPC.PhotoSize w = le4.w(1000, lvd.b(mfcVar7).thumbs);
                            if (s3 == null) {
                                s3 = sq5.i(lvd.b(e0dVar13.media).thumbs);
                            }
                            this.I0.W(null, null, tq5.c(t8b.B(this.g2, e0dVar13)), s.concat("_pframe"), tq5.d(w, lvd.b(e0dVar13.media)), s, s3, 0L, null, e0dVar13, 0);
                        } else {
                            TLRPC.Photo photo2 = mfcVar7 != null ? mfcVar7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = sq5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = le4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                le4.w(800, photo2.sizes);
                                vm vmVar5 = this.I0;
                                tq5 j2 = tq5.j(w2, photo2);
                                z6 = z5;
                                vmVar5.W(null, null, j2, s, null, null, s3, 0L, null, e0dVar13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                e0dVar13.dialogId = this.f1;
                this.N0.c(z ? null : e0dVar13, this.O0);
                this.s1.k(e0dVar13);
                boolean z18 = (this.G2 || (e0dVar3 = this.s1.a) == null || (e0dVar3 instanceof g0d) || (e0dVar3 instanceof h0d)) ? false : true;
                this.y2 = z18;
                this.w2 = z18;
                if (z18) {
                    z18 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z18;
                }
                if (z18) {
                    e0d e0dVar16 = this.s1.a;
                    z18 = e0dVar16.pinned || !h9b.w(this.g2, e0dVar16);
                    this.w2 = z18;
                }
                this.x2 = z18;
                if (z18 && this.h1) {
                    iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && gd2.t0(O0);
                }
                if (this.y2) {
                    boolean z19 = this.h1;
                    int i10 = this.g2;
                    if (z19) {
                        iqb O02 = gg7.w1(i10).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || gd2.K(false, O02) == null) ? false : true;
                    } else {
                        s8d b22 = gg7.w1(i10).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || iif.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                vu7.o0.b(new mu7(vu7.o(this.g2), this.f1, e0dVar13.id, (byte) 1));
                e0dVar4 = this.s1.a;
                if (e0dVar4 != null && !z) {
                    this.n0.S0 = e0dVar4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                wb8 wb8Var7 = this.s1;
                e0d e0dVar17 = wb8Var7.a;
                s8b s8bVar9 = wb8Var7.b;
                boolean z20 = ((e0dVar17 == null ? e0dVar17.id : (s8bVar9 == null || (bbbVar = s8bVar9.c) == null) ? 0 : bbbVar.f) == (e0dVar12 == null ? e0dVar12.id : (s8bVar8 == null || (bbbVar2 = s8bVar8.c) == null) ? 0 : bbbVar2.f) && (s8bVar8 == null || e0dVar17 == null || !TextUtils.equals(s8bVar8.e, e0dVar17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                efbVar = this.n0;
                if (efbVar != null && (id6Var4 = efbVar.E0) != null) {
                    i6 = this.t3;
                    tybVar = id6Var4.s;
                    if (i6 != Math.max(1, tybVar != null ? 0 : tybVar.participants_count)) {
                        z7 = true;
                        if ((s8bVar8 != null || (str = s8bVar8.e) == null || !str.equals(this.s1.c())) && (e0dVar12 == null || (e0dVar5 = this.s1.a) == null || e0dVar12.id != e0dVar5.id)) {
                            wa8Var = this.F1;
                            if (wa8Var != null) {
                                if (e0dVar12 != null && !TextUtils.isEmpty(wa8Var.getEditField().getText())) {
                                    efb efbVar6 = this.n0;
                                    long j3 = e0dVar12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    efbVar6.getClass();
                                    efb.N(j3, e0dVar12, text);
                                }
                                xv3 editField = this.F1.getEditField();
                                efb efbVar7 = this.n0;
                                long j4 = this.f1;
                                e0d e0dVar18 = this.s1.a;
                                efbVar7.getClass();
                                editField.setText(efb.y(j4, e0dVar18));
                                boolean z22 = this.s1.f;
                                wa8 wa8Var4 = this.F1;
                                if (z22) {
                                    wa8Var4.N1(false, false, false);
                                } else {
                                    wa8Var4.N1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            s8bVar3 = this.s1.b;
                            if (s8bVar3 != null) {
                                f79 f79Var = this.S0.d;
                                if (f79Var != null) {
                                    f79Var.e(false, s8bVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z21) {
                                this.S0.h = 0.0f;
                            }
                            eb8 eb8Var = this.G0;
                            c41Var = c41.x;
                            if (c41Var != null && c41Var.h == eb8Var) {
                                c41Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (s8bVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            s8bVar4 = this.s1.b;
                            if (s8bVar4 != null) {
                                charSequence2 = s8bVar4.M ? rf6.L0(2131750767) : h9b.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                wb8 wb8Var8 = this.s1;
                                if (u0) {
                                    e0d e0dVar19 = wb8Var8.a;
                                    charSequence = "";
                                    if (e0dVar19 != null && (mfcVar2 = e0dVar19.media) != null) {
                                        if (mfcVar2.document != null) {
                                            charSequence2 = rf6.X(r14.date);
                                        } else {
                                            if (mfcVar2.photo != null) {
                                                charSequence2 = rf6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        efb efbVar8 = this.n0;
                                        if (efbVar8 != null && (l8bVar = efbVar8.R0) != null && (e0dVar7 = this.s1.a) != null && l8bVar.m(e0dVar7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new fn2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z21);
                                    }
                                    wj5Var = this.j0;
                                    if (wj5Var != null) {
                                        wj5Var.f(false);
                                    }
                                    wj5Var2 = this.k0;
                                    if (wj5Var2 != null) {
                                        wj5Var2.f(false);
                                    }
                                } else {
                                    e0d e0dVar20 = wb8Var8.a;
                                    if (e0dVar20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (e0dVar20.media instanceof ngc) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.L0(2131748461));
                                        spannableStringBuilder.setSpan(new qc6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        efb efbVar9 = this.n0;
                                        if (efbVar9 == null || (id6Var = efbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            tyb tybVar2 = id6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, tybVar2 == null ? 0 : tybVar2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) rf6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (e0dVar20.date == -1) {
                                        charSequence2 = rf6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (wb8Var8.g() != null) {
                                            q9b g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new fn2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                ae0 ae0Var = new ae0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(ae0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i11 = this.g2;
                                                if (longValue > 0) {
                                                    s8d b23 = gg7.w1(i11).b2(g.b);
                                                    ae0Var.e(b23);
                                                    spannableStringBuilder2.append((CharSequence) iif.r(b23));
                                                } else {
                                                    iqb O03 = gg7.w1(i11).O0(Long.valueOf(-g.b.longValue()));
                                                    ae0Var.b(O03);
                                                    if (O03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) O03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.s1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.S0.setOnSubtitleClick(new kx5(this, g, (byte) 20));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            nr3 nr3Var = new nr3();
                                            nr3Var.b = pm.M(1.5f);
                                            nr3Var.c = 5.0f;
                                            spannableString4.setSpan(nr3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) rf6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (e0dVar6 = this.s1.a) == null || e0dVar6.from_id == null) {
                                                b = 4;
                                                String X = rf6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    nr3 nr3Var2 = new nr3();
                                                    nr3Var2.b = pm.M(1.5f);
                                                    nr3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(nr3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) rf6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                ae0 ae0Var2 = new ae0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(ae0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = nth.n(this.s1.a.from_id);
                                                int i12 = this.g2;
                                                if (n > 0) {
                                                    s8d b24 = gg7.w1(i12).b2(Long.valueOf(n));
                                                    ae0Var2.e(b24);
                                                    spannableStringBuilder3.append((CharSequence) iif.r(b24));
                                                } else {
                                                    iqb O04 = gg7.w1(i12).O0(Long.valueOf(-n));
                                                    ae0Var2.b(O04);
                                                    if (O04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) O04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new h00(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                nr3 nr3Var3 = new nr3();
                                                nr3Var3.b = pm.M(1.5f);
                                                nr3Var3.c = 5.0f;
                                                spannableString6.setSpan(nr3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) rf6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    wj5Var = this.j0;
                                    if (wj5Var != null) {
                                    }
                                    wj5Var2 = this.k0;
                                    if (wj5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            wj5Var = this.j0;
                            if (wj5Var != null) {
                            }
                            wj5Var2 = this.k0;
                            if (wj5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        wb8 wb8Var9 = this.s1;
                        e0dVar8 = wb8Var9.a;
                        if (e0dVar12 == e0dVar8 && s8bVar8 == wb8Var9.b) {
                        }
                        this.s1.l();
                        wb8Var = this.s1;
                        if ((!wb8Var.g || e0dVar12 != wb8Var.a) && (tb8Var = this.u1) != null) {
                            efb efbVar10 = ((web) tb8Var).d;
                            efbVar10.c1 = false;
                            efbVar10.U();
                        }
                        wb8 wb8Var10 = this.s1;
                        z8 = (wb8Var10.f || (efbVar2 = this.n0) == null || (id6Var3 = efbVar2.E0) == null || !wb8Var10.i(id6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            wa8 wa8Var5 = this.F1;
                            if (wa8Var5 != null) {
                                wa8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                                this.F1.P2();
                            }
                            b0(true);
                        }
                        linearLayout = this.K1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.j1 || this.s1.f) && !this.k1) ? 8 : 0);
                        }
                        if (this.G2) {
                            n0();
                            k0();
                            this.E2.setVisibility(0);
                            this.F2.setVisibility(0);
                            this.y2 = false;
                            this.x2 = false;
                            this.w2 = false;
                            wa8 wa8Var6 = this.F1;
                            if (wa8Var6 != null) {
                                wa8Var6.setVisibility(8);
                            }
                            za8 za8Var = this.A1;
                            if (za8Var != null) {
                                za8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            iqb O05 = this.f1 < j ? gg7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
                            if (this.s1.f) {
                                if (this.F1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.F1.setVisibility(0);
                            } else {
                                if ((iif.C(this.f1) || u0()) && (wa8Var2 = this.F1) != null) {
                                    wa8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (gd2.q(O05) || gd2.s0(O05)))) && (wa8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    wa8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            wa8 wa8Var7 = this.F1;
                            if (wa8Var7 != null) {
                                wa8Var7.setOnSendButtonLongClick(this.s1.f ? new na8(this, b3) : null);
                                wa8 wa8Var8 = this.F1;
                                boolean z23 = this.s1.f;
                                p0(true);
                                wa8Var8.b2(z23);
                                this.F1.i2(this.s1.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                            }
                            if (this.j1 && this.K1 == null) {
                                j0();
                            }
                            if (this.K1 != null) {
                                if (this.j1 || this.k1) {
                                    Y0();
                                }
                                this.K1.setVisibility(((!this.j1 || this.s1.f) && !this.k1) ? 8 : 0);
                            }
                            wa8 wa8Var9 = this.F1;
                            if (wa8Var9 != null) {
                                wa8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            za8 za8Var2 = this.A1;
                            if (za8Var2 != null) {
                                za8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (iif.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                s47 s47Var = this.F2;
                                if (s47Var != null) {
                                    s47Var.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        wz1Var = this.G1;
                        if (wz1Var != null) {
                            wa8 wa8Var10 = this.F1;
                            wz1Var.setVisibility((wa8Var10 == null || wa8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        ln2Var = this.B1;
                        if (ln2Var != null) {
                            ln2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        kn7Var = this.E1;
                        if (kn7Var != null) {
                            if (!this.G2) {
                                wb8 wb8Var11 = this.s1;
                                if (wb8Var11.f && (id6Var2 = id6.Q) != null && wb8Var11.i(id6Var2.j())) {
                                    i5 = 0;
                                    kn7Var.setVisibility(i5);
                                    kn7 kn7Var2 = this.E1;
                                    id6 id6Var5 = id6.Q;
                                    kn7Var2.b(id6Var5 == null && id6Var5.r(), true);
                                    kn7 kn7Var3 = this.E1;
                                    id6 id6Var6 = id6.Q;
                                    kn7Var3.a(id6Var6 != null || id6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            kn7Var.setVisibility(i5);
                            kn7 kn7Var22 = this.E1;
                            id6 id6Var52 = id6.Q;
                            kn7Var22.b(id6Var52 == null && id6Var52.r(), true);
                            kn7 kn7Var32 = this.E1;
                            id6 id6Var62 = id6.Q;
                            kn7Var32.a(id6Var62 != null || id6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            kn7 kn7Var4 = this.E1;
                            int M = pm.M((kn7Var4 == null || kn7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        wb8Var2 = this.s1;
                        if (!wb8Var2.f || ((wb8Var2.h == null && wb8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                efb efbVar11 = ((web) this.u1).d;
                                efbVar11.O0 = false;
                                efbVar11.U();
                                tb8 tb8Var2 = this.u1;
                                this.N2 = false;
                                ((web) tb8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            u9b u9bVar = this.o0.e0;
                            wb8 wb8Var12 = this.s1;
                            CharSequence charSequence3 = wb8Var12.h;
                            q9b g2 = wb8Var12.g();
                            q9b e = this.s1.e();
                            if (this.n0.c1) {
                                wb8 wb8Var13 = this.s1;
                                if (!wb8Var13.g && (e0dVar11 = wb8Var13.a) != null && e0dVar11.translated) {
                                    z11 = true;
                                    u9bVar.b(charSequence3, g2, e, z11, e0dVar12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            u9bVar.b(charSequence3, g2, e, z11, e0dVar12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        e0dVar9 = this.s1.a;
                        if (e0dVar9 != null) {
                            mfc mfcVar8 = e0dVar9.media;
                            if (mfcVar8 instanceof ngc) {
                                if (this.p0.q(this.f1, ((ngc) mfcVar8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    wa8 wa8Var11 = this.F1;
                                    if (wa8Var11 != null) {
                                        wa8Var11.R(true);
                                        this.F1.S2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((web) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z24 = this.w2;
                                if (z9) {
                                    if (z24 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    za8 za8Var3 = this.t0;
                                    if (za8Var3 != null) {
                                        za8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = pm.M(40.0f);
                                } else {
                                    if (z24 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    za8 za8Var4 = this.t0;
                                    if (za8Var4 != null) {
                                        za8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
                                    }
                                    this.h0.setVisibility((this.z1 || this.s1.f) ? 8 : 0);
                                }
                                this.h0.requestLayout();
                                this.n0.h1.append(this.f1, i);
                                if (this.o1) {
                                    F0(0L);
                                    X0();
                                    this.I0.b();
                                }
                                this.p0.setLivePlayer(this.n0.E0);
                                this.p1 = 0;
                                if (this.n0.R0 != null && (e0dVar10 = this.s1.a) != null) {
                                    int i13 = e0dVar10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.n0.R0.i.size()) {
                                            z77 z77Var = (z77) this.n0.R0.i.get(i4);
                                            if (z77Var != null && z77Var.j1() == i13) {
                                                this.p1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i14 = this.n1;
                                this.q1 = i14;
                                int i15 = this.e1;
                                this.r1 = i15;
                                if (this.n0.U0) {
                                    this.q1 = (i15 - 1) - i14;
                                }
                                z10 = this.s1.e;
                                c6 c6Var = this.c0;
                                if (z10) {
                                    c6Var.setVisibility(8);
                                } else {
                                    c6Var.setVisibility(0);
                                    this.I2 = this.s1.h() ? 1.0f : 0.5f;
                                    boolean h = this.s1.h();
                                    d79 d79Var = this.d0;
                                    if (h) {
                                        d79Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        c6 c6Var2 = this.c0;
                                        this.n0.getClass();
                                        c6Var2.setContentDescription(rf6.L0(!efb.G1 ? 2131747915 : 2131743262));
                                    } else {
                                        d79Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(rf6.L0(2131747687));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                wb8 wb8Var14 = this.s1;
                                s8bVar5 = wb8Var14.b;
                                if (s8bVar5 == null) {
                                    this.g0.a(this.g1, s8bVar5, z20 && this.F3);
                                } else {
                                    e0d e0dVar21 = wb8Var14.a;
                                    ucb ucbVar = this.g0;
                                    boolean z25 = this.g1;
                                    if (e0dVar21 != null) {
                                        ucbVar.b(z25, e0dVar21, z20 && this.F3);
                                    } else {
                                        ucbVar.b(z25, null, z20 && this.F3);
                                    }
                                }
                                this.F3 = false;
                                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -pm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.U2 = false;
                                    e0d e0dVar22 = this.s1.a;
                                    if (e0dVar22 == null || (qqcVar = e0dVar22.sent_reaction) == null) {
                                        this.i0.setReaction(null);
                                    } else {
                                        this.i0.setReaction(p99.e(qqcVar));
                                    }
                                }
                                s8bVar6 = this.s1.b;
                                if (s8bVar6 == null && s8bVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    cbb cbbVar = this.N1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = cbbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        cbbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z20 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(t43.h).withEndAction(new ka8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                vb8 vb8Var = this.b1;
                                this.n0.getClass();
                                vb8Var.a(efb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    qe4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    u7a.d(this.g2, this.f1, this.s1.a);
                                }
                                yg0 yg0Var = this.S0.b;
                                l8b l8bVar3 = this.n0.R0;
                                yg0Var.setPadding(0, 0, (l8bVar3 != null || l8bVar3.g() == this.r1) ? 0 : pm.M(56.0f), 0);
                                gg7.w1(this.g2).o4.n(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !oia.R && oia.S) {
                                    ka8 ka8Var = new ka8(this, (byte) 3);
                                    this.d3 = ka8Var;
                                    pm.i3(ka8Var, 500L);
                                }
                                wj5Var3 = this.k0;
                                if ((wj5Var3 != null || !wj5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (efb.G1) {
                                        i3 = 0;
                                        if (gg7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                            pm.r(this.u3);
                                            pm.i3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((wb8Var3 = this.s1) != null && wb8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.b0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.s1.f || this.g0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.a0;
                                if (imageView != null) {
                                }
                                imageView2 = this.b0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.p0.q(this.f1, null);
                        this.p0.setVisibility(8);
                        this.G0.invalidate();
                        if (this.u1 != null) {
                            ((web) this.u1).a(this.n1, this.f1);
                        }
                        z9 = this.h1;
                        ImageView imageView32 = this.r0;
                        boolean z242 = this.w2;
                        if (z9) {
                        }
                        this.h0.requestLayout();
                        this.n0.h1.append(this.f1, i);
                        if (this.o1) {
                        }
                        this.p0.setLivePlayer(this.n0.E0);
                        this.p1 = 0;
                        if (this.n0.R0 != null) {
                            int i132 = e0dVar10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.n0.R0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i142 = this.n1;
                        this.q1 = i142;
                        int i152 = this.e1;
                        this.r1 = i152;
                        if (this.n0.U0) {
                        }
                        z10 = this.s1.e;
                        c6 c6Var3 = this.c0;
                        if (z10) {
                        }
                        wb8 wb8Var142 = this.s1;
                        s8bVar5 = wb8Var142.b;
                        if (s8bVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -pm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        s8bVar6 = this.s1.b;
                        if (s8bVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        vb8 vb8Var2 = this.b1;
                        this.n0.getClass();
                        vb8Var2.a(efb.G1, false);
                        if (this.o1) {
                            qe4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        yg0 yg0Var2 = this.S0.b;
                        l8b l8bVar32 = this.n0.R0;
                        yg0Var2.setPadding(0, 0, (l8bVar32 != null || l8bVar32.g() == this.r1) ? 0 : pm.M(56.0f), 0);
                        gg7.w1(this.g2).o4.n(this.s1.a);
                        if (!z) {
                            ka8 ka8Var2 = new ka8(this, (byte) 3);
                            this.d3 = ka8Var2;
                            pm.i3(ka8Var2, 500L);
                        }
                        wj5Var3 = this.k0;
                        if (wj5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (efb.G1) {
                        }
                        i3 = 0;
                        imageView = this.a0;
                        if (imageView != null) {
                        }
                        imageView2 = this.b0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (s8bVar8 != null) {
                }
                wa8Var = this.F1;
                if (wa8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                s8bVar3 = this.s1.b;
                if (s8bVar3 != null) {
                }
                eb8 eb8Var2 = this.G0;
                c41Var = c41.x;
                if (c41Var != null) {
                    c41Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                s8bVar4 = this.s1.b;
                if (s8bVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                wj5Var = this.j0;
                if (wj5Var != null) {
                }
                wj5Var2 = this.k0;
                if (wj5Var2 != null) {
                }
                wb8 wb8Var92 = this.s1;
                e0dVar8 = wb8Var92.a;
                if (e0dVar12 == e0dVar8) {
                }
                this.s1.l();
                wb8Var = this.s1;
                if (!wb8Var.g) {
                }
                efb efbVar102 = ((web) tb8Var).d;
                efbVar102.c1 = false;
                efbVar102.U();
                wb8 wb8Var102 = this.s1;
                if (wb8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                wz1Var = this.G1;
                if (wz1Var != null) {
                }
                ln2Var = this.B1;
                if (ln2Var != null) {
                }
                kn7Var = this.E1;
                if (kn7Var != null) {
                }
                if (this.D1 != null) {
                }
                wb8Var2 = this.s1;
                if (wb8Var2.f) {
                }
                if (this.o1) {
                }
                this.o0.setVisibility(8);
                e0dVar9 = this.s1.a;
                if (e0dVar9 != null) {
                }
                this.p0.q(this.f1, null);
                this.p0.setVisibility(8);
                this.G0.invalidate();
                if (this.u1 != null) {
                }
                z9 = this.h1;
                ImageView imageView322 = this.r0;
                boolean z2422 = this.w2;
                if (z9) {
                }
                this.h0.requestLayout();
                this.n0.h1.append(this.f1, i);
                if (this.o1) {
                }
                this.p0.setLivePlayer(this.n0.E0);
                this.p1 = 0;
                if (this.n0.R0 != null) {
                }
                int i1422 = this.n1;
                this.q1 = i1422;
                int i1522 = this.e1;
                this.r1 = i1522;
                if (this.n0.U0) {
                }
                z10 = this.s1.e;
                c6 c6Var32 = this.c0;
                if (z10) {
                }
                wb8 wb8Var1422 = this.s1;
                s8bVar5 = wb8Var1422.b;
                if (s8bVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -pm.M(44.0f) : 0.0f);
                if (z7) {
                }
                s8bVar6 = this.s1.b;
                if (s8bVar6 == null) {
                }
                if (this.N1 != null) {
                }
                vb8 vb8Var22 = this.b1;
                this.n0.getClass();
                vb8Var22.a(efb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                yg0 yg0Var22 = this.S0.b;
                l8b l8bVar322 = this.n0.R0;
                yg0Var22.setPadding(0, 0, (l8bVar322 != null || l8bVar322.g() == this.r1) ? 0 : pm.M(56.0f), 0);
                gg7.w1(this.g2).o4.n(this.s1.a);
                if (!z) {
                }
                wj5Var3 = this.k0;
                if (wj5Var3 != null) {
                }
                this.n0.getClass();
                if (efb.G1) {
                }
                i3 = 0;
                imageView = this.a0;
                if (imageView != null) {
                }
                imageView2 = this.b0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        e0dVar4 = this.s1.a;
        if (e0dVar4 != null) {
            this.n0.S0 = e0dVar4.id;
        }
        this.n0.r0.A();
        this.C2 = true;
        if (!this.g1) {
        }
        c1(false);
        wb8 wb8Var72 = this.s1;
        e0d e0dVar172 = wb8Var72.a;
        s8b s8bVar92 = wb8Var72.b;
        if ((e0dVar172 == null ? e0dVar172.id : (s8bVar92 == null || (bbbVar = s8bVar92.c) == null) ? 0 : bbbVar.f) == (e0dVar12 == null ? e0dVar12.id : (s8bVar8 == null || (bbbVar2 = s8bVar8.c) == null) ? 0 : bbbVar2.f)) {
        }
        if (z20) {
        }
        efbVar = this.n0;
        if (efbVar != null) {
            i6 = this.t3;
            tybVar = id6Var4.s;
            if (i6 != Math.max(1, tybVar != null ? 0 : tybVar.participants_count)) {
            }
        }
        z7 = false;
        if (s8bVar8 != null) {
        }
        wa8Var = this.F1;
        if (wa8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        s8bVar3 = this.s1.b;
        if (s8bVar3 != null) {
        }
        eb8 eb8Var22 = this.G0;
        c41Var = c41.x;
        if (c41Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        s8bVar4 = this.s1.b;
        if (s8bVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        wj5Var = this.j0;
        if (wj5Var != null) {
        }
        wj5Var2 = this.k0;
        if (wj5Var2 != null) {
        }
        wb8 wb8Var922 = this.s1;
        e0dVar8 = wb8Var922.a;
        if (e0dVar12 == e0dVar8) {
        }
        this.s1.l();
        wb8Var = this.s1;
        if (!wb8Var.g) {
        }
        efb efbVar1022 = ((web) tb8Var).d;
        efbVar1022.c1 = false;
        efbVar1022.U();
        wb8 wb8Var1022 = this.s1;
        if (wb8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        wz1Var = this.G1;
        if (wz1Var != null) {
        }
        ln2Var = this.B1;
        if (ln2Var != null) {
        }
        kn7Var = this.E1;
        if (kn7Var != null) {
        }
        if (this.D1 != null) {
        }
        wb8Var2 = this.s1;
        if (wb8Var2.f) {
        }
        if (this.o1) {
        }
        this.o0.setVisibility(8);
        e0dVar9 = this.s1.a;
        if (e0dVar9 != null) {
        }
        this.p0.q(this.f1, null);
        this.p0.setVisibility(8);
        this.G0.invalidate();
        if (this.u1 != null) {
        }
        z9 = this.h1;
        ImageView imageView3222 = this.r0;
        boolean z24222 = this.w2;
        if (z9) {
        }
        this.h0.requestLayout();
        this.n0.h1.append(this.f1, i);
        if (this.o1) {
        }
        this.p0.setLivePlayer(this.n0.E0);
        this.p1 = 0;
        if (this.n0.R0 != null) {
        }
        int i14222 = this.n1;
        this.q1 = i14222;
        int i15222 = this.e1;
        this.r1 = i15222;
        if (this.n0.U0) {
        }
        z10 = this.s1.e;
        c6 c6Var322 = this.c0;
        if (z10) {
        }
        wb8 wb8Var14222 = this.s1;
        s8bVar5 = wb8Var14222.b;
        if (s8bVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -pm.M(44.0f) : 0.0f);
        if (z7) {
        }
        s8bVar6 = this.s1.b;
        if (s8bVar6 == null) {
        }
        if (this.N1 != null) {
        }
        vb8 vb8Var222 = this.b1;
        this.n0.getClass();
        vb8Var222.a(efb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        yg0 yg0Var222 = this.S0.b;
        l8b l8bVar3222 = this.n0.R0;
        yg0Var222.setPadding(0, 0, (l8bVar3222 != null || l8bVar3222.g() == this.r1) ? 0 : pm.M(56.0f), 0);
        gg7.w1(this.g2).o4.n(this.s1.a);
        if (!z) {
        }
        wj5Var3 = this.k0;
        if (wj5Var3 != null) {
        }
        this.n0.getClass();
        if (efb.G1) {
        }
        i3 = 0;
        imageView = this.a0;
        if (imageView != null) {
        }
        imageView2 = this.b0;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (gg7.w1(this.g2).B2()) {
            rzg.b(this.g2);
            return;
        }
        int i = oia.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        oia.Z = i2;
        oia.R(i2);
        bf bfVar = new bf(0, this.f0, getContext());
        bfVar.setTitle(rf6.M0(2131744303, null));
        bfVar.n(rf6.M0(2131744304, null));
        String M0 = rf6.M0(2131746276, null);
        eg egVar = new eg(runnable, (byte) 15);
        bfVar.p0 = M0;
        bfVar.q0 = egVar;
        String M02 = rf6.M0(2131752532, null);
        h58 h58Var = new h58((byte) 7);
        bfVar.r0 = M02;
        bfVar.s0 = h58Var;
        bfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0() {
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
        e0d e0dVar;
        ArrayList<TLRPC.PhotoSize> arrayList6;
        int i3;
        String str2;
        e0d e0dVar2;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int max = (int) (Math.max(pm.f1().x, pm.f1().y) / pm.p);
        String p = of4.p(max, max, "_");
        ArrayList arrayList11 = this.v3;
        arrayList11.clear();
        ArrayList arrayList12 = this.w3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.L0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((l89) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.n1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.J0;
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
                ArrayList arrayList14 = this.a1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.Z0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((s8b) arrayList14.get(i - arrayList2.size()), imageReceiver, p);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    e0d e0dVar3 = (e0d) arrayList2.get(i);
                    long j = this.f1;
                    e0dVar3.dialogId = j;
                    s8b s = this.w1.s(j, e0dVar3);
                    if (s != null) {
                        K0(s, imageReceiver, p);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        e0dVar = e0dVar3;
                    } else {
                        mfc mfcVar = e0dVar3.media;
                        int i10 = (mfcVar == null || !z77.Y4(lvd.b(mfcVar))) ? i5 : 1;
                        String str3 = e0dVar3.attachPath;
                        mfc mfcVar2 = e0dVar3.media;
                        int i11 = i10;
                        if (str3 != null) {
                            if (mfcVar2 == null) {
                                i11 = str3.toLowerCase().endsWith(".mp4");
                            }
                            String str4 = e0dVar3.attachPath;
                            if (i11 != 0) {
                                str2 = null;
                                arrayList3 = arrayList11;
                                i2 = i7;
                                arrayList4 = arrayList12;
                                e0dVar2 = e0dVar3;
                                arrayList5 = arrayList;
                                i3 = i5;
                                imageReceiver.W(tq5.g(str4), p.concat("_pframe"), tq5.g(e0dVar3.firstFramePath), p, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                e0dVar2 = e0dVar3;
                                String str5 = p;
                                imageReceiver.X(tq5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                p = str5;
                            }
                            str = str2;
                            e0dVar = e0dVar2;
                            i4 = i3;
                        } else {
                            arrayList3 = arrayList11;
                            arrayList4 = arrayList12;
                            boolean z = i5;
                            arrayList5 = arrayList;
                            i2 = i7;
                            ImageReceiver imageReceiver2 = imageReceiver;
                            if (i10 != 0) {
                                TLRPC.PhotoSize y = le4.y(lvd.b(mfcVar2).thumbs, 1000, z, null, z);
                                tq5 c = tq5.c(t8b.B(this.g2, e0dVar3));
                                String concat = p.concat("_pframe");
                                tq5 d = tq5.d(y, lvd.b(e0dVar3.media));
                                e0dVar = e0dVar3;
                                str = null;
                                imageReceiver2.W(c, concat, d, p, null, null, null, 0L, null, e0dVar, 0);
                                i4 = z;
                            } else {
                                str = null;
                                e0dVar = e0dVar3;
                                TLRPC.Photo photo = mfcVar2 != null ? mfcVar2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize y2 = le4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    le4.w(800, photo.sizes);
                                    imageReceiver2.W(null, null, tq5.j(y2, photo), p, null, null, null, 0L, null, e0dVar, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    mfc mfcVar3 = e0dVar.media;
                    if (mfcVar3 == null || !z77.Y4(lvd.b(mfcVar3))) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = t8b.B(this.g2, e0dVar);
                        if (e0dVar.fileReference == 0) {
                            e0dVar.fileReference = le4.I(this.g2).H(e0dVar);
                        }
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("?account=");
                            sb.append(this.g2);
                            sb.append("&id=");
                            sb.append(B.id);
                            sb.append("&hash=");
                            sb.append(B.access_hash);
                            sb.append("&dc=");
                            sb.append(B.dc_id);
                            sb.append("&size=");
                            sb.append(B.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(B.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(e0dVar.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(le4.D(B), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(e0dVar.id);
                            sb.append("&did=");
                            sb.append(e0dVar.dialogId);
                            String sb2 = sb.toString();
                            arrayList7 = arrayList3;
                            try {
                                arrayList7.add(Uri.parse("tg://" + le4.t(str, B) + sb2));
                                arrayList8 = arrayList4;
                                try {
                                    arrayList8.add(B);
                                    i7 = i2;
                                    if (i7 == 1) {
                                        try {
                                            if ((ps3.b() >= 3000000 ? true : i4) != false) {
                                                le4.I(this.g2).a0(B, e0dVar, 1, 1);
                                            }
                                        } catch (UnsupportedEncodingException e) {
                                            e = e;
                                            e.printStackTrace();
                                            if (e0dVar.media_areas != null) {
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
                                } catch (UnsupportedEncodingException e2) {
                                    e = e2;
                                    i7 = i2;
                                }
                            } catch (UnsupportedEncodingException e3) {
                                e = e3;
                                i7 = i2;
                                arrayList8 = arrayList4;
                                e.printStackTrace();
                                if (e0dVar.media_areas != null) {
                                }
                                arrayList9 = arrayList5;
                                i7++;
                                ArrayList arrayList1322 = arrayList7;
                                i5 = i4;
                                arrayList11 = arrayList1322;
                                arrayList12 = arrayList8;
                                arrayList = arrayList9;
                            }
                        } catch (UnsupportedEncodingException e4) {
                            e = e4;
                            arrayList7 = arrayList3;
                        }
                    }
                    if (e0dVar.media_areas != null) {
                        int i12 = i4;
                        while (i12 < e0dVar.media_areas.size()) {
                            if (e0dVar.media_areas.get(i12) instanceof bac) {
                                bac bacVar = (bac) e0dVar.media_areas.get(i12);
                                l89 l89Var = new l89(this);
                                l89Var.e(p99.e(bacVar.reaction));
                                l89Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(l89Var);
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
                ImageReceiver imageReceiver3 = this.K0;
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
                    ArrayList arrayList142 = this.a1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.Z0;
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
        web webVar = (web) this.u1;
        efb efbVar = webVar.d;
        if (oia.j() && oia.b()) {
            boolean z2 = efbVar.K0;
            ArrayList arrayList17 = efbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((dfb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                dfb dfbVar = new dfb(efbVar, efbVar.G0, efbVar.F0);
                dfbVar.setOnSeekUpdate(new q8b(webVar, dfbVar, (byte) 24));
                dfbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                dfbVar.document = document;
                if (document != null) {
                    yf4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = yf4.L;
                }
                dfbVar.preparePlayer(uri, efb.G1, efb.E1);
                arrayList17.add(dfbVar);
                if (arrayList17.size() > 2) {
                    ((dfb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i2 = false;
        this.z2 = true;
        this.f3 = false;
        this.h1 = false;
        this.i1 = false;
        long j = this.f1;
        ub8 ub8Var = this.S0;
        nd0 nd0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == zhf.h(this.g2).e();
            s8d b2 = gg7.w1(this.g2).b2(Long.valueOf(this.f1));
            nrc R2 = gg7.w1(this.g2).R2(this.f1);
            this.j1 = !zhf.h(this.g2).p() && (R2 instanceof qrc);
            this.l1 = nth.j(R2);
            nd0Var.p(b2);
            ub8Var.a.getImageReceiver().S(b2, nd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = n21.a;
            }
            iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = gd2.V(O0);
            this.i1 = !V;
            if (!V && gg7.w1(this.g2).P0(-this.f1) == null) {
                wi7.c0(this.g2).J0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !gd2.q(O0);
            this.l1 = gg7.w1(this.g2).Q1(this.f1);
            nd0Var.o(O0);
            ub8Var.a.getImageReceiver().S(O0, nd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            t8b t8bVar = this.w1;
            long j2 = this.f1;
            bm6 bm6Var = t8bVar.m;
            gsf gsfVar = (gsf) bm6Var.f(j2);
            if (gsfVar == null) {
                gsfVar = new gsf(t8bVar.a, j2, t8bVar);
                bm6Var.k(j2, gsfVar);
            }
            gsfVar.b(true);
        }
        b1();
        this.n1 = i;
        if (i < 0) {
            this.n1 = 0;
        }
        this.A0 = 0L;
        this.C0 = false;
        this.m3 = null;
        this.n3 = null;
        boolean z2 = this.h1;
        eb8 eb8Var = this.G0;
        efb efbVar = this.n0;
        int i2 = 8;
        wb8 wb8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || wb8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                iqb O02 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                wa8 wa8Var = this.F1;
                if (wb8Var.f || (!u0() && this.i1 && (gd2.q(O02) || gd2.s0(O02)))) {
                    i2 = 0;
                }
                wa8Var.setVisibility(i2);
                wa8 wa8Var2 = this.F1;
                boolean z3 = wb8Var.f;
                p0(true);
                wa8Var2.b2(z3);
                this.F1.i2(wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                xv3 editField = this.F1.getEditField();
                long j3 = this.f1;
                e0d e0dVar = wb8Var.a;
                efbVar.getClass();
                editField.setText(efb.y(j3, e0dVar));
                this.F1.T1(this.g2, this.f1);
                this.F1.K2(O02, null);
            }
            wo woVar = this.u0;
            j63 j63Var = this.f0;
            if (woVar == null) {
                wo woVar2 = new wo(false, false, false);
                this.u0 = woVar2;
                za8 za8Var = this.h0;
                woVar2.setCallback(za8Var);
                this.u0.u(j63Var.h(ave.A6));
                this.u0.w(pm.M(14.0f));
                this.w0 = new un(za8Var);
            }
            za8 za8Var2 = this.t0;
            if (za8Var2 != null && this.v0 == null) {
                wo woVar3 = new wo(false, false, false);
                this.v0 = woVar3;
                woVar3.setCallback(za8Var2);
                this.v0.u(j63Var.h(ave.A6));
                this.v0.w(pm.M(14.0f));
                this.x0 = new un(za8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            eb8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = wb8Var.f;
            za8 za8Var3 = this.A1;
            if (z4) {
                za8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                za8Var3.setVisibility(0);
                wa8 wa8Var3 = this.F1;
                if (wa8Var3 != null) {
                    wa8Var3.setVisibility(8);
                }
            }
            wa8 wa8Var4 = this.F1;
            if (wa8Var4 != null) {
                boolean z5 = wb8Var.f;
                p0(true);
                wa8Var4.b2(z5);
                this.F1.i2(wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(efbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (efbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (efbVar.S0 < ((Integer) c50.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((e0d) arrayList2.get(i3)).justUploaded || ((e0d) arrayList2.get(i3)).id > this.w1.f.get(this.f1)) {
                                this.n1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.n1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            eb8Var.invalidate();
            invalidate();
        } else {
            if (this.F1 == null) {
                f0();
            }
            if (this.j1 && this.K1 == null) {
                j0();
            }
            if (this.K1 != null) {
                if (this.j1 || this.k1) {
                    Y0();
                }
                this.K1.setVisibility(((!this.j1 || wb8Var.f) && !this.k1) ? 8 : 0);
            }
            cbb cbbVar = this.N1;
            if (cbbVar != null) {
                cbbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            wa8 wa8Var5 = this.F1;
            if (wa8Var5 != null) {
                wa8Var5.setVisibility((u0() || iif.C(this.f1)) ? 8 : 0);
                wa8 wa8Var6 = this.F1;
                boolean z6 = wb8Var.f;
                p0(true);
                wa8Var6.b2(z6);
                this.F1.i2(wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                xv3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                e0d e0dVar2 = wb8Var.a;
                efbVar.getClass();
                editField2.setText(efb.y(j4, e0dVar2));
                this.F1.T1(this.g2, this.f1);
                t8d c2 = gg7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.K2(null, c2);
                } else {
                    gg7.w1(this.g2).i3(gg7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            za8 za8Var4 = this.A1;
            if (za8Var4 != null) {
                za8Var4.setVisibility(8);
            }
            eb8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(rf6.M0(2131748459, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(rf6.M0(this.i1 ? 2131744079 : 2131743907, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(rf6.M0(2131743906, null));
        }
    }

    public final void Z() {
        ib8 ib8Var = this.o0;
        if (ib8Var.c0.w()) {
            ib8Var.c0.e(false);
        }
    }

    public final void Z0() {
        qnc qncVar;
        int i;
        ArrayList arrayList = this.d1;
        efb efbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((s8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == efbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(efbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (efbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (efbVar.S0 < ((Integer) c50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = efbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !efbVar.Q0 && (qncVar = this.Y0) != null && qncVar.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((e0d) arrayList3.get(i4)).id > this.Y0.max_read_id) {
                        this.n1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.n1 == -1) {
            this.n1 = 0;
        }
    }

    public final void a0() {
        if (this.o1) {
            ((web) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(efb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(rf6.M0(2131742983, null));
            } else if (Math.abs(efb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(rf6.M0(2131742985, null));
            } else if (Math.abs(efb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(rf6.M0(2131742986, null));
            } else if (Math.abs(efb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(rf6.M0(2131742987, null));
            } else {
                float abs = Math.abs(efb.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(rf6.M0(2131742984, null));
                } else {
                    c8Var2.setSubtext(rf6.a0(null, null, 2131742988, dsa.a(efb.E1).concat("x")));
                }
            }
        }
        this.g3.N(z, efb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            ka8 ka8Var = this.s3;
            pm.r(ka8Var);
            b0d b0dVar = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            wb8 wb8Var = this.s1;
            if ((z2 && !wb8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.d2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.d2(n2b.c1(rf6.a0(null, null, 2131743339, rf6.E(this.l1, ','))), z);
                return;
            }
            if (!wb8Var.f && b0dVar != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = b0dVar.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(rf6.a0(null, null, 2131744306, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    wa8 wa8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = rf6.a0(null, null, 2131744306, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        wa8Var.e = a0;
                        wa8Var.f = format;
                        wa8Var.G2(z);
                    } else {
                        wa8Var.d2(rf6.a0(null, null, 2131744307, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    pm.i3(ka8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = wb8Var.f;
            wa8 wa8Var2 = this.F1;
            if (!z3) {
                wa8Var2.d2(rf6.M0(this.i1 ? 2131745779 : 2131745784, null), z);
                return;
            }
            long starsPrice = wa8Var2.getStarsPrice();
            wa8 wa8Var3 = this.F1;
            if (starsPrice <= 0) {
                wa8Var3.d2(rf6.M0(2131751928, null), z);
                return;
            }
            wa8Var3.d2(n2b.h1(false, rf6.a0(null, null, 2131751927, rf6.E((int) starsPrice, ',')), this.F1.r7), z);
            fn2 fn2Var = this.F1.r7[0];
            if (fn2Var != null) {
                fn2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        qnc x;
        l8b l8bVar;
        e0d e0dVar;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        efb efbVar = this.n0;
        if (!efbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (l8bVar = efbVar.R0) != null) {
                if (l8bVar instanceof f8b) {
                    arrayList3.clear();
                    ArrayList E = gg7.w1(this.g2).S1().E(this.f1);
                    String str = ((f8b) efbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            s8b s8bVar = (s8b) E.get(i2);
                            bbb bbbVar = s8bVar.c;
                            if (bbbVar != null && !bbbVar.g && TextUtils.equals(bbbVar.K0, str)) {
                                arrayList3.add(s8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    z77 f = efbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (e0dVar = f.l) != null) {
                        arrayList.add(e0dVar);
                    }
                }
            } else if (efbVar.R0 != null) {
                while (i < efbVar.R0.i.size()) {
                    arrayList.add(((z77) efbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                qnc qncVar = efbVar.T0;
                if (qncVar == null || nth.n(qncVar.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = efbVar.T0;
                    this.Y0 = x;
                }
                this.h2 = 0;
                if (x != null) {
                    this.h2 = x.stories.size();
                    arrayList.addAll(this.Y0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.w1.E(this.f1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!efbVar.V0) {
            arrayList.add(efbVar.W0);
        }
        this.e1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.W2) {
            if (this.V2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.c2;
            c99 c99Var = this.V2;
            if (i > 0) {
                pm.x1(c99Var.getReactionsWindow().c);
                return true;
            }
            c99Var.getReactionsWindow().d();
            return true;
        }
        cb8 cb8Var = this.N0;
        if (cb8Var != null) {
            wj5 wj5Var = cb8Var.c;
            if (wj5Var != null) {
                wj5Var.f(true);
                cb8Var.c = null;
            }
            cb8Var.b = null;
            cb8Var.invalidate();
            cb8Var.b(false);
        }
        ib8 ib8Var = this.o0;
        if (ib8Var.c0.w()) {
            ib8Var.c0.e(false);
            return true;
        }
        wj5 wj5Var2 = this.j0;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        wj5 wj5Var3 = this.k0;
        if (wj5Var3 != null) {
            wj5Var3.f(true);
        }
        xj5 xj5Var = this.A2;
        if (xj5Var != null) {
            xj5Var.a();
        }
        sb8 sb8Var = this.X0;
        if (sb8Var != null && sb8Var.a) {
            sb8Var.a();
            return true;
        }
        wa8 wa8Var = this.F1;
        if (wa8Var != null && wa8Var.c1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.V = rf6.M0(2131751318, null);
                bfVar.X = rf6.M0(2131751319, null);
            } else {
                bfVar.V = rf6.M0(2131751315, null);
                bfVar.X = rf6.M0(2131751316, null);
            }
            alertDialog$Builder.j(rf6.M0(2131751317, null), new ia8(this, b));
            alertDialog$Builder.g(rf6.M0(2131751694, null), null);
            ((web) this.u1).h(bfVar);
            return true;
        }
        c99 c99Var2 = this.J1;
        if (c99Var2 != null && c99Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        wa8 wa8Var2 = this.F1;
        if (wa8Var2 != null && wa8Var2.a1()) {
            int i2 = this.c2;
            wa8 wa8Var3 = this.F1;
            if (i2 > 0) {
                pm.x1(wa8Var3.getEmojiView());
                return true;
            }
            wa8Var3.Q0();
            return true;
        }
        if (getKeyboardHeight() < pm.M(20.0f)) {
            if (ib8Var.getVisibility() != 0 || ib8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            ib8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        wa8 wa8Var4 = this.F1;
        if (wa8Var4 != null) {
            long j = this.f1;
            e0d e0dVar = this.s1.a;
            Editable editText = wa8Var4.getEditText();
            this.n0.getClass();
            efb.N(j, e0dVar, editText);
        }
        pm.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        nz1 nz1Var;
        boolean z2;
        int i2;
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if (e0dVar == null) {
            e0dVar = wb8Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (e0dVar == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            x0d x0dVar = e0dVar.views;
            efb efbVar = this.n0;
            za8 za8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (x0dVar == null || x0dVar.views_count <= 0) {
                    this.e2.setText(efbVar.R0 == null ? rf6.M0(2131747659, null) : rf6.M0(2131747658, null));
                    this.e2.setTranslationX(pm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= e0dVar.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject f2 = gg7.w1(this.g2).f2(e0dVar.views.recent_viewers.get(i4).longValue());
                        if (f2 != null) {
                            this.f2.b(i5, this.g2, f2);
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
                        nz1Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        nz1Var.b(i6, this.g2, null);
                        i6++;
                    }
                    nz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.H(',', "Views", e0dVar.views.views_count));
                    if (e0dVar.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        fn2 fn2Var = new fn2(R.drawable.mini_views_likes, 0);
                        fn2Var.y = -53704;
                        fn2Var.n = pm.M(0.2f);
                        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(e0dVar.views.reactions_count));
                    }
                    if (e0dVar.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        fn2 fn2Var2 = new fn2(R.drawable.mini_repost_story, 0);
                        fn2Var2.y = -14161823;
                        fn2Var2.n = pm.M(0.2f);
                        spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(e0dVar.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    nz1 nz1Var2 = this.f2;
                    if (i5 == 0) {
                        nz1Var2.setVisibility(8);
                        this.e2.setTranslationX(pm.M(16.0f));
                    } else {
                        nz1Var2.setVisibility(0);
                        this.e2.setTranslationX(pm.M(10.0f) + vp1.i(i5, 1, pm.M(20.0f), pm.M(24.0f) + pm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                za8Var.getLayoutParams().width = pm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (x0dVar == null) {
                x0dVar = new y0d();
                e0dVar.views = x0dVar;
            }
            if (x0dVar.views_count <= 0) {
                x0dVar.views_count = 1;
            }
            wo woVar = this.v0;
            if (woVar == null || (i2 = x0dVar.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                woVar.t(Integer.toString(i2), z && this.z0, true);
                this.z0 = true;
            }
            int i7 = e0dVar.views.reactions_count;
            if (i7 > 0) {
                this.u0.t(Integer.toString(i7), z && this.y0, true);
                this.y0 = true;
                z2 = true;
            } else {
                this.y0 = false;
                z2 = false;
            }
            if (!z) {
                this.w0.f(true, z2 ? 1.0f : 0.0f);
                un unVar = this.x0;
                if (unVar != null) {
                    unVar.f(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (gd2.q(O0) || gd2.s0(O0))) && e0dVar.views.views_count > 0) {
                this.e2.setText(efbVar.R0 == null ? rf6.M0(2131747659, null) : rf6.M0(2131747658, null));
                this.e2.setTranslationX(pm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) pm.p0(e0dVar.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            za8Var.getLayoutParams().width = (int) (pm.M(40.0f) + (this.y0 ? this.u0.d + pm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = pm.M(40.0f) + za8Var.getLayoutParams().width;
            za8 za8Var2 = this.t0;
            if (za8Var2 != null) {
                za8Var2.getLayoutParams().width = (int) (pm.M(40.0f) + (this.z0 ? this.v0.d + pm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += za8Var2.getLayoutParams().width;
                za8Var2.requestLayout();
            }
            this.A1.requestLayout();
            za8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            e0d e0dVar2 = wb8Var.a;
            cb8 cb8Var = this.N0;
            if (e0dVar2 == null) {
                cb8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < cb8Var.getChildCount(); i8++) {
                if (cb8Var.getChildAt(i8) instanceof wcb) {
                    ((wcb) cb8Var.getChildAt(i8)).c(e0dVar2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            l51 l51Var = new l51(this, getContext(), this.f0);
            this.m2 = l51Var;
            l51Var.g3 = new ej4(this, (byte) 22);
            l51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.C0();
            l51 l51Var2 = this.m2;
            l51Var2.a1 = true;
            l51Var2.u0();
            l51 l51Var3 = this.m2;
            l51Var3.b1 = new b12(this, (byte) 1);
            l51Var3.i0().setText(this.F1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void d1() {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb8.d1():void");
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        id6 id6Var;
        int i3 = ws7.E5;
        efb efbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == ws7.G5 && efbVar.R0 == objArr[0])) {
            tb8 tb8Var = this.u1;
            if (tb8Var == null || !((web) tb8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((web) this.u1).j();
                        return;
                    }
                    int i4 = this.n1;
                    ArrayList arrayList = this.Z0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.a1;
                    if (i4 >= arrayList2.size() + size) {
                        this.n1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.g1 || this.h1) {
                        c1(true);
                    }
                }
                qnc qncVar = efbVar.T0;
                if (qncVar != null) {
                    this.w1.U(qncVar, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        t8b t8bVar = this.w1;
                        qnc x = t8bVar.x(j);
                        if (x == null) {
                            x = t8bVar.y(j);
                            z = true;
                        }
                        t8bVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !oia.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.s3) {
            W0(false);
            return;
        }
        if (i == ws7.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == ws7.M5) {
            b0(true);
            return;
        }
        if (i == ws7.e3) {
            ez n = gg7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            wv0 wv0Var = new wv0(this, (byte) 9);
            Context X = pm.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((web) this.u1).h(new z76(n.b(), this.g2, null, X, wv0Var));
            return;
        }
        if (i == ws7.o3) {
            nrc R2 = gg7.w1(this.g2).R2(this.f1);
            boolean z2 = this.f1 >= 0 && !zhf.h(this.g2).p() && (R2 instanceof qrc);
            if (this.j1 == z2 && this.l1 == nth.j(R2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = nth.j(R2);
            W0(false);
            b0(true);
            return;
        }
        if (i == ws7.V) {
            Object obj = objArr[0];
            if ((obj instanceof lqb) && this.f1 == (-((lqb) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != ws7.H2) {
            if (i == ws7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (efbVar == null || (id6Var = efbVar.E0) == null || id6Var.j() != longValue) {
            return;
        }
        W0(false);
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.R(true);
            this.F1.Q2(true);
            b0(true);
        }
        ra8 ra8Var = this.p0;
        if (ra8Var != null) {
            id6 id6Var2 = ra8Var.T;
            if (ra8Var.L != (id6Var2 != null ? id6Var2.m() : 0L)) {
                ra8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rw1 rw1Var;
        Canvas canvas2;
        wo woVar;
        wo woVar2;
        d1();
        if (this.h1 && (woVar2 = this.u0) != null) {
            woVar2.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        if (this.h1 && (woVar = this.v0) != null) {
            woVar.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        za8 za8Var = this.h0;
        if (z) {
            float measuredWidth = (za8Var.getMeasuredWidth() / 2.0f) + za8Var.getX() + linearLayout.getX();
            float measuredHeight = (za8Var.getMeasuredHeight() / 2.0f) + za8Var.getY() + linearLayout.getY();
            int M = pm.M(24.0f);
            float f = M / 2.0f;
            float V1 = pm.V1(this.a3, measuredWidth - f, t43.g.getInterpolation(this.Z2));
            float V12 = pm.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = pm.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                en enVar = this.S2;
                if (enVar != null) {
                    float f2 = Y1;
                    enVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (za8Var.getMeasuredWidth() / 2.0f) + za8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (za8Var.getMeasuredHeight() / 2.0f) + za8Var.getY() + linearLayout.getY();
            int M2 = pm.M(120.0f);
            if (this.T2) {
                gn gnVar = this.Q2;
                if (gnVar != null) {
                    float f4 = M2 / 2.0f;
                    gnVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.Q2.b(canvas);
                    if (this.Q2.c()) {
                        this.Q2.d(this);
                        this.Q2 = null;
                        this.U2 = false;
                    }
                } else {
                    this.U2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.g0(f7, f8, f5, f5);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            }
        }
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            rw1 rw1Var2 = wa8Var.q2;
            rw1 rw1Var3 = wa8Var.r2;
            if (wa8Var.getAlpha() == 0.0f || (rw1Var = wa8Var.i1) == null || rw1Var.getParent() == null || wa8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(wa8Var.i1.getX() + rw1Var2.getX() + rw1Var3.getX() + wa8Var.getX(), wa8Var.i1.getY() + rw1Var2.getY() + rw1Var3.getY() + wa8Var.getY());
            if (wa8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, wa8Var.getMeasuredWidth(), wa8Var.getMeasuredHeight(), (int) (wa8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            wa8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k45 k45Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        wa8 wa8Var = this.F1;
        Paint paint = this.R1;
        za8 za8Var = this.h0;
        vb8 vb8Var = this.b1;
        if (view == wa8Var) {
            float f = this.U1;
            wb8 wb8Var = this.s1;
            if (f > 0.0f && !wb8Var.f) {
                vb8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vb8Var.l);
            }
            RectF rectF = vb8Var.h;
            RectF rectF2 = vb8Var.i;
            RectF rectF3 = vb8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + pm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = pm.M(40.0f);
            if (wb8Var.f) {
                M = pm.M(46.0f);
                M2 = pm.M(46.0f);
                kn7 kn7Var = this.E1;
                if (kn7Var != null && kn7Var.getVisibility() == 0) {
                    M2 += pm.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += pm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += pm.M(46.0f);
                }
                if (za8Var != null && za8Var.getVisibility() == 0) {
                    M2 = (M2 - pm.M(40.0f)) + za8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(pm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f)) - pm.M(38.0f), (getMeasuredWidth() - pm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(of4.A(1.0f, this.U1, -pm.M(2.0f), this.F1.getMeasuredHeight() > pm.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - pm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = pm.M(50.0f) / 2.0f;
            pm.Z1(this.U1, rectF2, vb8Var.h, rectF3);
            cn0 cn0Var = this.P1;
            if (cn0Var != null) {
                cn0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                cn0Var.s(M3);
                cn0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                cn0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.U1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (wa8Var != null && wa8Var.b1(view)) {
                float M4 = pm.M(30.0f);
                RectF rectF4 = vb8Var.k;
                RectF rectF5 = vb8Var.k;
                rectF4.set(0.0f, view.getY() + pm.M(1.0f), getWidth(), pm.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                cn0 cn0Var2 = this.Q1;
                if (cn0Var2 != null) {
                    cn0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    cn0Var2.t(M4, M4, M4, M4);
                    cn0Var2.setAlpha(ws7.d4);
                    cn0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (za8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - pm.M(18.0f));
                } else {
                    eb8 eb8Var = this.G0;
                    if (view == eb8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k45Var = this.k3) != null && !k45Var.r) {
                        RecordingCanvas j2 = k45Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(en2.f(0.2f, -16777216, -1));
                        j2.translate(eb8Var.getX(), eb8Var.getY());
                        view.draw(j2);
                        k45Var.k();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - pm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        ln2 ln2Var = new ln2(getContext(), this.l3);
        this.B1 = ln2Var;
        ln2Var.setOnClickListener(new la8(this, (byte) 5));
        addView(this.B1, g2i.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        j63 j63Var = this.f0;
        wa8 wa8Var = new wa8(this, pm.X(getContext()), this, new vv0(j63Var, (byte) 4));
        this.F1 = wa8Var;
        xv3 editField = wa8Var.getEditField();
        editField.getClass();
        ov3 ov3Var = new ov3(editField, (byte) 0);
        editField.x0 = ov3Var;
        ov3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        ov3 ov3Var2 = new ov3(editField, (byte) 1);
        editField.y0 = ov3Var2;
        ov3Var2.b = 5;
        ov3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new fx6((Object) this, (byte) 9));
        setDelegate(this.F1);
        wa8 wa8Var2 = this.F1;
        wa8Var2.l6 = false;
        wa8Var2.m6 = true;
        if (this.s1.f) {
            wa8Var2.N1(false, false, false);
        } else {
            wa8Var2.N1(true, true, false);
        }
        this.F1.updateColors();
        wa8 wa8Var3 = this.F1;
        wa8Var3.n6 = true;
        addView(wa8Var3, g2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.Q2(false);
        }
        this.F1.y3 = this.d2;
        y40 y40Var = this.q2;
        ((ArrayList) y40Var.g).add(this.G0);
        ((ArrayList) y40Var.g).add(this);
        if (this.E0) {
            this.F1.q1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        wz1 wz1Var = new wz1(getContext(), j63Var, this.l3, this.j3);
        this.G1 = wz1Var;
        wz1Var.setOnClickListener(new ia8(this, (byte) 2));
        addView(this.G1, g2i.e(57, ws7.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        cbb cbbVar = new cbb(getContext(), this.f0);
        this.N1 = cbbVar;
        cbbVar.setOnClickListener(new la8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.d1;
    }

    public long getCurrentPeer() {
        return this.f1;
    }

    public int getListPosition() {
        return this.p1;
    }

    public Bitmap getPlayingBitmap() {
        eb8 eb8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(eb8Var.getWidth(), eb8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public t8b getStoriesController() {
        return gg7.w1(this.g2).S1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<e0d> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        if (this.E1 != null || getContext() == null) {
            return;
        }
        kn7 kn7Var = new kn7(getContext(), this.l3);
        this.E1 = kn7Var;
        kn7Var.setOnClickListener(new la8(this, (byte) 9));
        kn7 kn7Var2 = this.E1;
        id6 id6Var = id6.Q;
        boolean z = true;
        kn7Var2.b(id6Var != null && id6Var.r(), false);
        kn7 kn7Var3 = this.E1;
        id6 id6Var2 = id6.Q;
        if (id6Var2 != null && !id6Var2.J) {
            z = false;
        }
        kn7Var3.a(z, false);
        addView(this.E1, g2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new e18(getContext(), this.g2);
        f18 f18Var = new f18(getContext(), this.C1, this.l3);
        this.D1 = f18Var;
        f18Var.setOnClickListener(new la8(this, (byte) 10));
        this.D1.setOnLongClickListener(new na8(this, (byte) 1));
        addView(this.D1, g2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, g2i.d(ws7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.K1 != null) {
            return;
        }
        if (this.F1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.K1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.L1 = textView;
        textView.setTextColor(-8026747);
        this.L1.setTextSize(1, 16.0f);
        this.L1.setText(rf6.M0(this.i1 ? 2131744079 : 2131743907, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = pm.M(40.0f);
        textView3.setBackground(ave.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        u8i.a(this.M1);
        this.M1.setText(rf6.M0(2131743906, null));
        this.M1.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        this.K1.addView(imageView, g2i.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, g2i.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, g2i.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, g2i.d(-1, -1.0f, ws7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        s47 s47Var = new s47(getContext(), (byte) 3);
        this.F2 = s47Var;
        s47Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(en2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(rf6.M0(2131743905, null));
        addView(this.F2, g2i.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        za8 za8Var = new za8(this, getContext(), (byte) 0);
        this.A1 = za8Var;
        za8Var.setClickable(true);
        addView(this.A1, g2i.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        i91 i91Var = new i91(this, getContext());
        this.j2 = i91Var;
        i91Var.setOnClickListener(new la8(this, (byte) 8));
        this.A1.addView(this.j2, g2i.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        nz1 nz1Var = new nz1((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = nz1Var;
        nz1Var.setAvatarsTextSize(pm.M(18.0f));
        this.A1.addView(this.f2, g2i.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, g2i.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        i91 i91Var2 = this.j2;
        int M = pm.M(15.0f);
        int p = en2.p(-1, ws7.E1);
        i91Var2.setBackground(ave.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(ave.L(en2.p(-1, ws7.E1), -pm.M(2.0f), -pm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = zhf.h(this.g2).p();
        j63 j63Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, rf6.M0(2131744305, null), false, j63Var).setOnClickListener(new la8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        sa8 sa8Var = new sa8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, rf6.M0(2131744305, null), false, j63Var);
        c.setOnClickListener(new la8(this, (byte) 13));
        c.setIcon(sa8Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131743867, null));
        int i = ave.A6;
        j63 j63Var = this.f0;
        bwe.X(textView, i, j63Var);
        TextView textView2 = new TextView(getContext());
        u8i.a(textView2);
        textView2.setText(rf6.M0(2131754183, null));
        int i2 = ave.Bi;
        bwe.X(textView2, i2, j63Var);
        textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 15.0f);
        int M = pm.M(8.0f);
        int i3 = ave.xi;
        int u0 = ave.u0(i3, j63Var);
        int p = en2.p(ave.u0(i2, j63Var), 30);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i3);
        xve g = bwe.g(i2, 30);
        textView2.setBackground(h0);
        bwe.j(textView2, h0, M2, g, j63Var);
        textView2.setOnClickListener(new la8(this, (byte) 6));
        linearLayout.addView(textView, g2i.o(-1, -2));
        linearLayout.addView(textView2, g2i.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = rf6.M0(u0() ? 2131751487 : 2131751410, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new ia8(this, b));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new h58((byte) 6));
        ((web) this.u1).h(bfVar);
        bfVar.i();
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.q1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                ws7.f(this.g2).b(this, ws7.V);
                ws7.f(this.g2).b(this, ws7.H2);
                ws7.f(this.g2).b(this, ws7.E5);
                ws7.f(this.g2).b(this, ws7.s3);
                ws7.f(this.g2).b(this, ws7.G5);
                ws7.f(this.g2).b(this, ws7.M5);
                ws7.f(this.g2).b(this, ws7.e3);
                ws7.f(this.g2).b(this, ws7.o3);
                ws7.f(this.g2).b(this, ws7.E);
                ws7.e().b(this, ws7.r4);
                return;
            }
            ((l89) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.p1();
        }
        en enVar = this.S2;
        if (enVar != null) {
            enVar.o(this);
            this.S2 = null;
        }
        gn gnVar = this.Q2;
        if (gnVar != null) {
            gnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                ws7.f(this.g2).n(this, ws7.V);
                ws7.f(this.g2).n(this, ws7.H2);
                ws7.f(this.g2).n(this, ws7.E5);
                ws7.f(this.g2).n(this, ws7.s3);
                ws7.f(this.g2).n(this, ws7.G5);
                ws7.f(this.g2).n(this, ws7.M5);
                ws7.f(this.g2).n(this, ws7.e3);
                ws7.f(this.g2).n(this, ws7.o3);
                ws7.f(this.g2).n(this, ws7.E);
                ws7.e().n(this, ws7.r4);
                return;
            }
            ((l89) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), pm.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042b  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        s sVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        c99 c99Var;
        xa8 xa8Var;
        efb efbVar = this.n0;
        if (efbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = pm.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((web) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = efbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < pm.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        c99 c99Var2 = this.V2;
        if (c99Var2 == null || c99Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            wa8 wa8Var = this.F1;
            if (wa8Var != null && (wa8Var.a1() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                wa8 wa8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = wa8Var2.getEmojiPadding();
                } else if (wa8Var2.r4) {
                    wa8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = wa8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        ub8 ub8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            wb8 wb8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                wa8 wa8Var3 = this.F1;
                if (wa8Var3 != null) {
                    efb.N(this.f1, wb8Var.a, wa8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    c99 c99Var3 = new c99(1, this.g2, new vv0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = c99Var3;
                    c99Var3.setHint(rf6.M0(this.i1 ? 2131744080 : 2131743917, null));
                    c99 c99Var4 = this.J1;
                    c99Var4.R0 = true;
                    addView(c99Var4, this.m0, g2i.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new bb8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(rf6.M0(this.i1 ? 2131744080 : 2131743917, null));
                l99 l99Var = l99.B;
                if (l99Var != null) {
                    l99Var.l = true;
                }
                l99 l99Var2 = l99.C;
                if (l99Var2 != null) {
                    l99Var2.l = true;
                }
            }
            wa8 wa8Var4 = this.F1;
            if (wa8Var4 != null) {
                wa8Var4.i2(wb8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (xa8Var = this.H2) != null) {
                xa8Var.setVisibility(0);
            }
            if (!this.Z1 && (c99Var = this.J1) != null) {
                c99Var.k();
            }
            ub8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                pm.Y3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                efb efbVar2 = ((web) this.u1).d;
                if (!efbVar2.y) {
                    efbVar2.y = true;
                    efbVar2.U();
                }
            }
            this.S1 = i3;
            ValueAnimator valueAnimator = this.T1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.r2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2, i3);
            this.T1 = ofFloat;
            ofFloat.addUpdateListener(new oa8(this, b));
            this.T1.addListener(new ua8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                efbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(t43.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    sq sqVar = this.t1;
                    Canvas canvas = (Canvas) sqVar.b;
                    Bitmap bitmap = (Bitmap) sqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (pm.B(pm.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(en2.p(-1, ws7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (wb8Var.f) {
                        wj5 wj5Var = this.H1;
                        if (wj5Var != null) {
                            if (!wj5Var.c0) {
                                removeView(wj5Var);
                            }
                        }
                        if (!p0(true) && gg7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            gg7.g1().edit().putInt("taptostoryhighlighthint", gg7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            wj5 wj5Var2 = new wj5(getContext(), 3);
                            this.H1 = wj5Var2;
                            wj5Var2.v(rf6.M0(2131748449, null));
                            this.H1.setPadding(pm.M(f), 0, pm.M(f), 0);
                            wj5 wj5Var3 = this.H1;
                            wj5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            wj5Var3.u0 = new y78(this, wj5Var2, (byte) 5);
                            addView(wj5Var3, g2i.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    wa8 wa8Var5 = this.F1;
                    if (wa8Var5 != null) {
                        wa8Var5.getEditField().clearFocus();
                    }
                    wj5 wj5Var4 = this.H1;
                    if (wj5Var4 != null) {
                        wj5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        wa8 wa8Var6 = this.F1;
        if (wa8Var6 != null && wa8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        eb8 eb8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) eb8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > pm.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? pm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - pm.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            eb8Var.setLayoutParams(layoutParams2);
        }
        za8 za8Var = this.A1;
        if (za8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) za8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = pm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - pm.M(48.0f);
            }
        }
        s47 s47Var = this.F2;
        if (s47Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) s47Var.getLayoutParams();
            boolean z6 = this.b2;
            s47 s47Var2 = this.F2;
            if (z6) {
                c = 0;
                s47Var2.setTextColor(en2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = pm.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = dd8.e(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = pm.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                ib8 ib8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - pm.M(12.0f)) - pm.M(40.0f);
                    int M3 = this.g1 ? pm.M(40.0f) : pm.M(56.0f);
                    ((FrameLayout.LayoutParams) ib8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        ib8Var.setLayoutParams((FrameLayout.LayoutParams) ib8Var.getLayoutParams());
                    }
                    ib8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = pm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) ib8Var.getLayoutParams()).bottomMargin = pm.M(f);
                    if (this.a2 != this.b2) {
                        ib8Var.setLayoutParams((FrameLayout.LayoutParams) ib8Var.getLayoutParams());
                    }
                    ib8Var.x0 = pm.M(f);
                }
                this.z2 = true;
                M = pm.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += pm.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += pm.M(40.0f);
                }
                yg0 yg0Var = ub8Var.b;
                TextView[] textViewArr = ub8Var.c;
                layoutParams = (FrameLayout.LayoutParams) yg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    ub8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            s47Var2.setTextColor(en2.p(-1, ws7.U2));
            layoutParams4.topMargin = ((M2 + size2) - pm.M(12.0f)) - pm.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        ib8 ib8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = pm.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        yg0 yg0Var2 = ub8Var.b;
        TextView[] textViewArr2 = ub8Var.c;
        layoutParams = (FrameLayout.LayoutParams) yg0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.a2 = this.b2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        id6 id6Var;
        bnc l;
        long e = zhf.h(this.g2).e();
        long j = this.f1;
        efb efbVar = this.n0;
        if (j >= 0) {
            if (efbVar == null || (id6Var = efbVar.E0) == null || !id6Var.o()) {
                return false;
            }
            return !z || (l = efbVar.E0.l()) == null || this.f1 == nth.n(l) || nth.n(l) == e || this.f1 == e;
        }
        id6 id6Var2 = efbVar.E0;
        if (id6Var2 == null || !z) {
            return false;
        }
        bnc l2 = id6Var2.l();
        iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (efbVar.E0.o() || gd2.w(14, O0)) {
            return l2 == null || this.f1 == nth.n(l2) || nth.n(l2) == zhf.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        y40 y40Var = this.q2;
        if (((ny) y40Var.e) != null) {
            if (((SurfaceView) y40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    pm.A0((SurfaceView) y40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) y40Var.f;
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
        eb8 eb8Var = this.G0;
        canvas.scale(i / eb8Var.getMeasuredWidth(), i2 / eb8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(rcb rcbVar, e0d e0dVar) {
        tb8 tb8Var = this.u1;
        tcb tcbVar = new tcb(getContext(), e0dVar.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : e0dVar.expire_date - e0dVar.date, this.f0);
        tcbVar.N0(rcbVar);
        tr1 tr1Var = tcbVar.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ((ncb) view).f(false);
                }
            }
        }
        tcbVar.H0(true);
        tcbVar.M1 = new ga8((Object) this, (Object) e0dVar, (byte) 2);
        ((web) tb8Var).h(tcbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        wj5 wj5Var;
        y40 y40Var;
        ny nyVar;
        if (viewGroup != null) {
            wj5 wj5Var2 = this.j0;
            if ((wj5Var2 == null || !wj5Var2.c0) && ((wj5Var = this.k0) == null || !wj5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        ib8 ib8Var = this.o0;
                        if (childAt == ib8Var) {
                            Rect rect = pm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                u9b u9bVar = ib8Var.e0;
                                if (u9bVar.x == 1.0f && !ib8Var.v0) {
                                    if (top > u9bVar.getTranslationY() + (ib8Var.u0.getTop() - ib8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = pm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (y40Var = this.q2) == null || (nyVar = (ny) y40Var.e) == null || !s0(nyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            cb8 cb8Var = this.N0;
                            if (childAt == cb8Var && cb8Var.b == null && (f < pm.M(60.0f) || f > viewGroup.getMeasuredWidth() - pm.M(60.0f))) {
                                Matrix matrix = cb8Var.e;
                                float[] fArr = cb8Var.f;
                                for (int i2 = 0; i2 < cb8Var.getChildCount(); i2++) {
                                    View childAt2 = cb8Var.getChildAt(i2);
                                    if (childAt2 != cb8Var.d && (childAt2 instanceof wcb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                ra8 ra8Var = this.p0;
                                if (childAt == ra8Var) {
                                    pve pveVar = ra8Var.f;
                                    pv pvVar = ra8Var.c;
                                    pve pveVar2 = ra8Var.f;
                                    pveVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - ra8Var.getX()) - pveVar2.getX()), (int) ((f2 - ra8Var.getY()) - pveVar2.getY()))) {
                                        if (ra8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= ra8Var.r() + ra8Var.getY() && pvVar.H(f, (f2 - ra8Var.getY()) - pvVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.Z1) {
                                        if (childAt == this.F1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            wa8 wa8Var = this.F1;
                                            if (wa8Var != null && childAt == wa8Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && s0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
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

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = gg7.w1(i).j0;
        this.O0.b = i;
        c99 c99Var = this.J1;
        if (c99Var != null) {
            c99Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        c99 c99Var2 = this.V2;
        if (c99Var2 != null) {
            c99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(tb8 tb8Var) {
        this.u1 = tb8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.J2 != z) {
            this.J2 = z;
            if (z) {
                this.I0.l1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.o1) {
            this.p2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.F0 != z) {
            this.F0 = z;
            this.G0.invalidate();
            if (this.o1 && this.n0.a && Build.VERSION.SDK_INT < 33) {
                js6 js6Var = this.z3;
                if (z) {
                    pm.r(js6Var);
                    pm.i3(js6Var, 250L);
                } else {
                    pm.r(js6Var);
                    efb efbVar = ((web) this.u1).d;
                    efbVar.o1 = true;
                    efbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            vm vmVar = this.I0;
            if (z) {
                vmVar.v0();
                vmVar.x0 = false;
            } else {
                vmVar.u0(false);
                vmVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        eb8 eb8Var = this.G0;
        float x2 = view.getX() + eb8Var.getX() + x;
        float y = view.getY() + eb8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        l8b l8bVar;
        efb efbVar = this.n0;
        return (efbVar == null || (l8bVar = efbVar.R0) == null || l8bVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        s8d b2;
        return u0() && (b2 = gg7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-pm.M(8.0f)) * this.H3;
        ub8 ub8Var = this.S0;
        ub8Var.setTranslationY(f);
        ub8Var.setAlpha(1.0f - this.H3);
        float f2 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-pm.M(8.0f)) * this.H3;
        c6 c6Var = this.c0;
        c6Var.setTranslationY(f4);
        c6Var.setAlpha((1.0f - this.H3) * this.I2);
        za8 za8Var = this.A1;
        if (za8Var != null) {
            za8Var.setTranslationY(pm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        ucb ucbVar = this.g0;
        if (ucbVar != null) {
            ucbVar.setTranslationY((-pm.M(8.0f)) * this.H3);
            ucbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        tb8 tb8Var = this.u1;
        float f5 = tb8Var == null ? 0.0f : ((web) tb8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        za8 za8Var2 = this.h0;
        if (za8Var2 != null) {
            za8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        za8 za8Var3 = this.t0;
        if (za8Var3 != null) {
            za8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(p99 p99Var) {
        boolean z;
        qqc qqcVar;
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if (e0dVar == null) {
            return;
        }
        qqc qqcVar2 = e0dVar.sent_reaction;
        boolean z2 = qqcVar2 != null;
        if (qqcVar2 != null && p99Var == null) {
            V();
            this.w1.i0(this.f1, wb8Var.a, null);
        } else if (p99Var == null) {
            blb blbVar = (blb) cw6.e0(this.g2).r.get("❤");
            if (blbVar != null) {
                this.T2 = false;
                TLRPC.Document document = blbVar.around_animation;
                String a = l99.a();
                tq5 c = tq5.c(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(c, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, wb8Var.a, p99.b(blbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, wb8Var.a, p99Var);
        }
        e0d e0dVar2 = wb8Var.a;
        za8 za8Var = this.h0;
        if (e0dVar2 == null || (qqcVar = e0dVar2.sent_reaction) == null) {
            this.i0.setReaction(null);
            za8Var.setContentDescription(rf6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(p99.e(qqcVar));
            za8Var.setContentDescription(rf6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            e0d e0dVar3 = wb8Var.a;
            if (e0dVar3.views == null) {
                e0dVar3.views = new y0d();
            }
            x0d x0dVar = wb8Var.a.views;
            int i = x0dVar.reactions_count + (z ? 1 : -1);
            x0dVar.reactions_count = i;
            if (i < 0) {
                x0dVar.reactions_count = 0;
            }
        }
        e0d e0dVar4 = wb8Var.a;
        s99.b(qqcVar2, e0dVar4.sent_reaction, e0dVar4.views);
        c1(true);
    }

    public final void z0() {
        id6 id6Var;
        if (this.r3 == null) {
            efb efbVar = this.n0;
            if (efbVar != null && (id6Var = efbVar.E0) != null) {
                if (id6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            khd P1 = gg7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            wa8 wa8Var = this.F1;
            if (wa8Var == null || P1 == null) {
                return;
            }
            wa8Var.Q2(true);
        }
    }
}
