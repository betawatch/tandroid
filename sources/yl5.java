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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_declineConferenceCallInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yl5 extends i01 implements f38, VoIPService.StateListener, hg4 {
    public static yl5 r5;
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
    public bm9 C1;
    public final vj9 C2;
    public final xl5[] C3;
    public final qj5 C4;
    public final fl5 D1;
    public final vj9 D2;
    public float D3;
    public boolean D4;
    public final kp E1;
    public boolean E2;
    public xl5 E3;
    public boolean E4;
    public final mj5 F1;
    public final hn0 F2;
    public xl5 F3;
    public RenderNode F4;
    public final rk5 G1;
    public final hn0 G2;
    public long G3;
    public float G4;
    public final tl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final hl5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final mk5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final hk5 K4;
    public final kk5 L1;
    public final Matrix L2;
    public int L3;
    public mo5 L4;
    public final p5b M1;
    public final Paint M2;
    public float M3;
    public fm5 M4;
    public final gl5 N1;
    public float N2;
    public int N3;
    public ym5 N4;
    public final p5b O1;
    public float O2;
    public boolean O3;
    public dm5 O4;
    public final ol5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final lm4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public fh2 S2;
    public final tj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final zj5 T3;
    public cl5 T4;
    public final sm5 U1;
    public final String U2;
    public final nk5 U3;
    public int U4;
    public final int V1;
    public final ul5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final kj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final nj5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public m06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public jl5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final l5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final pj5 d4;
    public int d5;
    public xs5 e2;
    public final c8 e3;
    public final uo9 e4;
    public int e5;
    public xs5 f2;
    public final c8 f3;
    public final fo5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final em5 g4;
    public int g5;
    public ml5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final cm6 i3;
    public final jh1 i4;
    public int i5;
    public zk5 j2;
    public final em6 j3;
    public boolean j4;
    public int j5;
    public final vj5 k1;
    public boolean k2;
    public final am6 k3;
    public final ArrayList k4;
    public final dl5 k5;
    public final aj5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ni5 m4;
    public Integer m5;
    public final gj5 n1;
    public boolean n2;
    public final c8 n3;
    public final lj5 n4;
    public final fp0 n5;
    public final u9d o1;
    public final RectF o2;
    public final c8 o3;
    public final xs3 o4;
    public final fp0 o5;
    public final u9d p1;
    public boolean p2;
    public final c8 p3;
    public final ni5 p4;
    public final ig4 p5;
    public final u9d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final fp0 q5;
    public final u9d r1;
    public float r2;
    public final c8 r3;
    public final xj5 r4;
    public final u9d s1;
    public pk5 s2;
    public final c8 s3;
    public final uj5 s4;
    public final u9d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final u9d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final hj5 v1;
    public final Paint v2;
    public final zqd v3;
    public final vj9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ni5 w3;
    public byte w4;
    public final gk5 x1;
    public final ArrayList x2;
    public dq5 x3;
    public boolean x4;
    public final fk5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final dk5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public yl5(final LaunchActivity launchActivity, k5 k5Var, fh2 fh2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((h8c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final yl5 yl5Var;
        TLRPC.Chat chat2;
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
        this.v3 = new zqd(new ni5(this, (byte) 4));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new xl5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new jh1();
        this.k4 = new ArrayList();
        this.m4 = new ni5(this, b);
        this.n4 = new lj5(this);
        this.o4 = new xs3((byte) 12);
        this.p4 = new ni5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new dl5(this);
        m93 m93Var = m93.f;
        this.n5 = new fp0(2, this, m93Var, 350L);
        this.o5 = new fp0(3, this, m93Var, 220L, true);
        this.p5 = new ig4(4, this, m93Var, 350L);
        this.q5 = new fp0(5, this, m93Var, 350L);
        cn.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = fh2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new bb3();
        this.R0 = true;
        this.S0 = true;
        this.V1 = pq7.v1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new wj5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new hk5(this);
        setOnDismissListener(new si5(this, b));
        this.r0 = (byte) 75;
        tl5 tl5Var = new tl5(this, launchActivity);
        this.H1 = tl5Var;
        xl2 xl2Var = new xl2(true);
        int i2 = l8c.Zg;
        xl2Var.b(l8c.t0(i2));
        xl2Var.d();
        rk5 rk5Var = new rk5(this, launchActivity, xl2Var);
        this.G1 = rk5Var;
        rk5Var.setSubtitle("");
        rk5Var.getSubtitleTextView().setVisibility(0);
        rk5Var.v();
        rk5Var.getAdditionalSubtitleTextView().setPadding(cn.M(24.0f), 0, 0, 0);
        cn.U3(1.0f, rk5Var.getAdditionalSubtitleTextView(), this.l4, false);
        rk5Var.getAdditionalSubtitleTextView().setTextColor(l8c.t0(i2));
        int i3 = l8c.Ug;
        n9c.l(rk5Var, 6, i3, null);
        rk5Var.setBackButtonImage(R.drawable.ic_ab_back);
        rk5Var.setOccupyStatusBar(false);
        rk5Var.setAllowOverlayTitle(false);
        int i4 = l8c.Qg;
        n9c.l(rk5Var, 1, i4, null);
        n9c.l(rk5Var, 3, l8c.t8, null);
        n9c.c(rk5Var, i4);
        n9c.l(rk5Var, 6, i3, null);
        rk5Var.setActionBarMenuOnItemClick(new al5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                this.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                this.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                this.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new oi5(this, (byte) 2);
        k5Var.c().b(this, j38.x2);
        k5Var.c().b(this, j38.O0);
        k5Var.c().b(this, j38.V);
        k5Var.c().b(this, j38.w1);
        k5Var.c().b(this, j38.C2);
        k5Var.c().b(this, j38.G0);
        k5Var.c().b(this, j38.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, j38.A2);
        k5Var.c().b(this, j38.z2);
        k5Var.c().b(this, j38.Y3);
        j38.e().b(this, j38.W4);
        j38.e().b(this, j38.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        vj9 vj9Var = new vj9(R.raw.voip_filled, cn.M(46.0f), cn.M(46.0f), true, null);
        this.C2 = vj9Var;
        this.D2 = new vj9(R.raw.hand_2, cn.M(46.0f), cn.M(46.0f), true, null);
        fl5 fl5Var = new fl5(this, launchActivity);
        this.D1 = fl5Var;
        this.b = fl5Var;
        fl5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            p5b p5bVar = new p5b(launchActivity);
            this.M1 = p5bVar;
            p5bVar.setGravity(17);
            p5bVar.setTextColor(-1);
            p5bVar.setTypeface(cn.o());
            p5bVar.setTextSize(18);
            p5bVar.k(xo6.L0(2131742877));
            this.b.addView(p5bVar, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            gl5 gl5Var = new gl5(this, launchActivity);
            this.N1 = gl5Var;
            gl5Var.setGravity(17);
            gl5Var.setTextColor(-1);
            gl5Var.setTypeface(cn.o());
            gl5Var.setTextSize(60);
            this.b.addView(gl5Var, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            p5b p5bVar2 = new p5b(launchActivity);
            this.O1 = p5bVar2;
            p5bVar2.setGravity(17);
            p5bVar2.setTextColor(-1);
            p5bVar2.setTypeface(cn.o());
            p5bVar2.setTextSize(18);
            this.b.addView(p5bVar2, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        hl5 hl5Var = new hl5(this, launchActivity);
        this.I1 = hl5Var;
        hl5Var.setClipToPadding(false);
        hl5Var.setClipChildren(false);
        ol5 ol5Var = new ol5(this);
        this.P1 = ol5Var;
        ol5Var.o = m93Var;
        ol5Var.d = (short) 350;
        ol5Var.c = (short) 350;
        ol5Var.e = (short) 350;
        ol5Var.C = false;
        hl5Var.setItemAnimator(ol5Var);
        hl5Var.setOnScrollListener(new il5(this));
        hl5Var.setVerticalScrollBarEnabled(false);
        getContext();
        lm4 lm4Var = new lm4(t5 ? 6 : 2, hl5Var);
        this.Q1 = lm4Var;
        hl5Var.setLayoutManager(lm4Var);
        aj5 aj5Var = new aj5(this);
        this.l1 = aj5Var;
        lm4Var.O = aj5Var;
        hl5Var.i(new bj5(this));
        lm4Var.W = false;
        this.b.addView(hl5Var, mgf.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        hl5Var.setAdapter(tl5Var);
        hl5Var.setTopBottomSelectorRadius(13);
        n9c.I(l8c.Ng, hl5Var);
        hl5Var.setOnItemClickListener(new ez2((Object) this, (Object) launchActivity, (Object) fh2Var, (byte) 13));
        hl5Var.setOnItemLongClickListener(new oi5(this, (byte) 3));
        uo9 uo9Var = new uo9(launchActivity);
        this.e4 = uo9Var;
        this.b.addView(uo9Var, mgf.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        fo5 fo5Var = new fo5(fh2Var, this.a, this);
        this.f4 = fo5Var;
        uo9Var.setAdapter(fo5Var);
        ai5 ai5Var = new ai5(6, false);
        uo9Var.setLayoutManager(ai5Var);
        ai5Var.O = new dj5(this);
        final byte b2 = 1;
        uo9Var.setOnItemClickListener(new io9(this) { // from class: mi5
            public final /* synthetic */ yl5 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i6, View view) {
                byte b3 = b2;
                yl5 yl5Var2 = this.b;
                switch (b3) {
                    case 0:
                        dm5 dm5Var = (dm5) view;
                        if (dm5Var.getVideoParticipant() != null) {
                            yl5Var2.R0(dm5Var.getVideoParticipant());
                            break;
                        } else {
                            yl5Var2.R0(new gh2(dm5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        fm5 fm5Var = (fm5) view;
                        if (fm5Var.getParticipant() != null) {
                            yl5Var2.R0(fm5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        th3 th3Var = new th3();
        th3Var.C = false;
        th3Var.o = m93Var;
        th3Var.d = (short) 350;
        th3Var.c = (short) 350;
        th3Var.e = (short) 350;
        uo9Var.setItemAnimator(new ej5(this));
        uo9Var.setOnScrollListener(new fj5(this));
        fo5Var.H(uo9Var, false, false);
        uo9Var.setVisibility(8);
        gj5 gj5Var = new gj5(this, launchActivity);
        this.n1 = gj5Var;
        int t0 = l8c.t0(l8c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, cn.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        hn0 hn0Var = new hn0(9);
        this.F2 = hn0Var;
        hn0 hn0Var2 = new hn0(12);
        this.G2 = hn0Var2;
        hn0Var.a = cn.M(62.0f) * 0.45454547f;
        hn0Var.b = cn.M(72.0f) * 0.45454547f;
        hn0Var.b();
        hn0Var2.a = cn.M(65.0f) * 0.45454547f;
        hn0Var2.b = cn.M(75.0f) * 0.45454547f;
        hn0Var2.b();
        int i6 = l8c.rh;
        hn0Var.d.setColor(or2.p(l8c.t0(i6), 38));
        hn0Var2.d.setColor(or2.p(l8c.t0(i6), 76));
        u9d u9dVar = new u9d(launchActivity, 50.0f);
        this.r1 = u9dVar;
        u9dVar.setCheckable(true);
        u9dVar.setTextSize(12);
        gj5Var.a(u9dVar);
        u9dVar.setOnClickListener(new li5(this, (byte) 6));
        u9d u9dVar2 = new u9d(launchActivity, 50.0f);
        this.q1 = u9dVar2;
        u9dVar2.setCheckable(true);
        u9dVar2.setTextSize(12);
        u9dVar2.d(false, false);
        u9dVar2.setCrossOffset(-cn.O(3.5f));
        u9dVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, xo6.L0(2131742931), false, false);
        u9d u9dVar3 = new u9d(launchActivity, 50.0f);
        this.o1 = u9dVar3;
        u9dVar3.setCheckable(true);
        u9dVar3.setTextSize(12);
        u9dVar3.d(false, false);
        yj9 yj9Var = new yj9(launchActivity);
        u9dVar3.addView(yj9Var, mgf.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        vj9 vj9Var2 = new vj9(R.raw.camera_flip, cn.M(24.0f), cn.M(24.0f), true, null);
        this.v4 = vj9Var2;
        yj9Var.setAnimation(vj9Var2);
        u9dVar3.setOnClickListener(new li5(this, (byte) 9));
        gj5Var.a(u9dVar3);
        u9d u9dVar4 = new u9d(launchActivity, 50.0f);
        this.p1 = u9dVar4;
        u9dVar4.setCheckable(true);
        u9dVar4.setTextSize(12);
        u9dVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        u9dVar4.addView(imageView, mgf.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        u9dVar4.setOnClickListener(new li5(this, (byte) 10));
        gj5Var.a(u9dVar4);
        gj5Var.a(u9dVar2);
        u9d u9dVar5 = new u9d(launchActivity, 50.0f);
        this.s1 = u9dVar5;
        u9dVar5.setTextSize(12);
        u9dVar5.c(R.drawable.calls_decline, -1, l8c.t0(l8c.mh), 0.3f, false, xo6.L0(2131742806), false, false);
        final byte b3 = 1;
        u9dVar5.setOnClickListener(new View.OnClickListener(this) { // from class: ri5
            public final /* synthetic */ yl5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                yl5 yl5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = yl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            yl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, j38.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                yl5Var2.H1(true, false);
                                yl5Var2.G1(false);
                                yl5Var2.S2.B();
                                yl5Var2.z0(true);
                                yl5Var2.n1.requestLayout();
                                break;
                            } else {
                                yl5Var2.b2[0].d(1, false);
                                if (yl5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    pk5 pk5Var = new pk5(yl5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    yl5Var2.s2 = pk5Var;
                                    pk5Var.setBottomPadding(yl5Var2.b.getPaddingBottom());
                                    yl5Var2.c.addView(yl5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        tj5 tj5Var = yl5Var2.S3;
                        z04 z04Var = tj5Var.l0;
                        if (tj5Var.k0) {
                            cn.r(z04Var);
                        }
                        cn.h3(z04Var, 3000L);
                        tj5Var.k0 = true;
                        fh2 fh2Var2 = yl5Var2.S2;
                        if (fh2Var2 != null && !fh2Var2.k()) {
                            yl5Var2.A1();
                            yl5.h1(launchActivity3, new ni5(yl5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            yl5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        u9d u9dVar6 = new u9d(launchActivity, 50.0f);
        this.t1 = u9dVar6;
        u9dVar6.setCheckable(true);
        u9dVar6.b(true, false);
        u9dVar6.setTextSize(12);
        u9dVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, xo6.L0(2131742736), false, false);
        hj5 hj5Var = new hj5(this, launchActivity);
        this.v1 = hj5Var;
        hj5Var.setAnimation(vj9Var);
        hj5Var.setScaleType(ImageView.ScaleType.CENTER);
        u9d u9dVar7 = new u9d(launchActivity, 50.0f);
        this.u1 = u9dVar7;
        u9dVar7.setDrawBackground(false);
        u9dVar7.setTextSize(12);
        u9dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        u9dVar7.addView(hj5Var, mgf.e(50, 50, 49));
        gj5Var.a(u9dVar7);
        u9dVar7.setOnClickListener(new jj5(this));
        gj5Var.a(u9dVar6);
        gj5Var.a(u9dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(cn.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(l8c.t0(l8c.xh));
        rk5Var.setAlpha(0.0f);
        rk5Var.getBackButton().setScaleX(0.9f);
        rk5Var.getBackButton().setScaleY(0.9f);
        rk5Var.getBackButton().setTranslationX(-cn.M(14.0f));
        rk5Var.getTitleTextView().setTranslationY(cn.M(23.0f));
        rk5Var.getSubtitleTextView().setTranslationY(cn.M(20.0f));
        rk5Var.getAdditionalSubtitleTextView().setTranslationY(cn.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(xo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new oi5(this, (byte) 5));
        int i7 = l8c.Rg;
        n9c.Q(t7Var, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var.setOnClickListener(new li5(this, (byte) 11));
        t7Var.O(l8c.t0(i), false);
        t7Var.O(l8c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(xo6.L0(2131754803));
        n9c.Q(t7Var2, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var2.setOnClickListener(new li5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(xo6.L0(2131754803));
        n9c.Q(t7Var3, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var3.setOnClickListener(new li5(this, b));
        kj5 kj5Var = new kj5(this, launchActivity, launchActivity);
        this.W2 = kj5Var;
        mj5 mj5Var = new mj5(launchActivity);
        this.F1 = mj5Var;
        mj5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        nj5 nj5Var = new nj5(this, getContext());
        this.X2 = nj5Var;
        n9c.X(nj5Var, i, this.K0);
        nj5Var.setTextSize(1, 11.0f);
        nj5Var.setText(xo6.L0(2131742916));
        nj5Var.setMaxLines(1);
        nj5Var.setGravity(17);
        nj5Var.setTypeface(cn.o());
        nj5Var.setPadding(cn.M(8.0f), cn.M(0.0f), cn.M(8.0f), cn.M(0.0f));
        if (!e1()) {
            nj5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(kj5Var, mgf.l(1.0f, 0, -2));
        linearLayout.addView(nj5Var, mgf.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(mj5Var, mgf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, mgf.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(rk5Var, mgf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, mgf.o(48, 48));
        linearLayout2.addView(t7Var2, mgf.o(48, 48));
        linearLayout2.addView(t7Var, mgf.o(48, 48));
        this.b.addView(linearLayout2, mgf.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        n9c.h(l8c.P5, null, view);
        this.b.addView(view, mgf.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new oj5(this, launchActivity);
            this.b2[i8].setAdditionalTranslationY(cn.M(10.0f));
            this.b2[i8].setTranslationZ(cn.M(5.0f));
            this.b.addView(this.b2[i8], mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(l5Var, cn.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = l8c.Ng;
        n9c.Q(l5Var, l8c.W(l8c.t0(i9), 6, 6), null, n9c.M(i9));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, xo6.L0(2131742843), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, xo6.L0(2131742796), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = l8c.fh;
        d.setCheckColor(i10);
        d.d(l8c.t0(i10), l8c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(l8c.t0(i10), l8c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(l8c.t0(l8c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, xo6.L0(2131742841), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, xo6.L0(2131742724), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        cm6 cm6Var = new cm6(am6.a());
        this.i3 = cm6Var;
        c8 f3 = this.a3.f(cm6Var, xo6.L0(2131744762), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(xo6.L0(am6.a() ? 2131744760 : 2131744761));
        f3.getRightIcon().setBackground(l8c.c0(l8c.t0(i9), 1));
        int i11 = (xo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = xo6.a0;
        rightIcon.setLayoutParams(mgf.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(or2.f(0.3f, l8c.t0(l8c.Pg), -16777216));
        boolean z3 = xo6.a0;
        FrameLayout.LayoutParams d3 = mgf.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = xo6.a0 ? cn.M(60.0f) : 0;
                layoutParams.rightMargin = xo6.a0 ? 0 : cn.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(xo6.L0(2131744733));
        this.h3.getRightIcon().setOnClickListener(new li5(this, (byte) 1));
        TextView b4 = this.a3.b(or2.f(0.3f, l8c.t0(l8c.Pg), -16777216));
        this.u3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, xo6.L0(hh2.W(this.R2) ? 2131742927 : 2131742826), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, xo6.L0(2131742827), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        c8 e = this.a3.e(3, R.drawable.msg_link, xo6.L0(2131742779));
        this.d3 = e;
        ul5 ul5Var = new ul5();
        this.V2 = ul5Var;
        c8 e2 = this.a3.e(9, R.drawable.msg_screencast, xo6.L0(2131742878));
        this.n3 = e2;
        c8 f6 = this.a3.f(ul5Var, xo6.L0(2131742790), 5, true, 0);
        this.m3 = f6;
        ul5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, xo6.L0(2131742926));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, xo6.L0(2131742928));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, R.drawable.msg_cancel, xo6.L0(c1() ? 2131742821 : hh2.W(this.R2) ? 2131742923 : 2131742822));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(l8c.t0(l8c.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i13 = l8c.Qg;
        e3.d(l8c.t0(i13), l8c.t0(i13));
        e4.d(l8c.t0(i13), l8c.t0(i13));
        this.f3.d(l8c.t0(i13), l8c.t0(i13));
        this.g3.d(l8c.t0(i13), l8c.t0(i13));
        v1(this.h3, l8c.t0(i13));
        int i14 = l8c.eh;
        e5.d(l8c.t0(i14), l8c.t0(i14));
        e.d(l8c.t0(i13), l8c.t0(i13));
        f4.d(l8c.t0(i13), l8c.t0(i13));
        f5.d(l8c.t0(i13), l8c.t0(i13));
        f6.d(l8c.t0(i13), l8c.t0(i13));
        e2.d(l8c.t0(i13), l8c.t0(i13));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new ml5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new li5(this, (byte) 2));
        pj5 pj5Var = new pj5(this, launchActivity);
        this.d4 = pj5Var;
        qj5 qj5Var = new qj5(this);
        this.C4 = qj5Var;
        final byte b5 = 0;
        pj5Var.setClipToPadding(false);
        qj5Var.C = false;
        qj5Var.o = m93.f;
        qj5Var.d = (short) 350;
        qj5Var.c = (short) 350;
        qj5Var.e = (short) 350;
        pj5Var.setItemAnimator(qj5Var);
        pj5Var.setOnScrollListener(new rj5(this));
        pj5Var.setClipChildren(false);
        di6 di6Var = new di6();
        di6Var.i1(0);
        pj5Var.setLayoutManager(di6Var);
        em5 em5Var = new em5(fh2Var, this.a, this);
        this.g4 = em5Var;
        pj5Var.setAdapter(em5Var);
        em5Var.F(pj5Var, false);
        pj5Var.setOnItemClickListener(new io9(this) { // from class: mi5
            public final /* synthetic */ yl5 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                yl5 yl5Var2 = this.b;
                switch (b32) {
                    case 0:
                        dm5 dm5Var = (dm5) view4;
                        if (dm5Var.getVideoParticipant() != null) {
                            yl5Var2.R0(dm5Var.getVideoParticipant());
                            break;
                        } else {
                            yl5Var2.R0(new gh2(dm5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        fm5 fm5Var = (fm5) view4;
                        if (fm5Var.getParticipant() != null) {
                            yl5Var2.R0(fm5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        pj5Var.setOnItemLongClickListener(new oi5(this, b5));
        pj5Var.setVisibility(8);
        pj5Var.i(new sj5());
        tj5 tj5Var = new tj5(this, launchActivity, this.I1, pj5Var, this.Q3, this.S2, this);
        this.S3 = tj5Var;
        tj5Var.setClipChildren(false);
        em5Var.E(this.Q3, tj5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, tj5Var);
        }
        uj5 uj5Var = new uj5(this, launchActivity);
        this.s4 = uj5Var;
        vj5 vj5Var = new vj5(this, launchActivity, this.G1, this.I1, uj5Var);
        this.k1 = vj5Var;
        vj5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        vj5Var.setInvalidateWithParent(true);
        uj5Var.setProfileGalleryView(vj5Var);
        xj5 xj5Var = new xj5(this, launchActivity);
        this.r4 = xj5Var;
        xj5Var.setVisibility(8);
        vj5Var.setVisibility(0);
        vj5Var.b(new yj5(this));
        zj5 zj5Var = new zj5(this, launchActivity);
        this.T3 = zj5Var;
        this.b.addView(tj5Var);
        tj5Var.addView(pj5Var, mgf.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, mgf.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, mgf.e(-1, 0, 83));
        sm5 sm5Var = new sm5(launchActivity);
        this.U1 = sm5Var;
        sm5Var.setDelegate(new ak5(this));
        sm5Var.setClickCellDelegate(new bk5(this));
        fh2 fh2Var2 = this.S2;
        if (fh2Var2 != null) {
            sm5Var.J0(this.m1.a, fh2Var2.h(false));
        }
        this.b.addView(sm5Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        em6 em6Var = new em6(launchActivity);
        this.j3 = em6Var;
        em6Var.setOnContentHeightChanged(new ni5(this, (byte) 1));
        this.b.addView(em6Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new am6(new ck5(this));
        kp kpVar = new kp(launchActivity, false, true, true);
        this.E1 = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, m93.h);
        kpVar.setTypeface(cn.o());
        this.b.addView(this.n1);
        dk5 dk5Var = new dk5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = dk5Var;
        dk5Var.N = true;
        dk5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        dk5Var.getEditText().setLinkTextColor(-11683585);
        dk5Var.setHint(xo6.L0(2131743374));
        dk5Var.getEditText().addTextChangedListener(new ek5(this));
        dk5Var.v();
        fk5 fk5Var = new fk5(this, launchActivity);
        this.y1 = fk5Var;
        this.b.addView(fk5Var, mgf.c(-1.0f, -1));
        gk5 gk5Var = new gk5(launchActivity);
        this.x1 = gk5Var;
        gk5Var.addView(dk5Var, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        gk5Var.addView(kpVar, mgf.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        kpVar.setTranslationY(-cn.M(20.0f));
        this.b.addView(gk5Var, mgf.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i15 = l8c.c6;
        n9c.R(imageView2, l8c.d0(P(i15), 1, -1), null, n9c.M(i15), this.K0);
        int i16 = l8c.Z6;
        h8c h8cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView2, i16, h8cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new li5(this, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        n9c.R(imageView3, l8c.d0(P(i15), 1, -1), null, n9c.M(i15), this.K0);
        n9c.s(imageView3, l8c.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new li5(this, (byte) 4));
        gk5Var.addView(imageView2, mgf.e(48, 48, 85));
        gk5Var.addView(imageView3, mgf.e(48, 48, 85));
        this.b.addView(zj5Var);
        xj5Var.addView(vj5Var, mgf.c(-1.0f, -1));
        xj5Var.addView(uj5Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(xj5Var, mgf.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (hh2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, mgf.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            h68 h68Var = new h68(launchActivity);
            h68Var.setTextColor(-1);
            h68Var.setSelectorColor(-9598483);
            h68Var.setTextOffset(cn.M(10.0f));
            h68Var.setItemCount(5);
            ik5 ik5Var = new ik5(launchActivity);
            ik5Var.setItemCount(5);
            ik5Var.setTextColor(-1);
            ik5Var.setSelectorColor(-9598483);
            ik5Var.setTextOffset(-cn.M(10.0f));
            jk5 jk5Var = new jk5(launchActivity);
            jk5Var.setItemCount(5);
            jk5Var.setTextColor(-1);
            jk5Var.setSelectorColor(-9598483);
            jk5Var.setTextOffset(-cn.M(34.0f));
            kk5 kk5Var = new kk5(launchActivity);
            this.L1 = kk5Var;
            kk5Var.setLines(1);
            kk5Var.setSingleLine(true);
            kk5Var.setEllipsize(TextUtils.TruncateAt.END);
            kk5Var.setGravity(17);
            kk5Var.setTextColor(-1);
            kk5Var.setTypeface(cn.o());
            kk5Var.setTextSize(1, 14.0f);
            this.b.addView(kk5Var, mgf.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            kk5Var.setOnClickListener(new pi5(this, h68Var, ik5Var, jk5Var, chat, k5Var, inputPeer2, (byte) 0));
            mk5 mk5Var = new mk5(launchActivity2, h68Var, ik5Var, jk5Var);
            this.J1 = mk5Var;
            mk5Var.setWeightSum(1.0f);
            mk5Var.setOrientation(0);
            this.b.addView(mk5Var, mgf.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            mk5Var.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
            h68Var.setMinValue(0);
            h68Var.setMaxValue(365);
            h68Var.setWrapSelectorWheel(false);
            h68Var.setFormatter(new pp0(currentTimeMillis, calendar, i17, (byte) 1));
            ov ovVar = new ov((Object) this, (Object) h68Var, (Object) ik5Var, (Object) jk5Var, (byte) 12);
            yl5Var = this;
            h68Var.setOnValueChangedListener(ovVar);
            ik5Var.setMinValue(0);
            ik5Var.setMaxValue(23);
            mk5Var.addView(ik5Var, mgf.l(0.2f, 0, j38.s4));
            ik5Var.setFormatter(new ff5((byte) 4));
            ik5Var.setOnValueChangedListener(ovVar);
            jk5Var.setMinValue(0);
            jk5Var.setMaxValue(59);
            jk5Var.setValue(0);
            jk5Var.setFormatter(new ff5((byte) 5));
            mk5Var.addView(jk5Var, mgf.l(0.3f, 0, j38.s4));
            jk5Var.setOnValueChangedListener(ovVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            h68Var.setValue(i18 != i19 ? 1 : 0);
            jk5Var.setValue(i20);
            ik5Var.setValue(i21);
            el.g(kk5Var, textView, 0L, 604800L, 2, h68Var, ik5Var, jk5Var);
        } else {
            launchActivity2 = launchActivity;
            yl5Var = this;
        }
        nk5 nk5Var = new nk5(yl5Var, (ViewGroup) yl5Var.getWindow().getDecorView(), yl5Var.b);
        yl5Var.U3 = nk5Var;
        nk5Var.E = new ok5(yl5Var);
        vj5Var.setPinchToZoomHelper(nk5Var);
        final byte b6 = 0;
        yl5Var.q1.setOnClickListener(new View.OnClickListener(yl5Var) { // from class: ri5
            public final /* synthetic */ yl5 b;

            {
                this.b = yl5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                yl5 yl5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = yl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            yl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, j38.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                yl5Var2.H1(true, false);
                                yl5Var2.G1(false);
                                yl5Var2.S2.B();
                                yl5Var2.z0(true);
                                yl5Var2.n1.requestLayout();
                                break;
                            } else {
                                yl5Var2.b2[0].d(1, false);
                                if (yl5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    pk5 pk5Var = new pk5(yl5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    yl5Var2.s2 = pk5Var;
                                    pk5Var.setBottomPadding(yl5Var2.b.getPaddingBottom());
                                    yl5Var2.c.addView(yl5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        tj5 tj5Var2 = yl5Var2.S3;
                        z04 z04Var = tj5Var2.l0;
                        if (tj5Var2.k0) {
                            cn.r(z04Var);
                        }
                        cn.h3(z04Var, 3000L);
                        tj5Var2.k0 = true;
                        fh2 fh2Var22 = yl5Var2.S2;
                        if (fh2Var22 != null && !fh2Var22.k()) {
                            yl5Var2.A1();
                            yl5.h1(launchActivity3, new ni5(yl5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            yl5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        yl5Var.F1(false);
        yl5Var.A1();
        yl5Var.G1(false);
        yl5Var.H1(false, false);
        yl5Var.q1(0.0f);
        yl5Var.I1();
        yl5Var.b.addView(new FrameLayout(launchActivity2), mgf.e(-1, j38.d3, 87));
        yl5Var.t1.setOnClickListener(new li5(yl5Var, (byte) 5));
        yl5Var.F0();
        anf.a(yl5Var.q1);
        anf.a(yl5Var.r1);
        anf.a(yl5Var.o1);
        anf.a(yl5Var.p1);
        anf.a(yl5Var.u1);
        anf.a(yl5Var.s1);
        anf.a(yl5Var.t1);
        ViewGroup viewGroup2 = yl5Var.b;
        oi5 oi5Var = new oi5(yl5Var, (byte) 1);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(viewGroup2, oi5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        yl5 yl5Var;
        TLRPC.GroupCall groupCall;
        fh2 fh2Var;
        if (r5 == null && f9a.T0 == null) {
            if (inputPeer != null) {
                fh2 h1 = pq7.v1(k5Var.a).h1(chat.id, false, null);
                if (h1 != null && (groupCall = h1.b) != null && groupCall.rtmp_stream && !h1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                yl5 yl5Var2 = new yl5(launchActivity2, k5Var, h1, chat, inputPeer, z, str);
                r5 = yl5Var2;
                yl5Var = yl5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (fh2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = fh2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !fh2Var.k()) {
                    if (f9a.T0 != null || launchActivity == null) {
                        return;
                    }
                    f9a f9aVar = new f9a(launchActivity, k5Var, fh2Var, pq7.v1(k5Var.a).N0(Long.valueOf(fh2Var.c)));
                    f9a.T0 = f9aVar;
                    f9aVar.show();
                    return;
                }
                TLRPC.Chat N0 = pq7.v1(k5Var.a).N0(Long.valueOf(fh2Var.c));
                fh2Var.b(true);
                yl5Var = new yl5(launchActivity, k5Var, fh2Var, N0, null, z, str);
                r5 = yl5Var;
                launchActivity2 = launchActivity;
            }
            yl5Var.a2 = launchActivity2;
            cn.g3(new xs3((byte) 11));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return xo6.M0(2131742941, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? xo6.M0(2131742942, null) : xo6.M0(2131742943, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? xo6.M0(2131742945, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? xo6.M0(2131742940, null) : xo6.a0(null, null, 2131742939, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? xo6.M0(2131742937, null) : xo6.M0(2131742938, null) : xo6.M0(2131742936, null);
    }

    public static String X0() {
        return n44.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            fh2 fh2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !hh2.w(14, chat)) {
                m1(fh2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ef efVar = alertDialog$Builder.a;
            if (isConference) {
                efVar.V = xo6.M0(2131742910, null);
                efVar.X = xo6.M0(2131742911, null);
            } else if (hh2.W(chat)) {
                efVar.V = xo6.M0(2131742913, null);
                efVar.X = xo6.M0(2131742914, null);
            } else {
                efVar.V = xo6.M0(2131742803, null);
                efVar.X = xo6.M0(2131742804, null);
            }
            sharedInstance.getAccount();
            jl2[] jl2VarArr = new jl2[1];
            LinearLayout j = dg9.j(context, 1);
            if (!sharedInstance.isConference() || (fh2Var != null && (groupCall = fh2Var.b) != null && groupCall.creator)) {
                jl2 jl2Var = new jl2(context, 1);
                jl2VarArr[0] = jl2Var;
                jl2Var.setBackground(l8c.L0(false));
                if (z) {
                    jl2VarArr[0].setTextColor(l8c.v0(null, l8c.d5, false));
                } else {
                    jl2VarArr[0].setTextColor(l8c.v0(null, l8c.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) jl2VarArr[0].getCheckBoxView();
                    int i = l8c.ah;
                    int i2 = l8c.Yg;
                    int i3 = l8c.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                jl2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    jl2VarArr[0].e(xo6.M0(2131742912, null), "", false, false, false);
                } else if (hh2.W(chat)) {
                    jl2VarArr[0].e(xo6.M0(2131742915, null), "", false, false, false);
                } else {
                    jl2VarArr[0].e(xo6.M0(2131742805, null), "", false, false, false);
                }
                jl2VarArr[0].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                j.addView(jl2VarArr[0], mgf.o(-1, -2));
                jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            efVar.M = l8c.Yg;
            alertDialog$Builder.j(xo6.M0(2131742806, null), new vq1((Object) fh2Var, (Object) jl2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            if (z) {
                efVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    efVar.getWindow().setType(2038);
                } else {
                    efVar.getWindow().setType(2003);
                }
                efVar.getWindow().clearFlags(2);
            }
            if (!z) {
                efVar.k(l8c.v0(null, l8c.dh, false));
            }
            efVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.eh, null);
            }
            efVar.p(l8c.v0(null, l8c.Qg, false));
        }
    }

    public static void m1(fh2 fh2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (fh2Var != null) {
            ArrayList arrayList = fh2Var.f;
            ArrayList arrayList2 = fh2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(j);
            if (groupCallParticipant != null) {
                fh2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                fh2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (fi7.F1(((gh2) arrayList.get(i)).a.peer) == fi7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = fh2Var.b;
                groupCall.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList2.get(i2);
                groupCallParticipant2.lastActiveDate = groupCallParticipant2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        j38.e().k(j38.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    public final void A0(fm5 fm5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (fm5Var.getRenderer() != null) {
                fm5Var.getRenderer().setPrimaryView(null);
                fm5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (fm5Var.getRenderer() == null) {
            fm5Var.setRenderer(ym5.c(this.Q3, this.S3, fm5Var, null, null, fm5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        fh2 fh2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        fh2 fh2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (fh2Var2 == null || fh2Var2.k()) {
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
        k5 k5Var = this.m1;
        TLRPC.Chat N0 = pq7.v1(k5Var.a).N0(Long.valueOf(V0()));
        if (N0 != null) {
            this.R2 = N0;
        }
        boolean y = hh2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!hh2.T(this.R2) || ((chat2 = this.R2) != null && chat2.megagroup)) && (hh2.t0(this.R2) || hh2.y(3, this.R2))) || (hh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && hh2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        fh2 fh2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (fh2Var3 == null || (groupCall2 = fh2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
        fh2 fh2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (fh2Var4 == null || fh2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(yxa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(xo6.M0(yxa.E0 ? 2131742722 : 2131742723, null));
        fh2 fh2Var5 = this.S2;
        int i = (fh2Var5 == null || fh2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = am6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(xo6.M0(a ? 2131744760 : 2131744761, null));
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
            ul5 ul5Var = this.V2;
            ul5Var.f = z;
            ul5Var.d = 1.0f;
            ul5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ni5 ni5Var = this.w3;
            if (z2) {
                if (ni5Var == null) {
                    ni5 ni5Var2 = new ni5(this, (byte) 6);
                    this.w3 = ni5Var2;
                    cn.h3(ni5Var2, 1000L);
                }
                c8Var8.setText(xo6.M0(2131742765, null));
            } else {
                if (ni5Var != null) {
                    cn.r(ni5Var);
                    this.w3 = null;
                }
                c8Var8.setText(xo6.M0(2131742790, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(xo6.M0(2131742878, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(xo6.M0(2131742876, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(xo6.M0(2131742876, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(xo6.M0(2131742876, null));
            } else {
                c8Var9.k(xo6.M0(2131742878, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(xo6.M0(2131742878, null));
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
        t7Var.Q(4, (c1() && ((fh2Var = this.S2) == null || (groupCall = fh2Var.b) == null || !groupCall.creator)) ? false : true);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.c2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || e1() || this.t2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long F1 = fi7.F1(this.t2);
            boolean D = km3.D(F1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? pq7.v1(i2).a2(Long.valueOf(F1)) : pq7.v1(i2).N0(Long.valueOf(-F1)));
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 == null || hh2.W(chat3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cn.M(96.0f)) {
            layoutParams.rightMargin = cn.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
    }

    @Override // i01
    public final boolean B() {
        return !this.S3.b;
    }

    public final int B0() {
        hl5 hl5Var = this.I1;
        int childCount = hl5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hl5Var.getChildAt(i2);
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
        hl5 hl5Var = this.I1;
        int childCount = hl5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(hl5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : hl5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - cn.M(14.0f)));
        float M = f + cn.M(14.0f) + a.getCurrentActionBarHeight();
        rk5 rk5Var = this.G1;
        Object tag = rk5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                rk5Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                w0(rk5Var.getTag() != null);
                ViewPropertyAnimator duration = rk5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cn.M(14.0f)).setDuration(300L);
                m93 m93Var = m93.f;
                duration.setInterpolator(m93Var).start();
                rk5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cn.M(23.0f)).setDuration(300L).setInterpolator(m93Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                p5b subtitleTextView = rk5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<p5b, Float>) property, rk5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cn.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(m93Var);
                this.I4.addListener(new yp4((byte) 3, this, z));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rk5Var.getAdditionalSubtitleTextView(), (Property<p5b, Float>) property, !z ? 0.0f : cn.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(m93Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(rk5Var, (Property<rk5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<mj5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new xk5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            rk5Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            w0(rk5Var.getTag() != null);
            ViewPropertyAnimator duration2 = rk5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cn.M(14.0f)).setDuration(300L);
            m93 m93Var2 = m93.f;
            duration2.setInterpolator(m93Var2).start();
            rk5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cn.M(23.0f)).setDuration(300L).setInterpolator(m93Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            p5b subtitleTextView2 = rk5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<p5b, Float>) property3, rk5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cn.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(m93Var2);
            this.I4.addListener(new yp4((byte) 3, this, z));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(rk5Var.getAdditionalSubtitleTextView(), (Property<p5b, Float>) property3, !z ? 0.0f : cn.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(m93Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(rk5Var, (Property<rk5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<mj5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new xk5(this, b));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return hh2.w(14, this.R2);
        }
        fh2 fh2Var = this.S2;
        return (fh2Var == null || (groupCall = fh2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        fh2 fh2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = am6.a() && (fh2Var = this.S2) != null && !fh2Var.k() && r5 == this;
            am6 am6Var = this.k3;
            if (!z2) {
                if (am6Var.d) {
                    am6 am6Var2 = this.k3;
                    if (am6Var2.d) {
                        am6Var2.d = false;
                        Thread thread = am6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            am6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    em6 em6Var = this.j3;
                    em6Var.getClass();
                    ArrayList arrayList = new ArrayList(em6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dm6 dm6Var = (dm6) obj;
                        em6Var.a.remove(dm6Var);
                        em6Var.removeView(dm6Var);
                    }
                    return;
                }
                return;
            }
            if (am6Var.d) {
                return;
            }
            final am6 am6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            TLRPC.Chat chat = this.R2;
            long j = chat != null ? -chat.id : 0L;
            if (am6Var3.d) {
                return;
            }
            am6Var3.d = true;
            final b73 w0 = DictationAsr.w0(au3.f(context, i2, j));
            boolean M = DictationAsr.M();
            am6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    ft3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        ft3 ft3Var = k0[i3];
                        if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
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
            dg9.s(am6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((ft3) w0.b, false, new gt3() { // from class: xl6
                @Override // gt3
                public final void a(boolean z3) {
                    am6 am6Var4 = am6.this;
                    b73 b73Var = w0;
                    if (am6Var4.d) {
                        if (!z3) {
                            am6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new pc6(am6Var4, b73Var, (byte) 18), "LiveCaptions");
                        am6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    @Override // i01
    public final void D() {
        LaunchActivity launchActivity;
        fh2 fh2Var;
        fh2 fh2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        tj5 tj5Var = this.S3;
        if (tj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ym5) arrayList2.get(i)).f();
                tj5Var.removeView((View) arrayList2.get(i));
                ((ym5) arrayList2.get(i)).e();
                ((ym5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (tj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(tj5Var);
            }
        }
        am6 am6Var = this.k3;
        if (am6Var.d) {
            am6Var.d = false;
            Thread thread = am6Var.e;
            if (thread != null) {
                thread.interrupt();
                am6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.D();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        fn5.k(getContext());
        fh2 fh2Var3 = this.S2;
        if (fh2Var3 != null) {
            ArrayList arrayList3 = fh2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            fh2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (fh2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        k5 k5Var = this.m1;
        long j = fh2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (fh2Var2 = sharedInstance.groupCall) == null || (groupCall = fh2Var2.b) == null || groupCall.id != j) {
            j38.e().a(new yk5(j, launchActivity2, k5Var), j38.w2);
        } else {
            O0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            cn.r(this.p4);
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
        xl5[] xl5VarArr;
        boolean z3;
        xl5 xl5Var;
        xl5 xl5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        vj9 vj9Var = this.C2;
        if (i == 7) {
            M0 = xo6.M0(2131742835, null);
            L5 = vj9Var.L(j38.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = xo6.M0(2131742759, null);
                        str2 = xo6.M0(2131742743, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = vj9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? vj9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = vj9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = vj9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = vj9Var.L(j38.M3);
                        } else if (b2 == 2) {
                            L4 = vj9Var.L(36);
                        } else {
                            L3 = vj9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = xo6.M0(c1() ? 2131742674 : 2131742673, null);
                        L3 = vj9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = xo6.M0(2131742733, null);
                        L3 = vj9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? vj9Var.L(j38.h5) : b3 == 6 ? vj9Var.L(j38.w4) : b3 == 1 ? vj9Var.L(j38.C2) : vj9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = vj9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = vj9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? vj9Var.L(36) : vj9Var.L(99);
                                    if (i != 3) {
                                        M0 = xo6.M0(2131751732, null);
                                    } else {
                                        M0 = xo6.M0(2131742733, null);
                                        str2 = xo6.M0(2131742732, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String m = !TextUtils.isEmpty(str) ? yz6.m(M0, " ", str) : M0;
                                    u9d u9dVar = this.u1;
                                    u9dVar.setContentDescription(m);
                                    u9dVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    hj5 hj5Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                vj9Var.I(376);
                                            } else if (i == 7) {
                                                vj9Var.I(j38.C2);
                                            } else if (i == 6) {
                                                vj9Var.I(j38.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    vj9Var.I(376);
                                                } else if (b4 == 7) {
                                                    vj9Var.I(j38.O5);
                                                } else if (b4 == 6) {
                                                    vj9Var.I(j38.f3);
                                                } else if (b4 == 2) {
                                                    vj9Var.I(0);
                                                    i2 = 0;
                                                    hj5Var.d();
                                                    hj5Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    vj9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    vj9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    vj9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            vj9Var.I(j38.w4);
                                                        } else if (b5 == 6) {
                                                            vj9Var.I(j38.M3);
                                                        } else if (b5 == 1) {
                                                            vj9Var.I(136);
                                                        } else {
                                                            vj9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        vj9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        vj9Var.I(j38.O5);
                                                    } else if (b5 == 6) {
                                                        vj9Var.I(j38.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        vj9Var.I(0);
                                                    } else {
                                                        vj9Var.I(69);
                                                    }
                                                }
                                                hj5Var.d();
                                                hj5Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        hj5Var.d();
                                        hj5Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        vj9Var.J(vj9Var.f - 1, false, true);
                                        hj5Var.setVisibility(0);
                                    }
                                    u9dVar.invalidate();
                                    b = this.y3;
                                    xl5VarArr = this.C3;
                                    if (xl5VarArr[b] == null) {
                                        xl5VarArr[b] = new xl5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            xl5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                xl5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{l8c.v0(null, l8c.Rh, false), l8c.v0(null, l8c.Th, false), l8c.v0(null, l8c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    xl5 xl5Var3 = xl5VarArr[b7];
                                                    z3 = false;
                                                    xl5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{l8c.v0(null, l8c.sh, false), l8c.v0(null, l8c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    xl5Var = xl5VarArr[this.y3];
                                                    xl5Var2 = this.F3;
                                                    if (xl5Var == xl5Var2) {
                                                        this.E3 = xl5Var2;
                                                        this.F3 = xl5Var;
                                                        if (xl5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        xl5Var = xl5Var2;
                                                    }
                                                    if (!z) {
                                                        if (xl5Var != null) {
                                                            byte b8 = xl5Var.i;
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
                                                xl5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{l8c.v0(null, l8c.oh, false), l8c.v0(null, l8c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    xl5Var = xl5VarArr[this.y3];
                                    xl5Var2 = this.F3;
                                    if (xl5Var == xl5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = vj9Var.L(j38.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            u9d u9dVar2 = this.u1;
                            u9dVar2.setContentDescription(m);
                            u9dVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            hj5 hj5Var2 = this.v1;
                            if (z) {
                            }
                            u9dVar2.invalidate();
                            b = this.y3;
                            xl5VarArr = this.C3;
                            if (xl5VarArr[b] == null) {
                            }
                            z3 = false;
                            xl5Var = xl5VarArr[this.y3];
                            xl5Var2 = this.F3;
                            if (xl5Var == xl5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = xo6.M0(2131742729, null);
                        str2 = xo6.M0(2131742730, null);
                        L3 = vj9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    u9d u9dVar22 = this.u1;
                    u9dVar22.setContentDescription(m);
                    u9dVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    hj5 hj5Var22 = this.v1;
                    if (z) {
                    }
                    u9dVar22.invalidate();
                    b = this.y3;
                    xl5VarArr = this.C3;
                    if (xl5VarArr[b] == null) {
                    }
                    z3 = false;
                    xl5Var = xl5VarArr[this.y3];
                    xl5Var2 = this.F3;
                    if (xl5Var == xl5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = xo6.M0(2131742772, null);
                L4 = vj9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                u9d u9dVar222 = this.u1;
                u9dVar222.setContentDescription(m);
                u9dVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                hj5 hj5Var222 = this.v1;
                if (z) {
                }
                u9dVar222.invalidate();
                b = this.y3;
                xl5VarArr = this.C3;
                if (xl5VarArr[b] == null) {
                }
                z3 = false;
                xl5Var = xl5VarArr[this.y3];
                xl5Var2 = this.F3;
                if (xl5Var == xl5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = xo6.M0(2131742780, null);
            L5 = vj9Var.L(j38.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        u9d u9dVar2222 = this.u1;
        u9dVar2222.setContentDescription(m);
        u9dVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        hj5 hj5Var2222 = this.v1;
        if (z) {
        }
        u9dVar2222.invalidate();
        b = this.y3;
        xl5VarArr = this.C3;
        if (xl5VarArr[b] == null) {
        }
        z3 = false;
        xl5Var = xl5VarArr[this.y3];
        xl5Var2 = this.F3;
        if (xl5Var == xl5Var2) {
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
            zj5 zj5Var = this.T3;
            if (zj5Var.getVisibility() == 0 && zj5Var.getAlpha() == 1.0f) {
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
        fh2 fh2Var = this.S2;
        int i = currentTime - fh2Var.b.record_start_date;
        boolean z = fh2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cn.h0(i, false, false));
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
        mk5 mk5Var = this.J1;
        if ((mk5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (mk5Var == null) {
                return;
            }
        }
        if (!z) {
            lj5 lj5Var = this.n4;
            cn.r(lj5Var);
            lj5Var.run();
            fh2 fh2Var = this.S2;
            hl5 hl5Var = this.I1;
            if (fh2Var == null || fh2Var.k()) {
                hl5Var.setVisibility(4);
            } else {
                hl5Var.setVisibility(0);
            }
            boolean W = hh2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(xo6.M0(2131742930, null));
            } else {
                c8Var.setText(xo6.M0(2131742837, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (m93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            m93 m93Var = m93.f;
            this.O2 = m93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * m93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        mk5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        gl5 gl5Var = this.N1;
        gl5Var.setAlpha(f);
        gl5Var.setScaleX(interpolation);
        gl5Var.setScaleY(interpolation);
        kk5 kk5Var = this.L1;
        kk5Var.setScaleX(f3);
        kk5Var.setScaleY(f3);
        kk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != mk5Var.getVisibility()) {
            mk5Var.setVisibility(i);
            kk5Var.setVisibility(i);
        }
    }

    public final void G0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        gk5 gk5Var = this.x1;
        gk5Var.setAlpha(f);
        fk5 fk5Var = this.y1;
        fk5Var.setAlpha(f);
        if (gk5Var.getVisibility() != i) {
            gk5Var.setVisibility(i);
            fk5Var.setVisibility(i);
            if (i == 8) {
                dk5 dk5Var = this.z1;
                if (dk5Var.isFocused()) {
                    dk5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        u9d u9dVar = this.r1;
        if (u9dVar == null || u9dVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        gj5 gj5Var = this.n1;
        if (sharedInstance == null) {
            u9dVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, xo6.M0(2131742879, null), false, z);
            boolean z2 = hh2.t0(this.R2) || (hh2.N(this.R2) && hh2.w(3, this.R2));
            zl5 zl5Var = (zl5) gj5Var.c.get(u9dVar);
            if (zl5Var != null) {
                zl5Var.d.a(z2, z);
                u9dVar.setEnabled(z2);
            }
            u9dVar.b(true, false);
            return;
        }
        zl5 zl5Var2 = (zl5) gj5Var.c.get(u9dVar);
        if (zl5Var2 != null) {
            zl5Var2.d.a(true, z);
            u9dVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            u9dVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, xo6.M0(2131742945, null), false, z);
        } else if (z4) {
            u9dVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, xo6.M0(2131742681, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            u9dVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, xo6.M0(2131742943, null), false, z);
        } else {
            u9dVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, xo6.M0(2131742681, null), false, z);
        }
        u9dVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            cn.P3(this.T1, i);
        }
        u9d u9dVar2 = this.p1;
        if (u9dVar2.getVisibility() == 0) {
            u9dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            u9dVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        bm9 bm9Var = this.C1;
        if (bm9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            bm9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            bm9 bm9Var2 = this.C1;
            if (bm9Var2.R0 || f != 1.0f) {
                return;
            }
            bm9Var2.R0 = true;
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
        u9d u9dVar;
        u9d u9dVar2;
        u9d u9dVar3;
        boolean z10;
        fh2 fh2Var = this.S2;
        u9d u9dVar4 = this.s1;
        int i3 = 6;
        if (fh2Var == null || fh2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            u9dVar4.c(R.drawable.calls_decline, -1, l8c.v0(null, l8c.mh, false), 0.3f, false, xo6.M0(2131751964, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0();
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
                tj5 tj5Var = this.S3;
                int i6 = i5 + ((tj5Var == null && tj5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                u9d u9dVar5 = this.q1;
                if (z5) {
                    u9dVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, xo6.M0(2131742931, null), !z11, z);
                    u9dVar5.b(true, false);
                }
                u9d u9dVar6 = this.o1;
                if (i2 != 0) {
                    u9dVar6.c(0, -1, 0, 1.0f, true, xo6.M0(2131742848, null), false, false);
                    u9dVar6.b(true, false);
                }
                u9d u9dVar7 = this.p1;
                if (z8) {
                    u9dVar = u9dVar6;
                    u9dVar2 = u9dVar5;
                    u9dVar3 = u9dVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        cn.P3(this.T1, i7);
                    }
                    u9dVar2 = u9dVar5;
                    u9dVar = u9dVar6;
                    u9dVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    u9dVar3 = u9dVar7;
                    z10 = z;
                    u9dVar3.b(U0() != 1, z10);
                }
                u9d u9dVar8 = u9dVar3;
                u9dVar4.c(R.drawable.calls_decline, -1, l8c.v0(null, l8c.mh, false), 0.3f, false, xo6.M0(2131742806, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                u9dVar2.d(true, z10);
                u9dVar.d(true, z10);
                u9dVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
        if (sharedInstance.micSwitching || groupCallParticipant2 == null || groupCallParticipant2.can_self_unmute || !groupCallParticipant2.muted || C0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && groupCallParticipant2 != null && groupCallParticipant2.muted && !isMicMute) {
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
            if (groupCallParticipant2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
        if (groupCallParticipant3 == null) {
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
        tj5 tj5Var2 = this.S3;
        int i62 = i52 + ((tj5Var2 == null && tj5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        u9d u9dVar52 = this.q1;
        if (z5) {
        }
        u9d u9dVar62 = this.o1;
        if (i2 != 0) {
        }
        u9d u9dVar72 = this.p1;
        if (z8) {
        }
        u9d u9dVar82 = u9dVar3;
        u9dVar4.c(R.drawable.calls_decline, -1, l8c.v0(null, l8c.mh, false), 0.3f, false, xo6.M0(2131742806, null), false, false);
        if (z9) {
            G1(false);
        }
        u9dVar2.d(true, z10);
        u9dVar.d(true, z10);
        u9dVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        gj5 gj5Var = this.n1;
        if (z) {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fp0 fp0Var = this.n5;
        if (z2) {
            gj5Var.setTranslationX(fp0Var.e * cn.M(94.0f));
            gj5Var.setTranslationY(0.0f);
        } else {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(fp0Var.e * cn.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        TLRPC.Chat N0;
        TLRPC.User user;
        rk5 rk5Var = this.G1;
        if (rk5Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
            if (!groupCallParticipant.self) {
                tj5 tj5Var = this.S3;
                tj5Var.getClass();
                if (tj5Var.x.get(fi7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long F1 = fi7.F1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (F1 > 0) {
                            user = pq7.v1(i3).a2(Long.valueOf(F1));
                            N0 = null;
                        } else {
                            N0 = pq7.v1(i3).N0(Long.valueOf(F1));
                            user = null;
                        }
                        if (user != null || N0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(uwc.k(user, true), new etc(cn.o()), 0);
                            } else {
                                spannableStringBuilder.append(N0.title, new etc(cn.o()), 0);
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
            String J0 = xo6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            rk5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        rk5Var.getSubtitleTextView().k(xo6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            rk5Var.invalidate();
            rk5Var.getSubtitleTextView().setPivotX(0.0f);
            rk5Var.getSubtitleTextView().setPivotY(rk5Var.getMeasuredHeight() >> 1);
            rk5Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            cn.V3(rk5Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        pj5 pj5Var = this.d4;
        if (z) {
            pj5Var.setTranslationX(0.0f);
            pj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fp0 fp0Var = this.n5;
        if (z2) {
            pj5Var.setTranslationX(fp0Var.e * cn.M(94.0f));
            pj5Var.setTranslationY(0.0f);
        } else {
            pj5Var.setTranslationX(0.0f);
            pj5Var.setTranslationY(fp0Var.e * cn.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        fh2 fh2Var = this.S2;
        kj5 kj5Var = this.W2;
        if (fh2Var == null) {
            if (hh2.W(this.R2)) {
                kj5Var.b(xo6.M0(2131742904, null), z);
                return;
            } else {
                kj5Var.b(xo6.M0(2131742783, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(fh2Var.b.title);
        rk5 rk5Var = this.G1;
        if (isEmpty) {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(rk5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                rk5 rk5Var2 = this.G1;
                if (z) {
                    rk5Var2.R(chat2.title, true, 180L, null);
                    rk5Var.getTitleTextView().setOnClickListener(new li5(this, (byte) 8));
                } else {
                    rk5Var2.setTitle(chat2.title);
                }
                if (!hh2.W(this.R2)) {
                    kj5Var.b(xo6.M0(2131742748, null), z);
                } else if (e1()) {
                    kj5Var.b(this.R2.title, z);
                } else {
                    kj5Var.b(xo6.M0(2131742889, null), z);
                }
            } else if (this.R2 == null) {
                rk5Var.setTitle(xo6.M0(2131751746, null));
                kj5Var.b(xo6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(rk5Var.getTitle())) {
            fh2 fh2Var2 = this.S2;
            rk5 rk5Var3 = this.G1;
            if (z) {
                rk5Var3.R(fh2Var2.b.title, true, 180L, null);
                rk5Var.getTitleTextView().setOnClickListener(new li5(this, (byte) 7));
            } else {
                rk5Var3.setTitle(fh2Var2.b.title);
            }
            kj5Var.b(this.S2.b.title, z);
        }
        p5b titleTextView = rk5Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                kj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                kj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new vl5(titleTextView));
            TextView textView = kj5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new vl5(textView), (Drawable) null);
            TextView nextTextView = kj5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new vl5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        zqd zqdVar = this.v3;
        float V1 = cn.V1(u5 ? (1.0f - this.q5.e) * cn.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * cn.M(94.0f)) - (cn.M(104.0f) * this.S3.c)) - cn.M(91.0f), -((zqdVar.d() - this.b.getPaddingBottom()) + f + (cn.M(68.0f) * this.o5.e) + cn.M(10.0f)), zqdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cn.M(250.0f));
        em6 em6Var = this.j3;
        if (em6Var != null) {
            i = em6Var.getContentHeight();
            em6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        sm5 sm5Var = this.U1;
        sm5Var.setTranslationY(V1 - f2);
        sm5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        a51 a51Var;
        if (this.H != null) {
            int M = cn.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cn.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(cn.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + cn.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            w51 w51Var = w51.x;
            if (w51Var == null || (a51Var = w51Var.e) == null || a51Var.getParent() == null || a51Var.getParent().getParent() != this.H) {
                return;
            }
            a51Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cn.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = cn.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(cn.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = cn.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(cn.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void N0() {
        ym5 ym5Var = this.N4;
        if (ym5Var != null) {
            ym5Var.a.setRoundCorners(cn.M(8.0f));
            ym5 ym5Var2 = this.N4;
            ym5Var2.h = false;
            ym5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        mo5 mo5Var = this.L4;
        if (mo5Var != null && !this.P4 && mo5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        mo5 mo5Var2 = this.L4;
        if (mo5Var2 != null) {
            mo5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        dm5 dm5Var = this.O4;
        if (dm5Var != null) {
            dm5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // i01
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
            int i2 = l8c.th;
            iArr[0] = l8c.v0(null, i2, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.uh, false), l8c.v0(null, l8c.ih, false));
            iArr[2] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = l8c.v0(null, l8c.sh, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.hh, false), l8c.v0(null, l8c.ih, false));
            iArr[2] = l8c.v0(null, l8c.gh, false);
        } else if (i == 1) {
            iArr[0] = l8c.v0(null, l8c.ph, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.kh, false), l8c.v0(null, l8c.lh, false));
            iArr[2] = l8c.v0(null, l8c.jh, false);
        } else if (d1(i)) {
            iArr[0] = l8c.v0(null, l8c.Th, false);
            iArr[1] = l8c.v0(null, l8c.Uh, false);
            iArr[2] = l8c.v0(null, l8c.Vh, false);
        } else {
            int i3 = l8c.th;
            iArr[0] = l8c.v0(null, i3, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.vh, false), l8c.v0(null, l8c.wh, false));
            iArr[2] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = or2.f(0.5f, l8c.v0(null, l8c.Rh, false), l8c.v0(null, l8c.Th, false));
        } else if (i == 1) {
            iArr[3] = or2.f(0.75f, l8c.v0(null, l8c.kh, false), or2.f(0.5f, l8c.v0(null, l8c.oh, false), l8c.v0(null, l8c.qh, false)));
        } else {
            iArr[3] = or2.f(0.5f, l8c.v0(null, l8c.sh, false), l8c.v0(null, l8c.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(gh2 gh2Var) {
        gh2 gh2Var2;
        if (gh2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            tj5 tj5Var = this.S3;
            if (tj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            hl5 hl5Var = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    hl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (gh2Var == null) {
                    if (hl5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = hl5Var.getViewTreeObserver();
                        wk5 wk5Var = new wk5(this, b2);
                        this.h4 = wk5Var;
                        viewTreeObserver.addOnPreDrawListener(wk5Var);
                        return;
                    }
                    hl5Var.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = hl5Var.getViewTreeObserver();
                    wk5 wk5Var2 = new wk5(this, objArr == true ? 1 : 0);
                    this.h4 = wk5Var2;
                    viewTreeObserver2.addOnPreDrawListener(wk5Var2);
                    return;
                }
                pj5 pj5Var = this.d4;
                if (pj5Var.getVisibility() == 0) {
                    tj5Var.h(gh2Var);
                    cn.Z3(pj5Var);
                    return;
                }
                pj5Var.setVisibility(0);
                em5 em5Var = this.g4;
                em5Var.G(pj5Var, false);
                this.k2 = true;
                if (!tj5Var.b) {
                    ArrayList arrayList = em5Var.e;
                    di6 di6Var = (di6) pj5Var.getLayoutManager();
                    if (di6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((gh2) arrayList.get(i)).equals(gh2Var)) {
                                di6Var.g1(i, cn.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = hl5Var.getViewTreeObserver();
                y yVar = new y(this, gh2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                hl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            fo5 fo5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (gh2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    ym5 ym5Var = (ym5) arrayList4.get(i2);
                    fm5 fm5Var = ym5Var.c;
                    if (fm5Var != null) {
                        fm5Var.setRenderer(null);
                        dm5 dm5Var = ym5Var.d;
                        if (dm5Var != null) {
                            dm5Var.setRenderer(null);
                        }
                        fm5 fm5Var2 = ym5Var.e;
                        if (fm5Var2 != null) {
                            fm5Var2.setRenderer(null);
                        }
                        arrayList2.add(ym5Var.x);
                        ym5Var.b(false);
                        ym5Var.animate().alpha(0.0f).setListener(new qk5(this, ym5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                fo5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ym5 ym5Var2 = (ym5) arrayList4.get(i3);
                    if (ym5Var2.e != null && ((gh2Var2 = ym5Var2.x) == null || !gh2Var2.equals(gh2Var))) {
                        arrayList2.add(ym5Var2.x);
                        ym5Var2.b(false);
                        dm5 dm5Var2 = ym5Var2.d;
                        if (dm5Var2 != null) {
                            dm5Var2.setRenderer(null);
                        }
                        fm5 fm5Var3 = ym5Var2.c;
                        if (fm5Var3 != null) {
                            fm5Var3.setRenderer(null);
                        }
                        ym5Var2.animate().alpha(0.0f).setListener(new qk5(this, ym5Var2, b2));
                    }
                }
                this.E4 = true;
                fo5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    cn.g3(new ef5(this, arrayList2, b));
                }
            }
            boolean z2 = !tj5Var.b;
            ViewTreeObserver viewTreeObserver4 = hl5Var.getViewTreeObserver();
            ks1 ks1Var = new ks1(this, gh2Var, z2);
            this.h4 = ks1Var;
            viewTreeObserver4.addOnPreDrawListener(ks1Var);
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
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(V0()));
        byte b = 0;
        if (N0 != null && !hh2.t0(N0)) {
            TLRPC.ChatFull O0 = pq7.v1(i2).O0(V0());
            String K = hh2.K(this.R2, false);
            String o = !TextUtils.isEmpty(K) ? yz6.o(pq7.v1(i2).S2, "/", K, new StringBuilder()) : (O0 == null || (tL_chatInviteExported = O0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                k1(null, o, true, z);
                return;
            }
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = pq7.o1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new cm1((Object) this, (Object) O0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                fh2 fh2Var = this.S2;
                tLMethod_phone_exportGroupCallInvite.call = fh2Var.h(fh2Var.a);
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new ti5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            tj5 tj5Var = this.S3;
            if (tj5Var.b) {
                return tj5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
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
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        fh2 fh2Var = this.S2;
        if (fh2Var == null) {
            fh2 fh2Var2 = sharedInstance.groupCall;
            this.S2 = fh2Var2;
            this.g4.c = fh2Var2;
            this.S3.setGroupCall(fh2Var2);
            fh2Var = this.S2;
            this.f4.c = fh2Var;
        }
        byte b = 0;
        sm5 sm5Var = this.U1;
        if (sm5Var != null) {
            sm5Var.J0(this.m1.a, fh2Var.h(false));
        }
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        gl5 gl5Var = this.N1;
        if (gl5Var == null || gl5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, l8c.v0(null, l8c.mh, false), 0.3f, false, xo6.M0(2131742806, null), false, true);
        G1(true);
        this.q3.setText(xo6.M0(hh2.W(this.R2) ? 2131742923 : 2131742822, null));
        hl5 hl5Var = this.I1;
        hl5Var.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hl5Var, (Property<hl5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hl5Var, (Property<hl5, Float>) View.TRANSLATION_Y, cn.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gl5Var, (Property<gl5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gl5Var, (Property<gl5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gl5Var, (Property<gl5, Float>) property, 0.0f);
        p5b p5bVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property, 0.0f);
        p5b p5bVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(p5bVar2, (Property<p5b, Float>) property2, 0.0f), ObjectAnimator.ofFloat(p5bVar2, (Property<p5b, Float>) property3, 0.0f), ObjectAnimator.ofFloat(p5bVar2, (Property<p5b, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(m93.g);
        animatorSet.addListener(new xk5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User a2 = pq7.v1(k5Var.a).a2(Long.valueOf(j));
            if (a2 != null) {
                byte b = 1;
                ef[] efVarArr = {new ef(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                fh2 fh2Var = this.S2;
                tLMethod_phone_inviteToGroupCall.call = fh2Var.h(fh2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = a2.id;
                tL_inputUser.access_hash = a2.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new yi5(this, j, efVarArr, a2, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    cn.h3(new xf5(this, efVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = cn.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - cn.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        gh2 gh2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = j38.x2;
        hl5 hl5Var = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            fh2 fh2Var = this.S2;
            if (fh2Var == null || fh2Var.b.id != l.longValue()) {
                return;
            }
            fh2 fh2Var2 = this.S2;
            if (fh2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            k5 k5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !fh2Var2.k())) {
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
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                cn.h3(new ni5(this, b4), 3000L);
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
            int childCount = hl5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = hl5Var.getChildAt(i5);
                if (childAt instanceof mo5) {
                    ((mo5) childAt).a(true, false);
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
                        ArrayList arrayList = pq7.v1(k5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((TLRPC.Dialog) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (km3.D(longValue)) {
                        TLRPC.User a2 = pq7.v1(k5Var.a).a2(l2);
                        if (a2 != null) {
                            if (this.S2.b.participants_count < 250 || uwc.y(a2) || a2.verified || i4 != 0) {
                                Y0().k(0L, 44, a2, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat N0 = pq7.v1(k5Var.a).N0(Long.valueOf(-longValue));
                    if (N0 != null) {
                        if (this.S2.b.participants_count < 250 || !hh2.r0(N0) || N0.verified || i4 != 0) {
                            Y0().k(0L, 44, N0, this.R2, null, null);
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
        if (i == j38.z2) {
            tj5 tj5Var = this.S3;
            if (tj5Var.b && this.S2 != null) {
                boolean c = tj5Var.c();
                fh2 fh2Var3 = this.S2;
                if (fh2Var3 != null && tj5Var.b && (gh2Var = tj5Var.e) != null && fh2Var3.d.f(fi7.F1(gh2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    gh2 gh2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        gh2 gh2Var3 = (gh2) arrayList2.get(i4);
                        if (this.S2.P.g(fi7.F1(gh2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = gh2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && tj5Var.d != fi7.F1(groupCallParticipant3.peer)) {
                                gh2Var2 = gh2Var3;
                            }
                        }
                        i4++;
                    }
                    if (gh2Var2 != null) {
                        R0(gh2Var2);
                    }
                }
            }
            tj5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == j38.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == j38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = el.K(getContext(), xo6.M0(2131742748, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? hh2.W(this.R2) ? xo6.M0(2131742894, null) : xo6.M0(2131742761, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? hh2.W(this.R2) ? xo6.M0(2131742920, null) : xo6.M0(2131742812, null) : y50.k(new StringBuilder(xo6.M0(2131751028, null)), "\n", str));
                K.i(new si5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == j38.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = fi7.F1(this.t2);
            fh2 fh2Var4 = this.S2;
            if (fh2Var4 == null || chatFull.id != (-F1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) fh2Var4.d.f(F1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            z0(true);
            cn.Z3(hl5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(xo6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131742948 : 2131742858, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == j38.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == j38.C2) {
            int childCount2 = hl5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                vp9 J = hl5Var.J(hl5Var.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof mo5) {
                        mo5 mo5Var = (mo5) view;
                        if (mo5Var.getParticipant() != null) {
                            mo5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == j38.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = fi7.F1(this.t2);
            if (this.S2 == null || F12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            z0(true);
            cn.Z3(hl5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(xo6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131742949 : 2131742859, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == j38.l0) {
            z0(true);
            cn.Z3(hl5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = pq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            cn.Z3(hl5Var);
            return;
        }
        if (i == j38.A2) {
            pk5 pk5Var = this.s2;
            if (pk5Var != null) {
                pk5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == j38.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ml5 ml5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ml5Var.b(strArr);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        dq5 dq5Var = this.x3;
        if (dq5Var != null) {
            dq5Var.dismiss();
        }
        this.k2 = true;
        j38.e().k(j38.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        j38.f(i).n(this, j38.O0);
        j38.f(i2).n(this, j38.x2);
        j38.f(i2).n(this, j38.V);
        j38.f(i2).n(this, j38.w1);
        j38.f(i2).n(this, j38.C2);
        j38.f(i2).n(this, j38.G0);
        j38.f(i2).n(this, j38.l0);
        j38.f(i2).n(this, 2);
        j38.f(i2).n(this, j38.A2);
        j38.f(i2).n(this, j38.z2);
        j38.f(i2).n(this, j38.Y3);
        j38.e().n(this, j38.W4);
        j38.e().n(this, j38.E2);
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
        fh2 fh2Var = this.S2;
        return fh2Var != null && fh2Var.b.rtmp_stream;
    }

    @Override // i01
    public final boolean f0() {
        s5 = true;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, fh2 fh2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final eh2 eh2Var;
        if (view instanceof fm5) {
            R0(((fm5) view).getParticipant());
            return;
        }
        if (view instanceof mo5) {
            w1((mo5) view);
            return;
        }
        boolean z2 = view instanceof gm5;
        final byte b = 0;
        final byte b2 = 1;
        tl5 tl5Var = this.H1;
        if (!z2) {
            if (i != tl5Var.x) {
                if (i != tl5Var.y) {
                    if (i == tl5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                fh2 fh2Var2 = this.S2;
                if (fh2Var2 == null || fh2Var2.b == null) {
                    return;
                }
                bxc bxcVar = new bxc(launchActivity, this.a, new bb3());
                fh2 fh2Var3 = this.S2;
                bxcVar.r2.addAll(fh2Var3 != null ? (Collection) Collection.-EL.stream(fh2Var3.e).map(new m20((byte) 8)).collect(Collectors.toSet()) : null);
                bxcVar.b1(false, true);
                bxcVar.q2 = new ni5(this, (byte) 9);
                bxcVar.b1(false, true);
                bxcVar.s2 = new ej2((Object) this, (Object) fh2Var, (byte) 26);
                bxcVar.show();
                return;
            }
            if (hh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && hh2.t0(chat)) {
                W0(false);
                return;
            }
            k5 k5Var = this.m1;
            TLRPC.ChatFull O0 = pq7.v1(k5Var.a).O0(V0());
            if (O0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.R2;
                fh2 fh2Var4 = this.S2;
                dq5 dq5Var = new dq5(context, i2, chat2, O0, fh2Var4.d, fh2Var4.n);
                this.x3 = dq5Var;
                dq5Var.setOnDismissListener(new si5(this, (byte) 3));
                dq5 dq5Var2 = this.x3;
                dq5Var2.Z1 = new cj5(this);
                dq5Var2.show();
                return;
            }
            return;
        }
        gm5 gm5Var = (gm5) view;
        if (gm5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", gm5Var.getUser().id);
                if (gm5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - tl5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - tl5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - tl5Var.f;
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
                    if (!z || (eh2Var = (eh2) this.S2.k.get(l)) == null) {
                    }
                    g76 I = g76.I(this.c, this.K0, gm5Var);
                    I.l(R.drawable.msg_endcall, xo6.M0(2131749099, null), new Runnable(this) { // from class: vi5
                        public final /* synthetic */ yl5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            eh2 eh2Var2 = eh2Var;
                            final yl5 yl5Var = this.b;
                            final byte b5 = 1;
                            yl5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = eh2Var2.a;
                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: wi5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            yl5 yl5Var2 = yl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    fh2 fh2Var5 = yl5Var.S2;
                                    if (fh2Var5 != null) {
                                        eh2Var2.b = false;
                                        fh2Var5.k.put(l2, eh2Var2);
                                        yl5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = eh2Var2.a;
                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: wi5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            yl5 yl5Var2 = yl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(eh2Var2.a));
                                    pq7.v1(yl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    fh2 fh2Var6 = yl5Var.S2;
                                    if (fh2Var6 != null) {
                                        fh2Var6.j.remove(l2);
                                        yl5Var.S2.n.remove(l2);
                                        yl5Var.S2.k.remove(l2);
                                        yl5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, eh2Var.a());
                    I.b(R.drawable.msg_remove, xo6.M0(2131749110, null), new Runnable(this) { // from class: vi5
                        public final /* synthetic */ yl5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            eh2 eh2Var2 = eh2Var;
                            final yl5 yl5Var = this.b;
                            final byte b5 = 1;
                            yl5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = eh2Var2.a;
                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: wi5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            yl5 yl5Var2 = yl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    fh2 fh2Var5 = yl5Var.S2;
                                    if (fh2Var5 != null) {
                                        eh2Var2.b = false;
                                        fh2Var5.k.put(l2, eh2Var2);
                                        yl5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = eh2Var2.a;
                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: wi5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            yl5 yl5Var2 = yl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        yl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(eh2Var2.a));
                                    pq7.v1(yl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    fh2 fh2Var6 = yl5Var.S2;
                                    if (fh2Var6 != null) {
                                        fh2Var6.j.remove(l2);
                                        yl5Var.S2.n.remove(l2);
                                        yl5Var.S2.k.remove(l2);
                                        yl5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(l8c.a0(cn.M(8.0f), cn.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - tl5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - tl5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void g1(i01 i01Var, ef efVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof yx1) {
            boolean la = ((yx1) eVar).la();
            this.p2 = true;
            this.q2 = true;
            cn.h3(new gi((Object) i01Var, (Object) editTextBoldCursor, z, (Object) efVar, (byte) 19), la ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (i01Var != null) {
            i01Var.r0(true);
        } else if (efVar != null) {
            efVar.l(true);
        }
        if (z) {
            cn.h3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(false);
        }
        fl5 fl5Var = this.D1;
        qjd qjdVar = fl5Var.w;
        if (qjdVar != null) {
            qjdVar.b(false);
        }
        fl5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        pj5 pj5Var = this.d4;
        if (pj5Var.getVisibility() == 0) {
            this.g4.G(pj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(true);
        }
        fl5 fl5Var = this.D1;
        qjd qjdVar = fl5Var.w;
        if (qjdVar != null) {
            qjdVar.b(true);
        }
        fl5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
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
            cn.g(str);
            if (cn.G3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof yx1) {
                z3 = ((yx1) eVar).la();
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
                    str5 = hh2.W(this.R2) ? xo6.a0("VoipChannelInviteText", null, 2131742922, str4) : xo6.a0("VoipGroupInviteText", null, 2131742814, str4);
                }
                zk5 zk5Var = new zk5(this, getContext(), str5, str3, str4, str3);
                this.j2 = zk5Var;
                zk5Var.m2 = new up4((Object) this, (byte) 8);
                zk5Var.setOnDismissListener(new si5(this, (byte) 2));
                cn.h3(new ni5(this, (byte) 7), !z3 ? 200L : 0L);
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
        zk5 zk5Var2 = new zk5(this, getContext(), str5, str3, str4, str3);
        this.j2 = zk5Var2;
        zk5Var2.m2 = new up4((Object) this, (byte) 8);
        zk5Var2.setOnDismissListener(new si5(this, (byte) 2));
        cn.h3(new ni5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    @Override // i01
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(l8c.v0(null, l8c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = l8c.Qg;
                t7Var.O(l8c.v0(null, i, false), false);
                t7Var.O(l8c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(l8c.v0(null, l8c.Ng, false));
            }
            int v0 = l8c.v0(null, l8c.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, l8c.v0(null, l8c.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void l1() {
        fh2 fh2Var = this.S2;
        if (fh2Var == null || fh2Var.b == null) {
            return;
        }
        ef efVar = new ef(3, null, getContext());
        efVar.r(300L);
        TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.S2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new eq0((Object) this, (Object) efVar, (Object) tLMethod_phone_exportGroupCallInvite, (byte) 29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af  */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], h8c, java.lang.String, we] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [h8c, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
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
        FrameLayout frameLayout;
        float f;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            k5 k5Var = this.m1;
            TLObject a2 = j > 0 ? pq7.v1(k5Var.a).a2(Long.valueOf(j)) : pq7.v1(k5Var.a).N0(Long.valueOf(-j));
            byte b = 7;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(a2, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, a2, null, null, null);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = l8c.Yg;
                ef efVar = alertDialog$Builder.a;
                efVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = l8c.Qg;
                n9c.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
                FrameLayout frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                le0 le0Var = new le0((h8c) null);
                le0Var.s(cn.M(12.0f));
                yg0 yg0Var = new yg0(getContext());
                yg0Var.setRoundRadius(cn.M(20.0f));
                frameLayout2.addView(yg0Var, mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                le0Var.o(a2);
                boolean z = a2 instanceof TLRPC.User;
                if (z) {
                    TLRPC.User user = (TLRPC.User) a2;
                    yg0Var.g(user, le0Var);
                    str = uwc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) a2;
                    yg0Var.g(chat, le0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                rl4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((xo6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.R2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(xo6.M0(2131742844, null));
                    dg9.r(null, null, 2131742845, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(xo6.M0(2131742863, null));
                    dg9.r(null, null, 2131742864, new Object[]{str}, textView2);
                } else {
                    textView3.setText(xo6.M0(2131742787, null));
                    if (hh2.W(this.R2)) {
                        dg9.r(null, null, 2131742906, new Object[]{str, str5}, textView2);
                    } else {
                        dg9.r(null, null, 2131742788, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z2 = xo6.a0;
                frameLayout2.addView(textView3, mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(xo6.M0(2131742753, null), new x44(this, a2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z) {
                        alertDialog$Builder.j(xo6.M0(2131742846, null), new mv0((Object) this, a2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(xo6.M0(2131752532, r14), r14);
                efVar.k(l8c.v0(r14, l8c.dh, false));
                efVar.show();
                if (i != 2 || (textView = (TextView) efVar.d(-1)) == null) {
                    return;
                }
                n9c.X(textView, l8c.eh, r14);
                return;
            }
            if (i == 6) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.u0(new yx1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof yx1) && ((yx1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new yx1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(a2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                m06 m06Var = this.Z3;
                if (m06Var == null || !m06Var.g()) {
                    TLRPC.User f2 = hwc.h(k5Var.a).f();
                    m06 m06Var2 = new m06(0, true, true);
                    this.Z3 = m06Var2;
                    m06Var2.L = true;
                    m06Var2.V = true;
                    m06Var2.K = true;
                    m06Var2.N = true;
                    m06Var2.W = true;
                    m06Var2.a = this.a2.O().getLastFragment();
                    m06 m06Var3 = this.Z3;
                    jl5 jl5Var = new jl5(this, j);
                    this.a4 = jl5Var;
                    m06Var3.b = jl5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f2.photo;
                    m06Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ni5(this, b2), new h5((byte) 6), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = el.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? xo6.M0(2131743211, null) : xo6.M0(2131751382, null);
                final ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M0;
                efVar2.X = xo6.M0(j > 0 ? 2131742838 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    if (pq7.v1(i7).O0(j2) == null) {
                        f = 8.0f;
                        pq7.v1(i7).i3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = l8c.Qg;
                        n9c.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? xo6.M0(2131743211, null) : xo6.M0(2131751382, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(l8c.R(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : j38.d4;
                        editText2.setFilters(new InputFilter[]{new rj(i9, context, numberTextView)});
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(l8c.v0(null, l8c.v6, false));
                        numberTextView.setImportantForAccessibility(2);
                        ViewGroup viewGroup = frameLayout;
                        viewGroup.addView(numberTextView, mgf.d(20, 20.0f, !xo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!xo6.a0 ? cn.M(24.0f) : 0, cn.M(f), !xo6.a0 ? 0 : cn.M(24.0f), cn.M(f));
                        editText2.addTextChangedListener(new sj(i9, numberTextView));
                        cn.X3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(viewGroup);
                        final gh ghVar = new gh(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(xo6.M0(2131745505, null), ghVar);
                        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                        efVar2.R = new sg(editText2, 1 == true ? 1 : 0);
                        viewGroup.addView(editText2, mgf.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        cn.I3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    ef efVar3 = efVar2;
                                    if (efVar3.isShowing()) {
                                        ghVar.y(efVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        efVar2.k(l8c.v0(null, l8c.dh, false));
                        efVar2.show();
                        efVar2.p(l8c.v0(null, i8, false));
                        return;
                    }
                } else {
                    frameLayout = frameLayout3;
                }
                f = 8.0f;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = l8c.Qg;
                n9c.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? xo6.M0(2131743211, null) : xo6.M0(2131751382, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(l8c.R(context));
                editText22.setMaxLines(4);
                editText22.setRawInputType(147457);
                editText22.setImeOptions(6);
                if (j <= 0) {
                }
                editText22.setFilters(new InputFilter[]{new rj(i9, context, numberTextView2)});
                numberTextView2.setCenterAlign(true);
                numberTextView2.setTextSize(15);
                numberTextView2.setTextColor(l8c.v0(null, l8c.v6, false));
                numberTextView2.setImportantForAccessibility(2);
                ViewGroup viewGroup2 = frameLayout;
                viewGroup2.addView(numberTextView2, mgf.d(20, 20.0f, !xo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!xo6.a0 ? cn.M(24.0f) : 0, cn.M(f), !xo6.a0 ? 0 : cn.M(24.0f), cn.M(f));
                editText22.addTextChangedListener(new sj(i9, numberTextView2));
                cn.X3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(viewGroup2);
                final gh ghVar2 = new gh(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(xo6.M0(2131745505, null), ghVar2);
                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                efVar2.R = new sg(editText22, 1 == true ? 1 : 0);
                viewGroup2.addView(editText22, mgf.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                cn.I3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ef efVar3 = efVar2;
                            if (efVar3.isShowing()) {
                                ghVar2.y(efVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                efVar2.k(l8c.v0(null, l8c.dh, false));
                efVar2.show();
                efVar2.p(l8c.v0(null, i82, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(a2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, a2, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(a2, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(a2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, hh2.H(groupCallParticipant));
                Y0().k(0L, i == i2 ? 31 : 36, a2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = el.a;
            if (km3.D(j)) {
                TLRPC.User a22 = pq7.v1(i10).a2(Long.valueOf(j));
                str2 = a22.first_name;
                str3 = a22.last_name;
            } else {
                str2 = pq7.v1(i10).N0(Long.valueOf(-j)).title;
                str3 = null;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742857;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742856;
            }
            String M02 = xo6.M0(i3, r15);
            ef efVar3 = alertDialog$Builder3.a;
            efVar3.V = M02;
            LinearLayout j3 = dg9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = l8c.Qg;
            n9c.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(xo6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742855;
            }
            editText3.setHint(xo6.M0(i4, str4));
            editText3.setBackground(l8c.R(context2));
            editText3.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                n9c.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(xo6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(xo6.M0(2131748668, null));
                editText.setBackground(l8c.R(context2));
                editText.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            } else {
                editText = null;
            }
            cn.I3(editText3);
            j3.addView(editText3, mgf.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, mgf.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            we bhVar = new bh(editText3, j, i10, editText4);
            alertDialog$Builder3.j(xo6.M0(2131745505, null), bhVar);
            alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
            byte b3 = 0;
            efVar3.R = new ch(editText3, editText4, b3);
            efVar3.k(l8c.v0(null, l8c.dh, false));
            efVar3.show();
            efVar3.p(l8c.v0(null, i11, false));
            dh dhVar = new dh(efVar3, bhVar, b3);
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
    public final void o1(boolean z, mo5 mo5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        ym5 ym5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        ym5 ym5Var2;
        ym5 ym5Var3;
        float paddingLeft = this.b.getPaddingLeft() + cn.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + cn.M(14.0f);
        boolean z3 = this.P4;
        vj5 vj5Var = this.k1;
        hl5 hl5Var = this.I1;
        if (z3) {
            f2 = (hl5Var.getX() + (mo5Var.getX() + mo5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (hl5Var.getY() + (mo5Var.getY() + mo5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = mo5Var.getAvatarImageView().getMeasuredHeight() / hl5Var.getMeasuredWidth();
            i = (int) ((mo5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (vj5Var.H0.k(vj5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            fm5 fm5Var = this.M4;
            tj5 tj5Var = this.S3;
            if (fm5Var == null || !z2) {
                dm5 dm5Var = this.O4;
                if (dm5Var != null) {
                    ym5 ym5Var4 = this.N4;
                    pj5 pj5Var = this.d4;
                    if (ym5Var4 == null) {
                        float x = (tj5Var.getX() + (pj5Var.getX() + (this.O4.getX() + dm5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (tj5Var.getY() + (pj5Var.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / hl5Var.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (ym5Var = this.N4) != null) {
                            ym5Var.invalidate();
                            tj5Var.invalidate();
                            ym5 ym5Var5 = this.N4;
                            ym5Var5.h = false;
                            ym5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (tj5Var.getX() + (pj5Var.getX() + dm5Var.getX())) - paddingLeft;
                        f = (tj5Var.getY() + (pj5Var.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    ym5Var.invalidate();
                    tj5Var.invalidate();
                    ym5 ym5Var52 = this.N4;
                    ym5Var52.h = false;
                    ym5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (hl5Var.getX() + fm5Var.getX()) - paddingLeft;
                f = ((hl5Var.getY() + this.M4.getY()) + cn.M(2.0f)) - paddingTop;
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
        uj5 uj5Var = this.s4;
        if (z) {
            xj5 xj5Var = this.r4;
            xj5Var.setScaleX(f7);
            xj5Var.setScaleY(f7);
            xj5Var.setTranslationX(f2);
            xj5Var.setTranslationY(f6);
            uj5Var.setAlpha(0.0f);
        }
        vj5Var.N(i2, i2);
        if (this.Y3) {
            zj5 zj5Var = this.T3;
            if (z) {
                zj5Var.setAlpha(0.0f);
            }
            j19.t(zj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        j19.t(uj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (ym5Var3 = this.N4) != null) {
            ym5Var3.h = false;
            ym5Var3.j(true);
            if (vj5Var.H0.k(vj5Var.getCurrentItem()) != 0) {
                um5 um5Var = this.N4.a;
                um5Var.I = false;
                c = 0;
                um5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qi5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yl5 yl5Var = yl5.this;
                        yl5Var.V3 = floatValue;
                        yl5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        xj5 xj5Var2 = yl5Var.r4;
                        xj5Var2.setScaleX(f8);
                        xj5Var2.setScaleY(f8);
                        xj5Var2.setTranslationX((1.0f - yl5Var.V3) * f2);
                        xj5Var2.setTranslationY((1.0f - yl5Var.V3) * f6);
                        if (!yl5Var.Y3) {
                            yl5Var.K4.setAlpha((int) (yl5Var.V3 * 100.0f));
                        }
                        ym5 ym5Var6 = yl5Var.N4;
                        if (ym5Var6 != null) {
                            ym5Var6.a.setRoundCorners((1.0f - yl5Var.V3) * cn.M(8.0f));
                        }
                        xj5Var2.invalidate();
                        yl5Var.b.invalidate();
                        vj5 vj5Var2 = yl5Var.k1;
                        int i3 = (int) ((1.0f - yl5Var.V3) * i2);
                        vj5Var2.N(i3, i3);
                    }
                });
                this.R4 = j38.f(this.m1.a).p(new int[]{j38.d0, j38.a2, j38.C}, this.R4, true);
                ym5Var2 = this.M4 != null ? this.N4 : null;
                if (ym5Var2 != null) {
                    ym5Var2.f = true;
                }
                ofFloat.addListener(new qy((Object) this, (Object) ym5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(m93.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(m93.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    um5 um5Var2 = this.N4.a;
                    if (um5Var2.I) {
                        um5Var2.K.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qi5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl5 yl5Var = yl5.this;
                yl5Var.V3 = floatValue;
                yl5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                xj5 xj5Var2 = yl5Var.r4;
                xj5Var2.setScaleX(f8);
                xj5Var2.setScaleY(f8);
                xj5Var2.setTranslationX((1.0f - yl5Var.V3) * f2);
                xj5Var2.setTranslationY((1.0f - yl5Var.V3) * f6);
                if (!yl5Var.Y3) {
                    yl5Var.K4.setAlpha((int) (yl5Var.V3 * 100.0f));
                }
                ym5 ym5Var6 = yl5Var.N4;
                if (ym5Var6 != null) {
                    ym5Var6.a.setRoundCorners((1.0f - yl5Var.V3) * cn.M(8.0f));
                }
                xj5Var2.invalidate();
                yl5Var.b.invalidate();
                vj5 vj5Var2 = yl5Var.k1;
                int i3 = (int) ((1.0f - yl5Var.V3) * i2);
                vj5Var2.N(i3, i3);
            }
        });
        this.R4 = j38.f(this.m1.a).p(new int[]{j38.d0, j38.a2, j38.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (ym5Var2 != null) {
        }
        ofFloat.addListener(new qy((Object) this, (Object) ym5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(m93.f);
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
        hl5 hl5Var = this.I1;
        if (hl5Var.getVisibility() == 0) {
            cn.Z3(hl5Var);
        }
        pj5 pj5Var = this.d4;
        if (pj5Var.getVisibility() == 0) {
            cn.Z3(pj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        pk5 pk5Var = this.s2;
        if (pk5Var != null) {
            pk5Var.a(false, false);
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
            ((ym5) arrayList.get(i)).j(true);
        }
        pk5 pk5Var = this.s2;
        if (pk5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        pk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // i01, android.app.Dialog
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

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.z1.setText("");
        fh2 fh2Var = this.S2;
        if (fh2Var == null || fh2Var.b == null || (h = fh2Var.h(fh2Var.a)) == null) {
            return;
        }
        fh2 fh2Var2 = this.S2;
        long j = fh2Var2.b.id;
        TLRPC.Peer peer = fh2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? km3.n(peer) : hwc.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        tj5 tj5Var = this.S3;
        float max = Math.max(f, tj5Var == null ? 0.0f : tj5Var.c);
        int i = l8c.Sg;
        int v0 = l8c.v0(null, i, false);
        int i2 = l8c.Pg;
        int U0 = cn.U0(f, 1.0f, v0, l8c.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cn.U0(max, 1.0f, l8c.v0(null, i, false), l8c.v0(null, i2, false));
        int U02 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, l8c.ch, false));
        ml5 ml5Var = this.h2;
        if (ml5Var != null) {
            ml5Var.j = U02;
            wb wbVar = ml5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        hl5 hl5Var = this.I1;
        hl5Var.setGlowColor(U02);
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
        int U03 = cn.U0(f, 1.0f, l8c.v0(null, l8c.mh, false), l8c.v0(null, l8c.nh, false));
        this.s1.a(U03, U03);
        int U04 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Ug, false), l8c.v0(null, l8c.Xg, false));
        int U05 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Vg, false), l8c.v0(null, l8c.ah, false));
        int u0 = l8c.u0(l8c.xi, this.K0);
        int childCount = hl5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = hl5Var.getChildAt(i4);
            if (childAt instanceof go5) {
                go5 go5Var = (go5) childAt;
                if (c1()) {
                    go5Var.a(u0, u0);
                } else {
                    go5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof mo5;
                rk5 rk5Var = this.G1;
                if (z) {
                    ((mo5) childAt).f(rk5Var.getTag() != null ? l8c.ah : l8c.Vg, U05);
                } else if (childAt instanceof gm5) {
                    ((gm5) childAt).a(rk5Var.getTag() != null ? l8c.ah : l8c.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        hl5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        fh2 fh2Var = this.S2;
        togglegroupcallsettings.call = fh2Var.h(fh2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        pv3 pv3Var = Utilities.d;
        Objects.requireNonNull(pv3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new dj2(pv3Var, b), new ui5(this, b));
    }

    public final void s1(float f) {
        hl5 hl5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        vp9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        fh2 fh2Var = this.S2;
        if (fh2Var == null || (hl5Var = this.I1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(fi7.F1(this.t2))) == null) {
            return;
        }
        tj5 tj5Var = this.S3;
        if (tj5Var.b) {
            int i = 0;
            while (true) {
                pj5 pj5Var = this.d4;
                if (i >= pj5Var.getChildCount()) {
                    break;
                }
                dm5 dm5Var = (dm5) pj5Var.getChildAt(i);
                if (fi7.F1(dm5Var.getParticipant().peer) == fi7.F1(groupCallParticipant.peer)) {
                    dm5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (N = hl5Var.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof mo5) {
                    ((mo5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        tj5Var.i(groupCallParticipant, f * 15.0f);
    }

    @Override // i01, android.app.Dialog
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
        float M = f - cn.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        tj5 tj5Var = this.S3;
        nj5 nj5Var = this.X2;
        kj5 kj5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - cn.M(14.0f))));
            i = (int) (cn.M(cn.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = ds1.f(min, 0.1f, 1.2f, 1.0f);
            kj5Var.setScaleX(Math.max(0.9f, f3));
            kj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            kj5Var.setAlpha((1.0f - tj5Var.c) * Math.max(0.0f, f4));
            nj5Var.setScaleX(Math.max(0.9f, f3));
            nj5Var.setScaleY(Math.max(0.9f, f3));
            nj5Var.setAlpha((1.0f - tj5Var.c) * Math.max(0.0f, f4));
        } else {
            kj5Var.setScaleX(1.0f);
            kj5Var.setScaleY(1.0f);
            kj5Var.setAlpha(1.0f - tj5Var.c);
            nj5Var.setScaleX(1.0f);
            nj5Var.setScaleY(1.0f);
            nj5Var.setAlpha(1.0f - tj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        mk5 mk5Var = this.J1;
        if (mk5Var != null) {
            mk5Var.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            gj5 gj5Var = this.n1;
            gj5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            gj5Var.invalidate();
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

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (hh2.w(2, r35.R2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L102;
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
        mo5 mo5Var;
        wl5 wl5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        xz5 m;
        xz5 m2;
        boolean z2;
        jl5 jl5Var;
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
        TLRPC.ChatParticipants chatParticipants;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                P0(true);
                return false;
            }
            cl5 cl5Var = this.T4;
            if (cl5Var != null) {
                cl5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof fm5) {
                fm5 fm5Var = (fm5) view;
                if (fm5Var.getParticipant() != this.S2.z) {
                    mo5Var = new mo5(fm5Var.getContext());
                    mo5Var.e(this.m1, fm5Var.getParticipant().a, this.S2, fi7.F1(this.t2), null, false);
                    pn pnVar = mo5Var.s;
                    if (pnVar != null) {
                        pnVar.f();
                    }
                    this.P4 = false;
                    this.M4 = fm5Var;
                    this.N4 = fm5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(mo5Var, mgf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (mo5Var != null) {
                        boolean z4 = (t5 || u5 || cn.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = mo5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new us1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new oi5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            bl5 bl5Var = new bl5(getContext(), linearLayout, linearLayout2);
                            bl5Var.setMinimumWidth(cn.M(240.0f));
                            bl5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, l8c.ch, false));
                            if (linearLayout2 == null || mo5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                wl5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                bl5Var.addView(linearLayout2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                wl5Var = new wl5(this, getContext(), participant);
                                linearLayout2.addView(wl5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(cn.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            bl5Var.addView(linearLayout, mgf.k(0.0f, wl5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            le leVar = new le(getContext(), bl5Var);
                            leVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(leVar, mgf.c(-2.0f, -2));
                            long F1 = fi7.F1(participant.peer);
                            wl5 wl5Var2 = wl5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof TLRPC.TL_peerUser;
                            k5 k5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (hh2.T(this.R2)) {
                                pq7 v1 = pq7.v1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                mv6 mv6Var = (mv6) v1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = mv6Var == null ? null : (TLRPC.ChannelParticipant) mv6Var.f(j2);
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
                                TLRPC.ChatFull O0 = pq7.v1(k5Var.a).O0(V0());
                                if (O0 != null && (chatParticipants = O0.participants) != null) {
                                    int size = chatParticipants.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i5);
                                        TLRPC.ChatFull chatFull = O0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            O0 = chatFull;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (mo5Var.c()) {
                                if (c1() && mo5Var.O) {
                                    str = null;
                                    y50.t(null, 2131742836, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(xo6.M0(mo5Var.b.getImageReceiver().D() ? 2131742947 : 2131742684, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (F1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742949;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742859;
                                    }
                                    arrayList.add(xo6.M0(i4, str3));
                                } else {
                                    arrayList.add(xo6.M0(TextUtils.isEmpty(str4) ? 2131742948 : 2131742858, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (F1 > 0) {
                                    i3 = 2131742857;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742856;
                                }
                                arrayList.add(xo6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        y50.u(null, 2131742760, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    y50.u(null, 2131742801, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(xo6.M0(2131742842, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                TLRPC.Peer peer = participant.peer;
                                if (peer != null) {
                                    long j3 = peer.channel_id;
                                    if (j3 != 0 && !hh2.m0(this.a, j3)) {
                                        y50.t(null, 2131742795, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            fh2 fh2Var = this.S2;
                                            if (fh2Var != null && (groupCall = fh2Var.b) != null && groupCall.creator) {
                                                y50.t(null, 2131742753, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                y50.t(null, 2131742793, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    y50.u(null, 2131742760, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    y50.u(null, 2131742800, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !hh2.m0(this.a, j4)) {
                                        y50.u(null, 2131742795, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                y50.u(null, 2131742794, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = l8c.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(l8c.v0(null, i8, false), l8c.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = l8c.eh;
                                    c8Var.d(l8c.v0(null, i9, false), l8c.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(l8c.v0(r52, l8c.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new eh((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            leVar.addView(bl5Var, mgf.x(-2, -2, 51));
                            hl5 hl5Var = this.I1;
                            hl5Var.I0();
                            this.Q1.X = false;
                            this.L4 = mo5Var;
                            mo5Var.setAboutVisible(true);
                            this.b.invalidate();
                            hl5Var.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (F1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User a2 = pq7.v1(i10).a2(Long.valueOf(F1));
                                m = xz5.m(i11, 0, a2);
                                m2 = xz5.m(i11, 1, a2);
                                j = F1;
                                if (pq7.v1(this.a).b2(j) == null) {
                                    pq7.v1(this.a).s3(0, a2, false);
                                }
                            } else {
                                j = F1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat N0 = pq7.v1(i12).N0(Long.valueOf(-j));
                                m = xz5.m(i13, 0, N0);
                                m2 = xz5.m(i13, 1, N0);
                            }
                            ym5 ym5Var = this.N4;
                            boolean z7 = ym5Var != null && ym5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    yg0 avatarImageView = this.L4.getAvatarImageView();
                                    vj5 vj5Var = this.k1;
                                    vj5Var.setParentAvatarImage(avatarImageView);
                                    vj5Var.setHasActiveVideo(z7);
                                    vj5Var.M(j, true);
                                    vj5Var.setCreateThumbFromParent(true);
                                    vj5Var.H(null, m, m2, true);
                                    ym5 ym5Var2 = this.N4;
                                    if (ym5Var2 != null) {
                                        ym5Var2.h = true;
                                        ym5Var2.j(true);
                                    }
                                    if (fi7.F1(this.t2) == j && this.Z3 != null && (jl5Var = this.a4) != null && (fileLocation = jl5Var.c) != null) {
                                        vj5Var.A(jl5Var.d, xz5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, mgf.c(-2.0f, -2));
                                this.Y3 = true;
                                zj5 zj5Var = this.T3;
                                if (zj5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - cn.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -cn.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(or2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -cn.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / j38.J2));
                                    zj5Var.setBackground(new BitmapDrawable(createBitmap));
                                    zj5Var.setAlpha(0.0f);
                                    zj5Var.setVisibility(0);
                                    zj5Var.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (wl5Var2 != null) {
                                    wl5Var2.invalidate();
                                }
                                o1(z8, mo5Var);
                                dm5 dm5Var = this.O4;
                                if (dm5Var != null) {
                                    dm5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            cl5 cl5Var2 = new cl5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = cl5Var2;
                            cl5Var2.e = true;
                            cl5Var2.c = (short) 220;
                            cl5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            dm5 dm5Var2 = this.O4;
                            if (dm5Var2 != null) {
                                boolean z9 = t5;
                                tj5 tj5Var = this.S3;
                                pj5 pj5Var = this.d4;
                                if (z9) {
                                    x = cn.M(32.0f) + (((int) (tj5Var.getX() + (pj5Var.getX() + dm5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (tj5Var.getY() + (pj5Var.getY() + this.O4.getY()))) - cn.M(6.0f);
                                } else {
                                    int x2 = ((int) (tj5Var.getX() + (pj5Var.getX() + dm5Var2.getX()))) - cn.M(14.0f);
                                    y = (int) ((tj5Var.getY() + (pj5Var.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((hl5Var.getX() + hl5Var.getMeasuredWidth()) + cn.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = mo5Var.getY() + hl5Var.getY();
                                    measuredHeight = mo5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + hl5Var.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) hl5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(hl5Var, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, up.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof dm5) {
                    dm5 dm5Var3 = (dm5) view;
                    if (dm5Var3.getParticipant() != this.S2.z.a) {
                        mo5Var = new mo5(dm5Var3.getContext());
                        mo5Var.e(this.m1, dm5Var3.getParticipant(), this.S2, fi7.F1(this.t2), null, false);
                        pn pnVar2 = mo5Var.s;
                        if (pnVar2 != null) {
                            pnVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = dm5Var3;
                        ym5 renderer = dm5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(mo5Var, mgf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    mo5Var = (mo5) view;
                    this.P4 = true;
                }
                if (mo5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            xs5 xs5Var = new xs5(8, null, getContext(), true);
            this.e2 = xs5Var;
            xs5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, mgf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = hh2.W(this.R2);
            xs5 xs5Var2 = this.e2;
            if (W) {
                xs5Var2.setText(xo6.M0(2131742907, null));
            } else {
                xs5Var2.setText(xo6.M0(2131742789, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cn.m);
        this.e2.c(view);
    }

    public final void y1() {
        fh2 fh2Var = this.S2;
        if (fh2Var == null || fh2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        fh2 fh2Var2 = this.S2;
        togglegroupcallsettings.call = fh2Var2.h(fh2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        pv3 pv3Var = Utilities.d;
        Objects.requireNonNull(pv3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new dj2(pv3Var, (byte) 0), new ui5(this, (byte) 1));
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
        hl5 hl5Var;
        tl5 tl5Var;
        tj5 tj5Var;
        hl5 hl5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        hl5 hl5Var3;
        tj5 tj5Var2;
        boolean z3;
        pj5 pj5Var;
        ?? r0;
        ?? r8;
        fh2 fh2Var;
        boolean z4;
        gh2 gh2Var;
        gh2 gh2Var2;
        vp9 J;
        lo4 lo4Var;
        yl5 yl5Var = this;
        tl5 tl5Var2 = yl5Var.H1;
        tj5 tj5Var3 = yl5Var.S3;
        if (tj5Var3 == null || (hl5Var = yl5Var.I1) == null || yl5Var.S2 == null || yl5Var.k2) {
            return;
        }
        if (tj5Var3.b) {
            tj5Var3.setVisibleParticipant(true);
        }
        long F1 = fi7.F1(yl5Var.S2.J);
        if (F1 != fi7.F1(yl5Var.t2) && yl5Var.S2.d.f(F1) != null) {
            yl5Var.t2 = yl5Var.S2.J;
        }
        int childCount = hl5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = hl5Var.getChildAt(i8);
            vp9 J2 = hl5Var.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = yl5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(yl5Var.S2.f);
        } else if (tj5Var3.b) {
            arrayList3.addAll(yl5Var.S2.f);
            gh2 gh2Var3 = tj5Var3.e;
            if (gh2Var3 != null) {
                arrayList3.remove(gh2Var3);
            }
        }
        if (hl5Var.getItemAnimator() != null && !z) {
            hl5Var.setItemAnimator(null);
        } else if (hl5Var.getItemAnimator() == null && z) {
            hl5Var.setItemAnimator(yl5Var.P1);
        }
        try {
            lo4Var = new lo4((Object) tl5Var2, (byte) 9);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    tl5Var = tl5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                tl5Var = tl5Var2;
                hl5Var2 = hl5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                tj5Var = tj5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            tl5Var = tl5Var2;
            tj5Var = tj5Var3;
            hl5Var2 = hl5Var;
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
                        tj5Var = tj5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        tj5Var = tj5Var3;
                    }
                    try {
                        hl5Var2 = hl5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        yl5Var = this;
                                        tl5Var = tl5Var2;
                                        try {
                                            yl5Var.t1(tl5Var2.O, tl5Var2.x, tl5Var2.d, tl5Var2.e, tl5Var2.f, tl5Var2.h, tl5Var2.n, tl5Var2.r, tl5Var2.s, tl5Var2.w, tl5Var2.K, tl5Var2.L, tl5Var2.M, tl5Var2.N, tl5Var2.y, tl5Var2.H);
                                            tl5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            v28.a(yl5Var.k5, true).b(lo4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            tk4.g(e, z2);
                                            tl5Var.f();
                                            ArrayList arrayList4 = yl5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = yl5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(yl5Var.S2.g);
                                            ArrayList arrayList6 = yl5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = yl5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(yl5Var.S2.j);
                                            ArrayList arrayList8 = yl5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(yl5Var.S2.m);
                                            ArrayList arrayList9 = yl5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(yl5Var.S2.l);
                                            tl5 tl5Var3 = tl5Var;
                                            yl5Var.B2 = tl5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                hl5Var3 = hl5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                hl5Var2 = hl5Var3;
                                            }
                                            boolean c = tj5Var.c();
                                            tj5Var2 = tj5Var;
                                            if (tj5Var2.b) {
                                            }
                                            z3 = false;
                                            em5 em5Var = yl5Var.g4;
                                            pj5Var = yl5Var.d4;
                                            em5Var.G(pj5Var, z2);
                                            if (pj5Var.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (hl5Var3.getVisibility() == 0) {
                                            }
                                            r0 = yl5Var.R3;
                                            r0.clear();
                                            r0.addAll(yl5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            fh2Var = yl5Var.S2;
                                            if (fh2Var != null) {
                                            }
                                            fh2 fh2Var2 = yl5Var.S2;
                                            if (fh2Var2 != null) {
                                            }
                                            yl5Var.q5.a(z4, z);
                                            if (z4 == yl5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        yl5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        tl5Var = tl5Var2;
                                        tk4.g(e, z2);
                                        tl5Var.f();
                                        ArrayList arrayList42 = yl5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = yl5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(yl5Var.S2.g);
                                        ArrayList arrayList62 = yl5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = yl5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(yl5Var.S2.j);
                                        ArrayList arrayList82 = yl5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(yl5Var.S2.m);
                                        ArrayList arrayList92 = yl5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(yl5Var.S2.l);
                                        tl5 tl5Var32 = tl5Var;
                                        yl5Var.B2 = tl5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            hl5Var3 = hl5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            hl5Var2 = hl5Var3;
                                        }
                                        boolean c2 = tj5Var.c();
                                        tj5Var2 = tj5Var;
                                        if (tj5Var2.b) {
                                        }
                                        z3 = false;
                                        em5 em5Var2 = yl5Var.g4;
                                        pj5Var = yl5Var.d4;
                                        em5Var2.G(pj5Var, z2);
                                        if (pj5Var.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (hl5Var3.getVisibility() == 0) {
                                        }
                                        r0 = yl5Var.R3;
                                        r0.clear();
                                        r0.addAll(yl5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        fh2Var = yl5Var.S2;
                                        if (fh2Var != null) {
                                        }
                                        fh2 fh2Var22 = yl5Var.S2;
                                        if (fh2Var22 != null) {
                                        }
                                        yl5Var.q5.a(z4, z);
                                        if (z4 == yl5Var.x4) {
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
                            tl5Var = tl5Var2;
                            tk4.g(e, z2);
                            tl5Var.f();
                            ArrayList arrayList422 = yl5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = yl5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(yl5Var.S2.g);
                            ArrayList arrayList622 = yl5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = yl5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(yl5Var.S2.j);
                            ArrayList arrayList822 = yl5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(yl5Var.S2.m);
                            ArrayList arrayList922 = yl5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(yl5Var.S2.l);
                            tl5 tl5Var322 = tl5Var;
                            yl5Var.B2 = tl5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                hl5Var3 = hl5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                hl5Var2 = hl5Var3;
                            }
                            boolean c22 = tj5Var.c();
                            tj5Var2 = tj5Var;
                            if (tj5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                em5 em5Var22 = yl5Var.g4;
                                pj5Var = yl5Var.d4;
                                em5Var22.G(pj5Var, z2);
                                if (pj5Var.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (hl5Var3.getVisibility() == 0) {
                                }
                                r0 = yl5Var.R3;
                                r0.clear();
                                r0.addAll(yl5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                fh2Var = yl5Var.S2;
                                if (fh2Var != null) {
                                }
                                fh2 fh2Var222 = yl5Var.S2;
                                if (fh2Var222 != null) {
                                }
                                yl5Var.q5.a(z4, z);
                                if (z4 == yl5Var.x4) {
                                }
                            }
                            z3 = false;
                            em5 em5Var222 = yl5Var.g4;
                            pj5Var = yl5Var.d4;
                            em5Var222.G(pj5Var, z2);
                            if (pj5Var.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (hl5Var3.getVisibility() == 0) {
                            }
                            r0 = yl5Var.R3;
                            r0.clear();
                            r0.addAll(yl5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            fh2Var = yl5Var.S2;
                            if (fh2Var != null) {
                            }
                            fh2 fh2Var2222 = yl5Var.S2;
                            if (fh2Var2222 != null) {
                            }
                            yl5Var.q5.a(z4, z);
                            if (z4 == yl5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        hl5Var2 = hl5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        tl5Var = tl5Var2;
                        tk4.g(e, z2);
                        tl5Var.f();
                        ArrayList arrayList4222 = yl5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = yl5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(yl5Var.S2.g);
                        ArrayList arrayList6222 = yl5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = yl5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(yl5Var.S2.j);
                        ArrayList arrayList8222 = yl5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(yl5Var.S2.m);
                        ArrayList arrayList9222 = yl5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(yl5Var.S2.l);
                        tl5 tl5Var3222 = tl5Var;
                        yl5Var.B2 = tl5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            hl5Var3 = hl5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            hl5Var2 = hl5Var3;
                        }
                        boolean c222 = tj5Var.c();
                        tj5Var2 = tj5Var;
                        if (tj5Var2.b) {
                        }
                        z3 = false;
                        em5 em5Var2222 = yl5Var.g4;
                        pj5Var = yl5Var.d4;
                        em5Var2222.G(pj5Var, z2);
                        if (pj5Var.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (hl5Var3.getVisibility() == 0) {
                        }
                        r0 = yl5Var.R3;
                        r0.clear();
                        r0.addAll(yl5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        fh2Var = yl5Var.S2;
                        if (fh2Var != null) {
                        }
                        fh2 fh2Var22222 = yl5Var.S2;
                        if (fh2Var22222 != null) {
                        }
                        yl5Var.q5.a(z4, z);
                        if (z4 == yl5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    tj5Var = tj5Var3;
                    hl5Var2 = hl5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                tl5Var = tl5Var2;
                arrayList = arrayList3;
                i2 = i7;
                tj5Var = tj5Var3;
                hl5Var2 = hl5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            tl5Var = tl5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            tj5Var = tj5Var3;
            hl5Var2 = hl5Var;
            tk4.g(e, z2);
            tl5Var.f();
            ArrayList arrayList42222 = yl5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = yl5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(yl5Var.S2.g);
            ArrayList arrayList62222 = yl5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = yl5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(yl5Var.S2.j);
            ArrayList arrayList82222 = yl5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(yl5Var.S2.m);
            ArrayList arrayList92222 = yl5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(yl5Var.S2.l);
            tl5 tl5Var32222 = tl5Var;
            yl5Var.B2 = tl5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                hl5Var3 = hl5Var2;
                if (i5 < i4) {
                }
                i5++;
                hl5Var2 = hl5Var3;
            }
            boolean c2222 = tj5Var.c();
            tj5Var2 = tj5Var;
            if (tj5Var2.b) {
            }
            z3 = false;
            em5 em5Var22222 = yl5Var.g4;
            pj5Var = yl5Var.d4;
            em5Var22222.G(pj5Var, z2);
            if (pj5Var.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (hl5Var3.getVisibility() == 0) {
            }
            r0 = yl5Var.R3;
            r0.clear();
            r0.addAll(yl5Var.Q3);
            while (r8 < r0.size()) {
            }
            fh2Var = yl5Var.S2;
            if (fh2Var != null) {
            }
            fh2 fh2Var222222 = yl5Var.S2;
            if (fh2Var222222 != null) {
            }
            yl5Var.q5.a(z4, z);
            if (z4 == yl5Var.x4) {
            }
        }
        ArrayList arrayList422222 = yl5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            yl5Var.Q1.g1(i2, view.getTop() - hl5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = yl5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(yl5Var.S2.g);
        ArrayList arrayList622222 = yl5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = yl5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(yl5Var.S2.j);
        ArrayList arrayList822222 = yl5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(yl5Var.S2.m);
        ArrayList arrayList922222 = yl5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(yl5Var.S2.l);
        tl5 tl5Var322222 = tl5Var;
        yl5Var.B2 = tl5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            hl5Var3 = hl5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = hl5Var3.getChildAt(i5);
            if (((childAt2 instanceof mo5) || (childAt2 instanceof gm5)) && (J = hl5Var3.J(childAt2)) != null) {
                if (childAt2 instanceof mo5) {
                    ((mo5) childAt2).setDrawDivider(J.b() != tl5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((gm5) childAt2).setDrawDivider(J.b() != tl5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            hl5Var2 = hl5Var3;
        }
        boolean c22222 = tj5Var.c();
        tj5Var2 = tj5Var;
        if (tj5Var2.b && (gh2Var2 = tj5Var2.e) != null && !fh2.E(gh2Var2.a, gh2Var2.b, yl5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                yl5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                yl5Var.R0((gh2) arrayList2.get(0));
            }
            em5 em5Var222222 = yl5Var.g4;
            pj5Var = yl5Var.d4;
            em5Var222222.G(pj5Var, z2);
            if (pj5Var.getVisibility() == 0) {
                cn.Z3(pj5Var);
            }
            if (u5) {
                yl5Var.f4.I(yl5Var.e4, z2);
            }
            if (hl5Var3.getVisibility() == 0) {
                cn.Z3(hl5Var3);
            }
            r0 = yl5Var.R3;
            r0.clear();
            r0.addAll(yl5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((ym5) r0.get(r8)).j(z2);
            }
            fh2Var = yl5Var.S2;
            if (fh2Var != null && tj5Var2.b && (gh2Var = tj5Var2.e) != null) {
                fh2Var.d.f(fi7.F1(gh2Var.a.peer));
            }
            fh2 fh2Var2222222 = yl5Var.S2;
            z4 = (fh2Var2222222 != null || fh2Var2222222.f.isEmpty()) ? z3 : z2;
            yl5Var.q5.a(z4, z);
            if (z4 == yl5Var.x4) {
                yl5Var.x4 = z4;
                if (u5) {
                    yl5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        em5 em5Var2222222 = yl5Var.g4;
        pj5Var = yl5Var.d4;
        em5Var2222222.G(pj5Var, z2);
        if (pj5Var.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (hl5Var3.getVisibility() == 0) {
        }
        r0 = yl5Var.R3;
        r0.clear();
        r0.addAll(yl5Var.Q3);
        while (r8 < r0.size()) {
        }
        fh2Var = yl5Var.S2;
        if (fh2Var != null) {
            fh2Var.d.f(fi7.F1(gh2Var.a.peer));
        }
        fh2 fh2Var22222222 = yl5Var.S2;
        if (fh2Var22222222 != null) {
        }
        yl5Var.q5.a(z4, z);
        if (z4 == yl5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        fh2 fh2Var = this.S2;
        u9d u9dVar = this.t1;
        u9d u9dVar2 = this.p1;
        u9d u9dVar3 = this.r1;
        u9d u9dVar4 = this.o1;
        u9d u9dVar5 = this.q1;
        u9d u9dVar6 = this.s1;
        u9d u9dVar7 = this.u1;
        gj5 gj5Var = this.n1;
        boolean z7 = false;
        if (fh2Var == null || fh2Var.k()) {
            gj5Var.c(u9dVar7, this.N2 > 0.1f, z);
            gj5Var.c(u9dVar6, this.N2 > 0.1f, z);
            gj5Var.c(u9dVar3, this.N2 > 0.1f, z);
            gj5Var.c(u9dVar5, false, z);
            gj5Var.c(u9dVar4, false, z);
            gj5Var.c(u9dVar2, false, z);
            gj5Var.c(u9dVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            TLRPC.GroupCall groupCall = this.S2.b;
            z2 = groupCall != null && groupCall.messages_enabled;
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
        gj5Var.c(u9dVar7, true, z);
        gj5Var.c(u9dVar6, true, z);
        gj5Var.c(u9dVar5, z4, z);
        gj5Var.c(u9dVar4, z7, z);
        gj5Var.c(u9dVar3, z3, z);
        gj5Var.c(u9dVar2, z5, z);
        gj5Var.c(u9dVar, z2, z);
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

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
