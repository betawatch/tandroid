// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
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
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class zb6 extends j6b implements gc8, hb4, cc8, h6b, f38 {
    public final sb6 A0;
    public final vn8 A1;
    public final wb B0;
    public boolean B1;
    public final b6 C0;
    public float C1;
    public final tb6 D0;
    public boolean D1;
    public t7c E0;
    public final kf1 E1;
    public final ub6 F0;
    public nb6 F1;
    public final vb6 G0;
    public final lo4 G1;
    public final ub6 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final io I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public io0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public p94 O1;
    public final ae8 P0;
    public boolean P1;
    public final oo4 Q0;
    public boolean Q1;
    public ArrayList R0;
    public boolean R1;
    public final int S0;
    public int S1;
    public BigInteger T0;
    public int T1;
    public TextView U0;
    public int U1;
    public TextView V0;
    public int V1;
    public TextView W0;
    public boolean W1;
    public final hc8 X0;
    public final ec8 Y0;
    public final pc8 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final ub8 e0;
    public final TextView e1;
    public final zb8 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final huc j0;
    public boolean j1;
    public final qv3 k0;
    public g9b k1;
    public final s17 l0;
    public final lb6 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final s0c p1;
    public float q0;
    public boolean q1;
    public float r0;
    public g9b r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public c6b v0;
    public final za6 v1;
    public jb4 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [int] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, sq8] */
    /* JADX WARN: Type inference failed for: r1v22, types: [d6c] */
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, mnb, pb6] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, ub6] */
    /* JADX WARN: Type inference failed for: r31v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, cc8, gc8, h6b, i6b, zb6] */
    /* JADX WARN: Type inference failed for: r5v4, types: [za6] */
    /* JADX WARN: Type inference failed for: r5v59, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v88 */
    public zb6(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, s17 s17Var, vq8 vq8Var, final h8c h8cVar) {
        super(context, activity);
        int i3;
        r24[] r24VarArr;
        pf1 pf1Var;
        boolean z = false;
        this.K0 = 0;
        this.L0 = -1;
        final ft8 ft8Var = (ft8) this;
        this.Q0 = new oo4((Object) ft8Var, (byte) 12);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        s0c s0cVar = new s0c(1.0f, 0.016773745f, -1);
        this.p1 = s0cVar;
        this.t1 = new Paint(1);
        lo4 lo4Var = new lo4((Object) ft8Var, (byte) 13);
        this.G1 = lo4Var;
        this.H1 = false;
        this.I1 = new io(350L, (View) this, m93.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new z04(ft8Var, (byte) 20);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        kf1 kf1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) ? new kf1(captionsVideoFile, lo4Var) : null;
        this.E1 = kf1Var;
        byte b = 4;
        if (kf1Var != null) {
            kf1Var.d = new u46(ft8Var, b);
        }
        this.v1 = new h8c() { // from class: za6
            @Override // h8c
            public final boolean a() {
                return l8c.I.o();
            }

            @Override // h8c
            public final ColorFilter b() {
                return l8c.p3;
            }

            @Override // h8c
            public final Paint c(String str) {
                return l8c.W0(str);
            }

            @Override // h8c
            public final mra d() {
                return l8c.X;
            }

            @Override // h8c
            public final boolean e() {
                return yxa.B0;
            }

            @Override // h8c
            public final int f(int i4) {
                return h(i4);
            }

            @Override // h8c
            public final boolean g() {
                return false;
            }

            @Override // h8c
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // h8c
            public final int h(int i4) {
                if (i4 == l8c.A8) {
                    return -14145495;
                }
                if (i4 == l8c.y8) {
                    return -1;
                }
                if (i4 == l8c.b5) {
                    return -14737633;
                }
                if (i4 == l8c.d5) {
                    return -592138;
                }
                if (i4 == l8c.l5) {
                    return -8553091;
                }
                if (i4 == l8c.tf) {
                    return -16777216;
                }
                if (i4 == l8c.wf) {
                    return -1610612736;
                }
                if (i4 == l8c.zf || i4 == l8c.Df || i4 == l8c.yf) {
                    return -9539985;
                }
                if (i4 == l8c.A6) {
                    return -1;
                }
                int i5 = l8c.vi;
                if (i4 == i5) {
                    return -11754001;
                }
                if (i4 == l8c.c6) {
                    return 536870911;
                }
                if (i4 == l8c.oi || i4 == l8c.ni || i4 == l8c.pi) {
                    return -1;
                }
                if (i4 == l8c.qi) {
                    return 352321535;
                }
                if (i4 == l8c.vf || i4 == i5) {
                    return -7895161;
                }
                if (i4 == l8c.uf) {
                    return 780633991;
                }
                if (i4 == l8c.U6) {
                    return -15921907;
                }
                if (i4 == l8c.g7) {
                    return -12500671;
                }
                if (i4 == l8c.f7) {
                    return -13133079;
                }
                if (i4 == l8c.h7) {
                    return -1;
                }
                if (i4 == l8c.X5) {
                    return -15198183;
                }
                if (i4 == l8c.X6) {
                    return -16777216;
                }
                h8c h8cVar2 = h8c.this;
                return h8cVar2 != null ? h8cVar2.h(i4) : l8c.v0(null, i4, false);
            }

            @Override // h8c
            public final int j(int i4) {
                return h(i4);
            }

            @Override // h8c
            public final void i(int i4, int i5) {
            }
        };
        this.l0 = s17Var;
        this.z0 = context instanceof BubbleActivity;
        vn8 e = vn8.e(i);
        this.A1 = e;
        e.i(0, true);
        s0cVar.a = e.c();
        s0cVar.c = e.i;
        qv3 qv3Var = new qv3("Paint", true);
        this.k0 = qv3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        huc hucVar = new huc();
        this.j0 = hucVar;
        byte b2 = 2;
        hucVar.a = new g75((Object) ft8Var, (byte) 19);
        sb6 sb6Var = new sb6(ft8Var, context, new he8(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = sb6Var;
        sb6Var.setDelegate(new aj4(ft8Var, vq8Var, z, (byte) 9));
        sb6Var.setUndoStore(hucVar);
        sb6Var.setQueue(qv3Var);
        sb6Var.setVisibility(4);
        addView(sb6Var, mgf.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, ft8Var);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, mgf.e(-1, -1, 51));
        tb6 tb6Var = new tb6(ft8Var, context, new ei3(ft8Var));
        this.D0 = tb6Var;
        addView(tb6Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            pf1 pf1Var2 = null;
            while (i4 < size) {
                l0d l0dVar = (l0d) arrayList.get(i4);
                byte b3 = l0dVar.a;
                if (b3 == 0) {
                    ?? Y = Y(l0dVar.C, l0dVar.B, z);
                    if ((l0dVar.b & 2) != 0) {
                        Y.r(z);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = l0dVar.q;
                    layoutParams.height = l0dVar.r;
                    i3 = size;
                    pf1Var = Y;
                } else if (b3 != 11) {
                    i3 = size;
                    if (b3 == 1) {
                        ?? Z = Z(z);
                        Z.setType(l0dVar.b);
                        Z.setTypeface(l0dVar.n);
                        Z.setBaseFontSize(l0dVar.m);
                        SpannableString spannableString = new SpannableString(l0dVar.j);
                        ArrayList arrayList2 = l0dVar.k;
                        int size2 = arrayList2.size();
                        ?? r5 = arrayList2;
                        for (?? r11 = z; r11 < size2; r11++) {
                            k0d k0dVar = (k0d) r5.get(r11);
                            Object obj = r5;
                            co coVar = new co(k0dVar.document_id, Z.getFontMetricsInt());
                            int i5 = k0dVar.offset;
                            spannableString.setSpan(coVar, i5, k0dVar.length + i5, 33);
                            size2 = size2;
                            r5 = obj;
                        }
                        CharSequence m = u24.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (r24VarArr = (r24[]) ((Spanned) m).getSpans(0, m.length(), r24.class)) != null) {
                            for (r24 r24Var : r24VarArr) {
                                r24Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, l0dVar.p);
                        s0c swatch = Z.getSwatch();
                        swatch.a = l0dVar.l;
                        Z.setSwatch(swatch);
                        pf1Var = Z;
                    } else {
                        byte b4 = b2;
                        if (b3 == b4) {
                            ?? X = X(l0dVar.j, false);
                            X.G0 = false;
                            if ((l0dVar.b & b4) != 0) {
                                X.r(false);
                            }
                            if ((l0dVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = l0dVar.q;
                            layoutParams2.height = l0dVar.r;
                            pf1Var = X;
                        } else {
                            i4++;
                            size = i3;
                            z = false;
                            b2 = 2;
                        }
                    }
                } else if (pf1Var2 != null) {
                    i3 = size;
                    pf1Var2.u(l0dVar.V, l0dVar.W, l0dVar.j, l0dVar.X);
                    i4++;
                    size = i3;
                    z = false;
                    b2 = 2;
                } else {
                    i3 = size;
                    pf1 W = W();
                    W.setType(l0dVar.b);
                    W.setTypeface(l0dVar.n);
                    W.setBaseFontSize(l0dVar.m);
                    q0(W, l0dVar.p);
                    s0c swatch2 = W.getSwatch();
                    swatch2.a = l0dVar.l;
                    W.setSwatch(swatch2);
                    W.u(l0dVar.V, l0dVar.W, l0dVar.j, l0dVar.X);
                    pf1Var2 = W;
                    pf1Var = W;
                }
                pf1Var.setX((l0dVar.c * this.v0.a) - (((1.0f - l0dVar.v) * l0dVar.q) / 2.0f));
                pf1Var.setY((l0dVar.d * this.v0.b) - (((1.0f - l0dVar.v) * l0dVar.r) / 2.0f));
                pf1Var.setPosition(new PointF((l0dVar.q / 2.0f) + pf1Var.getX(), (l0dVar.r / 2.0f) + pf1Var.getY()));
                pf1Var.setScale(l0dVar.v);
                pf1Var.setRotation((float) (((-l0dVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                size = i3;
                z = false;
                b2 = 2;
            }
        }
        this.D0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.C0 = b6Var;
        addView(b6Var);
        ?? ub6Var = new ub6(ft8Var, context, (byte) 0);
        this.F0 = ub6Var;
        ub6Var.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        ub6Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(ub6Var, mgf.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        final byte b5 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ab6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                ft8 ft8Var2 = ft8Var;
                switch (b6) {
                    case 0:
                        sb6 sb6Var2 = ft8Var2.A0;
                        if (sb6Var2 != null && (sb6Var2.getCurrentBrush() instanceof u31)) {
                            sb6Var2.b();
                            ft8Var2.X0.setSelectedIndex(1);
                            ft8Var2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            ft8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        sb6 sb6Var3 = ft8Var2.A0;
                        huc hucVar2 = ft8Var2.j0;
                        if (hucVar2.a()) {
                            if (sb6Var3 != null && (sb6Var3.getCurrentBrush() instanceof u31)) {
                                sb6Var3.b();
                                ft8Var2.X0.setSelectedIndex(1);
                                ft8Var2.s((v31) v31.a.get(0));
                            }
                            sb6Var3.a();
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            ft8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        jb4 jb4Var = ft8Var2.w0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (ft8Var2.P1) {
                            ft8Var2.c0(false);
                        }
                        ft8Var2.m0(ft8Var2.w0);
                        ft8Var2.n0(null, true);
                        break;
                    default:
                        ft8Var2.n0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        ub6Var.addView(imageView, mgf.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(l8c.d0(822083583, 7, -1));
        linearLayout.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131746829, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, mgf.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, mgf.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new q30((byte) 8));
        ub6Var.addView(linearLayout, mgf.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(l8c.d0(822083583, 7, -1));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setText(xo6.M0(2131746841, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        final byte b6 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: ab6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b6;
                ft8 ft8Var2 = ft8Var;
                switch (b62) {
                    case 0:
                        sb6 sb6Var2 = ft8Var2.A0;
                        if (sb6Var2 != null && (sb6Var2.getCurrentBrush() instanceof u31)) {
                            sb6Var2.b();
                            ft8Var2.X0.setSelectedIndex(1);
                            ft8Var2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            ft8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        sb6 sb6Var3 = ft8Var2.A0;
                        huc hucVar2 = ft8Var2.j0;
                        if (hucVar2.a()) {
                            if (sb6Var3 != null && (sb6Var3.getCurrentBrush() instanceof u31)) {
                                sb6Var3.b();
                                ft8Var2.X0.setSelectedIndex(1);
                                ft8Var2.s((v31) v31.a.get(0));
                            }
                            sb6Var3.a();
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            ft8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        jb4 jb4Var = ft8Var2.w0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (ft8Var2.P1) {
                            ft8Var2.c0(false);
                        }
                        ft8Var2.m0(ft8Var2.w0);
                        ft8Var2.n0(null, true);
                        break;
                    default:
                        ft8Var2.n0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        ub6Var.addView(textView2, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(l8c.d0(822083583, 7, -1));
        textView3.setText(xo6.M0(2131752024, null));
        textView3.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 16.0f);
        final byte b7 = 2;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: ab6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b7;
                ft8 ft8Var2 = ft8Var;
                switch (b62) {
                    case 0:
                        sb6 sb6Var2 = ft8Var2.A0;
                        if (sb6Var2 != null && (sb6Var2.getCurrentBrush() instanceof u31)) {
                            sb6Var2.b();
                            ft8Var2.X0.setSelectedIndex(1);
                            ft8Var2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            ft8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        sb6 sb6Var3 = ft8Var2.A0;
                        huc hucVar2 = ft8Var2.j0;
                        if (hucVar2.a()) {
                            if (sb6Var3 != null && (sb6Var3.getCurrentBrush() instanceof u31)) {
                                sb6Var3.b();
                                ft8Var2.X0.setSelectedIndex(1);
                                ft8Var2.s((v31) v31.a.get(0));
                            }
                            sb6Var3.a();
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            ft8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        jb4 jb4Var = ft8Var2.w0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (ft8Var2.P1) {
                            ft8Var2.c0(false);
                        }
                        ft8Var2.m0(ft8Var2.w0);
                        ft8Var2.n0(null, true);
                        break;
                    default:
                        ft8Var2.n0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        ub6Var.addView(textView3, mgf.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(l8c.d0(822083583, 7, -1));
        textView4.setText(xo6.M0(2131751277, null));
        textView4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 16.0f);
        final byte b8 = 3;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: ab6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b8;
                ft8 ft8Var2 = ft8Var;
                switch (b62) {
                    case 0:
                        sb6 sb6Var2 = ft8Var2.A0;
                        if (sb6Var2 != null && (sb6Var2.getCurrentBrush() instanceof u31)) {
                            sb6Var2.b();
                            ft8Var2.X0.setSelectedIndex(1);
                            ft8Var2.s((v31) v31.a.get(0));
                            break;
                        } else {
                            ft8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        sb6 sb6Var3 = ft8Var2.A0;
                        huc hucVar2 = ft8Var2.j0;
                        if (hucVar2.a()) {
                            if (sb6Var3 != null && (sb6Var3.getCurrentBrush() instanceof u31)) {
                                sb6Var3.b();
                                ft8Var2.X0.setSelectedIndex(1);
                                ft8Var2.s((v31) v31.a.get(0));
                            }
                            sb6Var3.a();
                            hucVar2.c.clear();
                            hucVar2.b.clear();
                            cn.g3(new bpc(hucVar2, (byte) 5));
                            ft8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        jb4 jb4Var = ft8Var2.w0;
                        if (jb4Var instanceof d6c) {
                            cn.x1(((d6c) jb4Var).getFocusedView());
                        }
                        if (ft8Var2.P1) {
                            ft8Var2.c0(false);
                        }
                        ft8Var2.m0(ft8Var2.w0);
                        ft8Var2.n0(null, true);
                        break;
                    default:
                        ft8Var2.n0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        ub6Var.addView(textView4, mgf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        vb6 vb6Var = new vb6(ft8Var, context);
        this.G0 = vb6Var;
        vb6Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), 0);
        vb6Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(vb6Var, mgf.e(-1, j38.o1, 80));
        hc8 hc8Var = new hc8(context, bitmap2 != null);
        this.X0 = hc8Var;
        hc8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        hc8Var.setDelegate(this);
        hc8Var.setSelectedIndex(1);
        vb6Var.addView(hc8Var, mgf.c(48.0f, -1));
        ec8 ec8Var = new ec8(context);
        this.Y0 = ec8Var;
        ec8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ec8Var.setVisibility(8);
        ec8Var.setDelegate(this);
        ec8Var.setAlignment(vn8.e(i).g);
        vb6Var.addView(ec8Var, mgf.c(48.0f, -1));
        ub6 ub6Var2 = new ub6(ft8Var, context, (byte) 1);
        this.H0 = ub6Var2;
        addView(ub6Var2, mgf.c(-1.0f, -1));
        pc8 pc8Var = new pc8(context);
        this.Z0 = pc8Var;
        pc8Var.setVisibility(8);
        pc8Var.setOnItemClickListener(new ep4(ft8Var, (byte) 9));
        ec8Var.setTypefaceListView(pc8Var);
        ub6Var2.addView(pc8Var, mgf.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, cn.M(1.0f)));
        this.h1.setColor(l8c.u0(l8c.A8, this.v1));
        lb6 lb6Var = new lb6(ft8Var, context);
        this.l1 = lb6Var;
        lb6Var.setVisibility(8);
        lb6Var.setColorPalette(vn8.e(i));
        lb6Var.setColorListener(new bb6(ft8Var, (byte) 0));
        vb6Var.addView(lb6Var, mgf.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        ub8 ub8Var = new ub8(context);
        this.e0 = ub8Var;
        ub8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        ub8Var.setBackground(l8c.d0(1090519039, 1, -1));
        vb6Var.addView(ub8Var, mgf.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        zb8 zb8Var = new zb8(context);
        this.f0 = zb8Var;
        zb8Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        zb8Var.setBackground(l8c.d0(1090519039, 1, -1));
        zb8Var.setOnClickListener(new r75(ft8Var, context, bitmap2, (byte) 5));
        vb6Var.addView(zb8Var, mgf.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        ae8 ae8Var = new ae8(context);
        this.P0 = ae8Var;
        ae8Var.setColorSwatch(this.p1);
        ae8Var.setRenderView(this.A0);
        ae8Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        ae8Var.setOnUpdate(new n53((Object) ft8Var, i, (byte) 18));
        addView(ae8Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, mgf.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(cn.M(2.0f));
        o0(this.p1, null);
        s((v31) v31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cn.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cn.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.K0 == 2 ? this.Y0 : this.X0;
    }

    private int getFrameRotation() {
        int i = this.S0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private c6b getPaintingSize() {
        c6b c6bVar = this.v0;
        if (c6bVar != null) {
            return c6bVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = yxa.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        c6b c6bVar2 = new c6b(width, height);
        float f = i;
        c6bVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        c6bVar2.b = floor;
        if (floor > f) {
            c6bVar2.b = f;
            c6bVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = c6bVar2;
        return c6bVar2;
    }

    public static void q0(d6c d6cVar, int i) {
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
    public void setNewColor(int i) {
        s0c s0cVar = this.p1;
        int i2 = s0cVar.a;
        s0cVar.a = i;
        o0(s0cVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ep(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        jb4 jb4Var = this.w0;
        if (jb4Var instanceof d6c) {
            ((d6c) jb4Var).setType(i);
        }
        vn8 e = vn8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(jb4 jb4Var) {
        boolean z = jb4Var instanceof pf1;
        ae8 ae8Var = this.P0;
        if (z) {
            ae8Var.b(0.3f, 1.1f);
        } else {
            ae8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, mgf.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(xo6.M0(2131746839, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = l8c.c6;
        za6 za6Var = this.v1;
        n9c.R(textView2, l8c.d0(l8c.u0(i, za6Var), 7, -1), null, n9c.M(i), za6Var);
        this.U0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(cn.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new ya6(this, (byte) 0));
        this.J0.addView(this.U0, mgf.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(xo6.M0(2131746838, null).toUpperCase());
        n9c.R(this.V0, l8c.d0(l8c.u0(i, za6Var), 7, -1), null, n9c.M(i), za6Var);
        this.V0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.V0.setOnClickListener(new ya6(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(cn.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, mgf.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(xo6.M0(2131746837, null).toUpperCase());
        n9c.R(this.W0, l8c.d0(l8c.u0(i, za6Var), 7, -1), null, n9c.M(i), za6Var);
        this.W0.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(cn.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new ya6(this, (byte) 4));
        this.J0.addView(this.W0, mgf.p(0, -2, 1.0f, 16));
    }

    @Override // hb4
    public final void A(jb4 jb4Var) {
        int[] b0 = b0(jb4Var);
        u0(new jb6(this, jb4Var, (byte) 2), this, 51, b0[0], b0[1] - cn.M(32.0f));
    }

    @Override // cc8
    public final void D() {
        v0(true);
    }

    @Override // h6b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > cn.M(50.0f) && this.Q1 && !cn.E && !cn.S1()) {
            if (z) {
                this.U1 = i;
                pq7.e1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                pq7.e1().edit().putInt("kbd_height", this.T1).commit();
            }
        }
        if (this.P1) {
            int i2 = z ? this.U1 : this.T1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = cn.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                sa6 sa6Var = ((ft8) this).Y1.O1;
                if (sa6Var != null) {
                    sa6Var.a();
                }
                getHeight();
            }
        }
        if (this.V1 == i && this.W1 == z) {
            getHeight();
            return;
        }
        this.V1 = i;
        this.W1 = z;
        boolean z4 = this.Q1;
        jb4 jb4Var = this.w0;
        if (jb4Var instanceof d6c) {
            z2 = ((d6c) jb4Var).getEditText().isFocused() && i > 0;
            this.Q1 = z2;
        } else {
            this.Q1 = false;
            z2 = false;
        }
        if (z2 && this.P1) {
            t0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            sa6 sa6Var2 = ((ft8) this).Y1.O1;
            if (sa6Var2 != null) {
                sa6Var2.a();
            }
        }
        getHeight();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new jb6(this, (jb4) view, (byte) 1)).start();
    }

    public final PointF V() {
        c6b paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) j19.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final pf1 W() {
        ((ft8) this).Y1.k0.isFocusable();
        c6b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        pf1 pf1Var = new pf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new s0c(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        cb6 cb6Var = new cb6(this, (byte) 2);
        pf1Var.B0 = (int) (0.5f * f);
        pf1Var.C0 = (int) (f * 2.0f);
        pf1Var.D0 = cb6Var;
        final byte b = 1;
        pf1Var.E0 = true;
        pf1Var.setStickyX(2);
        pf1Var.setDelegate(this);
        pf1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        pf1Var.setTypeface(vn8.e(this.u1).j);
        pf1Var.setType(3);
        kf1 kf1Var = this.E1;
        if (kf1Var != null) {
            kf1Var.b(pf1Var);
        } else {
            final lo4 lo4Var = this.G1;
            Objects.requireNonNull(lo4Var);
            pf1Var.setPositionProvider(new g75((Object) lo4Var, (byte) 21));
            final byte b2 = 0;
            pf1Var.setOnEditing(new kyc() { // from class: kb6
                @Override // kyc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            lo4Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            lo4Var.y0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            pf1Var.setOnSeek(new kyc() { // from class: kb6
                @Override // kyc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            lo4Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            lo4Var.y0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.D0.addView(pf1Var, mgf.c(-2.0f, -2));
        q0(pf1Var, 1);
        s17 s17Var = this.l0;
        if (s17Var != null) {
            pf1Var.j(1.0f / s17Var.c);
            pf1Var.f(-(s17Var.k + s17Var.d));
        }
        return pf1Var;
    }

    public final sq8 X(String str, boolean z) {
        float f;
        c6b c6bVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            tk4.g(e, true);
            f = 1.0f;
        }
        tb6 tb6Var = this.D0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(tb6Var.getMeasuredWidth() * 0.5d);
            c6bVar = new c6b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(tb6Var.getMeasuredHeight() * 0.5d);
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
        tb6Var.addView(sq8Var);
        if (z) {
            l0(sq8Var);
            n0(sq8Var, true);
        }
        return sq8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pb6 Y(Object obj, TLRPC.Document document, boolean z) {
        TLRPC.TL_maskCoords tL_maskCoords;
        float f;
        yb6 yb6Var;
        double d;
        yb6 yb6Var2;
        PointF pointF;
        boolean N4;
        ArrayList arrayList;
        kp8 kp8Var;
        yb6 yb6Var3;
        int i;
        float f2;
        int i2 = 0;
        while (true) {
            if (i2 >= document.attributes.size()) {
                tL_maskCoords = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                tL_maskCoords = documentAttribute.mask_coords;
                break;
            }
            i2++;
        }
        float f3 = 0.75f;
        s17 s17Var = this.l0;
        if (s17Var != null) {
            f = -(s17Var.k + s17Var.d);
            f3 = 0.75f / s17Var.c;
        } else {
            f = 0.0f;
        }
        yb6 yb6Var4 = new yb6(V(), f3, f);
        tb6 tb6Var = this.D0;
        if (tL_maskCoords == null || (arrayList = this.R0) == null || arrayList.size() == 0) {
            yb6Var = yb6Var4;
            d = 0.5d;
        } else {
            int i3 = tL_maskCoords.n;
            long j = document.id;
            if (i3 >= 0 && i3 <= 3 && !this.R0.isEmpty()) {
                int size = this.R0.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    kp8 kp8Var2 = (kp8) this.R0.get(nextInt);
                    if (kp8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = kp8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < tb6Var.getChildCount()) {
                            View childAt = tb6Var.getChildAt(i5);
                            kp8 kp8Var3 = kp8Var2;
                            if (childAt instanceof mnb) {
                                mnb mnbVar = (mnb) childAt;
                                if (mnbVar.getAnchor() == i3) {
                                    PointF position = mnbVar.getPosition();
                                    yb6Var3 = yb6Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == mnbVar.getSticker().id || this.R0.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    kp8Var2 = kp8Var3;
                                    yb6Var4 = yb6Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            yb6Var3 = yb6Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            kp8Var2 = kp8Var3;
                            yb6Var4 = yb6Var3;
                            size = i;
                            f4 = f2;
                        }
                        yb6Var = yb6Var4;
                        kp8Var = kp8Var2;
                        break loop1;
                    }
                    yb6Var3 = yb6Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    yb6Var4 = yb6Var3;
                    size = i;
                }
            }
            yb6Var = yb6Var4;
            d = 0.5d;
            kp8Var = null;
            if (kp8Var != null) {
                PointF a = kp8Var.a(i3);
                float f5 = i3 == 1 ? kp8Var.e : kp8Var.a;
                float f6 = kp8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * tL_maskCoords.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * tL_maskCoords.x);
                float cos = (float) (Math.cos(d2) * d3 * tL_maskCoords.x);
                double d4 = radians + 1.5707963267948966d;
                yb6Var2 = new yb6(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * tL_maskCoords.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * tL_maskCoords.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                c6b c6bVar = new c6b(floor2, floor2);
                pointF = yb6Var2.a;
                pb6 pb6Var = new pb6(this, context, pointF, yb6Var2.c, yb6Var2.b, c6bVar, document, obj);
                N4 = fi7.N4(document);
                ImageReceiver imageReceiver = pb6Var.C0;
                if (N4) {
                    imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.l0(12);
                if (pointF.x == tb6Var.getMeasuredWidth() / 2.0f) {
                    pb6Var.setStickyX(2);
                }
                if (pointF.y == tb6Var.getMeasuredHeight() / 2.0f) {
                    pb6Var.setStickyY(2);
                }
                pb6Var.setDelegate(this);
                tb6Var.addView(pb6Var);
                if (z) {
                    l0(pb6Var);
                    n0(pb6Var, true);
                }
                return pb6Var;
            }
        }
        yb6Var2 = yb6Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        c6b c6bVar2 = new c6b(floor22, floor22);
        pointF = yb6Var2.a;
        pb6 pb6Var2 = new pb6(this, context2, pointF, yb6Var2.c, yb6Var2.b, c6bVar2, document, obj);
        N4 = fi7.N4(document);
        ImageReceiver imageReceiver2 = pb6Var2.C0;
        if (N4) {
        }
        imageReceiver2.l0(12);
        if (pointF.x == tb6Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == tb6Var.getMeasuredHeight() / 2.0f) {
        }
        pb6Var2.setDelegate(this);
        tb6Var.addView(pb6Var2);
        if (z) {
        }
        return pb6Var2;
    }

    public final d6c Z(boolean z) {
        ((ft8) this).Y1.k0.isFocusable();
        c6b paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        d6c d6cVar = new d6c(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        cb6 cb6Var = new cb6(this, (byte) 3);
        d6cVar.B0 = (int) (0.5f * f);
        d6cVar.C0 = (int) (f * 2.0f);
        d6cVar.D0 = cb6Var;
        float f2 = x0.x;
        tb6 tb6Var = this.D0;
        if (f2 == tb6Var.getMeasuredWidth() / 2.0f) {
            d6cVar.setStickyX(2);
        }
        if (x0.y == tb6Var.getMeasuredHeight() / 2.0f) {
            d6cVar.setStickyY(2);
        }
        d6cVar.setDelegate(this);
        d6cVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        d6cVar.setTypeface(vn8.e(i).j);
        d6cVar.setType(vn8.e(i).h);
        tb6Var.addView(d6cVar, mgf.c(-2.0f, -2));
        s17 s17Var = this.l0;
        if (s17Var != null) {
            d6cVar.j(1.0f / s17Var.c);
            d6cVar.f(-(s17Var.k + s17Var.d));
        }
        if (z) {
            l0(d6cVar);
            d6cVar.q();
            n0(d6cVar, false);
            d6cVar.getFocusedView().requestFocus();
            cn.I3(d6cVar.getFocusedView());
            this.x0 = true;
            int i2 = vn8.e(i).g;
            ec8 ec8Var = this.Y0;
            ec8Var.d(i2, true);
            ec8Var.setOutlineType(vn8.e(i).h);
        }
        return d6cVar;
    }

    @Override // gc8, cc8
    public final void a() {
        s0(true);
    }

    public final void a0() {
        jb4 jb4Var = this.w0;
        if (!(jb4Var instanceof d6c) || this.x0) {
            return;
        }
        d6c d6cVar = (d6c) jb4Var;
        if (d6cVar instanceof pf1) {
            pf1 pf1Var = (pf1) d6cVar;
            pf1Var.z();
            if (pf1Var.H0 == null) {
                return;
            }
        }
        this.x0 = true;
        d6cVar.q();
        View focusedView = d6cVar.getFocusedView();
        focusedView.requestFocus();
        cn.I3(focusedView);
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
        hashSet.add(Integer.valueOf(l8c.g7));
        hashSet.add(Integer.valueOf(l8c.f7));
        hashSet.add(Integer.valueOf(l8c.h7));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.X6));
    }

    @Override // cc8
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(jb4 jb4Var) {
        float[] fArr = this.M1;
        fArr[0] = jb4Var.getWidth() / 2.0f;
        fArr[1] = jb4Var.getHeight() / 2.0f;
        jb4Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + jb4Var.getLeft();
        fArr[1] = fArr[1] + jb4Var.getTop();
        Object parent = jb4Var.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            parent = view.getParent();
        }
        int round = Math.round(fArr[0]);
        int[] iArr = this.N1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        float f = iArr[0];
        Point point = cn.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) j19.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override // cc8
    public final void c(int i) {
        jb4 jb4Var = this.w0;
        if (jb4Var instanceof d6c) {
            q0((d6c) jb4Var, i);
            vn8 e = vn8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        byte b = 0;
        if (this.P1) {
            t0(0);
        }
        if (z) {
            p94 p94Var = this.O1;
            if (p94Var == null || p94Var.getVisibility() != 0) {
                d0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
            ofFloat.addUpdateListener(new db6(this, b));
            this.R1 = true;
            ofFloat.addListener(new qb6(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void d0() {
        p94 p94Var;
        sa6 sa6Var;
        if (this.S1 > 0 && (sa6Var = ((ft8) this).Y1.O1) != null) {
            sa6Var.a();
        }
        if (!this.P1 && (p94Var = this.O1) != null && p94Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tb6 tb6Var;
        d6c d6cVar;
        String str;
        if (i != j38.L5 || (tb6Var = this.D0) == null) {
            return;
        }
        for (int i3 = 0; i3 < tb6Var.getChildCount(); i3++) {
            View childAt = tb6Var.getChildAt(i3);
            if ((childAt instanceof d6c) && (str = (d6cVar = (d6c) childAt).F0) != null) {
                d6cVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s17 s17Var;
        b6 b6Var;
        tb6 tb6Var = this.D0;
        if (view == tb6Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                float M = cn.M(24.0f * e);
                int q1 = l8c.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(M, 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
                canvas.translate(tb6Var.getX(), tb6Var.getY());
                canvas.scale(tb6Var.getScaleX(), tb6Var.getScaleY(), tb6Var.getWidth() / 2.0f, tb6Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, tb6Var.getWidth(), tb6Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, tb6Var.getWidth(), tb6Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == tb6Var && tb6Var.getClipChildren()) || (view == (b6Var = this.C0) && b6Var.getClipChildren()))) && (s17Var = this.l0) != null) {
            canvas.save();
            r10 = this.z0 ? 0 : cn.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = s17Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * s17Var.e)) / s17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * s17Var.f)) / s17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - cn.M(48.0f))) - scaleY) / 2.0f) + cn.M(8.0f) + r10 + this.q0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r10 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r10 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e0() {
        Bitmap bitmap = this.i0;
        f73 f73Var = null;
        try {
            try {
                yf4 yf4Var = new yf4(getContext());
                yf4Var.g(1);
                yf4Var.f(1);
                yf4Var.b = false;
                zf4 a = yf4Var.a();
                if (a.c.k()) {
                    b73 b73Var = new b73((byte) 9);
                    lf0 lf0Var = (lf0) b73Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    b73Var.d = bitmap;
                    lf0Var.a = width;
                    lf0Var.b = height;
                    lf0Var.c = getFrameRotation();
                    if (((ByteBuffer) b73Var.c) == null && ((Bitmap) b73Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(b73Var);
                        ArrayList arrayList = new ArrayList();
                        c6b paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            xf4 xf4Var = (xf4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            kp8 kp8Var = new kp8(xf4Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (kp8Var.d != null) {
                                arrayList.add(kp8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        tk4.g(th, true);
                    }
                } else if (g41.a) {
                    tk4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                tk4.g(e, true);
                if (0 != 0) {
                    f73Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                f73Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        vn8 vn8Var = this.A1;
        vn8Var.h(intValue, true);
        vn8Var.g();
        setNewColor(num.intValue());
        int d = vn8Var.d();
        lb6 lb6Var = this.l1;
        lb6Var.setSelectedColorIndex(d);
        lb6Var.getAdapter().f();
    }

    public final /* synthetic */ void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return cn.M(24.0f);
    }

    public int getAdditionalTop() {
        return cn.M(48.0f);
    }

    public View getCancelView() {
        return this.e0;
    }

    public long getCaptionsTrimEnd() {
        return 0L;
    }

    public long getCaptionsTrimStart() {
        return 0L;
    }

    public File getCaptionsVideoFile() {
        return null;
    }

    public long getCaptionsVideoPosition() {
        return 0L;
    }

    public float getCropRotation() {
        s17 s17Var = this.l0;
        if (s17Var != null) {
            return s17Var.d + s17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        co[] coVarArr;
        tb6 tb6Var = this.D0;
        int childCount = tb6Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = tb6Var.getChildAt(i);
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
                                document = rn.e(this.u1, coVar.getDocumentId());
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
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public fs9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        jb4 jb4Var = this.w0;
        tb6 tb6Var = this.D0;
        if (jb4Var == null) {
            return getY() + tb6Var.getMeasuredHeight();
        }
        jb4Var.getLocationInWindow(new int[2]);
        return (tb6Var.getScaleY() * this.w0.getHeight()) + r2[1];
    }

    public t7c getThanosEffect() {
        if (!t7c.c()) {
            return null;
        }
        if (this.E0 == null) {
            t7c t7cVar = new t7c(getContext(), new cb6(this, (byte) 0));
            this.E0 = t7cVar;
            addView(t7cVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        sb6 sb6Var = this.A0;
        float translationX = ((x - sb6Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / sb6Var.getScaleX();
        float y = ((((motionEvent.getY() - sb6Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + cn.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / sb6Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-sb6Var.getRotation());
        double d2 = y;
        float measuredWidth = (sb6Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (sb6Var.getMeasuredHeight() / 2.0f) + ((float) j19.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        sb6Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        jb4 jb4Var;
        jb4 jb4Var2 = this.w0;
        if (jb4Var2 != null) {
            PointF x0 = x0(jb4Var2);
            jb4 jb4Var3 = this.w0;
            boolean z = jb4Var3 instanceof mnb;
            tb6 tb6Var = this.D0;
            if (z) {
                mnb mnbVar = new mnb(getContext(), (mnb) this.w0, x0);
                mnbVar.setDelegate(this);
                tb6Var.addView(mnbVar);
                jb4Var = mnbVar;
            } else if (jb4Var3 instanceof d6c) {
                d6c d6cVar = new d6c(getContext(), (d6c) this.w0, x0);
                d6cVar.setDelegate(this);
                d6cVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                tb6Var.addView(d6cVar, mgf.c(-2.0f, -2));
                jb4Var = d6cVar;
            } else {
                jb4Var = null;
            }
            l0(jb4Var);
            n0(jb4Var, true);
        }
        o8 o8Var = this.w1;
        if (o8Var == null || !o8Var.isShowing()) {
            return;
        }
        this.w1.d(true);
    }

    @Override // hb4
    public final boolean i(jb4 jb4Var) {
        return n0(jb4Var, true);
    }

    public final void i0(boolean z) {
        if (this.K0 == 0) {
            this.P0.setLayerType(z ? 2 : 0, null);
            this.G0.setLayerType(z ? 2 : 0, null);
            this.F0.setLayerType(z ? 2 : 0, null);
        }
    }

    public final boolean j0() {
        if (this.q1) {
            s0(false);
            return true;
        }
        if (this.P1) {
            c0(true);
            return true;
        }
        if (!this.x0) {
            return false;
        }
        n0(null, true);
        return true;
    }

    public abstract void k0(boolean z);

    public final void l0(jb4 jb4Var) {
        if (jb4Var == null) {
            return;
        }
        this.j0.b(jb4Var.getUUID(), new jb6(this, jb4Var, (byte) 0));
    }

    public final void m0(jb4 jb4Var) {
        jb4 jb4Var2 = this.w0;
        if (jb4Var == jb4Var2 && jb4Var2 != null) {
            jb4Var2.l(jb4Var2.r0, false);
            this.w0 = null;
            if (jb4Var instanceof d6c) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(jb4Var);
        if (jb4Var != null) {
            UUID uuid = jb4Var.getUUID();
            huc hucVar = this.j0;
            hucVar.b.remove(uuid);
            hucVar.c.remove(uuid);
            cn.g3(new bpc(hucVar, (byte) 5));
        }
        ae8 ae8Var = this.P0;
        oo4 oo4Var = this.Q0;
        ae8Var.setValueOverride(oo4Var);
        ae8Var.setShowPreview(true);
        float f = oo4Var.get();
        s0c s0cVar = this.p1;
        s0cVar.c = f;
        o0(s0cVar, null);
    }

    public final boolean n0(jb4 jb4Var, boolean z) {
        zb6 zb6Var;
        boolean z2;
        int i;
        boolean z3 = jb4Var instanceof d6c;
        byte b = 2;
        byte b2 = 0;
        if (z3 && ((i = this.L0) != -1 ? i != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            d6c d6cVar = (d6c) jb4Var;
            int gravity = d6cVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ec8 ec8Var = this.Y0;
            ec8Var.setAlignment(i2);
            ec8Var.setTypeface(d6cVar.getTypeface().a);
            ec8Var.e(d6cVar.getType(), true);
            this.H0.invalidate();
        }
        jb4 jb4Var2 = this.w0;
        if (jb4Var2 == null) {
            zb6Var = this;
            z2 = false;
        } else {
            if (jb4Var2 == jb4Var) {
                boolean z4 = this.x0;
                if (!z4 && (jb4Var2 instanceof pf1) && !jb4Var.i0) {
                    a0();
                    return true;
                }
                if (!z4) {
                    int[] b0 = b0(jb4Var2);
                    u0(new jb6(this, jb4Var2, b), this, 51, b0[0], b0[1] - cn.M(32.0f));
                    return true;
                }
                if (jb4Var2 instanceof d6c) {
                    cn.I3(((d6c) jb4Var2).getFocusedView());
                    c0(false);
                }
                return true;
            }
            zb6Var = this;
            jb4Var2.l(jb4Var2.r0, false);
            jb4 jb4Var3 = zb6Var.w0;
            if (jb4Var3 instanceof d6c) {
                ((d6c) jb4Var3).r();
                if (!z3) {
                    zb6Var.x0 = false;
                    cn.x1(((d6c) zb6Var.w0).getFocusedView());
                    zb6Var.c0(false);
                }
            }
            z2 = true;
        }
        jb4 jb4Var4 = zb6Var.w0;
        zb6Var.w0 = jb4Var;
        if ((jb4Var4 instanceof d6c) && TextUtils.isEmpty(((d6c) jb4Var4).getText()) && !(jb4Var4 instanceof pf1)) {
            zb6Var.m0(jb4Var4);
        }
        jb4 jb4Var5 = zb6Var.w0;
        oo4 oo4Var = zb6Var.Q0;
        s0c s0cVar = zb6Var.p1;
        ae8 ae8Var = zb6Var.P0;
        if (jb4Var5 == null) {
            ValueAnimator valueAnimator2 = zb6Var.N0;
            if (valueAnimator2 != null && zb6Var.L0 != 0) {
                valueAnimator2.cancel();
            }
            if (zb6Var.q1) {
                zb6Var.s0(false);
            }
            zb6Var.y0(0);
            ae8Var.setValueOverride(oo4Var);
            ae8Var.setShowPreview(true);
            s0cVar.c = oo4Var.get();
            zb6Var.o0(s0cVar, null);
            return z2;
        }
        b6 b6Var = zb6Var.C0;
        jb4Var5.r0 = b6Var;
        jb4Var5.l(b6Var, true);
        zb6Var.D0.bringChildToFront(zb6Var.w0);
        jb4 jb4Var6 = zb6Var.w0;
        if (!(jb4Var6 instanceof d6c)) {
            ae8Var.setValueOverride(oo4Var);
            ae8Var.setShowPreview(true);
            s0cVar.c = oo4Var.get();
            zb6Var.o0(s0cVar, null);
            return true;
        }
        d6c d6cVar2 = (d6c) jb4Var6;
        d6cVar2.E0 = false;
        d6cVar2.getSwatch().c = s0cVar.c;
        zb6Var.o0(d6cVar2.getSwatch(), null);
        float f = (int) (zb6Var.v0.a / 9.0f);
        zb6Var.setTextWeightRange(d6cVar2);
        ae8Var.setValueOverride(new mb6(d6cVar2, f, b2));
        ae8Var.setShowPreview(false);
        return true;
    }

    @Override // hb4
    public final boolean o() {
        return true;
    }

    public final void o0(s0c s0cVar, Integer num) {
        s0c s0cVar2 = this.p1;
        if (s0cVar2 != s0cVar) {
            s0cVar2.a = s0cVar.a;
            s0cVar2.b = s0cVar.b;
            s0cVar2.c = s0cVar.c;
            int i = this.u1;
            vn8.e(i).h(s0cVar.a, true);
            vn8.e(i).j(s0cVar.c);
        }
        int i2 = s0cVar.a;
        sb6 sb6Var = this.A0;
        sb6Var.setColor(i2);
        sb6Var.setBrushSize(s0cVar.c);
        int i3 = s0cVar2.a;
        if (num == null || num.intValue() == i3) {
            vb6 vb6Var = this.G0;
            if (vb6Var != null) {
                vb6Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new fa4((ViewGroup) this, (Serializable) num, i3, (byte) 2));
            duration.start();
        }
        jb4 jb4Var = this.w0;
        if (!(jb4Var instanceof d6c) || this.D1) {
            return;
        }
        ((d6c) jb4Var).setSwatch(new s0c(s0cVar.b, s0cVar.c, s0cVar.a));
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.L5);
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kf1 kf1Var = this.E1;
        if (kf1Var != null) {
            kf1Var.f(null);
            lf1 lf1Var = kf1Var.c;
            if (lf1Var != null) {
                lf1Var.e();
                kf1Var.c = null;
            }
            kf1Var.a.o(false);
        }
        super.onDetachedFromWindow();
        j38.e().n(this, j38.L5);
    }

    @Override // j6b, i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.O1 != null) {
            int measuredHeight = cn.S1() ? i6 - this.O1.getMeasuredHeight() : (J() + i6) - this.O1.getMeasuredHeight();
            p94 p94Var = this.O1;
            p94Var.layout(0, measuredHeight, p94Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.z0 ? 0 : cn.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        sb6 sb6Var = this.A0;
        int ceil = (int) Math.ceil((i5 - sb6Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + dg9.w(8.0f, (((i6 - currentActionBarHeight) - cn.M(48.0f)) - sb6Var.getMeasuredHeight()) / 2, i7);
        sb6Var.layout(ceil, additionalTop, sb6Var.getMeasuredWidth() + ceil, sb6Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = sb6Var.getMeasuredWidth();
        tb6 tb6Var = this.D0;
        int measuredWidth2 = ((measuredWidth - tb6Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((sb6Var.getMeasuredHeight() - tb6Var.getMeasuredHeight()) / 2) + additionalTop;
        tb6Var.layout(measuredWidth2, measuredHeight2, tb6Var.getMeasuredWidth() + measuredWidth2, tb6Var.getMeasuredHeight() + measuredHeight2);
        t7c t7cVar = this.E0;
        if (t7cVar != null) {
            t7cVar.layout(measuredWidth2, measuredHeight2, tb6Var.getMeasuredWidth() + measuredWidth2, tb6Var.getMeasuredHeight() + measuredHeight2);
        }
        b6 b6Var = this.C0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ff1 ff1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((cn.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - cn.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - cn.M(48.0f);
            f = size;
        }
        float f2 = size;
        float floor = (float) Math.floor((f2 * currentActionBarHeight) / f);
        float f3 = currentActionBarHeight2;
        if (floor > f3) {
            f2 = (float) Math.floor((f * f3) / currentActionBarHeight);
            floor = f3;
        }
        int i3 = (int) f2;
        int i4 = (int) floor;
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        this.B0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        float f4 = f2 / this.v0.a;
        this.u0 = f4;
        tb6 tb6Var = this.D0;
        tb6Var.setScaleX(f4);
        tb6Var.setScaleY(this.u0);
        tb6Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
        t7c t7cVar = this.E0;
        if (t7cVar != null) {
            t7cVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        kf1 kf1Var = this.E1;
        if (kf1Var != null && (ff1Var = kf1Var.e) != null) {
            ff1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), TLObject.FLAG_30));
        ub6 ub6Var = this.F0;
        ub6Var.setPadding(ub6Var.getPaddingLeft(), cn.M(12.0f) + cn.m, ub6Var.getPaddingRight(), ub6Var.getPaddingBottom());
        measureChild(ub6Var, i, i2);
        this.t0 = false;
        if (cn.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (cn.M(20.0f) < 0) {
            d0();
        }
        p94 p94Var = this.O1;
        if (p94Var != null) {
            measureChild(p94Var, i, i2);
        }
    }

    @Override // hb4
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    public final void r0(float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        this.m0 = f;
        this.r0 = f4;
        this.s0 = f5;
        this.n0 = f2;
        this.o0 = f3;
        this.p0 = f2;
        float f11 = f3 + 0.0f;
        this.q0 = f11;
        int i = 0;
        while (i < 4) {
            View view = i == 0 ? this.D0 : i == 1 ? this.C0 : i == 2 ? this.A0 : this.B0;
            s17 s17Var = this.l0;
            if (s17Var != null) {
                float f12 = s17Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = s17Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (s17Var.e * r12)), f5 / ((int) (s17Var.f * r13)));
                f7 = f12 * max;
                float C = xyb.C(s17Var.a, measuredWidth, f, max);
                float f13 = s17Var.c;
                f8 = (C * f13) + f2;
                f6 = 1.0f;
                f9 = (s17Var.b * measuredHeight * f * max * f13) + f11;
                f10 = s17Var.d + i2;
            } else {
                f6 = 1.0f;
                f7 = i == 0 ? this.u0 * 1.0f : 1.0f;
                f8 = f2;
                f9 = f11;
                f10 = 0.0f;
            }
            float f14 = ((-this.S1) / 2.0f) + f9;
            float f15 = f * f7;
            if (Float.isNaN(f15)) {
                f15 = f6;
            }
            view.setScaleX(f15);
            view.setScaleY(f15);
            view.setTranslationX(f8);
            view.setTranslationY(f14);
            view.setRotation(f10);
            view.invalidate();
            i++;
        }
        z0();
        invalidate();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override // gc8
    public final void s(v31 v31Var) {
        boolean z = v31Var instanceof p31;
        ae8 ae8Var = this.P0;
        if (z || (v31Var instanceof r31)) {
            ae8Var.b(0.4f, 1.75f);
        } else {
            ae8Var.b(0.05f, 1.0f);
        }
        ae8Var.setDrawCenter(!(v31Var instanceof u31));
        sb6 sb6Var = this.A0;
        if (sb6Var.getCurrentBrush() instanceof u31) {
            this.O0 = true;
        }
        sb6Var.setBrush(v31Var);
        s0c s0cVar = this.p1;
        int i = s0cVar.a;
        s0cVar.a = vn8.e(this.u1).c();
        s0cVar.c = this.Q0.get();
        o0(s0cVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        if (this.q1 != z) {
            this.q1 = z;
            g9b g9bVar = this.r1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            g9b g9bVar2 = new g9b(new tt4(z ? 0.0f : 1000.0f));
            this.r1 = g9bVar2;
            h9b h9bVar = new h9b();
            h9bVar.i = z ? 1000.0f : 0.0f;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            byte b = 1;
            final boolean[] zArr = {this.Q1 || this.P1};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new mz3() { // from class: ib6
                @Override // mz3
                public final void a(g9b g9bVar3, float f, float f2) {
                    zb6 zb6Var = zb6.this;
                    vb6 vb6Var = zb6Var.G0;
                    float f3 = f / 1000.0f;
                    zb6Var.s1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(zb6Var.s1, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(zb6Var.s1, 0.25f) / 0.25f));
                    lb6 lb6Var = zb6Var.l1;
                    float f5 = zb6Var.s1;
                    boolean z2 = z;
                    lb6Var.J1(z2, f5);
                    zb6Var.f0.setProgress(zb6Var.s1);
                    zb6Var.e0.setProgress(zb6Var.s1);
                    zb6Var.J0.setTranslationY(cn.M(32.0f) * zb6Var.s1);
                    if (zArr[0]) {
                        float f6 = zb6Var.s1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        vb6Var.setTranslationY(translationY - ((cn.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    vb6Var.invalidate();
                    if (viewGroup == zb6Var.Y0) {
                        zb6Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new gb6(this, z, b));
            this.r1.h();
            if (z) {
                lb6 lb6Var = this.l1;
                lb6Var.setVisibility(0);
                lb6Var.setSelectedColorIndex(vn8.e(this.u1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(io0 io0Var) {
        io0Var.r(cn.M(4.0f));
        this.L1 = io0Var;
    }

    public void setDrawShadow(boolean z) {
        this.B1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.K0 == 0) {
            this.P0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.z1 = runnable;
    }

    @Override // cc8
    public final void t() {
        sa6 sa6Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (sa6Var = ((ft8) this).Y1.O1) != null) {
            sa6Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            jb4 jb4Var = this.w0;
            if (jb4Var instanceof d6c) {
                cn.I3(((d6c) jb4Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        ec8 ec8Var = this.Y0;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            o22 emojiButton = ec8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(m22.e, true);
            }
            p94 p94Var = this.O1;
            if (p94Var != null) {
                this.P1 = false;
                if (cn.D || cn.E) {
                    p94Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.S1 = 0;
            }
            sa6 sa6Var = ((ft8) this).Y1.O1;
            if (sa6Var != null) {
                sa6Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        p94 p94Var2 = this.O1;
        boolean z = p94Var2 != null && p94Var2.getVisibility() == 0;
        p94 p94Var3 = this.O1;
        if (p94Var3 != null && p94Var3.g1 != hwc.w0) {
            removeView(p94Var3);
            p94Var3 = null;
            this.O1 = null;
        }
        if (p94Var3 == null) {
            p94 p94Var4 = new p94(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
            this.O1 = p94Var4;
            p94Var4.Y0 = true;
            p94Var4.setVisibility(8);
            if (cn.S1()) {
                this.O1.setForseMultiwindowLayout(true);
            }
            this.O1.setDelegate(new rb6(this));
            addView(this.O1);
        }
        this.O1.setVisibility(0);
        this.P1 = true;
        p94 p94Var5 = this.O1;
        if (this.T1 <= 0) {
            if (cn.S1()) {
                this.T1 = cn.M(150.0f);
            } else {
                this.T1 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
            }
        }
        int i2 = this.U1;
        if (i2 <= 0) {
            if (cn.S1()) {
                i2 = cn.M(150.0f);
                this.U1 = i2;
            } else {
                i2 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                this.U1 = i2;
            }
        }
        Point point = cn.q;
        if (point.x <= point.y) {
            i2 = this.T1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p94Var5.getLayoutParams();
        layoutParams.height = i2;
        p94Var5.setLayoutParams(layoutParams);
        if (!cn.E && !cn.S1()) {
            jb4 jb4Var = this.w0;
            if (jb4Var instanceof d6c) {
                cn.x1(((d6c) jb4Var).getEditText());
            }
        }
        this.S1 = i2;
        requestLayout();
        sa6 sa6Var2 = ((ft8) this).Y1.O1;
        if (sa6Var2 != null) {
            sa6Var2.a();
        }
        o22 emojiButton2 = ec8Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(m22.d, true);
        }
        getHeight();
        if (z || this.Q1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
        ofFloat.addUpdateListener(new db6(this, b2));
        ofFloat.addListener(new qb6(this, b));
        ofFloat.start();
    }

    @Override // hb4
    public final void u(float f, float f2, float[] fArr) {
        Point point = cn.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) j19.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, zb6 zb6Var, int i, int i2, int i3) {
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
            return;
        }
        if (this.x1 == null) {
            this.y1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.v1);
            this.x1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.x1.setBackgroundColor(-14145495);
            this.x1.setOnTouchListener(new c7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new fb6(this));
            this.x1.setShownFromBottom(true);
        }
        this.x1.d();
        runnable.run();
        if (this.w1 == null) {
            o8 o8Var2 = new o8(this.x1, -2, -2);
            this.w1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.w1.setOutsideTouchable(true);
            this.w1.setClippingEnabled(true);
            this.w1.setInputMethodMode(2);
            this.w1.setSoftInputMode(0);
            this.w1.getContentView().setFocusableInTouchMode(true);
            this.w1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(zb6Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override // i6b, e8c
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override // hb4
    public final int[] v(jb4 jb4Var) {
        return b0(jb4Var);
    }

    public final void v0(boolean z) {
        if (this.j1 != z) {
            this.j1 = z;
            g9b g9bVar = this.k1;
            if (g9bVar != null) {
                g9bVar.d();
            }
            g9b g9bVar2 = new g9b(new tt4(z ? 0.0f : 1000.0f));
            this.k1 = g9bVar2;
            h9b h9bVar = new h9b();
            h9bVar.i = z ? 1000.0f : 0.0f;
            h9bVar.b(1250.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            byte b = 0;
            if (z) {
                pc8 pc8Var = this.Z0;
                pc8Var.setAlpha(0.0f);
                pc8Var.setVisibility(0);
            }
            this.k1.b(new a40(this, (byte) 5));
            this.k1.a(new gb6(this, z, b));
            this.k1.h();
        }
    }

    @Override // gc8
    public final vn8 w() {
        return vn8.e(this.u1);
    }

    public final void w0() {
        kf1 kf1Var = this.E1;
        if (kf1Var != null) {
            kf1Var.b.e();
            lf1 lf1Var = kf1Var.c;
            if (lf1Var != null) {
                lf1Var.e();
                kf1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new xs3((byte) 19));
    }

    public final PointF x0(jb4 jb4Var) {
        s17 s17Var = this.l0;
        float f = s17Var != null ? 200.0f / s17Var.c : 200.0f;
        if (jb4Var != null) {
            PointF position = jb4Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = s17Var != null ? 100.0f / s17Var.c : 100.0f;
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                tb6 tb6Var = this.D0;
                if (i >= tb6Var.getChildCount()) {
                    break;
                }
                View childAt = tb6Var.getChildAt(i);
                if (childAt instanceof jb4) {
                    PointF position2 = ((jb4) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return V;
            }
            V = new PointF(V.x + f, V.y + f);
        }
    }

    public final void y0(int i) {
        if (this.K0 == i || this.L0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.K0;
        ViewGroup viewGroup = this.Y0;
        ViewGroup viewGroup2 = this.X0;
        byte b = 2;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.L0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.u1;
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
        s0c s0cVar = this.p1;
        s0cVar.a = c;
        this.D1 = i != 2;
        o0(s0cVar, null);
        this.D1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.N0 = duration;
        duration.setInterpolator(m93.f);
        this.N0.addUpdateListener(new im(this, viewGroup3, viewGroup4, b));
        this.N0.addListener(new et1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.N0.start();
    }

    @Override // gc8
    public final void z() {
        u0(new cb6(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            tb6 tb6Var = this.D0;
            if (i >= tb6Var.getChildCount()) {
                return;
            }
            View childAt = tb6Var.getChildAt(i);
            if (childAt != this.w0) {
                if (childAt instanceof jb4) {
                    jb4 jb4Var = (jb4) childAt;
                    if (!jb4Var.q0 && jb4Var.o0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((jb4) childAt).m();
            i++;
        }
    }

    @Override // hb4
    public final void C() {
    }

    @Override // hb4
    public final void f() {
    }

    @Override // hb4
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // hb4
    public final void x() {
    }

    @Override // hb4
    public final void B(boolean z) {
    }

    @Override // hb4
    public final void d(boolean z) {
    }

    @Override // hb4
    public final void e(boolean z) {
    }

    @Override // hb4
    public final void j(boolean z) {
    }
}
