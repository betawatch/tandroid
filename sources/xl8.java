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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class xl8 extends l4b implements r18 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public zk8 A1;
    public qr5 A2;
    public final hn A3;
    public long B0;
    public sq2 B1;
    public final qt8 B2;
    public final hn B3;
    public boolean C0;
    public da8 C1;
    public boolean C2;
    public final hn C3;
    public boolean D0;
    public ea8 D1;
    public xk8 D2;
    public float D3;
    public boolean E0;
    public hw7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public rk8 F1;
    public ac F2;
    public boolean F3;
    public final el8 G0;
    public e22 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public pr5 H1;
    public tk8 H2;
    public float H3;
    public final im I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public hk9 J1;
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
    public final cl8 N0;
    public bqb N1;
    public boolean N2;
    public final q14 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public aka P0;
    public final hn0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final hn0 Q1;
    public tm Q2;
    public final ld0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ul8 S0;
    public int S1;
    public rm S2;
    public final cqb T0;
    public ValueAnimator T1;
    public boolean T2;
    public i6g U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public hk9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public sl8 X0;
    public int X1;
    public float X2;
    public TL_stories.PeerStories Y0;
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
    public final vl8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final a3a c1;
    public int c2;
    public int c3;
    public final ei9 d0;
    public ArrayList d1;
    public final int d2;
    public dk8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final y93 f0;
    public long f1;
    public v12 f2;
    public boolean f3;
    public final vrb g0;
    public boolean g1;
    public int g2;
    public p97 g3;
    public final zk8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public znb i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public pr5 j0;
    public boolean j1;
    public ea1 j2;
    public final jn0 j3;
    public pr5 k0;
    public boolean k1;
    public boolean k2;
    public final ca5 k3;
    public pr5 l0;
    public long l1;
    public float l2;
    public final an0 l3;
    public int m0;
    public final float m1;
    public f61 m2;
    public TL_stories.TL_premium_boostsStatus m3;
    public final kub n0;
    public int n1;
    public s n2;
    public cj1 n3;
    public final il8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final mk8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final u40 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final ro r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final wl8 s1;
    public final hn s2;
    public final dk8 s3;
    public final zk8 t0;
    public final fq t1;
    public final hn t2;
    public int t3;
    public jo u0;
    public tl8 u1;
    public float u2;
    public final dk8 u3;
    public jo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public hn w0;
    public vnb w1;
    public boolean w2;
    public final ArrayList w3;
    public hn x0;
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
    public final zi7 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public xl8(Context context, final kub kubVar, vl8 vl8Var, y93 y93Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        wl8 wl8Var = new wl8(this);
        this.s1 = wl8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new hn(this);
        this.t2 = new hn(this);
        qt8 qt8Var = new qt8();
        this.B2 = qt8Var;
        this.I2 = 1.0f;
        this.s3 = new dk8(this, (byte) 0);
        this.u3 = new dk8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new zi7(this, (byte) 7);
        this.A3 = new hn(this);
        this.B3 = new hn(this);
        this.C3 = new hn(this);
        this.E3 = new Path();
        qt8Var.E = new kn4(this);
        u40 u40Var = new u40();
        u40Var.g = new ArrayList();
        this.q2 = u40Var;
        this.r2 = new ro((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        im imVar = new im(this, (byte) 5);
        this.I0 = imVar;
        imVar.E0 = false;
        imVar.C1 = true;
        imVar.y = true;
        imVar.R(0);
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
        imVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new ld0((f6c) null);
        this.n0 = kubVar;
        this.b1 = vl8Var;
        this.t1 = vl8Var.g;
        this.w1 = ep7.s1(ztc.w0).O1();
        vl8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = y93Var;
        setClipChildren(false);
        cl8 cl8Var = new cl8(this, context, this.G0, y93Var, kubVar);
        this.N0 = cl8Var;
        an0 an0Var = new an0(0.8f, j6c.De, y93Var);
        this.l3 = an0Var;
        y95 y95Var = new y95();
        y95Var.a(lq2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !hwa.e()) {
            this.k3 = null;
        } else {
            ca5 ca5Var = new ca5(y95Var);
            this.k3 = ca5Var;
            ca5Var.k(cm.M(8.0f));
            y95Var = ca5Var;
        }
        s3d s3dVar = new s3d(this);
        jn0 jn0Var = new jn0(y95Var, y95Var, y95Var);
        jn0Var.h = s3dVar;
        jn0Var.i = this;
        this.j3 = jn0Var;
        this.P1 = jn0Var.c(this, an0Var, false);
        hn0 c = jn0Var.c(this, an0Var, false);
        this.Q1 = c;
        c.v(cm.M(32.0f));
        el8 el8Var = new el8(this, context, vl8Var, kubVar);
        this.G0 = el8Var;
        el8Var.setClipChildren(false);
        this.O0 = new q14(this.g2, el8Var);
        el8Var.addView(cl8Var, zdf.c(-1.0f, -1));
        il8 il8Var = new il8(this, getContext(), kubVar.H, kubVar, y93Var);
        this.o0 = il8Var;
        il8Var.e0.setOnClickListener(new ek8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(vl8Var.m);
        int M = cm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new ek8(this, (byte) 2));
        imageView.setContentDescription(on6.M0(2131745057, null));
        nkf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(vl8Var.n);
        imageView2.setPadding(M, M, M, M);
        zk8 zk8Var = new zk8(this, getContext(), (byte) 1);
        this.t0 = zk8Var;
        jo joVar = this.v0;
        if (joVar != null) {
            joVar.setCallback(zk8Var);
        }
        zk8Var.setWillNotDraw(false);
        zk8Var.setOnClickListener(new ek8(this, (byte) 3));
        zk8 zk8Var2 = new zk8(this, getContext(), (byte) 2);
        this.h0 = zk8Var2;
        jo joVar2 = this.u0;
        if (joVar2 != null) {
            joVar2.setCallback(zk8Var2);
        }
        zk8Var2.setWillNotDraw(false);
        zk8Var2.setOnClickListener(new ek8(this, (byte) 4));
        zk8Var2.setOnLongClickListener(new u0(this, kubVar, (byte) 6));
        znb znbVar = new znb(context, vl8Var);
        this.i0 = znbVar;
        znbVar.setPadding(M, M, M, M);
        zk8Var2.addView(this.i0, zdf.e(40, 40, 3));
        zk8Var.addView(imageView2, zdf.e(40, 40, 3));
        nkf.b(zk8Var2, 0.3f, 5.0f);
        nkf.b(zk8Var, 0.3f, 5.0f);
        final byte b = 1;
        imVar.C1 = true;
        imVar.o0(el8Var);
        a3a a3aVar = new a3a(10);
        this.c1 = a3aVar;
        el8Var.setOutlineProvider(a3aVar);
        el8Var.setClipToOutline(true);
        addView(el8Var);
        ul8 ul8Var = new ul8(context, wl8Var);
        this.S0 = ul8Var;
        ul8Var.setOnClickListener(new View.OnClickListener(this) { // from class: fk8
            public final /* synthetic */ xl8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                kub kubVar2 = kubVar;
                xl8 xl8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!xl8Var.s1.h()) {
                            xl8Var.R0(true);
                            break;
                        } else {
                            kubVar2.T();
                            if (!kub.G1) {
                                ep7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            xl8Var.c0.setContentDescription(on6.M0(!kub.G1 ? 2131747989 : 2131743371, null));
                            break;
                        }
                    default:
                        long j = ztc.h(xl8Var.g2).n;
                        long j2 = xl8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                kubVar2.L(zw1.ka(j2));
                                break;
                            } else {
                                kubVar2.L(ProfileActivity.i3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = le9.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", xl8Var.f1);
                            kubVar2.L(new uy6(j3, null));
                            break;
                        }
                }
            }
        });
        el8Var.addView(ul8Var, zdf.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, zdf.r(40, 40, 5));
        linearLayout.addView(zk8Var, zdf.r(40, 40, 5));
        linearLayout.addView(zk8Var2, zdf.r(40, 40, 5));
        addView(linearLayout, zdf.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(vl8Var.q);
        imageView3.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        imageView3.setBackground(j6c.c0(-1, 1, -1));
        imageView3.setContentDescription(on6.M0(2131754834, null));
        el8Var.addView(imageView3, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(vl8Var.r);
        imageView4.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        imageView4.setBackground(j6c.c0(-1, 1, -1));
        imageView4.setContentDescription(on6.M0(2131754803, null));
        el8Var.addView(imageView4, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new k67(kubVar, (byte) 13));
        imageView3.setOnClickListener(new ii(this, y93Var, kubVar, context, vl8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.c0 = b6Var;
        el8Var.addView(b6Var, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ei9 ei9Var = new ei9(context);
        this.d0 = ei9Var;
        ei9Var.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        b6Var.addView(ei9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        imageView5.setImageDrawable(vl8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        vrb vrbVar = new vrb(context);
        this.g0 = vrbVar;
        vrbVar.setOnClickListener(new ek8(this, (byte) 0));
        el8Var.addView(vrbVar, zdf.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: fk8
            public final /* synthetic */ xl8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                kub kubVar2 = kubVar;
                xl8 xl8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!xl8Var.s1.h()) {
                            xl8Var.R0(true);
                            break;
                        } else {
                            kubVar2.T();
                            if (!kub.G1) {
                                ep7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            xl8Var.c0.setContentDescription(on6.M0(!kub.G1 ? 2131747989 : 2131743371, null));
                            break;
                        }
                    default:
                        long j = ztc.h(xl8Var.g2).n;
                        long j2 = xl8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                kubVar2.L(zw1.ka(j2));
                                break;
                            } else {
                                kubVar2.L(ProfileActivity.i3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = le9.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", xl8Var.f1);
                            kubVar2.L(new uy6(j3, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new cqb(this, vl8Var);
        el8Var.addView(il8Var, zdf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        mk8 mk8Var = new mk8(this, context, kubVar, kubVar.w, view, frameLayout, kubVar);
        this.p0 = mk8Var;
        el8Var.addView(view, zdf.e(-1, v18.d3, 87));
        el8Var.addView(mk8Var, zdf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        el8Var.addView(frameLayout, zdf.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = cm.M(20.0f);
        int o = lq2.o(-1, 100);
        b6Var.setBackground(j6c.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = cm.M(20.0f);
        int o2 = lq2.o(-1, 100);
        imageView3.setBackground(j6c.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = cm.M(20.0f);
        int o3 = lq2.o(-1, 100);
        imageView4.setBackground(j6c.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = cm.M(20.0f);
        int o4 = lq2.o(-1, 100);
        imageView.setBackground(j6c.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = cm.M(20.0f);
        int o5 = lq2.o(-1, 100);
        zk8Var2.setBackground(j6c.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = cm.M(20.0f);
        int o6 = lq2.o(-1, 100);
        zk8Var.setBackground(j6c.g0(M7, M7, M7, M7, 0, o6, o6));
        t4c t4cVar = il8Var.c0;
        View m = t4cVar.m(context);
        cm.E2(m);
        addView(m);
        t4cVar.D = new vt1(this, (byte) 2);
        t4cVar.Q(this);
    }

    public static void K0(unb unbVar, ImageReceiver imageReceiver, String str) {
        if (unbVar.s) {
            imageReceiver.X(null, null, qy5.g(unbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(qy5.g(unbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        bla blaVar = this.n0.x;
        return (1.0f - (blaVar == null ? 0.0f : blaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        kub kubVar;
        if (!this.s1.f || (kubVar = this.n0) == null || kubVar.E0 == null || p0(true)) {
            return 0L;
        }
        return kubVar.E0.m();
    }

    public final boolean A0() {
        rk8 rk8Var = this.F1;
        if (rk8Var == null) {
            return false;
        }
        boolean z = rk8Var.r3;
        if (z) {
            rk8Var.j2();
        }
        cm.g3(new dk8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        lk8 lk8Var;
        jz0 jz0Var;
        int i;
        ep7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = ztc.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = gl3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = gl3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        lk8 lk8Var2 = new lk8(this, (byte) 0);
        y93 y93Var = new y93();
        jz0 jz0Var2 = new jz0(1, (f6c) y93Var, context, false);
        jz0Var2.D();
        jz0Var2.x0 = false;
        LinearLayout k = le9.k(context, 1);
        jz0Var2.Q = k;
        int[] iArr = ep7.s1(i2).Z3;
        CharSequence j0 = ug7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            lk8Var = lk8Var2;
            jz0Var = jz0Var2;
            i = ((cn[]) spannable.getSpans(0, j0.length(), cn.class)).length + ((j14[]) spannable.getSpans(0, j0.length(), j14.class)).length;
        } else {
            j = j2;
            lk8Var = lk8Var2;
            jz0Var = jz0Var2;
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
        View f71Var = new f71(null, context, true);
        ml6 ml6Var = new ml6();
        ml6Var.c = e;
        ml6Var.f = textWithEntities;
        ml6Var.g = jArr[0];
        hl6 hl6Var = new hl6(i2, context, true);
        LinearLayout k2 = le9.k(context, 0);
        ld ldVar = new ld(context, on6.M0(2131748496, null), y93Var);
        k2.addView(ldVar, zdf.q(-1, -1, 1.0f, v18.w1, 0, 0, 5, 0));
        ld ldVar2 = new ld(context, on6.M0(2131748497, null), y93Var);
        k2.addView(ldVar2, zdf.q(-1, -1, 1.0f, v18.w1, 5, 0, 5, 0));
        ld ldVar3 = new ld(context, on6.M0(2131748498, null), y93Var);
        k2.addView(ldVar3, zdf.q(-1, -1, 1.0f, v18.w1, 5, 0, 0, 0));
        hr5 hr5Var = new hr5(context, y93Var, r6);
        lk8 lk8Var3 = lk8Var;
        yvc[] yvcVarArr = {new gr5(jArr, f71Var, new mq2[1], ml6Var, hl6Var, i2, ldVar, ldVar2, ldVar3, hr5Var, new boolean[]{true}, (byte) 0)};
        hl6Var.set(ml6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ep7.s1(i2).q4.V2.f();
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
        if (arrayList.isEmpty() || ((Integer) y40.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        hr5Var.i0 = iArr5;
        hr5Var.setValue((int) jArr[0]);
        k.addView(hr5Var, zdf.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        yvcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        k.addView(k2, zdf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = j6c.d5;
        TextView b = ymf.b(context, 20.0f, i10, true, y93Var);
        le9.q(b, 17, null, 2131748493);
        k.addView(b, zdf.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = ymf.b(context, 14.0f, i10, false, y93Var);
        b2.setGravity(17);
        le9.r(null, null, 2131748494, new Object[]{r}, b2);
        k.addView(b2, zdf.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        k.addView(hl6Var, zdf.t(-2, -2, 17, 42, 22, 42, 20));
        k.addView(f71Var, zdf.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        jz0Var.show();
        f71Var.setOnClickListener(new i65(lk8Var3, jArr, jz0Var, (byte) 4));
    }

    public final void C0() {
        wl8 wl8Var = this.s1;
        if (wl8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = wl8Var.a.id;
        tL_stories_exportStoryLink.peer = ep7.s1(this.g2).j1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tL_stories_exportStoryLink, new yk8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        f61 f61Var = this.m2;
        f61Var.d1 = this.f1;
        f61Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((bub) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ep7.s1(this.g2).S0(this.f1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.n0.L(new zw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((x6a) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((q6a) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        wl6 wl6Var;
        zt8 zt8Var;
        zt8 zt8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        wl8 wl8Var = this.s1;
        if (!wl8Var.f) {
            if (!wl8Var.e) {
                pj4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((bub) this.u1).c(null, null, 0L, this.q2);
                u40 u40Var = this.q2;
                u40Var.e = null;
                u40Var.a = false;
                return;
            }
            if (wl8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = vnb.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = kj4.H(this.g2).G(this.s1.a);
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
                            sb.append(URLEncoder.encode(kj4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + kj4.s(null, document2) + sb.toString());
                            pj4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (ug7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((bub) this.u1).c(document, uri, j, this.q2);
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
                pj4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                pj4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((bub) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        tl8 tl8Var = this.u1;
        TL_stories.StoryItem storyItem3 = wl8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        u40 u40Var2 = this.q2;
        bub bubVar = (bub) tl8Var;
        bubVar.i(true, true);
        wl6 wl6Var2 = bubVar.d.E0;
        if (wl6Var2 == null || wl6Var2.b != j2 || !wl6Var2.i(inputGroupCall)) {
            xl6 xl6Var = bubVar.d.H0;
            if (xl6Var != null) {
                xl6Var.e(j2, null);
                xl6 xl6Var2 = bubVar.d.H0;
                xl6Var2.getClass();
                l5c l5cVar = xl6Var2.c;
                if (l5cVar != null) {
                    l5cVar.a();
                }
                dm6 dm6Var = xl6Var2.e;
                if (dm6Var != null) {
                    if (dm6Var.d != 0 || dm6Var.e != 0) {
                        dm6Var.e = 0;
                        dm6Var.d = 0;
                        dm6Var.requestLayout();
                    }
                    ea1 ea1Var = xl6Var2.f;
                    ea1Var.c = null;
                    ea1Var.invalidate();
                }
                xl6Var2.y = false;
                xl6Var2.f(false, false);
            }
            am6 am6Var = am6.H;
            if (am6Var == null || am6Var.b == null || (zt8Var2 = am6Var.a) == null || !zt8Var2.g() || !am6Var.b.i(inputGroupCall)) {
                wl6Var = null;
            } else {
                wl6Var = am6Var.b;
                if (am6Var.a != null) {
                    xt8 xt8Var = am6Var.e;
                    am6Var.e = null;
                    zl6 zl6Var = am6Var.d;
                    if (zl6Var != null) {
                        zl6Var.a = null;
                    }
                    cm6 cm6Var = am6Var.f;
                    am6Var.f = null;
                    am6Var.a.a(new cd5(xt8Var, cm6Var, (byte) 10));
                }
            }
            kub kubVar = bubVar.d;
            wl6 wl6Var3 = kubVar.E0;
            if (wl6Var3 != null && wl6Var3 != wl6Var) {
                if (wl6Var3.n || am6.b(wl6Var3)) {
                    if (wl6Var == null) {
                        kub kubVar2 = bubVar.d;
                        xl6 xl6Var3 = kubVar2.H0;
                        wl6 wl6Var4 = kubVar2.E0;
                        if (wl6Var4 instanceof x6a) {
                            dm6 dm6Var2 = xl6Var3.e;
                            if (dm6Var2 != null) {
                            }
                        } else if (wl6Var4 instanceof q6a) {
                            l5c l5cVar2 = xl6Var3.c;
                            if (l5cVar2 == null) {
                                l5cVar2 = null;
                            }
                            if (l5cVar2 != null) {
                            }
                        } else {
                            xl6Var3.getClass();
                        }
                    }
                    bubVar.d.E0.d();
                } else {
                    bubVar.d.E0.h();
                }
                kubVar = bubVar.d;
                kubVar.E0 = null;
            }
            if (wl6Var != null) {
                kubVar.E0 = wl6Var;
            }
            am6 am6Var2 = am6.H;
            if (am6Var2 != null && (zt8Var = am6Var2.a) != null && zt8Var.g()) {
                am6Var2.a.b();
            }
            kub kubVar3 = bubVar.d;
            jub jubVar = kubVar3.D0;
            if (jubVar != null) {
                jubVar.release(null);
                kubVar3 = bubVar.d;
                kubVar3.D0 = null;
            }
            u40 u40Var3 = kubVar3.J0;
            if (u40Var3 != null) {
                u40Var3.c = null;
                u40Var3.b = null;
                u40Var3.a = false;
                u40Var3.e = null;
                u40Var3.f = null;
                u40Var3.d = null;
                u40Var3.m();
                kubVar3 = bubVar.d;
                kubVar3.J0 = null;
            }
            if (kubVar3.E0 == null) {
                wl6 wl6Var5 = wl6.Q;
                if (wl6Var5 == null || !wl6Var5.i(inputGroupCall)) {
                    kub kubVar4 = bubVar.d;
                    kubVar4.E0 = wl6.g(bubVar.c, kubVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    bubVar.d.E0 = wl6.Q;
                }
            }
            kub kubVar5 = bubVar.d;
            kubVar5.H0.a(kubVar5.E0);
            kub kubVar6 = bubVar.d;
            wl6 wl6Var6 = kubVar6.E0;
            am6 am6Var3 = am6.H;
            if (am6Var3 == null) {
                am6Var3 = new am6();
                am6.H = am6Var3;
            }
            zt8 zt8Var3 = am6Var3.a;
            if (zt8Var3 != null && zt8Var3.f()) {
                zt8 zt8Var4 = am6Var3.a;
                if (zt8Var4.c != 0) {
                    if (am6Var3.b != wl6Var6) {
                        zt8Var4.b();
                    }
                    kub kubVar7 = bubVar.d;
                    kubVar7.J0 = u40Var2;
                    u40Var2.a = false;
                    u40Var2.e = kubVar7.C0;
                    u40Var2.f = kubVar7.H0.getVideoTextureView();
                    kub kubVar8 = bubVar.d;
                    u40 u40Var4 = kubVar8.J0;
                    xl6 xl6Var4 = kubVar8.H0;
                    xl6Var4.getClass();
                    u40Var4.d = null;
                    u40Var4.b = kubVar8.E0;
                    xl6Var4.e(j2, u40Var4);
                    bubVar.d.J0.m();
                }
            }
            am6Var3.c = kubVar6;
            am6Var3.d(wl6Var6);
            zt8 zt8Var5 = am6Var3.a;
            if (zt8Var5 == null || !zt8Var5.f()) {
                am6Var3.a = vg3.c().h(am6Var3);
            }
            yl6 yl6Var = am6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.L1;
            LaunchActivity launchActivity2 = am6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(yl6Var);
                }
                am6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(yl6Var);
                }
            }
            am6Var3.a.e();
            kub kubVar72 = bubVar.d;
            kubVar72.J0 = u40Var2;
            u40Var2.a = false;
            u40Var2.e = kubVar72.C0;
            u40Var2.f = kubVar72.H0.getVideoTextureView();
            kub kubVar82 = bubVar.d;
            u40 u40Var42 = kubVar82.J0;
            xl6 xl6Var42 = kubVar82.H0;
            xl6Var42.getClass();
            u40Var42.d = null;
            u40Var42.b = kubVar82.E0;
            xl6Var42.e(j2, u40Var42);
            bubVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if ((storyItem == null && wl8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = wl8Var.f();
        boolean z = wl8Var.e;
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
        if (uri == null || (storyItem = this.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String U0 = cm.U0(parse);
                if (g31.b) {
                    if (U0 == null) {
                        String uri3 = parse.toString();
                        String o = MediaController.o(-1L, parse, "file");
                        if (o == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        U0 = o;
                        z = false;
                        if (z) {
                            noa.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            noa.S(getAccountInstance(), U0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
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
        String U02 = cm.U0(parse);
        if (g31.b) {
        }
        str2 = U02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            ei9 ei9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    kub kubVar = ((bub) this.u1).d;
                    kubVar.o1 = true;
                    kubVar.U();
                    zi7 zi7Var = this.z3;
                    cm.r(zi7Var);
                    cm.g3(zi7Var, 100L);
                }
                F0(j);
                X0();
                ei9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                wl8 wl8Var = this.s1;
                if (wl8Var.a != null) {
                    pj4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + wl8Var.a.id + " " + wl8Var.d());
                }
            } else {
                Z();
                ei9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.e(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                kub kubVar2 = ((bub) this.u1).d;
                kubVar2.L0 = false;
                kubVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                vnb vnbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                cu6 cu6Var = vnbVar.m;
                b4d b4dVar = (b4d) cu6Var.f(j2);
                if (b4dVar == null) {
                    b4dVar = new b4d(vnbVar.a, j2, vnbVar);
                    cu6Var.k(j2, b4dVar);
                }
                b4dVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            wl8 wl8Var = this.s1;
            wl8Var.b = null;
            wl8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        vnb vnbVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            vnbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = vnbVar.x(j);
        if (x == null) {
            x = vnbVar.y(j);
        } else {
            z = false;
        }
        vnbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        ul8 ul8Var = this.S0;
        if (j < 0) {
            TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-j));
            zg0 zg0Var = ul8Var.b;
            zg0 zg0Var2 = ul8Var.b;
            zg0Var.l(cm.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                zg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(v18.d4);
            pq2 pq2Var = new pq2(mutate, null);
            pq2Var.x = true;
            int M = cm.M(16.0f);
            int M2 = cm.M(16.0f);
            pq2Var.h = M;
            pq2Var.n = M2;
            zg0Var2.i(pq2Var);
            return;
        }
        if (this.g1 && !z2) {
            ul8Var.b.l(on6.M0(2131745239, null), false);
            ul8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = ep7.s1(this.g2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            ul8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(v18.d4);
            pq2 pq2Var2 = new pq2(mutate2, null);
            pq2Var2.x = true;
            int M3 = cm.M(16.0f);
            int M4 = cm.M(16.0f);
            pq2Var2.h = M3;
            pq2Var2.n = M4;
            ul8Var.b.i(pq2Var2);
        }
        if (X1 != null) {
            ul8Var.b.l(m14.m(cm.D2(gz2.p(X1)), ul8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            ul8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, aka akaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != akaVar) {
            this.P0 = akaVar;
            if (akaVar != null) {
                ImageReceiver imageReceiver = akaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    im imVar = this.I0;
                    imVar.g0 = null;
                    imVar.d1.setShader(null);
                    imVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        wl8 wl8Var = this.s1;
        if (wl8Var.a != null) {
            kub kubVar = this.n0;
            if (kubVar.f != null) {
                String b = wl8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.L1.startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                    return;
                }
                byte b2 = 1;
                xk8 xk8Var = new xk8(this, kubVar.f.getContext(), b, b, ep7.s1(this.g2).l5() && (!(this.h1 || muc.C(this.f1)) || dg2.t0(this.h1 ? ep7.s1(this.g2).M0(Long.valueOf(-this.f1)) : null)), new mw0(this.f0, (byte) 5));
                this.D2 = xk8Var;
                xk8Var.c2 = true;
                TL_stories.StoryItem storyItem = wl8Var.a;
                storyItem.dialogId = this.f1;
                xk8Var.z2 = storyItem;
                xk8Var.m2 = new kf8(this, b2);
                ((bub) this.u1).h(xk8Var);
            }
        }
    }

    public final void O0() {
        el8 el8Var = this.G0;
        y93 y93Var = this.f0;
        new d51(el8Var, y93Var).t(on6.M0(2131743355, null), y93Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = on6.M0(R.string.AppName, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        eeVar.X = on6.M0(2131746824, null);
        ((bub) this.u1).h(eeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            wl8 wl8Var = this.s1;
            if (wl8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(wl8Var.a);
                kub kubVar = ((bub) this.u1).d;
                kubVar.s1 = z;
                kubVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new pk8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new hk8(this, (byte) 1));
                ofFloat.addListener(new ok8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(i83.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            pr5 pr5Var = new pr5(getContext(), 1);
            pr5Var.p(1.0f, -56.0f);
            this.k0 = pr5Var;
            pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
            this.G0.addView(this.k0, zdf.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(on6.M0(z ? 2131744128 : 2131743978, null));
        this.k0.x();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                ig6.i1(new nw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            kub kubVar = this.n0;
            if (kubVar != null) {
                kubVar.n1 = true;
                kubVar.U();
            }
            ep7.s1(this.g2).G0().a(this.f1, new lk8(this, b));
            return;
        }
        rk8 rk8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        cm.D3(i, rk8Var, null);
        uy0.H.a();
        String r = this.f1 >= 0 ? muc.r(ep7.s1(this.g2).X1(Long.valueOf(this.f1))) : "";
        boolean N3 = ep7.s1(this.g2).N3();
        y93 y93Var = this.f0;
        el8 el8Var = this.G0;
        (N3 ? new d51(el8Var, y93Var).Q(R.raw.star_premium_2, 36, cm.V2(on6.a0(null, null, 2131743280, r))) : new d51(el8Var, y93Var).K(R.raw.star_premium_2, cm.V2(on6.a0(null, null, 2131743280, r)), on6.M0(2131743281, null), new dk8(this, (byte) 11))).j();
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
        xl8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        kub kubVar = this.n0;
        kubVar.getClass();
        if (j != 0 && storyItem != null) {
            kub.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        aub aubVar = kubVar.r0;
        if (aubVar != null && (currentPeerView = aubVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            w41 J = new d51(this.G0, this.f0).J(R.raw.forward, on6.M0(2131748165, null), on6.M0(2131743071, null), 5000, false, new dk8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ep7.s1(this.g2).r0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.g2;
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        cm.g3(new ru0(this, ep7.s1(this.g2), j, !z, str, chat), 200L);
    }

    public final void V() {
        znb znbVar = this.i0;
        znbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ql(znbVar, (byte) 1)).setDuration(150L).start();
        int M = cm.M(8.0f);
        znb znbVar2 = new znb(getContext(), this.b1);
        this.i0 = znbVar2;
        znbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, zdf.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (ep7.s1(this.g2).l5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            xk8 xk8Var = this.D2;
            if (xk8Var != null) {
                xk8Var.dismiss();
            }
            cm.g3(new dk8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new hk8(this, (byte) 2));
        this.G3.addListener(new ok8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(i83.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, rmc.C0()))) goto L413;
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
        unb unbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        hub hubVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        unb unbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        aqb aqbVar;
        aqb aqbVar2;
        kub kubVar;
        boolean z7;
        rk8 rk8Var;
        unb unbVar3;
        w41 w41Var;
        TL_stories.StoryItem storyItem5;
        unb unbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        wl6 wl6Var;
        TLRPC.MessageMedia messageMedia2;
        pr5 pr5Var;
        pr5 pr5Var2;
        onb onbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        wl8 wl8Var;
        tl8 tl8Var;
        boolean z8;
        LinearLayout linearLayout;
        rk8 rk8Var2;
        byte b3;
        rk8 rk8Var3;
        e22 e22Var;
        sq2 sq2Var;
        hw7 hw7Var;
        wl8 wl8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        unb unbVar5;
        unb unbVar6;
        pr5 pr5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        wl8 wl8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        wl6 wl6Var2;
        boolean z12;
        kub kubVar2;
        wl6 wl6Var3;
        String str;
        wl6 wl6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        unb unbVar7;
        TLRPC.MessageMedia messageMedia3;
        onb onbVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        wl8 wl8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = wl8Var4.a;
        unb unbVar8 = wl8Var4.b;
        String s = mob.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z13 = this.x1;
        boolean z14 = this.y1;
        boolean z15 = this.z1;
        kub kubVar3 = this.n0;
        if (kubVar3 == null || (onbVar2 = kubVar3.R0) == null || onbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            unbVar = (size < 0 || size >= this.a1.size()) ? null : (unb) this.a1.get(size);
        } else {
            unbVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (unb) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (unbVar != null) {
            this.y1 = false;
            boolean z16 = unbVar.M;
            this.z1 = z16;
            this.x1 = !z16;
            im imVar = this.I0;
            imVar.E0 = false;
            imVar.v1 = (short) 150;
            Bitmap bitmap = unbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (unbVar.s || unbVar.L) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                unbVar7 = unbVar;
                this.I0.X(null, null, qy5.g(unbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                unbVar7 = unbVar;
                this.I0.X(null, null, qy5.g(unbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            wl8 wl8Var5 = this.s1;
            wl8Var5.b = unbVar7;
            wl8Var5.j = null;
            wl8Var5.i = null;
            wl8Var5.a = null;
            wl8Var5.d = false;
            wl8Var5.e = wl8Var5.j();
            TL_stories.StoryItem storyItem14 = wl8Var5.a;
            wl8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, rqb.a(unbVar7.c), this.O0);
            this.y2 = false;
            this.x2 = false;
            this.w2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.x1 = false;
            this.y1 = false;
            this.z1 = false;
            if (storyItem13 == null) {
                kub kubVar4 = this.n0;
                if (kubVar4 != null) {
                    kubVar4.o(true);
                    return;
                }
                return;
            }
            unb s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                im imVar2 = this.I0;
                imVar2.E0 = false;
                imVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    unbVar2 = s2;
                    imVar2.Y(null, null, qy5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    unbVar2 = s2;
                    imVar2.Y(null, null, qy5.g(str2), s, null, 0L, null, null, 0);
                }
                wl8 wl8Var6 = this.s1;
                wl8Var6.b = unbVar2;
                wl8Var6.j = null;
                wl8Var6.i = null;
                wl8Var6.a = null;
                wl8Var6.d = false;
                wl8Var6.e = wl8Var6.j();
                TL_stories.StoryItem storyItem15 = wl8Var6.a;
                wl8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, rqb.a(unbVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && ug7.P4(messageMedia4.getDocument());
                storyItem13.dialogId = this.f1;
                im imVar3 = this.I0;
                imVar3.E0 = z3;
                imVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    ep7.s1(this.g2).O1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? py5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (py5.z().F(qy5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.X(null, null, qy5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.X(null, null, qy5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? py5.i(photo.sizes) : null;
                            im imVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                imVar4.Y(qy5.g(str4), s, qy5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                imVar4.Y(qy5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        kub kubVar5 = this.n0;
                        Drawable s3 = ((kubVar5.R0 != null || kubVar5.Q0) && (hubVar = kubVar5.w0) != null && (imageReceiver = hubVar.c) != null && hubVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = kj4.v(1000, messageMedia7.getDocument().thumbs);
                            if (s3 == null) {
                                s3 = py5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.I0.X(null, null, qy5.b(vnb.B(this.g2, storyItem13)), s.concat("_pframe"), qy5.c(v, storyItem13.media.getDocument()), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = py5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = kj4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                kj4.v(800, photo2.sizes);
                                im imVar5 = this.I0;
                                qy5 i10 = qy5.i(v2, photo2);
                                z6 = z5;
                                imVar5.X(null, null, i10, s, null, null, s3, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.f1;
                this.N0.c(z ? null : storyItem13, this.O0);
                this.s1.k(storyItem13);
                boolean z19 = (this.G2 || (storyItem3 = this.s1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.y2 = z19;
                this.w2 = z19;
                if (z19) {
                    z19 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.s1.a;
                    z19 = storyItem16.pinned || !mob.w(this.g2, storyItem16);
                    this.w2 = z19;
                }
                this.x2 = z19;
                if (z19 && this.h1) {
                    TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                    this.x2 = M0 != null && dg2.t0(M0);
                }
                if (this.y2) {
                    boolean z20 = this.h1;
                    int i11 = this.g2;
                    if (z20) {
                        TLRPC.Chat M02 = ep7.s1(i11).M0(Long.valueOf(-this.f1));
                        this.y2 = (M02 == null || dg2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = ep7.s1(i11).X1(Long.valueOf(this.f1));
                        this.y2 = (X1 == null || muc.p(X1) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                t38.o0.b(new k38(t38.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                wl8 wl8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = wl8Var7.a;
                unb unbVar9 = wl8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (unbVar9 == null || (aqbVar = unbVar9.c) == null) ? 0 : aqbVar.f) == (storyItem12 == null ? storyItem12.id : (unbVar8 == null || (aqbVar2 = unbVar8.c) == null) ? 0 : aqbVar2.f) && (unbVar8 == null || storyItem17 == null || !TextUtils.equals(unbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                kubVar = this.n0;
                if (kubVar != null && (wl6Var4 = kubVar.E0) != null) {
                    i6 = this.t3;
                    groupCall = wl6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((unbVar8 != null || (str = unbVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            rk8Var = this.F1;
                            if (rk8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(rk8Var.getEditField().getText())) {
                                    kub kubVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    kubVar6.getClass();
                                    kub.N(j2, storyItem12, text);
                                }
                                lz3 editField = this.F1.getEditField();
                                kub kubVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                kubVar7.getClass();
                                editField.setText(kub.y(j3, storyItem18));
                                boolean z23 = this.s1.f;
                                rk8 rk8Var4 = this.F1;
                                if (z23) {
                                    rk8Var4.I1(false, false, false);
                                } else {
                                    rk8Var4.I1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            unbVar3 = this.s1.b;
                            if (unbVar3 != null) {
                                gi9 gi9Var = this.S0.d;
                                if (gi9Var != null) {
                                    gi9Var.e(false, unbVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z22) {
                                this.S0.h = 0.0f;
                            }
                            el8 el8Var = this.G0;
                            w41Var = w41.x;
                            if (w41Var != null && w41Var.h == el8Var) {
                                w41Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (unbVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            unbVar4 = this.s1.b;
                            if (unbVar4 != null) {
                                charSequence2 = unbVar4.M ? on6.L0(2131750803) : mob.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                wl8 wl8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = wl8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = on6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = on6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        kub kubVar8 = this.n0;
                                        if (kubVar8 != null && (onbVar = kubVar8.R0) != null && (storyItem7 = this.s1.a) != null && onbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new mq2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z22);
                                    }
                                    pr5Var = this.j0;
                                    if (pr5Var != null) {
                                        pr5Var.f(false);
                                    }
                                    pr5Var2 = this.k0;
                                    if (pr5Var2 != null) {
                                        pr5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = wl8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.L0(2131748507));
                                        spannableStringBuilder.setSpan(new el6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        kub kubVar9 = this.n0;
                                        if (kubVar9 == null || (wl6Var = kubVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = wl6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) on6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = on6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (wl8Var8.g() != null) {
                                            uob g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new mq2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                ae0 ae0Var = new ae0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(ae0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = ep7.s1(i12).X1(g.b);
                                                    ae0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) muc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = ep7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    ae0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.s1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.S0.setOnSubtitleClick(new k36(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            dv3 dv3Var = new dv3();
                                            dv3Var.b = cm.M(1.5f);
                                            dv3Var.c = 5.0f;
                                            spannableString4.setSpan(dv3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) on6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = on6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    dv3 dv3Var2 = new dv3();
                                                    dv3Var2.b = cm.M(1.5f);
                                                    dv3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(dv3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) on6.L0(2131751169));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                ae0 ae0Var2 = new ae0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(ae0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = gl3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = ep7.s1(i13).X1(Long.valueOf(n));
                                                    ae0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) muc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = ep7.s1(i13).M0(Long.valueOf(-n));
                                                    ae0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new c00(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                dv3 dv3Var3 = new dv3();
                                                dv3Var3.b = cm.M(1.5f);
                                                dv3Var3.c = 5.0f;
                                                spannableString6.setSpan(dv3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) on6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    pr5Var = this.j0;
                                    if (pr5Var != null) {
                                    }
                                    pr5Var2 = this.k0;
                                    if (pr5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            pr5Var = this.j0;
                            if (pr5Var != null) {
                            }
                            pr5Var2 = this.k0;
                            if (pr5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        wl8 wl8Var9 = this.s1;
                        storyItem8 = wl8Var9.a;
                        if (storyItem12 == storyItem8 && unbVar8 == wl8Var9.b) {
                        }
                        this.s1.l();
                        wl8Var = this.s1;
                        if ((!wl8Var.g || storyItem12 != wl8Var.a) && (tl8Var = this.u1) != null) {
                            kub kubVar10 = ((bub) tl8Var).d;
                            kubVar10.c1 = false;
                            kubVar10.U();
                        }
                        wl8 wl8Var10 = this.s1;
                        z8 = (wl8Var10.f || (kubVar2 = this.n0) == null || (wl6Var3 = kubVar2.E0) == null || !wl8Var10.i(wl6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            rk8 rk8Var5 = this.F1;
                            if (rk8Var5 != null) {
                                rk8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                                z12 = true;
                                this.F1.I2(true);
                            } else {
                                z12 = true;
                            }
                            b0(z12);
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
                            rk8 rk8Var6 = this.F1;
                            if (rk8Var6 != null) {
                                rk8Var6.setVisibility(8);
                            }
                            zk8 zk8Var = this.A1;
                            if (zk8Var != null) {
                                zk8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.f1 < j ? ep7.s1(this.g2).M0(Long.valueOf(-this.f1)) : null;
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
                                if ((muc.C(this.f1) || u0()) && (rk8Var2 = this.F1) != null) {
                                    rk8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (dg2.q(M05) || dg2.s0(M05)))) && (rk8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    rk8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            rk8 rk8Var7 = this.F1;
                            if (rk8Var7 != null) {
                                rk8Var7.setOnSendButtonLongClick(this.s1.f ? new gk8(this, b3) : null);
                                rk8 rk8Var8 = this.F1;
                                boolean z24 = this.s1.f;
                                p0(true);
                                rk8Var8.W1(z24);
                                this.F1.d2(this.s1.f && !p0(true) && (this.Z1 || this.F1.a1), true);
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
                            rk8 rk8Var9 = this.F1;
                            if (rk8Var9 != null) {
                                rk8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            zk8 zk8Var2 = this.A1;
                            if (zk8Var2 != null) {
                                zk8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (muc.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                ac acVar = this.F2;
                                if (acVar != null) {
                                    acVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        e22Var = this.G1;
                        if (e22Var != null) {
                            rk8 rk8Var10 = this.F1;
                            e22Var.setVisibility((rk8Var10 == null || rk8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        sq2Var = this.B1;
                        if (sq2Var != null) {
                            sq2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        hw7Var = this.E1;
                        if (hw7Var != null) {
                            if (!this.G2) {
                                wl8 wl8Var11 = this.s1;
                                if (wl8Var11.f && (wl6Var2 = wl6.Q) != null && wl8Var11.i(wl6Var2.j())) {
                                    i5 = 0;
                                    hw7Var.setVisibility(i5);
                                    hw7 hw7Var2 = this.E1;
                                    wl6 wl6Var5 = wl6.Q;
                                    hw7Var2.b(wl6Var5 == null && wl6Var5.r(), true);
                                    hw7 hw7Var3 = this.E1;
                                    wl6 wl6Var6 = wl6.Q;
                                    hw7Var3.a(wl6Var6 != null || wl6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            hw7Var.setVisibility(i5);
                            hw7 hw7Var22 = this.E1;
                            wl6 wl6Var52 = wl6.Q;
                            hw7Var22.b(wl6Var52 == null && wl6Var52.r(), true);
                            hw7 hw7Var32 = this.E1;
                            wl6 wl6Var62 = wl6.Q;
                            hw7Var32.a(wl6Var62 != null || wl6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            hw7 hw7Var4 = this.E1;
                            int M = cm.M((hw7Var4 == null || hw7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        wl8Var2 = this.s1;
                        if (!wl8Var2.f || ((wl8Var2.h == null && wl8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                kub kubVar11 = ((bub) this.u1).d;
                                kubVar11.O0 = false;
                                kubVar11.U();
                                tl8 tl8Var2 = this.u1;
                                this.N2 = false;
                                ((bub) tl8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            yob yobVar = this.o0.e0;
                            wl8 wl8Var12 = this.s1;
                            CharSequence charSequence3 = wl8Var12.h;
                            uob g2 = wl8Var12.g();
                            uob e = this.s1.e();
                            if (this.n0.c1) {
                                wl8 wl8Var13 = this.s1;
                                if (!wl8Var13.g && (storyItem11 = wl8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    yobVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            yobVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    rk8 rk8Var11 = this.F1;
                                    if (rk8Var11 != null) {
                                        rk8Var11.P(true);
                                        this.F1.K2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((bub) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z25 = this.w2;
                                if (z9) {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    zk8 zk8Var3 = this.t0;
                                    if (zk8Var3 != null) {
                                        zk8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = cm.M(40.0f);
                                } else {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    zk8 zk8Var4 = this.t0;
                                    if (zk8Var4 != null) {
                                        zk8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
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
                                if (this.n0.R0 != null && (storyItem10 = this.s1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.n0.R0.i.size()) {
                                            ug7 ug7Var = (ug7) this.n0.R0.i.get(i4);
                                            if (ug7Var != null && ug7Var.f1() == i14) {
                                                this.p1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.n1;
                                this.q1 = i15;
                                int i16 = this.e1;
                                this.r1 = i16;
                                if (this.n0.U0) {
                                    this.q1 = (i16 - 1) - i15;
                                }
                                z10 = this.s1.e;
                                b6 b6Var = this.c0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.I2 = this.s1.h() ? 1.0f : 0.5f;
                                    boolean h = this.s1.h();
                                    ei9 ei9Var = this.d0;
                                    if (h) {
                                        ei9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        b6 b6Var2 = this.c0;
                                        this.n0.getClass();
                                        b6Var2.setContentDescription(on6.L0(!kub.G1 ? 2131747989 : 2131743371));
                                    } else {
                                        ei9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(on6.L0(2131747761));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                wl8 wl8Var14 = this.s1;
                                unbVar5 = wl8Var14.b;
                                if (unbVar5 == null) {
                                    this.g0.a(this.g1, unbVar5, z21 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = wl8Var14.a;
                                    vrb vrbVar = this.g0;
                                    boolean z26 = this.g1;
                                    if (storyItem21 != null) {
                                        vrbVar.b(z26, storyItem21, z21 && this.F3);
                                    } else {
                                        vrbVar.b(z26, null, z21 && this.F3);
                                    }
                                }
                                this.F3 = false;
                                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.U2 = false;
                                    TL_stories.StoryItem storyItem22 = this.s1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.i0.setReaction(null);
                                    } else {
                                        this.i0.setReaction(vk9.d(reaction));
                                    }
                                }
                                unbVar6 = this.s1.b;
                                if (unbVar6 == null && unbVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    bqb bqbVar = this.N1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = bqbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(i83.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        bqbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z21 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(i83.h).withEndAction(new dk8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                vl8 vl8Var = this.b1;
                                this.n0.getClass();
                                vl8Var.a(kub.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    pj4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    uka.d(this.g2, this.f1, this.s1.a);
                                }
                                zg0 zg0Var = this.S0.b;
                                onb onbVar3 = this.n0.R0;
                                zg0Var.setPadding(0, 0, (onbVar3 != null || onbVar3.g() == this.r1) ? 0 : cm.M(56.0f), 0);
                                ep7.s1(this.g2).o4.l(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !hwa.S && hwa.T) {
                                    dk8 dk8Var = new dk8(this, (byte) 3);
                                    this.d3 = dk8Var;
                                    cm.g3(dk8Var, 500L);
                                }
                                pr5Var3 = this.k0;
                                if ((pr5Var3 != null || !pr5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (kub.G1) {
                                        i3 = 0;
                                        if (ep7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            cm.r(this.u3);
                                            cm.g3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((wl8Var3 = this.s1) != null && wl8Var3.e)) ? i3 : 8);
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
                            ((bub) this.u1).a(this.n1, this.f1);
                        }
                        z9 = this.h1;
                        ImageView imageView32 = this.r0;
                        boolean z252 = this.w2;
                        if (z9) {
                        }
                        this.h0.requestLayout();
                        this.n0.h1.append(this.f1, i);
                        if (this.o1) {
                        }
                        this.p0.setLivePlayer(this.n0.E0);
                        this.p1 = 0;
                        if (this.n0.R0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.n0.R0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.n1;
                        this.q1 = i152;
                        int i162 = this.e1;
                        this.r1 = i162;
                        if (this.n0.U0) {
                        }
                        z10 = this.s1.e;
                        b6 b6Var3 = this.c0;
                        if (z10) {
                        }
                        wl8 wl8Var142 = this.s1;
                        unbVar5 = wl8Var142.b;
                        if (unbVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        unbVar6 = this.s1.b;
                        if (unbVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        vl8 vl8Var2 = this.b1;
                        this.n0.getClass();
                        vl8Var2.a(kub.G1, false);
                        if (this.o1) {
                            pj4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        zg0 zg0Var2 = this.S0.b;
                        onb onbVar32 = this.n0.R0;
                        zg0Var2.setPadding(0, 0, (onbVar32 != null || onbVar32.g() == this.r1) ? 0 : cm.M(56.0f), 0);
                        ep7.s1(this.g2).o4.l(this.s1.a);
                        if (!z) {
                            dk8 dk8Var2 = new dk8(this, (byte) 3);
                            this.d3 = dk8Var2;
                            cm.g3(dk8Var2, 500L);
                        }
                        pr5Var3 = this.k0;
                        if (pr5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (kub.G1) {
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
                if (unbVar8 != null) {
                }
                rk8Var = this.F1;
                if (rk8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                unbVar3 = this.s1.b;
                if (unbVar3 != null) {
                }
                el8 el8Var2 = this.G0;
                w41Var = w41.x;
                if (w41Var != null) {
                    w41Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                unbVar4 = this.s1.b;
                if (unbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                pr5Var = this.j0;
                if (pr5Var != null) {
                }
                pr5Var2 = this.k0;
                if (pr5Var2 != null) {
                }
                wl8 wl8Var92 = this.s1;
                storyItem8 = wl8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                wl8Var = this.s1;
                if (!wl8Var.g) {
                }
                kub kubVar102 = ((bub) tl8Var).d;
                kubVar102.c1 = false;
                kubVar102.U();
                wl8 wl8Var102 = this.s1;
                if (wl8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                e22Var = this.G1;
                if (e22Var != null) {
                }
                sq2Var = this.B1;
                if (sq2Var != null) {
                }
                hw7Var = this.E1;
                if (hw7Var != null) {
                }
                if (this.D1 != null) {
                }
                wl8Var2 = this.s1;
                if (wl8Var2.f) {
                }
                if (this.o1) {
                }
                this.o0.setVisibility(8);
                storyItem9 = this.s1.a;
                if (storyItem9 != null) {
                }
                this.p0.q(this.f1, null);
                this.p0.setVisibility(8);
                this.G0.invalidate();
                if (this.u1 != null) {
                }
                z9 = this.h1;
                ImageView imageView322 = this.r0;
                boolean z2522 = this.w2;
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
                int i1522 = this.n1;
                this.q1 = i1522;
                int i1622 = this.e1;
                this.r1 = i1622;
                if (this.n0.U0) {
                }
                z10 = this.s1.e;
                b6 b6Var32 = this.c0;
                if (z10) {
                }
                wl8 wl8Var1422 = this.s1;
                unbVar5 = wl8Var1422.b;
                if (unbVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cm.M(44.0f) : 0.0f);
                if (z7) {
                }
                unbVar6 = this.s1.b;
                if (unbVar6 == null) {
                }
                if (this.N1 != null) {
                }
                vl8 vl8Var22 = this.b1;
                this.n0.getClass();
                vl8Var22.a(kub.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                zg0 zg0Var22 = this.S0.b;
                onb onbVar322 = this.n0.R0;
                zg0Var22.setPadding(0, 0, (onbVar322 != null || onbVar322.g() == this.r1) ? 0 : cm.M(56.0f), 0);
                ep7.s1(this.g2).o4.l(this.s1.a);
                if (!z) {
                }
                pr5Var3 = this.k0;
                if (pr5Var3 != null) {
                }
                this.n0.getClass();
                if (kub.G1) {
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
        storyItem4 = this.s1.a;
        if (storyItem4 != null) {
            this.n0.S0 = storyItem4.id;
        }
        this.n0.r0.A();
        this.C2 = true;
        if (!this.g1) {
        }
        c1(false);
        wl8 wl8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = wl8Var72.a;
        unb unbVar92 = wl8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (unbVar92 == null || (aqbVar = unbVar92.c) == null) ? 0 : aqbVar.f) == (storyItem12 == null ? storyItem12.id : (unbVar8 == null || (aqbVar2 = unbVar8.c) == null) ? 0 : aqbVar2.f)) {
        }
        if (z21) {
        }
        kubVar = this.n0;
        if (kubVar != null) {
            i6 = this.t3;
            groupCall = wl6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (unbVar8 != null) {
        }
        rk8Var = this.F1;
        if (rk8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        unbVar3 = this.s1.b;
        if (unbVar3 != null) {
        }
        el8 el8Var22 = this.G0;
        w41Var = w41.x;
        if (w41Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        unbVar4 = this.s1.b;
        if (unbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        pr5Var = this.j0;
        if (pr5Var != null) {
        }
        pr5Var2 = this.k0;
        if (pr5Var2 != null) {
        }
        wl8 wl8Var922 = this.s1;
        storyItem8 = wl8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        wl8Var = this.s1;
        if (!wl8Var.g) {
        }
        kub kubVar1022 = ((bub) tl8Var).d;
        kubVar1022.c1 = false;
        kubVar1022.U();
        wl8 wl8Var1022 = this.s1;
        if (wl8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        e22Var = this.G1;
        if (e22Var != null) {
        }
        sq2Var = this.B1;
        if (sq2Var != null) {
        }
        hw7Var = this.E1;
        if (hw7Var != null) {
        }
        if (this.D1 != null) {
        }
        wl8Var2 = this.s1;
        if (wl8Var2.f) {
        }
        if (this.o1) {
        }
        this.o0.setVisibility(8);
        storyItem9 = this.s1.a;
        if (storyItem9 != null) {
        }
        this.p0.q(this.f1, null);
        this.p0.setVisibility(8);
        this.G0.invalidate();
        if (this.u1 != null) {
        }
        z9 = this.h1;
        ImageView imageView3222 = this.r0;
        boolean z25222 = this.w2;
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
        int i15222 = this.n1;
        this.q1 = i15222;
        int i16222 = this.e1;
        this.r1 = i16222;
        if (this.n0.U0) {
        }
        z10 = this.s1.e;
        b6 b6Var322 = this.c0;
        if (z10) {
        }
        wl8 wl8Var14222 = this.s1;
        unbVar5 = wl8Var14222.b;
        if (unbVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cm.M(44.0f) : 0.0f);
        if (z7) {
        }
        unbVar6 = this.s1.b;
        if (unbVar6 == null) {
        }
        if (this.N1 != null) {
        }
        vl8 vl8Var222 = this.b1;
        this.n0.getClass();
        vl8Var222.a(kub.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        zg0 zg0Var222 = this.S0.b;
        onb onbVar3222 = this.n0.R0;
        zg0Var222.setPadding(0, 0, (onbVar3222 != null || onbVar3222.g() == this.r1) ? 0 : cm.M(56.0f), 0);
        ep7.s1(this.g2).o4.l(this.s1.a);
        if (!z) {
        }
        pr5Var3 = this.k0;
        if (pr5Var3 != null) {
        }
        this.n0.getClass();
        if (kub.G1) {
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
        if (ep7.s1(this.g2).x2()) {
            i5.b(this.g2);
            return;
        }
        int i = hwa.a0;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        hwa.a0 = i2;
        hwa.P(i2);
        ee eeVar = new ee(0, this.f0, getContext());
        eeVar.setTitle(on6.M0(2131744409, null));
        eeVar.n(on6.M0(2131744410, null));
        String M0 = on6.M0(2131746351, null);
        pe peVar = new pe(runnable, (byte) 15);
        eeVar.p0 = M0;
        eeVar.q0 = peVar;
        String M02 = on6.M0(2131752564, null);
        ce8 ce8Var = new ce8((byte) 8);
        eeVar.r0 = M02;
        eeVar.s0 = ce8Var;
        eeVar.show();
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
        int max = (int) (Math.max(cm.e1().x, cm.e1().y) / cm.p);
        String o = nk4.o(max, max, "_");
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
            ((qj9) arrayList.get(i6)).b(false);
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
                    K0((unb) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.f1;
                    storyItem3.dialogId = j;
                    unb s = this.w1.s(j, storyItem3);
                    if (s != null) {
                        K0(s, imageReceiver, o);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !ug7.P4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.X(qy5.g(str4), o.concat("_pframe"), qy5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.Y(qy5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                o = str5;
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
                                TLRPC.PhotoSize x = kj4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                qy5 b = qy5.b(vnb.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                qy5 c = qy5.c(x, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.X(b, concat, c, o, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize x2 = kj4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    kj4.v(800, photo.sizes);
                                    imageReceiver2.X(null, null, qy5.i(x2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !ug7.P4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = vnb.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = kj4.H(this.g2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.g2);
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
                            sb2.append(URLEncoder.encode(kj4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + kj4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (fw3.d()) {
                                            kj4.H(this.g2).Z(B, storyItem, 1, 1);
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
                                qj9 qj9Var = new qj9(this);
                                qj9Var.e(vk9.d(tL_mediaAreaSuggestedReaction.reaction));
                                qj9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(qj9Var);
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
        bub bubVar = (bub) this.u1;
        kub kubVar = bubVar.d;
        if (hwa.j() && hwa.b()) {
            boolean z2 = kubVar.K0;
            ArrayList arrayList17 = kubVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((jub) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                jub jubVar = new jub(kubVar, kubVar.G0, kubVar.F0);
                jubVar.setOnSeekUpdate(new hob(bubVar, jubVar, (byte) 14));
                jubVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                jubVar.document = document;
                if (document != null) {
                    xk4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = xk4.L;
                }
                jubVar.preparePlayer(uri, kub.G1, kub.E1);
                arrayList17.add(jubVar);
                if (arrayList17.size() > 2) {
                    ((jub) arrayList17.remove(i13)).release(null);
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
        ul8 ul8Var = this.S0;
        ld0 ld0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == ztc.h(this.g2).e();
            TLRPC.User X1 = ep7.s1(this.g2).X1(Long.valueOf(this.f1));
            TL_account.RequirementToContact P2 = ep7.s1(this.g2).P2(this.f1);
            this.j1 = !ztc.h(this.g2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.l1 = gl3.j(P2);
            ld0Var.q(X1);
            ul8Var.a.getImageReceiver().T(X1, ld0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = g31.a;
            }
            TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
            boolean V = dg2.V(M0);
            this.i1 = !V;
            if (!V && ep7.s1(this.g2).N0(-this.f1) == null) {
                sr7.a0(this.g2).H0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !dg2.q(M0);
            this.l1 = ep7.s1(this.g2).M1(this.f1);
            ld0Var.p(M0);
            ul8Var.a.getImageReceiver().T(M0, ld0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            vnb vnbVar = this.w1;
            long j2 = this.f1;
            cu6 cu6Var = vnbVar.m;
            b4d b4dVar = (b4d) cu6Var.f(j2);
            if (b4dVar == null) {
                b4dVar = new b4d(vnbVar.a, j2, vnbVar);
                cu6Var.k(j2, b4dVar);
            }
            b4dVar.b(true);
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
        el8 el8Var = this.G0;
        kub kubVar = this.n0;
        int i2 = 8;
        wl8 wl8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || wl8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat M02 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                rk8 rk8Var = this.F1;
                if (wl8Var.f || (!u0() && this.i1 && (dg2.q(M02) || dg2.s0(M02)))) {
                    i2 = 0;
                }
                rk8Var.setVisibility(i2);
                rk8 rk8Var2 = this.F1;
                boolean z3 = wl8Var.f;
                p0(true);
                rk8Var2.W1(z3);
                this.F1.d2(wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                lz3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = wl8Var.a;
                kubVar.getClass();
                editField.setText(kub.y(j3, storyItem));
                this.F1.O1(this.g2, this.f1);
                this.F1.D2(M02, null);
            }
            jo joVar = this.u0;
            y93 y93Var = this.f0;
            if (joVar == null) {
                jo joVar2 = new jo(false, false, false);
                this.u0 = joVar2;
                zk8 zk8Var = this.h0;
                joVar2.setCallback(zk8Var);
                this.u0.u(y93Var.i(j6c.A6));
                this.u0.w(cm.M(14.0f));
                this.w0 = new hn(zk8Var);
            }
            zk8 zk8Var2 = this.t0;
            if (zk8Var2 != null && this.v0 == null) {
                jo joVar3 = new jo(false, false, false);
                this.v0 = joVar3;
                joVar3.setCallback(zk8Var2);
                this.v0.u(y93Var.i(j6c.A6));
                this.v0.w(cm.M(14.0f));
                this.x0 = new hn(zk8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            el8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = wl8Var.f;
            zk8 zk8Var3 = this.A1;
            if (z4) {
                zk8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                zk8Var3.setVisibility(0);
                rk8 rk8Var3 = this.F1;
                if (rk8Var3 != null) {
                    rk8Var3.setVisibility(8);
                }
            }
            rk8 rk8Var4 = this.F1;
            if (rk8Var4 != null) {
                boolean z5 = wl8Var.f;
                p0(true);
                rk8Var4.W1(z5);
                this.F1.d2(wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(kubVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (kubVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (kubVar.S0 < ((Integer) y40.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.w1.f.get(this.f1)) {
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
            el8Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || wl8Var.f) && !this.k1) ? 8 : 0);
            }
            bqb bqbVar = this.N1;
            if (bqbVar != null) {
                bqbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            rk8 rk8Var5 = this.F1;
            if (rk8Var5 != null) {
                rk8Var5.setVisibility((u0() || muc.C(this.f1)) ? 8 : 0);
                rk8 rk8Var6 = this.F1;
                boolean z6 = wl8Var.f;
                p0(true);
                rk8Var6.W1(z6);
                this.F1.d2(wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                lz3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                kubVar.getClass();
                editField2.setText(kub.y(j4, storyItem2));
                this.F1.O1(this.g2, this.f1);
                TLRPC.UserFull Y1 = ep7.s1(this.g2).Y1(this.f1);
                if (Y1 != null) {
                    this.F1.D2(null, Y1);
                } else {
                    ep7.s1(this.g2).f3(ep7.s1(this.g2).X1(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            zk8 zk8Var4 = this.A1;
            if (zk8Var4 != null) {
                zk8Var4.setVisibility(8);
            }
            el8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(on6.M0(2131748505, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(on6.M0(this.i1 ? 2131744186 : 2131744014, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(on6.M0(2131744013, null));
        }
    }

    public final void Z() {
        il8 il8Var = this.o0;
        if (il8Var.c0.w()) {
            il8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        kub kubVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((unb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == kubVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(kubVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (kubVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (kubVar.S0 < ((Integer) y40.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = kubVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !kubVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.Y0.max_read_id) {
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
            ((bub) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(kub.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(on6.M0(2131743093, null));
            } else if (Math.abs(kub.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(on6.M0(2131743095, null));
            } else if (Math.abs(kub.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(on6.M0(2131743096, null));
            } else if (Math.abs(kub.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(on6.M0(2131743097, null));
            } else {
                float abs = Math.abs(kub.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(on6.M0(2131743094, null));
                } else {
                    c8Var2.setSubtext(on6.a0(null, null, 2131743098, n6b.a(kub.E1).concat("x")));
                }
            }
        }
        this.g3.F0(z, kub.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            dk8 dk8Var = this.s3;
            cm.r(dk8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.P(true);
            boolean z2 = this.j1;
            wl8 wl8Var = this.s1;
            if ((z2 && !wl8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.Y1(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.Y1(fhb.b1(on6.a0(null, null, 2131743448, on6.E(this.l1, ','))), z);
                return;
            }
            if (!wl8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(on6.a0(null, null, 2131744412, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    rk8 rk8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = on6.a0(null, null, 2131744412, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        rk8Var.e = a0;
                        rk8Var.f = format;
                        rk8Var.z2(z);
                    } else {
                        rk8Var.Y1(on6.a0(null, null, 2131744413, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    cm.g3(dk8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = wl8Var.f;
            rk8 rk8Var2 = this.F1;
            if (!z3) {
                rk8Var2.Y1(on6.M0(this.i1 ? 2131745854 : 2131745859, null), z);
                return;
            }
            long starsPrice = rk8Var2.getStarsPrice();
            rk8 rk8Var3 = this.F1;
            if (starsPrice <= 0) {
                rk8Var3.Y1(on6.M0(2131751964, null), z);
                return;
            }
            rk8Var3.Y1(fhb.h1(false, on6.a0(null, null, 2131751963, on6.E((int) starsPrice, ',')), this.F1.j7), z);
            mq2 mq2Var = this.F1.j7[0];
            if (mq2Var != null) {
                mq2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        onb onbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        kub kubVar = this.n0;
        if (!kubVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (onbVar = kubVar.R0) != null) {
                if (onbVar instanceof inb) {
                    arrayList3.clear();
                    ArrayList E = ep7.s1(this.g2).O1().E(this.f1);
                    String str = ((inb) kubVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            unb unbVar = (unb) E.get(i2);
                            aqb aqbVar = unbVar.c;
                            if (aqbVar != null && !aqbVar.g && TextUtils.equals(aqbVar.K0, str)) {
                                arrayList3.add(unbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    ug7 f = kubVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (kubVar.R0 != null) {
                while (i < kubVar.R0.i.size()) {
                    arrayList.add(((ug7) kubVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = kubVar.T0;
                if (peerStories == null || gl3.n(peerStories.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = kubVar.T0;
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
        } else if (!kubVar.V0) {
            arrayList.add(kubVar.W0);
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
            hk9 hk9Var = this.V2;
            if (i > 0) {
                cm.w1(hk9Var.getReactionsWindow().c);
                return true;
            }
            hk9Var.getReactionsWindow().d();
            return true;
        }
        cl8 cl8Var = this.N0;
        if (cl8Var != null) {
            pr5 pr5Var = cl8Var.c;
            if (pr5Var != null) {
                pr5Var.f(true);
                cl8Var.c = null;
            }
            cl8Var.b = null;
            cl8Var.invalidate();
            cl8Var.b(false);
        }
        il8 il8Var = this.o0;
        if (il8Var.c0.w()) {
            il8Var.c0.e(false);
            return true;
        }
        pr5 pr5Var2 = this.j0;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
        pr5 pr5Var3 = this.k0;
        if (pr5Var3 != null) {
            pr5Var3.f(true);
        }
        qr5 qr5Var = this.A2;
        if (qr5Var != null) {
            qr5Var.a();
        }
        sl8 sl8Var = this.X0;
        if (sl8Var != null && sl8Var.a) {
            sl8Var.a();
            return true;
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null && rk8Var.Y0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ee eeVar = alertDialog$Builder.a;
            if (z) {
                eeVar.V = on6.M0(2131751354, null);
                eeVar.X = on6.M0(2131751355, null);
            } else {
                eeVar.V = on6.M0(2131751351, null);
                eeVar.X = on6.M0(2131751352, null);
            }
            alertDialog$Builder.j(on6.M0(2131751353, null), new bk8(this, b));
            alertDialog$Builder.g(on6.M0(2131751730, null), null);
            ((bub) this.u1).h(eeVar);
            return true;
        }
        hk9 hk9Var2 = this.J1;
        if (hk9Var2 != null && hk9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        rk8 rk8Var2 = this.F1;
        if (rk8Var2 != null && rk8Var2.W0()) {
            int i2 = this.c2;
            rk8 rk8Var3 = this.F1;
            if (i2 > 0) {
                cm.w1(rk8Var3.getEmojiView());
                return true;
            }
            rk8Var3.Q0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < cm.M(20.0f)) {
            if (il8Var.getVisibility() != 0 || il8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            il8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        rk8 rk8Var4 = this.F1;
        if (rk8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = rk8Var4.getEditText();
            this.n0.getClass();
            kub.N(j, storyItem, editText);
        }
        cm.w1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        v12 v12Var;
        boolean z2;
        int i2;
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem == null) {
            storyItem = wl8Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (storyItem == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            kub kubVar = this.n0;
            zk8 zk8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.e2.setText(kubVar.R0 == null ? on6.M0(2131747733, null) : on6.M0(2131747732, null));
                    this.e2.setTranslationX(cm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = ep7.s1(this.g2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.f2.b(i5, this.g2, b2);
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
                        v12Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        v12Var.b(i6, this.g2, null);
                        i6++;
                    }
                    v12Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        mq2 mq2Var = new mq2(R.drawable.mini_views_likes, 0);
                        mq2Var.y = -53704;
                        mq2Var.n = cm.M(0.2f);
                        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        mq2 mq2Var2 = new mq2(R.drawable.mini_repost_story, 0);
                        mq2Var2.y = -14161823;
                        mq2Var2.n = cm.M(0.2f);
                        spannableStringBuilder.setSpan(mq2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    v12 v12Var2 = this.f2;
                    if (i5 == 0) {
                        v12Var2.setVisibility(8);
                        this.e2.setTranslationX(cm.M(16.0f));
                    } else {
                        v12Var2.setVisibility(0);
                        this.e2.setTranslationX(cm.M(10.0f) + fr1.i(i5, 1, cm.M(20.0f), cm.M(24.0f) + cm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                zk8Var.getLayoutParams().width = cm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            jo joVar = this.v0;
            if (joVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                joVar.t(Integer.toString(i2), z && this.z0, true);
                this.z0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.u0.t(Integer.toString(i7), z && this.y0, true);
                this.y0 = true;
                z2 = true;
            } else {
                this.y0 = false;
                z2 = false;
            }
            if (!z) {
                this.w0.e(true, z2 ? 1.0f : 0.0f);
                hn hnVar = this.x0;
                if (hnVar != null) {
                    hnVar.e(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
            if (!(this.i1 && (dg2.q(M0) || dg2.s0(M0))) && storyItem.views.views_count > 0) {
                this.e2.setText(kubVar.R0 == null ? on6.M0(2131747733, null) : on6.M0(2131747732, null));
                this.e2.setTranslationX(cm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new mq2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) cm.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            zk8Var.getLayoutParams().width = (int) (cm.M(40.0f) + (this.y0 ? this.u0.d + cm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = cm.M(40.0f) + zk8Var.getLayoutParams().width;
            zk8 zk8Var2 = this.t0;
            if (zk8Var2 != null) {
                zk8Var2.getLayoutParams().width = (int) (cm.M(40.0f) + (this.z0 ? this.v0.d + cm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += zk8Var2.getLayoutParams().width;
                zk8Var2.requestLayout();
            }
            this.A1.requestLayout();
            zk8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = wl8Var.a;
            cl8 cl8Var = this.N0;
            if (storyItem2 == null) {
                cl8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < cl8Var.getChildCount(); i8++) {
                if (cl8Var.getChildAt(i8) instanceof yrb) {
                    ((yrb) cl8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            f61 f61Var = new f61(this, getContext(), this.f0);
            this.m2 = f61Var;
            f61Var.g3 = new vk8(this);
            f61Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            f61 f61Var2 = this.m2;
            f61Var2.a1 = true;
            f61Var2.u0();
            f61 f61Var3 = this.m2;
            f61Var3.b1 = new wk8(this);
            f61Var3.i0().setText(this.F1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: xl8.d1():void");
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wl6 wl6Var;
        int i3 = v18.A5;
        kub kubVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == v18.C5 && kubVar.R0 == objArr[0])) {
            tl8 tl8Var = this.u1;
            if (tl8Var == null || !((bub) tl8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((bub) this.u1).j();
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
                TL_stories.PeerStories peerStories = kubVar.T0;
                if (peerStories != null) {
                    this.w1.U(peerStories, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        vnb vnbVar = this.w1;
                        TL_stories.PeerStories x = vnbVar.x(j);
                        if (x == null) {
                            x = vnbVar.y(j);
                            z = true;
                        }
                        vnbVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !hwa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.p3) {
            W0(false);
            return;
        }
        if (i == v18.n4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == v18.I5) {
            b0(true);
            return;
        }
        if (i == v18.e3) {
            zy n = ep7.s1(this.g2).O1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            nw0 nw0Var = new nw0(this, (byte) 9);
            Context X = cm.X(getContext());
            if (X == null) {
                X = LaunchActivity.L1;
            }
            ((bub) this.u1).h(new ig6(n.b(), this.g2, null, X, nw0Var));
            return;
        }
        if (i == v18.l3) {
            TL_account.RequirementToContact P2 = ep7.s1(this.g2).P2(this.f1);
            boolean z2 = this.f1 >= 0 && !ztc.h(this.g2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.j1 == z2 && this.l1 == gl3.j(P2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = gl3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == v18.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != v18.H2) {
            if (i == v18.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (kubVar == null || (wl6Var = kubVar.E0) == null || wl6Var.j() != longValue) {
            return;
        }
        W0(false);
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.P(true);
            this.F1.I2(true);
            b0(true);
        }
        mk8 mk8Var = this.p0;
        if (mk8Var != null) {
            wl6 wl6Var2 = mk8Var.T;
            if (mk8Var.L != (wl6Var2 != null ? wl6Var2.m() : 0L)) {
                mk8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vy1 vy1Var;
        Canvas canvas2;
        jo joVar;
        jo joVar2;
        d1();
        if (this.h1 && (joVar2 = this.u0) != null) {
            joVar2.setBounds(0, 0, getMeasuredWidth(), cm.M(40.0f));
        }
        if (this.h1 && (joVar = this.v0) != null) {
            joVar.setBounds(0, 0, getMeasuredWidth(), cm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        zk8 zk8Var = this.h0;
        if (z) {
            float measuredWidth = (zk8Var.getMeasuredWidth() / 2.0f) + zk8Var.getX() + linearLayout.getX();
            float measuredHeight = (zk8Var.getMeasuredHeight() / 2.0f) + zk8Var.getY() + linearLayout.getY();
            int M = cm.M(24.0f);
            float f = M / 2.0f;
            float U1 = cm.U1(this.a3, measuredWidth - f, i83.g.getInterpolation(this.Z2));
            float U12 = cm.U1(this.b3, measuredHeight - f, this.Z2);
            int X1 = cm.X1(this.Z2, this.c3, M);
            if (this.T2) {
                rm rmVar = this.S2;
                if (rmVar != null) {
                    float f2 = X1;
                    rmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.h0(U1, U12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (zk8Var.getMeasuredWidth() / 2.0f) + zk8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (zk8Var.getMeasuredHeight() / 2.0f) + zk8Var.getY() + linearLayout.getY();
            int M2 = cm.M(120.0f);
            if (this.T2) {
                tm tmVar = this.Q2;
                if (tmVar != null) {
                    float f4 = M2 / 2.0f;
                    tmVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
                imageReceiver2.h0(f7, f8, f5, f5);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            }
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            vy1 vy1Var2 = rk8Var.q2;
            vy1 vy1Var3 = rk8Var.r2;
            if (rk8Var.getAlpha() == 0.0f || (vy1Var = rk8Var.i1) == null || vy1Var.getParent() == null || rk8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(rk8Var.i1.getX() + vy1Var2.getX() + vy1Var3.getX() + rk8Var.getX(), rk8Var.i1.getY() + vy1Var2.getY() + vy1Var3.getY() + rk8Var.getY());
            if (rk8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, rk8Var.getMeasuredWidth(), rk8Var.getMeasuredHeight(), (int) (rk8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            rk8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ca5 ca5Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        rk8 rk8Var = this.F1;
        Paint paint = this.R1;
        zk8 zk8Var = this.h0;
        vl8 vl8Var = this.b1;
        if (view == rk8Var) {
            float f = this.U1;
            wl8 wl8Var = this.s1;
            if (f > 0.0f && !wl8Var.f) {
                vl8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vl8Var.l);
            }
            RectF rectF = vl8Var.h;
            RectF rectF2 = vl8Var.i;
            RectF rectF3 = vl8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + cm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = cm.M(40.0f);
            if (wl8Var.f) {
                M = cm.M(46.0f);
                M2 = cm.M(46.0f);
                hw7 hw7Var = this.E1;
                if (hw7Var != null && hw7Var.getVisibility() == 0) {
                    M2 += cm.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += cm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += cm.M(46.0f);
                }
                if (zk8Var != null && zk8Var.getVisibility() == 0) {
                    M2 = (M2 - cm.M(40.0f)) + zk8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(cm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - cm.M(5.0f)) - cm.M(38.0f), (getMeasuredWidth() - cm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - cm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(nk4.z(1.0f, this.U1, -cm.M(2.0f), this.F1.getMeasuredHeight() > cm.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - cm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = cm.M(50.0f) / 2.0f;
            cm.Y1(this.U1, rectF2, vl8Var.h, rectF3);
            hn0 hn0Var = this.P1;
            if (hn0Var != null) {
                hn0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                hn0Var.s(M3);
                hn0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                hn0Var.draw(canvas);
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
            if (rk8Var != null && rk8Var.X0(view)) {
                float M4 = cm.M(30.0f);
                RectF rectF4 = vl8Var.k;
                RectF rectF5 = vl8Var.k;
                rectF4.set(0.0f, view.getY() + cm.M(1.0f), getWidth(), cm.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                hn0 hn0Var2 = this.Q1;
                if (hn0Var2 != null) {
                    hn0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    hn0Var2.t(M4, M4, M4, M4);
                    hn0Var2.setAlpha(v18.d4);
                    hn0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (zk8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - cm.M(18.0f));
                } else {
                    el8 el8Var = this.G0;
                    if (view == el8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (ca5Var = this.k3) != null && !ca5Var.r) {
                        RecordingCanvas h = ca5Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(lq2.f(0.2f, -16777216, -1));
                        h.translate(el8Var.getX(), el8Var.getY());
                        view.draw(h);
                        ca5Var.i();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - cm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        sq2 sq2Var = new sq2(getContext(), this.l3);
        this.B1 = sq2Var;
        sq2Var.setOnClickListener(new ek8(this, (byte) 5));
        addView(this.B1, zdf.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        y93 y93Var = this.f0;
        rk8 rk8Var = new rk8(this, cm.X(getContext()), this, new mw0(y93Var, (byte) 4));
        this.F1 = rk8Var;
        lz3 editField = rk8Var.getEditField();
        editField.getClass();
        dz3 dz3Var = new dz3(editField, (byte) 0);
        editField.x0 = dz3Var;
        dz3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        dz3 dz3Var2 = new dz3(editField, (byte) 1);
        editField.y0 = dz3Var2;
        dz3Var2.b = 5;
        dz3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new sk8(this));
        setDelegate(this.F1);
        rk8 rk8Var2 = this.F1;
        rk8Var2.l6 = false;
        rk8Var2.m6 = true;
        if (this.s1.f) {
            rk8Var2.I1(false, false, false);
        } else {
            rk8Var2.I1(true, true, false);
        }
        this.F1.updateColors();
        rk8 rk8Var3 = this.F1;
        rk8Var3.n6 = true;
        addView(rk8Var3, zdf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.I2(false);
        }
        this.F1.y3 = this.d2;
        u40 u40Var = this.q2;
        ((ArrayList) u40Var.g).add(this.G0);
        ((ArrayList) u40Var.g).add(this);
        if (this.E0) {
            this.F1.l1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        e22 e22Var = new e22(getContext(), y93Var, this.l3, this.j3);
        this.G1 = e22Var;
        e22Var.setOnClickListener(new bk8(this, (byte) 2));
        addView(this.G1, zdf.e(57, v18.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        bqb bqbVar = new bqb(getContext(), this.f0);
        this.N1 = bqbVar;
        bqbVar.setOnClickListener(new ek8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        el8 el8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(el8Var.getWidth(), el8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public vnb getStoriesController() {
        return ep7.s1(this.g2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        if (this.E1 != null || getContext() == null) {
            return;
        }
        hw7 hw7Var = new hw7(getContext(), this.l3);
        this.E1 = hw7Var;
        hw7Var.setOnClickListener(new ek8(this, (byte) 9));
        hw7 hw7Var2 = this.E1;
        wl6 wl6Var = wl6.Q;
        boolean z = true;
        hw7Var2.b(wl6Var != null && wl6Var.r(), false);
        hw7 hw7Var3 = this.E1;
        wl6 wl6Var2 = wl6.Q;
        if (wl6Var2 != null && !wl6Var2.J) {
            z = false;
        }
        hw7Var3.a(z, false);
        addView(this.E1, zdf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new da8(getContext(), this.g2);
        ea8 ea8Var = new ea8(getContext(), this.C1, this.l3);
        this.D1 = ea8Var;
        ea8Var.setOnClickListener(new ek8(this, (byte) 10));
        this.D1.setOnLongClickListener(new gk8(this, (byte) 1));
        addView(this.D1, zdf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, zdf.d(v18.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(on6.M0(this.i1 ? 2131744186 : 2131744014, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = cm.M(40.0f);
        textView3.setBackground(j6c.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        nkf.a(this.M1);
        this.M1.setText(on6.M0(2131744013, null));
        this.M1.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
        this.K1.addView(imageView, zdf.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, zdf.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, zdf.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, zdf.d(-1, -1.0f, v18.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(lq2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(on6.M0(2131744012, null));
        addView(this.F2, zdf.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        zk8 zk8Var = new zk8(this, getContext(), (byte) 0);
        this.A1 = zk8Var;
        zk8Var.setClickable(true);
        addView(this.A1, zdf.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        ea1 ea1Var = new ea1(this, getContext());
        this.j2 = ea1Var;
        ea1Var.setOnClickListener(new ek8(this, (byte) 8));
        this.A1.addView(this.j2, zdf.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        v12 v12Var = new v12((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = v12Var;
        v12Var.setAvatarsTextSize(cm.M(18.0f));
        this.A1.addView(this.f2, zdf.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, zdf.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        ea1 ea1Var2 = this.j2;
        int M = cm.M(15.0f);
        int o = lq2.o(-1, v18.E1);
        ea1Var2.setBackground(j6c.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(j6c.K(lq2.o(-1, v18.E1), -cm.M(2.0f), -cm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = ztc.h(this.g2).p();
        y93 y93Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, on6.M0(2131744411, null), false, y93Var).setOnClickListener(new ek8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        nk8 nk8Var = new nk8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, on6.M0(2131744411, null), false, y93Var);
        c.setOnClickListener(new ek8(this, (byte) 13));
        c.setIcon(nk8Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131743974, null));
        int i = j6c.A6;
        y93 y93Var = this.f0;
        m7c.X(textView, i, y93Var);
        TextView textView2 = new TextView(getContext());
        nkf.a(textView2);
        textView2.setText(on6.M0(2131754215, null));
        int i2 = j6c.Bi;
        m7c.X(textView2, i2, y93Var);
        textView2.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 15.0f);
        int M = cm.M(8.0f);
        int i3 = j6c.xi;
        int u0 = j6c.u0(i3, y93Var);
        int o = lq2.o(j6c.u0(i2, y93Var), 30);
        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
        i7c M2 = m7c.M(i3);
        i7c g = m7c.g(i2, 30);
        textView2.setBackground(g0);
        m7c.j(textView2, g0, M2, g, y93Var);
        textView2.setOnClickListener(new ek8(this, (byte) 6));
        linearLayout.addView(textView, zdf.o(-1, -2));
        linearLayout.addView(textView2, zdf.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = on6.M0(u0() ? 2131751523 : 2131751446, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(u0() ? 2131751524 : 2131751447, null);
        alertDialog$Builder.j(on6.M0(2131751557, null), new bk8(this, b));
        alertDialog$Builder.g(on6.M0(2131752564, null), new ce8((byte) 7));
        ((bub) this.u1).h(eeVar);
        eeVar.i();
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.l1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                v18.f(this.g2).b(this, v18.V);
                v18.f(this.g2).b(this, v18.H2);
                v18.f(this.g2).b(this, v18.A5);
                v18.f(this.g2).b(this, v18.p3);
                v18.f(this.g2).b(this, v18.C5);
                v18.f(this.g2).b(this, v18.I5);
                v18.f(this.g2).b(this, v18.e3);
                v18.f(this.g2).b(this, v18.l3);
                v18.f(this.g2).b(this, v18.E);
                v18.e().b(this, v18.n4);
                return;
            }
            ((qj9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.k1();
        }
        rm rmVar = this.S2;
        if (rmVar != null) {
            rmVar.o(this);
            this.S2 = null;
        }
        tm tmVar = this.Q2;
        if (tmVar != null) {
            tmVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                v18.f(this.g2).n(this, v18.V);
                v18.f(this.g2).n(this, v18.H2);
                v18.f(this.g2).n(this, v18.A5);
                v18.f(this.g2).n(this, v18.p3);
                v18.f(this.g2).n(this, v18.C5);
                v18.f(this.g2).n(this, v18.I5);
                v18.f(this.g2).n(this, v18.e3);
                v18.f(this.g2).n(this, v18.l3);
                v18.f(this.g2).n(this, v18.E);
                v18.e().n(this, v18.n4);
                return;
            }
            ((qj9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), cm.M(72.0f));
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
        s sVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        hk9 hk9Var;
        tk8 tk8Var;
        kub kubVar = this.n0;
        if (kubVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = cm.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((bub) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = kubVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < cm.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        hk9 hk9Var2 = this.V2;
        if (hk9Var2 == null || hk9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            rk8 rk8Var = this.F1;
            if (rk8Var != null && (rk8Var.W0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                rk8 rk8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = rk8Var2.getEmojiPadding();
                } else if (rk8Var2.r4) {
                    rk8Var2.R();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = rk8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        ul8 ul8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            wl8 wl8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                rk8 rk8Var3 = this.F1;
                if (rk8Var3 != null) {
                    kub.N(this.f1, wl8Var.a, rk8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    hk9 hk9Var3 = new hk9(1, this.g2, new mw0(this.f0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.J1 = hk9Var3;
                    hk9Var3.setHint(on6.M0(this.i1 ? 2131744187 : 2131744024, null));
                    hk9 hk9Var4 = this.J1;
                    hk9Var4.R0 = true;
                    addView(hk9Var4, this.m0, zdf.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new bl8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.Q());
                this.J1.setHint(on6.M0(this.i1 ? 2131744187 : 2131744024, null));
                rk9 rk9Var = rk9.B;
                if (rk9Var != null) {
                    rk9Var.l = true;
                }
                rk9 rk9Var2 = rk9.C;
                if (rk9Var2 != null) {
                    rk9Var2.l = true;
                }
            }
            rk8 rk8Var4 = this.F1;
            if (rk8Var4 != null) {
                rk8Var4.d2(wl8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (tk8Var = this.H2) != null) {
                tk8Var.setVisibility(0);
            }
            if (!this.Z1 && (hk9Var = this.J1) != null) {
                hk9Var.k();
            }
            ul8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                cm.W3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                kub kubVar2 = ((bub) this.u1).d;
                if (!kubVar2.y) {
                    kubVar2.y = true;
                    kubVar2.U();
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
            ofFloat.addUpdateListener(new hk8(this, b));
            this.T1.addListener(new pk8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                kubVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(i83.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    fq fqVar = this.t1;
                    Canvas canvas = (Canvas) fqVar.b;
                    Bitmap bitmap = (Bitmap) fqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (cm.B(cm.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(lq2.o(-1, v18.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (wl8Var.f) {
                        pr5 pr5Var = this.H1;
                        if (pr5Var != null) {
                            if (!pr5Var.c0) {
                                removeView(pr5Var);
                            }
                        }
                        if (!p0(true) && ep7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            ep7.e1().edit().putInt("taptostoryhighlighthint", ep7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            pr5 pr5Var2 = new pr5(getContext(), 3);
                            this.H1 = pr5Var2;
                            pr5Var2.v(on6.M0(2131748495, null));
                            this.H1.setPadding(cm.M(f), 0, cm.M(f), 0);
                            pr5 pr5Var3 = this.H1;
                            pr5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            pr5Var3.u0 = new ik8(this, pr5Var2, b);
                            addView(pr5Var3, zdf.e(-1, 100, 87));
                            this.H1.x();
                            d1();
                        }
                    }
                } else {
                    rk8 rk8Var5 = this.F1;
                    if (rk8Var5 != null) {
                        rk8Var5.getEditField().clearFocus();
                    }
                    pr5 pr5Var4 = this.H1;
                    if (pr5Var4 != null) {
                        pr5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        rk8 rk8Var6 = this.F1;
        if (rk8Var6 != null && rk8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        el8 el8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) el8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > cm.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? cm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - cm.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            el8Var.setLayoutParams(layoutParams2);
        }
        zk8 zk8Var = this.A1;
        if (zk8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) zk8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = cm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - cm.M(48.0f);
            }
        }
        ac acVar = this.F2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.b2;
            ac acVar2 = this.F2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(lq2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = cm.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = le9.g(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = cm.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                il8 il8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - cm.M(12.0f)) - cm.M(40.0f);
                    int M3 = this.g1 ? cm.M(40.0f) : cm.M(56.0f);
                    ((FrameLayout.LayoutParams) il8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        il8Var.setLayoutParams((FrameLayout.LayoutParams) il8Var.getLayoutParams());
                    }
                    il8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = cm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) il8Var.getLayoutParams()).bottomMargin = cm.M(f);
                    if (this.a2 != this.b2) {
                        il8Var.setLayoutParams((FrameLayout.LayoutParams) il8Var.getLayoutParams());
                    }
                    il8Var.x0 = cm.M(f);
                }
                this.z2 = true;
                M = cm.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += cm.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += cm.M(40.0f);
                }
                zg0 zg0Var = ul8Var.b;
                TextView[] textViewArr = ul8Var.c;
                layoutParams = (FrameLayout.LayoutParams) zg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    ul8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            acVar2.setTextColor(lq2.o(-1, v18.U2));
            layoutParams4.topMargin = ((M2 + size2) - cm.M(12.0f)) - cm.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        il8 il8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = cm.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        zg0 zg0Var2 = ul8Var.b;
        TextView[] textViewArr2 = ul8Var.c;
        layoutParams = (FrameLayout.LayoutParams) zg0Var2.getLayoutParams();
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
        wl6 wl6Var;
        TLRPC.Peer l;
        long e = ztc.h(this.g2).e();
        long j = this.f1;
        kub kubVar = this.n0;
        if (j >= 0) {
            if (kubVar == null || (wl6Var = kubVar.E0) == null || !wl6Var.o()) {
                return false;
            }
            return !z || (l = kubVar.E0.l()) == null || this.f1 == gl3.n(l) || gl3.n(l) == e || this.f1 == e;
        }
        wl6 wl6Var2 = kubVar.E0;
        if (wl6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = wl6Var2.l();
        TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
        if (kubVar.E0.o() || dg2.w(14, M0)) {
            return l2 == null || this.f1 == gl3.n(l2) || gl3.n(l2) == ztc.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        u40 u40Var = this.q2;
        if (((iy) u40Var.e) != null) {
            if (((SurfaceView) u40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    cm.z0((SurfaceView) u40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) u40Var.f;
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
        el8 el8Var = this.G0;
        canvas.scale(i / el8Var.getMeasuredWidth(), i2 / el8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(srb srbVar, TL_stories.StoryItem storyItem) {
        tl8 tl8Var = this.u1;
        urb urbVar = new urb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        urbVar.M0(srbVar);
        jt1 jt1Var = urbVar.k1;
        byte b = 0;
        if (jt1Var != null) {
            for (View view : jt1Var.getViewPages()) {
                if (view instanceof prb) {
                    ((prb) view).f(false);
                }
            }
        }
        urbVar.G0(true);
        urbVar.M1 = new kk8(this, storyItem, b);
        ((bub) tl8Var).h(urbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        pr5 pr5Var;
        u40 u40Var;
        iy iyVar;
        if (viewGroup != null) {
            pr5 pr5Var2 = this.j0;
            if ((pr5Var2 == null || !pr5Var2.c0) && ((pr5Var = this.k0) == null || !pr5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        il8 il8Var = this.o0;
                        if (childAt == il8Var) {
                            Rect rect = cm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                yob yobVar = il8Var.e0;
                                if (yobVar.x == 1.0f && !il8Var.v0) {
                                    if (top > yobVar.getTranslationY() + (il8Var.u0.getTop() - il8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = cm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (u40Var = this.q2) == null || (iyVar = (iy) u40Var.e) == null || !s0(iyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            cl8 cl8Var = this.N0;
                            if (childAt == cl8Var && cl8Var.b == null && (f < cm.M(60.0f) || f > viewGroup.getMeasuredWidth() - cm.M(60.0f))) {
                                Matrix matrix = cl8Var.e;
                                float[] fArr = cl8Var.f;
                                for (int i2 = 0; i2 < cl8Var.getChildCount(); i2++) {
                                    View childAt2 = cl8Var.getChildAt(i2);
                                    if (childAt2 != cl8Var.d && (childAt2 instanceof yrb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                mk8 mk8Var = this.p0;
                                if (childAt == mk8Var) {
                                    a7c a7cVar = mk8Var.f;
                                    ev evVar = mk8Var.c;
                                    a7c a7cVar2 = mk8Var.f;
                                    a7cVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - mk8Var.getX()) - a7cVar2.getX()), (int) ((f2 - mk8Var.getY()) - a7cVar2.getY()))) {
                                        if (mk8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= mk8Var.r() + mk8Var.getY() && evVar.H(f, (f2 - mk8Var.getY()) - evVar.getY()) == null) {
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
                                            rk8 rk8Var = this.F1;
                                            if (rk8Var != null && childAt == rk8Var.getRecordCircle()) {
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
        this.w1 = ep7.s1(i).j0;
        this.O0.b = i;
        hk9 hk9Var = this.J1;
        if (hk9Var != null) {
            hk9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        hk9 hk9Var2 = this.V2;
        if (hk9Var2 != null) {
            hk9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(tl8 tl8Var) {
        this.u1 = tl8Var;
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
                zi7 zi7Var = this.z3;
                if (z) {
                    cm.r(zi7Var);
                    cm.g3(zi7Var, 250L);
                } else {
                    cm.r(zi7Var);
                    kub kubVar = ((bub) this.u1).d;
                    kubVar.o1 = true;
                    kubVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            im imVar = this.I0;
            if (z) {
                imVar.w0();
                imVar.x0 = false;
            } else {
                imVar.v0(false);
                imVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        el8 el8Var = this.G0;
        float x2 = view.getX() + el8Var.getX() + x;
        float y = view.getY() + el8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        onb onbVar;
        kub kubVar = this.n0;
        return (kubVar == null || (onbVar = kubVar.R0) == null || onbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = ep7.s1(this.g2).X1(Long.valueOf(this.n0.R0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-cm.M(8.0f)) * this.H3;
        ul8 ul8Var = this.S0;
        ul8Var.setTranslationY(f);
        ul8Var.setAlpha(1.0f - this.H3);
        float f2 = (-cm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-cm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-cm.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        zk8 zk8Var = this.A1;
        if (zk8Var != null) {
            zk8Var.setTranslationY(cm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        vrb vrbVar = this.g0;
        if (vrbVar != null) {
            vrbVar.setTranslationY((-cm.M(8.0f)) * this.H3);
            vrbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        tl8 tl8Var = this.u1;
        float f5 = tl8Var == null ? 0.0f : ((bub) tl8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        zk8 zk8Var2 = this.h0;
        if (zk8Var2 != null) {
            zk8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        zk8 zk8Var3 = this.t0;
        if (zk8Var3 != null) {
            zk8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(vk9 vk9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && vk9Var == null) {
            V();
            this.w1.i0(this.f1, wl8Var.a, null);
        } else if (vk9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = rk9.a();
                qy5 b = qy5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, wl8Var.a, vk9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, wl8Var.a, vk9Var);
        }
        TL_stories.StoryItem storyItem2 = wl8Var.a;
        zk8 zk8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            zk8Var.setContentDescription(on6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(vk9.d(reaction));
            zk8Var.setContentDescription(on6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = wl8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = wl8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = wl8Var.a;
        yk9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        wl6 wl6Var;
        if (this.r3 == null) {
            kub kubVar = this.n0;
            if (kubVar != null && (wl6Var = kubVar.E0) != null) {
                if (wl6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ep7.s1(this.g2).L1(this.f1, true);
            this.r3 = L1;
            rk8 rk8Var = this.F1;
            if (rk8Var == null || L1 == null) {
                return;
            }
            rk8Var.I2(true);
        }
    }
}
