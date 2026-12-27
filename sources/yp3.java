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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class yp3 extends e implements m28, st4, zf4, iw6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final em3 K4 = new em3((byte) 1);
    public static float L4;
    public h22 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final go0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final go0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public qn3 C4;
    public mp3 D0;
    public vd2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public fp3 G0;
    public go3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public l0b H0;
    public io3 H1;
    public sp3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public no3 I0;
    public t7 I1;
    public ArrayList I2;
    public nn I3;
    public boolean J;
    public zp3 J0;
    public final TextPaint J1;
    public String J2;
    public yo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public eo3 K1;
    public CharSequence K2;
    public qo3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public kwa L2;
    public final fo3 L3;
    public ValueAnimator M;
    public float M0;
    public eo3 M1;
    public tj3 M2;
    public final fo3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public gk3 N3;
    public boolean O;
    public wb O0;
    public bq3 O1;
    public boolean O2;
    public e4f O3;
    public boolean P;
    public w66 P0;
    public aq3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public so3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public xq3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public vbe S1;
    public int S2;
    public final jqa S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final jn3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public vs2 V1;
    public int V2;
    public boolean V3;
    public p51 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final jn3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public df Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public ga8 a1;
    public boolean a2;
    public boolean a3;
    public zd3 a4;
    public final bp0 b;
    public lp3 b0;
    public ul3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final bp0 c;
    public qda c0;
    public ul3 c1;
    public TLObject c2;
    public yp3 c3;
    public ArrayList c4;
    public final bp0 d;
    public dda d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final bp0 e;
    public pne e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final bp0 f;
    public fq4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public vg0 g3;
    public float g4;
    public final bp0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public je0 h3;
    public boolean h4;
    public xp3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public yf0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public c06 k4;
    public ex3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final bp0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public p51 n4;
    public t7 o0;
    public t7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public t7 p0;
    public t7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public t7 q0;
    public t7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final bp0 r;
    public rd9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final bp0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ls5 t0;
    public c8 t1;
    public String t2;
    public p51 t3;
    public int t4;
    public ls5 u0;
    public c8 u1;
    public final ls7 u2;
    public final pp u3;
    public final jx3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final eb5 v4;
    public final p8f w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final eb5 w4;
    public boolean x;
    public py4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final ab5 x4;
    public int y;
    public py4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final go0 y4;
    public y71 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final go0 z4;

    public yp3(Bundle bundle) {
        super(bundle);
        go0 go0Var;
        go0 go0Var2;
        go0 go0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        c93 c93Var = c93.h;
        this.b = new bp0(1, this, c93Var, 350L, false);
        this.c = new bp0(2, this, c93Var, 350L, false);
        this.d = new bp0(3, this, c93Var, 350L, false);
        this.e = new bp0(4, this, c93Var, 350L, false);
        this.f = new bp0(5, this, c93Var, 350L, false);
        this.h = new bp0(6, this, c93Var, 350L, false);
        this.n = new bp0(7, this, c93Var, 350L, false);
        this.r = new bp0(8, this, c93Var, 350L, false);
        this.s = new bp0(9, this, c93Var, 350L, false);
        this.w = new p8f(new jn3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new ls7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new pp((int[]) null);
        this.L3 = new fo3(this, (byte) 0);
        this.M3 = new fo3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = mi4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new jqa(new av3((byte) 28), (HashSet) hashMap.get(Integer.valueOf(i2)), new uf(i2, (byte) 6));
        this.T3 = new jn3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new jn3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        ab5 d = this.glassEngine.d(new en3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            jx3 jx3Var = new jx3(false);
            this.u4 = jx3Var;
            eb5 eb5Var = new eb5(d);
            this.w4 = eb5Var;
            eb5Var.f = d;
            eb5Var.d = jx3Var;
            eb5Var.e = -2;
            eb5 eb5Var2 = new eb5(null);
            this.v4 = eb5Var2;
            eb5Var2.f = d;
            eb5Var2.d = jx3Var;
            eb5Var2.e = -3;
            go0Var2 = new go0(eb5Var, eb5Var, eb5Var);
            this.A4 = go0Var2;
            go0Var2.k = true;
            int M = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var2.d = M;
            go0Var2.e = M;
            go0Var = new go0(eb5Var2, eb5Var2, eb5Var2);
            this.y4 = go0Var;
            go0Var.k = true;
            int M2 = an.M(48.0f);
            go0Var.d = M2;
            go0Var.e = M2;
            go0Var3 = new go0(eb5Var2, eb5Var2, eb5Var2);
            this.z4 = go0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            go0Var = new go0(d, d, d);
            this.y4 = go0Var;
            go0Var2 = new go0(d, d, d);
            this.A4 = go0Var2;
            go0Var3 = new go0(d, d, d);
            this.z4 = go0Var3;
        }
        go0 go0Var4 = new go0(d, d, d);
        this.B4 = go0Var4;
        da5 da5Var = this.glassEngine;
        go0Var2.j = da5Var;
        go0Var.j = da5Var;
        go0Var3.j = da5Var;
        go0Var4.j = da5Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        wp7 w1 = wp7.w1(i);
        byte b = 1;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = wp7.w1(w1.currentAccount).c4;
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
            w1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                frc frcVar = new frc();
                if (i2 == 0) {
                    frcVar.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    frcVar.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    frcVar.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                w1.getConnectionsManager().sendRequest(frcVar, new vk7(w1, i2, b));
            }
            w1.getConnectionsManager().sendRequest(new krc(), new ak7(w1, (byte) 6));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new zqc(), new ak7(w1, (byte) 12));
        }
        w1.i3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            s1d s1dVar = new s1d();
            s1dVar.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(s1dVar, new ak7(w1, (byte) 5));
        }
        w1.t3(0, aee.h(i).f(), false);
        a03.r(i).f();
        c57.e0(i).x(false);
        an.i3(new ag3((Object) k5Var, (byte) 7), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            c57.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(qx1 qx1Var, hh7 hh7Var) {
        if (hh7Var == null || !hh7Var.A2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(hh7Var.z) ? hh7Var.z : hh7Var.v;
            CharSequence z1 = an.z1(charSequence, hh7Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                yw4[] yw4VarArr = (yw4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), yw4.class);
                if (yw4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(yw4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(yw4VarArr[0]);
                    for (int i = 1; i < yw4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(yw4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(yw4VarArr[i]);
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
                    qx1Var.Yb(hh7Var.P1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public static ul3 u3(xp3 xp3Var) {
        up3 up3Var = xp3Var.a;
        for (int i = 0; i < up3Var.getChildCount(); i++) {
            View childAt = up3Var.getChildAt(i);
            if (childAt instanceof ul3) {
                ul3 ul3Var = (ul3) childAt;
                if (ul3Var.T()) {
                    return ul3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        qo3 qo3Var = this.K3;
        if (qo3Var == null || !qo3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        wp7.w1(this.currentAccount).C4(0L, "PREMIUM_CHRISTMAS");
        y5();
        p51 G = w51.b0(this).G(R.raw.gift, 4, oo6.M0(2131753285, null));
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
    public final void A5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        cp7 cp7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        qo3 qo3Var = this.K3;
        if (qo3Var == null || !qo3Var.c()) {
            w66 w66Var = this.P0;
            String str = null;
            if (w66Var != null) {
                w66Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            bp0 bp0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.D0.getVisibility() != 8) {
                    this.D0.setIsEditing(false);
                    l5(false);
                    this.s3 = false;
                    if (this.r3) {
                        this.r3 = false;
                        this.i0[0].setTranslationX(0.0f);
                        this.i0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.i0[0].h != this.D0.getDefaultTabId()) {
                        this.i0[0].h = this.D0.getDefaultTabId();
                        do3 do3Var = this.i0[0].d;
                        do3Var.h = 0;
                        do3Var.f();
                        xp3 xp3Var = this.i0[0];
                        xp3Var.s = this.W0;
                        xp3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    xp3 xp3Var2 = this.i0[1];
                    xp3Var2.h = 0;
                    do3 do3Var2 = xp3Var2.d;
                    do3Var2.h = 0;
                    do3Var2.f();
                    xp3 xp3Var3 = this.i0[1];
                    xp3Var3.s = this.W0;
                    xp3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            bp0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        xp3[] xp3VarArr = this.i0;
                        if (i >= xp3VarArr.length) {
                            break;
                        }
                        xp3 xp3Var4 = xp3VarArr[i];
                        if (xp3Var4.s == 0 && xp3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
                            this.i0[i].c.g1(1, (int) this.R);
                        }
                        this.i0[i].a.setScrollingTouchSlop(0);
                        this.i0[i].a.requestLayout();
                        this.i0[i].requestLayout();
                        i++;
                    }
                    this.D0.P = -1;
                    r5 = 0;
                }
            } else if (z || this.D0.getVisibility() != 0) {
                boolean z8 = this.D0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.D0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.a4 != null) ? false : z2;
                    if (!this.v3) {
                        bp0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < V0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                mp3 mp3Var = this.D0;
                mp3Var.h.clear();
                mp3Var.o0.clear();
                mp3Var.q0.clear();
                mp3Var.r0.clear();
                mp3Var.s0.clear();
                mp3Var.t0.clear();
                mp3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((cp7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, oo6.M0(2131750730, str), null, false, true, ((cp7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        cp7 cp7Var2 = (cp7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, cp7Var2.o, cp7Var2.b, cp7Var2.c, cp7Var2.n, false, ((cp7) V0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.D0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            mp3 mp3Var2 = this.D0;
                            if (mp3Var2.k(mp3Var2.p0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.D0.p0.get(this.i0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.i0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    xp3[] xp3VarArr2 = this.i0;
                    if (i3 >= xp3VarArr2.length) {
                        break;
                    }
                    if (xp3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                mp3 mp3Var3 = this.D0;
                mp3Var3.J.setItemAnimator(z8 ? mp3Var3.x0 : null);
                mp3Var3.M.f();
                if (isEmpty) {
                    v5(z10);
                }
                mp3 mp3Var4 = this.D0;
                int currentTabId2 = mp3Var4.getCurrentTabId();
                ArrayList arrayList = mp3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((no4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((no4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    mp3 mp3Var5 = this.D0;
                    ArrayList arrayList2 = mp3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        mp3Var5.i((no4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            x5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (cp7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    cp7 cp7Var3 = (cp7) V0.get(i6);
                    if (cp7Var3 == null || cp7Var3.a != cp7Var.a) {
                    }
                }
                z3 = false;
                v5(false);
                N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float B3() {
        return -an.Y1(this.b.e, an.M(4.0f), an.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        wp7.w1(this.currentAccount).C4(0L, "PREMIUM_RESTORE");
        y5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        fp3 fp3Var;
        boolean z4;
        pne pneVar;
        if (!this.v3 || this.q2 || (fp3Var = this.G0) == null) {
            return;
        }
        ArrayList<dq4> currentSearchFilters = fp3Var.getCurrentSearchFilters();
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
                this.f0.M1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.M1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                pneVar = this.e0;
                if (pneVar != null) {
                    pneVar.c(z4, true);
                }
                this.f0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        pneVar = this.e0;
        if (pneVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final nob C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        wp7.w1(this.currentAccount).C4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        py4 py4Var = this.x0;
        if (py4Var != null) {
            py4Var.setTranslationY(f);
        }
        py4 py4Var2 = this.y0;
        if (py4Var2 != null) {
            py4Var2.setTranslationY(f - an.M(52.0f));
            ls5 ls5Var = this.t0;
            if (ls5Var != null) {
                ls5Var.setTranslationY(f - an.M(52.0f));
            }
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            rp3 rp3Var = (rp3) this.fragmentView;
            rp3Var.removeView(undoViewArr[0]);
            rp3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        wp7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        py4 py4Var = this.x0;
        if (py4Var != null) {
            py4Var.e(z3, z);
        }
        py4 py4Var2 = this.y0;
        if (py4Var2 != null) {
            py4Var2.e(z3, z);
        }
    }

    @Override // iw6
    public final eb5 E() {
        return this.w4;
    }

    public final cp7 E3() {
        xp3[] xp3VarArr = this.i0;
        if (xp3VarArr != null && xp3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (cp7) V0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        xp3 xp3Var;
        if (this.W0 != 0) {
            return;
        }
        jn3 jn3Var = this.T3;
        an.r(jn3Var);
        an.i3(jn3Var, 500L);
        xp3[] xp3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        up3 up3Var = (xp3VarArr == null || (xp3Var = xp3VarArr[0]) == null) ? null : xp3Var.a;
        if (an.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        jqa jqaVar = this.S3;
        if (up3Var != null && !this.v3 && up3Var.getScrollState() == 0) {
            jq9 jq9Var = mi4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof jw6) && ((jw6) eVar).k0() == this) {
                        e = mi4.e(eVar) && !mi4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = up3Var.getPaddingTop() + this.R;
                            float height = up3Var.getHeight() - up3Var.getPaddingBottom();
                            i = 0;
                            while (i < up3Var.getChildCount()) {
                                View childAt = up3Var.getChildAt(i);
                                if ((childAt instanceof ul3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((ul3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (xg2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    hh7 hh7Var = (hh7) obj;
                                                    if (hh7Var.i1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, hh7Var.i1());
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
                            Object obj2 = jqaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) jqaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    jqaVar.l(uptimeMillis, jArr3);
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
                            jqaVar.A();
                            jqaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = mi4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = up3Var.getPaddingTop() + this.R;
                float height2 = up3Var.getHeight() - up3Var.getPaddingBottom();
                i = 0;
                while (i < up3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = jqaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                jqaVar.A();
                jqaVar.e = linkedHashMap2;
                return;
            }
        }
        jqaVar.A();
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().K.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().V(((hh7) getDownloadController().K.get(i)).W0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().M.size() > 0 || z3 || (this.k0.getVisibility() == 0 && this.k0.getAlpha() == 1.0f && !z2)) {
                    this.m0 = true;
                } else {
                    this.m0 = false;
                }
                a3();
                boolean z4 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.i2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.s0.setSubtext(oo6.M0(z4 ? z5 ? 2131748247 : 2131748246 : 2131748245, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        wp7 messagesController = getMessagesController();
        messagesController.getClass();
        return pwa.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? fqd.p8 : fqd.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = fqd.s8;
        aVar.L(fr2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(fr2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(fr2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? fqd.n8 : fqd.H8), getThemedColor(fqd.t8)), false);
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j2);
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
                G4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], dialog)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            wp7 messagesController = getMessagesController();
            ms7 messagesStorage = messagesController.getMessagesStorage();
            ym7 ym7Var = new ym7(messagesController, j2);
            iv3 iv3Var = messagesStorage.a;
            yi2 yi2Var = new yi2((Object) messagesStorage, j2, (Object) ym7Var, (byte) 5);
            j2 = j2;
            iv3Var.b(yi2Var);
        }
        getMessagesController().B3(j2, 0L);
        wp7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.w3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        kwa kwaVar;
        go3 go3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (go3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        H5();
        if (arrayList.isEmpty()) {
            String M0 = oo6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745225, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, c93.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.R0(false, false, false);
                this.G1.W();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (kwaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = oo6.M0(2131744985, null);
                    kwaVar.j();
                    kwaVar.J = M02;
                    ((j4b) kwaVar.a[0].f).l(M02, false);
                    xia xiaVar = new xia(kwaVar, (byte) 15);
                    kwaVar.K = xiaVar;
                    an.i3(xiaVar, 1000L);
                }
            }
            this.H1.g(Math.max(1, arrayList.size()), true);
            int i = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long Q1 = getMessagesController().Q1(longValue);
                if (Q1 <= 0 && longValue > 0) {
                    Q1 = cm3.j(getMessagesController().T2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.Q2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(oo6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(oo6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, c93.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    @Override // st4
    public final List H() {
        return Arrays.asList(new rt4(oo6.M0(2131751571, null)), new rt4(oo6.M0(2131751999, null), new ym3(this, (byte) 28)), new rt4(oo6.M0(2131751572, null), new ym3(this, (byte) 29)));
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof ul3) {
                ((ul3) view).a0(false, true);
            } else if (view instanceof qb9) {
                ((qb9) view).s(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof ul3) {
            ((ul3) view).a0(true, true);
        } else if (view instanceof qb9) {
            ((qb9) view).s(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        yf0 yf0Var = this.j1;
        if (yf0Var != null) {
            yf0Var.c(true, 0.0f);
        }
        mp3 mp3Var = this.D0;
        if (mp3Var != null) {
            mp3Var.c(fqd.E8, fqd.C8, fqd.D8, fqd.F8, fqd.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        byte b = 0;
        int i = 0;
        while (true) {
            xp3[] xp3VarArr = this.i0;
            if (i >= xp3VarArr.length) {
                break;
            }
            xp3 xp3Var = xp3VarArr[i];
            if (xp3Var != null) {
                xp3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, an.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new mn3(this, max, (byte) 1));
        this.A3.addListener(new zo3(this, max, b));
        this.A3.setInterpolator(c93.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                cp7 cp7Var = (cp7) arrayList.get(i2);
                yn4.H0(cp7Var, cp7Var.g, cp7Var.b, cp7Var.c, cp7Var.n, cp7Var.m, cp7Var.h, cp7Var.i, cp7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().E4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        x5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                xp3[] xp3VarArr2 = this.i0;
                if (i3 >= xp3VarArr2.length) {
                    break;
                }
                xp3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = wp7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        O5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (xg2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = xg2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().D2(chat, user) || xg2.b(chat)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == xg2.c0(chat)) && ((this.K.user_admin_rights == null || getMessagesController().H3(chat, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().H3(chat, user, this.K.bot_admin_rights) || xg2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        kwa kwaVar = this.L2;
        if (kwaVar != null) {
            int i = this.currentAccount;
            kwaVar.h(i);
            kwaVar.d = aee.h(k5.a(i).a).e();
            ArrayList arrayList = kwaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            x24 x24Var = kwaVar.a[0];
            if (kwaVar.b == 1) {
                ((j4b) x24Var.e).l(kwaVar.c(x24Var), false);
            }
        }
    }

    public final void I2(dq4 dq4Var) {
        fp3 fp3Var;
        if (!this.v3 || (fp3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = fp3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (dq4Var.b((dq4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(dq4Var);
        lp3 lp3Var = this.b0;
        lp3Var.K.add(dq4Var);
        lp3Var.N = r1.size() - 1;
        lp3Var.f();
        this.b0.r.getText().clear();
        B5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        D5(true);
        if (z) {
            ls5 ls5Var = this.t0;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            ls5 ls5Var2 = this.u0;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user == null || nee.B(user) || nee.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void I5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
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
            hh7 hh7Var = (hh7) obj;
            if (hh7Var.I0() != null && hh7Var.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            hh7 hh7Var2 = (hh7) obj2;
            if (hh7Var2.I0() != null && hh7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().T3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && z38.A0(parentActivity)) {
                if (z) {
                    showDialog(new z38(parentActivity, !a2h.a(), new kn3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    df dfVar = dl.v(parentActivity, new xm3(this, b)).a;
                    this.Y1 = dfVar;
                    showDialog(dfVar);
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
            } else if ((i <= 28 || z31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.E0) {
                this.E0 = false;
                m5();
            }
        }
    }

    public final void J4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        d01 j = g09.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, pwa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? oo6.M0(2131748321, null) : null, oo6.M0(pwa.m1 ? 2131746810 : 2131748966, null)};
        h50 h50Var = new h50(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = h50Var;
        showDialog(j);
    }

    public final void J5(TLRPC.User user, boolean z) {
        nn nnVar;
        no3 no3Var = this.I0;
        nn nnVar2 = null;
        if (no3Var != null && (nnVar = no3Var.e0) != null && no3Var.u0 != null) {
            Long i = nee.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                nnVar.j(i.longValue(), z);
                nnVar.m(z2, z);
            } else {
                if (user != null) {
                    wp7.w1(no3Var.f);
                    if (wp7.J2(user)) {
                        if (no3Var.R0 == null) {
                            no3Var.R0 = no3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            no3Var.R0 = new om3(an.M(18.0f), an.M(18.0f), no3Var.R0);
                        }
                        Drawable drawable = no3Var.R0;
                        int i2 = fqd.ii;
                        yp3 yp3Var = no3Var.i0;
                        hrd.x(no3Var, drawable, i2, yp3Var != null ? yp3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        nnVar.g(no3Var.R0, z);
                        nnVar.m(false, z);
                    }
                }
                nnVar.g(null, z);
                nnVar.m(false, z);
            }
            nnVar.k(Integer.valueOf(no3Var.f(fqd.ii)));
            no3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = nee.i(user);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new dn3(this, (byte) 1));
            pia.r(this.currentAccount);
        } else {
            if (user != null) {
                wp7.w1(this.currentAccount);
                if (wp7.J2(user)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new dp3(an.M(18.0f), an.M(18.0f), this.P3);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(fqd.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new dn3(this, (byte) 2));
                    pia.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        nn nnVar3 = this.I3;
        int i4 = fqd.ii;
        nnVar3.k(Integer.valueOf(getThemedColor(i4)));
        yo yoVar = this.J3;
        if (yoVar != null) {
            yoVar.setColor(getThemedColor(i4));
        }
        so3 so3Var = this.Q0;
        if (so3Var == null || !(so3Var.getContentView() instanceof pia)) {
            return;
        }
        j4b titleTextView = this.actionBar.getTitleTextView();
        pia piaVar = (pia) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            nn nnVar4 = this.I3;
            if (rightDrawable == nnVar4) {
                nnVar2 = nnVar4;
            }
        }
        piaVar.x(nnVar2, titleTextView);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                kwa kwaVar = new kwa(getParentActivity(), getResourceProvider());
                this.L2 = kwaVar;
                byte b = 11;
                kwaVar.setLayoutClickListener(new dn3(this, b));
                this.L2.setOnModeChangeListener(new en3(this, b));
                go3 go3Var = this.G1;
                kwa kwaVar2 = this.L2;
                if (kwaVar2 == null) {
                    go3Var.getClass();
                } else {
                    go3Var.y2 = kwaVar2;
                    go3Var.addView(kwaVar2, 0, hyg.e(-1, 48, 51));
                    go3Var.Y3 = false;
                    go3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    kwa kwaVar3 = this.L2;
                    kwaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        kwaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        kwa kwaVar4 = this.L2;
                        kwaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            kwaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(oo6.M0(G3() ? 2131754447 : 2131745018, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        jx3 jx3Var;
        if (Build.VERSION.SDK_INT < 31 || (jx3Var = this.u4) == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            int M = an.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - an.M(8.0f);
            int M2 = measuredHeight - an.M(56.0f);
            int M3 = an.M(this.O ? 81.0f : 0.0f) + an.M(48.0f) + this.actionBar.getMeasuredHeight();
            mp3 mp3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((mp3Var == null || mp3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            bq3 bq3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((bq3Var == null || bq3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), an.Y1(this.b.e, sumHeightOfAllVisibleChild, an.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, gl6.e(262144) ? 0.0f : -an.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, gl6.e(262144) ? 0.0f : -an.M(48.0f));
                }
                jx3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            jx3Var.g(z ? 2 : 1, this.D4);
        }
        jx3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, on9 on9Var) {
        on9 on9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        hh7 hh7Var;
        long j2;
        long j3;
        eea eeaVar;
        qo3 qo3Var;
        long j4;
        long j5;
        int i5;
        hh7 hh7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat O0;
        boolean z2;
        fp3 fp3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = on9Var instanceof jq3;
            if (z3) {
                jq3 jq3Var = (jq3) on9Var;
                int i8 = jq3Var.h;
                if (i8 == 7 || i8 == 8) {
                    cp7 cp7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (cp7Var != null) {
                        i6 = cp7Var.a;
                        J = jq3Var.J(i);
                        if (this.H2 == null && jq3Var.n && on9Var.d(i) == 21) {
                            this.H2.w(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i7 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new yp3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.E(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                on9Var2 = on9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                hh7Var = null;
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
                                        showDialog(new cnb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                on9Var2 = on9Var;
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
                                    showDialog(new b96(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (xg2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new b96(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                hh7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        on9Var2 = on9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        hh7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = jq3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                on9Var2 = on9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                hh7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                on9Var2 = on9Var;
                fp3 fp3Var2 = this.G0;
                if (fp3Var2 == null || on9Var2 != (eeaVar = fp3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    hh7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = eeaVar.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) I;
                        E = user.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = user;
                        }
                    } else if (I instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) I;
                        E = -chat2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = chat2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = cm3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof hh7) {
                            hh7Var2 = (hh7) I;
                            long E0 = hh7.E0(hh7Var2.k);
                            int i1 = hh7Var2.i1();
                            j = 0;
                            j5 = xg2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? hh7.i2(hh7Var2.K1, hh7Var2.k, true, false) : 0L;
                            fp3 fp3Var3 = this.G0;
                            if (fp3Var3 != null) {
                                eea eeaVar2 = fp3Var3.h0;
                                eeaVar2.n0.a(eeaVar2.d0);
                            }
                            i5 = i1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                fp3 fp3Var4 = this.G0;
                                if (fp3Var4 != null && !fp3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    dz7 dz7Var = new dz7(this, getParentActivity());
                                    dz7Var.D0(str3, true);
                                    dz7Var.show();
                                }
                            } else if (I instanceof xz2) {
                                xz2 xz2Var = (xz2) I;
                                dl.u(this, xz2Var.i, xz2Var.j, (String) xz2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (qo3Var = this.K3) != null && (qo3Var.getFragment() instanceof h2e)) {
                                j4 = -((h2e) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                hh7Var2 = null;
                            }
                            i5 = 0;
                            hh7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.D()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        hh7Var = hh7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    hh7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    hh7Var = hh7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (P5(j3)) {
                        if ((!getMessagesController().z2(j3) && !getMessagesController().r2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    fp3 fp3Var5 = this.G0;
                                    if (fp3Var5 != null && on9Var2 == fp3Var5.h0) {
                                        this.actionBar.t(true);
                                        t3(j3, H2);
                                    }
                                    G5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().r2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            yp3 yp3Var = new yp3(bundle2);
                            yp3Var.c3 = this;
                            yp3Var.H2 = this.H2;
                            presentFragment(yp3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().z2(j3) || O3(j3)) && !getMessagesController().G2(j3))) {
                            r3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.W0 == 1);
                        bundle3.putBoolean("quote", this.S0);
                        bundle3.putBoolean("reply_to", this.R0);
                        h2e h2eVar = new h2e(bundle3);
                        h2eVar.P0 = this;
                        presentFragment(h2eVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (cm3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (cm3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (O0 = getMessagesController().O0(Long.valueOf(-j3))) == null || O0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -O0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        fp3 fp3Var6 = this.G0;
                        if (fp3Var6 != null) {
                            fp3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (oo6.a0 || this.o2 || (an.S1() && i2 != 0) || !gl6.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (an.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((fp3Var = this.G0) == null || on9Var2 != fp3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (wr1.n(1, fragmentStack) instanceof qx1)) {
                            ((qx1) wr1.n(1, fragmentStack)).ua();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.u0.k(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.u0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                fp3 fp3Var7 = this.G0;
                if (fp3Var7 != null && fp3Var7.E0) {
                    fp3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", aee.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    l0b l0bVar = this.H0;
                    if (l0bVar == null) {
                        l0bVar = new l0b(this);
                        this.H0 = l0bVar;
                    }
                    presentFragment(new jz6(bundle5, l0bVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(q28.s, new Object[0]);
                        qx1 qx1Var = new qx1(bundle4);
                        J3(qx1Var, hh7Var);
                        presentFragment(qx1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(-j3));
                    TLRPC.Dialog U0 = getMessagesController().U0(j3);
                    boolean V = xg2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : qt2.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new b96(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        rw2.v(null, V ? 2131751853 : 2131751850, w51.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (xg2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new yp3(bundle6));
                            return;
                        }
                        qx1 qx1Var2 = new qx1(bundle4);
                        if (j6 != j) {
                            ix4.a(qx1Var2, ls7.a(j3, j6));
                        }
                        if (z3 && cm3.D(j3) && getMessagesController().W.f(j3) == null) {
                            c57 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                qx1Var2.ka = document;
                                qx1Var2.la = true;
                            }
                        }
                        if (an.S1()) {
                            qo3 qo3Var2 = this.K3;
                            if (qo3Var2.a != null) {
                                qo3Var2.a();
                            }
                        }
                        J3(qx1Var2, hh7Var);
                        presentFragment(qx1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !xg2.A(this.currentAccount, O02, 24));
                        qx1 qx1Var3 = new qx1(bundle4);
                        J3(qx1Var3, hh7Var);
                        presentFragment(qx1Var3);
                        return;
                    }
                    if (xg2.a(O02)) {
                        qx1 qx1Var4 = new qx1(bundle4);
                        ix4.a(qx1Var4, ls7.a(-O02.id, getMessagesController().d4.getLong(cz6.m(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(qx1Var4);
                        return;
                    }
                    if (!gl6.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new h2e(bundle4));
                            return;
                        }
                        qx1 qx1Var5 = new qx1(bundle4);
                        J3(qx1Var5, hh7Var);
                        presentFragment(qx1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new h2e(bundle4));
                            return;
                        }
                        qx1 qx1Var6 = new qx1(bundle4);
                        J3(qx1Var6, hh7Var);
                        presentFragment(qx1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        qx1 qx1Var7 = new qx1(bundle4);
                        J3(qx1Var7, hh7Var);
                        presentFragment(qx1Var7);
                        return;
                    }
                    qo3 qo3Var3 = this.K3;
                    xo3 xo3Var = qo3Var3.a;
                    if (xo3Var == null || (-xo3Var.a) != j3) {
                        up3 up3Var = this.i0[0].a;
                        up3Var.z3 = 0.0f;
                        up3Var.A3 = up3Var.y3;
                        up3Var.B3 = up3Var.s3 != 0.0f;
                        xo3 xo3Var2 = new xo3(bundle4);
                        xo3Var2.Q0 = this;
                        final qo3 qo3Var4 = this.K3;
                        ww5 parentLayout = getParentLayout();
                        pp ppVar = qo3Var4.n;
                        if (!qo3Var4.r) {
                            qo3Var4.x = parentLayout;
                            xo3Var2.onFragmentCreate();
                            xo3Var2.setInPreviewMode(true);
                            xo3Var2.setParentLayout(parentLayout);
                            View performCreateView = xo3Var2.performCreateView(qo3Var4.getContext());
                            xo3Var2.onResume();
                            qo3Var4.b = performCreateView;
                            qo3Var4.addView(performCreateView);
                            final xo3 xo3Var3 = qo3Var4.a;
                            brb brbVar = xo3Var2.e;
                            qo3Var4.c = brbVar;
                            qo3Var4.addView(brbVar);
                            qo3Var4.a = xo3Var2;
                            x2a.U = j;
                            x2a.U = -xo3Var2.a;
                            if (xo3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = xo3Var2.getActionBar();
                                qo3Var4.d = actionBar;
                                qo3Var4.addView(actionBar);
                                qo3Var4.d.i1 = new bx9(qo3Var4, (byte) 8);
                            }
                            byte b2 = 13;
                            if (xo3Var3 != null) {
                                final xo3 xo3Var4 = qo3Var4.a;
                                if (pwa.c()) {
                                    a8b a8bVar = qo3Var4.y;
                                    if (a8bVar != null) {
                                        a8bVar.d();
                                    }
                                    xo3Var4.onTransitionAnimationStart(true, false);
                                    qo3Var4.I = xo3Var3;
                                    qo3Var4.w = true;
                                    ppVar.d();
                                    a8b a8bVar2 = new a8b(new lt4(0.0f));
                                    qo3Var4.y = a8bVar2;
                                    a8bVar2.m = wr1.k(1000.0f, 400.0f, 1.0f);
                                    x2a.f(xo3Var3, xo3Var4, 0.0f);
                                    qo3Var4.y.b(new y30(qo3Var4, b2));
                                    qo3Var4.y.a(new ez3() { // from class: v2a
                                        @Override // ez3
                                        public final void a(a8b a8bVar3, boolean z6, float f, float f2) {
                                            qo3 qo3Var5 = qo3.this;
                                            if (qo3Var5.y == null) {
                                                return;
                                            }
                                            qo3Var5.y = null;
                                            xo3 xo3Var5 = xo3Var4;
                                            xo3Var5.onTransitionAnimationEnd(true, false);
                                            xo3 xo3Var6 = xo3Var3;
                                            x2a.f(xo3Var6, xo3Var5, 1.0f);
                                            qo3Var5.w = false;
                                            qo3Var5.I = null;
                                            xo3Var6.onPause();
                                            xo3Var6.onFragmentDestroy();
                                            qo3Var5.removeView(xo3Var6.getFragmentView());
                                            qo3Var5.removeView(xo3Var6.getActionBar());
                                            qo3Var5.n.e();
                                        }
                                    });
                                    qo3Var4.y.h();
                                } else {
                                    xo3Var4.onTransitionAnimationStart(true, false);
                                    xo3Var4.onTransitionAnimationEnd(true, false);
                                    x2a.f(xo3Var3, xo3Var4, 1.0f);
                                    qo3Var4.w = false;
                                    qo3Var4.I = null;
                                    xo3Var3.onPause();
                                    xo3Var3.onFragmentDestroy();
                                    qo3Var4.removeView(xo3Var3.getFragmentView());
                                    qo3Var4.removeView(xo3Var3.getActionBar());
                                    ppVar.e();
                                }
                            } else if (!qo3Var4.f) {
                                qo3Var4.f = true;
                                if (pwa.c()) {
                                    ppVar.d();
                                    qo3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    qo3Var4.e = 0.0f;
                                    qo3Var4.e(true);
                                    qo3Var4.g();
                                    xo3Var2.onTransitionAnimationStart(true, false);
                                    qo3Var4.h.addUpdateListener(new e69(qo3Var4, (byte) 19));
                                    qo3Var4.h.addListener(new ag8(qo3Var4, xo3Var2, b2));
                                    qo3Var4.h.setDuration(250L);
                                    qo3Var4.h.setInterpolator(c93.f);
                                    qo3Var4.h.setStartDelay(pwa.o() >= 2 ? 50L : 150L);
                                    qo3Var4.h.start();
                                } else {
                                    qo3Var4.e(true);
                                    xo3Var2.onTransitionAnimationStart(true, false);
                                    xo3Var2.onTransitionAnimationEnd(true, false);
                                    qo3Var4.e = 1.0f;
                                    qo3Var4.g();
                                    qo3Var4.d(false);
                                }
                            }
                            xo3Var2.setPreviewDelegate(new uj9((Object) qo3Var4, (byte) 14));
                            WeakHashMap weakHashMap = dme.a;
                            tle.c(qo3Var4);
                        }
                    } else {
                        qo3Var3.a();
                    }
                    fp3 fp3Var8 = this.G0;
                    if (fp3Var8 != null) {
                        fp3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5() {
        boolean r5 = getMessagesController().r5();
        if (this.U3 != r5) {
            C5();
            if (!this.U3 && r5 && this.t0 != null && (a03.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = r5;
        }
        py4 py4Var = this.x0;
        if (py4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            py4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(oo6.M0(2131751277, null));
        } else {
            py4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(oo6.M0(2131747904, null));
        }
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return oo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(oo6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? cm3.k(i2, longValue) : cm3.r(i2, longValue));
            }
        }
        return oo6.a0(null, null, 2131744995, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, on9 on9Var) {
        eea eeaVar;
        eea eeaVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof xq3) && on9Var.d(i) != 21) {
            if (!this.actionBar.D() && !an.S1() && !this.q2 && (view instanceof ul3)) {
                ul3 ul3Var = (ul3) view;
                if (!getMessagesController().z2(ul3Var.getDialogId()) && !this.K3.c() && ul3Var.W(f)) {
                    return k5(ul3Var);
                }
            }
            qo3 qo3Var = this.K3;
            if (qo3Var == null || !qo3Var.c()) {
                fp3 fp3Var = this.G0;
                char c = 1;
                if (fp3Var != null && on9Var == (eeaVar2 = fp3Var.h0)) {
                    Object I = eeaVar2.I(i);
                    fp3 fp3Var2 = this.G0;
                    if (!fp3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = oo6.M0(2131751977, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                dfVar.X = oo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, ix4.i(this.currentAccount, chat, false));
                            } else {
                                dfVar.X = oo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                dfVar.X = oo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, oo6.M0(2131745463, null));
                            } else {
                                dfVar.X = oo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, a03.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            dfVar.X = oo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, a03.m(0, b2.first_name, b2.last_name));
                            E = cm3.E(r14.id);
                        }
                        alertDialog$Builder.j(oo6.M0(2131751978, null), new d32((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            hrd.X(textView, fqd.k7, getResourceProvider());
                        }
                        return true;
                    }
                    fp3Var = fp3Var2;
                }
                if (fp3Var == null || on9Var != (eeaVar = fp3Var.h0)) {
                    Object J = ((jq3) on9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(dialog.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(dialog.id)) {
                                    H2(dialog.id, view);
                                    G5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                h2e h2eVar = new h2e(bundle);
                                h2eVar.P0 = this;
                                presentFragment(h2eVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(dialog)) {
                                p5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, on9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof qb9) || eeaVar.N(i)) ? 0L : ((qb9) view).getDialogId();
                    if (dialogId != 0) {
                        p5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        no3 no3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        no3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / an.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - an.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-an.M(81.0f)) - an.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-an.M(81.0f))) - an.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                no3 no3Var2 = this.I0;
                no3Var2.setClipTop((int) (an.m - no3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.z3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(an.m);
        this.actionBar.getTitlesContainer().setPivotX(an.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-an.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + an.M(9.0f) + an.M(7.0f) + an.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? an.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (aee.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new u43((byte) 12));
        w66 K = w66.K(this, view);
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
                int i3 = fqd.c6;
                Drawable W = fqd.W(getThemedColor(i3), 0, 0);
                drd M = hrd.M(i3);
                bqd resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                hrd.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = aee.h(intValue).f();
                je0 je0Var = new je0((bqd) null);
                je0Var.q(f);
                kp3 kp3Var = new kp3(this, getParentActivity(), z);
                linearLayout.addView(kp3Var, hyg.t(34, 34, 16, 12, 0, 0, 0));
                vg0 vg0Var = new vg0(getParentActivity());
                if (z) {
                    vg0Var.setScaleX(0.833f);
                    vg0Var.setScaleY(0.833f);
                }
                vg0Var.setRoundRadius(an.M(16.0f));
                vg0Var.getImageReceiver().d = intValue;
                vg0Var.g(f, je0Var);
                kp3Var.addView(vg0Var, hyg.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hrd.X(textView, fqd.d5, getResourceProvider());
                textView.setText(nee.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, hyg.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new vf((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, hyg.o(q28.G3, 48));
            }
        }
        ShapeDrawable Z = fqd.Z(an.M(24.0f), getThemedColor(fqd.X5));
        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
        K.G.set(-an.M(4.0f), -an.M(4.0f), -an.M(4.0f), -an.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -an.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        nob C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        qo3 qo3Var = this.K3;
        if ((qo3Var != null && qo3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        nub nubVar = nub.K2;
        int i = 0;
        if ((nubVar != null && nubVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
            z = false;
        }
        boolean z3 = !N3() && C3().H();
        if (this.d3 != 0) {
            z2 = false;
        } else if (N3()) {
            z2 = !C3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I());
            z3 = C3().H();
        }
        this.P = z3;
        boolean z4 = this.K0;
        boolean z5 = z3 || z2;
        this.K0 = z5;
        if (z2 || z5) {
            this.I0.p(z, z5 != z4);
        }
        boolean z6 = this.K0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.K0 && !isInPreviewMode()) {
                    this.I0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, this.K0 ? 1.0f : 0.0f);
                this.N = ofFloat;
                ofFloat.addUpdateListener(new ug0(this, (byte) 3));
                this.N.addListener(new pi2((Object) this, (byte) 13));
                this.N.setDuration(200L);
                this.N.setInterpolator(c93.f);
                this.N.start();
            } else {
                this.I0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.L0 = this.K0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.Q) {
            this.Q = z2;
            if (z2) {
                this.I0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.I0.setVisibility(0);
                float f = -this.R;
                float x3 = z2 ? 0.0f : x3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat2;
                ofFloat2.addUpdateListener(new ep3(this, f, z2, x3));
                this.M.addListener(new wo3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(c93.f);
                this.M.start();
                return;
            }
            this.O = z2;
            no3 no3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            no3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -an.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                xp3[] xp3VarArr = this.i0;
                if (i >= xp3VarArr.length) {
                    break;
                }
                xp3 xp3Var = xp3VarArr[i];
                if (xp3Var != null) {
                    xp3Var.a.requestLayout();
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

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !xg2.l(O0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean N3() {
        return this.b3 == 1;
    }

    public final void N4() {
        try {
            ((qi9) ((je0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            c06 c06Var = new c06(0, true, true);
            this.k4 = c06Var;
            c06Var.L = true;
            c06Var.a = this;
            c06Var.b = new jp3(this);
            getMediaDataController().A();
            getMessagesController().q3();
            getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(aee.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = aee.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        s42 s42Var = this.k4.c;
        if (s42Var != null) {
            s42Var.M();
        }
        c06 c06Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        c06Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ym3(this, (byte) 5), new an3(this, b), 0);
    }

    public final void N5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        cp7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        mp3 mp3Var = this.D0;
        if (z && mp3Var.getVisibility() == 0) {
            z2 = true;
        }
        mp3Var.m(z3, z2);
    }

    public final void O2() {
        int themedColor;
        kz8 kz8Var;
        co3 co3Var;
        eea eeaVar;
        vqd vqdVar;
        fp3 fp3Var = this.G0;
        if (fp3Var != null && (eeaVar = fp3Var.h0) != null && (vqdVar = eeaVar.o0) != null) {
            int childCount = vqdVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = vqdVar.getChildAt(i);
                if (childAt instanceof fs5) {
                    fs5 fs5Var = (fs5) childAt;
                    je0 je0Var = fs5Var.c;
                    boolean D = cm3.D(fs5Var.f);
                    int i2 = fs5Var.h;
                    if (D) {
                        TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(fs5Var.f));
                        fs5Var.e = b2;
                        je0Var.q(b2);
                    } else {
                        je0Var.p(wp7.w1(i2).O0(Long.valueOf(-fs5Var.f)));
                        fs5Var.e = null;
                    }
                    fs5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                xp3[] xp3VarArr = this.i0;
                if (i3 >= xp3VarArr.length) {
                    break;
                }
                xp3 xp3Var = xp3VarArr[i3];
                if (xp3Var != null && (co3Var = xp3Var.n) != null) {
                    co3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(fqd.A8), true);
            this.actionBar.N(getThemedColor(fqd.y8), false, true);
            this.actionBar.N(getThemedColor(fqd.z8), true, true);
            this.actionBar.O(getThemedColor(fqd.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(fqd.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            nn nnVar = this.I3;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(themedColor2));
            }
            yo yoVar = this.J3;
            if (yoVar != null) {
                yoVar.setColor(themedColor2);
            }
        }
        xq3 xq3Var = this.R1;
        if (xq3Var != null) {
            fqd.G1(xq3Var.getBackground(), fqd.v0(null, fqd.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(fqd.p8));
        }
        go3 go3Var = this.G1;
        if (go3Var != null) {
            go3Var.updateColors();
        }
        mp3 mp3Var = this.D0;
        if (mp3Var != null) {
            eo0 eo0Var = mp3Var.J0;
            if (eo0Var != null) {
                eo0Var.updateColors();
            }
            dr0 dr0Var = mp3Var.D0;
            if (dr0Var != null) {
                dr0Var.e();
            }
            mp3Var.invalidate();
        }
        fq4 fq4Var = this.f0;
        if (fq4Var != null) {
            fq4Var.updateColors();
        }
        fp3 fp3Var2 = this.G0;
        if (fp3Var2 != null && (kz8Var = fp3Var2.v0) != null) {
            kz8Var.c();
        }
        pne pneVar = this.e0;
        if (pneVar != null) {
            pneVar.updateColors();
        }
        dda ddaVar = this.d0;
        if (ddaVar != null) {
            ddaVar.updateColors();
        }
        if (this.O0 != null) {
            int p = fr2.p(getThemedColor(fqd.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        py4 py4Var = this.x0;
        if (py4Var != null) {
            py4Var.updateColors();
        }
        py4 py4Var2 = this.y0;
        if (py4Var2 != null) {
            py4Var2.updateColors();
        }
        int i4 = fqd.X5;
        this.x4.a(getThemedColor(i4));
        bq3 bq3Var = this.O1;
        if (bq3Var != null) {
            bq3Var.updateColors();
        }
        aq3 aq3Var = this.P1;
        if (aq3Var != null) {
            aq3Var.setColor(fqd.v0(null, i4, false));
        }
        eo3 eo3Var = this.M1;
        if (eo3Var != null) {
            eo3Var.updateColors();
        }
        eo3 eo3Var2 = this.K1;
        if (eo3Var2 != null) {
            eo3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        no3 no3Var = this.I0;
        if (no3Var != null) {
            no3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(fqd.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        lp3 lp3Var = this.b0;
        if (lp3Var != null) {
            lp3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
        if (!nee.w(b2)) {
            return false;
        }
        ArrayList m = wp7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && wp7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            ls5 ls5Var = this.t0;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            xz n = wp7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new ih6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                nub D = nub.D(getParentActivity(), this.currentAccount);
                D.y = new ho3(this);
                D.R(null);
                return;
            }
        }
        ls5 ls5Var2 = this.u0;
        if (ls5Var2 != null) {
            if (ls5Var2.c0) {
                return;
            } else {
                an.F2(ls5Var2);
            }
        }
        SpannableStringBuilder S2 = an.S2(oo6.N0("StoriesPremiumHint2").replace('\n', ' '), fqd.pj, 0, new jn3(this, (byte) 16), null);
        ls5 ls5Var3 = new ls5(getParentActivity(), 2);
        ls5Var3.s(8.0f);
        ls5Var3.d = 8000L;
        ls5Var3.j(true);
        ls5Var3.r(true);
        ls5Var3.h = an.q.x - an.M(148.0f);
        ls5Var3.v(S2);
        ls5Var3.p(1.0f, -40.0f);
        ls5Var3.i(getThemedColor(fqd.oj));
        this.u0 = ls5Var3;
        ls5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, hyg.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = wp7.A5;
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
                fp3 fp3Var = this.G0;
                recyclerView = fp3Var != null ? fp3Var.e0 : null;
            } else {
                xp3[] xp3VarArr = this.i0;
                if (xp3VarArr != null) {
                    up3 up3Var = i6 < xp3VarArr.length ? xp3VarArr[i6].a : null;
                    if (up3Var != null) {
                        r6 = xp3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = up3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = wp7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof ul3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            ul3 ul3Var = (ul3) childAt;
                            int i9 = wp7.A5;
                            if ((i & i4) != 0) {
                                ul3Var.Y(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                ul3Var.a0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (ul3Var.i0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && an.S1()) {
                                    i2 = i6;
                                    ul3Var.setDialogSelected(ul3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    ul3Var.a0(arrayList.contains(Long.valueOf(ul3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof xde)) {
                                    ((xde) childAt).i(i);
                                } else if (childAt instanceof qb9) {
                                    qb9 qb9Var = (qb9) childAt;
                                    qb9Var.u(i);
                                    if (arrayList != null) {
                                        qb9Var.s(arrayList.contains(Long.valueOf(qb9Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof pn9)) {
                                    pn9 pn9Var = (pn9) childAt;
                                    childCount = pn9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = pn9Var.getChildAt(i3);
                                        if (childAt2 instanceof fs5) {
                                            ((fs5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof xde)) {
                        }
                        if (!this.X1) {
                            pn9 pn9Var2 = (pn9) childAt;
                            childCount = pn9Var2.getChildCount();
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

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            lp3 lp3Var = this.b0;
            bp0 bp0Var = this.b;
            lp3Var.setBlurredBackgroundVisibility(bp0Var.e);
            float a = hsg.a(bp0Var.e);
            vg0 vg0Var = this.g3;
            if (vg0Var != null) {
                vg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float V1 = an.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                this.z0.setVisibility(a > 0.0f ? 0 : 8);
                this.A0.setAlpha(a);
                this.A0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            f3();
            h3();
            return;
        }
        if (i == 3) {
            d3();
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
            c3();
            return;
        }
        if (i == 6) {
            f3();
            h3();
        } else {
            if (i == 7) {
                Y2();
                return;
            }
            if (i == 8) {
                X2();
                i3();
            } else if (i == 9) {
                i3();
            }
        }
    }

    public final void P2() {
        an.i3(new ym3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.i0[0].s;
            cp7 cp7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                cp7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (cp7Var == null) {
                return dialog.pinned;
            }
            if (cp7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(xp3 xp3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat c1;
        if (xp3Var != null && dialog != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(xp3Var)) {
                    return true;
                }
                cp7 z3 = z3(xp3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = wp7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (cm3.B(j) && (c1 = wp7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean P5(long j) {
        TLRPC.Chat O0;
        go3 go3Var;
        if ((this.X0 <= 1 && ((go3Var = this.G1) == null || go3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !cm3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || xg2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        dl.r0(this, oo6.M0(2131744837, null), oo6.M0(2131744829, null), null);
        return false;
    }

    public final boolean Q2(xp3 xp3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !xp3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / an.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            jr jrVar = xp3Var.b;
            if (i2 < f) {
                jrVar.A(-i);
                return true;
            }
            jrVar.A(y3 - i);
            return true;
        }
        int M = an.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        jr jrVar2 = xp3Var.b;
        if (i3 < i4) {
            jrVar2.A(-i3);
            return true;
        }
        jrVar2.A(M - i3);
        return true;
    }

    public final boolean Q3(int i) {
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            if (getMessagesController().y2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(xp3 xp3Var) {
        if (xp3Var == null) {
            return false;
        }
        if (S3(xp3Var)) {
            return true;
        }
        cp7 z3 = z3(xp3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = wp7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!cm3.y(j)) {
            if (!cm3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131745152, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                dfVar.X = oo6.M0(2131743537, null);
            } else if (i3 != 0) {
                dfVar.X = oo6.M0(2131746740, null);
            } else {
                dfVar.X = oo6.M0(2131748746, null);
            }
            alertDialog$Builder.g(oo6.M0(2131747396, null), null);
            showDialog(dfVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!xg2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            TLRPC.Chat O02 = wp7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((xg2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = oo6.M0(2131745152, null);
        df dfVar2 = alertDialog$Builder2.a;
        dfVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            dfVar2.X = oo6.M0(2131743538, null);
        } else if (i4 == 2) {
            dfVar2.X = oo6.M0(2131746151, null);
        } else {
            dfVar2.X = oo6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(oo6.M0(2131747396, null), null);
        showDialog(dfVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (xg2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (an.S1()) {
            getNotificationCenter().k(q28.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        vs2 vs2Var;
        TLRPC.ChatFull chatFull;
        bq3 bq3Var = this.O1;
        if (bq3Var == null || (vs2Var = this.V1) == null || (chatFull = this.f3) == null) {
            return;
        }
        bq3Var.j(vs2Var, (this.d3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(oo6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(xp3 xp3Var) {
        return xp3Var != null && Q3(xp3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void S4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yp3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(xp3 xp3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = xp3Var.c.K0();
        int M0 = xp3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        mp3 mp3Var = this.D0;
        if (mp3Var != null && mp3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            qo9 N = xp3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = xp3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = xp3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((cp7) V0.get(xp3Var.h)).g;
                int i6 = wp7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, xp3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, xp3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = xp3Var.s) == 7 || i == 8 || S3(xp3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = xp3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            an.h3(new Runnable() { // from class: nn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    yp3 yp3Var = yp3.this;
                                    if (z3) {
                                        wp7 messagesController = yp3Var.getMessagesController();
                                        int i7 = yp3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.i3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        yp3Var.getMessagesController().i3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().Z1.get(this.b3);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().a2.get(this.b3)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = xp3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            an.h3(new Runnable() { // from class: nn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    yp3 yp3Var = yp3.this;
                                    if (z3) {
                                        wp7 messagesController = yp3Var.getMessagesController();
                                        int i7 = yp3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        yp3Var.getMessagesController().i3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = xp3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    an.h3(new Runnable() { // from class: nn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            yp3 yp3Var = yp3.this;
                            if (z3) {
                                wp7 messagesController = yp3Var.getMessagesController();
                                int i7 = yp3Var.b3;
                                boolean z92 = z4;
                                messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                yp3Var.getMessagesController().i3(1, -1, 100, z822, null);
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
        i2 = xp3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        an.h3(new Runnable() { // from class: nn3
            @Override // java.lang.Runnable
            public final void run() {
                yp3 yp3Var = yp3.this;
                if (z3) {
                    wp7 messagesController = yp3Var.getMessagesController();
                    int i7 = yp3Var.b3;
                    boolean z92 = z4;
                    messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    yp3Var.getMessagesController().i3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        w41 w41Var = new w41(getParentActivity(), this.resourceProvider);
        w41Var.h(R.raw.email_check_inbox, new String[0]);
        w41Var.b.setText(oo6.M0(2131742157, null));
        p51.g(this, w41Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, cp7 cp7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean R3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (cp7Var != null) {
            int i5 = cp7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((TLRPC.Dialog) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (cp7Var != null) {
            LongSparseIntArray longSparseIntArray = cp7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().M3(cp7Var);
            }
            R3 = true;
        } else {
            R3 = getMessagesController().R3(j, z, null, -1L);
        }
        if (R3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) v3.get(i8)).id == j) {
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
            ArrayList arrayList = this.W1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                xp3 xp3Var = this.i0[0];
                zn3 zn3Var = xp3Var.c;
                if (xp3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                zn3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                an.i3(new ym3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        zae G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e n0 = iu0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
            return;
        }
        if (obj instanceof hh7) {
            hh7 hh7Var = (hh7) obj;
            Bundle bundle = new Bundle();
            long E0 = hh7.E0(hh7Var.k);
            TLRPC.Message message = hh7Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", hh7.E0(message));
            } else {
                bundle.putLong("chat_id", -hh7.E0(message));
            }
            bundle.putInt("message_id", hh7Var.i1());
            qx1 qx1Var = new qx1(bundle);
            J3(qx1Var, hh7Var);
            presentFragment(qx1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(fqd.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / q28.J2));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 == null) {
            return;
        }
        int M2 = M2();
        int i = 0;
        while (true) {
            xp3[] xp3VarArr = this.i0;
            if (i >= xp3VarArr.length) {
                return;
            }
            xp3 xp3Var = xp3VarArr[i];
            if (xp3Var != null) {
                up3 up3Var = xp3Var.a;
                up3Var.setPadding(0, up3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        zda zdaVar = this.G0.u0;
        if (i < zdaVar.d0 || i >= zdaVar.e0) {
            obj = Boolean.FALSE;
        } else {
            zae G = zdaVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = oo6.M0(2131754133, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.a0(null, null, 2131754132, "\"" + nee.r(user) + "\"");
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.j(oo6.M0(2131745885, null), new db2((Object) this, (Object) user, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        xp3[] xp3VarArr = this.i0;
        if (xp3VarArr != null && !this.X1) {
            for (xp3 xp3Var : xp3VarArr) {
                if (xp3Var.getVisibility() == 0) {
                    if (z) {
                        xn3 xn3Var = xp3Var.y;
                        xn3Var.D();
                        xn3Var.A = true;
                    }
                    xp3Var.b(z);
                    T2(xp3Var);
                }
            }
        }
        mp3 mp3Var = this.D0;
        if (mp3Var == null || mp3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        vd2 vd2Var = this.D1;
        if (vd2Var != null) {
            vd2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + an.M(9.0f) + an.M(7.0f));
        }
    }

    public final void W3(xp3 xp3Var, View view, int i) {
        int i2;
        if (view instanceof kh5) {
            return;
        }
        boolean z = view instanceof ul3;
        if (z) {
            ul3 ul3Var = (ul3) view;
            if (ul3Var.r2) {
                q5(ul3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, xp3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof ymd)) {
            xp3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = rw2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            yo5 yo5Var = new yo5(m);
            yo5Var.a0 = new ao3(this);
            presentFragment(yo5Var);
            return;
        }
        if ((view instanceof xq3) && ((i2 = xp3Var.s) == 7 || i2 == 8)) {
            hq3 hq3Var = (hq3) xp3Var.d.Q.get(0);
            nhc nhcVar = (hq3Var == null || hq3Var.a != 17) ? null : hq3Var.i;
            if (nhcVar != null) {
                cp7 cp7Var = getMessagesController().Q[xp3Var.s - 7];
                if (cp7Var != null) {
                    int i5 = cp7Var.a;
                    gw4 gw4Var = new gw4(this, false);
                    gw4Var.S1 = -1;
                    gw4Var.W1 = "";
                    gw4Var.X1 = new ArrayList();
                    gw4Var.Z1 = "";
                    gw4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    gw4Var.c2 = arrayList;
                    gw4Var.t2 = -1;
                    gw4Var.w2 = -5;
                    gw4Var.S1 = i5;
                    gw4Var.U1 = nhcVar;
                    arrayList.clear();
                    gw4Var.a2 = nhcVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((cp7) arrayList2.get(i4)).a == i5) {
                                gw4Var.W1 = ((cp7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    gw4Var.W0();
                    showDialog(gw4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((ul3) view).c2;
            an.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, xp3Var.d);
    }

    public final void W4(xp3 xp3Var) {
        int i;
        if (xp3Var.getVisibility() != 0) {
            return;
        }
        int i2 = xp3Var.d.w;
        if (xp3Var.s == 0 && F3() && xp3Var.a.getChildCount() == 0 && xp3Var.w == 2) {
            ((vh6) xp3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        xp3Var.d.getClass();
        xp3Var.d.Q();
        int b = xp3Var.d.b();
        if (b == 1 && i2 == 1 && xp3Var.d.d(0) == 5) {
            xp3Var.b(true);
        } else {
            xp3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                xp3Var.H.b(i2);
            }
        }
        try {
            xp3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? xp3Var.x : null);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        T2(xp3Var);
    }

    public final void X2() {
        xp3 xp3Var;
        float w3 = w3(true);
        mp3 mp3Var = this.D0;
        if (mp3Var != null) {
            boolean z = mp3Var.getAlpha() != w3;
            float V1 = an.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (xp3Var = this.i0[0]) != null) {
                xp3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (wp7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(rw2.m("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.H2 != null) {
            ArrayList arrayList = this.N2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(ls7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.H2.s(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
        }
    }

    public final void X4() {
        boolean z;
        if (this.R == 0.0f || (z = this.O)) {
            return;
        }
        float f = z ? -y3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
        animatorSet.setInterpolator(c93.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = an.V1(0.2f, 1.0f, f);
        io3 io3Var = this.H1;
        if (io3Var != null) {
            io3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        vd2 vd2Var = this.D1;
        if (vd2Var != null) {
            vd2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        wp7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        no4 no4Var;
        mp3 mp3Var = this.D0;
        if (mp3Var == null) {
            A5(true, true);
            mp3Var = this.D0;
            if (mp3Var == null) {
                return;
            }
        }
        int tabsCount = mp3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((cp7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        mp3 mp3Var2 = this.D0;
        if (tabsCount < 0) {
            mp3Var2.getClass();
        } else if (tabsCount < mp3Var2.getTabsCount()) {
            no4Var = (no4) mp3Var2.h.get(tabsCount);
            if (no4Var != null) {
                mp3 mp3Var3 = this.D0;
                ArrayList arrayList = mp3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                mp3Var3.i((no4) w50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            xp3[] xp3VarArr = this.i0;
            if (xp3VarArr == null || xp3VarArr.length <= 0 || xp3VarArr[0].h != no4Var.a) {
                this.D0.i(no4Var, tabsCount);
                return;
            }
            return;
        }
        no4Var = null;
        if (no4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        py4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(df[] dfVarArr) {
        qt2.e(dfVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        qo3 qo3Var = this.K3;
        if (qo3Var == null || !qo3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -an.M(81.0f);
            xp3[] xp3VarArr = this.i0;
            if (!z) {
                xp3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                v87 v87Var = xp3VarArr[0].r;
                v87Var.b = 1;
                v87Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        py4.d(this.k0, uwb.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(df dfVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, i2d i2dVar) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (tLObject == null) {
            dl.c0(this.currentAccount, tL_error, this, i2dVar, new Object[0]);
            getNotificationCenter().k(q28.x1, Long.valueOf(j), i2dVar, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((bkc) tLObject).confirm_text;
        hv hvVar = new hv((Object) this, j, (byte) 13);
        Pattern pattern = dl.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = aee.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            hrd.X(textView, fqd.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((oo6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            je0 je0Var = new je0((bqd) null);
            je0Var.s(an.M(12.0f));
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(20.0f));
            frameLayout.addView(vg0Var, hyg.d(40, 40.0f, (oo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            jl4.w(textView2, fqd.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((oo6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(oo6.M0(2131748887, null));
            boolean z = oo6.a0;
            frameLayout.addView(textView2, hyg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                je0Var.p(chat);
                vg0Var.g(chat, je0Var);
            } else if (nee.B(user)) {
                je0Var.p = 0.8f;
                je0Var.f(12);
                vg0Var.m(null, null, je0Var, user);
            } else if (user.id == e2) {
                je0Var.p = 0.8f;
                je0Var.f(1);
                vg0Var.m(null, null, je0Var, user);
            } else {
                je0Var.p = 1.0f;
                je0Var.q(user);
                vg0Var.g(user, je0Var);
            }
            textView.setText(an.X2(str));
            alertDialog$Builder.j(oo6.M0(2131748907, null), new l0(hvVar, (byte) 12));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        qda qdaVar = this.c0;
        if (qdaVar != null) {
            qdaVar.b(true);
        }
        lp3 lp3Var = this.b0;
        if (lp3Var != null) {
            lp3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.Rk));
        hashSet.add(Integer.valueOf(fqd.Qk));
        hashSet.add(Integer.valueOf(fqd.Vk));
        hashSet.add(Integer.valueOf(fqd.Uk));
        hashSet.add(Integer.valueOf(fqd.Tk));
        hashSet.add(Integer.valueOf(fqd.Sk));
        hashSet.add(Integer.valueOf(fqd.Li));
        hashSet.add(Integer.valueOf(fqd.a8));
        hashSet.add(Integer.valueOf(fqd.He));
        hashSet.add(Integer.valueOf(fqd.Bj));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.Ge));
        hashSet.add(Integer.valueOf(fqd.Fe));
        hashSet.add(Integer.valueOf(fqd.Ee));
        hashSet.add(Integer.valueOf(fqd.De));
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.pj));
        hashSet.add(Integer.valueOf(fqd.N8));
        hashSet.add(Integer.valueOf(fqd.Z8));
        hashSet.add(Integer.valueOf(fqd.Q8));
        hashSet.add(Integer.valueOf(fqd.P8));
        hashSet.add(Integer.valueOf(fqd.O8));
        hashSet.add(Integer.valueOf(fqd.M9));
        hashSet.add(Integer.valueOf(fqd.L9));
        hashSet.add(Integer.valueOf(fqd.a9));
        hashSet.add(Integer.valueOf(fqd.g9));
        hashSet.add(Integer.valueOf(fqd.Rl));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.Y8));
        hashSet.add(Integer.valueOf(fqd.X8));
        hashSet.add(Integer.valueOf(fqd.W8));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.G7));
        hashSet.add(Integer.valueOf(fqd.H7));
        hashSet.add(Integer.valueOf(fqd.b9));
        hashSet.add(Integer.valueOf(fqd.h9));
        hashSet.add(Integer.valueOf(fqd.f9));
        hashSet.add(Integer.valueOf(fqd.S8));
        hashSet.add(Integer.valueOf(fqd.i9));
        hashSet.add(Integer.valueOf(fqd.d9));
        hashSet.add(Integer.valueOf(fqd.e9));
        hashSet.add(Integer.valueOf(fqd.F7));
        hashSet.add(Integer.valueOf(fqd.V7));
        hashSet.add(Integer.valueOf(fqd.U7));
        hashSet.add(Integer.valueOf(fqd.T7));
        hashSet.add(Integer.valueOf(fqd.S7));
        hashSet.add(Integer.valueOf(fqd.R7));
        hashSet.add(Integer.valueOf(fqd.Q7));
        hashSet.add(Integer.valueOf(fqd.P7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.E7));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.j6));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.e7));
        hashSet.add(Integer.valueOf(fqd.ik));
        hashSet.add(Integer.valueOf(fqd.T5));
        hashSet.add(Integer.valueOf(fqd.v9));
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.u9));
        hashSet.add(Integer.valueOf(fqd.s9));
        hashSet.add(Integer.valueOf(fqd.r9));
        hashSet.add(Integer.valueOf(fqd.q9));
        hashSet.add(Integer.valueOf(fqd.p9));
        hashSet.add(Integer.valueOf(fqd.o9));
        hashSet.add(Integer.valueOf(fqd.n9));
        hashSet.add(Integer.valueOf(fqd.m9));
        hashSet.add(Integer.valueOf(fqd.l9));
        hashSet.add(Integer.valueOf(fqd.k9));
        hashSet.add(Integer.valueOf(fqd.j9));
        hashSet.add(Integer.valueOf(fqd.c9));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.V8));
        hashSet.add(Integer.valueOf(fqd.U8));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.O9));
        hashSet.add(Integer.valueOf(fqd.N9));
        hashSet.add(Integer.valueOf(fqd.qi));
        hashSet.add(Integer.valueOf(fqd.C5));
        hashSet.add(Integer.valueOf(fqd.y8));
        hashSet.add(Integer.valueOf(fqd.A8));
    }

    public final void b3() {
        py4.d(this.j0, uwb.C(pwa.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        this.g0 = f;
        for (xp3 xp3Var : this.i0) {
            up3 up3Var = xp3Var.a;
            for (int i = 0; i < up3Var.getChildCount(); i++) {
                View childAt = up3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= xp3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        py4.d(this.n0, uwb.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        no3 no3Var = this.I0;
        if (no3Var != null) {
            no3Var.invalidate();
        }
    }

    public final /* synthetic */ void c4() {
        if (this.i0 == null) {
            return;
        }
        if (this.X1 || this.isPaused) {
            this.V3 = true;
            return;
        }
        this.V3 = false;
        getMessagesController().o5(null);
        V4(false);
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 == null || this.X1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        } else {
            this.W1 = null;
        }
        this.X1 = z;
        xp3 xp3Var = this.i0[0];
        xp3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = xp3Var.a.g0();
        xp3[] xp3VarArr = this.i0;
        if (g0) {
            xp3VarArr[0].a.post(new ym3(this, b));
        } else {
            xp3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        mp3 mp3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (mp3Var = this.D0) == null || mp3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        fp3 fp3Var = this.G0;
        if (fp3Var == null) {
            return true;
        }
        fp3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        n40 n40Var = new n40(this, context, this.resourceProvider, (byte) 1);
        n40Var.setAllowOverlayTitle(true);
        n40Var.K0 = true;
        if (n40Var.J0 == null) {
            b6 b6Var = new b6(n40Var.getContext(), (byte) 0);
            n40Var.J0 = b6Var;
            n40Var.addView(b6Var);
        }
        hrd.l(n40Var, 3, fqd.n8, getResourceProvider());
        hrd.a(n40Var, fqd.t8, getResourceProvider(), true);
        hrd.l(n40Var, 1, fqd.p8, getResourceProvider());
        hrd.b(n40Var, fqd.s8, getResourceProvider(), true);
        if (n40Var.D1 == null) {
            c6 c6Var = new c6(n40Var, n40Var.getContext(), n40Var.N0, n40Var.S0);
            n40Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            n40Var.addView(n40Var.D1);
        }
        n40Var.getAdditionalSubTitleOverlayContainer().setTranslationX(an.M(4.0f));
        n40Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-an.M(3.0f));
        if (!this.inPreviewMode && (!an.S1() || this.b3 == 0 || N3())) {
            return n40Var;
        }
        n40Var.setOccupyStatusBar(false);
        return n40Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v181, types: [pn9, up3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [vd2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r12v7, types: [pn9, up3] */
    /* JADX WARN: Type inference failed for: r12v8, types: [pn9, up3] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, up3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v283, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v23, types: [go0] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        qx1 qx1Var;
        mp3 mp3Var;
        lp3 lp3Var;
        lp3 lp3Var2;
        bq3 bq3Var;
        sp3 sp3Var;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        an.h3(new bj1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        s6 y = this.actionBar.y();
        y.setTranslationX(-an.M(5.0f));
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.N();
        this.n0 = a;
        a.setOnClickListener(new dn3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = fqd.n8;
            int themedColor = getThemedColor(i2);
            int i3 = fqd.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.q0 = t7Var;
            t7Var.setText(oo6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                hrd.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            hrd.R(t7Var2, t7Var2.getBackground(), null, hrd.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new dn3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new rd9(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(oo6.L0(2131748244), 0, this.r0);
            this.s0.setContentDescription(oo6.L0(2131746165));
            t7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(oo6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            ex3 ex3Var = new ex3(context2, this.currentAccount);
            this.l0 = ex3Var;
            c.addView(ex3Var);
            this.k0.setContentDescription(oo6.L0(2131751266));
            this.k0.setVisibility(8);
            E5(false, false);
        }
        lp3 lp3Var3 = new lp3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = lp3Var3;
        lp3Var3.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            an.F2(a3);
            this.p0.setOnClickListener(new dn3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new jn3(this, b6));
        this.b0.r.setOnFocusChangeListener(new lv0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        qda qdaVar = new qda(r3, new h40(this, b7));
        this.c0 = qdaVar;
        r3.addTextChangedListener(qdaVar);
        this.b0.setSearchFiltersListener(new cp3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(oo6.L0(2131754834));
            this.o0.setOnClickListener(new dn3(this, (byte) 9));
            this.o0.setOnLongClickListener(new in3(this, b5));
        }
        this.n0.setSearchFieldHint(oo6.L0(2131745398));
        this.n0.setContentDescription(oo6.L0(2131745398));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(oo6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(oo6.L0(2131745814));
            } else if (this.S0) {
                this.actionBar.setTitle(oo6.L0(2131745993));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(oo6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(oo6.L0(2131745224));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(oo6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(oo6.L0(2131745225));
                        } else {
                            this.actionBar.setTitle(oo6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(oo6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(oo6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(oo6.L0(2131752060));
                        } else {
                            aVar.setTitle(oo6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(oo6.L0(2131752033));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(oo6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(oo6.L0(2131752048));
                    } else {
                        aVar2.setTitle(oo6.L0(2131745225));
                    }
                }
            }
            hrd.h(fqd.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                yf0 yf0Var = new yf0(false);
                this.j1 = yf0Var;
                r4.setBackButtonDrawable(yf0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(oo6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(cm3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(an.M(28.0f));
                this.h3 = new je0(this.e3);
                vg0 vg0Var = new vg0(getContext());
                this.g3 = vg0Var;
                vg0Var.setRoundRadius(an.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, hyg.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                nn nnVar = new nn(an.M(26.0f), null);
                this.I3 = nnVar;
                nnVar.a = true;
                Drawable e = w50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, an.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + an.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(fqd.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                J5(aee.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new jn3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            mp3 mp3Var2 = new mp3(this, context2, this.resourceProvider);
            this.D0 = mp3Var2;
            mp3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new pp3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && aee.c() > 1) {
            this.I1 = y.f(11, 0, an.M(56.0f));
            je0 je0Var = new je0();
            je0Var.s(an.M(12.0f));
            vg0 vg0Var2 = new vg0(context2);
            vg0Var2.setRoundRadius(an.M(18.0f));
            this.I1.addView(vg0Var2, hyg.e(36, 36, 17));
            this.I1.setOnClickListener(new dn3(this, b7));
            this.I1.setOnLongClickListener(new in3(this, (byte) 2));
            TLRPC.User f3 = getUserConfig().f();
            je0Var.q(f3);
            ImageReceiver imageReceiver = vg0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            vg0Var2.k(mz5.m(i7, 1, f3), "50_50", mz5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? je0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, b8));
        rp3 rp3Var = new rp3(this, context2);
        this.fragmentView = rp3Var;
        this.C4 = new qn3(this, rp3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new xp3[i8];
        int i9 = 0;
        while (true) {
            byte b9 = 12;
            if (i9 >= i8) {
                break;
            }
            xp3 xp3Var = new xp3(this, context2);
            rp3Var.addView(xp3Var, hyg.c(-1.0f, -1));
            xp3Var.s = this.W0;
            this.i0[i9] = xp3Var;
            ht4 ht4Var = new ht4(context2);
            xp3Var.x = ht4Var;
            ht4Var.setViewType(7);
            xp3Var.x.setVisibility(b3);
            xp3Var.addView(xp3Var.x, hyg.e(-2, -2, i6));
            up3 up3Var = new up3(this, context2, xp3Var);
            xp3Var.a = up3Var;
            this.glassEngine.b(up3Var);
            up3 up3Var2 = xp3Var.a;
            xp3Var.b = new jr(up3Var2, b8);
            up3Var2.setAllowStopHeaveOperations(true);
            xp3Var.a.setAccessibilityEnabled(r11);
            xp3Var.a.x1(r11, true);
            xp3Var.a.setClipToPadding(r11);
            xp3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                hrd.h(fqd.U6, getResourceProvider(), xp3Var.a);
            }
            xp3Var.y = new xn3(xp3Var.a, xp3Var);
            xp3Var.a.setVerticalScrollBarEnabled(true);
            xp3Var.a.setInstantClick(true);
            zn3 zn3Var = new zn3(this, xp3Var);
            xp3Var.c = zn3Var;
            zn3Var.i1(1);
            xp3Var.a.setLayoutManager(xp3Var.c);
            xp3Var.a.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
            xp3Var.addView(xp3Var.a, hyg.c(-1.0f, -1));
            xp3Var.a.setOnItemClickListener(new db2((Object) this, (Object) xp3Var, (byte) 27));
            xp3Var.a.setOnItemLongClickListener(new ea7(this, xp3Var, r11, (byte) 25));
            xp3Var.f = new wp3(this, xp3Var);
            xp3Var.H = new um9(xp3Var.a, r11);
            c76 c76Var = new c76(xp3Var.f);
            xp3Var.e = c76Var;
            c76Var.h(xp3Var.a);
            xp3Var.a.setOnScrollListener(new bo3(this, xp3Var));
            xp3Var.w = pwa.m1 ? (byte) 2 : r11;
            if (xp3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                xp3Var.n = new co3(oo6.L0(2131754715), oo6.L0(2131754717), xp3Var);
                boolean F3 = F3();
                co3 co3Var = xp3Var.n;
                if (F3) {
                    co3Var.g();
                } else {
                    co3Var.b();
                }
                xp3Var.n.X = xp3Var.w != 0 ? true : r11;
            }
            rp3 rp3Var2 = rp3Var;
            int i10 = i9;
            int i11 = i8;
            do3 do3Var = new do3(this, this, context, xp3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, xp3Var);
            context2 = context;
            xp3Var.d = do3Var;
            do3Var.O = xp3Var.a;
            do3Var.U = this.y2;
            if (xp3Var.s == 3) {
                do3Var.n = getMessagesController().r5() && (sp3Var = this.H2) != null && sp3Var.I();
            }
            if (an.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    xp3Var.d.s = j;
                }
            }
            do3 do3Var2 = xp3Var.d;
            do3Var2.P = xp3Var.n;
            xp3Var.a.setAdapter(do3Var2);
            xp3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? xp3Var.x : null);
            v87 v87Var = new v87(xp3Var.a, xp3Var.c);
            xp3Var.r = v87Var;
            v87Var.c = true;
            v87Var.d = true;
            v87Var.h = new en3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            rp3Var = rp3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        rp3 rp3Var3 = rp3Var;
        byte b10 = 3;
        aq3 aq3Var = new aq3(context2);
        this.P1 = aq3Var;
        int i12 = fqd.X5;
        aq3Var.setColor(fqd.t0(i12));
        rp3Var3.addView(this.P1, hyg.e(-1, 100, 48));
        this.F0 = rp3Var3.getChildCount();
        dda ddaVar = new dda((Activity) getContext());
        this.d0 = ddaVar;
        rp3Var3.addView(ddaVar, hyg.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        dda ddaVar2 = this.d0;
        jo0 o = d0g.o(this.resourceProvider);
        ?? r5 = this.A4;
        eo0 b11 = r5.b(ddaVar2, o);
        g09.s(b11, an.M(18.0f), 6.666f);
        this.d0.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        this.d0.setBlurredBackground(b11);
        fq4 fq4Var = new fq4(getParentActivity(), null);
        this.f0 = fq4Var;
        fq4Var.setPadding(0, an.M(3.0f), 0, an.M(3.0f));
        fq4 fq4Var2 = this.f0;
        fq4Var2.l3 = false;
        fq4Var2.setOnItemClickListener(new fn3(this, b2));
        this.d0.addView(this.f0, hyg.e(-1, -1, 48));
        py4 py4Var = new py4(this.resourceProvider, context2, true);
        this.y0 = py4Var;
        py4Var.setContentDescription(oo6.L0(2131744008));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new dn3(this, (byte) 19));
        rp3Var3.addView(this.y0, py4.c());
        py4 py4Var2 = new py4(context2, this.resourceProvider);
        this.x0 = py4Var2;
        rp3Var3.addView(py4Var2, py4.b());
        this.x0.setOnClickListener(new dn3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && wp7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            ls5 ls5Var = new ls5(context2, 2);
            ls5Var.s(8.0f);
            ls5Var.d = 8000L;
            ls5Var.j(true);
            ls5Var.h = an.M(165.0f);
            ls5Var.r(true);
            ls5Var.v(an.L2(oo6.L0(2131744165), nub.l(context2), "%s"));
            ls5Var.p(1.0f, -40.0f);
            ls5Var.i(getThemedColor(fqd.oj));
            ls5Var.u0 = new jn3(this, (byte) 13);
            this.t0 = ls5Var;
            rp3Var3.addView(ls5Var, hyg.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        K5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                vd2 vd2Var = new vd2(context2);
                this.D1 = vd2Var;
                vd2Var.setClipChildren(false);
                ?? r0 = this.D1;
                p8f p8fVar = this.w;
                r0.setWindowInsetsProvider(p8fVar);
                vd2 vd2Var2 = this.D1;
                vd2Var2.setInputIslandBubbleDrawable(r5.b(vd2Var2, d0g.o(this.resourceProvider)));
                vd2 vd2Var3 = this.D1;
                vd2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(vd2Var3, d0g.o(this.resourceProvider)));
                no0 no0Var = new no0(this.B4.b(this.D1, null));
                if (!pwa.f() || gl6.e(262144)) {
                    no0Var.b(an.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(no0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                go3 go3Var = this.G1;
                if (go3Var != null) {
                    go3Var.m1();
                }
                go3 go3Var2 = new go3(this, getParentActivity(), rp3Var3);
                this.G1 = go3Var2;
                go3Var2.setInAppInsetsController(p8fVar);
                this.G1.l6 = false;
                rp3Var3.setClipChildren(false);
                rp3Var3.setClipToPadding(false);
                go3 go3Var3 = this.G1;
                go3Var3.getClass();
                go3Var3.a3 = !an.E && ((qx1Var = go3Var3.H3) == null || !qx1Var.isInBubbleMode());
                this.G1.M1(false, false, false);
                this.G1.X1(true, false);
                this.G1.r2.setPadding(0, an.M(1.0f), an.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, hyg.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                rp3Var3.addView(this.D1.getFadeView(), hyg.c(-1.0f, -1));
                rp3Var3.addView(this.D1, hyg.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new ho3(this));
                io3 io3Var = new io3(this, context2, this.resourceProvider);
                this.H1 = io3Var;
                int M = an.M(52.0f);
                int M2 = an.M(38.0f);
                io3Var.O = M;
                io3Var.P = M2;
                io3 io3Var2 = this.H1;
                float M3 = an.M(7.0f);
                float M4 = an.M(8.0f);
                io3Var2.S = M3;
                io3Var2.T = M4;
                io3 io3Var3 = this.H1;
                io3Var3.w0 = true;
                rp3Var3.addView(io3Var3, hyg.e(q28.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new dn3(this, b));
                this.H1.setOnLongClickListener(new in3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                dd9.o(this.J1, an.M(12.0f));
                mp3Var = this.D0;
                if (mp3Var != null) {
                    eo0 b12 = r5.b(mp3Var, d0g.s(this.resourceProvider));
                    g09.s(b12, an.M(18.0f), 6.666f);
                    this.D0.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new jn3(this, (byte) 2), new jn3(this, b));
                    rp3Var3.addView(this.D0, hyg.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                lp3Var = this.b0;
                if (lp3Var != null) {
                    lp3Var.setupBlurredBackground(r5.b(lp3Var, d0g.o(this.resourceProvider)));
                }
                no3 no3Var = new no3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = no3Var;
                no3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? an.M(68.0f) : an.O(16.66f));
                no3 no3Var2 = this.I0;
                no3Var2.p0 = false;
                no3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    wp7.w1(this.currentAccount).M1();
                }
                rp3Var3.addView(this.actionBar, hyg.c(-2.0f, -1));
                if (!this.q2) {
                    yo yoVar = new yo(context2);
                    this.J3 = yoVar;
                    rp3Var3.addView(yoVar, hyg.e(20, 20, 51));
                }
                lp3Var2 = this.b0;
                if (lp3Var2 != null) {
                    rp3Var3.addView(lp3Var2, hyg.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = rp3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(an.M(4.0f));
                    hrd.d(this.actionBar, fqd.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    hrd.b(this.actionBar, fqd.I8, getResourceProvider(), false);
                    hrd.a(this.actionBar, fqd.H8, getResourceProvider(), false);
                    this.actionBar.Q(getThemedColor(fqd.K8), false);
                    this.actionBar.Q(getThemedColor(fqd.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(fr2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new dn3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    rp3Var3.addView(this.O0, hyg.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    s5(true, false, false, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    s5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    lp3 lp3Var4 = this.b0;
                    if (lp3Var4 != null) {
                        lp3Var4.setTranslationY(B3() + (-an.M(36.0f)));
                    }
                } else {
                    s5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                rp3 rp3Var4 = (rp3) this.fragmentView;
                Objects.requireNonNull(rp3Var4);
                aVar3.setDrawBlurBackground(new nq2(rp3Var4, (byte) 26));
                this.K3 = new qo3(this, context2, rp3Var3, context2);
                A5(true, false);
                this.K3.setOpenProgress(f2);
                rp3Var3.addView(this.I0, hyg.c(81.0f, -1));
                rp3Var3.addView(this.K3, hyg.c(-1.0f, -1));
                this.J0 = new zp3(context2);
                bq3Var = this.O1;
                if (bq3Var != null) {
                    rp3Var3.addView(bq3Var, hyg.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && xg2.c(this.e3)) {
                    gr2 gr2Var = new gr2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) oo6.L0(2131751912));
                    spannableStringBuilder2.setSpan(gr2Var, 0, 1, 33);
                    y71 y71Var = new y71(context2, this.resourceProvider);
                    this.z0 = y71Var;
                    y71Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new pk3(this, new df[1], b10));
                    h22 h22Var = new h22(getContext());
                    this.A0 = h22Var;
                    h22Var.setupColorKey(fqd.U6);
                    this.A0.setFadeZoneBottom(an.M(f) + an.n);
                    this.A0.setFadeHeightBottom(an.M(24.0f));
                    rp3Var3.addView(this.A0, hyg.g());
                    rp3Var3.addView(this.z0, hyg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
                }
                M5(false);
                D5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new en3(this, (byte) 6);
                View view = this.fragmentView;
                en3 en3Var = new en3(this, (byte) 7);
                WeakHashMap weakHashMap = dme.a;
                vle.i(view, en3Var);
                return this.fragmentView;
            }
        } else {
            bq3 bq3Var2 = new bq3(context2);
            this.O1 = bq3Var2;
            byte b13 = 17;
            bq3Var2.setOnAnimatedHeightChangedListener(new jn3(this, b13));
            eo0 a5 = r5.a(this.O1);
            a5.q(d0g.o(this.resourceProvider));
            a5.r(an.M(7.0f));
            f = 72.0f;
            this.O1.setPadding(an.M(11.0f), an.M(21.0f), an.M(11.0f), an.M(21.0f));
            this.O1.setBlurredBackground(a5);
            this.O1.setDefaultRadiusDp(this.d3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.L1 = frameLayout;
            this.O1.addView(frameLayout);
            this.O1.i(5, this.L1);
            this.O1.h(this.L1);
            this.O1.j(this.L1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.N1 = frameLayout2;
            this.O1.addView(frameLayout2);
            b = 4;
            this.O1.i(4, this.N1);
            this.O1.h(this.N1);
            this.O1.j(this.N1, true, false);
            eo3 eo3Var = new eo3(this, context2, this, (byte) 0);
            this.K1 = eo3Var;
            this.L1.addView(eo3Var);
            eo3 eo3Var2 = new eo3(this, context2, this, (byte) 1);
            this.M1 = eo3Var2;
            this.N1.addView(eo3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            xq3 xq3Var = new xq3(context2);
            this.R1 = xq3Var;
            xq3Var.setBackground(fqd.L0(false));
            y5();
            w91.l0(new zm3(this, (byte) 0));
            w91.u0(new gc2(this, b13));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                vs2 vs2Var = new vs2(this.resourceProvider, context2, true);
                this.V1 = vs2Var;
                vs2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, oo6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(fqd.L0(false));
                this.V1.setOnClickListener(new dn3(this, b10));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        mp3Var = this.D0;
        if (mp3Var != null) {
        }
        lp3Var = this.b0;
        if (lp3Var != null) {
        }
        no3 no3Var3 = new no3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = no3Var3;
        no3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? an.M(68.0f) : an.O(16.66f));
        no3 no3Var22 = this.I0;
        no3Var22.p0 = false;
        no3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            wp7.w1(this.currentAccount).M1();
        }
        rp3Var3.addView(this.actionBar, hyg.c(-2.0f, -1));
        if (!this.q2) {
        }
        lp3Var2 = this.b0;
        if (lp3Var2 != null) {
        }
        this.B0 = rp3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        hrd.b(this.actionBar, fqd.I8, getResourceProvider(), false);
        hrd.a(this.actionBar, fqd.H8, getResourceProvider(), false);
        this.actionBar.Q(getThemedColor(fqd.K8), false);
        this.actionBar.Q(getThemedColor(fqd.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(fr2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new dn3(this, (byte) 6));
            this.O0.setVisibility(8);
            rp3Var3.addView(this.O0, hyg.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        rp3 rp3Var42 = (rp3) this.fragmentView;
        Objects.requireNonNull(rp3Var42);
        aVar32.setDrawBlurBackground(new nq2(rp3Var42, (byte) 26));
        this.K3 = new qo3(this, context2, rp3Var3, context2);
        A5(true, false);
        this.K3.setOpenProgress(f2);
        rp3Var3.addView(this.I0, hyg.c(81.0f, -1));
        rp3Var3.addView(this.K3, hyg.c(-1.0f, -1));
        this.J0 = new zp3(context2);
        bq3Var = this.O1;
        if (bq3Var != null) {
        }
        if (this.d3 != 0) {
            gr2 gr2Var2 = new gr2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) oo6.L0(2131751912));
            spannableStringBuilder22.setSpan(gr2Var2, 0, 1, 33);
            y71 y71Var2 = new y71(context2, this.resourceProvider);
            this.z0 = y71Var2;
            y71Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new pk3(this, new df[1], b10));
            h22 h22Var2 = new h22(getContext());
            this.A0 = h22Var2;
            h22Var2.setupColorKey(fqd.U6);
            this.A0.setFadeZoneBottom(an.M(f) + an.n);
            this.A0.setFadeHeightBottom(an.M(24.0f));
            rp3Var3.addView(this.A0, hyg.g());
            rp3Var3.addView(this.z0, hyg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
        }
        M5(false);
        D5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new en3(this, (byte) 6);
        View view2 = this.fragmentView;
        en3 en3Var2 = new en3(this, (byte) 7);
        WeakHashMap weakHashMap2 = dme.a;
        vle.i(view2, en3Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, iw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        qo3 qo3Var;
        wb wbVar;
        mp3 mp3Var;
        if (!this.v3 && (((qo3Var = this.K3) == null || !qo3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((mp3Var = this.D0) == null || !mp3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                mp3 mp3Var2 = this.D0;
                boolean z2 = mp3Var2 == null || mp3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                mp3 mp3Var3 = this.D0;
                boolean z3 = mp3Var3 == null || mp3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                pwa.m(this.currentAccount);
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

    public final void d3() {
        py4.d(this.p0, uwb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, w66 w66Var) {
        if (this.currentAccount != i) {
            w66Var.v();
            if (getParentActivity() == null) {
                return;
            }
            sp3 sp3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            go3 go3Var = this.G1;
            CharSequence fieldText = go3Var != null ? go3Var.getFieldText() : null;
            launchActivity.P0(i);
            yp3 yp3Var = new yp3(this.arguments);
            yp3Var.H2 = sp3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    yp3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        yp3Var.K2 = null;
                    } else {
                        yp3Var.K2 = charSequence;
                        yp3Var.J2 = null;
                        yp3Var.I2 = null;
                        if (yp3Var.G1 != null) {
                            yp3Var.K2(fieldText);
                        } else {
                            yp3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                yp3Var.I2 = null;
            } else {
                yp3Var.I2 = arrayList;
                yp3Var.J2 = null;
                yp3Var.R2 = false;
                if (yp3Var.G1 != null) {
                    yp3Var.K2(fieldText);
                } else {
                    yp3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(yp3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        xp3 xp3Var;
        if (pwa.o() <= 1 || !gl6.e(32768)) {
            return;
        }
        xp3[] xp3VarArr = this.i0;
        if (z) {
            if (xp3VarArr != null && (xp3Var = xp3VarArr[0]) != null) {
                xp3Var.setLayerType(2, null);
                this.i0[0].setClipChildren(false);
                this.i0[0].setClipToPadding(false);
                this.i0[0].a.setClipChildren(false);
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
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
        if (xp3VarArr != null) {
            int i = 0;
            while (true) {
                xp3[] xp3VarArr2 = this.i0;
                if (i >= xp3VarArr2.length) {
                    break;
                }
                xp3 xp3Var2 = xp3VarArr2[i];
                if (xp3Var2 != null) {
                    xp3Var2.setLayerType(0, null);
                    xp3Var2.setClipChildren(true);
                    xp3Var2.setClipToPadding(true);
                    xp3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        no3 no3Var = this.I0;
        if (no3Var != null) {
            no3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0597, code lost:
    
        if (xg2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        cp7 cp7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        eea eeaVar;
        eea eeaVar2;
        int i5;
        boolean z2;
        byte b = 3;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == q28.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                xp3[] xp3VarArr = this.i0;
                if (i9 >= xp3VarArr.length) {
                    break;
                }
                xp3 xp3Var = xp3VarArr[i9];
                boolean Q4 = Q4(xp3Var);
                if (this.E3 && Q4) {
                    an.i3(new o33(this, xp3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(xp3Var);
                }
                i9++;
            }
            mp3 mp3Var = this.D0;
            if (mp3Var != null && mp3Var.getVisibility() == 0) {
                this.D0.d();
            }
            N5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == q28.z5) {
            O5(0, true);
            xp3[] xp3VarArr2 = this.i0;
            if (xp3VarArr2 != null) {
                for (xp3 xp3Var2 : xp3VarArr2) {
                    if (xp3Var2.getVisibility() == 0 && Q4(xp3Var2)) {
                        jn3 jn3Var = this.W3;
                        an.r(jn3Var);
                        an.i3(jn3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == q28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.d3 != chatFull.id) {
                return;
            }
            this.f3 = chatFull;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                xp3[] xp3VarArr3 = this.i0;
                if (i6 >= xp3VarArr3.length) {
                    return;
                }
                W4(xp3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == q28.f2) {
                mp3 mp3Var2 = this.D0;
                if (mp3Var2 == null || mp3Var2.getVisibility() != 0) {
                    return;
                }
                mp3 mp3Var3 = this.D0;
                int defaultTabId = mp3Var3.getDefaultTabId();
                cw cwVar = mp3Var3.J;
                ArrayList arrayList2 = mp3Var3.h;
                int i10 = mp3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                no4 no4Var = (no4) arrayList2.get(i10);
                if (no4Var.d == mp3Var3.N.r(no4Var.a) || mp3Var3.N.r(no4Var.a) < 0) {
                    return;
                }
                cwVar.n1();
                if (mp3Var3.r0.get(i10) != no4Var.a(true) || mp3Var3.m0) {
                    mp3Var3.m0 = true;
                    mp3Var3.requestLayout();
                    cwVar.setItemAnimator(mp3Var3.x0);
                    la2 la2Var = mp3Var3.M;
                    if (la2Var != null) {
                        la2Var.f();
                    }
                    mp3Var3.Q = 0;
                    no4 e = mp3Var3.e();
                    if (e != null) {
                        e.b(oo6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        mp3Var3.Q = dd9.v(24.0f, ((no4) arrayList2.get(i11)).a(true), mp3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == q28.i5) {
                O5(0, true);
                return;
            }
            if (i == q28.h5) {
                O5(0, true);
                return;
            }
            if (i == q28.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        xp3[] xp3VarArr4 = this.i0;
                        if (i12 >= xp3VarArr4.length) {
                            break;
                        }
                        up3 up3Var = xp3VarArr4[i12].a;
                        if (up3Var != null) {
                            for (int i13 = 0; i13 < up3Var.getChildCount(); i13++) {
                                View childAt = up3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                mp3 mp3Var4 = this.D0;
                if (mp3Var4 != null) {
                    mp3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == q28.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == q28.J4) {
                E5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                O5(num.intValue(), true);
                mp3 mp3Var5 = this.D0;
                if (mp3Var5 != null && mp3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = wp7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = wp7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(cm3.l(O0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = wp7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                J5(aee.h(i2).f(), true);
                return;
            }
            int i18 = q28.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == q28.a0) {
                O5(0, true);
                return;
            }
            if (i == q28.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                py4 py4Var = this.x0;
                if (py4Var != null) {
                    z2 = py4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (xp3 xp3Var3 : this.i0) {
                    xp3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(c93.f);
                    this.h0.addUpdateListener(new bn3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    xp3[] xp3VarArr5 = this.i0;
                    if (i19 >= xp3VarArr5.length) {
                        break;
                    }
                    if (!xp3VarArr5[i19].a() || getMessagesController().F0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    O5(0, true);
                    return;
                }
                return;
            }
            if (i != q28.j0) {
                if (i == q28.h0) {
                    O5(0, true);
                    return;
                }
                if (i == q28.I || i == q28.J || i == q28.L) {
                    int i20 = wp7.A5;
                    O5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == q28.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == q28.R0) {
                    fp3 fp3Var = this.G0;
                    if (fp3Var == null || (eeaVar2 = fp3Var.h0) == null || (i5 = eeaVar2.l0) == 15) {
                        return;
                    }
                    int i21 = eeaVar2.w0;
                    ms7.b0(i21).a.b(new av(i21, i5, (Object) new pr3(eeaVar2), (byte) 5));
                    return;
                }
                if (i == q28.u0) {
                    int i22 = wp7.A5;
                    O5(32768, true);
                    return;
                }
                if (i == q28.U0) {
                    fp3 fp3Var2 = this.G0;
                    if (fp3Var2 == null || (eeaVar = fp3Var2.h0) == null) {
                        return;
                    }
                    eeaVar.f();
                    return;
                }
                if (i == q28.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        E5(true, false);
                        return;
                    }
                    return;
                }
                if (i == q28.k5) {
                    E5(true, false);
                    fp3 fp3Var3 = this.G0;
                    if (fp3Var3 != null) {
                        int currentPosition = fp3Var3.getCurrentPosition();
                        wp0 wp0Var = fp3Var3.c0;
                        I5(wp0Var != null && wp0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == q28.L2) {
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
                        boolean z5 = booleanValue;
                        Runnable sn3Var = new sn3(this, chat, longValue, z5, user, z);
                        q3();
                        if (this.C0[0] == null) {
                            sn3Var.run();
                            return;
                        }
                        if (xg2.c0(chat)) {
                            sn3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(z5 ? 1 : 95, longValue, sn3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == q28.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.b3;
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
                if (i == q28.P2) {
                    A5(true, true);
                    N5(-1, true);
                    return;
                }
                if (i == q28.Q2) {
                    z3 = true;
                } else if (i != q28.R2) {
                    if (i == q28.S2) {
                        m5();
                        return;
                    }
                    if (i == q28.u1) {
                        o5();
                        y5();
                        wp7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                vu6 vu6Var = new vu6();
                                jn3 jn3Var2 = new jn3(this, (byte) 14);
                                jn3 jn3Var3 = new jn3(this, b2);
                                boolean z6 = c == 2;
                                vu6Var.J = (byte) 3;
                                vu6Var.a = 12;
                                vu6Var.j0 = jn3Var2;
                                vu6Var.k0 = jn3Var3;
                                vu6Var.m0 = z6;
                                vu6Var.n0 = true;
                                presentFragment(vu6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == q28.M) {
                            py4 py4Var2 = this.x0;
                            if (py4Var2 != null) {
                                py4Var2.b.a(true, true);
                            }
                            xp3[] xp3VarArr6 = this.i0;
                            if (xp3VarArr6 != null) {
                                for (xp3 xp3Var4 : xp3VarArr6) {
                                    do3 do3Var = xp3Var4.d;
                                    do3Var.U = false;
                                    do3Var.e = true;
                                    do3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == q28.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            fp3 fp3Var4 = this.G0;
                            HashMap hashMap = fp3Var4.F0;
                            SparseArray sparseArray = fp3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof np4) {
                                    ((np4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < fp3Var4.getChildCount(); i25++) {
                                if (fp3Var4.getChildAt(i25) instanceof np4) {
                                    ((np4) fp3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            fp3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                fp4 fp4Var = (fp4) arrayList4.get(i26);
                                hh7 hh7Var = (hh7) hashMap.get(fp4Var);
                                if (hh7Var != null) {
                                    long E0 = hh7.E0(hh7Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (hh7Var.i1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(fp4Var);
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
                                fp3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = fp3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == q28.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    xp3[] xp3VarArr7 = this.i0;
                                    if (i7 >= xp3VarArr7.length) {
                                        break;
                                    }
                                    gq3 gq3Var = xp3VarArr7[i7].d.T;
                                    if (gq3Var != null) {
                                        gq3Var.a.clear();
                                        gq3Var.b.clear();
                                        gq3Var.c.clear();
                                        gq3Var.d.clear();
                                        an.r(gq3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = z85.k1;
                            return;
                        }
                        if (i == q28.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            ww5 ww5Var = this.parentLayout;
                            if (ww5Var == null || ww5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == q28.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == q28.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                zd3 zd3Var = this.a4;
                                if (!booleanValue3) {
                                    if (zd3Var == null || zd3Var.getTag() == null) {
                                        return;
                                    }
                                    zd3 zd3Var2 = this.a4;
                                    zd3Var2.animate().setListener(null).cancel();
                                    zd3Var2.animate().setListener(new v5((Object) this, (Object) zd3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (zd3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    zd3 zd3Var3 = new zd3(context);
                                    LinearLayout j = dd9.j(context, 1);
                                    ti9 ti9Var = new ti9(context);
                                    ti9Var.f(R.raw.db_migration_placeholder, q28.f2, q28.f2, null);
                                    ti9Var.getAnimatedDrawable().G(1);
                                    ti9Var.d();
                                    j.addView(ti9Var, hyg.r(q28.f2, q28.f2, 1));
                                    TextView textView = new TextView(context);
                                    rw2.q(24.0f, 1, 2131747343, textView, null);
                                    int i30 = fqd.A6;
                                    hrd.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = dd9.l(j, textView, hyg.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(an.M(2.0f), 1.0f);
                                    rw2.q(14.0f, 1, 2131747342, l, null);
                                    hrd.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = dd9.l(j, l, hyg.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    rw2.q(14.0f, 1, 2131747341, l2, null);
                                    hrd.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, hyg.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    zd3Var3.addView(j, hyg.e(-1, -2, 16));
                                    hrd.h(fqd.X5, null, zd3Var3);
                                    zd3Var3.setOnTouchListener(new yd3());
                                    this.a4 = zd3Var3;
                                    zd3Var3.setAlpha(0.0f);
                                    ((rp3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == q28.j5) {
                            U2();
                            return;
                        }
                        if (i == q28.v5) {
                            J5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == q28.o5) {
                            J5(aee.h(i2).f(), true);
                            K5();
                            return;
                        }
                        if (i == q28.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().o3(this.b3);
                            return;
                        }
                        if (i == q28.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                xp3[] xp3VarArr8 = this.i0;
                                if (i8 >= xp3VarArr8.length) {
                                    return;
                                }
                                xp3 xp3Var5 = xp3VarArr8[i8];
                                if (xp3Var5 != null && (((i3 = xp3Var5.s) == 7 || i3 == 8) && (cp7Var = getMessagesController().Q[xp3Var5.s - 7]) != null && intValue5 == cp7Var.a)) {
                                    xp3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != q28.R1) {
                                if (i == q28.E5) {
                                    M5(this.Z);
                                    O5(0, true);
                                    return;
                                }
                                if (i == q28.c3) {
                                    K5();
                                    return;
                                }
                                if (i == q28.g3) {
                                    y5();
                                    return;
                                }
                                if (i == q28.p5) {
                                    y5();
                                    return;
                                }
                                if (i == q28.E3 || i == q28.G3) {
                                    y5();
                                    return;
                                } else if (i == q28.W3) {
                                    y5();
                                    return;
                                } else {
                                    if (i == q28.X3) {
                                        y5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                xp3[] xp3VarArr9 = this.i0;
                                if (i31 >= xp3VarArr9.length) {
                                    return;
                                }
                                xp3 xp3Var6 = xp3VarArr9[i31];
                                if (xp3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < xp3Var6.a.getChildCount()) {
                                            View childAt2 = xp3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof ul3) {
                                                ul3 ul3Var = (ul3) childAt2;
                                                if (longValue4 == ul3Var.getDialogId()) {
                                                    ul3Var.t();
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
                V4(z3);
                N5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                xp3[] xp3VarArr10 = this.i0;
                if (i33 >= xp3VarArr10.length) {
                    int i34 = wp7.A5;
                    O5(512, true);
                    return;
                }
                if (xp3VarArr10[i33].a() && an.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    ls7 ls7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = ls7Var.a;
                        if (longValue5 == j2 && longValue6 == ls7Var.b) {
                            ls7Var.a = 0L;
                            ls7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        ls7Var.a = longValue5;
                        ls7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof nz0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // zf4
    public final void e0(float f, int i) {
        t7 t7Var;
        if (i != 3 || (t7Var = this.p0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (pwa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = c57.e0(this.currentAccount).H;
            String x0 = PremiumPreviewFragment.x0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    gk4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        gk3 gk3Var = this.N3;
        if (gk3Var != null) {
            ((jw6) gk3Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        wp7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        xp3[] xp3VarArr = this.i0;
        if (xp3VarArr != null) {
            int paddingTop = xp3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                xp3[] xp3VarArr2 = this.i0;
                if (i >= xp3VarArr2.length) {
                    break;
                }
                xp3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        p51 p51Var = this.t3;
        if (p51Var != null) {
            p51Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            yo yoVar = this.J3;
            float f2 = (int) f;
            float f3 = yoVar.f;
            yoVar.h = f2;
            yoVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(lzg.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        py4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            wp7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (pwa.o() != 0) {
            gl6.e(32768);
        }
        w5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        w66 w66Var = this.P0;
        if (w66Var != null) {
            w66Var.v();
        }
    }

    public final void g3() {
        String M0 = oo6.M0(A3() > 0.5f ? 2131745268 : 2131745375, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            S4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().o0 = true;
        S4(arrayList, i, false, false, z ? hashSet : null);
        wp7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(q28.r, Boolean.TRUE);
        getMessagesController().H(this.b3);
        int i2 = this.b3;
        if (i2 == 0 || v3(this.currentAccount, this.i0[0].s, i2, false).size() != 0) {
            return;
        }
        this.i0[0].a.setEmptyView(null);
        this.i0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void g5(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.J2 = null;
            this.K2 = null;
            return;
        }
        this.J2 = str;
        this.K2 = null;
        this.I2 = null;
        if (this.G1 != null) {
            K2(charSequence);
        } else {
            this.e4 = charSequence;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rw5 getBackButtonState() {
        return (N3() || this.K3.f) ? rw5.a : rw5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? q28.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new bn3(this, (byte) 1));
        this.j4.setInterpolator(c93.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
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
        t7 t7Var = this.q0;
        if (t7Var != null) {
            arrayList.add(new jrd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.n8));
        }
        int i2 = this.b3;
        fp3 fp3Var = this.G0;
        if (i2 == 0) {
            if (fp3Var != null) {
                arrayList.add(new jrd(fp3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
            }
            arrayList.add(new jrd(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{fqd.q1}, (ird) null, !this.a0 ? fqd.u8 : fqd.Pl));
            arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.w8));
            arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x8));
        } else {
            if (fp3Var != null) {
                arrayList.add(new jrd(fp3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
            }
            arrayList.add(new jrd(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{fqd.q1}, (ird) null, !this.a0 ? fqd.J8 : fqd.Pl));
            arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.K8));
            arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.L8));
        }
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = fqd.s8;
        arrayList.add(new jrd(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new jrd(this.D0, 0, new Class[]{ro4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ird) null, fqd.E8));
                arrayList.add(new jrd(this.D0.getTabsContainer(), 262148, new Class[]{po4.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.C8));
                arrayList.add(new jrd(this.D0.getTabsContainer(), 262148, new Class[]{po4.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.D8));
                arrayList.add(new jrd(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.F8));
            } else {
                arrayList.add(new jrd(this.D0, 0, new Class[]{ro4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ird) null, fqd.pi));
                arrayList.add(new jrd(this.D0.getTabsContainer(), 262148, new Class[]{po4.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.oi));
                arrayList.add(new jrd(this.D0.getTabsContainer(), 262148, new Class[]{po4.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.ni));
            }
        }
        arrayList.addAll(o5h.a(new k30(this, (byte) 6), fqd.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                fp3 fp3Var2 = this.G0;
                if (fp3Var2 != null) {
                    view = fp3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new jrd(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.c6));
                        arrayList.add(new jrd(view2, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, fqd.b6));
                        int i5 = kh5.h;
                        arrayList.add(new jrd(view2, 4, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                xp3[] xp3VarArr = this.i0;
                if (xp3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < xp3VarArr.length ? xp3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.i0 != null) {
            int i6 = 0;
            while (true) {
                xp3[] xp3VarArr2 = this.i0;
                if (i6 >= xp3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    up3 up3Var = xp3VarArr2[i6].a;
                    int i7 = fqd.X5;
                    arrayList.add(new jrd(up3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i7));
                    i = i7;
                } else {
                    up3 up3Var2 = xp3VarArr2[i6].a;
                    int i8 = fqd.X5;
                    arrayList.add(new jrd(up3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i8));
                    i = i8;
                }
                boolean z = pwa.a;
                int i9 = fqd.k6;
                arrayList.add(new jrd(this.i0[i6].a, 0, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i9));
                arrayList.add(new jrd(this.i0[i6].a, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, i9));
                arrayList.add(new jrd(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new jrd((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new jrd(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.oj));
            i10++;
        }
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.c5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.e5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.i5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.k7));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.j5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.k5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.l5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.D5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.n5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.o5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.p5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.q5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.r5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.s5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.t5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.y5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.B5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.C5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.u5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.v5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.w5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.z5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.E5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.G5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.H5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.I5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.J5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.K5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.L5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.M5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.O5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.P5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.rj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.sj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.wj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.xj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.yj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.zj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Aj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Bj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Cj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Dj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ej));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Fj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Gj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ch));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Dh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Eh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Fh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Gh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Hh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ih));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Jh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Kh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Lh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Mh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Nh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Oh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Rh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Sh));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Th));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ph));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Qh));
        fq4 fq4Var = this.f0;
        if (fq4Var != null) {
            arrayList.addAll(fq4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        ex3 ex3Var = this.l0;
        if (ex3Var != null) {
            ex3Var.updateColors();
            this.l0.invalidate();
        }
        fp3 fp3Var3 = this.G0;
        if (fp3Var3 != null) {
            yda ydaVar = fp3Var3.f0;
            SparseArray sparseArray = fp3Var3.h;
            uca ucaVar = fp3Var3.e0;
            for (int i11 = 0; i11 < ucaVar.getChildCount(); i11++) {
                View childAt = ucaVar.getChildAt(i11);
                if ((childAt instanceof qb9) || (childAt instanceof ul3) || (childAt instanceof xq5)) {
                    arrayList.add(new jrd(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
                }
            }
            for (int i12 = 0; i12 < fp3Var3.getChildCount(); i12++) {
                if (fp3Var3.getChildAt(i12) instanceof np4) {
                    arrayList.addAll(((np4) fp3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof np4) {
                    arrayList.addAll(((np4) view3).getThemeDescriptions());
                }
            }
            np4 np4Var = fp3Var3.S0;
            if (np4Var != null) {
                arrayList.addAll(np4Var.getThemeDescriptions());
            }
            arrayList.add(new jrd(ydaVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
            arrayList.add(new jrd(ydaVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.s6));
            arrayList.addAll(o5h.a(new k30(fp3Var3, (byte) 17), fqd.s8));
        }
        xq3 xq3Var = this.R1;
        byte b = 18;
        if (xq3Var != null) {
            arrayList.addAll(o5h.a(new k30(new ag3((Object) xq3Var, (byte) 8), b), fqd.X5, fqd.A6, fqd.s6));
        }
        vbe vbeVar = this.S1;
        if (vbeVar != null) {
            arrayList.addAll(o5h.a(new k30(new ag3((Object) vbeVar, (byte) 9), b), fqd.X5, fqd.A6, fqd.s6, fqd.C6, fqd.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(o5h.a(new k30(new ag3((Object) o9Var, (byte) 10), b), fqd.X5, fqd.A6, fqd.s6, fqd.C6, fqd.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - lzg.a(((-this.R) - y3()) / an.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && xg2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || xg2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i4, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i3 = 0;
                while (i3 < this.W1.size()) {
                    if (((TLRPC.Dialog) this.W1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            P2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new ln3(this, i, j, chat2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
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
            if (i2 < 0 || i5 >= 0 || (arrayList = this.W1) == null) {
                c5(false, true);
                return;
            }
            arrayList.remove(i2);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void h5(float f) {
        if (pwa.o() <= 0) {
            boolean z = z31.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (pwa.o() > 1 && gl6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-an.M(40.0f));
                no3 no3Var = this.I0;
                if (no3Var != null) {
                    no3Var.setTranslationX(f2);
                }
                lp3 lp3Var = this.b0;
                if (lp3Var != null) {
                    lp3Var.setTranslationX(f2);
                }
                qo3 qo3Var = this.K3;
                if (qo3Var == null || qo3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -an.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            no3 no3Var2 = this.I0;
            if (no3Var2 != null) {
                no3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            lp3 lp3Var2 = this.b0;
            if (lp3Var2 != null) {
                lp3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            qo3 qo3Var2 = this.K3;
            if (qo3Var2 == null || qo3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.H) {
                this.K3.getFragmentView().setScaleX(f6);
                this.K3.getFragmentView().setScaleY(f6);
                this.K3.getFragmentView().setTranslationX(f5);
            }
            this.K3.getFragmentView().setPivotX(0.0f);
            this.K3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void i3() {
        if (this.d0 != null) {
            float f = (this.e0 != null ? 1.0f : 0.0f) * this.b.e;
            float V1 = an.V1(0.98f, 1.0f, f);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        pne pneVar = this.e0;
        bp0 bp0Var = this.s;
        if (pneVar != null) {
            float f2 = 1.0f - bp0Var.e;
            pneVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        fq4 fq4Var = this.f0;
        if (fq4Var != null) {
            float f3 = bp0Var.e;
            fq4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", aee.h(this.currentAccount).e());
        presentFragment(new qx1(bundle));
    }

    public final void i5(xp3 xp3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            xp3Var.a.setViewsOffset(f);
            xp3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= an.M(90.0f) || this.Y) {
                return;
            }
            no3 no3Var = this.I0;
            ValueAnimator valueAnimator = no3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                no3Var.i(no3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new jn3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        qo3 qo3Var;
        return (this.o2 || (qo3Var = this.K3) == null || qo3Var.getFragment() == null) ? fr2.h(getThemedColor(fqd.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = an.n;
        int M = an.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? an.M(50.0f) : 0);
        bq3 bq3Var = this.O1;
        int c = M2 + (bq3Var != null ? (int) bq3Var.c(an.M(7.0f)) : 0);
        fp3 fp3Var = this.G0;
        SparseArray sparseArray = fp3Var.h;
        fp3Var.Z0 = c;
        fp3Var.a1 = i;
        uca ucaVar = fp3Var.e0;
        if (z) {
            ucaVar.y1(0, c, 0, i);
        } else {
            ucaVar.setPadding(0, c, 0, i);
        }
        fp3Var.S0.j(fp3Var.Z0, fp3Var.a1, z);
        yda ydaVar = fp3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ydaVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = fp3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != fp3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = fp3Var.a1;
            ydaVar.requestLayout();
        }
        lea.Q(fp3Var.l0, fp3Var.o0, fp3Var.Z0, fp3Var.a1, z);
        lea.Q(fp3Var.q0, fp3Var.t0, fp3Var.Z0, fp3Var.a1, z);
        lea.Q(fp3Var.x0, fp3Var.A0, fp3Var.Z0, fp3Var.a1, z);
        kz8 kz8Var = fp3Var.v0;
        int i5 = fp3Var.Z0;
        int i6 = fp3Var.a1;
        kz8Var.setClipToPadding(false);
        qce qceVar = kz8Var.c;
        kz8Var.N = z;
        kz8Var.setPadding(0, i5, 0, i6);
        if (z) {
            qceVar.y1(0, i5, 0, i6);
        } else {
            qceVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qceVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        kz8Var.N = false;
        zca zcaVar = fp3Var.M0;
        if (zcaVar != null) {
            zcaVar.b(fp3Var.Z0, fp3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof np4) {
                ((np4) view).j(fp3Var.Z0, fp3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < fp3Var.getChildCount(); i8++) {
            if (fp3Var.getChildAt(i8) instanceof np4) {
                ((np4) fp3Var.getChildAt(i8)).j(fp3Var.Z0, fp3Var.a1, z);
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        c57 e0 = c57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new kk7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        xt xtVar = new xt(getParentActivity(), this.currentAccount, getResourceProvider(), new tj3(this, r1, (byte) 3), new ag3((Object) r1, (byte) 6));
        d01 j = g09.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = xtVar;
        j.V0 = (byte) 49;
        j.show();
        d01[] d01VarArr = {j};
        j.G(fqd.b5);
    }

    @Override // iw6
    public final eb5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = an.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        jad jadVar = new jad();
        jadVar.bot = wp7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        jadVar.enabled = true;
        jadVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jadVar, new aq0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k5(ul3 ul3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        yp3 yp3Var;
        char c;
        long j3;
        cp7 cp7Var;
        boolean[] zArr;
        ?? r5;
        yp3 yp3Var2;
        long j4;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        int i3;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        final long j5;
        int i5;
        boolean z5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        ArrayList arrayList2;
        yo3 yo3Var;
        c8 c8Var;
        boolean z6;
        final yp3 yp3Var3 = this;
        int i7 = q28.s;
        boolean Y = xg2.Y(ul3Var.k2);
        byte b3 = 0;
        if (!ul3Var.R()) {
            long dialogId = ul3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = ul3Var.getMessageId();
            if (!cm3.B(dialogId)) {
                if (cm3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (yp3Var3.d3 == 0 || ((b = qt2.b(yp3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat O0 = yp3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
                        if (messageId == 0 || O0 == null || O0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -O0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = yp3Var3.d3 == j && yp3Var3.getMessagesController().r4.X0.f && yp3Var3.getMessagesController().Q0 && yp3Var3.getMessagesController().L0 != null && yp3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(yp3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    yo3 yo3Var2 = new yo3(yp3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(yp3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    yo3Var2.addView(linearLayout3);
                    int size = yp3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    c8 c8Var2 = null;
                    while (i8 < size) {
                        final cp7 cp7Var2 = (cp7) yp3Var3.getMessagesController().L0.get(i8);
                        if (cp7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = cp7Var2.a(k5.a(yp3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = pp4.z0(yp3Var3, cp7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, yp3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = cp7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            yo3 yo3Var3 = yo3Var2;
                            Spannable O5 = hh7.O5(o24.m(str, paint.getFontMetricsInt(), false, null, 0), cp7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(cp7Var2.n ? 26 : 0);
                            i5 = size;
                            c8Var3.k(O5, 0, new hw4(yp3Var3.getParentActivity(), R.drawable.msg_folders, cp7Var2.m));
                            c8Var3.getTextView().setEmojiColor(yp3Var3.getThemedColor(fqd.xi));
                            c8Var3.setMinimumWidth(q28.p2);
                            z5 = Y;
                            i6 = i8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            yo3Var = yo3Var3;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: rn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    cp7 cp7Var3 = cp7Var2;
                                    LongSparseIntArray longSparseIntArray = cp7Var3.j;
                                    yp3 yp3Var4 = yp3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z8) {
                                        cp7Var3.h.remove(Long.valueOf(j7));
                                        cp7Var3.i.add(Long.valueOf(j7));
                                        yn4.H0(cp7Var3, cp7Var3.g, cp7Var3.b, cp7Var3.c, cp7Var3.n, cp7Var3.m, cp7Var3.h, cp7Var3.i, longSparseIntArray, false, false, true, true, false, yp3Var4, null);
                                        yp3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), cp7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                cp7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            cp7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            yn4.H0(cp7Var3, cp7Var3.g, cp7Var3.b, cp7Var3.c, cp7Var3.n, cp7Var3.m, cp7Var3.h, cp7Var3.i, longSparseIntArray, false, false, true, true, false, yp3Var4, null);
                                            cp7Var3 = cp7Var3;
                                        }
                                        yp3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), cp7Var3, null, null);
                                    }
                                    yp3Var4.H3(true);
                                    yp3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            yp3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            yo3Var2 = yo3Var;
                            Y = z5;
                            z7 = z6;
                            size = i5;
                            c8Var2 = c8Var;
                            i8 = i6 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i5 = size;
                        z5 = Y;
                        i6 = i8;
                        c8Var = c8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        yo3Var = yo3Var2;
                        z6 = z7;
                        dialogId = j5;
                        yp3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        yo3Var2 = yo3Var;
                        Y = z5;
                        z7 = z6;
                        size = i5;
                        c8Var2 = c8Var;
                        i8 = i6 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    c8 c8Var4 = c8Var2;
                    yo3 yo3Var4 = yo3Var2;
                    z2 = z7;
                    b2 = 2;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(fqd.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(oo6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(q28.p2);
                        c8Var5.setOnClickListener(new ok3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, b2));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, hyg.o(-1, 8));
                        linearLayout2.addView(yo3Var4);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    z2 = z7;
                    b2 = 2;
                    linearLayout = null;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? (byte) 3 : b2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    c8 c8Var6 = new c8(getParentActivity(), true, false);
                    c8Var6.k(oo6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(q28.p2);
                    c8Var6.setOnClickListener(new pk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new nq2(eVarArr, (byte) 27));
                }
                if (z) {
                    yp3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (ul3Var.getHasUnread()) {
                        c8Var7.k(oo6.M0(2131748320, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(oo6.M0(2131748319, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(q28.p2);
                    yp3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new xh(yp3Var, ul3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId);
                int i9 = yp3Var.i0[c].s;
                boolean z8 = (i9 == 7 || i9 == 8) && (!yp3Var.actionBar.D() || yp3Var.actionBar.E(null));
                if (z8) {
                    j3 = dialogId;
                    cp7Var = yp3Var.getMessagesController().Q[yp3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    cp7Var = null;
                }
                if (yp3Var.P3(dialog)) {
                    zArr = zArr2;
                    r5 = 0;
                } else {
                    ArrayList Y0 = yp3Var.getMessagesController().Y0(yp3Var.b3);
                    int size2 = Y0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            zArr = zArr2;
                            if (!yp3Var.P3(dialog2)) {
                                z4 = z8;
                                if (!yp3Var.getMessagesController().K2(dialog2.id, false)) {
                                    break;
                                }
                                i10++;
                                Y0 = arrayList5;
                                zArr2 = zArr;
                                z8 = z4;
                            } else if (cm3.B(dialog2.id)) {
                                i12++;
                            } else {
                                i11++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z4 = z8;
                        i10++;
                        Y0 = arrayList5;
                        zArr2 = zArr;
                        z8 = z4;
                    }
                    if (dialog == null || yp3Var.P3(dialog)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = cm3.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (cp7Var == null || !cp7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z4 || cp7Var == null) ? (yp3Var.b3 == 0 && cp7Var == null) ? yp3Var.getUserConfig().p() ? yp3Var.getMessagesController().r4.o1.f() : yp3Var.getMessagesController().r4.n1.f() : yp3Var.getUserConfig().p() ? yp3Var.getMessagesController().j3 : yp3Var.getMessagesController().i3 : 100 - cp7Var.h.size();
                    boolean z9 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(yp3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (yp3Var.P3(dialog)) {
                        c8Var8.k(oo6.M0(2131743293, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(oo6.M0(2131746809, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(q28.p2);
                    long j7 = j3;
                    tq0 tq0Var = new tq0(yp3Var, cp7Var, dialog, j7, (byte) 2);
                    yp3Var2 = yp3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(tq0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var8);
                } else {
                    yp3Var2 = yp3Var;
                    j4 = j3;
                }
                if (cm3.D(j4) && nee.D(yp3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z3 = true;
                    i = 0;
                } else {
                    c8 c8Var9 = new c8(yp3Var2.getParentActivity(), false, false);
                    if (yp3Var2.getMessagesController().t2(j4, 0L, null)) {
                        c8Var9.k(oo6.M0(2131743298, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(oo6.M0(2131747948, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(q28.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new a10(yp3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var9);
                }
                if (z) {
                    if (yp3Var2.s2 != null) {
                        yp3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    yp3Var2.U4();
                    yp3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    yp3 yp3Var4 = new yp3(bundle2);
                    Point point = an.q;
                    if (point.x > point.y) {
                        eVarArr[0] = yp3Var4;
                        yp3Var2.presentFragmentAsPreview(yp3Var4);
                        return false;
                    }
                    eVarArr[0] = yp3Var4;
                    yp3Var2.presentFragmentAsPreviewWithMenu(yp3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                c8 c8Var10 = new c8(yp3Var2.getParentActivity(), i, z3);
                c8Var10.setIconColor(yp3Var2.getThemedColor(fqd.j7));
                int i14 = fqd.k7;
                c8Var10.setTextColor(yp3Var2.getThemedColor(i14));
                c8Var10.i(0.12f, i14);
                c8Var10.k(oo6.M0(2131751521, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(q28.p2);
                c8Var10.setOnClickListener(new pk3(yp3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var10);
                if (!yp3Var2.getMessagesController().C(bundle, yp3Var2, null, null)) {
                    return false;
                }
                if (yp3Var2.s2 != null) {
                    yp3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                yp3Var2.U4();
                yp3Var2.parentLayout.setHighlightActionButtons(true);
                qx1 qx1Var = new qx1(bundle);
                Point point2 = an.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = qx1Var;
                    yp3Var2.presentFragmentAsPreview(qx1Var);
                    return true;
                }
                eVarArr[0] = qx1Var;
                yp3Var2.presentFragmentAsPreviewWithMenu(qx1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                qx1Var.sa = true;
                try {
                    qx1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (ul3Var.getCurrentDialogFolderId() == 1) {
            J4(ul3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            w2f.a(getParentActivity(), new ho7(this, tL_attachMenuBot, launchActivity, (byte) 15), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void l5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        t7 t7Var = this.q0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.q0, (Property<t7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new wo3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!an.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            fp3 fp3Var = this.G0;
            if (fp3Var != null) {
                fp3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        nz0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().V0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences g1 = wp7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        an.i3(new ym3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.t(true);
        this.v3 = false;
        A5(true, true);
    }

    public final /* synthetic */ void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        cn3 cn3Var;
        tj3 tj3Var;
        c8 c8Var;
        bqd bqdVar;
        int intValue;
        Integer num;
        int i3;
        w66 K = w66.K(this, this.o0);
        int i4 = fqd.u8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (xg2.N(this.e3)) {
                K.b(R.drawable.msg_customize, oo6.M0(2131751836, null), new ym3(this, b2), false);
                K.k();
            }
            K.h(new ym3(this, (byte) 11), oo6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new ym3(this, (byte) 12), oo6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-an.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, oo6.M0(2131754096, null), new ym3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, oo6.M0(2131748918, null), new ym3(this, (byte) 14), false);
            K.c0();
            K.a0(-an.M(64.0f));
            return;
        }
        bqd bqdVar2 = this.resourceProvider;
        if (bqdVar2 != null ? bqdVar2.a() : fqd.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743749;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743748;
        }
        K.b(i, oo6.M0(i2, null), new ym3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, oo6.M0(2131751703, null), new ym3(this, b4), false);
        K.b(R.drawable.msg_calls, oo6.M0(2131752539, null), new ym3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, oo6.M0(2131747907, null), new ym3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, oo6.M0(2131745463, null), new ym3(this, (byte) 19), false);
        a aVar = a.a;
        byte b5 = 2;
        if (getMessagesController().r4.C0.f) {
            K.b(R.drawable.ic_gram, oo6.M0(2131742638, null), new ym3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = c57.e0(aee.w0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i5);
                    i5++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        cn3 cn3Var2 = new cn3(this, tL_attachMenuBot2, launchActivity2, b3);
                        tj3 tj3Var2 = new tj3(this, tL_attachMenuBot2, b5);
                        bqd bqdVar3 = K.d;
                        b = b4;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = fqd.z8;
                            f = f2;
                            int i7 = fqd.y8;
                            c8 c8Var2 = new c8(0, K.d, K.e, false, false);
                            c8Var2.setPadding(an.M(18.0f), b3, an.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = ymd.b(str);
                            }
                            Pattern pattern = c57.X1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i8);
                                int i9 = i8 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i8 = i9;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                czb f3 = aw3.f(tL_attachMenuBotIcon.icon, fqd.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : fqd.u0(i6, bqdVar3), PorterDuff.Mode.SRC_IN);
                                }
                                mz5 b6 = mz5.b(tL_attachMenuBotIcon.icon);
                                cn3Var = cn3Var2;
                                c8Var = c8Var2;
                                bqdVar = bqdVar3;
                                tj3Var = tj3Var2;
                                c8Var.l(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                vg0 vg0Var = c8Var.h;
                                if (vg0Var != null) {
                                    vg0Var.setLayoutParams(hyg.e(24, 24, (oo6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                cn3Var = cn3Var2;
                                tj3Var = tj3Var2;
                                c8Var = c8Var2;
                                bqdVar = bqdVar3;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i7, i6);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : fqd.u0(i6, bqdVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i7);
                                }
                                c8Var.setOnClickListener(new h46(K, cn3Var, (byte) 1));
                                c8Var.setOnLongClickListener(new u0(K, tj3Var, (byte) 4));
                                i3 = K.j0;
                                if (i3 <= 0) {
                                    c8Var.setMinimumWidth(an.M(i3));
                                    K.r(c8Var, hyg.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, hyg.o(-1, -2));
                                }
                                b4 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = fqd.u0(i7, bqdVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : fqd.u0(i6, bqdVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : fqd.u0(i6, bqdVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new h46(K, cn3Var, (byte) 1));
                            c8Var.setOnLongClickListener(new u0(K, tj3Var, (byte) 4));
                            i3 = K.j0;
                            if (i3 <= 0) {
                            }
                            b4 = b;
                            f2 = f;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            b5 = 2;
                            b3 = 0;
                        }
                    } else {
                        arrayList2 = arrayList3;
                        launchActivity = launchActivity2;
                        b = b4;
                    }
                    f = f2;
                    b4 = b;
                    f2 = f;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    b5 = 2;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, oo6.M0(2131745051, null), new ym3(this, (byte) 10), false);
        }
        c8 c8Var3 = this.s0;
        if (c8Var3 != null) {
            hrd.X(c8Var3.b, fqd.Ji, getResourceProvider());
            this.s0.setOnClickListener(new pk3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !pwa.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-an.M(f4));
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        s6 v = this.actionBar.v(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new yf0(true));
            hrd.s(this.l1, fqd.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = fqd.t8;
            hrd.R(imageView2, fqd.d0(getThemedColor(i), 1, -1), null, hrd.M(i), getResourceProvider());
            this.l1.setOnClickListener(new dn3(this, b));
            v.addView(this.l1, hyg.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(an.o());
        this.m1.setTextColor(getThemedColor(fqd.s8));
        v.addView(this.m1, hyg.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new p72((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, an.M(48.0f));
        this.q1 = v.f(q28.o1, R.drawable.msg_mute, an.M(48.0f));
        this.r1 = v.f(q28.r1, R.drawable.msg_archive, an.M(48.0f));
        this.o1 = v.g(q28.m1, R.drawable.msg_delete, an.M(48.0f), oo6.M0(2131751521, null));
        t7 g = v.g(0, R.drawable.ic_ab_other, an.M(48.0f), oo6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), hyg.o(5, -1));
        this.v1 = g.e(q28.p1, R.drawable.msg_archive, oo6.M0(2131754125, null));
        this.s1 = g.e(q28.s1, R.drawable.msg_pin, oo6.M0(2131751376, null));
        this.t1 = g.e(q28.t1, R.drawable.msg_addfolder, oo6.M0(2131750735, null));
        this.u1 = g.e(q28.u1, R.drawable.msg_removefolder, oo6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, oo6.M0(2131748320, null));
        this.w1 = g.e(q28.n1, R.drawable.msg_clear, oo6.M0(2131752012, null));
        this.y1 = g.e(q28.q1, R.drawable.msg_block, oo6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new in3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        an.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = oo6.M0(2131748961, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(oo6.M0(2131748962, null));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(oo6.M0(2131749192, null), new en3(this, (byte) 5));
                    showDialog(dfVar, new an3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            w66 w66Var = this.P0;
            if (w66Var == null) {
                mp3 mp3Var = this.D0;
                if (mp3Var == null || !mp3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            mp3 mp3Var2 = this.D0;
                            if (mp3Var2 != null && mp3Var2.getVisibility() == 0 && !this.m3) {
                                mp3 mp3Var3 = this.D0;
                                if (!mp3Var3.T && !this.r3) {
                                    ArrayList arrayList = mp3Var3.h;
                                    if (!arrayList.isEmpty() && mp3Var3.P != ((no4) arrayList.get(0)).a) {
                                        if (z) {
                                            mp3 mp3Var4 = this.D0;
                                            ArrayList arrayList2 = mp3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                mp3Var4.i((no4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            go3 go3Var = this.G1;
                            if (go3Var == null || !go3Var.Z0()) {
                                no3 no3Var = this.I0;
                                if (no3Var.S != 0 || no3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                no3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        fp3 fp3Var = this.G0;
                        if (fp3Var != null && fp3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    mp3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                w66Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            fp3 fp3Var2 = this.G0;
            if (fp3Var2 != null) {
                fp3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        mp3 mp3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                fp3 fp3Var = this.G0;
                if (fp3Var != null) {
                    fp3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (mp3Var = this.D0) != null && mp3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = wp7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                wp7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (a03.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        an.i3(new jn3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w66 w66Var = this.P0;
        if (w66Var != null) {
            w66Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        df dfVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (dfVar = this.Y1) != null && dialog == dfVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = wp7.h1().getBoolean("askAboutContacts", true);
            pwa.t();
        }
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new e4f(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.c(q28.r4);
            if (!this.q2) {
                this.O3.c(q28.R4);
                this.O3.c(q28.J4);
                this.O3.b(q28.S2);
                this.O3.b(q28.f2);
            }
            e4f e4fVar = this.O3;
            e4fVar.b(q28.r);
            e4fVar.b(q28.P2);
            e4fVar.b(q28.Q2);
            e4fVar.b(q28.R2);
            e4fVar.b(2);
            e4fVar.b(q28.a0);
            e4fVar.b(q28.N);
            e4fVar.b(q28.J2);
            e4fVar.b(q28.j0);
            e4fVar.b(q28.h0);
            e4fVar.b(q28.I);
            e4fVar.b(q28.J);
            e4fVar.b(q28.L);
            e4fVar.b(q28.R0);
            e4fVar.b(q28.u0);
            e4fVar.b(q28.z5);
            e4fVar.b(q28.U0);
            e4fVar.b(q28.V1);
            e4fVar.b(q28.k5);
            e4fVar.b(q28.L2);
            e4fVar.b(q28.f0);
            e4fVar.b(q28.u1);
            e4fVar.b(q28.h5);
            e4fVar.b(q28.i5);
            e4fVar.b(q28.M);
            e4fVar.b(q28.v5);
            e4fVar.b(q28.o5);
            this.O3.c(q28.p0);
        }
        e4f e4fVar2 = this.O3;
        e4fVar2.b(q28.v);
        e4fVar2.b(q28.b5);
        e4fVar2.b(q28.j5);
        e4fVar2.b(q28.V);
        e4fVar2.b(q28.U4);
        e4fVar2.b(q28.C5);
        e4fVar2.b(q28.E5);
        e4fVar2.b(q28.c3);
        e4fVar2.b(q28.g3);
        e4fVar2.b(q28.p5);
        e4fVar2.b(q28.E3);
        e4fVar2.b(q28.G3);
        e4fVar2.b(q28.b6);
        e4fVar2.b(q28.c6);
        e4fVar2.b(q28.W3);
        e4fVar2.b(q28.X3);
        if (this.W0 == 0) {
            this.O3.b(q28.I5);
            this.O3.b(q28.R1);
        }
        F4(getAccountInstance());
        nob S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new ahd(), new rnb(S1, (byte) 4));
            }
        }
        getMessagesController().o3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            zd3 zd3Var = this.a4;
            if (zd3Var.getParent() != null) {
                ((ViewGroup) zd3Var.getParent()).removeView(zd3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            nob S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            jaa J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().j3(0, this.d3, true);
        }
        hm0 a = hm0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = z31.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new sqc((byte) 15), new sg(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? an.M(72.0f) : 0;
        this.s4 = this.a0 ? an.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        an.r(this.W3);
        an.r(this.T3);
        this.S3.A();
        super.onFragmentDestroy();
        e4f e4fVar = this.O3;
        if (e4fVar != null) {
            e4fVar.a();
            this.O3 = null;
        }
        go3 go3Var = this.G1;
        if (go3Var != null) {
            go3Var.m1();
        }
        kwa kwaVar = this.L2;
        if (kwaVar != null) {
            kwaVar.j();
        }
        tj3 tj3Var = this.M2;
        if (tj3Var != null) {
            an.r(tj3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = z85.k1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            go3 go3Var = this.G1;
            int i = 0;
            if (go3Var == null || !go3Var.Z0()) {
                while (true) {
                    xp3[] xp3VarArr = this.i0;
                    if (i >= xp3VarArr.length) {
                        break;
                    }
                    xp3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    p51 p51Var = this.t3;
                    if (p51Var != null) {
                        p51Var.l();
                    }
                }
                fp3 fp3Var = this.G0;
                if (fp3Var != null) {
                    fp3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                xp3[] xp3VarArr2 = this.i0;
                if (i >= xp3VarArr2.length) {
                    break;
                }
                xp3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                p51 p51Var2 = this.t3;
                if (p51Var2 != null) {
                    p51Var2.l();
                }
            }
            fp3 fp3Var2 = this.G0;
            if (fp3Var2 != null) {
                fp3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        an.r(this.T3);
        this.S3.A();
        p51 p51Var = this.W;
        if (p51Var != null) {
            p51Var.b();
            this.W = null;
        }
        qo3 qo3Var = this.K3;
        if (qo3Var != null) {
            qo3Var.r = true;
            xo3 xo3Var = qo3Var.a;
            if (xo3Var != null) {
                xo3Var.onPause();
            }
        }
        w66 w66Var = this.P0;
        if (w66Var != null) {
            w66Var.v();
        }
        go3 go3Var = this.G1;
        if (go3Var != null) {
            go3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            xp3[] xp3VarArr = this.i0;
            if (i >= xp3VarArr.length) {
                return;
            }
            xp3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        td0 td0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (td0Var = FilesMigrationService.e) == null) {
                    return;
                }
                td0Var.z0();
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
                            o48.n(this.currentAccount).Y();
                            break;
                        } else {
                            z38.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            lz5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            an.h3(new jn3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = wp7.h1().edit();
                            this.Z1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.E0) {
            this.E0 = false;
            m5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        yp3 yp3Var;
        xp3 xp3Var;
        do3 do3Var;
        eea eeaVar;
        wb wbVar;
        super.onResume();
        E4();
        no3 no3Var = this.I0;
        if (no3Var != null) {
            ArrayList arrayList = no3Var.y;
            nob nobVar = no3Var.s;
            nobVar.k(nobVar.g);
            nobVar.k(nobVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = nobVar.x(((tm3) arrayList.get(i)).c);
                if (x != null) {
                    nobVar.Z(x);
                }
            }
        }
        qo3 qo3Var = this.K3;
        if (qo3Var != null) {
            qo3Var.r = false;
            xo3 xo3Var = qo3Var.a;
            if (xo3Var != null) {
                xo3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                xp3[] xp3VarArr = this.i0;
                if (i2 >= xp3VarArr.length) {
                    break;
                }
                xp3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().o5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    xp3[] xp3VarArr2 = this.i0;
                    if (i3 >= xp3VarArr2.length) {
                        break;
                    }
                    xp3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        go3 go3Var = this.G1;
        if (go3Var != null) {
            go3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        fp3 fp3Var = this.G0;
        if (fp3Var != null && (eeaVar = fp3Var.h0) != null) {
            eeaVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || z31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                yp3Var = this;
                lz2 lz2Var = new lz2(yp3Var, z4, z2, z3, parentActivity);
                if (yp3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                an.i3(lz2Var, j);
            } else {
                yp3Var = this;
            }
        } else {
            yp3Var = this;
            if (!yp3Var.q2 && yp3Var.b3 == 0 && yp3Var.d3 == 0 && mah.b() && !mah.a()) {
                if (yp3Var.getParentActivity() == null) {
                    return;
                }
                if (!wp7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yp3Var.getParentActivity());
                    int i5 = fqd.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, yp3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, yp3Var.getResourceProvider());
                    String M0 = oo6.M0(2131746863, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    alertDialog$Builder.j(oo6.M0(2131746865, null), new en3(yp3Var, b));
                    alertDialog$Builder.g(oo6.M0(2131751695, null), new df3((byte) 22));
                    yp3Var.showDialog(dfVar);
                }
            } else if (yp3Var.b3 == 0 && yp3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (yp3Var.getParentActivity() == null) {
                    return;
                }
                if (!wp7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yp3Var.getParentActivity());
                    int i6 = fqd.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, yp3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, yp3Var.getResourceProvider());
                    String M02 = oo6.M0(2131746879, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.X = M02;
                    alertDialog$Builder2.j(oo6.M0(2131746865, null), new en3(yp3Var, (byte) 9));
                    alertDialog$Builder2.g(oo6.M0(2131751695, null), new df3((byte) 23));
                    yp3Var.showDialog(dfVar2);
                }
            }
        }
        yp3Var.m5();
        if (yp3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                xp3[] xp3VarArr3 = yp3Var.i0;
                if (i7 >= xp3VarArr3.length) {
                    break;
                }
                xp3 xp3Var2 = xp3VarArr3[i7];
                if (xp3Var2.s == 0 && xp3Var2.w == 2 && xp3Var2.c.K0() == 0 && yp3Var.F3()) {
                    yp3Var.i0[i7].c.g1(1, (int) yp3Var.R);
                }
                xp3[] xp3VarArr4 = yp3Var.i0;
                if (i7 == 0) {
                    xp3VarArr4[i7].d.getClass();
                } else {
                    xp3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        yp3Var.o5();
        yp3Var.setBulletinDelegate(new i00(yp3Var, (byte) 10));
        if (yp3Var.v3) {
            an.a3(yp3Var.getParentActivity(), yp3Var.classGuid);
        }
        yp3Var.O5(0, false);
        yp3Var.E5(false, true);
        yp3Var.M5(false);
        yp3Var.U2();
        yp3Var.e3();
        if (yp3Var.D0 == null || (xp3Var = yp3Var.i0[0]) == null || (do3Var = xp3Var.d) == null) {
            return;
        }
        int i8 = do3Var.h;
        if (i8 == 7 || i8 == 8) {
            cp7 cp7Var = yp3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (cp7Var != null) {
                yp3Var.D0.k(cp7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (pwa.o() <= 0) {
            boolean z2 = z31.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(fqd.X5));
            O2();
            z5();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        yp3 yp3Var;
        qo3 qo3Var = this.K3;
        if (qo3Var == null || !qo3Var.c()) {
            if (z && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (yp3Var = this.c3) != null) {
            yp3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        qo3 qo3Var = this.K3;
        if (qo3Var == null || !qo3Var.c()) {
            wb wbVar = this.O0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.O0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        }
        e3();
    }

    public final void p3() {
        fp3 fp3Var = this.G0;
        if ((fp3Var != null && fp3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        fp3 fp3Var2 = new fp3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new gk3(this, b2));
        this.G0 = fp3Var2;
        this.glassEngine.c(fp3Var2);
        ((rp3) this.fragmentView).addView(this.G0, this.F0);
        fp3 fp3Var3 = this.G0;
        fp3Var3.h0.Y = new hp3(this);
        fp3Var3.o0.setOnItemClickListener(new en3(this, b3));
        this.G0.t0.setOnItemClickListener(new en3(this, b));
        this.G0.A0.setOnItemClickListener(new fn3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new en3(this, b2));
        this.G0.e0.setOnItemClickListener(new en3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new ao3(this));
        this.G0.setFilteredSearchViewDelegate(new en3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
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
    public final void p5(long j, View view) {
        ArrayList v3;
        int i;
        TLRPC.EncryptedChat c1;
        ValueAnimator valueAnimator;
        int i2;
        xp3[] xp3VarArr;
        float max;
        mp3 mp3Var;
        yf0 yf0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof ve7)) {
                    this.actionBar.setBackButtonDrawable(new yf0(false));
                }
            } else {
                o3(null);
            }
            an.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(fqd.X5));
            this.actionBar.W(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                cp7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && z3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (cm3.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            xp3[] xp3VarArr2 = this.i0;
                            if (i5 >= xp3VarArr2.length) {
                                break;
                            }
                            xp3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = wp7.A5;
                    O5(131072, true);
                }
                if (!this.v3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.n1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2);
                        an.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
                i2 = 0;
                while (true) {
                    xp3VarArr = this.i0;
                    if (i2 < xp3VarArr.length) {
                        break;
                    }
                    xp3 xp3Var = xp3VarArr[i2];
                    if (xp3Var != null) {
                        xp3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, an.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new mn3(this, max, (byte) 0));
                this.A3.addListener(new zo3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(c93.f);
                this.A3.setDuration(200L);
                this.A3.start();
                mp3Var = this.D0;
                if (mp3Var != null) {
                    mp3Var.c(fqd.pi, fqd.oi, fqd.ni, fqd.qi, fqd.q8);
                }
                yf0Var = this.j1;
                if (yf0Var != null) {
                    yf0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!P3(dialog2)) {
                        if (!getMessagesController().K2(dialog2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.v3) {
            }
            valueAnimator = this.A3;
            if (valueAnimator != null) {
            }
            this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
            i2 = 0;
            while (true) {
                xp3VarArr = this.i0;
                if (i2 < xp3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, an.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new mn3(this, max, (byte) 0));
            this.A3.addListener(new zo3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(c93.f);
            this.A3.setDuration(200L);
            this.A3.start();
            mp3Var = this.D0;
            if (mp3Var != null) {
            }
            yf0Var = this.j1;
            if (yf0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        x5(false);
        this.m1.a(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
        } else {
            this.j4 = null;
            this.i4 = false;
            d5(false);
            h5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                xp3[] xp3VarArr = this.i0;
                if (i >= xp3VarArr.length) {
                    break;
                }
                xp3VarArr[i].d.getClass();
                i++;
            }
        }
        ls5 ls5Var = this.t0;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        ls5 ls5Var2 = this.u0;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
        p51.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new ap3(this, parentActivity);
            FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            rp3 rp3Var = (rp3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            rp3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        an.F3(i, view, null);
        oz0.H.a();
        String r = j >= 0 ? nee.r(wp7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().T3() ? w51.b0(this).Q(R.raw.star_premium_2, 36, an.X2(oo6.a0(null, null, 2131743209, r))) : w51.b0(this).K(R.raw.star_premium_2, an.X2(oo6.a0(null, null, 2131743209, r)), oo6.M0(2131743208, null), new jn3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final h2e h2eVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (cm3.D(j)) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = b2;
                    chat = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!xg2.N(O0) || !xg2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = O0;
                    user = null;
                }
                df dfVar = new df(3, null, getParentActivity());
                i2d i2dVar = new i2d();
                i2dVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(i2dVar, new vn3(this, dfVar, user, chat, j, i2dVar));
                try {
                    dfVar.r(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.k2 == null || this.l2 == null) && this.m2 == null)) {
                if (i != 15) {
                    if (this.H2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ls7.a(j, j2));
                    if (this.H2.s(this, arrayList, null, false, this.O2, this.P2, this.Q2, h2eVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable yi2Var = new yi2((Object) this, j, (Object) new e60((Object) this, j, j2, (Object) h2eVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    u5(getMessagesController().O0(Long.valueOf(-j)), yi2Var, null);
                    return;
                }
                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = oo6.a0(null, null, 2131754027, nee.k(b22, true), nee.k(b23, true));
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = a0;
                dfVar2.X = TextUtils.concat(an.X2(oo6.a0(null, null, 2131754028, nee.k(b22, true), nee.k(b23, true))));
                alertDialog$Builder.j(oo6.a0("Send", null, 2131745196, new Object[0]), new nq2(yi2Var, (byte) 24));
                alertDialog$Builder.g(oo6.a0("Cancel", null, 2131752532, new Object[0]), new pfa((byte) 8));
                showDialog(dfVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (cm3.B(j)) {
                    TLRPC.User b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = oo6.M0(2131745152, null);
                    b0 = oo6.b0(this.k2, nee.r(b24));
                    M02 = oo6.M0(2131745196, null);
                } else if (!cm3.D(j)) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = oo6.M0(2131754359, null);
                        b0 = oo6.b0(this.m2, str);
                        M02 = oo6.M0(2131754479, null);
                    } else {
                        M0 = oo6.M0(2131745152, null);
                        b0 = oo6.b0(this.l2, str);
                        M02 = oo6.M0(2131745196, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = oo6.M0(2131745152, null);
                    b0 = oo6.b0(this.l2, oo6.M0(2131745463, null));
                    M02 = oo6.M0(2131745196, null);
                } else {
                    TLRPC.User b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = oo6.M0(2131745152, null);
                    b0 = oo6.b0(this.k2, nee.r(b25));
                    M02 = oo6.M0(2131745196, null);
                }
                df dfVar3 = alertDialog$Builder2.a;
                dfVar3.V = M0;
                dfVar3.X = an.X2(b0);
                alertDialog$Builder2.j(M02, new ve() { // from class: wn3
                    @Override // ve
                    public final void o(df dfVar4, int i2) {
                        yp3.this.r3(j, j2, false, h2eVar);
                    }
                });
                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                if (showDialog(dfVar3) == null) {
                    dfVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        wp7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            xp3[] xp3VarArr = this.i0;
            if (i >= xp3VarArr.length) {
                return;
            }
            if (z) {
                xp3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        ww5 ww5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, A3());
        float f = 1.0f;
        float f2 = 1.0f - this.C1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (ww5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) ww5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        wp7.w1(this.currentAccount).C4(0L, "PREMIUM_GRACE");
        y5();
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
    public final void s5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        fp3 fp3Var;
        boolean z6;
        pne pneVar;
        TLRPC.Chat chat;
        qo3 qo3Var;
        fp3 fp3Var2;
        fp3 fp3Var3;
        float f;
        no3 no3Var;
        fp3 fp3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            I5(false);
        }
        int i = this.W0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.B1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B1 = null;
        }
        this.v3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.y3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.q2 || (size <= 10 && !this.O)) {
                    z5 = true;
                    fp3Var = this.G0;
                    if (fp3Var != null) {
                        fp3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    pneVar = this.e0;
                    if (pneVar != null && fp3Var != null && !z5 && this.d3 == 0) {
                        pne k = fp3Var.k(-2, false);
                        this.e0 = k;
                        this.d0.addView(k, 0, hyg.e(-1, -1, q28.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        an.F2(pneVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((rp3) this.fragmentView).getKeyboardHeight());
                        fp3 fp3Var5 = this.G0;
                        fp3Var5.G0.clear();
                        fp3Var5.L();
                    }
                    chat = this.e3;
                    if (chat == null) {
                        dq4 dq4Var = new dq4(R.drawable.search_users_filled, 4, cm3.t(chat));
                        dq4Var.f = this.e3;
                        I2(dq4Var);
                    } else if (this.b3 != 0 && ((qo3Var = this.K3) == null || !qo3Var.c())) {
                        I2(new dq4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            fp3Var = this.G0;
            if (fp3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            pneVar = this.e0;
            if (pneVar != null) {
            }
            if (this.d0 != null) {
                an.F2(pneVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            chat = this.e3;
            if (chat == null) {
            }
        } else {
            A5(false, z7);
        }
        if (z7 && (fp3Var4 = this.G0) != null && fp3Var4.h0.M()) {
            an.l3(getParentActivity(), this.classGuid);
        } else {
            an.a3(getParentActivity(), this.classGuid);
        }
        if (!z && (no3Var = this.I0) != null && this.K0) {
            no3Var.setVisibility(0);
        }
        Object[] objArr = pwa.o() == 0 || !gl6.e(32768);
        if (z7) {
            if (z) {
                fp3 fp3Var6 = this.G0;
                if (fp3Var6 != null) {
                    fp3Var6.setVisibility(0);
                    fp3 fp3Var7 = this.G0;
                    fp3Var7.setPosition(0);
                    if (fp3Var7.h0.b() > 0) {
                        fp3Var7.i0.g1(0, 0);
                    }
                    vh6 vh6Var = fp3Var7.n0;
                    if (vh6Var != null) {
                        vh6Var.g1(0, 0);
                    }
                    vh6 vh6Var2 = fp3Var7.s0;
                    if (vh6Var2 != null) {
                        vh6Var2.g1(0, 0);
                    }
                    vh6 vh6Var3 = fp3Var7.z0;
                    if (vh6Var3 != null) {
                        vh6Var3.g1(0, 0);
                    }
                    fp3Var7.h.clear();
                }
                B5(true, null, null, false, false);
                pne pneVar2 = this.e0;
                if (pneVar2 != null) {
                    pneVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            fp3 fp3Var8 = this.G0;
            if (fp3Var8 != null) {
                hrd.h(fqd.X5, getResourceProvider(), fp3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            xp3 xp3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(xp3Var, (Property<xp3, Float>) property, z ? 0.0f : 1.0f));
            xp3[] xp3VarArr = this.i0;
            if (objArr == true) {
                xp3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(xp3VarArr[0], (Property<xp3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<xp3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            qo3 qo3Var2 = this.K3;
            if (qo3Var2 != null) {
                qo3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<qo3, Float>) property, z ? 0.0f : 1.0f));
            }
            fp3 fp3Var9 = this.G0;
            if (fp3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(fp3Var9, (Property<fp3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = an.M(81.0f) + this.R + an.M(48.0f);
                    fp3 fp3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(fp3Var10, this.M3, f, M));
                }
                fp3 fp3Var11 = this.G0;
                if (objArr == true) {
                    fp3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(fp3Var11, (Property<fp3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<fp3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                E5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new bn3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(c93.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new wo3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            xp3[] xp3VarArr2 = this.i0;
            if (z) {
                xp3VarArr2[0].a.i1();
            } else {
                up3 up3Var = xp3VarArr2[0].a;
                if (up3Var.k1) {
                    up3Var.k1 = false;
                    up3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            xp3[] xp3VarArr3 = this.i0;
            if (objArr == true) {
                xp3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                xp3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            fp3 fp3Var12 = this.G0;
            if (fp3Var12 != null) {
                fp3Var12.setAlpha(z ? 1.0f : 0.0f);
                fp3 fp3Var13 = this.G0;
                if (objArr == true) {
                    fp3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    fp3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            lp3 lp3Var = this.b0;
            if (lp3Var != null) {
                lp3Var.setTranslationY(B3() + (z ? -an.M(36.0f) : 0));
            }
            if (this.I0 != null) {
                if (!this.K0 || isInPreviewMode() || z) {
                    this.I0.setVisibility(8);
                } else {
                    this.I0.setVisibility(0);
                }
            }
            f5(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (fp3Var3 = this.G0) != null) {
            fp3Var3.setPosition(fp3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (fp3Var2 = this.G0) != null) {
            fp3Var2.setPosition((fp3Var2.w0 ? 1 : 0) + 5);
            I5(true);
        }
        i3();
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        no3 no3Var = this.I0;
        if (no3Var != null) {
            if (!this.K0 || z) {
                no3Var.setVisibility(8);
            } else {
                no3Var.setVisibility(0);
            }
        }
        D5(true);
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        so3 so3Var;
        nn nnVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (so3Var = this.Q0) != null && (so3Var.getContentView() instanceof pia)) {
            j4b titleTextView = this.actionBar.getTitleTextView();
            pia piaVar = (pia) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                nnVar = this.I3;
            }
            nnVar = null;
            piaVar.x(nnVar, titleTextView);
        }
        no3 no3Var = this.I0;
        if (no3Var != null) {
            ip ipVar = no3Var.a0;
            no3Var.b0.b(i == 2131751728 ? an.J2(oo6.M0(2131743560, null), true, an.M(2.6666667f), an.M(2.0f)) : null, true);
            if (str != null) {
                no3Var.k0 = true;
                if (no3Var.l0 != i) {
                    no3Var.l0 = i;
                    ipVar.c(oo6.M0(i, str), !oo6.a0, true);
                }
            } else {
                no3Var.k0 = false;
                no3Var.l0 = 0;
                ipVar.c(no3Var.j0, !oo6.a0, true);
            }
            no3Var.a.a(no3Var.k0, true);
            no3Var.P0.D(ipVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            xp3[] xp3VarArr = this.i0;
            if (i >= xp3VarArr.length) {
                return;
            }
            int childCount = xp3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof ul3) {
                        ul3 ul3Var = (ul3) childAt;
                        if (ul3Var.getDialogId() == j) {
                            ul3Var.a0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(p5c p5cVar) {
        wp7.w1(this.currentAccount).C4(0L, p5cVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        if (this.Q0 != null || pwa.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            gia[] giaVarArr = new gia[1];
            TLRPC.User f = aee.h(aee.w0).f();
            j4b titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = an.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - an.M(16.0f);
                i = an.M(4.0f) + (rect.centerX() - an.M(16.0f));
                yo yoVar = this.J3;
                if (yoVar != null) {
                    yoVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            ro3 ro3Var = new ro3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), giaVarArr);
            if (f != null && cm3.g(f.emoji_status) > 0) {
                ro3Var.setExpireDateHint(cm3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                ro3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                ro3Var.setSelected(drawable2 instanceof pn ? Long.valueOf(((pn) drawable2).h()) : null);
            }
            ro3Var.setSaveState(1);
            ro3Var.x(this.I3, titleTextView);
            so3 so3Var = new so3(this, ro3Var);
            this.Q0 = so3Var;
            giaVarArr[0] = so3Var;
            so3Var.showAsDropDown(this.actionBar, an.M(16.0f), i2, 48);
            giaVarArr[0].a();
        }
    }

    public final /* synthetic */ void u4() {
        wp7.w1(this.currentAccount).C4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, yp3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = xg2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = oo6.a0(null, null, 2131754027, chat.title, nee.k(b2, true));
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a02;
        SpannableStringBuilder X2 = an.X2(oo6.a0(null, null, 2131754028, chat.title, nee.k(b2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().D2(chat, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = oo6.a0(null, null, 2131754030, nee.k(b2, true), chat.title);
        } else {
            String k = nee.k(b2, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = ks9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                dd9.n(1, V ? oo6.M0(2131751247, null) : oo6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                dd9.n(1, oo6.M0(2131751235, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                dd9.n(1, oo6.M0(2131751242, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                dd9.n(1, oo6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                dd9.n(1, oo6.M0(2131751251, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                dd9.n(1, oo6.M0(2131751253, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                dd9.n(1, oo6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                dd9.n(1, oo6.M0(2131751254, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                dd9.n(1, oo6.M0(2131751226, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                dd9.n(1, oo6.M0(2131744354, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                dd9.n(1, oo6.M0(2131748331, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((ls9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((ls9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = oo6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", an.X2(a0));
        dfVar.X = TextUtils.concat(X2, charSequence);
        alertDialog$Builder.j(oo6.a0("Send", null, 2131745196, new Object[0]), new pf(runnable, (byte) 7));
        alertDialog$Builder.g(oo6.a0("Cancel", null, 2131752532, new Object[0]), new pf(runnable2, (byte) 8));
        showDialog(dfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList v3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.W1) != null) {
            return arrayList;
        }
        wp7 w1 = wp7.w1(k5.a(i).a);
        dv6 dv6Var = w1.W;
        ArrayList arrayList2 = w1.N;
        ArrayList arrayList3 = w1.M;
        ArrayList arrayList4 = w1.L;
        ArrayList arrayList5 = w1.K;
        ArrayList arrayList6 = w1.P;
        ArrayList arrayList7 = w1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? w1.w4 : w1.Y0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return w1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new tp3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new tp3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.D2 && xg2.U(i, -dialog.id)) || (this.A2 && (xg2.m0(i, -dialog.id) || !xg2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new tp3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return w1.H;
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
            cp7 cp7Var = w1.Q[i2 != 7 ? 1 : 0];
            return cp7Var == null ? w1.Y0(i3) : this.W0 == 3 ? cp7Var.l : cp7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User b2 = w1.b2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !dv6Var.d(user.id) && I4(user)) {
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
                    ConcurrentHashMap concurrentHashMap2 = w1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-dialog3.id)), b2)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !dv6Var.d(-chat.id) && H4(chat, b2)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (xg2.T(chat)) {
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
        ArrayList arrayList10 = this.c4;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.c4 = new ArrayList();
        r9 = i2 == 16;
        if (this.E2 || this.F2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj3;
                TLRPC.User b22 = w1.b2(Long.valueOf(dialog4.id));
                if (b22 != null && !nee.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (nee.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (nee.D(b22)) {
                            }
                        }
                        this.c4.add(dialog4);
                    } else if (!nee.C(b22.id) && !wp7.O2(b22)) {
                        this.c4.add(dialog4);
                    }
                }
            }
        }
        if (this.A2 || (((z2 = this.C2) && this.B2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj4;
                TLRPC.Chat O0 = w1.O0(Long.valueOf(-dialog5.id));
                if (O0 != null && !xg2.V(O0)) {
                    if (r9) {
                        if (xg2.n0(O0)) {
                            this.c4.add(dialog5);
                        }
                    } else if (w1.x(dialog5)) {
                        this.c4.add(dialog5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                TLRPC.Dialog dialog6 = (TLRPC.Dialog) obj5;
                TLRPC.Chat O02 = w1.O0(Long.valueOf(-dialog6.id));
                if (O02 != null && !xg2.V(O02)) {
                    if (r9) {
                        if (xg2.n0(O02)) {
                            this.c4.add(dialog6);
                        }
                    } else if (w1.x(dialog6)) {
                        if (this.C2) {
                            if (!xg2.n0(O02)) {
                                this.c4.add(dialog6);
                            }
                        }
                        if (this.B2 && xg2.n0(O02)) {
                            this.c4.add(dialog6);
                        }
                    }
                }
            }
        }
        if (this.D2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                TLRPC.Dialog dialog7 = (TLRPC.Dialog) obj6;
                TLRPC.Chat O03 = w1.O0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (O03 instanceof TLRPC.TL_channel) {
                        this.c4.add(dialog7);
                    }
                } else if (w1.x(dialog7)) {
                    this.c4.add(dialog7);
                }
            }
        }
        wp7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(fm0 fm0Var) {
        ArrayList arrayList = fm0Var.c;
        if (arrayList.size() != 1) {
            a85.c1(false, fm0Var);
            return;
        }
        w85 w85Var = new w85(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        w85Var.W0(true);
        showDialog(w85Var);
    }

    public final void v5(boolean z) {
        xp3[] xp3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            xp3VarArr = this.i0;
            if (i2 >= xp3VarArr.length) {
                break;
            }
            xp3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || xp3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = xp3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        cp7 cp7Var = (cp7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = cp7Var.d();
        xp3[] xp3VarArr2 = this.i0;
        if (d) {
            xp3 xp3Var = xp3VarArr2[c];
            xp3Var.s = this.W0;
            up3 up3Var = xp3Var.a;
            int i4 = up3.F3;
            up3Var.M1();
        } else {
            if (xp3VarArr2[c ^ 1].s == 7) {
                xp3VarArr2[c].s = 8;
            } else {
                xp3VarArr2[c].s = 7;
            }
            xp3VarArr2[c].a.setScrollEnabled(true);
            wp7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            cp7[] cp7VarArr = messagesController.Q;
            cp7 cp7Var2 = cp7VarArr[c2];
            if (cp7Var2 != cp7Var) {
                cp7VarArr[c2] = cp7Var;
                int i5 = c2 ^ 1;
                if (cp7VarArr[i5] == cp7Var) {
                    cp7VarArr[i5] = null;
                }
                if (cp7VarArr[c2] != null) {
                    messagesController.o5(null);
                } else if (cp7Var2 != null) {
                    cp7Var2.k.clear();
                    cp7Var2.l.clear();
                }
            }
        }
        xp3[] xp3VarArr3 = this.i0;
        if (xp3VarArr3.length > 1) {
            xp3VarArr3[1].I = cp7Var.p;
        }
        xp3 xp3Var2 = xp3VarArr3[c];
        do3 do3Var = xp3Var2.d;
        do3Var.h = xp3Var2.s;
        do3Var.f();
        xp3 xp3Var3 = this.i0[c];
        zn3 zn3Var = xp3Var3.c;
        if (xp3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        zn3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        hm0 a = hm0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        fm0 fm0Var = a.c;
        if (fm0Var != null && !set.contains(fm0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = wp7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            q28.f(i).k(q28.p5, new Object[0]);
        }
        wp7.w1(this.currentAccount).C4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        p51 G = w51.b0(this).G(R.raw.gift, 4, oo6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        dda ddaVar = this.d0;
        float measuredHeight = (ddaVar == null || ddaVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? an.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + jl4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        lp3 lp3Var = this.b0;
        float M2 = an.M(4.0f) * ((lp3Var == null || lp3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        mp3 mp3Var = this.D0;
        if (mp3Var != null) {
            mp3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + an.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        bq3 bq3Var = this.O1;
        if (bq3Var != null) {
            bq3Var.setTranslationY(an.V1(f3 - M2, (-an.M(3.0f)) - (this.e0 == null ? an.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        aq3 aq3Var = this.P1;
        if (aq3Var != null) {
            aq3Var.setTranslationY(f10 - M2);
            float Y1 = an.Y1(Math.min(f6, f4), an.M(7.0f), an.M(50.0f));
            aq3 aq3Var2 = this.P1;
            float min = Math.min(an.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = aq3Var2.b;
            if (aq3Var2.e != Y1 || aq3Var2.f != min) {
                aq3Var2.e = Y1;
                aq3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = aq3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                aq3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    @Override // iw6
    public final void x() {
        Z4(true, true);
    }

    public final int x3() {
        if (!this.O) {
            return an.M(48.0f);
        }
        return an.M(48.0f) + an.M(81.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            p51 I = w51.b0(this).I(R.raw.gift, oo6.M0(2131746422, null), oo6.M0(2131746421, null));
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
            getMessagesStorage().q2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            rw2.v(null, 2131743328, w51.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = oo6.M0(2131746418, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131746419, null);
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            showDialog(dfVar);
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
    public final void x5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        mp3 mp3Var;
        no4 e;
        mp3 mp3Var2;
        no4 e2;
        TLRPC.User b2;
        this.a3 = false;
        this.Y2 = 0;
        this.V2 = 0;
        this.U2 = 0;
        this.T2 = 0;
        this.S2 = 0;
        this.Z2 = 0;
        this.W2 = 0;
        this.X2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.N2;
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean P3 = P3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().z2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().t2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || dialog.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!cm3.D(j2) || j2 == j || j2 == 489000 || wp7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (cz6.x("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (cm3.x(dialog)) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(dialog.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = wp7.A5;
                        if (i8 == 1) {
                            i2++;
                            this.a3 = true;
                        }
                    } else {
                        if (P3) {
                            i6++;
                        } else {
                            this.T2++;
                        }
                        if (O0 == null || !O0.megagroup) {
                            this.W2++;
                        } else if (xg2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = cm3.y(dialog.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-dialog.id));
                    }
                    if (cm3.B(dialog.id)) {
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        b2 = (y || !cm3.D(dialog.id)) ? null : getMessagesController().b2(Long.valueOf(dialog.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = wp7.A5;
                    }
                    if (P3) {
                        i6++;
                    } else {
                        this.T2++;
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
        t7 t7Var3 = this.o1;
        if (t7Var3 != null) {
            if (i2 != size || i3 > 0) {
                t7Var3.setVisibility(8);
            } else {
                t7Var3.setVisibility(0);
            }
        }
        c8 c8Var2 = this.w1;
        if (c8Var2 != null) {
            int i11 = this.W2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                c8Var2.setVisibility(0);
                int i12 = this.W2;
                c8 c8Var3 = this.w1;
                if (i12 != 0) {
                    c8Var3.setText(oo6.M0(2131752011, null));
                } else {
                    c8Var3.setText(oo6.M0(2131752012, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = oo6.M0(2131743364, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                mp3 mp3Var3 = this.D0;
                if (mp3Var3 == null || mp3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = oo6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                mp3 mp3Var4 = this.D0;
                if (mp3Var4 == null || mp3Var4.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else {
                c8Var4.setVisibility(8);
                this.r1.setVisibility(8);
            }
        }
        t7 t7Var4 = this.p1;
        if (t7Var4 != null && this.s1 != null) {
            if (this.T2 + i6 == size && this.d3 == 0) {
                mp3 mp3Var5 = this.D0;
                if (mp3Var5 == null || mp3Var5.getVisibility() != 0) {
                    this.p1.setVisibility(0);
                    this.s1.setVisibility(8);
                } else {
                    this.s1.setVisibility(0);
                    this.p1.setVisibility(8);
                }
            } else {
                t7Var4.setVisibility(8);
                this.s1.setVisibility(8);
            }
        }
        c8 c8Var5 = this.y1;
        if (c8Var5 != null) {
            if (i7 != 0) {
                c8Var5.setVisibility(8);
            } else {
                c8Var5.setVisibility(0);
            }
        }
        if (this.u1 != null) {
            mp3 mp3Var6 = this.D0;
            boolean z4 = mp3Var6 == null || mp3Var6.getVisibility() != 0 || ((e2 = (mp3Var2 = this.D0).e()) != null && e2.a == mp3Var2.P);
            if (!z4) {
                try {
                    z4 = size >= v3(this.currentAccount, this.i0[0].d.h, this.b3, this.X1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.u1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.t1 != null) {
                    if (this.b3 != 1) {
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (mp3Var = this.D0).e()) != null && e.a == mp3Var.P) {
                            int i13 = pp4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                cp7 cp7Var = (cp7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!pp4.z0(this, cp7Var, arrayList6, true, true).isEmpty() && !cp7Var.d()) {
                                    arrayList4.add(cp7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.t1.setVisibility(8);
                    }
                    this.t1.setVisibility(0);
                }
                t7Var = this.q1;
                if (t7Var != null) {
                    r5 = 0;
                } else if (this.V2 != 0) {
                    t7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.q1.setContentDescription(oo6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(oo6.M0(2131752098, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(oo6.M0(2131748320, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(oo6.M0(2131748319, r5), R.drawable.msg_markunread, r5);
                        this.x1.setVisibility(0);
                    } else {
                        c8Var.setVisibility(8);
                    }
                }
                t7Var2 = this.p1;
                if (t7Var2 != null || this.s1 == null) {
                }
                if (this.T2 != 0) {
                    t7Var2.setIcon(R.drawable.msg_pin);
                    this.p1.setContentDescription(oo6.M0(2131746801, null));
                    this.s1.setText(oo6.M0(2131751376, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(oo6.M0(2131743294, null));
                    this.s1.setText(oo6.M0(2131751375, null));
                    return;
                }
            }
            c8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.t1 != null) {
        }
        t7Var = this.q1;
        if (t7Var != null) {
        }
        c8Var = this.x1;
        if (c8Var != 0) {
        }
        t7Var2 = this.p1;
        if (t7Var2 != null) {
        }
    }

    public final int y3() {
        if (this.O) {
            return an.M(81.0f);
        }
        return 0;
    }

    public final void y4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        ltc ltcVar = new ltc();
        ltcVar.birthday = tL_birthday;
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            tL_birthday2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(ltcVar, new aq0((Object) this, (Object) c2, (Object) tL_birthday2, (byte) 21), 1024);
        wp7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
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
    public final void y5() {
        boolean z;
        qo3 qo3Var;
        bp0 bp0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        qo3 qo3Var2;
        c55 c55Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        vbe vbeVar;
        boolean z5;
        qo3 qo3Var3;
        long j;
        fm0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        xq3 xq3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (xq3Var != null) {
            try {
                ((qi9) ((je0) xq3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            xq3 xq3Var2 = this.R1;
            xq3Var2.setCompact(false);
            xq3Var2.a(aee.w0, null);
            vg0 vg0Var = xq3Var2.h;
            vg0Var.setVisibility(8);
            vg0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new dn3(this, b6));
                this.R1.c(oo6.M0(2131754696, null), oo6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new dn3(this, b3));
                this.R1.b(o24.q(oo6.M0(2131747195, null), this.R1.c, new jn3(this, b6)), oo6.M0(2131747196, null));
                this.R1.setOnCloseListener(new dn3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new dn3(this, (byte) 26));
                this.R1.b(o24.q(oo6.M0(2131749184, null), this.R1.c, new jn3(this, b6)), oo6.M0(2131749188, null));
                this.R1.setOnCloseListener(new dn3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final p5c p5cVar = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p5cVar.title.text);
                hh7.b(spannableStringBuilder, p5cVar.title.entities, false, false, true, true, 0);
                Spannable O5 = hh7.O5(o24.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), p5cVar.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(p5cVar.description.text);
                hh7.b(spannableStringBuilder2, p5cVar.description.entities, false, false, true, true, 0);
                this.R1.b(O5, hh7.O5(o24.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), p5cVar.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: tn3
                    public final /* synthetic */ yp3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        p5c p5cVar2 = p5cVar;
                        yp3 yp3Var = this.b;
                        switch (b7) {
                            case 0:
                                f31.u(yp3Var.getParentActivity(), p5cVar2.url);
                                break;
                            default:
                                yp3Var.t4(p5cVar2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: tn3
                    public final /* synthetic */ yp3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        p5c p5cVar2 = p5cVar;
                        yp3 yp3Var = this.b;
                        switch (b7) {
                            case 0:
                                f31.u(yp3Var.getParentActivity(), p5cVar2.url);
                                break;
                            default:
                                yp3Var.t4(p5cVar2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && wp7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    tfb v = tfb.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = cm3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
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
                            tfb v2 = tfb.v(this.currentAccount, false);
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
                                    long n2 = cm3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(nee.r(b22));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: un3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    yp3 yp3Var = yp3.this;
                                    new mhb(yp3Var.getParentActivity(), yp3Var.getResourceProvider(), j2, 2, sb3, new ym3(yp3Var, (byte) 21), j3).show();
                                }
                            });
                            xq3 xq3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            xq3Var3.b(xhb.j1(false, oo6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), oo6.M0(2131744442, null));
                            this.R1.setOnCloseListener(new dn3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().U3() && (b = hm0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            fm0 b7 = hm0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.R1.setOnClickListener(new pk3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(o24.q(an.S2(arrayList3.size() == 1 ? oo6.a0(null, null, 2131753660, nee.l((TLRPC.User) arrayList3.get(0))) : oo6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), fqd.C6, 2, null, null), this.R1.c, new jn3(this, b6)), oo6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new dn3(this, (byte) 14));
                            tfb.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && wp7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            a03.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new dn3(this, (byte) 15));
                            this.R1.b(o24.q(oo6.M0(2131753666, null), this.R1.c, new jn3(this, b6)), oo6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new dn3(this, (byte) 16));
                        } else if (!((wp7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j) ? wp7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new o30((byte) 3));
                            this.R1.b(o24.m(an.S2(oo6.M0(2131749362, null), fqd.C6, 2, null, null), null, false, null, 0), oo6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new dn3(this, (byte) 17));
                        } else if (!wp7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j && wp7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && c57.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new dn3(this, (byte) 18));
                            this.R1.b(an.S2(oo6.a0(null, null, 2131745625, c57.e0(this.currentAccount).j0(false)), fqd.C6, 2, null, null), oo6.M0(2131745626, null));
                        } else if (wp7.w1(this.currentAccount).T3() || this.b3 != 0 || this.d3 != j || ((!(wp7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!wp7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!aee.h(this.currentAccount).p() ? c57.e0(this.currentAccount).j0(false) == null : z31.b() || c57.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    wp7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > wp7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new dn3(this, (byte) 22));
                                    this.R1.b(an.S2(oo6.a0(null, null, 2131751971, an.j0(this.T1.longValue(), false, false)), fqd.C6, 2, null, null), oo6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && wp7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new dn3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                je0 je0Var = new je0((bqd) null);
                                je0Var.setBounds(0, 0, an.M(36.0f), an.M(36.0f));
                                long e = getUserConfig().e();
                                je0Var.A = true;
                                je0Var.b = true;
                                je0Var.c = false;
                                int i5 = fqd.j8[je0.d(e)];
                                bqd bqdVar = je0Var.z;
                                je0Var.d = fqd.u0(i5, bqdVar);
                                je0Var.e = fqd.u0(fqd.k8[je0.d(e)], bqdVar);
                                je0Var.n = (byte) 0;
                                je0Var.m = false;
                                je0.a("", "", "", je0Var.q);
                                je0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(je0Var);
                                this.R1.b(o24.q(oo6.M0(2131748943, null), this.R1.c, new jn3(this, b6)), oo6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new dn3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : wp7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = wp7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new dn3(this, (byte) 21));
                            this.R1.b(an.S2(oo6.a0(null, null, this.F3 ? 2131745496 : 2131743255, c57.e0(this.currentAccount).j0(false)), fqd.C6, 2, null, null), oo6.M0(this.F3 ? 2131743258 : 2131745497, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        ddd dddVar = new ddd();
                        dddVar.peer = new TLRPC.TL_inputPeerSelf();
                        dddVar.missing_balance = true;
                        dddVar.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(dddVar, new xeb(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((wp7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j) ? wp7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            qo3Var = this.K3;
            bp0Var = this.b;
            if ((qo3Var != null && qo3Var.c()) || bp0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((qo3Var3 = this.K3) == null || !qo3Var3.c()) && !bp0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        vbe vbeVar2 = new vbe(getParentActivity());
                        this.S1 = vbeVar2;
                        this.O1.addView(vbeVar2);
                    }
                    vbe vbeVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = vbeVar3.c;
                    TextView textView2 = vbeVar3.b;
                    ArrayList arrayList4 = wp7.w1(i6).V1().b;
                    ube ubeVar = vbeVar3.d;
                    ubeVar.setText(oo6.M0(2131743359, null));
                    ubeVar.a(false, false);
                    ube ubeVar2 = vbeVar3.e;
                    ubeVar2.setText(oo6.M0(2131743349, null));
                    ubeVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            rbe rbeVar = (rbe) arrayList4.get(0);
                            boolean z6 = rbeVar.a;
                            String str3 = rbeVar.f;
                            textView2.setText(oo6.M0(z6 ? 2131743339 : 2131743340, null));
                            String valueOf = String.valueOf(rbeVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = w50.i(valueOf, str3);
                            if (rbeVar.a) {
                                textView.setText(oo6.a0(null, null, 2131743341, "@" + cm3.s(rbeVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(oo6.a0(null, null, 2131743342, i7));
                                z5 = false;
                            }
                            ubeVar.setOnClickListener(new ro1(this, z5, i6, arrayList4));
                            ubeVar2.setOnClickListener(new vf((Object) vbeVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(oo6.M0(2131743340, null));
                            String str4 = ((rbe) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((rbe) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(oo6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(oo6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    ubeVar.setOnClickListener(new ro1(this, z5, i6, arrayList4));
                    ubeVar2.setOnClickListener(new vf((Object) vbeVar3, i6, (Object) arrayList4, (byte) 20));
                }
                vbeVar = this.S1;
                if (vbeVar != null) {
                    this.O1.j(vbeVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                g55 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        pcd pcdVar = new pcd();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            d55 d55Var = (d55) longSparseArray.valueAt(i9);
                            c55 c55Var2 = d55Var.b;
                            if (c55Var2 != null && !c55Var2.f() && (tL_starGiftAuctionState = (c55Var = d55Var.b).f) != null && (i = c55Var.e.bid_date) > 0) {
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
                            j9 = c57.s(c57.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        pcdVar.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(pcdVar, new oc(0 == true ? 1 : 0), new i35((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((qo3Var2 = this.K3) == null || !qo3Var2.c()) && !bp0Var.f)) {
                            z3 = true;
                            if (z3 && this.Q1 == null) {
                                o9 o9Var2 = new o9(getParentActivity(), this.currentAccount);
                                this.Q1 = o9Var2;
                                this.O1.addView(o9Var2);
                            }
                            o9Var = this.Q1;
                            if (o9Var != null) {
                                this.O1.j(o9Var, z3, true);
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
                        o9 o9Var22 = new o9(getParentActivity(), this.currentAccount);
                        this.Q1 = o9Var22;
                        this.O1.addView(o9Var22);
                    }
                    o9Var = this.Q1;
                    if (o9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            o9Var = this.Q1;
            if (o9Var != null) {
            }
        }
        z = false;
        qo3Var = this.K3;
        bp0Var = this.b;
        if (qo3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                vbeVar = this.S1;
                if (vbeVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.O1.j(this.R1, z, true);
        S2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final cp7 z3(xp3 xp3Var) {
        if (xp3Var == null) {
            return null;
        }
        int i = xp3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[xp3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        wp7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
        p51 K = w51.b0(this).K(R.raw.chats_infotip, oo6.M0(2131753668, null), oo6.M0(2131745051, null), new ym3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        uca ucaVar;
        up3 up3Var;
        try {
            go3 go3Var = this.G1;
            if (go3Var != null && go3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(fqd.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(fqd.s8));
            }
            mp3 mp3Var = this.D0;
            int i = 0;
            if (mp3Var != null && (mp3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? fqd.pi : fqd.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(fqd.K8), false);
                    this.actionBar.Q(getThemedColor(fqd.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(fqd.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    xp3[] xp3VarArr = this.i0;
                    if (i >= xp3VarArr.length) {
                        break;
                    }
                    xp3 xp3Var = xp3VarArr[i];
                    if (xp3Var != null && (up3Var = xp3Var.a) != null) {
                        up3Var.setGlowColor(getThemedColor(fqd.X5));
                    }
                    i++;
                }
            }
            fp3 fp3Var = this.G0;
            if (fp3Var != null && (ucaVar = fp3Var.e0) != null) {
                ucaVar.setGlowColor(getThemedColor(fqd.X5));
            }
            io3 io3Var = this.H1;
            if (io3Var != null) {
                io3Var.setScrimViewBackgroundColor(getThemedColor(fqd.X5));
            }
            ls5 ls5Var = this.t0;
            if (ls5Var != null) {
                ls5Var.i(getThemedColor(fqd.oj));
            }
            ls5 ls5Var2 = this.u0;
            if (ls5Var2 != null) {
                ls5Var2.i(getThemedColor(fqd.oj));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // iw6
    public final void J() {
    }
}
