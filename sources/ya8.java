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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class ya8 extends wra implements kr7 {
    public static final /* synthetic */ int U3 = 0;
    public final ha8 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final l98 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final m30 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final on D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final xa8 E1;
    public final lm E2;
    public final e98 E3;
    public final y98 F0;
    public final dp F1;
    public final lm F2;
    public int F3;
    public gn G0;
    public ta8 G1;
    public float G2;
    public final e98 G3;
    public gn H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public lm I0;
    public ebb I1;
    public boolean I2;
    public final ArrayList I3;
    public lm J0;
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
    public final f87 L3;
    public long M0;
    public y98 M1;
    public lj5 M2;
    public final lm M3;
    public long N0;
    public fo2 N1;
    public final si8 N2;
    public final lm N3;
    public boolean O0;
    public jz7 O1;
    public boolean O2;
    public final lm O3;
    public boolean P0;
    public kz7 P1;
    public w98 P2;
    public float P3;
    public boolean Q0;
    public fn7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public q98 R1;
    public wb R2;
    public boolean R3;
    public final da8 S0;
    public j02 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public kj5 T1;
    public s98 T2;
    public float T3;
    public final ml U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public a99 V1;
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
    public final ba8 Z0;
    public edb Z1;
    public boolean Z2;
    public final dx3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public c8a b1;
    public final ul0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final ul0 c2;
    public xl c3;
    public final bc0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final va8 e1;
    public int e2;
    public vl e3;
    public final fdb f1;
    public ValueAnimator f2;
    public boolean f3;
    public qqf g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public a99 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public sa8 j1;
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
    public final wa8 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final xr9 o1;
    public int o2;
    public int o3;
    public final w69 p0;
    public ArrayList p1;
    public final int p2;
    public e98 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final d73 r0;
    public long r1;
    public a02 r2;
    public boolean r3;
    public final afb s0;
    public boolean s1;
    public int s2;
    public u07 s3;
    public final y98 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public ibb u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public kj5 v0;
    public boolean v1;
    public m81 v2;
    public final wl0 v3;
    public kj5 w0;
    public boolean w1;
    public boolean w2;
    public final g25 w3;
    public kj5 x0;
    public long x1;
    public float x2;
    public final nl0 x3;
    public int y0;
    public final float y1;
    public r41 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final ohb z0;
    public int z1;
    public r z2;
    public kh1 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public ya8(Context context, final ohb ohbVar, wa8 wa8Var, d73 d73Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        xa8 xa8Var = new xa8(this);
        this.E1 = xa8Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new lm(this);
        this.F2 = new lm(this);
        si8 si8Var = new si8();
        this.N2 = si8Var;
        this.U2 = 1.0f;
        this.E3 = new e98(this, (byte) 0);
        this.G3 = new e98(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new f87(this, (byte) 8);
        this.M3 = new lm(this);
        this.N3 = new lm(this);
        this.O3 = new lm(this);
        this.Q3 = new Path();
        si8Var.E = new sq3(this);
        m30 m30Var = new m30();
        m30Var.g = new ArrayList();
        this.C2 = m30Var;
        this.D2 = new on((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        ml mlVar = new ml(this, (byte) 5);
        this.U0 = mlVar;
        mlVar.B0 = false;
        mlVar.A1 = true;
        mlVar.y = true;
        mlVar.T(0);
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
        mlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new bc0((atb) null);
        this.z0 = ohbVar;
        this.n1 = wa8Var;
        this.F1 = wa8Var.g;
        this.I1 = fg7.s1(dgc.t0).O1();
        wa8Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = d73Var;
        setClipChildren(false);
        ba8 ba8Var = new ba8(this, context, this.S0, d73Var, ohbVar);
        this.Z0 = ba8Var;
        nl0 nl0Var = new nl0(d73Var, etb.Je, 0.8f);
        this.x3 = nl0Var;
        d25 d25Var = new d25();
        d25Var.a(yn2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !wja.e()) {
            this.w3 = null;
        } else {
            g25 g25Var = new g25(d25Var);
            this.w3 = g25Var;
            g25Var.l(gl.M(8.0f));
            d25Var = g25Var;
        }
        eoc eocVar = new eoc(this);
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        wl0Var.h = eocVar;
        wl0Var.i = this;
        this.v3 = wl0Var;
        this.b2 = wl0Var.c(this, nl0Var, false);
        ul0 c = wl0Var.c(this, nl0Var, false);
        this.c2 = c;
        c.v(gl.M(32.0f));
        da8 da8Var = new da8(this, context, wa8Var, ohbVar);
        this.S0 = da8Var;
        da8Var.setClipChildren(false);
        this.a1 = new dx3(this.s2, da8Var);
        da8Var.addView(ba8Var, vxe.c(-1.0f, -1));
        ha8 ha8Var = new ha8(this, getContext(), ohbVar.E, ohbVar, d73Var);
        this.A0 = ha8Var;
        ha8Var.b0.setOnClickListener(new f98(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(wa8Var.m);
        int M = gl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new f98(this, (byte) 2));
        imageView.setContentDescription(ue6.M0(2131745174, null));
        g4f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(wa8Var.n);
        imageView2.setPadding(M, M, M, M);
        y98 y98Var = new y98(this, getContext(), (byte) 1);
        this.F0 = y98Var;
        gn gnVar = this.H0;
        if (gnVar != null) {
            gnVar.setCallback(y98Var);
        }
        y98Var.setWillNotDraw(false);
        y98Var.setOnClickListener(new f98(this, (byte) 3));
        y98 y98Var2 = new y98(this, getContext(), (byte) 2);
        this.t0 = y98Var2;
        gn gnVar2 = this.G0;
        if (gnVar2 != null) {
            gnVar2.setCallback(y98Var2);
        }
        y98Var2.setWillNotDraw(false);
        byte b = 4;
        y98Var2.setOnClickListener(new f98(this, b));
        y98Var2.setOnLongClickListener(new v0(this, ohbVar, b));
        ibb ibbVar = new ibb(context, wa8Var);
        this.u0 = ibbVar;
        ibbVar.setPadding(M, M, M, M);
        y98Var2.addView(this.u0, vxe.e(40, 40, 3));
        y98Var.addView(imageView2, vxe.e(40, 40, 3));
        g4f.b(y98Var2, 0.3f, 5.0f);
        g4f.b(y98Var, 0.3f, 5.0f);
        final byte b2 = 1;
        mlVar.A1 = true;
        mlVar.p0(da8Var);
        xr9 xr9Var = new xr9(10);
        this.o1 = xr9Var;
        da8Var.setOutlineProvider(xr9Var);
        da8Var.setClipToOutline(true);
        addView(da8Var);
        va8 va8Var = new va8(context, xa8Var);
        this.e1 = va8Var;
        va8Var.setOnClickListener(new View.OnClickListener(this) { // from class: g98
            public final /* synthetic */ ya8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ohb ohbVar2 = ohbVar;
                ya8 ya8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!ya8Var.E1.h()) {
                            ya8Var.X0(true);
                            break;
                        } else {
                            ohbVar2.T();
                            if (!ohb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ya8Var.o0.setContentDescription(ue6.M0(!ohb.D1 ? 2131748057 : 2131743491, null));
                            break;
                        }
                    default:
                        long j = dgc.h(ya8Var.s2).n;
                        long j2 = ya8Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ohbVar2.L(ov1.ga(j2));
                                break;
                            } else {
                                ohbVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = rw6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ya8Var.r1);
                            ohbVar2.L(new jp6(j3, null));
                            break;
                        }
                }
            }
        });
        da8Var.addView(va8Var, vxe.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, vxe.r(40, 40, 5));
        linearLayout.addView(y98Var, vxe.r(40, 40, 5));
        linearLayout.addView(y98Var2, vxe.r(40, 40, 5));
        addView(linearLayout, vxe.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(wa8Var.q);
        imageView3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView3.setBackground(etb.f0(-1, 1, -1));
        imageView3.setContentDescription(ue6.M0(2131754834, null));
        da8Var.addView(imageView3, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(wa8Var.r);
        imageView4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView4.setBackground(etb.f0(-1, 1, -1));
        imageView4.setContentDescription(ue6.M0(2131754803, null));
        da8Var.addView(imageView4, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new yu7(ohbVar, (byte) 8));
        imageView3.setOnClickListener(new mh(this, d73Var, ohbVar, context, wa8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        da8Var.addView(b6Var, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        w69 w69Var = new w69(context);
        this.p0 = w69Var;
        w69Var.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        b6Var.addView(w69Var);
        ImageView imageView5 = new ImageView(context);
        this.q0 = imageView5;
        imageView5.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        imageView5.setImageDrawable(wa8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        afb afbVar = new afb(context);
        this.s0 = afbVar;
        afbVar.setOnClickListener(new f98(this, (byte) 0));
        da8Var.addView(afbVar, vxe.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: g98
            public final /* synthetic */ ya8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ohb ohbVar2 = ohbVar;
                ya8 ya8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!ya8Var.E1.h()) {
                            ya8Var.X0(true);
                            break;
                        } else {
                            ohbVar2.T();
                            if (!ohb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ya8Var.o0.setContentDescription(ue6.M0(!ohb.D1 ? 2131748057 : 2131743491, null));
                            break;
                        }
                    default:
                        long j = dgc.h(ya8Var.s2).n;
                        long j2 = ya8Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ohbVar2.L(ov1.ga(j2));
                                break;
                            } else {
                                ohbVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = rw6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ya8Var.r1);
                            ohbVar2.L(new jp6(j3, null));
                            break;
                        }
                }
            }
        });
        this.f1 = new fdb(this, wa8Var);
        da8Var.addView(ha8Var, vxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        l98 l98Var = new l98(this, context, ohbVar, ohbVar.w, view, frameLayout, ohbVar);
        this.B0 = l98Var;
        da8Var.addView(view, vxe.e(-1, or7.d3, 87));
        da8Var.addView(l98Var, vxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        da8Var.addView(frameLayout, vxe.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = gl.M(20.0f);
        int o = yn2.o(-1, 100);
        b6Var.setBackground(etb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(-1, 100);
        imageView3.setBackground(etb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = gl.M(20.0f);
        int o3 = yn2.o(-1, 100);
        imageView4.setBackground(etb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = gl.M(20.0f);
        int o4 = yn2.o(-1, 100);
        imageView.setBackground(etb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = gl.M(20.0f);
        int o5 = yn2.o(-1, 100);
        y98Var2.setBackground(etb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = gl.M(20.0f);
        int o6 = yn2.o(-1, 100);
        y98Var.setBackground(etb.i0(M7, M7, M7, M7, 0, o6, o6));
        prb prbVar = ha8Var.W;
        View m = prbVar.m(context);
        gl.C2(m);
        addView(m);
        prbVar.D = new hs1(this, (byte) 2);
        prbVar.Q(this);
    }

    public static void Q0(dbb dbbVar, ImageReceiver imageReceiver, String str) {
        if (dbbVar.s) {
            imageReceiver.Y(null, null, iq5.g(dbbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(iq5.g(dbbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.E2.c;
        c9a c9aVar = this.z0.x;
        return (1.0f - (c9aVar == null ? 0.0f : c9aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        ohb ohbVar;
        if (!this.E1.f || (ohbVar = this.z0) == null || ohbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return ohbVar.B0.m();
    }

    public final boolean A0() {
        xab xabVar;
        ohb ohbVar = this.z0;
        return (ohbVar == null || (xabVar = ohbVar.O0) == null || xabVar.e != 4) ? false : true;
    }

    public final boolean B0() {
        TLRPC.User X1;
        return A0() && (X1 = fg7.s1(this.s2).X1(Long.valueOf(this.z0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-gl.M(8.0f)) * this.T3;
        va8 va8Var = this.e1;
        va8Var.setTranslationY(f);
        va8Var.setAlpha(1.0f - this.T3);
        float f2 = (-gl.M(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.T3);
        float f3 = (-gl.M(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.T3);
        float f4 = (-gl.M(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        y98 y98Var = this.M1;
        if (y98Var != null) {
            y98Var.setTranslationY(gl.M(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        afb afbVar = this.s0;
        if (afbVar != null) {
            afbVar.setTranslationY((-gl.M(8.0f)) * this.T3);
            afbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        ta8 ta8Var = this.G1;
        float f5 = ta8Var == null ? 0.0f : ((fhb) ta8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        y98 y98Var2 = this.t0;
        if (y98Var2 != null) {
            y98Var2.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        y98 y98Var3 = this.F0;
        if (y98Var3 != null) {
            y98Var3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(o99 o99Var) {
        boolean z;
        TLRPC.Reaction reaction;
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && o99Var == null) {
            b0();
            this.I1.i0(this.r1, xa8Var.a, null);
        } else if (o99Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = k99.a();
                iq5 b = iq5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, xa8Var.a, o99.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, xa8Var.a, o99Var);
        }
        TL_stories.StoryItem storyItem2 = xa8Var.a;
        y98 y98Var = this.t0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.u0.setReaction(null);
            y98Var.setContentDescription(ue6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.u0.setReaction(o99.d(reaction));
            y98Var.setContentDescription(ue6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.t1 && z2) {
            TL_stories.StoryItem storyItem3 = xa8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = xa8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = xa8Var.a;
        r99.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        cd6 cd6Var;
        if (this.D3 == null) {
            ohb ohbVar = this.z0;
            if (ohbVar != null && (cd6Var = ohbVar.B0) != null) {
                if (cd6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = fg7.s1(this.s2).L1(this.r1, true);
            this.D3 = L1;
            q98 q98Var = this.R1;
            if (q98Var == null || L1 == null) {
                return;
            }
            q98Var.I2(true);
        }
    }

    public final boolean G0() {
        q98 q98Var = this.R1;
        if (q98Var == null) {
            return false;
        }
        boolean z = q98Var.o3;
        if (z) {
            q98Var.i2();
        }
        gl.e3(new e98(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        k98 k98Var;
        yx0 yx0Var;
        int i;
        fg7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = dgc.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = bh3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = bh3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.A3;
        k98 k98Var2 = new k98(this, (byte) 0);
        d73 d73Var = new d73();
        yx0 yx0Var2 = new yx0(1, (atb) d73Var, context, false);
        yx0Var2.G();
        yx0Var2.u0 = false;
        LinearLayout i3 = nm9.i(context, 1);
        yx0Var2.N = i3;
        int[] iArr = fg7.s1(i2).U3;
        CharSequence j0 = z77.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            k98Var = k98Var2;
            yx0Var = yx0Var2;
            i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vw3[]) spannable.getSpans(0, j0.length(), vw3.class)).length;
        } else {
            j = j2;
            k98Var = k98Var2;
            yx0Var = yx0Var2;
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
            if (i <= iArr2[i4 + 3] && j0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View o51Var = new o51(null, context, true);
        sc6 sc6Var = new sc6();
        sc6Var.c = e;
        sc6Var.f = textWithEntities;
        sc6Var.g = jArr[0];
        nc6 nc6Var = new nc6(i2, context, true);
        LinearLayout i7 = nm9.i(context, 0);
        yc ycVar = new yc(context, ue6.M0(2131748557, null), d73Var);
        i7.addView(ycVar, vxe.q(-1, -1, 1.0f, or7.w1, 0, 0, 5, 0));
        yc ycVar2 = new yc(context, ue6.M0(2131748558, null), d73Var);
        i7.addView(ycVar2, vxe.q(-1, -1, 1.0f, or7.w1, 5, 0, 5, 0));
        yc ycVar3 = new yc(context, ue6.M0(2131748559, null), d73Var);
        i7.addView(ycVar3, vxe.q(-1, -1, 1.0f, or7.w1, 5, 0, 0, 0));
        cj5 cj5Var = new cj5(context, d73Var, r6);
        k98 k98Var3 = k98Var;
        vhc[] vhcVarArr = {new bj5(jArr, o51Var, new zn2[1], sc6Var, nc6Var, i2, ycVar, ycVar2, ycVar3, cj5Var, new boolean[]{true}, (byte) 0)};
        nc6Var.set(sc6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = fg7.s1(i2).l4.U2.f();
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
        if (arrayList.isEmpty() || ((Integer) m00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        cj5Var.f0 = iArr5;
        cj5Var.setValue((int) jArr[0]);
        i3.addView(cj5Var, vxe.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        vhcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, vxe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = etb.j5;
        TextView b = v5f.b(context, 20.0f, i12, true, d73Var);
        nm9.p(b, 17, null, 2131748554);
        i3.addView(b, vxe.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = v5f.b(context, 14.0f, i12, false, d73Var);
        b2.setGravity(17);
        nm9.q(null, null, 2131748555, new Object[]{r}, b2);
        i3.addView(b2, vxe.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(nc6Var, vxe.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o51Var, vxe.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        yx0Var.show();
        o51Var.setOnClickListener(new zy4(k98Var3, jArr, yx0Var, (byte) 4));
    }

    public final void I0() {
        xa8 xa8Var = this.E1;
        if (xa8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = xa8Var.a.id;
        tL_stories_exportStoryLink.peer = fg7.s1(this.s2).j1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new x98());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.y2.X0(-1, true);
        r41 r41Var = this.y2;
        r41Var.a1 = this.r1;
        r41Var.v0();
        this.y2.j0().setText(this.R1.getFieldText());
        ((fhb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = fg7.s1(this.s2).S0(this.r1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.z0.L(new ov1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((ev9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((xu9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        cd6 cd6Var;
        cj8 cj8Var;
        cj8 cj8Var2;
        if (!this.A1) {
            this.C2.e = null;
            return;
        }
        xa8 xa8Var = this.E1;
        if (!xa8Var.f) {
            if (!xa8Var.e) {
                zd4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((fhb) this.G1).c(null, null, 0L, this.C2);
                m30 m30Var = this.C2;
                m30Var.e = null;
                m30Var.a = false;
                return;
            }
            if (xa8Var.c() == null || !new File(this.E1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.E1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.r1;
                    try {
                        document2 = ebb.B(this.s2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.E1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = ud4.H(this.s2).G(this.E1.a);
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
                            sb.append(URLEncoder.encode(ud4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + ud4.s(null, document2) + sb.toString());
                            zd4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.H2 = (long) (z77.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((fhb) this.G1).c(document, uri, j, this.C2);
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
                zd4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.H2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                zd4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((fhb) this.G1).c(document, uri, j, this.C2);
            this.S0.invalidate();
            return;
        }
        ta8 ta8Var = this.G1;
        TL_stories.StoryItem storyItem3 = xa8Var.a;
        long j2 = this.r1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        m30 m30Var2 = this.C2;
        fhb fhbVar = (fhb) ta8Var;
        fhbVar.i(true, true);
        cd6 cd6Var2 = fhbVar.d.B0;
        if (cd6Var2 == null || cd6Var2.b != j2 || !cd6Var2.i(inputGroupCall)) {
            dd6 dd6Var = fhbVar.d.E0;
            if (dd6Var != null) {
                dd6Var.e(j2, null);
                dd6 dd6Var2 = fhbVar.d.E0;
                dd6Var2.getClass();
                gsb gsbVar = dd6Var2.c;
                if (gsbVar != null) {
                    gsbVar.a();
                }
                jd6 jd6Var = dd6Var2.e;
                if (jd6Var != null) {
                    if (jd6Var.d != 0 || jd6Var.e != 0) {
                        jd6Var.e = 0;
                        jd6Var.d = 0;
                        jd6Var.requestLayout();
                    }
                    m81 m81Var = dd6Var2.f;
                    m81Var.c = null;
                    m81Var.invalidate();
                }
                dd6Var2.y = false;
                dd6Var2.f(false, false);
            }
            gd6 gd6Var = gd6.E;
            if (gd6Var == null || gd6Var.b == null || (cj8Var2 = gd6Var.a) == null || !cj8Var2.g() || !gd6Var.b.i(inputGroupCall)) {
                cd6Var = null;
            } else {
                cd6Var = gd6Var.b;
                if (gd6Var.a != null) {
                    zi8 zi8Var = gd6Var.e;
                    gd6Var.e = null;
                    fd6 fd6Var = gd6Var.d;
                    if (fd6Var != null) {
                        fd6Var.a = null;
                    }
                    id6 id6Var = gd6Var.f;
                    gd6Var.f = null;
                    gd6Var.a.a(new z55(zi8Var, id6Var, (byte) 8));
                }
            }
            ohb ohbVar = fhbVar.d;
            cd6 cd6Var3 = ohbVar.B0;
            if (cd6Var3 != null && cd6Var3 != cd6Var) {
                if (cd6Var3.n || gd6.a(cd6Var3)) {
                    if (cd6Var == null) {
                        ohb ohbVar2 = fhbVar.d;
                        dd6 dd6Var3 = ohbVar2.E0;
                        cd6 cd6Var4 = ohbVar2.B0;
                        if (cd6Var4 instanceof ev9) {
                            jd6 jd6Var2 = dd6Var3.e;
                            if (jd6Var2 != null) {
                            }
                        } else if (cd6Var4 instanceof xu9) {
                            gsb gsbVar2 = dd6Var3.c;
                            if (gsbVar2 == null) {
                                gsbVar2 = null;
                            }
                            if (gsbVar2 != null) {
                            }
                        } else {
                            dd6Var3.getClass();
                        }
                    }
                    fhbVar.d.B0.d();
                } else {
                    fhbVar.d.B0.h();
                }
                ohbVar = fhbVar.d;
                ohbVar.B0 = null;
            }
            if (cd6Var != null) {
                ohbVar.B0 = cd6Var;
            }
            gd6 gd6Var2 = gd6.E;
            if (gd6Var2 != null && (cj8Var = gd6Var2.a) != null && cj8Var.g()) {
                gd6Var2.a.b();
            }
            ohb ohbVar3 = fhbVar.d;
            nhb nhbVar = ohbVar3.A0;
            if (nhbVar != null) {
                nhbVar.release(null);
                ohbVar3 = fhbVar.d;
                ohbVar3.A0 = null;
            }
            m30 m30Var3 = ohbVar3.G0;
            if (m30Var3 != null) {
                m30Var3.c = null;
                m30Var3.b = null;
                m30Var3.a = false;
                m30Var3.e = null;
                m30Var3.f = null;
                m30Var3.d = null;
                m30Var3.m();
                ohbVar3 = fhbVar.d;
                ohbVar3.G0 = null;
            }
            if (ohbVar3.B0 == null) {
                cd6 cd6Var5 = cd6.N;
                if (cd6Var5 == null || !cd6Var5.i(inputGroupCall)) {
                    ohb ohbVar4 = fhbVar.d;
                    ohbVar4.B0 = cd6.g(fhbVar.c, ohbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    fhbVar.d.B0 = cd6.N;
                }
            }
            ohb ohbVar5 = fhbVar.d;
            ohbVar5.E0.a(ohbVar5.B0);
            ohb ohbVar6 = fhbVar.d;
            cd6 cd6Var6 = ohbVar6.B0;
            gd6 gd6Var3 = gd6.E;
            if (gd6Var3 == null) {
                gd6Var3 = new gd6();
                gd6.E = gd6Var3;
            }
            cj8 cj8Var3 = gd6Var3.a;
            if (cj8Var3 != null && cj8Var3.f()) {
                cj8 cj8Var4 = gd6Var3.a;
                if (cj8Var4.c != 0) {
                    if (gd6Var3.b != cd6Var6) {
                        cj8Var4.b();
                    }
                    ohb ohbVar7 = fhbVar.d;
                    ohbVar7.G0 = m30Var2;
                    m30Var2.a = false;
                    m30Var2.e = ohbVar7.z0;
                    m30Var2.f = ohbVar7.E0.getVideoTextureView();
                    ohb ohbVar8 = fhbVar.d;
                    m30 m30Var4 = ohbVar8.G0;
                    dd6 dd6Var4 = ohbVar8.E0;
                    dd6Var4.getClass();
                    m30Var4.d = null;
                    m30Var4.b = ohbVar8.B0;
                    dd6Var4.e(j2, m30Var4);
                    fhbVar.d.G0.m();
                }
            }
            gd6Var3.c = ohbVar6;
            gd6Var3.c(cd6Var6);
            cj8 cj8Var5 = gd6Var3.a;
            if (cj8Var5 == null || !cj8Var5.f()) {
                gd6Var3.a = ld3.b().h(gd6Var3);
            }
            ed6 ed6Var = gd6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = gd6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(ed6Var);
                }
                gd6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(ed6Var);
                }
            }
            gd6Var3.a.e();
            ohb ohbVar72 = fhbVar.d;
            ohbVar72.G0 = m30Var2;
            m30Var2.a = false;
            m30Var2.e = ohbVar72.z0;
            m30Var2.f = ohbVar72.E0.getVideoTextureView();
            ohb ohbVar82 = fhbVar.d;
            m30 m30Var42 = ohbVar82.G0;
            dd6 dd6Var42 = ohbVar82.E0;
            dd6Var42.getClass();
            m30Var42.d = null;
            m30Var42.b = ohbVar82.B0;
            dd6Var42.e(j2, m30Var42);
            fhbVar.d.G0.m();
        }
        this.S0.invalidate();
    }

    public final void M0() {
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if ((storyItem == null && xa8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = xa8Var.f();
        boolean z = xa8Var.e;
        if (f == null || !f.exists()) {
            V0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new ra((byte) 4, this, z));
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
                zd4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = gl.T0(parse);
                if (r11.b) {
                    if (T0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            U0();
                            return;
                        }
                        str2 = uri3;
                        T0 = q;
                        z = false;
                        if (z) {
                            oca.S(getAccountInstance(), null, null, parse, null, null, this.r1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            oca.S(getAccountInstance(), T0, str2, null, null, null, this.r1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = T0;
                if (z) {
                }
            }
        }
        parse = uri;
        String T02 = gl.T0(parse);
        if (r11.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void O0(long j, boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            w69 w69Var = this.p0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    ohb ohbVar = ((fhb) this.G1).d;
                    ohbVar.l1 = true;
                    ohbVar.U();
                    f87 f87Var = this.L3;
                    gl.r(f87Var);
                    gl.e3(f87Var, 100L);
                }
                L0(j);
                d1();
                w69Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                xa8 xa8Var = this.E1;
                if (xa8Var.a != null) {
                    zd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + xa8Var.a.id + " " + xa8Var.d());
                }
            } else {
                f0();
                w69Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                ohb ohbVar2 = ((fhb) this.G1).d;
                ohbVar2.I0 = false;
                ohbVar2.U();
            }
            this.U0.T(this.A1 ? 3 : 2);
            this.V0.T(this.A1 ? 2 : 0);
            this.W0.T(this.A1 ? 2 : 0);
            if (this.s1 || this.t1) {
                ebb ebbVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                fl6 fl6Var = ebbVar.m;
                ooc oocVar = (ooc) fl6Var.f(j2);
                if (oocVar == null) {
                    oocVar = new ooc(ebbVar.a, j2, ebbVar);
                    fl6Var.k(j2, oocVar);
                }
                oocVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            xa8 xa8Var = this.E1;
            xa8Var.b = null;
            xa8Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        ebb ebbVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            ebbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = ebbVar.x(j);
        if (x == null) {
            x = ebbVar.y(j);
        } else {
            z = false;
        }
        ebbVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        va8 va8Var = this.e1;
        if (j < 0) {
            TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-j));
            pf0 pf0Var = va8Var.b;
            pf0 pf0Var2 = va8Var.b;
            pf0Var.l(gl.B2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                pf0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(or7.d4);
            co2 co2Var = new co2(mutate, null);
            co2Var.x = true;
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            co2Var.h = M;
            co2Var.n = M2;
            pf0Var2.i(co2Var);
            return;
        }
        if (this.s1 && !z2) {
            va8Var.b.l(ue6.M0(2131745356, null), false);
            va8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            va8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(or7.d4);
            co2 co2Var2 = new co2(mutate2, null);
            co2Var2.x = true;
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            co2Var2.h = M3;
            co2Var2.n = M4;
            va8Var.b.i(co2Var2);
        }
        if (X1 != null) {
            va8Var.b.l(yw3.m(gl.B2(pw2.p(X1)), va8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            va8Var.b.l(null, false);
        }
    }

    public final void S0(float f, float f2, c8a c8aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != c8aVar) {
            this.b1 = c8aVar;
            if (c8aVar != null) {
                ImageReceiver imageReceiver = c8aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    ml mlVar = this.U0;
                    mlVar.d0 = null;
                    mlVar.a1.setShader(null);
                    mlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        xa8 xa8Var = this.E1;
        if (xa8Var.a != null) {
            ohb ohbVar = this.z0;
            if (ohbVar.f != null) {
                String b = xa8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131744490, null)), 500);
                    return;
                }
                w98 w98Var = new w98(this, ohbVar.f.getContext(), b, b, fg7.s1(this.s2).k5() && (!(this.t1 || rgc.C(this.r1)) || ae2.t0(this.t1 ? fg7.s1(this.s2).M0(Long.valueOf(-this.r1)) : null)), new bv0(this.r0, (byte) 5));
                this.P2 = w98Var;
                w98Var.Z1 = true;
                TL_stories.StoryItem storyItem = xa8Var.a;
                storyItem.dialogId = this.r1;
                w98Var.w2 = storyItem;
                w98Var.j2 = new th4((Object) this, (byte) 26);
                ((fhb) this.G1).h(w98Var);
            }
        }
    }

    public final void U0() {
        da8 da8Var = this.S0;
        d73 d73Var = this.r0;
        new p31(da8Var, d73Var).t(ue6.M0(2131743475, null), d73Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = ue6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
        hdVar.U = ue6.M0(2131746932, null);
        ((fhb) this.G1).h(hdVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            xa8 xa8Var = this.E1;
            if (xa8Var.a != null) {
                this.i3 = z;
                byte b = 0;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(xa8Var.a);
                ohb ohbVar = ((fhb) this.G1).d;
                ohbVar.p1 = z;
                ohbVar.U();
                if (!z) {
                    if (this.h3.getReactionsWindow() != null) {
                        this.h3.getReactionsWindow().e();
                    }
                    this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new o98(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j3, z ? 1.0f : 0.0f);
                this.h3.setTransitionProgress(this.j3);
                ofFloat.addUpdateListener(new i98(this, (byte) 1));
                ofFloat.addListener(new n98(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q53.g);
                ofFloat.start();
            }
        }
    }

    public final void X0(boolean z) {
        if (this.w0 == null) {
            kj5 kj5Var = new kj5(getContext(), 1);
            kj5Var.o(1.0f, -56.0f);
            this.w0 = kj5Var;
            kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.S0.addView(this.w0, vxe.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.w0.u(ue6.M0(z ? 2131744248 : 2131744098, null));
        this.w0.w();
    }

    public final void Y0() {
        if (this.w1) {
            return;
        }
        byte b = 1;
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                o76.i1(new cv0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            ohb ohbVar = this.z0;
            if (ohbVar != null) {
                ohbVar.k1 = true;
                ohbVar.U();
            }
            fg7.s1(this.s2).G0().a(this.r1, new k98(this, b));
            return;
        }
        q98 q98Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        gl.B3(i, q98Var, null);
        jx0.E.a();
        String r = this.r1 >= 0 ? rgc.r(fg7.s1(this.s2).X1(Long.valueOf(this.r1))) : "";
        boolean M3 = fg7.s1(this.s2).M3();
        d73 d73Var = this.r0;
        da8 da8Var = this.S0;
        (M3 ? new p31(da8Var, d73Var).Q(R.raw.star_premium_2, 36, gl.T2(ue6.a0(null, null, 2131743400, r))) : new p31(da8Var, d73Var).K(R.raw.star_premium_2, gl.T2(ue6.a0(null, null, 2131743400, r)), ue6.M0(2131743401, null), new e98(this, (byte) 11))).j();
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
        ya8 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        ohb ohbVar = this.z0;
        ohbVar.getClass();
        if (j != 0 && storyItem != null) {
            ohb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        ehb ehbVar = ohbVar.o0;
        if (ehbVar != null && (currentPeerView = ehbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            h31 J = new p31(this.S0, this.r0).J(R.raw.forward, ue6.M0(2131748226, null), ue6.M0(2131743191, null), 5000, false, new e98(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        fg7.s1(this.s2).r0(this.r1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.s2;
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        gl.e3(new gt0(this, fg7.s1(this.s2), j, !z, str, chat), 200L);
    }

    public final void b0() {
        ibb ibbVar = this.u0;
        ibbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(ibbVar, (byte) 1)).setDuration(150L).start();
        int M = gl.M(8.0f);
        ibb ibbVar2 = new ibb(getContext(), this.n1);
        this.u0 = ibbVar2;
        ibbVar2.setPadding(M, M, M, M);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, vxe.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (fg7.s1(this.s2).k5()) {
            File f = this.E1.f();
            if (f == null || !f.exists()) {
                V0();
                return;
            }
            w98 w98Var = this.P2;
            if (w98Var != null) {
                w98Var.dismiss();
            }
            gl.e3(new e98(this, (byte) 8), 120L);
        }
    }

    public final void c0(boolean z) {
        ValueAnimator valueAnimator = this.S3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T3, z ? 1.0f : 0.0f);
        this.S3 = ofFloat;
        ofFloat.addUpdateListener(new i98(this, (byte) 2));
        this.S3.addListener(new n98(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(q53.h);
        this.S3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, w8c.B0()))) goto L413;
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
    public final void c1(boolean z) {
        TL_stories.StoryItem storyItem;
        dbb dbbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        lhb lhbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        dbb dbbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        ddb ddbVar;
        ddb ddbVar2;
        ohb ohbVar;
        boolean z7;
        q98 q98Var;
        dbb dbbVar3;
        h31 h31Var;
        TL_stories.StoryItem storyItem5;
        dbb dbbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        cd6 cd6Var;
        TLRPC.MessageMedia messageMedia2;
        kj5 kj5Var;
        kj5 kj5Var2;
        xab xabVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        xa8 xa8Var;
        ta8 ta8Var;
        boolean z8;
        LinearLayout linearLayout;
        q98 q98Var2;
        byte b3;
        q98 q98Var3;
        j02 j02Var;
        fo2 fo2Var;
        fn7 fn7Var;
        xa8 xa8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        dbb dbbVar5;
        dbb dbbVar6;
        kj5 kj5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        xa8 xa8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        cd6 cd6Var2;
        boolean z12;
        ohb ohbVar2;
        cd6 cd6Var3;
        String str;
        cd6 cd6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        dbb dbbVar7;
        TLRPC.MessageMedia messageMedia3;
        xab xabVar2;
        if (this.l1.isEmpty() && this.m1.isEmpty()) {
            return;
        }
        this.L2 = true;
        xa8 xa8Var4 = this.E1;
        TL_stories.StoryItem storyItem12 = xa8Var4.a;
        dbb dbbVar8 = xa8Var4.b;
        String s = vbb.s();
        this.P0 = false;
        this.S2 = false;
        int i7 = this.z1;
        boolean z13 = this.J1;
        boolean z14 = this.K1;
        boolean z15 = this.L1;
        ohb ohbVar3 = this.z0;
        if (ohbVar3 == null || (xabVar2 = ohbVar3.O0) == null || xabVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(i7);
            int size = i7 - this.l1.size();
            dbbVar = (size < 0 || size >= this.m1.size()) ? null : (dbb) this.m1.get(size);
        } else {
            dbbVar = (i7 < 0 || i7 >= this.m1.size()) ? null : (dbb) this.m1.get(i7);
            int size2 = i7 - this.m1.size();
            storyItem = (size2 < 0 || size2 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.E1.c = null;
        if (dbbVar != null) {
            this.K1 = false;
            boolean z16 = dbbVar.J;
            this.L1 = z16;
            this.J1 = !z16;
            ml mlVar = this.U0;
            mlVar.B0 = false;
            mlVar.t1 = (short) 150;
            Bitmap bitmap = dbbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (dbbVar.s || dbbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                dbbVar7 = dbbVar;
                this.U0.Y(null, null, iq5.g(dbbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                dbbVar7 = dbbVar;
                this.U0.Y(null, null, iq5.g(dbbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            xa8 xa8Var5 = this.E1;
            xa8Var5.b = dbbVar7;
            xa8Var5.j = null;
            xa8Var5.i = null;
            xa8Var5.a = null;
            xa8Var5.d = false;
            xa8Var5.e = xa8Var5.j();
            TL_stories.StoryItem storyItem14 = xa8Var5.a;
            xa8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.Z0.d(null, wdb.a(dbbVar7.c), this.a1);
            this.K2 = false;
            this.J2 = false;
            this.I2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.J1 = false;
            this.K1 = false;
            this.L1 = false;
            if (storyItem13 == null) {
                ohb ohbVar4 = this.z0;
                if (ohbVar4 != null) {
                    ohbVar4.o(true);
                    return;
                }
                return;
            }
            dbb s2 = this.I1.s(this.r1, storyItem13);
            if (s2 != null) {
                this.K1 = true;
                ml mlVar2 = this.U0;
                mlVar2.B0 = false;
                mlVar2.t1 = this.Y0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    dbbVar2 = s2;
                    mlVar2.Z(null, null, iq5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    dbbVar2 = s2;
                    mlVar2.Z(null, null, iq5.g(str2), s, null, 0L, null, null, 0);
                }
                xa8 xa8Var6 = this.E1;
                xa8Var6.b = dbbVar2;
                xa8Var6.j = null;
                xa8Var6.i = null;
                xa8Var6.a = null;
                xa8Var6.d = false;
                xa8Var6.e = xa8Var6.j();
                TL_stories.StoryItem storyItem15 = xa8Var6.a;
                xa8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.Z0.d(null, wdb.a(dbbVar2.c), this.a1);
                this.E1.c = storyItem13;
                this.K2 = false;
                this.J2 = false;
                this.I2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && z77.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.r1;
                ml mlVar3 = this.U0;
                mlVar3.B0 = z3;
                mlVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.S2 = true;
                    fg7.s1(this.s2).O1().o(storyItem13.id, this.r1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? hq5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (hq5.z().F(iq5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.U0.Y(null, null, iq5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.U0.Y(null, null, iq5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? hq5.i(photo.sizes) : null;
                            ml mlVar4 = this.U0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                mlVar4.Z(iq5.g(str4), s, iq5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                mlVar4.Z(iq5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        ohb ohbVar5 = this.z0;
                        Drawable t = ((ohbVar5.O0 != null || ohbVar5.N0) && (lhbVar = ohbVar5.t0) != null && (imageReceiver = lhbVar.c) != null && lhbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.r1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = ud4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = hq5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.U0.Y(null, null, iq5.b(ebb.B(this.s2, storyItem13)), s.concat("_pframe"), iq5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.U0.f();
                            } else {
                                if (t == null) {
                                    t = hq5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = ud4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                ud4.v(800, photo2.sizes);
                                ml mlVar5 = this.U0;
                                iq5 i10 = iq5.i(v2, photo2);
                                z6 = z5;
                                mlVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.r1;
                this.Z0.c(z ? null : storyItem13, this.a1);
                this.E1.k(storyItem13);
                boolean z19 = (this.S2 || (storyItem3 = this.E1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.K2 = z19;
                this.I2 = z19;
                if (z19) {
                    z19 = this.E1.a() && this.E1.a.isPublic;
                    this.I2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.E1.a;
                    z19 = storyItem16.pinned || !vbb.w(this.s2, storyItem16);
                    this.I2 = z19;
                }
                this.J2 = z19;
                if (z19 && this.t1) {
                    TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    this.J2 = M0 != null && ae2.t0(M0);
                }
                if (this.K2) {
                    boolean z20 = this.t1;
                    int i11 = this.s2;
                    if (z20) {
                        TLRPC.Chat M02 = fg7.s1(i11).M0(Long.valueOf(-this.r1));
                        this.K2 = (M02 == null || ae2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = fg7.s1(i11).X1(Long.valueOf(this.r1));
                        this.K2 = (X1 == null || rgc.p(X1) == null || !this.E1.a.isPublic) ? false : true;
                    }
                }
                pt7.l0.c(new ft7(pt7.n(this.s2), this.r1, storyItem13.id, (byte) 1));
                storyItem4 = this.E1.a;
                if (storyItem4 != null && !z) {
                    this.z0.P0 = storyItem4.id;
                }
                this.z0.o0.A();
                this.O2 = true;
                if (!this.s1 || this.t1) {
                    i1(false);
                }
                xa8 xa8Var7 = this.E1;
                TL_stories.StoryItem storyItem17 = xa8Var7.a;
                dbb dbbVar9 = xa8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (dbbVar9 == null || (ddbVar = dbbVar9.c) == null) ? 0 : ddbVar.f) == (storyItem12 == null ? storyItem12.id : (dbbVar8 == null || (ddbVar2 = dbbVar8.c) == null) ? 0 : ddbVar2.f) && (dbbVar8 == null || storyItem17 == null || !TextUtils.equals(dbbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.K1 == z6 && this.J1 == z2 && this.L1 == z4)) ? false : true;
                ohbVar = this.z0;
                if (ohbVar != null && (cd6Var4 = ohbVar.B0) != null) {
                    i6 = this.F3;
                    groupCall = cd6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((dbbVar8 != null || (str = dbbVar8.e) == null || !str.equals(this.E1.c())) && (storyItem12 == null || (storyItem5 = this.E1.a) == null || storyItem12.id != storyItem5.id)) {
                            q98Var = this.R1;
                            if (q98Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(q98Var.getEditField().getText())) {
                                    ohb ohbVar6 = this.z0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.R1.getEditField().getText();
                                    ohbVar6.getClass();
                                    ohb.N(j2, storyItem12, text);
                                }
                                fv3 editField = this.R1.getEditField();
                                ohb ohbVar7 = this.z0;
                                long j3 = this.r1;
                                TL_stories.StoryItem storyItem18 = this.E1.a;
                                ohbVar7.getClass();
                                editField.setText(ohb.y(j3, storyItem18));
                                boolean z23 = this.E1.f;
                                q98 q98Var4 = this.R1;
                                if (z23) {
                                    q98Var4.G1(false, false, false);
                                } else {
                                    q98Var4.G1(true, true, false);
                                }
                            }
                            if (this.E1.f) {
                                F0();
                            }
                            this.a1.c();
                            this.M0 = 0L;
                            this.O0 = false;
                            dbbVar3 = this.E1.b;
                            if (dbbVar3 != null) {
                                y69 y69Var = this.e1.d;
                                if (y69Var != null) {
                                    y69Var.e(false, dbbVar3.h);
                                }
                                this.e1.a.invalidate();
                            } else if (!z22) {
                                this.e1.h = 0.0f;
                            }
                            da8 da8Var = this.S0;
                            h31Var = h31.x;
                            if (h31Var != null && h31Var.h == da8Var) {
                                h31Var.b();
                            }
                            this.A0.J();
                            g0();
                            z7 = true;
                        }
                        if (!z7 || (dbbVar8 != null && this.E1.b == null)) {
                            this.e1.setOnSubtitleClick(null);
                            this.F3 = 0;
                            R0(this.r1, false, this.E1.f);
                            dbbVar4 = this.E1.b;
                            if (dbbVar4 != null) {
                                charSequence2 = dbbVar4.J ? ue6.L0(2131750801) : vbb.u(this.e1.c[0], this.K1);
                            } else {
                                boolean A0 = A0();
                                xa8 xa8Var8 = this.E1;
                                if (A0) {
                                    TL_stories.StoryItem storyItem19 = xa8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = ue6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = ue6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        ohb ohbVar8 = this.z0;
                                        if (ohbVar8 != null && (xabVar = ohbVar8.O0) != null && (storyItem7 = this.E1.a) != null && xabVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new zn2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.e1.b(charSequence, z22);
                                    }
                                    kj5Var = this.v0;
                                    if (kj5Var != null) {
                                        kj5Var.f(false);
                                    }
                                    kj5Var2 = this.w0;
                                    if (kj5Var2 != null) {
                                        kj5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = xa8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.L0(2131748568));
                                        spannableStringBuilder.setSpan(new kc6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        ohb ohbVar9 = this.z0;
                                        if (ohbVar9 == null || (cd6Var = ohbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = cd6Var.s;
                                            i2 = 1;
                                            this.F3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) ue6.I(Math.max(i2, this.F3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = ue6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (xa8Var8.g() != null) {
                                            dcb g = this.E1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new zn2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                qc0 qc0Var = new qc0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(qc0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.s2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = fg7.s1(i12).X1(g.b);
                                                    qc0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) rgc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = fg7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    qc0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.E1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.e1.setOnSubtitleClick(new wy5(this, g, (byte) 18));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            uq3 uq3Var = new uq3();
                                            uq3Var.b = gl.M(1.5f);
                                            uq3Var.c = 5.0f;
                                            spannableString4.setSpan(uq3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) ue6.P(this.E1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.u1 || (storyItem6 = this.E1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = ue6.X(this.E1.a.date);
                                                String str6 = X;
                                                if (this.E1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    uq3 uq3Var2 = new uq3();
                                                    uq3Var2.b = gl.M(1.5f);
                                                    uq3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(uq3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) ue6.L0(2131751167));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                qc0 qc0Var2 = new qc0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(qc0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = bh3.n(this.E1.a.from_id);
                                                int i13 = this.s2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = fg7.s1(i13).X1(Long.valueOf(n));
                                                    qc0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) rgc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = fg7.s1(i13).M0(Long.valueOf(-n));
                                                    qc0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.e1.setOnSubtitleClick(new xy(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                uq3 uq3Var3 = new uq3();
                                                uq3Var3.b = gl.M(1.5f);
                                                uq3Var3.c = 5.0f;
                                                spannableString6.setSpan(uq3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) ue6.P(this.E1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    kj5Var = this.v0;
                                    if (kj5Var != null) {
                                    }
                                    kj5Var2 = this.w0;
                                    if (kj5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            kj5Var = this.v0;
                            if (kj5Var != null) {
                            }
                            kj5Var2 = this.w0;
                            if (kj5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        xa8 xa8Var9 = this.E1;
                        storyItem8 = xa8Var9.a;
                        if (storyItem12 == storyItem8 && dbbVar8 == xa8Var9.b) {
                        }
                        this.E1.l();
                        xa8Var = this.E1;
                        if ((!xa8Var.g || storyItem12 != xa8Var.a) && (ta8Var = this.G1) != null) {
                            ohb ohbVar10 = ((fhb) ta8Var).d;
                            ohbVar10.Z0 = false;
                            ohbVar10.U();
                        }
                        xa8 xa8Var10 = this.E1;
                        z8 = (xa8Var10.f || (ohbVar2 = this.z0) == null || (cd6Var3 = ohbVar2.B0) == null || !xa8Var10.i(cd6Var3.j()) || !this.z0.B0.e()) ? false : true;
                        if (z8 != this.w1) {
                            this.w1 = z8;
                            if (z8) {
                                p0();
                            }
                            if (this.W1 != null && (this.v1 || this.w1)) {
                                e1();
                            }
                            q98 q98Var5 = this.R1;
                            if (q98Var5 != null) {
                                q98Var5.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                                z12 = true;
                                this.R1.I2(true);
                            } else {
                                z12 = true;
                            }
                            h0(z12);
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
                            q98 q98Var6 = this.R1;
                            if (q98Var6 != null) {
                                q98Var6.setVisibility(8);
                            }
                            y98 y98Var = this.M1;
                            if (y98Var != null) {
                                y98Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.E0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.r1 < j ? fg7.s1(this.s2).M0(Long.valueOf(-this.r1)) : null;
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
                                if ((rgc.C(this.r1) || A0()) && (q98Var2 = this.R1) != null) {
                                    q98Var2.setVisibility(8);
                                } else if (!this.s1 && ((!this.t1 || (this.u1 && (ae2.q(M05) || ae2.s0(M05)))) && (q98Var3 = this.R1) != null)) {
                                    b3 = 0;
                                    q98Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            q98 q98Var7 = this.R1;
                            if (q98Var7 != null) {
                                q98Var7.setOnSendButtonLongClick(this.E1.f ? new h98(this, b3) : null);
                                q98 q98Var8 = this.R1;
                                boolean z24 = this.E1.f;
                                v0(true);
                                q98Var8.U1(z24);
                                this.R1.c2(this.E1.f && !v0(true) && (this.l2 || this.R1.X0), true);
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
                            q98 q98Var9 = this.R1;
                            if (q98Var9 != null) {
                                q98Var9.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                            }
                            y98 y98Var2 = this.M1;
                            if (y98Var2 != null) {
                                y98Var2.setVisibility((!this.s1 || this.E1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.Q2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (rgc.C(this.r1)) {
                                q0();
                                this.R2.setVisibility(0);
                            } else {
                                wb wbVar = this.R2;
                                if (wbVar != null) {
                                    wbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.E0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(A0() ? 8 : 0);
                            }
                        }
                        j02Var = this.S1;
                        if (j02Var != null) {
                            q98 q98Var10 = this.R1;
                            j02Var.setVisibility((q98Var10 == null || q98Var10.getVisibility() != 0 || this.E1.f) ? 8 : 0);
                        }
                        fo2Var = this.N1;
                        if (fo2Var != null) {
                            fo2Var.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.N1.a(this.B0.g0, false);
                            this.N1.setCount(this.B0.getUnreadMessagesCount());
                        }
                        fn7Var = this.Q1;
                        if (fn7Var != null) {
                            if (!this.S2) {
                                xa8 xa8Var11 = this.E1;
                                if (xa8Var11.f && (cd6Var2 = cd6.N) != null && xa8Var11.i(cd6Var2.j())) {
                                    i5 = 0;
                                    fn7Var.setVisibility(i5);
                                    fn7 fn7Var2 = this.Q1;
                                    cd6 cd6Var5 = cd6.N;
                                    fn7Var2.b(cd6Var5 == null && cd6Var5.r(), true);
                                    fn7 fn7Var3 = this.Q1;
                                    cd6 cd6Var6 = cd6.N;
                                    fn7Var3.a(cd6Var6 != null || cd6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            fn7Var.setVisibility(i5);
                            fn7 fn7Var22 = this.Q1;
                            cd6 cd6Var52 = cd6.N;
                            fn7Var22.b(cd6Var52 == null && cd6Var52.r(), true);
                            fn7 fn7Var32 = this.Q1;
                            cd6 cd6Var62 = cd6.N;
                            fn7Var32.a(cd6Var62 != null || cd6Var62.G, true);
                        }
                        if (this.P1 != null) {
                            this.O1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.P1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P1.getLayoutParams();
                            fn7 fn7Var4 = this.Q1;
                            int M = gl.M((fn7Var4 == null || fn7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.P1.setLayoutParams(layoutParams);
                            }
                        }
                        xa8Var2 = this.E1;
                        if (!xa8Var2.f || ((xa8Var2.h == null && xa8Var2.g() == null && this.E1.e() == null) || this.S2)) {
                            if (this.A1) {
                                ohb ohbVar11 = ((fhb) this.G1).d;
                                ohbVar11.L0 = false;
                                ohbVar11.U();
                                ta8 ta8Var2 = this.G1;
                                this.Z2 = false;
                                ((fhb) ta8Var2).e();
                            }
                            this.A0.setVisibility(8);
                        } else {
                            hcb hcbVar = this.A0.b0;
                            xa8 xa8Var12 = this.E1;
                            CharSequence charSequence3 = xa8Var12.h;
                            dcb g2 = xa8Var12.g();
                            dcb e = this.E1.e();
                            if (this.z0.Z0) {
                                xa8 xa8Var13 = this.E1;
                                if (!xa8Var13.g && (storyItem11 = xa8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    hcbVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                                    this.A0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            hcbVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                            this.A0.setVisibility(0);
                        }
                        storyItem9 = this.E1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.B0.q(this.r1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.B0.p(false, false);
                                    this.A3 = j;
                                    q98 q98Var11 = this.R1;
                                    if (q98Var11 != null) {
                                        q98Var11.Q(true);
                                        this.R1.K2();
                                        h0(true);
                                    }
                                }
                                this.B0.setVisibility(0);
                                this.S0.invalidate();
                                if (this.G1 != null && C0()) {
                                    ((fhb) this.G1).a(this.z1, this.r1);
                                }
                                z9 = this.t1;
                                ImageView imageView3 = this.D0;
                                boolean z25 = this.I2;
                                if (z9) {
                                    if (z25 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    y98 y98Var3 = this.F0;
                                    if (y98Var3 != null) {
                                        y98Var3.setVisibility(8);
                                    }
                                    this.t0.setVisibility((this.s1 || this.E1.f) ? 8 : 0);
                                    this.t0.getLayoutParams().width = gl.M(40.0f);
                                } else {
                                    if (z25 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    y98 y98Var4 = this.F0;
                                    if (y98Var4 != null) {
                                        y98Var4.setVisibility((!this.J2 || this.E1.f) ? 8 : 0);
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
                                            z77 z77Var = (z77) this.z0.O0.i.get(i4);
                                            if (z77Var != null && z77Var.e1() == i14) {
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
                                    w69 w69Var = this.p0;
                                    if (h) {
                                        w69Var.setVisibility(0);
                                        this.q0.setVisibility(8);
                                        b6 b6Var2 = this.o0;
                                        this.z0.getClass();
                                        b6Var2.setContentDescription(ue6.L0(!ohb.D1 ? 2131748057 : 2131743491));
                                    } else {
                                        w69Var.setVisibility(8);
                                        this.q0.setVisibility(0);
                                        this.o0.setContentDescription(ue6.L0(2131747869));
                                    }
                                    this.o0.setAlpha((1.0f - this.T3) * this.U2);
                                }
                                xa8 xa8Var14 = this.E1;
                                dbbVar5 = xa8Var14.b;
                                if (dbbVar5 == null) {
                                    this.s0.a(this.s1, dbbVar5, z21 && this.R3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = xa8Var14.a;
                                    afb afbVar = this.s0;
                                    boolean z26 = this.s1;
                                    if (storyItem21 != null) {
                                        afbVar.b(z26, storyItem21, z21 && this.R3);
                                    } else {
                                        afbVar.b(z26, null, z21 && this.R3);
                                    }
                                }
                                this.R3 = false;
                                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.g3 = false;
                                    TL_stories.StoryItem storyItem22 = this.E1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.u0.setReaction(null);
                                    } else {
                                        this.u0.setReaction(o99.d(reaction));
                                    }
                                }
                                dbbVar6 = this.E1.b;
                                if (dbbVar6 == null && dbbVar6.J) {
                                    m0();
                                    this.Z1.set(this.E1.b.c.x);
                                    this.Z1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.a2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.a2 = null;
                                    }
                                    edb edbVar = this.Z1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = edbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.h);
                                        this.a2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        edbVar.setAlpha(1.0f);
                                    }
                                } else if (this.Z1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.a2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.a2 = null;
                                    }
                                    if (z21 && this.Z1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.Z1.animate().alpha(0.0f).setDuration(180L).setInterpolator(q53.h).withEndAction(new e98(this, b2));
                                        this.a2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.Z1.setAlpha(0.0f);
                                        this.Z1.setVisibility(8);
                                    }
                                }
                                wa8 wa8Var = this.n1;
                                this.z0.getClass();
                                wa8Var.a(ohb.D1, false);
                                if (this.A1 && this.E1.a != null) {
                                    zd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                                }
                                if (this.s1) {
                                    v8a.d(this.s2, this.r1, this.E1.a);
                                }
                                pf0 pf0Var = this.e1.b;
                                xab xabVar3 = this.z0.O0;
                                pf0Var.setPadding(0, 0, (xabVar3 != null || xabVar3.g() == this.D1) ? 0 : gl.M(56.0f), 0);
                                fg7.s1(this.s2).j4.k(this.E1.a);
                                if (!z && !this.s1 && this.p3 == null && !wja.S && wja.T) {
                                    e98 e98Var = new e98(this, (byte) 3);
                                    this.p3 = e98Var;
                                    gl.e3(e98Var, 500L);
                                }
                                kj5Var3 = this.w0;
                                if ((kj5Var3 != null || !kj5Var3.W) && this.E1.h()) {
                                    this.z0.getClass();
                                    if (ohb.D1) {
                                        i3 = 0;
                                        if (fg7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            gl.r(this.G3);
                                            gl.e3(this.G3, 250L);
                                        }
                                        imageView = this.m0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!A0() || B0() || ((xa8Var3 = this.E1) != null && xa8Var3.e)) ? i3 : 8);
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
                            ((fhb) this.G1).a(this.z1, this.r1);
                        }
                        z9 = this.t1;
                        ImageView imageView32 = this.D0;
                        boolean z252 = this.I2;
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
                        xa8 xa8Var142 = this.E1;
                        dbbVar5 = xa8Var142.b;
                        if (dbbVar5 == null) {
                        }
                        this.R3 = false;
                        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        dbbVar6 = this.E1.b;
                        if (dbbVar6 == null) {
                        }
                        if (this.Z1 != null) {
                        }
                        wa8 wa8Var2 = this.n1;
                        this.z0.getClass();
                        wa8Var2.a(ohb.D1, false);
                        if (this.A1) {
                            zd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                        }
                        if (this.s1) {
                        }
                        pf0 pf0Var2 = this.e1.b;
                        xab xabVar32 = this.z0.O0;
                        pf0Var2.setPadding(0, 0, (xabVar32 != null || xabVar32.g() == this.D1) ? 0 : gl.M(56.0f), 0);
                        fg7.s1(this.s2).j4.k(this.E1.a);
                        if (!z) {
                            e98 e98Var2 = new e98(this, (byte) 3);
                            this.p3 = e98Var2;
                            gl.e3(e98Var2, 500L);
                        }
                        kj5Var3 = this.w0;
                        if (kj5Var3 != null) {
                        }
                        this.z0.getClass();
                        if (ohb.D1) {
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
                if (dbbVar8 != null) {
                }
                q98Var = this.R1;
                if (q98Var != null) {
                }
                if (this.E1.f) {
                }
                this.a1.c();
                this.M0 = 0L;
                this.O0 = false;
                dbbVar3 = this.E1.b;
                if (dbbVar3 != null) {
                }
                da8 da8Var2 = this.S0;
                h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.b();
                }
                this.A0.J();
                g0();
                z7 = true;
                if (z7) {
                }
                this.e1.setOnSubtitleClick(null);
                this.F3 = 0;
                R0(this.r1, false, this.E1.f);
                dbbVar4 = this.E1.b;
                if (dbbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                kj5Var = this.v0;
                if (kj5Var != null) {
                }
                kj5Var2 = this.w0;
                if (kj5Var2 != null) {
                }
                xa8 xa8Var92 = this.E1;
                storyItem8 = xa8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.E1.l();
                xa8Var = this.E1;
                if (!xa8Var.g) {
                }
                ohb ohbVar102 = ((fhb) ta8Var).d;
                ohbVar102.Z0 = false;
                ohbVar102.U();
                xa8 xa8Var102 = this.E1;
                if (xa8Var102.f) {
                }
                if (z8 != this.w1) {
                }
                linearLayout = this.W1;
                if (linearLayout != null) {
                }
                if (this.S2) {
                }
                j02Var = this.S1;
                if (j02Var != null) {
                }
                fo2Var = this.N1;
                if (fo2Var != null) {
                }
                fn7Var = this.Q1;
                if (fn7Var != null) {
                }
                if (this.P1 != null) {
                }
                xa8Var2 = this.E1;
                if (xa8Var2.f) {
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
                boolean z2522 = this.I2;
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
                xa8 xa8Var1422 = this.E1;
                dbbVar5 = xa8Var1422.b;
                if (dbbVar5 == null) {
                }
                this.R3 = false;
                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                if (z7) {
                }
                dbbVar6 = this.E1.b;
                if (dbbVar6 == null) {
                }
                if (this.Z1 != null) {
                }
                wa8 wa8Var22 = this.n1;
                this.z0.getClass();
                wa8Var22.a(ohb.D1, false);
                if (this.A1) {
                }
                if (this.s1) {
                }
                pf0 pf0Var22 = this.e1.b;
                xab xabVar322 = this.z0.O0;
                pf0Var22.setPadding(0, 0, (xabVar322 != null || xabVar322.g() == this.D1) ? 0 : gl.M(56.0f), 0);
                fg7.s1(this.s2).j4.k(this.E1.a);
                if (!z) {
                }
                kj5Var3 = this.w0;
                if (kj5Var3 != null) {
                }
                this.z0.getClass();
                if (ohb.D1) {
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
        xa8 xa8Var72 = this.E1;
        TL_stories.StoryItem storyItem172 = xa8Var72.a;
        dbb dbbVar92 = xa8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (dbbVar92 == null || (ddbVar = dbbVar92.c) == null) ? 0 : ddbVar.f) == (storyItem12 == null ? storyItem12.id : (dbbVar8 == null || (ddbVar2 = dbbVar8.c) == null) ? 0 : ddbVar2.f)) {
        }
        if (z21) {
        }
        ohbVar = this.z0;
        if (ohbVar != null) {
            i6 = this.F3;
            groupCall = cd6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (dbbVar8 != null) {
        }
        q98Var = this.R1;
        if (q98Var != null) {
        }
        if (this.E1.f) {
        }
        this.a1.c();
        this.M0 = 0L;
        this.O0 = false;
        dbbVar3 = this.E1.b;
        if (dbbVar3 != null) {
        }
        da8 da8Var22 = this.S0;
        h31Var = h31.x;
        if (h31Var != null) {
        }
        this.A0.J();
        g0();
        z7 = true;
        if (z7) {
        }
        this.e1.setOnSubtitleClick(null);
        this.F3 = 0;
        R0(this.r1, false, this.E1.f);
        dbbVar4 = this.E1.b;
        if (dbbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        kj5Var = this.v0;
        if (kj5Var != null) {
        }
        kj5Var2 = this.w0;
        if (kj5Var2 != null) {
        }
        xa8 xa8Var922 = this.E1;
        storyItem8 = xa8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.E1.l();
        xa8Var = this.E1;
        if (!xa8Var.g) {
        }
        ohb ohbVar1022 = ((fhb) ta8Var).d;
        ohbVar1022.Z0 = false;
        ohbVar1022.U();
        xa8 xa8Var1022 = this.E1;
        if (xa8Var1022.f) {
        }
        if (z8 != this.w1) {
        }
        linearLayout = this.W1;
        if (linearLayout != null) {
        }
        if (this.S2) {
        }
        j02Var = this.S1;
        if (j02Var != null) {
        }
        fo2Var = this.N1;
        if (fo2Var != null) {
        }
        fn7Var = this.Q1;
        if (fn7Var != null) {
        }
        if (this.P1 != null) {
        }
        xa8Var2 = this.E1;
        if (xa8Var2.f) {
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
        boolean z25222 = this.I2;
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
        xa8 xa8Var14222 = this.E1;
        dbbVar5 = xa8Var14222.b;
        if (dbbVar5 == null) {
        }
        this.R3 = false;
        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
        if (z7) {
        }
        dbbVar6 = this.E1.b;
        if (dbbVar6 == null) {
        }
        if (this.Z1 != null) {
        }
        wa8 wa8Var222 = this.n1;
        this.z0.getClass();
        wa8Var222.a(ohb.D1, false);
        if (this.A1) {
        }
        if (this.s1) {
        }
        pf0 pf0Var222 = this.e1.b;
        xab xabVar3222 = this.z0.O0;
        pf0Var222.setPadding(0, 0, (xabVar3222 != null || xabVar3222.g() == this.D1) ? 0 : gl.M(56.0f), 0);
        fg7.s1(this.s2).j4.k(this.E1.a);
        if (!z) {
        }
        kj5Var3 = this.w0;
        if (kj5Var3 != null) {
        }
        this.z0.getClass();
        if (ohb.D1) {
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
        if (fg7.s1(this.s2).x2()) {
            i5.b(this.s2);
            return;
        }
        int i = wja.b0;
        if (i <= 0 || !this.a3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        wja.b0 = i2;
        wja.Q(i2);
        hd hdVar = new hd(0, this.r0, getContext());
        hdVar.setTitle(ue6.M0(2131744529, null));
        hdVar.m(ue6.M0(2131744530, null));
        String M0 = ue6.M0(2131746459, null);
        sd sdVar = new sd(runnable, (byte) 15);
        hdVar.m0 = M0;
        hdVar.n0 = sdVar;
        String M02 = ue6.M0(2131752562, null);
        bt7 bt7Var = new bt7((byte) 28);
        hdVar.o0 = M02;
        hdVar.p0 = bt7Var;
        hdVar.show();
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
        int max = (int) (Math.max(gl.c1().x, gl.c1().y) / gl.p);
        String n = nf4.n(max, max, "_");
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
            ((h89) arrayList.get(i6)).b(false);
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
                    Q0((dbb) arrayList14.get(i - arrayList2.size()), imageReceiver, n);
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
                    dbb s = this.I1.s(j, storyItem3);
                    if (s != null) {
                        Q0(s, imageReceiver, n);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !z77.J4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(iq5.g(str4), n.concat("_pframe"), iq5.g(storyItem3.firstFramePath), n, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = n;
                                imageReceiver.Z(iq5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                n = str5;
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
                                TLRPC.PhotoSize x = ud4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                iq5 b = iq5.b(ebb.B(this.s2, storyItem3));
                                String concat = n.concat("_pframe");
                                iq5 c = iq5.c(x, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.Y(b, concat, c, n, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize x2 = ud4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    ud4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, iq5.i(x2, photo), n, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !z77.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = ebb.B(this.s2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = ud4.H(this.s2).G(storyItem);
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
                            sb2.append(URLEncoder.encode(ud4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + ud4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (wr3.d()) {
                                            ud4.H(this.s2).Z(B, storyItem, 1, 1);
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
                                h89 h89Var = new h89(this);
                                h89Var.e(o99.d(tL_mediaAreaSuggestedReaction.reaction));
                                h89Var.b(this.Q0);
                                arrayList10 = arrayList5;
                                arrayList10.add(h89Var);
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
        fhb fhbVar = (fhb) this.G1;
        ohb ohbVar = fhbVar.d;
        if (wja.j() && wja.b()) {
            boolean z2 = ohbVar.H0;
            ArrayList arrayList17 = ohbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((nhb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                nhb nhbVar = new nhb(ohbVar, ohbVar.D0, ohbVar.C0);
                nhbVar.setOnSeekUpdate(new pdb((Object) fhbVar, (Object) nhbVar, (byte) 7));
                nhbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                nhbVar.document = document;
                if (document != null) {
                    ef4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = ef4.I;
                }
                nhbVar.preparePlayer(uri, ohb.D1, ohb.B1);
                arrayList17.add(nhbVar);
                if (arrayList17.size() > 2) {
                    ((nhb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cd6 cd6Var;
        int i3 = or7.y5;
        ohb ohbVar = this.z0;
        boolean z = false;
        if (i == i3 || (i == or7.A5 && ohbVar.O0 == objArr[0])) {
            ta8 ta8Var = this.G1;
            if (ta8Var == null || !((fhb) ta8Var).d.H0) {
                if (this.A1) {
                    h1();
                    if (this.q1 == 0) {
                        if (this.u2) {
                            return;
                        }
                        this.u2 = true;
                        ((fhb) this.G1).j();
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
                TL_stories.PeerStories peerStories = ohbVar.Q0;
                if (peerStories != null) {
                    this.I1.U(peerStories, true);
                } else {
                    long j = this.r1;
                    if (j != 0) {
                        ebb ebbVar = this.I1;
                        TL_stories.PeerStories x = ebbVar.x(j);
                        if (x == null) {
                            x = ebbVar.y(j);
                            z = true;
                        }
                        ebbVar.U(x, z);
                    }
                }
                a8 a8Var = this.i1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.I1.L(this.r1) && this.E1.e && !wja.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.n3) {
            c1(false);
            return;
        }
        if (i == or7.l4) {
            this.A0.b0.invalidate();
            return;
        }
        if (i == or7.G5) {
            h0(true);
            return;
        }
        if (i == or7.c3) {
            vx n = fg7.s1(this.s2).O1().n();
            if (n == null || !n.a(this.s2, 1) || this.G1 == null) {
                return;
            }
            cv0 cv0Var = new cv0(this, (byte) 9);
            Context X = gl.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((fhb) this.G1).h(new o76(n.b(), this.s2, null, X, cv0Var));
            return;
        }
        if (i == or7.j3) {
            TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
            boolean z2 = this.r1 >= 0 && !dgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.v1 == z2 && this.x1 == bh3.j(P2)) {
                return;
            }
            this.v1 = z2;
            this.x1 = bh3.j(P2);
            c1(false);
            h0(true);
            return;
        }
        if (i == or7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                c1(false);
                return;
            }
            return;
        }
        if (i != or7.F2) {
            if (i == or7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (ohbVar == null || (cd6Var = ohbVar.B0) == null || cd6Var.j() != longValue) {
            return;
        }
        c1(false);
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.Q(true);
            this.R1.I2(true);
            h0(true);
        }
        l98 l98Var = this.B0;
        if (l98Var != null) {
            cd6 cd6Var2 = l98Var.Q;
            if (l98Var.I != (cd6Var2 != null ? cd6Var2.m() : 0L)) {
                l98Var.e.O(true);
            }
        }
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gx1 gx1Var;
        Canvas canvas2;
        gn gnVar;
        gn gnVar2;
        j1();
        if (this.t1 && (gnVar2 = this.G0) != null) {
            gnVar2.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        if (this.t1 && (gnVar = this.H0) != null) {
            gnVar.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        y98 y98Var = this.t0;
        if (z) {
            float measuredWidth = (y98Var.getMeasuredWidth() / 2.0f) + y98Var.getX() + linearLayout.getX();
            float measuredHeight = (y98Var.getMeasuredHeight() / 2.0f) + y98Var.getY() + linearLayout.getY();
            int M = gl.M(24.0f);
            float f = M / 2.0f;
            float S1 = gl.S1(this.m3, measuredWidth - f, q53.g.getInterpolation(this.l3));
            float S12 = gl.S1(this.n3, measuredHeight - f, this.l3);
            int V1 = gl.V1(this.l3, this.o3, M);
            if (this.f3) {
                vl vlVar = this.e3;
                if (vlVar != null) {
                    float f2 = V1;
                    vlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (y98Var.getMeasuredWidth() / 2.0f) + y98Var.getX() + linearLayout.getX();
            float measuredHeight2 = (y98Var.getMeasuredHeight() / 2.0f) + y98Var.getY() + linearLayout.getY();
            int M2 = gl.M(120.0f);
            if (this.f3) {
                xl xlVar = this.c3;
                if (xlVar != null) {
                    float f4 = M2 / 2.0f;
                    xlVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
                float f5 = M2;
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
        q98 q98Var = this.R1;
        if (q98Var != null) {
            gx1 gx1Var2 = q98Var.n2;
            gx1 gx1Var3 = q98Var.o2;
            if (q98Var.getAlpha() == 0.0f || (gx1Var = q98Var.f1) == null || gx1Var.getParent() == null || q98Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(q98Var.f1.getX() + gx1Var2.getX() + gx1Var3.getX() + q98Var.getX(), q98Var.f1.getY() + gx1Var2.getY() + gx1Var3.getY() + q98Var.getY());
            if (q98Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, q98Var.getMeasuredWidth(), q98Var.getMeasuredHeight(), (int) (q98Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            q98Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        g25 g25Var;
        float M;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        q98 q98Var = this.R1;
        Paint paint = this.d2;
        y98 y98Var = this.t0;
        wa8 wa8Var = this.n1;
        if (view == q98Var) {
            float f = this.g2;
            xa8 xa8Var = this.E1;
            if (f > 0.0f && !xa8Var.f) {
                wa8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wa8Var.l);
            }
            RectF rectF = wa8Var.h;
            RectF rectF2 = wa8Var.i;
            RectF rectF3 = wa8Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + gl.M(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float M2 = gl.M(40.0f);
            if (xa8Var.f) {
                M = gl.M(46.0f);
                M2 = gl.M(46.0f);
                fn7 fn7Var = this.Q1;
                if (fn7Var != null && fn7Var.getVisibility() == 0) {
                    M2 += gl.M(46.0f);
                }
            } else {
                if (this.I2) {
                    M2 += gl.M(46.0f);
                }
                if (this.J2 && this.t1) {
                    M2 += gl.M(46.0f);
                }
                if (y98Var != null && y98Var.getVisibility() == 0) {
                    M2 = (M2 - gl.M(40.0f)) + y98Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(gl.M(10.0f) + M, ((this.R1.getY() + this.R1.getMeasuredHeight()) - gl.M(5.0f)) - gl.M(38.0f), (getMeasuredWidth() - gl.M(10.0f)) - M2, (this.R1.getY() + this.R1.getMeasuredHeight()) - gl.M(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * M);
            this.R1.getEditField().setTranslationY(nf4.A(1.0f, this.g2, -gl.M(2.0f), this.R1.getMeasuredHeight() > gl.M(50.0f) ? ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - gl.M(50.0f))) + 0.0f : 0.0f));
            float M3 = gl.M(50.0f) / 2.0f;
            gl.W1(this.g2, rectF2, wa8Var.h, rectF3);
            ul0 ul0Var = this.b2;
            if (ul0Var != null) {
                ul0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                ul0Var.s(M3);
                ul0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                ul0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (q98Var != null && q98Var.V0(view)) {
                float M4 = gl.M(30.0f);
                RectF rectF4 = wa8Var.k;
                RectF rectF5 = wa8Var.k;
                rectF4.set(0.0f, view.getY() + gl.M(1.0f), getWidth(), gl.M(20.0f) + getHeight());
                this.Q3.rewind();
                this.Q3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.Q3);
                ul0 ul0Var2 = this.c2;
                if (ul0Var2 != null) {
                    ul0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    ul0Var2.t(M4, M4, M4, M4);
                    ul0Var2.setAlpha(or7.d4);
                    ul0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.V1 || this.R1 == null) {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (y98Var.getY() + (-(r2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - gl.M(18.0f));
                } else {
                    da8 da8Var = this.S0;
                    if (view == da8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (g25Var = this.w3) != null && !g25Var.r) {
                        RecordingCanvas i = g25Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(yn2.f(0.2f, -16777216, -1));
                        i.translate(da8Var.getX(), da8Var.getY());
                        view.draw(i);
                        g25Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - gl.M(18.0f));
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
        va8 va8Var = this.e1;
        bc0 bc0Var = this.d1;
        if (j >= 0) {
            this.s1 = j == dgc.h(this.s2).e();
            TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(this.r1));
            TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
            this.v1 = !dgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.x1 = bh3.j(P2);
            bc0Var.q(X1);
            va8Var.a.getImageReceiver().U(X1, bc0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (this.I1.g(j)) {
                this.r3 = true;
            } else {
                boolean z = r11.a;
            }
            TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
            boolean V = ae2.V(M0);
            this.u1 = !V;
            if (!V && fg7.s1(this.s2).N0(-this.r1) == null) {
                vi7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            this.v1 = this.u1 && !ae2.q(M0);
            this.x1 = fg7.s1(this.s2).M1(this.r1);
            bc0Var.p(M0);
            va8Var.a.getImageReceiver().U(M0, bc0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            ebb ebbVar = this.I1;
            long j2 = this.r1;
            fl6 fl6Var = ebbVar.m;
            ooc oocVar = (ooc) fl6Var.f(j2);
            if (oocVar == null) {
                oocVar = new ooc(ebbVar.a, j2, ebbVar);
                fl6Var.k(j2, oocVar);
            }
            oocVar.b(true);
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
        da8 da8Var = this.S0;
        ohb ohbVar = this.z0;
        int i2 = 8;
        xa8 xa8Var = this.E1;
        if (z2) {
            r0();
            if (this.R1 == null && (this.u1 || xa8Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat M02 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                q98 q98Var = this.R1;
                if (xa8Var.f || (!A0() && this.u1 && (ae2.q(M02) || ae2.s0(M02)))) {
                    i2 = 0;
                }
                q98Var.setVisibility(i2);
                q98 q98Var2 = this.R1;
                boolean z3 = xa8Var.f;
                v0(true);
                q98Var2.U1(z3);
                this.R1.c2(xa8Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                fv3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = xa8Var.a;
                ohbVar.getClass();
                editField.setText(ohb.y(j3, storyItem));
                this.R1.M1(this.s2, this.r1);
                this.R1.D2(M02, null);
            }
            gn gnVar = this.G0;
            d73 d73Var = this.r0;
            if (gnVar == null) {
                gn gnVar2 = new gn(false, false, false);
                this.G0 = gnVar2;
                y98 y98Var = this.t0;
                gnVar2.setCallback(y98Var);
                this.G0.u(d73Var.i(etb.G6));
                this.G0.w(gl.M(14.0f));
                this.I0 = new lm(y98Var);
            }
            y98 y98Var2 = this.F0;
            if (y98Var2 != null && this.H0 == null) {
                gn gnVar3 = new gn(false, false, false);
                this.H0 = gnVar3;
                gnVar3.setCallback(y98Var2);
                this.H0.u(d73Var.i(etb.G6));
                this.H0.w(gl.M(14.0f));
                this.J0 = new lm(y98Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            da8Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z4 = xa8Var.f;
            y98 y98Var3 = this.M1;
            if (z4) {
                y98Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                y98Var3.setVisibility(0);
                q98 q98Var3 = this.R1;
                if (q98Var3 != null) {
                    q98Var3.setVisibility(8);
                }
            }
            q98 q98Var4 = this.R1;
            if (q98Var4 != null) {
                boolean z5 = xa8Var.f;
                v0(true);
                q98Var4.U1(z5);
                this.R1.c2(xa8Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ohbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (ohbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ohbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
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
            da8Var.invalidate();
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
                this.W1.setVisibility(((!this.v1 || xa8Var.f) && !this.w1) ? 8 : 0);
            }
            edb edbVar = this.Z1;
            if (edbVar != null) {
                edbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            q98 q98Var5 = this.R1;
            if (q98Var5 != null) {
                q98Var5.setVisibility((A0() || rgc.C(this.r1)) ? 8 : 0);
                q98 q98Var6 = this.R1;
                boolean z6 = xa8Var.f;
                v0(true);
                q98Var6.U1(z6);
                this.R1.c2(xa8Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                fv3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                ohbVar.getClass();
                editField2.setText(ohb.y(j4, storyItem2));
                this.R1.M1(this.s2, this.r1);
                TLRPC.UserFull Y1 = fg7.s1(this.s2).Y1(this.r1);
                if (Y1 != null) {
                    this.R1.D2(null, Y1);
                } else {
                    fg7.s1(this.s2).f3(fg7.s1(this.s2).X1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            y98 y98Var4 = this.M1;
            if (y98Var4 != null) {
                y98Var4.setVisibility(8);
            }
            da8Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        boolean z = this.w1;
        TextView textView = this.X1;
        if (z) {
            if (textView != null) {
                textView.setText(ue6.M0(2131748566, null));
            }
            TextView textView2 = this.Y1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(ue6.M0(this.u1 ? 2131744306 : 2131744134, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(ue6.M0(2131744133, null));
        }
    }

    public final void f0() {
        ha8 ha8Var = this.A0;
        if (ha8Var.W.w()) {
            ha8Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        ohb ohbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((dbb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ohbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(ohbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (ohbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ohbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = ohbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !ohbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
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
            ((fhb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var == null || this.s3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(ohb.B1 - 0.2f) < 0.05f) {
                this.t3.setSubtext(ue6.M0(2131743213, null));
            } else if (Math.abs(ohb.B1 - 0.5f) < 0.05f) {
                this.t3.setSubtext(ue6.M0(2131743215, null));
            } else if (Math.abs(ohb.B1 - 1.0f) < 0.05f) {
                this.t3.setSubtext(ue6.M0(2131743216, null));
            } else if (Math.abs(ohb.B1 - 1.5f) < 0.05f) {
                this.t3.setSubtext(ue6.M0(2131743217, null));
            } else {
                float abs = Math.abs(ohb.B1 - 2.0f);
                a8 a8Var2 = this.t3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(ue6.M0(2131743214, null));
                } else {
                    a8Var2.setSubtext(ue6.a0(null, null, 2131743218, yta.a(ohb.B1).concat("x")));
                }
            }
        }
        this.s3.E0(z, ohb.B1);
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
        da8 da8Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(da8Var.getWidth(), da8Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public ebb getStoriesController() {
        return fg7.s1(this.s2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.t2, this.l1.size()) + this.m1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.l1;
    }

    public final void h0(boolean z) {
        if (this.R1 != null && this.V2 && this.Q0) {
            e98 e98Var = this.E3;
            gl.r(e98Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.Q(true);
            boolean z2 = this.v1;
            xa8 xa8Var = this.E1;
            if ((z2 && !xa8Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.W1(" ", z);
                return;
            }
            if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.W1(m4b.T0(ue6.a0(null, null, 2131743568, ue6.E(this.x1, ','))), z);
                return;
            }
            if (!xa8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.a3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.R1.getEditField().getPaint().measureText(ue6.a0(null, null, 2131744532, String.format(locale, "%02d:%02d", 99, 99)));
                    this.R1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.R1.getEditField().getMeasuredWidth();
                    q98 q98Var = this.R1;
                    if (f >= measuredWidth) {
                        String a0 = ue6.a0(null, null, 2131744532, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        q98Var.e = a0;
                        q98Var.f = format;
                        q98Var.z2(z);
                    } else {
                        q98Var.W1(ue6.a0(null, null, 2131744533, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    gl.e3(e98Var, 1000L);
                    return;
                }
            }
            this.a3 = false;
            this.R1.setEnabled(true);
            boolean z3 = xa8Var.f;
            q98 q98Var2 = this.R1;
            if (!z3) {
                q98Var2.W1(ue6.M0(this.u1 ? 2131745964 : 2131745969, null), z);
                return;
            }
            long starsPrice = q98Var2.getStarsPrice();
            q98 q98Var3 = this.R1;
            if (starsPrice <= 0) {
                q98Var3.W1(ue6.M0(2131751962, null), z);
                return;
            }
            q98Var3.W1(m4b.Z0(false, ue6.a0(null, null, 2131751961, ue6.E((int) starsPrice, ',')), this.R1.j7), z);
            zn2 zn2Var = this.R1.j7[0];
            if (zn2Var != null) {
                zn2Var.H = 0.9f;
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        xab xabVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        ohb ohbVar = this.z0;
        if (!ohbVar.N0) {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (xabVar = ohbVar.O0) != null) {
                if (xabVar instanceof rab) {
                    arrayList3.clear();
                    ArrayList E = fg7.s1(this.s2).O1().E(this.r1);
                    String str = ((rab) ohbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            dbb dbbVar = (dbb) E.get(i2);
                            ddb ddbVar = dbbVar.c;
                            if (ddbVar != null && !ddbVar.g && TextUtils.equals(ddbVar.K0, str)) {
                                arrayList3.add(dbbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    z77 f = ohbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ohbVar.O0 != null) {
                while (i < ohbVar.O0.i.size()) {
                    arrayList.add(((z77) ohbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ohbVar.Q0;
                if (peerStories == null || bh3.n(peerStories.peer) != this.r1) {
                    x = this.I1.x(this.r1);
                    this.k1 = x;
                    if (x == null) {
                        x = this.I1.y(this.r1);
                        this.k1 = x;
                    }
                } else {
                    x = ohbVar.Q0;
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
        } else if (!ohbVar.S0) {
            arrayList.add(ohbVar.T0);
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
            a99 a99Var = this.h3;
            if (i > 0) {
                gl.u1(a99Var.getReactionsWindow().c);
                return true;
            }
            a99Var.getReactionsWindow().d();
            return true;
        }
        ba8 ba8Var = this.Z0;
        if (ba8Var != null) {
            kj5 kj5Var = ba8Var.c;
            if (kj5Var != null) {
                kj5Var.f(true);
                ba8Var.c = null;
            }
            ba8Var.b = null;
            ba8Var.invalidate();
            ba8Var.b(false);
        }
        ha8 ha8Var = this.A0;
        if (ha8Var.W.w()) {
            ha8Var.W.e(false);
            return true;
        }
        kj5 kj5Var2 = this.v0;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        kj5 kj5Var3 = this.w0;
        if (kj5Var3 != null) {
            kj5Var3.f(true);
        }
        lj5 lj5Var = this.M2;
        if (lj5Var != null) {
            lj5Var.a();
        }
        sa8 sa8Var = this.j1;
        if (sa8Var != null && sa8Var.a) {
            sa8Var.a();
            return true;
        }
        q98 q98Var = this.R1;
        if (q98Var != null && q98Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = ue6.M0(2131751352, null);
                hdVar.U = ue6.M0(2131751353, null);
            } else {
                hdVar.S = ue6.M0(2131751349, null);
                hdVar.U = ue6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ue6.M0(2131751351, null), new c98(this, b));
            alertDialog$Builder.g(ue6.M0(2131751728, null), null);
            ((fhb) this.G1).h(hdVar);
            return true;
        }
        a99 a99Var2 = this.V1;
        if (a99Var2 != null && a99Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        q98 q98Var2 = this.R1;
        if (q98Var2 != null && q98Var2.U0()) {
            int i2 = this.o2;
            q98 q98Var3 = this.R1;
            if (i2 > 0) {
                gl.u1(q98Var3.getEmojiView());
                return true;
            }
            q98Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < gl.M(20.0f)) {
            if (ha8Var.getVisibility() != 0 || ha8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            ha8Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
        q98 q98Var4 = this.R1;
        if (q98Var4 != null) {
            long j = this.r1;
            TL_stories.StoryItem storyItem = this.E1.a;
            Editable editText = q98Var4.getEditText();
            this.z0.getClass();
            ohb.N(j, storyItem, editText);
        }
        gl.u1(this.R1);
        return true;
    }

    public final void i1(boolean z) {
        int i;
        a02 a02Var;
        boolean z2;
        int i2;
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem == null) {
            storyItem = xa8Var.c;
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
            ohb ohbVar = this.z0;
            y98 y98Var = this.t0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.q2.setText(ohbVar.O0 == null ? ue6.M0(2131747841, null) : ue6.M0(2131747840, null));
                    this.q2.setTranslationX(gl.M(16.0f));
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
                        TLObject b2 = fg7.s1(this.s2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.r2.b(i5, this.s2, b2);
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
                        a02Var = this.r2;
                        if (i6 >= i) {
                            break;
                        }
                        a02Var.b(i6, this.s2, null);
                        i6++;
                    }
                    a02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        zn2 zn2Var = new zn2(R.drawable.mini_views_likes, 0);
                        zn2Var.y = -53704;
                        zn2Var.n = gl.M(0.2f);
                        spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        zn2 zn2Var2 = new zn2(R.drawable.mini_repost_story, 0);
                        zn2Var2.y = -14161823;
                        zn2Var2.n = gl.M(0.2f);
                        spannableStringBuilder.setSpan(zn2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder);
                    a02 a02Var2 = this.r2;
                    if (i5 == 0) {
                        a02Var2.setVisibility(8);
                        this.q2.setTranslationX(gl.M(16.0f));
                    } else {
                        a02Var2.setVisibility(0);
                        this.q2.setTranslationX(gl.M(10.0f) + pp1.h(i5, 1, gl.M(20.0f), gl.M(24.0f) + gl.M(13.0f)));
                    }
                    this.v2.setVisibility(0);
                }
                y98Var.getLayoutParams().width = gl.M(40.0f);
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
            gn gnVar = this.H0;
            if (gnVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.L0 = false;
            } else {
                gnVar.t(Integer.toString(i2), z && this.L0, true);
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
                lm lmVar = this.J0;
                if (lmVar != null) {
                    lmVar.e(true, this.L0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
            if (!(this.u1 && (ae2.q(M0) || ae2.s0(M0))) && storyItem.views.views_count > 0) {
                this.q2.setText(ohbVar.O0 == null ? ue6.M0(2131747841, null) : ue6.M0(2131747840, null));
                this.q2.setTranslationX(gl.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new zn2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) gl.p0(storyItem.views.views_count, 0));
                this.q2.setText(spannableStringBuilder2);
            } else {
                this.q2.setText("");
            }
            y98Var.getLayoutParams().width = (int) (gl.M(40.0f) + (this.K0 ? this.G0.d + gl.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = gl.M(40.0f) + y98Var.getLayoutParams().width;
            y98 y98Var2 = this.F0;
            if (y98Var2 != null) {
                y98Var2.getLayoutParams().width = (int) (gl.M(40.0f) + (this.L0 ? this.H0.d + gl.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += y98Var2.getLayoutParams().width;
                y98Var2.requestLayout();
            }
            this.M1.requestLayout();
            y98Var.requestLayout();
            this.r2.setVisibility(8);
            this.v2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = xa8Var.a;
            ba8 ba8Var = this.Z0;
            if (storyItem2 == null) {
                ba8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ba8Var.getChildCount(); i8++) {
                if (ba8Var.getChildAt(i8) instanceof dfb) {
                    ((dfb) ba8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void j0() {
        if (this.y2 == null) {
            r41 r41Var = new r41(this, getContext(), this.r0);
            this.y2 = r41Var;
            r41Var.d3 = new u98(this);
            r41Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            r41 r41Var2 = this.y2;
            r41Var2.X0 = true;
            r41Var2.v0();
            r41 r41Var3 = this.y2;
            r41Var3.Y0 = new v98(this);
            r41Var3.j0().setText(this.R1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: ya8.j1():void");
    }

    public final void k0() {
        if (this.N1 != null || getContext() == null) {
            return;
        }
        fo2 fo2Var = new fo2(getContext(), this.x3);
        this.N1 = fo2Var;
        fo2Var.setOnClickListener(new f98(this, (byte) 5));
        addView(this.N1, vxe.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void l0() {
        d73 d73Var = this.r0;
        q98 q98Var = new q98(this, gl.X(getContext()), this, new bv0(d73Var, (byte) 4));
        this.R1 = q98Var;
        fv3 editField = q98Var.getEditField();
        editField.getClass();
        xu3 xu3Var = new xu3(editField, (byte) 0);
        editField.u0 = xu3Var;
        xu3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        xu3 xu3Var2 = new xu3(editField, (byte) 1);
        editField.v0 = xu3Var2;
        xu3Var2.b = 5;
        xu3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new r98(this));
        setDelegate(this.R1);
        q98 q98Var2 = this.R1;
        q98Var2.i6 = false;
        q98Var2.j6 = true;
        if (this.E1.f) {
            q98Var2.G1(false, false, false);
        } else {
            q98Var2.G1(true, true, false);
        }
        this.R1.updateColors();
        q98 q98Var3 = this.R1;
        q98Var3.k6 = true;
        addView(q98Var3, vxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.I2(false);
        }
        this.R1.v3 = this.p2;
        m30 m30Var = this.C2;
        ((ArrayList) m30Var.g).add(this.S0);
        ((ArrayList) m30Var.g).add(this);
        if (this.Q0) {
            this.R1.j1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        j02 j02Var = new j02(getContext(), d73Var, this.x3, this.v3);
        this.S1 = j02Var;
        j02Var.setOnClickListener(new c98(this, (byte) 2));
        addView(this.S1, vxe.e(57, or7.W4, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        edb edbVar = new edb(getContext(), this.r0);
        this.Z1 = edbVar;
        edbVar.setOnClickListener(new f98(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, vxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        if (this.Q1 != null || getContext() == null) {
            return;
        }
        fn7 fn7Var = new fn7(getContext(), this.x3);
        this.Q1 = fn7Var;
        fn7Var.setOnClickListener(new f98(this, (byte) 9));
        fn7 fn7Var2 = this.Q1;
        cd6 cd6Var = cd6.N;
        boolean z = true;
        fn7Var2.b(cd6Var != null && cd6Var.r(), false);
        fn7 fn7Var3 = this.Q1;
        cd6 cd6Var2 = cd6.N;
        if (cd6Var2 != null && !cd6Var2.G) {
            z = false;
        }
        fn7Var3.a(z, false);
        addView(this.Q1, vxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void o0() {
        if (this.P1 != null || getContext() == null) {
            return;
        }
        this.O1 = new jz7(getContext(), this.s2);
        kz7 kz7Var = new kz7(getContext(), this.O1, this.x3);
        this.P1 = kz7Var;
        kz7Var.setOnClickListener(new f98(this, (byte) 10));
        this.P1.setOnLongClickListener(new h98(this, (byte) 1));
        addView(this.P1, vxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.O1, vxe.d(or7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q0 = true;
        this.U0.I();
        this.W0.I();
        this.V0.I();
        this.b3.I();
        this.d3.I();
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                or7.f(this.s2).b(this, or7.T);
                or7.f(this.s2).b(this, or7.F2);
                or7.f(this.s2).b(this, or7.y5);
                or7.f(this.s2).b(this, or7.n3);
                or7.f(this.s2).b(this, or7.A5);
                or7.f(this.s2).b(this, or7.G5);
                or7.f(this.s2).b(this, or7.c3);
                or7.f(this.s2).b(this, or7.j3);
                or7.f(this.s2).b(this, or7.E);
                or7.e().b(this, or7.l4);
                return;
            }
            ((h89) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q0 = false;
        this.U0.K();
        this.W0.K();
        this.V0.K();
        this.b3.K();
        this.d3.K();
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.i1();
        }
        vl vlVar = this.e3;
        if (vlVar != null) {
            vlVar.o(this);
            this.e3 = null;
        }
        xl xlVar = this.c3;
        if (xlVar != null) {
            xlVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                or7.f(this.s2).n(this, or7.T);
                or7.f(this.s2).n(this, or7.F2);
                or7.f(this.s2).n(this, or7.y5);
                or7.f(this.s2).n(this, or7.n3);
                or7.f(this.s2).n(this, or7.A5);
                or7.f(this.s2).n(this, or7.G5);
                or7.f(this.s2).n(this, or7.c3);
                or7.f(this.s2).n(this, or7.j3);
                or7.f(this.s2).n(this, or7.E);
                or7.e().n(this, or7.l4);
                return;
            }
            ((h89) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), gl.M(72.0f));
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
        r rVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        a99 a99Var;
        s98 s98Var;
        ohb ohbVar = this.z0;
        if (ohbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = gl.m;
        }
        byte b = 0;
        if (this.A1 && this.P2 == null) {
            this.o2 = ((fhb) this.G1).d.q0;
        } else {
            this.o2 = 0;
        }
        int size = ohbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.o2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.o2 < gl.M(20.0f)) {
            this.o2 = 0;
        }
        int i3 = this.o2;
        a99 a99Var2 = this.h3;
        if (a99Var2 == null || a99Var2.getReactionsWindow() == null || this.h3.getReactionsWindow().r) {
            q98 q98Var = this.R1;
            if (q98Var != null && (q98Var.U0() || this.R1.Z3)) {
                int measuredHeight = this.R1.getEmojiView().getMeasuredHeight();
                q98 q98Var2 = this.R1;
                if (measuredHeight == 0) {
                    i3 = q98Var2.getEmojiPadding();
                } else if (q98Var2.o4) {
                    q98Var2.R();
                    i3 = this.R1.getStickersExpandedHeight();
                } else {
                    i3 = q98Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.h3.getReactionsWindow().c.animate().translationY(-this.o2).setDuration(250L).setInterpolator(gb.w).start();
            i3 = 0;
        }
        boolean z2 = this.l2;
        int i4 = this.e2;
        va8 va8Var = this.e1;
        byte b2 = 1;
        if (i4 != i3) {
            this.l2 = false;
            xa8 xa8Var = this.E1;
            if (i3 <= 0 || !this.A1) {
                f = 8.0f;
                q98 q98Var3 = this.R1;
                if (q98Var3 != null) {
                    ohb.N(this.r1, xa8Var.a, q98Var3.getEditText());
                }
            } else {
                this.l2 = true;
                this.Y2 = false;
                this.j2 = i3;
                if (this.V1 == null) {
                    f = 8.0f;
                    a99 a99Var3 = new a99(1, this.s2, new bv0(this.r0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.V1 = a99Var3;
                    a99Var3.setHint(ue6.M0(this.u1 ? 2131744307 : 2131744144, null));
                    a99 a99Var4 = this.V1;
                    a99Var4.O0 = true;
                    addView(a99Var4, this.y0, vxe.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.V1.setDelegate(new aa8(this));
                    this.V1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.V1.setFragment(LaunchActivity.Q());
                this.V1.setHint(ue6.M0(this.u1 ? 2131744307 : 2131744144, null));
                k99 k99Var = k99.B;
                if (k99Var != null) {
                    k99Var.l = true;
                }
                k99 k99Var2 = k99.C;
                if (k99Var2 != null) {
                    k99Var2.l = true;
                }
            }
            q98 q98Var4 = this.R1;
            if (q98Var4 != null) {
                q98Var4.c2(xa8Var.f && !v0(true) && this.l2, true);
            }
            if (this.l2 && (s98Var = this.T2) != null) {
                s98Var.setVisibility(0);
            }
            if (!this.l2 && (a99Var = this.V1) != null) {
                a99Var.k();
            }
            va8Var.setEnabled(!this.l2);
            if (this.R1 != null) {
                gl.U3(null, !this.l2, 0.1f, true, true);
            }
            if (this.A1 && this.l2) {
                ohb ohbVar2 = ((fhb) this.G1).d;
                if (!ohbVar2.y) {
                    ohbVar2.y = true;
                    ohbVar2.U();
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
            ofFloat.addUpdateListener(new i98(this, b));
            this.f2.addListener(new o98(this, b2));
            boolean z3 = this.l2;
            ValueAnimator valueAnimator2 = this.f2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.f2.setInterpolator(gb.w);
                ohbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.f2.setInterpolator(q53.h);
            }
            this.f2.start();
            boolean z4 = this.l2;
            if (z4 != z2) {
                if (z4) {
                    dp dpVar = this.F1;
                    Canvas canvas = (Canvas) dpVar.b;
                    Bitmap bitmap = (Bitmap) dpVar.c;
                    w0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (gl.B(gl.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(yn2.o(-1, or7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (xa8Var.f) {
                        kj5 kj5Var = this.T1;
                        if (kj5Var != null) {
                            if (!kj5Var.W) {
                                removeView(kj5Var);
                            }
                        }
                        if (!v0(true) && fg7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            fg7.e1().edit().putInt("taptostoryhighlighthint", fg7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            kj5 kj5Var2 = new kj5(getContext(), 3);
                            this.T1 = kj5Var2;
                            kj5Var2.u(ue6.M0(2131748556, null));
                            this.T1.setPadding(gl.M(f), 0, gl.M(f), 0);
                            kj5 kj5Var3 = this.T1;
                            kj5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            kj5Var3.r0 = new n68(this, kj5Var2, (byte) 4);
                            addView(kj5Var3, vxe.e(-1, 100, 87));
                            this.T1.w();
                            j1();
                        }
                    }
                } else {
                    q98 q98Var5 = this.R1;
                    if (q98Var5 != null) {
                        q98Var5.getEditField().clearFocus();
                    }
                    kj5 kj5Var4 = this.T1;
                    if (kj5Var4 != null) {
                        kj5Var4.f(true);
                    }
                }
                this.k2 = true;
            } else {
                this.k2 = false;
            }
        } else {
            f = 8.0f;
        }
        q98 q98Var6 = this.R1;
        if (q98Var6 != null && q98Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.R1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        da8 da8Var = this.S0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) da8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > gl.M(64.0f);
        this.n2 = z5;
        int M2 = (size - ((z5 ? gl.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.n2) {
            this.A2 = (((-M2) + size) - size2) - gl.M(64.0f);
        } else {
            this.A2 = ((-M2) + size) - size2;
        }
        if (this.n2 != this.m2) {
            da8Var.setLayoutParams(layoutParams2);
        }
        y98 y98Var = this.M1;
        if (y98Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) y98Var.getLayoutParams();
            if (this.n2) {
                layoutParams3.topMargin = gl.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - gl.M(48.0f);
            }
        }
        wb wbVar = this.R2;
        if (wbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) wbVar.getLayoutParams();
            boolean z6 = this.n2;
            wb wbVar2 = this.R2;
            if (z6) {
                c = 0;
                wbVar2.setTextColor(yn2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = gl.M(12.0f) + M2 + size2;
                rVar = this.z2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = nm9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = gl.M(64.0f) + i3;
                    }
                }
                z = this.n2;
                ha8 ha8Var = this.A0;
                LinearLayout linearLayout = this.E0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - gl.M(12.0f)) - gl.M(40.0f);
                    int M3 = this.s1 ? gl.M(40.0f) : gl.M(56.0f);
                    ((FrameLayout.LayoutParams) ha8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.m2 != this.n2) {
                        ha8Var.setLayoutParams((FrameLayout.LayoutParams) ha8Var.getLayoutParams());
                    }
                    ha8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = gl.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) ha8Var.getLayoutParams()).bottomMargin = gl.M(f);
                    if (this.m2 != this.n2) {
                        ha8Var.setLayoutParams((FrameLayout.LayoutParams) ha8Var.getLayoutParams());
                    }
                    ha8Var.u0 = gl.M(f);
                }
                this.L2 = true;
                M = gl.M(48.0f);
                if (this.s0.getVisibility() == 0) {
                    M += gl.M(60.0f);
                }
                if (this.o0.getVisibility() == 0) {
                    M += gl.M(40.0f);
                }
                pf0 pf0Var = va8Var.b;
                TextView[] textViewArr = va8Var.c;
                layoutParams = (FrameLayout.LayoutParams) pf0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    va8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.m2 = this.n2;
            }
            wbVar2.setTextColor(yn2.o(-1, or7.U2));
            layoutParams4.topMargin = ((M2 + size2) - gl.M(12.0f)) - gl.M(40.0f);
        }
        c = 0;
        rVar = this.z2;
        if (rVar != null) {
        }
        z = this.n2;
        ha8 ha8Var2 = this.A0;
        LinearLayout linearLayout2 = this.E0;
        if (z) {
        }
        this.L2 = true;
        M = gl.M(48.0f);
        if (this.s0.getVisibility() == 0) {
        }
        if (this.o0.getVisibility() == 0) {
        }
        pf0 pf0Var2 = va8Var.b;
        TextView[] textViewArr2 = va8Var.c;
        layoutParams = (FrameLayout.LayoutParams) pf0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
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
        this.X1.setText(ue6.M0(this.u1 ? 2131744306 : 2131744134, null));
        TextView textView2 = new TextView(getContext());
        this.Y1 = textView2;
        textView2.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView3 = this.Y1;
        int M = gl.M(40.0f);
        textView3.setBackground(etb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        g4f.a(this.Y1);
        this.Y1.setText(ue6.M0(2131744133, null));
        this.Y1.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        this.W1.addView(imageView, vxe.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, vxe.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, vxe.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, vxe.d(-1, -1.0f, or7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        wb wbVar = new wb(getContext(), (byte) 29);
        this.R2 = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(yn2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(ue6.M0(2131744132, null));
        addView(this.R2, vxe.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        y98 y98Var = new y98(this, getContext(), (byte) 0);
        this.M1 = y98Var;
        y98Var.setClickable(true);
        addView(this.M1, vxe.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        m81 m81Var = new m81(this, getContext());
        this.v2 = m81Var;
        m81Var.setOnClickListener(new f98(this, (byte) 8));
        this.M1.addView(this.v2, vxe.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        a02 a02Var = new a02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.r2 = a02Var;
        a02Var.setAvatarsTextSize(gl.M(18.0f));
        this.M1.addView(this.r2, vxe.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, vxe.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        m81 m81Var2 = this.v2;
        int M = gl.M(15.0f);
        int o = yn2.o(-1, or7.E1);
        m81Var2.setBackground(etb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(etb.N(yn2.o(-1, or7.E1), -gl.M(2.0f), -gl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (A0() || this.E1.f) {
            return;
        }
        boolean p = dgc.h(this.s2).p();
        d73 d73Var = this.r0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ue6.M0(2131744531, null), false, d73Var).setOnClickListener(new f98(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        m98 m98Var = new m98(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ue6.M0(2131744531, null), false, d73Var);
        c.setOnClickListener(new f98(this, (byte) 13));
        c.setIcon(m98Var);
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = fg7.s1(i).e0;
        this.a1.b = i;
        a99 a99Var = this.V1;
        if (a99Var != null) {
            a99Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        a99 a99Var2 = this.h3;
        if (a99Var2 != null) {
            a99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(ta8 ta8Var) {
        this.G1 = ta8Var;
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
                f87 f87Var = this.L3;
                if (z) {
                    gl.r(f87Var);
                    gl.e3(f87Var, 250L);
                } else {
                    gl.r(f87Var);
                    ohb ohbVar = ((fhb) this.G1).d;
                    ohbVar.l1 = true;
                    ohbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            ml mlVar = this.U0;
            if (z) {
                mlVar.x0();
                mlVar.u0 = false;
            } else {
                mlVar.w0(false);
                mlVar.u0 = true;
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
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131744094, null));
        int i = etb.G6;
        d73 d73Var = this.r0;
        cub.X(textView, i, d73Var);
        TextView textView2 = new TextView(getContext());
        g4f.a(textView2);
        textView2.setText(ue6.M0(2131754215, null));
        int i2 = etb.Ji;
        cub.X(textView2, i2, d73Var);
        textView2.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 15.0f);
        int M = gl.M(8.0f);
        int i3 = etb.Fi;
        int v0 = etb.v0(i3, d73Var);
        int o = yn2.o(etb.v0(i2, d73Var), 30);
        rf0 i0 = etb.i0(M, M, M, M, v0, o, o);
        ytb M2 = cub.M(i3);
        ytb g = cub.g(i2, 30);
        textView2.setBackground(i0);
        cub.j(textView2, i0, M2, g, d73Var);
        textView2.setOnClickListener(new f98(this, (byte) 6));
        linearLayout.addView(textView, vxe.o(-1, -2));
        linearLayout.addView(textView2, vxe.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = ue6.M0(A0() ? 2131751521 : 2131751444, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(A0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(ue6.M0(2131751555, null), new c98(this, b));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new bt7((byte) 27));
        ((fhb) this.G1).h(hdVar);
        hdVar.h();
    }

    public final boolean v0(boolean z) {
        cd6 cd6Var;
        TLRPC.Peer l;
        long e = dgc.h(this.s2).e();
        long j = this.r1;
        ohb ohbVar = this.z0;
        if (j >= 0) {
            if (ohbVar == null || (cd6Var = ohbVar.B0) == null || !cd6Var.o()) {
                return false;
            }
            return !z || (l = ohbVar.B0.l()) == null || this.r1 == bh3.n(l) || bh3.n(l) == e || this.r1 == e;
        }
        cd6 cd6Var2 = ohbVar.B0;
        if (cd6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = cd6Var2.l();
        TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
        if (ohbVar.B0.o() || ae2.w(14, M0)) {
            return l2 == null || this.r1 == bh3.n(l2) || bh3.n(l2) == dgc.h(this.s2).e();
        }
        return false;
    }

    public final void w0(Canvas canvas, int i, int i2) {
        m30 m30Var = this.C2;
        if (((hx) m30Var.e) != null) {
            if (((SurfaceView) m30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    gl.z0((SurfaceView) m30Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) m30Var.f;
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
        da8 da8Var = this.S0;
        canvas.scale(i / da8Var.getMeasuredWidth(), i2 / da8Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(xeb xebVar, TL_stories.StoryItem storyItem) {
        ta8 ta8Var = this.G1;
        zeb zebVar = new zeb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.r0);
        zebVar.M0(xebVar);
        vr1 vr1Var = zebVar.h1;
        if (vr1Var != null) {
            for (View view : vr1Var.getViewPages()) {
                if (view instanceof ueb) {
                    ((ueb) view).f(false);
                }
            }
        }
        zebVar.G0(true);
        zebVar.J1 = new wp6(this, storyItem, (byte) 27);
        ((fhb) ta8Var).h(zebVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.V1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(ViewGroup viewGroup, float f, float f2, boolean z) {
        kj5 kj5Var;
        m30 m30Var;
        hx hxVar;
        if (viewGroup != null) {
            kj5 kj5Var2 = this.v0;
            if ((kj5Var2 == null || !kj5Var2.W) && ((kj5Var = this.w0) == null || !kj5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        ha8 ha8Var = this.A0;
                        if (childAt == ha8Var) {
                            Rect rect = gl.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                hcb hcbVar = ha8Var.b0;
                                if (hcbVar.x == 1.0f && !ha8Var.s0) {
                                    if (top > hcbVar.getTranslationY() + (ha8Var.r0.getTop() - ha8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = gl.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.S0 || (m30Var = this.C2) == null || (hxVar = (hx) m30Var.e) == null || !y0(hxVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ba8 ba8Var = this.Z0;
                            if (childAt == ba8Var && ba8Var.b == null && (f < gl.M(60.0f) || f > viewGroup.getMeasuredWidth() - gl.M(60.0f))) {
                                Matrix matrix = ba8Var.e;
                                float[] fArr = ba8Var.f;
                                for (int i2 = 0; i2 < ba8Var.getChildCount(); i2++) {
                                    View childAt2 = ba8Var.getChildAt(i2);
                                    if (childAt2 != ba8Var.d && (childAt2 instanceof dfb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                l98 l98Var = this.B0;
                                if (childAt == l98Var) {
                                    utb utbVar = l98Var.f;
                                    eu euVar = l98Var.c;
                                    utb utbVar2 = l98Var.f;
                                    utbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - l98Var.getX()) - utbVar2.getX()), (int) ((f2 - l98Var.getY()) - utbVar2.getY()))) {
                                        if (l98Var.g0) {
                                            continue;
                                        } else if (!this.l2) {
                                            if (f2 <= l98Var.r() + l98Var.getY() && euVar.F(f, (f2 - l98Var.getY()) - euVar.getY()) == null) {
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
                                            q98 q98Var = this.R1;
                                            if (q98Var != null && childAt == q98Var.getRecordCircle()) {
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
        da8 da8Var = this.S0;
        float x2 = view.getX() + da8Var.getX() + x;
        float y = view.getY() + da8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }
}
