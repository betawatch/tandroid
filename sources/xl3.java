// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class xl3 extends e implements ut7, ho4, wa4, vn6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ci3 H4 = new ci3((byte) 1);
    public static float I4;
    public ll3 A0;
    public tb2 A1;
    public boolean A2;
    public float A3;
    public final ArrayList A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public final RectF C4;
    public el3 D0;
    public fk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public gqa E0;
    public hk3 E1;
    public rl3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public mk3 F0;
    public t7 F1;
    public ArrayList F2;
    public hm F3;
    public boolean G;
    public yl3 G0;
    public final TextPaint G1;
    public String G2;
    public rn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public dk3 H1;
    public CharSequence H2;
    public pk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public zla I2;
    public final ek3 I3;
    public ValueAnimator J;
    public float J0;
    public dk3 J1;
    public aj3 J2;
    public final ek3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public pm4 K3;
    public boolean L;
    public vb L0;
    public am3 L1;
    public boolean L2;
    public zfa L3;
    public boolean M;
    public sy5 M0;
    public zl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public rk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public wm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public tgc P1;
    public int P2;
    public final zfa P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final gj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public fq2 S1;
    public int S2;
    public boolean S3;
    public z31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final gj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public wd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public e18 X0;
    public boolean X1;
    public boolean X2;
    public hb3 X3;
    public kl3 Y;
    public sh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public u3a Z;
    public sh3 Z0;
    public TLObject Z1;
    public xl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public g3a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final in0 b;
    public sqc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final in0 c;
    public zk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final in0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public gf0 d3;
    public float d4;
    public final in0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public uc0 e3;
    public boolean e4;
    public final in0 f;
    public wl3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public je0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final in0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public is5 h4;
    public vs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public t7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public z31 k4;
    public t7 l0;
    public t7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public t7 m0;
    public t7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final in0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public d49 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public uk5 q0;
    public c8 q1;
    public String q2;
    public z31 q3;
    public int q4;
    public final in0 r;
    public uk5 r0;
    public c8 r1;
    public final fk7 r2;
    public final io r3;
    public final at3 r4;
    public final in0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final q35 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final q35 t4;
    public ct4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final n35 u4;
    public ct4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final nm0 v4;
    public final ibd w;
    public g61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final nm0 w4;
    public boolean x;
    public p02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final nm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final nm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public oj3 z4;

    public xl3(Bundle bundle) {
        super(bundle);
        nm0 nm0Var;
        nm0 nm0Var2;
        nm0 nm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        n63 n63Var = n63.h;
        this.b = new in0(1, this, n63Var, 350L, false);
        this.c = new in0(2, this, n63Var, 350L, false);
        this.d = new in0(3, this, n63Var, 350L, false);
        this.e = new in0(4, this, n63Var, 350L, false);
        this.f = new in0(5, this, n63Var, 350L, false);
        this.h = new in0(6, this, n63Var, 350L, false);
        this.n = new in0(7, this, n63Var, 350L, false);
        this.r = new in0(8, this, n63Var, 350L, false);
        this.s = new in0(9, this, n63Var, 350L, false);
        this.w = new ibd(new gj3(this, (byte) 7));
        this.y = -1;
        this.G = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.R = true;
        this.d0 = 1.0f;
        this.z0 = new UndoView[2];
        this.c1 = new ArrayList();
        this.h1 = new Paint();
        this.k1 = new ArrayList();
        new Paint(1);
        this.G1 = new TextPaint(1);
        this.W1 = true;
        this.e2 = true;
        this.k2 = true;
        this.r2 = new fk7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new io((int[]) null);
        this.I3 = new ek3(this, (byte) 0);
        this.J3 = new ek3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = kd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        du3 du3Var = new du3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        me meVar = new me(i2, (byte) 5);
        zfa zfaVar = new zfa();
        zfaVar.d = new LinkedHashMap();
        zfaVar.a = du3Var;
        zfaVar.b = hashSet;
        zfaVar.c = meVar;
        this.P3 = zfaVar;
        this.Q3 = new gj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new gj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        this.q4 = -1;
        ArrayList arrayList = new ArrayList();
        this.A4 = arrayList;
        RectF rectF = new RectF();
        this.B4 = rectF;
        RectF rectF2 = new RectF();
        this.C4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        n35 d = this.glassEngine.d(new cj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            at3 at3Var = new at3(false);
            this.r4 = at3Var;
            q35 q35Var = new q35(d);
            this.t4 = q35Var;
            q35Var.f = d;
            q35Var.d = at3Var;
            q35Var.e = -2;
            q35 q35Var2 = new q35(null);
            this.s4 = q35Var2;
            q35Var2.f = d;
            q35Var2.d = at3Var;
            q35Var2.e = -3;
            nm0Var2 = new nm0(q35Var, q35Var, q35Var);
            this.x4 = nm0Var2;
            nm0Var2.k = true;
            int M = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
            nm0Var2.d = M;
            nm0Var2.e = M;
            nm0Var = new nm0(q35Var2, q35Var2, q35Var2);
            this.v4 = nm0Var;
            nm0Var.k = true;
            int M2 = ul.M(48.0f);
            nm0Var.d = M2;
            nm0Var.e = M2;
            nm0Var3 = new nm0(q35Var2, q35Var2, q35Var2);
            this.w4 = nm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            nm0Var = new nm0(d, d, d);
            this.v4 = nm0Var;
            nm0Var2 = new nm0(d, d, d);
            this.x4 = nm0Var2;
            nm0Var3 = new nm0(d, d, d);
            this.w4 = nm0Var3;
        }
        nm0 nm0Var4 = new nm0(d, d, d);
        this.y4 = nm0Var4;
        t25 t25Var = this.glassEngine;
        nm0Var2.j = t25Var;
        nm0Var.j = t25Var;
        nm0Var3.j = t25Var;
        nm0Var4.j = t25Var;
    }

    public static void B3(gw1 gw1Var, k97 k97Var) {
        if (k97Var == null || !k97Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(k97Var.z) ? k97Var.z : k97Var.v;
            CharSequence x1 = ul.x1(charSequence, k97Var.a2, null);
            if (x1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) x1;
                lr4[] lr4VarArr = (lr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lr4.class);
                if (lr4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(lr4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(lr4VarArr[0]);
                    for (int i = 1; i < lr4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(lr4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(lr4VarArr[i]);
                        if (spanStart2 != spanEnd) {
                            if (spanStart2 > spanEnd) {
                                for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                    if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                    }
                                }
                            }
                        }
                        spanEnd = spanStart3;
                    }
                    gw1Var.Mb(k97Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public static sh3 m3(wl3 wl3Var) {
        tl3 tl3Var = wl3Var.a;
        for (int i = 0; i < tl3Var.getChildCount(); i++) {
            View childAt = tl3Var.getChildAt(i);
            if (childAt instanceof sh3) {
                sh3 sh3Var = (sh3) childAt;
                if (sh3Var.X()) {
                    return sh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (zArr[i]) {
            return;
        }
        qh7 s1 = qh7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = qh7.s1(s1.currentAccount).Z3;
            if (sharedPreferences.contains("EnableGroup")) {
                boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                editor = sharedPreferences.edit();
                if (!z) {
                    editor.putInt("EnableGroup2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                    editor.putInt("EnableChannel2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableGroup").commit();
            } else {
                editor = null;
            }
            if (sharedPreferences.contains("EnableAll")) {
                boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                if (!z2) {
                    editor.putInt("EnableAll2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableAll").commit();
            }
            if (editor != null) {
                editor.commit();
            }
            s1.m2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new wc7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new dc7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new dc7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new dc7(s1, (byte) 6));
        }
        s1.o3(0, uic.h(i).f(), false);
        nx2.r(i).f();
        yw6.d0(i).w(false);
        ul.f3(new hf3(k5Var, b), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            yw6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public final void A2(xk4 xk4Var) {
        el3 el3Var;
        if (!this.s3 || (el3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = el3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (xk4Var.b((xk4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(xk4Var);
        kl3 kl3Var = this.Y;
        kl3Var.H.add(xk4Var);
        kl3Var.K = r1.size() - 1;
        kl3Var.f();
        this.Y.r.getText().clear();
        t5(true, null, null, false, true);
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        v5(true);
        if (z) {
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = this.r0;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
        }
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || ijc.B(user) || ijc.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void A5(boolean z) {
        boolean z2;
        if (this.m0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().H;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = false;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            k97 k97Var = (k97) obj;
            if (k97Var.F0() != null && k97Var.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().I;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            k97 k97Var2 = (k97) obj2;
            if (k97Var2.F0() != null && k97Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // vn6
    public final q35 B() {
        return this.t4;
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && hv7.z0(parentActivity)) {
                if (z) {
                    showDialog(new hv7(parentActivity, !h4f.a(), new hj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    wd wdVar = xj.v(parentActivity, new ui3(this, b)).a;
                    this.V1 = wdVar;
                    showDialog(wdVar);
                    return;
                } else {
                    arrayList.add("android.permission.READ_CONTACTS");
                    arrayList.add("android.permission.WRITE_CONTACTS");
                    arrayList.add("android.permission.GET_ACCOUNTS");
                }
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.B0) {
                this.B0 = false;
                e5();
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        qy0 i = er8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, fma.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? fg6.M0(2131748426, null) : null, fg6.M0(fma.l1 ? 2131746921 : 2131749071, null)};
        u30 u30Var = new u30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = u30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        hm hmVar;
        mk3 mk3Var = this.F0;
        hm hmVar2 = null;
        if (mk3Var != null && (hmVar = mk3Var.b0) != null && mk3Var.r0 != null) {
            Long i = ijc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                hmVar.j(i.longValue(), z);
                hmVar.m(z2, z);
            } else {
                if (user != null) {
                    qh7.s1(mk3Var.f);
                    if (qh7.F2(user)) {
                        if (mk3Var.O0 == null) {
                            mk3Var.O0 = mk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            mk3Var.O0 = new mi3(ul.M(18.0f), ul.M(18.0f), mk3Var.O0);
                        }
                        Drawable drawable = mk3Var.O0;
                        int i2 = svb.oi;
                        xl3 xl3Var = mk3Var.f0;
                        qwb.x(mk3Var, drawable, i2, xl3Var != null ? xl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        hmVar.g(mk3Var.O0, z);
                        hmVar.m(false, z);
                    }
                }
                hmVar.g(null, z);
                hmVar.m(false, z);
            }
            hmVar.k(Integer.valueOf(mk3Var.f(svb.oi)));
            mk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = ijc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new bj3(this, (byte) 1));
            r8a.s(this.currentAccount);
        } else {
            if (user != null) {
                qh7.s1(this.currentAccount);
                if (qh7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new cl3(ul.M(18.0f), ul.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(svb.oi);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new bj3(this, (byte) 2));
                    r8a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        hm hmVar3 = this.F3;
        int i4 = svb.oi;
        hmVar3.k(Integer.valueOf(getThemedColor(i4)));
        rn rnVar = this.G3;
        if (rnVar != null) {
            rnVar.setColor(getThemedColor(i4));
        }
        rk3 rk3Var = this.N0;
        if (rk3Var == null || !(rk3Var.getContentView() instanceof r8a)) {
            return;
        }
        tta titleTextView = this.actionBar.getTitleTextView();
        r8a r8aVar = (r8a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            hm hmVar4 = this.F3;
            if (rightDrawable == hmVar4) {
                hmVar2 = hmVar4;
            }
        }
        r8aVar.y(hmVar2, titleTextView);
    }

    public final void C2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                zla zlaVar = new zla(getParentActivity(), getResourceProvider());
                this.I2 = zlaVar;
                byte b = 11;
                zlaVar.setLayoutClickListener(new bj3(this, b));
                this.I2.setOnModeChangeListener(new cj3(this, b));
                fk3 fk3Var = this.D1;
                zla zlaVar2 = this.I2;
                if (zlaVar2 == null) {
                    fk3Var.getClass();
                } else {
                    fk3Var.v2 = zlaVar2;
                    fk3Var.addView(zlaVar2, 0, n0f.e(-1, 48, 51));
                    fk3Var.V3 = false;
                    fk3Var.T();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (y3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    zla zlaVar3 = this.I2;
                    zlaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        zlaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        zla zlaVar4 = this.I2;
                        zlaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            zlaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(fg6.M0(y3() ? 2131754447 : 2131745135, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C3(int i) {
        at3 at3Var;
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.r4) == null) {
            return;
        }
        if (v1e.a(i, 4)) {
            int M = ul.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - ul.M(8.0f);
            int M2 = measuredHeight - ul.M(56.0f);
            int M3 = ul.M(this.L ? 81.0f : 0.0f) + ul.M(48.0f) + this.actionBar.getMeasuredHeight();
            ll3 ll3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((ll3Var == null || ll3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            am3 am3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((am3Var == null || am3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), ul.W1(this.b.e, sumHeightOfAllVisibleChild, ul.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, wc6.e(262144) ? 0.0f : -ul.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - E2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, wc6.e(262144) ? 0.0f : -ul.M(48.0f));
                }
                at3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            at3Var.g(z ? 2 : 1, this.A4);
        }
        at3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:322:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d5, code lost:
    
        if (r1 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x00d7, code lost:
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, be9 be9Var) {
        be9 be9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        k97 k97Var;
        long j2;
        long j3;
        j4a j4aVar;
        pk3 pk3Var;
        long j4;
        long j5;
        int i5;
        k97 k97Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        el3 el3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = be9Var instanceof im3;
            if (z3) {
                im3 im3Var = (im3) be9Var;
                int i8 = im3Var.h;
                if (i8 == 7 || i8 == 8) {
                    wg7 wg7Var = getMessagesController().N[i8 == 7 ? (char) 0 : (char) 1];
                    if (wg7Var != null) {
                        i6 = wg7Var.a;
                        J = im3Var.J(i);
                        if (this.E2 == null && im3Var.n && be9Var.d(i) == 21) {
                            this.E2.u(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i7 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.D(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new xl3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.D(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                be9Var2 = be9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                k97Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof TLRPC.TL_recentMeUrlChat) {
                                j9 = ((TLRPC.TL_recentMeUrlChat) J).chat_id;
                            } else if (J instanceof TLRPC.TL_recentMeUrlUser) {
                                j8 = ((TLRPC.TL_recentMeUrlUser) J).user_id;
                            } else {
                                if (!(J instanceof TLRPC.TL_recentMeUrlChatInvite)) {
                                    if (J instanceof TLRPC.TL_recentMeUrlStickerSet) {
                                        TLRPC.StickerSet stickerSet = ((TLRPC.TL_recentMeUrlStickerSet) J).set.set;
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSet.id;
                                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                                        showDialog(new icb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                be9Var2 = be9Var;
                                TLRPC.ChatInvite chatInvite = tL_recentMeUrlChatInvite.chat_invite;
                                TLRPC.Chat chat = chatInvite.chat;
                                if (chat == null) {
                                    if (chatInvite.channel) {
                                    }
                                    String str = tL_recentMeUrlChatInvite.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new v06(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (se2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new v06(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                k97Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        be9Var2 = be9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        k97Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = im3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                be9Var2 = be9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                k97Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                be9Var2 = be9Var;
                el3 el3Var2 = this.D0;
                if (el3Var2 == null || be9Var2 != (j4aVar = el3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    k97Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = j4aVar.I(i);
                    z = this.D0.e0.N(i);
                    if (I instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) I;
                        E = user.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = user;
                        }
                    } else if (I instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) I;
                        E = -chat2.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = chat2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = ai3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof k97) {
                            k97Var2 = (k97) I;
                            long B0 = k97.B0(k97Var2.k);
                            int f1 = k97Var2.f1();
                            j = 0;
                            j5 = se2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? k97.c2(k97Var2.K1, k97Var2.k, true, false) : 0L;
                            el3 el3Var3 = this.D0;
                            if (el3Var3 != null) {
                                j4a j4aVar2 = el3Var3.e0;
                                j4aVar2.k0.a(j4aVar2.a0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                el3 el3Var4 = this.D0;
                                if (el3Var4 != null && !el3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    kq7 kq7Var = new kq7(this, getParentActivity());
                                    kq7Var.C0(str3, true);
                                    kq7Var.show();
                                }
                            } else if (I instanceof kx2) {
                                kx2 kx2Var = (kx2) I;
                                xj.u(this, kx2Var.i, kx2Var.j, (String) kx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (pk3Var = this.H3) != null && (pk3Var.getFragment() instanceof l7c)) {
                                j4 = -((l7c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                k97Var2 = null;
                            }
                            i5 = 0;
                            k97Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.C()) {
                            if (this.actionBar.D("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        k97Var = k97Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    k97Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    k97Var = k97Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || J2(j3)) {
                                    boolean z22 = z2(j3, view);
                                    el3 el3Var5 = this.D0;
                                    if (el3Var5 != null && be9Var2 == el3Var5.e0) {
                                        this.actionBar.s(true);
                                        l3(j3, z22);
                                    }
                                    y5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            xl3 xl3Var = new xl3(bundle2);
                            xl3Var.Z2 = this;
                            xl3Var.E2 = this.E2;
                            presentFragment(xl3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || G3(j3)) && !getMessagesController().C2(j3))) {
                            j3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.T0 == 1);
                        bundle3.putBoolean("quote", this.P0);
                        bundle3.putBoolean("reply_to", this.O0);
                        l7c l7cVar = new l7c(bundle3);
                        l7cVar.M0 = this;
                        presentFragment(l7cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (ai3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (ai3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (M0 = getMessagesController().M0(Long.valueOf(-j3))) == null || M0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -M0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.Z1;
                    if (tLObject != null) {
                        el3 el3Var6 = this.D0;
                        if (el3Var6 != null) {
                            el3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    e3();
                }
                boolean z4 = (fg6.a0 || this.l2 || (ul.Q1() && i2 != 0) || !wc6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (ul.Q1() && ((!getMessagesController().v2(j3) || !z4) && this.r2.a == j3 && ((el3Var = this.D0) == null || be9Var2 != el3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (iq1.o(1, fragmentStack) instanceof gw1)) {
                            ((gw1) iq1.o(1, fragmentStack)).ja();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.r0.j(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.r0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                el3 el3Var7 = this.D0;
                if (el3Var7 != null && el3Var7.B0) {
                    el3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", uic.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    gqa gqaVar = this.E0;
                    if (gqaVar == null) {
                        gqaVar = new gqa(this);
                        this.E0 = gqaVar;
                    }
                    presentFragment(new vq6(bundle5, gqaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(yt7.s, new Object[0]);
                        gw1 gw1Var = new gw1(bundle4);
                        B3(gw1Var, k97Var);
                        presentFragment(gw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = se2.V(M02);
                    boolean z5 = S0 != null && S0.view_forum_as_messages;
                    int b = (this.a3 == j || M02 == null) ? 0 : br2.b(this.currentAccount, -M02.id);
                    if (b == 3) {
                        showDialog(new v06(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        gu2.u(null, V ? 2131751888 : 2131751885, h41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z2 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (se2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new xl3(bundle6));
                            return;
                        }
                        gw1 gw1Var2 = new gw1(bundle4);
                        if (j6 != j) {
                            vr4.a(gw1Var2, fk7.a(j3, j6));
                        }
                        if (z3 && ai3.D(j3) && getMessagesController().T.f(j3) == null) {
                            yw6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                gw1Var2.aa = document;
                                gw1Var2.ba = true;
                            }
                        }
                        if (ul.Q1()) {
                            pk3 pk3Var2 = this.H3;
                            if (pk3Var2.a != null) {
                                pk3Var2.a();
                            }
                        }
                        B3(gw1Var2, k97Var);
                        presentFragment(gw1Var2);
                        return;
                    }
                    byte b2 = 24;
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !se2.A(this.currentAccount, M02, 24));
                        gw1 gw1Var3 = new gw1(bundle4);
                        B3(gw1Var3, k97Var);
                        presentFragment(gw1Var3);
                        return;
                    }
                    if (se2.a(M02)) {
                        gw1 gw1Var4 = new gw1(bundle4);
                        vr4.a(gw1Var4, fk7.a(-M02.id, getMessagesController().a4.getLong(ez6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(gw1Var4);
                        return;
                    }
                    if (!wc6.e(64) || this.a3 != j) {
                        if (!z5) {
                            presentFragment(new l7c(bundle4));
                            return;
                        }
                        gw1 gw1Var5 = new gw1(bundle4);
                        B3(gw1Var5, k97Var);
                        presentFragment(gw1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new l7c(bundle4));
                            return;
                        }
                        gw1 gw1Var6 = new gw1(bundle4);
                        B3(gw1Var6, k97Var);
                        presentFragment(gw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z5) {
                        gw1 gw1Var7 = new gw1(bundle4);
                        B3(gw1Var7, k97Var);
                        presentFragment(gw1Var7);
                        return;
                    }
                    pk3 pk3Var3 = this.H3;
                    wk3 wk3Var = pk3Var3.a;
                    if (wk3Var == null || (-wk3Var.a) != j3) {
                        tl3 tl3Var = this.f0[0].a;
                        tl3Var.x3 = 0.0f;
                        tl3Var.y3 = tl3Var.w3;
                        tl3Var.z3 = tl3Var.q3 != 0.0f;
                        wk3 wk3Var2 = new wk3(bundle4);
                        wk3Var2.N0 = this;
                        final pk3 pk3Var4 = this.H3;
                        fp5 parentLayout = getParentLayout();
                        io ioVar = pk3Var4.n;
                        if (!pk3Var4.r) {
                            pk3Var4.x = parentLayout;
                            wk3Var2.onFragmentCreate();
                            wk3Var2.setInPreviewMode(true);
                            wk3Var2.setParentLayout(parentLayout);
                            View performCreateView = wk3Var2.performCreateView(pk3Var4.getContext());
                            wk3Var2.onResume();
                            pk3Var4.b = performCreateView;
                            pk3Var4.addView(performCreateView);
                            final wk3 wk3Var3 = pk3Var4.a;
                            zfb zfbVar = wk3Var2.e;
                            pk3Var4.c = zfbVar;
                            pk3Var4.addView(zfbVar);
                            pk3Var4.a = wk3Var2;
                            rt9.R = j;
                            rt9.R = -wk3Var2.a;
                            if (wk3Var2.getActionBar() != null) {
                                a actionBar = wk3Var2.getActionBar();
                                pk3Var4.d = actionBar;
                                pk3Var4.addView(actionBar);
                                pk3Var4.d.f1 = new u79(pk3Var4, b2);
                            }
                            byte b3 = 13;
                            if (wk3Var3 != null) {
                                final wk3 wk3Var4 = pk3Var4.a;
                                if (fma.c()) {
                                    jxa jxaVar = pk3Var4.y;
                                    if (jxaVar != null) {
                                        jxaVar.d();
                                    }
                                    wk3Var4.onTransitionAnimationStart(true, false);
                                    pk3Var4.F = wk3Var3;
                                    pk3Var4.w = true;
                                    ioVar.d();
                                    jxa jxaVar2 = new jxa(new ao4(0.0f));
                                    pk3Var4.y = jxaVar2;
                                    jxaVar2.m = iq1.l(1000.0f, 400.0f, 1.0f);
                                    rt9.f(wk3Var3, wk3Var4, 0.0f);
                                    pk3Var4.y.b(new l20(pk3Var4, b3));
                                    pk3Var4.y.a(new xu3() { // from class: pt9
                                        @Override // xu3
                                        public final void a(jxa jxaVar3, boolean z6, float f, float f2) {
                                            pk3 pk3Var5 = pk3.this;
                                            if (pk3Var5.y == null) {
                                                return;
                                            }
                                            pk3Var5.y = null;
                                            wk3 wk3Var5 = wk3Var4;
                                            wk3Var5.onTransitionAnimationEnd(true, false);
                                            wk3 wk3Var6 = wk3Var3;
                                            rt9.f(wk3Var6, wk3Var5, 1.0f);
                                            pk3Var5.w = false;
                                            pk3Var5.F = null;
                                            wk3Var6.onPause();
                                            wk3Var6.onFragmentDestroy();
                                            pk3Var5.removeView(wk3Var6.getFragmentView());
                                            pk3Var5.removeView(wk3Var6.getActionBar());
                                            pk3Var5.n.e();
                                        }
                                    });
                                    pk3Var4.y.h();
                                } else {
                                    wk3Var4.onTransitionAnimationStart(true, false);
                                    wk3Var4.onTransitionAnimationEnd(true, false);
                                    rt9.f(wk3Var3, wk3Var4, 1.0f);
                                    pk3Var4.w = false;
                                    pk3Var4.F = null;
                                    wk3Var3.onPause();
                                    wk3Var3.onFragmentDestroy();
                                    pk3Var4.removeView(wk3Var3.getFragmentView());
                                    pk3Var4.removeView(wk3Var3.getActionBar());
                                    ioVar.e();
                                }
                            } else if (!pk3Var4.f) {
                                pk3Var4.f = true;
                                if (fma.c()) {
                                    ioVar.d();
                                    pk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    pk3Var4.e = 0.0f;
                                    pk3Var4.e(true);
                                    pk3Var4.g();
                                    wk3Var2.onTransitionAnimationStart(true, false);
                                    pk3Var4.h.addUpdateListener(new n49(pk3Var4, b3));
                                    pk3Var4.h.addListener(new li8((Object) pk3Var4, (Object) wk3Var2, (byte) 12));
                                    pk3Var4.h.setDuration(250L);
                                    pk3Var4.h.setInterpolator(n63.f);
                                    pk3Var4.h.setStartDelay(fma.o() >= 2 ? 50L : 150L);
                                    pk3Var4.h.start();
                                } else {
                                    pk3Var4.e(true);
                                    wk3Var2.onTransitionAnimationStart(true, false);
                                    wk3Var2.onTransitionAnimationEnd(true, false);
                                    pk3Var4.e = 1.0f;
                                    pk3Var4.g();
                                    pk3Var4.d(false);
                                }
                            }
                            wk3Var2.setPreviewDelegate(new am9(pk3Var4, (byte) 10));
                            WeakHashMap weakHashMap = gpc.a;
                            woc.c(pk3Var4);
                        }
                    } else {
                        pk3Var3.a();
                    }
                    el3 el3Var8 = this.D0;
                    if (el3Var8 != null) {
                        el3Var8.S();
                    }
                }
            }
        }
    }

    public final void C5() {
        uk5 uk5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (uk5Var = this.q0) != null) {
                uk5Var.w();
            }
            this.R3 = l5;
        }
        ct4 ct4Var = this.u0;
        if (ct4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            ct4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(fg6.M0(2131751312, null));
        } else {
            ct4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(fg6.M0(2131748014, null));
        }
    }

    public final String D2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return fg6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == getUserConfig().e()) {
                sb.append(fg6.M0(2131745574, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? ai3.k(i2, longValue) : ai3.r(i2, longValue));
            }
        }
        return fg6.a0(null, null, 2131745112, sb.toString());
    }

    public final void D3() {
        this.glassEngine.g();
    }

    public final boolean D4(View view, int i, float f, be9 be9Var) {
        j4a j4aVar;
        j4a j4aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof wm3) && be9Var.d(i) != 21) {
            if (!this.actionBar.C() && !ul.Q1() && !this.n2 && (view instanceof sh3)) {
                sh3 sh3Var = (sh3) view;
                if (!getMessagesController().v2(sh3Var.getDialogId()) && !this.H3.c() && sh3Var.a0(f)) {
                    return c5(sh3Var);
                }
            }
            pk3 pk3Var = this.H3;
            if (pk3Var == null || !pk3Var.c()) {
                el3 el3Var = this.D0;
                char c = 1;
                if (el3Var != null && be9Var == (j4aVar2 = el3Var.e0)) {
                    Object I = j4aVar2.I(i);
                    el3 el3Var2 = this.D0;
                    if (!el3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fg6.M0(2131752012, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, vr4.j(this.currentAccount, chat, false));
                            } else {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, fg6.M0(2131745574, null));
                            } else {
                                wdVar.U = fg6.a0("ClearSearchSingleUserAlertText", null, 2131752009, nx2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            wdVar.U = fg6.a0("ClearSearchSingleUserAlertText", null, 2131752009, nx2.m(0, X1.first_name, X1.last_name));
                            E = ai3.E(r14.id);
                        }
                        alertDialog$Builder.j(fg6.M0(2131752013, null), new m12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        showDialog(wdVar);
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    el3Var = el3Var2;
                }
                if (el3Var == null || be9Var != (j4aVar = el3Var.e0)) {
                    Object J = ((im3) be9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !d3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
                                    z2(dialog.id, view);
                                    y5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.T0 == 1);
                                bundle.putBoolean("quote", this.P0);
                                bundle.putBoolean("reply_to", this.O0);
                                l7c l7cVar = new l7c(bundle);
                                l7cVar.M0 = this;
                                presentFragment(l7cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                B4(view);
                                return false;
                            }
                            if (!this.actionBar.C() || !H3(dialog)) {
                                h5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        C4(view, i, be9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof c29) || j4aVar.N(i)) ? 0L : ((c29) view).getDialogId();
                    if (dialogId != 0) {
                        h5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        mk3 mk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        mk3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / ul.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - ul.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-ul.M(81.0f)) - ul.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-ul.M(81.0f))) - ul.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                mk3 mk3Var2 = this.F0;
                mk3Var2.setClipTop((int) (ul.m - mk3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.w3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(ul.m);
        this.actionBar.getTitlesContainer().setPivotX(ul.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-ul.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // ho4
    public final List E() {
        return Arrays.asList(new go4(fg6.M0(2131751606, null)), new go4(fg6.M0(2131752034, null), new vi3(this, (byte) 28)), new go4(fg6.M0(2131751607, null), new vi3(this, (byte) 29)));
    }

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + ul.M(9.0f) + ul.M(7.0f) + ul.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? ul.M(72.0f) + i : i + this.o4;
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (uic.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new g23((byte) 12));
        sy5 K = sy5.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = svb.i6;
                Drawable Y = svb.Y(getThemedColor(i3), 0, 0);
                mwb M = qwb.M(i3);
                nvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                qwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = uic.h(intValue).f();
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.q(f);
                jl3 jl3Var = new jl3(this, getParentActivity(), z);
                linearLayout.addView(jl3Var, n0f.t(34, 34, 16, 12, 0, 0, 0));
                gf0 gf0Var = new gf0(getParentActivity());
                if (z) {
                    gf0Var.setScaleX(0.833f);
                    gf0Var.setScaleY(0.833f);
                }
                gf0Var.setRoundRadius(ul.M(16.0f));
                gf0Var.getImageReceiver().d = intValue;
                gf0Var.g(f, uc0Var);
                jl3Var.addView(gf0Var, n0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                qwb.X(textView, svb.j5, getResourceProvider());
                textView.setText(ijc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, n0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new oe((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, n0f.o(yt7.G3, 48));
            }
        }
        ShapeDrawable b0 = svb.b0(ul.M(24.0f), getThemedColor(svb.d6));
        b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
        K.G.set(-ul.M(4.0f), -ul.M(4.0f), -ul.M(4.0f), -ul.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -ul.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        vdb u3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        pk3 pk3Var = this.H3;
        if ((pk3Var != null && pk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        kjb kjbVar = kjb.H2;
        int i = 0;
        if ((kjbVar != null && kjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !F3() && u3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (F3()) {
            z2 = !u3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (u3 = u3()).g) != null && arrayList.size() > 0) || u3.I());
            z3 = u3().H();
        }
        this.M = z3;
        boolean z4 = this.H0;
        boolean z5 = z3 || z2;
        this.H0 = z5;
        if (z2 || z5) {
            this.F0.p(z, z5 != z4);
        }
        boolean z6 = this.H0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.H0 && !isInPreviewMode()) {
                    this.F0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I0, this.H0 ? 1.0f : 0.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new ff0(this, (byte) 4));
                this.K.addListener(new ji2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(n63.f);
                this.K.start();
            } else {
                this.F0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.I0 = this.H0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.N) {
            this.N = z2;
            if (z2) {
                this.F0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.F0.setVisibility(0);
                float f = -this.O;
                float p3 = z2 ? 0.0f : p3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat2;
                ofFloat2.addUpdateListener(new dl3(this, f, z2, p3));
                this.J.addListener(new vk3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(n63.f);
                this.J.start();
                return;
            }
            this.L = z2;
            mk3 mk3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            mk3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -ul.M(81.0f);
                W4(-p3());
            } else {
                W4(0.0f);
            }
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i >= wl3VarArr.length) {
                    break;
                }
                wl3 wl3Var = wl3VarArr[i];
                if (wl3Var != null) {
                    wl3Var.a.requestLayout();
                }
                i++;
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                view2.requestLayout();
                this.fragmentView.invalidate();
            }
        }
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !se2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((d99) ((uc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            is5 is5Var = new is5(0, true, true);
            this.h4 = is5Var;
            is5Var.I = true;
            is5Var.a = this;
            is5Var.b = new il3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = uic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        is5 is5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        is5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new vi3(this, (byte) 5), new xi3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        wg7 w3 = w3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3);
        ll3 ll3Var = this.A0;
        if (z && ll3Var.getVisibility() == 0) {
            z2 = true;
        }
        ll3Var.m(z3, z2);
    }

    public final void G2() {
        int themedColor;
        iq8 iq8Var;
        bk3 bk3Var;
        j4a j4aVar;
        iwb iwbVar;
        el3 el3Var = this.D0;
        if (el3Var != null && (j4aVar = el3Var.e0) != null && (iwbVar = j4aVar.l0) != null) {
            int childCount = iwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = iwbVar.getChildAt(i);
                if (childAt instanceof ok5) {
                    ok5 ok5Var = (ok5) childAt;
                    uc0 uc0Var = ok5Var.c;
                    boolean D = ai3.D(ok5Var.f);
                    int i2 = ok5Var.h;
                    if (D) {
                        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(ok5Var.f));
                        ok5Var.e = X1;
                        uc0Var.q(X1);
                    } else {
                        uc0Var.p(qh7.s1(i2).M0(Long.valueOf(-ok5Var.f)));
                        ok5Var.e = null;
                    }
                    ok5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i3 >= wl3VarArr.length) {
                    break;
                }
                wl3 wl3Var = wl3VarArr[i3];
                if (wl3Var != null && (bk3Var = wl3Var.n) != null) {
                    bk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(svb.G8), true);
            this.actionBar.N(getThemedColor(svb.E8), false, true);
            this.actionBar.N(getThemedColor(svb.F8), true, true);
            this.actionBar.O(getThemedColor(svb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(svb.oi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            hm hmVar = this.F3;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(themedColor2));
            }
            rn rnVar = this.G3;
            if (rnVar != null) {
                rnVar.setColor(themedColor2);
            }
        }
        wm3 wm3Var = this.O1;
        if (wm3Var != null) {
            svb.H1(wm3Var.getBackground(), svb.x0(null, svb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(svb.v8));
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.updateColors();
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            lm0 lm0Var = ll3Var.G0;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            mp0 mp0Var = ll3Var.A0;
            if (mp0Var != null) {
                mp0Var.e();
            }
            ll3Var.invalidate();
        }
        zk4 zk4Var = this.c0;
        if (zk4Var != null) {
            zk4Var.updateColors();
        }
        el3 el3Var2 = this.D0;
        if (el3Var2 != null && (iq8Var = el3Var2.s0) != null) {
            iq8Var.c();
        }
        sqc sqcVar = this.b0;
        if (sqcVar != null) {
            sqcVar.updateColors();
        }
        g3a g3aVar = this.a0;
        if (g3aVar != null) {
            g3aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = qo2.o(getThemedColor(svb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            vb vbVar = this.L0;
            if (!z) {
                vbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) vbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.updateColors();
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.updateColors();
        }
        int i4 = svb.d6;
        this.u4.a(getThemedColor(i4));
        am3 am3Var = this.L1;
        if (am3Var != null) {
            am3Var.updateColors();
        }
        zl3 zl3Var = this.M1;
        if (zl3Var != null) {
            zl3Var.setColor(svb.x0(null, i4, false));
        }
        dk3 dk3Var = this.J1;
        if (dk3Var != null) {
            dk3Var.updateColors();
        }
        dk3 dk3Var2 = this.H1;
        if (dk3Var2 != null) {
            dk3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            mk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(svb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        kl3 kl3Var = this.Y;
        if (kl3Var != null) {
            kl3Var.updateColors();
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!ijc.w(X1)) {
            return false;
        }
        ArrayList l = qh7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && qh7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            py n = qh7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new z86(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                kjb D = kjb.D(getParentActivity(), this.currentAccount);
                D.y = new gk3(this);
                D.R(null);
                return;
            }
        }
        uk5 uk5Var2 = this.r0;
        if (uk5Var2 != null) {
            if (uk5Var2.W) {
                return;
            } else {
                ul.D2(uk5Var2);
            }
        }
        SpannableStringBuilder P2 = ul.P2(fg6.N0("StoriesPremiumHint2").replace('\n', ' '), svb.vj, 0, new gj3(this, (byte) 16), null);
        uk5 uk5Var3 = new uk5(getParentActivity(), 2);
        uk5Var3.r(8.0f);
        uk5Var3.d = 8000L;
        uk5Var3.j(true);
        uk5Var3.q(true);
        uk5Var3.h = ul.q.x - ul.M(148.0f);
        uk5Var3.u(P2);
        uk5Var3.o(1.0f, -40.0f);
        uk5Var3.i(getThemedColor(svb.uj));
        this.r0 = uk5Var3;
        uk5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, n0f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.r0.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.U1) {
            int i5 = qh7.w5;
            if ((i & 131072) == 0) {
                return;
            }
        }
        if (this.isPaused) {
            return;
        }
        int i6 = 0;
        while (i6 < 3) {
            if (i6 == 2) {
                el3 el3Var = this.D0;
                recyclerView = el3Var != null ? el3Var.b0 : null;
            } else {
                wl3[] wl3VarArr = this.f0;
                if (wl3VarArr != null) {
                    tl3 tl3Var = i6 < wl3VarArr.length ? wl3VarArr[i6].a : null;
                    if (tl3Var != null) {
                        r6 = wl3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = tl3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = qh7.w5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof sh3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            sh3 sh3Var = (sh3) childAt;
                            int i9 = qh7.w5;
                            if ((i & i4) != 0) {
                                sh3Var.b0(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                sh3Var.d0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (sh3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && ul.Q1()) {
                                    i2 = i6;
                                    sh3Var.setDialogSelected(sh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    sh3Var.d0(arrayList.contains(Long.valueOf(sh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof ric)) {
                                    ((ric) childAt).i(i);
                                } else if (childAt instanceof c29) {
                                    c29 c29Var = (c29) childAt;
                                    c29Var.A(i);
                                    if (arrayList != null) {
                                        c29Var.x(arrayList.contains(Long.valueOf(c29Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof ce9)) {
                                    ce9 ce9Var = (ce9) childAt;
                                    childCount = ce9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ce9Var.getChildAt(i3);
                                        if (childAt2 instanceof ok5) {
                                            ((ok5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof ric)) {
                        }
                        if (!this.U1) {
                            ce9 ce9Var2 = (ce9) childAt;
                            childCount = ce9Var2.getChildCount();
                            while (i3 < childCount) {
                            }
                        }
                        i8++;
                        i6 = i2;
                        i4 = 131072;
                    }
                }
            }
            i2 = i6;
            i6 = i2 + 1;
            i4 = 131072;
        }
    }

    public final void H2() {
        ul.f3(new vi3(this, (byte) 7), 300L);
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            wg7 wg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                wg7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (wg7Var == null) {
                return dialog.pinned;
            }
            if (wg7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(wl3 wl3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (wl3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(wl3Var)) {
                    return true;
                }
                wg7 r3 = r3(wl3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = qh7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (ai3.B(j) && (a1 = qh7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!r3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        fk3 fk3Var;
        if ((this.U0 <= 1 && ((fk3Var = this.D1) == null || fk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !ai3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || se2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        xj.r0(this, fg6.M0(2131744983, null), fg6.M0(2131744975, null), null);
        return false;
    }

    public final boolean I2(wl3 wl3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int p3 = p3();
        int q3 = q3();
        if (i == 0 || i == p3 || i == q3 || !wl3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (q3 >= i || i >= p3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / ul.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            cq cqVar = wl3Var.b;
            if (i2 < f) {
                cqVar.z(-i);
                return true;
            }
            cqVar.z(q3 - i);
            return true;
        }
        int M = ul.M(48.0f);
        int i3 = i - q3;
        int i4 = M / 2;
        cq cqVar2 = wl3Var.b;
        if (i3 < i4) {
            cqVar2.z(-i3);
            return true;
        }
        cqVar2.z(M - i3);
        return true;
    }

    public final boolean I3(int i) {
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().u2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(wl3 wl3Var) {
        if (wl3Var == null) {
            return false;
        }
        if (K3(wl3Var)) {
            return true;
        }
        wg7 r3 = r3(wl3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = qh7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // wa4
    public final void J(float f, int i) {
        t7 t7Var;
        if (i != 3 || (t7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (fma.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = yw6.d0(this.currentAccount).E;
            String p0 = PremiumPreviewFragment.p0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(p0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    df4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!ai3.y(j)) {
            if (!ai3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131745269, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                wdVar.U = fg6.M0(2131743685, null);
            } else if (i3 != 0) {
                wdVar.U = fg6.M0(2131746851, null);
            } else {
                wdVar.U = fg6.M0(2131748851, null);
            }
            alertDialog$Builder.g(fg6.M0(2131747506, null), null);
            showDialog(wdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!se2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = qh7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((se2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = fg6.M0(2131745269, null);
        wd wdVar2 = alertDialog$Builder2.a;
        wdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            wdVar2.U = fg6.M0(2131743686, null);
        } else if (i4 == 2) {
            wdVar2.U = fg6.M0(2131746262, null);
        } else {
            wdVar2.U = fg6.M0(2131752407, null);
        }
        alertDialog$Builder2.g(fg6.M0(2131747506, null), null);
        showDialog(wdVar2);
        return false;
    }

    public final boolean J3() {
        return this.E2 == null && this.p2 == null;
    }

    public final void J4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (se2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (ul.Q1()) {
            getNotificationCenter().k(yt7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void K2(boolean z) {
        fq2 fq2Var;
        TLRPC.ChatFull chatFull;
        am3 am3Var = this.L1;
        if (am3Var == null || (fq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        am3Var.j(fq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(fg6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean K3(wl3 wl3Var) {
        return wl3Var != null && I3(wl3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2(wl3 wl3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = wl3Var.c.K0();
        int M0 = wl3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null && ll3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            ef9 L = wl3Var.a.L(M0);
            boolean z6 = L != null && L.f == 11;
            this.d2 = z6;
            if (z6) {
                A3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = wl3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = wl3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((wg7) T0.get(wl3Var.h)).g;
                int i6 = qh7.w5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= n3(this.currentAccount, wl3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < n3(this.currentAccount, wl3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = wl3Var.s) == 7 || i == 8 || K3(wl3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = wl3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            ul.e3(new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xl3 xl3Var = xl3.this;
                                    if (z3) {
                                        qh7 messagesController = xl3Var.getMessagesController();
                                        int i7 = xl3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        xl3Var.getMessagesController().d3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().W1.get(this.Y2);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().X1.get(this.Y2)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = wl3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            ul.e3(new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xl3 xl3Var = xl3.this;
                                    if (z3) {
                                        qh7 messagesController = xl3Var.getMessagesController();
                                        int i7 = xl3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        xl3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = wl3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    ul.e3(new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            xl3 xl3Var = xl3.this;
                            if (z3) {
                                qh7 messagesController = xl3Var.getMessagesController();
                                int i7 = xl3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                xl3Var.getMessagesController().d3(1, -1, 100, z822, null);
                            }
                        }
                    });
                }
            }
        }
        z2 = false;
        z = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        i2 = wl3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        ul.e3(new Runnable() { // from class: lj3
            @Override // java.lang.Runnable
            public final void run() {
                xl3 xl3Var = xl3.this;
                if (z3) {
                    qh7 messagesController = xl3Var.getMessagesController();
                    int i7 = xl3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    xl3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void L3() {
        g31 g31Var = new g31(getParentActivity(), this.resourceProvider);
        g31Var.h(R.raw.email_check_inbox, new String[0]);
        g31Var.b.setText(fg6.M0(2131742311, null));
        z31.g(this, g31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, wg7 wg7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (wg7Var != null) {
            int i5 = wg7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            U4(true, true);
            H2();
            if (this.T1 != null) {
                for (int i7 = 0; i7 < this.T1.size(); i7++) {
                    if (((TLRPC.Dialog) this.T1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (wg7Var != null) {
            LongSparseIntArray longSparseIntArray = wg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(wg7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                R4(true, false);
            } else {
                ArrayList n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= n3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) n3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    }
                    i8++;
                }
            }
        }
        if (z3) {
            return;
        }
        if (i2 >= 0) {
            ArrayList arrayList = this.T1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i2));
                this.f0[0].y.D();
                this.f0[0].b(true);
                wl3 wl3Var = this.f0[0];
                yj3 yj3Var = wl3Var.c;
                if (wl3Var.s == 0 && x3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                yj3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                ul.f3(new vi3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        yfc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = us0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.a3(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            Bundle bundle = new Bundle();
            long B0 = k97.B0(k97Var.k);
            TLRPC.Message message = k97Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", k97.B0(message));
            } else {
                bundle.putLong("chat_id", -k97.B0(message));
            }
            bundle.putInt("message_id", k97Var.f1());
            gw1 gw1Var = new gw1(bundle);
            B3(gw1Var, k97Var);
            presentFragment(gw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(svb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / yt7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void N2() {
        if (this.f0 == null) {
            return;
        }
        int E2 = E2();
        int i = 0;
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i >= wl3VarArr.length) {
                return;
            }
            wl3 wl3Var = wl3VarArr[i];
            if (wl3Var != null) {
                tl3 tl3Var = wl3Var.a;
                tl3Var.setPadding(0, tl3Var.h3, 0, E2);
            }
            i++;
        }
    }

    public final void N3(int i) {
        Object obj;
        e4a e4aVar = this.D0.r0;
        if (i < e4aVar.a0 || i >= e4aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            yfc G = e4aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fg6.M0(2131754165, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.a0(null, null, 2131754164, "\"" + ijc.r(user) + "\"");
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.j(fg6.M0(2131745996, null), new j92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        wl3[] wl3VarArr = this.f0;
        if (wl3VarArr != null && !this.U1) {
            for (wl3 wl3Var : wl3VarArr) {
                if (wl3Var.getVisibility() == 0) {
                    if (z) {
                        wj3 wj3Var = wl3Var.y;
                        wj3Var.D();
                        wj3Var.A = true;
                    }
                    wl3Var.b(z);
                    L2(wl3Var);
                }
            }
        }
        ll3 ll3Var = this.A0;
        if (ll3Var == null || ll3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void O2() {
        tb2 tb2Var = this.A1;
        if (tb2Var != null) {
            tb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + ul.M(9.0f) + ul.M(7.0f));
        }
    }

    public final void O3(wl3 wl3Var, View view, int i) {
        int i2;
        if (view instanceof w95) {
            return;
        }
        boolean z = view instanceof sh3;
        if (z) {
            sh3 sh3Var = (sh3) view;
            if (sh3Var.n2) {
                i5(sh3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            D4(view, i, 0.0f, wl3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof ksb)) {
            wl3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = gu2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            gh5 gh5Var = new gh5(k);
            gh5Var.Z = new zj3(this);
            presentFragment(gh5Var);
            return;
        }
        if ((view instanceof wm3) && ((i2 = wl3Var.s) == 7 || i2 == 8)) {
            gm3 gm3Var = (gm3) wl3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (gm3Var == null || gm3Var.a != 17) ? null : gm3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                wg7 wg7Var = getMessagesController().N[wl3Var.s - 7];
                if (wg7Var != null) {
                    int i5 = wg7Var.a;
                    tq4 tq4Var = new tq4(this, false);
                    tq4Var.P1 = -1;
                    tq4Var.T1 = "";
                    tq4Var.U1 = new ArrayList();
                    tq4Var.W1 = "";
                    tq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    tq4Var.Z1 = arrayList;
                    tq4Var.q2 = -1;
                    tq4Var.t2 = -5;
                    tq4Var.P1 = i5;
                    tq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    tq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((wg7) arrayList2.get(i4)).a == i5) {
                                tq4Var.T1 = ((wg7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    tq4Var.V0();
                    showDialog(tq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((sh3) view).Y1;
            ul.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, wl3Var.d);
    }

    public final void O4(wl3 wl3Var) {
        int i;
        if (wl3Var.getVisibility() != 0) {
            return;
        }
        int i2 = wl3Var.d.w;
        if (wl3Var.s == 0 && x3() && wl3Var.a.getChildCount() == 0 && wl3Var.w == 2) {
            ((l96) wl3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        wl3Var.d.getClass();
        wl3Var.d.Q();
        int b = wl3Var.d.b();
        if (b == 1 && i2 == 1 && wl3Var.d.d(0) == 5) {
            wl3Var.b(true);
        } else {
            wl3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                wl3Var.E.b(i2);
            }
        }
        try {
            wl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? wl3Var.x : null);
        } catch (Exception e) {
            if4.g(e, true);
        }
        L2(wl3Var);
    }

    public final void P2() {
        wl3 wl3Var;
        float o3 = o3(true);
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            boolean z = ll3Var.getAlpha() != o3;
            float T1 = ul.T1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(T1);
            this.A0.setScaleY(T1);
            this.A0.setVisibility(o3 > 0.0f ? 0 : 8);
            if (z && (wl3Var = this.f0[0]) != null) {
                wl3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void P3() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (qh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(gu2.k("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.E2 != null) {
            ArrayList arrayList = this.K2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(fk7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.s(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void P4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -q3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(n63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        float f = this.n.e;
        float T1 = ul.T1(0.2f, 1.0f, f);
        hk3 hk3Var = this.E1;
        if (hk3Var != null) {
            hk3Var.setScaleX(T1);
            this.E1.setScaleY(T1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        tb2 tb2Var = this.A1;
        if (tb2Var != null) {
            tb2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Q3() {
        qh7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        jj4 jj4Var;
        ll3 ll3Var = this.A0;
        if (ll3Var == null) {
            s5(true, true);
            ll3Var = this.A0;
            if (ll3Var == null) {
                return;
            }
        }
        int tabsCount = ll3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((wg7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        ll3 ll3Var2 = this.A0;
        if (tabsCount < 0) {
            ll3Var2.getClass();
        } else if (tabsCount < ll3Var2.getTabsCount()) {
            jj4Var = (jj4) ll3Var2.h.get(tabsCount);
            if (jj4Var != null) {
                ll3 ll3Var3 = this.A0;
                ArrayList arrayList = ll3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                ll3Var3.i((jj4) f10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            wl3[] wl3VarArr = this.f0;
            if (wl3VarArr == null || wl3VarArr.length <= 0 || wl3VarArr[0].h != jj4Var.a) {
                this.A0.i(jj4Var, tabsCount);
                return;
            }
            return;
        }
        jj4Var = null;
        if (jj4Var != null) {
        }
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float s3 = 1.0f - s3();
        ct4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * s3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void R3(wd[] wdVarArr) {
        br2.e(wdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        pk3 pk3Var = this.H3;
        if (pk3Var == null || !pk3Var.c()) {
            int i = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -ul.M(81.0f);
            wl3[] wl3VarArr = this.f0;
            if (!z) {
                wl3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                v07 v07Var = wl3VarArr[0].r;
                v07Var.b = 1;
                v07Var.o(i, i2, false, false);
                P4();
            }
        }
    }

    public final void S2() {
        ct4.d(this.h0, pvb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(wd wdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (tLObject == null) {
            xj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(yt7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        bu buVar = new bu((Object) this, j, (byte) 14);
        Pattern pattern = xj.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = uic.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            qwb.X(textView, svb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((fg6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.s(ul.M(12.0f));
            gf0 gf0Var = new gf0(parentActivity);
            gf0Var.setRoundRadius(ul.M(20.0f));
            frameLayout.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            xg4.w(textView2, svb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((fg6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(fg6.M0(2131748992, null));
            boolean z = fg6.a0;
            frameLayout.addView(textView2, n0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                uc0Var.p(chat);
                gf0Var.g(chat, uc0Var);
            } else if (ijc.B(user)) {
                uc0Var.p = 0.8f;
                uc0Var.f(12);
                gf0Var.n(null, null, uc0Var, user);
            } else if (user.id == e2) {
                uc0Var.p = 0.8f;
                uc0Var.f(1);
                gf0Var.n(null, null, uc0Var, user);
            } else {
                uc0Var.p = 1.0f;
                uc0Var.q(user);
                gf0Var.g(user, uc0Var);
            }
            textView.setText(ul.U2(str));
            alertDialog$Builder.j(fg6.M0(2131749012, null), new m0(buVar, (byte) 9));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        u3a u3aVar = this.Z;
        if (u3aVar != null) {
            u3aVar.b(true);
        }
        kl3 kl3Var = this.Y;
        if (kl3Var != null) {
            kl3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        ct4.d(this.g0, pvb.C(fma.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        Z2();
        R2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void T4(float f) {
        this.d0 = f;
        for (wl3 wl3Var : this.f0) {
            tl3 tl3Var = wl3Var.a;
            for (int i = 0; i < tl3Var.getChildCount(); i++) {
                View childAt = tl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= wl3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        ct4.d(this.k0, pvb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            mk3Var.invalidate();
        }
    }

    public final /* synthetic */ void U3() {
        if (this.f0 == null) {
            return;
        }
        if (this.U1 || this.isPaused) {
            this.S3 = true;
            return;
        }
        this.S3 = false;
        getMessagesController().i5(null);
        N4(false);
    }

    public final void U4(boolean z, boolean z2) {
        if (this.f0 == null || this.U1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        wl3 wl3Var = this.f0[0];
        wl3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = wl3Var.a.e0();
        wl3[] wl3VarArr = this.f0;
        if (e0) {
            wl3VarArr[0].a.post(new vi3(this, b));
        } else {
            wl3VarArr[0].d.f();
        }
    }

    public final void V2() {
        ct4.d(this.m0, pvb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3(int i, sy5 sy5Var) {
        if (this.currentAccount != i) {
            sy5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            rl3 rl3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            fk3 fk3Var = this.D1;
            CharSequence fieldText = fk3Var != null ? fk3Var.getFieldText() : null;
            launchActivity.N0(i);
            xl3 xl3Var = new xl3(this.arguments);
            xl3Var.E2 = rl3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    xl3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        xl3Var.H2 = null;
                    } else {
                        xl3Var.H2 = charSequence;
                        xl3Var.G2 = null;
                        xl3Var.F2 = null;
                        if (xl3Var.D1 != null) {
                            xl3Var.C2(fieldText);
                        } else {
                            xl3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                xl3Var.F2 = null;
            } else {
                xl3Var.F2 = arrayList;
                xl3Var.G2 = null;
                xl3Var.O2 = false;
                if (xl3Var.D1 != null) {
                    xl3Var.C2(fieldText);
                } else {
                    xl3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(xl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        wl3 wl3Var;
        if (fma.o() <= 1 || !wc6.e(32768)) {
            return;
        }
        wl3[] wl3VarArr = this.f0;
        if (z) {
            if (wl3VarArr != null && (wl3Var = wl3VarArr[0]) != null) {
                wl3Var.setLayerType(2, null);
                this.f0[0].setClipChildren(false);
                this.f0[0].setClipToPadding(false);
                this.f0[0].a.setClipChildren(false);
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setLayerType(2, null);
            }
            View view = this.fragmentView;
            if (view != null) {
                ((ViewGroup) view).setClipChildren(false);
                this.fragmentView.requestLayout();
                return;
            }
            return;
        }
        if (wl3VarArr != null) {
            int i = 0;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i >= wl3VarArr2.length) {
                    break;
                }
                wl3 wl3Var2 = wl3VarArr2[i];
                if (wl3Var2 != null) {
                    wl3Var2.setLayerType(0, null);
                    wl3Var2.setClipChildren(true);
                    wl3Var2.setClipToPadding(true);
                    wl3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            mk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    public final void W2() {
        vb vbVar;
        boolean z = !this.l2 && ((vbVar = this.L0) == null || vbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        pm4 pm4Var = this.K3;
        if (pm4Var != null) {
            ((wn6) pm4Var.a).F.a(z, true);
        }
    }

    public final /* synthetic */ void W3() {
        qh7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        wl3[] wl3VarArr = this.f0;
        if (wl3VarArr != null) {
            int paddingTop = wl3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        z31 z31Var = this.q3;
        if (z31Var != null) {
            z31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            rn rnVar = this.G3;
            float f2 = (int) f;
            float f3 = rnVar.f;
            rnVar.h = f2;
            rnVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(t1f.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        Z2();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, vn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        pk3 pk3Var;
        vb vbVar;
        ll3 ll3Var;
        if (!this.s3 && (((pk3Var = this.H3) == null || !pk3Var.c()) && (((vbVar = this.L0) == null || vbVar.getVisibility() != 0) && ((ll3Var = this.A0) == null || !ll3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ll3 ll3Var2 = this.A0;
                boolean z2 = ll3Var2 == null || ll3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                ll3 ll3Var3 = this.A0;
                boolean z3 = ll3Var3 == null || ll3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                fma.m(this.currentAccount);
                if (!z) {
                    return z2;
                }
                if (!z3 || z2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void X2() {
        R2();
        ct4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            qh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            q5();
        }
    }

    public final void X4(float f) {
        this.z1 = f;
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (fma.o() != 0) {
            wc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        String M0 = fg6.M0(s3() > 0.5f ? 2131745379 : 2131745486, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            K4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().l0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        qh7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(yt7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || n3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
            return;
        }
        this.f0[0].a.setEmptyView(null);
        this.f0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void Y4(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.G2 = null;
            this.H2 = null;
            return;
        }
        this.G2 = str;
        this.H2 = null;
        this.F2 = null;
        if (this.D1 != null) {
            C2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void Z2() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - t1f.a(((-this.O) - q3()) / ul.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - s3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        z3(false);
        if (i == 103 && se2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || se2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.Y2) != 0 && n3(this.currentAccount, this.f0[0].s, i4, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            U4(true, true);
            if (this.T1 != null) {
                i3 = 0;
                while (i3 < this.T1.size()) {
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            H2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView v3 = v3();
        if (v3 != null) {
            v3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: jj3
                @Override // java.lang.Runnable
                public final void run() {
                    xl3.this.J4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((TLRPC.Dialog) arrayList2.get(i6)).id == j) {
                i5 = i6;
                break;
            }
            i6++;
        }
        if (i == 102) {
            if (i2 < 0 || i5 >= 0 || (arrayList = this.T1) == null) {
                U4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void Z4(float f) {
        if (fma.o() <= 0) {
            boolean z = j21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (fma.o() > 1 && wc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-ul.M(40.0f));
                mk3 mk3Var = this.F0;
                if (mk3Var != null) {
                    mk3Var.setTranslationX(f2);
                }
                kl3 kl3Var = this.Y;
                if (kl3Var != null) {
                    kl3Var.setTranslationX(f2);
                }
                pk3 pk3Var = this.H3;
                if (pk3Var == null || pk3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -ul.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            mk3 mk3Var2 = this.F0;
            if (mk3Var2 != null) {
                mk3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            kl3 kl3Var2 = this.Y;
            if (kl3Var2 != null) {
                kl3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            pk3 pk3Var2 = this.H3;
            if (pk3Var2 == null || pk3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.E) {
                this.H3.getFragmentView().setScaleX(f6);
                this.H3.getFragmentView().setScaleY(f6);
                this.H3.getFragmentView().setTranslationX(f5);
            }
            this.H3.getFragmentView().setPivotX(0.0f);
            this.H3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void a3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float T1 = ul.T1(0.98f, 1.0f, f);
            this.a0.setScaleX(T1);
            this.a0.setScaleY(T1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        sqc sqcVar = this.b0;
        in0 in0Var = this.s;
        if (sqcVar != null) {
            float f2 = 1.0f - in0Var.e;
            sqcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        zk4 zk4Var = this.c0;
        if (zk4Var != null) {
            float f3 = in0Var.e;
            zk4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", uic.h(this.currentAccount).e());
        presentFragment(new gw1(bundle));
    }

    public final void a5(wl3 wl3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            wl3Var.a.setViewsOffset(f);
            wl3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= ul.M(90.0f) || this.V) {
                return;
            }
            mk3 mk3Var = this.F0;
            ValueAnimator valueAnimator = mk3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                mk3Var.i(mk3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().s(new gj3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Xk));
        hashSet.add(Integer.valueOf(svb.Wk));
        hashSet.add(Integer.valueOf(svb.bl));
        hashSet.add(Integer.valueOf(svb.al));
        hashSet.add(Integer.valueOf(svb.Zk));
        hashSet.add(Integer.valueOf(svb.Yk));
        hashSet.add(Integer.valueOf(svb.Ri));
        hashSet.add(Integer.valueOf(svb.g8));
        hashSet.add(Integer.valueOf(svb.Ne));
        hashSet.add(Integer.valueOf(svb.Hj));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Me));
        hashSet.add(Integer.valueOf(svb.Le));
        hashSet.add(Integer.valueOf(svb.Ke));
        hashSet.add(Integer.valueOf(svb.Je));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.T8));
        hashSet.add(Integer.valueOf(svb.f9));
        hashSet.add(Integer.valueOf(svb.W8));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.S9));
        hashSet.add(Integer.valueOf(svb.R9));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.e9));
        hashSet.add(Integer.valueOf(svb.d9));
        hashSet.add(Integer.valueOf(svb.c9));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.M7));
        hashSet.add(Integer.valueOf(svb.N7));
        hashSet.add(Integer.valueOf(svb.h9));
        hashSet.add(Integer.valueOf(svb.n9));
        hashSet.add(Integer.valueOf(svb.l9));
        hashSet.add(Integer.valueOf(svb.Y8));
        hashSet.add(Integer.valueOf(svb.o9));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.k9));
        hashSet.add(Integer.valueOf(svb.L7));
        hashSet.add(Integer.valueOf(svb.b8));
        hashSet.add(Integer.valueOf(svb.a8));
        hashSet.add(Integer.valueOf(svb.Z7));
        hashSet.add(Integer.valueOf(svb.Y7));
        hashSet.add(Integer.valueOf(svb.X7));
        hashSet.add(Integer.valueOf(svb.W7));
        hashSet.add(Integer.valueOf(svb.V7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.K7));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.ok));
        hashSet.add(Integer.valueOf(svb.Z5));
        hashSet.add(Integer.valueOf(svb.B9));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.y9));
        hashSet.add(Integer.valueOf(svb.x9));
        hashSet.add(Integer.valueOf(svb.w9));
        hashSet.add(Integer.valueOf(svb.v9));
        hashSet.add(Integer.valueOf(svb.u9));
        hashSet.add(Integer.valueOf(svb.t9));
        hashSet.add(Integer.valueOf(svb.s9));
        hashSet.add(Integer.valueOf(svb.r9));
        hashSet.add(Integer.valueOf(svb.q9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.b9));
        hashSet.add(Integer.valueOf(svb.a9));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.U9));
        hashSet.add(Integer.valueOf(svb.T9));
        hashSet.add(Integer.valueOf(svb.wi));
        hashSet.add(Integer.valueOf(svb.I5));
        hashSet.add(Integer.valueOf(svb.E8));
        hashSet.add(Integer.valueOf(svb.G8));
    }

    public final void b3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = ul.n;
        int M = ul.M(this.a);
        int i2 = this.q4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.b0 != null ? ul.M(50.0f) : 0);
        am3 am3Var = this.L1;
        int c = M2 + (am3Var != null ? (int) am3Var.c(ul.M(7.0f)) : 0);
        el3 el3Var = this.D0;
        SparseArray sparseArray = el3Var.h;
        el3Var.W0 = c;
        el3Var.X0 = i;
        j3a j3aVar = el3Var.b0;
        if (z) {
            j3aVar.x1(0, c, 0, i);
        } else {
            j3aVar.setPadding(0, c, 0, i);
        }
        el3Var.P0.j(el3Var.W0, el3Var.X0, z);
        d4a d4aVar = el3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d4aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = el3Var.W0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != el3Var.X0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = el3Var.X0;
            d4aVar.requestLayout();
        }
        q4a.Q(el3Var.i0, el3Var.l0, el3Var.W0, el3Var.X0, z);
        q4a.Q(el3Var.n0, el3Var.q0, el3Var.W0, el3Var.X0, z);
        q4a.Q(el3Var.u0, el3Var.x0, el3Var.W0, el3Var.X0, z);
        iq8 iq8Var = el3Var.s0;
        int i5 = el3Var.W0;
        int i6 = el3Var.X0;
        iq8Var.setClipToPadding(false);
        mhc mhcVar = iq8Var.c;
        iq8Var.K = z;
        iq8Var.setPadding(0, i5, 0, i6);
        if (z) {
            mhcVar.x1(0, i5, 0, i6);
        } else {
            mhcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) mhcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        iq8Var.K = false;
        c3a c3aVar = el3Var.J0;
        if (c3aVar != null) {
            c3aVar.b(el3Var.W0, el3Var.X0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof gk4) {
                ((gk4) view).j(el3Var.W0, el3Var.X0, z);
            }
        }
        for (int i8 = 0; i8 < el3Var.getChildCount(); i8++) {
            if (el3Var.getChildAt(i8) instanceof gk4) {
                ((gk4) el3Var.getChildAt(i8)).j(el3Var.W0, el3Var.X0, z);
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        yw6 d0 = yw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new nc7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        qs qsVar = new qs(getParentActivity(), this.currentAccount, getResourceProvider(), new aj3(this, r1, (byte) 1), new hf3(r1, (byte) 2));
        qy0 i = er8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = qsVar;
        i.S0 = (byte) 49;
        i.show();
        qy0[] qy0VarArr = {i};
        i.H(svb.h5);
    }

    public final void c3() {
        if (this.L1 != null) {
            float T1 = ul.T1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(T1);
            this.L1.setScaleY(T1);
            this.L1.setVisibility(0);
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = qh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new io0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c5(sh3 sh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        xl3 xl3Var;
        char c;
        long j3;
        wg7 wg7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        xl3 xl3Var2;
        long j4;
        boolean z3;
        int i2;
        boolean z4;
        Object[] objArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        final long j5;
        int i7;
        boolean z5;
        int i8;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
        ArrayList arrayList2;
        xk3 xk3Var;
        c8 c8Var;
        boolean z6;
        final xl3 xl3Var3 = this;
        int i9 = yt7.s;
        boolean Y = se2.Y(sh3Var.g2);
        byte b2 = 0;
        if (!sh3Var.W()) {
            long dialogId = sh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = sh3Var.getMessageId();
            if (!ai3.B(dialogId)) {
                if (ai3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (xl3Var3.a3 == 0 || ((b = br2.b(xl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = xl3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
                        if (messageId == 0 || M0 == null || M0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -M0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = xl3Var3.a3 == j && xl3Var3.getMessagesController().n4.S0.f && xl3Var3.getMessagesController().N0 && xl3Var3.getMessagesController().I0 != null && xl3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(xl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    xk3 xk3Var2 = new xk3(xl3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(xl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    xk3Var2.addView(linearLayout3);
                    int size = xl3Var3.getMessagesController().I0.size();
                    int i10 = 0;
                    c8 c8Var2 = null;
                    while (i10 < size) {
                        final wg7 wg7Var2 = (wg7) xl3Var3.getMessagesController().I0.get(i10);
                        if (wg7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = wg7Var2.a(k5.a(xl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = ik4.y0(xl3Var3, wg7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, xl3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = wg7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable C5 = k97.C5(yx3.m(str, paint.getFontMetricsInt(), false, null, 0), wg7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(wg7Var2.n ? 26 : 0);
                            c8Var3.k(C5, 0, new uq4(xl3Var3.getParentActivity(), R.drawable.msg_folders, wg7Var2.m));
                            c8Var3.getTextView().setEmojiColor(xl3Var3.getThemedColor(svb.Di));
                            c8Var3.setMinimumWidth(yt7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            xk3Var = xk3Var2;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: pj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    wg7 wg7Var3 = wg7Var2;
                                    LongSparseIntArray longSparseIntArray = wg7Var3.j;
                                    xl3 xl3Var4 = xl3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        wg7Var3.h.remove(Long.valueOf(j7));
                                        wg7Var3.i.add(Long.valueOf(j7));
                                        vi4.z0(wg7Var3, wg7Var3.g, wg7Var3.b, wg7Var3.c, wg7Var3.n, wg7Var3.m, wg7Var3.h, wg7Var3.i, longSparseIntArray, false, false, true, true, false, xl3Var4, null);
                                        xl3Var4.v3().k(j7, 21, Integer.valueOf(arrayList6.size()), wg7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                wg7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            wg7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            vi4.z0(wg7Var3, wg7Var3.g, wg7Var3.b, wg7Var3.c, wg7Var3.n, wg7Var3.m, wg7Var3.h, wg7Var3.i, longSparseIntArray, false, false, true, true, false, xl3Var4, null);
                                            wg7Var3 = wg7Var3;
                                        }
                                        xl3Var4.v3().k(j6, 20, Integer.valueOf(arrayList5.size()), wg7Var3, null, null);
                                    }
                                    xl3Var4.z3(true);
                                    xl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            xl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            xk3Var2 = xk3Var;
                            c8Var2 = c8Var;
                            Y = z5;
                            z7 = z6;
                            size = i7;
                            i10 = i8 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i7 = size;
                        z5 = Y;
                        i8 = i10;
                        c8Var = c8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        xk3Var = xk3Var2;
                        z6 = z7;
                        dialogId = j5;
                        xl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        xk3Var2 = xk3Var;
                        c8Var2 = c8Var;
                        Y = z5;
                        z7 = z6;
                        size = i7;
                        i10 = i8 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr6 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    c8 c8Var4 = c8Var2;
                    i = 8;
                    xk3 xk3Var3 = xk3Var2;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(svb.H8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(fg6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(yt7.p2);
                        c8Var5.setOnClickListener(new qj3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, n0f.o(-1, 8));
                        linearLayout2.addView(xk3Var3);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    i = 8;
                    linearLayout = null;
                }
                Object[] objArr3 = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? 3 : 2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    c8 c8Var6 = new c8(getParentActivity(), true, false);
                    c8Var6.k(fg6.M0(2131750770, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(yt7.p2);
                    c8Var6.setOnClickListener(new og3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new yv2(objArr3, (byte) 25));
                }
                if (z) {
                    xl3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (sh3Var.getHasUnread()) {
                        c8Var7.k(fg6.M0(2131748425, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(fg6.M0(2131748424, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(yt7.p2);
                    xl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new rg(xl3Var, sh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
                int i11 = xl3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!xl3Var.actionBar.C() || xl3Var.actionBar.D(null));
                if (z8) {
                    j3 = dialogId;
                    wg7Var = xl3Var.getMessagesController().N[xl3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    wg7Var = null;
                }
                if (xl3Var.H3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = xl3Var.getMessagesController().W0(xl3Var.Y2);
                    int size2 = W0.size();
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    while (true) {
                        if (i12 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                            objArr2 = objArr3;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) W0.get(i12);
                        zArr = zArr2;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            z4 = z8;
                            if (!xl3Var.H3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!xl3Var.getMessagesController().G2(dialog2.id, false)) {
                                    break;
                                }
                                i12++;
                                z8 = z4;
                                size2 = i6;
                                zArr2 = zArr;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                                objArr3 = objArr2;
                            } else {
                                i6 = size2;
                                if (ai3.B(dialog2.id)) {
                                    i14++;
                                } else {
                                    i13++;
                                }
                            }
                        } else {
                            z4 = z8;
                            i6 = size2;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                        objArr2 = objArr3;
                        i12++;
                        z8 = z4;
                        size2 = i6;
                        zArr2 = zArr;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        objArr3 = objArr2;
                    }
                    if (dialog == null || xl3Var.H3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = ai3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (wg7Var == null || !wg7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || wg7Var == null) ? (xl3Var.Y2 == 0 && wg7Var == null) ? xl3Var.getUserConfig().p() ? xl3Var.getMessagesController().n4.j1.f() : xl3Var.getMessagesController().n4.i1.f() : xl3Var.getUserConfig().p() ? xl3Var.getMessagesController().g3 : xl3Var.getMessagesController().f3 : 100 - wg7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(xl3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (xl3Var.H3(dialog)) {
                        c8Var8.k(fg6.M0(2131743441, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(fg6.M0(2131746920, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(yt7.p2);
                    long j7 = j3;
                    bp0 bp0Var = new bp0(xl3Var, wg7Var, dialog, j7, (byte) 2);
                    xl3Var2 = xl3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(bp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var8);
                } else {
                    xl3Var2 = xl3Var;
                    j4 = j3;
                }
                if (ai3.D(j4) && ijc.D(xl3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    c8 c8Var9 = new c8(xl3Var2.getParentActivity(), false, false);
                    if (xl3Var2.getMessagesController().p2(j4, 0L, null)) {
                        c8Var9.k(fg6.M0(2131743446, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(fg6.M0(2131748058, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(yt7.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new qz(xl3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var9);
                }
                if (z) {
                    if (xl3Var2.p2 != null) {
                        xl3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    xl3Var2.M4();
                    xl3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    xl3 xl3Var4 = new xl3(bundle2);
                    Point point = ul.q;
                    if (point.x > point.y) {
                        objArr[0] = xl3Var4;
                        xl3Var2.presentFragmentAsPreview(xl3Var4);
                        return false;
                    }
                    objArr[0] = xl3Var4;
                    xl3Var2.presentFragmentAsPreviewWithMenu(xl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                c8 c8Var10 = new c8(xl3Var2.getParentActivity(), i2, z3);
                c8Var10.setIconColor(xl3Var2.getThemedColor(svb.p7));
                int i16 = svb.q7;
                c8Var10.setTextColor(xl3Var2.getThemedColor(i16));
                c8Var10.i(0.12f, i16);
                c8Var10.k(fg6.M0(2131751556, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(yt7.p2);
                c8Var10.setOnClickListener(new og3(xl3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var10);
                if (!xl3Var2.getMessagesController().C(bundle, xl3Var2, null, null)) {
                    return false;
                }
                if (xl3Var2.p2 != null) {
                    xl3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                xl3Var2.M4();
                xl3Var2.parentLayout.setHighlightActionButtons(true);
                gw1 gw1Var = new gw1(bundle);
                Point point2 = ul.q;
                if (point2.x > point2.y) {
                    objArr[0] = gw1Var;
                    xl3Var2.presentFragmentAsPreview(gw1Var);
                    return true;
                }
                objArr[0] = gw1Var;
                xl3Var2.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                gw1Var.ia = true;
                try {
                    gw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (sh3Var.getCurrentDialogFolderId() == 1) {
            B4(sh3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ll3 ll3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (ll3Var = this.A0) == null || ll3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        el3 el3Var = this.D0;
        if (el3Var == null) {
            return true;
        }
        el3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        a30 a30Var = new a30(this, context, this.resourceProvider, (byte) 1);
        a30Var.setAllowOverlayTitle(true);
        a30Var.H0 = true;
        if (a30Var.G0 == null) {
            b6 b6Var = new b6(a30Var.getContext(), (byte) 0);
            a30Var.G0 = b6Var;
            a30Var.addView(b6Var);
        }
        qwb.l(a30Var, 3, svb.t8, getResourceProvider());
        qwb.a(a30Var, svb.z8, getResourceProvider(), true);
        qwb.l(a30Var, 1, svb.v8, getResourceProvider());
        qwb.b(a30Var, svb.y8, getResourceProvider(), true);
        if (a30Var.A1 == null) {
            c6 c6Var = new c6(a30Var, a30Var.getContext(), a30Var.K0, a30Var.P0);
            a30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            a30Var.addView(a30Var.A1);
        }
        a30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(ul.M(4.0f));
        a30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-ul.M(3.0f));
        if (!this.inPreviewMode && (!ul.Q1() || this.Y2 == 0 || F3())) {
            return a30Var;
        }
        a30Var.setOccupyStatusBar(false);
        return a30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c93  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d89  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v181, types: [ce9, tl3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [tb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v284, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [nm0] */
    /* JADX WARN: Type inference failed for: r8v36, types: [ce9, tl3] */
    /* JADX WARN: Type inference failed for: r8v37, types: [ce9, tl3] */
    /* JADX WARN: Type inference failed for: r8v38, types: [androidx.recyclerview.widget.RecyclerView, tl3] */
    /* JADX WARN: Type inference failed for: r9v22, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        int i;
        byte b;
        float f2;
        float f3;
        gw1 gw1Var;
        ll3 ll3Var;
        kl3 kl3Var;
        kl3 kl3Var2;
        am3 am3Var;
        rl3 rl3Var;
        int i2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.l2 = false;
        this.m2 = false;
        this.W = false;
        this.X0 = null;
        this.A0 = null;
        ArrayList arrayList = this.K2;
        arrayList.clear();
        this.n3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        ul.e3(new eh1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        s6 x = this.actionBar.x();
        x.setTranslationX(-ul.M(5.0f));
        t7 a = x.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new bj3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && n3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i3 = svb.t8;
            int themedColor = getThemedColor(i3);
            int i4 = svb.v8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i4));
            this.n0 = t7Var;
            t7Var.setText(fg6.L0(2131751312).toUpperCase());
            if (this.n0.getTextView() != null) {
                qwb.X(this.n0.getTextView(), i4, getResourceProvider());
            }
            t7 t7Var2 = this.n0;
            qwb.R(t7Var2, t7Var2.getBackground(), null, qwb.M(i3), getResourceProvider());
            this.actionBar.addView(this.n0, n0f.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new bj3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new d49(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.p0 = c8Var;
            c8Var.setItemHeight(56);
            this.p0.k(fg6.L0(2131748349), 0, this.o0);
            this.p0.setContentDescription(fg6.L0(2131746276));
            t7 a2 = x.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(fg6.L0(2131754808));
            ?? d = x.d(3, new ColorDrawable(0));
            this.h0 = d;
            vs3 vs3Var = new vs3(context2, this.currentAccount);
            this.i0 = vs3Var;
            d.addView(vs3Var);
            this.h0.setContentDescription(fg6.L0(2131751301));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        kl3 kl3Var3 = new kl3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = kl3Var3;
        kl3Var3.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            t7 a3 = x.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            ul.D2(a3);
            this.m0.setOnClickListener(new bj3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new gj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new xt0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        u3a u3aVar = new u3a(r3, new u20(this, b7));
        this.Z = u3aVar;
        r3.addTextChangedListener(u3aVar);
        this.Y.setSearchFiltersListener(new bl3(this));
        this.Z.a();
        if (this.T0 == 0) {
            t7 a4 = x.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(fg6.L0(2131754834));
            this.l0.setOnClickListener(new bj3(this, (byte) 9));
            this.l0.setOnLongClickListener(new fj3(this, b5));
        }
        this.k0.setSearchFieldHint(fg6.L0(2131745509));
        this.k0.setContentDescription(fg6.L0(2131745509));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i5 = this.T0;
            if (i5 == 16) {
                this.actionBar.setTitle(fg6.L0(2131753086));
            } else if (this.O0) {
                this.actionBar.setTitle(fg6.L0(2131745925));
            } else if (this.P0) {
                this.actionBar.setTitle(fg6.L0(2131746104));
            } else if (i5 == 3 && this.h2 == null) {
                this.actionBar.setTitle(fg6.L0(2131750528));
            } else if (i5 == 10) {
                this.actionBar.setTitle(fg6.L0(2131745341));
            } else if (i5 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(fg6.L0(2131752083));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(fg6.L0(2131745342));
                        } else {
                            this.actionBar.setTitle(fg6.L0(2131752093));
                        }
                    } else {
                        this.actionBar.setTitle(fg6.L0(2131752068));
                    }
                } else {
                    this.actionBar.setTitle(fg6.L0(2131752095));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(fg6.L0(2131752095));
                        } else {
                            aVar.setTitle(fg6.L0(2131752068));
                        }
                    } else {
                        this.actionBar.setTitle(fg6.L0(2131752068));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(fg6.L0(2131752093));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(fg6.L0(2131752083));
                    } else {
                        aVar2.setTitle(fg6.L0(2131745342));
                    }
                }
            }
            qwb.h(svb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                je0 je0Var = new je0(false);
                this.g1 = je0Var;
                r4.setBackButtonDrawable(je0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(fg6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(ai3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(ul.M(28.0f));
                this.e3 = new uc0(this.b3);
                gf0 gf0Var = new gf0(getContext());
                this.d3 = gf0Var;
                gf0Var.setRoundRadius(ul.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, n0f.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                hm hmVar = new hm(ul.M(26.0f), null);
                this.F3 = hmVar;
                hmVar.a = true;
                Drawable e = f10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, ul.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + ul.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(svb.Vl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(uic.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new gj3(this, (byte) 6));
        int i6 = this.T0;
        if (((i6 == 0 && !this.n2) || i6 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            ll3 ll3Var2 = new ll3(this, context2, this.resourceProvider);
            this.A0 = ll3Var2;
            ll3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new ol3(this, context2));
        }
        int i7 = 17;
        if (this.t2 && uic.c() > 1) {
            this.F1 = x.g(11, 0, ul.M(56.0f));
            uc0 uc0Var = new uc0();
            uc0Var.s(ul.M(12.0f));
            gf0 gf0Var2 = new gf0(context2);
            gf0Var2.setRoundRadius(ul.M(18.0f));
            this.F1.addView(gf0Var2, n0f.e(36, 36, 17));
            this.F1.setOnClickListener(new bj3(this, b7));
            this.F1.setOnLongClickListener(new fj3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            uc0Var.q(f4);
            ImageReceiver imageReceiver = gf0Var2.getImageReceiver();
            int i8 = this.currentAccount;
            imageReceiver.d = i8;
            gf0Var2.k(sr5.m(i8, 1, f4), "50_50", sr5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? uc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 12));
        ql3 ql3Var = new ql3(this, context2);
        this.fragmentView = ql3Var;
        this.z4 = new oj3(this, ql3Var, new PointF(), r112 == true ? 1 : 0);
        int i9 = (this.Y2 == 0 && this.a3 == 0 && (((i2 = this.T0) == 0 && !this.n2) || i2 == 3)) ? 2 : 1;
        this.f0 = new wl3[i9];
        int i10 = 0;
        while (i10 < i9) {
            wl3 wl3Var = new wl3(this, context2);
            ql3Var.addView(wl3Var, n0f.c(-1.0f, -1));
            wl3Var.s = this.T0;
            this.f0[i10] = wl3Var;
            wn4 wn4Var = new wn4(context2);
            wl3Var.x = wn4Var;
            wn4Var.setViewType(7);
            wl3Var.x.setVisibility(b3);
            wl3Var.addView(wl3Var.x, n0f.e(-2, -2, i7));
            tl3 tl3Var = new tl3(this, context2, wl3Var);
            wl3Var.a = tl3Var;
            this.glassEngine.b(tl3Var);
            tl3 tl3Var2 = wl3Var.a;
            wl3Var.b = new cq(tl3Var2);
            tl3Var2.setAllowStopHeaveOperations(true);
            wl3Var.a.setAccessibilityEnabled(r11);
            wl3Var.a.w1(r11, true);
            wl3Var.a.setClipToPadding(r11);
            wl3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                qwb.h(svb.a7, getResourceProvider(), wl3Var.a);
            }
            wl3Var.y = new wj3(wl3Var.a, wl3Var);
            wl3Var.a.setVerticalScrollBarEnabled(true);
            wl3Var.a.setInstantClick(true);
            yj3 yj3Var = new yj3(this, wl3Var);
            wl3Var.c = yj3Var;
            yj3Var.i1(1);
            wl3Var.a.setLayoutManager(wl3Var.c);
            wl3Var.a.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
            wl3Var.addView(wl3Var.a, n0f.c(-1.0f, -1));
            wl3Var.a.setOnItemClickListener(new j92((Object) this, (Object) wl3Var, (byte) 25));
            wl3Var.a.setOnItemLongClickListener(new fj2(this, wl3Var, r11, (byte) 23));
            wl3Var.f = new vl3(this, wl3Var);
            wl3Var.E = new gd9(wl3Var.a, r11);
            yy5 yy5Var = new yy5(wl3Var.f);
            wl3Var.e = yy5Var;
            yy5Var.h(wl3Var.a);
            wl3Var.a.setOnScrollListener(new ak3(this, wl3Var));
            wl3Var.w = fma.l1 ? (byte) 2 : r11;
            if (wl3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                wl3Var.n = new bk3(fg6.L0(2131754715), fg6.L0(2131754717), wl3Var);
                boolean x3 = x3();
                bk3 bk3Var = wl3Var.n;
                if (x3) {
                    bk3Var.g();
                } else {
                    bk3Var.b();
                }
                wl3Var.n.X = wl3Var.w != 0;
            }
            ql3 ql3Var2 = ql3Var;
            int i11 = i10;
            byte b8 = 12;
            int i12 = i9;
            ck3 ck3Var = new ck3(this, this, context, wl3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, wl3Var);
            context2 = context;
            wl3Var.d = ck3Var;
            ck3Var.L = wl3Var.a;
            ck3Var.R = this.v2;
            if (wl3Var.s == 3) {
                ck3Var.n = getMessagesController().l5() && (rl3Var = this.E2) != null && rl3Var.F();
            }
            if (ul.Q1()) {
                long j = this.r2.a;
                if (j != 0) {
                    wl3Var.d.s = j;
                }
            }
            ck3 ck3Var2 = wl3Var.d;
            ck3Var2.M = wl3Var.n;
            wl3Var.a.setAdapter(ck3Var2);
            wl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? wl3Var.x : null);
            v07 v07Var = new v07(wl3Var.a, wl3Var.c);
            wl3Var.r = v07Var;
            v07Var.c = true;
            v07Var.d = true;
            v07Var.n = new cj3(this, b8);
            if (i11 != 0) {
                this.f0[i11].setVisibility(8);
            }
            i10 = i11 + 1;
            ql3Var = ql3Var2;
            i9 = i12;
            i7 = 17;
            r11 = 0;
            b3 = 8;
        }
        ql3 ql3Var3 = ql3Var;
        byte b9 = 3;
        zl3 zl3Var = new zl3(context2);
        this.M1 = zl3Var;
        int i13 = svb.d6;
        zl3Var.setColor(svb.v0(i13));
        ql3Var3.addView(this.M1, n0f.e(-1, 100, 48));
        this.C0 = ql3Var3.getChildCount();
        g3a g3aVar = new g3a((Activity) getContext());
        this.a0 = g3aVar;
        ql3Var3.addView(g3aVar, n0f.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        g3a g3aVar2 = this.a0;
        rm0 n = c2e.n(this.resourceProvider);
        ?? r5 = this.x4;
        lm0 b10 = r5.b(g3aVar2, n);
        er8.r(b10, ul.M(18.0f), 6.666f);
        this.a0.setPadding(0, ul.M(7.0f), 0, ul.M(7.0f));
        this.a0.setBlurredBackground(b10);
        zk4 zk4Var = new zk4(getParentActivity(), null);
        this.c0 = zk4Var;
        zk4Var.setPadding(0, ul.M(3.0f), 0, ul.M(3.0f));
        zk4 zk4Var2 = this.c0;
        zk4Var2.j3 = false;
        zk4Var2.setOnItemClickListener(new dj3(this, b2));
        this.a0.addView(this.c0, n0f.e(-1, -1, 48));
        ct4 ct4Var = new ct4(this.resourceProvider, context2, true);
        this.v0 = ct4Var;
        ct4Var.setContentDescription(fg6.L0(2131744154));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new bj3(this, (byte) 19));
        ql3Var3.addView(this.v0, ct4.c());
        ct4 ct4Var2 = new ct4(context2, this.resourceProvider);
        this.u0 = ct4Var2;
        ql3Var3.addView(ct4Var2, ct4.b());
        this.u0.setOnClickListener(new bj3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && qh7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            uk5 uk5Var = new uk5(context2, 2);
            uk5Var.r(8.0f);
            i = i13;
            uk5Var.d = 8000L;
            uk5Var.j(true);
            uk5Var.h = ul.M(165.0f);
            uk5Var.q(true);
            f = 8.0f;
            uk5Var.u(ul.I2(fg6.L0(2131744311), kjb.l(context2), "%s"));
            uk5Var.o(1.0f, -40.0f);
            uk5Var.i(getThemedColor(svb.uj));
            uk5Var.r0 = new gj3(this, (byte) 13);
            this.q0 = uk5Var;
            ql3Var3.addView(uk5Var, n0f.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
            i = i13;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || d3()) {
                tb2 tb2Var = new tb2(context2);
                this.A1 = tb2Var;
                tb2Var.setClipChildren(false);
                ?? r0 = this.A1;
                ibd ibdVar = this.w;
                r0.setWindowInsetsProvider(ibdVar);
                tb2 tb2Var2 = this.A1;
                tb2Var2.setInputIslandBubbleDrawable(r5.b(tb2Var2, c2e.n(this.resourceProvider)));
                tb2 tb2Var3 = this.A1;
                tb2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(tb2Var3, c2e.n(this.resourceProvider)));
                um0 um0Var = new um0(this.y4.b(this.A1, null));
                if (!fma.f() || wc6.e(262144)) {
                    um0Var.b(ul.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(um0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                fk3 fk3Var = this.D1;
                if (fk3Var != null) {
                    fk3Var.f1();
                }
                fk3 fk3Var2 = new fk3(this, getParentActivity(), ql3Var3);
                this.D1 = fk3Var2;
                fk3Var2.setInAppInsetsController(ibdVar);
                this.D1.i6 = false;
                ql3Var3.setClipChildren(false);
                ql3Var3.setClipToPadding(false);
                fk3 fk3Var3 = this.D1;
                fk3Var3.getClass();
                fk3Var3.X2 = !ul.E && ((gw1Var = fk3Var3.E3) == null || !gw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, ul.M(1.0f), ul.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, n0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                ql3Var3.addView(this.A1.getFadeView(), n0f.c(-1.0f, -1));
                ql3Var3.addView(this.A1, n0f.c(-1.0f, -1));
                if (y3() || this.G2 != null || this.H2 != null) {
                    C2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new gk3(this));
                hk3 hk3Var = new hk3(this, context2, this.resourceProvider);
                this.E1 = hk3Var;
                int M = ul.M(52.0f);
                int M2 = ul.M(38.0f);
                hk3Var.L = M;
                hk3Var.M = M2;
                hk3 hk3Var2 = this.E1;
                float M3 = ul.M(7.0f);
                float M4 = ul.M(f);
                hk3Var2.P = M3;
                hk3Var2.Q = M4;
                hk3 hk3Var3 = this.E1;
                hk3Var3.t0 = true;
                ql3Var3.addView(hk3Var3, n0f.e(yt7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i));
                this.E1.setOnClickListener(new bj3(this, b));
                this.E1.setOnLongClickListener(new fj3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                to9.p(this.G1, ul.M(12.0f));
                ll3Var = this.A0;
                if (ll3Var != null) {
                    lm0 b11 = r5.b(ll3Var, c2e.r(this.resourceProvider));
                    er8.r(b11, ul.M(18.0f), 6.666f);
                    this.A0.setPadding(0, ul.M(7.0f), 0, ul.M(7.0f));
                    this.A0.setBlurredBackground(b11);
                    this.A0.l(new gj3(this, (byte) 2), new gj3(this, b));
                    ql3Var3.addView(this.A0, n0f.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                kl3Var = this.Y;
                if (kl3Var != null) {
                    kl3Var.setupBlurredBackground(r5.b(kl3Var, c2e.n(this.resourceProvider)));
                }
                mk3 mk3Var = new mk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = mk3Var;
                mk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? ul.M(68.0f) : ul.O(16.66f));
                mk3 mk3Var2 = this.F0;
                mk3Var2.m0 = false;
                mk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    qh7.s1(this.currentAccount).I1();
                }
                ql3Var3.addView(this.actionBar, n0f.c(-2.0f, -1));
                if (!this.n2) {
                    rn rnVar = new rn(context2);
                    this.G3 = rnVar;
                    ql3Var3.addView(rnVar, n0f.e(20, 20, 51));
                }
                kl3Var2 = this.Y;
                if (kl3Var2 != null) {
                    ql3Var3.addView(kl3Var2, n0f.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = ql3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(ul.M(4.0f));
                    qwb.d(this.actionBar, svb.Vl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i));
                    qwb.b(this.actionBar, svb.O8, getResourceProvider(), false);
                    qwb.a(this.actionBar, svb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(svb.Q8), false);
                    this.actionBar.P(getThemedColor(svb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    vb vbVar = new vb((byte) 12, context2, this);
                    this.L0 = vbVar;
                    vbVar.setForeground(new ColorDrawable(qo2.o(getThemedColor(i), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new bj3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    ql3Var3.addView(this.L0, n0f.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i));
                this.s3 = false;
                if (this.p2 == null) {
                    k5(true, false, false, false);
                    this.Y.r.setText(this.p2);
                    this.Y.r.setSelection(this.p2.length());
                } else if (this.q2 != null) {
                    k5(true, false, false, true);
                    this.Z.b(true);
                    this.Y.r.setText(this.q2);
                    this.Y.r.setSelection(this.q2.length());
                    this.q2 = null;
                    kl3 kl3Var4 = this.Y;
                    if (kl3Var4 != null) {
                        kl3Var4.setTranslationY(t3() + (-ul.M(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                a aVar3 = this.actionBar;
                ql3 ql3Var4 = (ql3) this.fragmentView;
                Objects.requireNonNull(ql3Var4);
                aVar3.setDrawBlurBackground(new yv2(ql3Var4, (byte) 24));
                this.H3 = new pk3(this, context2, ql3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                ql3Var3.addView(this.F0, n0f.c(81.0f, -1));
                ql3Var3.addView(this.H3, n0f.c(-1.0f, -1));
                this.G0 = new yl3(context2);
                am3Var = this.L1;
                if (am3Var != null) {
                    ql3Var3.addView(am3Var, n0f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && se2.c(this.b3)) {
                    ro2 ro2Var = new ro2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) fg6.L0(2131751947));
                    spannableStringBuilder2.setSpan(ro2Var, 0, 1, 33);
                    g61 g61Var = new g61(context2, this.resourceProvider);
                    this.w0 = g61Var;
                    g61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new og3(this, new wd[1], b9));
                    p02 p02Var = new p02(getContext());
                    this.x0 = p02Var;
                    p02Var.setupColorKey(svb.a7);
                    this.x0.setFadeZoneBottom(ul.M(f2) + ul.n);
                    this.x0.setFadeHeightBottom(ul.M(24.0f));
                    ql3Var3.addView(this.x0, n0f.g());
                    ql3Var3.addView(this.w0, n0f.f(48.0f, -1, 80, ul.M(12.0f), 0, ul.M(12.0f), ul.M(12.0f) + ul.n));
                }
                E5(false);
                v5(false);
                a3();
                X2();
                Z2();
                Y2();
                W2();
                Q2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new cj3(this, (byte) 6);
                View view = this.fragmentView;
                cj3 cj3Var = new cj3(this, (byte) 7);
                WeakHashMap weakHashMap = gpc.a;
                yoc.i(view, cj3Var);
                return this.fragmentView;
            }
        } else {
            am3 am3Var2 = new am3(context2);
            this.L1 = am3Var2;
            byte b12 = 17;
            am3Var2.setOnAnimatedHeightChangedListener(new gj3(this, b12));
            lm0 a5 = r5.a(this.L1);
            a5.q(c2e.n(this.resourceProvider));
            a5.r(ul.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(ul.M(11.0f), ul.M(21.0f), ul.M(11.0f), ul.M(21.0f));
            this.L1.setBlurredBackground(a5);
            this.L1.setDefaultRadiusDp(this.a3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.I1 = frameLayout;
            this.L1.addView(frameLayout);
            this.L1.i(5, this.I1);
            this.L1.h(this.I1);
            this.L1.j(this.I1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.K1 = frameLayout2;
            this.L1.addView(frameLayout2);
            b = 4;
            this.L1.i(4, this.K1);
            this.L1.h(this.K1);
            this.L1.j(this.K1, true, false);
            dk3 dk3Var = new dk3(this, context2, this, (byte) 0);
            this.H1 = dk3Var;
            this.I1.addView(dk3Var);
            dk3 dk3Var2 = new dk3(this, context2, this, (byte) 1);
            this.J1 = dk3Var2;
            this.K1.addView(dk3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            wm3 wm3Var = new wm3(context2);
            this.O1 = wm3Var;
            wm3Var.setBackground(svb.M0(false));
            q5();
            d81.d0(new wi3(this, (byte) 0));
            d81.m0(new ga2(this, b12));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                fq2 fq2Var = new fq2(this.resourceProvider, context2, true);
                this.S1 = fq2Var;
                fq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, fg6.L0(2131751853), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(svb.M0(false));
                this.S1.setOnClickListener(new bj3(this, b9));
                this.L1.addView(this.S1);
                K2(false);
            }
        }
        f3 = 0.0f;
        ll3Var = this.A0;
        if (ll3Var != null) {
        }
        kl3Var = this.Y;
        if (kl3Var != null) {
        }
        mk3 mk3Var3 = new mk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = mk3Var3;
        mk3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? ul.M(68.0f) : ul.O(16.66f));
        mk3 mk3Var22 = this.F0;
        mk3Var22.m0 = false;
        mk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            qh7.s1(this.currentAccount).I1();
        }
        ql3Var3.addView(this.actionBar, n0f.c(-2.0f, -1));
        if (!this.n2) {
        }
        kl3Var2 = this.Y;
        if (kl3Var2 != null) {
        }
        this.y0 = ql3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i));
        qwb.b(this.actionBar, svb.O8, getResourceProvider(), false);
        qwb.a(this.actionBar, svb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(svb.Q8), false);
        this.actionBar.P(getThemedColor(svb.R8), true);
        if (!this.n2) {
            vb vbVar2 = new vb((byte) 12, context2, this);
            this.L0 = vbVar2;
            vbVar2.setForeground(new ColorDrawable(qo2.o(getThemedColor(i), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new bj3(this, (byte) 6));
            this.L0.setVisibility(8);
            ql3Var3.addView(this.L0, n0f.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        a aVar32 = this.actionBar;
        ql3 ql3Var42 = (ql3) this.fragmentView;
        Objects.requireNonNull(ql3Var42);
        aVar32.setDrawBlurBackground(new yv2(ql3Var42, (byte) 24));
        this.H3 = new pk3(this, context2, ql3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        ql3Var3.addView(this.F0, n0f.c(81.0f, -1));
        ql3Var3.addView(this.H3, n0f.c(-1.0f, -1));
        this.G0 = new yl3(context2);
        am3Var = this.L1;
        if (am3Var != null) {
        }
        if (this.a3 != 0) {
            ro2 ro2Var2 = new ro2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) fg6.L0(2131751947));
            spannableStringBuilder22.setSpan(ro2Var2, 0, 1, 33);
            g61 g61Var2 = new g61(context2, this.resourceProvider);
            this.w0 = g61Var2;
            g61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new og3(this, new wd[1], b9));
            p02 p02Var2 = new p02(getContext());
            this.x0 = p02Var2;
            p02Var2.setupColorKey(svb.a7);
            this.x0.setFadeZoneBottom(ul.M(f2) + ul.n);
            this.x0.setFadeHeightBottom(ul.M(24.0f));
            ql3Var3.addView(this.x0, n0f.g());
            ql3Var3.addView(this.w0, n0f.f(48.0f, -1, 80, ul.M(12.0f), 0, ul.M(12.0f), ul.M(12.0f) + ul.n));
        }
        E5(false);
        v5(false);
        a3();
        X2();
        Z2();
        Y2();
        W2();
        Q2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new cj3(this, (byte) 6);
        View view2 = this.fragmentView;
        cj3 cj3Var2 = new cj3(this, (byte) 7);
        WeakHashMap weakHashMap2 = gpc.a;
        yoc.i(view2, cj3Var2);
        return this.fragmentView;
    }

    public boolean d3() {
        return this.T0 == 10;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            s5d.a(getParentActivity(), new yt(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void d5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.n0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.V3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.V3 = animatorSet2;
        animatorSet2.setDuration(180L);
        t7 t7Var = this.n0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<t7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new vk3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (se2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        wg7 wg7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        j4a j4aVar;
        j4a j4aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == yt7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i9 >= wl3VarArr.length) {
                    break;
                }
                wl3 wl3Var = wl3VarArr[i9];
                boolean I42 = I4(wl3Var);
                if (this.B3 && I42) {
                    ul.f3(new ix2(this, wl3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    O4(wl3Var);
                }
                i9++;
            }
            ll3 ll3Var = this.A0;
            if (ll3Var != null && ll3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == yt7.v5) {
            G5(0, true);
            wl3[] wl3VarArr2 = this.f0;
            if (wl3VarArr2 != null) {
                for (wl3 wl3Var2 : wl3VarArr2) {
                    if (wl3Var2.getVisibility() == 0 && I4(wl3Var2)) {
                        gj3 gj3Var = this.T3;
                        ul.r(gj3Var);
                        ul.f3(gj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a3 != chatFull.id) {
                return;
            }
            this.c3 = chatFull;
            K2(false);
            if (this.f0 == null || this.U1) {
                return;
            }
            while (true) {
                wl3[] wl3VarArr3 = this.f0;
                if (i6 >= wl3VarArr3.length) {
                    return;
                }
                O4(wl3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == yt7.f2) {
                ll3 ll3Var2 = this.A0;
                if (ll3Var2 == null || ll3Var2.getVisibility() != 0) {
                    return;
                }
                ll3 ll3Var3 = this.A0;
                int defaultTabId = ll3Var3.getDefaultTabId();
                xu xuVar = ll3Var3.G;
                ArrayList arrayList2 = ll3Var3.h;
                int i10 = ll3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                jj4 jj4Var = (jj4) arrayList2.get(i10);
                if (jj4Var.d == ll3Var3.K.A(jj4Var.a) || ll3Var3.K.A(jj4Var.a) < 0) {
                    return;
                }
                xuVar.m1();
                if (ll3Var3.o0.get(i10) != jj4Var.a(true) || ll3Var3.j0) {
                    ll3Var3.j0 = true;
                    ll3Var3.requestLayout();
                    xuVar.setItemAnimator(ll3Var3.u0);
                    v30 v30Var = ll3Var3.J;
                    if (v30Var != null) {
                        v30Var.f();
                    }
                    ll3Var3.N = 0;
                    jj4 e = ll3Var3.e();
                    if (e != null) {
                        e.b(fg6.M0(2131750765, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ll3Var3.N = to9.w(24.0f, ((jj4) arrayList2.get(i11)).a(true), ll3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == yt7.e5) {
                G5(0, true);
                return;
            }
            if (i == yt7.d5) {
                G5(0, true);
                return;
            }
            if (i == yt7.n4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        wl3[] wl3VarArr4 = this.f0;
                        if (i12 >= wl3VarArr4.length) {
                            break;
                        }
                        tl3 tl3Var = wl3VarArr4[i12].a;
                        if (tl3Var != null) {
                            for (int i13 = 0; i13 < tl3Var.getChildCount(); i13++) {
                                View childAt = tl3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                ll3 ll3Var4 = this.A0;
                if (ll3Var4 != null) {
                    ll3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == yt7.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.s(true);
                    return;
                }
                return;
            }
            if (i == yt7.F4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                ll3 ll3Var5 = this.A0;
                if (ll3Var5 != null && ll3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = qh7.w5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = qh7.w5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(ai3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = qh7.w5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(uic.h(i2).f(), true);
                return;
            }
            int i18 = yt7.J2;
            boolean[] zArr = G4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == yt7.a0) {
                G5(0, true);
                return;
            }
            if (i == yt7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                ct4 ct4Var = this.u0;
                if (ct4Var != null) {
                    z2 = ct4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (wl3 wl3Var3 : this.f0) {
                    wl3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(n63.f);
                    this.e0.addUpdateListener(new yi3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    wl3[] wl3VarArr5 = this.f0;
                    if (i19 >= wl3VarArr5.length) {
                        break;
                    }
                    if (!wl3VarArr5[i19].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    G5(0, true);
                    return;
                }
                return;
            }
            if (i != yt7.j0) {
                if (i == yt7.h0) {
                    G5(0, true);
                    return;
                }
                if (i == yt7.I || i == yt7.J || i == yt7.L) {
                    int i20 = qh7.w5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == yt7.p0) {
                    T2();
                    return;
                }
                byte b2 = 15;
                if (i == yt7.R0) {
                    el3 el3Var = this.D0;
                    if (el3Var == null || (j4aVar2 = el3Var.e0) == null || (i5 = j4aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = j4aVar2.t0;
                    gk7.a0(i21).a.b(new tt(i21, i5, (Object) new on3(j4aVar2), (byte) 6));
                    return;
                }
                if (i == yt7.u0) {
                    int i22 = qh7.w5;
                    G5(32768, true);
                    return;
                }
                if (i == yt7.U0) {
                    el3 el3Var2 = this.D0;
                    if (el3Var2 == null || (j4aVar = el3Var2.e0) == null) {
                        return;
                    }
                    j4aVar.f();
                    return;
                }
                if (i == yt7.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == yt7.g5) {
                    w5(true, false);
                    el3 el3Var3 = this.D0;
                    if (el3Var3 != null) {
                        int currentPosition = el3Var3.getCurrentPosition();
                        eo0 eo0Var = el3Var3.W;
                        A5(eo0Var != null && eo0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == yt7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        TLRPC.User user = (TLRPC.User) objArr[1];
                        TLRPC.Chat chat = (TLRPC.Chat) objArr[2];
                        if (user == null || !user.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        Runnable rj3Var = new rj3(this, chat, longValue, booleanValue, user, z);
                        i3();
                        if (this.z0[0] == null) {
                            rj3Var.run();
                            return;
                        }
                        if (se2.c0(chat)) {
                            rj3Var.run();
                            return;
                        }
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(booleanValue ? 1 : 95, longValue, rj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == yt7.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.Y2;
                    if (i23 != intValue4 || i23 == 0) {
                        return;
                    }
                    if (isLastFragment()) {
                        finishFragment();
                        return;
                    } else {
                        removeSelfFromStack();
                        return;
                    }
                }
                if (i == yt7.P2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == yt7.Q2) {
                    z3 = true;
                } else if (i != yt7.R2) {
                    if (i == yt7.S2) {
                        e5();
                        return;
                    }
                    if (i == yt7.u1) {
                        g5();
                        q5();
                        qh7 messagesController = getMessagesController();
                        if (!messagesController.o5 && messagesController.F4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                im6 im6Var = new im6();
                                gj3 gj3Var2 = new gj3(this, (byte) 14);
                                gj3 gj3Var3 = new gj3(this, b2);
                                boolean z5 = c == 2;
                                im6Var.G = (byte) 3;
                                im6Var.a = 12;
                                im6Var.e0 = gj3Var2;
                                im6Var.f0 = gj3Var3;
                                im6Var.h0 = z5;
                                im6Var.i0 = true;
                                presentFragment(im6Var);
                                getMessagesController().o5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == yt7.M) {
                            ct4 ct4Var2 = this.u0;
                            if (ct4Var2 != null) {
                                ct4Var2.f(true, true);
                            }
                            wl3[] wl3VarArr6 = this.f0;
                            if (wl3VarArr6 != null) {
                                for (wl3 wl3Var4 : wl3VarArr6) {
                                    ck3 ck3Var = wl3Var4.d;
                                    ck3Var.R = false;
                                    ck3Var.e = true;
                                    ck3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == yt7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            el3 el3Var4 = this.D0;
                            HashMap hashMap = el3Var4.C0;
                            SparseArray sparseArray = el3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof gk4) {
                                    ((gk4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < el3Var4.getChildCount(); i25++) {
                                if (el3Var4.getChildAt(i25) instanceof gk4) {
                                    ((gk4) el3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            el3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                yj4 yj4Var = (yj4) arrayList4.get(i26);
                                k97 k97Var = (k97) hashMap.get(yj4Var);
                                if (k97Var != null) {
                                    long B0 = k97.B0(k97Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (k97Var.f1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(yj4Var);
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i28 = 0; i28 < size3; i28++) {
                                    hashMap.remove(arrayList.get(i28));
                                }
                                el3Var4.A0.a(hashMap.size(), true);
                                t7 t7Var = el3Var4.F0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == yt7.Q4) {
                            if (this.f0 != null) {
                                while (true) {
                                    wl3[] wl3VarArr7 = this.f0;
                                    if (i7 >= wl3VarArr7.length) {
                                        break;
                                    }
                                    fm3 fm3Var = wl3VarArr7[i7].d.Q;
                                    if (fm3Var != null) {
                                        fm3Var.a.clear();
                                        fm3Var.b.clear();
                                        fm3Var.c.clear();
                                        fm3Var.d.clear();
                                        ul.r(fm3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = z15.h1;
                            return;
                        }
                        if (i == yt7.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            fp5 fp5Var = this.parentLayout;
                            if (fp5Var == null || fp5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == yt7.X5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                K2(true);
                                return;
                            }
                            return;
                        }
                        if (i == yt7.X4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                hb3 hb3Var = this.X3;
                                if (!booleanValue3) {
                                    if (hb3Var == null || hb3Var.getTag() == null) {
                                        return;
                                    }
                                    hb3 hb3Var2 = this.X3;
                                    hb3Var2.animate().setListener(null).cancel();
                                    hb3Var2.animate().setListener(new v5(this, hb3Var2, (byte) 19)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (hb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    hb3 hb3Var3 = new hb3(context);
                                    LinearLayout j = to9.j(context, 1);
                                    g99 g99Var = new g99(context);
                                    g99Var.f(R.raw.db_migration_placeholder, yt7.f2, yt7.f2, null);
                                    g99Var.getAnimatedDrawable().G(1);
                                    g99Var.d();
                                    j.addView(g99Var, n0f.r(yt7.f2, yt7.f2, 1));
                                    TextView textView = new TextView(context);
                                    gu2.q(24.0f, 1, 2131747453, textView, null);
                                    int i30 = svb.G6;
                                    qwb.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = er8.m(j, textView, n0f.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(ul.M(2.0f), 1.0f);
                                    gu2.q(14.0f, 1, 2131747452, m, null);
                                    qwb.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = er8.m(j, m, n0f.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    gu2.q(14.0f, 1, 2131747451, m2, null);
                                    qwb.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, n0f.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    hb3Var3.addView(j, n0f.e(-1, -2, 16));
                                    qwb.h(svb.d6, null, hb3Var3);
                                    hb3Var3.setOnTouchListener(new gb3());
                                    this.X3 = hb3Var3;
                                    hb3Var3.setAlpha(0.0f);
                                    ((ql3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == yt7.f5) {
                            M2();
                            return;
                        }
                        if (i == yt7.r5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == yt7.k5) {
                            B5(uic.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == yt7.y5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == yt7.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                wl3[] wl3VarArr8 = this.f0;
                                if (i8 >= wl3VarArr8.length) {
                                    return;
                                }
                                wl3 wl3Var5 = wl3VarArr8[i8];
                                if (wl3Var5 != null && (((i3 = wl3Var5.s) == 7 || i3 == 8) && (wg7Var = getMessagesController().N[wl3Var5.s - 7]) != null && intValue5 == wg7Var.a)) {
                                    wl3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != yt7.R1) {
                                if (i == yt7.A5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == yt7.c3) {
                                    C5();
                                    return;
                                }
                                if (i == yt7.g3) {
                                    q5();
                                    return;
                                }
                                if (i == yt7.l5) {
                                    q5();
                                    return;
                                }
                                if (i == yt7.B3 || i == yt7.D3) {
                                    q5();
                                    return;
                                } else if (i == yt7.T3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == yt7.U3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                wl3[] wl3VarArr9 = this.f0;
                                if (i31 >= wl3VarArr9.length) {
                                    return;
                                }
                                wl3 wl3Var6 = wl3VarArr9[i31];
                                if (wl3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < wl3Var6.a.getChildCount()) {
                                            View childAt2 = wl3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof sh3) {
                                                sh3 sh3Var = (sh3) childAt2;
                                                if (longValue4 == sh3Var.getDialogId()) {
                                                    sh3Var.z();
                                                    break;
                                                }
                                            }
                                            i32++;
                                        }
                                    }
                                }
                                i31++;
                            }
                        }
                    }
                }
                N4(z3);
                F5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                wl3[] wl3VarArr10 = this.f0;
                if (i33 >= wl3VarArr10.length) {
                    int i34 = qh7.w5;
                    G5(512, true);
                    return;
                }
                if (wl3VarArr10[i33].a() && ul.Q1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    fk7 fk7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = fk7Var.a;
                        if (longValue5 == j2 && longValue6 == fk7Var.b) {
                            fk7Var.a = 0L;
                            fk7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        fk7Var.a = longValue5;
                        fk7Var.b = longValue6;
                    }
                    this.f0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ay0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        if (!ul.Q1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.s(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            el3 el3Var = this.D0;
            if (el3Var != null) {
                el3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ay0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().N0 || !getMessagesController().p3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = qh7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        ul.f3(new vi3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.s(true);
        this.s3 = false;
        s5(true, true);
    }

    public final /* synthetic */ void f4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.w3 = floatValue;
        this.f0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        Z2();
        R2();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        zi3 zi3Var;
        aj3 aj3Var;
        int i3;
        c8 c8Var;
        nvb nvbVar;
        int intValue;
        Integer num;
        int i4;
        sy5 K = sy5.K(this, this.l0);
        int i5 = svb.A8;
        K.V(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (se2.N(this.b3)) {
                K.b(R.drawable.msg_customize, fg6.M0(2131751871, null), new vi3(this, b2), false);
                K.k();
            }
            K.h(new vi3(this, (byte) 11), fg6.M0(2131751870, null), this.b3.collapsed_in_dialogs);
            K.h(new vi3(this, (byte) 12), fg6.M0(2131751869, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-ul.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, fg6.M0(2131754128, null), new vi3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, fg6.M0(2131749023, null), new vi3(this, (byte) 14), false);
            K.c0();
            K.a0(-ul.M(64.0f));
            return;
        }
        nvb nvbVar2 = this.resourceProvider;
        if (nvbVar2 != null ? nvbVar2.b() : svb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743895;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743894;
        }
        K.b(i, fg6.M0(i2, null), new vi3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, fg6.M0(2131751738, null), new vi3(this, b4), false);
        K.b(R.drawable.msg_calls, fg6.M0(2131752570, null), new vi3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, fg6.M0(2131748017, null), new vi3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, fg6.M0(2131745574, null), new vi3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.x0.f) {
            K.b(R.drawable.ic_gram, fg6.M0(2131742787, null), new vi3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = yw6.d0(uic.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i6);
                    i6++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        zi3 zi3Var2 = new zi3(this, tL_attachMenuBot2, launchActivity2, b3);
                        aj3 aj3Var2 = new aj3(this, tL_attachMenuBot2, b3);
                        nvb nvbVar3 = K.d;
                        if (K.e != null) {
                            int i7 = svb.F8;
                            b = b4;
                            int i8 = svb.E8;
                            f = f2;
                            c8 c8Var2 = new c8(0, K.d, K.e, false, false);
                            c8Var2.setPadding(ul.M(18.0f), b3, ul.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = ksb.b(str);
                            }
                            Pattern pattern = yw6.U1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i9);
                                int i10 = i9 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i9 = i10;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                xnb f3 = sr3.f(tL_attachMenuBotIcon.icon, svb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : svb.w0(i7, nvbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                sr5 b5 = sr5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                nvbVar = nvbVar3;
                                zi3Var = zi3Var2;
                                c8Var = c8Var2;
                                aj3Var = aj3Var2;
                                c8Var.l(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                gf0 gf0Var = c8Var.h;
                                if (gf0Var != null) {
                                    gf0Var.setLayoutParams(n0f.e(24, 24, (fg6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                zi3Var = zi3Var2;
                                aj3Var = aj3Var2;
                                i3 = i7;
                                c8Var = c8Var2;
                                nvbVar = nvbVar3;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i8, i3);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : svb.w0(i3, nvbVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i8);
                                }
                                c8Var.setOnClickListener(new og3(K, zi3Var, (byte) 29));
                                c8Var.setOnLongClickListener(new v0(K, aj3Var, (byte) 2));
                                i4 = K.j0;
                                if (i4 <= 0) {
                                    c8Var.setMinimumWidth(ul.M(i4));
                                    K.r(c8Var, n0f.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, n0f.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = svb.w0(i8, nvbVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : svb.w0(i3, nvbVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : svb.w0(i3, nvbVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new og3(K, zi3Var, (byte) 29));
                            c8Var.setOnLongClickListener(new v0(K, aj3Var, (byte) 2));
                            i4 = K.j0;
                            if (i4 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            f2 = f;
                            b3 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    b = b4;
                    f = f2;
                    b4 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    f2 = f;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, fg6.M0(2131745168, null), new vi3(this, (byte) 10), false);
        }
        c8 c8Var3 = this.p0;
        if (c8Var3 != null) {
            qwb.X(c8Var3.b, svb.Pi, getResourceProvider());
            this.p0.setOnClickListener(new og3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !fma.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-ul.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
    }

    public final void g3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        s6 u = this.actionBar.u(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new je0(true));
            qwb.s(this.i1, svb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = svb.z8;
            qwb.R(imageView2, svb.f0(getThemedColor(i), 1, -1), null, qwb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new bj3(this, b));
            u.addView(this.i1, n0f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(ul.o());
        this.j1.setTextColor(getThemedColor(svb.y8));
        u.addView(this.j1, n0f.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new i12((byte) 5));
        this.m1 = u.g(100, R.drawable.msg_pin, ul.M(48.0f));
        this.n1 = u.g(yt7.o1, R.drawable.msg_mute, ul.M(48.0f));
        this.o1 = u.g(yt7.r1, R.drawable.msg_archive, ul.M(48.0f));
        this.l1 = u.h(yt7.m1, R.drawable.msg_delete, ul.M(48.0f), fg6.M0(2131751556, null));
        t7 h = u.h(0, R.drawable.ic_ab_other, ul.M(48.0f), fg6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), n0f.o(5, -1));
        this.s1 = h.e(yt7.p1, R.drawable.msg_archive, fg6.M0(2131754157, null));
        this.p1 = h.e(yt7.s1, R.drawable.msg_pin, fg6.M0(2131751411, null));
        this.q1 = h.e(yt7.t1, R.drawable.msg_addfolder, fg6.M0(2131750770, null));
        this.r1 = h.e(yt7.u1, R.drawable.msg_removefolder, fg6.M0(2131750668, null));
        this.u1 = h.e(101, R.drawable.msg_markread, fg6.M0(2131748425, null));
        this.t1 = h.e(yt7.n1, R.drawable.msg_clear, fg6.M0(2131752047, null));
        this.v1 = h.e(yt7.q1, R.drawable.msg_block, fg6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new fj3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        ul.h3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131749066, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = ul.U2(fg6.M0(2131749067, null));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder.j(fg6.M0(2131749297, null), new cj3(this, (byte) 5));
                    showDialog(wdVar, new xi3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ap5 getBackButtonState() {
        return (F3() || this.H3.f) ? ap5.a : ap5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? yt7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new yi3(this, (byte) 1));
        this.g4.setInterpolator(n63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0246 A[SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList getThemeDescriptions() {
        int i;
        View view;
        View view2;
        ArrayList arrayList = new ArrayList();
        t7 t7Var = this.n0;
        if (t7Var != null) {
            arrayList.add(new swb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.t8));
        }
        int i2 = this.Y2;
        el3 el3Var = this.D0;
        if (i2 == 0) {
            if (el3Var != null) {
                arrayList.add(new swb(el3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
            }
            arrayList.add(new swb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{svb.s1}, (rwb) null, !this.X ? svb.A8 : svb.Vl));
            arrayList.add(new swb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C8));
            arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D8));
        } else {
            if (el3Var != null) {
                arrayList.add(new swb(el3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
            }
            arrayList.add(new swb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{svb.s1}, (rwb) null, !this.X ? svb.P8 : svb.Vl));
            arrayList.add(new swb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q8));
            arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.R8));
        }
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = svb.y8;
        arrayList.add(new swb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new swb(this.A0, 0, new Class[]{nj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rwb) null, svb.K8));
                arrayList.add(new swb(this.A0.getTabsContainer(), 262148, new Class[]{lj4.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.I8));
                arrayList.add(new swb(this.A0.getTabsContainer(), 262148, new Class[]{lj4.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.J8));
                arrayList.add(new swb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L8));
            } else {
                arrayList.add(new swb(this.A0, 0, new Class[]{nj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rwb) null, svb.vi));
                arrayList.add(new swb(this.A0.getTabsContainer(), 262148, new Class[]{lj4.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ui));
                arrayList.add(new swb(this.A0.getTabsContainer(), 262148, new Class[]{lj4.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ti));
            }
        }
        byte b = 6;
        arrayList.addAll(r7f.a(new x10(this, b), svb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                el3 el3Var2 = this.D0;
                if (el3Var2 != null) {
                    view = el3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new swb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i6));
                        arrayList.add(new swb(view2, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
                        int i5 = w95.h;
                        arrayList.add(new swb(view2, 4, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                wl3[] wl3VarArr = this.f0;
                if (wl3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < wl3VarArr.length ? wl3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.f0 != null) {
            int i6 = 0;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i6 >= wl3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    tl3 tl3Var = wl3VarArr2[i6].a;
                    int i7 = svb.d6;
                    arrayList.add(new swb(tl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
                    i = i7;
                } else {
                    tl3 tl3Var2 = wl3VarArr2[i6].a;
                    int i8 = svb.d6;
                    arrayList.add(new swb(tl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i8));
                    i = i8;
                }
                boolean z = fma.a;
                int i9 = svb.q6;
                arrayList.add(new swb(this.f0[i6].a, 0, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i9));
                arrayList.add(new swb(this.f0[i6].a, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i9));
                arrayList.add(new swb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new swb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new swb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.uj));
            i10++;
        }
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.o5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.q7));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.p5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.q5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.r5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.J5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.t5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.u5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.v5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.w5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.x5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.z5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.I5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.A5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.B5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.K5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.M5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.N5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.O5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.P5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.R5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.S5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.U5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.V5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.xj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.yj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Cj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Dj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ej));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Fj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Gj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Hj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ij));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Jj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Kj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Lj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ih));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Jh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Kh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Lh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Oh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ph));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Qh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Sh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Th));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Uh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Xh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Yh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wh));
        zk4 zk4Var = this.c0;
        if (zk4Var != null) {
            arrayList.addAll(zk4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        vs3 vs3Var = this.i0;
        if (vs3Var != null) {
            vs3Var.updateColors();
            this.i0.invalidate();
        }
        el3 el3Var3 = this.D0;
        if (el3Var3 != null) {
            d4a d4aVar = el3Var3.c0;
            SparseArray sparseArray = el3Var3.h;
            j3a j3aVar = el3Var3.b0;
            for (int i11 = 0; i11 < j3aVar.getChildCount(); i11++) {
                View childAt = j3aVar.getChildAt(i11);
                if ((childAt instanceof c29) || (childAt instanceof sh3) || (childAt instanceof gj5)) {
                    arrayList.add(new swb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
                }
            }
            for (int i12 = 0; i12 < el3Var3.getChildCount(); i12++) {
                if (el3Var3.getChildAt(i12) instanceof gk4) {
                    arrayList.addAll(((gk4) el3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof gk4) {
                    arrayList.addAll(((gk4) view3).getThemeDescriptions());
                }
            }
            gk4 gk4Var = el3Var3.P0;
            if (gk4Var != null) {
                arrayList.addAll(gk4Var.getThemeDescriptions());
            }
            arrayList.add(new swb(d4aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
            arrayList.add(new swb(d4aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
            arrayList.addAll(r7f.a(new x10(el3Var3, (byte) 17), svb.y8));
        }
        wm3 wm3Var = this.O1;
        byte b2 = 18;
        if (wm3Var != null) {
            arrayList.addAll(r7f.a(new x10(new hf3(wm3Var, (byte) 4), b2), svb.d6, svb.G6, svb.y6));
        }
        tgc tgcVar = this.P1;
        if (tgcVar != null) {
            arrayList.addAll(r7f.a(new x10(new hf3(tgcVar, (byte) 5), b2), svb.d6, svb.G6, svb.y6, svb.I6, svb.q7));
        }
        n9 n9Var = this.N1;
        if (n9Var != null) {
            arrayList.addAll(r7f.a(new x10(new hf3(n9Var, b), b2), svb.d6, svb.G6, svb.y6, svb.I6, svb.q7));
        }
        return arrayList;
    }

    public final void h3() {
        el3 el3Var = this.D0;
        if ((el3Var != null && el3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        el3 el3Var2 = new el3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new bu9((Object) this, (byte) 24));
        this.D0 = el3Var2;
        this.glassEngine.c(el3Var2);
        ((ql3) this.fragmentView).addView(this.D0, this.C0);
        el3 el3Var3 = this.D0;
        el3Var3.e0.V = new gl3(this);
        el3Var3.l0.setOnItemClickListener(new cj3(this, b3));
        this.D0.q0.setOnItemClickListener(new cj3(this, b));
        this.D0.x0.setOnItemClickListener(new dj3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new cj3(this, b2));
        this.D0.b0.setOnItemClickListener(new cj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new zj3(this));
        this.D0.setFilteredSearchViewDelegate(new cj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void h4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[EDGE_INSN: B:63:0x01b5->B:64:0x01b5 BREAK  A[LOOP:3: B:55:0x01a4->B:61:0x01b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h5(long j, View view) {
        ArrayList n3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        wl3[] wl3VarArr;
        float max;
        ll3 ll3Var;
        je0 je0Var;
        z2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                g3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof w67)) {
                    this.actionBar.setBackButtonDrawable(new je0(false));
                }
            } else {
                g3(null);
            }
            ul.v1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(svb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.D(null))) {
                n3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                wg7 r3 = r3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && r3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (ai3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
                        }
                        if (r3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.f0 != null) {
                        int i5 = 0;
                        while (true) {
                            wl3[] wl3VarArr2 = this.f0;
                            if (i5 >= wl3VarArr2.length) {
                                break;
                            }
                            wl3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = qh7.w5;
                    G5(131072, true);
                }
                if (!this.s3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.k1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(a.getCurrentActionBarHeight() / 2);
                        ul.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.x3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
                i2 = 0;
                while (true) {
                    wl3VarArr = this.f0;
                    if (i2 < wl3VarArr.length) {
                        break;
                    }
                    wl3 wl3Var = wl3VarArr[i2];
                    if (wl3Var != null) {
                        wl3Var.a.N0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, ul.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new kj3(this, max, (byte) 0));
                this.x3.addListener(new yk3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(n63.f);
                this.x3.setDuration(200L);
                this.x3.start();
                ll3Var = this.A0;
                if (ll3Var != null) {
                    ll3Var.c(svb.vi, svb.ui, svb.ti, svb.wi, svb.w8);
                }
                je0Var = this.g1;
                if (je0Var != null) {
                    je0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = n3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!H3(dialog2)) {
                        if (!getMessagesController().G2(dialog2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.s3) {
            }
            valueAnimator = this.x3;
            if (valueAnimator != null) {
            }
            this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
            i2 = 0;
            while (true) {
                wl3VarArr = this.f0;
                if (i2 < wl3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, ul.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new kj3(this, max, (byte) 0));
            this.x3.addListener(new yk3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(n63.f);
            this.x3.setDuration(200L);
            this.x3.start();
            ll3Var = this.A0;
            if (ll3Var != null) {
            }
            je0Var = this.g1;
            if (je0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            z3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z);
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new zk3(this, parentActivity);
            FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            ql3 ql3Var = (ql3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            ql3Var.addView(undoView, i2, d);
        }
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        ul.C3(i, view, null);
        by0.E.a();
        String r = j >= 0 ? ijc.r(qh7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? h41.b0(this).Q(R.raw.star_premium_2, 36, ul.U2(fg6.a0(null, null, 2131743357, r))) : h41.b0(this).K(R.raw.star_premium_2, ul.U2(fg6.a0(null, null, 2131743357, r)), fg6.M0(2131743356, null), new gj3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        pk3 pk3Var;
        return (this.l2 || (pk3Var = this.H3) == null || pk3Var.getFragment() == null) ? qo2.h(getThemedColor(svb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vn6
    public final q35 j() {
        return this.s4;
    }

    public final void j3(final long j, final long j2, boolean z, final l7c l7cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (ai3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!se2.N(M03) || !se2.w(1, M03)) {
                        UndoView v32 = v3();
                        if (v32 != null) {
                            v32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                wd wdVar = new wd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new uj3(this, wdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    wdVar.t(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.h2 == null || this.i2 == null) && this.j2 == null)) {
                byte b = 0;
                if (i != 15) {
                    if (this.E2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(fk7.a(j, j2));
                    if (this.E2.s(this, arrayList, null, false, this.L2, this.M2, this.N2, l7cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable pg2Var = new pg2((Object) this, j, (Object) new q40((Object) this, j, j2, (Object) l7cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), pg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = fg6.a0(null, null, 2131754059, ijc.k(X12, true), ijc.k(X13, true));
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.S = a0;
                wdVar2.U = TextUtils.concat(ul.U2(fg6.a0(null, null, 2131754060, ijc.k(X12, true), ijc.k(X13, true))));
                alertDialog$Builder.j(fg6.a0("Send", null, 2131745313, new Object[0]), new yv2(pg2Var, (byte) 22));
                alertDialog$Builder.g(fg6.a0("Cancel", null, 2131752563, new Object[0]), new dma(b));
                showDialog(wdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (ai3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = fg6.M0(2131745269, null);
                    b0 = fg6.b0(this.h2, ijc.r(X14));
                    M02 = fg6.M0(2131745313, null);
                } else if (!ai3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().j4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = fg6.M0(2131754359, null);
                        b0 = fg6.b0(this.j2, str);
                        M02 = fg6.M0(2131754479, null);
                    } else {
                        M0 = fg6.M0(2131745269, null);
                        b0 = fg6.b0(this.i2, str);
                        M02 = fg6.M0(2131745313, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = fg6.M0(2131745269, null);
                    b0 = fg6.b0(this.i2, fg6.M0(2131745574, null));
                    M02 = fg6.M0(2131745313, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = fg6.M0(2131745269, null);
                    b0 = fg6.b0(this.h2, ijc.r(X15));
                    M02 = fg6.M0(2131745313, null);
                }
                wd wdVar3 = alertDialog$Builder2.a;
                wdVar3.S = M0;
                wdVar3.U = ul.U2(b0);
                alertDialog$Builder2.j(M02, new td() { // from class: vj3
                    @Override // td
                    public final void r(wd wdVar4, int i2) {
                        xl3.this.j3(j, j2, false, l7cVar);
                    }
                });
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                if (showDialog(wdVar3) == null) {
                    wdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void j4() {
        qh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i >= wl3VarArr.length) {
                return;
            }
            if (z) {
                wl3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(Canvas canvas, int i) {
        fp5 fp5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, s3());
        float f = 1.0f;
        float f2 = 1.0f - this.z1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (fp5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) fp5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void k4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        el3 el3Var;
        boolean z6;
        sqc sqcVar;
        TLRPC.Chat chat;
        pk3 pk3Var;
        el3 el3Var2;
        el3 el3Var3;
        float f;
        mk3 mk3Var;
        el3 el3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            h3();
        } else {
            A5(false);
        }
        int i = this.T0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y1 = null;
        }
        this.s3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.v3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.n2 || (size <= 10 && !this.L)) {
                    z5 = true;
                    el3Var = this.D0;
                    if (el3Var != null) {
                        el3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    sqcVar = this.b0;
                    if (sqcVar != null && el3Var != null && !z5 && this.a3 == 0) {
                        sqc k = el3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, n0f.e(-1, -1, yt7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        ul.D2(sqcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        b3(false);
                        this.D0.setKeyboardHeight(((ql3) this.fragmentView).getKeyboardHeight());
                        el3 el3Var5 = this.D0;
                        el3Var5.D0.clear();
                        el3Var5.L();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        xk4 xk4Var = new xk4(R.drawable.search_users_filled, 4, ai3.t(chat));
                        xk4Var.f = this.b3;
                        A2(xk4Var);
                    } else if (this.Y2 != 0 && ((pk3Var = this.H3) == null || !pk3Var.c())) {
                        A2(new xk4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            el3Var = this.D0;
            if (el3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            sqcVar = this.b0;
            if (sqcVar != null) {
            }
            if (this.a0 != null) {
                ul.D2(sqcVar);
                this.b0 = null;
            }
            if (this.D0 != null) {
            }
            chat = this.b3;
            if (chat == null) {
            }
        } else {
            s5(false, z7);
        }
        if (z7 && (el3Var4 = this.D0) != null && el3Var4.e0.M()) {
            ul.i3(getParentActivity(), this.classGuid);
        } else {
            ul.X2(getParentActivity(), this.classGuid);
        }
        if (!z && (mk3Var = this.F0) != null && this.H0) {
            mk3Var.setVisibility(0);
        }
        Object[] objArr = fma.o() == 0 || !wc6.e(32768);
        if (z7) {
            if (z) {
                el3 el3Var6 = this.D0;
                if (el3Var6 != null) {
                    el3Var6.setVisibility(0);
                    el3 el3Var7 = this.D0;
                    el3Var7.setPosition(0);
                    if (el3Var7.e0.b() > 0) {
                        el3Var7.f0.g1(0, 0);
                    }
                    l96 l96Var = el3Var7.k0;
                    if (l96Var != null) {
                        l96Var.g1(0, 0);
                    }
                    l96 l96Var2 = el3Var7.p0;
                    if (l96Var2 != null) {
                        l96Var2.g1(0, 0);
                    }
                    l96 l96Var3 = el3Var7.w0;
                    if (l96Var3 != null) {
                        l96Var3.g1(0, 0);
                    }
                    el3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                sqc sqcVar2 = this.b0;
                if (sqcVar2 != null) {
                    sqcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            el3 el3Var8 = this.D0;
            if (el3Var8 != null) {
                qwb.h(svb.d6, getResourceProvider(), el3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            wl3 wl3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(wl3Var, (Property<wl3, Float>) property, z ? 0.0f : 1.0f));
            wl3[] wl3VarArr = this.f0;
            if (objArr == true) {
                wl3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(wl3VarArr[0], (Property<wl3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<wl3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            pk3 pk3Var2 = this.H3;
            if (pk3Var2 != null) {
                pk3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<pk3, Float>) property, z ? 0.0f : 1.0f));
            }
            el3 el3Var9 = this.D0;
            if (el3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(el3Var9, (Property<el3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = ul.M(81.0f) + this.O + ul.M(48.0f);
                    el3 el3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(el3Var10, this.J3, f, M));
                }
                el3 el3Var11 = this.D0;
                if (objArr == true) {
                    el3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(el3Var11, (Property<el3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<el3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new yi3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(n63.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new vk3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            wl3[] wl3VarArr2 = this.f0;
            if (z) {
                wl3VarArr2[0].a.h1();
            } else {
                tl3 tl3Var = wl3VarArr2[0].a;
                if (tl3Var.h1) {
                    tl3Var.h1 = false;
                    tl3Var.P0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            wl3[] wl3VarArr3 = this.f0;
            if (objArr == true) {
                wl3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                wl3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            el3 el3Var12 = this.D0;
            if (el3Var12 != null) {
                el3Var12.setAlpha(z ? 1.0f : 0.0f);
                el3 el3Var13 = this.D0;
                if (objArr == true) {
                    el3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    el3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            kl3 kl3Var = this.Y;
            if (kl3Var != null) {
                kl3Var.setTranslationY(t3() + (z ? -ul.M(36.0f) : 0));
            }
            if (this.F0 != null) {
                if (!this.H0 || isInPreviewMode() || z) {
                    this.F0.setVisibility(8);
                } else {
                    this.F0.setVisibility(0);
                }
            }
            X4(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (el3Var3 = this.D0) != null) {
            el3Var3.setPosition(el3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (el3Var2 = this.D0) != null) {
            el3Var2.setPosition((el3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        a3();
        q5();
    }

    public final void l3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i >= wl3VarArr.length) {
                return;
            }
            int childCount = wl3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof sh3) {
                        sh3 sh3Var = (sh3) childAt;
                        if (sh3Var.getDialogId() == j) {
                            sh3Var.d0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        qh7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || fma.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            h8a[] h8aVarArr = new h8a[1];
            TLRPC.User f = uic.h(uic.t0).f();
            tta titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = ul.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - ul.M(16.0f);
                i = ul.M(4.0f) + (rect.centerX() - ul.M(16.0f));
                rn rnVar = this.G3;
                if (rnVar != null) {
                    rnVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            qk3 qk3Var = new qk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), h8aVarArr);
            if (f != null && ai3.g(f.emoji_status) > 0) {
                qk3Var.setExpireDateHint(ai3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                qk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                qk3Var.setSelected(drawable2 instanceof jm ? Long.valueOf(((jm) drawable2).h()) : null);
            }
            qk3Var.setSaveState(1);
            qk3Var.y(this.F3, titleTextView);
            rk3 rk3Var = new rk3(this, qk3Var);
            this.N0 = rk3Var;
            h8aVarArr[0] = rk3Var;
            rk3Var.showAsDropDown(this.actionBar, ul.M(16.0f), i2, 48);
            h8aVarArr[0].a();
        }
    }

    public final /* synthetic */ void m4() {
        qh7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.H.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, xl3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = se2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = fg6.a0(null, null, 2131754059, chat.title, ijc.k(X1, true));
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = a02;
        SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, 2131754060, chat.title, ijc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = fg6.a0(null, null, 2131754062, ijc.k(X1, true), chat.title);
        } else {
            String k = ijc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = zi9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                ez6.q(1, V ? fg6.M0(2131751282, null) : fg6.M0(2131751281, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                ez6.q(1, fg6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                ez6.q(1, fg6.M0(2131751277, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                ez6.q(1, fg6.M0(V ? 2131751279 : 2131751274, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                ez6.q(1, fg6.M0(2131751286, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                ez6.q(1, fg6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                ez6.q(1, fg6.M0(2131751271, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                ez6.q(1, fg6.M0(2131751289, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                ez6.q(1, fg6.M0(2131751261, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                ez6.q(1, fg6.M0(2131744500, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                ez6.q(1, fg6.M0(2131748436, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((aj9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((aj9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = fg6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", ul.U2(a0));
        wdVar.U = TextUtils.concat(U2, charSequence);
        alertDialog$Builder.j(fg6.a0("Send", null, 2131745313, new Object[0]), new he(runnable, (byte) 7));
        alertDialog$Builder.g(fg6.a0("Cancel", null, 2131752563, new Object[0]), new he(runnable2, (byte) 8));
        showDialog(wdVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList n3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.T1) != null) {
            return arrayList;
        }
        qh7 s1 = qh7.s1(k5.a(i).a);
        qm6 qm6Var = s1.T;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? s1.s4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new sl3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new sl3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && se2.U(i, -dialog.id)) || (this.x2 && (se2.m0(i, -dialog.id) || !se2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new sl3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return s1.E;
        }
        if (i2 == 4 || i2 == 12) {
            return arrayList2;
        }
        if (i2 == 5) {
            return arrayList3;
        }
        if (i2 == 6 || i2 == 11) {
            return arrayList6;
        }
        if (i2 == 7 || i2 == 8) {
            wg7 wg7Var = s1.N[i2 != 7 ? 1 : 0];
            return wg7Var == null ? s1.W0(i3) : this.T0 == 3 ? wg7Var.l : wg7Var.k;
        }
        if (i2 == 9) {
            return s1.L;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User X1 = s1.X1(Long.valueOf(this.I));
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = s1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (A4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !qm6Var.d(user.id) && A4(user)) {
                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_dialog.peer = tL_peerUser;
                        long j2 = user.id;
                        tL_peerUser.user_id = j2;
                        tL_dialog.id = j2;
                        arrayList9.add(tL_dialog);
                    }
                }
            } else {
                boolean z3 = requestPeerType instanceof TLRPC.TL_requestPeerTypeChat;
                if (z3 || (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
                    ConcurrentHashMap concurrentHashMap2 = s1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (z4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !qm6Var.d(-chat.id) && z4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (se2.T(chat)) {
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_dialog2.peer = tL_peerChannel;
                                j = chat.id;
                                tL_peerChannel.channel_id = j;
                            } else {
                                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                                tL_dialog2.peer = tL_peerChat;
                                j = chat.id;
                                tL_peerChat.chat_id = j;
                            }
                            tL_dialog2.id = -j;
                            arrayList9.add(tL_dialog2);
                        }
                    }
                }
            }
            return arrayList9;
        }
        ArrayList arrayList10 = this.Z3;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.Z3 = new ArrayList();
        r9 = i2 == 16;
        if (this.B2 || this.C2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj3;
                TLRPC.User X12 = s1.X1(Long.valueOf(dialog4.id));
                if (X12 != null && !ijc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (ijc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (ijc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!ijc.C(X12.id) && !qh7.K2(X12)) {
                        this.Z3.add(dialog4);
                    }
                }
            }
        }
        if (this.x2 || (((z2 = this.z2) && this.y2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj4;
                TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog5.id));
                if (M0 != null && !se2.V(M0)) {
                    if (r9) {
                        if (se2.n0(M0)) {
                            this.Z3.add(dialog5);
                        }
                    } else if (s1.x(dialog5)) {
                        this.Z3.add(dialog5);
                    }
                }
            }
        } else if (z2 || this.y2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                TLRPC.Dialog dialog6 = (TLRPC.Dialog) obj5;
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-dialog6.id));
                if (M02 != null && !se2.V(M02)) {
                    if (r9) {
                        if (se2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!se2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && se2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    }
                }
            }
        }
        if (this.A2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                TLRPC.Dialog dialog7 = (TLRPC.Dialog) obj6;
                TLRPC.Chat M03 = s1.M0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (M03 instanceof TLRPC.TL_channel) {
                        this.Z3.add(dialog7);
                    }
                } else if (s1.x(dialog7)) {
                    this.Z3.add(dialog7);
                }
            }
        }
        qh7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.v4);
        }
        return this.Z3;
    }

    public final void n4(rk0 rk0Var) {
        ArrayList arrayList = rk0Var.c;
        if (arrayList.size() != 1) {
            z05.a1(false, rk0Var);
            return;
        }
        w15 w15Var = new w15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        w15Var.V0(true);
        showDialog(w15Var);
    }

    public final void n5(boolean z) {
        wl3[] wl3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            wl3VarArr = this.f0;
            if (i2 >= wl3VarArr.length) {
                break;
            }
            wl3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || wl3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = wl3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        wg7 wg7Var = (wg7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = wg7Var.d();
        wl3[] wl3VarArr2 = this.f0;
        if (d) {
            wl3 wl3Var = wl3VarArr2[c];
            wl3Var.s = this.T0;
            tl3 tl3Var = wl3Var.a;
            int i4 = tl3.D3;
            tl3Var.K1();
        } else {
            if (wl3VarArr2[c ^ 1].s == 7) {
                wl3VarArr2[c].s = 8;
            } else {
                wl3VarArr2[c].s = 7;
            }
            wl3VarArr2[c].a.setScrollEnabled(true);
            qh7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            wg7[] wg7VarArr = messagesController.N;
            wg7 wg7Var2 = wg7VarArr[c2];
            if (wg7Var2 != wg7Var) {
                wg7VarArr[c2] = wg7Var;
                int i5 = c2 ^ 1;
                if (wg7VarArr[i5] == wg7Var) {
                    wg7VarArr[i5] = null;
                }
                if (wg7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (wg7Var2 != null) {
                    wg7Var2.k.clear();
                    wg7Var2.l.clear();
                }
            }
        }
        wl3[] wl3VarArr3 = this.f0;
        if (wl3VarArr3.length > 1) {
            wl3VarArr3[1].F = wg7Var.p;
        }
        wl3 wl3Var2 = wl3VarArr3[c];
        ck3 ck3Var = wl3Var2.d;
        ck3Var.h = wl3Var2.s;
        ck3Var.f();
        wl3 wl3Var3 = this.f0[c];
        yj3 yj3Var = wl3Var3.c;
        if (wl3Var3.s == 0 && x3() && this.f0[c].w == 2) {
            i = 1;
        }
        yj3Var.g1(i, (int) this.O);
        L2(this.f0[c]);
    }

    public final float o3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - s3()) * this.r.e;
    }

    public final void o4() {
        tk0 a = tk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        rk0 rk0Var = a.c;
        if (rk0Var != null && !set.contains(rk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = qh7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            yt7.f(i).k(yt7.l5, new Object[0]);
        }
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        z31 G = h41.b0(this).G(R.raw.gift, 4, fg6.M0(2131753316, null));
        G.j = 5000;
        G.j();
    }

    public final void o5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        g3a g3aVar = this.a0;
        float measuredHeight = (g3aVar == null || g3aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? ul.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + xg4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        kl3 kl3Var = this.Y;
        float M2 = ul.M(4.0f) * ((kl3Var == null || kl3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            ll3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + ul.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        am3 am3Var = this.L1;
        if (am3Var != null) {
            am3Var.setTranslationY(ul.T1(f3 - M2, (-ul.M(3.0f)) - (this.b0 == null ? ul.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        zl3 zl3Var = this.M1;
        if (zl3Var != null) {
            zl3Var.setTranslationY(f10 - M2);
            float W1 = ul.W1(Math.min(f6, f4), ul.M(7.0f), ul.M(50.0f));
            zl3 zl3Var2 = this.M1;
            float min = Math.min(ul.M(40.0f), (f7 + f5) - W1);
            Matrix matrix = zl3Var2.b;
            if (zl3Var2.e != W1 || zl3Var2.f != min) {
                zl3Var2.e = W1;
                zl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, W1);
                LinearGradient linearGradient = zl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                zl3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f4, f6));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.H3.c() || !this.H3.getFragment().onBackPressed(z)) {
            sy5 sy5Var = this.M0;
            if (sy5Var == null) {
                ll3 ll3Var = this.A0;
                if (ll3Var == null || !ll3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            ll3 ll3Var2 = this.A0;
                            if (ll3Var2 != null && ll3Var2.getVisibility() == 0 && !this.j3) {
                                ll3 ll3Var3 = this.A0;
                                if (!ll3Var3.Q && !this.o3) {
                                    ArrayList arrayList = ll3Var3.h;
                                    if (!arrayList.isEmpty() && ll3Var3.M != ((jj4) arrayList.get(0)).a) {
                                        if (z) {
                                            ll3 ll3Var4 = this.A0;
                                            ArrayList arrayList2 = ll3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                ll3Var4.i((jj4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            fk3 fk3Var = this.D1;
                            if (fk3Var == null || !fk3Var.T0()) {
                                mk3 mk3Var = this.F0;
                                if (mk3Var.P != 0 || mk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                mk3Var.h.C0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        el3 el3Var = this.D0;
                        if (el3Var != null && el3Var.getVisibility() == 0) {
                            this.D0.R(false);
                        }
                        z3(true);
                        return false;
                    }
                } else if (z) {
                    ll3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                sy5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            el3 el3Var2 = this.D0;
            if (el3Var2 != null) {
                el3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        vb vbVar;
        ll3 ll3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (ll3Var = this.A0) != null && ll3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.O);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.f0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        W2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        uk5 uk5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = qh7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                qh7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (uk5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            uk5Var.w();
        }
        ul.f3(new gj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        wd wdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (wdVar = this.V1) != null && dialog == wdVar && getParentActivity() != null) {
            B2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.n2 = bundle.getBoolean("onlySelect", false);
            this.o2 = this.arguments.getBoolean("canSelectTopics", false);
            this.s2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.T0 = this.arguments.getInt("dialogsType", 0);
            this.P0 = this.arguments.getBoolean("quote", false);
            this.O0 = this.arguments.getBoolean("reply_to", false);
            this.Q0 = this.arguments.getLong("reply_to_author", 0L);
            this.R0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.S0 = this.arguments.getLong("forward_into_channel", 0L);
            this.h2 = this.arguments.getString("selectAlertString");
            this.i2 = this.arguments.getString("selectAlertStringGroup");
            this.j2 = this.arguments.getString("addToGroupAlertString");
            this.t2 = this.arguments.getBoolean("allowSwitchAccount");
            this.u2 = this.arguments.getBoolean("checkCanWrite", true);
            this.v2 = this.arguments.getBoolean("afterSignup", false);
            this.Y2 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.a3 = j;
            if (j != 0) {
                this.b3 = getMessagesController().M0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().N0(this.a3);
            }
            this.k2 = this.arguments.getBoolean("resetDelegate", true);
            this.U0 = this.arguments.getInt("messagesCount", 0);
            this.V0 = this.arguments.getInt("hasPoll", 0);
            this.W0 = this.arguments.getBoolean("hasInvoice", false);
            this.w2 = this.arguments.getBoolean("showSetPasswordConfirm", this.w2);
            this.arguments.getInt("otherwiseRelogin");
            this.x2 = this.arguments.getBoolean("allowGroups", true);
            this.y2 = this.arguments.getBoolean("allowMegagroups", true);
            this.z2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.A2 = this.arguments.getBoolean("allowChannels", true);
            this.B2 = this.arguments.getBoolean("allowUsers", true);
            this.C2 = this.arguments.getBoolean("allowBots", true);
            this.D2 = this.arguments.getBoolean("closeFragment", true);
            this.G = this.arguments.getBoolean("allowGlobalSearch", true);
            this.X = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.H = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.I = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.T0 == 0) {
            this.W1 = qh7.f1().getBoolean("askAboutContacts", true);
            fma.t();
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new zfa(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(yt7.n4);
            if (!this.n2) {
                this.L3.e(yt7.N4);
                this.L3.e(yt7.F4);
                this.L3.b(yt7.S2);
                this.L3.b(yt7.f2);
            }
            zfa zfaVar = this.L3;
            zfaVar.b(yt7.r);
            zfaVar.b(yt7.P2);
            zfaVar.b(yt7.Q2);
            zfaVar.b(yt7.R2);
            zfaVar.b(2);
            zfaVar.b(yt7.a0);
            zfaVar.b(yt7.N);
            zfaVar.b(yt7.J2);
            zfaVar.b(yt7.j0);
            zfaVar.b(yt7.h0);
            zfaVar.b(yt7.I);
            zfaVar.b(yt7.J);
            zfaVar.b(yt7.L);
            zfaVar.b(yt7.R0);
            zfaVar.b(yt7.u0);
            zfaVar.b(yt7.v5);
            zfaVar.b(yt7.U0);
            zfaVar.b(yt7.V1);
            zfaVar.b(yt7.g5);
            zfaVar.b(yt7.L2);
            zfaVar.b(yt7.f0);
            zfaVar.b(yt7.u1);
            zfaVar.b(yt7.d5);
            zfaVar.b(yt7.e5);
            zfaVar.b(yt7.M);
            zfaVar.b(yt7.r5);
            zfaVar.b(yt7.k5);
            this.L3.e(yt7.p0);
        }
        zfa zfaVar2 = this.L3;
        zfaVar2.b(yt7.v);
        zfaVar2.b(yt7.X4);
        zfaVar2.b(yt7.f5);
        zfaVar2.b(yt7.V);
        zfaVar2.b(yt7.Q4);
        zfaVar2.b(yt7.y5);
        zfaVar2.b(yt7.A5);
        zfaVar2.b(yt7.c3);
        zfaVar2.b(yt7.g3);
        zfaVar2.b(yt7.l5);
        zfaVar2.b(yt7.B3);
        zfaVar2.b(yt7.D3);
        zfaVar2.b(yt7.X5);
        zfaVar2.b(yt7.Y5);
        zfaVar2.b(yt7.T3);
        zfaVar2.b(yt7.U3);
        if (this.T0 == 0) {
            this.L3.b(yt7.E5);
            this.L3.b(yt7.R1);
        }
        x4(getAccountInstance());
        vdb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new zcb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            hb3 hb3Var = this.X3;
            if (hb3Var.getParent() != null) {
                ((ViewGroup) hb3Var.getParent()).removeView(hb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            vdb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            p0a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        tk0 a = tk0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = j21.a;
                z = j3 > 43200000;
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                z = (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) ? false : true;
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new nf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? ul.M(72.0f) : 0;
        this.p4 = this.X ? ul.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        ul.r(this.T3);
        ul.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        zfa zfaVar = this.L3;
        if (zfaVar != null) {
            zfaVar.a();
            this.L3 = null;
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.f1();
        }
        zla zlaVar = this.I2;
        if (zlaVar != null) {
            zlaVar.j();
        }
        aj3 aj3Var = this.J2;
        if (aj3Var != null) {
            ul.r(aj3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = z15.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            fk3 fk3Var = this.D1;
            int i = 0;
            if (fk3Var == null || !fk3Var.T0()) {
                while (true) {
                    wl3[] wl3VarArr = this.f0;
                    if (i >= wl3VarArr.length) {
                        break;
                    }
                    wl3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    z31 z31Var = this.q3;
                    if (z31Var != null) {
                        z31Var.l();
                    }
                }
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                z31 z31Var2 = this.q3;
                if (z31Var2 != null) {
                    z31Var2.l();
                }
            }
            el3 el3Var2 = this.D0;
            if (el3Var2 != null) {
                el3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ul.r(this.Q3);
        this.P3.A();
        z31 z31Var = this.T;
        if (z31Var != null) {
            z31Var.b();
            this.T = null;
        }
        pk3 pk3Var = this.H3;
        if (pk3Var != null) {
            pk3Var.r = true;
            wk3 wk3Var = pk3Var.a;
            if (wk3Var != null) {
                wk3Var.onPause();
            }
        }
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.h1();
        }
        int i = 0;
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.f0 == null) {
            return;
        }
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i >= wl3VarArr.length) {
                return;
            }
            wl3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dc0 dc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (dc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                dc0Var.y0();
                return;
            }
            return;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (iArr.length > i3) {
                String str = strArr[i3];
                str.getClass();
                switch (str) {
                    case "android.permission.POST_NOTIFICATIONS":
                        if (iArr[i3] == 0) {
                            xv7.n(this.currentAccount).Y();
                            break;
                        } else {
                            hv7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            rr5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            ul.e3(new gj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = qh7.f1().edit();
                            this.W1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.B0) {
            this.B0 = false;
            e5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        xl3 xl3Var;
        wl3 wl3Var;
        ck3 ck3Var;
        j4a j4aVar;
        vb vbVar;
        super.onResume();
        w4();
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            ArrayList arrayList = mk3Var.y;
            vdb vdbVar = mk3Var.s;
            vdbVar.k(vdbVar.g);
            vdbVar.k(vdbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = vdbVar.x(((qi3) arrayList.get(i)).c);
                if (x != null) {
                    vdbVar.Z(x);
                }
            }
        }
        pk3 pk3Var = this.H3;
        if (pk3Var != null) {
            pk3Var.r = false;
            wk3 wk3Var = pk3Var.a;
            if (wk3Var != null) {
                wk3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i2 >= wl3VarArr.length) {
                    break;
                }
                wl3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    wl3[] wl3VarArr2 = this.f0;
                    if (i3 >= wl3VarArr2.length) {
                        break;
                    }
                    wl3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        el3 el3Var = this.D0;
        if (el3Var != null && (j4aVar = el3Var.e0) != null) {
            j4aVar.f();
        }
        boolean z = this.v2 || getUserConfig().a0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        byte b2 = 9;
        if (z && this.Y2 == 0 && this.a3 == 0 && this.e2 && !this.n2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.e2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                xl3Var = this;
                xw2 xw2Var = new xw2(xl3Var, z4, z2, z3, parentActivity);
                if (xl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                ul.f3(xw2Var, j);
            } else {
                xl3Var = this;
            }
        } else {
            xl3Var = this;
            if (!xl3Var.n2 && xl3Var.Y2 == 0 && xl3Var.a3 == 0 && bcf.b() && !bcf.a()) {
                if (xl3Var.getParentActivity() == null) {
                    return;
                }
                if (!qh7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
                    int i5 = svb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, xl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, xl3Var.getResourceProvider());
                    String M0 = fg6.M0(2131746973, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.U = M0;
                    alertDialog$Builder.j(fg6.M0(2131746975, null), new cj3(xl3Var, b));
                    alertDialog$Builder.g(fg6.M0(2131751730, null), new hc3((byte) 17));
                    xl3Var.showDialog(wdVar);
                }
            } else if (xl3Var.Y2 == 0 && xl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (xl3Var.getParentActivity() == null) {
                    return;
                }
                if (!qh7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xl3Var.getParentActivity());
                    int i6 = svb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, xl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, xl3Var.getResourceProvider());
                    String M02 = fg6.M0(2131746989, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.U = M02;
                    alertDialog$Builder2.j(fg6.M0(2131746975, null), new cj3(xl3Var, b2));
                    alertDialog$Builder2.g(fg6.M0(2131751730, null), new hc3((byte) 18));
                    xl3Var.showDialog(wdVar2);
                }
            }
        }
        xl3Var.e5();
        if (xl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                wl3[] wl3VarArr3 = xl3Var.f0;
                if (i7 >= wl3VarArr3.length) {
                    break;
                }
                wl3 wl3Var2 = wl3VarArr3[i7];
                if (wl3Var2.s == 0 && wl3Var2.w == 2 && wl3Var2.c.K0() == 0 && xl3Var.x3()) {
                    xl3Var.f0[i7].c.g1(1, (int) xl3Var.O);
                }
                wl3[] wl3VarArr4 = xl3Var.f0;
                if (i7 == 0) {
                    wl3VarArr4[i7].d.getClass();
                } else {
                    wl3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        xl3Var.g5();
        xl3Var.setBulletinDelegate(new yy(xl3Var, b2));
        if (xl3Var.s3) {
            ul.X2(xl3Var.getParentActivity(), xl3Var.classGuid);
        }
        xl3Var.G5(0, false);
        xl3Var.w5(false, true);
        xl3Var.E5(false);
        xl3Var.M2();
        xl3Var.W2();
        if (xl3Var.A0 == null || (wl3Var = xl3Var.f0[0]) == null || (ck3Var = wl3Var.d) == null) {
            return;
        }
        int i8 = ck3Var.h;
        if (i8 == 7 || i8 == 8) {
            wg7 wg7Var = xl3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (wg7Var != null) {
                xl3Var.A0.k(wg7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (fma.o() <= 0) {
            boolean z2 = j21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(svb.d6));
            G2();
            r5();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vb vbVar;
        xl3 xl3Var;
        pk3 pk3Var = this.H3;
        if (pk3Var == null || !pk3Var.c()) {
            if (z && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
                this.L0.setVisibility(8);
                this.L0.setBackground(null);
            }
            if (z && this.v2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).w0.c(false);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (xl3Var = this.Z2) != null) {
            xl3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        pk3 pk3Var = this.H3;
        if (pk3Var == null || !pk3Var.c()) {
            vb vbVar = this.L0;
            if (vbVar != null && vbVar.getVisibility() == 0) {
                vb vbVar2 = this.L0;
                if (z) {
                    vbVar2.setAlpha(1.0f - f);
                } else {
                    vbVar2.setAlpha(f);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        }
        W2();
    }

    public final int p3() {
        if (!this.L) {
            return ul.M(48.0f);
        }
        return ul.M(48.0f) + ul.M(81.0f);
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            z31 I = h41.b0(this).I(R.raw.gift, fg6.M0(2131746533, null), fg6.M0(2131746532, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (userFull != null) {
            int i = userFull.flags2;
            if (tL_birthday == null) {
                userFull.flags2 = i & (-33);
            } else {
                userFull.flags2 = i | 32;
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().m2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            gu2.u(null, 2131743476, h41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fg6.M0(2131746529, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131746530, null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            showDialog(wdVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x03ca, code lost:
    
        if (r1.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0408  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        ll3 ll3Var;
        jj4 e;
        ll3 ll3Var2;
        jj4 e2;
        TLRPC.User X1;
        this.X2 = false;
        this.V2 = 0;
        this.S2 = 0;
        this.R2 = 0;
        this.Q2 = 0;
        this.P2 = 0;
        this.W2 = 0;
        this.T2 = 0;
        this.U2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.K2;
        int size = arrayList.size();
        long e3 = getUserConfig().e();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i < size) {
            ArrayList arrayList2 = arrayList;
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean H3 = H3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().v2(j2)) {
                    this.W2++;
                }
                if (getMessagesController().p2(j2, 0L, null)) {
                    this.S2++;
                } else {
                    this.R2++;
                }
                if (z3) {
                    this.P2++;
                }
                if (this.Y2 == 1 || dialog.folder_id == 1) {
                    this.V2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().G2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!ai3.D(j2) || j2 == j || j2 == 489000 || qh7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (ez6.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (ai3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = qh7.w5;
                        if (i8 == 1) {
                            i2++;
                            this.X2 = true;
                        }
                    } else {
                        if (H3) {
                            i6++;
                        } else {
                            this.Q2++;
                        }
                        if (M0 == null || !M0.megagroup) {
                            this.T2++;
                        } else if (se2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = ai3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (ai3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !ai3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = qh7.w5;
                    }
                    if (H3) {
                        i6++;
                    } else {
                        this.Q2++;
                    }
                }
                i4++;
                i2++;
            }
            i++;
            arrayList = arrayList2;
            e3 = j;
        }
        ArrayList arrayList3 = arrayList;
        t7 t7Var3 = this.l1;
        if (t7Var3 != null) {
            if (i2 != size || i3 > 0) {
                t7Var3.setVisibility(8);
            } else {
                t7Var3.setVisibility(0);
            }
        }
        c8 c8Var2 = this.t1;
        if (c8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                c8Var2.setVisibility(0);
                int i12 = this.T2;
                c8 c8Var3 = this.t1;
                if (i12 != 0) {
                    c8Var3.setText(fg6.M0(2131752046, null));
                } else {
                    c8Var3.setText(fg6.M0(2131752047, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.s1;
        if (c8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = fg6.M0(2131743512, null);
                this.s1.k(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                ll3 ll3Var3 = this.A0;
                if (ll3Var3 == null || ll3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = fg6.M0(2131754157, null);
                this.s1.k(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                ll3 ll3Var4 = this.A0;
                if (ll3Var4 == null || ll3Var4.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else {
                c8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        t7 t7Var4 = this.m1;
        if (t7Var4 != null && this.p1 != null) {
            if (this.Q2 + i6 == size && this.a3 == 0) {
                ll3 ll3Var5 = this.A0;
                if (ll3Var5 == null || ll3Var5.getVisibility() != 0) {
                    this.m1.setVisibility(0);
                    this.p1.setVisibility(8);
                } else {
                    this.p1.setVisibility(0);
                    this.m1.setVisibility(8);
                }
            } else {
                t7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        c8 c8Var5 = this.v1;
        if (c8Var5 != null) {
            if (i7 != 0) {
                c8Var5.setVisibility(8);
            } else {
                c8Var5.setVisibility(0);
            }
        }
        if (this.r1 != null) {
            ll3 ll3Var6 = this.A0;
            boolean z4 = ll3Var6 == null || ll3Var6.getVisibility() != 0 || ((e2 = (ll3Var2 = this.A0).e()) != null && e2.a == ll3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= n3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && o3(z2) > 0.5f && (e = (ll3Var = this.A0).e()) != null && e.a == ll3Var.M) {
                            int i13 = ik4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                wg7 wg7Var = (wg7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!ik4.y0(this, wg7Var, arrayList6, true, true).isEmpty() && !wg7Var.d()) {
                                    arrayList4.add(wg7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                t7Var = this.n1;
                if (t7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    t7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(fg6.M0(2131752123, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(fg6.M0(2131752133, null));
                }
                c8Var = this.u1;
                if (c8Var != 0) {
                    if (this.P2 != 0) {
                        c8Var.k(fg6.M0(2131748425, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        c8Var.k(fg6.M0(2131748424, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        c8Var.setVisibility(8);
                    }
                }
                t7Var2 = this.m1;
                if (t7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    t7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(fg6.M0(2131746912, null));
                    this.p1.setText(fg6.M0(2131751411, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(fg6.M0(2131743442, null));
                    this.p1.setText(fg6.M0(2131751410, null));
                    return;
                }
            }
            c8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        t7Var = this.n1;
        if (t7Var != null) {
        }
        c8Var = this.u1;
        if (c8Var != 0) {
        }
        t7Var2 = this.m1;
        if (t7Var2 != null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            V4(true);
        } else {
            this.g4 = null;
            this.f4 = false;
            V4(false);
            Z4(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i >= wl3VarArr.length) {
                    break;
                }
                wl3VarArr[i].d.getClass();
                i++;
            }
        }
        uk5 uk5Var = this.q0;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = this.r0;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
        z31.e();
        return presentFragment;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            kl3 kl3Var = this.Y;
            in0 in0Var = this.b;
            kl3Var.setBlurredBackgroundVisibility(in0Var.e);
            float a = pte.a(in0Var.e);
            gf0 gf0Var = this.d3;
            if (gf0Var != null) {
                gf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float T1 = ul.T1(0.9f, 1.0f, a);
                this.w0.setScaleX(T1);
                this.w0.setScaleY(T1);
                this.w0.setAlpha(a);
                this.w0.setVisibility(a > 0.0f ? 0 : 8);
                this.x0.setAlpha(a);
                this.x0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            X2();
            Z2();
            return;
        }
        if (i == 3) {
            V2();
            return;
        }
        if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (i == 5) {
            U2();
            return;
        }
        if (i == 6) {
            X2();
            Z2();
        } else {
            if (i == 7) {
                Q2();
                return;
            }
            if (i == 8) {
                P2();
                a3();
            } else if (i == 9) {
                a3();
            }
        }
    }

    public final int q3() {
        if (this.L) {
            return ul.M(81.0f);
        }
        return 0;
    }

    public final /* synthetic */ void q4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 != null) {
            tL_birthday2 = Y1.birthday;
            Y1.flags2 |= 32;
            Y1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().j2();
        getConnectionsManager().sendRequest(updatebirthday, new io0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x092c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        pk3 pk3Var;
        in0 in0Var;
        boolean z2;
        boolean z3;
        n9 n9Var;
        pk3 pk3Var2;
        iz4 iz4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        tgc tgcVar;
        boolean z5;
        pk3 pk3Var3;
        long j;
        rk0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        wm3 wm3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (wm3Var != null) {
            try {
                ((d99) ((uc0) wm3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            wm3 wm3Var2 = this.O1;
            wm3Var2.setCompact(false);
            wm3Var2.a(uic.t0, null);
            gf0 gf0Var = wm3Var2.h;
            gf0Var.setVisibility(8);
            gf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new bj3(this, b6));
                this.O1.c(fg6.M0(2131754696, null), fg6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new bj3(this, b3));
                this.O1.b(yx3.p(fg6.M0(2131747305, null), this.O1.c, new gj3(this, b6)), fg6.M0(2131747306, null));
                this.O1.setOnCloseListener(new bj3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new bj3(this, (byte) 26));
                this.O1.b(yx3.p(fg6.M0(2131749289, null), this.O1.c, new gj3(this, b6)), fg6.M0(2131749293, null));
                this.O1.setOnCloseListener(new bj3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                k97.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable C5 = k97.C5(yx3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                k97.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(C5, k97.C5(yx3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: sj3
                    public final /* synthetic */ xl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        xl3 xl3Var = this.b;
                        switch (b7) {
                            case 0:
                                q11.u(xl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                xl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: sj3
                    public final /* synthetic */ xl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        xl3 xl3Var = this.b;
                        switch (b7) {
                            case 0:
                                q11.u(xl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                xl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && qh7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    x4b v = x4b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = ai3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().X1(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().M0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            x4b v2 = x4b.v(this.currentAccount, false);
                            ArrayList arrayList2 = v2.z;
                            StringBuilder sb2 = new StringBuilder();
                            if (arrayList2.isEmpty()) {
                                sb = sb2;
                                j2 = j;
                                j3 = j2;
                            } else {
                                int i3 = 0;
                                long j7 = j;
                                j3 = j7;
                                while (i3 < arrayList2.size()) {
                                    TL_stars.StarsSubscription starsSubscription2 = (TL_stars.StarsSubscription) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = ai3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(n2));
                                        if (X1 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(ijc.r(X1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-n2));
                                        if (M0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(M0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: tj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    xl3 xl3Var = xl3.this;
                                    new q6b(xl3Var.getParentActivity(), xl3Var.getResourceProvider(), j2, 2, sb3, new vi3(xl3Var, (byte) 21), j3).show();
                                }
                            });
                            wm3 wm3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            wm3Var3.b(c7b.b1(false, fg6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), fg6.M0(2131744588, null));
                            this.O1.setOnCloseListener(new bj3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = tk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            rk0 b7 = tk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new og3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(yx3.p(ul.P2(arrayList3.size() == 1 ? fg6.a0(null, null, 2131753691, ijc.l((TLRPC.User) arrayList3.get(0))) : fg6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), svb.I6, 2, null, null), this.O1.c, new gj3(this, b6)), fg6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new bj3(this, (byte) 14));
                            x4b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && qh7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            nx2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new bj3(this, (byte) 15));
                            this.O1.b(yx3.p(fg6.M0(2131753697, null), this.O1.c, new gj3(this, b6)), fg6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new bj3(this, (byte) 16));
                        } else if (!((qh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? qh7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new b20((byte) 3));
                            this.O1.b(yx3.m(ul.P2(fg6.M0(2131749455, null), svb.I6, 2, null, null), null, false, null, 0), fg6.a0(null, null, 2131753317, new Object[0]));
                            this.O1.setOnCloseListener(new bj3(this, (byte) 17));
                        } else if (!qh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && qh7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && yw6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new bj3(this, (byte) 18));
                            this.O1.b(ul.P2(fg6.a0(null, null, 2131745736, yw6.d0(this.currentAccount).i0(false)), svb.I6, 2, null, null), fg6.M0(2131745737, null));
                        } else if (qh7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(qh7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!qh7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!uic.h(this.currentAccount).p() ? yw6.d0(this.currentAccount).i0(false) == null : j21.b() || yw6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    qh7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > qh7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new bj3(this, (byte) 22));
                                    this.O1.b(ul.P2(fg6.a0(null, null, 2131752006, ul.j0(this.Q1.longValue(), false, false)), svb.I6, 2, null, null), fg6.M0(2131752007, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && qh7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new bj3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                uc0 uc0Var = new uc0((nvb) null);
                                uc0Var.setBounds(0, 0, ul.M(36.0f), ul.M(36.0f));
                                long e = getUserConfig().e();
                                uc0Var.A = true;
                                uc0Var.b = true;
                                uc0Var.c = false;
                                int i5 = svb.p8[uc0.d(e)];
                                nvb nvbVar = uc0Var.z;
                                uc0Var.d = svb.w0(i5, nvbVar);
                                uc0Var.e = svb.w0(svb.q8[uc0.d(e)], nvbVar);
                                uc0Var.n = (byte) 0;
                                uc0Var.m = false;
                                uc0.a("", "", "", uc0Var.q);
                                uc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(uc0Var);
                                this.O1.b(yx3.p(fg6.M0(2131749048, null), this.O1.c, new gj3(this, b6)), fg6.M0(2131749047, null));
                                this.O1.setOnCloseListener(new bj3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : qh7.s1(this.currentAccount).x3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = qh7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new bj3(this, (byte) 21));
                            this.O1.b(ul.P2(fg6.a0(null, null, this.C3 ? 2131745607 : 2131743403, yw6.d0(this.currentAccount).i0(false)), svb.I6, 2, null, null), fg6.M0(this.C3 ? 2131743406 : 2131745608, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new a4b(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((qh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? qh7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            pk3Var = this.H3;
            in0Var = this.b;
            if ((pk3Var != null && pk3Var.c()) || in0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((pk3Var3 = this.H3) == null || !pk3Var3.c()) && !in0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        tgc tgcVar2 = new tgc(getParentActivity());
                        this.P1 = tgcVar2;
                        this.L1.addView(tgcVar2);
                    }
                    tgc tgcVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = tgcVar3.c;
                    TextView textView2 = tgcVar3.b;
                    ArrayList arrayList4 = qh7.s1(i6).R1().b;
                    sgc sgcVar = tgcVar3.d;
                    sgcVar.setText(fg6.M0(2131743507, null));
                    sgcVar.a(false, false);
                    sgc sgcVar2 = tgcVar3.e;
                    sgcVar2.setText(fg6.M0(2131743497, null));
                    sgcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            qgc qgcVar = (qgc) arrayList4.get(0);
                            boolean z6 = qgcVar.a;
                            String str3 = qgcVar.f;
                            textView2.setText(fg6.M0(z6 ? 2131743487 : 2131743488, null));
                            String valueOf = String.valueOf(qgcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = f10.i(valueOf, str3);
                            if (qgcVar.a) {
                                textView.setText(fg6.a0(null, null, 2131743489, "@" + ai3.s(qgcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(fg6.a0(null, null, 2131743490, i7));
                                z5 = false;
                            }
                            sgcVar.setOnClickListener(new dn1(this, z5, i6, arrayList4));
                            sgcVar2.setOnClickListener(new oe((Object) tgcVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(fg6.M0(2131743488, null));
                            String str4 = ((qgc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((qgc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(fg6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(fg6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    sgcVar.setOnClickListener(new dn1(this, z5, i6, arrayList4));
                    sgcVar2.setOnClickListener(new oe((Object) tgcVar3, i6, (Object) arrayList4, (byte) 20));
                }
                tgcVar = this.P1;
                if (tgcVar != null) {
                    this.L1.j(tgcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                mz4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            jz4 jz4Var = (jz4) longSparseArray.valueAt(i9);
                            iz4 iz4Var2 = jz4Var.b;
                            if (iz4Var2 != null && !iz4Var2.f() && (tL_starGiftAuctionState = (iz4Var = jz4Var.b).f) != null && (i = iz4Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                            }
                        }
                        Collections.sort(arrayList5);
                        int size2 = arrayList5.size();
                        long j9 = 0;
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList5.get(i10);
                            i10++;
                            Long l = (Long) obj;
                            j9 = yw6.r(yw6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new sc(0 == true ? 1 : 0), new ox4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((pk3Var2 = this.H3) == null || !pk3Var2.c()) && !in0Var.f)) {
                            z3 = true;
                            if (z3 && this.N1 == null) {
                                n9 n9Var2 = new n9(getParentActivity(), this.currentAccount);
                                this.N1 = n9Var2;
                                this.L1.addView(n9Var2);
                            }
                            n9Var = this.N1;
                            if (n9Var != null) {
                                this.L1.j(n9Var, z3, true);
                                return;
                            }
                            return;
                        }
                    }
                }
                z2 = false;
                if (!giftAuctionsController.c.isEmpty()) {
                    z3 = true;
                    if (z3) {
                        n9 n9Var22 = new n9(getParentActivity(), this.currentAccount);
                        this.N1 = n9Var22;
                        this.L1.addView(n9Var22);
                    }
                    n9Var = this.N1;
                    if (n9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            n9Var = this.N1;
            if (n9Var != null) {
            }
        }
        z = false;
        pk3Var = this.H3;
        in0Var = this.b;
        if (pk3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                tgcVar = this.P1;
                if (tgcVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.L1.j(this.O1, z, true);
        K2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final wg7 r3(wl3 wl3Var) {
        if (wl3Var == null) {
            return null;
        }
        int i = wl3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[wl3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void r4() {
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        z31 K = h41.b0(this).K(R.raw.chats_infotip, fg6.M0(2131753699, null), fg6.M0(2131745168, null), new vi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        j3a j3aVar;
        tl3 tl3Var;
        try {
            fk3 fk3Var = this.D1;
            if (fk3Var != null && fk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(svb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.y8));
            }
            ll3 ll3Var = this.A0;
            int i = 0;
            if (ll3Var != null && (ll3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? svb.vi : svb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(svb.Q8), false);
                    this.actionBar.P(getThemedColor(svb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(svb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    wl3[] wl3VarArr = this.f0;
                    if (i >= wl3VarArr.length) {
                        break;
                    }
                    wl3 wl3Var = wl3VarArr[i];
                    if (wl3Var != null && (tl3Var = wl3Var.a) != null) {
                        tl3Var.setGlowColor(getThemedColor(svb.d6));
                    }
                    i++;
                }
            }
            el3 el3Var = this.D0;
            if (el3Var != null && (j3aVar = el3Var.b0) != null) {
                j3aVar.setGlowColor(getThemedColor(svb.d6));
            }
            hk3 hk3Var = this.E1;
            if (hk3Var != null) {
                hk3Var.setScrimViewBackgroundColor(getThemedColor(svb.d6));
            }
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.i(getThemedColor(svb.uj));
            }
            uk5 uk5Var2 = this.r0;
            if (uk5Var2 != null) {
                uk5Var2.i(getThemedColor(svb.uj));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final float s3() {
        pk3 pk3Var = this.H3;
        if (pk3Var == null || !pk3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final void s4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        z31 G = h41.b0(this).G(R.raw.gift, 4, fg6.M0(2131753316, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0308  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        wg7 wg7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        pk3 pk3Var = this.H3;
        if (pk3Var == null || !pk3Var.c()) {
            sy5 sy5Var = this.M0;
            String str = null;
            if (sy5Var != null) {
                sy5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            in0 in0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.A0.getVisibility() != 8) {
                    this.A0.setIsEditing(false);
                    d5(false);
                    this.p3 = false;
                    if (this.o3) {
                        this.o3 = false;
                        this.f0[0].setTranslationX(0.0f);
                        this.f0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.f0[0].h != this.A0.getDefaultTabId()) {
                        this.f0[0].h = this.A0.getDefaultTabId();
                        ck3 ck3Var = this.f0[0].d;
                        ck3Var.h = 0;
                        ck3Var.f();
                        wl3 wl3Var = this.f0[0];
                        wl3Var.s = this.T0;
                        wl3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    wl3 wl3Var2 = this.f0[1];
                    wl3Var2.h = 0;
                    ck3 ck3Var2 = wl3Var2.d;
                    ck3Var2.h = 0;
                    ck3Var2.f();
                    wl3 wl3Var3 = this.f0[1];
                    wl3Var3.s = this.T0;
                    wl3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            in0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        wl3[] wl3VarArr = this.f0;
                        if (i >= wl3VarArr.length) {
                            break;
                        }
                        wl3 wl3Var4 = wl3VarArr[i];
                        if (wl3Var4.s == 0 && wl3Var4.w == 2 && x3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
                            this.f0[i].c.g1(1, (int) this.O);
                        }
                        this.f0[i].a.setScrollingTouchSlop(0);
                        this.f0[i].a.requestLayout();
                        this.f0[i].requestLayout();
                        i++;
                    }
                    this.A0.M = -1;
                    r5 = 0;
                }
            } else if (z || this.A0.getVisibility() != 0) {
                boolean z8 = this.A0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.A0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.X3 != null) ? false : z2;
                    if (!this.s3) {
                        in0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.A0.getCurrentTabId();
                int currentTabStableId = this.A0.getCurrentTabStableId();
                if (currentTabId == this.A0.getDefaultTabId() || currentTabId < T0.size()) {
                    objArr = false;
                } else {
                    this.A0.M = -1;
                    objArr = true;
                }
                ll3 ll3Var = this.A0;
                ll3Var.h.clear();
                ll3Var.l0.clear();
                ll3Var.n0.clear();
                ll3Var.o0.clear();
                ll3Var.p0.clear();
                ll3Var.q0.clear();
                ll3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((wg7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, fg6.M0(2131750765, str), null, false, true, ((wg7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        wg7 wg7Var2 = (wg7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, wg7Var2.o, wg7Var2.b, wg7Var2.c, wg7Var2.n, false, ((wg7) T0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.A0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            ll3 ll3Var2 = this.A0;
                            if (ll3Var2.k(ll3Var2.m0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.A0.m0.get(this.f0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.f0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    wl3[] wl3VarArr2 = this.f0;
                    if (i3 >= wl3VarArr2.length) {
                        break;
                    }
                    if (wl3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                ll3 ll3Var3 = this.A0;
                ll3Var3.G.setItemAnimator(z8 ? ll3Var3.u0 : null);
                ll3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                ll3 ll3Var4 = this.A0;
                int currentTabId2 = ll3Var4.getCurrentTabId();
                ArrayList arrayList = ll3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((jj4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((jj4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    ll3 ll3Var5 = this.A0;
                    ArrayList arrayList2 = ll3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        ll3Var5.i((jj4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (wg7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    wg7 wg7Var3 = (wg7) T0.get(i6);
                    if (wg7Var3 == null || wg7Var3.a != wg7Var.a) {
                    }
                }
                z3 = false;
                n5(false);
                F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            if (!this.H0 || z) {
                mk3Var.setVisibility(8);
            } else {
                mk3Var.setVisibility(0);
            }
        }
        v5(true);
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        rk3 rk3Var;
        hm hmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (rk3Var = this.N0) != null && (rk3Var.getContentView() instanceof r8a)) {
            tta titleTextView = this.actionBar.getTitleTextView();
            r8a r8aVar = (r8a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                hmVar = this.F3;
            }
            hmVar = null;
            r8aVar.y(hmVar, titleTextView);
        }
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            ao aoVar = mk3Var.U;
            mk3Var.V.b(i == 2131751763 ? ul.G2(fg6.M0(2131743708, null), true, ul.M(2.6666667f), ul.M(2.0f)) : null, true);
            if (str != null) {
                mk3Var.h0 = true;
                if (mk3Var.i0 != i) {
                    mk3Var.i0 = i;
                    aoVar.c(fg6.M0(i, str), !fg6.a0, true);
                }
            } else {
                mk3Var.h0 = false;
                mk3Var.i0 = 0;
                aoVar.c(mk3Var.g0, !fg6.a0, true);
            }
            mk3Var.a.a(mk3Var.h0, true);
            mk3Var.M0.F(aoVar);
        }
    }

    public final float t3() {
        return -ul.W1(this.b.e, ul.M(4.0f), ul.M(48.0f));
    }

    public final /* synthetic */ void t4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        el3 el3Var;
        boolean z4;
        sqc sqcVar;
        if (!this.s3 || this.n2 || (el3Var = this.D0) == null) {
            return;
        }
        ArrayList<xk4> currentSearchFilters = el3Var.getCurrentSearchFilters();
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i = 0; i < currentSearchFilters.size(); i++) {
            if (currentSearchFilters.get(i).a()) {
                z6 = true;
            } else if (currentSearchFilters.get(i).d == 4) {
                z7 = true;
            } else if (currentSearchFilters.get(i).d == 6) {
                z8 = true;
            } else if (currentSearchFilters.get(i).d == 7) {
                z5 = true;
            }
        }
        if (z5) {
            z2 = false;
        }
        boolean z9 = !(arrayList == null || arrayList.isEmpty()) || !(arrayList2 == null || arrayList2.isEmpty()) || z2;
        if ((z6 || z9 || !z) && z9) {
            if (arrayList == null || arrayList.isEmpty() || z7) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z8) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null || z2) {
                this.c0.K1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.K1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                sqcVar = this.b0;
                if (sqcVar != null) {
                    sqcVar.b(z4, true);
                }
                this.c0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        sqcVar = this.b0;
        if (sqcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final vdb u3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void u4() {
        qh7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.setTranslationY(f);
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.setTranslationY(f - ul.M(52.0f));
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.setTranslationY(f - ul.M(52.0f));
            }
        }
    }

    public final UndoView v3() {
        i3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            ql3 ql3Var = (ql3) this.fragmentView;
            ql3Var.removeView(undoViewArr[0]);
            ql3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void v4() {
        qh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.e(z3, z);
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.e(z3, z);
        }
    }

    @Override // vn6
    public final void w() {
        R4(true, true);
    }

    public final wg7 w3() {
        wl3[] wl3VarArr = this.f0;
        if (wl3VarArr != null && wl3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (wg7) T0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        wl3 wl3Var;
        if (this.T0 != 0) {
            return;
        }
        gj3 gj3Var = this.Q3;
        ul.r(gj3Var);
        ul.f3(gj3Var, 500L);
        wl3[] wl3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        tl3 tl3Var = (wl3VarArr == null || (wl3Var = wl3VarArr[0]) == null) ? null : wl3Var.a;
        if (ul.Q1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        zfa zfaVar = this.P3;
        if (tl3Var != null && !this.s3 && tl3Var.getScrollState() == 0) {
            yg9 yg9Var = kd4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof wn6) && ((wn6) eVar).c0() == this) {
                        e = kd4.e(eVar) && !kd4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = tl3Var.getPaddingTop() + this.O;
                            float height = tl3Var.getHeight() - tl3Var.getPaddingBottom();
                            i = 0;
                            while (i < tl3Var.getChildCount()) {
                                View childAt = tl3Var.getChildAt(i);
                                if ((childAt instanceof sh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((sh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (se2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    k97 k97Var = (k97) obj;
                                                    if (k97Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, k97Var.f1());
                                                    } else {
                                                        i4 = i5;
                                                    }
                                                    i5 = i4;
                                                }
                                            }
                                            i3 = i5;
                                            long y = (long) childAt.getY();
                                            long[] jArr = new long[3];
                                            jArr[i3] = dialogId;
                                            jArr[1] = i6;
                                            jArr[2] = y;
                                            arrayList.add(jArr);
                                        } else {
                                            i3 = i5;
                                        }
                                        i++;
                                        height = f;
                                        i5 = i3;
                                    }
                                }
                                i3 = i5;
                                f = height;
                                i++;
                                height = f;
                                i5 = i3;
                            }
                            int i8 = i5;
                            Object obj2 = zfaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) zfaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    zfaVar.l(jArr3, uptimeMillis);
                                }
                                String str = jArr2[i8] + ":" + jArr2[1];
                                if (jArr3 == null || jArr3[2] != jArr2[2]) {
                                    jArr3 = new long[4];
                                    jArr3[i8] = jArr2[i8];
                                    jArr3[1] = jArr2[1];
                                    jArr3[2] = jArr2[2];
                                    jArr3[3] = uptimeMillis;
                                }
                                linkedHashMap.put(str, jArr3);
                            }
                            zfaVar.A();
                            zfaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = kd4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = tl3Var.getPaddingTop() + this.O;
                float height2 = tl3Var.getHeight() - tl3Var.getPaddingBottom();
                i = 0;
                while (i < tl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = zfaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                zfaVar.A();
                zfaVar.d = linkedHashMap2;
                return;
            }
        }
        zfaVar.A();
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            t7 t7Var = this.n0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().U(((k97) getDownloadController().H.get(i)).T0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().J.size() > 0 || z3 || (this.h0.getVisibility() == 0 && this.h0.getAlpha() == 1.0f && !z2)) {
                    this.j0 = true;
                } else {
                    this.j0 = false;
                }
                S2();
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.f2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.p0.setSubtext(fg6.M0(z4 ? z5 ? 2131748352 : 2131748351 : 2131748350, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final boolean x3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        qh7 messagesController = getMessagesController();
        messagesController.getClass();
        return fma.l1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? svb.v8 : svb.O8);
        a aVar = this.actionBar;
        int i = svb.y8;
        aVar.L(qo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(qo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(qo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? svb.t8 : svb.N8), getThemedColor(svb.z8)), false);
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void y4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j2);
        int i = 0;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(dialog.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.C() || this.actionBar.D(null)) && H4(this.f0[0], dialog)) {
            U4(true, true);
            H2();
            if (this.T1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.T1.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            qh7 messagesController = getMessagesController();
            gk7 messagesStorage = messagesController.getMessagesStorage();
            ue7 ue7Var = new ue7(messagesController, j2);
            ar3 ar3Var = messagesStorage.a;
            pg2 pg2Var = new pg2((Object) messagesStorage, j2, (Object) ue7Var, (byte) 5);
            j2 = j2;
            ar3Var.b(pg2Var);
        }
        getMessagesController().w3(j2, 0L);
        qh7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        zla zlaVar;
        fk3 fk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (fk3Var == null) {
            if (this.T0 == 10) {
                A3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = fg6.M0((this.T0 == 3 && this.h2 == null) ? 2131750528 : 2131745342, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, n63.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.N0(false, false, false);
                this.D1.V();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!y3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (zlaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = fg6.M0(2131745102, null);
                    zlaVar.j();
                    zlaVar.G = M02;
                    ((tta) zlaVar.a[0].f).l(M02, false);
                    lx9 lx9Var = new lx9(zlaVar, (byte) 29);
                    zlaVar.H = lx9Var;
                    ul.f3(lx9Var, 1000L);
                }
            }
            this.E1.g(Math.max(1, arrayList.size()), true);
            int i = this.U0 + (!TextUtils.isEmpty(this.D1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long M1 = getMessagesController().M1(longValue);
                if (M1 <= 0 && longValue > 0) {
                    M1 = ai3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.H2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(fg6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(fg6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, n63.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof sh3) {
                ((sh3) view).d0(false, true);
            } else if (view instanceof c29) {
                ((c29) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof sh3) {
            ((sh3) view).d0(true, true);
        } else if (view instanceof c29) {
            ((c29) view).x(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        je0 je0Var = this.g1;
        if (je0Var != null) {
            je0Var.c(true, 0.0f);
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            ll3Var.c(svb.K8, svb.I8, svb.J8, svb.L8, svb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-p3());
        byte b = 0;
        int i = 0;
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i >= wl3VarArr.length) {
                break;
            }
            wl3 wl3Var = wl3VarArr[i];
            if (wl3Var != null) {
                wl3Var.a.N0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, ul.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new kj3(this, max, (byte) 1));
        this.x3.addListener(new yk3(this, max, b));
        this.x3.setInterpolator(n63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                wg7 wg7Var = (wg7) arrayList.get(i2);
                vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, wg7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().y4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i3 >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = qh7.w5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (se2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = se2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || se2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == se2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || se2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        zla zlaVar = this.I2;
        if (zlaVar != null) {
            int i = this.currentAccount;
            zlaVar.h(i);
            zlaVar.d = uic.h(k5.a(i).a).e();
            ArrayList arrayList = zlaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            iy3 iy3Var = zlaVar.a[0];
            if (zlaVar.b == 1) {
                ((tta) iy3Var.e).l(zlaVar.c(iy3Var), false);
            }
        }
    }

    @Override // vn6
    public final void G() {
    }
}
