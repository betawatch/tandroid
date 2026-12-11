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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class zd8 extends bva implements nu7 {
    public static final /* synthetic */ int E3 = 0;
    public boolean A0;
    public gp7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public sc8 B1;
    public zb B2;
    public boolean B3;
    public final fd8 C0;
    public c12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public xl5 D1;
    public uc8 D2;
    public float D3;
    public final gm E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public ec9 F1;
    public boolean F2;
    public final ImageReceiver G0;
    public LinearLayout G1;
    public boolean G2;
    public final ArrayList H0;
    public TextView H1;
    public boolean H2;
    public Runnable I0;
    public TextView I1;
    public boolean I2;
    public final dd8 J0;
    public lgb J1;
    public boolean J2;
    public final ey3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public xaa L0;
    public final rm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final rm0 M1;
    public rm M2;
    public final zc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final wd8 O0;
    public int O1;
    public pm O2;
    public final mgb P0;
    public ValueAnimator P1;
    public boolean P2;
    public vtf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public ec9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public ud8 T0;
    public int T1;
    public float T2;
    public final ImageView U;
    public TL_stories.PeerStories U0;
    public boolean U1;
    public boolean U2;
    public final b6 V;
    public final ArrayList V0;
    public boolean V1;
    public float V2;
    public final ca9 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final xd8 X0;
    public boolean X1;
    public int X2;
    public final qu9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public gc8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final e83 b0;
    public long b1;
    public t02 b2;
    public boolean b3;
    public final fib c0;
    public boolean c1;
    public int c2;
    public x27 c3;
    public final ad8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public qeb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public xl5 f0;
    public boolean f1;
    public k91 f2;
    public final tm0 f3;
    public xl5 g0;
    public boolean g1;
    public boolean g2;
    public final v45 g3;
    public xl5 h0;
    public long h1;
    public float h2;
    public final km0 h3;
    public int i0;
    public final float i1;
    public o51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final ukb j0;
    public int j1;
    public r j2;
    public fi1 j3;
    public final jd8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final nc8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final k40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final po n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final yd8 o1;
    public final fn o2;
    public final gc8 o3;
    public final ad8 p0;
    public final dq p1;
    public final fn p2;
    public int p3;
    public ho q0;
    public vd8 q1;
    public float q2;
    public final gc8 q3;
    public ho r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public fn s0;
    public meb s1;
    public boolean s2;
    public final ArrayList s3;
    public fn t0;
    public boolean t1;
    public boolean t2;
    public boolean t3;
    public boolean u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public final ic7 v3;
    public long w0;
    public ad8 w1;
    public yl5 w2;
    public final fn w3;
    public long x0;
    public cp2 x1;
    public final ul8 x2;
    public final fn x3;
    public boolean y0;
    public h28 y1;
    public boolean y2;
    public final fn y3;
    public boolean z0;
    public i28 z1;
    public yc8 z2;
    public float z3;

    /* JADX WARN: Multi-variable type inference failed */
    public zd8(Context context, final ukb ukbVar, xd8 xd8Var, e83 e83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        yd8 yd8Var = new yd8(this);
        this.o1 = yd8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new fn(this);
        this.p2 = new fn(this);
        ul8 ul8Var = new ul8();
        this.x2 = ul8Var;
        this.E2 = 1.0f;
        this.o3 = new gc8(this, (byte) 0);
        this.q3 = new gc8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new ic7(this, (byte) 7);
        this.w3 = new fn(this);
        this.x3 = new fn(this);
        this.y3 = new fn(this);
        this.A3 = new Path();
        ul8Var.E = new dd3((Object) this, (byte) 29);
        k40 k40Var = new k40();
        k40Var.g = new ArrayList();
        this.m2 = k40Var;
        this.n2 = new po((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        gm gmVar = new gm(this, (byte) 5);
        this.E0 = gmVar;
        gmVar.B0 = false;
        gmVar.A1 = true;
        gmVar.y = true;
        gmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.L2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.F0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.G0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        gmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new zc0((ewb) null);
        this.j0 = ukbVar;
        this.X0 = xd8Var;
        this.p1 = xd8Var.g;
        this.s1 = li7.s1(djc.t0).O1();
        xd8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = e83Var;
        setClipChildren(false);
        dd8 dd8Var = new dd8(this, context, this.C0, e83Var, ukbVar);
        this.J0 = dd8Var;
        km0 km0Var = new km0(e83Var, jwb.Je, 0.8f);
        this.h3 = km0Var;
        s45 s45Var = new s45();
        s45Var.a(vo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !uma.e()) {
            this.g3 = null;
        } else {
            v45 v45Var = new v45(s45Var);
            this.g3 = v45Var;
            v45Var.k(am.M(8.0f));
            s45Var = v45Var;
        }
        frc frcVar = new frc(this);
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        tm0Var.h = frcVar;
        tm0Var.i = this;
        this.f3 = tm0Var;
        this.L1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.M1 = c;
        c.v(am.M(32.0f));
        fd8 fd8Var = new fd8(this, context, xd8Var, ukbVar);
        this.C0 = fd8Var;
        fd8Var.setClipChildren(false);
        this.K0 = new ey3(this.c2, fd8Var);
        fd8Var.addView(dd8Var, b1f.c(-1.0f, -1));
        jd8 jd8Var = new jd8(this, getContext(), ukbVar.E, ukbVar, e83Var);
        this.k0 = jd8Var;
        jd8Var.b0.setOnClickListener(new hc8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(xd8Var.m);
        int M = am.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new hc8(this, (byte) 2));
        imageView.setContentDescription(jh6.M0(2131745109, null));
        n7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(xd8Var.n);
        imageView2.setPadding(M, M, M, M);
        ad8 ad8Var = new ad8(this, getContext(), (byte) 1);
        this.p0 = ad8Var;
        ho hoVar = this.r0;
        if (hoVar != null) {
            hoVar.setCallback(ad8Var);
        }
        ad8Var.setWillNotDraw(false);
        ad8Var.setOnClickListener(new hc8(this, (byte) 3));
        ad8 ad8Var2 = new ad8(this, getContext(), (byte) 2);
        this.d0 = ad8Var2;
        ho hoVar2 = this.q0;
        if (hoVar2 != null) {
            hoVar2.setCallback(ad8Var2);
        }
        ad8Var2.setWillNotDraw(false);
        ad8Var2.setOnClickListener(new hc8(this, (byte) 4));
        ad8Var2.setOnLongClickListener(new v0(this, ukbVar, (byte) 6));
        qeb qebVar = new qeb(context, xd8Var);
        this.e0 = qebVar;
        qebVar.setPadding(M, M, M, M);
        ad8Var2.addView(this.e0, b1f.e(40, 40, 3));
        ad8Var.addView(imageView2, b1f.e(40, 40, 3));
        n7f.b(ad8Var2, 0.3f, 5.0f);
        n7f.b(ad8Var, 0.3f, 5.0f);
        final byte b = 1;
        gmVar.A1 = true;
        gmVar.p0(fd8Var);
        qu9 qu9Var = new qu9(10);
        this.Y0 = qu9Var;
        fd8Var.setOutlineProvider(qu9Var);
        fd8Var.setClipToOutline(true);
        addView(fd8Var);
        wd8 wd8Var = new wd8(context, yd8Var);
        this.O0 = wd8Var;
        wd8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic8
            public final /* synthetic */ zd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ukb ukbVar2 = ukbVar;
                zd8 zd8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!zd8Var.o1.h()) {
                            zd8Var.R0(true);
                            break;
                        } else {
                            ukbVar2.T();
                            if (!ukb.D1) {
                                li7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            zd8Var.V.setContentDescription(jh6.M0(!ukb.D1 ? 2131748041 : 2131743423, null));
                            break;
                        }
                    default:
                        long j = djc.h(zd8Var.c2).n;
                        long j2 = zd8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ukbVar2.L(hw1.ha(j2));
                                break;
                            } else {
                                ukbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = xz6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", zd8Var.b1);
                            ukbVar2.L(new zr6(j3, null));
                            break;
                        }
                }
            }
        });
        fd8Var.addView(wd8Var, b1f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.D0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.o0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, b1f.r(40, 40, 5));
        linearLayout.addView(ad8Var, b1f.r(40, 40, 5));
        linearLayout.addView(ad8Var2, b1f.r(40, 40, 5));
        addView(linearLayout, b1f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(xd8Var.q);
        imageView3.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        imageView3.setBackground(jwb.f0(-1, 1, -1));
        imageView3.setContentDescription(jh6.M0(2131754834, null));
        fd8Var.addView(imageView3, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(xd8Var.r);
        imageView4.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        imageView4.setBackground(jwb.f0(-1, 1, -1));
        imageView4.setContentDescription(jh6.M0(2131754803, null));
        fd8Var.addView(imageView4, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new fb7(ukbVar, (byte) 12));
        imageView3.setOnClickListener(new gi(this, e83Var, ukbVar, context, xd8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        fd8Var.addView(b6Var, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ca9 ca9Var = new ca9(context);
        this.W = ca9Var;
        ca9Var.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        b6Var.addView(ca9Var);
        ImageView imageView5 = new ImageView(context);
        this.a0 = imageView5;
        imageView5.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        imageView5.setImageDrawable(xd8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        fib fibVar = new fib(context);
        this.c0 = fibVar;
        fibVar.setOnClickListener(new hc8(this, (byte) 0));
        fd8Var.addView(fibVar, b1f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic8
            public final /* synthetic */ zd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ukb ukbVar2 = ukbVar;
                zd8 zd8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!zd8Var.o1.h()) {
                            zd8Var.R0(true);
                            break;
                        } else {
                            ukbVar2.T();
                            if (!ukb.D1) {
                                li7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            zd8Var.V.setContentDescription(jh6.M0(!ukb.D1 ? 2131748041 : 2131743423, null));
                            break;
                        }
                    default:
                        long j = djc.h(zd8Var.c2).n;
                        long j2 = zd8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ukbVar2.L(hw1.ha(j2));
                                break;
                            } else {
                                ukbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = xz6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", zd8Var.b1);
                            ukbVar2.L(new zr6(j3, null));
                            break;
                        }
                }
            }
        });
        this.P0 = new mgb(this, xd8Var);
        fd8Var.addView(jd8Var, b1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        nc8 nc8Var = new nc8(this, context, ukbVar, ukbVar.w, view, frameLayout, ukbVar);
        this.l0 = nc8Var;
        fd8Var.addView(view, b1f.e(-1, ru7.d3, 87));
        fd8Var.addView(nc8Var, b1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        fd8Var.addView(frameLayout, b1f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = am.M(20.0f);
        int o = vo2.o(-1, 100);
        b6Var.setBackground(jwb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = am.M(20.0f);
        int o2 = vo2.o(-1, 100);
        imageView3.setBackground(jwb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = am.M(20.0f);
        int o3 = vo2.o(-1, 100);
        imageView4.setBackground(jwb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = am.M(20.0f);
        int o4 = vo2.o(-1, 100);
        imageView.setBackground(jwb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = am.M(20.0f);
        int o5 = vo2.o(-1, 100);
        ad8Var2.setBackground(jwb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = am.M(20.0f);
        int o6 = vo2.o(-1, 100);
        ad8Var.setBackground(jwb.i0(M7, M7, M7, M7, 0, o6, o6));
        uub uubVar = jd8Var.W;
        View m = uubVar.m(context);
        am.E2(m);
        addView(m);
        uubVar.D = new dt1(this, (byte) 2);
        uubVar.Q(this);
    }

    public static void K0(leb lebVar, ImageReceiver imageReceiver, String str) {
        if (lebVar.s) {
            imageReceiver.Y(null, null, vs5.g(lebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(vs5.g(lebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.o2.c;
        xba xbaVar = this.j0.x;
        return (1.0f - (xbaVar == null ? 0.0f : xbaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        ukb ukbVar;
        if (!this.o1.f || (ukbVar = this.j0) == null || ukbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return ukbVar.B0.m();
    }

    public final boolean A0() {
        sc8 sc8Var = this.B1;
        if (sc8Var == null) {
            return false;
        }
        boolean z = sc8Var.o3;
        if (z) {
            sc8Var.g2();
        }
        am.g3(new gc8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        mc8 mc8Var;
        vy0 vy0Var;
        int i;
        li7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = djc.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = fi3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = fi3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.k3;
        mc8 mc8Var2 = new mc8(this, (byte) 0);
        e83 e83Var = new e83();
        vy0 vy0Var2 = new vy0(1, (ewb) e83Var, context, false);
        vy0Var2.F();
        vy0Var2.u0 = false;
        LinearLayout j3 = gp9.j(context, 1);
        vy0Var2.N = j3;
        int[] iArr = li7.s1(i2).W3;
        CharSequence j0 = ca7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            mc8Var = mc8Var2;
            vy0Var = vy0Var2;
            i = ((an[]) spannable.getSpans(0, j0.length(), an.class)).length + ((xx3[]) spannable.getSpans(0, j0.length(), xx3.class)).length;
        } else {
            j = j2;
            mc8Var = mc8Var2;
            vy0Var = vy0Var2;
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
        View l61Var = new l61(null, context, true);
        hf6 hf6Var = new hf6();
        hf6Var.c = e;
        hf6Var.f = textWithEntities;
        hf6Var.g = jArr[0];
        cf6 cf6Var = new cf6(i2, context, true);
        LinearLayout j4 = gp9.j(context, 0);
        jd jdVar = new jd(context, jh6.M0(2131748541, null), e83Var);
        j4.addView(jdVar, b1f.q(-1, -1, 1.0f, ru7.w1, 0, 0, 5, 0));
        jd jdVar2 = new jd(context, jh6.M0(2131748542, null), e83Var);
        j4.addView(jdVar2, b1f.q(-1, -1, 1.0f, ru7.w1, 5, 0, 5, 0));
        jd jdVar3 = new jd(context, jh6.M0(2131748543, null), e83Var);
        j4.addView(jdVar3, b1f.q(-1, -1, 1.0f, ru7.w1, 5, 0, 0, 0));
        pl5 pl5Var = new pl5(context, e83Var, r6);
        mc8 mc8Var3 = mc8Var;
        xkc[] xkcVarArr = {new ol5(jArr, l61Var, new wo2[1], hf6Var, cf6Var, i2, jdVar, jdVar2, jdVar3, pl5Var, new boolean[]{true}, (byte) 0)};
        cf6Var.set(hf6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = li7.s1(i2).n4.V2.f();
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
        if (arrayList.isEmpty() || ((Integer) j10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        pl5Var.f0 = iArr5;
        pl5Var.setValue((int) jArr[0]);
        j3.addView(pl5Var, b1f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        xkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, b1f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = jwb.j5;
        TextView b = e9f.b(context, 20.0f, i10, true, e83Var);
        gp9.q(b, 17, null, 2131748538);
        j3.addView(b, b1f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, i10, false, e83Var);
        b2.setGravity(17);
        gp9.r(null, null, 2131748539, new Object[]{r}, b2);
        j3.addView(b2, b1f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(cf6Var, b1f.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(l61Var, b1f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        l61Var.setOnClickListener(new n15(mc8Var3, jArr, vy0Var, (byte) 4));
    }

    public final void C0() {
        yd8 yd8Var = this.o1;
        if (yd8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = yd8Var.a.id;
        tL_stories_exportStoryLink.peer = li7.s1(this.c2).j1(this.b1);
        ConnectionsManager.getInstance(this.c2).sendRequest(tL_stories_exportStoryLink, new zc8());
    }

    public final void D0() {
        if (this.B1 == null) {
            return;
        }
        d0();
        this.i2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.i2.X0(-1, true);
        o51 o51Var = this.i2;
        o51Var.a1 = this.b1;
        o51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((lkb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = li7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new hw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((ay9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((tx9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        rf6 rf6Var;
        dm8 dm8Var;
        dm8 dm8Var2;
        if (!this.k1) {
            this.m2.e = null;
            return;
        }
        yd8 yd8Var = this.o1;
        if (!yd8Var.f) {
            if (!yd8Var.e) {
                lf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((lkb) this.q1).c(null, null, 0L, this.m2);
                k40 k40Var = this.m2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (yd8Var.c() == null || !new File(this.o1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.o1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.b1;
                    try {
                        document2 = meb.B(this.c2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.o1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = gf4.H(this.c2).G(this.o1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.c2);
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
                            sb.append(this.o1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(gf4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.o1.a.id);
                            sb.append("&did=");
                            sb.append(this.o1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + gf4.s(null, document2) + sb.toString());
                            lf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.r2 = (long) (ca7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((lkb) this.q1).c(document, uri, j, this.m2);
                            this.C0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.o1.c()));
                lf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.r2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                lf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((lkb) this.q1).c(document, uri, j, this.m2);
            this.C0.invalidate();
            return;
        }
        vd8 vd8Var = this.q1;
        TL_stories.StoryItem storyItem3 = yd8Var.a;
        long j2 = this.b1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.m2;
        lkb lkbVar = (lkb) vd8Var;
        lkbVar.i(true, true);
        rf6 rf6Var2 = lkbVar.d.B0;
        if (rf6Var2 == null || rf6Var2.b != j2 || !rf6Var2.i(inputGroupCall)) {
            sf6 sf6Var = lkbVar.d.E0;
            if (sf6Var != null) {
                sf6Var.e(j2, null);
                sf6 sf6Var2 = lkbVar.d.E0;
                sf6Var2.getClass();
                lvb lvbVar = sf6Var2.c;
                if (lvbVar != null) {
                    lvbVar.a();
                }
                yf6 yf6Var = sf6Var2.e;
                if (yf6Var != null) {
                    if (yf6Var.d != 0 || yf6Var.e != 0) {
                        yf6Var.e = 0;
                        yf6Var.d = 0;
                        yf6Var.requestLayout();
                    }
                    k91 k91Var = sf6Var2.f;
                    k91Var.c = null;
                    k91Var.invalidate();
                }
                sf6Var2.y = false;
                sf6Var2.f(false, false);
            }
            vf6 vf6Var = vf6.E;
            if (vf6Var == null || vf6Var.b == null || (dm8Var2 = vf6Var.a) == null || !dm8Var2.g() || !vf6Var.b.i(inputGroupCall)) {
                rf6Var = null;
            } else {
                rf6Var = vf6Var.b;
                if (vf6Var.a != null) {
                    bm8 bm8Var = vf6Var.e;
                    vf6Var.e = null;
                    uf6 uf6Var = vf6Var.d;
                    if (uf6Var != null) {
                        uf6Var.a = null;
                    }
                    xf6 xf6Var = vf6Var.f;
                    vf6Var.f = null;
                    vf6Var.a.a(new t75(bm8Var, xf6Var, (byte) 10));
                }
            }
            ukb ukbVar = lkbVar.d;
            rf6 rf6Var3 = ukbVar.B0;
            if (rf6Var3 != null && rf6Var3 != rf6Var) {
                if (rf6Var3.n || vf6.a(rf6Var3)) {
                    if (rf6Var == null) {
                        ukb ukbVar2 = lkbVar.d;
                        sf6 sf6Var3 = ukbVar2.E0;
                        rf6 rf6Var4 = ukbVar2.B0;
                        if (rf6Var4 instanceof ay9) {
                            yf6 yf6Var2 = sf6Var3.e;
                            if (yf6Var2 != null) {
                            }
                        } else if (rf6Var4 instanceof tx9) {
                            lvb lvbVar2 = sf6Var3.c;
                            if (lvbVar2 == null) {
                                lvbVar2 = null;
                            }
                            if (lvbVar2 != null) {
                            }
                        } else {
                            sf6Var3.getClass();
                        }
                    }
                    lkbVar.d.B0.d();
                } else {
                    lkbVar.d.B0.h();
                }
                ukbVar = lkbVar.d;
                ukbVar.B0 = null;
            }
            if (rf6Var != null) {
                ukbVar.B0 = rf6Var;
            }
            vf6 vf6Var2 = vf6.E;
            if (vf6Var2 != null && (dm8Var = vf6Var2.a) != null && dm8Var.g()) {
                vf6Var2.a.b();
            }
            ukb ukbVar3 = lkbVar.d;
            tkb tkbVar = ukbVar3.A0;
            if (tkbVar != null) {
                tkbVar.release(null);
                ukbVar3 = lkbVar.d;
                ukbVar3.A0 = null;
            }
            k40 k40Var3 = ukbVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                ukbVar3 = lkbVar.d;
                ukbVar3.G0 = null;
            }
            if (ukbVar3.B0 == null) {
                rf6 rf6Var5 = rf6.N;
                if (rf6Var5 == null || !rf6Var5.i(inputGroupCall)) {
                    ukb ukbVar4 = lkbVar.d;
                    ukbVar4.B0 = rf6.g(lkbVar.c, ukbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    lkbVar.d.B0 = rf6.N;
                }
            }
            ukb ukbVar5 = lkbVar.d;
            ukbVar5.E0.a(ukbVar5.B0);
            ukb ukbVar6 = lkbVar.d;
            rf6 rf6Var6 = ukbVar6.B0;
            vf6 vf6Var3 = vf6.E;
            if (vf6Var3 == null) {
                vf6Var3 = new vf6();
                vf6.E = vf6Var3;
            }
            dm8 dm8Var3 = vf6Var3.a;
            if (dm8Var3 != null && dm8Var3.f()) {
                dm8 dm8Var4 = vf6Var3.a;
                if (dm8Var4.c != 0) {
                    if (vf6Var3.b != rf6Var6) {
                        dm8Var4.b();
                    }
                    ukb ukbVar7 = lkbVar.d;
                    ukbVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = ukbVar7.z0;
                    k40Var2.f = ukbVar7.E0.getVideoTextureView();
                    ukb ukbVar8 = lkbVar.d;
                    k40 k40Var4 = ukbVar8.G0;
                    sf6 sf6Var4 = ukbVar8.E0;
                    sf6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = ukbVar8.B0;
                    sf6Var4.e(j2, k40Var4);
                    lkbVar.d.G0.m();
                }
            }
            vf6Var3.c = ukbVar6;
            vf6Var3.c(rf6Var6);
            dm8 dm8Var5 = vf6Var3.a;
            if (dm8Var5 == null || !dm8Var5.f()) {
                vf6Var3.a = ne3.b().h(vf6Var3);
            }
            tf6 tf6Var = vf6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.I1;
            LaunchActivity launchActivity2 = vf6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(tf6Var);
                }
                vf6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(tf6Var);
                }
            }
            vf6Var3.a.e();
            ukb ukbVar72 = lkbVar.d;
            ukbVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = ukbVar72.z0;
            k40Var2.f = ukbVar72.E0.getVideoTextureView();
            ukb ukbVar82 = lkbVar.d;
            k40 k40Var42 = ukbVar82.G0;
            sf6 sf6Var42 = ukbVar82.E0;
            sf6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = ukbVar82.B0;
            sf6Var42.e(j2, k40Var42);
            lkbVar.d.G0.m();
        }
        this.C0.invalidate();
    }

    public final void G0() {
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if ((storyItem == null && yd8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = yd8Var.f();
        boolean z = yd8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.c0(f.toString(), getContext(), z ? 1 : 0, null, null, new ua((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.o1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String U0 = am.U0(parse);
                if (o21.b) {
                    if (U0 == null) {
                        String uri3 = parse.toString();
                        String p = MediaController.p(-1L, parse, "file");
                        if (p == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        U0 = p;
                        z = false;
                        if (z) {
                            ifa.S(getAccountInstance(), null, null, parse, null, null, this.b1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            ifa.S(getAccountInstance(), U0, str2, null, null, null, this.b1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = U0;
                if (z) {
                }
            }
        }
        parse = uri;
        String U02 = am.U0(parse);
        if (o21.b) {
        }
        str2 = U02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            ca9 ca9Var = this.W;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    ukb ukbVar = ((lkb) this.q1).d;
                    ukbVar.l1 = true;
                    ukbVar.U();
                    ic7 ic7Var = this.v3;
                    am.r(ic7Var);
                    am.g3(ic7Var, 100L);
                }
                F0(j);
                X0();
                ca9Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                yd8 yd8Var = this.o1;
                if (yd8Var.a != null) {
                    lf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + yd8Var.a.id + " " + yd8Var.d());
                }
            } else {
                Z();
                ca9Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                ukb ukbVar2 = ((lkb) this.q1).d;
                ukbVar2.I0 = false;
                ukbVar2.U();
            }
            this.E0.T(this.k1 ? 3 : 2);
            this.F0.T(this.k1 ? 2 : 0);
            this.G0.T(this.k1 ? 2 : 0);
            if (this.c1 || this.d1) {
                meb mebVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                vn6 vn6Var = mebVar.m;
                orc orcVar = (orc) vn6Var.f(j2);
                if (orcVar == null) {
                    orcVar = new orc(mebVar.a, j2, mebVar);
                    vn6Var.k(j2, orcVar);
                }
                orcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            yd8 yd8Var = this.o1;
            yd8Var.b = null;
            yd8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        meb mebVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            mebVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = mebVar.x(j);
        if (x == null) {
            x = mebVar.y(j);
        } else {
            z = false;
        }
        mebVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        wd8 wd8Var = this.O0;
        if (j < 0) {
            TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-j));
            ng0 ng0Var = wd8Var.b;
            ng0 ng0Var2 = wd8Var.b;
            ng0Var.l(am.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                ng0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ru7.d4);
            zo2 zo2Var = new zo2(mutate, null);
            zo2Var.x = true;
            int M = am.M(16.0f);
            int M2 = am.M(16.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            ng0Var2.i(zo2Var);
            return;
        }
        if (this.c1 && !z2) {
            wd8Var.b.l(jh6.M0(2131745291, null), false);
            wd8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = li7.s1(this.c2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            wd8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ru7.d4);
            zo2 zo2Var2 = new zo2(mutate2, null);
            zo2Var2.x = true;
            int M3 = am.M(16.0f);
            int M4 = am.M(16.0f);
            zo2Var2.h = M3;
            zo2Var2.n = M4;
            wd8Var.b.i(zo2Var2);
        }
        if (X1 != null) {
            wd8Var.b.l(ay3.m(am.D2(px2.p(X1)), wd8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            wd8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, xaa xaaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != xaaVar) {
            this.L0 = xaaVar;
            if (xaaVar != null) {
                ImageReceiver imageReceiver = xaaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    gm gmVar = this.E0;
                    gmVar.d0 = null;
                    gmVar.a1.setShader(null);
                    gmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        yd8 yd8Var = this.o1;
        if (yd8Var.a != null) {
            ukb ukbVar = this.j0;
            if (ukbVar.f != null) {
                String b = yd8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, jh6.M0(2131744422, null)), 500);
                    return;
                }
                yc8 yc8Var = new yc8(this, ukbVar.f.getContext(), b, b, li7.s1(this.c2).l5() && (!(this.d1 || rjc.C(this.b1)) || ve2.t0(this.d1 ? li7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null)), new yv0(this.b0, (byte) 5));
                this.z2 = yc8Var;
                yc8Var.Z1 = true;
                TL_stories.StoryItem storyItem = yd8Var.a;
                storyItem.dialogId = this.b1;
                yc8Var.w2 = storyItem;
                yc8Var.j2 = new fj4((Object) this, (byte) 25);
                ((lkb) this.q1).h(yc8Var);
            }
        }
    }

    public final void O0() {
        fd8 fd8Var = this.C0;
        e83 e83Var = this.b0;
        new m41(fd8Var, e83Var).t(jh6.M0(2131743407, null), e83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = jh6.M0(R.string.AppName, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        ceVar.U = jh6.M0(2131746876, null);
        ((lkb) this.q1).h(ceVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            yd8 yd8Var = this.o1;
            if (yd8Var.a != null) {
                this.S2 = z;
                byte b = 0;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(yd8Var.a);
                ukb ukbVar = ((lkb) this.q1).d;
                ukbVar.p1 = z;
                ukbVar.U();
                if (!z) {
                    if (this.R2.getReactionsWindow() != null) {
                        this.R2.getReactionsWindow().e();
                    }
                    this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new qc8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T2, z ? 1.0f : 0.0f);
                this.R2.setTransitionProgress(this.T2);
                ofFloat.addUpdateListener(new kc8(this, (byte) 1));
                ofFloat.addListener(new pc8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(r63.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.g0 == null) {
            xl5 xl5Var = new xl5(getContext(), 1);
            xl5Var.o(1.0f, -56.0f);
            this.g0 = xl5Var;
            xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
            this.C0.addView(this.g0, b1f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.g0.u(jh6.M0(z ? 2131744180 : 2131744030, null));
        this.g0.w();
    }

    public final void S0() {
        if (this.g1) {
            return;
        }
        byte b = 1;
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                da6.i1(new zv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            ukb ukbVar = this.j0;
            if (ukbVar != null) {
                ukbVar.k1 = true;
                ukbVar.U();
            }
            li7.s1(this.c2).G0().a(this.b1, new mc8(this, b));
            return;
        }
        sc8 sc8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        am.D3(i, sc8Var, null);
        gy0.E.a();
        String r = this.b1 >= 0 ? rjc.r(li7.s1(this.c2).X1(Long.valueOf(this.b1))) : "";
        boolean N3 = li7.s1(this.c2).N3();
        e83 e83Var = this.b0;
        fd8 fd8Var = this.C0;
        (N3 ? new m41(fd8Var, e83Var).Q(R.raw.star_premium_2, 36, am.V2(jh6.a0(null, null, 2131743332, r))) : new m41(fd8Var, e83Var).K(R.raw.star_premium_2, am.V2(jh6.a0(null, null, 2131743332, r)), jh6.M0(2131743333, null), new gc8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.j0.R0) {
            z = !z;
        }
        int i = this.j1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.j1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.j1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        zd8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        ukb ukbVar = this.j0;
        ukbVar.getClass();
        if (j != 0 && storyItem != null) {
            ukb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        kkb kkbVar = ukbVar.o0;
        if (kkbVar != null && (currentPeerView = kkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.C0, this.b0).J(R.raw.forward, jh6.M0(2131748210, null), jh6.M0(2131743123, null), 5000, false, new gc8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        li7.s1(this.c2).r0(this.b1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.c2;
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        am.g3(new du0(this, li7.s1(this.c2), j, !z, str, chat), 200L);
    }

    public final void V() {
        qeb qebVar = this.e0;
        qebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ol(qebVar, (byte) 1)).setDuration(150L).start();
        int M = am.M(8.0f);
        qeb qebVar2 = new qeb(getContext(), this.X0);
        this.e0 = qebVar2;
        qebVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, b1f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (li7.s1(this.c2).l5()) {
            File f = this.o1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            yc8 yc8Var = this.z2;
            if (yc8Var != null) {
                yc8Var.dismiss();
            }
            am.g3(new gc8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.C3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D3, z ? 1.0f : 0.0f);
        this.C3 = ofFloat;
        ofFloat.addUpdateListener(new kc8(this, (byte) 2));
        this.C3.addListener(new pc8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(r63.h);
        this.C3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, xbc.C0()))) goto L413;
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
        TL_stories.StoryItem storyItem;
        leb lebVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rkb rkbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        leb lebVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        kgb kgbVar;
        kgb kgbVar2;
        ukb ukbVar;
        boolean z7;
        sc8 sc8Var;
        leb lebVar3;
        e41 e41Var;
        TL_stories.StoryItem storyItem5;
        leb lebVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        rf6 rf6Var;
        TLRPC.MessageMedia messageMedia2;
        xl5 xl5Var;
        xl5 xl5Var2;
        feb febVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        yd8 yd8Var;
        vd8 vd8Var;
        boolean z8;
        LinearLayout linearLayout;
        sc8 sc8Var2;
        byte b3;
        sc8 sc8Var3;
        c12 c12Var;
        cp2 cp2Var;
        gp7 gp7Var;
        yd8 yd8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        leb lebVar5;
        leb lebVar6;
        xl5 xl5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        yd8 yd8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        rf6 rf6Var2;
        ukb ukbVar2;
        rf6 rf6Var3;
        String str;
        rf6 rf6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        leb lebVar7;
        TLRPC.MessageMedia messageMedia3;
        feb febVar2;
        if (this.V0.isEmpty() && this.W0.isEmpty()) {
            return;
        }
        this.v2 = true;
        yd8 yd8Var4 = this.o1;
        TL_stories.StoryItem storyItem12 = yd8Var4.a;
        leb lebVar8 = yd8Var4.b;
        String s = cfb.s();
        this.z0 = false;
        this.C2 = false;
        int i7 = this.j1;
        boolean z12 = this.t1;
        boolean z13 = this.u1;
        boolean z14 = this.v1;
        ukb ukbVar3 = this.j0;
        if (ukbVar3 == null || (febVar2 = ukbVar3.O0) == null || febVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(i7);
            int size = i7 - this.V0.size();
            lebVar = (size < 0 || size >= this.W0.size()) ? null : (leb) this.W0.get(size);
        } else {
            lebVar = (i7 < 0 || i7 >= this.W0.size()) ? null : (leb) this.W0.get(i7);
            int size2 = i7 - this.W0.size();
            storyItem = (size2 < 0 || size2 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.o1.c = null;
        if (lebVar != null) {
            this.u1 = false;
            boolean z15 = lebVar.J;
            this.v1 = z15;
            this.t1 = !z15;
            gm gmVar = this.E0;
            gmVar.B0 = false;
            gmVar.t1 = (short) 150;
            Bitmap bitmap = lebVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (lebVar.s || lebVar.I) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                lebVar7 = lebVar;
                this.E0.Y(null, null, vs5.g(lebVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                lebVar7 = lebVar;
                this.E0.Y(null, null, vs5.g(lebVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            yd8 yd8Var5 = this.o1;
            yd8Var5.b = lebVar7;
            yd8Var5.j = null;
            yd8Var5.i = null;
            yd8Var5.a = null;
            yd8Var5.d = false;
            yd8Var5.e = yd8Var5.j();
            TL_stories.StoryItem storyItem14 = yd8Var5.a;
            yd8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.J0.d(null, chb.a(lebVar7.c), this.K0);
            this.u2 = false;
            this.t2 = false;
            this.s2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.t1 = false;
            this.u1 = false;
            this.v1 = false;
            if (storyItem13 == null) {
                ukb ukbVar4 = this.j0;
                if (ukbVar4 != null) {
                    ukbVar4.o(true);
                    return;
                }
                return;
            }
            leb s2 = this.s1.s(this.b1, storyItem13);
            if (s2 != null) {
                this.u1 = true;
                gm gmVar2 = this.E0;
                gmVar2.B0 = false;
                gmVar2.t1 = this.I0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    lebVar2 = s2;
                    gmVar2.Z(null, null, vs5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    lebVar2 = s2;
                    gmVar2.Z(null, null, vs5.g(str2), s, null, 0L, null, null, 0);
                }
                yd8 yd8Var6 = this.o1;
                yd8Var6.b = lebVar2;
                yd8Var6.j = null;
                yd8Var6.i = null;
                yd8Var6.a = null;
                yd8Var6.d = false;
                yd8Var6.e = yd8Var6.j();
                TL_stories.StoryItem storyItem15 = yd8Var6.a;
                yd8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.J0.d(null, chb.a(lebVar2.c), this.K0);
                this.o1.c = storyItem13;
                this.u2 = false;
                this.t2 = false;
                this.s2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z17 = messageMedia4 != null && ca7.K4(messageMedia4.getDocument());
                storyItem13.dialogId = this.b1;
                gm gmVar3 = this.E0;
                gmVar3.B0 = z3;
                gmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.C2 = true;
                    li7.s1(this.c2).O1().o(storyItem13.id, this.b1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z17) {
                            BitmapDrawable i8 = messageMedia6 != null ? us5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (us5.z().F(vs5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.E0.Y(null, null, vs5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.E0.Y(null, null, vs5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? us5.i(photo.sizes) : null;
                            gm gmVar4 = this.E0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                gmVar4.Z(vs5.g(str4), s, vs5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                gmVar4.Z(vs5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        ukb ukbVar5 = this.j0;
                        Drawable t = ((ukbVar5.O0 != null || ukbVar5.N0) && (rkbVar = ukbVar5.t0) != null && (imageReceiver = rkbVar.c) != null && rkbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.b1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z17) {
                            TLRPC.PhotoSize v = gf4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = us5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.E0.Y(null, null, vs5.b(meb.B(this.c2, storyItem13)), s.concat("_pframe"), vs5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.E0.f();
                            } else {
                                if (t == null) {
                                    t = us5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = gf4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                gf4.v(800, photo2.sizes);
                                gm gmVar5 = this.E0;
                                vs5 i10 = vs5.i(v2, photo2);
                                z6 = z5;
                                gmVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.b1;
                this.J0.c(z ? null : storyItem13, this.K0);
                this.o1.k(storyItem13);
                boolean z18 = (this.C2 || (storyItem3 = this.o1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.u2 = z18;
                this.s2 = z18;
                if (z18) {
                    z18 = this.o1.a() && this.o1.a.isPublic;
                    this.s2 = z18;
                }
                if (z18) {
                    TL_stories.StoryItem storyItem16 = this.o1.a;
                    z18 = storyItem16.pinned || !cfb.w(this.c2, storyItem16);
                    this.s2 = z18;
                }
                this.t2 = z18;
                if (z18 && this.d1) {
                    TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    this.t2 = M0 != null && ve2.t0(M0);
                }
                if (this.u2) {
                    boolean z19 = this.d1;
                    int i11 = this.c2;
                    if (z19) {
                        TLRPC.Chat M02 = li7.s1(i11).M0(Long.valueOf(-this.b1));
                        this.u2 = (M02 == null || ve2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = li7.s1(i11).X1(Long.valueOf(this.b1));
                        this.u2 = (X1 == null || rjc.p(X1) == null || !this.o1.a.isPublic) ? false : true;
                    }
                }
                pw7.l0.b(new gw7(pw7.n(this.c2), this.b1, storyItem13.id, (byte) 1));
                storyItem4 = this.o1.a;
                if (storyItem4 != null && !z) {
                    this.j0.P0 = storyItem4.id;
                }
                this.j0.o0.A();
                this.y2 = true;
                if (!this.c1 || this.d1) {
                    c1(false);
                }
                yd8 yd8Var7 = this.o1;
                TL_stories.StoryItem storyItem17 = yd8Var7.a;
                leb lebVar9 = yd8Var7.b;
                boolean z20 = ((storyItem17 == null ? storyItem17.id : (lebVar9 == null || (kgbVar = lebVar9.c) == null) ? 0 : kgbVar.f) == (storyItem12 == null ? storyItem12.id : (lebVar8 == null || (kgbVar2 = lebVar8.c) == null) ? 0 : kgbVar2.f) && (lebVar8 == null || storyItem17 == null || !TextUtils.equals(lebVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.u1 == z6 && this.t1 == z2 && this.v1 == z4)) ? false : true;
                ukbVar = this.j0;
                if (ukbVar != null && (rf6Var4 = ukbVar.B0) != null) {
                    i6 = this.p3;
                    groupCall = rf6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((lebVar8 != null || (str = lebVar8.e) == null || !str.equals(this.o1.c())) && (storyItem12 == null || (storyItem5 = this.o1.a) == null || storyItem12.id != storyItem5.id)) {
                            sc8Var = this.B1;
                            if (sc8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(sc8Var.getEditField().getText())) {
                                    ukb ukbVar6 = this.j0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.B1.getEditField().getText();
                                    ukbVar6.getClass();
                                    ukb.N(j2, storyItem12, text);
                                }
                                hw3 editField = this.B1.getEditField();
                                ukb ukbVar7 = this.j0;
                                long j3 = this.b1;
                                TL_stories.StoryItem storyItem18 = this.o1.a;
                                ukbVar7.getClass();
                                editField.setText(ukb.y(j3, storyItem18));
                                boolean z22 = this.o1.f;
                                sc8 sc8Var4 = this.B1;
                                if (z22) {
                                    sc8Var4.F1(false, false, false);
                                } else {
                                    sc8Var4.F1(true, true, false);
                                }
                            }
                            if (this.o1.f) {
                                z0();
                            }
                            this.K0.c();
                            this.w0 = 0L;
                            this.y0 = false;
                            lebVar3 = this.o1.b;
                            if (lebVar3 != null) {
                                ea9 ea9Var = this.O0.d;
                                if (ea9Var != null) {
                                    ea9Var.e(false, lebVar3.h);
                                }
                                this.O0.a.invalidate();
                            } else if (!z21) {
                                this.O0.h = 0.0f;
                            }
                            fd8 fd8Var = this.C0;
                            e41Var = e41.x;
                            if (e41Var != null && e41Var.h == fd8Var) {
                                e41Var.b();
                            }
                            this.k0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (lebVar8 != null && this.o1.b == null)) {
                            this.O0.setOnSubtitleClick(null);
                            this.p3 = 0;
                            L0(this.b1, false, this.o1.f);
                            lebVar4 = this.o1.b;
                            if (lebVar4 != null) {
                                charSequence2 = lebVar4.J ? jh6.L0(2131750803) : cfb.u(this.O0.c[0], this.u1);
                            } else {
                                boolean u0 = u0();
                                yd8 yd8Var8 = this.o1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = yd8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = jh6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = jh6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        ukb ukbVar8 = this.j0;
                                        if (ukbVar8 != null && (febVar = ukbVar8.O0) != null && (storyItem7 = this.o1.a) != null && febVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new wo2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.O0.b(charSequence, z21);
                                    }
                                    xl5Var = this.f0;
                                    if (xl5Var != null) {
                                        xl5Var.f(false);
                                    }
                                    xl5Var2 = this.g0;
                                    if (xl5Var2 != null) {
                                        xl5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = yd8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.L0(2131748552));
                                        spannableStringBuilder.setSpan(new ze6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        ukb ukbVar9 = this.j0;
                                        if (ukbVar9 == null || (rf6Var = ukbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = rf6Var.s;
                                            i2 = 1;
                                            this.p3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) jh6.I(Math.max(i2, this.p3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = jh6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (yd8Var8.g() != null) {
                                            kfb g = this.o1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new wo2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                od0 od0Var = new od0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(od0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.c2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = li7.s1(i12).X1(g.b);
                                                    od0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) rjc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = li7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    od0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.o1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.O0.setOnSubtitleClick(new gx5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            wr3 wr3Var = new wr3();
                                            wr3Var.b = am.M(1.5f);
                                            wr3Var.c = 5.0f;
                                            spannableString4.setSpan(wr3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) jh6.P(this.o1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.e1 || (storyItem6 = this.o1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = jh6.X(this.o1.a.date);
                                                String str6 = X;
                                                if (this.o1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    wr3 wr3Var2 = new wr3();
                                                    wr3Var2.b = am.M(1.5f);
                                                    wr3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(wr3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) jh6.L0(2131751169));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                od0 od0Var2 = new od0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(od0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = fi3.n(this.o1.a.from_id);
                                                int i13 = this.c2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = li7.s1(i13).X1(Long.valueOf(n));
                                                    od0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) rjc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = li7.s1(i13).M0(Long.valueOf(-n));
                                                    od0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.O0.setOnSubtitleClick(new vz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                wr3 wr3Var3 = new wr3();
                                                wr3Var3.b = am.M(1.5f);
                                                wr3Var3.c = 5.0f;
                                                spannableString6.setSpan(wr3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) jh6.P(this.o1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    xl5Var = this.f0;
                                    if (xl5Var != null) {
                                    }
                                    xl5Var2 = this.g0;
                                    if (xl5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            xl5Var = this.f0;
                            if (xl5Var != null) {
                            }
                            xl5Var2 = this.g0;
                            if (xl5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        yd8 yd8Var9 = this.o1;
                        storyItem8 = yd8Var9.a;
                        if (storyItem12 == storyItem8 && lebVar8 == yd8Var9.b) {
                        }
                        this.o1.l();
                        yd8Var = this.o1;
                        if ((!yd8Var.g || storyItem12 != yd8Var.a) && (vd8Var = this.q1) != null) {
                            ukb ukbVar10 = ((lkb) vd8Var).d;
                            ukbVar10.Z0 = false;
                            ukbVar10.U();
                        }
                        yd8 yd8Var10 = this.o1;
                        z8 = (yd8Var10.f || (ukbVar2 = this.j0) == null || (rf6Var3 = ukbVar2.B0) == null || !yd8Var10.i(rf6Var3.j()) || !this.j0.B0.e()) ? false : true;
                        if (z8 != this.g1) {
                            this.g1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.G1 != null && (this.f1 || this.g1)) {
                                Y0();
                            }
                            sc8 sc8Var5 = this.B1;
                            if (sc8Var5 != null) {
                                sc8Var5.setEnabled((!this.f1 || this.o1.f) && !this.g1);
                                this.B1.F2();
                            }
                            b0(true);
                        }
                        linearLayout = this.G1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.f1 || this.o1.f) && !this.g1) ? 8 : 0);
                        }
                        if (this.C2) {
                            n0();
                            k0();
                            this.A2.setVisibility(0);
                            this.B2.setVisibility(0);
                            this.u2 = false;
                            this.t2 = false;
                            this.s2 = false;
                            sc8 sc8Var6 = this.B1;
                            if (sc8Var6 != null) {
                                sc8Var6.setVisibility(8);
                            }
                            ad8 ad8Var = this.w1;
                            if (ad8Var != null) {
                                ad8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.o0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.b1 < j ? li7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null;
                            if (this.o1.f) {
                                if (this.B1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.B1.setVisibility(0);
                            } else {
                                if ((rjc.C(this.b1) || u0()) && (sc8Var2 = this.B1) != null) {
                                    sc8Var2.setVisibility(8);
                                } else if (!this.c1 && ((!this.d1 || (this.e1 && (ve2.q(M05) || ve2.s0(M05)))) && (sc8Var3 = this.B1) != null)) {
                                    b3 = 0;
                                    sc8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            sc8 sc8Var7 = this.B1;
                            if (sc8Var7 != null) {
                                sc8Var7.setOnSendButtonLongClick(this.o1.f ? new jc8(this, b3) : null);
                                sc8 sc8Var8 = this.B1;
                                boolean z23 = this.o1.f;
                                p0(true);
                                sc8Var8.T1(z23);
                                this.B1.a2(this.o1.f && !p0(true) && (this.V1 || this.B1.X0), true);
                            }
                            if (this.f1 && this.G1 == null) {
                                j0();
                            }
                            if (this.G1 != null) {
                                if (this.f1 || this.g1) {
                                    Y0();
                                }
                                this.G1.setVisibility(((!this.f1 || this.o1.f) && !this.g1) ? 8 : 0);
                            }
                            sc8 sc8Var9 = this.B1;
                            if (sc8Var9 != null) {
                                sc8Var9.setEnabled((!this.f1 || this.o1.f) && !this.g1);
                            }
                            ad8 ad8Var2 = this.w1;
                            if (ad8Var2 != null) {
                                ad8Var2.setVisibility((!this.c1 || this.o1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.A2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (rjc.C(this.b1)) {
                                k0();
                                this.B2.setVisibility(0);
                            } else {
                                zb zbVar = this.B2;
                                if (zbVar != null) {
                                    zbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.o0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        c12Var = this.C1;
                        if (c12Var != null) {
                            sc8 sc8Var10 = this.B1;
                            c12Var.setVisibility((sc8Var10 == null || sc8Var10.getVisibility() != 0 || this.o1.f) ? 8 : 0);
                        }
                        cp2Var = this.x1;
                        if (cp2Var != null) {
                            cp2Var.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.x1.a(this.l0.g0, false);
                            this.x1.setCount(this.l0.getUnreadMessagesCount());
                        }
                        gp7Var = this.A1;
                        if (gp7Var != null) {
                            if (!this.C2) {
                                yd8 yd8Var11 = this.o1;
                                if (yd8Var11.f && (rf6Var2 = rf6.N) != null && yd8Var11.i(rf6Var2.j())) {
                                    i5 = 0;
                                    gp7Var.setVisibility(i5);
                                    gp7 gp7Var2 = this.A1;
                                    rf6 rf6Var5 = rf6.N;
                                    gp7Var2.b(rf6Var5 == null && rf6Var5.r(), true);
                                    gp7 gp7Var3 = this.A1;
                                    rf6 rf6Var6 = rf6.N;
                                    gp7Var3.a(rf6Var6 != null || rf6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            gp7Var.setVisibility(i5);
                            gp7 gp7Var22 = this.A1;
                            rf6 rf6Var52 = rf6.N;
                            gp7Var22.b(rf6Var52 == null && rf6Var52.r(), true);
                            gp7 gp7Var32 = this.A1;
                            rf6 rf6Var62 = rf6.N;
                            gp7Var32.a(rf6Var62 != null || rf6Var62.G, true);
                        }
                        if (this.z1 != null) {
                            this.y1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.z1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.z1.getLayoutParams();
                            gp7 gp7Var4 = this.A1;
                            int M = am.M((gp7Var4 == null || gp7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.z1.setLayoutParams(layoutParams);
                            }
                        }
                        yd8Var2 = this.o1;
                        if (!yd8Var2.f || ((yd8Var2.h == null && yd8Var2.g() == null && this.o1.e() == null) || this.C2)) {
                            if (this.k1) {
                                ukb ukbVar11 = ((lkb) this.q1).d;
                                ukbVar11.L0 = false;
                                ukbVar11.U();
                                vd8 vd8Var2 = this.q1;
                                this.J2 = false;
                                ((lkb) vd8Var2).e();
                            }
                            this.k0.setVisibility(8);
                        } else {
                            ofb ofbVar = this.k0.b0;
                            yd8 yd8Var12 = this.o1;
                            CharSequence charSequence3 = yd8Var12.h;
                            kfb g2 = yd8Var12.g();
                            kfb e = this.o1.e();
                            if (this.j0.Z0) {
                                yd8 yd8Var13 = this.o1;
                                if (!yd8Var13.g && (storyItem11 = yd8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ofbVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                                    this.k0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ofbVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                            this.k0.setVisibility(0);
                        }
                        storyItem9 = this.o1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.l0.q(this.b1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.l0.p(false, false);
                                    this.k3 = j;
                                    sc8 sc8Var11 = this.B1;
                                    if (sc8Var11 != null) {
                                        sc8Var11.Q(true);
                                        this.B1.I2();
                                        b0(true);
                                    }
                                }
                                this.l0.setVisibility(0);
                                this.C0.invalidate();
                                if (this.q1 != null && w0()) {
                                    ((lkb) this.q1).a(this.j1, this.b1);
                                }
                                z9 = this.d1;
                                ImageView imageView3 = this.n0;
                                boolean z24 = this.s2;
                                if (z9) {
                                    if (z24 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ad8 ad8Var3 = this.p0;
                                    if (ad8Var3 != null) {
                                        ad8Var3.setVisibility(8);
                                    }
                                    this.d0.setVisibility((this.c1 || this.o1.f) ? 8 : 0);
                                    this.d0.getLayoutParams().width = am.M(40.0f);
                                } else {
                                    if (z24 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ad8 ad8Var4 = this.p0;
                                    if (ad8Var4 != null) {
                                        ad8Var4.setVisibility((!this.t2 || this.o1.f) ? 8 : 0);
                                    }
                                    this.d0.setVisibility((this.v1 || this.o1.f) ? 8 : 0);
                                }
                                this.d0.requestLayout();
                                this.j0.e1.append(this.b1, i);
                                if (this.k1) {
                                    F0(0L);
                                    X0();
                                    this.E0.b();
                                }
                                this.l0.setLivePlayer(this.j0.B0);
                                this.l1 = 0;
                                if (this.j0.O0 != null && (storyItem10 = this.o1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.j0.O0.i.size()) {
                                            ca7 ca7Var = (ca7) this.j0.O0.i.get(i4);
                                            if (ca7Var != null && ca7Var.f1() == i14) {
                                                this.l1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.j1;
                                this.m1 = i15;
                                int i16 = this.a1;
                                this.n1 = i16;
                                if (this.j0.R0) {
                                    this.m1 = (i16 - 1) - i15;
                                }
                                z10 = this.o1.e;
                                b6 b6Var = this.V;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.E2 = this.o1.h() ? 1.0f : 0.5f;
                                    boolean h = this.o1.h();
                                    ca9 ca9Var = this.W;
                                    if (h) {
                                        ca9Var.setVisibility(0);
                                        this.a0.setVisibility(8);
                                        b6 b6Var2 = this.V;
                                        this.j0.getClass();
                                        b6Var2.setContentDescription(jh6.L0(!ukb.D1 ? 2131748041 : 2131743423));
                                    } else {
                                        ca9Var.setVisibility(8);
                                        this.a0.setVisibility(0);
                                        this.V.setContentDescription(jh6.L0(2131747813));
                                    }
                                    this.V.setAlpha((1.0f - this.D3) * this.E2);
                                }
                                yd8 yd8Var14 = this.o1;
                                lebVar5 = yd8Var14.b;
                                if (lebVar5 == null) {
                                    this.c0.a(this.c1, lebVar5, z20 && this.B3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = yd8Var14.a;
                                    fib fibVar = this.c0;
                                    boolean z25 = this.c1;
                                    if (storyItem21 != null) {
                                        fibVar.b(z25, storyItem21, z20 && this.B3);
                                    } else {
                                        fibVar.b(z25, null, z20 && this.B3);
                                    }
                                }
                                this.B3 = false;
                                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -am.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.Q2 = false;
                                    TL_stories.StoryItem storyItem22 = this.o1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.e0.setReaction(null);
                                    } else {
                                        this.e0.setReaction(sc9.d(reaction));
                                    }
                                }
                                lebVar6 = this.o1.b;
                                if (lebVar6 == null && lebVar6.J) {
                                    g0();
                                    this.J1.set(this.o1.b.c.x);
                                    this.J1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.K1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.K1 = null;
                                    }
                                    lgb lgbVar = this.J1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = lgbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(r63.h);
                                        this.K1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        lgbVar.setAlpha(1.0f);
                                    }
                                } else if (this.J1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.K1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.K1 = null;
                                    }
                                    if (z20 && this.J1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.J1.animate().alpha(0.0f).setDuration(180L).setInterpolator(r63.h).withEndAction(new gc8(this, b2));
                                        this.K1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.J1.setAlpha(0.0f);
                                        this.J1.setVisibility(8);
                                    }
                                }
                                xd8 xd8Var = this.X0;
                                this.j0.getClass();
                                xd8Var.a(ukb.D1, false);
                                if (this.k1 && this.o1.a != null) {
                                    lf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                                }
                                if (this.c1) {
                                    qba.d(this.c2, this.b1, this.o1.a);
                                }
                                ng0 ng0Var = this.O0.b;
                                feb febVar3 = this.j0.O0;
                                ng0Var.setPadding(0, 0, (febVar3 != null || febVar3.g() == this.n1) ? 0 : am.M(56.0f), 0);
                                li7.s1(this.c2).l4.l(this.o1.a);
                                if (!z && !this.c1 && this.Z2 == null && !uma.S && uma.T) {
                                    gc8 gc8Var = new gc8(this, (byte) 3);
                                    this.Z2 = gc8Var;
                                    am.g3(gc8Var, 500L);
                                }
                                xl5Var3 = this.g0;
                                if ((xl5Var3 != null || !xl5Var3.W) && this.o1.h()) {
                                    this.j0.getClass();
                                    if (ukb.D1) {
                                        i3 = 0;
                                        if (li7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            am.r(this.q3);
                                            am.g3(this.q3, 250L);
                                        }
                                        imageView = this.T;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((yd8Var3 = this.o1) != null && yd8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.U;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.o1.f || this.c0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.T;
                                if (imageView != null) {
                                }
                                imageView2 = this.U;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.l0.q(this.b1, null);
                        this.l0.setVisibility(8);
                        this.C0.invalidate();
                        if (this.q1 != null) {
                            ((lkb) this.q1).a(this.j1, this.b1);
                        }
                        z9 = this.d1;
                        ImageView imageView32 = this.n0;
                        boolean z242 = this.s2;
                        if (z9) {
                        }
                        this.d0.requestLayout();
                        this.j0.e1.append(this.b1, i);
                        if (this.k1) {
                        }
                        this.l0.setLivePlayer(this.j0.B0);
                        this.l1 = 0;
                        if (this.j0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.j0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.j1;
                        this.m1 = i152;
                        int i162 = this.a1;
                        this.n1 = i162;
                        if (this.j0.R0) {
                        }
                        z10 = this.o1.e;
                        b6 b6Var3 = this.V;
                        if (z10) {
                        }
                        yd8 yd8Var142 = this.o1;
                        lebVar5 = yd8Var142.b;
                        if (lebVar5 == null) {
                        }
                        this.B3 = false;
                        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -am.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        lebVar6 = this.o1.b;
                        if (lebVar6 == null) {
                        }
                        if (this.J1 != null) {
                        }
                        xd8 xd8Var2 = this.X0;
                        this.j0.getClass();
                        xd8Var2.a(ukb.D1, false);
                        if (this.k1) {
                            lf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                        }
                        if (this.c1) {
                        }
                        ng0 ng0Var2 = this.O0.b;
                        feb febVar32 = this.j0.O0;
                        ng0Var2.setPadding(0, 0, (febVar32 != null || febVar32.g() == this.n1) ? 0 : am.M(56.0f), 0);
                        li7.s1(this.c2).l4.l(this.o1.a);
                        if (!z) {
                            gc8 gc8Var2 = new gc8(this, (byte) 3);
                            this.Z2 = gc8Var2;
                            am.g3(gc8Var2, 500L);
                        }
                        xl5Var3 = this.g0;
                        if (xl5Var3 != null) {
                        }
                        this.j0.getClass();
                        if (ukb.D1) {
                        }
                        i3 = 0;
                        imageView = this.T;
                        if (imageView != null) {
                        }
                        imageView2 = this.U;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (lebVar8 != null) {
                }
                sc8Var = this.B1;
                if (sc8Var != null) {
                }
                if (this.o1.f) {
                }
                this.K0.c();
                this.w0 = 0L;
                this.y0 = false;
                lebVar3 = this.o1.b;
                if (lebVar3 != null) {
                }
                fd8 fd8Var2 = this.C0;
                e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.b();
                }
                this.k0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.O0.setOnSubtitleClick(null);
                this.p3 = 0;
                L0(this.b1, false, this.o1.f);
                lebVar4 = this.o1.b;
                if (lebVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                xl5Var = this.f0;
                if (xl5Var != null) {
                }
                xl5Var2 = this.g0;
                if (xl5Var2 != null) {
                }
                yd8 yd8Var92 = this.o1;
                storyItem8 = yd8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.o1.l();
                yd8Var = this.o1;
                if (!yd8Var.g) {
                }
                ukb ukbVar102 = ((lkb) vd8Var).d;
                ukbVar102.Z0 = false;
                ukbVar102.U();
                yd8 yd8Var102 = this.o1;
                if (yd8Var102.f) {
                }
                if (z8 != this.g1) {
                }
                linearLayout = this.G1;
                if (linearLayout != null) {
                }
                if (this.C2) {
                }
                c12Var = this.C1;
                if (c12Var != null) {
                }
                cp2Var = this.x1;
                if (cp2Var != null) {
                }
                gp7Var = this.A1;
                if (gp7Var != null) {
                }
                if (this.z1 != null) {
                }
                yd8Var2 = this.o1;
                if (yd8Var2.f) {
                }
                if (this.k1) {
                }
                this.k0.setVisibility(8);
                storyItem9 = this.o1.a;
                if (storyItem9 != null) {
                }
                this.l0.q(this.b1, null);
                this.l0.setVisibility(8);
                this.C0.invalidate();
                if (this.q1 != null) {
                }
                z9 = this.d1;
                ImageView imageView322 = this.n0;
                boolean z2422 = this.s2;
                if (z9) {
                }
                this.d0.requestLayout();
                this.j0.e1.append(this.b1, i);
                if (this.k1) {
                }
                this.l0.setLivePlayer(this.j0.B0);
                this.l1 = 0;
                if (this.j0.O0 != null) {
                }
                int i1522 = this.j1;
                this.m1 = i1522;
                int i1622 = this.a1;
                this.n1 = i1622;
                if (this.j0.R0) {
                }
                z10 = this.o1.e;
                b6 b6Var32 = this.V;
                if (z10) {
                }
                yd8 yd8Var1422 = this.o1;
                lebVar5 = yd8Var1422.b;
                if (lebVar5 == null) {
                }
                this.B3 = false;
                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -am.M(44.0f) : 0.0f);
                if (z7) {
                }
                lebVar6 = this.o1.b;
                if (lebVar6 == null) {
                }
                if (this.J1 != null) {
                }
                xd8 xd8Var22 = this.X0;
                this.j0.getClass();
                xd8Var22.a(ukb.D1, false);
                if (this.k1) {
                }
                if (this.c1) {
                }
                ng0 ng0Var22 = this.O0.b;
                feb febVar322 = this.j0.O0;
                ng0Var22.setPadding(0, 0, (febVar322 != null || febVar322.g() == this.n1) ? 0 : am.M(56.0f), 0);
                li7.s1(this.c2).l4.l(this.o1.a);
                if (!z) {
                }
                xl5Var3 = this.g0;
                if (xl5Var3 != null) {
                }
                this.j0.getClass();
                if (ukb.D1) {
                }
                i3 = 0;
                imageView = this.T;
                if (imageView != null) {
                }
                imageView2 = this.U;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.o1.a;
        if (storyItem4 != null) {
            this.j0.P0 = storyItem4.id;
        }
        this.j0.o0.A();
        this.y2 = true;
        if (!this.c1) {
        }
        c1(false);
        yd8 yd8Var72 = this.o1;
        TL_stories.StoryItem storyItem172 = yd8Var72.a;
        leb lebVar92 = yd8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (lebVar92 == null || (kgbVar = lebVar92.c) == null) ? 0 : kgbVar.f) == (storyItem12 == null ? storyItem12.id : (lebVar8 == null || (kgbVar2 = lebVar8.c) == null) ? 0 : kgbVar2.f)) {
        }
        if (z20) {
        }
        ukbVar = this.j0;
        if (ukbVar != null) {
            i6 = this.p3;
            groupCall = rf6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (lebVar8 != null) {
        }
        sc8Var = this.B1;
        if (sc8Var != null) {
        }
        if (this.o1.f) {
        }
        this.K0.c();
        this.w0 = 0L;
        this.y0 = false;
        lebVar3 = this.o1.b;
        if (lebVar3 != null) {
        }
        fd8 fd8Var22 = this.C0;
        e41Var = e41.x;
        if (e41Var != null) {
        }
        this.k0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.O0.setOnSubtitleClick(null);
        this.p3 = 0;
        L0(this.b1, false, this.o1.f);
        lebVar4 = this.o1.b;
        if (lebVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        xl5Var = this.f0;
        if (xl5Var != null) {
        }
        xl5Var2 = this.g0;
        if (xl5Var2 != null) {
        }
        yd8 yd8Var922 = this.o1;
        storyItem8 = yd8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.o1.l();
        yd8Var = this.o1;
        if (!yd8Var.g) {
        }
        ukb ukbVar1022 = ((lkb) vd8Var).d;
        ukbVar1022.Z0 = false;
        ukbVar1022.U();
        yd8 yd8Var1022 = this.o1;
        if (yd8Var1022.f) {
        }
        if (z8 != this.g1) {
        }
        linearLayout = this.G1;
        if (linearLayout != null) {
        }
        if (this.C2) {
        }
        c12Var = this.C1;
        if (c12Var != null) {
        }
        cp2Var = this.x1;
        if (cp2Var != null) {
        }
        gp7Var = this.A1;
        if (gp7Var != null) {
        }
        if (this.z1 != null) {
        }
        yd8Var2 = this.o1;
        if (yd8Var2.f) {
        }
        if (this.k1) {
        }
        this.k0.setVisibility(8);
        storyItem9 = this.o1.a;
        if (storyItem9 != null) {
        }
        this.l0.q(this.b1, null);
        this.l0.setVisibility(8);
        this.C0.invalidate();
        if (this.q1 != null) {
        }
        z9 = this.d1;
        ImageView imageView3222 = this.n0;
        boolean z24222 = this.s2;
        if (z9) {
        }
        this.d0.requestLayout();
        this.j0.e1.append(this.b1, i);
        if (this.k1) {
        }
        this.l0.setLivePlayer(this.j0.B0);
        this.l1 = 0;
        if (this.j0.O0 != null) {
        }
        int i15222 = this.j1;
        this.m1 = i15222;
        int i16222 = this.a1;
        this.n1 = i16222;
        if (this.j0.R0) {
        }
        z10 = this.o1.e;
        b6 b6Var322 = this.V;
        if (z10) {
        }
        yd8 yd8Var14222 = this.o1;
        lebVar5 = yd8Var14222.b;
        if (lebVar5 == null) {
        }
        this.B3 = false;
        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -am.M(44.0f) : 0.0f);
        if (z7) {
        }
        lebVar6 = this.o1.b;
        if (lebVar6 == null) {
        }
        if (this.J1 != null) {
        }
        xd8 xd8Var222 = this.X0;
        this.j0.getClass();
        xd8Var222.a(ukb.D1, false);
        if (this.k1) {
        }
        if (this.c1) {
        }
        ng0 ng0Var222 = this.O0.b;
        feb febVar3222 = this.j0.O0;
        ng0Var222.setPadding(0, 0, (febVar3222 != null || febVar3222.g() == this.n1) ? 0 : am.M(56.0f), 0);
        li7.s1(this.c2).l4.l(this.o1.a);
        if (!z) {
        }
        xl5Var3 = this.g0;
        if (xl5Var3 != null) {
        }
        this.j0.getClass();
        if (ukb.D1) {
        }
        i3 = 0;
        imageView = this.T;
        if (imageView != null) {
        }
        imageView2 = this.U;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (li7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = uma.a0;
        if (i <= 0 || !this.K2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        uma.a0 = i2;
        uma.P(i2);
        ce ceVar = new ce(0, this.b0, getContext());
        ceVar.setTitle(jh6.M0(2131744461, null));
        ceVar.n(jh6.M0(2131744462, null));
        String M0 = jh6.M0(2131746403, null);
        ne neVar = new ne(runnable, (byte) 15);
        ceVar.m0 = M0;
        ceVar.n0 = neVar;
        String M02 = jh6.M0(2131752564, null);
        dc8 dc8Var = new dc8((byte) 2);
        ceVar.o0 = M02;
        ceVar.p0 = dc8Var;
        ceVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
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
        int max = (int) (Math.max(am.e1().x, am.e1().y) / am.p);
        String m = ah4.m(max, max, "_");
        ArrayList arrayList11 = this.r3;
        arrayList11.clear();
        ArrayList arrayList12 = this.s3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.H0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((nb9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.j1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.F0;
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
                ArrayList arrayList14 = this.W0;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.V0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((leb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.b1;
                    storyItem3.dialogId = j;
                    leb s = this.s1.s(j, storyItem3);
                    if (s != null) {
                        K0(s, imageReceiver, m);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !ca7.K4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(vs5.g(str4), m.concat("_pframe"), vs5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(vs5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = gf4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                vs5 b = vs5.b(meb.B(this.c2, storyItem3));
                                String concat = m.concat("_pframe");
                                vs5 c = vs5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = gf4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    gf4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, vs5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !ca7.K4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = meb.B(this.c2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = gf4.H(this.c2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.c2);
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
                            sb2.append(URLEncoder.encode(gf4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + gf4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (ys3.d()) {
                                            gf4.H(this.c2).Z(B, storyItem, 1, 1);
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
                                nb9 nb9Var = new nb9(this);
                                nb9Var.e(sc9.d(tL_mediaAreaSuggestedReaction.reaction));
                                nb9Var.b(this.A0);
                                arrayList10 = arrayList5;
                                arrayList10.add(nb9Var);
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
                ImageReceiver imageReceiver3 = this.G0;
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
                    ArrayList arrayList142 = this.W0;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.V0;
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
        lkb lkbVar = (lkb) this.q1;
        ukb ukbVar = lkbVar.d;
        if (uma.j() && uma.b()) {
            boolean z2 = ukbVar.H0;
            ArrayList arrayList17 = ukbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((tkb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                tkb tkbVar = new tkb(ukbVar, ukbVar.D0, ukbVar.C0);
                tkbVar.setOnSeekUpdate(new sdb(lkbVar, tkbVar, (byte) 28));
                tkbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                tkbVar.document = document;
                if (document != null) {
                    rg4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = rg4.I;
                }
                tkbVar.preparePlayer(uri, ukb.D1, ukb.B1);
                arrayList17.add(tkbVar);
                if (arrayList17.size() > 2) {
                    ((tkb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.e2 = false;
        this.v2 = true;
        this.b3 = false;
        this.d1 = false;
        this.e1 = false;
        long j = this.b1;
        wd8 wd8Var = this.O0;
        zc0 zc0Var = this.N0;
        if (j >= 0) {
            this.c1 = j == djc.h(this.c2).e();
            TLRPC.User X1 = li7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = li7.s1(this.c2).P2(this.b1);
            this.f1 = !djc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.h1 = fi3.j(P2);
            zc0Var.q(X1);
            wd8Var.a.getImageReceiver().U(X1, zc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (this.s1.g(j)) {
                this.b3 = true;
            } else {
                boolean z = o21.a;
            }
            TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = ve2.V(M0);
            this.e1 = !V;
            if (!V && li7.s1(this.c2).N0(-this.b1) == null) {
                zk7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            this.f1 = this.e1 && !ve2.q(M0);
            this.h1 = li7.s1(this.c2).M1(this.b1);
            zc0Var.p(M0);
            wd8Var.a.getImageReceiver().U(M0, zc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            meb mebVar = this.s1;
            long j2 = this.b1;
            vn6 vn6Var = mebVar.m;
            orc orcVar = (orc) vn6Var.f(j2);
            if (orcVar == null) {
                orcVar = new orc(mebVar.a, j2, mebVar);
                vn6Var.k(j2, orcVar);
            }
            orcVar.b(true);
        }
        b1();
        this.j1 = i;
        if (i < 0) {
            this.j1 = 0;
        }
        this.w0 = 0L;
        this.y0 = false;
        this.i3 = null;
        this.j3 = null;
        boolean z2 = this.d1;
        fd8 fd8Var = this.C0;
        ukb ukbVar = this.j0;
        int i2 = 8;
        yd8 yd8Var = this.o1;
        if (z2) {
            l0();
            if (this.B1 == null && (this.e1 || yd8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                sc8 sc8Var = this.B1;
                if (yd8Var.f || (!u0() && this.e1 && (ve2.q(M02) || ve2.s0(M02)))) {
                    i2 = 0;
                }
                sc8Var.setVisibility(i2);
                sc8 sc8Var2 = this.B1;
                boolean z3 = yd8Var.f;
                p0(true);
                sc8Var2.T1(z3);
                this.B1.a2(yd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                hw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = yd8Var.a;
                ukbVar.getClass();
                editField.setText(ukb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            ho hoVar = this.q0;
            e83 e83Var = this.b0;
            if (hoVar == null) {
                ho hoVar2 = new ho(false, false, false);
                this.q0 = hoVar2;
                ad8 ad8Var = this.d0;
                hoVar2.setCallback(ad8Var);
                this.q0.u(e83Var.j(jwb.G6));
                this.q0.w(am.M(14.0f));
                this.s0 = new fn(ad8Var);
            }
            ad8 ad8Var2 = this.p0;
            if (ad8Var2 != null && this.r0 == null) {
                ho hoVar3 = new ho(false, false, false);
                this.r0 = hoVar3;
                hoVar3.setCallback(ad8Var2);
                this.r0.u(e83Var.j(jwb.G6));
                this.r0.w(am.M(14.0f));
                this.t0 = new fn(ad8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            fd8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z4 = yd8Var.f;
            ad8 ad8Var3 = this.w1;
            if (z4) {
                ad8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                ad8Var3.setVisibility(0);
                sc8 sc8Var3 = this.B1;
                if (sc8Var3 != null) {
                    sc8Var3.setVisibility(8);
                }
            }
            sc8 sc8Var4 = this.B1;
            if (sc8Var4 != null) {
                boolean z5 = yd8Var.f;
                p0(true);
                sc8Var4.T1(z5);
                this.B1.a2(yd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ukbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (ukbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ukbVar.P0 < ((Integer) j10.g(1, this.Z0)).intValue()) {
                            indexOf = this.Z0.size() - 1;
                        }
                    }
                    this.j1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.W0.isEmpty();
                    ArrayList arrayList2 = this.V0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.s1.f.get(this.b1)) {
                                this.j1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.j1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            fd8Var.invalidate();
            invalidate();
        } else {
            if (this.B1 == null) {
                f0();
            }
            if (this.f1 && this.G1 == null) {
                j0();
            }
            if (this.G1 != null) {
                if (this.f1 || this.g1) {
                    Y0();
                }
                this.G1.setVisibility(((!this.f1 || yd8Var.f) && !this.g1) ? 8 : 0);
            }
            lgb lgbVar = this.J1;
            if (lgbVar != null) {
                lgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            sc8 sc8Var5 = this.B1;
            if (sc8Var5 != null) {
                sc8Var5.setVisibility((u0() || rjc.C(this.b1)) ? 8 : 0);
                sc8 sc8Var6 = this.B1;
                boolean z6 = yd8Var.f;
                p0(true);
                sc8Var6.T1(z6);
                this.B1.a2(yd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                hw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = yd8Var.a;
                ukbVar.getClass();
                editField2.setText(ukb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = li7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    li7.s1(this.c2).f3(li7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            ad8 ad8Var4 = this.w1;
            if (ad8Var4 != null) {
                ad8Var4.setVisibility(8);
            }
            fd8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.g1;
        TextView textView = this.H1;
        if (z) {
            if (textView != null) {
                textView.setText(jh6.M0(2131748550, null));
            }
            TextView textView2 = this.I1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(jh6.M0(this.e1 ? 2131744238 : 2131744066, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(jh6.M0(2131744065, null));
        }
    }

    public final void Z() {
        jd8 jd8Var = this.k0;
        if (jd8Var.W.w()) {
            jd8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        ukb ukbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((leb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ukbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(ukbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (ukbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ukbVar.P0 < ((Integer) j10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = ukbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !ukbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.V0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.U0.max_read_id) {
                        this.j1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.j1 == -1) {
            this.j1 = 0;
        }
    }

    public final void a0() {
        if (this.k1) {
            ((lkb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var == null || this.c3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(ukb.B1 - 0.2f) < 0.05f) {
                this.d3.setSubtext(jh6.M0(2131743145, null));
            } else if (Math.abs(ukb.B1 - 0.5f) < 0.05f) {
                this.d3.setSubtext(jh6.M0(2131743147, null));
            } else if (Math.abs(ukb.B1 - 1.0f) < 0.05f) {
                this.d3.setSubtext(jh6.M0(2131743148, null));
            } else if (Math.abs(ukb.B1 - 1.5f) < 0.05f) {
                this.d3.setSubtext(jh6.M0(2131743149, null));
            } else {
                float abs = Math.abs(ukb.B1 - 2.0f);
                c8 c8Var2 = this.d3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(jh6.M0(2131743146, null));
                } else {
                    c8Var2.setSubtext(jh6.a0(null, null, 2131743150, cxa.a(ukb.B1).concat("x")));
                }
            }
        }
        this.c3.C0(z, ukb.B1);
    }

    public final void b0(boolean z) {
        if (this.B1 != null && this.F2 && this.A0) {
            gc8 gc8Var = this.o3;
            am.r(gc8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            yd8 yd8Var = this.o1;
            if ((z2 && !yd8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
                return;
            }
            if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(t7b.U0(jh6.a0(null, null, 2131743500, jh6.E(this.h1, ','))), z);
                return;
            }
            if (!yd8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.K2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.B1.getEditField().getPaint().measureText(jh6.a0(null, null, 2131744464, String.format(locale, "%02d:%02d", 99, 99)));
                    this.B1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.B1.getEditField().getMeasuredWidth();
                    sc8 sc8Var = this.B1;
                    if (f >= measuredWidth) {
                        String a0 = jh6.a0(null, null, 2131744464, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        sc8Var.e = a0;
                        sc8Var.f = format;
                        sc8Var.w2(z);
                    } else {
                        sc8Var.V1(jh6.a0(null, null, 2131744465, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    am.g3(gc8Var, 1000L);
                    return;
                }
            }
            this.K2 = false;
            this.B1.setEnabled(true);
            boolean z3 = yd8Var.f;
            sc8 sc8Var2 = this.B1;
            if (!z3) {
                sc8Var2.V1(jh6.M0(this.e1 ? 2131745906 : 2131745911, null), z);
                return;
            }
            long starsPrice = sc8Var2.getStarsPrice();
            sc8 sc8Var3 = this.B1;
            if (starsPrice <= 0) {
                sc8Var3.V1(jh6.M0(2131751964, null), z);
                return;
            }
            sc8Var3.V1(t7b.a1(false, jh6.a0(null, null, 2131751963, jh6.E((int) starsPrice, ',')), this.B1.i7), z);
            wo2 wo2Var = this.B1.i7[0];
            if (wo2Var != null) {
                wo2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        feb febVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        ukb ukbVar = this.j0;
        if (!ukbVar.N0) {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (febVar = ukbVar.O0) != null) {
                if (febVar instanceof zdb) {
                    arrayList3.clear();
                    ArrayList E = li7.s1(this.c2).O1().E(this.b1);
                    String str = ((zdb) ukbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            leb lebVar = (leb) E.get(i2);
                            kgb kgbVar = lebVar.c;
                            if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, str)) {
                                arrayList3.add(lebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    ca7 f = ukbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ukbVar.O0 != null) {
                while (i < ukbVar.O0.i.size()) {
                    arrayList.add(((ca7) ukbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ukbVar.Q0;
                if (peerStories == null || fi3.n(peerStories.peer) != this.b1) {
                    x = this.s1.x(this.b1);
                    this.U0 = x;
                    if (x == null) {
                        x = this.s1.y(this.b1);
                        this.U0 = x;
                    }
                } else {
                    x = ukbVar.Q0;
                    this.U0 = x;
                }
                this.d2 = 0;
                if (x != null) {
                    this.d2 = x.stories.size();
                    arrayList.addAll(this.U0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.s1.E(this.b1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!ukbVar.S0) {
            arrayList.add(ukbVar.T0);
        }
        this.a1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.S2) {
            if (this.R2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.Y1;
            ec9 ec9Var = this.R2;
            if (i > 0) {
                am.w1(ec9Var.getReactionsWindow().c);
                return true;
            }
            ec9Var.getReactionsWindow().d();
            return true;
        }
        dd8 dd8Var = this.J0;
        if (dd8Var != null) {
            xl5 xl5Var = dd8Var.c;
            if (xl5Var != null) {
                xl5Var.f(true);
                dd8Var.c = null;
            }
            dd8Var.b = null;
            dd8Var.invalidate();
            dd8Var.b(false);
        }
        jd8 jd8Var = this.k0;
        if (jd8Var.W.w()) {
            jd8Var.W.e(false);
            return true;
        }
        xl5 xl5Var2 = this.f0;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        xl5 xl5Var3 = this.g0;
        if (xl5Var3 != null) {
            xl5Var3.f(true);
        }
        yl5 yl5Var = this.w2;
        if (yl5Var != null) {
            yl5Var.a();
        }
        ud8 ud8Var = this.T0;
        if (ud8Var != null && ud8Var.a) {
            ud8Var.a();
            return true;
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null && sc8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            ce ceVar = alertDialog$Builder.a;
            if (z) {
                ceVar.S = jh6.M0(2131751354, null);
                ceVar.U = jh6.M0(2131751355, null);
            } else {
                ceVar.S = jh6.M0(2131751351, null);
                ceVar.U = jh6.M0(2131751352, null);
            }
            alertDialog$Builder.j(jh6.M0(2131751353, null), new ec8(this, b));
            alertDialog$Builder.g(jh6.M0(2131751730, null), null);
            ((lkb) this.q1).h(ceVar);
            return true;
        }
        ec9 ec9Var2 = this.F1;
        if (ec9Var2 != null && ec9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        sc8 sc8Var2 = this.B1;
        if (sc8Var2 != null && sc8Var2.T0()) {
            int i2 = this.Y1;
            sc8 sc8Var3 = this.B1;
            if (i2 > 0) {
                am.w1(sc8Var3.getEmojiView());
                return true;
            }
            sc8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < am.M(20.0f)) {
            if (jd8Var.getVisibility() != 0 || jd8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            jd8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
        sc8 sc8Var4 = this.B1;
        if (sc8Var4 != null) {
            long j = this.b1;
            TL_stories.StoryItem storyItem = this.o1.a;
            Editable editText = sc8Var4.getEditText();
            this.j0.getClass();
            ukb.N(j, storyItem, editText);
        }
        am.w1(this.B1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        t02 t02Var;
        boolean z2;
        int i2;
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem == null) {
            storyItem = yd8Var.c;
        }
        boolean z3 = this.d1;
        if (z3 || this.c1) {
            if (storyItem == null) {
                this.a2.setText("");
                this.f2.setVisibility(8);
                this.b2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            ukb ukbVar = this.j0;
            ad8 ad8Var = this.d0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.a2.setText(ukbVar.O0 == null ? jh6.M0(2131747785, null) : jh6.M0(2131747784, null));
                    this.a2.setTranslationX(am.M(16.0f));
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = li7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.b2.b(i5, this.c2, b2);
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
                        t02Var = this.b2;
                        if (i6 >= i) {
                            break;
                        }
                        t02Var.b(i6, this.c2, null);
                        i6++;
                    }
                    t02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        wo2 wo2Var = new wo2(R.drawable.mini_views_likes, 0);
                        wo2Var.y = -53704;
                        wo2Var.n = am.M(0.2f);
                        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        wo2 wo2Var2 = new wo2(R.drawable.mini_repost_story, 0);
                        wo2Var2.y = -14161823;
                        wo2Var2.n = am.M(0.2f);
                        spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder);
                    t02 t02Var2 = this.b2;
                    if (i5 == 0) {
                        t02Var2.setVisibility(8);
                        this.a2.setTranslationX(am.M(16.0f));
                    } else {
                        t02Var2.setVisibility(0);
                        this.a2.setTranslationX(am.M(10.0f) + kq1.j(i5, 1, am.M(20.0f), am.M(24.0f) + am.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                }
                ad8Var.getLayoutParams().width = am.M(40.0f);
                this.o0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            ho hoVar = this.r0;
            if (hoVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.v0 = false;
            } else {
                hoVar.t(Integer.toString(i2), z && this.v0, true);
                this.v0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.q0.t(Integer.toString(i7), z && this.u0, true);
                this.u0 = true;
                z2 = true;
            } else {
                this.u0 = false;
                z2 = false;
            }
            if (!z) {
                this.s0.e(true, z2 ? 1.0f : 0.0f);
                fn fnVar = this.t0;
                if (fnVar != null) {
                    fnVar.e(true, this.v0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
            if (!(this.e1 && (ve2.q(M0) || ve2.s0(M0))) && storyItem.views.views_count > 0) {
                this.a2.setText(ukbVar.O0 == null ? jh6.M0(2131747785, null) : jh6.M0(2131747784, null));
                this.a2.setTranslationX(am.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new wo2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) am.p0(storyItem.views.views_count, 0));
                this.a2.setText(spannableStringBuilder2);
            } else {
                this.a2.setText("");
            }
            ad8Var.getLayoutParams().width = (int) (am.M(40.0f) + (this.u0 ? this.q0.d + am.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = am.M(40.0f) + ad8Var.getLayoutParams().width;
            ad8 ad8Var2 = this.p0;
            if (ad8Var2 != null) {
                ad8Var2.getLayoutParams().width = (int) (am.M(40.0f) + (this.v0 ? this.r0.d + am.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += ad8Var2.getLayoutParams().width;
                ad8Var2.requestLayout();
            }
            this.w1.requestLayout();
            ad8Var.requestLayout();
            this.b2.setVisibility(8);
            this.f2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = yd8Var.a;
            dd8 dd8Var = this.J0;
            if (storyItem2 == null) {
                dd8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < dd8Var.getChildCount(); i8++) {
                if (dd8Var.getChildAt(i8) instanceof iib) {
                    ((iib) dd8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.i2 == null) {
            o51 o51Var = new o51(this, getContext(), this.b0);
            this.i2 = o51Var;
            o51Var.d3 = new wc8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            o51 o51Var2 = this.i2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.i2;
            o51Var3.Y0 = new xc8(this);
            o51Var3.j0().setText(this.B1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void d1() {
        /*
            Method dump skipped, instructions count: 1590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zd8.d1():void");
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rf6 rf6Var;
        int i3 = ru7.A5;
        ukb ukbVar = this.j0;
        boolean z = false;
        if (i == i3 || (i == ru7.C5 && ukbVar.O0 == objArr[0])) {
            vd8 vd8Var = this.q1;
            if (vd8Var == null || !((lkb) vd8Var).d.H0) {
                if (this.k1) {
                    b1();
                    if (this.a1 == 0) {
                        if (this.e2) {
                            return;
                        }
                        this.e2 = true;
                        ((lkb) this.q1).j();
                        return;
                    }
                    int i4 = this.j1;
                    ArrayList arrayList = this.V0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.W0;
                    if (i4 >= arrayList2.size() + size) {
                        this.j1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.c1 || this.d1) {
                        c1(true);
                    }
                }
                TL_stories.PeerStories peerStories = ukbVar.Q0;
                if (peerStories != null) {
                    this.s1.U(peerStories, true);
                } else {
                    long j = this.b1;
                    if (j != 0) {
                        meb mebVar = this.s1;
                        TL_stories.PeerStories x = mebVar.x(j);
                        if (x == null) {
                            x = mebVar.y(j);
                            z = true;
                        }
                        mebVar.U(x, z);
                    }
                }
                c8 c8Var = this.S0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.s1.L(this.b1) && this.o1.e && !uma.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ru7.p3) {
            W0(false);
            return;
        }
        if (i == ru7.n4) {
            this.k0.b0.invalidate();
            return;
        }
        if (i == ru7.I5) {
            b0(true);
            return;
        }
        if (i == ru7.e3) {
            ty n = li7.s1(this.c2).O1().n();
            if (n == null || !n.a(this.c2, 1) || this.q1 == null) {
                return;
            }
            zv0 zv0Var = new zv0(this, (byte) 9);
            Context X = am.X(getContext());
            if (X == null) {
                X = LaunchActivity.I1;
            }
            ((lkb) this.q1).h(new da6(n.b(), this.c2, null, X, zv0Var));
            return;
        }
        if (i == ru7.l3) {
            TL_account.RequirementToContact P2 = li7.s1(this.c2).P2(this.b1);
            boolean z2 = this.b1 >= 0 && !djc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.f1 == z2 && this.h1 == fi3.j(P2)) {
                return;
            }
            this.f1 = z2;
            this.h1 = fi3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == ru7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != ru7.H2) {
            if (i == ru7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (ukbVar == null || (rf6Var = ukbVar.B0) == null || rf6Var.j() != longValue) {
            return;
        }
        W0(false);
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.Q(true);
            this.B1.G2(true);
            b0(true);
        }
        nc8 nc8Var = this.l0;
        if (nc8Var != null) {
            rf6 rf6Var2 = nc8Var.Q;
            if (nc8Var.I != (rf6Var2 != null ? rf6Var2.m() : 0L)) {
                nc8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zx1 zx1Var;
        Canvas canvas2;
        ho hoVar;
        ho hoVar2;
        d1();
        if (this.d1 && (hoVar2 = this.q0) != null) {
            hoVar2.setBounds(0, 0, getMeasuredWidth(), am.M(40.0f));
        }
        if (this.d1 && (hoVar = this.r0) != null) {
            hoVar.setBounds(0, 0, getMeasuredWidth(), am.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        ad8 ad8Var = this.d0;
        if (z) {
            float measuredWidth = (ad8Var.getMeasuredWidth() / 2.0f) + ad8Var.getX() + linearLayout.getX();
            float measuredHeight = (ad8Var.getMeasuredHeight() / 2.0f) + ad8Var.getY() + linearLayout.getY();
            int M = am.M(24.0f);
            float f = M / 2.0f;
            float U1 = am.U1(this.W2, measuredWidth - f, r63.g.getInterpolation(this.V2));
            float U12 = am.U1(this.X2, measuredHeight - f, this.V2);
            int X1 = am.X1(this.V2, this.Y2, M);
            if (this.P2) {
                pm pmVar = this.O2;
                if (pmVar != null) {
                    float f2 = X1;
                    pmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (ad8Var.getMeasuredWidth() / 2.0f) + ad8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ad8Var.getMeasuredHeight() / 2.0f) + ad8Var.getY() + linearLayout.getY();
            int M2 = am.M(120.0f);
            if (this.P2) {
                rm rmVar = this.M2;
                if (rmVar != null) {
                    float f4 = M2 / 2.0f;
                    rmVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.M2.b(canvas);
                    if (this.M2.c()) {
                        this.M2.d(this);
                        this.M2 = null;
                        this.Q2 = false;
                    }
                } else {
                    this.Q2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.L2;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.Q2 = false;
                }
            }
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            zx1 zx1Var2 = sc8Var.n2;
            zx1 zx1Var3 = sc8Var.o2;
            if (sc8Var.getAlpha() == 0.0f || (zx1Var = sc8Var.f1) == null || zx1Var.getParent() == null || sc8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(sc8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + sc8Var.getX(), sc8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + sc8Var.getY());
            if (sc8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, sc8Var.getMeasuredWidth(), sc8Var.getMeasuredHeight(), (int) (sc8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            sc8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v45 v45Var;
        float M;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        sc8 sc8Var = this.B1;
        Paint paint = this.N1;
        ad8 ad8Var = this.d0;
        xd8 xd8Var = this.X0;
        if (view == sc8Var) {
            float f = this.Q1;
            yd8 yd8Var = this.o1;
            if (f > 0.0f && !yd8Var.f) {
                xd8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xd8Var.l);
            }
            RectF rectF = xd8Var.h;
            RectF rectF2 = xd8Var.i;
            RectF rectF3 = xd8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + am.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = am.M(40.0f);
            if (yd8Var.f) {
                M = am.M(46.0f);
                M2 = am.M(46.0f);
                gp7 gp7Var = this.A1;
                if (gp7Var != null && gp7Var.getVisibility() == 0) {
                    M2 += am.M(46.0f);
                }
            } else {
                if (this.s2) {
                    M2 += am.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += am.M(46.0f);
                }
                if (ad8Var != null && ad8Var.getVisibility() == 0) {
                    M2 = (M2 - am.M(40.0f)) + ad8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(am.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - am.M(5.0f)) - am.M(38.0f), (getMeasuredWidth() - am.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - am.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            this.B1.getEditField().setTranslationY(ah4.A(1.0f, this.Q1, -am.M(2.0f), this.B1.getMeasuredHeight() > am.M(50.0f) ? ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - am.M(50.0f))) + 0.0f : 0.0f));
            float M3 = am.M(50.0f) / 2.0f;
            am.Y1(this.Q1, rectF2, xd8Var.h, rectF3);
            rm0 rm0Var = this.L1;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                rm0Var.s(M3);
                rm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                rm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.Q1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (sc8Var != null && sc8Var.U0(view)) {
                float M4 = am.M(30.0f);
                RectF rectF4 = xd8Var.k;
                RectF rectF5 = xd8Var.k;
                rectF4.set(0.0f, view.getY() + am.M(1.0f), getWidth(), am.M(20.0f) + getHeight());
                this.A3.rewind();
                this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.A3);
                rm0 rm0Var2 = this.M1;
                if (rm0Var2 != null) {
                    rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    rm0Var2.t(M4, M4, M4, M4);
                    rm0Var2.setAlpha(ru7.d4);
                    rm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.F1 || this.B1 == null) {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (ad8Var.getY() + (-(r2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - am.M(18.0f));
                } else {
                    fd8 fd8Var = this.C0;
                    if (view == fd8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (v45Var = this.g3) != null && !v45Var.r) {
                        RecordingCanvas h = v45Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(vo2.f(0.2f, -16777216, -1));
                        h.translate(fd8Var.getX(), fd8Var.getY());
                        view.draw(h);
                        v45Var.i();
                    }
                }
            } else {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - am.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 != null || getContext() == null) {
            return;
        }
        cp2 cp2Var = new cp2(getContext(), this.h3);
        this.x1 = cp2Var;
        cp2Var.setOnClickListener(new hc8(this, (byte) 5));
        addView(this.x1, b1f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        e83 e83Var = this.b0;
        sc8 sc8Var = new sc8(this, am.X(getContext()), this, new yv0(e83Var, (byte) 4));
        this.B1 = sc8Var;
        hw3 editField = sc8Var.getEditField();
        editField.getClass();
        zv3 zv3Var = new zv3(editField, (byte) 0);
        editField.u0 = zv3Var;
        zv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        zv3 zv3Var2 = new zv3(editField, (byte) 1);
        editField.v0 = zv3Var2;
        zv3Var2.b = 5;
        zv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new tc8(this));
        setDelegate(this.B1);
        sc8 sc8Var2 = this.B1;
        sc8Var2.i6 = false;
        sc8Var2.j6 = true;
        if (this.o1.f) {
            sc8Var2.F1(false, false, false);
        } else {
            sc8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        sc8 sc8Var3 = this.B1;
        sc8Var3.k6 = true;
        addView(sc8Var3, b1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.G2(false);
        }
        this.B1.v3 = this.Z1;
        k40 k40Var = this.m2;
        ((ArrayList) k40Var.g).add(this.C0);
        ((ArrayList) k40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        c12 c12Var = new c12(getContext(), e83Var, this.h3, this.f3);
        this.C1 = c12Var;
        c12Var.setOnClickListener(new ec8(this, (byte) 2));
        addView(this.C1, b1f.e(57, ru7.W4, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        lgb lgbVar = new lgb(getContext(), this.b0);
        this.J1 = lgbVar;
        lgbVar.setOnClickListener(new hc8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, b1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.Z0;
    }

    public long getCurrentPeer() {
        return this.b1;
    }

    public int getListPosition() {
        return this.l1;
    }

    public Bitmap getPlayingBitmap() {
        fd8 fd8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(fd8Var.getWidth(), fd8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public meb getStoriesController() {
        return li7.s1(this.c2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.d2, this.V0.size()) + this.W0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.V0;
    }

    public final void h0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        gp7 gp7Var = new gp7(getContext(), this.h3);
        this.A1 = gp7Var;
        gp7Var.setOnClickListener(new hc8(this, (byte) 9));
        gp7 gp7Var2 = this.A1;
        rf6 rf6Var = rf6.N;
        boolean z = true;
        gp7Var2.b(rf6Var != null && rf6Var.r(), false);
        gp7 gp7Var3 = this.A1;
        rf6 rf6Var2 = rf6.N;
        if (rf6Var2 != null && !rf6Var2.G) {
            z = false;
        }
        gp7Var3.a(z, false);
        addView(this.A1, b1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.z1 != null || getContext() == null) {
            return;
        }
        this.y1 = new h28(getContext(), this.c2);
        i28 i28Var = new i28(getContext(), this.y1, this.h3);
        this.z1 = i28Var;
        i28Var.setOnClickListener(new hc8(this, (byte) 10));
        this.z1.setOnLongClickListener(new jc8(this, (byte) 1));
        addView(this.z1, b1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.y1, b1f.d(ru7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.G1 != null) {
            return;
        }
        if (this.B1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.G1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.H1 = textView;
        textView.setTextColor(-8026747);
        this.H1.setTextSize(1, 16.0f);
        this.H1.setText(jh6.M0(this.e1 ? 2131744238 : 2131744066, null));
        TextView textView2 = new TextView(getContext());
        this.I1 = textView2;
        textView2.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView3 = this.I1;
        int M = am.M(40.0f);
        textView3.setBackground(jwb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        n7f.a(this.I1);
        this.I1.setText(jh6.M0(2131744065, null));
        this.I1.setPadding(am.M(7.0f), 0, am.M(7.0f), 0);
        this.G1.addView(imageView, b1f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, b1f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, b1f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, b1f.d(-1, -1.0f, ru7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        zb zbVar = new zb(getContext(), (byte) 29);
        this.B2 = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(vo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(jh6.M0(2131744064, null));
        addView(this.B2, b1f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        ad8 ad8Var = new ad8(this, getContext(), (byte) 0);
        this.w1 = ad8Var;
        ad8Var.setClickable(true);
        addView(this.w1, b1f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.f2 = k91Var;
        k91Var.setOnClickListener(new hc8(this, (byte) 8));
        this.w1.addView(this.f2, b1f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.b2 = t02Var;
        t02Var.setAvatarsTextSize(am.M(18.0f));
        this.w1.addView(this.b2, b1f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, b1f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        k91 k91Var2 = this.f2;
        int M = am.M(15.0f);
        int o = vo2.o(-1, ru7.E1);
        k91Var2.setBackground(jwb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(jwb.N(vo2.o(-1, ru7.E1), -am.M(2.0f), -am.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.o1.f) {
            return;
        }
        boolean p = djc.h(this.c2).p();
        e83 e83Var = this.b0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, jh6.M0(2131744463, null), false, e83Var).setOnClickListener(new hc8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        oc8 oc8Var = new oc8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, jh6.M0(2131744463, null), false, e83Var);
        c.setOnClickListener(new hc8(this, (byte) 13));
        c.setIcon(oc8Var);
    }

    public final void n0() {
        if (this.A2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(am.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131744026, null));
        int i = jwb.G6;
        e83 e83Var = this.b0;
        hxb.X(textView, i, e83Var);
        TextView textView2 = new TextView(getContext());
        n7f.a(textView2);
        textView2.setText(jh6.M0(2131754215, null));
        int i2 = jwb.Hi;
        hxb.X(textView2, i2, e83Var);
        textView2.setPadding(am.M(16.0f), am.M(12.0f), am.M(16.0f), am.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 15.0f);
        int M = am.M(8.0f);
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, e83Var);
        int o = vo2.o(jwb.w0(i2, e83Var), 30);
        pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
        dxb M2 = hxb.M(i3);
        dxb g = hxb.g(i2, 30);
        textView2.setBackground(i0);
        hxb.j(textView2, i0, M2, g, e83Var);
        textView2.setOnClickListener(new hc8(this, (byte) 6));
        linearLayout.addView(textView, b1f.o(-1, -2));
        linearLayout.addView(textView2, b1f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.C0.addView(frameLayout);
        this.A2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = jh6.M0(u0() ? 2131751523 : 2131751446, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(u0() ? 2131751524 : 2131751447, null);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new ec8(this, b));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new dc8((byte) 1));
        ((lkb) this.q1).h(ceVar);
        ceVar.i();
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
        this.E0.I();
        this.G0.I();
        this.F0.I();
        this.L2.I();
        this.N2.I();
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                ru7.f(this.c2).b(this, ru7.V);
                ru7.f(this.c2).b(this, ru7.H2);
                ru7.f(this.c2).b(this, ru7.A5);
                ru7.f(this.c2).b(this, ru7.p3);
                ru7.f(this.c2).b(this, ru7.C5);
                ru7.f(this.c2).b(this, ru7.I5);
                ru7.f(this.c2).b(this, ru7.e3);
                ru7.f(this.c2).b(this, ru7.l3);
                ru7.f(this.c2).b(this, ru7.E);
                ru7.e().b(this, ru7.n4);
                return;
            }
            ((nb9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.E0.K();
        this.G0.K();
        this.F0.K();
        this.L2.K();
        this.N2.K();
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.h1();
        }
        pm pmVar = this.O2;
        if (pmVar != null) {
            pmVar.o(this);
            this.O2 = null;
        }
        rm rmVar = this.M2;
        if (rmVar != null) {
            rmVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                ru7.f(this.c2).n(this, ru7.V);
                ru7.f(this.c2).n(this, ru7.H2);
                ru7.f(this.c2).n(this, ru7.A5);
                ru7.f(this.c2).n(this, ru7.p3);
                ru7.f(this.c2).n(this, ru7.C5);
                ru7.f(this.c2).n(this, ru7.I5);
                ru7.f(this.c2).n(this, ru7.e3);
                ru7.f(this.c2).n(this, ru7.l3);
                ru7.f(this.c2).n(this, ru7.E);
                ru7.e().n(this, ru7.n4);
                return;
            }
            ((nb9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), am.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042c  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        r rVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        ec9 ec9Var;
        uc8 uc8Var;
        ukb ukbVar = this.j0;
        if (ukbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = am.m;
        }
        byte b = 0;
        if (this.k1 && this.z2 == null) {
            this.Y1 = ((lkb) this.q1).d.q0;
        } else {
            this.Y1 = 0;
        }
        int size = ukbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Y1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Y1 < am.M(20.0f)) {
            this.Y1 = 0;
        }
        int i3 = this.Y1;
        ec9 ec9Var2 = this.R2;
        if (ec9Var2 == null || ec9Var2.getReactionsWindow() == null || this.R2.getReactionsWindow().r) {
            sc8 sc8Var = this.B1;
            if (sc8Var != null && (sc8Var.T0() || this.B1.Z3)) {
                int measuredHeight = this.B1.getEmojiView().getMeasuredHeight();
                sc8 sc8Var2 = this.B1;
                if (measuredHeight == 0) {
                    i3 = sc8Var2.getEmojiPadding();
                } else if (sc8Var2.o4) {
                    sc8Var2.R();
                    i3 = this.B1.getStickersExpandedHeight();
                } else {
                    i3 = sc8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.R2.getReactionsWindow().c.animate().translationY(-this.Y1).setDuration(250L).setInterpolator(jb.w).start();
            i3 = 0;
        }
        boolean z2 = this.V1;
        int i4 = this.O1;
        wd8 wd8Var = this.O0;
        byte b2 = 1;
        if (i4 != i3) {
            this.V1 = false;
            yd8 yd8Var = this.o1;
            if (i3 <= 0 || !this.k1) {
                f = 8.0f;
                sc8 sc8Var3 = this.B1;
                if (sc8Var3 != null) {
                    ukb.N(this.b1, yd8Var.a, sc8Var3.getEditText());
                }
            } else {
                this.V1 = true;
                this.I2 = false;
                this.T1 = i3;
                if (this.F1 == null) {
                    f = 8.0f;
                    ec9 ec9Var3 = new ec9(1, this.c2, new yv0(this.b0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.F1 = ec9Var3;
                    ec9Var3.setHint(jh6.M0(this.e1 ? 2131744239 : 2131744076, null));
                    ec9 ec9Var4 = this.F1;
                    ec9Var4.O0 = true;
                    addView(ec9Var4, this.i0, b1f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.F1.setDelegate(new cd8(this));
                    this.F1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.F1.setFragment(LaunchActivity.Q());
                this.F1.setHint(jh6.M0(this.e1 ? 2131744239 : 2131744076, null));
                oc9 oc9Var = oc9.B;
                if (oc9Var != null) {
                    oc9Var.l = true;
                }
                oc9 oc9Var2 = oc9.C;
                if (oc9Var2 != null) {
                    oc9Var2.l = true;
                }
            }
            sc8 sc8Var4 = this.B1;
            if (sc8Var4 != null) {
                sc8Var4.a2(yd8Var.f && !p0(true) && this.V1, true);
            }
            if (this.V1 && (uc8Var = this.D2) != null) {
                uc8Var.setVisibility(0);
            }
            if (!this.V1 && (ec9Var = this.F1) != null) {
                ec9Var.k();
            }
            wd8Var.setEnabled(!this.V1);
            if (this.B1 != null) {
                am.W3(null, !this.V1, 0.1f, true, true);
            }
            if (this.k1 && this.V1) {
                ukb ukbVar2 = ((lkb) this.q1).d;
                if (!ukbVar2.y) {
                    ukbVar2.y = true;
                    ukbVar2.U();
                }
            }
            this.O1 = i3;
            ValueAnimator valueAnimator = this.P1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.n2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, i3);
            this.P1 = ofFloat;
            ofFloat.addUpdateListener(new kc8(this, b));
            this.P1.addListener(new qc8(this, b2));
            boolean z3 = this.V1;
            ValueAnimator valueAnimator2 = this.P1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.P1.setInterpolator(jb.w);
                ukbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.P1.setInterpolator(r63.h);
            }
            this.P1.start();
            boolean z4 = this.V1;
            if (z4 != z2) {
                if (z4) {
                    dq dqVar = this.p1;
                    Canvas canvas = (Canvas) dqVar.b;
                    Bitmap bitmap = (Bitmap) dqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (am.B(am.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(vo2.o(-1, ru7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (yd8Var.f) {
                        xl5 xl5Var = this.D1;
                        if (xl5Var != null) {
                            if (!xl5Var.W) {
                                removeView(xl5Var);
                            }
                        }
                        if (!p0(true) && li7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            li7.e1().edit().putInt("taptostoryhighlighthint", li7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            xl5 xl5Var2 = new xl5(getContext(), 3);
                            this.D1 = xl5Var2;
                            xl5Var2.u(jh6.M0(2131748540, null));
                            this.D1.setPadding(am.M(f), 0, am.M(f), 0);
                            xl5 xl5Var3 = this.D1;
                            xl5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            xl5Var3.r0 = new m38(this, xl5Var2, (byte) 17);
                            addView(xl5Var3, b1f.e(-1, 100, 87));
                            this.D1.w();
                            d1();
                        }
                    }
                } else {
                    sc8 sc8Var5 = this.B1;
                    if (sc8Var5 != null) {
                        sc8Var5.getEditField().clearFocus();
                    }
                    xl5 xl5Var4 = this.D1;
                    if (xl5Var4 != null) {
                        xl5Var4.f(true);
                    }
                }
                this.U1 = true;
            } else {
                this.U1 = false;
            }
        } else {
            f = 8.0f;
        }
        sc8 sc8Var6 = this.B1;
        if (sc8Var6 != null && sc8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.B1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        fd8 fd8Var = this.C0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fd8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > am.M(64.0f);
        this.X1 = z5;
        int M2 = (size - ((z5 ? am.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.X1) {
            this.k2 = (((-M2) + size) - size2) - am.M(64.0f);
        } else {
            this.k2 = ((-M2) + size) - size2;
        }
        if (this.X1 != this.W1) {
            fd8Var.setLayoutParams(layoutParams2);
        }
        ad8 ad8Var = this.w1;
        if (ad8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ad8Var.getLayoutParams();
            if (this.X1) {
                layoutParams3.topMargin = am.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - am.M(48.0f);
            }
        }
        zb zbVar = this.B2;
        if (zbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) zbVar.getLayoutParams();
            boolean z6 = this.X1;
            zb zbVar2 = this.B2;
            if (z6) {
                c = 0;
                zbVar2.setTextColor(vo2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = am.M(12.0f) + M2 + size2;
                rVar = this.j2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = gp9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = am.M(64.0f) + i3;
                    }
                }
                z = this.X1;
                jd8 jd8Var = this.k0;
                LinearLayout linearLayout = this.o0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - am.M(12.0f)) - am.M(40.0f);
                    int M3 = this.c1 ? am.M(40.0f) : am.M(56.0f);
                    ((FrameLayout.LayoutParams) jd8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.W1 != this.X1) {
                        jd8Var.setLayoutParams((FrameLayout.LayoutParams) jd8Var.getLayoutParams());
                    }
                    jd8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = am.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) jd8Var.getLayoutParams()).bottomMargin = am.M(f);
                    if (this.W1 != this.X1) {
                        jd8Var.setLayoutParams((FrameLayout.LayoutParams) jd8Var.getLayoutParams());
                    }
                    jd8Var.u0 = am.M(f);
                }
                this.v2 = true;
                M = am.M(48.0f);
                if (this.c0.getVisibility() == 0) {
                    M += am.M(60.0f);
                }
                if (this.V.getVisibility() == 0) {
                    M += am.M(40.0f);
                }
                ng0 ng0Var = wd8Var.b;
                TextView[] textViewArr = wd8Var.c;
                layoutParams = (FrameLayout.LayoutParams) ng0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    wd8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.W1 = this.X1;
            }
            zbVar2.setTextColor(vo2.o(-1, ru7.U2));
            layoutParams4.topMargin = ((M2 + size2) - am.M(12.0f)) - am.M(40.0f);
        }
        c = 0;
        rVar = this.j2;
        if (rVar != null) {
        }
        z = this.X1;
        jd8 jd8Var2 = this.k0;
        LinearLayout linearLayout2 = this.o0;
        if (z) {
        }
        this.v2 = true;
        M = am.M(48.0f);
        if (this.c0.getVisibility() == 0) {
        }
        if (this.V.getVisibility() == 0) {
        }
        ng0 ng0Var2 = wd8Var.b;
        TextView[] textViewArr2 = wd8Var.c;
        layoutParams = (FrameLayout.LayoutParams) ng0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.W1 = this.X1;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = -1.0f;
        this.v2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        rf6 rf6Var;
        TLRPC.Peer l;
        long e = djc.h(this.c2).e();
        long j = this.b1;
        ukb ukbVar = this.j0;
        if (j >= 0) {
            if (ukbVar == null || (rf6Var = ukbVar.B0) == null || !rf6Var.o()) {
                return false;
            }
            return !z || (l = ukbVar.B0.l()) == null || this.b1 == fi3.n(l) || fi3.n(l) == e || this.b1 == e;
        }
        rf6 rf6Var2 = ukbVar.B0;
        if (rf6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = rf6Var2.l();
        TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
        if (ukbVar.B0.o() || ve2.w(14, M0)) {
            return l2 == null || this.b1 == fi3.n(l2) || fi3.n(l2) == djc.h(this.c2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.m2;
        if (((fy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    am.z0((SurfaceView) k40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) k40Var.f;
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
        fd8 fd8Var = this.C0;
        canvas.scale(i / fd8Var.getMeasuredWidth(), i2 / fd8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(cib cibVar, TL_stories.StoryItem storyItem) {
        vd8 vd8Var = this.q1;
        eib eibVar = new eib(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.b0);
        eibVar.M0(cibVar);
        rs1 rs1Var = eibVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof zhb) {
                    ((zhb) view).f(false);
                }
            }
        }
        eibVar.G0(true);
        eibVar.J1 = new ms6(this, storyItem, (byte) 28);
        ((lkb) vd8Var).h(eibVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.F1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        xl5 xl5Var;
        k40 k40Var;
        fy fyVar;
        if (viewGroup != null) {
            xl5 xl5Var2 = this.f0;
            if ((xl5Var2 == null || !xl5Var2.W) && ((xl5Var = this.g0) == null || !xl5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        jd8 jd8Var = this.k0;
                        if (childAt == jd8Var) {
                            Rect rect = am.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ofb ofbVar = jd8Var.b0;
                                if (ofbVar.x == 1.0f && !jd8Var.s0) {
                                    if (top > ofbVar.getTranslationY() + (jd8Var.r0.getTop() - jd8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = am.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.C0 || (k40Var = this.m2) == null || (fyVar = (fy) k40Var.e) == null || !s0(fyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            dd8 dd8Var = this.J0;
                            if (childAt == dd8Var && dd8Var.b == null && (f < am.M(60.0f) || f > viewGroup.getMeasuredWidth() - am.M(60.0f))) {
                                Matrix matrix = dd8Var.e;
                                float[] fArr = dd8Var.f;
                                for (int i2 = 0; i2 < dd8Var.getChildCount(); i2++) {
                                    View childAt2 = dd8Var.getChildAt(i2);
                                    if (childAt2 != dd8Var.d && (childAt2 instanceof iib)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                nc8 nc8Var = this.l0;
                                if (childAt == nc8Var) {
                                    zwb zwbVar = nc8Var.f;
                                    bv bvVar = nc8Var.c;
                                    zwb zwbVar2 = nc8Var.f;
                                    zwbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - nc8Var.getX()) - zwbVar2.getX()), (int) ((f2 - nc8Var.getY()) - zwbVar2.getY()))) {
                                        if (nc8Var.g0) {
                                            continue;
                                        } else if (!this.V1) {
                                            if (f2 <= nc8Var.r() + nc8Var.getY() && bvVar.F(f, (f2 - nc8Var.getY()) - bvVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.V1) {
                                        if (childAt == this.B1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            sc8 sc8Var = this.B1;
                                            if (sc8Var != null && childAt == sc8Var.getRecordCircle()) {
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
        this.c2 = i;
        this.s1 = li7.s1(i).g0;
        this.K0.b = i;
        ec9 ec9Var = this.F1;
        if (ec9Var != null) {
            ec9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        ec9 ec9Var2 = this.R2;
        if (ec9Var2 != null) {
            ec9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(vd8 vd8Var) {
        this.q1 = vd8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.F2 != z) {
            this.F2 = z;
            if (z) {
                this.E0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.k1) {
            this.l2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.B0 != z) {
            this.B0 = z;
            this.C0.invalidate();
            if (this.k1 && this.j0.a && Build.VERSION.SDK_INT < 33) {
                ic7 ic7Var = this.v3;
                if (z) {
                    am.r(ic7Var);
                    am.g3(ic7Var, 250L);
                } else {
                    am.r(ic7Var);
                    ukb ukbVar = ((lkb) this.q1).d;
                    ukbVar.l1 = true;
                    ukbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            gm gmVar = this.E0;
            if (z) {
                gmVar.x0();
                gmVar.u0 = false;
            } else {
                gmVar.w0(false);
                gmVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        fd8 fd8Var = this.C0;
        float x2 = view.getX() + fd8Var.getX() + x;
        float y = view.getY() + fd8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        feb febVar;
        ukb ukbVar = this.j0;
        return (ukbVar == null || (febVar = ukbVar.O0) == null || febVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = li7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-am.M(8.0f)) * this.D3;
        wd8 wd8Var = this.O0;
        wd8Var.setTranslationY(f);
        wd8Var.setAlpha(1.0f - this.D3);
        float f2 = (-am.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.D3);
        float f3 = (-am.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.D3);
        float f4 = (-am.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        ad8 ad8Var = this.w1;
        if (ad8Var != null) {
            ad8Var.setTranslationY(am.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        fib fibVar = this.c0;
        if (fibVar != null) {
            fibVar.setTranslationY((-am.M(8.0f)) * this.D3);
            fibVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        vd8 vd8Var = this.q1;
        float f5 = vd8Var == null ? 0.0f : ((lkb) vd8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ad8 ad8Var2 = this.d0;
        if (ad8Var2 != null) {
            ad8Var2.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ad8 ad8Var3 = this.p0;
        if (ad8Var3 != null) {
            ad8Var3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(sc9 sc9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && sc9Var == null) {
            V();
            this.s1.i0(this.b1, yd8Var.a, null);
        } else if (sc9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = oc9.a();
                vs5 b = vs5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, yd8Var.a, sc9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, yd8Var.a, sc9Var);
        }
        TL_stories.StoryItem storyItem2 = yd8Var.a;
        ad8 ad8Var = this.d0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.e0.setReaction(null);
            ad8Var.setContentDescription(jh6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.e0.setReaction(sc9.d(reaction));
            ad8Var.setContentDescription(jh6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.d1 && z2) {
            TL_stories.StoryItem storyItem3 = yd8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = yd8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = yd8Var.a;
        vc9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        rf6 rf6Var;
        if (this.n3 == null) {
            ukb ukbVar = this.j0;
            if (ukbVar != null && (rf6Var = ukbVar.B0) != null) {
                if (rf6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = li7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            sc8 sc8Var = this.B1;
            if (sc8Var == null || L1 == null) {
                return;
            }
            sc8Var.G2(true);
        }
    }
}
