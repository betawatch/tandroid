// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class w22 extends xy implements nt7, gy0, sa4 {
    public final vn A0;
    public d52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final vn B0;
    public j92 B1;
    public final q12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public p52 C1;
    public final r12 C2;
    public int C3;
    public p1 C4;
    public final pc D0;
    public boolean D1;
    public final g96 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final p22 E2;
    public RecyclerView E3;
    public qd E4;
    public final pc F0;
    public final k22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public mc1 G4;
    public boolean H0;
    public k22 H1;
    public boolean H2;
    public int H3;
    public final b25 H4;
    public boolean I0;
    public k22 I1;
    public final vn I2;
    public int I3;
    public final f35 I4;
    public int J0;
    public final hm0 J1;
    public float J2;
    public RecyclerView J3;
    public final h35 J4;
    public c K0;
    public final hm0 K1;
    public int K2;
    public final y K3;
    public final jm0 K4;
    public int L0;
    public final s12 L1;
    public e97 L2;
    public boolean L3;
    public final ks0 L4;
    public int M0;
    public final q12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final t12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final ql1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final q12 Q1;
    public boolean Q2;
    public final c22 Q3;
    public zr5 R0;
    public final y12 R1;
    public boolean R2;
    public axa R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final n58 T0;
    public final RectF T1;
    public boolean T2;
    public no1 T3;
    public k92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public bs5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final p12 X1;
    public boolean X2;
    public boolean X3;
    public s42 Y0;
    public final w12 Y1;
    public boolean Y2;
    public int Y3;
    public d32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public wg0 a2;
    public float a3;
    public final et1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final my b4;
    public final t25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final t25 d1;
    public boolean d2;
    public q22 d3;
    public final Paint d4;
    public final o12 e1;
    public final float e2;
    public c82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final yy f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final nsa h2;
    public final boolean h3;
    public final dn0 h4;
    public float i1;
    public final q52 i2;
    public boolean i3;
    public boolean i4;
    public final c22 j1;
    public boolean j2;
    public final ArrayList j3;
    public k22 j4;
    public final e k1;
    public wsa k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final usa l2;
    public boolean l3;
    public Runnable l4;
    public qy1 m1;
    public final usa m2;
    public int m3;
    public byte m4;
    public ly0 n1;
    public final usa n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final usa o2;
    public final s22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public j42 q1;
    public final s7 q2;
    public boolean q3;
    public boolean q4;
    public g32 r1;
    public final am7 r2;
    public boolean r3;
    public float r4;
    public final dn0 s0;
    public o82 s1;
    public final s7 s2;
    public boolean s3;
    public boolean s4;
    public final dn0 t0;
    public o82 t1;
    public ok5 t2;
    public final tr0 t3;
    public boolean t4;
    public final dn0 u0;
    public c62 u1;
    public final s7 u2;
    public k22 u3;
    public boolean u4;
    public final dn0 v0;
    public c52 v1;
    public final dy0 v2;
    public boolean v3;
    public a62 v4;
    public final dn0 w0;
    public p72 w1;
    public final s7 w2;
    public int w3;
    public boolean w4;
    public final dn0 x0;
    public u32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final mh9 y0;
    public t82 y1;
    public final f22 y2;
    public boolean y3;
    public File y4;
    public zv1 z0;
    public d52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public w22(Context context, e eVar, boolean z, boolean z2, boolean z3, final hvb hvbVar) {
        super(context, hvbVar);
        f35 f35Var;
        jm0 jm0Var;
        jm0 jm0Var2;
        k35 k35Var;
        k35 k35Var2;
        b25 b25Var;
        int i;
        int i2;
        j63 j63Var = j63.h;
        this.s0 = new dn0(0, this, j63Var, 380L, false);
        this.t0 = new dn0(1, this, j63Var, 380L, false);
        this.u0 = new dn0(2, this, j63Var, 380L, false);
        this.v0 = new dn0(3, this, j63Var, 380L, false);
        this.w0 = new dn0(4, this, j63Var, 380L, true);
        this.x0 = new dn0(5, this, j63Var, 320L, false);
        byte b = 1;
        mh9 mh9Var = new mh9(new y02(this, b), j63Var, 380L);
        this.y0 = mh9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new c22(this, (byte) 0);
        this.o1 = false;
        k22[] k22VarArr = new k22[14];
        this.F1 = k22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        qt9 qt9Var = new qt9((Object) this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = nic.t0;
        this.N2 = i3;
        this.O2 = true;
        this.P2 = true;
        this.Q2 = true;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.W2 = -1;
        this.X2 = true;
        this.c3 = pl.M(85.0f);
        this.f3 = new yy();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new s22();
        this.t3 = new tr0(this, (byte) 4);
        this.z3 = 1.0f;
        ghd ghdVar = new ghd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new ql1(this, (byte) 3);
        this.Q3 = new c22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new et1(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new dn0(6, this, j63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        h35 h35Var = new h35();
        this.J4 = h35Var;
        h35Var.a(lvb.v0(lvb.d6, this.a));
        this.e.G.add(new l25(h35Var, new y02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !tla.f()) {
            this.H4 = null;
            f35Var = j35.a;
            this.I4 = f35Var;
            jm0Var = new jm0(h35Var, h35Var, h35Var);
            this.K4 = jm0Var;
            jm0Var2 = new jm0(h35Var, h35Var, h35Var);
            k35Var = null;
            k35Var2 = null;
            b25Var = null;
        } else {
            b25 b25Var2 = new b25();
            this.H4 = b25Var2;
            k35 k35Var3 = new k35(h35Var);
            k35Var3.f = h35Var;
            k35Var3.h = b25Var2.d(2);
            k35Var = new k35(null);
            k35Var.f = h35Var;
            k35Var.h = b25Var2.d(3);
            f35Var = b25Var2.d(1);
            this.I4 = f35Var;
            jm0Var = new jm0(k35Var3, k35Var, h35Var);
            this.K4 = jm0Var;
            jm0Var.k = true;
            int M = rc6.e(262144) ? pl.M(8.0f) : pl.M(48.0f);
            jm0Var.d = M;
            jm0Var.e = M;
            jm0 jm0Var3 = new jm0(k35Var, k35Var, h35Var);
            b25Var = b25Var2;
            jm0Var3.k = true;
            int M2 = pl.M(48.0f);
            jm0Var3.d = M2;
            jm0Var3.e = M2;
            jm0Var2 = jm0Var3;
            k35Var2 = k35Var3;
        }
        f35 f35Var2 = f35Var;
        this.L4 = new ks0(this, (byte) 3);
        this.b4 = new my(this.s, this.r);
        this.f4 = lvb.v0(lvb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof bw1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        rt7.f(i3).b(this, rt7.V0);
        rt7.f(i3).b(this, rt7.b5);
        rt7.f(i3).b(this, rt7.k5);
        rt7.f(i3).b(this, rt7.H1);
        arrayList.add(rect);
        f22 f22Var = new f22(this, context);
        this.y2 = f22Var;
        f22Var.setDelegate(new g22(this));
        this.d = f22Var;
        f22Var.addOnAttachStateChangeListener(new fd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        f22 f22Var2 = this.d;
        int i4 = this.w;
        f22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, hvbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(pl.M(46.0f));
        aVar.setBackButtonDrawable(new ee0(false));
        int i5 = lvb.j5;
        jwb.l(aVar, 1, i5, hvbVar);
        jm0 jm0Var4 = jm0Var2;
        int i6 = lvb.I5;
        jwb.l(aVar, 3, i6, hvbVar);
        jwb.l(aVar, 5, i5, hvbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h22(this, (byte) 0));
        nsa nsaVar = new nsa(context, hvbVar);
        this.h2 = nsaVar;
        jm0 jm0Var5 = jm0Var;
        nsaVar.setBackButtonDrawable(new ee0(false));
        nsaVar.setTitleGlass(true);
        nsaVar.setAlpha(0.0f);
        nsaVar.setVisibility(4);
        nsaVar.setMenuOverlayProvider(new wg0(this, (byte) 1));
        this.i2 = new q52(aVar, nsaVar, qt9Var);
        nsaVar.setActionBarMenuOnItemClick(new h22(this, (byte) 1));
        usa a = nsaVar.D().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(ag6.M0(2131754834, null));
        a.Y(false, false);
        tsa menu = nsaVar.getMenu();
        am7 am7Var = new am7();
        this.r2 = am7Var;
        menu.getClass();
        usa b2 = menu.b(-101, 0, null, am7Var, pl.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(ag6.M0(2131754834, null));
        b2.Y(false, false);
        usa a2 = nsaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(ag6.M0(2131745508, null));
        a2.Y(false, false);
        usa a3 = nsaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(ag6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        k35 k35Var4 = k35Var;
        s7 s7Var = new s7(context, null, 0, lvb.v0(i5, this.a), false, hvbVar);
        this.q2 = s7Var;
        s7Var.setLongClickEnabled(false);
        s7Var.setIcon(R.drawable.ic_ab_other);
        s7Var.setContentDescription(ag6.M0(2131754834, null));
        s7Var.setVisibility(4);
        s7Var.setAlpha(0.0f);
        s7Var.setScaleX(0.6f);
        s7Var.setScaleY(0.6f);
        s7Var.setSubMenuOpenSide(2);
        s7Var.setDelegate(new y02(this, (byte) 11));
        s7Var.setAdditionalYOffset(pl.M(72.0f));
        s7Var.setTranslationX(pl.M(1.0f));
        fg0 f0 = lvb.f0(lvb.v0(i6, this.a), 6, -1);
        fwb M3 = jwb.M(i6);
        s7Var.setBackground(f0);
        jwb.j(s7Var, f0, null, M3, hvbVar);
        s7 s7Var2 = new s7(context, null, 0, lvb.v0(i5, this.a), false, hvbVar);
        this.s2 = s7Var2;
        s7Var2.setLongClickEnabled(false);
        s7Var2.setIcon(new am7());
        s7Var2.setContentDescription(ag6.M0(2131754834, null));
        s7Var2.setVisibility(8);
        s7Var2.setAlpha(0.0f);
        s7Var2.setScaleX(0.6f);
        s7Var2.setScaleY(0.6f);
        s7Var2.setAdditionalYOffset(pl.M(72.0f));
        s7Var2.setTranslationX(-pl.M(3.0f));
        fg0 f02 = lvb.f0(lvb.v0(i6, this.a), 6, -1);
        fwb M4 = jwb.M(i6);
        s7Var2.setBackground(f02);
        jwb.j(s7Var2, f02, null, M4, hvbVar);
        final byte b3 = 4;
        s7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b4 = b3;
                w22 w22Var = this.b;
                switch (b4) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            ok5Var2.u(pl.U2(ag6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            s7 s7Var3 = new s7(context, null, 0, lvb.v0(i5, this.a), false, hvbVar);
            this.u2 = s7Var3;
            s7Var3.setLongClickEnabled(false);
            s7Var3.setIcon(R.drawable.outline_header_search);
            s7Var3.setContentDescription(ag6.M0(2131745508, null));
            s7Var3.setVisibility(4);
            s7Var3.setAlpha(0.0f);
            s7Var3.setTranslationX(-pl.M(42.0f));
            fg0 f03 = lvb.f0(lvb.v0(i6, this.a), 6, -1);
            fwb M5 = jwb.M(i6);
            s7Var3.setBackground(f03);
            jwb.j(s7Var3, f03, null, M5, hvbVar);
            s7Var3.setOnClickListener(new w6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        s7 s7Var4 = new s7(context, null, 0, lvb.v0(i, this.a), false, hvbVar);
        this.w2 = s7Var4;
        s7Var4.setLongClickEnabled(false);
        s7Var4.setIcon(R.drawable.ic_ab_other);
        s7Var4.setContentDescription(ag6.M0(2131754834, null));
        s7Var4.setVisibility(8);
        fg0 f04 = lvb.f0(lvb.v0(i6, this.a), 3, -1);
        fwb M6 = jwb.M(i6);
        s7Var4.setBackground(f04);
        jwb.j(s7Var4, f04, null, M6, hvbVar);
        final byte b4 = 0;
        s7Var4.e(1, R.drawable.msg_addbot, ag6.M0(2131744475, null)).setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i8 = point.x;
                        int i9 = point.y;
                        if (i8 > 1080 || i9 > 1080) {
                            float min = Math.min(i8, i9) / 1080.0f;
                            i8 = (int) (i8 * min);
                            i9 = (int) (i9 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ws6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            w12 w12Var = w22Var2.Y1;
                                            w12Var.setText(charSequence);
                                            w12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        s7Var4.setMenuYOffset(pl.M(-12.0f));
        s7Var4.setAdditionalXOffset(pl.M(12.0f));
        dy0 dy0Var = new dy0((byte) 2, context, this);
        this.v2 = dy0Var;
        dy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, hvbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        k22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, j0f.c(-1.0f, -1));
        o12 o12Var = new o12(this, context, (byte) 0);
        this.e1 = o12Var;
        this.d.addView(o12Var, j0f.g());
        p12 p12Var = new p12(context);
        this.X1 = p12Var;
        this.d.addView(p12Var, j0f.e(-1, -2, 55));
        this.d.addView(aVar, j0f.c(-2.0f, -1));
        this.d.addView(nsaVar, j0f.c(-2.0f, -1));
        q12 q12Var = new q12(this, context, (byte) 0);
        this.B2 = q12Var;
        r12 r12Var = new r12(this, context);
        this.C2 = r12Var;
        r12Var.setClipChildren(true);
        r12Var.setClipToPadding(false);
        p22 p22Var = new p22(this, context);
        this.E2 = p22Var;
        r12Var.setAdapter(p22Var);
        g96 g96Var = new g96(0, false);
        this.D2 = g96Var;
        r12Var.setLayoutManager(g96Var);
        r12Var.setVerticalScrollBarEnabled(false);
        r12Var.setHorizontalScrollBarEnabled(false);
        r12Var.setItemAnimator(null);
        r12Var.setLayoutAnimation(null);
        jwb.l(r12Var, 21, lvb.A5, hvbVar);
        r12Var.z2 = true;
        r12Var.setOverScrollMode(2);
        n25 n25Var = this.e;
        jm0Var5.j = n25Var;
        jm0Var4.j = n25Var;
        k35 k35Var5 = k35Var2;
        t25 a4 = dh0.a(n25Var, f35Var2, h35Var, o12Var);
        this.c1 = a4;
        t25 c = dh0.c(this.e, f35Var2, h35Var, o12Var, pl.M(72.0f), pl.M(96.0f), pl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        hm0 c2 = jm0Var5.c(q12Var, x1e.g(hvbVar), false);
        c2.s(pl.M(28.0f));
        c2.r(pl.M(7.0f));
        q12Var.setBackground(c2);
        r12Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        r12Var.setClipToOutline(true);
        int M7 = pl.M(11.0f);
        float M8 = pl.M(28.0f);
        gj gjVar = ppc.a;
        r12Var.setOutlineProvider(new npc(M7, M8));
        r12Var.setImportantForAccessibility(1);
        q12Var.addView(r12Var, j0f.g());
        this.d.addView(q12Var, j0f.e(-1, 70, 81));
        r12Var.setOnItemClickListener(new l0(this, hvbVar, (byte) 8));
        r12Var.setOnItemLongClickListener(new y02(this, (byte) 2));
        final byte b5 = 0;
        vn vnVar = new vn(context, true, false, true);
        this.I2 = vnVar;
        vnVar.setVisibility(8);
        vnVar.setAlpha(0.0f);
        vnVar.setGravity(17);
        vnVar.setTypeface(pl.o());
        int M9 = pl.M(16.0f);
        vnVar.setPadding(M9, 0, M9, 0);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b5;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            ok5Var2.u(pl.U2(ag6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(vnVar, j0f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, j0f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = lvb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView, i7, hvbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b6;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            ok5Var2.u(pl.U2(ag6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        q12 q12Var2 = new q12(this, context, b6);
        this.M1 = q12Var2;
        s12 s12Var = new s12(this, context);
        this.L1 = s12Var;
        q12Var2.addView(s12Var, j0f.e(-1, -1, rt7.D1));
        hm0 c3 = jm0Var4.c(f22Var, x1e.n(hvbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c3.v(pl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        hm0 c4 = jm0Var5.c(s12Var, x1e.n(hvbVar), false);
        this.K1 = c4;
        c4.s(pl.M(22.0f));
        c4.r(pl.M(7.0f));
        s12Var.setPadding(pl.M(7.0f), pl.M(5.0f), pl.M(7.0f), pl.M(5.0f));
        q12Var2.setWillNotDraw(false);
        q12Var2.setVisibility(4);
        q12Var2.setAlpha(0.0f);
        this.d.addView(q12Var2, j0f.e(-1, -2, 83));
        q12Var2.setOnTouchListener(new d12((byte) 0));
        vn vnVar2 = new vn(context, false, false, false);
        this.A0 = vnVar2;
        vnVar2.setAllowCancel(true);
        vnVar2.setScaleProperty(0.6f);
        vnVar2.setVisibility(8);
        vnVar2.setTextSize(pl.M(15.0f));
        int i8 = lvb.y6;
        jwb.U(vnVar2, i8, hvbVar);
        vnVar2.setTypeface(pl.o());
        vnVar2.setGravity(17);
        s12Var.addView(vnVar2, j0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        pc pcVar = new pc(context);
        this.D0 = pcVar;
        imageView2.setImageDrawable(pcVar);
        imageView2.setScaleType(scaleType);
        int i9 = lvb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView2, i9, hvbVar, mode2);
        int i10 = lvb.i6;
        fg0 f05 = lvb.f0(lvb.v0(i10, this.a), 1, pl.M(16.0f));
        fwb M10 = jwb.M(i10);
        imageView2.setBackground(f05);
        jwb.j(imageView2, f05, null, M10, hvbVar);
        s12Var.addView(imageView2, j0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ws6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.L0 = kh7.s1(nic.t0).H0();
        t12 t12Var = new t12(this, context, f22Var, hvbVar);
        this.N1 = t12Var;
        t12Var.K = true;
        t12Var.setKeyboardHost(ghdVar);
        t12Var.setHint(ag6.M0(2131754447, "AddCaption"));
        t12Var.v();
        t12Var.getEditText().setLayoutParams(j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        t12Var.getEditText().addTextChangedListener(new u12(this, (byte) 0));
        s12Var.addView(t12Var, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        s12Var.setClipChildren(false);
        q12Var2.setClipChildren(false);
        t12Var.setClipChildren(false);
        p12Var.setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(10.0f), pl.M(10.0f));
        p12Var.setWillNotDraw(false);
        w12 w12Var = new w12(this, context, f22Var, hvbVar);
        this.Y1 = w12Var;
        w12Var.K = true;
        w12Var.setKeyboardHost(ghdVar);
        w12Var.getEditText().addTextChangedListener(new x12(this, eVar));
        w12Var.getEditText().setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        w12Var.getEditText().setLayoutParams(j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w12Var.getEditText().setTextSize(1, 17.0f);
        w12Var.getEmojiButton().setLayoutParams(j0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w12Var.setHint(ag6.M0(2131754447, "AddCaption"));
        p12Var.addView(w12Var, j0f.e(-1, -2, rt7.D1));
        p12Var.setAlpha(0.0f);
        p12Var.setVisibility(8);
        t12Var.addView(imageView, j0f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        hm0 c5 = jm0Var5.c(p12Var, x1e.n(hvbVar), false);
        c5.s(pl.M(22.0f));
        c5.r(pl.M(7.0f));
        p12Var.setBackground(c5);
        p12Var.setPadding(pl.M(11.0f), pl.M(9.0f), pl.M(11.0f), pl.M(9.0f));
        vn vnVar3 = new vn(context, false, false, false);
        this.B0 = vnVar3;
        vnVar3.setScaleProperty(0.6f);
        vnVar3.setVisibility(8);
        vnVar3.setTextSize(pl.M(15.0f));
        jwb.U(vnVar3, i8, hvbVar);
        vnVar3.setTypeface(pl.o());
        vnVar3.setGravity(17);
        vnVar3.setAllowCancel(true);
        p12Var.addView(vnVar3, j0f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        jwb.s(imageView3, lvb.Oe, hvbVar, mode);
        w12Var.addView(imageView3, j0f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b8;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            ok5Var2.u(pl.U2(ag6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        pc pcVar2 = new pc(context);
        this.F0 = pcVar2;
        imageView4.setImageDrawable(pcVar2);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i9, hvbVar, mode2);
        fg0 f06 = lvb.f0(lvb.v0(i10, this.a), 1, pl.M(16.0f));
        fwb M11 = jwb.M(i10);
        imageView4.setBackground(f06);
        jwb.j(imageView4, f06, null, M11, hvbVar);
        p12Var.addView(imageView4, j0f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ws6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var2 = w22Var.N1;
                        if (t12Var2 != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var2 = w22Var.Y1;
                        if (w12Var2 != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new fkc() { // from class: e12
                                @Override // fkc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var22 = w22Var2.Y1;
                                            w12Var22.setText(charSequence);
                                            w12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        q12 q12Var3 = new q12(this, context, b9);
        this.Q1 = q12Var3;
        q12Var3.setFocusable(true);
        q12Var3.setFocusableInTouchMode(true);
        q12Var3.setVisibility(4);
        q12Var3.setScaleX(0.2f);
        q12Var3.setScaleY(0.2f);
        q12Var3.setAlpha(0.0f);
        q12Var3.setClipChildren(false);
        q12Var3.setClipToPadding(false);
        this.d.addView(q12Var3, j0f.e(rt7.u1, 50, 85));
        y12 y12Var = new y12(this, hvbVar, context);
        this.R1 = y12Var;
        y12Var.setImportantForAccessibility(2);
        q12Var3.addView(y12Var, j0f.e(-1, -1, rt7.D1));
        y12Var.setTranslationX(this.w);
        int M12 = pl.M(52.0f);
        int M13 = pl.M(38.0f);
        y12Var.L = M12;
        y12Var.M = M13;
        float M14 = pl.M(7.0f);
        float M15 = pl.M(6.0f);
        y12Var.P = M14;
        y12Var.Q = M15;
        y12Var.t0 = true;
        final byte b10 = 3;
        y12Var.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b10;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            ok5Var2.u(pl.U2(ag6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        y12Var.setOnLongClickListener(new bn1(this, context, hvbVar, eVar, (byte) 1));
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        o12 o12Var2 = new o12(this, context, (byte) 1);
        o12Var2.setAlpha(0.0f);
        o12Var2.setScaleX(0.2f);
        o12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        n58 n58Var = new n58(context);
        this.T0 = n58Var;
        this.d.addView(n58Var, j0f.c(-1.0f, -1));
        mm0 mm0Var = new mm0(hvbVar);
        mm0Var.e = new y02(this, (byte) 4);
        mm0Var.c = new y02(this, (byte) 5);
        mm0Var.d = new y02(this, (byte) 6);
        mm0Var.b = new y02(this, (byte) 7);
        float O = pl.O(3.3333333f);
        float O2 = pl.O(0.6666667f);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(1.0f);
        float O4 = pl.O(0.6666667f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        aVar.T(jm0Var5, mm0Var, false);
        nsaVar.a0 = jm0Var5;
        nsaVar.b0 = mm0Var;
        nsaVar.B();
        nsaVar.setMenuGlassColorProvider(x1e.l(hvbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(jm0Var5, mm0Var);
        if (k35Var5 != null && k35Var4 != null) {
            i35 i35Var = new i35(k35Var5, k35Var4);
            jm0 jm0Var6 = new jm0(i35Var, k35Var4, h35Var);
            jm0Var6.k = true;
            int M16 = pl.M(48.0f);
            jm0Var6.d = M16;
            jm0Var6.e = M16;
            jm0Var6.j = this.e;
            nsaVar.B0 = jm0Var6;
            nsaVar.C0 = i35Var;
        }
        mh9Var.h(1L, false);
        this.e.i(this.d);
        n25 n25Var2 = this.e;
        n25Var2.a = new y02(this, (byte) 8);
        if (b25Var != null) {
            n25Var2.p = new y02(this, (byte) 9);
            vq vqVar = n25Var2.q;
            if (vqVar == null) {
                vqVar = new vq();
                vqVar.c = new float[64];
                vqVar.d = new float[64];
                i2 = -1;
                vqVar.b = -1;
                n25Var2.q = vqVar;
            } else {
                i2 = -1;
            }
            vqVar.b = i2;
        }
    }

    public static boolean I(k22 k22Var) {
        return (k22Var == null || k22Var.getImeMode() != 0 || k22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(k22 k22Var) {
        if (k22Var != null) {
            int i = jwb.b;
            Object tag = k22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                jwb.c0(k22Var, true);
                k22Var.i();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public static float j1(k22 k22Var) {
        return (k22Var == null || k22Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(yy yyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = yyVar.A.isEmpty();
        RectF rectF = yyVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        yyVar.B = Math.max(yyVar.B, f2);
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || bjc.D(user) || bjc.v(user) || bjc.z(user) || bjc.C(user.id) || bjc.B(user) || bjc.u(user) || user.id == 489000 || kh7.K2(user)) ? false : true;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            R();
            return;
        }
        if (i == 3) {
            Q();
            return;
        }
        if (i == 4) {
            Q();
            return;
        }
        if (i == 5) {
            Q();
            y12 y12Var = this.R1;
            if (y12Var != null) {
                y12Var.setEphemeralFactor(f);
                y12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            q52 q52Var = this.i2;
            if (q52Var != null && q52Var.e != f) {
                q52Var.e = f;
                q52Var.a();
            }
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.invalidate();
            }
        }
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        q22 q22Var = this.d3;
        if (q22Var == null || this.A2) {
            return;
        }
        boolean x = q22Var.x();
        this.A2 = true;
        pl.f3(new re7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), x ? 200L : 0L);
    }

    public final void B(k22 k22Var) {
        float j1 = j1(k22Var);
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        float f = this.z3;
        if (f == j1) {
            return;
        }
        if (this.o3.a == 0) {
            this.z3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new z02(this, (byte) 2));
        ofFloat.addListener(new ry(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        lvb.A1(p0, drawable);
        this.f4 = p0;
        N(p0);
        E(true);
        this.d.invalidate();
    }

    public final void C() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.v();
            }
            i++;
        }
        int i2 = this.N2;
        rt7.f(i2).n(this, rt7.V0);
        rt7.f(i2).n(this, rt7.b5);
        rt7.f(i2).n(this, rt7.k5);
        rt7.f(i2).n(this, rt7.H1);
        this.W0 = true;
        t12 t12Var = this.N1;
        if (t12Var != null) {
            t12Var.q();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.q();
        }
    }

    public final void D(yy yyVar) {
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.setTranslationY(yyVar.D - yyVar.f);
            View backButton = nsaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = yyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = yyVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            nsaVar.setForceSkipTouches(yyVar.l < 0.5f);
            if (nsaVar.getDoneButton() != null) {
                nsaVar.a0(1.0f - yyVar.l, m0() - pl.M(7.0f), pl.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (this.N || this.d == null || this.H1 == null) {
            return;
        }
        M0();
    }

    public final void E(boolean z) {
        k22 k22Var;
        CharSequence charSequence;
        p72 p72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            msa msaVar = nsaVar.c;
            q52 q52Var = this.i2;
            if (q52Var == null || (k22Var = this.H1) == null) {
                return;
            }
            k22 k22Var2 = this.I1;
            k22 k22Var3 = (k22Var2 == null || q52Var.d != 0.0f) ? k22Var : k22Var2;
            r22 headerSpec = k22Var3.getHeaderSpec();
            k22 k22Var4 = this.j4;
            boolean z2 = k22Var3 != k22Var4 && (k22Var4 == null || (p72Var = this.w1) == null || !((k22Var3 == (chatAttachAlertPhotoLayout = this.p1) && k22Var4 == p72Var) || (k22Var3 == p72Var && k22Var4 == chatAttachAlertPhotoLayout)));
            if (q52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !k22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            k22 k22Var5 = this.j4;
            if (k22Var5 != k22Var3) {
                this.j4 = k22Var3;
                if (k22Var5 != null) {
                    k22Var5.z(false);
                }
                k22Var3.z(true);
            }
            boolean z3 = q52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || nsaVar.getAlpha() <= 0.0f) {
                    nsaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (nsaVar.N()) {
                        msaVar.h = b;
                        msaVar.e(charSequence, z5, 150L, j63.h);
                        msaVar.a(0);
                    } else {
                        nsaVar.setTitle(charSequence);
                        nsaVar.e0(b, msaVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                nsaVar.e0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    nsaVar.setBackButtonImage(i);
                } else {
                    nsaVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (nsaVar.getDoneButton() == null) {
                    nsaVar.C(40, ag6.M0(2131751710, null), psa.b, osa.b);
                    nsaVar.a0(1.0f - this.f3.l, m0() - pl.M(7.0f), pl.M(7.0f));
                }
                nsaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                qsa qsaVar = nsaVar.n;
                if (qsaVar != null) {
                    nsaVar.removeView(qsaVar);
                    nsaVar.n = null;
                    nsaVar.r();
                    nsaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && k22Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : bjc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = ag6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ag6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = ag6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(ag6.M0(2131747505, "OK"), new qe((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        xq8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            s22 s22Var = this.o3;
            if (i == s22Var.a && round == s22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                q12 q12Var = this.B2;
                view.offsetTopAndBottom((view == q12Var ? s22Var.b : s22Var.a) - (view == q12Var ? round : i));
            }
            s22Var.a = i;
            s22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                this.g3 = true;
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.L();
            }
            i++;
        }
    }

    public final void G() {
        pl.q3(this, 0, false, null);
        pl.k3(this, ((double) pl.B(p0())) > 0.721d);
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        p22 p22Var = this.E2;
        if (p22Var != null) {
            p22Var.f();
        }
    }

    public final void H() {
        t25 t25Var;
        s62 s62Var;
        int i;
        yy yyVar = this.f3;
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.setRowHeight(yyVar.C);
        }
        o12 o12Var = this.e1;
        if (o12Var != null && (t25Var = this.c1) != null) {
            int left = o12Var.getLeft();
            int top = o12Var.getTop();
            int i2 = yyVar.h;
            int max = (int) Math.max(yyVar.u, 0.0f);
            int i3 = yyVar.i;
            int ceil = (int) Math.ceil(yyVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            t25Var.setBounds(rect);
            t25Var.setAlpha((int) (yyVar.F * 255.0f));
            rect.set(yyVar.h, (int) Math.floor(yyVar.G), yyVar.i, yyVar.e);
            rect.offset(i4, i5);
            t25 t25Var2 = this.d1;
            t25Var2.setBounds(rect);
            t25Var2.setAlpha((int) (yyVar.H * 255.0f));
            o12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (s62Var = chatAttachAlertPhotoLayout.Q) != null && s62Var.getFastScroll() != null && s62Var.getFastScroll().i0 != (i = ((int) (yyVar.E - yyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                s62Var.getFastScroll().i0 = i;
                if (s62Var.e1 != null && s62Var.getMeasuredHeight() != 0) {
                    s62Var.p1();
                    s62Var.o1(s62Var.getTop());
                    s62Var.e1.invalidate();
                }
            }
        }
        D(yyVar);
        p12 p12Var = this.X1;
        if (p12Var != null && p12Var.getVisibility() == 0) {
            u1();
        }
        if (yyVar.m && this.I1 != null) {
            k22 k22Var = this.H1;
            float f = yyVar.u - yyVar.q;
            if (k22Var.getTranslationY() != f) {
                k22Var.setTranslationY(f);
                k22Var.t();
            }
            k22 k22Var2 = this.I1;
            float f2 = yyVar.u - yyVar.k[1];
            if (k22Var2.getTranslationY() != f2) {
                k22Var2.setTranslationY(f2);
                k22Var2.t();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            k22 k22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (k22Var3 != null) {
                k22Var3.R(yyVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        e97 e97Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (e97Var != null && e97Var.q5() && !ne2.z(i, 24, e97.B0(this.L2.k)) && (eVar instanceof bw1)) {
            bw1 bw1Var = (bw1) eVar;
            qb7 qb7Var = bw1Var.y5;
            if (qb7Var == null) {
                qb7Var = qb7.b(this.L2.k.suggested_post);
            }
            if (!o4b.R(i, qb7Var.a)) {
                bw1Var.wc(qb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            pl.B3(this.A0);
            pl.B3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (kh7.s1(i).N3() || kh7.s1(i).n4.s1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof bw1)) {
            bw1 bw1Var2 = (bw1) eVar;
            if (bw1Var2.W7()) {
                ghd I = rj.I(getContext(), bw1Var2.a(), new y02(this, (byte) 13), this.a);
                this.n1 = I != null ? (ly0) I.a : null;
                return;
            }
        }
        k22 k22Var = this.H1;
        if (k22Var == this.p1 || k22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (k22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !L()) {
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : null;
                if (parentActivity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
                return;
            }
            return;
        }
        if (i == 6 && pl.J1(eVar)) {
            if (this.u1 == null) {
                c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = c62Var;
                this.F1[5] = c62Var;
                a62 a62Var = this.v4;
                if (a62Var != null) {
                    c62Var.setDelegate(a62Var);
                } else if (eVar instanceof bw1) {
                    c62Var.setDelegate(new y02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        hvb hvbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(3, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            g32 g32Var = new g32(this, hvbVar, getContext());
            this.r1 = g32Var;
            this.F1[3] = g32Var;
            g32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new y02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            g32 g32Var2 = this.r1;
            if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            g32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final void K() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z = this.U2;
        hvb hvbVar = this.a;
        if (!z) {
            k92 k92Var = new k92(5, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        if (this.q1 == null) {
            j42 j42Var = new j42(this, hvbVar, getContext());
            this.q1 = j42Var;
            this.F1[2] = j42Var;
            j42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new d22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || ne2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof bw1) && ((bw1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        hvb hvbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(4, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            c52 c52Var = new c52(this.O0 ? 2 : 0, this, hvbVar, getContext());
            this.v1 = c52Var;
            this.F1[4] = c52Var;
            c52Var.setDelegate(new e22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof bw1) {
                TLRPC.Chat chat = ((bw1) eVar).e;
                c52 c52Var2 = this.v1;
                if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                c52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                c52 c52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                c52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        c52 c52Var4 = this.v1;
        c52Var4.r0 = this.O0;
        if (z) {
            d1(c52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof bw1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((bw1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && I(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, rt7.Y3, j63.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            k22 k22Var = this.I1;
            if (k22Var == null) {
                k22Var = this.H1;
            }
            if ((k22Var instanceof r32) && (customActionBarColorKey = ((r32) k22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = lvb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        h35 h35Var = this.J4;
        if (h35Var.b != i) {
            h35Var.a(i);
            o1();
            o12 o12Var = this.e1;
            if (o12Var != null) {
                o12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = pl.M(configuration.screenWidthDp);
            i2 = pl.M(configuration.screenHeightDp);
        }
        return pl.M(Math.min(i, i2) >= pl.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        r12 r12Var = this.C2;
        if (r12Var == null) {
            return;
        }
        int childCount = r12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            r12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? lvb.Yg : lvb.j5;
        dy0 dy0Var = this.v2;
        hvb hvbVar = this.a;
        jwb.X(dy0Var, i3, hvbVar);
        int v0 = lvb.v0(z ? lvb.Yg : lvb.j5, hvbVar);
        boolean z2 = (this.X3 && v0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = v0;
        s7 s7Var = this.q2;
        if (z2) {
            s7Var.setIconColor(v0);
        }
        lvb.A1(lvb.v0(z ? lvb.Zg : lvb.I5, hvbVar), s7Var.getBackground());
        int i4 = lvb.E8;
        s7Var.O(lvb.v0(i4, hvbVar), false);
        s7Var.O(lvb.v0(i4, hvbVar), true);
        s7Var.I(lvb.v0(lvb.G8, hvbVar));
        s7 s7Var2 = this.s2;
        if (s7Var2 != null && z2) {
            s7Var2.setIconColor(v0);
        }
        s7 s7Var3 = this.u2;
        if (s7Var3 != null) {
            if (z2) {
                s7Var3.setIconColor(v0);
            }
            lvb.A1(lvb.v0(z ? lvb.Zg : lvb.I5, hvbVar), s7Var3.getBackground());
        }
        t12 t12Var = this.N1;
        hvb hvbVar2 = t12Var.M;
        iw3 iw3Var = t12Var.a;
        int i5 = t12Var.L;
        if (i5 == 0) {
            iw3Var.setHintTextColor(lvb.v0(lvb.H6, hvbVar2));
            int i6 = lvb.G6;
            iw3Var.setCursorColor(lvb.v0(i6, hvbVar2));
            iw3Var.setTextColor(lvb.v0(i6, hvbVar2));
        } else if (i5 == 2 || i5 == 3) {
            iw3Var.setHintTextColor(-1929379841);
            iw3Var.setTextColor(-1);
            iw3Var.setCursorColor(-1);
            iw3Var.setHandlesColor(-1);
            iw3Var.setHighlightColor(822083583);
            iw3Var.E = -1;
        } else {
            iw3Var.setHintTextColor(lvb.v0(lvb.t5, hvbVar2));
            iw3Var.setTextColor(lvb.v0(lvb.j5, hvbVar2));
        }
        t12Var.c.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.Oe, hvbVar2), PorterDuff.Mode.MULTIPLY));
        jw3 jw3Var = t12Var.d;
        if (jw3Var != null) {
            jw3Var.updateColors();
        }
        jwb.l(r12Var, 21, lvb.A5, hvbVar);
        int i7 = z ? lvb.Yg : lvb.j5;
        a aVar = this.g2;
        jwb.l(aVar, 1, i7, hvbVar);
        jwb.l(aVar, 3, z ? lvb.Zg : lvb.I5, hvbVar);
        jwb.l(aVar, 5, z ? lvb.Yg : lvb.j5, hvbVar);
        v1();
        int p0 = p0();
        lvb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                G();
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (e97.d3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof bw1)) {
            return;
        }
        bw1 bw1Var = (bw1) eVar;
        pw3 pw3Var = this.h1 ? this.Y1 : this.N1;
        String obj = pw3Var != null ? pw3Var.getText().toString() : null;
        if (this.L2 == null) {
            k22 k22Var = this.H1;
            z2 = true;
            if (k22Var != null) {
            }
            if (q64.g(this.N2).e(obj, bw1Var.w8) <= 0) {
                e97 e97Var = bw1Var.F5;
                if (e97Var != null) {
                }
            }
            this.x0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.x0.a(z2, z);
        if (z2) {
        }
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        f22 f22Var = this.d;
        if (f22Var != null) {
            f22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof axa) {
                ((axa) obj).d();
            }
        }
        K();
        k22 k22Var = this.j4;
        this.j4 = null;
        if (k22Var != null) {
            k22Var.z(false);
        }
        S();
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.v(false);
        }
        this.q1 = null;
        this.y1 = null;
        this.r1 = null;
        this.s1 = null;
        this.t1 = null;
        this.u1 = null;
        this.v1 = null;
        this.C1 = null;
        this.A1 = null;
        this.z1 = null;
        this.B1 = null;
        this.x1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.G1;
            if (i >= longSparseArray.size()) {
                break;
            }
            r32 r32Var = (r32) longSparseArray.valueAt(i);
            if (r32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(r32Var)) {
                    arrayList.add(r32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i2 >= k22VarArr.length) {
                break;
            }
            k22 k22Var2 = k22VarArr[i2];
            if (k22Var2 != null) {
                k22Var2.v();
                this.d.removeView(k22VarArr[i2]);
                k22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.D1) {
            this.D1 = false;
            this.E1 = 0.0f;
            e eVar = this.k1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = zoc.a;
            poc.c(fragmentView);
        }
    }

    public final void Q() {
        at4.d(this.O1, wub.C(this.v0.e, this.w0.e, kte.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        f22 f22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        s22 s22Var = this.o3;
        s22Var.a = 0;
        s22Var.b = 0;
        s22Var.c = 0;
        s22Var.d = 0;
        s22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.G();
        }
        this.v3 = false;
        k22 k22Var2 = this.H1;
        if (k22Var2 != null) {
            k22Var2.E();
        }
        k22 k22Var3 = this.I1;
        if (k22Var3 != null && k22Var3 != this.H1) {
            k22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (f22Var = this.d) != null) {
            f22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        t12 t12Var = this.N1;
        if (t12Var != null && this.G4 != null) {
            l1();
        }
        if (t12Var != null) {
            t12Var.s(false);
            t12Var.e();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.s(false);
            w12Var.e();
        }
    }

    public final void R() {
        y12 y12Var = this.R1;
        q12 q12Var = this.Q1;
        p12 p12Var = this.X1;
        if (p12Var == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() == 0.0f) {
            q12Var.setTranslationY(0.0f);
            y12Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(pl.T1(-1.0f, 1.0f, f));
        y12Var.setAlpha(abs * abs * abs * abs);
        q12Var.setTranslationY(pl.T1(0.0f, ((p12Var.getTranslationY() + p12Var.getTop()) - q12Var.getTop()) + pl.M(8.0f), j63.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            bw1 bw1Var = (bw1) eVar;
            TLRPC.Chat chat = bw1Var.e;
            if (bw1Var.h() != null || ((ne2.T(chat) && chat.megagroup) || !ne2.T(chat))) {
                kh7.s1(this.N2).Z3.edit().putBoolean("silent_" + bw1Var.a(), !z).commit();
            }
        }
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.u0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        k22 k22Var = this.H1;
        return rj.Y(this.N2, k0, f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 1), new fkc() { // from class: j12
            @Override // fkc
            public final void a(Object obj) {
                w22 w22Var = w22.this;
                w22Var.M2 = true;
                w22Var.d3.u0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        nsa nsaVar = this.h2;
        if (nsaVar == null || !nsaVar.N) {
            return;
        }
        nsaVar.w(true);
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        ql1 ql1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(ql1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(ql1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void T() {
        float f;
        int i;
        boolean z;
        float f2;
        p12 p12Var;
        ?? r5;
        s12 s12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        yy yyVar = this.f3;
        yyVar.K = 0;
        RectF rectF = yyVar.A;
        RectF rectF2 = yyVar.y;
        int[] iArr = yyVar.b;
        float[] fArr = yyVar.k;
        yyVar.C = N0();
        uy uyVar = this.b;
        yyVar.a(uyVar.getWidth());
        yyVar.c = uyVar.getHeight();
        yyVar.d = this.d.getWidth();
        yyVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        yyVar.f = z2 ? 0 : this.T.c;
        yyVar.g = this.T.e;
        int i2 = this.w;
        yyVar.h = i2;
        yyVar.i = this.d.getWidth() - i2;
        yyVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (yyVar.f + iArr[i3]) - yyVar.j;
        }
        k22 k22Var = this.I1;
        boolean z3 = k22Var != null && ((this.H1 instanceof p72) || (k22Var instanceof p72));
        yyVar.r = z3;
        yyVar.s = z3 ? this.i1 : 0.0f;
        q52 q52Var = this.i2;
        yyVar.l = q52Var != null ? q52Var.d : 0.0f;
        yyVar.a(this.g4);
        if (yyVar.m) {
            float f3 = yyVar.p;
            f = (pl.M(78.0f) * yyVar.o) + tg4.A(fArr[1], f3, yyVar.n, f3);
        } else if (yyVar.r) {
            float f4 = fArr[0];
            f = tg4.A(fArr[1], f4, yyVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = yyVar.l;
        yyVar.u = tg4.A(0.0f, max, f5, max) - yyVar.t;
        yyVar.v = 1.0f - f5;
        int i4 = this.f4;
        yyVar.w = i4;
        yyVar.x = Color.alpha(i4) == 255 && !z2;
        int M = pl.M(7.0f);
        rectF2.setEmpty();
        yyVar.z = 0.0f;
        p12 p12Var2 = this.X1;
        if (p12Var2 == null || p12Var2.getVisibility() != 0 || p12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(yyVar) + p12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(p12Var2.getX() + f6, s0 + f6, (p12Var2.getX() + p12Var2.getWidth()) - f6, (s0 + p12Var2.getHeight()) - f6);
            yyVar.z = p12Var2.getAlpha();
        }
        rectF.setEmpty();
        yyVar.B = 0.0f;
        q12 q12Var = this.B2;
        if (q12Var != null) {
            p12Var = p12Var2;
            z(yyVar, q12Var, q12Var.getY(), M, M, q12Var.getAlpha());
        } else {
            p12Var = p12Var2;
        }
        q12 q12Var2 = this.M1;
        if (q12Var2 != null && (s12Var = this.L1) != null && s12Var.getAlpha() > 0.0f) {
            z(yyVar, q12Var2, q12Var2.getY(), M + s12Var.getTop() + ((int) this.Z2), 0, q12Var2.getAlpha() * s12Var.getAlpha());
        }
        q12 q12Var3 = this.Q1;
        if (q12Var3 != null) {
            float f7 = (p12Var == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                z(yyVar, q12Var3, q12Var3.getTop(), 0, 0, (f2 - f7) * q12Var3.getAlpha());
            }
        }
        vn vnVar = this.I2;
        if (vnVar != null) {
            int i5 = i;
            z(yyVar, vnVar, vnVar.getY(), i5 == true ? 1 : 0, i, vnVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        yyVar.a((int) this.a0);
        yyVar.D = Math.max(yyVar.f, yyVar.u - pl.M(f2));
        k22 k22Var2 = this.I1;
        if (k22Var2 == null || q52Var == null || q52Var.d != 0.0f) {
            k22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        k22 k22Var3 = this.I1;
        if (k22Var3 != null) {
            f8 = tg4.A(k22Var3.k() ? 0.0f : f2, f8, yyVar.m ? yyVar.n : yyVar.r ? yyVar.s : f2, f8);
        }
        float M2 = pl.M(6.0f) + N0() + yyVar.f;
        if (!rectF2.isEmpty()) {
            M2 = tg4.A(rectF2.bottom + pl.M(5.33f), M2, yyVar.z, M2);
        }
        yyVar.E = M2;
        yyVar.F = (k22Var2.l() || q52Var == null || !q52Var.h || !q52Var.g) ? 0.0f : q52Var.d;
        yyVar.G = rectF.isEmpty() ? yyVar.e : rectF.top - pl.M(9.0f);
        yyVar.H = yyVar.B * f8;
        k22 k22Var4 = this.H1;
        k22 k22Var5 = this.I1;
        yyVar.a(iArr[r5]);
        yyVar.a(iArr[z]);
        yyVar.a(yyVar.c);
        yyVar.a(yyVar.d);
        yyVar.a(yyVar.e);
        yyVar.a(yyVar.f);
        yyVar.a(yyVar.g);
        yyVar.a(yyVar.h);
        yyVar.a(yyVar.i);
        yyVar.a(yyVar.j);
        yyVar.a(fArr[r5]);
        yyVar.a(fArr[z]);
        yyVar.a(yyVar.l);
        yyVar.a(yyVar.m ? f2 : 0.0f);
        yyVar.a(yyVar.n);
        yyVar.a(yyVar.o);
        yyVar.a(yyVar.p);
        yyVar.a(yyVar.q);
        yyVar.a(yyVar.r ? f2 : 0.0f);
        yyVar.a(yyVar.s);
        yyVar.a(yyVar.t);
        yyVar.a(yyVar.u);
        yyVar.a(yyVar.v);
        yyVar.a(yyVar.w >>> 16);
        yyVar.a(yyVar.w & 65535);
        yyVar.a(yyVar.x ? f2 : 0.0f);
        yyVar.a(rectF2.left);
        yyVar.a(rectF2.top);
        yyVar.a(rectF2.right);
        yyVar.a(rectF2.bottom);
        yyVar.a(yyVar.z);
        yyVar.a(rectF.left);
        yyVar.a(rectF.top);
        yyVar.a(rectF.right);
        yyVar.a(rectF.bottom);
        yyVar.a(yyVar.B);
        yyVar.a(yyVar.C);
        yyVar.a(yyVar.D);
        yyVar.a(yyVar.E);
        yyVar.a(yyVar.F);
        yyVar.a(yyVar.G);
        yyVar.a(yyVar.H);
        boolean z4 = (k22Var4 == yyVar.M && k22Var5 == yyVar.N && yyVar.K == yyVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= yyVar.K) {
                    break;
                }
                if (Float.compare(yyVar.I[i6], yyVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = yyVar.J;
        yyVar.J = yyVar.I;
        yyVar.I = fArr2;
        yyVar.L = yyVar.K;
        yyVar.M = k22Var4;
        yyVar.N = k22Var5;
        if (z4) {
            yyVar.a++;
            this.c4 = z;
            try {
                H();
            } finally {
                this.c4 = r5;
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        this.s0.a(z, z2);
        pw3 j0 = j0();
        this.h1 = z;
        pw3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        k22 k22Var = this.H1;
        final boolean z4 = this.h1 && (k22Var == this.p1 || k22Var == this.w1);
        p12 p12Var = this.X1;
        s12 s12Var = this.L1;
        if (z2) {
            p12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = p12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setUpdateListener(new z02(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: a12
                public final /* synthetic */ w22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    w22 w22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                w22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
            s12Var.setVisibility(0);
            s12Var.animate().translationY((z4 || !z3) ? s12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var).setUpdateListener(new z02(this, r3)).withEndAction(new Runnable(this) { // from class: a12
                public final /* synthetic */ w22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    w22 w22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                w22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            p12Var.setVisibility((z4 && z3) ? 0 : 8);
            p12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            s12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            s12Var.setTranslationY((z4 || !z3) ? s12Var.getMeasuredHeight() : 0.0f);
            s12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(pm.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        pl.e3(new tr0(this, b));
    }

    public final void U() {
        mc1 mc1Var = new mc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = mc1Var;
        mc1Var.p(new p35(this));
        f22 f22Var = this.d;
        f22Var.addView(this.G4, f22Var.indexOfChild(this.M1), j0f.e(-1, -1, 83));
        mc1 mc1Var2 = this.G4;
        mc1Var2.getAdapter().c = false;
        mc1Var2.getAdapter().d = false;
        mc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            mc1Var2.getAdapter().n0 = false;
            bw1 bw1Var = (bw1) eVar;
            a67 adapter = mc1Var2.getAdapter();
            bw1Var.h();
            TLRPC.Chat chat = bw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            mc1Var2.getAdapter().V(bw1Var.s8);
            mc1Var2.getAdapter().f0 = bw1Var.e != null;
        } else {
            mc1Var2.getAdapter().n0 = true;
            mc1Var2.getAdapter().V(null);
            mc1Var2.getAdapter().f0 = false;
        }
        mc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, e97 e97Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (e97Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == e97Var && this.K2 == i) {
            return;
        }
        this.L2 = e97Var;
        if (e97Var != null && e97Var.A2()) {
            i = this.L2.J3() ? 2 : this.L2.V2() ? 1 : 0;
        }
        this.K2 = i;
        if (this.L2 != null) {
            this.W2 = 1;
            this.X2 = false;
        } else {
            this.W2 = -1;
            this.X2 = true;
        }
        this.E2.f();
        m1(0);
    }

    public final void V() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r32 r32Var = (r32) arrayList.get(size);
            if ((r32Var != this.H1 || this.N) && r32Var != this.I1) {
                arrayList.remove(size);
                r32Var.v();
                ViewParent parent = r32Var.getParent();
                f22 f22Var = this.d;
                if (parent == f22Var) {
                    f22Var.removeView(r32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        p52 p52Var = this.C1;
        if (p52Var != null) {
            p52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        f22 f22Var;
        dn0 dn0Var = this.h4;
        if (dn0Var.f == z) {
            ta4 ta4Var = dn0Var.h;
            if (ta4Var != null && ta4Var.h) {
                return;
            }
            if (dn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (f22Var = this.d) != null && f22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            dn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        qd qdVar = this.E4;
        if (qdVar != null) {
            this.E4 = null;
            qdVar.dismiss();
        }
        o82 o82Var = this.s1;
        if (o82Var != null) {
            qd qdVar2 = o82Var.x1;
            if (qdVar2 != null) {
                o82Var.x1 = null;
                qdVar2.dismiss();
            }
            e51 e51Var = o82Var.w1;
            if (e51Var != null && e51Var.isShowing()) {
                e51Var.X();
                e51Var.C0();
            }
        }
        o82 o82Var2 = this.t1;
        if (o82Var2 != null) {
            qd qdVar3 = o82Var2.x1;
            if (qdVar3 != null) {
                o82Var2.x1 = null;
                qdVar3.dismiss();
            }
            e51 e51Var2 = o82Var2.w1;
            if (e51Var2 != null && e51Var2.isShowing()) {
                e51Var2.X();
                e51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        qy1 qy1Var = this.m1;
        if (qy1Var != null) {
            this.m1 = null;
            qy1Var.f(false);
        }
        ly0 ly0Var = this.n1;
        if (ly0Var != null) {
            this.n1 = null;
            if (ly0Var.isShowing()) {
                ly0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        t12 t12Var = this.N1;
        if (t12Var != null) {
            pl.v1(t12Var.getEditText());
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            pl.v1(w12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                pl.r(p1Var);
                this.O = null;
            }
            this.P = false;
            c();
            if (!this.N) {
                this.N = true;
                DialogInterface.OnDismissListener onDismissListener = this.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.B4 = true;
            try {
                d();
            } finally {
                this.B4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.v0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(int i) {
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            f22 f22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) View.TRANSLATION_Y, pl.M(10.0f) + (f22Var != null ? f22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, go.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(j63.g);
            this.y.addListener(new ry(this, b));
            rt7.e().k(rt7.l1, 512);
            this.y.start();
        }
        this.H1.x(i);
    }

    public final void Y0(String str) {
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.b2 = false;
        this.Q2 = false;
        this.B2.setVisibility(8);
        this.v2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            w22 w22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (w22Var.Z1 == 0 || w22Var.G0) ? false : true;
        }
    }

    public final void Z(k22 k22Var) {
        p72 p72Var = this.w1;
        if (k22Var == p72Var) {
            p72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = p72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                p72Var.d0 = null;
            }
            p72Var.O.setAlpha(0.0f);
            p72Var.V = null;
            o72 o72Var = p72Var.M;
            ArrayList arrayList = o72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    m72 m72Var = (m72) arrayList2.get(i2);
                    rwa rwaVar = m72Var.s;
                    if (rwaVar != null) {
                        rwaVar.b(m72Var.O.z);
                        m72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            o72Var.c.clear();
            o72Var.h = new ArrayList();
            o72Var.d = new HashMap();
            o72Var.requestLayout();
            p72Var.f0();
        }
        k22Var.setVisibility(8);
        if (k22Var != this.p1) {
            ViewParent parent = k22Var.getParent();
            f22 f22Var = this.d;
            if (parent == f22Var) {
                f22Var.removeView(k22Var);
            }
        }
        k22Var.B();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z) {
        boolean z2;
        byte b = 1;
        byte b2 = 0;
        if (z) {
            e eVar = this.k1;
            if ((eVar instanceof bw1) && !((bw1) eVar).y()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        kh7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    j63 j63Var = j63.h;
                    scaleY.setInterpolator(j63Var).setDuration(420L).withEndAction(new g12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(j63Var).setDuration(420L).withEndAction(new g12(this, z2, b)).start();
                    if (z2) {
                        pc pcVar = this.D0;
                        Objects.requireNonNull(pcVar);
                        imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
                        pc pcVar2 = this.F0;
                        Objects.requireNonNull(pcVar2);
                        imageView2.postDelayed(new oc(pcVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.A4 == z2) {
        }
    }

    @Override // gy0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        pl.i2(ag6.M0(2131754917, "AccDescrAttachButton"));
        if (this.Q2 || this.P2) {
            return;
        }
        L();
    }

    public final void a0(int i) {
        this.b2 = true;
        this.B2.setVisibility(0);
        this.I0 = true;
        this.J0 = i;
        this.Z1 = (byte) 0;
        this.G0 = false;
        this.H0 = false;
        this.K0 = null;
        s7 s7Var = this.w2;
        if (s7Var != null) {
            this.v2.setTranslationY(0.0f);
            s7Var.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        boolean z3;
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.G1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((r32) longSparseArray.get(j)).getStartCommand())) {
            r32 r32Var = (r32) longSparseArray.get(j);
            if (r32Var.S) {
                r32Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((r32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((k22) longSparseArray.get(j), -j, z2);
                if (z) {
                    r32 r32Var2 = (r32) longSparseArray.get(j);
                    TLRPC.User X1 = kh7.s1(r32Var2.Q).X1(Long.valueOf(r32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(r32Var2.Q).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            tL_attachMenuBot = null;
                            break;
                        }
                        TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
                        i++;
                        tL_attachMenuBot = tL_attachMenuBot2;
                        if (tL_attachMenuBot.bot_id == r32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        pl.f3(new fz1(r32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? ag6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753123, X1.first_name) : ag6.a0("BotAttachMenuShortcatAddedSide", null, 2131753122, X1.first_name) : ag6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753124, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            r32 r32Var3 = new r32(this, this.a, getContext());
            r32 r32Var4 = (r32) longSparseArray.get(j);
            if (r32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(r32Var4)) {
                    arrayList2.add(r32Var4);
                }
            }
            longSparseArray.put(j, r32Var3);
            ((r32) longSparseArray.get(j)).setDelegate(new v12(this, r32Var3, str, j));
            bw1 bw1Var = (bw1) eVar;
            e97 replyingMessageObject = bw1Var.a0.getReplyingMessageObject();
            r32 r32Var5 = (r32) longSparseArray.get(j);
            long a = bw1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = bw1Var.j7();
            nx0 nx0Var = r32Var5.J;
            int i3 = this.N2;
            r32Var5.Q = i3;
            r32Var5.M = a;
            r32Var5.L = j;
            r32Var5.O = i2;
            r32Var5.P = j7;
            r32Var5.R = str;
            b8 b8Var = r32Var5.a0;
            if (b8Var != null) {
                sw6.d0(i3);
                b8Var.setVisibility(0);
            }
            z3 = true;
            nx0Var.setBotUser(kh7.s1(i3).X1(Long.valueOf(j)));
            nx0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = kh7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = kh7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = kh7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = kh7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                kea.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (j7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = kh7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = kh7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = vx0.u(r32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new j32(r32Var5, i3, b));
            rt7.f(i3).b(r32Var5, rt7.B1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // gy0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = ag6.M0(2131752079, null);
        dy0 dy0Var = this.v2;
        dy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        s7 s7Var = this.w2;
        if (s7Var != null) {
            dy0Var.setTranslationY(-pl.M(8.0f));
            s7Var.setVisibility(0);
            s7Var.setClickable(true);
            s7Var.setAlpha(1.0f);
            s7Var.setScaleX(1.0f);
            s7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof bw1) && ne2.V(((bw1) eVar).e)) {
            new c41(this.y2, this.a).f(kh7.s1(this.N2).n4.s1.f(), new fz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // xy
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            axa axaVar = this.R3;
            if (axaVar != null) {
                axaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(r22 r22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            r22Var.c = ag6.M0(2131753943, null);
            r22Var.d = new tr0(this, b2);
            r22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            dy0 dy0Var = this.v2;
            r22Var.c = dy0Var != null ? dy0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                r22Var.d = new tr0(this, b);
                r22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        r22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                r22Var.h = z2;
                r22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        r22Var.h = z2;
        r22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        t12 t12Var;
        float f;
        int i;
        k22 k22Var;
        this.t0.a(z, true);
        q12 q12Var = this.M1;
        if (z == (q12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        q12Var.setTag(z ? 1 : null);
        t12 t12Var2 = this.N1;
        if (t12Var2.getEditText().isFocused()) {
            j(t12Var2.getEditText());
        }
        t12Var2.m(true);
        this.Y1.m(true);
        q52 q52Var = this.i2;
        q12 q12Var2 = this.B2;
        q12 q12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                q12Var.setVisibility(0);
            }
            q12Var3.setVisibility(0);
        } else if (this.b2 && !q52Var.f) {
            q12Var2.setVisibility(0);
        }
        k22 k22Var2 = this.H1;
        boolean z3 = (k22Var2 == this.p1 || k22Var2 == this.w1) && this.h1;
        p12 p12Var = this.X1;
        s12 s12Var = this.L1;
        y12 y12Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                p12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                t12Var = t12Var2;
            } else {
                s12Var.setVisibility(0);
                t12Var = t12Var2;
                arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(p12Var, (Property<p12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(y12Var, (Property<y12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(y12Var, (Property<y12, Float>) property3, z ? 1.0f : 0.2f));
            if (q52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) View.TRANSLATION_Y, z ? 0.0f : pl.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, (Property<q12, Float>) View.TRANSLATION_Y, z ? pl.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, (Property<q12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new z02(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            t12Var = t12Var2;
            q12Var.setAlpha(z ? 1.0f : 0.0f);
            s12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                s12Var.setVisibility(0);
                f = 0.0f;
                s12Var.setTranslationY(0.0f);
            }
            q12Var3.setScaleX(z ? 1.0f : 0.2f);
            q12Var3.setScaleY(z ? 1.0f : 0.2f);
            q12Var3.setAlpha(z ? 1.0f : f);
            p12Var.setVisibility((z && z3) ? i : 8);
            p12Var.setAlpha((z && z3) ? 1.0f : f);
            y12Var.setScaleX(z ? 1.0f : 0.2f);
            y12Var.setScaleY(z ? 1.0f : 0.2f);
            if (q52Var.f) {
                q12Var.setTranslationY(z ? f : pl.M(48.0f));
            } else if (this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                q12Var2.setTranslationY(z ? pl.M(84.0f) : f);
            }
            if (!z) {
                q12Var.setVisibility(4);
                q12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        y12Var.g(i, z2);
        y12Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : kh7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
        int max = Math.max(pl.M(48.0f), y12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            t12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // xy
    public void d() {
        q22 q22Var = this.d3;
        if (q22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            q22Var.o(p1Var);
        }
    }

    public final void d0() {
        k22 k22Var;
        if (this.E == 1) {
            yy yyVar = this.f3;
            float f = yyVar.t;
            axa axaVar = this.R3;
            if (axaVar != null) {
                this.R3 = null;
                axaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            c22 c22Var = this.Q3;
            c22Var.getClass();
            c22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            no1 no1Var = this.T3;
            this.T3 = null;
            if (no1Var != null) {
                no1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (k22Var = this.H1) == null) {
                yyVar.t = 0.0f;
                k22 k22Var2 = this.H1;
                if (k22Var2 != null) {
                    k22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new tk(this, k22Var, (byte) 7));
            ofFloat.addListener(new v5(this, k22Var, (byte) 14));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(j63.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(k22 k22Var) {
        long j = this.f2;
        k92 k92Var = this.U0;
        if (k22Var == k92Var) {
            j = k92Var.L;
        } else if (k22Var == this.p1) {
            j = 1;
        } else if (k22Var == this.r1) {
            j = 3;
        } else if (k22Var == this.v1) {
            j = 4;
        } else if (k22Var == this.q1) {
            j = 5;
        } else if (k22Var == this.u1) {
            j = 6;
        } else if (k22Var == this.s1) {
            j = 9;
        } else if (k22Var == this.x1) {
            j = 10;
        } else if (k22Var == this.y1) {
            j = 11;
        } else if (k22Var == this.t1) {
            j = 12;
        } else if (k22Var == this.z1) {
            j = 14;
        } else if (k22Var == this.A1) {
            j = 13;
        } else if (k22Var == this.B1) {
            j = 16;
        } else if (k22Var == this.C1) {
            j = 17;
        }
        e1(k22Var, j, true);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.V0 && i != rt7.b5 && i != rt7.H1) {
            if (i == rt7.k5) {
                this.L0 = kh7.s1(nic.t0).H0();
            }
        } else {
            p22 p22Var = this.E2;
            if (p22Var != null) {
                p22Var.f();
            }
        }
    }

    @Override // xy, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        w12 w12Var;
        t12 t12Var;
        if (this.H1.w() || this.N) {
            return;
        }
        k22 k22Var = this.H1;
        p52 p52Var = this.C1;
        byte b = 0;
        boolean z = (k22Var != p52Var || p52Var == null || p52Var.W || p52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (t12Var = this.N1) != null) {
            j(t12Var.getEditText());
        }
        if (!this.D1 && (w12Var = this.Y1) != null) {
            j(w12Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        hvb hvbVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                k22[] k22VarArr = this.F1;
                if (i >= k22VarArr.length) {
                    break;
                }
                k22 k22Var2 = k22VarArr[i];
                if (k22Var2 != null && this.H1 != k22Var2) {
                    k22Var2.w();
                }
                i++;
            }
            pl.q3(this, mo2.o(lvb.v0(lvb.a7, hvbVar), 0), true, new y02(this, b2));
            if (eVar != null) {
                pl.n3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
            return;
        }
        if (this.D4) {
            return;
        }
        this.D4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, eVar.getParentActivity());
        String M0 = ag6.M0(2131751356, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131751357, null);
        alertDialog$Builder.j(ag6.M0(2131751363, null), new y02(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(ag6.M0(2131752562, null), new y02(this, b3));
        qdVar.setOnCancelListener(new bt0(this, b3));
        qdVar.O = new o1(this, b2);
        this.E4 = qdVar;
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, hvbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                pl.f3(new qt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            pl.e3(new fz1(this, editTextBoldCursor, (byte) 6));
        }
    }

    public final void e1(k22 k22Var, long j, boolean z) {
        c72 c72Var;
        c72 c72Var2;
        int i;
        w22 w22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (w22Var.z2 == null && w22Var.I1 == null && w22Var.V1 == null) {
            k22 k22Var2 = w22Var.H1;
            if (k22Var2 == k22Var) {
                k22Var2.V();
                return;
            }
            o82 o82Var = w22Var.t1;
            e eVar = w22Var.k1;
            if (k22Var == o82Var && !nic.h(w22Var.N2).p()) {
                new mr8(eVar, 39, false).show();
                return;
            }
            w22Var.w0.a(j == 1, z);
            w22Var.y0.h(Long.valueOf(j), z);
            w22Var.H2 = false;
            w22Var.F2 = false;
            w22Var.J2 = 0.0f;
            w22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = w22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            q12 q12Var = w22Var.B2;
            q12Var.setAlpha(1.0f);
            q12Var.setTranslationY(w22Var.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = w22Var.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((r32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            w22Var.f2 = j;
            r12 r12Var = w22Var.C2;
            int childCount = r12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = r12Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof m22) {
                    ((m22) childAt).b(true);
                } else if (childAt instanceof l22) {
                    ((l22) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            w22Var.I1 = k22Var;
            nsa nsaVar = w22Var.h2;
            if (nsaVar != null) {
                nsaVar.v(false);
            }
            q52 q52Var = w22Var.i2;
            if (q52Var.d == f3) {
                w22Var.p1(w22Var.I1);
            }
            boolean z2 = w22Var.I1.q() != 0;
            if (q52Var.g != z2) {
                q52Var.g = z2;
                q52Var.a();
            }
            w22Var.S();
            w22Var.H1.C();
            k22 k22Var3 = w22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
            if (k22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            w22Var.I1.T(w22Var.H1);
            w22Var.I1.setVisibility(0);
            w22Var.B(w22Var.I1);
            w22Var.K();
            if (k22Var.getParent() != null) {
                w22Var.d.removeView(w22Var.I1);
            }
            int indexOfChild = w22Var.d.indexOfChild(w22Var.H1);
            if (w22Var.I1.getParent() != w22Var.d) {
                O0(w22Var.I1);
                f22 f22Var = w22Var.d;
                k22 k22Var4 = w22Var.I1;
                if (k22Var4 != w22Var.u1) {
                    indexOfChild++;
                }
                f22Var.addView(k22Var4, indexOfChild, j0f.c(-1.0f, -1));
            }
            tr0 tr0Var = new tr0(w22Var, (byte) 7);
            k22 k22Var5 = w22Var.H1;
            boolean z3 = k22Var5 instanceof p72;
            c22 c22Var = w22Var.j1;
            if (z3 || (w22Var.I1 instanceof p72)) {
                int max = Math.max(w22Var.I1.getWidth(), w22Var.H1.getWidth());
                k22 k22Var6 = w22Var.I1;
                if (k22Var6 instanceof p72) {
                    k22Var6.setTranslationX(max);
                    k22 k22Var7 = w22Var.H1;
                    if ((k22Var7 instanceof ChatAttachAlertPhotoLayout) && (c72Var2 = ((ChatAttachAlertPhotoLayout) k22Var7).e0) != null) {
                        c72Var2.setVisibility(4);
                    }
                } else {
                    w22Var.H1.setTranslationX(-max);
                    k22 k22Var8 = w22Var.I1;
                    if (k22Var8 == chatAttachAlertPhotoLayout && (c72Var = ((ChatAttachAlertPhotoLayout) k22Var8).e0) != null) {
                        c72Var.setVisibility(0);
                    }
                }
                w22Var.I1.setAlpha(1.0f);
                w22Var.H1.setAlpha(1.0f);
                k22 k22Var9 = w22Var.H1;
                if (z) {
                    c22Var.getClass();
                    c22Var.a(k22Var9, valueOf);
                    w22Var.d.getViewTreeObserver().addOnPreDrawListener(new tg1(w22Var, k22Var, tr0Var, (byte) 1));
                } else {
                    k22Var9.D(1.0f);
                    w22Var.I1.D(1.0f);
                    w22Var.H1.t();
                    w22Var.I1.t();
                    w22Var.d.invalidate();
                    k22 k22Var10 = w22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    c22Var.getClass();
                    c22Var.a(k22Var10, valueOf2);
                    tr0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = w22Var.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w22Var.p2 = null;
                }
                w22Var.S0 = false;
                if (q52Var.f) {
                    q52Var.f = false;
                    w22Var.u0.a(false, true);
                    if (w22Var.b2 && w22Var.M1.getTag() == null) {
                        q12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        pl.n3(w22Var, eVar.isLightStatusBar());
                    }
                }
                w22Var.T();
                yy yyVar = w22Var.f3;
                yyVar.p = Math.max(yyVar.k[0], f3);
                yyVar.q = yyVar.u;
                yyVar.n = f3;
                yyVar.o = f3;
                yyVar.m = true;
                w22Var.I1.setAlpha(f3);
                k22 k22Var11 = w22Var.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(w22Var.H1, c22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(q52Var, q52.i, q52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(j63.f);
                w22Var = this;
                animatorSet2.addListener(new b22(w22Var, yyVar, tr0Var, k22Var11, (byte) 0));
                w22Var.z2 = animatorSet2;
                k22 k22Var12 = w22Var.H1;
                c22Var.getClass();
                c22Var.a(k22Var12, valueOf);
                animatorSet2.start();
            } else {
                k22Var5.setAlpha(f3);
                tr0Var.run();
                w22Var.u1();
                w22Var.d.invalidate();
            }
            a aVar = w22Var.g2;
            if (aVar != null) {
                boolean z4 = k22Var instanceof r32;
                r32 r32Var = z4 ? (r32) k22Var : null;
                if (r32Var == null || !r32Var.i0) {
                    i = 0;
                    if (w22Var.l3) {
                        w22Var.l3 = false;
                        w22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        w22Var.v1();
                        w22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = r32Var.getCustomActionBarColorKey();
                    hvb hvbVar = w22Var.a;
                    int v0 = customActionBarColorKey >= 0 ? lvb.v0(customActionBarColorKey, hvbVar) : r32Var.getCustomActionBarBackground();
                    boolean z5 = r32Var.l0;
                    w22Var.b1 = z5;
                    w22Var.m3 = v0;
                    w22Var.l3 = true;
                    qw0 qw0Var = new qw0();
                    qw0Var.c(qw0Var.a, z5 ? v0 : 0, hvbVar);
                    qw0Var.c(qw0Var.b, z5 ? v0 : 0, hvbVar);
                    aVar.updateColors();
                    qw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (nsaVar != null) {
                        int a = qw0Var.a(lvb.G6);
                        nsaVar.setTitleColor(a);
                        i = 0;
                        nsaVar.c0(a, false);
                        nsaVar.b0(qw0Var.a(lvb.u8), false);
                        nsaVar.g0();
                    } else {
                        i = 0;
                    }
                    w22Var.N(v0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? pl.M(46.0f) : j == 4 ? pl.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        i97 i97Var;
        g97 g97Var;
        e eVar = this.k1;
        if (!(eVar instanceof bw1) || (i97Var = ((bw1) eVar).x5) == null || (g97Var = i97Var.b) == null) {
            return 0;
        }
        return g97Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        w22 w22Var;
        if (this.s1 == null) {
            w22Var = this;
            o82 o82Var = new o82(w22Var, getContext(), false, this.a, bool);
            w22Var.s1 = o82Var;
            w22Var.F1[1] = o82Var;
            o82Var.setDelegate(new y02(w22Var, (byte) 18));
        } else {
            w22Var = this;
        }
        w22Var.e1(w22Var.s1, 9L, z);
    }

    @Override // xy
    public final boolean g(Rect rect) {
        e eVar = this.k1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.M3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.N3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final View[] g0() {
        q12 q12Var;
        q12 q12Var2;
        q12 q12Var3;
        vn vnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (q12Var = this.M1) == null || (q12Var2 = this.Q1) == null || (q12Var3 = this.B2) == null || (vnVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {q12Var, q12Var2, q12Var3, vnVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        s22 s22Var = this.o3;
        int i2 = s22Var.c - i;
        if (i2 > 0) {
            k22 k22Var = this.H1;
            RecyclerView keyboardList = k22Var != null ? k22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                s22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // xy
    public final ArrayList h() {
        ArrayList<lwb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                arrayList.add(new lwb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i5));
                return arrayList;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null && (themeDescriptions = k22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof bw1 ? ((bw1) eVar).e : kh7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.G();
        }
        k22 k22Var2 = this.H1;
        if (k22Var2 == null) {
            return;
        }
        this.u3 = k22Var2;
        s22 s22Var = this.o3;
        int i = s22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = s22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof r32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.H(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - pl.M(84.0f)));
    }

    public final void i1() {
        k22 k22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (k22Var = this.H1) == null) {
            return;
        }
        if (k22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            pw3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        py pyVar = this.H;
        if (i <= 0) {
            if (pyVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            pyVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (pyVar.w != i || pyVar.s == 1 || this.r3) {
            this.r3 = false;
            pyVar.g(i);
            t0(r0());
        }
    }

    public final pw3 j0() {
        k22 k22Var;
        return (this.h1 && ((k22Var = this.H1) == this.p1 || k22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof bw1 ? ((bw1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        k22 k22Var;
        this.u0.a(z, z2);
        q52 q52Var = this.i2;
        if (z != q52Var.f) {
            q52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            q12 q12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                q12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    pl.n3(this, mo2.h(lvb.v0(this.h3 ? lvb.kh : lvb.h5, this.a)) > 0.699999988079071d);
                } else {
                    pl.n3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                    q12Var.setVisibility(4);
                }
                q52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - q52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(q52Var, q52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new z7((byte) 15, (Object) this, z));
            this.p2.setInterpolator(j63.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        p12 p12Var;
        int N0 = N0() + pl.M(7.0f);
        return (!this.h1 || (p12Var = this.X1) == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() <= 0.0f) ? N0 : pl.W1(p12Var.getAlpha(), N0, p12Var.getMeasuredHeight() + pl.M(11.0f) + pl.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        t12 t12Var = this.N1;
        t12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            k22 k22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((k22Var == chatAttachAlertPhotoLayout || k22Var == this.w1) && this.h1) {
                p12 p12Var = this.X1;
                alpha = (p12Var.getAlpha() * p12Var.getMeasuredHeight()) + (p12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-t12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (pl.M(6.0f) + (pl.M(23.0f) + ((N0() / 2) - pl.M(1.0f)))) - pl.M(11.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.c2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.x2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.z2 == null) {
            int selectedItemsCount = this.H1.getSelectedItemsCount();
            y12 y12Var = this.R1;
            if (selectedItemsCount == 0) {
                y12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    y12Var.g(selectedItemsCount, i != 0);
                    y12Var.a();
                } else {
                    y12Var.g(selectedItemsCount, true);
                    y12Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof bw1) || this.Z1 != 0 || this.c2)) {
                if (selectedItemsCount == 0) {
                    if (!this.x2) {
                        if (this.Z1 == 0) {
                        }
                    }
                    this.x2 = (selectedItemsCount == 0 && this.Z1 == 0 && !this.c2) ? false : true;
                }
            }
            E(true);
            r1(i != 0);
            e97 e97Var = this.L2;
            long M1 = (e97Var == null || e97Var.q5()) ? kh7.s1(this.N2).M1(k0()) : 0L;
            k22 k22Var = this.H1;
            y12Var.i(f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 0), M1, true);
            t12 t12Var = this.N1;
            if (t12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
                int max = Math.max(pl.M(48.0f), y12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    t12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final wsa n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            wsa wsaVar = new wsa(getContext());
            this.k2 = wsaVar;
            this.d.addView(wsaVar, j0f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            pw3 pw3Var = i == 0 ? this.N1 : this.Y1;
            s44 emojiView = pw3Var != null ? pw3Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.T.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0(k22 k22Var) {
        int q0 = (q0() + k22Var.getButtonsHideOffset()) - pl.M(13.0f);
        return k22Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        t25 t25Var = this.d1;
        if (t25Var != null) {
            t25Var.updateColors();
            t25Var.invalidateSelf();
        }
        t25 t25Var2 = this.c1;
        if (t25Var2 != null) {
            t25Var2.updateColors();
            t25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((t25) arrayList.get(i)).updateColors();
            ((t25) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        nsa nsaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (nsaVar = this.h2) != null && nsaVar.R()) {
            return;
        }
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
            return;
        }
        if (this.H1.r()) {
            return;
        }
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // xy, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            pl.n3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.H1.Q(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.T0);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.T0);
        }
    }

    public final int p0() {
        boolean z = this.h3;
        hvb hvbVar = this.a;
        if (z) {
            return lvb.v0(lvb.kh, hvbVar);
        }
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            long longValue = ((Long) hb6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += hb6Var.c();
            }
        }
        return mo2.f(p1f.a(f, 0.0f, 1.0f), lvb.v0(lvb.h5, hvbVar), lvb.v0(b ? lvb.a7 : lvb.i5, hvbVar));
    }

    public final void p1(k22 k22Var) {
        nsa nsaVar;
        boolean z = k22Var == null || k22Var.a0();
        q52 q52Var = this.i2;
        if (q52Var != null && q52Var.h != z) {
            q52Var.h = z;
            q52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (nsaVar = this.h2) != null) {
                nsaVar.v(false);
            }
            this.g2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // xy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        f22 f22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        py pyVar = this.H;
        ta4 ta4Var = pyVar.a;
        rkc rkcVar = pyVar.d;
        float f = (ta4Var.h && pyVar.s != 1 && this.T.g == 0) ? rkcVar.d.a : pyVar.w;
        boolean z = this.W;
        int i3 = this.b0;
        if (z) {
            if (i3 < 0) {
                i3 = this.T.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.X;
            c = ((max - f2) * this.Y) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = rkcVar.d.a;
        } else {
            if (pyVar.E != null && pyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = pyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(pyVar.w, rkcVar.d.a));
                }
            }
            c = pyVar.c();
        }
        this.a0 = c;
        int max2 = Math.max(0, Math.round(c) - this.T.e);
        F(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null && this.H1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.k0();
        }
        int max3 = Math.max(0, r0() - this.T.e);
        s22 s22Var = this.o3;
        boolean z2 = s22Var.e == 0 && max3 > 0;
        s22Var.e = max3;
        k22 k22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !I(k22Var)) ? null : k22Var.getKeyboardList();
        RecyclerView recyclerView = this.J3;
        if (recyclerView != keyboardList) {
            y yVar = this.K3;
            if (recyclerView != null) {
                recyclerView.u0(yVar);
            }
            this.J3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.j(yVar);
            }
        }
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && I(k22Var)) {
            int currentItemTop = k22Var.getCurrentItemTop();
            int o0 = o0(k22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = k22Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !pyVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, rt7.Y3, j63.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? p1f.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = p1f.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        k22 k22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        k22Var2.F(a, Math.max(0, i6 - this.T.e) - s22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (f22Var = this.d) != null && !f22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (pyVar.w == 0) {
                        boolean z3 = this.r3;
                        pw3 pw3Var = this.Y1;
                        pw3 pw3Var2 = this.N1;
                        if (z3) {
                            if (pw3Var2 != null) {
                                pw3Var2.e();
                            }
                            if (pw3Var != null) {
                                pw3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            pw3 pw3Var3 = i7 == 0 ? pw3Var2 : pw3Var;
                            if (pw3Var3 != null && pw3Var3.getEmojiView() != null && pw3Var3.getEmojiView().getVisibility() != 8 && !pw3Var3.e && !pw3Var3.N) {
                                pw3Var3.k();
                                pw3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = s22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            s22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof r32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((r32) longSparseArray.valueAt(i10)).setMeasureOffsetY(pl.M(84.0f));
                                    i10++;
                                }
                            }
                            k22 k22Var3 = this.H1;
                            if (k22Var3 != null) {
                                View findFocus = k22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    k22 k22Var4 = this.u3;
                    if (k22Var4 != null) {
                        this.u3 = null;
                        k22Var4.G();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (k22Var != null && k22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = k22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, rt7.Y3, j63.h);
                        }
                    } else {
                        float a2 = p1f.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(pl.W1(a2, this.F3, this.G3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.E3 = null;
                        }
                    }
                }
            } else {
                this.E3 = null;
            }
        }
        if (this.u3 != null) {
        }
        int r02 = r0();
        t0(r02);
        if (this.v3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        p12 p12Var = this.X1;
        return r0 + (p12Var != null ? (int) (p12Var.getAlpha() * p12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(k22 k22Var, int i) {
        int currentItemTop;
        k22 k22Var2;
        if (k22Var == null || (currentItemTop = k22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (k22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k22Var.getLayoutParams();
        int A = a10.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        k22 k22Var3 = this.H1;
        char c = k22Var3 == k22Var ? (char) 0 : (char) 1;
        if ((k22Var3 instanceof p72) || (this.I1 instanceof p72)) {
            Object obj = this.z2;
            if ((obj instanceof axa) && ((axa) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != A || z) {
            iArr[c] = A;
            this.d.invalidate();
        }
        if (i == 0 || k22Var != (k22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = k22Var2 != null ? k22Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.o3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        am7 am7Var;
        if (this.p1 == null || (am7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.h0();
        am7Var.e = z2;
        if (!z) {
            am7Var.f.a(z2);
        }
        am7Var.invalidateSelf();
        E(true);
    }

    public final float s0(yy yyVar) {
        float N0 = N0() - ((r0 - pl.M(46.0f)) / 2.0f);
        return Math.max(N0, (yyVar.u - this.X1.getTop()) + pl.T1(pl.W1(this.g4, pl.M(13.0f), m0()) + pl.M(9.0f), N0 - pl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        k22 k22Var = this.p1;
        if (!z) {
            d1(k22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                hvb hvbVar = this.z0;
                if (hvbVar == null) {
                    hvbVar = this.a;
                }
                p72 p72Var = new p72(this, hvbVar, context);
                p72Var.P = 0.0f;
                p72Var.Q = 0.0f;
                p72Var.R = 0.0f;
                p72Var.S = 0.0f;
                p72Var.T = 0.0f;
                p72Var.U = 0.0f;
                p72Var.V = null;
                p72Var.W = false;
                p72Var.b0 = 0.0f;
                p72Var.f0 = false;
                p72Var.h0 = TLObject.FLAG_31;
                p72Var.i0 = false;
                w22 w22Var = p72Var.d;
                p72Var.j0 = !w22Var.o();
                p72Var.J = hvbVar;
                p72Var.n = true;
                p72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                p72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = lvb.j5;
                hvb hvbVar2 = p72Var.c;
                jwb.X(textView, i, hvbVar2);
                textView.setText(ag6.M0(2131753943, null));
                textView.setTypeface(pl.o());
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setPadding(0, 0, pl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                su suVar = new su(p72Var, context, hvbVar2, (byte) 10);
                p72Var.K = suVar;
                suVar.setAdapter(new wr(p72Var, (byte) 3));
                g96 g96Var = new g96(1, false);
                p72Var.L = g96Var;
                suVar.setLayoutManager(g96Var);
                suVar.setClipChildren(false);
                suVar.setClipToPadding(false);
                suVar.setOverScrollMode(2);
                suVar.setVerticalScrollBarEnabled(false);
                o72 o72Var = new o72(p72Var, context);
                p72Var.M = o72Var;
                o72Var.setClipToPadding(true);
                o72Var.setClipChildren(true);
                p72Var.addView(suVar, j0f.c(-1.0f, -1));
                p72Var.setBlur3Capture(suVar);
                p72Var.e0 = w22Var.p1;
                o72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p72Var.e0;
                o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                o72Var.c();
                UndoView undoView = new UndoView(context, null, false, w22Var.z0);
                p72Var.N = undoView;
                undoView.setEnterOffsetMargin(pl.M(32.0f));
                p72Var.addView(undoView, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                p72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = p72Var;
                p72Var.bringToFront();
            }
            k22 k22Var2 = this.H1;
            p72 p72Var2 = this.w1;
            if (k22Var2 != p72Var2) {
                k22Var = p72Var2;
            }
            d1(k22Var);
        }
    }

    @Override // xy, android.app.Dialog
    public final void show() {
        super.show();
        this.M2 = false;
        E(true);
        G();
        if (this.l3) {
            this.l3 = false;
            this.b1 = false;
            a aVar = this.g2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0(int i) {
        s22 s22Var = this.o3;
        if (i > s22Var.c) {
            s22Var.c = i;
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        k22 k22Var = this.H1;
        if (k22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        k22 k22Var2 = this.I1;
        if (k22Var2 == null || !((k22Var instanceof p72) || (k22Var2 instanceof p72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (io9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
                    z = false;
                    this.S0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.S0 = z;
            k1(z, true);
        }
    }

    public final void u0() {
        pw3 j0;
        this.L3 = true;
        K();
        f22 f22Var = this.d;
        View findFocus = f22Var != null ? f22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        k22 k22Var = this.H1;
        if ((k22Var == null || !k22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        p12 p12Var = this.X1;
        if (p12Var == null) {
            return;
        }
        p12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0() {
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z;
        w22 w22Var;
        f54 f54Var;
        c72 c72Var;
        kw4 kw4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        k22 k22Var;
        k22 k22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        q52 q52Var = this.i2;
        q12 q12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof axa) {
                    ((axa) obj).d();
                }
            }
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                this.p2 = null;
                animatorSet.cancel();
            }
            this.i4 = true;
            try {
                this.h4.a(false, false);
                this.i4 = false;
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    this.A3 = null;
                    valueAnimator.cancel();
                }
                K();
                axa axaVar = this.R3;
                if (axaVar != null) {
                    this.R3 = null;
                    axaVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                k22 k22Var3 = this.I1;
                if (k22Var3 != null) {
                    this.I1 = null;
                    k22 k22Var4 = this.H1;
                    if (k22Var3 == chatAttachAlertPhotoLayout3) {
                        if (k22Var4 != null && k22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(k22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (k22Var3 != k22Var4) {
                        Z(k22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                k22 k22Var5 = this.H1;
                p72 p72Var = this.w1;
                if (k22Var5 == p72Var && p72Var != null) {
                    Z(p72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                k22[] k22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    k22 k22Var6 = k22VarArr[i];
                    if (k22Var6 != null) {
                        k22Var6.setTranslationX(0.0f);
                        k22Var6.setTranslationY(0.0f);
                        k22Var6.setAlpha(1.0f);
                    }
                }
                S();
                nsa nsaVar = this.h2;
                if (nsaVar != null) {
                    nsaVar.v(false);
                }
                if (q52Var != null) {
                    q52Var.f = false;
                    q52Var.b(0.0f);
                    if (q52Var.e != 0.0f) {
                        q52Var.e = 0.0f;
                        q52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                k22 k22Var7 = this.j4;
                this.j4 = null;
                if (k22Var7 != null) {
                    k22Var7.z(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && q12Var != null) {
                    q12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                yy yyVar = this.f3;
                yyVar.m = false;
                yyVar.r = false;
                yyVar.n = 0.0f;
                yyVar.o = 0.0f;
                yyVar.s = 0.0f;
                yyVar.t = 0.0f;
                int[] iArr = yyVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.D4 = false;
                this.F4 = false;
                this.i3 = false;
                if (this.H1 == chatAttachAlertPhotoLayout3 && !this.s4) {
                    E(false);
                }
                Q0();
            } catch (Throwable th) {
                this.i4 = false;
                throw th;
            }
        }
        this.W1 = 0L;
        this.R1.setEffect(0L);
        this.H2 = false;
        this.F2 = false;
        this.J2 = 0.0f;
        this.I2.setVisibility(8);
        RadialProgressView radialProgressView = this.G2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        q12Var.setAlpha(1.0f);
        q12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((r32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                chat = bw1Var.e;
                user = bw1Var.h();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = kh7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = kh7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof bw1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = ne2.p(chat);
                    this.Q2 = ne2.u(chat);
                    this.R2 = ne2.o(chat);
                    this.S2 = ne2.r(chat);
                    this.T2 = !ne2.V(chat) && ne2.r(chat);
                    this.U2 = ne2.q(chat);
                    this.O2 = ne2.l(chat);
                } else {
                    this.S2 = bjc.v(user) || bjc.D(user);
                    this.T2 = !z || ((bw1) eVar).h == null;
                }
            }
            if (this.H0) {
                this.P2 = true;
                this.Q2 = true;
            }
            if (this.V2) {
                this.S2 = false;
                this.T2 = false;
            }
            t12 t12Var = this.N1;
            if (z || this.Z1 == 2) {
                t12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            f54Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            c72Var = chatAttachAlertPhotoLayout3.e0;
            if (c72Var != null) {
                c72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = rx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            pl.r(chatAttachAlertPhotoLayout3.k1);
            if (!((w22Var.k1 instanceof bw1) && w22Var.h0() == null) && w22Var.Z1 == 0) {
                nx4 nx4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = nx4Var != null ? nx4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    f54Var.setText(ag6.M0(2131747858, null));
                    f54Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = w22Var.h0();
                    f54Var.a(R.raw.media_forbidden, rt7.f2, rt7.f2);
                    if (ne2.P(7, h0)) {
                        f54Var.setText(ag6.M0(2131749306, null));
                    } else if (pl.D1(h0.banned_rights)) {
                        f54Var.setText(ag6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        f54Var.setText(ag6.a0("AttachMediaRestricted", null, 2131753941, ag6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                nx4 nx4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = nx4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? nx4Var2.e : nx4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.O1.a).clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(ag6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            kw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = kw4Var;
            if (kw4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (f54Var != null) {
                    f54Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            t12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = c62Var;
                    this.F1[5] = c62Var;
                    a62 a62Var = this.v4;
                    if (a62Var != null) {
                        c62Var.setDelegate(a62Var);
                    } else {
                        c62Var.setDelegate(new y02(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                k22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                k22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                e97 e97Var = this.L2;
                if (e97Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (e97Var.J3()) {
                            J0(false);
                            k22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.V2()) {
                            L0(false);
                            k22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            k22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            k22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            k22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                k22Var = chatAttachAlertPhotoLayout;
            }
            q12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == k22Var || this.s4) {
                S();
                k22Var2 = this.H1;
                if (k22Var2 != k22Var) {
                    this.d.removeView(k22Var2);
                    this.H1.C();
                    this.H1.setVisibility(8);
                    this.H1.B();
                }
                this.s4 = false;
                this.H1 = k22Var;
                this.J = true;
                if (k22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, j0f.c(-1.0f, -1));
                }
                k22Var.setAlpha(1.0f);
                k22Var.setVisibility(0);
                k22Var.T(null);
                k22Var.U();
                p1(k22Var);
                z2 = k22Var.q() != 0;
                if (q52Var.g != z2) {
                    q52Var.g = z2;
                    q52Var.a();
                }
                E(false);
                T0(this.h1, false);
                E(true);
            }
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof bw1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            t12 t12Var2 = this.N1;
            if (z) {
            }
            t12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            f54Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            c72Var = chatAttachAlertPhotoLayout3.e0;
            if (c72Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = rx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            pl.r(chatAttachAlertPhotoLayout3.k1);
            if (w22Var.k1 instanceof bw1) {
            }
            nx4 nx4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = nx4Var3 != null ? nx4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(ag6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            kw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = kw4Var;
            if (kw4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (f54Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            t12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            k22Var = this.u1;
            q12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == k22Var) {
            }
            S();
            k22Var2 = this.H1;
            if (k22Var2 != k22Var) {
            }
            this.s4 = false;
            this.H1 = k22Var;
            this.J = true;
            if (k22Var.getParent() == null) {
            }
            k22Var.setAlpha(1.0f);
            k22Var.setVisibility(0);
            k22Var.T(null);
            k22Var.U();
            p1(k22Var);
            if (k22Var.q() != 0) {
            }
            if (q52Var.g != z2) {
            }
            E(false);
            T0(this.h1, false);
            E(true);
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.H0) {
        }
        if (this.V2) {
        }
        t12 t12Var22 = this.N1;
        if (z) {
        }
        t12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        w22Var = chatAttachAlertPhotoLayout3.d;
        f54Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        c72Var = chatAttachAlertPhotoLayout3.e0;
        if (c72Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = rx4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        pl.r(chatAttachAlertPhotoLayout3.k1);
        if (w22Var.k1 instanceof bw1) {
        }
        nx4 nx4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = nx4Var32 != null ? nx4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(ag6.M0(2131752195, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        kw4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = kw4Var;
        if (kw4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (f54Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        t12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        u(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        k22Var = this.u1;
        q12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == k22Var) {
        }
        S();
        k22Var2 = this.H1;
        if (k22Var2 != k22Var) {
        }
        this.s4 = false;
        this.H1 = k22Var;
        this.J = true;
        if (k22Var.getParent() == null) {
        }
        k22Var.setAlpha(1.0f);
        k22Var.setVisibility(0);
        k22Var.T(null);
        k22Var.U();
        p1(k22Var);
        if (k22Var.q() != 0) {
        }
        if (q52Var.g != z2) {
        }
        E(false);
        T0(this.h1, false);
        E(true);
        this.z3 = j1(this.H1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.H1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.E2.f();
        j0().setText("");
        this.D2.g1(0, 1000000);
    }

    public final void v1() {
        nsa nsaVar = this.h2;
        if (nsaVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? lvb.Yg : lvb.j5;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        nsaVar.setTitleColor(v0);
        nsaVar.c0(v0, false);
        nsaVar.b0(lvb.v0(z ? lvb.Zg : lvb.I5, hvbVar), false);
        nsaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        k22 k22Var = this.H1;
        return k22Var == this.p1 || k22Var == this.w1;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.k0();
        }
        l1();
        R();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return i > pl.M(20.0f);
    }

    public final boolean y0(View view) {
        k22 k22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && I(k22Var) && k22Var.getKeyboardList() == view;
    }

    public w22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
