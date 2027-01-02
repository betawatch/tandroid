// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vb5 extends ny0 implements fq7, VoIPService.StateListener, s84 {
    public static vb5 r5;
    public static boolean s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public final ImageView A1;
    public final ArrayList A2;
    public final Paint A3;
    public GradientDrawable A4;
    public final ImageView B1;
    public int B2;
    public final Paint B3;
    public final int[] B4;
    public o59 C1;
    public final n39 C2;
    public final ub5[] C3;
    public final ga5 C4;
    public final eb5 D1;
    public final n39 D2;
    public float D3;
    public boolean D4;
    public final xo E1;
    public boolean E2;
    public ub5 E3;
    public boolean E4;
    public final m62 F1;
    public final yl0 F2;
    public ub5 F3;
    public RenderNode F4;
    public final kz0 G1;
    public final yl0 G2;
    public long G3;
    public float G4;
    public final qb5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final mx I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final nj J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final pa5 K4;
    public final w8 L1;
    public final Matrix L2;
    public int L3;
    public zd5 L4;
    public final nka M1;
    public final Paint M2;
    public float M3;
    public bc5 M4;
    public final fb5 N1;
    public float N2;
    public int N3;
    public uc5 N4;
    public final nka O1;
    public float O2;
    public boolean O3;
    public zb5 O4;
    public final lb5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final pe4 Q1;
    public r2c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public jlb R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public jc2 S2;
    public final ha5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final wb T3;
    public cb5 T4;
    public final oc5 U1;
    public final String U2;
    public final ta5 U3;
    public int U4;
    public final int V1;
    public final rb5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final fa5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final w8 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public jp5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public gb5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final m5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final pv d4;
    public int d5;
    public zh5 e2;
    public final c8 e3;
    public final a89 e4;
    public int e5;
    public zh5 f2;
    public final c8 f3;
    public final sd5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final ac5 g4;
    public int g5;
    public jb5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final da6 i3;
    public final af1 i4;
    public int i5;
    public v j2;
    public final fa6 j3;
    public boolean j4;
    public int j5;
    public final ja5 k1;
    public boolean k2;
    public final ca6 k3;
    public final ArrayList k4;
    public final bi4 k5;
    public final z95 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final l5 m1;
    public boolean m2;
    public final c8 m3;
    public final m95 m4;
    public Integer m5;
    public final da5 n1;
    public boolean n2;
    public final c8 n3;
    public final zq3 n4;
    public final wn0 n5;
    public final ivf o1;
    public final RectF o2;
    public final c8 o3;
    public final yn3 o4;
    public final wn0 o5;
    public final ivf p1;
    public boolean p2;
    public final c8 p3;
    public final m95 p4;
    public final t84 p5;
    public final ivf q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final wn0 q5;
    public final ivf r1;
    public float r2;
    public final c8 r3;
    public final la5 r4;
    public final ivf s1;
    public ua5 s2;
    public final c8 s3;
    public final ia5 s4;
    public final ivf t1;
    public ylc t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final ivf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final ti1 v1;
    public final Paint v2;
    public final vbg v3;
    public final n39 v4;
    public final Paint w1;
    public final ArrayList w2;
    public m95 w3;
    public byte w4;
    public final c6 x1;
    public final ArrayList x2;
    public kf5 x3;
    public boolean x4;
    public final oa5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final na5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public vb5(final LaunchActivity launchActivity, l5 l5Var, jc2 jc2Var, jlb jlbVar, r2c r2cVar, boolean z, String str) {
        super((ave) null, (Context) launchActivity, true, true);
        final LaunchActivity launchActivity2;
        jlb jlbVar2;
        ConferenceCall conferenceCall;
        this.w1 = new Paint(1);
        this.b2 = new UndoView[2];
        this.i2 = new ArrayList();
        this.o2 = new RectF();
        this.v2 = new Paint(1);
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.v3 = new vbg(new m95(this, (byte) 7));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new ub5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new af1();
        this.k4 = new ArrayList();
        this.m4 = new m95(this, b);
        this.n4 = new zq3(this, (byte) 17);
        this.o4 = new yn3((byte) 11);
        this.p4 = new m95(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        byte b2 = 1;
        this.k5 = new bi4(this, b2);
        q33 q33Var = q33.f;
        this.n5 = new wn0(2, this, q33Var, 350L);
        this.o5 = new wn0(3, this, q33Var, 220L, true);
        this.p5 = new t84(4, this, q33Var, 350L);
        this.q5 = new wn0(5, this, q33Var, 350L);
        pm.T(getWindow());
        this.T0 = true;
        this.m1 = l5Var;
        this.S2 = jc2Var;
        this.Q2 = r2cVar;
        this.R2 = jlbVar;
        this.U2 = str;
        this.a = l5Var.a;
        this.T2 = z;
        this.K0 = new d53();
        this.R0 = true;
        this.S0 = true;
        this.V1 = rd7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new ka5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new pa5(this);
        setOnDismissListener(new r95(this, b));
        this.r0 = (byte) 75;
        qb5 qb5Var = new qb5(this, launchActivity);
        this.H1 = qb5Var;
        ug2 ug2Var = new ug2(true);
        int i = eve.Zg;
        ug2Var.b(eve.t0(i));
        ug2Var.d();
        kz0 kz0Var = new kz0(this, launchActivity, ug2Var, b2);
        this.G1 = kz0Var;
        kz0Var.setSubtitle("");
        kz0Var.getSubtitleTextView().setVisibility(0);
        kz0Var.w();
        kz0Var.getAdditionalSubtitleTextView().setPadding(pm.M(24.0f), 0, 0, 0);
        pm.V3(1.0f, kz0Var.getAdditionalSubtitleTextView(), this.l4, false);
        kz0Var.getAdditionalSubtitleTextView().setTextColor(eve.t0(i));
        int i2 = eve.Ug;
        fwe.l(kz0Var, 6, i2, null);
        kz0Var.setBackButtonImage(R.drawable.ic_ab_back);
        kz0Var.setOccupyStatusBar(false);
        kz0Var.setAllowOverlayTitle(false);
        int i3 = eve.Qg;
        fwe.l(kz0Var, 1, i3, null);
        fwe.l(kz0Var, 3, eve.t8, null);
        fwe.c(kz0Var, i3);
        fwe.l(kz0Var, 6, i2, null);
        kz0Var.setActionBarMenuOnItemClick(new wq1(this, launchActivity, (byte) 2));
        r2c groupCallPeer = r2cVar != null ? r2cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            umc umcVar = new umc();
            this.t2 = umcVar;
            umcVar.user_id = l5Var.e().e();
        } else if (groupCallPeer instanceof t2c) {
            qmc qmcVar = new qmc();
            this.t2 = qmcVar;
            qmcVar.channel_id = groupCallPeer.channel_id;
        } else if (groupCallPeer instanceof b3c) {
            umc umcVar2 = new umc();
            this.t2 = umcVar2;
            umcVar2.user_id = groupCallPeer.user_id;
        } else if (groupCallPeer instanceof x2c) {
            smc smcVar = new smc();
            this.t2 = smcVar;
            smcVar.chat_id = groupCallPeer.chat_id;
        }
        VoIPService.audioLevelsCallback = new n95(this, (byte) 2);
        l5Var.c().b(this, jq7.x2);
        l5Var.c().b(this, jq7.O0);
        l5Var.c().b(this, jq7.V);
        l5Var.c().b(this, jq7.w1);
        l5Var.c().b(this, jq7.C2);
        l5Var.c().b(this, jq7.G0);
        l5Var.c().b(this, jq7.l0);
        l5Var.c().b(this, 2);
        l5Var.c().b(this, jq7.A2);
        l5Var.c().b(this, jq7.z2);
        l5Var.c().b(this, jq7.Y3);
        jq7.e().b(this, jq7.W4);
        jq7.e().b(this, jq7.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        n39 n39Var = new n39(R.raw.voip_filled, pm.M(46.0f), pm.M(46.0f), true, null);
        this.C2 = n39Var;
        this.D2 = new n39(R.raw.hand_2, pm.M(46.0f), pm.M(46.0f), true, null);
        eb5 eb5Var = new eb5(this, launchActivity);
        this.D1 = eb5Var;
        this.b = eb5Var;
        eb5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (r2cVar != null) {
            nka nkaVar = new nka(launchActivity);
            this.M1 = nkaVar;
            nkaVar.setGravity(17);
            nkaVar.setTextColor(-1);
            nkaVar.setTypeface(pm.o());
            nkaVar.setTextSize(18);
            nkaVar.k(md6.L0(2131742781));
            this.b.addView(nkaVar, f2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            fb5 fb5Var = new fb5(this, launchActivity);
            this.N1 = fb5Var;
            fb5Var.setGravity(17);
            fb5Var.setTextColor(-1);
            fb5Var.setTypeface(pm.o());
            fb5Var.setTextSize(60);
            this.b.addView(fb5Var, f2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            nka nkaVar2 = new nka(launchActivity);
            this.O1 = nkaVar2;
            nkaVar2.setGravity(17);
            nkaVar2.setTextColor(-1);
            nkaVar2.setTypeface(pm.o());
            nkaVar2.setTextSize(18);
            this.b.addView(nkaVar2, f2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        mx mxVar = new mx(this, launchActivity);
        this.I1 = mxVar;
        byte b3 = 0;
        mxVar.setClipToPadding(false);
        mxVar.setClipChildren(false);
        lb5 lb5Var = new lb5(this);
        this.P1 = lb5Var;
        lb5Var.o = q33Var;
        lb5Var.d = (short) 350;
        lb5Var.c = (short) 350;
        lb5Var.e = (short) 350;
        lb5Var.C = false;
        mxVar.setItemAnimator(lb5Var);
        mxVar.setOnScrollListener(new ca5(this, (byte) 2));
        mxVar.setVerticalScrollBarEnabled(false);
        getContext();
        pe4 pe4Var = new pe4(t5 ? 6 : 2, mxVar);
        this.Q1 = pe4Var;
        mxVar.setLayoutManager(pe4Var);
        z95 z95Var = new z95(this, b3);
        this.l1 = z95Var;
        pe4Var.O = z95Var;
        mxVar.i(new ys(this, (byte) 9));
        pe4Var.W = false;
        this.b.addView(mxVar, f2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        mxVar.setAdapter(qb5Var);
        mxVar.setTopBottomSelectorRadius(13);
        fwe.I(eve.Ng, mxVar);
        mxVar.setOnItemClickListener(new st2((Object) this, (Object) launchActivity, (Object) jc2Var, (byte) 13));
        mxVar.setOnItemLongClickListener(new n95(this, (byte) 3));
        a89 a89Var = new a89(launchActivity);
        this.e4 = a89Var;
        this.b.addView(a89Var, f2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        sd5 sd5Var = new sd5(jc2Var, this.a, this);
        this.f4 = sd5Var;
        a89Var.setAdapter(sd5Var);
        z85 z85Var = new z85(6, false);
        a89Var.setLayoutManager(z85Var);
        final byte b4 = 1;
        z85Var.O = new z95(this, b4);
        a89Var.setOnItemClickListener(new o79(this) { // from class: l95
            public final /* synthetic */ vb5 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i5, View view) {
                byte b5 = b4;
                vb5 vb5Var = this.b;
                switch (b5) {
                    case 0:
                        zb5 zb5Var = (zb5) view;
                        if (zb5Var.getVideoParticipant() != null) {
                            vb5Var.R0(zb5Var.getVideoParticipant());
                            break;
                        } else {
                            vb5Var.R0(new kc2(zb5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bc5 bc5Var = (bc5) view;
                        if (bc5Var.getParticipant() != null) {
                            vb5Var.R0(bc5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        wb3 wb3Var = new wb3();
        wb3Var.C = false;
        wb3Var.o = q33Var;
        wb3Var.d = (short) 350;
        wb3Var.c = (short) 350;
        wb3Var.e = (short) 350;
        a89Var.setItemAnimator(new ba5(this));
        a89Var.setOnScrollListener(new ca5(this, (byte) 0));
        sd5Var.H(a89Var, false, false);
        a89Var.setVisibility(8);
        da5 da5Var = new da5(this, launchActivity);
        this.n1 = da5Var;
        int t0 = eve.t0(eve.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, pm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        yl0 yl0Var = new yl0(9);
        this.F2 = yl0Var;
        yl0 yl0Var2 = new yl0(12);
        this.G2 = yl0Var2;
        yl0Var.a = pm.M(62.0f) * 0.45454547f;
        yl0Var.b = pm.M(72.0f) * 0.45454547f;
        yl0Var.b();
        yl0Var2.a = pm.M(65.0f) * 0.45454547f;
        yl0Var2.b = pm.M(75.0f) * 0.45454547f;
        yl0Var2.b();
        int i5 = eve.rh;
        yl0Var.d.setColor(im2.p(eve.t0(i5), 38));
        yl0Var2.d.setColor(im2.p(eve.t0(i5), 76));
        ivf ivfVar = new ivf(launchActivity, 50.0f);
        this.r1 = ivfVar;
        ivfVar.setCheckable(true);
        ivfVar.setTextSize(12);
        da5Var.a(ivfVar);
        ivfVar.setOnClickListener(new k95(this, (byte) 8));
        ivf ivfVar2 = new ivf(launchActivity, 50.0f);
        this.q1 = ivfVar2;
        ivfVar2.setCheckable(true);
        ivfVar2.setTextSize(12);
        ivfVar2.d(false, false);
        ivfVar2.setCrossOffset(-pm.O(3.5f));
        ivfVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, md6.L0(2131742835), false, false);
        ivf ivfVar3 = new ivf(launchActivity, 50.0f);
        this.o1 = ivfVar3;
        ivfVar3.setCheckable(true);
        ivfVar3.setTextSize(12);
        ivfVar3.d(false, false);
        p39 p39Var = new p39(launchActivity);
        ivfVar3.addView(p39Var, f2i.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        n39 n39Var2 = new n39(R.raw.camera_flip, pm.M(24.0f), pm.M(24.0f), true, null);
        this.v4 = n39Var2;
        p39Var.setAnimation(n39Var2);
        ivfVar3.setOnClickListener(new k95(this, (byte) 11));
        da5Var.a(ivfVar3);
        ivf ivfVar4 = new ivf(launchActivity, 50.0f);
        this.p1 = ivfVar4;
        ivfVar4.setCheckable(true);
        ivfVar4.setTextSize(12);
        ivfVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        ivfVar4.addView(imageView, f2i.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        ivfVar4.setOnClickListener(new k95(this, (byte) 12));
        da5Var.a(ivfVar4);
        da5Var.a(ivfVar2);
        ivf ivfVar5 = new ivf(launchActivity, 50.0f);
        this.s1 = ivfVar5;
        ivfVar5.setTextSize(12);
        ivfVar5.c(R.drawable.calls_decline, -1, eve.t0(eve.mh), 0.3f, false, md6.L0(2131742710), false, false);
        final byte b5 = 1;
        ivfVar5.setOnClickListener(new View.OnClickListener(this) { // from class: q95
            public final /* synthetic */ vb5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                LaunchActivity launchActivity3 = launchActivity;
                vb5 vb5Var = this.b;
                switch (b6) {
                    case 0:
                        LaunchActivity launchActivity4 = vb5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            vb5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, jq7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                vb5Var.H1(true, false);
                                vb5Var.G1(false);
                                vb5Var.S2.B();
                                vb5Var.z0(true);
                                vb5Var.n1.requestLayout();
                                break;
                            } else {
                                vb5Var.b2[0].d(false, 1);
                                if (vb5Var.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    ua5 ua5Var = new ua5(vb5Var, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    vb5Var.s2 = ua5Var;
                                    ua5Var.setBottomPadding(vb5Var.b.getPaddingBottom());
                                    vb5Var.c.addView(vb5Var.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ha5 ha5Var = vb5Var.S3;
                        zq3 zq3Var = ha5Var.l0;
                        if (ha5Var.k0) {
                            pm.r(zq3Var);
                        }
                        pm.i3(zq3Var, 3000L);
                        ha5Var.k0 = true;
                        jc2 jc2Var2 = vb5Var.S2;
                        if (jc2Var2 != null && !jc2Var2.k()) {
                            vb5Var.A1();
                            vb5.h1(launchActivity3, new m95(vb5Var, (byte) 4), false, false);
                            break;
                        } else {
                            vb5Var.dismiss();
                            break;
                        }
                }
            }
        });
        ivf ivfVar6 = new ivf(launchActivity, 50.0f);
        this.t1 = ivfVar6;
        ivfVar6.setCheckable(true);
        ivfVar6.b(true, false);
        ivfVar6.setTextSize(12);
        ivfVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, md6.L0(2131742640), false, false);
        ti1 ti1Var = new ti1((byte) 2, launchActivity, this);
        this.v1 = ti1Var;
        ti1Var.setAnimation(n39Var);
        ti1Var.setScaleType(ImageView.ScaleType.CENTER);
        ivf ivfVar7 = new ivf(launchActivity, 50.0f);
        this.u1 = ivfVar7;
        ivfVar7.setDrawBackground(false);
        ivfVar7.setTextSize(12);
        ivfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        ivfVar7.addView(ti1Var, f2i.e(50, 50, 49));
        da5Var.a(ivfVar7);
        ivfVar7.setOnClickListener(new yc3(this));
        da5Var.a(ivfVar6);
        da5Var.a(ivfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(pm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(eve.t0(eve.xh));
        kz0Var.setAlpha(0.0f);
        kz0Var.getBackButton().setScaleX(0.9f);
        kz0Var.getBackButton().setScaleY(0.9f);
        kz0Var.getBackButton().setTranslationX(-pm.M(14.0f));
        kz0Var.getTitleTextView().setTranslationY(pm.M(23.0f));
        kz0Var.getSubtitleTextView().setTranslationY(pm.M(20.0f));
        kz0Var.getAdditionalSubtitleTextView().setTranslationY(pm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (t6) null, eve.t0(i3));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(md6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new n95(this, (byte) 5));
        int i6 = eve.Rg;
        fwe.Q(t7Var, eve.c0(eve.t0(i6), 6), null, fwe.M(i6));
        t7Var.setOnClickListener(new k95(this, (byte) 0));
        t7Var.P(eve.t0(i3), false);
        t7Var.P(eve.t0(i3), true);
        t7 t7Var2 = new t7(launchActivity, (t6) null, eve.t0(i3));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(md6.L0(2131754803));
        fwe.Q(t7Var2, eve.c0(eve.t0(i6), 6), null, fwe.M(i6));
        t7Var2.setOnClickListener(new k95(this, (byte) 1));
        t7 t7Var3 = new t7(launchActivity, (t6) null, eve.t0(i3));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(md6.L0(2131754803));
        fwe.Q(t7Var3, eve.c0(eve.t0(i6), 6), null, fwe.M(i6));
        t7Var3.setOnClickListener(new k95(this, (byte) 2));
        fa5 fa5Var = new fa5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = fa5Var;
        m62 m62Var = new m62(launchActivity, (byte) 9);
        this.F1 = m62Var;
        m62Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        w8 w8Var = new w8(this, getContext());
        this.X2 = w8Var;
        fwe.X(w8Var, i3, this.K0);
        w8Var.setTextSize(1, 11.0f);
        w8Var.setText(md6.L0(2131742820));
        w8Var.setMaxLines(1);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        r2c r2cVar2 = groupCallPeer;
        w8Var.setPadding(pm.M(8.0f), pm.M(0.0f), pm.M(8.0f), pm.M(0.0f));
        if (!e1()) {
            w8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(fa5Var, f2i.l(1.0f, 0, -2));
        linearLayout.addView(w8Var, f2i.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(m62Var, f2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, f2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(kz0Var, f2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, f2i.o(48, 48));
        linearLayout2.addView(t7Var2, f2i.o(48, 48));
        linearLayout2.addView(t7Var, f2i.o(48, 48));
        this.b.addView(linearLayout2, f2i.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        fwe.h(eve.P5, null, view);
        this.b.addView(view, f2i.c(1.0f, -1));
        for (int i7 = 0; i7 < 2; i7++) {
            this.b2[i7] = new is1((byte) 2, launchActivity, this);
            this.b2[i7].setAdditionalTranslationY(pm.M(10.0f));
            this.b2[i7].setTranslationZ(pm.M(5.0f));
            this.b.addView(this.b2[i7], f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        m5 m5Var = new m5(launchActivity, true);
        this.c2 = m5Var;
        m5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(m5Var, pm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i8 = eve.Ng;
        fwe.Q(m5Var, eve.W(eve.t0(i8), 6, 6), null, fwe.M(i8));
        t7 t7Var4 = this.a3;
        byte b6 = 3;
        byte b7 = 1;
        byte b8 = 17;
        c8 d = t7Var4.d(1, 0, null, md6.L0(2131742747), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, md6.L0(2131742700), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i9 = eve.fh;
        d.setCheckColor(i9);
        d.d(eve.t0(i9), eve.t0(i9));
        d2.setCheckColor(i9);
        d2.d(eve.t0(i9), eve.t0(i9));
        Paint paint3 = new Paint(1);
        paint3.setColor(eve.t0(eve.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, md6.L0(2131742745), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, md6.L0(2131742628), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        da6 da6Var = new da6(ca6.a());
        this.i3 = da6Var;
        c8 f3 = this.a3.f(da6Var, md6.L0(2131744729), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(md6.L0(ca6.a() ? 2131744727 : 2131744728));
        f3.getRightIcon().setBackground(eve.c0(eve.t0(i8), 1));
        int i10 = (md6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = md6.a0;
        rightIcon.setLayoutParams(f2i.d(40, 40.0f, i10, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(im2.f(0.3f, eve.t0(eve.Pg), -16777216));
        boolean z3 = md6.a0;
        FrameLayout.LayoutParams d3 = f2i.d(-1, 28.0f, i10, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i11 = 0; i11 < 2; i11++) {
            View view3 = viewArr[i11];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = md6.a0 ? pm.M(60.0f) : 0;
                layoutParams.rightMargin = md6.a0 ? 0 : pm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(md6.L0(2131744700));
        this.h3.getRightIcon().setOnClickListener(new k95(this, b6));
        TextView b9 = this.a3.b(im2.f(0.3f, eve.t0(eve.Pg), -16777216));
        this.u3 = b9;
        ((ViewGroup.MarginLayoutParams) b9.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b9.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, md6.L0(lc2.W(this.R2) ? 2131742831 : 2131742730), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, md6.L0(2131742731), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        c8 e = this.a3.e(3, R.drawable.msg_link, md6.L0(2131742683));
        this.d3 = e;
        rb5 rb5Var = new rb5();
        this.V2 = rb5Var;
        c8 e2 = this.a3.e(9, R.drawable.msg_screencast, md6.L0(2131742782));
        this.n3 = e2;
        c8 f6 = this.a3.f(rb5Var, md6.L0(2131742694), 5, true, 0);
        this.m3 = f6;
        rb5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, md6.L0(2131742830));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, md6.L0(2131742832));
        this.s3 = e4;
        byte b10 = 4;
        c8 e5 = this.a3.e(4, R.drawable.msg_cancel, md6.L0(c1() ? 2131742725 : lc2.W(this.R2) ? 2131742827 : 2131742726));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(eve.t0(eve.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i12 = eve.Qg;
        e3.d(eve.t0(i12), eve.t0(i12));
        e4.d(eve.t0(i12), eve.t0(i12));
        this.f3.d(eve.t0(i12), eve.t0(i12));
        this.g3.d(eve.t0(i12), eve.t0(i12));
        v1(this.h3, eve.t0(i12));
        int i13 = eve.eh;
        e5.d(eve.t0(i13), eve.t0(i13));
        e.d(eve.t0(i12), eve.t0(i12));
        f4.d(eve.t0(i12), eve.t0(i12));
        f5.d(eve.t0(i12), eve.t0(i12));
        f6.d(eve.t0(i12), eve.t0(i12));
        e2.d(eve.t0(i12), eve.t0(i12));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new jb5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new k95(this, b10));
        pv pvVar = new pv((byte) 24, (Context) launchActivity, (Object) this);
        this.d4 = pvVar;
        ga5 ga5Var = new ga5(this);
        this.C4 = ga5Var;
        final byte b11 = 0;
        pvVar.setClipToPadding(false);
        ga5Var.C = false;
        ga5Var.o = q33.f;
        ga5Var.d = (short) 350;
        ga5Var.c = (short) 350;
        ga5Var.e = (short) 350;
        pvVar.setItemAnimator(ga5Var);
        pvVar.setOnScrollListener(new ca5(this, b7));
        pvVar.setClipChildren(false);
        h66 h66Var = new h66();
        h66Var.i1(0);
        pvVar.setLayoutManager(h66Var);
        ac5 ac5Var = new ac5(jc2Var, this.a, this);
        this.g4 = ac5Var;
        pvVar.setAdapter(ac5Var);
        ac5Var.F(pvVar, false);
        pvVar.setOnItemClickListener(new o79(this) { // from class: l95
            public final /* synthetic */ vb5 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i52, View view4) {
                byte b52 = b11;
                vb5 vb5Var = this.b;
                switch (b52) {
                    case 0:
                        zb5 zb5Var = (zb5) view4;
                        if (zb5Var.getVideoParticipant() != null) {
                            vb5Var.R0(zb5Var.getVideoParticipant());
                            break;
                        } else {
                            vb5Var.R0(new kc2(zb5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bc5 bc5Var = (bc5) view4;
                        if (bc5Var.getParticipant() != null) {
                            vb5Var.R0(bc5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        pvVar.setOnItemLongClickListener(new n95(this, b11));
        pvVar.setVisibility(8);
        pvVar.i(new ah3((byte) 6));
        byte b12 = 3;
        ha5 ha5Var = new ha5(this, launchActivity, this.I1, pvVar, this.Q3, this.S2, this);
        this.S3 = ha5Var;
        ha5Var.setClipChildren(false);
        ac5Var.E(this.Q3, ha5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, ha5Var);
        }
        ia5 ia5Var = new ia5(this, launchActivity);
        this.s4 = ia5Var;
        ja5 ja5Var = new ja5(this, launchActivity, this.G1, this.I1, ia5Var);
        this.k1 = ja5Var;
        ja5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ja5Var.setInvalidateWithParent(true);
        ia5Var.setProfileGalleryView(ja5Var);
        la5 la5Var = new la5(this, launchActivity);
        this.r4 = la5Var;
        la5Var.setVisibility(8);
        ja5Var.setVisibility(0);
        ja5Var.b(new sw(this, b7));
        wb wbVar = new wb((byte) 16, launchActivity, this);
        this.T3 = wbVar;
        this.b.addView(ha5Var);
        ha5Var.addView(pvVar, f2i.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, f2i.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, f2i.e(-1, 0, 83));
        oc5 oc5Var = new oc5(launchActivity);
        this.U1 = oc5Var;
        oc5Var.setDelegate(new ma5(this));
        oc5Var.setClickCellDelegate(new o53(this, b8));
        jc2 jc2Var2 = this.S2;
        if (jc2Var2 != null) {
            oc5Var.J0(this.m1.a, jc2Var2.h(false));
        }
        this.b.addView(oc5Var, f2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        fa6 fa6Var = new fa6(launchActivity);
        this.j3 = fa6Var;
        fa6Var.setOnContentHeightChanged(new m95(this, b7));
        this.b.addView(fa6Var, f2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new ca6(new aa5(this));
        xo xoVar = new xo(launchActivity, false, true, true);
        this.E1 = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, q33.h);
        xoVar.setTypeface(pm.o());
        this.b.addView(this.n1);
        na5 na5Var = new na5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = na5Var;
        na5Var.N = true;
        na5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        na5Var.getEditText().setLinkTextColor(-11683585);
        na5Var.setHint(md6.L0(2131743279));
        na5Var.getEditText().addTextChangedListener(new jx4(this, b12));
        na5Var.v();
        oa5 oa5Var = new oa5(this, launchActivity);
        this.y1 = oa5Var;
        this.b.addView(oa5Var, f2i.c(-1.0f, -1));
        c6 c6Var = new c6(launchActivity, (byte) 19);
        this.x1 = c6Var;
        c6Var.addView(na5Var, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        c6Var.addView(xoVar, f2i.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        xoVar.setTranslationY(-pm.M(20.0f));
        this.b.addView(c6Var, f2i.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i14 = eve.c6;
        fwe.R(imageView2, eve.d0(P(i14), 1, -1), null, fwe.M(i14), this.K0);
        int i15 = eve.Z6;
        ave aveVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView2, i15, aveVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new k95(this, (byte) 5));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        fwe.R(imageView3, eve.d0(P(i14), 1, -1), null, fwe.M(i14), this.K0);
        fwe.s(imageView3, eve.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new k95(this, (byte) 6));
        c6Var.addView(imageView2, f2i.e(48, 48, 85));
        c6Var.addView(imageView3, f2i.e(48, 48, 85));
        this.b.addView(wbVar);
        la5Var.addView(ja5Var, f2i.c(-1.0f, -1));
        la5Var.addView(ia5Var, f2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(la5Var, f2i.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (r2cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (lc2.T(this.R2) && (jlbVar2 = this.R2) != null && !jlbVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, f2i.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            gt7 gt7Var = new gt7(launchActivity);
            gt7Var.setTextColor(-1);
            gt7Var.setSelectorColor(-9598483);
            gt7Var.setTextOffset(pm.M(10.0f));
            gt7Var.setItemCount(5);
            qa5 qa5Var = new qa5(launchActivity);
            qa5Var.setItemCount(5);
            qa5Var.setTextColor(-1);
            qa5Var.setSelectorColor(-9598483);
            qa5Var.setTextOffset(-pm.M(10.0f));
            ra5 ra5Var = new ra5(launchActivity);
            ra5Var.setItemCount(5);
            ra5Var.setTextColor(-1);
            ra5Var.setSelectorColor(-9598483);
            ra5Var.setTextOffset(-pm.M(34.0f));
            w8 w8Var2 = new w8(launchActivity);
            this.L1 = w8Var2;
            w8Var2.setLines(1);
            w8Var2.setSingleLine(true);
            w8Var2.setEllipsize(TextUtils.TruncateAt.END);
            w8Var2.setGravity(17);
            w8Var2.setTextColor(-1);
            w8Var2.setTypeface(pm.o());
            w8Var2.setTextSize(1, 14.0f);
            this.b.addView(w8Var2, f2i.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            w8Var2.setOnClickListener(new p95(this, gt7Var, qa5Var, ra5Var, jlbVar, l5Var, r2cVar2, (byte) 0));
            nj njVar = new nj(launchActivity, gt7Var, qa5Var, ra5Var, (byte) 7);
            launchActivity2 = launchActivity;
            this.J1 = njVar;
            njVar.setWeightSum(1.0f);
            njVar.setOrientation(0);
            this.b.addView(njVar, f2i.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i16 = calendar.get(1);
            int i17 = calendar.get(6);
            njVar.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
            gt7Var.setMinValue(0);
            gt7Var.setMaxValue(365);
            gt7Var.setWrapSelectorWheel(false);
            gt7Var.setFormatter(new go0(currentTimeMillis, calendar, i16, (byte) 1));
            zu zuVar = new zu((Object) this, (Object) gt7Var, (Object) qa5Var, (Object) ra5Var, (byte) 12);
            gt7Var.setOnValueChangedListener(zuVar);
            qa5Var.setMinValue(0);
            qa5Var.setMaxValue(23);
            njVar.addView(qa5Var, f2i.l(0.2f, 0, jq7.s4));
            qa5Var.setFormatter(new g65((byte) 4));
            qa5Var.setOnValueChangedListener(zuVar);
            ra5Var.setMinValue(0);
            ra5Var.setMaxValue(59);
            ra5Var.setValue(0);
            ra5Var.setFormatter(new g65((byte) 5));
            njVar.addView(ra5Var, f2i.l(0.3f, 0, jq7.s4));
            ra5Var.setOnValueChangedListener(zuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i18 = calendar.get(6);
            int i19 = calendar.get(12);
            int i20 = calendar.get(11);
            gt7Var.setValue(i17 != i18 ? 1 : 0);
            ra5Var.setValue(i19);
            qa5Var.setValue(i20);
            sk.g(w8Var2, textView, 0L, 604800L, 2, gt7Var, qa5Var, ra5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        final byte b13 = 0;
        ta5 ta5Var = new ta5(this, (ViewGroup) getWindow().getDecorView(), this.b, b13);
        this.U3 = ta5Var;
        ta5Var.E = new ka5(this);
        ja5Var.setPinchToZoomHelper(ta5Var);
        this.q1.setOnClickListener(new View.OnClickListener(this) { // from class: q95
            public final /* synthetic */ vb5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b62 = b13;
                LaunchActivity launchActivity3 = launchActivity2;
                vb5 vb5Var = this.b;
                switch (b62) {
                    case 0:
                        LaunchActivity launchActivity4 = vb5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            vb5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, jq7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                vb5Var.H1(true, false);
                                vb5Var.G1(false);
                                vb5Var.S2.B();
                                vb5Var.z0(true);
                                vb5Var.n1.requestLayout();
                                break;
                            } else {
                                vb5Var.b2[0].d(false, 1);
                                if (vb5Var.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    ua5 ua5Var = new ua5(vb5Var, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    vb5Var.s2 = ua5Var;
                                    ua5Var.setBottomPadding(vb5Var.b.getPaddingBottom());
                                    vb5Var.c.addView(vb5Var.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ha5 ha5Var2 = vb5Var.S3;
                        zq3 zq3Var = ha5Var2.l0;
                        if (ha5Var2.k0) {
                            pm.r(zq3Var);
                        }
                        pm.i3(zq3Var, 3000L);
                        ha5Var2.k0 = true;
                        jc2 jc2Var22 = vb5Var.S2;
                        if (jc2Var22 != null && !jc2Var22.k()) {
                            vb5Var.A1();
                            vb5.h1(launchActivity3, new m95(vb5Var, (byte) 4), false, false);
                            break;
                        } else {
                            vb5Var.dismiss();
                            break;
                        }
                }
            }
        });
        F1(false);
        A1();
        G1(false);
        H1(false, false);
        q1(0.0f);
        I1();
        this.b.addView(new FrameLayout(launchActivity2), f2i.e(-1, jq7.d3, 87));
        this.t1.setOnClickListener(new k95(this, (byte) 7));
        F0();
        bai.a(this.q1);
        bai.a(this.r1);
        bai.a(this.o1);
        bai.a(this.p1);
        bai.a(this.u1);
        bai.a(this.s1);
        bai.a(this.t1);
        ViewGroup viewGroup2 = this.b;
        n95 n95Var = new n95(this, (byte) 1);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(viewGroup2, n95Var);
    }

    public static void O0(LaunchActivity launchActivity, l5 l5Var, jlb jlbVar, r2c r2cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        vb5 vb5Var;
        lwb lwbVar;
        jc2 jc2Var;
        if (r5 == null && vq9.T0 == null) {
            if (r2cVar != null) {
                jc2 i1 = rd7.w1(l5Var.a).i1(jlbVar.id, false, null);
                if (i1 != null && (lwbVar = i1.b) != null && lwbVar.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                vb5 vb5Var2 = new vb5(launchActivity2, l5Var, i1, jlbVar, r2cVar, z, str);
                r5 = vb5Var2;
                vb5Var = vb5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (jc2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                lwb lwbVar2 = jc2Var.b;
                if (lwbVar2 != null && lwbVar2.rtmp_stream && !jc2Var.k()) {
                    if (vq9.T0 != null || launchActivity == null) {
                        return;
                    }
                    vq9 vq9Var = new vq9(launchActivity, l5Var, jc2Var, rd7.w1(l5Var.a).O0(Long.valueOf(jc2Var.c)));
                    vq9.T0 = vq9Var;
                    vq9Var.show();
                    return;
                }
                jlb O0 = rd7.w1(l5Var.a).O0(Long.valueOf(jc2Var.c));
                jc2Var.b(true);
                vb5Var = new vb5(launchActivity, l5Var, jc2Var, O0, null, z, str);
                r5 = vb5Var;
                launchActivity2 = launchActivity;
            }
            vb5Var.a2 = launchActivity2;
            pm.h3(new yn3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return md6.M0(2131742845, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? md6.M0(2131742846, null) : md6.M0(2131742847, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? md6.M0(2131742849, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? md6.M0(2131742844, null) : md6.a0(null, null, 2131742843, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? md6.M0(2131742841, null) : md6.M0(2131742842, null) : md6.M0(2131742840, null);
    }

    public static String X0() {
        return cy3.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        lwb lwbVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            jlb chat = sharedInstance.getChat();
            jc2 jc2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !lc2.w(14, chat)) {
                m1(jc2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            bf bfVar = alertDialog$Builder.a;
            if (isConference) {
                bfVar.V = md6.M0(2131742814, null);
                bfVar.X = md6.M0(2131742815, null);
            } else if (lc2.W(chat)) {
                bfVar.V = md6.M0(2131742817, null);
                bfVar.X = md6.M0(2131742818, null);
            } else {
                bfVar.V = md6.M0(2131742707, null);
                bfVar.X = md6.M0(2131742708, null);
            }
            sharedInstance.getAccount();
            gg2[] gg2VarArr = new gg2[1];
            LinearLayout j = s98.j(context, 1);
            if (!sharedInstance.isConference() || (jc2Var != null && (lwbVar = jc2Var.b) != null && lwbVar.creator)) {
                gg2 gg2Var = new gg2(context, 1);
                gg2VarArr[0] = gg2Var;
                gg2Var.setBackground(eve.L0(false));
                if (z) {
                    gg2VarArr[0].setTextColor(eve.v0(null, eve.d5, false));
                } else {
                    gg2VarArr[0].setTextColor(eve.v0(null, eve.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) gg2VarArr[0].getCheckBoxView();
                    int i = eve.ah;
                    int i2 = eve.Yg;
                    int i3 = eve.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                gg2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    gg2VarArr[0].e(md6.M0(2131742816, null), "", false, false, false);
                } else if (lc2.W(chat)) {
                    gg2VarArr[0].e(md6.M0(2131742819, null), "", false, false, false);
                } else {
                    gg2VarArr[0].e(md6.M0(2131742709, null), "", false, false, false);
                }
                gg2VarArr[0].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                j.addView(gg2VarArr[0], f2i.o(-1, -2));
                gg2VarArr[0].setOnClickListener(new cg(gg2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            bfVar.M = eve.Yg;
            alertDialog$Builder.j(md6.M0(2131742710, null), new un1((Object) jc2Var, (Object) gg2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            if (z) {
                bfVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    bfVar.getWindow().setType(2038);
                } else {
                    bfVar.getWindow().setType(2003);
                }
                bfVar.getWindow().clearFlags(2);
            }
            if (!z) {
                bfVar.k(eve.v0(null, eve.dh, false));
            }
            bfVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.eh, null);
            }
            bfVar.p(eve.v0(null, eve.Qg, false));
        }
    }

    public static void m1(jc2 jc2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (jc2Var != null) {
            ArrayList arrayList = jc2Var.f;
            ArrayList arrayList2 = jc2Var.e;
            pwb pwbVar = (pwb) jc2Var.d.f(j);
            if (pwbVar != null) {
                jc2Var.d.e(j);
                arrayList2.remove(pwbVar);
                jc2Var.g.remove(pwbVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (n57.G1(((kc2) arrayList.get(i)).a.peer) == n57.G1(pwbVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                lwb lwbVar = jc2Var.b;
                lwbVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                pwb pwbVar2 = (pwb) arrayList2.get(i2);
                pwbVar2.lastActiveDate = pwbVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        jq7.e().k(jq7.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // ny0
    public final boolean A() {
        return !this.S3.b;
    }

    public final void A0(bc5 bc5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (bc5Var.getRenderer() != null) {
                bc5Var.getRenderer().setPrimaryView(null);
                bc5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (bc5Var.getRenderer() == null) {
            bc5Var.setRenderer(uc5.c(this.Q3, this.S3, bc5Var, null, null, bc5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        jc2 jc2Var;
        lwb lwbVar;
        lwb lwbVar2;
        jlb jlbVar;
        jlb jlbVar2;
        jc2 jc2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (jc2Var2 == null || jc2Var2.k()) {
            this.b3.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.S2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        l5 l5Var = this.m1;
        jlb O0 = rd7.w1(l5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = lc2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!lc2.T(this.R2) || ((jlbVar2 = this.R2) != null && jlbVar2.megagroup)) && (lc2.t0(this.R2) || lc2.y(3, this.R2))) || (lc2.T(this.R2) && (jlbVar = this.R2) != null && !jlbVar.megagroup && lc2.t0(jlbVar)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        jc2 jc2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (jc2Var3 == null || (lwbVar2 = jc2Var3.b) == null || !lwbVar2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(lwbVar2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        pwb pwbVar = (pwb) this.S2.d.f(n57.G1(this.t2));
        jc2 jc2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (jc2Var4 == null || jc2Var4.k() || !(pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(yda.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(md6.M0(yda.E0 ? 2131742626 : 2131742627, null));
        jc2 jc2Var5 = this.S2;
        int i = (jc2Var5 == null || jc2Var5.k() || !DictationAsr.Z()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = ca6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(md6.M0(a ? 2131744727 : 2131744728, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (!this.S2.c() || this.S2.k()) {
                c8Var9.setVisibility(8);
            } else {
                c8Var9.setVisibility(0);
            }
            t7Var2.setVisibility(8);
            boolean z = this.S2.w;
            rb5 rb5Var = this.V2;
            rb5Var.f = z;
            rb5Var.d = 1.0f;
            rb5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            m95 m95Var = this.w3;
            if (z2) {
                if (m95Var == null) {
                    m95 m95Var2 = new m95(this, (byte) 5);
                    this.w3 = m95Var2;
                    pm.i3(m95Var2, 1000L);
                }
                c8Var8.setText(md6.M0(2131742669, null));
            } else {
                if (m95Var != null) {
                    pm.r(m95Var);
                    this.w3 = null;
                }
                c8Var8.setText(md6.M0(2131742694, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(md6.M0(2131742782, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(md6.M0(2131742780, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(md6.M0(2131742780, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(md6.M0(2131742780, null));
            } else {
                c8Var9.k(md6.M0(2131742782, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(md6.M0(2131742782, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean C02 = C0();
        c8 c8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.R(4, (c1() && ((jc2Var = this.S2) == null || (lwbVar = jc2Var.b) == null || !lwbVar.creator)) ? false : true);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        m5 m5Var = this.c2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || e1() || this.t2 == null) {
            m5Var.setVisibility(8);
        } else {
            m5Var.setVisibility(0);
            long G1 = n57.G1(this.t2);
            boolean D = pth.D(G1);
            int i2 = l5Var.a;
            m5Var.setObject(D ? rd7.w1(i2).b2(Long.valueOf(G1)) : rd7.w1(i2).O0(Long.valueOf(-G1)));
        }
        jlb jlbVar3 = this.R2;
        if (jlbVar3 == null || lc2.W(jlbVar3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != pm.M(96.0f)) {
            layoutParams.rightMargin = pm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
    }

    public final int B0() {
        mx mxVar = this.I1;
        int childCount = mxVar.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mxVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B1() {
        Integer num;
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        mx mxVar = this.I1;
        int childCount = mxVar.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(mxVar.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : mxVar.getPaddingTop();
        }
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - pm.M(14.0f)));
        float M = f + pm.M(14.0f) + a.getCurrentActionBarHeight();
        kz0 kz0Var = this.G1;
        Object tag = kz0Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                kz0Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                w0(kz0Var.getTag() != null);
                ViewPropertyAnimator duration = kz0Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pm.M(14.0f)).setDuration(300L);
                q33 q33Var = q33.f;
                duration.setInterpolator(q33Var).start();
                kz0Var.getTitleTextView().animate().translationY(!z ? 0.0f : pm.M(23.0f)).setDuration(300L).setInterpolator(q33Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                nka subtitleTextView = kz0Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                byte b = 2;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<nka, Float>) property, kz0Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pm.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(q33Var);
                this.I4.addListener(new ph4(this, z, (byte) 3));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kz0Var.getAdditionalSubtitleTextView(), (Property<nka, Float>) property, !z ? 0.0f : pm.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(q33Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(kz0Var, (Property<kz0, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<m62, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new sa5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            kz0Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            w0(kz0Var.getTag() != null);
            ViewPropertyAnimator duration2 = kz0Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pm.M(14.0f)).setDuration(300L);
            q33 q33Var2 = q33.f;
            duration2.setInterpolator(q33Var2).start();
            kz0Var.getTitleTextView().animate().translationY(!z ? 0.0f : pm.M(23.0f)).setDuration(300L).setInterpolator(q33Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            nka subtitleTextView2 = kz0Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            byte b2 = 2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<nka, Float>) property3, kz0Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pm.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(q33Var2);
            this.I4.addListener(new ph4(this, z, (byte) 3));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(kz0Var.getAdditionalSubtitleTextView(), (Property<nka, Float>) property3, !z ? 0.0f : pm.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(q33Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(kz0Var, (Property<kz0, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<m62, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new sa5(this, b2));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    @Override // ny0
    public final void C() {
        LaunchActivity launchActivity;
        jc2 jc2Var;
        jc2 jc2Var2;
        lwb lwbVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        ha5 ha5Var = this.S3;
        if (ha5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((uc5) arrayList2.get(i)).f();
                ha5Var.removeView((View) arrayList2.get(i));
                ((uc5) arrayList2.get(i)).e();
                ((uc5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ha5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ha5Var);
            }
        }
        ca6 ca6Var = this.k3;
        if (ca6Var.d) {
            ca6Var.d = false;
            Thread thread = ca6Var.e;
            if (thread != null) {
                thread.interrupt();
                ca6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.C();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        ad5.k(getContext());
        jc2 jc2Var3 = this.S2;
        if (jc2Var3 != null) {
            ArrayList arrayList3 = jc2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((pwb) arrayList3.get(i2)).hasCameraFrame = 0;
                ((pwb) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((pwb) arrayList3.get(i2)).videoIndex = 0;
            }
            jc2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (jc2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        l5 l5Var = this.m1;
        long j = jc2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (jc2Var2 = sharedInstance.groupCall) == null || (lwbVar = jc2Var2.b) == null || lwbVar.id != j) {
            jq7.e().a(new ab5(j, launchActivity2, l5Var), jq7.w2);
        } else {
            O0(launchActivity2, l5Var, null, null, false, null);
        }
    }

    public final boolean C0() {
        lwb lwbVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return lc2.w(14, this.R2);
        }
        jc2 jc2Var = this.S2;
        return (jc2Var == null || (lwbVar = jc2Var.b) == null || !lwbVar.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        jc2 jc2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = ca6.a() && (jc2Var = this.S2) != null && !jc2Var.k() && r5 == this;
            ca6 ca6Var = this.k3;
            if (!z2) {
                if (ca6Var.d) {
                    ca6 ca6Var2 = this.k3;
                    if (ca6Var2.d) {
                        ca6Var2.d = false;
                        Thread thread = ca6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            ca6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    fa6 fa6Var = this.j3;
                    fa6Var.getClass();
                    ArrayList arrayList = new ArrayList(fa6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ea6 ea6Var = (ea6) obj;
                        fa6Var.a.remove(ea6Var);
                        fa6Var.removeView(ea6Var);
                    }
                    return;
                }
                return;
            }
            if (ca6Var.d) {
                return;
            }
            final ca6 ca6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            jlb jlbVar = this.R2;
            long j = jlbVar != null ? -jlbVar.id : 0L;
            if (ca6Var3.d) {
                return;
            }
            ca6Var3.d = true;
            final qg2 w0 = DictationAsr.w0(un3.f(context, i2, j));
            boolean L = DictationAsr.L();
            ca6Var3.c = L;
            if (L) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.Q()) {
                    ym3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        ym3 ym3Var = k0[i3];
                        if (DictationAsr.M(ym3Var) && DictationAsr.U(ym3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(w0);
            s98.q(ca6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.M0((ym3) w0.b, false, new zm3() { // from class: y96
                @Override // zm3
                public final void a(boolean z3) {
                    ca6 ca6Var4 = ca6.this;
                    qg2 qg2Var = w0;
                    if (ca6Var4.d) {
                        if (!z3) {
                            ca6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new y06(ca6Var4, qg2Var, (byte) 18), "LiveCaptions");
                        ca6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            pm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0332  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(int i, boolean z) {
        boolean L;
        boolean L2;
        String M0;
        boolean z2;
        String str;
        boolean L3;
        boolean L4;
        boolean L5;
        byte b;
        ub5[] ub5VarArr;
        boolean z3;
        ub5 ub5Var;
        ub5 ub5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        n39 n39Var = this.C2;
        if (i == 7) {
            M0 = md6.M0(2131742739, null);
            L5 = n39Var.L(jq7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = md6.M0(2131742663, null);
                        str2 = md6.M0(2131742647, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = n39Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? n39Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = n39Var.L(404);
                        } else if (b2 == 7) {
                            L3 = n39Var.L(376);
                        } else if (b2 == 6) {
                            L3 = n39Var.L(jq7.M3);
                        } else if (b2 == 2) {
                            L4 = n39Var.L(36);
                        } else {
                            L3 = n39Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = md6.M0(c1() ? 2131742578 : 2131742577, null);
                        L3 = n39Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = md6.M0(2131742637, null);
                        L3 = n39Var.L(99);
                    } else {
                        if (i != 4) {
                            pwb pwbVar = (pwb) this.S2.d.f(n57.G1(this.t2));
                            boolean z6 = (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? n39Var.L(jq7.h5) : b3 == 6 ? n39Var.L(jq7.w4) : b3 == 1 ? n39Var.L(jq7.C2) : n39Var.L(136);
                            } else if (b3 == 5) {
                                L2 = n39Var.L(404);
                            } else if (b3 == 7) {
                                L2 = n39Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? n39Var.L(36) : n39Var.L(99);
                                    if (i != 3) {
                                        M0 = md6.M0(2131751732, null);
                                    } else {
                                        M0 = md6.M0(2131742637, null);
                                        str2 = md6.M0(2131742636, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String p = !TextUtils.isEmpty(str) ? tm6.p(M0, " ", str) : M0;
                                    ivf ivfVar = this.u1;
                                    ivfVar.setContentDescription(p);
                                    ivfVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    ti1 ti1Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                n39Var.I(376);
                                            } else if (i == 7) {
                                                n39Var.I(jq7.C2);
                                            } else if (i == 6) {
                                                n39Var.I(jq7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    n39Var.I(376);
                                                } else if (b4 == 7) {
                                                    n39Var.I(jq7.O5);
                                                } else if (b4 == 6) {
                                                    n39Var.I(jq7.f3);
                                                } else if (b4 == 2) {
                                                    n39Var.I(0);
                                                    i2 = 0;
                                                    ti1Var.d();
                                                    ti1Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    n39Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    n39Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    n39Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            n39Var.I(jq7.w4);
                                                        } else if (b5 == 6) {
                                                            n39Var.I(jq7.M3);
                                                        } else if (b5 == 1) {
                                                            n39Var.I(136);
                                                        } else {
                                                            n39Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        n39Var.I(376);
                                                    } else if (b5 == 7) {
                                                        n39Var.I(jq7.O5);
                                                    } else if (b5 == 6) {
                                                        n39Var.I(jq7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        n39Var.I(0);
                                                    } else {
                                                        n39Var.I(69);
                                                    }
                                                }
                                                ti1Var.d();
                                                ti1Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        ti1Var.d();
                                        ti1Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        n39Var.J(n39Var.f - 1, false, true);
                                        ti1Var.setVisibility(0);
                                    }
                                    ivfVar.invalidate();
                                    b = this.y3;
                                    ub5VarArr = this.C3;
                                    if (ub5VarArr[b] == null) {
                                        ub5VarArr[b] = new ub5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            ub5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                ub5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{eve.v0(null, eve.Rh, false), eve.v0(null, eve.Th, false), eve.v0(null, eve.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ub5 ub5Var3 = ub5VarArr[b7];
                                                    z3 = false;
                                                    ub5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{eve.v0(null, eve.sh, false), eve.v0(null, eve.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ub5Var = ub5VarArr[this.y3];
                                                    ub5Var2 = this.F3;
                                                    if (ub5Var == ub5Var2) {
                                                        this.E3 = ub5Var2;
                                                        this.F3 = ub5Var;
                                                        if (ub5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        ub5Var = ub5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ub5Var != null) {
                                                            byte b8 = ub5Var.i;
                                                            boolean z7 = (b8 == 1 || b8 == 0) ? true : z3;
                                                            z4 = b8 != 3 ? true : z3;
                                                            z5 = z7;
                                                        } else {
                                                            z4 = z3;
                                                            z5 = z4;
                                                        }
                                                        this.H3 = z5 ? 1.0f : 0.0f;
                                                        this.I3 = z4 ? 1.0f : 0.0f;
                                                    }
                                                    this.n1.invalidate();
                                                }
                                                ub5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{eve.v0(null, eve.oh, false), eve.v0(null, eve.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ub5Var = ub5VarArr[this.y3];
                                    ub5Var2 = this.F3;
                                    if (ub5Var == ub5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = n39Var.L(jq7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            ivf ivfVar2 = this.u1;
                            ivfVar2.setContentDescription(p);
                            ivfVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            ti1 ti1Var2 = this.v1;
                            if (z) {
                            }
                            ivfVar2.invalidate();
                            b = this.y3;
                            ub5VarArr = this.C3;
                            if (ub5VarArr[b] == null) {
                            }
                            z3 = false;
                            ub5Var = ub5VarArr[this.y3];
                            ub5Var2 = this.F3;
                            if (ub5Var == ub5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = md6.M0(2131742633, null);
                        str2 = md6.M0(2131742634, null);
                        L3 = n39Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    ivf ivfVar22 = this.u1;
                    ivfVar22.setContentDescription(p);
                    ivfVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    ti1 ti1Var22 = this.v1;
                    if (z) {
                    }
                    ivfVar22.invalidate();
                    b = this.y3;
                    ub5VarArr = this.C3;
                    if (ub5VarArr[b] == null) {
                    }
                    z3 = false;
                    ub5Var = ub5VarArr[this.y3];
                    ub5Var2 = this.F3;
                    if (ub5Var == ub5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = md6.M0(2131742676, null);
                L4 = n39Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                ivf ivfVar222 = this.u1;
                ivfVar222.setContentDescription(p);
                ivfVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                ti1 ti1Var222 = this.v1;
                if (z) {
                }
                ivfVar222.invalidate();
                b = this.y3;
                ub5VarArr = this.C3;
                if (ub5VarArr[b] == null) {
                }
                z3 = false;
                ub5Var = ub5VarArr[this.y3];
                ub5Var2 = this.F3;
                if (ub5Var == ub5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = md6.M0(2131742684, null);
            L5 = n39Var.L(jq7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        ivf ivfVar2222 = this.u1;
        ivfVar2222.setContentDescription(p);
        ivfVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        ti1 ti1Var2222 = this.v1;
        if (z) {
        }
        ivfVar2222.invalidate();
        b = this.y3;
        ub5VarArr = this.C3;
        if (ub5VarArr[b] == null) {
        }
        z3 = false;
        ub5Var = ub5VarArr[this.y3];
        ub5Var2 = this.F3;
        if (ub5Var == ub5Var2) {
        }
        if (!z) {
        }
        this.n1.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0() {
        boolean z;
        if (!this.Q4) {
            wb wbVar = this.T3;
            if (wbVar.getVisibility() == 0 && wbVar.getAlpha() == 1.0f) {
                z = true;
                if (this.c4 == z) {
                    this.c4 = z;
                    this.n1.invalidate();
                    this.b.invalidate();
                    this.I1.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        if (this.c4 == z) {
        }
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        jc2 jc2Var = this.S2;
        int i = currentTime - jc2Var.b.record_start_date;
        boolean z = jc2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(pm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        nj njVar = this.J1;
        if ((njVar == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (njVar == null) {
                return;
            }
        }
        if (!z) {
            zq3 zq3Var = this.n4;
            pm.r(zq3Var);
            zq3Var.run();
            jc2 jc2Var = this.S2;
            mx mxVar = this.I1;
            if (jc2Var == null || jc2Var.k()) {
                mxVar.setVisibility(4);
            } else {
                mxVar.setVisibility(0);
            }
            boolean W = lc2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(md6.M0(2131742834, null));
            } else {
                c8Var.setText(md6.M0(2131742741, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (q33.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            q33 q33Var = q33.f;
            this.O2 = q33Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * q33Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        njVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        fb5 fb5Var = this.N1;
        fb5Var.setAlpha(f);
        fb5Var.setScaleX(interpolation);
        fb5Var.setScaleY(interpolation);
        w8 w8Var = this.L1;
        w8Var.setScaleX(f3);
        w8Var.setScaleY(f3);
        w8Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != njVar.getVisibility()) {
            njVar.setVisibility(i);
            w8Var.setVisibility(i);
        }
    }

    public final void G0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        c6 c6Var = this.x1;
        c6Var.setAlpha(f);
        oa5 oa5Var = this.y1;
        oa5Var.setAlpha(f);
        if (c6Var.getVisibility() != i) {
            c6Var.setVisibility(i);
            oa5Var.setVisibility(i);
            if (i == 8) {
                na5 na5Var = this.z1;
                if (na5Var.isFocused()) {
                    na5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        ivf ivfVar = this.r1;
        if (ivfVar == null || ivfVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        da5 da5Var = this.n1;
        if (sharedInstance == null) {
            ivfVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, md6.M0(2131742783, null), false, z);
            boolean z2 = lc2.t0(this.R2) || (lc2.N(this.R2) && lc2.w(3, this.R2));
            wb5 wb5Var = (wb5) da5Var.c.get(ivfVar);
            if (wb5Var != null) {
                wb5Var.d.a(z2, z);
                ivfVar.setEnabled(z2);
            }
            ivfVar.b(true, false);
            return;
        }
        wb5 wb5Var2 = (wb5) da5Var.c.get(ivfVar);
        if (wb5Var2 != null) {
            wb5Var2.d.a(true, z);
            ivfVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            ivfVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, md6.M0(2131742849, null), false, z);
        } else if (z4) {
            ivfVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, md6.M0(2131742585, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            ivfVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, md6.M0(2131742847, null), false, z);
        } else {
            ivfVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, md6.M0(2131742585, null), false, z);
        }
        ivfVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            pm.Q3(this.T1, i);
        }
        ivf ivfVar2 = this.p1;
        if (ivfVar2.getVisibility() == 0) {
            ivfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            ivfVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        o59 o59Var = this.C1;
        if (o59Var != null) {
            float f = this.v3.b.a * this.o5.e;
            o59Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            o59 o59Var2 = this.C1;
            if (o59Var2.R0 || f != 1.0f) {
                return;
            }
            o59Var2.R0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r28.l2) > 3000) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(boolean z, boolean z2) {
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        boolean z8;
        int i2;
        boolean z9;
        ivf ivfVar;
        ivf ivfVar2;
        ivf ivfVar3;
        boolean z10;
        jc2 jc2Var = this.S2;
        ivf ivfVar4 = this.s1;
        int i3 = 6;
        if (jc2Var == null || jc2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            ivfVar4.c(R.drawable.calls_decline, -1, eve.v0(null, eve.mh, false), 0.3f, false, md6.M0(2131751964, null), false, false);
            F1(false);
            return;
        }
        z1(z);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isConverting() || sharedInstance.isSwitchingStream()) {
            j = 0;
        } else {
            if (this.l2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.L3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                D0();
                D1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                pwb pwbVar = (pwb) this.S2.d.f(n57.G1(this.t2));
                z4 = pwbVar == null && !pwbVar.can_self_unmute && pwbVar.muted && !C0();
                if ((z4 && this.S2.c()) || z3) {
                    z6 = false;
                    z5 = true;
                } else {
                    z5 = false;
                    z6 = true;
                }
                if (z3) {
                    z7 = !z4;
                    i = 0;
                } else {
                    z7 = false;
                    i = 1;
                }
                if (t5) {
                    z8 = z7;
                    i2 = i;
                } else {
                    z8 = false;
                    i2 = 0;
                }
                int i5 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
                ha5 ha5Var = this.S3;
                int i6 = i5 + ((ha5Var == null && ha5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                ivf ivfVar5 = this.q1;
                if (z5) {
                    ivfVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, md6.M0(2131742835, null), !z11, z);
                    ivfVar5.b(true, false);
                }
                ivf ivfVar6 = this.o1;
                if (i2 != 0) {
                    ivfVar6.c(0, -1, 0, 1.0f, true, md6.M0(2131742752, null), false, false);
                    ivfVar6.b(true, false);
                }
                ivf ivfVar7 = this.p1;
                if (z8) {
                    ivfVar = ivfVar6;
                    ivfVar2 = ivfVar5;
                    ivfVar3 = ivfVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        pm.Q3(this.T1, i7);
                    }
                    ivfVar2 = ivfVar5;
                    ivfVar = ivfVar6;
                    ivfVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    ivfVar3 = ivfVar7;
                    z10 = z;
                    ivfVar3.b(U0() != 1, z10);
                }
                ivf ivfVar8 = ivfVar3;
                ivfVar4.c(R.drawable.calls_decline, -1, eve.v0(null, eve.mh, false), 0.3f, false, md6.M0(2131742710, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                ivfVar2.d(true, z10);
                ivfVar.d(true, z10);
                ivfVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        pwb pwbVar2 = (pwb) this.S2.d.f(n57.G1(this.t2));
        if (sharedInstance.micSwitching || pwbVar2 == null || pwbVar2.can_self_unmute || !pwbVar2.muted || C0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && pwbVar2 != null && pwbVar2.muted && !isMicMute) {
                D0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                D1(0, z);
            } else {
                D1(1, z);
            }
        } else {
            D0();
            if (pwbVar2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        pwb pwbVar3 = (pwb) this.S2.d.f(n57.G1(this.t2));
        if (pwbVar3 == null) {
        }
        if (z4) {
        }
        z5 = false;
        z6 = true;
        if (z3) {
        }
        if (t5) {
        }
        int i52 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
        ha5 ha5Var2 = this.S3;
        int i62 = i52 + ((ha5Var2 == null && ha5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        ivf ivfVar52 = this.q1;
        if (z5) {
        }
        ivf ivfVar62 = this.o1;
        if (i2 != 0) {
        }
        ivf ivfVar72 = this.p1;
        if (z8) {
        }
        ivf ivfVar82 = ivfVar3;
        ivfVar4.c(R.drawable.calls_decline, -1, eve.v0(null, eve.mh, false), 0.3f, false, md6.M0(2131742710, null), false, false);
        if (z9) {
            G1(false);
        }
        ivfVar2.d(true, z10);
        ivfVar.d(true, z10);
        ivfVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        da5 da5Var = this.n1;
        if (z) {
            da5Var.setTranslationX(0.0f);
            da5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        wn0 wn0Var = this.n5;
        if (z2) {
            da5Var.setTranslationX(wn0Var.e * pm.M(94.0f));
            da5Var.setTranslationY(0.0f);
        } else {
            da5Var.setTranslationX(0.0f);
            da5Var.setTranslationY(wn0Var.e * pm.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        jlb O0;
        w8d w8dVar;
        kz0 kz0Var = this.G1;
        if (kz0Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            pwb pwbVar = (pwb) this.S2.P.f(j);
            if (!pwbVar.self) {
                ha5 ha5Var = this.S3;
                ha5Var.getClass();
                if (ha5Var.x.get(n57.G1(pwbVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long G1 = n57.G1(pwbVar.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (G1 > 0) {
                            w8dVar = rd7.w1(i3).b2(Long.valueOf(G1));
                            O0 = null;
                        } else {
                            O0 = rd7.w1(i3).O0(Long.valueOf(G1));
                            w8dVar = null;
                        }
                        if (w8dVar != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (w8dVar != null) {
                                spannableStringBuilder.append(hif.k(w8dVar, true), new wef(pm.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new wef(pm.o()), 0);
                            }
                        }
                    }
                    i++;
                    if (i == 2) {
                        break;
                    }
                }
            }
        }
        if (i > 0) {
            String J0 = md6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            kz0Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        kz0Var.getSubtitleTextView().k(md6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            kz0Var.invalidate();
            kz0Var.getSubtitleTextView().setPivotX(0.0f);
            kz0Var.getSubtitleTextView().setPivotY(kz0Var.getMeasuredHeight() >> 1);
            kz0Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            pm.W3(kz0Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        pv pvVar = this.d4;
        if (z) {
            pvVar.setTranslationX(0.0f);
            pvVar.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        wn0 wn0Var = this.n5;
        if (z2) {
            pvVar.setTranslationX(wn0Var.e * pm.M(94.0f));
            pvVar.setTranslationY(0.0f);
        } else {
            pvVar.setTranslationX(0.0f);
            pvVar.setTranslationY(wn0Var.e * pm.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        jc2 jc2Var = this.S2;
        fa5 fa5Var = this.W2;
        if (jc2Var == null) {
            if (lc2.W(this.R2)) {
                fa5Var.b(md6.M0(2131742808, null), z);
                return;
            } else {
                fa5Var.b(md6.M0(2131742687, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(jc2Var.b.title);
        kz0 kz0Var = this.G1;
        if (isEmpty) {
            jlb jlbVar = this.R2;
            if (jlbVar != null && !jlbVar.title.equals(kz0Var.getTitle())) {
                jlb jlbVar2 = this.R2;
                kz0 kz0Var2 = this.G1;
                if (z) {
                    kz0Var2.S(jlbVar2.title, true, 180L, null);
                    kz0Var.getTitleTextView().setOnClickListener(new k95(this, (byte) 10));
                } else {
                    kz0Var2.setTitle(jlbVar2.title);
                }
                if (!lc2.W(this.R2)) {
                    fa5Var.b(md6.M0(2131742652, null), z);
                } else if (e1()) {
                    fa5Var.b(this.R2.title, z);
                } else {
                    fa5Var.b(md6.M0(2131742793, null), z);
                }
            } else if (this.R2 == null) {
                kz0Var.setTitle(md6.M0(2131751746, null));
                fa5Var.b(md6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(kz0Var.getTitle())) {
            jc2 jc2Var2 = this.S2;
            kz0 kz0Var3 = this.G1;
            if (z) {
                kz0Var3.S(jc2Var2.b.title, true, 180L, null);
                kz0Var.getTitleTextView().setOnClickListener(new k95(this, (byte) 9));
            } else {
                kz0Var3.setTitle(jc2Var2.b.title);
            }
            fa5Var.b(this.S2.b.title, z);
        }
        nka titleTextView = kz0Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                fa5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                fa5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new sb5(titleTextView));
            TextView textView = fa5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new sb5(textView), (Drawable) null);
            TextView nextTextView = fa5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new sb5(nextTextView), (Drawable) null);
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            da5 da5Var = this.n1;
            da5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            da5Var.invalidate();
        }
        if (i == 3) {
            L0();
            K0();
            M0();
            H0();
            this.b.invalidate();
        }
        if (i == 4) {
            K0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        vbg vbgVar = this.v3;
        float V1 = pm.V1(u5 ? (1.0f - this.q5.e) * pm.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * pm.M(94.0f)) - (pm.M(104.0f) * this.S3.c)) - pm.M(91.0f), -((vbgVar.d() - this.b.getPaddingBottom()) + f + (pm.M(68.0f) * this.o5.e) + pm.M(10.0f)), vbgVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pm.M(250.0f));
        fa6 fa6Var = this.j3;
        if (fa6Var != null) {
            i = fa6Var.getContentHeight();
            fa6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        oc5 oc5Var = this.U1;
        oc5Var.setTranslationY(V1 - f2);
        oc5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        c31 c31Var;
        if (this.H != null) {
            int M = pm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - pm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(pm.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + pm.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            w31 w31Var = w31.x;
            if (w31Var == null || (c31Var = w31Var.e) == null || c31Var.getParent() == null || c31Var.getParent().getParent() != this.H) {
                return;
            }
            c31Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * pm.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = pm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(pm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = pm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(pm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void N0() {
        uc5 uc5Var = this.N4;
        if (uc5Var != null) {
            uc5Var.a.setRoundCorners(pm.M(8.0f));
            uc5 uc5Var2 = this.N4;
            uc5Var2.h = false;
            uc5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        zd5 zd5Var = this.L4;
        if (zd5Var != null && !this.P4 && zd5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        zd5 zd5Var2 = this.L4;
        if (zd5Var2 != null) {
            zd5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        zb5 zb5Var = this.O4;
        if (zb5Var != null) {
            zb5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // ny0
    public final ArrayList O() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (this.Q4 || !this.X3) {
            return;
        }
        if (z) {
            this.Q4 = true;
            o1(false, this.L4);
            return;
        }
        N0();
        this.b.removeView(this.W3);
        this.W3 = null;
        this.r4.setVisibility(8);
        this.b.invalidate();
        this.X3 = false;
        this.Q1.X = true;
        this.I1.invalidate();
        this.T3.setVisibility(8);
        if (this.k2) {
            this.k2 = false;
            z0(true);
        }
        E0();
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = eve.th;
            iArr[0] = eve.v0(null, i2, false);
            iArr[1] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.uh, false), eve.v0(null, eve.ih, false));
            iArr[2] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = eve.v0(null, eve.sh, false);
            iArr[1] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.hh, false), eve.v0(null, eve.ih, false));
            iArr[2] = eve.v0(null, eve.gh, false);
        } else if (i == 1) {
            iArr[0] = eve.v0(null, eve.ph, false);
            iArr[1] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.kh, false), eve.v0(null, eve.lh, false));
            iArr[2] = eve.v0(null, eve.jh, false);
        } else if (d1(i)) {
            iArr[0] = eve.v0(null, eve.Th, false);
            iArr[1] = eve.v0(null, eve.Uh, false);
            iArr[2] = eve.v0(null, eve.Vh, false);
        } else {
            int i3 = eve.th;
            iArr[0] = eve.v0(null, i3, false);
            iArr[1] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.vh, false), eve.v0(null, eve.wh, false));
            iArr[2] = pm.U0(this.M3, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = im2.f(0.5f, eve.v0(null, eve.Rh, false), eve.v0(null, eve.Th, false));
        } else if (i == 1) {
            iArr[3] = im2.f(0.75f, eve.v0(null, eve.kh, false), im2.f(0.5f, eve.v0(null, eve.oh, false), eve.v0(null, eve.qh, false)));
        } else {
            iArr[3] = im2.f(0.5f, eve.v0(null, eve.sh, false), eve.v0(null, eve.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(kc2 kc2Var) {
        kc2 kc2Var2;
        if (kc2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ha5 ha5Var = this.S3;
            if (ha5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            mx mxVar = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (kc2Var == null) {
                    if (mxVar.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = mxVar.getViewTreeObserver();
                        za5 za5Var = new za5(this, b2);
                        this.h4 = za5Var;
                        viewTreeObserver.addOnPreDrawListener(za5Var);
                        return;
                    }
                    mxVar.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = mxVar.getViewTreeObserver();
                    za5 za5Var2 = new za5(this, objArr == true ? 1 : 0);
                    this.h4 = za5Var2;
                    viewTreeObserver2.addOnPreDrawListener(za5Var2);
                    return;
                }
                pv pvVar = this.d4;
                if (pvVar.getVisibility() == 0) {
                    ha5Var.h(kc2Var);
                    pm.a4(pvVar);
                    return;
                }
                pvVar.setVisibility(0);
                ac5 ac5Var = this.g4;
                ac5Var.G(pvVar, false);
                this.k2 = true;
                if (!ha5Var.b) {
                    ArrayList arrayList = ac5Var.e;
                    h66 h66Var = (h66) pvVar.getLayoutManager();
                    if (h66Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((kc2) arrayList.get(i)).equals(kc2Var)) {
                                h66Var.g1(i, pm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = mxVar.getViewTreeObserver();
                y yVar = new y(this, kc2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            sd5 sd5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (kc2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    uc5 uc5Var = (uc5) arrayList4.get(i2);
                    bc5 bc5Var = uc5Var.c;
                    if (bc5Var != null) {
                        bc5Var.setRenderer(null);
                        zb5 zb5Var = uc5Var.d;
                        if (zb5Var != null) {
                            zb5Var.setRenderer(null);
                        }
                        bc5 bc5Var2 = uc5Var.e;
                        if (bc5Var2 != null) {
                            bc5Var2.setRenderer(null);
                        }
                        arrayList2.add(uc5Var.x);
                        uc5Var.b(false);
                        uc5Var.animate().alpha(0.0f).setListener(new va5(this, uc5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                sd5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    uc5 uc5Var2 = (uc5) arrayList4.get(i3);
                    if (uc5Var2.e != null && ((kc2Var2 = uc5Var2.x) == null || !kc2Var2.equals(kc2Var))) {
                        arrayList2.add(uc5Var2.x);
                        uc5Var2.b(false);
                        zb5 zb5Var2 = uc5Var2.d;
                        if (zb5Var2 != null) {
                            zb5Var2.setRenderer(null);
                        }
                        bc5 bc5Var3 = uc5Var2.c;
                        if (bc5Var3 != null) {
                            bc5Var3.setRenderer(null);
                        }
                        uc5Var2.animate().alpha(0.0f).setListener(new va5(this, uc5Var2, b2));
                    }
                }
                this.E4 = true;
                sd5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    pm.h3(new f65(this, arrayList2, b));
                }
            }
            boolean z2 = !ha5Var.b;
            ViewTreeObserver viewTreeObserver4 = mxVar.getViewTreeObserver();
            vp1 vp1Var = new vp1(this, kc2Var, z2);
            this.h4 = vp1Var;
            viewTreeObserver4.addOnPreDrawListener(vp1Var);
        }
    }

    public final int U0() {
        Integer num = this.m5;
        if (num != null) {
            return num.intValue();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0;
        }
        int currentAudioRoute = sharedInstance.getCurrentAudioRoute();
        if (currentAudioRoute != 0) {
            return currentAudioRoute != 1 ? 2 : 0;
        }
        return 1;
    }

    public final long V0() {
        jlb jlbVar = this.R2;
        if (jlbVar == null) {
            return 0L;
        }
        return jlbVar.id;
    }

    public final void W0(boolean z) {
        cvb cvbVar;
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        jlb O0 = rd7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !lc2.t0(O0)) {
            nlb P0 = rd7.w1(i2).P0(V0());
            String K = lc2.K(false, this.R2);
            String r = !TextUtils.isEmpty(K) ? tm6.r(rd7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (cvbVar = P0.exported_invite) == null) ? null : cvbVar.link;
            if (!TextUtils.isEmpty(r)) {
                k1(null, r, true, z);
                return;
            }
            f9e f9eVar = new f9e();
            f9eVar.peer = rd7.o1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(f9eVar, new oj1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                dke dkeVar = new dke();
                jc2 jc2Var = this.S2;
                dkeVar.call = jc2Var.h(jc2Var.a);
                dkeVar.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(dkeVar, new s95(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            ha5 ha5Var = this.S3;
            if (ha5Var.b) {
                return ha5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            this.b.removeView(undoViewArr[0]);
            this.b.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void Z0() {
        VoIPService sharedInstance;
        if (this.m2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        byte b = 1;
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        jc2 jc2Var = this.S2;
        if (jc2Var == null) {
            jc2 jc2Var2 = sharedInstance.groupCall;
            this.S2 = jc2Var2;
            this.g4.c = jc2Var2;
            this.S3.setGroupCall(jc2Var2);
            jc2Var = this.S2;
            this.f4.c = jc2Var;
        }
        oc5 oc5Var = this.U1;
        if (oc5Var != null) {
            oc5Var.J0(this.m1.a, jc2Var.h(false));
        }
        this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pwb) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        fb5 fb5Var = this.N1;
        if (fb5Var == null || fb5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, eve.v0(null, eve.mh, false), 0.3f, false, md6.M0(2131742710, null), false, true);
        G1(true);
        this.q3.setText(md6.M0(lc2.W(this.R2) ? 2131742827 : 2131742726, null));
        mx mxVar = this.I1;
        mxVar.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mxVar, (Property<mx, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mxVar, (Property<mx, Float>) View.TRANSLATION_Y, pm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fb5Var, (Property<fb5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fb5Var, (Property<fb5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fb5Var, (Property<fb5, Float>) property, 0.0f);
        nka nkaVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property, 0.0f);
        nka nkaVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(nkaVar2, (Property<nka, Float>) property2, 0.0f), ObjectAnimator.ofFloat(nkaVar2, (Property<nka, Float>) property3, 0.0f), ObjectAnimator.ofFloat(nkaVar2, (Property<nka, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(q33.g);
        animatorSet.addListener(new sa5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            l5 l5Var = this.m1;
            w8d b2 = rd7.w1(l5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                bf[] bfVarArr = {new bf(3, null, getContext())};
                mke mkeVar = new mke();
                mkeVar.users = new ArrayList<>();
                jc2 jc2Var = this.S2;
                mkeVar.call = jc2Var.h(jc2Var.a);
                h6c h6cVar = new h6c();
                h6cVar.user_id = b2.id;
                h6cVar.access_hash = b2.access_hash;
                mkeVar.users.add(h6cVar);
                int sendRequest = ConnectionsManager.getInstance(l5Var.a).sendRequest(mkeVar, new w95(this, j, bfVarArr, b2, z, mkeVar));
                if (sendRequest != 0) {
                    pm.i3(new x65(this, bfVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = pm.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - pm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        pwb pwbVar;
        pwb pwbVar2;
        kc2 kc2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = jq7.x2;
        mx mxVar = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            jc2 jc2Var = this.S2;
            if (jc2Var == null || jc2Var.b.id != l.longValue()) {
                return;
            }
            jc2 jc2Var2 = this.S2;
            if (jc2Var2.b instanceof wwb) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            l5 l5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !jc2Var2.k())) {
                try {
                    Intent intent = new Intent(this.a2, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", V0());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.T2);
                    intent.putExtra("peerChannelId", this.Q2.channel_id);
                    intent.putExtra("peerChatId", this.Q2.chat_id);
                    intent.putExtra("peerUserId", this.Q2.user_id);
                    intent.putExtra("hash", this.U2);
                    intent.putExtra("peerAccessHash", this.Q2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", l5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                pm.i3(new m95(this, b4), 3000L);
            }
            if (e1() && !this.S2.k()) {
                if (this.n2) {
                    return;
                }
                this.n2 = true;
                dismiss();
                return;
            }
            if (!this.m2 && VoIPService.getSharedInstance() != null) {
                this.S2.b(false);
                Z0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            A1();
            int childCount = mxVar.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = mxVar.getChildAt(i5);
                if (childAt instanceof zd5) {
                    ((zd5) childAt).a(true, false);
                }
            }
            if (this.L4 != null) {
                this.k2 = true;
            } else {
                z0(true);
            }
            I1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.y3 == 4;
            H1(true, booleanValue);
            J1(true);
            if (z && ((b = this.y3) == 1 || b == 0)) {
                Y0().j(38, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playAllowTalkSound();
                }
            }
            if (objArr.length >= 4) {
                Long l2 = (Long) objArr[3];
                long longValue = l2.longValue();
                if (longValue != 0) {
                    if (c1() && (sharedInstance = VoIPService.getSharedInstance()) != null && longValue == sharedInstance.convertingFromCallWithUserId) {
                        return;
                    }
                    try {
                        ArrayList arrayList = rd7.w1(l5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((krb) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (pth.D(longValue)) {
                        w8d b22 = rd7.w1(l5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || hif.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    jlb O0 = rd7.w1(l5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !lc2.r0(O0) || O0.verified || i4 != 0) {
                            Y0().k(0L, 44, O0, this.R2, null, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.z2) {
            ha5 ha5Var = this.S3;
            if (ha5Var.b && this.S2 != null) {
                boolean c = ha5Var.c();
                jc2 jc2Var3 = this.S2;
                if (jc2Var3 != null && ha5Var.b && (kc2Var = ha5Var.e) != null && jc2Var3.d.f(n57.G1(kc2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    kc2 kc2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        kc2 kc2Var3 = (kc2) arrayList2.get(i4);
                        if (this.S2.P.g(n57.G1(kc2Var3.a.peer), null) != null) {
                            pwb pwbVar3 = kc2Var3.a;
                            if (!pwbVar3.muted_by_you && ha5Var.d != n57.G1(pwbVar3.peer)) {
                                kc2Var2 = kc2Var3;
                            }
                        }
                        i4++;
                    }
                    if (kc2Var2 != null) {
                        R0(kc2Var2);
                    }
                }
            }
            ha5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == jq7.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == jq7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = sk.K(getContext(), md6.M0(2131742652, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? lc2.W(this.R2) ? md6.M0(2131742798, null) : md6.M0(2131742665, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? lc2.W(this.R2) ? md6.M0(2131742824, null) : md6.M0(2131742716, null) : b50.k(new StringBuilder(md6.M0(2131751028, null)), "\n", str));
                K.i(new r95(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == jq7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (nlbVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = n57.G1(this.t2);
            jc2 jc2Var4 = this.S2;
            if (jc2Var4 == null || nlbVar.id != (-G1) || (pwbVar2 = (pwb) jc2Var4.d.f(G1)) == null) {
                return;
            }
            pwbVar2.about = nlbVar.about;
            z0(true);
            pm.a4(mxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(md6.M0(TextUtils.isEmpty(pwbVar2.about) ? 2131742852 : 2131742762, null), TextUtils.isEmpty(pwbVar2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == jq7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == jq7.C2) {
            int childCount2 = mxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                z89 J = mxVar.J(mxVar.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof zd5) {
                        zd5 zd5Var = (zd5) view;
                        if (zd5Var.getParticipant() != null) {
                            zd5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == jq7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = n57.G1(this.t2);
            if (this.S2 == null || G12 != l3.longValue() || (pwbVar = (pwb) this.S2.d.f(G12)) == null) {
                return;
            }
            pwbVar.about = ((x8d) objArr[1]).about;
            z0(true);
            pm.a4(mxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(md6.M0(TextUtils.isEmpty(pwbVar.about) ? 2131742853 : 2131742763, null), TextUtils.isEmpty(pwbVar.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == jq7.l0) {
            z0(true);
            pm.a4(mxVar);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = rd7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            pm.a4(mxVar);
            return;
        }
        if (i == jq7.A2) {
            ua5 ua5Var = this.s2;
            if (ua5Var != null) {
                ua5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == jq7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            jb5 jb5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            jb5Var.b(strArr);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        kf5 kf5Var = this.x3;
        if (kf5Var != null) {
            kf5Var.dismiss();
        }
        this.k2 = true;
        jq7.e().k(jq7.G2, new Object[0]);
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        jq7.f(i).n(this, jq7.O0);
        jq7.f(i2).n(this, jq7.x2);
        jq7.f(i2).n(this, jq7.V);
        jq7.f(i2).n(this, jq7.w1);
        jq7.f(i2).n(this, jq7.C2);
        jq7.f(i2).n(this, jq7.G0);
        jq7.f(i2).n(this, jq7.l0);
        jq7.f(i2).n(this, 2);
        jq7.f(i2).n(this, jq7.A2);
        jq7.f(i2).n(this, jq7.z2);
        jq7.f(i2).n(this, jq7.Y3);
        jq7.e().n(this, jq7.W4);
        jq7.e().n(this, jq7.E2);
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.a2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.a2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                Y0().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        jc2 jc2Var = this.S2;
        return jc2Var != null && jc2Var.b.rtmp_stream;
    }

    public final void f1(LaunchActivity launchActivity, jc2 jc2Var, View view, int i) {
        jlb jlbVar;
        final Long l;
        boolean z;
        final ic2 ic2Var;
        if (view instanceof bc5) {
            R0(((bc5) view).getParticipant());
            return;
        }
        if (view instanceof zd5) {
            w1((zd5) view);
            return;
        }
        boolean z2 = view instanceof cc5;
        final byte b = 0;
        final byte b2 = 1;
        qb5 qb5Var = this.H1;
        if (!z2) {
            if (i != qb5Var.x) {
                if (i != qb5Var.y) {
                    if (i == qb5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                jc2 jc2Var2 = this.S2;
                if (jc2Var2 == null || jc2Var2.b == null) {
                    return;
                }
                pif pifVar = new pif(launchActivity, this.a, new d53());
                jc2 jc2Var3 = this.S2;
                pifVar.r2.addAll(jc2Var3 != null ? (Collection) Collection.-EL.stream(jc2Var3.e).map(new p10((byte) 8)).collect(Collectors.toSet()) : null);
                pifVar.b1(false, true);
                pifVar.q2 = new m95(this, (byte) 9);
                pifVar.b1(false, true);
                pifVar.s2 = new de2((Object) this, (Object) jc2Var, (byte) 26);
                pifVar.show();
                return;
            }
            if (lc2.T(this.R2) && (jlbVar = this.R2) != null && !jlbVar.megagroup && lc2.t0(jlbVar)) {
                W0(false);
                return;
            }
            l5 l5Var = this.m1;
            nlb P0 = rd7.w1(l5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = l5Var.a;
                jlb jlbVar2 = this.R2;
                jc2 jc2Var4 = this.S2;
                kf5 kf5Var = new kf5(context, i2, jlbVar2, P0, jc2Var4.d, jc2Var4.n);
                this.x3 = kf5Var;
                kf5Var.setOnDismissListener(new r95(this, (byte) 3));
                kf5 kf5Var2 = this.x3;
                kf5Var2.Z1 = new aa5(this);
                kf5Var2.show();
                return;
            }
            return;
        }
        cc5 cc5Var = (cc5) view;
        if (cc5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", cc5Var.getUser().id);
                if (cc5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - qb5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - qb5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - qb5Var.f;
                    if (this.k2) {
                        if (i5 >= 0) {
                            ArrayList arrayList = this.y2;
                            if (i5 < arrayList.size()) {
                                l = (Long) arrayList.get(i5);
                                z = false;
                            }
                        }
                        l = null;
                        z = false;
                    } else {
                        if (i5 >= 0 && i5 < this.S2.j.size()) {
                            l = (Long) this.S2.j.get(i5);
                            z = false;
                        }
                        l = null;
                        z = false;
                    }
                    if (!z || (ic2Var = (ic2) this.S2.k.get(l)) == null) {
                    }
                    uv5 I = uv5.I(this.c, this.K0, cc5Var);
                    I.l(R.drawable.msg_endcall, md6.M0(2131749102, null), new Runnable(this) { // from class: u95
                        public final /* synthetic */ vb5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ic2 ic2Var2 = ic2Var;
                            final vb5 vb5Var = this.b;
                            final byte b5 = 1;
                            vb5Var.getClass();
                            switch (b3) {
                                case 0:
                                    vje vjeVar = new vje();
                                    vjeVar.msg_id = ic2Var2.a;
                                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(vjeVar, new RequestDelegate() { // from class: v95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b6 = b5;
                                            vb5 vb5Var2 = vb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    jc2 jc2Var5 = vb5Var.S2;
                                    if (jc2Var5 != null) {
                                        ic2Var2.b = false;
                                        jc2Var5.k.put(l2, ic2Var2);
                                        vb5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vje vjeVar2 = new vje();
                                    vjeVar2.msg_id = ic2Var2.a;
                                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(vjeVar2, new RequestDelegate() { // from class: v95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b6 = b4;
                                            vb5 vb5Var2 = vb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ic2Var2.a));
                                    rd7.w1(vb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    jc2 jc2Var6 = vb5Var.S2;
                                    if (jc2Var6 != null) {
                                        jc2Var6.j.remove(l2);
                                        vb5Var.S2.n.remove(l2);
                                        vb5Var.S2.k.remove(l2);
                                        vb5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ic2Var.a());
                    I.b(R.drawable.msg_remove, md6.M0(2131749113, null), new Runnable(this) { // from class: u95
                        public final /* synthetic */ vb5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ic2 ic2Var2 = ic2Var;
                            final vb5 vb5Var = this.b;
                            final byte b5 = 1;
                            vb5Var.getClass();
                            switch (b3) {
                                case 0:
                                    vje vjeVar = new vje();
                                    vjeVar.msg_id = ic2Var2.a;
                                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(vjeVar, new RequestDelegate() { // from class: v95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b6 = b5;
                                            vb5 vb5Var2 = vb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    jc2 jc2Var5 = vb5Var.S2;
                                    if (jc2Var5 != null) {
                                        ic2Var2.b = false;
                                        jc2Var5.k.put(l2, ic2Var2);
                                        vb5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vje vjeVar2 = new vje();
                                    vjeVar2.msg_id = ic2Var2.a;
                                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(vjeVar2, new RequestDelegate() { // from class: v95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b6 = b4;
                                            vb5 vb5Var2 = vb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof k8d)) {
                                                        vb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        rd7.w1(vb5Var2.a).d4((k8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ic2Var2.a));
                                    rd7.w1(vb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    jc2 jc2Var6 = vb5Var.S2;
                                    if (jc2Var6 != null) {
                                        jc2Var6.j.remove(l2);
                                        vb5Var.S2.n.remove(l2);
                                        vb5Var.S2.k.remove(l2);
                                        vb5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(eve.a0(pm.M(8.0f), pm.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - qb5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - qb5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // ny0
    public final boolean g0() {
        s5 = true;
        jq7.e().k(jq7.G2, new Object[0]);
        ad5.k(getContext());
        return false;
    }

    public final void g1(ny0 ny0Var, bf bfVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof ku1) {
            boolean pa = ((ku1) eVar).pa();
            this.p2 = true;
            this.q2 = true;
            pm.i3(new hi((Object) ny0Var, (Object) editTextBoldCursor, z, (Object) bfVar, (byte) 20), pa ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (ny0Var != null) {
            ny0Var.s0(true);
        } else if (bfVar != null) {
            bfVar.l(true);
        }
        if (z) {
            pm.i3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((uc5) arrayList.get(i)).j(false);
        }
        eb5 eb5Var = this.D1;
        u4g u4gVar = eb5Var.w;
        if (u4gVar != null) {
            u4gVar.b(false);
        }
        eb5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            this.g4.G(pvVar, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((uc5) arrayList.get(i)).j(true);
        }
        eb5 eb5Var = this.D1;
        u4g u4gVar = eb5Var.w;
        if (u4gVar != null) {
            u4gVar.b(true);
        }
        eb5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        String str4;
        String str5;
        if (e1() && str != null) {
            str2 = null;
        }
        if (z2) {
            if (str == null) {
                str = str2;
            }
            pm.g(str);
            if (pm.H3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof ku1) {
                z3 = ((ku1) eVar).pa();
                this.q2 = true;
                this.p2 = true;
                if (str == null && str2 == null) {
                    str4 = str;
                    str3 = null;
                } else {
                    str3 = str;
                    str4 = str2;
                }
                if (str3 == null || !z) {
                    str5 = str4;
                } else {
                    str5 = lc2.W(this.R2) ? md6.a0("VoipChannelInviteText", null, 2131742826, str4) : md6.a0("VoipGroupInviteText", null, 2131742718, str4);
                }
                v vVar = new v(this, getContext(), str5, str3, str4, str3);
                this.j2 = vVar;
                vVar.m2 = new ma5(this);
                vVar.setOnDismissListener(new r95(this, (byte) 2));
                pm.i3(new m95(this, (byte) 6), !z3 ? 200L : 0L);
            }
        }
        z3 = false;
        if (str == null) {
        }
        str3 = str;
        str4 = str2;
        if (str3 == null) {
        }
        str5 = str4;
        v vVar2 = new v(this, getContext(), str5, str3, str4, str3);
        this.j2 = vVar2;
        vVar2.m2 = new ma5(this);
        vVar2.setOnDismissListener(new r95(this, (byte) 2));
        pm.i3(new m95(this, (byte) 6), !z3 ? 200L : 0L);
    }

    public final void l1() {
        jc2 jc2Var = this.S2;
        if (jc2Var == null || jc2Var.b == null) {
            return;
        }
        bf bfVar = new bf(3, null, getContext());
        bfVar.r(300L);
        dke dkeVar = new dke();
        k0c k0cVar = new k0c();
        dkeVar.call = k0cVar;
        lwb lwbVar = this.S2.b;
        k0cVar.id = lwbVar.id;
        k0cVar.access_hash = lwbVar.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(dkeVar, new to0((Object) this, (Object) bfVar, (Object) dkeVar, (byte) 29));
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(eve.v0(null, eve.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = eve.Qg;
                t7Var.P(eve.v0(null, i, false), false);
                t7Var.P(eve.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(eve.v0(null, eve.Ng, false));
            }
            int v0 = eve.v0(null, eve.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, eve.v0(null, eve.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [ave, boolean[], java.lang.String, te] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [ave, java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void n1(pwb pwbVar, final long j, int i) {
        String str;
        ?? r14;
        TextView textView;
        int i2;
        String str2;
        String str3;
        ?? r15;
        int i3;
        String str4;
        int i4;
        EditText editText;
        boolean z;
        FrameLayout frameLayout;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            l5 l5Var = this.m1;
            TLObject b2 = j > 0 ? rd7.w1(l5Var.a).b2(Long.valueOf(j)) : rd7.w1(l5Var.a).O0(Long.valueOf(-j));
            byte b = 8;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(b2, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, b2, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = eve.Yg;
                bf bfVar = alertDialog$Builder.a;
                bfVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = eve.Qg;
                fwe.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((md6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                md0 md0Var = new md0((ave) null);
                md0Var.s(pm.M(12.0f));
                vf0 vf0Var = new vf0(getContext());
                vf0Var.setRoundRadius(pm.M(20.0f));
                frameLayout2.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                md0Var.q(b2);
                boolean z2 = b2 instanceof w8d;
                if (z2) {
                    w8d w8dVar = (w8d) b2;
                    vf0Var.h(w8dVar, md0Var);
                    str = hif.k(w8dVar, true);
                } else {
                    jlb jlbVar = (jlb) b2;
                    vf0Var.h(jlbVar, md0Var);
                    str = jlbVar.title;
                }
                TextView textView3 = new TextView(getContext());
                vd4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((md6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                jlb jlbVar2 = this.R2;
                String str5 = jlbVar2 != null ? jlbVar2.title : "";
                if (i != 2) {
                    textView3.setText(md6.M0(2131742748, null));
                    s98.p(null, null, 2131742749, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(md6.M0(2131742767, null));
                    s98.p(null, null, 2131742768, new Object[]{str}, textView2);
                } else {
                    textView3.setText(md6.M0(2131742691, null));
                    if (lc2.W(this.R2)) {
                        s98.p(null, null, 2131742810, new Object[]{str, str5}, textView2);
                    } else {
                        s98.p(null, null, 2131742692, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = md6.a0;
                frameLayout2.addView(textView3, f2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(md6.M0(2131742657, null), new ju3(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder.j(md6.M0(2131742750, null), new tt0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(md6.M0(2131752532, r14), r14);
                bfVar.k(eve.v0(r14, eve.dh, false));
                bfVar.show();
                if (i != 2 || (textView = (TextView) bfVar.d(-1)) == null) {
                    return;
                }
                fwe.X(textView, eve.eh, r14);
                return;
            }
            byte b3 = 6;
            if (i == 6) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.u0(new ku1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof ku1) && ((ku1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new ku1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            if (i == 9) {
                jp5 jp5Var = this.Z3;
                if (jp5Var == null || !jp5Var.g()) {
                    w8d f = yhf.h(l5Var.a).f();
                    jp5 jp5Var2 = new jp5(0, true, true);
                    this.Z3 = jp5Var2;
                    jp5Var2.L = true;
                    jp5Var2.V = true;
                    jp5Var2.K = true;
                    jp5Var2.N = true;
                    jp5Var2.W = true;
                    jp5Var2.a = this.a2.O().getLastFragment();
                    jp5 jp5Var3 = this.Z3;
                    gb5 gb5Var = new gb5(this, j);
                    this.a4 = gb5Var;
                    jp5Var3.b = gb5Var;
                    u9d u9dVar = f.photo;
                    jp5Var3.n((u9dVar == null || u9dVar.photo_big == null || (u9dVar instanceof w9d)) ? false : true, new m95(this, b), new j5(b3), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = pwbVar.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = sk.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? md6.M0(2131743116, null) : md6.M0(2131751382, null);
                final bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M0;
                bfVar2.X = md6.M0(j > 0 ? 2131742742 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (rd7.w1(i7).P0(j2) == null) {
                        rd7.w1(i7).h3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = eve.Qg;
                fwe.X(editText2, i8, null);
                editText2.setHint(j > 0 ? md6.M0(2131743116, null) : md6.M0(2131751382, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(eve.R(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : jq7.d4;
                jj jjVar = new jj(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = jjVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(eve.v0(null, eve.v6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, f2i.d(20, 20.0f, md6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(md6.a0 ? pm.M(24.0f) : 0, pm.M(8.0f), md6.a0 ? 0 : pm.M(24.0f), pm.M(8.0f));
                editText2.addTextChangedListener(new kj(i9, numberTextView));
                pm.Y3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final gh ghVar = new gh(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(md6.M0(2131745475, null), ghVar);
                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                bfVar2.R = new qg(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, f2i.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                pm.J3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            bf bfVar3 = bfVar2;
                            if (bfVar3.isShowing()) {
                                ghVar.r(bfVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                bfVar2.k(eve.v0(null, eve.dh, false));
                bfVar2.show();
                bfVar2.p(eve.v0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, b2, 35);
                    sharedInstance.setParticipantVolume(pwbVar, 0);
                    return;
                }
                if ((pwbVar.flags & 128) == 0 || pwbVar.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, null, null, null);
                } else {
                    pwbVar.volume = 10000;
                    pwbVar.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(pwbVar, lc2.H(pwbVar));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = sk.a;
            if (pth.D(j)) {
                w8d b22 = rd7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = rd7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742761;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742760;
            }
            String M02 = md6.M0(i3, r15);
            bf bfVar3 = alertDialog$Builder3.a;
            bfVar3.V = M02;
            LinearLayout j3 = s98.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = eve.Qg;
            fwe.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(md6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742759;
            }
            editText3.setHint(md6.M0(i4, str4));
            editText3.setBackground(eve.R(context2));
            editText3.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                fwe.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(md6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(md6.M0(2131748668, null));
                editText.setBackground(eve.R(context2));
                editText.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            } else {
                editText = null;
            }
            pm.J3(editText3);
            j3.addView(editText3, f2i.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, f2i.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            bh bhVar = new bh(editText3, j, i10, editText4);
            alertDialog$Builder3.j(md6.M0(2131745475, null), bhVar);
            alertDialog$Builder3.g(md6.M0(2131752532, null), null);
            byte b4 = 0;
            bfVar3.R = new ch(editText3, editText4, b4);
            bfVar3.k(eve.v0(null, eve.dh, false));
            bfVar3.show();
            bfVar3.p(eve.v0(null, i11, false));
            dh dhVar = new dh(bfVar3, bhVar, b4);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(dhVar);
            } else {
                editText3.setOnEditorActionListener(dhVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o1(boolean z, zd5 zd5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        uc5 uc5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        uc5 uc5Var2;
        uc5 uc5Var3;
        float paddingLeft = this.b.getPaddingLeft() + pm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + pm.M(14.0f);
        boolean z3 = this.P4;
        ja5 ja5Var = this.k1;
        mx mxVar = this.I1;
        if (z3) {
            f2 = (mxVar.getX() + (zd5Var.getX() + zd5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (mxVar.getY() + (zd5Var.getY() + zd5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = zd5Var.getAvatarImageView().getMeasuredHeight() / mxVar.getMeasuredWidth();
            i = (int) ((zd5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (ja5Var.H0.k(ja5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            bc5 bc5Var = this.M4;
            ha5 ha5Var = this.S3;
            if (bc5Var == null || !z2) {
                zb5 zb5Var = this.O4;
                if (zb5Var != null) {
                    uc5 uc5Var4 = this.N4;
                    pv pvVar = this.d4;
                    if (uc5Var4 == null) {
                        float x = (ha5Var.getX() + (pvVar.getX() + (this.O4.getX() + zb5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ha5Var.getY() + (pvVar.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / mxVar.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (uc5Var = this.N4) != null) {
                            uc5Var.invalidate();
                            ha5Var.invalidate();
                            uc5 uc5Var5 = this.N4;
                            uc5Var5.h = false;
                            uc5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (ha5Var.getX() + (pvVar.getX() + zb5Var.getX())) - paddingLeft;
                        f = (ha5Var.getY() + (pvVar.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    uc5Var.invalidate();
                    ha5Var.invalidate();
                    uc5 uc5Var52 = this.N4;
                    uc5Var52.h = false;
                    uc5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (mxVar.getX() + bc5Var.getX()) - paddingLeft;
                f = ((mxVar.getY() + this.M4.getY()) + pm.M(2.0f)) - paddingTop;
                i = 0;
                f2 = x2;
            }
            f3 = 1.0f;
            if (!this.D4) {
            }
        }
        final float f6 = f;
        final float f7 = f3;
        final int i2 = i;
        ia5 ia5Var = this.s4;
        if (z) {
            la5 la5Var = this.r4;
            la5Var.setScaleX(f7);
            la5Var.setScaleY(f7);
            la5Var.setTranslationX(f2);
            la5Var.setTranslationY(f6);
            ia5Var.setAlpha(0.0f);
        }
        ja5Var.N(i2, i2);
        if (this.Y3) {
            wb wbVar = this.T3;
            if (z) {
                wbVar.setAlpha(0.0f);
            }
            qm8.t(wbVar.animate(), z ? 1.0f : 0.0f, 220L);
        }
        qm8.t(ia5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (uc5Var3 = this.N4) != null) {
            uc5Var3.h = false;
            uc5Var3.j(true);
            if (ja5Var.H0.k(ja5Var.getCurrentItem()) != 0) {
                qc5 qc5Var = this.N4.a;
                qc5Var.I = false;
                c = 0;
                qc5Var.J = 0L;
                this.M4 = null;
                if (z) {
                    f4 = 1.0f;
                    f5 = 0.0f;
                } else {
                    f4 = 0.0f;
                    f5 = 1.0f;
                }
                float[] fArr = new float[2];
                fArr[c] = f4;
                fArr[1] = f5;
                ofFloat = ValueAnimator.ofFloat(fArr);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o95
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        vb5 vb5Var = vb5.this;
                        vb5Var.V3 = floatValue;
                        vb5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        la5 la5Var2 = vb5Var.r4;
                        la5Var2.setScaleX(f8);
                        la5Var2.setScaleY(f8);
                        la5Var2.setTranslationX((1.0f - vb5Var.V3) * f2);
                        la5Var2.setTranslationY((1.0f - vb5Var.V3) * f6);
                        if (!vb5Var.Y3) {
                            vb5Var.K4.setAlpha((int) (vb5Var.V3 * 100.0f));
                        }
                        uc5 uc5Var6 = vb5Var.N4;
                        if (uc5Var6 != null) {
                            uc5Var6.a.setRoundCorners((1.0f - vb5Var.V3) * pm.M(8.0f));
                        }
                        la5Var2.invalidate();
                        vb5Var.b.invalidate();
                        ja5 ja5Var2 = vb5Var.k1;
                        int i3 = (int) ((1.0f - vb5Var.V3) * i2);
                        ja5Var2.N(i3, i3);
                    }
                });
                this.R4 = jq7.f(this.m1.a).p(new int[]{jq7.d0, jq7.a2, jq7.C}, this.R4, true);
                uc5Var2 = this.M4 != null ? this.N4 : null;
                if (uc5Var2 != null) {
                    uc5Var2.f = true;
                }
                ofFloat.addListener(new ux((Object) this, (Object) uc5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(q33.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(q33.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    qc5 qc5Var2 = this.N4.a;
                    if (qc5Var2.I) {
                        qc5Var2.K.add(ofFloat);
                    } else {
                        ofFloat.start();
                    }
                }
                E0();
            }
        }
        c = 0;
        if (z) {
        }
        float[] fArr2 = new float[2];
        fArr2[c] = f4;
        fArr2[1] = f5;
        ofFloat = ValueAnimator.ofFloat(fArr2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o95
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb5 vb5Var = vb5.this;
                vb5Var.V3 = floatValue;
                vb5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                la5 la5Var2 = vb5Var.r4;
                la5Var2.setScaleX(f8);
                la5Var2.setScaleY(f8);
                la5Var2.setTranslationX((1.0f - vb5Var.V3) * f2);
                la5Var2.setTranslationY((1.0f - vb5Var.V3) * f6);
                if (!vb5Var.Y3) {
                    vb5Var.K4.setAlpha((int) (vb5Var.V3 * 100.0f));
                }
                uc5 uc5Var6 = vb5Var.N4;
                if (uc5Var6 != null) {
                    uc5Var6.a.setRoundCorners((1.0f - vb5Var.V3) * pm.M(8.0f));
                }
                la5Var2.invalidate();
                vb5Var.b.invalidate();
                ja5 ja5Var2 = vb5Var.k1;
                int i3 = (int) ((1.0f - vb5Var.V3) * i2);
                ja5Var2.N(i3, i3);
            }
        });
        this.R4 = jq7.f(this.m1.a).p(new int[]{jq7.d0, jq7.a2, jq7.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (uc5Var2 != null) {
        }
        ofFloat.addListener(new ux((Object) this, (Object) uc5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(q33.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        E0();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        mx mxVar = this.I1;
        if (mxVar.getVisibility() == 0) {
            pm.a4(mxVar);
        }
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            pm.a4(pvVar);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((uc5) arrayList.get(i)).j(true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        ua5 ua5Var = this.s2;
        if (ua5Var != null) {
            ua5Var.a(false, false);
            return;
        }
        if (this.X3) {
            P0(true);
        } else if (this.S3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((uc5) arrayList.get(i)).j(true);
        }
        ua5 ua5Var = this.s2;
        if (ua5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        ua5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.L3 = i;
        H1(isShowing(), false);
    }

    public final void p1(h1d h1dVar) {
        j0c h;
        this.z1.setText("");
        jc2 jc2Var = this.S2;
        if (jc2Var == null || jc2Var.b == null || (h = jc2Var.h(jc2Var.a)) == null) {
            return;
        }
        jc2 jc2Var2 = this.S2;
        long j = jc2Var2.b.id;
        ylc ylcVar = jc2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(ylcVar != null ? pth.n(ylcVar) : yhf.h(this.a).n, h1dVar, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        ha5 ha5Var = this.S3;
        float max = Math.max(f, ha5Var == null ? 0.0f : ha5Var.c);
        int i = eve.Sg;
        int v0 = eve.v0(null, i, false);
        int i2 = eve.Pg;
        int U0 = pm.U0(f, 1.0f, v0, eve.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.J(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = pm.U0(max, 1.0f, eve.v0(null, i, false), eve.v0(null, i2, false));
        int U02 = pm.U0(f, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, eve.ch, false));
        jb5 jb5Var = this.h2;
        if (jb5Var != null) {
            jb5Var.j = U02;
            wb wbVar = jb5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        mx mxVar = this.I1;
        mxVar.setGlowColor(U02);
        byte b = this.y3;
        if (b == 3 || d1(b)) {
            this.u1.invalidate();
        }
        View view = this.y4;
        if (view != null) {
            int i3 = this.N3;
            int[] iArr = this.B4;
            iArr[0] = i3;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.A4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.A4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.z4.setBackgroundColor(iArr[0]);
        }
        int U03 = pm.U0(f, 1.0f, eve.v0(null, eve.mh, false), eve.v0(null, eve.nh, false));
        this.s1.a(U03, U03);
        int U04 = pm.U0(f, 1.0f, eve.v0(null, eve.Ug, false), eve.v0(null, eve.Xg, false));
        int U05 = pm.U0(f, 1.0f, eve.v0(null, eve.Vg, false), eve.v0(null, eve.ah, false));
        int u0 = eve.u0(eve.xi, this.K0);
        int childCount = mxVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = mxVar.getChildAt(i4);
            if (childAt instanceof td5) {
                td5 td5Var = (td5) childAt;
                if (c1()) {
                    td5Var.a(u0, u0);
                } else {
                    td5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof zd5;
                kz0 kz0Var = this.G1;
                if (z) {
                    ((zd5) childAt).f(kz0Var.getTag() != null ? eve.ah : eve.Vg, U05);
                } else if (childAt instanceof cc5) {
                    ((cc5) childAt).a(kz0Var.getTag() != null ? eve.ah : eve.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        mxVar.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        ele eleVar = new ele();
        jc2 jc2Var = this.S2;
        eleVar.call = jc2Var.h(jc2Var.a);
        eleVar.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        kp3 kp3Var = Utilities.d;
        Objects.requireNonNull(kp3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(eleVar, new ce2(kp3Var, b), new t95(this, b));
    }

    public final void s1(float f) {
        mx mxVar;
        pwb pwbVar;
        z89 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        jc2 jc2Var = this.S2;
        if (jc2Var == null || (mxVar = this.I1) == null || (pwbVar = (pwb) jc2Var.d.f(n57.G1(this.t2))) == null) {
            return;
        }
        ha5 ha5Var = this.S3;
        if (ha5Var.b) {
            int i = 0;
            while (true) {
                pv pvVar = this.d4;
                if (i >= pvVar.getChildCount()) {
                    break;
                }
                zb5 zb5Var = (zb5) pvVar.getChildAt(i);
                if (n57.G1(zb5Var.getParticipant().peer) == n57.G1(pwbVar.peer)) {
                    zb5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(pwbVar);
            if (indexOf >= 0 && (N = mxVar.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof zd5) {
                    ((zd5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ha5Var.i(pwbVar, f * 15.0f);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.U4 = i;
        this.V4 = i2;
        this.W4 = i3;
        this.X4 = i4;
        this.Y4 = i5;
        this.Z4 = i6;
        this.a5 = i7;
        this.b5 = i8;
        this.c5 = i9;
        this.d5 = i10;
        this.e5 = i11;
        this.f5 = i12;
        this.g5 = i13;
        this.h5 = i14;
        this.i5 = i15;
        this.j5 = i16;
    }

    public final void u1(float f) {
        int i;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - pm.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        ha5 ha5Var = this.S3;
        w8 w8Var = this.X2;
        fa5 fa5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - pm.M(14.0f))));
            i = (int) (pm.M(pm.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = op1.f(min, 0.1f, 1.2f, 1.0f);
            fa5Var.setScaleX(Math.max(0.9f, f3));
            fa5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            fa5Var.setAlpha((1.0f - ha5Var.c) * Math.max(0.0f, f4));
            w8Var.setScaleX(Math.max(0.9f, f3));
            w8Var.setScaleY(Math.max(0.9f, f3));
            w8Var.setAlpha((1.0f - ha5Var.c) * Math.max(0.0f, f4));
        } else {
            fa5Var.setScaleX(1.0f);
            fa5Var.setScaleY(1.0f);
            fa5Var.setAlpha(1.0f - ha5Var.c);
            w8Var.setScaleX(1.0f);
            w8Var.setScaleY(1.0f);
            w8Var.setAlpha(1.0f - ha5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        nj njVar = this.J1;
        if (njVar != null) {
            njVar.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (lc2.w(2, r35.R2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof unb) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0313, code lost:
    
        if (r12 == (-V0())) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02b1, code lost:
    
        if (r2.admin_rights.manage_call != false) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011c  */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67, types: [android.graphics.drawable.Drawable, boolean[]] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w1(View view) {
        zd5 zd5Var;
        tb5 tb5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        lwb lwbVar;
        long j;
        vo5 m;
        vo5 m2;
        boolean z2;
        gb5 gb5Var;
        TLRPC.FileLocation fileLocation;
        int x;
        int y;
        float y2;
        int measuredHeight;
        int i2;
        boolean z3;
        ?? r52;
        String str;
        String str2;
        int i3;
        String str3;
        int i4;
        xnb xnbVar;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                P0(true);
                return false;
            }
            cb5 cb5Var = this.T4;
            if (cb5Var != null) {
                cb5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof bc5) {
                bc5 bc5Var = (bc5) view;
                if (bc5Var.getParticipant() != this.S2.z) {
                    zd5Var = new zd5(bc5Var.getContext());
                    zd5Var.e(this.m1, bc5Var.getParticipant().a, this.S2, n57.G1(this.t2), null, false);
                    cn cnVar = zd5Var.s;
                    if (cnVar != null) {
                        cnVar.f();
                    }
                    this.P4 = false;
                    this.M4 = bc5Var;
                    this.N4 = bc5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(zd5Var, f2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (zd5Var != null) {
                        boolean z4 = (t5 || u5 || pm.E) ? false : true;
                        pwb participant = zd5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new fq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new n95(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            bb5 bb5Var = new bb5(getContext(), linearLayout, linearLayout2);
                            bb5Var.setMinimumWidth(pm.M(240.0f));
                            bb5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = pm.U0(this.M3, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, eve.ch, false));
                            if (linearLayout2 == null || zd5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                tb5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                bb5Var.addView(linearLayout2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                tb5Var = new tb5(this, getContext(), participant);
                                linearLayout2.addView(tb5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(pm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            bb5Var.addView(linearLayout, f2i.k(0.0f, tb5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            je jeVar = new je(getContext(), bb5Var);
                            jeVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jeVar, f2i.c(-2.0f, -2));
                            long G1 = n57.G1(participant.peer);
                            tb5 tb5Var2 = tb5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof umc;
                            l5 l5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (lc2.T(this.R2)) {
                                rd7 w1 = rd7.w1(l5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                xj6 xj6Var = (xj6) w1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = xj6Var == null ? null : (TLRPC.ChannelParticipant) xj6Var.f(j2);
                                if (channelParticipant != null) {
                                    if (!(channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
                                    }
                                    z = true;
                                }
                                z = false;
                            } else {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                                nlb P0 = rd7.w1(l5Var.a).P0(V0());
                                if (P0 != null && (xnbVar = P0.participants) != null) {
                                    int size = xnbVar.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        qnb qnbVar = P0.participants.participants.get(i5);
                                        nlb nlbVar = P0;
                                        int i6 = size;
                                        if (qnbVar.user_id != participant.peer.user_id) {
                                            i5++;
                                            P0 = nlbVar;
                                            size = i6;
                                        } else if (!(qnbVar instanceof snb)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (zd5Var.c()) {
                                if (c1() && zd5Var.O) {
                                    str = null;
                                    b50.t(null, 2131742740, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(md6.M0(zd5Var.b.getImageReceiver().D() ? 2131742851 : 2131742588, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (G1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742853;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742763;
                                    }
                                    arrayList.add(md6.M0(i4, str3));
                                } else {
                                    arrayList.add(md6.M0(TextUtils.isEmpty(str4) ? 2131742852 : 2131742762, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (G1 > 0) {
                                    i3 = 2131742761;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742760;
                                }
                                arrayList.add(md6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        b50.u(null, 2131742664, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    b50.u(null, 2131742705, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(md6.M0(2131742746, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                ylc ylcVar = participant.peer;
                                if (ylcVar != null) {
                                    long j3 = ylcVar.channel_id;
                                    if (j3 != 0 && !lc2.m0(this.a, j3)) {
                                        b50.t(null, 2131742699, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            jc2 jc2Var = this.S2;
                                            if (jc2Var != null && (lwbVar = jc2Var.b) != null && lwbVar.creator) {
                                                b50.t(null, 2131742657, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                b50.t(null, 2131742697, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    b50.u(null, 2131742664, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    b50.u(null, 2131742704, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                ylc ylcVar2 = participant.peer;
                                if (ylcVar2 != null) {
                                    long j4 = ylcVar2.channel_id;
                                    if (j4 != 0 && !lc2.m0(this.a, j4)) {
                                        b50.u(null, 2131742699, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                b50.u(null, 2131742698, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = eve.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(eve.v0(null, i8, false), eve.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = eve.eh;
                                    c8Var.d(eve.v0(null, i9, false), eve.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(eve.v0(r52, eve.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                pwb pwbVar = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new eh((Object) this, i7, (Object) arrayList4, (Object) pwbVar, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = pwbVar;
                            }
                            jeVar.addView(bb5Var, f2i.x(-2, -2, 51));
                            mx mxVar = this.I1;
                            mxVar.I0();
                            this.Q1.X = false;
                            this.L4 = zd5Var;
                            zd5Var.setAboutVisible(true);
                            this.b.invalidate();
                            mxVar.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (G1 > 0) {
                                int i10 = l5Var.a;
                                int i11 = l5Var.a;
                                w8d b2 = rd7.w1(i10).b2(Long.valueOf(G1));
                                m = vo5.m(i11, 0, b2);
                                m2 = vo5.m(i11, 1, b2);
                                j = G1;
                                if (rd7.w1(this.a).c2(j) == null) {
                                    rd7.w1(this.a).r3(0, b2, false);
                                }
                            } else {
                                j = G1;
                                int i12 = l5Var.a;
                                int i13 = l5Var.a;
                                jlb O0 = rd7.w1(i12).O0(Long.valueOf(-j));
                                m = vo5.m(i13, 0, O0);
                                m2 = vo5.m(i13, 1, O0);
                            }
                            uc5 uc5Var = this.N4;
                            boolean z7 = uc5Var != null && uc5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    vf0 avatarImageView = this.L4.getAvatarImageView();
                                    ja5 ja5Var = this.k1;
                                    ja5Var.setParentAvatarImage(avatarImageView);
                                    ja5Var.setHasActiveVideo(z7);
                                    ja5Var.M(j, true);
                                    ja5Var.setCreateThumbFromParent(true);
                                    ja5Var.H(null, m, m2, true);
                                    uc5 uc5Var2 = this.N4;
                                    if (uc5Var2 != null) {
                                        uc5Var2.h = true;
                                        uc5Var2.j(true);
                                    }
                                    if (n57.G1(this.t2) == j && this.Z3 != null && (gb5Var = this.a4) != null && (fileLocation = gb5Var.c) != null) {
                                        ja5Var.A(gb5Var.d, vo5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, f2i.c(-2.0f, -2));
                                this.Y3 = true;
                                wb wbVar = this.T3;
                                if (wbVar == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - pm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -pm.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(im2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -pm.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / jq7.J2));
                                    wbVar.setBackground(new BitmapDrawable(createBitmap));
                                    wbVar.setAlpha(0.0f);
                                    wbVar.setVisibility(0);
                                    wbVar.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (tb5Var2 != null) {
                                    tb5Var2.invalidate();
                                }
                                o1(z8, zd5Var);
                                zb5 zb5Var = this.O4;
                                if (zb5Var != null) {
                                    zb5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            cb5 cb5Var2 = new cb5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = cb5Var2;
                            cb5Var2.e = true;
                            cb5Var2.c = (short) 220;
                            cb5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            zb5 zb5Var2 = this.O4;
                            if (zb5Var2 != null) {
                                boolean z9 = t5;
                                ha5 ha5Var = this.S3;
                                pv pvVar = this.d4;
                                if (z9) {
                                    x = pm.M(32.0f) + (((int) (ha5Var.getX() + (pvVar.getX() + zb5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ha5Var.getY() + (pvVar.getY() + this.O4.getY()))) - pm.M(6.0f);
                                } else {
                                    int x2 = ((int) (ha5Var.getX() + (pvVar.getX() + zb5Var2.getX()))) - pm.M(14.0f);
                                    y = (int) ((ha5Var.getY() + (pvVar.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((mxVar.getX() + mxVar.getMeasuredWidth()) + pm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = zd5Var.getY() + mxVar.getY();
                                    measuredHeight = zd5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + mxVar.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) mxVar.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(mxVar, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, hp.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof zb5) {
                    zb5 zb5Var3 = (zb5) view;
                    if (zb5Var3.getParticipant() != this.S2.z.a) {
                        zd5Var = new zd5(zb5Var3.getContext());
                        zd5Var.e(this.m1, zb5Var3.getParticipant(), this.S2, n57.G1(this.t2), null, false);
                        cn cnVar2 = zd5Var.s;
                        if (cnVar2 != null) {
                            cnVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = zb5Var3;
                        uc5 renderer = zb5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(zd5Var, f2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    zd5Var = (zd5) view;
                    this.P4 = true;
                }
                if (zd5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            zh5 zh5Var = new zh5(8, null, getContext(), true);
            this.e2 = zh5Var;
            zh5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, f2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = lc2.W(this.R2);
            zh5 zh5Var2 = this.e2;
            if (W) {
                zh5Var2.setText(md6.M0(2131742811, null));
            } else {
                zh5Var2.setText(md6.M0(2131742693, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-pm.m);
        this.e2.c(view);
    }

    public final void y1() {
        jc2 jc2Var = this.S2;
        if (jc2Var == null || jc2Var.b == null) {
            return;
        }
        ele eleVar = new ele();
        jc2 jc2Var2 = this.S2;
        eleVar.call = jc2Var2.h(jc2Var2.a);
        eleVar.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        kp3 kp3Var = Utilities.d;
        Objects.requireNonNull(kp3Var);
        connectionsManager.sendRequestTyped(eleVar, new ce2(kp3Var, (byte) 0), new t95(this, (byte) 1));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0246 A[EDGE_INSN: B:119:0x0246->B:120:0x0246 BREAK  A[LOOP:2: B:94:0x0202->B:101:0x0241], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02af A[LOOP:3: B:140:0x02a9->B:142:0x02af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019f A[LOOP:1: B:88:0x019d->B:89:0x019f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0206  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(boolean z) {
        mx mxVar;
        qb5 qb5Var;
        ha5 ha5Var;
        mx mxVar2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        mx mxVar3;
        ha5 ha5Var2;
        boolean z3;
        pv pvVar;
        ?? r0;
        ?? r8;
        jc2 jc2Var;
        boolean z4;
        kc2 kc2Var;
        kc2 kc2Var2;
        z89 J;
        o53 o53Var;
        vb5 vb5Var = this;
        qb5 qb5Var2 = vb5Var.H1;
        ha5 ha5Var3 = vb5Var.S3;
        if (ha5Var3 == null || (mxVar = vb5Var.I1) == null || vb5Var.S2 == null || vb5Var.k2) {
            return;
        }
        if (ha5Var3.b) {
            ha5Var3.setVisibleParticipant(true);
        }
        long G1 = n57.G1(vb5Var.S2.J);
        if (G1 != n57.G1(vb5Var.t2) && vb5Var.S2.d.f(G1) != null) {
            vb5Var.t2 = vb5Var.S2.J;
        }
        int childCount = mxVar.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = mxVar.getChildAt(i8);
            z89 J2 = mxVar.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = vb5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(vb5Var.S2.f);
        } else if (ha5Var3.b) {
            arrayList3.addAll(vb5Var.S2.f);
            kc2 kc2Var3 = ha5Var3.e;
            if (kc2Var3 != null) {
                arrayList3.remove(kc2Var3);
            }
        }
        if (mxVar.getItemAnimator() != null && !z) {
            mxVar.setItemAnimator(null);
        } else if (mxVar.getItemAnimator() == null && z) {
            mxVar.setItemAnimator(vb5Var.P1);
        }
        try {
            o53Var = new o53((Object) qb5Var2, (byte) 18);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    qb5Var = qb5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                qb5Var = qb5Var2;
                mxVar2 = mxVar;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ha5Var = ha5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            qb5Var = qb5Var2;
            ha5Var = ha5Var3;
            mxVar2 = mxVar;
            z2 = true;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
        }
        try {
            try {
                try {
                    int i9 = i7;
                    try {
                        ha5Var = ha5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ha5Var = ha5Var3;
                    }
                    try {
                        mxVar2 = mxVar;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        vb5Var = this;
                                        qb5Var = qb5Var2;
                                        try {
                                            vb5Var.t1(qb5Var2.O, qb5Var2.x, qb5Var2.d, qb5Var2.e, qb5Var2.f, qb5Var2.h, qb5Var2.n, qb5Var2.r, qb5Var2.s, qb5Var2.w, qb5Var2.K, qb5Var2.L, qb5Var2.M, qb5Var2.N, qb5Var2.y, qb5Var2.H);
                                            qb5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            vp7.a(vb5Var.k5, true).b(o53Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            xc4.g(e, z2);
                                            qb5Var.f();
                                            ArrayList arrayList4 = vb5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = vb5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(vb5Var.S2.g);
                                            ArrayList arrayList6 = vb5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = vb5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(vb5Var.S2.j);
                                            ArrayList arrayList8 = vb5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(vb5Var.S2.m);
                                            ArrayList arrayList9 = vb5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(vb5Var.S2.l);
                                            qb5 qb5Var3 = qb5Var;
                                            vb5Var.B2 = qb5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                mxVar3 = mxVar2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                mxVar2 = mxVar3;
                                            }
                                            boolean c = ha5Var.c();
                                            ha5Var2 = ha5Var;
                                            if (ha5Var2.b) {
                                            }
                                            z3 = false;
                                            ac5 ac5Var = vb5Var.g4;
                                            pvVar = vb5Var.d4;
                                            ac5Var.G(pvVar, z2);
                                            if (pvVar.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (mxVar3.getVisibility() == 0) {
                                            }
                                            r0 = vb5Var.R3;
                                            r0.clear();
                                            r0.addAll(vb5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            jc2Var = vb5Var.S2;
                                            if (jc2Var != null) {
                                            }
                                            jc2 jc2Var2 = vb5Var.S2;
                                            if (jc2Var2 != null) {
                                            }
                                            vb5Var.q5.a(z4, z);
                                            if (z4 == vb5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        vb5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        qb5Var = qb5Var2;
                                        xc4.g(e, z2);
                                        qb5Var.f();
                                        ArrayList arrayList42 = vb5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = vb5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(vb5Var.S2.g);
                                        ArrayList arrayList62 = vb5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = vb5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(vb5Var.S2.j);
                                        ArrayList arrayList82 = vb5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(vb5Var.S2.m);
                                        ArrayList arrayList92 = vb5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(vb5Var.S2.l);
                                        qb5 qb5Var32 = qb5Var;
                                        vb5Var.B2 = qb5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            mxVar3 = mxVar2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            mxVar2 = mxVar3;
                                        }
                                        boolean c2 = ha5Var.c();
                                        ha5Var2 = ha5Var;
                                        if (ha5Var2.b) {
                                        }
                                        z3 = false;
                                        ac5 ac5Var2 = vb5Var.g4;
                                        pvVar = vb5Var.d4;
                                        ac5Var2.G(pvVar, z2);
                                        if (pvVar.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (mxVar3.getVisibility() == 0) {
                                        }
                                        r0 = vb5Var.R3;
                                        r0.clear();
                                        r0.addAll(vb5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        jc2Var = vb5Var.S2;
                                        if (jc2Var != null) {
                                        }
                                        jc2 jc2Var22 = vb5Var.S2;
                                        if (jc2Var22 != null) {
                                        }
                                        vb5Var.q5.a(z4, z);
                                        if (z4 == vb5Var.x4) {
                                        }
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                i = childCount;
                                arrayList = arrayList3;
                                i2 = i9;
                                z2 = true;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            i = childCount;
                            arrayList = arrayList3;
                            i2 = i9;
                            qb5Var = qb5Var2;
                            xc4.g(e, z2);
                            qb5Var.f();
                            ArrayList arrayList422 = vb5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = vb5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(vb5Var.S2.g);
                            ArrayList arrayList622 = vb5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = vb5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(vb5Var.S2.j);
                            ArrayList arrayList822 = vb5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(vb5Var.S2.m);
                            ArrayList arrayList922 = vb5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(vb5Var.S2.l);
                            qb5 qb5Var322 = qb5Var;
                            vb5Var.B2 = qb5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                mxVar3 = mxVar2;
                                if (i5 < i4) {
                                }
                                i5++;
                                mxVar2 = mxVar3;
                            }
                            boolean c22 = ha5Var.c();
                            ha5Var2 = ha5Var;
                            if (ha5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                ac5 ac5Var22 = vb5Var.g4;
                                pvVar = vb5Var.d4;
                                ac5Var22.G(pvVar, z2);
                                if (pvVar.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (mxVar3.getVisibility() == 0) {
                                }
                                r0 = vb5Var.R3;
                                r0.clear();
                                r0.addAll(vb5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                jc2Var = vb5Var.S2;
                                if (jc2Var != null) {
                                }
                                jc2 jc2Var222 = vb5Var.S2;
                                if (jc2Var222 != null) {
                                }
                                vb5Var.q5.a(z4, z);
                                if (z4 == vb5Var.x4) {
                                }
                            }
                            z3 = false;
                            ac5 ac5Var222 = vb5Var.g4;
                            pvVar = vb5Var.d4;
                            ac5Var222.G(pvVar, z2);
                            if (pvVar.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (mxVar3.getVisibility() == 0) {
                            }
                            r0 = vb5Var.R3;
                            r0.clear();
                            r0.addAll(vb5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            jc2Var = vb5Var.S2;
                            if (jc2Var != null) {
                            }
                            jc2 jc2Var2222 = vb5Var.S2;
                            if (jc2Var2222 != null) {
                            }
                            vb5Var.q5.a(z4, z);
                            if (z4 == vb5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        mxVar2 = mxVar;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        qb5Var = qb5Var2;
                        xc4.g(e, z2);
                        qb5Var.f();
                        ArrayList arrayList4222 = vb5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = vb5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(vb5Var.S2.g);
                        ArrayList arrayList6222 = vb5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = vb5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(vb5Var.S2.j);
                        ArrayList arrayList8222 = vb5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(vb5Var.S2.m);
                        ArrayList arrayList9222 = vb5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(vb5Var.S2.l);
                        qb5 qb5Var3222 = qb5Var;
                        vb5Var.B2 = qb5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            mxVar3 = mxVar2;
                            if (i5 < i4) {
                            }
                            i5++;
                            mxVar2 = mxVar3;
                        }
                        boolean c222 = ha5Var.c();
                        ha5Var2 = ha5Var;
                        if (ha5Var2.b) {
                        }
                        z3 = false;
                        ac5 ac5Var2222 = vb5Var.g4;
                        pvVar = vb5Var.d4;
                        ac5Var2222.G(pvVar, z2);
                        if (pvVar.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (mxVar3.getVisibility() == 0) {
                        }
                        r0 = vb5Var.R3;
                        r0.clear();
                        r0.addAll(vb5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        jc2Var = vb5Var.S2;
                        if (jc2Var != null) {
                        }
                        jc2 jc2Var22222 = vb5Var.S2;
                        if (jc2Var22222 != null) {
                        }
                        vb5Var.q5.a(z4, z);
                        if (z4 == vb5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    ha5Var = ha5Var3;
                    mxVar2 = mxVar;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                qb5Var = qb5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ha5Var = ha5Var3;
                mxVar2 = mxVar;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            qb5Var = qb5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ha5Var = ha5Var3;
            mxVar2 = mxVar;
            xc4.g(e, z2);
            qb5Var.f();
            ArrayList arrayList42222 = vb5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = vb5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(vb5Var.S2.g);
            ArrayList arrayList62222 = vb5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = vb5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(vb5Var.S2.j);
            ArrayList arrayList82222 = vb5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(vb5Var.S2.m);
            ArrayList arrayList92222 = vb5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(vb5Var.S2.l);
            qb5 qb5Var32222 = qb5Var;
            vb5Var.B2 = qb5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                mxVar3 = mxVar2;
                if (i5 < i4) {
                }
                i5++;
                mxVar2 = mxVar3;
            }
            boolean c2222 = ha5Var.c();
            ha5Var2 = ha5Var;
            if (ha5Var2.b) {
            }
            z3 = false;
            ac5 ac5Var22222 = vb5Var.g4;
            pvVar = vb5Var.d4;
            ac5Var22222.G(pvVar, z2);
            if (pvVar.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (mxVar3.getVisibility() == 0) {
            }
            r0 = vb5Var.R3;
            r0.clear();
            r0.addAll(vb5Var.Q3);
            while (r8 < r0.size()) {
            }
            jc2Var = vb5Var.S2;
            if (jc2Var != null) {
            }
            jc2 jc2Var222222 = vb5Var.S2;
            if (jc2Var222222 != null) {
            }
            vb5Var.q5.a(z4, z);
            if (z4 == vb5Var.x4) {
            }
        }
        ArrayList arrayList422222 = vb5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((pwb) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            vb5Var.Q1.g1(i2, view.getTop() - mxVar2.getPaddingTop());
        }
        ArrayList arrayList522222 = vb5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(vb5Var.S2.g);
        ArrayList arrayList622222 = vb5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = vb5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(vb5Var.S2.j);
        ArrayList arrayList822222 = vb5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(vb5Var.S2.m);
        ArrayList arrayList922222 = vb5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(vb5Var.S2.l);
        qb5 qb5Var322222 = qb5Var;
        vb5Var.B2 = qb5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            mxVar3 = mxVar2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = mxVar3.getChildAt(i5);
            if (((childAt2 instanceof zd5) || (childAt2 instanceof cc5)) && (J = mxVar3.J(childAt2)) != null) {
                if (childAt2 instanceof zd5) {
                    ((zd5) childAt2).setDrawDivider(J.b() != qb5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((cc5) childAt2).setDrawDivider(J.b() != qb5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            mxVar2 = mxVar3;
        }
        boolean c22222 = ha5Var.c();
        ha5Var2 = ha5Var;
        if (ha5Var2.b && (kc2Var2 = ha5Var2.e) != null && !jc2.E(kc2Var2.a, kc2Var2.b, vb5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                vb5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                vb5Var.R0((kc2) arrayList2.get(0));
            }
            ac5 ac5Var222222 = vb5Var.g4;
            pvVar = vb5Var.d4;
            ac5Var222222.G(pvVar, z2);
            if (pvVar.getVisibility() == 0) {
                pm.a4(pvVar);
            }
            if (u5) {
                vb5Var.f4.I(vb5Var.e4, z2);
            }
            if (mxVar3.getVisibility() == 0) {
                pm.a4(mxVar3);
            }
            r0 = vb5Var.R3;
            r0.clear();
            r0.addAll(vb5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((uc5) r0.get(r8)).j(z2);
            }
            jc2Var = vb5Var.S2;
            if (jc2Var != null && ha5Var2.b && (kc2Var = ha5Var2.e) != null) {
                jc2Var.d.f(n57.G1(kc2Var.a.peer));
            }
            jc2 jc2Var2222222 = vb5Var.S2;
            z4 = (jc2Var2222222 != null || jc2Var2222222.f.isEmpty()) ? z3 : z2;
            vb5Var.q5.a(z4, z);
            if (z4 == vb5Var.x4) {
                vb5Var.x4 = z4;
                if (u5) {
                    vb5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        ac5 ac5Var2222222 = vb5Var.g4;
        pvVar = vb5Var.d4;
        ac5Var2222222.G(pvVar, z2);
        if (pvVar.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (mxVar3.getVisibility() == 0) {
        }
        r0 = vb5Var.R3;
        r0.clear();
        r0.addAll(vb5Var.Q3);
        while (r8 < r0.size()) {
        }
        jc2Var = vb5Var.S2;
        if (jc2Var != null) {
            jc2Var.d.f(n57.G1(kc2Var.a.peer));
        }
        jc2 jc2Var22222222 = vb5Var.S2;
        if (jc2Var22222222 != null) {
        }
        vb5Var.q5.a(z4, z);
        if (z4 == vb5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        jc2 jc2Var = this.S2;
        ivf ivfVar = this.t1;
        ivf ivfVar2 = this.p1;
        ivf ivfVar3 = this.r1;
        ivf ivfVar4 = this.o1;
        ivf ivfVar5 = this.q1;
        ivf ivfVar6 = this.s1;
        ivf ivfVar7 = this.u1;
        da5 da5Var = this.n1;
        boolean z7 = false;
        if (jc2Var == null || jc2Var.k()) {
            da5Var.c(ivfVar7, this.N2 > 0.1f, z);
            da5Var.c(ivfVar6, this.N2 > 0.1f, z);
            da5Var.c(ivfVar3, this.N2 > 0.1f, z);
            da5Var.c(ivfVar5, false, z);
            da5Var.c(ivfVar4, false, z);
            da5Var.c(ivfVar2, false, z);
            da5Var.c(ivfVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        pwb pwbVar = (pwb) this.S2.d.f(n57.G1(this.t2));
        boolean z9 = (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || C0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            lwb lwbVar = this.S2.b;
            z2 = lwbVar != null && lwbVar.messages_enabled;
        }
        if ((z9 || !this.S2.c()) && !z8) {
            z3 = true;
            z4 = false;
        } else {
            z4 = true;
            z3 = false;
        }
        if (z8) {
            z6 = true;
            z5 = false;
        } else {
            z5 = !z9;
            z6 = false;
        }
        if (t5) {
            z5 = false;
        } else {
            z7 = z6;
        }
        da5Var.c(ivfVar7, true, z);
        da5Var.c(ivfVar6, true, z);
        da5Var.c(ivfVar5, z4, z);
        da5Var.c(ivfVar4, z7, z);
        da5Var.c(ivfVar3, z3, z);
        da5Var.c(ivfVar2, z5, z);
        da5Var.c(ivfVar, z2, z);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
