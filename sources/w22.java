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
import android.util.SparseIntArray;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class w22 extends xz implements ax7, yy0, lc4 {
    public final fo0 A0;
    public u32 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final wk9 B0;
    public u82 B1;
    public final g22 B2;
    public boolean B3;
    public File B4;
    public wv1 C0;
    public d52 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final vo D0;
    public d52 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final vo E0;
    public i92 E1;
    public final t12 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public n52 F1;
    public final u12 F2;
    public int F3;
    public o1 F4;
    public final qd G0;
    public boolean G1;
    public final xb6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final p22 H2;
    public RecyclerView H3;
    public ze H4;
    public final qd I0;
    public final k22[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public bd1 J4;
    public boolean K0;
    public k22 K1;
    public boolean K2;
    public int K3;
    public final s55 K4;
    public boolean L0;
    public k22 L1;
    public final vo L2;
    public int L3;
    public final v65 L4;
    public int M0;
    public final in0 M1;
    public float M2;
    public RecyclerView M3;
    public final a75 M4;
    public d N0;
    public final in0 N1;
    public int N2;
    public final x N3;
    public final kn0 N4;
    public int O0;
    public final v12 O1;
    public dc7 O2;
    public boolean O3;
    public final cd0 O4;
    public int P0;
    public final t12 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final w12 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final fm1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final t12 T1;
    public boolean T2;
    public final e22 T3;
    public ou5 U0;
    public final a22 U1;
    public boolean U2;
    public sza U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final r98 W0;
    public final RectF W1;
    public boolean W2;
    public ip1 W3;
    public j92 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public qu5 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final s12 a2;
    public boolean a3;
    public boolean a4;
    public s42 b1;
    public final y12 b2;
    public boolean b3;
    public int b4;
    public d32 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public wh0 d2;
    public float d3;
    public final ec d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final lz e4;
    public final j65 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final j65 g1;
    public boolean g2;
    public q22 g3;
    public final Paint g4;
    public final r12 h1;
    public final float h2;
    public c82 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final yz i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final gva k2;
    public final boolean k3;
    public final fo0 k4;
    public float l1;
    public final o52 l2;
    public boolean l3;
    public boolean l4;
    public final e22 m1;
    public boolean m2;
    public final ArrayList m3;
    public k22 m4;
    public final e n1;
    public pva n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final nva o2;
    public boolean o3;
    public Runnable o4;
    public sy1 p1;
    public final nva p2;
    public int p3;
    public byte p4;
    public dz0 q1;
    public final nva q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final nva r2;
    public final s22 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public j42 t1;
    public final r7 t2;
    public boolean t3;
    public boolean t4;
    public g32 u1;
    public final dp7 u2;
    public boolean u3;
    public float u4;
    public final fo0 v0;
    public p82 v1;
    public final r7 v2;
    public boolean v3;
    public boolean v4;
    public final fo0 w0;
    public p82 w1;
    public an5 w2;
    public final rs0 w3;
    public boolean w4;
    public final fo0 x0;
    public b62 x1;
    public final r7 x2;
    public k22 x3;
    public boolean x4;
    public final fo0 y0;
    public c52 y1;
    public final vy0 y2;
    public boolean y3;
    public z52 y4;
    public final fo0 z0;
    public p72 z1;
    public final r7 z2;
    public int z3;
    public boolean z4;

    public w22(Context context, e eVar, boolean z, boolean z2, boolean z3, final ule uleVar) {
        super(context, uleVar);
        kn0 kn0Var;
        kn0 kn0Var2;
        v65 v65Var;
        e75 e75Var;
        e75 e75Var2;
        s55 s55Var;
        int i;
        i63 i63Var = i63.h;
        this.v0 = new fo0(0, this, i63Var, 380L, false);
        this.w0 = new fo0(1, this, i63Var, 380L, false);
        this.x0 = new fo0(2, this, i63Var, 380L, false);
        this.y0 = new fo0(3, this, i63Var, 380L, false);
        this.z0 = new fo0(4, this, i63Var, 380L, true);
        this.A0 = new fo0(5, this, i63Var, 320L, false);
        wk9 wk9Var = new wk9(new c12(this, (byte) 1), i63Var, 380L);
        this.B0 = wk9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new e22(this, (byte) 0);
        this.r1 = false;
        k22[] k22VarArr = new k22[14];
        this.I1 = k22VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        sw9 sw9Var = new sw9((Object) this, (byte) 20);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = t9f.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = nm.M(85.0f);
        this.i3 = new yz();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new s22();
        this.w3 = new rs0(this, (byte) 4);
        this.C3 = 1.0f;
        kq6 kq6Var = new kq6(this, (byte) 19);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new fm1(this, (byte) 3);
        this.T3 = new e22(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new ec(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new fo0(6, this, i63.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        a75 a75Var = new a75();
        this.M4 = a75Var;
        a75Var.a(yle.u0(yle.X5, this.a));
        this.e.G.add(new b65(a75Var, new c12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !apa.f()) {
            this.K4 = null;
            v65 v65Var2 = c75.a;
            this.L4 = v65Var2;
            kn0Var = new kn0(a75Var, a75Var, a75Var);
            this.N4 = kn0Var;
            kn0Var2 = new kn0(a75Var, a75Var, a75Var);
            v65Var = v65Var2;
            e75Var = null;
            e75Var2 = null;
            s55Var = null;
        } else {
            s55 s55Var2 = new s55();
            this.K4 = s55Var2;
            e75 e75Var3 = new e75(a75Var);
            e75Var3.f = a75Var;
            e75Var3.h = s55Var2.d(2);
            e75Var = new e75(null);
            e75Var.f = a75Var;
            e75Var.h = s55Var2.d(3);
            v65 d = s55Var2.d(1);
            this.L4 = d;
            kn0Var = new kn0(e75Var3, e75Var, a75Var);
            this.N4 = kn0Var;
            kn0Var.k = true;
            int M = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var.d = M;
            kn0Var.e = M;
            kn0Var2 = new kn0(e75Var, e75Var, a75Var);
            s55Var = s55Var2;
            kn0Var2.k = true;
            int M2 = nm.M(48.0f);
            kn0Var2.d = M2;
            kn0Var2.e = M2;
            v65Var = d;
            e75Var2 = e75Var3;
        }
        this.O4 = new cd0(this, (byte) 4);
        this.e4 = new lz(this.s, this.r);
        this.i4 = yle.u0(yle.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof yv1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        ex7.f(i2).b(this, ex7.V0);
        ex7.f(i2).b(this, ex7.f5);
        ex7.f(i2).b(this, ex7.o5);
        ex7.f(i2).b(this, ex7.H1);
        arrayList.add(rect);
        g22 g22Var = new g22(this, context);
        this.B2 = g22Var;
        g22Var.setDelegate(new h22(this));
        this.d = g22Var;
        g22Var.addOnAttachStateChangeListener(new ge(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        g22 g22Var2 = this.d;
        int i3 = this.w;
        g22Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, uleVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(nm.M(46.0f));
        aVar.setBackButtonDrawable(new ff0(false));
        int i4 = yle.d5;
        ane.l(aVar, 1, i4, uleVar);
        e75 e75Var4 = e75Var;
        int i5 = yle.C5;
        ane.l(aVar, 3, i5, uleVar);
        ane.l(aVar, 5, i4, uleVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new i22(this, (byte) 0));
        gva gvaVar = new gva(context, uleVar);
        this.k2 = gvaVar;
        kn0 kn0Var3 = kn0Var;
        gvaVar.setBackButtonDrawable(new ff0(false));
        gvaVar.setTitleGlass(true);
        gvaVar.setAlpha(0.0f);
        gvaVar.setVisibility(4);
        gvaVar.setMenuOverlayProvider(new wh0(this, (byte) 1));
        this.l2 = new o52(aVar, gvaVar, sw9Var);
        gvaVar.setActionBarMenuOnItemClick(new i22(this, (byte) 1));
        nva a = gvaVar.E().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(fj6.M0(2131754834, null));
        a.Z(false, false);
        mva menu = gvaVar.getMenu();
        dp7 dp7Var = new dp7();
        this.u2 = dp7Var;
        menu.getClass();
        nva b = menu.b(-101, 0, null, dp7Var, nm.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(fj6.M0(2131754834, null));
        b.Z(false, false);
        nva a2 = gvaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(fj6.M0(2131745365, null));
        a2.Z(false, false);
        nva a3 = gvaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(fj6.M0(2131754834, null));
        a3.Z(false, false);
        v1();
        e75 e75Var5 = e75Var2;
        v65 v65Var3 = v65Var;
        kn0 kn0Var4 = kn0Var2;
        r7 r7Var = new r7(context, null, 0, yle.u0(i4, this.a), false, uleVar);
        this.t2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(fj6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new c12(this, (byte) 11));
        r7Var.setAdditionalYOffset(nm.M(72.0f));
        r7Var.setTranslationX(nm.M(1.0f));
        qw9 d0 = yle.d0(yle.u0(i5, this.a), 6, -1);
        wme M3 = ane.M(i5);
        r7Var.setBackground(d0);
        ane.j(r7Var, d0, null, M3, uleVar);
        r7 r7Var2 = new r7(context, null, 0, yle.u0(i4, this.a), false, uleVar);
        this.v2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new dp7());
        r7Var2.setContentDescription(fj6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(nm.M(72.0f));
        r7Var2.setTranslationX(-nm.M(3.0f));
        qw9 d02 = yle.d0(yle.u0(i5, this.a), 6, -1);
        wme M4 = ane.M(i5);
        r7Var2.setBackground(d02);
        ane.j(r7Var2, d02, null, M4, uleVar);
        final byte b2 = 4;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q32 q32Var;
                byte b3 = b2;
                w22 w22Var = this.b;
                switch (b3) {
                    case 0:
                        long j = w22Var.i2;
                        if (j < 0 && (q32Var = (q32) w22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = q32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.k1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.k1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof bw6) {
                                        bw6 bw6Var = (bw6) entry.getValue();
                                        if (bw6Var.d()) {
                                            bw6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof ei8) {
                                                    ei8 ei8Var = (ei8) childAt;
                                                    if (ei8Var.getPhotoEntry() == bw6Var) {
                                                        ei8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                apa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            w22Var.r1(true);
                            nva nvaVar = w22Var.p2;
                            gva gvaVar2 = w22Var.k2;
                            an5 an5Var = w22Var.w2;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            an5 an5Var2 = new an5(w22Var.getContext(), 1);
                            w22Var.w2 = an5Var2;
                            an5Var2.v(nm.X2(fj6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            w22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            w22Var.w2.q(1.0f, -((w22Var.d.getWidth() - ((nvaVar.getWidth() / 2.0f) + (nvaVar.getX() + (gvaVar2.getMenu().getTranslationX() + gvaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            w22Var.w2.setTranslationY(((gvaVar2.getTranslationY() + w22Var.i3.f) + w22Var.N0()) - nm.M(54.0f));
                            an5 an5Var3 = w22Var.w2;
                            an5Var3.u0 = new bz1(w22Var, an5Var2, (byte) 5);
                            w22Var.d.addView(an5Var3, euh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            r7 r7Var3 = new r7(context, null, 0, yle.u0(i4, this.a), false, uleVar);
            this.x2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(R.drawable.outline_header_search);
            r7Var3.setContentDescription(fj6.M0(2131745365, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-nm.M(42.0f));
            qw9 d03 = yle.d0(yle.u0(i5, this.a), 6, -1);
            wme M5 = ane.M(i5);
            r7Var3.setBackground(d03);
            ane.j(r7Var3, d03, null, M5, uleVar);
            r7Var3.setOnClickListener(new w6(this, z2, (byte) 2));
        }
        r7 r7Var4 = new r7(context, null, 0, yle.u0(i4, this.a), false, uleVar);
        this.z2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(R.drawable.ic_ab_other);
        r7Var4.setContentDescription(fj6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        qw9 d04 = yle.d0(yle.u0(i5, this.a), 3, -1);
        wme M6 = ane.M(i5);
        r7Var4.setBackground(d04);
        ane.j(r7Var4, d04, null, M6, uleVar);
        final byte b3 = 0;
        r7Var4.e(1, R.drawable.msg_addbot, fj6.M0(2131744297, null)).setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                ule uleVar2 = uleVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        w22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = w22Var.n1;
                        s0.U1(null, eVar2, uleVar2);
                        PhotoViewer.s0().V1(w22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i6 = w22Var.Z2;
                        boolean z4 = w22Var.a3;
                        s02.h = i6;
                        s02.n = z4;
                        if (!w22Var.g3.Z()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = fib.w(w22Var.Q2, "webp");
                        Point point = nm.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        bw6 bw6Var = new bw6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(bw6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new q12(w22Var, bw6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (w22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, w22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        w12 w12Var = w22Var.Q1;
                        if (w12Var != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(w22Var.getContext(), uleVar2);
                            a1Var.l1(w12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            y12 y12Var = w22Var2.b2;
                                            y12Var.setText(charSequence);
                                            y12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var2 = w22Var2.Q1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y12 y12Var = w22Var.b2;
                        if (y12Var != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(w22Var.getContext(), uleVar2);
                            a1Var2.l1(y12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            y12 y12Var2 = w22Var2.b2;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var2 = w22Var2.Q1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        r7Var4.setMenuYOffset(nm.M(-12.0f));
        r7Var4.setAdditionalXOffset(nm.M(12.0f));
        vy0 vy0Var = new vy0((byte) 2, context, this);
        this.y2 = vy0Var;
        vy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, uleVar);
        this.s1 = chatAttachAlertPhotoLayout;
        k22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, euh.c(-1.0f, -1));
        r12 r12Var = new r12(this, context, (byte) 0);
        this.h1 = r12Var;
        this.d.addView(r12Var, euh.g());
        s12 s12Var = new s12(context);
        this.a2 = s12Var;
        this.d.addView(s12Var, euh.e(-1, -2, 55));
        this.d.addView(aVar, euh.c(-2.0f, -1));
        this.d.addView(gvaVar, euh.c(-2.0f, -1));
        t12 t12Var = new t12(this, context, (byte) 0);
        this.E2 = t12Var;
        u12 u12Var = new u12(this, context);
        this.F2 = u12Var;
        u12Var.setClipChildren(true);
        u12Var.setClipToPadding(false);
        p22 p22Var = new p22(this, context);
        this.H2 = p22Var;
        u12Var.setAdapter(p22Var);
        xb6 xb6Var = new xb6(0, false);
        this.G2 = xb6Var;
        u12Var.setLayoutManager(xb6Var);
        u12Var.setVerticalScrollBarEnabled(false);
        u12Var.setHorizontalScrollBarEnabled(false);
        u12Var.setItemAnimator(null);
        u12Var.setLayoutAnimation(null);
        ane.l(u12Var, 21, yle.u5, uleVar);
        u12Var.C2 = true;
        u12Var.setOverScrollMode(2);
        d65 d65Var = this.e;
        kn0Var3.j = d65Var;
        kn0Var4.j = d65Var;
        j65 a4 = di0.a(d65Var, v65Var3, a75Var, r12Var);
        this.f1 = a4;
        j65 c = di0.c(this.e, v65Var3, a75Var, r12Var, nm.M(72.0f), nm.M(96.0f), nm.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        in0 c2 = kn0Var3.c(t12Var, awg.g(uleVar), false);
        c2.s(nm.M(28.0f));
        c2.r(nm.M(7.0f));
        t12Var.setBackground(c2);
        u12Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        u12Var.setClipToOutline(true);
        int M7 = nm.M(11.0f);
        float M8 = nm.M(28.0f);
        hk hkVar = uif.a;
        u12Var.setOutlineProvider(new sif(M7, M8));
        u12Var.setImportantForAccessibility(1);
        t12Var.addView(u12Var, euh.g());
        this.d.addView(t12Var, euh.e(-1, 70, 81));
        u12Var.setOnItemClickListener(new k0(this, uleVar, (byte) 8));
        u12Var.setOnItemLongClickListener(new c12(this, (byte) 2));
        final byte b4 = 0;
        vo voVar = new vo(context, true, false, true);
        this.L2 = voVar;
        voVar.setVisibility(8);
        voVar.setAlpha(0.0f);
        voVar.setGravity(17);
        voVar.setTypeface(nm.o());
        int M9 = nm.M(16.0f);
        voVar.setPadding(M9, 0, M9, 0);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q32 q32Var;
                byte b32 = b4;
                w22 w22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = w22Var.i2;
                        if (j < 0 && (q32Var = (q32) w22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = q32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.k1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.k1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof bw6) {
                                        bw6 bw6Var = (bw6) entry.getValue();
                                        if (bw6Var.d()) {
                                            bw6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof ei8) {
                                                    ei8 ei8Var = (ei8) childAt;
                                                    if (ei8Var.getPhotoEntry() == bw6Var) {
                                                        ei8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                apa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            w22Var.r1(true);
                            nva nvaVar = w22Var.p2;
                            gva gvaVar2 = w22Var.k2;
                            an5 an5Var = w22Var.w2;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            an5 an5Var2 = new an5(w22Var.getContext(), 1);
                            w22Var.w2 = an5Var2;
                            an5Var2.v(nm.X2(fj6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            w22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            w22Var.w2.q(1.0f, -((w22Var.d.getWidth() - ((nvaVar.getWidth() / 2.0f) + (nvaVar.getX() + (gvaVar2.getMenu().getTranslationX() + gvaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            w22Var.w2.setTranslationY(((gvaVar2.getTranslationY() + w22Var.i3.f) + w22Var.N0()) - nm.M(54.0f));
                            an5 an5Var3 = w22Var.w2;
                            an5Var3.u0 = new bz1(w22Var, an5Var2, (byte) 5);
                            w22Var.d.addView(an5Var3, euh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(voVar, euh.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, euh.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = yle.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i6, uleVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q32 q32Var;
                byte b32 = b5;
                w22 w22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = w22Var.i2;
                        if (j < 0 && (q32Var = (q32) w22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = q32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.k1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.k1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof bw6) {
                                        bw6 bw6Var = (bw6) entry.getValue();
                                        if (bw6Var.d()) {
                                            bw6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof ei8) {
                                                    ei8 ei8Var = (ei8) childAt;
                                                    if (ei8Var.getPhotoEntry() == bw6Var) {
                                                        ei8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                apa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            w22Var.r1(true);
                            nva nvaVar = w22Var.p2;
                            gva gvaVar2 = w22Var.k2;
                            an5 an5Var = w22Var.w2;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            an5 an5Var2 = new an5(w22Var.getContext(), 1);
                            w22Var.w2 = an5Var2;
                            an5Var2.v(nm.X2(fj6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            w22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            w22Var.w2.q(1.0f, -((w22Var.d.getWidth() - ((nvaVar.getWidth() / 2.0f) + (nvaVar.getX() + (gvaVar2.getMenu().getTranslationX() + gvaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            w22Var.w2.setTranslationY(((gvaVar2.getTranslationY() + w22Var.i3.f) + w22Var.N0()) - nm.M(54.0f));
                            an5 an5Var3 = w22Var.w2;
                            an5Var3.u0 = new bz1(w22Var, an5Var2, (byte) 5);
                            w22Var.d.addView(an5Var3, euh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        t12 t12Var2 = new t12(this, context, b5);
        this.P1 = t12Var2;
        v12 v12Var = new v12(this, context);
        this.O1 = v12Var;
        t12Var2.addView(v12Var, euh.e(-1, -1, ex7.D1));
        in0 c3 = kn0Var4.c(g22Var, awg.o(uleVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        c3.v(nm.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        in0 c4 = kn0Var3.c(v12Var, awg.o(uleVar), false);
        this.N1 = c4;
        c4.s(nm.M(22.0f));
        c4.r(nm.M(7.0f));
        v12Var.setPadding(nm.M(7.0f), nm.M(5.0f), nm.M(7.0f), nm.M(5.0f));
        t12Var2.setWillNotDraw(false);
        t12Var2.setVisibility(4);
        t12Var2.setAlpha(0.0f);
        this.d.addView(t12Var2, euh.e(-1, -2, 83));
        t12Var2.setOnTouchListener(new q8((byte) 28));
        vo voVar2 = new vo(context, false, false, false);
        this.D0 = voVar2;
        voVar2.setAllowCancel(true);
        voVar2.setScaleProperty(0.6f);
        voVar2.setVisibility(8);
        voVar2.setTextSize(nm.M(15.0f));
        int i7 = yle.s6;
        ane.U(voVar2, i7, uleVar);
        voVar2.setTypeface(nm.o());
        voVar2.setGravity(17);
        v12Var.addView(voVar2, euh.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        qd qdVar = new qd(context);
        this.G0 = qdVar;
        imageView2.setImageDrawable(qdVar);
        imageView2.setScaleType(scaleType);
        int i8 = yle.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView2, i8, uleVar, mode2);
        int i9 = yle.c6;
        qw9 d05 = yle.d0(yle.u0(i9, this.a), 1, nm.M(16.0f));
        wme M10 = ane.M(i9);
        imageView2.setBackground(d05);
        ane.j(imageView2, d05, null, M10, uleVar);
        v12Var.addView(imageView2, euh.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(fj6.M0(2131755003, null));
        u0i.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                ule uleVar2 = uleVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        w22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = w22Var.n1;
                        s0.U1(null, eVar2, uleVar2);
                        PhotoViewer.s0().V1(w22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = w22Var.Z2;
                        boolean z4 = w22Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!w22Var.g3.Z()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = fib.w(w22Var.Q2, "webp");
                        Point point = nm.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        bw6 bw6Var = new bw6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(bw6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new q12(w22Var, bw6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (w22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, w22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        w12 w12Var = w22Var.Q1;
                        if (w12Var != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(w22Var.getContext(), uleVar2);
                            a1Var.l1(w12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y12 y12Var2 = w22Var2.b2;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var2 = w22Var2.Q1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y12 y12Var = w22Var.b2;
                        if (y12Var != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(w22Var.getContext(), uleVar2);
                            a1Var2.l1(y12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y12 y12Var2 = w22Var2.b2;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var2 = w22Var2.Q1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        this.O0 = mk7.w1(t9f.w0).J0();
        w12 w12Var = new w12(this, context, g22Var, uleVar);
        this.Q1 = w12Var;
        w12Var.N = true;
        w12Var.setKeyboardHost(kq6Var);
        w12Var.setHint(fj6.M0(2131754447, "AddCaption"));
        w12Var.v();
        w12Var.getEditText().setLayoutParams(euh.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        w12Var.getEditText().addTextChangedListener(new x12(this, (byte) 0));
        v12Var.addView(w12Var, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        v12Var.setClipChildren(false);
        t12Var2.setClipChildren(false);
        w12Var.setClipChildren(false);
        s12Var.setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(10.0f), nm.M(10.0f));
        s12Var.setWillNotDraw(false);
        y12 y12Var = new y12(this, context, g22Var, uleVar);
        this.b2 = y12Var;
        y12Var.N = true;
        y12Var.setKeyboardHost(kq6Var);
        y12Var.getEditText().addTextChangedListener(new z12(this, eVar));
        y12Var.getEditText().setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        y12Var.getEditText().setLayoutParams(euh.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        y12Var.getEditText().setTextSize(1, 17.0f);
        y12Var.getEmojiButton().setLayoutParams(euh.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        y12Var.setHint(fj6.M0(2131754447, "AddCaption"));
        s12Var.addView(y12Var, euh.e(-1, -2, ex7.D1));
        s12Var.setAlpha(0.0f);
        s12Var.setVisibility(8);
        w12Var.addView(imageView, euh.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        in0 c5 = kn0Var3.c(s12Var, awg.o(uleVar), false);
        c5.s(nm.M(22.0f));
        c5.r(nm.M(7.0f));
        s12Var.setBackground(c5);
        s12Var.setPadding(nm.M(11.0f), nm.M(9.0f), nm.M(11.0f), nm.M(9.0f));
        vo voVar3 = new vo(context, false, false, false);
        this.E0 = voVar3;
        voVar3.setScaleProperty(0.6f);
        voVar3.setVisibility(8);
        voVar3.setTextSize(nm.M(15.0f));
        ane.U(voVar3, i7, uleVar);
        voVar3.setTypeface(nm.o());
        voVar3.setGravity(17);
        voVar3.setAllowCancel(true);
        s12Var.addView(voVar3, euh.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        ane.s(imageView3, yle.Ie, uleVar, mode);
        y12Var.addView(imageView3, euh.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q32 q32Var;
                byte b32 = b7;
                w22 w22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = w22Var.i2;
                        if (j < 0 && (q32Var = (q32) w22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = q32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.k1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.k1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof bw6) {
                                        bw6 bw6Var = (bw6) entry.getValue();
                                        if (bw6Var.d()) {
                                            bw6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof ei8) {
                                                    ei8 ei8Var = (ei8) childAt;
                                                    if (ei8Var.getPhotoEntry() == bw6Var) {
                                                        ei8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                apa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            w22Var.r1(true);
                            nva nvaVar = w22Var.p2;
                            gva gvaVar2 = w22Var.k2;
                            an5 an5Var = w22Var.w2;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            an5 an5Var2 = new an5(w22Var.getContext(), 1);
                            w22Var.w2 = an5Var2;
                            an5Var2.v(nm.X2(fj6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            w22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            w22Var.w2.q(1.0f, -((w22Var.d.getWidth() - ((nvaVar.getWidth() / 2.0f) + (nvaVar.getX() + (gvaVar2.getMenu().getTranslationX() + gvaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            w22Var.w2.setTranslationY(((gvaVar2.getTranslationY() + w22Var.i3.f) + w22Var.N0()) - nm.M(54.0f));
                            an5 an5Var3 = w22Var.w2;
                            an5Var3.u0 = new bz1(w22Var, an5Var2, (byte) 5);
                            w22Var.d.addView(an5Var3, euh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        qd qdVar2 = new qd(context);
        this.I0 = qdVar2;
        imageView4.setImageDrawable(qdVar2);
        imageView4.setScaleType(scaleType);
        ane.s(imageView4, i8, uleVar, mode2);
        qw9 d06 = yle.d0(yle.u0(i9, this.a), 1, nm.M(16.0f));
        wme M11 = ane.M(i9);
        imageView4.setBackground(d06);
        ane.j(imageView4, d06, null, M11, uleVar);
        s12Var.addView(imageView4, euh.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(fj6.M0(2131755003, null));
        u0i.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                ule uleVar2 = uleVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        w22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = w22Var.n1;
                        s0.U1(null, eVar2, uleVar2);
                        PhotoViewer.s0().V1(w22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = w22Var.Z2;
                        boolean z4 = w22Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!w22Var.g3.Z()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = fib.w(w22Var.Q2, "webp");
                        Point point = nm.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        bw6 bw6Var = new bw6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(bw6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new q12(w22Var, bw6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (w22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, w22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        w12 w12Var2 = w22Var.Q1;
                        if (w12Var2 != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(w22Var.getContext(), uleVar2);
                            a1Var.l1(w12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y12 y12Var2 = w22Var2.b2;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var22 = w22Var2.Q1;
                                            w12Var22.setText(charSequence);
                                            w12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y12 y12Var2 = w22Var.b2;
                        if (y12Var2 != null) {
                            mk7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(w22Var.getContext(), uleVar2);
                            a1Var2.l1(y12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new ubf() { // from class: h12
                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y12 y12Var22 = w22Var2.b2;
                                            y12Var22.setText(charSequence);
                                            y12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w12 w12Var22 = w22Var2.Q1;
                                            w12Var22.setText(charSequence);
                                            w12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(w22Var.d1, w22Var.O2 != null, new i12(w22Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        t12 t12Var3 = new t12(this, context, b8);
        this.T1 = t12Var3;
        t12Var3.setFocusable(true);
        t12Var3.setFocusableInTouchMode(true);
        t12Var3.setVisibility(4);
        t12Var3.setScaleX(0.2f);
        t12Var3.setScaleY(0.2f);
        t12Var3.setAlpha(0.0f);
        t12Var3.setClipChildren(false);
        t12Var3.setClipToPadding(false);
        this.d.addView(t12Var3, euh.e(ex7.u1, 50, 85));
        a22 a22Var = new a22(this, uleVar, context);
        this.U1 = a22Var;
        a22Var.setImportantForAccessibility(2);
        t12Var3.addView(a22Var, euh.e(-1, -1, ex7.D1));
        a22Var.setTranslationX(this.w);
        int M12 = nm.M(52.0f);
        int M13 = nm.M(38.0f);
        a22Var.O = M12;
        a22Var.P = M13;
        float M14 = nm.M(7.0f);
        float M15 = nm.M(6.0f);
        a22Var.S = M14;
        a22Var.T = M15;
        a22Var.w0 = true;
        final byte b9 = 3;
        a22Var.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q32 q32Var;
                byte b32 = b9;
                w22 w22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = w22Var.i2;
                        if (j < 0 && (q32Var = (q32) w22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = q32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.k1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.k1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof bw6) {
                                        bw6 bw6Var = (bw6) entry.getValue();
                                        if (bw6Var.d()) {
                                            bw6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof ei8) {
                                                    ei8 ei8Var = (ei8) childAt;
                                                    if (ei8Var.getPhotoEntry() == bw6Var) {
                                                        ei8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                apa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            w22Var.r1(true);
                            nva nvaVar = w22Var.p2;
                            gva gvaVar2 = w22Var.k2;
                            an5 an5Var = w22Var.w2;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            an5 an5Var2 = new an5(w22Var.getContext(), 1);
                            w22Var.w2 = an5Var2;
                            an5Var2.v(nm.X2(fj6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            w22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            w22Var.w2.q(1.0f, -((w22Var.d.getWidth() - ((nvaVar.getWidth() / 2.0f) + (nvaVar.getX() + (gvaVar2.getMenu().getTranslationX() + gvaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            w22Var.w2.setTranslationY(((gvaVar2.getTranslationY() + w22Var.i3.f) + w22Var.N0()) - nm.M(54.0f));
                            an5 an5Var3 = w22Var.w2;
                            an5Var3.u0 = new bz1(w22Var, an5Var2, (byte) 5);
                            w22Var.d.addView(an5Var3, euh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        a22Var.setOnLongClickListener(new mn1(this, context, uleVar, eVar, (byte) 1));
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        r12 r12Var2 = new r12(this, context, (byte) 1);
        r12Var2.setAlpha(0.0f);
        r12Var2.setScaleX(0.2f);
        r12Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        r98 r98Var = new r98(context);
        this.W0 = r98Var;
        this.d.addView(r98Var, euh.c(-1.0f, -1));
        nn0 nn0Var = new nn0(uleVar);
        nn0Var.e = new c12(this, (byte) 4);
        nn0Var.c = new c12(this, (byte) 5);
        nn0Var.d = new c12(this, (byte) 6);
        nn0Var.b = new c12(this, (byte) 7);
        float O = nm.O(3.3333333f);
        float O2 = nm.O(0.6666667f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(1.0f);
        float O4 = nm.O(0.6666667f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        aVar.U(kn0Var3, nn0Var, false);
        gvaVar.d0 = kn0Var3;
        gvaVar.e0 = nn0Var;
        gvaVar.C();
        gvaVar.setMenuGlassColorProvider(awg.m(uleVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(kn0Var3, nn0Var);
        if (e75Var5 != null && e75Var4 != null) {
            b75 b75Var = new b75(e75Var5, e75Var4);
            kn0 kn0Var5 = new kn0(b75Var, e75Var4, a75Var);
            kn0Var5.k = true;
            int M16 = nm.M(48.0f);
            kn0Var5.d = M16;
            kn0Var5.e = M16;
            kn0Var5.j = this.e;
            gvaVar.E0 = kn0Var5;
            gvaVar.F0 = b75Var;
        }
        wk9Var.c(1L, false);
        this.e.i(this.d);
        d65 d65Var2 = this.e;
        d65Var2.a = new c12(this, (byte) 8);
        if (s55Var != null) {
            d65Var2.p = new c12(this, (byte) 9);
            ur urVar = d65Var2.q;
            if (urVar == null) {
                urVar = new ur();
                urVar.c = new float[64];
                urVar.d = new float[64];
                i = -1;
                urVar.b = -1;
                d65Var2.q = urVar;
            } else {
                i = -1;
            }
            urVar.b = i;
        }
    }

    public static boolean I(k22 k22Var) {
        return (k22Var == null || k22Var.getImeMode() != 0 || k22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(k22 k22Var) {
        if (k22Var != null) {
            int i = ane.b;
            Object tag = k22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                ane.c0(k22Var, true);
                k22Var.i();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public static float j1(k22 k22Var) {
        return (k22Var == null || k22Var.a0()) ? 1.0f : 0.0f;
    }

    public static void z(yz yzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = yzVar.A.isEmpty();
        RectF rectF = yzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        yzVar.B = Math.max(yzVar.B, f2);
    }

    public static boolean z0(k2d k2dVar) {
        return (k2dVar == null || faf.D(k2dVar) || faf.v(k2dVar) || faf.z(k2dVar) || faf.C(k2dVar.id) || faf.B(k2dVar) || faf.u(k2dVar) || k2dVar.id == 489000 || mk7.O2(k2dVar)) ? false : true;
    }

    public final void A(k22 k22Var) {
        float j1 = j1(k22Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new d12(this, (byte) 2));
        ofFloat.addListener(new rz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i63.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        q22 q22Var = this.g3;
        if (q22Var == null || this.D2) {
            return;
        }
        boolean Z = q22Var.Z();
        this.D2 = true;
        nm.i3(new lh7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), Z ? 200L : 0L);
    }

    public final void B() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.K1.c(j0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        yle.B1(p0, drawable);
        this.i4 = p0;
        M(p0);
        D(true);
        this.d.invalidate();
    }

    public final void C(yz yzVar) {
        gva gvaVar = this.k2;
        if (gvaVar != null) {
            gvaVar.setTranslationY(yzVar.D - yzVar.f);
            View backButton = gvaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = yzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = yzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            gvaVar.setForceSkipTouches(yzVar.l < 0.5f);
            if (gvaVar.getDoneButton() != null) {
                gvaVar.c0(1.0f - yzVar.l, m0() - nm.M(7.0f), nm.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        ex7.f(i2).n(this, ex7.V0);
        ex7.f(i2).n(this, ex7.f5);
        ex7.f(i2).n(this, ex7.o5);
        ex7.f(i2).n(this, ex7.H1);
        this.Z0 = true;
        w12 w12Var = this.Q1;
        if (w12Var != null) {
            w12Var.q();
        }
        y12 y12Var = this.b2;
        if (y12Var != null) {
            y12Var.q();
        }
    }

    public final void D(boolean z) {
        k22 k22Var;
        CharSequence charSequence;
        p72 p72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        gva gvaVar = this.k2;
        if (gvaVar != null) {
            fva fvaVar = gvaVar.c;
            o52 o52Var = this.l2;
            if (o52Var == null || (k22Var = this.K1) == null) {
                return;
            }
            k22 k22Var2 = this.L1;
            k22 k22Var3 = (k22Var2 == null || o52Var.d != 0.0f) ? k22Var : k22Var2;
            r22 headerSpec = k22Var3.getHeaderSpec();
            k22 k22Var4 = this.m4;
            boolean z2 = k22Var3 != k22Var4 && (k22Var4 == null || (p72Var = this.z1) == null || !((k22Var3 == (chatAttachAlertPhotoLayout = this.s1) && k22Var4 == p72Var) || (k22Var3 == p72Var && k22Var4 == chatAttachAlertPhotoLayout)));
            if (o52Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !k22Var3.b0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            k22 k22Var5 = this.m4;
            if (k22Var5 != k22Var3) {
                this.m4 = k22Var3;
                if (k22Var5 != null) {
                    k22Var5.A(false);
                }
                k22Var3.A(true);
            }
            boolean z3 = o52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || gvaVar.getAlpha() <= 0.0f) {
                    gvaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (gvaVar.O()) {
                        fvaVar.n = b;
                        fvaVar.f(charSequence, z5, 150L, i63.h);
                        fvaVar.a(0);
                    } else {
                        gvaVar.setTitle(charSequence);
                        gvaVar.g0(b, fvaVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                gvaVar.g0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    gvaVar.setBackButtonImage(i);
                } else {
                    gvaVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Z(headerSpec.g, z);
            this.p2.Z(headerSpec.h, z);
            this.q2.Z(false, z);
            this.r2.Z(headerSpec.i, z);
            if (headerSpec.j) {
                if (gvaVar.getDoneButton() == null) {
                    gvaVar.D(40, fj6.M0(2131751676, null), iva.b, hva.b);
                    gvaVar.c0(1.0f - this.i3.l, m0() - nm.M(7.0f), nm.M(7.0f));
                }
                gvaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                jva jvaVar = gvaVar.n;
                if (jvaVar != null) {
                    gvaVar.removeView(jvaVar);
                    gvaVar.n = null;
                    gvaVar.t();
                    gvaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && k22Var3.b0(), z);
        }
    }

    public final void D0() {
        if (this.Q || this.d == null || this.K1 == null) {
            return;
        }
        M0();
    }

    public final void E(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            s22 s22Var = this.r3;
            if (i == s22Var.a && round == s22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                t12 t12Var = this.E2;
                view.offsetTopAndBottom((view == t12Var ? s22Var.b : s22Var.a) - (view == t12Var ? round : i));
            }
            s22Var.a = i;
            s22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(wrb wrbVar, k2d k2dVar) {
        String r = wrbVar != null ? wrbVar.short_name : faf.r(k2dVar);
        ArrayList<wrb> arrayList = zz6.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wrb wrbVar2 = arrayList.get(i);
            i++;
            if (wrbVar2.bot_id == k2dVar.id) {
                break;
            }
        }
        String a0 = fj6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = fj6.M0(2131752944, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (wrbVar == null) {
            a0 = fj6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        zeVar.X = nm.X2(a0);
        alertDialog$Builder.j(fj6.M0(2131747363, "OK"), new ag((Object) this, (Object) wrbVar, (Object) k2dVar, (byte) 20));
        nu8.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F() {
        nm.t3(this, 0, false, null);
        nm.n3(this, ((double) nm.B(p0())) > 0.721d);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i >= k22VarArr.length) {
                this.j3 = true;
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.L();
            }
            i++;
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            Q();
            return;
        }
        if (i == 3) {
            P();
            return;
        }
        if (i == 4) {
            P();
            return;
        }
        if (i == 5) {
            P();
            a22 a22Var = this.U1;
            if (a22Var != null) {
                a22Var.setEphemeralFactor(f);
                a22Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            o52 o52Var = this.l2;
            if (o52Var != null && o52Var.e != f) {
                o52Var.e = f;
                o52Var.a();
            }
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.invalidate();
            }
        }
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.Z();
        }
        p22 p22Var = this.H2;
        if (p22Var != null) {
            p22Var.f();
        }
    }

    public final void H() {
        j65 j65Var;
        r62 r62Var;
        int i;
        yz yzVar = this.i3;
        gva gvaVar = this.k2;
        if (gvaVar != null) {
            gvaVar.setRowHeight(yzVar.C);
        }
        r12 r12Var = this.h1;
        if (r12Var != null && (j65Var = this.f1) != null) {
            int left = r12Var.getLeft();
            int top = r12Var.getTop();
            int i2 = yzVar.h;
            int max = (int) Math.max(yzVar.u, 0.0f);
            int i3 = yzVar.i;
            int ceil = (int) Math.ceil(yzVar.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            j65Var.setBounds(rect);
            j65Var.setAlpha((int) (yzVar.F * 255.0f));
            rect.set(yzVar.h, (int) Math.floor(yzVar.G), yzVar.i, yzVar.e);
            rect.offset(i4, i5);
            j65 j65Var2 = this.g1;
            j65Var2.setBounds(rect);
            j65Var2.setAlpha((int) (yzVar.H * 255.0f));
            r12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (r62Var = chatAttachAlertPhotoLayout.T) != null && r62Var.getFastScroll() != null && r62Var.getFastScroll().l0 != (i = ((int) (yzVar.E - yzVar.f)) + chatAttachAlertPhotoLayout.S1)) {
                r62Var.getFastScroll().l0 = i;
                if (r62Var.h1 != null && r62Var.getMeasuredHeight() != 0) {
                    r62Var.r1();
                    r62Var.q1(r62Var.getTop());
                    r62Var.h1.invalidate();
                }
            }
        }
        C(yzVar);
        s12 s12Var = this.a2;
        if (s12Var != null && s12Var.getVisibility() == 0) {
            u1();
        }
        if (yzVar.m && this.L1 != null) {
            k22 k22Var = this.K1;
            float f = yzVar.u - yzVar.q;
            if (k22Var.getTranslationY() != f) {
                k22Var.setTranslationY(f);
                k22Var.u();
            }
            k22 k22Var2 = this.L1;
            float f2 = yzVar.u - yzVar.k[1];
            if (k22Var2.getTranslationY() != f2) {
                k22Var2.setTranslationY(f2);
                k22Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            k22 k22Var3 = i6 == 0 ? this.K1 : this.L1;
            if (k22Var3 != null) {
                k22Var3.Q(yzVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        dc7 dc7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (dc7Var != null && dc7Var.F5() && !qe2.z(i, 24, dc7.E0(this.O2.k)) && (eVar instanceof yv1)) {
            yv1 yv1Var = (yv1) eVar;
            ne7 ne7Var = yv1Var.D5;
            if (ne7Var == null) {
                ne7Var = ne7.b(this.O2.k.suggested_post);
            }
            if (!h7b.R(i, ne7Var.a)) {
                yv1Var.Nc(ne7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            nm.E3(this.D0);
            nm.E3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (mk7.w1(i).R3() || mk7.w1(i).r4.z1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof yv1)) {
            yv1 yv1Var2 = (yv1) eVar;
            if (yv1Var2.f8()) {
                j75 I = qk.I(getContext(), yv1Var2.a(), new c12(this, (byte) 13), this.a);
                this.q1 = I != null ? (dz0) I.b : null;
                return;
            }
        }
        k22 k22Var = this.K1;
        if (k22Var == this.s1 || k22Var == this.z1) {
            R0(true, 0, 0, this.Z1, w0());
        } else {
            if (k22Var.X(true, 0, 0, this.Z1, w0())) {
                return;
            }
            this.I4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !K()) {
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
        if (i == 6 && nm.L1(eVar)) {
            if (this.x1 == null) {
                b62 b62Var = new b62(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = b62Var;
                this.I1[5] = b62Var;
                z52 z52Var = this.y4;
                if (z52Var != null) {
                    b62Var.setDelegate(z52Var);
                } else if (eVar instanceof yv1) {
                    b62Var.setDelegate(new c12(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final void J() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        ule uleVar = this.a;
        if (!z2 && z) {
            j92 j92Var = new j92(3, this, uleVar, getContext());
            this.X0 = j92Var;
            d1(j92Var);
        }
        int i = 1;
        if (this.u1 == null) {
            g32 g32Var = new g32(this, uleVar, getContext());
            this.u1 = g32Var;
            this.I1[3] = g32Var;
            g32Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new c12(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            bxb bxbVar = ((yv1) eVar).e;
            g32 g32Var2 = this.u1;
            if ((bxbVar == null || qe2.N(bxbVar) || !bxbVar.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            g32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K() {
        e eVar = this.n1;
        return (eVar instanceof yv1) && ((yv1) eVar).c5();
    }

    public final void K0() {
        boolean z = this.X2;
        ule uleVar = this.a;
        if (!z) {
            j92 j92Var = new j92(5, this, uleVar, getContext());
            this.X0 = j92Var;
            d1(j92Var);
        }
        if (this.t1 == null) {
            j42 j42Var = new j42(this, uleVar, getContext());
            this.t1 = j42Var;
            this.I1[2] = j42Var;
            j42Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new oag(this));
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            bxb bxbVar = ((yv1) eVar).e;
            this.t1.setMultipleSelectionAllowed(bxbVar == null || qe2.N(bxbVar) || !bxbVar.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof yv1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.Q2, ((yv1) eVar).a(), eVar, charSequence);
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        ule uleVar = this.a;
        if (!z2 && z) {
            j92 j92Var = new j92(4, this, uleVar, getContext());
            this.X0 = j92Var;
            d1(j92Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            c52 c52Var = new c52(this.R0 ? 2 : 0, this, uleVar, getContext());
            this.y1 = c52Var;
            this.I1[4] = c52Var;
            c52Var.setDelegate(new f22(this));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof yv1) {
                bxb bxbVar = ((yv1) eVar).e;
                c52 c52Var2 = this.y1;
                if ((bxbVar == null || qe2.N(bxbVar) || !bxbVar.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                c52Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                c52 c52Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                c52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        c52 c52Var4 = this.y1;
        c52Var4.u0 = this.R0;
        if (z) {
            d1(c52Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            k22 k22Var = this.L1;
            if (k22Var == null) {
                k22Var = this.K1;
            }
            if ((k22Var instanceof q32) && (customActionBarColorKey = ((q32) k22Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = yle.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        a75 a75Var = this.M4;
        if (a75Var.b != i) {
            a75Var.a(i);
            o1();
            r12 r12Var = this.h1;
            if (r12Var != null) {
                r12Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && r0() > this.W.e && !this.V0 && this.L1 == null && I(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int o0 = o0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - o0, ex7.Y3, i63.h);
        }
    }

    public final void N() {
        u12 u12Var = this.F2;
        if (u12Var == null) {
            return;
        }
        int childCount = u12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            u12Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? yle.Qg : yle.d5;
        vy0 vy0Var = this.y2;
        ule uleVar = this.a;
        ane.X(vy0Var, i3, uleVar);
        int u0 = yle.u0(z ? yle.Qg : yle.d5, uleVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        r7 r7Var = this.t2;
        if (z2) {
            r7Var.setIconColor(u0);
        }
        yle.B1(yle.u0(z ? yle.Rg : yle.C5, uleVar), r7Var.getBackground());
        int i4 = yle.y8;
        r7Var.P(yle.u0(i4, uleVar), false);
        r7Var.P(yle.u0(i4, uleVar), true);
        r7Var.J(yle.u0(yle.A8, uleVar));
        r7 r7Var2 = this.v2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(u0);
        }
        r7 r7Var3 = this.x2;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(u0);
            }
            yle.B1(yle.u0(z ? yle.Rg : yle.C5, uleVar), r7Var3.getBackground());
        }
        w12 w12Var = this.Q1;
        ule uleVar2 = w12Var.P;
        ux3 ux3Var = w12Var.a;
        int i5 = w12Var.O;
        if (i5 == 0) {
            ux3Var.setHintTextColor(yle.u0(yle.B6, uleVar2));
            int i6 = yle.A6;
            ux3Var.setCursorColor(yle.u0(i6, uleVar2));
            ux3Var.setTextColor(yle.u0(i6, uleVar2));
        } else if (i5 == 2 || i5 == 3) {
            ux3Var.setHintTextColor(-1929379841);
            ux3Var.setTextColor(-1);
            ux3Var.setCursorColor(-1);
            ux3Var.setHandlesColor(-1);
            ux3Var.setHighlightColor(822083583);
            ux3Var.H = -1;
        } else {
            ux3Var.setHintTextColor(yle.u0(yle.n5, uleVar2));
            ux3Var.setTextColor(yle.u0(yle.d5, uleVar2));
        }
        w12Var.c.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.Ie, uleVar2), PorterDuff.Mode.MULTIPLY));
        vx3 vx3Var = w12Var.d;
        if (vx3Var != null) {
            vx3Var.updateColors();
        }
        ane.l(u12Var, 21, yle.u5, uleVar);
        int i7 = z ? yle.Qg : yle.d5;
        a aVar = this.j2;
        ane.l(aVar, 1, i7, uleVar);
        ane.l(aVar, 3, z ? yle.Rg : yle.C5, uleVar);
        ane.l(aVar, 5, z ? yle.Qg : yle.d5, uleVar);
        v1();
        int p0 = p0();
        yle.B1(p0, this.r);
        this.i4 = p0;
        M(p0);
        this.d.invalidate();
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i >= k22VarArr.length) {
                F();
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.i();
            }
            i++;
        }
    }

    public final int N0() {
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = nm.M(configuration.screenWidthDp);
            i2 = nm.M(configuration.screenHeightDp);
        }
        return nm.M(Math.min(i, i2) >= nm.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (dc7.q3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof yv1)) {
            return;
        }
        yv1 yv1Var = (yv1) eVar;
        ay3 ay3Var = this.k1 ? this.b2 : this.Q1;
        String obj = ay3Var != null ? ay3Var.getText().toString() : null;
        if (this.O2 == null) {
            k22 k22Var = this.K1;
            z2 = true;
            if (k22Var != null) {
            }
            if (v74.g(this.Q2).e(obj, yv1Var.C8) <= 0) {
                dc7 dc7Var = yv1Var.K5;
                if (dc7Var != null) {
                }
            }
            this.A0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.A0.a(z2, z);
        if (z2) {
        }
    }

    public final void P() {
        ru4.d(this.R1, mob.C(this.y0.e, this.z0.e, joh.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        g22 g22Var = this.d;
        if (g22Var != null) {
            g22Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof sza) {
                ((sza) obj).d();
            }
        }
        J();
        k22 k22Var = this.m4;
        this.m4 = null;
        if (k22Var != null) {
            k22Var.A(false);
        }
        R();
        gva gvaVar = this.k2;
        if (gvaVar != null) {
            gvaVar.x(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            q32 q32Var = (q32) longSparseArray.valueAt(i);
            if (q32Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(q32Var)) {
                    arrayList.add(q32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i2 >= k22VarArr.length) {
                break;
            }
            k22 k22Var2 = k22VarArr[i2];
            if (k22Var2 != null) {
                k22Var2.w();
                this.d.removeView(k22VarArr[i2]);
                k22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = cif.a;
            shf.c(fragmentView);
        }
    }

    public final void Q() {
        a22 a22Var = this.U1;
        t12 t12Var = this.T1;
        s12 s12Var = this.a2;
        if (s12Var == null || s12Var.getVisibility() != 0 || s12Var.getAlpha() == 0.0f) {
            t12Var.setTranslationY(0.0f);
            a22Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(nm.V1(-1.0f, 1.0f, f));
        a22Var.setAlpha(abs * abs * abs * abs);
        t12Var.setTranslationY(nm.V1(0.0f, ((s12Var.getTranslationY() + s12Var.getTop()) - t12Var.getTop()) + nm.M(8.0f), i63.j.getInterpolation(f)));
    }

    public final void Q0() {
        g22 g22Var;
        J();
        this.O3 = false;
        if (g0() != null) {
            E(0);
        }
        s22 s22Var = this.r3;
        s22Var.a = 0;
        s22Var.b = 0;
        s22Var.c = 0;
        s22Var.d = 0;
        s22Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        k22 k22Var = this.x3;
        if (k22Var != null) {
            this.x3 = null;
            k22Var.H();
        }
        this.y3 = false;
        k22 k22Var2 = this.K1;
        if (k22Var2 != null) {
            k22Var2.E();
        }
        k22 k22Var3 = this.L1;
        if (k22Var3 != null && k22Var3 != this.K1) {
            k22Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (g22Var = this.d) != null) {
            g22Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        w12 w12Var = this.Q1;
        if (w12Var != null && this.J4 != null) {
            l1();
        }
        if (w12Var != null) {
            w12Var.s(false);
            w12Var.e();
        }
        y12 y12Var = this.b2;
        if (y12Var != null) {
            y12Var.s(false);
            y12Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        gva gvaVar = this.k2;
        if (gvaVar == null || !gvaVar.Q) {
            return;
        }
        gvaVar.y(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            bxb bxbVar = yv1Var.e;
            if (yv1Var.i() != null || ((qe2.T(bxbVar) && bxbVar.megagroup) || !qe2.T(bxbVar))) {
                mk7.w1(this.Q2).c4.edit().putBoolean("silent_" + yv1Var.a(), !z).commit();
            }
        }
        if (L(j0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.r1(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        k22 k22Var = this.K1;
        return qk.Y(this.Q2, k0, f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 1), new ubf() { // from class: m12
            @Override // ubf
            public final void a(Object obj) {
                w22 w22Var = w22.this;
                w22Var.P2 = true;
                w22Var.g3.r1(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void S() {
        float f;
        int i;
        boolean z;
        float f2;
        s12 s12Var;
        ?? r5;
        v12 v12Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        yz yzVar = this.i3;
        yzVar.K = 0;
        RectF rectF = yzVar.A;
        RectF rectF2 = yzVar.y;
        int[] iArr = yzVar.b;
        float[] fArr = yzVar.k;
        yzVar.C = N0();
        uz uzVar = this.b;
        yzVar.a(uzVar.getWidth());
        yzVar.c = uzVar.getHeight();
        yzVar.d = this.d.getWidth();
        yzVar.e = this.d.getHeight();
        boolean z2 = this.o1;
        yzVar.f = z2 ? 0 : this.W.c;
        yzVar.g = this.W.e;
        int i2 = this.w;
        yzVar.h = i2;
        yzVar.i = this.d.getWidth() - i2;
        yzVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (yzVar.f + iArr[i3]) - yzVar.j;
        }
        k22 k22Var = this.L1;
        boolean z3 = k22Var != null && ((this.K1 instanceof p72) || (k22Var instanceof p72));
        yzVar.r = z3;
        yzVar.s = z3 ? this.l1 : 0.0f;
        o52 o52Var = this.l2;
        yzVar.l = o52Var != null ? o52Var.d : 0.0f;
        yzVar.a(this.j4);
        if (yzVar.m) {
            float f3 = yzVar.p;
            f = (nm.M(78.0f) * yzVar.o) + sh4.z(fArr[1], f3, yzVar.n, f3);
        } else if (yzVar.r) {
            float f4 = fArr[0];
            f = sh4.z(fArr[1], f4, yzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = yzVar.l;
        yzVar.u = sh4.z(0.0f, max, f5, max) - yzVar.t;
        yzVar.v = 1.0f - f5;
        int i4 = this.i4;
        yzVar.w = i4;
        yzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = nm.M(7.0f);
        rectF2.setEmpty();
        yzVar.z = 0.0f;
        s12 s12Var2 = this.a2;
        if (s12Var2 == null || s12Var2.getVisibility() != 0 || s12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(yzVar) + s12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(s12Var2.getX() + f6, s0 + f6, (s12Var2.getX() + s12Var2.getWidth()) - f6, (s0 + s12Var2.getHeight()) - f6);
            yzVar.z = s12Var2.getAlpha();
        }
        rectF.setEmpty();
        yzVar.B = 0.0f;
        t12 t12Var = this.E2;
        if (t12Var != null) {
            s12Var = s12Var2;
            z(yzVar, t12Var, t12Var.getY(), M, M, t12Var.getAlpha());
        } else {
            s12Var = s12Var2;
        }
        t12 t12Var2 = this.P1;
        if (t12Var2 != null && (v12Var = this.O1) != null && v12Var.getAlpha() > 0.0f) {
            z(yzVar, t12Var2, t12Var2.getY(), M + v12Var.getTop() + ((int) this.c3), 0, t12Var2.getAlpha() * v12Var.getAlpha());
        }
        t12 t12Var3 = this.T1;
        if (t12Var3 != null) {
            float f7 = (s12Var == null || s12Var.getVisibility() != 0 || s12Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                z(yzVar, t12Var3, t12Var3.getTop(), 0, 0, (f2 - f7) * t12Var3.getAlpha());
            }
        }
        vo voVar = this.L2;
        if (voVar != null) {
            int i5 = i;
            z(yzVar, voVar, voVar.getY(), i5 == true ? 1 : 0, i, voVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        yzVar.a((int) this.d0);
        yzVar.D = Math.max(yzVar.f, yzVar.u - nm.M(f2));
        k22 k22Var2 = this.L1;
        if (k22Var2 == null || o52Var == null || o52Var.d != 0.0f) {
            k22Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        k22 k22Var3 = this.L1;
        if (k22Var3 != null) {
            f8 = sh4.z(k22Var3.k() ? 0.0f : f2, f8, yzVar.m ? yzVar.n : yzVar.r ? yzVar.s : f2, f8);
        }
        float M2 = nm.M(6.0f) + N0() + yzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = sh4.z(rectF2.bottom + nm.M(5.33f), M2, yzVar.z, M2);
        }
        yzVar.E = M2;
        yzVar.F = (k22Var2.l() || o52Var == null || !o52Var.h || !o52Var.g) ? 0.0f : o52Var.d;
        yzVar.G = rectF.isEmpty() ? yzVar.e : rectF.top - nm.M(9.0f);
        yzVar.H = yzVar.B * f8;
        k22 k22Var4 = this.K1;
        k22 k22Var5 = this.L1;
        yzVar.a(iArr[r5]);
        yzVar.a(iArr[z]);
        yzVar.a(yzVar.c);
        yzVar.a(yzVar.d);
        yzVar.a(yzVar.e);
        yzVar.a(yzVar.f);
        yzVar.a(yzVar.g);
        yzVar.a(yzVar.h);
        yzVar.a(yzVar.i);
        yzVar.a(yzVar.j);
        yzVar.a(fArr[r5]);
        yzVar.a(fArr[z]);
        yzVar.a(yzVar.l);
        yzVar.a(yzVar.m ? f2 : 0.0f);
        yzVar.a(yzVar.n);
        yzVar.a(yzVar.o);
        yzVar.a(yzVar.p);
        yzVar.a(yzVar.q);
        yzVar.a(yzVar.r ? f2 : 0.0f);
        yzVar.a(yzVar.s);
        yzVar.a(yzVar.t);
        yzVar.a(yzVar.u);
        yzVar.a(yzVar.v);
        yzVar.a(yzVar.w >>> 16);
        yzVar.a(yzVar.w & 65535);
        yzVar.a(yzVar.x ? f2 : 0.0f);
        yzVar.a(rectF2.left);
        yzVar.a(rectF2.top);
        yzVar.a(rectF2.right);
        yzVar.a(rectF2.bottom);
        yzVar.a(yzVar.z);
        yzVar.a(rectF.left);
        yzVar.a(rectF.top);
        yzVar.a(rectF.right);
        yzVar.a(rectF.bottom);
        yzVar.a(yzVar.B);
        yzVar.a(yzVar.C);
        yzVar.a(yzVar.D);
        yzVar.a(yzVar.E);
        yzVar.a(yzVar.F);
        yzVar.a(yzVar.G);
        yzVar.a(yzVar.H);
        boolean z4 = (k22Var4 == yzVar.M && k22Var5 == yzVar.N && yzVar.K == yzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= yzVar.K) {
                    break;
                }
                if (Float.compare(yzVar.I[i6], yzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = yzVar.J;
        yzVar.J = yzVar.I;
        yzVar.I = fArr2;
        yzVar.L = yzVar.K;
        yzVar.M = k22Var4;
        yzVar.N = k22Var5;
        if (z4) {
            yzVar.a++;
            this.f4 = z;
            try {
                H();
            } finally {
                this.f4 = r5;
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        fm1 fm1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(fm1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(fm1Var);
    }

    public final void T() {
        bd1 bd1Var = new bd1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = bd1Var;
        bd1Var.p(new j75((Object) this, (byte) 20));
        g22 g22Var = this.d;
        g22Var.addView(this.J4, g22Var.indexOfChild(this.P1), euh.e(-1, -1, 83));
        bd1 bd1Var2 = this.J4;
        bd1Var2.getAdapter().c = false;
        bd1Var2.getAdapter().d = false;
        bd1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            bd1Var2.getAdapter().q0 = false;
            yv1 yv1Var = (yv1) eVar;
            d97 adapter = bd1Var2.getAdapter();
            yv1Var.i();
            bxb bxbVar = yv1Var.e;
            adapter.getClass();
            adapter.p0 = bxbVar;
            bd1Var2.getAdapter().V(yv1Var.y8);
            bd1Var2.getAdapter().i0 = yv1Var.e != null;
        } else {
            bd1Var2.getAdapter().q0 = true;
            bd1Var2.getAdapter().V(null);
            bd1Var2.getAdapter().i0 = false;
        }
        bd1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        ay3 j0 = j0();
        this.k1 = z;
        ay3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        k22 k22Var = this.K1;
        final boolean z4 = this.k1 && (k22Var == this.s1 || k22Var == this.z1);
        s12 s12Var = this.a2;
        v12 v12Var = this.O1;
        if (z2) {
            s12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = s12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).setUpdateListener(new d12(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: e12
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
                                w22Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.a2.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
            v12Var.setVisibility(0);
            v12Var.animate().translationY((z4 || !z3) ? v12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i63Var).setUpdateListener(new d12(this, r3)).withEndAction(new Runnable(this) { // from class: e12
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
                                w22Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.a2.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            s12Var.setVisibility((z4 && z3) ? 0 : 8);
            s12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            v12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            v12Var.setTranslationY((z4 || !z3) ? v12Var.getMeasuredHeight() : 0.0f);
            v12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(nn.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        nm.h3(new rs0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            q32 q32Var = (q32) arrayList.get(size);
            if ((q32Var != this.K1 || this.Q) && q32Var != this.L1) {
                arrayList.remove(size);
                q32Var.w();
                ViewParent parent = q32Var.getParent();
                g22 g22Var = this.d;
                if (parent == g22Var) {
                    g22Var.removeView(q32Var);
                }
            }
        }
    }

    public final void U0(int i, dc7 dc7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (dc7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.O2 == dc7Var && this.N2 == i) {
            return;
        }
        this.O2 = dc7Var;
        if (dc7Var != null && dc7Var.L2()) {
            i = this.O2.W3() ? 2 : this.O2.i3() ? 1 : 0;
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    @Override // lc4
    public final void V(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        n52 n52Var = this.F1;
        if (n52Var != null) {
            n52Var.setSendTransitionProgress(f);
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
        this.I4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        g22 g22Var;
        fo0 fo0Var = this.k4;
        if (fo0Var.f == z) {
            mc4 mc4Var = fo0Var.h;
            if (mc4Var != null && mc4Var.h) {
                return;
            }
            if (fo0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (g22Var = this.d) != null && g22Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            fo0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X() {
        ze zeVar = this.H4;
        if (zeVar != null) {
            this.H4 = null;
            zeVar.dismiss();
        }
        p82 p82Var = this.v1;
        if (p82Var != null) {
            ze zeVar2 = p82Var.A1;
            if (zeVar2 != null) {
                p82Var.A1 = null;
                zeVar2.dismiss();
            }
            x51 x51Var = p82Var.z1;
            if (x51Var != null && x51Var.isShowing()) {
                x51Var.X();
                x51Var.C0();
            }
        }
        p82 p82Var2 = this.w1;
        if (p82Var2 != null) {
            ze zeVar3 = p82Var2.A1;
            if (zeVar3 != null) {
                p82Var2.A1 = null;
                zeVar3.dismiss();
            }
            x51 x51Var2 = p82Var2.z1;
            if (x51Var2 != null && x51Var2.isShowing()) {
                x51Var2.X();
                x51Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().e2 == this) {
            PhotoViewer.s0().A(false, true);
        }
        sy1 sy1Var = this.p1;
        if (sy1Var != null) {
            this.p1 = null;
            sy1Var.f(false);
        }
        dz0 dz0Var = this.q1;
        if (dz0Var != null) {
            this.q1 = null;
            if (dz0Var.isShowing()) {
                dz0Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        w12 w12Var = this.Q1;
        if (w12Var != null) {
            nm.x1(w12Var.getEditText());
        }
        y12 y12Var = this.b2;
        if (y12Var != null) {
            nm.x1(y12Var.getEditText());
        }
        d0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                nm.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(int i) {
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            g22 g22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(g22Var, (Property<g22, Float>) View.TRANSLATION_Y, nm.M(10.0f) + (g22Var != null ? g22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, fp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(i63.g);
            this.y.addListener(new rz(this, b));
            ex7.e().k(ex7.l1, 512);
            this.y.start();
        }
        this.K1.y(i);
    }

    public final void Y0(String str) {
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            w22 w22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (w22Var.c2 == 0 || w22Var.J0) ? false : true;
        }
    }

    public final void Z(k22 k22Var) {
        p72 p72Var = this.z1;
        if (k22Var == p72Var) {
            p72Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = p72Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                p72Var.g0 = null;
            }
            p72Var.R.setAlpha(0.0f);
            p72Var.b0 = null;
            o72 o72Var = p72Var.P;
            ArrayList arrayList = o72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    m72 m72Var = (m72) arrayList2.get(i2);
                    jza jzaVar = m72Var.s;
                    if (jzaVar != null) {
                        jzaVar.b(m72Var.O.z);
                        m72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            o72Var.c.clear();
            o72Var.h = new ArrayList();
            o72Var.d = new HashMap();
            o72Var.requestLayout();
            p72Var.g0();
        }
        k22Var.setVisibility(8);
        if (k22Var != this.s1) {
            ViewParent parent = k22Var.getParent();
            g22 g22Var = this.d;
            if (parent == g22Var) {
                g22Var.removeView(k22Var);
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
            e eVar = this.n1;
            if ((eVar instanceof yv1) && !((yv1) eVar).C()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        mk7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    i63 i63Var = i63.h;
                    scaleY.setInterpolator(i63Var).setDuration(420L).withEndAction(new j12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(i63Var).setDuration(420L).withEndAction(new j12(this, z2, b)).start();
                    if (z2) {
                        qd qdVar = this.G0;
                        Objects.requireNonNull(qdVar);
                        imageView.postDelayed(new pd(qdVar, (byte) 1), 220L);
                        qd qdVar2 = this.I0;
                        Objects.requireNonNull(qdVar2);
                        imageView2.postDelayed(new pd(qdVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.D4 == z2) {
        }
    }

    @Override // yy0
    public final void a() {
        this.K1.K();
        if (this.k2 != null) {
            n0();
        }
        nm.k2(fj6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        K();
    }

    public final void a0(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        r7 r7Var = this.z2;
        if (r7Var != null) {
            this.y2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        long j2;
        ukc ukcVar;
        wrb wrbVar;
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((q32) longSparseArray.get(j)).getStartCommand())) {
            q32 q32Var = (q32) longSparseArray.get(j);
            if (q32Var.V) {
                q32Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((q32) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((k22) longSparseArray.get(j), -j, z2);
                if (z) {
                    q32 q32Var2 = (q32) longSparseArray.get(j);
                    k2d b2 = mk7.w1(q32Var2.T).b2(Long.valueOf(q32Var2.O));
                    ArrayList<wrb> arrayList = zz6.e0(q32Var2.T).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            wrbVar = null;
                            break;
                        }
                        wrb wrbVar2 = arrayList.get(i);
                        i++;
                        wrbVar = wrbVar2;
                        if (wrbVar.bot_id == q32Var2.O) {
                            break;
                        }
                    }
                    if (wrbVar != null) {
                        nm.i3(new bz1(q32Var2, wrbVar.show_in_side_menu ? wrbVar.show_in_attach_menu ? fj6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : fj6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : fj6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            q32 q32Var3 = new q32(this, this.a, getContext());
            q32 q32Var4 = (q32) longSparseArray.get(j);
            if (q32Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(q32Var4)) {
                    arrayList2.add(q32Var4);
                }
            }
            longSparseArray.put(j, q32Var3);
            ((q32) longSparseArray.get(j)).setDelegate(new c90(this, q32Var3, str, j));
            yv1 yv1Var = (yv1) eVar;
            dc7 replyingMessageObject = yv1Var.e0.getReplyingMessageObject();
            q32 q32Var5 = (q32) longSparseArray.get(j);
            long a = yv1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long t7 = yv1Var.t7();
            fy0 fy0Var = q32Var5.M;
            int i3 = this.Q2;
            q32Var5.T = i3;
            q32Var5.P = a;
            q32Var5.O = j;
            q32Var5.R = i2;
            q32Var5.S = t7;
            q32Var5.U = str;
            a8 a8Var = q32Var5.d0;
            if (a8Var != null) {
                zz6.e0(i3);
                a8Var.setVisibility(0);
            }
            fy0Var.setBotUser(mk7.w1(i3).b2(Long.valueOf(j)));
            fy0Var.p(i3, j);
            f5e f5eVar = new f5e();
            f5eVar.peer = mk7.w1(i3).n1(a);
            f5eVar.bot = mk7.w1(i3).s1(j);
            f5eVar.silent = false;
            f5eVar.platform = "android";
            if (a < 0) {
                j2 = 0;
                dxb P0 = mk7.w1(i3).P0(-a);
                if (P0 != null && (ukcVar = P0.default_send_as) != null) {
                    f5eVar.send_as = mk7.w1(i3).p1(ukcVar);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                f5eVar.start_param = str;
            }
            if (i2 != 0) {
                oha.B(i3);
                m9c m9cVar = new m9c();
                m9cVar.reply_to_msg_id = i2;
                f5eVar.reply_to = m9cVar;
                if (t7 != j2) {
                    m9cVar.monoforum_peer_id = mk7.w1(i3).n1(t7);
                    f5eVar.reply_to.flags |= 32;
                }
            } else if (t7 != j2) {
                s9c s9cVar = new s9c();
                f5eVar.reply_to = s9cVar;
                s9cVar.monoforum_peer_id = mk7.w1(i3).n1(t7);
            }
            JSONObject u = ny0.u(q32Var5.c, false);
            if (u != null) {
                d0c d0cVar = new d0c();
                f5eVar.theme_params = d0cVar;
                d0cVar.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(f5eVar, new j32(q32Var5, i3, b));
            ex7.f(i3).b(q32Var5, ex7.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // yy0
    public final boolean b() {
        return true;
    }

    public final void b0(d dVar) {
        String M0 = fj6.M0(2131752045, null);
        vy0 vy0Var = this.y2;
        vy0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        r7 r7Var = this.z2;
        if (r7Var != null) {
            vy0Var.setTranslationY(-nm.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof yv1) && qe2.V(((yv1) eVar).e)) {
            new v41(this.B2, this.a).f(mk7.w1(this.Q2).r4.z1.f(), new bz1(this, eVar, (byte) 6)).j();
        }
    }

    @Override // xz
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            sza szaVar = this.U3;
            if (szaVar != null) {
                szaVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0(r22 r22Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            r22Var.c = fj6.M0(2131753911, null);
            r22Var.d = new rs0(this, b2);
            r22Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            vy0 vy0Var = this.y2;
            r22Var.c = vy0Var != null ? vy0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                r22Var.d = new rs0(this, b);
                r22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        r22Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                r22Var.h = z2;
                r22Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        r22Var.h = z2;
        r22Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        w12 w12Var;
        float f;
        int i;
        k22 k22Var;
        this.w0.a(z, true);
        t12 t12Var = this.P1;
        if (z == (t12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        t12Var.setTag(z ? 1 : null);
        w12 w12Var2 = this.Q1;
        if (w12Var2.getEditText().isFocused()) {
            j(w12Var2.getEditText());
        }
        w12Var2.m(true);
        this.b2.m(true);
        o52 o52Var = this.l2;
        t12 t12Var2 = this.E2;
        t12 t12Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                t12Var.setVisibility(0);
            }
            t12Var3.setVisibility(0);
        } else if (this.e2 && !o52Var.f) {
            t12Var2.setVisibility(0);
        }
        k22 k22Var2 = this.K1;
        boolean z3 = (k22Var2 == this.s1 || k22Var2 == this.z1) && this.k1;
        s12 s12Var = this.a2;
        v12 v12Var = this.O1;
        a22 a22Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                s12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(t12Var, (Property<t12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(v12Var, (Property<v12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                w12Var = w12Var2;
            } else {
                v12Var.setVisibility(0);
                w12Var = w12Var2;
                arrayList.add(ObjectAnimator.ofFloat(v12Var, (Property<v12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(t12Var3, (Property<t12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(t12Var3, (Property<t12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(t12Var3, (Property<t12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(a22Var, (Property<a22, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(a22Var, (Property<a22, Float>) property3, z ? 1.0f : 0.2f));
            if (o52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(t12Var, (Property<t12, Float>) View.TRANSLATION_Y, z ? 0.0f : nm.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(t12Var2, (Property<t12, Float>) View.TRANSLATION_Y, z ? nm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(t12Var2, (Property<t12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new d12(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new x5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            w12Var = w12Var2;
            t12Var.setAlpha(z ? 1.0f : 0.0f);
            v12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                v12Var.setVisibility(0);
                f = 0.0f;
                v12Var.setTranslationY(0.0f);
            }
            t12Var3.setScaleX(z ? 1.0f : 0.2f);
            t12Var3.setScaleY(z ? 1.0f : 0.2f);
            t12Var3.setAlpha(z ? 1.0f : f);
            s12Var.setVisibility((z && z3) ? i : 8);
            s12Var.setAlpha((z && z3) ? 1.0f : f);
            a22Var.setScaleX(z ? 1.0f : 0.2f);
            a22Var.setScaleY(z ? 1.0f : 0.2f);
            if (o52Var.f) {
                t12Var.setTranslationY(z ? f : nm.M(48.0f));
            } else if (this.e2 && ((k22Var = this.K1) == null || k22Var.Y())) {
                t12Var2.setTranslationY(z ? nm.M(84.0f) : f);
            }
            if (!z) {
                t12Var.setVisibility(4);
                t12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        a22Var.g(i, z2);
        a22Var.i(f0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : mk7.w1(this.Q2).Q1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w12Var.getLayoutParams();
        int max = Math.max(nm.M(48.0f), a22Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            w12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // xz
    public void d() {
        q22 q22Var = this.g3;
        if (q22Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 17);
            this.F4 = o1Var;
            q22Var.k(o1Var);
        }
    }

    public final void d0() {
        k22 k22Var;
        if (this.H == 1) {
            yz yzVar = this.i3;
            float f = yzVar.t;
            sza szaVar = this.U3;
            if (szaVar != null) {
                this.U3 = null;
                szaVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            e22 e22Var = this.T3;
            e22Var.getClass();
            e22Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            ip1 ip1Var = this.W3;
            this.W3 = null;
            if (ip1Var != null) {
                ip1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (k22Var = this.K1) == null) {
                yzVar.t = 0.0f;
                k22 k22Var2 = this.K1;
                if (k22Var2 != null) {
                    k22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new rl(this, k22Var, (byte) 7));
            ofFloat.addListener(new u5((Object) this, (Object) k22Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(i63.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(k22 k22Var) {
        long j = this.i2;
        j92 j92Var = this.X0;
        if (k22Var == j92Var) {
            j = j92Var.O;
        } else if (k22Var == this.s1) {
            j = 1;
        } else if (k22Var == this.u1) {
            j = 3;
        } else if (k22Var == this.y1) {
            j = 4;
        } else if (k22Var == this.t1) {
            j = 5;
        } else if (k22Var == this.x1) {
            j = 6;
        } else if (k22Var == this.v1) {
            j = 9;
        } else if (k22Var == this.A1) {
            j = 10;
        } else if (k22Var == this.B1) {
            j = 11;
        } else if (k22Var == this.w1) {
            j = 12;
        } else if (k22Var == this.C1) {
            j = 14;
        } else if (k22Var == this.D1) {
            j = 13;
        } else if (k22Var == this.E1) {
            j = 16;
        } else if (k22Var == this.F1) {
            j = 17;
        }
        e1(k22Var, j, true);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.V0 && i != ex7.f5 && i != ex7.H1) {
            if (i == ex7.o5) {
                this.O0 = mk7.w1(t9f.w0).J0();
            }
        } else {
            p22 p22Var = this.H2;
            if (p22Var != null) {
                p22Var.f();
            }
        }
    }

    @Override // xz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        y12 y12Var;
        w12 w12Var;
        if (this.K1.x() || this.Q) {
            return;
        }
        k22 k22Var = this.K1;
        n52 n52Var = this.F1;
        byte b = 0;
        boolean z = (k22Var != n52Var || n52Var == null || n52Var.c0 || n52Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (w12Var = this.Q1) != null) {
            j(w12Var.getEditText());
        }
        if (!this.G1 && (y12Var = this.b2) != null) {
            j(y12Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        ule uleVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                k22[] k22VarArr = this.I1;
                if (i >= k22VarArr.length) {
                    break;
                }
                k22 k22Var2 = k22VarArr[i];
                if (k22Var2 != null && this.K1 != k22Var2) {
                    k22Var2.x();
                }
                i++;
            }
            nm.t3(this, so2.p(yle.u0(yle.U6, uleVar), 0), true, new c12(this, b2));
            if (eVar != null) {
                nm.q3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
            return;
        }
        if (this.G4) {
            return;
        }
        this.G4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
        String M0 = fj6.M0(2131751322, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131751323, null);
        alertDialog$Builder.j(fj6.M0(2131751329, null), new c12(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(fj6.M0(2131752532, null), new c12(this, b3));
        zeVar.setOnCancelListener(new vt0(this, b3));
        zeVar.R = new n1(this, b2);
        this.H4 = zeVar;
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, uleVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                nm.i3(new tt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            nm.h3(new bz1(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void e1(k22 k22Var, long j, boolean z) {
        c72 c72Var;
        c72 c72Var2;
        int i;
        w22 w22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (w22Var.C2 == null && w22Var.L1 == null && w22Var.Y1 == null) {
            k22 k22Var2 = w22Var.K1;
            if (k22Var2 == k22Var) {
                k22Var2.W();
                return;
            }
            p82 p82Var = w22Var.w1;
            e eVar = w22Var.n1;
            if (k22Var == p82Var && !t9f.h(w22Var.Q2).p()) {
                new dv8(eVar, 39, false).show();
                return;
            }
            w22Var.z0.a(j == 1, z);
            w22Var.B0.c(Long.valueOf(j), z);
            w22Var.K2 = false;
            w22Var.I2 = false;
            w22Var.M2 = 0.0f;
            w22Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = w22Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            t12 t12Var = w22Var.E2;
            t12Var.setAlpha(1.0f);
            t12Var.setTranslationY(w22Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = w22Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((q32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            w22Var.i2 = j;
            u12 u12Var = w22Var.F2;
            int childCount = u12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = u12Var.getChildAt(i3);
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
            w22Var.L1 = k22Var;
            gva gvaVar = w22Var.k2;
            if (gvaVar != null) {
                gvaVar.x(false);
            }
            o52 o52Var = w22Var.l2;
            if (o52Var.d == f3) {
                w22Var.p1(w22Var.L1);
            }
            boolean z2 = w22Var.L1.r() != 0;
            if (o52Var.g != z2) {
                o52Var.g = z2;
                o52Var.a();
            }
            w22Var.R();
            w22Var.K1.C();
            k22 k22Var3 = w22Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
            if (k22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            w22Var.L1.T(w22Var.K1);
            w22Var.L1.setVisibility(0);
            w22Var.A(w22Var.L1);
            w22Var.J();
            if (k22Var.getParent() != null) {
                w22Var.d.removeView(w22Var.L1);
            }
            int indexOfChild = w22Var.d.indexOfChild(w22Var.K1);
            if (w22Var.L1.getParent() != w22Var.d) {
                O0(w22Var.L1);
                g22 g22Var = w22Var.d;
                k22 k22Var4 = w22Var.L1;
                if (k22Var4 != w22Var.x1) {
                    indexOfChild++;
                }
                g22Var.addView(k22Var4, indexOfChild, euh.c(-1.0f, -1));
            }
            rs0 rs0Var = new rs0(w22Var, (byte) 7);
            k22 k22Var5 = w22Var.K1;
            boolean z3 = k22Var5 instanceof p72;
            e22 e22Var = w22Var.m1;
            if (z3 || (w22Var.L1 instanceof p72)) {
                int max = Math.max(w22Var.L1.getWidth(), w22Var.K1.getWidth());
                k22 k22Var6 = w22Var.L1;
                if (k22Var6 instanceof p72) {
                    k22Var6.setTranslationX(max);
                    k22 k22Var7 = w22Var.K1;
                    if ((k22Var7 instanceof ChatAttachAlertPhotoLayout) && (c72Var2 = ((ChatAttachAlertPhotoLayout) k22Var7).h0) != null) {
                        c72Var2.setVisibility(4);
                    }
                } else {
                    w22Var.K1.setTranslationX(-max);
                    k22 k22Var8 = w22Var.L1;
                    if (k22Var8 == chatAttachAlertPhotoLayout && (c72Var = ((ChatAttachAlertPhotoLayout) k22Var8).h0) != null) {
                        c72Var.setVisibility(0);
                    }
                }
                w22Var.L1.setAlpha(1.0f);
                w22Var.K1.setAlpha(1.0f);
                k22 k22Var9 = w22Var.K1;
                if (z) {
                    e22Var.getClass();
                    e22Var.a(k22Var9, valueOf);
                    w22Var.d.getViewTreeObserver().addOnPreDrawListener(new hh1(w22Var, k22Var, rs0Var, (byte) 1));
                } else {
                    k22Var9.D(1.0f);
                    w22Var.L1.D(1.0f);
                    w22Var.K1.u();
                    w22Var.L1.u();
                    w22Var.d.invalidate();
                    k22 k22Var10 = w22Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    e22Var.getClass();
                    e22Var.a(k22Var10, valueOf2);
                    rs0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = w22Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w22Var.s2 = null;
                }
                w22Var.V0 = false;
                if (o52Var.f) {
                    o52Var.f = false;
                    w22Var.x0.a(false, true);
                    if (w22Var.e2 && w22Var.P1.getTag() == null) {
                        t12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        nm.q3(w22Var, eVar.isLightStatusBar());
                    }
                }
                w22Var.S();
                yz yzVar = w22Var.i3;
                yzVar.p = Math.max(yzVar.k[0], f3);
                yzVar.q = yzVar.u;
                yzVar.n = f3;
                yzVar.o = f3;
                yzVar.m = true;
                w22Var.L1.setAlpha(f3);
                k22 k22Var11 = w22Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(w22Var.K1, e22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(o52Var, o52.i, o52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(i63.f);
                w22Var = this;
                animatorSet2.addListener(new d22(w22Var, yzVar, rs0Var, k22Var11, (byte) 0));
                w22Var.C2 = animatorSet2;
                k22 k22Var12 = w22Var.K1;
                e22Var.getClass();
                e22Var.a(k22Var12, valueOf);
                animatorSet2.start();
            } else {
                k22Var5.setAlpha(f3);
                rs0Var.run();
                w22Var.u1();
                w22Var.d.invalidate();
            }
            a aVar = w22Var.j2;
            if (aVar != null) {
                boolean z4 = k22Var instanceof q32;
                q32 q32Var = z4 ? (q32) k22Var : null;
                if (q32Var == null || !q32Var.l0) {
                    i = 0;
                    if (w22Var.o3) {
                        w22Var.o3 = false;
                        w22Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        w22Var.v1();
                        w22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = q32Var.getCustomActionBarColorKey();
                    ule uleVar = w22Var.a;
                    int u0 = customActionBarColorKey >= 0 ? yle.u0(customActionBarColorKey, uleVar) : q32Var.getCustomActionBarBackground();
                    boolean z5 = q32Var.o0;
                    w22Var.e1 = z5;
                    w22Var.p3 = u0;
                    w22Var.o3 = true;
                    ix0 ix0Var = new ix0();
                    ix0Var.m((SparseIntArray) ix0Var.b, z5 ? u0 : 0, uleVar);
                    ix0Var.m((SparseIntArray) ix0Var.c, z5 ? u0 : 0, uleVar);
                    aVar.updateColors();
                    ix0Var.j(aVar, 1.0f);
                    aVar.invalidate();
                    if (gvaVar != null) {
                        int c = ix0Var.c(yle.A6);
                        gvaVar.setTitleColor(c);
                        i = 0;
                        gvaVar.e0(c, false);
                        gvaVar.d0(ix0Var.c(yle.o8), false);
                        gvaVar.i0();
                    } else {
                        i = 0;
                    }
                    w22Var.M(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? nm.M(46.0f) : j == 4 ? nm.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        hc7 hc7Var;
        fc7 fc7Var;
        e eVar = this.n1;
        if (!(eVar instanceof yv1) || (hc7Var = ((yv1) eVar).C5) == null || (fc7Var = hc7Var.b) == null) {
            return 0;
        }
        return fc7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        w22 w22Var;
        if (this.v1 == null) {
            w22Var = this;
            p82 p82Var = new p82(w22Var, getContext(), false, this.a, bool);
            w22Var.v1 = p82Var;
            w22Var.I1[1] = p82Var;
            p82Var.setDelegate(new c12(w22Var, (byte) 18));
        } else {
            w22Var = this;
        }
        w22Var.e1(w22Var.v1, 9L, z);
    }

    @Override // xz
    public final boolean g(Rect rect) {
        e eVar = this.n1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.Q3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final View[] g0() {
        t12 t12Var;
        t12 t12Var2;
        t12 t12Var3;
        vo voVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (t12Var = this.P1) == null || (t12Var2 = this.T1) == null || (t12Var3 = this.E2) == null || (voVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {t12Var, t12Var2, t12Var3, voVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        s22 s22Var = this.r3;
        int i2 = s22Var.c - i;
        if (i2 > 0) {
            k22 k22Var = this.K1;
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

    @Override // xz
    public final ArrayList h() {
        ArrayList<cne> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.I1;
            if (i >= k22VarArr.length) {
                arrayList.add(new cne(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c5));
                return arrayList;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null && (themeDescriptions = k22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final bxb h0() {
        e eVar = this.n1;
        return eVar instanceof yv1 ? ((yv1) eVar).e : mk7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        k22 k22Var = this.x3;
        if (k22Var != null) {
            this.x3 = null;
            k22Var.H();
        }
        k22 k22Var2 = this.K1;
        if (k22Var2 == null) {
            return;
        }
        this.x3 = k22Var2;
        s22 s22Var = this.r3;
        int i = s22Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = s22Var.a;
        this.B3 = z;
        if ((this.K1 instanceof q32) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - nm.M(84.0f)));
    }

    public final void i1() {
        k22 k22Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (k22Var = this.K1) == null) {
            return;
        }
        if (k22Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            ay3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        oz ozVar = this.K;
        if (i <= 0) {
            if (ozVar.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            ozVar.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (ozVar.w != i || ozVar.s == 1 || this.u3) {
            this.u3 = false;
            ozVar.g(i);
            t0(r0());
        }
    }

    public final ay3 j0() {
        k22 k22Var;
        return (this.k1 && ((k22Var = this.K1) == this.s1 || k22Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final long k0() {
        e eVar = this.n1;
        return eVar instanceof yv1 ? ((yv1) eVar).a() : this.d1;
    }

    public final void k1(boolean z, boolean z2) {
        k22 k22Var;
        this.x0.a(z, z2);
        o52 o52Var = this.l2;
        if (z != o52Var.f) {
            o52Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            t12 t12Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                t12Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    nm.q3(this, so2.h(yle.u0(this.k3 ? yle.ch : yle.b5, this.a)) > 0.699999988079071d);
                } else {
                    nm.q3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((k22Var = this.K1) == null || k22Var.Y())) {
                    t12Var.setVisibility(4);
                }
                o52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - o52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(o52Var, o52.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new y7((Object) this, z, (byte) 14));
            this.s2.setInterpolator(i63.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        s12 s12Var;
        int N0 = N0() + nm.M(7.0f);
        return (!this.k1 || (s12Var = this.a2) == null || s12Var.getVisibility() != 0 || s12Var.getAlpha() <= 0.0f) ? N0 : nm.Y1(s12Var.getAlpha(), N0, s12Var.getMeasuredHeight() + nm.M(11.0f) + nm.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        w12 w12Var = this.Q1;
        w12Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            k22 k22Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((k22Var == chatAttachAlertPhotoLayout || k22Var == this.z1) && this.k1) {
                s12 s12Var = this.a2;
                alpha = (s12Var.getAlpha() * s12Var.getMeasuredHeight()) + (s12Var.getY() - this.J4.getTop());
            } else {
                alpha = (-w12Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                }
            }
        }
        Q();
    }

    public final int m0() {
        return (nm.M(6.0f) + (nm.M(23.0f) + ((N0() / 2) - nm.M(1.0f)))) - nm.M(11.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.f2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.A2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.C2 == null) {
            int selectedItemsCount = this.K1.getSelectedItemsCount();
            a22 a22Var = this.U1;
            if (selectedItemsCount == 0) {
                a22Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    a22Var.g(selectedItemsCount, i != 0);
                    a22Var.a();
                } else {
                    a22Var.g(selectedItemsCount, true);
                    a22Var.a();
                }
            }
            this.K1.O(selectedItemsCount);
            O(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof yv1) || this.c2 != 0 || this.f2)) {
                if (selectedItemsCount == 0) {
                    if (!this.A2) {
                        if (this.c2 == 0) {
                        }
                    }
                    this.A2 = (selectedItemsCount == 0 && this.c2 == 0 && !this.f2) ? false : true;
                }
            }
            D(true);
            r1(i != 0);
            dc7 dc7Var = this.O2;
            long Q1 = (dc7Var == null || dc7Var.F5()) ? mk7.w1(this.Q2).Q1(k0()) : 0L;
            k22 k22Var = this.K1;
            a22Var.i(f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 0), Q1, true);
            w12 w12Var = this.Q1;
            if (w12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w12Var.getLayoutParams();
                int max = Math.max(nm.M(48.0f), a22Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    w12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final pva n0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            pva pvaVar = new pva(getContext());
            this.n2 = pvaVar;
            this.d.addView(pvaVar, euh.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            ay3 ay3Var = i == 0 ? this.Q1 : this.b2;
            u54 emojiView = ay3Var != null ? ay3Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.W.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0(k22 k22Var) {
        int q0 = (q0() + k22Var.getButtonsHideOffset()) - nm.M(13.0f);
        return k22Var == this.s1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        j65 j65Var = this.g1;
        if (j65Var != null) {
            j65Var.updateColors();
            j65Var.invalidateSelf();
        }
        j65 j65Var2 = this.f1;
        if (j65Var2 != null) {
            j65Var2.updateColors();
            j65Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((j65) arrayList.get(i)).updateColors();
            ((j65) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        gva gvaVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (gvaVar = this.k2) != null && gvaVar.S()) {
            return;
        }
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
            return;
        }
        if (this.K1.s()) {
            return;
        }
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // xz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            nm.q3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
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
            ((LaunchActivity) context).D0.add(this.W0);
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
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        boolean z = this.k3;
        ule uleVar = this.a;
        if (z) {
            return yle.u0(yle.ch, uleVar);
        }
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            long longValue = ((Long) xd6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += xd6Var.c();
            }
        }
        return so2.f(mvh.a(f, 0.0f, 1.0f), yle.u0(yle.b5, uleVar), yle.u0(a ? yle.U6 : yle.c5, uleVar));
    }

    public final void p1(k22 k22Var) {
        gva gvaVar;
        boolean z = k22Var == null || k22Var.b0();
        o52 o52Var = this.l2;
        if (o52Var != null && o52Var.h != z) {
            o52Var.h = z;
            o52Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (gvaVar = this.k2) != null) {
                gvaVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // xz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        g22 g22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.K1 == null) {
            return;
        }
        oz ozVar = this.K;
        mc4 mc4Var = ozVar.a;
        gcf gcfVar = ozVar.d;
        float f = (mc4Var.h && ozVar.s != 1 && this.W.g == 0) ? gcfVar.d.a : ozVar.w;
        boolean z = this.Z;
        int i3 = this.e0;
        if (z) {
            if (i3 < 0) {
                i3 = this.W.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.a0;
            c = ((max - f2) * this.b0) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = gcfVar.d.a;
        } else {
            if (ozVar.H != null && ozVar.K > 0) {
                float f3 = this.W.g;
                float f4 = ozVar.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(ozVar.w, gcfVar.d.a));
                }
            }
            c = ozVar.c();
        }
        this.d0 = c;
        int max2 = Math.max(0, Math.round(c) - this.W.e);
        E(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null && this.K1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.m0();
        }
        int max3 = Math.max(0, r0() - this.W.e);
        s22 s22Var = this.r3;
        boolean z2 = s22Var.e == 0 && max3 > 0;
        s22Var.e = max3;
        k22 k22Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !I(k22Var)) ? null : k22Var.getKeyboardList();
        RecyclerView recyclerView = this.M3;
        if (recyclerView != keyboardList) {
            x xVar = this.N3;
            if (recyclerView != null) {
                recyclerView.w0(xVar);
            }
            this.M3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.l(xVar);
            }
        }
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && I(k22Var)) {
            int currentItemTop = k22Var.getCurrentItemTop();
            int o0 = o0(k22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = k22Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = o0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !ozVar.a.h && Math.abs(this.d0 - r0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, ex7.Y3, i63.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? mvh.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = mvh.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        k22 k22Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        k22Var2.F(a, Math.max(0, i6 - this.W.e) - s22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.y3 && (g22Var = this.d) != null && !g22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (ozVar.w == 0) {
                        boolean z3 = this.u3;
                        ay3 ay3Var = this.b2;
                        ay3 ay3Var2 = this.Q1;
                        if (z3) {
                            if (ay3Var2 != null) {
                                ay3Var2.e();
                            }
                            if (ay3Var != null) {
                                ay3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            ay3 ay3Var3 = i7 == 0 ? ay3Var2 : ay3Var;
                            if (ay3Var3 != null && ay3Var3.getEmojiView() != null && ay3Var3.getEmojiView().getVisibility() != 8 && !ay3Var3.e && !ay3Var3.Q) {
                                ay3Var3.k();
                                ay3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.J) {
                        int i8 = s22Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            s22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof q32) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((q32) longSparseArray.valueAt(i10)).setMeasureOffsetY(nm.M(84.0f));
                                    i10++;
                                }
                            }
                            k22 k22Var3 = this.K1;
                            if (k22Var3 != null) {
                                View findFocus = k22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    k22 k22Var4 = this.x3;
                    if (k22Var4 != null) {
                        this.x3 = null;
                        k22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (k22Var != null && k22Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = k22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, ex7.Y3, i63.h);
                        }
                    } else {
                        float a2 = mvh.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
                        int round = Math.round(nm.Y1(a2, this.I3, this.J3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.H3 = null;
                        }
                    }
                }
            } else {
                this.H3 = null;
            }
        }
        if (this.x3 != null) {
        }
        int r02 = r0();
        t0(r02);
        if (this.y3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        s12 s12Var = this.a2;
        return r0 + (s12Var != null ? (int) (s12Var.getAlpha() * s12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(k22 k22Var, int i) {
        int currentItemTop;
        k22 k22Var2;
        if (k22Var == null || (currentItemTop = k22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (k22Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k22Var.getLayoutParams();
        int h = oq1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        k22 k22Var3 = this.K1;
        char c = k22Var3 == k22Var ? (char) 0 : (char) 1;
        if ((k22Var3 instanceof p72) || (this.L1 instanceof p72)) {
            Object obj = this.C2;
            if ((obj instanceof sza) && ((sza) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || k22Var != (k22Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = k22Var2 != null ? k22Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.r3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    public final int r0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void r1(boolean z) {
        dp7 dp7Var;
        if (this.s1 == null || (dp7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.j0();
        dp7Var.e = z2;
        if (!z) {
            dp7Var.f.a(z2);
        }
        dp7Var.invalidateSelf();
        D(true);
    }

    public final float s0(yz yzVar) {
        float N0 = N0() - ((r0 - nm.M(46.0f)) / 2.0f);
        return Math.max(N0, (yzVar.u - this.a2.getTop()) + nm.V1(nm.Y1(this.j4, nm.M(13.0f), m0()) + nm.M(9.0f), N0 - nm.M(1.0f), this.j4));
    }

    public final void s1(boolean z) {
        k22 k22Var = this.s1;
        if (!z) {
            d1(k22Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                ule uleVar = this.C0;
                if (uleVar == null) {
                    uleVar = this.a;
                }
                p72 p72Var = new p72(this, uleVar, context);
                p72Var.S = 0.0f;
                p72Var.T = 0.0f;
                p72Var.U = 0.0f;
                p72Var.V = 0.0f;
                p72Var.W = 0.0f;
                p72Var.a0 = 0.0f;
                p72Var.b0 = null;
                p72Var.c0 = false;
                p72Var.e0 = 0.0f;
                p72Var.i0 = false;
                p72Var.k0 = TLObject.FLAG_31;
                p72Var.l0 = false;
                w22 w22Var = p72Var.d;
                p72Var.m0 = !w22Var.o();
                p72Var.M = uleVar;
                p72Var.n = true;
                p72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                p72Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = yle.d5;
                ule uleVar2 = p72Var.c;
                ane.X(textView, i, uleVar2);
                textView.setText(fj6.M0(2131753911, null));
                textView.setTypeface(nm.o());
                textView.setCompoundDrawablePadding(nm.M(4.0f));
                textView.setPadding(0, 0, nm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ov ovVar = new ov(p72Var, context, uleVar2, (byte) 10);
                p72Var.N = ovVar;
                ovVar.setAdapter(new vs(p72Var, (byte) 3));
                xb6 xb6Var = new xb6(1, false);
                p72Var.O = xb6Var;
                ovVar.setLayoutManager(xb6Var);
                ovVar.setClipChildren(false);
                ovVar.setClipToPadding(false);
                ovVar.setOverScrollMode(2);
                ovVar.setVerticalScrollBarEnabled(false);
                o72 o72Var = new o72(p72Var, context);
                p72Var.P = o72Var;
                o72Var.setClipToPadding(true);
                o72Var.setClipChildren(true);
                p72Var.addView(ovVar, euh.c(-1.0f, -1));
                p72Var.setBlur3Capture(ovVar);
                p72Var.h0 = w22Var.s1;
                o72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p72Var.h0;
                o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                o72Var.c();
                UndoView undoView = new UndoView(context, null, false, w22Var.C0);
                p72Var.Q = undoView;
                undoView.setEnterOffsetMargin(nm.M(32.0f));
                p72Var.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                p72Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = p72Var;
                p72Var.bringToFront();
            }
            k22 k22Var2 = this.K1;
            p72 p72Var2 = this.z1;
            if (k22Var2 != p72Var2) {
                k22Var = p72Var2;
            }
            d1(k22Var);
        }
    }

    @Override // xz, android.app.Dialog
    public final void show() {
        super.show();
        this.P2 = false;
        D(true);
        F();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0(int i) {
        s22 s22Var = this.r3;
        if (i > s22Var.c) {
            s22Var.c = i;
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        k22 k22Var = this.K1;
        if (k22Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        k22 k22Var2 = this.L1;
        if (k22Var2 == null || !((k22Var instanceof p72) || (k22Var2 instanceof p72))) {
            this.c4 = q0();
            if (this.H3 == null) {
                if (y69.f(13.0f, q0(), this.b4) > this.K1.getButtonsHideOffset()) {
                    z = false;
                    this.V0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.V0 = z;
            k1(z, true);
        }
    }

    public final void u0() {
        ay3 j0;
        this.O3 = true;
        J();
        g22 g22Var = this.d;
        View findFocus = g22Var != null ? g22Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        k22 k22Var = this.K1;
        if ((k22Var == null || !k22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        s12 s12Var = this.a2;
        if (s12Var == null) {
            return;
        }
        s12Var.setTranslationY(s0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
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
        k2d k2dVar;
        bxb bxbVar;
        boolean z;
        w22 w22Var;
        h64 h64Var;
        c72 c72Var;
        my4 my4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        k22 k22Var;
        k22 k22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        o52 o52Var = this.l2;
        t12 t12Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof sza) {
                    ((sza) obj).d();
                }
            }
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                this.s2 = null;
                animatorSet.cancel();
            }
            this.l4 = true;
            try {
                this.k4.a(false, false);
                this.l4 = false;
                ValueAnimator valueAnimator = this.D3;
                if (valueAnimator != null) {
                    this.D3 = null;
                    valueAnimator.cancel();
                }
                J();
                sza szaVar = this.U3;
                if (szaVar != null) {
                    this.U3 = null;
                    szaVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                k22 k22Var3 = this.L1;
                if (k22Var3 != null) {
                    this.L1 = null;
                    k22 k22Var4 = this.K1;
                    if (k22Var3 == chatAttachAlertPhotoLayout3) {
                        if (k22Var4 != null && k22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(k22Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (k22Var3 != k22Var4) {
                        Z(k22Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                k22 k22Var5 = this.K1;
                p72 p72Var = this.z1;
                if (k22Var5 == p72Var && p72Var != null) {
                    Z(p72Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                k22[] k22VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    k22 k22Var6 = k22VarArr[i];
                    if (k22Var6 != null) {
                        k22Var6.setTranslationX(0.0f);
                        k22Var6.setTranslationY(0.0f);
                        k22Var6.setAlpha(1.0f);
                    }
                }
                R();
                gva gvaVar = this.k2;
                if (gvaVar != null) {
                    gvaVar.x(false);
                }
                if (o52Var != null) {
                    o52Var.f = false;
                    o52Var.b(0.0f);
                    if (o52Var.e != 0.0f) {
                        o52Var.e = 0.0f;
                        o52Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                k22 k22Var7 = this.m4;
                this.m4 = null;
                if (k22Var7 != null) {
                    k22Var7.A(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && t12Var != null) {
                    t12Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                yz yzVar = this.i3;
                yzVar.m = false;
                yzVar.r = false;
                yzVar.n = 0.0f;
                yzVar.o = 0.0f;
                yzVar.s = 0.0f;
                yzVar.t = 0.0f;
                int[] iArr = yzVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.G4 = false;
                this.I4 = false;
                this.l3 = false;
                if (this.K1 == chatAttachAlertPhotoLayout3 && !this.v4) {
                    D(false);
                }
                Q0();
            } catch (Throwable th) {
                this.l4 = false;
                throw th;
            }
        }
        this.Z1 = 0L;
        this.U1.setEffect(0L);
        this.K2 = false;
        this.I2 = false;
        this.M2 = 0.0f;
        this.L2.setVisibility(8);
        RadialProgressView radialProgressView = this.J2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        t12Var.setAlpha(1.0f);
        t12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((q32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                bxbVar = yv1Var.e;
                k2dVar = yv1Var.i();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    k2dVar = mk7.w1(i3).b2(Long.valueOf(this.d1));
                    bxbVar = null;
                } else if (j < 0) {
                    bxbVar = mk7.w1(i3).O0(Long.valueOf(-this.d1));
                    k2dVar = null;
                }
            }
            z = eVar instanceof yv1;
            if ((z && this.c2 != 2) || bxbVar != null || k2dVar != null) {
                if (bxbVar != null) {
                    this.S2 = qe2.p(bxbVar);
                    this.T2 = qe2.u(bxbVar);
                    this.U2 = qe2.o(bxbVar);
                    this.V2 = qe2.r(bxbVar);
                    this.W2 = !qe2.V(bxbVar) && qe2.r(bxbVar);
                    this.X2 = qe2.q(bxbVar);
                    this.R2 = qe2.l(bxbVar);
                } else {
                    this.V2 = faf.v(k2dVar) || faf.D(k2dVar);
                    this.W2 = !z || ((yv1) eVar).h == null;
                }
            }
            if (this.K0) {
                this.S2 = true;
                this.T2 = true;
            }
            if (this.Y2) {
                this.V2 = false;
                this.W2 = false;
            }
            w12 w12Var = this.Q1;
            if (z || this.c2 == 2) {
                w12Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            h64Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            c72Var = chatAttachAlertPhotoLayout3.h0;
            if (c72Var != null) {
                c72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = sz4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            nm.r(chatAttachAlertPhotoLayout3.t1);
            if (!((w22Var.n1 instanceof yv1) && w22Var.h0() == null) && w22Var.c2 == 0) {
                oz4 oz4Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = oz4Var != null ? oz4Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    h64Var.setText(fj6.M0(2131747716, null));
                    h64Var.a(0, 0, 0);
                } else {
                    bxb h0 = w22Var.h0();
                    h64Var.a(R.raw.media_forbidden, ex7.f2, ex7.f2);
                    if (qe2.P(7, h0)) {
                        h64Var.setText(fj6.M0(2131749202, null));
                    } else if (nm.F1(h0.banned_rights)) {
                        h64Var.setText(fj6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        h64Var.setText(fj6.a0("AttachMediaRestricted", null, 2131753909, fj6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                oz4 oz4Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = oz4Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? oz4Var2.e : oz4Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.Y1.a).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(fj6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            my4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = my4Var;
            if (my4Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (h64Var != null) {
                    h64Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            w12Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    b62 b62Var = new b62(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = b62Var;
                    this.I1[5] = b62Var;
                    z52 z52Var = this.y4;
                    if (z52Var != null) {
                        b62Var.setDelegate(z52Var);
                    } else {
                        b62Var.setDelegate(new c12(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                k22Var = this.x1;
            } else if (this.R0) {
                L0(false);
                k22Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                dc7 dc7Var = this.O2;
                if (dc7Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (dc7Var.W3()) {
                            J0(false);
                            k22Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.i3()) {
                            L0(false);
                            k22Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            k22Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            k22Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            k22Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                k22Var = chatAttachAlertPhotoLayout;
            }
            t12Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == k22Var || this.v4) {
                R();
                k22Var2 = this.K1;
                if (k22Var2 != k22Var) {
                    this.d.removeView(k22Var2);
                    this.K1.C();
                    this.K1.setVisibility(8);
                    this.K1.B();
                }
                this.v4 = false;
                this.K1 = k22Var;
                this.M = true;
                if (k22Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, euh.c(-1.0f, -1));
                }
                k22Var.setAlpha(1.0f);
                k22Var.setVisibility(0);
                k22Var.T(null);
                k22Var.U();
                p1(k22Var);
                z2 = k22Var.r() != 0;
                if (o52Var.g != z2) {
                    o52Var.g = z2;
                    o52Var.a();
                }
                D(false);
                T0(this.k1, false);
                D(true);
            }
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.H2.f();
            j0().setText("");
            this.G2.g1(0, 1000000);
        }
        k2dVar = null;
        bxbVar = null;
        z = eVar instanceof yv1;
        if (z) {
            if (bxbVar != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            w12 w12Var2 = this.Q1;
            if (z) {
            }
            w12Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            h64Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            c72Var = chatAttachAlertPhotoLayout3.h0;
            if (c72Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = sz4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            nm.r(chatAttachAlertPhotoLayout3.t1);
            if (w22Var.n1 instanceof yv1) {
            }
            oz4 oz4Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = oz4Var3 != null ? oz4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(fj6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            my4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = my4Var;
            if (my4Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (h64Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            w12Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            k22Var = this.x1;
            t12Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == k22Var) {
            }
            R();
            k22Var2 = this.K1;
            if (k22Var2 != k22Var) {
            }
            this.v4 = false;
            this.K1 = k22Var;
            this.M = true;
            if (k22Var.getParent() == null) {
            }
            k22Var.setAlpha(1.0f);
            k22Var.setVisibility(0);
            k22Var.T(null);
            k22Var.U();
            p1(k22Var);
            if (k22Var.r() != 0) {
            }
            if (o52Var.g != z2) {
            }
            D(false);
            T0(this.k1, false);
            D(true);
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.H2.f();
            j0().setText("");
            this.G2.g1(0, 1000000);
        }
        if (bxbVar != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        w12 w12Var22 = this.Q1;
        if (z) {
        }
        w12Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        w22Var = chatAttachAlertPhotoLayout3.d;
        h64Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        c72Var = chatAttachAlertPhotoLayout3.h0;
        if (c72Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = sz4.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        nm.r(chatAttachAlertPhotoLayout3.t1);
        if (w22Var.n1 instanceof yv1) {
        }
        oz4 oz4Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = oz4Var32 != null ? oz4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.q0();
        if (!PhotoViewer.s0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(fj6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.D(true);
        my4Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = my4Var;
        if (my4Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (h64Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        w12Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        k22Var = this.x1;
        t12Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == k22Var) {
        }
        R();
        k22Var2 = this.K1;
        if (k22Var2 != k22Var) {
        }
        this.v4 = false;
        this.K1 = k22Var;
        this.M = true;
        if (k22Var.getParent() == null) {
        }
        k22Var.setAlpha(1.0f);
        k22Var.setVisibility(0);
        k22Var.T(null);
        k22Var.U();
        p1(k22Var);
        if (k22Var.r() != 0) {
        }
        if (o52Var.g != z2) {
        }
        D(false);
        T0(this.k1, false);
        D(true);
        this.C3 = j1(this.K1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.K1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.H2.f();
        j0().setText("");
        this.G2.g1(0, 1000000);
    }

    public final void v1() {
        gva gvaVar = this.k2;
        if (gvaVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? yle.Qg : yle.d5;
        ule uleVar = this.a;
        int u0 = yle.u0(i, uleVar);
        gvaVar.setTitleColor(u0);
        gvaVar.e0(u0, false);
        gvaVar.d0(yle.u0(z ? yle.Rg : yle.C5, uleVar), false);
        gvaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.k1) {
            return false;
        }
        k22 k22Var = this.K1;
        return k22Var == this.s1 || k22Var == this.z1;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.m0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return i > nm.M(20.0f);
    }

    public final boolean y0(View view) {
        k22 k22Var = this.K1;
        return r0() > this.W.e && this.L1 == null && I(k22Var) && k22Var.getKeyboardList() == view;
    }

    public w22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
