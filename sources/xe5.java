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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xe5 extends vy0 implements nu7, VoIPService.StateListener, za4 {
    public static xe5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final ee5 A1;
    public final z99 A2;
    public float A3;
    public boolean A4;
    public final io B1;
    public boolean B2;
    public we5 B3;
    public boolean B4;
    public final mc5 C1;
    public final ql0 C2;
    public we5 C3;
    public RenderNode C4;
    public final rd5 D1;
    public final ql0 D2;
    public long D3;
    public float D4;
    public final se5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final ge5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final md5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final hd5 H4;
    public final kd5 I1;
    public final Matrix I2;
    public int I3;
    public mh5 I4;
    public final kua J1;
    public final Paint J2;
    public float J3;
    public ef5 J4;
    public final fe5 K1;
    public float K2;
    public int K3;
    public yf5 K4;
    public final kua L1;
    public float L2;
    public boolean L3;
    public cf5 L4;
    public final ne5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final ch4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public te2 P2;
    public final tc5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final zc5 Q3;
    public be5 Q4;
    public final rf5 R1;
    public final String R2;
    public final nd5 R3;
    public int R4;
    public final int S1;
    public final te5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final kc5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final nc5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public lt5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ie5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final t7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final t7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final c8 a3;
    public final pc5 a4;
    public int a5;
    public yl5 b2;
    public final c8 b3;
    public final ye9 b4;
    public int b5;
    public yl5 c2;
    public final c8 c3;
    public final fh5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final df5 d4;
    public int d5;
    public le5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final ne6 f3;
    public final pf1 f4;
    public int f5;
    public yd5 g2;
    public final pe6 g3;
    public boolean g4;
    public int g5;
    public final vc5 h1;
    public boolean h2;
    public final me6 h3;
    public final ArrayList h4;
    public final ce5 h5;
    public final ac5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final lb5 j4;
    public Integer j5;
    public final gc5 k1;
    public boolean k2;
    public final c8 k3;
    public final lc5 k4;
    public final on0 k5;
    public final suc l1;
    public final RectF l2;
    public final c8 l3;
    public final po3 l4;
    public final on0 l5;
    public final suc m1;
    public boolean m2;
    public final c8 m3;
    public final lb5 m4;
    public final ab4 m5;
    public final suc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final on0 n5;
    public final suc o1;
    public float o2;
    public final c8 o3;
    public final xc5 o4;
    public final suc p1;
    public pd5 p2;
    public final c8 p3;
    public final uc5 p4;
    public final suc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final suc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final hc5 s1;
    public final Paint s2;
    public final tbd s3;
    public final z99 s4;
    public final Paint t1;
    public final ArrayList t2;
    public lb5 t3;
    public byte t4;
    public final gd5 u1;
    public final ArrayList u2;
    public ej5 u3;
    public boolean u4;
    public final fd5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final dd5 w1;
    public final ArrayList w2;
    public boolean w3;
    public final View w4;
    public final ImageView x1;
    public final ArrayList x2;
    public final Paint x3;
    public GradientDrawable x4;
    public final ImageView y1;
    public int y2;
    public final Paint y3;
    public final int[] y4;
    public ec9 z1;
    public final z99 z2;
    public final we5[] z3;
    public final qc5 z4;

    public xe5(final LaunchActivity launchActivity, k5 k5Var, te2 te2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((ewb) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.t1 = new Paint(1);
        this.Y1 = new UndoView[2];
        this.f2 = new ArrayList();
        this.l2 = new RectF();
        this.s2 = new Paint(1);
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.s3 = new tbd(new lb5(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new we5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new pf1();
        this.h4 = new ArrayList();
        this.j4 = new lb5(this, b);
        this.k4 = new lc5(this);
        this.l4 = new po3((byte) 13);
        this.m4 = new lb5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ce5(this);
        r63 r63Var = r63.f;
        this.k5 = new on0(2, this, r63Var, 350L);
        this.l5 = new on0(3, this, r63Var, 220L, true);
        this.m5 = new ab4(4, this, r63Var, 350L);
        final xe5 xe5Var = this;
        xe5Var.n5 = new on0(5, this, r63Var, 350L);
        am.T(xe5Var.getWindow());
        xe5Var.Q0 = true;
        xe5Var.j1 = k5Var;
        xe5Var.P2 = te2Var;
        xe5Var.N2 = inputPeer;
        xe5Var.O2 = chat;
        xe5Var.R2 = str;
        xe5Var.a = k5Var.a;
        xe5Var.Q2 = z;
        xe5Var.H0 = new d83();
        xe5Var.O0 = true;
        xe5Var.P0 = true;
        xe5Var.S1 = li7.s1(xe5Var.a).n4.F.f();
        xe5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        xe5Var.x0 = new wc5(xe5Var);
        xe5Var.r = true;
        xe5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            xe5Var.getWindow().setNavigationBarColor(-16777216);
        }
        xe5Var.s = true;
        xe5Var.E0 = -1;
        xe5Var.H4 = new hd5(xe5Var);
        xe5Var.setOnDismissListener(new rb5(xe5Var, b));
        xe5Var.o0 = (byte) 75;
        se5 se5Var = new se5(xe5Var, launchActivity);
        xe5Var.E1 = se5Var;
        fj2 fj2Var = new fj2(true);
        int i2 = jwb.fh;
        fj2Var.b(jwb.v0(i2));
        fj2Var.d();
        rd5 rd5Var = new rd5(xe5Var, launchActivity, fj2Var);
        xe5Var.D1 = rd5Var;
        rd5Var.setSubtitle("");
        rd5Var.getSubtitleTextView().setVisibility(0);
        rd5Var.v();
        rd5Var.getAdditionalSubtitleTextView().setPadding(am.M(24.0f), 0, 0, 0);
        am.T3(1.0f, rd5Var.getAdditionalSubtitleTextView(), xe5Var.i4, false);
        rd5Var.getAdditionalSubtitleTextView().setTextColor(jwb.v0(i2));
        int i3 = jwb.ah;
        hxb.l(rd5Var, 6, i3, null);
        rd5Var.setBackButtonImage(R.drawable.ic_ab_back);
        rd5Var.setOccupyStatusBar(false);
        rd5Var.setAllowOverlayTitle(false);
        int i4 = jwb.Wg;
        hxb.l(rd5Var, 1, i4, null);
        hxb.l(rd5Var, 3, jwb.z8, null);
        hxb.c(rd5Var, i4);
        hxb.l(rd5Var, 6, i3, null);
        rd5Var.setActionBarMenuOnItemClick(new zd5(xe5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            xe5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                xe5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                xe5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                xe5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new mb5(xe5Var, (byte) 2);
        k5Var.c().b(xe5Var, ru7.x2);
        k5Var.c().b(xe5Var, ru7.O0);
        k5Var.c().b(xe5Var, ru7.V);
        k5Var.c().b(xe5Var, ru7.w1);
        k5Var.c().b(xe5Var, ru7.C2);
        k5Var.c().b(xe5Var, ru7.G0);
        k5Var.c().b(xe5Var, ru7.l0);
        k5Var.c().b(xe5Var, 2);
        k5Var.c().b(xe5Var, ru7.A2);
        k5Var.c().b(xe5Var, ru7.z2);
        k5Var.c().b(xe5Var, ru7.V3);
        ru7.e().b(xe5Var, ru7.S4);
        ru7.e().b(xe5Var, ru7.E2);
        xe5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        z99 z99Var = new z99(R.raw.voip_filled, am.M(46.0f), am.M(46.0f), true, null);
        xe5Var.z2 = z99Var;
        xe5Var.A2 = new z99(R.raw.hand_2, am.M(46.0f), am.M(46.0f), true, null);
        ee5 ee5Var = new ee5(xe5Var, launchActivity);
        xe5Var.A1 = ee5Var;
        xe5Var.b = ee5Var;
        ee5Var.setClipToPadding(false);
        xe5Var.b.setFocusable(true);
        xe5Var.b.setFocusableInTouchMode(true);
        xe5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = xe5Var.b;
        int i5 = xe5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        xe5Var.b.setKeepScreenOn(true);
        xe5Var.b.setClipChildren(false);
        xe5Var.O1 = new ImageReceiver(xe5Var.b);
        if (inputPeer != null) {
            kua kuaVar = new kua(launchActivity);
            xe5Var.J1 = kuaVar;
            kuaVar.setGravity(17);
            kuaVar.setTextColor(-1);
            kuaVar.setTypeface(am.o());
            kuaVar.setTextSize(18);
            kuaVar.k(jh6.L0(2131743006));
            xe5Var.b.addView(kuaVar, b1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            fe5 fe5Var = new fe5(xe5Var, launchActivity);
            xe5Var.K1 = fe5Var;
            fe5Var.setGravity(17);
            fe5Var.setTextColor(-1);
            fe5Var.setTypeface(am.o());
            fe5Var.setTextSize(60);
            xe5Var.b.addView(fe5Var, b1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            kua kuaVar2 = new kua(launchActivity);
            xe5Var.L1 = kuaVar2;
            kuaVar2.setGravity(17);
            kuaVar2.setTextColor(-1);
            kuaVar2.setTypeface(am.o());
            kuaVar2.setTextSize(18);
            xe5Var.b.addView(kuaVar2, b1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        ge5 ge5Var = new ge5(xe5Var, launchActivity);
        xe5Var.F1 = ge5Var;
        ge5Var.setClipToPadding(false);
        ge5Var.setClipChildren(false);
        ne5 ne5Var = new ne5(xe5Var);
        xe5Var.M1 = ne5Var;
        ne5Var.o = r63Var;
        ne5Var.d = (short) 350;
        ne5Var.c = (short) 350;
        ne5Var.e = (short) 350;
        ne5Var.C = false;
        ge5Var.setItemAnimator(ne5Var);
        ge5Var.setOnScrollListener(new he5(xe5Var));
        ge5Var.setVerticalScrollBarEnabled(false);
        xe5Var.getContext();
        ch4 ch4Var = new ch4(q5 ? 6 : 2, ge5Var);
        xe5Var.N1 = ch4Var;
        ge5Var.setLayoutManager(ch4Var);
        ac5 ac5Var = new ac5(xe5Var);
        xe5Var.i1 = ac5Var;
        ch4Var.O = ac5Var;
        ge5Var.i(new bc5(xe5Var));
        ch4Var.W = false;
        xe5Var.b.addView(ge5Var, b1f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        ge5Var.setAdapter(se5Var);
        ge5Var.setTopBottomSelectorRadius(13);
        hxb.I(jwb.Tg, ge5Var);
        ge5Var.setOnItemClickListener(new jw2((Object) xe5Var, (Object) launchActivity, (Object) te2Var, (byte) 13));
        ge5Var.setOnItemLongClickListener(new mb5(xe5Var, (byte) 3));
        ye9 ye9Var = new ye9(launchActivity);
        xe5Var.b4 = ye9Var;
        xe5Var.b.addView(ye9Var, b1f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        fh5 fh5Var = new fh5(te2Var, xe5Var.a, xe5Var);
        xe5Var.c4 = fh5Var;
        ye9Var.setAdapter(fh5Var);
        gb5 gb5Var = new gb5(6, false);
        ye9Var.setLayoutManager(gb5Var);
        gb5Var.O = new dc5(xe5Var);
        final byte b2 = 1;
        ye9Var.setOnItemClickListener(new me9(xe5Var) { // from class: kb5
            public final /* synthetic */ xe5 b;

            {
                this.b = xe5Var;
            }

            @Override // me9
            public final void d(int i6, View view) {
                byte b3 = b2;
                xe5 xe5Var2 = this.b;
                switch (b3) {
                    case 0:
                        cf5 cf5Var = (cf5) view;
                        if (cf5Var.getVideoParticipant() != null) {
                            xe5Var2.Q0(cf5Var.getVideoParticipant());
                            break;
                        } else {
                            xe5Var2.Q0(new ue2(cf5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ef5 ef5Var = (ef5) view;
                        if (ef5Var.getParticipant() != null) {
                            xe5Var2.Q0(ef5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        he3 he3Var = new he3();
        he3Var.C = false;
        he3Var.o = r63Var;
        he3Var.d = (short) 350;
        he3Var.c = (short) 350;
        he3Var.e = (short) 350;
        ye9Var.setItemAnimator(new ec5(xe5Var));
        ye9Var.setOnScrollListener(new fc5(xe5Var));
        fh5Var.H(ye9Var, false, false);
        ye9Var.setVisibility(8);
        gc5 gc5Var = new gc5(xe5Var, launchActivity);
        xe5Var.k1 = gc5Var;
        int v0 = jwb.v0(jwb.yh);
        int red = Color.red(v0);
        int green = Color.green(v0);
        int blue = Color.blue(v0);
        xe5Var.I2 = new Matrix();
        xe5Var.H2 = new RadialGradient(0.0f, 0.0f, am.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        xe5Var.J2 = paint;
        paint.setShader(xe5Var.H2);
        ql0 ql0Var = new ql0(9);
        xe5Var.C2 = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        xe5Var.D2 = ql0Var2;
        ql0Var.a = am.M(62.0f) * 0.45454547f;
        ql0Var.b = am.M(72.0f) * 0.45454547f;
        ql0Var.b();
        ql0Var2.a = am.M(65.0f) * 0.45454547f;
        ql0Var2.b = am.M(75.0f) * 0.45454547f;
        ql0Var2.b();
        int i6 = jwb.xh;
        ql0Var.d.setColor(vo2.o(jwb.v0(i6), 38));
        ql0Var2.d.setColor(vo2.o(jwb.v0(i6), 76));
        suc sucVar = new suc(launchActivity, 50.0f);
        xe5Var.o1 = sucVar;
        sucVar.setCheckable(true);
        sucVar.setTextSize(12);
        gc5Var.a(sucVar);
        sucVar.setOnClickListener(new jb5(xe5Var, (byte) 6));
        suc sucVar2 = new suc(launchActivity, 50.0f);
        xe5Var.n1 = sucVar2;
        sucVar2.setCheckable(true);
        sucVar2.setTextSize(12);
        sucVar2.d(false, false);
        sucVar2.setCrossOffset(-am.O(3.5f));
        sucVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, jh6.L0(2131743060), false, false);
        suc sucVar3 = new suc(launchActivity, 50.0f);
        xe5Var.l1 = sucVar3;
        sucVar3.setCheckable(true);
        sucVar3.setTextSize(12);
        sucVar3.d(false, false);
        ca9 ca9Var = new ca9(launchActivity);
        sucVar3.addView(ca9Var, b1f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        z99 z99Var2 = new z99(R.raw.camera_flip, am.M(24.0f), am.M(24.0f), true, null);
        xe5Var.s4 = z99Var2;
        ca9Var.setAnimation(z99Var2);
        sucVar3.setOnClickListener(new jb5(xe5Var, (byte) 9));
        gc5Var.a(sucVar3);
        suc sucVar4 = new suc(launchActivity, 50.0f);
        xe5Var.m1 = sucVar4;
        sucVar4.setCheckable(true);
        sucVar4.setTextSize(12);
        sucVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        xe5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        xe5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        sucVar4.addView(imageView, b1f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        sucVar4.setOnClickListener(new jb5(xe5Var, (byte) 10));
        gc5Var.a(sucVar4);
        gc5Var.a(sucVar2);
        suc sucVar5 = new suc(launchActivity, 50.0f);
        xe5Var.p1 = sucVar5;
        sucVar5.setTextSize(12);
        sucVar5.c(R.drawable.calls_decline, -1, jwb.v0(jwb.sh), 0.3f, false, jh6.L0(2131742935), false, false);
        final byte b3 = 1;
        sucVar5.setOnClickListener(new View.OnClickListener(xe5Var) { // from class: qb5
            public final /* synthetic */ xe5 b;

            {
                this.b = xe5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                xe5 xe5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = xe5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            xe5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, ru7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                xe5Var2.G1(true, false);
                                xe5Var2.F1(false);
                                xe5Var2.P2.B();
                                xe5Var2.y0(true);
                                xe5Var2.k1.requestLayout();
                                break;
                            } else {
                                xe5Var2.Y1[0].d(1, false);
                                if (xe5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    pd5 pd5Var = new pd5(xe5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    xe5Var2.p2 = pd5Var;
                                    pd5Var.setBottomPadding(xe5Var2.b.getPaddingBottom());
                                    xe5Var2.c.addView(xe5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        tc5 tc5Var = xe5Var2.P3;
                        ow3 ow3Var = tc5Var.i0;
                        if (tc5Var.h0) {
                            am.r(ow3Var);
                        }
                        am.g3(ow3Var, 3000L);
                        tc5Var.h0 = true;
                        te2 te2Var2 = xe5Var2.P2;
                        if (te2Var2 != null && !te2Var2.k()) {
                            xe5Var2.z1();
                            xe5.g1(launchActivity3, new lb5(xe5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            xe5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        suc sucVar6 = new suc(launchActivity, 50.0f);
        xe5Var.q1 = sucVar6;
        sucVar6.setCheckable(true);
        sucVar6.b(true, false);
        sucVar6.setTextSize(12);
        sucVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, jh6.L0(2131742865), false, false);
        hc5 hc5Var = new hc5(xe5Var, launchActivity);
        xe5Var.s1 = hc5Var;
        hc5Var.setAnimation(z99Var);
        hc5Var.setScaleType(ImageView.ScaleType.CENTER);
        suc sucVar7 = new suc(launchActivity, 50.0f);
        xe5Var.r1 = sucVar7;
        sucVar7.setDrawBackground(false);
        sucVar7.setTextSize(12);
        sucVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        sucVar7.addView(hc5Var, b1f.e(50, 50, 49));
        gc5Var.a(sucVar7);
        sucVar7.setOnClickListener(new jc5(xe5Var));
        gc5Var.a(sucVar6);
        gc5Var.a(sucVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        xe5Var.T1 = radialProgressView;
        radialProgressView.setSize(am.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(jwb.v0(jwb.Dh));
        rd5Var.setAlpha(0.0f);
        rd5Var.getBackButton().setScaleX(0.9f);
        rd5Var.getBackButton().setScaleY(0.9f);
        rd5Var.getBackButton().setTranslationX(-am.M(14.0f));
        rd5Var.getTitleTextView().setTranslationY(am.M(23.0f));
        rd5Var.getSubtitleTextView().setTranslationY(am.M(20.0f));
        rd5Var.getAdditionalSubtitleTextView().setTranslationY(am.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, jwb.v0(i));
        xe5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(jh6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new mb5(xe5Var, (byte) 5));
        int i7 = jwb.Xg;
        hxb.Q(t7Var, jwb.e0(jwb.v0(i7), 6), null, hxb.M(i7));
        t7Var.setOnClickListener(new jb5(xe5Var, (byte) 11));
        t7Var.O(jwb.v0(i), false);
        t7Var.O(jwb.v0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, jwb.v0(i));
        xe5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(jh6.L0(2131754803));
        hxb.Q(t7Var2, jwb.e0(jwb.v0(i7), 6), null, hxb.M(i7));
        t7Var2.setOnClickListener(new jb5(xe5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, jwb.v0(i));
        xe5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(jh6.L0(2131754803));
        hxb.Q(t7Var3, jwb.e0(jwb.v0(i7), 6), null, hxb.M(i7));
        t7Var3.setOnClickListener(new jb5(xe5Var, b));
        kc5 kc5Var = new kc5(xe5Var, launchActivity, launchActivity);
        xe5Var.T2 = kc5Var;
        mc5 mc5Var = new mc5(launchActivity);
        xe5Var.C1 = mc5Var;
        mc5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        xe5Var.V2 = paint2;
        paint2.setColor(-12761513);
        nc5 nc5Var = new nc5(xe5Var, xe5Var.getContext());
        xe5Var.U2 = nc5Var;
        hxb.X(nc5Var, i, xe5Var.H0);
        nc5Var.setTextSize(1, 11.0f);
        nc5Var.setText(jh6.L0(2131743045));
        nc5Var.setMaxLines(1);
        nc5Var.setGravity(17);
        nc5Var.setTypeface(am.o());
        nc5Var.setPadding(am.M(8.0f), am.M(0.0f), am.M(8.0f), am.M(0.0f));
        if (!xe5Var.d1()) {
            nc5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(xe5Var.getContext());
        xe5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(kc5Var, b1f.l(1.0f, 0, -2));
        linearLayout.addView(nc5Var, b1f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        xe5Var.b.addView(mc5Var, b1f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.b.addView(linearLayout, b1f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        xe5Var.b.addView(rd5Var, b1f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        xe5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, b1f.o(48, 48));
        linearLayout2.addView(t7Var2, b1f.o(48, 48));
        linearLayout2.addView(t7Var, b1f.o(48, 48));
        xe5Var.b.addView(linearLayout2, b1f.e(-2, 48, 53));
        View view = new View(launchActivity);
        xe5Var.V1 = view;
        view.setAlpha(0.0f);
        hxb.h(jwb.V5, null, view);
        xe5Var.b.addView(view, b1f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            xe5Var.Y1[i8] = new oc5(xe5Var, launchActivity);
            xe5Var.Y1[i8].setAdditionalTranslationY(am.M(10.0f));
            xe5Var.Y1[i8].setTranslationZ(am.M(5.0f));
            xe5Var.b.addView(xe5Var.Y1[i8], b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        xe5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(ru7.O3));
        xe5Var.X2.h(l5Var, am.M(48.0f));
        xe5Var.X2.setShowSubmenuByMove(false);
        int i9 = jwb.Tg;
        hxb.Q(l5Var, jwb.Y(jwb.v0(i9), 6, 6), null, hxb.M(i9));
        t7 t7Var4 = xe5Var.X2;
        c8 d = t7Var4.d(1, 0, null, jh6.L0(2131742972), true, true, t7Var4.n0);
        xe5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = xe5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, jh6.L0(2131742925), true, true, t7Var5.n0);
        xe5Var.m3 = d2;
        d2.o(false, true);
        int i10 = jwb.lh;
        d.setCheckColor(i10);
        d.d(jwb.v0(i10), jwb.v0(i10));
        d2.setCheckColor(i10);
        d2.d(jwb.v0(i10), jwb.v0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(jwb.v0(jwb.Wg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(am.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = xe5Var.X2.f(null, jh6.L0(2131742970), 10, true, R.drawable.msg_voice_speaker);
        xe5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = xe5Var.X2.f(null, jh6.L0(2131742853), 11, true, R.drawable.msg_noise_on);
        xe5Var.d3 = f2;
        f2.setItemHeight(56);
        ne6 ne6Var = new ne6(me6.a());
        xe5Var.f3 = ne6Var;
        c8 f3 = xe5Var.X2.f(ne6Var, jh6.L0(2131744888), 14, false, 0);
        xe5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(jh6.L0(me6.a() ? 2131744886 : 2131744887));
        f3.getRightIcon().setBackground(jwb.e0(jwb.v0(i9), 1));
        int i11 = (jh6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = jh6.a0;
        rightIcon.setLayoutParams(b1f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(vo2.f(0.3f, jwb.v0(jwb.Vg), -16777216));
        boolean z3 = jh6.a0;
        FrameLayout.LayoutParams d3 = b1f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = jh6.a0 ? am.M(60.0f) : 0;
                layoutParams.rightMargin = jh6.a0 ? 0 : am.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        xe5Var.e3.getRightIcon().setContentDescription(jh6.L0(2131744859));
        xe5Var.e3.getRightIcon().setOnClickListener(new jb5(xe5Var, (byte) 1));
        TextView b4 = xe5Var.X2.b(vo2.f(0.3f, jwb.v0(jwb.Vg), -16777216));
        xe5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = xe5Var.X2.f(xe5Var.S2, jh6.L0(ve2.W(xe5Var.O2) ? 2131743056 : 2131742955), 6, true, R.drawable.msg_edit);
        xe5Var.b3 = f4;
        c8 f5 = xe5Var.X2.f(xe5Var.S2, jh6.L0(2131742956), 7, false, R.drawable.msg_permissions);
        xe5Var.i3 = f5;
        c8 e = xe5Var.X2.e(3, R.drawable.msg_link, jh6.L0(2131742908));
        xe5Var.a3 = e;
        te5 te5Var = new te5();
        xe5Var.S2 = te5Var;
        c8 e2 = xe5Var.X2.e(9, R.drawable.msg_screencast, jh6.L0(2131743007));
        xe5Var.k3 = e2;
        c8 f6 = xe5Var.X2.f(te5Var, jh6.L0(2131742919), 5, true, 0);
        xe5Var.j3 = f6;
        te5Var.g = f6.getImageView();
        c8 e3 = xe5Var.X2.e(12, R.drawable.menu_stream_comments_24, jh6.L0(2131743055));
        xe5Var.o3 = e3;
        c8 e4 = xe5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, jh6.L0(2131743057));
        xe5Var.p3 = e4;
        c8 e5 = xe5Var.X2.e(4, R.drawable.msg_cancel, jh6.L0(xe5Var.b1() ? 2131742950 : ve2.W(xe5Var.O2) ? 2131743052 : 2131742951));
        xe5Var.n3 = e5;
        xe5Var.X2.setPopupItemsSelectorColor(jwb.v0(jwb.Tg));
        xe5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = jwb.Wg;
        e3.d(jwb.v0(i13), jwb.v0(i13));
        e4.d(jwb.v0(i13), jwb.v0(i13));
        xe5Var.c3.d(jwb.v0(i13), jwb.v0(i13));
        xe5Var.d3.d(jwb.v0(i13), jwb.v0(i13));
        u1(xe5Var.e3, jwb.v0(i13));
        int i14 = jwb.kh;
        e5.d(jwb.v0(i14), jwb.v0(i14));
        e.d(jwb.v0(i13), jwb.v0(i13));
        f4.d(jwb.v0(i13), jwb.v0(i13));
        f5.d(jwb.v0(i13), jwb.v0(i13));
        f6.d(jwb.v0(i13), jwb.v0(i13));
        e2.d(jwb.v0(i13), jwb.v0(i13));
        if (xe5Var.P2 != null) {
            xe5Var.Y0();
        }
        if (xe5Var.b1()) {
            xe5Var.e2 = new le5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            xe5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        xe5Var.I1(false);
        xe5Var.D1.getTitleTextView().setOnClickListener(new jb5(xe5Var, (byte) 2));
        pc5 pc5Var = new pc5(xe5Var, launchActivity);
        xe5Var.a4 = pc5Var;
        qc5 qc5Var = new qc5(xe5Var);
        xe5Var.z4 = qc5Var;
        final byte b5 = 0;
        pc5Var.setClipToPadding(false);
        qc5Var.C = false;
        qc5Var.o = r63.f;
        qc5Var.d = (short) 350;
        qc5Var.c = (short) 350;
        qc5Var.e = (short) 350;
        pc5Var.setItemAnimator(qc5Var);
        pc5Var.setOnScrollListener(new rc5(xe5Var));
        pc5Var.setClipChildren(false);
        pa6 pa6Var = new pa6();
        pa6Var.i1(0);
        pc5Var.setLayoutManager(pa6Var);
        df5 df5Var = new df5(te2Var, xe5Var.a, xe5Var);
        xe5Var.d4 = df5Var;
        pc5Var.setAdapter(df5Var);
        df5Var.F(pc5Var, false);
        pc5Var.setOnItemClickListener(new me9(xe5Var) { // from class: kb5
            public final /* synthetic */ xe5 b;

            {
                this.b = xe5Var;
            }

            @Override // me9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                xe5 xe5Var2 = this.b;
                switch (b32) {
                    case 0:
                        cf5 cf5Var = (cf5) view4;
                        if (cf5Var.getVideoParticipant() != null) {
                            xe5Var2.Q0(cf5Var.getVideoParticipant());
                            break;
                        } else {
                            xe5Var2.Q0(new ue2(cf5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ef5 ef5Var = (ef5) view4;
                        if (ef5Var.getParticipant() != null) {
                            xe5Var2.Q0(ef5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        pc5Var.setOnItemLongClickListener(new mb5(xe5Var, b5));
        pc5Var.setVisibility(8);
        pc5Var.i(new sc5());
        tc5 tc5Var = new tc5(xe5Var, launchActivity, xe5Var.F1, pc5Var, xe5Var.N3, xe5Var.P2, this);
        xe5Var.P3 = tc5Var;
        tc5Var.setClipChildren(false);
        df5Var.E(xe5Var.N3, tc5Var);
        if (xe5Var.b4 != null) {
            xe5Var.c4.G(xe5Var.N3, tc5Var);
        }
        uc5 uc5Var = new uc5(xe5Var, launchActivity);
        xe5Var.p4 = uc5Var;
        vc5 vc5Var = new vc5(xe5Var, launchActivity, xe5Var.D1, xe5Var.F1, uc5Var);
        xe5Var.h1 = vc5Var;
        vc5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        vc5Var.setInvalidateWithParent(true);
        uc5Var.setProfileGalleryView(vc5Var);
        xc5 xc5Var = new xc5(xe5Var, launchActivity);
        xe5Var.o4 = xc5Var;
        xc5Var.setVisibility(8);
        vc5Var.setVisibility(0);
        vc5Var.b(new yc5(xe5Var));
        zc5 zc5Var = new zc5(xe5Var, launchActivity);
        xe5Var.Q3 = zc5Var;
        xe5Var.b.addView(tc5Var);
        tc5Var.addView(pc5Var, b1f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        xe5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        xe5Var.v4 = view4;
        int[] iArr = xe5Var.y4;
        iArr[0] = xe5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, xe5Var.y4);
        xe5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        xe5Var.b.addView(view4, b1f.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        xe5Var.w4 = view5;
        view5.setBackgroundColor(xe5Var.y4[0]);
        xe5Var.b.addView(view5, b1f.e(-1, 0, 83));
        rf5 rf5Var = new rf5(launchActivity);
        xe5Var.R1 = rf5Var;
        rf5Var.setDelegate(new ad5(xe5Var));
        rf5Var.setClickCellDelegate(new bd5(xe5Var));
        te2 te2Var2 = xe5Var.P2;
        if (te2Var2 != null) {
            rf5Var.H0(xe5Var.j1.a, te2Var2.h(false));
        }
        xe5Var.b.addView(rf5Var, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        pe6 pe6Var = new pe6(launchActivity);
        xe5Var.g3 = pe6Var;
        pe6Var.setOnContentHeightChanged(new lb5(xe5Var, (byte) 1));
        xe5Var.b.addView(pe6Var, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.h3 = new me6(new cd5(xe5Var));
        io ioVar = new io(launchActivity, false, true, true);
        xe5Var.B1 = ioVar;
        ioVar.setGravity(17);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTextColor(-1);
        ioVar.b(0.4f, 320L, r63.h);
        ioVar.setTypeface(am.o());
        xe5Var.b.addView(xe5Var.k1);
        dd5 dd5Var = new dd5(xe5Var, launchActivity, xe5Var.A1, LaunchActivity.Q(), xe5Var.H0);
        xe5Var.w1 = dd5Var;
        dd5Var.K = true;
        dd5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xe5Var.S1)});
        dd5Var.getEditText().setLinkTextColor(-11683585);
        dd5Var.setHint(jh6.L0(2131743502));
        dd5Var.getEditText().addTextChangedListener(new ed5(xe5Var));
        dd5Var.v();
        fd5 fd5Var = new fd5(xe5Var, launchActivity);
        xe5Var.v1 = fd5Var;
        xe5Var.b.addView(fd5Var, b1f.c(-1.0f, -1));
        gd5 gd5Var = new gd5(launchActivity);
        xe5Var.u1 = gd5Var;
        gd5Var.addView(dd5Var, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        gd5Var.addView(ioVar, b1f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        ioVar.setTranslationY(-am.M(20.0f));
        xe5Var.b.addView(gd5Var, b1f.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        xe5Var.y1 = imageView2;
        int i15 = jwb.i6;
        hxb.R(imageView2, jwb.f0(xe5Var.Q(i15), 1, -1), null, hxb.M(i15), xe5Var.H0);
        int i16 = jwb.f7;
        ewb ewbVar = xe5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView2, i16, ewbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new jb5(xe5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        xe5Var.x1 = imageView3;
        hxb.R(imageView3, jwb.f0(xe5Var.Q(i15), 1, -1), null, hxb.M(i15), xe5Var.H0);
        hxb.s(imageView3, jwb.v6, xe5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new jb5(xe5Var, (byte) 4));
        gd5Var.addView(imageView2, b1f.e(48, 48, 85));
        gd5Var.addView(imageView3, b1f.e(48, 48, 85));
        xe5Var.b.addView(zc5Var);
        xc5Var.addView(vc5Var, b1f.c(-1.0f, -1));
        xc5Var.addView(uc5Var, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.b.addView(xc5Var, b1f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        xe5Var.y0(false);
        xe5Var.E1.f();
        if (r5) {
            xe5Var.c4.I(xe5Var.b4, false);
        }
        xe5Var.y2 = xe5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            xe5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ve2.T(xe5Var.O2) && (chat2 = xe5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            xe5Var.b.addView(textView, b1f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ox7 ox7Var = new ox7(launchActivity);
            ox7Var.setTextColor(-1);
            ox7Var.setSelectorColor(-9598483);
            ox7Var.setTextOffset(am.M(10.0f));
            ox7Var.setItemCount(5);
            id5 id5Var = new id5(launchActivity);
            id5Var.setItemCount(5);
            id5Var.setTextColor(-1);
            id5Var.setSelectorColor(-9598483);
            id5Var.setTextOffset(-am.M(10.0f));
            jd5 jd5Var = new jd5(launchActivity);
            jd5Var.setItemCount(5);
            jd5Var.setTextColor(-1);
            jd5Var.setSelectorColor(-9598483);
            jd5Var.setTextOffset(-am.M(34.0f));
            kd5 kd5Var = new kd5(launchActivity);
            xe5Var.I1 = kd5Var;
            kd5Var.setLines(1);
            kd5Var.setSingleLine(true);
            kd5Var.setEllipsize(TextUtils.TruncateAt.END);
            kd5Var.setGravity(17);
            kd5Var.setTextColor(-1);
            kd5Var.setTypeface(am.o());
            kd5Var.setTextSize(1, 14.0f);
            xe5Var.b.addView(kd5Var, b1f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            kd5Var.setOnClickListener(new nb5(xe5Var, ox7Var, id5Var, jd5Var, chat, k5Var, inputPeer2, (byte) 0));
            md5 md5Var = new md5(launchActivity2, ox7Var, id5Var, jd5Var);
            xe5Var.G1 = md5Var;
            md5Var.setWeightSum(1.0f);
            md5Var.setOrientation(0);
            xe5Var.b.addView(md5Var, b1f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            md5Var.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
            ox7Var.setMinValue(0);
            ox7Var.setMaxValue(365);
            ox7Var.setWrapSelectorWheel(false);
            ox7Var.setFormatter(new yn0(currentTimeMillis, calendar, i17, (byte) 1));
            lu luVar = new lu((Object) this, (Object) ox7Var, (Object) id5Var, (Object) jd5Var, (byte) 12);
            ox7Var.setOnValueChangedListener(luVar);
            id5Var.setMinValue(0);
            id5Var.setMaxValue(23);
            md5Var.addView(id5Var, b1f.l(0.2f, 0, ru7.s4));
            id5Var.setFormatter(new pb5((byte) 0));
            id5Var.setOnValueChangedListener(luVar);
            jd5Var.setMinValue(0);
            jd5Var.setMaxValue(59);
            jd5Var.setValue(0);
            jd5Var.setFormatter(new pb5((byte) 1));
            md5Var.addView(jd5Var, b1f.l(0.3f, 0, ru7.s4));
            jd5Var.setOnValueChangedListener(luVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ox7Var.setValue(i18 != i19 ? 1 : 0);
            jd5Var.setValue(i20);
            id5Var.setValue(i21);
            xe5Var = this;
            ck.g(kd5Var, textView, 0L, 604800L, 2, ox7Var, id5Var, jd5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        nd5 nd5Var = new nd5(xe5Var, (ViewGroup) xe5Var.getWindow().getDecorView(), xe5Var.b);
        xe5Var.R3 = nd5Var;
        nd5Var.E = new od5(xe5Var);
        vc5Var.setPinchToZoomHelper(nd5Var);
        final byte b6 = 0;
        xe5Var.n1.setOnClickListener(new View.OnClickListener(xe5Var) { // from class: qb5
            public final /* synthetic */ xe5 b;

            {
                this.b = xe5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                xe5 xe5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = xe5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            xe5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, ru7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                xe5Var2.G1(true, false);
                                xe5Var2.F1(false);
                                xe5Var2.P2.B();
                                xe5Var2.y0(true);
                                xe5Var2.k1.requestLayout();
                                break;
                            } else {
                                xe5Var2.Y1[0].d(1, false);
                                if (xe5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    pd5 pd5Var = new pd5(xe5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    xe5Var2.p2 = pd5Var;
                                    pd5Var.setBottomPadding(xe5Var2.b.getPaddingBottom());
                                    xe5Var2.c.addView(xe5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        tc5 tc5Var2 = xe5Var2.P3;
                        ow3 ow3Var = tc5Var2.i0;
                        if (tc5Var2.h0) {
                            am.r(ow3Var);
                        }
                        am.g3(ow3Var, 3000L);
                        tc5Var2.h0 = true;
                        te2 te2Var22 = xe5Var2.P2;
                        if (te2Var22 != null && !te2Var22.k()) {
                            xe5Var2.z1();
                            xe5.g1(launchActivity3, new lb5(xe5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            xe5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        xe5Var.E1(false);
        xe5Var.z1();
        xe5Var.F1(false);
        xe5Var.G1(false, false);
        xe5Var.p1(0.0f);
        xe5Var.H1();
        xe5Var.b.addView(new FrameLayout(launchActivity2), b1f.e(-1, ru7.d3, 87));
        xe5Var.q1.setOnClickListener(new jb5(xe5Var, (byte) 5));
        xe5Var.E0();
        n7f.a(xe5Var.n1);
        n7f.a(xe5Var.o1);
        n7f.a(xe5Var.l1);
        n7f.a(xe5Var.m1);
        n7f.a(xe5Var.r1);
        n7f.a(xe5Var.p1);
        n7f.a(xe5Var.q1);
        ViewGroup viewGroup2 = xe5Var.b;
        mb5 mb5Var = new mb5(xe5Var, (byte) 1);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(viewGroup2, mb5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        xe5 xe5Var;
        TLRPC.GroupCall groupCall;
        te2 te2Var;
        if (o5 == null && uy9.Q0 == null) {
            if (inputPeer != null) {
                te2 g1 = li7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                xe5 xe5Var2 = new xe5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = xe5Var2;
                xe5Var = xe5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (te2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = te2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !te2Var.k()) {
                    if (uy9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    uy9 uy9Var = new uy9(launchActivity, k5Var, te2Var, li7.s1(k5Var.a).M0(Long.valueOf(te2Var.c)));
                    uy9.Q0 = uy9Var;
                    uy9Var.show();
                    return;
                }
                TLRPC.Chat M0 = li7.s1(k5Var.a).M0(Long.valueOf(te2Var.c));
                te2Var.b(true);
                xe5Var = new xe5(launchActivity, k5Var, te2Var, M0, null, z, str);
                o5 = xe5Var;
                launchActivity2 = launchActivity;
            }
            xe5Var.X1 = launchActivity2;
            am.f3(new po3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return jh6.M0(2131743070, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? jh6.M0(2131743071, null) : jh6.M0(2131743072, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? jh6.M0(2131743074, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? jh6.M0(2131743069, null) : jh6.a0(null, null, 2131743068, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? jh6.M0(2131743066, null) : jh6.M0(2131743067, null) : jh6.M0(2131743065, null);
    }

    public static String W0() {
        return uz3.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            te2 te2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !ve2.w(14, chat)) {
                l1(te2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ce ceVar = alertDialog$Builder.a;
            if (isConference) {
                ceVar.S = jh6.M0(2131743039, null);
                ceVar.U = jh6.M0(2131743040, null);
            } else if (ve2.W(chat)) {
                ceVar.S = jh6.M0(2131743042, null);
                ceVar.U = jh6.M0(2131743043, null);
            } else {
                ceVar.S = jh6.M0(2131742932, null);
                ceVar.U = jh6.M0(2131742933, null);
            }
            sharedInstance.getAccount();
            ri2[] ri2VarArr = new ri2[1];
            LinearLayout j = gp9.j(context, 1);
            if (!sharedInstance.isConference() || (te2Var != null && (groupCall = te2Var.b) != null && groupCall.creator)) {
                ri2 ri2Var = new ri2(context, 1);
                ri2VarArr[0] = ri2Var;
                ri2Var.setBackground(jwb.M0(false));
                if (z) {
                    ri2VarArr[0].setTextColor(jwb.x0(null, jwb.j5, false));
                } else {
                    ri2VarArr[0].setTextColor(jwb.x0(null, jwb.Wg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ri2VarArr[0].getCheckBoxView();
                    int i = jwb.gh;
                    int i2 = jwb.eh;
                    int i3 = jwb.ch;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                ri2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ri2VarArr[0].e(jh6.M0(2131743041, null), "", false, false, false);
                } else if (ve2.W(chat)) {
                    ri2VarArr[0].e(jh6.M0(2131743044, null), "", false, false, false);
                } else {
                    ri2VarArr[0].e(jh6.M0(2131742934, null), "", false, false, false);
                }
                ri2VarArr[0].setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                j.addView(ri2VarArr[0], b1f.o(-1, -2));
                ri2VarArr[0].setOnClickListener(new cf(ri2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            ceVar.J = jwb.eh;
            alertDialog$Builder.j(jh6.M0(2131742935, null), new hp1((Object) te2Var, (Object) ri2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            if (z) {
                ceVar.N0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    ceVar.getWindow().setType(2038);
                } else {
                    ceVar.getWindow().setType(2003);
                }
                ceVar.getWindow().clearFlags(2);
            }
            if (!z) {
                ceVar.k(jwb.x0(null, jwb.jh, false));
            }
            ceVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.kh, null);
            }
            ceVar.p(jwb.x0(null, jwb.Wg, false));
        }
    }

    public static void l1(te2 te2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (te2Var != null) {
            ArrayList arrayList = te2Var.f;
            ArrayList arrayList2 = te2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(j);
            if (groupCallParticipant != null) {
                te2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                te2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (ca7.C1(((ue2) arrayList.get(i)).a.peer) == ca7.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = te2Var.b;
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
        ru7.e().k(ru7.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final int A0() {
        ge5 ge5Var = this.F1;
        int childCount = ge5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ge5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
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
    public final void A1() {
        Integer num;
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ge5 ge5Var = this.F1;
        int childCount = ge5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(ge5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : ge5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - am.M(14.0f)));
        float M = f + am.M(14.0f) + a.getCurrentActionBarHeight();
        rd5 rd5Var = this.D1;
        Object tag = rd5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                rd5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(rd5Var.getTag() != null);
                ViewPropertyAnimator duration = rd5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -am.M(14.0f)).setDuration(300L);
                r63 r63Var = r63.f;
                duration.setInterpolator(r63Var).start();
                rd5Var.getTitleTextView().animate().translationY(!z ? 0.0f : am.M(23.0f)).setDuration(300L).setInterpolator(r63Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                kua subtitleTextView = rd5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<kua, Float>) property, rd5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : am.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(r63Var);
                this.F4.addListener(new ri4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rd5Var.getAdditionalSubtitleTextView(), (Property<kua, Float>) property, !z ? 0.0f : am.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(r63Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(rd5Var, (Property<rd5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<mc5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new wd5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            rd5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(rd5Var.getTag() != null);
            ViewPropertyAnimator duration2 = rd5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -am.M(14.0f)).setDuration(300L);
            r63 r63Var2 = r63.f;
            duration2.setInterpolator(r63Var2).start();
            rd5Var.getTitleTextView().animate().translationY(!z ? 0.0f : am.M(23.0f)).setDuration(300L).setInterpolator(r63Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            kua subtitleTextView2 = rd5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<kua, Float>) property3, rd5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : am.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(r63Var2);
            this.F4.addListener(new ri4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(rd5Var.getAdditionalSubtitleTextView(), (Property<kua, Float>) property3, !z ? 0.0f : am.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(r63Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(rd5Var, (Property<rd5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<mc5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new wd5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            t1(M);
        }
    }

    @Override // vy0
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return ve2.w(14, this.O2);
        }
        te2 te2Var = this.P2;
        return (te2Var == null || (groupCall = te2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        te2 te2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = me6.a() && (te2Var = this.P2) != null && !te2Var.k() && o5 == this;
            me6 me6Var = this.h3;
            if (!z2) {
                if (me6Var.d) {
                    me6 me6Var2 = this.h3;
                    if (me6Var2.d) {
                        me6Var2.d = false;
                        Thread thread = me6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            me6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    pe6 pe6Var = this.g3;
                    pe6Var.getClass();
                    ArrayList arrayList = new ArrayList(pe6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        oe6 oe6Var = (oe6) obj;
                        pe6Var.a.remove(oe6Var);
                        pe6Var.removeView(oe6Var);
                    }
                    return;
                }
                return;
            }
            if (me6Var.d) {
                return;
            }
            final me6 me6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (me6Var3.d) {
                return;
            }
            me6Var3.d = true;
            final wo3 h0 = DictationAsr.h0(qp3.d(context, i2, j));
            boolean A = DictationAsr.A();
            me6Var3.c = A;
            if (A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.A()) {
                    uo3[] W = DictationAsr.W();
                    int length = W.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        uo3 uo3Var = W[i3];
                        if (DictationAsr.B(uo3Var) && DictationAsr.I(uo3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(h0);
            gp9.s(me6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.x0((uo3) h0.b, false, new vo3() { // from class: je6
                @Override // vo3
                public final void a(boolean z3) {
                    me6 me6Var4 = me6.this;
                    wo3 wo3Var = h0;
                    if (me6Var4.d) {
                        if (!z3) {
                            me6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new b76(me6Var4, wo3Var, (byte) 10), "LiveCaptions");
                        me6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            am.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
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
    public final void C1(int i, boolean z) {
        boolean L;
        boolean L2;
        String M0;
        boolean z2;
        String str;
        boolean L3;
        boolean L4;
        boolean L5;
        byte b;
        we5[] we5VarArr;
        boolean z3;
        we5 we5Var;
        we5 we5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        z99 z99Var = this.z2;
        if (i == 7) {
            M0 = jh6.M0(2131742964, null);
            L5 = z99Var.L(ru7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = jh6.M0(2131742888, null);
                        str2 = jh6.M0(2131742872, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = z99Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? z99Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = z99Var.L(404);
                        } else if (b2 == 7) {
                            L3 = z99Var.L(376);
                        } else if (b2 == 6) {
                            L3 = z99Var.L(237);
                        } else if (b2 == 2) {
                            L4 = z99Var.L(36);
                        } else {
                            L3 = z99Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = jh6.M0(b1() ? 2131742803 : 2131742802, null);
                        L3 = z99Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = jh6.M0(2131742862, null);
                        L3 = z99Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? z99Var.L(ru7.h5) : b3 == 6 ? z99Var.L(ru7.w4) : b3 == 1 ? z99Var.L(ru7.C2) : z99Var.L(136);
                            } else if (b3 == 5) {
                                L2 = z99Var.L(404);
                            } else if (b3 == 7) {
                                L2 = z99Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? z99Var.L(36) : z99Var.L(99);
                                    if (i != 3) {
                                        M0 = jh6.M0(2131751768, null);
                                    } else {
                                        M0 = jh6.M0(2131742862, null);
                                        str2 = jh6.M0(2131742861, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String y = !TextUtils.isEmpty(str) ? ah4.y(M0, " ", str) : M0;
                                    suc sucVar = this.r1;
                                    sucVar.setContentDescription(y);
                                    sucVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    hc5 hc5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                z99Var.I(376);
                                            } else if (i == 7) {
                                                z99Var.I(ru7.C2);
                                            } else if (i == 6) {
                                                z99Var.I(ru7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    z99Var.I(376);
                                                } else if (b4 == 7) {
                                                    z99Var.I(ru7.O5);
                                                } else if (b4 == 6) {
                                                    z99Var.I(ru7.f3);
                                                } else if (b4 == 2) {
                                                    z99Var.I(0);
                                                    i2 = 0;
                                                    hc5Var.d();
                                                    hc5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    z99Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    z99Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    z99Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            z99Var.I(ru7.w4);
                                                        } else if (b5 == 6) {
                                                            z99Var.I(237);
                                                        } else if (b5 == 1) {
                                                            z99Var.I(136);
                                                        } else {
                                                            z99Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        z99Var.I(376);
                                                    } else if (b5 == 7) {
                                                        z99Var.I(ru7.O5);
                                                    } else if (b5 == 6) {
                                                        z99Var.I(ru7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        z99Var.I(0);
                                                    } else {
                                                        z99Var.I(69);
                                                    }
                                                }
                                                hc5Var.d();
                                                hc5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        hc5Var.d();
                                        hc5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        z99Var.J(z99Var.f - 1, false, true);
                                        hc5Var.setVisibility(0);
                                    }
                                    sucVar.invalidate();
                                    b = this.v3;
                                    we5VarArr = this.z3;
                                    if (we5VarArr[b] == null) {
                                        we5VarArr[b] = new we5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            we5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                we5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{jwb.x0(null, jwb.Xh, false), jwb.x0(null, jwb.Zh, false), jwb.x0(null, jwb.Yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    we5 we5Var3 = we5VarArr[b7];
                                                    z3 = false;
                                                    we5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{jwb.x0(null, jwb.yh, false), jwb.x0(null, jwb.xh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    we5Var = we5VarArr[this.v3];
                                                    we5Var2 = this.C3;
                                                    if (we5Var == we5Var2) {
                                                        this.B3 = we5Var2;
                                                        this.C3 = we5Var;
                                                        if (we5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        we5Var = we5Var2;
                                                    }
                                                    if (!z) {
                                                        if (we5Var != null) {
                                                            byte b8 = we5Var.i;
                                                            boolean z7 = (b8 == 1 || b8 == 0) ? true : z3;
                                                            z4 = b8 != 3 ? true : z3;
                                                            z5 = z7;
                                                        } else {
                                                            z4 = z3;
                                                            z5 = z4;
                                                        }
                                                        this.E3 = z5 ? 1.0f : 0.0f;
                                                        this.F3 = z4 ? 1.0f : 0.0f;
                                                    }
                                                    this.k1.invalidate();
                                                }
                                                we5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{jwb.x0(null, jwb.uh, false), jwb.x0(null, jwb.wh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    we5Var = we5VarArr[this.v3];
                                    we5Var2 = this.C3;
                                    if (we5Var == we5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = z99Var.L(237);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            suc sucVar2 = this.r1;
                            sucVar2.setContentDescription(y);
                            sucVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            hc5 hc5Var2 = this.s1;
                            if (z) {
                            }
                            sucVar2.invalidate();
                            b = this.v3;
                            we5VarArr = this.z3;
                            if (we5VarArr[b] == null) {
                            }
                            z3 = false;
                            we5Var = we5VarArr[this.v3];
                            we5Var2 = this.C3;
                            if (we5Var == we5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = jh6.M0(2131742858, null);
                        str2 = jh6.M0(2131742859, null);
                        L3 = z99Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    suc sucVar22 = this.r1;
                    sucVar22.setContentDescription(y);
                    sucVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    hc5 hc5Var22 = this.s1;
                    if (z) {
                    }
                    sucVar22.invalidate();
                    b = this.v3;
                    we5VarArr = this.z3;
                    if (we5VarArr[b] == null) {
                    }
                    z3 = false;
                    we5Var = we5VarArr[this.v3];
                    we5Var2 = this.C3;
                    if (we5Var == we5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = jh6.M0(2131742901, null);
                L4 = z99Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                suc sucVar222 = this.r1;
                sucVar222.setContentDescription(y);
                sucVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                hc5 hc5Var222 = this.s1;
                if (z) {
                }
                sucVar222.invalidate();
                b = this.v3;
                we5VarArr = this.z3;
                if (we5VarArr[b] == null) {
                }
                z3 = false;
                we5Var = we5VarArr[this.v3];
                we5Var2 = this.C3;
                if (we5Var == we5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = jh6.M0(2131742909, null);
            L5 = z99Var.L(ru7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        suc sucVar2222 = this.r1;
        sucVar2222.setContentDescription(y);
        sucVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        hc5 hc5Var2222 = this.s1;
        if (z) {
        }
        sucVar2222.invalidate();
        b = this.v3;
        we5VarArr = this.z3;
        if (we5VarArr[b] == null) {
        }
        z3 = false;
        we5Var = we5VarArr[this.v3];
        we5Var2 = this.C3;
        if (we5Var == we5Var2) {
        }
        if (!z) {
        }
        this.k1.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        boolean z;
        if (!this.N4) {
            zc5 zc5Var = this.Q3;
            if (zc5Var.getVisibility() == 0 && zc5Var.getAlpha() == 1.0f) {
                z = true;
                if (this.Z3 == z) {
                    this.Z3 = z;
                    this.k1.invalidate();
                    this.b.invalidate();
                    this.F1.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        if (this.Z3 == z) {
        }
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        te2 te2Var = this.P2;
        int i = currentTime - te2Var.b.record_start_date;
        boolean z = te2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(am.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    @Override // vy0
    public final void E() {
        LaunchActivity launchActivity;
        te2 te2Var;
        te2 te2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        tc5 tc5Var = this.P3;
        if (tc5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((yf5) arrayList2.get(i)).f();
                tc5Var.removeView((View) arrayList2.get(i));
                ((yf5) arrayList2.get(i)).e();
                ((yf5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (tc5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(tc5Var);
            }
        }
        me6 me6Var = this.h3;
        if (me6Var.d) {
            me6Var.d = false;
            Thread thread = me6Var.e;
            if (thread != null) {
                thread.interrupt();
                me6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.E();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        fg5.k(getContext());
        te2 te2Var3 = this.P2;
        if (te2Var3 != null) {
            ArrayList arrayList3 = te2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            te2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (te2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = te2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (te2Var2 = sharedInstance.groupCall) == null || (groupCall = te2Var2.b) == null || groupCall.id != j) {
            ru7.e().a(new xd5(j, launchActivity2, k5Var), ru7.w2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void E0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.k1.setAlpha(1.0f - this.k5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        md5 md5Var = this.G1;
        if ((md5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (md5Var == null) {
                return;
            }
        }
        if (!z) {
            lc5 lc5Var = this.k4;
            am.r(lc5Var);
            lc5Var.run();
            te2 te2Var = this.P2;
            ge5 ge5Var = this.F1;
            if (te2Var == null || te2Var.k()) {
                ge5Var.setVisibility(4);
            } else {
                ge5Var.setVisibility(0);
            }
            boolean W = ve2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(jh6.M0(2131743059, null));
            } else {
                c8Var.setText(jh6.M0(2131742966, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (r63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            r63 r63Var = r63.f;
            this.L2 = r63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * r63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        md5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        fe5 fe5Var = this.K1;
        fe5Var.setAlpha(f);
        fe5Var.setScaleX(interpolation);
        fe5Var.setScaleY(interpolation);
        kd5 kd5Var = this.I1;
        kd5Var.setScaleX(f3);
        kd5Var.setScaleY(f3);
        kd5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != md5Var.getVisibility()) {
            md5Var.setVisibility(i);
            kd5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        gd5 gd5Var = this.u1;
        gd5Var.setAlpha(f);
        fd5 fd5Var = this.v1;
        fd5Var.setAlpha(f);
        if (gd5Var.getVisibility() != i) {
            gd5Var.setVisibility(i);
            fd5Var.setVisibility(i);
            if (i == 8) {
                dd5 dd5Var = this.w1;
                if (dd5Var.isFocused()) {
                    dd5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        suc sucVar = this.o1;
        if (sucVar == null || sucVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        gc5 gc5Var = this.k1;
        if (sharedInstance == null) {
            sucVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, jh6.M0(2131743008, null), false, z);
            boolean z2 = ve2.t0(this.O2) || (ve2.N(this.O2) && ve2.w(3, this.O2));
            ye5 ye5Var = (ye5) gc5Var.c.get(sucVar);
            if (ye5Var != null) {
                ye5Var.d.a(z2, z);
                sucVar.setEnabled(z2);
            }
            sucVar.b(true, false);
            return;
        }
        ye5 ye5Var2 = (ye5) gc5Var.c.get(sucVar);
        if (ye5Var2 != null) {
            ye5Var2.d.a(true, z);
            sucVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            sucVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, jh6.M0(2131743074, null), false, z);
        } else if (z4) {
            sucVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, jh6.M0(2131742810, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            sucVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, jh6.M0(2131743072, null), false, z);
        } else {
            sucVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, jh6.M0(2131742810, null), false, z);
        }
        sucVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            am.O3(this.Q1, i);
        }
        suc sucVar2 = this.m1;
        if (sucVar2.getVisibility() == 0) {
            sucVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            sucVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        ec9 ec9Var = this.z1;
        if (ec9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            ec9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            ec9 ec9Var2 = this.z1;
            if (ec9Var2.O0 || f != 1.0f) {
                return;
            }
            ec9Var2.O0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r28.i2) > 3000) goto L19;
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
    public final void G1(boolean z, boolean z2) {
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
        suc sucVar;
        suc sucVar2;
        suc sucVar3;
        boolean z10;
        te2 te2Var = this.P2;
        suc sucVar4 = this.p1;
        int i3 = 6;
        if (te2Var == null || te2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            sucVar4.c(R.drawable.calls_decline, -1, jwb.x0(null, jwb.sh, false), 0.3f, false, jh6.M0(2131752000, null), false, false);
            E1(false);
            return;
        }
        y1(z);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isConverting() || sharedInstance.isSwitchingStream()) {
            j = 0;
        } else {
            if (this.i2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.I3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                C0();
                C1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0();
                if ((z4 && this.P2.c()) || z3) {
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
                if (q5) {
                    z8 = z7;
                    i2 = i;
                } else {
                    z8 = false;
                    i2 = 0;
                }
                int i5 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
                tc5 tc5Var = this.P3;
                int i6 = i5 + ((tc5Var == null && tc5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                suc sucVar5 = this.n1;
                if (z5) {
                    sucVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, jh6.M0(2131743060, null), !z11, z);
                    sucVar5.b(true, false);
                }
                suc sucVar6 = this.l1;
                if (i2 != 0) {
                    sucVar6.c(0, -1, 0, 1.0f, true, jh6.M0(2131742977, null), false, false);
                    sucVar6.b(true, false);
                }
                suc sucVar7 = this.m1;
                if (z8) {
                    sucVar = sucVar6;
                    sucVar2 = sucVar5;
                    sucVar3 = sucVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        am.O3(this.Q1, i7);
                    }
                    sucVar2 = sucVar5;
                    sucVar = sucVar6;
                    sucVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    sucVar3 = sucVar7;
                    z10 = z;
                    sucVar3.b(T0() != 1, z10);
                }
                suc sucVar8 = sucVar3;
                sucVar4.c(R.drawable.calls_decline, -1, jwb.x0(null, jwb.sh, false), 0.3f, false, jh6.M0(2131742935, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                sucVar2.d(true, z10);
                sucVar.d(true, z10);
                sucVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
        if (sharedInstance.micSwitching || groupCallParticipant2 == null || groupCallParticipant2.can_self_unmute || !groupCallParticipant2.muted || B0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && groupCallParticipant2 != null && groupCallParticipant2.muted && !isMicMute) {
                C0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                C1(0, z);
            } else {
                C1(1, z);
            }
        } else {
            C0();
            if (groupCallParticipant2.raise_hand_rating != j) {
                C1(4, z);
            } else {
                C1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
        if (groupCallParticipant3 == null) {
        }
        if (z4) {
        }
        z5 = false;
        z6 = true;
        if (z3) {
        }
        if (q5) {
        }
        int i52 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
        tc5 tc5Var2 = this.P3;
        int i62 = i52 + ((tc5Var2 == null && tc5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        suc sucVar52 = this.n1;
        if (z5) {
        }
        suc sucVar62 = this.l1;
        if (i2 != 0) {
        }
        suc sucVar72 = this.m1;
        if (z8) {
        }
        suc sucVar82 = sucVar3;
        sucVar4.c(R.drawable.calls_decline, -1, jwb.x0(null, jwb.sh, false), 0.3f, false, jh6.M0(2131742935, null), false, false);
        if (z9) {
            F1(false);
        }
        sucVar2.d(true, z10);
        sucVar.d(true, z10);
        sucVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        gc5 gc5Var = this.k1;
        if (z) {
            gc5Var.setTranslationX(0.0f);
            gc5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            gc5Var.setTranslationX(on0Var.e * am.M(94.0f));
            gc5Var.setTranslationY(0.0f);
        } else {
            gc5Var.setTranslationX(0.0f);
            gc5Var.setTranslationY(on0Var.e * am.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        rd5 rd5Var = this.D1;
        if (rd5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                tc5 tc5Var = this.P3;
                tc5Var.getClass();
                if (tc5Var.x.get(ca7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long C1 = ca7.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = li7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = li7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(rjc.k(user, true), new dgc(am.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new dgc(am.o()), 0);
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
            String J0 = jh6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            rd5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        rd5Var.getSubtitleTextView().k(jh6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            rd5Var.invalidate();
            rd5Var.getSubtitleTextView().setPivotX(0.0f);
            rd5Var.getSubtitleTextView().setPivotY(rd5Var.getMeasuredHeight() >> 1);
            rd5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            am.U3(rd5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        pc5 pc5Var = this.a4;
        if (z) {
            pc5Var.setTranslationX(0.0f);
            pc5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            pc5Var.setTranslationX(on0Var.e * am.M(94.0f));
            pc5Var.setTranslationY(0.0f);
        } else {
            pc5Var.setTranslationX(0.0f);
            pc5Var.setTranslationY(on0Var.e * am.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        te2 te2Var = this.P2;
        kc5 kc5Var = this.T2;
        if (te2Var == null) {
            if (ve2.W(this.O2)) {
                kc5Var.b(jh6.M0(2131743033, null), z);
                return;
            } else {
                kc5Var.b(jh6.M0(2131742912, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(te2Var.b.title);
        rd5 rd5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(rd5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                rd5 rd5Var2 = this.D1;
                if (z) {
                    rd5Var2.R(chat2.title, true, 180L, null);
                    rd5Var.getTitleTextView().setOnClickListener(new jb5(this, (byte) 8));
                } else {
                    rd5Var2.setTitle(chat2.title);
                }
                if (!ve2.W(this.O2)) {
                    kc5Var.b(jh6.M0(2131742877, null), z);
                } else if (d1()) {
                    kc5Var.b(this.O2.title, z);
                } else {
                    kc5Var.b(jh6.M0(2131743018, null), z);
                }
            } else if (this.O2 == null) {
                rd5Var.setTitle(jh6.M0(2131751782, null));
                kc5Var.b(jh6.M0(2131751782, null), z);
            }
        } else if (!this.P2.b.title.equals(rd5Var.getTitle())) {
            te2 te2Var2 = this.P2;
            rd5 rd5Var3 = this.D1;
            if (z) {
                rd5Var3.R(te2Var2.b.title, true, 180L, null);
                rd5Var.getTitleTextView().setOnClickListener(new jb5(this, (byte) 7));
            } else {
                rd5Var3.setTitle(te2Var2.b.title);
            }
            kc5Var.b(this.P2.b.title, z);
        }
        kua titleTextView = rd5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                kc5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                kc5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new ue5(titleTextView));
            TextView textView = kc5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ue5(textView), (Drawable) null);
            TextView nextTextView = kc5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ue5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        tbd tbdVar = this.s3;
        float U1 = am.U1(r5 ? (1.0f - this.n5.e) * am.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * am.M(94.0f)) - (am.M(104.0f) * this.P3.c)) - am.M(91.0f), -((tbdVar.d() - this.b.getPaddingBottom()) + f + (am.M(68.0f) * this.l5.e) + am.M(10.0f)), tbdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - am.M(250.0f));
        pe6 pe6Var = this.g3;
        if (pe6Var != null) {
            i = pe6Var.getContentHeight();
            pe6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f2 = i;
        rf5 rf5Var = this.R1;
        rf5Var.setTranslationY(U1 - f2);
        rf5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        i31 i31Var;
        if (this.E != null) {
            int M = am.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - am.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(am.U1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + am.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            e41 e41Var = e41.x;
            if (e41Var == null || (i31Var = e41Var.e) == null || i31Var.getParent() == null || i31Var.getParent().getParent() != this.E) {
                return;
            }
            i31Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * am.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float U1 = am.U1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(U1);
        imageView.setScaleY(am.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float U12 = am.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(am.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        yf5 yf5Var = this.K4;
        if (yf5Var != null) {
            yf5Var.a.setRoundCorners(am.M(8.0f));
            yf5 yf5Var2 = this.K4;
            yf5Var2.h = false;
            yf5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        mh5 mh5Var = this.I4;
        if (mh5Var != null && !this.M4 && mh5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        mh5 mh5Var2 = this.I4;
        if (mh5Var2 != null) {
            mh5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        cf5 cf5Var = this.L4;
        if (cf5Var != null) {
            cf5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    public final void O0(boolean z) {
        if (this.N4 || !this.U3) {
            return;
        }
        if (z) {
            this.N4 = true;
            n1(false, this.I4);
            return;
        }
        M0();
        this.b.removeView(this.T3);
        this.T3 = null;
        this.o4.setVisibility(8);
        this.b.invalidate();
        this.U3 = false;
        this.N1.X = true;
        this.F1.invalidate();
        this.Q3.setVisibility(8);
        if (this.h2) {
            this.h2 = false;
            y0(true);
        }
        D0();
    }

    @Override // vy0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = jwb.zh;
            iArr[0] = jwb.x0(null, i2, false);
            iArr[1] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.Ah, false), jwb.x0(null, jwb.oh, false));
            iArr[2] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.Zg, false), jwb.x0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = jwb.x0(null, jwb.yh, false);
            iArr[1] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.nh, false), jwb.x0(null, jwb.oh, false));
            iArr[2] = jwb.x0(null, jwb.mh, false);
        } else if (i == 1) {
            iArr[0] = jwb.x0(null, jwb.vh, false);
            iArr[1] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.qh, false), jwb.x0(null, jwb.rh, false));
            iArr[2] = jwb.x0(null, jwb.ph, false);
        } else if (c1(i)) {
            iArr[0] = jwb.x0(null, jwb.Zh, false);
            iArr[1] = jwb.x0(null, jwb.ai, false);
            iArr[2] = jwb.x0(null, jwb.bi, false);
        } else {
            int i3 = jwb.zh;
            iArr[0] = jwb.x0(null, i3, false);
            iArr[1] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.Bh, false), jwb.x0(null, jwb.Ch, false));
            iArr[2] = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.Zg, false), jwb.x0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = vo2.f(0.5f, jwb.x0(null, jwb.Xh, false), jwb.x0(null, jwb.Zh, false));
        } else if (i == 1) {
            iArr[3] = vo2.f(0.75f, jwb.x0(null, jwb.qh, false), vo2.f(0.5f, jwb.x0(null, jwb.uh, false), jwb.x0(null, jwb.wh, false)));
        } else {
            iArr[3] = vo2.f(0.5f, jwb.x0(null, jwb.yh, false), jwb.x0(null, jwb.xh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(ue2 ue2Var) {
        ue2 ue2Var2;
        if (ue2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            tc5 tc5Var = this.P3;
            if (tc5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            ge5 ge5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    ge5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (ue2Var == null) {
                    if (ge5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = ge5Var.getViewTreeObserver();
                        vd5 vd5Var = new vd5(this, b);
                        this.e4 = vd5Var;
                        viewTreeObserver.addOnPreDrawListener(vd5Var);
                        return;
                    }
                    ge5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = ge5Var.getViewTreeObserver();
                    vd5 vd5Var2 = new vd5(this, objArr == true ? 1 : 0);
                    this.e4 = vd5Var2;
                    viewTreeObserver2.addOnPreDrawListener(vd5Var2);
                    return;
                }
                pc5 pc5Var = this.a4;
                if (pc5Var.getVisibility() == 0) {
                    tc5Var.h(ue2Var);
                    am.Y3(pc5Var);
                    return;
                }
                pc5Var.setVisibility(0);
                df5 df5Var = this.d4;
                df5Var.G(pc5Var, false);
                this.h2 = true;
                if (!tc5Var.b) {
                    ArrayList arrayList = df5Var.e;
                    pa6 pa6Var = (pa6) pc5Var.getLayoutManager();
                    if (pa6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((ue2) arrayList.get(i)).equals(ue2Var)) {
                                pa6Var.g1(i, am.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = ge5Var.getViewTreeObserver();
                z zVar = new z(this, ue2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                ge5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            fh5 fh5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (ue2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    yf5 yf5Var = (yf5) arrayList4.get(i2);
                    ef5 ef5Var = yf5Var.c;
                    if (ef5Var != null) {
                        ef5Var.setRenderer(null);
                        cf5 cf5Var = yf5Var.d;
                        if (cf5Var != null) {
                            cf5Var.setRenderer(null);
                        }
                        ef5 ef5Var2 = yf5Var.e;
                        if (ef5Var2 != null) {
                            ef5Var2.setRenderer(null);
                        }
                        arrayList2.add(yf5Var.x);
                        yf5Var.b(false);
                        yf5Var.animate().alpha(0.0f).setListener(new qd5(this, yf5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                fh5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    yf5 yf5Var2 = (yf5) arrayList4.get(i3);
                    if (yf5Var2.e != null && ((ue2Var2 = yf5Var2.x) == null || !ue2Var2.equals(ue2Var))) {
                        arrayList2.add(yf5Var2.x);
                        yf5Var2.b(false);
                        cf5 cf5Var2 = yf5Var2.d;
                        if (cf5Var2 != null) {
                            cf5Var2.setRenderer(null);
                        }
                        ef5 ef5Var3 = yf5Var2.c;
                        if (ef5Var3 != null) {
                            ef5Var3.setRenderer(null);
                        }
                        yf5Var2.animate().alpha(0.0f).setListener(new qd5(this, yf5Var2, b));
                    }
                }
                this.B4 = true;
                fh5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    am.f3(new ci4(this, arrayList2, (byte) 25));
                }
            }
            boolean z2 = !tc5Var.b;
            ViewTreeObserver viewTreeObserver4 = ge5Var.getViewTreeObserver();
            qq1 qq1Var = new qq1(this, ue2Var, z2);
            this.e4 = qq1Var;
            viewTreeObserver4.addOnPreDrawListener(qq1Var);
        }
    }

    public final int T0() {
        Integer num = this.j5;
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

    public final long U0() {
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !ve2.t0(M0)) {
            TLRPC.ChatFull N0 = li7.s1(i2).N0(U0());
            String K = ve2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? xz6.o(li7.s1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = li7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new fk1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                te2 te2Var = this.P2;
                exportgroupcallinvite.call = te2Var.h(te2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new sb5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            tc5 tc5Var = this.P3;
            if (tc5Var.b) {
                return tc5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.Y1;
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

    public final void Y0() {
        VoIPService sharedInstance;
        if (this.j2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        this.j2 = true;
        this.t2.addAll(this.P2.g);
        this.u2.addAll(this.f2);
        this.v2.addAll(this.P2.j);
        this.w2.addAll(this.P2.m);
        this.x2.addAll(this.P2.l);
        this.I3 = sharedInstance.getCallState();
        te2 te2Var = this.P2;
        if (te2Var == null) {
            te2 te2Var2 = sharedInstance.groupCall;
            this.P2 = te2Var2;
            this.d4.c = te2Var2;
            this.P3.setGroupCall(te2Var2);
            te2Var = this.P2;
            this.c4.c = te2Var;
        }
        byte b = 0;
        rf5 rf5Var = this.R1;
        if (rf5Var != null) {
            rf5Var.H0(this.j1.a, te2Var.h(false));
        }
        this.D1.setTitleRightMargin(am.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        fe5 fe5Var = this.K1;
        if (fe5Var == null || fe5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, jwb.x0(null, jwb.sh, false), 0.3f, false, jh6.M0(2131742935, null), false, true);
        F1(true);
        this.n3.setText(jh6.M0(ve2.W(this.O2) ? 2131743052 : 2131742951, null));
        ge5 ge5Var = this.F1;
        ge5Var.setVisibility(0);
        t7 t7Var = this.Y2;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ge5Var, (Property<ge5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ge5Var, (Property<ge5, Float>) View.TRANSLATION_Y, am.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fe5Var, (Property<fe5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fe5Var, (Property<fe5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fe5Var, (Property<fe5, Float>) property, 0.0f);
        kua kuaVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property, 0.0f);
        kua kuaVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(kuaVar2, (Property<kua, Float>) property2, 0.0f), ObjectAnimator.ofFloat(kuaVar2, (Property<kua, Float>) property3, 0.0f), ObjectAnimator.ofFloat(kuaVar2, (Property<kua, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(r63.g);
        animatorSet.addListener(new wd5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = li7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                ce[] ceVarArr = {new ce(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                te2 te2Var = this.P2;
                invitetogroupcall.call = te2Var.h(te2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new xb5(this, j, ceVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    am.g3(new yb5(this, ceVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = am.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - am.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        te2 te2Var = this.P2;
        return te2Var != null && te2Var.b.rtmp_stream;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        ue2 ue2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = ru7.x2;
        ge5 ge5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            te2 te2Var = this.P2;
            if (te2Var == null || te2Var.b.id != l.longValue()) {
                return;
            }
            te2 te2Var2 = this.P2;
            if (te2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !te2Var2.k())) {
                try {
                    Intent intent = new Intent(this.X1, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", U0());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.Q2);
                    intent.putExtra("peerChannelId", this.N2.channel_id);
                    intent.putExtra("peerChatId", this.N2.chat_id);
                    intent.putExtra("peerUserId", this.N2.user_id);
                    intent.putExtra("hash", this.R2);
                    intent.putExtra("peerAccessHash", this.N2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.Y3);
                    this.X1.startService(intent);
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                am.g3(new lb5(this, b4), 3000L);
            }
            if (d1() && !this.P2.k()) {
                if (this.k2) {
                    return;
                }
                this.k2 = true;
                dismiss();
                return;
            }
            if (!this.j2 && VoIPService.getSharedInstance() != null) {
                this.P2.b(false);
                Y0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            z1();
            int childCount = ge5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = ge5Var.getChildAt(i5);
                if (childAt instanceof mh5) {
                    ((mh5) childAt).a(true, false);
                }
            }
            if (this.I4 != null) {
                this.h2 = true;
            } else {
                y0(true);
            }
            H1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.v3 == 4;
            G1(true, booleanValue);
            I1(true);
            if (z && ((b = this.v3) == 1 || b == 0)) {
                X0().j(38, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playAllowTalkSound();
                }
            }
            if (objArr.length >= 4) {
                Long l2 = (Long) objArr[3];
                long longValue = l2.longValue();
                if (longValue != 0) {
                    if (b1() && (sharedInstance = VoIPService.getSharedInstance()) != null && longValue == sharedInstance.convertingFromCallWithUserId) {
                        return;
                    }
                    try {
                        ArrayList arrayList = li7.s1(k5Var.a).y;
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
                    if (fi3.D(longValue)) {
                        TLRPC.User X1 = li7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || rjc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = li7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !ve2.r0(M0) || M0.verified || i4 != 0) {
                            X0().k(0L, 44, M0, this.O2, null, null);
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
        if (i == ru7.z2) {
            tc5 tc5Var = this.P3;
            if (tc5Var.b && this.P2 != null) {
                boolean c = tc5Var.c();
                te2 te2Var3 = this.P2;
                if (te2Var3 != null && tc5Var.b && (ue2Var = tc5Var.e) != null && te2Var3.d.f(ca7.C1(ue2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ue2 ue2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        ue2 ue2Var3 = (ue2) arrayList2.get(i4);
                        if (this.P2.P.g(ca7.C1(ue2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ue2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && tc5Var.d != ca7.C1(groupCallParticipant3.peer)) {
                                ue2Var2 = ue2Var3;
                            }
                        }
                        i4++;
                    }
                    if (ue2Var2 != null) {
                        Q0(ue2Var2);
                    }
                }
            }
            tc5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == ru7.S4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == ru7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = ck.K(getContext(), jh6.M0(2131742877, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? ve2.W(this.O2) ? jh6.M0(2131743023, null) : jh6.M0(2131742890, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? ve2.W(this.O2) ? jh6.M0(2131743049, null) : jh6.M0(2131742941, null) : j10.k(new StringBuilder(jh6.M0(2131751064, null)), "\n", str));
                K.i(new rb5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == ru7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = ca7.C1(this.q2);
            te2 te2Var4 = this.P2;
            if (te2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) te2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            am.Y3(ge5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(jh6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743077 : 2131742987, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ru7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == ru7.C2) {
            int childCount2 = ge5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                zf9 H = ge5Var.H(ge5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof mh5) {
                        mh5 mh5Var = (mh5) view;
                        if (mh5Var.getParticipant() != null) {
                            mh5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == ru7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = ca7.C1(this.q2);
            if (this.P2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            am.Y3(ge5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(jh6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743078 : 2131742988, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ru7.l0) {
            y0(true);
            am.Y3(ge5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = li7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            am.Y3(ge5Var);
            return;
        }
        if (i == ru7.A2) {
            pd5 pd5Var = this.p2;
            if (pd5Var != null) {
                pd5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == ru7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            le5 le5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            le5Var.b(strArr);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        ej5 ej5Var = this.u3;
        if (ej5Var != null) {
            ej5Var.dismiss();
        }
        this.h2 = true;
        ru7.e().k(ru7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ru7.f(i).n(this, ru7.O0);
        ru7.f(i2).n(this, ru7.x2);
        ru7.f(i2).n(this, ru7.V);
        ru7.f(i2).n(this, ru7.w1);
        ru7.f(i2).n(this, ru7.C2);
        ru7.f(i2).n(this, ru7.G0);
        ru7.f(i2).n(this, ru7.l0);
        ru7.f(i2).n(this, 2);
        ru7.f(i2).n(this, ru7.A2);
        ru7.f(i2).n(this, ru7.z2);
        ru7.f(i2).n(this, ru7.V3);
        ru7.e().n(this, ru7.S4);
        ru7.e().n(this, ru7.E2);
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.X1 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.X1.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                X0().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e1(LaunchActivity launchActivity, te2 te2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final se2 se2Var;
        if (view instanceof ef5) {
            Q0(((ef5) view).getParticipant());
            return;
        }
        if (view instanceof mh5) {
            v1((mh5) view);
            return;
        }
        boolean z2 = view instanceof ff5;
        final byte b = 0;
        final byte b2 = 1;
        se5 se5Var = this.E1;
        if (!z2) {
            if (i != se5Var.x) {
                if (i != se5Var.y) {
                    if (i == se5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                te2 te2Var2 = this.P2;
                if (te2Var2 == null || te2Var2.b == null) {
                    return;
                }
                yjc yjcVar = new yjc(launchActivity, this.a, new d83());
                te2 te2Var3 = this.P2;
                yjcVar.o2.addAll(te2Var3 != null ? (Collection) Collection.-EL.stream(te2Var3.e).map(new g10((byte) 8)).collect(Collectors.toSet()) : null);
                yjcVar.a1(false, true);
                yjcVar.n2 = new lb5(this, (byte) 9);
                yjcVar.a1(false, true);
                yjcVar.p2 = new og2((Object) this, (Object) te2Var, (byte) 25);
                yjcVar.show();
                return;
            }
            if (ve2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ve2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = li7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                te2 te2Var4 = this.P2;
                ej5 ej5Var = new ej5(context, i2, chat2, N0, te2Var4.d, te2Var4.n);
                this.u3 = ej5Var;
                ej5Var.setOnDismissListener(new rb5(this, (byte) 3));
                ej5 ej5Var2 = this.u3;
                ej5Var2.W1 = new cc5(this);
                ej5Var2.show();
                return;
            }
            return;
        }
        ff5 ff5Var = (ff5) view;
        if (ff5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ff5Var.getUser().id);
                if (ff5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - se5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - se5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - se5Var.f;
                    if (this.h2) {
                        if (i5 >= 0) {
                            ArrayList arrayList = this.v2;
                            if (i5 < arrayList.size()) {
                                l = (Long) arrayList.get(i5);
                                z = false;
                            }
                        }
                        l = null;
                        z = false;
                    } else {
                        if (i5 >= 0 && i5 < this.P2.j.size()) {
                            l = (Long) this.P2.j.get(i5);
                            z = false;
                        }
                        l = null;
                        z = false;
                    }
                    if (!z || (se2Var = (se2) this.P2.k.get(l)) == null) {
                    }
                    uz5 I = uz5.I(this.c, this.H0, ff5Var);
                    I.l(R.drawable.msg_endcall, jh6.M0(2131749190, null), new Runnable(this) { // from class: vb5
                        public final /* synthetic */ xe5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            se2 se2Var2 = se2Var;
                            final xe5 xe5Var = this.b;
                            final byte b5 = 1;
                            xe5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = se2Var2.a;
                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: wb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            xe5 xe5Var2 = xe5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    te2 te2Var5 = xe5Var.P2;
                                    if (te2Var5 != null) {
                                        se2Var2.b = false;
                                        te2Var5.k.put(l2, se2Var2);
                                        xe5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = se2Var2.a;
                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: wb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            xe5 xe5Var2 = xe5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(se2Var2.a));
                                    li7.s1(xe5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    te2 te2Var6 = xe5Var.P2;
                                    if (te2Var6 != null) {
                                        te2Var6.j.remove(l2);
                                        xe5Var.P2.n.remove(l2);
                                        xe5Var.P2.k.remove(l2);
                                        xe5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, se2Var.a());
                    I.b(R.drawable.msg_remove, jh6.M0(2131749201, null), new Runnable(this) { // from class: vb5
                        public final /* synthetic */ xe5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            se2 se2Var2 = se2Var;
                            final xe5 xe5Var = this.b;
                            final byte b5 = 1;
                            xe5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = se2Var2.a;
                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: wb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            xe5 xe5Var2 = xe5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    te2 te2Var5 = xe5Var.P2;
                                    if (te2Var5 != null) {
                                        se2Var2.b = false;
                                        te2Var5.k.put(l2, se2Var2);
                                        xe5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = se2Var2.a;
                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: wb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            xe5 xe5Var2 = xe5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        xe5Var2.getClass();
                                                        break;
                                                    } else {
                                                        li7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(se2Var2.a));
                                    li7.s1(xe5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    te2 te2Var6 = xe5Var.P2;
                                    if (te2Var6 != null) {
                                        te2Var6.j.remove(l2);
                                        xe5Var.P2.n.remove(l2);
                                        xe5Var.P2.k.remove(l2);
                                        xe5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(jwb.c0(am.M(8.0f), am.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - se5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - se5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // vy0
    public final boolean f0() {
        p5 = true;
        ru7.e().k(ru7.G2, new Object[0]);
        fg5.k(getContext());
        return false;
    }

    public final void f1(vy0 vy0Var, ce ceVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof hw1) {
            boolean fa = ((hw1) eVar).fa();
            this.m2 = true;
            this.n2 = true;
            am.g3(new eh((Object) vy0Var, (Object) editTextBoldCursor, z, (Object) ceVar, (byte) 19), fa ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (vy0Var != null) {
            vy0Var.r0(true);
        } else if (ceVar != null) {
            ceVar.l(true);
        }
        if (z) {
            am.g3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(false);
        }
        ee5 ee5Var = this.A1;
        m4d m4dVar = ee5Var.w;
        if (m4dVar != null) {
            m4dVar.b(false);
        }
        ee5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        pc5 pc5Var = this.a4;
        if (pc5Var.getVisibility() == 0) {
            this.d4.G(pc5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
        ee5 ee5Var = this.A1;
        m4d m4dVar = ee5Var.w;
        if (m4dVar != null) {
            m4dVar.b(true);
        }
        ee5Var.G = false;
        this.w1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j1(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        String str4;
        String str5;
        if (d1() && str != null) {
            str2 = null;
        }
        if (z2) {
            if (str == null) {
                str = str2;
            }
            am.g(str);
            if (am.F3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof hw1) {
                z3 = ((hw1) eVar).fa();
                this.n2 = true;
                this.m2 = true;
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
                    str5 = ve2.W(this.O2) ? jh6.a0("VoipChannelInviteText", null, 2131743051, str4) : jh6.a0("VoipGroupInviteText", null, 2131742943, str4);
                }
                yd5 yd5Var = new yd5(this, getContext(), str5, str3, str4, str3);
                this.g2 = yd5Var;
                yd5Var.j2 = new w64((Object) this, (byte) 10);
                yd5Var.setOnDismissListener(new rb5(this, (byte) 2));
                am.g3(new lb5(this, (byte) 7), !z3 ? 200L : 0L);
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
        yd5 yd5Var2 = new yd5(this, getContext(), str5, str3, str4, str3);
        this.g2 = yd5Var2;
        yd5Var2.j2 = new w64((Object) this, (byte) 10);
        yd5Var2.setOnDismissListener(new rb5(this, (byte) 2));
        am.g3(new lb5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        te2 te2Var = this.P2;
        if (te2Var == null || te2Var.b == null) {
            return;
        }
        ce ceVar = new ce(3, null, getContext());
        ceVar.r(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new oo0((Object) this, (Object) ceVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(jwb.x0(null, jwb.Dh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = jwb.Wg;
                t7Var.O(jwb.x0(null, i, false), false);
                t7Var.O(jwb.x0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(jwb.x0(null, jwb.Tg, false));
            }
            int x0 = jwb.x0(null, jwb.Wg, false);
            u1(this.o3, x0);
            u1(this.p3, x0);
            u1(this.c3, x0);
            u1(this.d3, x0);
            u1(this.e3, x0);
            u1(this.n3, jwb.x0(null, jwb.kh, false));
            u1(this.a3, x0);
            u1(this.b3, x0);
            u1(this.i3, x0);
            u1(this.j3, x0);
            u1(this.k3, x0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], ewb, java.lang.String, ud] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [ewb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        String str;
        ?? r12;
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
            k5 k5Var = this.j1;
            TLObject X1 = j > 0 ? li7.s1(k5Var.a).X1(Long.valueOf(j)) : li7.s1(k5Var.a).M0(Long.valueOf(-j));
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(X1, Boolean.TRUE, null, null, null, null);
                        X0().k(0L, 30, X1, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = jwb.eh;
                ce ceVar = alertDialog$Builder.a;
                ceVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = jwb.Wg;
                hxb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((jh6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.s(am.M(12.0f));
                lf0 lf0Var = new lf0(getContext());
                lf0Var.setRoundRadius(am.M(20.0f));
                frameLayout2.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                zc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    lf0Var.g(user, zc0Var);
                    str = rjc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    lf0Var.g(chat, zc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                ah4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((jh6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(jh6.M0(2131742973, null));
                    gp9.r(null, null, 2131742974, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(jh6.M0(2131742992, null));
                    gp9.r(null, null, 2131742993, new Object[]{str}, textView2);
                } else {
                    textView3.setText(jh6.M0(2131742916, null));
                    if (ve2.W(this.O2)) {
                        gp9.r(null, null, 2131743035, new Object[]{str, str5}, textView2);
                    } else {
                        gp9.r(null, null, 2131742917, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = jh6.a0;
                frameLayout2.addView(textView3, b1f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(jh6.M0(2131742882, null), new e64(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(jh6.M0(2131742975, null), new yt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(jh6.M0(2131752564, r12), r12);
                ceVar.k(jwb.x0(r12, jwb.jh, false));
                ceVar.show();
                if (i != 2 || (textView = (TextView) ceVar.d(-1)) == null) {
                    return;
                }
                hxb.X(textView, jwb.kh, r12);
                return;
            }
            byte b = 6;
            if (i == 6) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.X1.t0(new hw1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.N0(this.a);
                e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                if ((eVar instanceof hw1) && ((hw1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.t0(new hw1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, Boolean.FALSE, null);
                C1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                lt5 lt5Var = this.W3;
                if (lt5Var == null || !lt5Var.g()) {
                    TLRPC.User f = djc.h(k5Var.a).f();
                    lt5 lt5Var2 = new lt5(0, true, true);
                    this.W3 = lt5Var2;
                    lt5Var2.I = true;
                    lt5Var2.S = true;
                    lt5Var2.H = true;
                    lt5Var2.K = true;
                    lt5Var2.T = true;
                    lt5Var2.a = this.X1.N().getLastFragment();
                    lt5 lt5Var3 = this.W3;
                    ie5 ie5Var = new ie5(this, j);
                    this.X3 = ie5Var;
                    lt5Var3.b = ie5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    lt5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new lb5(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = ck.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? jh6.M0(2131743339, null) : jh6.M0(2131751418, null);
                final ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M0;
                ceVar2.U = jh6.M0(j > 0 ? 2131742967 : 2131751421, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (li7.s1(i7).N0(j2) == null) {
                        li7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = jwb.Wg;
                hxb.X(editText2, i8, null);
                editText2.setHint(j > 0 ? jh6.M0(2131743339, null) : jh6.M0(2131751418, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(jwb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : ru7.d4;
                pi piVar = new pi(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = piVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(jwb.x0(null, jwb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, b1f.d(20, 20.0f, jh6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(jh6.a0 ? am.M(24.0f) : 0, am.M(8.0f), jh6.a0 ? 0 : am.M(24.0f), am.M(8.0f));
                editText2.addTextChangedListener(new qi(i9, numberTextView));
                am.W3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final eg egVar = new eg(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(jh6.M0(2131745602, null), egVar);
                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                ceVar2.O = new qf(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, b1f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                am.H3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: fg
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ce ceVar3 = ceVar2;
                            if (ceVar3.isShowing()) {
                                egVar.p(ceVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                ceVar2.k(jwb.x0(null, jwb.jh, false));
                ceVar2.show();
                ceVar2.p(jwb.x0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, null, null);
                    X0().m(0L, X1, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(X1, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(X1, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, ve2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = ck.a;
            if (fi3.D(j)) {
                TLRPC.User X12 = li7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = li7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742986;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742985;
            }
            String M02 = jh6.M0(i3, r15);
            ce ceVar3 = alertDialog$Builder3.a;
            ceVar3.S = M02;
            LinearLayout j3 = gp9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = jwb.Wg;
            hxb.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(jh6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750648;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742984;
            }
            editText3.setHint(jh6.M0(i4, str4));
            editText3.setBackground(jwb.T(context2));
            editText3.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                hxb.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(jh6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(jh6.M0(2131748759, null));
                editText.setBackground(jwb.T(context2));
                editText.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
            } else {
                editText = null;
            }
            am.H3(editText3);
            j3.addView(editText3, b1f.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, b1f.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            zf zfVar = new zf(editText3, j, i10, editText4);
            alertDialog$Builder3.j(jh6.M0(2131745602, null), zfVar);
            alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
            byte b3 = 0;
            ceVar3.O = new ag(editText3, editText4, b3);
            ceVar3.k(jwb.x0(null, jwb.jh, false));
            ceVar3.show();
            ceVar3.p(jwb.x0(null, i11, false));
            bg bgVar = new bg(ceVar3, zfVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(bgVar);
            } else {
                editText3.setOnEditorActionListener(bgVar);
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
    public final void n1(boolean z, mh5 mh5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        yf5 yf5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        yf5 yf5Var2;
        yf5 yf5Var3;
        float paddingLeft = this.b.getPaddingLeft() + am.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + am.M(14.0f);
        boolean z3 = this.M4;
        vc5 vc5Var = this.h1;
        ge5 ge5Var = this.F1;
        if (z3) {
            f2 = (ge5Var.getX() + (mh5Var.getX() + mh5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (ge5Var.getY() + (mh5Var.getY() + mh5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = mh5Var.getAvatarImageView().getMeasuredHeight() / ge5Var.getMeasuredWidth();
            i = (int) ((mh5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (vc5Var.E0.k(vc5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            ef5 ef5Var = this.J4;
            tc5 tc5Var = this.P3;
            if (ef5Var == null || !z2) {
                cf5 cf5Var = this.L4;
                if (cf5Var != null) {
                    yf5 yf5Var4 = this.K4;
                    pc5 pc5Var = this.a4;
                    if (yf5Var4 == null) {
                        float x = (tc5Var.getX() + (pc5Var.getX() + (this.L4.getX() + cf5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (tc5Var.getY() + (pc5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / ge5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (yf5Var = this.K4) != null) {
                            yf5Var.invalidate();
                            tc5Var.invalidate();
                            yf5 yf5Var5 = this.K4;
                            yf5Var5.h = false;
                            yf5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (tc5Var.getX() + (pc5Var.getX() + cf5Var.getX())) - paddingLeft;
                        f = (tc5Var.getY() + (pc5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    yf5Var.invalidate();
                    tc5Var.invalidate();
                    yf5 yf5Var52 = this.K4;
                    yf5Var52.h = false;
                    yf5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (ge5Var.getX() + ef5Var.getX()) - paddingLeft;
                f = ((ge5Var.getY() + this.J4.getY()) + am.M(2.0f)) - paddingTop;
                i = 0;
                f2 = x2;
            }
            f3 = 1.0f;
            if (!this.A4) {
            }
        }
        final float f6 = f;
        final float f7 = f3;
        final int i2 = i;
        uc5 uc5Var = this.p4;
        if (z) {
            xc5 xc5Var = this.o4;
            xc5Var.setScaleX(f7);
            xc5Var.setScaleY(f7);
            xc5Var.setTranslationX(f2);
            xc5Var.setTranslationY(f6);
            uc5Var.setAlpha(0.0f);
        }
        vc5Var.N(i2, i2);
        if (this.V3) {
            zc5 zc5Var = this.Q3;
            if (z) {
                zc5Var.setAlpha(0.0f);
            }
            zr8.s(zc5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        zr8.s(uc5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (yf5Var3 = this.K4) != null) {
            yf5Var3.h = false;
            yf5Var3.j(true);
            if (vc5Var.E0.k(vc5Var.getCurrentItem()) != 0) {
                uf5 uf5Var = this.K4.a;
                uf5Var.F = false;
                c = 0;
                uf5Var.G = 0L;
                this.J4 = null;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ob5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        xe5 xe5Var = xe5.this;
                        xe5Var.S3 = floatValue;
                        xe5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        xc5 xc5Var2 = xe5Var.o4;
                        xc5Var2.setScaleX(f8);
                        xc5Var2.setScaleY(f8);
                        xc5Var2.setTranslationX((1.0f - xe5Var.S3) * f2);
                        xc5Var2.setTranslationY((1.0f - xe5Var.S3) * f6);
                        if (!xe5Var.V3) {
                            xe5Var.H4.setAlpha((int) (xe5Var.S3 * 100.0f));
                        }
                        yf5 yf5Var6 = xe5Var.K4;
                        if (yf5Var6 != null) {
                            yf5Var6.a.setRoundCorners((1.0f - xe5Var.S3) * am.M(8.0f));
                        }
                        xc5Var2.invalidate();
                        xe5Var.b.invalidate();
                        vc5 vc5Var2 = xe5Var.h1;
                        int i3 = (int) ((1.0f - xe5Var.S3) * i2);
                        vc5Var2.N(i3, i3);
                    }
                });
                this.O4 = ru7.f(this.j1.a).p(new int[]{ru7.d0, ru7.a2, ru7.C}, this.O4, true);
                yf5Var2 = this.J4 != null ? this.K4 : null;
                if (yf5Var2 != null) {
                    yf5Var2.f = true;
                }
                ofFloat.addListener(new mx((Object) this, (Object) yf5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(r63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(r63.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    uf5 uf5Var2 = this.K4.a;
                    if (uf5Var2.F) {
                        uf5Var2.H.add(ofFloat);
                    } else {
                        ofFloat.start();
                    }
                }
                D0();
            }
        }
        c = 0;
        if (z) {
        }
        float[] fArr2 = new float[2];
        fArr2[c] = f4;
        fArr2[1] = f5;
        ofFloat = ValueAnimator.ofFloat(fArr2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ob5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5 xe5Var = xe5.this;
                xe5Var.S3 = floatValue;
                xe5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                xc5 xc5Var2 = xe5Var.o4;
                xc5Var2.setScaleX(f8);
                xc5Var2.setScaleY(f8);
                xc5Var2.setTranslationX((1.0f - xe5Var.S3) * f2);
                xc5Var2.setTranslationY((1.0f - xe5Var.S3) * f6);
                if (!xe5Var.V3) {
                    xe5Var.H4.setAlpha((int) (xe5Var.S3 * 100.0f));
                }
                yf5 yf5Var6 = xe5Var.K4;
                if (yf5Var6 != null) {
                    yf5Var6.a.setRoundCorners((1.0f - xe5Var.S3) * am.M(8.0f));
                }
                xc5Var2.invalidate();
                xe5Var.b.invalidate();
                vc5 vc5Var2 = xe5Var.h1;
                int i3 = (int) ((1.0f - xe5Var.S3) * i2);
                vc5Var2.N(i3, i3);
            }
        });
        this.O4 = ru7.f(this.j1.a).p(new int[]{ru7.d0, ru7.a2, ru7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (yf5Var2 != null) {
        }
        ofFloat.addListener(new mx((Object) this, (Object) yf5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(r63.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        te2 te2Var = this.P2;
        if (te2Var == null || te2Var.b == null || (h = te2Var.h(te2Var.a)) == null) {
            return;
        }
        te2 te2Var2 = this.P2;
        long j = te2Var2.b.id;
        TLRPC.Peer peer = te2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? fi3.n(peer) : djc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        ge5 ge5Var = this.F1;
        if (ge5Var.getVisibility() == 0) {
            am.Y3(ge5Var);
        }
        pc5 pc5Var = this.a4;
        if (pc5Var.getVisibility() == 0) {
            am.Y3(pc5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        pd5 pd5Var = this.p2;
        if (pd5Var != null) {
            pd5Var.a(false, false);
            return;
        }
        if (this.U3) {
            O0(true);
        } else if (this.P3.b) {
            Q0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
        pd5 pd5Var = this.p2;
        if (pd5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        pd5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.add(this.j4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.I3 = i;
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        this.J3 = f;
        tc5 tc5Var = this.P3;
        float max = Math.max(f, tc5Var == null ? 0.0f : tc5Var.c);
        int i = jwb.Yg;
        int x0 = jwb.x0(null, i, false);
        int i2 = jwb.Vg;
        int T0 = am.T0(f, 1.0f, x0, jwb.x0(null, i2, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = am.T0(max, 1.0f, jwb.x0(null, i, false), jwb.x0(null, i2, false));
        int T02 = am.T0(f, 1.0f, jwb.x0(null, jwb.Zg, false), jwb.x0(null, jwb.ih, false));
        le5 le5Var = this.e2;
        if (le5Var != null) {
            le5Var.j = T02;
            vb vbVar = le5Var.g;
            if (vbVar != null) {
                vbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        ge5 ge5Var = this.F1;
        ge5Var.setGlowColor(T02);
        byte b = this.v3;
        if (b == 3 || c1(b)) {
            this.r1.invalidate();
        }
        View view = this.v4;
        if (view != null) {
            int i3 = this.K3;
            int[] iArr = this.y4;
            iArr[0] = i3;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.x4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.x4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.w4.setBackgroundColor(iArr[0]);
        }
        int T03 = am.T0(f, 1.0f, jwb.x0(null, jwb.sh, false), jwb.x0(null, jwb.th, false));
        this.p1.a(T03, T03);
        int T04 = am.T0(f, 1.0f, jwb.x0(null, jwb.ah, false), jwb.x0(null, jwb.dh, false));
        int T05 = am.T0(f, 1.0f, jwb.x0(null, jwb.bh, false), jwb.x0(null, jwb.gh, false));
        int w0 = jwb.w0(jwb.Di, this.H0);
        int childCount = ge5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = ge5Var.getChildAt(i4);
            if (childAt instanceof gh5) {
                gh5 gh5Var = (gh5) childAt;
                if (b1()) {
                    gh5Var.a(w0, w0);
                } else {
                    gh5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof mh5;
                rd5 rd5Var = this.D1;
                if (z) {
                    ((mh5) childAt).f(rd5Var.getTag() != null ? jwb.gh : jwb.bh, T05);
                } else if (childAt instanceof ff5) {
                    ((ff5) childAt).a(rd5Var.getTag() != null ? jwb.gh : jwb.bh, T05);
                }
            }
        }
        this.b.invalidate();
        ge5Var.invalidate();
        this.c.invalidate();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            gc5 gc5Var = this.k1;
            gc5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            gc5Var.invalidate();
        }
        if (i == 3) {
            K0();
            J0();
            L0();
            G0();
            this.b.invalidate();
        }
        if (i == 4) {
            J0();
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        te2 te2Var = this.P2;
        togglegroupcallsettings.call = te2Var.h(te2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        cr3 cr3Var = Utilities.d;
        Objects.requireNonNull(cr3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ng2(cr3Var, b), new ub5(this, b));
    }

    public final void r1(float f) {
        ge5 ge5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        zf9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        te2 te2Var = this.P2;
        if (te2Var == null || (ge5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(ca7.C1(this.q2))) == null) {
            return;
        }
        tc5 tc5Var = this.P3;
        if (tc5Var.b) {
            int i = 0;
            while (true) {
                pc5 pc5Var = this.a4;
                if (i >= pc5Var.getChildCount()) {
                    break;
                }
                cf5 cf5Var = (cf5) pc5Var.getChildAt(i);
                if (ca7.C1(cf5Var.getParticipant().peer) == ca7.C1(groupCallParticipant.peer)) {
                    cf5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = ge5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof mh5) {
                    ((mh5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        tc5Var.i(groupCallParticipant, f * 15.0f);
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.R4 = i;
        this.S4 = i2;
        this.T4 = i3;
        this.U4 = i4;
        this.V4 = i5;
        this.W4 = i6;
        this.X4 = i7;
        this.Y4 = i8;
        this.Z4 = i9;
        this.a5 = i10;
        this.b5 = i11;
        this.c5 = i12;
        this.d5 = i13;
        this.e5 = i14;
        this.f5 = i15;
        this.g5 = i16;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - am.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        tc5 tc5Var = this.P3;
        nc5 nc5Var = this.U2;
        kc5 kc5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - am.M(14.0f))));
            i = (int) (am.M(am.R1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float h = kq1.h(min, 0.1f, 1.2f, 1.0f);
            kc5Var.setScaleX(Math.max(0.9f, h));
            kc5Var.setScaleY(Math.max(0.9f, h));
            float f3 = 1.0f - (min * 1.2f);
            kc5Var.setAlpha((1.0f - tc5Var.c) * Math.max(0.0f, f3));
            nc5Var.setScaleX(Math.max(0.9f, h));
            nc5Var.setScaleY(Math.max(0.9f, h));
            nc5Var.setAlpha((1.0f - tc5Var.c) * Math.max(0.0f, f3));
        } else {
            kc5Var.setScaleX(1.0f);
            kc5Var.setScaleY(1.0f);
            kc5Var.setAlpha(1.0f - tc5Var.c);
            nc5Var.setScaleX(1.0f);
            nc5Var.setScaleY(1.0f);
            nc5Var.setAlpha(1.0f - tc5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(am.M(4.0f), (f - am.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(am.M(4.0f), (f - am.M(44.0f)) - f4));
        md5 md5Var = this.G1;
        if (md5Var != null) {
            md5Var.setTranslationY(Math.max(am.M(4.0f), (f - am.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (ve2.w(2, r35.O2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0313, code lost:
    
        if (r12 == (-U0())) goto L101;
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
    public final boolean v1(View view) {
        mh5 mh5Var;
        ve5 ve5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        vs5 m;
        vs5 m2;
        boolean z2;
        ie5 ie5Var;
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
        if (!this.M1.k() && getContext() != null) {
            if (this.N4 || this.U3) {
                O0(true);
                return false;
            }
            be5 be5Var = this.Q4;
            if (be5Var != null) {
                be5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof ef5) {
                ef5 ef5Var = (ef5) view;
                if (ef5Var.getParticipant() != this.P2.z) {
                    mh5Var = new mh5(ef5Var.getContext());
                    mh5Var.e(this.j1, ef5Var.getParticipant().a, this.P2, ca7.C1(this.q2), null, false);
                    nm nmVar = mh5Var.s;
                    if (nmVar != null) {
                        nmVar.f();
                    }
                    this.M4 = false;
                    this.J4 = ef5Var;
                    this.K4 = ef5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(mh5Var, b1f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (mh5Var != null) {
                        boolean z4 = (q5 || r5 || am.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = mh5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new zq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new mb5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            ae5 ae5Var = new ae5(getContext(), linearLayout, linearLayout2);
                            ae5Var.setMinimumWidth(am.M(240.0f));
                            ae5Var.setOrientation(1);
                            boolean z5 = z4;
                            int T0 = am.T0(this.J3, 1.0f, jwb.x0(null, jwb.Zg, false), jwb.x0(null, jwb.ih, false));
                            if (linearLayout2 == null || mh5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                ve5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                ae5Var.addView(linearLayout2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                ve5Var = new ve5(this, getContext(), participant);
                                linearLayout2.addView(ve5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(am.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            ae5Var.addView(linearLayout, b1f.k(0.0f, ve5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            id idVar = new id(getContext(), ae5Var);
                            idVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(idVar, b1f.c(-2.0f, -2));
                            long C1 = ca7.C1(participant.peer);
                            ve5 ve5Var2 = ve5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof TLRPC.TL_peerUser;
                            k5 k5Var = this.j1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (ve2.T(this.O2)) {
                                li7 s1 = li7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                vn6 vn6Var = (vn6) s1.s1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = vn6Var == null ? null : (TLRPC.ChannelParticipant) vn6Var.f(j2);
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
                                TLRPC.ChatFull N0 = li7.s1(k5Var.a).N0(U0());
                                if (N0 != null && (chatParticipants = N0.participants) != null) {
                                    int size = chatParticipants.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i5);
                                        TLRPC.ChatFull chatFull = N0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            N0 = chatFull;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (mh5Var.c()) {
                                if (b1() && mh5Var.L) {
                                    str = null;
                                    j10.s(null, 2131742965, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(jh6.M0(mh5Var.b.getImageReceiver().E() ? 2131743076 : 2131742813, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743078;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742988;
                                    }
                                    arrayList.add(jh6.M0(i4, str3));
                                } else {
                                    arrayList.add(jh6.M0(TextUtils.isEmpty(str4) ? 2131743077 : 2131742987, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131742986;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742985;
                                }
                                arrayList.add(jh6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        j10.t(null, 2131742889, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    j10.t(null, 2131742930, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(jh6.M0(2131742971, null));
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
                                    if (j3 != 0 && !ve2.m0(this.a, j3)) {
                                        j10.s(null, 2131742924, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            te2 te2Var = this.P2;
                                            if (te2Var != null && (groupCall = te2Var.b) != null && groupCall.creator) {
                                                j10.s(null, 2131742882, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                j10.s(null, 2131742922, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    j10.t(null, 2131742889, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    j10.t(null, 2131742929, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !ve2.m0(this.a, j4)) {
                                        j10.t(null, 2131742924, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                j10.t(null, 2131742923, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = jwb.Wg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(jwb.x0(null, i8, false), jwb.x0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = jwb.kh;
                                    c8Var.d(jwb.x0(null, i9, false), jwb.x0(null, i9, false));
                                }
                                c8Var.setSelectorColor(jwb.x0(r52, jwb.Tg, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new cg((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            idVar.addView(ae5Var, b1f.x(-2, -2, 51));
                            ge5 ge5Var = this.F1;
                            ge5Var.G0();
                            this.N1.X = false;
                            this.I4 = mh5Var;
                            mh5Var.setAboutVisible(true);
                            this.b.invalidate();
                            ge5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = li7.s1(i10).X1(Long.valueOf(C1));
                                m = vs5.m(i11, 0, X1);
                                m2 = vs5.m(i11, 1, X1);
                                j = C1;
                                if (li7.s1(this.a).Y1(j) == null) {
                                    li7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = li7.s1(i12).M0(Long.valueOf(-j));
                                m = vs5.m(i13, 0, M0);
                                m2 = vs5.m(i13, 1, M0);
                            }
                            yf5 yf5Var = this.K4;
                            boolean z7 = yf5Var != null && yf5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    lf0 avatarImageView = this.I4.getAvatarImageView();
                                    vc5 vc5Var = this.h1;
                                    vc5Var.setParentAvatarImage(avatarImageView);
                                    vc5Var.setHasActiveVideo(z7);
                                    vc5Var.M(j, true);
                                    vc5Var.setCreateThumbFromParent(true);
                                    vc5Var.H(null, m, m2, true);
                                    yf5 yf5Var2 = this.K4;
                                    if (yf5Var2 != null) {
                                        yf5Var2.h = true;
                                        yf5Var2.j(true);
                                    }
                                    if (ca7.C1(this.q2) == j && this.W3 != null && (ie5Var = this.X3) != null && (fileLocation = ie5Var.c) != null) {
                                        vc5Var.A(ie5Var.d, vs5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, b1f.c(-2.0f, -2));
                                this.V3 = true;
                                zc5 zc5Var = this.Q3;
                                if (zc5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - am.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -am.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(vo2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -am.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / ru7.J2));
                                    zc5Var.setBackground(new BitmapDrawable(createBitmap));
                                    zc5Var.setAlpha(0.0f);
                                    zc5Var.setVisibility(0);
                                    zc5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (ve5Var2 != null) {
                                    ve5Var2.invalidate();
                                }
                                n1(z8, mh5Var);
                                cf5 cf5Var = this.L4;
                                if (cf5Var != null) {
                                    cf5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            be5 be5Var2 = new be5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = be5Var2;
                            be5Var2.e = true;
                            be5Var2.c = (short) 220;
                            be5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            cf5 cf5Var2 = this.L4;
                            if (cf5Var2 != null) {
                                boolean z9 = q5;
                                tc5 tc5Var = this.P3;
                                pc5 pc5Var = this.a4;
                                if (z9) {
                                    x = am.M(32.0f) + (((int) (tc5Var.getX() + (pc5Var.getX() + cf5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (tc5Var.getY() + (pc5Var.getY() + this.L4.getY()))) - am.M(6.0f);
                                } else {
                                    int x2 = ((int) (tc5Var.getX() + (pc5Var.getX() + cf5Var2.getX()))) - am.M(14.0f);
                                    y = (int) ((tc5Var.getY() + (pc5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((ge5Var.getX() + ge5Var.getMeasuredWidth()) + am.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = mh5Var.getY() + ge5Var.getY();
                                    measuredHeight = mh5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + ge5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) ge5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(ge5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, so.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof cf5) {
                    cf5 cf5Var3 = (cf5) view;
                    if (cf5Var3.getParticipant() != this.P2.z.a) {
                        mh5Var = new mh5(cf5Var3.getContext());
                        mh5Var.e(this.j1, cf5Var3.getParticipant(), this.P2, ca7.C1(this.q2), null, false);
                        nm nmVar2 = mh5Var.s;
                        if (nmVar2 != null) {
                            nmVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = cf5Var3;
                        yf5 renderer = cf5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(mh5Var, b1f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    mh5Var = (mh5) view;
                    this.M4 = true;
                }
                if (mh5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            yl5 yl5Var = new yl5(8, null, getContext(), true);
            this.b2 = yl5Var;
            yl5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, b1f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ve2.W(this.O2);
            yl5 yl5Var2 = this.b2;
            if (W) {
                yl5Var2.setText(jh6.M0(2131743036, null));
            } else {
                yl5Var2.setText(jh6.M0(2131742918, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-am.m);
        this.b2.c(view);
    }

    public final void x1() {
        te2 te2Var = this.P2;
        if (te2Var == null || te2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        te2 te2Var2 = this.P2;
        togglegroupcallsettings.call = te2Var2.h(te2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        cr3 cr3Var = Utilities.d;
        Objects.requireNonNull(cr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ng2(cr3Var, (byte) 0), new ub5(this, (byte) 1));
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
    public final void y0(boolean z) {
        ge5 ge5Var;
        se5 se5Var;
        tc5 tc5Var;
        ge5 ge5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        ge5 ge5Var3;
        tc5 tc5Var2;
        boolean z3;
        pc5 pc5Var;
        ?? r0;
        ?? r8;
        te2 te2Var;
        boolean z4;
        ue2 ue2Var;
        ue2 ue2Var2;
        zf9 H;
        dd3 dd3Var;
        xe5 xe5Var = this;
        se5 se5Var2 = xe5Var.E1;
        tc5 tc5Var3 = xe5Var.P3;
        if (tc5Var3 == null || (ge5Var = xe5Var.F1) == null || xe5Var.P2 == null || xe5Var.h2) {
            return;
        }
        if (tc5Var3.b) {
            tc5Var3.setVisibleParticipant(true);
        }
        long C1 = ca7.C1(xe5Var.P2.J);
        if (C1 != ca7.C1(xe5Var.q2) && xe5Var.P2.d.f(C1) != null) {
            xe5Var.q2 = xe5Var.P2.J;
        }
        int childCount = ge5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = ge5Var.getChildAt(i8);
            zf9 H2 = ge5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = xe5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(xe5Var.P2.f);
        } else if (tc5Var3.b) {
            arrayList3.addAll(xe5Var.P2.f);
            ue2 ue2Var3 = tc5Var3.e;
            if (ue2Var3 != null) {
                arrayList3.remove(ue2Var3);
            }
        }
        if (ge5Var.getItemAnimator() != null && !z) {
            ge5Var.setItemAnimator(null);
        } else if (ge5Var.getItemAnimator() == null && z) {
            ge5Var.setItemAnimator(xe5Var.M1);
        }
        try {
            dd3Var = new dd3((Object) se5Var2, (byte) 12);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    se5Var = se5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                se5Var = se5Var2;
                ge5Var2 = ge5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                tc5Var = tc5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            se5Var = se5Var2;
            tc5Var = tc5Var3;
            ge5Var2 = ge5Var;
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
                        tc5Var = tc5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        tc5Var = tc5Var3;
                    }
                    try {
                        ge5Var2 = ge5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        xe5Var = this;
                                        se5Var = se5Var2;
                                        try {
                                            xe5Var.s1(se5Var2.L, se5Var2.x, se5Var2.d, se5Var2.e, se5Var2.f, se5Var2.h, se5Var2.n, se5Var2.r, se5Var2.s, se5Var2.w, se5Var2.H, se5Var2.I, se5Var2.J, se5Var2.K, se5Var2.y, se5Var2.E);
                                            se5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            m58.a(xe5Var.h5, true).b(dd3Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            lf4.g(e, z2);
                                            se5Var.f();
                                            ArrayList arrayList4 = xe5Var.P2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = xe5Var.t2;
                                            arrayList5.clear();
                                            arrayList5.addAll(xe5Var.P2.g);
                                            ArrayList arrayList6 = xe5Var.u2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = xe5Var.v2;
                                            arrayList7.clear();
                                            arrayList7.addAll(xe5Var.P2.j);
                                            ArrayList arrayList8 = xe5Var.w2;
                                            arrayList8.clear();
                                            arrayList8.addAll(xe5Var.P2.m);
                                            ArrayList arrayList9 = xe5Var.x2;
                                            arrayList9.clear();
                                            arrayList9.addAll(xe5Var.P2.l);
                                            se5 se5Var3 = se5Var;
                                            xe5Var.y2 = se5Var3.G;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                ge5Var3 = ge5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                ge5Var2 = ge5Var3;
                                            }
                                            boolean c = tc5Var.c();
                                            tc5Var2 = tc5Var;
                                            if (tc5Var2.b) {
                                            }
                                            z3 = false;
                                            df5 df5Var = xe5Var.d4;
                                            pc5Var = xe5Var.a4;
                                            df5Var.G(pc5Var, z2);
                                            if (pc5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (ge5Var3.getVisibility() == 0) {
                                            }
                                            r0 = xe5Var.O3;
                                            r0.clear();
                                            r0.addAll(xe5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            te2Var = xe5Var.P2;
                                            if (te2Var != null) {
                                            }
                                            te2 te2Var2 = xe5Var.P2;
                                            if (te2Var2 != null) {
                                            }
                                            xe5Var.n5.a(z4, z);
                                            if (z4 == xe5Var.u4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        xe5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        se5Var = se5Var2;
                                        lf4.g(e, z2);
                                        se5Var.f();
                                        ArrayList arrayList42 = xe5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = xe5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(xe5Var.P2.g);
                                        ArrayList arrayList62 = xe5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = xe5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(xe5Var.P2.j);
                                        ArrayList arrayList82 = xe5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(xe5Var.P2.m);
                                        ArrayList arrayList92 = xe5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(xe5Var.P2.l);
                                        se5 se5Var32 = se5Var;
                                        xe5Var.y2 = se5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            ge5Var3 = ge5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            ge5Var2 = ge5Var3;
                                        }
                                        boolean c2 = tc5Var.c();
                                        tc5Var2 = tc5Var;
                                        if (tc5Var2.b) {
                                        }
                                        z3 = false;
                                        df5 df5Var2 = xe5Var.d4;
                                        pc5Var = xe5Var.a4;
                                        df5Var2.G(pc5Var, z2);
                                        if (pc5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (ge5Var3.getVisibility() == 0) {
                                        }
                                        r0 = xe5Var.O3;
                                        r0.clear();
                                        r0.addAll(xe5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        te2Var = xe5Var.P2;
                                        if (te2Var != null) {
                                        }
                                        te2 te2Var22 = xe5Var.P2;
                                        if (te2Var22 != null) {
                                        }
                                        xe5Var.n5.a(z4, z);
                                        if (z4 == xe5Var.u4) {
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
                            se5Var = se5Var2;
                            lf4.g(e, z2);
                            se5Var.f();
                            ArrayList arrayList422 = xe5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = xe5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(xe5Var.P2.g);
                            ArrayList arrayList622 = xe5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = xe5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(xe5Var.P2.j);
                            ArrayList arrayList822 = xe5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(xe5Var.P2.m);
                            ArrayList arrayList922 = xe5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(xe5Var.P2.l);
                            se5 se5Var322 = se5Var;
                            xe5Var.y2 = se5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                ge5Var3 = ge5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                ge5Var2 = ge5Var3;
                            }
                            boolean c22 = tc5Var.c();
                            tc5Var2 = tc5Var;
                            if (tc5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                df5 df5Var22 = xe5Var.d4;
                                pc5Var = xe5Var.a4;
                                df5Var22.G(pc5Var, z2);
                                if (pc5Var.getVisibility() == 0) {
                                }
                                if (r5) {
                                }
                                if (ge5Var3.getVisibility() == 0) {
                                }
                                r0 = xe5Var.O3;
                                r0.clear();
                                r0.addAll(xe5Var.N3);
                                while (r8 < r0.size()) {
                                }
                                te2Var = xe5Var.P2;
                                if (te2Var != null) {
                                }
                                te2 te2Var222 = xe5Var.P2;
                                if (te2Var222 != null) {
                                }
                                xe5Var.n5.a(z4, z);
                                if (z4 == xe5Var.u4) {
                                }
                            }
                            z3 = false;
                            df5 df5Var222 = xe5Var.d4;
                            pc5Var = xe5Var.a4;
                            df5Var222.G(pc5Var, z2);
                            if (pc5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (ge5Var3.getVisibility() == 0) {
                            }
                            r0 = xe5Var.O3;
                            r0.clear();
                            r0.addAll(xe5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            te2Var = xe5Var.P2;
                            if (te2Var != null) {
                            }
                            te2 te2Var2222 = xe5Var.P2;
                            if (te2Var2222 != null) {
                            }
                            xe5Var.n5.a(z4, z);
                            if (z4 == xe5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        ge5Var2 = ge5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        se5Var = se5Var2;
                        lf4.g(e, z2);
                        se5Var.f();
                        ArrayList arrayList4222 = xe5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = xe5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(xe5Var.P2.g);
                        ArrayList arrayList6222 = xe5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = xe5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(xe5Var.P2.j);
                        ArrayList arrayList8222 = xe5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(xe5Var.P2.m);
                        ArrayList arrayList9222 = xe5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(xe5Var.P2.l);
                        se5 se5Var3222 = se5Var;
                        xe5Var.y2 = se5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            ge5Var3 = ge5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            ge5Var2 = ge5Var3;
                        }
                        boolean c222 = tc5Var.c();
                        tc5Var2 = tc5Var;
                        if (tc5Var2.b) {
                        }
                        z3 = false;
                        df5 df5Var2222 = xe5Var.d4;
                        pc5Var = xe5Var.a4;
                        df5Var2222.G(pc5Var, z2);
                        if (pc5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (ge5Var3.getVisibility() == 0) {
                        }
                        r0 = xe5Var.O3;
                        r0.clear();
                        r0.addAll(xe5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        te2Var = xe5Var.P2;
                        if (te2Var != null) {
                        }
                        te2 te2Var22222 = xe5Var.P2;
                        if (te2Var22222 != null) {
                        }
                        xe5Var.n5.a(z4, z);
                        if (z4 == xe5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    tc5Var = tc5Var3;
                    ge5Var2 = ge5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                se5Var = se5Var2;
                arrayList = arrayList3;
                i2 = i7;
                tc5Var = tc5Var3;
                ge5Var2 = ge5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            se5Var = se5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            tc5Var = tc5Var3;
            ge5Var2 = ge5Var;
            lf4.g(e, z2);
            se5Var.f();
            ArrayList arrayList42222 = xe5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = xe5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(xe5Var.P2.g);
            ArrayList arrayList62222 = xe5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = xe5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(xe5Var.P2.j);
            ArrayList arrayList82222 = xe5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(xe5Var.P2.m);
            ArrayList arrayList92222 = xe5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(xe5Var.P2.l);
            se5 se5Var32222 = se5Var;
            xe5Var.y2 = se5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                ge5Var3 = ge5Var2;
                if (i5 < i4) {
                }
                i5++;
                ge5Var2 = ge5Var3;
            }
            boolean c2222 = tc5Var.c();
            tc5Var2 = tc5Var;
            if (tc5Var2.b) {
            }
            z3 = false;
            df5 df5Var22222 = xe5Var.d4;
            pc5Var = xe5Var.a4;
            df5Var22222.G(pc5Var, z2);
            if (pc5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (ge5Var3.getVisibility() == 0) {
            }
            r0 = xe5Var.O3;
            r0.clear();
            r0.addAll(xe5Var.N3);
            while (r8 < r0.size()) {
            }
            te2Var = xe5Var.P2;
            if (te2Var != null) {
            }
            te2 te2Var222222 = xe5Var.P2;
            if (te2Var222222 != null) {
            }
            xe5Var.n5.a(z4, z);
            if (z4 == xe5Var.u4) {
            }
        }
        ArrayList arrayList422222 = xe5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            xe5Var.N1.g1(i2, view.getTop() - ge5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = xe5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(xe5Var.P2.g);
        ArrayList arrayList622222 = xe5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = xe5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(xe5Var.P2.j);
        ArrayList arrayList822222 = xe5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(xe5Var.P2.m);
        ArrayList arrayList922222 = xe5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(xe5Var.P2.l);
        se5 se5Var322222 = se5Var;
        xe5Var.y2 = se5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            ge5Var3 = ge5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = ge5Var3.getChildAt(i5);
            if (((childAt2 instanceof mh5) || (childAt2 instanceof ff5)) && (H = ge5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof mh5) {
                    ((mh5) childAt2).setDrawDivider(H.b() != se5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((ff5) childAt2).setDrawDivider(H.b() != se5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            ge5Var2 = ge5Var3;
        }
        boolean c22222 = tc5Var.c();
        tc5Var2 = tc5Var;
        if (tc5Var2.b && (ue2Var2 = tc5Var2.e) != null && !te2.E(ue2Var2.a, ue2Var2.b, xe5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                xe5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                xe5Var.Q0((ue2) arrayList2.get(0));
            }
            df5 df5Var222222 = xe5Var.d4;
            pc5Var = xe5Var.a4;
            df5Var222222.G(pc5Var, z2);
            if (pc5Var.getVisibility() == 0) {
                am.Y3(pc5Var);
            }
            if (r5) {
                xe5Var.c4.I(xe5Var.b4, z2);
            }
            if (ge5Var3.getVisibility() == 0) {
                am.Y3(ge5Var3);
            }
            r0 = xe5Var.O3;
            r0.clear();
            r0.addAll(xe5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((yf5) r0.get(r8)).j(z2);
            }
            te2Var = xe5Var.P2;
            if (te2Var != null && tc5Var2.b && (ue2Var = tc5Var2.e) != null) {
                te2Var.d.f(ca7.C1(ue2Var.a.peer));
            }
            te2 te2Var2222222 = xe5Var.P2;
            z4 = (te2Var2222222 != null || te2Var2222222.f.isEmpty()) ? z3 : z2;
            xe5Var.n5.a(z4, z);
            if (z4 == xe5Var.u4) {
                xe5Var.u4 = z4;
                if (r5) {
                    xe5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        df5 df5Var2222222 = xe5Var.d4;
        pc5Var = xe5Var.a4;
        df5Var2222222.G(pc5Var, z2);
        if (pc5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (ge5Var3.getVisibility() == 0) {
        }
        r0 = xe5Var.O3;
        r0.clear();
        r0.addAll(xe5Var.N3);
        while (r8 < r0.size()) {
        }
        te2Var = xe5Var.P2;
        if (te2Var != null) {
            te2Var.d.f(ca7.C1(ue2Var.a.peer));
        }
        te2 te2Var22222222 = xe5Var.P2;
        if (te2Var22222222 != null) {
        }
        xe5Var.n5.a(z4, z);
        if (z4 == xe5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        te2 te2Var = this.P2;
        suc sucVar = this.q1;
        suc sucVar2 = this.m1;
        suc sucVar3 = this.o1;
        suc sucVar4 = this.l1;
        suc sucVar5 = this.n1;
        suc sucVar6 = this.p1;
        suc sucVar7 = this.r1;
        gc5 gc5Var = this.k1;
        boolean z7 = false;
        if (te2Var == null || te2Var.k()) {
            gc5Var.c(sucVar7, this.K2 > 0.1f, z);
            gc5Var.c(sucVar6, this.K2 > 0.1f, z);
            gc5Var.c(sucVar3, this.K2 > 0.1f, z);
            gc5Var.c(sucVar5, false, z);
            gc5Var.c(sucVar4, false, z);
            gc5Var.c(sucVar2, false, z);
            gc5Var.c(sucVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
        Boolean bool = this.i5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            TLRPC.GroupCall groupCall = this.P2.b;
            z2 = groupCall != null && groupCall.messages_enabled;
        }
        if ((z9 || !this.P2.c()) && !z8) {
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
        if (q5) {
            z5 = false;
        } else {
            z7 = z6;
        }
        gc5Var.c(sucVar7, true, z);
        gc5Var.c(sucVar6, true, z);
        gc5Var.c(sucVar5, z4, z);
        gc5Var.c(sucVar4, z7, z);
        gc5Var.c(sucVar3, z3, z);
        gc5Var.c(sucVar2, z5, z);
        gc5Var.c(sucVar, z2, z);
    }

    public final void z0(ef5 ef5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (ef5Var.getRenderer() != null) {
                ef5Var.getRenderer().setPrimaryView(null);
                ef5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (ef5Var.getRenderer() == null) {
            ef5Var.setRenderer(yf5.c(this.N3, this.P3, ef5Var, null, null, ef5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        te2 te2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        te2 te2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (te2Var2 == null || te2Var2.k()) {
            this.Y2.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.P2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M0 = li7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = ve2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (y || (((!ve2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (ve2.t0(this.O2) || ve2.y(3, this.O2))) || (ve2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ve2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        te2 te2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (te2Var3 == null || (groupCall2 = te2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ca7.C1(this.q2));
        te2 te2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (te2Var4 == null || te2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(uma.D0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(jh6.M0(uma.D0 ? 2131742851 : 2131742852, null));
        te2 te2Var5 = this.P2;
        int i = (te2Var5 == null || te2Var5.k() || !DictationAsr.N()) ? 8 : 0;
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i);
        boolean a = me6.a();
        this.f3.a(a, false);
        c8Var5.setSubtext(jh6.M0(a ? 2131744886 : 2131744887, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (!this.P2.c() || this.P2.k()) {
                c8Var9.setVisibility(8);
            } else {
                c8Var9.setVisibility(0);
            }
            t7Var2.setVisibility(8);
            boolean z = this.P2.w;
            te5 te5Var = this.S2;
            te5Var.f = z;
            te5Var.d = 1.0f;
            te5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            lb5 lb5Var = this.t3;
            if (z2) {
                if (lb5Var == null) {
                    lb5 lb5Var2 = new lb5(this, (byte) 6);
                    this.t3 = lb5Var2;
                    am.g3(lb5Var2, 1000L);
                }
                c8Var8.setText(jh6.M0(2131742894, null));
            } else {
                if (lb5Var != null) {
                    am.r(lb5Var);
                    this.t3 = null;
                }
                c8Var8.setText(jh6.M0(2131742919, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(jh6.M0(2131743007, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(jh6.M0(2131743005, null), R.drawable.msg_screencast_off, null);
            }
            D1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.P2.c() || z4) || this.P2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(jh6.M0(2131743005, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(jh6.M0(2131743005, null));
            } else {
                c8Var9.k(jh6.M0(2131743007, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(jh6.M0(2131743007, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.Q(4, (b1() && ((te2Var = this.P2) == null || (groupCall = te2Var.b) == null || !groupCall.creator)) ? false : true);
        this.c3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.Q2) || d1() || this.q2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long C1 = ca7.C1(this.q2);
            boolean D = fi3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? li7.s1(i2).X1(Long.valueOf(C1)) : li7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || ve2.W(chat3) || !d1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != am.M(96.0f)) {
            layoutParams.rightMargin = am.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(am.M(48.0f) << 1);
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

    @Override // za4
    public final void I(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
