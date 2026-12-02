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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class vgb implements kr7 {
    public static vgb H2;
    public dm2 A0;
    public View A1;
    public final qfb A2;
    public final jgb B0;
    public View B1;
    public boolean B2;
    public agb C0;
    public md8 C1;
    public boolean C2;
    public uc1 D0;
    public final kd8 D1;
    public boolean D2;
    public final g56 E;
    public final xy9 E0;
    public TextureView E1;
    public fgb E2;
    public ValueAnimator F;
    public final tyb F0;
    public cd8 F1;
    public float F2;
    public qgb G;
    public final uyb G0;
    public ed8 G1;
    public ValueAnimator G2;
    public float H;
    public final im2 H0;
    public File H1;
    public final RectF I;
    public final tyb I0;
    public ArrayList I1;
    public float J;
    public final hm2 J0;
    public ArrayList J1;
    public boolean K;
    public final zlc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public ddb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public fw4 N0;
    public long N1;
    public long O;
    public cs3 O0;
    public boolean O1;
    public boolean P;
    public final ma9 P0;
    public int P1;
    public final on Q;
    public final o51 Q0;
    public boolean Q1;
    public Runnable R;
    public final sfb R0;
    public boolean R1;
    public shc S;
    public final nm4 S0;
    public boolean S1;
    public int T;
    public final nm4 T0;
    public boolean T1;
    public int U;
    public final gj5 U0;
    public float U1;
    public int V;
    public final gj5 V0;
    public int V1;
    public boolean W;
    public final k9d W0;
    public boolean W1;
    public boolean X;
    public final kj5 X0;
    public boolean X1;
    public boolean Y;
    public final kgb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final d73 a;
    public int a0;
    public final pxb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final qlc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ar8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final lgb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final rfb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final mr3 f1;
    public Runnable f2;
    public byte g0;
    public t69 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final w69 h1;
    public pdb h2;
    public final igb i0;
    public t69 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final m81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final kj5 l1;
    public boolean l2;
    public final idb m0;
    public final kj5 m1;
    public z76 m2;
    public final ugb n;
    public final FrameLayout n0;
    public final kj5 n1;
    public hr6 n2;
    public final nm4 o0;
    public final kj5 o1;
    public ValueAnimator o2;
    public final e7a p0;
    public final br8 p1;
    public uua p2;
    public final era q0;
    public final pac q1;
    public Boolean q2;
    public final ngb r;
    public zeb r0;
    public kc1 r1;
    public hfb r2;
    public final pm4 s;
    public final em0 s0;
    public ggb s1;
    public AnimatorSet s2;
    public final y00 t0;
    public hgb t1;
    public boolean t2;
    public final iv8 u0;
    public final pxb u1;
    public int u2;
    public boolean v0;
    public final o51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public zfb w1;
    public rgb w2;
    public long x;
    public String x0;
    public jf9 x1;
    public boolean x2;
    public mgb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public efb y2;
    public xeb z0;
    public View z1;
    public lm3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [qfb] */
    public vgb(Activity activity, int i) {
        d73 d73Var = new d73();
        this.a = d73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new on((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new xeb();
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
        vfb vfbVar = new vfb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new mw4() { // from class: qfb
            @Override // mw4
            public final void a(jw4 jw4Var, int[] iArr) {
                ma9 ma9Var = vgb.this.P0;
                if (ma9Var != null) {
                    ma9Var.h();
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
        gl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ugb ugbVar = new ugb(this, activity);
        this.n = ugbVar;
        byte b = 7;
        lfb lfbVar = new lfb(this, b);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(ugbVar, lfbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        pm4 pm4Var = new pm4(activity, windowManager, this.n, layoutParams);
        this.s = pm4Var;
        pm4Var.a(new dgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ugb ugbVar2 = this.n;
        ngb ngbVar = new ngb(this, activity);
        this.r = ngbVar;
        ugbVar2.addView(ngbVar);
        ngb ngbVar2 = this.r;
        igb igbVar = new igb(this, activity);
        this.i0 = igbVar;
        ngbVar2.addView(igbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new em0(this.i0);
        this.t0 = new y00();
        ngb ngbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        ngbVar3.addView(frameLayout);
        ngb ngbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        ngbVar4.addView(frameLayout2);
        ngb ngbVar5 = this.r;
        idb idbVar = new idb((byte) 1, activity, this);
        this.m0 = idbVar;
        ngbVar5.addView(idbVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        ngb ngbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        ngbVar6.addView(frameLayout3);
        h31.a(this.n, new az((byte) 16));
        jgb jgbVar = new jgb(this, activity, this.s0, this.r, d73Var);
        this.B0 = jgbVar;
        ugb ugbVar3 = this.n;
        Objects.requireNonNull(ugbVar3);
        jgbVar.setCancelGestures(new pbb(ugbVar3, (byte) 9));
        this.B0.setResetState(new efb(this, (byte) 22));
        this.i0.addView(this.B0, vxe.e(-1, -1, or7.D1));
        this.B0.setOnClickListener(new ffb(this, (byte) 14));
        igb igbVar2 = this.i0;
        boolean z = this.K;
        igbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        igb igbVar3 = this.i0;
        float M = gl.M(12.0f);
        xi xiVar = fnc.a;
        igbVar3.setOutlineProvider(new dnc(0, M));
        this.i0.setClipToOutline(true);
        efb efbVar = new efb(this, (byte) 23);
        kd8 kd8Var = new kd8(activity);
        kd8Var.a = new TextPaint(1);
        kd8Var.b = new TextPaint(1);
        q53 q53Var = q53.h;
        kd8Var.s = new lm(kd8Var, 0L, 350L, q53Var);
        kd8Var.J = new f58(kd8Var, (byte) 12);
        kd8Var.y = efbVar;
        this.D1 = kd8Var;
        kgb kgbVar = new kgb(this, activity, this.s0, this.t0);
        this.Y0 = kgbVar;
        kgbVar.setCollageView(this.B0);
        kgb kgbVar2 = this.Y0;
        kgbVar2.w = new efb(this, (byte) 24);
        kgbVar2.setOnTapListener(new efb(this, (byte) 25));
        this.Y0.setVisibility(8);
        kgb kgbVar3 = this.Y0;
        kgbVar3.O = new efb(this, (byte) 26);
        this.i0.addView(kgbVar3, vxe.e(-1, -1, or7.D1));
        this.i0.addView(this.D1, vxe.e(-1, -1, or7.D1));
        ugb ugbVar4 = this.n;
        lgb lgbVar = new lgb(this, activity, ugbVar4, ugbVar4, this.r, d73Var, this.s0);
        this.d1 = lgbVar;
        lgbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new wka((byte) 15));
        h31.a(this.m0, new fy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new gfb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new gfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new gfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new gfb(this, b));
        iv8 iv8Var = new iv8((byte) 13, activity, this);
        this.u0 = iv8Var;
        this.r.addView(iv8Var);
        pxb pxbVar = new pxb(activity, this.r, this.i0, d73Var, this.s0);
        this.a1 = pxbVar;
        pxbVar.setOnTimelineClick(new efb(this, (byte) 18));
        this.a1.setOnHeightChange(new efb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, vxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        qlc qlcVar = new qlc(activity);
        this.b1 = qlcVar;
        qlcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, vxe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, vxe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, vxe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        pxb pxbVar2 = new pxb(activity, this.r, this.i0, d73Var, this.s0);
        this.u1 = pxbVar2;
        pxbVar2.Y0 = true;
        pxbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, vxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        rfb rfbVar = new rfb(this, activity, d73Var, this.s0);
        this.e1 = rfbVar;
        rfbVar.setVisibility(8);
        this.m0.addView(this.e1, vxe.e(-1, -2, 85));
        nm4 nm4Var = new nm4(activity);
        this.o0 = nm4Var;
        nm4Var.setContentDescription(ue6.M0(2131754874, null));
        nm4 nm4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        nm4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        nm4 nm4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nm4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(etb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new ffb(this, (byte) 3));
        this.j0.addView(this.o0, vxe.e(56, 56, 51));
        this.s.a(this.o0);
        e7a e7aVar = new e7a(activity, i);
        this.p0 = e7aVar;
        e7aVar.a(false, false);
        this.p0.setOnClickListener(new f29(this, activity, (byte) 28));
        this.j0.addView(this.p0, vxe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        era eraVar = new era(activity);
        this.q0 = eraVar;
        eraVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(ue6.M0(2131746067, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, vxe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, vxe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        gfb gfbVar = new gfb(this, b2);
        ugb ugbVar5 = this.n;
        mr3 mr3Var = new mr3(activity);
        mr3Var.x = true;
        mr3Var.y = true;
        mr3Var.h = gfbVar;
        mr3Var.a = i;
        mr3Var.b = ugbVar5;
        mr3Var.setScaleType(scaleType);
        mr3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        mr3Var.setBackground(etb.f0(553648127, 1, -1));
        mr3Var.setVisibility(8);
        mr3Var.setAlpha(0.0f);
        mr3Var.setOnClickListener(new ri3(mr3Var, (byte) 4));
        mr3Var.f = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        mr3Var.d();
        this.f1 = mr3Var;
        kj5 kj5Var = new kj5(activity, 1);
        kj5Var.o(1.0f, -71.0f);
        kj5Var.d = 2000L;
        kj5Var.V = false;
        kj5Var.I.r(true, false);
        this.l1 = kj5Var;
        kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, vxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        w69 w69Var = new w69(activity);
        this.h1 = w69Var;
        w69Var.setScaleType(scaleType);
        w69 w69Var2 = this.h1;
        ddb ddbVar = this.L1;
        w69Var2.setImageResource((ddbVar == null || !ddbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(etb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new ffb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        m81 m81Var = new m81(activity);
        this.k1 = m81Var;
        m81Var.setBackground(etb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new ffb(this, (byte) 5));
        this.k0.addView(this.k1, vxe.r(46, 56, 53));
        this.k0.addView(this.h1, vxe.r(46, 56, 53));
        this.k0.addView(this.f1, vxe.e(46, 56, 53));
        tyb tybVar = new tyb(activity);
        this.F0 = tybVar;
        tybVar.setBackground(etb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new ffb(this, (byte) 6));
        this.F0.setOnLongClickListener(new xs(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, vxe.e(56, 56, 53));
        uyb uybVar = new uyb(activity);
        this.G0 = uybVar;
        uybVar.setContentDescription(ue6.M0(2131754882, null));
        this.G0.setOnClickListener(new ffb(this, (byte) 7));
        boolean g0 = it3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, vxe.e(56, 56, 53));
        im2 im2Var = new im2(activity);
        this.H0 = im2Var;
        im2Var.setContentDescription(ue6.M0(2131754891, null));
        this.H0.setBackground(etb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (dm2) dm2.a().get(6);
        }
        this.H0.setOnClickListener(new ffb(this, b2));
        this.H0.a(new em2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, vxe.e(56, 56, 53));
        tyb tybVar2 = new tyb(activity);
        this.I0 = tybVar2;
        tybVar2.setContentDescription(ue6.M0(2131754890, null));
        this.I0.setBackground(etb.f0(553648127, 1, -1));
        this.I0.a(new em2(new dm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new ffb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, vxe.e(56, 56, 53));
        hm2 hm2Var = new hm2(activity, this.s);
        this.J0 = hm2Var;
        hm2Var.a.z0(6);
        this.J0.setSelected((dm2) null);
        this.J0.setOnLayoutClick(new gfb(this, (byte) 9));
        this.j0.addView(this.J0, vxe.e(-1, 56, 53));
        kj5 kj5Var2 = new kj5(activity, 1);
        kj5Var2.o(1.0f, -20.0f);
        kj5Var2.d = 5000L;
        kj5Var2.j(true);
        kj5Var2.u(ue6.M0(2131744357, null));
        kj5Var2.r0 = new oxa((byte) 4);
        this.m1 = kj5Var2;
        kj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, vxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        kj5 kj5Var3 = new kj5(activity, 2);
        kj5Var3.o(0.0f, 28.0f);
        kj5Var3.d = 5000L;
        kj5Var3.q(true);
        this.n1 = kj5Var3;
        this.j0.addView(kj5Var3, vxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        kj5 kj5Var4 = new kj5(activity, 1);
        kj5Var4.o(1.0f, -20.0f);
        kj5Var4.d = 5000L;
        kj5Var4.u(ue6.M0(2131744345, null));
        this.o1 = kj5Var4;
        kj5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, vxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        zlc zlcVar = new zlc(activity);
        Paint paint = new Paint(1);
        zlcVar.a = paint;
        Paint paint2 = new Paint(1);
        zlcVar.b = paint2;
        zlcVar.e = new lm(zlcVar, 0L, 250L, q53Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        gn gnVar = new gn(false, true, true);
        zlcVar.c = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(zlcVar);
        gnVar.b = 1;
        zlcVar.a(0L, false);
        this.K0 = zlcVar;
        i0(false, false);
        this.j0.addView(this.K0, vxe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        ma9 ma9Var = new ma9(activity);
        this.P0 = ma9Var;
        ma9Var.setDelegate(vfbVar);
        ma9 ma9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        ma9Var2.o0 = -1.0f;
        ma9Var2.p0 = z2;
        ma9Var2.invalidate();
        this.l0.addView(this.P0, vxe.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o51 o51Var = new o51(d73Var, activity, true);
        this.Q0 = o51Var;
        o51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ue6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, vxe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new ffb(this, (byte) 10));
        kj5 kj5Var5 = new kj5(activity, 3);
        kj5Var5.q(true);
        kj5Var5.u(ue6.M0(2131744355, null));
        kj5Var5.h = gl.M(320.0f);
        kj5Var5.d = 5000L;
        kj5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = kj5Var5;
        this.l0.addView(kj5Var5, vxe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        k9d k9dVar = new k9d(activity);
        this.W0 = k9dVar;
        k9dVar.N = false;
        k9dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, vxe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new lfb(this, b2));
        k9d k9dVar2 = this.W0;
        this.U1 = 0.0f;
        k9dVar2.b(false, 0.0f);
        xy9 xy9Var = new xy9(activity, i, new efb(this, (byte) 21));
        this.E0 = xy9Var;
        xy9Var.c = new gfb(this, (byte) 10);
        this.l0.addView(xy9Var, vxe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        sfb sfbVar = new sfb(this, activity);
        this.R0 = sfbVar;
        sfbVar.setOnSwitchModeListener(new gfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new gfb(this, (byte) 12));
        this.n0.addView(this.R0, vxe.e(-1, 48, 55));
        this.s.a(this.R0);
        nm4 nm4Var4 = new nm4(activity);
        this.S0 = nm4Var4;
        nm4Var4.setContentDescription(ue6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(etb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, vxe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new ffb(this, (byte) 11));
        nm4 nm4Var5 = new nm4(activity);
        this.T0 = nm4Var5;
        nm4Var5.setContentDescription(ue6.M0(2131748533, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(etb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, vxe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new ffb(this, (byte) 12));
        gj5 gj5Var = new gj5(activity);
        this.U0 = gj5Var;
        this.n0.addView(gj5Var, vxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        gj5 gj5Var2 = new gj5(activity);
        this.V0 = gj5Var2;
        gj5Var2.a.t(ue6.M0(2131744344, null), false, true);
        gj5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, vxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o51 o51Var2 = new o51(d73Var, activity, true);
        o51Var2.setRoundRadius(24);
        this.v1 = o51Var2;
        o51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ue6.M0(2131744330, null), false, true);
        this.v1.setOnClickListener(new ffb(this, (byte) 13));
        this.n0.addView(this.v1, vxe.d(-1, 48.0f, or7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ar8 ar8Var = new ar8(activity);
        ar8Var.b = new ArrayList();
        ar8Var.e = true;
        ar8Var.h = true;
        View view = new View(activity);
        ar8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        ar8Var.addView(view, vxe.e(-1, -1, or7.D1));
        ar8Var.a(0, R.drawable.media_draw, ue6.M0(2131754809, null));
        ar8Var.a(2, R.drawable.msg_photo_sticker, ue6.M0(2131754751, null));
        ar8Var.a(1, R.drawable.msg_photo_text2, ue6.M0(2131754802, null));
        ar8Var.a(3, R.drawable.media_crop, ue6.M0(2131751656, null));
        ar8Var.a(4, R.drawable.msg_photo_settings, ue6.M0(2131754806, null));
        String M0 = ue6.M0(2131745355, null);
        ar8Var.d = M0;
        ar8Var.e = true;
        zq8 zq8Var = new zq8(ar8Var, activity, M0, true);
        ar8Var.c = zq8Var;
        zq8Var.setContentDescription(ue6.M0(2131745355, null));
        ar8Var.addView(ar8Var.c, vxe.c(-2.0f, -2));
        ar8Var.e();
        this.c1 = ar8Var;
        ar8Var.setVisibility(8);
        this.c1.setOnClickListener(new gfb(this, (byte) 13));
        this.n0.addView(this.c1, vxe.e(-1, 52, 23));
        pac pacVar = new pac(activity);
        this.q1 = pacVar;
        pacVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, vxe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        br8 br8Var = new br8(activity, i, d73Var);
        this.p1 = br8Var;
        this.i0.addView(br8Var, vxe.e(-1, -1, or7.D1));
        m0(false);
    }

    public static vgb D(Activity activity, int i) {
        vgb vgbVar = H2;
        if (vgbVar != null && (vgbVar.b != activity || vgbVar.c != i)) {
            vgbVar.p(false);
            vgbVar = null;
            H2 = null;
        }
        if (vgbVar != null) {
            return vgbVar;
        }
        vgb vgbVar2 = new vgb(activity, i);
        H2 = vgbVar2;
        return vgbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = m00.e(context, R.drawable.story_camera);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new egb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        vgb vgbVar = H2;
        if (vgbVar != null) {
            vgbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        ddb ddbVar = this.L1;
        if (ddbVar != null) {
            return ddbVar.r();
        }
        return 1;
    }

    public final String B() {
        agb agbVar = this.C0;
        if (agbVar == null || agbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final cs3 C() {
        if (this.O0 == null) {
            cs3 cs3Var = new cs3(this.b);
            this.O0 = cs3Var;
            this.l0.addView(cs3Var, vxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        agb agbVar = this.C0;
        if (agbVar == null || agbVar.getCameraSession() == null) {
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
            t69 t69Var = new t69(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = t69Var;
            t69Var.h = true;
            ddb ddbVar = this.L1;
            byte b = 0;
            if (ddbVar == null || !ddbVar.y0) {
                t69Var.K(0);
                this.i1.H(0);
            } else {
                t69Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = etb.v0(etb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(etb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new ffb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, vxe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        zfb zfbVar = this.w1;
        if (zfbVar == null) {
            return;
        }
        this.w2 = null;
        zfbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-gl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(gl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-gl.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        fw4 fw4Var;
        if (this.X || (fw4Var = this.N0) == null) {
            return false;
        }
        return fw4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) gl.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)));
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
        ddb ddbVar;
        ddb ddbVar2;
        o51 o51Var;
        era eraVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        ddb ddbVar3;
        ddb ddbVar4;
        ddb ddbVar5;
        ddb ddbVar6;
        agb agbVar;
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
        ar8 ar8Var = this.c1;
        if (ar8Var != null) {
            ar8Var.b(i == 1, z);
        }
        hm2 hm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !hm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !hm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || hm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        jgb jgbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (agbVar = this.C0) == null || !agbVar.a || hm2Var.e || jgbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || hm2Var.e) ? false : true, z);
        m0(z);
        mr3 mr3Var = this.f1;
        m81 m81Var = this.k1;
        w69 w69Var = this.h1;
        pxb pxbVar = this.u1;
        pxb pxbVar2 = this.a1;
        o51 o51Var2 = this.v1;
        era eraVar2 = this.q0;
        lgb lgbVar = this.d1;
        gj5 gj5Var = this.V0;
        gj5 gj5Var2 = this.U0;
        xy9 xy9Var = this.E0;
        kgb kgbVar = this.Y0;
        idb idbVar = this.m0;
        sfb sfbVar = this.R0;
        ma9 ma9Var = this.P0;
        if (!z) {
            agb agbVar2 = this.C0;
            if (agbVar2 != null) {
                agbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            kgbVar.setAlpha(((i != 1 || jgbVar.i()) && i != 2) ? 0.0f : 1.0f);
            jgbVar.setAlpha((i == 0 || (i == 1 && jgbVar.i())) ? 1.0f : 0.0f);
            ma9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            ma9Var.setTranslationY(i == 0 ? 0.0f : gl.M(16.0f));
            xy9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            sfbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            sfbVar.setTranslationY((i != 0 || H()) ? gl.M(16.0f) : 0.0f);
            gj5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            gj5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            idbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            idbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : gl.M(12.0f));
            lgbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            w69Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            m81Var.setAlpha((i != 1 || (this.P1 != 1 && ((ddbVar2 = this.L1) == null || TextUtils.isEmpty(ddbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            mr3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (ddbVar = this.L1) != null && ddbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            pxbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            pxbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            eraVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o51Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        agb agbVar3 = this.C0;
        if (agbVar3 != null) {
            o51Var = o51Var2;
            eraVar = eraVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(agbVar3, (Property<agb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o51Var = o51Var2;
            eraVar = eraVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || jgbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && jgbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(jgbVar, (Property<jgb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ma9Var, (Property<ma9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : gl.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(ma9Var, (Property<ma9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(xy9Var, (Property<xy9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(sfbVar, (Property<sfb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(sfbVar, (Property<sfb, Float>) property2, (i != 0 || H()) ? gl.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gj5Var2, (Property<gj5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(idbVar, (Property<idb, Float>) property, ((i == 1 && ((ddbVar6 = this.L1) == null || ddbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((ddbVar5 = this.L1) == null || ddbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = gl.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(idbVar, (Property<idb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o51Var, (Property<o51, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(pxbVar2, (Property<pxb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(pxbVar, (Property<pxb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, (i == 1 || (this.P1 != 1 && ((ddbVar4 = this.L1) == null || TextUtils.isEmpty(ddbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (ddbVar3 = this.L1) != null && ddbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<k9d, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new wfb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(q53.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(idbVar, (Property<idb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o51Var, (Property<o51, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(pxbVar2, (Property<pxb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(pxbVar, (Property<pxb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, (i == 1 || (this.P1 != 1 && ((ddbVar4 = this.L1) == null || TextUtils.isEmpty(ddbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<k9d, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new wfb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(q53.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        pdb pdbVar = this.h2;
        if (pdbVar != null) {
            gl.r(pdbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new pdb((Object) this, (Object) runnable, (byte) 5);
        kgb kgbVar = this.Y0;
        kgbVar.setAlpha(0.0f);
        kgbVar.setVisibility(0);
        kgbVar.n(this.L1, this.h2, j);
        kgbVar.q(this.L1, false);
        gl.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        ddb ddbVar;
        ddb ddbVar2;
        ddb ddbVar3;
        zfb zfbVar;
        ddb ddbVar4;
        zfb zfbVar2;
        zfb zfbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            lgb lgbVar = this.d1;
            if (lgbVar != null && lgbVar.O1) {
                lgbVar.N1 = false;
                lgbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                ma9 ma9Var = this.P0;
                if (ma9Var.s0) {
                    ma9Var.s0 = false;
                    ma9Var.w0 = SystemClock.elapsedRealtime();
                    ma9Var.v0 = true;
                    ((vfb) ma9Var.a).e(false);
                    ma9Var.K.c(false);
                    ma9Var.L.c(false);
                    ma9Var.M.c(false);
                    ma9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !lgbVar.p()) {
                rfb rfbVar = this.e1;
                if (rfbVar.N) {
                    rfbVar.d(false, true);
                    return false;
                }
                fw4 fw4Var = this.N0;
                if (fw4Var != null) {
                    r7 r7Var = fw4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (fw4Var.w.c()) {
                        gl.u1(searchField);
                        return false;
                    }
                    fw4Var.y.G(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (zfbVar3 = this.w1) == null || !zfbVar3.x0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    jgb jgbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = jgbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((mm2) obj).n != null) {
                                jgbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((ddbVar2 = this.L1) == null || (!ddbVar2.n && !ddbVar2.u)) && !this.v0)) {
                        if (ddbVar2 != null && ddbVar2.g && ((zfbVar2 = this.w1) == null || !zfbVar2.r0())) {
                            ddb ddbVar5 = this.L1;
                            if (!ddbVar5.j) {
                            }
                        }
                        zfb zfbVar4 = this.w1;
                        if (zfbVar4 == null || !zfbVar4.x0()) {
                            if (this.w0 == 0 && (((this.M1 && !jgbVar.i() && (((zfbVar = this.w1) == null || !zfbVar.r0()) && ((ddbVar4 = this.L1) == null || ddbVar4.Z0 == null))) || !this.c1.h) && (((ddbVar3 = this.L1) == null || !ddbVar3.g || (!ddbVar3.n && !ddbVar3.u)) && !this.v0 && (ddbVar3 == null || !ddbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            d73 d73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d73Var, this.b);
                            String M0 = ue6.M0(2131751362, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = ue6.M0(2131746992, null);
                            ddb ddbVar6 = this.L1;
                            if (ddbVar6 != null && !ddbVar6.g && !ddbVar6.o) {
                                alertDialog$Builder.h(ue6.M0(ddbVar6.c ? 2131744294 : 2131744126, null), new lfb(this, (byte) 9));
                            }
                            ddb ddbVar7 = this.L1;
                            alertDialog$Builder.j(ue6.M0((ddbVar7 == null || !ddbVar7.c || ddbVar7.g) ? 2131751363 : 2131744327, null), new lfb(this, (byte) 10));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            hdVar.show();
                            View c = hdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = etb.q7;
                                cub.X((TextView) c, i2, d73Var);
                                rf0 Y = etb.Y(yn2.o(etb.v0(i2, d73Var), 51), 6, 6);
                                ytb g = cub.g(i2, 51);
                                c.setBackground(Y);
                                cub.j(c, Y, null, g, d73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (ddbVar = this.L1) == null || ddbVar.b0) {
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
        ma9 ma9Var = this.P0;
        if (i == 0) {
            u(false);
            ma9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        lgb lgbVar = this.d1;
        idb idbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            idbVar.setVisibility(i2 == 1 ? 0 : 8);
            lgbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        qlc qlcVar = this.b1;
        kgb kgbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            idbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            kgbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            pac pacVar = this.q1;
            pacVar.setAlpha(0.0f);
            pacVar.setVisibility(8);
            qlcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        kd8 kd8Var = this.D1;
        if (i2 == 1) {
            ddb ddbVar = this.L1;
            if (ddbVar == null || !ddbVar.n) {
                t();
                G();
            }
            if (kd8Var != null) {
                kd8Var.setAllowTouch(false);
            }
            kgbVar.x(2, false);
            kgbVar.x(3, false);
            kgbVar.x(4, false);
            kgbVar.x(5, false);
            kgbVar.x(7, false);
            ddb ddbVar2 = this.L1;
            j = 0;
            qlcVar.setVisibility((ddbVar2 == null || ddbVar2.h0 < 30000) ? 8 : 0);
            idbVar.setAlpha(1.0f);
            idbVar.setTranslationY(0.0f);
            ddb ddbVar3 = this.L1;
            lgbVar.setVisibility((ddbVar3 == null || ddbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            cs3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ie3 ie3Var = C.h;
            if (ie3Var != null) {
                gl.r(ie3Var);
            }
            ie3 ie3Var2 = new ie3(C, (byte) 19);
            C.h = ie3Var2;
            gl.e3(ie3Var2, 3500L);
            ma9Var.h();
        }
        this.W1 = false;
        if (kd8Var != null) {
            kd8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (lgbVar != null) {
            lgbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            nv6.d0(i4).D(0);
            nv6.d0(i4).Y0(false, true, false, 0);
            nv6.d0(i4).Y0(false, true, false, 2);
            ebb O1 = fg7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            fg7.s1(i4).O1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x053f  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        jgb jgbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        ddb ddbVar;
        boolean z;
        String str2;
        hx5 hx5Var;
        boolean z2;
        ddb ddbVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        ddb ddbVar3;
        boolean z5;
        vx n;
        ddb ddbVar4;
        rjc textureView;
        ddb ddbVar5;
        jgb jgbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            ma9 ma9Var = this.P0;
            ma9Var.setVisibility(0);
            if (ma9Var != null) {
                ma9Var.g(false);
            }
            this.R0.setVisibility(0);
            k9d k9dVar = this.W0;
            k9dVar.setVisibility(0);
            k9dVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            ddb ddbVar6 = this.L1;
            if (ddbVar6 != null) {
                ddbVar6.i(false);
                this.L1 = null;
            }
            if (jgbVar2 != null) {
                jgbVar2.b();
                ma9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new efb(this, (byte) 11));
            cs3 cs3Var = this.O0;
            if (cs3Var != null) {
                cs3Var.setVisibility(8);
            }
            this.X0.f(true);
            kj5 kj5Var = this.m1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
        }
        pxb pxbVar = this.a1;
        idb idbVar = this.m0;
        w69 w69Var = this.h1;
        ar8 ar8Var = this.c1;
        kgb kgbVar = this.Y0;
        lgb lgbVar = this.d1;
        era eraVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            ddb ddbVar7 = i2 == 1 ? this.L1 : null;
            mr3 mr3Var = this.f1;
            mr3Var.setEntry(ddbVar7);
            int i5 = this.P1;
            jgbVar = jgbVar2;
            m81 m81Var = this.k1;
            if (i5 == 1) {
                w69Var.setVisibility(0);
                ddb ddbVar8 = this.L1;
                f0(ddbVar8 != null && ddbVar8.Y, false);
                m81Var.setVisibility(0);
                kgbVar.x(-9982, false);
                ((ck8) m81Var.c).a(kgbVar.j(), false);
                eraVar.setRightPadding(gl.M(144.0f));
                r8 = 0;
            } else {
                ddb ddbVar9 = this.L1;
                if (ddbVar9 == null || TextUtils.isEmpty(ddbVar9.y)) {
                    r8 = 0;
                    eraVar.setRightPadding(gl.M(48.0f));
                } else {
                    w69Var.setVisibility(8);
                    r8 = 0;
                    m81Var.setVisibility(0);
                    ((ck8) m81Var.c).a(true, false);
                    eraVar.setRightPadding(gl.M(48.0f));
                }
            }
            mr3Var.setVisibility(r8);
            ddb ddbVar10 = this.L1;
            if (ddbVar10 == null || !ddbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            ar8Var.setVisibility(r8);
            kgbVar.setVisibility(r8);
            ddb ddbVar11 = this.L1;
            lgbVar.setVisibility(((ddbVar11 == null || ddbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            ddb ddbVar12 = this.L1;
            layoutParams.bottomMargin = gl.M(((ddbVar12 == null || ddbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            idbVar.setVisibility(0);
            idbVar.clearFocus();
            ddb ddbVar13 = this.L1;
            lgbVar.A(ddbVar13 == null ? 86400 : ddbVar13.I0, false);
            lgbVar.setPeriodVisible(!fg7.s1(i4).M3() && ((ddbVar = this.L1) == null || !ddbVar.g));
            ddb ddbVar14 = this.L1;
            lgbVar.setHasRoundVideo((ddbVar14 == null || ddbVar14.o0 == null) ? false : true);
            if (lgbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                ddb ddbVar15 = this.L1;
                if (ddbVar15 == null || !ddbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    lgbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = ddbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = rgc.r(fg7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        ddb ddbVar16 = this.L1;
                        append = new SpannableStringBuilder(z77.g6()).append((CharSequence) " ").append((CharSequence) r);
                        ddbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-bh3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        ddb ddbVar17 = this.L1;
                        append = new SpannableStringBuilder(z77.g6()).append((CharSequence) " ").append(charSequence3);
                        ddbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ue6.M0(2131744379, null));
                        i3 = i4;
                        spannableString.setSpan(new t67((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    lgbVar.v(append, str);
                }
            }
            ddb ddbVar18 = this.L1;
            boolean z6 = (ddbVar18 != null && ddbVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = pxbVar.k0;
            pxbVar.k0 = z6;
            pxbVar.j0.f(z6, true);
            pxbVar.invalidate();
        } else {
            jgbVar = jgbVar2;
            i3 = i4;
            charSequence = "";
        }
        o51 o51Var = this.v1;
        pxb pxbVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            eraVar.setVisibility(0);
            pxbVar2.setVisibility(0);
            ddb ddbVar19 = this.L1;
            if (ddbVar19 == null || !ddbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                eraVar.l(ue6.M0(2131746069, null), false);
            }
            idbVar.setVisibility(0);
            o51Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            eraVar.l(ue6.M0(2131746069, str2), z);
        }
        rfb rfbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            ddb ddbVar20 = this.L1;
            boolean z8 = (ddbVar20 == null || ddbVar20.J0 == 0) ? false : true;
            boolean z9 = ddbVar20 != null && ddbVar20.g;
            String M02 = ue6.M0(z9 ? 2131751311 : z8 ? 2131743446 : 2131747968, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, ar8Var.d) && z10 == ar8Var.e) {
                z3 = z8;
            } else {
                ar8Var.removeView(ar8Var.c);
                z3 = z8;
                Context context = ar8Var.getContext();
                ar8Var.d = M02;
                ar8Var.e = z10;
                zq8 zq8Var = new zq8(ar8Var, context, M02, z10);
                ar8Var.c = zq8Var;
                zq8Var.setContentDescription(M02);
                ar8Var.addView(ar8Var.c, vxe.c(-2.0f, -2));
                ar8Var.e();
            }
            pxbVar2.setVisibility(8);
            o51Var.setVisibility(8);
            if (!this.i2) {
                ddb ddbVar21 = this.L1;
                if (ddbVar21 == null || !ddbVar21.u) {
                    kgbVar.set(ddbVar21);
                } else {
                    kgbVar.l(ddbVar21);
                }
            }
            this.i2 = false;
            lgbVar.f.getEditText().setOnPremiumMenuLockClickListener(fg7.s1(i3).l5() ? null : new efb(this, (byte) 12));
            rfbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                rfbVar.d(false, false);
                rfbVar.c = arrayList;
                rfbVar.d = arrayList2;
                rfbVar.e = arrayList3;
                rfbVar.x = new upb(Integer.toString(arrayList.size()), 20.0f, gl.o1("fonts/num.otf"));
                rfbVar.L = new upb(ue6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                rfbVar.b.g3.O(false);
                rfbVar.setSelected(this.I1.indexOf(this.L1));
            }
            pxbVar.setMaxCount((z3 || z11 || this.I1 != null || ((ddbVar5 = this.L1) != null && (ddbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                ddb ddbVar22 = this.L1;
                if (ddbVar22 == null || !(ddbVar22.c || ddbVar22.g || this.v0)) {
                    lgbVar.W = true;
                    charSequence2 = charSequence;
                    lgbVar.f.setText(charSequence2);
                    ddb ddbVar23 = this.L1;
                    ar8Var.d(4, ddbVar23 != null || ((!ddbVar23.u || ddbVar23.K) && !ddbVar23.v()));
                    boolean z12 = r11.a;
                    ar8Var.d(3, false);
                    if (!this.O1 && !lgbVar.o()) {
                        ebb O1 = fg7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((ddbVar4 = this.L1) != null && (ddbVar4.g || ddbVar4.J0 != 0))) {
                            z4 = true;
                            ar8Var.setShareEnabled(z4);
                            ddb ddbVar24 = this.L1;
                            w69Var.setImageResource((ddbVar24 == null && ddbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            kgbVar.setVisibility(0);
                            pxbVar.setVisibility(0);
                            eraVar.setVisibility(0);
                            eraVar.setTranslationX(0.0f);
                            ddbVar3 = this.L1;
                            if (ddbVar3 == null) {
                                if (ddbVar3.J0 != 0) {
                                    eraVar.l(charSequence2, false);
                                } else if (ddbVar3.g) {
                                    hx5Var = null;
                                    eraVar.l(ue6.M0(2131746068, null), false);
                                    z2 = true;
                                } else if (ddbVar3.u) {
                                    eraVar.l(ue6.M0(2131746066, null), false);
                                } else if (ddbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    qc0 qc0Var = new qc0(32.0f, i7, eraVar);
                                    eraVar.setTranslationX(-gl.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(qc0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        qc0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) rgc.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = fg7.s1(i7).M0(Long.valueOf(-bh3.n(this.L1.q)));
                                        qc0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    eraVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                hx5Var = null;
                            } else {
                                z5 = false;
                            }
                            hx5Var = null;
                            eraVar.l(ue6.M0(2131746067, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    ar8Var.setShareEnabled(z4);
                    ddb ddbVar242 = this.L1;
                    w69Var.setImageResource((ddbVar242 == null && ddbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    kgbVar.setVisibility(0);
                    pxbVar.setVisibility(0);
                    eraVar.setVisibility(0);
                    eraVar.setTranslationX(0.0f);
                    ddbVar3 = this.L1;
                    if (ddbVar3 == null) {
                    }
                    hx5Var = null;
                    eraVar.l(ue6.M0(2131746067, null), z5);
                    z2 = true;
                } else {
                    if (ddbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    ddb ddbVar25 = this.L1;
                    if (ddbVar25.K && ddbVar25.a1 != null && (textureView = kgbVar.getTextureView()) != null) {
                        textureView.setDelegate(new lfb(this, (byte) 2));
                    }
                    lgbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            ddb ddbVar232 = this.L1;
            ar8Var.d(4, ddbVar232 != null || ((!ddbVar232.u || ddbVar232.K) && !ddbVar232.v()));
            boolean z122 = r11.a;
            ar8Var.d(3, false);
            if (!this.O1) {
                ebb O12 = fg7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                ar8Var.setShareEnabled(z4);
                ddb ddbVar2422 = this.L1;
                w69Var.setImageResource((ddbVar2422 == null && ddbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                kgbVar.setVisibility(0);
                pxbVar.setVisibility(0);
                eraVar.setVisibility(0);
                eraVar.setTranslationX(0.0f);
                ddbVar3 = this.L1;
                if (ddbVar3 == null) {
                }
                hx5Var = null;
                eraVar.l(ue6.M0(2131746067, null), z5);
                z2 = true;
            }
            z4 = false;
            ar8Var.setShareEnabled(z4);
            ddb ddbVar24222 = this.L1;
            w69Var.setImageResource((ddbVar24222 == null && ddbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            kgbVar.setVisibility(0);
            pxbVar.setVisibility(0);
            eraVar.setVisibility(0);
            eraVar.setTranslationX(0.0f);
            ddbVar3 = this.L1;
            if (ddbVar3 == null) {
            }
            hx5Var = null;
            eraVar.l(ue6.M0(2131746067, null), z5);
            z2 = true;
        } else {
            hx5Var = null;
            z2 = true;
        }
        if (i == z2) {
            hx5 hx5Var2 = lgbVar.V0;
            if (hx5Var2 != null) {
                hx5Var2.v();
                lgbVar.V0 = hx5Var;
            }
            this.l1.f(z2);
            if (rfbVar.N) {
                rfbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (ddbVar2 = this.L1) != null) {
            long j = ddbVar2.e0;
            if (j < 0) {
                ddbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = kgbVar.getDuration() < 100 ? this.L1.h0 : kgbVar.getDuration();
            ddb ddbVar26 = this.L1;
            if (ddbVar26.h0 <= 0) {
                ddbVar26.h0 = duration;
            }
            File file = ddbVar26.Z0;
            if (file == null) {
                file = ddbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            ddb ddbVar27 = this.L1;
            this.u1.o(false, absolutePath, ddbVar27.h0, ddbVar27.P);
            ddb ddbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (ddbVar28.Z * f);
            long j3 = (long) (ddbVar28.a0 * f);
            pxbVar2.a1 = j2;
            pxbVar2.b1 = j3;
            kxb kxbVar = pxbVar2.h;
            if (kxbVar != null) {
                kxbVar.a(true);
            }
            h9b h9bVar = new h9b(this, (byte) 2);
            pxbVar2.setDelegate(new ru8(h9bVar, (byte) 17));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            pxbVar2.setVideoLeft(max);
            pxbVar2.setVideoRight(0.04f + max);
            h9bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        kd8 kd8Var = this.D1;
        if (kd8Var != null) {
            kd8Var.setAllowTouch(false);
        }
        kj5 kj5Var2 = this.n1;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        h31.e();
        if (lgbVar != null) {
            xb1 xb1Var = lgbVar.f;
            xb1Var.l();
            xb1Var.m(true);
            lgbVar.e0 = true;
        }
        if (kgbVar != 0) {
            kgbVar.x(8, i2 != 1);
        }
        zfb zfbVar = this.w1;
        if (zfbVar != null) {
            zfbVar.setCoverPreview(i2 != 1);
        }
        kj5 kj5Var3 = this.o1;
        if (kj5Var3 != null) {
            kj5Var3.f(true);
        }
        jgbVar.setPreview(i2 == 1 && jgbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            igb igbVar = this.i0;
            igbVar.setAlpha(1.0f);
            igbVar.setTranslationX(0.0f);
            igbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        efb efbVar = this.y2;
        if (efbVar != null) {
            efbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        ddb ddbVar = this.L1;
        if (ddbVar != null) {
            if (ddbVar.n) {
                t();
                G();
                r();
            } else if (ddbVar.u) {
                if (ddbVar.K) {
                    this.Y0.t(ddbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        hf9 hf9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new efb(this, (byte) 8);
            }
        }
        lgb lgbVar = this.d1;
        if (lgbVar != null) {
            lgbVar.f.v();
        }
        ma9 ma9Var = this.P0;
        if (ma9Var != null) {
            ma9Var.h();
        }
        byte b = 1;
        br8 br8Var = this.p1;
        if (br8Var != null) {
            ebb O1 = fg7.s1(br8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(dgc.h(O1.a).n);
            br8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            br8Var.c.invalidate();
        }
        zfb zfbVar = this.w1;
        if (zfbVar != null && (hf9Var = zfbVar.E0.d) != null) {
            hf9Var.postRunnable(hf9Var.x);
        }
        kgb kgbVar = this.Y0;
        if (kgbVar != null) {
            kgbVar.x(0, false);
        }
        hs3 hs3Var = fg7.s1(this.c).O1().w;
        if (hs3Var.c || hs3Var.d) {
            return;
        }
        hs3Var.d = true;
        ds3 ds3Var = new ds3(hs3Var, b);
        vi7 a0 = vi7.a0(hs3Var.a);
        a0.a.c(new kd7((Object) a0, z, (Object) ds3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        zfb zfbVar;
        ggb ggbVar;
        hgb hgbVar;
        zfb zfbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (zfbVar2 = this.w1) != null) {
            zfbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (zfbVar = this.w1) != null) {
            zfbVar.T0.setLayerType(0, null);
        }
        kd8 kd8Var = this.D1;
        if (kd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            kd8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ggb ggbVar2 = this.s1;
            if (ggbVar2 != null) {
                ggbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ggbVar = this.s1) != null) {
            ggbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ggb ggbVar3 = this.s1;
            ggbVar3.y = null;
            o43 o43Var = ggbVar3.f;
            o43Var.M = null;
            o43Var.d = null;
            o43Var.K = false;
            ggbVar3.d.setVisibility(8);
            ggbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            hgb hgbVar2 = this.t1;
            if (hgbVar2 != null) {
                hgbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (hgbVar = this.t1) == null) {
            return;
        }
        hgbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        hgb hgbVar3 = this.t1;
        hgbVar3.b = null;
        o43 o43Var2 = hgbVar3.h;
        o43Var2.M = null;
        o43Var2.d = null;
        o43Var2.K = false;
        hgbVar3.e.setVisibility(8);
        hgbVar3.setVisibility(8);
    }

    public final void R(pgb pgbVar) {
        vx n;
        ugb ugbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ugbVar = this.n) != null && ugbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, ugbVar, layoutParams);
            windowManager.addView(ugbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (pgbVar != null) {
            this.G = pgbVar;
            this.K = pgbVar.a;
            rectF.set(pgbVar.c);
            this.H = pgbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        ngb ngbVar = this.r;
        ngbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        ngbVar.setTranslationX(0.0f);
        ngbVar.setTranslationY(0.0f);
        ngbVar.b(0.0f);
        ngbVar.setScaleX(1.0f);
        ngbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new efb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ogb ogbVar, ddb ddbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = ddbVar;
        this.P1 = ddbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ogbVar != null) {
            this.G = ogbVar;
            this.K = ogbVar.a;
            rectF.set(ogbVar.c);
            this.H = ogbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        ngb ngbVar = this.r;
        ngbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ngbVar.setTranslationX(0.0f);
        ngbVar.setTranslationY(0.0f);
        ngbVar.b(0.0f);
        ngbVar.setScaleX(1.0f);
        ngbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        ddb ddbVar2 = this.L1;
        if (ddbVar2 != null) {
            this.d1.setText(ddbVar2.C0);
        }
        K(new efb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        hx5 hx5Var;
        byte b = 1;
        kgb kgbVar = this.Y0;
        if (kgbVar != null) {
            kgbVar.x(4, true);
        }
        lgb lgbVar = this.d1;
        if (lgbVar != null && (hx5Var = lgbVar.V0) != null) {
            hx5Var.v();
            lgbVar.V0 = null;
        }
        op8 op8Var = new op8((e) new bgb(this, (byte) 1), 14, false);
        op8Var.setOnDismissListener(new ofb(this, b));
        op8Var.show();
    }

    public final void U(ogb ogbVar, ddb ddbVar) {
        vx n;
        ugb ugbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ugbVar = this.n) != null && ugbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, ugbVar, layoutParams);
            windowManager.addView(ugbVar, layoutParams);
            g0();
        }
        this.L1 = ddbVar;
        bfb.a(i, ddbVar);
        ddb ddbVar2 = this.L1;
        int i2 = (ddbVar2 == null || !ddbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = ddbVar2 != null && ddbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ogbVar != null) {
            this.G = ogbVar;
            this.K = ogbVar.a;
            rectF.set(ogbVar.c);
            this.H = ogbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        ngb ngbVar = this.r;
        ngbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ngbVar.setTranslationX(0.0f);
        ngbVar.setTranslationY(0.0f);
        ngbVar.b(0.0f);
        ngbVar.setScaleX(1.0f);
        ngbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        ddb ddbVar3 = this.L1;
        if (ddbVar3 != null) {
            this.d1.setText(ddbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new efb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        jf9 jf9Var = this.x1;
        if (jf9Var != null) {
            jf9Var.bringToFront();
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
        pac pacVar = this.q1;
        if (pacVar != null) {
            pacVar.bringToFront();
        }
        kd8 kd8Var = this.D1;
        if (kd8Var != null) {
            kd8Var.bringToFront();
        }
        cd8 cd8Var = this.F1;
        if (cd8Var != null) {
            cd8Var.bringToFront();
        }
        ed8 ed8Var = this.G1;
        if (ed8Var != null) {
            ed8Var.bringToFront();
        }
        br8 br8Var = this.p1;
        if (br8Var != null) {
            br8Var.bringToFront();
        }
        kc1 kc1Var = this.r1;
        if (kc1Var != null) {
            kc1Var.bringToFront();
        }
    }

    public final void W(ddb ddbVar, boolean z) {
        ddb ddbVar2;
        boolean z2;
        if (ddbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? ddbVar.O0 : ddbVar.N0;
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
        gl.m0 = true;
        view.draw(canvas);
        gl.m0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        rjc textureView = this.Y0.getTextureView();
        if (ddbVar.K && !ddbVar.u && textureView != null) {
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
        File file2 = ddbVar.Q0;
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
                zd4.g(e, true);
            }
        }
        File file3 = ddbVar.P0;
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
                zd4.g(e2, true);
            }
        }
        zfb zfbVar = this.w1;
        if (zfbVar != null && zfbVar.H0 != null) {
            canvas.save();
            canvas.scale(f, f);
            zfb zfbVar2 = this.w1;
            zfbVar2.y0 = true;
            h18 h18Var = zfbVar2.H0;
            h18Var.a = true;
            h18Var.draw(canvas);
            zfb zfbVar3 = this.w1;
            zfbVar3.H0.a = false;
            zfbVar3.y0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = ddb.w(this.c, "jpg");
        if (z) {
            ddbVar2 = ddbVar;
            z2 = z;
            Utilities.g.c(new ge7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) ddbVar2, (byte) 22));
        } else {
            ddbVar2 = ddbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                zd4.g(e3, true);
            }
        }
        if (!z2) {
            ddbVar2.N0 = w;
        }
        ddbVar2.b1 = createScaledBitmap;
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
        vx n;
        ?? r17;
        int i;
        zeb zebVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (zebVar != null) {
            zebVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        jx0 jx0Var = jx0.E;
        if (z) {
            mr3 mr3Var = this.f1;
            mr3Var.getClass();
            mr3Var.c(ue6.N0("VideoConvertFail"));
            jx0Var.a();
            zq8 zq8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, zq8Var, null);
            return;
        }
        lgb lgbVar = this.d1;
        if (lgbVar != null && lgbVar.o()) {
            jx0Var.a();
            hn hnVar = lgbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            gl.B3(i3, hnVar, null);
            lgbVar.e();
            return;
        }
        ddb ddbVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((ddbVar == null || (!ddbVar.g && ddbVar.J0 == 0)) && (n = fg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = fg7.s1(i4).l5();
        d73 d73Var = this.a;
        boolean z2 = true;
        if (lgbVar != null && !this.L1.D0) {
            CharSequence text = lgbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((xrb[]) spannable.getSpans(0, text.length(), xrb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new p31(this.n, d73Var).Q(R.raw.voip_invite, 36, gl.O2(ue6.M0(2131744222, null), etb.Xc, 0, new pfb(this, (byte) 2), d73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    gl.B3(i5, lgbVar, null);
                    return;
                }
            }
        }
        ddb ddbVar2 = this.L1;
        if (ddbVar2.g || ddbVar2.J0 != 0) {
            ddbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            ddbVar2.v0 = fg7.s1(i4).j1(this.O);
        }
        kgb kgbVar = this.Y0;
        kgbVar.x(3, true);
        zeb zebVar2 = new zeb(this.b, this.L1.I0, d73Var);
        zebVar2.M0(this.L1.E0);
        zebVar2.L0(this.L1.v0);
        zebVar2.v1 = this.N;
        zebVar2.K1 = new gfb(this, (byte) 15);
        zebVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        zebVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        zebVar2.G0(false);
        CharSequence text2 = lgbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (odc odcVar : (odc[]) ((Spanned) text2).getSpans(0, text2.length(), odc.class)) {
                if (odcVar != null) {
                    try {
                        TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(Long.parseLong(odcVar.getURL())));
                        if (X1 != null && !rgc.D(X1) && rgc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(rgc.p(X1));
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
                        TLObject c2 = fg7.s1(i4).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !rgc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !rgc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = fg7.s1(i8).c2(charSequence2);
                r17 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!rgc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!rgc.B(user2)) {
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
        zebVar2.I1 = arrayList2;
        zebVar2.M1 = new gfb(this, (byte) 16);
        zebVar2.N1 = new gfb(this, (byte) 17);
        zebVar2.J1 = new lfb(this, (byte) 11);
        this.r0 = zebVar2;
        ddb ddbVar3 = this.L1;
        if (ddbVar3.K) {
            if (kgbVar != null && !ddbVar3.f0 && this.g0 != 2) {
                ddbVar3.e0 = kgbVar.getCurrentPosition();
                gfb gfbVar = new gfb(this, (byte) 18);
                jf9 jf9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = kgbVar;
                viewArr[r17] = jf9Var;
                viewArr[2] = view;
                kgbVar.g(gfbVar, viewArr);
            }
            zeb zebVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            efb efbVar = new efb(this, (byte) 28);
            if (bitmap != null) {
                zebVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            zebVar3.R1 = bitmapDrawable;
            zebVar3.S1 = efbVar;
            vr1 vr1Var = zebVar3.h1;
            if (vr1Var != null) {
                for (View view2 : vr1Var.getViewPages()) {
                    if (view2 instanceof ueb) {
                        ueb uebVar = (ueb) view2;
                        uebVar.h(false);
                        uebVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new ofb(this, b));
        this.r0.show();
    }

    public final void Y(qgb qgbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (qgbVar != null) {
            this.G = qgbVar;
            this.K = qgbVar.a;
            rectF.set(qgbVar.c);
            this.H = qgbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, or7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.x2 || z) {
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    co2 co2Var = new co2(new ColorDrawable(-14540254), mutate);
                    int M = gl.M(64.0f);
                    int M2 = gl.M(64.0f);
                    co2Var.e = M;
                    co2Var.f = M2;
                    this.B0.setCameraThumb(co2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = etb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, etb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747022, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(ue6.M0(2131747014, null), new lfb(this, (byte) 5));
                        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
                        hdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, or7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new efb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = nw4.a().c;
        qfb qfbVar = this.A2;
        if (!arrayList.contains(qfbVar)) {
            arrayList.add(qfbVar);
        }
        int i = this.c;
        or7.f(i).a(this, or7.B5);
        or7.f(i).a(this, or7.c3);
    }

    public final void b0(Runnable runnable) {
        agb agbVar = this.C0;
        if (agbVar == null || agbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new qxa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        ngb ngbVar = this.r;
        float f = ngbVar.a;
        float f2 = ngbVar.b;
        ngbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new vy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(q53.h);
        this.k2.addListener(new xfb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new yfb(this, (byte) 1)).setListener(new pw((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        cs3 cs3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            fw4 fw4Var = this.N0;
            byte b = 0;
            if (fw4Var == null) {
                if (z) {
                    s(false);
                }
                fw4Var = this.N0;
                if (fw4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (fw4Var.V) {
                this.r2 = new hfb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            uua uuaVar = this.p2;
            if (uuaVar != null) {
                uuaVar.d();
                this.p2 = null;
            }
            fw4 fw4Var2 = this.N0;
            if (fw4Var2 == null) {
                if (z) {
                    s(false);
                }
                fw4Var2 = this.N0;
                if (fw4Var2 == null) {
                    return;
                }
            }
            fw4Var2.L = false;
            if (z && (cs3Var = this.O0) != null) {
                cs3Var.a(false);
            }
            ngb ngbVar = this.r;
            if (ngbVar != null) {
                ngbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ugb ugbVar = this.n;
            float height = z ? 0.0f : (ugbVar.getHeight() - this.N0.h()) + (gl.n * 2.5f);
            ugbVar.getHeight();
            fw4 fw4Var3 = this.N0;
            fw4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                uua uuaVar2 = new uua(fw4Var3, uua.p, height);
                this.p2 = uuaVar2;
                uuaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new a32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new mfb(this, b));
                this.o2.addListener(new xfb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(q53.h);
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
            zd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vx n;
        if (i == or7.B5) {
            ma9 ma9Var = this.P0;
            if (ma9Var == null || this.W1) {
                return;
            }
            ma9Var.h();
            return;
        }
        if (i == or7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = fg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    ddb ddbVar = this.L1;
                    if (ddbVar == null || ddbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                ebb O1 = fg7.s1(i3).O1();
                int A = A();
                vx n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        ddb ddbVar2 = this.L1;
                        if (ddbVar2 != null) {
                            if (!ddbVar2.g) {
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
        ngb ngbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            ngbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        or7.e().k(or7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new mfb(this, b));
        this.F.addListener(new mm4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(q53.h);
        } else if (f > 0.0f || ngbVar.a < gl.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new da4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(q53.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(q53.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        tyb tybVar = this.F0;
        tybVar.clearAnimation();
        agb agbVar = this.C0;
        if ((agbVar != null && agbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(tybVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                tybVar.setContentDescription(ue6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            tybVar.setContentDescription(ue6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                tybVar.setContentDescription(ue6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            tybVar.setContentDescription(ue6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (tybVar.n != i) {
            tybVar.n = i;
            ValueAnimator valueAnimator = tybVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                tybVar.r = null;
            }
            tybVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(tybVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        hm2 hm2Var;
        if (z) {
            kj5 kj5Var = this.m1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = this.n1;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
            kj5 kj5Var3 = this.l1;
            if (kj5Var3 != null) {
                kj5Var3.f(true);
            }
            kj5 kj5Var4 = this.X0;
            if (kj5Var4 != null) {
                kj5Var4.f(true);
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
        if (z && (hm2Var = this.J0) != null && hm2Var.e) {
            hm2Var.a(false, z2);
        }
        m0(z2);
        sfb sfbVar = this.R0;
        gj5 gj5Var = this.V0;
        gj5 gj5Var2 = this.U0;
        if (!z2) {
            gj5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            gj5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f));
            gj5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            gj5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f));
            sfbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            sfbVar.setTranslationY((z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gj5Var2, (Property<gj5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(gj5Var2, (Property<gj5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(sfbVar, (Property<sfb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(sfbVar, (Property<sfb, Float>) property2, (z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(q53.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        t69 t69Var = this.g1;
        if (t69Var == null) {
            t69 t69Var2 = new t69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = t69Var2;
            t69Var2.G *= 1.5f;
            t69Var = t69Var2;
        }
        this.h1.setAnimation(t69Var);
        t69 t69Var3 = this.g1;
        if (!z2) {
            t69Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (t69Var3.b0 > 20) {
                t69Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = t69Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        t69Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        ddb ddbVar;
        Runnable runnable2;
        kgb kgbVar;
        md8 md8Var = this.C1;
        if (md8Var == null || (ddbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ddbVar.j |= md8Var.a();
        ddb ddbVar2 = this.L1;
        md8 md8Var2 = this.C1;
        File file = ddbVar2.Z0;
        if (file != null) {
            file.delete();
            ddbVar2.Z0 = null;
        }
        tr6 savedFilterState = md8Var2.getSavedFilterState();
        ddbVar2.a1 = savedFilterState;
        if (ddbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = md8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = ddbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, ddbVar2.k0 / 2.0f, ddbVar2.l0 / 2.0f);
                    matrix.postRotate(-ddbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    ddbVar2.n0.preScale(ddbVar2.k0 / createBitmap.getWidth(), ddbVar2.l0 / createBitmap.getHeight());
                    ddbVar2.k0 = createBitmap.getWidth();
                    ddbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = ddbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        ddbVar2.Z0.delete();
                    }
                    String k = ddb.k(ddbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    ddbVar2.Z0 = ddb.w(ddbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(ddbVar2.Z0));
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new we7((Object) ddbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            ddb ddbVar3 = this.L1;
            if (ddbVar3.K || (kgbVar = this.Y0) == null) {
                return;
            }
            kgbVar.set(ddbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new to(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        igb igbVar = this.i0;
        if (igbVar.getMeasuredWidth() <= 0 || igbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, igbVar.getMeasuredWidth() / 2.0f, igbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(igbVar.getMeasuredWidth() / igbVar.getMeasuredHeight(), igbVar.getMeasuredHeight() / igbVar.getMeasuredWidth(), igbVar.getMeasuredWidth() / 2.0f, igbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / igbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / igbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(igbVar.getMeasuredWidth() / this.L1.i0, igbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(vx vxVar, boolean z) {
        if (this.B2) {
            return;
        }
        cgb cgbVar = new cgb(vxVar.b(), this.c, null, this.b, new bgb(this, (byte) 0));
        cgbVar.O1 = A();
        cgbVar.setOnDismissListener(new ax1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        cgbVar.show();
    }

    public final void i() {
        da8 da8Var;
        if (this.K) {
            igb igbVar = this.i0;
            float left = igbVar.getLeft();
            float top = igbVar.getTop();
            float measuredWidth = igbVar.getMeasuredWidth();
            float measuredHeight = igbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            ngb ngbVar = this.r;
            rectF.offset(ngbVar.getX(), ngbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            igbVar.setAlpha(this.J);
            igbVar.setTranslationX((rectF3.left - igbVar.getLeft()) - ngbVar.getX());
            igbVar.setTranslationY((rectF3.top - igbVar.getTop()) - ngbVar.getY());
            qgb qgbVar = this.G;
            if (qgbVar != null && (da8Var = qgbVar.f) != null) {
                da8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            igbVar.setScaleX(rectF3.width() / igbVar.getMeasuredWidth());
            igbVar.setScaleY(rectF3.height() / igbVar.getMeasuredHeight());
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
            zlc zlcVar = this.K0;
            if (z2) {
                zlcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(q53.h).withEndAction(new hfb(this, z, (byte) 2)).start();
                return;
            }
            zlcVar.clearAnimation();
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
        ddb ddbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (ddbVar = this.L1) == null) {
            return;
        }
        ddbVar.f();
        this.L1.j |= this.w1.r0();
        ddb ddbVar2 = this.L1;
        ArrayList arrayList = ddbVar2.T0;
        if (arrayList == null) {
            ddbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        zfb zfbVar = this.w1;
        ddb ddbVar3 = this.L1;
        zfbVar.q0(ddbVar3.T0, false, false, false, false, ddbVar3);
        ddb ddbVar4 = this.L1;
        if (!ddbVar4.K) {
            ddbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        ddb ddbVar5 = this.L1;
        boolean z = ddbVar5.K;
        boolean D = ddbVar5.D();
        this.L1.T0 = new ArrayList();
        zfb zfbVar2 = this.w1;
        ddb ddbVar6 = this.L1;
        Bitmap q0 = zfbVar2.q0(ddbVar6.T0, true, false, false, !z, ddbVar6);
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
        ddb ddbVar7 = this.L1;
        ddbVar7.P0 = null;
        ddbVar7.R0 = null;
        ddbVar7.Q0 = null;
        int i = this.c;
        ud4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        ddb ddbVar8 = this.L1;
        ddbVar7.P0 = ud4.L(hq5.V(q0, compressFormat, ddbVar8.i0, ddbVar8.j0, 87), null, true, true);
        if (q0 != null && !q0.isRecycled()) {
            q0.recycle();
        }
        ddb ddbVar9 = this.L1;
        if (ddbVar9.u) {
            File file4 = ddbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                ddbVar9 = this.L1;
                ddbVar9.Y0 = null;
            }
            long j = ddbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = ddbVar9.x0;
                if (drawable == null) {
                    drawable = er8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = ddb.w(i, "webp");
                    ddb ddbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(ddbVar10.i0, ddbVar10.j0, Bitmap.Config.ARGB_8888);
                    ddb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            zd4.g(e2, true);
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
        ddb ddbVar11 = this.L1;
        if (ddbVar11.u) {
            File file5 = ddbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                ddbVar11 = this.L1;
                ddbVar11.X0 = null;
            }
            if (ddbVar11.u && ddbVar11.K) {
                int i2 = ddbVar11.k0;
                int i3 = ddbVar11.l0;
                j77 p0 = this.w1.p0();
                if (p0 != null) {
                    c77 c77Var = p0.t0;
                    if (c77Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((c77Var.getChildAt(0) instanceof yc2) && (photoImage = ((yc2) c77Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = gl.P;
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
                                        this.L1.X0 = ddb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        zd4.g(e4, true);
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
            zfb zfbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            ddb ddbVar12 = this.L1;
            int i8 = ddbVar12.i0;
            Bitmap q02 = zfbVar3.q0(arrayList2, false, true, false, false, ddbVar12);
            ddb ddbVar13 = this.L1;
            ud4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            ddb ddbVar14 = this.L1;
            ddbVar13.R0 = ud4.L(hq5.V(q02, compressFormat2, ddbVar14.i0, ddbVar14.j0, 87), null, true, true);
            if (q02 != null && !q02.isRecycled()) {
                q02.recycle();
            }
        }
        if (this.w1.E0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            ddb ddbVar15 = this.L1;
            ud4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            ddb ddbVar16 = this.L1;
            ddbVar15.Q0 = ud4.L(hq5.V(blurBitmap, compressFormat3, ddbVar16.i0, ddbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        k9d k9dVar = this.W0;
        if (k9dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            pfb pfbVar = new pfb(this, (byte) 0);
            this.f2 = pfbVar;
            gl.e3(pfbVar, 2000L);
            return;
        }
        if (k9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            k9dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                k9dVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(k9dVar, (Property<k9d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new d6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                pfb pfbVar2 = new pfb(this, (byte) 1);
                this.f2 = pfbVar2;
                gl.e3(pfbVar2, 2000L);
            }
        }
    }

    public final void k() {
        ddb ddbVar;
        if (this.w1 == null || (ddbVar = this.L1) == null || !ddbVar.u) {
            return;
        }
        File file = ddbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            ddbVar = this.L1;
            ddbVar.W0 = null;
        }
        ddbVar.W0 = ddb.w(this.c, "webp");
        zfb zfbVar = this.w1;
        ddb ddbVar2 = this.L1;
        Bitmap q0 = zfbVar.q0(ddbVar2.T0, false, false, true, this.P1 != 1, ddbVar2);
        try {
            try {
                q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (q0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                zd4.g(e3, true);
            }
            this.L1.W0 = null;
            if (q0 == null || q0.isRecycled()) {
                return;
            }
        }
        q0.recycle();
    }

    public final void k0() {
        zeb zebVar = this.r0;
        if (zebVar != null) {
            zebVar.dismiss();
            this.r0 = null;
        }
        zeb zebVar2 = new zeb(this.b, 86400, this.a);
        zebVar2.K0();
        zebVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? fg7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        zebVar2.L0(inputPeer);
        zebVar2.v1 = this.N;
        zebVar2.K1 = new gfb(this, (byte) 19);
        zebVar2.z0(false);
        zebVar2.I0(1);
        zebVar2.G0(false);
        zebVar2.M1 = new gfb(this, (byte) 20);
        zebVar2.J1 = new lfb(this, (byte) 12);
        this.r0 = zebVar2;
        zebVar2.show();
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
        ggb ggbVar;
        float f2;
        int i2;
        hgb hgbVar;
        int i3;
        float f3;
        ddb ddbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ed8 ed8Var;
        cd8 cd8Var;
        ImageView imageView2;
        int i6;
        ddb ddbVar2;
        zfb zfbVar;
        zfb zfbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        lgb lgbVar = this.d1;
        if (i != -1 && lgbVar != null && lgbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        era eraVar = this.q0;
        pxb pxbVar = this.a1;
        mr3 mr3Var = this.f1;
        nm4 nm4Var = this.o0;
        m81 m81Var = this.k1;
        w69 w69Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                nm4Var.setVisibility(0);
                lgbVar.setVisibility(0);
                zfb zfbVar3 = this.w1;
                if (zfbVar3 != null) {
                    zfbVar3.C0(null, true);
                }
                mr3Var.setVisibility(0);
                ddb ddbVar3 = this.L1;
                if (ddbVar3 == null || !ddbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                eraVar.setVisibility(0);
                if (this.P1 == 1) {
                    w69Var.setVisibility(0);
                    m81Var.setVisibility(0);
                } else {
                    ddb ddbVar4 = this.L1;
                    if (ddbVar4 != null && !TextUtils.isEmpty(ddbVar4.y)) {
                        w69Var.setVisibility(8);
                        m81Var.setVisibility(0);
                    }
                }
                pxbVar.setVisibility(0);
            }
            if (i == 0 && (zfbVar2 = this.w1) != null) {
                zfbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (zfbVar = this.w1) != null) {
                zfbVar.T0.setLayerType(2, null);
            }
            zfb zfbVar4 = this.w1;
            if (zfbVar4 != null) {
                zfbVar4.E1.b(i != 0);
            }
            lgbVar.M.b(i != -1);
            h31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            kd8 kd8Var = this.D1;
            if (kd8Var != null) {
                kd8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            ugb ugbVar = this.n;
            kgb kgbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    ggb ggbVar2 = new ggb(this, activity, kgbVar);
                    this.s1 = ggbVar2;
                    ugbVar.addView(ggbVar2.d);
                    ugbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                ddb ddbVar5 = this.L1;
                if (ddbVar5 != null) {
                    this.s1.setEntry(ddbVar5);
                }
            } else if (i7 == 3) {
                kgbVar.a();
                ggb ggbVar3 = this.s1;
                if (ggbVar3 != null) {
                    ggbVar3.a.setCropEditorDrawing(ggbVar3);
                    ggbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    hgb hgbVar2 = new hgb(this, activity, kgbVar);
                    this.t1 = hgbVar2;
                    ugbVar.addView(hgbVar2.e);
                    ugbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                kgbVar.a();
                hgb hgbVar3 = this.t1;
                if (hgbVar3 != null) {
                    hgbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        md8 md8Var = this.C1;
        boolean z4 = md8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            md8 md8Var2 = this.C1;
            this.w2 = md8Var2;
            FrameLayout toolsView = md8Var2 != null ? md8Var2.getToolsView() : null;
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
            if (i7 == 1 && md8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(md8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, gl.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(nm4Var, (Property<nm4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -gl.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, gl.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -gl.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(nm4Var, (Property<nm4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -gl.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, gl.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -gl.M(32.0f)));
                }
                ggbVar = this.s1;
                if (ggbVar == null) {
                    z43 z43Var = ggbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var, (Property<z43, Float>) property5, 0.0f, 1.0f));
                        z43 z43Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var2, (Property<z43, Float>) property6, gl.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, gl.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new mfb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(z43Var, (Property<z43, Float>) property7, 1.0f, 0.0f));
                            z43 z43Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(z43Var3, (Property<z43, Float>) property8, f, gl.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, gl.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new mfb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                hgbVar = this.t1;
                if (hgbVar != null) {
                    z43 z43Var4 = hgbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var4, (Property<z43, Float>) property9, fArr));
                        z43 z43Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = gl.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var5, (Property<z43, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = gl.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new mfb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var4, (Property<z43, Float>) property11, fArr6));
                        z43 z43Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = gl.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var6, (Property<z43, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = gl.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new mfb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((ddbVar = this.L1) == null || TextUtils.isEmpty(ddbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (ddbVar2 = this.L1) != null && ddbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property13, fArr12));
                        igb igbVar = this.i0;
                        if (i == i4) {
                            igbVar.setPivotY(igbVar.getMeasuredHeight() * 0.2f);
                            i5 = gl.M(164.0f);
                        } else if (i == 0) {
                            igbVar.setPivotY(igbVar.getMeasuredHeight() * 0.6f);
                            i5 = gl.M(40.0f);
                        } else if (i == 2) {
                            igbVar.setPivotY(f);
                            i5 = pxbVar.getContentHeight() + gl.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (igbVar.getHeight() - ((int) igbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(igbVar, (Property<igb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(igbVar, (Property<igb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(igbVar, (Property<igb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ed8Var = this.G1;
                        if (ed8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ed8Var, (Property<ed8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        cd8Var = this.F1;
                        if (cd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(cd8Var, (Property<cd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        idb idbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(idbVar, (Property<idb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(idbVar, (Property<idb, Float>) property14, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + lgbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - gl.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new yfb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (pxbVar != null) {
                            ddb ddbVar6 = this.L1;
                            boolean z5 = (ddbVar6 == null || !ddbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (pxbVar.k0 != z5 || !z2) {
                                pxbVar.k0 = z5;
                                if (!z2) {
                                    pxbVar.j0.f(z5, true);
                                }
                                pxbVar.invalidate();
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
                        this.s2.setInterpolator(q53.h);
                        this.s2.addListener(new xw0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((ddbVar = this.L1) == null || TextUtils.isEmpty(ddbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property13, fArr122));
                igb igbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(igbVar2, (Property<igb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(igbVar2, (Property<igb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ed8Var = this.G1;
                if (ed8Var != null) {
                }
                cd8Var = this.F1;
                if (cd8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                idb idbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(idbVar2, (Property<idb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(idbVar2, (Property<idb, Float>) property142, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + lgbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - gl.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (pxbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ggbVar = this.s1;
        if (ggbVar == null) {
        }
        hgbVar = this.t1;
        if (hgbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((ddbVar = this.L1) == null || TextUtils.isEmpty(ddbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property132, fArr1222));
        igb igbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(igbVar22, (Property<igb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(igbVar22, (Property<igb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ed8Var = this.G1;
        if (ed8Var != null) {
        }
        cd8Var = this.F1;
        if (cd8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        idb idbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(idbVar22, (Property<idb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(idbVar22, (Property<idb, Float>) property1422, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + lgbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - gl.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (pxbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        g56 g56Var = this.E;
        if (g56Var != null) {
            g56Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        agb agbVar;
        byte b = this.g0;
        hm2 hm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !hm2Var.e && !H(), z);
        jgb jgbVar = this.B0;
        boolean i = jgbVar.i();
        im2 im2Var = this.H0;
        im2Var.setSelected(i);
        c0(this.o0, hm2Var == null || !hm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || hm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (agbVar = this.C0) == null || !agbVar.a || hm2Var.e || jgbVar.i()) ? false : true, z);
        c0(im2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || hm2Var.e) ? false : true, z);
        c0(this.I0, hm2Var.e, z);
        this.P0.e(z, jgbVar.i() ? jgbVar.getFilledProgress() : 0.0f);
        boolean z3 = hm2Var.e;
        kj5 kj5Var = this.o1;
        if (z3) {
            kj5Var.w();
        } else {
            kj5Var.f(true);
        }
        f(this.b2, z);
        gl.Q3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        gl.Q3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = fg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = fg7.e1().getFloat("frontflash_warmth", 0.9f);
            pm4 pm4Var = this.s;
            pm4Var.o = f;
            pm4Var.n = pm4.f(f);
            pm4Var.g();
            pm4Var.p = fg7.e1().getFloat("frontflash_intensity", 1.0f);
            pm4Var.i();
        }
    }

    public final void n0() {
        tyb tybVar = this.I0;
        tybVar.setTranslationX(-0.0f);
        float alpha = (tybVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        uyb uybVar = this.G0;
        uybVar.setTranslationX(-alpha);
        float alpha2 = (uybVar.getAlpha() * gl.M(46.0f)) + alpha;
        im2 im2Var = this.H0;
        im2Var.setTranslationX(-alpha2);
        float alpha3 = (im2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        tyb tybVar2 = this.F0;
        tybVar2.setTranslationX(-alpha3);
        float alpha4 = (tybVar2.getAlpha() * gl.M(46.0f)) + alpha3;
        nm4 nm4Var = this.o0;
        nm4Var.setTranslationX(0.0f);
        gw gwVar = this.J0.a;
        gwVar.setPadding((int) ((nm4Var.getAlpha() * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) (alpha4 + gl.M(8.0f)), 0);
        gwVar.invalidate();
    }

    public final void o() {
        agb agbVar = this.C0;
        if (agbVar == null || agbVar.getTextureView() == null) {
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
                f += gl.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        t69 t69Var = this.i1;
        if (t69Var != null) {
            int[] iArr = t69Var.e;
            ddb ddbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (ddbVar == null || !ddbVar.y0) ? 0 : iArr[0] - 1;
                t69Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (ddbVar != null && ddbVar.y0) {
                i = iArr[0];
            }
            t69Var.K(i);
            t69 t69Var2 = this.i1;
            if (t69Var2 != null) {
                t69Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            zeb zebVar = this.r0;
            if (zebVar != null) {
                zebVar.dismiss();
                this.r0 = null;
            }
            ddb ddbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (ddbVar != null && !ddbVar.h) {
                if ((this.w && ddbVar.g) || ddbVar.b != 0) {
                    ddbVar.j = false;
                }
                ddbVar.i(false);
            }
            this.L1 = null;
            shc shcVar = this.S;
            kgb kgbVar = this.Y0;
            if (shcVar == null || kgbVar == null) {
                if (kgbVar != null && !z) {
                    kgbVar.set(null);
                }
                e(0.0f, z, new efb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                nw4.a().c(this.A2);
                int i = this.c;
                or7.f(i).n(this, or7.B5);
                or7.f(i).n(this, or7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            rkc rkcVar = kgbVar.E;
            if (rkcVar != null) {
                rkcVar.f0();
                kgbVar.E.l0();
                kgbVar.E = null;
            }
            rkc rkcVar2 = kgbVar.y;
            if (rkcVar2 != null) {
                j = rkcVar2.S();
                kgbVar.y.f0();
                kgbVar.y.l0();
                kgbVar.y = null;
            }
            rkc rkcVar3 = kgbVar.e;
            if (rkcVar3 != null) {
                j = rkcVar3.S();
                kgbVar.e.f0();
                kgbVar.e.l0();
                kgbVar.e = null;
            }
            shcVar.a(Long.valueOf(j), new hfb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        efb efbVar = new efb(this, (byte) 3);
        zfb zfbVar = this.w1;
        ddb ddbVar = this.L1;
        if (zfbVar == null || ddbVar == null) {
            efbVar.run();
            return;
        }
        ddbVar.f();
        boolean r0 = zfbVar.r0();
        boolean z = zfbVar.E0.getPainting().E;
        Utilities.g.c(new xaa(this, zfbVar, ddbVar.i0, ddbVar.j0, ddbVar, z, r0, efbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new agb(this, activity, fg7.e1().getBoolean("stories_camera", false));
        ma9 ma9Var = this.P0;
        if (ma9Var != null) {
            ma9Var.h0 = 0.0f;
            ma9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new lfb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : gl.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (fg7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            fg7.e1().edit().putInt("storyhint2", fg7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!it3.g0(this.C0.getContext()) || !fg7.e1().getBoolean("dualcam", it3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && fg7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        uc1 uc1Var = this.D0;
        if (uc1Var == null) {
            uc1Var = new uc1(activity, new gfb(this, (byte) 4));
            this.D0 = uc1Var;
        }
        uc1Var.a(this.C0);
        xy9 xy9Var = this.E0;
        if (xy9Var != null) {
            jgb jgbVar = this.B0;
            Object blurRenderNode = jgbVar.getBlurRenderNode();
            xy9Var.G = jgbVar;
            xy9Var.H = blurRenderNode;
            xy9Var.invalidate();
        }
    }

    public final boolean q0() {
        agb agbVar;
        if ((!this.Q1 && !this.R1) || (agbVar = this.C0) == null || !agbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        ddb ddbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (ddbVar = this.L1) == null) {
            return;
        }
        boolean z = ddbVar.K;
        byte b = 1;
        kgb kgbVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (ddbVar.Z0 == null) {
                q = kgbVar.getPhotoBitmap();
            } else {
                lfb lfbVar = new lfb(this, (byte) 4);
                Point point = gl.q;
                q = ddb.q(lfbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            rjc textureView = kgbVar.getTextureView();
            int orientation = kgbVar.getOrientation();
            ddb ddbVar2 = this.L1;
            md8 md8Var = new md8(this.b, textureView, bitmap, null, orientation, ddbVar2 != null ? ddbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = md8Var;
            this.r.addView(md8Var);
            kd8 kd8Var = this.D1;
            if (kd8Var != null) {
                kd8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            kgbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            cd8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            igb igbVar = this.i0;
            if (blurControl != null) {
                igbVar.addView(blurControl);
            }
            ed8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                igbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new ffb(this, b));
            this.C1.getCancelTextView().setOnClickListener(new ffb(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(gl.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        fw4 fw4Var = this.N0;
        jgb jgbVar = this.B0;
        if (fw4Var != null) {
            boolean z2 = jgbVar != null && jgbVar.i();
            fw4 fw4Var2 = this.N0;
            if (z2 == fw4Var2.Q) {
                return;
            } else {
                fw4Var = fw4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (fw4Var != null) {
            v();
        }
        fw4 fw4Var3 = new fw4(this, this.c, this.b, this.a, this.n2, z, !z, jgbVar != null && jgbVar.i());
        this.N0 = fw4Var3;
        fw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(jgbVar.i());
        this.N0.setMaxCount(Math.min(10, dm2.b() - jgbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new efb(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new rp2(this, z, b));
        this.N0.setOnSelectMultipleListener(new pk6(this, b));
        z76 z76Var = this.m2;
        if (z76Var != null) {
            lr0 lr0Var = this.N0.e;
            lr0Var.B = z76Var;
            lr0Var.k0();
        }
        this.n.addView(this.N0, vxe.e(-1, -1, or7.D1));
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
        ddb ddbVar;
        kgb kgbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        jf9 renderView;
        igb igbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        kgb kgbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = kgbVar2.getPaintSize();
        ddb ddbVar2 = this.L1;
        Bitmap decodeFile = (ddbVar2 == null || !(ddbVar2.c || ddbVar2.g || this.I1 != null) || (file2 = ddbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        ddb ddbVar3 = this.L1;
        boolean z6 = false;
        if (ddbVar3 == null || (!(ddbVar3.c || ddbVar3.g || this.I1 != null) || (file = ddbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                igb igbVar2 = this.i0;
                int measuredWidth = igbVar2.getMeasuredWidth();
                int measuredHeight = igbVar2.getMeasuredHeight();
                ddbVar = this.L1;
                if (ddbVar != null || ddbVar.M) {
                    kgbVar = kgbVar2;
                    z2 = false;
                } else {
                    kgbVar = kgbVar2;
                    z2 = true;
                }
                File file3 = ddbVar != null ? null : ddbVar.L;
                if (ddbVar == null && ddbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (ddbVar != null || ddbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = kgbVar.getOrientation();
                ddb ddbVar4 = this.L1;
                ArrayList arrayList = ddbVar4 != null ? ddbVar4.T0 : null;
                jr6 jr6Var = new jr6();
                y00 y00Var = this.t0;
                kgb kgbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                zfb zfbVar = new zfb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, ddbVar4, measuredWidth, measuredHeight, jr6Var, this.s0, this.a, y00Var, kgbVar3);
                this.w1 = zfbVar;
                ddb ddbVar5 = this.L1;
                zfbVar.setHasAudio(ddbVar5 == null && ddbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    igbVar = igbVar2;
                    igbVar.addView(this.x1);
                } else {
                    igbVar = igbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    igbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    igbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    igbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    igbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new efb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new efb(this, (byte) 14));
                zfb zfbVar2 = this.w1;
                zfbVar2.H0.setVisibility(0);
                zfbVar2.E0.setVisibility(0);
                zfbVar2.F0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        igb igbVar22 = this.i0;
        int measuredWidth2 = igbVar22.getMeasuredWidth();
        int measuredHeight2 = igbVar22.getMeasuredHeight();
        ddbVar = this.L1;
        if (ddbVar != null) {
        }
        kgbVar = kgbVar2;
        z2 = false;
        if (ddbVar != null) {
        }
        if (ddbVar == null) {
        }
        z3 = false;
        if (ddbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = kgbVar.getOrientation();
        ddb ddbVar42 = this.L1;
        ArrayList arrayList2 = ddbVar42 != null ? ddbVar42.T0 : null;
        jr6 jr6Var2 = new jr6();
        y00 y00Var2 = this.t0;
        kgb kgbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        zfb zfbVar3 = new zfb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, ddbVar42, measuredWidth2, measuredHeight2, jr6Var2, this.s0, this.a, y00Var2, kgbVar32);
        this.w1 = zfbVar3;
        ddb ddbVar52 = this.L1;
        zfbVar3.setHasAudio(ddbVar52 == null && ddbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new efb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new efb(this, (byte) 14));
        zfb zfbVar22 = this.w1;
        zfbVar22.H0.setVisibility(0);
        zfbVar22.E0.setVisibility(0);
        zfbVar22.F0.setVisibility(0);
    }

    public final void u(boolean z) {
        uc1 uc1Var = this.D0;
        if (uc1Var != null) {
            uc1Var.f = null;
            Utilities.e.a((e39) uc1Var.h);
            this.D0 = null;
            jgb jgbVar = this.B0;
            if (jgbVar != null) {
                jgbVar.c.b(null);
            }
        }
        xy9 xy9Var = this.E0;
        if (xy9Var != null) {
            xy9Var.G = null;
            xy9Var.H = null;
            xy9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new efb(this, (byte) 9));
                return;
            }
            b0(new efb(this, (byte) 10));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            jgb jgbVar2 = this.B0;
            if (jgbVar2 != null) {
                jgbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        fw4 fw4Var = this.N0;
        if (fw4Var == null) {
            return;
        }
        this.n.removeView(fw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        uua uuaVar = this.p2;
        if (uuaVar != null) {
            uuaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        md8 md8Var = this.C1;
        if (md8Var == null) {
            return;
        }
        md8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        igb igbVar = this.i0;
        if (textureView != null) {
            igbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        cd8 cd8Var = this.F1;
        if (cd8Var != null) {
            igbVar.removeView(cd8Var);
            this.F1 = null;
        }
        ed8 ed8Var = this.G1;
        if (ed8Var != null) {
            igbVar.removeView(ed8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        zfb zfbVar = this.w1;
        if (zfbVar != null) {
            zfbVar.H0.removeAllViews();
            zfb zfbVar2 = this.w1;
            tc1 tc1Var = zfbVar2.a2;
            if (tc1Var != null) {
                tc1Var.b.c();
                uc1 uc1Var = tc1Var.c;
                if (uc1Var != null) {
                    uc1Var.e();
                    tc1Var.c = null;
                }
            }
            zfbVar2.E0.h();
            zfbVar2.H0.setVisibility(8);
            zfbVar2.G0.setVisibility(8);
            zfbVar2.u0.postRunnable(new wj6((byte) 12));
            b18 b18Var = zfbVar2.e2;
            if (b18Var != null) {
                b18Var.dismiss();
            }
            vn2 vn2Var = zfbVar2.J1;
            if (vn2Var != null) {
                vn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            jf9 jf9Var = this.x1;
            igb igbVar = this.i0;
            if (jf9Var != null) {
                igbVar.removeView(jf9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                igbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                igbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                igbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                igbVar.removeView(view4);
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
