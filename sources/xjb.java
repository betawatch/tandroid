// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xjb implements uv7 {
    public static xjb K2;
    public String A0;
    public ui9 A1;
    public boolean A2;
    public p5c B0;
    public View B1;
    public gib B2;
    public aib C0;
    public View C1;
    public k23 C2;
    public um2 D0;
    public View D1;
    public final sib D2;
    public final ljb E0;
    public View E1;
    public boolean E2;
    public cjb F0;
    public kh8 F1;
    public boolean F2;
    public wd1 G0;
    public final ih8 G1;
    public boolean G2;
    public final z86 H;
    public final h2a H0;
    public TextureView H1;
    public hjb H2;
    public ValueAnimator I;
    public final roe I0;
    public zg8 I1;
    public float I2;
    public sjb J;
    public final soe J0;
    public bh8 J1;
    public ValueAnimator J2;
    public float K;
    public final zm2 K0;
    public File K1;
    public final RectF L;
    public final roe L0;
    public ArrayList L1;
    public float M;
    public final ym2 M0;
    public ArrayList M1;
    public boolean N;
    public final pdf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public kgb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public jz4 Q0;
    public long Q1;
    public long R;
    public ku3 R0;
    public boolean R1;
    public boolean S;
    public final de9 S0;
    public int S1;
    public final cp T;
    public final v61 T0;
    public boolean T1;
    public Runnable U;
    public final uib U0;
    public boolean U1;
    public a8f V;
    public final gp4 V0;
    public boolean V1;
    public int W;
    public final gp4 W0;
    public boolean W1;
    public int X;
    public final um5 X0;
    public float X1;
    public int Y;
    public final um5 Y0;
    public int Y1;
    public boolean Z;
    public final k1g Z0;
    public boolean Z1;
    public final x73 a;
    public boolean a0;
    public final ym5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final mjb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final qne d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final gdf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final wu8 f1;
    public boolean f2;
    public final RectF g0;
    public final njb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final tib h1;
    public boolean h2;
    private final Path i0;
    public final ut3 i1;
    public Runnable i2;
    public byte j0;
    public pa9 j1;
    public AnimatorSet j2;
    public int k0;
    public final sa9 k1;
    public oeb k2;
    public final kjb l0;
    public pa9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final wjb n;
    public final LinearLayout n0;
    public final t91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ym5 o1;
    public boolean o2;
    public final j1b p0;
    public final ym5 p1;
    public sb6 p2;
    public final FrameLayout q0;
    public final ym5 q1;
    public lu6 q2;
    public final pjb r;
    public final gp4 r0;
    public final ym5 r1;
    public ValueAnimator r2;
    public final ip4 s;
    public final jaa s0;
    public final xu8 s1;
    public xxa s2;
    public final hua t0;
    public final r0f t1;
    public Boolean t2;
    public cib u0;
    public md1 u1;
    public jib u2;
    public final tn0 v0;
    public ijb v1;
    public AnimatorSet v2;
    public boolean w;
    public final p20 w0;
    public jjb w1;
    public boolean w2;
    public long x;
    public final cu8 x0;
    public final qne x1;
    public int x2;
    public ojb y;
    public boolean y0;
    public final v61 y1;
    public ArrayList y2;
    public long z0;
    public bjb z1;
    public tjb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [sib] */
    public xjb(Activity activity, int i) {
        x73 x73Var = new x73();
        this.a = x73Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new cp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        byte b = 0;
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new aib();
        this.L1 = null;
        this.M1 = null;
        this.N1 = null;
        this.S1 = 0;
        this.T1 = false;
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = -3;
        this.a2 = false;
        xib xibVar = new xib(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new qz4() { // from class: sib
            @Override // qz4
            public final void a(nz4 nz4Var, int[] iArr) {
                de9 de9Var = xjb.this.S0;
                if (de9Var != null) {
                    de9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.d0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        nm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        wjb wjbVar = new wjb(this, activity);
        this.n = wjbVar;
        byte b2 = 7;
        nib nibVar = new nib(this, b2);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(wjbVar, nibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        ip4 ip4Var = new ip4(activity, windowManager, this.n, layoutParams);
        this.s = ip4Var;
        ip4Var.a(new fjb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wjb wjbVar2 = this.n;
        pjb pjbVar = new pjb(this, activity);
        this.r = pjbVar;
        wjbVar2.addView(pjbVar);
        pjb pjbVar2 = this.r;
        kjb kjbVar = new kjb(this, activity);
        this.l0 = kjbVar;
        pjbVar2.addView(kjbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new p20();
        pjb pjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        pjbVar3.addView(frameLayout);
        pjb pjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        pjbVar4.addView(frameLayout2);
        pjb pjbVar5 = this.r;
        j1b j1bVar = new j1b((byte) 5, activity, this);
        this.p0 = j1bVar;
        pjbVar5.addView(j1bVar);
        byte b3 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        pjb pjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        pjbVar6.addView(frameLayout3);
        n41.a(this.n, new o00((byte) 16));
        ljb ljbVar = new ljb(this, activity, this.v0, this.r, x73Var);
        this.E0 = ljbVar;
        wjb wjbVar3 = this.n;
        Objects.requireNonNull(wjbVar3);
        ljbVar.setCancelGestures(new ghb(wjbVar3, (byte) 2));
        this.E0.setResetState(new gib(this, (byte) 22));
        this.l0.addView(this.E0, nqh.e(-1, -1, yv7.D1));
        this.E0.setOnClickListener(new hib(this, (byte) 14));
        kjb kjbVar2 = this.l0;
        boolean z = this.N;
        kjbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        kjb kjbVar3 = this.l0;
        float M = nm.M(12.0f);
        hk hkVar = xef.a;
        kjbVar3.setOutlineProvider(new vef(0, M));
        this.l0.setClipToOutline(true);
        gib gibVar = new gib(this, (byte) 23);
        ih8 ih8Var = new ih8(activity);
        ih8Var.a = new TextPaint(1);
        ih8Var.b = new TextPaint(1);
        h63 h63Var = h63.h;
        ih8Var.s = new sn(ih8Var, 0L, 350L, h63Var);
        ih8Var.M = new hh8(ih8Var, b);
        ih8Var.y = gibVar;
        this.G1 = ih8Var;
        mjb mjbVar = new mjb(this, activity, this.v0, this.w0);
        this.b1 = mjbVar;
        mjbVar.setCollageView(this.E0);
        mjb mjbVar2 = this.b1;
        mjbVar2.w = new gib(this, (byte) 24);
        mjbVar2.setOnTapListener(new gib(this, (byte) 25));
        this.b1.setVisibility(8);
        mjb mjbVar3 = this.b1;
        mjbVar3.R = new gib(this, (byte) 26);
        this.l0.addView(mjbVar3, nqh.e(-1, -1, yv7.D1));
        this.l0.addView(this.G1, nqh.e(-1, -1, yv7.D1));
        wjb wjbVar4 = this.n;
        byte b4 = 5;
        byte b5 = 14;
        njb njbVar = new njb(this, activity, wjbVar4, wjbVar4, this.r, x73Var, this.v0);
        this.g1 = njbVar;
        njbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new t6a((byte) 26));
        n41.a(this.p0, new tz(this, (byte) 24));
        this.g1.setOnHeightUpdate(new iib(this, b5));
        this.g1.setOnPeriodUpdate(new iib(this, b4));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new iib(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new iib(this, b2));
        cu8 cu8Var = new cu8(b5, activity, this);
        this.x0 = cu8Var;
        this.r.addView(cu8Var);
        qne qneVar = new qne(activity, this.r, this.l0, x73Var, this.v0);
        this.d1 = qneVar;
        qneVar.setOnTimelineClick(new gib(this, (byte) 18));
        this.d1.setOnHeightChange(new gib(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, nqh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        gdf gdfVar = new gdf(activity);
        this.e1 = gdfVar;
        gdfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, nqh.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, nqh.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, nqh.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        qne qneVar2 = new qne(activity, this.r, this.l0, x73Var, this.v0);
        this.x1 = qneVar2;
        qneVar2.b1 = true;
        qneVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, nqh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tib tibVar = new tib(this, activity, x73Var, this.v0);
        this.h1 = tibVar;
        tibVar.setVisibility(8);
        this.p0.addView(this.h1, nqh.e(-1, -2, 85));
        gp4 gp4Var = new gp4(activity);
        this.r0 = gp4Var;
        gp4Var.setContentDescription(ki6.M0(2131754874, null));
        gp4 gp4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gp4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        gp4 gp4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gp4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(aje.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new hib(this, (byte) 3));
        this.m0.addView(this.r0, nqh.e(56, 56, 51));
        this.s.a(this.r0);
        jaa jaaVar = new jaa(activity, i);
        this.s0 = jaaVar;
        jaaVar.a(false, false);
        this.s0.setOnClickListener(new zx8(this, activity, (byte) 29));
        this.m0.addView(this.s0, nqh.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        hua huaVar = new hua(activity);
        this.t0 = huaVar;
        huaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(nm.o());
        this.t0.l(ki6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(nm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(nm.M(144.0f));
        this.m0.addView(this.t0, nqh.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, nqh.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        iib iibVar = new iib(this, b3);
        wjb wjbVar5 = this.n;
        ut3 ut3Var = new ut3(activity);
        ut3Var.x = true;
        ut3Var.y = true;
        ut3Var.h = iibVar;
        ut3Var.a = i;
        ut3Var.b = wjbVar5;
        ut3Var.setScaleType(scaleType);
        ut3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ut3Var.setBackground(aje.d0(553648127, 1, -1));
        ut3Var.setVisibility(8);
        ut3Var.setAlpha(0.0f);
        ut3Var.setOnClickListener(new th3(ut3Var, (byte) 6));
        ut3Var.f = new xj2(nm.M(18.0f), nm.M(2.0f), -1);
        ut3Var.d();
        this.i1 = ut3Var;
        ym5 ym5Var = new ym5(activity, 1);
        ym5Var.p(1.0f, -71.0f);
        ym5Var.d = 2000L;
        ym5Var.b0 = false;
        ym5Var.L.r(true, false);
        this.o1 = ym5Var;
        ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.o1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        sa9 sa9Var = new sa9(activity);
        this.k1 = sa9Var;
        sa9Var.setScaleType(scaleType);
        sa9 sa9Var2 = this.k1;
        kgb kgbVar = this.O1;
        sa9Var2.setImageResource((kgbVar == null || !kgbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(aje.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new hib(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        t91 t91Var = new t91(activity);
        this.n1 = t91Var;
        t91Var.setBackground(aje.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new hib(this, b4));
        this.n0.addView(this.n1, nqh.r(46, 56, 53));
        this.n0.addView(this.k1, nqh.r(46, 56, 53));
        this.n0.addView(this.i1, nqh.e(46, 56, 53));
        roe roeVar = new roe(activity);
        this.I0 = roeVar;
        roeVar.setBackground(aje.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new hib(this, (byte) 6));
        this.I0.setOnLongClickListener(new ku(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, nqh.e(56, 56, 53));
        soe soeVar = new soe(activity);
        this.J0 = soeVar;
        soeVar.setContentDescription(ki6.M0(2131754882, null));
        this.J0.setOnClickListener(new hib(this, b2));
        boolean g0 = pv3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, nqh.e(56, 56, 53));
        zm2 zm2Var = new zm2(activity);
        this.K0 = zm2Var;
        zm2Var.setContentDescription(ki6.M0(2131754891, null));
        this.K0.setBackground(aje.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (um2) um2.a().get(6);
        }
        this.K0.setOnClickListener(new hib(this, b3));
        this.K0.a(new vm2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, nqh.e(56, 56, 53));
        roe roeVar2 = new roe(activity);
        this.L0 = roeVar2;
        roeVar2.setContentDescription(ki6.M0(2131754890, null));
        this.L0.setBackground(aje.d0(553648127, 1, -1));
        this.L0.a(new vm2(new um2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        byte b6 = 9;
        this.L0.setOnClickListener(new hib(this, b6));
        this.s.a(this.L0);
        this.m0.addView(this.L0, nqh.e(56, 56, 53));
        ym2 ym2Var = new ym2(activity, this.s);
        this.M0 = ym2Var;
        ym2Var.a.B0(6);
        this.M0.setSelected((um2) null);
        this.M0.setOnLayoutClick(new iib(this, b6));
        this.m0.addView(this.M0, nqh.e(-1, 56, 53));
        ym5 ym5Var2 = new ym5(activity, 1);
        ym5Var2.p(1.0f, -20.0f);
        ym5Var2.d = 5000L;
        ym5Var2.j(true);
        ym5Var2.v(ki6.M0(2131744166, null));
        ym5Var2.u0 = new u0b((byte) 4);
        this.p1 = ym5Var2;
        ym5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.p1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ym5 ym5Var3 = new ym5(activity, 2);
        ym5Var3.p(0.0f, 28.0f);
        ym5Var3.d = 5000L;
        ym5Var3.r(true);
        this.q1 = ym5Var3;
        this.m0.addView(ym5Var3, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ym5 ym5Var4 = new ym5(activity, 1);
        ym5Var4.p(1.0f, -20.0f);
        ym5Var4.d = 5000L;
        ym5Var4.v(ki6.M0(2131744154, null));
        this.r1 = ym5Var4;
        ym5Var4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.r1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        pdf pdfVar = new pdf(activity);
        Paint paint = new Paint(1);
        pdfVar.a = paint;
        Paint paint2 = new Paint(1);
        pdfVar.b = paint2;
        pdfVar.e = new sn(pdfVar, 0L, 250L, h63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        uo uoVar = new uo(false, true, true);
        pdfVar.c = uoVar;
        uoVar.n(0.3f, 250L, h63Var);
        uoVar.w(nm.M(13.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.setCallback(pdfVar);
        uoVar.b = 1;
        pdfVar.a(0L, false);
        this.N0 = pdfVar;
        i0(false, false);
        this.m0.addView(this.N0, nqh.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        de9 de9Var = new de9(activity);
        this.S0 = de9Var;
        de9Var.setDelegate(xibVar);
        de9 de9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        de9Var2.r0 = -1.0f;
        de9Var2.s0 = z2;
        de9Var2.invalidate();
        this.o0.addView(this.S0, nqh.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        v61 v61Var = new v61(x73Var, activity, true);
        this.T0 = v61Var;
        v61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(ki6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, nqh.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new hib(this, (byte) 10));
        ym5 ym5Var5 = new ym5(activity, 3);
        ym5Var5.r(true);
        ym5Var5.v(ki6.M0(2131744164, null));
        ym5Var5.h = nm.M(320.0f);
        ym5Var5.d = 5000L;
        ym5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ym5Var5;
        this.o0.addView(ym5Var5, nqh.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        k1g k1gVar = new k1g(activity);
        this.Z0 = k1gVar;
        k1gVar.Q = false;
        k1gVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, nqh.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new nib(this, b3));
        k1g k1gVar2 = this.Z0;
        this.X1 = 0.0f;
        k1gVar2.b(false, 0.0f);
        h2a h2aVar = new h2a(activity, i, new gib(this, (byte) 21));
        this.H0 = h2aVar;
        h2aVar.c = new iib(this, (byte) 10);
        this.o0.addView(h2aVar, nqh.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        uib uibVar = new uib(this, activity);
        this.U0 = uibVar;
        uibVar.setOnSwitchModeListener(new iib(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new iib(this, (byte) 12));
        this.q0.addView(this.U0, nqh.e(-1, 48, 55));
        this.s.a(this.U0);
        gp4 gp4Var4 = new gp4(activity);
        this.V0 = gp4Var4;
        gp4Var4.setContentDescription(ki6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(aje.d0(553648127, 1, -1));
        this.q0.addView(this.V0, nqh.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new hib(this, (byte) 11));
        gp4 gp4Var5 = new gp4(activity);
        this.W0 = gp4Var5;
        gp4Var5.setContentDescription(ki6.M0(2131748429, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(aje.d0(553648127, 1, -1));
        this.q0.addView(this.W0, nqh.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new hib(this, (byte) 12));
        um5 um5Var = new um5(activity);
        this.X0 = um5Var;
        this.q0.addView(um5Var, nqh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        um5 um5Var2 = new um5(activity);
        this.Y0 = um5Var2;
        um5Var2.a.t(ki6.M0(2131744153, null), false, true);
        um5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, nqh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        v61 v61Var2 = new v61(x73Var, activity, true);
        v61Var2.setRoundRadius(24);
        this.y1 = v61Var2;
        v61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(ki6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new hib(this, (byte) 13));
        this.q0.addView(this.y1, nqh.d(-1, 48.0f, yv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        wu8 wu8Var = new wu8(activity);
        wu8Var.b = new ArrayList();
        wu8Var.e = true;
        wu8Var.h = true;
        View view = new View(activity);
        wu8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        wu8Var.addView(view, nqh.e(-1, -1, yv7.D1));
        wu8Var.a(0, R.drawable.media_draw, ki6.M0(2131754809, null));
        wu8Var.a(2, R.drawable.msg_photo_sticker, ki6.M0(2131754751, null));
        wu8Var.a(1, R.drawable.msg_photo_text2, ki6.M0(2131754802, null));
        wu8Var.a(3, R.drawable.media_crop, ki6.M0(2131751622, null));
        wu8Var.a(4, R.drawable.msg_photo_settings, ki6.M0(2131754806, null));
        String M0 = ki6.M0(2131745196, null);
        wu8Var.d = M0;
        wu8Var.e = true;
        vu8 vu8Var = new vu8(wu8Var, activity, M0, true);
        wu8Var.c = vu8Var;
        vu8Var.setContentDescription(ki6.M0(2131745196, null));
        wu8Var.addView(wu8Var.c, nqh.c(-2.0f, -2));
        wu8Var.e();
        this.f1 = wu8Var;
        wu8Var.setVisibility(8);
        this.f1.setOnClickListener(new iib(this, (byte) 13));
        this.q0.addView(this.f1, nqh.e(-1, 52, 23));
        r0f r0fVar = new r0f(activity);
        this.t1 = r0fVar;
        r0fVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, nqh.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        xu8 xu8Var = new xu8(activity, i, x73Var);
        this.s1 = xu8Var;
        this.l0.addView(xu8Var, nqh.e(-1, -1, yv7.D1));
        m0(false);
    }

    public static xjb D(Activity activity, int i) {
        xjb xjbVar = K2;
        if (xjbVar != null && (xjbVar.b != activity || xjbVar.c != i)) {
            xjbVar.p(false);
            xjbVar = null;
            K2 = null;
        }
        if (xjbVar != null) {
            return xjbVar;
        }
        xjb xjbVar2 = new xjb(activity, i);
        K2 = xjbVar2;
        return xjbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = h50.e(context, R.drawable.story_camera);
        int M = nm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new gjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xjb xjbVar = K2;
        if (xjbVar != null) {
            xjbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        kgb kgbVar = this.O1;
        if (kgbVar != null) {
            return kgbVar.r();
        }
        return 1;
    }

    public final String B() {
        cjb cjbVar = this.F0;
        if (cjbVar == null || cjbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final ku3 C() {
        if (this.R0 == null) {
            ku3 ku3Var = new ku3(this.b);
            this.R0 = ku3Var;
            this.o0.addView(ku3Var, nqh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        cjb cjbVar = this.F0;
        if (cjbVar == null || cjbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getNextFlashMode();
        }
        n();
        ArrayList arrayList = this.y2;
        return (String) arrayList.get(this.x2 + 1 >= arrayList.size() ? 0 : this.x2 + 1);
    }

    public final ImageView F() {
        if (this.m1 == null) {
            pa9 pa9Var = new pa9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
            this.l1 = pa9Var;
            pa9Var.h = true;
            kgb kgbVar = this.O1;
            byte b = 0;
            if (kgbVar == null || !kgbVar.y0) {
                pa9Var.L(0);
                this.l1.I(0);
            } else {
                pa9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = aje.u0(aje.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(aje.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new hib(this, b));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, nqh.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        bjb bjbVar = this.z1;
        if (bjbVar == null) {
            return;
        }
        this.z2 = null;
        bjbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-nm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(nm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-nm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        jz4 jz4Var;
        if (this.a0 || (jz4Var = this.Q0) == null) {
            return false;
        }
        return jz4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) nm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(int i, boolean z) {
        kgb kgbVar;
        kgb kgbVar2;
        v61 v61Var;
        hua huaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        kgb kgbVar3;
        kgb kgbVar4;
        kgb kgbVar5;
        kgb kgbVar6;
        cjb cjbVar;
        byte b = this.j0;
        if (i == b) {
            return;
        }
        this.j0 = i;
        AnimatorSet animatorSet = this.m2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        N(b, i);
        wu8 wu8Var = this.f1;
        if (wu8Var != null) {
            wu8Var.b(i == 1, z);
        }
        ym2 ym2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !ym2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !ym2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || ym2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        ljb ljbVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (cjbVar = this.F0) == null || !cjbVar.a || ym2Var.e || ljbVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || ym2Var.e) ? false : true, z);
        m0(z);
        ut3 ut3Var = this.i1;
        t91 t91Var = this.n1;
        sa9 sa9Var = this.k1;
        qne qneVar = this.x1;
        qne qneVar2 = this.d1;
        v61 v61Var2 = this.y1;
        hua huaVar2 = this.t0;
        njb njbVar = this.g1;
        um5 um5Var = this.Y0;
        um5 um5Var2 = this.X0;
        h2a h2aVar = this.H0;
        mjb mjbVar = this.b1;
        j1b j1bVar = this.p0;
        uib uibVar = this.U0;
        de9 de9Var = this.S0;
        if (!z) {
            cjb cjbVar2 = this.F0;
            if (cjbVar2 != null) {
                cjbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            mjbVar.setAlpha(((i != 1 || ljbVar.i()) && i != 2) ? 0.0f : 1.0f);
            ljbVar.setAlpha((i == 0 || (i == 1 && ljbVar.i())) ? 1.0f : 0.0f);
            de9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            de9Var.setTranslationY(i == 0 ? 0.0f : nm.M(16.0f));
            h2aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            uibVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            uibVar.setTranslationY((i != 0 || H()) ? nm.M(16.0f) : 0.0f);
            um5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            um5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            j1bVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            j1bVar.setTranslationY((i == 1 || i == 2) ? 0.0f : nm.M(12.0f));
            njbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            sa9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            t91Var.setAlpha((i != 1 || (this.S1 != 1 && ((kgbVar2 = this.O1) == null || TextUtils.isEmpty(kgbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ut3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (kgbVar = this.O1) != null && kgbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            qneVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            qneVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            huaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            v61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        cjb cjbVar3 = this.F0;
        if (cjbVar3 != null) {
            v61Var = v61Var2;
            huaVar = huaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(cjbVar3, (Property<cjb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            v61Var = v61Var2;
            huaVar = huaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || ljbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(mjbVar, (Property<mjb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && ljbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ljbVar, (Property<ljb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(de9Var, (Property<de9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : nm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(de9Var, (Property<de9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(h2aVar, (Property<h2a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(uibVar, (Property<uib, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(uibVar, (Property<uib, Float>) property2, (i != 0 || H()) ? nm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(um5Var2, (Property<um5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(um5Var, (Property<um5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(j1bVar, (Property<j1b, Float>) property, ((i == 1 && ((kgbVar6 = this.O1) == null || kgbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((kgbVar5 = this.O1) == null || kgbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = nm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(j1bVar, (Property<j1b, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(njbVar, (Property<njb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(v61Var, (Property<v61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(qneVar2, (Property<qne, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(qneVar, (Property<qne, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property, (i == 1 || (this.S1 != 1 && ((kgbVar4 = this.O1) == null || TextUtils.isEmpty(kgbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (kgbVar3 = this.O1) != null && kgbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<k1g, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new yib(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(h63.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(j1bVar, (Property<j1b, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(njbVar, (Property<njb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(v61Var, (Property<v61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qneVar2, (Property<qne, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qneVar, (Property<qne, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property, (i == 1 || (this.S1 != 1 && ((kgbVar4 = this.O1) == null || TextUtils.isEmpty(kgbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<k1g, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new yib(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(h63.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        oeb oebVar = this.k2;
        if (oebVar != null) {
            nm.r(oebVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new oeb(this, runnable, (byte) 17);
        mjb mjbVar = this.b1;
        mjbVar.setAlpha(0.0f);
        mjbVar.setVisibility(0);
        mjbVar.n(this.O1, this.k2, j);
        mjbVar.q(this.O1, false);
        nm.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        kgb kgbVar;
        kgb kgbVar2;
        kgb kgbVar3;
        bjb bjbVar;
        kgb kgbVar4;
        bjb bjbVar2;
        bjb bjbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            njb njbVar = this.g1;
            if (njbVar != null && njbVar.R1) {
                njbVar.Q1 = false;
                njbVar.z(false, false);
                return false;
            }
            if (this.U1) {
                de9 de9Var = this.S0;
                if (de9Var.v0) {
                    de9Var.v0 = false;
                    de9Var.z0 = SystemClock.elapsedRealtime();
                    de9Var.y0 = true;
                    ((xib) de9Var.a).e(false);
                    de9Var.N.c(false);
                    de9Var.O.c(false);
                    de9Var.P.c(false);
                    de9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !njbVar.p()) {
                tib tibVar = this.h1;
                if (tibVar.Q) {
                    tibVar.d(false, true);
                    return false;
                }
                jz4 jz4Var = this.Q0;
                if (jz4Var != null) {
                    r7 r7Var = jz4Var.K;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (jz4Var.w.c()) {
                        nm.x1(searchField);
                        return false;
                    }
                    jz4Var.y.H(r7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (bjbVar3 = this.z1) == null || !bjbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    ljb ljbVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = ljbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((dn2) obj).n != null) {
                                ljbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((kgbVar2 = this.O1) == null || (!kgbVar2.n && !kgbVar2.u)) && !this.y0)) {
                        if (kgbVar2 != null && kgbVar2.g && ((bjbVar2 = this.z1) == null || !bjbVar2.l0())) {
                            kgb kgbVar5 = this.O1;
                            if (!kgbVar5.j) {
                            }
                        }
                        bjb bjbVar4 = this.z1;
                        if (bjbVar4 == null || !bjbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !ljbVar.i() && (((bjbVar = this.z1) == null || !bjbVar.l0()) && ((kgbVar4 = this.O1) == null || kgbVar4.Z0 == null))) || !this.f1.h) && (((kgbVar3 = this.O1) == null || !kgbVar3.g || (!kgbVar3.n && !kgbVar3.u)) && !this.y0 && (kgbVar3 == null || !kgbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            x73 x73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, this.b);
                            String M0 = ki6.M0(2131751328, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131746843, null);
                            kgb kgbVar6 = this.O1;
                            if (kgbVar6 != null && !kgbVar6.g && !kgbVar6.o) {
                                alertDialog$Builder.h(ki6.M0(kgbVar6.c ? 2131744103 : 2131743935, null), new nib(this, (byte) 9));
                            }
                            kgb kgbVar7 = this.O1;
                            alertDialog$Builder.j(ki6.M0((kgbVar7 == null || !kgbVar7.c || kgbVar7.g) ? 2131751329 : 2131744136, null), new nib(this, (byte) 10));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            zeVar.show();
                            View d = zeVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = aje.k7;
                                cke.X((TextView) d, i2, x73Var);
                                wu9 W = aje.W(ro2.p(aje.u0(i2, x73Var), 51), 6, 6);
                                yje g = cke.g(i2, 51);
                                d.setBackground(W);
                                cke.j(d, W, null, g, x73Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (kgbVar = this.O1) == null || kgbVar.b0) {
                        p(true);
                        return true;
                    }
                    X();
                    J(1, true);
                    return false;
                }
            }
        }
        return false;
    }

    public final void M(int i, int i2) {
        long j;
        int i3;
        de9 de9Var = this.S0;
        if (i == 0) {
            u(false);
            de9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        njb njbVar = this.g1;
        j1b j1bVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            j1bVar.setVisibility(i2 == 1 ? 0 : 8);
            njbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        gdf gdfVar = this.e1;
        mjb mjbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            j1bVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            mjbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            r0f r0fVar = this.t1;
            r0fVar.setAlpha(0.0f);
            r0fVar.setVisibility(8);
            gdfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        ih8 ih8Var = this.G1;
        if (i2 == 1) {
            kgb kgbVar = this.O1;
            if (kgbVar == null || !kgbVar.n) {
                t();
                G();
            }
            if (ih8Var != null) {
                ih8Var.setAllowTouch(false);
            }
            mjbVar.x(2, false);
            mjbVar.x(3, false);
            mjbVar.x(4, false);
            mjbVar.x(5, false);
            mjbVar.x(7, false);
            kgb kgbVar2 = this.O1;
            j = 0;
            gdfVar.setVisibility((kgbVar2 == null || kgbVar2.h0 < 30000) ? 8 : 0);
            j1bVar.setAlpha(1.0f);
            j1bVar.setTranslationY(0.0f);
            kgb kgbVar3 = this.O1;
            njbVar.setVisibility((kgbVar3 == null || kgbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            ku3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            ed3 ed3Var = C.h;
            if (ed3Var != null) {
                nm.r(ed3Var);
            }
            ed3 ed3Var2 = new ed3((Object) C, (byte) 22);
            C.h = ed3Var2;
            nm.i3(ed3Var2, 3500L);
            de9Var.h();
        }
        this.Z1 = false;
        if (ih8Var != null) {
            ih8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (njbVar != null) {
            njbVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            sy6.e0(i4).E(0);
            sy6.e0(i4).Z0(false, true, false, 0);
            sy6.e0(i4).Z0(false, true, false, 2);
            deb S1 = gj7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            gj7.w1(i4).S1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054e  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        ljb ljbVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        kgb kgbVar;
        boolean z;
        String str2;
        av8 av8Var;
        g16 g16Var;
        boolean z2;
        kgb kgbVar2;
        sa9 sa9Var;
        CharSequence charSequence2;
        boolean z3;
        kgb kgbVar3;
        boolean z4;
        iz n;
        kgb kgbVar4;
        z9f textureView;
        kgb kgbVar5;
        ljb ljbVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            de9 de9Var = this.S0;
            de9Var.setVisibility(0);
            if (de9Var != null) {
                de9Var.g(false);
            }
            this.U0.setVisibility(0);
            k1g k1gVar = this.Z0;
            k1gVar.setVisibility(0);
            k1gVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            kgb kgbVar6 = this.O1;
            if (kgbVar6 != null) {
                kgbVar6.i(false);
                this.O1 = null;
            }
            if (ljbVar2 != null) {
                ljbVar2.b();
                de9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new gib(this, (byte) 11));
            ku3 ku3Var = this.R0;
            if (ku3Var != null) {
                ku3Var.setVisibility(8);
            }
            this.a1.f(true);
            ym5 ym5Var = this.p1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
        }
        qne qneVar = this.d1;
        j1b j1bVar = this.p0;
        sa9 sa9Var2 = this.k1;
        wu8 wu8Var = this.f1;
        mjb mjbVar = this.b1;
        njb njbVar = this.g1;
        hua huaVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            kgb kgbVar7 = i2 == 1 ? this.O1 : null;
            ut3 ut3Var = this.i1;
            ut3Var.setEntry(kgbVar7);
            int i6 = this.S1;
            ljbVar = ljbVar2;
            t91 t91Var = this.n1;
            if (i6 == 1) {
                sa9Var2.setVisibility(0);
                kgb kgbVar8 = this.O1;
                f0(kgbVar8 != null && kgbVar8.Y, false);
                t91Var.setVisibility(0);
                mjbVar.x(-9982, false);
                ((xn8) t91Var.c).a(mjbVar.j(), false);
                huaVar.setRightPadding(nm.M(144.0f));
                r8 = 0;
            } else {
                kgb kgbVar9 = this.O1;
                if (kgbVar9 == null || TextUtils.isEmpty(kgbVar9.y)) {
                    r8 = 0;
                    huaVar.setRightPadding(nm.M(48.0f));
                } else {
                    sa9Var2.setVisibility(8);
                    r8 = 0;
                    t91Var.setVisibility(0);
                    ((xn8) t91Var.c).a(true, false);
                    huaVar.setRightPadding(nm.M(48.0f));
                }
            }
            ut3Var.setVisibility(r8);
            kgb kgbVar10 = this.O1;
            if (kgbVar10 == null || !kgbVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            wu8Var.setVisibility(r8);
            mjbVar.setVisibility(r8);
            kgb kgbVar11 = this.O1;
            njbVar.setVisibility(((kgbVar11 == null || kgbVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            kgb kgbVar12 = this.O1;
            layoutParams.bottomMargin = nm.M(((kgbVar12 == null || kgbVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            j1bVar.setVisibility(0);
            j1bVar.clearFocus();
            kgb kgbVar13 = this.O1;
            njbVar.A(kgbVar13 == null ? 86400 : kgbVar13.I0, false);
            njbVar.setPeriodVisible(!gj7.w1(i5).T3() && ((kgbVar = this.O1) == null || !kgbVar.g));
            kgb kgbVar14 = this.O1;
            njbVar.setHasRoundVideo((kgbVar14 == null || kgbVar14.o0 == null) ? false : true);
            if (njbVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                kgb kgbVar15 = this.O1;
                if (kgbVar15 == null || !kgbVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    njbVar.v(null, null);
                } else {
                    cic cicVar = kgbVar15.q;
                    if (cicVar instanceof tic) {
                        String r = n6f.r(gj7.w1(i5).b2(Long.valueOf(cicVar.user_id)));
                        kgb kgbVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(xa7.w6()).append((CharSequence) " ").append((CharSequence) r);
                        kgbVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        tub O0 = gj7.w1(i5).O0(Long.valueOf(-fj3.n(cicVar)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        kgb kgbVar17 = this.O1;
                        append = new SpannableStringBuilder(xa7.w6()).append((CharSequence) " ").append(charSequence3);
                        kgbVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ki6.M0(2131744188, null));
                        i3 = i4;
                        spannableString.setSpan(new yv4((byte) 6), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    njbVar.v(append, str);
                }
            }
            kgb kgbVar18 = this.O1;
            boolean z5 = (kgbVar18 != null && kgbVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = qneVar.n0;
            qneVar.n0 = z5;
            qneVar.m0.g(z5, true);
            qneVar.invalidate();
        } else {
            ljbVar = ljbVar2;
            charSequence = "";
            i3 = i5;
        }
        v61 v61Var = this.y1;
        qne qneVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            huaVar.setVisibility(0);
            qneVar2.setVisibility(0);
            kgb kgbVar19 = this.O1;
            if (kgbVar19 == null || !kgbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                huaVar.l(ki6.M0(2131745919, null), false);
            }
            j1bVar.setVisibility(0);
            v61Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            huaVar.l(ki6.M0(2131745919, str2), z);
        }
        tib tibVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            kgb kgbVar20 = this.O1;
            boolean z7 = (kgbVar20 == null || kgbVar20.J0 == 0) ? false : true;
            boolean z8 = kgbVar20 != null && kgbVar20.g;
            String M0 = ki6.M0(z8 ? 2131751277 : z7 ? 2131743253 : 2131747819, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, wu8Var.d) && z9 == wu8Var.e) {
                sa9Var = sa9Var2;
            } else {
                wu8Var.removeView(wu8Var.c);
                sa9Var = sa9Var2;
                Context context = wu8Var.getContext();
                wu8Var.d = M0;
                wu8Var.e = z9;
                vu8 vu8Var = new vu8(wu8Var, context, M0, z9);
                wu8Var.c = vu8Var;
                vu8Var.setContentDescription(M0);
                wu8Var.addView(wu8Var.c, nqh.c(-2.0f, -2));
                wu8Var.e();
            }
            qneVar2.setVisibility(8);
            v61Var.setVisibility(8);
            if (!this.l2) {
                kgb kgbVar21 = this.O1;
                if (kgbVar21 == null || !kgbVar21.u) {
                    mjbVar.set(kgbVar21);
                } else {
                    mjbVar.l(kgbVar21);
                }
            }
            this.l2 = false;
            njbVar.f.getEditText().setOnPremiumMenuLockClickListener(gj7.w1(i3).s5() ? null : new gib(this, (byte) 12));
            tibVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                tibVar.d(false, false);
                tibVar.c = arrayList;
                tibVar.d = arrayList2;
                tibVar.e = arrayList3;
                tibVar.x = new qfe(Integer.toString(arrayList.size()), 20.0f, nm.r1("fonts/num.otf"));
                tibVar.O = new qfe(ki6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                tibVar.b.j3.O(false);
                tibVar.setSelected(this.L1.indexOf(this.O1));
            }
            qneVar.setMaxCount((z7 || z10 || this.L1 != null || ((kgbVar5 = this.O1) != null && (kgbVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                kgb kgbVar22 = this.O1;
                if (kgbVar22 == null || !(kgbVar22.c || kgbVar22.g || this.y0)) {
                    njbVar.c0 = true;
                    charSequence2 = charSequence;
                    njbVar.f.setText(charSequence2);
                    kgb kgbVar23 = this.O1;
                    wu8Var.d(4, kgbVar23 != null || ((!kgbVar23.u || kgbVar23.K) && !kgbVar23.v()));
                    boolean z11 = y21.a;
                    wu8Var.d(3, false);
                    if (!this.R1 && !njbVar.o()) {
                        deb S1 = gj7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((kgbVar4 = this.O1) != null && (kgbVar4.g || kgbVar4.J0 != 0))) {
                            z3 = true;
                            wu8Var.setShareEnabled(z3);
                            kgb kgbVar24 = this.O1;
                            sa9Var.setImageResource((kgbVar24 == null && kgbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            mjbVar.setVisibility(0);
                            qneVar.setVisibility(0);
                            huaVar.setVisibility(0);
                            huaVar.setTranslationX(0.0f);
                            kgbVar3 = this.O1;
                            if (kgbVar3 == null) {
                                if (kgbVar3.J0 != 0) {
                                    huaVar.l(charSequence2, false);
                                } else if (kgbVar3.g) {
                                    huaVar.l(ki6.M0(2131745918, null), false);
                                    g16Var = null;
                                    av8Var = mjbVar;
                                    z2 = true;
                                } else if (kgbVar3.u) {
                                    huaVar.l(ki6.M0(2131745916, null), false);
                                } else if (kgbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    fe0 fe0Var = new fe0(32.0f, i8, huaVar);
                                    huaVar.setTranslationX(-nm.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(fe0Var, 0, 1, 33);
                                    if (this.O1.q instanceof tic) {
                                        qzc b2 = gj7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        fe0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) n6f.r(b2));
                                        av8Var = mjbVar;
                                    } else {
                                        av8Var = mjbVar;
                                        tub O02 = gj7.w1(i8).O0(Long.valueOf(-fj3.n(this.O1.q)));
                                        fe0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    huaVar.l(spannableStringBuilder, false);
                                    g16Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                av8Var = mjbVar;
                                g16Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            av8Var = mjbVar;
                            g16Var = null;
                            huaVar.l(ki6.M0(2131745917, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    wu8Var.setShareEnabled(z3);
                    kgb kgbVar242 = this.O1;
                    sa9Var.setImageResource((kgbVar242 == null && kgbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    mjbVar.setVisibility(0);
                    qneVar.setVisibility(0);
                    huaVar.setVisibility(0);
                    huaVar.setTranslationX(0.0f);
                    kgbVar3 = this.O1;
                    if (kgbVar3 == null) {
                    }
                    av8Var = mjbVar;
                    g16Var = null;
                    huaVar.l(ki6.M0(2131745917, null), z4);
                    z2 = true;
                } else {
                    if (kgbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    kgb kgbVar25 = this.O1;
                    if (kgbVar25.K && kgbVar25.a1 != null && (textureView = mjbVar.getTextureView()) != null) {
                        textureView.setDelegate(new nib(this, (byte) 2));
                    }
                    njbVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            kgb kgbVar232 = this.O1;
            wu8Var.d(4, kgbVar232 != null || ((!kgbVar232.u || kgbVar232.K) && !kgbVar232.v()));
            boolean z112 = y21.a;
            wu8Var.d(3, false);
            if (!this.R1) {
                deb S12 = gj7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                wu8Var.setShareEnabled(z3);
                kgb kgbVar2422 = this.O1;
                sa9Var.setImageResource((kgbVar2422 == null && kgbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                mjbVar.setVisibility(0);
                qneVar.setVisibility(0);
                huaVar.setVisibility(0);
                huaVar.setTranslationX(0.0f);
                kgbVar3 = this.O1;
                if (kgbVar3 == null) {
                }
                av8Var = mjbVar;
                g16Var = null;
                huaVar.l(ki6.M0(2131745917, null), z4);
                z2 = true;
            }
            z3 = false;
            wu8Var.setShareEnabled(z3);
            kgb kgbVar24222 = this.O1;
            sa9Var.setImageResource((kgbVar24222 == null && kgbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            mjbVar.setVisibility(0);
            qneVar.setVisibility(0);
            huaVar.setVisibility(0);
            huaVar.setTranslationX(0.0f);
            kgbVar3 = this.O1;
            if (kgbVar3 == null) {
            }
            av8Var = mjbVar;
            g16Var = null;
            huaVar.l(ki6.M0(2131745917, null), z4);
            z2 = true;
        } else {
            av8Var = mjbVar;
            g16Var = null;
            z2 = true;
        }
        if (i == z2) {
            g16 g16Var2 = njbVar.Y0;
            if (g16Var2 != null) {
                g16Var2.v();
                njbVar.Y0 = g16Var;
            }
            this.o1.f(z2);
            if (tibVar.Q) {
                tibVar.d(false, z2);
            }
        }
        if (i2 == 2 && (kgbVar2 = this.O1) != null) {
            long j = kgbVar2.e0;
            if (j < 0) {
                kgbVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = av8Var.getDuration() < 100 ? this.O1.h0 : av8Var.getDuration();
            kgb kgbVar26 = this.O1;
            if (kgbVar26.h0 <= 0) {
                kgbVar26.h0 = duration;
            }
            File file = kgbVar26.Z0;
            if (file == null) {
                file = kgbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            kgb kgbVar27 = this.O1;
            this.x1.u(false, absolutePath, kgbVar27.h0, kgbVar27.P);
            kgb kgbVar28 = this.O1;
            float f = duration;
            long j2 = (long) (kgbVar28.Z * f);
            long j3 = (long) (kgbVar28.a0 * f);
            qneVar2.d1 = j2;
            qneVar2.e1 = j3;
            kne kneVar = qneVar2.h;
            if (kneVar != null) {
                kneVar.a(true);
            }
            o7b o7bVar = new o7b(this, (byte) 3);
            qneVar2.setDelegate(new q19(o7bVar, (byte) 18));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            qneVar2.setVideoLeft(max);
            qneVar2.setVideoRight(0.04f + max);
            o7bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        ih8 ih8Var = this.G1;
        if (ih8Var != null) {
            ih8Var.setAllowTouch(false);
        }
        ym5 ym5Var2 = this.q1;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        n41.e();
        if (njbVar != null) {
            zc1 zc1Var = njbVar.f;
            zc1Var.l();
            zc1Var.m(true);
            njbVar.h0 = true;
        }
        if (av8Var != null) {
            av8Var.x(8, i2 != 1);
        }
        bjb bjbVar = this.z1;
        if (bjbVar != null) {
            bjbVar.setCoverPreview(i2 != 1);
        }
        ym5 ym5Var3 = this.r1;
        if (ym5Var3 != null) {
            ym5Var3.f(true);
        }
        ljbVar.setPreview(i2 == 1 && ljbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            kjb kjbVar = this.l0;
            kjbVar.setAlpha(1.0f);
            kjbVar.setTranslationX(0.0f);
            kjbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        gib gibVar = this.B2;
        if (gibVar != null) {
            gibVar.run();
            this.B2 = null;
        } else {
            P();
        }
        kgb kgbVar = this.O1;
        if (kgbVar != null) {
            if (kgbVar.n) {
                t();
                G();
                r();
            } else if (kgbVar.u) {
                if (kgbVar.K) {
                    this.b1.t(kgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        si9 si9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new gib(this, (byte) 8);
            }
        }
        njb njbVar = this.g1;
        if (njbVar != null) {
            njbVar.f.v();
        }
        de9 de9Var = this.S0;
        if (de9Var != null) {
            de9Var.h();
        }
        byte b = 1;
        xu8 xu8Var = this.s1;
        if (xu8Var != null) {
            deb S1 = gj7.w1(xu8Var.a).S1();
            nic nicVar = (nic) S1.i.f(b6f.h(S1.a).n);
            xu8Var.b = S1.b.m() + (nicVar != null ? nicVar.stories.size() : 0) + 1;
            xu8Var.c.invalidate();
        }
        bjb bjbVar = this.z1;
        if (bjbVar != null && (si9Var = bjbVar.s0.d) != null) {
            si9Var.postRunnable(si9Var.x);
        }
        mjb mjbVar = this.b1;
        if (mjbVar != null) {
            mjbVar.x(0, false);
        }
        pu3 pu3Var = gj7.w1(this.c).S1().w;
        if (pu3Var.c || pu3Var.d) {
            return;
        }
        pu3Var.d = true;
        lu3 lu3Var = new lu3(pu3Var, b);
        xl7 b0 = xl7.b0(pu3Var.a);
        b0.a.b(new eg7((Object) b0, z, (Object) lu3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        bjb bjbVar;
        ijb ijbVar;
        jjb jjbVar;
        bjb bjbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (bjbVar2 = this.z1) != null) {
            bjbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.g1.setVisibility(8);
            this.k1.setVisibility(i2 == 2 ? 0 : 8);
            this.n1.setVisibility(i2 == 2 ? 0 : 8);
            this.i1.setVisibility(i2 == 2 ? 0 : 8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(i2 == 2 ? 0 : 8);
            }
            this.d1.setVisibility(i2 == 2 ? 0 : 8);
            this.t0.setVisibility(8);
        }
        boolean z = true;
        this.b1.setAllowCropping(i2 == -1);
        if ((i2 == 0 || i == 0) && (bjbVar = this.z1) != null) {
            bjbVar.H0.setLayerType(0, null);
        }
        ih8 ih8Var = this.G1;
        if (ih8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            ih8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ijb ijbVar2 = this.v1;
            if (ijbVar2 != null) {
                ijbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ijbVar = this.v1) != null) {
            ijbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            ijb ijbVar3 = this.v1;
            ijbVar3.y = null;
            f53 f53Var = ijbVar3.f;
            f53Var.P = null;
            f53Var.d = null;
            f53Var.N = false;
            ijbVar3.d.setVisibility(8);
            ijbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jjb jjbVar2 = this.w1;
            if (jjbVar2 != null) {
                jjbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (jjbVar = this.w1) == null) {
            return;
        }
        jjbVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        jjb jjbVar3 = this.w1;
        jjbVar3.b = null;
        f53 f53Var2 = jjbVar3.h;
        f53Var2.P = null;
        f53Var2.d = null;
        f53Var2.N = false;
        jjbVar3.e.setVisibility(8);
        jjbVar3.setVisibility(8);
    }

    public final void R(rjb rjbVar) {
        iz n;
        wjb wjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wjbVar = this.n) != null && wjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, wjbVar, layoutParams);
            windowManager.addView(wjbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = gj7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (rjbVar != null) {
            this.J = rjbVar;
            this.N = rjbVar.a;
            rectF.set(rjbVar.c);
            this.K = rjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        e(1.0f, true, new gib(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(qjb qjbVar, kgb kgbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = kgbVar;
        this.S1 = kgbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (qjbVar != null) {
            this.J = qjbVar;
            this.N = qjbVar.a;
            rectF.set(qjbVar.c);
            this.K = qjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        kgb kgbVar2 = this.O1;
        if (kgbVar2 != null) {
            this.g1.setText(kgbVar2.C0);
        }
        K(new gib(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        g16 g16Var;
        byte b = 1;
        mjb mjbVar = this.b1;
        if (mjbVar != null) {
            mjbVar.x(4, true);
        }
        njb njbVar = this.g1;
        if (njbVar != null && (g16Var = njbVar.Y0) != null) {
            g16Var.v();
            njbVar.Y0 = null;
        }
        lt8 lt8Var = new lt8((e) new djb(this, (byte) 1), 14, false);
        lt8Var.setOnDismissListener(new qib(this, b));
        lt8Var.show();
    }

    public final void U(qjb qjbVar, kgb kgbVar) {
        iz n;
        wjb wjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wjbVar = this.n) != null && wjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, wjbVar, layoutParams);
            windowManager.addView(wjbVar, layoutParams);
            g0();
        }
        this.O1 = kgbVar;
        fb1.a(i, kgbVar);
        kgb kgbVar2 = this.O1;
        int i2 = (kgbVar2 == null || !kgbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = kgbVar2 != null && kgbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = gj7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (qjbVar != null) {
            this.J = qjbVar;
            this.N = qjbVar.a;
            rectF.set(qjbVar.c);
            this.K = qjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        kgb kgbVar3 = this.O1;
        if (kgbVar3 != null) {
            this.g1.setText(kgbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gib(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        ui9 ui9Var = this.A1;
        if (ui9Var != null) {
            ui9Var.bringToFront();
        }
        View view = this.B1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.C1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.D1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.E1;
        if (view4 != null) {
            view4.bringToFront();
        }
        r0f r0fVar = this.t1;
        if (r0fVar != null) {
            r0fVar.bringToFront();
        }
        ih8 ih8Var = this.G1;
        if (ih8Var != null) {
            ih8Var.bringToFront();
        }
        zg8 zg8Var = this.I1;
        if (zg8Var != null) {
            zg8Var.bringToFront();
        }
        bh8 bh8Var = this.J1;
        if (bh8Var != null) {
            bh8Var.bringToFront();
        }
        xu8 xu8Var = this.s1;
        if (xu8Var != null) {
            xu8Var.bringToFront();
        }
        md1 md1Var = this.u1;
        if (md1Var != null) {
            md1Var.bringToFront();
        }
    }

    public final void W(kgb kgbVar, boolean z) {
        kgb kgbVar2;
        boolean z2;
        if (kgbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? kgbVar.O0 : kgbVar.N0;
        if (file != null) {
            file.delete();
        }
        View view = this.E0.i() ? this.E0 : this.b1;
        float f = z ? 0.33333334f : 1.0f;
        int width = (int) (view.getWidth() * f);
        Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        canvas.scale(f, f);
        nm.n0 = true;
        view.draw(canvas);
        nm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        z9f textureView = this.b1.getTextureView();
        if (kgbVar.K && !kgbVar.u && textureView != null) {
            Bitmap bitmap = textureView.getBitmap();
            Matrix transform = textureView.getTransform(null);
            if (transform != null) {
                Matrix matrix = new Matrix(transform);
                matrix.postScale(f, f);
                transform = matrix;
            }
            canvas.drawBitmap(bitmap, transform, paint);
            bitmap.recycle();
        }
        File file2 = kgbVar.Q0;
        if (file2 != null) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(file2.getPath());
                canvas.save();
                float width2 = width / decodeFile.getWidth();
                canvas.scale(width2, width2);
                canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                canvas.restore();
                decodeFile.recycle();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        File file3 = kgbVar.P0;
        if (file3 != null) {
            try {
                Bitmap decodeFile2 = BitmapFactory.decodeFile(file3.getPath());
                canvas.save();
                float width3 = width / decodeFile2.getWidth();
                canvas.scale(width3, width3);
                canvas.drawBitmap(decodeFile2, 0.0f, 0.0f, paint);
                canvas.restore();
                decodeFile2.recycle();
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        bjb bjbVar = this.z1;
        if (bjbVar != null && bjbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            bjb bjbVar2 = this.z1;
            bjbVar2.m0 = true;
            u58 u58Var = bjbVar2.v0;
            u58Var.a = true;
            u58Var.draw(canvas);
            bjb bjbVar3 = this.z1;
            bjbVar3.v0.a = false;
            bjbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = kgb.w(this.c, "jpg");
        if (z) {
            kgbVar2 = kgbVar;
            z2 = z;
            Utilities.g.b(new gh7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) kgbVar2, (byte) 23));
        } else {
            kgbVar2 = kgbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                tg4.g(e3, true);
            }
        }
        if (!z2) {
            kgbVar2.N0 = w;
        }
        kgbVar2.b1 = createScaledBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    public final void X() {
        iz n;
        ?? r17;
        int i;
        cib cibVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (cibVar != null) {
            cibVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oy0 oy0Var = oy0.H;
        if (z) {
            ut3 ut3Var = this.i1;
            ut3Var.getClass();
            ut3Var.c(ki6.N0("VideoConvertFail"));
            oy0Var.a();
            vu8 vu8Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            nm.F3(i2, vu8Var, null);
            return;
        }
        njb njbVar = this.g1;
        if (njbVar != null && njbVar.o()) {
            oy0Var.a();
            vo voVar = njbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            nm.F3(i3, voVar, null);
            njbVar.e();
            return;
        }
        kgb kgbVar = this.O1;
        int i4 = this.c;
        byte b = 0;
        if ((kgbVar == null || (!kgbVar.g && kgbVar.J0 == 0)) && (n = gj7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = gj7.w1(i4).s5();
        x73 x73Var = this.a;
        boolean z2 = true;
        if (njbVar != null && !this.O1.D0) {
            CharSequence text = njbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((the[]) spannable.getSpans(0, text.length(), the.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new u41(this.n, x73Var).Q(R.raw.voip_invite, 36, nm.S2(ki6.M0(2131744031, null), aje.Rc, 0, new rib(this, (byte) 2), x73Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    nm.F3(i5, njbVar, null);
                    return;
                }
            }
        }
        kgb kgbVar2 = this.O1;
        if (kgbVar2.g || kgbVar2.J0 != 0) {
            kgbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            kgbVar2.v0 = gj7.w1(i4).n1(this.R);
        }
        mjb mjbVar = this.b1;
        mjbVar.x(3, true);
        cib cibVar2 = new cib(this.b, this.O1.I0, x73Var);
        cibVar2.N0(this.O1.E0);
        cibVar2.M0(this.O1.v0);
        cibVar2.y1 = this.Q;
        cibVar2.N1 = new iib(this, (byte) 15);
        cibVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        cibVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        cibVar2.H0(false);
        CharSequence text2 = njbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (k3f k3fVar : (k3f[]) ((Spanned) text2).getSpans(0, text2.length(), k3f.class)) {
                if (k3fVar != null) {
                    try {
                        qzc b2 = gj7.w1(i4).b2(Long.valueOf(Long.parseLong(k3fVar.getURL())));
                        if (b2 != null && !n6f.D(b2) && n6f.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(n6f.p(b2));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (text2 != null) {
            int i6 = 0;
            int i7 = -1;
            while (i6 < text2.length()) {
                char charAt = text2.charAt(i6);
                boolean z3 = z2;
                if (charAt == '@') {
                    i7 = i6 + 1;
                } else if (charAt == ' ') {
                    if (i7 != -1) {
                        String charSequence = text2.subSequence(i7, i6).toString();
                        TLObject g2 = gj7.w1(i4).g2(charSequence);
                        if (g2 instanceof qzc) {
                            qzc qzcVar = (qzc) g2;
                            if (!qzcVar.bot && !n6f.D(qzcVar)) {
                                i = i4;
                                if (qzcVar.id != 777000 && !n6f.B(qzcVar) && !arrayList2.contains(charSequence)) {
                                    arrayList2.add(charSequence);
                                }
                                i7 = -1;
                                i6++;
                                i4 = i;
                                z2 = z3;
                            }
                        }
                    }
                    i = i4;
                    i7 = -1;
                    i6++;
                    i4 = i;
                    z2 = z3;
                }
                i = i4;
                i6++;
                i4 = i;
                z2 = z3;
            }
            int i8 = i4;
            boolean z4 = z2;
            r17 = z4;
            if (i7 != -1) {
                String charSequence2 = text2.subSequence(i7, text2.length()).toString();
                TLObject g22 = gj7.w1(i8).g2(charSequence2);
                r17 = z4;
                if (g22 instanceof qzc) {
                    qzc qzcVar2 = (qzc) g22;
                    r17 = z4;
                    if (!qzcVar2.bot) {
                        r17 = z4;
                        if (!n6f.D(qzcVar2)) {
                            r17 = z4;
                            if (qzcVar2.id != 777000) {
                                r17 = z4;
                                if (!n6f.B(qzcVar2)) {
                                    r17 = z4;
                                    if (!arrayList2.contains(charSequence2)) {
                                        arrayList2.add(charSequence2);
                                        r17 = z4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            r17 = 1;
        }
        cibVar2.L1 = arrayList2;
        cibVar2.P1 = new iib(this, (byte) 16);
        cibVar2.Q1 = new iib(this, (byte) 17);
        cibVar2.M1 = new nib(this, (byte) 11);
        this.u0 = cibVar2;
        kgb kgbVar3 = this.O1;
        if (kgbVar3.K) {
            if (mjbVar != null && !kgbVar3.f0 && this.j0 != 2) {
                kgbVar3.e0 = mjbVar.getCurrentPosition();
                iib iibVar = new iib(this, (byte) 18);
                ui9 ui9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = mjbVar;
                viewArr[r17] = ui9Var;
                viewArr[2] = view;
                mjbVar.g(iibVar, viewArr);
            }
            cib cibVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            gib gibVar = new gib(this, (byte) 28);
            if (bitmap != null) {
                cibVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            cibVar3.U1 = bitmapDrawable;
            cibVar3.V1 = gibVar;
            ms1 ms1Var = cibVar3.k1;
            if (ms1Var != null) {
                for (View view2 : ms1Var.getViewPages()) {
                    if (view2 instanceof xhb) {
                        xhb xhbVar = (xhb) view2;
                        xhbVar.h(false);
                        xhbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new qib(this, b));
        this.u0.show();
    }

    public final void Y(sjb sjbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (sjbVar != null) {
            this.J = sjbVar;
            this.N = sjbVar.a;
            rectF.set(sjbVar.c);
            this.K = sjbVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        boolean z = this.N;
        if (!z && z) {
            i = -14737633;
        }
        this.l0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity == null || activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, yv7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.A2 || z) {
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    vo2 vo2Var = new vo2(new ColorDrawable(-14540254), mutate);
                    int M = nm.M(64.0f);
                    int M2 = nm.M(64.0f);
                    vo2Var.e = M;
                    vo2Var.f = M2;
                    this.E0.setCameraThumb(vo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = aje.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, aje.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746873, null));
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = X2;
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new nib(this, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                        zeVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, yv7.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new gib(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rz4.a().c;
        sib sibVar = this.D2;
        if (!arrayList.contains(sibVar)) {
            arrayList.add(sibVar);
        }
        int i = this.c;
        yv7.f(i).a(this, yv7.H5);
        yv7.f(i).a(this, yv7.e3);
    }

    public final void b0(Runnable runnable) {
        cjb cjbVar = this.F0;
        if (cjbVar == null || cjbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new pdb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 6));
        } catch (Throwable unused) {
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.n2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n2 = null;
        }
        this.o2 = false;
        pjb pjbVar = this.r;
        float f = pjbVar.a;
        float f2 = pjbVar.b;
        pjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 8));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(h63.h);
        this.n2.addListener(new zib(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new ajb(this, (byte) 1)).setListener(new yx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(h63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ku3 ku3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            jz4 jz4Var = this.Q0;
            byte b = 0;
            if (jz4Var == null) {
                if (z) {
                    s(false);
                }
                jz4Var = this.Q0;
                if (jz4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (jz4Var.b0) {
                this.u2 = new jib(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            xxa xxaVar = this.s2;
            if (xxaVar != null) {
                xxaVar.d();
                this.s2 = null;
            }
            jz4 jz4Var2 = this.Q0;
            if (jz4Var2 == null) {
                if (z) {
                    s(false);
                }
                jz4Var2 = this.Q0;
                if (jz4Var2 == null) {
                    return;
                }
            }
            jz4Var2.O = false;
            if (z && (ku3Var = this.R0) != null) {
                ku3Var.a(false);
            }
            pjb pjbVar = this.r;
            if (pjbVar != null) {
                pjbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            wjb wjbVar = this.n;
            float height = z ? 0.0f : (wjbVar.getHeight() - this.Q0.h()) + (nm.n * 2.5f);
            wjbVar.getHeight();
            jz4 jz4Var3 = this.Q0;
            jz4Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                xxa xxaVar2 = new xxa(jz4Var3, xxa.p, height);
                this.s2 = xxaVar2;
                xxaVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new l32(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new oib(this, b));
                this.r2.addListener(new zib(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(h63.h);
                this.r2.start();
                if (!this.W1) {
                    this.p2 = null;
                }
            }
            if (z || this.j0 != 0 || this.w2) {
                return;
            }
            q();
        }
    }

    public final void d0(boolean z) {
        WindowManager.LayoutParams layoutParams = this.h;
        if (z) {
            layoutParams.flags |= 128;
        } else {
            layoutParams.flags &= -129;
        }
        try {
            this.f.updateViewLayout(this.n, layoutParams);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        iz n;
        if (i == yv7.H5) {
            de9 de9Var = this.S0;
            if (de9Var == null || this.Z1) {
                return;
            }
            de9Var.h();
            return;
        }
        if (i == yv7.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = gj7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    kgb kgbVar = this.O1;
                    if (kgbVar == null || kgbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                deb S1 = gj7.w1(i3).S1();
                int A = A();
                iz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        kgb kgbVar2 = this.O1;
                        if (kgbVar2 != null) {
                            if (!kgbVar2.g) {
                            }
                        }
                    }
                }
                this.f1.setShareEnabled(z);
            }
            z = false;
            this.f1.setShareEnabled(z);
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        pjb pjbVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            pjbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        yv7.e().k(yv7.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new oib(this, b));
        this.I.addListener(new fp4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(h63.h);
        } else if (f > 0.0f || pjbVar.a < nm.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new pc4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(h63.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(h63.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        roe roeVar = this.I0;
        roeVar.clearAnimation();
        cjb cjbVar = this.F0;
        if ((cjbVar != null && cjbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(roeVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                roeVar.setContentDescription(ki6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            roeVar.setContentDescription(ki6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                roeVar.setContentDescription(ki6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            roeVar.setContentDescription(ki6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (roeVar.n != i) {
            roeVar.n = i;
            ValueAnimator valueAnimator = roeVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                roeVar.r = null;
            }
            roeVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(roeVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        ym2 ym2Var;
        if (z) {
            ym5 ym5Var = this.p1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = this.q1;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
            ym5 ym5Var3 = this.o1;
            if (ym5Var3 != null) {
                ym5Var3.f(true);
            }
            ym5 ym5Var4 = this.a1;
            if (ym5Var4 != null) {
                ym5Var4.f(true);
            }
        }
        if (this.e2 == z && this.f2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.d2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d2 = null;
        }
        this.e2 = z;
        this.f2 = H();
        if (z && (ym2Var = this.M0) != null && ym2Var.e) {
            ym2Var.a(false, z2);
        }
        m0(z2);
        uib uibVar = this.U0;
        um5 um5Var = this.Y0;
        um5 um5Var2 = this.X0;
        if (!z2) {
            um5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            um5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : nm.M(16.0f));
            um5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            um5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : nm.M(16.0f));
            uibVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            uibVar.setTranslationY((z || this.j0 != 0 || H()) ? nm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(um5Var2, (Property<um5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(um5Var2, (Property<um5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : nm.M(16.0f)), ObjectAnimator.ofFloat(um5Var, (Property<um5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(um5Var, (Property<um5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : nm.M(16.0f)), ObjectAnimator.ofFloat(uibVar, (Property<uib, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(uibVar, (Property<uib, Float>) property2, (z || this.j0 != 0 || H()) ? nm.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(h63.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        pa9 pa9Var = this.j1;
        if (pa9Var == null) {
            pa9 pa9Var2 = new pa9(R.raw.media_mute_unmute, nm.M(28.0f), nm.M(28.0f), true, null);
            this.j1 = pa9Var2;
            pa9Var2.J *= 1.5f;
            pa9Var = pa9Var2;
        }
        this.k1.setAnimation(pa9Var);
        pa9 pa9Var3 = this.j1;
        if (!z2) {
            pa9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (pa9Var3.e0 > 20) {
                pa9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = pa9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        pa9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        kgb kgbVar;
        Runnable runnable2;
        mjb mjbVar;
        kh8 kh8Var = this.F1;
        if (kh8Var == null || (kgbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        kgbVar.j |= kh8Var.a();
        kgb kgbVar2 = this.O1;
        kh8 kh8Var2 = this.F1;
        File file = kgbVar2.Z0;
        if (file != null) {
            file.delete();
            kgbVar2.Z0 = null;
        }
        wu6 savedFilterState = kh8Var2.getSavedFilterState();
        kgbVar2.a1 = savedFilterState;
        if (kgbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = kh8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = kgbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, kgbVar2.k0 / 2.0f, kgbVar2.l0 / 2.0f);
                    matrix.postRotate(-kgbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    kgbVar2.n0.preScale(kgbVar2.k0 / createBitmap.getWidth(), kgbVar2.l0 / createBitmap.getHeight());
                    kgbVar2.k0 = createBitmap.getWidth();
                    kgbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = kgbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        kgbVar2.Z0.delete();
                    }
                    String k = kgb.k(kgbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    kgbVar2.Z0 = kgb.w(kgbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(kgbVar2.Z0));
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new ki7((Object) kgbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
                    }
                } else if (runnable != null) {
                    runnable.run();
                }
            } else if (runnable != null) {
                runnable.run();
            }
            runnable2 = runnable;
        }
        if (runnable2 == null) {
            kgb kgbVar3 = this.O1;
            if (kgbVar3.K || (mjbVar = this.b1) == null) {
                return;
            }
            mjbVar.set(kgbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        kjb kjbVar = this.l0;
        if (kjbVar.getMeasuredWidth() <= 0 || kjbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, kjbVar.getMeasuredWidth() / 2.0f, kjbVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(kjbVar.getMeasuredWidth() / kjbVar.getMeasuredHeight(), kjbVar.getMeasuredHeight() / kjbVar.getMeasuredWidth(), kjbVar.getMeasuredWidth() / 2.0f, kjbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / kjbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / kjbVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(kjbVar.getMeasuredWidth() / this.O1.i0, kjbVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(iz izVar, boolean z) {
        if (this.E2) {
            return;
        }
        ejb ejbVar = new ejb(izVar.b(), this.c, null, this.b, new djb(this, (byte) 0));
        ejbVar.R1 = A();
        ejbVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        ejbVar.show();
    }

    public final void i() {
        ie8 ie8Var;
        if (this.N) {
            kjb kjbVar = this.l0;
            float left = kjbVar.getLeft();
            float top = kjbVar.getTop();
            float measuredWidth = kjbVar.getMeasuredWidth();
            float measuredHeight = kjbVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            pjb pjbVar = this.r;
            rectF.offset(pjbVar.getX(), pjbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            nm.Z1(f, rectF2, rectF, rectF3);
            kjbVar.setAlpha(this.M);
            kjbVar.setTranslationX((rectF3.left - kjbVar.getLeft()) - pjbVar.getX());
            kjbVar.setTranslationY((rectF3.top - kjbVar.getTop()) - pjbVar.getY());
            sjb sjbVar = this.J;
            if (sjbVar != null && (ie8Var = sjbVar.f) != null) {
                ie8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            kjbVar.setScaleX(rectF3.width() / kjbVar.getMeasuredWidth());
            kjbVar.setScaleY(rectF3.height() / kjbVar.getMeasuredHeight());
            this.m0.setAlpha(this.M);
            this.o0.setAlpha(this.M);
            this.p0.setAlpha(this.M);
            if (this.j0 == 2) {
                this.y1.setAlpha(this.M);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.h2 != z) {
            this.h2 = z;
            pdf pdfVar = this.N0;
            if (z2) {
                pdfVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(h63.h).withEndAction(new jib(this, z, (byte) 2)).start();
                return;
            }
            pdfVar.clearAnimation();
            this.N0.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.N0.b(false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x013e, code lost:
    
        if (r2.isRecycled() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014b, code lost:
    
        r2.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0149, code lost:
    
        if (r2.isRecycled() != false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        kgb kgbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (kgbVar = this.O1) == null) {
            return;
        }
        kgbVar.f();
        this.O1.j |= this.z1.l0();
        kgb kgbVar2 = this.O1;
        ArrayList arrayList = kgbVar2.T0;
        if (arrayList == null) {
            kgbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        bjb bjbVar = this.z1;
        kgb kgbVar3 = this.O1;
        bjbVar.k0(kgbVar3.T0, false, false, false, false, kgbVar3);
        kgb kgbVar4 = this.O1;
        if (!kgbVar4.K) {
            kgbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<h3c> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        kgb kgbVar5 = this.O1;
        boolean z = kgbVar5.K;
        boolean D = kgbVar5.D();
        this.O1.T0 = new ArrayList();
        bjb bjbVar2 = this.z1;
        kgb kgbVar6 = this.O1;
        Bitmap k0 = bjbVar2.k0(kgbVar6.T0, true, false, false, !z, kgbVar6);
        if (this.O1.T0.isEmpty()) {
            this.O1.T0 = null;
        }
        try {
            File file = this.O1.P0;
            if (file != null) {
                file.delete();
            }
        } catch (Exception unused) {
        }
        try {
            File file2 = this.O1.R0;
            if (file2 != null) {
                file2.delete();
            }
        } catch (Exception unused2) {
        }
        try {
            File file3 = this.O1.Q0;
            if (file3 != null) {
                file3.delete();
            }
        } catch (Exception unused3) {
        }
        kgb kgbVar7 = this.O1;
        kgbVar7.P0 = null;
        kgbVar7.R0 = null;
        kgbVar7.Q0 = null;
        int i = this.c;
        og4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        kgb kgbVar8 = this.O1;
        kgbVar7.P0 = og4.M(xt5.W(k0, compressFormat, kgbVar8.i0, kgbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        kgb kgbVar9 = this.O1;
        if (kgbVar9.u) {
            File file4 = kgbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                kgbVar9 = this.O1;
                kgbVar9.Y0 = null;
            }
            long j = kgbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = kgbVar9.x0;
                if (drawable == null) {
                    drawable = av8.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = kgb.w(i, "webp");
                    kgb kgbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(kgbVar10.i0, kgbVar10.j0, Bitmap.Config.ARGB_8888);
                    kgb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                    } catch (Throwable th) {
                        if (!createBitmap.isRecycled()) {
                            createBitmap.recycle();
                        }
                        throw th;
                    }
                }
            }
        }
        kgb kgbVar11 = this.O1;
        if (kgbVar11.u) {
            File file5 = kgbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                kgbVar11 = this.O1;
                kgbVar11.X0 = null;
            }
            if (kgbVar11.u && kgbVar11.K) {
                int i2 = kgbVar11.k0;
                int i3 = kgbVar11.l0;
                ha7 j0 = this.z1.j0();
                if (j0 != null) {
                    ba7 ba7Var = j0.w0;
                    if (ba7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((ba7Var.getChildAt(0) instanceof od2) && (photoImage = ((od2) ba7Var.getChildAt(0)).getPhotoImage()) != null) {
                            float f2 = photoImage.Q0;
                            if (((int) f2) > 0) {
                                float f3 = photoImage.R0;
                                if (((int) f3) > 0) {
                                    float f4 = i2;
                                    float f5 = i3;
                                    float max = Math.max(f2 / f4, f3 / f5);
                                    float f6 = 2.0f;
                                    int i5 = (int) ((f4 * max) / 2.0f);
                                    int i6 = (int) ((f5 * max) / 2.0f);
                                    Bitmap createBitmap2 = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                                    float[] fArr = new float[8];
                                    while (true) {
                                        int[] iArr = photoImage.a1;
                                        f = f6;
                                        if (i4 >= iArr.length) {
                                            break;
                                        }
                                        int i7 = i4 << 1;
                                        float f7 = iArr[i4];
                                        fArr[i7] = f7;
                                        fArr[i7 + 1] = f7;
                                        i4++;
                                        f6 = f;
                                    }
                                    Canvas canvas = new Canvas(createBitmap2);
                                    Path path = new Path();
                                    canvas.scale(0.5f, 0.5f);
                                    RectF rectF = nm.P;
                                    float f8 = (i5 * f) / f;
                                    float f9 = photoImage.Q0 / f;
                                    float f10 = (i6 * f) / f;
                                    float f11 = photoImage.R0 / f;
                                    rectF.set(f8 - f9, f10 - f11, f9 + f8, f11 + f10);
                                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                                    Paint paint = new Paint(1);
                                    paint.setColor(-1);
                                    canvas.drawPath(path, paint);
                                    try {
                                        this.O1.X0 = kgb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        tg4.g(e4, true);
                                        this.O1.X0 = null;
                                    }
                                    createBitmap2.recycle();
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!D) {
            bjb bjbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            kgb kgbVar12 = this.O1;
            int i8 = kgbVar12.i0;
            Bitmap k02 = bjbVar3.k0(arrayList2, false, true, false, false, kgbVar12);
            kgb kgbVar13 = this.O1;
            og4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            kgb kgbVar14 = this.O1;
            kgbVar13.R0 = og4.M(xt5.W(k02, compressFormat2, kgbVar14.i0, kgbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            kgb kgbVar15 = this.O1;
            og4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            kgb kgbVar16 = this.O1;
            kgbVar15.Q0 = og4.M(xt5.W(blurBitmap, compressFormat3, kgbVar16.i0, kgbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        k1g k1gVar = this.Z0;
        if (k1gVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                nm.r(runnable);
            }
            rib ribVar = new rib(this, (byte) 0);
            this.i2 = ribVar;
            nm.i3(ribVar, 2000L);
            return;
        }
        if (k1gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            k1gVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                k1gVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(k1gVar, (Property<k1g, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new bpa(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                rib ribVar2 = new rib(this, (byte) 1);
                this.i2 = ribVar2;
                nm.i3(ribVar2, 2000L);
            }
        }
    }

    public final void k() {
        kgb kgbVar;
        if (this.z1 == null || (kgbVar = this.O1) == null || !kgbVar.u) {
            return;
        }
        File file = kgbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            kgbVar = this.O1;
            kgbVar.W0 = null;
        }
        kgbVar.W0 = kgb.w(this.c, "webp");
        bjb bjbVar = this.z1;
        kgb kgbVar2 = this.O1;
        Bitmap k0 = bjbVar.k0(kgbVar2.T0, false, false, true, this.S1 != 1, kgbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                tg4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        cib cibVar = this.u0;
        if (cibVar != null) {
            cibVar.dismiss();
            this.u0 = null;
        }
        cib cibVar2 = new cib(this.b, 86400, this.a);
        cibVar2.L0();
        cibVar2.N0(this.C0);
        p5c p5cVar = this.B0;
        if (p5cVar == null) {
            p5cVar = this.R != 0 ? gj7.w1(this.c).n1(this.R) : new y5c();
        }
        cibVar2.M0(p5cVar);
        cibVar2.y1 = this.Q;
        cibVar2.N1 = new iib(this, (byte) 19);
        cibVar2.A0(false);
        cibVar2.J0(1);
        cibVar2.H0(false);
        cibVar2.P1 = new iib(this, (byte) 20);
        cibVar2.M1 = new nib(this, (byte) 12);
        this.u0 = cibVar2;
        cibVar2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0682 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x07b5 A[LOOP:0: B:238:0x07b5->B:240:0x07bb, LOOP_START, PHI: r15
      0x07b5: PHI (r15v17 int) = (r15v16 int), (r15v18 int) binds: [B:232:0x0781, B:240:0x07bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0272  */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v34, types: [byte] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(int i, boolean z, boolean z2) {
        float f;
        boolean z3;
        ijb ijbVar;
        float f2;
        int i2;
        jjb jjbVar;
        int i3;
        float f3;
        kgb kgbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        bh8 bh8Var;
        zg8 zg8Var;
        ImageView imageView2;
        int i6;
        kgb kgbVar2;
        bjb bjbVar;
        bjb bjbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        njb njbVar = this.g1;
        if (i != -1 && njbVar != null && njbVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        hua huaVar = this.t0;
        qne qneVar = this.d1;
        ut3 ut3Var = this.i1;
        gp4 gp4Var = this.r0;
        t91 t91Var = this.n1;
        sa9 sa9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                gp4Var.setVisibility(0);
                njbVar.setVisibility(0);
                bjb bjbVar3 = this.z1;
                if (bjbVar3 != null) {
                    bjbVar3.w0(null);
                }
                ut3Var.setVisibility(0);
                kgb kgbVar3 = this.O1;
                if (kgbVar3 == null || !kgbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                huaVar.setVisibility(0);
                if (this.S1 == 1) {
                    sa9Var.setVisibility(0);
                    t91Var.setVisibility(0);
                } else {
                    kgb kgbVar4 = this.O1;
                    if (kgbVar4 != null && !TextUtils.isEmpty(kgbVar4.y)) {
                        sa9Var.setVisibility(8);
                        t91Var.setVisibility(0);
                    }
                }
                qneVar.setVisibility(0);
            }
            if (i == 0 && (bjbVar2 = this.z1) != null) {
                bjbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (bjbVar = this.z1) != null) {
                bjbVar.H0.setLayerType(2, null);
            }
            bjb bjbVar4 = this.z1;
            if (bjbVar4 != null) {
                bjbVar4.u1.b(i != 0);
            }
            njbVar.P.b(i != -1);
            n41.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            ih8 ih8Var = this.G1;
            if (ih8Var != null) {
                ih8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            wjb wjbVar = this.n;
            mjb mjbVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    ijb ijbVar2 = new ijb(this, activity, mjbVar);
                    this.v1 = ijbVar2;
                    wjbVar.addView(ijbVar2.d);
                    wjbVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                kgb kgbVar5 = this.O1;
                if (kgbVar5 != null) {
                    this.v1.setEntry(kgbVar5);
                }
            } else if (i7 == 3) {
                mjbVar.a();
                ijb ijbVar3 = this.v1;
                if (ijbVar3 != null) {
                    ijbVar3.a.setCropEditorDrawing(ijbVar3);
                    ijbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    jjb jjbVar2 = new jjb(this, activity, mjbVar);
                    this.w1 = jjbVar2;
                    wjbVar.addView(jjbVar2.e);
                    wjbVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                mjbVar.a();
                jjb jjbVar3 = this.w1;
                if (jjbVar3 != null) {
                    jjbVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        kh8 kh8Var = this.F1;
        boolean z4 = kh8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            kh8 kh8Var2 = this.F1;
            this.z2 = kh8Var2;
            FrameLayout toolsView = kh8Var2 != null ? kh8Var2.getToolsView() : null;
            if (toolsView != null) {
                toolsView.setAlpha(0.0f);
                toolsView.setVisibility(0);
                f = 0.0f;
                arrayList.add(ObjectAnimator.ofFloat(toolsView, (Property<FrameLayout, Float>) View.TRANSLATION_Y, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(toolsView, (Property<FrameLayout, Float>) View.ALPHA, 1.0f));
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
            if (i7 == 1 && kh8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(kh8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, nm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(gp4Var, (Property<gp4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -nm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, nm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -nm.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(gp4Var, (Property<gp4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -nm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, nm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -nm.M(32.0f)));
                }
                ijbVar = this.v1;
                if (ijbVar == null) {
                    q53 q53Var = ijbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var, (Property<q53, Float>) property5, 0.0f, 1.0f));
                        q53 q53Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var2, (Property<q53, Float>) property6, nm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, nm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new oib(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(q53Var, (Property<q53, Float>) property7, 1.0f, 0.0f));
                            q53 q53Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(q53Var3, (Property<q53, Float>) property8, f, nm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, nm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new oib(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                jjbVar = this.w1;
                if (jjbVar != null) {
                    q53 q53Var4 = jjbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var4, (Property<q53, Float>) property9, fArr));
                        q53 q53Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = nm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var5, (Property<q53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = nm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new oib(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var4, (Property<q53, Float>) property11, fArr6));
                        q53 q53Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = nm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(q53Var6, (Property<q53, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = nm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new oib(this, (byte) 4));
                        arrayList.add(ofFloat4);
                    }
                }
                Property property13 = View.ALPHA;
                if (i != -1 || i == 2) {
                    i3 = 1;
                    if (this.S1 == 1) {
                        f3 = 1.0f;
                        float[] fArr11 = new float[i3];
                        fArr11[0] = f3;
                        arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((kgbVar = this.O1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (kgbVar2 = this.O1) != null && kgbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property13, fArr12));
                        kjb kjbVar = this.l0;
                        if (i == i4) {
                            kjbVar.setPivotY(kjbVar.getMeasuredHeight() * 0.2f);
                            i5 = nm.M(164.0f);
                        } else if (i == 0) {
                            kjbVar.setPivotY(kjbVar.getMeasuredHeight() * 0.6f);
                            i5 = nm.M(40.0f);
                        } else if (i == 2) {
                            kjbVar.setPivotY(f);
                            i5 = qneVar.getContentHeight() + nm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (kjbVar.getHeight() - ((int) kjbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(kjbVar, (Property<kjb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(kjbVar, (Property<kjb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(kjbVar, (Property<kjb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        bh8Var = this.J1;
                        if (bh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(bh8Var, (Property<bh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        zg8Var = this.I1;
                        if (zg8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(zg8Var, (Property<zg8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(njbVar, (Property<njb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        j1b j1bVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(j1bVar, (Property<j1b, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(j1bVar, (Property<j1b, Float>) property14, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + njbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - nm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new ajb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (qneVar != null) {
                            kgb kgbVar6 = this.O1;
                            boolean z5 = (kgbVar6 == null || !kgbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (qneVar.n0 != z5 || !z2) {
                                qneVar.n0 = z5;
                                if (!z2) {
                                    qneVar.m0.g(z5, true);
                                }
                                qneVar.invalidate();
                            }
                        }
                        if (!z2) {
                            while (i6 < arrayList.size()) {
                                Animator animator = (Animator) arrayList.get(i6);
                                animator.setDuration(1L);
                                animator.start();
                                i6++;
                            }
                            if (i7 != i) {
                                Q(i7, i);
                                return;
                            }
                            return;
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.v2 = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.v2.setDuration(320L);
                        this.v2.setInterpolator(h63.h);
                        this.v2.addListener(new cy0(this, i7, i, (byte) 3));
                        if (z3) {
                            this.v2.setStartDelay(120L);
                        }
                        this.v2.start();
                        return;
                    }
                } else {
                    i3 = 1;
                }
                f3 = f;
                float[] fArr112 = new float[i3];
                fArr112[0] = f3;
                arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((kgbVar = this.O1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property13, fArr122));
                kjb kjbVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(kjbVar2, (Property<kjb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(kjbVar2, (Property<kjb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                bh8Var = this.J1;
                if (bh8Var != null) {
                }
                zg8Var = this.I1;
                if (zg8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(njbVar, (Property<njb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                j1b j1bVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(j1bVar2, (Property<j1b, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(j1bVar2, (Property<j1b, Float>) property142, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + njbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - nm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (qneVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ijbVar = this.v1;
        if (ijbVar == null) {
        }
        jjbVar = this.w1;
        if (jjbVar != null) {
        }
        Property property132 = View.ALPHA;
        if (i != -1) {
        }
        i3 = 1;
        if (this.S1 == 1) {
        }
        f3 = f;
        float[] fArr1122 = new float[i3];
        fArr1122[0] = f3;
        arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((kgbVar = this.O1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property132, fArr1222));
        kjb kjbVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(kjbVar22, (Property<kjb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(kjbVar22, (Property<kjb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        bh8Var = this.J1;
        if (bh8Var != null) {
        }
        zg8Var = this.I1;
        if (zg8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(njbVar, (Property<njb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        j1b j1bVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(j1bVar22, (Property<j1b, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(j1bVar22, (Property<j1b, Float>) property1422, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + njbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - nm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ut3Var, (Property<ut3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (qneVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        z86 z86Var = this.H;
        if (z86Var != null) {
            z86Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        cjb cjbVar;
        byte b = this.j0;
        ym2 ym2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !ym2Var.e && !H(), z);
        ljb ljbVar = this.E0;
        boolean i = ljbVar.i();
        zm2 zm2Var = this.K0;
        zm2Var.setSelected(i);
        c0(this.r0, ym2Var == null || !ym2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || ym2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (cjbVar = this.F0) == null || !cjbVar.a || ym2Var.e || ljbVar.i()) ? false : true, z);
        c0(zm2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || ym2Var.e) ? false : true, z);
        c0(this.L0, ym2Var.e, z);
        this.S0.e(z, ljbVar.i() ? ljbVar.getFilledProgress() : 0.0f);
        boolean z3 = ym2Var.e;
        ym5 ym5Var = this.r1;
        if (z3) {
            ym5Var.y();
        } else {
            ym5Var.f(true);
        }
        f(this.e2, z);
        nm.U3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        nm.U3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = gj7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = gj7.g1().getFloat("frontflash_warmth", 0.9f);
            ip4 ip4Var = this.s;
            ip4Var.o = f;
            ip4Var.n = ip4.f(f);
            ip4Var.g();
            ip4Var.p = gj7.g1().getFloat("frontflash_intensity", 1.0f);
            ip4Var.i();
        }
    }

    public final void n0() {
        roe roeVar = this.L0;
        roeVar.setTranslationX(-0.0f);
        float alpha = (roeVar.getAlpha() * nm.M(46.0f)) + 0.0f;
        soe soeVar = this.J0;
        soeVar.setTranslationX(-alpha);
        float alpha2 = (soeVar.getAlpha() * nm.M(46.0f)) + alpha;
        zm2 zm2Var = this.K0;
        zm2Var.setTranslationX(-alpha2);
        float alpha3 = (zm2Var.getAlpha() * nm.M(46.0f)) + alpha2;
        roe roeVar2 = this.I0;
        roeVar2.setTranslationX(-alpha3);
        float alpha4 = (roeVar2.getAlpha() * nm.M(46.0f)) + alpha3;
        gp4 gp4Var = this.r0;
        gp4Var.setTranslationX(0.0f);
        qx qxVar = this.M0.a;
        qxVar.setPadding((int) ((gp4Var.getAlpha() * nm.M(46.0f)) + 0.0f + nm.M(8.0f)), 0, (int) (alpha4 + nm.M(8.0f)), 0);
        qxVar.invalidate();
    }

    public final void o() {
        cjb cjbVar = this.F0;
        if (cjbVar == null || cjbVar.getTextureView() == null) {
            this.g2 = false;
            return;
        }
        Bitmap bitmap = this.F0.getTextureView().getBitmap();
        if (bitmap == null) {
            this.g2 = false;
            return;
        }
        int width = bitmap.getWidth() / 12;
        int height = bitmap.getHeight() / 12;
        float f = 0.0f;
        for (int i = 0; i < 10; i++) {
            int i2 = 0;
            while (i2 < 10) {
                i2++;
                f += nm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        pa9 pa9Var = this.l1;
        if (pa9Var != null) {
            int[] iArr = pa9Var.e;
            kgb kgbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (kgbVar == null || !kgbVar.y0) ? 0 : iArr[0] - 1;
                pa9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (kgbVar != null && kgbVar.y0) {
                i = iArr[0];
            }
            pa9Var.L(i);
            pa9 pa9Var2 = this.l1;
            if (pa9Var2 != null) {
                pa9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            cib cibVar = this.u0;
            if (cibVar != null) {
                cibVar.dismiss();
                this.u0 = null;
            }
            kgb kgbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (kgbVar != null && !kgbVar.h) {
                if ((this.w && kgbVar.g) || kgbVar.b != 0) {
                    kgbVar.j = false;
                }
                kgbVar.i(false);
            }
            this.O1 = null;
            a8f a8fVar = this.V;
            mjb mjbVar = this.b1;
            if (a8fVar == null || mjbVar == null) {
                if (mjbVar != null && !z) {
                    mjbVar.set(null);
                }
                e(0.0f, z, new gib(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                rz4.a().c(this.D2);
                int i = this.c;
                yv7.f(i).n(this, yv7.H5);
                yv7.f(i).n(this, yv7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            ccf ccfVar = mjbVar.H;
            if (ccfVar != null) {
                ccfVar.f0();
                mjbVar.H.l0();
                mjbVar.H = null;
            }
            ccf ccfVar2 = mjbVar.y;
            if (ccfVar2 != null) {
                j = ccfVar2.S();
                mjbVar.y.f0();
                mjbVar.y.l0();
                mjbVar.y = null;
            }
            ccf ccfVar3 = mjbVar.e;
            if (ccfVar3 != null) {
                j = ccfVar3.S();
                mjbVar.e.f0();
                mjbVar.e.l0();
                mjbVar.e = null;
            }
            a8fVar.a(Long.valueOf(j), new jib(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        gib gibVar = new gib(this, (byte) 3);
        bjb bjbVar = this.z1;
        kgb kgbVar = this.O1;
        if (bjbVar == null || kgbVar == null) {
            gibVar.run();
            return;
        }
        kgbVar.f();
        boolean l0 = bjbVar.l0();
        boolean z = bjbVar.s0.getPainting().E;
        Utilities.g.b(new fea(this, bjbVar, kgbVar.i0, kgbVar.j0, kgbVar, z, l0, gibVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new cjb(this, activity, gj7.g1().getBoolean("stories_camera", false));
        de9 de9Var = this.S0;
        if (de9Var != null) {
            de9Var.k0 = 0.0f;
            de9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new nib(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : nm.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (gj7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            gj7.g1().edit().putInt("storyhint2", gj7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!pv3.g0(this.F0.getContext()) || !gj7.g1().getBoolean("dualcam", pv3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && gj7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        wd1 wd1Var = this.G0;
        if (wd1Var == null) {
            wd1Var = new wd1(activity, new iib(this, (byte) 4));
            this.G0 = wd1Var;
        }
        wd1Var.a(this.F0);
        h2a h2aVar = this.H0;
        if (h2aVar != null) {
            ljb ljbVar = this.E0;
            Object blurRenderNode = ljbVar.getBlurRenderNode();
            h2aVar.J = ljbVar;
            h2aVar.K = blurRenderNode;
            h2aVar.invalidate();
        }
    }

    public final boolean q0() {
        cjb cjbVar;
        if ((!this.T1 && !this.U1) || (cjbVar = this.F0) == null || !cjbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        kgb kgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (kgbVar = this.O1) == null) {
            return;
        }
        boolean z = kgbVar.K;
        byte b = 1;
        mjb mjbVar = this.b1;
        if (z) {
            bitmap = null;
        } else {
            if (kgbVar.Z0 == null) {
                q = mjbVar.getPhotoBitmap();
            } else {
                nib nibVar = new nib(this, (byte) 4);
                Point point = nm.q;
                q = kgb.q(nibVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            z9f textureView = mjbVar.getTextureView();
            int orientation = mjbVar.getOrientation();
            kgb kgbVar2 = this.O1;
            kh8 kh8Var = new kh8(this.b, textureView, bitmap, null, orientation, kgbVar2 != null ? kgbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = kh8Var;
            this.r.addView(kh8Var);
            ih8 ih8Var = this.G1;
            if (ih8Var != null) {
                ih8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            mjbVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            zg8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            kjb kjbVar = this.l0;
            if (blurControl != null) {
                kjbVar.addView(blurControl);
            }
            bh8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                kjbVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new hib(this, b));
            this.F1.getCancelTextView().setOnClickListener(new hib(this, (byte) 2));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(nm.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        jz4 jz4Var = this.Q0;
        ljb ljbVar = this.E0;
        if (jz4Var != null) {
            boolean z2 = ljbVar != null && ljbVar.i();
            jz4 jz4Var2 = this.Q0;
            if (z2 == jz4Var2.T) {
                return;
            } else {
                jz4Var = jz4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jz4Var != null) {
            v();
        }
        jz4 jz4Var3 = new jz4(this, this.c, this.b, this.a, this.q2, z, !z, ljbVar != null && ljbVar.i());
        this.Q0 = jz4Var3;
        jz4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(ljbVar.i());
        this.Q0.setMaxCount(Math.min(10, um2.b() - ljbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new gib(this, (byte) 17));
        byte b = 2;
        this.Q0.setOnSelectListener(new lq2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new io6(this, b));
        sb6 sb6Var = this.p2;
        if (sb6Var != null) {
            r32 r32Var = this.Q0.e;
            r32Var.B = sb6Var;
            r32Var.k0();
        }
        this.n.addView(this.Q0, nqh.e(-1, -1, yv7.D1));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        Bitmap bitmap;
        boolean z;
        kgb kgbVar;
        mjb mjbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ui9 renderView;
        kjb kjbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        mjb mjbVar2 = this.b1;
        Pair<Integer, Integer> paintSize = mjbVar2.getPaintSize();
        kgb kgbVar2 = this.O1;
        Bitmap decodeFile = (kgbVar2 == null || !(kgbVar2.c || kgbVar2.g || this.L1 != null) || (file2 = kgbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        kgb kgbVar3 = this.O1;
        boolean z6 = false;
        if (kgbVar3 == null || (!(kgbVar3.c || kgbVar3.g || this.L1 != null) || (file = kgbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                kjb kjbVar2 = this.l0;
                int measuredWidth = kjbVar2.getMeasuredWidth();
                int measuredHeight = kjbVar2.getMeasuredHeight();
                kgbVar = this.O1;
                if (kgbVar != null || kgbVar.M) {
                    mjbVar = mjbVar2;
                    z2 = false;
                } else {
                    mjbVar = mjbVar2;
                    z2 = true;
                }
                File file3 = kgbVar != null ? null : kgbVar.L;
                if (kgbVar == null && kgbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (kgbVar != null || kgbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = mjbVar.getOrientation();
                kgb kgbVar4 = this.O1;
                ArrayList arrayList = kgbVar4 != null ? kgbVar4.T0 : null;
                nu6 nu6Var = new nu6();
                p20 p20Var = this.w0;
                mjb mjbVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                bjb bjbVar = new bjb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, kgbVar4, measuredWidth, measuredHeight, nu6Var, this.v0, this.a, p20Var, mjbVar3);
                this.z1 = bjbVar;
                kgb kgbVar5 = this.O1;
                bjbVar.setHasAudio(kgbVar5 == null && kgbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    kjbVar = kjbVar2;
                    kjbVar.addView(this.A1);
                } else {
                    kjbVar = kjbVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    kjbVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    kjbVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    kjbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    kjbVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new gib(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new gib(this, (byte) 14));
                bjb bjbVar2 = this.z1;
                bjbVar2.v0.setVisibility(0);
                bjbVar2.s0.setVisibility(0);
                bjbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        kjb kjbVar22 = this.l0;
        int measuredWidth2 = kjbVar22.getMeasuredWidth();
        int measuredHeight2 = kjbVar22.getMeasuredHeight();
        kgbVar = this.O1;
        if (kgbVar != null) {
        }
        mjbVar = mjbVar2;
        z2 = false;
        if (kgbVar != null) {
        }
        if (kgbVar == null) {
        }
        z3 = false;
        if (kgbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = mjbVar.getOrientation();
        kgb kgbVar42 = this.O1;
        ArrayList arrayList2 = kgbVar42 != null ? kgbVar42.T0 : null;
        nu6 nu6Var2 = new nu6();
        p20 p20Var2 = this.w0;
        mjb mjbVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        bjb bjbVar3 = new bjb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, kgbVar42, measuredWidth2, measuredHeight2, nu6Var2, this.v0, this.a, p20Var2, mjbVar32);
        this.z1 = bjbVar3;
        kgb kgbVar52 = this.O1;
        bjbVar3.setHasAudio(kgbVar52 == null && kgbVar52.y != null);
        this.z1.setBlurManager(this.v0);
        this.r.addView(this.z1);
        renderView = this.z1.getRenderView();
        this.A1 = renderView;
        if (renderView == null) {
        }
        renderInputView = this.z1.getRenderInputView();
        this.B1 = renderInputView;
        if (renderInputView != null) {
        }
        textDimView = this.z1.getTextDimView();
        this.C1 = textDimView;
        if (textDimView != null) {
        }
        entitiesView = this.z1.getEntitiesView();
        this.D1 = entitiesView;
        if (entitiesView != null) {
        }
        selectionEntitiesView = this.z1.getSelectionEntitiesView();
        this.E1 = selectionEntitiesView;
        if (selectionEntitiesView != null) {
        }
        V();
        this.z1.setOnDoneButtonClickedListener(new gib(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new gib(this, (byte) 14));
        bjb bjbVar22 = this.z1;
        bjbVar22.v0.setVisibility(0);
        bjbVar22.s0.setVisibility(0);
        bjbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        wd1 wd1Var = this.G0;
        if (wd1Var != null) {
            wd1Var.f = null;
            Utilities.e.a((a79) wd1Var.h);
            this.G0 = null;
            ljb ljbVar = this.E0;
            if (ljbVar != null) {
                ljbVar.c.b(null);
            }
        }
        h2a h2aVar = this.H0;
        if (h2aVar != null) {
            h2aVar.J = null;
            h2aVar.K = null;
            h2aVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new gib(this, (byte) 9));
                return;
            }
            b0(new gib(this, (byte) 10));
            this.F0.destroy(true, null);
            nm.F2(this.F0);
            ljb ljbVar2 = this.E0;
            if (ljbVar2 != null) {
                ljbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        jz4 jz4Var = this.Q0;
        if (jz4Var == null) {
            return;
        }
        this.n.removeView(jz4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        xxa xxaVar = this.s2;
        if (xxaVar != null) {
            xxaVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        kh8 kh8Var = this.F1;
        if (kh8Var == null) {
            return;
        }
        kh8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        kjb kjbVar = this.l0;
        if (textureView != null) {
            kjbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        zg8 zg8Var = this.I1;
        if (zg8Var != null) {
            kjbVar.removeView(zg8Var);
            this.I1 = null;
        }
        bh8 bh8Var = this.J1;
        if (bh8Var != null) {
            kjbVar.removeView(bh8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        bjb bjbVar = this.z1;
        if (bjbVar != null) {
            bjbVar.v0.removeAllViews();
            bjb bjbVar2 = this.z1;
            vd1 vd1Var = bjbVar2.Q1;
            if (vd1Var != null) {
                vd1Var.b.e();
                wd1 wd1Var = vd1Var.c;
                if (wd1Var != null) {
                    wd1Var.e();
                    vd1Var.c = null;
                }
            }
            bjbVar2.s0.h();
            bjbVar2.v0.setVisibility(8);
            bjbVar2.u0.setVisibility(8);
            bjbVar2.i0.postRunnable(new yt6((byte) 10));
            o58 o58Var = bjbVar2.U1;
            if (o58Var != null) {
                o58Var.dismiss();
            }
            po2 po2Var = bjbVar2.z1;
            if (po2Var != null) {
                po2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            ui9 ui9Var = this.A1;
            kjb kjbVar = this.l0;
            if (ui9Var != null) {
                kjbVar.removeView(ui9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                kjbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                kjbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                kjbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                kjbVar.removeView(view4);
                this.E1 = null;
            }
        }
    }

    public final Drawable z() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        return bitmap != null ? new BitmapDrawable(bitmap) : this.b.getResources().getDrawable(R.drawable.icplaceholder);
    }
}
