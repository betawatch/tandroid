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
import org.telegram.tlgen.TLMethod_stories_exportStoryLink;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class vg8 extends oya implements tw7 {
    public static final /* synthetic */ int F3 = 0;
    public boolean A0;
    public g58 A1;
    public vf8 A2;
    public float A3;
    public boolean B0;
    public kr7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public pf8 C1;
    public ac C2;
    public boolean C3;
    public final cg8 D0;
    public v02 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public in5 E1;
    public rf8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public hf9 G1;
    public boolean G2;
    public final ImageReceiver H0;
    public LinearLayout H1;
    public boolean H2;
    public final ArrayList I0;
    public TextView I1;
    public boolean I2;
    public Runnable J0;
    public TextView J1;
    public boolean J2;
    public final ag8 K0;
    public ikb K1;
    public boolean K2;
    public final wy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public cea M0;
    public final qm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final qm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final sg8 P0;
    public int P1;
    public qm P2;
    public final jkb Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public kzf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public hf9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public qg8 U0;
    public int U1;
    public float U2;
    public final ImageView V;
    public TL_stories.PeerStories V0;
    public boolean V1;
    public boolean V2;
    public final b6 W;
    public final ArrayList W0;
    public boolean W1;
    public float W2;
    public final ArrayList X0;
    public boolean X1;
    public int X2;
    public final tg8 Y0;
    public boolean Y1;
    public int Y2;
    public final xx9 Z0;
    public int Z1;
    public int Z2;
    public final fd9 a0;
    public ArrayList a1;
    public final int a2;
    public cf8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final n83 c0;
    public long c1;
    public m02 c2;
    public boolean c3;
    public final cmb d0;
    public boolean d1;
    public int d2;
    public b57 d3;
    public final xf8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public cib f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public in5 g0;
    public boolean g1;
    public k91 g2;
    public final sm0 g3;
    public in5 h0;
    public boolean h1;
    public boolean h2;
    public final y55 h3;
    public in5 i0;
    public long i1;
    public float i2;
    public final jm0 i3;
    public int j0;
    public final float j1;
    public l51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final qob k0;
    public int k1;
    public r k2;
    public fi1 k3;
    public final gg8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final kf8 m0;
    public int m1;
    public boolean m2;
    public long m3;
    public final View n0;
    public int n1;
    public final k40 n2;
    public boolean n3;
    public final ImageView o0;
    public int o1;
    public final qo o2;
    public TLRPC.TL_channels_sendAsPeers o3;
    public final LinearLayout p0;
    public final ug8 p1;
    public final gn p2;
    public final cf8 p3;
    public final xf8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public rg8 r1;
    public float r2;
    public final cf8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public yhb t1;
    public boolean t2;
    public final ArrayList t3;
    public gn u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public boolean v3;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final ke7 w3;
    public long x0;
    public xf8 x1;
    public jn5 x2;
    public final gn x3;
    public long y0;
    public mp2 y1;
    public final qo8 y2;
    public final gn y3;
    public boolean z0;
    public f58 z1;
    public boolean z2;
    public final gn z3;

    /* JADX WARN: Multi-variable type inference failed */
    public vg8(Context context, final qob qobVar, tg8 tg8Var, n83 n83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        ug8 ug8Var = new ug8(this);
        this.p1 = ug8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        qo8 qo8Var = new qo8();
        this.y2 = qo8Var;
        this.F2 = 1.0f;
        this.p3 = new cf8(this, (byte) 0);
        this.r3 = new cf8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new ke7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        qo8Var.E = new pr4((Object) this, (byte) 23);
        k40 k40Var = new k40();
        k40Var.g = new ArrayList();
        this.n2 = k40Var;
        this.o2 = new qo((int[]) null);
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.F0 = hmVar;
        hmVar.B0 = false;
        hmVar.z1 = true;
        hmVar.y = true;
        hmVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.M2 = imageReceiver;
        imageReceiver.z1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.O2 = imageReceiver2;
        imageReceiver2.z1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.G0 = imageReceiver3;
        imageReceiver3.z1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.H0 = imageReceiver4;
        imageReceiver4.z1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.O0 = new ad0((k0c) null);
        this.k0 = qobVar;
        this.Y0 = tg8Var;
        this.q1 = tg8Var.g;
        this.t1 = pk7.u1(znc.t0).Q1();
        tg8Var.l.setColor(-16777216);
        this.O1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.c0 = n83Var;
        setClipChildren(false);
        ag8 ag8Var = new ag8(this, context, this.D0, n83Var, qobVar);
        this.K0 = ag8Var;
        jm0 jm0Var = new jm0(0.8f, p0c.De, n83Var);
        this.i3 = jm0Var;
        u55 u55Var = new u55();
        u55Var.a(fp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !hqa.e()) {
            this.h3 = null;
        } else {
            y55 y55Var = new y55(u55Var);
            this.h3 = y55Var;
            y55Var.m(bm.M(8.0f));
            u55Var = y55Var;
        }
        rwc rwcVar = new rwc(this);
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        sm0Var.h = rwcVar;
        sm0Var.i = this;
        this.g3 = sm0Var;
        this.M1 = sm0Var.c(this, jm0Var, false);
        qm0 c = sm0Var.c(this, jm0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        cg8 cg8Var = new cg8(this, context, tg8Var, qobVar);
        this.D0 = cg8Var;
        cg8Var.setClipChildren(false);
        this.L0 = new wy3(this.d2, cg8Var);
        cg8Var.addView(ag8Var, o6f.c(-1.0f, -1));
        gg8 gg8Var = new gg8(this, getContext(), qobVar.E, qobVar, n83Var);
        this.l0 = gg8Var;
        gg8Var.b0.setOnClickListener(new df8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(tg8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new df8(this, (byte) 2));
        imageView.setContentDescription(wi6.M0(2131745043, null));
        cdf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(tg8Var.n);
        imageView2.setPadding(M, M, M, M);
        xf8 xf8Var = new xf8(this, getContext(), (byte) 1);
        this.q0 = xf8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(xf8Var);
        }
        xf8Var.setWillNotDraw(false);
        xf8Var.setOnClickListener(new df8(this, (byte) 3));
        xf8 xf8Var2 = new xf8(this, getContext(), (byte) 2);
        this.e0 = xf8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(xf8Var2);
        }
        xf8Var2.setWillNotDraw(false);
        xf8Var2.setOnClickListener(new df8(this, (byte) 4));
        xf8Var2.setOnLongClickListener(new v0(this, qobVar, (byte) 6));
        cib cibVar = new cib(context, tg8Var);
        this.f0 = cibVar;
        cibVar.setPadding(M, M, M, M);
        xf8Var2.addView(this.f0, o6f.e(40, 40, 3));
        xf8Var.addView(imageView2, o6f.e(40, 40, 3));
        cdf.b(xf8Var2, 0.3f, 5.0f);
        cdf.b(xf8Var, 0.3f, 5.0f);
        final byte b = 1;
        hmVar.z1 = true;
        hmVar.n0(cg8Var);
        xx9 xx9Var = new xx9(10);
        this.Z0 = xx9Var;
        cg8Var.setOutlineProvider(xx9Var);
        cg8Var.setClipToOutline(true);
        addView(cg8Var);
        sg8 sg8Var = new sg8(context, ug8Var);
        this.P0 = sg8Var;
        sg8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ef8
            public final /* synthetic */ vg8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                qob qobVar2 = qobVar;
                vg8 vg8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!vg8Var.p1.h()) {
                            vg8Var.R0(true);
                            break;
                        } else {
                            qobVar2.T();
                            if (!qob.D1) {
                                pk7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            vg8Var.W.setContentDescription(wi6.M0(!qob.D1 ? 2131747976 : 2131743326, null));
                            break;
                        }
                    default:
                        long j = znc.h(vg8Var.d2).n;
                        long j2 = vg8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qobVar2.L(zv1.fa(j2));
                                break;
                            } else {
                                qobVar2.L(ProfileActivity.d3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = j47.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", vg8Var.c1);
                            qobVar2.L(new bu6(j3, null));
                            break;
                        }
                }
            }
        });
        cg8Var.addView(sg8Var, o6f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.E0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.p0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, o6f.r(40, 40, 5));
        linearLayout.addView(xf8Var, o6f.r(40, 40, 5));
        linearLayout.addView(xf8Var2, o6f.r(40, 40, 5));
        addView(linearLayout, o6f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(tg8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(p0c.d0(-1, 1, -1));
        imageView3.setContentDescription(wi6.M0(2131754834, null));
        cg8Var.addView(imageView3, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(tg8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(p0c.d0(-1, 1, -1));
        imageView4.setContentDescription(wi6.M0(2131754803, null));
        cg8Var.addView(imageView4, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new v17(qobVar, (byte) 13));
        imageView3.setOnClickListener(new hi(this, n83Var, qobVar, context, tg8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        cg8Var.addView(b6Var, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        fd9 fd9Var = new fd9(context);
        this.a0 = fd9Var;
        fd9Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(fd9Var);
        ImageView imageView5 = new ImageView(context);
        this.b0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView5.setImageDrawable(tg8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        cmb cmbVar = new cmb(context);
        this.d0 = cmbVar;
        cmbVar.setOnClickListener(new df8(this, (byte) 0));
        cg8Var.addView(cmbVar, o6f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ef8
            public final /* synthetic */ vg8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                qob qobVar2 = qobVar;
                vg8 vg8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!vg8Var.p1.h()) {
                            vg8Var.R0(true);
                            break;
                        } else {
                            qobVar2.T();
                            if (!qob.D1) {
                                pk7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            vg8Var.W.setContentDescription(wi6.M0(!qob.D1 ? 2131747976 : 2131743326, null));
                            break;
                        }
                    default:
                        long j = znc.h(vg8Var.d2).n;
                        long j2 = vg8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qobVar2.L(zv1.fa(j2));
                                break;
                            } else {
                                qobVar2.L(ProfileActivity.d3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = j47.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", vg8Var.c1);
                            qobVar2.L(new bu6(j3, null));
                            break;
                        }
                }
            }
        });
        this.Q0 = new jkb(this, tg8Var);
        cg8Var.addView(gg8Var, o6f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        kf8 kf8Var = new kf8(this, context, qobVar, qobVar.w, view, frameLayout, qobVar);
        this.m0 = kf8Var;
        cg8Var.addView(view, o6f.e(-1, xw7.d3, 87));
        cg8Var.addView(kf8Var, o6f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        cg8Var.addView(frameLayout, o6f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int p = fp2.p(-1, 100);
        b6Var.setBackground(p0c.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = bm.M(20.0f);
        int p2 = fp2.p(-1, 100);
        imageView3.setBackground(p0c.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = bm.M(20.0f);
        int p3 = fp2.p(-1, 100);
        imageView4.setBackground(p0c.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = bm.M(20.0f);
        int p4 = fp2.p(-1, 100);
        imageView.setBackground(p0c.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = bm.M(20.0f);
        int p5 = fp2.p(-1, 100);
        xf8Var2.setBackground(p0c.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = bm.M(20.0f);
        int p6 = fp2.p(-1, 100);
        xf8Var.setBackground(p0c.h0(M7, M7, M7, M7, 0, p6, p6));
        zyb zybVar = gg8Var.W;
        View m = zybVar.m(context);
        bm.F2(m);
        addView(m);
        zybVar.D = new ws1(this, (byte) 2);
        zybVar.Q(this);
    }

    public static void K0(xhb xhbVar, ImageReceiver imageReceiver, String str) {
        if (xhbVar.s) {
            imageReceiver.W(null, null, gu5.g(xhbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(gu5.g(xhbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.p2.c;
        dfa dfaVar = this.k0.x;
        return (1.0f - (dfaVar == null ? 0.0f : dfaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        qob qobVar;
        if (!this.p1.f || (qobVar = this.k0) == null || qobVar.B0 == null || p0(true)) {
            return 0L;
        }
        return qobVar.B0.m();
    }

    public final boolean A0() {
        pf8 pf8Var = this.C1;
        if (pf8Var == null) {
            return false;
        }
        boolean z = pf8Var.o3;
        if (z) {
            pf8Var.h2();
        }
        bm.h3(new cf8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        jf8 jf8Var;
        ry0 ry0Var;
        int i;
        pk7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = znc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = qi3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = qi3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.l3;
        jf8 jf8Var2 = new jf8(this, (byte) 0);
        n83 n83Var = new n83();
        ry0 ry0Var2 = new ry0(1, (k0c) n83Var, context, false);
        ry0Var2.F();
        ry0Var2.u0 = false;
        LinearLayout i3 = nu9.i(context, 1);
        ry0Var2.N = i3;
        int[] iArr = pk7.u1(i2).W3;
        CharSequence k0 = fc7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            jf8Var = jf8Var2;
            ry0Var = ry0Var2;
            i = ((bn[]) spannable.getSpans(0, k0.length(), bn.class)).length + ((py3[]) spannable.getSpans(0, k0.length(), py3.class)).length;
        } else {
            j = j2;
            jf8Var = jf8Var2;
            ry0Var = ry0Var2;
            i = 0;
        }
        int max = (int) Math.max(messageMinPrice, j <= 0 ? 100L : j);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i4 = length * 7;
            int i5 = iArr[i4];
            int[] iArr2 = iArr;
            int i6 = iArr2[i4 + 2];
            if (i <= iArr2[i4 + 3] && k0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View l61Var = new l61(null, context, true);
        ug6 ug6Var = new ug6();
        ug6Var.c = e;
        ug6Var.f = textWithEntities;
        ug6Var.g = jArr[0];
        pg6 pg6Var = new pg6(i2, context, true);
        LinearLayout i7 = nu9.i(context, 0);
        kd kdVar = new kd(context, wi6.M0(2131748483, null), n83Var);
        i7.addView(kdVar, o6f.q(-1, -1, 1.0f, xw7.w1, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, wi6.M0(2131748484, null), n83Var);
        i7.addView(kdVar2, o6f.q(-1, -1, 1.0f, xw7.w1, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, wi6.M0(2131748485, null), n83Var);
        i7.addView(kdVar3, o6f.q(-1, -1, 1.0f, xw7.w1, 5, 0, 0, 0));
        an5 an5Var = new an5(context, n83Var, r6);
        jf8 jf8Var3 = jf8Var;
        cqc[] cqcVarArr = {new zm5(jArr, l61Var, new gp2[1], ug6Var, pg6Var, i2, kdVar, kdVar2, kdVar3, an5Var, new boolean[]{true}, (byte) 0)};
        pg6Var.set(ug6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = pk7.u1(i2).n4.a3.f();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i9] >= messageMinPrice) {
                if (i9 > 0 && arrayList.isEmpty() && iArr4[i9] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i10 = iArr4[i9];
                if (i10 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                } else {
                    arrayList.add(Integer.valueOf(i10));
                    if (iArr4[i9] == f) {
                        break;
                    }
                }
            }
            i9++;
            iArr3 = iArr4;
            i8 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) o40.h(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        an5Var.f0 = iArr5;
        an5Var.setValue((int) jArr[0]);
        i3.addView(an5Var, o6f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        cqcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, o6f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = p0c.d5;
        TextView b = tef.b(context, 20.0f, i12, true, n83Var);
        nu9.q(b, 17, null, 2131748480);
        i3.addView(b, o6f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = tef.b(context, 14.0f, i12, false, n83Var);
        b2.setGravity(17);
        nu9.r(null, null, 2131748481, new Object[]{r}, b2);
        i3.addView(b2, o6f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(pg6Var, o6f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(l61Var, o6f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ry0Var.show();
        l61Var.setOnClickListener(new p25(jf8Var3, jArr, ry0Var, (byte) 4));
    }

    public final void C0() {
        ug8 ug8Var = this.p1;
        if (ug8Var.a == null) {
            return;
        }
        TLMethod_stories_exportStoryLink tLMethod_stories_exportStoryLink = new TLMethod_stories_exportStoryLink();
        tLMethod_stories_exportStoryLink.id = ug8Var.a.id;
        tLMethod_stories_exportStoryLink.peer = pk7.u1(this.d2).l1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tLMethod_stories_exportStoryLink, new wf8());
    }

    public final void D0() {
        if (this.C1 == null) {
            return;
        }
        d0();
        this.j2.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.j2.X0(-1, true);
        l51 l51Var = this.j2;
        l51Var.a1 = this.c1;
        l51Var.v0();
        this.j2.i0().setText(this.C1.getFieldText());
        ((hob) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = pk7.u1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new zv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((e1a) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((x0a) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        eh6 eh6Var;
        zo8 zo8Var;
        zo8 zo8Var2;
        if (!this.l1) {
            this.n2.e = null;
            return;
        }
        ug8 ug8Var = this.p1;
        if (!ug8Var.f) {
            if (!ug8Var.e) {
                zf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((hob) this.r1).c(null, null, 0L, this.n2);
                k40 k40Var = this.n2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (ug8Var.c() == null || !new File(this.p1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.p1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.c1;
                    try {
                        document2 = yhb.B(this.d2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.p1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = uf4.I(this.d2).H(this.p1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.d2);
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
                            sb.append(this.p1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(uf4.D(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.p1.a.id);
                            sb.append("&did=");
                            sb.append(this.p1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + uf4.t(null, document2) + sb.toString());
                            zf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.s2 = (long) (fc7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((hob) this.r1).c(document, uri, j, this.n2);
                            this.D0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.p1.c()));
                zf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.s2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                zf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((hob) this.r1).c(document, uri, j, this.n2);
            this.D0.invalidate();
            return;
        }
        rg8 rg8Var = this.r1;
        TL_stories.StoryItem storyItem3 = ug8Var.a;
        long j2 = this.c1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.n2;
        hob hobVar = (hob) rg8Var;
        hobVar.i(true, true);
        eh6 eh6Var2 = hobVar.d.B0;
        if (eh6Var2 == null || eh6Var2.b != j2 || !eh6Var2.i(inputGroupCall)) {
            fh6 fh6Var = hobVar.d.E0;
            if (fh6Var != null) {
                fh6Var.e(j2, null);
                fh6 fh6Var2 = hobVar.d.E0;
                fh6Var2.getClass();
                qzb qzbVar = fh6Var2.c;
                if (qzbVar != null) {
                    qzbVar.a();
                }
                lh6 lh6Var = fh6Var2.e;
                if (lh6Var != null) {
                    if (lh6Var.d != 0 || lh6Var.e != 0) {
                        lh6Var.e = 0;
                        lh6Var.d = 0;
                        lh6Var.requestLayout();
                    }
                    k91 k91Var = fh6Var2.f;
                    k91Var.c = null;
                    k91Var.invalidate();
                }
                fh6Var2.y = false;
                fh6Var2.f(false, false);
            }
            ih6 ih6Var = ih6.E;
            if (ih6Var == null || ih6Var.b == null || (zo8Var2 = ih6Var.a) == null || !zo8Var2.g() || !ih6Var.b.i(inputGroupCall)) {
                eh6Var = null;
            } else {
                eh6Var = ih6Var.b;
                if (ih6Var.a != null) {
                    xo8 xo8Var = ih6Var.e;
                    ih6Var.e = null;
                    hh6 hh6Var = ih6Var.d;
                    if (hh6Var != null) {
                        hh6Var.a = null;
                    }
                    kh6 kh6Var = ih6Var.f;
                    ih6Var.f = null;
                    ih6Var.a.a(new w85((Object) xo8Var, (Object) kh6Var, (byte) 11));
                }
            }
            qob qobVar = hobVar.d;
            eh6 eh6Var3 = qobVar.B0;
            if (eh6Var3 != null && eh6Var3 != eh6Var) {
                if (eh6Var3.n || ih6.a(eh6Var3)) {
                    if (eh6Var == null) {
                        qob qobVar2 = hobVar.d;
                        fh6 fh6Var3 = qobVar2.E0;
                        eh6 eh6Var4 = qobVar2.B0;
                        if (eh6Var4 instanceof e1a) {
                            lh6 lh6Var2 = fh6Var3.e;
                            if (lh6Var2 != null) {
                            }
                        } else if (eh6Var4 instanceof x0a) {
                            qzb qzbVar2 = fh6Var3.c;
                            if (qzbVar2 == null) {
                                qzbVar2 = null;
                            }
                            if (qzbVar2 != null) {
                            }
                        } else {
                            fh6Var3.getClass();
                        }
                    }
                    hobVar.d.B0.d();
                } else {
                    hobVar.d.B0.h();
                }
                qobVar = hobVar.d;
                qobVar.B0 = null;
            }
            if (eh6Var != null) {
                qobVar.B0 = eh6Var;
            }
            ih6 ih6Var2 = ih6.E;
            if (ih6Var2 != null && (zo8Var = ih6Var2.a) != null && zo8Var.g()) {
                ih6Var2.a.b();
            }
            qob qobVar3 = hobVar.d;
            pob pobVar = qobVar3.A0;
            if (pobVar != null) {
                pobVar.release(null);
                qobVar3 = hobVar.d;
                qobVar3.A0 = null;
            }
            k40 k40Var3 = qobVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                qobVar3 = hobVar.d;
                qobVar3.G0 = null;
            }
            if (qobVar3.B0 == null) {
                eh6 eh6Var5 = eh6.N;
                if (eh6Var5 == null || !eh6Var5.i(inputGroupCall)) {
                    qob qobVar4 = hobVar.d;
                    qobVar4.B0 = eh6.g(hobVar.c, qobVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    hobVar.d.B0 = eh6.N;
                }
            }
            qob qobVar5 = hobVar.d;
            qobVar5.E0.a(qobVar5.B0);
            qob qobVar6 = hobVar.d;
            eh6 eh6Var6 = qobVar6.B0;
            ih6 ih6Var3 = ih6.E;
            if (ih6Var3 == null) {
                ih6Var3 = new ih6();
                ih6.E = ih6Var3;
            }
            zo8 zo8Var3 = ih6Var3.a;
            if (zo8Var3 != null && zo8Var3.f()) {
                zo8 zo8Var4 = ih6Var3.a;
                if (zo8Var4.c != 0) {
                    if (ih6Var3.b != eh6Var6) {
                        zo8Var4.b();
                    }
                    qob qobVar7 = hobVar.d;
                    qobVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = qobVar7.z0;
                    k40Var2.f = qobVar7.E0.getVideoTextureView();
                    qob qobVar8 = hobVar.d;
                    k40 k40Var4 = qobVar8.G0;
                    fh6 fh6Var4 = qobVar8.E0;
                    fh6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = qobVar8.B0;
                    fh6Var4.e(j2, k40Var4);
                    hobVar.d.G0.m();
                }
            }
            ih6Var3.c = qobVar6;
            ih6Var3.b(eh6Var6);
            zo8 zo8Var5 = ih6Var3.a;
            if (zo8Var5 == null || !zo8Var5.f()) {
                ih6Var3.a = xe3.c().k(ih6Var3);
            }
            gh6 gh6Var = ih6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.L1;
            LaunchActivity launchActivity2 = ih6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(gh6Var);
                }
                ih6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(gh6Var);
                }
            }
            ih6Var3.a.e();
            qob qobVar72 = hobVar.d;
            qobVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = qobVar72.z0;
            k40Var2.f = qobVar72.E0.getVideoTextureView();
            qob qobVar82 = hobVar.d;
            k40 k40Var42 = qobVar82.G0;
            fh6 fh6Var42 = qobVar82.E0;
            fh6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = qobVar82.B0;
            fh6Var42.e(j2, k40Var42);
            hobVar.d.G0.m();
        }
        this.D0.invalidate();
    }

    public final void G0() {
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if ((storyItem == null && ug8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = ug8Var.f();
        boolean z = ug8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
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
        if (uri == null || (storyItem = this.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = bm.V0(parse);
                if (l21.b) {
                    if (V0 == null) {
                        String uri3 = parse.toString();
                        String p = MediaController.p(-1L, parse, "file");
                        if (p == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        V0 = p;
                        z = false;
                        if (z) {
                            pia.S(getAccountInstance(), null, null, parse, null, null, this.c1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            pia.S(getAccountInstance(), V0, str2, null, null, null, this.c1, null, null, storyItem, null, true, null, null);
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
        String V02 = bm.V0(parse);
        if (l21.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.l1 != z) {
            this.l1 = z;
            fd9 fd9Var = this.a0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    qob qobVar = ((hob) this.r1).d;
                    qobVar.l1 = true;
                    qobVar.U();
                    ke7 ke7Var = this.w3;
                    bm.r(ke7Var);
                    bm.h3(ke7Var, 100L);
                }
                F0(j);
                X0();
                fd9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().t0(true, true);
                ug8 ug8Var = this.p1;
                if (ug8Var.a != null) {
                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + ug8Var.a.id + " " + ug8Var.d());
                }
            } else {
                Z();
                fd9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.f(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                qob qobVar2 = ((hob) this.r1).d;
                qobVar2.I0 = false;
                qobVar2.U();
            }
            this.F0.R(this.l1 ? 3 : 2);
            this.G0.R(this.l1 ? 2 : 0);
            this.H0.R(this.l1 ? 2 : 0);
            if (this.d1 || this.e1) {
                yhb yhbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                kp6 kp6Var = yhbVar.m;
                axc axcVar = (axc) kp6Var.f(j2);
                if (axcVar == null) {
                    axcVar = new axc(yhbVar.a, j2, yhbVar);
                    kp6Var.k(j2, axcVar);
                }
                axcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            ug8 ug8Var = this.p1;
            ug8Var.b = null;
            ug8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        yhb yhbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            yhbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = yhbVar.x(j);
        if (x == null) {
            x = yhbVar.y(j);
        } else {
            z = false;
        }
        yhbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        sg8 sg8Var = this.P0;
        if (j < 0) {
            TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-j));
            og0 og0Var = sg8Var.b;
            og0 og0Var2 = sg8Var.b;
            og0Var.l(bm.E2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                og0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(xw7.d4);
            jp2 jp2Var = new jp2(mutate, null);
            jp2Var.x = true;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            jp2Var.h = M;
            jp2Var.n = M2;
            og0Var2.i(jp2Var);
            return;
        }
        if (this.d1 && !z2) {
            sg8Var.b.l(wi6.M0(2131745225, null), false);
            sg8Var.b.i(null);
            return;
        }
        TLRPC.User Z1 = pk7.u1(this.d2).Z1(Long.valueOf(j));
        if (Z1 == null || !Z1.verified) {
            sg8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(xw7.d4);
            jp2 jp2Var2 = new jp2(mutate2, null);
            jp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            jp2Var2.h = M3;
            jp2Var2.n = M4;
            sg8Var.b.i(jp2Var2);
        }
        if (Z1 != null) {
            sg8Var.b.l(sy3.m(bm.E2(yx2.p(Z1)), sg8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            sg8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, cea ceaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != ceaVar) {
            this.M0 = ceaVar;
            if (ceaVar != null) {
                ImageReceiver imageReceiver = ceaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.F0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        ug8 ug8Var = this.p1;
        if (ug8Var.a != null) {
            qob qobVar = this.k0;
            if (qobVar.f != null) {
                String b = ug8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.L1.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                    return;
                }
                vf8 vf8Var = new vf8(this, qobVar.f.getContext(), b, b, pk7.u1(this.d2).n5() && (!(this.e1 || moc.C(this.c1)) || bf2.t0(this.e1 ? pk7.u1(this.d2).M0(Long.valueOf(-this.c1)) : null)), new uv0(this.c0, (byte) 5));
                this.A2 = vf8Var;
                vf8Var.Z1 = true;
                TL_stories.StoryItem storyItem = ug8Var.a;
                storyItem.dialogId = this.c1;
                vf8Var.w2 = storyItem;
                vf8Var.j2 = new gm3((Object) this, (byte) 27);
                ((hob) this.r1).h(vf8Var);
            }
        }
    }

    public final void O0() {
        cg8 cg8Var = this.D0;
        n83 n83Var = this.c0;
        new j41(cg8Var, n83Var).t(wi6.M0(2131743310, null), n83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = wi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        deVar.U = wi6.M0(2131746810, null);
        ((hob) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            ug8 ug8Var = this.p1;
            if (ug8Var.a != null) {
                this.T2 = z;
                byte b = 0;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(ug8Var.a);
                qob qobVar = ((hob) this.r1).d;
                qobVar.p1 = z;
                qobVar.U();
                if (!z) {
                    if (this.S2.getReactionsWindow() != null) {
                        this.S2.getReactionsWindow().e();
                    }
                    this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new nf8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U2, z ? 1.0f : 0.0f);
                this.S2.setTransitionProgress(this.U2);
                ofFloat.addUpdateListener(new gf8(this, (byte) 1));
                ofFloat.addListener(new mf8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(a73.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.h0 == null) {
            in5 in5Var = new in5(getContext(), 1);
            in5Var.o(1.0f, -56.0f);
            this.h0 = in5Var;
            in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, o6f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.h0.u(wi6.M0(z ? 2131744085 : 2131743935, null));
        this.h0.x();
    }

    public final void S0() {
        if (this.h1) {
            return;
        }
        byte b = 1;
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                qb6.j1(new vv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            qob qobVar = this.k0;
            if (qobVar != null) {
                qobVar.k1 = true;
                qobVar.U();
            }
            pk7.u1(this.d2).G0().a(this.c1, new jf8(this, b));
            return;
        }
        pf8 pf8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.E3(i, pf8Var, null);
        cy0.E.a();
        String r = this.c1 >= 0 ? moc.r(pk7.u1(this.d2).Z1(Long.valueOf(this.c1))) : "";
        boolean P3 = pk7.u1(this.d2).P3();
        n83 n83Var = this.c0;
        cg8 cg8Var = this.D0;
        (P3 ? new j41(cg8Var, n83Var).Q(R.raw.star_premium_2, 36, bm.W2(wi6.a0(null, null, 2131743235, r))) : new j41(cg8Var, n83Var).K(R.raw.star_premium_2, bm.W2(wi6.a0(null, null, 2131743235, r)), wi6.M0(2131743236, null), new cf8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.k0.R0) {
            z = !z;
        }
        int i = this.k1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.k1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.k1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        vg8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        qob qobVar = this.k0;
        qobVar.getClass();
        if (j != 0 && storyItem != null) {
            qob.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        gob gobVar = qobVar.o0;
        if (gobVar != null && (currentPeerView = gobVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            b41 J = new j41(this.D0, this.c0).J(R.raw.forward, wi6.M0(2131748152, null), wi6.M0(2131743026, null), 5000, false, new cf8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        pk7.u1(this.d2).r0(this.c1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.d2;
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            str = Z1.first_name;
            z = Z1.stories_hidden;
            chat = Z1;
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        bm.h3(new zt0(this, pk7.u1(this.d2), j, !z, str, chat), 200L);
    }

    public final void V() {
        cib cibVar = this.f0;
        cibVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cibVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        cib cibVar2 = new cib(getContext(), this.Y0);
        this.f0 = cibVar2;
        cibVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, o6f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (pk7.u1(this.d2).n5()) {
            File f = this.p1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            vf8 vf8Var = this.A2;
            if (vf8Var != null) {
                vf8Var.dismiss();
            }
            bm.h3(new cf8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E3, z ? 1.0f : 0.0f);
        this.D3 = ofFloat;
        ofFloat.addUpdateListener(new gf8(this, (byte) 2));
        this.D3.addListener(new mf8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(a73.h);
        this.D3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, qgc.D0()))) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0c13  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0c5a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d8f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0dbe A[EDGE_INSN: B:316:0x0dbe->B:317:0x0dbe BREAK  A[LOOP:0: B:305:0x0d98->B:314:0x0dbb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0dce  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0ddd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0e8c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0ec0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0f95  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0faa  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0fd0  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0ff1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x1044  */
    /* JADX WARN: Removed duplicated region for block: B:415:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0f08  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0e95  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x04ca  */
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
        xhb xhbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        nob nobVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        xhb xhbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        hkb hkbVar;
        hkb hkbVar2;
        qob qobVar;
        boolean z7;
        pf8 pf8Var;
        xhb xhbVar3;
        b41 b41Var;
        TL_stories.StoryItem storyItem5;
        xhb xhbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        eh6 eh6Var;
        TLRPC.MessageMedia messageMedia2;
        in5 in5Var;
        in5 in5Var2;
        rhb rhbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        ug8 ug8Var;
        rg8 rg8Var;
        boolean z8;
        LinearLayout linearLayout;
        pf8 pf8Var2;
        byte b3;
        pf8 pf8Var3;
        v02 v02Var;
        mp2 mp2Var;
        kr7 kr7Var;
        ug8 ug8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        xhb xhbVar5;
        xhb xhbVar6;
        in5 in5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        ug8 ug8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        eh6 eh6Var2;
        boolean z12;
        qob qobVar2;
        eh6 eh6Var3;
        String str;
        eh6 eh6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        xhb xhbVar7;
        TLRPC.MessageMedia messageMedia3;
        rhb rhbVar2;
        if (this.W0.isEmpty() && this.X0.isEmpty()) {
            return;
        }
        this.w2 = true;
        ug8 ug8Var4 = this.p1;
        TL_stories.StoryItem storyItem12 = ug8Var4.a;
        xhb xhbVar8 = ug8Var4.b;
        String s = oib.s();
        this.A0 = false;
        this.D2 = false;
        int i7 = this.k1;
        boolean z13 = this.u1;
        boolean z14 = this.v1;
        boolean z15 = this.w1;
        qob qobVar3 = this.k0;
        if (qobVar3 == null || (rhbVar2 = qobVar3.O0) == null || rhbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(i7);
            int size = i7 - this.W0.size();
            xhbVar = (size < 0 || size >= this.X0.size()) ? null : (xhb) this.X0.get(size);
        } else {
            xhbVar = (i7 < 0 || i7 >= this.X0.size()) ? null : (xhb) this.X0.get(i7);
            int size2 = i7 - this.X0.size();
            storyItem = (size2 < 0 || size2 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.p1.c = null;
        if (xhbVar != null) {
            this.v1 = false;
            boolean z16 = xhbVar.J;
            this.w1 = z16;
            this.u1 = !z16;
            hm hmVar = this.F0;
            hmVar.B0 = false;
            hmVar.s1 = (short) 150;
            Bitmap bitmap = xhbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (xhbVar.s || xhbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                xhbVar7 = xhbVar;
                this.F0.W(null, null, gu5.g(xhbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                xhbVar7 = xhbVar;
                this.F0.W(null, null, gu5.g(xhbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            ug8 ug8Var5 = this.p1;
            ug8Var5.b = xhbVar7;
            ug8Var5.j = null;
            ug8Var5.i = null;
            ug8Var5.a = null;
            ug8Var5.d = false;
            ug8Var5.e = ug8Var5.j();
            TL_stories.StoryItem storyItem14 = ug8Var5.a;
            ug8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.K0.d(null, ykb.a(xhbVar7.c), this.L0);
            this.v2 = false;
            this.u2 = false;
            this.t2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.u1 = false;
            this.v1 = false;
            this.w1 = false;
            if (storyItem13 == null) {
                qob qobVar4 = this.k0;
                if (qobVar4 != null) {
                    qobVar4.o(true);
                    return;
                }
                return;
            }
            xhb s2 = this.t1.s(this.c1, storyItem13);
            if (s2 != null) {
                this.v1 = true;
                hm hmVar2 = this.F0;
                hmVar2.B0 = false;
                hmVar2.s1 = this.J0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    xhbVar2 = s2;
                    hmVar2.X(null, null, gu5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    xhbVar2 = s2;
                    hmVar2.X(null, null, gu5.g(str2), s, null, 0L, null, null, 0);
                }
                ug8 ug8Var6 = this.p1;
                ug8Var6.b = xhbVar2;
                ug8Var6.j = null;
                ug8Var6.i = null;
                ug8Var6.a = null;
                ug8Var6.d = false;
                ug8Var6.e = ug8Var6.j();
                TL_stories.StoryItem storyItem15 = ug8Var6.a;
                ug8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.K0.d(null, ykb.a(xhbVar2.c), this.L0);
                this.p1.c = storyItem13;
                this.v2 = false;
                this.u2 = false;
                this.t2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && fc7.U4(messageMedia4.getDocument());
                storyItem13.dialogId = this.c1;
                hm hmVar3 = this.F0;
                hmVar3.B0 = z3;
                hmVar3.s1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.D2 = true;
                    pk7.u1(this.d2).Q1().o(storyItem13.id, this.c1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? fu5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (fu5.z().F(gu5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.F0.W(null, null, gu5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.F0.W(null, null, gu5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? fu5.i(photo.sizes) : null;
                            hm hmVar4 = this.F0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                hmVar4.X(gu5.g(str4), s, gu5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                hmVar4.X(gu5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        qob qobVar5 = this.k0;
                        Drawable s3 = ((qobVar5.O0 != null || qobVar5.N0) && (nobVar = qobVar5.t0) != null && (imageReceiver = nobVar.c) != null && nobVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.c1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize w = uf4.w(1000, messageMedia7.getDocument().thumbs);
                            if (s3 == null) {
                                s3 = fu5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.F0.W(null, null, gu5.b(yhb.B(this.d2, storyItem13)), s.concat("_pframe"), gu5.c(w, storyItem13.media.getDocument()), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.F0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = fu5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = uf4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                uf4.w(800, photo2.sizes);
                                hm hmVar5 = this.F0;
                                gu5 i10 = gu5.i(w2, photo2);
                                z6 = z5;
                                hmVar5.W(null, null, i10, s, null, null, s3, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.c1;
                this.K0.c(z ? null : storyItem13, this.L0);
                this.p1.k(storyItem13);
                boolean z19 = (this.D2 || (storyItem3 = this.p1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.v2 = z19;
                this.t2 = z19;
                if (z19) {
                    z19 = this.p1.a() && this.p1.a.isPublic;
                    this.t2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.p1.a;
                    z19 = storyItem16.pinned || !oib.w(this.d2, storyItem16);
                    this.t2 = z19;
                }
                this.u2 = z19;
                if (z19 && this.e1) {
                    TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                    this.u2 = M0 != null && bf2.t0(M0);
                }
                if (this.v2) {
                    boolean z20 = this.e1;
                    int i11 = this.d2;
                    if (z20) {
                        TLRPC.Chat M02 = pk7.u1(i11).M0(Long.valueOf(-this.c1));
                        this.v2 = (M02 == null || bf2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User Z1 = pk7.u1(i11).Z1(Long.valueOf(this.c1));
                        this.v2 = (Z1 == null || moc.p(Z1) == null || !this.p1.a.isPublic) ? false : true;
                    }
                }
                vy7.l0.b(new my7(vy7.n(this.d2), this.c1, storyItem13.id, (byte) 1));
                storyItem4 = this.p1.a;
                if (storyItem4 != null && !z) {
                    this.k0.P0 = storyItem4.id;
                }
                this.k0.o0.A();
                this.z2 = true;
                if (!this.d1 || this.e1) {
                    c1(false);
                }
                ug8 ug8Var7 = this.p1;
                TL_stories.StoryItem storyItem17 = ug8Var7.a;
                xhb xhbVar9 = ug8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (xhbVar9 == null || (hkbVar = xhbVar9.c) == null) ? 0 : hkbVar.f) == (storyItem12 == null ? storyItem12.id : (xhbVar8 == null || (hkbVar2 = xhbVar8.c) == null) ? 0 : hkbVar2.f) && (xhbVar8 == null || storyItem17 == null || !TextUtils.equals(xhbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.v1 == z6 && this.u1 == z2 && this.w1 == z4)) ? false : true;
                qobVar = this.k0;
                if (qobVar != null && (eh6Var4 = qobVar.B0) != null) {
                    i6 = this.q3;
                    groupCall = eh6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((xhbVar8 != null || (str = xhbVar8.e) == null || !str.equals(this.p1.c())) && (storyItem12 == null || (storyItem5 = this.p1.a) == null || storyItem12.id != storyItem5.id)) {
                            pf8Var = this.C1;
                            if (pf8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(pf8Var.getEditField().getText())) {
                                    qob qobVar6 = this.k0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.C1.getEditField().getText();
                                    qobVar6.getClass();
                                    qob.N(j2, storyItem12, text);
                                }
                                zw3 editField = this.C1.getEditField();
                                qob qobVar7 = this.k0;
                                long j3 = this.c1;
                                TL_stories.StoryItem storyItem18 = this.p1.a;
                                qobVar7.getClass();
                                editField.setText(qob.y(j3, storyItem18));
                                boolean z23 = this.p1.f;
                                pf8 pf8Var4 = this.C1;
                                if (z23) {
                                    pf8Var4.G1(false, false, false);
                                } else {
                                    pf8Var4.G1(true, true, false);
                                }
                            }
                            if (this.p1.f) {
                                z0();
                            }
                            this.L0.c();
                            this.x0 = 0L;
                            this.z0 = false;
                            xhbVar3 = this.p1.b;
                            if (xhbVar3 != null) {
                                hd9 hd9Var = this.P0.d;
                                if (hd9Var != null) {
                                    hd9Var.e(false, xhbVar3.h);
                                }
                                this.P0.a.invalidate();
                            } else if (!z22) {
                                this.P0.h = 0.0f;
                            }
                            cg8 cg8Var = this.D0;
                            b41Var = b41.x;
                            if (b41Var != null && b41Var.h == cg8Var) {
                                b41Var.b();
                            }
                            this.l0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (xhbVar8 != null && this.p1.b == null)) {
                            this.P0.setOnSubtitleClick(null);
                            this.q3 = 0;
                            L0(this.c1, false, this.p1.f);
                            xhbVar4 = this.p1.b;
                            if (xhbVar4 != null) {
                                charSequence2 = xhbVar4.J ? wi6.L0(2131750800) : oib.u(this.P0.c[0], this.v1);
                            } else {
                                boolean u0 = u0();
                                ug8 ug8Var8 = this.p1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = ug8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = wi6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = wi6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        qob qobVar8 = this.k0;
                                        if (qobVar8 != null && (rhbVar = qobVar8.O0) != null && (storyItem7 = this.p1.a) != null && rhbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new gp2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.P0.b(charSequence, z22);
                                    }
                                    in5Var = this.g0;
                                    if (in5Var != null) {
                                        in5Var.f(false);
                                    }
                                    in5Var2 = this.h0;
                                    if (in5Var2 != null) {
                                        in5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = ug8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.L0(2131748494));
                                        spannableStringBuilder.setSpan(new mg6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        qob qobVar9 = this.k0;
                                        if (qobVar9 == null || (eh6Var = qobVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = eh6Var.s;
                                            i2 = 1;
                                            this.q3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) wi6.I(Math.max(i2, this.q3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = wi6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (ug8Var8.g() != null) {
                                            wib g = this.p1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new gp2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                pd0 pd0Var = new pd0(15.0f, this.d2, this.P0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(pd0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.d2;
                                                if (longValue > 0) {
                                                    TLRPC.User Z12 = pk7.u1(i12).Z1(g.b);
                                                    pd0Var.e(Z12);
                                                    spannableStringBuilder2.append((CharSequence) moc.r(Z12));
                                                } else {
                                                    TLRPC.Chat M03 = pk7.u1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    pd0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.p1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.P0.setOnSubtitleClick(new sy5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            qs3 qs3Var = new qs3();
                                            qs3Var.b = bm.M(1.5f);
                                            qs3Var.c = 5.0f;
                                            spannableString4.setSpan(qs3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) wi6.P(this.p1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.f1 || (storyItem6 = this.p1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = wi6.X(this.p1.a.date);
                                                String str6 = X;
                                                if (this.p1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    qs3 qs3Var2 = new qs3();
                                                    qs3Var2.b = bm.M(1.5f);
                                                    qs3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(qs3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) wi6.L0(2131751166));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                pd0 pd0Var2 = new pd0(15.0f, this.d2, this.P0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(pd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = qi3.n(this.p1.a.from_id);
                                                int i13 = this.d2;
                                                if (n > 0) {
                                                    TLRPC.User Z13 = pk7.u1(i13).Z1(Long.valueOf(n));
                                                    pd0Var2.e(Z13);
                                                    spannableStringBuilder3.append((CharSequence) moc.r(Z13));
                                                } else {
                                                    TLRPC.Chat M04 = pk7.u1(i13).M0(Long.valueOf(-n));
                                                    pd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.P0.setOnSubtitleClick(new xz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                qs3 qs3Var3 = new qs3();
                                                qs3Var3.b = bm.M(1.5f);
                                                qs3Var3.c = 5.0f;
                                                spannableString6.setSpan(qs3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) wi6.P(this.p1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    in5Var = this.g0;
                                    if (in5Var != null) {
                                    }
                                    in5Var2 = this.h0;
                                    if (in5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            in5Var = this.g0;
                            if (in5Var != null) {
                            }
                            in5Var2 = this.h0;
                            if (in5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        ug8 ug8Var9 = this.p1;
                        storyItem8 = ug8Var9.a;
                        if (storyItem12 == storyItem8 && xhbVar8 == ug8Var9.b) {
                        }
                        this.p1.l();
                        ug8Var = this.p1;
                        if ((!ug8Var.g || storyItem12 != ug8Var.a) && (rg8Var = this.r1) != null) {
                            qob qobVar10 = ((hob) rg8Var).d;
                            qobVar10.Z0 = false;
                            qobVar10.U();
                        }
                        ug8 ug8Var10 = this.p1;
                        z8 = (ug8Var10.f || (qobVar2 = this.k0) == null || (eh6Var3 = qobVar2.B0) == null || !ug8Var10.i(eh6Var3.j()) || !this.k0.B0.e()) ? false : true;
                        if (z8 != this.h1) {
                            this.h1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.H1 != null && (this.g1 || this.h1)) {
                                Y0();
                            }
                            pf8 pf8Var5 = this.C1;
                            if (pf8Var5 != null) {
                                pf8Var5.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                                z12 = true;
                                this.C1.G2(true);
                            } else {
                                z12 = true;
                            }
                            b0(z12);
                        }
                        linearLayout = this.H1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.g1 || this.p1.f) && !this.h1) ? 8 : 0);
                        }
                        if (this.D2) {
                            n0();
                            k0();
                            this.B2.setVisibility(0);
                            this.C2.setVisibility(0);
                            this.v2 = false;
                            this.u2 = false;
                            this.t2 = false;
                            pf8 pf8Var6 = this.C1;
                            if (pf8Var6 != null) {
                                pf8Var6.setVisibility(8);
                            }
                            xf8 xf8Var = this.x1;
                            if (xf8Var != null) {
                                xf8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.p0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.c1 < j ? pk7.u1(this.d2).M0(Long.valueOf(-this.c1)) : null;
                            if (this.p1.f) {
                                if (this.C1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.C1.setVisibility(0);
                            } else {
                                if ((moc.C(this.c1) || u0()) && (pf8Var2 = this.C1) != null) {
                                    pf8Var2.setVisibility(8);
                                } else if (!this.d1 && ((!this.e1 || (this.f1 && (bf2.q(M05) || bf2.s0(M05)))) && (pf8Var3 = this.C1) != null)) {
                                    b3 = 0;
                                    pf8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            pf8 pf8Var7 = this.C1;
                            if (pf8Var7 != null) {
                                pf8Var7.setOnSendButtonLongClick(this.p1.f ? new ff8(this, b3) : null);
                                pf8 pf8Var8 = this.C1;
                                boolean z24 = this.p1.f;
                                p0(true);
                                pf8Var8.U1(z24);
                                this.C1.b2(this.p1.f && !p0(true) && (this.W1 || this.C1.X0), true);
                            }
                            if (this.g1 && this.H1 == null) {
                                j0();
                            }
                            if (this.H1 != null) {
                                if (this.g1 || this.h1) {
                                    Y0();
                                }
                                this.H1.setVisibility(((!this.g1 || this.p1.f) && !this.h1) ? 8 : 0);
                            }
                            pf8 pf8Var9 = this.C1;
                            if (pf8Var9 != null) {
                                pf8Var9.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                            }
                            xf8 xf8Var2 = this.x1;
                            if (xf8Var2 != null) {
                                xf8Var2.setVisibility((!this.d1 || this.p1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.B2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (moc.C(this.c1)) {
                                k0();
                                this.C2.setVisibility(0);
                            } else {
                                ac acVar = this.C2;
                                if (acVar != null) {
                                    acVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.p0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        v02Var = this.D1;
                        if (v02Var != null) {
                            pf8 pf8Var10 = this.C1;
                            v02Var.setVisibility((pf8Var10 == null || pf8Var10.getVisibility() != 0 || this.p1.f) ? 8 : 0);
                        }
                        mp2Var = this.y1;
                        if (mp2Var != null) {
                            mp2Var.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.y1.a(this.m0.g0, false);
                            this.y1.setCount(this.m0.getUnreadMessagesCount());
                        }
                        kr7Var = this.B1;
                        if (kr7Var != null) {
                            if (!this.D2) {
                                ug8 ug8Var11 = this.p1;
                                if (ug8Var11.f && (eh6Var2 = eh6.N) != null && ug8Var11.i(eh6Var2.j())) {
                                    i5 = 0;
                                    kr7Var.setVisibility(i5);
                                    kr7 kr7Var2 = this.B1;
                                    eh6 eh6Var5 = eh6.N;
                                    kr7Var2.b(eh6Var5 == null && eh6Var5.r(), true);
                                    kr7 kr7Var3 = this.B1;
                                    eh6 eh6Var6 = eh6.N;
                                    kr7Var3.a(eh6Var6 != null || eh6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            kr7Var.setVisibility(i5);
                            kr7 kr7Var22 = this.B1;
                            eh6 eh6Var52 = eh6.N;
                            kr7Var22.b(eh6Var52 == null && eh6Var52.r(), true);
                            kr7 kr7Var32 = this.B1;
                            eh6 eh6Var62 = eh6.N;
                            kr7Var32.a(eh6Var62 != null || eh6Var62.G, true);
                        }
                        if (this.A1 != null) {
                            this.z1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.A1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A1.getLayoutParams();
                            kr7 kr7Var4 = this.B1;
                            int M = bm.M((kr7Var4 == null || kr7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.A1.setLayoutParams(layoutParams);
                            }
                        }
                        ug8Var2 = this.p1;
                        if (!ug8Var2.f || ((ug8Var2.h == null && ug8Var2.g() == null && this.p1.e() == null) || this.D2)) {
                            if (this.l1) {
                                qob qobVar11 = ((hob) this.r1).d;
                                qobVar11.L0 = false;
                                qobVar11.U();
                                rg8 rg8Var2 = this.r1;
                                this.K2 = false;
                                ((hob) rg8Var2).e();
                            }
                            this.l0.setVisibility(8);
                        } else {
                            ajb ajbVar = this.l0.b0;
                            ug8 ug8Var12 = this.p1;
                            CharSequence charSequence3 = ug8Var12.h;
                            wib g2 = ug8Var12.g();
                            wib e = this.p1.e();
                            if (this.k0.Z0) {
                                ug8 ug8Var13 = this.p1;
                                if (!ug8Var13.g && (storyItem11 = ug8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ajbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                                    this.l0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ajbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                            this.l0.setVisibility(0);
                        }
                        storyItem9 = this.p1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.m0.q(this.c1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.m0.p(false, false);
                                    this.l3 = j;
                                    pf8 pf8Var11 = this.C1;
                                    if (pf8Var11 != null) {
                                        pf8Var11.Q(true);
                                        this.C1.I2();
                                        b0(true);
                                    }
                                }
                                this.m0.setVisibility(0);
                                this.D0.invalidate();
                                if (this.r1 != null && w0()) {
                                    ((hob) this.r1).a(this.k1, this.c1);
                                }
                                z9 = this.e1;
                                ImageView imageView3 = this.o0;
                                boolean z25 = this.t2;
                                if (z9) {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    xf8 xf8Var3 = this.q0;
                                    if (xf8Var3 != null) {
                                        xf8Var3.setVisibility(8);
                                    }
                                    this.e0.setVisibility((this.d1 || this.p1.f) ? 8 : 0);
                                    this.e0.getLayoutParams().width = bm.M(40.0f);
                                } else {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    xf8 xf8Var4 = this.q0;
                                    if (xf8Var4 != null) {
                                        xf8Var4.setVisibility((!this.u2 || this.p1.f) ? 8 : 0);
                                    }
                                    this.e0.setVisibility((this.w1 || this.p1.f) ? 8 : 0);
                                }
                                this.e0.requestLayout();
                                this.k0.e1.append(this.c1, i);
                                if (this.l1) {
                                    F0(0L);
                                    X0();
                                    this.F0.b();
                                }
                                this.m0.setLivePlayer(this.k0.B0);
                                this.m1 = 0;
                                if (this.k0.O0 != null && (storyItem10 = this.p1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.k0.O0.i.size()) {
                                            fc7 fc7Var = (fc7) this.k0.O0.i.get(i4);
                                            if (fc7Var != null && fc7Var.i1() == i14) {
                                                this.m1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.k1;
                                this.n1 = i15;
                                int i16 = this.b1;
                                this.o1 = i16;
                                if (this.k0.R0) {
                                    this.n1 = (i16 - 1) - i15;
                                }
                                z10 = this.p1.e;
                                b6 b6Var = this.W;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.F2 = this.p1.h() ? 1.0f : 0.5f;
                                    boolean h = this.p1.h();
                                    fd9 fd9Var = this.a0;
                                    if (h) {
                                        fd9Var.setVisibility(0);
                                        this.b0.setVisibility(8);
                                        b6 b6Var2 = this.W;
                                        this.k0.getClass();
                                        b6Var2.setContentDescription(wi6.L0(!qob.D1 ? 2131747976 : 2131743326));
                                    } else {
                                        fd9Var.setVisibility(8);
                                        this.b0.setVisibility(0);
                                        this.W.setContentDescription(wi6.L0(2131747748));
                                    }
                                    this.W.setAlpha((1.0f - this.E3) * this.F2);
                                }
                                ug8 ug8Var14 = this.p1;
                                xhbVar5 = ug8Var14.b;
                                if (xhbVar5 == null) {
                                    this.d0.a(this.d1, xhbVar5, z21 && this.C3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = ug8Var14.a;
                                    cmb cmbVar = this.d0;
                                    boolean z26 = this.d1;
                                    if (storyItem21 != null) {
                                        cmbVar.b(z26, storyItem21, z21 && this.C3);
                                    } else {
                                        cmbVar.b(z26, null, z21 && this.C3);
                                    }
                                }
                                this.C3 = false;
                                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.R2 = false;
                                    TL_stories.StoryItem storyItem22 = this.p1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.f0.setReaction(null);
                                    } else {
                                        this.f0.setReaction(vf9.d(reaction));
                                    }
                                }
                                xhbVar6 = this.p1.b;
                                if (xhbVar6 == null && xhbVar6.J) {
                                    g0();
                                    this.K1.set(this.p1.b.c.x);
                                    this.K1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.L1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.L1 = null;
                                    }
                                    ikb ikbVar = this.K1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = ikbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(a73.h);
                                        this.L1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        ikbVar.setAlpha(1.0f);
                                    }
                                } else if (this.K1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.L1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.L1 = null;
                                    }
                                    if (z21 && this.K1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.K1.animate().alpha(0.0f).setDuration(180L).setInterpolator(a73.h).withEndAction(new cf8(this, b2));
                                        this.L1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.K1.setAlpha(0.0f);
                                        this.K1.setVisibility(8);
                                    }
                                }
                                tg8 tg8Var = this.Y0;
                                this.k0.getClass();
                                tg8Var.a(qob.D1, false);
                                if (this.l1 && this.p1.a != null) {
                                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                                }
                                if (this.d1) {
                                    wea.d(this.d2, this.c1, this.p1.a);
                                }
                                og0 og0Var = this.P0.b;
                                rhb rhbVar3 = this.k0.O0;
                                og0Var.setPadding(0, 0, (rhbVar3 != null || rhbVar3.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                                pk7.u1(this.d2).l4.l(this.p1.a);
                                if (!z && !this.d1 && this.a3 == null && !hqa.R && hqa.S) {
                                    cf8 cf8Var = new cf8(this, (byte) 3);
                                    this.a3 = cf8Var;
                                    bm.h3(cf8Var, 500L);
                                }
                                in5Var3 = this.h0;
                                if ((in5Var3 != null || !in5Var3.W) && this.p1.h()) {
                                    this.k0.getClass();
                                    if (qob.D1) {
                                        i3 = 0;
                                        if (pk7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            bm.r(this.r3);
                                            bm.h3(this.r3, 250L);
                                        }
                                        imageView = this.U;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((ug8Var3 = this.p1) != null && ug8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.V;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.p1.f || this.d0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.U;
                                if (imageView != null) {
                                }
                                imageView2 = this.V;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.m0.q(this.c1, null);
                        this.m0.setVisibility(8);
                        this.D0.invalidate();
                        if (this.r1 != null) {
                            ((hob) this.r1).a(this.k1, this.c1);
                        }
                        z9 = this.e1;
                        ImageView imageView32 = this.o0;
                        boolean z252 = this.t2;
                        if (z9) {
                        }
                        this.e0.requestLayout();
                        this.k0.e1.append(this.c1, i);
                        if (this.l1) {
                        }
                        this.m0.setLivePlayer(this.k0.B0);
                        this.m1 = 0;
                        if (this.k0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.k0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.k1;
                        this.n1 = i152;
                        int i162 = this.b1;
                        this.o1 = i162;
                        if (this.k0.R0) {
                        }
                        z10 = this.p1.e;
                        b6 b6Var3 = this.W;
                        if (z10) {
                        }
                        ug8 ug8Var142 = this.p1;
                        xhbVar5 = ug8Var142.b;
                        if (xhbVar5 == null) {
                        }
                        this.C3 = false;
                        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        xhbVar6 = this.p1.b;
                        if (xhbVar6 == null) {
                        }
                        if (this.K1 != null) {
                        }
                        tg8 tg8Var2 = this.Y0;
                        this.k0.getClass();
                        tg8Var2.a(qob.D1, false);
                        if (this.l1) {
                            zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                        }
                        if (this.d1) {
                        }
                        og0 og0Var2 = this.P0.b;
                        rhb rhbVar32 = this.k0.O0;
                        og0Var2.setPadding(0, 0, (rhbVar32 != null || rhbVar32.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                        pk7.u1(this.d2).l4.l(this.p1.a);
                        if (!z) {
                            cf8 cf8Var2 = new cf8(this, (byte) 3);
                            this.a3 = cf8Var2;
                            bm.h3(cf8Var2, 500L);
                        }
                        in5Var3 = this.h0;
                        if (in5Var3 != null) {
                        }
                        this.k0.getClass();
                        if (qob.D1) {
                        }
                        i3 = 0;
                        imageView = this.U;
                        if (imageView != null) {
                        }
                        imageView2 = this.V;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (xhbVar8 != null) {
                }
                pf8Var = this.C1;
                if (pf8Var != null) {
                }
                if (this.p1.f) {
                }
                this.L0.c();
                this.x0 = 0L;
                this.z0 = false;
                xhbVar3 = this.p1.b;
                if (xhbVar3 != null) {
                }
                cg8 cg8Var2 = this.D0;
                b41Var = b41.x;
                if (b41Var != null) {
                    b41Var.b();
                }
                this.l0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.P0.setOnSubtitleClick(null);
                this.q3 = 0;
                L0(this.c1, false, this.p1.f);
                xhbVar4 = this.p1.b;
                if (xhbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                in5Var = this.g0;
                if (in5Var != null) {
                }
                in5Var2 = this.h0;
                if (in5Var2 != null) {
                }
                ug8 ug8Var92 = this.p1;
                storyItem8 = ug8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.p1.l();
                ug8Var = this.p1;
                if (!ug8Var.g) {
                }
                qob qobVar102 = ((hob) rg8Var).d;
                qobVar102.Z0 = false;
                qobVar102.U();
                ug8 ug8Var102 = this.p1;
                if (ug8Var102.f) {
                }
                if (z8 != this.h1) {
                }
                linearLayout = this.H1;
                if (linearLayout != null) {
                }
                if (this.D2) {
                }
                v02Var = this.D1;
                if (v02Var != null) {
                }
                mp2Var = this.y1;
                if (mp2Var != null) {
                }
                kr7Var = this.B1;
                if (kr7Var != null) {
                }
                if (this.A1 != null) {
                }
                ug8Var2 = this.p1;
                if (ug8Var2.f) {
                }
                if (this.l1) {
                }
                this.l0.setVisibility(8);
                storyItem9 = this.p1.a;
                if (storyItem9 != null) {
                }
                this.m0.q(this.c1, null);
                this.m0.setVisibility(8);
                this.D0.invalidate();
                if (this.r1 != null) {
                }
                z9 = this.e1;
                ImageView imageView322 = this.o0;
                boolean z2522 = this.t2;
                if (z9) {
                }
                this.e0.requestLayout();
                this.k0.e1.append(this.c1, i);
                if (this.l1) {
                }
                this.m0.setLivePlayer(this.k0.B0);
                this.m1 = 0;
                if (this.k0.O0 != null) {
                }
                int i1522 = this.k1;
                this.n1 = i1522;
                int i1622 = this.b1;
                this.o1 = i1622;
                if (this.k0.R0) {
                }
                z10 = this.p1.e;
                b6 b6Var32 = this.W;
                if (z10) {
                }
                ug8 ug8Var1422 = this.p1;
                xhbVar5 = ug8Var1422.b;
                if (xhbVar5 == null) {
                }
                this.C3 = false;
                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                if (z7) {
                }
                xhbVar6 = this.p1.b;
                if (xhbVar6 == null) {
                }
                if (this.K1 != null) {
                }
                tg8 tg8Var22 = this.Y0;
                this.k0.getClass();
                tg8Var22.a(qob.D1, false);
                if (this.l1) {
                }
                if (this.d1) {
                }
                og0 og0Var22 = this.P0.b;
                rhb rhbVar322 = this.k0.O0;
                og0Var22.setPadding(0, 0, (rhbVar322 != null || rhbVar322.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                pk7.u1(this.d2).l4.l(this.p1.a);
                if (!z) {
                }
                in5Var3 = this.h0;
                if (in5Var3 != null) {
                }
                this.k0.getClass();
                if (qob.D1) {
                }
                i3 = 0;
                imageView = this.U;
                if (imageView != null) {
                }
                imageView2 = this.V;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.p1.a;
        if (storyItem4 != null) {
            this.k0.P0 = storyItem4.id;
        }
        this.k0.o0.A();
        this.z2 = true;
        if (!this.d1) {
        }
        c1(false);
        ug8 ug8Var72 = this.p1;
        TL_stories.StoryItem storyItem172 = ug8Var72.a;
        xhb xhbVar92 = ug8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (xhbVar92 == null || (hkbVar = xhbVar92.c) == null) ? 0 : hkbVar.f) == (storyItem12 == null ? storyItem12.id : (xhbVar8 == null || (hkbVar2 = xhbVar8.c) == null) ? 0 : hkbVar2.f)) {
        }
        if (z21) {
        }
        qobVar = this.k0;
        if (qobVar != null) {
            i6 = this.q3;
            groupCall = eh6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (xhbVar8 != null) {
        }
        pf8Var = this.C1;
        if (pf8Var != null) {
        }
        if (this.p1.f) {
        }
        this.L0.c();
        this.x0 = 0L;
        this.z0 = false;
        xhbVar3 = this.p1.b;
        if (xhbVar3 != null) {
        }
        cg8 cg8Var22 = this.D0;
        b41Var = b41.x;
        if (b41Var != null) {
        }
        this.l0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.P0.setOnSubtitleClick(null);
        this.q3 = 0;
        L0(this.c1, false, this.p1.f);
        xhbVar4 = this.p1.b;
        if (xhbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        in5Var = this.g0;
        if (in5Var != null) {
        }
        in5Var2 = this.h0;
        if (in5Var2 != null) {
        }
        ug8 ug8Var922 = this.p1;
        storyItem8 = ug8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.p1.l();
        ug8Var = this.p1;
        if (!ug8Var.g) {
        }
        qob qobVar1022 = ((hob) rg8Var).d;
        qobVar1022.Z0 = false;
        qobVar1022.U();
        ug8 ug8Var1022 = this.p1;
        if (ug8Var1022.f) {
        }
        if (z8 != this.h1) {
        }
        linearLayout = this.H1;
        if (linearLayout != null) {
        }
        if (this.D2) {
        }
        v02Var = this.D1;
        if (v02Var != null) {
        }
        mp2Var = this.y1;
        if (mp2Var != null) {
        }
        kr7Var = this.B1;
        if (kr7Var != null) {
        }
        if (this.A1 != null) {
        }
        ug8Var2 = this.p1;
        if (ug8Var2.f) {
        }
        if (this.l1) {
        }
        this.l0.setVisibility(8);
        storyItem9 = this.p1.a;
        if (storyItem9 != null) {
        }
        this.m0.q(this.c1, null);
        this.m0.setVisibility(8);
        this.D0.invalidate();
        if (this.r1 != null) {
        }
        z9 = this.e1;
        ImageView imageView3222 = this.o0;
        boolean z25222 = this.t2;
        if (z9) {
        }
        this.e0.requestLayout();
        this.k0.e1.append(this.c1, i);
        if (this.l1) {
        }
        this.m0.setLivePlayer(this.k0.B0);
        this.m1 = 0;
        if (this.k0.O0 != null) {
        }
        int i15222 = this.k1;
        this.n1 = i15222;
        int i16222 = this.b1;
        this.o1 = i16222;
        if (this.k0.R0) {
        }
        z10 = this.p1.e;
        b6 b6Var322 = this.W;
        if (z10) {
        }
        ug8 ug8Var14222 = this.p1;
        xhbVar5 = ug8Var14222.b;
        if (xhbVar5 == null) {
        }
        this.C3 = false;
        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
        if (z7) {
        }
        xhbVar6 = this.p1.b;
        if (xhbVar6 == null) {
        }
        if (this.K1 != null) {
        }
        tg8 tg8Var222 = this.Y0;
        this.k0.getClass();
        tg8Var222.a(qob.D1, false);
        if (this.l1) {
        }
        if (this.d1) {
        }
        og0 og0Var222 = this.P0.b;
        rhb rhbVar3222 = this.k0.O0;
        og0Var222.setPadding(0, 0, (rhbVar3222 != null || rhbVar3222.g() == this.o1) ? 0 : bm.M(56.0f), 0);
        pk7.u1(this.d2).l4.l(this.p1.a);
        if (!z) {
        }
        in5Var3 = this.h0;
        if (in5Var3 != null) {
        }
        this.k0.getClass();
        if (qob.D1) {
        }
        i3 = 0;
        imageView = this.U;
        if (imageView != null) {
        }
        imageView2 = this.V;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (pk7.u1(this.d2).y2()) {
            i5.b(this.d2);
            return;
        }
        int i = hqa.Z;
        if (i <= 0 || !this.L2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        hqa.Z = i2;
        hqa.R(i2);
        de deVar = new de(0, this.c0, getContext());
        deVar.setTitle(wi6.M0(2131744366, null));
        deVar.n(wi6.M0(2131744367, null));
        String M0 = wi6.M0(2131746337, null);
        oe oeVar = new oe(runnable, (byte) 15);
        deVar.m0 = M0;
        deVar.n0 = oeVar;
        String M02 = wi6.M0(2131752564, null);
        ze8 ze8Var = new ze8((byte) 3);
        deVar.o0 = M02;
        deVar.p0 = ze8Var;
        deVar.show();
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
        int max = (int) (Math.max(bm.f1().x, bm.f1().y) / bm.p);
        String m = ho4.m(max, max, "_");
        ArrayList arrayList11 = this.s3;
        arrayList11.clear();
        ArrayList arrayList12 = this.t3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.I0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((qe9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.k1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.G0;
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
                ArrayList arrayList14 = this.X0;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.W0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((xhb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.c1;
                    storyItem3.dialogId = j;
                    xhb s = this.t1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !fc7.U4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.W(gu5.g(str4), m.concat("_pframe"), gu5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.X(gu5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize y = uf4.y(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                gu5 b = gu5.b(yhb.B(this.d2, storyItem3));
                                String concat = m.concat("_pframe");
                                gu5 c = gu5.c(y, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.W(b, concat, c, m, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize y2 = uf4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    uf4.w(800, photo.sizes);
                                    imageReceiver2.W(null, null, gu5.i(y2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !fc7.U4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = yhb.B(this.d2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = uf4.I(this.d2).H(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.d2);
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
                            sb2.append(URLEncoder.encode(uf4.D(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + uf4.t(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (st3.d()) {
                                            uf4.I(this.d2).a0(B, storyItem, 1, 1);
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
                                qe9 qe9Var = new qe9(this);
                                qe9Var.e(vf9.d(tL_mediaAreaSuggestedReaction.reaction));
                                qe9Var.b(this.B0);
                                arrayList10 = arrayList5;
                                arrayList10.add(qe9Var);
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
                ImageReceiver imageReceiver3 = this.H0;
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
                    ArrayList arrayList142 = this.X0;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.W0;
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
        hob hobVar = (hob) this.r1;
        qob qobVar = hobVar.d;
        if (hqa.j() && hqa.b()) {
            boolean z2 = qobVar.H0;
            ArrayList arrayList17 = qobVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((pob) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                pob pobVar = new pob(qobVar, qobVar.D0, qobVar.C0);
                pobVar.setOnSeekUpdate(new ijb((Object) hobVar, (Object) pobVar, (byte) 10));
                pobVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                pobVar.document = document;
                if (document != null) {
                    fh4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = fh4.I;
                }
                pobVar.preparePlayer(uri, qob.D1, qob.B1);
                arrayList17.add(pobVar);
                if (arrayList17.size() > 2) {
                    ((pob) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.f2 = false;
        this.w2 = true;
        this.c3 = false;
        this.e1 = false;
        this.f1 = false;
        long j = this.c1;
        sg8 sg8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (j >= 0) {
            this.d1 = j == znc.h(this.d2).e();
            TLRPC.User Z1 = pk7.u1(this.d2).Z1(Long.valueOf(this.c1));
            TL_account.RequirementToContact Q2 = pk7.u1(this.d2).Q2(this.c1);
            this.g1 = !znc.h(this.d2).p() && (Q2 instanceof TL_account.requirementToContactPremium);
            this.i1 = qi3.j(Q2);
            ad0Var.q(Z1);
            sg8Var.a.getImageReceiver().S(Z1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (this.t1.g(j)) {
                this.c3 = true;
            } else {
                boolean z = l21.a;
            }
            TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && pk7.u1(this.d2).N0(-this.c1) == null) {
                en7.a0(this.d2).H0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            this.g1 = this.f1 && !bf2.q(M0);
            this.i1 = pk7.u1(this.d2).O1(this.c1);
            ad0Var.p(M0);
            sg8Var.a.getImageReceiver().S(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            yhb yhbVar = this.t1;
            long j2 = this.c1;
            kp6 kp6Var = yhbVar.m;
            axc axcVar = (axc) kp6Var.f(j2);
            if (axcVar == null) {
                axcVar = new axc(yhbVar.a, j2, yhbVar);
                kp6Var.k(j2, axcVar);
            }
            axcVar.b(true);
        }
        b1();
        this.k1 = i;
        if (i < 0) {
            this.k1 = 0;
        }
        this.x0 = 0L;
        this.z0 = false;
        this.j3 = null;
        this.k3 = null;
        boolean z2 = this.e1;
        cg8 cg8Var = this.D0;
        qob qobVar = this.k0;
        int i2 = 8;
        ug8 ug8Var = this.p1;
        if (z2) {
            l0();
            if (this.C1 == null && (this.f1 || ug8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                pf8 pf8Var = this.C1;
                if (ug8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i2 = 0;
                }
                pf8Var.setVisibility(i2);
                pf8 pf8Var2 = this.C1;
                boolean z3 = ug8Var.f;
                p0(true);
                pf8Var2.U1(z3);
                this.C1.b2(ug8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                zw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = ug8Var.a;
                qobVar.getClass();
                editField.setText(qob.y(j3, storyItem));
                this.C1.M1(this.d2, this.c1);
                this.C1.B2(M02, null);
            }
            io ioVar = this.r0;
            n83 n83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                xf8 xf8Var = this.e0;
                ioVar2.setCallback(xf8Var);
                this.r0.u(n83Var.h(p0c.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(xf8Var);
            }
            xf8 xf8Var2 = this.q0;
            if (xf8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(xf8Var2);
                this.s0.u(n83Var.h(p0c.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(xf8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            cg8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z4 = ug8Var.f;
            xf8 xf8Var3 = this.x1;
            if (z4) {
                xf8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                xf8Var3.setVisibility(0);
                pf8 pf8Var3 = this.C1;
                if (pf8Var3 != null) {
                    pf8Var3.setVisibility(8);
                }
            }
            pf8 pf8Var4 = this.C1;
            if (pf8Var4 != null) {
                boolean z5 = ug8Var.f;
                p0(true);
                pf8Var4.U1(z5);
                this.C1.b2(ug8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(qobVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (qobVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (qobVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                            indexOf = this.a1.size() - 1;
                        }
                    }
                    this.k1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.X0.isEmpty();
                    ArrayList arrayList2 = this.W0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.t1.f.get(this.c1)) {
                                this.k1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.k1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            cg8Var.invalidate();
            invalidate();
        } else {
            if (this.C1 == null) {
                f0();
            }
            if (this.g1 && this.H1 == null) {
                j0();
            }
            if (this.H1 != null) {
                if (this.g1 || this.h1) {
                    Y0();
                }
                this.H1.setVisibility(((!this.g1 || ug8Var.f) && !this.h1) ? 8 : 0);
            }
            ikb ikbVar = this.K1;
            if (ikbVar != null) {
                ikbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            pf8 pf8Var5 = this.C1;
            if (pf8Var5 != null) {
                pf8Var5.setVisibility((u0() || moc.C(this.c1)) ? 8 : 0);
                pf8 pf8Var6 = this.C1;
                boolean z6 = ug8Var.f;
                p0(true);
                pf8Var6.U1(z6);
                this.C1.b2(ug8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                zw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                qobVar.getClass();
                editField2.setText(qob.y(j4, storyItem2));
                this.C1.M1(this.d2, this.c1);
                TLRPC.UserFull a2 = pk7.u1(this.d2).a2(this.c1);
                if (a2 != null) {
                    this.C1.B2(null, a2);
                } else {
                    pk7.u1(this.d2).h3(pk7.u1(this.d2).Z1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            xf8 xf8Var4 = this.x1;
            if (xf8Var4 != null) {
                xf8Var4.setVisibility(8);
            }
            cg8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.h1;
        TextView textView = this.I1;
        if (z) {
            if (textView != null) {
                textView.setText(wi6.M0(2131748492, null));
            }
            TextView textView2 = this.J1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(wi6.M0(this.f1 ? 2131744143 : 2131743971, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(wi6.M0(2131743970, null));
        }
    }

    public final void Z() {
        gg8 gg8Var = this.l0;
        if (gg8Var.W.w()) {
            gg8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        qob qobVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((xhb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == qobVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(qobVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (qobVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (qobVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = qobVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !qobVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.W0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.V0.max_read_id) {
                        this.k1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.k1 == -1) {
            this.k1 = 0;
        }
    }

    public final void a0() {
        if (this.l1) {
            ((hob) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var == null || this.d3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(qob.B1 - 0.2f) < 0.05f) {
                this.e3.setSubtext(wi6.M0(2131743048, null));
            } else if (Math.abs(qob.B1 - 0.5f) < 0.05f) {
                this.e3.setSubtext(wi6.M0(2131743050, null));
            } else if (Math.abs(qob.B1 - 1.0f) < 0.05f) {
                this.e3.setSubtext(wi6.M0(2131743051, null));
            } else if (Math.abs(qob.B1 - 1.5f) < 0.05f) {
                this.e3.setSubtext(wi6.M0(2131743052, null));
            } else {
                float abs = Math.abs(qob.B1 - 2.0f);
                c8 c8Var2 = this.e3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(wi6.M0(2131743049, null));
                } else {
                    c8Var2.setSubtext(wi6.a0(null, null, 2131743053, p0b.a(qob.B1).concat("x")));
                }
            }
        }
        this.d3.B0(z, qob.B1);
    }

    public final void b0(boolean z) {
        if (this.C1 != null && this.G2 && this.B0) {
            cf8 cf8Var = this.p3;
            bm.r(cf8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            ug8 ug8Var = this.p1;
            if ((z2 && !ug8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.W1(" ", z);
                return;
            }
            if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.W1(fbb.U0(wi6.a0(null, null, 2131743403, wi6.E(this.i1, ','))), z);
                return;
            }
            if (!ug8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.L2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.C1.getEditField().getPaint().measureText(wi6.a0(null, null, 2131744369, String.format(locale, "%02d:%02d", 99, 99)));
                    this.C1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.C1.getEditField().getMeasuredWidth();
                    pf8 pf8Var = this.C1;
                    if (f >= measuredWidth) {
                        String a0 = wi6.a0(null, null, 2131744369, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        pf8Var.e = a0;
                        pf8Var.f = format;
                        pf8Var.x2(z);
                    } else {
                        pf8Var.W1(wi6.a0(null, null, 2131744370, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    bm.h3(cf8Var, 1000L);
                    return;
                }
            }
            this.L2 = false;
            this.C1.setEnabled(true);
            boolean z3 = ug8Var.f;
            pf8 pf8Var2 = this.C1;
            if (!z3) {
                pf8Var2.W1(wi6.M0(this.f1 ? 2131745840 : 2131745845, null), z);
                return;
            }
            long starsPrice = pf8Var2.getStarsPrice();
            pf8 pf8Var3 = this.C1;
            if (starsPrice <= 0) {
                pf8Var3.W1(wi6.M0(2131751961, null), z);
                return;
            }
            pf8Var3.W1(fbb.a1(false, wi6.a0(null, null, 2131751960, wi6.E((int) starsPrice, ',')), this.C1.g7), z);
            gp2 gp2Var = this.C1.g7[0];
            if (gp2Var != null) {
                gp2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        rhb rhbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        qob qobVar = this.k0;
        if (!qobVar.N0) {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (rhbVar = qobVar.O0) != null) {
                if (rhbVar instanceof lhb) {
                    arrayList3.clear();
                    ArrayList E = pk7.u1(this.d2).Q1().E(this.c1);
                    String str = ((lhb) qobVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            xhb xhbVar = (xhb) E.get(i2);
                            hkb hkbVar = xhbVar.c;
                            if (hkbVar != null && !hkbVar.g && TextUtils.equals(hkbVar.K0, str)) {
                                arrayList3.add(xhbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    fc7 f = qobVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (qobVar.O0 != null) {
                while (i < qobVar.O0.i.size()) {
                    arrayList.add(((fc7) qobVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = qobVar.Q0;
                if (peerStories == null || qi3.n(peerStories.peer) != this.c1) {
                    x = this.t1.x(this.c1);
                    this.V0 = x;
                    if (x == null) {
                        x = this.t1.y(this.c1);
                        this.V0 = x;
                    }
                } else {
                    x = qobVar.Q0;
                    this.V0 = x;
                }
                this.e2 = 0;
                if (x != null) {
                    this.e2 = x.stories.size();
                    arrayList.addAll(this.V0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.t1.E(this.c1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!qobVar.S0) {
            arrayList.add(qobVar.T0);
        }
        this.b1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.T2) {
            if (this.S2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.Z1;
            hf9 hf9Var = this.S2;
            if (i > 0) {
                bm.x1(hf9Var.getReactionsWindow().c);
                return true;
            }
            hf9Var.getReactionsWindow().d();
            return true;
        }
        ag8 ag8Var = this.K0;
        if (ag8Var != null) {
            in5 in5Var = ag8Var.c;
            if (in5Var != null) {
                in5Var.f(true);
                ag8Var.c = null;
            }
            ag8Var.b = null;
            ag8Var.invalidate();
            ag8Var.b(false);
        }
        gg8 gg8Var = this.l0;
        if (gg8Var.W.w()) {
            gg8Var.W.e(false);
            return true;
        }
        in5 in5Var2 = this.g0;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
        in5 in5Var3 = this.h0;
        if (in5Var3 != null) {
            in5Var3.f(true);
        }
        jn5 jn5Var = this.x2;
        if (jn5Var != null) {
            jn5Var.a();
        }
        qg8 qg8Var = this.U0;
        if (qg8Var != null && qg8Var.a) {
            qg8Var.a();
            return true;
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null && pf8Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = wi6.M0(2131751351, null);
                deVar.U = wi6.M0(2131751352, null);
            } else {
                deVar.S = wi6.M0(2131751348, null);
                deVar.U = wi6.M0(2131751349, null);
            }
            alertDialog$Builder.j(wi6.M0(2131751350, null), new af8(this, b));
            alertDialog$Builder.g(wi6.M0(2131751727, null), null);
            ((hob) this.r1).h(deVar);
            return true;
        }
        hf9 hf9Var2 = this.G1;
        if (hf9Var2 != null && hf9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        pf8 pf8Var2 = this.C1;
        if (pf8Var2 != null && pf8Var2.U0()) {
            int i2 = this.Z1;
            pf8 pf8Var3 = this.C1;
            if (i2 > 0) {
                bm.x1(pf8Var3.getEmojiView());
                return true;
            }
            pf8Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < bm.M(20.0f)) {
            if (gg8Var.getVisibility() != 0 || gg8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            gg8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
        pf8 pf8Var4 = this.C1;
        if (pf8Var4 != null) {
            long j = this.c1;
            TL_stories.StoryItem storyItem = this.p1.a;
            Editable editText = pf8Var4.getEditText();
            this.k0.getClass();
            qob.N(j, storyItem, editText);
        }
        bm.x1(this.C1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        m02 m02Var;
        boolean z2;
        int i2;
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem == null) {
            storyItem = ug8Var.c;
        }
        boolean z3 = this.e1;
        if (z3 || this.d1) {
            if (storyItem == null) {
                this.b2.setText("");
                this.g2.setVisibility(8);
                this.c2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            qob qobVar = this.k0;
            xf8 xf8Var = this.e0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.b2.setText(qobVar.O0 == null ? wi6.M0(2131747720, null) : wi6.M0(2131747719, null));
                    this.b2.setTranslationX(bm.M(16.0f));
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject d2 = pk7.u1(this.d2).d2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (d2 != null) {
                            this.c2.b(i5, this.d2, d2);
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
                        m02Var = this.c2;
                        if (i6 >= i) {
                            break;
                        }
                        m02Var.b(i6, this.d2, null);
                        i6++;
                    }
                    m02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gp2 gp2Var = new gp2(R.drawable.mini_views_likes, 0);
                        gp2Var.y = -53704;
                        gp2Var.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gp2 gp2Var2 = new gp2(R.drawable.mini_repost_story, 0);
                        gp2Var2.y = -14161823;
                        gp2Var2.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(gp2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.b2.setText(spannableStringBuilder);
                    m02 m02Var2 = this.c2;
                    if (i5 == 0) {
                        m02Var2.setVisibility(8);
                        this.b2.setTranslationX(bm.M(16.0f));
                    } else {
                        m02Var2.setVisibility(0);
                        this.b2.setTranslationX(bm.M(10.0f) + xr1.l(i5, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.g2.setVisibility(0);
                }
                xf8Var.getLayoutParams().width = bm.M(40.0f);
                this.p0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            io ioVar = this.s0;
            if (ioVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.w0 = false;
            } else {
                ioVar.t(Integer.toString(i2), z && this.w0, true);
                this.w0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.r0.t(Integer.toString(i7), z && this.v0, true);
                this.v0 = true;
                z2 = true;
            } else {
                this.v0 = false;
                z2 = false;
            }
            if (!z) {
                this.t0.f(true, z2 ? 1.0f : 0.0f);
                gn gnVar = this.u0;
                if (gnVar != null) {
                    gnVar.f(true, this.w0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
            if (!(this.f1 && (bf2.q(M0) || bf2.s0(M0))) && storyItem.views.views_count > 0) {
                this.b2.setText(qobVar.O0 == null ? wi6.M0(2131747720, null) : wi6.M0(2131747719, null));
                this.b2.setTranslationX(bm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new gp2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                this.b2.setText(spannableStringBuilder2);
            } else {
                this.b2.setText("");
            }
            xf8Var.getLayoutParams().width = (int) (bm.M(40.0f) + (this.v0 ? this.r0.d + bm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + xf8Var.getLayoutParams().width;
            xf8 xf8Var2 = this.q0;
            if (xf8Var2 != null) {
                xf8Var2.getLayoutParams().width = (int) (bm.M(40.0f) + (this.w0 ? this.s0.d + bm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += xf8Var2.getLayoutParams().width;
                xf8Var2.requestLayout();
            }
            this.x1.requestLayout();
            xf8Var.requestLayout();
            this.c2.setVisibility(8);
            this.g2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = ug8Var.a;
            ag8 ag8Var = this.K0;
            if (storyItem2 == null) {
                ag8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ag8Var.getChildCount(); i8++) {
                if (ag8Var.getChildAt(i8) instanceof fmb) {
                    ((fmb) ag8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.j2 == null) {
            l51 l51Var = new l51(this, getContext(), this.c0);
            this.j2 = l51Var;
            l51Var.d3 = new tf8(this);
            l51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            l51 l51Var2 = this.j2;
            l51Var2.X0 = true;
            l51Var2.v0();
            l51 l51Var3 = this.j2;
            l51Var3.Y0 = new uf8(this);
            l51Var3.i0().setText(this.C1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: vg8.d1():void");
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eh6 eh6Var;
        int i3 = xw7.D5;
        qob qobVar = this.k0;
        boolean z = false;
        if (i == i3 || (i == xw7.F5 && qobVar.O0 == objArr[0])) {
            rg8 rg8Var = this.r1;
            if (rg8Var == null || !((hob) rg8Var).d.H0) {
                if (this.l1) {
                    b1();
                    if (this.b1 == 0) {
                        if (this.f2) {
                            return;
                        }
                        this.f2 = true;
                        ((hob) this.r1).j();
                        return;
                    }
                    int i4 = this.k1;
                    ArrayList arrayList = this.W0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.X0;
                    if (i4 >= arrayList2.size() + size) {
                        this.k1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.d1 || this.e1) {
                        c1(true);
                    }
                }
                TL_stories.PeerStories peerStories = qobVar.Q0;
                if (peerStories != null) {
                    this.t1.U(peerStories, true);
                } else {
                    long j = this.c1;
                    if (j != 0) {
                        yhb yhbVar = this.t1;
                        TL_stories.PeerStories x = yhbVar.x(j);
                        if (x == null) {
                            x = yhbVar.y(j);
                            z = true;
                        }
                        yhbVar.U(x, z);
                    }
                }
                c8 c8Var = this.T0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.t1.L(this.c1) && this.p1.e && !hqa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.s3) {
            W0(false);
            return;
        }
        if (i == xw7.q4) {
            this.l0.b0.invalidate();
            return;
        }
        if (i == xw7.L5) {
            b0(true);
            return;
        }
        if (i == xw7.e3) {
            uy n = pk7.u1(this.d2).Q1().n();
            if (n == null || !n.a(this.d2, 1) || this.r1 == null) {
                return;
            }
            vv0 vv0Var = new vv0(this, (byte) 9);
            Context X = bm.X(getContext());
            if (X == null) {
                X = LaunchActivity.L1;
            }
            ((hob) this.r1).h(new qb6(n.b(), this.d2, null, X, vv0Var));
            return;
        }
        if (i == xw7.o3) {
            TL_account.RequirementToContact Q2 = pk7.u1(this.d2).Q2(this.c1);
            boolean z2 = this.c1 >= 0 && !znc.h(this.d2).p() && (Q2 instanceof TL_account.requirementToContactPremium);
            if (this.g1 == z2 && this.i1 == qi3.j(Q2)) {
                return;
            }
            this.g1 = z2;
            this.i1 = qi3.j(Q2);
            W0(false);
            b0(true);
            return;
        }
        if (i == xw7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != xw7.H2) {
            if (i == xw7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (qobVar == null || (eh6Var = qobVar.B0) == null || eh6Var.j() != longValue) {
            return;
        }
        W0(false);
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.Q(true);
            this.C1.G2(true);
            b0(true);
        }
        kf8 kf8Var = this.m0;
        if (kf8Var != null) {
            eh6 eh6Var2 = kf8Var.Q;
            if (kf8Var.I != (eh6Var2 != null ? eh6Var2.m() : 0L)) {
                kf8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sx1 sx1Var;
        Canvas canvas2;
        io ioVar;
        io ioVar2;
        d1();
        if (this.e1 && (ioVar2 = this.r0) != null) {
            ioVar2.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        if (this.e1 && (ioVar = this.s0) != null) {
            ioVar.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.V2;
        LinearLayout linearLayout = this.p0;
        xf8 xf8Var = this.e0;
        if (z) {
            float measuredWidth = (xf8Var.getMeasuredWidth() / 2.0f) + xf8Var.getX() + linearLayout.getX();
            float measuredHeight = (xf8Var.getMeasuredHeight() / 2.0f) + xf8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float V1 = bm.V1(this.X2, measuredWidth - f, a73.g.getInterpolation(this.W2));
            float V12 = bm.V1(this.Y2, measuredHeight - f, this.W2);
            int Y1 = bm.Y1(this.W2, this.Z2, M);
            if (this.Q2) {
                qm qmVar = this.P2;
                if (qmVar != null) {
                    float f2 = Y1;
                    qmVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.P2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.O2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.R2) {
            float measuredWidth2 = (xf8Var.getMeasuredWidth() / 2.0f) + xf8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (xf8Var.getMeasuredHeight() / 2.0f) + xf8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (this.Q2) {
                sm smVar = this.N2;
                if (smVar != null) {
                    float f4 = M2 / 2.0f;
                    smVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.N2.b(canvas);
                    if (this.N2.c()) {
                        this.N2.d(this);
                        this.N2 = null;
                        this.R2 = false;
                    }
                } else {
                    this.R2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.M2;
                imageReceiver2.g0(f7, f8, f5, f5);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.R2 = false;
                }
            }
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            sx1 sx1Var2 = pf8Var.n2;
            sx1 sx1Var3 = pf8Var.o2;
            if (pf8Var.getAlpha() == 0.0f || (sx1Var = pf8Var.f1) == null || sx1Var.getParent() == null || pf8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(pf8Var.f1.getX() + sx1Var2.getX() + sx1Var3.getX() + pf8Var.getX(), pf8Var.f1.getY() + sx1Var2.getY() + sx1Var3.getY() + pf8Var.getY());
            if (pf8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, pf8Var.getMeasuredWidth(), pf8Var.getMeasuredHeight(), (int) (pf8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            pf8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y55 y55Var;
        float M;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        pf8 pf8Var = this.C1;
        Paint paint = this.O1;
        xf8 xf8Var = this.e0;
        tg8 tg8Var = this.Y0;
        if (view == pf8Var) {
            float f = this.R1;
            ug8 ug8Var = this.p1;
            if (f > 0.0f && !ug8Var.f) {
                tg8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), tg8Var.l);
            }
            RectF rectF = tg8Var.h;
            RectF rectF2 = tg8Var.i;
            RectF rectF3 = tg8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (ug8Var.f) {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                kr7 kr7Var = this.B1;
                if (kr7Var != null && kr7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            } else {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (xf8Var != null && xf8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + xf8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(bm.M(10.0f) + M, ((this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f));
            this.C1.setTranslationX((1.0f - this.R1) * M);
            this.C1.getEditField().setTranslationY(ho4.z(1.0f, this.R1, -bm.M(2.0f), this.C1.getMeasuredHeight() > bm.M(50.0f) ? ((1.0f - this.R1) * (this.C1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Z1(this.R1, rectF2, tg8Var.h, rectF3);
            qm0 qm0Var = this.M1;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                qm0Var.s(M3);
                qm0Var.setAlpha((int) ((1.0f - this.E3) * (1.0f - this.S1) * 255.0f * getHideInterfaceAlpha()));
                qm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.R1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (pf8Var != null && pf8Var.V0(view)) {
                float M4 = bm.M(30.0f);
                RectF rectF4 = tg8Var.k;
                RectF rectF5 = tg8Var.k;
                rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
                this.B3.rewind();
                this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.B3);
                qm0 qm0Var2 = this.N1;
                if (qm0Var2 != null) {
                    qm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    qm0Var2.t(M4, M4, M4, M4);
                    qm0Var2.setAlpha(xw7.d4);
                    qm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.G1 || this.C1 == null) {
                if (view == this.S2) {
                    view.setTranslationY((this.p0.getY() + (xf8Var.getY() + (-(r2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    cg8 cg8Var = this.D0;
                    if (view == cg8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (y55Var = this.h3) != null && !y55Var.r) {
                        RecordingCanvas j2 = y55Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(fp2.f(0.2f, -16777216, -1));
                        j2.translate(cg8Var.getX(), cg8Var.getY());
                        view.draw(j2);
                        y55Var.k();
                    }
                }
            } else {
                view.setTranslationY(((this.C1.getY() + this.C1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - bm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.y1 != null || getContext() == null) {
            return;
        }
        mp2 mp2Var = new mp2(getContext(), this.i3);
        this.y1 = mp2Var;
        mp2Var.setOnClickListener(new df8(this, (byte) 5));
        addView(this.y1, o6f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        n83 n83Var = this.c0;
        pf8 pf8Var = new pf8(this, bm.X(getContext()), this, new uv0(n83Var, (byte) 4));
        this.C1 = pf8Var;
        zw3 editField = pf8Var.getEditField();
        editField.getClass();
        rw3 rw3Var = new rw3(editField, (byte) 0);
        editField.u0 = rw3Var;
        rw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        rw3 rw3Var2 = new rw3(editField, (byte) 1);
        editField.v0 = rw3Var2;
        rw3Var2.b = 5;
        rw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new qf8(this));
        setDelegate(this.C1);
        pf8 pf8Var2 = this.C1;
        pf8Var2.i6 = false;
        pf8Var2.j6 = true;
        if (this.p1.f) {
            pf8Var2.G1(false, false, false);
        } else {
            pf8Var2.G1(true, true, false);
        }
        this.C1.updateColors();
        pf8 pf8Var3 = this.C1;
        pf8Var3.k6 = true;
        addView(pf8Var3, o6f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.o3 != null) {
            this.C1.G2(false);
        }
        this.C1.v3 = this.a2;
        k40 k40Var = this.n2;
        ((ArrayList) k40Var.g).add(this.D0);
        ((ArrayList) k40Var.g).add(this);
        if (this.B0) {
            this.C1.j1();
        }
        b0(false);
        if (u0()) {
            this.C1.setVisibility(8);
        }
        v02 v02Var = new v02(getContext(), n83Var, this.i3, this.g3);
        this.D1 = v02Var;
        v02Var.setOnClickListener(new af8(this, (byte) 2));
        addView(this.D1, o6f.e(57, xw7.W4, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        ikb ikbVar = new ikb(getContext(), this.c0);
        this.K1 = ikbVar;
        ikbVar.setOnClickListener(new df8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, o6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.a1;
    }

    public long getCurrentPeer() {
        return this.c1;
    }

    public int getListPosition() {
        return this.m1;
    }

    public Bitmap getPlayingBitmap() {
        cg8 cg8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(cg8Var.getWidth(), cg8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public yhb getStoriesController() {
        return pk7.u1(this.d2).Q1();
    }

    public int getStoriesCount() {
        return Math.max(this.e2, this.W0.size()) + this.X0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.W0;
    }

    public final void h0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        kr7 kr7Var = new kr7(getContext(), this.i3);
        this.B1 = kr7Var;
        kr7Var.setOnClickListener(new df8(this, (byte) 9));
        kr7 kr7Var2 = this.B1;
        eh6 eh6Var = eh6.N;
        boolean z = true;
        kr7Var2.b(eh6Var != null && eh6Var.r(), false);
        kr7 kr7Var3 = this.B1;
        eh6 eh6Var2 = eh6.N;
        if (eh6Var2 != null && !eh6Var2.G) {
            z = false;
        }
        kr7Var3.a(z, false);
        addView(this.B1, o6f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        this.z1 = new f58(getContext(), this.d2);
        g58 g58Var = new g58(getContext(), this.z1, this.i3);
        this.A1 = g58Var;
        g58Var.setOnClickListener(new df8(this, (byte) 10));
        this.A1.setOnLongClickListener(new ff8(this, (byte) 1));
        addView(this.A1, o6f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.z1, o6f.d(xw7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.H1 != null) {
            return;
        }
        if (this.C1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.H1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.I1 = textView;
        textView.setTextColor(-8026747);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setText(wi6.M0(this.f1 ? 2131744143 : 2131743971, null));
        TextView textView2 = new TextView(getContext());
        this.J1 = textView2;
        textView2.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView3 = this.J1;
        int M = bm.M(40.0f);
        textView3.setBackground(p0c.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        cdf.a(this.J1);
        this.J1.setText(wi6.M0(2131743970, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, o6f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, o6f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, o6f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, o6f.d(-1, -1.0f, xw7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.C2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.C2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.C2.setTextColor(fp2.f(0.5f, -16777216, -1));
        this.C2.setGravity(19);
        this.C2.setText(wi6.M0(2131743969, null));
        addView(this.C2, o6f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        xf8 xf8Var = new xf8(this, getContext(), (byte) 0);
        this.x1 = xf8Var;
        xf8Var.setClickable(true);
        addView(this.x1, o6f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.g2 = k91Var;
        k91Var.setOnClickListener(new df8(this, (byte) 8));
        this.x1.addView(this.g2, o6f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        m02 m02Var = new m02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.c2 = m02Var;
        m02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, o6f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, o6f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        k91 k91Var2 = this.g2;
        int M = bm.M(15.0f);
        int p = fp2.p(-1, xw7.E1);
        k91Var2.setBackground(p0c.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(p0c.L(fp2.p(-1, xw7.E1), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.p1.f) {
            return;
        }
        boolean p = znc.h(this.d2).p();
        n83 n83Var = this.c0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, wi6.M0(2131744368, null), false, n83Var).setOnClickListener(new df8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        lf8 lf8Var = new lf8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, wi6.M0(2131744368, null), false, n83Var);
        c.setOnClickListener(new df8(this, (byte) 13));
        c.setIcon(lf8Var);
    }

    public final void n0() {
        if (this.B2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131743931, null));
        int i = p0c.A6;
        n83 n83Var = this.c0;
        r1c.X(textView, i, n83Var);
        TextView textView2 = new TextView(getContext());
        cdf.a(textView2);
        textView2.setText(wi6.M0(2131754215, null));
        int i2 = p0c.Bi;
        r1c.X(textView2, i2, n83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = p0c.xi;
        int u0 = p0c.u0(i3, n83Var);
        int p = fp2.p(p0c.u0(i2, n83Var), 30);
        tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
        n1c M2 = r1c.M(i3);
        n1c g = r1c.g(i2, 30);
        textView2.setBackground(h0);
        r1c.j(textView2, h0, M2, g, n83Var);
        textView2.setOnClickListener(new df8(this, (byte) 6));
        linearLayout.addView(textView, o6f.o(-1, -2));
        linearLayout.addView(textView2, o6f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, o6f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = wi6.M0(u0() ? 2131751520 : 2131751443, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(u0() ? 2131751521 : 2131751444, null);
        alertDialog$Builder.j(wi6.M0(2131751554, null), new af8(this, b));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new ze8((byte) 2));
        ((hob) this.r1).h(deVar);
        deVar.i();
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.H();
        this.H0.H();
        this.G0.H();
        this.M2.H();
        this.O2.H();
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                xw7.f(this.d2).b(this, xw7.V);
                xw7.f(this.d2).b(this, xw7.H2);
                xw7.f(this.d2).b(this, xw7.D5);
                xw7.f(this.d2).b(this, xw7.s3);
                xw7.f(this.d2).b(this, xw7.F5);
                xw7.f(this.d2).b(this, xw7.L5);
                xw7.f(this.d2).b(this, xw7.e3);
                xw7.f(this.d2).b(this, xw7.o3);
                xw7.f(this.d2).b(this, xw7.E);
                xw7.e().b(this, xw7.q4);
                return;
            }
            ((qe9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.J();
        this.H0.J();
        this.G0.J();
        this.M2.J();
        this.O2.J();
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.i1();
        }
        qm qmVar = this.P2;
        if (qmVar != null) {
            qmVar.o(this);
            this.P2 = null;
        }
        sm smVar = this.N2;
        if (smVar != null) {
            smVar.d(this);
            this.N2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                xw7.f(this.d2).n(this, xw7.V);
                xw7.f(this.d2).n(this, xw7.H2);
                xw7.f(this.d2).n(this, xw7.D5);
                xw7.f(this.d2).n(this, xw7.s3);
                xw7.f(this.d2).n(this, xw7.F5);
                xw7.f(this.d2).n(this, xw7.L5);
                xw7.f(this.d2).n(this, xw7.e3);
                xw7.f(this.d2).n(this, xw7.o3);
                xw7.f(this.d2).n(this, xw7.E);
                xw7.e().n(this, xw7.q4);
                return;
            }
            ((qe9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Y0.d.setBounds(0, 0, getMeasuredWidth(), bm.M(72.0f));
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
        hf9 hf9Var;
        rf8 rf8Var;
        qob qobVar = this.k0;
        if (qobVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = bm.m;
        }
        byte b = 0;
        if (this.l1 && this.A2 == null) {
            this.Z1 = ((hob) this.r1).d.q0;
        } else {
            this.Z1 = 0;
        }
        int size = qobVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Z1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Z1 < bm.M(20.0f)) {
            this.Z1 = 0;
        }
        int i3 = this.Z1;
        hf9 hf9Var2 = this.S2;
        if (hf9Var2 == null || hf9Var2.getReactionsWindow() == null || this.S2.getReactionsWindow().r) {
            pf8 pf8Var = this.C1;
            if (pf8Var != null && (pf8Var.U0() || this.C1.Z3)) {
                int measuredHeight = this.C1.getEmojiView().getMeasuredHeight();
                pf8 pf8Var2 = this.C1;
                if (measuredHeight == 0) {
                    i3 = pf8Var2.getEmojiPadding();
                } else if (pf8Var2.o4) {
                    pf8Var2.R();
                    i3 = this.C1.getStickersExpandedHeight();
                } else {
                    i3 = pf8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.S2.getReactionsWindow().c.animate().translationY(-this.Z1).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.W1;
        int i4 = this.P1;
        sg8 sg8Var = this.P0;
        byte b2 = 1;
        if (i4 != i3) {
            this.W1 = false;
            ug8 ug8Var = this.p1;
            if (i3 <= 0 || !this.l1) {
                f = 8.0f;
                pf8 pf8Var3 = this.C1;
                if (pf8Var3 != null) {
                    qob.N(this.c1, ug8Var.a, pf8Var3.getEditText());
                }
            } else {
                this.W1 = true;
                this.J2 = false;
                this.U1 = i3;
                if (this.G1 == null) {
                    f = 8.0f;
                    hf9 hf9Var3 = new hf9(1, this.d2, new uv0(this.c0, (byte) 6), getContext(), LaunchActivity.R());
                    this.G1 = hf9Var3;
                    hf9Var3.setHint(wi6.M0(this.f1 ? 2131744144 : 2131743981, null));
                    hf9 hf9Var4 = this.G1;
                    hf9Var4.O0 = true;
                    addView(hf9Var4, this.j0, o6f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.G1.setDelegate(new zf8(this));
                    this.G1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.G1.setFragment(LaunchActivity.R());
                this.G1.setHint(wi6.M0(this.f1 ? 2131744144 : 2131743981, null));
                rf9 rf9Var = rf9.B;
                if (rf9Var != null) {
                    rf9Var.l = true;
                }
                rf9 rf9Var2 = rf9.C;
                if (rf9Var2 != null) {
                    rf9Var2.l = true;
                }
            }
            pf8 pf8Var4 = this.C1;
            if (pf8Var4 != null) {
                pf8Var4.b2(ug8Var.f && !p0(true) && this.W1, true);
            }
            if (this.W1 && (rf8Var = this.E2) != null) {
                rf8Var.setVisibility(0);
            }
            if (!this.W1 && (hf9Var = this.G1) != null) {
                hf9Var.k();
            }
            sg8Var.setEnabled(!this.W1);
            if (this.C1 != null) {
                bm.X3(null, !this.W1, 0.1f, true, true);
            }
            if (this.l1 && this.W1) {
                qob qobVar2 = ((hob) this.r1).d;
                if (!qobVar2.y) {
                    qobVar2.y = true;
                    qobVar2.U();
                }
            }
            this.P1 = i3;
            ValueAnimator valueAnimator = this.Q1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.o2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i2, i3);
            this.Q1 = ofFloat;
            ofFloat.addUpdateListener(new gf8(this, b));
            this.Q1.addListener(new nf8(this, b2));
            boolean z3 = this.W1;
            ValueAnimator valueAnimator2 = this.Q1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.Q1.setInterpolator(kb.w);
                qobVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.Q1.setInterpolator(a73.h);
            }
            this.Q1.start();
            boolean z4 = this.W1;
            if (z4 != z2) {
                if (z4) {
                    eq eqVar = this.q1;
                    Canvas canvas = (Canvas) eqVar.b;
                    Bitmap bitmap = (Bitmap) eqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (bm.B(bm.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(fp2.p(-1, xw7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (ug8Var.f) {
                        in5 in5Var = this.E1;
                        if (in5Var != null) {
                            if (!in5Var.W) {
                                removeView(in5Var);
                            }
                        }
                        if (!p0(true) && pk7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            pk7.e1().edit().putInt("taptostoryhighlighthint", pk7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            in5 in5Var2 = new in5(getContext(), 3);
                            this.E1 = in5Var2;
                            in5Var2.u(wi6.M0(2131748482, null));
                            this.E1.setPadding(bm.M(f), 0, bm.M(f), 0);
                            in5 in5Var3 = this.E1;
                            in5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            in5Var3.r0 = new b08(this, in5Var2, (byte) 23);
                            addView(in5Var3, o6f.e(-1, 100, 87));
                            this.E1.x();
                            d1();
                        }
                    }
                } else {
                    pf8 pf8Var5 = this.C1;
                    if (pf8Var5 != null) {
                        pf8Var5.getEditField().clearFocus();
                    }
                    in5 in5Var4 = this.E1;
                    if (in5Var4 != null) {
                        in5Var4.f(true);
                    }
                }
                this.V1 = true;
            } else {
                this.V1 = false;
            }
        } else {
            f = 8.0f;
        }
        pf8 pf8Var6 = this.C1;
        if (pf8Var6 != null && pf8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.C1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        cg8 cg8Var = this.D0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) cg8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > bm.M(64.0f);
        this.Y1 = z5;
        int M2 = (size - ((z5 ? bm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.Y1) {
            this.l2 = (((-M2) + size) - size2) - bm.M(64.0f);
        } else {
            this.l2 = ((-M2) + size) - size2;
        }
        if (this.Y1 != this.X1) {
            cg8Var.setLayoutParams(layoutParams2);
        }
        xf8 xf8Var = this.x1;
        if (xf8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) xf8Var.getLayoutParams();
            if (this.Y1) {
                layoutParams3.topMargin = bm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - bm.M(48.0f);
            }
        }
        ac acVar = this.C2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.Y1;
            ac acVar2 = this.C2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(fp2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = bm.M(12.0f) + M2 + size2;
                rVar = this.k2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = nu9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = bm.M(64.0f) + i3;
                    }
                }
                z = this.Y1;
                gg8 gg8Var = this.l0;
                LinearLayout linearLayout = this.p0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
                    int M3 = this.d1 ? bm.M(40.0f) : bm.M(56.0f);
                    ((FrameLayout.LayoutParams) gg8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.X1 != this.Y1) {
                        gg8Var.setLayoutParams((FrameLayout.LayoutParams) gg8Var.getLayoutParams());
                    }
                    gg8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = bm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) gg8Var.getLayoutParams()).bottomMargin = bm.M(f);
                    if (this.X1 != this.Y1) {
                        gg8Var.setLayoutParams((FrameLayout.LayoutParams) gg8Var.getLayoutParams());
                    }
                    gg8Var.u0 = bm.M(f);
                }
                this.w2 = true;
                M = bm.M(48.0f);
                if (this.d0.getVisibility() == 0) {
                    M += bm.M(60.0f);
                }
                if (this.W.getVisibility() == 0) {
                    M += bm.M(40.0f);
                }
                og0 og0Var = sg8Var.b;
                TextView[] textViewArr = sg8Var.c;
                layoutParams = (FrameLayout.LayoutParams) og0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    sg8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.X1 = this.Y1;
            }
            acVar2.setTextColor(fp2.p(-1, xw7.U2));
            layoutParams4.topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
        }
        c = 0;
        rVar = this.k2;
        if (rVar != null) {
        }
        z = this.Y1;
        gg8 gg8Var2 = this.l0;
        LinearLayout linearLayout2 = this.p0;
        if (z) {
        }
        this.w2 = true;
        M = bm.M(48.0f);
        if (this.d0.getVisibility() == 0) {
        }
        if (this.W.getVisibility() == 0) {
        }
        og0 og0Var2 = sg8Var.b;
        TextView[] textViewArr2 = sg8Var.c;
        layoutParams = (FrameLayout.LayoutParams) og0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.X1 = this.Y1;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.R1 = -1.0f;
        this.w2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        eh6 eh6Var;
        TLRPC.Peer l;
        long e = znc.h(this.d2).e();
        long j = this.c1;
        qob qobVar = this.k0;
        if (j >= 0) {
            if (qobVar == null || (eh6Var = qobVar.B0) == null || !eh6Var.o()) {
                return false;
            }
            return !z || (l = qobVar.B0.l()) == null || this.c1 == qi3.n(l) || qi3.n(l) == e || this.c1 == e;
        }
        eh6 eh6Var2 = qobVar.B0;
        if (eh6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = eh6Var2.l();
        TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
        if (qobVar.B0.o() || bf2.w(14, M0)) {
            return l2 == null || this.c1 == qi3.n(l2) || qi3.n(l2) == znc.h(this.d2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.n2;
        if (((gy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    bm.A0((SurfaceView) k40Var.d, createBitmap);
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
        cg8 cg8Var = this.D0;
        canvas.scale(i / cg8Var.getMeasuredWidth(), i2 / cg8Var.getMeasuredHeight());
        this.F0.g(canvas);
        canvas.restore();
    }

    public final void r0(zlb zlbVar, TL_stories.StoryItem storyItem) {
        rg8 rg8Var = this.r1;
        bmb bmbVar = new bmb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.c0);
        bmbVar.N0(zlbVar);
        ks1 ks1Var = bmbVar.h1;
        byte b = 0;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    ((vlb) view).f(false);
                }
            }
        }
        bmbVar.H0(true);
        bmbVar.J1 = new if8(this, storyItem, b);
        ((hob) rg8Var).h(bmbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.G1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        in5 in5Var;
        k40 k40Var;
        gy gyVar;
        if (viewGroup != null) {
            in5 in5Var2 = this.g0;
            if ((in5Var2 == null || !in5Var2.W) && ((in5Var = this.h0) == null || !in5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        gg8 gg8Var = this.l0;
                        if (childAt == gg8Var) {
                            Rect rect = bm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ajb ajbVar = gg8Var.b0;
                                if (ajbVar.x == 1.0f && !gg8Var.s0) {
                                    if (top > ajbVar.getTranslationY() + (gg8Var.r0.getTop() - gg8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = bm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.D0 || (k40Var = this.n2) == null || (gyVar = (gy) k40Var.e) == null || !s0(gyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ag8 ag8Var = this.K0;
                            if (childAt == ag8Var && ag8Var.b == null && (f < bm.M(60.0f) || f > viewGroup.getMeasuredWidth() - bm.M(60.0f))) {
                                Matrix matrix = ag8Var.e;
                                float[] fArr = ag8Var.f;
                                for (int i2 = 0; i2 < ag8Var.getChildCount(); i2++) {
                                    View childAt2 = ag8Var.getChildAt(i2);
                                    if (childAt2 != ag8Var.d && (childAt2 instanceof fmb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                kf8 kf8Var = this.m0;
                                if (childAt == kf8Var) {
                                    f1c f1cVar = kf8Var.f;
                                    cv cvVar = kf8Var.c;
                                    f1c f1cVar2 = kf8Var.f;
                                    f1cVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - kf8Var.getX()) - f1cVar2.getX()), (int) ((f2 - kf8Var.getY()) - f1cVar2.getY()))) {
                                        if (kf8Var.g0) {
                                            continue;
                                        } else if (!this.W1) {
                                            if (f2 <= kf8Var.r() + kf8Var.getY() && cvVar.H(f, (f2 - kf8Var.getY()) - cvVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.W1) {
                                        if (childAt == this.C1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            pf8 pf8Var = this.C1;
                                            if (pf8Var != null && childAt == pf8Var.getRecordCircle()) {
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
        this.d2 = i;
        this.t1 = pk7.u1(i).g0;
        this.L0.b = i;
        hf9 hf9Var = this.G1;
        if (hf9Var != null) {
            hf9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        hf9 hf9Var2 = this.S2;
        if (hf9Var2 != null) {
            hf9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(rg8 rg8Var) {
        this.r1 = rg8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.G2 != z) {
            this.G2 = z;
            if (z) {
                this.F0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.l1) {
            this.m2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.C0 != z) {
            this.C0 = z;
            this.D0.invalidate();
            if (this.l1 && this.k0.a && Build.VERSION.SDK_INT < 33) {
                ke7 ke7Var = this.w3;
                if (z) {
                    bm.r(ke7Var);
                    bm.h3(ke7Var, 250L);
                } else {
                    bm.r(ke7Var);
                    qob qobVar = ((hob) this.r1).d;
                    qobVar.l1 = true;
                    qobVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.s1 != z) {
            this.s1 = z;
            hm hmVar = this.F0;
            if (z) {
                hmVar.v0();
                hmVar.u0 = false;
            } else {
                hmVar.u0(false);
                hmVar.u0 = true;
            }
            this.y0 = 0L;
            this.D0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        cg8 cg8Var = this.D0;
        float x2 = view.getX() + cg8Var.getX() + x;
        float y = view.getY() + cg8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        rhb rhbVar;
        qob qobVar = this.k0;
        return (qobVar == null || (rhbVar = qobVar.O0) == null || rhbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User Z1;
        return u0() && (Z1 = pk7.u1(this.d2).Z1(Long.valueOf(this.k0.O0.d))) != null && Z1.bot && Z1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-bm.M(8.0f)) * this.E3;
        sg8 sg8Var = this.P0;
        sg8Var.setTranslationY(f);
        sg8Var.setAlpha(1.0f - this.E3);
        float f2 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView = this.U;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.E3);
        float f3 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView2 = this.V;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.E3);
        float f4 = (-bm.M(8.0f)) * this.E3;
        b6 b6Var = this.W;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.E3) * this.F2);
        xf8 xf8Var = this.x1;
        if (xf8Var != null) {
            xf8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        cmb cmbVar = this.d0;
        if (cmbVar != null) {
            cmbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            cmbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        rg8 rg8Var = this.r1;
        float f5 = rg8Var == null ? 0.0f : ((hob) rg8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        xf8 xf8Var2 = this.e0;
        if (xf8Var2 != null) {
            xf8Var2.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        xf8 xf8Var3 = this.q0;
        if (xf8Var3 != null) {
            xf8Var3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(vf9 vf9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && vf9Var == null) {
            V();
            this.t1.i0(this.c1, ug8Var.a, null);
        } else if (vf9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = rf9.a();
                gu5 b = gu5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, ug8Var.a, vf9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, ug8Var.a, vf9Var);
        }
        TL_stories.StoryItem storyItem2 = ug8Var.a;
        xf8 xf8Var = this.e0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.f0.setReaction(null);
            xf8Var.setContentDescription(wi6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.f0.setReaction(vf9.d(reaction));
            xf8Var.setContentDescription(wi6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.e1 && z2) {
            TL_stories.StoryItem storyItem3 = ug8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = ug8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = ug8Var.a;
        yf9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        eh6 eh6Var;
        if (this.o3 == null) {
            qob qobVar = this.k0;
            if (qobVar != null && (eh6Var = qobVar.B0) != null) {
                if (eh6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers N1 = pk7.u1(this.d2).N1(this.c1, true);
            this.o3 = N1;
            pf8 pf8Var = this.C1;
            if (pf8Var == null || N1 == null) {
                return;
            }
            pf8Var.G2(true);
        }
    }
}
