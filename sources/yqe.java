// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yqe implements VoIPService.StateListener, a38 {
    public static yqe p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public g06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public use J;
    public boolean J0;
    public xqe K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public x61 O;
    public int P;
    public ore P0;
    public gge Q;
    public nte Q0;
    public csd R;
    public nte R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public dr0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public vz0 X;
    public boolean X0;
    public pa4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public uqe b0;
    public float b1;
    public final TLRPC.User c;
    public gqe c0;
    public float c1;
    public final TLRPC.User d;
    public gqe d0;
    public boolean d1;
    public ute e;
    public boolean e0;
    public float e1;
    public ute f;
    public rqd f0;
    public float f1;
    public xse g0;
    public int g1;
    public ute h;
    public xse h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public vpe m0;
    public boolean m1;
    public vqe n;
    public xse n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public sqe r0;
    public tqe s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public mte w;
    public float w0;
    public jte x;
    public rqe x0;
    public ote y;
    public int y0;
    public AccessibilityManager z0;
    public final upe r = new upe();
    public final vg0[] Z = new vg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final pp O0 = new pp((int[]) null);
    public final yrb T0 = new yrb(this, 24);
    public final jqe V0 = new jqe(this, 12);
    public final jqe W0 = new jqe(this, 13);
    public float i1 = 1.0f;

    public yqe(int i) {
        this.a = i;
        this.c = kq7.w1(i).b2(Long.valueOf(mfe.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.t0 = -1;
        this.s0 = sharedState.getCallState();
        e38.e().b(this, e38.X4);
        e38.f(i).b(this, e38.V4);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.F2);
        e38.e().b(this, e38.P5);
    }

    public static void h(int[] iArr, int i) {
        yqe yqeVar = p1;
        if (yqeVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    yqeVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    yqeVar.i(new wbb((byte) 10));
                } else if (!yqeVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    lre.h(yqeVar.b, new jqe(yqeVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    yqeVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    yqeVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        yqe yqeVar = p1;
        if (yqeVar != null && yqeVar.x0.getParent() == null) {
            yqe yqeVar2 = p1;
            if (yqeVar2 != null) {
                yqeVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                rqe rqeVar = p1.x0;
                if (rqeVar != null) {
                    rqeVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = sre.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        yqe yqeVar3 = new yqe(i);
        yqeVar3.b = activity;
        p1 = yqeVar3;
        rqe rqeVar2 = new rqe(activity, !z, yqeVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        rqeVar2.setLockOnScreen(p1.M0);
        yqeVar3.x0 = rqeVar2;
        iqe iqeVar = new iqe(yqeVar3, (byte) 3);
        WeakHashMap weakHashMap = sne.a;
        kne.i(rqeVar2, iqeVar);
        ((WindowManager) activity.getSystemService("window")).addView(rqeVar2, gte.a());
        yqeVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        yqeVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        tqe tqeVar = new tqe(yqeVar3, activity);
        tqeVar.setClipToPadding(false);
        tqeVar.setClipChildren(false);
        tqeVar.setBackgroundColor(-16777216);
        yqeVar3.x();
        yqeVar3.s = tqeVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        upe upeVar = yqeVar3.r;
        yqeVar3.w = new mte(activity, z2, upeVar);
        xse xseVar = new xse(activity, false, true, false, false);
        yqeVar3.g0 = xseVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        xseVar.d.setScalingType(scalingType);
        yqeVar3.g0.d.setEnableHardwareScaler(true);
        yqeVar3.g0.d.setRotateTextureWithScreen(true);
        yqeVar3.g0.e0 = (byte) 1;
        tqeVar.addView(yqeVar3.w, tzg.c(-1.0f, -1));
        TLRPC.User user = yqeVar3.d;
        jte jteVar = new jte(activity, user, upeVar);
        yqeVar3.x = jteVar;
        tqeVar.addView(jteVar, tzg.c(-1.0f, -1));
        ote oteVar = new ote(activity);
        byte b = 2;
        if (il6.e(512)) {
            int i2 = ord.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                oteVar.a = new a7b(0);
            }
        }
        yqeVar3.y = oteVar;
        tqeVar.addView(oteVar, tzg.c(220.0f, -1));
        tqeVar.addView(yqeVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new pg0(orientation, new int[]{-14994098, -14328963}).f(mgf.X0(1), new std(yqeVar3, (byte) 1), 0L);
        gqe gqeVar = new gqe(activity);
        yqeVar3.c0 = gqeVar;
        gqeVar.setDelegate(new iqe(yqeVar3, b));
        yqeVar3.c0.d(1.0f, 1.0f);
        yqeVar3.e0 = true;
        xse xseVar2 = new xse(activity, true, false);
        yqeVar3.h0 = xseVar2;
        xseVar2.d.setIsCamera(true);
        yqeVar3.h0.d.setUseCameraRotation(true);
        yqeVar3.c0.setOnTapListener(new kqe(yqeVar3, (byte) 1));
        yqeVar3.h0.d.setMirror(true);
        yqeVar3.c0.addView(yqeVar3.h0);
        gqe gqeVar2 = new gqe(activity);
        yqeVar3.d0 = gqeVar2;
        gqeVar2.W = true;
        gqeVar2.c(true, false);
        rqd rqdVar = new rqd(activity);
        yqeVar3.f0 = rqdVar;
        rqdVar.setEnableHardwareScaler(true);
        yqeVar3.f0.setIsCamera(false);
        yqeVar3.f0.setFpsReduction(30.0f);
        yqeVar3.f0.setScalingType(scalingType);
        yqeVar3.d0.addView(yqeVar3.f0, tzg.e(-1, -2, 17));
        yqeVar3.d0.setOnTapListener(new kqe(yqeVar3, b));
        yqeVar3.d0.setVisibility(8);
        tqeVar.addView(yqeVar3.c0, tzg.c(-2.0f, -2));
        tqeVar.addView(yqeVar3.d0);
        View view = new View(activity);
        yqeVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, gr2.p(-16777216, e38.K1)}));
        tqeVar.addView(yqeVar3.k0, tzg.e(-1, e38.p2, 80));
        View view2 = new View(activity);
        yqeVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{gr2.p(-16777216, e38.m1), 0}));
        tqeVar.addView(yqeVar3.l0, tzg.e(-1, e38.p2, 48));
        csd csdVar = new csd((byte) 22, activity, yqeVar3);
        yqeVar3.R = csdVar;
        csdVar.setOrientation(0);
        yqeVar3.R.setPadding(0, 0, 0, an.M(30.0f));
        yqeVar3.R.setClipToPadding(false);
        yqeVar3.R.setContentDescription(qo6.M0(2131742747, null));
        yqeVar3.R.setOnClickListener(new kqe(yqeVar3, (byte) 3));
        yqeVar3.T = new w8(activity, upeVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        yqeVar3.S = frameLayout;
        frameLayout.addView(yqeVar3.T, tzg.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        yqeVar3.S.setVisibility(8);
        yqeVar3.S.setOnClickListener(new kqe(yqeVar3, (byte) 4));
        h7 h7Var = new h7(activity, upeVar);
        yqeVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        yqeVar3.W = textView;
        textView.setText(qo6.M0(2131742936, null));
        yqeVar3.W.setTextSize(1, 15.0f);
        yqeVar3.W.setTypeface(an.o());
        yqeVar3.W.setTextColor(-1);
        yqeVar3.W.setGravity(17);
        vz0 vz0Var = new vz0((byte) 9, activity, yqeVar3);
        yqeVar3.X = vz0Var;
        vz0Var.setTextSize(1, 15.0f);
        yqeVar3.X.setTextColor(-1);
        yqeVar3.X.setGravity(17);
        yqeVar3.X.setText(qo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(zfe.k(user, true), yqeVar3.X.getPaint(), an.M(300.0f), TextUtils.TruncateAt.END)));
        yqeVar3.V.setVisibility(8);
        yqeVar3.V.addView(yqeVar3.W);
        yqeVar3.V.addView(yqeVar3.X, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        yqeVar3.V.setPadding(an.M(18.0f), an.M(80.0f), an.M(18.0f), an.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            vg0 vg0Var = new vg0(activity);
            vg0[] vg0VarArr = yqeVar3.Z;
            vg0VarArr[i5] = vg0Var;
            vg0VarArr[i5].getImageReceiver().V0 = true;
            yqeVar3.R.addView(vg0VarArr[i5], tzg.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        uqe uqeVar = new uqe(yqeVar3, activity);
        yqeVar3.b0 = uqeVar;
        uqeVar.setOrientation(1);
        yqeVar3.b0.setFocusable(true);
        yqeVar3.b0.setFocusableInTouchMode(true);
        yqeVar3.H = new g06(activity);
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        g06 g06Var = yqeVar3.H;
        int i6 = yqeVar3.a;
        g06Var.b.m(oz5.m(i6, 0, user), null, je0Var, user);
        yqeVar3.H.setRoundRadius(an.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        yqeVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        yqeVar3.I.setText(p24.m(b03.m(0, user.first_name, user.last_name), yqeVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        yqeVar3.I.setMaxLines(2);
        yqeVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        yqeVar3.I.setTextColor(-1);
        yqeVar3.I.setGravity(1);
        yqeVar3.I.setImportantForAccessibility(2);
        yqeVar3.b0.addView(yqeVar3.I, tzg.t(-2, -2, 1, 8, 0, 8, 6));
        use useVar = new use(activity);
        useVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            useVar.a[i7] = new TextView(activity);
            useVar.a[i7].setTextSize(1, 15.0f);
            useVar.a[i7].setTextColor(-1);
            useVar.a[i7].setGravity(1);
            useVar.addView(useVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        useVar.c = frameLayout2;
        c59 c59Var = new c59(useVar, activity, upeVar);
        c59Var.setTextSize(1, 15.0f);
        c59Var.setTextColor(-1);
        c59Var.setGravity(1);
        c59Var.setPadding(an.M(12.0f), an.M(2.0f), an.M(12.0f), an.M(2.0f));
        c59Var.setText(qo6.M0(2131742662, null));
        frameLayout2.addView(c59Var, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        useVar.addView(frameLayout2, tzg.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        useVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        useVar.addView(textView3, tzg.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131742698, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new cqe(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        yse yseVar = new yse(activity);
        useVar.d = yseVar;
        useVar.addView(yseVar, tzg.c(-2.0f, -1));
        yqeVar3.J = useVar;
        WeakHashMap weakHashMap2 = sne.a;
        useVar.setImportantForAccessibility(4);
        yqeVar3.b0.addView(yqeVar3.J, tzg.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            xqe xqeVar = new xqe(activity);
            yqeVar3.K = xqeVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                xqeVar.setVisibility(8);
                yqeVar3.b0.addView(yqeVar3.K, tzg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            af0 af0Var = xqeVar.b;
            af0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                af0Var.j(i10, i6, kq7.w1(i6).f2(dm3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            af0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && dm3.n(groupParticipants.get(0).peer) == j2))) {
                xqeVar.setVisibility(8);
            } else {
                xqeVar.c = new eod(qo6.H(',', "Participants", max), 14.0f, an.o());
                xqeVar.setVisibility(0);
                xqeVar.invalidate();
            }
            yqeVar3.b0.addView(yqeVar3.K, tzg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        yqeVar3.b0.setClipChildren(false);
        yqeVar3.b0.setClipToPadding(false);
        yqeVar3.b0.setPadding(0, 0, 0, an.M(15.0f));
        yqeVar3.Y = new pa4(activity);
        yqeVar3.U = new dr0(activity, upeVar);
        yqeVar3.Y.setAlpha(0.0f);
        yqeVar3.U.setVisibility(8);
        tqeVar.addView(yqeVar3.H, tzg.d(e38.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.b0, tzg.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.S, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.V, tzg.d(e38.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.R, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.Y, tzg.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        tqeVar.addView(yqeVar3.U, tzg.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        yqeVar3.m0 = new vpe(activity);
        yqeVar3.e = new ute(activity, upeVar);
        yqeVar3.f = new ute(activity, upeVar);
        yqeVar3.h = new ute(activity, upeVar);
        yqeVar3.n = new vqe(activity, 52.0f);
        yqeVar3.e.setTranslationY(an.M(100.0f));
        yqeVar3.e.setScaleX(0.0f);
        yqeVar3.e.setScaleY(0.0f);
        yqeVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yqeVar3.f.setTranslationY(an.M(100.0f));
        yqeVar3.f.setScaleX(0.0f);
        yqeVar3.f.setScaleY(0.0f);
        yqeVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yqeVar3.h.setTranslationY(an.M(100.0f));
        yqeVar3.h.setScaleX(0.0f);
        yqeVar3.h.setScaleY(0.0f);
        yqeVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yqeVar3.n.setTranslationY(an.M(100.0f));
        yqeVar3.n.setScaleX(0.0f);
        yqeVar3.n.setScaleY(0.0f);
        yqeVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yqeVar3.m0.addView(yqeVar3.e);
        yqeVar3.m0.addView(yqeVar3.f);
        yqeVar3.m0.addView(yqeVar3.h);
        yqeVar3.m0.addView(yqeVar3.n);
        o4 o4Var = new o4(activity);
        yqeVar3.i0 = o4Var;
        o4Var.setListener(new wqe(yqeVar3));
        yqeVar3.i0.setScaleX(1.15f);
        yqeVar3.i0.setScaleY(1.15f);
        tqeVar.addView(yqeVar3.m0, tzg.e(-1, -2, 80));
        float f = an.S1() ? 100 : 27;
        tqeVar.addView(yqeVar3.i0, tzg.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        yqeVar3.M = imageView;
        imageView.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
        yqeVar3.M.setImageResource(R.drawable.msg_addcontact);
        yqeVar3.M.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        tqeVar.addView(yqeVar3.M, tzg.e(56, 56, 53));
        m6h.a(yqeVar3.M);
        ImageView imageView2 = new ImageView(activity);
        yqeVar3.L = imageView2;
        imageView2.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
        yqeVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        yqeVar3.L.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        yqeVar3.L.setContentDescription(qo6.M0(2131753710, null));
        tqeVar.addView(yqeVar3.L, tzg.e(56, 56, 51));
        m6h.a(yqeVar3.L);
        byte b2 = 6;
        x61 x61Var = new x61(activity, b2);
        yqeVar3.O = x61Var;
        x61Var.setContentDescription(qo6.M0(2131742684, null));
        yqeVar3.O.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
        yqeVar3.O.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        tqeVar.addView(yqeVar3.O, tzg.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        yqeVar3.O.setAlpha(0.0f);
        yqeVar3.O.setOnClickListener(new kqe(yqeVar3, (byte) 5));
        yqeVar3.L.setOnClickListener(new kqe(yqeVar3, b2));
        yqeVar3.M.setOnClickListener(new tld(yqeVar3, activity, (byte) 16));
        if (yqeVar3.x0.b) {
            yqeVar3.L.setVisibility(8);
            yqeVar3.M.setVisibility(8);
        }
        ore oreVar = new ore(activity);
        oreVar.a = new HashMap();
        oreVar.b = new ArrayList();
        oreVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        oreVar.r = textPaint;
        oreVar.setOrientation(1);
        oreVar.n = upeVar;
        TransitionSet transitionSet = new TransitionSet();
        oreVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(an.M(14.0f));
        yqeVar3.P0 = oreVar;
        oreVar.setGravity(80);
        yqeVar3.P0.setOnViewsUpdated(new jqe(yqeVar3, b3));
        tqeVar.addView(yqeVar3.P0, tzg.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        nte nteVar = new nte(activity, 3, upeVar, true);
        nteVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        nteVar.O = alignment;
        nteVar.d = -1L;
        nteVar.u0 = new jqe(yqeVar3, b2);
        nteVar.a0 = true;
        nteVar.h = an.M(320.0f);
        nteVar.e = true;
        nteVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        nteVar.s(8.0f);
        yqeVar3.Q0 = nteVar;
        nteVar.v(qo6.M0(2131743703, null));
        tqeVar.addView(yqeVar3.Q0, tzg.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        nte nteVar2 = new nte(activity, 1, upeVar, false);
        nteVar2.r(true);
        nteVar2.O = alignment;
        nteVar2.d = 4000L;
        nteVar2.a0 = true;
        nteVar2.h = an.M(320.0f);
        nteVar2.e = true;
        nteVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        nteVar2.s(8.0f);
        yqeVar3.R0 = nteVar2;
        nteVar2.v(qo6.M0(2131742747, null));
        tqeVar.addView(yqeVar3.R0, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        yqeVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!yqeVar3.X0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                yqeVar3.X0 = phoneCall != null && phoneCall.video;
            }
            yqeVar3.f();
        }
        rqeVar2.addView(tqeVar);
        if (z) {
            yqeVar3.I0 = 0.0f;
            yqeVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                yqeVar3.g0.setStub(sre.d().s);
                yqeVar3.h0.setStub(sre.d().r);
            }
            yqeVar3.x0.setAlpha(0.0f);
            yqeVar3.y();
            yqeVar3.H0 = true;
            sre.W = true;
            if (sre.Y != null) {
                sre.X.getClass();
                throw null;
            }
            yqeVar3.O0.d();
            an.i3(new jqe(yqeVar3, (byte) 11), 32L);
        } else {
            yqeVar3.I0 = 1.0f;
            yqeVar3.x();
        }
        tre.d();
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
        this.c0.animate().cancel();
        float f7 = sre.d().d.x + sre.d().I;
        float f8 = sre.d().d.y + sre.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        sre.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        gqe gqeVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = gqeVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = xr1.f(sre.d().f, 0.25f, 0.4f, (sre.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - an.M(4.0f);
                f6 = xr1.f(sre.d().h, 0.25f, 0.4f, (sre.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - an.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((gqeVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? an.M(4.0f) : 0.0f;
        final float M2 = (an.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            sre.X.getClass();
        } else {
            f9 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.c0.setScaleX(f);
                this.c0.setScaleY(f);
                this.c0.setTranslationX(f11);
                this.c0.setTranslationY(measuredHeight);
                this.c0.setCornerRadius(M2);
                this.c0.setAlpha(f9);
            }
            this.g0.setScaleX(0.25f);
            this.g0.setScaleY(0.25f);
            this.g0.setTranslationX(measuredWidth2);
            this.g0.setTranslationY(measuredHeight2);
            f2 = 0.25f;
            this.g0.setRoundCorners((an.M(6.0f) * 1.0f) / 0.25f);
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
        this.I0 = z ? 0.0f : 1.0f;
        x();
        final float f12 = f2;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nqe
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                yqe yqeVar = yqe.this;
                yqeVar.I0 = f13;
                yqeVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    yqeVar.c0.setScaleX(f14);
                    yqeVar.c0.setScaleY(f14);
                    yqeVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    yqeVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    yqeVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    yqeVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                yqeVar.g0.setScaleX(f15);
                yqeVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                yqeVar.g0.setTranslationX(f17);
                yqeVar.g0.setTranslationY(f18);
                yqeVar.g0.setRoundCorners(((an.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!yqeVar.c0.T) {
                    yqeVar.h0.d(false, floatValue);
                }
                yqeVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        e38.e().n(this, e38.X4);
        e38.f(this.a).n(this, e38.V4);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.F2);
        e38.e().n(this, e38.P5);
        gge ggeVar = this.Q;
        if (ggeVar != null) {
            ggeVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            jte jteVar = this.x;
            byte b = 1;
            if (jteVar.O && z != jteVar.I) {
                jteVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                jteVar.c = ofFloat;
                ofFloat.addUpdateListener(new ite(jteVar, b));
                jteVar.c.setInterpolator(d93.f);
                jteVar.c.setDuration(200L);
                jteVar.c.start();
            }
            if (z) {
                int i = pxa.b1;
                if (i < 2) {
                    pxa.b1 = i + 2;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", pxa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                an.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(an.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(d93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(d93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(an.M(140.0f));
                d93 d93Var = d93.f;
                g19.u(translationY, d93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-an.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new oqe(this, (byte) 3)).setInterpolator(d93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(d93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                d93 d93Var2 = d93.f;
                duration.setInterpolator(d93Var2).setListener(new pp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(d93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-an.M(120.0f)).setListener(new oqe(this, (byte) 4)).setDuration(250L).setInterpolator(d93Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V4) {
            if (this.s0 != 17 || VoIPService.getSharedInstance() == null) {
                return;
            }
            this.h0.d.e();
            this.g0.d.e();
            this.f0.e();
            f();
            VoIPService.getSharedInstance().registerStateListener(this);
            return;
        }
        if (i == e38.r4) {
            v(true);
            return;
        }
        if (i == e38.F2) {
            this.x0.b();
            return;
        }
        if (i == e38.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == e38.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        yqe yqeVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            yqeVar = this;
            ofFloat.addUpdateListener(new d25(yqeVar, this.i1, this.b1, this.c1, (byte) 2));
            yqeVar.l1.addListener(new oqe(yqeVar, b));
            yqeVar.l1.setDuration(350L);
            yqeVar.l1.setInterpolator(d93.f);
            yqeVar.l1.start();
        } else {
            yqeVar = this;
        }
        yqeVar.k1 = false;
        yqeVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new pqe(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new qqe(this), EglBase.CONFIG_PLAIN, new are());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        sqe sqeVar = this.r0;
        if (sqeVar != null) {
            sqeVar.a(false, false);
            return;
        }
        if (this.p0 && this.q0 && this.K0) {
            this.K0 = false;
            this.c0.setRelativePosition(this.d0);
            this.e0 = false;
            this.t0 = this.s0;
            y();
            return;
        }
        if (this.F0) {
            c(false);
            return;
        }
        if (this.V.getVisibility() == 8) {
            if (!this.G0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isConverting()) {
                this.x0.b();
                return;
            }
            if (this.J0 || p1 == null) {
                return;
            }
            byte b = 1;
            this.J0 = true;
            if (VoIPService.getSharedInstance() != null) {
                int measuredHeight = p1.x0.getMeasuredHeight();
                yqe yqeVar = p1;
                sre.f(yqeVar.b, yqeVar.a, yqeVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    sre.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (sre.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                d93 d93Var = d93.f;
                duration.setInterpolator(d93Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                sre.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new oqe(this, b));
                a.setDuration(350L);
                a.setInterpolator(d93Var);
                a.start();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.i0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.i0;
            ValueAnimator valueAnimator = o4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.f0 = null;
                o4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.i0;
        ValueAnimator valueAnimator2 = o4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.f0 = null;
            o4Var2.b0.stop();
        }
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, qo6.M0(2131742856, null), false, false);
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
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = an.M(24.0f);
        final int M2 = an.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lqe
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                yqe yqeVar = yqe.this;
                yqeVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                yqeVar.i0.requestLayout();
            }
        });
        o4 o4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, (Property<o4, Float>) View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, (Property<o4, Float>) View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, (Property<o4, Float>) View.ALPHA, o4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ah8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        an.i3(new jqe(this, (byte) 7), 133L);
    }

    public final void j(ute uteVar, VoIPService voIPService) {
        if (!this.q0) {
            uteVar.d(2, false, false);
            uteVar.setOnBtnClickedListener(null);
            uteVar.setEnabled(false);
        } else {
            uteVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                uteVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                uteVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            uteVar.setOnBtnClickedListener(new fl8((Object) this, (Object) voIPService, (Object) uteVar, (byte) 19));
        }
    }

    public final void k(ute uteVar, VoIPService voIPService, boolean z) {
        uteVar.d(1, voIPService.isMicMute(), false);
        gqe gqeVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = gqeVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(gqeVar.O, isMicMute ? 1.0f : 0.0f);
            gqeVar.j0 = ofFloat;
            ofFloat.addUpdateListener(gqeVar.k0);
            gqeVar.j0.setDuration(150L);
            gqeVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            gqeVar.O = isMicMute ? 1.0f : 0.0f;
            gqeVar.invalidate();
        }
        uteVar.setOnBtnClickedListener(new iqe(this, (byte) 4));
    }

    public final void l(final ute uteVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            uteVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            uteVar.d(5, true, false);
        } else {
            uteVar.d(5, false, false);
            i = 1;
        }
        uteVar.setEnabled(true);
        uteVar.setOnBtnClickedListener(new ste() { // from class: mqe
            @Override // ste
            public final void c(tte tteVar) {
                if (VoIPService.getSharedInstance() != null) {
                    yqe yqeVar = yqe.this;
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(yqeVar.b, false, Integer.valueOf(i));
                    yqeVar.l(uteVar, voIPService);
                }
            }
        });
    }

    public final void m(ute uteVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            uteVar.d(3, true, false);
            uteVar.setOnClickListener(null);
            uteVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            uteVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            uteVar.d(3, false, z);
        } else {
            uteVar.d(3, false, z);
        }
        uteVar.setOnBtnClickedListener(new iqe(this, (byte) 5));
        uteVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        g06 g06Var = this.H;
        byte b = 8;
        if (!z) {
            g06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (g06Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    g06 g06Var2 = this.H;
                    if (z2) {
                        g06Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(d93.f).start();
                    } else {
                        g06Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-an.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(d93.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(an.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (g06Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(d93.f).setListener(new oqe(this, b)).start();
        }
        this.H.setTag(z3 ? 1 : null);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        this.t0 = this.s0;
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        this.t0 = this.s0;
        if (i2 == 2 && !this.X0) {
            this.X0 = true;
        }
        tre.d();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        mte mteVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (mteVar = this.w) == null) {
            return;
        }
        int i2 = mteVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            an.i3(new hhe(this, i, b), 400L);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        int i2 = this.s0;
        if (i2 != i) {
            this.t0 = i2;
            this.s0 = i;
            if (this.x0 != null) {
                y();
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
        this.t0 = this.s0;
        if (z && !this.X0) {
            this.X0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        sa3 sa3Var = new sa3(0, null, this.b);
        boolean[] zArr = new boolean[3];
        sa3Var.V = qo6.M0(2131742853, null);
        sa3Var.X = charSequence;
        sa3Var.p0 = qo6.M0(2131747396, null);
        sa3Var.q0 = null;
        sa3Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) sa3Var.d(-(i + 1))) != null) {
                qsd.X(textView, ord.k7, sa3Var.m1);
            }
        }
        sa3Var.setCanceledOnTouchOutside(true);
        sa3Var.setOnDismissListener(new ar8(this, (byte) 16));
    }

    public final void q(int i, boolean z) {
        AnimatorSet animatorSet;
        if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
            this.c0.setUiVisible(this.A0);
        }
        if (!z && (animatorSet = this.D0) != null) {
            animatorSet.removeAllListeners();
            this.D0.cancel();
        }
        gqe gqeVar = this.c0;
        if (i != 0) {
            boolean z2 = (gqeVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            gqe gqeVar2 = this.c0;
            if (!z) {
                gqeVar2.setVisibility(0);
            } else if (gqeVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
                if (this.c0.getVisibility() == 8) {
                    this.c0.setAlpha(0.0f);
                    this.c0.setScaleX(0.7f);
                    this.c0.setScaleY(0.7f);
                    this.c0.setVisibility(0);
                }
                AnimatorSet animatorSet2 = this.D0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.D0.cancel();
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<gqe, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<gqe, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<gqe, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                gqe gqeVar3 = this.c0;
                if (gqeVar3.H < 0.0f) {
                    gqeVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            gqeVar.setVisibility(8);
        } else if (gqeVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            gqe gqeVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(gqeVar4, (Property<gqe, Float>) View.ALPHA, gqeVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                gqe gqeVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gqeVar5, (Property<gqe, Float>) View.SCALE_X, gqeVar5.getScaleX(), 0.7f);
                gqe gqeVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(gqeVar6, (Property<gqe, Float>) View.SCALE_Y, gqeVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new oqe(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(d93.f);
            this.D0.setStartDelay(50L);
            this.D0.start();
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = this.A0;
        yrb yrbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                d93 d93Var = d93.f;
                translationY.setInterpolator(d93Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(d93Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(yrbVar);
                this.S0.setDuration(150L).setInterpolator(d93Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L);
            d93 d93Var2 = d93.f;
            duration.setInterpolator(d93Var2).start();
            this.L.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(d93Var2).start();
            this.M.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(d93Var2).start();
            this.R.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(d93Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-an.M(10.0f)).setInterpolator(d93Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-an.M(10.0f)).setInterpolator(d93Var2).start();
            this.m0.animate().alpha(0.0f).translationY(an.M(10.0f)).setDuration(150L).setInterpolator(d93Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(yrbVar);
            this.S0.setDuration(150L).setInterpolator(d93Var2);
            this.S0.start();
            an.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = e38.f2;
            this.A0 = z;
            rqe rqeVar = this.x0;
            if (z) {
                rqeVar.setSystemUiVisibility(rqeVar.getSystemUiVisibility() | 4);
            } else {
                rqeVar.setSystemUiVisibility(rqeVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(d93.f).start();
        }
        i = 0;
        this.A0 = z;
        rqe rqeVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(d93.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            jqe jqeVar = this.V0;
            an.r(jqeVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                an.i3(jqeVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? qo6.M0(2131754727, null) : qo6.M0(2131754728, null));
            }
            if (this.q0) {
                this.h0.c();
                sharedInstance.setVideoState(false, 0);
                sharedInstance.clearCamera();
                this.t0 = this.s0;
                y();
                return;
            }
            if (this.r0 == null) {
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                this.x0.setLockOnScreen(true);
                this.f.getLocationOnScreen(new int[2]);
                sqe sqeVar = new sqe(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = sqeVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    sqeVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                }
                this.s.addView(this.r0);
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
                d93 d93Var = d93.f;
                transitionSet.addTransition(duration.setInterpolator(d93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(d93Var));
                transitionSet.excludeChildren(ate.class, true);
                transitionSet.excludeChildren(ute.class, true);
                TransitionManager.beginDelayedTransition(this.m0, transitionSet);
            }
            int i = this.s0;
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
                    if (sharedInstance.isScreencast() || !(this.q0 || this.p0)) {
                        l(this.e, sharedInstance);
                        this.O.animate().alpha(0.0f).start();
                    } else {
                        j(this.e, sharedInstance);
                        if (this.A0) {
                            this.O.animate().alpha(1.0f).start();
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
                if (p1 == null) {
                    return;
                }
                if (sharedInstance.isScreencast() || !(this.q0 || this.p0)) {
                    l(this.e, sharedInstance);
                    this.O.setTag(null);
                    this.O.animate().alpha(0.0f).start();
                } else {
                    j(this.e, sharedInstance);
                    if (this.A0) {
                        this.O.setTag(1);
                        this.O.animate().alpha(1.0f).start();
                    }
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, qo6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new kqe(this, null == true ? 1 : 0));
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
                this.n.J = i2;
            }
            w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0158  */
    /* JADX WARN: Type inference failed for: r0v17, types: [vg0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [pn] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [vg0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [vg0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [vg0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        gn gnVar;
        String[] strArr;
        TLRPC.Document document;
        ?? r0;
        int i;
        if (this.E0 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        boolean z3 = false;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(sharedInstance.getEncryptionKey());
            byteArrayOutputStream.write(sharedInstance.getGA());
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            mk4.g(e, false);
            bArr = null;
        }
        if (bArr != null) {
            String[] emojifyForCall = EncryptionKeyEmojifier.emojifyForCall(Utilities.o(bArr.length, bArr));
            int i2 = 0;
            while (true) {
                r6 = this.Z;
                drawableArr = this.a0;
                if (i2 >= 4) {
                    break;
                }
                p24.k(emojifyForCall[i2]);
                l24 g = p24.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, an.M(40.0f), an.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(an.M(28.0f));
                    CharSequence m = p24.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        m24[] m24VarArr = (m24[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), m24.class);
                        ao[] aoVarArr = (ao[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), ao.class);
                        if (m24VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - m24VarArr.length) - (aoVarArr == null ? z3 ? 1 : 0 : aoVarArr.length) <= 0) {
                                int length = m24VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    m24 m24Var = m24VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = q57.e0(i3).n0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new rx9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = m24Var.d.replace("️", "");
                                        ArrayList<TLRPC.Document> arrayList = n0.documents;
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
                                            if (TextUtils.equals(vh7.W(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof pn) && ((pn) drawable).h() == document.id) {
                                r0 = (pn) drawableArr[i2];
                            } else {
                                pn pnVar = new pn(21, i3, document);
                                drawableArr[i2] = pnVar;
                                r0 = pnVar;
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
                if (drawable2 instanceof l24) {
                    z2 = ((l24) drawable2).a();
                } else {
                    if ((drawable2 instanceof pn) && (gnVar = ((pn) drawable2).k) != null) {
                        Drawable drawable3 = gnVar.e0;
                        if (!(drawable3 instanceof l24) || ((l24) drawable3).a()) {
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
                this.E0 = true;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (r6[i8].getVisibility() != 0) {
                        r6[i8].setVisibility(0);
                        if (z) {
                            r6[i8].setAlpha(0.0f);
                            r6[i8].setScaleX(0.0f);
                            r6[i8].setScaleY(0.0f);
                            g19.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), d93.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new jqe(this, (byte) 9), 1000L);
            }
        }
    }

    public final void w() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int i = sharedInstance.isBluetoothOn() ? R.drawable.calls_bluetooth : VoipAudioManager.get().isSpeakerphoneOn() ? R.drawable.calls_speaker : sharedInstance.isHeadsetPlugged() ? R.drawable.calls_menu_headset : R.drawable.calls_menu_phone;
        int i2 = this.N;
        x61 x61Var = this.O;
        if (i2 != i) {
            an.Q3(x61Var, i);
        } else {
            x61Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(gr2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(gr2.p(-16777216, (int) (127.5f * this.I0)));
        tqe tqeVar = this.s;
        if (tqeVar != null) {
            tqeVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b7  */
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
        int i2;
        boolean z6;
        int childsHight;
        gqe gqeVar;
        gqe gqeVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        xse xseVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        boolean z11;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        d93 d93Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        TL_phone.PhoneCall phoneCall2;
        float f3;
        boolean z12;
        boolean z13;
        TextView textView;
        byte b;
        if (this.J0 || this.H0) {
            return;
        }
        boolean z14 = true;
        boolean z15 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(qo6.M0(2131742864, null), true, z15);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(qo6.M0(2131742853, null), false, z15);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        an.i3(new jqe(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(an.X2(qo6.a0("VoipPeerIncompatible", null, 2131742708, b03.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = qo6.a0("VoipPeerVideoOutdated", null, 2131742706, zfe.k(user, true));
                            boolean[] zArr = new boolean[1];
                            sa3 sa3Var = new sa3(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            sa3Var.V = qo6.M0(2131742853, null);
                            sa3Var.X = an.X2(a0);
                            String M0 = qo6.M0(2131752532, null);
                            iqe iqeVar = new iqe(this, (byte) 1);
                            sa3Var.r0 = M0;
                            sa3Var.s0 = iqeVar;
                            String M02 = qo6.M0(2131742705, null);
                            m6a m6aVar = new m6a((Object) this, (Object) zArr, (byte) 29);
                            sa3Var.p0 = M02;
                            sa3Var.q0 = m6aVar;
                            sa3Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) sa3Var.d(-(i7 + 1))) != null) {
                                    qsd.X(textView, ord.k7, sa3Var.m1);
                                }
                            }
                            sa3Var.setCanceledOnTouchOutside(true);
                            sa3Var.setOnDismissListener(new bh(this, zArr, (byte) 17));
                        } else {
                            p(an.X2(qo6.a0("VoipPeerOutdated", null, 2131742707, zfe.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(an.X2(qo6.a0(null, null, 2131752549, b03.m(0, user.first_name, user.last_name))));
                        dl.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(qo6.M0(2131742855, null));
                    } else {
                        an.i3(new jqe(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z16 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z16 || this.J0) {
                                an.i3(new jqe(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i8 = an.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - an.M(52.0f)) / 2)) - an.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    an.i3(new mge(this, sharedInstance, (byte) 27), 2L);
                                    b = 0;
                                } else {
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = an.M(18.0f);
                                    layoutParams.leftMargin = an.M(18.0f);
                                    int M2 = an.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.Y.a(new hqe(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                dr0 dr0Var = this.U;
                                iqe iqeVar2 = new iqe(this, b);
                                gk9[] gk9VarArr = (gk9[]) dr0Var.d;
                                dr0Var.e = iqeVar2;
                                pga pgaVar = (pga) dr0Var.c;
                                pgaVar.setVisibility(b);
                                ((FrameLayout) dr0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pgaVar, (Property<pga, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pgaVar, (Property<pga, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pgaVar, (Property<pga, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(pgaVar, (Property<pga, Float>) property4, an.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(d93.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < gk9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    gk9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gk9VarArr[i9], (Property<gk9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gk9VarArr[i9], (Property<gk9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(gk9VarArr[i9], (Property<gk9, Float>) property3, fArr3);
                                    gk9 gk9Var = gk9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = an.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(gk9Var, (Property<gk9, Float>) property4, fArr4);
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
                                    f4 = 0.0f;
                                }
                                int i11 = i6;
                                animatorSet.start();
                                if (this.F0) {
                                    this.F0 = false;
                                    ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    d93 d93Var2 = d93.f;
                                    duration.setInterpolator(d93Var2).setListener(new pp4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(d93Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-an.M(120.0f)).setListener(new pp4(this.S)).setDuration(250L).setInterpolator(d93Var2).start();
                                }
                                for (vg0 vg0Var : this.Z) {
                                    vg0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(d93.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new oqe(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                d93 d93Var3 = d93.f;
                                g19.u(alpha, d93Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                yse yseVar = this.J.d;
                                yseVar.n = true;
                                yseVar.invalidate();
                                g06 g06Var = this.H;
                                g06Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = g06Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                g06Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = g06Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(g06Var, (Property<g06, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = g06Var.getTranslationY();
                                fArr6[1] = -an.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(g06Var, (Property<g06, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = g06Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(g06Var, (Property<g06, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = g06Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(g06Var, (Property<g06, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                g06Var.c.setInterpolator(d93Var3);
                                g06Var.c.setDuration(300L);
                                g06Var.c.setStartDelay(250L);
                                g06Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                sqe sqeVar = this.r0;
                                if (sqeVar != null) {
                                    sqeVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(qo6.M0(2131742854, null), true, z15);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(qo6.M0(2131742663, null), true, z15);
                            break;
                        case 14:
                            this.J.b(qo6.M0(2131742691, null), true, z15);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(qo6.M0(2131742743, null), false, z15);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(qo6.M0(2131742742, null), false, z15);
                                    this.i0.setTranslationY(-an.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(qo6.M0(2131742745, null), false, z15);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(qo6.M0(2131742690, null), true, z15);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(qo6.M0(2131742937, null), false, z15);
                            this.i0.setRetryMod(true);
                            this.q0 = false;
                            this.p0 = false;
                            z = false;
                            z2 = false;
                            break;
                    }
                    if (this.r0 == null) {
                        return;
                    }
                    boolean z17 = this.p0 || this.q0;
                    if (sharedInstance != null) {
                        this.p0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z12 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z13 = false;
                                this.q0 = z13;
                                if (z13 && !this.X0) {
                                    this.X0 = z12;
                                }
                            }
                        } else {
                            z12 = true;
                        }
                        z13 = z12;
                        this.q0 = z13;
                        if (z13) {
                            this.X0 = z12;
                        }
                    }
                    if (z15) {
                        this.c0.b();
                        this.d0.b();
                    }
                    if (this.p0) {
                        if (this.H0) {
                            f3 = 1.0f;
                        } else {
                            f3 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        xse xseVar2 = this.g0;
                        if (z15) {
                            xseVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            xseVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                xse xseVar3 = this.g0;
                                if (z15) {
                                    xseVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    xseVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || an.J1(this.b)) ? false : true;
                            o(z15, z17);
                            M = this.H.getTag() != null ? 0 : an.M(135.0f) + an.M(12.0f);
                            if (z15) {
                                this.i0.setVisibility(z14 ? 0 : 8);
                            } else {
                                if (z14 && this.i0.getTag() == null) {
                                    this.i0.animate().setListener(null).cancel();
                                    if (this.i0.getVisibility() == 8) {
                                        this.i0.setVisibility(0);
                                        this.i0.setAlpha(0.0f);
                                    }
                                    this.i0.animate().alpha(1.0f);
                                }
                                if (!z14 && this.i0.getTag() != null) {
                                    this.i0.animate().setListener(null).cancel();
                                    this.i0.animate().setListener(new oqe(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.i0.setEnabled(z14);
                            this.i0.setTag(!z14 ? 1 : null);
                            this.x0.setLockOnScreen(this.M0);
                            z5 = this.s0 != 3 && (this.q0 || this.p0);
                            this.C0 = z5;
                            if (!z5 && !this.A0) {
                                r(true);
                            }
                            if (this.A0 && this.C0 && !this.U0 && sharedInstance != null) {
                                an.i3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i12 = this.s0;
                            boolean z18 = i12 == 11 && this.A0;
                            boolean z19 = (!z14 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z15) {
                                imageView.setVisibility(z18 ? 0 : 8);
                                this.L.setAlpha(z18 ? 1.0f : 0.0f);
                                this.M.setVisibility(z19 ? 0 : 8);
                                this.M.setAlpha(z19 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0));
                            } else {
                                if (z18) {
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView.getVisibility() != 0) {
                                        this.L.setVisibility(0);
                                        f = 0.0f;
                                        this.L.setAlpha(0.0f);
                                    } else {
                                        f = 0.0f;
                                    }
                                    this.L.animate().alpha(f).start();
                                }
                                ImageView imageView2 = this.M;
                                if (z19) {
                                    imageView2.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView2.getVisibility() != 0) {
                                        this.M.setVisibility(0);
                                        f2 = 0.0f;
                                        this.M.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.M.animate().alpha(f2).start();
                                }
                                this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setInterpolator(d93.f).start();
                            }
                            i2 = this.s0;
                            if (i2 != 10 && i2 != 11) {
                                u(z15);
                            }
                            if (z2) {
                                this.J.e(z15);
                            }
                            this.J.d(z, z15);
                            if (this.H.getVisibility() == 0 && this.F0) {
                                M += an.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = xr1.i(lineCount, 2, an.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= an.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= an.M(60.0f);
                            }
                            if (z15) {
                                z6 = z17;
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    d93 d93Var4 = d93.f;
                                    duration2.setInterpolator(d93Var4).start();
                                    d93Var = d93Var4;
                                    z6 = z17;
                                } else {
                                    z6 = z17;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    d93Var = d93.f;
                                    duration3.setInterpolator(d93Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(d93Var).start();
                                }
                            }
                            this.y0 = M;
                            boolean z20 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.s0;
                            this.G0 = i13 == 11 && i13 != 17 && ((this.q0 && !z20) || this.p0);
                            if (sharedInstance != null) {
                                if (this.q0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.h0.setIsScreencast(sharedInstance.isScreencast());
                                this.h0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (xseVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z15) {
                                            ore oreVar = this.P0;
                                            oreVar.f = false;
                                            if (!oreVar.e && oreVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(oreVar, oreVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        ore oreVar2 = this.P0;
                                        if (isMicMute) {
                                            oreVar2.c("self-muted");
                                        } else {
                                            oreVar2.a(R.drawable.calls_mute_mini, qo6.M0(2131742731, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            ore oreVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                oreVar3.a(R.drawable.calls_mute_mini, qo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, oreVar3.b(zfe.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                oreVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            ore oreVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = oreVar4.b(zfe.k(user, i4));
                                                oreVar4.a(R.drawable.calls_camera_mini, qo6.a0("VoipUserCameraIsOff", null, 2131742673, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                oreVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            ore oreVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                oreVar5.a(R.drawable.calls_mute_mini, qo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, oreVar5.b(zfe.k(user, true))), "muted");
                                            } else {
                                                oreVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + an.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + an.M(14.0f));
                                                this.Q0.y();
                                                z10 = true;
                                                if (z15) {
                                                    ore oreVar6 = this.P0;
                                                    if (oreVar6.f) {
                                                        oreVar6.e = z10;
                                                        z11 = false;
                                                        an.i3(new mre(oreVar6, null == true ? 1 : 0), 700L);
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    oreVar6.f = z11;
                                                }
                                            }
                                        }
                                        if (this.P0.getChildCount() != 0) {
                                            z10 = true;
                                            this.Q0.f(true);
                                            if (z15) {
                                            }
                                        }
                                        z10 = true;
                                        if (z15) {
                                        }
                                    } else {
                                        xseVar = this.g0;
                                    }
                                }
                                videoSink = xseVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z15) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                ore oreVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                ore oreVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                ore oreVar42 = this.P0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.P0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.P0.getChildCount() != 0) {
                                }
                                z10 = true;
                                if (z15) {
                                }
                            }
                            childsHight = this.P0.getChildsHight();
                            gqeVar = this.d0;
                            if (gqeVar.getParent() == null && z15) {
                                gqeVar.a0 = childsHight;
                            } else {
                                gqeVar.a0 = childsHight;
                            }
                            gqeVar2 = this.c0;
                            if (gqeVar2.getParent() == null && z15) {
                                gqeVar2.a0 = childsHight;
                            } else {
                                gqeVar2.a0 = childsHight;
                            }
                            this.c0.setUiVisible(this.A0);
                            this.d0.setUiVisible(this.A0);
                            if (this.q0) {
                                z7 = true;
                                q(0, z15);
                            } else if (!this.p0 || this.K0) {
                                z7 = true;
                                q(1, z15);
                            } else {
                                q(2, z15);
                                z7 = true;
                            }
                            gqe gqeVar3 = this.d0;
                            if (z4) {
                                if (gqeVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new oqe(this, (byte) 6)).setDuration(150L).setInterpolator(d93.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (gqeVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                gqe gqeVar4 = this.d0;
                                gqeVar4.g0 = true;
                                gqeVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(d93.f).setStartDelay(150L).withEndAction(new jqe(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                jte jteVar = this.x;
                                if (jteVar.O && !jteVar.H) {
                                    jteVar.H = true;
                                    int M3 = an.M(12.0f);
                                    jteVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    jteVar.c = ofInt;
                                    ofInt.addUpdateListener(new ite(jteVar, (byte) 0));
                                    jteVar.c.setInterpolator(d93.g);
                                    jteVar.c.setDuration(200L);
                                    jteVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(an.M(106.0f) + iArr2[0], an.M(106.0f) + iArr2[1], this.t0 != -1);
                                    z9 = (!this.q0 || this.p0) ? z8 : false;
                                    this.y.setState(z9);
                                    this.x.setState(z9);
                                    this.r.e(z9);
                                    if (this.p0 && !z6 && this.j0) {
                                        this.j0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.l0;
                                    if (z9) {
                                        if (view.getVisibility() != 0) {
                                            this.l0.setVisibility(0);
                                            this.k0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.l0.setVisibility(4);
                                        this.k0.setVisibility(4);
                                    }
                                    jqe jqeVar = this.W0;
                                    an.r(jqeVar);
                                    if (this.s0 == 3) {
                                        an.i3(jqeVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z8 = true;
                            if (this.q0) {
                            }
                            this.y.setState(z9);
                            this.x.setState(z9);
                            this.r.e(z9);
                            if (this.p0) {
                                this.j0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.l0;
                            if (z9) {
                            }
                            jqe jqeVar2 = this.W0;
                            an.r(jqeVar2);
                            if (this.s0 == 3) {
                            }
                        }
                    }
                    i = 0;
                    if (this.q0) {
                    }
                    this.w.setVisibility(4);
                    z3 = this.q0;
                    if (z3) {
                    }
                    this.K0 = false;
                    if (z3) {
                    }
                    o(z15, z17);
                    if (this.H.getTag() != null) {
                    }
                    if (z15) {
                    }
                    this.i0.setEnabled(z14);
                    this.i0.setTag(!z14 ? 1 : null);
                    this.x0.setLockOnScreen(this.M0);
                    if (this.s0 != 3) {
                    }
                    this.C0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.A0) {
                        an.i3(this.V0, 3000L);
                        this.U0 = true;
                    }
                    int i122 = this.s0;
                    if (i122 == 11) {
                    }
                    if (!z14) {
                    }
                    ImageView imageView3 = this.L;
                    if (z15) {
                    }
                    i2 = this.s0;
                    if (i2 != 10) {
                        u(z15);
                    }
                    if (z2) {
                    }
                    this.J.d(z, z15);
                    if (this.H.getVisibility() == 0) {
                        M += an.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = xr1.i(lineCount, 2, an.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= an.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= an.M(60.0f);
                    if (z15) {
                    }
                    this.y0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.s0;
                    this.G0 = i132 == 11 && i132 != 17 && ((this.q0 && !z20) || this.p0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.P0.getChildsHight();
                    gqeVar = this.d0;
                    if (gqeVar.getParent() == null) {
                    }
                    gqeVar.a0 = childsHight;
                    gqeVar2 = this.c0;
                    if (gqeVar2.getParent() == null) {
                    }
                    gqeVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    gqe gqeVar32 = this.d0;
                    if (z4) {
                    }
                    this.c0.a();
                    this.d0.a();
                    w();
                    if (this.s0 == 3) {
                    }
                    z8 = true;
                    if (this.q0) {
                    }
                    this.y.setState(z9);
                    this.x.setState(z9);
                    this.r.e(z9);
                    if (this.p0) {
                    }
                    View view22 = this.l0;
                    if (z9) {
                    }
                    jqe jqeVar22 = this.W0;
                    an.r(jqeVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z15);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(qo6.M0(2131742864, null), true, z15);
                }
                z14 = false;
                z2 = false;
                if (this.r0 == null) {
                }
            } else {
                z2 = true;
                this.v0 = true;
                z = false;
                z14 = false;
                if (this.r0 == null) {
                }
            }
        }
        z = false;
        z14 = false;
        z2 = false;
        if (this.r0 == null) {
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }
}
