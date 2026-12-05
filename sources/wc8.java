// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class wc8 extends bua implements nt7 {
    public static final /* synthetic */ int Y3 = 0;
    public ok5 A0;
    public boolean A1;
    public boolean A2;
    public final k35 A3;
    public ok5 B0;
    public long B1;
    public float B2;
    public final am0 B3;
    public int C0;
    public final float C1;
    public e51 C2;
    public TL_stories.TL_premium_boostsStatus C3;
    public final ujb D0;
    public int D1;
    public r D2;
    public xh1 D3;
    public final hc8 E0;
    public boolean E1;
    public int E2;
    public long E3;
    public final kb8 F0;
    public int F1;
    public boolean F2;
    public long F3;
    public final View G0;
    public int G1;
    public final a40 G2;
    public boolean G3;
    public final ImageView H0;
    public int H1;
    public final co H2;
    public TLRPC.TL_channels_sendAsPeers H3;
    public final LinearLayout I0;
    public final vc8 I1;
    public final um I2;
    public final db8 I3;
    public final xb8 J0;
    public final rp J1;
    public final um J2;
    public int J3;
    public un K0;
    public sc8 K1;
    public float K2;
    public final db8 K3;
    public un L0;
    public boolean L1;
    public long L2;
    public final ArrayList L3;
    public um M0;
    public mdb M1;
    public boolean M2;
    public final ArrayList M3;
    public um N0;
    public boolean N1;
    public boolean N2;
    public boolean N3;
    public boolean O0;
    public boolean O1;
    public boolean O2;
    public boolean O3;
    public boolean P0;
    public boolean P1;
    public boolean P2;
    public final k97 P3;
    public long Q0;
    public xb8 Q1;
    public pk5 Q2;
    public final um Q3;
    public long R0;
    public to2 R1;
    public final qk8 R2;
    public final um R3;
    public boolean S0;
    public g18 S1;
    public boolean S2;
    public final um S3;
    public boolean T0;
    public h18 T1;
    public vb8 T2;
    public float T3;
    public boolean U0;
    public go7 U1;
    public FrameLayout U2;
    private final Path U3;
    public boolean V0;
    public pb8 V1;
    public xb V2;
    public boolean V3;
    public final dc8 W0;
    public w02 W1;
    public boolean W2;
    public ValueAnimator W3;
    public final FrameLayout X0;
    public ok5 X1;
    public rb8 X2;
    public float X3;
    public final vl Y0;
    public ValueAnimator Y1;
    public float Y2;
    public final ImageReceiver Z0;
    public za9 Z1;
    public boolean Z2;
    public final ImageReceiver a1;
    public LinearLayout a2;
    public boolean a3;
    public final ArrayList b1;
    public TextView b2;
    public boolean b3;
    public Runnable c1;
    public TextView c2;
    public boolean c3;
    public final ac8 d1;
    public mfb d2;
    public boolean d3;
    public final yx3 e1;
    public ViewPropertyAnimator e2;
    public boolean e3;
    public y9a f1;
    public final hm0 f2;
    public final ImageReceiver f3;
    public float g1;
    public final hm0 g2;
    public gm g3;
    public final pc0 h1;
    public final Paint h2;
    public final ImageReceiver h3;
    public final tc8 i1;
    public int i2;
    public em i3;
    public final nfb j1;
    public ValueAnimator j2;
    public boolean j3;
    public etf k1;
    public float k2;
    public boolean k3;
    public int l1;
    public float l2;
    public za9 l3;
    public b8 m1;
    public float m2;
    public boolean m3;
    public rc8 n1;
    public int n2;
    public float n3;
    public TL_stories.PeerStories o1;
    public boolean o2;
    public boolean o3;
    public final ArrayList p1;
    public boolean p2;
    public float p3;
    public final ImageView q0;
    public final ArrayList q1;
    public boolean q2;
    public int q3;
    public final ImageView r0;
    public final uc8 r1;
    public boolean r2;
    public int r3;
    public final b6 s0;
    public final st9 s1;
    public int s2;
    public int s3;
    public final x89 t0;
    public ArrayList t1;
    public final int t2;
    public db8 t3;
    public final ImageView u0;
    public int u1;
    public TextView u2;
    public float u3;
    public final w73 v0;
    public long v1;
    public n02 v2;
    public boolean v3;
    public final ghb w0;
    public boolean w1;
    public int w2;
    public z17 w3;
    public final xb8 x0;
    public boolean x1;
    public int x2;
    public b8 x3;
    public qdb y0;
    public boolean y1;
    public boolean y2;
    public b8 y3;
    public ok5 z0;
    public boolean z1;
    public z81 z2;
    public final jm0 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public wc8(Context context, final ujb ujbVar, uc8 uc8Var, w73 w73Var) {
        super(context, null);
        this.V0 = true;
        this.b1 = new ArrayList();
        this.l1 = -5;
        this.C1 = 1.0f;
        vc8 vc8Var = new vc8(this);
        this.I1 = vc8Var;
        this.k2 = -1.0f;
        this.l2 = -1.0f;
        this.m2 = -1.0f;
        this.t2 = ConnectionsManager.generateClassGuid();
        this.I2 = new um(this);
        this.J2 = new um(this);
        qk8 qk8Var = new qk8();
        this.R2 = qk8Var;
        this.Y2 = 1.0f;
        this.I3 = new db8(this, (byte) 0);
        this.K3 = new db8(this, (byte) 1);
        this.L3 = new ArrayList();
        this.M3 = new ArrayList();
        this.P3 = new k97(this, (byte) 8);
        this.Q3 = new um(this);
        this.R3 = new um(this);
        this.S3 = new um(this);
        this.U3 = new Path();
        qk8Var.E = new yi4((Object) this, (byte) 25);
        a40 a40Var = new a40();
        a40Var.g = new ArrayList();
        this.G2 = a40Var;
        this.H2 = new co((int[]) null);
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        vl vlVar = new vl(this, (byte) 5);
        this.Y0 = vlVar;
        vlVar.B0 = false;
        vlVar.A1 = true;
        vlVar.y = true;
        vlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.f3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.h3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.Z0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.a1 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        vlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.h1 = new pc0((hvb) null);
        this.D0 = ujbVar;
        this.r1 = uc8Var;
        this.J1 = uc8Var.g;
        this.M1 = kh7.s1(nic.t0).O1();
        uc8Var.l.setColor(-16777216);
        this.h2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.v0 = w73Var;
        setClipChildren(false);
        ac8 ac8Var = new ac8(this, context, this.W0, w73Var, ujbVar);
        this.d1 = ac8Var;
        am0 am0Var = new am0(w73Var, lvb.Je, 0.8f);
        this.B3 = am0Var;
        h35 h35Var = new h35();
        h35Var.a(mo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !tla.e()) {
            this.A3 = null;
        } else {
            k35 k35Var = new k35(h35Var);
            this.A3 = k35Var;
            k35Var.l(pl.M(8.0f));
            h35Var = k35Var;
        }
        pqc pqcVar = new pqc(this);
        jm0 jm0Var = new jm0(h35Var, h35Var, h35Var);
        jm0Var.h = pqcVar;
        jm0Var.i = this;
        this.z3 = jm0Var;
        this.f2 = jm0Var.c(this, am0Var, false);
        hm0 c = jm0Var.c(this, am0Var, false);
        this.g2 = c;
        c.v(pl.M(32.0f));
        dc8 dc8Var = new dc8(this, context, uc8Var, ujbVar);
        this.W0 = dc8Var;
        dc8Var.setClipChildren(false);
        this.e1 = new yx3(this.w2, dc8Var);
        dc8Var.addView(ac8Var, j0f.c(-1.0f, -1));
        hc8 hc8Var = new hc8(this, getContext(), ujbVar.E, ujbVar, w73Var);
        this.E0 = hc8Var;
        hc8Var.b0.setOnClickListener(new eb8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.H0 = imageView;
        imageView.setImageDrawable(uc8Var.m);
        int M = pl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new eb8(this, (byte) 2));
        imageView.setContentDescription(ag6.M0(2131745131, null));
        x6f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(uc8Var.n);
        imageView2.setPadding(M, M, M, M);
        xb8 xb8Var = new xb8(this, getContext(), (byte) 1);
        this.J0 = xb8Var;
        un unVar = this.L0;
        if (unVar != null) {
            unVar.setCallback(xb8Var);
        }
        xb8Var.setWillNotDraw(false);
        xb8Var.setOnClickListener(new eb8(this, (byte) 3));
        xb8 xb8Var2 = new xb8(this, getContext(), (byte) 2);
        this.x0 = xb8Var2;
        un unVar2 = this.K0;
        if (unVar2 != null) {
            unVar2.setCallback(xb8Var2);
        }
        xb8Var2.setWillNotDraw(false);
        byte b = 4;
        xb8Var2.setOnClickListener(new eb8(this, b));
        xb8Var2.setOnLongClickListener(new v0(this, ujbVar, b));
        qdb qdbVar = new qdb(context, uc8Var);
        this.y0 = qdbVar;
        qdbVar.setPadding(M, M, M, M);
        xb8Var2.addView(this.y0, j0f.e(40, 40, 3));
        xb8Var.addView(imageView2, j0f.e(40, 40, 3));
        x6f.b(xb8Var2, 0.3f, 5.0f);
        x6f.b(xb8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        vlVar.A1 = true;
        vlVar.p0(dc8Var);
        st9 st9Var = new st9(10);
        this.s1 = st9Var;
        dc8Var.setOutlineProvider(st9Var);
        dc8Var.setClipToOutline(true);
        addView(dc8Var);
        tc8 tc8Var = new tc8(context, vc8Var);
        this.i1 = tc8Var;
        tc8Var.setOnClickListener(new View.OnClickListener(this) { // from class: fb8
            public final /* synthetic */ wc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ujb ujbVar2 = ujbVar;
                wc8 wc8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!wc8Var.I1.h()) {
                            wc8Var.Z0(true);
                            break;
                        } else {
                            ujbVar2.T();
                            if (!ujb.D1) {
                                kh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            wc8Var.s0.setContentDescription(ag6.M0(!ujb.D1 ? 2131748057 : 2131743445, null));
                            break;
                        }
                    default:
                        long j = nic.h(wc8Var.w2).n;
                        long j2 = wc8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ujbVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                ujbVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = wx6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", wc8Var.v1);
                            ujbVar2.L(new pq6(j3, null));
                            break;
                        }
                }
            }
        });
        dc8Var.addView(tc8Var, j0f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.I0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, j0f.r(40, 40, 5));
        linearLayout.addView(xb8Var, j0f.r(40, 40, 5));
        linearLayout.addView(xb8Var2, j0f.r(40, 40, 5));
        addView(linearLayout, j0f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.q0 = imageView3;
        imageView3.setImageDrawable(uc8Var.q);
        imageView3.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        imageView3.setBackground(lvb.f0(-1, 1, -1));
        imageView3.setContentDescription(ag6.M0(2131754834, null));
        dc8Var.addView(imageView3, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.r0 = imageView4;
        imageView4.setImageDrawable(uc8Var.r);
        imageView4.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        imageView4.setBackground(lvb.f0(-1, 1, -1));
        imageView4.setContentDescription(ag6.M0(2131754803, null));
        dc8Var.addView(imageView4, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new is7(ujbVar, (byte) 9));
        imageView3.setOnClickListener(new vh(this, w73Var, ujbVar, context, uc8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.s0 = b6Var;
        dc8Var.addView(b6Var, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        x89 x89Var = new x89(context);
        this.t0 = x89Var;
        x89Var.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        b6Var.addView(x89Var);
        ImageView imageView5 = new ImageView(context);
        this.u0 = imageView5;
        imageView5.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        imageView5.setImageDrawable(uc8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        ghb ghbVar = new ghb(context);
        this.w0 = ghbVar;
        ghbVar.setOnClickListener(new eb8(this, (byte) 0));
        dc8Var.addView(ghbVar, j0f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: fb8
            public final /* synthetic */ wc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ujb ujbVar2 = ujbVar;
                wc8 wc8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!wc8Var.I1.h()) {
                            wc8Var.Z0(true);
                            break;
                        } else {
                            ujbVar2.T();
                            if (!ujb.D1) {
                                kh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            wc8Var.s0.setContentDescription(ag6.M0(!ujb.D1 ? 2131748057 : 2131743445, null));
                            break;
                        }
                    default:
                        long j = nic.h(wc8Var.w2).n;
                        long j2 = wc8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                ujbVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                ujbVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = wx6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", wc8Var.v1);
                            ujbVar2.L(new pq6(j3, null));
                            break;
                        }
                }
            }
        });
        this.j1 = new nfb(this, uc8Var);
        dc8Var.addView(hc8Var, j0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.G0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        kb8 kb8Var = new kb8(this, context, ujbVar, ujbVar.w, view, frameLayout, ujbVar);
        this.F0 = kb8Var;
        dc8Var.addView(view, j0f.e(-1, rt7.d3, 87));
        dc8Var.addView(kb8Var, j0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        dc8Var.addView(frameLayout, j0f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = pl.M(20.0f);
        int o = mo2.o(-1, 100);
        b6Var.setBackground(lvb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = pl.M(20.0f);
        int o2 = mo2.o(-1, 100);
        imageView3.setBackground(lvb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = pl.M(20.0f);
        int o3 = mo2.o(-1, 100);
        imageView4.setBackground(lvb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = pl.M(20.0f);
        int o4 = mo2.o(-1, 100);
        imageView.setBackground(lvb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = pl.M(20.0f);
        int o5 = mo2.o(-1, 100);
        xb8Var2.setBackground(lvb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = pl.M(20.0f);
        int o6 = mo2.o(-1, 100);
        xb8Var.setBackground(lvb.i0(M7, M7, M7, M7, 0, o6, o6));
        vtb vtbVar = hc8Var.W;
        View m = vtbVar.m(context);
        pl.D2(m);
        addView(m);
        vtbVar.D = new us1(this, (byte) 2);
        vtbVar.Q(this);
    }

    public static void S0(ldb ldbVar, ImageReceiver imageReceiver, String str) {
        if (ldbVar.s) {
            imageReceiver.Y(null, null, lr5.g(ldbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(lr5.g(ldbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.w2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.I2.c;
        zaa zaaVar = this.D0.x;
        return (1.0f - (zaaVar == null ? 0.0f : zaaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        ujb ujbVar;
        if (!this.I1.f || (ujbVar = this.D0) == null || ujbVar.B0 == null || x0(true)) {
            return 0L;
        }
        return ujbVar.B0.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.Z1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ok5 ok5Var;
        a40 a40Var;
        vx vxVar;
        if (viewGroup != null) {
            ok5 ok5Var2 = this.z0;
            if ((ok5Var2 == null || !ok5Var2.W) && ((ok5Var = this.A0) == null || !ok5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        hc8 hc8Var = this.E0;
                        if (childAt == hc8Var) {
                            Rect rect = pl.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                peb pebVar = hc8Var.b0;
                                if (pebVar.x == 1.0f && !hc8Var.s0) {
                                    if (top > pebVar.getTranslationY() + (hc8Var.r0.getTop() - hc8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = pl.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.W0 || (a40Var = this.G2) == null || (vxVar = (vx) a40Var.e) == null || !A0(vxVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ac8 ac8Var = this.d1;
                            if (childAt == ac8Var && ac8Var.b == null && (f < pl.M(60.0f) || f > viewGroup.getMeasuredWidth() - pl.M(60.0f))) {
                                Matrix matrix = ac8Var.e;
                                float[] fArr = ac8Var.f;
                                for (int i2 = 0; i2 < ac8Var.getChildCount(); i2++) {
                                    View childAt2 = ac8Var.getChildAt(i2);
                                    if (childAt2 != ac8Var.d && (childAt2 instanceof jhb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                kb8 kb8Var = this.F0;
                                if (childAt == kb8Var) {
                                    bwb bwbVar = kb8Var.f;
                                    su suVar = kb8Var.c;
                                    bwb bwbVar2 = kb8Var.f;
                                    bwbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - kb8Var.getX()) - bwbVar2.getX()), (int) ((f2 - kb8Var.getY()) - bwbVar2.getY()))) {
                                        if (kb8Var.g0) {
                                            continue;
                                        } else if (!this.p2) {
                                            if (f2 <= kb8Var.r() + kb8Var.getY() && suVar.F(f, (f2 - kb8Var.getY()) - suVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.p2) {
                                        if (childAt == this.V1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            pb8 pb8Var = this.V1;
                                            if (pb8Var != null && childAt == pb8Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && A0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean B0(View view, MotionEvent motionEvent) {
        float x = getX();
        dc8 dc8Var = this.W0;
        float x2 = view.getX() + dc8Var.getX() + x;
        float y = view.getY() + dc8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean C0() {
        fdb fdbVar;
        ujb ujbVar = this.D0;
        return (ujbVar == null || (fdbVar = ujbVar.O0) == null || fdbVar.e != 4) ? false : true;
    }

    public final boolean D0() {
        TLRPC.User X1;
        return C0() && (X1 = kh7.s1(this.w2).X1(Long.valueOf(this.D0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean E0();

    public final void F0(ValueAnimator valueAnimator) {
        this.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-pl.M(8.0f)) * this.X3;
        tc8 tc8Var = this.i1;
        tc8Var.setTranslationY(f);
        tc8Var.setAlpha(1.0f - this.X3);
        float f2 = (-pl.M(8.0f)) * this.X3;
        ImageView imageView = this.q0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.X3);
        float f3 = (-pl.M(8.0f)) * this.X3;
        ImageView imageView2 = this.r0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.X3);
        float f4 = (-pl.M(8.0f)) * this.X3;
        b6 b6Var = this.s0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.X3) * this.Y2);
        xb8 xb8Var = this.Q1;
        if (xb8Var != null) {
            xb8Var.setTranslationY(pl.M(8.0f) * this.X3);
            this.Q1.setAlpha(1.0f - this.X3);
        }
        ghb ghbVar = this.w0;
        if (ghbVar != null) {
            ghbVar.setTranslationY((-pl.M(8.0f)) * this.X3);
            ghbVar.setAlpha(1.0f - this.X3);
        }
        this.E0.setAlpha(1.0f - this.X3);
        sc8 sc8Var = this.K1;
        float f5 = sc8Var == null ? 0.0f : ((ljb) sc8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        xb8 xb8Var2 = this.x0;
        if (xb8Var2 != null) {
            xb8Var2.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.H0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        xb8 xb8Var3 = this.J0;
        if (xb8Var3 != null) {
            xb8Var3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.setAlpha(1.0f - this.X3);
            invalidate();
        }
        this.W0.invalidate();
    }

    public final void G0(nb9 nb9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && nb9Var == null) {
            d0();
            this.M1.i0(this.v1, vc8Var.a, null);
        } else if (nb9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(this.w2).r.get("❤");
            if (tL_availableReaction != null) {
                this.j3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = jb9.a();
                lr5 b = lr5.b(document);
                ImageReceiver imageReceiver = this.f3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.k3 = true;
                this.M1.i0(this.v1, vc8Var.a, nb9.c(tL_availableReaction));
            }
        } else {
            d0();
            this.M1.i0(this.v1, vc8Var.a, nb9Var);
        }
        TL_stories.StoryItem storyItem2 = vc8Var.a;
        xb8 xb8Var = this.x0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.y0.setReaction(null);
            xb8Var.setContentDescription(ag6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.y0.setReaction(nb9.d(reaction));
            xb8Var.setContentDescription(ag6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.x1 && z2) {
            TL_stories.StoryItem storyItem3 = vc8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = vc8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = vc8Var.a;
        qb9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        k1(true);
    }

    public final void H0() {
        ie6 ie6Var;
        if (this.H3 == null) {
            ujb ujbVar = this.D0;
            if (ujbVar != null && (ie6Var = ujbVar.B0) != null) {
                if (ie6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = kh7.s1(this.w2).L1(this.v1, true);
            this.H3 = L1;
            pb8 pb8Var = this.V1;
            if (pb8Var == null || L1 == null) {
                return;
            }
            pb8Var.F2(true);
        }
    }

    public final boolean I0() {
        pb8 pb8Var = this.V1;
        if (pb8Var == null) {
            return false;
        }
        boolean z = pb8Var.o3;
        if (z) {
            pb8Var.g2();
        }
        pl.f3(new db8(this, (byte) 5), 300L);
        return z;
    }

    public final void J0() {
        long j;
        jb8 jb8Var;
        ly0 ly0Var;
        int i;
        kh7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.V1.getTextWithEntities();
        long e = nic.h(this.w2).e();
        TLRPC.Peer l = this.D0.B0.l();
        if (l != null) {
            e = uh3.n(l);
        }
        Context context = getContext();
        int i2 = this.w2;
        String r = uh3.r(i2, this.v1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.E3;
        jb8 jb8Var2 = new jb8(this, (byte) 0);
        w73 w73Var = new w73();
        ly0 ly0Var2 = new ly0(1, (hvb) w73Var, context, false);
        ly0Var2.F();
        ly0Var2.u0 = false;
        LinearLayout i3 = io9.i(context, 1);
        ly0Var2.N = i3;
        int[] iArr = kh7.s1(i2).W3;
        CharSequence j0 = e97.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            jb8Var = jb8Var2;
            ly0Var = ly0Var2;
            i = ((pm[]) spannable.getSpans(0, j0.length(), pm.class)).length + ((rx3[]) spannable.getSpans(0, j0.length(), rx3.class)).length;
        } else {
            j = j2;
            jb8Var = jb8Var2;
            ly0Var = ly0Var2;
            i = 0;
        }
        int max = (int) Math.max(messageMinPrice, j <= 0 ? 100L : j);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i4 = length * 7;
            int i5 = iArr[i4];
            int[] iArr2 = iArr;
            int i6 = iArr2[i4 + 2];
            if (i <= iArr2[i4 + 3] && j0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View b61Var = new b61(null, context, true);
        yd6 yd6Var = new yd6();
        yd6Var.c = e;
        yd6Var.f = textWithEntities;
        yd6Var.g = jArr[0];
        td6 td6Var = new td6(i2, context, true);
        LinearLayout i7 = io9.i(context, 0);
        hd hdVar = new hd(context, ag6.M0(2131748557, null), w73Var);
        i7.addView(hdVar, j0f.q(-1, -1, 1.0f, rt7.w1, 0, 0, 5, 0));
        hd hdVar2 = new hd(context, ag6.M0(2131748558, null), w73Var);
        i7.addView(hdVar2, j0f.q(-1, -1, 1.0f, rt7.w1, 5, 0, 5, 0));
        hd hdVar3 = new hd(context, ag6.M0(2131748559, null), w73Var);
        i7.addView(hdVar3, j0f.q(-1, -1, 1.0f, rt7.w1, 5, 0, 0, 0));
        gk5 gk5Var = new gk5(context, w73Var, r6);
        jb8 jb8Var3 = jb8Var;
        fkc[] fkcVarArr = {new fk5(jArr, b61Var, new no2[1], yd6Var, td6Var, i2, hdVar, hdVar2, hdVar3, gk5Var, new boolean[]{true}, (byte) 0)};
        td6Var.set(yd6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = kh7.s1(i2).n4.W2.f();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i9] >= messageMinPrice) {
                if (i9 > 0 && arrayList.isEmpty() && iArr4[i9] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i10 = iArr4[i9];
                if (i10 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                } else {
                    arrayList.add(Integer.valueOf(i10));
                    if (iArr4[i9] == f) {
                        break;
                    }
                }
            }
            i9++;
            iArr3 = iArr4;
            i8 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) a10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        gk5Var.f0 = iArr5;
        gk5Var.setValue((int) jArr[0]);
        i3.addView(gk5Var, j0f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        fkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, j0f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = lvb.j5;
        TextView b = n8f.b(context, 20.0f, i12, true, w73Var);
        io9.p(b, 17, null, 2131748554);
        i3.addView(b, j0f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = n8f.b(context, 14.0f, i12, false, w73Var);
        b2.setGravity(17);
        io9.q(null, null, 2131748555, new Object[]{r}, b2);
        i3.addView(b2, j0f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(td6Var, j0f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(b61Var, j0f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ly0Var.show();
        b61Var.setOnClickListener(new d05(jb8Var3, jArr, ly0Var, (byte) 4));
    }

    public final void K0() {
        vc8 vc8Var = this.I1;
        if (vc8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = vc8Var.a.id;
        tL_stories_exportStoryLink.peer = kh7.s1(this.w2).j1(this.v1);
        ConnectionsManager.getInstance(this.w2).sendRequest(tL_stories_exportStoryLink, new wb8());
    }

    public final void L0() {
        if (this.V1 == null) {
            return;
        }
        l0();
        this.C2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.C2.X0(-1, true);
        e51 e51Var = this.C2;
        e51Var.a1 = this.v1;
        e51Var.v0();
        this.C2.j0().setText(this.V1.getFieldText());
        ((ljb) this.K1).h(this.C2);
    }

    public final void M0() {
        Bundle bundle = new Bundle();
        long j = this.v1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = kh7.s1(this.w2).S0(this.v1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.D0.L(new bw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((cx9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((uw9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        ie6 ie6Var;
        zk8 zk8Var;
        zk8 zk8Var2;
        if (!this.E1) {
            this.G2.e = null;
            return;
        }
        vc8 vc8Var = this.I1;
        if (!vc8Var.f) {
            if (!vc8Var.e) {
                ef4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((ljb) this.K1).c(null, null, 0L, this.G2);
                a40 a40Var = this.G2;
                a40Var.e = null;
                a40Var.a = false;
                return;
            }
            if (vc8Var.c() == null || !new File(this.I1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.I1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.v1;
                    try {
                        document2 = mdb.B(this.w2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.I1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = ze4.H(this.w2).G(this.I1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.w2);
                            sb.append("&id=");
                            sb.append(document2.id);
                            sb.append("&hash=");
                            sb.append(document2.access_hash);
                            sb.append("&dc=");
                            sb.append(document2.dc_id);
                            sb.append("&size=");
                            sb.append(document2.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(document2.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(this.I1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(ze4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.I1.a.id);
                            sb.append("&did=");
                            sb.append(this.I1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + ze4.s(null, document2) + sb.toString());
                            ef4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.L2 = (long) (e97.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((ljb) this.K1).c(document, uri, j, this.G2);
                            this.W0.invalidate();
                            return;
                        }
                    } catch (Exception unused2) {
                        document2 = null;
                    }
                } else {
                    document = null;
                    uri = null;
                }
            } else {
                Uri fromFile = Uri.fromFile(new File(this.I1.c()));
                ef4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.L2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                ef4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((ljb) this.K1).c(document, uri, j, this.G2);
            this.W0.invalidate();
            return;
        }
        sc8 sc8Var = this.K1;
        TL_stories.StoryItem storyItem3 = vc8Var.a;
        long j2 = this.v1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        a40 a40Var2 = this.G2;
        ljb ljbVar = (ljb) sc8Var;
        ljbVar.i(true, true);
        ie6 ie6Var2 = ljbVar.d.B0;
        if (ie6Var2 == null || ie6Var2.b != j2 || !ie6Var2.i(inputGroupCall)) {
            je6 je6Var = ljbVar.d.E0;
            if (je6Var != null) {
                je6Var.e(j2, null);
                je6 je6Var2 = ljbVar.d.E0;
                je6Var2.getClass();
                mub mubVar = je6Var2.c;
                if (mubVar != null) {
                    mubVar.a();
                }
                pe6 pe6Var = je6Var2.e;
                if (pe6Var != null) {
                    if (pe6Var.d != 0 || pe6Var.e != 0) {
                        pe6Var.e = 0;
                        pe6Var.d = 0;
                        pe6Var.requestLayout();
                    }
                    z81 z81Var = je6Var2.f;
                    z81Var.c = null;
                    z81Var.invalidate();
                }
                je6Var2.y = false;
                je6Var2.f(false, false);
            }
            me6 me6Var = me6.E;
            if (me6Var == null || me6Var.b == null || (zk8Var2 = me6Var.a) == null || !zk8Var2.g() || !me6Var.b.i(inputGroupCall)) {
                ie6Var = null;
            } else {
                ie6Var = me6Var.b;
                if (me6Var.a != null) {
                    xk8 xk8Var = me6Var.e;
                    me6Var.e = null;
                    le6 le6Var = me6Var.d;
                    if (le6Var != null) {
                        le6Var.a = null;
                    }
                    oe6 oe6Var = me6Var.f;
                    me6Var.f = null;
                    me6Var.a.a(new d75(xk8Var, oe6Var, (byte) 8));
                }
            }
            ujb ujbVar = ljbVar.d;
            ie6 ie6Var3 = ujbVar.B0;
            if (ie6Var3 != null && ie6Var3 != ie6Var) {
                if (ie6Var3.n || me6.a(ie6Var3)) {
                    if (ie6Var == null) {
                        ujb ujbVar2 = ljbVar.d;
                        je6 je6Var3 = ujbVar2.E0;
                        ie6 ie6Var4 = ujbVar2.B0;
                        if (ie6Var4 instanceof cx9) {
                            pe6 pe6Var2 = je6Var3.e;
                            if (pe6Var2 != null) {
                            }
                        } else if (ie6Var4 instanceof uw9) {
                            mub mubVar2 = je6Var3.c;
                            if (mubVar2 == null) {
                                mubVar2 = null;
                            }
                            if (mubVar2 != null) {
                            }
                        } else {
                            je6Var3.getClass();
                        }
                    }
                    ljbVar.d.B0.d();
                } else {
                    ljbVar.d.B0.h();
                }
                ujbVar = ljbVar.d;
                ujbVar.B0 = null;
            }
            if (ie6Var != null) {
                ujbVar.B0 = ie6Var;
            }
            me6 me6Var2 = me6.E;
            if (me6Var2 != null && (zk8Var = me6Var2.a) != null && zk8Var.g()) {
                me6Var2.a.b();
            }
            ujb ujbVar3 = ljbVar.d;
            tjb tjbVar = ujbVar3.A0;
            if (tjbVar != null) {
                tjbVar.release(null);
                ujbVar3 = ljbVar.d;
                ujbVar3.A0 = null;
            }
            a40 a40Var3 = ujbVar3.G0;
            if (a40Var3 != null) {
                a40Var3.c = null;
                a40Var3.b = null;
                a40Var3.a = false;
                a40Var3.e = null;
                a40Var3.f = null;
                a40Var3.d = null;
                a40Var3.m();
                ujbVar3 = ljbVar.d;
                ujbVar3.G0 = null;
            }
            if (ujbVar3.B0 == null) {
                ie6 ie6Var5 = ie6.N;
                if (ie6Var5 == null || !ie6Var5.i(inputGroupCall)) {
                    ujb ujbVar4 = ljbVar.d;
                    ujbVar4.B0 = ie6.g(ljbVar.c, ujbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    ljbVar.d.B0 = ie6.N;
                }
            }
            ujb ujbVar5 = ljbVar.d;
            ujbVar5.E0.a(ujbVar5.B0);
            ujb ujbVar6 = ljbVar.d;
            ie6 ie6Var6 = ujbVar6.B0;
            me6 me6Var3 = me6.E;
            if (me6Var3 == null) {
                me6Var3 = new me6();
                me6.E = me6Var3;
            }
            zk8 zk8Var3 = me6Var3.a;
            if (zk8Var3 != null && zk8Var3.f()) {
                zk8 zk8Var4 = me6Var3.a;
                if (zk8Var4.c != 0) {
                    if (me6Var3.b != ie6Var6) {
                        zk8Var4.b();
                    }
                    ujb ujbVar7 = ljbVar.d;
                    ujbVar7.G0 = a40Var2;
                    a40Var2.a = false;
                    a40Var2.e = ujbVar7.z0;
                    a40Var2.f = ujbVar7.E0.getVideoTextureView();
                    ujb ujbVar8 = ljbVar.d;
                    a40 a40Var4 = ujbVar8.G0;
                    je6 je6Var4 = ujbVar8.E0;
                    je6Var4.getClass();
                    a40Var4.d = null;
                    a40Var4.b = ujbVar8.B0;
                    je6Var4.e(j2, a40Var4);
                    ljbVar.d.G0.m();
                }
            }
            me6Var3.c = ujbVar6;
            me6Var3.c(ie6Var6);
            zk8 zk8Var5 = me6Var3.a;
            if (zk8Var5 == null || !zk8Var5.f()) {
                me6Var3.a = ee3.b().h(me6Var3);
            }
            ke6 ke6Var = me6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = me6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(ke6Var);
                }
                me6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(ke6Var);
                }
            }
            me6Var3.a.e();
            ujb ujbVar72 = ljbVar.d;
            ujbVar72.G0 = a40Var2;
            a40Var2.a = false;
            a40Var2.e = ujbVar72.z0;
            a40Var2.f = ujbVar72.E0.getVideoTextureView();
            ujb ujbVar82 = ljbVar.d;
            a40 a40Var42 = ujbVar82.G0;
            je6 je6Var42 = ujbVar82.E0;
            je6Var42.getClass();
            a40Var42.d = null;
            a40Var42.b = ujbVar82.B0;
            je6Var42.e(j2, a40Var42);
            ljbVar.d.G0.m();
        }
        this.W0.invalidate();
    }

    public final void O0() {
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if ((storyItem == null && vc8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = vc8Var.f();
        boolean z = vc8Var.e;
        if (f == null || !f.exists()) {
            X0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = pl.T0(parse);
                if (e21.b) {
                    if (T0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            W0();
                            return;
                        }
                        str2 = uri3;
                        T0 = q;
                        z = false;
                        if (z) {
                            kea.S(getAccountInstance(), null, null, parse, null, null, this.v1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            kea.S(getAccountInstance(), T0, str2, null, null, null, this.v1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = T0;
                if (z) {
                }
            }
        }
        parse = uri;
        String T02 = pl.T0(parse);
        if (e21.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void Q0(long j, boolean z) {
        if (this.E1 != z) {
            this.E1 = z;
            x89 x89Var = this.t0;
            if (z) {
                if (this.D0.a && Build.VERSION.SDK_INT < 33) {
                    ujb ujbVar = ((ljb) this.K1).d;
                    ujbVar.l1 = true;
                    ujbVar.U();
                    k97 k97Var = this.P3;
                    pl.r(k97Var);
                    pl.f3(k97Var, 100L);
                }
                N0(j);
                f1();
                x89Var.setAnimation(this.r1.u);
                this.E1 = true;
                this.i1.a.getImageReceiver().v0(true, true);
                vc8 vc8Var = this.I1;
                if (vc8Var.a != null) {
                    ef4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + vc8Var.a.id + " " + vc8Var.d());
                }
            } else {
                h0();
                x89Var.a();
                this.f1 = null;
                this.F2 = false;
                this.I2.e(true, 0.0f);
                this.W0.invalidate();
                invalidate();
                i0();
                ujb ujbVar2 = ((ljb) this.K1).d;
                ujbVar2.I0 = false;
                ujbVar2.U();
            }
            this.Y0.T(this.E1 ? 3 : 2);
            this.Z0.T(this.E1 ? 2 : 0);
            this.a1.T(this.E1 ? 2 : 0);
            if (this.w1 || this.x1) {
                mdb mdbVar = this.M1;
                long j2 = this.v1;
                boolean z2 = this.E1;
                lm6 lm6Var = mdbVar.m;
                yqc yqcVar = (yqc) lm6Var.f(j2);
                if (yqcVar == null) {
                    yqcVar = new yqc(mdbVar.a, j2, mdbVar);
                    lm6Var.k(j2, yqcVar);
                }
                yqcVar.b(z2);
            }
        }
    }

    public final void R0(int i, long j) {
        if (this.v1 != j) {
            vc8 vc8Var = this.I1;
            vc8Var.b = null;
            vc8Var.a = null;
        }
        this.v1 = j;
        this.t1 = null;
        g0(i);
        TL_stories.PeerStories peerStories = this.D0.Q0;
        mdb mdbVar = this.M1;
        boolean z = true;
        if (peerStories != null) {
            mdbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = mdbVar.x(j);
        if (x == null) {
            x = mdbVar.y(j);
        } else {
            z = false;
        }
        mdbVar.U(x, z);
    }

    public final void T0(long j, boolean z, boolean z2) {
        if (!z && j == this.F3 && this.G3 == z2) {
            return;
        }
        this.F3 = j;
        this.G3 = z2;
        tc8 tc8Var = this.i1;
        if (j < 0) {
            TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-j));
            dg0 dg0Var = tc8Var.b;
            dg0 dg0Var2 = tc8Var.b;
            dg0Var.l(pl.C2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                dg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(rt7.d4);
            qo2 qo2Var = new qo2(mutate, null);
            qo2Var.x = true;
            int M = pl.M(16.0f);
            int M2 = pl.M(16.0f);
            qo2Var.h = M;
            qo2Var.n = M2;
            dg0Var2.i(qo2Var);
            return;
        }
        if (this.w1 && !z2) {
            tc8Var.b.l(ag6.M0(2131745313, null), false);
            tc8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = kh7.s1(this.w2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            tc8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(rt7.d4);
            qo2 qo2Var2 = new qo2(mutate2, null);
            qo2Var2.x = true;
            int M3 = pl.M(16.0f);
            int M4 = pl.M(16.0f);
            qo2Var2.h = M3;
            qo2Var2.n = M4;
            tc8Var.b.i(qo2Var2);
        }
        if (X1 != null) {
            tc8Var.b.l(ux3.m(pl.C2(ix2.p(X1)), tc8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            tc8Var.b.l(null, false);
        }
    }

    public final void U0(float f, float f2, y9a y9aVar) {
        this.g1 = f;
        this.u3 = 1.0f / f2;
        if (this.f1 != y9aVar) {
            this.f1 = y9aVar;
            if (y9aVar != null) {
                ImageReceiver imageReceiver = y9aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    vl vlVar = this.Y0;
                    vlVar.d0 = null;
                    vlVar.a1.setShader(null);
                    vlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void V0(boolean z) {
        vc8 vc8Var = this.I1;
        if (vc8Var.a != null) {
            ujb ujbVar = this.D0;
            if (ujbVar.f != null) {
                String b = vc8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                    return;
                }
                vb8 vb8Var = new vb8(this, ujbVar.f.getContext(), b, b, kh7.s1(this.w2).l5() && (!(this.x1 || bjc.C(this.v1)) || ne2.t0(this.x1 ? kh7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null)), new ov0(this.v0, (byte) 5));
                this.T2 = vb8Var;
                vb8Var.Z1 = true;
                TL_stories.StoryItem storyItem = vc8Var.a;
                storyItem.dialogId = this.v1;
                vb8Var.w2 = storyItem;
                vb8Var.j2 = new qj4((Object) this, (byte) 23);
                ((ljb) this.K1).h(vb8Var);
            }
        }
    }

    public final void W0() {
        dc8 dc8Var = this.W0;
        w73 w73Var = this.v0;
        new c41(dc8Var, w73Var).t(ag6.M0(2131743429, null), w73Var).j();
    }

    public final void X0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = ag6.M0(R.string.AppName, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        qdVar.U = ag6.M0(2131746892, null);
        ((ljb) this.K1).h(qdVar);
    }

    public final void Y0(boolean z) {
        if (this.m3 != z) {
            vc8 vc8Var = this.I1;
            if (vc8Var.a != null) {
                this.m3 = z;
                byte b = 0;
                if (z) {
                    this.l3.setVisibility(0);
                }
                this.l3.setStoryItem(vc8Var.a);
                ujb ujbVar = ((ljb) this.K1).d;
                ujbVar.p1 = z;
                ujbVar.U();
                if (!z) {
                    if (this.l3.getReactionsWindow() != null) {
                        this.l3.getReactionsWindow().e();
                    }
                    this.l3.animate().alpha(0.0f).setDuration(150L).setListener(new nb8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n3, z ? 1.0f : 0.0f);
                this.l3.setTransitionProgress(this.n3);
                ofFloat.addUpdateListener(new hb8(this, (byte) 1));
                ofFloat.addListener(new mb8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(j63.g);
                ofFloat.start();
            }
        }
    }

    public final void Z0(boolean z) {
        if (this.A0 == null) {
            ok5 ok5Var = new ok5(getContext(), 1);
            ok5Var.o(1.0f, -56.0f);
            this.A0 = ok5Var;
            ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
            this.W0.addView(this.A0, j0f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.A0.u(ag6.M0(z ? 2131744202 : 2131744052, null));
        this.A0.w();
    }

    public final void a1() {
        if (this.A1) {
            return;
        }
        byte b = 1;
        if (this.y1) {
            if (this.C3 != null && this.D3 != null) {
                u86.i1(new pv0(this, (byte) 9), this.C3, this.D3, this.v1, true);
                return;
            }
            ujb ujbVar = this.D0;
            if (ujbVar != null) {
                ujbVar.k1 = true;
                ujbVar.U();
            }
            kh7.s1(this.w2).G0().a(this.v1, new jb8(this, b));
            return;
        }
        pb8 pb8Var = this.V1;
        int i = -this.l1;
        this.l1 = i;
        pl.C3(i, pb8Var, null);
        wx0.E.a();
        String r = this.v1 >= 0 ? bjc.r(kh7.s1(this.w2).X1(Long.valueOf(this.v1))) : "";
        boolean N3 = kh7.s1(this.w2).N3();
        w73 w73Var = this.v0;
        dc8 dc8Var = this.W0;
        (N3 ? new c41(dc8Var, w73Var).Q(R.raw.star_premium_2, 36, pl.U2(ag6.a0(null, null, 2131743354, r))) : new c41(dc8Var, w73Var).K(R.raw.star_premium_2, pl.U2(ag6.a0(null, null, 2131743354, r)), ag6.M0(2131743355, null), new db8(this, (byte) 11))).j();
    }

    public final boolean b1(boolean z) {
        if (this.D0.R0) {
            z = !z;
        }
        int i = this.D1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.D1++;
                e1(false);
                return true;
            }
        } else if (i > 0) {
            this.D1 = i - 1;
            e1(false);
            return true;
        }
        return false;
    }

    public final void c0(boolean z) {
        wc8 currentPeerView;
        r rVar = this.D2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.v1;
        TL_stories.StoryItem storyItem = this.I1.a;
        ujb ujbVar = this.D0;
        ujbVar.getClass();
        if (j != 0 && storyItem != null) {
            ujb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.c3 = true;
        kjb kjbVar = ujbVar.o0;
        if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
            currentPeerView.k0();
        }
        if (z) {
            u31 J = new c41(this.W0, this.v0).J(R.raw.forward, ag6.M0(2131748226, null), ag6.M0(2131743145, null), 5000, false, new db8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        kh7.s1(this.w2).r0(this.v1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.w2;
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        pl.f3(new tt0(this, kh7.s1(this.w2), j, !z, str, chat), 200L);
    }

    public final void d0() {
        qdb qdbVar = this.y0;
        qdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dl(qdbVar, (byte) 1)).setDuration(150L).start();
        int M = pl.M(8.0f);
        qdb qdbVar2 = new qdb(getContext(), this.r1);
        this.y0 = qdbVar2;
        qdbVar2.setPadding(M, M, M, M);
        this.y0.setAlpha(0.0f);
        this.y0.setScaleX(0.8f);
        this.y0.setScaleY(0.8f);
        this.y0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.x0.addView(this.y0, j0f.e(40, 40, 3));
        this.k3 = false;
    }

    public final void d1() {
        if (kh7.s1(this.w2).l5()) {
            File f = this.I1.f();
            if (f == null || !f.exists()) {
                X0();
                return;
            }
            vb8 vb8Var = this.T2;
            if (vb8Var != null) {
                vb8Var.dismiss();
            }
            pl.f3(new db8(this, (byte) 8), 120L);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie6 ie6Var;
        int i3 = rt7.A5;
        ujb ujbVar = this.D0;
        boolean z = false;
        if (i == i3 || (i == rt7.C5 && ujbVar.O0 == objArr[0])) {
            sc8 sc8Var = this.K1;
            if (sc8Var == null || !((ljb) sc8Var).d.H0) {
                if (this.E1) {
                    j1();
                    if (this.u1 == 0) {
                        if (this.y2) {
                            return;
                        }
                        this.y2 = true;
                        ((ljb) this.K1).j();
                        return;
                    }
                    int i4 = this.D1;
                    ArrayList arrayList = this.p1;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.q1;
                    if (i4 >= arrayList2.size() + size) {
                        this.D1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    e1(false);
                    if (this.w1 || this.x1) {
                        k1(true);
                    }
                }
                TL_stories.PeerStories peerStories = ujbVar.Q0;
                if (peerStories != null) {
                    this.M1.U(peerStories, true);
                } else {
                    long j = this.v1;
                    if (j != 0) {
                        mdb mdbVar = this.M1;
                        TL_stories.PeerStories x = mdbVar.x(j);
                        if (x == null) {
                            x = mdbVar.y(j);
                            z = true;
                        }
                        mdbVar.U(x, z);
                    }
                }
                b8 b8Var = this.m1;
                if (b8Var != null) {
                    b8Var.animate().alpha((this.M1.L(this.v1) && this.I1.e && !tla.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.p3) {
            e1(false);
            return;
        }
        if (i == rt7.n4) {
            this.E0.b0.invalidate();
            return;
        }
        if (i == rt7.I5) {
            j0(true);
            return;
        }
        if (i == rt7.e3) {
            ky n = kh7.s1(this.w2).O1().n();
            if (n == null || !n.a(this.w2, 1) || this.K1 == null) {
                return;
            }
            pv0 pv0Var = new pv0(this, (byte) 9);
            Context X = pl.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((ljb) this.K1).h(new u86(n.b(), this.w2, null, X, pv0Var));
            return;
        }
        if (i == rt7.l3) {
            TL_account.RequirementToContact P2 = kh7.s1(this.w2).P2(this.v1);
            boolean z2 = this.v1 >= 0 && !nic.h(this.w2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.z1 == z2 && this.B1 == uh3.j(P2)) {
                return;
            }
            this.z1 = z2;
            this.B1 = uh3.j(P2);
            e1(false);
            j0(true);
            return;
        }
        if (i == rt7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.v1 == (-((TLRPC.ChatFull) obj).id)) {
                e1(false);
                return;
            }
            return;
        }
        if (i != rt7.H2) {
            if (i == rt7.E && ((Boolean) objArr[2]).booleanValue()) {
                H0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (ujbVar == null || (ie6Var = ujbVar.B0) == null || ie6Var.j() != longValue) {
            return;
        }
        e1(false);
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.Q(true);
            this.V1.F2(true);
            j0(true);
        }
        kb8 kb8Var = this.F0;
        if (kb8Var != null) {
            ie6 ie6Var2 = kb8Var.Q;
            if (kb8Var.I != (ie6Var2 != null ? ie6Var2.m() : 0L)) {
                kb8Var.e.O(true);
            }
        }
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tx1 tx1Var;
        Canvas canvas2;
        un unVar;
        un unVar2;
        l1();
        if (this.x1 && (unVar2 = this.K0) != null) {
            unVar2.setBounds(0, 0, getMeasuredWidth(), pl.M(40.0f));
        }
        if (this.x1 && (unVar = this.L0) != null) {
            unVar.setBounds(0, 0, getMeasuredWidth(), pl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.o3;
        LinearLayout linearLayout = this.I0;
        xb8 xb8Var = this.x0;
        if (z) {
            float measuredWidth = (xb8Var.getMeasuredWidth() / 2.0f) + xb8Var.getX() + linearLayout.getX();
            float measuredHeight = (xb8Var.getMeasuredHeight() / 2.0f) + xb8Var.getY() + linearLayout.getY();
            int M = pl.M(24.0f);
            float f = M / 2.0f;
            float T1 = pl.T1(this.q3, measuredWidth - f, j63.g.getInterpolation(this.p3));
            float T12 = pl.T1(this.r3, measuredHeight - f, this.p3);
            int W1 = pl.W1(this.p3, this.s3, M);
            if (this.j3) {
                em emVar = this.i3;
                if (emVar != null) {
                    float f2 = W1;
                    emVar.setBounds((int) T1, (int) T12, (int) (T1 + f2), (int) (T12 + f2));
                    this.i3.draw(canvas);
                }
            } else {
                float f3 = W1;
                ImageReceiver imageReceiver = this.h3;
                imageReceiver.i0(T1, T12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.k3) {
            float measuredWidth2 = (xb8Var.getMeasuredWidth() / 2.0f) + xb8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (xb8Var.getMeasuredHeight() / 2.0f) + xb8Var.getY() + linearLayout.getY();
            int M2 = pl.M(120.0f);
            if (this.j3) {
                gm gmVar = this.g3;
                if (gmVar != null) {
                    float f4 = M2 / 2.0f;
                    gmVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.g3.b(canvas);
                    if (this.g3.c()) {
                        this.g3.d(this);
                        this.g3 = null;
                        this.k3 = false;
                    }
                } else {
                    this.k3 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.f3;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.k3 = false;
                }
            }
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            tx1 tx1Var2 = pb8Var.n2;
            tx1 tx1Var3 = pb8Var.o2;
            if (pb8Var.getAlpha() == 0.0f || (tx1Var = pb8Var.f1) == null || tx1Var.getParent() == null || pb8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(pb8Var.f1.getX() + tx1Var2.getX() + tx1Var3.getX() + pb8Var.getX(), pb8Var.f1.getY() + tx1Var2.getY() + tx1Var3.getY() + pb8Var.getY());
            if (pb8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, pb8Var.getMeasuredWidth(), pb8Var.getMeasuredHeight(), (int) (pb8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            pb8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k35 k35Var;
        float M;
        if (view == this.X2) {
            canvas.save();
            canvas.clipRect(0.0f, this.X2.getY(), getMeasuredWidth(), this.X2.getY() + this.X2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        pb8 pb8Var = this.V1;
        Paint paint = this.h2;
        xb8 xb8Var = this.x0;
        uc8 uc8Var = this.r1;
        if (view == pb8Var) {
            float f = this.k2;
            vc8 vc8Var = this.I1;
            if (f > 0.0f && !vc8Var.f) {
                uc8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uc8Var.l);
            }
            RectF rectF = uc8Var.h;
            RectF rectF2 = uc8Var.i;
            RectF rectF3 = uc8Var.j;
            rectF.set(this.V1.getX(), this.V1.getY() + this.V1.getAnimatedTop() + pl.M(1.33f), this.V1.getX() + this.V1.getMeasuredWidth(), this.V1.getY() + this.V1.getMeasuredHeight());
            float M2 = pl.M(40.0f);
            if (vc8Var.f) {
                M = pl.M(46.0f);
                M2 = pl.M(46.0f);
                go7 go7Var = this.U1;
                if (go7Var != null && go7Var.getVisibility() == 0) {
                    M2 += pl.M(46.0f);
                }
            } else {
                if (this.M2) {
                    M2 += pl.M(46.0f);
                }
                if (this.N2 && this.x1) {
                    M2 += pl.M(46.0f);
                }
                if (xb8Var != null && xb8Var.getVisibility() == 0) {
                    M2 = (M2 - pl.M(40.0f)) + xb8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(pl.M(10.0f) + M, ((this.V1.getY() + this.V1.getMeasuredHeight()) - pl.M(5.0f)) - pl.M(38.0f), (getMeasuredWidth() - pl.M(10.0f)) - M2, (this.V1.getY() + this.V1.getMeasuredHeight()) - pl.M(5.0f));
            this.V1.setTranslationX((1.0f - this.k2) * M);
            this.V1.getEditField().setTranslationY(tg4.A(1.0f, this.k2, -pl.M(2.0f), this.V1.getMeasuredHeight() > pl.M(50.0f) ? ((1.0f - this.k2) * (this.V1.getMeasuredHeight() - pl.M(50.0f))) + 0.0f : 0.0f));
            float M3 = pl.M(50.0f) / 2.0f;
            pl.X1(this.k2, rectF2, uc8Var.h, rectF3);
            hm0 hm0Var = this.f2;
            if (hm0Var != null) {
                hm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                hm0Var.s(M3);
                hm0Var.setAlpha((int) ((1.0f - this.X3) * (1.0f - this.l2) * 255.0f * getHideInterfaceAlpha()));
                hm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.k2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (pb8Var != null && pb8Var.U0(view)) {
                float M4 = pl.M(30.0f);
                RectF rectF4 = uc8Var.k;
                RectF rectF5 = uc8Var.k;
                rectF4.set(0.0f, view.getY() + pl.M(1.0f), getWidth(), pl.M(20.0f) + getHeight());
                this.U3.rewind();
                this.U3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.U3);
                hm0 hm0Var2 = this.g2;
                if (hm0Var2 != null) {
                    hm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    hm0Var2.t(M4, M4, M4, M4);
                    hm0Var2.setAlpha(rt7.d4);
                    hm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.Z1 || this.V1 == null) {
                if (view == this.l3) {
                    view.setTranslationY((this.I0.getY() + (xb8Var.getY() + (-(r2.getMeasuredHeight() - this.l3.getPaddingBottom())))) - pl.M(18.0f));
                } else {
                    dc8 dc8Var = this.W0;
                    if (view == dc8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k35Var = this.A3) != null && !k35Var.r) {
                        RecordingCanvas i = k35Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(mo2.f(0.2f, -16777216, -1));
                        i.translate(dc8Var.getX(), dc8Var.getY());
                        view.draw(i);
                        k35Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.V1.getY() + this.V1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - pl.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(boolean z) {
        ValueAnimator valueAnimator = this.W3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X3, z ? 1.0f : 0.0f);
        this.W3 = ofFloat;
        ofFloat.addUpdateListener(new hb8(this, (byte) 2));
        this.W3.addListener(new mb8(this, z, (byte) 1));
        this.W3.setDuration(420L);
        this.W3.setInterpolator(j63.h);
        this.W3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, dbc.C0()))) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0c13  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0c5a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d8f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0dbe A[EDGE_INSN: B:316:0x0dbe->B:317:0x0dbe BREAK  A[LOOP:0: B:305:0x0d98->B:314:0x0dbb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0dce  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0ddd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0e8c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0ec0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0f95  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0faa  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0fd0  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0ff1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x1044  */
    /* JADX WARN: Removed duplicated region for block: B:415:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0f08  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0e95  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(boolean z) {
        TL_stories.StoryItem storyItem;
        ldb ldbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rjb rjbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ldb ldbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        lfb lfbVar;
        lfb lfbVar2;
        ujb ujbVar;
        boolean z7;
        pb8 pb8Var;
        ldb ldbVar3;
        u31 u31Var;
        TL_stories.StoryItem storyItem5;
        ldb ldbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        ie6 ie6Var;
        TLRPC.MessageMedia messageMedia2;
        ok5 ok5Var;
        ok5 ok5Var2;
        fdb fdbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        vc8 vc8Var;
        sc8 sc8Var;
        boolean z8;
        LinearLayout linearLayout;
        pb8 pb8Var2;
        byte b3;
        pb8 pb8Var3;
        w02 w02Var;
        to2 to2Var;
        go7 go7Var;
        vc8 vc8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        ldb ldbVar5;
        ldb ldbVar6;
        ok5 ok5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        vc8 vc8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        ie6 ie6Var2;
        boolean z12;
        ujb ujbVar2;
        ie6 ie6Var3;
        String str;
        ie6 ie6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        ldb ldbVar7;
        TLRPC.MessageMedia messageMedia3;
        fdb fdbVar2;
        if (this.p1.isEmpty() && this.q1.isEmpty()) {
            return;
        }
        this.P2 = true;
        vc8 vc8Var4 = this.I1;
        TL_stories.StoryItem storyItem12 = vc8Var4.a;
        ldb ldbVar8 = vc8Var4.b;
        String s = deb.s();
        this.T0 = false;
        this.W2 = false;
        int i7 = this.D1;
        boolean z13 = this.N1;
        boolean z14 = this.O1;
        boolean z15 = this.P1;
        ujb ujbVar3 = this.D0;
        if (ujbVar3 == null || (fdbVar2 = ujbVar3.O0) == null || fdbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(i7);
            int size = i7 - this.p1.size();
            ldbVar = (size < 0 || size >= this.q1.size()) ? null : (ldb) this.q1.get(size);
        } else {
            ldbVar = (i7 < 0 || i7 >= this.q1.size()) ? null : (ldb) this.q1.get(i7);
            int size2 = i7 - this.q1.size();
            storyItem = (size2 < 0 || size2 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.I1.c = null;
        if (ldbVar != null) {
            this.O1 = false;
            boolean z16 = ldbVar.J;
            this.P1 = z16;
            this.N1 = !z16;
            vl vlVar = this.Y0;
            vlVar.B0 = false;
            vlVar.t1 = (short) 150;
            Bitmap bitmap = ldbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (ldbVar.s || ldbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                ldbVar7 = ldbVar;
                this.Y0.Y(null, null, lr5.g(ldbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                ldbVar7 = ldbVar;
                this.Y0.Y(null, null, lr5.g(ldbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            vc8 vc8Var5 = this.I1;
            vc8Var5.b = ldbVar7;
            vc8Var5.j = null;
            vc8Var5.i = null;
            vc8Var5.a = null;
            vc8Var5.d = false;
            vc8Var5.e = vc8Var5.j();
            TL_stories.StoryItem storyItem14 = vc8Var5.a;
            vc8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.d1.d(null, dgb.a(ldbVar7.c), this.e1);
            this.O2 = false;
            this.N2 = false;
            this.M2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.N1 = false;
            this.O1 = false;
            this.P1 = false;
            if (storyItem13 == null) {
                ujb ujbVar4 = this.D0;
                if (ujbVar4 != null) {
                    ujbVar4.o(true);
                    return;
                }
                return;
            }
            ldb s2 = this.M1.s(this.v1, storyItem13);
            if (s2 != null) {
                this.O1 = true;
                vl vlVar2 = this.Y0;
                vlVar2.B0 = false;
                vlVar2.t1 = this.c1 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    ldbVar2 = s2;
                    vlVar2.Z(null, null, lr5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    ldbVar2 = s2;
                    vlVar2.Z(null, null, lr5.g(str2), s, null, 0L, null, null, 0);
                }
                vc8 vc8Var6 = this.I1;
                vc8Var6.b = ldbVar2;
                vc8Var6.j = null;
                vc8Var6.i = null;
                vc8Var6.a = null;
                vc8Var6.d = false;
                vc8Var6.e = vc8Var6.j();
                TL_stories.StoryItem storyItem15 = vc8Var6.a;
                vc8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.d1.d(null, dgb.a(ldbVar2.c), this.e1);
                this.I1.c = storyItem13;
                this.O2 = false;
                this.N2 = false;
                this.M2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && e97.K4(messageMedia4.getDocument());
                storyItem13.dialogId = this.v1;
                vl vlVar3 = this.Y0;
                vlVar3.B0 = z3;
                vlVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.W2 = true;
                    kh7.s1(this.w2).O1().o(storyItem13.id, this.v1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? kr5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (kr5.z().F(lr5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.Y0.Y(null, null, lr5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.Y0.Y(null, null, lr5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? kr5.i(photo.sizes) : null;
                            vl vlVar4 = this.Y0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                vlVar4.Z(lr5.g(str4), s, lr5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                vlVar4.Z(lr5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        ujb ujbVar5 = this.D0;
                        Drawable t = ((ujbVar5.O0 != null || ujbVar5.N0) && (rjbVar = ujbVar5.t0) != null && (imageReceiver = rjbVar.c) != null && rjbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.v1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = ze4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = kr5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.Y0.Y(null, null, lr5.b(mdb.B(this.w2, storyItem13)), s.concat("_pframe"), lr5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.Y0.f();
                            } else {
                                if (t == null) {
                                    t = kr5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = ze4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                ze4.v(800, photo2.sizes);
                                vl vlVar5 = this.Y0;
                                lr5 i10 = lr5.i(v2, photo2);
                                z6 = z5;
                                vlVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.v1;
                this.d1.c(z ? null : storyItem13, this.e1);
                this.I1.k(storyItem13);
                boolean z19 = (this.W2 || (storyItem3 = this.I1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.O2 = z19;
                this.M2 = z19;
                if (z19) {
                    z19 = this.I1.a() && this.I1.a.isPublic;
                    this.M2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.I1.a;
                    z19 = storyItem16.pinned || !deb.w(this.w2, storyItem16);
                    this.M2 = z19;
                }
                this.N2 = z19;
                if (z19 && this.x1) {
                    TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                    this.N2 = M0 != null && ne2.t0(M0);
                }
                if (this.O2) {
                    boolean z20 = this.x1;
                    int i11 = this.w2;
                    if (z20) {
                        TLRPC.Chat M02 = kh7.s1(i11).M0(Long.valueOf(-this.v1));
                        this.O2 = (M02 == null || ne2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = kh7.s1(i11).X1(Long.valueOf(this.v1));
                        this.O2 = (X1 == null || bjc.p(X1) == null || !this.I1.a.isPublic) ? false : true;
                    }
                }
                qv7.l0.b(new gv7(qv7.n(this.w2), this.v1, storyItem13.id, (byte) 1));
                storyItem4 = this.I1.a;
                if (storyItem4 != null && !z) {
                    this.D0.P0 = storyItem4.id;
                }
                this.D0.o0.A();
                this.S2 = true;
                if (!this.w1 || this.x1) {
                    k1(false);
                }
                vc8 vc8Var7 = this.I1;
                TL_stories.StoryItem storyItem17 = vc8Var7.a;
                ldb ldbVar9 = vc8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (ldbVar9 == null || (lfbVar = ldbVar9.c) == null) ? 0 : lfbVar.f) == (storyItem12 == null ? storyItem12.id : (ldbVar8 == null || (lfbVar2 = ldbVar8.c) == null) ? 0 : lfbVar2.f) && (ldbVar8 == null || storyItem17 == null || !TextUtils.equals(ldbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.O1 == z6 && this.N1 == z2 && this.P1 == z4)) ? false : true;
                ujbVar = this.D0;
                if (ujbVar != null && (ie6Var4 = ujbVar.B0) != null) {
                    i6 = this.J3;
                    groupCall = ie6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((ldbVar8 != null || (str = ldbVar8.e) == null || !str.equals(this.I1.c())) && (storyItem12 == null || (storyItem5 = this.I1.a) == null || storyItem12.id != storyItem5.id)) {
                            pb8Var = this.V1;
                            if (pb8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(pb8Var.getEditField().getText())) {
                                    ujb ujbVar6 = this.D0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.V1.getEditField().getText();
                                    ujbVar6.getClass();
                                    ujb.N(j2, storyItem12, text);
                                }
                                bw3 editField = this.V1.getEditField();
                                ujb ujbVar7 = this.D0;
                                long j3 = this.v1;
                                TL_stories.StoryItem storyItem18 = this.I1.a;
                                ujbVar7.getClass();
                                editField.setText(ujb.y(j3, storyItem18));
                                boolean z23 = this.I1.f;
                                pb8 pb8Var4 = this.V1;
                                if (z23) {
                                    pb8Var4.F1(false, false, false);
                                } else {
                                    pb8Var4.F1(true, true, false);
                                }
                            }
                            if (this.I1.f) {
                                H0();
                            }
                            this.e1.c();
                            this.Q0 = 0L;
                            this.S0 = false;
                            ldbVar3 = this.I1.b;
                            if (ldbVar3 != null) {
                                z89 z89Var = this.i1.d;
                                if (z89Var != null) {
                                    z89Var.e(false, ldbVar3.h);
                                }
                                this.i1.a.invalidate();
                            } else if (!z22) {
                                this.i1.h = 0.0f;
                            }
                            dc8 dc8Var = this.W0;
                            u31Var = u31.x;
                            if (u31Var != null && u31Var.h == dc8Var) {
                                u31Var.b();
                            }
                            this.E0.J();
                            i0();
                            z7 = true;
                        }
                        if (!z7 || (ldbVar8 != null && this.I1.b == null)) {
                            this.i1.setOnSubtitleClick(null);
                            this.J3 = 0;
                            T0(this.v1, false, this.I1.f);
                            ldbVar4 = this.I1.b;
                            if (ldbVar4 != null) {
                                charSequence2 = ldbVar4.J ? ag6.L0(2131750801) : deb.u(this.i1.c[0], this.O1);
                            } else {
                                boolean C0 = C0();
                                vc8 vc8Var8 = this.I1;
                                if (C0) {
                                    TL_stories.StoryItem storyItem19 = vc8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = ag6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = ag6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        ujb ujbVar8 = this.D0;
                                        if (ujbVar8 != null && (fdbVar = ujbVar8.O0) != null && (storyItem7 = this.I1.a) != null && fdbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new no2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.i1.b(charSequence, z22);
                                    }
                                    ok5Var = this.z0;
                                    if (ok5Var != null) {
                                        ok5Var.f(false);
                                    }
                                    ok5Var2 = this.A0;
                                    if (ok5Var2 != null) {
                                        ok5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = vc8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.L0(2131748568));
                                        spannableStringBuilder.setSpan(new qd6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        ujb ujbVar9 = this.D0;
                                        if (ujbVar9 == null || (ie6Var = ujbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = ie6Var.s;
                                            i2 = 1;
                                            this.J3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) ag6.I(Math.max(i2, this.J3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = ag6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (vc8Var8.g() != null) {
                                            leb g = this.I1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new no2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                ed0 ed0Var = new ed0(15.0f, this.w2, this.i1.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(ed0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.w2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = kh7.s1(i12).X1(g.b);
                                                    ed0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) bjc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = kh7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    ed0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.I1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.i1.setOnSubtitleClick(new cy5(this, g, (byte) 19));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            qr3 qr3Var = new qr3();
                                            qr3Var.b = pl.M(1.5f);
                                            qr3Var.c = 5.0f;
                                            spannableString4.setSpan(qr3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) ag6.P(this.I1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.y1 || (storyItem6 = this.I1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = ag6.X(this.I1.a.date);
                                                String str6 = X;
                                                if (this.I1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    qr3 qr3Var2 = new qr3();
                                                    qr3Var2.b = pl.M(1.5f);
                                                    qr3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(qr3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) ag6.L0(2131751167));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                ed0 ed0Var2 = new ed0(15.0f, this.w2, this.i1.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(ed0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = uh3.n(this.I1.a.from_id);
                                                int i13 = this.w2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = kh7.s1(i13).X1(Long.valueOf(n));
                                                    ed0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) bjc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = kh7.s1(i13).M0(Long.valueOf(-n));
                                                    ed0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.i1.setOnSubtitleClick(new lz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                qr3 qr3Var3 = new qr3();
                                                qr3Var3.b = pl.M(1.5f);
                                                qr3Var3.c = 5.0f;
                                                spannableString6.setSpan(qr3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) ag6.P(this.I1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ok5Var = this.z0;
                                    if (ok5Var != null) {
                                    }
                                    ok5Var2 = this.A0;
                                    if (ok5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ok5Var = this.z0;
                            if (ok5Var != null) {
                            }
                            ok5Var2 = this.A0;
                            if (ok5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        vc8 vc8Var9 = this.I1;
                        storyItem8 = vc8Var9.a;
                        if (storyItem12 == storyItem8 && ldbVar8 == vc8Var9.b) {
                        }
                        this.I1.l();
                        vc8Var = this.I1;
                        if ((!vc8Var.g || storyItem12 != vc8Var.a) && (sc8Var = this.K1) != null) {
                            ujb ujbVar10 = ((ljb) sc8Var).d;
                            ujbVar10.Z0 = false;
                            ujbVar10.U();
                        }
                        vc8 vc8Var10 = this.I1;
                        z8 = (vc8Var10.f || (ujbVar2 = this.D0) == null || (ie6Var3 = ujbVar2.B0) == null || !vc8Var10.i(ie6Var3.j()) || !this.D0.B0.e()) ? false : true;
                        if (z8 != this.A1) {
                            this.A1 = z8;
                            if (z8) {
                                r0();
                            }
                            if (this.a2 != null && (this.z1 || this.A1)) {
                                g1();
                            }
                            pb8 pb8Var5 = this.V1;
                            if (pb8Var5 != null) {
                                pb8Var5.setEnabled((!this.z1 || this.I1.f) && !this.A1);
                                z12 = true;
                                this.V1.F2(true);
                            } else {
                                z12 = true;
                            }
                            j0(z12);
                        }
                        linearLayout = this.a2;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.z1 || this.I1.f) && !this.A1) ? 8 : 0);
                        }
                        if (this.W2) {
                            v0();
                            s0();
                            this.U2.setVisibility(0);
                            this.V2.setVisibility(0);
                            this.O2 = false;
                            this.N2 = false;
                            this.M2 = false;
                            pb8 pb8Var6 = this.V1;
                            if (pb8Var6 != null) {
                                pb8Var6.setVisibility(8);
                            }
                            xb8 xb8Var = this.Q1;
                            if (xb8Var != null) {
                                xb8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.I0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.v1 < j ? kh7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null;
                            if (this.I1.f) {
                                if (this.V1 == null) {
                                    n0();
                                }
                                m0();
                                q0();
                                p0();
                                b3 = 0;
                                this.V1.setVisibility(0);
                            } else {
                                if ((bjc.C(this.v1) || C0()) && (pb8Var2 = this.V1) != null) {
                                    pb8Var2.setVisibility(8);
                                } else if (!this.w1 && ((!this.x1 || (this.y1 && (ne2.q(M05) || ne2.s0(M05)))) && (pb8Var3 = this.V1) != null)) {
                                    b3 = 0;
                                    pb8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            pb8 pb8Var7 = this.V1;
                            if (pb8Var7 != null) {
                                pb8Var7.setOnSendButtonLongClick(this.I1.f ? new gb8(this, b3) : null);
                                pb8 pb8Var8 = this.V1;
                                boolean z24 = this.I1.f;
                                x0(true);
                                pb8Var8.T1(z24);
                                this.V1.a2(this.I1.f && !x0(true) && (this.p2 || this.V1.X0), true);
                            }
                            if (this.z1 && this.a2 == null) {
                                r0();
                            }
                            if (this.a2 != null) {
                                if (this.z1 || this.A1) {
                                    g1();
                                }
                                this.a2.setVisibility(((!this.z1 || this.I1.f) && !this.A1) ? 8 : 0);
                            }
                            pb8 pb8Var9 = this.V1;
                            if (pb8Var9 != null) {
                                pb8Var9.setEnabled((!this.z1 || this.I1.f) && !this.A1);
                            }
                            xb8 xb8Var2 = this.Q1;
                            if (xb8Var2 != null) {
                                xb8Var2.setVisibility((!this.w1 || this.I1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.U2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (bjc.C(this.v1)) {
                                s0();
                                this.V2.setVisibility(0);
                            } else {
                                xb xbVar = this.V2;
                                if (xbVar != null) {
                                    xbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.I0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(C0() ? 8 : 0);
                            }
                        }
                        w02Var = this.W1;
                        if (w02Var != null) {
                            pb8 pb8Var10 = this.V1;
                            w02Var.setVisibility((pb8Var10 == null || pb8Var10.getVisibility() != 0 || this.I1.f) ? 8 : 0);
                        }
                        to2Var = this.R1;
                        if (to2Var != null) {
                            to2Var.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.R1.a(this.F0.g0, false);
                            this.R1.setCount(this.F0.getUnreadMessagesCount());
                        }
                        go7Var = this.U1;
                        if (go7Var != null) {
                            if (!this.W2) {
                                vc8 vc8Var11 = this.I1;
                                if (vc8Var11.f && (ie6Var2 = ie6.N) != null && vc8Var11.i(ie6Var2.j())) {
                                    i5 = 0;
                                    go7Var.setVisibility(i5);
                                    go7 go7Var2 = this.U1;
                                    ie6 ie6Var5 = ie6.N;
                                    go7Var2.b(ie6Var5 == null && ie6Var5.r(), true);
                                    go7 go7Var3 = this.U1;
                                    ie6 ie6Var6 = ie6.N;
                                    go7Var3.a(ie6Var6 != null || ie6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            go7Var.setVisibility(i5);
                            go7 go7Var22 = this.U1;
                            ie6 ie6Var52 = ie6.N;
                            go7Var22.b(ie6Var52 == null && ie6Var52.r(), true);
                            go7 go7Var32 = this.U1;
                            ie6 ie6Var62 = ie6.N;
                            go7Var32.a(ie6Var62 != null || ie6Var62.G, true);
                        }
                        if (this.T1 != null) {
                            this.S1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.T1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
                            go7 go7Var4 = this.U1;
                            int M = pl.M((go7Var4 == null || go7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.T1.setLayoutParams(layoutParams);
                            }
                        }
                        vc8Var2 = this.I1;
                        if (!vc8Var2.f || ((vc8Var2.h == null && vc8Var2.g() == null && this.I1.e() == null) || this.W2)) {
                            if (this.E1) {
                                ujb ujbVar11 = ((ljb) this.K1).d;
                                ujbVar11.L0 = false;
                                ujbVar11.U();
                                sc8 sc8Var2 = this.K1;
                                this.d3 = false;
                                ((ljb) sc8Var2).e();
                            }
                            this.E0.setVisibility(8);
                        } else {
                            peb pebVar = this.E0.b0;
                            vc8 vc8Var12 = this.I1;
                            CharSequence charSequence3 = vc8Var12.h;
                            leb g2 = vc8Var12.g();
                            leb e = this.I1.e();
                            if (this.D0.Z0) {
                                vc8 vc8Var13 = this.I1;
                                if (!vc8Var13.g && (storyItem11 = vc8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    pebVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                                    this.E0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            pebVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                            this.E0.setVisibility(0);
                        }
                        storyItem9 = this.I1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.F0.q(this.v1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.F0.p(false, false);
                                    this.E3 = j;
                                    pb8 pb8Var11 = this.V1;
                                    if (pb8Var11 != null) {
                                        pb8Var11.Q(true);
                                        this.V1.H2();
                                        j0(true);
                                    }
                                }
                                this.F0.setVisibility(0);
                                this.W0.invalidate();
                                if (this.K1 != null && E0()) {
                                    ((ljb) this.K1).a(this.D1, this.v1);
                                }
                                z9 = this.x1;
                                ImageView imageView3 = this.H0;
                                boolean z25 = this.M2;
                                if (z9) {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    xb8 xb8Var3 = this.J0;
                                    if (xb8Var3 != null) {
                                        xb8Var3.setVisibility(8);
                                    }
                                    this.x0.setVisibility((this.w1 || this.I1.f) ? 8 : 0);
                                    this.x0.getLayoutParams().width = pl.M(40.0f);
                                } else {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    xb8 xb8Var4 = this.J0;
                                    if (xb8Var4 != null) {
                                        xb8Var4.setVisibility((!this.N2 || this.I1.f) ? 8 : 0);
                                    }
                                    this.x0.setVisibility((this.P1 || this.I1.f) ? 8 : 0);
                                }
                                this.x0.requestLayout();
                                this.D0.e1.append(this.v1, i);
                                if (this.E1) {
                                    N0(0L);
                                    f1();
                                    this.Y0.b();
                                }
                                this.F0.setLivePlayer(this.D0.B0);
                                this.F1 = 0;
                                if (this.D0.O0 != null && (storyItem10 = this.I1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.D0.O0.i.size()) {
                                            e97 e97Var = (e97) this.D0.O0.i.get(i4);
                                            if (e97Var != null && e97Var.f1() == i14) {
                                                this.F1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.D1;
                                this.G1 = i15;
                                int i16 = this.u1;
                                this.H1 = i16;
                                if (this.D0.R0) {
                                    this.G1 = (i16 - 1) - i15;
                                }
                                z10 = this.I1.e;
                                b6 b6Var = this.s0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.Y2 = this.I1.h() ? 1.0f : 0.5f;
                                    boolean h = this.I1.h();
                                    x89 x89Var = this.t0;
                                    if (h) {
                                        x89Var.setVisibility(0);
                                        this.u0.setVisibility(8);
                                        b6 b6Var2 = this.s0;
                                        this.D0.getClass();
                                        b6Var2.setContentDescription(ag6.L0(!ujb.D1 ? 2131748057 : 2131743445));
                                    } else {
                                        x89Var.setVisibility(8);
                                        this.u0.setVisibility(0);
                                        this.s0.setContentDescription(ag6.L0(2131747829));
                                    }
                                    this.s0.setAlpha((1.0f - this.X3) * this.Y2);
                                }
                                vc8 vc8Var14 = this.I1;
                                ldbVar5 = vc8Var14.b;
                                if (ldbVar5 == null) {
                                    this.w0.a(this.w1, ldbVar5, z21 && this.V3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = vc8Var14.a;
                                    ghb ghbVar = this.w0;
                                    boolean z26 = this.w1;
                                    if (storyItem21 != null) {
                                        ghbVar.b(z26, storyItem21, z21 && this.V3);
                                    } else {
                                        ghbVar.b(z26, null, z21 && this.V3);
                                    }
                                }
                                this.V3 = false;
                                this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -pl.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.k3 = false;
                                    TL_stories.StoryItem storyItem22 = this.I1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.y0.setReaction(null);
                                    } else {
                                        this.y0.setReaction(nb9.d(reaction));
                                    }
                                }
                                ldbVar6 = this.I1.b;
                                if (ldbVar6 == null && ldbVar6.J) {
                                    o0();
                                    this.d2.set(this.I1.b.c.x);
                                    this.d2.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.e2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.e2 = null;
                                    }
                                    mfb mfbVar = this.d2;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = mfbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.h);
                                        this.e2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        mfbVar.setAlpha(1.0f);
                                    }
                                } else if (this.d2 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.e2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.e2 = null;
                                    }
                                    if (z21 && this.d2.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.d2.animate().alpha(0.0f).setDuration(180L).setInterpolator(j63.h).withEndAction(new db8(this, b2));
                                        this.e2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.d2.setAlpha(0.0f);
                                        this.d2.setVisibility(8);
                                    }
                                }
                                uc8 uc8Var = this.r1;
                                this.D0.getClass();
                                uc8Var.a(ujb.D1, false);
                                if (this.E1 && this.I1.a != null) {
                                    ef4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                                }
                                if (this.w1) {
                                    raa.d(this.w2, this.v1, this.I1.a);
                                }
                                dg0 dg0Var = this.i1.b;
                                fdb fdbVar3 = this.D0.O0;
                                dg0Var.setPadding(0, 0, (fdbVar3 != null || fdbVar3.g() == this.H1) ? 0 : pl.M(56.0f), 0);
                                kh7.s1(this.w2).l4.l(this.I1.a);
                                if (!z && !this.w1 && this.t3 == null && !tla.R && tla.S) {
                                    db8 db8Var = new db8(this, (byte) 3);
                                    this.t3 = db8Var;
                                    pl.f3(db8Var, 500L);
                                }
                                ok5Var3 = this.A0;
                                if ((ok5Var3 != null || !ok5Var3.W) && this.I1.h()) {
                                    this.D0.getClass();
                                    if (ujb.D1) {
                                        i3 = 0;
                                        if (kh7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            pl.r(this.K3);
                                            pl.f3(this.K3, 250L);
                                        }
                                        imageView = this.q0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!C0() || D0() || ((vc8Var3 = this.I1) != null && vc8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.r0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.I1.f || this.w0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.q0;
                                if (imageView != null) {
                                }
                                imageView2 = this.r0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.F0.q(this.v1, null);
                        this.F0.setVisibility(8);
                        this.W0.invalidate();
                        if (this.K1 != null) {
                            ((ljb) this.K1).a(this.D1, this.v1);
                        }
                        z9 = this.x1;
                        ImageView imageView32 = this.H0;
                        boolean z252 = this.M2;
                        if (z9) {
                        }
                        this.x0.requestLayout();
                        this.D0.e1.append(this.v1, i);
                        if (this.E1) {
                        }
                        this.F0.setLivePlayer(this.D0.B0);
                        this.F1 = 0;
                        if (this.D0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.D0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.D1;
                        this.G1 = i152;
                        int i162 = this.u1;
                        this.H1 = i162;
                        if (this.D0.R0) {
                        }
                        z10 = this.I1.e;
                        b6 b6Var3 = this.s0;
                        if (z10) {
                        }
                        vc8 vc8Var142 = this.I1;
                        ldbVar5 = vc8Var142.b;
                        if (ldbVar5 == null) {
                        }
                        this.V3 = false;
                        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -pl.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        ldbVar6 = this.I1.b;
                        if (ldbVar6 == null) {
                        }
                        if (this.d2 != null) {
                        }
                        uc8 uc8Var2 = this.r1;
                        this.D0.getClass();
                        uc8Var2.a(ujb.D1, false);
                        if (this.E1) {
                            ef4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                        }
                        if (this.w1) {
                        }
                        dg0 dg0Var2 = this.i1.b;
                        fdb fdbVar32 = this.D0.O0;
                        dg0Var2.setPadding(0, 0, (fdbVar32 != null || fdbVar32.g() == this.H1) ? 0 : pl.M(56.0f), 0);
                        kh7.s1(this.w2).l4.l(this.I1.a);
                        if (!z) {
                            db8 db8Var2 = new db8(this, (byte) 3);
                            this.t3 = db8Var2;
                            pl.f3(db8Var2, 500L);
                        }
                        ok5Var3 = this.A0;
                        if (ok5Var3 != null) {
                        }
                        this.D0.getClass();
                        if (ujb.D1) {
                        }
                        i3 = 0;
                        imageView = this.q0;
                        if (imageView != null) {
                        }
                        imageView2 = this.r0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (ldbVar8 != null) {
                }
                pb8Var = this.V1;
                if (pb8Var != null) {
                }
                if (this.I1.f) {
                }
                this.e1.c();
                this.Q0 = 0L;
                this.S0 = false;
                ldbVar3 = this.I1.b;
                if (ldbVar3 != null) {
                }
                dc8 dc8Var2 = this.W0;
                u31Var = u31.x;
                if (u31Var != null) {
                    u31Var.b();
                }
                this.E0.J();
                i0();
                z7 = true;
                if (z7) {
                }
                this.i1.setOnSubtitleClick(null);
                this.J3 = 0;
                T0(this.v1, false, this.I1.f);
                ldbVar4 = this.I1.b;
                if (ldbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ok5Var = this.z0;
                if (ok5Var != null) {
                }
                ok5Var2 = this.A0;
                if (ok5Var2 != null) {
                }
                vc8 vc8Var92 = this.I1;
                storyItem8 = vc8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.I1.l();
                vc8Var = this.I1;
                if (!vc8Var.g) {
                }
                ujb ujbVar102 = ((ljb) sc8Var).d;
                ujbVar102.Z0 = false;
                ujbVar102.U();
                vc8 vc8Var102 = this.I1;
                if (vc8Var102.f) {
                }
                if (z8 != this.A1) {
                }
                linearLayout = this.a2;
                if (linearLayout != null) {
                }
                if (this.W2) {
                }
                w02Var = this.W1;
                if (w02Var != null) {
                }
                to2Var = this.R1;
                if (to2Var != null) {
                }
                go7Var = this.U1;
                if (go7Var != null) {
                }
                if (this.T1 != null) {
                }
                vc8Var2 = this.I1;
                if (vc8Var2.f) {
                }
                if (this.E1) {
                }
                this.E0.setVisibility(8);
                storyItem9 = this.I1.a;
                if (storyItem9 != null) {
                }
                this.F0.q(this.v1, null);
                this.F0.setVisibility(8);
                this.W0.invalidate();
                if (this.K1 != null) {
                }
                z9 = this.x1;
                ImageView imageView322 = this.H0;
                boolean z2522 = this.M2;
                if (z9) {
                }
                this.x0.requestLayout();
                this.D0.e1.append(this.v1, i);
                if (this.E1) {
                }
                this.F0.setLivePlayer(this.D0.B0);
                this.F1 = 0;
                if (this.D0.O0 != null) {
                }
                int i1522 = this.D1;
                this.G1 = i1522;
                int i1622 = this.u1;
                this.H1 = i1622;
                if (this.D0.R0) {
                }
                z10 = this.I1.e;
                b6 b6Var32 = this.s0;
                if (z10) {
                }
                vc8 vc8Var1422 = this.I1;
                ldbVar5 = vc8Var1422.b;
                if (ldbVar5 == null) {
                }
                this.V3 = false;
                this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -pl.M(44.0f) : 0.0f);
                if (z7) {
                }
                ldbVar6 = this.I1.b;
                if (ldbVar6 == null) {
                }
                if (this.d2 != null) {
                }
                uc8 uc8Var22 = this.r1;
                this.D0.getClass();
                uc8Var22.a(ujb.D1, false);
                if (this.E1) {
                }
                if (this.w1) {
                }
                dg0 dg0Var22 = this.i1.b;
                fdb fdbVar322 = this.D0.O0;
                dg0Var22.setPadding(0, 0, (fdbVar322 != null || fdbVar322.g() == this.H1) ? 0 : pl.M(56.0f), 0);
                kh7.s1(this.w2).l4.l(this.I1.a);
                if (!z) {
                }
                ok5Var3 = this.A0;
                if (ok5Var3 != null) {
                }
                this.D0.getClass();
                if (ujb.D1) {
                }
                i3 = 0;
                imageView = this.q0;
                if (imageView != null) {
                }
                imageView2 = this.r0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.I1.a;
        if (storyItem4 != null) {
            this.D0.P0 = storyItem4.id;
        }
        this.D0.o0.A();
        this.S2 = true;
        if (!this.w1) {
        }
        k1(false);
        vc8 vc8Var72 = this.I1;
        TL_stories.StoryItem storyItem172 = vc8Var72.a;
        ldb ldbVar92 = vc8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (ldbVar92 == null || (lfbVar = ldbVar92.c) == null) ? 0 : lfbVar.f) == (storyItem12 == null ? storyItem12.id : (ldbVar8 == null || (lfbVar2 = ldbVar8.c) == null) ? 0 : lfbVar2.f)) {
        }
        if (z21) {
        }
        ujbVar = this.D0;
        if (ujbVar != null) {
            i6 = this.J3;
            groupCall = ie6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (ldbVar8 != null) {
        }
        pb8Var = this.V1;
        if (pb8Var != null) {
        }
        if (this.I1.f) {
        }
        this.e1.c();
        this.Q0 = 0L;
        this.S0 = false;
        ldbVar3 = this.I1.b;
        if (ldbVar3 != null) {
        }
        dc8 dc8Var22 = this.W0;
        u31Var = u31.x;
        if (u31Var != null) {
        }
        this.E0.J();
        i0();
        z7 = true;
        if (z7) {
        }
        this.i1.setOnSubtitleClick(null);
        this.J3 = 0;
        T0(this.v1, false, this.I1.f);
        ldbVar4 = this.I1.b;
        if (ldbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ok5Var = this.z0;
        if (ok5Var != null) {
        }
        ok5Var2 = this.A0;
        if (ok5Var2 != null) {
        }
        vc8 vc8Var922 = this.I1;
        storyItem8 = vc8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.I1.l();
        vc8Var = this.I1;
        if (!vc8Var.g) {
        }
        ujb ujbVar1022 = ((ljb) sc8Var).d;
        ujbVar1022.Z0 = false;
        ujbVar1022.U();
        vc8 vc8Var1022 = this.I1;
        if (vc8Var1022.f) {
        }
        if (z8 != this.A1) {
        }
        linearLayout = this.a2;
        if (linearLayout != null) {
        }
        if (this.W2) {
        }
        w02Var = this.W1;
        if (w02Var != null) {
        }
        to2Var = this.R1;
        if (to2Var != null) {
        }
        go7Var = this.U1;
        if (go7Var != null) {
        }
        if (this.T1 != null) {
        }
        vc8Var2 = this.I1;
        if (vc8Var2.f) {
        }
        if (this.E1) {
        }
        this.E0.setVisibility(8);
        storyItem9 = this.I1.a;
        if (storyItem9 != null) {
        }
        this.F0.q(this.v1, null);
        this.F0.setVisibility(8);
        this.W0.invalidate();
        if (this.K1 != null) {
        }
        z9 = this.x1;
        ImageView imageView3222 = this.H0;
        boolean z25222 = this.M2;
        if (z9) {
        }
        this.x0.requestLayout();
        this.D0.e1.append(this.v1, i);
        if (this.E1) {
        }
        this.F0.setLivePlayer(this.D0.B0);
        this.F1 = 0;
        if (this.D0.O0 != null) {
        }
        int i15222 = this.D1;
        this.G1 = i15222;
        int i16222 = this.u1;
        this.H1 = i16222;
        if (this.D0.R0) {
        }
        z10 = this.I1.e;
        b6 b6Var322 = this.s0;
        if (z10) {
        }
        vc8 vc8Var14222 = this.I1;
        ldbVar5 = vc8Var14222.b;
        if (ldbVar5 == null) {
        }
        this.V3 = false;
        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -pl.M(44.0f) : 0.0f);
        if (z7) {
        }
        ldbVar6 = this.I1.b;
        if (ldbVar6 == null) {
        }
        if (this.d2 != null) {
        }
        uc8 uc8Var222 = this.r1;
        this.D0.getClass();
        uc8Var222.a(ujb.D1, false);
        if (this.E1) {
        }
        if (this.w1) {
        }
        dg0 dg0Var222 = this.i1.b;
        fdb fdbVar3222 = this.D0.O0;
        dg0Var222.setPadding(0, 0, (fdbVar3222 != null || fdbVar3222.g() == this.H1) ? 0 : pl.M(56.0f), 0);
        kh7.s1(this.w2).l4.l(this.I1.a);
        if (!z) {
        }
        ok5Var3 = this.A0;
        if (ok5Var3 != null) {
        }
        this.D0.getClass();
        if (ujb.D1) {
        }
        i3 = 0;
        imageView = this.q0;
        if (imageView != null) {
        }
        imageView2 = this.r0;
        if (imageView2 != null) {
        }
    }

    public final void f0(Runnable runnable) {
        if (kh7.s1(this.w2).x2()) {
            i5.b(this.w2);
            return;
        }
        int i = tla.a0;
        if (i <= 0 || !this.e3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        tla.a0 = i2;
        tla.Q(i2);
        qd qdVar = new qd(0, this.v0, getContext());
        qdVar.setTitle(ag6.M0(2131744483, null));
        qdVar.m(ag6.M0(2131744484, null));
        String M0 = ag6.M0(2131746419, null);
        be beVar = new be(runnable, (byte) 15);
        qdVar.m0 = M0;
        qdVar.n0 = beVar;
        String M02 = ag6.M0(2131752562, null);
        ab8 ab8Var = new ab8((byte) 2);
        qdVar.o0 = M02;
        qdVar.p0 = ab8Var;
        qdVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1() {
        ArrayList arrayList;
        int i;
        ImageReceiver imageReceiver;
        boolean isEmpty;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i2;
        String str;
        TL_stories.StoryItem storyItem;
        ArrayList<TLRPC.PhotoSize> arrayList6;
        int i3;
        String str2;
        TL_stories.StoryItem storyItem2;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        String sb;
        int max = (int) (Math.max(pl.d1().x, pl.d1().y) / pl.p);
        String n = tg4.n(max, max, "_");
        ArrayList arrayList11 = this.L3;
        arrayList11.clear();
        ArrayList arrayList12 = this.M3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b1;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((ha9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.D1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.Z0;
                if (i < 0) {
                    imageReceiver.f();
                    int i9 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                ArrayList arrayList14 = this.q1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.p1;
                if (isEmpty && i >= arrayList2.size()) {
                    S0((ldb) arrayList14.get(i - arrayList2.size()), imageReceiver, n);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.v1;
                    storyItem3.dialogId = j;
                    ldb s = this.M1.s(j, storyItem3);
                    if (s != null) {
                        S0(s, imageReceiver, n);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !e97.K4(messageMedia.getDocument())) ? i5 : 1;
                        String str3 = storyItem3.attachPath;
                        TLRPC.MessageMedia messageMedia2 = storyItem3.media;
                        int i11 = i10;
                        if (str3 != null) {
                            if (messageMedia2 == null) {
                                i11 = str3.toLowerCase().endsWith(".mp4");
                            }
                            String str4 = storyItem3.attachPath;
                            if (i11 != 0) {
                                str2 = null;
                                arrayList3 = arrayList11;
                                i2 = i7;
                                arrayList4 = arrayList12;
                                storyItem2 = storyItem3;
                                arrayList5 = arrayList;
                                i3 = i5;
                                imageReceiver.Y(lr5.g(str4), n.concat("_pframe"), lr5.g(storyItem3.firstFramePath), n, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = n;
                                imageReceiver.Z(lr5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                n = str5;
                            }
                            str = str2;
                            storyItem = storyItem2;
                            i4 = i3;
                        } else {
                            arrayList3 = arrayList11;
                            arrayList4 = arrayList12;
                            boolean z = i5;
                            arrayList5 = arrayList;
                            i2 = i7;
                            ImageReceiver imageReceiver2 = imageReceiver;
                            if (i10 != 0) {
                                TLRPC.PhotoSize x = ze4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                lr5 b = lr5.b(mdb.B(this.w2, storyItem3));
                                String concat = n.concat("_pframe");
                                lr5 c = lr5.c(x, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.Y(b, concat, c, n, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize x2 = ze4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    ze4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, lr5.i(x2, photo), n, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !e97.K4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = mdb.B(this.w2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = ze4.H(this.w2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.w2);
                            sb2.append("&id=");
                            sb2.append(B.id);
                            sb2.append("&hash=");
                            sb2.append(B.access_hash);
                            sb2.append("&dc=");
                            sb2.append(B.dc_id);
                            sb2.append("&size=");
                            sb2.append(B.size);
                            sb2.append("&mime=");
                            sb2.append(URLEncoder.encode(B.mime_type, "UTF-8"));
                            sb2.append("&rid=");
                            sb2.append(storyItem.fileReference);
                            sb2.append("&name=");
                            sb2.append(URLEncoder.encode(ze4.C(B), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb2.append(Utilities.f(bArr));
                            sb2.append("&sid=");
                            sb2.append(storyItem.id);
                            sb2.append("&did=");
                            sb2.append(storyItem.dialogId);
                            sb = sb2.toString();
                            arrayList7 = arrayList3;
                        } catch (UnsupportedEncodingException e) {
                            e = e;
                            arrayList7 = arrayList3;
                        }
                        try {
                            arrayList7.add(Uri.parse("tg://" + ze4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (ss3.d()) {
                                            ze4.H(this.w2).Z(B, storyItem, 1, 1);
                                        }
                                    } catch (UnsupportedEncodingException e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (storyItem.media_areas != null) {
                                        }
                                        arrayList9 = arrayList5;
                                        i7++;
                                        ArrayList arrayList132 = arrayList7;
                                        i5 = i4;
                                        arrayList11 = arrayList132;
                                        arrayList12 = arrayList8;
                                        arrayList = arrayList9;
                                    }
                                }
                            } catch (UnsupportedEncodingException e3) {
                                e = e3;
                                i7 = i2;
                            }
                        } catch (UnsupportedEncodingException e4) {
                            e = e4;
                            i7 = i2;
                            arrayList8 = arrayList4;
                            e.printStackTrace();
                            if (storyItem.media_areas != null) {
                            }
                            arrayList9 = arrayList5;
                            i7++;
                            ArrayList arrayList1322 = arrayList7;
                            i5 = i4;
                            arrayList11 = arrayList1322;
                            arrayList12 = arrayList8;
                            arrayList = arrayList9;
                        }
                    }
                    if (storyItem.media_areas != null) {
                        int i12 = i4;
                        while (i12 < storyItem.media_areas.size()) {
                            if (storyItem.media_areas.get(i12) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = (TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i12);
                                ha9 ha9Var = new ha9(this);
                                ha9Var.e(nb9.d(tL_mediaAreaSuggestedReaction.reaction));
                                ha9Var.b(this.U0);
                                arrayList10 = arrayList5;
                                arrayList10.add(ha9Var);
                            } else {
                                arrayList10 = arrayList5;
                            }
                            i12++;
                            arrayList5 = arrayList10;
                        }
                    }
                    arrayList9 = arrayList5;
                    i7++;
                    ArrayList arrayList13222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                int i92 = i5;
                arrayList7 = arrayList11;
                i4 = i92;
                arrayList9 = arrayList;
                arrayList8 = arrayList12;
                i7++;
                ArrayList arrayList132222 = arrayList7;
                i5 = i4;
                arrayList11 = arrayList132222;
                arrayList12 = arrayList8;
                arrayList = arrayList9;
            } else {
                i = i8 + 1;
                int storiesCount = getStoriesCount();
                ImageReceiver imageReceiver3 = this.a1;
                if (i >= storiesCount) {
                    imageReceiver3.f();
                    int i922 = i5;
                    arrayList7 = arrayList11;
                    i4 = i922;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList1322222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList1322222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                } else {
                    imageReceiver = imageReceiver3;
                    ArrayList arrayList142 = this.q1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.p1;
                    if (isEmpty) {
                    }
                    if (!arrayList2.isEmpty()) {
                    }
                    int i9222 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9222;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13222222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
            }
        }
        int i13 = i5;
        ArrayList arrayList15 = arrayList11;
        ArrayList arrayList16 = arrayList12;
        ljb ljbVar = (ljb) this.K1;
        ujb ujbVar = ljbVar.d;
        if (tla.j() && tla.b()) {
            boolean z2 = ujbVar.H0;
            ArrayList arrayList17 = ujbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((tjb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                tjb tjbVar = new tjb(ujbVar, ujbVar.D0, ujbVar.C0);
                tjbVar.setOnSeekUpdate(new xdb(ljbVar, tjbVar, (byte) 18));
                tjbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                tjbVar.document = document;
                if (document != null) {
                    kg4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = kg4.I;
                }
                tjbVar.preparePlayer(uri, ujb.D1, ujb.B1);
                arrayList17.add(tjbVar);
                if (arrayList17.size() > 2) {
                    ((tjb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void g0(int i) {
        this.y2 = false;
        this.P2 = true;
        this.v3 = false;
        this.x1 = false;
        this.y1 = false;
        long j = this.v1;
        tc8 tc8Var = this.i1;
        pc0 pc0Var = this.h1;
        if (j >= 0) {
            this.w1 = j == nic.h(this.w2).e();
            TLRPC.User X1 = kh7.s1(this.w2).X1(Long.valueOf(this.v1));
            TL_account.RequirementToContact P2 = kh7.s1(this.w2).P2(this.v1);
            this.z1 = !nic.h(this.w2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.B1 = uh3.j(P2);
            pc0Var.q(X1);
            tc8Var.a.getImageReceiver().U(X1, pc0Var, null);
            T0(this.v1, true, false);
        } else {
            this.w1 = false;
            this.x1 = true;
            if (this.M1.g(j)) {
                this.v3 = true;
            } else {
                boolean z = e21.a;
            }
            TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
            boolean V = ne2.V(M0);
            this.y1 = !V;
            if (!V && kh7.s1(this.w2).N0(-this.v1) == null) {
                ak7.a0(this.w2).F0(-this.v1, true, new CountDownLatch(1), false, false, 0);
            }
            this.z1 = this.y1 && !ne2.q(M0);
            this.B1 = kh7.s1(this.w2).M1(this.v1);
            pc0Var.p(M0);
            tc8Var.a.getImageReceiver().U(M0, pc0Var, null);
            T0(this.v1, true, false);
        }
        if (this.E1 && (this.w1 || this.x1)) {
            mdb mdbVar = this.M1;
            long j2 = this.v1;
            lm6 lm6Var = mdbVar.m;
            yqc yqcVar = (yqc) lm6Var.f(j2);
            if (yqcVar == null) {
                yqcVar = new yqc(mdbVar.a, j2, mdbVar);
                lm6Var.k(j2, yqcVar);
            }
            yqcVar.b(true);
        }
        j1();
        this.D1 = i;
        if (i < 0) {
            this.D1 = 0;
        }
        this.Q0 = 0L;
        this.S0 = false;
        this.C3 = null;
        this.D3 = null;
        boolean z2 = this.x1;
        dc8 dc8Var = this.W0;
        ujb ujbVar = this.D0;
        int i2 = 8;
        vc8 vc8Var = this.I1;
        if (z2) {
            t0();
            if (this.V1 == null && (this.y1 || vc8Var.f)) {
                n0();
            }
            if (this.V1 != null) {
                TLRPC.Chat M02 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                pb8 pb8Var = this.V1;
                if (vc8Var.f || (!C0() && this.y1 && (ne2.q(M02) || ne2.s0(M02)))) {
                    i2 = 0;
                }
                pb8Var.setVisibility(i2);
                pb8 pb8Var2 = this.V1;
                boolean z3 = vc8Var.f;
                x0(true);
                pb8Var2.T1(z3);
                this.V1.a2(vc8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                bw3 editField = this.V1.getEditField();
                long j3 = this.v1;
                TL_stories.StoryItem storyItem = vc8Var.a;
                ujbVar.getClass();
                editField.setText(ujb.y(j3, storyItem));
                this.V1.L1(this.w2, this.v1);
                this.V1.A2(M02, null);
            }
            un unVar = this.K0;
            w73 w73Var = this.v0;
            if (unVar == null) {
                un unVar2 = new un(false, false, false);
                this.K0 = unVar2;
                xb8 xb8Var = this.x0;
                unVar2.setCallback(xb8Var);
                this.K0.u(w73Var.i(lvb.G6));
                this.K0.w(pl.M(14.0f));
                this.M0 = new um(xb8Var);
            }
            xb8 xb8Var2 = this.J0;
            if (xb8Var2 != null && this.L0 == null) {
                un unVar3 = new un(false, false, false);
                this.L0 = unVar3;
                unVar3.setCallback(xb8Var2);
                this.L0.u(w73Var.i(lvb.G6));
                this.L0.w(pl.M(14.0f));
                this.N0 = new um(xb8Var2);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            this.u1 = getStoriesCount();
            dc8Var.invalidate();
            invalidate();
        } else if (this.w1) {
            t0();
            boolean z4 = vc8Var.f;
            xb8 xb8Var3 = this.Q1;
            if (z4) {
                xb8Var3.setVisibility(8);
                if (this.V1 == null) {
                    n0();
                }
                this.V1.setVisibility(0);
            } else {
                xb8Var3.setVisibility(0);
                pb8 pb8Var3 = this.V1;
                if (pb8Var3 != null) {
                    pb8Var3.setVisibility(8);
                }
            }
            pb8 pb8Var4 = this.V1;
            if (pb8Var4 != null) {
                boolean z5 = vc8Var.f;
                x0(true);
                pb8Var4.T1(z5);
                this.V1.a2(vc8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.t1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ujbVar.P0));
                    if (indexOf < 0 && !this.t1.isEmpty()) {
                        if (ujbVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ujbVar.P0 < ((Integer) a10.g(1, this.t1)).intValue()) {
                            indexOf = this.t1.size() - 1;
                        }
                    }
                    this.D1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.q1.isEmpty();
                    ArrayList arrayList2 = this.p1;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.M1.f.get(this.v1)) {
                                this.D1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.D1 = arrayList2.size();
                    }
                }
            }
            e1(false);
            dc8Var.invalidate();
            invalidate();
        } else {
            if (this.V1 == null) {
                n0();
            }
            if (this.z1 && this.a2 == null) {
                r0();
            }
            if (this.a2 != null) {
                if (this.z1 || this.A1) {
                    g1();
                }
                this.a2.setVisibility(((!this.z1 || vc8Var.f) && !this.A1) ? 8 : 0);
            }
            mfb mfbVar = this.d2;
            if (mfbVar != null) {
                mfbVar.setVisibility(8);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            pb8 pb8Var5 = this.V1;
            if (pb8Var5 != null) {
                pb8Var5.setVisibility((C0() || bjc.C(this.v1)) ? 8 : 0);
                pb8 pb8Var6 = this.V1;
                boolean z6 = vc8Var.f;
                x0(true);
                pb8Var6.T1(z6);
                this.V1.a2(vc8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                bw3 editField2 = this.V1.getEditField();
                long j4 = this.v1;
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                ujbVar.getClass();
                editField2.setText(ujb.y(j4, storyItem2));
                this.V1.L1(this.w2, this.v1);
                TLRPC.UserFull Y1 = kh7.s1(this.w2).Y1(this.v1);
                if (Y1 != null) {
                    this.V1.A2(null, Y1);
                } else {
                    kh7.s1(this.w2).f3(kh7.s1(this.w2).X1(Long.valueOf(this.v1)), this.t2, false, null);
                }
            }
            this.u1 = getStoriesCount();
            xb8 xb8Var4 = this.Q1;
            if (xb8Var4 != null) {
                xb8Var4.setVisibility(8);
            }
            dc8Var.invalidate();
            invalidate();
        }
        j0(false);
    }

    public final void g1() {
        boolean z = this.A1;
        TextView textView = this.b2;
        if (z) {
            if (textView != null) {
                textView.setText(ag6.M0(2131748566, null));
            }
            TextView textView2 = this.c2;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(ag6.M0(this.y1 ? 2131744260 : 2131744088, null));
        }
        TextView textView3 = this.c2;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.c2.setText(ag6.M0(2131744087, null));
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.t1;
    }

    public long getCurrentPeer() {
        return this.v1;
    }

    public int getListPosition() {
        return this.F1;
    }

    public Bitmap getPlayingBitmap() {
        dc8 dc8Var = this.W0;
        Bitmap createBitmap = Bitmap.createBitmap(dc8Var.getWidth(), dc8Var.getHeight(), Bitmap.Config.ARGB_8888);
        y0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.D1;
    }

    public mdb getStoriesController() {
        return kh7.s1(this.w2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.x2, this.p1.size()) + this.q1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.p1;
    }

    public final void h0() {
        hc8 hc8Var = this.E0;
        if (hc8Var.W.w()) {
            hc8Var.W.e(false);
        }
    }

    public final void h1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.t1;
        ujb ujbVar = this.D0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.q1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((ldb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ujbVar.P0) {
                        this.D1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.t1.indexOf(Integer.valueOf(ujbVar.P0));
            if (indexOf < 0 && !this.t1.isEmpty()) {
                if (ujbVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ujbVar.P0 < ((Integer) a10.g(1, this.t1)).intValue()) {
                    indexOf = this.t1.size() - 1;
                }
            }
            this.D1 = i + indexOf;
        } else {
            int i3 = ujbVar.e1.get(this.v1, -1);
            this.D1 = i3;
            if (i3 == -1 && !ujbVar.N0 && (peerStories = this.o1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.p1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.o1.max_read_id) {
                        this.D1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.D1 == -1) {
            this.D1 = 0;
        }
    }

    public final void i0() {
        if (this.E1) {
            ((ljb) this.K1).d.U();
        }
    }

    public final void i1(boolean z) {
        b8 b8Var = this.x3;
        if (b8Var == null || this.w3 == null || b8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(ujb.B1 - 0.2f) < 0.05f) {
                this.x3.setSubtext(ag6.M0(2131743167, null));
            } else if (Math.abs(ujb.B1 - 0.5f) < 0.05f) {
                this.x3.setSubtext(ag6.M0(2131743169, null));
            } else if (Math.abs(ujb.B1 - 1.0f) < 0.05f) {
                this.x3.setSubtext(ag6.M0(2131743170, null));
            } else if (Math.abs(ujb.B1 - 1.5f) < 0.05f) {
                this.x3.setSubtext(ag6.M0(2131743171, null));
            } else {
                float abs = Math.abs(ujb.B1 - 2.0f);
                b8 b8Var2 = this.x3;
                if (abs < 0.05f) {
                    b8Var2.setSubtext(ag6.M0(2131743168, null));
                } else {
                    b8Var2.setSubtext(ag6.a0(null, null, 2131743172, ewa.a(ujb.B1).concat("x")));
                }
            }
        }
        this.w3.E0(z, ujb.B1);
    }

    public final void j0(boolean z) {
        if (this.V1 != null && this.Z2 && this.U0) {
            db8 db8Var = this.I3;
            pl.r(db8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.M1.B;
            this.V1.Q(true);
            boolean z2 = this.z1;
            vc8 vc8Var = this.I1;
            if ((z2 && !vc8Var.f) || this.A1) {
                this.e3 = false;
                this.V1.setEnabled(false);
                this.V1.V1(" ", z);
                return;
            }
            if (this.B1 > 0) {
                this.e3 = false;
                this.V1.setEnabled(true);
                this.V1.V1(t6b.T0(ag6.a0(null, null, 2131743522, ag6.E(this.B1, ','))), z);
                return;
            }
            if (!vc8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.w2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.e3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.w2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.V1.getEditField().getPaint().measureText(ag6.a0(null, null, 2131744486, String.format(locale, "%02d:%02d", 99, 99)));
                    this.V1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.V1.getEditField().getMeasuredWidth();
                    pb8 pb8Var = this.V1;
                    if (f >= measuredWidth) {
                        String a0 = ag6.a0(null, null, 2131744486, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        pb8Var.e = a0;
                        pb8Var.f = format;
                        pb8Var.w2(z);
                    } else {
                        pb8Var.V1(ag6.a0(null, null, 2131744487, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    pl.f3(db8Var, 1000L);
                    return;
                }
            }
            this.e3 = false;
            this.V1.setEnabled(true);
            boolean z3 = vc8Var.f;
            pb8 pb8Var2 = this.V1;
            if (!z3) {
                pb8Var2.V1(ag6.M0(this.y1 ? 2131745922 : 2131745927, null), z);
                return;
            }
            long starsPrice = pb8Var2.getStarsPrice();
            pb8 pb8Var3 = this.V1;
            if (starsPrice <= 0) {
                pb8Var3.V1(ag6.M0(2131751962, null), z);
                return;
            }
            pb8Var3.V1(t6b.Z0(false, ag6.a0(null, null, 2131751961, ag6.E((int) starsPrice, ',')), this.V1.k7), z);
            no2 no2Var = this.V1.k7[0];
            if (no2Var != null) {
                no2Var.H = 0.9f;
            }
        }
    }

    public final void j1() {
        TL_stories.PeerStories x;
        fdb fdbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.p1;
        arrayList.clear();
        ujb ujbVar = this.D0;
        if (!ujbVar.N0) {
            ArrayList arrayList2 = this.t1;
            int i = 0;
            ArrayList arrayList3 = this.q1;
            if (arrayList2 != null && (fdbVar = ujbVar.O0) != null) {
                if (fdbVar instanceof zcb) {
                    arrayList3.clear();
                    ArrayList E = kh7.s1(this.w2).O1().E(this.v1);
                    String str = ((zcb) ujbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            ldb ldbVar = (ldb) E.get(i2);
                            lfb lfbVar = ldbVar.c;
                            if (lfbVar != null && !lfbVar.g && TextUtils.equals(lfbVar.K0, str)) {
                                arrayList3.add(ldbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.t1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    e97 f = ujbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ujbVar.O0 != null) {
                while (i < ujbVar.O0.i.size()) {
                    arrayList.add(((e97) ujbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ujbVar.Q0;
                if (peerStories == null || uh3.n(peerStories.peer) != this.v1) {
                    x = this.M1.x(this.v1);
                    this.o1 = x;
                    if (x == null) {
                        x = this.M1.y(this.v1);
                        this.o1 = x;
                    }
                } else {
                    x = ujbVar.Q0;
                    this.o1 = x;
                }
                this.x2 = 0;
                if (x != null) {
                    this.x2 = x.stories.size();
                    arrayList.addAll(this.o1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.M1.E(this.v1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!ujbVar.S0) {
            arrayList.add(ujbVar.T0);
        }
        this.u1 = getStoriesCount();
    }

    public final boolean k0() {
        byte b = 1;
        if (this.m3) {
            if (this.l3.getReactionsWindow() == null) {
                Y0(false);
                return true;
            }
            int i = this.s2;
            za9 za9Var = this.l3;
            if (i > 0) {
                pl.v1(za9Var.getReactionsWindow().c);
                return true;
            }
            za9Var.getReactionsWindow().d();
            return true;
        }
        ac8 ac8Var = this.d1;
        if (ac8Var != null) {
            ok5 ok5Var = ac8Var.c;
            if (ok5Var != null) {
                ok5Var.f(true);
                ac8Var.c = null;
            }
            ac8Var.b = null;
            ac8Var.invalidate();
            ac8Var.b(false);
        }
        hc8 hc8Var = this.E0;
        if (hc8Var.W.w()) {
            hc8Var.W.e(false);
            return true;
        }
        ok5 ok5Var2 = this.z0;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
        ok5 ok5Var3 = this.A0;
        if (ok5Var3 != null) {
            ok5Var3.f(true);
        }
        pk5 pk5Var = this.Q2;
        if (pk5Var != null) {
            pk5Var.a();
        }
        rc8 rc8Var = this.n1;
        if (rc8Var != null && rc8Var.a) {
            rc8Var.a();
            return true;
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null && pb8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
            boolean z = this.V1.d1;
            qd qdVar = alertDialog$Builder.a;
            if (z) {
                qdVar.S = ag6.M0(2131751352, null);
                qdVar.U = ag6.M0(2131751353, null);
            } else {
                qdVar.S = ag6.M0(2131751349, null);
                qdVar.U = ag6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ag6.M0(2131751351, null), new bb8(this, b));
            alertDialog$Builder.g(ag6.M0(2131751728, null), null);
            ((ljb) this.K1).h(qdVar);
            return true;
        }
        za9 za9Var2 = this.Z1;
        if (za9Var2 != null && za9Var2.getReactionsWindow() != null && !this.Z1.getReactionsWindow().r) {
            this.Z1.getReactionsWindow().d();
            return true;
        }
        pb8 pb8Var2 = this.V1;
        if (pb8Var2 != null && pb8Var2.T0()) {
            int i2 = this.s2;
            pb8 pb8Var3 = this.V1;
            if (i2 > 0) {
                pl.v1(pb8Var3.getEmojiView());
                return true;
            }
            pb8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < pl.M(20.0f)) {
            if (hc8Var.getVisibility() != 0 || hc8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            hc8Var.D();
            this.a3 = false;
            this.W0.invalidate();
            return true;
        }
        pb8 pb8Var4 = this.V1;
        if (pb8Var4 != null) {
            long j = this.v1;
            TL_stories.StoryItem storyItem = this.I1.a;
            Editable editText = pb8Var4.getEditText();
            this.D0.getClass();
            ujb.N(j, storyItem, editText);
        }
        pl.v1(this.V1);
        return true;
    }

    public final void k1(boolean z) {
        int i;
        n02 n02Var;
        boolean z2;
        int i2;
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem == null) {
            storyItem = vc8Var.c;
        }
        boolean z3 = this.x1;
        if (z3 || this.w1) {
            if (storyItem == null) {
                this.u2.setText("");
                this.z2.setVisibility(8);
                this.v2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            ujb ujbVar = this.D0;
            xb8 xb8Var = this.x0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.u2.setText(ujbVar.O0 == null ? ag6.M0(2131747801, null) : ag6.M0(2131747800, null));
                    this.u2.setTranslationX(pl.M(16.0f));
                    this.v2.setVisibility(8);
                    this.z2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = kh7.s1(this.w2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.v2.b(i5, this.w2, b2);
                            i5++;
                        }
                        i = i3;
                        if (i5 >= i) {
                            break;
                        }
                        i4++;
                        i3 = i;
                    }
                    int i6 = i5;
                    while (true) {
                        n02Var = this.v2;
                        if (i6 >= i) {
                            break;
                        }
                        n02Var.b(i6, this.w2, null);
                        i6++;
                    }
                    n02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        no2 no2Var = new no2(R.drawable.mini_views_likes, 0);
                        no2Var.y = -53704;
                        no2Var.n = pl.M(0.2f);
                        spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        no2 no2Var2 = new no2(R.drawable.mini_repost_story, 0);
                        no2Var2.y = -14161823;
                        no2Var2.n = pl.M(0.2f);
                        spannableStringBuilder.setSpan(no2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.u2.setText(spannableStringBuilder);
                    n02 n02Var2 = this.v2;
                    if (i5 == 0) {
                        n02Var2.setVisibility(8);
                        this.u2.setTranslationX(pl.M(16.0f));
                    } else {
                        n02Var2.setVisibility(0);
                        this.u2.setTranslationX(pl.M(10.0f) + cq1.i(i5, 1, pl.M(20.0f), pl.M(24.0f) + pl.M(13.0f)));
                    }
                    this.z2.setVisibility(0);
                }
                xb8Var.getLayoutParams().width = pl.M(40.0f);
                this.I0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            un unVar = this.L0;
            if (unVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.P0 = false;
            } else {
                unVar.t(Integer.toString(i2), z && this.P0, true);
                this.P0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.K0.t(Integer.toString(i7), z && this.O0, true);
                this.O0 = true;
                z2 = true;
            } else {
                this.O0 = false;
                z2 = false;
            }
            if (!z) {
                this.M0.e(true, z2 ? 1.0f : 0.0f);
                um umVar = this.N0;
                if (umVar != null) {
                    umVar.e(true, this.P0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
            if (!(this.y1 && (ne2.q(M0) || ne2.s0(M0))) && storyItem.views.views_count > 0) {
                this.u2.setText(ujbVar.O0 == null ? ag6.M0(2131747801, null) : ag6.M0(2131747800, null));
                this.u2.setTranslationX(pl.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new no2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) pl.p0(storyItem.views.views_count, 0));
                this.u2.setText(spannableStringBuilder2);
            } else {
                this.u2.setText("");
            }
            xb8Var.getLayoutParams().width = (int) (pl.M(40.0f) + (this.O0 ? this.K0.d + pl.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin = pl.M(40.0f) + xb8Var.getLayoutParams().width;
            xb8 xb8Var2 = this.J0;
            if (xb8Var2 != null) {
                xb8Var2.getLayoutParams().width = (int) (pl.M(40.0f) + (this.P0 ? this.L0.d + pl.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin += xb8Var2.getLayoutParams().width;
                xb8Var2.requestLayout();
            }
            this.Q1.requestLayout();
            xb8Var.requestLayout();
            this.v2.setVisibility(8);
            this.z2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = vc8Var.a;
            ac8 ac8Var = this.d1;
            if (storyItem2 == null) {
                ac8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ac8Var.getChildCount(); i8++) {
                if (ac8Var.getChildAt(i8) instanceof jhb) {
                    ((jhb) ac8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void l0() {
        if (this.C2 == null) {
            e51 e51Var = new e51(this, getContext(), this.v0);
            this.C2 = e51Var;
            e51Var.d3 = new tb8(this);
            e51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            e51 e51Var2 = this.C2;
            e51Var2.X0 = true;
            e51Var2.v0();
            e51 e51Var3 = this.C2;
            e51Var3.Y0 = new ub8(this);
            e51Var3.j0().setText(this.V1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void l1() {
        /*
            Method dump skipped, instructions count: 1590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wc8.l1():void");
    }

    public final void m0() {
        if (this.R1 != null || getContext() == null) {
            return;
        }
        to2 to2Var = new to2(getContext(), this.B3);
        this.R1 = to2Var;
        to2Var.setOnClickListener(new eb8(this, (byte) 5));
        addView(this.R1, j0f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void n0() {
        w73 w73Var = this.v0;
        pb8 pb8Var = new pb8(this, pl.X(getContext()), this, new ov0(w73Var, (byte) 4));
        this.V1 = pb8Var;
        bw3 editField = pb8Var.getEditField();
        editField.getClass();
        tv3 tv3Var = new tv3(editField, (byte) 0);
        editField.u0 = tv3Var;
        tv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        tv3 tv3Var2 = new tv3(editField, (byte) 1);
        editField.v0 = tv3Var2;
        tv3Var2.b = 5;
        tv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.V1.getEditField().setScaleX(0.0f);
        this.V1.setOverrideKeyboardAnimation(true);
        this.V1.setClipChildren(false);
        this.V1.setDelegate(new qb8(this));
        setDelegate(this.V1);
        pb8 pb8Var2 = this.V1;
        pb8Var2.j6 = false;
        pb8Var2.k6 = true;
        if (this.I1.f) {
            pb8Var2.F1(false, false, false);
        } else {
            pb8Var2.F1(true, true, false);
        }
        this.V1.updateColors();
        pb8 pb8Var3 = this.V1;
        pb8Var3.l6 = true;
        addView(pb8Var3, j0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.H3 != null) {
            this.V1.F2(false);
        }
        this.V1.v3 = this.t2;
        a40 a40Var = this.G2;
        ((ArrayList) a40Var.g).add(this.W0);
        ((ArrayList) a40Var.g).add(this);
        if (this.U0) {
            this.V1.i1();
        }
        j0(false);
        if (C0()) {
            this.V1.setVisibility(8);
        }
        w02 w02Var = new w02(getContext(), w73Var, this.B3, this.z3);
        this.W1 = w02Var;
        w02Var.setOnClickListener(new bb8(this, (byte) 2));
        addView(this.W1, j0f.e(57, rt7.W4, 85));
        this.W1.setVisibility(8);
        this.V1.setSideButtonsForAttach(this.W1);
        this.C0 = getChildCount();
    }

    public final void o0() {
        if (this.d2 != null) {
            return;
        }
        mfb mfbVar = new mfb(getContext(), this.v0);
        this.d2 = mfbVar;
        mfbVar.setOnClickListener(new eb8(this, (byte) 7));
        this.d2.setAlpha(0.0f);
        this.d2.setVisibility(8);
        addView(this.d2, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U0 = true;
        this.Y0.I();
        this.a1.I();
        this.Z0.I();
        this.f3.I();
        this.h3.I();
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i >= arrayList.size()) {
                rt7.f(this.w2).b(this, rt7.V);
                rt7.f(this.w2).b(this, rt7.H2);
                rt7.f(this.w2).b(this, rt7.A5);
                rt7.f(this.w2).b(this, rt7.p3);
                rt7.f(this.w2).b(this, rt7.C5);
                rt7.f(this.w2).b(this, rt7.I5);
                rt7.f(this.w2).b(this, rt7.e3);
                rt7.f(this.w2).b(this, rt7.l3);
                rt7.f(this.w2).b(this, rt7.E);
                rt7.e().b(this, rt7.n4);
                return;
            }
            ((ha9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U0 = false;
        this.Y0.K();
        this.a1.K();
        this.Z0.K();
        this.f3.K();
        this.h3.K();
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.h1();
        }
        em emVar = this.i3;
        if (emVar != null) {
            emVar.o(this);
            this.i3 = null;
        }
        gm gmVar = this.g3;
        if (gmVar != null) {
            gmVar.d(this);
            this.g3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i >= arrayList.size()) {
                rt7.f(this.w2).n(this, rt7.V);
                rt7.f(this.w2).n(this, rt7.H2);
                rt7.f(this.w2).n(this, rt7.A5);
                rt7.f(this.w2).n(this, rt7.p3);
                rt7.f(this.w2).n(this, rt7.C5);
                rt7.f(this.w2).n(this, rt7.I5);
                rt7.f(this.w2).n(this, rt7.e3);
                rt7.f(this.w2).n(this, rt7.l3);
                rt7.f(this.w2).n(this, rt7.E);
                rt7.e().n(this, rt7.n4);
                return;
            }
            ((ha9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r1.d.setBounds(0, 0, getMeasuredWidth(), pl.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042c  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        r rVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        za9 za9Var;
        rb8 rb8Var;
        ujb ujbVar = this.D0;
        if (ujbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = pl.m;
        }
        byte b = 0;
        if (this.E1 && this.T2 == null) {
            this.s2 = ((ljb) this.K1).d.q0;
        } else {
            this.s2 = 0;
        }
        int size = ujbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.s2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.s2 < pl.M(20.0f)) {
            this.s2 = 0;
        }
        int i3 = this.s2;
        za9 za9Var2 = this.l3;
        if (za9Var2 == null || za9Var2.getReactionsWindow() == null || this.l3.getReactionsWindow().r) {
            pb8 pb8Var = this.V1;
            if (pb8Var != null && (pb8Var.T0() || this.V1.Z3)) {
                int measuredHeight = this.V1.getEmojiView().getMeasuredHeight();
                pb8 pb8Var2 = this.V1;
                if (measuredHeight == 0) {
                    i3 = pb8Var2.getEmojiPadding();
                } else if (pb8Var2.o4) {
                    pb8Var2.R();
                    i3 = this.V1.getStickersExpandedHeight();
                } else {
                    i3 = pb8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.l3.getReactionsWindow().c.animate().translationY(-this.s2).setDuration(250L).setInterpolator(hb.w).start();
            i3 = 0;
        }
        boolean z2 = this.p2;
        int i4 = this.i2;
        tc8 tc8Var = this.i1;
        byte b2 = 1;
        if (i4 != i3) {
            this.p2 = false;
            vc8 vc8Var = this.I1;
            if (i3 <= 0 || !this.E1) {
                f = 8.0f;
                pb8 pb8Var3 = this.V1;
                if (pb8Var3 != null) {
                    ujb.N(this.v1, vc8Var.a, pb8Var3.getEditText());
                }
            } else {
                this.p2 = true;
                this.c3 = false;
                this.n2 = i3;
                if (this.Z1 == null) {
                    f = 8.0f;
                    za9 za9Var3 = new za9(1, this.w2, new ov0(this.v0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.Z1 = za9Var3;
                    za9Var3.setHint(ag6.M0(this.y1 ? 2131744261 : 2131744098, null));
                    za9 za9Var4 = this.Z1;
                    za9Var4.O0 = true;
                    addView(za9Var4, this.C0, j0f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.Z1.setDelegate(new zb8(this));
                    this.Z1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.Z1.setFragment(LaunchActivity.Q());
                this.Z1.setHint(ag6.M0(this.y1 ? 2131744261 : 2131744098, null));
                jb9 jb9Var = jb9.B;
                if (jb9Var != null) {
                    jb9Var.l = true;
                }
                jb9 jb9Var2 = jb9.C;
                if (jb9Var2 != null) {
                    jb9Var2.l = true;
                }
            }
            pb8 pb8Var4 = this.V1;
            if (pb8Var4 != null) {
                pb8Var4.a2(vc8Var.f && !x0(true) && this.p2, true);
            }
            if (this.p2 && (rb8Var = this.X2) != null) {
                rb8Var.setVisibility(0);
            }
            if (!this.p2 && (za9Var = this.Z1) != null) {
                za9Var.k();
            }
            tc8Var.setEnabled(!this.p2);
            if (this.V1 != null) {
                pl.V3(null, !this.p2, 0.1f, true, true);
            }
            if (this.E1 && this.p2) {
                ujb ujbVar2 = ((ljb) this.K1).d;
                if (!ujbVar2.y) {
                    ujbVar2.y = true;
                    ujbVar2.U();
                }
            }
            this.i2 = i3;
            ValueAnimator valueAnimator = this.j2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.H2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2, i3);
            this.j2 = ofFloat;
            ofFloat.addUpdateListener(new hb8(this, b));
            this.j2.addListener(new nb8(this, b2));
            boolean z3 = this.p2;
            ValueAnimator valueAnimator2 = this.j2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.j2.setInterpolator(hb.w);
                ujbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.j2.setInterpolator(j63.h);
            }
            this.j2.start();
            boolean z4 = this.p2;
            if (z4 != z2) {
                if (z4) {
                    rp rpVar = this.J1;
                    Canvas canvas = (Canvas) rpVar.b;
                    Bitmap bitmap = (Bitmap) rpVar.c;
                    y0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (pl.B(pl.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(mo2.o(-1, rt7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (vc8Var.f) {
                        ok5 ok5Var = this.X1;
                        if (ok5Var != null) {
                            if (!ok5Var.W) {
                                removeView(ok5Var);
                            }
                        }
                        if (!x0(true) && kh7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            kh7.e1().edit().putInt("taptostoryhighlighthint", kh7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ok5 ok5Var2 = new ok5(getContext(), 3);
                            this.X1 = ok5Var2;
                            ok5Var2.u(ag6.M0(2131748556, null));
                            this.X1.setPadding(pl.M(f), 0, pl.M(f), 0);
                            ok5 ok5Var3 = this.X1;
                            ok5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            ok5Var3.r0 = new s38(this, ok5Var2, (byte) 14);
                            addView(ok5Var3, j0f.e(-1, 100, 87));
                            this.X1.w();
                            l1();
                        }
                    }
                } else {
                    pb8 pb8Var5 = this.V1;
                    if (pb8Var5 != null) {
                        pb8Var5.getEditField().clearFocus();
                    }
                    ok5 ok5Var4 = this.X1;
                    if (ok5Var4 != null) {
                        ok5Var4.f(true);
                    }
                }
                this.o2 = true;
            } else {
                this.o2 = false;
            }
        } else {
            f = 8.0f;
        }
        pb8 pb8Var6 = this.V1;
        if (pb8Var6 != null && pb8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.V1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        dc8 dc8Var = this.W0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dc8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > pl.M(64.0f);
        this.r2 = z5;
        int M2 = (size - ((z5 ? pl.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.r2) {
            this.E2 = (((-M2) + size) - size2) - pl.M(64.0f);
        } else {
            this.E2 = ((-M2) + size) - size2;
        }
        if (this.r2 != this.q2) {
            dc8Var.setLayoutParams(layoutParams2);
        }
        xb8 xb8Var = this.Q1;
        if (xb8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) xb8Var.getLayoutParams();
            if (this.r2) {
                layoutParams3.topMargin = pl.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - pl.M(48.0f);
            }
        }
        xb xbVar = this.V2;
        if (xbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xbVar.getLayoutParams();
            boolean z6 = this.r2;
            xb xbVar2 = this.V2;
            if (z6) {
                c = 0;
                xbVar2.setTextColor(mo2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = pl.M(12.0f) + M2 + size2;
                rVar = this.D2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = io9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = pl.M(64.0f) + i3;
                    }
                }
                z = this.r2;
                hc8 hc8Var = this.E0;
                LinearLayout linearLayout = this.I0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - pl.M(12.0f)) - pl.M(40.0f);
                    int M3 = this.w1 ? pl.M(40.0f) : pl.M(56.0f);
                    ((FrameLayout.LayoutParams) hc8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.q2 != this.r2) {
                        hc8Var.setLayoutParams((FrameLayout.LayoutParams) hc8Var.getLayoutParams());
                    }
                    hc8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = pl.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) hc8Var.getLayoutParams()).bottomMargin = pl.M(f);
                    if (this.q2 != this.r2) {
                        hc8Var.setLayoutParams((FrameLayout.LayoutParams) hc8Var.getLayoutParams());
                    }
                    hc8Var.u0 = pl.M(f);
                }
                this.P2 = true;
                M = pl.M(48.0f);
                if (this.w0.getVisibility() == 0) {
                    M += pl.M(60.0f);
                }
                if (this.s0.getVisibility() == 0) {
                    M += pl.M(40.0f);
                }
                dg0 dg0Var = tc8Var.b;
                TextView[] textViewArr = tc8Var.c;
                layoutParams = (FrameLayout.LayoutParams) dg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    tc8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.q2 = this.r2;
            }
            xbVar2.setTextColor(mo2.o(-1, rt7.U2));
            layoutParams4.topMargin = ((M2 + size2) - pl.M(12.0f)) - pl.M(40.0f);
        }
        c = 0;
        rVar = this.D2;
        if (rVar != null) {
        }
        z = this.r2;
        hc8 hc8Var2 = this.E0;
        LinearLayout linearLayout2 = this.I0;
        if (z) {
        }
        this.P2 = true;
        M = pl.M(48.0f);
        if (this.w0.getVisibility() == 0) {
        }
        if (this.s0.getVisibility() == 0) {
        }
        dg0 dg0Var2 = tc8Var.b;
        TextView[] textViewArr2 = tc8Var.c;
        layoutParams = (FrameLayout.LayoutParams) dg0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.q2 = this.r2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k2 = -1.0f;
        this.P2 = true;
        invalidate();
    }

    public final void p0() {
        if (this.U1 != null || getContext() == null) {
            return;
        }
        go7 go7Var = new go7(getContext(), this.B3);
        this.U1 = go7Var;
        go7Var.setOnClickListener(new eb8(this, (byte) 9));
        go7 go7Var2 = this.U1;
        ie6 ie6Var = ie6.N;
        boolean z = true;
        go7Var2.b(ie6Var != null && ie6Var.r(), false);
        go7 go7Var3 = this.U1;
        ie6 ie6Var2 = ie6.N;
        if (ie6Var2 != null && !ie6Var2.G) {
            z = false;
        }
        go7Var3.a(z, false);
        addView(this.U1, j0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void q0() {
        if (this.T1 != null || getContext() == null) {
            return;
        }
        this.S1 = new g18(getContext(), this.w2);
        h18 h18Var = new h18(getContext(), this.S1, this.B3);
        this.T1 = h18Var;
        h18Var.setOnClickListener(new eb8(this, (byte) 10));
        this.T1.setOnLongClickListener(new gb8(this, (byte) 1));
        addView(this.T1, j0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.S1, j0f.d(rt7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void r0() {
        if (this.a2 != null) {
            return;
        }
        if (this.V1 == null) {
            n0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.a2 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextColor(-8026747);
        this.b2.setTextSize(1, 16.0f);
        this.b2.setText(ag6.M0(this.y1 ? 2131744260 : 2131744088, null));
        TextView textView2 = new TextView(getContext());
        this.c2 = textView2;
        textView2.setTextColor(-1);
        this.c2.setTextSize(1, 12.0f);
        TextView textView3 = this.c2;
        int M = pl.M(40.0f);
        textView3.setBackground(lvb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.c2.setGravity(17);
        x6f.a(this.c2);
        this.c2.setText(ag6.M0(2131744087, null));
        this.c2.setPadding(pl.M(7.0f), 0, pl.M(7.0f), 0);
        this.a2.addView(imageView, j0f.t(22, 22, 16, 12, 1, 4, 0));
        this.a2.addView(this.b2, j0f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.a2.addView(this.c2, j0f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.V1.addView(this.a2, j0f.d(-1, -1.0f, rt7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void s0() {
        if (this.V2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.V2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.V2.setTextColor(mo2.f(0.5f, -16777216, -1));
        this.V2.setGravity(19);
        this.V2.setText(ag6.M0(2131744086, null));
        addView(this.V2, j0f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public void setAccount(int i) {
        this.w2 = i;
        this.M1 = kh7.s1(i).g0;
        this.e1.b = i;
        za9 za9Var = this.Z1;
        if (za9Var != null) {
            za9Var.setCurrentAccount(i);
            this.Z1.m(null, null, true);
        }
        za9 za9Var2 = this.l3;
        if (za9Var2 != null) {
            za9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        Q0(0L, z);
    }

    public void setDelegate(sc8 sc8Var) {
        this.K1 = sc8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.Z2 != z) {
            this.Z2 = z;
            if (z) {
                this.Y0.i1 = 1.0f;
                j0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.E1) {
            this.F2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.V0 != z) {
            this.V0 = z;
            this.W0.invalidate();
            if (this.E1 && this.D0.a && Build.VERSION.SDK_INT < 33) {
                k97 k97Var = this.P3;
                if (z) {
                    pl.r(k97Var);
                    pl.f3(k97Var, 250L);
                } else {
                    pl.r(k97Var);
                    ujb ujbVar = ((ljb) this.K1).d;
                    ujbVar.l1 = true;
                    ujbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.L1 != z) {
            this.L1 = z;
            vl vlVar = this.Y0;
            if (z) {
                vlVar.x0();
                vlVar.u0 = false;
            } else {
                vlVar.w0(false);
                vlVar.u0 = true;
            }
            this.R0 = 0L;
            this.W0.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        if (this.Q1 != null) {
            return;
        }
        xb8 xb8Var = new xb8(this, getContext(), (byte) 0);
        this.Q1 = xb8Var;
        xb8Var.setClickable(true);
        addView(this.Q1, j0f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        z81 z81Var = new z81(this, getContext());
        this.z2 = z81Var;
        z81Var.setOnClickListener(new eb8(this, (byte) 8));
        this.Q1.addView(this.z2, j0f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        n02 n02Var = new n02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.v2 = n02Var;
        n02Var.setAvatarsTextSize(pl.M(18.0f));
        this.Q1.addView(this.v2, j0f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.u2 = textView;
        textView.setTextSize(1, 14.0f);
        this.u2.setTextColor(-1);
        this.Q1.addView(this.u2, j0f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.r1.s);
        z81 z81Var2 = this.z2;
        int M = pl.M(15.0f);
        int o = mo2.o(-1, rt7.E1);
        z81Var2.setBackground(lvb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(lvb.N(mo2.o(-1, rt7.E1), -pl.M(2.0f), -pl.M(2.0f)));
    }

    public final void u0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (C0() || this.I1.f) {
            return;
        }
        boolean p = nic.h(this.w2).p();
        w73 w73Var = this.v0;
        if (p) {
            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ag6.M0(2131744485, null), false, w73Var).setOnClickListener(new eb8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        lb8 lb8Var = new lb8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ag6.M0(2131744485, null), false, w73Var);
        c.setOnClickListener(new eb8(this, (byte) 13));
        c.setIcon(lb8Var);
    }

    public final void v0() {
        if (this.U2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131744048, null));
        int i = lvb.G6;
        w73 w73Var = this.v0;
        jwb.X(textView, i, w73Var);
        TextView textView2 = new TextView(getContext());
        x6f.a(textView2);
        textView2.setText(ag6.M0(2131754215, null));
        int i2 = lvb.Ji;
        jwb.X(textView2, i2, w73Var);
        textView2.setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), pl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 15.0f);
        int M = pl.M(8.0f);
        int i3 = lvb.Fi;
        int v0 = lvb.v0(i3, w73Var);
        int o = mo2.o(lvb.v0(i2, w73Var), 30);
        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
        fwb M2 = jwb.M(i3);
        fwb g = jwb.g(i2, 30);
        textView2.setBackground(i0);
        jwb.j(textView2, i0, M2, g, w73Var);
        textView2.setOnClickListener(new eb8(this, (byte) 6));
        linearLayout.addView(textView, j0f.o(-1, -2));
        linearLayout.addView(textView2, j0f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.W0.addView(frameLayout);
        this.U2 = frameLayout;
    }

    public final void w0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = ag6.M0(C0() ? 2131751521 : 2131751444, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(C0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(ag6.M0(2131751555, null), new bb8(this, b));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8((byte) 1));
        ((ljb) this.K1).h(qdVar);
        qdVar.h();
    }

    public final boolean x0(boolean z) {
        ie6 ie6Var;
        TLRPC.Peer l;
        long e = nic.h(this.w2).e();
        long j = this.v1;
        ujb ujbVar = this.D0;
        if (j >= 0) {
            if (ujbVar == null || (ie6Var = ujbVar.B0) == null || !ie6Var.o()) {
                return false;
            }
            return !z || (l = ujbVar.B0.l()) == null || this.v1 == uh3.n(l) || uh3.n(l) == e || this.v1 == e;
        }
        ie6 ie6Var2 = ujbVar.B0;
        if (ie6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = ie6Var2.l();
        TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
        if (ujbVar.B0.o() || ne2.w(14, M0)) {
            return l2 == null || this.v1 == uh3.n(l2) || uh3.n(l2) == nic.h(this.w2).e();
        }
        return false;
    }

    public final void y0(Canvas canvas, int i, int i2) {
        a40 a40Var = this.G2;
        if (((vx) a40Var.e) != null) {
            if (((SurfaceView) a40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    pl.z0((SurfaceView) a40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) a40Var.f;
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap(i, i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
        }
        canvas.save();
        dc8 dc8Var = this.W0;
        canvas.scale(i / dc8Var.getMeasuredWidth(), i2 / dc8Var.getMeasuredHeight());
        this.Y0.h(canvas, null);
        canvas.restore();
    }

    public final void z0(dhb dhbVar, TL_stories.StoryItem storyItem) {
        sc8 sc8Var = this.K1;
        fhb fhbVar = new fhb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.v0);
        fhbVar.M0(dhbVar);
        is1 is1Var = fhbVar.h1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof ahb) {
                    ((ahb) view).f(false);
                }
            }
        }
        fhbVar.G0(true);
        fhbVar.J1 = new cr6(this, storyItem, (byte) 27);
        ((ljb) sc8Var).h(fhbVar);
    }
}
