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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xnb implements tw7 {
    public static xnb H2;
    public kn2 A0;
    public View A1;
    public final smb A2;
    public final mnb B0;
    public View B1;
    public boolean B2;
    public cnb C0;
    public jj8 C1;
    public boolean C2;
    public rd1 D0;
    public final hj8 D1;
    public boolean D2;
    public final i96 E;
    public final x4a E0;
    public TextureView E1;
    public hnb E2;
    public ValueAnimator F;
    public final p6c F0;
    public zi8 F1;
    public float F2;
    public tnb G;
    public final q6c G0;
    public bj8 G1;
    public ValueAnimator G2;
    public float H;
    public final pn2 H0;
    public File H1;
    public final RectF I;
    public final p6c I0;
    public ArrayList I1;
    public float J;
    public final on2 J0;
    public ArrayList J1;
    public boolean K;
    public final muc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public hkb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public oy4 N0;
    public long N1;
    public long O;
    public yt3 O0;
    public boolean O1;
    public boolean P;
    public final tg9 P0;
    public int P1;
    public final qo Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final umb R0;
    public boolean R1;
    public zpc S;
    public final lo4 S0;
    public boolean S1;
    public int T;
    public final lo4 T0;
    public boolean T1;
    public int U;
    public final en5 U0;
    public float U1;
    public int V;
    public final en5 V0;
    public int V1;
    public boolean W;
    public final eid W0;
    public boolean W1;
    public boolean X;
    public final in5 X0;
    public boolean X1;
    public boolean Y;
    public final nnb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final n83 a;
    public int a0;
    public final m5c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final duc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final yw8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final onb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final tmb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final it3 f1;
    public Runnable f2;
    public byte g0;
    public cd9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final fd9 h1;
    public ijb h2;
    public final knb i0;
    public cd9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final in5 l1;
    public boolean l2;
    public final lnb m0;
    public final in5 m1;
    public bc6 m2;
    public final wnb n;
    public final FrameLayout n0;
    public final in5 n1;
    public mv6 n2;
    public final lo4 o0;
    public final in5 o1;
    public ValueAnimator o2;
    public final eda p0;
    public final zw8 p1;
    public l1b p2;
    public final xxa q0;
    public final kic q1;
    public Boolean q2;
    public final qnb r;
    public bmb r0;
    public hd1 r1;
    public imb r2;
    public final no4 s;
    public final an0 s0;
    public inb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public jnb t1;
    public boolean t2;
    public final g19 u0;
    public final m5c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public bnb w1;
    public unb w2;
    public long x;
    public String x0;
    public ml9 x1;
    public boolean x2;
    public pnb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public gmb y2;
    public zlb z0;
    public View z1;
    public d33 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [smb] */
    public xnb(Activity activity, int i) {
        n83 n83Var = new n83();
        this.a = n83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new zlb();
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
        xmb xmbVar = new xmb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new vy4() { // from class: smb
            @Override // vy4
            public final void a(sy4 sy4Var, int[] iArr) {
                tg9 tg9Var = xnb.this.P0;
                if (tg9Var != null) {
                    tg9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.d0();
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
        wnb wnbVar = new wnb(this, activity);
        this.n = wnbVar;
        byte b = 7;
        mmb mmbVar = new mmb(this, b);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(wnbVar, mmbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        no4 no4Var = new no4(activity, windowManager, this.n, layoutParams);
        this.s = no4Var;
        no4Var.a(new fnb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wnb wnbVar2 = this.n;
        qnb qnbVar = new qnb(this, activity);
        this.r = qnbVar;
        wnbVar2.addView(qnbVar);
        qnb qnbVar2 = this.r;
        knb knbVar = new knb(this, activity);
        this.i0 = knbVar;
        qnbVar2.addView(knbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new an0(this.i0);
        this.t0 = new v10();
        qnb qnbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        qnbVar3.addView(frameLayout);
        qnb qnbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        qnbVar4.addView(frameLayout2);
        qnb qnbVar5 = this.r;
        lnb lnbVar = new lnb((byte) 0, activity, this);
        this.m0 = lnbVar;
        qnbVar5.addView(lnbVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        qnb qnbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        qnbVar6.addView(frameLayout3);
        b41.a(this.n, new a00((byte) 15));
        mnb mnbVar = new mnb(this, activity, this.s0, this.r, n83Var);
        this.B0 = mnbVar;
        wnb wnbVar3 = this.n;
        Objects.requireNonNull(wnbVar3);
        byte b3 = 18;
        mnbVar.setCancelGestures(new mcb(wnbVar3, b3));
        this.B0.setResetState(new gmb(this, (byte) 21));
        this.i0.addView(this.B0, n6f.e(-1, -1, xw7.D1));
        this.B0.setOnClickListener(new omb(this, (byte) 13));
        knb knbVar2 = this.i0;
        boolean z = this.K;
        knbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        knb knbVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = svc.a;
        knbVar3.setOutlineProvider(new qvc(0, M));
        this.i0.setClipToOutline(true);
        gmb gmbVar = new gmb(this, (byte) 22);
        hj8 hj8Var = new hj8(activity);
        hj8Var.a = new TextPaint(1);
        hj8Var.b = new TextPaint(1);
        a73 a73Var = a73.h;
        hj8Var.s = new gn(hj8Var, 0L, 350L, a73Var);
        hj8Var.J = new a58(hj8Var, (byte) 20);
        hj8Var.y = gmbVar;
        this.D1 = hj8Var;
        nnb nnbVar = new nnb(this, activity, this.s0, this.t0);
        this.Y0 = nnbVar;
        nnbVar.setCollageView(this.B0);
        nnb nnbVar2 = this.Y0;
        nnbVar2.w = new gmb(this, (byte) 23);
        byte b4 = 24;
        nnbVar2.setOnTapListener(new gmb(this, b4));
        this.Y0.setVisibility(8);
        nnb nnbVar3 = this.Y0;
        nnbVar3.O = new gmb(this, (byte) 25);
        this.i0.addView(nnbVar3, n6f.e(-1, -1, xw7.D1));
        this.i0.addView(this.D1, n6f.e(-1, -1, xw7.D1));
        wnb wnbVar4 = this.n;
        byte b5 = 13;
        onb onbVar = new onb(this, activity, wnbVar4, wnbVar4, this.r, n83Var, this.s0);
        this.d1 = onbVar;
        onbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new ila((byte) 21));
        b41.a(this.m0, new dz(this, b4));
        this.d1.setOnHeightUpdate(new hmb(this, (byte) 14));
        byte b6 = 5;
        this.d1.setOnPeriodUpdate(new hmb(this, b6));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new hmb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new hmb(this, b));
        g19 g19Var = new g19(b5, activity, this);
        this.u0 = g19Var;
        this.r.addView(g19Var);
        m5c m5cVar = new m5c(activity, this.r, this.i0, n83Var, this.s0);
        this.a1 = m5cVar;
        m5cVar.setOnTimelineClick(new gmb(this, (byte) 17));
        this.a1.setOnHeightChange(new gmb(this, b3));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, n6f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a1.setTimeHintContainer(this.Z0);
        duc ducVar = new duc(activity);
        this.b1 = ducVar;
        ducVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, n6f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, n6f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, n6f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        m5c m5cVar2 = new m5c(activity, this.r, this.i0, n83Var, this.s0);
        this.u1 = m5cVar2;
        m5cVar2.Y0 = true;
        m5cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, n6f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tmb tmbVar = new tmb(this, activity, n83Var, this.s0);
        this.e1 = tmbVar;
        tmbVar.setVisibility(8);
        this.m0.addView(this.e1, n6f.e(-1, -2, 85));
        lo4 lo4Var = new lo4(activity);
        this.o0 = lo4Var;
        lo4Var.setContentDescription(wi6.M0(2131754874, null));
        lo4 lo4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lo4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        lo4 lo4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lo4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(p0c.d0(553648127, 1, -1));
        this.o0.setOnClickListener(new omb(this, (byte) 2));
        this.j0.addView(this.o0, n6f.e(56, 56, 51));
        this.s.a(this.o0);
        eda edaVar = new eda(activity, i);
        this.p0 = edaVar;
        edaVar.a(false, false);
        this.p0.setOnClickListener(new b09(this, activity, (byte) 29));
        this.j0.addView(this.p0, n6f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        this.q0 = xxaVar;
        xxaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(wi6.M0(2131745945, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, n6f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, n6f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        hmb hmbVar = new hmb(this, b2);
        wnb wnbVar5 = this.n;
        it3 it3Var = new it3(activity);
        it3Var.x = true;
        it3Var.y = true;
        it3Var.h = hmbVar;
        it3Var.a = i;
        it3Var.b = wnbVar5;
        it3Var.setScaleType(scaleType);
        it3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        it3Var.setBackground(p0c.d0(553648127, 1, -1));
        it3Var.setVisibility(8);
        it3Var.setAlpha(0.0f);
        it3Var.setOnClickListener(new th3(it3Var, b6));
        it3Var.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        it3Var.d();
        this.f1 = it3Var;
        in5 in5Var = new in5(activity, 1);
        in5Var.o(1.0f, -71.0f);
        in5Var.d = 2000L;
        in5Var.V = false;
        in5Var.I.r(true, false);
        this.l1 = in5Var;
        in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        fd9 fd9Var = new fd9(activity);
        this.h1 = fd9Var;
        fd9Var.setScaleType(scaleType);
        fd9 fd9Var2 = this.h1;
        hkb hkbVar = this.L1;
        fd9Var2.setImageResource((hkbVar == null || !hkbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(p0c.d0(553648127, 1, -1));
        this.h1.setOnClickListener(new omb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(p0c.d0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new omb(this, (byte) 4));
        this.k0.addView(this.k1, n6f.r(46, 56, 53));
        this.k0.addView(this.h1, n6f.r(46, 56, 53));
        this.k0.addView(this.f1, n6f.e(46, 56, 53));
        p6c p6cVar = new p6c(activity);
        this.F0 = p6cVar;
        p6cVar.setBackground(p0c.d0(553648127, 1, -1));
        this.F0.setOnClickListener(new omb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, n6f.e(56, 56, 53));
        q6c q6cVar = new q6c(activity);
        this.G0 = q6cVar;
        q6cVar.setContentDescription(wi6.M0(2131754882, null));
        this.G0.setOnClickListener(new omb(this, (byte) 6));
        boolean g0 = cv3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, n6f.e(56, 56, 53));
        pn2 pn2Var = new pn2(activity);
        this.H0 = pn2Var;
        pn2Var.setContentDescription(wi6.M0(2131754891, null));
        this.H0.setBackground(p0c.d0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (kn2) kn2.a().get(6);
        }
        this.H0.setOnClickListener(new omb(this, (byte) 7));
        this.H0.a(new ln2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, n6f.e(56, 56, 53));
        p6c p6cVar2 = new p6c(activity);
        this.I0 = p6cVar2;
        p6cVar2.setContentDescription(wi6.M0(2131754890, null));
        this.I0.setBackground(p0c.d0(553648127, 1, -1));
        this.I0.a(new ln2(new kn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new omb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, n6f.e(56, 56, 53));
        on2 on2Var = new on2(activity, this.s);
        this.J0 = on2Var;
        on2Var.a.B0(6);
        this.J0.setSelected((kn2) null);
        this.J0.setOnLayoutClick(new hmb(this, (byte) 9));
        this.j0.addView(this.J0, n6f.e(-1, 56, 53));
        in5 in5Var2 = new in5(activity, 1);
        in5Var2.o(1.0f, -20.0f);
        in5Var2.d = 5000L;
        in5Var2.j(true);
        in5Var2.u(wi6.M0(2131744194, null));
        in5Var2.r0 = new g4b((byte) 5);
        this.m1 = in5Var2;
        in5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        in5 in5Var3 = new in5(activity, 2);
        in5Var3.o(0.0f, 28.0f);
        in5Var3.d = 5000L;
        in5Var3.q(true);
        this.n1 = in5Var3;
        this.j0.addView(in5Var3, n6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        in5 in5Var4 = new in5(activity, 1);
        in5Var4.o(1.0f, -20.0f);
        in5Var4.d = 5000L;
        in5Var4.u(wi6.M0(2131744182, null));
        this.o1 = in5Var4;
        in5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        muc mucVar = new muc(activity);
        Paint paint = new Paint(1);
        mucVar.a = paint;
        Paint paint2 = new Paint(1);
        mucVar.b = paint2;
        mucVar.e = new gn(mucVar, 0L, 250L, a73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        mucVar.c = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(mucVar);
        ioVar.b = 1;
        mucVar.a(0L, false);
        this.K0 = mucVar;
        i0(false, false);
        this.j0.addView(this.K0, n6f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        tg9 tg9Var = new tg9(activity);
        this.P0 = tg9Var;
        tg9Var.setDelegate(xmbVar);
        tg9 tg9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        tg9Var2.o0 = -1.0f;
        tg9Var2.p0 = z2;
        tg9Var2.invalidate();
        this.l0.addView(this.P0, n6f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        l61 l61Var = new l61(n83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(wi6.M0(2131748457, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, n6f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new omb(this, (byte) 9));
        in5 in5Var5 = new in5(activity, 3);
        in5Var5.q(true);
        in5Var5.u(wi6.M0(2131744192, null));
        in5Var5.h = bm.M(320.0f);
        in5Var5.d = 5000L;
        in5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = in5Var5;
        this.l0.addView(in5Var5, n6f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        eid eidVar = new eid(activity);
        this.W0 = eidVar;
        eidVar.N = false;
        eidVar.setAlpha(0.0f);
        this.l0.addView(this.W0, n6f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new mmb(this, (byte) 8));
        eid eidVar2 = this.W0;
        this.U1 = 0.0f;
        eidVar2.b(false, 0.0f);
        x4a x4aVar = new x4a(activity, i, new gmb(this, (byte) 20));
        this.E0 = x4aVar;
        x4aVar.c = new hmb(this, (byte) 10);
        this.l0.addView(x4aVar, n6f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        umb umbVar = new umb(this, activity);
        this.R0 = umbVar;
        umbVar.setOnSwitchModeListener(new hmb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new hmb(this, (byte) 12));
        this.n0.addView(this.R0, n6f.e(-1, 48, 55));
        this.s.a(this.R0);
        lo4 lo4Var4 = new lo4(activity);
        this.S0 = lo4Var4;
        lo4Var4.setContentDescription(wi6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(p0c.d0(553648127, 1, -1));
        this.n0.addView(this.S0, n6f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new omb(this, (byte) 10));
        lo4 lo4Var5 = new lo4(activity);
        this.T0 = lo4Var5;
        lo4Var5.setContentDescription(wi6.M0(2131748459, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(p0c.d0(553648127, 1, -1));
        this.n0.addView(this.T0, n6f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new omb(this, (byte) 11));
        en5 en5Var = new en5(activity);
        this.U0 = en5Var;
        this.n0.addView(en5Var, n6f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        en5 en5Var2 = new en5(activity);
        this.V0 = en5Var2;
        en5Var2.a.t(wi6.M0(2131744181, null), false, true);
        en5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, n6f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(n83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(wi6.M0(2131744167, null), false, true);
        this.v1.setOnClickListener(new omb(this, (byte) 12));
        this.n0.addView(this.v1, n6f.d(-1, 48.0f, xw7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        yw8 yw8Var = new yw8(activity);
        yw8Var.b = new ArrayList();
        yw8Var.e = true;
        yw8Var.h = true;
        View view = new View(activity);
        yw8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        yw8Var.addView(view, n6f.e(-1, -1, xw7.D1));
        yw8Var.a(0, R.drawable.media_draw, wi6.M0(2131754809, null));
        yw8Var.a(2, R.drawable.msg_photo_sticker, wi6.M0(2131754751, null));
        yw8Var.a(1, R.drawable.msg_photo_text2, wi6.M0(2131754802, null));
        yw8Var.a(3, R.drawable.media_crop, wi6.M0(2131751655, null));
        yw8Var.a(4, R.drawable.msg_photo_settings, wi6.M0(2131754806, null));
        String M0 = wi6.M0(2131745224, null);
        yw8Var.d = M0;
        yw8Var.e = true;
        xw8 xw8Var = new xw8(yw8Var, activity, M0, true);
        yw8Var.c = xw8Var;
        xw8Var.setContentDescription(wi6.M0(2131745224, null));
        yw8Var.addView(yw8Var.c, n6f.c(-2.0f, -2));
        yw8Var.e();
        this.c1 = yw8Var;
        yw8Var.setVisibility(8);
        this.c1.setOnClickListener(new hmb(this, (byte) 13));
        this.n0.addView(this.c1, n6f.e(-1, 52, 23));
        kic kicVar = new kic(activity);
        this.q1 = kicVar;
        kicVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, n6f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        zw8 zw8Var = new zw8(activity, i, n83Var);
        this.p1 = zw8Var;
        this.i0.addView(zw8Var, n6f.e(-1, -1, xw7.D1));
        m0(false);
    }

    public static xnb D(Activity activity, int i) {
        xnb xnbVar = H2;
        if (xnbVar != null && (xnbVar.b != activity || xnbVar.c != i)) {
            xnbVar.p(false);
            xnbVar = null;
            H2 = null;
        }
        if (xnbVar != null) {
            return xnbVar;
        }
        xnb xnbVar2 = new xnb(activity, i);
        H2 = xnbVar2;
        return xnbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new gnb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xnb xnbVar = H2;
        if (xnbVar != null) {
            xnbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        hkb hkbVar = this.L1;
        if (hkbVar != null) {
            return hkbVar.r();
        }
        return 1;
    }

    public final String B() {
        cnb cnbVar = this.C0;
        if (cnbVar == null || cnbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final yt3 C() {
        if (this.O0 == null) {
            yt3 yt3Var = new yt3(this.b);
            this.O0 = yt3Var;
            this.l0.addView(yt3Var, n6f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        cnb cnbVar = this.C0;
        if (cnbVar == null || cnbVar.getCameraSession() == null) {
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
            cd9 cd9Var = new cd9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = cd9Var;
            cd9Var.h = true;
            hkb hkbVar = this.L1;
            if (hkbVar == null || !hkbVar.y0) {
                cd9Var.L(0);
                this.i1.I(0);
            } else {
                cd9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int u0 = p0c.u0(p0c.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(p0c.d0(553648127, 1, -1));
            this.j1.setOnClickListener(new omb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, n6f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        bnb bnbVar = this.w1;
        if (bnbVar == null) {
            return;
        }
        this.w2 = null;
        bnbVar.getTopLayout().setAlpha(0.0f);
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
        oy4 oy4Var;
        if (this.X || (oy4Var = this.N0) == null) {
            return false;
        }
        return oy4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        hkb hkbVar;
        hkb hkbVar2;
        l61 l61Var;
        xxa xxaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        hkb hkbVar3;
        hkb hkbVar4;
        hkb hkbVar5;
        hkb hkbVar6;
        cnb cnbVar;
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
        yw8 yw8Var = this.c1;
        if (yw8Var != null) {
            yw8Var.b(i == 1, z);
        }
        on2 on2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !on2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !on2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || on2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        mnb mnbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (cnbVar = this.C0) == null || !cnbVar.a || on2Var.e || mnbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || on2Var.e) ? false : true, z);
        m0(z);
        it3 it3Var = this.f1;
        k91 k91Var = this.k1;
        fd9 fd9Var = this.h1;
        m5c m5cVar = this.u1;
        m5c m5cVar2 = this.a1;
        l61 l61Var2 = this.v1;
        xxa xxaVar2 = this.q0;
        onb onbVar = this.d1;
        en5 en5Var = this.V0;
        en5 en5Var2 = this.U0;
        x4a x4aVar = this.E0;
        nnb nnbVar = this.Y0;
        lnb lnbVar = this.m0;
        umb umbVar = this.R0;
        tg9 tg9Var = this.P0;
        if (!z) {
            cnb cnbVar2 = this.C0;
            if (cnbVar2 != null) {
                cnbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            nnbVar.setAlpha(((i != 1 || mnbVar.i()) && i != 2) ? 0.0f : 1.0f);
            mnbVar.setAlpha((i == 0 || (i == 1 && mnbVar.i())) ? 1.0f : 0.0f);
            tg9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            tg9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            x4aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            umbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            umbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            en5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            en5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            lnbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            lnbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            onbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            fd9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            k91Var.setAlpha((i != 1 || (this.P1 != 1 && ((hkbVar2 = this.L1) == null || TextUtils.isEmpty(hkbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            it3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (hkbVar = this.L1) != null && hkbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            m5cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            m5cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            xxaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            l61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        cnb cnbVar3 = this.C0;
        if (cnbVar3 != null) {
            l61Var = l61Var2;
            xxaVar = xxaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(cnbVar3, (Property<cnb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            l61Var = l61Var2;
            xxaVar = xxaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || mnbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(nnbVar, (Property<nnb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && mnbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(mnbVar, (Property<mnb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(tg9Var, (Property<tg9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(tg9Var, (Property<tg9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(x4aVar, (Property<x4a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(umbVar, (Property<umb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(umbVar, (Property<umb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(en5Var2, (Property<en5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(en5Var, (Property<en5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(lnbVar, (Property<lnb, Float>) property, ((i == 1 && ((hkbVar6 = this.L1) == null || hkbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((hkbVar5 = this.L1) == null || hkbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(lnbVar, (Property<lnb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(onbVar, (Property<onb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(m5cVar2, (Property<m5c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(m5cVar, (Property<m5c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((hkbVar4 = this.L1) == null || TextUtils.isEmpty(hkbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (hkbVar3 = this.L1) != null && hkbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<eid, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new ymb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(a73.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(lnbVar, (Property<lnb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(onbVar, (Property<onb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(m5cVar2, (Property<m5c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(m5cVar, (Property<m5c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((hkbVar4 = this.L1) == null || TextUtils.isEmpty(hkbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<eid, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new ymb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(a73.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        ijb ijbVar = this.h2;
        if (ijbVar != null) {
            bm.r(ijbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new ijb((Object) this, (Object) runnable, (byte) 8);
        nnb nnbVar = this.Y0;
        nnbVar.setAlpha(0.0f);
        nnbVar.setVisibility(0);
        nnbVar.n(this.L1, this.h2, j);
        nnbVar.q(this.L1, false);
        bm.h3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        hkb hkbVar;
        hkb hkbVar2;
        hkb hkbVar3;
        bnb bnbVar;
        hkb hkbVar4;
        bnb bnbVar2;
        bnb bnbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            onb onbVar = this.d1;
            if (onbVar != null && onbVar.O1) {
                onbVar.N1 = false;
                onbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                tg9 tg9Var = this.P0;
                if (tg9Var.s0) {
                    tg9Var.s0 = false;
                    tg9Var.w0 = SystemClock.elapsedRealtime();
                    tg9Var.v0 = true;
                    ((xmb) tg9Var.a).e(false);
                    tg9Var.K.c(false);
                    tg9Var.L.c(false);
                    tg9Var.M.c(false);
                    tg9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !onbVar.p()) {
                tmb tmbVar = this.e1;
                if (tmbVar.N) {
                    tmbVar.d(false, true);
                    return false;
                }
                oy4 oy4Var = this.N0;
                if (oy4Var != null) {
                    t7 t7Var = oy4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (oy4Var.w.c()) {
                        bm.x1(searchField);
                        return false;
                    }
                    oy4Var.y.F(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (bnbVar3 = this.w1) == null || !bnbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    mnb mnbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = mnbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((tn2) obj).n != null) {
                                mnbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((hkbVar2 = this.L1) == null || (!hkbVar2.n && !hkbVar2.u)) && !this.v0)) {
                        if (hkbVar2 != null && hkbVar2.g && ((bnbVar2 = this.w1) == null || !bnbVar2.l0())) {
                            hkb hkbVar5 = this.L1;
                            if (!hkbVar5.j) {
                            }
                        }
                        bnb bnbVar4 = this.w1;
                        if (bnbVar4 == null || !bnbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !mnbVar.i() && (((bnbVar = this.w1) == null || !bnbVar.l0()) && ((hkbVar4 = this.L1) == null || hkbVar4.Z0 == null))) || !this.c1.h) && (((hkbVar3 = this.L1) == null || !hkbVar3.g || (!hkbVar3.n && !hkbVar3.u)) && !this.v0 && (hkbVar3 == null || !hkbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            n83 n83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n83Var, this.b);
                            String M0 = wi6.M0(2131751361, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131746871, null);
                            hkb hkbVar6 = this.L1;
                            if (hkbVar6 != null && !hkbVar6.g && !hkbVar6.o) {
                                alertDialog$Builder.h(wi6.M0(hkbVar6.c ? 2131744131 : 2131743963, null), new mmb(this, (byte) 9));
                            }
                            hkb hkbVar7 = this.L1;
                            alertDialog$Builder.j(wi6.M0((hkbVar7 == null || !hkbVar7.c || hkbVar7.g) ? 2131751362 : 2131744164, null), new mmb(this, (byte) 10));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = p0c.k7;
                                r1c.X((TextView) d, i2, n83Var);
                                tx9 W = p0c.W(fp2.p(p0c.u0(i2, n83Var), 51), 6, 6);
                                n1c g = r1c.g(i2, 51);
                                d.setBackground(W);
                                r1c.j(d, W, null, g, n83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (hkbVar = this.L1) == null || hkbVar.b0) {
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
        tg9 tg9Var = this.P0;
        if (i == 0) {
            u(false);
            tg9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        onb onbVar = this.d1;
        lnb lnbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            lnbVar.setVisibility(i2 == 1 ? 0 : 8);
            onbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        duc ducVar = this.b1;
        nnb nnbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            lnbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            nnbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            kic kicVar = this.q1;
            kicVar.setAlpha(0.0f);
            kicVar.setVisibility(8);
            ducVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        hj8 hj8Var = this.D1;
        if (i2 == 1) {
            hkb hkbVar = this.L1;
            if (hkbVar == null || !hkbVar.n) {
                t();
                G();
            }
            if (hj8Var != null) {
                hj8Var.setAllowTouch(false);
            }
            nnbVar.x(2, false);
            nnbVar.x(3, false);
            nnbVar.x(4, false);
            nnbVar.x(5, false);
            nnbVar.x(7, false);
            hkb hkbVar2 = this.L1;
            j = 0;
            ducVar.setVisibility((hkbVar2 == null || hkbVar2.h0 < 30000) ? 8 : 0);
            lnbVar.setAlpha(1.0f);
            lnbVar.setTranslationY(0.0f);
            hkb hkbVar3 = this.L1;
            onbVar.setVisibility((hkbVar3 == null || hkbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            yt3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            uf3 uf3Var = C.h;
            if (uf3Var != null) {
                bm.r(uf3Var);
            }
            uf3 uf3Var2 = new uf3(C, (byte) 16);
            C.h = uf3Var2;
            bm.h3(uf3Var2, 3500L);
            tg9Var.h();
        }
        this.W1 = false;
        if (hj8Var != null) {
            hj8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (onbVar != null) {
            onbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            uz6.e0(i4).E(0);
            uz6.e0(i4).Z0(false, true, false, 0);
            uz6.e0(i4).Z0(false, true, false, 2);
            yhb Q1 = pk7.u1(i4).Q1();
            if (Q1.Q == j) {
                Q1.R();
            }
            pk7.u1(i4).Q1().T();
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
        mnb mnbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        hkb hkbVar;
        boolean z;
        String str2;
        m5c m5cVar;
        tmb tmbVar;
        g16 g16Var;
        boolean z2;
        hj8 hj8Var;
        in5 in5Var;
        bnb bnbVar;
        in5 in5Var2;
        hkb hkbVar2;
        long j;
        hkb hkbVar3;
        File file;
        g5c g5cVar;
        fd9 fd9Var;
        CharSequence charSequence2;
        boolean z3;
        hkb hkbVar4;
        uy n;
        hkb hkbVar5;
        bsc textureView;
        hkb hkbVar6;
        mnb mnbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            tg9 tg9Var = this.P0;
            tg9Var.setVisibility(0);
            if (tg9Var != null) {
                tg9Var.g(false);
            }
            this.R0.setVisibility(0);
            eid eidVar = this.W0;
            eidVar.setVisibility(0);
            eidVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            hkb hkbVar7 = this.L1;
            if (hkbVar7 != null) {
                hkbVar7.i(false);
                this.L1 = null;
            }
            if (mnbVar2 != null) {
                mnbVar2.b();
                tg9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new gmb(this, (byte) 11));
            yt3 yt3Var = this.O0;
            if (yt3Var != null) {
                yt3Var.setVisibility(8);
            }
            this.X0.f(true);
            in5 in5Var3 = this.m1;
            if (in5Var3 != null) {
                in5Var3.f(true);
            }
        }
        m5c m5cVar2 = this.a1;
        lnb lnbVar = this.m0;
        fd9 fd9Var2 = this.h1;
        yw8 yw8Var = this.c1;
        nnb nnbVar = this.Y0;
        onb onbVar = this.d1;
        xxa xxaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            hkb hkbVar8 = i2 == 1 ? this.L1 : null;
            it3 it3Var = this.f1;
            it3Var.setEntry(hkbVar8);
            int i5 = this.P1;
            mnbVar = mnbVar2;
            k91 k91Var = this.k1;
            if (i5 == 1) {
                fd9Var2.setVisibility(0);
                hkb hkbVar9 = this.L1;
                f0(hkbVar9 != null && hkbVar9.Y, false);
                k91Var.setVisibility(0);
                nnbVar.x(-9982, false);
                ((zp8) k91Var.c).a(nnbVar.j(), false);
                xxaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                hkb hkbVar10 = this.L1;
                if (hkbVar10 == null || TextUtils.isEmpty(hkbVar10.y)) {
                    r8 = 0;
                    xxaVar.setRightPadding(bm.M(48.0f));
                } else {
                    fd9Var2.setVisibility(8);
                    r8 = 0;
                    k91Var.setVisibility(0);
                    ((zp8) k91Var.c).a(true, false);
                    xxaVar.setRightPadding(bm.M(48.0f));
                }
            }
            it3Var.setVisibility(r8);
            hkb hkbVar11 = this.L1;
            if (hkbVar11 == null || !hkbVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            yw8Var.setVisibility(r8);
            nnbVar.setVisibility(r8);
            hkb hkbVar12 = this.L1;
            onbVar.setVisibility(((hkbVar12 == null || hkbVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            hkb hkbVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((hkbVar13 == null || hkbVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            lnbVar.setVisibility(0);
            lnbVar.clearFocus();
            hkb hkbVar14 = this.L1;
            onbVar.A(hkbVar14 == null ? 86400 : hkbVar14.I0, false);
            onbVar.setPeriodVisible(!pk7.u1(i4).P3() && ((hkbVar = this.L1) == null || !hkbVar.g));
            hkb hkbVar15 = this.L1;
            onbVar.setHasRoundVideo((hkbVar15 == null || hkbVar15.o0 == null) ? false : true);
            if (onbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                hkb hkbVar16 = this.L1;
                if (hkbVar16 == null || !hkbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    onbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = hkbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = moc.r(pk7.u1(i4).Z1(Long.valueOf(peer.user_id)));
                        hkb hkbVar17 = this.L1;
                        append = new SpannableStringBuilder(fc7.t6()).append((CharSequence) " ").append((CharSequence) r);
                        hkbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(-qi3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        hkb hkbVar18 = this.L1;
                        append = new SpannableStringBuilder(fc7.t6()).append((CharSequence) " ").append(charSequence3);
                        hkbVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(wi6.M0(2131744216, null));
                        i3 = i4;
                        spannableString.setSpan(new za7((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    onbVar.v(append, str);
                }
            }
            hkb hkbVar19 = this.L1;
            boolean z4 = (hkbVar19 != null && hkbVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = m5cVar2.k0;
            m5cVar2.k0 = z4;
            m5cVar2.j0.g(z4, true);
            m5cVar2.invalidate();
        } else {
            mnbVar = mnbVar2;
            i3 = i4;
            charSequence = "";
        }
        l61 l61Var = this.v1;
        m5c m5cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            xxaVar.setVisibility(0);
            m5cVar3.setVisibility(0);
            hkb hkbVar20 = this.L1;
            if (hkbVar20 == null || !hkbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                xxaVar.l(wi6.M0(2131745947, null), false);
            }
            lnbVar.setVisibility(0);
            l61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            xxaVar.l(wi6.M0(2131745947, str2), z);
        }
        tmb tmbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            hkb hkbVar21 = this.L1;
            boolean z6 = (hkbVar21 == null || hkbVar21.J0 == 0) ? false : true;
            boolean z7 = hkbVar21 != null && hkbVar21.g;
            String M02 = wi6.M0(z7 ? 2131751310 : z6 ? 2131743281 : 2131747847, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, yw8Var.d) && z8 == yw8Var.e) {
                fd9Var = fd9Var2;
            } else {
                yw8Var.removeView(yw8Var.c);
                fd9Var = fd9Var2;
                Context context = yw8Var.getContext();
                yw8Var.d = M02;
                yw8Var.e = z8;
                xw8 xw8Var = new xw8(yw8Var, context, M02, z8);
                yw8Var.c = xw8Var;
                xw8Var.setContentDescription(M02);
                yw8Var.addView(yw8Var.c, n6f.c(-2.0f, -2));
                yw8Var.e();
            }
            m5cVar3.setVisibility(8);
            l61Var.setVisibility(8);
            if (!this.i2) {
                hkb hkbVar22 = this.L1;
                if (hkbVar22 == null || !hkbVar22.u) {
                    nnbVar.set(hkbVar22);
                } else {
                    nnbVar.l(hkbVar22);
                }
            }
            this.i2 = false;
            onbVar.f.getEditText().setOnPremiumMenuLockClickListener(pk7.u1(i3).o5() ? null : new gmb(this, (byte) 12));
            tmbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                tmbVar2.d(false, false);
                tmbVar2.c = arrayList;
                tmbVar2.d = arrayList2;
                tmbVar2.e = arrayList3;
                tmbVar2.x = new dxb(Integer.toString(arrayList.size()), 20.0f, bm.r1("fonts/num.otf"));
                tmbVar2.L = new dxb(wi6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                tmbVar2.b.g3.O(false);
                tmbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            m5cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((hkbVar6 = this.L1) != null && (hkbVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                hkb hkbVar23 = this.L1;
                if (hkbVar23 == null || !(hkbVar23.c || hkbVar23.g || this.v0)) {
                    onbVar.W = true;
                    charSequence2 = charSequence;
                    onbVar.f.setText(charSequence2);
                    hkb hkbVar24 = this.L1;
                    yw8Var.d(4, hkbVar24 != null || ((!hkbVar24.u || hkbVar24.K) && !hkbVar24.v()));
                    boolean z10 = l21.a;
                    yw8Var.d(3, false);
                    if (!this.O1 && !onbVar.o()) {
                        yhb Q1 = pk7.u1(i3).Q1();
                        int A = A();
                        n = Q1.n();
                        if (n != null || !n.a(Q1.a, A) || ((hkbVar5 = this.L1) != null && (hkbVar5.g || hkbVar5.J0 != 0))) {
                            z3 = true;
                            yw8Var.setShareEnabled(z3);
                            hkb hkbVar25 = this.L1;
                            fd9Var.setImageResource((hkbVar25 == null && hkbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            nnbVar.setVisibility(0);
                            m5cVar2.setVisibility(0);
                            xxaVar.setVisibility(0);
                            xxaVar.setTranslationX(0.0f);
                            hkbVar4 = this.L1;
                            if (hkbVar4 != null) {
                                if (hkbVar4.J0 != 0) {
                                    xxaVar.l(charSequence2, false);
                                } else if (hkbVar4.g) {
                                    g16Var = null;
                                    xxaVar.l(wi6.M0(2131745946, null), false);
                                    m5cVar = m5cVar3;
                                    tmbVar = tmbVar2;
                                } else if (hkbVar4.u) {
                                    xxaVar.l(wi6.M0(2131745944, null), false);
                                } else {
                                    if (hkbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        pd0 pd0Var = new pd0(32.0f, i7, xxaVar);
                                        xxaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(pd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(this.L1.q.user_id));
                                            pd0Var.e(Z1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) moc.r(Z1));
                                            m5cVar = m5cVar3;
                                            tmbVar = tmbVar2;
                                        } else {
                                            m5cVar = m5cVar3;
                                            tmbVar = tmbVar2;
                                            TLRPC.Chat M03 = pk7.u1(i7).M0(Long.valueOf(-qi3.n(this.L1.q)));
                                            pd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        xxaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        g16Var = null;
                                        if (i == z2) {
                                            g16 g16Var2 = onbVar.V0;
                                            if (g16Var2 != null) {
                                                g16Var2.v();
                                                onbVar.V0 = g16Var;
                                            }
                                            this.l1.f(z2);
                                            tmb tmbVar3 = tmbVar;
                                            if (tmbVar3.N) {
                                                tmbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (hkbVar2 = this.L1) != null) {
                                            j = hkbVar2.e0;
                                            if (j < 0) {
                                                hkbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = nnbVar.getDuration() >= 100 ? this.L1.h0 : nnbVar.getDuration();
                                            hkbVar3 = this.L1;
                                            if (hkbVar3.h0 <= 0) {
                                                hkbVar3.h0 = duration;
                                            }
                                            file = hkbVar3.Z0;
                                            if (file == null) {
                                                file = hkbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            hkb hkbVar26 = this.L1;
                                            this.u1.u(false, absolutePath, hkbVar26.h0, hkbVar26.P);
                                            hkb hkbVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (hkbVar27.Z * f);
                                            long j3 = (long) (hkbVar27.a0 * f);
                                            m5cVar.a1 = j2;
                                            m5cVar.b1 = j3;
                                            g5cVar = m5cVar.h;
                                            if (g5cVar != null) {
                                                g5cVar.a(true);
                                            }
                                            bbb bbbVar = new bbb(this, (byte) 3);
                                            m5cVar.setDelegate(new k59((Object) bbbVar, (byte) 16));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            m5cVar.setVideoLeft(max);
                                            m5cVar.setVideoRight(0.04f + max);
                                            bbbVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        hj8Var = this.D1;
                                        if (hj8Var != null) {
                                            hj8Var.setAllowTouch(false);
                                        }
                                        in5Var = this.n1;
                                        if (in5Var != null) {
                                            in5Var.f(true);
                                        }
                                        b41.e();
                                        if (onbVar != null) {
                                            uc1 uc1Var = onbVar.f;
                                            uc1Var.l();
                                            uc1Var.m(true);
                                            onbVar.e0 = true;
                                        }
                                        if (nnbVar != 0) {
                                            nnbVar.x(8, i2 != 1);
                                        }
                                        bnbVar = this.w1;
                                        if (bnbVar != null) {
                                            bnbVar.setCoverPreview(i2 != 1);
                                        }
                                        in5Var2 = this.o1;
                                        if (in5Var2 != null) {
                                            in5Var2.f(true);
                                        }
                                        mnbVar.setPreview(i2 != 1 && mnbVar.i());
                                    }
                                    z11 = false;
                                }
                                m5cVar = m5cVar3;
                                tmbVar = tmbVar2;
                                z2 = true;
                                g16Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = hkbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (nnbVar.getDuration() >= 100) {
                                    }
                                    hkbVar3 = this.L1;
                                    if (hkbVar3.h0 <= 0) {
                                    }
                                    file = hkbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    hkb hkbVar262 = this.L1;
                                    this.u1.u(false, absolutePath2, hkbVar262.h0, hkbVar262.P);
                                    hkb hkbVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (hkbVar272.Z * f2);
                                    long j32 = (long) (hkbVar272.a0 * f2);
                                    m5cVar.a1 = j22;
                                    m5cVar.b1 = j32;
                                    g5cVar = m5cVar.h;
                                    if (g5cVar != null) {
                                    }
                                    bbb bbbVar2 = new bbb(this, (byte) 3);
                                    m5cVar.setDelegate(new k59((Object) bbbVar2, (byte) 16));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    m5cVar.setVideoLeft(max2);
                                    m5cVar.setVideoRight(0.04f + max2);
                                    bbbVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                hj8Var = this.D1;
                                if (hj8Var != null) {
                                }
                                in5Var = this.n1;
                                if (in5Var != null) {
                                }
                                b41.e();
                                if (onbVar != null) {
                                }
                                if (nnbVar != 0) {
                                }
                                bnbVar = this.w1;
                                if (bnbVar != null) {
                                }
                                in5Var2 = this.o1;
                                if (in5Var2 != null) {
                                }
                                mnbVar.setPreview(i2 != 1 && mnbVar.i());
                            }
                            m5cVar = m5cVar3;
                            tmbVar = tmbVar2;
                            g16Var = null;
                            xxaVar.l(wi6.M0(2131745945, null), z11);
                        }
                    }
                    z3 = false;
                    yw8Var.setShareEnabled(z3);
                    hkb hkbVar252 = this.L1;
                    fd9Var.setImageResource((hkbVar252 == null && hkbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    nnbVar.setVisibility(0);
                    m5cVar2.setVisibility(0);
                    xxaVar.setVisibility(0);
                    xxaVar.setTranslationX(0.0f);
                    hkbVar4 = this.L1;
                    if (hkbVar4 != null) {
                    }
                    m5cVar = m5cVar3;
                    tmbVar = tmbVar2;
                    g16Var = null;
                    xxaVar.l(wi6.M0(2131745945, null), z112);
                } else {
                    if (hkbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    hkb hkbVar28 = this.L1;
                    if (hkbVar28.K && hkbVar28.a1 != null && (textureView = nnbVar.getTextureView()) != null) {
                        textureView.setDelegate(new mmb(this, (byte) 2));
                    }
                    onbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            hkb hkbVar242 = this.L1;
            yw8Var.d(4, hkbVar242 != null || ((!hkbVar242.u || hkbVar242.K) && !hkbVar242.v()));
            boolean z102 = l21.a;
            yw8Var.d(3, false);
            if (!this.O1) {
                yhb Q12 = pk7.u1(i3).Q1();
                int A2 = A();
                n = Q12.n();
                if (n != null) {
                }
                z3 = true;
                yw8Var.setShareEnabled(z3);
                hkb hkbVar2522 = this.L1;
                fd9Var.setImageResource((hkbVar2522 == null && hkbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                nnbVar.setVisibility(0);
                m5cVar2.setVisibility(0);
                xxaVar.setVisibility(0);
                xxaVar.setTranslationX(0.0f);
                hkbVar4 = this.L1;
                if (hkbVar4 != null) {
                }
                m5cVar = m5cVar3;
                tmbVar = tmbVar2;
                g16Var = null;
                xxaVar.l(wi6.M0(2131745945, null), z1122);
            }
            z3 = false;
            yw8Var.setShareEnabled(z3);
            hkb hkbVar25222 = this.L1;
            fd9Var.setImageResource((hkbVar25222 == null && hkbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            nnbVar.setVisibility(0);
            m5cVar2.setVisibility(0);
            xxaVar.setVisibility(0);
            xxaVar.setTranslationX(0.0f);
            hkbVar4 = this.L1;
            if (hkbVar4 != null) {
            }
            m5cVar = m5cVar3;
            tmbVar = tmbVar2;
            g16Var = null;
            xxaVar.l(wi6.M0(2131745945, null), z11222);
        } else {
            m5cVar = m5cVar3;
            tmbVar = tmbVar2;
            g16Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        hj8Var = this.D1;
        if (hj8Var != null) {
        }
        in5Var = this.n1;
        if (in5Var != null) {
        }
        b41.e();
        if (onbVar != null) {
        }
        if (nnbVar != 0) {
        }
        bnbVar = this.w1;
        if (bnbVar != null) {
        }
        in5Var2 = this.o1;
        if (in5Var2 != null) {
        }
        mnbVar.setPreview(i2 != 1 && mnbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            knb knbVar = this.i0;
            knbVar.setAlpha(1.0f);
            knbVar.setTranslationX(0.0f);
            knbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        gmb gmbVar = this.y2;
        if (gmbVar != null) {
            gmbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        hkb hkbVar = this.L1;
        if (hkbVar != null) {
            if (hkbVar.n) {
                t();
                G();
                r();
            } else if (hkbVar.u) {
                if (hkbVar.K) {
                    this.Y0.t(hkbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        kl9 kl9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new gmb(this, (byte) 8);
            }
        }
        onb onbVar = this.d1;
        if (onbVar != null) {
            onbVar.f.v();
        }
        tg9 tg9Var = this.P0;
        if (tg9Var != null) {
            tg9Var.h();
        }
        byte b = 1;
        zw8 zw8Var = this.p1;
        if (zw8Var != null) {
            yhb Q1 = pk7.u1(zw8Var.a).Q1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) Q1.i.f(znc.h(Q1.a).n);
            zw8Var.b = Q1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            zw8Var.c.invalidate();
        }
        bnb bnbVar = this.w1;
        if (bnbVar != null && (kl9Var = bnbVar.p0.d) != null) {
            kl9Var.postRunnable(kl9Var.x);
        }
        nnb nnbVar = this.Y0;
        if (nnbVar != null) {
            nnbVar.x(0, false);
        }
        du3 du3Var = pk7.u1(this.c).Q1().w;
        if (du3Var.c || du3Var.d) {
            return;
        }
        du3Var.d = true;
        zt3 zt3Var = new zt3(du3Var, b);
        en7 a0 = en7.a0(du3Var.a);
        a0.a.b(new vh7((Object) a0, z, (Object) zt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        bnb bnbVar;
        inb inbVar;
        jnb jnbVar;
        bnb bnbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (bnbVar2 = this.w1) != null) {
            bnbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (bnbVar = this.w1) != null) {
            bnbVar.E0.setLayerType(0, null);
        }
        hj8 hj8Var = this.D1;
        if (hj8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            hj8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            inb inbVar2 = this.s1;
            if (inbVar2 != null) {
                inbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (inbVar = this.s1) != null) {
            inbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            inb inbVar3 = this.s1;
            inbVar3.y = null;
            y53 y53Var = inbVar3.f;
            y53Var.M = null;
            y53Var.d = null;
            y53Var.K = false;
            inbVar3.d.setVisibility(8);
            inbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jnb jnbVar2 = this.t1;
            if (jnbVar2 != null) {
                jnbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (jnbVar = this.t1) == null) {
            return;
        }
        jnbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        jnb jnbVar3 = this.t1;
        jnbVar3.b = null;
        y53 y53Var2 = jnbVar3.h;
        y53Var2.M = null;
        y53Var2.d = null;
        y53Var2.K = false;
        jnbVar3.e.setVisibility(8);
        jnbVar3.setVisibility(8);
    }

    public final void R(snb snbVar) {
        uy n;
        wnb wnbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wnbVar = this.n) != null && wnbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, wnbVar, layoutParams);
            windowManager.addView(wnbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = pk7.u1(i).Q1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (snbVar != null) {
            this.G = snbVar;
            this.K = snbVar.a;
            rectF.set(snbVar.c);
            this.H = snbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        e(1.0f, true, new gmb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(rnb rnbVar, hkb hkbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = hkbVar;
        this.P1 = hkbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (rnbVar != null) {
            this.G = rnbVar;
            this.K = rnbVar.a;
            rectF.set(rnbVar.c);
            this.H = rnbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        hkb hkbVar2 = this.L1;
        if (hkbVar2 != null) {
            this.d1.setText(hkbVar2.C0);
        }
        K(new gmb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        g16 g16Var;
        byte b = 1;
        nnb nnbVar = this.Y0;
        if (nnbVar != null) {
            nnbVar.x(4, true);
        }
        onb onbVar = this.d1;
        if (onbVar != null && (g16Var = onbVar.V0) != null) {
            g16Var.v();
            onbVar.V0 = null;
        }
        lv8 lv8Var = new lv8((e) new dnb(this, (byte) 1), 14, false);
        lv8Var.setOnDismissListener(new qmb(this, b));
        lv8Var.show();
    }

    public final void U(rnb rnbVar, hkb hkbVar) {
        uy n;
        wnb wnbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wnbVar = this.n) != null && wnbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, wnbVar, layoutParams);
            windowManager.addView(wnbVar, layoutParams);
            g0();
        }
        this.L1 = hkbVar;
        dmb.a(i, hkbVar);
        hkb hkbVar2 = this.L1;
        int i2 = (hkbVar2 == null || !hkbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = hkbVar2 != null && hkbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = pk7.u1(i).Q1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (rnbVar != null) {
            this.G = rnbVar;
            this.K = rnbVar.a;
            rectF.set(rnbVar.c);
            this.H = rnbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        hkb hkbVar3 = this.L1;
        if (hkbVar3 != null) {
            this.d1.setText(hkbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gmb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ml9 ml9Var = this.x1;
        if (ml9Var != null) {
            ml9Var.bringToFront();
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
        kic kicVar = this.q1;
        if (kicVar != null) {
            kicVar.bringToFront();
        }
        hj8 hj8Var = this.D1;
        if (hj8Var != null) {
            hj8Var.bringToFront();
        }
        zi8 zi8Var = this.F1;
        if (zi8Var != null) {
            zi8Var.bringToFront();
        }
        bj8 bj8Var = this.G1;
        if (bj8Var != null) {
            bj8Var.bringToFront();
        }
        zw8 zw8Var = this.p1;
        if (zw8Var != null) {
            zw8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(hkb hkbVar, boolean z) {
        hkb hkbVar2;
        boolean z2;
        if (hkbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? hkbVar.O0 : hkbVar.N0;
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
        bsc textureView = this.Y0.getTextureView();
        if (hkbVar.K && !hkbVar.u && textureView != null) {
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
        File file2 = hkbVar.Q0;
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
                zf4.g(e, true);
            }
        }
        File file3 = hkbVar.P0;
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
                zf4.g(e2, true);
            }
        }
        bnb bnbVar = this.w1;
        if (bnbVar != null && bnbVar.s0 != null) {
            canvas.save();
            canvas.scale(f, f);
            bnb bnbVar2 = this.w1;
            bnbVar2.j0 = true;
            h78 h78Var = bnbVar2.s0;
            h78Var.a = true;
            h78Var.draw(canvas);
            bnb bnbVar3 = this.w1;
            bnbVar3.s0.a = false;
            bnbVar3.j0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = hkb.w(this.c, "jpg");
        if (z) {
            hkbVar2 = hkbVar;
            z2 = z;
            Utilities.g.b(new oi7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) hkbVar2, (byte) 23));
        } else {
            hkbVar2 = hkbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
        }
        if (!z2) {
            hkbVar2.N0 = w;
        }
        hkbVar2.b1 = createScaledBitmap;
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
        bmb bmbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (bmbVar != null) {
            bmbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        cy0 cy0Var = cy0.E;
        if (z) {
            it3 it3Var = this.f1;
            it3Var.getClass();
            it3Var.c(wi6.N0("VideoConvertFail"));
            cy0Var.a();
            xw8 xw8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.E3(i, xw8Var, null);
            return;
        }
        onb onbVar = this.d1;
        if (onbVar != null && onbVar.o()) {
            cy0Var.a();
            jo joVar = onbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.E3(i2, joVar, null);
            onbVar.e();
            return;
        }
        hkb hkbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((hkbVar == null || (!hkbVar.g && hkbVar.J0 == 0)) && (n = pk7.u1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = pk7.u1(i3).o5();
        n83 n83Var = this.a;
        boolean z2 = true;
        if (onbVar != null && !this.L1.D0) {
            CharSequence text = onbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((hzb[]) spannable.getSpans(0, text.length(), hzb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new j41(this.n, n83Var).Q(R.raw.voip_invite, 36, bm.R2(wi6.M0(2131744059, null), p0c.Rc, 0, new rmb(this, (byte) 1), n83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.E3(i4, onbVar, null);
                    return;
                }
            }
        }
        hkb hkbVar2 = this.L1;
        if (hkbVar2.g || hkbVar2.J0 != 0) {
            hkbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            hkbVar2.v0 = pk7.u1(i3).l1(this.O);
        }
        nnb nnbVar = this.Y0;
        nnbVar.x(3, true);
        bmb bmbVar2 = new bmb(this.b, this.L1.I0, n83Var);
        bmbVar2.N0(this.L1.E0);
        bmbVar2.M0(this.L1.v0);
        bmbVar2.v1 = this.N;
        bmbVar2.K1 = new hmb(this, (byte) 15);
        bmbVar2.A0(!this.B0.i());
        ArrayList arrayList = this.J1;
        bmbVar2.J0(arrayList == null ? this.L1.r() : arrayList.size());
        bmbVar2.H0(false);
        CharSequence text2 = onbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (flc flcVar : (flc[]) ((Spanned) text2).getSpans(0, text2.length(), flc.class)) {
                if (flcVar != null) {
                    try {
                        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(Long.parseLong(flcVar.getURL())));
                        if (Z1 != null && !moc.D(Z1) && moc.p(Z1) != null && !arrayList2.contains(Z1)) {
                            arrayList2.add(moc.p(Z1));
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
                        TLObject e2 = pk7.u1(i3).e2(charSequence);
                        if (e2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) e2;
                            if (!user.bot && !moc.D(user) && user.id != 777000 && !moc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject e22 = pk7.u1(i3).e2(charSequence2);
                r16 = z4;
                if (e22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) e22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!moc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!moc.B(user2)) {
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
        bmbVar2.I1 = arrayList2;
        bmbVar2.M1 = new hmb(this, (byte) 16);
        bmbVar2.N1 = new hmb(this, (byte) 17);
        bmbVar2.J1 = new mmb(this, (byte) 11);
        this.r0 = bmbVar2;
        hkb hkbVar3 = this.L1;
        if (hkbVar3.K) {
            if (nnbVar != null && !hkbVar3.f0 && this.g0 != 2) {
                hkbVar3.e0 = nnbVar.getCurrentPosition();
                hmb hmbVar = new hmb(this, (byte) 18);
                ml9 ml9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = nnbVar;
                viewArr[r16] = ml9Var;
                viewArr[2] = view;
                nnbVar.g(hmbVar, viewArr);
            }
            bmb bmbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            gmb gmbVar = new gmb(this, (byte) 27);
            if (bitmap != null) {
                bmbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            bmbVar3.R1 = bitmapDrawable;
            bmbVar3.S1 = gmbVar;
            ks1 ks1Var = bmbVar3.h1;
            if (ks1Var != null) {
                for (View view2 : ks1Var.getViewPages()) {
                    if (view2 instanceof vlb) {
                        vlb vlbVar = (vlb) view2;
                        vlbVar.h(false);
                        vlbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new qmb(this, b));
        this.r0.show();
    }

    public final void Y(tnb tnbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (tnbVar != null) {
            this.G = tnbVar;
            this.K = tnbVar.a;
            rectF.set(tnbVar.c);
            this.H = tnbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, xw7.w1);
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
                    jp2 jp2Var = new jp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    jp2Var.e = M;
                    jp2Var.f = M2;
                    this.B0.setCameraThumb(jp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = p0c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, p0c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = bm.W2(wi6.M0(2131746901, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = W2;
                        alertDialog$Builder.j(wi6.M0(2131746893, null), new mmb(this, (byte) 5));
                        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, xw7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new gmb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = wy4.a().c;
        smb smbVar = this.A2;
        if (!arrayList.contains(smbVar)) {
            arrayList.add(smbVar);
        }
        int i = this.c;
        xw7.f(i).a(this, xw7.G5);
        xw7.f(i).a(this, xw7.e3);
    }

    public final void b0(Runnable runnable) {
        cnb cnbVar = this.C0;
        if (cnbVar == null || cnbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new djb(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 5));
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
        qnb qnbVar = this.r;
        float f = qnbVar.a;
        float f2 = qnbVar.b;
        qnbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new gz1(this, f, f2, (byte) 9));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(a73.h);
        this.k2.addListener(new zmb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new anb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(a73.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        yt3 yt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            oy4 oy4Var = this.N0;
            byte b = 0;
            if (oy4Var == null) {
                if (z) {
                    s(false);
                }
                oy4Var = this.N0;
                if (oy4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (oy4Var.V) {
                this.r2 = new imb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            l1b l1bVar = this.p2;
            if (l1bVar != null) {
                l1bVar.d();
                this.p2 = null;
            }
            oy4 oy4Var2 = this.N0;
            if (oy4Var2 == null) {
                if (z) {
                    s(false);
                }
                oy4Var2 = this.N0;
                if (oy4Var2 == null) {
                    return;
                }
            }
            oy4Var2.L = false;
            if (z && (yt3Var = this.O0) != null) {
                yt3Var.a(false);
            }
            qnb qnbVar = this.r;
            if (qnbVar != null) {
                qnbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            wnb wnbVar = this.n;
            float height = z ? 0.0f : (wnbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            wnbVar.getHeight();
            oy4 oy4Var3 = this.N0;
            oy4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                l1b l1bVar2 = new l1b(oy4Var3, l1b.p, height);
                this.p2 = l1bVar2;
                l1bVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new l32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new nmb(this, b));
                this.o2.addListener(new zmb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(a73.h);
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
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == xw7.G5) {
            tg9 tg9Var = this.P0;
            if (tg9Var == null || this.W1) {
                return;
            }
            tg9Var.h();
            return;
        }
        if (i == xw7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = pk7.u1(i3).Q1().n()) != null && n.a(i3, 1)) {
                    hkb hkbVar = this.L1;
                    if (hkbVar == null || hkbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                yhb Q1 = pk7.u1(i3).Q1();
                int A = A();
                uy n2 = Q1.n();
                if (n2 != null) {
                    if (n2.a(Q1.a, A)) {
                        hkb hkbVar2 = this.L1;
                        if (hkbVar2 != null) {
                            if (!hkbVar2.g) {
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
        qnb qnbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            qnbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        xw7.e().k(xw7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new nmb(this, b));
        this.F.addListener(new ko4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(a73.h);
        } else if (f > 0.0f || qnbVar.a < bm.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new sb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(a73.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(a73.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        p6c p6cVar = this.F0;
        p6cVar.clearAnimation();
        cnb cnbVar = this.C0;
        if ((cnbVar != null && cnbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(p6cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                p6cVar.setContentDescription(wi6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            p6cVar.setContentDescription(wi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                p6cVar.setContentDescription(wi6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            p6cVar.setContentDescription(wi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (p6cVar.n != i) {
            p6cVar.n = i;
            ValueAnimator valueAnimator = p6cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                p6cVar.r = null;
            }
            p6cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(p6cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        on2 on2Var;
        if (z) {
            in5 in5Var = this.m1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = this.n1;
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
            in5 in5Var3 = this.l1;
            if (in5Var3 != null) {
                in5Var3.f(true);
            }
            in5 in5Var4 = this.X0;
            if (in5Var4 != null) {
                in5Var4.f(true);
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
        if (z && (on2Var = this.J0) != null && on2Var.e) {
            on2Var.a(false, z2);
        }
        m0(z2);
        umb umbVar = this.R0;
        en5 en5Var = this.V0;
        en5 en5Var2 = this.U0;
        if (!z2) {
            en5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            en5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            en5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            en5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            umbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            umbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(en5Var2, (Property<en5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(en5Var2, (Property<en5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(en5Var, (Property<en5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(en5Var, (Property<en5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(umbVar, (Property<umb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(umbVar, (Property<umb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(a73.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        cd9 cd9Var = this.g1;
        if (cd9Var == null) {
            cd9 cd9Var2 = new cd9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = cd9Var2;
            cd9Var2.G *= 1.5f;
            cd9Var = cd9Var2;
        }
        this.h1.setAnimation(cd9Var);
        cd9 cd9Var3 = this.g1;
        if (!z2) {
            cd9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (cd9Var3.b0 > 20) {
                cd9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = cd9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        cd9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        hkb hkbVar;
        Runnable runnable2;
        nnb nnbVar;
        jj8 jj8Var = this.C1;
        if (jj8Var == null || (hkbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        hkbVar.j |= jj8Var.a();
        hkb hkbVar2 = this.L1;
        jj8 jj8Var2 = this.C1;
        File file = hkbVar2.Z0;
        if (file != null) {
            file.delete();
            hkbVar2.Z0 = null;
        }
        zv6 savedFilterState = jj8Var2.getSavedFilterState();
        hkbVar2.a1 = savedFilterState;
        if (hkbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = jj8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = hkbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, hkbVar2.k0 / 2.0f, hkbVar2.l0 / 2.0f);
                    matrix.postRotate(-hkbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    hkbVar2.n0.preScale(hkbVar2.k0 / createBitmap.getWidth(), hkbVar2.l0 / createBitmap.getHeight());
                    hkbVar2.k0 = createBitmap.getWidth();
                    hkbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = hkbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        hkbVar2.Z0.delete();
                    }
                    String k = hkb.k(hkbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    hkbVar2.Z0 = hkb.w(hkbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(hkbVar2.Z0));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new sj7((Object) hkbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            hkb hkbVar3 = this.L1;
            if (hkbVar3.K || (nnbVar = this.Y0) == null) {
                return;
            }
            nnbVar.set(hkbVar3);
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
        knb knbVar = this.i0;
        if (knbVar.getMeasuredWidth() <= 0 || knbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, knbVar.getMeasuredWidth() / 2.0f, knbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(knbVar.getMeasuredWidth() / knbVar.getMeasuredHeight(), knbVar.getMeasuredHeight() / knbVar.getMeasuredWidth(), knbVar.getMeasuredWidth() / 2.0f, knbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / knbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / knbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(knbVar.getMeasuredWidth() / this.L1.i0, knbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        enb enbVar = new enb(uyVar.b(), this.c, null, this.b, new dnb(this, (byte) 0));
        enbVar.O1 = A();
        enbVar.setOnDismissListener(new mx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        enbVar.show();
    }

    public final void i() {
        cg8 cg8Var;
        if (this.K) {
            knb knbVar = this.i0;
            float left = knbVar.getLeft();
            float top = knbVar.getTop();
            float measuredWidth = knbVar.getMeasuredWidth();
            float measuredHeight = knbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            qnb qnbVar = this.r;
            rectF.offset(qnbVar.getX(), qnbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Z1(f, rectF2, rectF, rectF3);
            knbVar.setAlpha(this.J);
            knbVar.setTranslationX((rectF3.left - knbVar.getLeft()) - qnbVar.getX());
            knbVar.setTranslationY((rectF3.top - knbVar.getTop()) - qnbVar.getY());
            tnb tnbVar = this.G;
            if (tnbVar != null && (cg8Var = tnbVar.f) != null) {
                cg8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            knbVar.setScaleX(rectF3.width() / knbVar.getMeasuredWidth());
            knbVar.setScaleY(rectF3.height() / knbVar.getMeasuredHeight());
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
            muc mucVar = this.K0;
            if (z2) {
                mucVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(a73.h).withEndAction(new imb(this, z, (byte) 2)).start();
                return;
            }
            mucVar.clearAnimation();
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
        hkb hkbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (hkbVar = this.L1) == null) {
            return;
        }
        hkbVar.f();
        this.L1.j |= this.w1.l0();
        hkb hkbVar2 = this.L1;
        ArrayList arrayList = hkbVar2.T0;
        if (arrayList == null) {
            hkbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        bnb bnbVar = this.w1;
        hkb hkbVar3 = this.L1;
        bnbVar.k0(hkbVar3.T0, false, false, false, false, hkbVar3);
        hkb hkbVar4 = this.L1;
        if (!hkbVar4.K) {
            hkbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        hkb hkbVar5 = this.L1;
        boolean z = hkbVar5.K;
        boolean D = hkbVar5.D();
        this.L1.T0 = new ArrayList();
        bnb bnbVar2 = this.w1;
        hkb hkbVar6 = this.L1;
        Bitmap k0 = bnbVar2.k0(hkbVar6.T0, true, false, false, !z, hkbVar6);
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
        hkb hkbVar7 = this.L1;
        hkbVar7.P0 = null;
        hkbVar7.R0 = null;
        hkbVar7.Q0 = null;
        int i = this.c;
        uf4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        hkb hkbVar8 = this.L1;
        hkbVar7.P0 = uf4.M(fu5.W(k0, compressFormat, hkbVar8.i0, hkbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        hkb hkbVar9 = this.L1;
        if (hkbVar9.u) {
            File file4 = hkbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                hkbVar9 = this.L1;
                hkbVar9.Y0 = null;
            }
            long j = hkbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = hkbVar9.x0;
                if (drawable == null) {
                    drawable = cx8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = hkb.w(i, "webp");
                    hkb hkbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(hkbVar10.i0, hkbVar10.j0, Bitmap.Config.ARGB_8888);
                    hkb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            zf4.g(e2, true);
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
        hkb hkbVar11 = this.L1;
        if (hkbVar11.u) {
            File file5 = hkbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                hkbVar11 = this.L1;
                hkbVar11.X0 = null;
            }
            if (hkbVar11.u && hkbVar11.K) {
                int i2 = hkbVar11.k0;
                int i3 = hkbVar11.l0;
                pb7 j0 = this.w1.j0();
                if (j0 != null) {
                    jb7 jb7Var = j0.t0;
                    if (jb7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((jb7Var.getChildAt(0) instanceof yd2) && (photoImage = ((yd2) jb7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.L1.X0 = hkb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        zf4.g(e4, true);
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
            bnb bnbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            hkb hkbVar12 = this.L1;
            int i8 = hkbVar12.i0;
            Bitmap k02 = bnbVar3.k0(arrayList2, false, true, false, false, hkbVar12);
            hkb hkbVar13 = this.L1;
            uf4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            hkb hkbVar14 = this.L1;
            hkbVar13.R0 = uf4.M(fu5.W(k02, compressFormat2, hkbVar14.i0, hkbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.p0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            hkb hkbVar15 = this.L1;
            uf4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            hkb hkbVar16 = this.L1;
            hkbVar15.Q0 = uf4.M(fu5.W(blurBitmap, compressFormat3, hkbVar16.i0, hkbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        eid eidVar = this.W0;
        if (eidVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            gmb gmbVar = new gmb(this, (byte) 29);
            this.f2 = gmbVar;
            bm.h3(gmbVar, 2000L);
            return;
        }
        if (eidVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            eidVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                eidVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(eidVar, (Property<eid, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new uma((byte) 4, this, z));
            this.g2.start();
            if (z) {
                rmb rmbVar = new rmb(this, (byte) 0);
                this.f2 = rmbVar;
                bm.h3(rmbVar, 2000L);
            }
        }
    }

    public final void k() {
        hkb hkbVar;
        if (this.w1 == null || (hkbVar = this.L1) == null || !hkbVar.u) {
            return;
        }
        File file = hkbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            hkbVar = this.L1;
            hkbVar.W0 = null;
        }
        hkbVar.W0 = hkb.w(this.c, "webp");
        bnb bnbVar = this.w1;
        hkb hkbVar2 = this.L1;
        Bitmap k0 = bnbVar.k0(hkbVar2.T0, false, false, true, this.P1 != 1, hkbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            bmbVar.dismiss();
            this.r0 = null;
        }
        bmb bmbVar2 = new bmb(this.b, 86400, this.a);
        bmbVar2.L0();
        bmbVar2.N0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? pk7.u1(this.c).l1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        bmbVar2.M0(inputPeer);
        bmbVar2.v1 = this.N;
        bmbVar2.K1 = new hmb(this, (byte) 19);
        bmbVar2.A0(false);
        bmbVar2.J0(1);
        bmbVar2.H0(false);
        bmbVar2.M1 = new hmb(this, (byte) 20);
        bmbVar2.J1 = new mmb(this, (byte) 12);
        this.r0 = bmbVar2;
        bmbVar2.show();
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
        inb inbVar;
        float f2;
        int i2;
        jnb jnbVar;
        int i3;
        float f3;
        hkb hkbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        bj8 bj8Var;
        zi8 zi8Var;
        ImageView imageView2;
        int i6;
        hkb hkbVar2;
        bnb bnbVar;
        bnb bnbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        onb onbVar = this.d1;
        if (i != -1 && onbVar != null && onbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        xxa xxaVar = this.q0;
        m5c m5cVar = this.a1;
        it3 it3Var = this.f1;
        lo4 lo4Var = this.o0;
        k91 k91Var = this.k1;
        fd9 fd9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                lo4Var.setVisibility(0);
                onbVar.setVisibility(0);
                bnb bnbVar3 = this.w1;
                if (bnbVar3 != null) {
                    bnbVar3.w0(null);
                }
                it3Var.setVisibility(0);
                hkb hkbVar3 = this.L1;
                if (hkbVar3 == null || !hkbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                xxaVar.setVisibility(0);
                if (this.P1 == 1) {
                    fd9Var.setVisibility(0);
                    k91Var.setVisibility(0);
                } else {
                    hkb hkbVar4 = this.L1;
                    if (hkbVar4 != null && !TextUtils.isEmpty(hkbVar4.y)) {
                        fd9Var.setVisibility(8);
                        k91Var.setVisibility(0);
                    }
                }
                m5cVar.setVisibility(0);
            }
            if (i == 0 && (bnbVar2 = this.w1) != null) {
                bnbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (bnbVar = this.w1) != null) {
                bnbVar.E0.setLayerType(2, null);
            }
            bnb bnbVar4 = this.w1;
            if (bnbVar4 != null) {
                bnbVar4.r1.b(i != 0);
            }
            onbVar.M.b(i != -1);
            b41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            hj8 hj8Var = this.D1;
            if (hj8Var != null) {
                hj8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            wnb wnbVar = this.n;
            nnb nnbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    inb inbVar2 = new inb(this, activity, nnbVar);
                    this.s1 = inbVar2;
                    wnbVar.addView(inbVar2.d);
                    wnbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                hkb hkbVar5 = this.L1;
                if (hkbVar5 != null) {
                    this.s1.setEntry(hkbVar5);
                }
            } else if (i7 == 3) {
                nnbVar.a();
                inb inbVar3 = this.s1;
                if (inbVar3 != null) {
                    inbVar3.a.setCropEditorDrawing(inbVar3);
                    inbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    jnb jnbVar2 = new jnb(this, activity, nnbVar);
                    this.t1 = jnbVar2;
                    wnbVar.addView(jnbVar2.e);
                    wnbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                nnbVar.a();
                jnb jnbVar3 = this.t1;
                if (jnbVar3 != null) {
                    jnbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        jj8 jj8Var = this.C1;
        boolean z4 = jj8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            jj8 jj8Var2 = this.C1;
            this.w2 = jj8Var2;
            FrameLayout toolsView = jj8Var2 != null ? jj8Var2.getToolsView() : null;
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
            if (i7 == 1 && jj8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(jj8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(lo4Var, (Property<lo4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(lo4Var, (Property<lo4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -bm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, bm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f)));
                }
                inbVar = this.s1;
                if (inbVar == null) {
                    j63 j63Var = inbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var, (Property<j63, Float>) property5, 0.0f, 1.0f));
                        j63 j63Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var2, (Property<j63, Float>) property6, bm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, bm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new nmb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(j63Var, (Property<j63, Float>) property7, 1.0f, 0.0f));
                            j63 j63Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(j63Var3, (Property<j63, Float>) property8, f, bm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, bm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new nmb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                jnbVar = this.t1;
                if (jnbVar != null) {
                    j63 j63Var4 = jnbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var4, (Property<j63, Float>) property9, fArr));
                        j63 j63Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = bm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var5, (Property<j63, Float>) property10, fArr2));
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
                        ofFloat3.addUpdateListener(new nmb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var4, (Property<j63, Float>) property11, fArr6));
                        j63 j63Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = bm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(j63Var6, (Property<j63, Float>) property12, fArr7));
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
                        ofFloat4.addUpdateListener(new nmb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((hkbVar = this.L1) == null || TextUtils.isEmpty(hkbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (hkbVar2 = this.L1) != null && hkbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property13, fArr12));
                        knb knbVar = this.i0;
                        if (i == i4) {
                            knbVar.setPivotY(knbVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            knbVar.setPivotY(knbVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            knbVar.setPivotY(f);
                            i5 = m5cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (knbVar.getHeight() - ((int) knbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(knbVar, (Property<knb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(knbVar, (Property<knb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(knbVar, (Property<knb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        bj8Var = this.G1;
                        if (bj8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(bj8Var, (Property<bj8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        zi8Var = this.F1;
                        if (zi8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(zi8Var, (Property<zi8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(onbVar, (Property<onb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        lnb lnbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(lnbVar, (Property<lnb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(lnbVar, (Property<lnb, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + onbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new anb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (m5cVar != null) {
                            hkb hkbVar6 = this.L1;
                            boolean z5 = (hkbVar6 == null || !hkbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (m5cVar.k0 != z5 || !z2) {
                                m5cVar.k0 = z5;
                                if (!z2) {
                                    m5cVar.j0.g(z5, true);
                                }
                                m5cVar.invalidate();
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
                        this.s2.setInterpolator(a73.h);
                        this.s2.addListener(new qx0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((hkbVar = this.L1) == null || TextUtils.isEmpty(hkbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property13, fArr122));
                knb knbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(knbVar2, (Property<knb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(knbVar2, (Property<knb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                bj8Var = this.G1;
                if (bj8Var != null) {
                }
                zi8Var = this.F1;
                if (zi8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(onbVar, (Property<onb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                lnb lnbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(lnbVar2, (Property<lnb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(lnbVar2, (Property<lnb, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + onbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (m5cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        inbVar = this.s1;
        if (inbVar == null) {
        }
        jnbVar = this.t1;
        if (jnbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((hkbVar = this.L1) == null || TextUtils.isEmpty(hkbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property132, fArr1222));
        knb knbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(knbVar22, (Property<knb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(knbVar22, (Property<knb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        bj8Var = this.G1;
        if (bj8Var != null) {
        }
        zi8Var = this.F1;
        if (zi8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(onbVar, (Property<onb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        lnb lnbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(lnbVar22, (Property<lnb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(lnbVar22, (Property<lnb, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + onbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(it3Var, (Property<it3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (m5cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        i96 i96Var = this.E;
        if (i96Var != null) {
            i96Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        cnb cnbVar;
        byte b = this.g0;
        on2 on2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !on2Var.e && !H(), z);
        mnb mnbVar = this.B0;
        boolean i = mnbVar.i();
        pn2 pn2Var = this.H0;
        pn2Var.setSelected(i);
        c0(this.o0, on2Var == null || !on2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || on2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (cnbVar = this.C0) == null || !cnbVar.a || on2Var.e || mnbVar.i()) ? false : true, z);
        c0(pn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || on2Var.e) ? false : true, z);
        c0(this.I0, on2Var.e, z);
        this.P0.e(z, mnbVar.i() ? mnbVar.getFilledProgress() : 0.0f);
        boolean z3 = on2Var.e;
        in5 in5Var = this.o1;
        if (z3) {
            in5Var.x();
        } else {
            in5Var.f(true);
        }
        f(this.b2, z);
        bm.T3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        bm.T3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = pk7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = pk7.e1().getFloat("frontflash_warmth", 0.9f);
            no4 no4Var = this.s;
            no4Var.o = f;
            no4Var.n = no4.f(f);
            no4Var.g();
            no4Var.p = pk7.e1().getFloat("frontflash_intensity", 1.0f);
            no4Var.i();
        }
    }

    public final void n0() {
        p6c p6cVar = this.I0;
        p6cVar.setTranslationX(-0.0f);
        float alpha = (p6cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        q6c q6cVar = this.G0;
        q6cVar.setTranslationX(-alpha);
        float alpha2 = (q6cVar.getAlpha() * bm.M(46.0f)) + alpha;
        pn2 pn2Var = this.H0;
        pn2Var.setTranslationX(-alpha2);
        float alpha3 = (pn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        p6c p6cVar2 = this.F0;
        p6cVar2.setTranslationX(-alpha3);
        float alpha4 = (p6cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        lo4 lo4Var = this.o0;
        lo4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((lo4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        cnb cnbVar = this.C0;
        if (cnbVar == null || cnbVar.getTextureView() == null) {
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
        cd9 cd9Var = this.i1;
        if (cd9Var != null) {
            int[] iArr = cd9Var.e;
            hkb hkbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (hkbVar == null || !hkbVar.y0) ? 0 : iArr[0] - 1;
                cd9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (hkbVar != null && hkbVar.y0) {
                i = iArr[0];
            }
            cd9Var.L(i);
            cd9 cd9Var2 = this.i1;
            if (cd9Var2 != null) {
                cd9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            bmb bmbVar = this.r0;
            if (bmbVar != null) {
                bmbVar.dismiss();
                this.r0 = null;
            }
            hkb hkbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (hkbVar != null && !hkbVar.h) {
                if ((this.w && hkbVar.g) || hkbVar.b != 0) {
                    hkbVar.j = false;
                }
                hkbVar.i(false);
            }
            this.L1 = null;
            zpc zpcVar = this.S;
            nnb nnbVar = this.Y0;
            if (zpcVar == null || nnbVar == null) {
                if (nnbVar != null && !z) {
                    nnbVar.set(null);
                }
                e(0.0f, z, new gmb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                wy4.a().c(this.A2);
                int i = this.c;
                xw7.f(i).n(this, xw7.G5);
                xw7.f(i).n(this, xw7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            ctc ctcVar = nnbVar.E;
            if (ctcVar != null) {
                ctcVar.f0();
                nnbVar.E.l0();
                nnbVar.E = null;
            }
            ctc ctcVar2 = nnbVar.y;
            if (ctcVar2 != null) {
                j = ctcVar2.S();
                nnbVar.y.f0();
                nnbVar.y.l0();
                nnbVar.y = null;
            }
            ctc ctcVar3 = nnbVar.e;
            if (ctcVar3 != null) {
                j = ctcVar3.S();
                nnbVar.e.f0();
                nnbVar.e.l0();
                nnbVar.e = null;
            }
            zpcVar.a(Long.valueOf(j), new imb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        gmb gmbVar = new gmb(this, (byte) 3);
        bnb bnbVar = this.w1;
        hkb hkbVar = this.L1;
        if (bnbVar == null || hkbVar == null) {
            gmbVar.run();
            return;
        }
        hkbVar.f();
        boolean l0 = bnbVar.l0();
        boolean z = bnbVar.p0.getPainting().E;
        Utilities.g.b(new yga(this, bnbVar, hkbVar.i0, hkbVar.j0, hkbVar, z, l0, gmbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new cnb(this, activity, pk7.e1().getBoolean("stories_camera", false));
        tg9 tg9Var = this.P0;
        if (tg9Var != null) {
            tg9Var.h0 = 0.0f;
            tg9Var.i0.f(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new mmb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (pk7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.x();
            pk7.e1().edit().putInt("storyhint2", pk7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!cv3.g0(this.C0.getContext()) || !pk7.e1().getBoolean("dualcam", cv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && pk7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.x();
        }
        rd1 rd1Var = this.D0;
        if (rd1Var == null) {
            rd1Var = new rd1(activity, new hmb(this, (byte) 4));
            this.D0 = rd1Var;
        }
        rd1Var.a(this.C0);
        x4a x4aVar = this.E0;
        if (x4aVar != null) {
            mnb mnbVar = this.B0;
            Object blurRenderNode = mnbVar.getBlurRenderNode();
            x4aVar.G = mnbVar;
            x4aVar.H = blurRenderNode;
            x4aVar.invalidate();
        }
    }

    public final boolean q0() {
        cnb cnbVar;
        if ((!this.Q1 && !this.R1) || (cnbVar = this.C0) == null || !cnbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        hkb hkbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (hkbVar = this.L1) == null) {
            return;
        }
        boolean z = hkbVar.K;
        byte b = 1;
        nnb nnbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (hkbVar.Z0 == null) {
                q = nnbVar.getPhotoBitmap();
            } else {
                mmb mmbVar = new mmb(this, (byte) 4);
                Point point = bm.q;
                q = hkb.q(mmbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            bsc textureView = nnbVar.getTextureView();
            int orientation = nnbVar.getOrientation();
            hkb hkbVar2 = this.L1;
            jj8 jj8Var = new jj8(this.b, textureView, bitmap, null, orientation, hkbVar2 != null ? hkbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = jj8Var;
            this.r.addView(jj8Var);
            hj8 hj8Var = this.D1;
            if (hj8Var != null) {
                hj8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            nnbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            zi8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            knb knbVar = this.i0;
            if (blurControl != null) {
                knbVar.addView(blurControl);
            }
            bj8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                knbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new omb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new omb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        oy4 oy4Var = this.N0;
        mnb mnbVar = this.B0;
        if (oy4Var != null) {
            boolean z2 = mnbVar != null && mnbVar.i();
            oy4 oy4Var2 = this.N0;
            if (z2 == oy4Var2.Q) {
                return;
            } else {
                oy4Var = oy4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (oy4Var != null) {
            v();
        }
        oy4 oy4Var3 = new oy4(this, this.c, this.b, this.a, this.n2, z, !z, mnbVar != null && mnbVar.i());
        this.N0 = oy4Var3;
        oy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(mnbVar.i());
        this.N0.setMaxCount(Math.min(10, kn2.b() - mnbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new gmb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new xq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new to6(this, b));
        bc6 bc6Var = this.m2;
        if (bc6Var != null) {
            r32 r32Var = this.N0.e;
            r32Var.B = bc6Var;
            r32Var.k0();
        }
        this.n.addView(this.N0, n6f.e(-1, -1, xw7.D1));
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
        hkb hkbVar;
        nnb nnbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ml9 renderView;
        knb knbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        nnb nnbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = nnbVar2.getPaintSize();
        hkb hkbVar2 = this.L1;
        Bitmap decodeFile = (hkbVar2 == null || !(hkbVar2.c || hkbVar2.g || this.I1 != null) || (file2 = hkbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        hkb hkbVar3 = this.L1;
        boolean z6 = false;
        if (hkbVar3 == null || (!(hkbVar3.c || hkbVar3.g || this.I1 != null) || (file = hkbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                knb knbVar2 = this.i0;
                int measuredWidth = knbVar2.getMeasuredWidth();
                int measuredHeight = knbVar2.getMeasuredHeight();
                hkbVar = this.L1;
                if (hkbVar != null || hkbVar.M) {
                    nnbVar = nnbVar2;
                    z2 = false;
                } else {
                    nnbVar = nnbVar2;
                    z2 = true;
                }
                File file3 = hkbVar != null ? null : hkbVar.L;
                if (hkbVar == null && hkbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (hkbVar != null || hkbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = nnbVar.getOrientation();
                hkb hkbVar4 = this.L1;
                ArrayList arrayList = hkbVar4 != null ? hkbVar4.T0 : null;
                ov6 ov6Var = new ov6();
                v10 v10Var = this.t0;
                nnb nnbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                bnb bnbVar = new bnb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, hkbVar4, measuredWidth, measuredHeight, ov6Var, this.s0, this.a, v10Var, nnbVar3);
                this.w1 = bnbVar;
                hkb hkbVar5 = this.L1;
                bnbVar.setHasAudio(hkbVar5 == null && hkbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    knbVar = knbVar2;
                    knbVar.addView(this.x1);
                } else {
                    knbVar = knbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    knbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    knbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    knbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    knbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new gmb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new gmb(this, (byte) 14));
                bnb bnbVar2 = this.w1;
                bnbVar2.s0.setVisibility(0);
                bnbVar2.p0.setVisibility(0);
                bnbVar2.q0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        knb knbVar22 = this.i0;
        int measuredWidth2 = knbVar22.getMeasuredWidth();
        int measuredHeight2 = knbVar22.getMeasuredHeight();
        hkbVar = this.L1;
        if (hkbVar != null) {
        }
        nnbVar = nnbVar2;
        z2 = false;
        if (hkbVar != null) {
        }
        if (hkbVar == null) {
        }
        z3 = false;
        if (hkbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = nnbVar.getOrientation();
        hkb hkbVar42 = this.L1;
        ArrayList arrayList2 = hkbVar42 != null ? hkbVar42.T0 : null;
        ov6 ov6Var2 = new ov6();
        v10 v10Var2 = this.t0;
        nnb nnbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        bnb bnbVar3 = new bnb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, hkbVar42, measuredWidth2, measuredHeight2, ov6Var2, this.s0, this.a, v10Var2, nnbVar32);
        this.w1 = bnbVar3;
        hkb hkbVar52 = this.L1;
        bnbVar3.setHasAudio(hkbVar52 == null && hkbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new gmb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new gmb(this, (byte) 14));
        bnb bnbVar22 = this.w1;
        bnbVar22.s0.setVisibility(0);
        bnbVar22.p0.setVisibility(0);
        bnbVar22.q0.setVisibility(0);
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((n99) rd1Var.h);
            this.D0 = null;
            mnb mnbVar = this.B0;
            if (mnbVar != null) {
                mnbVar.c.b(null);
            }
        }
        x4a x4aVar = this.E0;
        if (x4aVar != null) {
            x4aVar.G = null;
            x4aVar.H = null;
            x4aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new gmb(this, (byte) 9));
                return;
            }
            b0(new gmb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.F2(this.C0);
            mnb mnbVar2 = this.B0;
            if (mnbVar2 != null) {
                mnbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        oy4 oy4Var = this.N0;
        if (oy4Var == null) {
            return;
        }
        this.n.removeView(oy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        l1b l1bVar = this.p2;
        if (l1bVar != null) {
            l1bVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        jj8 jj8Var = this.C1;
        if (jj8Var == null) {
            return;
        }
        jj8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        knb knbVar = this.i0;
        if (textureView != null) {
            knbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        zi8 zi8Var = this.F1;
        if (zi8Var != null) {
            knbVar.removeView(zi8Var);
            this.F1 = null;
        }
        bj8 bj8Var = this.G1;
        if (bj8Var != null) {
            knbVar.removeView(bj8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        bnb bnbVar = this.w1;
        if (bnbVar != null) {
            bnbVar.s0.removeAllViews();
            bnb bnbVar2 = this.w1;
            qd1 qd1Var = bnbVar2.N1;
            if (qd1Var != null) {
                qd1Var.b.e();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            bnbVar2.p0.h();
            bnbVar2.s0.setVisibility(8);
            bnbVar2.r0.setVisibility(8);
            bnbVar2.f0.postRunnable(new ft6((byte) 11));
            a78 a78Var = bnbVar2.R1;
            if (a78Var != null) {
                a78Var.dismiss();
            }
            dp2 dp2Var = bnbVar2.w1;
            if (dp2Var != null) {
                dp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ml9 ml9Var = this.x1;
            knb knbVar = this.i0;
            if (ml9Var != null) {
                knbVar.removeView(ml9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                knbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                knbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                knbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                knbVar.removeView(view4);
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
