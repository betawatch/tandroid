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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xlb implements ov7 {
    public static xlb H2;
    public mn2 A0;
    public View A1;
    public final skb A2;
    public final llb B0;
    public View B1;
    public boolean B2;
    public clb C0;
    public sh8 C1;
    public boolean C2;
    public ud1 D0;
    public final qh8 D1;
    public boolean D2;
    public final u86 E;
    public final b3a E0;
    public TextureView E1;
    public hlb E2;
    public ValueAnimator F;
    public final x3c F0;
    public ih8 F1;
    public float F2;
    public slb G;
    public final y3c G0;
    public kh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final x3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final drc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public gib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public iy4 N0;
    public long N1;
    public long O;
    public vt3 O0;
    public boolean O1;
    public boolean P;
    public final we9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final ukb R0;
    public boolean R1;
    public wmc S;
    public final no4 S0;
    public boolean S1;
    public int T;
    public final no4 T0;
    public boolean T1;
    public int U;
    public final rm5 U0;
    public float U1;
    public int V;
    public final rm5 V0;
    public int V1;
    public boolean W;
    public final sed W0;
    public boolean W1;
    public boolean X;
    public final vm5 X0;
    public boolean X1;
    public boolean Y;
    public final mlb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final u2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final uqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final fv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final nlb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final tkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ft3 f1;
    public Runnable f2;
    public byte g0;
    public eb9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final hb9 h1;
    public teb h2;
    public final klb i0;
    public eb9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final vm5 l1;
    public boolean l2;
    public final lib m0;
    public final vm5 m1;
    public nb6 m2;
    public final wlb n;
    public final FrameLayout n0;
    public final vm5 n1;
    public ju6 n2;
    public final no4 o0;
    public final vm5 o1;
    public ValueAnimator o2;
    public final hba p0;
    public final gv8 p1;
    public nza p2;
    public final wva q0;
    public final tfc q1;
    public Boolean q2;
    public final plb r;
    public bkb r0;
    public kd1 r1;
    public ikb r2;
    public final po4 s;
    public final cn0 s0;
    public ilb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public jlb t1;
    public boolean t2;
    public final qz8 u0;
    public final u2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public blb w1;
    public tlb w2;
    public long x;
    public String x0;
    public pj9 x1;
    public boolean x2;
    public olb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public gkb y2;
    public zjb z0;
    public View z1;
    public f33 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [skb] */
    public xlb(Activity activity, int i) {
        s83 s83Var = new s83();
        this.a = s83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new zjb();
        this.I1 = null;
        this.J1 = null;
        this.K1 = null;
        this.P1 = 0;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.V1 = -3;
        this.X1 = false;
        xkb xkbVar = new xkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new py4() { // from class: skb
            @Override // py4
            public final void a(my4 my4Var, int[] iArr) {
                we9 we9Var = xlb.this.P0;
                if (we9Var != null) {
                    we9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        bm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        wlb wlbVar = new wlb(this, activity);
        this.n = wlbVar;
        byte b = 7;
        mkb mkbVar = new mkb(this, b);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(wlbVar, mkbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        po4 po4Var = new po4(activity, windowManager, this.n, layoutParams);
        this.s = po4Var;
        po4Var.a(new flb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wlb wlbVar2 = this.n;
        plb plbVar = new plb(this, activity);
        this.r = plbVar;
        wlbVar2.addView(plbVar);
        plb plbVar2 = this.r;
        klb klbVar = new klb(this, activity);
        this.i0 = klbVar;
        plbVar2.addView(klbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new v10();
        plb plbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        plbVar3.addView(frameLayout);
        plb plbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        plbVar4.addView(frameLayout2);
        plb plbVar5 = this.r;
        lib libVar = new lib((byte) 1, activity, this);
        this.m0 = libVar;
        plbVar5.addView(libVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        plb plbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        plbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        llb llbVar = new llb(this, activity, this.s0, this.r, s83Var);
        this.B0 = llbVar;
        wlb wlbVar3 = this.n;
        Objects.requireNonNull(wlbVar3);
        byte b3 = 20;
        llbVar.setCancelGestures(new y8b(wlbVar3, b3));
        this.B0.setResetState(new gkb(this, (byte) 21));
        this.i0.addView(this.B0, j3f.e(-1, -1, sv7.D1));
        this.B0.setOnClickListener(new okb(this, (byte) 13));
        klb klbVar2 = this.i0;
        boolean z = this.K;
        klbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        klb klbVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = jsc.a;
        klbVar3.setOutlineProvider(new hsc(0, M));
        this.i0.setClipToOutline(true);
        gkb gkbVar = new gkb(this, (byte) 22);
        qh8 qh8Var = new qh8(activity);
        qh8Var.a = new TextPaint(1);
        qh8Var.b = new TextPaint(1);
        f73 f73Var = f73.h;
        qh8Var.s = new gn(qh8Var, 0L, 350L, f73Var);
        qh8Var.J = new j38(qh8Var, b3);
        qh8Var.y = gkbVar;
        this.D1 = qh8Var;
        mlb mlbVar = new mlb(this, activity, this.s0, this.t0);
        this.Y0 = mlbVar;
        mlbVar.setCollageView(this.B0);
        mlb mlbVar2 = this.Y0;
        mlbVar2.w = new gkb(this, (byte) 23);
        mlbVar2.setOnTapListener(new gkb(this, (byte) 24));
        this.Y0.setVisibility(8);
        mlb mlbVar3 = this.Y0;
        mlbVar3.O = new gkb(this, (byte) 25);
        this.i0.addView(mlbVar3, j3f.e(-1, -1, sv7.D1));
        this.i0.addView(this.D1, j3f.e(-1, -1, sv7.D1));
        wlb wlbVar4 = this.n;
        byte b4 = 13;
        nlb nlbVar = new nlb(this, activity, wlbVar4, wlbVar4, this.r, s83Var, this.s0);
        this.d1 = nlbVar;
        nlbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new kja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new hkb(this, (byte) 14));
        byte b5 = 5;
        this.d1.setOnPeriodUpdate(new hkb(this, b5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new hkb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new hkb(this, b));
        qz8 qz8Var = new qz8(b4, activity, this);
        this.u0 = qz8Var;
        this.r.addView(qz8Var);
        u2c u2cVar = new u2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = u2cVar;
        u2cVar.setOnTimelineClick(new gkb(this, (byte) 17));
        this.a1.setOnHeightChange(new gkb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, j3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        uqc uqcVar = new uqc(activity);
        this.b1 = uqcVar;
        uqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, j3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, j3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, j3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        u2c u2cVar2 = new u2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = u2cVar2;
        u2cVar2.Y0 = true;
        u2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, j3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tkb tkbVar = new tkb(this, activity, s83Var, this.s0);
        this.e1 = tkbVar;
        tkbVar.setVisibility(8);
        this.m0.addView(this.e1, j3f.e(-1, -2, 85));
        no4 no4Var = new no4(activity);
        this.o0 = no4Var;
        no4Var.setContentDescription(ii6.M0(2131754874, null));
        no4 no4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        no4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        no4 no4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        no4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(eyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new okb(this, (byte) 2));
        this.j0.addView(this.o0, j3f.e(56, 56, 51));
        this.s.a(this.o0);
        hba hbaVar = new hba(activity, i);
        this.p0 = hbaVar;
        hbaVar.a(false, false);
        this.p0.setOnClickListener(new ly8(this, activity, (byte) 29));
        this.j0.addView(this.p0, j3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        wva wvaVar = new wva(activity);
        this.q0 = wvaVar;
        wvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(ii6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, j3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, j3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        hkb hkbVar = new hkb(this, b2);
        wlb wlbVar5 = this.n;
        ft3 ft3Var = new ft3(activity);
        ft3Var.x = true;
        ft3Var.y = true;
        ft3Var.h = hkbVar;
        ft3Var.a = i;
        ft3Var.b = wlbVar5;
        ft3Var.setScaleType(scaleType);
        ft3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ft3Var.setBackground(eyb.c0(553648127, 1, -1));
        ft3Var.setVisibility(8);
        ft3Var.setAlpha(0.0f);
        ft3Var.setOnClickListener(new vh3(ft3Var, b5));
        ft3Var.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        ft3Var.d();
        this.f1 = ft3Var;
        vm5 vm5Var = new vm5(activity, 1);
        vm5Var.o(1.0f, -71.0f);
        vm5Var.d = 2000L;
        vm5Var.V = false;
        vm5Var.I.r(true, false);
        this.l1 = vm5Var;
        vm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        hb9 hb9Var = new hb9(activity);
        this.h1 = hb9Var;
        hb9Var.setScaleType(scaleType);
        hb9 hb9Var2 = this.h1;
        gib gibVar = this.L1;
        hb9Var2.setImageResource((gibVar == null || !gibVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(eyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new okb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(eyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new okb(this, (byte) 4));
        this.k0.addView(this.k1, j3f.r(46, 56, 53));
        this.k0.addView(this.h1, j3f.r(46, 56, 53));
        this.k0.addView(this.f1, j3f.e(46, 56, 53));
        x3c x3cVar = new x3c(activity);
        this.F0 = x3cVar;
        x3cVar.setBackground(eyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new okb(this, b5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, j3f.e(56, 56, 53));
        y3c y3cVar = new y3c(activity);
        this.G0 = y3cVar;
        y3cVar.setContentDescription(ii6.M0(2131754882, null));
        this.G0.setOnClickListener(new okb(this, (byte) 6));
        boolean g0 = bv3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, j3f.e(56, 56, 53));
        rn2 rn2Var = new rn2(activity);
        this.H0 = rn2Var;
        rn2Var.setContentDescription(ii6.M0(2131754891, null));
        this.H0.setBackground(eyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new okb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, j3f.e(56, 56, 53));
        x3c x3cVar2 = new x3c(activity);
        this.I0 = x3cVar2;
        x3cVar2.setContentDescription(ii6.M0(2131754890, null));
        this.I0.setBackground(eyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new okb(this, b2));
        this.s.a(this.I0);
        this.j0.addView(this.I0, j3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new hkb(this, (byte) 9));
        this.j0.addView(this.J0, j3f.e(-1, 56, 53));
        vm5 vm5Var2 = new vm5(activity, 1);
        vm5Var2.o(1.0f, -20.0f);
        vm5Var2.d = 5000L;
        vm5Var2.j(true);
        vm5Var2.u(ii6.M0(2131744273, null));
        vm5Var2.r0 = new hxa((byte) 6);
        this.m1 = vm5Var2;
        vm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        vm5 vm5Var3 = new vm5(activity, 2);
        vm5Var3.o(0.0f, 28.0f);
        vm5Var3.d = 5000L;
        vm5Var3.q(true);
        this.n1 = vm5Var3;
        this.j0.addView(vm5Var3, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        vm5 vm5Var4 = new vm5(activity, 1);
        vm5Var4.o(1.0f, -20.0f);
        vm5Var4.d = 5000L;
        vm5Var4.u(ii6.M0(2131744261, null));
        this.o1 = vm5Var4;
        vm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        drc drcVar = new drc(activity);
        Paint paint = new Paint(1);
        drcVar.a = paint;
        Paint paint2 = new Paint(1);
        drcVar.b = paint2;
        drcVar.e = new gn(drcVar, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        drcVar.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(drcVar);
        ioVar.b = 1;
        drcVar.a(0L, false);
        this.K0 = drcVar;
        i0(false, false);
        this.j0.addView(this.K0, j3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        we9 we9Var = new we9(activity);
        this.P0 = we9Var;
        we9Var.setDelegate(xkbVar);
        we9 we9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        we9Var2.o0 = -1.0f;
        we9Var2.p0 = z2;
        we9Var2.invalidate();
        this.l0.addView(this.P0, j3f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ii6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, j3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new okb(this, (byte) 9));
        vm5 vm5Var5 = new vm5(activity, 3);
        vm5Var5.q(true);
        vm5Var5.u(ii6.M0(2131744271, null));
        vm5Var5.h = bm.M(320.0f);
        vm5Var5.d = 5000L;
        vm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = vm5Var5;
        this.l0.addView(vm5Var5, j3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        sed sedVar = new sed(activity);
        this.W0 = sedVar;
        sedVar.N = false;
        sedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, j3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new mkb(this, b2));
        sed sedVar2 = this.W0;
        this.U1 = 0.0f;
        sedVar2.b(false, 0.0f);
        b3a b3aVar = new b3a(activity, i, new gkb(this, (byte) 20));
        this.E0 = b3aVar;
        b3aVar.c = new hkb(this, (byte) 10);
        this.l0.addView(b3aVar, j3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        ukb ukbVar = new ukb(this, activity);
        this.R0 = ukbVar;
        ukbVar.setOnSwitchModeListener(new hkb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new hkb(this, (byte) 12));
        this.n0.addView(this.R0, j3f.e(-1, 48, 55));
        this.s.a(this.R0);
        no4 no4Var4 = new no4(activity);
        this.S0 = no4Var4;
        no4Var4.setContentDescription(ii6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(eyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, j3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new okb(this, (byte) 10));
        no4 no4Var5 = new no4(activity);
        this.T0 = no4Var5;
        no4Var5.setContentDescription(ii6.M0(2131748508, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(eyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, j3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new okb(this, (byte) 11));
        rm5 rm5Var = new rm5(activity);
        this.U0 = rm5Var;
        this.n0.addView(rm5Var, j3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        rm5 rm5Var2 = new rm5(activity);
        this.V0 = rm5Var2;
        rm5Var2.a.t(ii6.M0(2131744260, null), false, true);
        rm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, j3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ii6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new okb(this, (byte) 12));
        this.n0.addView(this.v1, j3f.d(-1, 48.0f, sv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        fv8 fv8Var = new fv8(activity);
        fv8Var.b = new ArrayList();
        fv8Var.e = true;
        fv8Var.h = true;
        View view = new View(activity);
        fv8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        fv8Var.addView(view, j3f.e(-1, -1, sv7.D1));
        fv8Var.a(0, R.drawable.media_draw, ii6.M0(2131754809, null));
        fv8Var.a(2, R.drawable.msg_photo_sticker, ii6.M0(2131754751, null));
        fv8Var.a(1, R.drawable.msg_photo_text2, ii6.M0(2131754802, null));
        fv8Var.a(3, R.drawable.media_crop, ii6.M0(2131751658, null));
        fv8Var.a(4, R.drawable.msg_photo_settings, ii6.M0(2131754806, null));
        String M0 = ii6.M0(2131745274, null);
        fv8Var.d = M0;
        fv8Var.e = true;
        ev8 ev8Var = new ev8(fv8Var, activity, M0, true);
        fv8Var.c = ev8Var;
        ev8Var.setContentDescription(ii6.M0(2131745274, null));
        fv8Var.addView(fv8Var.c, j3f.c(-2.0f, -2));
        fv8Var.e();
        this.c1 = fv8Var;
        fv8Var.setVisibility(8);
        this.c1.setOnClickListener(new hkb(this, (byte) 13));
        this.n0.addView(this.c1, j3f.e(-1, 52, 23));
        tfc tfcVar = new tfc(activity);
        this.q1 = tfcVar;
        tfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, j3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        gv8 gv8Var = new gv8(activity, i, s83Var);
        this.p1 = gv8Var;
        this.i0.addView(gv8Var, j3f.e(-1, -1, sv7.D1));
        m0(false);
    }

    public static xlb D(Activity activity, int i) {
        xlb xlbVar = H2;
        if (xlbVar != null && (xlbVar.b != activity || xlbVar.c != i)) {
            xlbVar.p(false);
            xlbVar = null;
            H2 = null;
        }
        if (xlbVar != null) {
            return xlbVar;
        }
        xlb xlbVar2 = new xlb(activity, i);
        H2 = xlbVar2;
        return xlbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new glb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xlb xlbVar = H2;
        if (xlbVar != null) {
            xlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        gib gibVar = this.L1;
        if (gibVar != null) {
            return gibVar.r();
        }
        return 1;
    }

    public final String B() {
        clb clbVar = this.C0;
        if (clbVar == null || clbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final vt3 C() {
        if (this.O0 == null) {
            vt3 vt3Var = new vt3(this.b);
            this.O0 = vt3Var;
            this.l0.addView(vt3Var, j3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        clb clbVar = this.C0;
        if (clbVar == null || clbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getNextFlashMode();
        }
        n();
        ArrayList arrayList = this.v2;
        return (String) arrayList.get(this.u2 + 1 >= arrayList.size() ? 0 : this.u2 + 1);
    }

    public final ImageView F() {
        if (this.j1 == null) {
            eb9 eb9Var = new eb9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = eb9Var;
            eb9Var.h = true;
            gib gibVar = this.L1;
            if (gibVar == null || !gibVar.y0) {
                eb9Var.L(0);
                this.i1.I(0);
            } else {
                eb9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int u0 = eyb.u0(eyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(eyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new okb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, j3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        blb blbVar = this.w1;
        if (blbVar == null) {
            return;
        }
        this.w2 = null;
        blbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-bm.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(bm.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-bm.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        iy4 iy4Var;
        if (this.X || (iy4Var = this.N0) == null) {
            return false;
        }
        return iy4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        gib gibVar;
        gib gibVar2;
        o61 o61Var;
        wva wvaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        gib gibVar3;
        gib gibVar4;
        gib gibVar5;
        gib gibVar6;
        clb clbVar;
        byte b = this.g0;
        if (i == b) {
            return;
        }
        this.g0 = i;
        AnimatorSet animatorSet = this.j2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        N(b, i);
        fv8 fv8Var = this.c1;
        if (fv8Var != null) {
            fv8Var.b(i == 1, z);
        }
        qn2 qn2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !qn2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || qn2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        llb llbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (clbVar = this.C0) == null || !clbVar.a || qn2Var.e || llbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || qn2Var.e) ? false : true, z);
        m0(z);
        ft3 ft3Var = this.f1;
        n91 n91Var = this.k1;
        hb9 hb9Var = this.h1;
        u2c u2cVar = this.u1;
        u2c u2cVar2 = this.a1;
        o61 o61Var2 = this.v1;
        wva wvaVar2 = this.q0;
        nlb nlbVar = this.d1;
        rm5 rm5Var = this.V0;
        rm5 rm5Var2 = this.U0;
        b3a b3aVar = this.E0;
        mlb mlbVar = this.Y0;
        lib libVar = this.m0;
        ukb ukbVar = this.R0;
        we9 we9Var = this.P0;
        if (!z) {
            clb clbVar2 = this.C0;
            if (clbVar2 != null) {
                clbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            mlbVar.setAlpha(((i != 1 || llbVar.i()) && i != 2) ? 0.0f : 1.0f);
            llbVar.setAlpha((i == 0 || (i == 1 && llbVar.i())) ? 1.0f : 0.0f);
            we9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            we9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            b3aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            ukbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            ukbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            rm5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            rm5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            libVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            libVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            nlbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            hb9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            n91Var.setAlpha((i != 1 || (this.P1 != 1 && ((gibVar2 = this.L1) == null || TextUtils.isEmpty(gibVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ft3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (gibVar = this.L1) != null && gibVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            u2cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            u2cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            wvaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        clb clbVar3 = this.C0;
        if (clbVar3 != null) {
            o61Var = o61Var2;
            wvaVar = wvaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(clbVar3, (Property<clb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o61Var = o61Var2;
            wvaVar = wvaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || llbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(mlbVar, (Property<mlb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && llbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(llbVar, (Property<llb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(we9Var, (Property<we9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(we9Var, (Property<we9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(b3aVar, (Property<b3a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(ukbVar, (Property<ukb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(ukbVar, (Property<ukb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(rm5Var2, (Property<rm5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(rm5Var, (Property<rm5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(libVar, (Property<lib, Float>) property, ((i == 1 && ((gibVar6 = this.L1) == null || gibVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((gibVar5 = this.L1) == null || gibVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(libVar, (Property<lib, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(u2cVar2, (Property<u2c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(u2cVar, (Property<u2c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((gibVar4 = this.L1) == null || TextUtils.isEmpty(gibVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (gibVar3 = this.L1) != null && gibVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<sed, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new ykb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(f73.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(libVar, (Property<lib, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(u2cVar2, (Property<u2c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(u2cVar, (Property<u2c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((gibVar4 = this.L1) == null || TextUtils.isEmpty(gibVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<sed, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new ykb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(f73.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        teb tebVar = this.h2;
        if (tebVar != null) {
            bm.r(tebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new teb((Object) this, (Object) runnable, (byte) 27);
        mlb mlbVar = this.Y0;
        mlbVar.setAlpha(0.0f);
        mlbVar.setVisibility(0);
        mlbVar.n(this.L1, this.h2, j);
        mlbVar.q(this.L1, false);
        bm.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        gib gibVar;
        gib gibVar2;
        gib gibVar3;
        blb blbVar;
        gib gibVar4;
        blb blbVar2;
        blb blbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            nlb nlbVar = this.d1;
            if (nlbVar != null && nlbVar.O1) {
                nlbVar.N1 = false;
                nlbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                we9 we9Var = this.P0;
                if (we9Var.s0) {
                    we9Var.s0 = false;
                    we9Var.w0 = SystemClock.elapsedRealtime();
                    we9Var.v0 = true;
                    ((xkb) we9Var.a).e(false);
                    we9Var.K.c(false);
                    we9Var.L.c(false);
                    we9Var.M.c(false);
                    we9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !nlbVar.p()) {
                tkb tkbVar = this.e1;
                if (tkbVar.N) {
                    tkbVar.d(false, true);
                    return false;
                }
                iy4 iy4Var = this.N0;
                if (iy4Var != null) {
                    t7 t7Var = iy4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (iy4Var.w.c()) {
                        bm.w1(searchField);
                        return false;
                    }
                    iy4Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (blbVar3 = this.w1) == null || !blbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    llb llbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = llbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((vn2) obj).n != null) {
                                llbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((gibVar2 = this.L1) == null || (!gibVar2.n && !gibVar2.u)) && !this.v0)) {
                        if (gibVar2 != null && gibVar2.g && ((blbVar2 = this.w1) == null || !blbVar2.l0())) {
                            gib gibVar5 = this.L1;
                            if (!gibVar5.j) {
                            }
                        }
                        blb blbVar4 = this.w1;
                        if (blbVar4 == null || !blbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !llbVar.i() && (((blbVar = this.w1) == null || !blbVar.l0()) && ((gibVar4 = this.L1) == null || gibVar4.Z0 == null))) || !this.c1.h) && (((gibVar3 = this.L1) == null || !gibVar3.g || (!gibVar3.n && !gibVar3.u)) && !this.v0 && (gibVar3 == null || !gibVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            s83 s83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, this.b);
                            String M0 = ii6.M0(2131751364, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = ii6.M0(2131746920, null);
                            gib gibVar6 = this.L1;
                            if (gibVar6 != null && !gibVar6.g && !gibVar6.o) {
                                alertDialog$Builder.h(ii6.M0(gibVar6.c ? 2131744210 : 2131744042, null), new mkb(this, (byte) 9));
                            }
                            gib gibVar7 = this.L1;
                            alertDialog$Builder.j(ii6.M0((gibVar7 == null || !gibVar7.c || gibVar7.g) ? 2131751365 : 2131744243, null), new mkb(this, (byte) 10));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = eyb.k7;
                                gzb.X((TextView) d, i2, s83Var);
                                xv9 V = eyb.V(hp2.o(eyb.u0(i2, s83Var), 51), 6, 6);
                                czb g = gzb.g(i2, 51);
                                d.setBackground(V);
                                gzb.j(d, V, null, g, s83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (gibVar = this.L1) == null || gibVar.b0) {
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
        we9 we9Var = this.P0;
        if (i == 0) {
            u(false);
            we9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        nlb nlbVar = this.d1;
        lib libVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            libVar.setVisibility(i2 == 1 ? 0 : 8);
            nlbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        uqc uqcVar = this.b1;
        mlb mlbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            libVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            mlbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            tfc tfcVar = this.q1;
            tfcVar.setAlpha(0.0f);
            tfcVar.setVisibility(8);
            uqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        qh8 qh8Var = this.D1;
        if (i2 == 1) {
            gib gibVar = this.L1;
            if (gibVar == null || !gibVar.n) {
                t();
                G();
            }
            if (qh8Var != null) {
                qh8Var.setAllowTouch(false);
            }
            mlbVar.x(2, false);
            mlbVar.x(3, false);
            mlbVar.x(4, false);
            mlbVar.x(5, false);
            mlbVar.x(7, false);
            gib gibVar2 = this.L1;
            j = 0;
            uqcVar.setVisibility((gibVar2 == null || gibVar2.h0 < 30000) ? 8 : 0);
            libVar.setAlpha(1.0f);
            libVar.setTranslationY(0.0f);
            gib gibVar3 = this.L1;
            nlbVar.setVisibility((gibVar3 == null || gibVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            vt3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            we9Var.h();
        }
        this.W1 = false;
        if (qh8Var != null) {
            qh8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (nlbVar != null) {
            nlbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            qy6.d0(i4).D(0);
            qy6.d0(i4).Y0(false, true, false, 0);
            qy6.d0(i4).Y0(false, true, false, 2);
            cgb O1 = mj7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            mj7.s1(i4).O1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0652  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        llb llbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        gib gibVar;
        boolean z;
        String str2;
        u2c u2cVar;
        tkb tkbVar;
        t06 t06Var;
        boolean z2;
        qh8 qh8Var;
        vm5 vm5Var;
        blb blbVar;
        vm5 vm5Var2;
        gib gibVar2;
        long j;
        gib gibVar3;
        File file;
        p2c p2cVar;
        hb9 hb9Var;
        CharSequence charSequence2;
        boolean z3;
        gib gibVar4;
        uy n;
        gib gibVar5;
        voc textureView;
        gib gibVar6;
        llb llbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            we9 we9Var = this.P0;
            we9Var.setVisibility(0);
            if (we9Var != null) {
                we9Var.g(false);
            }
            this.R0.setVisibility(0);
            sed sedVar = this.W0;
            sedVar.setVisibility(0);
            sedVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            gib gibVar7 = this.L1;
            if (gibVar7 != null) {
                gibVar7.i(false);
                this.L1 = null;
            }
            if (llbVar2 != null) {
                llbVar2.b();
                we9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new gkb(this, (byte) 11));
            vt3 vt3Var = this.O0;
            if (vt3Var != null) {
                vt3Var.setVisibility(8);
            }
            this.X0.f(true);
            vm5 vm5Var3 = this.m1;
            if (vm5Var3 != null) {
                vm5Var3.f(true);
            }
        }
        u2c u2cVar2 = this.a1;
        lib libVar = this.m0;
        hb9 hb9Var2 = this.h1;
        fv8 fv8Var = this.c1;
        mlb mlbVar = this.Y0;
        nlb nlbVar = this.d1;
        wva wvaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            gib gibVar8 = i2 == 1 ? this.L1 : null;
            ft3 ft3Var = this.f1;
            ft3Var.setEntry(gibVar8);
            int i5 = this.P1;
            llbVar = llbVar2;
            n91 n91Var = this.k1;
            if (i5 == 1) {
                hb9Var2.setVisibility(0);
                gib gibVar9 = this.L1;
                f0(gibVar9 != null && gibVar9.Y, false);
                n91Var.setVisibility(0);
                mlbVar.x(-9982, false);
                ((ho8) n91Var.c).a(mlbVar.j(), false);
                wvaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                gib gibVar10 = this.L1;
                if (gibVar10 == null || TextUtils.isEmpty(gibVar10.y)) {
                    r8 = 0;
                    wvaVar.setRightPadding(bm.M(48.0f));
                } else {
                    hb9Var2.setVisibility(8);
                    r8 = 0;
                    n91Var.setVisibility(0);
                    ((ho8) n91Var.c).a(true, false);
                    wvaVar.setRightPadding(bm.M(48.0f));
                }
            }
            ft3Var.setVisibility(r8);
            gib gibVar11 = this.L1;
            if (gibVar11 == null || !gibVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            fv8Var.setVisibility(r8);
            mlbVar.setVisibility(r8);
            gib gibVar12 = this.L1;
            nlbVar.setVisibility(((gibVar12 == null || gibVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            gib gibVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((gibVar13 == null || gibVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            libVar.setVisibility(0);
            libVar.clearFocus();
            gib gibVar14 = this.L1;
            nlbVar.A(gibVar14 == null ? 86400 : gibVar14.I0, false);
            nlbVar.setPeriodVisible(!mj7.s1(i4).N3() && ((gibVar = this.L1) == null || !gibVar.g));
            gib gibVar15 = this.L1;
            nlbVar.setHasRoundVideo((gibVar15 == null || gibVar15.o0 == null) ? false : true);
            if (nlbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                gib gibVar16 = this.L1;
                if (gibVar16 == null || !gibVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    nlbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = gibVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = tlc.r(mj7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        gib gibVar17 = this.L1;
                        append = new SpannableStringBuilder(bb7.l6()).append((CharSequence) " ").append((CharSequence) r);
                        gibVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-si3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        gib gibVar18 = this.L1;
                        append = new SpannableStringBuilder(bb7.l6()).append((CharSequence) " ").append(charSequence3);
                        gibVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ii6.M0(2131744295, null));
                        i3 = i4;
                        spannableString.setSpan(new v97((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    nlbVar.v(append, str);
                }
            }
            gib gibVar19 = this.L1;
            boolean z4 = (gibVar19 != null && gibVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = u2cVar2.k0;
            u2cVar2.k0 = z4;
            u2cVar2.j0.f(z4, true);
            u2cVar2.invalidate();
        } else {
            llbVar = llbVar2;
            i3 = i4;
            charSequence = "";
        }
        o61 o61Var = this.v1;
        u2c u2cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            wvaVar.setVisibility(0);
            u2cVar3.setVisibility(0);
            gib gibVar20 = this.L1;
            if (gibVar20 == null || !gibVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                wvaVar.l(ii6.M0(2131745997, null), false);
            }
            libVar.setVisibility(0);
            o61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            wvaVar.l(ii6.M0(2131745997, str2), z);
        }
        tkb tkbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            gib gibVar21 = this.L1;
            boolean z6 = (gibVar21 == null || gibVar21.J0 == 0) ? false : true;
            boolean z7 = gibVar21 != null && gibVar21.g;
            String M02 = ii6.M0(z7 ? 2131751313 : z6 ? 2131743362 : 2131747896, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, fv8Var.d) && z8 == fv8Var.e) {
                hb9Var = hb9Var2;
            } else {
                fv8Var.removeView(fv8Var.c);
                hb9Var = hb9Var2;
                Context context = fv8Var.getContext();
                fv8Var.d = M02;
                fv8Var.e = z8;
                ev8 ev8Var = new ev8(fv8Var, context, M02, z8);
                fv8Var.c = ev8Var;
                ev8Var.setContentDescription(M02);
                fv8Var.addView(fv8Var.c, j3f.c(-2.0f, -2));
                fv8Var.e();
            }
            u2cVar3.setVisibility(8);
            o61Var.setVisibility(8);
            if (!this.i2) {
                gib gibVar22 = this.L1;
                if (gibVar22 == null || !gibVar22.u) {
                    mlbVar.set(gibVar22);
                } else {
                    mlbVar.l(gibVar22);
                }
            }
            this.i2 = false;
            nlbVar.f.getEditText().setOnPremiumMenuLockClickListener(mj7.s1(i3).m5() ? null : new gkb(this, (byte) 12));
            tkbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                tkbVar2.d(false, false);
                tkbVar2.c = arrayList;
                tkbVar2.d = arrayList2;
                tkbVar2.e = arrayList3;
                tkbVar2.x = new vub(Integer.toString(arrayList.size()), 20.0f, bm.q1("fonts/num.otf"));
                tkbVar2.L = new vub(ii6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                tkbVar2.b.h3.O(false);
                tkbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            u2cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((gibVar6 = this.L1) != null && (gibVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                gib gibVar23 = this.L1;
                if (gibVar23 == null || !(gibVar23.c || gibVar23.g || this.v0)) {
                    nlbVar.W = true;
                    charSequence2 = charSequence;
                    nlbVar.f.setText(charSequence2);
                    gib gibVar24 = this.L1;
                    fv8Var.d(4, gibVar24 != null || ((!gibVar24.u || gibVar24.K) && !gibVar24.v()));
                    boolean z10 = o21.a;
                    fv8Var.d(3, false);
                    if (!this.O1 && !nlbVar.o()) {
                        cgb O1 = mj7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((gibVar5 = this.L1) != null && (gibVar5.g || gibVar5.J0 != 0))) {
                            z3 = true;
                            fv8Var.setShareEnabled(z3);
                            gib gibVar25 = this.L1;
                            hb9Var.setImageResource((gibVar25 == null && gibVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            mlbVar.setVisibility(0);
                            u2cVar2.setVisibility(0);
                            wvaVar.setVisibility(0);
                            wvaVar.setTranslationX(0.0f);
                            gibVar4 = this.L1;
                            if (gibVar4 != null) {
                                if (gibVar4.J0 != 0) {
                                    wvaVar.l(charSequence2, false);
                                } else if (gibVar4.g) {
                                    t06Var = null;
                                    wvaVar.l(ii6.M0(2131745996, null), false);
                                    u2cVar = u2cVar3;
                                    tkbVar = tkbVar2;
                                } else if (gibVar4.u) {
                                    wvaVar.l(ii6.M0(2131745994, null), false);
                                } else {
                                    if (gibVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        pd0 pd0Var = new pd0(32.0f, i7, wvaVar);
                                        wvaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(pd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = mj7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            pd0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) tlc.r(X1));
                                            u2cVar = u2cVar3;
                                            tkbVar = tkbVar2;
                                        } else {
                                            u2cVar = u2cVar3;
                                            tkbVar = tkbVar2;
                                            TLRPC.Chat M03 = mj7.s1(i7).M0(Long.valueOf(-si3.n(this.L1.q)));
                                            pd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        wvaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        t06Var = null;
                                        if (i == z2) {
                                            t06 t06Var2 = nlbVar.V0;
                                            if (t06Var2 != null) {
                                                t06Var2.v();
                                                nlbVar.V0 = t06Var;
                                            }
                                            this.l1.f(z2);
                                            tkb tkbVar3 = tkbVar;
                                            if (tkbVar3.N) {
                                                tkbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (gibVar2 = this.L1) != null) {
                                            j = gibVar2.e0;
                                            if (j < 0) {
                                                gibVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = mlbVar.getDuration() >= 100 ? this.L1.h0 : mlbVar.getDuration();
                                            gibVar3 = this.L1;
                                            if (gibVar3.h0 <= 0) {
                                                gibVar3.h0 = duration;
                                            }
                                            file = gibVar3.Z0;
                                            if (file == null) {
                                                file = gibVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            gib gibVar26 = this.L1;
                                            this.u1.o(false, absolutePath, gibVar26.h0, gibVar26.P);
                                            gib gibVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (gibVar27.Z * f);
                                            long j3 = (long) (gibVar27.a0 * f);
                                            u2cVar.a1 = j2;
                                            u2cVar.b1 = j3;
                                            p2cVar = u2cVar.h;
                                            if (p2cVar != null) {
                                                p2cVar.a(true);
                                            }
                                            g9b g9bVar = new g9b(this, (byte) 3);
                                            u2cVar.setDelegate(new s89((Object) g9bVar, (byte) 15));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            u2cVar.setVideoLeft(max);
                                            u2cVar.setVideoRight(0.04f + max);
                                            g9bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        qh8Var = this.D1;
                                        if (qh8Var != null) {
                                            qh8Var.setAllowTouch(false);
                                        }
                                        vm5Var = this.n1;
                                        if (vm5Var != null) {
                                            vm5Var.f(true);
                                        }
                                        e41.e();
                                        if (nlbVar != null) {
                                            xc1 xc1Var = nlbVar.f;
                                            xc1Var.l();
                                            xc1Var.m(true);
                                            nlbVar.e0 = true;
                                        }
                                        if (mlbVar != 0) {
                                            mlbVar.x(8, i2 != 1);
                                        }
                                        blbVar = this.w1;
                                        if (blbVar != null) {
                                            blbVar.setCoverPreview(i2 != 1);
                                        }
                                        vm5Var2 = this.o1;
                                        if (vm5Var2 != null) {
                                            vm5Var2.f(true);
                                        }
                                        llbVar.setPreview(i2 != 1 && llbVar.i());
                                    }
                                    z11 = false;
                                }
                                u2cVar = u2cVar3;
                                tkbVar = tkbVar2;
                                z2 = true;
                                t06Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = gibVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (mlbVar.getDuration() >= 100) {
                                    }
                                    gibVar3 = this.L1;
                                    if (gibVar3.h0 <= 0) {
                                    }
                                    file = gibVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    gib gibVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, gibVar262.h0, gibVar262.P);
                                    gib gibVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (gibVar272.Z * f2);
                                    long j32 = (long) (gibVar272.a0 * f2);
                                    u2cVar.a1 = j22;
                                    u2cVar.b1 = j32;
                                    p2cVar = u2cVar.h;
                                    if (p2cVar != null) {
                                    }
                                    g9b g9bVar2 = new g9b(this, (byte) 3);
                                    u2cVar.setDelegate(new s89((Object) g9bVar2, (byte) 15));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    u2cVar.setVideoLeft(max2);
                                    u2cVar.setVideoRight(0.04f + max2);
                                    g9bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                qh8Var = this.D1;
                                if (qh8Var != null) {
                                }
                                vm5Var = this.n1;
                                if (vm5Var != null) {
                                }
                                e41.e();
                                if (nlbVar != null) {
                                }
                                if (mlbVar != 0) {
                                }
                                blbVar = this.w1;
                                if (blbVar != null) {
                                }
                                vm5Var2 = this.o1;
                                if (vm5Var2 != null) {
                                }
                                llbVar.setPreview(i2 != 1 && llbVar.i());
                            }
                            u2cVar = u2cVar3;
                            tkbVar = tkbVar2;
                            t06Var = null;
                            wvaVar.l(ii6.M0(2131745995, null), z11);
                        }
                    }
                    z3 = false;
                    fv8Var.setShareEnabled(z3);
                    gib gibVar252 = this.L1;
                    hb9Var.setImageResource((gibVar252 == null && gibVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    mlbVar.setVisibility(0);
                    u2cVar2.setVisibility(0);
                    wvaVar.setVisibility(0);
                    wvaVar.setTranslationX(0.0f);
                    gibVar4 = this.L1;
                    if (gibVar4 != null) {
                    }
                    u2cVar = u2cVar3;
                    tkbVar = tkbVar2;
                    t06Var = null;
                    wvaVar.l(ii6.M0(2131745995, null), z112);
                } else {
                    if (gibVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    gib gibVar28 = this.L1;
                    if (gibVar28.K && gibVar28.a1 != null && (textureView = mlbVar.getTextureView()) != null) {
                        textureView.setDelegate(new mkb(this, (byte) 2));
                    }
                    nlbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            gib gibVar242 = this.L1;
            fv8Var.d(4, gibVar242 != null || ((!gibVar242.u || gibVar242.K) && !gibVar242.v()));
            boolean z102 = o21.a;
            fv8Var.d(3, false);
            if (!this.O1) {
                cgb O12 = mj7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                fv8Var.setShareEnabled(z3);
                gib gibVar2522 = this.L1;
                hb9Var.setImageResource((gibVar2522 == null && gibVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                mlbVar.setVisibility(0);
                u2cVar2.setVisibility(0);
                wvaVar.setVisibility(0);
                wvaVar.setTranslationX(0.0f);
                gibVar4 = this.L1;
                if (gibVar4 != null) {
                }
                u2cVar = u2cVar3;
                tkbVar = tkbVar2;
                t06Var = null;
                wvaVar.l(ii6.M0(2131745995, null), z1122);
            }
            z3 = false;
            fv8Var.setShareEnabled(z3);
            gib gibVar25222 = this.L1;
            hb9Var.setImageResource((gibVar25222 == null && gibVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            mlbVar.setVisibility(0);
            u2cVar2.setVisibility(0);
            wvaVar.setVisibility(0);
            wvaVar.setTranslationX(0.0f);
            gibVar4 = this.L1;
            if (gibVar4 != null) {
            }
            u2cVar = u2cVar3;
            tkbVar = tkbVar2;
            t06Var = null;
            wvaVar.l(ii6.M0(2131745995, null), z11222);
        } else {
            u2cVar = u2cVar3;
            tkbVar = tkbVar2;
            t06Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        qh8Var = this.D1;
        if (qh8Var != null) {
        }
        vm5Var = this.n1;
        if (vm5Var != null) {
        }
        e41.e();
        if (nlbVar != null) {
        }
        if (mlbVar != 0) {
        }
        blbVar = this.w1;
        if (blbVar != null) {
        }
        vm5Var2 = this.o1;
        if (vm5Var2 != null) {
        }
        llbVar.setPreview(i2 != 1 && llbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            klb klbVar = this.i0;
            klbVar.setAlpha(1.0f);
            klbVar.setTranslationX(0.0f);
            klbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        gkb gkbVar = this.y2;
        if (gkbVar != null) {
            gkbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        gib gibVar = this.L1;
        if (gibVar != null) {
            if (gibVar.n) {
                t();
                G();
                r();
            } else if (gibVar.u) {
                if (gibVar.K) {
                    this.Y0.t(gibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        nj9 nj9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new gkb(this, (byte) 8);
            }
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null) {
            nlbVar.f.v();
        }
        we9 we9Var = this.P0;
        if (we9Var != null) {
            we9Var.h();
        }
        byte b = 1;
        gv8 gv8Var = this.p1;
        if (gv8Var != null) {
            cgb O1 = mj7.s1(gv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(glc.h(O1.a).n);
            gv8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            gv8Var.c.invalidate();
        }
        blb blbVar = this.w1;
        if (blbVar != null && (nj9Var = blbVar.p0.d) != null) {
            nj9Var.postRunnable(nj9Var.x);
        }
        mlb mlbVar = this.Y0;
        if (mlbVar != null) {
            mlbVar.x(0, false);
        }
        au3 au3Var = mj7.s1(this.c).O1().w;
        if (au3Var.c || au3Var.d) {
            return;
        }
        au3Var.d = true;
        wt3 wt3Var = new wt3(au3Var, b);
        am7 a0 = am7.a0(au3Var.a);
        a0.a.b(new qg7((Object) a0, z, (Object) wt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        blb blbVar;
        ilb ilbVar;
        jlb jlbVar;
        blb blbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (blbVar2 = this.w1) != null) {
            blbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.d1.setVisibility(8);
            this.h1.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(i2 == 2 ? 0 : 8);
            this.f1.setVisibility(i2 == 2 ? 0 : 8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(i2 == 2 ? 0 : 8);
            }
            this.a1.setVisibility(i2 == 2 ? 0 : 8);
            this.q0.setVisibility(8);
        }
        boolean z = true;
        this.Y0.setAllowCropping(i2 == -1);
        if ((i2 == 0 || i == 0) && (blbVar = this.w1) != null) {
            blbVar.E0.setLayerType(0, null);
        }
        qh8 qh8Var = this.D1;
        if (qh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            qh8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ilb ilbVar2 = this.s1;
            if (ilbVar2 != null) {
                ilbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ilbVar = this.s1) != null) {
            ilbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ilb ilbVar3 = this.s1;
            ilbVar3.y = null;
            d63 d63Var = ilbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            ilbVar3.d.setVisibility(8);
            ilbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jlb jlbVar2 = this.t1;
            if (jlbVar2 != null) {
                jlbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (jlbVar = this.t1) == null) {
            return;
        }
        jlbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        jlb jlbVar3 = this.t1;
        jlbVar3.b = null;
        d63 d63Var2 = jlbVar3.h;
        d63Var2.M = null;
        d63Var2.d = null;
        d63Var2.K = false;
        jlbVar3.e.setVisibility(8);
        jlbVar3.setVisibility(8);
    }

    public final void R(rlb rlbVar) {
        uy n;
        wlb wlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wlbVar = this.n) != null && wlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, wlbVar, layoutParams);
            windowManager.addView(wlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = mj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (rlbVar != null) {
            this.G = rlbVar;
            this.K = rlbVar.a;
            rectF.set(rlbVar.c);
            this.H = rlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new gkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(qlb qlbVar, gib gibVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = gibVar;
        this.P1 = gibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (qlbVar != null) {
            this.G = qlbVar;
            this.K = qlbVar.a;
            rectF.set(qlbVar.c);
            this.H = qlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        gib gibVar2 = this.L1;
        if (gibVar2 != null) {
            this.d1.setText(gibVar2.C0);
        }
        K(new gkb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        t06 t06Var;
        byte b = 1;
        mlb mlbVar = this.Y0;
        if (mlbVar != null) {
            mlbVar.x(4, true);
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null && (t06Var = nlbVar.V0) != null) {
            t06Var.v();
            nlbVar.V0 = null;
        }
        st8 st8Var = new st8((e) new dlb(this, (byte) 1), 14, false);
        st8Var.setOnDismissListener(new qkb(this, b));
        st8Var.show();
    }

    public final void U(qlb qlbVar, gib gibVar) {
        uy n;
        wlb wlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wlbVar = this.n) != null && wlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, wlbVar, layoutParams);
            windowManager.addView(wlbVar, layoutParams);
            g0();
        }
        this.L1 = gibVar;
        dkb.a(i, gibVar);
        gib gibVar2 = this.L1;
        int i2 = (gibVar2 == null || !gibVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = gibVar2 != null && gibVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = mj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (qlbVar != null) {
            this.G = qlbVar;
            this.K = qlbVar.a;
            rectF.set(qlbVar.c);
            this.H = qlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        gib gibVar3 = this.L1;
        if (gibVar3 != null) {
            this.d1.setText(gibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        pj9 pj9Var = this.x1;
        if (pj9Var != null) {
            pj9Var.bringToFront();
        }
        View view = this.y1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.z1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.A1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.B1;
        if (view4 != null) {
            view4.bringToFront();
        }
        tfc tfcVar = this.q1;
        if (tfcVar != null) {
            tfcVar.bringToFront();
        }
        qh8 qh8Var = this.D1;
        if (qh8Var != null) {
            qh8Var.bringToFront();
        }
        ih8 ih8Var = this.F1;
        if (ih8Var != null) {
            ih8Var.bringToFront();
        }
        kh8 kh8Var = this.G1;
        if (kh8Var != null) {
            kh8Var.bringToFront();
        }
        gv8 gv8Var = this.p1;
        if (gv8Var != null) {
            gv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(gib gibVar, boolean z) {
        gib gibVar2;
        boolean z2;
        if (gibVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? gibVar.O0 : gibVar.N0;
        if (file != null) {
            file.delete();
        }
        View view = this.B0.i() ? this.B0 : this.Y0;
        float f = z ? 0.33333334f : 1.0f;
        int width = (int) (view.getWidth() * f);
        Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        canvas.scale(f, f);
        bm.n0 = true;
        view.draw(canvas);
        bm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        voc textureView = this.Y0.getTextureView();
        if (gibVar.K && !gibVar.u && textureView != null) {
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
        File file2 = gibVar.Q0;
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
                cg4.g(e, true);
            }
        }
        File file3 = gibVar.P0;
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
                cg4.g(e2, true);
            }
        }
        blb blbVar = this.w1;
        if (blbVar != null && blbVar.s0 != null) {
            canvas.save();
            canvas.scale(f, f);
            blb blbVar2 = this.w1;
            blbVar2.j0 = true;
            n58 n58Var = blbVar2.s0;
            n58Var.a = true;
            n58Var.draw(canvas);
            blb blbVar3 = this.w1;
            blbVar3.s0.a = false;
            blbVar3.j0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = gib.w(this.c, "jpg");
        if (z) {
            gibVar2 = gibVar;
            z2 = z;
            Utilities.g.b(new jh7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) gibVar2, (byte) 22));
        } else {
            gibVar2 = gibVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                cg4.g(e3, true);
            }
        }
        if (!z2) {
            gibVar2.N0 = w;
        }
        gibVar2.b1 = createScaledBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    public final void X() {
        uy n;
        ?? r16;
        bkb bkbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (bkbVar != null) {
            bkbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            ft3 ft3Var = this.f1;
            ft3Var.getClass();
            ft3Var.c(ii6.N0("VideoConvertFail"));
            gy0Var.a();
            ev8 ev8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, ev8Var, null);
            return;
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null && nlbVar.o()) {
            gy0Var.a();
            jo joVar = nlbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            nlbVar.e();
            return;
        }
        gib gibVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((gibVar == null || (!gibVar.g && gibVar.J0 == 0)) && (n = mj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = mj7.s1(i3).m5();
        s83 s83Var = this.a;
        boolean z2 = true;
        if (nlbVar != null && !this.L1.D0) {
            CharSequence text = nlbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((ywb[]) spannable.getSpans(0, text.length(), ywb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(ii6.M0(2131744138, null), eyb.Rc, 0, new rkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, nlbVar, null);
                    return;
                }
            }
        }
        gib gibVar2 = this.L1;
        if (gibVar2.g || gibVar2.J0 != 0) {
            gibVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            gibVar2.v0 = mj7.s1(i3).j1(this.O);
        }
        mlb mlbVar = this.Y0;
        mlbVar.x(3, true);
        bkb bkbVar2 = new bkb(this.b, this.L1.I0, s83Var);
        bkbVar2.M0(this.L1.E0);
        bkbVar2.L0(this.L1.v0);
        bkbVar2.v1 = this.N;
        bkbVar2.K1 = new hkb(this, (byte) 15);
        bkbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        bkbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        bkbVar2.G0(false);
        CharSequence text2 = nlbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (pic picVar : (pic[]) ((Spanned) text2).getSpans(0, text2.length(), pic.class)) {
                if (picVar != null) {
                    try {
                        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(Long.parseLong(picVar.getURL())));
                        if (X1 != null && !tlc.D(X1) && tlc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(tlc.p(X1));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (text2 != null) {
            int i5 = 0;
            int i6 = -1;
            while (i5 < text2.length()) {
                char charAt = text2.charAt(i5);
                boolean z3 = z2;
                if (charAt == '@') {
                    i6 = i5 + 1;
                } else if (charAt == ' ') {
                    if (i6 != -1) {
                        String charSequence = text2.subSequence(i6, i5).toString();
                        TLObject c2 = mj7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !tlc.D(user) && user.id != 777000 && !tlc.B(user) && !arrayList2.contains(charSequence)) {
                                arrayList2.add(charSequence);
                            }
                        }
                    }
                    i6 = -1;
                }
                i5++;
                z2 = z3;
            }
            boolean z4 = z2;
            r16 = z4;
            if (i6 != -1) {
                String charSequence2 = text2.subSequence(i6, text2.length()).toString();
                TLObject c22 = mj7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!tlc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!tlc.B(user2)) {
                                    r16 = z4;
                                    if (!arrayList2.contains(charSequence2)) {
                                        arrayList2.add(charSequence2);
                                        r16 = z4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            r16 = 1;
        }
        bkbVar2.I1 = arrayList2;
        bkbVar2.M1 = new hkb(this, (byte) 16);
        bkbVar2.N1 = new hkb(this, (byte) 17);
        bkbVar2.J1 = new mkb(this, (byte) 11);
        this.r0 = bkbVar2;
        gib gibVar3 = this.L1;
        if (gibVar3.K) {
            if (mlbVar != null && !gibVar3.f0 && this.g0 != 2) {
                gibVar3.e0 = mlbVar.getCurrentPosition();
                hkb hkbVar = new hkb(this, (byte) 18);
                pj9 pj9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = mlbVar;
                viewArr[r16] = pj9Var;
                viewArr[2] = view;
                mlbVar.g(hkbVar, viewArr);
            }
            bkb bkbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            gkb gkbVar = new gkb(this, (byte) 27);
            if (bitmap != null) {
                bkbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            bkbVar3.R1 = bitmapDrawable;
            bkbVar3.S1 = gkbVar;
            rs1 rs1Var = bkbVar3.h1;
            if (rs1Var != null) {
                for (View view2 : rs1Var.getViewPages()) {
                    if (view2 instanceof vjb) {
                        vjb vjbVar = (vjb) view2;
                        vjbVar.h(false);
                        vjbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new qkb(this, b));
        this.r0.show();
    }

    public final void Y(slb slbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        boolean z = this.K;
        if (!z && z) {
            i = -14737633;
        }
        this.i0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity == null || activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, sv7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.x2 || z) {
            byte b = 0;
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    lp2 lp2Var = new lp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    lp2Var.e = M;
                    lp2Var.f = M2;
                    this.B0.setCameraThumb(lp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = eyb.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(ii6.M0(2131746942, null), new mkb(this, (byte) 5));
                        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, sv7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new gkb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = qy4.a().c;
        skb skbVar = this.A2;
        if (!arrayList.contains(skbVar)) {
            arrayList.add(skbVar);
        }
        int i = this.c;
        sv7.f(i).a(this, sv7.D5);
        sv7.f(i).a(this, sv7.e3);
    }

    public final void b0(Runnable runnable) {
        clb clbVar = this.C0;
        if (clbVar == null || clbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new kza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 27));
        } catch (Throwable unused) {
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k2 = null;
        }
        this.l2 = false;
        plb plbVar = this.r;
        float f = plbVar.a;
        float f2 = plbVar.b;
        plbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new zkb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new alb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        vt3 vt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            iy4 iy4Var = this.N0;
            byte b = 0;
            if (iy4Var == null) {
                if (z) {
                    s(false);
                }
                iy4Var = this.N0;
                if (iy4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (iy4Var.V) {
                this.r2 = new ikb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            nza nzaVar = this.p2;
            if (nzaVar != null) {
                nzaVar.d();
                this.p2 = null;
            }
            iy4 iy4Var2 = this.N0;
            if (iy4Var2 == null) {
                if (z) {
                    s(false);
                }
                iy4Var2 = this.N0;
                if (iy4Var2 == null) {
                    return;
                }
            }
            iy4Var2.L = false;
            if (z && (vt3Var = this.O0) != null) {
                vt3Var.a(false);
            }
            plb plbVar = this.r;
            if (plbVar != null) {
                plbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            wlb wlbVar = this.n;
            float height = z ? 0.0f : (wlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            wlbVar.getHeight();
            iy4 iy4Var3 = this.N0;
            iy4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                nza nzaVar2 = new nza(iy4Var3, nza.p, height);
                this.p2 = nzaVar2;
                nzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new nkb(this, b));
                this.o2.addListener(new zkb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(f73.h);
                this.o2.start();
                if (!this.T1) {
                    this.m2 = null;
                }
            }
            if (z || this.g0 != 0 || this.t2) {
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
            cg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // ov7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == sv7.D5) {
            we9 we9Var = this.P0;
            if (we9Var == null || this.W1) {
                return;
            }
            we9Var.h();
            return;
        }
        if (i == sv7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = mj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    gib gibVar = this.L1;
                    if (gibVar == null || gibVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                cgb O1 = mj7.s1(i3).O1();
                int A = A();
                uy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        gib gibVar2 = this.L1;
                        if (gibVar2 != null) {
                            if (!gibVar2.g) {
                            }
                        }
                    }
                }
                this.c1.setShareEnabled(z);
            }
            z = false;
            this.c1.setShareEnabled(z);
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        plb plbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            plbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        sv7.e().k(sv7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new nkb(this, b));
        this.F.addListener(new mo4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(f73.h);
        } else if (f > 0.0f || plbVar.a < bm.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new vb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(f73.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(f73.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        x3c x3cVar = this.F0;
        x3cVar.clearAnimation();
        clb clbVar = this.C0;
        if ((clbVar != null && clbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(x3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                x3cVar.setContentDescription(ii6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            x3cVar.setContentDescription(ii6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                x3cVar.setContentDescription(ii6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            x3cVar.setContentDescription(ii6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (x3cVar.n != i) {
            x3cVar.n = i;
            ValueAnimator valueAnimator = x3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                x3cVar.r = null;
            }
            x3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(x3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        qn2 qn2Var;
        if (z) {
            vm5 vm5Var = this.m1;
            if (vm5Var != null) {
                vm5Var.f(true);
            }
            vm5 vm5Var2 = this.n1;
            if (vm5Var2 != null) {
                vm5Var2.f(true);
            }
            vm5 vm5Var3 = this.l1;
            if (vm5Var3 != null) {
                vm5Var3.f(true);
            }
            vm5 vm5Var4 = this.X0;
            if (vm5Var4 != null) {
                vm5Var4.f(true);
            }
        }
        if (this.b2 == z && this.c2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.a2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a2 = null;
        }
        this.b2 = z;
        this.c2 = H();
        if (z && (qn2Var = this.J0) != null && qn2Var.e) {
            qn2Var.a(false, z2);
        }
        m0(z2);
        ukb ukbVar = this.R0;
        rm5 rm5Var = this.V0;
        rm5 rm5Var2 = this.U0;
        if (!z2) {
            rm5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            rm5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            rm5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            rm5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            ukbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            ukbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rm5Var2, (Property<rm5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(rm5Var2, (Property<rm5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(rm5Var, (Property<rm5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(rm5Var, (Property<rm5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(ukbVar, (Property<ukb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ukbVar, (Property<ukb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(f73.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        eb9 eb9Var = this.g1;
        if (eb9Var == null) {
            eb9 eb9Var2 = new eb9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = eb9Var2;
            eb9Var2.G *= 1.5f;
            eb9Var = eb9Var2;
        }
        this.h1.setAnimation(eb9Var);
        eb9 eb9Var3 = this.g1;
        if (!z2) {
            eb9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (eb9Var3.b0 > 20) {
                eb9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = eb9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        eb9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        gib gibVar;
        Runnable runnable2;
        mlb mlbVar;
        sh8 sh8Var = this.C1;
        if (sh8Var == null || (gibVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        gibVar.j |= sh8Var.a();
        gib gibVar2 = this.L1;
        sh8 sh8Var2 = this.C1;
        File file = gibVar2.Z0;
        if (file != null) {
            file.delete();
            gibVar2.Z0 = null;
        }
        wu6 savedFilterState = sh8Var2.getSavedFilterState();
        gibVar2.a1 = savedFilterState;
        if (gibVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = sh8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = gibVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, gibVar2.k0 / 2.0f, gibVar2.l0 / 2.0f);
                    matrix.postRotate(-gibVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    gibVar2.n0.preScale(gibVar2.k0 / createBitmap.getWidth(), gibVar2.l0 / createBitmap.getHeight());
                    gibVar2.k0 = createBitmap.getWidth();
                    gibVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = gibVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        gibVar2.Z0.delete();
                    }
                    String k = gib.k(gibVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    gibVar2.Z0 = gib.w(gibVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(gibVar2.Z0));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new oi7((Object) gibVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            gib gibVar3 = this.L1;
            if (gibVar3.K || (mlbVar = this.Y0) == null) {
                return;
            }
            mlbVar.set(gibVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        klb klbVar = this.i0;
        if (klbVar.getMeasuredWidth() <= 0 || klbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, klbVar.getMeasuredWidth() / 2.0f, klbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(klbVar.getMeasuredWidth() / klbVar.getMeasuredHeight(), klbVar.getMeasuredHeight() / klbVar.getMeasuredWidth(), klbVar.getMeasuredWidth() / 2.0f, klbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / klbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / klbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(klbVar.getMeasuredWidth() / this.L1.i0, klbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        elb elbVar = new elb(uyVar.b(), this.c, null, this.b, new dlb(this, (byte) 0));
        elbVar.O1 = A();
        elbVar.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        elbVar.show();
    }

    public final void i() {
        le8 le8Var;
        if (this.K) {
            klb klbVar = this.i0;
            float left = klbVar.getLeft();
            float top = klbVar.getTop();
            float measuredWidth = klbVar.getMeasuredWidth();
            float measuredHeight = klbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            plb plbVar = this.r;
            rectF.offset(plbVar.getX(), plbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            klbVar.setAlpha(this.J);
            klbVar.setTranslationX((rectF3.left - klbVar.getLeft()) - plbVar.getX());
            klbVar.setTranslationY((rectF3.top - klbVar.getTop()) - plbVar.getY());
            slb slbVar = this.G;
            if (slbVar != null && (le8Var = slbVar.f) != null) {
                le8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            klbVar.setScaleX(rectF3.width() / klbVar.getMeasuredWidth());
            klbVar.setScaleY(rectF3.height() / klbVar.getMeasuredHeight());
            this.j0.setAlpha(this.J);
            this.l0.setAlpha(this.J);
            this.m0.setAlpha(this.J);
            if (this.g0 == 2) {
                this.v1.setAlpha(this.J);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.e2 != z) {
            this.e2 = z;
            drc drcVar = this.K0;
            if (z2) {
                drcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(f73.h).withEndAction(new ikb(this, z, (byte) 2)).start();
                return;
            }
            drcVar.clearAnimation();
            this.K0.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.K0.b(false, false);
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
        gib gibVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (gibVar = this.L1) == null) {
            return;
        }
        gibVar.f();
        this.L1.j |= this.w1.l0();
        gib gibVar2 = this.L1;
        ArrayList arrayList = gibVar2.T0;
        if (arrayList == null) {
            gibVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        blb blbVar = this.w1;
        gib gibVar3 = this.L1;
        blbVar.k0(gibVar3.T0, false, false, false, false, gibVar3);
        gib gibVar4 = this.L1;
        if (!gibVar4.K) {
            gibVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        gib gibVar5 = this.L1;
        boolean z = gibVar5.K;
        boolean D = gibVar5.D();
        this.L1.T0 = new ArrayList();
        blb blbVar2 = this.w1;
        gib gibVar6 = this.L1;
        Bitmap k0 = blbVar2.k0(gibVar6.T0, true, false, false, !z, gibVar6);
        if (this.L1.T0.isEmpty()) {
            this.L1.T0 = null;
        }
        try {
            File file = this.L1.P0;
            if (file != null) {
                file.delete();
            }
        } catch (Exception unused) {
        }
        try {
            File file2 = this.L1.R0;
            if (file2 != null) {
                file2.delete();
            }
        } catch (Exception unused2) {
        }
        try {
            File file3 = this.L1.Q0;
            if (file3 != null) {
                file3.delete();
            }
        } catch (Exception unused3) {
        }
        gib gibVar7 = this.L1;
        gibVar7.P0 = null;
        gibVar7.R0 = null;
        gibVar7.Q0 = null;
        int i = this.c;
        xf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        gib gibVar8 = this.L1;
        gibVar7.P0 = xf4.L(st5.W(k0, compressFormat, gibVar8.i0, gibVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        gib gibVar9 = this.L1;
        if (gibVar9.u) {
            File file4 = gibVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                gibVar9 = this.L1;
                gibVar9.Y0 = null;
            }
            long j = gibVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = gibVar9.x0;
                if (drawable == null) {
                    drawable = kv8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = gib.w(i, "webp");
                    gib gibVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(gibVar10.i0, gibVar10.j0, Bitmap.Config.ARGB_8888);
                    gib.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            cg4.g(e2, true);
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
        gib gibVar11 = this.L1;
        if (gibVar11.u) {
            File file5 = gibVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                gibVar11 = this.L1;
                gibVar11.X0 = null;
            }
            if (gibVar11.u && gibVar11.K) {
                int i2 = gibVar11.k0;
                int i3 = gibVar11.l0;
                la7 j0 = this.w1.j0();
                if (j0 != null) {
                    fa7 fa7Var = j0.t0;
                    if (fa7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((fa7Var.getChildAt(0) instanceof yd2) && (photoImage = ((yd2) fa7Var.getChildAt(0)).getPhotoImage()) != null) {
                            float f2 = photoImage.N0;
                            if (((int) f2) > 0) {
                                float f3 = photoImage.O0;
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
                                        int[] iArr = photoImage.X0;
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
                                    RectF rectF = bm.P;
                                    float f8 = (i5 * f) / f;
                                    float f9 = photoImage.N0 / f;
                                    float f10 = (i6 * f) / f;
                                    float f11 = photoImage.O0 / f;
                                    rectF.set(f8 - f9, f10 - f11, f9 + f8, f11 + f10);
                                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                                    Paint paint = new Paint(1);
                                    paint.setColor(-1);
                                    canvas.drawPath(path, paint);
                                    try {
                                        this.L1.X0 = gib.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        cg4.g(e4, true);
                                        this.L1.X0 = null;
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
            blb blbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            gib gibVar12 = this.L1;
            int i8 = gibVar12.i0;
            Bitmap k02 = blbVar3.k0(arrayList2, false, true, false, false, gibVar12);
            gib gibVar13 = this.L1;
            xf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            gib gibVar14 = this.L1;
            gibVar13.R0 = xf4.L(st5.W(k02, compressFormat2, gibVar14.i0, gibVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.p0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            gib gibVar15 = this.L1;
            xf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            gib gibVar16 = this.L1;
            gibVar15.Q0 = xf4.L(st5.W(blurBitmap, compressFormat3, gibVar16.i0, gibVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        sed sedVar = this.W0;
        if (sedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            gkb gkbVar = new gkb(this, (byte) 29);
            this.f2 = gkbVar;
            bm.g3(gkbVar, 2000L);
            return;
        }
        if (sedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            sedVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                sedVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(sedVar, (Property<sed, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new iaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                rkb rkbVar = new rkb(this, (byte) 0);
                this.f2 = rkbVar;
                bm.g3(rkbVar, 2000L);
            }
        }
    }

    public final void k() {
        gib gibVar;
        if (this.w1 == null || (gibVar = this.L1) == null || !gibVar.u) {
            return;
        }
        File file = gibVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            gibVar = this.L1;
            gibVar.W0 = null;
        }
        gibVar.W0 = gib.w(this.c, "webp");
        blb blbVar = this.w1;
        gib gibVar2 = this.L1;
        Bitmap k0 = blbVar.k0(gibVar2.T0, false, false, true, this.P1 != 1, gibVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                cg4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        bkb bkbVar = this.r0;
        if (bkbVar != null) {
            bkbVar.dismiss();
            this.r0 = null;
        }
        bkb bkbVar2 = new bkb(this.b, 86400, this.a);
        bkbVar2.K0();
        bkbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? mj7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        bkbVar2.L0(inputPeer);
        bkbVar2.v1 = this.N;
        bkbVar2.K1 = new hkb(this, (byte) 19);
        bkbVar2.z0(false);
        bkbVar2.I0(1);
        bkbVar2.G0(false);
        bkbVar2.M1 = new hkb(this, (byte) 20);
        bkbVar2.J1 = new mkb(this, (byte) 12);
        this.r0 = bkbVar2;
        bkbVar2.show();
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
        ilb ilbVar;
        float f2;
        int i2;
        jlb jlbVar;
        int i3;
        float f3;
        gib gibVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        kh8 kh8Var;
        ih8 ih8Var;
        ImageView imageView2;
        int i6;
        gib gibVar2;
        blb blbVar;
        blb blbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        nlb nlbVar = this.d1;
        if (i != -1 && nlbVar != null && nlbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        wva wvaVar = this.q0;
        u2c u2cVar = this.a1;
        ft3 ft3Var = this.f1;
        no4 no4Var = this.o0;
        n91 n91Var = this.k1;
        hb9 hb9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                no4Var.setVisibility(0);
                nlbVar.setVisibility(0);
                blb blbVar3 = this.w1;
                if (blbVar3 != null) {
                    blbVar3.w0(null);
                }
                ft3Var.setVisibility(0);
                gib gibVar3 = this.L1;
                if (gibVar3 == null || !gibVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                wvaVar.setVisibility(0);
                if (this.P1 == 1) {
                    hb9Var.setVisibility(0);
                    n91Var.setVisibility(0);
                } else {
                    gib gibVar4 = this.L1;
                    if (gibVar4 != null && !TextUtils.isEmpty(gibVar4.y)) {
                        hb9Var.setVisibility(8);
                        n91Var.setVisibility(0);
                    }
                }
                u2cVar.setVisibility(0);
            }
            if (i == 0 && (blbVar2 = this.w1) != null) {
                blbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (blbVar = this.w1) != null) {
                blbVar.E0.setLayerType(2, null);
            }
            blb blbVar4 = this.w1;
            if (blbVar4 != null) {
                blbVar4.p1.b(i != 0);
            }
            nlbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            qh8 qh8Var = this.D1;
            if (qh8Var != null) {
                qh8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            wlb wlbVar = this.n;
            mlb mlbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    ilb ilbVar2 = new ilb(this, activity, mlbVar);
                    this.s1 = ilbVar2;
                    wlbVar.addView(ilbVar2.d);
                    wlbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                gib gibVar5 = this.L1;
                if (gibVar5 != null) {
                    this.s1.setEntry(gibVar5);
                }
            } else if (i7 == 3) {
                mlbVar.a();
                ilb ilbVar3 = this.s1;
                if (ilbVar3 != null) {
                    ilbVar3.a.setCropEditorDrawing(ilbVar3);
                    ilbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    jlb jlbVar2 = new jlb(this, activity, mlbVar);
                    this.t1 = jlbVar2;
                    wlbVar.addView(jlbVar2.e);
                    wlbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                mlbVar.a();
                jlb jlbVar3 = this.t1;
                if (jlbVar3 != null) {
                    jlbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        sh8 sh8Var = this.C1;
        boolean z4 = sh8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            sh8 sh8Var2 = this.C1;
            this.w2 = sh8Var2;
            FrameLayout toolsView = sh8Var2 != null ? sh8Var2.getToolsView() : null;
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
            if (i7 == 1 && sh8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(sh8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(no4Var, (Property<no4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -bm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, bm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(no4Var, (Property<no4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -bm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, bm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f)));
                }
                ilbVar = this.s1;
                if (ilbVar == null) {
                    o63 o63Var = ilbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var, (Property<o63, Float>) property5, 0.0f, 1.0f));
                        o63 o63Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var2, (Property<o63, Float>) property6, bm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, bm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new nkb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(o63Var, (Property<o63, Float>) property7, 1.0f, 0.0f));
                            o63 o63Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(o63Var3, (Property<o63, Float>) property8, f, bm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, bm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new nkb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                jlbVar = this.t1;
                if (jlbVar != null) {
                    o63 o63Var4 = jlbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var4, (Property<o63, Float>) property9, fArr));
                        o63 o63Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = bm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var5, (Property<o63, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = bm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new nkb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var4, (Property<o63, Float>) property11, fArr6));
                        o63 o63Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = bm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var6, (Property<o63, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = bm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new nkb(this, (byte) 4));
                        arrayList.add(ofFloat4);
                    }
                }
                Property property13 = View.ALPHA;
                if (i != -1 || i == 2) {
                    i3 = 1;
                    if (this.P1 == 1) {
                        f3 = 1.0f;
                        float[] fArr11 = new float[i3];
                        fArr11[0] = f3;
                        arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((gibVar = this.L1) == null || TextUtils.isEmpty(gibVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (gibVar2 = this.L1) != null && gibVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property13, fArr12));
                        klb klbVar = this.i0;
                        if (i == i4) {
                            klbVar.setPivotY(klbVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            klbVar.setPivotY(klbVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            klbVar.setPivotY(f);
                            i5 = u2cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (klbVar.getHeight() - ((int) klbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        kh8Var = this.G1;
                        if (kh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(kh8Var, (Property<kh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        ih8Var = this.F1;
                        if (ih8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ih8Var, (Property<ih8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        lib libVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(libVar, (Property<lib, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(libVar, (Property<lib, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + nlbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new alb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (u2cVar != null) {
                            gib gibVar6 = this.L1;
                            boolean z5 = (gibVar6 == null || !gibVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (u2cVar.k0 != z5 || !z2) {
                                u2cVar.k0 = z5;
                                if (!z2) {
                                    u2cVar.j0.f(z5, true);
                                }
                                u2cVar.invalidate();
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
                        this.s2 = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.s2.setDuration(320L);
                        this.s2.setInterpolator(f73.h);
                        this.s2.addListener(new ux0(this, i7, i, (byte) 4));
                        if (z3) {
                            this.s2.setStartDelay(120L);
                        }
                        this.s2.start();
                        return;
                    }
                } else {
                    i3 = 1;
                }
                f3 = f;
                float[] fArr112 = new float[i3];
                fArr112[0] = f3;
                arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((gibVar = this.L1) == null || TextUtils.isEmpty(gibVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property13, fArr122));
                klb klbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(klbVar2, (Property<klb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(klbVar2, (Property<klb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                kh8Var = this.G1;
                if (kh8Var != null) {
                }
                ih8Var = this.F1;
                if (ih8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                lib libVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(libVar2, (Property<lib, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(libVar2, (Property<lib, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + nlbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (u2cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ilbVar = this.s1;
        if (ilbVar == null) {
        }
        jlbVar = this.t1;
        if (jlbVar != null) {
        }
        Property property132 = View.ALPHA;
        if (i != -1) {
        }
        i3 = 1;
        if (this.P1 == 1) {
        }
        f3 = f;
        float[] fArr1122 = new float[i3];
        fArr1122[0] = f3;
        arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((gibVar = this.L1) == null || TextUtils.isEmpty(gibVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property132, fArr1222));
        klb klbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(klbVar22, (Property<klb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(klbVar22, (Property<klb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        kh8Var = this.G1;
        if (kh8Var != null) {
        }
        ih8Var = this.F1;
        if (ih8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        lib libVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(libVar22, (Property<lib, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(libVar22, (Property<lib, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + nlbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (u2cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        u86 u86Var = this.E;
        if (u86Var != null) {
            u86Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        clb clbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        llb llbVar = this.B0;
        boolean i = llbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        c0(this.o0, qn2Var == null || !qn2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || qn2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (clbVar = this.C0) == null || !clbVar.a || qn2Var.e || llbVar.i()) ? false : true, z);
        c0(rn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || qn2Var.e) ? false : true, z);
        c0(this.I0, qn2Var.e, z);
        this.P0.e(z, llbVar.i() ? llbVar.getFilledProgress() : 0.0f);
        boolean z3 = qn2Var.e;
        vm5 vm5Var = this.o1;
        if (z3) {
            vm5Var.w();
        } else {
            vm5Var.f(true);
        }
        f(this.b2, z);
        bm.S3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        bm.S3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = mj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = mj7.e1().getFloat("frontflash_warmth", 0.9f);
            po4 po4Var = this.s;
            po4Var.o = f;
            po4Var.n = po4.f(f);
            po4Var.g();
            po4Var.p = mj7.e1().getFloat("frontflash_intensity", 1.0f);
            po4Var.i();
        }
    }

    public final void n0() {
        x3c x3cVar = this.I0;
        x3cVar.setTranslationX(-0.0f);
        float alpha = (x3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        y3c y3cVar = this.G0;
        y3cVar.setTranslationX(-alpha);
        float alpha2 = (y3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        x3c x3cVar2 = this.F0;
        x3cVar2.setTranslationX(-alpha3);
        float alpha4 = (x3cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        no4 no4Var = this.o0;
        no4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((no4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        clb clbVar = this.C0;
        if (clbVar == null || clbVar.getTextureView() == null) {
            this.d2 = false;
            return;
        }
        Bitmap bitmap = this.C0.getTextureView().getBitmap();
        if (bitmap == null) {
            this.d2 = false;
            return;
        }
        int width = bitmap.getWidth() / 12;
        int height = bitmap.getHeight() / 12;
        float f = 0.0f;
        for (int i = 0; i < 10; i++) {
            int i2 = 0;
            while (i2 < 10) {
                i2++;
                f += bm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        eb9 eb9Var = this.i1;
        if (eb9Var != null) {
            int[] iArr = eb9Var.e;
            gib gibVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (gibVar == null || !gibVar.y0) ? 0 : iArr[0] - 1;
                eb9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (gibVar != null && gibVar.y0) {
                i = iArr[0];
            }
            eb9Var.L(i);
            eb9 eb9Var2 = this.i1;
            if (eb9Var2 != null) {
                eb9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            bkb bkbVar = this.r0;
            if (bkbVar != null) {
                bkbVar.dismiss();
                this.r0 = null;
            }
            gib gibVar = this.L1;
            long j = 0;
            byte b = 0;
            if (gibVar != null && !gibVar.h) {
                if ((this.w && gibVar.g) || gibVar.b != 0) {
                    gibVar.j = false;
                }
                gibVar.i(false);
            }
            this.L1 = null;
            wmc wmcVar = this.S;
            mlb mlbVar = this.Y0;
            if (wmcVar == null || mlbVar == null) {
                if (mlbVar != null && !z) {
                    mlbVar.set(null);
                }
                e(0.0f, z, new gkb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                qy4.a().c(this.A2);
                int i = this.c;
                sv7.f(i).n(this, sv7.D5);
                sv7.f(i).n(this, sv7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            vpc vpcVar = mlbVar.E;
            if (vpcVar != null) {
                vpcVar.f0();
                mlbVar.E.l0();
                mlbVar.E = null;
            }
            vpc vpcVar2 = mlbVar.y;
            if (vpcVar2 != null) {
                j = vpcVar2.S();
                mlbVar.y.f0();
                mlbVar.y.l0();
                mlbVar.y = null;
            }
            vpc vpcVar3 = mlbVar.e;
            if (vpcVar3 != null) {
                j = vpcVar3.S();
                mlbVar.e.f0();
                mlbVar.e.l0();
                mlbVar.e = null;
            }
            wmcVar.a(Long.valueOf(j), new ikb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        gkb gkbVar = new gkb(this, (byte) 3);
        blb blbVar = this.w1;
        gib gibVar = this.L1;
        if (blbVar == null || gibVar == null) {
            gkbVar.run();
            return;
        }
        gibVar.f();
        boolean l0 = blbVar.l0();
        boolean z = blbVar.p0.getPainting().E;
        Utilities.g.b(new bfa(this, blbVar, gibVar.i0, gibVar.j0, gibVar, z, l0, gkbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new clb(this, activity, mj7.e1().getBoolean("stories_camera", false));
        we9 we9Var = this.P0;
        if (we9Var != null) {
            we9Var.h0 = 0.0f;
            we9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new mkb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (mj7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            mj7.e1().edit().putInt("storyhint2", mj7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!bv3.g0(this.C0.getContext()) || !mj7.e1().getBoolean("dualcam", bv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && mj7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        ud1 ud1Var = this.D0;
        if (ud1Var == null) {
            ud1Var = new ud1(activity, new hkb(this, (byte) 4));
            this.D0 = ud1Var;
        }
        ud1Var.a(this.C0);
        b3a b3aVar = this.E0;
        if (b3aVar != null) {
            llb llbVar = this.B0;
            Object blurRenderNode = llbVar.getBlurRenderNode();
            b3aVar.G = llbVar;
            b3aVar.H = blurRenderNode;
            b3aVar.invalidate();
        }
    }

    public final boolean q0() {
        clb clbVar;
        if ((!this.Q1 && !this.R1) || (clbVar = this.C0) == null || !clbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        gib gibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (gibVar = this.L1) == null) {
            return;
        }
        boolean z = gibVar.K;
        byte b = 1;
        mlb mlbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (gibVar.Z0 == null) {
                q = mlbVar.getPhotoBitmap();
            } else {
                mkb mkbVar = new mkb(this, (byte) 4);
                Point point = bm.q;
                q = gib.q(mkbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            voc textureView = mlbVar.getTextureView();
            int orientation = mlbVar.getOrientation();
            gib gibVar2 = this.L1;
            sh8 sh8Var = new sh8(this.b, textureView, bitmap, null, orientation, gibVar2 != null ? gibVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = sh8Var;
            this.r.addView(sh8Var);
            qh8 qh8Var = this.D1;
            if (qh8Var != null) {
                qh8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            mlbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            ih8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            klb klbVar = this.i0;
            if (blurControl != null) {
                klbVar.addView(blurControl);
            }
            kh8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                klbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new okb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new okb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        iy4 iy4Var = this.N0;
        llb llbVar = this.B0;
        if (iy4Var != null) {
            boolean z2 = llbVar != null && llbVar.i();
            iy4 iy4Var2 = this.N0;
            if (z2 == iy4Var2.Q) {
                return;
            } else {
                iy4Var = iy4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (iy4Var != null) {
            v();
        }
        iy4 iy4Var3 = new iy4(this, this.c, this.b, this.a, this.n2, z, !z, llbVar != null && llbVar.i());
        this.N0 = iy4Var3;
        iy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(llbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - llbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new gkb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new zq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new eo6(this, b));
        nb6 nb6Var = this.m2;
        if (nb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = nb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, j3f.e(-1, -1, sv7.D1));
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
        gib gibVar;
        mlb mlbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        pj9 renderView;
        klb klbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        mlb mlbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = mlbVar2.getPaintSize();
        gib gibVar2 = this.L1;
        Bitmap decodeFile = (gibVar2 == null || !(gibVar2.c || gibVar2.g || this.I1 != null) || (file2 = gibVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        gib gibVar3 = this.L1;
        boolean z6 = false;
        if (gibVar3 == null || (!(gibVar3.c || gibVar3.g || this.I1 != null) || (file = gibVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                klb klbVar2 = this.i0;
                int measuredWidth = klbVar2.getMeasuredWidth();
                int measuredHeight = klbVar2.getMeasuredHeight();
                gibVar = this.L1;
                if (gibVar != null || gibVar.M) {
                    mlbVar = mlbVar2;
                    z2 = false;
                } else {
                    mlbVar = mlbVar2;
                    z2 = true;
                }
                File file3 = gibVar != null ? null : gibVar.L;
                if (gibVar == null && gibVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (gibVar != null || gibVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = mlbVar.getOrientation();
                gib gibVar4 = this.L1;
                ArrayList arrayList = gibVar4 != null ? gibVar4.T0 : null;
                lu6 lu6Var = new lu6();
                v10 v10Var = this.t0;
                mlb mlbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                blb blbVar = new blb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, gibVar4, measuredWidth, measuredHeight, lu6Var, this.s0, this.a, v10Var, mlbVar3);
                this.w1 = blbVar;
                gib gibVar5 = this.L1;
                blbVar.setHasAudio(gibVar5 == null && gibVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    klbVar = klbVar2;
                    klbVar.addView(this.x1);
                } else {
                    klbVar = klbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    klbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    klbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    klbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    klbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new gkb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new gkb(this, (byte) 14));
                blb blbVar2 = this.w1;
                blbVar2.s0.setVisibility(0);
                blbVar2.p0.setVisibility(0);
                blbVar2.q0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        klb klbVar22 = this.i0;
        int measuredWidth2 = klbVar22.getMeasuredWidth();
        int measuredHeight2 = klbVar22.getMeasuredHeight();
        gibVar = this.L1;
        if (gibVar != null) {
        }
        mlbVar = mlbVar2;
        z2 = false;
        if (gibVar != null) {
        }
        if (gibVar == null) {
        }
        z3 = false;
        if (gibVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = mlbVar.getOrientation();
        gib gibVar42 = this.L1;
        ArrayList arrayList2 = gibVar42 != null ? gibVar42.T0 : null;
        lu6 lu6Var2 = new lu6();
        v10 v10Var2 = this.t0;
        mlb mlbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        blb blbVar3 = new blb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, gibVar42, measuredWidth2, measuredHeight2, lu6Var2, this.s0, this.a, v10Var2, mlbVar32);
        this.w1 = blbVar3;
        gib gibVar52 = this.L1;
        blbVar3.setHasAudio(gibVar52 == null && gibVar52.y != null);
        this.w1.setBlurManager(this.s0);
        this.r.addView(this.w1);
        renderView = this.w1.getRenderView();
        this.x1 = renderView;
        if (renderView == null) {
        }
        renderInputView = this.w1.getRenderInputView();
        this.y1 = renderInputView;
        if (renderInputView != null) {
        }
        textDimView = this.w1.getTextDimView();
        this.z1 = textDimView;
        if (textDimView != null) {
        }
        entitiesView = this.w1.getEntitiesView();
        this.A1 = entitiesView;
        if (entitiesView != null) {
        }
        selectionEntitiesView = this.w1.getSelectionEntitiesView();
        this.B1 = selectionEntitiesView;
        if (selectionEntitiesView != null) {
        }
        V();
        this.w1.setOnDoneButtonClickedListener(new gkb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new gkb(this, (byte) 14));
        blb blbVar22 = this.w1;
        blbVar22.s0.setVisibility(0);
        blbVar22.p0.setVisibility(0);
        blbVar22.q0.setVisibility(0);
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((q79) ud1Var.h);
            this.D0 = null;
            llb llbVar = this.B0;
            if (llbVar != null) {
                llbVar.c.b(null);
            }
        }
        b3a b3aVar = this.E0;
        if (b3aVar != null) {
            b3aVar.G = null;
            b3aVar.H = null;
            b3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new gkb(this, (byte) 9));
                return;
            }
            b0(new gkb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            llb llbVar2 = this.B0;
            if (llbVar2 != null) {
                llbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        iy4 iy4Var = this.N0;
        if (iy4Var == null) {
            return;
        }
        this.n.removeView(iy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        nza nzaVar = this.p2;
        if (nzaVar != null) {
            nzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        sh8 sh8Var = this.C1;
        if (sh8Var == null) {
            return;
        }
        sh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        klb klbVar = this.i0;
        if (textureView != null) {
            klbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        ih8 ih8Var = this.F1;
        if (ih8Var != null) {
            klbVar.removeView(ih8Var);
            this.F1 = null;
        }
        kh8 kh8Var = this.G1;
        if (kh8Var != null) {
            klbVar.removeView(kh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        blb blbVar = this.w1;
        if (blbVar != null) {
            blbVar.s0.removeAllViews();
            blb blbVar2 = this.w1;
            td1 td1Var = blbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            blbVar2.p0.h();
            blbVar2.s0.setVisibility(8);
            blbVar2.r0.setVisibility(8);
            blbVar2.f0.postRunnable(new ln6((byte) 12));
            h58 h58Var = blbVar2.P1;
            if (h58Var != null) {
                h58Var.dismiss();
            }
            fp2 fp2Var = blbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            pj9 pj9Var = this.x1;
            klb klbVar = this.i0;
            if (pj9Var != null) {
                klbVar.removeView(pj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                klbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                klbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                klbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                klbVar.removeView(view4);
                this.B1 = null;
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
