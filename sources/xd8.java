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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class xd8 extends j6b implements gc8, hb4, cc8, h6b, pvb {
    public h7 A0;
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
    public bm9 F1;
    public boolean G0;
    public nl9 G1;
    public final ae8 H0;
    public float H1;
    public final up4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public to0 K1;
    public TextView L0;
    public final g30 L1;
    public TextView M0;
    public final ivb M1;
    public TextView N0;
    public boolean N1;
    public final hc8 O0;
    public ObjectAnimator O1;
    public final ec8 P0;
    public boolean P1;
    public final pc8 Q0;
    public final kf1 Q1;
    public final ImageView R0;
    public final bsb R1;
    public final LinearLayout S0;
    public final ei3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public nd8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public p94 Z1;
    public boolean a1;
    public boolean a2;
    public g9b b1;
    public boolean b2;
    public final id8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final ub8 e0;
    public final Paint e1;
    public boolean e2;
    public final zb8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final s0c g1;
    public int g2;
    public final huc h0;
    public boolean h1;
    public int h2;
    public final qv3 i0;
    public g9b i1;
    public boolean i2;
    public final s17 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public c6b l0;
    public final int l1;
    public boolean m0;
    public final fx5 m1;
    public jb4 n0;
    public o8 n1;
    public boolean o0;
    public wd8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final sd8 s0;
    public final rvb s1;
    public final wb t0;
    public AnimatorSet t1;
    public final hd8 u0;
    public final jd8 u1;
    public final td8 v0;
    public bsb v1;
    public final hd8 w0;
    public ArrayList w1;
    public final gd8 x0;
    public int x1;
    public final hd8 y0;
    public int y1;
    public final FrameLayout z0;
    public mr2 z1;

    public xd8(Context context, boolean z, File file, boolean z2, boolean z3, rvb rvbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, bsb bsbVar, int i3, int i4, s17 s17Var, to0 to0Var, cb3 cb3Var, g30 g30Var, ivb ivbVar) {
        super(context, activity);
        he8 he8Var;
        to0 to0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final xub xubVar = (xub) this;
        up4 up4Var = new up4((Object) xubVar, (byte) 26);
        this.I0 = up4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        s0c s0cVar = new s0c(1.0f, 0.016773745f, -1);
        this.g1 = s0cVar;
        this.k1 = new Paint(1);
        ei3 ei3Var = new ei3(xubVar);
        this.S1 = ei3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new kk7(xubVar, (byte) 4);
        setDelegate(this);
        this.K1 = to0Var;
        this.L1 = g30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = rvbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = ivbVar;
        this.l1 = i;
        if (z2 && !z3 && bsbVar != null && bsbVar.L != null && !bsbVar.v()) {
            this.R1 = bsbVar;
            File file2 = bsbVar.L;
            kf1 kf1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new kf1(file2, ei3Var) : null;
            this.Q1 = kf1Var;
            if (kf1Var != null) {
                kf1Var.d = new uc8(xubVar, (byte) 0);
            }
        }
        fx5 fx5Var = new fx5(cb3Var);
        this.m1 = fx5Var;
        this.j0 = s17Var;
        this.r0 = context instanceof BubbleActivity;
        vn8 e = vn8.e(i);
        e.i(0, true);
        s0cVar.a = e.c();
        s0cVar.c = e.i;
        qv3 qv3Var = new qv3("Paint", true);
        this.i0 = qv3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        huc hucVar = new huc();
        this.h0 = hucVar;
        hucVar.a = new xc8(xubVar, (byte) 0);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        he8 he8Var2 = new he8(getPaintingSize(), null, i2, to0Var);
        if (bsbVar == null || !bsbVar.u) {
            he8Var = he8Var2;
            to0Var2 = to0Var;
        } else {
            he8Var = he8Var2;
            to0Var2 = null;
        }
        byte b = 1;
        sd8 sd8Var = new sd8(xubVar, context, he8Var, bitmap, bitmap2, to0Var2);
        this.s0 = sd8Var;
        byte b2 = 24;
        sd8Var.setDelegate(new lo4(xubVar, b2));
        sd8Var.setUndoStore(hucVar);
        sd8Var.setQueue(qv3Var);
        sd8Var.setVisibility(4);
        wb wbVar = new wb(b2, context, xubVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        td8 td8Var = new td8(xubVar, context, new oo4((Object) xubVar, (byte) 23));
        this.v0 = td8Var;
        this.v1 = bsbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        td8Var.setVisibility(4);
        this.u0 = new hd8(xubVar, context, b);
        hd8 hd8Var = new hd8(xubVar, context, (byte) 2);
        this.w0 = hd8Var;
        hd8Var.setPadding(cn.M(4.0f), cn.M(12.0f), cn.M(4.0f), cn.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        hd8Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(hd8Var, mgf.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        final byte b3 = 1;
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: vc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                xub xubVar2 = xubVar;
                switch (b4) {
                    case 0:
                        if (!xubVar2.h1) {
                            if (!xubVar2.a2) {
                                if (!xubVar2.o0) {
                                    Runnable runnable = xubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    xubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                xubVar2.m0(true);
                                break;
                            }
                        } else {
                            xubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            xubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        break;
                    default:
                        xubVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        hd8Var.addView(imageView, mgf.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(l8c.d0(822083583, 7, -1));
        linearLayout.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131746829, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, mgf.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, mgf.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new q30((byte) 13));
        hd8Var.addView(linearLayout, mgf.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(l8c.d0(822083583, 7, -1));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setText(xo6.M0(2131746841, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 16.0f);
        final byte b4 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: vc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                xub xubVar2 = xubVar;
                switch (b42) {
                    case 0:
                        if (!xubVar2.h1) {
                            if (!xubVar2.a2) {
                                if (!xubVar2.o0) {
                                    Runnable runnable = xubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    xubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                xubVar2.m0(true);
                                break;
                            }
                        } else {
                            xubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            xubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        break;
                    default:
                        xubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        hd8Var.addView(textView2, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(l8c.d0(822083583, 7, -1));
        textView3.setText(xo6.M0(2131752024, null));
        textView3.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 16.0f);
        final byte b5 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: vc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                xub xubVar2 = xubVar;
                switch (b42) {
                    case 0:
                        if (!xubVar2.h1) {
                            if (!xubVar2.a2) {
                                if (!xubVar2.o0) {
                                    Runnable runnable = xubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    xubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                xubVar2.m0(true);
                                break;
                            }
                        } else {
                            xubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            xubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        break;
                    default:
                        xubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        hd8Var.addView(textView3, mgf.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(l8c.d0(822083583, 7, -1));
        textView4.setText(xo6.M0(2131751277, null));
        textView4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 16.0f);
        final byte b6 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: vc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b6;
                xub xubVar2 = xubVar;
                switch (b42) {
                    case 0:
                        if (!xubVar2.h1) {
                            if (!xubVar2.a2) {
                                if (!xubVar2.o0) {
                                    Runnable runnable = xubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    xubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                xubVar2.m0(true);
                                break;
                            }
                        } else {
                            xubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            xubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        break;
                    default:
                        xubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        hd8Var.addView(textView4, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        gd8 gd8Var = new gd8(xubVar, context, e);
        this.x0 = gd8Var;
        gd8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), 0);
        gd8Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(gd8Var, mgf.e(-1, j38.o1, 80));
        hc8 hc8Var = new hc8(context, (bsbVar == null || bsbVar.v() || bsbVar.u || to0Var == null) ? false : true);
        this.O0 = hc8Var;
        hc8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        hc8Var.setDelegate(this);
        hc8Var.setSelectedIndex(1);
        gd8Var.addView(hc8Var, mgf.c(48.0f, -1));
        ec8 ec8Var = new ec8(context);
        this.P0 = ec8Var;
        ec8Var.setPadding(cn.M(16.0f), 0, cn.M(8.0f), 0);
        ec8Var.setVisibility(8);
        ec8Var.setDelegate(this);
        final byte b7 = 1;
        post(new Runnable() { // from class: wc8
            @Override // java.lang.Runnable
            public final void run() {
                byte b8 = b7;
                int i5 = i;
                xub xubVar2 = xubVar;
                switch (b8) {
                    case 0:
                        s0c s0cVar2 = xubVar2.g1;
                        xubVar2.z0(s0cVar2);
                        vn8.e(i5).j(s0cVar2.c);
                        break;
                    default:
                        xubVar2.P0.setTypeface(vn8.e(i5).j);
                        break;
                }
            }
        });
        ec8Var.setAlignment(vn8.e(i).g);
        gd8Var.addView(ec8Var, mgf.c(48.0f, -1));
        hd8 hd8Var2 = new hd8(xubVar, context);
        this.y0 = hd8Var2;
        addView(hd8Var2, mgf.c(-1.0f, -1));
        pc8 pc8Var = new pc8(context);
        this.Q0 = pc8Var;
        pc8Var.setVisibility(8);
        pc8Var.setOnItemClickListener(new ep4(xubVar, (byte) 17));
        ec8Var.setTypefaceListView(pc8Var);
        hd8Var2.addView(pc8Var, mgf.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(l8c.u0(l8c.A8, fx5Var));
        id8 id8Var = new id8(xubVar, context);
        this.c1 = id8Var;
        id8Var.setVisibility(8);
        id8Var.setColorPalette(vn8.e(i));
        id8Var.setColorListener(new gy(xubVar, (byte) 11));
        gd8Var.addView(id8Var, mgf.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        ub8 ub8Var = new ub8(context);
        this.e0 = ub8Var;
        ub8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        ub8Var.setBackground(l8c.d0(1090519039, 1, -1));
        gd8Var.addView(ub8Var, mgf.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b8 = 0;
        ub8Var.setOnClickListener(new View.OnClickListener() { // from class: vc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b8;
                xub xubVar2 = xubVar;
                switch (b42) {
                    case 0:
                        if (!xubVar2.h1) {
                            if (!xubVar2.a2) {
                                if (!xubVar2.o0) {
                                    Runnable runnable = xubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    xubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                xubVar2.m0(true);
                                break;
                            }
                        } else {
                            xubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        sd8 sd8Var2 = xubVar2.s0;
                        if (sd8Var2 != null && (sd8Var2.getCurrentBrush() instanceof u31)) {
                            sd8Var2.b();
                            xubVar2.O0.setSelectedIndex(1);
                            xubVar2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            xubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        sd8 sd8Var3 = xubVar2.s0;
                        huc hucVar2 = xubVar2.h0;
                        if (hucVar2.a()) {
                            if (sd8Var3 != null && (sd8Var3.getCurrentBrush() instanceof u31)) {
                                sd8Var3.b();
                                xubVar2.O0.setSelectedIndex(1);
                                xubVar2.s((v31) v31.a.get(0));
                            }
                            if (sd8Var3 != null) {
                                sd8Var3.a();
                            }
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            xubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        jb4 jb4Var = xubVar2.n0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (xubVar2.a2) {
                            xubVar2.m0(false);
                        }
                        xubVar2.v0(xubVar2.n0);
                        xubVar2.x0(null, true);
                        break;
                    default:
                        xubVar2.x0(null, true);
                        break;
                }
            }
        });
        zb8 zb8Var = new zb8(context);
        this.f0 = zb8Var;
        zb8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        zb8Var.setBackground(l8c.d0(1090519039, 1, -1));
        zb8Var.setOnClickListener(new r75(xubVar, context, e, (byte) 12));
        gd8Var.addView(zb8Var, mgf.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        ae8 ae8Var = new ae8(context);
        this.H0 = ae8Var;
        ae8Var.setColorSwatch(s0cVar);
        ae8Var.setRenderView(sd8Var);
        ae8Var.setValueOverride(up4Var);
        s0cVar.c = up4Var.get();
        final byte b9 = 0;
        ae8Var.setOnUpdate(new Runnable() { // from class: wc8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b9;
                int i5 = i;
                xub xubVar2 = xubVar;
                switch (b82) {
                    case 0:
                        s0c s0cVar2 = xubVar2.g1;
                        xubVar2.z0(s0cVar2);
                        vn8.e(i5).j(s0cVar2.c);
                        break;
                    default:
                        xubVar2.P0.setTypeface(vn8.e(i5).j);
                        break;
                }
            }
        });
        addView(ae8Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, mgf.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(2.0f));
        y0(s0cVar, null, false);
        s((v31) v31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cn.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cn.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new jd8(xubVar, rvbVar, new je5((Object) xubVar, (Object) rvbVar, (byte) 21));
        d44.B1 = 1;
    }

    public static void A0(d6c d6cVar, int i) {
        d6cVar.setAlign(i);
        int i2 = 2;
        d6cVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = xo6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        d6cVar.getEditText().setTextAlignment(i2);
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

    private c6b getPaintingSize() {
        c6b c6bVar = this.l0;
        if (c6bVar != null) {
            return c6bVar;
        }
        c6b c6bVar2 = new c6b(1080.0f, 1920.0f);
        this.l0 = c6bVar2;
        return c6bVar2;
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
            td8 td8Var = this.v0;
            if (i >= td8Var.getChildCount()) {
                return;
            }
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof mnb) {
                ImageReceiver imageReceiver = ((mnb) childAt).C0;
                vj9 x = imageReceiver.x();
                ho l = imageReceiver.l();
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
        s0c s0cVar = this.g1;
        int i2 = s0cVar.a;
        s0cVar.a = i;
        y0(s0cVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ep(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            ((d6c) jb4Var).setType(i);
        }
        vn8 e = vn8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(jb4 jb4Var) {
        boolean z = jb4Var instanceof pf1;
        ae8 ae8Var = this.H0;
        if (z) {
            ae8Var.b(0.3f, 1.1f);
        } else {
            ae8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, mgf.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(xo6.M0(2131746839, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = l8c.c6;
        fx5 fx5Var = this.m1;
        n9c.R(textView2, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.L0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.L0.setTextColor(-1);
        final byte b2 = 1;
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(cn.o());
        this.L0.setSingleLine();
        final byte b3 = 2;
        this.L0.setOnClickListener(new View.OnClickListener(this) { // from class: rc8
            public final /* synthetic */ xd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                xd8 xd8Var = this.b;
                switch (b4) {
                    case 0:
                        xd8Var.t0();
                        break;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!xd8Var.o0) {
                            xd8Var.L0(0);
                            break;
                        } else {
                            xd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.L0, mgf.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(xo6.M0(2131746838, null).toUpperCase());
        n9c.R(this.M0, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.M0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: rc8
            public final /* synthetic */ xd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                xd8 xd8Var = this.b;
                switch (b4) {
                    case 0:
                        xd8Var.t0();
                        break;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!xd8Var.o0) {
                            xd8Var.L0(0);
                            break;
                        } else {
                            xd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(cn.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, mgf.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(xo6.M0(2131746837, null).toUpperCase());
        n9c.R(this.N0, l8c.d0(l8c.u0(i, fx5Var), 7, -1), null, n9c.M(i), fx5Var);
        this.N0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(cn.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: rc8
            public final /* synthetic */ xd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                xd8 xd8Var = this.b;
                switch (b4) {
                    case 0:
                        xd8Var.t0();
                        break;
                    case 1:
                        xd8Var.L0(2);
                        if (!(xd8Var.n0 instanceof d6c)) {
                            xd8Var.V1 = true;
                            xd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!xd8Var.o0) {
                            xd8Var.L0(0);
                            break;
                        } else {
                            xd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.N0, mgf.p(0, -2, 1.0f, 16));
    }

    @Override // hb4
    public final void A(jb4 jb4Var) {
        I0(false);
        G0(jb4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, td8] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        l0d l0dVar;
        float f;
        jb4 jb4Var;
        jb4 jb4Var2;
        r24[] r24VarArr;
        jb4 jb4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList == null) {
            return;
        }
        bsb bsbVar = this.v1;
        this.v1 = null;
        this.w1 = null;
        int size = arrayList.size();
        boolean z = false;
        pf1 pf1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.v0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            l0d l0dVar2 = (l0d) arrayList.get(i2);
            byte b = l0dVar2.a;
            if (b == 11) {
                if (pf1Var != null) {
                    pf1Var.u(l0dVar2.V, l0dVar2.W, l0dVar2.j, l0dVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    pf1 Y = Y();
                    Y.setType(l0dVar2.b);
                    Y.setTypeface(l0dVar2.n);
                    Y.setBaseFontSize(l0dVar2.m);
                    A0(Y, l0dVar2.p);
                    s0c swatch = Y.getSwatch();
                    swatch.a = l0dVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(l0dVar2.V, l0dVar2.W, l0dVar2.j, l0dVar2.X);
                    f = 1.0f;
                    i = i2;
                    pf1Var = Y;
                    jb4Var3 = Y;
                    l0dVar = l0dVar2;
                    jb4Var = jb4Var3;
                }
            } else if (b == 0) {
                qd8 e0 = e0(l0dVar2.C, l0dVar2.B);
                if ((l0dVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = l0dVar2.q;
                layoutParams.height = l0dVar2.r;
                f = 1.0f;
                i = i2;
                jb4Var3 = e0;
                l0dVar = l0dVar2;
                jb4Var = jb4Var3;
            } else {
                if (b == 1) {
                    d6c f0 = f0(z);
                    f0.setType(l0dVar2.b);
                    f0.setTypeface(l0dVar2.n);
                    f0.setBaseFontSize(l0dVar2.m);
                    SpannableString spannableString = new SpannableString(l0dVar2.j);
                    ArrayList arrayList2 = l0dVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        k0d k0dVar = (k0d) r3.get(r6);
                        Object obj = r3;
                        co coVar = new co(k0dVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = k0dVar.offset;
                        spannableString.setSpan(coVar, i3, k0dVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = u24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (r24VarArr = (r24[]) ((Spanned) m).getSpans(0, m.length(), r24.class)) != null) {
                        for (r24 r24Var : r24VarArr) {
                            r24Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, l0dVar2.p);
                    s0c swatch2 = f0.getSwatch();
                    swatch2.a = l0dVar2.l;
                    f0.setSwatch(swatch2);
                    jb4Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        sq8 b0 = b0(l0dVar2.j, false);
                        b0.M0 = l0dVar2.u;
                        b0.G0 = false;
                        if ((l0dVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((l0dVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = l0dVar2.q;
                        layoutParams2.height = l0dVar2.r;
                        jb4Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = bsbVar.v;
                        boolean z2 = bsbVar.K;
                        this.V1 = true;
                        f = 1.0f;
                        l0dVar = l0dVar2;
                        jb4 pd8Var = new pd8(this, getContext(), V(), arrayList3, this.K1, z2, this.L1);
                        pd8Var.setDelegate(this);
                        r15.addView(pd8Var);
                        W();
                        if (l0dVar.q > 0 && l0dVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = pd8Var.getLayoutParams();
                            layoutParams3.width = l0dVar.q;
                            layoutParams3.height = l0dVar.r;
                        }
                        jb4Var = pd8Var;
                    } else {
                        l0dVar = l0dVar2;
                        f = 1.0f;
                        if (b == 3) {
                            dr6 a0 = a0(l0dVar.O, l0dVar.N);
                            int i4 = l0dVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(l0dVar.b);
                            jb4Var = a0;
                        } else {
                            if (b == 8) {
                                tkd tkdVar = l0dVar.P;
                                if (tkdVar != null) {
                                    wkd g0 = g0(tkdVar);
                                    int i5 = l0dVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(l0dVar.b);
                                    jb4Var = g0;
                                }
                            } else if (b == 7) {
                                yj6 Z = Z(l0dVar.a0);
                                nj6 nj6Var = Z.v0;
                                int i6 = l0dVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = nj6Var.e();
                                int i7 = nj6Var.h;
                                int i8 = nj6Var.f;
                                if (e) {
                                    nj6Var.setPreviewType(l0dVar.b);
                                }
                                byte b2 = l0dVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    nj6Var.d();
                                    l0dVar.q = ((int) Math.ceil(nj6Var.e0)) + i8 + i8;
                                    l0dVar.r = ((int) Math.ceil(nj6Var.f0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.y1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    jb4Var = Z;
                                }
                            } else if (b == 4) {
                                nl9 c0 = c0(false);
                                c0.s(pm9.d(l0dVar.N.reaction), false);
                                if (l0dVar.N.flipped) {
                                    c0.r(false);
                                }
                                jb4Var = c0;
                                if (l0dVar.N.dark) {
                                    c0.q(false);
                                    jb4Var = c0;
                                }
                            } else if (b == 5 && bsbVar.o0 != null) {
                                r7a d0 = d0(bsbVar.p0, false);
                                svb svbVar = ((xub) this).k2;
                                ivb ivbVar = svbVar.b1;
                                if (ivbVar != null) {
                                    ivbVar.x = d0;
                                    m2d m2dVar = ivbVar.y;
                                    if (m2dVar != null) {
                                        m2dVar.z0(d0.z0);
                                    }
                                }
                                jvb jvbVar = svbVar.g1;
                                if (jvbVar != null) {
                                    jvbVar.setHasRoundVideo(true);
                                }
                                jb4Var = d0;
                                if ((l0dVar.b & 2) != 0) {
                                    boolean z3 = !d0.w0;
                                    d0.w0 = z3;
                                    d0.x0.g(z3, true);
                                    d0.invalidate();
                                    jb4Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                l0dVar = l0dVar2;
                f = 1.0f;
                jb4Var = jb4Var2;
            }
            jb4Var.setX((l0dVar.c * this.x1) - (((f - l0dVar.v) * l0dVar.q) / 2.0f));
            jb4Var.setY((l0dVar.d * this.y1) - (((f - l0dVar.v) * l0dVar.r) / 2.0f));
            jb4Var.setPosition(new PointF((l0dVar.q / 2.0f) + jb4Var.getX(), (l0dVar.r / 2.0f) + jb4Var.getY()));
            jb4Var.setScale(l0dVar.v);
            jb4Var.setRotation((float) (((-l0dVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            g9b g9bVar = this.i1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            g9b g9bVar2 = new g9b(new tt4(z ? 0.0f : 1000.0f));
            this.i1 = g9bVar2;
            h9b h9bVar = new h9b();
            h9bVar.i = z ? 1000.0f : 0.0f;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            byte b = 0;
            final boolean[] zArr = {this.u1.c() || this.d2 > 0};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new mz3() { // from class: sc8
                @Override // mz3
                public final void a(g9b g9bVar3, float f, float f2) {
                    float f3;
                    xd8 xd8Var = xd8.this;
                    gd8 gd8Var = xd8Var.x0;
                    float f4 = f / 1000.0f;
                    xd8Var.j1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(xd8Var.j1, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(xd8Var.j1, 0.25f) / 0.25f));
                    id8 id8Var = xd8Var.c1;
                    float f6 = xd8Var.j1;
                    boolean z2 = z;
                    id8Var.J1(z2, f6);
                    zb8 zb8Var = xd8Var.f0;
                    zb8Var.setProgress(xd8Var.j1);
                    ub8 ub8Var = xd8Var.e0;
                    ub8Var.setProgress(xd8Var.j1);
                    xd8Var.A0.setTranslationY(cn.M(32.0f) * xd8Var.j1);
                    AnimatorSet animatorSet = xd8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = xd8Var.j1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        zb8Var.setAlpha(cn.V1(f8, f3, f7));
                        ub8Var.setAlpha(cn.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        gd8Var.setTranslationY(translationY - ((cn.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    gd8Var.invalidate();
                    if (viewGroup == xd8Var.P0) {
                        xd8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new tc8(this, z, b));
            this.i1.h();
            if (z) {
                id8 id8Var = this.c1;
                id8Var.setVisibility(0);
                id8Var.setSelectedColorIndex(vn8.e(this.l1).d());
            }
        }
    }

    @Override // cc8
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        ec8 ec8Var = this.P0;
        jd8 jd8Var = this.u1;
        byte b = 1;
        if (i == 1) {
            p94 p94Var = this.Z1;
            boolean z = p94Var != null && p94Var.getVisibility() == 0;
            p94 p94Var2 = this.Z1;
            rvb rvbVar = this.s1;
            if (p94Var2 != null && p94Var2.g1 != hwc.w0) {
                rvbVar.removeView(p94Var2);
                p94Var2 = null;
                this.Z1 = null;
            }
            if (p94Var2 == null) {
                p94 p94Var3 = new p94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = p94Var3;
                p94Var3.z2 = false;
                p94Var3.Y0 = true;
                p94Var3.setVisibility(8);
                if (cn.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new rd8(this));
                rvbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            p94 p94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (cn.S1()) {
                    this.f2 = cn.M(150.0f);
                } else {
                    this.f2 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (cn.S1()) {
                    i2 = cn.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = cn.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = rvbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            p94Var4.setLayoutParams(layoutParams);
            if (!cn.E && !cn.S1()) {
                jb4 jb4Var = this.n0;
                if (jb4Var instanceof d6c) {
                    cn.x1(((d6c) jb4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            jd8Var.a();
            requestLayout();
            o22 emojiButton = ec8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(m22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new qc8(this, b));
                    ofFloat.addListener(new md8(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            o22 emojiButton2 = ec8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(m22.e, true);
            }
            p94 p94Var5 = this.Z1;
            if (p94Var5 != null) {
                this.a2 = false;
                if (cn.D || cn.E) {
                    p94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                jd8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(yj6 yj6Var) {
        qsb qsbVar = new qsb(getContext(), this.m1, this.M1, new je5((Object) this, (Object) yj6Var, (byte) 23));
        if (yj6Var != null) {
            mj6 mj6Var = yj6Var.z0;
            qsbVar.W1 = true;
            v04 v04Var = qsbVar.T1;
            v04 v04Var2 = qsbVar.S1;
            if (mj6Var != null) {
                qsbVar.a2 = mj6Var.d;
                qsbVar.b2 = false;
                v04Var2.setText(mj6Var.c);
                v04Var.setText(mj6Var.b);
                qsbVar.g2 = !TextUtils.isEmpty(mj6Var.b);
                qsbVar.h2 = mj6Var.f;
                qsbVar.i2 = mj6Var.e;
            } else {
                v04Var2.setText("");
                v04Var.setText("");
                qsbVar.h2 = true;
                qsbVar.i2 = false;
            }
            String M0 = xo6.M0(2131744088, null);
            f81 f81Var = qsbVar.V1;
            f81Var.i(M0, false, true);
            re4 re4Var = qsbVar.R1;
            if (re4Var != null) {
                re4Var.O(false);
            }
            f81Var.setEnabled(qsbVar.W0(v04Var2.getText().toString()));
            qsbVar.W1 = false;
        }
        qsbVar.setOnDismissListener(new fd8(this, (byte) 1));
        qsbVar.show();
        s0(true);
    }

    public final void F0(dr6 dr6Var, dyc dycVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        a52 a52Var = new a52(getContext(), new od8(this, dycVar), false, true, false, this.m1);
        a52Var.g3 = new q6g((byte) 23);
        u32 u32Var = a52Var.E2;
        if (dr6Var != null && (messageMedia = dr6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            a52Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        } else if (this.A1) {
            a52Var.A4 = this.C1;
            a52Var.B4 = this.B1;
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        } else {
            a52Var.S0 = true;
            u32Var.setVisibility(8);
        }
        a52Var.setOnDismissListener(new fd8(this, (byte) 0));
        a52Var.u0();
        a52Var.show();
    }

    public final void G0(jb4 jb4Var) {
        byte b = 1;
        if (jb4Var instanceof ph7) {
            o8 o8Var = this.n1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.n1.d(true);
            return;
        }
        int[] iArr = this.Y1;
        jb4Var.getLocationInWindow(iArr);
        float scaleX = jb4Var.getScaleX() * jb4Var.getWidth();
        td8 td8Var = this.v0;
        float scaleX2 = td8Var.getScaleX() * scaleX;
        float scaleY = td8Var.getScaleY() * jb4Var.getScaleY() * jb4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new yc8(this, jb4Var, b), this, 51, i, i2 - cn.M(32.0f), true);
    }

    public final void H0(Runnable runnable, xd8 xd8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            wd8 wd8Var = new wd8(this, getContext());
            this.o1 = wd8Var;
            wd8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new bd8(this));
            this.o1.setShownFromBottom(true);
        }
        wd8 wd8Var2 = this.o1;
        wd8Var2.d0 = z;
        wd8Var2.d();
        runnable.run();
        if (this.n1 == null) {
            o8 o8Var2 = new o8(this.o1, -2, -2);
            this.n1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(cn.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(10000.0f), TLObject.FLAG_31));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(xd8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        wd8 wd8Var3 = this.o1;
        if (z) {
            wd8Var3.setBackgroundDrawable(new wo0(new xo0(this.K1, wd8Var3, 5, false), measuredWidth, measuredHeight, mutate, cn.O(8.3f)));
        } else {
            wd8Var3.setBackgroundDrawable(mutate);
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
                    this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new md8(this, b)).start();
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
                ofFloat.addUpdateListener(new qc8(this, (byte) 2));
                ofFloat.addListener(new yp4((byte) 16, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(m93.g);
                ofFloat.start();
            }
        }
    }

    @Override // j6b, i6b
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.a1 != z) {
            this.a1 = z;
            g9b g9bVar = this.b1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            g9b g9bVar2 = new g9b(new tt4(z ? 0.0f : 1000.0f));
            this.b1 = g9bVar2;
            h9b h9bVar = new h9b();
            h9bVar.i = z ? 1000.0f : 0.0f;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            if (z) {
                pc8 pc8Var = this.Q0;
                pc8Var.setAlpha(0.0f);
                pc8Var.setVisibility(0);
            }
            this.b1.b(new a40(this, (byte) 8));
            this.b1.a(new tc8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(jb4 jb4Var) {
        float f;
        float f2;
        s17 s17Var = this.j0;
        float f3 = s17Var != null ? 200.0f / s17Var.c : 200.0f;
        float f4 = 0.2f;
        if (jb4Var != null) {
            PointF position = jb4Var.getPosition();
            float min = Math.min(jb4Var.getHeight(), jb4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = s17Var != null ? 100.0f / s17Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                td8 td8Var = this.v0;
                if (i2 >= td8Var.getChildCount()) {
                    break;
                }
                View childAt = td8Var.getChildAt(i2);
                if (!(childAt instanceof jb4) || (childAt instanceof ph7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((jb4) childAt).getPosition();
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
        vn8 e = vn8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = vn8.e(i3).c();
        s0c s0cVar = this.g1;
        s0cVar.a = c;
        this.P1 = i != 2;
        y0(s0cVar, null, false);
        this.P1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.F0 = duration;
        duration.setInterpolator(m93.f);
        this.F0.addUpdateListener(new im(this, viewGroup3, viewGroup4, (byte) 3));
        this.F0.addListener(new et1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.F0.start();
    }

    public final void M0() {
        jd8 jd8Var = this.u1;
        ec8 ec8Var = this.P0;
        if (ec8Var != null) {
            if (jd8Var.c()) {
                ec8Var.a(R.drawable.input_smile);
            } else if (this.a2) {
                ec8Var.a(R.drawable.input_keyboard);
            } else {
                ec8Var.a(R.drawable.msg_add);
            }
        }
        boolean z = jd8Var.c() || this.a2;
        boolean z2 = !z;
        cn.S3(1.0f, this.U0, z2, false);
        cn.S3(1.0f, this.R0, z2, false);
        cn.S3(1.0f, this.W0, z, false);
        cn.S3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        jb4 jb4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        jd8 jd8Var = this.u1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!jd8Var.c() || jd8Var.d) && this.d2 <= 0) || (jb4Var = this.n0) == null) ? 0.0f : view.getScaleY() * (-(jb4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(m93.h);
        this.O1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        byte b = 0;
        if (this.n0 instanceof d6c) {
            jd8 jd8Var = this.u1;
            if ((jd8Var.c() || this.d2 > 0) && !jd8Var.d) {
                z = true;
                View view = this.B0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new ad8(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.B0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new ad8(b, this, z)).start();
    }

    @Override // h6b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > cn.M(50.0f) && this.b2 && !cn.E && !cn.S1()) {
            if (z) {
                this.g2 = i;
                pq7.e1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                pq7.e1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        jd8 jd8Var = this.u1;
        if (z4) {
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + (z ? this.g2 : this.f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = cn.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                jd8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            z2 = ((d6c) jb4Var).getEditText().isFocused() && jd8Var.c();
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
            jd8Var.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new d28(this, view, (byte) 16)).start();
    }

    public final PointF V() {
        td8 td8Var = this.v0;
        int measuredWidth = td8Var.getMeasuredWidth();
        int measuredHeight = td8Var.getMeasuredHeight();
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
        td8 td8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i >= td8Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = td8Var.getChildAt(i);
                boolean z3 = childAt instanceof d6c;
                int i2 = this.l1;
                if (z3) {
                    CharSequence text = ((d6c) childAt).getText();
                    if (text instanceof Spanned) {
                        for (co coVar : (co[]) ((Spanned) text).getSpans(0, text.length(), co.class)) {
                            TLRPC.Document document = coVar.document;
                            if (document == null) {
                                document = rn.e(i2, coVar.getDocumentId());
                            }
                            if (document != null) {
                                rn.g(i2).e(document);
                            }
                            ok4.I(i2);
                            if (bsb.u(document, ok4.M(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof mnb) {
                    TLRPC.Document sticker = ((mnb) childAt).getSticker();
                    ok4.I(i2);
                    if (bsb.u(sticker, ok4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof r7a) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < td8Var.getChildCount(); i3++) {
            View childAt2 = td8Var.getChildAt(i3);
            if (childAt2 instanceof jb4) {
                ((jb4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        n9c.X(textView, l8c.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final pf1 Y() {
        c6b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        pf1 pf1Var = new pf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new s0c(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        zc8 zc8Var = new zc8(this, (byte) 2);
        pf1Var.B0 = (int) (0.5f * f);
        pf1Var.C0 = (int) (f * 2.0f);
        pf1Var.D0 = zc8Var;
        final byte b = 1;
        pf1Var.E0 = true;
        pf1Var.setStickyX(2);
        pf1Var.setDelegate(this);
        pf1Var.setMaxWidth(this.x1 - cn.M(32.0f));
        pf1Var.setTypeface(vn8.e(this.l1).j);
        pf1Var.setType(3);
        kf1 kf1Var = this.Q1;
        if (kf1Var != null) {
            kf1Var.b(pf1Var);
        } else {
            final ei3 ei3Var = this.S1;
            Objects.requireNonNull(ei3Var);
            pf1Var.setPositionProvider(new xc8(ei3Var, b));
            final byte b2 = 0;
            pf1Var.setOnEditing(new kyc() { // from class: ed8
                @Override // kyc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            ei3Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ei3Var.y0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            pf1Var.setOnSeek(new kyc() { // from class: ed8
                @Override // kyc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            ei3Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ei3Var.y0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.v0.addView(pf1Var, mgf.c(-2.0f, -2));
        A0(pf1Var, 1);
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            pf1Var.j(1.0f / s17Var.c);
            pf1Var.f(-(s17Var.k + s17Var.d));
        }
        return pf1Var;
    }

    public final yj6 Z(mj6 mj6Var) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        float measuredWidth = td8Var.getMeasuredWidth() <= 0 ? this.x1 : td8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - cn.M(58.0f);
        yj6 yj6Var = new yj6(getContext(), K0, this.l1, mj6Var, measuredWidth / 360.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            yj6Var.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            yj6Var.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            yj6Var.setColor(i);
        }
        yj6Var.setDelegate(this);
        yj6Var.setMaxWidth(M);
        td8Var.addView(yj6Var, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            yj6Var.j(1.0f / s17Var.c);
            yj6Var.f(-(s17Var.k + s17Var.d));
        }
        return yj6Var;
    }

    @Override // gc8, cc8
    public final void a() {
        C0(true);
    }

    public final dr6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        float measuredWidth = td8Var.getMeasuredWidth() <= 0 ? this.x1 : td8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - cn.M(58.0f);
        dr6 dr6Var = new dr6(getContext(), K0, this.l1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            dr6Var.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            dr6Var.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            dr6Var.setColor(i);
        }
        dr6Var.setDelegate(this);
        dr6Var.setMaxWidth(M);
        td8Var.addView(dr6Var, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            dr6Var.j(1.0f / s17Var.c);
            dr6Var.f(-(s17Var.k + s17Var.d));
        }
        return dr6Var;
    }

    @Override // i6b, e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A8));
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.d5));
        hashSet.add(Integer.valueOf(l8c.l5));
        hashSet.add(Integer.valueOf(l8c.tf));
        hashSet.add(Integer.valueOf(l8c.wf));
        hashSet.add(Integer.valueOf(l8c.zf));
        hashSet.add(Integer.valueOf(l8c.Df));
        hashSet.add(Integer.valueOf(l8c.yf));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.vi));
        hashSet.add(Integer.valueOf(l8c.oi));
        hashSet.add(Integer.valueOf(l8c.ni));
        hashSet.add(Integer.valueOf(l8c.pi));
        hashSet.add(Integer.valueOf(l8c.qi));
        hashSet.add(Integer.valueOf(l8c.vf));
        hashSet.add(Integer.valueOf(l8c.uf));
        hashSet.add(Integer.valueOf(l8c.U6));
    }

    @Override // cc8
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final sq8 b0(String str, boolean z) {
        float f;
        c6b c6bVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            tk4.g(e, true);
            f = 1.0f;
        }
        td8 td8Var = this.v0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.x1, td8Var.getMeasuredWidth()) * 0.5d);
            c6bVar = new c6b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, td8Var.getMeasuredHeight()) * 0.5d);
            c6bVar = new c6b(f * floor2, floor2);
        }
        c6b c6bVar2 = c6bVar;
        Pair P0 = cn.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = c6bVar2.a;
            c6bVar2.a = c6bVar2.b;
            c6bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        sq8 sq8Var = new sq8(context, V, c6bVar2, str, intValue);
        sq8Var.setDelegate(this);
        td8Var.addView(sq8Var);
        W();
        return sq8Var;
    }

    @Override // cc8
    public final void c(int i) {
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            A0((d6c) jb4Var, i);
            vn8 e = vn8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final nl9 c0(boolean z) {
        String str;
        c6b c6bVar = new c6b(cn.M(106.0f), cn.M(106.0f));
        PointF V = V();
        td8 td8Var = this.v0;
        if (td8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < td8Var.getChildCount(); i++) {
                    View childAt = td8Var.getChildAt(i);
                    if (phf.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < cn.M(6.0f)) {
                        break;
                    }
                }
                V.x = (td8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (td8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, td8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, td8Var.getMeasuredHeight(), 0.0f);
            }
        }
        nl9 nl9Var = new nl9(getContext(), V);
        nl9Var.w0 = new ztb(nl9Var);
        nl9Var.x0 = new ztb(nl9Var);
        nl9Var.y0 = new kl9(nl9Var);
        nl9Var.z0 = new kl9(nl9Var);
        io ioVar = new io(nl9Var);
        nl9Var.B0 = ioVar;
        io ioVar2 = new io(nl9Var);
        nl9Var.C0 = ioVar2;
        nl9Var.E0 = 1.0f;
        nl9Var.v0 = c6bVar;
        ioVar2.f(true, 1.0f);
        ioVar.f(true, 1.0f);
        ArrayList arrayList = x57.e0(hwc.w0).h;
        kl9 kl9Var = nl9Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
            if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                break;
            }
            i2++;
        }
        pm9 b = pm9.b(str);
        nl9Var.A0 = b;
        kl9Var.e(b);
        nl9Var.k();
        nl9Var.setDelegate(this);
        td8Var.addView(nl9Var);
        W();
        if (z) {
            u0(nl9Var);
            w0(nl9Var);
        }
        return nl9Var;
    }

    public final r7a d0(String str, boolean z) {
        this.V1 = true;
        this.X1 = true;
        h0();
        td8 td8Var = this.v0;
        int measuredWidth = td8Var.getMeasuredWidth();
        td8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        c6b c6bVar = new c6b(floor, floor);
        r7a r7aVar = new r7a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - cn.M(16.0f), (c6bVar.b / 2.0f) + cn.M(72.0f)), c6bVar, str);
        r7aVar.setDelegate(this);
        td8Var.addView(r7aVar);
        W();
        byte b = 0;
        if (z) {
            u0(r7aVar);
            post(new cd8(this, r7aVar, b));
        }
        this.X1 = false;
        return r7aVar;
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
        s17 s17Var;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (s17Var = this.j0) != null) {
            canvas.save();
            r1 = this.r0 ? 0 : cn.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = s17Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * s17Var.e)) / s17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * s17Var.f)) / s17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - cn.M(48.0f))) - scaleY) / 2.0f) + cn.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final qd8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        s17 s17Var = this.j0;
        if (s17Var != null) {
            f = -(s17Var.k + s17Var.d);
            f2 = 0.75f / s17Var.c;
        } else {
            f = 0.0f;
        }
        yb6 yb6Var = new yb6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        qd8 qd8Var = new qd8(context, yb6Var.a, yb6Var.c, yb6Var.b, new c6b(floor, floor), document, obj);
        boolean N4 = fi7.N4(document);
        ImageReceiver imageReceiver = qd8Var.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        qd8Var.setDelegate(this);
        this.v0.addView(qd8Var);
        W();
        return qd8Var;
    }

    public final d6c f0(boolean z) {
        c6b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        d6c d6cVar = new d6c(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        zc8 zc8Var = new zc8(this, (byte) 0);
        d6cVar.B0 = (int) (0.5f * f);
        d6cVar.C0 = (int) (f * 2.0f);
        d6cVar.D0 = zc8Var;
        float f2 = K0.x;
        td8 td8Var = this.v0;
        if (f2 == td8Var.getMeasuredWidth() / 2.0f) {
            d6cVar.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            d6cVar.setStickyY(2);
        }
        d6cVar.setDelegate(this);
        d6cVar.setMaxWidth(this.x1 - cn.M(32.0f));
        int i = this.l1;
        d6cVar.setTypeface(vn8.e(i).j);
        d6cVar.setType(vn8.e(i).h);
        td8Var.addView(d6cVar, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            d6cVar.j(1.0f / s17Var.c);
            d6cVar.f(-(s17Var.k + s17Var.d));
        }
        if (z) {
            u0(d6cVar);
            d6cVar.q();
            x0(d6cVar, false);
            d6cVar.getFocusedView().requestFocus();
            cn.I3(d6cVar.getFocusedView());
            this.o0 = true;
            int i2 = vn8.e(i).g;
            ec8 ec8Var = this.P0;
            ec8Var.d(i2, true);
            ec8Var.setOutlineType(vn8.e(i).h);
        }
        return d6cVar;
    }

    public final wkd g0(tkd tkdVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        td8 td8Var = this.v0;
        float measuredWidth = td8Var.getMeasuredWidth() <= 0 ? this.x1 : td8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - cn.M(58.0f);
        wkd wkdVar = new wkd(getContext(), K0, this.l1, tkdVar, measuredWidth / 240.0f, M);
        if (K0.x == td8Var.getMeasuredWidth() / 2.0f) {
            wkdVar.setStickyX(2);
        }
        if (K0.y == td8Var.getMeasuredHeight() / 2.0f) {
            wkdVar.setStickyY(2);
        }
        s0c s0cVar = this.g1;
        if (s0cVar != null && (i = s0cVar.a) != -47814) {
            wkdVar.setColor(i);
        }
        wkdVar.setDelegate(this);
        wkdVar.setMaxWidth(M);
        td8Var.addView(wkdVar, mgf.c(-2.0f, -2));
        W();
        s17 s17Var = this.j0;
        if (s17Var != null) {
            wkdVar.j(1.0f / s17Var.c);
            wkdVar.f(-(s17Var.k + s17Var.d));
        }
        return wkdVar;
    }

    public int getAdditionalBottom() {
        return cn.M(24.0f);
    }

    public int getAdditionalTop() {
        return cn.M(48.0f);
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
        s17 s17Var = this.j0;
        if (s17Var != null) {
            return s17Var.d + s17Var.k;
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

    public List<TLRPC.InputDocument> getMasks() {
        co[] coVarArr;
        td8 td8Var = this.v0;
        int childCount = td8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof mnb) {
                TLRPC.Document sticker = ((mnb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof d6c) {
                CharSequence text = ((d6c) childAt).getText();
                if ((text instanceof Spanned) && (coVarArr = (co[]) ((Spanned) text).getSpans(0, text.length(), co.class)) != null) {
                    for (co coVar : coVarArr) {
                        if (coVar != null) {
                            TLRPC.Document document = coVar.document;
                            if (document == null) {
                                document = rn.e(this.l1, coVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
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

    public fs9 getRenderView() {
        return this.s0;
    }

    public jb4 getSelectedEntity() {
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

    @Override // pvb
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
            td8 td8Var = this.v0;
            if (i >= td8Var.getChildCount()) {
                return;
            }
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof r7a) {
                byte b = 1;
                if (this.n0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(m93.h).withEndAction(new cd8(this, (r7a) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // hb4
    public final boolean i(jb4 jb4Var) {
        return x0(jb4Var, true);
    }

    public abstract void i0();

    public final ph7 j0() {
        int i = 0;
        while (true) {
            td8 td8Var = this.v0;
            if (i >= td8Var.getChildCount()) {
                return null;
            }
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof ph7) {
                return (ph7) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, bsb bsbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        td8 td8Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        ph7 ph7Var;
        ih7 ih7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        pj2 pj2Var;
        oeb oebVar;
        ImageReceiver imageReceiver3;
        ImageReceiver imageReceiver4;
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        float scaleX;
        boolean z9;
        boolean z10;
        float radius;
        double d;
        TL_stories.MediaArea mediaArea;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates;
        Spanned spanned;
        boolean z11;
        xd8 xd8Var = this;
        sd8 sd8Var = xd8Var.s0;
        int i6 = 0;
        td8 td8Var2 = xd8Var.v0;
        byte b2 = 1;
        if (z) {
            createBitmap = sd8Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, td8Var2.getMeasuredWidth()), Math.max(1, td8Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                xd8Var.K0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < td8Var2.getChildCount(); i++) {
                    if (td8Var2.getChildAt(i) instanceof jb4) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = td8Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = td8Var2.getChildAt(i7);
                        if (childAt instanceof jb4) {
                            jb4 jb4Var = (jb4) childAt;
                            jb4Var.getPosition();
                            l0d l0dVar = new l0d();
                            if (!(jb4Var instanceof pf1)) {
                                if (arrayList != null) {
                                    boolean z12 = jb4Var instanceof d6c;
                                    int i8 = xd8Var.l1;
                                    if (z12) {
                                        l0dVar.a = b2;
                                        d6c d6cVar = (d6c) jb4Var;
                                        CharSequence text = d6cVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            td8Var = td8Var2;
                                            co[] coVarArr = (co[]) spanned2.getSpans(i6, text.length(), co.class);
                                            if (coVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < coVarArr.length) {
                                                    co coVar = coVarArr[i9];
                                                    co[] coVarArr2 = coVarArr;
                                                    TLRPC.Document document = coVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = rn.e(i8, coVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        rn.g(i8).e(document);
                                                    }
                                                    k0d k0dVar = new k0d();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    k0dVar.document_id = coVar.getDocumentId();
                                                    k0dVar.document = document;
                                                    k0dVar.offset = spanned2.getSpanStart(coVar);
                                                    k0dVar.length = spanned2.getSpanEnd(coVar) - k0dVar.offset;
                                                    ok4.I(i8);
                                                    k0dVar.a = ok4.M(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(k0dVar.a).exists()) {
                                                            break;
                                                        }
                                                        ok4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        k0dVar.a = ok4.M(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean U2 = fi7.U2(k0dVar.document, z11);
                                                    if (U2 || o0(k0dVar.document)) {
                                                        k0dVar.c = (byte) (k0dVar.c | (U2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (fi7.N4(k0dVar.document)) {
                                                        k0dVar.c = (byte) (k0dVar.c | 8);
                                                    }
                                                    l0dVar.k.add(k0dVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        xd8Var.K0 = xd8Var.K0.multiply(valueOf).divide(xd8Var.K0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    coVarArr = coVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            td8Var = td8Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        l0dVar.j = text.toString();
                                        l0dVar.b = (byte) d6cVar.getType();
                                        l0dVar.l = d6cVar.getSwatch().a;
                                        l0dVar.m = d6cVar.getTextSize();
                                        l0dVar.n = d6cVar.getTypeface();
                                        l0dVar.p = d6cVar.getAlign();
                                    } else {
                                        td8Var = td8Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (jb4Var instanceof mnb) {
                                            l0dVar.a = (byte) 0;
                                            mnb mnbVar = (mnb) jb4Var;
                                            c6b baseSize = mnbVar.getBaseSize();
                                            l0dVar.f = baseSize.a;
                                            l0dVar.g = baseSize.b;
                                            l0dVar.B = mnbVar.getSticker();
                                            l0dVar.C = mnbVar.getParentObject();
                                            TLRPC.Document sticker = mnbVar.getSticker();
                                            ok4.I(hwc.w0);
                                            l0dVar.j = ok4.M(sticker, null, true, true).getAbsolutePath();
                                            if (fi7.U2(sticker, true) || o0(sticker)) {
                                                boolean U22 = fi7.U2(sticker, true);
                                                l0dVar.b = (byte) (l0dVar.b | (U22 ? (byte) 1 : (byte) 4));
                                                r21 = (U22 || o0(sticker)) ? mnbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    xd8Var.K0 = xd8Var.K0.multiply(valueOf2).divide(xd8Var.K0.gcd(valueOf2));
                                                }
                                            }
                                            if (fi7.N4(sticker)) {
                                                l0dVar.l = -1;
                                                l0dVar.b = (byte) (l0dVar.b | 8);
                                            }
                                            if (mnbVar.y0) {
                                                l0dVar.b = (byte) (l0dVar.b | 2);
                                            }
                                        } else if (jb4Var instanceof sq8) {
                                            sq8 sq8Var = (sq8) jb4Var;
                                            l0dVar.a = (byte) 2;
                                            c6b baseSize2 = sq8Var.getBaseSize();
                                            l0dVar.f = baseSize2.a;
                                            l0dVar.g = baseSize2.b;
                                            l0dVar.j = sq8Var.q(i8);
                                            l0dVar.u = sq8Var.M0;
                                            if (sq8Var.y0) {
                                                l0dVar.b = (byte) (l0dVar.b | 2);
                                            }
                                        } else if (jb4Var instanceof dr6) {
                                            dr6 dr6Var = (dr6) jb4Var;
                                            vq6 vq6Var = dr6Var.v0;
                                            l0dVar.a = (byte) 3;
                                            l0dVar.b = (byte) dr6Var.getType();
                                            l0dVar.f = vq6Var.getWidth();
                                            l0dVar.g = vq6Var.getHeight();
                                            l0dVar.j = vq6Var.getText();
                                            l0dVar.l = dr6Var.w0 ? dr6Var.getColor() : 0;
                                            l0dVar.Q = vq6Var.H;
                                            l0dVar.O = dr6Var.z0;
                                            TL_stories.MediaArea mediaArea2 = dr6Var.A0;
                                            l0dVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = vq6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                k0d k0dVar2 = new k0d();
                                                k0dVar2.document_id = codeEmojiDocument.id;
                                                k0dVar2.document = codeEmojiDocument;
                                                ok4.I(i8);
                                                k0dVar2.a = ok4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean U23 = fi7.U2(k0dVar2.document, true);
                                                if (U23 || o0(k0dVar2.document)) {
                                                    k0dVar2.c = (byte) (k0dVar2.c | (U23 ? (byte) 1 : (byte) 4));
                                                }
                                                l0dVar.k.add(k0dVar2);
                                            }
                                        } else if (jb4Var instanceof wkd) {
                                            wkd wkdVar = (wkd) jb4Var;
                                            vq6 vq6Var2 = wkdVar.v0;
                                            l0dVar.a = (byte) 8;
                                            l0dVar.b = (byte) wkdVar.getType();
                                            l0dVar.f = vq6Var2.getWidth();
                                            l0dVar.g = vq6Var2.getHeight();
                                            l0dVar.j = vq6Var2.getText();
                                            l0dVar.l = wkdVar.w0 ? wkdVar.getColor() : 0;
                                            l0dVar.Q = vq6Var2.H;
                                            l0dVar.P = wkdVar.z0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = wkdVar.z0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = vq6Var2.f.getColor();
                                            l0dVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = vq6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                k0d k0dVar3 = new k0d();
                                                k0dVar3.document_id = codeEmojiDocument2.id;
                                                k0dVar3.document = codeEmojiDocument2;
                                                ok4.I(i8);
                                                k0dVar3.a = ok4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean U24 = fi7.U2(k0dVar3.document, true);
                                                if (U24 || o0(k0dVar3.document)) {
                                                    k0dVar3.c = (byte) (k0dVar3.c | (U24 ? (byte) 1 : (byte) 4));
                                                }
                                                l0dVar.k.add(k0dVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(l0dVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            l0dVar.q = view.getWidth();
                                            l0dVar.r = view.getHeight();
                                            l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                            l0dVar.g = (view.getHeight() * scaleY) / td8Var.getMeasuredHeight();
                                            l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / td8Var.getMeasuredWidth();
                                            l0dVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / td8Var.getMeasuredHeight();
                                            l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            l0dVar.y = ((view.getWidth() / 2.0f) + x) / td8Var.getMeasuredWidth();
                                            l0dVar.z = ((view.getHeight() / 2.0f) + y) / td8Var.getMeasuredHeight();
                                            l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                            l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                            l0dVar.v = scaleX;
                                            if (jb4Var instanceof ph7) {
                                                z9 = z7;
                                                if (jb4Var instanceof mnb) {
                                                    float u = ((mnb) jb4Var).C0.u();
                                                    float f = (l0dVar.f / 2.0f) + l0dVar.c;
                                                    float f2 = (l0dVar.g / 2.0f) + l0dVar.d;
                                                    float measuredWidth = td8Var.getMeasuredWidth() / td8Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (l0dVar.f * measuredWidth) / u;
                                                        l0dVar.g = f3;
                                                        l0dVar.r = (int) (l0dVar.q / u);
                                                        l0dVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (l0dVar.g / measuredWidth) * u;
                                                        l0dVar.f = f4;
                                                        l0dVar.q = (int) (l0dVar.r * u);
                                                        l0dVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = l0dVar.N;
                                                    if (mediaArea3 != null && (((z10 = jb4Var instanceof dr6)) || (jb4Var instanceof wkd) || (jb4Var instanceof yj6) || (jb4Var instanceof nl9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = l0dVar.c;
                                                        float f6 = l0dVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((l0dVar.g / 2.0f) + l0dVar.d) * 100.0f;
                                                        if (z10) {
                                                            vq6 vq6Var3 = ((dr6) jb4Var).v0;
                                                            mediaAreaCoordinates2.w = dg9.v((vq6Var3.M << 1) * scaleX, td8Var.getMeasuredWidth(), f6, 100.0f);
                                                            l0dVar.N.coordinates.h = dg9.v((vq6Var3.N << 1) * scaleY, td8Var.getMeasuredHeight(), l0dVar.g, 100.0f);
                                                        } else if (jb4Var instanceof wkd) {
                                                            vq6 vq6Var4 = ((wkd) jb4Var).v0;
                                                            mediaAreaCoordinates2.w = dg9.v((vq6Var4.M << 1) * scaleX, td8Var.getMeasuredWidth(), f6, 100.0f);
                                                            l0dVar.N.coordinates.h = dg9.v((vq6Var4.N << 1) * scaleY, td8Var.getMeasuredHeight(), l0dVar.g, 100.0f);
                                                        } else if (jb4Var instanceof yj6) {
                                                            nj6 nj6Var = ((yj6) jb4Var).v0;
                                                            mediaAreaCoordinates2.w = dg9.v((nj6Var.f << 1) * scaleX, td8Var.getMeasuredWidth(), f6, 100.0f);
                                                            l0dVar.N.coordinates.h = dg9.v((nj6Var.h << 1) * scaleY, td8Var.getMeasuredHeight(), l0dVar.g, 100.0f);
                                                        } else if (jb4Var instanceof nl9) {
                                                            nl9 nl9Var = (nl9) jb4Var;
                                                            float padding = ((nl9Var.getPadding() << 1) * scaleX) / td8Var.getMeasuredWidth();
                                                            float padding2 = ((nl9Var.getPadding() << 1) * scaleX) / td8Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = l0dVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (l0dVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (l0dVar.g - padding2) * 100.0f;
                                                        }
                                                        l0dVar.N.coordinates.rotation = ((-l0dVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((dr6) jb4Var).v0.getRadius();
                                                        } else if (jb4Var instanceof wkd) {
                                                            radius = ((wkd) jb4Var).v0.getRadius();
                                                        } else if (jb4Var instanceof yj6) {
                                                            radius = ((yj6) jb4Var).v0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                ph7 ph7Var2 = (ph7) jb4Var;
                                                jh7 jh7Var = ph7Var2.w0;
                                                ih7 ih7Var2 = ph7Var2.v0;
                                                RectF rectF = cn.P;
                                                z9 = z7;
                                                double r = ph7Var2.r(rectF);
                                                rectF.offset(ih7Var2.getX(), ih7Var2.getY());
                                                rectF.offset(jh7Var.getX(), jh7Var.getY());
                                                l0dVar.N.coordinates.x = (((rectF.centerX() * scaleX) + xyb.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / td8Var.getMeasuredWidth()) * 100.0f;
                                                l0dVar.N.coordinates.y = (((rectF.centerY() * scaleY) + xyb.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / td8Var.getMeasuredHeight()) * 100.0f;
                                                l0dVar.N.coordinates.w = ((rectF.width() * scaleX) / td8Var.getMeasuredWidth()) * 100.0f;
                                                l0dVar.N.coordinates.h = ((rectF.height() * scaleY) / td8Var.getMeasuredHeight()) * 100.0f;
                                                l0dVar.N.coordinates.rotation = ((-l0dVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = l0dVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (jb4Var instanceof yj6) {
                                                yj6 yj6Var = (yj6) jb4Var;
                                                nj6 nj6Var2 = yj6Var.v0;
                                                l0dVar.a = (byte) 7;
                                                if (nj6Var2.e()) {
                                                    l0dVar.b = (byte) nj6Var2.getPreviewType();
                                                } else {
                                                    l0dVar.b = (byte) yj6Var.getType();
                                                }
                                                l0dVar.f = nj6Var2.getWidth();
                                                l0dVar.g = nj6Var2.getHeight();
                                                l0dVar.l = yj6Var.y0 ? yj6Var.getColor() : 0;
                                                l0dVar.Q = nj6Var2.e;
                                                l0dVar.a0 = yj6Var.z0;
                                                boolean z13 = nj6Var2.V;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = nj6Var2.a0;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        wz5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.U, false);
                                                    }
                                                    mj6 mj6Var = l0dVar.a0;
                                                    mj6Var.a |= 4;
                                                    mj6Var.i = nj6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                l0dVar.N = tL_mediaAreaUrl;
                                                mj6 mj6Var2 = yj6Var.z0;
                                                if (mj6Var2 != null) {
                                                    TLRPC.WebPage webPage = mj6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? yj6Var.z0.c : yj6Var.z0.d.url;
                                                    l0dVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (jb4Var instanceof nl9) {
                                                    nl9 nl9Var2 = (nl9) jb4Var;
                                                    l0dVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    l0dVar.N = tL_mediaAreaSuggestedReaction;
                                                    pm9 currentReaction = nl9Var2.getCurrentReaction();
                                                    if (currentReaction.f != null) {
                                                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                                                        tL_reactionEmoji.emoticon = currentReaction.f;
                                                        tL_reactionCustomEmoji = tL_reactionEmoji;
                                                    } else {
                                                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                                                        tL_reactionCustomEmoji2.document_id = currentReaction.g;
                                                        tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                                                    }
                                                    tL_mediaAreaSuggestedReaction.reaction = tL_reactionCustomEmoji;
                                                    l0dVar.N.dark = nl9Var2.w0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = l0dVar.N;
                                                    mediaArea4.flipped = nl9Var2.D0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (jb4Var instanceof r7a) {
                                                    r7a r7aVar = (r7a) jb4Var;
                                                    c6b baseSize3 = r7aVar.getBaseSize();
                                                    l0dVar.f = baseSize3.a;
                                                    l0dVar.g = baseSize3.b;
                                                    l0dVar.a = (byte) 5;
                                                    if (bsbVar != null) {
                                                        l0dVar.j = bsbVar.o0.getAbsolutePath();
                                                        l0dVar.R = bsbVar.r0;
                                                        long j = bsbVar.q0;
                                                        l0dVar.U = j;
                                                        float f7 = j;
                                                        l0dVar.S = (long) (bsbVar.s0 * f7);
                                                        l0dVar.T = (long) (bsbVar.t0 * f7);
                                                    }
                                                    l0dVar.b = (byte) 4;
                                                    if (r7aVar.w0) {
                                                        l0dVar.b = (byte) 6;
                                                    }
                                                } else if (jb4Var instanceof ph7) {
                                                    ph7 ph7Var3 = (ph7) jb4Var;
                                                    ih7 ih7Var3 = ph7Var3.v0;
                                                    ArrayList arrayList3 = ph7Var3.x0;
                                                    jh7 jh7Var2 = ph7Var3.w0;
                                                    l0dVar.a = (byte) 6;
                                                    int width = ph7Var3.getWidth();
                                                    l0dVar.q = width;
                                                    l0dVar.f = width;
                                                    int height = ph7Var3.getHeight();
                                                    l0dVar.r = height;
                                                    l0dVar.g = height;
                                                    fi7 fi7Var = arrayList3.size() > 0 ? (fi7) arrayList3.get(0) : null;
                                                    if (fi7Var != null && (message = fi7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            l0dVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= jh7Var2.getChildCount()) {
                                                                    pj2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = jh7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof pj2) {
                                                                    pj2Var = (pj2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (pj2Var == null || (oebVar = pj2Var.H0) == null || (imageReceiver3 = oebVar.d) == null) {
                                                                ph7Var = ph7Var3;
                                                                ih7Var = ih7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (bsbVar != null) {
                                                                        Matrix matrix = bsbVar.n0;
                                                                        if (bsbVar.K) {
                                                                            matrix.reset();
                                                                            if (jh7Var2.getChildCount() == 1) {
                                                                                view3 = jh7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof eg2 ? ((eg2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.Q0 / Math.max(1, bsbVar.k0), imageReceiver2.R0 / Math.max(1, bsbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((bsbVar.k0 * max) / 2.0f), imageReceiver2.r() - ((bsbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(ih7Var.getX(), ih7Var.getY());
                                                                                matrix.postTranslate(jh7Var2.getX(), jh7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(ph7Var.getScaleX(), ph7Var.getScaleY(), ph7Var.getPivotX(), ph7Var.getPivotY());
                                                                                matrix.postRotate(ph7Var.getRotation(), ph7Var.getPivotX(), ph7Var.getPivotY());
                                                                                matrix.postTranslate(ph7Var.getX(), ph7Var.getY());
                                                                                matrix.postScale(1.0f / td8Var.getWidth(), 1.0f / td8Var.getHeight());
                                                                                matrix.postScale(bsbVar.i0, bsbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(l0dVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                l0dVar.q = view.getWidth();
                                                                l0dVar.r = view.getHeight();
                                                                l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                                                l0dVar.g = (view.getHeight() * scaleY2) / td8Var.getMeasuredHeight();
                                                                l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / td8Var.getMeasuredWidth();
                                                                l0dVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / td8Var.getMeasuredHeight();
                                                                l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                l0dVar.y = ((view.getWidth() / 2.0f) + x2) / td8Var.getMeasuredWidth();
                                                                l0dVar.z = ((view.getHeight() / 2.0f) + y2) / td8Var.getMeasuredHeight();
                                                                l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                                                l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                                                l0dVar.v = scaleX;
                                                                if (jb4Var instanceof ph7) {
                                                                }
                                                                mediaArea = l0dVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.u0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ygb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = cn.M(110.0f);
                                                                    float q = imageReceiver3.q() + pj2Var.getX() + jh7Var2.getX() + pj2Var.C0;
                                                                    float r2 = imageReceiver3.r() + pj2Var.getY() + jh7Var2.getY() + pj2Var.D0;
                                                                    l0d l0dVar2 = new l0d();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    l0dVar2.a = (byte) 0;
                                                                    l0dVar2.f = M;
                                                                    l0dVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    l0dVar2.B = document2;
                                                                    l0dVar2.C = starGift;
                                                                    ok4.I(hwc.w0);
                                                                    l0dVar2.j = ok4.N(document2, true).getAbsolutePath();
                                                                    if (fi7.U2(document2, true) || o0(document2)) {
                                                                        boolean U25 = fi7.U2(document2, true);
                                                                        l0dVar2.b = (byte) (l0dVar2.b | (U25 ? (byte) 1 : (byte) 4));
                                                                        vj9 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (U25 || o0(document2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            xd8Var.K0 = xd8Var.K0.multiply(valueOf3).divide(xd8Var.K0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    l0dVar2.q = i15;
                                                                    l0dVar2.r = i15;
                                                                    l0dVar2.f = (M * scaleX2) / td8Var.getMeasuredWidth();
                                                                    l0dVar2.g = (M * scaleY3) / td8Var.getMeasuredHeight();
                                                                    l0dVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    l0dVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float x5 = xyb.x(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    ph7Var = ph7Var3;
                                                                    ih7Var = ih7Var3;
                                                                    view = childAt;
                                                                    double d2 = x5;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x6 = xyb.x(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    l0dVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x6)) + l0dVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x6) + (Math.sin(rotation) * d2) + l0dVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + l0dVar2.c;
                                                                    l0dVar2.c = f9;
                                                                    l0dVar2.d = (f8 * scaleY3) + cos;
                                                                    l0dVar2.c = f9 / td8Var.getMeasuredWidth();
                                                                    l0dVar2.d /= td8Var.getMeasuredHeight();
                                                                    l0dVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    l0dVar2.v = scaleX2;
                                                                    arrayList.add(l0dVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    ph7Var = ph7Var3;
                                                                    ih7Var = ih7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(l0dVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                l0dVar.q = view.getWidth();
                                                                l0dVar.r = view.getHeight();
                                                                l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                                                l0dVar.g = (view.getHeight() * scaleY22) / td8Var.getMeasuredHeight();
                                                                l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / td8Var.getMeasuredWidth();
                                                                l0dVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / td8Var.getMeasuredHeight();
                                                                l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                l0dVar.y = ((view.getWidth() / 2.0f) + x22) / td8Var.getMeasuredWidth();
                                                                l0dVar.z = ((view.getHeight() / 2.0f) + y22) / td8Var.getMeasuredHeight();
                                                                l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                                                l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                                                l0dVar.v = scaleX;
                                                                if (jb4Var instanceof ph7) {
                                                                }
                                                                mediaArea = l0dVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    ph7Var = ph7Var3;
                                                    ih7Var = ih7Var3;
                                                    view = childAt;
                                                    if (fi7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        l0dVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) l0dVar.N).channel = pq7.v1(i8).i1(-bsb.p(fi7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) l0dVar.N;
                                                        Boolean C = bsb.C(fi7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? fi7Var.k.fwd_from.channel_post : fi7Var.i1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        l0dVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(l0dVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    l0dVar.q = view.getWidth();
                                                    l0dVar.r = view.getHeight();
                                                    l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                                    l0dVar.g = (view.getHeight() * scaleY222) / td8Var.getMeasuredHeight();
                                                    l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / td8Var.getMeasuredWidth();
                                                    l0dVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / td8Var.getMeasuredHeight();
                                                    l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    l0dVar.y = ((view.getWidth() / 2.0f) + x222) / td8Var.getMeasuredWidth();
                                                    l0dVar.z = ((view.getHeight() / 2.0f) + y222) / td8Var.getMeasuredHeight();
                                                    l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                                    l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                                    l0dVar.v = scaleX;
                                                    if (jb4Var instanceof ph7) {
                                                    }
                                                    mediaArea = l0dVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(l0dVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                l0dVar.q = view.getWidth();
                                                l0dVar.r = view.getHeight();
                                                l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                                l0dVar.g = (view.getHeight() * scaleY2222) / td8Var.getMeasuredHeight();
                                                l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / td8Var.getMeasuredWidth();
                                                l0dVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / td8Var.getMeasuredHeight();
                                                l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                l0dVar.y = ((view.getWidth() / 2.0f) + x2222) / td8Var.getMeasuredWidth();
                                                l0dVar.z = ((view.getHeight() / 2.0f) + y2222) / td8Var.getMeasuredHeight();
                                                l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                                l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                                l0dVar.v = scaleX;
                                                if (jb4Var instanceof ph7) {
                                                }
                                                mediaArea = l0dVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            xd8Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            td8Var2 = td8Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(l0dVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    l0dVar.q = view.getWidth();
                                    l0dVar.r = view.getHeight();
                                    l0dVar.f = (view.getWidth() * scaleX) / td8Var.getMeasuredWidth();
                                    l0dVar.g = (view.getHeight() * scaleY22222) / td8Var.getMeasuredHeight();
                                    l0dVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / td8Var.getMeasuredWidth();
                                    l0dVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / td8Var.getMeasuredHeight();
                                    l0dVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    l0dVar.y = ((view.getWidth() / 2.0f) + x22222) / td8Var.getMeasuredWidth();
                                    l0dVar.z = ((view.getHeight() / 2.0f) + y22222) / td8Var.getMeasuredHeight();
                                    l0dVar.w = l0dVar.q / td8Var.getMeasuredWidth();
                                    l0dVar.x = l0dVar.r / td8Var.getMeasuredHeight();
                                    l0dVar.v = scaleX;
                                    if (jb4Var instanceof ph7) {
                                    }
                                    mediaArea = l0dVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    td8Var = td8Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && l0dVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / td8Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(l0dVar.c * td8Var.getMeasuredWidth(), l0dVar.d * td8Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((l0dVar.f / 2.0f) / view.getScaleX()) * td8Var.getMeasuredWidth(), ((l0dVar.g / 2.0f) / view.getScaleY()) * td8Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof d6c) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof ph7) {
                                                    ph7 ph7Var4 = (ph7) view2;
                                                    jh7 jh7Var3 = ph7Var4.w0;
                                                    boolean z14 = true;
                                                    ph7Var4.z0 = true;
                                                    int i17 = 0;
                                                    while (i17 < jh7Var3.getChildCount()) {
                                                        View childAt3 = jh7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof eg2) {
                                                            ((eg2) childAt3).rd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    ph7Var4.z0 = false;
                                                    int i18 = 0;
                                                    while (i18 < jh7Var3.getChildCount()) {
                                                        View childAt4 = jh7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof eg2) {
                                                            ((eg2) childAt4).rd = z15;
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
                                                Bitmap a = qf1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    tk4.f(e);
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
                                        imageReceiver.u0(true, false);
                                        i7 = i5 + 1;
                                        xd8Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        td8Var2 = td8Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                xd8Var = this;
                                b2 = b;
                                i6 = i3;
                                td8Var2 = td8Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((pf1) jb4Var).y(td8Var2.getMeasuredWidth(), td8Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        td8Var = td8Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        xd8Var = this;
                        b2 = b;
                        i6 = i3;
                        td8Var2 = td8Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = sd8Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        xd8Var.K0 = BigInteger.ONE;
        i2 = 0;
        while (i < td8Var2.getChildCount()) {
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
            p94 p94Var = this.Z1;
            if (p94Var == null || p94Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
            ofFloat.addUpdateListener(new qc8(this, b));
            this.c2 = true;
            ofFloat.addListener(new md8(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        p94 p94Var;
        if (!this.a2 && (p94Var = this.Z1) != null && p94Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override // hb4
    public final boolean o() {
        return !(this.n0 instanceof ph7);
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kf1 kf1Var = this.Q1;
        if (kf1Var != null) {
            kf1Var.f(null);
            lf1 lf1Var = kf1Var.c;
            if (lf1Var != null) {
                lf1Var.e();
                kf1Var.c = null;
            }
            kf1Var.a.o(false);
        }
        this.S1.o(false);
        bm9 bm9Var = this.F1;
        if (bm9Var != null) {
            cn.F2(bm9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ff1 ff1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = cn.q.y;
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
        jb4 jb4Var = this.n0;
        if (jb4Var != null) {
            jb4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        kf1 kf1Var = this.Q1;
        if (kf1Var != null && (ff1Var = kf1Var.e) != null) {
            ff1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        hd8 hd8Var = this.w0;
        hd8Var.setPadding(hd8Var.getPaddingLeft(), cn.M(12.0f), hd8Var.getPaddingRight(), hd8Var.getPaddingBottom());
        measureChild(hd8Var, i, i2);
        this.k0 = false;
        if (cn.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (cn.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // hb4
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(vn8 vn8Var, Integer num) {
        vn8Var.h(num.intValue(), true);
        vn8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(vn8Var.d());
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

    @Override // gc8
    public final void s(v31 v31Var) {
        boolean z = v31Var instanceof p31;
        ae8 ae8Var = this.H0;
        if (z || (v31Var instanceof r31)) {
            ae8Var.b(0.4f, 1.75f);
        } else {
            ae8Var.b(0.05f, 1.0f);
        }
        ae8Var.setDrawCenter(!(v31Var instanceof u31));
        sd8 sd8Var = this.s0;
        if (sd8Var.getCurrentBrush() instanceof u31) {
            this.G0 = true;
        }
        sd8Var.setBrush(v31Var);
        s0c s0cVar = this.g1;
        int i = s0cVar.a;
        s0cVar.a = vn8.e(this.l1).c();
        s0cVar.c = this.I0.get();
        y0(s0cVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(to0 to0Var) {
        this.K1 = to0Var;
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
            td8 td8Var = this.v0;
            if (i >= td8Var.getChildCount()) {
                return;
            }
            View childAt = td8Var.getChildAt(i);
            if (childAt instanceof mnb) {
                ImageReceiver imageReceiver = ((mnb) childAt).C0;
                vj9 x = imageReceiver.x();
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

    @Override // cc8
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            jb4 jb4Var = this.n0;
            if (jb4Var instanceof d6c) {
                this.u1.e = true;
                cn.I3(((d6c) jb4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new hz6((Object) this, (byte) 12), 350L);
        nd8 nd8Var = new nd8(this, getContext(), this.m1, i);
        this.U1 = nd8Var;
        rvb rvbVar = this.s1;
        Objects.requireNonNull(rvbVar);
        nd8Var.v1 = new o35((Object) rvbVar, (byte) 28);
        boolean[] zArr = {true};
        nd8Var.setOnDismissListener(new hb6(this, zArr, i, (byte) 1));
        nd8Var.x1 = new bd8(this);
        nd8Var.F0(new q(this, zArr, nd8Var, (byte) 2));
        nd8Var.show();
        s0(true);
    }

    @Override // hb4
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

    public final void u0(jb4 jb4Var) {
        this.h0.b(jb4Var.getUUID(), new yc8(this, jb4Var, (byte) 0));
    }

    @Override // i6b, e8c
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override // hb4
    public final int[] v(jb4 jb4Var) {
        int i = (int) jb4Var.getPosition().x;
        int[] iArr = this.Y1;
        iArr[0] = i;
        iArr[1] = (int) jb4Var.getPosition().y;
        return iArr;
    }

    public final void v0(jb4 jb4Var) {
        jb4 jb4Var2 = this.n0;
        if (jb4Var == jb4Var2 && jb4Var2 != null) {
            jb4Var2.l(jb4Var2.r0, false);
            x0(null, true);
            if (jb4Var instanceof d6c) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(jb4Var);
        W();
        if (jb4Var != null) {
            UUID uuid = jb4Var.getUUID();
            huc hucVar = this.h0;
            hucVar.b.remove(uuid);
            hucVar.c.remove(uuid);
            cn.g3(new bpc(hucVar, (byte) 5));
        }
        ae8 ae8Var = this.H0;
        up4 up4Var = this.I0;
        ae8Var.setValueOverride(up4Var);
        ae8Var.setShowPreview(true);
        float f = up4Var.get();
        s0c s0cVar = this.g1;
        s0cVar.c = f;
        y0(s0cVar, null, false);
        if (this.X1 || !(jb4Var instanceof r7a)) {
            return;
        }
        svb svbVar = ((xub) this).k2;
        ivb ivbVar = svbVar.b1;
        if (ivbVar != null) {
            ivbVar.s(null, null, true);
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            xubVar.h0();
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null) {
            jvbVar.setHasRoundVideo(false);
        }
        bsb bsbVar = svbVar.O1;
        if (bsbVar != null) {
            File file = bsbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bsbVar = svbVar.O1;
                bsbVar.o0 = null;
            }
            if (bsbVar.p0 != null) {
                try {
                    new File(svbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                svbVar.O1.p0 = null;
            }
        }
    }

    @Override // gc8
    public final vn8 w() {
        return vn8.e(this.l1);
    }

    public final void w0(jb4 jb4Var) {
        x0(jb4Var, true);
    }

    public final boolean x0(jb4 jb4Var, boolean z) {
        boolean z2;
        kdc kdcVar;
        kdc kdcVar2;
        bm9 bm9Var;
        int i;
        boolean z3 = jb4Var instanceof d6c;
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
            d6c d6cVar = (d6c) jb4Var;
            int gravity = d6cVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ec8 ec8Var = this.P0;
            ec8Var.setAlignment(i2);
            nc8 typeface = d6cVar.getTypeface();
            if (typeface != null) {
                ec8Var.setTypeface(typeface.a);
            }
            ec8Var.e(d6cVar.getType(), true);
            this.y0.invalidate();
        }
        jb4 jb4Var2 = this.n0;
        if (jb4Var2 == null) {
            z2 = false;
        } else {
            if (jb4Var2 == jb4Var) {
                if (!jb4Var.i0) {
                    if (jb4Var instanceof dr6) {
                        dr6 dr6Var = (dr6) jb4Var;
                        dr6Var.setType((dr6Var.getType() + 1) % dr6Var.getTypesCount());
                        return true;
                    }
                    if (jb4Var instanceof wkd) {
                        wkd wkdVar = (wkd) jb4Var;
                        wkdVar.setType((wkdVar.getType() + 1) % wkdVar.getTypesCount());
                        return true;
                    }
                    if (jb4Var instanceof yj6) {
                        yj6 yj6Var = (yj6) jb4Var;
                        nj6 nj6Var = yj6Var.v0;
                        if (nj6Var.e()) {
                            nj6Var.setPreviewType(nj6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        yj6Var.setType(yj6Var.getNextType());
                        return true;
                    }
                    if (!this.o0) {
                        if (jb4Var instanceof d6c) {
                            this.q0 = true;
                            i0();
                            return true;
                        }
                        if (!(jb4Var instanceof nl9)) {
                            G0(jb4Var2);
                            return true;
                        }
                        nl9 nl9Var = (nl9) jb4Var;
                        if (this.I1 && this.G1 == jb4Var) {
                            nl9Var.q(true);
                            return true;
                        }
                        nl9 nl9Var2 = this.G1;
                        if (nl9Var2 != null && nl9Var2 != nl9Var && (bm9Var = this.F1) != null) {
                            bm9Var.animate().alpha(0.0f).setListener(new kd8(bm9Var, r2));
                            this.F1 = null;
                            this.I1 = false;
                            this.H1 = 0.0f;
                        }
                        if (this.F1 == null) {
                            bm9 bm9Var2 = new bm9(2, this.l1, new lx0(new cb3(), b), getContext(), LaunchActivity.R());
                            this.F1 = bm9Var2;
                            xo0 xo0Var = new xo0(this.K1, bm9Var2, 0, false);
                            this.F1.setPadding(0, cn.M(22.0f), 0, cn.M(22.0f));
                            this.s1.addView(this.F1, mgf.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(or2.p(-16777216, j38.E1));
                            this.F1.setDelegate(new ld8(this, xo0Var, paint));
                            this.F1.m(null, null, true);
                        }
                        this.F1.setFragment(LaunchActivity.R());
                        this.G1 = nl9Var;
                        I0(true);
                        return true;
                    }
                    if (jb4Var2 instanceof d6c) {
                        cn.I3(((d6c) jb4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            jb4Var2.l(jb4Var2.r0, false);
            jb4 jb4Var3 = this.n0;
            if (jb4Var3 instanceof d6c) {
                ((d6c) jb4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    cn.x1(((d6c) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((jb4Var3 instanceof r7a) && (kdcVar2 = ((xub) this).k2.d1) != null) {
                kdcVar2.r(false);
            }
            z2 = true;
        }
        jb4 jb4Var4 = this.n0;
        this.n0 = jb4Var;
        if ((jb4Var4 instanceof d6c) && TextUtils.isEmpty(((d6c) jb4Var4).getText()) && !(jb4Var4 instanceof pf1)) {
            v0(jb4Var4);
        }
        jb4 jb4Var5 = this.n0;
        if (jb4Var4 != jb4Var5 && (jb4Var5 instanceof r7a) && (kdcVar = ((xub) this).k2.d1) != null) {
            kdcVar.r(true);
        }
        jb4 jb4Var6 = this.n0;
        up4 up4Var = this.I0;
        s0c s0cVar = this.g1;
        ae8 ae8Var = this.H0;
        if (jb4Var6 != null) {
            hd8 hd8Var = this.u0;
            jb4Var6.r0 = hd8Var;
            jb4Var6.l(hd8Var, true);
            jb4 jb4Var7 = this.n0;
            if (jb4Var7 instanceof d6c) {
                d6c d6cVar2 = (d6c) jb4Var7;
                d6cVar2.getSwatch().c = s0cVar.c;
                d6cVar2.E0 = false;
                z0(d6cVar2.getSwatch());
                float f = (int) (this.l0.a / 9.0f);
                setTextWeightRange(d6cVar2);
                ae8Var.setValueOverride(new mb6(d6cVar2, f, z4 ? (byte) 1 : (byte) 0));
                ae8Var.setShowPreview(false);
            } else {
                ae8Var.setValueOverride(up4Var);
                ae8Var.setShowPreview(true);
                s0cVar.c = up4Var.get();
                y0(s0cVar, null, false);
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
            ae8Var.setValueOverride(up4Var);
            ae8Var.setShowPreview(true);
            s0cVar.c = up4Var.get();
            y0(s0cVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(s0c s0cVar, Integer num, boolean z) {
        s0c s0cVar2 = this.g1;
        if (s0cVar2 != s0cVar) {
            s0cVar2.a = s0cVar.a;
            s0cVar2.b = s0cVar.b;
            s0cVar2.c = s0cVar.c;
            int i = this.l1;
            vn8.e(i).h(s0cVar.a, true);
            vn8.e(i).j(s0cVar.c);
        }
        int i2 = s0cVar.a;
        sd8 sd8Var = this.s0;
        sd8Var.setColor(i2);
        sd8Var.setBrushSize(s0cVar.c);
        int i3 = s0cVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            gd8 gd8Var = this.x0;
            if (gd8Var != null) {
                gd8Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new fa4(this, num, i3, b));
            duration.start();
        }
        jb4 jb4Var = this.n0;
        if (jb4Var instanceof d6c) {
            if (this.P1) {
                return;
            }
            ((d6c) jb4Var).setSwatch(new s0c(s0cVar.b, s0cVar.c, s0cVar.a));
            return;
        }
        if (z) {
            if (jb4Var instanceof dr6) {
                ((dr6) jb4Var).setColor(s0cVar.a);
                ((dr6) this.n0).setType(3);
            } else if (jb4Var instanceof wkd) {
                ((wkd) jb4Var).setColor(s0cVar.a);
                ((wkd) this.n0).setType(3);
            } else if (jb4Var instanceof yj6) {
                ((yj6) jb4Var).setColor(s0cVar.a);
                ((yj6) this.n0).setType(0);
            }
        }
    }

    @Override // gc8
    public final void z() {
        H0(new zc8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(s0c s0cVar) {
        y0(s0cVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
