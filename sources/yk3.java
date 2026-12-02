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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class yk3 extends e implements kr7, cn4, y94, km6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final dh3 G4 = new dh3((byte) 1);
    public static float H4;
    public mk3 A0;
    public bb2 A1;
    public boolean A2;
    public float A3;
    public final RectF A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public int C4;
    public fk3 D0;
    public gj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public xna E0;
    public ij3 E1;
    public sk3 E2;
    public Drawable E3;
    public boolean F;
    public nj3 F0;
    public r7 F1;
    public ArrayList F2;
    public tl F3;
    public boolean G;
    public zk3 G0;
    public final TextPaint G1;
    public String G2;
    public ym G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public ej3 H1;
    public CharSequence H2;
    public qj3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public rja I2;
    public final fj3 I3;
    public ValueAnimator J;
    public float J0;
    public ej3 J1;
    public bi3 J2;
    public final fj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public eo3 K3;
    public boolean L;
    public sb L0;
    public bl3 L1;
    public boolean L2;
    public sda L3;
    public boolean M;
    public hx5 M0;
    public al3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public sj3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public xl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public cec P1;
    public int P2;
    public final sda P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final hi3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public np2 S1;
    public int S2;
    public boolean S3;
    public h31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final hi3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public hd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public az7 X0;
    public boolean X1;
    public boolean X2;
    public ja3 X3;
    public lk3 Y;
    public tg3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public n1a Z;
    public tg3 Z0;
    public TLObject Z1;
    public yk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public z0a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final qm0 b;
    public aoc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final qm0 c;
    public sj4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final qm0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public ne0 d3;
    public float d4;
    public final qm0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public bc0 e3;
    public boolean e4;
    public final qm0 f;
    public xk3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public qd0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final qm0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public yq5 h4;
    public vr3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public r7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public h31 k4;
    public r7 l0;
    public r7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public r7 m0;
    public r7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final qm0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public v19 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public kj5 q0;
    public a8 q1;
    public String q2;
    public h31 q3;
    public final as3 q4;
    public final qm0 r;
    public kj5 r0;
    public a8 r1;
    public final ui7 r2;
    public final on r3;
    public final g25 r4;
    public final qm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final g25 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final d25 t4;
    public xr4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final wl0 u4;
    public xr4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final wl0 v4;
    public final p8d w;
    public o51 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final wl0 w4;
    public boolean x;
    public xz1 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final wl0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public pi3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public yk3(Bundle bundle) {
        super(bundle);
        wl0 wl0Var;
        wl0 wl0Var2;
        wl0 wl0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        q53 q53Var = q53.h;
        this.b = new qm0(1, this, q53Var, 350L, false);
        this.c = new qm0(2, this, q53Var, 350L, false);
        this.d = new qm0(3, this, q53Var, 350L, false);
        this.e = new qm0(4, this, q53Var, 350L, false);
        this.f = new qm0(5, this, q53Var, 350L, false);
        this.h = new qm0(6, this, q53Var, 350L, false);
        this.n = new qm0(7, this, q53Var, 350L, false);
        this.r = new qm0(8, this, q53Var, 350L, false);
        this.s = new qm0(9, this, q53Var, 350L, false);
        this.w = new p8d(new hi3(this, (byte) 7));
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
        this.r2 = new ui7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new on((int[]) null);
        this.I3 = new fj3(this, (byte) 0);
        this.J3 = new fj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = bc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        dt3 dt3Var = new dt3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        xd xdVar = new xd(i2, (byte) 5);
        sda sdaVar = new sda();
        sdaVar.d = new LinkedHashMap();
        sdaVar.a = dt3Var;
        sdaVar.b = hashSet;
        sdaVar.c = xdVar;
        this.P3 = sdaVar;
        this.Q3 = new hi3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new hi3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.z4 = arrayList;
        RectF rectF = new RectF();
        this.A4 = rectF;
        RectF rectF2 = new RectF();
        this.B4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        d25 d = this.glassEngine.d(new di3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            as3 as3Var = new as3(false);
            this.q4 = as3Var;
            g25 g25Var = new g25(d);
            this.s4 = g25Var;
            g25Var.f = d;
            g25Var.d = as3Var;
            g25Var.e = -2;
            g25 g25Var2 = new g25(null);
            this.r4 = g25Var2;
            g25Var2.f = d;
            g25Var2.d = as3Var;
            g25Var2.e = -3;
            wl0Var2 = new wl0(g25Var, g25Var, g25Var);
            this.w4 = wl0Var2;
            wl0Var2.k = true;
            int M = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            wl0Var2.d = M;
            wl0Var2.e = M;
            wl0Var = new wl0(g25Var2, g25Var2, g25Var2);
            this.u4 = wl0Var;
            wl0Var.k = true;
            int M2 = gl.M(48.0f);
            wl0Var.d = M2;
            wl0Var.e = M2;
            wl0Var3 = new wl0(g25Var2, g25Var2, g25Var2);
            this.v4 = wl0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            wl0Var = new wl0(d, d, d);
            this.u4 = wl0Var;
            wl0Var2 = new wl0(d, d, d);
            this.w4 = wl0Var2;
            wl0Var3 = new wl0(d, d, d);
            this.v4 = wl0Var3;
        }
        wl0 wl0Var4 = new wl0(d, d, d);
        this.x4 = wl0Var4;
        j15 j15Var = this.glassEngine;
        wl0Var2.j = j15Var;
        wl0Var.j = j15Var;
        wl0Var3.j = j15Var;
        wl0Var4.j = j15Var;
    }

    public static void C3(ov1 ov1Var, z77 z77Var) {
        if (z77Var == null || !z77Var.r2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(z77Var.z) ? z77Var.z : z77Var.v;
            CharSequence w1 = gl.w1(charSequence, z77Var.a2, null);
            if (w1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                gq4[] gq4VarArr = (gq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gq4.class);
                if (gq4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(gq4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(gq4VarArr[0]);
                    for (int i = 1; i < gq4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(gq4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(gq4VarArr[i]);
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
                    ov1Var.Lb(z77Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public static tg3 n3(xk3 xk3Var) {
        uk3 uk3Var = xk3Var.a;
        for (int i = 0; i < uk3Var.getChildCount(); i++) {
            View childAt = uk3Var.getChildAt(i);
            if (childAt instanceof tg3) {
                tg3 tg3Var = (tg3) childAt;
                if (tg3Var.W()) {
                    return tg3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (zArr[i]) {
            return;
        }
        fg7 s1 = fg7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.k2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = fg7.s1(s1.currentAccount).X3;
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
            s1.k2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new lb7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new ra7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.l2) {
            s1.l2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new ra7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.u3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new ra7(s1, (byte) 5));
        }
        s1.o3(0, dgc.h(i).f(), false);
        pw2.r(i).f();
        nv6.d0(i).w(false);
        gl.e3(new ie3(k5Var, b), 200L);
        Iterator it = s1.z3.iterator();
        while (it.hasNext()) {
            nv6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    @Override // km6
    public final g25 A() {
        return this.s4;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof tg3) {
                ((tg3) view).d0(false, true);
            } else if (view instanceof uz8) {
                ((uz8) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof tg3) {
            ((tg3) view).d0(true, true);
        } else if (view instanceof uz8) {
            ((uz8) view).x(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        qd0 qd0Var = this.g1;
        if (qd0Var != null) {
            qd0Var.c(true, 0.0f);
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3Var.c(etb.K8, etb.I8, etb.J8, etb.L8, etb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-q3());
        byte b = 0;
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i >= xk3VarArr.length) {
                break;
            }
            xk3 xk3Var = xk3VarArr[i];
            if (xk3Var != null) {
                xk3Var.a.M0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, gl.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new li3(this, max, (byte) 1));
        this.x3.addListener(new zj3(this, max, b));
        this.x3.setInterpolator(q53.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                lf7 lf7Var = (lf7) arrayList.get(i2);
                lh4.z0(lf7Var, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, lf7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().x4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i3 >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = fg7.s5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || rgc.B(user) || rgc.z(user)) {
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
            z77 z77Var = (z77) obj;
            if (z77Var.F0() != null && z77Var.F0().size >= 157286400) {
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
            z77 z77Var2 = (z77) obj2;
            if (z77Var2.F0() != null && z77Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().M3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void B2(qj4 qj4Var) {
        fk3 fk3Var;
        if (!this.s3 || (fk3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = fk3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (qj4Var.b((qj4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(qj4Var);
        lk3 lk3Var = this.Y;
        lk3Var.H.add(qj4Var);
        lk3Var.K = r1.size() - 1;
        lk3Var.f();
        this.Y.r.getText().clear();
        t5(true, null, null, false, true);
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        v5(true);
        if (z) {
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = this.r0;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        yx0 i = zo8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, wja.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? ue6.M0(2131748425, null) : null, ue6.M0(wja.m1 ? 2131746960 : 2131749070, null)};
        b30 b30Var = new b30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = b30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        tl tlVar;
        nj3 nj3Var = this.F0;
        tl tlVar2 = null;
        if (nj3Var != null && (tlVar = nj3Var.b0) != null && nj3Var.r0 != null) {
            Long i = rgc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                tlVar.j(i.longValue(), z);
                tlVar.m(z2, z);
            } else {
                if (user != null) {
                    fg7.s1(nj3Var.f);
                    if (fg7.F2(user)) {
                        if (nj3Var.O0 == null) {
                            nj3Var.O0 = nj3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            nj3Var.O0 = new nh3(gl.M(18.0f), gl.M(18.0f), nj3Var.O0);
                        }
                        Drawable drawable = nj3Var.O0;
                        int i2 = etb.qi;
                        yk3 yk3Var = nj3Var.f0;
                        cub.x(nj3Var, drawable, i2, yk3Var != null ? yk3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        tlVar.g(nj3Var.O0, z);
                        tlVar.m(false, z);
                    }
                }
                tlVar.g(null, z);
                tlVar.m(false, z);
            }
            tlVar.k(Integer.valueOf(nj3Var.f(etb.qi)));
            nj3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = rgc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new ci3(this, (byte) 1));
            i6a.s(this.currentAccount);
        } else {
            if (user != null) {
                fg7.s1(this.currentAccount);
                if (fg7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new dk3(gl.M(18.0f), gl.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(etb.qi);
                    this.D4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new ci3(this, (byte) 2));
                    i6a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        tl tlVar3 = this.F3;
        int i4 = etb.qi;
        tlVar3.k(Integer.valueOf(getThemedColor(i4)));
        ym ymVar = this.G3;
        if (ymVar != null) {
            ymVar.setColor(getThemedColor(i4));
        }
        sj3 sj3Var = this.N0;
        if (sj3Var == null || !(sj3Var.getContentView() instanceof i6a)) {
            return;
        }
        era titleTextView = this.actionBar.getTitleTextView();
        i6a i6aVar = (i6a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            tl tlVar4 = this.F3;
            if (rightDrawable == tlVar4) {
                tlVar2 = tlVar4;
            }
        }
        i6aVar.y(tlVar2, titleTextView);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && ys7.z0(parentActivity)) {
                if (z) {
                    showDialog(new ys7(parentActivity, !k1f.a(), new ii3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    hd hdVar = ij.v(parentActivity, new vh3(this, b)).a;
                    this.V1 = hdVar;
                    showDialog(hdVar);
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
            } else if ((i <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:321:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x00d5, code lost:
    
        if (r1 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d7, code lost:
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, tb9 tb9Var) {
        tb9 tb9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        z77 z77Var;
        long j2;
        long j3;
        c2a c2aVar;
        qj3 qj3Var;
        long j4;
        long j5;
        int i5;
        z77 z77Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        fk3 fk3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = tb9Var instanceof jl3;
            if (z4) {
                jl3 jl3Var = (jl3) tb9Var;
                int i9 = jl3Var.h;
                if (i9 == 7 || i9 == 8) {
                    lf7 lf7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (lf7Var != null) {
                        i7 = lf7Var.a;
                        J = jl3Var.J(i);
                        if (this.E2 == null && jl3Var.n && tb9Var.d(i) == 21) {
                            this.E2.s(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i8 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new yk3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.E(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                tb9Var2 = tb9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                z77Var = null;
                                i4 = i7;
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
                                        showDialog(new u9b(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                tb9Var2 = tb9Var;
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
                                    showDialog(new lz5(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (ae2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new lz5(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                z77Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        tb9Var2 = tb9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        z77Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = jl3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                tb9Var2 = tb9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                z77Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                tb9Var2 = tb9Var;
                fk3 fk3Var2 = this.D0;
                if (fk3Var2 == null || tb9Var2 != (c2aVar = fk3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    z77Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = c2aVar.I(i);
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
                        E = bh3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof z77) {
                            z77Var2 = (z77) I;
                            long B0 = z77.B0(z77Var2.k);
                            int e1 = z77Var2.e1();
                            j = 0;
                            j5 = ae2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? z77.b2(z77Var2.K1, z77Var2.k, true, false) : 0L;
                            fk3 fk3Var3 = this.D0;
                            if (fk3Var3 != null) {
                                c2a c2aVar2 = fk3Var3.e0;
                                c2aVar2.k0.a(c2aVar2.a0);
                            }
                            i5 = e1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                fk3 fk3Var4 = this.D0;
                                if (fk3Var4 != null && !fk3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    ep7 ep7Var = new ep7(this, getParentActivity());
                                    ep7Var.C0(str3, true);
                                    ep7Var.show();
                                }
                            } else if (I instanceof mw2) {
                                mw2 mw2Var = (mw2) I;
                                ij.u(this, mw2Var.i, mw2Var.j, (String) mw2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (qj3Var = this.H3) != null && (qj3Var.getFragment() instanceof y4c)) {
                                j4 = -((y4c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                z77Var2 = null;
                            }
                            i5 = 0;
                            z77Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.C()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        z77Var = z77Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    z77Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    z77Var = z77Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    fk3 fk3Var5 = this.D0;
                                    if (fk3Var5 != null && tb9Var2 == fk3Var5.e0) {
                                        this.actionBar.r(true);
                                        m3(j3, A2);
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
                            yk3 yk3Var = new yk3(bundle2);
                            yk3Var.Z2 = this;
                            yk3Var.E2 = this.E2;
                            presentFragment(yk3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || G3(j3)) && !getMessagesController().C2(j3))) {
                            k3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.T0 == 1);
                        bundle3.putBoolean("quote", this.P0);
                        bundle3.putBoolean("reply_to", this.O0);
                        y4c y4cVar = new y4c(bundle3);
                        y4cVar.M0 = this;
                        presentFragment(y4cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (bh3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (bh3.D(j3)) {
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
                        fk3 fk3Var6 = this.D0;
                        if (fk3Var6 != null) {
                            fk3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (ue6.a0 || this.l2 || (gl.P1() && i2 != 0) || !mb6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (gl.P1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((fk3Var = this.D0) == null || tb9Var2 != fk3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (pp1.m(1, fragmentStack) instanceof ov1)) {
                            ((ov1) pp1.m(1, fragmentStack)).ja();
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
                fk3 fk3Var7 = this.D0;
                if (fk3Var7 != null && fk3Var7.B0) {
                    fk3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().Q3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", dgc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    xna xnaVar = this.E0;
                    if (xnaVar == null) {
                        xnaVar = new xna(this);
                        this.E0 = xnaVar;
                    }
                    presentFragment(new jp6(bundle5, xnaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(or7.s, new Object[0]);
                        ov1 ov1Var = new ov1(bundle4);
                        C3(ov1Var, z77Var);
                        presentFragment(ov1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = ae2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = jq2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new lz5(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        et2.u(null, V ? 2131751887 : 2131751884, p31.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (ae2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new yk3(bundle6));
                            return;
                        }
                        ov1 ov1Var2 = new ov1(bundle4);
                        if (j6 != j) {
                            qq4.a(ov1Var2, ui7.a(j3, j6));
                        }
                        if (z4 && bh3.D(j3) && getMessagesController().R.f(j3) == null) {
                            nv6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                ov1Var2.aa = document;
                                ov1Var2.ba = true;
                            }
                        }
                        if (gl.P1()) {
                            qj3 qj3Var2 = this.H3;
                            if (qj3Var2.a != null) {
                                qj3Var2.a();
                            }
                        }
                        C3(ov1Var2, z77Var);
                        presentFragment(ov1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !ae2.A(this.currentAccount, M02, 24));
                        ov1 ov1Var3 = new ov1(bundle4);
                        C3(ov1Var3, z77Var);
                        presentFragment(ov1Var3);
                        return;
                    }
                    if (ae2.a(M02)) {
                        ov1 ov1Var4 = new ov1(bundle4);
                        qq4.a(ov1Var4, ui7.a(-M02.id, getMessagesController().Y3.getLong(rw6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(ov1Var4);
                        return;
                    }
                    if (!mb6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new y4c(bundle4));
                            return;
                        }
                        ov1 ov1Var5 = new ov1(bundle4);
                        C3(ov1Var5, z77Var);
                        presentFragment(ov1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new y4c(bundle4));
                            return;
                        }
                        ov1 ov1Var6 = new ov1(bundle4);
                        C3(ov1Var6, z77Var);
                        presentFragment(ov1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        ov1 ov1Var7 = new ov1(bundle4);
                        C3(ov1Var7, z77Var);
                        presentFragment(ov1Var7);
                        return;
                    }
                    qj3 qj3Var3 = this.H3;
                    xj3 xj3Var = qj3Var3.a;
                    if (xj3Var == null || (-xj3Var.a) != j3) {
                        uk3 uk3Var = this.f0[0].a;
                        uk3Var.w3 = 0.0f;
                        uk3Var.x3 = uk3Var.v3;
                        uk3Var.y3 = uk3Var.p3 != 0.0f;
                        xj3 xj3Var2 = new xj3(bundle4);
                        xj3Var2.N0 = this;
                        final qj3 qj3Var4 = this.H3;
                        wn5 parentLayout = getParentLayout();
                        on onVar = qj3Var4.n;
                        if (!qj3Var4.r) {
                            qj3Var4.x = parentLayout;
                            xj3Var2.onFragmentCreate();
                            xj3Var2.setInPreviewMode(true);
                            xj3Var2.setParentLayout(parentLayout);
                            View performCreateView = xj3Var2.performCreateView(qj3Var4.getContext());
                            xj3Var2.onResume();
                            qj3Var4.b = performCreateView;
                            qj3Var4.addView(performCreateView);
                            final xj3 xj3Var3 = qj3Var4.a;
                            idb idbVar = xj3Var2.e;
                            qj3Var4.c = idbVar;
                            qj3Var4.addView(idbVar);
                            qj3Var4.a = xj3Var2;
                            lr9.R = j;
                            lr9.R = -xj3Var2.a;
                            if (xj3Var2.getActionBar() != null) {
                                a actionBar = xj3Var2.getActionBar();
                                qj3Var4.d = actionBar;
                                qj3Var4.addView(actionBar);
                                qj3Var4.d.f1 = new v89(qj3Var4, (byte) 20);
                            }
                            if (xj3Var3 != null) {
                                final xj3 xj3Var4 = qj3Var4.a;
                                if (wja.c()) {
                                    uua uuaVar = qj3Var4.y;
                                    if (uuaVar != null) {
                                        uuaVar.d();
                                    }
                                    xj3Var4.onTransitionAnimationStart(true, false);
                                    qj3Var4.F = xj3Var3;
                                    qj3Var4.w = true;
                                    onVar.d();
                                    uua uuaVar2 = new uua(new vm4(0.0f));
                                    qj3Var4.y = uuaVar2;
                                    uuaVar2.m = pp1.j(1000.0f, 400.0f, 1.0f);
                                    lr9.f(xj3Var3, xj3Var4, 0.0f);
                                    qj3Var4.y.b(new s10(qj3Var4, (byte) 13));
                                    qj3Var4.y.a(new xt3() { // from class: jr9
                                        @Override // xt3
                                        public final void a(uua uuaVar3, boolean z7, float f, float f2) {
                                            qj3 qj3Var5 = qj3.this;
                                            if (qj3Var5.y == null) {
                                                return;
                                            }
                                            qj3Var5.y = null;
                                            xj3 xj3Var5 = xj3Var4;
                                            xj3Var5.onTransitionAnimationEnd(true, false);
                                            xj3 xj3Var6 = xj3Var3;
                                            lr9.f(xj3Var6, xj3Var5, 1.0f);
                                            qj3Var5.w = false;
                                            qj3Var5.F = null;
                                            xj3Var6.onPause();
                                            xj3Var6.onFragmentDestroy();
                                            qj3Var5.removeView(xj3Var6.getFragmentView());
                                            qj3Var5.removeView(xj3Var6.getActionBar());
                                            qj3Var5.n.e();
                                        }
                                    });
                                    qj3Var4.y.h();
                                } else {
                                    xj3Var4.onTransitionAnimationStart(true, false);
                                    xj3Var4.onTransitionAnimationEnd(true, false);
                                    lr9.f(xj3Var3, xj3Var4, 1.0f);
                                    qj3Var4.w = false;
                                    qj3Var4.F = null;
                                    xj3Var3.onPause();
                                    xj3Var3.onFragmentDestroy();
                                    qj3Var4.removeView(xj3Var3.getFragmentView());
                                    qj3Var4.removeView(xj3Var3.getActionBar());
                                    onVar.e();
                                }
                            } else if (!qj3Var4.f) {
                                qj3Var4.f = true;
                                if (wja.c()) {
                                    onVar.d();
                                    qj3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    qj3Var4.e = 0.0f;
                                    qj3Var4.e(true);
                                    qj3Var4.g();
                                    xj3Var2.onTransitionAnimationStart(true, false);
                                    qj3Var4.h.addUpdateListener(new x79(qj3Var4, (byte) 9));
                                    qj3Var4.h.addListener(new ki8((Object) qj3Var4, (Object) xj3Var2, (byte) 11));
                                    qj3Var4.h.setDuration(250L);
                                    qj3Var4.h.setInterpolator(q53.f);
                                    qj3Var4.h.setStartDelay(wja.o() >= 2 ? 50L : 150L);
                                    qj3Var4.h.start();
                                } else {
                                    qj3Var4.e(true);
                                    xj3Var2.onTransitionAnimationStart(true, false);
                                    xj3Var2.onTransitionAnimationEnd(true, false);
                                    qj3Var4.e = 1.0f;
                                    qj3Var4.g();
                                    qj3Var4.d(false);
                                }
                            }
                            xj3Var2.setPreviewDelegate(new tj9(qj3Var4, (byte) 10));
                            WeakHashMap weakHashMap = pmc.a;
                            fmc.c(qj3Var4);
                        }
                    } else {
                        qj3Var3.a();
                    }
                    fk3 fk3Var8 = this.D0;
                    if (fk3Var8 != null) {
                        fk3Var8.S();
                    }
                }
            }
        }
    }

    public final void C5() {
        kj5 kj5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            u5();
            if (!this.R3 && k5 && (kj5Var = this.q0) != null) {
                kj5Var.w();
            }
            this.R3 = k5;
        }
        xr4 xr4Var = this.u0;
        if (xr4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            xr4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(ue6.M0(2131751311, null));
        } else {
            xr4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(ue6.M0(2131748013, null));
        }
    }

    @Override // y94
    public final void D(float f, int i) {
        r7 r7Var;
        if (i != 3 || (r7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (wja.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = nv6.d0(this.currentAccount).E;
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
                    ud4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                rja rjaVar = new rja(getParentActivity(), getResourceProvider());
                this.I2 = rjaVar;
                byte b = 11;
                rjaVar.setLayoutClickListener(new ci3(this, b));
                this.I2.setOnModeChangeListener(new di3(this, b));
                gj3 gj3Var = this.D1;
                rja rjaVar2 = this.I2;
                if (rjaVar2 == null) {
                    gj3Var.getClass();
                } else {
                    gj3Var.v2 = rjaVar2;
                    gj3Var.addView(rjaVar2, 0, vxe.e(-1, 48, 51));
                    gj3Var.V3 = false;
                    gj3Var.T();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (z3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    rja rjaVar3 = this.I2;
                    rjaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        rjaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        rja rjaVar4 = this.I2;
                        rjaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            rjaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(ue6.M0(z3() ? 2131754447 : 2131745177, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.o2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.q4) == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            int M = gl.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - gl.M(8.0f);
            int M2 = measuredHeight - gl.M(56.0f);
            int M3 = gl.M(this.L ? 81.0f : 0.0f) + gl.M(48.0f) + this.actionBar.getMeasuredHeight();
            mk3 mk3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((mk3Var == null || mk3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            bl3 bl3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((bl3Var == null || bl3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.A4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), gl.V1(this.b.e, sumHeightOfAllVisibleChild, gl.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.B4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, mb6.e(262144) ? 0.0f : -gl.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, mb6.e(262144) ? 0.0f : -gl.M(48.0f));
                }
                as3Var.g(z ? 2 : 1, this.z4);
            }
            z = true;
            as3Var.g(z ? 2 : 1, this.z4);
        }
        as3Var.e(this.y4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean D4(View view, int i, float f, tb9 tb9Var) {
        c2a c2aVar;
        c2a c2aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof xl3) && tb9Var.d(i) != 21) {
            if (!this.actionBar.C() && !gl.P1() && !this.n2 && (view instanceof tg3)) {
                tg3 tg3Var = (tg3) view;
                if (!getMessagesController().v2(tg3Var.getDialogId()) && !this.H3.c() && tg3Var.Z(f)) {
                    return c5(tg3Var);
                }
            }
            qj3 qj3Var = this.H3;
            if (qj3Var == null || !qj3Var.c()) {
                fk3 fk3Var = this.D0;
                char c = 1;
                if (fk3Var != null && tb9Var == (c2aVar2 = fk3Var.e0)) {
                    Object I = c2aVar2.I(i);
                    fk3 fk3Var2 = this.D0;
                    if (!fk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ue6.M0(2131752011, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, qq4.j(this.currentAccount, chat, false));
                            } else {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, ue6.M0(2131745616, null));
                            } else {
                                hdVar.U = ue6.a0("ClearSearchSingleUserAlertText", null, 2131752008, pw2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            hdVar.U = ue6.a0("ClearSearchSingleUserAlertText", null, 2131752008, pw2.m(0, X1.first_name, X1.last_name));
                            E = bh3.E(r14.id);
                        }
                        alertDialog$Builder.j(ue6.M0(2131752012, null), new u02((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            cub.X(textView, etb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    fk3Var = fk3Var2;
                }
                if (fk3Var == null || tb9Var != (c2aVar = fk3Var.e0)) {
                    Object J = ((jl3) tb9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
                                    A2(dialog.id, view);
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
                                y4c y4cVar = new y4c(bundle);
                                y4cVar.M0 = this;
                                presentFragment(y4cVar);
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
                        C4(view, i, tb9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof uz8) || c2aVar.N(i)) ? 0L : ((uz8) view).getDialogId();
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
        nj3 nj3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        nj3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - gl.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-gl.M(81.0f)) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-gl.M(81.0f))) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                nj3 nj3Var2 = this.F0;
                nj3Var2.setClipTop((int) (gl.m - nj3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(gl.m);
        this.actionBar.getTitlesContainer().setPivotX(gl.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-gl.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // cn4
    public final List E() {
        return Arrays.asList(new bn4(ue6.M0(2131751605, null)), new bn4(ue6.M0(2131752033, null), new wh3(this, (byte) 28)), new bn4(ue6.M0(2131751606, null), new wh3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return ue6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(ue6.M0(2131745616, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? bh3.k(i2, longValue) : bh3.r(i2, longValue));
            }
        }
        return ue6.a0(null, null, 2131745154, sb.toString());
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (dgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new i13((byte) 12));
        hx5 K = hx5.K(this, view);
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
                int i3 = etb.i6;
                Drawable Y = etb.Y(getThemedColor(i3), 0, 0);
                ytb M = cub.M(i3);
                atb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                cub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = dgc.h(intValue).f();
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.q(f);
                kk3 kk3Var = new kk3(this, getParentActivity(), z);
                linearLayout.addView(kk3Var, vxe.t(34, 34, 16, 12, 0, 0, 0));
                ne0 ne0Var = new ne0(getParentActivity());
                if (z) {
                    ne0Var.setScaleX(0.833f);
                    ne0Var.setScaleY(0.833f);
                }
                ne0Var.setRoundRadius(gl.M(16.0f));
                ne0Var.getImageReceiver().d = intValue;
                ne0Var.g(f, bc0Var);
                kk3Var.addView(ne0Var, vxe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                cub.X(textView, etb.j5, getResourceProvider());
                textView.setText(rgc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, vxe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, vxe.o(or7.F3, 48));
            }
        }
        ShapeDrawable b0 = etb.b0(gl.M(24.0f), getThemedColor(etb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
        K.E.set(-gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -gl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        ebb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        qj3 qj3Var = this.H3;
        if ((qj3Var != null && qj3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        vgb vgbVar = vgb.H2;
        int i = 0;
        if ((vgbVar != null && vgbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !F3() && v3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (F3()) {
            z2 = !v3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (v3 = v3()).g) != null && arrayList.size() > 0) || v3.I());
            z3 = v3().H();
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
                ofFloat.addUpdateListener(new me0(this, (byte) 4));
                this.K.addListener(new rh2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(q53.f);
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
                float q3 = z2 ? 0.0f : q3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat2;
                ofFloat2.addUpdateListener(new ek3(this, f, z2, q3));
                this.J.addListener(new wj3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(q53.f);
                this.J.start();
                return;
            }
            this.L = z2;
            nj3 nj3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            nj3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -gl.M(81.0f);
                W4(-q3());
            } else {
                W4(0.0f);
            }
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i >= xk3VarArr.length) {
                    break;
                }
                xk3 xk3Var = xk3VarArr[i];
                if (xk3Var != null) {
                    xk3Var.a.requestLayout();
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

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f) + gl.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? gl.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((t69) ((bc0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            yq5 yq5Var = new yq5(0, true, true);
            this.h4 = yq5Var;
            yq5Var.I = true;
            yq5Var.a = this;
            yq5Var.b = new jk3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(dgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = dgc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        j22 j22Var = this.h4.c;
        if (j22Var != null) {
            j22Var.O();
        }
        yq5 yq5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        yq5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new wh3(this, (byte) 5), new yh3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        lf7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3);
        mk3 mk3Var = this.A0;
        if (z && mk3Var.getVisibility() == 0) {
            z2 = true;
        }
        mk3Var.m(z3, z2);
    }

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !ae2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!rgc.w(X1)) {
            return false;
        }
        ArrayList l = fg7.s1(this.currentAccount).h4.l(-X1.id);
        return (l == null || l.isEmpty()) && fg7.s1(this.currentAccount).h4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            vx n = fg7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new o76(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                vgb D = vgb.D(getParentActivity(), this.currentAccount);
                D.y = new hj3(this);
                D.R(null);
                return;
            }
        }
        kj5 kj5Var2 = this.r0;
        if (kj5Var2 != null) {
            if (kj5Var2.W) {
                return;
            } else {
                gl.C2(kj5Var2);
            }
        }
        SpannableStringBuilder O2 = gl.O2(ue6.N0("StoriesPremiumHint2").replace('\n', ' '), etb.xj, 0, new hi3(this, (byte) 16), null);
        kj5 kj5Var3 = new kj5(getParentActivity(), 2);
        kj5Var3.r(8.0f);
        kj5Var3.d = 8000L;
        kj5Var3.j(true);
        kj5Var3.q(true);
        kj5Var3.h = gl.q.x - gl.M(148.0f);
        kj5Var3.u(O2);
        kj5Var3.o(1.0f, -40.0f);
        kj5Var3.i(getThemedColor(etb.wj));
        this.r0 = kj5Var3;
        kj5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, vxe.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = fg7.s5;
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
                fk3 fk3Var = this.D0;
                recyclerView = fk3Var != null ? fk3Var.b0 : null;
            } else {
                xk3[] xk3VarArr = this.f0;
                if (xk3VarArr != null) {
                    uk3 uk3Var = i6 < xk3VarArr.length ? xk3VarArr[i6].a : null;
                    if (uk3Var != null) {
                        r6 = xk3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = uk3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = fg7.s5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof tg3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            tg3 tg3Var = (tg3) childAt;
                            int i9 = fg7.s5;
                            if ((i & i4) != 0) {
                                tg3Var.a0(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                tg3Var.d0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (tg3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && gl.P1()) {
                                    i2 = i6;
                                    tg3Var.setDialogSelected(tg3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    tg3Var.d0(arrayList.contains(Long.valueOf(tg3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof agc)) {
                                    ((agc) childAt).i(i);
                                } else if (childAt instanceof uz8) {
                                    uz8 uz8Var = (uz8) childAt;
                                    uz8Var.z(i);
                                    if (arrayList != null) {
                                        uz8Var.x(arrayList.contains(Long.valueOf(uz8Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof ub9)) {
                                    ub9 ub9Var = (ub9) childAt;
                                    childCount = ub9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ub9Var.getChildAt(i3);
                                        if (childAt2 instanceof ej5) {
                                            ((ej5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof agc)) {
                        }
                        if (!this.U1) {
                            ub9 ub9Var2 = (ub9) childAt;
                            childCount = ub9Var2.getChildCount();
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
        int themedColor;
        do8 do8Var;
        cj3 cj3Var;
        c2a c2aVar;
        utb utbVar;
        fk3 fk3Var = this.D0;
        if (fk3Var != null && (c2aVar = fk3Var.e0) != null && (utbVar = c2aVar.l0) != null) {
            int childCount = utbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = utbVar.getChildAt(i);
                if (childAt instanceof ej5) {
                    ej5 ej5Var = (ej5) childAt;
                    bc0 bc0Var = ej5Var.c;
                    boolean D = bh3.D(ej5Var.f);
                    int i2 = ej5Var.h;
                    if (D) {
                        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(ej5Var.f));
                        ej5Var.e = X1;
                        bc0Var.q(X1);
                    } else {
                        bc0Var.p(fg7.s1(i2).M0(Long.valueOf(-ej5Var.f)));
                        ej5Var.e = null;
                    }
                    ej5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i3 >= xk3VarArr.length) {
                    break;
                }
                xk3 xk3Var = xk3VarArr[i3];
                if (xk3Var != null && (cj3Var = xk3Var.n) != null) {
                    cj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(etb.G8), true);
            this.actionBar.N(getThemedColor(etb.E8), false, true);
            this.actionBar.N(getThemedColor(etb.F8), true, true);
            this.actionBar.O(getThemedColor(etb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(etb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            tl tlVar = this.F3;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(themedColor2));
            }
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(themedColor2);
            }
        }
        xl3 xl3Var = this.O1;
        if (xl3Var != null) {
            etb.F1(xl3Var.getBackground(), etb.w0(null, etb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(etb.v8));
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.updateColors();
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            ul0 ul0Var = mk3Var.G0;
            if (ul0Var != null) {
                ul0Var.updateColors();
            }
            uo0 uo0Var = mk3Var.A0;
            if (uo0Var != null) {
                uo0Var.e();
            }
            mk3Var.invalidate();
        }
        sj4 sj4Var = this.c0;
        if (sj4Var != null) {
            sj4Var.updateColors();
        }
        fk3 fk3Var2 = this.D0;
        if (fk3Var2 != null && (do8Var = fk3Var2.s0) != null) {
            do8Var.c();
        }
        aoc aocVar = this.b0;
        if (aocVar != null) {
            aocVar.updateColors();
        }
        z0a z0aVar = this.a0;
        if (z0aVar != null) {
            z0aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = yn2.o(getThemedColor(etb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            sb sbVar = this.L0;
            if (!z) {
                sbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) sbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.updateColors();
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.updateColors();
        }
        int i4 = etb.d6;
        this.t4.a(getThemedColor(i4));
        bl3 bl3Var = this.L1;
        if (bl3Var != null) {
            bl3Var.updateColors();
        }
        al3 al3Var = this.M1;
        if (al3Var != null) {
            al3Var.setColor(etb.w0(null, i4, false));
        }
        ej3 ej3Var = this.J1;
        if (ej3Var != null) {
            ej3Var.updateColors();
        }
        ej3 ej3Var2 = this.H1;
        if (ej3Var2 != null) {
            ej3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            nj3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(etb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        lk3 lk3Var = this.Y;
        if (lk3Var != null) {
            lk3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            lf7 lf7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.E(null))) {
                lf7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (lf7Var == null) {
                return dialog.pinned;
            }
            if (lf7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(xk3 xk3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (xk3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(xk3Var)) {
                    return true;
                }
                lf7 s3 = s3(xk3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = fg7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (bh3.B(j) && (a1 = fg7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!s3.h.contains(Long.valueOf(j))) {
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
        gj3 gj3Var;
        if ((this.U0 <= 1 && ((gj3Var = this.D1) == null || gj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !bh3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ae2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ij.r0(this, ue6.M0(2131745025, null), ue6.M0(2131745017, null), null);
        return false;
    }

    public final void I2() {
        gl.e3(new wh3(this, (byte) 7), 300L);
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

    public final boolean I4(xk3 xk3Var) {
        if (xk3Var == null) {
            return false;
        }
        if (K3(xk3Var)) {
            return true;
        }
        lf7 s3 = s3(xk3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = fg7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(xk3 xk3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !xk3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            jp jpVar = xk3Var.b;
            if (i2 < f) {
                jpVar.z(-i);
                return true;
            }
            jpVar.z(r3 - i);
            return true;
        }
        int M = gl.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        jp jpVar2 = xk3Var.b;
        if (i3 < i4) {
            jpVar2.z(-i3);
            return true;
        }
        jpVar2.z(M - i3);
        return true;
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
        } else if (ae2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (gl.P1()) {
            getNotificationCenter().k(or7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!bh3.y(j)) {
            if (!bh3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131745311, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                hdVar.U = ue6.M0(2131743730, null);
            } else if (i3 != 0) {
                hdVar.U = ue6.M0(2131746890, null);
            } else {
                hdVar.U = ue6.M0(2131748850, null);
            }
            alertDialog$Builder.g(ue6.M0(2131747545, null), null);
            showDialog(hdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!ae2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = fg7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((ae2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = ue6.M0(2131745311, null);
        hd hdVar2 = alertDialog$Builder2.a;
        hdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            hdVar2.U = ue6.M0(2131743731, null);
        } else if (i4 == 2) {
            hdVar2.U = ue6.M0(2131746301, null);
        } else {
            hdVar2.U = ue6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(ue6.M0(2131747545, null), null);
        showDialog(hdVar2);
        return false;
    }

    public final boolean K3(xk3 xk3Var) {
        return xk3Var != null && I3(xk3Var.s);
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
        throw new UnsupportedOperationException("Method not decompiled: yk3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        np2 np2Var;
        TLRPC.ChatFull chatFull;
        bl3 bl3Var = this.L1;
        if (bl3Var == null || (np2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        bl3Var.j(np2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(ue6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void L3() {
        o21 o21Var = new o21(getParentActivity(), this.resourceProvider);
        o21Var.h(R.raw.email_check_inbox, new String[0]);
        o21Var.b.setText(ue6.M0(2131742356, null));
        h31.g(this, o21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, lf7 lf7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean K3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (lf7Var != null) {
            int i5 = lf7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            U4(true, true);
            I2();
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
        if (lf7Var != null) {
            LongSparseIntArray longSparseIntArray = lf7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(lf7Var);
            }
            K3 = true;
        } else {
            K3 = getMessagesController().K3(j, z, null, -1L);
        }
        if (K3) {
            if (z3) {
                if (this.T0 != 10) {
                    B3(false);
                }
                R4(true, false);
            } else {
                ArrayList o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= o3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) o3.get(i8)).id == j) {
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
                xk3 xk3Var = this.f0[0];
                zi3 zi3Var = xk3Var.c;
                if (xk3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                zi3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                gl.e3(new wh3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (getMessagesController().U1.get(r14.Y2) != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(xk3 xk3Var) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int K0 = xk3Var.c.K0();
        int M0 = xk3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null && mk3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            zc9 L = xk3Var.a.L(M0);
            boolean z5 = L != null && L.f == 11;
            this.d2 = z5;
            if (z5) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i2 = xk3Var.s;
        if (i2 == 7 || i2 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i3 = xk3Var.h;
            if (i3 >= 0 && i3 < T0.size()) {
                int i4 = ((lf7) T0.get(xk3Var.h)).g;
                int i5 = fg7.s5;
                if ((i4 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, xk3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().U1.get(1)))) {
                    boolean z6 = getMessagesController().U1.get(1);
                    boolean z7 = !z6;
                    z = (z6 && getMessagesController().V1.get(1)) ? false : true;
                    z2 = z7;
                    if (abs > 0 || M0 < o3(this.currentAccount, xk3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = xk3Var.s) == 7 || i == 8 || K3(xk3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z) {
                            gl.d3(new Runnable() { // from class: mi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    yk3 yk3Var = yk3.this;
                                    if (z3) {
                                        yk3Var.getMessagesController().d3(yk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        yk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z8 = getMessagesController().U1.get(this.Y2);
                    boolean z9 = !z8;
                    if (z8) {
                        if (getMessagesController().V1.get(this.Y2)) {
                            z4 = z9;
                            z3 = false;
                            if (z3) {
                            }
                            gl.d3(new Runnable() { // from class: mi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    yk3 yk3Var = yk3.this;
                                    if (z3) {
                                        yk3Var.getMessagesController().d3(yk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        yk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                    }
                    z4 = z9;
                    z3 = true;
                    if (z3) {
                    }
                    gl.d3(new Runnable() { // from class: mi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            yk3 yk3Var = yk3.this;
                            if (z3) {
                                yk3Var.getMessagesController().d3(yk3Var.Y2, -1, 100, z4, null);
                            }
                            if (z) {
                                yk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                            }
                        }
                    });
                }
            }
        }
        z = false;
        z2 = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        gl.d3(new Runnable() { // from class: mi3
            @Override // java.lang.Runnable
            public final void run() {
                yk3 yk3Var = yk3.this;
                if (z3) {
                    yk3Var.getMessagesController().d3(yk3Var.Y2, -1, 100, z4, null);
                }
                if (z) {
                    yk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                }
            }
        });
    }

    public final void M3(int i) {
        hdc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = cs0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            Bundle bundle = new Bundle();
            long B0 = z77.B0(z77Var.k);
            TLRPC.Message message = z77Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", z77.B0(message));
            } else {
                bundle.putLong("chat_id", -z77.B0(message));
            }
            bundle.putInt("message_id", z77Var.e1());
            ov1 ov1Var = new ov1(bundle);
            C3(ov1Var, z77Var);
            presentFragment(ov1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(etb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / or7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        Object obj;
        x1a x1aVar = this.D0.r0;
        if (i < x1aVar.a0 || i >= x1aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            hdc G = x1aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ue6.M0(2131754165, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.a0(null, null, 2131754164, "\"" + rgc.r(user) + "\"");
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.j(ue6.M0(2131746035, null), new r82((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        xk3[] xk3VarArr = this.f0;
        if (xk3VarArr != null && !this.U1) {
            for (xk3 xk3Var : xk3VarArr) {
                if (xk3Var.getVisibility() == 0) {
                    if (z) {
                        xi3 xi3Var = xk3Var.y;
                        xi3Var.D();
                        xi3Var.A = true;
                    }
                    xk3Var.b(z);
                    M2(xk3Var);
                }
            }
        }
        mk3 mk3Var = this.A0;
        if (mk3Var == null || mk3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void O2() {
        if (this.f0 == null) {
            return;
        }
        int F2 = F2();
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i >= xk3VarArr.length) {
                return;
            }
            xk3 xk3Var = xk3VarArr[i];
            if (xk3Var != null) {
                uk3 uk3Var = xk3Var.a;
                uk3Var.setPadding(0, uk3Var.g3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(xk3 xk3Var, View view, int i) {
        int i2;
        if (view instanceof m85) {
            return;
        }
        boolean z = view instanceof tg3;
        if (z) {
            tg3 tg3Var = (tg3) view;
            if (tg3Var.o2) {
                i5(tg3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, xk3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof xpb)) {
            xk3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = et2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            xf5 xf5Var = new xf5(l);
            xf5Var.Z = new aj3(this);
            presentFragment(xf5Var);
            return;
        }
        if ((view instanceof xl3) && ((i2 = xk3Var.s) == 7 || i2 == 8)) {
            hl3 hl3Var = (hl3) xk3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (hl3Var == null || hl3Var.a != 17) ? null : hl3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                lf7 lf7Var = getMessagesController().N[xk3Var.s - 7];
                if (lf7Var != null) {
                    int i5 = lf7Var.a;
                    op4 op4Var = new op4(this, false);
                    op4Var.P1 = -1;
                    op4Var.T1 = "";
                    op4Var.U1 = new ArrayList();
                    op4Var.W1 = "";
                    op4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    op4Var.Z1 = arrayList;
                    op4Var.q2 = -1;
                    op4Var.t2 = -5;
                    op4Var.P1 = i5;
                    op4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    op4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((lf7) arrayList2.get(i4)).a == i5) {
                                op4Var.T1 = ((lf7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    op4Var.V0();
                    showDialog(op4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((tg3) view).Z1;
            gl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, xk3Var.d);
    }

    public final void O4(xk3 xk3Var) {
        int i;
        if (xk3Var.getVisibility() != 0) {
            return;
        }
        int i2 = xk3Var.d.w;
        if (xk3Var.s == 0 && y3() && xk3Var.a.getChildCount() == 0 && xk3Var.w == 2) {
            ((a86) xk3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        xk3Var.d.getClass();
        xk3Var.d.Q();
        int b = xk3Var.d.b();
        if (b == 1 && i2 == 1 && xk3Var.d.d(0) == 5) {
            xk3Var.b(true);
        } else {
            xk3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                xk3Var.E.b(i2);
            }
        }
        try {
            xk3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? xk3Var.x : null);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        M2(xk3Var);
    }

    public final void P2() {
        bb2 bb2Var = this.A1;
        if (bb2Var != null) {
            bb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        }
    }

    public final void P3() {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(et2.l("destroyAfterSelect", true)));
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
                arrayList2.add(ui7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void P4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -r3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(q53.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        xk3 xk3Var;
        float p3 = p3(true);
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            boolean z = mk3Var.getAlpha() != p3;
            float S1 = gl.S1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (xk3Var = this.f0[0]) != null) {
                xk3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        fg7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        bi4 bi4Var;
        mk3 mk3Var = this.A0;
        if (mk3Var == null) {
            s5(true, true);
            mk3Var = this.A0;
            if (mk3Var == null) {
                return;
            }
        }
        int tabsCount = mk3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((lf7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        mk3 mk3Var2 = this.A0;
        if (tabsCount < 0) {
            mk3Var2.getClass();
        } else if (tabsCount < mk3Var2.getTabsCount()) {
            bi4Var = (bi4) mk3Var2.h.get(tabsCount);
            if (bi4Var != null) {
                mk3 mk3Var3 = this.A0;
                ArrayList arrayList = mk3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                mk3Var3.i((bi4) m00.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            xk3[] xk3VarArr = this.f0;
            if (xk3VarArr == null || xk3VarArr.length <= 0 || xk3VarArr[0].h != bi4Var.a) {
                this.A0.i(bi4Var, tabsCount);
                return;
            }
            return;
        }
        bi4Var = null;
        if (bi4Var != null) {
        }
    }

    public final void R2() {
        float f = this.n.e;
        float S1 = gl.S1(0.2f, 1.0f, f);
        ij3 ij3Var = this.E1;
        if (ij3Var != null) {
            ij3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        bb2 bb2Var = this.A1;
        if (bb2Var != null) {
            bb2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void R3(hd[] hdVarArr) {
        jq2.e(hdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        qj3 qj3Var = this.H3;
        if (qj3Var == null || !qj3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -gl.M(81.0f);
            xk3[] xk3VarArr = this.f0;
            if (!z) {
                xk3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                kz6 kz6Var = xk3VarArr[0].r;
                kz6Var.b = 1;
                kz6Var.o(i, i2, false, false);
                P4();
            }
        }
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float t3 = 1.0f - t3();
        xr4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final void S3(hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (tLObject == null) {
            ij.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(or7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        ht htVar = new ht((Object) this, j, (byte) 14);
        Pattern pattern = ij.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = dgc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            cub.X(textView, etb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ue6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.s(gl.M(12.0f));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(20.0f));
            frameLayout.addView(ne0Var, vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            nf4.x(textView2, etb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((ue6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(ue6.M0(2131748991, null));
            boolean z = ue6.a0;
            frameLayout.addView(textView2, vxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                bc0Var.p(chat);
                ne0Var.g(chat, bc0Var);
            } else if (rgc.B(user)) {
                bc0Var.p = 0.8f;
                bc0Var.f(12);
                ne0Var.n(null, null, bc0Var, user);
            } else if (user.id == e2) {
                bc0Var.p = 0.8f;
                bc0Var.f(1);
                ne0Var.n(null, null, bc0Var, user);
            } else {
                bc0Var.p = 1.0f;
                bc0Var.q(user);
                ne0Var.g(user, bc0Var);
            }
            textView.setText(gl.T2(str));
            alertDialog$Builder.j(ue6.M0(2131749011, null), new m0(htVar, (byte) 10));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        n1a n1aVar = this.Z;
        if (n1aVar != null) {
            n1aVar.b(true);
        }
        lk3 lk3Var = this.Y;
        if (lk3Var != null) {
            lk3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        xr4.d(this.h0, psb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        a3();
        S2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void T4(float f) {
        this.d0 = f;
        for (xk3 xk3Var : this.f0) {
            uk3 uk3Var = xk3Var.a;
            for (int i = 0; i < uk3Var.getChildCount(); i++) {
                View childAt = uk3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= xk3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        xr4.d(this.g0, psb.C(wja.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        getMessagesController().h5(null);
        N4(false);
    }

    public final void U4(boolean z, boolean z2) {
        if (this.f0 == null || this.U1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.T1 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        xk3 xk3Var = this.f0[0];
        xk3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = xk3Var.a.e0();
        xk3[] xk3VarArr = this.f0;
        if (e0) {
            xk3VarArr[0].a.post(new wh3(this, b));
        } else {
            xk3VarArr[0].d.f();
        }
    }

    public final void V2() {
        xr4.d(this.k0, psb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            nj3Var.invalidate();
        }
    }

    public final void V3(int i, hx5 hx5Var) {
        if (this.currentAccount != i) {
            hx5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            sk3 sk3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            gj3 gj3Var = this.D1;
            CharSequence fieldText = gj3Var != null ? gj3Var.getFieldText() : null;
            launchActivity.N0(i);
            yk3 yk3Var = new yk3(this.arguments);
            yk3Var.E2 = sk3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    yk3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        yk3Var.H2 = null;
                    } else {
                        yk3Var.H2 = charSequence;
                        yk3Var.G2 = null;
                        yk3Var.F2 = null;
                        if (yk3Var.D1 != null) {
                            yk3Var.D2(fieldText);
                        } else {
                            yk3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                yk3Var.F2 = null;
            } else {
                yk3Var.F2 = arrayList;
                yk3Var.G2 = null;
                yk3Var.O2 = false;
                if (yk3Var.D1 != null) {
                    yk3Var.D2(fieldText);
                } else {
                    yk3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(yk3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        xk3 xk3Var;
        if (wja.o() <= 1 || !mb6.e(32768)) {
            return;
        }
        xk3[] xk3VarArr = this.f0;
        if (z) {
            if (xk3VarArr != null && (xk3Var = xk3VarArr[0]) != null) {
                xk3Var.setLayerType(2, null);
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
        if (xk3VarArr != null) {
            int i = 0;
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i >= xk3VarArr2.length) {
                    break;
                }
                xk3 xk3Var2 = xk3VarArr2[i];
                if (xk3Var2 != null) {
                    xk3Var2.setLayerType(0, null);
                    xk3Var2.setClipChildren(true);
                    xk3Var2.setClipToPadding(true);
                    xk3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            nj3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    public final void W2() {
        xr4.d(this.m0, psb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void W3() {
        fg7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        xk3[] xk3VarArr = this.f0;
        if (xk3VarArr != null) {
            int paddingTop = xk3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        h31 h31Var = this.q3;
        if (h31Var != null) {
            h31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            ym ymVar = this.G3;
            float f2 = (int) f;
            float f3 = ymVar.f;
            ymVar.h = f2;
            ymVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(bze.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, km6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        qj3 qj3Var;
        sb sbVar;
        mk3 mk3Var;
        if (!this.s3 && (((qj3Var = this.H3) == null || !qj3Var.c()) && (((sbVar = this.L0) == null || sbVar.getVisibility() != 0) && ((mk3Var = this.A0) == null || !mk3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                mk3 mk3Var2 = this.A0;
                boolean z2 = mk3Var2 == null || mk3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                mk3 mk3Var3 = this.A0;
                boolean z3 = mk3Var3 == null || mk3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                wja.m(this.currentAccount);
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
        sb sbVar;
        boolean z = !this.l2 && ((sbVar = this.L0) == null || sbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        eo3 eo3Var = this.K3;
        if (eo3Var != null) {
            ((lm6) eo3Var.b).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            fg7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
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
        if (wja.o() != 0) {
            mb6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        xr4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            K4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().j0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        fg7 messagesController = getMessagesController();
        messagesController.j0 = false;
        messagesController.getNotificationCenter().k(or7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || o3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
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
            D2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void Z2() {
        String M0 = ue6.M0(t3() > 0.5f ? 2131745421 : 2131745528, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        A3(false);
        if (i == 103 && ae2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ae2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.Y2) != 0 && o3(this.currentAccount, this.f0[0].s, i4, false).size() == 1) {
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
            I2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView w3 = w3();
        if (w3 != null) {
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: ki3
                @Override // java.lang.Runnable
                public final void run() {
                    yk3.this.J4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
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
        if (wja.o() <= 0) {
            boolean z = r11.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (wja.o() > 1 && mb6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-gl.M(40.0f));
                nj3 nj3Var = this.F0;
                if (nj3Var != null) {
                    nj3Var.setTranslationX(f2);
                }
                lk3 lk3Var = this.Y;
                if (lk3Var != null) {
                    lk3Var.setTranslationX(f2);
                }
                qj3 qj3Var = this.H3;
                if (qj3Var == null || qj3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -gl.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            nj3 nj3Var2 = this.F0;
            if (nj3Var2 != null) {
                nj3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            lk3 lk3Var2 = this.Y;
            if (lk3Var2 != null) {
                lk3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            qj3 qj3Var2 = this.H3;
            if (qj3Var2 == null || qj3Var2.getFragmentView() == null) {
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
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - bze.a(((-this.O) - r3()) / gl.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", dgc.h(this.currentAccount).e());
        presentFragment(new ov1(bundle));
    }

    public final void a5(xk3 xk3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            xk3Var.a.setViewsOffset(f);
            xk3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= gl.M(90.0f) || this.V) {
                return;
            }
            nj3 nj3Var = this.F0;
            ValueAnimator valueAnimator = nj3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                nj3Var.i(nj3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new hi3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.Zk));
        hashSet.add(Integer.valueOf(etb.Yk));
        hashSet.add(Integer.valueOf(etb.dl));
        hashSet.add(Integer.valueOf(etb.cl));
        hashSet.add(Integer.valueOf(etb.bl));
        hashSet.add(Integer.valueOf(etb.al));
        hashSet.add(Integer.valueOf(etb.Ti));
        hashSet.add(Integer.valueOf(etb.g8));
        hashSet.add(Integer.valueOf(etb.Ne));
        hashSet.add(Integer.valueOf(etb.Jj));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.Me));
        hashSet.add(Integer.valueOf(etb.Le));
        hashSet.add(Integer.valueOf(etb.Ke));
        hashSet.add(Integer.valueOf(etb.Je));
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.xj));
        hashSet.add(Integer.valueOf(etb.T8));
        hashSet.add(Integer.valueOf(etb.f9));
        hashSet.add(Integer.valueOf(etb.W8));
        hashSet.add(Integer.valueOf(etb.V8));
        hashSet.add(Integer.valueOf(etb.U8));
        hashSet.add(Integer.valueOf(etb.S9));
        hashSet.add(Integer.valueOf(etb.R9));
        hashSet.add(Integer.valueOf(etb.g9));
        hashSet.add(Integer.valueOf(etb.m9));
        hashSet.add(Integer.valueOf(etb.Zl));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.e9));
        hashSet.add(Integer.valueOf(etb.d9));
        hashSet.add(Integer.valueOf(etb.c9));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.M7));
        hashSet.add(Integer.valueOf(etb.N7));
        hashSet.add(Integer.valueOf(etb.h9));
        hashSet.add(Integer.valueOf(etb.n9));
        hashSet.add(Integer.valueOf(etb.l9));
        hashSet.add(Integer.valueOf(etb.Y8));
        hashSet.add(Integer.valueOf(etb.o9));
        hashSet.add(Integer.valueOf(etb.j9));
        hashSet.add(Integer.valueOf(etb.k9));
        hashSet.add(Integer.valueOf(etb.L7));
        hashSet.add(Integer.valueOf(etb.b8));
        hashSet.add(Integer.valueOf(etb.a8));
        hashSet.add(Integer.valueOf(etb.Z7));
        hashSet.add(Integer.valueOf(etb.Y7));
        hashSet.add(Integer.valueOf(etb.X7));
        hashSet.add(Integer.valueOf(etb.W7));
        hashSet.add(Integer.valueOf(etb.V7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.K7));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.p6));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.k7));
        hashSet.add(Integer.valueOf(etb.qk));
        hashSet.add(Integer.valueOf(etb.Z5));
        hashSet.add(Integer.valueOf(etb.B9));
        hashSet.add(Integer.valueOf(etb.z9));
        hashSet.add(Integer.valueOf(etb.A9));
        hashSet.add(Integer.valueOf(etb.y9));
        hashSet.add(Integer.valueOf(etb.x9));
        hashSet.add(Integer.valueOf(etb.w9));
        hashSet.add(Integer.valueOf(etb.v9));
        hashSet.add(Integer.valueOf(etb.u9));
        hashSet.add(Integer.valueOf(etb.t9));
        hashSet.add(Integer.valueOf(etb.s9));
        hashSet.add(Integer.valueOf(etb.r9));
        hashSet.add(Integer.valueOf(etb.q9));
        hashSet.add(Integer.valueOf(etb.p9));
        hashSet.add(Integer.valueOf(etb.i9));
        hashSet.add(Integer.valueOf(etb.Z8));
        hashSet.add(Integer.valueOf(etb.X8));
        hashSet.add(Integer.valueOf(etb.b9));
        hashSet.add(Integer.valueOf(etb.a9));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.U9));
        hashSet.add(Integer.valueOf(etb.T9));
        hashSet.add(Integer.valueOf(etb.yi));
        hashSet.add(Integer.valueOf(etb.I5));
        hashSet.add(Integer.valueOf(etb.E8));
        hashSet.add(Integer.valueOf(etb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float S1 = gl.S1(0.98f, 1.0f, f);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        aoc aocVar = this.b0;
        qm0 qm0Var = this.s;
        if (aocVar != null) {
            float f2 = 1.0f - qm0Var.e;
            aocVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        sj4 sj4Var = this.c0;
        if (sj4Var != null) {
            float f3 = qm0Var.e;
            sj4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        nv6 d0 = nv6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new bb7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        xr xrVar = new xr(getParentActivity(), this.currentAccount, getResourceProvider(), new bi3(this, r1, (byte) 1), new ie3(r1, (byte) 2));
        yx0 i = zo8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = xrVar;
        i.S0 = (byte) 49;
        i.show();
        yx0[] yx0VarArr = {i};
        i.I(etb.h5);
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = gl.n;
        int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(this.a) + (this.b0 != null ? gl.M(50.0f) : 0);
        bl3 bl3Var = this.L1;
        int c = measuredHeight + (bl3Var != null ? (int) bl3Var.c(gl.M(7.0f)) : 0);
        fk3 fk3Var = this.D0;
        SparseArray sparseArray = fk3Var.h;
        fk3Var.X0 = c;
        fk3Var.Y0 = i;
        c1a c1aVar = fk3Var.b0;
        if (z) {
            c1aVar.w1(0, c, 0, i);
        } else {
            c1aVar.setPadding(0, c, 0, i);
        }
        fk3Var.P0.j(fk3Var.X0, fk3Var.Y0, z);
        w1a w1aVar = fk3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w1aVar.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        int i3 = fk3Var.X0;
        if (i2 != i3 || marginLayoutParams.bottomMargin != fk3Var.Y0) {
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = fk3Var.Y0;
            w1aVar.requestLayout();
        }
        j2a.Q(fk3Var.i0, fk3Var.l0, fk3Var.X0, fk3Var.Y0, z);
        j2a.Q(fk3Var.n0, fk3Var.q0, fk3Var.X0, fk3Var.Y0, z);
        j2a.Q(fk3Var.u0, fk3Var.x0, fk3Var.X0, fk3Var.Y0, z);
        do8 do8Var = fk3Var.s0;
        int i4 = fk3Var.X0;
        int i5 = fk3Var.Y0;
        do8Var.setClipToPadding(false);
        vec vecVar = do8Var.c;
        do8Var.K = z;
        do8Var.setPadding(0, i4, 0, i5);
        if (z) {
            vecVar.w1(0, i4, 0, i5);
        } else {
            vecVar.setPadding(0, i4, 0, i5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) vecVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i4;
        marginLayoutParams2.bottomMargin = -i5;
        do8Var.K = false;
        v0a v0aVar = fk3Var.J0;
        if (v0aVar != null) {
            v0aVar.b(fk3Var.X0, fk3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) sparseArray.valueAt(i6);
            if (view instanceof zi4) {
                ((zi4) view).j(fk3Var.X0, fk3Var.Y0, z);
            }
        }
        for (int i7 = 0; i7 < fk3Var.getChildCount(); i7++) {
            if (fk3Var.getChildAt(i7) instanceof zi4) {
                ((zi4) fk3Var.getChildAt(i7)).j(fk3Var.X0, fk3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new qn0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean c5(tg3 tg3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        yk3 yk3Var;
        char c;
        long j3;
        lf7 lf7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        yk3 yk3Var2;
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
        yj3 yj3Var;
        a8 a8Var;
        boolean z6;
        final yk3 yk3Var3 = this;
        int i9 = or7.s;
        boolean Y = ae2.Y(tg3Var.h2);
        byte b2 = 0;
        if (!tg3Var.V()) {
            long dialogId = tg3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = tg3Var.getMessageId();
            if (!bh3.B(dialogId)) {
                if (bh3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (yk3Var3.a3 == 0 || ((b = jq2.b(yk3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = yk3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z7 = yk3Var3.a3 == j && yk3Var3.getMessagesController().l4.Q0.f && yk3Var3.getMessagesController().L0 && yk3Var3.getMessagesController().G0 != null && yk3Var3.getMessagesController().G0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(yk3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    yj3 yj3Var2 = new yj3(yk3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(yk3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    yj3Var2.addView(linearLayout3);
                    int size = yk3Var3.getMessagesController().G0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final lf7 lf7Var2 = (lf7) yk3Var3.getMessagesController().G0.get(i10);
                        if (lf7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = lf7Var2.a(k5.a(yk3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = bj4.y0(yk3Var3, lf7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, yk3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = lf7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable A5 = z77.A5(yw3.m(str, paint.getFontMetricsInt(), false, null, 0), lf7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(lf7Var2.n ? 26 : 0);
                            a8Var3.j(A5, 0, new pp4(yk3Var3.getParentActivity(), R.drawable.msg_folders, lf7Var2.m));
                            a8Var3.getTextView().setEmojiColor(yk3Var3.getThemedColor(etb.Fi));
                            a8Var3.setMinimumWidth(or7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            yj3Var = yj3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: qi3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    lf7 lf7Var3 = lf7Var2;
                                    LongSparseIntArray longSparseIntArray = lf7Var3.j;
                                    yk3 yk3Var4 = yk3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        lf7Var3.h.remove(Long.valueOf(j7));
                                        lf7Var3.i.add(Long.valueOf(j7));
                                        lh4.z0(lf7Var3, lf7Var3.g, lf7Var3.b, lf7Var3.c, lf7Var3.n, lf7Var3.m, lf7Var3.h, lf7Var3.i, longSparseIntArray, false, false, true, true, false, yk3Var4, null);
                                        yk3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), lf7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                lf7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            lf7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            lh4.z0(lf7Var3, lf7Var3.g, lf7Var3.b, lf7Var3.c, lf7Var3.n, lf7Var3.m, lf7Var3.h, lf7Var3.i, longSparseIntArray, false, false, true, true, false, yk3Var4, null);
                                            lf7Var3 = lf7Var3;
                                        }
                                        yk3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), lf7Var3, null, null);
                                    }
                                    yk3Var4.A3(true);
                                    yk3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            yk3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            yj3Var2 = yj3Var;
                            a8Var2 = a8Var;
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
                        a8Var = a8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        yj3Var = yj3Var2;
                        z6 = z7;
                        dialogId = j5;
                        yk3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        yj3Var2 = yj3Var;
                        a8Var2 = a8Var;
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
                    a8 a8Var4 = a8Var2;
                    i = 8;
                    yj3 yj3Var3 = yj3Var2;
                    if (a8Var4 != null) {
                        a8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(etb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(ue6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(or7.p2);
                        a8Var5.setOnClickListener(new ri3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, vxe.o(-1, 8));
                        linearLayout2.addView(yj3Var3);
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
                    a8 a8Var6 = new a8(getParentActivity(), true, false);
                    a8Var6.j(ue6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(or7.p2);
                    a8Var6.setOnClickListener(new pf3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new ku2(objArr3, (byte) 25));
                }
                if (z) {
                    yk3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (tg3Var.getHasUnread()) {
                        a8Var7.j(ue6.M0(2131748424, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(ue6.M0(2131748423, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(or7.p2);
                    yk3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new cg(yk3Var, tg3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
                int i11 = yk3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!yk3Var.actionBar.C() || yk3Var.actionBar.E(null));
                if (z8) {
                    j3 = dialogId;
                    lf7Var = yk3Var.getMessagesController().N[yk3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    lf7Var = null;
                }
                if (yk3Var.H3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = yk3Var.getMessagesController().W0(yk3Var.Y2);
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
                            if (!yk3Var.H3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!yk3Var.getMessagesController().G2(dialog2.id, false)) {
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
                                if (bh3.B(dialog2.id)) {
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
                    if (dialog == null || yk3Var.H3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = bh3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (lf7Var == null || !lf7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || lf7Var == null) ? (yk3Var.Y2 == 0 && lf7Var == null) ? yk3Var.getUserConfig().p() ? yk3Var.getMessagesController().l4.h1.f() : yk3Var.getMessagesController().l4.g1.f() : yk3Var.getUserConfig().p() ? yk3Var.getMessagesController().e3 : yk3Var.getMessagesController().d3 : 100 - lf7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(yk3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (yk3Var.H3(dialog)) {
                        a8Var8.j(ue6.M0(2131743486, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(ue6.M0(2131746959, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(or7.p2);
                    long j7 = j3;
                    jo0 jo0Var = new jo0(yk3Var, lf7Var, dialog, j7, (byte) 2);
                    yk3Var2 = yk3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(jo0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    yk3Var2 = yk3Var;
                    j4 = j3;
                }
                if (bh3.D(j4) && rgc.D(yk3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(yk3Var2.getParentActivity(), false, false);
                    if (yk3Var2.getMessagesController().p2(j4, 0L, null)) {
                        a8Var9.j(ue6.M0(2131743491, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(ue6.M0(2131748057, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(or7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new xy(yk3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (yk3Var2.p2 != null) {
                        yk3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    yk3Var2.M4();
                    yk3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    yk3 yk3Var4 = new yk3(bundle2);
                    Point point = gl.q;
                    if (point.x > point.y) {
                        objArr[0] = yk3Var4;
                        yk3Var2.presentFragmentAsPreview(yk3Var4);
                        return false;
                    }
                    objArr[0] = yk3Var4;
                    yk3Var2.presentFragmentAsPreviewWithMenu(yk3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(yk3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(yk3Var2.getThemedColor(etb.p7));
                int i16 = etb.q7;
                a8Var10.setTextColor(yk3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(ue6.M0(2131751555, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(or7.p2);
                a8Var10.setOnClickListener(new pf3(yk3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!yk3Var2.getMessagesController().C(bundle, yk3Var2, null, null)) {
                    return false;
                }
                if (yk3Var2.p2 != null) {
                    yk3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                yk3Var2.M4();
                yk3Var2.parentLayout.setHighlightActionButtons(true);
                ov1 ov1Var = new ov1(bundle);
                Point point2 = gl.q;
                if (point2.x > point2.y) {
                    objArr[0] = ov1Var;
                    yk3Var2.presentFragmentAsPreview(ov1Var);
                    return true;
                }
                objArr[0] = ov1Var;
                yk3Var2.presentFragmentAsPreviewWithMenu(ov1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                ov1Var.ia = true;
                try {
                    ov1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (tg3Var.getCurrentDialogFolderId() == 1) {
            B4(tg3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        mk3 mk3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (mk3Var = this.A0) == null || mk3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        fk3 fk3Var = this.D0;
        if (fk3Var == null) {
            return true;
        }
        fk3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        h20 h20Var = new h20(this, context, this.resourceProvider, (byte) 1);
        h20Var.setAllowOverlayTitle(true);
        h20Var.H0 = true;
        if (h20Var.G0 == null) {
            b6 b6Var = new b6(h20Var.getContext(), (byte) 0);
            h20Var.G0 = b6Var;
            h20Var.addView(b6Var);
        }
        cub.l(h20Var, 3, etb.t8, getResourceProvider());
        cub.a(h20Var, etb.z8, getResourceProvider(), true);
        cub.l(h20Var, 1, etb.v8, getResourceProvider());
        cub.b(h20Var, etb.y8, getResourceProvider(), true);
        if (h20Var.A1 == null) {
            c6 c6Var = new c6(h20Var, h20Var.getContext(), h20Var.K0, h20Var.P0);
            h20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            h20Var.addView(h20Var.A1);
        }
        h20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(gl.M(4.0f));
        h20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-gl.M(3.0f));
        if (!this.inPreviewMode && (!gl.P1() || this.Y2 == 0 || F3())) {
            return h20Var;
        }
        h20Var.setOccupyStatusBar(false);
        return h20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d86  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c57  */
    /* JADX WARN: Type inference failed for: r0v100, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r0v178, types: [ub9, uk3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [bb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v12, types: [ub9, uk3] */
    /* JADX WARN: Type inference failed for: r12v13, types: [ub9, uk3] */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.recyclerview.widget.RecyclerView, uk3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v281, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [wl0] */
    /* JADX WARN: Type inference failed for: r9v40, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        byte b;
        float f2;
        float f3;
        ov1 ov1Var;
        mk3 mk3Var;
        lk3 lk3Var;
        lk3 lk3Var2;
        bl3 bl3Var;
        sk3 sk3Var;
        int i;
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
        gl.d3(new lg1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 x = this.actionBar.x();
        x.setTranslationX(-gl.M(5.0f));
        r7 a = x.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new ci3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = etb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = etb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.n0 = r7Var;
            r7Var.setText(ue6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                cub.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            cub.R(r7Var2, r7Var2.getBackground(), null, cub.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new ci3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new v19(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(ue6.L0(2131748348), 0, this.o0);
            this.p0.setContentDescription(ue6.L0(2131746315));
            r7 a2 = x.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(ue6.L0(2131754808));
            ?? d = x.d(3, new ColorDrawable(0));
            this.h0 = d;
            vr3 vr3Var = new vr3(context2, this.currentAccount);
            this.i0 = vr3Var;
            d.addView(vr3Var);
            this.h0.setContentDescription(ue6.L0(2131751300));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        lk3 lk3Var3 = new lk3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = lk3Var3;
        lk3Var3.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = x.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            gl.C2(a3);
            this.m0.setOnClickListener(new ci3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new hi3(this, b6));
        this.Y.r.setOnFocusChangeListener(new ft0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        n1a n1aVar = new n1a(r3, new b20(this, b7));
        this.Z = n1aVar;
        r3.addTextChangedListener(n1aVar);
        this.Y.setSearchFiltersListener(new ck3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = x.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(ue6.L0(2131754834));
            this.l0.setOnClickListener(new ci3(this, (byte) 9));
            this.l0.setOnLongClickListener(new gi3(this, b5));
        }
        this.k0.setSearchFieldHint(ue6.L0(2131745551));
        this.k0.setContentDescription(ue6.L0(2131745551));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(ue6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(ue6.L0(2131745966));
            } else if (this.P0) {
                this.actionBar.setTitle(ue6.L0(2131746143));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(ue6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(ue6.L0(2131745383));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(ue6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(ue6.L0(2131745384));
                        } else {
                            this.actionBar.setTitle(ue6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(ue6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(ue6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(ue6.L0(2131752094));
                        } else {
                            aVar.setTitle(ue6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(ue6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(ue6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(ue6.L0(2131752082));
                    } else {
                        aVar2.setTitle(ue6.L0(2131745384));
                    }
                }
            }
            cub.h(etb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                qd0 qd0Var = new qd0(false);
                this.g1 = qd0Var;
                r4.setBackButtonDrawable(qd0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(ue6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(bh3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(gl.M(28.0f));
                this.e3 = new bc0(this.b3);
                ne0 ne0Var = new ne0(getContext());
                this.d3 = ne0Var;
                ne0Var.setRoundRadius(gl.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, vxe.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                tl tlVar = new tl(gl.M(26.0f), null);
                this.F3 = tlVar;
                tlVar.a = true;
                Drawable e = m00.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, gl.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + gl.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(etb.Xl);
                this.C4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(dgc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new hi3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            mk3 mk3Var2 = new mk3(this, context2, this.resourceProvider);
            this.A0 = mk3Var2;
            mk3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new pk3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && dgc.c() > 1) {
            this.F1 = x.g(11, 0, gl.M(56.0f));
            bc0 bc0Var = new bc0();
            bc0Var.s(gl.M(12.0f));
            ne0 ne0Var2 = new ne0(context2);
            ne0Var2.setRoundRadius(gl.M(18.0f));
            this.F1.addView(ne0Var2, vxe.e(36, 36, 17));
            this.F1.setOnClickListener(new ci3(this, b7));
            this.F1.setOnLongClickListener(new gi3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            bc0Var.q(f4);
            ImageReceiver imageReceiver = ne0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            ne0Var2.k(iq5.m(i7, 1, f4), "50_50", iq5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? bc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 12));
        rk3 rk3Var = new rk3(this, context2);
        this.fragmentView = rk3Var;
        this.y4 = new pi3(this, rk3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new xk3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 24;
            if (i9 >= i8) {
                break;
            }
            xk3 xk3Var = new xk3(this, context2);
            rk3Var.addView(xk3Var, vxe.c(-1.0f, -1));
            xk3Var.s = this.T0;
            this.f0[i9] = xk3Var;
            rm4 rm4Var = new rm4(context2);
            xk3Var.x = rm4Var;
            rm4Var.setViewType(7);
            xk3Var.x.setVisibility(b3);
            xk3Var.addView(xk3Var.x, vxe.e(-2, -2, i6));
            uk3 uk3Var = new uk3(this, context2, xk3Var);
            xk3Var.a = uk3Var;
            this.glassEngine.b(uk3Var);
            uk3 uk3Var2 = xk3Var.a;
            xk3Var.b = new jp(uk3Var2);
            uk3Var2.setAllowStopHeaveOperations(true);
            xk3Var.a.setAccessibilityEnabled(r11);
            xk3Var.a.v1(r11, true);
            xk3Var.a.setClipToPadding(r11);
            xk3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                cub.h(etb.a7, getResourceProvider(), xk3Var.a);
            }
            xk3Var.y = new xi3(xk3Var.a, xk3Var);
            xk3Var.a.setVerticalScrollBarEnabled(true);
            xk3Var.a.setInstantClick(true);
            zi3 zi3Var = new zi3(this, xk3Var);
            xk3Var.c = zi3Var;
            zi3Var.i1(1);
            xk3Var.a.setLayoutManager(xk3Var.c);
            xk3Var.a.setVerticalScrollbarPosition(ue6.a0 ? 1 : 2);
            xk3Var.addView(xk3Var.a, vxe.c(-1.0f, -1));
            xk3Var.a.setOnItemClickListener(new r82((Object) this, (Object) xk3Var, (byte) 25));
            xk3Var.a.setOnItemLongClickListener(new ni2(this, xk3Var, r11, b8));
            xk3Var.f = new wk3(this, xk3Var);
            xk3Var.E = new ya9(xk3Var.a, r11);
            nx5 nx5Var = new nx5(xk3Var.f);
            xk3Var.e = nx5Var;
            nx5Var.h(xk3Var.a);
            xk3Var.a.setOnScrollListener(new bj3(this, xk3Var, rk3Var));
            xk3Var.w = wja.m1 ? (byte) 2 : r11;
            if (xk3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                xk3Var.n = new cj3(ue6.L0(2131754715), ue6.L0(2131754717), xk3Var);
                boolean y3 = y3();
                cj3 cj3Var = xk3Var.n;
                if (y3) {
                    cj3Var.g();
                } else {
                    cj3Var.b();
                }
                xk3Var.n.X = xk3Var.w != 0;
            }
            rk3 rk3Var2 = rk3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            dj3 dj3Var = new dj3(this, this, context, xk3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, xk3Var);
            context2 = context;
            xk3Var.d = dj3Var;
            dj3Var.L = xk3Var.a;
            dj3Var.R = this.v2;
            if (xk3Var.s == 3) {
                dj3Var.n = getMessagesController().k5() && (sk3Var = this.E2) != null && sk3Var.F();
            }
            if (gl.P1()) {
                long j = this.r2.a;
                if (j != 0) {
                    xk3Var.d.s = j;
                }
            }
            dj3 dj3Var2 = xk3Var.d;
            dj3Var2.M = xk3Var.n;
            xk3Var.a.setAdapter(dj3Var2);
            xk3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? xk3Var.x : null);
            kz6 kz6Var = new kz6(xk3Var.a, xk3Var.c);
            xk3Var.r = kz6Var;
            kz6Var.c = true;
            kz6Var.d = true;
            kz6Var.n = new di3(this, b9);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            rk3Var = rk3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
            b3 = 8;
        }
        rk3 rk3Var3 = rk3Var;
        byte b10 = 3;
        al3 al3Var = new al3(context2);
        this.M1 = al3Var;
        int i12 = etb.d6;
        al3Var.setColor(etb.u0(i12));
        rk3Var3.addView(this.M1, vxe.e(-1, 100, 48));
        this.C0 = rk3Var3.getChildCount();
        z0a z0aVar = new z0a((Activity) getContext());
        this.a0 = z0aVar;
        rk3Var3.addView(z0aVar, vxe.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        z0a z0aVar2 = this.a0;
        zl0 n = izd.n(this.resourceProvider);
        ?? r5 = this.w4;
        ul0 b11 = r5.b(z0aVar2, n);
        zo8.r(b11, gl.M(18.0f), 6.666f);
        this.a0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        this.a0.setBlurredBackground(b11);
        sj4 sj4Var = new sj4(getParentActivity(), null);
        this.c0 = sj4Var;
        sj4Var.setPadding(0, gl.M(3.0f), 0, gl.M(3.0f));
        sj4 sj4Var2 = this.c0;
        sj4Var2.i3 = false;
        sj4Var2.setOnItemClickListener(new ei3(this, b2));
        this.a0.addView(this.c0, vxe.e(-1, -1, 48));
        xr4 xr4Var = new xr4(this.resourceProvider, context2, true);
        this.v0 = xr4Var;
        xr4Var.setContentDescription(ue6.L0(2131744199));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new ci3(this, (byte) 20));
        rk3Var3.addView(this.v0, xr4.c());
        xr4 xr4Var2 = new xr4(context2, this.resourceProvider);
        this.u0 = xr4Var2;
        rk3Var3.addView(xr4Var2, xr4.b());
        this.u0.setOnClickListener(new ci3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && fg7.s1(this.currentAccount).Y3.getBoolean("storyhint", true)) {
            kj5 kj5Var = new kj5(context2, 2);
            kj5Var.r(8.0f);
            kj5Var.d = 8000L;
            kj5Var.j(true);
            kj5Var.h = gl.M(165.0f);
            kj5Var.q(true);
            f = 8.0f;
            kj5Var.u(gl.H2(ue6.L0(2131744356), vgb.l(context2), "%s"));
            kj5Var.o(1.0f, -40.0f);
            kj5Var.i(getThemedColor(etb.wj));
            kj5Var.r0 = new hi3(this, (byte) 13);
            this.q0 = kj5Var;
            rk3Var3.addView(kj5Var, vxe.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || e3()) {
                bb2 bb2Var = new bb2(context2);
                this.A1 = bb2Var;
                bb2Var.setClipChildren(false);
                ?? r0 = this.A1;
                p8d p8dVar = this.w;
                r0.setWindowInsetsProvider(p8dVar);
                bb2 bb2Var2 = this.A1;
                bb2Var2.setInputIslandBubbleDrawable(r5.b(bb2Var2, izd.n(this.resourceProvider)));
                bb2 bb2Var3 = this.A1;
                bb2Var3.setUnderKeyboardBackgroundDrawable(this.u4.b(bb2Var3, izd.n(this.resourceProvider)));
                cm0 cm0Var = new cm0(this.x4.b(this.A1, null));
                if (!wja.f() || mb6.e(262144)) {
                    cm0Var.b(gl.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(cm0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                gj3 gj3Var = this.D1;
                if (gj3Var != null) {
                    gj3Var.g1();
                }
                gj3 gj3Var2 = new gj3(this, getParentActivity(), rk3Var3);
                this.D1 = gj3Var2;
                gj3Var2.setInAppInsetsController(p8dVar);
                this.D1.i6 = false;
                rk3Var3.setClipChildren(false);
                rk3Var3.setClipToPadding(false);
                gj3 gj3Var3 = this.D1;
                gj3Var3.h6 = false;
                gj3Var3.X2 = !gl.E && ((ov1Var = gj3Var3.E3) == null || !ov1Var.isInBubbleMode());
                this.D1.G1(false, false, false);
                this.D1.R1(true, false);
                this.D1.o2.setPadding(0, gl.M(1.0f), gl.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, vxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                rk3Var3.addView(this.A1.getFadeView(), vxe.c(-1.0f, -1));
                rk3Var3.addView(this.A1, vxe.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new hj3(this));
                ij3 ij3Var = new ij3(this, context2, this.resourceProvider);
                this.E1 = ij3Var;
                int M = gl.M(52.0f);
                int M2 = gl.M(38.0f);
                ij3Var.L = M;
                ij3Var.M = M2;
                ij3 ij3Var2 = this.E1;
                float M3 = gl.M(7.0f);
                float M4 = gl.M(f);
                ij3Var2.P = M3;
                ij3Var2.Q = M4;
                ij3 ij3Var3 = this.E1;
                ij3Var3.t0 = true;
                rk3Var3.addView(ij3Var3, vxe.e(or7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new ci3(this, b));
                this.E1.setOnLongClickListener(new gi3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                nm9.o(this.G1, gl.M(12.0f));
                mk3Var = this.A0;
                if (mk3Var != null) {
                    ul0 b12 = r5.b(mk3Var, izd.r(this.resourceProvider));
                    zo8.r(b12, gl.M(18.0f), 6.666f);
                    this.A0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new hi3(this, (byte) 2), new hi3(this, b));
                    rk3Var3.addView(this.A0, vxe.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                lk3Var = this.Y;
                if (lk3Var != null) {
                    lk3Var.setupBlurredBackground(r5.b(lk3Var, izd.n(this.resourceProvider)));
                }
                nj3 nj3Var = new nj3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = nj3Var;
                nj3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? gl.M(68.0f) : gl.O(16.66f));
                nj3 nj3Var2 = this.F0;
                nj3Var2.m0 = false;
                nj3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    fg7.s1(this.currentAccount).I1();
                }
                rk3Var3.addView(this.actionBar, vxe.c(-2.0f, -1));
                if (!this.n2) {
                    ym ymVar = new ym(context2);
                    this.G3 = ymVar;
                    rk3Var3.addView(ymVar, vxe.e(20, 20, 51));
                }
                lk3Var2 = this.Y;
                if (lk3Var2 != null) {
                    rk3Var3.addView(lk3Var2, vxe.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = rk3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(gl.M(4.0f));
                    cub.d(this.actionBar, etb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    cub.b(this.actionBar, etb.O8, getResourceProvider(), false);
                    cub.a(this.actionBar, etb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(etb.Q8), false);
                    this.actionBar.P(getThemedColor(etb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    sb sbVar = new sb((byte) 12, context2, this);
                    this.L0 = sbVar;
                    sbVar.setForeground(new ColorDrawable(yn2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new ci3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    rk3Var3.addView(this.L0, vxe.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i12));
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
                    lk3 lk3Var4 = this.Y;
                    if (lk3Var4 != null) {
                        lk3Var4.setTranslationY(u3() + (-gl.M(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(rk3Var3);
                this.H3 = new qj3(this, context2, rk3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                rk3Var3.addView(this.F0, vxe.c(81.0f, -1));
                rk3Var3.addView(this.H3, vxe.c(-1.0f, -1));
                this.G0 = new zk3(context2);
                bl3Var = this.L1;
                if (bl3Var != null) {
                    rk3Var3.addView(bl3Var, vxe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && ae2.c(this.b3)) {
                    zn2 zn2Var = new zn2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) ue6.L0(2131751946));
                    spannableStringBuilder2.setSpan(zn2Var, 0, 1, 33);
                    o51 o51Var = new o51(context2, this.resourceProvider);
                    this.w0 = o51Var;
                    o51Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new pf3(this, new hd[1], b10));
                    xz1 xz1Var = new xz1(getContext());
                    this.x0 = xz1Var;
                    xz1Var.setupColorKey(etb.a7);
                    this.x0.setFadeZoneBottom(gl.M(f2) + gl.n);
                    this.x0.setFadeHeightBottom(gl.M(24.0f));
                    rk3Var3.addView(this.x0, vxe.g());
                    rk3Var3.addView(this.w0, vxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                }
                E5(false);
                v5(false);
                b3();
                Y2();
                a3();
                Z2();
                X2();
                R2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new di3(this, (byte) 6);
                View view = this.fragmentView;
                di3 di3Var = new di3(this, (byte) 7);
                WeakHashMap weakHashMap = pmc.a;
                hmc.i(view, di3Var);
                return this.fragmentView;
            }
        } else {
            bl3 bl3Var2 = new bl3(context2);
            this.L1 = bl3Var2;
            byte b13 = 17;
            bl3Var2.setOnAnimatedHeightChangedListener(new hi3(this, b13));
            ul0 a5 = r5.a(this.L1);
            a5.q(izd.n(this.resourceProvider));
            a5.r(gl.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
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
            ej3 ej3Var = new ej3(this, context2, this, (byte) 0);
            this.H1 = ej3Var;
            this.I1.addView(ej3Var);
            ej3 ej3Var2 = new ej3(this, context2, this, (byte) 1);
            this.J1 = ej3Var2;
            this.K1.addView(ej3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            xl3 xl3Var = new xl3(context2);
            this.O1 = xl3Var;
            xl3Var.setBackground(etb.L0(false));
            q5();
            l71.d0(new xh3(this, (byte) 0));
            l71.m0(new o92(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                np2 np2Var = new np2(this.resourceProvider, context2, true);
                this.S1 = np2Var;
                np2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, ue6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(etb.L0(false));
                this.S1.setOnClickListener(new ci3(this, b10));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f3 = 0.0f;
        mk3Var = this.A0;
        if (mk3Var != null) {
        }
        lk3Var = this.Y;
        if (lk3Var != null) {
        }
        nj3 nj3Var3 = new nj3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = nj3Var3;
        nj3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? gl.M(68.0f) : gl.O(16.66f));
        nj3 nj3Var22 = this.F0;
        nj3Var22.m0 = false;
        nj3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            fg7.s1(this.currentAccount).I1();
        }
        rk3Var3.addView(this.actionBar, vxe.c(-2.0f, -1));
        if (!this.n2) {
        }
        lk3Var2 = this.Y;
        if (lk3Var2 != null) {
        }
        this.y0 = rk3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        cub.b(this.actionBar, etb.O8, getResourceProvider(), false);
        cub.a(this.actionBar, etb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(etb.Q8), false);
        this.actionBar.P(getThemedColor(etb.R8), true);
        if (!this.n2) {
            sb sbVar2 = new sb((byte) 12, context2, this);
            this.L0 = sbVar2;
            sbVar2.setForeground(new ColorDrawable(yn2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new ci3(this, (byte) 6));
            this.L0.setVisibility(8);
            rk3Var3.addView(this.L0, vxe.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(rk3Var3);
        this.H3 = new qj3(this, context2, rk3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        rk3Var3.addView(this.F0, vxe.c(81.0f, -1));
        rk3Var3.addView(this.H3, vxe.c(-1.0f, -1));
        this.G0 = new zk3(context2);
        bl3Var = this.L1;
        if (bl3Var != null) {
        }
        if (this.a3 != 0) {
            zn2 zn2Var2 = new zn2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) ue6.L0(2131751946));
            spannableStringBuilder22.setSpan(zn2Var2, 0, 1, 33);
            o51 o51Var2 = new o51(context2, this.resourceProvider);
            this.w0 = o51Var2;
            o51Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new pf3(this, new hd[1], b10));
            xz1 xz1Var2 = new xz1(getContext());
            this.x0 = xz1Var2;
            xz1Var2.setupColorKey(etb.a7);
            this.x0.setFadeZoneBottom(gl.M(f2) + gl.n);
            this.x0.setFadeHeightBottom(gl.M(24.0f));
            rk3Var3.addView(this.x0, vxe.g());
            rk3Var3.addView(this.w0, vxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
        }
        E5(false);
        v5(false);
        b3();
        Y2();
        a3();
        Z2();
        X2();
        R2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new di3(this, (byte) 6);
        View view2 = this.fragmentView;
        di3 di3Var2 = new di3(this, (byte) 7);
        WeakHashMap weakHashMap2 = pmc.a;
        hmc.i(view2, di3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float S1 = gl.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            x2d.a(getParentActivity(), new et(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        r7 r7Var = this.n0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<r7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new wj3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (ae2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        lf7 lf7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        c2a c2aVar;
        c2a c2aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == or7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i9 >= xk3VarArr.length) {
                    break;
                }
                xk3 xk3Var = xk3VarArr[i9];
                boolean I4 = I4(xk3Var);
                if (this.B3 && I4) {
                    gl.e3(new kw2(this, xk3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    O4(xk3Var);
                }
                i9++;
            }
            mk3 mk3Var = this.A0;
            if (mk3Var != null && mk3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == or7.t5) {
            G5(0, true);
            xk3[] xk3VarArr2 = this.f0;
            if (xk3VarArr2 != null) {
                for (xk3 xk3Var2 : xk3VarArr2) {
                    if (xk3Var2.getVisibility() == 0 && I4(xk3Var2)) {
                        hi3 hi3Var = this.T3;
                        gl.r(hi3Var);
                        gl.e3(hi3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == or7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a3 != chatFull.id) {
                return;
            }
            this.c3 = chatFull;
            L2(false);
            if (this.f0 == null || this.U1) {
                return;
            }
            while (true) {
                xk3[] xk3VarArr3 = this.f0;
                if (i6 >= xk3VarArr3.length) {
                    return;
                }
                O4(xk3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == or7.d2) {
                mk3 mk3Var2 = this.A0;
                if (mk3Var2 == null || mk3Var2.getVisibility() != 0) {
                    return;
                }
                mk3 mk3Var3 = this.A0;
                int defaultTabId = mk3Var3.getDefaultTabId();
                eu euVar = mk3Var3.G;
                ArrayList arrayList2 = mk3Var3.h;
                int i10 = mk3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                bi4 bi4Var = (bi4) arrayList2.get(i10);
                if (bi4Var.d == mk3Var3.K.u(bi4Var.a) || mk3Var3.K.u(bi4Var.a) < 0) {
                    return;
                }
                euVar.l1();
                if (mk3Var3.o0.get(i10) != bi4Var.a(true) || mk3Var3.j0) {
                    mk3Var3.j0 = true;
                    mk3Var3.requestLayout();
                    euVar.setItemAnimator(mk3Var3.u0);
                    c30 c30Var = mk3Var3.J;
                    if (c30Var != null) {
                        c30Var.f();
                    }
                    mk3Var3.N = 0;
                    bi4 e = mk3Var3.e();
                    if (e != null) {
                        e.b(ue6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        mk3Var3.N = nm9.v(24.0f, ((bi4) arrayList2.get(i11)).a(true), mk3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == or7.c5) {
                G5(0, true);
                return;
            }
            if (i == or7.b5) {
                G5(0, true);
                return;
            }
            if (i == or7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        xk3[] xk3VarArr4 = this.f0;
                        if (i12 >= xk3VarArr4.length) {
                            break;
                        }
                        uk3 uk3Var = xk3VarArr4[i12].a;
                        if (uk3Var != null) {
                            for (int i13 = 0; i13 < uk3Var.getChildCount(); i13++) {
                                View childAt = uk3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                mk3 mk3Var4 = this.A0;
                if (mk3Var4 != null) {
                    mk3Var4.getTabsContainer().l1();
                    return;
                }
                return;
            }
            if (i == or7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == or7.D4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                mk3 mk3Var5 = this.A0;
                if (mk3Var5 != null && mk3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = fg7.s5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = fg7.s5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(bh3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = fg7.s5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(dgc.h(i2).f(), true);
                return;
            }
            int i18 = or7.H2;
            boolean[] zArr = F4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == or7.Y) {
                G5(0, true);
                return;
            }
            if (i == or7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                xr4 xr4Var = this.u0;
                if (xr4Var != null) {
                    z2 = xr4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (xk3 xk3Var3 : this.f0) {
                    xk3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(q53.f);
                    this.e0.addUpdateListener(new zh3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    xk3[] xk3VarArr5 = this.f0;
                    if (i19 >= xk3VarArr5.length) {
                        break;
                    }
                    if (!xk3VarArr5[i19].a() || getMessagesController().D0() > 10) {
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
            if (i != or7.h0) {
                if (i == or7.f0) {
                    G5(0, true);
                    return;
                }
                if (i == or7.I || i == or7.J || i == or7.L) {
                    int i20 = fg7.s5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == or7.n0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == or7.P0) {
                    fk3 fk3Var = this.D0;
                    if (fk3Var == null || (c2aVar2 = fk3Var.e0) == null || (i5 = c2aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = c2aVar2.t0;
                    vi7.a0(i21).a.c(new zs(i21, i5, (Object) new pm3(c2aVar2), (byte) 6));
                    return;
                }
                if (i == or7.s0) {
                    int i22 = fg7.s5;
                    G5(32768, true);
                    return;
                }
                if (i == or7.S0) {
                    fk3 fk3Var2 = this.D0;
                    if (fk3Var2 == null || (c2aVar = fk3Var2.e0) == null) {
                        return;
                    }
                    c2aVar.f();
                    return;
                }
                if (i == or7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == or7.e5) {
                    w5(true, false);
                    fk3 fk3Var3 = this.D0;
                    if (fk3Var3 != null) {
                        int currentPosition = fk3Var3.getCurrentPosition();
                        mn0 mn0Var = fk3Var3.W;
                        A5(mn0Var != null && mn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == or7.J2) {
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
                        Runnable si3Var = new si3(this, chat, longValue, booleanValue, user, z);
                        j3();
                        if (this.z0[0] == null) {
                            si3Var.run();
                            return;
                        }
                        if (ae2.c0(chat)) {
                            si3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(booleanValue ? 1 : 95, longValue, si3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == or7.d0) {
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
                if (i == or7.N2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == or7.O2) {
                    z3 = true;
                } else if (i != or7.P2) {
                    if (i == or7.Q2) {
                        e5();
                        return;
                    }
                    if (i == or7.s1) {
                        g5();
                        q5();
                        fg7 messagesController = getMessagesController();
                        if (!messagesController.k5 && messagesController.B4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.v3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                xk6 xk6Var = new xk6();
                                hi3 hi3Var2 = new hi3(this, (byte) 14);
                                hi3 hi3Var3 = new hi3(this, b2);
                                boolean z5 = c == 2;
                                xk6Var.G = (byte) 3;
                                xk6Var.a = 12;
                                xk6Var.e0 = hi3Var2;
                                xk6Var.f0 = hi3Var3;
                                xk6Var.h0 = z5;
                                xk6Var.i0 = true;
                                presentFragment(xk6Var);
                                getMessagesController().k5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == or7.M) {
                            xr4 xr4Var2 = this.u0;
                            if (xr4Var2 != null) {
                                xr4Var2.f(true, true);
                            }
                            xk3[] xk3VarArr6 = this.f0;
                            if (xk3VarArr6 != null) {
                                for (xk3 xk3Var4 : xk3VarArr6) {
                                    dj3 dj3Var = xk3Var4.d;
                                    dj3Var.R = false;
                                    dj3Var.e = true;
                                    dj3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == or7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            fk3 fk3Var4 = this.D0;
                            HashMap hashMap = fk3Var4.C0;
                            SparseArray sparseArray = fk3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof zi4) {
                                    ((zi4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < fk3Var4.getChildCount(); i25++) {
                                if (fk3Var4.getChildAt(i25) instanceof zi4) {
                                    ((zi4) fk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            fk3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                ri4 ri4Var = (ri4) arrayList4.get(i26);
                                z77 z77Var = (z77) hashMap.get(ri4Var);
                                if (z77Var != null) {
                                    long B0 = z77.B0(z77Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (z77Var.e1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(ri4Var);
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
                                fk3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = fk3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == or7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    xk3[] xk3VarArr7 = this.f0;
                                    if (i7 >= xk3VarArr7.length) {
                                        break;
                                    }
                                    gl3 gl3Var = xk3VarArr7[i7].d.Q;
                                    if (gl3Var != null) {
                                        gl3Var.a.clear();
                                        gl3Var.b.clear();
                                        gl3Var.c.clear();
                                        gl3Var.d.clear();
                                        gl.r(gl3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = p05.h1;
                            return;
                        }
                        if (i == or7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            wn5 wn5Var = this.parentLayout;
                            if (wn5Var == null || wn5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == or7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == or7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                ja3 ja3Var = this.X3;
                                if (!booleanValue3) {
                                    if (ja3Var == null || ja3Var.getTag() == null) {
                                        return;
                                    }
                                    ja3 ja3Var2 = this.X3;
                                    ja3Var2.animate().setListener(null).cancel();
                                    ja3Var2.animate().setListener(new v5(this, ja3Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (ja3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    ja3 ja3Var3 = new ja3(context);
                                    LinearLayout i30 = nm9.i(context, 1);
                                    w69 w69Var = new w69(context);
                                    w69Var.f(R.raw.db_migration_placeholder, or7.f2, or7.f2, null);
                                    w69Var.getAnimatedDrawable().F(1);
                                    w69Var.d();
                                    i30.addView(w69Var, vxe.r(or7.f2, or7.f2, 1));
                                    TextView textView = new TextView(context);
                                    et2.q(24.0f, 1, 2131747492, textView, null);
                                    int i31 = etb.G6;
                                    cub.X(textView, i31, null);
                                    textView.setGravity(1);
                                    TextView m = zo8.m(i30, textView, vxe.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(gl.M(2.0f), 1.0f);
                                    et2.q(14.0f, 1, 2131747491, m, null);
                                    cub.X(m, i31, null);
                                    m.setGravity(1);
                                    TextView m2 = zo8.m(i30, m, vxe.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    et2.q(14.0f, 1, 2131747490, m2, null);
                                    cub.X(m2, i31, null);
                                    m2.setGravity(1);
                                    i30.addView(m2, vxe.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    ja3Var3.addView(i30, vxe.e(-1, -2, 16));
                                    cub.h(etb.d6, null, ja3Var3);
                                    ja3Var3.setOnTouchListener(new ia3());
                                    this.X3 = ja3Var3;
                                    ja3Var3.setAlpha(0.0f);
                                    ((rk3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == or7.d5) {
                            N2();
                            return;
                        }
                        if (i == or7.p5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == or7.i5) {
                            B5(dgc.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == or7.w5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == or7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                xk3[] xk3VarArr8 = this.f0;
                                if (i8 >= xk3VarArr8.length) {
                                    return;
                                }
                                xk3 xk3Var5 = xk3VarArr8[i8];
                                if (xk3Var5 != null && (((i3 = xk3Var5.s) == 7 || i3 == 8) && (lf7Var = getMessagesController().N[xk3Var5.s - 7]) != null && intValue5 == lf7Var.a)) {
                                    xk3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != or7.P1) {
                                if (i == or7.y5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == or7.a3) {
                                    C5();
                                    return;
                                }
                                if (i == or7.e3) {
                                    q5();
                                    return;
                                }
                                if (i == or7.j5) {
                                    q5();
                                    return;
                                }
                                if (i == or7.z3 || i == or7.B3) {
                                    q5();
                                    return;
                                } else if (i == or7.R3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == or7.S3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i32 = 0;
                            while (true) {
                                xk3[] xk3VarArr9 = this.f0;
                                if (i32 >= xk3VarArr9.length) {
                                    return;
                                }
                                xk3 xk3Var6 = xk3VarArr9[i32];
                                if (xk3Var6.a != null) {
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 < xk3Var6.a.getChildCount()) {
                                            View childAt2 = xk3Var6.a.getChildAt(i33);
                                            if (childAt2 instanceof tg3) {
                                                tg3 tg3Var = (tg3) childAt2;
                                                if (longValue4 == tg3Var.getDialogId()) {
                                                    tg3Var.y();
                                                    break;
                                                }
                                            }
                                            i33++;
                                        }
                                    }
                                }
                                i32++;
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
            int i34 = 0;
            while (true) {
                xk3[] xk3VarArr10 = this.f0;
                if (i34 >= xk3VarArr10.length) {
                    int i35 = fg7.s5;
                    G5(512, true);
                    return;
                }
                if (xk3VarArr10[i34].a() && gl.P1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    ui7 ui7Var = this.r2;
                    if (booleanValue4) {
                        long j = ui7Var.a;
                        if (longValue5 == j && longValue6 == ui7Var.b) {
                            ui7Var.a = 0L;
                            ui7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        ui7Var.a = longValue5;
                        ui7Var.b = longValue6;
                    }
                    this.f0[i34].d.s = longValue5;
                }
                i34++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ix0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ix0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().L0 || !getMessagesController().n3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = fg7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        gl.e3(new wh3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        if (!gl.P1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            fk3 fk3Var = this.D0;
            if (fk3Var != null) {
                fk3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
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
        a3();
        S2();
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
        ai3 ai3Var;
        bi3 bi3Var;
        int i3;
        a8 a8Var;
        atb atbVar;
        int intValue;
        Integer num;
        int i4;
        hx5 K = hx5.K(this, this.l0);
        int i5 = etb.A8;
        K.V(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (ae2.N(this.b3)) {
                K.b(R.drawable.msg_customize, ue6.M0(2131751870, null), new wh3(this, b2), false);
                K.k();
            }
            K.h(new wh3(this, (byte) 11), ue6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new wh3(this, (byte) 12), ue6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-gl.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, ue6.M0(2131754128, null), new wh3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, ue6.M0(2131749022, null), new wh3(this, (byte) 14), false);
            K.c0();
            K.a0(-gl.M(64.0f));
            return;
        }
        atb atbVar2 = this.resourceProvider;
        if (atbVar2 != null ? atbVar2.b() : etb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743940;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743939;
        }
        K.b(i, ue6.M0(i2, null), new wh3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, ue6.M0(2131751737, null), new wh3(this, b4), false);
        K.b(R.drawable.msg_calls, ue6.M0(2131752569, null), new wh3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, ue6.M0(2131748016, null), new wh3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, ue6.M0(2131745616, null), new wh3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().l4.v0.f) {
            K.b(R.drawable.ic_gram, ue6.M0(2131742832, null), new wh3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = nv6.d0(dgc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i6);
                    i6++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        ai3 ai3Var2 = new ai3(this, tL_attachMenuBot2, launchActivity2, b3);
                        bi3 bi3Var2 = new bi3(this, tL_attachMenuBot2, b3);
                        atb atbVar3 = K.d;
                        if (K.e != null) {
                            int i7 = etb.F8;
                            b = b4;
                            int i8 = etb.E8;
                            f = f2;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(gl.M(18.0f), b3, gl.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = xpb.b(str);
                            }
                            Pattern pattern = nv6.U1;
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
                                jlb f3 = rq3.f(tL_attachMenuBotIcon.icon, etb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.v0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : etb.v0(i7, atbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                iq5 b5 = iq5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                atbVar = atbVar3;
                                ai3Var = ai3Var2;
                                a8Var = a8Var2;
                                bi3Var = bi3Var2;
                                a8Var.k(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                ne0 ne0Var = a8Var.h;
                                if (ne0Var != null) {
                                    ne0Var.setLayoutParams(vxe.e(24, 24, (ue6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                ai3Var = ai3Var2;
                                bi3Var = bi3Var2;
                                i3 = i7;
                                a8Var = a8Var2;
                                atbVar = atbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.u0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.v0 == null) {
                                a8Var.c(i8, i3);
                                Integer num4 = K.v0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : etb.v0(i3, atbVar));
                                num = K.w0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i8);
                                }
                                a8Var.setOnClickListener(new pf3(K, ai3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(K, bi3Var, (byte) 2));
                                i4 = K.d0;
                                if (i4 <= 0) {
                                    a8Var.setMinimumWidth(gl.M(i4));
                                    K.r(a8Var, vxe.o(K.d0, -2));
                                } else {
                                    K.r(a8Var, vxe.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = etb.v0(i8, atbVar);
                            }
                            Integer num5 = K.v0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : etb.v0(i3, atbVar));
                            Integer num42 = K.v0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : etb.v0(i3, atbVar));
                            num = K.w0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new pf3(K, ai3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(K, bi3Var, (byte) 2));
                            i4 = K.d0;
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
            K.b(R.drawable.msg_settings_old, ue6.M0(2131745210, null), new wh3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            cub.X(a8Var3.b, etb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new pf3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().l3 && !wja.v1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-gl.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.r(true);
        this.s3 = false;
        s5(true, true);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        gl.g3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ue6.M0(2131749065, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(ue6.M0(2131749066, null));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131749296, null), new di3(this, (byte) 5));
                    showDialog(hdVar, new yh3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rn5 getBackButtonState() {
        return (F3() || this.H3.f) ? rn5.a : rn5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? or7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new zh3(this, (byte) 1));
        this.g4.setInterpolator(q53.g);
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
        r7 r7Var = this.n0;
        if (r7Var != null) {
            arrayList.add(new eub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.t8));
        }
        int i2 = this.Y2;
        fk3 fk3Var = this.D0;
        if (i2 == 0) {
            if (fk3Var != null) {
                arrayList.add(new eub(fk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
            }
            arrayList.add(new eub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{etb.s1}, (dub) null, !this.X ? etb.A8 : etb.Xl));
            arrayList.add(new eub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.C8));
            arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D8));
        } else {
            if (fk3Var != null) {
                arrayList.add(new eub(fk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
            }
            arrayList.add(new eub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{etb.s1}, (dub) null, !this.X ? etb.P8 : etb.Xl));
            arrayList.add(new eub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Q8));
            arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.R8));
        }
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = etb.y8;
        arrayList.add(new eub(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new eub(this.A0, 0, new Class[]{fi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dub) null, etb.K8));
                arrayList.add(new eub(this.A0.getTabsContainer(), 262148, new Class[]{di4.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.I8));
                arrayList.add(new eub(this.A0.getTabsContainer(), 262148, new Class[]{di4.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.J8));
                arrayList.add(new eub(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.L8));
            } else {
                arrayList.add(new eub(this.A0, 0, new Class[]{fi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dub) null, etb.xi));
                arrayList.add(new eub(this.A0.getTabsContainer(), 262148, new Class[]{di4.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.wi));
                arrayList.add(new eub(this.A0.getTabsContainer(), 262148, new Class[]{di4.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.vi));
            }
        }
        byte b = 6;
        arrayList.addAll(w4f.a(new e10(this, b), etb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                fk3 fk3Var2 = this.D0;
                if (fk3Var2 != null) {
                    view = fk3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new eub(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i6));
                        arrayList.add(new eub(view2, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, etb.h6));
                        int i5 = m85.h;
                        arrayList.add(new eub(view2, 4, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                xk3[] xk3VarArr = this.f0;
                if (xk3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < xk3VarArr.length ? xk3VarArr[i4].a : null;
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
                xk3[] xk3VarArr2 = this.f0;
                if (i6 >= xk3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    uk3 uk3Var = xk3VarArr2[i6].a;
                    int i7 = etb.d6;
                    arrayList.add(new eub(uk3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i7));
                    i = i7;
                } else {
                    uk3 uk3Var2 = xk3VarArr2[i6].a;
                    int i8 = etb.d6;
                    arrayList.add(new eub(uk3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i8));
                    i = i8;
                }
                boolean z = wja.a;
                int i9 = etb.q6;
                arrayList.add(new eub(this.f0[i6].a, 0, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i9));
                arrayList.add(new eub(this.f0[i6].a, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, i9));
                arrayList.add(new eub(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new eub((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new eub(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.wj));
            i10++;
        }
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.o5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.q7));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.p5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.q5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.r5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.J5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.t5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.u5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.v5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.w5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.x5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.y5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.z5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.I5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.A5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.B5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.C5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.K5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.M5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.N5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.O5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.P5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Q5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.R5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.S5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.U5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.V5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.zj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Aj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ej));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Fj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Gj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Hj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ij));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Jj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Kj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Lj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Mj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Nj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Kh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Lh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Mh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Nh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ph));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Qh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Rh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Sh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Th));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Uh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Vh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Wh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Zh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ai));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.bi));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Xh));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Yh));
        sj4 sj4Var = this.c0;
        if (sj4Var != null) {
            arrayList.addAll(sj4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        vr3 vr3Var = this.i0;
        if (vr3Var != null) {
            vr3Var.updateColors();
            this.i0.invalidate();
        }
        fk3 fk3Var3 = this.D0;
        if (fk3Var3 != null) {
            w1a w1aVar = fk3Var3.c0;
            SparseArray sparseArray = fk3Var3.h;
            c1a c1aVar = fk3Var3.b0;
            for (int i11 = 0; i11 < c1aVar.getChildCount(); i11++) {
                View childAt = c1aVar.getChildAt(i11);
                if ((childAt instanceof uz8) || (childAt instanceof tg3) || (childAt instanceof wh5)) {
                    arrayList.add(new eub(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
                }
            }
            for (int i12 = 0; i12 < fk3Var3.getChildCount(); i12++) {
                if (fk3Var3.getChildAt(i12) instanceof zi4) {
                    arrayList.addAll(((zi4) fk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof zi4) {
                    arrayList.addAll(((zi4) view3).getThemeDescriptions());
                }
            }
            zi4 zi4Var = fk3Var3.P0;
            if (zi4Var != null) {
                arrayList.addAll(zi4Var.getThemeDescriptions());
            }
            arrayList.add(new eub(w1aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
            arrayList.add(new eub(w1aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.y6));
            arrayList.addAll(w4f.a(new e10(fk3Var3, (byte) 17), etb.y8));
        }
        xl3 xl3Var = this.O1;
        byte b2 = 18;
        if (xl3Var != null) {
            arrayList.addAll(w4f.a(new e10(new ie3(xl3Var, (byte) 4), b2), etb.d6, etb.G6, etb.y6));
        }
        cec cecVar = this.P1;
        if (cecVar != null) {
            arrayList.addAll(w4f.a(new e10(new ie3(cecVar, (byte) 5), b2), etb.d6, etb.G6, etb.y6, etb.I6, etb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(w4f.a(new e10(new ie3(l9Var, b), b2), etb.d6, etb.G6, etb.y6, etb.I6, etb.q7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 t = this.actionBar.t(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new qd0(true));
            cub.s(this.i1, etb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = etb.z8;
            cub.R(imageView2, etb.f0(getThemedColor(i), 1, -1), null, cub.M(i), getResourceProvider());
            this.i1.setOnClickListener(new ci3(this, b));
            t.addView(this.i1, vxe.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(gl.o());
        this.j1.setTextColor(getThemedColor(etb.y8));
        t.addView(this.j1, vxe.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new q02((byte) 5));
        this.m1 = t.g(100, R.drawable.msg_pin, gl.M(48.0f));
        this.n1 = t.g(or7.o1, R.drawable.msg_mute, gl.M(48.0f));
        this.o1 = t.g(or7.r1, R.drawable.msg_archive, gl.M(48.0f));
        this.l1 = t.h(or7.m1, R.drawable.msg_delete, gl.M(48.0f), ue6.M0(2131751555, null));
        r7 h = t.h(0, R.drawable.ic_ab_other, gl.M(48.0f), ue6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), vxe.o(5, -1));
        this.s1 = h.e(or7.p1, R.drawable.msg_archive, ue6.M0(2131754157, null));
        this.p1 = h.e(or7.s1, R.drawable.msg_pin, ue6.M0(2131751410, null));
        this.q1 = h.e(or7.t1, R.drawable.msg_addfolder, ue6.M0(2131750769, null));
        this.r1 = h.e(or7.u1, R.drawable.msg_removefolder, ue6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, ue6.M0(2131748424, null));
        this.t1 = h.e(or7.n1, R.drawable.msg_clear, ue6.M0(2131752046, null));
        this.v1 = h.e(or7.q1, R.drawable.msg_block, ue6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new gi3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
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
        ArrayList o3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        xk3[] xk3VarArr;
        float max;
        mk3 mk3Var;
        qd0 qd0Var;
        A2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof l57)) {
                    this.actionBar.setBackButtonDrawable(new qd0(false));
                }
            } else {
                h3(null);
            }
            gl.u1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(etb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.E(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                lf7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (bh3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
                        }
                        if (s3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.f0 != null) {
                        int i5 = 0;
                        while (true) {
                            xk3[] xk3VarArr2 = this.f0;
                            if (i5 >= xk3VarArr2.length) {
                                break;
                            }
                            xk3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = fg7.s5;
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
                        gl.y(view2);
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
                    xk3VarArr = this.f0;
                    if (i2 < xk3VarArr.length) {
                        break;
                    }
                    xk3 xk3Var = xk3VarArr[i2];
                    if (xk3Var != null) {
                        xk3Var.a.M0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, gl.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new li3(this, max, (byte) 0));
                this.x3.addListener(new zj3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(q53.f);
                this.x3.setDuration(200L);
                this.x3.start();
                mk3Var = this.A0;
                if (mk3Var != null) {
                    mk3Var.c(etb.xi, etb.wi, etb.vi, etb.yi, etb.w8);
                }
                qd0Var = this.g1;
                if (qd0Var != null) {
                    qd0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = o3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(i8);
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
                xk3VarArr = this.f0;
                if (i2 < xk3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, gl.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new li3(this, max, (byte) 0));
            this.x3.addListener(new zj3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(q53.f);
            this.x3.setDuration(200L);
            this.x3.start();
            mk3Var = this.A0;
            if (mk3Var != null) {
            }
            qd0Var = this.g1;
            if (qd0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            A3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z);
    }

    public final void i3() {
        fk3 fk3Var = this.D0;
        if ((fk3Var != null && fk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        fk3 fk3Var2 = new fk3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new l25(this));
        this.D0 = fk3Var2;
        this.glassEngine.c(fk3Var2);
        ((rk3) this.fragmentView).addView(this.D0, this.C0);
        fk3 fk3Var3 = this.D0;
        fk3Var3.e0.V = new hk3(this);
        fk3Var3.l0.setOnItemClickListener(new di3(this, b3));
        this.D0.q0.setOnItemClickListener(new di3(this, b));
        this.D0.x0.setOnItemClickListener(new ei3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new di3(this, b2));
        this.D0.b0.setOnItemClickListener(new di3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new aj3(this));
        this.D0.setFilteredSearchViewDelegate(new di3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        gl.B3(i, view, null);
        jx0.E.a();
        String r = j >= 0 ? rgc.r(fg7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().M3() ? p31.b0(this).Q(R.raw.star_premium_2, 36, gl.T2(ue6.a0(null, null, 2131743402, r))) : p31.b0(this).K(R.raw.star_premium_2, gl.T2(ue6.a0(null, null, 2131743402, r)), ue6.M0(2131743401, null), new hi3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        qj3 qj3Var;
        return (this.l2 || (qj3Var = this.H3) == null || qj3Var.getFragment() == null) ? yn2.h(getThemedColor(etb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // km6
    public final g25 j() {
        return this.r4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new ak3(this, parentActivity);
            FrameLayout.LayoutParams d = vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            rk3 rk3Var = (rk3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            rk3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void j4() {
        fg7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i >= xk3VarArr.length) {
                return;
            }
            if (z) {
                xk3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(final long j, final long j2, boolean z, final y4c y4cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (bh3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!ae2.N(M03) || !ae2.w(1, M03)) {
                        UndoView w32 = w3();
                        if (w32 != null) {
                            w32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                hd hdVar = new hd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new vi3(this, hdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    hdVar.q(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.h2 == null || this.i2 == null) && this.j2 == null)) {
                if (i != 15) {
                    if (this.E2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ui7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, y4cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable xf2Var = new xf2((Object) this, j, (Object) new x30((Object) this, j, j2, (Object) y4cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), xf2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = ue6.a0(null, null, 2131754059, rgc.k(X12, true), rgc.k(X13, true));
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = a0;
                hdVar2.U = TextUtils.concat(gl.T2(ue6.a0(null, null, 2131754060, rgc.k(X12, true), rgc.k(X13, true))));
                alertDialog$Builder.j(ue6.a0("Send", null, 2131745355, new Object[0]), new ku2(xf2Var, (byte) 23));
                alertDialog$Builder.g(ue6.a0("Cancel", null, 2131752562, new Object[0]), new ew9((byte) 27));
                showDialog(hdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (bh3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = ue6.M0(2131745311, null);
                    b0 = ue6.b0(this.h2, rgc.r(X14));
                    M02 = ue6.M0(2131745355, null);
                } else if (!bh3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().h4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = ue6.M0(2131754359, null);
                        b0 = ue6.b0(this.j2, str);
                        M02 = ue6.M0(2131754479, null);
                    } else {
                        M0 = ue6.M0(2131745311, null);
                        b0 = ue6.b0(this.i2, str);
                        M02 = ue6.M0(2131745355, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = ue6.M0(2131745311, null);
                    b0 = ue6.b0(this.i2, ue6.M0(2131745616, null));
                    M02 = ue6.M0(2131745355, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = ue6.M0(2131745311, null);
                    b0 = ue6.b0(this.h2, rgc.r(X15));
                    M02 = ue6.M0(2131745355, null);
                }
                hd hdVar3 = alertDialog$Builder2.a;
                hdVar3.S = M0;
                hdVar3.U = gl.T2(b0);
                alertDialog$Builder2.j(M02, new ed() { // from class: wi3
                    @Override // ed
                    public final void r(hd hdVar4, int i2) {
                        yk3.this.k3(j, j2, false, y4cVar);
                    }
                });
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                if (showDialog(hdVar3) == null) {
                    hdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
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
        fk3 fk3Var;
        boolean z6;
        aoc aocVar;
        TLRPC.Chat chat;
        qj3 qj3Var;
        fk3 fk3Var2;
        fk3 fk3Var3;
        float f;
        nj3 nj3Var;
        fk3 fk3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            i3();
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
                    fk3Var = this.D0;
                    if (fk3Var != null) {
                        fk3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    aocVar = this.b0;
                    if (aocVar != null && fk3Var != null && !z5 && this.a3 == 0) {
                        aoc k = fk3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, vxe.e(-1, -1, or7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        gl.C2(aocVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((rk3) this.fragmentView).getKeyboardHeight());
                        fk3 fk3Var5 = this.D0;
                        fk3Var5.D0.clear();
                        fk3Var5.L();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        qj4 qj4Var = new qj4(R.drawable.search_users_filled, 4, bh3.t(chat));
                        qj4Var.f = this.b3;
                        B2(qj4Var);
                    } else if (this.Y2 != 0 && ((qj3Var = this.H3) == null || !qj3Var.c())) {
                        B2(new qj4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            fk3Var = this.D0;
            if (fk3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            aocVar = this.b0;
            if (aocVar != null) {
            }
            if (this.a0 != null) {
                gl.C2(aocVar);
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
        if (z7 && (fk3Var4 = this.D0) != null && fk3Var4.e0.M()) {
            gl.h3(getParentActivity(), this.classGuid);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
        }
        if (!z && (nj3Var = this.F0) != null && this.H0) {
            nj3Var.setVisibility(0);
        }
        Object[] objArr = wja.o() == 0 || !mb6.e(32768);
        if (z7) {
            if (z) {
                fk3 fk3Var6 = this.D0;
                if (fk3Var6 != null) {
                    fk3Var6.setVisibility(0);
                    fk3 fk3Var7 = this.D0;
                    fk3Var7.setPosition(0);
                    if (fk3Var7.e0.b() > 0) {
                        fk3Var7.f0.g1(0, 0);
                    }
                    a86 a86Var = fk3Var7.k0;
                    if (a86Var != null) {
                        a86Var.g1(0, 0);
                    }
                    a86 a86Var2 = fk3Var7.p0;
                    if (a86Var2 != null) {
                        a86Var2.g1(0, 0);
                    }
                    a86 a86Var3 = fk3Var7.w0;
                    if (a86Var3 != null) {
                        a86Var3.g1(0, 0);
                    }
                    fk3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                aoc aocVar2 = this.b0;
                if (aocVar2 != null) {
                    aocVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            fk3 fk3Var8 = this.D0;
            if (fk3Var8 != null) {
                cub.h(etb.d6, getResourceProvider(), fk3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            xk3 xk3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(xk3Var, (Property<xk3, Float>) property, z ? 0.0f : 1.0f));
            xk3[] xk3VarArr = this.f0;
            if (objArr == true) {
                xk3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(xk3VarArr[0], (Property<xk3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<xk3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            qj3 qj3Var2 = this.H3;
            if (qj3Var2 != null) {
                qj3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<qj3, Float>) property, z ? 0.0f : 1.0f));
            }
            fk3 fk3Var9 = this.D0;
            if (fk3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(fk3Var9, (Property<fk3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = gl.M(81.0f) + this.O + gl.M(48.0f);
                    fk3 fk3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(fk3Var10, this.J3, f, M));
                }
                fk3 fk3Var11 = this.D0;
                if (objArr == true) {
                    fk3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(fk3Var11, (Property<fk3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<fk3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new zh3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(q53.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new wj3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            xk3[] xk3VarArr2 = this.f0;
            if (z) {
                xk3VarArr2[0].a.h1();
            } else {
                uk3 uk3Var = xk3VarArr2[0].a;
                if (uk3Var.h1) {
                    uk3Var.h1 = false;
                    uk3Var.O0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            xk3[] xk3VarArr3 = this.f0;
            if (objArr == true) {
                xk3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                xk3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            fk3 fk3Var12 = this.D0;
            if (fk3Var12 != null) {
                fk3Var12.setAlpha(z ? 1.0f : 0.0f);
                fk3 fk3Var13 = this.D0;
                if (objArr == true) {
                    fk3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    fk3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            lk3 lk3Var = this.Y;
            if (lk3Var != null) {
                lk3Var.setTranslationY(u3() + (z ? -gl.M(36.0f) : 0));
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
        if (i2 >= 0 && (fk3Var3 = this.D0) != null) {
            fk3Var3.setPosition(fk3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (fk3Var2 = this.D0) != null) {
            fk3Var2.setPosition((fk3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        b3();
        q5();
    }

    public final void l3(Canvas canvas, int i) {
        wn5 wn5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, t3());
        float f = 1.0f;
        float f2 = 1.0f - this.z1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (wn5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) wn5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        fg7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || wja.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            y5a[] y5aVarArr = new y5a[1];
            TLRPC.User f = dgc.h(dgc.t0).f();
            era titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = gl.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - gl.M(16.0f);
                i = gl.M(4.0f) + (rect.centerX() - gl.M(16.0f));
                ym ymVar = this.G3;
                if (ymVar != null) {
                    ymVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            rj3 rj3Var = new rj3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), y5aVarArr);
            if (f != null && bh3.g(f.emoji_status) > 0) {
                rj3Var.setExpireDateHint(bh3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                rj3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                rj3Var.setSelected(drawable2 instanceof vl ? Long.valueOf(((vl) drawable2).h()) : null);
            }
            rj3Var.setSaveState(1);
            rj3Var.y(this.F3, titleTextView);
            sj3 sj3Var = new sj3(this, rj3Var);
            this.N0 = sj3Var;
            y5aVarArr[0] = sj3Var;
            sj3Var.showAsDropDown(this.actionBar, gl.M(16.0f), i2, 48);
            y5aVarArr[0].a();
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i >= xk3VarArr.length) {
                return;
            }
            int childCount = xk3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof tg3) {
                        tg3 tg3Var = (tg3) childAt;
                        if (tg3Var.getDialogId() == j) {
                            tg3Var.d0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void m4() {
        fg7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, yk3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = ae2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = ue6.a0(null, null, 2131754059, chat.title, rgc.k(X1, true));
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a02;
        SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, 2131754060, chat.title, rgc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = ue6.a0(null, null, 2131754062, rgc.k(X1, true), chat.title);
        } else {
            String k = rgc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = sg9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                rw6.r(1, V ? ue6.M0(2131751281, null) : ue6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                rw6.r(1, ue6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                rw6.r(1, ue6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                rw6.r(1, ue6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                rw6.r(1, ue6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                rw6.r(1, ue6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                rw6.r(1, ue6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                rw6.r(1, ue6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                rw6.r(1, ue6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                rw6.r(1, ue6.M0(2131744545, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                rw6.r(1, ue6.M0(2131748435, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((tg9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((tg9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = ue6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", gl.T2(a0));
        hdVar.U = TextUtils.concat(T2, charSequence);
        alertDialog$Builder.j(ue6.a0("Send", null, 2131745355, new Object[0]), new sd(runnable, (byte) 7));
        alertDialog$Builder.g(ue6.a0("Cancel", null, 2131752562, new Object[0]), new sd(runnable2, (byte) 8));
        showDialog(hdVar);
    }

    public final void n4(yj0 yj0Var) {
        ArrayList arrayList = yj0Var.c;
        if (arrayList.size() != 1) {
            pz4.a1(false, yj0Var);
            return;
        }
        m05 m05Var = new m05(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        m05Var.V0(true);
        showDialog(m05Var);
    }

    public final void n5(boolean z) {
        xk3[] xk3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            xk3VarArr = this.f0;
            if (i2 >= xk3VarArr.length) {
                break;
            }
            xk3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || xk3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = xk3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        lf7 lf7Var = (lf7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = lf7Var.d();
        xk3[] xk3VarArr2 = this.f0;
        if (d) {
            xk3 xk3Var = xk3VarArr2[c];
            xk3Var.s = this.T0;
            uk3 uk3Var = xk3Var.a;
            int i4 = uk3.C3;
            uk3Var.J1();
        } else {
            if (xk3VarArr2[c ^ 1].s == 7) {
                xk3VarArr2[c].s = 8;
            } else {
                xk3VarArr2[c].s = 7;
            }
            xk3VarArr2[c].a.setScrollEnabled(true);
            fg7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            lf7[] lf7VarArr = messagesController.N;
            lf7 lf7Var2 = lf7VarArr[c2];
            if (lf7Var2 != lf7Var) {
                lf7VarArr[c2] = lf7Var;
                int i5 = c2 ^ 1;
                if (lf7VarArr[i5] == lf7Var) {
                    lf7VarArr[i5] = null;
                }
                if (lf7VarArr[c2] != null) {
                    messagesController.h5(null);
                } else if (lf7Var2 != null) {
                    lf7Var2.k.clear();
                    lf7Var2.l.clear();
                }
            }
        }
        xk3[] xk3VarArr3 = this.f0;
        if (xk3VarArr3.length > 1) {
            xk3VarArr3[1].F = lf7Var.p;
        }
        xk3 xk3Var2 = xk3VarArr3[c];
        dj3 dj3Var = xk3Var2.d;
        dj3Var.h = xk3Var2.s;
        dj3Var.f();
        xk3 xk3Var3 = this.f0[c];
        zi3 zi3Var = xk3Var3.c;
        if (xk3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        zi3Var.g1(i, (int) this.O);
        M2(this.f0[c]);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList o3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.T1) != null) {
            return arrayList;
        }
        fg7 s1 = fg7.s1(k5.a(i).a);
        fl6 fl6Var = s1.R;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? s1.q4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new tk3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new tk3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && ae2.U(i, -dialog.id)) || (this.x2 && (ae2.m0(i, -dialog.id) || !ae2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new tk3(2));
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
            lf7 lf7Var = s1.N[i2 != 7 ? 1 : 0];
            return lf7Var == null ? s1.W0(i3) : this.T0 == 3 ? lf7Var.l : lf7Var.k;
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
                    if (user != null && !fl6Var.d(user.id) && A4(user)) {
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
                        if (chat != null && !fl6Var.d(-chat.id) && z4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (ae2.T(chat)) {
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
                if (X12 != null && !rgc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (rgc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (rgc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!rgc.C(X12.id) && !fg7.K2(X12)) {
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
                if (M0 != null && !ae2.V(M0)) {
                    if (r9) {
                        if (ae2.n0(M0)) {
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
                if (M02 != null && !ae2.V(M02)) {
                    if (r9) {
                        if (ae2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!ae2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && ae2.n0(M02)) {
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
        fg7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.t4);
        }
        return this.Z3;
    }

    public final void o4() {
        ak0 a = ak0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        yj0 yj0Var = a.c;
        if (yj0Var != null && !set.contains(yj0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = fg7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            or7.f(i).k(or7.j5, new Object[0]);
        }
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        h31 G = p31.b0(this).G(R.raw.gift, 4, ue6.M0(2131753315, null));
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
        z0a z0aVar = this.a0;
        float measuredHeight = (z0aVar == null || z0aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? gl.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + nf4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        lk3 lk3Var = this.Y;
        float M2 = gl.M(4.0f) * ((lk3Var == null || lk3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + gl.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        bl3 bl3Var = this.L1;
        if (bl3Var != null) {
            bl3Var.setTranslationY(gl.S1(f3 - M2, (-gl.M(3.0f)) - (this.b0 == null ? gl.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        al3 al3Var = this.M1;
        if (al3Var != null) {
            al3Var.setTranslationY(f10 - M2);
            float V1 = gl.V1(Math.min(f6, f4), gl.M(7.0f), gl.M(50.0f));
            al3 al3Var2 = this.M1;
            float min = Math.min(gl.M(40.0f), (f7 + f5) - V1);
            Matrix matrix = al3Var2.b;
            if (al3Var2.e != V1 || al3Var2.f != min) {
                al3Var2.e = V1;
                al3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = al3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                al3Var2.invalidate();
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
            hx5 hx5Var = this.M0;
            if (hx5Var == null) {
                mk3 mk3Var = this.A0;
                if (mk3Var == null || !mk3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            mk3 mk3Var2 = this.A0;
                            if (mk3Var2 != null && mk3Var2.getVisibility() == 0 && !this.j3) {
                                mk3 mk3Var3 = this.A0;
                                if (!mk3Var3.Q && !this.o3) {
                                    ArrayList arrayList = mk3Var3.h;
                                    if (!arrayList.isEmpty() && mk3Var3.M != ((bi4) arrayList.get(0)).a) {
                                        if (z) {
                                            mk3 mk3Var4 = this.A0;
                                            ArrayList arrayList2 = mk3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                mk3Var4.i((bi4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            gj3 gj3Var = this.D1;
                            if (gj3Var == null || !gj3Var.U0()) {
                                nj3 nj3Var = this.F0;
                                if (nj3Var.P != 0 || nj3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                nj3Var.h.C0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        fk3 fk3Var = this.D0;
                        if (fk3Var != null && fk3Var.getVisibility() == 0) {
                            this.D0.R(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    mk3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                hx5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            fk3 fk3Var2 = this.D0;
            if (fk3Var2 != null) {
                fk3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        sb sbVar;
        mk3 mk3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (mk3Var = this.A0) != null && mk3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        kj5 kj5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = fg7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                fg7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (kj5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            kj5Var.w();
        }
        gl.e3(new hi3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        hd hdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (hdVar = this.V1) != null && dialog == hdVar && getParentActivity() != null) {
            C2(false);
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
            this.W1 = fg7.f1().getBoolean("askAboutContacts", true);
            wja.t();
        }
        or7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new sda(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.d(or7.l4);
            if (!this.n2) {
                this.L3.d(or7.L4);
                this.L3.d(or7.D4);
                this.L3.b(or7.Q2);
                this.L3.b(or7.d2);
            }
            sda sdaVar = this.L3;
            sdaVar.b(or7.r);
            sdaVar.b(or7.N2);
            sdaVar.b(or7.O2);
            sdaVar.b(or7.P2);
            sdaVar.b(2);
            sdaVar.b(or7.Y);
            sdaVar.b(or7.N);
            sdaVar.b(or7.H2);
            sdaVar.b(or7.h0);
            sdaVar.b(or7.f0);
            sdaVar.b(or7.I);
            sdaVar.b(or7.J);
            sdaVar.b(or7.L);
            sdaVar.b(or7.P0);
            sdaVar.b(or7.s0);
            sdaVar.b(or7.t5);
            sdaVar.b(or7.S0);
            sdaVar.b(or7.T1);
            sdaVar.b(or7.e5);
            sdaVar.b(or7.J2);
            sdaVar.b(or7.d0);
            sdaVar.b(or7.s1);
            sdaVar.b(or7.b5);
            sdaVar.b(or7.c5);
            sdaVar.b(or7.M);
            sdaVar.b(or7.p5);
            sdaVar.b(or7.i5);
            this.L3.d(or7.n0);
        }
        sda sdaVar2 = this.L3;
        sdaVar2.b(or7.v);
        sdaVar2.b(or7.V4);
        sdaVar2.b(or7.d5);
        sdaVar2.b(or7.T);
        sdaVar2.b(or7.O4);
        sdaVar2.b(or7.w5);
        sdaVar2.b(or7.y5);
        sdaVar2.b(or7.a3);
        sdaVar2.b(or7.e3);
        sdaVar2.b(or7.j5);
        sdaVar2.b(or7.z3);
        sdaVar2.b(or7.B3);
        sdaVar2.b(or7.V5);
        sdaVar2.b(or7.W5);
        sdaVar2.b(or7.R3);
        sdaVar2.b(or7.S3);
        if (this.T0 == 0) {
            this.L3.b(or7.C5);
            this.L3.b(or7.P1);
        }
        x4(getAccountInstance());
        ebb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new iab(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            ja3 ja3Var = this.X3;
            if (ja3Var.getParent() != null) {
                ((ViewGroup) ja3Var.getParent()).removeView(ja3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            ebb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            hy9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        ak0 a = ak0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = r11.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new xe(a, (byte) 3));
            }
        }
        this.o4 = this.X ? gl.M(72.0f) : 0;
        this.p4 = this.X ? gl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        gl.r(this.T3);
        gl.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        sda sdaVar = this.L3;
        if (sdaVar != null) {
            sdaVar.a();
            this.L3 = null;
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.g1();
        }
        rja rjaVar = this.I2;
        if (rjaVar != null) {
            rjaVar.j();
        }
        bi3 bi3Var = this.J2;
        if (bi3Var != null) {
            gl.r(bi3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = p05.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            gj3 gj3Var = this.D1;
            int i = 0;
            if (gj3Var == null || !gj3Var.U0()) {
                while (true) {
                    xk3[] xk3VarArr = this.f0;
                    if (i >= xk3VarArr.length) {
                        break;
                    }
                    xk3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    h31 h31Var = this.q3;
                    if (h31Var != null) {
                        h31Var.l();
                    }
                }
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                h31 h31Var2 = this.q3;
                if (h31Var2 != null) {
                    h31Var2.l();
                }
            }
            fk3 fk3Var2 = this.D0;
            if (fk3Var2 != null) {
                fk3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gl.r(this.Q3);
        this.P3.y();
        h31 h31Var = this.T;
        if (h31Var != null) {
            h31Var.b();
            this.T = null;
        }
        qj3 qj3Var = this.H3;
        if (qj3Var != null) {
            qj3Var.r = true;
            xj3 xj3Var = qj3Var.a;
            if (xj3Var != null) {
                xj3Var.onPause();
            }
        }
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.i1();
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
            xk3[] xk3VarArr = this.f0;
            if (i >= xk3VarArr.length) {
                return;
            }
            xk3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kb0 kb0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (kb0Var = FilesMigrationService.e) == null) {
                    return;
                }
                kb0Var.y0();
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
                            pt7.n(this.currentAccount).Y();
                            break;
                        } else {
                            ys7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            hq5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            gl.d3(new hi3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = fg7.f1().edit();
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
        yk3 yk3Var;
        xk3 xk3Var;
        dj3 dj3Var;
        c2a c2aVar;
        sb sbVar;
        super.onResume();
        w4();
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            ArrayList arrayList = nj3Var.y;
            ebb ebbVar = nj3Var.s;
            ebbVar.k(ebbVar.g);
            ebbVar.k(ebbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = ebbVar.x(((rh3) arrayList.get(i)).c);
                if (x != null) {
                    ebbVar.Z(x);
                }
            }
        }
        qj3 qj3Var = this.H3;
        if (qj3Var != null) {
            qj3Var.r = false;
            xj3 xj3Var = qj3Var.a;
            if (xj3Var != null) {
                xj3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i2 >= xk3VarArr.length) {
                    break;
                }
                xk3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    xk3[] xk3VarArr2 = this.f0;
                    if (i3 >= xk3VarArr2.length) {
                        break;
                    }
                    xk3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        fk3 fk3Var = this.D0;
        if (fk3Var != null && (c2aVar = fk3Var.e0) != null) {
            c2aVar.f();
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
                boolean z3 = (i4 <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                yk3Var = this;
                zv2 zv2Var = new zv2(yk3Var, z4, z2, z3, parentActivity);
                if (yk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                gl.e3(zv2Var, j);
            } else {
                yk3Var = this;
            }
        } else {
            yk3Var = this;
            if (!yk3Var.n2 && yk3Var.Y2 == 0 && yk3Var.a3 == 0 && d9f.b() && !d9f.a()) {
                if (yk3Var.getParentActivity() == null) {
                    return;
                }
                if (!fg7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
                    int i5 = etb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, yk3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, yk3Var.getResourceProvider());
                    String M0 = ue6.M0(2131747012, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    alertDialog$Builder.j(ue6.M0(2131747014, null), new di3(yk3Var, b));
                    alertDialog$Builder.g(ue6.M0(2131751729, null), new jb3((byte) 17));
                    yk3Var.showDialog(hdVar);
                }
            } else if (yk3Var.Y2 == 0 && yk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (yk3Var.getParentActivity() == null) {
                    return;
                }
                if (!fg7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yk3Var.getParentActivity());
                    int i6 = etb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, yk3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, yk3Var.getResourceProvider());
                    String M02 = ue6.M0(2131747028, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.U = M02;
                    alertDialog$Builder2.j(ue6.M0(2131747014, null), new di3(yk3Var, b2));
                    alertDialog$Builder2.g(ue6.M0(2131751729, null), new jb3((byte) 18));
                    yk3Var.showDialog(hdVar2);
                }
            }
        }
        yk3Var.e5();
        if (yk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                xk3[] xk3VarArr3 = yk3Var.f0;
                if (i7 >= xk3VarArr3.length) {
                    break;
                }
                xk3 xk3Var2 = xk3VarArr3[i7];
                if (xk3Var2.s == 0 && xk3Var2.w == 2 && xk3Var2.c.K0() == 0 && yk3Var.y3()) {
                    yk3Var.f0[i7].c.g1(1, (int) yk3Var.O);
                }
                xk3[] xk3VarArr4 = yk3Var.f0;
                if (i7 == 0) {
                    xk3VarArr4[i7].d.getClass();
                } else {
                    xk3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        yk3Var.g5();
        yk3Var.setBulletinDelegate(new fy(yk3Var, b2));
        if (yk3Var.s3) {
            gl.W2(yk3Var.getParentActivity(), yk3Var.classGuid);
        }
        yk3Var.G5(0, false);
        yk3Var.w5(false, true);
        yk3Var.E5(false);
        yk3Var.N2();
        yk3Var.X2();
        if (yk3Var.A0 == null || (xk3Var = yk3Var.f0[0]) == null || (dj3Var = xk3Var.d) == null) {
            return;
        }
        int i8 = dj3Var.h;
        if (i8 == 7 || i8 == 8) {
            lf7 lf7Var = yk3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (lf7Var != null) {
                yk3Var.A0.k(lf7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (wja.o() <= 0) {
            boolean z2 = r11.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(etb.d6));
            H2();
            r5();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sb sbVar;
        yk3 yk3Var;
        qj3 qj3Var = this.H3;
        if (qj3Var == null || !qj3Var.c()) {
            if (z && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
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
        if (!z && (yk3Var = this.Z2) != null) {
            yk3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        qj3 qj3Var = this.H3;
        if (qj3Var == null || !qj3Var.c()) {
            sb sbVar = this.L0;
            if (sbVar != null && sbVar.getVisibility() == 0) {
                sb sbVar2 = this.L0;
                if (z) {
                    sbVar2.setAlpha(1.0f - f);
                } else {
                    sbVar2.setAlpha(f);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        }
        X2();
    }

    public final float p3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - t3()) * this.r.e;
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            h31 I = p31.b0(this).I(R.raw.gift, ue6.M0(2131746572, null), ue6.M0(2131746571, null));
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
            getMessagesStorage().l2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            et2.u(null, 2131743521, p31.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ue6.M0(2131746568, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131746569, null);
            alertDialog$Builder.j(ue6.M0(2131747545, null), null);
            showDialog(hdVar);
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
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        mk3 mk3Var;
        bi4 e;
        mk3 mk3Var2;
        bi4 e2;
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(((Long) arrayList.get(i)).longValue());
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
                if (!bh3.D(j2) || j2 == j || j2 == 489000 || fg7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (rw6.w("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (bh3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().t2;
                        int i9 = fg7.s5;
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
                        } else if (ae2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = bh3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (bh3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !bh3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = fg7.s5;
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
        r7 r7Var3 = this.l1;
        if (r7Var3 != null) {
            if (i2 != size || i3 > 0) {
                r7Var3.setVisibility(8);
            } else {
                r7Var3.setVisibility(0);
            }
        }
        a8 a8Var2 = this.t1;
        if (a8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                a8Var2.setVisibility(0);
                int i12 = this.T2;
                a8 a8Var3 = this.t1;
                if (i12 != 0) {
                    a8Var3.setText(ue6.M0(2131752045, null));
                } else {
                    a8Var3.setText(ue6.M0(2131752046, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = ue6.M0(2131743557, null);
                this.s1.j(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                mk3 mk3Var3 = this.A0;
                if (mk3Var3 == null || mk3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = ue6.M0(2131754157, null);
                this.s1.j(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                mk3 mk3Var4 = this.A0;
                if (mk3Var4 == null || mk3Var4.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else {
                a8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        r7 r7Var4 = this.m1;
        if (r7Var4 != null && this.p1 != null) {
            if (this.Q2 + i6 == size && this.a3 == 0) {
                mk3 mk3Var5 = this.A0;
                if (mk3Var5 == null || mk3Var5.getVisibility() != 0) {
                    this.m1.setVisibility(0);
                    this.p1.setVisibility(8);
                } else {
                    this.p1.setVisibility(0);
                    this.m1.setVisibility(8);
                }
            } else {
                r7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        a8 a8Var5 = this.v1;
        if (a8Var5 != null) {
            if (i7 != 0) {
                a8Var5.setVisibility(8);
            } else {
                a8Var5.setVisibility(0);
            }
        }
        if (this.r1 != null) {
            mk3 mk3Var6 = this.A0;
            boolean z4 = mk3Var6 == null || mk3Var6.getVisibility() != 0 || ((e2 = (mk3Var2 = this.A0).e()) != null && e2.a == mk3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= o3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (mk3Var = this.A0).e()) != null && e.a == mk3Var.M) {
                            int i13 = bj4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().G0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                lf7 lf7Var = (lf7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!bj4.y0(this, lf7Var, arrayList6, true, true).isEmpty() && !lf7Var.d()) {
                                    arrayList4.add(lf7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                r7Var = this.n1;
                if (r7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    r7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(ue6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(ue6.M0(2131752132, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(ue6.M0(2131748424, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(ue6.M0(2131748423, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        a8Var.setVisibility(8);
                    }
                }
                r7Var2 = this.m1;
                if (r7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    r7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(ue6.M0(2131746951, null));
                    this.p1.setText(ue6.M0(2131751410, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(ue6.M0(2131743487, null));
                    this.p1.setText(ue6.M0(2131751409, null));
                    return;
                }
            }
            a8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        r7Var = this.n1;
        if (r7Var != null) {
        }
        a8Var = this.u1;
        if (a8Var != 0) {
        }
        r7Var2 = this.m1;
        if (r7Var2 != null) {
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
                xk3[] xk3VarArr = this.f0;
                if (i >= xk3VarArr.length) {
                    break;
                }
                xk3VarArr[i].d.getClass();
                i++;
            }
        }
        kj5 kj5Var = this.q0;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        kj5 kj5Var2 = this.r0;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        h31.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return gl.M(48.0f);
        }
        return gl.M(48.0f) + gl.M(81.0f);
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
        getConnectionsManager().sendRequest(updatebirthday, new qn0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [atb, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        boolean z2;
        l9 l9Var;
        qj3 qj3Var;
        yx4 yx4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z3;
        boolean z4;
        qj3 qj3Var2;
        long j;
        yj0 b;
        ?? r7;
        String G;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        xl3 xl3Var = this.O1;
        boolean z5 = false;
        r7 = false;
        boolean z6 = false;
        if (xl3Var != null) {
            try {
                ((t69) ((bc0) xl3Var.h.getImageReceiver().n0).K).M(null);
            } catch (Exception unused) {
            }
            xl3 xl3Var2 = this.O1;
            xl3Var2.setCompact(false);
            xl3Var2.a(dgc.t0, null);
            ne0 ne0Var = xl3Var2.h;
            ne0Var.setVisibility(8);
            ne0Var.b();
        }
        byte b2 = 2;
        long j4 = 0;
        final byte b3 = 1;
        if (!isInPreviewMode()) {
            byte b4 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new ci3(this, b4));
                this.O1.c(ue6.M0(2131754696, null), ue6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new ci3(this, (byte) 19));
                this.O1.b(yw3.p(ue6.M0(2131747344, null), this.O1.c, new hi3(this, b4)), ue6.M0(2131747345, null));
                this.O1.setOnCloseListener(new ci3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new ci3(this, (byte) 26));
                this.O1.b(yw3.p(ue6.M0(2131749288, null), this.O1.c, new hi3(this, b4)), ue6.M0(2131749292, null));
                this.O1.setOnCloseListener(new ci3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().x3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                z77.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable A5 = z77.A5(yw3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                z77.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(A5, z77.A5(yw3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                xl3 xl3Var3 = this.O1;
                final byte b5 = z5 ? (byte) 1 : (byte) 0;
                xl3Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ti3
                    public final /* synthetic */ yk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        yk3 yk3Var = this.b;
                        switch (b6) {
                            case 0:
                                y01.u(yk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                yk3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: ti3
                    public final /* synthetic */ yk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        yk3 yk3Var = this.b;
                        switch (b6) {
                            case 0:
                                y01.u(yk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                yk3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && fg7.s1(this.currentAccount).v3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    j2b v = j2b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = bh3.n(starsSubscription.peer);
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
                            j2b v2 = j2b.v(this.currentAccount, false);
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
                                    TLRPC.Peer peer = starsSubscription2.peer;
                                    Object[] objArr = z6 ? 1 : 0;
                                    long n2 = bh3.n(peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(n2));
                                        if (X1 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(rgc.r(X1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    } else {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-n2));
                                        if (M0 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(M0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            boolean z7 = z6;
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: ui3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    yk3 yk3Var = yk3.this;
                                    new c4b(yk3Var.getParentActivity(), yk3Var.getResourceProvider(), j2, 2, sb3, new wh3(yk3Var, (byte) 21), j3).show();
                                }
                            });
                            xl3 xl3Var4 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            Object[] objArr2 = new Object[1];
                            objArr2[z7 ? 1 : 0] = sb3;
                            xl3Var4.b(m4b.b1(z7, ue6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', objArr2), 0.72f, null), ue6.M0(2131744633, null));
                            this.O1.setOnCloseListener(new ci3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().N3() && (b = ak0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().w3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            yj0 b6 = ak0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b6.c;
                            this.O1.setOnClickListener(new pf3(this, b6, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            xl3 xl3Var5 = this.O1;
                            if (arrayList3.size() == 1) {
                                r7 = 0;
                                G = ue6.a0(null, null, 2131753691, rgc.l((TLRPC.User) arrayList3.get(0)));
                            } else {
                                r7 = 0;
                                G = ue6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]);
                            }
                            xl3Var5.b(yw3.p(gl.O2(G, etb.I6, 2, r7, r7), this.O1.c, new hi3(this, b4)), ue6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new ci3(this, (byte) 14));
                            j2b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && fg7.s1(this.currentAccount).v3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            pw2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new ci3(this, (byte) 15));
                            this.O1.b(yw3.p(ue6.M0(2131753697, null), this.O1.c, new hi3(this, b4)), ue6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new ci3(this, (byte) 16));
                        } else if (!((fg7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? fg7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new i10((byte) 3));
                            this.O1.b(yw3.m(gl.O2(ue6.M0(2131749454, null), etb.I6, 2, null, null), null, false, null, 0), ue6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new ci3(this, (byte) 17));
                        } else if (!fg7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j && fg7.s1(this.currentAccount).v3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && nv6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new ci3(this, (byte) 18));
                            this.O1.b(gl.O2(ue6.a0(null, null, 2131745778, nv6.d0(this.currentAccount).i0(false)), etb.I6, 2, null, null), ue6.M0(2131745779, null));
                        } else if (fg7.s1(this.currentAccount).M3() || this.Y2 != 0 || this.a3 != j || ((!(fg7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!fg7.s1(this.currentAccount).v3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!dgc.h(this.currentAccount).p() ? nv6.d0(this.currentAccount).i0(false) == null : r11.b() || nv6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    fg7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > fg7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new ci3(this, (byte) 22));
                                    this.O1.b(gl.O2(ue6.a0(null, null, 2131752005, gl.j0(this.Q1.longValue(), false, false)), etb.I6, 2, null, null), ue6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && fg7.s1(this.currentAccount).v3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new ci3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                bc0 bc0Var = new bc0((atb) null);
                                bc0Var.setBounds(0, 0, gl.M(36.0f), gl.M(36.0f));
                                long e = getUserConfig().e();
                                bc0Var.A = true;
                                bc0Var.b = true;
                                bc0Var.c = false;
                                int i4 = etb.p8[bc0.d(e)];
                                atb atbVar = bc0Var.z;
                                bc0Var.d = etb.v0(i4, atbVar);
                                bc0Var.e = etb.v0(etb.q8[bc0.d(e)], atbVar);
                                bc0Var.n = (byte) 0;
                                bc0Var.m = false;
                                bc0.a("", "", "", bc0Var.q);
                                bc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(bc0Var);
                                this.O1.b(yw3.p(ue6.M0(2131749047, null), this.O1.c, new hi3(this, b4)), ue6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new ci3(this, (byte) 24));
                            } else {
                                if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                    for (String str : fg7.s1(this.currentAccount).v3) {
                                        org.telegram.messenger.a.a.getClass();
                                    }
                                }
                                z5 = false;
                            }
                        } else {
                            this.C3 = fg7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new ci3(this, (byte) 21));
                            this.O1.b(gl.O2(ue6.a0(null, null, this.C3 ? 2131745649 : 2131743448, nv6.d0(this.currentAccount).i0(false)), etb.I6, 2, null, null), ue6.M0(this.C3 ? 2131743451 : 2131745650, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new l1b(v, b2));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((fg7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? fg7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z5 = true;
        }
        qj3 qj3Var3 = this.H3;
        qm0 qm0Var = this.b;
        if ((qj3Var3 != null && qj3Var3.c()) || qm0Var.f) {
            z5 = false;
        }
        this.L1.j(this.O1, z5, true);
        L2(true);
        if (this.fragmentView != null && this.L1 != null) {
            boolean z8 = !isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((qj3Var2 = this.H3) == null || !qj3Var2.c()) && !qm0Var.f;
            if (z8) {
                if (this.P1 == null) {
                    cec cecVar = new cec(getParentActivity());
                    this.P1 = cecVar;
                    this.L1.addView(cecVar);
                }
                cec cecVar2 = this.P1;
                int i5 = this.currentAccount;
                TextView textView = cecVar2.c;
                TextView textView2 = cecVar2.b;
                ArrayList arrayList4 = fg7.s1(i5).R1().b;
                bec becVar = cecVar2.d;
                becVar.setText(ue6.M0(2131743552, null));
                becVar.a(false, false);
                bec becVar2 = cecVar2.e;
                becVar2.setText(ue6.M0(2131743542, null));
                becVar2.a(false, false);
                if (arrayList4 != null) {
                    if (arrayList4.size() == 1) {
                        zdc zdcVar = (zdc) arrayList4.get(0);
                        boolean z9 = zdcVar.a;
                        String str2 = zdcVar.f;
                        textView2.setText(ue6.M0(z9 ? 2131743532 : 2131743533, null));
                        String valueOf = String.valueOf(zdcVar.e);
                        if (!TextUtils.isEmpty(str2) && !valueOf.isEmpty()) {
                            valueOf = valueOf.concat(", ");
                        }
                        String i6 = m00.i(valueOf, str2);
                        if (zdcVar.a) {
                            textView.setText(ue6.a0(null, null, 2131743534, "@" + bh3.s(zdcVar.c), i6));
                            z4 = true;
                        } else {
                            textView.setText(ue6.a0(null, null, 2131743535, i6));
                            z4 = false;
                        }
                        z3 = z4;
                        becVar.setOnClickListener(new jm1(this, z3, i5, arrayList4));
                        becVar2.setOnClickListener(new zd((Object) cecVar2, i5, (Object) arrayList4, (byte) 20));
                    } else if (arrayList4.size() > 1) {
                        textView2.setText(ue6.M0(2131743533, null));
                        String str3 = ((zdc) arrayList4.get(0)).f;
                        int i7 = 1;
                        while (true) {
                            if (i7 >= arrayList4.size()) {
                                break;
                            }
                            if (!TextUtils.equals(str3, ((zdc) arrayList4.get(i7)).f)) {
                                str3 = null;
                                break;
                            }
                            i7++;
                        }
                        if (str3 == null) {
                            textView.setText(ue6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                        } else {
                            textView.setText(ue6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str3));
                        }
                    }
                }
                z3 = false;
                becVar.setOnClickListener(new jm1(this, z3, i5, arrayList4));
                becVar2.setOnClickListener(new zd((Object) cecVar2, i5, (Object) arrayList4, (byte) 20));
            }
            cec cecVar3 = this.P1;
            if (cecVar3 != null) {
                this.L1.j(cecVar3, z8, true);
            }
        }
        if (this.fragmentView == null || this.L1 == null) {
            return;
        }
        if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
            cy4 giftAuctionsController = getGiftAuctionsController();
            if (!giftAuctionsController.d) {
                SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().Y3;
                if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                    giftAuctionsController.d = true;
                    TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                    ArrayList arrayList5 = new ArrayList();
                    LongSparseArray longSparseArray = giftAuctionsController.b;
                    int size = longSparseArray.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        zx4 zx4Var = (zx4) longSparseArray.valueAt(i8);
                        yx4 yx4Var2 = zx4Var.b;
                        if (yx4Var2 != null && !yx4Var2.f() && (tL_starGiftAuctionState = (yx4Var = zx4Var.b).f) != null && (i = yx4Var.e.bid_date) > 0) {
                            arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                        }
                    }
                    Collections.sort(arrayList5);
                    int size2 = arrayList5.size();
                    long j9 = 0;
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList5.get(i9);
                        i9++;
                        Long l = (Long) obj;
                        j9 = nv6.r(nv6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                    }
                    tL_getStarGiftActiveAuctions.hash = j9;
                    z = false;
                    giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new hc(0 == true ? 1 : 0), new ew4((Object) giftAuctionsController, (byte) 1));
                    if (!giftAuctionsController.c.isEmpty() && (((qj3Var = this.H3) == null || !qj3Var.c()) && !qm0Var.f)) {
                        z2 = true;
                        if (z2 && this.N1 == null) {
                            l9 l9Var2 = new l9(getParentActivity(), this.currentAccount);
                            this.N1 = l9Var2;
                            this.L1.addView(l9Var2);
                        }
                        l9Var = this.N1;
                        if (l9Var != null) {
                            this.L1.j(l9Var, z2, true);
                            return;
                        }
                        return;
                    }
                }
            }
            z = false;
            if (!giftAuctionsController.c.isEmpty()) {
                z2 = true;
                if (z2) {
                    l9 l9Var22 = new l9(getParentActivity(), this.currentAccount);
                    this.N1 = l9Var22;
                    this.L1.addView(l9Var22);
                }
                l9Var = this.N1;
                if (l9Var != null) {
                }
            }
        } else {
            z = false;
        }
        z2 = z;
        if (z2) {
        }
        l9Var = this.N1;
        if (l9Var != null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return gl.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        q5();
        h31 K = p31.b0(this).K(R.raw.chats_infotip, ue6.M0(2131753699, null), ue6.M0(2131745210, null), new wh3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        c1a c1aVar;
        uk3 uk3Var;
        try {
            gj3 gj3Var = this.D1;
            if (gj3Var != null && gj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(etb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(etb.y8));
            }
            mk3 mk3Var = this.A0;
            int i = 0;
            if (mk3Var != null && (mk3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? etb.xi : etb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(etb.Q8), false);
                    this.actionBar.P(getThemedColor(etb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(etb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    xk3[] xk3VarArr = this.f0;
                    if (i >= xk3VarArr.length) {
                        break;
                    }
                    xk3 xk3Var = xk3VarArr[i];
                    if (xk3Var != null && (uk3Var = xk3Var.a) != null) {
                        uk3Var.setGlowColor(getThemedColor(etb.d6));
                    }
                    i++;
                }
            }
            fk3 fk3Var = this.D0;
            if (fk3Var != null && (c1aVar = fk3Var.b0) != null) {
                c1aVar.setGlowColor(getThemedColor(etb.d6));
            }
            ij3 ij3Var = this.E1;
            if (ij3Var != null) {
                ij3Var.setScrimViewBackgroundColor(getThemedColor(etb.d6));
            }
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.i(getThemedColor(etb.wj));
            }
            kj5 kj5Var2 = this.r0;
            if (kj5Var2 != null) {
                kj5Var2.i(getThemedColor(etb.wj));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final lf7 s3(xk3 xk3Var) {
        if (xk3Var == null) {
            return null;
        }
        int i = xk3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[xk3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        q5();
        h31 G = p31.b0(this).G(R.raw.gift, 4, ue6.M0(2131753315, null));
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
        lf7 lf7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        qj3 qj3Var = this.H3;
        if (qj3Var == null || !qj3Var.c()) {
            hx5 hx5Var = this.M0;
            String str = null;
            if (hx5Var != null) {
                hx5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            qm0 qm0Var = this.r;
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
                        dj3 dj3Var = this.f0[0].d;
                        dj3Var.h = 0;
                        dj3Var.f();
                        xk3 xk3Var = this.f0[0];
                        xk3Var.s = this.T0;
                        xk3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    xk3 xk3Var2 = this.f0[1];
                    xk3Var2.h = 0;
                    dj3 dj3Var2 = xk3Var2.d;
                    dj3Var2.h = 0;
                    dj3Var2.f();
                    xk3 xk3Var3 = this.f0[1];
                    xk3Var3.s = this.T0;
                    xk3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            qm0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        xk3[] xk3VarArr = this.f0;
                        if (i >= xk3VarArr.length) {
                            break;
                        }
                        xk3 xk3Var4 = xk3VarArr[i];
                        if (xk3Var4.s == 0 && xk3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                        qm0Var.a(this.x, z9);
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
                mk3 mk3Var = this.A0;
                mk3Var.h.clear();
                mk3Var.l0.clear();
                mk3Var.n0.clear();
                mk3Var.o0.clear();
                mk3Var.p0.clear();
                mk3Var.q0.clear();
                mk3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((lf7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, ue6.M0(2131750764, str), null, false, true, ((lf7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        lf7 lf7Var2 = (lf7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, lf7Var2.o, lf7Var2.b, lf7Var2.c, lf7Var2.n, false, ((lf7) T0.get(i2)).p);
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
                            mk3 mk3Var2 = this.A0;
                            if (mk3Var2.k(mk3Var2.m0.get(currentTabId, -1))) {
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
                    xk3[] xk3VarArr2 = this.f0;
                    if (i3 >= xk3VarArr2.length) {
                        break;
                    }
                    if (xk3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                mk3 mk3Var3 = this.A0;
                mk3Var3.G.setItemAnimator(z8 ? mk3Var3.u0 : null);
                mk3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                mk3 mk3Var4 = this.A0;
                int currentTabId2 = mk3Var4.getCurrentTabId();
                ArrayList arrayList = mk3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((bi4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((bi4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    mk3 mk3Var5 = this.A0;
                    ArrayList arrayList2 = mk3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        mk3Var5.i((bi4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (lf7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    lf7 lf7Var3 = (lf7) T0.get(i6);
                    if (lf7Var3 == null || lf7Var3.a != lf7Var.a) {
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
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            if (!this.H0 || z) {
                nj3Var.setVisibility(8);
            } else {
                nj3Var.setVisibility(0);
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
        sj3 sj3Var;
        tl tlVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (sj3Var = this.N0) != null && (sj3Var.getContentView() instanceof i6a)) {
            era titleTextView = this.actionBar.getTitleTextView();
            i6a i6aVar = (i6a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                tlVar = this.F3;
            }
            tlVar = null;
            i6aVar.y(tlVar, titleTextView);
        }
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            hn hnVar = nj3Var.U;
            nj3Var.V.a(i == 2131751762 ? gl.F2(ue6.M0(2131743753, null), true, gl.M(2.6666667f), gl.M(2.0f)) : null, true);
            if (str != null) {
                nj3Var.h0 = true;
                if (nj3Var.i0 != i) {
                    nj3Var.i0 = i;
                    hnVar.c(ue6.M0(i, str), !ue6.a0, true);
                }
            } else {
                nj3Var.h0 = false;
                nj3Var.i0 = 0;
                hnVar.c(nj3Var.g0, !ue6.a0, true);
            }
            nj3Var.a.a(nj3Var.h0, true);
            nj3Var.M0.F(hnVar);
        }
    }

    public final float t3() {
        qj3 qj3Var = this.H3;
        if (qj3Var == null || !qj3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void t4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        fk3 fk3Var;
        boolean z4;
        aoc aocVar;
        if (!this.s3 || this.n2 || (fk3Var = this.D0) == null) {
            return;
        }
        ArrayList<qj4> currentSearchFilters = fk3Var.getCurrentSearchFilters();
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
                this.c0.J1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.J1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                aocVar = this.b0;
                if (aocVar != null) {
                    aocVar.b(z4, true);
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
        aocVar = this.b0;
        if (aocVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // km6
    public final void u() {
        R4(true, true);
    }

    public final float u3() {
        return -gl.V1(this.b.e, gl.M(4.0f), gl.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        fg7.s1(this.currentAccount).v4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.setTranslationY(f);
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.setTranslationY(f - gl.M(52.0f));
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.setTranslationY(f - gl.M(52.0f));
            }
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            lk3 lk3Var = this.Y;
            qm0 qm0Var = this.b;
            lk3Var.setBlurredBackgroundVisibility(qm0Var.e);
            float a = wqe.a(qm0Var.e);
            ne0 ne0Var = this.d3;
            if (ne0Var != null) {
                ne0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float S1 = gl.S1(0.9f, 1.0f, a);
                this.w0.setScaleX(S1);
                this.w0.setScaleY(S1);
                this.w0.setAlpha(a);
                this.w0.setVisibility(a > 0.0f ? 0 : 8);
                this.x0.setAlpha(a);
                this.x0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            Y2();
            a3();
            return;
        }
        if (i == 3) {
            W2();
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
            V2();
            return;
        }
        if (i == 6) {
            Y2();
            a3();
        } else {
            if (i == 7) {
                R2();
                return;
            }
            if (i == 8) {
                Q2();
                b3();
            } else if (i == 9) {
                b3();
            }
        }
    }

    public final ebb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        fg7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.e(z3, z);
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.e(z3, z);
        }
    }

    public final UndoView w3() {
        j3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            rk3 rk3Var = (rk3) this.fragmentView;
            rk3Var.removeView(undoViewArr[0]);
            rk3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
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
        xk3 xk3Var;
        if (this.T0 != 0) {
            return;
        }
        hi3 hi3Var = this.Q3;
        gl.r(hi3Var);
        gl.e3(hi3Var, 500L);
        xk3[] xk3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        uk3 uk3Var = (xk3VarArr == null || (xk3Var = xk3VarArr[0]) == null) ? null : xk3Var.a;
        if (gl.P1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        sda sdaVar = this.P3;
        if (uk3Var != null && !this.s3 && uk3Var.getScrollState() == 0) {
            eo3 eo3Var = bc4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof lm6) && ((lm6) eVar).c0() == this) {
                        e = bc4.e(eVar) && !bc4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = uk3Var.getPaddingTop() + this.O;
                            float height = uk3Var.getHeight() - uk3Var.getPaddingBottom();
                            i = 0;
                            while (i < uk3Var.getChildCount()) {
                                View childAt = uk3Var.getChildAt(i);
                                if ((childAt instanceof tg3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((tg3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (ae2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().S.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    z77 z77Var = (z77) obj;
                                                    if (z77Var.e1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, z77Var.e1());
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
                            Object obj2 = sdaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) sdaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    sdaVar.k(jArr3, uptimeMillis);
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
                            sdaVar.y();
                            sdaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = bc4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = uk3Var.getPaddingTop() + this.O;
                float height2 = uk3Var.getHeight() - uk3Var.getPaddingBottom();
                i = 0;
                while (i < uk3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = sdaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                sdaVar.y();
                sdaVar.d = linkedHashMap2;
                return;
            }
        }
        sdaVar.y();
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().U(((z77) getDownloadController().H.get(i)).S0())) {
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
                T2();
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.f2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.p0.setSubtext(ue6.M0(z4 ? z5 ? 2131748351 : 2131748350 : 2131748349, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final lf7 x3() {
        xk3[] xk3VarArr = this.f0;
        if (xk3VarArr != null && xk3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (lf7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? etb.v8 : etb.O8);
        a aVar = this.actionBar;
        int i = etb.y8;
        aVar.L(yn2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(yn2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(yn2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? etb.t8 : etb.N8), getThemedColor(etb.z8)), false);
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        fg7 messagesController = getMessagesController();
        messagesController.getClass();
        return wja.m1 && messagesController.R.f(2305843009213693953L) != null;
    }

    public final void y4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j2);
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
        if ((!this.actionBar.C() || this.actionBar.E(null)) && H4(this.f0[0], dialog)) {
            U4(true, true);
            I2();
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
            fg7 messagesController = getMessagesController();
            vi7 messagesStorage = messagesController.getMessagesStorage();
            id7 id7Var = new id7(messagesController, j2);
            zp3 zp3Var = messagesStorage.a;
            xf2 xf2Var = new xf2((Object) messagesStorage, j2, (Object) id7Var, (byte) 5);
            j2 = j2;
            zp3Var.c(xf2Var);
        }
        getMessagesController().w3(j2, 0L);
        fg7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        rja rjaVar;
        gj3 gj3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (gj3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = ue6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745384, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, q53.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.O0(false, false, false);
                this.D1.V();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!z3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (rjaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = ue6.M0(2131745144, null);
                    rjaVar.j();
                    rjaVar.G = M02;
                    ((era) rjaVar.a[0].f).l(M02, false);
                    n0a n0aVar = new n0a(rjaVar, (byte) 25);
                    rjaVar.H = n0aVar;
                    gl.e3(n0aVar, 1000L);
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
                    M1 = bh3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.K2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(ue6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(ue6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, q53.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (ae2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = ae2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || ae2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == ae2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || ae2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        rja rjaVar = this.I2;
        if (rjaVar != null) {
            int i = this.currentAccount;
            rjaVar.h(i);
            rjaVar.d = dgc.h(k5.a(i).a).e();
            ArrayList arrayList = rjaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ix3 ix3Var = rjaVar.a[0];
            if (rjaVar.b == 1) {
                ((era) ix3Var.e).l(rjaVar.c(ix3Var), false);
            }
        }
    }

    @Override // km6
    public final void G() {
    }
}
