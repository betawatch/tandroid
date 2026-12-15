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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zlb implements qv7 {
    public static zlb H2;
    public mn2 A0;
    public View A1;
    public final ukb A2;
    public final nlb B0;
    public View B1;
    public boolean B2;
    public elb C0;
    public uh8 C1;
    public boolean C2;
    public ud1 D0;
    public final sh8 D1;
    public boolean D2;
    public final w86 E;
    public final d3a E0;
    public TextureView E1;
    public jlb E2;
    public ValueAnimator F;
    public final z3c F0;
    public kh8 F1;
    public float F2;
    public ulb G;
    public final a4c G0;
    public mh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final z3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final frc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public iib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public ky4 N0;
    public long N1;
    public long O;
    public vt3 O0;
    public boolean O1;
    public boolean P;
    public final ye9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final wkb R0;
    public boolean R1;
    public zmc S;
    public final no4 S0;
    public boolean S1;
    public int T;
    public final no4 T0;
    public boolean T1;
    public int U;
    public final tm5 U0;
    public float U1;
    public int V;
    public final tm5 V0;
    public int V1;
    public boolean W;
    public final ued W0;
    public boolean W1;
    public boolean X;
    public final xm5 X0;
    public boolean X1;
    public boolean Y;
    public final olb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final w2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final wqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final hv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final plb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final vkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ft3 f1;
    public Runnable f2;
    public byte g0;
    public gb9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final jb9 h1;
    public veb h2;
    public final mlb i0;
    public gb9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final xm5 l1;
    public boolean l2;
    public final nib m0;
    public final xm5 m1;
    public pb6 m2;
    public final ylb n;
    public final FrameLayout n0;
    public final xm5 n1;
    public lu6 n2;
    public final no4 o0;
    public final xm5 o1;
    public ValueAnimator o2;
    public final jba p0;
    public final iv8 p1;
    public pza p2;
    public final yva q0;
    public final vfc q1;
    public Boolean q2;
    public final rlb r;
    public dkb r0;
    public kd1 r1;
    public kkb r2;
    public final po4 s;
    public final cn0 s0;
    public klb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public llb t1;
    public boolean t2;
    public final sz8 u0;
    public final w2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public dlb w1;
    public vlb w2;
    public long x;
    public String x0;
    public rj9 x1;
    public boolean x2;
    public qlb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public ikb y2;
    public bkb z0;
    public View z1;
    public f33 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [ukb] */
    public zlb(Activity activity, int i) {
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
        this.z0 = new bkb();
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
        zkb zkbVar = new zkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new ry4() { // from class: ukb
            @Override // ry4
            public final void a(oy4 oy4Var, int[] iArr) {
                ye9 ye9Var = zlb.this.P0;
                if (ye9Var != null) {
                    ye9Var.h();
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
        ylb ylbVar = new ylb(this, activity);
        this.n = ylbVar;
        byte b = 7;
        okb okbVar = new okb(this, b);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(ylbVar, okbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        po4 po4Var = new po4(activity, windowManager, this.n, layoutParams);
        this.s = po4Var;
        po4Var.a(new hlb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ylb ylbVar2 = this.n;
        rlb rlbVar = new rlb(this, activity);
        this.r = rlbVar;
        ylbVar2.addView(rlbVar);
        rlb rlbVar2 = this.r;
        mlb mlbVar = new mlb(this, activity);
        this.i0 = mlbVar;
        rlbVar2.addView(mlbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new v10();
        rlb rlbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        rlbVar3.addView(frameLayout);
        rlb rlbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        rlbVar4.addView(frameLayout2);
        rlb rlbVar5 = this.r;
        nib nibVar = new nib((byte) 1, activity, this);
        this.m0 = nibVar;
        rlbVar5.addView(nibVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        rlb rlbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        rlbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        nlb nlbVar = new nlb(this, activity, this.s0, this.r, s83Var);
        this.B0 = nlbVar;
        ylb ylbVar3 = this.n;
        Objects.requireNonNull(ylbVar3);
        byte b2 = 21;
        nlbVar.setCancelGestures(new g8b(ylbVar3, b2));
        this.B0.setResetState(new ikb(this, b2));
        this.i0.addView(this.B0, l3f.e(-1, -1, uv7.D1));
        this.B0.setOnClickListener(new qkb(this, (byte) 13));
        mlb mlbVar2 = this.i0;
        boolean z = this.K;
        mlbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        mlb mlbVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = lsc.a;
        mlbVar3.setOutlineProvider(new jsc(0, M));
        this.i0.setClipToOutline(true);
        ikb ikbVar = new ikb(this, (byte) 22);
        sh8 sh8Var = new sh8(activity);
        sh8Var.a = new TextPaint(1);
        sh8Var.b = new TextPaint(1);
        f73 f73Var = f73.h;
        sh8Var.s = new gn(sh8Var, 0L, 350L, f73Var);
        sh8Var.J = new j28(sh8Var, b2);
        sh8Var.y = ikbVar;
        this.D1 = sh8Var;
        olb olbVar = new olb(this, activity, this.s0, this.t0);
        this.Y0 = olbVar;
        olbVar.setCollageView(this.B0);
        olb olbVar2 = this.Y0;
        byte b3 = 23;
        olbVar2.w = new ikb(this, b3);
        olbVar2.setOnTapListener(new ikb(this, (byte) 24));
        this.Y0.setVisibility(8);
        olb olbVar3 = this.Y0;
        olbVar3.O = new ikb(this, (byte) 25);
        this.i0.addView(olbVar3, l3f.e(-1, -1, uv7.D1));
        this.i0.addView(this.D1, l3f.e(-1, -1, uv7.D1));
        ylb ylbVar4 = this.n;
        byte b4 = 13;
        byte b5 = 8;
        plb plbVar = new plb(this, activity, ylbVar4, ylbVar4, this.r, s83Var, this.s0);
        this.d1 = plbVar;
        plbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new mja(b2));
        e41.a(this.m0, new dz(this, b3));
        this.d1.setOnHeightUpdate(new jkb(this, (byte) 14));
        byte b6 = 5;
        this.d1.setOnPeriodUpdate(new jkb(this, b6));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new jkb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new jkb(this, b));
        sz8 sz8Var = new sz8(b4, activity, this);
        this.u0 = sz8Var;
        this.r.addView(sz8Var);
        w2c w2cVar = new w2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = w2cVar;
        w2cVar.setOnTimelineClick(new ikb(this, (byte) 17));
        this.a1.setOnHeightChange(new ikb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, l3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        wqc wqcVar = new wqc(activity);
        this.b1 = wqcVar;
        wqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, l3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, l3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, l3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        w2c w2cVar2 = new w2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = w2cVar2;
        w2cVar2.Y0 = true;
        w2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, l3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        vkb vkbVar = new vkb(this, activity, s83Var, this.s0);
        this.e1 = vkbVar;
        vkbVar.setVisibility(8);
        this.m0.addView(this.e1, l3f.e(-1, -2, 85));
        no4 no4Var = new no4(activity);
        this.o0 = no4Var;
        no4Var.setContentDescription(ki6.M0(2131754874, null));
        no4 no4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        no4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        no4 no4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        no4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(gyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new qkb(this, (byte) 2));
        this.j0.addView(this.o0, l3f.e(56, 56, 51));
        this.s.a(this.o0);
        jba jbaVar = new jba(activity, i);
        this.p0 = jbaVar;
        jbaVar.a(false, false);
        this.p0.setOnClickListener(new ny8(this, activity, (byte) 29));
        this.j0.addView(this.p0, l3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        yva yvaVar = new yva(activity);
        this.q0 = yvaVar;
        yvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(ki6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, l3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, l3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        jkb jkbVar = new jkb(this, b5);
        ylb ylbVar5 = this.n;
        ft3 ft3Var = new ft3(activity);
        ft3Var.x = true;
        ft3Var.y = true;
        ft3Var.h = jkbVar;
        ft3Var.a = i;
        ft3Var.b = ylbVar5;
        ft3Var.setScaleType(scaleType);
        ft3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ft3Var.setBackground(gyb.c0(553648127, 1, -1));
        ft3Var.setVisibility(8);
        ft3Var.setAlpha(0.0f);
        ft3Var.setOnClickListener(new vh3(ft3Var, b6));
        ft3Var.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        ft3Var.d();
        this.f1 = ft3Var;
        xm5 xm5Var = new xm5(activity, 1);
        xm5Var.o(1.0f, -71.0f);
        xm5Var.d = 2000L;
        xm5Var.V = false;
        xm5Var.I.r(true, false);
        this.l1 = xm5Var;
        xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        jb9 jb9Var = new jb9(activity);
        this.h1 = jb9Var;
        jb9Var.setScaleType(scaleType);
        jb9 jb9Var2 = this.h1;
        iib iibVar = this.L1;
        jb9Var2.setImageResource((iibVar == null || !iibVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(gyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new qkb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(gyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new qkb(this, (byte) 4));
        this.k0.addView(this.k1, l3f.r(46, 56, 53));
        this.k0.addView(this.h1, l3f.r(46, 56, 53));
        this.k0.addView(this.f1, l3f.e(46, 56, 53));
        z3c z3cVar = new z3c(activity);
        this.F0 = z3cVar;
        z3cVar.setBackground(gyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new qkb(this, b6));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, l3f.e(56, 56, 53));
        a4c a4cVar = new a4c(activity);
        this.G0 = a4cVar;
        a4cVar.setContentDescription(ki6.M0(2131754882, null));
        this.G0.setOnClickListener(new qkb(this, (byte) 6));
        boolean g0 = bv3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, l3f.e(56, 56, 53));
        rn2 rn2Var = new rn2(activity);
        this.H0 = rn2Var;
        rn2Var.setContentDescription(ki6.M0(2131754891, null));
        this.H0.setBackground(gyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new qkb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, l3f.e(56, 56, 53));
        z3c z3cVar2 = new z3c(activity);
        this.I0 = z3cVar2;
        z3cVar2.setContentDescription(ki6.M0(2131754890, null));
        this.I0.setBackground(gyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new qkb(this, b5));
        this.s.a(this.I0);
        this.j0.addView(this.I0, l3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new jkb(this, (byte) 9));
        this.j0.addView(this.J0, l3f.e(-1, 56, 53));
        xm5 xm5Var2 = new xm5(activity, 1);
        xm5Var2.o(1.0f, -20.0f);
        xm5Var2.d = 5000L;
        xm5Var2.j(true);
        xm5Var2.u(ki6.M0(2131744273, null));
        xm5Var2.r0 = new jxa((byte) 6);
        this.m1 = xm5Var2;
        xm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        xm5 xm5Var3 = new xm5(activity, 2);
        xm5Var3.o(0.0f, 28.0f);
        xm5Var3.d = 5000L;
        xm5Var3.q(true);
        this.n1 = xm5Var3;
        this.j0.addView(xm5Var3, l3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        xm5 xm5Var4 = new xm5(activity, 1);
        xm5Var4.o(1.0f, -20.0f);
        xm5Var4.d = 5000L;
        xm5Var4.u(ki6.M0(2131744261, null));
        this.o1 = xm5Var4;
        xm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        frc frcVar = new frc(activity);
        Paint paint = new Paint(1);
        frcVar.a = paint;
        Paint paint2 = new Paint(1);
        frcVar.b = paint2;
        frcVar.e = new gn(frcVar, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        frcVar.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(frcVar);
        ioVar.b = 1;
        frcVar.a(0L, false);
        this.K0 = frcVar;
        i0(false, false);
        this.j0.addView(this.K0, l3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        ye9 ye9Var = new ye9(activity);
        this.P0 = ye9Var;
        ye9Var.setDelegate(zkbVar);
        ye9 ye9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        ye9Var2.o0 = -1.0f;
        ye9Var2.p0 = z2;
        ye9Var2.invalidate();
        this.l0.addView(this.P0, l3f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ki6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, l3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new qkb(this, (byte) 9));
        xm5 xm5Var5 = new xm5(activity, 3);
        xm5Var5.q(true);
        xm5Var5.u(ki6.M0(2131744271, null));
        xm5Var5.h = bm.M(320.0f);
        xm5Var5.d = 5000L;
        xm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = xm5Var5;
        this.l0.addView(xm5Var5, l3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ued uedVar = new ued(activity);
        this.W0 = uedVar;
        uedVar.N = false;
        uedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, l3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new okb(this, (byte) 8));
        ued uedVar2 = this.W0;
        this.U1 = 0.0f;
        uedVar2.b(false, 0.0f);
        d3a d3aVar = new d3a(activity, i, new ikb(this, (byte) 20));
        this.E0 = d3aVar;
        d3aVar.c = new jkb(this, (byte) 10);
        this.l0.addView(d3aVar, l3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        wkb wkbVar = new wkb(this, activity);
        this.R0 = wkbVar;
        wkbVar.setOnSwitchModeListener(new jkb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new jkb(this, (byte) 12));
        this.n0.addView(this.R0, l3f.e(-1, 48, 55));
        this.s.a(this.R0);
        no4 no4Var4 = new no4(activity);
        this.S0 = no4Var4;
        no4Var4.setContentDescription(ki6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(gyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, l3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new qkb(this, (byte) 10));
        no4 no4Var5 = new no4(activity);
        this.T0 = no4Var5;
        no4Var5.setContentDescription(ki6.M0(2131748508, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(gyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, l3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new qkb(this, (byte) 11));
        tm5 tm5Var = new tm5(activity);
        this.U0 = tm5Var;
        this.n0.addView(tm5Var, l3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        tm5 tm5Var2 = new tm5(activity);
        this.V0 = tm5Var2;
        tm5Var2.a.t(ki6.M0(2131744260, null), false, true);
        tm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, l3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ki6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new qkb(this, (byte) 12));
        this.n0.addView(this.v1, l3f.d(-1, 48.0f, uv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        hv8 hv8Var = new hv8(activity);
        hv8Var.b = new ArrayList();
        hv8Var.e = true;
        hv8Var.h = true;
        View view = new View(activity);
        hv8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        hv8Var.addView(view, l3f.e(-1, -1, uv7.D1));
        hv8Var.a(0, R.drawable.media_draw, ki6.M0(2131754809, null));
        hv8Var.a(2, R.drawable.msg_photo_sticker, ki6.M0(2131754751, null));
        hv8Var.a(1, R.drawable.msg_photo_text2, ki6.M0(2131754802, null));
        hv8Var.a(3, R.drawable.media_crop, ki6.M0(2131751658, null));
        hv8Var.a(4, R.drawable.msg_photo_settings, ki6.M0(2131754806, null));
        String M0 = ki6.M0(2131745274, null);
        hv8Var.d = M0;
        hv8Var.e = true;
        gv8 gv8Var = new gv8(hv8Var, activity, M0, true);
        hv8Var.c = gv8Var;
        gv8Var.setContentDescription(ki6.M0(2131745274, null));
        hv8Var.addView(hv8Var.c, l3f.c(-2.0f, -2));
        hv8Var.e();
        this.c1 = hv8Var;
        hv8Var.setVisibility(8);
        this.c1.setOnClickListener(new jkb(this, (byte) 13));
        this.n0.addView(this.c1, l3f.e(-1, 52, 23));
        vfc vfcVar = new vfc(activity);
        this.q1 = vfcVar;
        vfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, l3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        iv8 iv8Var = new iv8(activity, i, s83Var);
        this.p1 = iv8Var;
        this.i0.addView(iv8Var, l3f.e(-1, -1, uv7.D1));
        m0(false);
    }

    public static zlb D(Activity activity, int i) {
        zlb zlbVar = H2;
        if (zlbVar != null && (zlbVar.b != activity || zlbVar.c != i)) {
            zlbVar.p(false);
            zlbVar = null;
            H2 = null;
        }
        if (zlbVar != null) {
            return zlbVar;
        }
        zlb zlbVar2 = new zlb(activity, i);
        H2 = zlbVar2;
        return zlbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new ilb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        zlb zlbVar = H2;
        if (zlbVar != null) {
            zlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        iib iibVar = this.L1;
        if (iibVar != null) {
            return iibVar.r();
        }
        return 1;
    }

    public final String B() {
        elb elbVar = this.C0;
        if (elbVar == null || elbVar.getCameraSession() == null) {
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
            this.l0.addView(vt3Var, l3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        elb elbVar = this.C0;
        if (elbVar == null || elbVar.getCameraSession() == null) {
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
            gb9 gb9Var = new gb9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = gb9Var;
            gb9Var.h = true;
            iib iibVar = this.L1;
            if (iibVar == null || !iibVar.y0) {
                gb9Var.L(0);
                this.i1.I(0);
            } else {
                gb9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int u0 = gyb.u0(gyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(gyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new qkb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, l3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        dlb dlbVar = this.w1;
        if (dlbVar == null) {
            return;
        }
        this.w2 = null;
        dlbVar.getTopLayout().setAlpha(0.0f);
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
        ky4 ky4Var;
        if (this.X || (ky4Var = this.N0) == null) {
            return false;
        }
        return ky4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        iib iibVar;
        iib iibVar2;
        o61 o61Var;
        yva yvaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        iib iibVar3;
        iib iibVar4;
        iib iibVar5;
        iib iibVar6;
        elb elbVar;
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
        hv8 hv8Var = this.c1;
        if (hv8Var != null) {
            hv8Var.b(i == 1, z);
        }
        qn2 qn2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !qn2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || qn2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        nlb nlbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (elbVar = this.C0) == null || !elbVar.a || qn2Var.e || nlbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || qn2Var.e) ? false : true, z);
        m0(z);
        ft3 ft3Var = this.f1;
        n91 n91Var = this.k1;
        jb9 jb9Var = this.h1;
        w2c w2cVar = this.u1;
        w2c w2cVar2 = this.a1;
        o61 o61Var2 = this.v1;
        yva yvaVar2 = this.q0;
        plb plbVar = this.d1;
        tm5 tm5Var = this.V0;
        tm5 tm5Var2 = this.U0;
        d3a d3aVar = this.E0;
        olb olbVar = this.Y0;
        nib nibVar = this.m0;
        wkb wkbVar = this.R0;
        ye9 ye9Var = this.P0;
        if (!z) {
            elb elbVar2 = this.C0;
            if (elbVar2 != null) {
                elbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            olbVar.setAlpha(((i != 1 || nlbVar.i()) && i != 2) ? 0.0f : 1.0f);
            nlbVar.setAlpha((i == 0 || (i == 1 && nlbVar.i())) ? 1.0f : 0.0f);
            ye9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            ye9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            d3aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            wkbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            wkbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            tm5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            tm5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            nibVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            nibVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            plbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            jb9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            n91Var.setAlpha((i != 1 || (this.P1 != 1 && ((iibVar2 = this.L1) == null || TextUtils.isEmpty(iibVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ft3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (iibVar = this.L1) != null && iibVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            w2cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            w2cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            yvaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        elb elbVar3 = this.C0;
        if (elbVar3 != null) {
            o61Var = o61Var2;
            yvaVar = yvaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(elbVar3, (Property<elb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o61Var = o61Var2;
            yvaVar = yvaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || nlbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(olbVar, (Property<olb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && nlbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nlbVar, (Property<nlb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ye9Var, (Property<ye9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(ye9Var, (Property<ye9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(d3aVar, (Property<d3a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(wkbVar, (Property<wkb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(wkbVar, (Property<wkb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(tm5Var2, (Property<tm5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(tm5Var, (Property<tm5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(nibVar, (Property<nib, Float>) property, ((i == 1 && ((iibVar6 = this.L1) == null || iibVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((iibVar5 = this.L1) == null || iibVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(nibVar, (Property<nib, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(plbVar, (Property<plb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(yvaVar, (Property<yva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(w2cVar2, (Property<w2c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(w2cVar, (Property<w2c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((iibVar4 = this.L1) == null || TextUtils.isEmpty(iibVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (iibVar3 = this.L1) != null && iibVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<ued, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new alb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(f73.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nibVar, (Property<nib, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(plbVar, (Property<plb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(yvaVar, (Property<yva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(w2cVar2, (Property<w2c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(w2cVar, (Property<w2c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((iibVar4 = this.L1) == null || TextUtils.isEmpty(iibVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<ued, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new alb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(f73.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        veb vebVar = this.h2;
        if (vebVar != null) {
            bm.r(vebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new veb((Object) this, (Object) runnable, (byte) 27);
        olb olbVar = this.Y0;
        olbVar.setAlpha(0.0f);
        olbVar.setVisibility(0);
        olbVar.n(this.L1, this.h2, j);
        olbVar.q(this.L1, false);
        bm.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        iib iibVar;
        iib iibVar2;
        iib iibVar3;
        dlb dlbVar;
        iib iibVar4;
        dlb dlbVar2;
        dlb dlbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            plb plbVar = this.d1;
            if (plbVar != null && plbVar.O1) {
                plbVar.N1 = false;
                plbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                ye9 ye9Var = this.P0;
                if (ye9Var.s0) {
                    ye9Var.s0 = false;
                    ye9Var.w0 = SystemClock.elapsedRealtime();
                    ye9Var.v0 = true;
                    ((zkb) ye9Var.a).e(false);
                    ye9Var.K.c(false);
                    ye9Var.L.c(false);
                    ye9Var.M.c(false);
                    ye9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !plbVar.p()) {
                vkb vkbVar = this.e1;
                if (vkbVar.N) {
                    vkbVar.d(false, true);
                    return false;
                }
                ky4 ky4Var = this.N0;
                if (ky4Var != null) {
                    t7 t7Var = ky4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (ky4Var.w.c()) {
                        bm.w1(searchField);
                        return false;
                    }
                    ky4Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (dlbVar3 = this.w1) == null || !dlbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    nlb nlbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = nlbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((vn2) obj).n != null) {
                                nlbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((iibVar2 = this.L1) == null || (!iibVar2.n && !iibVar2.u)) && !this.v0)) {
                        if (iibVar2 != null && iibVar2.g && ((dlbVar2 = this.w1) == null || !dlbVar2.l0())) {
                            iib iibVar5 = this.L1;
                            if (!iibVar5.j) {
                            }
                        }
                        dlb dlbVar4 = this.w1;
                        if (dlbVar4 == null || !dlbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !nlbVar.i() && (((dlbVar = this.w1) == null || !dlbVar.l0()) && ((iibVar4 = this.L1) == null || iibVar4.Z0 == null))) || !this.c1.h) && (((iibVar3 = this.L1) == null || !iibVar3.g || (!iibVar3.n && !iibVar3.u)) && !this.v0 && (iibVar3 == null || !iibVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            s83 s83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, this.b);
                            String M0 = ki6.M0(2131751364, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = ki6.M0(2131746920, null);
                            iib iibVar6 = this.L1;
                            if (iibVar6 != null && !iibVar6.g && !iibVar6.o) {
                                alertDialog$Builder.h(ki6.M0(iibVar6.c ? 2131744210 : 2131744042, null), new okb(this, (byte) 9));
                            }
                            iib iibVar7 = this.L1;
                            alertDialog$Builder.j(ki6.M0((iibVar7 == null || !iibVar7.c || iibVar7.g) ? 2131751365 : 2131744243, null), new okb(this, (byte) 10));
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = gyb.k7;
                                izb.X((TextView) d, i2, s83Var);
                                zv9 V = gyb.V(hp2.o(gyb.u0(i2, s83Var), 51), 6, 6);
                                ezb g = izb.g(i2, 51);
                                d.setBackground(V);
                                izb.j(d, V, null, g, s83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (iibVar = this.L1) == null || iibVar.b0) {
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
        ye9 ye9Var = this.P0;
        if (i == 0) {
            u(false);
            ye9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        plb plbVar = this.d1;
        nib nibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            nibVar.setVisibility(i2 == 1 ? 0 : 8);
            plbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        wqc wqcVar = this.b1;
        olb olbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            nibVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            olbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            vfc vfcVar = this.q1;
            vfcVar.setAlpha(0.0f);
            vfcVar.setVisibility(8);
            wqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        sh8 sh8Var = this.D1;
        if (i2 == 1) {
            iib iibVar = this.L1;
            if (iibVar == null || !iibVar.n) {
                t();
                G();
            }
            if (sh8Var != null) {
                sh8Var.setAllowTouch(false);
            }
            olbVar.x(2, false);
            olbVar.x(3, false);
            olbVar.x(4, false);
            olbVar.x(5, false);
            olbVar.x(7, false);
            iib iibVar2 = this.L1;
            j = 0;
            wqcVar.setVisibility((iibVar2 == null || iibVar2.h0 < 30000) ? 8 : 0);
            nibVar.setAlpha(1.0f);
            nibVar.setTranslationY(0.0f);
            iib iibVar3 = this.L1;
            plbVar.setVisibility((iibVar3 == null || iibVar3.J0 == 0) ? 0 : 8);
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
            ye9Var.h();
        }
        this.W1 = false;
        if (sh8Var != null) {
            sh8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (plbVar != null) {
            plbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            sy6.d0(i4).D(0);
            sy6.d0(i4).Y0(false, true, false, 0);
            sy6.d0(i4).Y0(false, true, false, 2);
            egb O1 = oj7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            oj7.s1(i4).O1().T();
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
        nlb nlbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        iib iibVar;
        boolean z;
        String str2;
        w2c w2cVar;
        vkb vkbVar;
        v06 v06Var;
        boolean z2;
        sh8 sh8Var;
        xm5 xm5Var;
        dlb dlbVar;
        xm5 xm5Var2;
        iib iibVar2;
        long j;
        iib iibVar3;
        File file;
        r2c r2cVar;
        jb9 jb9Var;
        CharSequence charSequence2;
        boolean z3;
        iib iibVar4;
        uy n;
        iib iibVar5;
        xoc textureView;
        iib iibVar6;
        nlb nlbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            ye9 ye9Var = this.P0;
            ye9Var.setVisibility(0);
            if (ye9Var != null) {
                ye9Var.g(false);
            }
            this.R0.setVisibility(0);
            ued uedVar = this.W0;
            uedVar.setVisibility(0);
            uedVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            iib iibVar7 = this.L1;
            if (iibVar7 != null) {
                iibVar7.i(false);
                this.L1 = null;
            }
            if (nlbVar2 != null) {
                nlbVar2.b();
                ye9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new ikb(this, (byte) 11));
            vt3 vt3Var = this.O0;
            if (vt3Var != null) {
                vt3Var.setVisibility(8);
            }
            this.X0.f(true);
            xm5 xm5Var3 = this.m1;
            if (xm5Var3 != null) {
                xm5Var3.f(true);
            }
        }
        w2c w2cVar2 = this.a1;
        nib nibVar = this.m0;
        jb9 jb9Var2 = this.h1;
        hv8 hv8Var = this.c1;
        olb olbVar = this.Y0;
        plb plbVar = this.d1;
        yva yvaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            iib iibVar8 = i2 == 1 ? this.L1 : null;
            ft3 ft3Var = this.f1;
            ft3Var.setEntry(iibVar8);
            int i5 = this.P1;
            nlbVar = nlbVar2;
            n91 n91Var = this.k1;
            if (i5 == 1) {
                jb9Var2.setVisibility(0);
                iib iibVar9 = this.L1;
                f0(iibVar9 != null && iibVar9.Y, false);
                n91Var.setVisibility(0);
                olbVar.x(-9982, false);
                ((jo8) n91Var.c).a(olbVar.j(), false);
                yvaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                iib iibVar10 = this.L1;
                if (iibVar10 == null || TextUtils.isEmpty(iibVar10.y)) {
                    r8 = 0;
                    yvaVar.setRightPadding(bm.M(48.0f));
                } else {
                    jb9Var2.setVisibility(8);
                    r8 = 0;
                    n91Var.setVisibility(0);
                    ((jo8) n91Var.c).a(true, false);
                    yvaVar.setRightPadding(bm.M(48.0f));
                }
            }
            ft3Var.setVisibility(r8);
            iib iibVar11 = this.L1;
            if (iibVar11 == null || !iibVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            hv8Var.setVisibility(r8);
            olbVar.setVisibility(r8);
            iib iibVar12 = this.L1;
            plbVar.setVisibility(((iibVar12 == null || iibVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            iib iibVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((iibVar13 == null || iibVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            nibVar.setVisibility(0);
            nibVar.clearFocus();
            iib iibVar14 = this.L1;
            plbVar.A(iibVar14 == null ? 86400 : iibVar14.I0, false);
            plbVar.setPeriodVisible(!oj7.s1(i4).N3() && ((iibVar = this.L1) == null || !iibVar.g));
            iib iibVar15 = this.L1;
            plbVar.setHasRoundVideo((iibVar15 == null || iibVar15.o0 == null) ? false : true);
            if (plbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                iib iibVar16 = this.L1;
                if (iibVar16 == null || !iibVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    plbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = iibVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = wlc.r(oj7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        iib iibVar17 = this.L1;
                        append = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append((CharSequence) r);
                        iibVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = oj7.s1(i4).M0(Long.valueOf(-si3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        iib iibVar18 = this.L1;
                        append = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append(charSequence3);
                        iibVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ki6.M0(2131744295, null));
                        i3 = i4;
                        spannableString.setSpan(new x97((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    plbVar.v(append, str);
                }
            }
            iib iibVar19 = this.L1;
            boolean z4 = (iibVar19 != null && iibVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = w2cVar2.k0;
            w2cVar2.k0 = z4;
            w2cVar2.j0.f(z4, true);
            w2cVar2.invalidate();
        } else {
            nlbVar = nlbVar2;
            i3 = i4;
            charSequence = "";
        }
        o61 o61Var = this.v1;
        w2c w2cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            yvaVar.setVisibility(0);
            w2cVar3.setVisibility(0);
            iib iibVar20 = this.L1;
            if (iibVar20 == null || !iibVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                yvaVar.l(ki6.M0(2131745997, null), false);
            }
            nibVar.setVisibility(0);
            o61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            yvaVar.l(ki6.M0(2131745997, str2), z);
        }
        vkb vkbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            iib iibVar21 = this.L1;
            boolean z6 = (iibVar21 == null || iibVar21.J0 == 0) ? false : true;
            boolean z7 = iibVar21 != null && iibVar21.g;
            String M02 = ki6.M0(z7 ? 2131751313 : z6 ? 2131743362 : 2131747896, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, hv8Var.d) && z8 == hv8Var.e) {
                jb9Var = jb9Var2;
            } else {
                hv8Var.removeView(hv8Var.c);
                jb9Var = jb9Var2;
                Context context = hv8Var.getContext();
                hv8Var.d = M02;
                hv8Var.e = z8;
                gv8 gv8Var = new gv8(hv8Var, context, M02, z8);
                hv8Var.c = gv8Var;
                gv8Var.setContentDescription(M02);
                hv8Var.addView(hv8Var.c, l3f.c(-2.0f, -2));
                hv8Var.e();
            }
            w2cVar3.setVisibility(8);
            o61Var.setVisibility(8);
            if (!this.i2) {
                iib iibVar22 = this.L1;
                if (iibVar22 == null || !iibVar22.u) {
                    olbVar.set(iibVar22);
                } else {
                    olbVar.l(iibVar22);
                }
            }
            this.i2 = false;
            plbVar.f.getEditText().setOnPremiumMenuLockClickListener(oj7.s1(i3).m5() ? null : new ikb(this, (byte) 12));
            vkbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                vkbVar2.d(false, false);
                vkbVar2.c = arrayList;
                vkbVar2.d = arrayList2;
                vkbVar2.e = arrayList3;
                vkbVar2.x = new xub(Integer.toString(arrayList.size()), 20.0f, bm.q1("fonts/num.otf"));
                vkbVar2.L = new xub(ki6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                vkbVar2.b.h3.O(false);
                vkbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            w2cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((iibVar6 = this.L1) != null && (iibVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                iib iibVar23 = this.L1;
                if (iibVar23 == null || !(iibVar23.c || iibVar23.g || this.v0)) {
                    plbVar.W = true;
                    charSequence2 = charSequence;
                    plbVar.f.setText(charSequence2);
                    iib iibVar24 = this.L1;
                    hv8Var.d(4, iibVar24 != null || ((!iibVar24.u || iibVar24.K) && !iibVar24.v()));
                    boolean z10 = o21.a;
                    hv8Var.d(3, false);
                    if (!this.O1 && !plbVar.o()) {
                        egb O1 = oj7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((iibVar5 = this.L1) != null && (iibVar5.g || iibVar5.J0 != 0))) {
                            z3 = true;
                            hv8Var.setShareEnabled(z3);
                            iib iibVar25 = this.L1;
                            jb9Var.setImageResource((iibVar25 == null && iibVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            olbVar.setVisibility(0);
                            w2cVar2.setVisibility(0);
                            yvaVar.setVisibility(0);
                            yvaVar.setTranslationX(0.0f);
                            iibVar4 = this.L1;
                            if (iibVar4 != null) {
                                if (iibVar4.J0 != 0) {
                                    yvaVar.l(charSequence2, false);
                                } else if (iibVar4.g) {
                                    v06Var = null;
                                    yvaVar.l(ki6.M0(2131745996, null), false);
                                    w2cVar = w2cVar3;
                                    vkbVar = vkbVar2;
                                } else if (iibVar4.u) {
                                    yvaVar.l(ki6.M0(2131745994, null), false);
                                } else {
                                    if (iibVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        pd0 pd0Var = new pd0(32.0f, i7, yvaVar);
                                        yvaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(pd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = oj7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            pd0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) wlc.r(X1));
                                            w2cVar = w2cVar3;
                                            vkbVar = vkbVar2;
                                        } else {
                                            w2cVar = w2cVar3;
                                            vkbVar = vkbVar2;
                                            TLRPC.Chat M03 = oj7.s1(i7).M0(Long.valueOf(-si3.n(this.L1.q)));
                                            pd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        yvaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        v06Var = null;
                                        if (i == z2) {
                                            v06 v06Var2 = plbVar.V0;
                                            if (v06Var2 != null) {
                                                v06Var2.v();
                                                plbVar.V0 = v06Var;
                                            }
                                            this.l1.f(z2);
                                            vkb vkbVar3 = vkbVar;
                                            if (vkbVar3.N) {
                                                vkbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (iibVar2 = this.L1) != null) {
                                            j = iibVar2.e0;
                                            if (j < 0) {
                                                iibVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = olbVar.getDuration() >= 100 ? this.L1.h0 : olbVar.getDuration();
                                            iibVar3 = this.L1;
                                            if (iibVar3.h0 <= 0) {
                                                iibVar3.h0 = duration;
                                            }
                                            file = iibVar3.Z0;
                                            if (file == null) {
                                                file = iibVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            iib iibVar26 = this.L1;
                                            this.u1.o(false, absolutePath, iibVar26.h0, iibVar26.P);
                                            iib iibVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (iibVar27.Z * f);
                                            long j3 = (long) (iibVar27.a0 * f);
                                            w2cVar.a1 = j2;
                                            w2cVar.b1 = j3;
                                            r2cVar = w2cVar.h;
                                            if (r2cVar != null) {
                                                r2cVar.a(true);
                                            }
                                            i9b i9bVar = new i9b(this, (byte) 3);
                                            w2cVar.setDelegate(new u89((Object) i9bVar, (byte) 15));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            w2cVar.setVideoLeft(max);
                                            w2cVar.setVideoRight(0.04f + max);
                                            i9bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        sh8Var = this.D1;
                                        if (sh8Var != null) {
                                            sh8Var.setAllowTouch(false);
                                        }
                                        xm5Var = this.n1;
                                        if (xm5Var != null) {
                                            xm5Var.f(true);
                                        }
                                        e41.e();
                                        if (plbVar != null) {
                                            xc1 xc1Var = plbVar.f;
                                            xc1Var.l();
                                            xc1Var.m(true);
                                            plbVar.e0 = true;
                                        }
                                        if (olbVar != 0) {
                                            olbVar.x(8, i2 != 1);
                                        }
                                        dlbVar = this.w1;
                                        if (dlbVar != null) {
                                            dlbVar.setCoverPreview(i2 != 1);
                                        }
                                        xm5Var2 = this.o1;
                                        if (xm5Var2 != null) {
                                            xm5Var2.f(true);
                                        }
                                        nlbVar.setPreview(i2 != 1 && nlbVar.i());
                                    }
                                    z11 = false;
                                }
                                w2cVar = w2cVar3;
                                vkbVar = vkbVar2;
                                z2 = true;
                                v06Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = iibVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (olbVar.getDuration() >= 100) {
                                    }
                                    iibVar3 = this.L1;
                                    if (iibVar3.h0 <= 0) {
                                    }
                                    file = iibVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    iib iibVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, iibVar262.h0, iibVar262.P);
                                    iib iibVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (iibVar272.Z * f2);
                                    long j32 = (long) (iibVar272.a0 * f2);
                                    w2cVar.a1 = j22;
                                    w2cVar.b1 = j32;
                                    r2cVar = w2cVar.h;
                                    if (r2cVar != null) {
                                    }
                                    i9b i9bVar2 = new i9b(this, (byte) 3);
                                    w2cVar.setDelegate(new u89((Object) i9bVar2, (byte) 15));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    w2cVar.setVideoLeft(max2);
                                    w2cVar.setVideoRight(0.04f + max2);
                                    i9bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                sh8Var = this.D1;
                                if (sh8Var != null) {
                                }
                                xm5Var = this.n1;
                                if (xm5Var != null) {
                                }
                                e41.e();
                                if (plbVar != null) {
                                }
                                if (olbVar != 0) {
                                }
                                dlbVar = this.w1;
                                if (dlbVar != null) {
                                }
                                xm5Var2 = this.o1;
                                if (xm5Var2 != null) {
                                }
                                nlbVar.setPreview(i2 != 1 && nlbVar.i());
                            }
                            w2cVar = w2cVar3;
                            vkbVar = vkbVar2;
                            v06Var = null;
                            yvaVar.l(ki6.M0(2131745995, null), z11);
                        }
                    }
                    z3 = false;
                    hv8Var.setShareEnabled(z3);
                    iib iibVar252 = this.L1;
                    jb9Var.setImageResource((iibVar252 == null && iibVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    olbVar.setVisibility(0);
                    w2cVar2.setVisibility(0);
                    yvaVar.setVisibility(0);
                    yvaVar.setTranslationX(0.0f);
                    iibVar4 = this.L1;
                    if (iibVar4 != null) {
                    }
                    w2cVar = w2cVar3;
                    vkbVar = vkbVar2;
                    v06Var = null;
                    yvaVar.l(ki6.M0(2131745995, null), z112);
                } else {
                    if (iibVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    iib iibVar28 = this.L1;
                    if (iibVar28.K && iibVar28.a1 != null && (textureView = olbVar.getTextureView()) != null) {
                        textureView.setDelegate(new okb(this, (byte) 2));
                    }
                    plbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            iib iibVar242 = this.L1;
            hv8Var.d(4, iibVar242 != null || ((!iibVar242.u || iibVar242.K) && !iibVar242.v()));
            boolean z102 = o21.a;
            hv8Var.d(3, false);
            if (!this.O1) {
                egb O12 = oj7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                hv8Var.setShareEnabled(z3);
                iib iibVar2522 = this.L1;
                jb9Var.setImageResource((iibVar2522 == null && iibVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                olbVar.setVisibility(0);
                w2cVar2.setVisibility(0);
                yvaVar.setVisibility(0);
                yvaVar.setTranslationX(0.0f);
                iibVar4 = this.L1;
                if (iibVar4 != null) {
                }
                w2cVar = w2cVar3;
                vkbVar = vkbVar2;
                v06Var = null;
                yvaVar.l(ki6.M0(2131745995, null), z1122);
            }
            z3 = false;
            hv8Var.setShareEnabled(z3);
            iib iibVar25222 = this.L1;
            jb9Var.setImageResource((iibVar25222 == null && iibVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            olbVar.setVisibility(0);
            w2cVar2.setVisibility(0);
            yvaVar.setVisibility(0);
            yvaVar.setTranslationX(0.0f);
            iibVar4 = this.L1;
            if (iibVar4 != null) {
            }
            w2cVar = w2cVar3;
            vkbVar = vkbVar2;
            v06Var = null;
            yvaVar.l(ki6.M0(2131745995, null), z11222);
        } else {
            w2cVar = w2cVar3;
            vkbVar = vkbVar2;
            v06Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        sh8Var = this.D1;
        if (sh8Var != null) {
        }
        xm5Var = this.n1;
        if (xm5Var != null) {
        }
        e41.e();
        if (plbVar != null) {
        }
        if (olbVar != 0) {
        }
        dlbVar = this.w1;
        if (dlbVar != null) {
        }
        xm5Var2 = this.o1;
        if (xm5Var2 != null) {
        }
        nlbVar.setPreview(i2 != 1 && nlbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            mlb mlbVar = this.i0;
            mlbVar.setAlpha(1.0f);
            mlbVar.setTranslationX(0.0f);
            mlbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        ikb ikbVar = this.y2;
        if (ikbVar != null) {
            ikbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        iib iibVar = this.L1;
        if (iibVar != null) {
            if (iibVar.n) {
                t();
                G();
                r();
            } else if (iibVar.u) {
                if (iibVar.K) {
                    this.Y0.t(iibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        pj9 pj9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new ikb(this, (byte) 8);
            }
        }
        plb plbVar = this.d1;
        if (plbVar != null) {
            plbVar.f.v();
        }
        ye9 ye9Var = this.P0;
        if (ye9Var != null) {
            ye9Var.h();
        }
        byte b = 1;
        iv8 iv8Var = this.p1;
        if (iv8Var != null) {
            egb O1 = oj7.s1(iv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ilc.h(O1.a).n);
            iv8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            iv8Var.c.invalidate();
        }
        dlb dlbVar = this.w1;
        if (dlbVar != null && (pj9Var = dlbVar.p0.d) != null) {
            pj9Var.postRunnable(pj9Var.x);
        }
        olb olbVar = this.Y0;
        if (olbVar != null) {
            olbVar.x(0, false);
        }
        au3 au3Var = oj7.s1(this.c).O1().w;
        if (au3Var.c || au3Var.d) {
            return;
        }
        au3Var.d = true;
        wt3 wt3Var = new wt3(au3Var, b);
        cm7 a0 = cm7.a0(au3Var.a);
        a0.a.b(new sg7((Object) a0, z, (Object) wt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        dlb dlbVar;
        klb klbVar;
        llb llbVar;
        dlb dlbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (dlbVar2 = this.w1) != null) {
            dlbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (dlbVar = this.w1) != null) {
            dlbVar.E0.setLayerType(0, null);
        }
        sh8 sh8Var = this.D1;
        if (sh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            sh8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            klb klbVar2 = this.s1;
            if (klbVar2 != null) {
                klbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (klbVar = this.s1) != null) {
            klbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            klb klbVar3 = this.s1;
            klbVar3.y = null;
            d63 d63Var = klbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            klbVar3.d.setVisibility(8);
            klbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            llb llbVar2 = this.t1;
            if (llbVar2 != null) {
                llbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (llbVar = this.t1) == null) {
            return;
        }
        llbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        llb llbVar3 = this.t1;
        llbVar3.b = null;
        d63 d63Var2 = llbVar3.h;
        d63Var2.M = null;
        d63Var2.d = null;
        d63Var2.K = false;
        llbVar3.e.setVisibility(8);
        llbVar3.setVisibility(8);
    }

    public final void R(tlb tlbVar) {
        uy n;
        ylb ylbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (oj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ylbVar = this.n) != null && ylbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, ylbVar, layoutParams);
            windowManager.addView(ylbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = oj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (tlbVar != null) {
            this.G = tlbVar;
            this.K = tlbVar.a;
            rectF.set(tlbVar.c);
            this.H = tlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new ikb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(slb slbVar, iib iibVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (oj7.s1(i).x2()) {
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
        this.L1 = iibVar;
        this.P1 = iibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        iib iibVar2 = this.L1;
        if (iibVar2 != null) {
            this.d1.setText(iibVar2.C0);
        }
        K(new ikb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        v06 v06Var;
        byte b = 1;
        olb olbVar = this.Y0;
        if (olbVar != null) {
            olbVar.x(4, true);
        }
        plb plbVar = this.d1;
        if (plbVar != null && (v06Var = plbVar.V0) != null) {
            v06Var.v();
            plbVar.V0 = null;
        }
        ut8 ut8Var = new ut8((e) new flb(this, (byte) 1), 14, false);
        ut8Var.setOnDismissListener(new skb(this, b));
        ut8Var.show();
    }

    public final void U(slb slbVar, iib iibVar) {
        uy n;
        ylb ylbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (oj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ylbVar = this.n) != null && ylbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, ylbVar, layoutParams);
            windowManager.addView(ylbVar, layoutParams);
            g0();
        }
        this.L1 = iibVar;
        fkb.a(i, iibVar);
        iib iibVar2 = this.L1;
        int i2 = (iibVar2 == null || !iibVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = iibVar2 != null && iibVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = oj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        iib iibVar3 = this.L1;
        if (iibVar3 != null) {
            this.d1.setText(iibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new ikb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        rj9 rj9Var = this.x1;
        if (rj9Var != null) {
            rj9Var.bringToFront();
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
        vfc vfcVar = this.q1;
        if (vfcVar != null) {
            vfcVar.bringToFront();
        }
        sh8 sh8Var = this.D1;
        if (sh8Var != null) {
            sh8Var.bringToFront();
        }
        kh8 kh8Var = this.F1;
        if (kh8Var != null) {
            kh8Var.bringToFront();
        }
        mh8 mh8Var = this.G1;
        if (mh8Var != null) {
            mh8Var.bringToFront();
        }
        iv8 iv8Var = this.p1;
        if (iv8Var != null) {
            iv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(iib iibVar, boolean z) {
        iib iibVar2;
        boolean z2;
        if (iibVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? iibVar.O0 : iibVar.N0;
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
        xoc textureView = this.Y0.getTextureView();
        if (iibVar.K && !iibVar.u && textureView != null) {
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
        File file2 = iibVar.Q0;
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
        File file3 = iibVar.P0;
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
        dlb dlbVar = this.w1;
        if (dlbVar != null && dlbVar.s0 != null) {
            canvas.save();
            canvas.scale(f, f);
            dlb dlbVar2 = this.w1;
            dlbVar2.j0 = true;
            p58 p58Var = dlbVar2.s0;
            p58Var.a = true;
            p58Var.draw(canvas);
            dlb dlbVar3 = this.w1;
            dlbVar3.s0.a = false;
            dlbVar3.j0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = iib.w(this.c, "jpg");
        if (z) {
            iibVar2 = iibVar;
            z2 = z;
            Utilities.g.b(new lh7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) iibVar2, (byte) 22));
        } else {
            iibVar2 = iibVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                cg4.g(e3, true);
            }
        }
        if (!z2) {
            iibVar2.N0 = w;
        }
        iibVar2.b1 = createScaledBitmap;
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
        dkb dkbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (dkbVar != null) {
            dkbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            ft3 ft3Var = this.f1;
            ft3Var.getClass();
            ft3Var.c(ki6.N0("VideoConvertFail"));
            gy0Var.a();
            gv8 gv8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, gv8Var, null);
            return;
        }
        plb plbVar = this.d1;
        if (plbVar != null && plbVar.o()) {
            gy0Var.a();
            jo joVar = plbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            plbVar.e();
            return;
        }
        iib iibVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((iibVar == null || (!iibVar.g && iibVar.J0 == 0)) && (n = oj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = oj7.s1(i3).m5();
        s83 s83Var = this.a;
        boolean z2 = true;
        if (plbVar != null && !this.L1.D0) {
            CharSequence text = plbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((axb[]) spannable.getSpans(0, text.length(), axb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(ki6.M0(2131744138, null), gyb.Rc, 0, new tkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, plbVar, null);
                    return;
                }
            }
        }
        iib iibVar2 = this.L1;
        if (iibVar2.g || iibVar2.J0 != 0) {
            iibVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            iibVar2.v0 = oj7.s1(i3).j1(this.O);
        }
        olb olbVar = this.Y0;
        olbVar.x(3, true);
        dkb dkbVar2 = new dkb(this.b, this.L1.I0, s83Var);
        dkbVar2.M0(this.L1.E0);
        dkbVar2.L0(this.L1.v0);
        dkbVar2.v1 = this.N;
        dkbVar2.K1 = new jkb(this, (byte) 15);
        dkbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        dkbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        dkbVar2.G0(false);
        CharSequence text2 = plbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (ric ricVar : (ric[]) ((Spanned) text2).getSpans(0, text2.length(), ric.class)) {
                if (ricVar != null) {
                    try {
                        TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(Long.parseLong(ricVar.getURL())));
                        if (X1 != null && !wlc.D(X1) && wlc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(wlc.p(X1));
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
                        TLObject c2 = oj7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !wlc.D(user) && user.id != 777000 && !wlc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = oj7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!wlc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!wlc.B(user2)) {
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
        dkbVar2.I1 = arrayList2;
        dkbVar2.M1 = new jkb(this, (byte) 16);
        dkbVar2.N1 = new jkb(this, (byte) 17);
        dkbVar2.J1 = new okb(this, (byte) 11);
        this.r0 = dkbVar2;
        iib iibVar3 = this.L1;
        if (iibVar3.K) {
            if (olbVar != null && !iibVar3.f0 && this.g0 != 2) {
                iibVar3.e0 = olbVar.getCurrentPosition();
                jkb jkbVar = new jkb(this, (byte) 18);
                rj9 rj9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = olbVar;
                viewArr[r16] = rj9Var;
                viewArr[2] = view;
                olbVar.g(jkbVar, viewArr);
            }
            dkb dkbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            ikb ikbVar = new ikb(this, (byte) 27);
            if (bitmap != null) {
                dkbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            dkbVar3.R1 = bitmapDrawable;
            dkbVar3.S1 = ikbVar;
            rs1 rs1Var = dkbVar3.h1;
            if (rs1Var != null) {
                for (View view2 : rs1Var.getViewPages()) {
                    if (view2 instanceof xjb) {
                        xjb xjbVar = (xjb) view2;
                        xjbVar.h(false);
                        xjbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new skb(this, b));
        this.r0.show();
    }

    public final void Y(ulb ulbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ulbVar != null) {
            this.G = ulbVar;
            this.K = ulbVar.a;
            rectF.set(ulbVar.c);
            this.H = ulbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, uv7.w1);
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
                        int i = gyb.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, gyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(ki6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(ki6.M0(2131746942, null), new okb(this, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131751731, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, uv7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new ikb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = sy4.a().c;
        ukb ukbVar = this.A2;
        if (!arrayList.contains(ukbVar)) {
            arrayList.add(ukbVar);
        }
        int i = this.c;
        uv7.f(i).a(this, uv7.D5);
        uv7.f(i).a(this, uv7.e3);
    }

    public final void b0(Runnable runnable) {
        elb elbVar = this.C0;
        if (elbVar == null || elbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new mza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 27));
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
        rlb rlbVar = this.r;
        float f = rlbVar.a;
        float f2 = rlbVar.b;
        rlbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new blb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new clb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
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
            ky4 ky4Var = this.N0;
            byte b = 0;
            if (ky4Var == null) {
                if (z) {
                    s(false);
                }
                ky4Var = this.N0;
                if (ky4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (ky4Var.V) {
                this.r2 = new kkb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            pza pzaVar = this.p2;
            if (pzaVar != null) {
                pzaVar.d();
                this.p2 = null;
            }
            ky4 ky4Var2 = this.N0;
            if (ky4Var2 == null) {
                if (z) {
                    s(false);
                }
                ky4Var2 = this.N0;
                if (ky4Var2 == null) {
                    return;
                }
            }
            ky4Var2.L = false;
            if (z && (vt3Var = this.O0) != null) {
                vt3Var.a(false);
            }
            rlb rlbVar = this.r;
            if (rlbVar != null) {
                rlbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ylb ylbVar = this.n;
            float height = z ? 0.0f : (ylbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            ylbVar.getHeight();
            ky4 ky4Var3 = this.N0;
            ky4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                pza pzaVar2 = new pza(ky4Var3, pza.p, height);
                this.p2 = pzaVar2;
                pzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new pkb(this, b));
                this.o2.addListener(new blb(this, b2));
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
    @Override // qv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == uv7.D5) {
            ye9 ye9Var = this.P0;
            if (ye9Var == null || this.W1) {
                return;
            }
            ye9Var.h();
            return;
        }
        if (i == uv7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = oj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    iib iibVar = this.L1;
                    if (iibVar == null || iibVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                egb O1 = oj7.s1(i3).O1();
                int A = A();
                uy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        iib iibVar2 = this.L1;
                        if (iibVar2 != null) {
                            if (!iibVar2.g) {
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
        rlb rlbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            rlbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        uv7.e().k(uv7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new pkb(this, b));
        this.F.addListener(new mo4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(f73.h);
        } else if (f > 0.0f || rlbVar.a < bm.M(20.0f)) {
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
        z3c z3cVar = this.F0;
        z3cVar.clearAnimation();
        elb elbVar = this.C0;
        if ((elbVar != null && elbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(z3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                z3cVar.setContentDescription(ki6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            z3cVar.setContentDescription(ki6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                z3cVar.setContentDescription(ki6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            z3cVar.setContentDescription(ki6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (z3cVar.n != i) {
            z3cVar.n = i;
            ValueAnimator valueAnimator = z3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                z3cVar.r = null;
            }
            z3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(z3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        qn2 qn2Var;
        if (z) {
            xm5 xm5Var = this.m1;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            xm5 xm5Var2 = this.n1;
            if (xm5Var2 != null) {
                xm5Var2.f(true);
            }
            xm5 xm5Var3 = this.l1;
            if (xm5Var3 != null) {
                xm5Var3.f(true);
            }
            xm5 xm5Var4 = this.X0;
            if (xm5Var4 != null) {
                xm5Var4.f(true);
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
        wkb wkbVar = this.R0;
        tm5 tm5Var = this.V0;
        tm5 tm5Var2 = this.U0;
        if (!z2) {
            tm5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            tm5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            tm5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            tm5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            wkbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            wkbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tm5Var2, (Property<tm5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(tm5Var2, (Property<tm5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(tm5Var, (Property<tm5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(tm5Var, (Property<tm5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(wkbVar, (Property<wkb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(wkbVar, (Property<wkb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(f73.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        gb9 gb9Var = this.g1;
        if (gb9Var == null) {
            gb9 gb9Var2 = new gb9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = gb9Var2;
            gb9Var2.G *= 1.5f;
            gb9Var = gb9Var2;
        }
        this.h1.setAnimation(gb9Var);
        gb9 gb9Var3 = this.g1;
        if (!z2) {
            gb9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (gb9Var3.b0 > 20) {
                gb9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = gb9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        gb9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        iib iibVar;
        Runnable runnable2;
        olb olbVar;
        uh8 uh8Var = this.C1;
        if (uh8Var == null || (iibVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        iibVar.j |= uh8Var.a();
        iib iibVar2 = this.L1;
        uh8 uh8Var2 = this.C1;
        File file = iibVar2.Z0;
        if (file != null) {
            file.delete();
            iibVar2.Z0 = null;
        }
        yu6 savedFilterState = uh8Var2.getSavedFilterState();
        iibVar2.a1 = savedFilterState;
        if (iibVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = uh8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = iibVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, iibVar2.k0 / 2.0f, iibVar2.l0 / 2.0f);
                    matrix.postRotate(-iibVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    iibVar2.n0.preScale(iibVar2.k0 / createBitmap.getWidth(), iibVar2.l0 / createBitmap.getHeight());
                    iibVar2.k0 = createBitmap.getWidth();
                    iibVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = iibVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        iibVar2.Z0.delete();
                    }
                    String k = iib.k(iibVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    iibVar2.Z0 = iib.w(iibVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(iibVar2.Z0));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new qi7((Object) iibVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            iib iibVar3 = this.L1;
            if (iibVar3.K || (olbVar = this.Y0) == null) {
                return;
            }
            olbVar.set(iibVar3);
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
        mlb mlbVar = this.i0;
        if (mlbVar.getMeasuredWidth() <= 0 || mlbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, mlbVar.getMeasuredWidth() / 2.0f, mlbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(mlbVar.getMeasuredWidth() / mlbVar.getMeasuredHeight(), mlbVar.getMeasuredHeight() / mlbVar.getMeasuredWidth(), mlbVar.getMeasuredWidth() / 2.0f, mlbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / mlbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / mlbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(mlbVar.getMeasuredWidth() / this.L1.i0, mlbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        glb glbVar = new glb(uyVar.b(), this.c, null, this.b, new flb(this, (byte) 0));
        glbVar.O1 = A();
        glbVar.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        glbVar.show();
    }

    public final void i() {
        ne8 ne8Var;
        if (this.K) {
            mlb mlbVar = this.i0;
            float left = mlbVar.getLeft();
            float top = mlbVar.getTop();
            float measuredWidth = mlbVar.getMeasuredWidth();
            float measuredHeight = mlbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            rlb rlbVar = this.r;
            rectF.offset(rlbVar.getX(), rlbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            mlbVar.setAlpha(this.J);
            mlbVar.setTranslationX((rectF3.left - mlbVar.getLeft()) - rlbVar.getX());
            mlbVar.setTranslationY((rectF3.top - mlbVar.getTop()) - rlbVar.getY());
            ulb ulbVar = this.G;
            if (ulbVar != null && (ne8Var = ulbVar.f) != null) {
                ne8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            mlbVar.setScaleX(rectF3.width() / mlbVar.getMeasuredWidth());
            mlbVar.setScaleY(rectF3.height() / mlbVar.getMeasuredHeight());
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
            frc frcVar = this.K0;
            if (z2) {
                frcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(f73.h).withEndAction(new kkb(this, z, (byte) 2)).start();
                return;
            }
            frcVar.clearAnimation();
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
        iib iibVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (iibVar = this.L1) == null) {
            return;
        }
        iibVar.f();
        this.L1.j |= this.w1.l0();
        iib iibVar2 = this.L1;
        ArrayList arrayList = iibVar2.T0;
        if (arrayList == null) {
            iibVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        dlb dlbVar = this.w1;
        iib iibVar3 = this.L1;
        dlbVar.k0(iibVar3.T0, false, false, false, false, iibVar3);
        iib iibVar4 = this.L1;
        if (!iibVar4.K) {
            iibVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        iib iibVar5 = this.L1;
        boolean z = iibVar5.K;
        boolean D = iibVar5.D();
        this.L1.T0 = new ArrayList();
        dlb dlbVar2 = this.w1;
        iib iibVar6 = this.L1;
        Bitmap k0 = dlbVar2.k0(iibVar6.T0, true, false, false, !z, iibVar6);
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
        iib iibVar7 = this.L1;
        iibVar7.P0 = null;
        iibVar7.R0 = null;
        iibVar7.Q0 = null;
        int i = this.c;
        xf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        iib iibVar8 = this.L1;
        iibVar7.P0 = xf4.L(ut5.W(k0, compressFormat, iibVar8.i0, iibVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        iib iibVar9 = this.L1;
        if (iibVar9.u) {
            File file4 = iibVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                iibVar9 = this.L1;
                iibVar9.Y0 = null;
            }
            long j = iibVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = iibVar9.x0;
                if (drawable == null) {
                    drawable = mv8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = iib.w(i, "webp");
                    iib iibVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(iibVar10.i0, iibVar10.j0, Bitmap.Config.ARGB_8888);
                    iib.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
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
        iib iibVar11 = this.L1;
        if (iibVar11.u) {
            File file5 = iibVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                iibVar11 = this.L1;
                iibVar11.X0 = null;
            }
            if (iibVar11.u && iibVar11.K) {
                int i2 = iibVar11.k0;
                int i3 = iibVar11.l0;
                na7 j0 = this.w1.j0();
                if (j0 != null) {
                    ha7 ha7Var = j0.t0;
                    if (ha7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((ha7Var.getChildAt(0) instanceof yd2) && (photoImage = ((yd2) ha7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.L1.X0 = iib.w(i, "webp");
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
            dlb dlbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            iib iibVar12 = this.L1;
            int i8 = iibVar12.i0;
            Bitmap k02 = dlbVar3.k0(arrayList2, false, true, false, false, iibVar12);
            iib iibVar13 = this.L1;
            xf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            iib iibVar14 = this.L1;
            iibVar13.R0 = xf4.L(ut5.W(k02, compressFormat2, iibVar14.i0, iibVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.p0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            iib iibVar15 = this.L1;
            xf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            iib iibVar16 = this.L1;
            iibVar15.Q0 = xf4.L(ut5.W(blurBitmap, compressFormat3, iibVar16.i0, iibVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        ued uedVar = this.W0;
        if (uedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            ikb ikbVar = new ikb(this, (byte) 29);
            this.f2 = ikbVar;
            bm.g3(ikbVar, 2000L);
            return;
        }
        if (uedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            uedVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                uedVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(uedVar, (Property<ued, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new kaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                tkb tkbVar = new tkb(this, (byte) 0);
                this.f2 = tkbVar;
                bm.g3(tkbVar, 2000L);
            }
        }
    }

    public final void k() {
        iib iibVar;
        if (this.w1 == null || (iibVar = this.L1) == null || !iibVar.u) {
            return;
        }
        File file = iibVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            iibVar = this.L1;
            iibVar.W0 = null;
        }
        iibVar.W0 = iib.w(this.c, "webp");
        dlb dlbVar = this.w1;
        iib iibVar2 = this.L1;
        Bitmap k0 = dlbVar.k0(iibVar2.T0, false, false, true, this.P1 != 1, iibVar2);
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
        dkb dkbVar = this.r0;
        if (dkbVar != null) {
            dkbVar.dismiss();
            this.r0 = null;
        }
        dkb dkbVar2 = new dkb(this.b, 86400, this.a);
        dkbVar2.K0();
        dkbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? oj7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        dkbVar2.L0(inputPeer);
        dkbVar2.v1 = this.N;
        dkbVar2.K1 = new jkb(this, (byte) 19);
        dkbVar2.z0(false);
        dkbVar2.I0(1);
        dkbVar2.G0(false);
        dkbVar2.M1 = new jkb(this, (byte) 20);
        dkbVar2.J1 = new okb(this, (byte) 12);
        this.r0 = dkbVar2;
        dkbVar2.show();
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
        klb klbVar;
        float f2;
        int i2;
        llb llbVar;
        int i3;
        float f3;
        iib iibVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        mh8 mh8Var;
        kh8 kh8Var;
        ImageView imageView2;
        int i6;
        iib iibVar2;
        dlb dlbVar;
        dlb dlbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        plb plbVar = this.d1;
        if (i != -1 && plbVar != null && plbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        yva yvaVar = this.q0;
        w2c w2cVar = this.a1;
        ft3 ft3Var = this.f1;
        no4 no4Var = this.o0;
        n91 n91Var = this.k1;
        jb9 jb9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                no4Var.setVisibility(0);
                plbVar.setVisibility(0);
                dlb dlbVar3 = this.w1;
                if (dlbVar3 != null) {
                    dlbVar3.w0(null);
                }
                ft3Var.setVisibility(0);
                iib iibVar3 = this.L1;
                if (iibVar3 == null || !iibVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                yvaVar.setVisibility(0);
                if (this.P1 == 1) {
                    jb9Var.setVisibility(0);
                    n91Var.setVisibility(0);
                } else {
                    iib iibVar4 = this.L1;
                    if (iibVar4 != null && !TextUtils.isEmpty(iibVar4.y)) {
                        jb9Var.setVisibility(8);
                        n91Var.setVisibility(0);
                    }
                }
                w2cVar.setVisibility(0);
            }
            if (i == 0 && (dlbVar2 = this.w1) != null) {
                dlbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (dlbVar = this.w1) != null) {
                dlbVar.E0.setLayerType(2, null);
            }
            dlb dlbVar4 = this.w1;
            if (dlbVar4 != null) {
                dlbVar4.p1.b(i != 0);
            }
            plbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            sh8 sh8Var = this.D1;
            if (sh8Var != null) {
                sh8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            ylb ylbVar = this.n;
            olb olbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    klb klbVar2 = new klb(this, activity, olbVar);
                    this.s1 = klbVar2;
                    ylbVar.addView(klbVar2.d);
                    ylbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                iib iibVar5 = this.L1;
                if (iibVar5 != null) {
                    this.s1.setEntry(iibVar5);
                }
            } else if (i7 == 3) {
                olbVar.a();
                klb klbVar3 = this.s1;
                if (klbVar3 != null) {
                    klbVar3.a.setCropEditorDrawing(klbVar3);
                    klbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    llb llbVar2 = new llb(this, activity, olbVar);
                    this.t1 = llbVar2;
                    ylbVar.addView(llbVar2.e);
                    ylbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                olbVar.a();
                llb llbVar3 = this.t1;
                if (llbVar3 != null) {
                    llbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        uh8 uh8Var = this.C1;
        boolean z4 = uh8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            uh8 uh8Var2 = this.C1;
            this.w2 = uh8Var2;
            FrameLayout toolsView = uh8Var2 != null ? uh8Var2.getToolsView() : null;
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
            if (i7 == 1 && uh8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(uh8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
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
                klbVar = this.s1;
                if (klbVar == null) {
                    o63 o63Var = klbVar.h;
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
                        ofFloat.addUpdateListener(new pkb(this, (byte) 1));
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
                            ofFloat2.addUpdateListener(new pkb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                llbVar = this.t1;
                if (llbVar != null) {
                    o63 o63Var4 = llbVar.n;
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
                        ofFloat3.addUpdateListener(new pkb(this, (byte) 3));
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
                        ofFloat4.addUpdateListener(new pkb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((iibVar = this.L1) == null || TextUtils.isEmpty(iibVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (iibVar2 = this.L1) != null && iibVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(yvaVar, (Property<yva, Float>) property13, fArr12));
                        mlb mlbVar = this.i0;
                        if (i == i4) {
                            mlbVar.setPivotY(mlbVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            mlbVar.setPivotY(mlbVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            mlbVar.setPivotY(f);
                            i5 = w2cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (mlbVar.getHeight() - ((int) mlbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(mlbVar, (Property<mlb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(mlbVar, (Property<mlb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(mlbVar, (Property<mlb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        mh8Var = this.G1;
                        if (mh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(mh8Var, (Property<mh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        kh8Var = this.F1;
                        if (kh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(kh8Var, (Property<kh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(plbVar, (Property<plb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        nib nibVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(nibVar, (Property<nib, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(nibVar, (Property<nib, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + plbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new clb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (w2cVar != null) {
                            iib iibVar6 = this.L1;
                            boolean z5 = (iibVar6 == null || !iibVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (w2cVar.k0 != z5 || !z2) {
                                w2cVar.k0 = z5;
                                if (!z2) {
                                    w2cVar.j0.f(z5, true);
                                }
                                w2cVar.invalidate();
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
                arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((iibVar = this.L1) == null || TextUtils.isEmpty(iibVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(yvaVar, (Property<yva, Float>) property13, fArr122));
                mlb mlbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(mlbVar2, (Property<mlb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(mlbVar2, (Property<mlb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                mh8Var = this.G1;
                if (mh8Var != null) {
                }
                kh8Var = this.F1;
                if (kh8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(plbVar, (Property<plb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                nib nibVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(nibVar2, (Property<nib, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(nibVar2, (Property<nib, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + plbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (w2cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        klbVar = this.s1;
        if (klbVar == null) {
        }
        llbVar = this.t1;
        if (llbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((iibVar = this.L1) == null || TextUtils.isEmpty(iibVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(yvaVar, (Property<yva, Float>) property132, fArr1222));
        mlb mlbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(mlbVar22, (Property<mlb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(mlbVar22, (Property<mlb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        mh8Var = this.G1;
        if (mh8Var != null) {
        }
        kh8Var = this.F1;
        if (kh8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(plbVar, (Property<plb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        nib nibVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(nibVar22, (Property<nib, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(nibVar22, (Property<nib, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + plbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ft3Var, (Property<ft3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (w2cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        w86 w86Var = this.E;
        if (w86Var != null) {
            w86Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        elb elbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        nlb nlbVar = this.B0;
        boolean i = nlbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        c0(this.o0, qn2Var == null || !qn2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || qn2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (elbVar = this.C0) == null || !elbVar.a || qn2Var.e || nlbVar.i()) ? false : true, z);
        c0(rn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || qn2Var.e) ? false : true, z);
        c0(this.I0, qn2Var.e, z);
        this.P0.e(z, nlbVar.i() ? nlbVar.getFilledProgress() : 0.0f);
        boolean z3 = qn2Var.e;
        xm5 xm5Var = this.o1;
        if (z3) {
            xm5Var.w();
        } else {
            xm5Var.f(true);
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
            this.u2 = oj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = oj7.e1().getFloat("frontflash_warmth", 0.9f);
            po4 po4Var = this.s;
            po4Var.o = f;
            po4Var.n = po4.f(f);
            po4Var.g();
            po4Var.p = oj7.e1().getFloat("frontflash_intensity", 1.0f);
            po4Var.i();
        }
    }

    public final void n0() {
        z3c z3cVar = this.I0;
        z3cVar.setTranslationX(-0.0f);
        float alpha = (z3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        a4c a4cVar = this.G0;
        a4cVar.setTranslationX(-alpha);
        float alpha2 = (a4cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        z3c z3cVar2 = this.F0;
        z3cVar2.setTranslationX(-alpha3);
        float alpha4 = (z3cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        no4 no4Var = this.o0;
        no4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((no4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        elb elbVar = this.C0;
        if (elbVar == null || elbVar.getTextureView() == null) {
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
        gb9 gb9Var = this.i1;
        if (gb9Var != null) {
            int[] iArr = gb9Var.e;
            iib iibVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (iibVar == null || !iibVar.y0) ? 0 : iArr[0] - 1;
                gb9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (iibVar != null && iibVar.y0) {
                i = iArr[0];
            }
            gb9Var.L(i);
            gb9 gb9Var2 = this.i1;
            if (gb9Var2 != null) {
                gb9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            dkb dkbVar = this.r0;
            if (dkbVar != null) {
                dkbVar.dismiss();
                this.r0 = null;
            }
            iib iibVar = this.L1;
            long j = 0;
            byte b = 0;
            if (iibVar != null && !iibVar.h) {
                if ((this.w && iibVar.g) || iibVar.b != 0) {
                    iibVar.j = false;
                }
                iibVar.i(false);
            }
            this.L1 = null;
            zmc zmcVar = this.S;
            olb olbVar = this.Y0;
            if (zmcVar == null || olbVar == null) {
                if (olbVar != null && !z) {
                    olbVar.set(null);
                }
                e(0.0f, z, new ikb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                sy4.a().c(this.A2);
                int i = this.c;
                uv7.f(i).n(this, uv7.D5);
                uv7.f(i).n(this, uv7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            xpc xpcVar = olbVar.E;
            if (xpcVar != null) {
                xpcVar.f0();
                olbVar.E.l0();
                olbVar.E = null;
            }
            xpc xpcVar2 = olbVar.y;
            if (xpcVar2 != null) {
                j = xpcVar2.S();
                olbVar.y.f0();
                olbVar.y.l0();
                olbVar.y = null;
            }
            xpc xpcVar3 = olbVar.e;
            if (xpcVar3 != null) {
                j = xpcVar3.S();
                olbVar.e.f0();
                olbVar.e.l0();
                olbVar.e = null;
            }
            zmcVar.a(Long.valueOf(j), new kkb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        ikb ikbVar = new ikb(this, (byte) 3);
        dlb dlbVar = this.w1;
        iib iibVar = this.L1;
        if (dlbVar == null || iibVar == null) {
            ikbVar.run();
            return;
        }
        iibVar.f();
        boolean l0 = dlbVar.l0();
        boolean z = dlbVar.p0.getPainting().E;
        Utilities.g.b(new dfa(this, dlbVar, iibVar.i0, iibVar.j0, iibVar, z, l0, ikbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new elb(this, activity, oj7.e1().getBoolean("stories_camera", false));
        ye9 ye9Var = this.P0;
        if (ye9Var != null) {
            ye9Var.h0 = 0.0f;
            ye9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new okb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (oj7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            oj7.e1().edit().putInt("storyhint2", oj7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!bv3.g0(this.C0.getContext()) || !oj7.e1().getBoolean("dualcam", bv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && oj7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        ud1 ud1Var = this.D0;
        if (ud1Var == null) {
            ud1Var = new ud1(activity, new jkb(this, (byte) 4));
            this.D0 = ud1Var;
        }
        ud1Var.a(this.C0);
        d3a d3aVar = this.E0;
        if (d3aVar != null) {
            nlb nlbVar = this.B0;
            Object blurRenderNode = nlbVar.getBlurRenderNode();
            d3aVar.G = nlbVar;
            d3aVar.H = blurRenderNode;
            d3aVar.invalidate();
        }
    }

    public final boolean q0() {
        elb elbVar;
        if ((!this.Q1 && !this.R1) || (elbVar = this.C0) == null || !elbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        iib iibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (iibVar = this.L1) == null) {
            return;
        }
        boolean z = iibVar.K;
        byte b = 1;
        olb olbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (iibVar.Z0 == null) {
                q = olbVar.getPhotoBitmap();
            } else {
                okb okbVar = new okb(this, (byte) 4);
                Point point = bm.q;
                q = iib.q(okbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            xoc textureView = olbVar.getTextureView();
            int orientation = olbVar.getOrientation();
            iib iibVar2 = this.L1;
            uh8 uh8Var = new uh8(this.b, textureView, bitmap, null, orientation, iibVar2 != null ? iibVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = uh8Var;
            this.r.addView(uh8Var);
            sh8 sh8Var = this.D1;
            if (sh8Var != null) {
                sh8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            olbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            kh8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            mlb mlbVar = this.i0;
            if (blurControl != null) {
                mlbVar.addView(blurControl);
            }
            mh8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                mlbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new qkb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new qkb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        ky4 ky4Var = this.N0;
        nlb nlbVar = this.B0;
        if (ky4Var != null) {
            boolean z2 = nlbVar != null && nlbVar.i();
            ky4 ky4Var2 = this.N0;
            if (z2 == ky4Var2.Q) {
                return;
            } else {
                ky4Var = ky4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (ky4Var != null) {
            v();
        }
        ky4 ky4Var3 = new ky4(this, this.c, this.b, this.a, this.n2, z, !z, nlbVar != null && nlbVar.i());
        this.N0 = ky4Var3;
        ky4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(nlbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new ikb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new zq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new go6(this, b));
        pb6 pb6Var = this.m2;
        if (pb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = pb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, l3f.e(-1, -1, uv7.D1));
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
        iib iibVar;
        olb olbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rj9 renderView;
        mlb mlbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        olb olbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = olbVar2.getPaintSize();
        iib iibVar2 = this.L1;
        Bitmap decodeFile = (iibVar2 == null || !(iibVar2.c || iibVar2.g || this.I1 != null) || (file2 = iibVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        iib iibVar3 = this.L1;
        boolean z6 = false;
        if (iibVar3 == null || (!(iibVar3.c || iibVar3.g || this.I1 != null) || (file = iibVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                mlb mlbVar2 = this.i0;
                int measuredWidth = mlbVar2.getMeasuredWidth();
                int measuredHeight = mlbVar2.getMeasuredHeight();
                iibVar = this.L1;
                if (iibVar != null || iibVar.M) {
                    olbVar = olbVar2;
                    z2 = false;
                } else {
                    olbVar = olbVar2;
                    z2 = true;
                }
                File file3 = iibVar != null ? null : iibVar.L;
                if (iibVar == null && iibVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (iibVar != null || iibVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = olbVar.getOrientation();
                iib iibVar4 = this.L1;
                ArrayList arrayList = iibVar4 != null ? iibVar4.T0 : null;
                nu6 nu6Var = new nu6();
                v10 v10Var = this.t0;
                olb olbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                dlb dlbVar = new dlb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, iibVar4, measuredWidth, measuredHeight, nu6Var, this.s0, this.a, v10Var, olbVar3);
                this.w1 = dlbVar;
                iib iibVar5 = this.L1;
                dlbVar.setHasAudio(iibVar5 == null && iibVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    mlbVar = mlbVar2;
                    mlbVar.addView(this.x1);
                } else {
                    mlbVar = mlbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    mlbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    mlbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    mlbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    mlbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new ikb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new ikb(this, (byte) 14));
                dlb dlbVar2 = this.w1;
                dlbVar2.s0.setVisibility(0);
                dlbVar2.p0.setVisibility(0);
                dlbVar2.q0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        mlb mlbVar22 = this.i0;
        int measuredWidth2 = mlbVar22.getMeasuredWidth();
        int measuredHeight2 = mlbVar22.getMeasuredHeight();
        iibVar = this.L1;
        if (iibVar != null) {
        }
        olbVar = olbVar2;
        z2 = false;
        if (iibVar != null) {
        }
        if (iibVar == null) {
        }
        z3 = false;
        if (iibVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = olbVar.getOrientation();
        iib iibVar42 = this.L1;
        ArrayList arrayList2 = iibVar42 != null ? iibVar42.T0 : null;
        nu6 nu6Var2 = new nu6();
        v10 v10Var2 = this.t0;
        olb olbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        dlb dlbVar3 = new dlb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, iibVar42, measuredWidth2, measuredHeight2, nu6Var2, this.s0, this.a, v10Var2, olbVar32);
        this.w1 = dlbVar3;
        iib iibVar52 = this.L1;
        dlbVar3.setHasAudio(iibVar52 == null && iibVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new ikb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new ikb(this, (byte) 14));
        dlb dlbVar22 = this.w1;
        dlbVar22.s0.setVisibility(0);
        dlbVar22.p0.setVisibility(0);
        dlbVar22.q0.setVisibility(0);
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((s79) ud1Var.h);
            this.D0 = null;
            nlb nlbVar = this.B0;
            if (nlbVar != null) {
                nlbVar.c.b(null);
            }
        }
        d3a d3aVar = this.E0;
        if (d3aVar != null) {
            d3aVar.G = null;
            d3aVar.H = null;
            d3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new ikb(this, (byte) 9));
                return;
            }
            b0(new ikb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            nlb nlbVar2 = this.B0;
            if (nlbVar2 != null) {
                nlbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        ky4 ky4Var = this.N0;
        if (ky4Var == null) {
            return;
        }
        this.n.removeView(ky4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        pza pzaVar = this.p2;
        if (pzaVar != null) {
            pzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        uh8 uh8Var = this.C1;
        if (uh8Var == null) {
            return;
        }
        uh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        mlb mlbVar = this.i0;
        if (textureView != null) {
            mlbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        kh8 kh8Var = this.F1;
        if (kh8Var != null) {
            mlbVar.removeView(kh8Var);
            this.F1 = null;
        }
        mh8 mh8Var = this.G1;
        if (mh8Var != null) {
            mlbVar.removeView(mh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        dlb dlbVar = this.w1;
        if (dlbVar != null) {
            dlbVar.s0.removeAllViews();
            dlb dlbVar2 = this.w1;
            td1 td1Var = dlbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            dlbVar2.p0.h();
            dlbVar2.s0.setVisibility(8);
            dlbVar2.r0.setVisibility(8);
            dlbVar2.f0.postRunnable(new nn6((byte) 12));
            j58 j58Var = dlbVar2.P1;
            if (j58Var != null) {
                j58Var.dismiss();
            }
            fp2 fp2Var = dlbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            rj9 rj9Var = this.x1;
            mlb mlbVar = this.i0;
            if (rj9Var != null) {
                mlbVar.removeView(rj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                mlbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                mlbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                mlbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                mlbVar.removeView(view4);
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
