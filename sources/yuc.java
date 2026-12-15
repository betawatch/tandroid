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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yuc implements VoIPService.StateListener, ov7 {
    public static yuc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public lu5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public qwc G;
    public boolean G0;
    public xuc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public lvc M0;
    public amc N;
    public kxc N0;
    public syb O;
    public kxc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public s64 V;
    public float V0;
    public float W0;
    public float X0;
    public uuc Y;
    public float Y0;
    public guc Z;
    public float Z0;
    public final int a;
    public guc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public hxb c0;
    public float c1;
    public final TLRPC.User d;
    public twc d0;
    public int d1;
    public rxc e;
    public twc e0;
    public int e1;
    public rxc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public rxc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public vtc j0;
    public boolean j1;
    public twc k1;
    public boolean l1;
    public boolean m0;
    public vuc n;
    public boolean n0;
    public suc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public tuc s;
    public boolean s0;
    public float t0;
    public ruc u0;
    public int v0;
    public jxc w;
    public AccessibilityManager w0;
    public gxc x;
    public lxc y;
    public boolean z0;
    public final utc r = new utc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final wjb Q0 = new wjb(this, 21);
    public final juc S0 = new juc(this, 12);
    public final juc T0 = new juc(this, 13);
    public float f1 = 1.0f;

    public yuc(int i) {
        this.a = i;
        this.c = mj7.s1(i).X1(Long.valueOf(glc.h(i).e()));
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
        sv7.e().b(this, sv7.T4);
        sv7.f(i).b(this, sv7.R4);
        sv7.e().b(this, sv7.n4);
        sv7.e().b(this, sv7.F2);
        sv7.e().b(this, sv7.L5);
    }

    public static void h(int[] iArr, int i) {
        yuc yucVar = m1;
        if (yucVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    yucVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    yucVar.i(new hxa((byte) 12));
                } else if (!yucVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    jvc.h(yucVar.b, new juc(yucVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    yucVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    yucVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        yuc yucVar = m1;
        if (yucVar != null && yucVar.u0.getParent() == null) {
            yuc yucVar2 = m1;
            if (yucVar2 != null) {
                yucVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                ruc rucVar = m1.u0;
                if (rucVar != null) {
                    rucVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = pvc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        yuc yucVar3 = new yuc(i);
        yucVar3.b = activity;
        m1 = yucVar3;
        ruc rucVar2 = new ruc(activity, !z, yucVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        rucVar2.setLockOnScreen(m1.J0);
        yucVar3.u0 = rucVar2;
        iuc iucVar = new iuc(yucVar3, (byte) 3);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(rucVar2, iucVar);
        ((WindowManager) activity.getSystemService("window")).addView(rucVar2, dxc.a());
        yucVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        yucVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        tuc tucVar = new tuc(yucVar3, activity);
        tucVar.setClipToPadding(false);
        tucVar.setClipChildren(false);
        tucVar.setBackgroundColor(-16777216);
        yucVar3.x();
        yucVar3.s = tucVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        utc utcVar = yucVar3.r;
        yucVar3.w = new jxc(activity, z2, utcVar);
        twc twcVar = new twc(activity, false, true, false, false);
        yucVar3.d0 = twcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        twcVar.d.setScalingType(scalingType);
        yucVar3.d0.d.setEnableHardwareScaler(true);
        yucVar3.d0.d.setRotateTextureWithScreen(true);
        yucVar3.d0.b0 = (byte) 1;
        tucVar.addView(yucVar3.w, j3f.c(-1.0f, -1));
        TLRPC.User user = yucVar3.d;
        gxc gxcVar = new gxc(activity, user, utcVar);
        yucVar3.x = gxcVar;
        tucVar.addView(gxcVar, j3f.c(-1.0f, -1));
        lxc lxcVar = new lxc(activity);
        byte b = 2;
        if (ze6.e(512)) {
            int i2 = eyb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                lxcVar.a = new nxa(0);
            }
        }
        yucVar3.y = lxcVar;
        tucVar.addView(lxcVar, j3f.c(220.0f, -1));
        tucVar.addView(yucVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new hf0(orientation, new int[]{-14994098, -14328963}).f(ckd.J2(1), new h0c(yucVar3, (byte) 1), 0L);
        guc gucVar = new guc(activity);
        yucVar3.Z = gucVar;
        gucVar.setDelegate(new iuc(yucVar3, b));
        yucVar3.Z.d(1.0f, 1.0f);
        yucVar3.b0 = true;
        twc twcVar2 = new twc(activity, true, false);
        yucVar3.e0 = twcVar2;
        twcVar2.d.setIsCamera(true);
        yucVar3.e0.d.setUseCameraRotation(true);
        yucVar3.Z.setOnTapListener(new kuc(yucVar3, (byte) 1));
        yucVar3.e0.d.setMirror(true);
        yucVar3.Z.addView(yucVar3.e0);
        guc gucVar2 = new guc(activity);
        yucVar3.a0 = gucVar2;
        gucVar2.T = true;
        gucVar2.c(true, false);
        hxb hxbVar = new hxb(activity);
        yucVar3.c0 = hxbVar;
        hxbVar.setEnableHardwareScaler(true);
        yucVar3.c0.setIsCamera(false);
        yucVar3.c0.setFpsReduction(30.0f);
        yucVar3.c0.setScalingType(scalingType);
        yucVar3.a0.addView(yucVar3.c0, j3f.e(-1, -2, 17));
        yucVar3.a0.setOnTapListener(new kuc(yucVar3, b));
        yucVar3.a0.setVisibility(8);
        tucVar.addView(yucVar3.Z, j3f.c(-2.0f, -2));
        tucVar.addView(yucVar3.a0);
        View view = new View(activity);
        yucVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, hp2.o(-16777216, sv7.K1)}));
        tucVar.addView(yucVar3.h0, j3f.e(-1, sv7.p2, 80));
        View view2 = new View(activity);
        yucVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{hp2.o(-16777216, sv7.m1), 0}));
        tucVar.addView(yucVar3.i0, j3f.e(-1, sv7.p2, 48));
        syb sybVar = new syb((byte) 21, activity, yucVar3);
        yucVar3.O = sybVar;
        sybVar.setOrientation(0);
        yucVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
        yucVar3.O.setClipToPadding(false);
        yucVar3.O.setContentDescription(ii6.M0(2131742856, null));
        yucVar3.O.setOnClickListener(new kuc(yucVar3, (byte) 3));
        yucVar3.Q = new w8(activity, utcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        yucVar3.P = frameLayout;
        frameLayout.addView(yucVar3.Q, j3f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        yucVar3.P.setVisibility(8);
        yucVar3.P.setOnClickListener(new kuc(yucVar3, (byte) 4));
        h7 h7Var = new h7(activity, utcVar);
        yucVar3.S = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        yucVar3.T = textView;
        textView.setText(ii6.M0(2131743045, null));
        yucVar3.T.setTextSize(1, 15.0f);
        yucVar3.T.setTypeface(bm.o());
        yucVar3.T.setTextColor(-1);
        yucVar3.T.setGravity(17);
        ny0 ny0Var = new ny0((byte) 9, activity, yucVar3);
        yucVar3.U = ny0Var;
        ny0Var.setTextSize(1, 15.0f);
        yucVar3.U.setTextColor(-1);
        yucVar3.U.setGravity(17);
        yucVar3.U.setText(ii6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(tlc.k(user, true), yucVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
        yucVar3.S.setVisibility(8);
        yucVar3.S.addView(yucVar3.T);
        yucVar3.S.addView(yucVar3.U, j3f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        yucVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            mf0 mf0Var = new mf0(activity);
            mf0[] mf0VarArr = yucVar3.W;
            mf0VarArr[i5] = mf0Var;
            mf0VarArr[i5].getImageReceiver().S0 = true;
            yucVar3.O.addView(mf0VarArr[i5], j3f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        uuc uucVar = new uuc(yucVar3, activity);
        yucVar3.Y = uucVar;
        uucVar.setOrientation(1);
        yucVar3.Y.setFocusable(true);
        yucVar3.Y.setFocusableInTouchMode(true);
        yucVar3.E = new lu5(activity);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        lu5 lu5Var = yucVar3.E;
        int i6 = yucVar3.a;
        lu5Var.b.n(tt5.m(i6, 0, user), null, ad0Var, user);
        yucVar3.E.setRoundRadius(bm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        yucVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        yucVar3.F.setText(ry3.m(by2.m(0, user.first_name, user.last_name), yucVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        yucVar3.F.setMaxLines(2);
        yucVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        yucVar3.F.setTextColor(-1);
        yucVar3.F.setGravity(1);
        yucVar3.F.setImportantForAccessibility(2);
        yucVar3.Y.addView(yucVar3.F, j3f.t(-2, -2, 1, 8, 0, 8, 6));
        qwc qwcVar = new qwc(activity);
        qwcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            qwcVar.a[i7] = new TextView(activity);
            qwcVar.a[i7].setTextSize(1, 15.0f);
            qwcVar.a[i7].setTextColor(-1);
            qwcVar.a[i7].setGravity(1);
            qwcVar.addView(qwcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        qwcVar.c = frameLayout2;
        zw8 zw8Var = new zw8(qwcVar, activity, utcVar);
        zw8Var.setTextSize(1, 15.0f);
        zw8Var.setTextColor(-1);
        zw8Var.setGravity(1);
        zw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
        zw8Var.setText(ii6.M0(2131742771, null));
        frameLayout2.addView(zw8Var, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        qwcVar.addView(frameLayout2, j3f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        qwcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        qwcVar.addView(textView3, j3f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131742807, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new duc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        uwc uwcVar = new uwc(activity);
        qwcVar.d = uwcVar;
        qwcVar.addView(uwcVar, j3f.c(-2.0f, -1));
        yucVar3.G = qwcVar;
        WeakHashMap weakHashMap2 = trc.a;
        qwcVar.setImportantForAccessibility(4);
        yucVar3.Y.addView(yucVar3.G, j3f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            xuc xucVar = new xuc(activity);
            yucVar3.H = xucVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                xucVar.setVisibility(8);
                yucVar3.Y.addView(yucVar3.H, j3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            rd0 rd0Var = xucVar.b;
            rd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                rd0Var.j(i10, i6, mj7.s1(i6).b2(si3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            rd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && si3.n(groupParticipants.get(0).peer) == j2))) {
                xucVar.setVisibility(8);
            } else {
                xucVar.c = new vub(ii6.H(',', "Participants", max), 14.0f, bm.o());
                xucVar.setVisibility(0);
                xucVar.invalidate();
            }
            yucVar3.Y.addView(yucVar3.H, j3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        yucVar3.Y.setClipChildren(false);
        yucVar3.Y.setClipToPadding(false);
        yucVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
        yucVar3.V = new s64(activity);
        yucVar3.R = new sp0(activity, utcVar);
        yucVar3.V.setAlpha(0.0f);
        yucVar3.R.setVisibility(8);
        tucVar.addView(yucVar3.E, j3f.d(sv7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.Y, j3f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.P, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.S, j3f.d(sv7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.O, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.V, j3f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        tucVar.addView(yucVar3.R, j3f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        yucVar3.j0 = new vtc(activity);
        yucVar3.e = new rxc(activity, utcVar);
        yucVar3.f = new rxc(activity, utcVar);
        yucVar3.h = new rxc(activity, utcVar);
        yucVar3.n = new vuc(activity, 52.0f);
        yucVar3.e.setTranslationY(bm.M(100.0f));
        yucVar3.e.setScaleX(0.0f);
        yucVar3.e.setScaleY(0.0f);
        yucVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yucVar3.f.setTranslationY(bm.M(100.0f));
        yucVar3.f.setScaleX(0.0f);
        yucVar3.f.setScaleY(0.0f);
        yucVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yucVar3.h.setTranslationY(bm.M(100.0f));
        yucVar3.h.setScaleX(0.0f);
        yucVar3.h.setScaleY(0.0f);
        yucVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yucVar3.n.setTranslationY(bm.M(100.0f));
        yucVar3.n.setScaleX(0.0f);
        yucVar3.n.setScaleY(0.0f);
        yucVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        yucVar3.j0.addView(yucVar3.e);
        yucVar3.j0.addView(yucVar3.f);
        yucVar3.j0.addView(yucVar3.h);
        yucVar3.j0.addView(yucVar3.n);
        o4 o4Var = new o4(activity);
        yucVar3.f0 = o4Var;
        o4Var.setListener(new wuc(yucVar3));
        yucVar3.f0.setScaleX(1.15f);
        yucVar3.f0.setScaleY(1.15f);
        tucVar.addView(yucVar3.j0, j3f.e(-1, -2, 80));
        float f = bm.R1() ? 100 : 27;
        tucVar.addView(yucVar3.f0, j3f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        yucVar3.J = imageView;
        imageView.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
        yucVar3.J.setImageResource(R.drawable.msg_addcontact);
        yucVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        tucVar.addView(yucVar3.J, j3f.e(56, 56, 53));
        t9f.a(yucVar3.J);
        ImageView imageView2 = new ImageView(activity);
        yucVar3.I = imageView2;
        imageView2.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
        yucVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        yucVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        yucVar3.I.setContentDescription(ii6.M0(2131753742, null));
        tucVar.addView(yucVar3.I, j3f.e(56, 56, 51));
        t9f.a(yucVar3.I);
        m51 m51Var = new m51((Context) activity, (byte) 5);
        yucVar3.L = m51Var;
        m51Var.setContentDescription(ii6.M0(2131742793, null));
        yucVar3.L.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
        yucVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        tucVar.addView(yucVar3.L, j3f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        yucVar3.L.setAlpha(0.0f);
        yucVar3.L.setOnClickListener(new kuc(yucVar3, (byte) 5));
        byte b2 = 6;
        yucVar3.I.setOnClickListener(new kuc(yucVar3, b2));
        yucVar3.J.setOnClickListener(new jsb(yucVar3, activity, (byte) 16));
        if (yucVar3.u0.b) {
            yucVar3.I.setVisibility(8);
            yucVar3.J.setVisibility(8);
        }
        lvc lvcVar = new lvc(activity);
        lvcVar.a = new HashMap();
        lvcVar.b = new ArrayList();
        lvcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        lvcVar.r = textPaint;
        lvcVar.setOrientation(1);
        lvcVar.n = utcVar;
        TransitionSet transitionSet = new TransitionSet();
        lvcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(bm.M(14.0f));
        yucVar3.M0 = lvcVar;
        lvcVar.setGravity(80);
        yucVar3.M0.setOnViewsUpdated(new juc(yucVar3, b3));
        tucVar.addView(yucVar3.M0, j3f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        kxc kxcVar = new kxc(activity, 3, utcVar, true);
        kxcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        kxcVar.L = alignment;
        kxcVar.d = -1L;
        kxcVar.r0 = new juc(yucVar3, b2);
        kxcVar.U = true;
        kxcVar.h = bm.M(320.0f);
        kxcVar.e = true;
        kxcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        kxcVar.r(8.0f);
        yucVar3.N0 = kxcVar;
        kxcVar.u(ii6.M0(2131743810, null));
        tucVar.addView(yucVar3.N0, j3f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        kxc kxcVar2 = new kxc(activity, 1, utcVar, false);
        kxcVar2.q(true);
        kxcVar2.L = alignment;
        kxcVar2.d = 4000L;
        kxcVar2.U = true;
        kxcVar2.h = bm.M(320.0f);
        kxcVar2.e = true;
        kxcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        kxcVar2.r(8.0f);
        yucVar3.O0 = kxcVar2;
        kxcVar2.u(ii6.M0(2131742856, null));
        tucVar.addView(yucVar3.O0, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        yucVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!yucVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                yucVar3.U0 = phoneCall != null && phoneCall.video;
            }
            yucVar3.f();
        }
        rucVar2.addView(tucVar);
        if (z) {
            yucVar3.F0 = 0.0f;
            yucVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                yucVar3.d0.setStub(pvc.d().s);
                yucVar3.e0.setStub(pvc.d().r);
            }
            yucVar3.u0.setAlpha(0.0f);
            yucVar3.y();
            yucVar3.E0 = true;
            pvc.T = true;
            if (pvc.V != null) {
                pvc.U.getClass();
                throw null;
            }
            yucVar3.L0.d();
            bm.g3(new juc(yucVar3, (byte) 11), 32L);
        } else {
            yucVar3.F0 = 1.0f;
            yucVar3.x();
        }
        qvc.b();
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
        float f7 = pvc.d().d.x + pvc.d().F;
        float f8 = pvc.d().d.y + pvc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        pvc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        guc gucVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = gucVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.i(pvc.d().f, 0.25f, 0.4f, (pvc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - bm.M(4.0f);
                f6 = ds1.i(pvc.d().h, 0.25f, 0.4f, (pvc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - bm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((gucVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? bm.M(4.0f) : 0.0f;
        final float M2 = (bm.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            pvc.U.getClass();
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
            this.d0.setRoundCorners((bm.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nuc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                yuc yucVar = yuc.this;
                yucVar.F0 = f13;
                yucVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    yucVar.Z.setScaleX(f14);
                    yucVar.Z.setScaleY(f14);
                    yucVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    yucVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    yucVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    yucVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                yucVar.d0.setScaleX(f15);
                yucVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                yucVar.d0.setTranslationX(f17);
                yucVar.d0.setTranslationY(f18);
                yucVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!yucVar.Z.Q) {
                    yucVar.e0.d(false, floatValue);
                }
                yucVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        sv7.e().n(this, sv7.T4);
        sv7.f(this.a).n(this, sv7.R4);
        sv7.e().n(this, sv7.n4);
        sv7.e().n(this, sv7.F2);
        sv7.e().n(this, sv7.L5);
        amc amcVar = this.N;
        if (amcVar != null) {
            amcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            gxc gxcVar = this.x;
            byte b = 1;
            if (gxcVar.L && z != gxcVar.F) {
                gxcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                gxcVar.c = ofFloat;
                ofFloat.addUpdateListener(new fxc(gxcVar, b));
                gxcVar.c.setInterpolator(f73.f);
                gxcVar.c.setDuration(200L);
                gxcVar.c.start();
            }
            if (z) {
                int i = hoa.b1;
                if (i < 2) {
                    hoa.b1 = i + 2;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hoa.b1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(f73.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                f73 f73Var = f73.f;
                dt8.u(translationY, f73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new ouc(this, (byte) 3)).setInterpolator(f73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                f73 f73Var2 = f73.f;
                duration.setInterpolator(f73Var2).setListener(new gj4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(f73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new ouc(this, (byte) 4)).setDuration(250L).setInterpolator(f73Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.R4) {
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
        if (i == sv7.n4) {
            v(true);
            return;
        }
        if (i == sv7.F2) {
            this.u0.b();
            return;
        }
        if (i == sv7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == sv7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        yuc yucVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            yucVar = this;
            ofFloat.addUpdateListener(new ax4(yucVar, this.f1, this.Y0, this.Z0, (byte) 2));
            yucVar.i1.addListener(new ouc(yucVar, b));
            yucVar.i1.setDuration(350L);
            yucVar.i1.setInterpolator(f73.f);
            yucVar.i1.start();
        } else {
            yucVar = this;
        }
        yucVar.h1 = false;
        yucVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new puc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new quc(this), EglBase.CONFIG_PLAIN, new zuc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        suc sucVar = this.o0;
        if (sucVar != null) {
            sucVar.a(false, false);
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
                yuc yucVar = m1;
                pvc.f(yucVar.b, yucVar.a, yucVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    pvc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (pvc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                pvc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new ouc(this, b));
                a.setDuration(350L);
                a.setInterpolator(f73Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ii6.M0(2131742965, null), false, false);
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
        final int M = bm.M(24.0f);
        final int M2 = bm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: luc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                yuc yucVar = yuc.this;
                yucVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                yucVar.f0.requestLayout();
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
        animatorSet.addListener(new a98((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        bm.g3(new juc(this, (byte) 7), 133L);
    }

    public final void j(rxc rxcVar, VoIPService voIPService) {
        if (!this.n0) {
            rxcVar.d(2, false, false);
            rxcVar.setOnBtnClickedListener(null);
            rxcVar.setEnabled(false);
        } else {
            rxcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                rxcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                rxcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            rxcVar.setOnBtnClickedListener(new fd8((Object) this, (Object) voIPService, (Object) rxcVar, (byte) 19));
        }
    }

    public final void k(rxc rxcVar, VoIPService voIPService, boolean z) {
        rxcVar.d(1, voIPService.isMicMute(), false);
        guc gucVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = gucVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(gucVar.L, isMicMute ? 1.0f : 0.0f);
            gucVar.g0 = ofFloat;
            ofFloat.addUpdateListener(gucVar.h0);
            gucVar.g0.setDuration(150L);
            gucVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            gucVar.L = isMicMute ? 1.0f : 0.0f;
            gucVar.invalidate();
        }
        rxcVar.setOnBtnClickedListener(new iuc(this, (byte) 4));
    }

    public final void l(final rxc rxcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            rxcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            rxcVar.d(5, true, false);
        } else {
            rxcVar.d(5, false, false);
            i = 1;
        }
        rxcVar.setEnabled(true);
        rxcVar.setOnBtnClickedListener(new pxc() { // from class: muc
            @Override // pxc
            public final void c(qxc qxcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    yuc yucVar = yuc.this;
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(yucVar.b, false, Integer.valueOf(i));
                    yucVar.l(rxcVar, voIPService);
                }
            }
        });
    }

    public final void m(rxc rxcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            rxcVar.d(3, true, false);
            rxcVar.setOnClickListener(null);
            rxcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            rxcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            rxcVar.d(3, false, z);
        } else {
            rxcVar.d(3, false, z);
        }
        rxcVar.setOnBtnClickedListener(new iuc(this, (byte) 5));
        rxcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        lu5 lu5Var = this.E;
        byte b = 8;
        if (!z) {
            lu5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (lu5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    lu5 lu5Var2 = this.E;
                    if (z2) {
                        lu5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                    } else {
                        lu5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-bm.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(bm.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (lu5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(f73.f).setListener(new ouc(this, b)).start();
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
        qvc.b();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        jxc jxcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (jxcVar = this.w) == null) {
            return;
        }
        int i2 = jxcVar.W;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            bm.g3(new qmc(this, i, b), 400L);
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
        q83 q83Var = new q83(0, null, this.b);
        boolean[] zArr = new boolean[3];
        q83Var.S = ii6.M0(2131742962, null);
        q83Var.U = charSequence;
        q83Var.m0 = ii6.M0(2131747473, null);
        q83Var.n0 = null;
        q83Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) q83Var.d(-(i + 1))) != null) {
                gzb.X(textView, eyb.k7, q83Var.j1);
            }
        }
        q83Var.setCanceledOnTouchOutside(true);
        q83Var.setOnDismissListener(new zi8(this, (byte) 15));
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
        guc gucVar = this.Z;
        if (i != 0) {
            boolean z2 = (gucVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            guc gucVar2 = this.Z;
            if (!z) {
                gucVar2.setVisibility(0);
            } else if (gucVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<guc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<guc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<guc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                guc gucVar3 = this.Z;
                if (gucVar3.E < 0.0f) {
                    gucVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            gucVar.setVisibility(8);
        } else if (gucVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            guc gucVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(gucVar4, (Property<guc, Float>) View.ALPHA, gucVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                guc gucVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gucVar5, (Property<guc, Float>) View.SCALE_X, gucVar5.getScaleX(), 0.7f);
                guc gucVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(gucVar6, (Property<guc, Float>) View.SCALE_Y, gucVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new ouc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(f73.f);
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
        wjb wjbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                f73 f73Var = f73.f;
                translationY.setInterpolator(f73Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(f73Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(wjbVar);
                this.P0.setDuration(150L).setInterpolator(f73Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L);
            f73 f73Var2 = f73.f;
            duration.setInterpolator(f73Var2).start();
            this.I.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(f73Var2).start();
            this.J.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(f73Var2).start();
            this.O.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(f73Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(f73Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(f73Var2).start();
            this.j0.animate().alpha(0.0f).translationY(bm.M(10.0f)).setDuration(150L).setInterpolator(f73Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(wjbVar);
            this.P0.setDuration(150L).setInterpolator(f73Var2);
            this.P0.start();
            bm.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = sv7.f2;
            this.x0 = z;
            ruc rucVar = this.u0;
            if (z) {
                rucVar.setSystemUiVisibility(rucVar.getSystemUiVisibility() | 4);
            } else {
                rucVar.setSystemUiVisibility(rucVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(f73.f).start();
        }
        i = 0;
        this.x0 = z;
        ruc rucVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(f73.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            juc jucVar = this.S0;
            bm.r(jucVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(jucVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? ii6.M0(2131754727, null) : ii6.M0(2131754728, null));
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
                suc sucVar = new suc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = sucVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    sucVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                f73 f73Var = f73.f;
                transitionSet.addTransition(duration.setInterpolator(f73Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(f73Var));
                transitionSet.excludeChildren(wwc.class, true);
                transitionSet.excludeChildren(rxc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ii6.M0(2131742965, null), false, z);
                this.n.setOnClickListener(new kuc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [mf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [qm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [mf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [mf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [mf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        hm hmVar;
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
            cg4.g(e, false);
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
                ry3.k(emojifyForCall[i2]);
                ny3 g = ry3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, bm.M(40.0f), bm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(bm.M(28.0f));
                    CharSequence m = ry3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        oy3[] oy3VarArr = (oy3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), oy3.class);
                        bn[] bnVarArr = (bn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), bn.class);
                        if (oy3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - oy3VarArr.length) - (bnVarArr == null ? z3 ? 1 : 0 : bnVarArr.length) <= 0) {
                                int length = oy3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    oy3 oy3Var = oy3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = qy6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new ip9(this, (byte) 26));
                                    if (m0 != null) {
                                        String replace = oy3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(bb7.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof qm) && ((qm) drawable).h() == document.id) {
                                r0 = (qm) drawableArr[i2];
                            } else {
                                qm qmVar = new qm(21, i3, document);
                                drawableArr[i2] = qmVar;
                                r0 = qmVar;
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
                if (drawable2 instanceof ny3) {
                    z2 = ((ny3) drawable2).a();
                } else {
                    if ((drawable2 instanceof qm) && (hmVar = ((qm) drawable2).k) != null) {
                        Drawable drawable3 = hmVar.b0;
                        if (!(drawable3 instanceof ny3) || ((ny3) drawable3).a()) {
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
                            dt8.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), f73.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new juc(this, (byte) 9), 1000L);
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
            bm.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(hp2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(hp2.o(-16777216, (int) (127.5f * this.F0)));
        tuc tucVar = this.s;
        if (tucVar != null) {
            tucVar.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:243:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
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
        guc gucVar;
        guc gucVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        twc twcVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        f73 f73Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        TL_phone.PhoneCall phoneCall2;
        float f3;
        boolean z11;
        boolean z12;
        TextView textView;
        byte b;
        if (this.G0 || this.E0) {
            return;
        }
        boolean z13 = true;
        boolean z14 = this.q0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.p0;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(ii6.M0(2131742973, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(ii6.M0(2131742962, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        bm.g3(new juc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(bm.V2(ii6.a0("VoipPeerIncompatible", null, 2131742817, by2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = ii6.a0("VoipPeerVideoOutdated", null, 2131742815, tlc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            q83 q83Var = new q83(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            q83Var.S = ii6.M0(2131742962, null);
                            q83Var.U = bm.V2(a0);
                            String M0 = ii6.M0(2131752564, null);
                            iuc iucVar = new iuc(this, (byte) 1);
                            q83Var.o0 = M0;
                            q83Var.p0 = iucVar;
                            String M02 = ii6.M0(2131742814, null);
                            y0a y0aVar = new y0a(this, zArr, (byte) 25);
                            q83Var.m0 = M02;
                            q83Var.n0 = y0aVar;
                            q83Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) q83Var.d(-(i7 + 1))) != null) {
                                    gzb.X(textView, eyb.k7, q83Var.j1);
                                }
                            }
                            q83Var.setCanceledOnTouchOutside(true);
                            q83Var.setOnDismissListener(new bg(this, zArr, (byte) 17));
                        } else {
                            p(bm.V2(ii6.a0("VoipPeerOutdated", null, 2131742816, tlc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(bm.V2(ii6.a0(null, null, 2131752581, by2.m(0, user.first_name, user.last_name))));
                        dk.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(ii6.M0(2131742964, null));
                    } else {
                        bm.g3(new juc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                bm.g3(new juc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = bm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - bm.M(52.0f)) / 2)) - bm.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    bm.g3(new flc(this, sharedInstance, (byte) 26), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = bm.M(18.0f);
                                    layoutParams.leftMargin = bm.M(18.0f);
                                    int M2 = bm.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new huc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                sp0 sp0Var = this.R;
                                iuc iucVar2 = new iuc(this, b);
                                tb9[] tb9VarArr = (tb9[]) sp0Var.d;
                                sp0Var.e = iucVar2;
                                n7a n7aVar = (n7a) sp0Var.c;
                                n7aVar.setVisibility(b);
                                ((FrameLayout) sp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n7aVar, (Property<n7a, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(n7aVar, (Property<n7a, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(n7aVar, (Property<n7a, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(n7aVar, (Property<n7a, Float>) property4, bm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(f73.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < tb9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    tb9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(tb9VarArr[i9], (Property<tb9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(tb9VarArr[i9], (Property<tb9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(tb9VarArr[i9], (Property<tb9, Float>) property3, fArr3);
                                    tb9 tb9Var = tb9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = bm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(tb9Var, (Property<tb9, Float>) property4, fArr4);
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
                                if (this.C0) {
                                    this.C0 = false;
                                    ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    f73 f73Var2 = f73.f;
                                    duration.setInterpolator(f73Var2).setListener(new gj4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(f73Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new gj4(this.P)).setDuration(250L).setInterpolator(f73Var2).start();
                                }
                                for (mf0 mf0Var : this.W) {
                                    mf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(f73.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new ouc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                f73 f73Var3 = f73.f;
                                dt8.u(alpha, f73Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                uwc uwcVar = this.G.d;
                                uwcVar.n = true;
                                uwcVar.invalidate();
                                lu5 lu5Var = this.E;
                                lu5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = lu5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                lu5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = lu5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(lu5Var, (Property<lu5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = lu5Var.getTranslationY();
                                fArr6[1] = -bm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lu5Var, (Property<lu5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = lu5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(lu5Var, (Property<lu5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = lu5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(lu5Var, (Property<lu5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                lu5Var.c.setInterpolator(f73Var3);
                                lu5Var.c.setDuration(300L);
                                lu5Var.c.setStartDelay(250L);
                                lu5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                suc sucVar = this.o0;
                                if (sucVar != null) {
                                    sucVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(ii6.M0(2131742963, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(ii6.M0(2131742772, null), true, z14);
                            break;
                        case 14:
                            this.G.b(ii6.M0(2131742800, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(ii6.M0(2131742852, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(ii6.M0(2131742851, null), false, z14);
                                    this.f0.setTranslationY(-bm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(ii6.M0(2131742854, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(ii6.M0(2131742799, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(ii6.M0(2131743046, null), false, z14);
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
                    boolean z16 = this.m0 || this.n0;
                    if (sharedInstance != null) {
                        this.m0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z11 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z12 = false;
                                this.n0 = z12;
                                if (z12 && !this.U0) {
                                    this.U0 = z11;
                                }
                            }
                        } else {
                            z11 = true;
                        }
                        z12 = z11;
                        this.n0 = z12;
                        if (z12) {
                            this.U0 = z11;
                        }
                    }
                    if (z14) {
                        this.Z.b();
                        this.a0.b();
                    }
                    if (this.m0) {
                        if (this.E0) {
                            f3 = 1.0f;
                        } else {
                            f3 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        twc twcVar2 = this.d0;
                        if (z14) {
                            twcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            twcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                twc twcVar3 = this.d0;
                                if (z14) {
                                    twcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    twcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || bm.I1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.E.getTag() != null ? 0 : bm.M(135.0f) + bm.M(12.0f);
                            if (z14) {
                                this.f0.setVisibility(z13 ? 0 : 8);
                            } else {
                                if (z13 && this.f0.getTag() == null) {
                                    this.f0.animate().setListener(null).cancel();
                                    if (this.f0.getVisibility() == 8) {
                                        this.f0.setVisibility(0);
                                        this.f0.setAlpha(0.0f);
                                    }
                                    this.f0.animate().alpha(1.0f);
                                }
                                if (!z13 && this.f0.getTag() != null) {
                                    this.f0.animate().setListener(null).cancel();
                                    this.f0.animate().setListener(new ouc(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.f0.setEnabled(z13);
                            this.f0.setTag(!z13 ? 1 : null);
                            this.u0.setLockOnScreen(this.J0);
                            z5 = this.p0 != 3 && (this.n0 || this.m0);
                            this.z0 = z5;
                            if (!z5 && !this.x0) {
                                r(true);
                            }
                            if (this.x0 && this.z0 && !this.R0 && sharedInstance != null) {
                                bm.g3(this.S0, 3000L);
                                this.R0 = true;
                            }
                            int i12 = this.p0;
                            boolean z17 = i12 == 11 && this.x0;
                            boolean z18 = (!z13 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.x0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.I;
                            if (z14) {
                                imageView.setVisibility(z17 ? 0 : 8);
                                this.I.setAlpha(z17 ? 1.0f : 0.0f);
                                this.J.setVisibility(z18 ? 0 : 8);
                                this.J.setAlpha(z18 ? 1.0f : 0.0f);
                                this.M0.setTranslationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0));
                            } else {
                                if (z17) {
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView.getVisibility() != 0) {
                                        this.I.setVisibility(0);
                                        f = 0.0f;
                                        this.I.setAlpha(0.0f);
                                    } else {
                                        f = 0.0f;
                                    }
                                    this.I.animate().alpha(f).start();
                                }
                                ImageView imageView2 = this.J;
                                if (z18) {
                                    imageView2.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView2.getVisibility() != 0) {
                                        this.J.setVisibility(0);
                                        f2 = 0.0f;
                                        this.J.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.J.animate().alpha(f2).start();
                                }
                                this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setInterpolator(f73.f).start();
                            }
                            i2 = this.p0;
                            if (i2 != 10 && i2 != 11) {
                                u(z14);
                            }
                            if (z2) {
                                this.G.e(z14);
                            }
                            this.G.d(z, z14);
                            if (this.E.getVisibility() == 0 && this.C0) {
                                M += bm.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = ds1.l(lineCount, 2, bm.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= bm.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= bm.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    f73 f73Var4 = f73.f;
                                    duration2.setInterpolator(f73Var4).start();
                                    f73Var = f73Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    f73Var = f73.f;
                                    duration3.setInterpolator(f73Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(f73Var).start();
                                }
                            }
                            this.v0 = M;
                            boolean z19 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.p0;
                            this.D0 = i13 == 11 && i13 != 17 && ((this.n0 && !z19) || this.m0);
                            if (sharedInstance != null) {
                                if (this.n0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.e0.setIsScreencast(sharedInstance.isScreencast());
                                this.e0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                swc swcVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (twcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(swcVar, videoSink);
                                        if (z14) {
                                            lvc lvcVar = this.M0;
                                            lvcVar.f = false;
                                            if (!lvcVar.e && lvcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(lvcVar, lvcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        lvc lvcVar2 = this.M0;
                                        if (isMicMute) {
                                            lvcVar2.c("self-muted");
                                        } else {
                                            lvcVar2.a(R.drawable.calls_mute_mini, ii6.M0(2131742840, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            lvc lvcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                lvcVar3.a(R.drawable.calls_mute_mini, ii6.a0("VoipUserMicrophoneIsOff", null, 2131742781, lvcVar3.b(tlc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                lvcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            lvc lvcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = lvcVar4.b(tlc.k(user, i4));
                                                lvcVar4.a(R.drawable.calls_camera_mini, ii6.a0("VoipUserCameraIsOff", null, 2131742782, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                lvcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            lvc lvcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                lvcVar5.a(R.drawable.calls_mute_mini, ii6.a0("VoipUserMicrophoneIsOff", null, 2131742781, lvcVar5.b(tlc.k(user, true))), "muted");
                                            } else {
                                                lvcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + bm.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + bm.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z14) {
                                                    lvc lvcVar6 = this.M0;
                                                    if (lvcVar6.f) {
                                                        lvcVar6.e = z10;
                                                        bm.g3(new toc(lvcVar6, (byte) 15), 700L);
                                                    }
                                                    lvcVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.M0.getChildCount() != 0) {
                                            z10 = true;
                                            this.N0.f(true);
                                            if (z14) {
                                            }
                                        }
                                        z10 = true;
                                        if (z14) {
                                        }
                                    } else {
                                        twcVar = this.d0;
                                    }
                                }
                                videoSink = twcVar.d;
                                sharedInstance.setSinks(swcVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                lvc lvcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                lvc lvcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                lvc lvcVar42 = this.M0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.M0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.M0.getChildCount() != 0) {
                                }
                                z10 = true;
                                if (z14) {
                                }
                            }
                            childsHight = this.M0.getChildsHight();
                            gucVar = this.a0;
                            if (gucVar.getParent() == null && z14) {
                                gucVar.U = childsHight;
                            } else {
                                gucVar.U = childsHight;
                            }
                            gucVar2 = this.Z;
                            if (gucVar2.getParent() == null && z14) {
                                gucVar2.U = childsHight;
                            } else {
                                gucVar2.U = childsHight;
                            }
                            this.Z.setUiVisible(this.x0);
                            this.a0.setUiVisible(this.x0);
                            if (this.n0) {
                                z7 = true;
                                q(0, z14);
                            } else if (!this.m0 || this.H0) {
                                z7 = true;
                                q(1, z14);
                            } else {
                                q(2, z14);
                                z7 = true;
                            }
                            guc gucVar3 = this.a0;
                            if (z4) {
                                if (gucVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new ouc(this, (byte) 6)).setDuration(150L).setInterpolator(f73.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (gucVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                guc gucVar4 = this.a0;
                                gucVar4.d0 = true;
                                gucVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).setStartDelay(150L).withEndAction(new juc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                gxc gxcVar = this.x;
                                if (gxcVar.L && !gxcVar.E) {
                                    gxcVar.E = true;
                                    int M3 = bm.M(12.0f);
                                    gxcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    gxcVar.c = ofInt;
                                    ofInt.addUpdateListener(new fxc(gxcVar, (byte) 0));
                                    gxcVar.c.setInterpolator(f73.g);
                                    gxcVar.c.setDuration(200L);
                                    gxcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(bm.M(106.0f) + iArr2[0], bm.M(106.0f) + iArr2[1], this.q0 != -1);
                                    z9 = (!this.n0 || this.m0) ? z8 : false;
                                    this.y.setState(z9);
                                    this.x.setState(z9);
                                    this.r.e(z9);
                                    if (this.m0 && !z6 && this.g0) {
                                        this.g0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.i0;
                                    if (z9) {
                                        if (view.getVisibility() != 0) {
                                            this.i0.setVisibility(0);
                                            this.h0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.i0.setVisibility(4);
                                        this.h0.setVisibility(4);
                                    }
                                    juc jucVar = this.T0;
                                    bm.r(jucVar);
                                    if (this.p0 == 3) {
                                        bm.g3(jucVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z8 = true;
                            if (this.n0) {
                            }
                            this.y.setState(z9);
                            this.x.setState(z9);
                            this.r.e(z9);
                            if (this.m0) {
                                this.g0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.i0;
                            if (z9) {
                            }
                            juc jucVar2 = this.T0;
                            bm.r(jucVar2);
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
                    o(z14, z16);
                    if (this.E.getTag() != null) {
                    }
                    if (z14) {
                    }
                    this.f0.setEnabled(z13);
                    this.f0.setTag(!z13 ? 1 : null);
                    this.u0.setLockOnScreen(this.J0);
                    if (this.p0 != 3) {
                    }
                    this.z0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.x0) {
                        bm.g3(this.S0, 3000L);
                        this.R0 = true;
                    }
                    int i122 = this.p0;
                    if (i122 == 11) {
                    }
                    if (!z13) {
                    }
                    ImageView imageView3 = this.I;
                    if (z14) {
                    }
                    i2 = this.p0;
                    if (i2 != 10) {
                        u(z14);
                    }
                    if (z2) {
                    }
                    this.G.d(z, z14);
                    if (this.E.getVisibility() == 0) {
                        M += bm.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = ds1.l(lineCount, 2, bm.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= bm.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= bm.M(60.0f);
                    if (z14) {
                    }
                    this.v0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z19) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    gucVar = this.a0;
                    if (gucVar.getParent() == null) {
                    }
                    gucVar.U = childsHight;
                    gucVar2 = this.Z;
                    if (gucVar2.getParent() == null) {
                    }
                    gucVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    guc gucVar32 = this.a0;
                    if (z4) {
                    }
                    this.Z.a();
                    this.a0.a();
                    w();
                    if (this.p0 == 3) {
                    }
                    z8 = true;
                    if (this.n0) {
                    }
                    this.y.setState(z9);
                    this.x.setState(z9);
                    this.r.e(z9);
                    if (this.m0) {
                    }
                    View view22 = this.i0;
                    if (z9) {
                    }
                    juc jucVar22 = this.T0;
                    bm.r(jucVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(ii6.M0(2131742973, null), true, z14);
                }
                z13 = false;
                z2 = false;
                if (this.o0 == null) {
                }
            } else {
                z2 = true;
                this.s0 = true;
                z = false;
                z13 = false;
                if (this.o0 == null) {
                }
            }
        }
        z = false;
        z13 = false;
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
