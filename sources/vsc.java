// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.EncryptionKeyEmojifier;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vsc implements VoIPService.StateListener, nu7 {
    public static vsc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public nt5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public muc G;
    public boolean G0;
    public usc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public itc M0;
    public yjc N;
    public fvc N0;
    public xwb O;
    public fvc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public b64 V;
    public float V0;
    public float W0;
    public float X0;
    public rsc Y;
    public float Y0;
    public dsc Z;
    public float Z0;
    public final int a;
    public dsc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public lvb c0;
    public float c1;
    public final TLRPC.User d;
    public puc d0;
    public int d1;
    public nvc e;
    public puc e0;
    public int e1;
    public nvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public nvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public src j0;
    public boolean j1;
    public puc k1;
    public boolean l1;
    public boolean m0;
    public ssc n;
    public boolean n0;
    public psc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public qsc s;
    public boolean s0;
    public float t0;
    public osc u0;
    public int v0;
    public evc w;
    public AccessibilityManager w0;
    public bvc x;
    public gvc y;
    public boolean z0;
    public final rrc r = new rrc();
    public final lf0[] W = new lf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final po L0 = new po((int[]) null);
    public final pmb Q0 = new pmb(this, 19);
    public final gsc S0 = new gsc(this, 12);
    public final gsc T0 = new gsc(this, 13);
    public float f1 = 1.0f;

    public vsc(int i) {
        this.a = i;
        this.c = li7.s1(i).X1(Long.valueOf(djc.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.q0 = -1;
        this.p0 = sharedState.getCallState();
        ru7.e().b(this, ru7.T4);
        ru7.f(i).b(this, ru7.R4);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.F2);
        ru7.e().b(this, ru7.L5);
    }

    public static void h(int[] iArr, int i) {
        vsc vscVar = m1;
        if (vscVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    vscVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    vscVar.i(new fta((byte) 13));
                } else if (!vscVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    gtc.h(vscVar.b, new gsc(vscVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    vscVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    vscVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        vsc vscVar = m1;
        if (vscVar != null && vscVar.u0.getParent() == null) {
            vsc vscVar2 = m1;
            if (vscVar2 != null) {
                vscVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                osc oscVar = m1.u0;
                if (oscVar != null) {
                    oscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = mtc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        vsc vscVar3 = new vsc(i);
        vscVar3.b = activity;
        m1 = vscVar3;
        osc oscVar2 = new osc(activity, !z, vscVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        oscVar2.setLockOnScreen(m1.J0);
        vscVar3.u0 = oscVar2;
        fsc fscVar = new fsc(vscVar3, (byte) 3);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(oscVar2, fscVar);
        ((WindowManager) activity.getSystemService("window")).addView(oscVar2, yuc.a());
        vscVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        vscVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        qsc qscVar = new qsc(vscVar3, activity);
        qscVar.setClipToPadding(false);
        qscVar.setClipChildren(false);
        qscVar.setBackgroundColor(-16777216);
        vscVar3.x();
        vscVar3.s = qscVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        rrc rrcVar = vscVar3.r;
        vscVar3.w = new evc(activity, z2, rrcVar);
        puc pucVar = new puc(activity, false, true, false, false);
        vscVar3.d0 = pucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        pucVar.d.setScalingType(scalingType);
        vscVar3.d0.d.setEnableHardwareScaler(true);
        vscVar3.d0.d.setRotateTextureWithScreen(true);
        vscVar3.d0.b0 = (byte) 1;
        qscVar.addView(vscVar3.w, b1f.c(-1.0f, -1));
        TLRPC.User user = vscVar3.d;
        bvc bvcVar = new bvc(activity, user, rrcVar);
        vscVar3.x = bvcVar;
        qscVar.addView(bvcVar, b1f.c(-1.0f, -1));
        gvc gvcVar = new gvc(activity);
        byte b = 2;
        if (ae6.e(512)) {
            int i2 = jwb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                gvcVar.a = new awa(0);
            }
        }
        vscVar3.y = gvcVar;
        qscVar.addView(gvcVar, b1f.c(220.0f, -1));
        qscVar.addView(vscVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new gf0(orientation, new int[]{-14994098, -14328963}).f(xhd.M0(1), new iyb(vscVar3, (byte) 1), 0L);
        dsc dscVar = new dsc(activity);
        vscVar3.Z = dscVar;
        dscVar.setDelegate(new fsc(vscVar3, b));
        vscVar3.Z.d(1.0f, 1.0f);
        vscVar3.b0 = true;
        puc pucVar2 = new puc(activity, true, false);
        vscVar3.e0 = pucVar2;
        pucVar2.d.setIsCamera(true);
        vscVar3.e0.d.setUseCameraRotation(true);
        vscVar3.Z.setOnTapListener(new hsc(vscVar3, (byte) 1));
        vscVar3.e0.d.setMirror(true);
        vscVar3.Z.addView(vscVar3.e0);
        dsc dscVar2 = new dsc(activity);
        vscVar3.a0 = dscVar2;
        dscVar2.T = true;
        dscVar2.c(true, false);
        lvb lvbVar = new lvb(activity);
        vscVar3.c0 = lvbVar;
        lvbVar.setEnableHardwareScaler(true);
        vscVar3.c0.setIsCamera(false);
        vscVar3.c0.setFpsReduction(30.0f);
        vscVar3.c0.setScalingType(scalingType);
        vscVar3.a0.addView(vscVar3.c0, b1f.e(-1, -2, 17));
        vscVar3.a0.setOnTapListener(new hsc(vscVar3, b));
        vscVar3.a0.setVisibility(8);
        qscVar.addView(vscVar3.Z, b1f.c(-2.0f, -2));
        qscVar.addView(vscVar3.a0);
        View view = new View(activity);
        vscVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, vo2.o(-16777216, ru7.K1)}));
        qscVar.addView(vscVar3.h0, b1f.e(-1, ru7.p2, 80));
        View view2 = new View(activity);
        vscVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{vo2.o(-16777216, ru7.m1), 0}));
        qscVar.addView(vscVar3.i0, b1f.e(-1, ru7.p2, 48));
        xwb xwbVar = new xwb((byte) 21, activity, vscVar3);
        vscVar3.O = xwbVar;
        xwbVar.setOrientation(0);
        vscVar3.O.setPadding(0, 0, 0, am.M(30.0f));
        vscVar3.O.setClipToPadding(false);
        vscVar3.O.setContentDescription(jh6.M0(2131742873, null));
        vscVar3.O.setOnClickListener(new hsc(vscVar3, (byte) 3));
        vscVar3.Q = new v8(activity, rrcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        vscVar3.P = frameLayout;
        frameLayout.addView(vscVar3.Q, b1f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        vscVar3.P.setVisibility(8);
        vscVar3.P.setOnClickListener(new hsc(vscVar3, (byte) 4));
        h7 h7Var = new h7(activity, rrcVar);
        vscVar3.S = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        vscVar3.T = textView;
        textView.setText(jh6.M0(2131743062, null));
        vscVar3.T.setTextSize(1, 15.0f);
        vscVar3.T.setTypeface(am.o());
        vscVar3.T.setTextColor(-1);
        vscVar3.T.setGravity(17);
        ny0 ny0Var = new ny0((byte) 9, activity, vscVar3);
        vscVar3.U = ny0Var;
        ny0Var.setTextSize(1, 15.0f);
        vscVar3.U.setTextColor(-1);
        vscVar3.U.setGravity(17);
        vscVar3.U.setText(jh6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(rjc.k(user, true), vscVar3.U.getPaint(), am.M(300.0f), TextUtils.TruncateAt.END)));
        vscVar3.S.setVisibility(8);
        vscVar3.S.addView(vscVar3.T);
        vscVar3.S.addView(vscVar3.U, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        vscVar3.S.setPadding(am.M(18.0f), am.M(80.0f), am.M(18.0f), am.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            lf0 lf0Var = new lf0(activity);
            lf0[] lf0VarArr = vscVar3.W;
            lf0VarArr[i5] = lf0Var;
            lf0VarArr[i5].getImageReceiver().S0 = true;
            vscVar3.O.addView(lf0VarArr[i5], b1f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        rsc rscVar = new rsc(vscVar3, activity);
        vscVar3.Y = rscVar;
        rscVar.setOrientation(1);
        vscVar3.Y.setFocusable(true);
        vscVar3.Y.setFocusableInTouchMode(true);
        vscVar3.E = new nt5(activity);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        nt5 nt5Var = vscVar3.E;
        int i6 = vscVar3.a;
        nt5Var.b.n(vs5.m(i6, 0, user), null, zc0Var, user);
        vscVar3.E.setRoundRadius(am.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        vscVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        vscVar3.F.setText(ay3.m(px2.m(0, user.first_name, user.last_name), vscVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        vscVar3.F.setMaxLines(2);
        vscVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        vscVar3.F.setTextColor(-1);
        vscVar3.F.setGravity(1);
        vscVar3.F.setImportantForAccessibility(2);
        vscVar3.Y.addView(vscVar3.F, b1f.t(-2, -2, 1, 8, 0, 8, 6));
        muc mucVar = new muc(activity);
        mucVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            mucVar.a[i7] = new TextView(activity);
            mucVar.a[i7].setTextSize(1, 15.0f);
            mucVar.a[i7].setTextColor(-1);
            mucVar.a[i7].setGravity(1);
            mucVar.addView(mucVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        mucVar.c = frameLayout2;
        wv8 wv8Var = new wv8(mucVar, activity, rrcVar);
        wv8Var.setTextSize(1, 15.0f);
        wv8Var.setTextColor(-1);
        wv8Var.setGravity(1);
        wv8Var.setPadding(am.M(12.0f), am.M(2.0f), am.M(12.0f), am.M(2.0f));
        wv8Var.setText(jh6.M0(2131742788, null));
        frameLayout2.addView(wv8Var, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        mucVar.addView(frameLayout2, b1f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        mucVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        mucVar.addView(textView3, b1f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131742824, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new asc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        quc qucVar = new quc(activity);
        mucVar.d = qucVar;
        mucVar.addView(qucVar, b1f.c(-2.0f, -1));
        vscVar3.G = mucVar;
        WeakHashMap weakHashMap2 = qpc.a;
        mucVar.setImportantForAccessibility(4);
        vscVar3.Y.addView(vscVar3.G, b1f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            usc uscVar = new usc(activity);
            vscVar3.H = uscVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                uscVar.setVisibility(8);
                vscVar3.Y.addView(vscVar3.H, b1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            qd0 qd0Var = uscVar.b;
            qd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                qd0Var.j(i10, i6, li7.s1(i6).b2(fi3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            qd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fi3.n(groupParticipants.get(0).peer) == j2))) {
                uscVar.setVisibility(8);
            } else {
                uscVar.c = new ysb(jh6.H(',', "Participants", max), 14.0f, am.o());
                uscVar.setVisibility(0);
                uscVar.invalidate();
            }
            vscVar3.Y.addView(vscVar3.H, b1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        vscVar3.Y.setClipChildren(false);
        vscVar3.Y.setClipToPadding(false);
        vscVar3.Y.setPadding(0, 0, 0, am.M(15.0f));
        vscVar3.V = new b64(activity);
        vscVar3.R = new sp0(activity, rrcVar);
        vscVar3.V.setAlpha(0.0f);
        vscVar3.R.setVisibility(8);
        qscVar.addView(vscVar3.E, b1f.d(ru7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.Y, b1f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.P, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.S, b1f.d(ru7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.O, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.V, b1f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        qscVar.addView(vscVar3.R, b1f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        vscVar3.j0 = new src(activity);
        vscVar3.e = new nvc(activity, rrcVar);
        vscVar3.f = new nvc(activity, rrcVar);
        vscVar3.h = new nvc(activity, rrcVar);
        vscVar3.n = new ssc(activity, 52.0f);
        vscVar3.e.setTranslationY(am.M(100.0f));
        vscVar3.e.setScaleX(0.0f);
        vscVar3.e.setScaleY(0.0f);
        vscVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        vscVar3.f.setTranslationY(am.M(100.0f));
        vscVar3.f.setScaleX(0.0f);
        vscVar3.f.setScaleY(0.0f);
        vscVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        vscVar3.h.setTranslationY(am.M(100.0f));
        vscVar3.h.setScaleX(0.0f);
        vscVar3.h.setScaleY(0.0f);
        vscVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        vscVar3.n.setTranslationY(am.M(100.0f));
        vscVar3.n.setScaleX(0.0f);
        vscVar3.n.setScaleY(0.0f);
        vscVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        vscVar3.j0.addView(vscVar3.e);
        vscVar3.j0.addView(vscVar3.f);
        vscVar3.j0.addView(vscVar3.h);
        vscVar3.j0.addView(vscVar3.n);
        o4 o4Var = new o4(activity);
        vscVar3.f0 = o4Var;
        o4Var.setListener(new tsc(vscVar3));
        vscVar3.f0.setScaleX(1.15f);
        vscVar3.f0.setScaleY(1.15f);
        qscVar.addView(vscVar3.j0, b1f.e(-1, -2, 80));
        float f = am.R1() ? 100 : 27;
        qscVar.addView(vscVar3.f0, b1f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        vscVar3.J = imageView;
        imageView.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
        vscVar3.J.setImageResource(R.drawable.msg_addcontact);
        vscVar3.J.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        qscVar.addView(vscVar3.J, b1f.e(56, 56, 53));
        n7f.a(vscVar3.J);
        ImageView imageView2 = new ImageView(activity);
        vscVar3.I = imageView2;
        imageView2.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
        vscVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        vscVar3.I.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        vscVar3.I.setContentDescription(jh6.M0(2131753742, null));
        qscVar.addView(vscVar3.I, b1f.e(56, 56, 51));
        n7f.a(vscVar3.I);
        m51 m51Var = new m51((Context) activity, (byte) 5);
        vscVar3.L = m51Var;
        m51Var.setContentDescription(jh6.M0(2131742810, null));
        vscVar3.L.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
        vscVar3.L.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        qscVar.addView(vscVar3.L, b1f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        vscVar3.L.setAlpha(0.0f);
        vscVar3.L.setOnClickListener(new hsc(vscVar3, (byte) 5));
        byte b2 = 6;
        vscVar3.I.setOnClickListener(new hsc(vscVar3, b2));
        vscVar3.J.setOnClickListener(new tib(vscVar3, activity, (byte) 17));
        if (vscVar3.u0.b) {
            vscVar3.I.setVisibility(8);
            vscVar3.J.setVisibility(8);
        }
        itc itcVar = new itc(activity);
        itcVar.a = new HashMap();
        itcVar.b = new ArrayList();
        itcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        itcVar.r = textPaint;
        itcVar.setOrientation(1);
        itcVar.n = rrcVar;
        TransitionSet transitionSet = new TransitionSet();
        itcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(am.M(14.0f));
        vscVar3.M0 = itcVar;
        itcVar.setGravity(80);
        vscVar3.M0.setOnViewsUpdated(new gsc(vscVar3, b3));
        qscVar.addView(vscVar3.M0, b1f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        fvc fvcVar = new fvc(activity, 3, rrcVar, true);
        fvcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        fvcVar.L = alignment;
        fvcVar.d = -1L;
        fvcVar.r0 = new gsc(vscVar3, b2);
        fvcVar.U = true;
        fvcVar.h = am.M(320.0f);
        fvcVar.e = true;
        fvcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        fvcVar.r(8.0f);
        vscVar3.N0 = fvcVar;
        fvcVar.u(jh6.M0(2131743826, null));
        qscVar.addView(vscVar3.N0, b1f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        fvc fvcVar2 = new fvc(activity, 1, rrcVar, false);
        fvcVar2.q(true);
        fvcVar2.L = alignment;
        fvcVar2.d = 4000L;
        fvcVar2.U = true;
        fvcVar2.h = am.M(320.0f);
        fvcVar2.e = true;
        fvcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        fvcVar2.r(8.0f);
        vscVar3.O0 = fvcVar2;
        fvcVar2.u(jh6.M0(2131742873, null));
        qscVar.addView(vscVar3.O0, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        vscVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!vscVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                vscVar3.U0 = phoneCall != null && phoneCall.video;
            }
            vscVar3.f();
        }
        oscVar2.addView(qscVar);
        if (z) {
            vscVar3.F0 = 0.0f;
            vscVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                vscVar3.d0.setStub(mtc.d().s);
                vscVar3.e0.setStub(mtc.d().r);
            }
            vscVar3.u0.setAlpha(0.0f);
            vscVar3.y();
            vscVar3.E0 = true;
            mtc.T = true;
            if (mtc.V != null) {
                mtc.U.getClass();
                throw null;
            }
            vscVar3.L0.d();
            am.g3(new gsc(vscVar3, (byte) 11), 32L);
        } else {
            vscVar3.F0 = 1.0f;
            vscVar3.x();
        }
        ntc.c();
    }

    public final ValueAnimator a(boolean z) {
        char c;
        float measuredWidth;
        final float measuredHeight;
        final float f;
        final boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z3;
        this.Z.animate().cancel();
        float f7 = mtc.d().d.x + mtc.d().F;
        float f8 = mtc.d().d.y + mtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        mtc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        dsc dscVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = dscVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = kq1.h(mtc.d().f, 0.25f, 0.4f, (mtc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - am.M(4.0f);
                f6 = kq1.h(mtc.d().h, 0.25f, 0.4f, (mtc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - am.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((dscVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? am.M(4.0f) : 0.0f;
        final float M2 = (am.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            mtc.U.getClass();
        } else {
            f9 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f11);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(M2);
                this.Z.setAlpha(f9);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f2 = 0.25f;
            this.d0.setRoundCorners((am.M(6.0f) * 1.0f) / 0.25f);
        } else {
            f2 = 0.25f;
        }
        if (z) {
            f4 = 1.0f;
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
            f4 = 0.0f;
        }
        float[] fArr = new float[2];
        fArr[c] = f4;
        fArr[1] = f3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        this.F0 = z ? 0.0f : 1.0f;
        x();
        final float f12 = f2;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ksc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                vsc vscVar = vsc.this;
                vscVar.F0 = f13;
                vscVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    vscVar.Z.setScaleX(f14);
                    vscVar.Z.setScaleY(f14);
                    vscVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    vscVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    vscVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    vscVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                vscVar.d0.setScaleX(f15);
                vscVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                vscVar.d0.setTranslationX(f17);
                vscVar.d0.setTranslationY(f18);
                vscVar.d0.setRoundCorners(((am.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!vscVar.Z.Q) {
                    vscVar.e0.d(false, floatValue);
                }
                vscVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ru7.e().n(this, ru7.T4);
        ru7.f(this.a).n(this, ru7.R4);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.F2);
        ru7.e().n(this, ru7.L5);
        yjc yjcVar = this.N;
        if (yjcVar != null) {
            yjcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            bvc bvcVar = this.x;
            byte b = 1;
            if (bvcVar.L && z != bvcVar.F) {
                bvcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                bvcVar.c = ofFloat;
                ofFloat.addUpdateListener(new avc(bvcVar, b));
                bvcVar.c.setInterpolator(r63.f);
                bvcVar.c.setDuration(200L);
                bvcVar.c.start();
            }
            if (z) {
                int i = uma.a1;
                if (i < 2) {
                    uma.a1 = i + 2;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", uma.a1);
                    edit.apply();
                }
                this.O0.f(true);
                am.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(am.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(r63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(r63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(am.M(140.0f));
                r63 r63Var = r63.f;
                zr8.t(translationY, r63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-am.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new lsc(this, (byte) 3)).setInterpolator(r63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(r63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                r63 r63Var2 = r63.f;
                duration.setInterpolator(r63Var2).setListener(new ri4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-am.M(120.0f)).setListener(new lsc(this, (byte) 4)).setDuration(250L).setInterpolator(r63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.R4) {
            if (this.p0 != 17 || VoIPService.getSharedInstance() == null) {
                return;
            }
            this.e0.d.e();
            this.d0.d.e();
            this.c0.e();
            f();
            VoIPService.getSharedInstance().registerStateListener(this);
            return;
        }
        if (i == ru7.n4) {
            v(true);
            return;
        }
        if (i == ru7.F2) {
            this.u0.b();
            return;
        }
        if (i == ru7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == ru7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        vsc vscVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            vscVar = this;
            ofFloat.addUpdateListener(new kw4(vscVar, this.f1, this.Y0, this.Z0, (byte) 2));
            vscVar.i1.addListener(new lsc(vscVar, b));
            vscVar.i1.setDuration(350L);
            vscVar.i1.setInterpolator(r63.f);
            vscVar.i1.start();
        } else {
            vscVar = this;
        }
        vscVar.h1 = false;
        vscVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new msc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new nsc(this), EglBase.CONFIG_PLAIN, new wsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        psc pscVar = this.o0;
        if (pscVar != null) {
            pscVar.a(false, false);
            return;
        }
        if (this.m0 && this.n0 && this.H0) {
            this.H0 = false;
            this.Z.setRelativePosition(this.a0);
            this.b0 = false;
            this.q0 = this.p0;
            y();
            return;
        }
        if (this.C0) {
            c(false);
            return;
        }
        if (this.S.getVisibility() == 8) {
            if (!this.D0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isConverting()) {
                this.u0.b();
                return;
            }
            if (this.G0 || m1 == null) {
                return;
            }
            byte b = 1;
            this.G0 = true;
            if (VoIPService.getSharedInstance() != null) {
                int measuredHeight = m1.u0.getMeasuredHeight();
                vsc vscVar = m1;
                mtc.f(vscVar.b, vscVar.a, vscVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    mtc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (mtc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                r63 r63Var = r63.f;
                duration.setInterpolator(r63Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                mtc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new lsc(this, b));
                a.setDuration(350L);
                a.setInterpolator(r63Var);
                a.start();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.f0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.f0;
            ValueAnimator valueAnimator = o4Var.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.c0 = null;
                o4Var.V.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.f0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.f0;
        ValueAnimator valueAnimator2 = o4Var2.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.c0 = null;
            o4Var2.V.stop();
        }
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, jh6.M0(2131742982, null), false, false);
        this.e.d(5, false, false);
        this.h.d(1, false, false);
        this.f.d(3, true, false);
        this.n.setVisibility(0);
        this.e.setVisibility(0);
        this.h.setVisibility(0);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.e.setAlpha(0.0f);
        this.h.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = am.M(24.0f);
        final int M2 = am.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: isc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                vsc vscVar = vsc.this;
                vscVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                vscVar.f0.requestLayout();
            }
        });
        o4 o4Var3 = this.f0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, (Property<o4, Float>) View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.f0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, (Property<o4, Float>) View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.f0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, (Property<o4, Float>) View.ALPHA, o4Var5.getAlpha(), this.f0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new hj8((Object) this, (Object) runnable, (byte) 23));
        animatorSet.start();
        am.g3(new gsc(this, (byte) 7), 133L);
    }

    public final void j(nvc nvcVar, VoIPService voIPService) {
        if (!this.n0) {
            nvcVar.d(2, false, false);
            nvcVar.setOnBtnClickedListener(null);
            nvcVar.setEnabled(false);
        } else {
            nvcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                nvcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                nvcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            nvcVar.setOnBtnClickedListener(new zb8((Object) this, (Object) voIPService, (Object) nvcVar, (byte) 19));
        }
    }

    public final void k(nvc nvcVar, VoIPService voIPService, boolean z) {
        nvcVar.d(1, voIPService.isMicMute(), false);
        dsc dscVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = dscVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(dscVar.L, isMicMute ? 1.0f : 0.0f);
            dscVar.g0 = ofFloat;
            ofFloat.addUpdateListener(dscVar.h0);
            dscVar.g0.setDuration(150L);
            dscVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            dscVar.L = isMicMute ? 1.0f : 0.0f;
            dscVar.invalidate();
        }
        nvcVar.setOnBtnClickedListener(new fsc(this, (byte) 4));
    }

    public final void l(final nvc nvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            nvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            nvcVar.d(5, true, false);
        } else {
            nvcVar.d(5, false, false);
            i = 1;
        }
        nvcVar.setEnabled(true);
        nvcVar.setOnBtnClickedListener(new lvc() { // from class: jsc
            @Override // lvc
            public final void c(mvc mvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    vsc vscVar = vsc.this;
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vscVar.b, false, Integer.valueOf(i));
                    vscVar.l(nvcVar, voIPService);
                }
            }
        });
    }

    public final void m(nvc nvcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            nvcVar.d(3, true, false);
            nvcVar.setOnClickListener(null);
            nvcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            nvcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            nvcVar.d(3, false, z);
        } else {
            nvcVar.d(3, false, z);
        }
        nvcVar.setOnBtnClickedListener(new fsc(this, (byte) 5));
        nvcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        nt5 nt5Var = this.E;
        byte b = 8;
        if (!z) {
            nt5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (nt5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    nt5 nt5Var2 = this.E;
                    if (z2) {
                        nt5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                    } else {
                        nt5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-am.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(am.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (nt5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(r63.f).setListener(new lsc(this, b)).start();
        }
        this.E.setTag(z3 ? 1 : null);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        this.q0 = this.p0;
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        this.q0 = this.p0;
        if (i2 == 2 && !this.U0) {
            this.U0 = true;
        }
        ntc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        evc evcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (evcVar = this.w) == null) {
            return;
        }
        int i2 = evcVar.W;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            am.g3(new okc(this, i, b), 400L);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        int i2 = this.p0;
        if (i2 != i) {
            this.q0 = i2;
            this.p0 = i;
            if (this.u0 != null) {
                y();
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
        this.q0 = this.p0;
        if (z && !this.U0) {
            this.U0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        c83 c83Var = new c83(0, null, this.b);
        boolean[] zArr = new boolean[3];
        c83Var.S = jh6.M0(2131742979, null);
        c83Var.U = charSequence;
        c83Var.m0 = jh6.M0(2131747489, null);
        c83Var.n0 = null;
        c83Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) c83Var.d(-(i + 1))) != null) {
                hxb.X(textView, jwb.q7, c83Var.j1);
            }
        }
        c83Var.setCanceledOnTouchOutside(true);
        c83Var.setOnDismissListener(new uh8(this, (byte) 15));
    }

    public final void q(int i, boolean z) {
        AnimatorSet animatorSet;
        if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
            this.Z.setUiVisible(this.x0);
        }
        if (!z && (animatorSet = this.A0) != null) {
            animatorSet.removeAllListeners();
            this.A0.cancel();
        }
        dsc dscVar = this.Z;
        if (i != 0) {
            boolean z2 = (dscVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            dsc dscVar2 = this.Z;
            if (!z) {
                dscVar2.setVisibility(0);
            } else if (dscVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
                if (this.Z.getVisibility() == 8) {
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.7f);
                    this.Z.setScaleY(0.7f);
                    this.Z.setVisibility(0);
                }
                AnimatorSet animatorSet2 = this.A0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.A0.cancel();
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<dsc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<dsc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<dsc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                dsc dscVar3 = this.Z;
                if (dscVar3.E < 0.0f) {
                    dscVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            dscVar.setVisibility(8);
        } else if (dscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            dsc dscVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(dscVar4, (Property<dsc, Float>) View.ALPHA, dscVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                dsc dscVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dscVar5, (Property<dsc, Float>) View.SCALE_X, dscVar5.getScaleX(), 0.7f);
                dsc dscVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(dscVar6, (Property<dsc, Float>) View.SCALE_Y, dscVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new lsc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(r63.f);
            this.A0.setStartDelay(50L);
            this.A0.start();
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = this.x0;
        pmb pmbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                r63 r63Var = r63.f;
                translationY.setInterpolator(r63Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(r63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(pmbVar);
                this.P0.setDuration(150L).setInterpolator(r63Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-am.M(10.0f)).setDuration(150L);
            r63 r63Var2 = r63.f;
            duration.setInterpolator(r63Var2).start();
            this.I.animate().alpha(0.0f).translationY(-am.M(10.0f)).setDuration(150L).setInterpolator(r63Var2).start();
            this.J.animate().alpha(0.0f).translationY(-am.M(10.0f)).setDuration(150L).setInterpolator(r63Var2).start();
            this.O.animate().alpha(0.0f).translationY(-am.M(10.0f)).setDuration(150L).setInterpolator(r63Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-am.M(10.0f)).setInterpolator(r63Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-am.M(10.0f)).setInterpolator(r63Var2).start();
            this.j0.animate().alpha(0.0f).translationY(am.M(10.0f)).setDuration(150L).setInterpolator(r63Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(pmbVar);
            this.P0.setDuration(150L).setInterpolator(r63Var2);
            this.P0.start();
            am.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = ru7.f2;
            this.x0 = z;
            osc oscVar = this.u0;
            if (z) {
                oscVar.setSystemUiVisibility(oscVar.getSystemUiVisibility() | 4);
            } else {
                oscVar.setSystemUiVisibility(oscVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-am.M(16.0f)) - (this.x0 ? am.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(r63.f).start();
        }
        i = 0;
        this.x0 = z;
        osc oscVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-am.M(16.0f)) - (this.x0 ? am.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(r63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            gsc gscVar = this.S0;
            am.r(gscVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                am.g3(gscVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? jh6.M0(2131754727, null) : jh6.M0(2131754728, null));
            }
            if (this.n0) {
                this.e0.c();
                sharedInstance.setVideoState(false, 0);
                sharedInstance.clearCamera();
                this.q0 = this.p0;
                y();
                return;
            }
            if (this.o0 == null) {
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                this.u0.setLockOnScreen(true);
                this.f.getLocationOnScreen(new int[2]);
                psc pscVar = new psc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = pscVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    pscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                }
                this.s.addView(this.o0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new j7((byte) 4).setDuration(250L);
                r63 r63Var = r63.f;
                transitionSet.addTransition(duration.setInterpolator(r63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(r63Var));
                transitionSet.excludeChildren(suc.class, true);
                transitionSet.excludeChildren(nvc.class, true);
                TransitionManager.beginDelayedTransition(this.j0, transitionSet);
            }
            int i = this.p0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i == 15 || i == 17) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (sharedInstance.isScreencast() || !(this.n0 || this.m0)) {
                        l(this.e, sharedInstance);
                        this.L.animate().alpha(0.0f).start();
                    } else {
                        j(this.e, sharedInstance);
                        if (this.x0) {
                            this.L.animate().alpha(1.0f).start();
                        }
                    }
                    m(this.f, sharedInstance, false);
                    k(this.h, sharedInstance, z);
                } else {
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.h.setVisibility(8);
                }
                this.n.setVisibility(8);
            } else {
                if (m1 == null) {
                    return;
                }
                if (sharedInstance.isScreencast() || !(this.n0 || this.m0)) {
                    l(this.e, sharedInstance);
                    this.L.setTag(null);
                    this.L.animate().alpha(0.0f).start();
                } else {
                    j(this.e, sharedInstance);
                    if (this.x0) {
                        this.L.setTag(1);
                        this.L.animate().alpha(1.0f).start();
                    }
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, jh6.M0(2131742982, null), false, z);
                this.n.setOnClickListener(new hsc(this, null == true ? 1 : 0));
            }
            if (this.e.getVisibility() == 0) {
                this.e.f = 0;
                i2 = 16;
            }
            if (this.f.getVisibility() == 0) {
                this.f.f = i2;
                i2 += 16;
            }
            if (this.h.getVisibility() == 0) {
                this.h.f = i2;
                i2 += 16;
            }
            if (this.n.getVisibility() == 0) {
                this.n.G = i2;
            }
            w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0158  */
    /* JADX WARN: Type inference failed for: r0v17, types: [lf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [pm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [lf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [lf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [lf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        gm gmVar;
        String[] strArr;
        TLRPC.Document document;
        ?? r0;
        int i;
        if (this.B0 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        boolean z3 = false;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(sharedInstance.getEncryptionKey());
            byteArrayOutputStream.write(sharedInstance.getGA());
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            lf4.g(e, false);
            bArr = null;
        }
        if (bArr != null) {
            String[] emojifyForCall = EncryptionKeyEmojifier.emojifyForCall(Utilities.o(bArr.length, bArr));
            int i2 = 0;
            while (true) {
                r6 = this.W;
                drawableArr = this.X;
                if (i2 >= 4) {
                    break;
                }
                ay3.k(emojifyForCall[i2]);
                wx3 g = ay3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, am.M(40.0f), am.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(am.M(28.0f));
                    CharSequence m = ay3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        xx3[] xx3VarArr = (xx3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), xx3.class);
                        an[] anVarArr = (an[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), an.class);
                        if (xx3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - xx3VarArr.length) - (anVarArr == null ? z3 ? 1 : 0 : anVarArr.length) <= 0) {
                                int length = xx3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    xx3 xx3Var = xx3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = rx6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new ox9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = xx3Var.d.replace("️", "");
                                        ArrayList<TLRPC.Document> arrayList = m0.documents;
                                        int size = arrayList.size();
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= size) {
                                                strArr = emojifyForCall;
                                                i = length;
                                                document = null;
                                                break;
                                            }
                                            TLRPC.Document document2 = arrayList.get(i5);
                                            i5++;
                                            strArr = emojifyForCall;
                                            document = document2;
                                            ArrayList<TLRPC.Document> arrayList2 = arrayList;
                                            i = length;
                                            if (TextUtils.equals(ca7.V(document, null, null).replace("️", ""), replace)) {
                                                break;
                                            }
                                            length = i;
                                            emojifyForCall = strArr;
                                            arrayList = arrayList2;
                                        }
                                        if (document != null) {
                                            break;
                                        }
                                        i4++;
                                        length = i;
                                        emojifyForCall = strArr;
                                        r3 = 0;
                                    }
                                }
                            }
                        }
                        strArr = emojifyForCall;
                        document = null;
                        if (document == null) {
                            Drawable drawable = drawableArr[i2];
                            if ((drawable instanceof pm) && ((pm) drawable).h() == document.id) {
                                r0 = (pm) drawableArr[i2];
                            } else {
                                pm pmVar = new pm(21, i3, document);
                                drawableArr[i2] = pmVar;
                                r0 = pmVar;
                            }
                            r0.q(strArr[i2]);
                            r6[i2].setAnimatedEmojiDrawable(r0);
                            r6[i2].getImageReceiver().f();
                            g = r0;
                        } else {
                            r6[i2].setImageDrawable(g);
                        }
                        r6[i2].setVisibility(8);
                    }
                    strArr = emojifyForCall;
                    document = null;
                    if (document == null) {
                    }
                    r6[i2].setVisibility(8);
                } else {
                    strArr = emojifyForCall;
                }
                drawableArr[i2] = g;
                i2++;
                emojifyForCall = strArr;
                z3 = false;
            }
            int i6 = 0;
            for (int i7 = 0; i7 < 4; i7++) {
                Drawable drawable2 = drawableArr[i7];
                if (drawable2 instanceof wx3) {
                    z2 = ((wx3) drawable2).a();
                } else {
                    if ((drawable2 instanceof pm) && (gmVar = ((pm) drawable2).k) != null) {
                        Drawable drawable3 = gmVar.b0;
                        if (!(drawable3 instanceof wx3) || ((wx3) drawable3).a()) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    i6++;
                }
            }
            if (i6 == 4) {
                this.B0 = true;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (r6[i8].getVisibility() != 0) {
                        r6[i8].setVisibility(0);
                        if (z) {
                            r6[i8].setAlpha(0.0f);
                            r6[i8].setScaleX(0.0f);
                            r6[i8].setScaleY(0.0f);
                            zr8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), r63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new gsc(this, (byte) 9), 1000L);
            }
        }
    }

    public final void w() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int i = sharedInstance.isBluetoothOn() ? R.drawable.calls_bluetooth : VoipAudioManager.get().isSpeakerphoneOn() ? R.drawable.calls_speaker : sharedInstance.isHeadsetPlugged() ? R.drawable.calls_menu_headset : R.drawable.calls_menu_phone;
        int i2 = this.K;
        m51 m51Var = this.L;
        if (i2 != i) {
            am.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(vo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(vo2.o(-16777216, (int) (127.5f * this.F0)));
        qsc qscVar = this.s;
        if (qscVar != null) {
            qscVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0af2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0cbb  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d32  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d4d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0d58  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0d5f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0d8c  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0d71  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0c6b  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b8  */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        int M;
        boolean z5;
        float f;
        int i2;
        int childsHight;
        dsc dscVar;
        dsc dscVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        puc pucVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z9;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        long j;
        r63 r63Var;
        Layout layout;
        int lineCount;
        float f2;
        float f3;
        TL_phone.PhoneCall phoneCall2;
        float f4;
        boolean z10;
        boolean z11;
        TextView textView;
        byte b;
        if (this.G0 || this.E0) {
            return;
        }
        boolean z12 = true;
        boolean z13 = this.q0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.p0;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(jh6.M0(2131742990, null), true, z13);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(jh6.M0(2131742979, null), false, z13);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        am.g3(new gsc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(am.V2(jh6.a0("VoipPeerIncompatible", null, 2131742834, px2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = jh6.a0("VoipPeerVideoOutdated", null, 2131742832, rjc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            c83 c83Var = new c83(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            c83Var.S = jh6.M0(2131742979, null);
                            c83Var.U = am.V2(a0);
                            String M0 = jh6.M0(2131752564, null);
                            fsc fscVar = new fsc(this, (byte) 1);
                            c83Var.o0 = M0;
                            c83Var.p0 = fscVar;
                            String M02 = jh6.M0(2131742831, null);
                            n4a n4aVar = new n4a(this, zArr, (byte) 23);
                            c83Var.m0 = M02;
                            c83Var.n0 = n4aVar;
                            c83Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) c83Var.d(-(i7 + 1))) != null) {
                                    hxb.X(textView, jwb.q7, c83Var.j1);
                                }
                            }
                            c83Var.setCanceledOnTouchOutside(true);
                            c83Var.setOnDismissListener(new ag(this, zArr, (byte) 17));
                        } else {
                            p(am.V2(jh6.a0("VoipPeerOutdated", null, 2131742833, rjc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(am.V2(jh6.a0(null, null, 2131752581, px2.m(0, user.first_name, user.last_name))));
                        ck.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(jh6.M0(2131742981, null));
                    } else {
                        am.g3(new gsc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z14 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z14 || this.G0) {
                                am.g3(new gsc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = am.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - am.M(52.0f)) / 2)) - am.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    am.g3(new hjc(this, sharedInstance, (byte) 25), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = am.M(18.0f);
                                    layoutParams.leftMargin = am.M(18.0f);
                                    int M2 = am.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new esc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                sp0 sp0Var = this.R;
                                fsc fscVar2 = new fsc(this, b);
                                oa9[] oa9VarArr = (oa9[]) sp0Var.d;
                                sp0Var.e = fscVar2;
                                f6a f6aVar = (f6a) sp0Var.c;
                                f6aVar.setVisibility(b);
                                ((FrameLayout) sp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f6aVar, (Property<f6a, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f6aVar, (Property<f6a, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(f6aVar, (Property<f6a, Float>) property3, 0.7f, 1.0f);
                                float f5 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(f6aVar, (Property<f6a, Float>) property4, am.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(r63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < oa9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    oa9VarArr[i9].setAlpha(f5);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(oa9VarArr[i9], (Property<oa9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(oa9VarArr[i9], (Property<oa9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(oa9VarArr[i9], (Property<oa9, Float>) property3, fArr3);
                                    oa9 oa9Var = oa9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = am.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(oa9Var, (Property<oa9, Float>) property4, fArr4);
                                    int i10 = i6;
                                    Animator[] animatorArr = new Animator[4];
                                    animatorArr[0] = ofFloat4;
                                    animatorArr[1] = ofFloat5;
                                    animatorArr[i10] = ofFloat6;
                                    animatorArr[3] = ofFloat7;
                                    animatorSet2.playTogether(animatorArr);
                                    animatorSet2.setDuration(250L);
                                    animatorSet2.setStartDelay(i9 << 4);
                                    animatorSet2.start();
                                    i9++;
                                    animatorSet = animatorSet3;
                                    i6 = i10;
                                    property3 = property5;
                                    f5 = 0.0f;
                                }
                                int i11 = i6;
                                animatorSet.start();
                                if (this.C0) {
                                    this.C0 = false;
                                    ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    r63 r63Var2 = r63.f;
                                    duration.setInterpolator(r63Var2).setListener(new ri4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-am.M(120.0f)).setListener(new ri4(this.P)).setDuration(250L).setInterpolator(r63Var2).start();
                                }
                                for (lf0 lf0Var : this.W) {
                                    lf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(r63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new lsc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                r63 r63Var3 = r63.f;
                                zr8.t(alpha, r63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                quc qucVar = this.G.d;
                                qucVar.n = true;
                                qucVar.invalidate();
                                nt5 nt5Var = this.E;
                                nt5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = nt5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                nt5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = nt5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(nt5Var, (Property<nt5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = nt5Var.getTranslationY();
                                fArr6[1] = -am.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(nt5Var, (Property<nt5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = nt5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(nt5Var, (Property<nt5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = nt5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(nt5Var, (Property<nt5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                nt5Var.c.setInterpolator(r63Var3);
                                nt5Var.c.setDuration(300L);
                                nt5Var.c.setStartDelay(250L);
                                nt5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                psc pscVar = this.o0;
                                if (pscVar != null) {
                                    pscVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(jh6.M0(2131742980, null), true, z13);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(jh6.M0(2131742789, null), true, z13);
                            break;
                        case 14:
                            this.G.b(jh6.M0(2131742817, null), true, z13);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(jh6.M0(2131742869, null), false, z13);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(jh6.M0(2131742868, null), false, z13);
                                    this.f0.setTranslationY(-am.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(jh6.M0(2131742871, null), false, z13);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(jh6.M0(2131742816, null), true, z13);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(jh6.M0(2131743063, null), false, z13);
                            this.f0.setRetryMod(true);
                            this.n0 = false;
                            this.m0 = false;
                            z = false;
                            z2 = false;
                            break;
                    }
                    if (this.o0 == null) {
                        return;
                    }
                    boolean z15 = this.m0 || this.n0;
                    if (sharedInstance != null) {
                        this.m0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z10 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z11 = false;
                                this.n0 = z11;
                                if (z11 && !this.U0) {
                                    this.U0 = z10;
                                }
                            }
                        } else {
                            z10 = true;
                        }
                        z11 = z10;
                        this.n0 = z11;
                        if (z11) {
                            this.U0 = z10;
                        }
                    }
                    if (z13) {
                        this.Z.b();
                        this.a0.b();
                    }
                    if (this.m0) {
                        if (this.E0) {
                            f4 = 1.0f;
                        } else {
                            f4 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        puc pucVar2 = this.d0;
                        if (z13) {
                            pucVar2.animate().alpha(f4).setDuration(250L).start();
                        } else {
                            pucVar2.animate().cancel();
                            this.d0.setAlpha(f4);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                puc pucVar3 = this.d0;
                                if (z13) {
                                    pucVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    pucVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || am.I1(this.b)) ? false : true;
                            o(z13, z15);
                            M = this.E.getTag() != null ? 0 : am.M(135.0f) + am.M(12.0f);
                            if (z13) {
                                this.f0.setVisibility(z12 ? 0 : 8);
                            } else {
                                if (z12 && this.f0.getTag() == null) {
                                    this.f0.animate().setListener(null).cancel();
                                    if (this.f0.getVisibility() == 8) {
                                        this.f0.setVisibility(0);
                                        this.f0.setAlpha(0.0f);
                                    }
                                    this.f0.animate().alpha(1.0f);
                                }
                                if (!z12 && this.f0.getTag() != null) {
                                    this.f0.animate().setListener(null).cancel();
                                    this.f0.animate().setListener(new lsc(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.f0.setEnabled(z12);
                            this.f0.setTag(!z12 ? 1 : null);
                            this.u0.setLockOnScreen(this.J0);
                            z5 = this.p0 != 3 && (this.n0 || this.m0);
                            this.z0 = z5;
                            if (!z5 && !this.x0) {
                                r(true);
                            }
                            if (this.x0 && this.z0 && !this.R0 && sharedInstance != null) {
                                am.g3(this.S0, 3000L);
                                this.R0 = true;
                            }
                            int i12 = this.p0;
                            boolean z16 = i12 == 11 && this.x0;
                            boolean z17 = (!z12 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.x0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.I;
                            if (z13) {
                                f = 12.0f;
                                imageView.setVisibility(z16 ? 0 : 8);
                                this.I.setAlpha(z16 ? 1.0f : 0.0f);
                                this.J.setVisibility(z17 ? 0 : 8);
                                this.J.setAlpha(z17 ? 1.0f : 0.0f);
                                this.M0.setTranslationY((-am.M(16.0f)) - (this.x0 ? am.M(80.0f) : 0));
                            } else {
                                if (z16) {
                                    f = 12.0f;
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    f = 12.0f;
                                    if (imageView.getVisibility() != 0) {
                                        this.I.setVisibility(0);
                                        f2 = 0.0f;
                                        this.I.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.I.animate().alpha(f2).start();
                                }
                                ImageView imageView2 = this.J;
                                if (z17) {
                                    imageView2.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView2.getVisibility() != 0) {
                                        this.J.setVisibility(0);
                                        f3 = 0.0f;
                                        this.J.setAlpha(0.0f);
                                    } else {
                                        f3 = 0.0f;
                                    }
                                    this.J.animate().alpha(f3).start();
                                }
                                this.M0.animate().translationY((-am.M(16.0f)) - (this.x0 ? am.M(80.0f) : 0)).setDuration(150L).setInterpolator(r63.f).start();
                            }
                            i2 = this.p0;
                            if (i2 != 10 && i2 != 11) {
                                u(z13);
                            }
                            if (z2) {
                                this.G.e(z13);
                            }
                            this.G.d(z, z13);
                            if (this.E.getVisibility() == 0 && this.C0) {
                                M += am.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = kq1.j(lineCount, 2, am.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= am.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= am.M(60.0f);
                            }
                            if (z13) {
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    r63Var = r63.f;
                                    duration2.setInterpolator(r63Var).start();
                                    j = 250;
                                } else {
                                    j = 250;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    r63Var = r63.f;
                                    duration3.setInterpolator(r63Var).start();
                                }
                                if (M != this.v0) {
                                    ViewPropertyAnimator animate = this.Y.animate();
                                    if (this.p0 != 11) {
                                        j = 0;
                                    }
                                    animate.setStartDelay(j).translationY(M).setDuration(200L).setInterpolator(r63Var).start();
                                }
                            }
                            this.v0 = M;
                            boolean z18 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.p0;
                            this.D0 = i13 == 11 && i13 != 17 && ((this.n0 && !z18) || this.m0);
                            if (sharedInstance != null) {
                                if (this.n0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.e0.setIsScreencast(sharedInstance.isScreencast());
                                this.e0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                ouc oucVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (pucVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(oucVar, videoSink);
                                        if (z13) {
                                            itc itcVar = this.M0;
                                            itcVar.f = false;
                                            if (!itcVar.e && itcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(itcVar, itcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        itc itcVar2 = this.M0;
                                        if (isMicMute) {
                                            itcVar2.c("self-muted");
                                        } else {
                                            itcVar2.a(R.drawable.calls_mute_mini, jh6.M0(2131742857, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            itc itcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                itcVar3.a(R.drawable.calls_mute_mini, jh6.a0("VoipUserMicrophoneIsOff", null, 2131742798, itcVar3.b(rjc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                itcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            itc itcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = itcVar4.b(rjc.k(user, i4));
                                                itcVar4.a(R.drawable.calls_camera_mini, jh6.a0("VoipUserCameraIsOff", null, 2131742799, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                itcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            itc itcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                itcVar5.a(R.drawable.calls_mute_mini, jh6.a0("VoipUserMicrophoneIsOff", null, 2131742798, itcVar5.b(rjc.k(user, true))), "muted");
                                            } else {
                                                itcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + am.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + am.M(14.0f));
                                                this.N0.w();
                                                z9 = true;
                                                if (z13) {
                                                    itc itcVar6 = this.M0;
                                                    if (itcVar6.f) {
                                                        itcVar6.e = z9;
                                                        am.g3(new jnc(itcVar6, (byte) 12), 700L);
                                                    }
                                                    itcVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.M0.getChildCount() != 0) {
                                            z9 = true;
                                            this.N0.f(true);
                                            if (z13) {
                                            }
                                        }
                                        z9 = true;
                                        if (z13) {
                                        }
                                    } else {
                                        pucVar = this.d0;
                                    }
                                }
                                videoSink = pucVar.d;
                                sharedInstance.setSinks(oucVar, videoSink);
                                if (z13) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                itc itcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                itc itcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                itc itcVar42 = this.M0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.M0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.M0.getChildCount() != 0) {
                                }
                                z9 = true;
                                if (z13) {
                                }
                            }
                            childsHight = this.M0.getChildsHight();
                            dscVar = this.a0;
                            if (dscVar.getParent() == null && z13) {
                                dscVar.U = childsHight;
                            } else {
                                dscVar.U = childsHight;
                            }
                            dscVar2 = this.Z;
                            if (dscVar2.getParent() == null && z13) {
                                dscVar2.U = childsHight;
                            } else {
                                dscVar2.U = childsHight;
                            }
                            this.Z.setUiVisible(this.x0);
                            this.a0.setUiVisible(this.x0);
                            if (this.n0) {
                                z6 = true;
                                q(0, z13);
                            } else if (!this.m0 || this.H0) {
                                z6 = true;
                                q(1, z13);
                            } else {
                                q(2, z13);
                                z6 = true;
                            }
                            dsc dscVar3 = this.a0;
                            if (z4) {
                                if (dscVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new lsc(this, (byte) 6)).setDuration(150L).setInterpolator(r63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (dscVar3.getTag() == null) {
                                this.a0.setIsActive(z6);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                dsc dscVar4 = this.a0;
                                dscVar4.d0 = true;
                                dscVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).setStartDelay(150L).withEndAction(new gsc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                bvc bvcVar = this.x;
                                if (bvcVar.L && !bvcVar.E) {
                                    bvcVar.E = true;
                                    int M3 = am.M(f);
                                    bvcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    bvcVar.c = ofInt;
                                    ofInt.addUpdateListener(new avc(bvcVar, (byte) 0));
                                    bvcVar.c.setInterpolator(r63.g);
                                    bvcVar.c.setDuration(200L);
                                    bvcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z7 = true;
                                    this.w.b(am.M(106.0f) + iArr2[0], am.M(106.0f) + iArr2[1], this.q0 != -1);
                                    z8 = (!this.n0 || this.m0) ? z7 : false;
                                    this.y.setState(z8);
                                    this.x.setState(z8);
                                    this.r.e(z8);
                                    if (this.m0 && !z15 && this.g0) {
                                        this.g0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.i0;
                                    if (z8) {
                                        if (view.getVisibility() != 0) {
                                            this.i0.setVisibility(0);
                                            this.h0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.i0.setVisibility(4);
                                        this.h0.setVisibility(4);
                                    }
                                    gsc gscVar = this.T0;
                                    am.r(gscVar);
                                    if (this.p0 == 3) {
                                        am.g3(gscVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z7 = true;
                            if (this.n0) {
                            }
                            this.y.setState(z8);
                            this.x.setState(z8);
                            this.r.e(z8);
                            if (this.m0) {
                                this.g0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.i0;
                            if (z8) {
                            }
                            gsc gscVar2 = this.T0;
                            am.r(gscVar2);
                            if (this.p0 == 3) {
                            }
                        }
                    }
                    i = 0;
                    if (this.n0) {
                    }
                    this.w.setVisibility(4);
                    z3 = this.n0;
                    if (z3) {
                    }
                    this.H0 = false;
                    if (z3) {
                    }
                    o(z13, z15);
                    if (this.E.getTag() != null) {
                    }
                    if (z13) {
                    }
                    this.f0.setEnabled(z12);
                    this.f0.setTag(!z12 ? 1 : null);
                    this.u0.setLockOnScreen(this.J0);
                    if (this.p0 != 3) {
                    }
                    this.z0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.x0) {
                        am.g3(this.S0, 3000L);
                        this.R0 = true;
                    }
                    int i122 = this.p0;
                    if (i122 == 11) {
                    }
                    if (!z12) {
                    }
                    ImageView imageView3 = this.I;
                    if (z13) {
                    }
                    i2 = this.p0;
                    if (i2 != 10) {
                        u(z13);
                    }
                    if (z2) {
                    }
                    this.G.d(z, z13);
                    if (this.E.getVisibility() == 0) {
                        M += am.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = kq1.j(lineCount, 2, am.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= am.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= am.M(60.0f);
                    if (z13) {
                    }
                    this.v0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z18) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    dscVar = this.a0;
                    if (dscVar.getParent() == null) {
                    }
                    dscVar.U = childsHight;
                    dscVar2 = this.Z;
                    if (dscVar2.getParent() == null) {
                    }
                    dscVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    dsc dscVar32 = this.a0;
                    if (z4) {
                    }
                    this.Z.a();
                    this.a0.a();
                    w();
                    if (this.p0 == 3) {
                    }
                    z7 = true;
                    if (this.n0) {
                    }
                    this.y.setState(z8);
                    this.x.setState(z8);
                    this.r.e(z8);
                    if (this.m0) {
                    }
                    View view22 = this.i0;
                    if (z8) {
                    }
                    gsc gscVar22 = this.T0;
                    am.r(gscVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z13);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(jh6.M0(2131742990, null), true, z13);
                }
                z12 = false;
                z2 = false;
                if (this.o0 == null) {
                }
            } else {
                z2 = true;
                this.s0 = true;
                z = false;
                z12 = false;
                if (this.o0 == null) {
                }
            }
        }
        z = false;
        z12 = false;
        z2 = false;
        if (this.o0 == null) {
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }
}
