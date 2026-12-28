// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class y58 extends ava implements i48, l74, e48, yua, tjb {
    public f7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public vc9 F1;
    public boolean G0;
    public hc9 G1;
    public final b68 H0;
    public float H1;
    public final ae3 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public tn0 K1;
    public TextView L0;
    public final p20 L1;
    public TextView M0;
    public final mjb M1;
    public TextView N0;
    public boolean N1;
    public final j48 O0;
    public ObjectAnimator O1;
    public final g48 P0;
    public boolean P1;
    public final r48 Q0;
    public final vd1 Q1;
    public final ImageView R0;
    public final kgb R1;
    public final LinearLayout S0;
    public final p77 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public o58 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public t54 Z1;
    public boolean a1;
    public boolean a2;
    public xxa b1;
    public boolean b2;
    public final j58 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final x38 e0;
    public final Paint e1;
    public boolean e2;
    public final b48 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final nob g1;
    public int g2;
    public final d4f h0;
    public boolean h1;
    public int h2;
    public final js3 i0;
    public xxa i1;
    public boolean i2;
    public final nu6 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public uua l0;
    public final int l1;
    public boolean m0;
    public final hr5 m1;
    public n74 n0;
    public m8 n1;
    public boolean o0;
    public x58 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final t58 s0;
    public final wjb s1;
    public final ub t0;
    public AnimatorSet t1;
    public final i58 u0;
    public final k58 u1;
    public final u58 v0;
    public kgb v1;
    public final i58 w0;
    public ArrayList w1;
    public final h58 x0;
    public int x1;
    public final i58 y0;
    public int y1;
    public final FrameLayout z0;
    public po2 z1;

    public y58(Context context, boolean z, File file, boolean z2, boolean z3, wjb wjbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kgb kgbVar, int i3, int i4, nu6 nu6Var, tn0 tn0Var, x73 x73Var, p20 p20Var, mjb mjbVar) {
        super(context, activity);
        nob nobVar;
        tn0 tn0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final bjb bjbVar = (bjb) this;
        ae3 ae3Var = new ae3((Object) bjbVar, (byte) 29);
        this.I0 = ae3Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        nob nobVar2 = new nob(1.0f, 0.016773745f, -1);
        this.g1 = nobVar2;
        this.k1 = new Paint(1);
        p77 p77Var = new p77((Object) bjbVar, (byte) 4);
        this.S1 = p77Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new bv6(bjbVar, (byte) 8);
        setDelegate(this);
        this.K1 = tn0Var;
        this.L1 = p20Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = wjbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = mjbVar;
        this.l1 = i;
        if (z2 && !z3 && kgbVar != null && kgbVar.L != null && !kgbVar.v()) {
            this.R1 = kgbVar;
            File file2 = kgbVar.L;
            vd1 vd1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new vd1(file2, p77Var) : null;
            this.Q1 = vd1Var;
            if (vd1Var != null) {
                vd1Var.d = new w48(bjbVar, (byte) 0);
            }
        }
        hr5 hr5Var = new hr5(x73Var);
        this.m1 = hr5Var;
        this.j0 = nu6Var;
        this.r0 = context instanceof BubbleActivity;
        nf8 e = nf8.e(i);
        e.i(0, true);
        nobVar2.a = e.c();
        nobVar2.c = e.i;
        js3 js3Var = new js3("Paint", true);
        this.i0 = js3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        d4f d4fVar = new d4f();
        this.h0 = d4fVar;
        d4fVar.a = new vl6(bjbVar, (byte) 29);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        i68 i68Var = new i68(getPaintingSize(), null, i2, tn0Var);
        if (kgbVar == null || !kgbVar.u) {
            nobVar = nobVar2;
            tn0Var2 = tn0Var;
        } else {
            nobVar = nobVar2;
            tn0Var2 = null;
        }
        byte b = 1;
        t58 t58Var = new t58(bjbVar, context, i68Var, bitmap, bitmap2, tn0Var2);
        this.s0 = t58Var;
        t58Var.setDelegate(new mk4(bjbVar));
        t58Var.setUndoStore(d4fVar);
        t58Var.setQueue(js3Var);
        t58Var.setVisibility(4);
        ub ubVar = new ub((byte) 25, context, bjbVar);
        this.t0 = ubVar;
        ubVar.setVisibility(4);
        u58 u58Var = new u58(bjbVar, context, new bf3((Object) bjbVar, (byte) 28));
        this.v0 = u58Var;
        this.v1 = kgbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        u58Var.setVisibility(4);
        this.u0 = new i58(bjbVar, context, b);
        i58 i58Var = new i58(bjbVar, context, (byte) 2);
        this.w0 = i58Var;
        i58Var.setPadding(nm.M(4.0f), nm.M(12.0f), nm.M(4.0f), nm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        i58Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(i58Var, nqh.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(aje.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: x48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                bjb bjbVar2 = bjbVar;
                switch (b3) {
                    case 0:
                        if (!bjbVar2.h1) {
                            if (!bjbVar2.a2) {
                                if (!bjbVar2.o0) {
                                    Runnable runnable = bjbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bjbVar2.m0(true);
                                break;
                            }
                        } else {
                            bjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        t58 t58Var2 = bjbVar2.s0;
                        if (t58Var2 != null && (t58Var2.getCurrentBrush() instanceof m21)) {
                            t58Var2.b();
                            bjbVar2.O0.setSelectedIndex(1);
                            bjbVar2.s((n21) n21.a.get(0));
                            break;
                        } else {
                            bjbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        t58 t58Var3 = bjbVar2.s0;
                        d4f d4fVar2 = bjbVar2.h0;
                        if (d4fVar2.a()) {
                            if (t58Var3 != null && (t58Var3.getCurrentBrush() instanceof m21)) {
                                t58Var3.b();
                                bjbVar2.O0.setSelectedIndex(1);
                                bjbVar2.s((n21) n21.a.get(0));
                            }
                            if (t58Var3 != null) {
                                t58Var3.a();
                            }
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            bjbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n74 n74Var = bjbVar2.n0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (bjbVar2.a2) {
                            bjbVar2.m0(false);
                        }
                        bjbVar2.v0(bjbVar2.n0);
                        bjbVar2.x0(null, true);
                        break;
                    default:
                        bjbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        i58Var.addView(imageView, nqh.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(aje.d0(822083583, 7, -1));
        linearLayout.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, nqh.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, nqh.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new z20((byte) 12));
        i58Var.addView(linearLayout, nqh.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(aje.d0(822083583, 7, -1));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setText(ki6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: x48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                bjb bjbVar2 = bjbVar;
                switch (b32) {
                    case 0:
                        if (!bjbVar2.h1) {
                            if (!bjbVar2.a2) {
                                if (!bjbVar2.o0) {
                                    Runnable runnable = bjbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bjbVar2.m0(true);
                                break;
                            }
                        } else {
                            bjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        t58 t58Var2 = bjbVar2.s0;
                        if (t58Var2 != null && (t58Var2.getCurrentBrush() instanceof m21)) {
                            t58Var2.b();
                            bjbVar2.O0.setSelectedIndex(1);
                            bjbVar2.s((n21) n21.a.get(0));
                            break;
                        } else {
                            bjbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        t58 t58Var3 = bjbVar2.s0;
                        d4f d4fVar2 = bjbVar2.h0;
                        if (d4fVar2.a()) {
                            if (t58Var3 != null && (t58Var3.getCurrentBrush() instanceof m21)) {
                                t58Var3.b();
                                bjbVar2.O0.setSelectedIndex(1);
                                bjbVar2.s((n21) n21.a.get(0));
                            }
                            if (t58Var3 != null) {
                                t58Var3.a();
                            }
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            bjbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n74 n74Var = bjbVar2.n0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (bjbVar2.a2) {
                            bjbVar2.m0(false);
                        }
                        bjbVar2.v0(bjbVar2.n0);
                        bjbVar2.x0(null, true);
                        break;
                    default:
                        bjbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        i58Var.addView(textView2, nqh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(aje.d0(822083583, 7, -1));
        textView3.setText(ki6.M0(2131752024, null));
        textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 16.0f);
        final byte b4 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: x48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                bjb bjbVar2 = bjbVar;
                switch (b32) {
                    case 0:
                        if (!bjbVar2.h1) {
                            if (!bjbVar2.a2) {
                                if (!bjbVar2.o0) {
                                    Runnable runnable = bjbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bjbVar2.m0(true);
                                break;
                            }
                        } else {
                            bjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        t58 t58Var2 = bjbVar2.s0;
                        if (t58Var2 != null && (t58Var2.getCurrentBrush() instanceof m21)) {
                            t58Var2.b();
                            bjbVar2.O0.setSelectedIndex(1);
                            bjbVar2.s((n21) n21.a.get(0));
                            break;
                        } else {
                            bjbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        t58 t58Var3 = bjbVar2.s0;
                        d4f d4fVar2 = bjbVar2.h0;
                        if (d4fVar2.a()) {
                            if (t58Var3 != null && (t58Var3.getCurrentBrush() instanceof m21)) {
                                t58Var3.b();
                                bjbVar2.O0.setSelectedIndex(1);
                                bjbVar2.s((n21) n21.a.get(0));
                            }
                            if (t58Var3 != null) {
                                t58Var3.a();
                            }
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            bjbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n74 n74Var = bjbVar2.n0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (bjbVar2.a2) {
                            bjbVar2.m0(false);
                        }
                        bjbVar2.v0(bjbVar2.n0);
                        bjbVar2.x0(null, true);
                        break;
                    default:
                        bjbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        i58Var.addView(textView3, nqh.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(aje.d0(822083583, 7, -1));
        textView4.setText(ki6.M0(2131751277, null));
        textView4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 16.0f);
        final byte b5 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: x48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                bjb bjbVar2 = bjbVar;
                switch (b32) {
                    case 0:
                        if (!bjbVar2.h1) {
                            if (!bjbVar2.a2) {
                                if (!bjbVar2.o0) {
                                    Runnable runnable = bjbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bjbVar2.m0(true);
                                break;
                            }
                        } else {
                            bjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        t58 t58Var2 = bjbVar2.s0;
                        if (t58Var2 != null && (t58Var2.getCurrentBrush() instanceof m21)) {
                            t58Var2.b();
                            bjbVar2.O0.setSelectedIndex(1);
                            bjbVar2.s((n21) n21.a.get(0));
                            break;
                        } else {
                            bjbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        t58 t58Var3 = bjbVar2.s0;
                        d4f d4fVar2 = bjbVar2.h0;
                        if (d4fVar2.a()) {
                            if (t58Var3 != null && (t58Var3.getCurrentBrush() instanceof m21)) {
                                t58Var3.b();
                                bjbVar2.O0.setSelectedIndex(1);
                                bjbVar2.s((n21) n21.a.get(0));
                            }
                            if (t58Var3 != null) {
                                t58Var3.a();
                            }
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            bjbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n74 n74Var = bjbVar2.n0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (bjbVar2.a2) {
                            bjbVar2.m0(false);
                        }
                        bjbVar2.v0(bjbVar2.n0);
                        bjbVar2.x0(null, true);
                        break;
                    default:
                        bjbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        i58Var.addView(textView4, nqh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        h58 h58Var = new h58(bjbVar, context, e);
        this.x0 = h58Var;
        h58Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), 0);
        h58Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(h58Var, nqh.e(-1, yv7.o1, 80));
        j48 j48Var = new j48(context, (kgbVar == null || kgbVar.v() || kgbVar.u || tn0Var == null) ? false : true);
        this.O0 = j48Var;
        j48Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        j48Var.setDelegate(this);
        j48Var.setSelectedIndex(1);
        h58Var.addView(j48Var, nqh.c(48.0f, -1));
        g48 g48Var = new g48(context);
        this.P0 = g48Var;
        g48Var.setPadding(nm.M(16.0f), 0, nm.M(8.0f), 0);
        g48Var.setVisibility(8);
        g48Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: y48
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                bjb bjbVar2 = bjbVar;
                switch (b7) {
                    case 0:
                        nob nobVar3 = bjbVar2.g1;
                        bjbVar2.z0(nobVar3);
                        nf8.e(i5).j(nobVar3.c);
                        break;
                    default:
                        bjbVar2.P0.setTypeface(nf8.e(i5).j);
                        break;
                }
            }
        });
        g48Var.setAlignment(nf8.e(i).g);
        h58Var.addView(g48Var, nqh.c(48.0f, -1));
        i58 i58Var2 = new i58(bjbVar, context);
        this.y0 = i58Var2;
        addView(i58Var2, nqh.c(-1.0f, -1));
        r48 r48Var = new r48(context);
        this.Q0 = r48Var;
        r48Var.setVisibility(8);
        r48Var.setOnItemClickListener(new dl4(bjbVar, (byte) 17));
        g48Var.setTypefaceListView(r48Var);
        i58Var2.addView(r48Var, nqh.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(aje.u0(aje.A8, hr5Var));
        j58 j58Var = new j58(bjbVar, context);
        this.c1 = j58Var;
        j58Var.setVisibility(8);
        j58Var.setColorPalette(nf8.e(i));
        j58Var.setColorListener(new px(bjbVar, (byte) 11));
        h58Var.addView(j58Var, nqh.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        x38 x38Var = new x38(context);
        this.e0 = x38Var;
        x38Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        x38Var.setBackground(aje.d0(1090519039, 1, -1));
        h58Var.addView(x38Var, nqh.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        x38Var.setOnClickListener(new View.OnClickListener() { // from class: x48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                bjb bjbVar2 = bjbVar;
                switch (b32) {
                    case 0:
                        if (!bjbVar2.h1) {
                            if (!bjbVar2.a2) {
                                if (!bjbVar2.o0) {
                                    Runnable runnable = bjbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bjbVar2.m0(true);
                                break;
                            }
                        } else {
                            bjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        t58 t58Var2 = bjbVar2.s0;
                        if (t58Var2 != null && (t58Var2.getCurrentBrush() instanceof m21)) {
                            t58Var2.b();
                            bjbVar2.O0.setSelectedIndex(1);
                            bjbVar2.s((n21) n21.a.get(0));
                            break;
                        } else {
                            bjbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        t58 t58Var3 = bjbVar2.s0;
                        d4f d4fVar2 = bjbVar2.h0;
                        if (d4fVar2.a()) {
                            if (t58Var3 != null && (t58Var3.getCurrentBrush() instanceof m21)) {
                                t58Var3.b();
                                bjbVar2.O0.setSelectedIndex(1);
                                bjbVar2.s((n21) n21.a.get(0));
                            }
                            if (t58Var3 != null) {
                                t58Var3.a();
                            }
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            bjbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n74 n74Var = bjbVar2.n0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (bjbVar2.a2) {
                            bjbVar2.m0(false);
                        }
                        bjbVar2.v0(bjbVar2.n0);
                        bjbVar2.x0(null, true);
                        break;
                    default:
                        bjbVar2.x0(null, true);
                        break;
                }
            }
        });
        b48 b48Var = new b48(context);
        this.f0 = b48Var;
        b48Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        b48Var.setBackground(aje.d0(1090519039, 1, -1));
        b48Var.setOnClickListener(new k35(bjbVar, context, e, (byte) 12));
        h58Var.addView(b48Var, nqh.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        b68 b68Var = new b68(context);
        this.H0 = b68Var;
        nob nobVar3 = nobVar;
        b68Var.setColorSwatch(nobVar3);
        b68Var.setRenderView(t58Var);
        b68Var.setValueOverride(ae3Var);
        nobVar3.c = ae3Var.get();
        final byte b8 = 0;
        b68Var.setOnUpdate(new Runnable() { // from class: y48
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                bjb bjbVar2 = bjbVar;
                switch (b72) {
                    case 0:
                        nob nobVar32 = bjbVar2.g1;
                        bjbVar2.z0(nobVar32);
                        nf8.e(i5).j(nobVar32.c);
                        break;
                    default:
                        bjbVar2.P0.setTypeface(nf8.e(i5).j);
                        break;
                }
            }
        });
        addView(b68Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, nqh.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(2.0f));
        y0(nobVar3, null, false);
        s((n21) n21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = nm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), nm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new k58(bjbVar, wjbVar, new aa5((Object) bjbVar, (Object) wjbVar, (byte) 20));
        v04.B1 = 1;
    }

    public static void A0(tge tgeVar, int i) {
        tgeVar.setAlign(i);
        int i2 = 2;
        tgeVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = ki6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        tgeVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.C0 == 2 ? this.P0 : this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private uua getPaintingSize() {
        uua uuaVar = this.l0;
        if (uuaVar != null) {
            return uuaVar;
        }
        uua uuaVar2 = new uua(1080.0f, 1920.0f);
        this.l0 = uuaVar2;
        return uuaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    return "video/webm".equals(document.mime_type) || "video/mp4".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            u58 u58Var = this.v0;
            if (i >= u58Var.getChildCount()) {
                return;
            }
            View childAt = u58Var.getChildAt(i);
            if (childAt instanceof xbb) {
                ImageReceiver imageReceiver = ((xbb) childAt).C0;
                pa9 x = imageReceiver.x();
                rn l = imageReceiver.l();
                boolean z2 = !z;
                imageReceiver.y0 = z2;
                imageReceiver.x0 = z2;
                if (x != null) {
                    if (z) {
                        x.stop();
                    } else {
                        x.start();
                    }
                } else if (l != null) {
                    l.H = z;
                    if (z) {
                        l.x(false);
                        l.stop();
                    } else {
                        l.start();
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        nob nobVar = this.g1;
        int i2 = nobVar.a;
        nobVar.a = i;
        y0(nobVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new po(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        n74 n74Var = this.n0;
        if (n74Var instanceof tge) {
            ((tge) n74Var).setType(i);
        }
        nf8 e = nf8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(n74 n74Var) {
        boolean z = n74Var instanceof ae1;
        b68 b68Var = this.H0;
        if (z) {
            b68Var.b(0.3f, 1.1f);
        } else {
            b68Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.A0 = f7Var;
        final byte b = 0;
        f7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, nqh.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(ki6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = aje.c6;
        hr5 hr5Var = this.m1;
        cke.R(textView2, aje.d0(aje.u0(i, hr5Var), 7, -1), null, cke.M(i), hr5Var);
        this.L0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.L0.setTextColor(-1);
        final byte b2 = 1;
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(nm.o());
        this.L0.setSingleLine();
        final byte b3 = 2;
        this.L0.setOnClickListener(new View.OnClickListener(this) { // from class: t48
            public final /* synthetic */ y58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                y58 y58Var = this.b;
                switch (b4) {
                    case 0:
                        y58Var.t0();
                        break;
                    case 1:
                        y58Var.L0(2);
                        if (!(y58Var.n0 instanceof tge)) {
                            y58Var.V1 = true;
                            y58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!y58Var.o0) {
                            y58Var.L0(0);
                            break;
                        } else {
                            y58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.L0, nqh.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(ki6.M0(2131746841, null).toUpperCase());
        cke.R(this.M0, aje.d0(aje.u0(i, hr5Var), 7, -1), null, cke.M(i), hr5Var);
        this.M0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: t48
            public final /* synthetic */ y58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                y58 y58Var = this.b;
                switch (b4) {
                    case 0:
                        y58Var.t0();
                        break;
                    case 1:
                        y58Var.L0(2);
                        if (!(y58Var.n0 instanceof tge)) {
                            y58Var.V1 = true;
                            y58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!y58Var.o0) {
                            y58Var.L0(0);
                            break;
                        } else {
                            y58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(nm.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, nqh.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(ki6.M0(2131746840, null).toUpperCase());
        cke.R(this.N0, aje.d0(aje.u0(i, hr5Var), 7, -1), null, cke.M(i), hr5Var);
        this.N0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(nm.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: t48
            public final /* synthetic */ y58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                y58 y58Var = this.b;
                switch (b4) {
                    case 0:
                        y58Var.t0();
                        break;
                    case 1:
                        y58Var.L0(2);
                        if (!(y58Var.n0 instanceof tge)) {
                            y58Var.V1 = true;
                            y58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!y58Var.o0) {
                            y58Var.L0(0);
                            break;
                        } else {
                            y58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.N0, nqh.p(0, -2, 1.0f, 16));
    }

    @Override // l74
    public final void A(n74 n74Var) {
        I0(false);
        G0(n74Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, u58] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        baf bafVar;
        float f;
        n74 n74Var;
        n74 n74Var2;
        kz3[] kz3VarArr;
        n74 n74Var3;
        ArrayList arrayList = this.w1;
        if (arrayList == null) {
            return;
        }
        kgb kgbVar = this.v1;
        this.v1 = null;
        this.w1 = null;
        int size = arrayList.size();
        boolean z = false;
        ae1 ae1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.v0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            baf bafVar2 = (baf) arrayList.get(i2);
            byte b = bafVar2.a;
            if (b == 11) {
                if (ae1Var != null) {
                    ae1Var.u(bafVar2.V, bafVar2.W, bafVar2.j, bafVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    ae1 Y = Y();
                    Y.setType(bafVar2.b);
                    Y.setTypeface(bafVar2.n);
                    Y.setBaseFontSize(bafVar2.m);
                    A0(Y, bafVar2.p);
                    nob swatch = Y.getSwatch();
                    swatch.a = bafVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(bafVar2.V, bafVar2.W, bafVar2.j, bafVar2.X);
                    f = 1.0f;
                    i = i2;
                    ae1Var = Y;
                    n74Var3 = Y;
                    bafVar = bafVar2;
                    n74Var = n74Var3;
                }
            } else if (b == 0) {
                r58 e0 = e0(bafVar2.C, bafVar2.B);
                if ((bafVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = bafVar2.q;
                layoutParams.height = bafVar2.r;
                f = 1.0f;
                i = i2;
                n74Var3 = e0;
                bafVar = bafVar2;
                n74Var = n74Var3;
            } else {
                if (b == 1) {
                    tge f0 = f0(z);
                    f0.setType(bafVar2.b);
                    f0.setTypeface(bafVar2.n);
                    f0.setBaseFontSize(bafVar2.m);
                    SpannableString spannableString = new SpannableString(bafVar2.j);
                    ArrayList arrayList2 = bafVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        aaf aafVar = (aaf) r3.get(r6);
                        Object obj = r3;
                        nn nnVar = new nn(aafVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = aafVar.offset;
                        spannableString.setSpan(nnVar, i3, aafVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = nz3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (kz3VarArr = (kz3[]) ((Spanned) m).getSpans(0, m.length(), kz3.class)) != null) {
                        for (kz3 kz3Var : kz3VarArr) {
                            kz3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, bafVar2.p);
                    nob swatch2 = f0.getSwatch();
                    swatch2.a = bafVar2.l;
                    f0.setSwatch(swatch2);
                    n74Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        ei8 b0 = b0(bafVar2.j, false);
                        b0.M0 = bafVar2.u;
                        b0.G0 = false;
                        if ((bafVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((bafVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = bafVar2.q;
                        layoutParams2.height = bafVar2.r;
                        n74Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = kgbVar.v;
                        boolean z2 = kgbVar.K;
                        this.V1 = true;
                        f = 1.0f;
                        bafVar = bafVar2;
                        n74 q58Var = new q58(this, getContext(), V(), arrayList3, this.K1, z2, this.L1);
                        q58Var.setDelegate(this);
                        r15.addView(q58Var);
                        W();
                        if (bafVar.q > 0 && bafVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = q58Var.getLayoutParams();
                            layoutParams3.width = bafVar.q;
                            layoutParams3.height = bafVar.r;
                        }
                        n74Var = q58Var;
                    } else {
                        bafVar = bafVar2;
                        f = 1.0f;
                        if (b == 3) {
                            pk6 a0 = a0(bafVar.O, bafVar.N);
                            int i4 = bafVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(bafVar.b);
                            n74Var = a0;
                        } else {
                            if (b == 8) {
                                kuf kufVar = bafVar.P;
                                if (kufVar != null) {
                                    nuf g0 = g0(kufVar);
                                    int i5 = bafVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(bafVar.b);
                                    n74Var = g0;
                                }
                            } else if (b == 7) {
                                nd6 Z = Z(bafVar.a0);
                                cd6 cd6Var = Z.v0;
                                int i6 = bafVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = cd6Var.e();
                                int i7 = cd6Var.h;
                                int i8 = cd6Var.f;
                                if (e) {
                                    cd6Var.setPreviewType(bafVar.b);
                                }
                                byte b2 = bafVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    cd6Var.d();
                                    bafVar.q = ((int) Math.ceil(cd6Var.e0)) + i8 + i8;
                                    bafVar.r = ((int) Math.ceil(cd6Var.f0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.y1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    n74Var = Z;
                                }
                            } else if (b == 4) {
                                hc9 c0 = c0(false);
                                c0.s(id9.e(bafVar.N.reaction), false);
                                if (bafVar.N.flipped) {
                                    c0.r(false);
                                }
                                n74Var = c0;
                                if (bafVar.N.dark) {
                                    c0.q(false);
                                    n74Var = c0;
                                }
                            } else if (b == 5 && kgbVar.o0 != null) {
                                by9 d0 = d0(kgbVar.p0, false);
                                xjb xjbVar = ((bjb) this).k2;
                                mjb mjbVar = xjbVar.b1;
                                if (mjbVar != null) {
                                    mjbVar.x = d0;
                                    ccf ccfVar = mjbVar.y;
                                    if (ccfVar != null) {
                                        ccfVar.z0(d0.z0);
                                    }
                                }
                                njb njbVar = xjbVar.g1;
                                if (njbVar != null) {
                                    njbVar.setHasRoundVideo(true);
                                }
                                n74Var = d0;
                                if ((bafVar.b & 2) != 0) {
                                    boolean z3 = !d0.w0;
                                    d0.w0 = z3;
                                    d0.x0.g(z3, true);
                                    d0.invalidate();
                                    n74Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                bafVar = bafVar2;
                f = 1.0f;
                n74Var = n74Var2;
            }
            n74Var.setX((bafVar.c * this.x1) - (((f - bafVar.v) * bafVar.q) / 2.0f));
            n74Var.setY((bafVar.d * this.y1) - (((f - bafVar.v) * bafVar.r) / 2.0f));
            n74Var.setPosition(new PointF((bafVar.q / 2.0f) + n74Var.getX(), (bafVar.r / 2.0f) + n74Var.getY()));
            n74Var.setScale(bafVar.v);
            n74Var.setRotation((float) (((-bafVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            xxa xxaVar = this.i1;
            if (xxaVar != null) {
                xxaVar.d();
            }
            xxa xxaVar2 = new xxa(new op4(z ? 0.0f : 1000.0f));
            this.i1 = xxaVar2;
            yxa yxaVar = new yxa();
            yxaVar.i = z ? 1000.0f : 0.0f;
            yxaVar.b(1250.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            byte b = 0;
            final boolean[] zArr = {this.u1.c() || this.d2 > 0};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new fw3() { // from class: u48
                @Override // fw3
                public final void a(xxa xxaVar3, float f, float f2) {
                    float f3;
                    y58 y58Var = y58.this;
                    h58 h58Var = y58Var.x0;
                    float f4 = f / 1000.0f;
                    y58Var.j1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(y58Var.j1, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(y58Var.j1, 0.25f) / 0.25f));
                    j58 j58Var = y58Var.c1;
                    float f6 = y58Var.j1;
                    boolean z2 = z;
                    j58Var.K1(z2, f6);
                    b48 b48Var = y58Var.f0;
                    b48Var.setProgress(y58Var.j1);
                    x38 x38Var = y58Var.e0;
                    x38Var.setProgress(y58Var.j1);
                    y58Var.A0.setTranslationY(nm.M(32.0f) * y58Var.j1);
                    AnimatorSet animatorSet = y58Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = y58Var.j1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        b48Var.setAlpha(nm.V1(f8, f3, f7));
                        x38Var.setAlpha(nm.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        h58Var.setTranslationY(translationY - ((nm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    h58Var.invalidate();
                    if (viewGroup == y58Var.P0) {
                        y58Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new v48(this, z, b));
            this.i1.h();
            if (z) {
                j58 j58Var = this.c1;
                j58Var.setVisibility(0);
                j58Var.setSelectedColorIndex(nf8.e(this.l1).d());
            }
        }
    }

    @Override // e48
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        g48 g48Var = this.P0;
        k58 k58Var = this.u1;
        byte b = 1;
        if (i == 1) {
            t54 t54Var = this.Z1;
            boolean z = t54Var != null && t54Var.getVisibility() == 0;
            t54 t54Var2 = this.Z1;
            wjb wjbVar = this.s1;
            if (t54Var2 != null && t54Var2.g1 != b6f.w0) {
                wjbVar.removeView(t54Var2);
                t54Var2 = null;
                this.Z1 = null;
            }
            if (t54Var2 == null) {
                t54 t54Var3 = new t54(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = t54Var3;
                t54Var3.z2 = false;
                t54Var3.Y0 = true;
                t54Var3.setVisibility(8);
                if (nm.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new s58(this));
                wjbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            t54 t54Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (nm.S1()) {
                    this.f2 = nm.M(150.0f);
                } else {
                    this.f2 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = wjbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            t54Var4.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1()) {
                n74 n74Var = this.n0;
                if (n74Var instanceof tge) {
                    nm.x1(((tge) n74Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            k58Var.a();
            requestLayout();
            m02 emojiButton = g48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(k02.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new s48(this, b));
                    ofFloat.addListener(new n58(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(ib.w);
                    ofFloat.start();
                }
            }
        } else {
            m02 emojiButton2 = g48Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(k02.e, true);
            }
            t54 t54Var5 = this.Z1;
            if (t54Var5 != null) {
                this.a2 = false;
                if (nm.D || nm.E) {
                    t54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                k58Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(nd6 nd6Var) {
        zgb zgbVar = new zgb(getContext(), this.m1, this.M1, new aa5((Object) this, (Object) nd6Var, (byte) 22));
        if (nd6Var != null) {
            bd6 bd6Var = nd6Var.z0;
            zgbVar.W1 = true;
            px3 px3Var = zgbVar.T1;
            px3 px3Var2 = zgbVar.S1;
            if (bd6Var != null) {
                zgbVar.a2 = bd6Var.d;
                zgbVar.b2 = false;
                px3Var2.setText(bd6Var.c);
                px3Var.setText(bd6Var.b);
                zgbVar.g2 = !TextUtils.isEmpty(bd6Var.b);
                zgbVar.h2 = bd6Var.f;
                zgbVar.i2 = bd6Var.e;
            } else {
                px3Var2.setText("");
                px3Var.setText("");
                zgbVar.h2 = true;
                zgbVar.i2 = false;
            }
            String M0 = ki6.M0(2131744091, null);
            v61 v61Var = zgbVar.V1;
            v61Var.i(M0, false, true);
            va4 va4Var = zgbVar.R1;
            if (va4Var != null) {
                va4Var.O(false);
            }
            v61Var.setEnabled(zgbVar.W0(px3Var2.getText().toString()));
            zgbVar.W1 = false;
        }
        zgbVar.setOnDismissListener(new g58(this, (byte) 1));
        zgbVar.show();
        s0(true);
    }

    public final void F0(pk6 pk6Var, w7f w7fVar) {
        TLRPC.MessageMedia messageMedia;
        t0c t0cVar;
        v22 v22Var = new v22(getContext(), new p58(this, w7fVar), false, true, false, this.m1);
        v22Var.g3 = new dm5((byte) 24);
        s12 s12Var = v22Var.E2;
        if (pk6Var != null && (messageMedia = pk6Var.z0) != null && (t0cVar = messageMedia.geo) != null) {
            v22Var.C4 = new double[]{t0cVar.lat, t0cVar._long};
            v22Var.S0 = true;
            s12Var.setVisibility(8);
        } else if (this.A1) {
            v22Var.A4 = this.C1;
            v22Var.B4 = this.B1;
            v22Var.S0 = true;
            s12Var.setVisibility(8);
        } else {
            v22Var.S0 = true;
            s12Var.setVisibility(8);
        }
        v22Var.setOnDismissListener(new g58(this, (byte) 0));
        v22Var.v0();
        v22Var.show();
    }

    public final void G0(n74 n74Var) {
        byte b = 1;
        if (n74Var instanceof ha7) {
            m8 m8Var = this.n1;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            this.n1.d(true);
            return;
        }
        int[] iArr = this.Y1;
        n74Var.getLocationInWindow(iArr);
        float scaleX = n74Var.getScaleX() * n74Var.getWidth();
        u58 u58Var = this.v0;
        float scaleX2 = u58Var.getScaleX() * scaleX;
        float scaleY = u58Var.getScaleY() * n74Var.getScaleY() * n74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new z48(this, n74Var, b), this, 51, i, i2 - nm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, y58 y58Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.n1;
        if (m8Var != null && m8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            x58 x58Var = new x58(this, getContext());
            this.o1 = x58Var;
            x58Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new b7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new b58(this));
            this.o1.setShownFromBottom(true);
        }
        x58 x58Var2 = this.o1;
        x58Var2.d0 = z;
        x58Var2.d();
        runnable.run();
        if (this.n1 == null) {
            m8 m8Var2 = new m8(this.o1, -2, -2);
            this.n1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new y6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(nm.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(10000.0f), TLObject.FLAG_31));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(y58Var, i, measuredWidth, measuredHeight);
        m8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        x58 x58Var3 = this.o1;
        if (z) {
            x58Var3.setBackgroundDrawable(new wn0(new xn0(this.K1, x58Var3, 5, false), measuredWidth, measuredHeight, mutate, nm.O(8.3f)));
        } else {
            x58Var3.setBackgroundDrawable(mutate);
            this.o1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                byte b = 0;
                if (!z) {
                    this.G1 = null;
                    if (this.F1.getReactionsWindow() != null) {
                        this.F1.getReactionsWindow().e();
                    }
                    this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new n58(this, b)).start();
                    return;
                }
                this.F1.k();
                this.F1.setVisibility(0);
                this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                this.F1.getParent().bringChildToFront(this.F1);
                this.J1 = true;
                this.s1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H1, z ? 1.0f : 0.0f);
                this.F1.setTransitionProgress(this.H1);
                ofFloat.addUpdateListener(new s48(this, (byte) 2));
                ofFloat.addListener(new vl4(this, z, (byte) 16));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(h63.g);
                ofFloat.start();
            }
        }
    }

    @Override // ava, zua
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.a1 != z) {
            this.a1 = z;
            xxa xxaVar = this.b1;
            if (xxaVar != null) {
                xxaVar.d();
            }
            xxa xxaVar2 = new xxa(new op4(z ? 0.0f : 1000.0f));
            this.b1 = xxaVar2;
            yxa yxaVar = new yxa();
            yxaVar.i = z ? 1000.0f : 0.0f;
            yxaVar.b(1250.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            if (z) {
                r48 r48Var = this.Q0;
                r48Var.setAlpha(0.0f);
                r48Var.setVisibility(0);
            }
            this.b1.b(new j30(this, (byte) 8));
            this.b1.a(new v48(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(n74 n74Var) {
        float f;
        float f2;
        nu6 nu6Var = this.j0;
        float f3 = nu6Var != null ? 200.0f / nu6Var.c : 200.0f;
        float f4 = 0.2f;
        if (n74Var != null) {
            PointF position = n74Var.getPosition();
            float min = Math.min(n74Var.getHeight(), n74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = nu6Var != null ? 100.0f / nu6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                u58 u58Var = this.v0;
                if (i2 >= u58Var.getChildCount()) {
                    break;
                }
                View childAt = u58Var.getChildAt(i2);
                if (!(childAt instanceof n74) || (childAt instanceof ha7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((n74) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    public final void L0(int i) {
        if (this.C0 == i || this.D0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.C0;
        ViewGroup viewGroup = this.P0;
        ViewGroup viewGroup2 = this.O0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.D0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.l1;
        nf8 e = nf8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = nf8.e(i3).c();
        nob nobVar = this.g1;
        nobVar.a = c;
        this.P1 = i != 2;
        y0(nobVar, null, false);
        this.P1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.F0 = duration;
        duration.setInterpolator(h63.f);
        this.F0.addUpdateListener(new tl(this, viewGroup3, viewGroup4, (byte) 3));
        this.F0.addListener(new mr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.F0.start();
    }

    public final void M0() {
        k58 k58Var = this.u1;
        g48 g48Var = this.P0;
        if (g48Var != null) {
            if (k58Var.c()) {
                g48Var.a(R.drawable.input_smile);
            } else if (this.a2) {
                g48Var.a(R.drawable.input_keyboard);
            } else {
                g48Var.a(R.drawable.msg_add);
            }
        }
        boolean z = k58Var.c() || this.a2;
        boolean z2 = !z;
        nm.T3(1.0f, this.U0, z2, false);
        nm.T3(1.0f, this.R0, z2, false);
        nm.T3(1.0f, this.W0, z, false);
        nm.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        n74 n74Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        k58 k58Var = this.u1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!k58Var.c() || k58Var.d) && this.d2 <= 0) || (n74Var = this.n0) == null) ? 0.0f : view.getScaleY() * (-(n74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(h63.h);
        this.O1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.n0 instanceof tge) {
            k58 k58Var = this.u1;
            if ((k58Var.c() || this.d2 > 0) && !k58Var.d) {
                z = true;
                View view = this.B0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new a6f(this, z, (byte) 29)).start();
            }
        }
        z = false;
        View view2 = this.B0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new a6f(this, z, (byte) 29)).start();
    }

    @Override // yua
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > nm.M(50.0f) && this.b2 && !nm.E && !nm.S1()) {
            if (z) {
                this.g2 = i;
                gj7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                gj7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        k58 k58Var = this.u1;
        if (z4) {
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + (z ? this.g2 : this.f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = nm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                k58Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        n74 n74Var = this.n0;
        if (n74Var instanceof tge) {
            z2 = ((tge) n74Var).getEditText().isFocused() && k58Var.c();
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            k58Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new wu7(this, view, (byte) 13)).start();
    }

    public final PointF V() {
        u58 u58Var = this.v0;
        int measuredWidth = u58Var.getMeasuredWidth();
        int measuredHeight = u58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.C1;
        u58 u58Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i >= u58Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = u58Var.getChildAt(i);
                boolean z3 = childAt instanceof tge;
                int i2 = this.l1;
                if (z3) {
                    CharSequence text = ((tge) childAt).getText();
                    if (text instanceof Spanned) {
                        for (nn nnVar : (nn[]) ((Spanned) text).getSpans(0, text.length(), nn.class)) {
                            TLRPC.Document document = nnVar.document;
                            if (document == null) {
                                document = cn.e(i2, nnVar.getDocumentId());
                            }
                            if (document != null) {
                                cn.g(i2).e(document);
                            }
                            og4.I(i2);
                            if (kgb.u(document, og4.M(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof xbb) {
                    TLRPC.Document sticker = ((xbb) childAt).getSticker();
                    og4.I(i2);
                    if (kgb.u(sticker, og4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof by9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < u58Var.getChildCount(); i3++) {
            View childAt2 = u58Var.getChildAt(i3);
            if (childAt2 instanceof n74) {
                ((n74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        cke.X(textView, aje.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final ae1 Y() {
        uua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        ae1 ae1Var = new ae1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new nob(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        a58 a58Var = new a58(this, (byte) 2);
        ae1Var.B0 = (int) (0.5f * f);
        ae1Var.C0 = (int) (f * 2.0f);
        ae1Var.D0 = a58Var;
        final byte b = 1;
        ae1Var.E0 = true;
        ae1Var.setStickyX(2);
        ae1Var.setDelegate(this);
        ae1Var.setMaxWidth(this.x1 - nm.M(32.0f));
        ae1Var.setTypeface(nf8.e(this.l1).j);
        ae1Var.setType(3);
        vd1 vd1Var = this.Q1;
        if (vd1Var != null) {
            vd1Var.b(ae1Var);
        } else {
            final p77 p77Var = this.S1;
            Objects.requireNonNull(p77Var);
            final byte b2 = 0;
            ae1Var.setPositionProvider(new e58(p77Var, b2));
            ae1Var.setOnEditing(new d8f() { // from class: f58
                @Override // d8f
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            p77Var.m(((Boolean) obj).booleanValue());
                            break;
                        default:
                            p77Var.K0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            ae1Var.setOnSeek(new d8f() { // from class: f58
                @Override // d8f
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            p77Var.m(((Boolean) obj).booleanValue());
                            break;
                        default:
                            p77Var.K0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.v0.addView(ae1Var, nqh.c(-2.0f, -2));
        A0(ae1Var, 1);
        W();
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            ae1Var.j(1.0f / nu6Var.c);
            ae1Var.f(-(nu6Var.k + nu6Var.d));
        }
        return ae1Var;
    }

    public final nd6 Z(bd6 bd6Var) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        u58 u58Var = this.v0;
        float measuredWidth = u58Var.getMeasuredWidth() <= 0 ? this.x1 : u58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - nm.M(58.0f);
        nd6 nd6Var = new nd6(getContext(), K0, this.l1, bd6Var, measuredWidth / 360.0f, M);
        if (K0.x == u58Var.getMeasuredWidth() / 2.0f) {
            nd6Var.setStickyX(2);
        }
        if (K0.y == u58Var.getMeasuredHeight() / 2.0f) {
            nd6Var.setStickyY(2);
        }
        nob nobVar = this.g1;
        if (nobVar != null && (i = nobVar.a) != -47814) {
            nd6Var.setColor(i);
        }
        nd6Var.setDelegate(this);
        nd6Var.setMaxWidth(M);
        u58Var.addView(nd6Var, nqh.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            nd6Var.j(1.0f / nu6Var.c);
            nd6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return nd6Var;
    }

    @Override // i48, e48
    public final void a() {
        C0(true);
    }

    public final pk6 a0(TLRPC.MessageMedia messageMedia, uac uacVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        u58 u58Var = this.v0;
        float measuredWidth = u58Var.getMeasuredWidth() <= 0 ? this.x1 : u58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - nm.M(58.0f);
        pk6 pk6Var = new pk6(getContext(), K0, this.l1, messageMedia, uacVar, measuredWidth / 240.0f, M);
        if (K0.x == u58Var.getMeasuredWidth() / 2.0f) {
            pk6Var.setStickyX(2);
        }
        if (K0.y == u58Var.getMeasuredHeight() / 2.0f) {
            pk6Var.setStickyY(2);
        }
        nob nobVar = this.g1;
        if (nobVar != null && (i = nobVar.a) != -47814) {
            pk6Var.setColor(i);
        }
        pk6Var.setDelegate(this);
        pk6Var.setMaxWidth(M);
        u58Var.addView(pk6Var, nqh.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            pk6Var.j(1.0f / nu6Var.c);
            pk6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return pk6Var;
    }

    @Override // zua, tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A8));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.d5));
        hashSet.add(Integer.valueOf(aje.l5));
        hashSet.add(Integer.valueOf(aje.tf));
        hashSet.add(Integer.valueOf(aje.wf));
        hashSet.add(Integer.valueOf(aje.zf));
        hashSet.add(Integer.valueOf(aje.Df));
        hashSet.add(Integer.valueOf(aje.yf));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.vi));
        hashSet.add(Integer.valueOf(aje.oi));
        hashSet.add(Integer.valueOf(aje.ni));
        hashSet.add(Integer.valueOf(aje.pi));
        hashSet.add(Integer.valueOf(aje.qi));
        hashSet.add(Integer.valueOf(aje.vf));
        hashSet.add(Integer.valueOf(aje.uf));
        hashSet.add(Integer.valueOf(aje.U6));
    }

    @Override // e48
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final ei8 b0(String str, boolean z) {
        float f;
        uua uuaVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            tg4.g(e, true);
            f = 1.0f;
        }
        u58 u58Var = this.v0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.x1, u58Var.getMeasuredWidth()) * 0.5d);
            uuaVar = new uua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, u58Var.getMeasuredHeight()) * 0.5d);
            uuaVar = new uua(f * floor2, floor2);
        }
        uua uuaVar2 = uuaVar;
        Pair P0 = nm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = uuaVar2.a;
            uuaVar2.a = uuaVar2.b;
            uuaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        ei8 ei8Var = new ei8(context, V, uuaVar2, str, intValue);
        ei8Var.setDelegate(this);
        u58Var.addView(ei8Var);
        W();
        return ei8Var;
    }

    @Override // e48
    public final void c(int i) {
        n74 n74Var = this.n0;
        if (n74Var instanceof tge) {
            A0((tge) n74Var, i);
            nf8 e = nf8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final hc9 c0(boolean z) {
        String str;
        uua uuaVar = new uua(nm.M(106.0f), nm.M(106.0f));
        PointF V = V();
        u58 u58Var = this.v0;
        if (u58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < u58Var.getChildCount(); i++) {
                    View childAt = u58Var.getChildAt(i);
                    if (srh.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < nm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (u58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (u58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, u58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, u58Var.getMeasuredHeight(), 0.0f);
            }
        }
        hc9 hc9Var = new hc9(getContext(), V);
        hc9Var.w0 = new eib(hc9Var);
        hc9Var.x0 = new eib(hc9Var);
        hc9Var.y0 = new ec9(hc9Var);
        hc9Var.z0 = new ec9(hc9Var);
        sn snVar = new sn(hc9Var);
        hc9Var.B0 = snVar;
        sn snVar2 = new sn(hc9Var);
        hc9Var.C0 = snVar2;
        hc9Var.E0 = 1.0f;
        hc9Var.v0 = uuaVar;
        snVar2.f(true, 1.0f);
        snVar.f(true, 1.0f);
        ArrayList arrayList = sy6.e0(b6f.w0).h;
        ec9 ec9Var = hc9Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                str = ((dqb) arrayList.get(0)).reaction;
                break;
            }
            if (((dqb) arrayList.get(i2)).title.equals("Red Heart")) {
                str = ((dqb) arrayList.get(i2)).reaction;
                break;
            }
            i2++;
        }
        id9 c = id9.c(str);
        hc9Var.A0 = c;
        ec9Var.e(c);
        hc9Var.k();
        hc9Var.setDelegate(this);
        u58Var.addView(hc9Var);
        W();
        if (z) {
            u0(hc9Var);
            w0(hc9Var);
        }
        return hc9Var;
    }

    public final by9 d0(String str, boolean z) {
        this.V1 = true;
        this.X1 = true;
        h0();
        u58 u58Var = this.v0;
        int measuredWidth = u58Var.getMeasuredWidth();
        u58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        uua uuaVar = new uua(floor, floor);
        by9 by9Var = new by9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - nm.M(16.0f), (uuaVar.b / 2.0f) + nm.M(72.0f)), uuaVar, str);
        by9Var.setDelegate(this);
        u58Var.addView(by9Var);
        W();
        byte b = 0;
        if (z) {
            u0(by9Var);
            post(new c58(this, by9Var, b));
        }
        this.X1 = false;
        return by9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nu6 nu6Var;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (nu6Var = this.j0) != null) {
            canvas.save();
            r1 = this.r0 ? 0 : nm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = nu6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nu6Var.e)) / nu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nu6Var.f)) / nu6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - nm.M(48.0f))) - scaleY) / 2.0f) + nm.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final r58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            f = -(nu6Var.k + nu6Var.d);
            f2 = 0.75f / nu6Var.c;
        } else {
            f = 0.0f;
        }
        s56 s56Var = new s56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        r58 r58Var = new r58(context, s56Var.a, s56Var.c, s56Var.b, new uua(floor, floor), document, obj);
        boolean O4 = xa7.O4(document);
        ImageReceiver imageReceiver = r58Var.C0;
        if (O4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        r58Var.setDelegate(this);
        this.v0.addView(r58Var);
        W();
        return r58Var;
    }

    public final tge f0(boolean z) {
        uua paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        tge tgeVar = new tge(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        a58 a58Var = new a58(this, (byte) 0);
        tgeVar.B0 = (int) (0.5f * f);
        tgeVar.C0 = (int) (f * 2.0f);
        tgeVar.D0 = a58Var;
        float f2 = K0.x;
        u58 u58Var = this.v0;
        if (f2 == u58Var.getMeasuredWidth() / 2.0f) {
            tgeVar.setStickyX(2);
        }
        if (K0.y == u58Var.getMeasuredHeight() / 2.0f) {
            tgeVar.setStickyY(2);
        }
        tgeVar.setDelegate(this);
        tgeVar.setMaxWidth(this.x1 - nm.M(32.0f));
        int i = this.l1;
        tgeVar.setTypeface(nf8.e(i).j);
        tgeVar.setType(nf8.e(i).h);
        u58Var.addView(tgeVar, nqh.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            tgeVar.j(1.0f / nu6Var.c);
            tgeVar.f(-(nu6Var.k + nu6Var.d));
        }
        if (z) {
            u0(tgeVar);
            tgeVar.q();
            x0(tgeVar, false);
            tgeVar.getFocusedView().requestFocus();
            nm.J3(tgeVar.getFocusedView());
            this.o0 = true;
            int i2 = nf8.e(i).g;
            g48 g48Var = this.P0;
            g48Var.d(i2, true);
            g48Var.setOutlineType(nf8.e(i).h);
        }
        return tgeVar;
    }

    public final nuf g0(kuf kufVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        u58 u58Var = this.v0;
        float measuredWidth = u58Var.getMeasuredWidth() <= 0 ? this.x1 : u58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - nm.M(58.0f);
        nuf nufVar = new nuf(getContext(), K0, this.l1, kufVar, measuredWidth / 240.0f, M);
        if (K0.x == u58Var.getMeasuredWidth() / 2.0f) {
            nufVar.setStickyX(2);
        }
        if (K0.y == u58Var.getMeasuredHeight() / 2.0f) {
            nufVar.setStickyY(2);
        }
        nob nobVar = this.g1;
        if (nobVar != null && (i = nobVar.a) != -47814) {
            nufVar.setColor(i);
        }
        nufVar.setDelegate(this);
        nufVar.setMaxWidth(M);
        u58Var.addView(nufVar, nqh.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            nufVar.j(1.0f / nu6Var.c);
            nufVar.f(-(nu6Var.k + nu6Var.d));
        }
        return nufVar;
    }

    public int getAdditionalBottom() {
        return nm.M(24.0f);
    }

    public int getAdditionalTop() {
        return nm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        nu6 nu6Var = this.j0;
        if (nu6Var != null) {
            return nu6Var.d + nu6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<h3c> getMasks() {
        nn[] nnVarArr;
        u58 u58Var = this.v0;
        int childCount = u58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = u58Var.getChildAt(i);
            if (childAt instanceof xbb) {
                TLRPC.Document sticker = ((xbb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                i3c i3cVar = new i3c((byte) 0);
                i3cVar.id = sticker.id;
                i3cVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                i3cVar.file_reference = bArr;
                if (bArr == null) {
                    i3cVar.file_reference = new byte[0];
                }
                arrayList.add(i3cVar);
            } else if (childAt instanceof tge) {
                CharSequence text = ((tge) childAt).getText();
                if ((text instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) text).getSpans(0, text.length(), nn.class)) != null) {
                    for (nn nnVar : nnVarArr) {
                        if (nnVar != null) {
                            TLRPC.Document document = nnVar.document;
                            if (document == null) {
                                document = cn.e(this.l1, nnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                i3c i3cVar2 = new i3c((byte) 0);
                                i3cVar2.id = document.id;
                                i3cVar2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                i3cVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    i3cVar2.file_reference = new byte[0];
                                }
                                arrayList.add(i3cVar2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public ui9 getRenderView() {
        return this.s0;
    }

    public n74 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override // tjb
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            u58 u58Var = this.v0;
            if (i >= u58Var.getChildCount()) {
                return;
            }
            View childAt = u58Var.getChildAt(i);
            if (childAt instanceof by9) {
                byte b = 1;
                if (this.n0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(h63.h).withEndAction(new c58(this, (by9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // l74
    public final boolean i(n74 n74Var) {
        return x0(n74Var, true);
    }

    public abstract void i0();

    public final ha7 j0() {
        int i = 0;
        while (true) {
            u58 u58Var = this.v0;
            if (i >= u58Var.getChildCount()) {
                return null;
            }
            View childAt = u58Var.getChildAt(i);
            if (childAt instanceof ha7) {
                return (ha7) childAt;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, kgb kgbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        u58 u58Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        ha7 ha7Var;
        aa7 aa7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        tg2 tg2Var;
        e3b e3bVar;
        ImageReceiver imageReceiver3;
        ImageReceiver imageReceiver4;
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        float scaleX;
        boolean z9;
        boolean z10;
        float radius;
        double d;
        uac uacVar;
        vac vacVar;
        Spanned spanned;
        boolean z11;
        y58 y58Var = this;
        t58 t58Var = y58Var.s0;
        int i6 = 0;
        u58 u58Var2 = y58Var.v0;
        byte b2 = 1;
        if (z) {
            createBitmap = t58Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, u58Var2.getMeasuredWidth()), Math.max(1, u58Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                y58Var.K0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < u58Var2.getChildCount(); i++) {
                    if (u58Var2.getChildAt(i) instanceof n74) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = u58Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = u58Var2.getChildAt(i7);
                        if (childAt instanceof n74) {
                            n74 n74Var = (n74) childAt;
                            n74Var.getPosition();
                            baf bafVar = new baf();
                            if (!(n74Var instanceof ae1)) {
                                if (arrayList != null) {
                                    boolean z12 = n74Var instanceof tge;
                                    int i8 = y58Var.l1;
                                    if (z12) {
                                        bafVar.a = b2;
                                        tge tgeVar = (tge) n74Var;
                                        CharSequence text = tgeVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            u58Var = u58Var2;
                                            nn[] nnVarArr = (nn[]) spanned2.getSpans(i6, text.length(), nn.class);
                                            if (nnVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < nnVarArr.length) {
                                                    nn nnVar = nnVarArr[i9];
                                                    nn[] nnVarArr2 = nnVarArr;
                                                    TLRPC.Document document = nnVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = cn.e(i8, nnVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        cn.g(i8).e(document);
                                                    }
                                                    aaf aafVar = new aaf();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    aafVar.document_id = nnVar.getDocumentId();
                                                    aafVar.document = document;
                                                    aafVar.offset = spanned2.getSpanStart(nnVar);
                                                    aafVar.length = spanned2.getSpanEnd(nnVar) - aafVar.offset;
                                                    og4.I(i8);
                                                    aafVar.a = og4.M(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(aafVar.a).exists()) {
                                                            break;
                                                        }
                                                        og4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        aafVar.a = og4.M(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean V2 = xa7.V2(aafVar.document, z11);
                                                    if (V2 || o0(aafVar.document)) {
                                                        aafVar.c = (byte) (aafVar.c | (V2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (xa7.O4(aafVar.document)) {
                                                        aafVar.c = (byte) (aafVar.c | 8);
                                                    }
                                                    bafVar.k.add(aafVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        y58Var.K0 = y58Var.K0.multiply(valueOf).divide(y58Var.K0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    nnVarArr = nnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            u58Var = u58Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        bafVar.j = text.toString();
                                        bafVar.b = (byte) tgeVar.getType();
                                        bafVar.l = tgeVar.getSwatch().a;
                                        bafVar.m = tgeVar.getTextSize();
                                        bafVar.n = tgeVar.getTypeface();
                                        bafVar.p = tgeVar.getAlign();
                                    } else {
                                        u58Var = u58Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (n74Var instanceof xbb) {
                                            bafVar.a = (byte) 0;
                                            xbb xbbVar = (xbb) n74Var;
                                            uua baseSize = xbbVar.getBaseSize();
                                            bafVar.f = baseSize.a;
                                            bafVar.g = baseSize.b;
                                            bafVar.B = xbbVar.getSticker();
                                            bafVar.C = xbbVar.getParentObject();
                                            TLRPC.Document sticker = xbbVar.getSticker();
                                            og4.I(b6f.w0);
                                            bafVar.j = og4.M(sticker, null, true, true).getAbsolutePath();
                                            if (xa7.V2(sticker, true) || o0(sticker)) {
                                                boolean V22 = xa7.V2(sticker, true);
                                                bafVar.b = (byte) (bafVar.b | (V22 ? (byte) 1 : (byte) 4));
                                                r21 = (V22 || o0(sticker)) ? xbbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    y58Var.K0 = y58Var.K0.multiply(valueOf2).divide(y58Var.K0.gcd(valueOf2));
                                                }
                                            }
                                            if (xa7.O4(sticker)) {
                                                bafVar.l = -1;
                                                bafVar.b = (byte) (bafVar.b | 8);
                                            }
                                            if (xbbVar.y0) {
                                                bafVar.b = (byte) (bafVar.b | 2);
                                            }
                                        } else if (n74Var instanceof ei8) {
                                            ei8 ei8Var = (ei8) n74Var;
                                            bafVar.a = (byte) 2;
                                            uua baseSize2 = ei8Var.getBaseSize();
                                            bafVar.f = baseSize2.a;
                                            bafVar.g = baseSize2.b;
                                            bafVar.j = ei8Var.q(i8);
                                            bafVar.u = ei8Var.M0;
                                            if (ei8Var.y0) {
                                                bafVar.b = (byte) (bafVar.b | 2);
                                            }
                                        } else if (n74Var instanceof pk6) {
                                            pk6 pk6Var = (pk6) n74Var;
                                            hk6 hk6Var = pk6Var.v0;
                                            bafVar.a = (byte) 3;
                                            bafVar.b = (byte) pk6Var.getType();
                                            bafVar.f = hk6Var.getWidth();
                                            bafVar.g = hk6Var.getHeight();
                                            bafVar.j = hk6Var.getText();
                                            bafVar.l = pk6Var.w0 ? pk6Var.getColor() : 0;
                                            bafVar.Q = hk6Var.H;
                                            bafVar.O = pk6Var.z0;
                                            uac uacVar2 = pk6Var.A0;
                                            bafVar.N = uacVar2;
                                            uacVar2.coordinates = new wac();
                                            TLRPC.Document codeEmojiDocument = hk6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                aaf aafVar2 = new aaf();
                                                aafVar2.document_id = codeEmojiDocument.id;
                                                aafVar2.document = codeEmojiDocument;
                                                og4.I(i8);
                                                aafVar2.a = og4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean V23 = xa7.V2(aafVar2.document, true);
                                                if (V23 || o0(aafVar2.document)) {
                                                    aafVar2.c = (byte) (aafVar2.c | (V23 ? (byte) 1 : (byte) 4));
                                                }
                                                bafVar.k.add(aafVar2);
                                            }
                                        } else if (n74Var instanceof nuf) {
                                            nuf nufVar = (nuf) n74Var;
                                            hk6 hk6Var2 = nufVar.v0;
                                            bafVar.a = (byte) 8;
                                            bafVar.b = (byte) nufVar.getType();
                                            bafVar.f = hk6Var2.getWidth();
                                            bafVar.g = hk6Var2.getHeight();
                                            bafVar.j = hk6Var2.getText();
                                            bafVar.l = nufVar.w0 ? nufVar.getColor() : 0;
                                            bafVar.Q = hk6Var2.H;
                                            bafVar.P = nufVar.z0;
                                            hbc hbcVar = new hbc();
                                            hbcVar.emoji = nufVar.z0.c;
                                            hbcVar.temperature_c = Math.round(r4.d);
                                            hbcVar.color = hk6Var2.f.getColor();
                                            bafVar.N = hbcVar;
                                            hbcVar.coordinates = new wac();
                                            TLRPC.Document codeEmojiDocument2 = hk6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                aaf aafVar3 = new aaf();
                                                aafVar3.document_id = codeEmojiDocument2.id;
                                                aafVar3.document = codeEmojiDocument2;
                                                og4.I(i8);
                                                aafVar3.a = og4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean V24 = xa7.V2(aafVar3.document, true);
                                                if (V24 || o0(aafVar3.document)) {
                                                    aafVar3.c = (byte) (aafVar3.c | (V24 ? (byte) 1 : (byte) 4));
                                                }
                                                bafVar.k.add(aafVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(bafVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            bafVar.q = view.getWidth();
                                            bafVar.r = view.getHeight();
                                            bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                            bafVar.g = (view.getHeight() * scaleY) / u58Var.getMeasuredHeight();
                                            bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / u58Var.getMeasuredWidth();
                                            bafVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / u58Var.getMeasuredHeight();
                                            bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            bafVar.y = ((view.getWidth() / 2.0f) + x) / u58Var.getMeasuredWidth();
                                            bafVar.z = ((view.getHeight() / 2.0f) + y) / u58Var.getMeasuredHeight();
                                            bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                            bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                            bafVar.v = scaleX;
                                            if (n74Var instanceof ha7) {
                                                z9 = z7;
                                                if (n74Var instanceof xbb) {
                                                    float u = ((xbb) n74Var).C0.u();
                                                    float f = (bafVar.f / 2.0f) + bafVar.c;
                                                    float f2 = (bafVar.g / 2.0f) + bafVar.d;
                                                    float measuredWidth = u58Var.getMeasuredWidth() / u58Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (bafVar.f * measuredWidth) / u;
                                                        bafVar.g = f3;
                                                        bafVar.r = (int) (bafVar.q / u);
                                                        bafVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (bafVar.g / measuredWidth) * u;
                                                        bafVar.f = f4;
                                                        bafVar.q = (int) (bafVar.r * u);
                                                        bafVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    uac uacVar3 = bafVar.N;
                                                    if (uacVar3 != null && (((z10 = n74Var instanceof pk6)) || (n74Var instanceof nuf) || (n74Var instanceof nd6) || (n74Var instanceof hc9))) {
                                                        vac vacVar2 = uacVar3.coordinates;
                                                        float f5 = bafVar.c;
                                                        float f6 = bafVar.f;
                                                        vacVar2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        vacVar2.y = ((bafVar.g / 2.0f) + bafVar.d) * 100.0f;
                                                        if (z10) {
                                                            hk6 hk6Var3 = ((pk6) n74Var).v0;
                                                            vacVar2.w = g59.u((hk6Var3.M << 1) * scaleX, u58Var.getMeasuredWidth(), f6, 100.0f);
                                                            bafVar.N.coordinates.h = g59.u((hk6Var3.N << 1) * scaleY, u58Var.getMeasuredHeight(), bafVar.g, 100.0f);
                                                        } else if (n74Var instanceof nuf) {
                                                            hk6 hk6Var4 = ((nuf) n74Var).v0;
                                                            vacVar2.w = g59.u((hk6Var4.M << 1) * scaleX, u58Var.getMeasuredWidth(), f6, 100.0f);
                                                            bafVar.N.coordinates.h = g59.u((hk6Var4.N << 1) * scaleY, u58Var.getMeasuredHeight(), bafVar.g, 100.0f);
                                                        } else if (n74Var instanceof nd6) {
                                                            cd6 cd6Var = ((nd6) n74Var).v0;
                                                            vacVar2.w = g59.u((cd6Var.f << 1) * scaleX, u58Var.getMeasuredWidth(), f6, 100.0f);
                                                            bafVar.N.coordinates.h = g59.u((cd6Var.h << 1) * scaleY, u58Var.getMeasuredHeight(), bafVar.g, 100.0f);
                                                        } else if (n74Var instanceof hc9) {
                                                            hc9 hc9Var = (hc9) n74Var;
                                                            float padding = ((hc9Var.getPadding() << 1) * scaleX) / u58Var.getMeasuredWidth();
                                                            float padding2 = ((hc9Var.getPadding() << 1) * scaleX) / u58Var.getMeasuredHeight();
                                                            vac vacVar3 = bafVar.N.coordinates;
                                                            vacVar3.w = (bafVar.f - padding) * 100.0f;
                                                            vacVar3.h = (bafVar.g - padding2) * 100.0f;
                                                        }
                                                        bafVar.N.coordinates.rotation = ((-bafVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((pk6) n74Var).v0.getRadius();
                                                        } else if (n74Var instanceof nuf) {
                                                            radius = ((nuf) n74Var).v0.getRadius();
                                                        } else if (n74Var instanceof nd6) {
                                                            radius = ((nd6) n74Var).v0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                ha7 ha7Var2 = (ha7) n74Var;
                                                ba7 ba7Var = ha7Var2.w0;
                                                aa7 aa7Var2 = ha7Var2.v0;
                                                RectF rectF = nm.P;
                                                z9 = z7;
                                                double r = ha7Var2.r(rectF);
                                                rectF.offset(aa7Var2.getX(), aa7Var2.getY());
                                                rectF.offset(ba7Var.getX(), ba7Var.getY());
                                                bafVar.N.coordinates.x = (((rectF.centerX() * scaleX) + emb.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / u58Var.getMeasuredWidth()) * 100.0f;
                                                bafVar.N.coordinates.y = (((rectF.centerY() * scaleY) + emb.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / u58Var.getMeasuredHeight()) * 100.0f;
                                                bafVar.N.coordinates.w = ((rectF.width() * scaleX) / u58Var.getMeasuredWidth()) * 100.0f;
                                                bafVar.N.coordinates.h = ((rectF.height() * scaleY) / u58Var.getMeasuredHeight()) * 100.0f;
                                                bafVar.N.coordinates.rotation = ((-bafVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            uacVar = bafVar.N;
                                            if (uacVar != null && (vacVar = uacVar.coordinates) != null && d > 0.0d) {
                                                vacVar.flags |= 1;
                                                vacVar.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (n74Var instanceof nd6) {
                                                nd6 nd6Var = (nd6) n74Var;
                                                cd6 cd6Var2 = nd6Var.v0;
                                                bafVar.a = (byte) 7;
                                                if (cd6Var2.e()) {
                                                    bafVar.b = (byte) cd6Var2.getPreviewType();
                                                } else {
                                                    bafVar.b = (byte) nd6Var.getType();
                                                }
                                                bafVar.f = cd6Var2.getWidth();
                                                bafVar.g = cd6Var2.getHeight();
                                                bafVar.l = nd6Var.y0 ? nd6Var.getColor() : 0;
                                                bafVar.Q = cd6Var2.e;
                                                bafVar.a0 = nd6Var.z0;
                                                boolean z13 = cd6Var2.V;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = cd6Var2.a0;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        xt5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.U, false);
                                                    }
                                                    bd6 bd6Var = bafVar.a0;
                                                    bd6Var.a |= 4;
                                                    bd6Var.i = cd6Var2.getPhotoSide();
                                                }
                                                fbc fbcVar = new fbc();
                                                bafVar.N = fbcVar;
                                                bd6 bd6Var2 = nd6Var.z0;
                                                if (bd6Var2 != null) {
                                                    j2d j2dVar = bd6Var2.d;
                                                    fbcVar.url = (j2dVar == null || TextUtils.isEmpty(j2dVar.url)) ? nd6Var.z0.c : nd6Var.z0.d.url;
                                                    bafVar.N.coordinates = new wac();
                                                }
                                            } else {
                                                if (n74Var instanceof hc9) {
                                                    hc9 hc9Var2 = (hc9) n74Var;
                                                    bafVar.a = (byte) 4;
                                                    ebc ebcVar = new ebc();
                                                    bafVar.N = ebcVar;
                                                    id9 currentReaction = hc9Var2.getCurrentReaction();
                                                    if (currentReaction.f != null) {
                                                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                                                        tL_reactionEmoji.emoticon = currentReaction.f;
                                                        tL_reactionCustomEmoji = tL_reactionEmoji;
                                                    } else {
                                                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                                                        tL_reactionCustomEmoji2.document_id = currentReaction.g;
                                                        tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                                                    }
                                                    ebcVar.reaction = tL_reactionCustomEmoji;
                                                    bafVar.N.dark = hc9Var2.w0.a == 1;
                                                    uac uacVar4 = bafVar.N;
                                                    uacVar4.flipped = hc9Var2.D0;
                                                    uacVar4.coordinates = new wac();
                                                } else if (n74Var instanceof by9) {
                                                    by9 by9Var = (by9) n74Var;
                                                    uua baseSize3 = by9Var.getBaseSize();
                                                    bafVar.f = baseSize3.a;
                                                    bafVar.g = baseSize3.b;
                                                    bafVar.a = (byte) 5;
                                                    if (kgbVar != null) {
                                                        bafVar.j = kgbVar.o0.getAbsolutePath();
                                                        bafVar.R = kgbVar.r0;
                                                        long j = kgbVar.q0;
                                                        bafVar.U = j;
                                                        float f7 = j;
                                                        bafVar.S = (long) (kgbVar.s0 * f7);
                                                        bafVar.T = (long) (kgbVar.t0 * f7);
                                                    }
                                                    bafVar.b = (byte) 4;
                                                    if (by9Var.w0) {
                                                        bafVar.b = (byte) 6;
                                                    }
                                                } else if (n74Var instanceof ha7) {
                                                    ha7 ha7Var3 = (ha7) n74Var;
                                                    aa7 aa7Var3 = ha7Var3.v0;
                                                    ArrayList arrayList3 = ha7Var3.x0;
                                                    ba7 ba7Var2 = ha7Var3.w0;
                                                    bafVar.a = (byte) 6;
                                                    int width = ha7Var3.getWidth();
                                                    bafVar.q = width;
                                                    bafVar.f = width;
                                                    int height = ha7Var3.getHeight();
                                                    bafVar.r = height;
                                                    bafVar.g = height;
                                                    xa7 xa7Var = arrayList3.size() > 0 ? (xa7) arrayList3.get(0) : null;
                                                    if (xa7Var != null && (message = xa7Var.k) != null) {
                                                        ibc ibcVar = message.action;
                                                        if (ibcVar instanceof gec) {
                                                            TL_stars.StarGift starGift = ((gec) ibcVar).gift;
                                                            dbc dbcVar = new dbc();
                                                            bafVar.N = dbcVar;
                                                            dbcVar.slug = starGift.slug;
                                                            dbcVar.coordinates = new wac();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= ba7Var2.getChildCount()) {
                                                                    tg2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = ba7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof tg2) {
                                                                    tg2Var = (tg2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (tg2Var == null || (e3bVar = tg2Var.H0) == null || (imageReceiver3 = e3bVar.d) == null) {
                                                                ha7Var = ha7Var3;
                                                                aa7Var = aa7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (kgbVar != null) {
                                                                        Matrix matrix = kgbVar.n0;
                                                                        if (kgbVar.K) {
                                                                            matrix.reset();
                                                                            if (ba7Var2.getChildCount() == 1) {
                                                                                view3 = ba7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof od2 ? ((od2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.Q0 / Math.max(1, kgbVar.k0), imageReceiver2.R0 / Math.max(1, kgbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((kgbVar.k0 * max) / 2.0f), imageReceiver2.r() - ((kgbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(aa7Var.getX(), aa7Var.getY());
                                                                                matrix.postTranslate(ba7Var2.getX(), ba7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(ha7Var.getScaleX(), ha7Var.getScaleY(), ha7Var.getPivotX(), ha7Var.getPivotY());
                                                                                matrix.postRotate(ha7Var.getRotation(), ha7Var.getPivotX(), ha7Var.getPivotY());
                                                                                matrix.postTranslate(ha7Var.getX(), ha7Var.getY());
                                                                                matrix.postScale(1.0f / u58Var.getWidth(), 1.0f / u58Var.getHeight());
                                                                                matrix.postScale(kgbVar.i0, kgbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(bafVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                bafVar.q = view.getWidth();
                                                                bafVar.r = view.getHeight();
                                                                bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                                                bafVar.g = (view.getHeight() * scaleY2) / u58Var.getMeasuredHeight();
                                                                bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / u58Var.getMeasuredWidth();
                                                                bafVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / u58Var.getMeasuredHeight();
                                                                bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                bafVar.y = ((view.getWidth() / 2.0f) + x2) / u58Var.getMeasuredWidth();
                                                                bafVar.z = ((view.getHeight() / 2.0f) + y2) / u58Var.getMeasuredHeight();
                                                                bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                                                bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                                                bafVar.v = scaleX;
                                                                if (n74Var instanceof ha7) {
                                                                }
                                                                uacVar = bafVar.N;
                                                                if (uacVar != null) {
                                                                    vacVar.flags |= 1;
                                                                    vacVar.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.t0(false, false);
                                                                tpc tpcVar = (tpc) o5b.i(starGift.attributes, tpc.class);
                                                                if (tpcVar != null) {
                                                                    float M = nm.M(110.0f);
                                                                    float q = imageReceiver3.q() + tg2Var.getX() + ba7Var2.getX() + tg2Var.C0;
                                                                    float r2 = imageReceiver3.r() + tg2Var.getY() + ba7Var2.getY() + tg2Var.D0;
                                                                    baf bafVar2 = new baf();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    bafVar2.a = (byte) 0;
                                                                    bafVar2.f = M;
                                                                    bafVar2.g = M;
                                                                    TLRPC.Document document2 = tpcVar.document;
                                                                    bafVar2.B = document2;
                                                                    bafVar2.C = starGift;
                                                                    og4.I(b6f.w0);
                                                                    bafVar2.j = og4.N(document2, true).getAbsolutePath();
                                                                    if (xa7.V2(document2, true) || o0(document2)) {
                                                                        boolean V25 = xa7.V2(document2, true);
                                                                        bafVar2.b = (byte) (bafVar2.b | (V25 ? (byte) 1 : (byte) 4));
                                                                        pa9 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (V25 || o0(document2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            y58Var.K0 = y58Var.K0.multiply(valueOf3).divide(y58Var.K0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    bafVar2.q = i15;
                                                                    bafVar2.r = i15;
                                                                    bafVar2.f = (M * scaleX2) / u58Var.getMeasuredWidth();
                                                                    bafVar2.g = (M * scaleY3) / u58Var.getMeasuredHeight();
                                                                    bafVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    bafVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float x5 = emb.x(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    ha7Var = ha7Var3;
                                                                    aa7Var = aa7Var3;
                                                                    view = childAt;
                                                                    double d2 = x5;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x6 = emb.x(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    bafVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x6)) + bafVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x6) + (Math.sin(rotation) * d2) + bafVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + bafVar2.c;
                                                                    bafVar2.c = f9;
                                                                    bafVar2.d = (f8 * scaleY3) + cos;
                                                                    bafVar2.c = f9 / u58Var.getMeasuredWidth();
                                                                    bafVar2.d /= u58Var.getMeasuredHeight();
                                                                    bafVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    bafVar2.v = scaleX2;
                                                                    arrayList.add(bafVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    ha7Var = ha7Var3;
                                                                    aa7Var = aa7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(bafVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                bafVar.q = view.getWidth();
                                                                bafVar.r = view.getHeight();
                                                                bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                                                bafVar.g = (view.getHeight() * scaleY22) / u58Var.getMeasuredHeight();
                                                                bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / u58Var.getMeasuredWidth();
                                                                bafVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / u58Var.getMeasuredHeight();
                                                                bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                bafVar.y = ((view.getWidth() / 2.0f) + x22) / u58Var.getMeasuredWidth();
                                                                bafVar.z = ((view.getHeight() / 2.0f) + y22) / u58Var.getMeasuredHeight();
                                                                bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                                                bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                                                bafVar.v = scaleX;
                                                                if (n74Var instanceof ha7) {
                                                                }
                                                                uacVar = bafVar.N;
                                                                if (uacVar != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    ha7Var = ha7Var3;
                                                    aa7Var = aa7Var3;
                                                    view = childAt;
                                                    if (xa7Var != null) {
                                                        yac yacVar = new yac();
                                                        bafVar.N = yacVar;
                                                        yacVar.coordinates = new wac();
                                                        ((yac) bafVar.N).channel = gj7.w1(i8).j1(-kgb.p(xa7Var));
                                                        yac yacVar2 = (yac) bafVar.N;
                                                        Boolean C = kgb.C(xa7Var);
                                                        yacVar2.msg_id = C == null ? 0 : C.booleanValue() ? xa7Var.k.fwd_from.channel_post : xa7Var.j1();
                                                    } else {
                                                        yac yacVar3 = new yac();
                                                        bafVar.N = yacVar3;
                                                        yacVar3.coordinates = new wac();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(bafVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    bafVar.q = view.getWidth();
                                                    bafVar.r = view.getHeight();
                                                    bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                                    bafVar.g = (view.getHeight() * scaleY222) / u58Var.getMeasuredHeight();
                                                    bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / u58Var.getMeasuredWidth();
                                                    bafVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / u58Var.getMeasuredHeight();
                                                    bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    bafVar.y = ((view.getWidth() / 2.0f) + x222) / u58Var.getMeasuredWidth();
                                                    bafVar.z = ((view.getHeight() / 2.0f) + y222) / u58Var.getMeasuredHeight();
                                                    bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                                    bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                                    bafVar.v = scaleX;
                                                    if (n74Var instanceof ha7) {
                                                    }
                                                    uacVar = bafVar.N;
                                                    if (uacVar != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(bafVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                bafVar.q = view.getWidth();
                                                bafVar.r = view.getHeight();
                                                bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                                bafVar.g = (view.getHeight() * scaleY2222) / u58Var.getMeasuredHeight();
                                                bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / u58Var.getMeasuredWidth();
                                                bafVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / u58Var.getMeasuredHeight();
                                                bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                bafVar.y = ((view.getWidth() / 2.0f) + x2222) / u58Var.getMeasuredWidth();
                                                bafVar.z = ((view.getHeight() / 2.0f) + y2222) / u58Var.getMeasuredHeight();
                                                bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                                bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                                bafVar.v = scaleX;
                                                if (n74Var instanceof ha7) {
                                                }
                                                uacVar = bafVar.N;
                                                if (uacVar != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            y58Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            u58Var2 = u58Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(bafVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    bafVar.q = view.getWidth();
                                    bafVar.r = view.getHeight();
                                    bafVar.f = (view.getWidth() * scaleX) / u58Var.getMeasuredWidth();
                                    bafVar.g = (view.getHeight() * scaleY22222) / u58Var.getMeasuredHeight();
                                    bafVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / u58Var.getMeasuredWidth();
                                    bafVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / u58Var.getMeasuredHeight();
                                    bafVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    bafVar.y = ((view.getWidth() / 2.0f) + x22222) / u58Var.getMeasuredWidth();
                                    bafVar.z = ((view.getHeight() / 2.0f) + y22222) / u58Var.getMeasuredHeight();
                                    bafVar.w = bafVar.q / u58Var.getMeasuredWidth();
                                    bafVar.x = bafVar.r / u58Var.getMeasuredHeight();
                                    bafVar.v = scaleX;
                                    if (n74Var instanceof ha7) {
                                    }
                                    uacVar = bafVar.N;
                                    if (uacVar != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    u58Var = u58Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && bafVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / u58Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(bafVar.c * u58Var.getMeasuredWidth(), bafVar.d * u58Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((bafVar.f / 2.0f) / view.getScaleX()) * u58Var.getMeasuredWidth(), ((bafVar.g / 2.0f) / view.getScaleY()) * u58Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof tge) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof ha7) {
                                                    ha7 ha7Var4 = (ha7) view2;
                                                    ba7 ba7Var3 = ha7Var4.w0;
                                                    boolean z14 = true;
                                                    ha7Var4.z0 = true;
                                                    int i17 = 0;
                                                    while (i17 < ba7Var3.getChildCount()) {
                                                        View childAt3 = ba7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof od2) {
                                                            ((od2) childAt3).rd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    ha7Var4.z0 = false;
                                                    int i18 = 0;
                                                    while (i18 < ba7Var3.getChildCount()) {
                                                        View childAt4 = ba7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof od2) {
                                                            ((od2) childAt4).rd = z15;
                                                        }
                                                        i18++;
                                                        z15 = false;
                                                    }
                                                } else {
                                                    view2.draw(canvas3);
                                                }
                                            } else {
                                                int scaleX3 = (int) (view2.getScaleX() * view2.getWidth());
                                                int scaleY4 = (int) (view2.getScaleY() * view2.getHeight());
                                                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                                Bitmap a = d13.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    tg4.f(e);
                                                }
                                                a.recycle();
                                            }
                                            canvas3.restore();
                                        }
                                        i16++;
                                        canvas2 = canvas;
                                        view = view2;
                                    }
                                    if (imageReceiver != null) {
                                        b = 1;
                                        i3 = 0;
                                        imageReceiver.t0(true, false);
                                        i7 = i5 + 1;
                                        y58Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        u58Var2 = u58Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                y58Var = this;
                                b2 = b;
                                i6 = i3;
                                u58Var2 = u58Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((ae1) n74Var).y(u58Var2.getMeasuredWidth(), u58Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        u58Var = u58Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        y58Var = this;
                        b2 = b;
                        i6 = i3;
                        u58Var2 = u58Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = t58Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        y58Var.K0 = BigInteger.ONE;
        i2 = 0;
        while (i < u58Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.h0.a() || this.V1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.a2) {
            D0(0);
        }
        if (z) {
            t54 t54Var = this.Z1;
            if (t54Var == null || t54Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
            ofFloat.addUpdateListener(new s48(this, b));
            this.c2 = true;
            ofFloat.addListener(new n58(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(ib.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        t54 t54Var;
        if (!this.a2 && (t54Var = this.Z1) != null && t54Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override // l74
    public final boolean o() {
        return !(this.n0 instanceof ha7);
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        vd1 vd1Var = this.Q1;
        if (vd1Var != null) {
            vd1Var.f(null);
            wd1 wd1Var = vd1Var.c;
            if (wd1Var != null) {
                wd1Var.e();
                vd1Var.c = null;
            }
            vd1Var.a.m(false);
        }
        this.S1.m(false);
        vc9 vc9Var = this.F1;
        if (vc9Var != null) {
            nm.F2(vc9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qd1 qd1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = nm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        n74 n74Var = this.n0;
        if (n74Var != null) {
            n74Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        vd1 vd1Var = this.Q1;
        if (vd1Var != null && (qd1Var = vd1Var.e) != null) {
            qd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        i58 i58Var = this.w0;
        i58Var.setPadding(i58Var.getPaddingLeft(), nm.M(12.0f), i58Var.getPaddingRight(), i58Var.getPaddingBottom());
        measureChild(i58Var, i, i2);
        this.k0 = false;
        if (nm.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (nm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // l74
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(nf8 nf8Var, Integer num) {
        nf8Var.h(num.intValue(), true);
        nf8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(nf8Var.d());
        this.z1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() == null || this.F1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.F1.b();
            return true;
        }
        if (this.h1) {
            C0(false);
            return true;
        }
        if (this.a2) {
            m0(true);
            return true;
        }
        if (!this.o0) {
            return false;
        }
        if (!this.q0) {
            x0(null, true);
            return true;
        }
        this.q0 = false;
        this.u1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override // i48
    public final void s(n21 n21Var) {
        boolean z = n21Var instanceof h21;
        b68 b68Var = this.H0;
        if (z || (n21Var instanceof j21)) {
            b68Var.b(0.4f, 1.75f);
        } else {
            b68Var.b(0.05f, 1.0f);
        }
        b68Var.setDrawCenter(!(n21Var instanceof m21));
        t58 t58Var = this.s0;
        if (t58Var.getCurrentBrush() instanceof m21) {
            this.G0 = true;
        }
        t58Var.setBrush(n21Var);
        nob nobVar = this.g1;
        int i = nobVar.a;
        nobVar.a = nf8.e(this.l1).c();
        nobVar.c = this.I0.get();
        y0(nobVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(tn0 tn0Var) {
        this.K1 = tn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            u58 u58Var = this.v0;
            if (i >= u58Var.getChildCount()) {
                return;
            }
            View childAt = u58Var.getChildAt(i);
            if (childAt instanceof xbb) {
                ImageReceiver imageReceiver = ((xbb) childAt).C0;
                pa9 x = imageReceiver.x();
                imageReceiver.l();
                if (x != null) {
                    x.J(Math.round(((j % x.n()) / x.n()) * x.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override // e48
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            n74 n74Var = this.n0;
            if (n74Var instanceof tge) {
                this.u1.e = true;
                nm.J3(((tge) n74Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new yt6((Object) this, (byte) 11), 350L);
        o58 o58Var = new o58(this, getContext(), this.m1, i);
        this.U1 = o58Var;
        wjb wjbVar = this.s1;
        Objects.requireNonNull(wjbVar);
        o58Var.v1 = new iz4((Object) wjbVar, (byte) 28);
        boolean[] zArr = {true};
        o58Var.setOnDismissListener(new c56(this, zArr, i, (byte) 1));
        o58Var.x1 = new b58(this);
        o58Var.F0(new q(this, zArr, o58Var, (byte) 2));
        o58Var.show();
        s0(true);
    }

    @Override // l74
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = ((y - view2.getPivotY()) / view2.getScaleY()) + view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = pivotY;
    }

    public final void u0(n74 n74Var) {
        this.h0.b(n74Var.getUUID(), new z48(this, n74Var, (byte) 0));
    }

    @Override // zua, tie
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override // l74
    public final int[] v(n74 n74Var) {
        int i = (int) n74Var.getPosition().x;
        int[] iArr = this.Y1;
        iArr[0] = i;
        iArr[1] = (int) n74Var.getPosition().y;
        return iArr;
    }

    public final void v0(n74 n74Var) {
        n74 n74Var2 = this.n0;
        if (n74Var == n74Var2 && n74Var2 != null) {
            n74Var2.l(n74Var2.r0, false);
            x0(null, true);
            if (n74Var instanceof tge) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(n74Var);
        W();
        if (n74Var != null) {
            UUID uuid = n74Var.getUUID();
            d4f d4fVar = this.h0;
            d4fVar.b.remove(uuid);
            d4fVar.c.remove(uuid);
            nm.h3(new dwe(d4fVar, (byte) 8));
        }
        b68 b68Var = this.H0;
        ae3 ae3Var = this.I0;
        b68Var.setValueOverride(ae3Var);
        b68Var.setShowPreview(true);
        float f = ae3Var.get();
        nob nobVar = this.g1;
        nobVar.c = f;
        y0(nobVar, null, false);
        if (this.X1 || !(n74Var instanceof by9)) {
            return;
        }
        xjb xjbVar = ((bjb) this).k2;
        mjb mjbVar = xjbVar.b1;
        if (mjbVar != null) {
            mjbVar.s(null, null, true);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            bjbVar.h0();
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            njbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = xjbVar.O1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = xjbVar.O1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(xjbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                xjbVar.O1.p0 = null;
            }
        }
    }

    @Override // i48
    public final nf8 w() {
        return nf8.e(this.l1);
    }

    public final void w0(n74 n74Var) {
        x0(n74Var, true);
    }

    public final boolean x0(n74 n74Var, boolean z) {
        boolean z2;
        qne qneVar;
        qne qneVar2;
        vc9 vc9Var;
        int i;
        boolean z3 = n74Var instanceof tge;
        byte b = 2;
        if (z3 && ((i = this.D0) != -1 ? i != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            tge tgeVar = (tge) n74Var;
            int gravity = tgeVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            g48 g48Var = this.P0;
            g48Var.setAlignment(i2);
            p48 typeface = tgeVar.getTypeface();
            if (typeface != null) {
                g48Var.setTypeface(typeface.a);
            }
            g48Var.e(tgeVar.getType(), true);
            this.y0.invalidate();
        }
        n74 n74Var2 = this.n0;
        if (n74Var2 == null) {
            z2 = false;
        } else {
            if (n74Var2 == n74Var) {
                if (!n74Var.i0) {
                    if (n74Var instanceof pk6) {
                        pk6 pk6Var = (pk6) n74Var;
                        pk6Var.setType((pk6Var.getType() + 1) % pk6Var.getTypesCount());
                        return true;
                    }
                    if (n74Var instanceof nuf) {
                        nuf nufVar = (nuf) n74Var;
                        nufVar.setType((nufVar.getType() + 1) % nufVar.getTypesCount());
                        return true;
                    }
                    if (n74Var instanceof nd6) {
                        nd6 nd6Var = (nd6) n74Var;
                        cd6 cd6Var = nd6Var.v0;
                        if (cd6Var.e()) {
                            cd6Var.setPreviewType(cd6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        nd6Var.setType(nd6Var.getNextType());
                        return true;
                    }
                    if (!this.o0) {
                        if (n74Var instanceof tge) {
                            this.q0 = true;
                            i0();
                            return true;
                        }
                        if (!(n74Var instanceof hc9)) {
                            G0(n74Var2);
                            return true;
                        }
                        hc9 hc9Var = (hc9) n74Var;
                        if (this.I1 && this.G1 == n74Var) {
                            hc9Var.q(true);
                            return true;
                        }
                        hc9 hc9Var2 = this.G1;
                        if (hc9Var2 != null && hc9Var2 != hc9Var && (vc9Var = this.F1) != null) {
                            vc9Var.animate().alpha(0.0f).setListener(new l58(vc9Var, r2));
                            this.F1 = null;
                            this.I1 = false;
                            this.H1 = 0.0f;
                        }
                        if (this.F1 == null) {
                            vc9 vc9Var2 = new vc9(2, this.l1, new gw0(new x73(), b), getContext(), LaunchActivity.R());
                            this.F1 = vc9Var2;
                            xn0 xn0Var = new xn0(this.K1, vc9Var2, 0, false);
                            this.F1.setPadding(0, nm.M(22.0f), 0, nm.M(22.0f));
                            this.s1.addView(this.F1, nqh.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(ro2.p(-16777216, yv7.E1));
                            this.F1.setDelegate(new m58(this, xn0Var, paint));
                            this.F1.m(null, null, true);
                        }
                        this.F1.setFragment(LaunchActivity.R());
                        this.G1 = hc9Var;
                        I0(true);
                        return true;
                    }
                    if (n74Var2 instanceof tge) {
                        nm.J3(((tge) n74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            n74Var2.l(n74Var2.r0, false);
            n74 n74Var3 = this.n0;
            if (n74Var3 instanceof tge) {
                ((tge) n74Var3).r();
                if (!z3) {
                    this.o0 = false;
                    nm.x1(((tge) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((n74Var3 instanceof by9) && (qneVar2 = ((bjb) this).k2.d1) != null) {
                qneVar2.r(false);
            }
            z2 = true;
        }
        n74 n74Var4 = this.n0;
        this.n0 = n74Var;
        if ((n74Var4 instanceof tge) && TextUtils.isEmpty(((tge) n74Var4).getText()) && !(n74Var4 instanceof ae1)) {
            v0(n74Var4);
        }
        n74 n74Var5 = this.n0;
        if (n74Var4 != n74Var5 && (n74Var5 instanceof by9) && (qneVar = ((bjb) this).k2.d1) != null) {
            qneVar.r(true);
        }
        n74 n74Var6 = this.n0;
        ae3 ae3Var = this.I0;
        nob nobVar = this.g1;
        b68 b68Var = this.H0;
        if (n74Var6 != null) {
            i58 i58Var = this.u0;
            n74Var6.r0 = i58Var;
            n74Var6.l(i58Var, true);
            n74 n74Var7 = this.n0;
            if (n74Var7 instanceof tge) {
                tge tgeVar2 = (tge) n74Var7;
                tgeVar2.getSwatch().c = nobVar.c;
                tgeVar2.E0 = false;
                z0(tgeVar2.getSwatch());
                float f = (int) (this.l0.a / 9.0f);
                setTextWeightRange(tgeVar2);
                b68Var.setValueOverride(new h56(tgeVar2, f, z4 ? (byte) 1 : (byte) 0));
                b68Var.setShowPreview(false);
            } else {
                b68Var.setValueOverride(ae3Var);
                b68Var.setShowPreview(true);
                nobVar.c = ae3Var.get();
                y0(nobVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            b68Var.setValueOverride(ae3Var);
            b68Var.setShowPreview(true);
            nobVar.c = ae3Var.get();
            y0(nobVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(nob nobVar, Integer num, boolean z) {
        nob nobVar2 = this.g1;
        if (nobVar2 != nobVar) {
            nobVar2.a = nobVar.a;
            nobVar2.b = nobVar.b;
            nobVar2.c = nobVar.c;
            int i = this.l1;
            nf8.e(i).h(nobVar.a, true);
            nf8.e(i).j(nobVar.c);
        }
        int i2 = nobVar.a;
        t58 t58Var = this.s0;
        t58Var.setColor(i2);
        t58Var.setBrushSize(nobVar.c);
        int i3 = nobVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            h58 h58Var = this.x0;
            if (h58Var != null) {
                h58Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new j64(this, num, i3, b));
            duration.start();
        }
        n74 n74Var = this.n0;
        if (n74Var instanceof tge) {
            if (this.P1) {
                return;
            }
            ((tge) n74Var).setSwatch(new nob(nobVar.b, nobVar.c, nobVar.a));
            return;
        }
        if (z) {
            if (n74Var instanceof pk6) {
                ((pk6) n74Var).setColor(nobVar.a);
                ((pk6) this.n0).setType(3);
            } else if (n74Var instanceof nuf) {
                ((nuf) n74Var).setColor(nobVar.a);
                ((nuf) this.n0).setType(3);
            } else if (n74Var instanceof nd6) {
                ((nd6) n74Var).setColor(nobVar.a);
                ((nd6) this.n0).setType(0);
            }
        }
    }

    @Override // i48
    public final void z() {
        H0(new a58(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(nob nobVar) {
        y0(nobVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
