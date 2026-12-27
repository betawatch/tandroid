// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wg9 extends View {
    public static int[] G9;
    public static int[] H9;
    public static int[] I9;
    public static String M9;
    public static ff9 N9;
    public static volatile byte[] Q9;
    public static int R9;
    public static int S9;
    public static int T9;
    public boolean A0;
    public long A1;
    public String A2;
    public float A3;
    public final float[] A4;
    public final float[] A5;
    public int A6;
    public float A7;
    public float A8;
    public final long[] A9;
    public boolean B0;
    public boolean B1;
    public String B2;
    public float B3;
    public final long[] B4;
    public final float[] B5;
    public final SparseIntArray B6;
    public float B7;
    public float B8;
    public final long[] B9;
    public boolean C0;
    public final HashMap C1;
    public String C2;
    public float C3;
    public final boolean[] C4;
    public final float[] C5;
    public int C6;
    public float C7;
    public final RectF[] C8;
    public final float[] C9;
    public long D0;
    public final Paint D1;
    public final TextPaint D2;
    public boolean D3;
    public final Paint D4;
    public final float[] D5;
    public boolean D6;
    public final RectF D7;
    public long D8;
    public final float[] D9;
    public boolean E0;
    public final Paint E1;
    public String E2;
    public Bitmap E3;
    public final float E4;
    public final boolean[] E5;
    public boolean E6;
    public final LinearGradient E7;
    public long E8;
    public final Rect[] E9;
    public float F0;
    public final Paint F1;
    public int F2;
    public int[] F3;
    public final Paint F4;
    public int F5;
    public int F6;
    public final Paint F7;
    public float F8;
    public float G0;
    public final TextPaint G1;
    public boolean G2;
    public final Paint G3;
    public final Paint G4;
    public final LinearGradient G5;
    public final SweepGradient[] G6;
    public final Matrix G7;
    public float G8;
    public final long H;
    public float H0;
    public final TextPaint H1;
    public float H2;
    public final RectF H3;
    public final RectF H4;
    public final Paint H5;
    public float H6;
    public final RectF[] H7;
    public float H8;
    public final Matrix I;
    public long I0;
    private final Path I1;
    public float I2;
    public boolean I3;
    public final float[] I4;
    private final Path I5;
    public float I6;
    public float I7;
    public float I8;
    public tg9 J;
    public boolean J0;
    private final Path J1;
    public float J2;
    public float J3;
    public final float[] J4;
    public final TextPaint J5;
    public float J6;
    public float J7;
    public float J8;
    public tg9 K;
    public float K0;
    public final RectF K1;
    public long K2;
    public float K3;
    public final float[] K4;
    public Drawable K5;
    public float K6;
    public boolean K7;
    public float K8;
    public long L;
    public final TextPaint L0;
    public Object L1;
    public long L2;
    public float L3;
    public final float[] L4;
    public StaticLayout L5;
    public float L6;
    public int L7;
    public float L8;
    public final ArrayList M;
    public String M0;
    public Object M1;
    public boolean M2;
    public float M3;
    public final float[] M4;
    public int M5;
    public float M6;
    public final RectF M7;
    private final Path M8;
    public final HashMap N;
    public String N0;
    public int N1;
    public long N2;
    public float N3;
    public final long[] N4;
    public final RectF N5;
    public float N6;
    public final HashMap N7;
    public final RectF N8;
    public float O;
    public boolean O0;
    public final Drawable O1;
    public float O2;
    public float O3;
    public int O4;
    public final RectF O5;
    public float O6;
    public final HashMap O7;
    public final RectF O8;
    public float P;
    public final hp P0;
    public final Drawable P1;
    public float P2;
    public float P3;
    public float P4;
    private final Path P5;
    public boolean P6;
    public int P7;
    public final RectF P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public float Q2;
    public final sg9 Q3;
    public float Q4;
    public final float[] Q5;
    public long Q6;
    public int Q7;
    public long Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public long R2;
    public float R3;
    public final Paint R4;
    public float R5;
    public SensorManager R6;
    public float R7;
    public boolean R8;
    public float S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    public float S3;
    public final Paint S4;
    public final Matrix S5;
    public final rg9 S6;
    public float S7;
    public Bitmap S8;
    public float T;
    public final float[] T0;
    public final Drawable T1;
    public String T2;
    public float T3;
    public final RectF T4;
    public final Matrix T5;
    public float T6;
    public int T7;
    public Bitmap T8;
    public float U;
    public final float[] U0;
    public final Drawable U1;
    public float U2;
    public float U3;
    public float U4;
    public final LinearGradient U5;
    public float U6;
    public int U7;
    public final Paint U8;
    public boolean V;
    public final float[] V0;
    public final Drawable V1;
    public long V2;
    private final Path V3;
    public float V4;
    public final LongSparseArray V5;
    public float V6;
    public long V7;
    public final Paint V8;
    public boolean W;
    public final float[] W0;
    public final Drawable W1;
    public Bitmap W2;
    public Bitmap W3;
    public boolean W4;
    private final Path W5;
    public float W6;
    public long W7;
    public final RectF W8;
    public final float[] X0;
    public final Drawable X1;
    public final Paint X2;
    public Bitmap X3;
    public boolean X4;
    public boolean X5;
    public long X6;
    public long X7;
    public int X8;
    public final float[] Y0;
    public final xg9 Y1;
    public boolean Y2;
    public float Y3;
    public float Y4;
    public final RectF Y5;
    public long Y6;
    public final float Y7;
    public String Y8;
    public final float[] Z0;
    public final Paint Z1;
    public int Z2;
    public float Z3;
    public boolean Z4;
    public final RectF Z5;
    public boolean Z6;
    public int Z7;
    public boolean Z8;
    public boolean a;
    public boolean a0;
    public final float[] a1;
    public final String a2;
    public boolean a3;
    public float a4;
    public Bitmap a5;
    public final RectF a6;
    public final Matrix a7;
    public long a8;
    public int a9;
    public final int b;
    public boolean b0;
    public final float[] b1;
    public final yf0 b2;
    public long b3;
    public final Paint b4;
    public int[] b5;
    public final LinearGradient b6;
    private final Path b7;
    public long b8;
    public long b9;
    public final zk8 c;
    public long c0;
    public final float[] c1;
    public final qi9 c2;
    public float c3;
    public final int[] c4;
    public int c5;
    public final LinearGradient c6;
    public final RectF c7;
    public float c8;
    public qi9 c9;
    public String d;
    public long d0;
    public final float[] d1;
    public final Paint d2;
    public Bitmap d3;
    public final int[] d4;
    public final Paint d5;
    public final Matrix d6;
    private final Path d7;
    public final RectF d8;
    public qi9 d9;
    public String e;
    public float e0;
    public final byte[] e1;
    public boolean e2;
    public Bitmap e3;
    public final float[] e4;
    public final Rect e5;
    public final Paint e6;
    private final Path e7;
    public final TextPaint e8;
    public qi9 e9;
    public String f;
    public float f0;
    public final boolean[] f1;
    public int f2;
    public BitmapShader f3;
    public final float[] f4;
    public final RectF f5;
    public float f6;
    public int f7;
    public final TextPaint f8;
    public Object f9;
    public float g0;
    public int g1;
    public int g2;
    public final Paint g3;
    public final float[] g4;
    public final int[] g5;
    public long g6;
    public final RectF g7;
    public final TextPaint g8;
    public float g9;
    public boolean h;
    public float h0;
    public boolean h1;
    public final HashMap h2;
    public final Paint h3;
    public final float[] h4;
    public final float[] h5;
    public long h6;
    public final Matrix h7;
    public TextPaint h8;
    public String h9;
    public float i0;
    public final Random i1;
    public Runnable i2;
    public final Matrix i3;
    public int i4;
    public final float[] i5;
    public boolean i6;
    public final SparseArray i7;
    public final TextPaint i8;
    public long i9;
    public float j0;
    public float j1;
    public boolean j2;
    public final RectF j3;
    public float[] j4;
    public final float[] j5;
    public boolean j6;
    public final Drawable[] j7;
    public StaticLayout j8;
    public float j9;
    public float k0;
    public float k1;
    public boolean k2;
    public float k3;
    public float[] k4;
    public final float[] k5;
    public int k6;
    public final RectF k7;
    public int k8;
    public boolean k9;
    public float l0;
    public int l1;
    public Bitmap l2;
    public boolean l3;
    public float[] l4;
    public final float[] l5;
    public int l6;
    public final RectF l7;
    public boolean l8;
    public float l9;
    public float m0;
    public float m1;
    public final int[] m2;
    public boolean m3;
    public int m4;
    public final boolean[] m5;
    public int m6;
    public final RectF m7;
    public final String m8;
    public float m9;
    public ug9 n;
    public float n0;
    public float n1;
    public kfb n2;
    public byte n3;
    public int n4;
    public int n5;
    public float n6;
    public final RectF n7;
    public final String n8;
    public float n9;
    public VelocityTracker o0;
    public float o1;
    public final c03 o2;
    public final float[] o3;
    public PorterDuffColorFilter o4;
    public float o5;
    public float o6;
    public final RectF o7;
    public pn o8;
    public final OverScroller o9;
    public float p0;
    public float p1;
    public final pg9 p2;
    public final float[] p3;
    public int p4;
    public float p5;
    public float p6;
    public boolean p7;
    public qi9 p8;
    public final ViewConfiguration p9;
    public float q0;
    public String q1;
    public boolean q2;
    public final int[] q3;
    public float q4;
    public StaticLayout q5;
    public float q6;
    public boolean q7;
    public long q8;
    public VelocityTracker q9;
    public ug9 r;
    public float r0;
    public int r1;
    public long r2;
    public final int[] r3;
    public float r4;
    public boolean r5;
    public final float[] r6;
    public float r7;
    public boolean r8;
    public boolean r9;
    public float s;
    public float s0;
    public String s1;
    public long s2;
    public final float[] s3;
    public float s4;
    public final float[] s5;
    public final Paint s6;
    public float s7;
    public TLRPC.TL_inputStickerSetShortName s8;
    public boolean s9;
    public float t0;
    public String t1;
    public long t2;
    public final float[] t3;
    public float t4;
    public final float[] t5;
    public float t6;
    public long t7;
    public TLRPC.Document t8;
    public final pg9 t9;
    public int u0;
    public final RectF u1;
    public float u2;
    public float u3;
    public float u4;
    public final float[] u5;
    public boolean u6;
    public boolean u7;
    public long u8;
    public final RippleDrawable[] u9;
    public long v0;
    public boolean v1;
    public long v2;
    public final double[] v3;
    public float v4;
    public final float[] v5;
    public float v6;
    public float v7;
    public LinearGradient[] v8;
    public int v9;
    public long w;
    public final gf9 w0;
    public float w1;
    public final RectF w2;
    public final double[] w3;
    public final long[] w4;
    public final float[] w5;
    public boolean w6;
    public float w7;
    public int[] w8;
    public final Paint w9;
    public float x;
    public ff9 x0;
    public float x1;
    public boolean x2;
    public final double[] x3;
    public final float[] x4;
    public final float[] x5;
    public Object x6;
    public long x7;
    public final y2a x8;
    private final Path x9;
    public float y;
    public ff9 y0;
    public long y1;
    public float y2;
    public int y3;
    public final float[] y4;
    public final float[] y5;
    public float y6;
    public final RectF y7;
    public int y8;
    public final float[] y9;
    public boolean z0;
    public final ArrayList z1;
    public String z2;
    public int z3;
    public final float[] z4;
    public final float[] z5;
    public int z6;
    public long z7;
    public int z8;
    public final float[] z9;
    public static final String[] F9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int J9 = x51.c("Black");
    public static int K9 = x51.c("Neon Blue");
    public static final int L9 = an.M(70.0f);
    public static final float O9 = 0.309017f;
    public static final float P9 = 0.95105654f;
    public static final c93 U9 = new c93(0.16d, 1.0d, 0.3d, 1.0d);

    /* JADX WARN: Type inference failed for: r11v18, types: [pg9] */
    /* JADX WARN: Type inference failed for: r3v26, types: [pg9] */
    public wg9(Context context, int i, String str, String str2, boolean z, zk8 zk8Var) {
        super(context);
        ff9 c;
        final byte b = 1;
        this.a = true;
        this.s = 1.0f;
        this.H = AnimationUtils.currentAnimationTimeMillis();
        this.I = new Matrix();
        this.J = new tg9();
        this.M = new ArrayList();
        this.N = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q = -1.0f;
        this.w0 = new gf9();
        this.A0 = true;
        this.B0 = true;
        this.H0 = 0.0f;
        this.K0 = 1.0f;
        this.L0 = new TextPaint(1);
        this.M0 = "";
        this.N0 = "";
        this.Q0 = new float[q28.q5];
        this.R0 = new float[q28.q5];
        this.S0 = new float[q28.q5];
        this.T0 = new float[q28.q5];
        this.U0 = new float[q28.q5];
        this.V0 = new float[q28.q5];
        this.W0 = new float[q28.q5];
        this.X0 = new float[q28.q5];
        this.Y0 = new float[q28.q5];
        this.Z0 = new float[q28.q5];
        this.a1 = new float[q28.q5];
        this.b1 = new float[q28.q5];
        this.c1 = new float[q28.q5];
        this.d1 = new float[q28.q5];
        this.e1 = new byte[q28.q5];
        this.f1 = new boolean[q28.q5];
        this.i1 = new Random();
        final byte b2 = 0;
        this.l1 = 0;
        this.u1 = new RectF();
        this.z1 = new ArrayList();
        this.C1 = new HashMap();
        this.D1 = new Paint(1);
        this.E1 = new Paint(1);
        this.F1 = new Paint(1);
        this.G1 = new TextPaint(1);
        this.H1 = new TextPaint(1);
        this.I1 = new Path();
        this.J1 = new Path();
        this.K1 = new RectF();
        this.N1 = -1;
        this.Z1 = new Paint(1);
        this.a2 = oo6.M0(2131746034, null);
        this.d2 = new Paint(1);
        this.f2 = 1;
        this.h2 = new HashMap();
        this.m2 = new int[3];
        this.o2 = new c03(this, (byte) 4);
        this.p2 = new Runnable(this) { // from class: pg9
            public final /* synthetic */ wg9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b2;
                wg9 wg9Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = wg9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    wg9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            wg9Var.l1(tL_starGiftUnique);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = wg9Var.M;
                        if (wg9Var.j1 >= 0.5f && wg9Var.l1 == 1 && !wg9Var.s9) {
                            float f = wg9Var.l9;
                            float f2 = wg9Var.m9;
                            float width = (wg9Var.getWidth() - an.M(28.0f)) / 6.0f;
                            float f3 = wg9Var.n1 + f2;
                            RectF rectF = wg9Var.y7;
                            float M2 = f3 - (rectF.top + an.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= an.M(14.0f) && f2 >= rectF.top + an.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - an.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = wg9.F9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    wg9Var.c();
                                    wg9Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.u2 = 1.0f;
        this.w2 = new RectF();
        TextPaint textPaint = new TextPaint(1);
        this.D2 = textPaint;
        textPaint.setTypeface(an.o());
        this.F2 = -1;
        this.J2 = -1.0f;
        this.Q2 = -1.0f;
        this.S2 = -1L;
        this.T2 = "";
        this.U2 = -1.0f;
        this.X2 = new Paint(3);
        this.c3 = 1.0f;
        this.g3 = new Paint(2);
        this.h3 = new Paint(3);
        this.i3 = new Matrix();
        this.j3 = new RectF();
        this.o3 = new float[14];
        this.p3 = new float[14];
        this.q3 = new int[7];
        this.r3 = new int[7];
        this.s3 = new float[15];
        this.t3 = new float[15];
        this.u3 = -1.0f;
        this.v3 = new double[3];
        this.w3 = new double[3];
        this.x3 = new double[3];
        this.y3 = an.m;
        this.z3 = an.n;
        this.G3 = new Paint(2);
        this.H3 = new RectF();
        this.L3 = 5.0f;
        this.M3 = -0.7071f;
        this.N3 = 0.7071f;
        this.Q3 = new sg9();
        this.S3 = 1.0f;
        this.T3 = -1.0f;
        this.V3 = new Path();
        this.Y3 = -1.0f;
        this.Z3 = -1.0f;
        this.a4 = -1.0f;
        Paint paint2 = new Paint(2);
        this.b4 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.c4 = new int[1024];
        this.d4 = new int[1024];
        this.e4 = new float[1024];
        this.f4 = new float[1024];
        this.g4 = new float[1024];
        this.h4 = new float[1024];
        this.n4 = -1;
        this.p4 = -1;
        this.w4 = new long[2048];
        this.x4 = new float[2048];
        this.y4 = new float[2048];
        this.z4 = new float[2048];
        this.A4 = new float[2048];
        this.B4 = new long[2048];
        this.C4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.D4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.E4 = (float) Math.random();
        this.F4 = new Paint(2);
        this.G4 = new Paint(2);
        this.H4 = new RectF();
        this.I4 = new float[96];
        this.J4 = new float[96];
        this.K4 = new float[96];
        this.L4 = new float[96];
        this.M4 = new float[96];
        this.N4 = new long[96];
        this.R4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.S4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T4 = new RectF();
        this.U4 = 1.0f;
        this.V4 = 1.0f;
        this.X4 = true;
        this.Y4 = 1.0f;
        this.d5 = new Paint(2);
        this.e5 = new Rect();
        this.f5 = new RectF();
        this.g5 = new int[4];
        this.h5 = new float[4];
        this.i5 = new float[4];
        this.j5 = new float[q28.P3];
        this.k5 = new float[q28.P3];
        this.l5 = new float[q28.P3];
        this.m5 = new boolean[q28.P3];
        this.s5 = new float[q28.P3];
        this.t5 = new float[q28.P3];
        this.u5 = new float[q28.P3];
        this.v5 = new float[q28.P3];
        this.w5 = new float[q28.P3];
        this.x5 = new float[q28.P3];
        this.y5 = new float[q28.P3];
        this.z5 = new float[q28.P3];
        this.A5 = new float[q28.P3];
        this.B5 = new float[q28.P3];
        this.C5 = new float[q28.P3];
        this.D5 = new float[q28.P3];
        this.E5 = new boolean[q28.P3];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.G5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.H5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.I5 = new Path();
        this.J5 = new TextPaint(65);
        this.N5 = new RectF();
        this.O5 = new RectF();
        this.P5 = new Path();
        this.Q5 = new float[7];
        this.S5 = new Matrix();
        this.T5 = new Matrix();
        this.U5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.V5 = new LongSparseArray();
        this.W5 = new Path();
        this.Y5 = new RectF();
        this.Z5 = new RectF();
        this.a6 = new RectF();
        this.b6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.c6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.d6 = new Matrix();
        this.e6 = new Paint();
        this.p6 = 0.85f;
        this.r6 = new float[q28.q5];
        Paint paint6 = new Paint();
        this.s6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.t6 = 1.0f;
        this.u6 = true;
        this.y6 = -1.0f;
        this.z6 = -1;
        this.B6 = new SparseIntArray();
        this.C6 = -1;
        this.F6 = -1;
        this.G6 = new SweepGradient[4];
        this.S6 = new rg9(this);
        this.a7 = new Matrix();
        this.b7 = new Path();
        this.c7 = new RectF();
        this.d7 = new Path();
        this.e7 = new Path();
        this.f7 = -1;
        this.g7 = new RectF();
        this.h7 = new Matrix();
        this.i7 = new SparseArray();
        this.k7 = new RectF();
        this.l7 = new RectF();
        this.m7 = new RectF();
        this.n7 = new RectF();
        this.o7 = new RectF();
        this.r7 = 1.0f;
        this.s7 = 1.0f;
        this.v7 = 1.0f;
        this.w7 = 1.0f;
        this.y7 = new RectF();
        this.D7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.E7 = linearGradient2;
        Paint paint7 = new Paint();
        this.F7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.G7 = new Matrix();
        this.H7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.I7 = -1.0f;
        this.J7 = -1.0f;
        this.M7 = new RectF();
        this.N7 = new HashMap();
        this.O7 = new HashMap();
        this.P7 = -1;
        this.Q7 = J9;
        this.T7 = -1;
        this.U7 = -1;
        this.Y7 = an.M(20.17f);
        this.Z7 = -1;
        this.b8 = -1L;
        this.c8 = 1.0f;
        this.d8 = new RectF();
        this.e8 = new TextPaint(1);
        this.f8 = new TextPaint(1);
        this.g8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(q28.M1);
        this.i8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.m8 = oo6.M0(2131746056, null);
        this.n8 = oo6.M0(2131746066, null);
        int[] iArr = x51.b;
        this.v8 = new LinearGradient[iArr.length];
        this.w8 = new int[iArr.length];
        this.x8 = new y2a();
        this.y8 = -100;
        this.z8 = -100;
        this.C8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.M8 = new Path();
        this.N8 = new RectF();
        this.O8 = new RectF();
        this.P8 = new RectF();
        this.U8 = new Paint(3);
        this.V8 = new Paint(1);
        this.W8 = new RectF();
        this.g9 = -1.0f;
        this.o9 = new OverScroller(getContext());
        this.p9 = ViewConfiguration.get(getContext());
        this.t9 = new Runnable(this) { // from class: pg9
            public final /* synthetic */ wg9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b;
                wg9 wg9Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = wg9Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    wg9Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            wg9Var.l1(tL_starGiftUnique);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = wg9Var.M;
                        if (wg9Var.j1 >= 0.5f && wg9Var.l1 == 1 && !wg9Var.s9) {
                            float f = wg9Var.l9;
                            float f2 = wg9Var.m9;
                            float width = (wg9Var.getWidth() - an.M(28.0f)) / 6.0f;
                            float f3 = wg9Var.n1 + f2;
                            RectF rectF = wg9Var.y7;
                            float M2 = f3 - (rectF.top + an.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= an.M(14.0f) && f2 >= rectF.top + an.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - an.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = wg9.F9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    wg9Var.c();
                                    wg9Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.u9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.v9 = -1;
        this.w9 = new Paint(1);
        this.x9 = new Path();
        this.y9 = new float[12];
        this.z9 = new float[12];
        this.A9 = new long[12];
        this.B9 = new long[12];
        this.C9 = new float[12];
        this.D9 = new float[12];
        this.E9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.E9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = zk8Var;
        this.Q1 = w(R.drawable.msg_share);
        this.R1 = w(R.drawable.msg_download);
        this.S1 = w(R.drawable.msg_qr_scan);
        this.Z1.setTypeface(an.o());
        Drawable w = w(R.drawable.msg_colors);
        this.T1 = w;
        Drawable w2 = w(R.drawable.input_smile);
        this.U1 = w2;
        Drawable w3 = w(R.drawable.menu_gift);
        this.V1 = w3;
        this.b2 = new yf0(true);
        this.W1 = w(R.drawable.msg_retry);
        this.X1 = w(R.drawable.msg_recent);
        this.Y1 = new xg9();
        this.O1 = w(R.drawable.msg_copy);
        this.P1 = w(R.drawable.menu_premium_main);
        this.j7 = new Drawable[]{w, w2, w3};
        qi9 qi9Var = new qi9(R.raw.plane_logo_plain, an.M(60.0f), an.M(60.0f), false, null);
        this.c2 = qi9Var;
        qi9Var.N(this);
        qi9Var.G(1);
        qi9Var.setCallback(this);
        qi9Var.start();
        Paint paint8 = this.d2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.d2.setStrokeCap(Paint.Cap.ROUND);
        this.d2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G1.setTextSize(an.M(11.0f));
        this.H1.setTypeface(an.o());
        this.E1.setStyle(style);
        hp hpVar = new hp(false, true, true);
        this.P0 = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.n(0.35f, 280L, c93.h);
        hpVar.setCallback(this);
        hpVar.b = 3;
        ug9 t = t(J9);
        this.n = t;
        this.f7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (!str3.equals(M9) || (c = N9) == null) {
                c = gf9.c(str3, an.M(240.0f), mb4.c, 0.75f, null);
                this.x0 = c;
                N9 = c;
                M9 = str3;
            } else {
                this.x0 = c;
            }
            this.w0.a(c);
        }
        t1(false);
    }

    public static void C0(double d, double d2, double d3, double[] dArr) {
        double d4 = (0.2158037573d * d3) + (0.3963377774d * d2) + d;
        double d5 = (d - (0.1055613458d * d2)) - (0.0638541728d * d3);
        double d6 = (d - (d2 * 0.0894841775d)) - (d3 * 1.291485548d);
        double d7 = d4 * d4 * d4;
        double d8 = d5 * d5 * d5;
        double d9 = d6 * d6 * d6;
        dArr[0] = (0.2309699292d * d9) + ((4.0767416621d * d7) - (3.3077115913d * d8));
        dArr[1] = ((2.6097574011d * d8) + ((-1.2684380046d) * d7)) - (0.3413193965d * d9);
        dArr[2] = (d9 * 1.707614701d) + ((d7 * (-0.0041960863d)) - (d8 * 0.7034186147d));
    }

    public static int D0(float f, float f2, float f3, int i) {
        float h1 = h1(Color.red(i));
        float h12 = h1(Color.green(i));
        float h13 = h1(Color.blue(i));
        float cbrt = (float) Math.cbrt((0.051445995f * h13) + (0.53633255f * h12) + (0.41222146f * h1));
        float cbrt2 = (float) Math.cbrt((0.10739696f * h13) + (0.6806995f * h12) + (0.2119035f * h1));
        float cbrt3 = (float) Math.cbrt((h13 * 0.6299787f) + (h12 * 0.28171885f) + (h1 * 0.08830246f));
        float f4 = (0.4505937f * cbrt3) + ((1.9779985f * cbrt) - (2.4285922f * cbrt2));
        float f5 = ((cbrt2 * 0.78277177f) + (cbrt * 0.025904037f)) - (cbrt3 * 0.80867577f);
        float hypot = (float) Math.hypot(f4, f5);
        float min = hypot > 1.0E-5f ? Math.min(f3, f2 * hypot) / hypot : 0.0f;
        float f6 = f4 * min;
        float f7 = f5 * min;
        float f8 = (0.21580376f * f7) + (0.39633778f * f6) + f;
        float f9 = (f - (0.105561346f * f6)) - (0.06385417f * f7);
        float f10 = (f - (f6 * 0.08948418f)) - (f7 * 1.2914855f);
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        return Color.rgb(w0((0.23096994f * f13) + ((4.0767417f * f11) - (3.3077116f * f12))), w0(((2.6097574f * f12) + ((-1.268438f) * f11)) - (0.34131938f * f13)), w0((f13 * 1.7076147f) + ((f11 * (-0.0041960864f)) - (f12 * 0.7034186f))));
    }

    public static float S(float f, float f2) {
        float f3 = f - 1.0f;
        return w50.y(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
    }

    public static int W0(int i) {
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        n1(i, dArr);
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            return -1;
        }
        b0(0.96d, Math.min(0.06d, hypot * 0.7d), Math.atan2(dArr[2], dArr[1]), dArr2);
        return Color.rgb((int) Math.round(r(d0(r(dArr2[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[2]))) * 255.0d));
    }

    public static int Z0(int i) {
        double[] dArr = new double[3];
        fr2.k(i, dArr);
        return fr2.p(fr2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return fr2.p(i, (int) (Utilities.l(f) * Color.alpha(i)));
    }

    public static void b0(double d, double d2, double d3, double[] dArr) {
        double cos = Math.cos(d3);
        double sin = Math.sin(d3);
        C0(d, d2 * cos, d2 * sin, dArr);
        if (p0(dArr)) {
            return;
        }
        double d4 = 0.0d;
        double d5 = d2;
        for (int i = 0; i < 14; i++) {
            double d6 = (d4 + d5) / 2.0d;
            C0(d, d6 * cos, d6 * sin, dArr);
            if (p0(dArr)) {
                d4 = d6;
            } else {
                d5 = d6;
            }
        }
        C0(d, d4 * cos, d4 * sin, dArr);
    }

    public static float c0(double d) {
        return (float) (d - Math.floor(d));
    }

    public static double d0(double d) {
        return d <= 0.0031308d ? d * 12.92d : (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d;
    }

    public static float e1(boolean z, boolean z2, float f) {
        if (!z) {
            if (!z2) {
                f -= 0.135f;
            }
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f < 0.315f) {
                return h(f / 0.315f);
            }
        } else if (f > 0.0f) {
            return wr1.v(f, 0.18f, 1.0f, 0.0f);
        }
        return 1.0f;
    }

    public static float f1(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return uwb.B(l, 2.0f, 3.0f, l * l);
    }

    public static int g(float f, int i) {
        return (((int) (Math.max(0.0f, Math.min(1.0f, f)) * 255.0f)) << 24) | (i & 16777215);
    }

    public static double g1(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    public static float h(float f) {
        float f2 = f - 1.0f;
        return w50.y(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        return k00.q() && gl6.e(256);
    }

    public static float j(long j, float f, float f2) {
        if (j == 0) {
            return 1.0f;
        }
        float currentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - j) / 320.0f;
        if (currentAnimationTimeMillis <= 0.0f || currentAnimationTimeMillis >= 1.0f) {
            return 1.0f;
        }
        if (currentAnimationTimeMillis < 0.25f) {
            return (f * ((float) Math.sin((currentAnimationTimeMillis * 1.5707963267948966d) / 0.25d))) + 1.0f;
        }
        if (currentAnimationTimeMillis < 0.6f) {
            float f3 = (currentAnimationTimeMillis - 0.25f) / 0.35f;
            return an.V1(f + 1.0f, 1.0f - f2, uwb.B(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return an.V1(1.0f - f2, 1.0f, uwb.B(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (G9 == null) {
            int length = x51.b.length;
            G9 = new int[length];
            H9 = new int[length];
            I9 = new int[length];
            for (int i = 0; i < length; i++) {
                G9[i] = x(x51.b[i], false);
                H9[i] = x(x51.c[i], true);
                I9[i] = v(G9[i], H9[i]);
            }
        }
    }

    public static float k0(int i, int i2, int i3) {
        int i4 = (i3 * 1442695041) + (i2 * 668265263) + (i * 374761393);
        int i5 = (i4 ^ (i4 >>> 13)) * 1274126177;
        return ((i5 ^ (i5 >>> 16)) & 65535) / 65535.0f;
    }

    public static int k1(int i, int i2) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        if (fr2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            fr2.k(i3, dArr);
            for (int i5 = 0; i5 < 40 && fr2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = fr2.b(max, dArr[1], dArr[2]);
            }
        }
        return fr2.p(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = an.M(8.0f);
        return !rectF.isEmpty() && f >= rectF.left - M && f <= rectF.right + M && f2 >= rectF.top - M && f2 <= rectF.bottom + M;
    }

    public static void n1(int i, double[] dArr) {
        double v0 = v0(Color.red(i) / 255.0d);
        double v02 = v0(Color.green(i) / 255.0d);
        double v03 = v0(Color.blue(i) / 255.0d);
        double cbrt = Math.cbrt((0.0514459929d * v03) + (0.5363325363d * v02) + (0.4122214708d * v0));
        double cbrt2 = Math.cbrt((0.1073969566d * v03) + (0.6806995451d * v02) + (0.2119034982d * v0));
        double cbrt3 = Math.cbrt((v03 * 0.6299787005d) + (v02 * 0.2817188376d) + (v0 * 0.0883024619d));
        dArr[0] = ((0.793617785d * cbrt2) + (0.2104542553d * cbrt)) - (0.0040720468d * cbrt3);
        dArr[1] = (0.4505937099d * cbrt3) + ((1.9779984951d * cbrt) - (2.428592205d * cbrt2));
        dArr[2] = ((cbrt2 * 0.7827717662d) + (cbrt * 0.0259040371d)) - (cbrt3 * 0.808675766d);
    }

    public static boolean p0(double[] dArr) {
        double d = dArr[0];
        if (d >= -1.0E-4d && d <= 1.0001d) {
            double d2 = dArr[1];
            if (d2 >= -1.0E-4d && d2 <= 1.0001d) {
                double d3 = dArr[2];
                if (d3 >= -1.0E-4d && d3 <= 1.0001d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Bitmap q0(Bitmap bitmap, Bitmap bitmap2, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = 16777215 & i;
        int i4 = i >>> 24;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5] = ((((iArr[i5] >>> 24) * i4) / q28.d4) << 24) | i3;
        }
        if (bitmap2 == null || !bitmap2.isMutable() || bitmap2.getWidth() != width || bitmap2.getHeight() != height) {
            bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap3 = bitmap2;
        bitmap3.setPixels(iArr, 0, width, 0, 0, width, height);
        bitmap3.setHasMipMap(bitmap.hasMipMap());
        return bitmap3;
    }

    public static double r(double d) {
        if (d < 0.0d) {
            return 0.0d;
        }
        if (d > 1.0d) {
            return 1.0d;
        }
        return d;
    }

    public static Bitmap r0(tg9 tg9Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = tg9Var.m;
            if (bitmap2 != null && tg9Var.n == bitmap && tg9Var.p == tg9Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, tg9Var.j);
            tg9Var.m = q0;
            tg9Var.n = bitmap;
            tg9Var.p = tg9Var.j;
            return q0;
        }
        Bitmap bitmap3 = tg9Var.k;
        if (bitmap3 != null && tg9Var.l == bitmap && tg9Var.o == tg9Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, tg9Var.j);
        tg9Var.k = q02;
        tg9Var.l = bitmap;
        tg9Var.o = tg9Var.j;
        return q02;
    }

    public static void s(int[] iArr, byte[] bArr, int i) {
        int i2 = 16777215 & i;
        int i3 = i >>> 24;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = ((((bArr[i4] & q28.d4) * i3) / q28.d4) << 24) | i2;
        }
    }

    public static float s1(float f, float f2, float f3) {
        float O = (f - f3) / an.O(1.7f);
        float O2 = f2 / an.O(3.2f);
        return an.O(3.6f) * (((v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f) + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(tg9 tg9Var) {
        if (!this.k2) {
            tg9Var.h = this.s < 1.0f && this.r != null;
            if (tg9Var.a == 2) {
                Z(tg9Var);
                if (tg9Var.e == null) {
                    tg9Var.f = this.l2;
                }
            }
            tg9 tg9Var2 = this.K;
            if (tg9Var2 != null && tg9Var2 != this.J) {
                P0(tg9Var2);
            }
            this.K = this.J;
            this.J = tg9Var;
            this.L = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
            return;
        }
        tg9 tg9Var3 = this.K;
        if (tg9Var3 != null && tg9Var3 != this.J) {
            P0(tg9Var3);
        }
        tg9 tg9Var4 = this.J;
        if (tg9Var4 != tg9Var) {
            P0(tg9Var4);
        }
        this.K = null;
        this.J = tg9Var;
        if (tg9Var.a == 2) {
            Z(tg9Var);
            if (tg9Var.e == null) {
                tg9Var.f = this.l2;
            }
        }
        this.L = AnimationUtils.currentAnimationTimeMillis() - 10000;
        invalidate();
    }

    private void setSceneFromCard(ug9 ug9Var) {
        Y0(ug9Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.k2) {
            return;
        }
        this.u2 = j(this.s2, 0.03f, 0.005f);
        this.s2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static ug9 t(int i) {
        ug9 ug9Var = new ug9();
        ug9Var.a = (byte) 0;
        ug9Var.f = i;
        if (i == K9) {
            ug9Var.b = -12602881;
            ug9Var.c = -15308082;
            ug9Var.d = x51.d[i];
        } else {
            ug9Var.b = x(x51.b[i], false);
            ug9Var.c = x(x51.c[i], true);
            ug9Var.d = x51.d[i];
        }
        if (i == K9) {
            ug9Var.e = -16747023;
        } else {
            k();
            ug9Var.e = I9[i];
        }
        ug9Var.h = Z0(ug9Var.b);
        ug9Var.g = gf9.k(0.5f, ug9Var.b, ug9Var.c);
        return ug9Var;
    }

    public static int u(ug9 ug9Var) {
        int i;
        double d;
        if (ug9Var != null) {
            i = fr2.f(0.5f, ug9Var.b, ug9Var.c);
            d = fr2.h(ug9Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = inf.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        return fr2.l(ug9Var != null ? ug9Var.h : TLObject.FLAG_30, fr2.l(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(q28.d4, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(q28.d4, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(q28.d4, Math.round((f * Color.blue(i)) + f2))))));
    }

    public static double u0(int i, int i2) {
        long j = (i * (-7046029254386353131L)) ^ (i2 * (-4417276706812531889L));
        long j2 = (j ^ (j >>> 31)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >>> 27)) * (-7723592293110705685L);
        return ((j3 ^ (j3 >>> 31)) >>> 11) / 9.007199254740992E15d;
    }

    public static float u1(float f) {
        int floor = (int) Math.floor(f);
        float f2 = f - floor;
        float B = uwb.B(f2, 2.0f, 3.0f, f2 * f2);
        float c0 = c0(Math.sin(floor * 127.1d) * 43758.5453d);
        return ((c0(Math.sin((floor + 1) * 127.1d) * 43758.5453d) - c0) * B) + c0;
    }

    public static int v(int i, int i2) {
        double d;
        double atan2;
        double min;
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        double[] dArr3 = new double[3];
        n1(i2, dArr);
        n1(i, dArr2);
        double d2 = dArr[0];
        double d3 = d2 < 0.45d ? d2 - 0.03d : 2.0d;
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            double d4 = (dArr[1] * 0.6d) + (dArr2[1] * 0.4d);
            double d5 = (dArr[2] * 0.6d) + (dArr2[2] * 0.4d);
            atan2 = Math.atan2(d5, d4);
            d = 2.0d;
            min = Math.min(0.012d, Math.hypot(d4, d5));
        } else {
            d = 2.0d;
            atan2 = Math.atan2(dArr[2], dArr[1]);
            min = Math.min((hypot * 1.25d) + 0.02d, 0.2d);
        }
        double d6 = 0.9d;
        double d7 = 0.2d;
        int i3 = 0;
        while (i3 < 12) {
            double d8 = (d7 + d6) / d;
            double d9 = atan2;
            double d10 = min;
            b0(d8, d10, d9, dArr3);
            if (1.05d / (((r(dArr3[2]) * 0.0722d) + ((r(dArr3[1]) * 0.7152d) + (r(dArr3[0]) * 0.2126d))) + 0.05d) > 4.4d) {
                d7 = d8;
            } else {
                d6 = d8;
            }
            i3++;
            min = d10;
            atan2 = d9;
        }
        double d11 = atan2;
        double d12 = min;
        double d13 = (d7 + d6) / d;
        if (d13 > d3) {
            d13 = Math.max(0.05d, d3);
        }
        b0(d13, d12, d11, dArr3);
        return Color.rgb((int) Math.round(r(d0(r(dArr3[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[2]))) * 255.0d));
    }

    public static double v0(double d) {
        return d <= 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public static float v1(float f, float f2, int i) {
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        float f3 = f - floor;
        float f4 = f2 - floor2;
        float B = uwb.B(f3, 2.0f, 3.0f, f3 * f3);
        float B2 = uwb.B(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float z = jl4.z(k02, k0, B, k0);
        return (((((k04 - k03) * B) + k03) - z) * B2) + z;
    }

    public static int w0(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return Math.round(Math.max(0.0f, Math.min(1.0f, max <= 0.0031308f ? max * 12.92f : (((float) Math.pow(max, 0.4166666567325592d)) * 1.055f) - 0.055f)) * 255.0f);
    }

    public static int x(int i, boolean z) {
        double[] dArr = new double[3];
        fr2.k(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return fr2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(tg9 tg9Var) {
        float[] fArr = inf.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ tg9Var.s;
        PorterDuffColorFilter porterDuffColorFilter = tg9Var.u;
        if (porterDuffColorFilter != null && tg9Var.t == i) {
            return porterDuffColorFilter;
        }
        tg9Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(fr2.f(fArr[14] / 100.0f, tg9Var.s, -1), PorterDuff.Mode.SRC_IN);
        tg9Var.u = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public static float x1(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 2.4000000953674316d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x024b, code lost:
    
        if (r7 <= 1500) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x05f4  */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71, types: [int] */
    /* JADX WARN: Type inference failed for: r5v88 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(Canvas canvas, int i) {
        float V1;
        float f;
        int i2;
        Bitmap bitmap;
        int i3;
        int i4;
        float f2;
        int i5;
        float f3;
        float f4;
        long currentTimeMillis;
        float l;
        float f5;
        float f6;
        float y;
        float f7;
        int i6;
        TextPaint textPaint;
        StaticLayout staticLayout;
        String str;
        int i7;
        float f8;
        int i8;
        StaticLayout staticLayout2;
        int i9;
        float f9;
        float f10;
        int i10;
        int i11;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float f11;
        float pow;
        float f12;
        float[] fArr5;
        float[] fArr6;
        RectF rectF;
        float f13;
        int i12;
        boolean z;
        float f14;
        boolean z2;
        int i13;
        boolean[] zArr;
        int i14;
        float O;
        float nextFloat;
        float f15;
        int i15;
        float f16;
        float f17;
        Canvas canvas2 = canvas;
        canvas2.save();
        if (this.U4 >= 1.0f) {
            V1 = 1.0f;
        } else {
            boolean z3 = this.X4;
            float f18 = this.Y4;
            V1 = z3 ? an.V1(0.9f, 1.0f, f18) : an.V1(0.92f, 1.0f, f18);
        }
        float l2 = 1.0f - (this.s2 == 0 ? 1.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.s2) / 320.0f));
        float j = (((this.u2 - 1.0f) * l2 * l2) + j(this.s2, 0.03f, 0.005f)) * V1;
        if (this.v0 != 0) {
            float currentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - this.v0) / 360.0f;
            if (currentAnimationTimeMillis >= 1.0f) {
                this.v0 = 0L;
            } else if (currentAnimationTimeMillis > 0.0f) {
                j *= 1.0f - ((1.0f - (currentAnimationTimeMillis * 0.3f)) * (((float) Math.sin(currentAnimationTimeMillis * 3.141592653589793d)) * 0.03f));
            }
        }
        float f19 = i;
        canvas2.scale(j, j, f19 / 2.0f, (l() / 2.0f) + m());
        float width = getWidth() * 0.745f;
        float l3 = l();
        float f20 = (f19 - width) / 2.0f;
        float m = m();
        float f21 = f20 + width;
        float f22 = l3 + m;
        this.K1.set(f20, m, f21, f22);
        this.F1.setColor(-1);
        RectF rectF2 = this.K1;
        int p = fr2.p(fr2.f(0.4f, N0(), -16777216), 16);
        Bitmap bitmap2 = this.a5;
        int i16 = 3;
        if (bitmap2 == null) {
            K0();
            i4 = 2;
            f = 2.0f;
            i3 = 1;
            i2 = 0;
        } else {
            f = 2.0f;
            byte[] bArr = Q9;
            int i17 = R9;
            i2 = 0;
            if (p != this.c5) {
                this.c5 = p;
                s(this.b5, bArr, p);
                bitmap2.setPixels(this.b5, 0, i17, 0, 0, i17, i17);
                bitmap = bitmap2;
            } else {
                bitmap = bitmap2;
            }
            float f23 = S9 * 4.0f;
            float f24 = T9 * 4.0f;
            float M = an.M(4.0f);
            i3 = 1;
            int[] iArr = this.g5;
            iArr[0] = 0;
            int i18 = T9;
            iArr[1] = i18;
            iArr[2] = i17 - i18;
            iArr[3] = i17;
            float[] fArr7 = this.h5;
            i4 = 2;
            float f25 = rectF2.left - f23;
            fArr7[0] = f25;
            fArr7[1] = f25 + f24;
            float f26 = rectF2.right + f23;
            fArr7[3] = f26;
            fArr7[2] = f26 - f24;
            float[] fArr8 = this.i5;
            float f27 = (rectF2.top - f23) + M;
            fArr8[0] = f27;
            fArr8[1] = f27 + f24;
            float f28 = rectF2.bottom + f23 + M;
            fArr8[3] = f28;
            fArr8[2] = f28 - f24;
            for (int i19 = 0; i19 < i16; i19++) {
                int i20 = 0;
                while (i20 < i16) {
                    Rect rect = this.e5;
                    int[] iArr2 = this.g5;
                    int i21 = i20 + 1;
                    int i22 = i16;
                    int i23 = i19 + 1;
                    rect.set(iArr2[i20], iArr2[i19], iArr2[i21], iArr2[i23]);
                    RectF rectF3 = this.f5;
                    float[] fArr9 = this.h5;
                    float f29 = fArr9[i20];
                    float[] fArr10 = this.i5;
                    rectF3.set(f29, fArr10[i19], fArr9[i21], fArr10[i23]);
                    canvas2.drawBitmap(bitmap, this.e5, this.f5, this.d5);
                    i20 = i21;
                    i16 = i22;
                }
            }
        }
        int i24 = i16;
        canvas2.drawRoundRect(this.K1, an.M(30.0f), an.M(30.0f), this.F1);
        this.w0.r.set(f20, m, f21, f22);
        int N0 = N0();
        float f30 = 0.7f * width;
        float f31 = (width - f30) / f;
        float f32 = f20 + f31;
        float V12 = an.V1(width * 0.12f, f31, this.H2) + m;
        gf9 gf9Var = this.w0;
        if (gf9Var.y != N0 || gf9Var.z == null) {
            gf9Var.y = N0;
            gf9Var.z = new PorterDuffColorFilter(N0, PorterDuff.Mode.SRC_IN);
        }
        this.w0.e(canvas2, f32, V12, f30);
        float f33 = (this.w0.m == null ? 0.0f : (r11.k * f30) / r11.b) / f;
        float f34 = f30 / f;
        float f35 = f32 + f34;
        float f36 = f34 + V12;
        float T = T(1.0f);
        canvas2.save();
        canvas2.scale(T, T, f35, f36);
        this.D1.setColor(N0);
        canvas2.drawCircle(f35, f36, f33, this.D1);
        gf9 gf9Var2 = this.w0;
        if (gf9Var2.q == i4) {
            f2 = 1.0f;
            i5 = N0;
            if (gf9Var2.p == 0) {
                currentTimeMillis = -1;
                f3 = 0.12f;
                f4 = f33;
            } else {
                f3 = 0.12f;
                f4 = f33;
                currentTimeMillis = System.currentTimeMillis() - gf9Var2.p;
            }
            l = (!this.Y2 || currentTimeMillis == Long.MAX_VALUE) ? f2 : currentTimeMillis < 0 ? 0.0f : Utilities.l(currentTimeMillis / 500.0f);
            if (l < f2) {
                f5 = f30;
                f6 = f4;
                y = f2;
            } else {
                f5 = f30;
                f6 = f4;
                y = w50.y((float) Math.sin(l * 3.141592653589793d), 0.015f, l, f2 - ((float) Math.pow(f2 - l, 3.0d)));
            }
            if (y <= 0.004f) {
                canvas2.save();
                this.I5.rewind();
                f7 = 0.004f;
                this.I5.addCircle(f35, f36, f6, Path.Direction.CW);
                canvas2.clipPath(this.I5);
                float min = (f2 - Math.min(f2, y)) * f6 * 0.55f;
                float f37 = (y * 0.5f) + 0.5f;
                canvas2.translate(-min, min);
                canvas2.scale(f37, f37, f35, f36);
                if (!this.Y2 || this.W2 == null) {
                    this.c2.setAlpha((int) (Utilities.l(l * f) * 255.0f));
                    this.c2.setBounds((int) (f35 - f6), (int) (f36 - f6), (int) (f35 + f6), (int) (f36 + f6));
                    this.c2.draw(canvas2);
                    this.c2.setAlpha(q28.d4);
                } else {
                    this.g7.set(f35 - f6, f36 - f6, f35 + f6, f36 + f6);
                    canvas2.drawBitmap(this.W2, (Rect) null, this.g7, this.X2);
                }
                canvas2.restore();
            } else {
                f7 = 0.004f;
            }
            canvas2.restore();
            i6 = (int) width;
            textPaint = this.J5;
            staticLayout = this.L5;
            if (staticLayout == null && this.M5 == i6) {
                f8 = V12;
            } else {
                this.M5 = i6;
                str = this.f;
                if (str == null) {
                    str = "";
                }
                String upperCase = str.toUpperCase();
                textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
                int M2 = i6 - (an.M(20.0f) << 1);
                this.L5 = null;
                i7 = i2;
                while (i7 <= 2) {
                    if (i7 == 0) {
                        this.K5 = w(R.drawable.qr_at_large);
                        textPaint.setTextSize(an.M(30.0f));
                    } else if (i7 == i3) {
                        this.K5 = w(R.drawable.qr_at_medium);
                        textPaint.setTextSize(an.M(25.0f));
                    } else {
                        this.K5 = w(R.drawable.qr_at_small);
                        textPaint.setTextSize(an.M(19.0f));
                    }
                    Drawable drawable = this.K5;
                    int i25 = i2;
                    drawable.setBounds(i25, i25, drawable.getIntrinsicWidth(), this.K5.getIntrinsicHeight());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h ? w50.i(" ", upperCase) : upperCase);
                    if (this.h) {
                        f8 = V12;
                        spannableStringBuilder.setSpan(new tta(this.K5), 0, 1, 33);
                    } else {
                        f8 = V12;
                    }
                    float width2 = this.h ? this.K5.getBounds().width() : 0;
                    float measureText = textPaint.measureText(spannableStringBuilder, this.h ? 1 : 0, spannableStringBuilder.length()) + width2;
                    if (i7 > 1 || measureText <= M2) {
                        int i26 = measureText > ((float) M2) ? 2 : 1;
                        int M3 = i26 > 1 ? an.M(f) + (((int) (measureText + width2)) / 2) : M2;
                        if (M3 > M2) {
                            M3 = an.M(4.0f) + (((int) (measureText + width2)) / 3);
                            i8 = i24;
                        } else {
                            i8 = i26;
                        }
                        int i27 = M3;
                        this.L5 = yib.c(spannableStringBuilder, textPaint, i27, Layout.Alignment.ALIGN_CENTER, 0.0f, null, Math.min(an.M(10.0f) + i27, i6), i8, true);
                        staticLayout = this.L5;
                    } else {
                        i7++;
                        V12 = f8;
                        i3 = 1;
                        i2 = 0;
                    }
                }
                f8 = V12;
                staticLayout = this.L5;
            }
            staticLayout2 = staticLayout;
            if (staticLayout2 == null) {
                int i28 = i5;
                this.J5.setColor(i28);
                this.K5.setColorFilter(m1(i28));
                float descent = (this.J5.descent() - this.J5.ascent()) * staticLayout2.getLineCount();
                float f38 = f8 + f5;
                boolean z4 = this.r5 && !this.Y2;
                float f39 = this.H2;
                float f40 = z4 ? f39 < 0.999f ? 1.0f : 0.0f : 1.0f - f39;
                f9 = 36.0f;
                float f41 = f;
                float x = wr1.x(width, staticLayout2.getWidth(), f41, f20);
                float M4 = ((((f22 - f38) - descent) / f41) + f38) - an.M(4.0f);
                if (!z4 || this.q5 == staticLayout2) {
                    f13 = descent;
                    i12 = i28;
                    z = z4;
                    f14 = 0.82f;
                    f10 = 1.6f;
                } else {
                    Random random = this.i1;
                    this.q5 = staticLayout2;
                    this.n5 = 0;
                    f10 = 1.6f;
                    int max = Math.max(1, staticLayout2.getWidth());
                    int max2 = Math.max(1, staticLayout2.getHeight());
                    Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ALPHA_8);
                    staticLayout2.draw(new Canvas(createBitmap));
                    int[] iArr3 = new int[max];
                    int max3 = Math.max(2, an.M(2.0f));
                    int i29 = max3 / 2;
                    f13 = descent;
                    i12 = i28;
                    z = z4;
                    int i30 = i29;
                    int i31 = max;
                    int i32 = 0;
                    int i33 = 0;
                    while (true) {
                        i15 = 96;
                        if (i30 >= max2) {
                            break;
                        }
                        int i34 = i30;
                        int[] iArr4 = iArr3;
                        Bitmap bitmap3 = createBitmap;
                        int i35 = max;
                        bitmap3.getPixels(iArr4, 0, i35, 0, i34, max, 1);
                        int i36 = i33;
                        for (int i37 = i29; i37 < i35; i37 += max3) {
                            if ((iArr4[i37] >>> 24) >= 96) {
                                i32++;
                                if (i37 < i31) {
                                    i31 = i37;
                                }
                                if (i37 > i36) {
                                    i36 = i37;
                                }
                            }
                        }
                        max = i35;
                        i30 = i34 + max3;
                        i33 = i36;
                        createBitmap = bitmap3;
                        iArr3 = iArr4;
                    }
                    int[] iArr5 = iArr3;
                    Bitmap bitmap4 = createBitmap;
                    int i38 = max;
                    if (i32 == 0) {
                        bitmap4.recycle();
                        this.o5 = 0.0f;
                        this.p5 = i38;
                        f14 = 0.82f;
                    } else {
                        this.o5 = i31;
                        this.p5 = Math.max(1, i33 - i31);
                        float min2 = Math.min(1.0f, Math.max(80, Math.min(q28.d3, (int) (r4 / an.O(1.3f)))) / i32);
                        float f42 = 0.82f;
                        int i39 = i29;
                        while (i39 < max2) {
                            bitmap4.getPixels(iArr5, 0, i38, 0, i39, i38, 1);
                            int i40 = i29;
                            while (true) {
                                if (i40 >= i38) {
                                    f16 = f42;
                                    break;
                                }
                                f16 = f42;
                                if (this.n5 >= 240) {
                                    break;
                                }
                                if ((iArr5[i40] >>> 24) < i15 || random.nextFloat() > min2) {
                                    f17 = min2;
                                } else {
                                    int i41 = this.n5;
                                    this.n5 = i41 + 1;
                                    float f43 = i40;
                                    this.j5[i41] = f43;
                                    f17 = min2;
                                    this.k5[i41] = i39;
                                    this.l5[i41] = g09.f(random, 0.18f, ((f43 - this.o5) * f16) / this.p5);
                                    this.m5[i41] = false;
                                }
                                i40 += max3;
                                f42 = f16;
                                min2 = f17;
                                i15 = 96;
                            }
                            i39 += max3;
                            f42 = f16;
                            min2 = min2;
                            i15 = 96;
                        }
                        f14 = f42;
                        z2 = false;
                        bitmap4.recycle();
                        if (f40 <= f7) {
                            canvas2.save();
                            canvas2.translate(x, M4);
                            float T2 = T(f40);
                            canvas2.scale(T2, T2, staticLayout2.getWidth() / 2.0f, f13 / 2.0f);
                            if (z) {
                                float f44 = -an.M(8.0f);
                                float f45 = -an.M(4.0f);
                                float M5 = an.M(8.0f) + staticLayout2.getWidth();
                                float M6 = an.M(4.0f) + staticLayout2.getHeight();
                                i9 = i12;
                                i13 = q28.P3;
                                canvas2.saveLayer(f44, f45, M5, M6, null);
                                staticLayout2.draw(canvas2);
                                float f46 = this.H2 * 1.12f;
                                float f47 = this.o5;
                                float f48 = this.p5;
                                float f49 = (((f46 - 0.18f) * f48) / f14) + f47;
                                this.I.setScale(Math.max(1.0f, cz6.c(f48, f46, f14, f47) - f49), 1.0f);
                                this.I.postTranslate(f49, 0.0f);
                                this.G5.setLocalMatrix(this.I);
                                canvas2.drawRect(-an.M(8.0f), -an.M(4.0f), an.M(8.0f) + staticLayout2.getWidth(), an.M(4.0f) + staticLayout2.getHeight(), this.H5);
                                canvas.restore();
                                canvas2 = canvas;
                            } else {
                                i9 = i12;
                                i13 = q28.P3;
                                if (f40 < 1.0f) {
                                    canvas2 = canvas;
                                    canvas2.saveLayerAlpha(0.0f, -an.M(4.0f), staticLayout2.getWidth(), f13 + an.M(4.0f), (int) (f40 * 255.0f));
                                } else {
                                    canvas2 = canvas;
                                }
                                staticLayout2.draw(canvas2);
                                if (f40 < 1.0f) {
                                    canvas2.restore();
                                }
                            }
                            canvas2.restore();
                        } else {
                            i9 = i12;
                            i13 = q28.P3;
                        }
                        if (z) {
                            boolean[] zArr2 = this.m5;
                            Random random2 = this.i1;
                            float f50 = this.H2 * 1.12f;
                            for (?? r5 = z2; r5 < this.n5; r5++) {
                                boolean z5 = this.l5[r5] < f50 ? true : z2;
                                if (!z5 || zArr2[r5] || this.J2 != 1.0f || (i14 = this.F5) >= i13) {
                                    zArr = zArr2;
                                } else {
                                    this.F5 = i14 + 1;
                                    boolean z6 = random2.nextFloat() < f3 ? true : z2;
                                    float[] fArr11 = this.s5;
                                    float[] fArr12 = this.x5;
                                    float nextFloat2 = ((random2.nextFloat() - 0.5f) * an.M(2.0f)) + this.j5[r5] + x;
                                    fArr12[i14] = nextFloat2;
                                    fArr11[i14] = nextFloat2;
                                    float[] fArr13 = this.t5;
                                    float[] fArr14 = this.y5;
                                    zArr = zArr2;
                                    float nextFloat3 = ((random2.nextFloat() - 0.5f) * an.M(2.0f)) + this.k5[r5] + M4;
                                    fArr14[i14] = nextFloat3;
                                    fArr13[i14] = nextFloat3;
                                    this.u5[i14] = ((random2.nextFloat() - 0.5f) * an.M(36.0f)) + an.M(6.0f);
                                    this.v5[i14] = -((random2.nextFloat() * an.M(36.0f)) + an.M(18.0f));
                                    this.w5[i14] = -((random2.nextFloat() * an.M(70.0f)) + an.M(60.0f));
                                    float[] fArr15 = this.z5;
                                    if (z6) {
                                        O = an.O(f10);
                                        nextFloat = random2.nextFloat();
                                        f15 = 0.8f;
                                    } else {
                                        O = an.O(1.2f);
                                        nextFloat = random2.nextFloat();
                                        f15 = 1.3f;
                                    }
                                    fArr15[i14] = wr1.e(f15, nextFloat, O);
                                    this.A5[i14] = g09.f(random2, 0.4f, 0.6f);
                                    this.B5[i14] = 0.0f;
                                    this.C5[i14] = g09.f(random2, 3.0f, 4.0f);
                                    this.D5[i14] = random2.nextFloat() * 6.2832f;
                                    this.E5[i14] = z6;
                                }
                                zArr[r5] = z5;
                                zArr2 = zArr;
                                i13 = q28.P3;
                            }
                        }
                    }
                }
                z2 = false;
                if (f40 <= f7) {
                }
                if (z) {
                }
            } else {
                i9 = i5;
                f9 = 36.0f;
                f10 = 1.6f;
            }
            if (!this.Y2 && (i10 = this.F5) > 0) {
                RectF rectF4 = this.K1;
                boolean[] zArr3 = this.E5;
                float[] fArr16 = this.D5;
                float[] fArr17 = this.C5;
                float[] fArr18 = this.z5;
                float[] fArr19 = this.y5;
                float[] fArr20 = this.x5;
                float[] fArr21 = this.w5;
                float[] fArr22 = this.A5;
                float[] fArr23 = this.t5;
                float[] fArr24 = this.s5;
                float[] fArr25 = this.B5;
                Paint paint = this.D1;
                float[] fArr26 = this.v5;
                float[] fArr27 = this.u5;
                float f51 = this.c3 * 0.016667f;
                i11 = i10 - 1;
                while (i11 >= 0) {
                    float f52 = fArr25[i11] + f51;
                    fArr25[i11] = f52;
                    if (f52 >= fArr22[i11]) {
                        fArr = fArr16;
                        int i42 = this.F5 - 1;
                        this.F5 = i42;
                        fArr24[i11] = fArr24[i42];
                        fArr23[i11] = fArr23[i42];
                        fArr27[i11] = fArr27[i42];
                        fArr26[i11] = fArr26[i42];
                        fArr21[i11] = fArr21[i42];
                        fArr20[i11] = fArr20[i42];
                        fArr19[i11] = fArr19[i42];
                        fArr18[i11] = fArr18[i42];
                        fArr22[i11] = fArr22[i42];
                        fArr25[i11] = fArr25[i42];
                        fArr17[i11] = fArr17[i42];
                        fArr[i11] = fArr[i42];
                        zArr3[i11] = zArr3[i42];
                        rectF = rectF4;
                        f11 = f51;
                        fArr2 = fArr17;
                        fArr4 = fArr18;
                        fArr5 = fArr19;
                        fArr6 = fArr20;
                        fArr3 = fArr25;
                    } else {
                        fArr = fArr16;
                        fArr26[i11] = (fArr21[i11] * f51) + fArr26[i11];
                        fArr2 = fArr17;
                        fArr3 = fArr25;
                        fArr27[i11] = uwb.B(f51, f10, 1.0f, fArr27[i11]);
                        fArr26[i11] = uwb.B(f51, 0.8f, 1.0f, fArr26[i11]);
                        fArr24[i11] = (fArr27[i11] * f51) + fArr24[i11];
                        float f53 = (fArr26[i11] * f51) + fArr23[i11];
                        fArr23[i11] = f53;
                        float f54 = fArr24[i11] - fArr20[i11];
                        float f55 = f53 - fArr19[i11];
                        float f56 = (f55 * f55) + (f54 * f54);
                        fArr4 = fArr18;
                        float sqrt = (float) Math.sqrt(f56);
                        float f57 = fArr3[i11] / fArr22[i11];
                        if (f57 < 0.08f) {
                            pow = f57 / 0.08f;
                            f11 = f51;
                            f12 = sqrt;
                        } else {
                            f11 = f51;
                            pow = (float) Math.pow(jl4.y(f57, 0.08f, 0.92f, 1.0f), 0.550000011920929d);
                            f12 = sqrt;
                        }
                        float exp = pow * ((float) Math.exp((-f12) / an.M(90.0f)));
                        float min3 = (1.0f - (Math.min(1.0f, f12 / an.M(90.0f)) * 0.4f)) * (fArr4[i11] / 2.0f);
                        float hypot = (float) Math.hypot(fArr27[i11], fArr26[i11]);
                        float f58 = fArr24[i11];
                        float f59 = fArr23[i11];
                        if (hypot > 1.0f) {
                            fArr5 = fArr19;
                            float sin = ((float) Math.sin((fArr3[i11] * fArr2[i11]) + fArr[i11])) * an.M(3.0f);
                            f58 = w50.B(-fArr26[i11], hypot, sin, f58);
                            f59 = w50.B(fArr27[i11], hypot, sin, f59);
                        } else {
                            fArr5 = fArr19;
                        }
                        float min4 = Math.min(1.0f, Math.max(Math.max(rectF4.left - f58, Math.max(0.0f, f58 - rectF4.right)), Math.max(rectF4.top - f59, Math.max(0.0f, f59 - rectF4.bottom))) / an.M(f9));
                        paint.setColor(min4 > 0.0f ? gf9.k(min4, i9, -1) : i9);
                        paint.setAlpha((int) (exp * 255.0f));
                        float min5 = Math.min(1.8f, (hypot / an.M(220.0f)) + 1.0f);
                        canvas2.save();
                        fArr6 = fArr20;
                        rectF = rectF4;
                        canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr26[i11], fArr27[i11])), f58, f59);
                        float f60 = min3 * min5;
                        this.Y5.set(f58 - f60, f59 - min3, f60 + f58, f59 + min3);
                        canvas2.drawOval(this.Y5, paint);
                        canvas2.restore();
                        if (zArr3[i11]) {
                            paint.setAlpha((int) (exp * f9));
                            canvas2.drawCircle(f58, f59, min3 * 2.2f, paint);
                        }
                    }
                    i11--;
                    f51 = f11;
                    fArr16 = fArr;
                    fArr25 = fArr3;
                    fArr17 = fArr2;
                    fArr18 = fArr4;
                    fArr19 = fArr5;
                    fArr20 = fArr6;
                    rectF4 = rectF;
                    f10 = 1.6f;
                }
                if (this.F5 > 0) {
                    invalidate();
                }
            }
            canvas2.restore();
        }
        f2 = 1.0f;
        i5 = N0;
        f3 = 0.12f;
        f4 = f33;
        currentTimeMillis = Long.MAX_VALUE;
        if (this.Y2) {
        }
        if (l < f2) {
        }
        if (y <= 0.004f) {
        }
        canvas2.restore();
        i6 = (int) width;
        textPaint = this.J5;
        staticLayout = this.L5;
        if (staticLayout == null) {
        }
        this.M5 = i6;
        str = this.f;
        if (str == null) {
        }
        String upperCase2 = str.toUpperCase();
        textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
        int M22 = i6 - (an.M(20.0f) << 1);
        this.L5 = null;
        i7 = i2;
        while (i7 <= 2) {
        }
        f8 = V12;
        staticLayout = this.L5;
        staticLayout2 = staticLayout;
        if (staticLayout2 == null) {
        }
        if (!this.Y2) {
            RectF rectF42 = this.K1;
            boolean[] zArr32 = this.E5;
            float[] fArr162 = this.D5;
            float[] fArr172 = this.C5;
            float[] fArr182 = this.z5;
            float[] fArr192 = this.y5;
            float[] fArr202 = this.x5;
            float[] fArr212 = this.w5;
            float[] fArr222 = this.A5;
            float[] fArr232 = this.t5;
            float[] fArr242 = this.s5;
            float[] fArr252 = this.B5;
            Paint paint2 = this.D1;
            float[] fArr262 = this.v5;
            float[] fArr272 = this.u5;
            float f512 = this.c3 * 0.016667f;
            i11 = i10 - 1;
            while (i11 >= 0) {
            }
            if (this.F5 > 0) {
            }
        }
        canvas2.restore();
    }

    public final PorterDuffColorFilter A0(tg9 tg9Var) {
        float[] fArr = inf.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (tg9Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.o4;
        if (porterDuffColorFilter != null && this.p4 == i) {
            return porterDuffColorFilter;
        }
        this.p4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(fr2.f(fArr[30] / 100.0f, tg9Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.o4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0094, code lost:
    
        if (r0.F0 > 0.001f) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0a1a  */
    /* JADX WARN: Type inference failed for: r57v1 */
    /* JADX WARN: Type inference failed for: r57v2 */
    /* JADX WARN: Type inference failed for: r57v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(Canvas canvas, int i) {
        TextPaint textPaint;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        TextPaint textPaint2;
        float[] fArr;
        float f7;
        float f8;
        boolean z;
        float[] fArr2;
        boolean z2;
        Random random;
        float[] fArr3;
        Paint paint;
        RectF rectF2;
        RectF rectF3;
        Random random2;
        TextPaint textPaint3;
        float f9;
        float f10;
        int i2;
        float f11;
        float f12;
        RectF rectF4;
        float f13;
        float f14;
        Paint paint2;
        byte b;
        float f15;
        RectF rectF5;
        float f16;
        float f17;
        RectF rectF6;
        Paint paint3;
        float O;
        float nextFloat;
        float f18;
        int i3;
        int i4;
        int i5;
        float f19;
        float f20;
        float[] fArr4;
        boolean z3;
        float f21;
        float e;
        wg9 wg9Var = this;
        Canvas canvas2 = canvas;
        float f22 = wg9Var.H2;
        float f23 = wg9Var.O2;
        float f24 = (1.0f - f23) * f22;
        RectF rectF7 = wg9Var.N5;
        TextPaint textPaint4 = wg9Var.L0;
        RectF rectF8 = wg9Var.K1;
        if (f23 > 0.001f) {
            boolean z4 = f23 < 0.999f;
            if (z4) {
                canvas2.save();
                float f25 = wg9Var.O2;
                f3 = 0.999f;
                f4 = 2.0f;
                canvas2.scale(f25, f25, i / 2.0f, wg9Var.o());
            } else {
                f3 = 0.999f;
                f4 = 2.0f;
            }
            float o = wg9Var.o();
            textPaint4.setTextSize(an.M(11.0f));
            float measureText = textPaint4.measureText(wg9Var.N0) + textPaint4.measureText(wg9Var.M0) + an.M(11.0f) + an.M(12.0f) + an.M(1.0f) + an.M(11.0f);
            if (!wg9Var.z0) {
                f6 = wg9Var.y2;
                if (f6 > 0.0f) {
                    f5 = 8.0f;
                }
            }
            f5 = 8.0f;
            f6 = an.M(11.0f) + wg9Var.P0.c() + an.M(f4) + an.M(12.0f) + an.M(f5);
            boolean z5 = wg9Var.z0;
            if (!z5 && wg9Var.F0 <= 0.001f) {
                wg9Var.y2 = 0.0f;
            }
            float f26 = wg9Var.F0;
            if (z5) {
                f26 = Math.max(f26, wg9Var.J0 ? 1.0f : 0.0f);
            }
            float V1 = an.V1(measureText, f6, f26);
            float M = an.M(22.0f);
            float f27 = (i - V1) / f4;
            float f28 = M / f4;
            rectF8.set(f27, o - f28, V1 + f27, o + f28);
            rectF7.set(rectF8);
            if (!wg9Var.X5) {
                wg9Var.D6 = true;
                wg9Var.J(canvas2, rectF8, f28, 1.0f);
                wg9Var.D6 = false;
            }
            wg9Var.M(canvas2, 9, rectF8, false);
            RectF rectF9 = wg9Var.O5;
            rectF9.set(rectF8);
            float min = Math.min(0.0f, an.O(inf.a[1][8]));
            rectF9.inset(min, min);
            float f29 = f28 - min;
            f2 = f24;
            boolean z6 = wg9Var.v2 > 0 && !wg9Var.z0;
            boolean z7 = wg9Var.x2;
            float[] fArr5 = wg9Var.d1;
            float[] fArr6 = wg9Var.c1;
            float[] fArr7 = wg9Var.b1;
            float[] fArr8 = wg9Var.Y0;
            float[] fArr9 = wg9Var.X0;
            float[] fArr10 = wg9Var.V0;
            float[] fArr11 = wg9Var.U0;
            float[] fArr12 = wg9Var.W0;
            float[] fArr13 = wg9Var.T0;
            float[] fArr14 = wg9Var.S0;
            float[] fArr15 = wg9Var.a1;
            float[] fArr16 = wg9Var.Z0;
            float[] fArr17 = wg9Var.R0;
            float[] fArr18 = wg9Var.Q0;
            boolean[] zArr = wg9Var.f1;
            byte[] bArr = wg9Var.e1;
            float f30 = 0.8f;
            RectF rectF10 = wg9Var.w2;
            Random random3 = wg9Var.i1;
            if (z7) {
                wg9Var.x2 = false;
                float f31 = rectF9.left;
                z2 = 0;
                textPaint2 = textPaint4;
                fArr = fArr6;
                rectF10.set(f31, rectF9.top, (rectF9.width() * wg9Var.F0 * wg9Var.K0) + f31, rectF9.bottom);
                float M2 = an.M(3.0f);
                float centerX = rectF8.centerX();
                float centerY = rectF8.centerY();
                int max = Math.max(1, (int) (rectF10.width() / M2));
                int max2 = Math.max(1, (int) (rectF10.height() / M2));
                float min2 = Math.min(1.0f, 260.0f / (max * max2));
                int i6 = 0;
                while (i6 < max2) {
                    float f32 = min2;
                    int i7 = 0;
                    while (i7 < max) {
                        if (random3.nextFloat() <= f32) {
                            i4 = max2;
                            f20 = f28;
                            if (wg9Var.g1 >= 320) {
                                i3 = i7;
                                i5 = i6;
                                f19 = M;
                            } else {
                                float nextFloat2 = ((((random3.nextFloat() - 0.5f) * f30) + i7 + 0.5f) * M2) + rectF10.left;
                                float nextFloat3 = ((((random3.nextFloat() - 0.5f) * f30) + i6 + 0.5f) * M2) + rectF10.top;
                                float height = rectF8.height() / f4;
                                if (nextFloat2 < rectF8.left + height) {
                                    z3 = z6;
                                    fArr4 = fArr5;
                                    i5 = i6;
                                    f19 = M;
                                    if (Math.hypot(nextFloat2 - r8, nextFloat3 - centerY) > height) {
                                        i3 = i7;
                                        i7 = i3 + 1;
                                        max2 = i4;
                                        f28 = f20;
                                        z6 = z3;
                                        fArr5 = fArr4;
                                        M = f19;
                                        i6 = i5;
                                        f30 = 0.8f;
                                    }
                                } else {
                                    i5 = i6;
                                    f19 = M;
                                    z3 = z6;
                                    fArr4 = fArr5;
                                }
                                float f33 = nextFloat2 - centerX;
                                float f34 = nextFloat3 - centerY;
                                float max3 = Math.max(1.0f, (float) Math.hypot(f33, f34));
                                float f35 = f33 / max3;
                                float f36 = f34 / max3;
                                float nextFloat4 = (random3.nextFloat() * an.M(140.0f)) + an.M(60.0f);
                                boolean z8 = random3.nextFloat() < 0.15f;
                                int i8 = wg9Var.g1;
                                wg9Var.g1 = i8 + 1;
                                bArr[i8] = (byte) (z8 ? 4 : 3);
                                zArr[i8] = false;
                                fArr18[i8] = nextFloat2;
                                fArr17[i8] = nextFloat3;
                                fArr16[i8] = nextFloat2;
                                fArr15[i8] = nextFloat3;
                                i3 = i7;
                                fArr14[i8] = ((random3.nextFloat() - 0.5f) * an.M(60.0f)) + (f35 * nextFloat4);
                                fArr13[i8] = ((random3.nextFloat() - 0.5f) * an.M(60.0f)) + ((f36 * nextFloat4) - ((random3.nextFloat() * an.M(80.0f)) + an.M(40.0f)));
                                if (z8) {
                                    e = wr1.e(f30, random3.nextFloat(), an.O(1.4f));
                                    f21 = 1.0f;
                                } else {
                                    f21 = 1.0f;
                                    e = wr1.e(1.2f, random3.nextFloat(), an.O(1.0f));
                                }
                                fArr12[i8] = e;
                                fArr11[i8] = g09.f(random3, 0.3f, 0.35f);
                                fArr10[i8] = 0.0f;
                                fArr9[i8] = f21;
                                fArr8[i8] = 0.0f;
                                fArr7[i8] = 0.0f;
                                fArr[i8] = 0.0f;
                                fArr4[i8] = 0.0f;
                                i7 = i3 + 1;
                                max2 = i4;
                                f28 = f20;
                                z6 = z3;
                                fArr5 = fArr4;
                                M = f19;
                                i6 = i5;
                                f30 = 0.8f;
                            }
                        } else {
                            i3 = i7;
                            i4 = max2;
                            i5 = i6;
                            f19 = M;
                            f20 = f28;
                        }
                        z3 = z6;
                        fArr4 = fArr5;
                        i7 = i3 + 1;
                        max2 = i4;
                        f28 = f20;
                        z6 = z3;
                        fArr5 = fArr4;
                        M = f19;
                        i6 = i5;
                        f30 = 0.8f;
                    }
                    i6++;
                    min2 = f32;
                    M = M;
                    f30 = 0.8f;
                }
                f7 = M;
                f8 = f28;
                z = z6;
                fArr2 = fArr5;
                wg9Var.invalidate();
            } else {
                textPaint2 = textPaint4;
                fArr = fArr6;
                f7 = M;
                f8 = f28;
                z = z6;
                fArr2 = fArr5;
                z2 = 0;
            }
            float f37 = z ? 0.0f : wg9Var.F0 * wg9Var.K0;
            float width = (rectF9.width() * f37) + rectF9.left;
            float l = z ? Utilities.l((AnimationUtils.currentAnimationTimeMillis() - wg9Var.v2) / 80.0f) : 1.0f;
            Paint paint4 = wg9Var.D1;
            if (!z || l >= 1.0f) {
                random = random3;
            } else {
                random = random3;
                float l2 = 1.0f - Utilities.l((AnimationUtils.currentAnimationTimeMillis() - wg9Var.v2) / 60.0f);
                canvas2.save();
                wg9Var.I1.rewind();
                wg9Var.I1.addRoundRect(rectF9, f29, f29, Path.Direction.CW);
                canvas2.clipPath(wg9Var.I1);
                canvas2.clipRect(rectF10);
                if (l2 > 0.0f) {
                    paint4.setColor(-134217729);
                    paint4.setAlpha((int) (l2 * 247.0f));
                    canvas2.drawRect(rectF10, paint4);
                }
                wg9Var.G(canvas2, rectF8, a(1.0f - l, wg9Var.n != null ? wg9Var.N0() : -16777216));
                canvas2.restore();
                wg9Var.invalidate();
            }
            boolean z9 = wg9Var.z0;
            boolean z10 = (z9 && wg9Var.J0 && wg9Var.A0 && f37 < f3) ? true : z2;
            float elapsedRealtime = (SystemClock.elapsedRealtime() % 100000) / 1000.0f;
            float f38 = 6.0f;
            wg9Var.R5 = an.O((!z9 || wg9Var.J0) ? z2 : true ? 5.0f : 2.2f) * Utilities.l((rectF9.right - width) / an.M(6.0f)) * Utilities.l((width - rectF9.left) / an.M(6.0f));
            float M3 = rectF8.top - an.M(4.0f);
            float M4 = rectF8.bottom + an.M(4.0f);
            float f39 = M4 - M3;
            float f40 = f37;
            int i9 = z2;
            while (true) {
                float f41 = elapsedRealtime;
                fArr3 = wg9Var.Q5;
                if (i9 >= 7) {
                    break;
                }
                float f42 = i9;
                fArr3[i9] = (((float) ((Math.sin((f42 * 2.9f) + (8.3f * f41)) * 0.4000000059604645d) + (Math.sin((1.7f * f42) + (5.1f * f41)) * 0.6000000238418579d))) * wg9Var.R5) + width;
                i9++;
                elapsedRealtime = f41;
            }
            Path path = wg9Var.P5;
            path.rewind();
            path.moveTo(rectF8.left - an.M(f5), M3);
            path.lineTo(fArr3[z2], M3);
            int i10 = 1;
            while (i10 < 7) {
                int i11 = i10 - 1;
                float f43 = l;
                boolean z11 = z10;
                float f44 = f38;
                float c = cz6.c(f39, i11, f44, M3);
                float c2 = cz6.c(f39, i10, f44, M3);
                float f45 = fArr3[i11];
                path.quadTo(f45, c, (f45 + fArr3[i10]) / f4, (c2 + c) / f4);
                i10++;
                l = f43;
                z10 = z11;
                f38 = 6.0f;
            }
            float f46 = l;
            boolean z12 = z10;
            path.lineTo(fArr3[6], M4);
            path.lineTo(rectF8.left - an.M(f5), M4);
            path.close();
            if (wg9Var.R5 > 0.01f) {
                wg9Var.invalidate();
            }
            int i12 = (f40 > 0.001f ? 1 : (f40 == 0.001f ? 0 : -1));
            if (i12 > 0) {
                canvas2.save();
                wg9Var.I1.rewind();
                wg9Var.I1.addRoundRect(rectF9, f29, f29, Path.Direction.CW);
                canvas2.clipPath(wg9Var.I1);
                canvas2.clipPath(wg9Var.P5);
                paint4.setColor(-134217729);
                if (z12) {
                    wg9Var.W5.rewind();
                    float M5 = rectF9.top - an.M(f4);
                    float M6 = rectF9.bottom + an.M(f4);
                    float O2 = an.O(0.75f);
                    wg9Var.W5.moveTo(rectF9.left - an.M(4.0f), M5);
                    while (true) {
                        float min3 = Math.min(M5, M6);
                        wg9Var.W5.lineTo(s1(min3, width, rectF9.top) + width, min3);
                        if (min3 >= M6) {
                            break;
                        } else {
                            M5 += O2;
                        }
                    }
                    wg9Var.W5.lineTo(rectF9.left - an.M(4.0f), M6);
                    wg9Var.W5.close();
                    canvas2.drawPath(wg9Var.W5, paint4);
                    rectF6 = rectF8;
                } else {
                    rectF6 = rectF8;
                    canvas2.drawRect(rectF9.left, rectF9.top, wg9Var.R5 + width, rectF9.bottom, paint4);
                }
                if (z12 || (wg9Var.z0 && !wg9Var.J0)) {
                    float M7 = an.M(23.0f);
                    Matrix matrix = wg9Var.T5;
                    matrix.setScale(M7, 1.0f);
                    matrix.postTranslate(width - an.M(22.0f), 0.0f);
                    LinearGradient linearGradient = wg9Var.U5;
                    linearGradient.setLocalMatrix(matrix);
                    paint4.setShader(linearGradient);
                    canvas.drawRect(width - an.M(22.0f), rectF9.top, width + an.M(1.0f), rectF9.bottom, paint4);
                    paint3 = paint4;
                    paint3.setShader(null);
                } else {
                    paint3 = paint4;
                }
                canvas.restore();
                float f47 = wg9Var.c3 * 0.016667f;
                float currentTimeMillis = z12 ? 1.2f : ((wg9Var.t2 + 250) - System.currentTimeMillis()) / 1000.0f;
                if (z12) {
                    int floor = (int) Math.floor(random.nextFloat() + (110.0f * f47));
                    int i13 = z2;
                    while (i13 < floor) {
                        Random random4 = random;
                        float f48 = f7;
                        float f49 = g09.f(random4, f48, rectF6.top);
                        q((random4.nextFloat() * an.M(3.0f)) + s1(f49, width, rectF9.top) + width, f49, (random4.nextFloat() * an.M(20.0f)) + an.M(10.0f), -((random4.nextFloat() * an.M(10.0f)) + an.M(4.0f)), 0.0f, wr1.e(0.7f, random4.nextFloat(), an.O(0.8f)), g09.f(random4, 0.25f, 0.25f), g09.f(random4, 0.1f, 0.9f), false, false);
                        i13++;
                        rectF9 = rectF9;
                        f7 = f48;
                        rectF6 = rectF6;
                        random = random4;
                        i12 = i12;
                        floor = floor;
                        f4 = f4;
                        paint3 = paint3;
                    }
                    paint = paint3;
                    rectF2 = rectF6;
                    RectF rectF11 = rectF9;
                    f = f4;
                    rectF3 = rectF7;
                    random2 = random;
                    textPaint3 = textPaint2;
                    f9 = 20.0f;
                    f10 = 0.12f;
                    i2 = i12;
                    float f50 = f7;
                    int i14 = z2;
                    for (int floor2 = (int) Math.floor(random2.nextFloat() + (f47 * 70.0f)); i14 < floor2; floor2 = floor2) {
                        boolean z13 = random2.nextFloat() < 0.12f ? true : z2;
                        float f51 = g09.f(random2, f50, rectF2.top);
                        float nextFloat5 = (random2.nextFloat() * an.M(10.0f)) + s1(f51, width, rectF11.top) + width + an.M(f);
                        float M8 = an.M(40.0f) + (random2.nextFloat() * an.M(70.0f));
                        float f52 = -((random2.nextFloat() * an.M(30.0f)) + an.M(10.0f));
                        float f53 = -((random2.nextFloat() * an.M(34.0f)) + an.M(26.0f));
                        if (z13) {
                            O = an.O(1.4f);
                            nextFloat = random2.nextFloat();
                            f18 = 0.8f;
                        } else {
                            O = an.O(0.9f);
                            nextFloat = random2.nextFloat();
                            f18 = 1.1f;
                        }
                        q(nextFloat5, f51, M8, f52, f53, wr1.e(f18, nextFloat, O), g09.f(random2, 0.7f, 0.6f), 1.0f, z13, true);
                        i14++;
                    }
                    wg9Var = this;
                } else {
                    paint = paint3;
                    rectF2 = rectF6;
                    f = f4;
                    rectF3 = rectF7;
                    random2 = random;
                    textPaint3 = textPaint2;
                    f9 = 20.0f;
                    f10 = 0.12f;
                    i2 = i12;
                    float f54 = f7;
                    int floor3 = (int) Math.floor(random2.nextFloat() + (((!wg9Var.z0 || wg9Var.J0) ? 0.0f : 260.0f) * f47));
                    for (int i15 = z2; i15 < floor3; i15++) {
                        wg9Var.p(width, g09.f(random2, f54, rectF2.top), currentTimeMillis);
                    }
                }
            } else {
                paint = paint4;
                rectF2 = rectF8;
                f = f4;
                rectF3 = rectF7;
                random2 = random;
                textPaint3 = textPaint2;
                f9 = 20.0f;
                f10 = 0.12f;
                i2 = i12;
            }
            int N0 = wg9Var.n != null ? wg9Var.N0() : -16777216;
            canvas.save();
            wg9Var.I1.rewind();
            float f55 = f8;
            wg9Var.I1.addRoundRect(rectF2, f55, f55, Path.Direction.CW);
            canvas.clipPath(wg9Var.I1);
            if (i2 > 0) {
                k00.f(canvas, z12 ? wg9Var.W5 : wg9Var.P5);
            }
            if (wg9Var.z0 && wg9Var.J0) {
                wg9Var.G(canvas, rectF2, -218103809);
                canvas2 = canvas;
                textPaint = textPaint3;
            } else {
                int a = a(z ? f46 : 1.0f - Utilities.l(wg9Var.F0 * 1.25f), -218103809);
                float centerY2 = rectF2.centerY();
                float M10 = an.M(12.0f);
                float M11 = rectF2.left + an.M(11.0f);
                textPaint = textPaint3;
                textPaint.setColor(a);
                canvas.drawText(wg9Var.M0, M11, an.M(4.0f) + centerY2, textPaint);
                float measureText2 = M11 + textPaint.measureText(wg9Var.M0);
                wg9Var.O(measureText2, centerY2, M10, a, canvas, false);
                canvas2 = canvas;
                textPaint.setColor(a);
                canvas2.drawText(wg9Var.N0, M10 + measureText2 + an.M(1.0f), centerY2 + an.M(4.0f), textPaint);
            }
            canvas2.restore();
            if (i2 > 0) {
                canvas2.save();
                canvas2.clipPath(z12 ? wg9Var.W5 : wg9Var.P5);
                wg9Var.G(canvas2, rectF2, N0);
                canvas2.restore();
            }
            float f56 = 0.4f;
            if (wg9Var.h1) {
                wg9Var.h1 = z2;
                for (int i16 = 0; i16 < 24; i16++) {
                    wg9Var.p((rectF2.width() * random2.nextFloat() * 0.4f) + rectF2.left, (rectF2.height() * random2.nextFloat()) + rectF2.top, 0.5f);
                }
            }
            float f57 = 0.5f;
            float f58 = wg9Var.c3 * 0.016667f;
            RectF rectF12 = rectF3;
            float M12 = rectF12.top - an.M(40.0f);
            float M13 = rectF12.top - an.M(48.0f);
            int i17 = wg9Var.g1 - 1;
            while (i17 >= 0) {
                float f59 = fArr10[i17] + f58;
                fArr10[i17] = f59;
                if (f59 >= fArr11[i17]) {
                    int i18 = wg9Var.g1 - 1;
                    wg9Var.g1 = i18;
                    fArr18[i17] = fArr18[i18];
                    fArr17[i17] = fArr17[i18];
                    fArr14[i17] = fArr14[i18];
                    fArr13[i17] = fArr13[i18];
                    fArr11[i17] = fArr11[i18];
                    fArr10[i17] = fArr10[i18];
                    fArr12[i17] = fArr12[i18];
                    fArr9[i17] = fArr9[i18];
                    fArr8[i17] = fArr8[i18];
                    bArr[i17] = bArr[i18];
                    zArr[i17] = zArr[i18];
                    fArr16[i17] = fArr16[i18];
                    fArr15[i17] = fArr15[i18];
                    fArr7[i17] = fArr7[i18];
                    fArr[i17] = fArr[i18];
                    fArr2[i17] = fArr2[i18];
                    f15 = f58;
                    f11 = f56;
                    f12 = f57;
                    rectF5 = rectF12;
                    f16 = M12;
                    rectF4 = rectF2;
                    paint2 = paint;
                } else {
                    if (bArr[i17] >= 3) {
                        float f60 = 1.0f - (2.4f * f58);
                        fArr14[i17] = fArr14[i17] * f60;
                        float f61 = fArr13[i17] * f60;
                        fArr13[i17] = f61;
                        if (fArr10[i17] > f10) {
                            fArr13[i17] = (an.M(120.0f) * f58) + f61;
                        }
                        if (fArr17[i17] < rectF12.top - an.M(70.0f)) {
                            fArr13[i17] = fArr13[i17] * 0.85f;
                        }
                    } else {
                        if (zArr[i17]) {
                            fArr13[i17] = (fArr7[i17] * f58) + fArr13[i17];
                            fArr14[i17] = uwb.B(f58, 1.6f, 1.0f, fArr14[i17]);
                            float B = uwb.B(f58, 0.8f, 1.0f, fArr13[i17]);
                            fArr13[i17] = B;
                            if (fArr17[i17] < M13) {
                                f12 = f57;
                                f11 = f56;
                                rectF4 = rectF2;
                                fArr13[i17] = B * ((float) Math.pow(0.8999999761581421d, wg9Var.c3));
                            }
                        } else {
                            f11 = f56;
                            f12 = f57;
                            rectF4 = rectF2;
                            fArr13[i17] = fArr13[i17] - (an.M(f9) * f58);
                            float f62 = 1.0f - (f58 * 3.0f);
                            fArr14[i17] = fArr14[i17] * f62;
                            float f63 = fArr13[i17] * f62;
                            fArr13[i17] = f63;
                            if (fArr17[i17] < M12) {
                                fArr13[i17] = f63 * 0.85f;
                            }
                        }
                        fArr18[i17] = (fArr14[i17] * f58) + fArr18[i17];
                        fArr17[i17] = (fArr13[i17] * f58) + fArr17[i17];
                        float f64 = fArr10[i17] / fArr11[i17];
                        float pow = f64 >= f10 ? f64 / f10 : (float) Math.pow(jl4.y(f64, f10, 0.88f, 1.0f), zArr[i17] ? 0.550000011920929d : 0.699999988079071d);
                        f13 = fArr17[i17];
                        if (f13 >= M12) {
                            f14 = 1.0f;
                            pow *= Math.max(0.0f, 1.0f - ((M12 - f13) / an.M(24.0f)));
                        } else {
                            f14 = 1.0f;
                        }
                        float f65 = ((f14 - (f64 * f12)) * fArr12[i17]) / f;
                        paint2 = paint;
                        paint2.setColor(-1);
                        paint2.setAlpha((int) (pow * 255.0f));
                        b = bArr[i17];
                        RectF rectF13 = wg9Var.Y5;
                        if (b < 3) {
                            f15 = f58;
                            float f66 = f;
                            float A = cz6.A((float) Math.hypot(fArr14[i17], fArr13[i17]), an.M(200.0f), 1.0f, f66);
                            float f67 = ((1.0f - (f64 * f11)) * fArr12[i17]) / f66;
                            if (fArr17[i17] < rectF12.top - an.M(70.0f)) {
                                pow *= Math.max(0.0f, 1.0f - (((rectF12.top - an.M(70.0f)) - fArr17[i17]) / an.M(16.0f)));
                            }
                            paint2.setAlpha((int) (pow * 255.0f));
                            canvas2.save();
                            f = f66;
                            canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), fArr18[i17], fArr17[i17]);
                            float f68 = fArr18[i17];
                            float f69 = f67 * A;
                            float f70 = fArr17[i17];
                            rectF13.set(f68 - f69, f70 - f67, f68 + f69, f70 + f67);
                            paint2 = paint2;
                            canvas2.drawOval(rectF13, paint2);
                            canvas2.restore();
                            if (bArr[i17] == 4) {
                                paint2.setAlpha((int) (pow * 36.0f));
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], f67 * 2.2f, paint2);
                            }
                            rectF5 = rectF12;
                            f16 = M12;
                        } else {
                            f15 = f58;
                            if (zArr[i17]) {
                                float f71 = fArr18[i17] - fArr16[i17];
                                float f72 = fArr17[i17] - fArr15[i17];
                                float sqrt = (float) Math.sqrt((f72 * f72) + (f71 * f71));
                                float f73 = fArr10[i17] / fArr11[i17];
                                float exp = fArr9[i17] * ((float) Math.exp((-sqrt) / an.M(44.0f))) * (f73 < 0.08f ? f73 / 0.08f : (float) Math.pow(jl4.y(f73, 0.08f, 0.92f, 1.0f), 0.550000011920929d));
                                float f74 = fArr17[i17];
                                if (f74 < M13) {
                                    f17 = 1.0f;
                                    exp *= Math.max(0.0f, 1.0f - ((M13 - f74) / an.M(16.0f)));
                                } else {
                                    f17 = 1.0f;
                                }
                                float min4 = (f17 - (Math.min(f17, sqrt / an.M(70.0f)) * f11)) * (fArr12[i17] / f);
                                float f75 = exp;
                                rectF5 = rectF12;
                                float hypot = (float) Math.hypot(fArr14[i17], fArr13[i17]);
                                float f76 = fArr18[i17];
                                float f77 = fArr17[i17];
                                if (fArr[i17] <= 0.0f || hypot <= 1.0f) {
                                    f16 = M12;
                                } else {
                                    f16 = M12;
                                    float sin = ((float) Math.sin((fArr10[i17] * fArr[i17]) + fArr2[i17])) * an.M(3.0f);
                                    f76 = w50.B(-fArr13[i17], hypot, sin, f76);
                                    f77 = w50.B(fArr14[i17], hypot, sin, f77);
                                }
                                paint2.setAlpha((int) (f75 * 255.0f));
                                float min5 = Math.min(1.8f, (hypot / an.M(220.0f)) + 1.0f);
                                canvas2.save();
                                canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), f76, f77);
                                float f78 = min4 * min5;
                                rectF13.set(f76 - f78, f77 - min4, f78 + f76, f77 + min4);
                                canvas2.drawOval(rectF13, paint2);
                                canvas2.restore();
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (f75 * 36.0f));
                                    canvas2.drawCircle(f76, f77, min4 * 2.2f, paint2);
                                }
                            } else {
                                rectF5 = rectF12;
                                f16 = M12;
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], b == 1 ? f65 * f : f65, paint2);
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (pow * 36.0f));
                                    canvas2.drawCircle(fArr18[i17], fArr17[i17], f65 * 4.4f, paint2);
                                }
                            }
                        }
                    }
                    f11 = f56;
                    f12 = f57;
                    rectF4 = rectF2;
                    fArr18[i17] = (fArr14[i17] * f58) + fArr18[i17];
                    fArr17[i17] = (fArr13[i17] * f58) + fArr17[i17];
                    float f642 = fArr10[i17] / fArr11[i17];
                    if (f642 >= f10) {
                    }
                    f13 = fArr17[i17];
                    if (f13 >= M12) {
                    }
                    float f652 = ((f14 - (f642 * f12)) * fArr12[i17]) / f;
                    paint2 = paint;
                    paint2.setColor(-1);
                    paint2.setAlpha((int) (pow * 255.0f));
                    b = bArr[i17];
                    RectF rectF132 = wg9Var.Y5;
                    if (b < 3) {
                    }
                }
                i17--;
                paint = paint2;
                rectF2 = rectF4;
                f56 = f11;
                M12 = f16;
                f58 = f15;
                f57 = f12;
                rectF12 = rectF5;
                f10 = 0.12f;
            }
            rectF = rectF2;
            if (z4) {
                canvas2.restore();
            }
        } else {
            textPaint = textPaint4;
            rectF = rectF8;
            f = 2.0f;
            f2 = f24;
            rectF7.setEmpty();
        }
        if (f2 > 0.001f) {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j = wg9Var.L2;
            long max4 = j > 0 ? Math.max(0L, (j - (currentTimeMillis2 / 1000)) - 1) : -1L;
            if (max4 != wg9Var.S2) {
                wg9Var.S2 = max4;
                wg9Var.T2 = max4 >= 0 ? oo6.a0(null, null, 2131746055, String.format(Locale.US, "%d:%02d", Long.valueOf(max4 / 60), Long.valueOf(max4 % 60))) : oo6.M0(2131746062, null);
            }
            String str = wg9Var.T2;
            textPaint.setTextSize(an.M(11.0f));
            float measureText3 = textPaint.measureText(str) + an.M(11.0f) + an.M(11.0f);
            float M14 = an.M(22.0f);
            float o2 = wg9Var.o();
            float f79 = i;
            float f80 = M14 / f;
            RectF rectF14 = rectF;
            rectF14.set((f79 - measureText3) / f, o2 - f80, (f79 + measureText3) / f, o2 + f80);
            wg9Var.D6 = true;
            float f81 = f2;
            wg9Var.J(canvas2, rectF14, f80, f81);
            wg9Var.D6 = false;
            textPaint.setColor(a(f81, -218103809));
            canvas2.drawText(str, rectF14.left + an.M(11.0f), o2 + an.M(4.0f), textPaint);
            if (wg9Var.L2 > 0) {
                wg9Var.postInvalidateDelayed(1005 - (currentTimeMillis2 % 1000));
            }
        }
    }

    public final void B0() {
        zk8 zk8Var;
        mg9 mg9Var;
        if (this.j2 || (zk8Var = this.c) == null || (mg9Var = ((ig9) zk8Var.b).e) == null) {
            return;
        }
        mg9Var.j();
    }

    public final void C(Canvas canvas, Path path, RectF rectF, float f, float f2) {
        int i;
        RectF rectF2;
        float f3;
        float[][] fArr;
        float f4;
        float f5;
        float f6;
        Path path2;
        float f7;
        float f8;
        float f9;
        int i2;
        wg9 wg9Var = this;
        Path path3 = path;
        int i3 = 1;
        if (path3 == null) {
            if (uf9.a(f, f2, wg9Var.D6 ? 1 : wg9Var.E6 ? 2 : 0, canvas, rectF)) {
                return;
            }
        }
        int i4 = wg9Var.F6;
        SweepGradient[] sweepGradientArr = wg9Var.G6;
        int i5 = 4;
        float[][] fArr2 = inf.a;
        if (i4 != 1) {
            wg9Var.F6 = 1;
            int i6 = 0;
            while (i6 < i5) {
                float[] fArr3 = fArr2[i6];
                int i7 = i5;
                int[] iArr = new int[73];
                int i8 = i3;
                float[] fArr4 = new float[73];
                int i9 = 0;
                for (int i10 = 73; i9 < i10; i10 = 73) {
                    int i11 = i6;
                    double radians = Math.toRadians(i9 * 5);
                    float pow = (float) Math.pow(Math.abs(Math.cos(radians)), fArr3[6]);
                    float f10 = (((float) Math.sin(radians)) < 0.0f ? fArr3[11] : fArr3[12]) / 100.0f;
                    iArr[i9] = g(Math.min(1.0f, (((fArr3[5] / 100.0f) - f10) * pow) + f10), 0);
                    fArr4[i9] = i9 / 72.0f;
                    i9++;
                    i6 = i11;
                }
                int i12 = i6;
                sweepGradientArr[i12] = new SweepGradient(0.0f, 0.0f, iArr, fArr4);
                i6 = i12 + 1;
                i5 = i7;
                i3 = i8;
            }
        }
        int i13 = i3;
        int i14 = i5;
        int i15 = wg9Var.D6 ? i13 : wg9Var.E6 ? 2 : 0;
        float[] fArr5 = fArr2[i15];
        float f11 = wg9Var.H6;
        float[] fArr6 = inf.b;
        float f12 = f11 * fArr6[0];
        float f13 = (wg9Var.I6 * fArr6[i13]) / 100.0f;
        float O = an.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = wg9Var.g7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i = i15;
                Matrix matrix = wg9Var.a7;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, wg9Var.b7);
                path3 = wg9Var.b7;
            } else {
                i = i15;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i = i15;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = wg9Var.h7;
        matrix2.setRotate(f12);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = an.O(fArr5[i14]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = wg9Var.E1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = wg9Var.Z5;
                rectF3.set(rectF2);
                float f14 = (-O2) / 2.0f;
                rectF3.inset(f14, f14);
                float f15 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f15, f15, paint);
            } else {
                canvas.save();
                k00.f(canvas, path3);
                paint.setStrokeWidth(O2 * 2.0f);
                canvas.drawPath(path3, paint);
                canvas.restore();
            }
            paint.setShader(null);
            paint.setAlpha(q28.d4);
        }
        double radians2 = Math.toRadians(f12);
        float f16 = (float) (-Math.sin(radians2));
        float cos = (float) Math.cos(radians2);
        float O3 = an.O(fArr5[0]);
        float O4 = an.O(fArr5[2]);
        float f17 = wg9Var.E6 ? 0.0f : wg9Var.f6 * ((fArr6[21] * 1.25f) / 100.0f);
        if (f17 <= 0.0f || !wg9Var.D3) {
            fArr = fArr2;
            f4 = 0.0f;
        } else {
            fArr = fArr2;
            f4 = wg9Var.c1(rectF2.centerX(), rectF2.top, wg9Var.getWidth(), wg9Var.getHeight());
        }
        float c1 = (f17 <= 0.0f || !wg9Var.D3) ? 0.0f : wg9Var.c1(rectF2.centerX(), rectF2.bottom, wg9Var.getWidth(), wg9Var.getHeight());
        float min = Math.min(1.0f, ((f4 * f17) + 1.0f) * (f13 + 1.0f) * (fArr5[i13] / 100.0f));
        float min2 = Math.min(1.0f, ((f17 * c1) + 1.0f) * (1.0f - f13) * (fArr5[3] / 100.0f));
        int i16 = Build.VERSION.SDK_INT >= 29 ? i13 : 0;
        int i17 = 2;
        int i18 = 0;
        while (i18 < i17) {
            if (i18 == 0) {
                f6 = min;
                f5 = O3;
            } else {
                f5 = -O4;
                f6 = min2;
            }
            if (f6 <= 0.004f || Math.abs(f5) < 0.1f) {
                path2 = path3;
                f7 = f3;
                f8 = min;
                f9 = min2;
                i2 = i13;
            } else {
                canvas.save();
                if (path3 == null) {
                    f8 = min;
                    float min3 = Math.min(f3, Math.min(rectF2.width(), rectF2.height()) / 2.0f);
                    wg9Var.d7.rewind();
                    Path path4 = wg9Var.d7;
                    f7 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = wg9Var.c7;
                    rectF4.set(rectF2);
                    f9 = min2;
                    rectF4.offset(f16 * f5, f5 * cos);
                    wg9Var.e7.rewind();
                    wg9Var.e7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f7 = f3;
                    f8 = min;
                    f9 = min2;
                    wg9Var.d7.set(path3);
                    wg9Var.e7.set(path3);
                    wg9Var.e7.offset(f16 * f5, f5 * cos);
                }
                k00.f(canvas, wg9Var.e7);
                Path path5 = wg9Var.d7;
                Paint paint2 = wg9Var.D1;
                if (i16 == 0) {
                    float f18 = fArr[i][10];
                    int i19 = wg9Var.f7;
                    path2 = path3;
                    paint2.setColor(Color.rgb(Math.max(0, Math.min(q28.d4, Math.round(((Color.red(i19) - q28.d4) * f18) + 255.0f))), Math.max(0, Math.min(q28.d4, Math.round(((Color.green(i19) - q28.d4) * f18) + 255.0f))), Math.max(0, Math.min(q28.d4, Math.round(((Color.blue(i19) - q28.d4) * f18) + 255.0f)))));
                    paint2.setAlpha((int) (f6 * 255.0f * f2));
                    i2 = i13;
                } else {
                    path2 = path3;
                    int round = Math.round(Math.max(0.0f, Math.min(1.0f, f6)) * 255.0f);
                    paint2.setColor((round << 16) | (-16777216) | (round << 8) | round);
                    paint2.setAlpha((int) (f2 * 255.0f));
                    i2 = i13;
                    k00.w(i2, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i16 != 0) {
                    k00.w(0, paint2);
                }
                canvas.restore();
            }
            i18++;
            i13 = i2;
            min = f8;
            f3 = f7;
            min2 = f9;
            path3 = path2;
            i17 = 2;
            wg9Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r8 != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(Canvas canvas, tg9 tg9Var, int i, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Drawable drawable = tg9Var.b[i];
        if (drawable == null || f4 <= 0.01f) {
            return;
        }
        boolean z = drawable instanceof pn;
        Bitmap V = z ? V((pn) drawable) : null;
        boolean z2 = false;
        if (!z ? !(drawable instanceof k24) || ((k24) drawable).a() : V != null) {
            z2 = true;
        }
        long[] jArr = tg9Var.y;
        if (!this.Y2) {
            if (jArr != null && i < jArr.length) {
                if (jArr[i] != 1) {
                    if (this.W4) {
                        if (z2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (jArr[i] == 0) {
                                jArr[i] = elapsedRealtime;
                            }
                            f6 = Utilities.l(((elapsedRealtime - jArr[i]) - b(f5)) / 380.0f);
                        }
                    } else if (this.a3 && z2) {
                        jArr[i] = 1;
                    }
                }
                if (f6 > 0.0f) {
                    float A = uwb.A((float) Math.sin((this.R3 * 1.3f) + f3), 0.03f, 1.0f, (this.s0 + 1.0f) * (f6 < 1.0f ? h(f6) : 1.0f) * f4 * this.p0);
                    int round = Math.round(f / 2.0f);
                    if (V == null) {
                        canvas.save();
                        canvas.translate(this.O3, this.P3);
                        canvas.rotate(f2 + this.r0);
                        canvas.scale(A, A);
                        int i2 = -round;
                        drawable.setBounds(i2, i2, round, round);
                        drawable.setAlpha((int) (this.q0 * 255.0f));
                        if (sf9.d(drawable)) {
                            sf9.b(canvas, drawable);
                        } else {
                            drawable.draw(canvas);
                        }
                        drawable.setAlpha(q28.d4);
                        canvas.restore();
                        return;
                    }
                    float f7 = round * A;
                    canvas.save();
                    canvas.translate(this.O3, this.P3);
                    canvas.rotate(f2 + this.r0);
                    float f8 = -f7;
                    RectF rectF = this.T4;
                    rectF.set(f8, f8, f7, f7);
                    boolean d = sf9.d(drawable);
                    float f9 = this.q0 * 255.0f;
                    if (d) {
                        Paint paint = this.S4;
                        paint.setAlpha((int) f9);
                        canvas.drawBitmap(V, (Rect) null, rectF, paint);
                    } else {
                        Paint paint2 = this.R4;
                        paint2.setAlpha((int) f9);
                        canvas.drawBitmap(V, (Rect) null, rectF, paint2);
                    }
                    canvas.restore();
                    return;
                }
                return;
            }
            f6 = 0.0f;
            if (f6 > 0.0f) {
            }
        }
        f6 = 1.0f;
        if (f6 > 0.0f) {
        }
    }

    public final void E(Canvas canvas, int i, int i2, tg9 tg9Var, tg9 tg9Var2, float f, boolean z, boolean z2) {
        float f2;
        int i3;
        float f3;
        boolean z3;
        float f4;
        float f5;
        int i4;
        int i5;
        wg9 wg9Var = this;
        tg9 tg9Var3 = tg9Var;
        tg9 tg9Var4 = tg9Var2;
        wg9Var.X(tg9Var3);
        wg9Var.X(tg9Var4);
        float M = an.M(86.0f);
        float M2 = an.M(70.0f);
        float M3 = an.M(90.0f) * 1.3f;
        float f6 = wg9Var.O + wg9Var.R;
        float f7 = wg9Var.P + wg9Var.S;
        float f8 = -M3;
        boolean z4 = true;
        int floor = ((int) Math.floor((f8 - f7) / M2)) - 1;
        int ceil = ((int) Math.ceil(((i2 + M3) - f7) / M2)) + 1;
        int i6 = floor;
        while (i6 <= ceil) {
            int i7 = i6 & 1;
            float f9 = i7 == 0 ? 0.0f : M / 2.0f;
            boolean z5 = z4;
            int floor2 = ((int) Math.floor(((f8 - f6) - f9) / M)) - 1;
            int i8 = i;
            float f10 = M3;
            int ceil2 = ((int) Math.ceil((((i8 + M3) - f6) - f9) / M)) + 1;
            while (floor2 <= ceil2) {
                float f11 = M2;
                int i9 = ceil2;
                double u0 = u0(i6, floor2);
                if (c0(53.1d * u0) < 0.2f) {
                    f2 = f6;
                    i5 = floor2;
                    i3 = ceil;
                    i4 = i6;
                    f4 = f9;
                    f3 = M;
                    z3 = z5;
                    f5 = f8;
                } else {
                    wg9Var.G0(u0, 3.0f, 10.0f);
                    float f12 = f8;
                    float f13 = (float) (2.0d * u0 * 3.141592653589793d);
                    f2 = f6;
                    float i10 = wg9Var.P4 + rw2.i(floor2, M, f9, f6);
                    float sin = (((float) Math.sin((wg9Var.R3 * 0.45f) + f13)) * an.M(3.0f)) + (i6 * f11) + f7 + wg9Var.Q4;
                    boolean z6 = i7 == 0 ? z5 : false;
                    i3 = ceil;
                    float f14 = (float) u0;
                    float A = uwb.A(f14, 0.16f, 0.92f, an.M(38.0f) * (z6 ? 1.3f : 0.9f));
                    f3 = M;
                    z3 = z5;
                    f4 = f9;
                    f5 = f12;
                    int i11 = floor2;
                    i4 = i6;
                    i5 = i11;
                    if (J0(i10, sin, A, i8, i2, 0, i6, i11, (Math.max(0.0f, (A / an.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z6) {
                            A *= 0.9f;
                        }
                        float f15 = A;
                        float sin2 = (((float) Math.sin((this.R3 * 0.3f) + f13)) * 4.0f) + ((f14 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i12 = (i5 - ((i4 - i7) / 2)) - i4;
                        int length = tg9Var4.b.length;
                        int i13 = ((i12 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (tg9Var3 == null) {
                            D(canvas, tg9Var4, i13, f15, sin2, f13 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            tg9 tg9Var5 = tg9Var4;
                            Drawable[] drawableArr = tg9Var3.b;
                            int length2 = drawableArr.length;
                            int i14 = ((i12 % length2) + length2) % length2;
                            if (drawableArr[i14] == tg9Var5.b[i13]) {
                                D(canvas, tg9Var5, i13, f15, sin2, f13 * 2.0f, 1.0f, c02);
                            } else {
                                float f16 = f13 * 2.0f;
                                float f17 = f - c0;
                                D(canvas, tg9Var3, i14, f15, sin2, f16, e1(z3, false, f17), c02);
                                D(canvas, tg9Var2, i13, f15, sin2, f16, e1(false, false, f17), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                wg9Var = this;
                i8 = i;
                tg9Var3 = tg9Var;
                tg9Var4 = tg9Var2;
                i6 = i4;
                f8 = f5;
                ceil2 = i9;
                f9 = f4;
                f6 = f2;
                ceil = i3;
                M = f3;
                z5 = z3;
                M2 = f11;
            }
            i6++;
            wg9Var = this;
            tg9Var3 = tg9Var;
            tg9Var4 = tg9Var2;
            z4 = z5;
            M2 = M2;
            M3 = f10;
        }
    }

    public final void E0(tg9 tg9Var, Bitmap bitmap) {
        tg9Var.e = bitmap;
        if (bitmap != null) {
            if (inf.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(tg9Var);
        }
        tg9Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.l2 = bitmap;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x070e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(Canvas canvas, int i, int i2, tg9 tg9Var, boolean z, boolean z2, float f) {
        long[] jArr;
        float[] fArr;
        float f2;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float f3;
        float f4;
        float f5;
        float f6;
        float l;
        long j;
        Bitmap bitmap;
        float f7;
        Rect rect;
        float f8;
        float f9;
        float f10;
        int i3;
        float f11;
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        float[] fArr9;
        int[] iArr;
        int[] iArr2;
        tg9 tg9Var2;
        Paint paint;
        Paint paint2;
        Bitmap bitmap2;
        float f12;
        float f13;
        float f14;
        boolean[] zArr;
        long[] jArr2;
        float f15;
        float f16;
        float f17;
        int i4;
        float f18;
        wg9 wg9Var = this;
        if (tg9Var != null) {
            Paint paint3 = tg9Var.i;
            Paint paint4 = tg9Var.v;
            byte b = tg9Var.a;
            if (b != 0) {
                float f19 = wg9Var.A3;
                if (b == 1) {
                    wg9Var.E(canvas, i, i2, null, tg9Var, f, z, z2);
                    return;
                }
                tg9 tg9Var3 = tg9Var;
                float f20 = wg9Var.O + wg9Var.R;
                float f21 = wg9Var.P + wg9Var.S;
                float M = an.M(90.0f) * 1.3f;
                float M2 = an.M(170.0f);
                float M3 = an.M(150.0f);
                wg9Var.O4 = 0;
                float f22 = -(an.M(60.0f) + M);
                boolean z3 = true;
                Paint paint5 = paint3;
                int floor = ((int) Math.floor((f22 - f21) / M3)) - 1;
                float f23 = i2;
                int ceil = ((int) Math.ceil(((f23 + r8) - f21) / M3)) + 1;
                while (true) {
                    jArr = wg9Var.N4;
                    fArr = wg9Var.L4;
                    f2 = f23;
                    fArr2 = wg9Var.K4;
                    fArr3 = wg9Var.J4;
                    fArr4 = wg9Var.I4;
                    float f24 = f22;
                    fArr5 = wg9Var.M4;
                    f3 = 0.5f;
                    f4 = 2.0f;
                    if (floor > ceil) {
                        f5 = 0.0f;
                        break;
                    }
                    f5 = 0.0f;
                    if (wg9Var.O4 >= 96) {
                        break;
                    }
                    float f25 = (floor & 1) == 0 ? 0.0f : M2 / 2.0f;
                    int i5 = ceil;
                    int floor2 = ((int) Math.floor(((f24 - f20) - f25) / M2)) - 1;
                    int ceil2 = ((int) Math.ceil((((i + r8) - f20) - f25) / M2)) + 1;
                    while (floor2 <= ceil2 && wg9Var.O4 < 96) {
                        float f26 = M2;
                        double u0 = u0(floor, floor2);
                        wg9Var.G0(u0, 5.0f, 12.0f);
                        float f27 = f20;
                        fArr4[wg9Var.O4] = (an.M(76.0f) * (c0(u0 * 3.7d) - 0.5f)) + rw2.i(floor2, f26, f25, f20) + wg9Var.P4;
                        fArr3[wg9Var.O4] = (an.M(64.0f) * (c0(u0 * 5.3d) - 0.5f)) + (floor * M3) + f21 + wg9Var.Q4;
                        fArr2[wg9Var.O4] = (c0(u0 * 11.9d) * an.M(32.0f)) + an.M(62.0f);
                        fArr[wg9Var.O4] = (c0(17.3d * u0) - 0.5f) * 22.0f;
                        int i6 = wg9Var.O4;
                        fArr5[i6] = (float) u0;
                        jArr[i6] = (floor << 32) ^ (floor2 & 4294967295L);
                        wg9Var.O4 = i6 + 1;
                        floor2++;
                        M2 = f26;
                        ceil2 = ceil2;
                        f20 = f27;
                    }
                    floor++;
                    M2 = M2;
                    f23 = f2;
                    f22 = f24;
                    ceil = i5;
                    f20 = f20;
                }
                float f28 = f20;
                wg9Var.X(tg9Var3);
                wg9Var.Z(tg9Var3);
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                Bitmap bitmap3 = tg9Var3.e;
                Bitmap bitmap4 = bitmap3 != null ? bitmap3 : tg9Var3.f;
                float l2 = (bitmap3 == null || tg9Var3.f == null) ? 1.0f : Utilities.l((currentAnimationTimeMillis - tg9Var3.g) / 150.0f);
                if (bitmap4 != null) {
                    Typeface typeface = an.a;
                    int i7 = tg9Var3.r;
                    wg9Var.i4 = 0;
                    float width = bitmap4.getWidth() / 2.0f;
                    float f29 = 7.0f;
                    if (wg9Var.n4 != i7 || wg9Var.j4 == null) {
                        wg9Var.n4 = i7;
                        f8 = 0.55f;
                        Random random = new Random((i7 * 7919) + 20973);
                        float M4 = an.M(300.0f);
                        int i8 = 33;
                        wg9Var.j4 = new float[33];
                        wg9Var.k4 = new float[33];
                        wg9Var.l4 = new float[33];
                        int i9 = 0;
                        wg9Var.m4 = 0;
                        int i10 = 0;
                        f9 = 0.35f;
                        while (i10 < i8) {
                            float nextFloat = random.nextFloat();
                            f10 = 1.0f;
                            float M5 = ((((((nextFloat * 0.75f) * nextFloat) + 0.55f) * (an.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + an.M(7.0f);
                            int i11 = i10 + 12;
                            int i12 = i9;
                            float f30 = f5;
                            float f31 = -3.4028235E38f;
                            float f32 = f30;
                            while (i12 < i11) {
                                float nextFloat2 = random.nextFloat() * M4;
                                float nextFloat3 = random.nextFloat() * M4;
                                int i13 = i10;
                                float f33 = Float.MAX_VALUE;
                                while (i9 < wg9Var.m4) {
                                    float abs = Math.abs(nextFloat2 - wg9Var.j4[i9]);
                                    float abs2 = Math.abs(nextFloat3 - wg9Var.k4[i9]);
                                    float f34 = M4 / 2.0f;
                                    if (abs > f34) {
                                        abs = M4 - abs;
                                    }
                                    float f35 = abs;
                                    if (abs2 > f34) {
                                        i3 = i11;
                                        f11 = M4 - abs2;
                                    } else {
                                        i3 = i11;
                                        f11 = abs2;
                                    }
                                    float f36 = M4;
                                    float f37 = wg9Var.l4[i9];
                                    int i14 = i12;
                                    f33 = Math.min(f33, ((((float) Math.hypot(f35, f11)) - M5) - (((((((f37 * 0.75f) * f37) + 0.55f) * (an.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + an.M(7.0f))) - ((nextFloat <= 0.7f || f37 <= 0.7f) ? f5 : an.M(10.0f)));
                                    i9++;
                                    random = random;
                                    i11 = i3;
                                    M4 = f36;
                                    i12 = i14;
                                }
                                int i15 = i11;
                                float f38 = M4;
                                int i16 = i12;
                                Random random2 = random;
                                if (f33 > f31) {
                                    f31 = f33;
                                    f32 = nextFloat2;
                                    f30 = nextFloat3;
                                }
                                i12 = i16 + 1;
                                random = random2;
                                i10 = i13;
                                i11 = i15;
                                M4 = f38;
                                i9 = 0;
                            }
                            int i17 = i10;
                            float f39 = M4;
                            Random random3 = random;
                            if (wg9Var.m4 > 0 && f31 < an.M(3.5f)) {
                                break;
                            }
                            float[] fArr10 = wg9Var.j4;
                            int i18 = wg9Var.m4;
                            fArr10[i18] = f32;
                            wg9Var.k4[i18] = f30;
                            wg9Var.l4[i18] = nextFloat;
                            wg9Var.m4 = i18 + 1;
                            random = random3;
                            i10 = i17 + 1;
                            M4 = f39;
                            i8 = 33;
                            i9 = 0;
                        }
                    } else {
                        f9 = 0.35f;
                        f8 = 0.55f;
                    }
                    f10 = 1.0f;
                    float M6 = an.M(300.0f);
                    float f40 = -M;
                    int floor3 = ((int) Math.floor((f40 - f21) / M6)) - 1;
                    float f41 = f2 + M;
                    int ceil3 = (int) Math.ceil((f41 - f21) / M6);
                    int floor4 = ((int) Math.floor((f40 - f28) / M6)) - 1;
                    float f42 = i + M;
                    int ceil4 = (int) Math.ceil((f42 - f28) / M6);
                    while (true) {
                        fArr6 = wg9Var.h4;
                        float f43 = f41;
                        fArr7 = wg9Var.g4;
                        fArr8 = wg9Var.f4;
                        fArr9 = wg9Var.e4;
                        iArr = wg9Var.d4;
                        iArr2 = wg9Var.c4;
                        if (floor3 > ceil3) {
                            break;
                        }
                        int i19 = floor4;
                        while (true) {
                            int i20 = ceil4;
                            float f44 = f40;
                            if (i19 <= ceil4) {
                                int i21 = 0;
                                while (i21 < wg9Var.m4) {
                                    int i22 = i21;
                                    if (wg9Var.i4 < 1024) {
                                        float f45 = (i19 * M6) + wg9Var.j4[i22];
                                        float f46 = (floor3 * M6) + wg9Var.k4[i22];
                                        float f47 = f45 + f28;
                                        float f48 = f46 + f21;
                                        if (f47 < f44 - an.M(20.0f) || f47 > an.M(20.0f) + f42 || f48 < f44 - an.M(20.0f) || f48 > f43 + an.M(20.0f)) {
                                            i4 = i19;
                                        } else {
                                            float f49 = wg9Var.l4[i22];
                                            float M7 = ((((((f49 * 0.75f) * f49) + f8) * (an.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + an.M(7.0f);
                                            float M8 = an.M(170.0f);
                                            float M10 = an.M(150.0f);
                                            int round = Math.round(f46 / M10);
                                            int i23 = round - 1;
                                            while (true) {
                                                i4 = i19;
                                                if (i23 > round + 1) {
                                                    int i24 = wg9Var.i4;
                                                    iArr2[i24] = (floor3 << 12) + i22;
                                                    iArr[i24] = i4;
                                                    fArr9[i24] = f45;
                                                    fArr8[i24] = f46;
                                                    fArr7[i24] = f10;
                                                    fArr6[i24] = f49;
                                                    wg9Var.i4 = i24 + 1;
                                                    break;
                                                }
                                                float f50 = (i23 & 1) == 0 ? f5 : M8 / 2.0f;
                                                int round2 = Math.round((f45 - f50) / M8);
                                                float f51 = f50;
                                                int i25 = round2 - 1;
                                                while (true) {
                                                    f18 = f46;
                                                    if (i25 <= round2 + 1) {
                                                        double u02 = u0(i23, i25);
                                                        int i26 = i25;
                                                        float c0 = ((c0(u02 * 3.7d) - 0.5f) * an.M(76.0f)) + (i25 * M8) + f51;
                                                        int i27 = i23;
                                                        float c02 = ((c0(u02 * 5.3d) - 0.5f) * an.M(64.0f)) + (i23 * M10);
                                                        float c03 = (c0(u02 * 11.9d) * an.M(32.0f)) + an.M(62.0f);
                                                        float c04 = M7 < f5 ? c03 * 0.66f : (((c0(u02 * 31.7d) * 7.0f) + 5.0f) * an.M(f10)) + (c03 * f9) + M7 + an.M(3.5f);
                                                        float f52 = c0 - f45;
                                                        float f53 = c02 - f18;
                                                        if ((f53 * f53) + (f52 * f52) >= c04 * c04) {
                                                            i25 = i26 + 1;
                                                            f46 = f18;
                                                            i23 = i27;
                                                        }
                                                    }
                                                }
                                                i23++;
                                                i19 = i4;
                                                f46 = f18;
                                            }
                                        }
                                        i21 = i22 + 1;
                                        i19 = i4;
                                    }
                                }
                                i19++;
                                ceil4 = i20;
                                f40 = f44;
                            }
                        }
                        floor3++;
                        f41 = f43;
                    }
                    int i28 = 0;
                    while (i28 < wg9Var.i4) {
                        int i29 = iArr2[i28];
                        int i30 = iArr[i28];
                        double u03 = u0(i29, i30);
                        float f54 = fArr9[i28];
                        float f55 = fArr8[i28];
                        float f56 = fArr7[i28];
                        float f57 = fArr6[i28];
                        int i31 = i28;
                        wg9Var.G0(u03, f4, f29);
                        float f58 = f54 + f28 + wg9Var.P4;
                        float f59 = f55 + f21 + wg9Var.Q4;
                        float c05 = c0(7.31d * u03);
                        float M11 = ((f57 * 0.75f * f57) + f8) * an.M(21.0f) * 1.1f * f56;
                        int[] iArr3 = iArr2;
                        Bitmap bitmap5 = bitmap4;
                        Paint paint6 = paint4;
                        long[] jArr3 = jArr;
                        f29 = 7.0f;
                        wg9Var = this;
                        if (wg9Var.J0(f58, f59, M11, i, i2, 1, i29, i30, (Math.max(f5, (M11 / an.M(15.0f)) - f10) * 0.8f) + f10)) {
                            float e1 = e1(z, z2, f - ((tg9Var3.h || (z && wg9Var.J.h)) ? wg9Var.w1(wg9Var.O3, wg9Var.P3, i, i2) : c0(u03 * 53.1d) * 0.3f));
                            if (e1 > 0.01f) {
                                float L0 = wg9Var.L0(1.0f);
                                float f60 = wg9Var.t0;
                                long j2 = (i29 << 32) ^ (i30 & 4294967295L);
                                int i32 = ((int) (((-7046029254386353131L) * j2) >>> 53)) & 2047;
                                int i33 = 0;
                                while (true) {
                                    f14 = e1;
                                    zArr = wg9Var.C4;
                                    jArr2 = wg9Var.w4;
                                    if (i33 >= 2048 || !zArr[i32] || jArr2[i32] == j2) {
                                        break;
                                    }
                                    i33++;
                                    i32 = (i32 + 1) & 2047;
                                    e1 = f14;
                                }
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                boolean z4 = zArr[i32];
                                float[] fArr11 = inf.b;
                                float[] fArr12 = wg9Var.z4;
                                float[] fArr13 = wg9Var.x4;
                                long[] jArr4 = wg9Var.B4;
                                float[] fArr14 = wg9Var.A4;
                                float[] fArr15 = wg9Var.y4;
                                if (z4 && jArr2[i32] == j2) {
                                    f15 = M11;
                                    if (currentAnimationTimeMillis2 - jArr4[i32] <= 1000) {
                                        float exp = 1.0f - ((float) Math.exp((-Math.min(64.0f, r3)) / Math.max(10.0f, (((Math.abs(L0) > Math.abs(fArr15[i32]) || f60 > fArr14[i32]) ? fArr11[48] : fArr11[49]) / 3.4f) / 2.0f)));
                                        float f61 = fArr13[i32];
                                        float z5 = jl4.z(L0, f61, exp, f61);
                                        fArr13[i32] = z5;
                                        float f62 = fArr15[i32];
                                        fArr15[i32] = jl4.z(z5, f62, exp, f62);
                                        float f63 = fArr12[i32];
                                        float z6 = jl4.z(f60, f63, exp, f63);
                                        fArr12[i32] = z6;
                                        float f64 = fArr14[i32];
                                        fArr14[i32] = jl4.z(z6, f64, exp, f64);
                                        jArr4[i32] = currentAnimationTimeMillis2;
                                        f16 = fArr15[i32];
                                        float f65 = fArr14[i32];
                                        if (Math.abs(f16) <= 0.05f || f65 > 0.002f) {
                                            wg9Var.invalidate();
                                        }
                                        float f66 = (wg9Var.M3 * f16) + wg9Var.O3;
                                        float f67 = (wg9Var.N3 * f16) + wg9Var.P3;
                                        f17 = wg9Var.t0;
                                        float f68 = c0(61.37d * u03) * 100.0f >= fArr11[17] ? fArr11[18] / 100.0f : 1.0f;
                                        float pow = (float) Math.pow((Math.sin((u03 * 6.283d) + uwb.A(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                        float A = (((((fArr11[43] / 100.0f) * f65) + 1.0f) * uwb.A(pow, 0.1f, (0.06f * f17) + 1.0f, (wg9Var.s0 + 1.0f) * (wg9Var.p0 * f14))) * f15) / bitmap5.getWidth();
                                        float f69 = fArr11[44] * f65;
                                        canvas.save();
                                        canvas.translate(f66, f67);
                                        canvas.rotate(((c05 - 0.5f) * 70.0f) + wg9Var.r0 + f69);
                                        canvas.scale(A, A);
                                        int i34 = (int) (((pow * 0.15f) + 0.85f) * wg9Var.q0 * 255.0f * f68);
                                        if (l2 >= 1.0f) {
                                            paint = paint5;
                                            paint.setAlpha((int) ((1.0f - l2) * i34));
                                            tg9Var2 = tg9Var;
                                            f12 = width;
                                            float f70 = -f12;
                                            canvas.drawBitmap(r0(tg9Var2, tg9Var2.f, z3), f70, f70, paint);
                                        } else {
                                            tg9Var2 = tg9Var;
                                            paint = paint5;
                                            f12 = width;
                                        }
                                        paint.setAlpha((int) (i34 * l2));
                                        bitmap2 = bitmap5;
                                        float f71 = -f12;
                                        canvas.drawBitmap(r0(tg9Var2, bitmap2, false), f71, f71, paint);
                                        if (f17 <= 0.01f) {
                                            ColorFilter colorFilter = paint6.getColorFilter();
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                            paint2.setColorFilter(x0(tg9Var2));
                                            paint2.setAlpha((int) (Math.min(1.0f, (fArr11[13] * f17) / 100.0f) * 255.0f * wg9Var.q0 * l2));
                                            canvas.drawBitmap(bitmap2, f71, f71, paint2);
                                            paint2.setColorFilter(colorFilter);
                                            float f72 = fArr11[35];
                                            Paint paint7 = wg9Var.D4;
                                            if (f72 > 0.5f && wg9Var.Y(bitmap2)) {
                                                paint7.setColorFilter(wg9Var.A0(tg9Var2));
                                                paint7.setAlpha((int) (Math.min(255.0f, ((f17 * 255.0f) * fArr11[37]) / 100.0f) * wg9Var.q0 * l2));
                                                canvas.drawBitmap(wg9Var.W3, f71, f71, paint7);
                                            }
                                            float f73 = (wg9Var.r4 * fArr11[22]) / 100.0f;
                                            if (f73 > 0.01f) {
                                                paint7.setColorFilter(wg9Var.A0(tg9Var2));
                                                paint7.setAlpha((int) (Math.min(1.0f, f73) * 255.0f * wg9Var.q0 * l2));
                                                canvas.drawBitmap(bitmap2, f71, f71, paint7);
                                            }
                                        } else {
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                        }
                                        canvas.restore();
                                        i28 = i31 + 1;
                                        bitmap4 = bitmap2;
                                        tg9Var3 = tg9Var2;
                                        paint5 = paint;
                                        width = f12;
                                        paint4 = paint2;
                                        jArr = jArr3;
                                        iArr2 = iArr3;
                                        f9 = f13;
                                        z3 = true;
                                        f4 = 2.0f;
                                        f5 = 0.0f;
                                        f8 = 0.55f;
                                        f10 = 1.0f;
                                    }
                                } else {
                                    f15 = M11;
                                }
                                zArr[i32] = z3;
                                jArr2[i32] = j2;
                                fArr15[i32] = L0;
                                fArr13[i32] = L0;
                                fArr14[i32] = f60;
                                fArr12[i32] = f60;
                                jArr4[i32] = currentAnimationTimeMillis2;
                                f16 = fArr15[i32];
                                float f652 = fArr14[i32];
                                if (Math.abs(f16) <= 0.05f) {
                                }
                                wg9Var.invalidate();
                                float f662 = (wg9Var.M3 * f16) + wg9Var.O3;
                                float f672 = (wg9Var.N3 * f16) + wg9Var.P3;
                                f17 = wg9Var.t0;
                                if (c0(61.37d * u03) * 100.0f >= fArr11[17]) {
                                }
                                float pow2 = (float) Math.pow((Math.sin((u03 * 6.283d) + uwb.A(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                float A2 = (((((fArr11[43] / 100.0f) * f652) + 1.0f) * uwb.A(pow2, 0.1f, (0.06f * f17) + 1.0f, (wg9Var.s0 + 1.0f) * (wg9Var.p0 * f14))) * f15) / bitmap5.getWidth();
                                float f692 = fArr11[44] * f652;
                                canvas.save();
                                canvas.translate(f662, f672);
                                canvas.rotate(((c05 - 0.5f) * 70.0f) + wg9Var.r0 + f692);
                                canvas.scale(A2, A2);
                                int i342 = (int) (((pow2 * 0.15f) + 0.85f) * wg9Var.q0 * 255.0f * f68);
                                if (l2 >= 1.0f) {
                                }
                                paint.setAlpha((int) (i342 * l2));
                                bitmap2 = bitmap5;
                                float f712 = -f12;
                                canvas.drawBitmap(r0(tg9Var2, bitmap2, false), f712, f712, paint);
                                if (f17 <= 0.01f) {
                                }
                                canvas.restore();
                                i28 = i31 + 1;
                                bitmap4 = bitmap2;
                                tg9Var3 = tg9Var2;
                                paint5 = paint;
                                width = f12;
                                paint4 = paint2;
                                jArr = jArr3;
                                iArr2 = iArr3;
                                f9 = f13;
                                z3 = true;
                                f4 = 2.0f;
                                f5 = 0.0f;
                                f8 = 0.55f;
                                f10 = 1.0f;
                            }
                        }
                        tg9Var2 = tg9Var3;
                        paint = paint5;
                        paint2 = paint6;
                        bitmap2 = bitmap5;
                        f12 = width;
                        f13 = 0.35f;
                        i28 = i31 + 1;
                        bitmap4 = bitmap2;
                        tg9Var3 = tg9Var2;
                        paint5 = paint;
                        width = f12;
                        paint4 = paint2;
                        jArr = jArr3;
                        iArr2 = iArr3;
                        f9 = f13;
                        z3 = true;
                        f4 = 2.0f;
                        f5 = 0.0f;
                        f8 = 0.55f;
                        f10 = 1.0f;
                    }
                    f6 = f9;
                } else {
                    f6 = 0.35f;
                }
                Canvas canvas2 = canvas;
                long[] jArr5 = jArr;
                tg9 tg9Var4 = tg9Var3;
                float f74 = 255.0f;
                pn pnVar = tg9Var4.d;
                Bitmap V = pnVar != null ? wg9Var.V(pnVar) : null;
                Bitmap bitmap6 = (V == null || V.isRecycled()) ? null : V;
                Bitmap bitmap7 = tg9Var4.D;
                if (bitmap6 == null && bitmap7 == null) {
                    return;
                }
                long j3 = tg9Var4.C;
                if (j3 == 0 && wg9Var.a3) {
                    tg9Var4.C = 1L;
                    j3 = 1;
                }
                if (j3 == 0 && wg9Var.W4) {
                    tg9Var4.C = SystemClock.elapsedRealtime();
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (bitmap6 != null && tg9Var4.E == 0) {
                    tg9Var4.E = (bitmap7 == null || tg9Var4.C == 0) ? 1L : elapsedRealtime;
                }
                if (bitmap6 == null) {
                    l = 0.0f;
                } else {
                    l = tg9Var4.E == 1 ? 1.0f : Utilities.l((elapsedRealtime - r7) / 150.0f);
                }
                if (l > 0.0f && l < 1.0f) {
                    wg9Var.invalidate();
                }
                if (wg9Var.Y2) {
                    j = Long.MAX_VALUE;
                } else {
                    long j4 = tg9Var4.C;
                    j = j4 == 0 ? -1L : elapsedRealtime - j4;
                }
                Typeface typeface2 = an.a;
                int i35 = 0;
                while (i35 < wg9Var.O4) {
                    float f75 = fArr2[i35];
                    float f76 = f74;
                    float sin = (((float) Math.sin((fArr5[i35] * 2.0f * 3.141592653589793d) + (wg9Var.R3 * f6))) * an.M(3.0f)) + fArr3[i35];
                    int i36 = i35;
                    float f77 = fArr4[i36];
                    long j5 = jArr5[i36];
                    long j6 = j;
                    Canvas canvas3 = canvas2;
                    Bitmap bitmap8 = bitmap6;
                    tg9 tg9Var5 = tg9Var4;
                    if (wg9Var.J0(f77, sin, f75, i, i2, 2, (int) (j5 >> 32), (int) j5, (Math.max(0.0f, (f75 / an.M(40.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        float e12 = e1(z, z2, f - ((tg9Var5.h || (z && wg9Var.J.h)) ? wg9Var.w1(wg9Var.O3, wg9Var.P3, i, i2) : c0(fArr5[i36] * 53.1d) * 0.3f));
                        if (e12 > 0.01f) {
                            float l3 = Utilities.l((j6 - wg9Var.b(fArr5[i36])) / 380.0f);
                            if (l3 > 0.0f) {
                                float A3 = (f75 / 2.0f) * uwb.A((float) Math.sin((fArr5[i36] * 12.6f) + (wg9Var.R3 * 1.3f)), 0.03f, 1.0f, (wg9Var.s0 + 1.0f) * e12 * (l3 < 1.0f ? h(l3) : 1.0f) * wg9Var.p0);
                                f7 = f3;
                                float L02 = wg9Var.L0(f7);
                                canvas3.save();
                                canvas3.translate((wg9Var.M3 * L02) + wg9Var.O3, (wg9Var.N3 * L02) + wg9Var.P3);
                                canvas3.rotate(fArr[i36] + wg9Var.r0);
                                float f78 = -A3;
                                RectF rectF = wg9Var.H4;
                                rectF.set(f78, f78, A3, A3);
                                if (bitmap7 == null) {
                                    rect = null;
                                } else if (l < 1.0f) {
                                    int i37 = (int) ((1.0f - l) * wg9Var.q0 * 38.25f);
                                    Paint paint8 = wg9Var.G4;
                                    paint8.setAlpha(i37);
                                    rect = null;
                                    canvas3.drawBitmap(bitmap7, (Rect) null, rectF, paint8);
                                } else {
                                    rect = null;
                                }
                                if (bitmap8 != null) {
                                    int i38 = (int) (wg9Var.q0 * f76 * l);
                                    Paint paint9 = wg9Var.F4;
                                    paint9.setAlpha(i38);
                                    bitmap = bitmap8;
                                    canvas3.drawBitmap(bitmap, rect, rectF, paint9);
                                } else {
                                    bitmap = bitmap8;
                                }
                                canvas3.restore();
                                f3 = f7;
                                i35 = i36 + 1;
                                canvas2 = canvas3;
                                tg9Var4 = tg9Var5;
                                j = j6;
                                f74 = f76;
                                bitmap6 = bitmap;
                            }
                        }
                    }
                    bitmap = bitmap8;
                    f7 = f3;
                    f3 = f7;
                    i35 = i36 + 1;
                    canvas2 = canvas3;
                    tg9Var4 = tg9Var5;
                    j = j6;
                    f74 = f76;
                    bitmap6 = bitmap;
                }
            }
        }
    }

    public final void F0(int i) {
        if (this.a) {
            if (i == 2) {
                if (!aee.h(this.b).p()) {
                    d1(0, oo6.M0(2131746038, null), oo6.M0(2131746037, null));
                    i0();
                    return;
                } else if (this.l1 != i || this.j1 < 0.5f) {
                    AnimationUtils.currentAnimationTimeMillis();
                }
            }
            this.l1 = i;
            this.m1 = i;
            this.n1 = 0.0f;
            this.o9.forceFinished(true);
            if (this.j1 > 0.5f) {
                this.g6 = AnimationUtils.currentAnimationTimeMillis();
            }
            if (this.k1 < 0.5f) {
                this.N2 = AnimationUtils.currentAnimationTimeMillis();
            }
            this.k1 = 1.0f;
            l0();
            if (this.l1 == 2) {
                y0();
            }
            i0();
        }
    }

    public final void G(Canvas canvas, RectF rectF, int i) {
        float centerY = rectF.centerY();
        float M = an.M(12.0f);
        hp hpVar = this.P0;
        float c = hpVar.c() + an.M(2.0f) + M;
        float M2 = rectF.left + an.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        hpVar.u(i);
        hpVar.setBounds((int) (M2 + M + an.M(2.0f)), (int) (centerY - an.M(8.0f)), (int) (M2 + c + an.M(40.0f)), (int) (centerY + an.M(8.0f)));
        hpVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * an.M(1.0f);
        double c02 = (d * 6.283d) + (((((c0(43.3d * d) < 0.5f ? -1.0d : 1.0d) * 2.0d) * 3.141592653589793d) * this.R3) / ((c0(37.1d * d) * 11.0f) + 9.0f));
        this.P4 = ((float) Math.cos(c02)) * c0;
        this.Q4 = c0 * ((float) Math.sin(c02));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        ug9 ug9Var = this.n;
        int f2 = ug9Var != null ? fr2.f(0.5f, ug9Var.b, ug9Var.c) : -12947803;
        Paint paint = this.D1;
        paint.setColor(f2 | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + an.M(8.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x016a, code lost:
    
        if (r4.e != r3) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(Canvas canvas, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        TLRPC.Document document;
        TLRPC.Document document2;
        float f8;
        float f9;
        float f10;
        Bitmap bitmap;
        Paint a;
        Canvas canvas2 = canvas;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (i == this.T7) {
            if (this.W7 < this.V7) {
                float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r12) / 120.0f);
                f5 = 1.0f - ((1.0f - (l * l)) * 0.06f);
            } else {
                f5 = dd9.d(1.0f, (float) g1((currentAnimationTimeMillis - r6) / 1000.0f, 0.6d, 0.3d), 0.06f, 1.0f);
            }
        } else {
            f5 = 1.0f;
        }
        if (f5 != 1.0f) {
            canvas2.save();
            canvas2.scale(f5, f5, (f3 / 2.0f) + f, (f4 / 2.0f) + f2);
        }
        int[] iArr = this.m2;
        e0(iArr, i);
        int i2 = iArr[0];
        int i3 = iArr[1];
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        TLRPC.Document document3 = null;
        while (i4 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i4);
            i4++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) {
                document3 = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document;
            }
        }
        RectF rectF = this.K1;
        rectF.set(f, f2, f + f3, f2 + f4);
        Paint paint = this.D1;
        paint.setColor(-1);
        long j = tL_starGiftUnique.id;
        LongSparseArray longSparseArray = this.V5;
        RadialGradient radialGradient = (RadialGradient) longSparseArray.get(j);
        if (radialGradient == null) {
            radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i2, i3}, (float[]) null, Shader.TileMode.CLAMP);
            longSparseArray.put(tL_starGiftUnique.id, radialGradient);
        }
        float f11 = f4 * 0.7f;
        float max = Math.max(1.0f, f3 / f4) * f11;
        Matrix matrix = this.S5;
        matrix.setScale(max, f11);
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        float f12 = this.Y7;
        canvas2.drawRoundRect(rectF, f12, f12, paint);
        paint.setShader(null);
        canvas2.save();
        this.I1.rewind();
        this.I1.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        canvas2.clipPath(this.I1);
        int i5 = iArr[2] | (-16777216);
        vg9 l1 = l1(tL_starGiftUnique);
        nn nnVar = l1.a;
        if (nnVar == null || nnVar.f[0] == null) {
            f6 = f12;
            f7 = 0.7f;
            document = document3;
        } else {
            canvas2.save();
            canvas2.translate(rectF.centerX(), rectF.centerY());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                nn nnVar2 = l1.a;
                f7 = 0.7f;
                Drawable drawable = nnVar2.f[0];
                if (drawable != null && nnVar2.d.c == 1.0f && (drawable instanceof pn)) {
                    pn pnVar = (pn) drawable;
                    gn gnVar = pnVar.k;
                    if (gnVar != null) {
                        long h = pnVar.h();
                        document = document3;
                        if (h == l1.b) {
                            bitmap = gnVar.m();
                            if (bitmap == null) {
                                if (l1.c != bitmap || (a = l1.d) == null) {
                                    l1.c = bitmap;
                                    a = t4.a(bitmap);
                                    l1.d = a;
                                }
                                l1.e = i5;
                                a.setColorFilter(i6 >= 29 ? k00.D(i5) : new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                                f6 = f12;
                                a9b.b(canvas2, 2, l1.d, bitmap, rectF.width(), rectF.height(), 1.0f);
                                canvas2 = canvas;
                                canvas2.restore();
                            } else {
                                f6 = f12;
                                l1.a.k(Integer.valueOf(i5));
                                canvas2 = canvas;
                                a9b.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
                                canvas2.restore();
                            }
                        }
                    } else {
                        document = document3;
                    }
                    bitmap = null;
                    if (bitmap == null) {
                    }
                } else {
                    f6 = f12;
                }
            } else {
                f6 = f12;
                f7 = 0.7f;
            }
            document = document3;
            l1.a.k(Integer.valueOf(i5));
            canvas2 = canvas;
            a9b.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        paint.setColor(318767103);
        canvas2.drawRoundRect(rectF, f6, f6, paint);
        Paint paint2 = this.E1;
        paint2.setColor(1308622847);
        paint2.setStrokeWidth(Math.max(1.0f, an.O(0.4f)));
        RectF rectF2 = this.Z5;
        rectF2.set(rectF);
        rectF2.inset(0.5f, 0.5f);
        float f13 = f6 - 0.5f;
        canvas2.drawRoundRect(rectF2, f13, f13, paint2);
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        int i7 = this.P7;
        if (i != i7 || this.S7 <= 0.5f) {
            document2 = document;
            if (i == this.U7 || (i == i7 && this.S7 < 0.5f)) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - this.X7) / 180.0f);
                f8 = 1.0f - (l2 * l2);
            } else {
                f8 = 0.0f;
            }
        } else {
            document2 = document;
            float l3 = 1.0f - Utilities.l((currentAnimationTimeMillis2 - this.W7) / 260.0f);
            f8 = wr1.f(l3, l3, l3, 1.0f);
        }
        if (f8 > 0.002f) {
            boolean z = i == this.P7 && this.S7 > 0.5f;
            f9 = 3.0f;
            float V1 = an.V1(an.O(1.0f), an.M(4.0f), f8);
            float M = an.M(2.0f) * f8;
            float min = Math.min(1.0f, z ? f8 * 4.0f : f8 * 3.0f);
            rectF2.set(rectF);
            rectF2.inset(V1, V1);
            paint2.setColor(-1);
            paint2.setAlpha((int) (min * 255.0f * (i == this.P7 ? (f8 * 0.3f) + f7 : 1.0f)));
            paint2.setStrokeWidth(M);
            float f14 = f6 - V1;
            canvas2.drawRoundRect(rectF2, Math.max(0.0f, f14), Math.max(0.0f, f14), paint2);
        } else {
            f9 = 3.0f;
        }
        if (document2 != null) {
            pn g0 = g0(tL_starGiftUnique.id, document2);
            float f15 = 0.82f * f4;
            long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
            int i8 = this.P7;
            if (i == i8 && this.S7 > 0.5f) {
                f10 = 1.0f - (((float) g1((currentAnimationTimeMillis3 - this.W7) / 1000.0f, 0.6d, 0.3d)) * 0.14f);
            } else if (i == this.U7 || (i == i8 && this.S7 < 0.5f)) {
                float l4 = Utilities.l((currentAnimationTimeMillis3 - this.X7) / 180.0f);
                f10 = ((f9 - (l4 * 2.0f)) * 0.14f * l4 * l4) + 0.86f;
            } else {
                f10 = 1.0f;
            }
            float f16 = (f15 * f10) / 2.0f;
            g0.setBounds((int) (rectF.centerX() - f16), (int) (rectF.centerY() - f16), (int) (rectF.centerX() + f16), (int) (rectF.centerY() + f16));
            g0.setAlpha(q28.d4);
            g0.setColorFilter(null);
            g0.draw(canvas2);
        }
        if (f5 != 1.0f) {
            canvas2.restore();
        }
    }

    public final void I0(float f, float f2, int i) {
        Path path;
        int i2;
        int i3;
        TLRPC.Document document;
        TLRPC.Document document2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.z1.get(i);
        ug9 ug9Var = new ug9();
        ug9Var.a = (byte) 2;
        ug9Var.f = i;
        final tg9 tg9Var = new tg9();
        tg9Var.a = (byte) 2;
        tg9Var.q = i;
        long j = tL_starGiftUnique.id;
        tg9Var.r = (int) (j ^ (j >>> 32));
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i5);
            i5++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) && (document2 = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document) != null) {
                tg9Var.A = document2;
                tg9Var.c = pn.l(this.b, 9, document2);
            } else if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                tg9Var.z = document;
                tg9Var.d = pn.l(this.b, 24, document);
            }
        }
        e0(this.m2, i);
        ug9Var.b = x(this.m2[0], false);
        int x = x(this.m2[1], true);
        ug9Var.c = x;
        ug9Var.d = this.m2[2];
        ug9Var.e = v(ug9Var.b, x);
        ug9Var.h = Z0(ug9Var.b);
        ug9Var.g = gf9.k(0.5f, ug9Var.b, ug9Var.c);
        tg9Var.j = k1(ug9Var.d, ug9Var.b);
        double[] dArr = {r15, 0.0d, 0.0d};
        fr2.k(k1(ug9Var.d, ug9Var.b) | (-16777216), dArr);
        double min = Math.min(97.0d, dArr[0] + 20.0d);
        float[] fArr = new float[3];
        Color.colorToHSV(fr2.b(min, dArr[1], dArr[2]), fArr);
        fArr[1] = Math.min(1.0f, fArr[1] * 1.15f);
        tg9Var.s = Color.HSVToColor(fArr) | (-16777216);
        tg9Var.v.setColorFilter(new PorterDuffColorFilter(tg9Var.s, PorterDuff.Mode.SRC_IN));
        tg9Var.t = -1;
        tg9Var.B = tL_starGiftUnique;
        pn pnVar = tg9Var.c;
        if (pnVar != null) {
            pnVar.b(this);
        }
        pn pnVar2 = tg9Var.d;
        if (pnVar2 != null) {
            pnVar2.b(this);
        }
        TLRPC.Document document3 = tg9Var.z;
        if (document3 != null) {
            int i6 = 0;
            while (true) {
                if (i6 >= document3.thumbs.size()) {
                    path = null;
                    break;
                } else {
                    if (document3.thumbs.get(i6) instanceof TLRPC.TL_photoPathSize) {
                        path = ((TLRPC.TL_photoPathSize) document3.thumbs.get(i6)).svgPath;
                        break;
                    }
                    i6++;
                }
            }
            if (path != null) {
                while (true) {
                    if (i4 >= document3.attributes.size()) {
                        i2 = 512;
                        i3 = 512;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i4);
                    if (((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) && (i2 = documentAttribute.w) > 0 && (i3 = documentAttribute.h) > 0) {
                        break;
                    } else {
                        i4++;
                    }
                }
                final Path path2 = new Path(path);
                float f3 = L9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = tg9Var.j;
                Utilities.e.b(new Runnable() { // from class: qg9
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        byte b = 1;
                        try {
                            int i9 = wg9.L9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            lk4.g(th, true);
                            bitmap = null;
                        }
                        an.h3(new dg9(wg9.this, tg9Var, bitmap, b));
                    }
                });
            }
        }
        this.M.clear();
        Y0(ug9Var, f, f2);
        if (!this.k2) {
            this.u2 = j(this.s2, 0.03f, 0.005f);
            this.s2 = AnimationUtils.currentAnimationTimeMillis();
        }
        setPattern(tg9Var);
    }

    public final void J(Canvas canvas, RectF rectF, float f, float f2) {
        RectF rectF2;
        float f3;
        RectF rectF3;
        float f4;
        char c;
        char c2;
        if (f2 <= 0.0f) {
            return;
        }
        if (this.E6) {
            float min = Math.min(0.0f, an.O(inf.a[2][8]));
            rectF3 = this.a6;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        boolean z = (j0(canvas) || this.d3 == null) ? false : true;
        if (z && this.d3 != null && this.f3 != null) {
            float f5 = this.k3;
            Matrix matrix = this.i3;
            matrix.setScale(f5, f5);
            float f6 = (-f5) / 2.0f;
            matrix.postTranslate(f6, f6);
            this.f3.setLocalMatrix(matrix);
            int l = (int) (Utilities.l(f2) * 255.0f);
            Paint paint = this.h3;
            paint.setAlpha(l);
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(q28.d4);
        }
        this.I1.rewind();
        this.I1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I1);
        float[] fArr = inf.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (k00.q() && j0(canvas)) {
            f4 = 0.0f;
            if (f2 < 1.0f) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (!this.w6 || this.v6 <= 0.004f) {
                c = '\t';
                c2 = 3;
                Object obj = this.M1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                k00.j(canvas, obj);
                canvas.restore();
            } else {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.x6 == null) {
                    this.x6 = sx1.d("qrSheetLift");
                }
                float round = Math.round(this.v6 * 50.0f) / 50.0f;
                c = '\t';
                ug9 ug9Var = this.n;
                int i = ug9Var != null ? ug9Var.b : 0;
                if (round == this.y6 && this.z6 == 1 && this.A6 == i) {
                    c2 = 3;
                } else {
                    this.y6 = round;
                    this.z6 = 1;
                    this.A6 = i;
                    Object obj2 = this.x6;
                    c2 = 3;
                    float max = (fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - (ug9Var != null ? fr2.h(ug9Var.b) : 0.3d)) / 0.45d)));
                    float B = w50.B(fArr[11], 100.0f, round, 1.0f);
                    float f7 = ((0.5f - (B * 0.5f)) + max) * 255.0f;
                    k00.y(obj2, Math.max(0.5f, an.O(an.V1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, f7, 0.0f, B, 0.0f, 0.0f, f7, 0.0f, 0.0f, B, 0.0f, f7, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = k00.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.x6);
                c3.scale(0.125f, 0.125f);
                k00.j(c3, this.L1);
                k00.m(this.x6);
                k00.j(canvas, this.x6);
                canvas.restore();
            }
            if (f2 < 1.0f) {
                canvas.restore();
            }
        } else {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
            H(canvas, rectF3, f2);
        }
        int i2 = this.X8;
        if (i2 == 0) {
            i2 = g((fArr[c2] + (this.w6 ? fArr[c] * this.v6 : f4)) / 100.0f, 16777215);
        }
        Paint paint2 = this.D1;
        paint2.setColor(i2);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        uf9.b(canvas, rectF3, f2);
        boolean z2 = this.w6;
        if ((((z2 || this.E6) ? f4 : (fArr[21] / 100.0f) * this.f6) > f4 || fArr[39] > f4) && this.D3 && !z2 && !this.E6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f8 = ((fArr[39] * 1.25f) / 100.0f) * this.f6 * 0.1f;
                float f9 = c12 * f8 * f2;
                float f10 = f8 * c13 * f2;
                float centerX = rectF3.centerX();
                L(rectF3.left, centerX, c1 * f8 * f2, f9, canvas, rectF3);
                L(centerX, rectF3.right, f9, f10, canvas, rectF3);
            }
        }
        canvas.restore();
        C(canvas, null, rectF2, f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J0(float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, float f4) {
        float f5;
        float f6;
        int i6;
        int i7;
        float f7;
        int i8;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float exp;
        float f16;
        float f17;
        float f1;
        float f18;
        float f19;
        float f20;
        float f21;
        float M = an.M(90.0f);
        float f22 = 1.3f * M;
        float f23 = -f22;
        if (f < f23) {
            return false;
        }
        float f24 = i;
        if (f > f24 + f22 || f2 < f23) {
            return false;
        }
        float f25 = i2;
        if (f2 > f22 + f25) {
            return false;
        }
        long j = ((i3 << 60) ^ ((i4 & 1073741823) << 30)) ^ (i5 & 1073741823);
        sg9 sg9Var = this.Q3;
        int i9 = sg9Var.m;
        float[] fArr = sg9Var.j;
        float[] fArr2 = sg9Var.i;
        float[] fArr3 = sg9Var.h;
        float[] fArr4 = sg9Var.g;
        float[] fArr5 = sg9Var.f;
        float[] fArr6 = sg9Var.e;
        float[] fArr7 = sg9Var.d;
        float[] fArr8 = sg9Var.c;
        long[] jArr = sg9Var.a;
        boolean[] zArr = sg9Var.b;
        int[] iArr = sg9Var.k;
        int i10 = -1;
        if (i9 != 0) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            f5 = f25;
            f6 = f24;
            i6 = (int) ((j2 ^ (j2 >>> 33)) & 4095);
            while (zArr[i6]) {
                if (jArr[i6] == j) {
                    break;
                }
                i6 = (i6 + 1) & 4095;
            }
        } else {
            f5 = f25;
            f6 = f24;
        }
        i6 = -1;
        if (this.s >= 1.0f || this.r == null) {
            i7 = i6;
            f7 = 0.0f;
        } else {
            if (i6 >= 0) {
                f7 = 0.0f;
                if (iArr[i6] == this.u0) {
                    i7 = i6;
                }
            } else {
                f7 = 0.0f;
            }
            float f26 = this.x;
            i7 = i6;
            double max = Math.max(f26, f6 - f26);
            float f27 = this.y;
            float hypot = ((float) Math.hypot(max, Math.max(f27, f5 - f27))) + an.M(60.0f);
            float f28 = f - this.x;
            float f29 = f2 - this.y;
            float sqrt = (float) Math.sqrt((f29 * f29) + (f28 * f28));
            if (sqrt <= x1(this.s) * hypot) {
                if (i7 < 0) {
                    if (sg9Var.m >= 3072) {
                        f18 = f28;
                        f19 = f29;
                    } else {
                        long j3 = (j ^ (j >>> 33)) * (-49064778989728563L);
                        f19 = f29;
                        int i11 = (int) ((j3 ^ (j3 >>> 33)) & 4095);
                        while (true) {
                            if (!zArr[i11]) {
                                zArr[i11] = true;
                                jArr[i11] = j;
                                iArr[i11] = -1;
                                fArr[i11] = f7;
                                fArr2[i11] = f7;
                                fArr3[i11] = f7;
                                fArr4[i11] = f7;
                                fArr5[i11] = f7;
                                fArr6[i11] = f7;
                                fArr7[i11] = f7;
                                fArr8[i11] = f7;
                                int[] iArr2 = sg9Var.l;
                                f18 = f28;
                                int i12 = sg9Var.m;
                                sg9Var.m = i12 + 1;
                                iArr2[i12] = i11;
                                break;
                            }
                            if (jArr[i11] == j) {
                                f18 = f28;
                                break;
                            }
                            i11 = (i11 + 1) & 4095;
                        }
                        i10 = i11;
                    }
                    i8 = i10;
                } else {
                    f18 = f28;
                    f19 = f29;
                    i8 = i7;
                }
                if (i8 >= 0) {
                    iArr[i8] = this.u0;
                    float f30 = 1.0f / f4;
                    if (sqrt > 1.0f) {
                        f20 = f18 / sqrt;
                        f21 = f19 / sqrt;
                    } else {
                        f20 = f7;
                        f21 = -1.0f;
                    }
                    fArr6[i8] = w50.y(f20, an.M(360.0f), f30, fArr6[i8]);
                    fArr5[i8] = w50.y(f21, an.M(360.0f), f30, fArr5[i8]);
                    fArr3[i8] = w50.y(f20 >= f7 ? 1.0f : -1.0f, 180.0f, f30, fArr3[i8]);
                    fArr[i8] = fArr[i8] + 1.8f;
                }
                if (i8 < 0) {
                    f8 = f + fArr8[i8];
                    f9 = f2 + fArr7[i8];
                    this.r0 = fArr4[i8];
                    this.s0 = fArr2[i8];
                } else {
                    float f31 = f7;
                    this.r0 = f31;
                    this.s0 = f31;
                    f8 = f;
                    f9 = f2;
                }
                float f32 = f6 / 2.0f;
                float l = (l() / 2.0f) + m();
                f10 = f8 - f32;
                f11 = f9 - l;
                if (f10 <= 0.5f) {
                    f13 = 1.0f;
                    f12 = 2.0f;
                    f14 = Math.max(0.0f, f10 / Math.max(1.0f, f6 - f32));
                } else {
                    f12 = 2.0f;
                    f13 = 1.0f;
                    f14 = 0.0f;
                    if (f10 < -0.5f) {
                        f14 = Math.max(0.0f, (-f10) / Math.max(1.0f, f32));
                    }
                }
                if (f11 <= 0.5f) {
                    f14 = Math.max(f14, f11 / Math.max(f13, f5 - l));
                } else if (f11 < -0.5f) {
                    f14 = Math.max(f14, (-f11) / Math.max(f13, l));
                }
                float min = Math.min(f13, f14);
                float f110 = f13 - (f1(0.55f, f13, min) * 0.22f);
                float f111 = f13 - (f1(0.8f, f13, min) * 0.2f);
                if (f8 < M || f8 > f6 - f8) {
                    if (f6 - f8 >= M) {
                        exp = (float) Math.exp((r9 / M) - 1.0f);
                        f16 = f6 - (M * exp);
                    } else {
                        f15 = 1.0f;
                        if (f9 < M || f9 > f5 - f9) {
                            if (f5 - f9 < M) {
                                float exp2 = (float) Math.exp((r10 / M) - 1.0f);
                                f17 = f5 - (M * exp2);
                                f15 = Math.min(f15, exp2);
                            }
                            f1 = f1(0.08f, 0.25f, f15) * f111;
                            this.q0 = f1;
                            if (f1 <= 0.004f) {
                                return false;
                            }
                            if (f3 * f110 < an.M(10.0f)) {
                                f110 = an.M(10.0f) / Math.max(1.0f, f3);
                            }
                            float f33 = f15 * f110;
                            if (i3 != 1) {
                                f33 = Math.max(f33, Math.min(f3, an.M(9.0f)) / Math.max(1.0f, f3));
                            }
                            this.p0 = f33;
                            float f34 = (f3 * f33) / f12;
                            float l2 = Utilities.l(Math.min(Math.min(f8 - f34, (f6 - f8) - f34), Math.min(f9 - f34, (f5 - f9) - f34)) / an.M(12.0f));
                            float f35 = (3.0f - (l2 * f12)) * l2 * l2 * this.q0;
                            this.q0 = f35;
                            if (f35 <= 0.004f) {
                                return false;
                            }
                            this.O3 = f8;
                            this.P3 = f9;
                            this.t0 = c1(f8, f9, i, i2);
                            this.r4 = this.q4;
                            this.u4 = this.s4;
                            this.v4 = this.t4;
                            return true;
                        }
                        float exp3 = (float) Math.exp((f9 / M) - 1.0f);
                        f17 = M * exp3;
                        f15 = Math.min(f15, exp3);
                        f9 = f17;
                        f1 = f1(0.08f, 0.25f, f15) * f111;
                        this.q0 = f1;
                        if (f1 <= 0.004f) {
                        }
                    }
                } else {
                    exp = (float) Math.exp((f8 / M) - f13);
                    f16 = M * exp;
                }
                float f36 = f16;
                f15 = exp;
                f8 = f36;
                if (f9 < M) {
                }
                if (f5 - f9 < M) {
                }
                f1 = f1(0.08f, 0.25f, f15) * f111;
                this.q0 = f1;
                if (f1 <= 0.004f) {
                }
            }
        }
        i8 = i7;
        if (i8 < 0) {
        }
        float f322 = f6 / 2.0f;
        float l3 = (l() / 2.0f) + m();
        f10 = f8 - f322;
        f11 = f9 - l3;
        if (f10 <= 0.5f) {
        }
        if (f11 <= 0.5f) {
        }
        float min2 = Math.min(f13, f14);
        float f1102 = f13 - (f1(0.55f, f13, min2) * 0.22f);
        float f1112 = f13 - (f1(0.8f, f13, min2) * 0.2f);
        if (f8 < M) {
        }
        if (f6 - f8 >= M) {
        }
    }

    public final void K(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        Canvas canvas2 = canvas;
        if (this.o1 <= 0.001f) {
            return;
        }
        float M = an.M(222.0f);
        float M2 = an.M(46.0f);
        float M3 = an.M(54.0f);
        float f4 = this.C0 ? M2 + M2 : M2 + M3 + M2;
        float f5 = this.j1;
        RectF rectF = this.N5;
        float M4 = f5 > 0.5f ? (rectF.bottom + an.M(6.0f)) - f4 : rectF.top - an.M(6.0f);
        float width = (getWidth() - M) / 2.0f;
        RectF rectF2 = this.O8;
        rectF2.set(width, M4, M + width, f4 + M4);
        float f6 = this.I8;
        float f7 = this.J8;
        float l = Utilities.l(this.o1);
        float V1 = an.V1(rectF.left, rectF2.left, f6);
        float V12 = an.V1(rectF.top, rectF2.top, f7);
        float V13 = an.V1(rectF.right, rectF2.right, f6);
        float V14 = an.V1(rectF.bottom, rectF2.bottom, f7);
        RectF rectF3 = this.N8;
        rectF3.set(V1, V12, V13, V14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, an.V1(rectF.height() / 2.0f, an.M(22.0f), Utilities.l(f7))));
        float y = cz6.y(this.K8, 9.0f, 1.0f, -0.25f) * an.M(5.0f);
        float f8 = rectF3.left;
        float f9 = rectF3.top;
        float f10 = rectF3.right;
        float f11 = 1.0f;
        float f12 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.M8.rewind();
        float f13 = f8 + min;
        this.M8.moveTo(f13, f9);
        float f14 = f10 - min;
        this.M8.lineTo(f14, f9);
        float f15 = f9 + min;
        this.M8.quadTo(f10, f9, f10, f15);
        float f16 = f12 - min;
        this.M8.lineTo(f10, f16);
        this.M8.quadTo(f10, f12, f14, f12);
        float f17 = f12 + y;
        this.M8.cubicTo(an.V1(f14, centerX, 0.55f), f17, an.V1(f13, centerX, 0.55f), f17, f13, f12);
        this.M8.quadTo(f8, f12, f8, f16);
        this.M8.lineTo(f8, f15);
        this.M8.quadTo(f8, f9, f13, f9);
        this.M8.close();
        float max = Math.max(0.0f, y) + f12;
        RectF rectF4 = this.K1;
        rectF4.set(f8, f9, f10, max);
        Path path = this.M8;
        canvas2.save();
        canvas2.clipPath(path);
        float f18 = 255.0f;
        if (k00.q() && j0(canvas)) {
            Object obj = this.M1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            k00.j(canvas2, obj);
            canvas2.restore();
        } else if (this.d3 != null) {
            int l2 = (int) (Utilities.l(1.0f) * 255.0f);
            Paint paint = this.g3;
            paint.setAlpha(l2);
            Bitmap bitmap = this.d3;
            if (bitmap != null) {
                y(canvas2, bitmap);
            }
            paint.setAlpha(q28.d4);
        } else {
            H(canvas2, rectF4, 1.0f);
        }
        Paint paint2 = this.D1;
        paint2.setColor(352321535);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas2.drawRect(rectF4, paint2);
        uf9.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.M8);
        float f19 = l / 0.3f;
        float l3 = 1.0f - Utilities.l(f19);
        float f20 = 0.004f;
        float f21 = 0.15f;
        boolean z = false;
        int i2 = 1;
        if (l3 > 0.004f) {
            canvas2.saveLayerAlpha(rectF4, (int) (l3 * 255.0f));
            float l4 = 1.0f - (Utilities.l(f19) * 0.15f);
            canvas2.scale(l4, l4, rectF.centerX(), rectF.centerY());
            this.X5 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.X5 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f22 = rectF3.top - rectF2.top;
        float f23 = 0.6f;
        if (Math.abs(this.K8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f22 = Math.round(f22);
        }
        canvas2.save();
        canvas2.translate(centerX2, f22);
        TextPaint textPaint = this.G1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        String[] strArr = {oo6.M0(2131746049, null), oo6.M0(this.B0 ? 2131746053 : 2131746051, null), oo6.M0(2131746048, null)};
        String[] strArr2 = {null, oo6.M0(this.B0 ? 2131746052 : 2131746050, null), null};
        int i3 = 0;
        float f24 = M4;
        while (i3 < 3) {
            RectF[] rectFArr = this.C8;
            if (i3 == i2 && this.C0) {
                rectFArr[i3].setEmpty();
                i = i3;
                f = f18;
                f2 = f20;
            } else {
                float f25 = strArr2[i3] != null ? M3 : M2;
                f = f18;
                f2 = f20;
                float f26 = f24 + f25;
                rectFArr[i3].set(rectF2.left, f24, rectF2.right, f26);
                float f1 = this.p1 > 0.5f ? f1(f21, f23, l) : f1(f23, f11, l);
                if (f1 <= f2) {
                    i = i3;
                } else {
                    M(canvas2, i3, rectFArr[i3], z);
                    canvas2.save();
                    float f27 = (f25 / 2.0f) + f24;
                    if (i3 == 2) {
                        i = i3;
                        o0(canvas2, this.P1, rectF2.left + an.M(26.0f), f27, an.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i = i3;
                        if (i == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.W1, rectF2.left + an.M(26.0f), f27, an.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z2 = this.B0;
                            Bitmap bitmap2 = z2 ? this.S8 : this.T8;
                            if (bitmap2 != null) {
                                f3 = 26.0f;
                            } else {
                                int round = Math.round(an.M(22.4f));
                                Bitmap createBitmap = Bitmap.createBitmap(round, round, Bitmap.Config.ALPHA_8);
                                f3 = 26.0f;
                                Canvas canvas3 = new Canvas(createBitmap);
                                float f28 = round / 24.0f;
                                canvas3.scale(f28, f28);
                                Paint paint3 = new Paint(1);
                                Paint.Style style = Paint.Style.STROKE;
                                paint3.setStyle(style);
                                paint3.setStrokeWidth(1.66f);
                                Paint.Cap cap = Paint.Cap.ROUND;
                                paint3.setStrokeCap(cap);
                                paint3.setStrokeJoin(Paint.Join.ROUND);
                                paint3.setColor(-16777216);
                                canvas3.drawCircle(11.0f, 11.0f, 8.0f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 11.0f, 6.6f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 7.8f, 11.0f, paint3);
                                if (z2) {
                                    Paint paint4 = new Paint(1);
                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                    canvas3.drawCircle(18.2f, 18.2f, 5.7f, paint4);
                                    Paint paint5 = new Paint(1);
                                    paint5.setColor(-16777216);
                                    canvas3.drawCircle(18.2f, 18.2f, 4.4f, paint5);
                                    paint4.setStyle(style);
                                    paint4.setStrokeWidth(1.4f);
                                    paint4.setStrokeCap(cap);
                                    canvas3.drawLine(16.6f, 16.6f, 19.8f, 19.8f, paint4);
                                    canvas3.drawLine(19.8f, 16.6f, 16.6f, 19.8f, paint4);
                                    this.S8 = createBitmap;
                                } else {
                                    this.T8 = createBitmap;
                                }
                                bitmap2 = createBitmap;
                            }
                            float M5 = rectF2.left + an.M(f3);
                            Paint paint6 = this.U8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f * f1));
                            canvas2.drawBitmap(bitmap2, M5 - (bitmap2.getWidth() / 2.0f), f27 - (bitmap2.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(an.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f));
                    canvas2.drawText(strArr[i], rectF2.left + an.M(52.0f), strArr2[i] != null ? f27 - an.M(2.0f) : an.M(5.0f) + f27, textPaint);
                    if (strArr2[i] != null) {
                        textPaint.setTextSize(an.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i], rectF2.left + an.M(52.0f), f27 + an.M(14.0f), textPaint);
                    }
                    canvas2.restore();
                }
                f24 = f26;
            }
            i3 = i + 1;
            f18 = f;
            f20 = f2;
            f21 = 0.15f;
            z = false;
            i2 = 1;
            f23 = 0.6f;
            f11 = 1.0f;
        }
        canvas2.restore();
        canvas2.restore();
    }

    public final void K0() {
        if (this.a5 != null || this.Z4) {
            return;
        }
        this.Z4 = true;
        Utilities.e.b(new ng9(this, fr2.p(fr2.f(0.4f, N0(), -16777216), 16), (byte) 0));
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        Paint paint = this.e6;
        if (min > 0.002f) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            LinearGradient linearGradient = f4 >= f3 ? this.b6 : this.c6;
            Matrix matrix = this.d6;
            matrix.setScale(f2 - f, 1.0f);
            matrix.postTranslate(f, 0.0f);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f5 * 255.0f));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
            paint.setShader(null);
        }
    }

    public final float L0(float f) {
        if (!this.D3 || this.v4 <= 0.001f) {
            return 0.0f;
        }
        float f2 = this.u4;
        float[] fArr = inf.b;
        float max = f2 / Math.max(0.3f, fArr[50]);
        if (max > 4.0f || max < -4.0f) {
            return 0.0f;
        }
        return Math.min(an.O(fArr[42]), (an.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.v4;
    }

    public final void M(Canvas canvas, int i, RectF rectF, boolean z) {
        float X0;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        boolean z2 = this.v9 == i;
        long[] jArr = this.B9;
        if (z2) {
            X0 = X0(i, currentAnimationTimeMillis);
        } else {
            if (jArr[i] == 0) {
                return;
            } else {
                X0 = this.C9[i] * ((float) Math.exp((-(currentAnimationTimeMillis - r10)) / 180.0f));
            }
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float B = uwb.B(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, (currentAnimationTimeMillis - this.A9[i]) / 320.0f);
        float f = 1.0f - min;
        float f2 = wr1.f(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.y9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.z9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        int i2 = (16777215 & (z ? 335544320 : 738197503)) | (((int) ((r7 >>> 24) * B)) << 24);
        Paint paint = this.w9;
        paint.setColor(i2);
        this.x9.rewind();
        if (i == 3 || i == 4 || i == 11) {
            this.x9.addOval(rectF, Path.Direction.CW);
        } else if (i >= 6 || i == 5) {
            float min2 = Math.min(an.M(20.0f), rectF.height() / 2.0f);
            this.x9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        } else {
            this.x9.addRect(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.x9);
        canvas.drawCircle(max, max2, Math.max(an.M(6.0f), max3 * f2), paint);
        canvas.restore();
    }

    public final void M0(int i, ug9 ug9Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = ug9Var.a;
        float[] fArr = this.o3;
        if (b == 0 && ug9Var.f == K9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = O9;
            fArr[i4 + 3] = f;
            float f2 = P9;
            fArr[i4 + 4] = f2;
            fArr[i4 + 5] = 1.0f / ((i3 * f2) + (i2 * f));
            fArr[i4 + 6] = 0.5f;
        } else {
            fArr[i4] = 1.0f;
            fArr[i4 + 1] = i2 / 2.0f;
            fArr[i4 + 2] = (l() / 2.0f) + m();
            fArr[i4 + 3] = 0.0f;
            fArr[i4 + 4] = 0.0f;
            fArr[i4 + 5] = 1.0f / (((float) Math.hypot(i2, i3)) * 0.62f);
            fArr[i4 + 6] = 0.55f;
        }
        int i5 = i * 3;
        int i6 = ug9Var.b;
        int[] iArr = this.q3;
        iArr[i5] = i6;
        iArr[i5 + 1] = ug9Var.g;
        iArr[i5 + 2] = ug9Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0c85  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0cd3  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0c44  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0c47 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0c4d A[EDGE_INSN: B:293:0x0c4d->B:294:0x0c4d BREAK  A[LOOP:2: B:245:0x0aa3->B:277:0x0c47], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0c54 A[LOOP:3: B:295:0x0c50->B:297:0x0c54, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0c7d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(Canvas canvas, int i, int i2) {
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        int i3;
        float f5;
        int i4;
        wg9 wg9Var;
        Canvas canvas2;
        float f6;
        float f7;
        RectF rectF2;
        int i5;
        int i6;
        ArrayList arrayList;
        boolean z;
        float f8;
        float f9;
        RectF rectF3;
        float f10;
        int i7;
        float[] fArr;
        int i8;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z2;
        float f15;
        float f16;
        float f17;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList2;
        float f18;
        long j;
        float f19;
        float f20;
        float f21;
        float V1;
        float f22;
        float f23;
        float x;
        float f24;
        int i9;
        int i10;
        float l;
        float f25;
        int i11;
        int i12;
        int i13;
        float f26;
        float f27;
        int length;
        int[] iArr;
        LinearGradient[] linearGradientArr;
        LinearGradient linearGradient;
        LinearGradient linearGradient2;
        float V12;
        float M;
        float min;
        wg9 wg9Var2 = this;
        float f28 = wg9Var2.j1;
        if (f28 <= 0.001f) {
            return;
        }
        float l2 = Utilities.l(f28);
        float b1 = wg9Var2.b1();
        float a1 = wg9Var2.a1();
        float f29 = a1 - b1;
        float M2 = an.M(10.0f);
        float M3 = i - an.M(10.0f);
        RectF rectF4 = wg9Var2.y7;
        rectF4.set(M2, f29, M3, a1);
        float height = (wg9Var2.getHeight() - wg9Var2.z3) - an.M(40.0f);
        float M4 = an.M(10.0f) - an.M(3.0f);
        float f30 = i;
        float f31 = f30 / 2.0f;
        float max = Math.max(M4, an.V1(f31 - an.M(72.0f), rectF4.left, f28));
        float V13 = an.V1(height - an.M(20.0f), f29, f28);
        float min2 = Math.min(f30 - M4, an.V1(f31 + an.M(72.0f), rectF4.right, f28));
        float V14 = an.V1(an.M(20.0f) + height, a1, l2);
        RectF rectF5 = wg9Var2.D7;
        rectF5.set(max, V13, min2, V14);
        float min3 = Math.min(rectF5.height() / 2.0f, an.Y1(l2, an.M(20.0f), an.M(28.17f)));
        float f32 = 0.5f;
        int i14 = 1;
        wg9Var2.E6 = l2 > 0.5f;
        if (l2 >= 0.35f) {
            f = 0.35f;
            if (wg9Var2.i6 || wg9Var2.k1 <= 0.5f) {
                f2 = 10.0f;
                rectF = rectF4;
            } else {
                wg9Var2.i6 = true;
                f2 = 10.0f;
                rectF = rectF4;
                wg9Var2.g6 = AnimationUtils.currentAnimationTimeMillis();
            }
        } else {
            rectF = rectF4;
            f = 0.35f;
            f2 = 10.0f;
        }
        if (l2 < 0.05f) {
            wg9Var2.i6 = false;
        }
        wg9Var2.v6 = l2;
        wg9Var2.w6 = true;
        wg9Var2.J(canvas, rectF5, min3, 1.0f);
        wg9Var2.w6 = false;
        wg9Var2.E6 = false;
        ug9 ug9Var = wg9Var2.n;
        int i15 = ug9Var != null ? ug9Var.h : TLObject.FLAG_30;
        float f33 = f2;
        Paint paint = wg9Var2.D1;
        paint.setColor(i15);
        paint.setAlpha((int) (Color.alpha(i15) * l2));
        float[][] fArr2 = inf.a;
        if (l2 > 0.5f) {
            float min4 = Math.min(0.0f, an.O(fArr2[2][8]));
            RectF rectF6 = wg9Var2.Z5;
            rectF6.set(rectF5);
            rectF6.inset(min4, min4);
            float f34 = min3 - min4;
            canvas.drawRoundRect(rectF6, f34, f34, paint);
        } else {
            canvas.drawRoundRect(rectF5, min3, min3, paint);
        }
        float l3 = 1.0f - Utilities.l(l2 / f);
        int i16 = 3;
        if (l3 > 0.0f) {
            canvas.save();
            wg9Var2.I1.rewind();
            wg9Var2.I1.addRoundRect(rectF5, min3, min3, Path.Direction.CW);
            canvas.clipPath(wg9Var2.I1);
            float M5 = an.M(144.0f) / 3.0f;
            int i17 = 0;
            while (i17 < i16) {
                int i18 = i16;
                float f35 = min3;
                float f36 = l3;
                o0(canvas, wg9Var2.j7[i17], uwb.f(i17, f32, M5, f31 - an.M(72.0f)), an.V1(height, height - an.M(f33), l2), uwb.A(l2 * 0.15f, i17 == wg9Var2.l1 ? 1 : 0, 1.0f, an.M(i17 == 1 ? 24.5f : 22.0f)), f36);
                i17++;
                f32 = 0.5f;
                l3 = f36;
                wg9Var2 = this;
                i14 = 1;
                min3 = f35;
                i16 = i18;
                l2 = l2;
            }
            f3 = f32;
            f4 = l2;
            i3 = i16;
            f5 = min3;
            i4 = i14;
            wg9Var = wg9Var2;
            canvas.restore();
        } else {
            f3 = 0.5f;
            f4 = l2;
            i3 = 3;
            f5 = min3;
            i4 = 1;
            wg9Var = wg9Var2;
        }
        float f37 = wg9Var.C7;
        if (f37 <= 0.004f) {
            return;
        }
        int i19 = f37 < 0.999f ? i4 : 0;
        if (i19 != 0) {
            RectF rectF7 = rectF;
            int i20 = (int) (f37 * 255.0f);
            canvas2 = canvas;
            rectF2 = rectF7;
            canvas2.saveLayerAlpha(rectF7.left, f29, rectF7.right, a1, i20);
            f6 = f29;
            f7 = a1;
        } else {
            canvas2 = canvas;
            f6 = f29;
            f7 = a1;
            rectF2 = rectF;
        }
        canvas2.save();
        wg9Var.I1.rewind();
        wg9Var.I1.addRoundRect(rectF5, f5, f5, Path.Direction.CW);
        canvas2.clipPath(wg9Var.I1);
        int i21 = wg9Var.l1 != i4 ? i4 : 0;
        if (i21 != 0) {
            canvas2.saveLayer(rectF5, null);
        }
        canvas2.save();
        canvas2.translate(0.0f, (1.0f - wg9Var.C7) * an.M(14.0f));
        canvas2.translate(0.0f, -wg9Var.n1);
        float M6 = an.M(4.0f) + f6;
        int i22 = wg9Var.l1;
        if (i22 == 0) {
            float width = (rectF2.width() - an.M(8.0f)) / 6.0f;
            float min5 = Math.min(width - an.M(f33), an.M(44.0f));
            int i23 = wg9Var.k1 > f3 ? i4 : 0;
            if (i23 != 0) {
                float V0 = wg9Var.V0();
                f21 = 1.0f;
                float f38 = 1.0f - V0;
                V1 = an.V1(0.8f, 1.0f, wr1.f(f38, f38, f38, 1.0f));
                f22 = V0;
            } else {
                f21 = 1.0f;
                V1 = an.V1(0.96f, 1.0f, wg9Var.C7);
                f22 = 1.0f;
            }
            if (i23 != 0 && f22 < f21) {
                wg9Var.invalidate();
            }
            canvas2.save();
            float centerX = rectF2.centerX();
            float f39 = wg9Var.n1;
            if (i23 != 0) {
                x = f39 + f7;
                f23 = 0.8f;
            } else {
                f23 = 0.8f;
                x = wr1.x(f7, f6, 2.0f, f39 + f6);
            }
            canvas2.scale(V1, V1, centerX, x);
            int i24 = 0;
            while (i24 < x51.b.length) {
                int d = x51.d(i24);
                float f40 = f3;
                float f41 = uwb.f(i24 % 6, f40, width, rectF2.left + an.M(4.0f));
                float f42 = uwb.f(i24 / 6, f40, width, M6);
                float f43 = f42 - wg9Var.n1;
                float f44 = M6;
                if (f43 > i2 + width || f43 < f6 - width) {
                    f24 = f6;
                    i9 = i19;
                    i10 = i21;
                } else {
                    float j2 = rw2.j(f43, f6, width, f33, 0.0f);
                    if (i23 != 0) {
                        l = Utilities.l(((f22 * 420.0f) - (j2 * 12.0f)) / 300.0f);
                        f25 = 0.82f;
                    } else {
                        l = Utilities.l((wg9Var.C7 - (j2 * 0.02f)) / f23);
                        f25 = 0.85f;
                    }
                    float f45 = 1.0f - l;
                    float j1 = (((1.0f - ((f45 * f45) * f45)) * (1.0f - f25)) + f25) * wg9Var.j1(i24);
                    if (j1 != 1.0f) {
                        canvas2.save();
                        canvas2.scale(j1, j1, f41, f42);
                    }
                    float f46 = min5 / 2.0f;
                    if (d == K9) {
                        i11 = -12602881;
                    } else {
                        k();
                        i11 = G9[d];
                    }
                    int i25 = i11;
                    if (d == K9) {
                        i12 = -15308082;
                    } else {
                        k();
                        i12 = H9[d];
                    }
                    int i26 = i12;
                    ug9 ug9Var2 = wg9Var.n;
                    if (ug9Var2 != null && ug9Var2.a == 0) {
                        int i27 = ug9Var2.f;
                    }
                    if (i24 == wg9Var.y8) {
                        f27 = wg9Var.A8;
                    } else if (i24 == wg9Var.z8) {
                        f27 = wg9Var.B8;
                    } else {
                        i13 = -1;
                        f26 = 0.0f;
                        paint.setColor(i13);
                        LinearGradient[] linearGradientArr2 = wg9Var.v8;
                        f24 = f6;
                        length = linearGradientArr2.length;
                        iArr = x51.b;
                        if (length == iArr.length) {
                            LinearGradient[] linearGradientArr3 = new LinearGradient[iArr.length];
                            wg9Var.v8 = linearGradientArr3;
                            wg9Var.w8 = new int[iArr.length];
                            linearGradientArr = linearGradientArr3;
                        } else {
                            linearGradientArr = linearGradientArr2;
                        }
                        linearGradient = linearGradientArr[i24];
                        if (linearGradient == null && wg9Var.w8[i24] == (i25 * 31) + i26) {
                            linearGradient2 = linearGradient;
                        } else {
                            LinearGradient linearGradient3 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i25, i26, Shader.TileMode.CLAMP);
                            linearGradientArr[i24] = linearGradient3;
                            wg9Var.w8[i24] = (i25 * 31) + i26;
                            linearGradient2 = linearGradient3;
                        }
                        float f47 = f46 * 2.0f;
                        Matrix matrix = wg9Var.h7;
                        matrix.setScale(f47, f47);
                        float f48 = f41 - f46;
                        i9 = i19;
                        float f49 = f42 - f46;
                        matrix.postTranslate(f48, f49);
                        linearGradient2.setLocalMatrix(matrix);
                        paint.setShader(linearGradient2);
                        canvas2.drawCircle(f41, f42, f46, paint);
                        paint.setShader(null);
                        float max2 = Math.max(0.0f, -an.O(fArr2[i3][8])) + 1.0f;
                        float f50 = (f42 + f46) - max2;
                        RectF rectF8 = wg9Var.g7;
                        rectF8.set(f48 + max2, f49 + max2, (f41 + f46) - max2, f50);
                        i10 = i21;
                        float f51 = f23;
                        wg9Var.x8.a(f46 - max2, 1.0f, 3, canvas, rectF8);
                        canvas2 = canvas;
                        if (f26 > 0.01f) {
                            boolean z3 = i24 == wg9Var.y8;
                            float M7 = (f46 - an.M(4.0f)) - an.M(1.0f);
                            if (z3) {
                                V12 = an.V1(f51, 1.0f, f26) * M7;
                                M = an.M(2.0f);
                                min = f26;
                            } else {
                                V12 = an.V1(f46 - an.O(1.0f), M7, f26);
                                M = an.M(2.0f) * f26;
                                min = Math.min(1.0f, f26 * 3.0f);
                            }
                            double h = fr2.h(i25);
                            Paint paint2 = wg9Var.E1;
                            if (h > 0.62d) {
                                paint2.setColor(a(min, 939524096));
                                float O = an.O(1.2f);
                                if (z3) {
                                    f26 = 1.0f;
                                }
                                paint2.setStrokeWidth((O * f26) + M);
                                canvas2.drawCircle(f41, f42, V12, paint2);
                            }
                            paint2.setColor(a(min, -1));
                            paint2.setStrokeWidth(M);
                            canvas2.drawCircle(f41, f42, V12, paint2);
                        }
                        if (j1 == 1.0f) {
                            canvas2.restore();
                            wg9Var.invalidate();
                        }
                    }
                    f26 = f27;
                    i13 = -1;
                    paint.setColor(i13);
                    LinearGradient[] linearGradientArr22 = wg9Var.v8;
                    f24 = f6;
                    length = linearGradientArr22.length;
                    iArr = x51.b;
                    if (length == iArr.length) {
                    }
                    linearGradient = linearGradientArr[i24];
                    if (linearGradient == null) {
                    }
                    LinearGradient linearGradient32 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i25, i26, Shader.TileMode.CLAMP);
                    linearGradientArr[i24] = linearGradient32;
                    wg9Var.w8[i24] = (i25 * 31) + i26;
                    linearGradient2 = linearGradient32;
                    float f472 = f46 * 2.0f;
                    Matrix matrix2 = wg9Var.h7;
                    matrix2.setScale(f472, f472);
                    float f482 = f41 - f46;
                    i9 = i19;
                    float f492 = f42 - f46;
                    matrix2.postTranslate(f482, f492);
                    linearGradient2.setLocalMatrix(matrix2);
                    paint.setShader(linearGradient2);
                    canvas2.drawCircle(f41, f42, f46, paint);
                    paint.setShader(null);
                    float max22 = Math.max(0.0f, -an.O(fArr2[i3][8])) + 1.0f;
                    float f502 = (f42 + f46) - max22;
                    RectF rectF82 = wg9Var.g7;
                    rectF82.set(f482 + max22, f492 + max22, (f41 + f46) - max22, f502);
                    i10 = i21;
                    float f512 = f23;
                    wg9Var.x8.a(f46 - max22, 1.0f, 3, canvas, rectF82);
                    canvas2 = canvas;
                    if (f26 > 0.01f) {
                    }
                    if (j1 == 1.0f) {
                    }
                }
                i24++;
                M6 = f44;
                i19 = i9;
                i21 = i10;
                f6 = f24;
                f3 = 0.5f;
                f23 = 0.8f;
                f33 = 10.0f;
            }
            i5 = i19;
            i6 = i21;
            canvas2.restore();
        } else {
            i5 = i19;
            i6 = i21;
            float f52 = 1.2f;
            float f53 = f6;
            if (i22 != i4) {
                boolean z4 = wg9Var.k1 > 0.5f;
                float V02 = z4 ? wg9Var.V0() : 1.0f;
                boolean z5 = z4 && V02 < 1.0f;
                if (z5) {
                    float f54 = 1.0f - V02;
                    float V15 = an.V1(0.75f, 1.0f, wr1.f(f54, f54, f54, 1.0f));
                    canvas2.save();
                    canvas2.scale(V15, V15, rectF2.centerX(), wg9Var.n1 + f7);
                    wg9Var.invalidate();
                }
                boolean h0 = wg9Var.h0();
                ArrayList arrayList3 = wg9Var.z1;
                if (h0) {
                    float centerX2 = rectF2.centerX();
                    float M8 = an.M(99.0f);
                    Typeface o = an.o();
                    TextPaint textPaint = wg9Var.e8;
                    textPaint.setTypeface(o);
                    textPaint.setTextSize(an.M(16.0f));
                    Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                    int width2 = (int) (rectF2.width() - an.M(32.0f));
                    f9 = V02;
                    rectF3 = rectF5;
                    boolean z6 = wg9Var.A1 > 0;
                    boolean z7 = !z6;
                    StaticLayout staticLayout = wg9Var.j8;
                    TextPaint textPaint2 = wg9Var.f8;
                    z = z4;
                    if (staticLayout == null || wg9Var.k8 != width2 || wg9Var.l8 != z7) {
                        wg9Var.k8 = width2;
                        wg9Var.l8 = z7;
                        textPaint2.setTextSize(an.M(14.0f));
                        Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
                        wg9Var.j8 = new StaticLayout(oo6.M0(!z6 ? 2131746065 : 2131746057, null), textPaint2, width2, Layout.Alignment.ALIGN_CENTER, 1.0f, an.M(18.5f) - (fontMetrics2.descent - fontMetrics2.ascent), false);
                    }
                    float x2 = wr1.x(an.M(300.0f), ((((fontMetrics.descent - fontMetrics.ascent) + (an.M(22.0f) + M8)) + an.M(7.0f)) + wg9Var.j8.getHeight()) + (wg9Var.A1 > 0 ? an.M(20.0f) + an.M(36.0f) : 0), 2.0f, f53) - an.M(8.0f);
                    TLRPC.Document document2 = wg9Var.t8;
                    int i28 = wg9Var.b;
                    if (document2 != null) {
                        f17 = 36.0f;
                        document = document2;
                    } else {
                        if (wg9Var.s8 == null) {
                            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                            wg9Var.s8 = tL_inputStickerSetShortName;
                            tL_inputStickerSetShortName.short_name = "Redo_edc21keMa";
                        }
                        if (wg9Var.r8) {
                            f17 = 36.0f;
                            document = null;
                        } else {
                            wg9Var.r8 = true;
                            f17 = 36.0f;
                            TLRPC.TL_messages_stickerSet n0 = c57.e0(i28).n0(wg9Var.s8, null, false, false, new sh7(wg9Var, (byte) 24));
                            if (n0 != null && (arrayList2 = n0.documents) != null && !arrayList2.isEmpty()) {
                                wg9Var.t8 = n0.documents.get(0);
                            }
                            document = wg9Var.t8;
                        }
                    }
                    if (document != null) {
                        pn pnVar = wg9Var.o8;
                        f10 = f7;
                        f8 = f53;
                        if (pnVar != null) {
                            if (wg9Var.q8 != document.id) {
                                pnVar.o(wg9Var);
                            }
                        }
                        pn l4 = pn.l(i28, 14, document);
                        wg9Var.o8 = l4;
                        l4.b(wg9Var);
                        wg9Var.q8 = document.id;
                        wg9Var.u8 = 0L;
                    } else {
                        f10 = f7;
                        f8 = f53;
                    }
                    pn pnVar2 = wg9Var.o8;
                    gn gnVar = pnVar2 != null ? pnVar2.k : null;
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    if (gnVar == null || !gnVar.A()) {
                        f18 = x2;
                        j = 0;
                    } else {
                        f18 = x2;
                        j = 0;
                        if (wg9Var.u8 == 0) {
                            wg9Var.u8 = currentAnimationTimeMillis;
                        }
                    }
                    float min6 = wg9Var.u8 == j ? 0.0f : Math.min(1.0f, (currentAnimationTimeMillis - r3) / 250.0f);
                    float B = uwb.B(min6, 2.0f, 3.0f, min6 * min6);
                    float l5 = wg9Var.k1 > 0.5f ? Utilities.l(wg9Var.V0() / 0.7f) : 1.0f;
                    float f55 = 1.0f - l5;
                    float f56 = wr1.f(f55, f55, f55, 1.0f);
                    float V16 = an.V1(0.95f, 1.0f, f56);
                    if (l5 < 1.0f) {
                        wg9Var.invalidate();
                    }
                    canvas2.save();
                    canvas2.translate(0.0f, (1.0f - f56) * an.M(6.0f));
                    float f57 = M8 / 2.0f;
                    canvas2.scale(V16, V16, centerX2, (f18 - an.M(2.0f)) + f57);
                    qi9 qi9Var = wg9Var.p8;
                    if (B < 1.0f) {
                        if (qi9Var == null) {
                            int i29 = (int) M8;
                            qi9 qi9Var2 = new qi9(R.raw.qr_resistance_dog, i29, i29, true, null);
                            wg9Var.p8 = qi9Var2;
                            qi9Var2.G(1);
                            wg9Var.p8.F(true);
                            wg9Var.p8.N(wg9Var);
                            wg9Var.p8.setCallback(wg9Var);
                            wg9Var.p8.start();
                        }
                        if (wg9Var.p8.q()) {
                            f19 = M8;
                            f20 = B;
                            wg9Var.p8.setBounds((int) (centerX2 - f57), (int) (f18 - an.M(2.0f)), (int) (centerX2 + f57), (int) ((f18 - an.M(2.0f)) + f19));
                            wg9Var.p8.setAlpha((int) ((1.0f - f20) * f4 * 255.0f));
                            wg9Var.p8.draw(canvas2);
                        } else {
                            f19 = M8;
                            f20 = B;
                        }
                        wg9Var.invalidate();
                    } else {
                        f19 = M8;
                        f20 = B;
                        if (qi9Var != null) {
                            qi9Var.y(false);
                            wg9Var.p8 = null;
                        }
                    }
                    pn pnVar3 = wg9Var.o8;
                    if (pnVar3 != null && f20 > 0.0f) {
                        pnVar3.setBounds((int) (centerX2 - f57), (int) (f18 - an.M(2.0f)), (int) (f57 + centerX2), (int) ((f18 - an.M(2.0f)) + f19));
                        wg9Var.o8.setAlpha((int) (f4 * 255.0f * f20));
                        wg9Var.o8.draw(canvas2);
                    }
                    canvas2.restore();
                    textPaint.setColor(-1);
                    int i30 = (int) (f4 * 255.0f);
                    textPaint.setAlpha(i30);
                    Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                    float M10 = ((f18 + f19) + an.M(18.0f)) - fontMetrics3.ascent;
                    String str = wg9Var.m8;
                    canvas2.drawText(str, centerX2 - (textPaint.measureText(str) / 2.0f), M10, textPaint);
                    textPaint2.setColor(-1);
                    textPaint2.setAlpha((int) (f4 * 191.0f));
                    float M11 = M10 + fontMetrics3.descent + an.M(7.0f);
                    canvas2.save();
                    canvas2.translate(centerX2 - (wg9Var.j8.getWidth() / 2.0f), M11);
                    wg9Var.j8.draw(canvas2);
                    canvas2.restore();
                    long j3 = wg9Var.A1;
                    RectF rectF9 = wg9Var.d8;
                    if (j3 > 0) {
                        float height2 = M11 + wg9Var.j8.getHeight() + an.M(20.0f);
                        Typeface o2 = an.o();
                        TextPaint textPaint3 = wg9Var.g8;
                        textPaint3.setTypeface(o2);
                        textPaint3.setTextSize(an.M(14.0f));
                        String str2 = wg9Var.n8;
                        float measureText = textPaint3.measureText(str2) + (an.M(19.0f) << 1);
                        float M12 = an.M(f17);
                        float f58 = measureText / 2.0f;
                        rectF9.set(centerX2 - f58, height2, f58 + centerX2, height2 + M12);
                        arrayList = arrayList3;
                        int saveLayer = canvas2.saveLayer(rectF9.left - 1.0f, rectF9.top - 1.0f, rectF9.right + 1.0f, rectF9.bottom + 1.0f, null);
                        paint.setColor(-1);
                        paint.setAlpha(i30);
                        float f59 = M12 / 2.0f;
                        canvas2.drawRoundRect(rectF9, f59, f59, paint);
                        wg9Var.M(canvas2, 10, rectF9, true);
                        Typeface o3 = an.o();
                        TextPaint textPaint4 = wg9Var.i8;
                        textPaint4.setTypeface(o3);
                        textPaint4.setTextSize(an.M(14.0f));
                        Paint.FontMetrics fontMetrics4 = textPaint4.getFontMetrics();
                        canvas2.drawText(str2, centerX2 - (textPaint4.measureText(str2) / 2.0f), rw2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF9.centerY()), textPaint4);
                        canvas2.restoreToCount(saveLayer);
                        if (wg9Var.h8 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            wg9Var.h8 = textPaint5;
                            textPaint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                        }
                        wg9Var.h8.setTypeface(an.o());
                        wg9Var.h8.setTextSize(an.M(14.0f));
                        ug9 ug9Var3 = wg9Var.n;
                        wg9Var.h8.setColor(D0(0.9f, 1.4f, 0.1f, ug9Var3 != null ? fr2.f(0.5f, ug9Var3.b, ug9Var3.c) : -8355712));
                        wg9Var.h8.setAlpha(i30);
                        canvas2.drawText(str2, centerX2 - (wg9Var.h8.measureText(str2) / 2.0f), rw2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF9.centerY()), wg9Var.h8);
                    } else {
                        arrayList = arrayList3;
                        rectF9.setEmpty();
                    }
                } else {
                    arrayList = arrayList3;
                    z = z4;
                    f8 = f53;
                    f9 = V02;
                    rectF3 = rectF5;
                    f10 = f7;
                    if (arrayList.isEmpty()) {
                        TextPaint textPaint6 = wg9Var.G1;
                        textPaint6.setColor(-1275068417);
                        textPaint6.setTextSize(an.M(14.0f));
                        String M0 = oo6.M0(!wg9Var.B1 ? 2131746059 : wg9Var.A1 < 0 ? 2131746065 : 2131746058, null);
                        canvas2.drawText(M0, (f30 - textPaint6.measureText(M0)) / 2.0f, M6 + an.M(40.0f), textPaint6);
                    }
                }
                int f0 = wg9Var.f0();
                int size = arrayList.size();
                float width3 = (rectF2.width() - an.M(8.0f)) / 3.0f;
                float f60 = f0;
                float width4 = (rectF2.width() - an.M(8.0f)) / f60;
                float f61 = M6 + 0.0f;
                wg9Var.u6 = false;
                wg9Var.m6 = 0;
                int max3 = (int) Math.max(0.0d, Math.floor(((f8 + wg9Var.n1) - f61) / width3));
                wg9Var.k6 = max3;
                int max4 = (int) Math.max(max3, Math.floor(((wg9Var.n1 + f10) - f61) / width3));
                wg9Var.l6 = max4;
                int i31 = (max4 - wg9Var.k6) + 1;
                boolean z8 = wg9Var.k1 < 0.5f;
                wg9Var.j6 = z8;
                if (z8) {
                    wg9Var.o6 = AnimationUtils.currentAnimationTimeMillis() - wg9Var.h6;
                    wg9Var.n6 = Math.min(25.0f, 60.0f / Math.max(1, r1));
                    wg9Var.p6 = 0.6f;
                    wg9Var.q6 = an.M(4.0f);
                } else {
                    float currentAnimationTimeMillis2 = !wg9Var.i6 ? 0.0f : AnimationUtils.currentAnimationTimeMillis() - wg9Var.g6;
                    wg9Var.o6 = currentAnimationTimeMillis2;
                    if (currentAnimationTimeMillis2 > 470.0f) {
                        wg9Var.o6 = -1.0f;
                        if (z) {
                            wg9Var.o6 = -1.0f;
                        }
                        i7 = 0;
                        while (true) {
                            fArr = wg9Var.r6;
                            if (i7 < size) {
                                break;
                            }
                            float f62 = i7 % f0;
                            float M13 = (width4 * f62) + rectF2.left + an.M(4.0f);
                            float f63 = ((i7 / f0) * width3) + f61;
                            float f64 = wg9Var.n1;
                            if (f63 - f64 <= f10) {
                                float f65 = f63 + width3;
                                if (f65 - f64 >= f8) {
                                    wg9Var.t6 = 1.0f;
                                    if (wg9Var.o6 < 0.0f) {
                                        f11 = M13;
                                        f12 = 1.0f;
                                    } else {
                                        if (wg9Var.j6) {
                                            float l6 = Utilities.l((wg9Var.o6 - ((f62 * 3.0f) + (Math.max(0, r3 - wg9Var.k6) * wg9Var.n6))) / 90.0f);
                                            f11 = M13;
                                            f12 = 1.0f;
                                            wg9Var.t6 = an.V1(1.0f, wg9Var.p6, l6 * l6);
                                            if (l6 >= 0.7f) {
                                                f14 = jl4.y(l6, 0.7f, 0.3f, 1.0f);
                                            }
                                        } else {
                                            f11 = M13;
                                            float l7 = Utilities.l((wg9Var.o6 - ((f62 * 4.0f) + (Math.max(0, wg9Var.l6 - r3) * wg9Var.n6))) / 220.0f);
                                            float f66 = wg9Var.p6;
                                            if (wg9Var.u6) {
                                                f13 = S(l7, f52);
                                                f12 = 1.0f;
                                            } else {
                                                f12 = 1.0f;
                                                float f67 = 1.0f - l7;
                                                f13 = wr1.f(f67, f67, f67, 1.0f);
                                            }
                                            wg9Var.t6 = an.V1(f66, f12, f13);
                                            float l8 = f12 - Utilities.l(l7 / f);
                                            f14 = f12 - (l8 * l8);
                                        }
                                        z2 = f14 >= f12 || wg9Var.t6 != f12;
                                        if (z2) {
                                            canvas2.save();
                                            float f68 = f12;
                                            float f69 = f14;
                                            canvas2.translate(0.0f, Utilities.l((f68 - wg9Var.t6) / (f68 - wg9Var.p6)) * wg9Var.q6);
                                            float f70 = wg9Var.t6;
                                            canvas2.scale(f70, f70, (width4 / 2.0f) + f11, (width3 / 2.0f) + f63);
                                            if (f14 < f12) {
                                                float f71 = f11 + width4;
                                                int i32 = wg9Var.m6;
                                                if (i32 < 64) {
                                                    wg9Var.m6 = i32 + 1;
                                                    int i33 = i32 * 5;
                                                    fArr[i33] = f11;
                                                    fArr[i33 + 1] = f63;
                                                    fArr[i33 + 2] = f71;
                                                    fArr[i33 + 3] = f65;
                                                    fArr[i33 + 4] = f69;
                                                }
                                            }
                                        }
                                        if (z5) {
                                            f15 = 1.0f;
                                            f16 = 1.0f;
                                        } else {
                                            f15 = 1.0f;
                                            float l9 = 1.0f - Utilities.l(((f9 * 420.0f) - (Math.max(0.0f, Math.min(10.0f, ((f63 - wg9Var.n1) - f8) / width3)) * 12.0f)) / 300.0f);
                                            f16 = ((1.0f - ((l9 * l9) * l9)) * 0.18f) + 0.82f;
                                        }
                                        if (f16 != f15) {
                                            canvas2.save();
                                            canvas2.scale(f16, f16, (width4 / 2.0f) + f11, (width3 / 2.0f) + f63);
                                        }
                                        ArrayList arrayList4 = arrayList;
                                        byte b = wg9Var.J.a;
                                        arrayList = arrayList4;
                                        wg9 wg9Var3 = wg9Var;
                                        f52 = 1.2f;
                                        wg9Var3.I(canvas, i7, (TL_stars.TL_starGiftUnique) arrayList4.get(i7), f11 + an.M(4.0f), f63 + an.M(4.0f), width4 - an.M(8.0f), width3 - an.M(8.0f));
                                        wg9Var = wg9Var3;
                                        if (f16 != f15) {
                                            canvas.restore();
                                        }
                                        if (!z2) {
                                            canvas.restore();
                                        }
                                    }
                                    f14 = f12;
                                    if (f14 >= f12) {
                                    }
                                    if (z2) {
                                    }
                                    if (z5) {
                                    }
                                    if (f16 != f15) {
                                    }
                                    ArrayList arrayList42 = arrayList;
                                    byte b2 = wg9Var.J.a;
                                    arrayList = arrayList42;
                                    wg9 wg9Var32 = wg9Var;
                                    f52 = 1.2f;
                                    wg9Var32.I(canvas, i7, (TL_stars.TL_starGiftUnique) arrayList42.get(i7), f11 + an.M(4.0f), f63 + an.M(4.0f), width4 - an.M(8.0f), width3 - an.M(8.0f));
                                    wg9Var = wg9Var32;
                                    if (f16 != f15) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            i7++;
                            canvas2 = canvas;
                        }
                        for (i8 = 0; i8 < wg9Var.m6; i8++) {
                            int i34 = i8 * 5;
                            int i35 = (int) (fArr[i34 + 4] * 255.0f);
                            Paint paint3 = wg9Var.s6;
                            paint3.setAlpha(i35);
                            canvas.drawRect(fArr[i34], fArr[i34 + 1], fArr[i34 + 2], fArr[i34 + 3], paint3);
                        }
                        wg9Var.m6 = 0;
                        if (z5) {
                            canvas.restore();
                        }
                        canvas.restore();
                        if (i6 != 0) {
                            float M14 = an.M(12.0f);
                            Matrix matrix3 = wg9Var.G7;
                            matrix3.setScale(1.0f, M14);
                            RectF rectF10 = rectF3;
                            matrix3.postTranslate(0.0f, rectF10.top);
                            LinearGradient linearGradient4 = wg9Var.E7;
                            linearGradient4.setLocalMatrix(matrix3);
                            float f72 = rectF10.left;
                            float f73 = rectF10.top;
                            canvas.drawRect(f72, f73, rectF10.right, f73 + M14, wg9Var.F7);
                            matrix3.setScale(1.0f, -M14);
                            matrix3.postTranslate(0.0f, rectF10.bottom);
                            linearGradient4.setLocalMatrix(matrix3);
                            float f74 = rectF10.left;
                            float f75 = rectF10.bottom;
                            canvas.drawRect(f74, f75 - M14, rectF10.right, f75, wg9Var.F7);
                            canvas.restore();
                        }
                        canvas.restore();
                        if (i5 != 0) {
                            canvas.restore();
                            return;
                        }
                        return;
                    }
                    wg9Var.n6 = Math.min(45.0f, (250.0f - (f60 * 4.0f)) / Math.max(1, i31));
                    wg9Var.p6 = 0.7f;
                    wg9Var.q6 = an.M(7.0f);
                }
                wg9Var.invalidate();
                if (z) {
                }
                i7 = 0;
                while (true) {
                    fArr = wg9Var.r6;
                    if (i7 < size) {
                    }
                    i7++;
                    canvas2 = canvas;
                }
                while (i8 < wg9Var.m6) {
                }
                wg9Var.m6 = 0;
                if (z5) {
                }
                canvas.restore();
                if (i6 != 0) {
                }
                canvas.restore();
                if (i5 != 0) {
                }
            }
        }
        rectF3 = rectF5;
        canvas.restore();
        if (i6 != 0) {
        }
        canvas.restore();
        if (i5 != 0) {
        }
    }

    public final int N0() {
        ug9 ug9Var = this.n;
        if (ug9Var == null) {
            return -16777216;
        }
        if (this.s >= 1.0f || this.r == null) {
            return ug9Var.e;
        }
        float l = (l() / 2.0f) + m();
        float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + an.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + an.M(80.0f)) / an.M(160.0f));
        int i = this.r.e;
        int i2 = this.n.e;
        float B = uwb.B(l2, 2.0f, 3.0f, l2 * l2);
        double[] dArr = this.v3;
        fr2.k(i, dArr);
        double[] dArr2 = this.w3;
        fr2.k(i2, dArr2);
        double d = B;
        double[] dArr3 = this.x3;
        if (dArr3.length != 3) {
            no6.j("outResult must have a length of 3.");
            return 0;
        }
        double d2 = 1.0d - d;
        double d3 = (dArr2[0] * d) + (dArr[0] * d2);
        dArr3[0] = d3;
        double d4 = (dArr2[1] * d) + (dArr[1] * d2);
        dArr3[1] = d4;
        double d5 = (dArr2[2] * d) + (dArr[2] * d2);
        dArr3[2] = d5;
        return fr2.b(d3, d4, d5);
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        xg9 xg9Var = this.Y1;
        xg9Var.setColorFilter(m1);
        xg9Var.setAlpha(q28.d4);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        xg9Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            xg9Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        RectF rectF = this.Z5;
        rectF.set(f - an.M(2.0f), f5 - an.M(2.0f), f6 + an.M(2.0f), f7 + an.M(2.0f));
        canvas.saveLayer(rectF, null);
        xg9Var.draw(canvas);
        Paint paint = this.d2;
        paint.setStrokeWidth((0.065f * f3 * 2.0f) + f8);
        canvas.drawLine(f9, f10, f11, f12, paint);
        canvas.restore();
        Paint paint2 = this.E1;
        paint2.setColor(i);
        paint2.setStrokeWidth(f8);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(f9, f10, f11, f12, paint2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void O0() {
        this.c2.y(false);
        Bitmap bitmap = this.W2;
        if (bitmap != null) {
            bitmap.recycle();
            this.W2 = null;
        }
        qi9 qi9Var = this.e9;
        if (qi9Var != null) {
            qi9Var.y(false);
            this.e9 = null;
        }
        qi9 qi9Var2 = this.p8;
        if (qi9Var2 != null) {
            qi9Var2.y(false);
            this.p8 = null;
        }
        pn pnVar = this.o8;
        if (pnVar != null) {
            pnVar.o(this);
            this.o8 = null;
            this.q8 = 0L;
        }
        P0(this.J);
        P0(this.K);
        removeCallbacks(this.t9);
        kfb kfbVar = this.n2;
        if (kfbVar != null) {
            kfbVar.f();
        }
        VelocityTracker velocityTracker = this.o0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o0 = null;
        }
        VelocityTracker velocityTracker2 = this.q9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.q9 = null;
        }
        HashMap hashMap = this.N7;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((pn) it.next()).o(this);
        }
        for (Drawable drawable : this.N.values()) {
            if (drawable instanceof pn) {
                ((pn) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.O7;
        Iterator it2 = hashMap2.values().iterator();
        while (it2.hasNext()) {
            nn nnVar = ((vg9) it2.next()).a;
            if (nnVar != null) {
                nnVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.t1 == null || f4 <= 0.004f) {
            return;
        }
        float M = an.M(15.0f);
        TextPaint textPaint = this.D2;
        textPaint.setTextSize(M);
        textPaint.setColor(-1);
        textPaint.setAlpha((int) (f4 * 255.0f));
        canvas.drawText(this.t1, ((f + f3) - an.M(16.0f)) - textPaint.measureText(this.t1), f2 + an.M(5.0f), textPaint);
        textPaint.setAlpha(q28.d4);
    }

    public final void P0(tg9 tg9Var) {
        if (tg9Var != null) {
            pn pnVar = tg9Var.c;
            if (pnVar != null) {
                pnVar.o(this);
            }
            pn pnVar2 = tg9Var.d;
            if (pnVar2 != null && !this.N7.containsValue(pnVar2)) {
                tg9Var.d.o(this);
            }
            tg9Var.G = true;
            tf9 tf9Var = tg9Var.F;
            if (tf9Var != null) {
                tf9Var.e = true;
                q28.f(tf9Var.a).n(tf9Var, q28.a2);
                tg9Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        float f4;
        float f5;
        if (this.a9 != 0) {
            if (z) {
                float M = f2 - an.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.V8;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(an.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(q28.d4);
                float M2 = ((an.M(26.0f) + f) - an.M(10.0f)) + an.M(10.0f);
                float M3 = M + an.M(11.0f);
                float M4 = an.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float f7 = wr1.f(l, l, l, 1.0f);
                    if (f3 < 0.6f) {
                        float f8 = 1.0f - (f3 / 0.6f);
                        f5 = (1.0f - ((f8 * f8) * f8)) * 364.0f;
                    } else {
                        float l2 = Utilities.l((f3 - 0.6f) / 0.12f);
                        f5 = 364.0f - ((3.0f - (l2 * 2.0f)) * ((4.0f * l2) * l2));
                    }
                    f4 = f5;
                    f6 = f7;
                } else {
                    f4 = 0.0f;
                }
                float f9 = M3 - M4;
                RectF rectF = this.W8;
                rectF.set(M2 - M4, f9, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f9, M2, M + an.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, wr1.e(3.8f, (float) Math.cos(radians), M2), wr1.e(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, an.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    qi9 o1 = o1();
                    int M5 = an.M(28.0f);
                    float f10 = M5 / 2.0f;
                    int i = (int) (f2 - f10);
                    o1.setBounds((int) ((an.M(26.0f) + f) - f10), i, ((int) ((an.M(26.0f) + f) - f10)) + M5, M5 + i);
                    o1.draw(canvas3);
                } else {
                    int i2 = this.a9;
                    if (i2 == R.drawable.msg_download) {
                        qi9 p1 = p1();
                        int M6 = an.M(28.0f);
                        float f11 = M6 / 2.0f;
                        int i3 = (int) (f2 - f11);
                        p1.setBounds((int) ((an.M(26.0f) + f) - f11), i3, ((int) ((an.M(26.0f) + f) - f11)) + M6, M6 + i3);
                        p1.draw(canvas3);
                    } else {
                        o0(canvas3, i2 == R.drawable.msg_retry ? this.W1 : i2 == R.drawable.msg_copy ? this.O1 : this.X1, f + an.M(26.0f), f2, an.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            qi9 q1 = q1();
            int M7 = an.M(27.0f);
            float f12 = M7 / 2.0f;
            int i4 = (int) (f2 - f12);
            q1.setBounds((int) ((an.M(26.0f) + f) - f12), i4, ((int) ((an.M(26.0f) + f) - f12)) + M7, M7 + i4);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.G1;
        textPaint.setColor(-1);
        float f13 = this.w1;
        if (f13 <= 0.0f) {
            f13 = an.M(15.0f);
        }
        textPaint.setTextSize(f13);
        String str = this.Y8;
        float M8 = f + an.M(48.0f);
        float M10 = an.M(5.0f) + f2;
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - an.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + an.M(9.0f), (Paint) textPaint);
            return;
        }
        Canvas canvas4 = canvas2;
        if (!s0(str)) {
            canvas4.drawText(str, M8, M10, textPaint);
            return;
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        textPaint2.setColor(textPaint.getColor());
        canvas4.drawText(this.A2, M8, M10, textPaint);
        float measureText = textPaint.measureText(this.A2) + M8;
        canvas4.drawText(this.B2, measureText, M10, textPaint2);
        canvas4.drawText(this.C2, textPaint2.measureText(this.B2) + measureText, M10, textPaint);
    }

    public final void Q0() {
        int i = this.v9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.C9[i] = X0(i, currentAnimationTimeMillis);
            this.B9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.v9 = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x03e4, code lost:
    
        if (r1.e0 < (r1.e[0] - 1)) goto L197;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(Canvas canvas, int i, long j) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        float f7;
        float f8;
        float max;
        float f9;
        float f10;
        float height;
        int M;
        float f1;
        float f11;
        float f12;
        float f13;
        boolean z2;
        boolean z3;
        boolean z4;
        qi9 qi9Var;
        String sb;
        float f14;
        float M2;
        qi9 qi9Var2;
        float f15;
        String str;
        boolean z5 = this.k9 || (this.q1 != null && j < this.y1);
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (!this.k9 && z5 && this.R8 && (str = this.Y8) != null && !str.equals(this.q1)) {
            this.R8 = false;
            this.Q8 = currentAnimationTimeMillis;
        }
        boolean z6 = this.R8;
        if (z5) {
            if (!z6 && (this.Y8 == null || currentAnimationTimeMillis - this.Q8 >= 360)) {
                this.R8 = true;
                this.Q8 = currentAnimationTimeMillis;
                this.Y8 = this.q1;
                int i2 = this.r1;
                this.a9 = i2;
                this.t1 = this.s1;
                this.Z8 = false;
                this.b9 = currentAnimationTimeMillis;
                if (i2 == 0) {
                    qi9 q1 = q1();
                    q1.J(0, false, false);
                    q1.start();
                } else if (n()) {
                    qi9 o1 = o1();
                    o1.J(0, false, false);
                    o1.start();
                } else if (this.a9 == R.drawable.msg_download) {
                    qi9 p1 = p1();
                    p1.J(0, false, false);
                    p1.start();
                }
            }
        } else if (z6) {
            this.R8 = false;
            this.Q8 = currentAnimationTimeMillis;
        }
        String str2 = this.Y8;
        if (str2 == null) {
            return;
        }
        float f16 = (currentAnimationTimeMillis - this.Q8) / 1000.0f;
        if (this.R8) {
            boolean z7 = str2.indexOf(10) >= 0 || r1(this.Y8) + ((float) an.M(66.0f)) >= ((float) (i - an.M(32.0f)));
            if (f16 >= 0.5f) {
                f4 = 1.0f;
                f15 = 2.0f;
                f = 0.0f;
            } else {
                f15 = 2.0f;
                f = 0.0f;
                f4 = (float) g1(f16, z7 ? 0.75d : 0.6d, 0.42d);
            }
            f2 = f15;
        } else {
            f = 0.0f;
            if (!this.Z8) {
                if (f16 >= 0.36f) {
                    this.Y8 = null;
                    return;
                }
                float f17 = f16 / 0.36f;
                float f18 = f17;
                int i3 = 0;
                float f19 = 1.0f;
                f2 = 2.0f;
                float f20 = 0.0f;
                while (i3 < 12) {
                    float f21 = (f20 + f19) / 2.0f;
                    float f22 = 1.0f - f21;
                    float f23 = f22 * 3.0f;
                    if (w50.y(f21, f21, f21, (f23 * f21 * f21 * 0.9f) + uwb.C(f23, f22, f21, 0.5f)) < f17) {
                        f20 = f21;
                    } else {
                        f19 = f21;
                    }
                    i3++;
                    f18 = f21;
                }
                f3 = 3.0f;
                f4 = 1.0f - (((f18 * f18) * f18) + (((((1.0f - f18) * 3.0f) * f18) * f18) * 0.5f));
                if (!this.R8 || f4 > f) {
                    invalidate();
                }
                boolean z8 = this.Y8.indexOf(10) < 0;
                float M3 = an.M(!z8 ? 14.0f : 15.0f);
                TextPaint textPaint = this.G1;
                textPaint.setTextSize(M3);
                float r1 = r1(this.Y8);
                if (this.t1 == null) {
                    float M4 = an.M(15.0f);
                    TextPaint textPaint2 = this.D2;
                    textPaint2.setTextSize(M4);
                    f5 = textPaint2.measureText(this.t1) + an.M(16.0f);
                } else {
                    f5 = f;
                }
                float min = Math.min(i - an.M(32.0f), an.M(66.0f) + r1 + f5);
                float M5 = an.M(!z8 ? 56.0f : 44.0f);
                float M6 = (min - an.M(66.0f)) - f5;
                this.w1 = textPaint.getTextSize() * ((r1 > M6 || r1 <= f) ? 1.0f : Math.max(0.8f, M6 / r1));
                z = f4 >= f;
                if (z) {
                    f6 = f;
                    f7 = f6;
                } else {
                    f6 = Utilities.l(f16 / 0.14f);
                    f7 = f;
                }
                float max2 = Math.max(f4, f7);
                if (z) {
                    f8 = 0.8f;
                    max = (Math.max(f7, max2 - 1.0f) + Math.min(1.0f, max2 / 0.55f)) * M5;
                } else {
                    max = M5;
                    f8 = 0.8f;
                }
                if (z) {
                    float f24 = min - max;
                    if (max2 <= 1.0f) {
                        max2 = f1(0.15f, 1.0f, max2);
                    }
                    f9 = (f24 * max2) + max;
                } else {
                    f9 = an.V1(min, M5, f6 * f6);
                }
                float f25 = !z ? wr1.f(f6, f6, f6, 1.0f) : 1.0f;
                if (max < 0.5f) {
                    float f26 = i / f2;
                    if (this.j1 > 0.001f) {
                        f10 = 0.15f;
                        height = a1() - (Utilities.l(this.j1) * b1());
                        M = an.M(12.0f);
                    } else {
                        f10 = 0.15f;
                        height = ((getHeight() - this.z3) - an.M(40.0f)) - an.M(20.0f);
                        M = an.M(14.0f);
                    }
                    float f27 = this.k9 ? this.j9 : (height - M) - (M5 / f2);
                    float f28 = f9 / f2;
                    float f29 = max / f2;
                    RectF rectF = this.P8;
                    rectF.set(f26 - f28, f27 - f29, f26 + f28, f27 + f29);
                    float min2 = Math.min(f29, an.M(24.0f));
                    this.I1.rewind();
                    this.I1.addRoundRect(rectF, min2, min2, Path.Direction.CW);
                    this.X8 = 352321535;
                    this.E6 = true;
                    J(canvas, rectF, min2, f25);
                    this.X8 = 0;
                    this.E6 = false;
                    if (z) {
                        f1 = 1.0f - Utilities.l(f16 / 0.05f);
                        f11 = 1.0f;
                    } else {
                        float f110 = f1(0.2f, 0.95f, f4);
                        f1 = f1(0.08f, 0.5f, f4);
                        f11 = f110;
                    }
                    if (f1 <= 0.004f) {
                        return;
                    }
                    if (this.R8) {
                        f13 = (currentAnimationTimeMillis - this.b9) / 1000.0f;
                        f12 = Utilities.l((f16 - f10) / 0.23f);
                    } else {
                        f12 = 1.0f;
                        f13 = -1.0f;
                    }
                    float B = uwb.B(f12, f2, f3, f1 * f12 * f12);
                    if (this.R8 && f12 < 1.0f) {
                        invalidate();
                    }
                    int i4 = this.a9;
                    boolean z9 = i4 == R.drawable.msg_recent || (i4 == R.drawable.msg_retry && s0(this.Y8));
                    float z10 = this.R8 ? jl4.z(1.0f, f11, 0.35f, 1.0f) : cz6.y(f9, min, 1.0f, 0.05f);
                    canvas.save();
                    canvas.clipPath(this.I1);
                    canvas.scale(z10, z10, f26, f27);
                    if (i() && ((this.W4 || this.e2) && canvas.isHardwareAccelerated())) {
                        if (this.f9 == null) {
                            this.f9 = sx1.d("toastContent");
                        }
                        if ((this.a9 != 0 || (qi9Var2 = this.c9) == null || qi9Var2.e0 >= qi9Var2.e[0] - 1) && (!n() || (qi9Var = this.d9) == null || qi9Var.e0 >= qi9Var.e[0] - 1)) {
                            qi9 qi9Var3 = this.e9;
                            if (qi9Var3 == null || this.a9 != R.drawable.msg_download) {
                                z2 = true;
                                z3 = false;
                            } else {
                                z3 = false;
                                z2 = true;
                            }
                            z4 = z3;
                            if ((z9 || f13 < 0.0f || f13 >= f8) && !z4) {
                                z2 = z3;
                            }
                            if (z4) {
                                invalidate();
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.Y8);
                            sb2.append(this.a9);
                            int i5 = (int) min;
                            sb2.append(i5);
                            sb2.append((int) this.w1);
                            sb = sb2.toString();
                            if (z2 && sb.equals(this.h9) && k00.p(this.f9)) {
                                f14 = M5;
                            } else {
                                this.h9 = sb;
                                f14 = M5;
                                Q(0.0f, f14 / 2.0f, f13, k00.c(i5, (int) M5, this.f9), z9);
                                k00.m(this.f9);
                            }
                            M2 = (1.0f - f11) * an.M(5.0f);
                            if (Math.abs(M2 - this.g9) > 0.25f) {
                                this.g9 = M2;
                                Object obj = this.f9;
                                if (M2 <= 0.3f) {
                                    M2 = 0.0f;
                                }
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                k00.x(obj, M2);
                            }
                            k00.u(this.f9, f1);
                            float f30 = f14 / 2.0f;
                            canvas.translate(f26 - (min / 2.0f), f27 - f30);
                            k00.j(canvas, this.f9);
                            P(0.0f, f30, min, B, canvas);
                        } else {
                            z2 = true;
                            z3 = false;
                        }
                        z4 = z2;
                        if (z9) {
                        }
                        z2 = z3;
                        if (z4) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(this.Y8);
                        sb22.append(this.a9);
                        int i52 = (int) min;
                        sb22.append(i52);
                        sb22.append((int) this.w1);
                        sb = sb22.toString();
                        if (z2) {
                        }
                        this.h9 = sb;
                        f14 = M5;
                        Q(0.0f, f14 / 2.0f, f13, k00.c(i52, (int) M5, this.f9), z9);
                        k00.m(this.f9);
                        M2 = (1.0f - f11) * an.M(5.0f);
                        if (Math.abs(M2 - this.g9) > 0.25f) {
                        }
                        k00.u(this.f9, f1);
                        float f302 = f14 / 2.0f;
                        canvas.translate(f26 - (min / 2.0f), f27 - f302);
                        k00.j(canvas, this.f9);
                        P(0.0f, f302, min, B, canvas);
                    } else {
                        canvas.saveLayerAlpha(rectF, (int) (f1 * 255.0f));
                        float f31 = f26 - (min / 2.0f);
                        Q(f31, f27, f13, canvas, z9);
                        canvas.restore();
                        P(f31, f27, min, B, canvas);
                    }
                    canvas.restore();
                    return;
                }
                return;
            }
            if (f16 >= 0.14f) {
                this.Y8 = null;
                this.Z8 = false;
                return;
            } else {
                f2 = 2.0f;
                f4 = -1.0f;
            }
        }
        f3 = 3.0f;
        if (!this.R8) {
        }
        invalidate();
        if (this.Y8.indexOf(10) < 0) {
        }
        float M32 = an.M(!z8 ? 14.0f : 15.0f);
        TextPaint textPaint3 = this.G1;
        textPaint3.setTextSize(M32);
        float r12 = r1(this.Y8);
        if (this.t1 == null) {
        }
        float min3 = Math.min(i - an.M(32.0f), an.M(66.0f) + r12 + f5);
        float M52 = an.M(!z8 ? 56.0f : 44.0f);
        float M62 = (min3 - an.M(66.0f)) - f5;
        this.w1 = textPaint3.getTextSize() * ((r12 > M62 || r12 <= f) ? 1.0f : Math.max(0.8f, M62 / r12));
        if (f4 >= f) {
        }
        if (z) {
        }
        float max22 = Math.max(f4, f7);
        if (z) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (max < 0.5f) {
        }
    }

    public final void R0() {
        float f = this.i0;
        if (f == 0.0f && this.j0 == 0.0f) {
            return;
        }
        this.m0 = f;
        this.n0 = this.j0;
        this.d0 = AnimationUtils.currentAnimationTimeMillis();
        this.b0 = true;
    }

    public final void S0() {
        int i = this.Z7;
        if (i < 0 || this.b8 >= this.a8) {
            return;
        }
        this.c8 = j1(i);
        this.b8 = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    public final float T(float f) {
        if (this.U4 >= 1.0f) {
            return 1.0f;
        }
        return an.V1(this.X4 ? 0.85f : 0.92f, 1.0f, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r11 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap T0() {
        RLottieNative rLottieNative;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f = this.j1;
            this.j1 = 0.0f;
            int min = Math.min(height, (int) (width * 1.92f));
            int max = (int) Math.max(0.0f, Math.min(height - min, ((l() / 2.0f) + m()) - (min / 2.0f)));
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, min, config);
                if (this.W2 == null) {
                    qi9 qi9Var = this.c2;
                    if (qi9Var.b > 0) {
                        try {
                            rLottieNative = RLottieNative.b(an.z2(null, R.raw.plane_logo_plain), null, null, null);
                            if (rLottieNative != null) {
                                try {
                                    Bitmap createBitmap2 = Bitmap.createBitmap(qi9Var.b, qi9Var.c, config);
                                    rLottieNative.c(Math.min(33, rLottieNative.a[0] - 1), createBitmap2, true);
                                    this.W2 = createBitmap2;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        lk4.g(th, true);
                                    } finally {
                                        if (rLottieNative != null) {
                                            rLottieNative.d();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            rLottieNative = null;
                        }
                    }
                }
                Canvas canvas = new Canvas(createBitmap);
                canvas.translate(0.0f, -max);
                System.currentTimeMillis();
                z(canvas, width, height);
                this.Y2 = true;
                A(canvas, width);
                this.Y2 = false;
                canvas.setBitmap(null);
                this.j1 = f;
                return createBitmap;
            } catch (OutOfMemoryError unused) {
                this.j1 = f;
            }
        }
        return null;
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.N;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = o24.g(str);
            if (drawable == null) {
                drawable = o24.g(str.replace("️", ""));
            }
            if (drawable != null) {
                hashMap.put(str, drawable);
            }
        }
        return drawable;
    }

    public final void U0(String str) {
        if (this.z0) {
            this.y2 = this.P0.c() + an.M(2.0f) + an.M(12.0f) + an.M(8.0f) + an.M(11.0f);
            this.z0 = false;
            this.E0 = false;
            this.x2 = this.F0 * this.K0 > 0.001f;
            this.v2 = AnimationUtils.currentAnimationTimeMillis();
            this.G0 = this.F0;
            this.H0 = 0.0f;
            this.I0 = System.currentTimeMillis();
            ff9 ff9Var = this.x0;
            if (ff9Var != null) {
                i1(ff9Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.y0 = null;
            zk8 zk8Var = this.c;
            if (zk8Var != null) {
                zk8Var.L(0);
            }
        }
    }

    public final Bitmap V(pn pnVar) {
        Bitmap m;
        gn gnVar = pnVar.k;
        if (gnVar != null) {
            qi9 x = gnVar.x();
            if (x != null) {
                if (!this.Y2) {
                    x.R(0L);
                }
                if (x.q()) {
                    if (x.U != null) {
                        return x.U;
                    }
                    if (x.V != null) {
                        return x.V;
                    }
                    return null;
                }
            } else {
                fo l = gnVar.l();
                if (l != null) {
                    if (!this.Y2) {
                        l.D(System.currentTimeMillis());
                    }
                    if (l.s()) {
                        return l.m();
                    }
                } else if (gnVar.B() && gnVar.D() && (m = gnVar.m()) != null && !m.isRecycled()) {
                    return m;
                }
            }
        }
        return null;
    }

    public final float V0() {
        if (this.k1 < 0.5f) {
            return 1.0f;
        }
        return Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.N2) / 420.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tg9 W() {
        long j;
        tg9 tg9Var = new tg9();
        ArrayList arrayList = this.M;
        if (!arrayList.isEmpty()) {
            tg9Var.a = (byte) 1;
            tg9Var.b = new Drawable[arrayList.size()];
            tg9Var.w = new long[arrayList.size()];
            tg9Var.x = new boolean[arrayList.size()];
            long[] jArr = new long[arrayList.size()];
            tg9Var.y = jArr;
            if (this.W4) {
                Arrays.fill(jArr, 1L);
            }
            for (int i = 0; i < tg9Var.b.length; i++) {
                String str = (String) arrayList.get(i);
                tg9Var.b[i] = U(str);
                if (str.startsWith("c:")) {
                    try {
                        j = Long.parseLong(str.substring(2));
                    } catch (NumberFormatException unused) {
                    }
                    long[] jArr2 = tg9Var.w;
                    if (j > 0) {
                        j = (-1) - (str.hashCode() & 4294967295L);
                    }
                    jArr2[i] = j;
                    tg9Var.x[i] = sf9.d(tg9Var.b[i]);
                }
                j = 0;
                long[] jArr22 = tg9Var.w;
                if (j > 0) {
                }
                jArr22[i] = j;
                tg9Var.x[i] = sf9.d(tg9Var.b[i]);
            }
        }
        return tg9Var;
    }

    public final void X(tg9 tg9Var) {
        TLRPC.Document document;
        if (tg9Var == null || tg9Var.G || tg9Var.a != 2 || tg9Var.F != null || (document = tg9Var.A) == null) {
            return;
        }
        tg9Var.F = new tf9(this.b, document, tg9Var.B, an.M(48.0f), new de5((Object) this, (Object) tg9Var, (byte) 29));
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.D9[i]) * ((float) Math.exp((-(j - this.A9[i])) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = inf.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.W3 != null && this.X3 == bitmap && f == this.Y3 && f2 == this.Z3 && f3 == this.a4) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.X3 = bitmap;
        this.Y3 = f;
        this.Z3 = f2;
        this.a4 = f3;
        Bitmap bitmap2 = this.W3;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.W3.getHeight() != bitmap.getHeight()) {
            this.W3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.W3.eraseColor(0);
        Canvas canvas = new Canvas(this.W3);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = an.O(f);
        float O2 = an.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.b4);
        return true;
    }

    public final void Y0(ug9 ug9Var, float f, float f2) {
        if (ug9Var != null) {
            this.f7 = W0(ug9Var.c);
        }
        if (this.k2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = ug9Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = ug9Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.u0++;
        i0();
        invalidate();
    }

    public final void Z(tg9 tg9Var) {
        pn pnVar;
        gn gnVar;
        if (tg9Var == null || tg9Var.e != null || (pnVar = tg9Var.c) == null) {
            return;
        }
        tf9 tf9Var = tg9Var.F;
        if ((tf9Var == null || tf9Var.h) && (gnVar = pnVar.k) != null && gnVar.B() && gnVar.D()) {
            int M = an.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            tg9Var.c.setBounds(0, 0, M, M);
            tg9Var.c.setColorFilter(null);
            tg9Var.c.setAlpha(q28.d4);
            gnVar.l1 = 1.0f;
            tg9Var.c.draw(canvas);
            E0(tg9Var, createBitmap);
        }
    }

    public final String a0() {
        String M0 = oo6.M0(2131746043, null);
        if (!M0.equals(this.z2)) {
            this.z2 = M0;
            Matcher matcher = Pattern.compile("\\d+").matcher(M0);
            if (matcher.find()) {
                this.A2 = M0.substring(0, matcher.start());
                this.B2 = matcher.group();
                this.C2 = M0.substring(matcher.end());
            } else {
                this.A2 = M0;
                this.C2 = "";
                this.B2 = "";
            }
        }
        return this.z2;
    }

    public final float a1() {
        return (getHeight() - this.z3) - an.M(10.0f);
    }

    public final float b(double d) {
        float f = this.E4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float max = Math.max(an.M(160.0f), a1() - ((((l() + (an.M(51.0f) + this.y3)) + an.M(24.0f)) + an.M(11.0f)) + an.M(13.0f)));
        if (this.l1 == 2 && this.B1) {
            ArrayList arrayList = this.z1;
            if (arrayList.size() <= 3) {
                max = Math.min(max, arrayList.isEmpty() ? an.M(286.0f) : an.M(8.0f) + (((getWidth() - (an.M(10.0f) << 1)) - an.M(8.0f)) / 3.0f));
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.U2;
        if (f < 0.0f || this.j1 < 0.01f) {
            this.U2 = max;
        } else if (f != max) {
            long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.V2));
            float f2 = this.U2;
            float z = jl4.z(1.0f, (float) Math.exp((-min) / 140.0f), max - f2, f2);
            this.U2 = z;
            if (Math.abs(max - z) < 0.5f) {
                this.U2 = max;
            } else {
                invalidate();
            }
        }
        this.V2 = currentAnimationTimeMillis;
        return this.U2;
    }

    public final void c() {
        ug9 ug9Var;
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.j2 && !this.M.isEmpty() && (ug9Var = this.n) != null && (ug9Var.a != 0 || this.J.a == 2)) {
            this.X7 = AnimationUtils.currentAnimationTimeMillis();
            this.U7 = -1;
            this.S7 = 0.0f;
            setSceneFromCard(t(this.Q7));
        }
        setPattern(W());
        if (!this.k2) {
            this.v0 = AnimationUtils.currentAnimationTimeMillis();
        }
        B0();
    }

    public final float c1(float f, float f2, int i, int i2) {
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        if (!this.D3) {
            return 0.0f;
        }
        float f8 = i;
        float f9 = f - (f8 / 2.0f);
        float f10 = this.M3;
        float f11 = i2;
        float f12 = f2 - (f11 / 2.0f);
        float f13 = (this.N3 * f12) + (f9 * f10);
        float abs = ((Math.abs(this.N3) * f11) + (Math.abs(f10) * f8)) / 2.0f;
        float f14 = 1.0f;
        float max = Math.max(1.0f, abs);
        float[] fArr = inf.b;
        float f15 = fArr[19] / 100.0f;
        if (f15 > 0.0f) {
            float f16 = this.N3;
            float max2 = ((f12 * this.M3) + (f9 * (-f16))) / Math.max(1.0f, ((Math.abs(this.M3) * f11) + (Math.abs(f16) * f8)) / 2.0f);
            f13 -= ((f15 * f8) * max2) * max2;
        }
        float f17 = (f13 - this.B3) / this.C3;
        float f18 = fArr[20] / 100.0f;
        if (f18 > 0.0f) {
            f17 += (((((float) Math.asin(cz6.y(f13, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.B3 / max) * 1.5707964f))) / ((this.C3 / max) * 1.5707964f)) - f17) * f18;
            f3 = dd9.d(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, r4))), (f18 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.s4 = f17;
        float f19 = this.J3;
        this.t4 = f19 * f3;
        float f20 = fArr[34] / 100.0f;
        int i4 = (f17 > 4.0f ? 1 : (f17 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f17 < -4.0f) && f20 <= 0.0f) {
            this.q4 = 0.0f;
            return 0.0f;
        }
        float f21 = fArr[32];
        float f22 = f17 / fArr[29];
        tg9 tg9Var = this.J;
        if (tg9Var != null && tg9Var.a == 1) {
            f14 = 0.7f;
        }
        float f23 = f3 * f14;
        if (f22 > 4.0f || f22 < -4.0f) {
            f4 = 0.0f;
            f5 = f23;
            f6 = 4.0f;
            i3 = i4;
            f7 = 0.0f;
        } else {
            float abs2 = Math.abs(f22);
            f4 = 0.0f;
            f5 = f23;
            f6 = 4.0f;
            i3 = i4;
            f7 = f19 * f23 * ((float) Math.exp(Math.pow(abs2, f21) * (-0.5d)));
        }
        this.q4 = f7;
        float exp = (fArr[28] / 100.0f) * ((i3 > 0 || f17 < -4.0f) ? f4 : (float) Math.exp(Math.pow(Math.abs(f17), f21) * (-0.5d)));
        if (f20 > f4) {
            float f24 = f17 - fArr[33];
            if (f24 < f6 && f24 > -4.0f) {
                exp += f20 * ((float) Math.exp(Math.pow(Math.abs(f24), f21) * (-0.5d)));
            }
        }
        return this.J3 * f5 * exp;
    }

    public final void d(int i) {
        this.j2 = true;
        boolean z = this.J.a != 0;
        this.M.clear();
        this.S7 = 0.0f;
        this.Q7 = i;
        ug9 ug9Var = this.n;
        if (ug9Var == null || ug9Var.a != 0 || ug9Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new tg9());
        }
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        this.j2 = false;
    }

    public final void d1(int i, String str, String str2) {
        long currentTimeMillis = 0 - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            postDelayed(new ug6((Object) this, i, (Object) str, (Object) str2, (byte) 22), currentTimeMillis);
            return;
        }
        this.r1 = i;
        this.q1 = str;
        this.s1 = str2;
        this.y1 = System.currentTimeMillis() + (str2 != null ? 4000 : 2800);
        invalidate();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        int i2 = -1;
        if (z && x51.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = x51.h;
                if (i3 >= iArr.length) {
                    break;
                }
                if (iArr[i3] == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 < 0) {
            i2 = J9;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            d(i2);
            return;
        }
        this.j2 = true;
        this.Q7 = i2;
        ug9 ug9Var = this.n;
        if (ug9Var == null || ug9Var.a != 0 || ug9Var.f != i2) {
            setSceneFromCard(t(i2));
        }
        this.S7 = 0.0f;
        ArrayList arrayList2 = this.M;
        arrayList2.clear();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
            if (arrayList2.size() >= 6) {
                break;
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
                String m = cz6.m(j, "c:");
                HashMap hashMap = this.N;
                if (!hashMap.containsKey(m)) {
                    pn m2 = pn.m(this.b, j, null, 2);
                    m2.b(this);
                    hashMap.put(m, m2);
                }
                if (!arrayList2.contains(m)) {
                    arrayList2.add(m);
                }
            } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = (TLRPC.TL_reactionEmoji) reaction;
                if (!TextUtils.isEmpty(tL_reactionEmoji.emoticon)) {
                    String str = tL_reactionEmoji.emoticon;
                    String replace = (str == null || str.startsWith("c:")) ? str : str.replace("️", "");
                    this.h2.put(replace, str);
                    if (!arrayList2.contains(replace)) {
                        arrayList2.add(replace);
                    }
                }
            }
        }
        c();
        this.j2 = false;
    }

    public final void e0(int[] iArr, int i) {
        iArr[0] = -7829368;
        iArr[1] = -11184811;
        iArr[2] = -13421773;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = ((TL_stars.TL_starGiftUnique) this.z1.get(i)).attributes;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i2);
            i2++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
                iArr[0] = stargiftattributebackdrop.center_color | (-16777216);
                iArr[1] = stargiftattributebackdrop.edge_color | (-16777216);
                iArr[2] = stargiftattributebackdrop.pattern_color | (-16777216);
            }
        }
    }

    public final float f(float f, float f2, float f3) {
        float z = jl4.z(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.c3)), f);
        return Math.abs(f2 - z) < 0.002f ? f2 : z;
    }

    public final int f0() {
        int size = this.z1.size();
        if (!this.B1 || size <= 0 || size >= 3) {
            return 3;
        }
        return size;
    }

    public final pn g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.N7;
        pn pnVar = (pn) hashMap.get(valueOf);
        if (pnVar != null) {
            return pnVar;
        }
        pn l = pn.l(this.b, 24, document);
        l.b(this);
        hashMap.put(Long.valueOf(j), l);
        return l;
    }

    public String getCurrentLink() {
        String str;
        if (this.z0 && (str = this.e) != null && this.y0 != null) {
            return str;
        }
        if (this.x0 != null) {
            return this.d;
        }
        return null;
    }

    public ArrayList<TLRPC.Reaction> getPickedEmoji() {
        ArrayList<TLRPC.Reaction> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.M;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (str.startsWith("c:")) {
                try {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji.document_id = Long.parseLong(str.substring(2));
                    arrayList.add(tL_reactionCustomEmoji);
                } catch (NumberFormatException unused) {
                }
            } else {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                String str2 = (String) this.h2.get(str);
                if (str2 != null) {
                    str = str2;
                }
                tL_reactionEmoji.emoticon = str;
                arrayList.add(tL_reactionEmoji);
            }
        }
        return arrayList;
    }

    public int getThemeBackdropIndex() {
        ug9 ug9Var = this.n;
        if (ug9Var == null || ug9Var.a != 0) {
            return -1;
        }
        return ug9Var.f;
    }

    public TL_stars.TL_starGiftUnique getThemeGift() {
        int i;
        tg9 tg9Var = this.J;
        if (tg9Var.a != 2 || (i = tg9Var.q) < 0) {
            return null;
        }
        ArrayList arrayList = this.z1;
        if (i < arrayList.size()) {
            return (TL_stars.TL_starGiftUnique) arrayList.get(this.J.q);
        }
        return null;
    }

    public long getThemeGiftSavedId() {
        Long l;
        TL_stars.TL_starGiftUnique themeGift = getThemeGift();
        if (themeGift != null) {
            l = (Long) this.C1.get(Long.valueOf(themeGift.id));
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean h0() {
        return this.B1 && this.z1.isEmpty();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void i1(ff9 ff9Var) {
        gf9 gf9Var = this.w0;
        if (gf9Var.q != 2 || gf9Var.o >= 1.0f) {
            postDelayed(new eg9(this, ff9Var, (byte) 3), 40L);
        } else {
            gf9Var.m = ff9Var;
            invalidate();
        }
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            return (this.W4 || this.e2) && canvas.isHardwareAccelerated() && k00.p(this.M1);
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.Z7) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.b8 < this.a8) {
            float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r6) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1((currentAnimationTimeMillis - r4) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.b8 > 900) {
            this.Z7 = -1;
            return 1.0f;
        }
        float f = this.c8;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return an.V1(1.07f, 1.0f, this.H2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.Y8 == null) {
            this.y1 = 0L;
            return;
        }
        this.y1 = 0L;
        if (this.R8) {
            this.R8 = false;
            this.Q8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.Z8 = true;
        invalidate();
    }

    public final vg9 l1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        Long valueOf = Long.valueOf(tL_starGiftUnique.id);
        HashMap hashMap = this.O7;
        vg9 vg9Var = (vg9) hashMap.get(valueOf);
        if (vg9Var == null) {
            vg9Var = new vg9();
            ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
            int size = arrayList.size();
            TLRPC.Document document = null;
            int i = 0;
            while (i < size) {
                TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
                i++;
                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                    document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                }
            }
            if (document != null) {
                nn nnVar = new nn(an.M(28.0f), this);
                vg9Var.a = nnVar;
                nnVar.i(document, false);
                vg9Var.a.a();
                vg9Var.b = document.id;
            }
            hashMap.put(Long.valueOf(tL_starGiftUnique.id), vg9Var);
        }
        return vg9Var;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.O2, this.H2)) * an.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - an.M(15.0f));
        return an.V1(max, Math.max(an.M(51.0f) + this.y3, Math.min(max, (((a1() - b1()) - an.M(13.0f)) - (an.M(35.0f) * Math.max(this.O2, this.H2))) - l())), this.j1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.i7;
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) sparseArray.get(i);
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        if (sparseArray.size() > 96) {
            sparseArray.clear();
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        sparseArray.put(i, porterDuffColorFilter2);
        return porterDuffColorFilter2;
    }

    public final boolean n() {
        String str;
        return (this.a9 != R.drawable.msg_retry || (str = this.Y8) == null || s0(str)) ? false : true;
    }

    public final boolean n0(float f, float f2) {
        if (this.t1 == null || !this.R8) {
            return false;
        }
        RectF rectF = this.P8;
        if (rectF.isEmpty()) {
            return false;
        }
        float f3 = rectF.right;
        float M = an.M(15.0f);
        TextPaint textPaint = this.D2;
        textPaint.setTextSize(M);
        float measureText = (f3 - textPaint.measureText(this.t1)) - an.M(28.0f);
        float M2 = rectF.top - an.M(6.0f);
        float M3 = rectF.right + an.M(6.0f);
        float M4 = rectF.bottom + an.M(6.0f);
        RectF rectF2 = this.u1;
        rectF2.set(measureText, M2, M3, M4);
        return rectF2.contains(f, f2);
    }

    public final float o() {
        return l() + m() + an.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final qi9 o1() {
        if (this.d9 == null) {
            qi9 qi9Var = new qi9(R.raw.contact_check, an.M(28.0f), an.M(28.0f));
            this.d9 = qi9Var;
            qi9Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.d9.G(0);
            this.d9.N(this);
            this.d9.F(true);
        }
        return this.d9;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K0();
        int i = this.C6;
        SparseIntArray sparseIntArray = this.B6;
        if (i != 1) {
            sparseIntArray.clear();
            this.C6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = x51.b;
            if (i2 >= iArr.length) {
                break;
            }
            ug9 ug9Var = new ug9();
            int i3 = iArr[i2] | (-16777216);
            ug9Var.b = i3;
            ug9Var.c = x51.c[i2] | (-16777216);
            ug9Var.h = Z0(i3);
            if (sparseIntArray.indexOfKey(ug9Var.b) < 0) {
                sparseIntArray.put(ug9Var.b, u(ug9Var));
            }
            i2++;
        }
        q28.f(this.b).b(this.o2, q28.M3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.R6 = sensorManager;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(9) : null;
        if (defaultSensor != null) {
            this.R6.registerListener(this.S6, defaultSensor, 1);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.b).n(this.o2, q28.M3);
        removeCallbacks(this.p2);
        SensorManager sensorManager = this.R6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.S6);
        }
        this.P6 = false;
        this.v9 = -1;
        Arrays.fill(this.B9, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09cc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        long j;
        float f6;
        float f7;
        float f8;
        int i2;
        int i3;
        zk8 zk8Var;
        float f9;
        float f10;
        float V1;
        float f11;
        float f12;
        float V12;
        zk8 zk8Var2;
        float f13;
        wg9 wg9Var;
        float f14;
        float f15;
        boolean z;
        int i4;
        long j2;
        boolean z2;
        long j3;
        float f16;
        float g1;
        wg9 wg9Var2 = this;
        wg9Var2.M2 = true;
        float f17 = 1.0f;
        float f18 = wg9Var2.G2 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f19 = wg9Var2.J2;
        if (f18 != f19) {
            if (f18 == 1.0f && f19 == 0.0f && wg9Var2.H2 <= 0.001f) {
                wg9Var2.r5 = true;
                wg9Var2.q5 = null;
            } else if (f18 == 0.0f && wg9Var2.H2 >= 0.999f) {
                wg9Var2.r5 = false;
            }
            wg9Var2.J2 = f18;
            wg9Var2.I2 = wg9Var2.H2;
            wg9Var2.K2 = currentAnimationTimeMillis;
        }
        if (wg9Var2.H2 != f18) {
            float l = Utilities.l((currentAnimationTimeMillis - wg9Var2.K2) / 300.0f);
            float C = l < 0.5f ? uwb.C(l, 4.0f, l, l) : 1.0f - (((float) Math.pow((l * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
            if (l < 1.0f) {
                f18 = an.V1(wg9Var2.I2, f18, C);
            }
            wg9Var2.H2 = f18;
            if (f18 <= 0.0f) {
                wg9Var2.r5 = false;
            }
            wg9Var2.invalidate();
        }
        float f20 = wg9Var2.O0 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        float f21 = wg9Var2.Q2;
        if (f21 < 0.0f) {
            wg9Var2.Q2 = f20;
            wg9Var2.O2 = f20;
        } else {
            if (f20 != f21) {
                wg9Var2.Q2 = f20;
                wg9Var2.P2 = wg9Var2.O2;
                wg9Var2.R2 = currentAnimationTimeMillis2;
            }
            if (wg9Var2.O2 != f20) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - wg9Var2.R2) / 320.0f);
                float C2 = l2 < 0.5f ? uwb.C(l2, 4.0f, l2, l2) : 1.0f - (((float) Math.pow((l2 * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
                if (l2 < 1.0f) {
                    f20 = an.V1(wg9Var2.P2, f20, C2);
                }
                wg9Var2.O2 = f20;
                wg9Var2.invalidate();
            }
        }
        wg9Var2.a3 = !wg9Var2.W4 && wg9Var2.Z2 == 0 && !wg9Var2.Y2 && wg9Var2.e2;
        long currentTimeMillis = System.currentTimeMillis();
        int width = wg9Var2.getWidth();
        int height = wg9Var2.getHeight();
        float min = wg9Var2.b3 == 0 ? 1.0f : Math.min(3.0f, (currentTimeMillis - r4) / 16.667f);
        wg9Var2.b3 = currentTimeMillis;
        wg9Var2.c3 = min;
        float f22 = wg9Var2.s;
        zk8 zk8Var3 = wg9Var2.c;
        if (f22 < 1.0f) {
            float min2 = Math.min(1.0f, (currentTimeMillis - wg9Var2.w) / 600.0f);
            wg9Var2.s = min2;
            if (f22 < 0.3f && min2 >= 0.3f && zk8Var3 != null) {
                wg9Var2.n.getClass();
                ((ig9) zk8Var3.b).h0();
            }
            if (wg9Var2.s >= 1.0f) {
                wg9Var2.r = null;
            }
        }
        long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
        OverScroller overScroller = wg9Var2.o9;
        if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
            wg9Var2.n1 = Math.max(0.0f, Math.min(wg9Var2.z0(), overScroller.getCurrY()));
        }
        float f23 = wg9Var2.k1;
        if (f23 != wg9Var2.B7) {
            if (f23 < 0.5f) {
                wg9Var2.h6 = currentAnimationTimeMillis3;
            } else if (wg9Var2.j1 < 0.35f) {
                wg9Var2.i6 = false;
            }
            if (f23 > 0.5f) {
                wg9Var2.N2 = currentAnimationTimeMillis3;
            }
            wg9Var2.B7 = f23;
            wg9Var2.A7 = wg9Var2.j1;
            wg9Var2.z7 = currentAnimationTimeMillis3;
        }
        float f24 = (currentAnimationTimeMillis3 - wg9Var2.z7) / 1000.0f;
        c93 c93Var = U9;
        if (f23 > 0.5f) {
            float V13 = an.V1(wg9Var2.A7, 1.0f, c93Var.getInterpolation(Utilities.l(f24 / 0.42f)));
            wg9Var2.j1 = V13;
            wg9Var2.C7 = Utilities.l(Utilities.l(V13) / 0.8f);
            f2 = 0.5f;
            f = 1000.0f;
            f3 = 0.17f;
        } else {
            f = 1000.0f;
            f2 = 0.5f;
            f3 = 0.17f;
            wg9Var2.C7 = Math.min(wg9Var2.C7, (float) Math.pow(1.0f - Utilities.l(f24 / 0.17f), 1.7000000476837158d));
            wg9Var2.j1 = an.V1(wg9Var2.A7, 0.0f, c93Var.getInterpolation(Utilities.l(f24 / 0.36f)));
        }
        wg9Var2.R7 = wg9Var2.f(wg9Var2.R7, wg9Var2.S7, 0.25f);
        ug9 ug9Var = wg9Var2.n;
        if (ug9Var != null && ug9Var.a == 0) {
            i = 0;
            while (i < x51.b.length) {
                if (x51.d(i) == wg9Var2.n.f) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -100;
        int i5 = wg9Var2.y8;
        if (i != i5) {
            float f25 = i == wg9Var2.z8 ? wg9Var2.B8 : 0.0f;
            wg9Var2.z8 = i5;
            wg9Var2.B8 = wg9Var2.A8;
            wg9Var2.y8 = i;
            wg9Var2.A8 = f25;
        }
        wg9Var2.A8 = wg9Var2.f(wg9Var2.A8, 1.0f, 0.2f);
        wg9Var2.B8 = wg9Var2.f(wg9Var2.B8, 0.0f, 0.2f);
        long currentAnimationTimeMillis4 = AnimationUtils.currentAnimationTimeMillis();
        float f26 = wg9Var2.p1;
        if (f26 != wg9Var2.G8) {
            wg9Var2.G8 = f26;
            wg9Var2.F8 = Math.max(wg9Var2.I8, wg9Var2.J8);
            wg9Var2.D8 = currentAnimationTimeMillis4;
        }
        float f27 = f3;
        float f28 = (currentAnimationTimeMillis4 - wg9Var2.D8) / f;
        if (wg9Var2.p1 > f2) {
            float f29 = wg9Var2.F8;
            if (f28 > 0.7f) {
                f4 = 1.0f;
                f5 = 0.2f;
            } else {
                f4 = 1.0f;
                f5 = 0.2f;
                f17 = ((1.0f - f29) * ((float) g1(f28, 0.78d, 0.3d))) + f29;
            }
            wg9Var2.I8 = f17;
            if (f28 > 0.7f) {
                j = currentAnimationTimeMillis4;
                g1 = f4;
            } else {
                j = currentAnimationTimeMillis4;
                g1 = ((f4 - f29) * ((float) g1(f28 - 0.02d, 0.8d, 0.34d))) + f29;
            }
            wg9Var2.J8 = g1;
        } else {
            f4 = 1.0f;
            f5 = 0.2f;
            j = currentAnimationTimeMillis4;
            float l3 = Utilities.l(f28 / 0.2f);
            float l4 = Utilities.l(f28 / f27);
            float f30 = wg9Var2.F8;
            wg9Var2.I8 = (1.0f - ((3.0f - (l4 * 2.0f)) * (l4 * l4))) * f30;
            wg9Var2.J8 = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f30;
        }
        float max = Math.max(0.004f, wg9Var2.c3 * 0.016667f);
        float f31 = wg9Var2.J8;
        wg9Var2.K8 = (f31 - wg9Var2.L8) / max;
        wg9Var2.L8 = f31;
        float max2 = Math.max(0.0f, Math.max(wg9Var2.I8, f31));
        wg9Var2.o1 = max2;
        if (wg9Var2.H8 > 0.001f && max2 <= 0.001f) {
            wg9Var2.E8 = j;
        }
        wg9Var2.H8 = max2;
        wg9Var2.m1 = wg9Var2.f(wg9Var2.m1, wg9Var2.l1, 0.25f);
        boolean z3 = wg9Var2.q1 != null && currentTimeMillis < wg9Var2.y1;
        wg9Var2.x1 = wg9Var2.f(wg9Var2.x1, z3 ? f4 : 0.0f, z3 ? f5 : wg9Var2.p1 > f2 ? 0.4f : 0.16f);
        float V14 = an.V1(wg9Var2.G0, wg9Var2.H0, f4 - ((float) Math.pow(r5 - Math.min(r5, (currentTimeMillis - wg9Var2.I0) / (wg9Var2.H0 > wg9Var2.G0 ? 340L : 380L)), 3.0d)));
        wg9Var2.F0 = V14;
        boolean z4 = wg9Var2.z0;
        if (z4 && V14 >= 0.999f) {
            wg9Var2.J0 = true;
        }
        if (z4) {
            if (wg9Var2.A0) {
                f16 = Utilities.l((wg9Var2.E0 ? 60000L : Math.max(0L, wg9Var2.D0 - currentTimeMillis)) / 60000.0f);
            } else {
                f16 = 1.0f;
            }
            wg9Var2.K0 = f16;
            if (wg9Var2.A0 && !wg9Var2.E0 && currentTimeMillis >= wg9Var2.D0) {
                wg9Var2.U0(oo6.M0(2131746044, null));
            }
        }
        wg9Var2.t1(true);
        long nanoTime = System.nanoTime();
        float min3 = wg9Var2.Q6 == 0 ? 0.016f : Math.min(0.1f, (nanoTime - r10) / 1.0E9f);
        wg9Var2.Q6 = nanoTime;
        if (wg9Var2.P6) {
            float exp = 1.0f - ((float) Math.exp((-min3) / 4.0f));
            float f32 = wg9Var2.N6;
            float f33 = wg9Var2.L6;
            float z5 = jl4.z(f33, f32, exp, f32);
            wg9Var2.N6 = z5;
            float f34 = wg9Var2.O6;
            wg9Var2.O6 = jl4.z(wg9Var2.M6, f34, exp, f34);
            f6 = 1.0f;
            f7 = cz6.y(-(f33 - z5), 4.9f, 1.0f, -1.0f);
            f8 = rw2.j(wg9Var2.M6, wg9Var2.O6, 4.9f, 1.0f, -1.0f);
        } else {
            f6 = 1.0f;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        float exp2 = f6 - ((float) Math.exp((-min3) / 0.08f));
        float f35 = wg9Var2.J6;
        wg9Var2.J6 = jl4.z(f7, f35, exp2, f35);
        float f36 = wg9Var2.K6;
        wg9Var2.K6 = jl4.z(f8, f36, exp2, f36);
        float[] fArr = inf.b;
        float f37 = fArr[0];
        wg9Var2.H6 = Math.round(r5 / r10) * (f37 > 0.0f ? f2 / f37 : 1.0f);
        float round = Math.round(wg9Var2.K6 * 40.0f) / 40.0f;
        wg9Var2.I6 = round;
        y2a.i = wg9Var2.H6 * fArr[0];
        y2a.j = (round * fArr[1]) / 100.0f;
        float f38 = wg9Var2.f6;
        tg9 tg9Var = wg9Var2.J;
        wg9Var2.f6 = wg9Var2.f(f38, (tg9Var == null || tg9Var.a == 0) ? 0.0f : 1.0f, 0.12f);
        if (k00.q()) {
            canvas.isHardwareAccelerated();
        }
        if (i() && ((wg9Var2.W4 || wg9Var2.e2) && canvas.isHardwareAccelerated())) {
            if (wg9Var2.L1 == null) {
                wg9Var2.L1 = sx1.d("qrBg");
                RenderNode d = sx1.d("qrBlur");
                wg9Var2.M1 = d;
                float O = an.O(17.6f) / 9.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                k00.x(d, O);
            }
            wg9Var2.z(k00.c(width, height, wg9Var2.L1), width, height);
            k00.m(wg9Var2.L1);
            if (wg9Var2.N1 != 1) {
                wg9Var2.N1 = 1;
                Object obj = wg9Var2.M1;
                float max3 = Math.max(f2, an.O(fArr[2]) / 9.0f);
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                k00.x(obj, max3);
            }
            Canvas c = k00.c((width + 8) / 9, (height + 8) / 9, wg9Var2.M1);
            c.scale(0.11111111f, 0.11111111f);
            k00.j(c, wg9Var2.L1);
            k00.m(wg9Var2.M1);
            k00.j(canvas, wg9Var2.L1);
        } else {
            wg9Var2.z(canvas, width, height);
        }
        wg9Var2.A(canvas, width);
        wg9Var2.V4 = wg9Var2.U4 < 1.0f ? Utilities.l(wg9Var2.Y4) : 1.0f;
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + wg9Var2.y3;
        RectF rectF = wg9Var2.k7;
        rectF.set(an.M(29.0f) - an.M(20.0f), currentActionBarHeight - an.M(20.0f), an.M(20.0f) + an.M(29.0f), an.M(20.0f) + currentActionBarHeight);
        float T = wg9Var2.T(wg9Var2.V4);
        canvas.save();
        canvas.scale(T, T, rectF.centerX(), rectF.centerY());
        wg9Var2.J(canvas, rectF, an.M(20.0f), 1.0f);
        wg9Var2.M(canvas, 3, rectF, false);
        yf0 yf0Var = wg9Var2.b2;
        yf0Var.a(-1);
        canvas.save();
        dd9.m(an.M(24.0f), 2.0f, currentActionBarHeight, rectF.centerX() - (an.M(24.0f) / 2.0f), canvas);
        yf0Var.draw(canvas);
        canvas.restore();
        canvas.restore();
        if (wg9Var2.p7) {
            i2 = width;
            i3 = height;
            zk8Var = zk8Var3;
            f9 = 14.0f;
        } else {
            float M = an.M(14.0f);
            Paint paint = wg9Var2.Z1;
            paint.setTextSize(M);
            float M2 = an.M(6.0f) + an.M(20.0f) + an.M(12.0f);
            f9 = 14.0f;
            String str = wg9Var2.a2;
            RectF rectF2 = wg9Var2.n7;
            rectF2.set((wg9Var2.getWidth() - an.M(9.0f)) - ((paint.measureText(str) + M2) + an.M(14.0f)), currentActionBarHeight - an.M(20.0f), wg9Var2.getWidth() - an.M(9.0f), an.M(20.0f) + currentActionBarHeight);
            canvas.save();
            canvas.scale(T, T, rectF2.centerX(), rectF2.centerY());
            wg9Var2.J(canvas, rectF2, an.M(20.0f), 1.0f);
            wg9Var2.M(canvas, 5, rectF2, false);
            zk8Var = zk8Var3;
            i2 = width;
            i3 = height;
            wg9Var2.o0(canvas, wg9Var2.S1, rectF2.left + an.M(12.0f) + an.M(10.0f), currentActionBarHeight, an.M(20.0f), 1.0f);
            paint.setColor(-1);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.drawText(str, rectF2.left + an.M(12.0f) + an.M(20.0f) + an.M(6.0f), rw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, currentActionBarHeight), paint);
            canvas.restore();
        }
        float l5 = 1.0f - Utilities.l(wg9Var2.j1 * 2.2f);
        long currentAnimationTimeMillis5 = AnimationUtils.currentAnimationTimeMillis();
        boolean z6 = wg9Var2.p1 > 0.5f;
        if (z6 != wg9Var2.q7) {
            wg9Var2.q7 = z6;
            wg9Var2.s7 = wg9Var2.r7;
            wg9Var2.t7 = currentAnimationTimeMillis5;
        }
        float l6 = Utilities.l((currentAnimationTimeMillis5 - wg9Var2.t7) / 220.0f);
        float f39 = wg9Var2.s7;
        if (z6) {
            V1 = an.V1(f39, 0.0f, l6 * l6);
            f10 = 1.0f;
        } else {
            f10 = 1.0f;
            V1 = an.V1(f39, 1.0f, Math.min(1.0f, S(l6, 0.6f)));
        }
        wg9Var2.r7 = V1;
        if (l6 < f10) {
            wg9Var2.invalidate();
        }
        float l7 = Utilities.l(Utilities.l(wg9Var2.r7) * 2.0f);
        float V15 = an.V1(0.6f, f10, wg9Var2.r7);
        boolean z7 = z6 || (wg9Var2.z0 && wg9Var2.A0);
        if (z7 != wg9Var2.u7) {
            wg9Var2.u7 = z7;
            wg9Var2.w7 = wg9Var2.v7;
            wg9Var2.x7 = currentAnimationTimeMillis5;
        }
        int i6 = i2;
        float l8 = Utilities.l((currentAnimationTimeMillis5 - wg9Var2.x7) / 220.0f);
        float f40 = wg9Var2.w7;
        if (z7) {
            V12 = an.V1(f40, 0.0f, l8 * l8);
            f11 = 0.6f;
            f12 = 1.0f;
        } else {
            f11 = 0.6f;
            f12 = 1.0f;
            V12 = an.V1(f40, 1.0f, Math.min(1.0f, S(l8, 0.6f)));
        }
        wg9Var2.v7 = V12;
        if (l8 < f12) {
            wg9Var2.invalidate();
        }
        float V16 = an.V1(f11, f12, wg9Var2.v7);
        float min4 = Math.min(l5, Utilities.l(Utilities.l(wg9Var2.v7) * 2.0f));
        boolean z8 = wg9Var2.j1 <= 0.001f;
        if (min4 > 0.0f || l5 > 0.0f || z8) {
            float height2 = (wg9Var2.getHeight() - wg9Var2.z3) - an.M(40.0f);
            int width2 = wg9Var2.getWidth();
            int M3 = an.M(20.0f);
            float M4 = an.M(42.0f) - M3;
            float f41 = M3;
            float f42 = height2 - f41;
            float M5 = an.M(42.0f) + M3;
            boolean z9 = z8;
            float f43 = height2 + f41;
            zk8Var2 = zk8Var;
            RectF rectF3 = wg9Var2.l7;
            rectF3.set(M4, f42, M5, f43);
            float z10 = cz6.z(42.0f, width2, M3);
            float h = wr1.h(42.0f, width2, M3);
            RectF rectF4 = wg9Var2.m7;
            rectF4.set(z10, f42, h, f43);
            float f44 = width2 / 2.0f;
            RectF rectF5 = wg9Var2.o7;
            rectF5.set(f44 - an.M(72.0f), height2 - an.M(20.0f), f44 + an.M(72.0f), an.M(20.0f) + height2);
            float T2 = wg9Var2.T(wg9Var2.V4) * an.V1(0.6f, 1.0f, l5);
            if (min4 > 0.0f) {
                canvas.save();
                float f45 = T2 * V16;
                canvas.scale(f45, f45, rectF3.centerX(), height2);
                wg9Var2.J(canvas, rectF3, an.M(20.0f), min4);
                wg9Var2.M(canvas, 4, rectF3, false);
                f13 = height2;
                wg9Var2.o0(canvas, wg9Var2.Q1, rectF3.centerX(), f13, an.M(22.0f), min4);
                canvas.restore();
                canvas.save();
                float f46 = T2 * V15;
                canvas.scale(f46, f46, rectF4.centerX(), f13);
                wg9Var2.J(canvas, rectF4, an.M(20.0f), min4);
                wg9Var2.M(canvas, 11, rectF4, false);
                wg9Var2.o0(canvas, wg9Var2.R1, rectF4.centerX(), f13, an.M(24.0f), min4);
                canvas.restore();
            } else {
                f13 = height2;
            }
            if (z9 && l7 > 0.0f && wg9Var2.a) {
                float T3 = wg9Var2.T(wg9Var2.V4) * V15;
                canvas.save();
                canvas.scale(T3, T3, rectF5.centerX(), rectF5.centerY());
                wg9Var2.J(canvas, rectF5, an.M(20.0f), l7);
                float width3 = rectF5.width() / 3.0f;
                canvas.save();
                wg9Var2.I1.rewind();
                wg9Var2.I1.addRoundRect(rectF5, an.M(20.0f), an.M(20.0f), Path.Direction.CW);
                canvas.clipPath(wg9Var2.I1);
                int i7 = 0;
                while (i7 < 3) {
                    float f47 = rectF5.left;
                    float f48 = (i7 * width3) + f47;
                    float f49 = rectF5.top;
                    int i8 = i7 + 1;
                    float f50 = (i8 * width3) + f47;
                    float f51 = rectF5.bottom;
                    RectF rectF6 = wg9Var2.g7;
                    rectF6.set(f48, f49, f50, f51);
                    wg9Var2.M(canvas, i7 + 6, rectF6, false);
                    i7 = i8;
                }
                canvas.restore();
                int i9 = 0;
                while (i9 < 3) {
                    float f52 = l7;
                    wg9Var2.o0(canvas, wg9Var2.j7[i9], uwb.f(i9, 0.5f, width3, rectF5.left), f13, an.M(i9 == 1 ? 24.5f : 22.0f), f52);
                    i9++;
                    l7 = f52;
                    wg9Var2 = wg9Var2;
                }
                wg9Var = wg9Var2;
                canvas.restore();
            } else {
                wg9Var = wg9Var2;
            }
        } else {
            wg9Var = wg9Var2;
            zk8Var2 = zk8Var;
        }
        if (wg9Var.o1 > 0.001f) {
            K(canvas);
            i4 = i6;
        } else {
            if (wg9Var.E8 != 0) {
                float currentAnimationTimeMillis6 = (AnimationUtils.currentAnimationTimeMillis() - wg9Var.E8) / f;
                if (currentAnimationTimeMillis6 <= 0.45f) {
                    f14 = ((float) Math.sin((currentAnimationTimeMillis6 * 6.283185307179586d) / 0.17000000178813934d)) * ((float) Math.exp((-currentAnimationTimeMillis6) / 0.11f)) * 0.07f;
                    float T4 = wg9Var.T(wg9Var.U4 >= 1.0f ? Utilities.l(wg9Var.Y4) : 1.0f) * j(wg9Var.r2, 0.06f, 0.02f);
                    if (wg9Var.v2 > 0 || wg9Var.z0) {
                        f15 = 1.0f;
                    } else {
                        float currentAnimationTimeMillis7 = (AnimationUtils.currentAnimationTimeMillis() - wg9Var.v2) / 180.0f;
                        f15 = 1.0f;
                        if (currentAnimationTimeMillis7 < 1.0f) {
                            T4 *= (((float) Math.sin(currentAnimationTimeMillis7 * 3.141592653589793d)) * 0.04f) + 1.0f;
                            wg9Var.invalidate();
                        }
                    }
                    z = f14 == 0.0f || T4 != f15;
                    if (z) {
                        canvas.save();
                        float f53 = ((f14 * 0.5f) + f15) * T4;
                        float f54 = (f15 - f14) * T4;
                        RectF rectF7 = wg9Var.N5;
                        canvas.scale(f53, f54, rectF7.centerX(), rectF7.centerY());
                    }
                    i4 = i6;
                    wg9Var.B(canvas, i4);
                    if (z) {
                        canvas.restore();
                    }
                }
            }
            f14 = 0.0f;
            float T42 = wg9Var.T(wg9Var.U4 >= 1.0f ? Utilities.l(wg9Var.Y4) : 1.0f) * j(wg9Var.r2, 0.06f, 0.02f);
            if (wg9Var.v2 > 0) {
            }
            f15 = 1.0f;
            if (f14 == 0.0f) {
            }
            if (z) {
            }
            i4 = i6;
            wg9Var.B(canvas, i4);
            if (z) {
            }
        }
        wg9Var.N(canvas, i4, i3);
        long currentAnimationTimeMillis8 = AnimationUtils.currentAnimationTimeMillis();
        if (wg9Var.i9 == 0 && wg9Var.R8 && wg9Var.Y8 != null && wg9Var.k1 == 0.0f && wg9Var.j1 > 0.001f) {
            RectF rectF8 = wg9Var.P8;
            if (!rectF8.isEmpty()) {
                wg9Var.i9 = currentAnimationTimeMillis8;
                wg9Var.j9 = rectF8.centerY();
                wg9Var.q1 = null;
                j2 = 0;
                wg9Var.y1 = 0L;
                if (wg9Var.i9 == j2) {
                    float f55 = (currentAnimationTimeMillis8 - r4) / 140.0f;
                    if (f55 >= 1.0f) {
                        z2 = false;
                        j3 = 0;
                    } else if (wg9Var.Y8 == null) {
                        j3 = 0;
                        z2 = false;
                    } else {
                        wg9Var.invalidate();
                        float f56 = i4;
                        canvas.saveLayerAlpha(0.0f, 0.0f, f56, i3, (int) ((1.0f - f55) * 255.0f));
                        float f57 = 1.0f - (f55 * 0.08f);
                        canvas.scale(f57, f57, f56 / 2.0f, wg9Var.j9);
                        wg9Var.k9 = true;
                        wg9Var.R(canvas, i4, currentTimeMillis);
                        wg9Var.k9 = false;
                        canvas.restore();
                    }
                    wg9Var.i9 = j3;
                    wg9Var.R8 = z2;
                    wg9Var.Y8 = null;
                } else {
                    wg9Var.R(canvas, i4, currentTimeMillis);
                }
                if (zk8Var2 != null) {
                    ig9 ig9Var = (ig9) zk8Var2.b;
                    boolean z11 = wg9Var.j1 > 0.01f && wg9Var.C7 > 0.004f && wg9Var.l1 == 1;
                    float M6 = ((1.0f - wg9Var.C7) * an.M(f9)) + (wg9Var.a1() - wg9Var.b1()) + an.M(8.0f);
                    float f58 = wg9Var.C7;
                    RectF rectF9 = wg9Var.M7;
                    RectF rectF10 = wg9Var.D7;
                    boolean z12 = z11 && !rectF10.equals(rectF9);
                    ug9 ug9Var2 = wg9Var.n;
                    int i10 = ug9Var2 != null ? ug9Var2.b : 0;
                    boolean z13 = z11 && i10 != wg9Var.L7;
                    if (z11 != wg9Var.K7 || z12 || z13 || (z11 && (Math.abs(M6 - wg9Var.I7) > 0.5f || Math.abs(f58 - wg9Var.J7) > 0.01f))) {
                        wg9Var.L7 = i10;
                        rectF9.set(rectF10);
                        wg9Var.K7 = z11;
                        wg9Var.I7 = M6;
                        wg9Var.J7 = f58;
                        ig9Var.o0(M6, f58, z11);
                        wg9Var.getWidth();
                        wg9Var.a1();
                        float f59 = rectF10.left;
                        float f60 = rectF10.top;
                        float f61 = rectF10.right;
                        float f62 = rectF10.bottom;
                        float min5 = Math.min(rectF10.height() / 2.0f, an.Y1(Utilities.l(wg9Var.j1), an.M(20.0f), an.M(28.17f)));
                        ig9Var.n = f59;
                        ig9Var.r = f60;
                        ig9Var.s = f61;
                        ig9Var.w = f62;
                        ig9Var.x = min5;
                        if (ig9Var.h != null) {
                            float min6 = Math.min(r1.getHeight(), ig9Var.w - (ig9Var.h.getTranslationY() + ig9Var.h.getTop()));
                            j54 j54Var = ig9Var.y;
                            if (j54Var != null) {
                                j54Var.K = min6;
                            }
                            ig9Var.O = min6;
                            if (j54Var != null) {
                                j54Var.b0 = ig9Var.s - j54Var.getLeft();
                            }
                            nf9 nf9Var = ig9Var.d0;
                            if (nf9Var != null) {
                                nf9Var.invalidate();
                            }
                            ig9Var.h.invalidateOutline();
                        }
                        j54 j54Var2 = ig9Var.y;
                        if (j54Var2 != null) {
                            j54Var2.invalidateOutline();
                        }
                    }
                }
                wg9Var.invalidate();
                wg9Var.a3 = false;
                if (wg9Var.W4) {
                    wg9Var.Z2++;
                    return;
                }
                return;
            }
        }
        j2 = 0;
        if (wg9Var.i9 == j2) {
        }
        if (zk8Var2 != null) {
        }
        wg9Var.invalidate();
        wg9Var.a3 = false;
        if (wg9Var.W4) {
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = an.m;
        View view = this;
        int i6 = 0;
        while (true) {
            top = view.getTop() + i6;
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            i6 = top - view.getScrollY();
        }
        this.y3 = Math.max(Math.max(0, i5 - top), (an.M(20.0f) + an.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.z3 = w50.d(20.0f, an.M(22.0f), Math.max(0, an.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = an.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.E3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.E3.getHeight() != ceil2) {
                this.E3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.F3 = new int[ceil * ceil2];
            }
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:379:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0816  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        int i;
        int width;
        boolean z2;
        float f2;
        ug9 ug9Var;
        boolean z3;
        mg9 mg9Var;
        VelocityTracker velocityTracker;
        RippleDrawable rippleDrawable;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getActionMasked() == 0) {
            this.v1 = n0(x, y);
        }
        boolean z4 = this.v1;
        zk8 zk8Var = this.c;
        if (z4) {
            if (motionEvent.getActionMasked() == 1) {
                this.v1 = false;
                if (n0(x, y)) {
                    this.y1 = 0L;
                    invalidate();
                    if (zk8Var != null) {
                        ((ig9) zk8Var.b).presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                        return true;
                    }
                }
            } else if (motionEvent.getActionMasked() == 3) {
                this.v1 = false;
                return true;
            }
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.z1;
        RectF rectF = this.d8;
        RectF rectF2 = this.m7;
        RectF rectF3 = this.l7;
        RectF rectF4 = this.N5;
        RectF rectF5 = this.k7;
        RectF[] rectFArr = this.C8;
        RectF rectF6 = this.n7;
        RectF rectF7 = this.o7;
        OverScroller overScroller = this.o9;
        pg9 pg9Var = this.t9;
        RectF rectF8 = this.y7;
        if (actionMasked != 0) {
            ViewConfiguration viewConfiguration = this.p9;
            if (actionMasked == 1) {
                removeCallbacks(pg9Var);
                Q0();
                S0();
                if (this.V) {
                    this.V = false;
                    if (this.W) {
                        this.o0.addMovement(motionEvent);
                        this.o0.computeCurrentVelocity(1000);
                        float xVelocity = this.o0.getXVelocity();
                        float yVelocity = this.o0.getYVelocity();
                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                        float M = an.M(1.0f) * 2600.0f;
                        if (hypot > M) {
                            float f3 = M / hypot;
                            xVelocity *= f3;
                            yVelocity *= f3;
                        }
                        this.e0 = this.R;
                        this.f0 = this.S;
                        this.g0 = xVelocity;
                        this.h0 = yVelocity;
                        this.c0 = AnimationUtils.currentAnimationTimeMillis();
                        this.a0 = true;
                        R0();
                        return true;
                    }
                    R0();
                }
                if (this.s9 && (velocityTracker = this.q9) != null) {
                    velocityTracker.addMovement(motionEvent);
                    this.q9.computeCurrentVelocity(1000, viewConfiguration.getScaledMaximumFlingVelocity());
                    float yVelocity2 = this.q9.getYVelocity();
                    int z0 = (int) z0();
                    if (Math.abs(yVelocity2) > viewConfiguration.getScaledMinimumFlingVelocity() && z0 > 0) {
                        overScroller.fling(0, Math.round(this.n1), 0, Math.round(-yVelocity2), 0, 0, 0, z0);
                        invalidate();
                    }
                }
                if (!this.s9 && !this.r9 && Math.hypot(x - this.l9, y - this.m9) < an.M(10.0f)) {
                    if (this.p7 || !m0(x, y, rectF6)) {
                        if (this.o1 <= 0.5f) {
                            if (m0(x, y, rectF5)) {
                                if (this.j1 > 0.5f) {
                                    this.k1 = 0.0f;
                                    return true;
                                }
                                if (zk8Var != null) {
                                    ((ig9) zk8Var.b).finishFragment();
                                    return true;
                                }
                            } else if (!this.O0 || !m0(x, y, rectF4)) {
                                if (this.j1 > 0.5f) {
                                    if (y < rectF8.top) {
                                        z2 = true;
                                        f2 = 0.0f;
                                    } else if (y > rectF8.bottom) {
                                        f2 = 0.0f;
                                        z2 = true;
                                    } else if (this.l1 == 1) {
                                        int i2 = 0;
                                        while (true) {
                                            ArrayList arrayList2 = this.M;
                                            if (i2 >= arrayList2.size()) {
                                                break;
                                            }
                                            if (this.H7[i2].contains(x, y)) {
                                                arrayList2.remove(i2);
                                                c();
                                                i0();
                                                return true;
                                            }
                                            i2++;
                                        }
                                    } else {
                                        getWidth();
                                        float M2 = (this.n1 + y) - (an.M(4.0f) + rectF8.top);
                                        if (M2 >= 0.0f) {
                                            float M3 = x - (rectF8.left + an.M(4.0f));
                                            float width2 = rectF8.width() - an.M(8.0f);
                                            if (M3 >= 0.0f && M3 < width2) {
                                                int i3 = this.l1;
                                                if (i3 == 2) {
                                                    if (!h0()) {
                                                        float f4 = width2 / 3.0f;
                                                        float f0 = width2 / f0();
                                                        if (M2 >= 0.0f) {
                                                            int f02 = (f0() * ((int) ((M2 - 0.0f) / f4))) + ((int) (M3 / f0));
                                                            if (f02 >= 0 && f02 < arrayList.size()) {
                                                                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                                                this.W7 = currentAnimationTimeMillis;
                                                                tg9 tg9Var = this.J;
                                                                if (tg9Var.a == 2 && tg9Var.q == f02) {
                                                                    this.X7 = currentAnimationTimeMillis;
                                                                    this.U7 = -1;
                                                                    this.S7 = 0.0f;
                                                                    setSceneFromCard(t(this.Q7));
                                                                    setPattern(W());
                                                                    B0();
                                                                    return true;
                                                                }
                                                                int i4 = this.P7;
                                                                if (i4 >= 0 && i4 != f02 && this.S7 > 0.5f) {
                                                                    this.U7 = i4;
                                                                    this.X7 = currentAnimationTimeMillis;
                                                                }
                                                                this.P7 = f02;
                                                                this.R7 = 0.0f;
                                                                this.S7 = 1.0f;
                                                                I0(getWidth() / 2.0f, (l() / 2.0f) + m(), f02);
                                                                B0();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (rectF.contains(x, y)) {
                                                        i0();
                                                        if (zk8Var != null) {
                                                            ((ig9) zk8Var.b).m0();
                                                            return true;
                                                        }
                                                    }
                                                } else if (i3 == 0) {
                                                    float f5 = width2 / 6.0f;
                                                    int i5 = (((int) (M2 / f5)) * 6) + ((int) (M3 / f5));
                                                    if (i5 >= 0 && i5 < x51.b.length) {
                                                        int d = x51.d(i5);
                                                        int i6 = J9;
                                                        if (d != i6 || (ug9Var = this.n) == null || ug9Var.a != 0 || ug9Var.f != i6 || this.J.a != 0) {
                                                            int d2 = x51.d(i5);
                                                            this.Q7 = d2;
                                                            boolean z5 = this.J.a == 2;
                                                            if (z5) {
                                                                this.X7 = AnimationUtils.currentAnimationTimeMillis();
                                                                this.U7 = -1;
                                                                this.S7 = 0.0f;
                                                            }
                                                            setSceneFromCard(t(d2));
                                                            if (z5) {
                                                                setPattern(W());
                                                            }
                                                            B0();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    this.k1 = f2;
                                    return z2;
                                }
                                if (this.a && m0(x, y, rectF7)) {
                                    int max = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    if (this.p1 <= 0.0f && this.o1 <= 0.05f) {
                                        F0(max);
                                        return true;
                                    }
                                    this.p1 = 0.0f;
                                    i0();
                                    postDelayed(new ng9(this, max, (byte) 2), 200L);
                                    return true;
                                }
                                if (this.u7 || !m0(x, y, rectF3)) {
                                    if (!this.u7 && m0(x, y, rectF2) && zk8Var != null) {
                                        ((ig9) zk8Var.b).p0();
                                        return true;
                                    }
                                } else if (zk8Var != null) {
                                    ((ig9) zk8Var.b).q0(getCurrentLink());
                                    return true;
                                }
                            } else if (this.O0) {
                                if (this.z0) {
                                    this.B0 = this.A0;
                                    this.p1 = 1.0f;
                                    l0();
                                    i0();
                                    return true;
                                }
                                this.z0 = true;
                                this.v2 = 0L;
                                this.A0 = true;
                                this.E0 = true;
                                this.D0 = System.currentTimeMillis() + 60000;
                                this.G0 = this.F0;
                                this.H0 = 1.0f;
                                this.I0 = System.currentTimeMillis();
                                this.J0 = false;
                                this.h1 = true;
                                this.r2 = AnimationUtils.currentAnimationTimeMillis();
                                this.t2 = System.currentTimeMillis() + 340;
                                this.e = null;
                                this.y0 = null;
                                this.E2 = null;
                                t1(false);
                                d1(R.drawable.msg_recent, a0(), null);
                                i0();
                                if (zk8Var != null) {
                                    zk8Var.L(1);
                                    return true;
                                }
                            }
                            return true;
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= 3) {
                                this.p1 = 0.0f;
                                if (rectF7.contains(x, y)) {
                                    int max2 = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    i0();
                                    postDelayed(new ng9(this, max2, (byte) 1), 200L);
                                    return true;
                                }
                            } else if (rectFArr[i7].contains(x, y)) {
                                this.p1 = 0.0f;
                                if (i7 == 0) {
                                    if (this.A0) {
                                        this.E0 = true;
                                        this.D0 = System.currentTimeMillis() + 60000;
                                    }
                                    this.F2 = -1;
                                    if (zk8Var == null || (mg9Var = ((ig9) zk8Var.b).e) == null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        mg9Var.n(true, mg9Var.d == 1);
                                    }
                                    t1(z3);
                                    if (this.A0) {
                                        d1(R.drawable.msg_recent, a0(), null);
                                    } else {
                                        d1(R.drawable.msg_retry, oo6.M0(2131746041, null), null);
                                    }
                                    i0();
                                    return true;
                                }
                                if (i7 != 1) {
                                    U0(oo6.M0(2131746042, null));
                                    return true;
                                }
                                boolean z6 = this.A0;
                                this.A0 = !z6;
                                if (z6) {
                                    this.E0 = false;
                                } else {
                                    this.E0 = true;
                                    this.D0 = System.currentTimeMillis() + 60000;
                                }
                                this.F2 = -1;
                                t1(true);
                                d1(R.drawable.msg_recent, this.A0 ? a0() : oo6.M0(2131746040, null), null);
                                if (zk8Var != null) {
                                    zk8Var.L(this.A0 ? 1 : 2);
                                    return true;
                                }
                            } else {
                                i7++;
                            }
                        }
                    } else {
                        if (this.j1 > 0.001f) {
                            this.k1 = 0.0f;
                            invalidate();
                            return true;
                        }
                        if (zk8Var != null) {
                            ig9 ig9Var = (ig9) zk8Var.b;
                            if (ig9Var.getParentActivity() != null) {
                                if (ig9Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                    ig9Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                    return true;
                                }
                                ig9Var.n0();
                                return true;
                            }
                        }
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                removeCallbacks(pg9Var);
                Q0();
                S0();
                if (this.V) {
                    this.V = false;
                    R0();
                    return true;
                }
            } else if (this.V) {
                this.o0.addMovement(motionEvent);
                float f6 = x - this.l9;
                float f7 = y - this.m9;
                if (!this.W && Math.hypot(f6, f7) > an.M(8.0f)) {
                    this.W = true;
                }
                if (this.W) {
                    this.R = this.T + f6;
                    this.S = this.U + f7;
                    this.i0 = (getWidth() * 0.32f * ((float) Math.tanh((f6 / Math.max(1.0f, r4)) * 2.5f))) + this.k0;
                    this.j0 = (0.32f * getHeight() * ((float) Math.tanh((f7 / Math.max(1.0f, r2)) * 2.5f))) + this.l0;
                    return true;
                }
            } else {
                int i8 = this.v9;
                if (i8 >= 0 && (rippleDrawable = this.u9[i8]) != null) {
                    rippleDrawable.setHotspot(x, y);
                }
                if (this.v9 >= 0 && Math.hypot(x - this.l9, y - this.m9) > an.M(10.0f)) {
                    Q0();
                }
                if (Math.hypot(x - this.l9, y - this.m9) > an.M(10.0f)) {
                    S0();
                }
                VelocityTracker velocityTracker2 = this.q9;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (!this.s9 && this.j1 > 0.5f) {
                    float f8 = this.m9;
                    if (f8 > rectF8.top && Math.abs(y - f8) > viewConfiguration.getScaledTouchSlop()) {
                        this.s9 = true;
                        removeCallbacks(pg9Var);
                        this.m9 = y;
                        this.n9 = this.n1;
                    }
                }
                if (this.s9) {
                    this.n1 = Math.max(0.0f, Math.min(z0(), this.n9 - (y - this.m9)));
                    return true;
                }
            }
        } else {
            boolean isFinished = overScroller.isFinished();
            this.r9 = !isFinished;
            if (!isFinished) {
                overScroller.forceFinished(true);
                invalidate();
            }
            this.l9 = x;
            this.m9 = y;
            this.n9 = this.n1;
            this.s9 = false;
            VelocityTracker velocityTracker3 = this.q9;
            if (velocityTracker3 == null) {
                this.q9 = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            this.q9.addMovement(motionEvent);
            if (this.j1 < 0.5f && this.o1 < 0.5f) {
                float width3 = getWidth() * 0.745f;
                float width4 = (getWidth() - width3) / 2.0f;
                float m = m();
                if ((x <= width4 || x >= width4 + width3 || y <= m || y >= l() + m) && ((!this.O0 || !m0(x, y, rectF4)) && !m0(x, y, rectF5) && ((this.u7 || (!m0(x, y, rectF3) && !m0(x, y, rectF2))) && !m0(x, y, rectF6) && !m0(x, y, rectF7)))) {
                    z = true;
                    this.V = z;
                    if (this.j1 > 0.5f && this.l1 == 2) {
                        int f03 = f0();
                        float M4 = x - (rectF8.left + an.M(4.0f));
                        float M5 = ((this.n1 + y) - (an.M(4.0f) + rectF8.top)) - 0.0f;
                        width = (M4 >= 0.0f || M5 < 0.0f || h0()) ? -1 : ((int) (M4 / ((rectF8.width() - an.M(8.0f)) / f03))) + (((int) (M5 / ((rectF8.width() - an.M(8.0f)) / 3.0f))) * f03);
                        if (width >= 0 && width < arrayList.size()) {
                            this.T7 = width;
                            this.V7 = AnimationUtils.currentAnimationTimeMillis();
                        }
                    }
                    if (this.j1 > 0.5f || this.l1 != 0 || y <= rectF8.top) {
                        f = 0.0f;
                    } else {
                        float M6 = x - (rectF8.left + an.M(4.0f));
                        float M7 = (this.n1 + y) - (an.M(4.0f) + rectF8.top);
                        float width5 = (rectF8.width() - an.M(8.0f)) / 6.0f;
                        f = 0.0f;
                        int i9 = (M6 < 0.0f || M7 < 0.0f || M6 >= 6.0f * width5) ? -1 : ((int) (M6 / width5)) + (((int) (M7 / width5)) * 6);
                        if (i9 >= 0 && i9 < x51.b.length) {
                            this.Z7 = i9;
                            this.a8 = AnimationUtils.currentAnimationTimeMillis();
                            invalidate();
                        }
                    }
                    this.W = false;
                    if (this.V) {
                        this.a0 = false;
                        this.b0 = false;
                        this.T = this.R;
                        this.U = this.S;
                        this.k0 = this.i0;
                        this.l0 = this.j0;
                        VelocityTracker velocityTracker4 = this.o0;
                        if (velocityTracker4 == null) {
                            this.o0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker4.clear();
                        }
                        this.o0.addMovement(motionEvent);
                    }
                    removeCallbacks(pg9Var);
                    if (this.o1 > 0.5f) {
                        for (int i10 = 0; i10 < 3; i10++) {
                            rectFArr[i10].contains(x, y);
                        }
                    }
                    Q0();
                    if (this.o1 <= 0.5f) {
                        if (this.p7 || !m0(x, y, rectF6)) {
                            for (int i11 = 0; i11 < 3; i11++) {
                                if (rectFArr[i11].contains(x, y)) {
                                    i = i11;
                                    break;
                                }
                            }
                            i = -1;
                            if (i >= 0) {
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                long[] jArr = this.B9;
                                this.D9[i] = jArr[i] != 0 ? this.C9[i] * ((float) Math.exp((-(currentAnimationTimeMillis2 - r6)) / 180.0f)) : f;
                                jArr[i] = 0;
                                this.y9[i] = x;
                                this.z9[i] = y;
                                this.A9[i] = currentAnimationTimeMillis2;
                                this.v9 = i;
                                invalidate();
                                return true;
                            }
                        }
                        i = 5;
                        if (i >= 0) {
                        }
                    } else {
                        if (m0(x, y, rectF5)) {
                            i = 3;
                        } else {
                            if (this.p7 || !m0(x, y, rectF6)) {
                                if (this.O0 && m0(x, y, rectF4)) {
                                    i = 9;
                                } else {
                                    if (this.j1 < 0.5f) {
                                        if (!this.u7 && m0(x, y, rectF3)) {
                                            i = 4;
                                        } else if (!this.u7 && m0(x, y, rectF2)) {
                                            i = 11;
                                        } else if (this.a && m0(x, y, rectF7)) {
                                            i = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f)))) + 6;
                                        }
                                    }
                                    if (this.j1 > 0.5f && this.l1 == 2 && h0() && m0(x, y, rectF)) {
                                        i = 10;
                                    }
                                    i = -1;
                                }
                            }
                            i = 5;
                        }
                        if (i >= 0) {
                        }
                    }
                }
            }
            z = false;
            this.V = z;
            if (this.j1 > 0.5f) {
                int f032 = f0();
                float M42 = x - (rectF8.left + an.M(4.0f));
                float M52 = ((this.n1 + y) - (an.M(4.0f) + rectF8.top)) - 0.0f;
                if (M42 >= 0.0f) {
                }
                if (width >= 0) {
                    this.T7 = width;
                    this.V7 = AnimationUtils.currentAnimationTimeMillis();
                }
            }
            if (this.j1 > 0.5f) {
            }
            f = 0.0f;
            this.W = false;
            if (this.V) {
            }
            removeCallbacks(pg9Var);
            if (this.o1 > 0.5f) {
            }
            Q0();
            if (this.o1 <= 0.5f) {
            }
        }
        return true;
    }

    public final void p(float f, float f2, float f3) {
        float M;
        float nextFloat;
        float f4;
        float e;
        int i = this.g1;
        if (i >= 320) {
            return;
        }
        this.g1 = i + 1;
        Random random = this.i1;
        float nextFloat2 = random.nextFloat();
        int i2 = nextFloat2 < 0.65f ? 0 : nextFloat2 < 0.9f ? 1 : 2;
        byte[] bArr = this.e1;
        bArr[i] = (byte) i2;
        this.f1[i] = false;
        this.Q0[i] = ((random.nextFloat() - 0.5f) * an.M(4.0f)) + f;
        this.R0[i] = f2;
        byte b = bArr[i];
        if (b == 0) {
            M = an.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else {
            if (b == 1) {
                e = wr1.e(0.7f, random.nextFloat(), an.O(0.7f));
                this.W0[i] = e;
                this.S0[i] = (random.nextFloat() * an.M(80.0f)) + (-an.M(30.0f));
                this.T0[i] = (-an.M(50.0f)) - (random.nextFloat() * an.M(100.0f));
                this.U0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
                this.V0[i] = 0.0f;
                this.X0[i] = random.nextFloat() * 90.0f;
                this.Y0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
            }
            M = an.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        e = (nextFloat * an.M(f4)) + M;
        this.W0[i] = e;
        this.S0[i] = (random.nextFloat() * an.M(80.0f)) + (-an.M(30.0f));
        this.T0[i] = (-an.M(50.0f)) - (random.nextFloat() * an.M(100.0f));
        this.U0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.V0[i] = 0.0f;
        this.X0[i] = random.nextFloat() * 90.0f;
        this.Y0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final qi9 p1() {
        if (this.e9 == null) {
            qi9 qi9Var = new qi9(R.raw.ic_save_to_gallery, an.M(28.0f), an.M(28.0f));
            this.e9 = qi9Var;
            qi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.e9.G(0);
            this.e9.N(this);
            this.e9.F(true);
        }
        return this.e9;
    }

    public final void q(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        int i = this.g1;
        if (i >= 320) {
            return;
        }
        this.g1 = i + 1;
        this.e1[i] = z ? (byte) 1 : (byte) 0;
        this.f1[i] = true;
        this.Q0[i] = f;
        this.R0[i] = f2;
        this.S0[i] = f3;
        this.T0[i] = f4;
        this.Z0[i] = f;
        this.a1[i] = f2;
        this.b1[i] = f5;
        Random random = this.i1;
        this.c1[i] = z2 ? g09.f(random, 3.0f, 4.0f) : 0.0f;
        this.d1[i] = random.nextFloat() * 6.2832f;
        this.W0[i] = f6;
        this.U0[i] = f7;
        this.V0[i] = 0.0f;
        this.X0[i] = f8;
        this.Y0[i] = 0.0f;
    }

    public final qi9 q1() {
        if (this.c9 == null) {
            qi9 qi9Var = new qi9(R.raw.star_premium_2, an.M(27.0f), an.M(27.0f));
            this.c9 = qi9Var;
            qi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.c9.G(0);
            this.c9.N(this);
            this.c9.F(true);
        }
        return this.c9;
    }

    public final float r1(String str) {
        int indexOf = str.indexOf(10);
        TextPaint textPaint = this.G1;
        if (indexOf >= 0) {
            return Math.max(textPaint.measureText(str, 0, indexOf), textPaint.measureText(str, indexOf + 1, str.length()));
        }
        if (!s0(str)) {
            return textPaint.measureText(str);
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        return textPaint.measureText(this.C2) + textPaint2.measureText(this.B2) + textPaint.measureText(this.A2);
    }

    public final boolean s0(String str) {
        return str != null && str.equals(this.z2);
    }

    public void setFeeStars(long j) {
        this.O0 = j > 0;
        String a0 = j > 0 ? oo6.a0(null, null, 2131746045, oo6.E(j, ',')) : "";
        int indexOf = a0.indexOf(9733);
        this.M0 = indexOf >= 0 ? a0.substring(0, indexOf) : "";
        if (indexOf >= 0) {
            a0 = a0.substring(indexOf + 1);
        }
        this.N0 = a0;
        if (!this.O0 && this.z0) {
            U0(null);
        }
        invalidate();
    }

    public void setFreeLink(String str) {
        if (TextUtils.equals(this.e, str)) {
            return;
        }
        this.e = str;
        if (str == null) {
            this.y0 = null;
        } else {
            Utilities.e.b(new jt3(str, new og9(this, str, (byte) 1)));
        }
    }

    public void setGiftsOwner(long j) {
        if (this.A1 == j) {
            return;
        }
        this.A1 = j;
        kfb kfbVar = this.n2;
        if (kfbVar != null) {
            kfbVar.f();
        }
        kfb kfbVar2 = new kfb(this.b, j, false);
        this.n2 = kfbVar2;
        kfbVar2.g = 776;
        kfbVar2.e = true;
        kfbVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.e2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.k2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.L2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.L2 = j;
        this.S2 = -1L;
        invalidate();
    }

    public void setOnPicksChanged(Runnable runnable) {
        this.i2 = runnable;
    }

    public void setReveal(float f) {
        float f2;
        float round;
        float sin;
        this.U4 = f;
        if (this.X4) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = jl4.z(1.0f, sin, uwb.B(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f3 = 1.0f - f;
            f2 = 1.0f - (f3 * f3);
        }
        this.Y4 = f2;
        boolean z = f < 1.0f;
        if (z) {
            round = Math.round((1.0f - f2) * an.M(64.0f));
        } else {
            this.W4 = true;
            round = 0.0f;
        }
        setTranslationY(round);
        setAlpha(z ? this.X4 ? Utilities.l(f2 / 0.35f) : Utilities.l(f2) : 1.0f);
        if (getParent() instanceof View) {
            ((View) getParent()).setBackgroundColor(z ? a(f2, TLObject.FLAG_30) : 0);
        }
        float f4 = -1.0f;
        if (!z) {
            this.u3 = -1.0f;
        }
        if (z && this.X4) {
            f4 = Utilities.l(f2);
        }
        this.w0.D = f4;
        int i = z ? 2 : 0;
        if (getLayerType() != i) {
            setLayerType(i, null);
        }
        invalidate();
    }

    public void setRevealOpening(boolean z) {
        this.X4 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.p7 != z) {
            this.p7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        if (this.G2 == z) {
            return;
        }
        this.G2 = z;
        if (!this.M2) {
            float f = z ? 1.0f : 0.0f;
            this.J2 = f;
            this.H2 = f;
        }
        invalidate();
    }

    public void setThemeEditable(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setTimerOnly(boolean z) {
        this.C0 = z;
    }

    public final int t0() {
        int i = this.C6;
        SparseIntArray sparseIntArray = this.B6;
        if (i != 1) {
            sparseIntArray.clear();
            this.C6 = 1;
        }
        ug9 ug9Var = this.n;
        int i2 = ug9Var != null ? ug9Var.b : 0;
        int indexOfKey = sparseIntArray.indexOfKey(i2);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        int u = u(this.n);
        sparseIntArray.put(i2, u);
        return u;
    }

    public final void t1(boolean z) {
        String str;
        if (this.z0) {
            if (this.A0) {
                int ceil = (int) Math.ceil((this.E0 ? 60000L : Math.max(0L, this.D0 - System.currentTimeMillis())) / 1000.0d);
                if (ceil == this.F2 && this.E2 != null) {
                    return;
                }
                this.F2 = ceil;
                str = oo6.M0(2131746054, null) + " · " + oo6.a0(null, null, 2131746055, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
            } else {
                str = oo6.M0(2131746054, null) + " · " + oo6.M0(2131746047, null);
                this.F2 = -1;
            }
            if (str.equals(this.E2)) {
                return;
            }
            this.E2 = str;
            this.P0.t(str, z, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        qi9 qi9Var;
        return (drawable instanceof RippleDrawable) || drawable == this.P0 || drawable == this.c2 || ((qi9Var = this.p8) != null && drawable == qi9Var) || super.verifyDrawable(drawable);
    }

    public final Drawable w(int i) {
        return getContext().getResources().getDrawable(i).mutate();
    }

    public final float w1(float f, float f2, int i, int i2) {
        float f3 = this.x;
        double max = Math.max(f3, i - f3);
        float f4 = this.y;
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + an.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.k3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.j3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.g3);
    }

    public final void y0() {
        int i;
        kfb kfbVar = this.n2;
        if (kfbVar == null) {
            return;
        }
        tg9 tg9Var = this.J;
        byte b = tg9Var.a;
        ArrayList arrayList = this.z1;
        long j = (b != 2 || (i = tg9Var.q) < 0 || i >= arrayList.size()) ? 0L : ((TL_stars.TL_starGiftUnique) arrayList.get(this.J.q)).id;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = j != 0 ? (TL_stars.TL_starGiftUnique) arrayList.get(this.J.q) : null;
        arrayList.clear();
        HashMap hashMap = this.C1;
        hashMap.clear();
        ArrayList arrayList2 = kfbVar.l;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            TL_stars.StarGift starGift = savedStarGift.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift.refunded) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift;
                if (!tL_starGiftUnique2.burned) {
                    arrayList.add(tL_starGiftUnique2);
                    hashMap.put(Long.valueOf(savedStarGift.gift.id), Long.valueOf(savedStarGift.saved_id));
                }
            }
        }
        if (tL_starGiftUnique != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    i4 = -1;
                    break;
                } else if (((TL_stars.TL_starGiftUnique) arrayList.get(i4)).id == j) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                arrayList.add(0, tL_starGiftUnique);
            } else {
                i2 = i4;
            }
            this.J.q = i2;
            this.P7 = i2;
        }
        boolean z = kfbVar.j;
        this.B1 = z;
        if (!z && !kfbVar.i) {
            kfbVar.a();
        }
        if (!arrayList.isEmpty() && !this.q2) {
            this.q2 = true;
            pg9 pg9Var = this.p2;
            removeCallbacks(pg9Var);
            postDelayed(pg9Var, 900L);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x058c A[EDGE_INSN: B:154:0x058c->B:155:0x058c BREAK  A[LOOP:3: B:144:0x052f->B:151:0x0558], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x08ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x034f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float min;
        long j;
        float f14;
        float f15;
        float[] fArr;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        int i3;
        float f23;
        float[] fArr2;
        float f24;
        float f25;
        float[] fArr3;
        float f26;
        float f27;
        boolean z;
        tg9 tg9Var;
        boolean z2;
        tg9 tg9Var2;
        int i4;
        boolean z3;
        boolean z4;
        float f28;
        int ceil;
        int ceil2;
        Bitmap bitmap;
        int i5;
        boolean z5;
        float f29;
        float f30;
        int i6;
        byte b;
        wg9 wg9Var = this;
        boolean z6 = (wg9Var.s >= 1.0f || wg9Var.r == null || wg9Var.n == null) ? false : true;
        if (wg9Var.n == null || i <= 0 || i2 <= 0) {
            canvas2 = canvas;
            f = 0.2f;
            f2 = 1.0f;
            f3 = 3.0f;
            f4 = 0.0f;
            f5 = 0.6f;
            f6 = 2.0f;
            f7 = 0.45f;
            canvas2.drawColor(-16777216);
        } else {
            float max = Math.max(i, i2) / 160.0f;
            float f31 = i;
            f5 = 0.6f;
            int ceil3 = ((int) Math.ceil(f31 / max)) + 1;
            float f32 = i2;
            int ceil4 = ((int) Math.ceil(f32 / max)) + 1;
            Bitmap bitmap2 = wg9Var.d3;
            Paint paint = wg9Var.h3;
            if (bitmap2 != null && bitmap2.getWidth() == ceil3 && wg9Var.d3.getHeight() == ceil4) {
                f6 = 2.0f;
            } else {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                f6 = 2.0f;
                wg9Var.d3 = Bitmap.createBitmap(ceil3, ceil4, config);
                wg9Var.e3 = Bitmap.createBitmap(ceil3, ceil4, config);
                Bitmap bitmap3 = wg9Var.d3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                wg9Var.f3 = bitmapShader;
                paint.setShader(bitmapShader);
                wg9Var.l3 = false;
            }
            wg9Var.k3 = max;
            wg9Var.M0(0, z6 ? wg9Var.r : wg9Var.n, i, i2);
            wg9Var.m3 = false;
            int[] iArr = wg9Var.q3;
            float[] fArr4 = wg9Var.s3;
            if (z6) {
                wg9Var.M0(1, wg9Var.n, i, i2);
                float x1 = x1(wg9Var.s);
                float f33 = wg9Var.x;
                b = 1;
                double max2 = Math.max(f33, f31 - f33);
                i6 = 0;
                float f34 = wg9Var.y;
                float hypot = (((float) Math.hypot(max2, Math.max(f34, f32 - f34))) + an.M(60.0f)) * x1;
                fArr4[0] = wg9Var.x;
                fArr4[1] = wg9Var.y;
                fArr4[2] = hypot;
                boolean z7 = hypot > ((float) an.M(4.0f));
                wg9Var.m3 = z7;
                if (z7) {
                    float Y1 = an.Y1(x1, an.M(90.0f), an.M(56.0f));
                    float l = Utilities.l((1.0f - wg9Var.s) * 1.6f) * 0.38f;
                    float max3 = Math.max(0.0f, hypot - Y1) / hypot;
                    float M = an.M(8.0f) + hypot;
                    fArr4[3] = max3 * hypot;
                    fArr4[4] = an.V1(max3, 1.0f, 0.45f) * hypot;
                    fArr4[5] = an.V1(max3, 1.0f, 0.82f) * hypot;
                    fArr4[6] = hypot - (0.004f * M);
                    fArr4[7] = hypot + an.M(3.0f);
                    fArr4[8] = M;
                    fArr4[9] = 0.0f;
                    fArr4[10] = l * 0.2f;
                    fArr4[11] = l * 0.6f;
                    fArr4[12] = l;
                    fArr4[13] = l * 0.4f;
                    fArr4[14] = 0.0f;
                    iArr[6] = gf9.k(0.55f, wg9Var.n.b, -1);
                }
            } else {
                i6 = 0;
                b = 1;
            }
            byte b2 = z6 ? (byte) 2 : b;
            boolean z8 = wg9Var.l3;
            float[] fArr5 = wg9Var.t3;
            int[] iArr2 = wg9Var.r3;
            float[] fArr6 = wg9Var.p3;
            float[] fArr7 = wg9Var.o3;
            if (z8 && b2 == wg9Var.n3 && Arrays.equals(fArr7, fArr6) && Arrays.equals(iArr, iArr2) && (!z6 || Arrays.equals(fArr4, fArr5))) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
                Utilities.generateQrBackdrop(wg9Var.d3, wg9Var.m3 ? wg9Var.e3 : null, max, b2, wg9Var.o3, wg9Var.q3, wg9Var.s3);
                max = max;
                int i7 = i6;
                System.arraycopy(fArr7, i7, fArr6, i7, fArr7.length);
                System.arraycopy(iArr, i7, iArr2, i7, iArr.length);
                System.arraycopy(fArr4, i7, fArr5, i7, fArr4.length);
                wg9Var.n3 = b2;
                wg9Var.l3 = b;
            }
            if (wg9Var.U4 < f2) {
                if (wg9Var.u3 < 0.0f && wg9Var.isAttachedToWindow()) {
                    wg9Var.u3 = k00.t(wg9Var);
                }
                if (wg9Var.u3 > 0.0f) {
                    Matrix matrix = wg9Var.i3;
                    matrix.setScale(max, max);
                    float f35 = (-max) / f6;
                    matrix.postTranslate(f35, f35);
                    wg9Var.f3.setLocalMatrix(matrix);
                    float f36 = wg9Var.u3;
                    canvas2 = canvas;
                    f = 0.2f;
                    f3 = 3.0f;
                    f4 = 0.0f;
                    f7 = 0.45f;
                    canvas2.drawRoundRect(0.0f, 0.0f, f31, f32, f36, f36, paint);
                } else {
                    f4 = 0.0f;
                }
            } else {
                f4 = 0.0f;
            }
            canvas2 = canvas;
            f = 0.2f;
            f3 = 3.0f;
            f7 = 0.45f;
            wg9Var.y(canvas2, wg9Var.d3);
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f37 = (currentAnimationTimeMillis - wg9Var.H) / 1000.0f;
        wg9Var.A3 = f37;
        float f38 = wg9Var.T3;
        float z9 = f38 < f4 ? f4 : uwb.z(f37, f38, 0.05f, f4);
        float f39 = wg9Var.A3;
        wg9Var.T3 = f39;
        if (wg9Var.V || wg9Var.a0 || wg9Var.b0) {
            wg9Var.U3 = f39 + 0.25f;
        } else if (f39 >= wg9Var.U3) {
            f8 = f2;
            float f40 = wg9Var.S3;
            float f41 = f8 >= f40 ? 0.07f : f7;
            if (z9 <= f4) {
                f11 = 0.05f;
                float f42 = (-z9) / f41;
                f9 = 1000.0f;
                f10 = z9;
                f40 = jl4.z(f2, (float) Math.exp(f42), f8 - f40, f40);
                wg9Var.S3 = f40;
            } else {
                f9 = 1000.0f;
                f10 = z9;
                f11 = 0.05f;
            }
            float f43 = f10 * f40;
            float f44 = wg9Var.R3 + f43;
            wg9Var.R3 = f44;
            float f45 = wg9Var.A3;
            if (wg9Var.Q >= f4 || f43 <= f4) {
                f12 = f3;
                f13 = 0.016f;
            } else {
                float f46 = f44 - (f43 / f6);
                f13 = 0.016f;
                double sin = (((float) Math.sin((f46 * 0.016f) + 1.0f)) * f5) + ((((float) Math.sin(0.025f * f46)) * 1.2f) - 2.1375256f);
                f12 = f3;
                wg9Var.O = w50.y(((float) Math.cos(sin)) * 6.2f, an.M(1.0f), f43, wg9Var.O);
                wg9Var.P = w50.y(((float) Math.sin(sin)) * 6.2f, an.M(1.0f), f43, wg9Var.P);
            }
            float f47 = wg9Var.Q;
            min = f47 < f4 ? Math.min(0.033f, Math.max(f4, f45 - f47)) : f4;
            wg9Var.Q = f45;
            if (min > f4) {
                sg9 sg9Var = wg9Var.Q3;
                int i8 = sg9Var.m;
                int[] iArr3 = sg9Var.l;
                if (i8 > 0) {
                    float f48 = min / f6;
                    int i9 = 0;
                    boolean z10 = false;
                    while (i9 < 2) {
                        float[] fArr8 = sg9Var.c;
                        float[] fArr9 = sg9Var.j;
                        float[] fArr10 = sg9Var.i;
                        float f49 = f;
                        float[] fArr11 = sg9Var.h;
                        float f50 = f4;
                        float[] fArr12 = sg9Var.g;
                        long j2 = currentAnimationTimeMillis;
                        float[] fArr13 = sg9Var.f;
                        float[] fArr14 = sg9Var.e;
                        float[] fArr15 = sg9Var.d;
                        boolean z11 = false;
                        for (int i10 = 0; i10 < sg9Var.m; i10++) {
                            int i11 = iArr3[i10];
                            float f51 = fArr8[i11];
                            if (f51 != f50 || fArr15[i11] != f50 || fArr14[i11] != f50 || fArr13[i11] != f50 || fArr12[i11] != f50 || fArr11[i11] != f50 || fArr10[i11] != f50 || fArr9[i11] != f50) {
                                float f52 = fArr14[i11];
                                float f53 = (((f51 * (-220.0f)) - (18.392172f * f52)) * f48) + f52;
                                fArr14[i11] = f53;
                                fArr8[i11] = (f53 * f48) + fArr8[i11];
                                float f54 = fArr13[i11];
                                float f55 = (((fArr15[i11] * (-220.0f)) - (18.392172f * f54)) * f48) + f54;
                                fArr13[i11] = f55;
                                fArr15[i11] = (f55 * f48) + fArr15[i11];
                                float f56 = fArr11[i11];
                                float f57 = (((fArr12[i11] * (-220.0f)) - (18.392172f * f56)) * f48) + f56;
                                fArr11[i11] = f57;
                                fArr12[i11] = (f57 * f48) + fArr12[i11];
                                float f58 = fArr9[i11];
                                float f59 = (((fArr10[i11] * (-220.0f)) - (18.392172f * f58)) * f48) + f58;
                                fArr9[i11] = f59;
                                fArr10[i11] = (f59 * f48) + fArr10[i11];
                                if (Math.abs(fArr13[i11]) + Math.abs(fArr14[i11]) + Math.abs(fArr15[i11]) + Math.abs(fArr8[i11]) < f11) {
                                    if (Math.abs(fArr11[i11]) + Math.abs(fArr12[i11]) < 0.02f) {
                                        if (Math.abs(fArr9[i11]) + Math.abs(fArr10[i11]) < 5.0E-4f) {
                                            fArr9[i11] = f50;
                                            fArr10[i11] = f50;
                                            fArr11[i11] = f50;
                                            fArr12[i11] = f50;
                                            fArr13[i11] = f50;
                                            fArr14[i11] = f50;
                                            fArr15[i11] = f50;
                                            fArr8[i11] = f50;
                                        }
                                    }
                                }
                                z11 = true;
                            }
                        }
                        z10 |= z11;
                        i9++;
                        f = f49;
                        currentAnimationTimeMillis = j2;
                        f4 = f50;
                    }
                    j = currentAnimationTimeMillis;
                    f14 = f4;
                    f15 = f;
                    if (!z10 && (wg9Var.s >= 1.0f || wg9Var.r == null)) {
                        for (int i12 = 0; i12 < sg9Var.m; i12++) {
                            sg9Var.b[iArr3[i12]] = false;
                        }
                        sg9Var.m = 0;
                    }
                    if (wg9Var.a0) {
                        float f60 = (j - wg9Var.c0) / f9;
                        float exp = (1.0f - ((float) Math.exp((-f60) / 0.35f))) * 0.35f;
                        wg9Var.R = (wg9Var.g0 * exp) + wg9Var.e0;
                        wg9Var.S = (wg9Var.h0 * exp) + wg9Var.f0;
                        if (f60 > 2.8f) {
                            wg9Var.a0 = false;
                        }
                    }
                    if (wg9Var.b0) {
                        float f61 = (j - wg9Var.d0) / f9;
                        float cos = (float) (Math.cos((f61 * 6.283185307179586d) / 0.8500000238418579d) * Math.exp((-f61) / 0.22f));
                        wg9Var.i0 = wg9Var.m0 * cos;
                        wg9Var.j0 = wg9Var.n0 * cos;
                        if (f61 > 1.6f) {
                            wg9Var.b0 = false;
                            float f62 = f14;
                            wg9Var.j0 = f62;
                            wg9Var.i0 = f62;
                        }
                    }
                    fArr = inf.b;
                    f16 = fArr[27] / 100.0f;
                    while (true) {
                        f17 = wg9Var.A3;
                        f18 = wg9Var.K3;
                        f19 = wg9Var.L3;
                        f20 = f18 + f19;
                        f21 = 1.5f;
                        if (f17 < f20) {
                            break;
                        }
                        wg9Var.K3 = f20;
                        float f63 = fArr[25] + f15;
                        float f64 = fArr[26];
                        tg9 tg9Var3 = wg9Var.J;
                        if (tg9Var3 == null || tg9Var3.a != 1) {
                            f21 = 1.0f;
                        }
                        wg9Var.L3 = Math.max(f63, (wg9Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
                        double radians = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                        wg9Var.M3 = (float) Math.cos(radians);
                        wg9Var.N3 = (float) Math.sin(radians);
                    }
                    if (!wg9Var.I3) {
                        wg9Var.I3 = true;
                        f18 = (fArr[51] / f9) + f17 + 1.5f;
                        wg9Var.K3 = f18;
                        wg9Var.L3 = f9;
                        f19 = 1000.0f;
                    }
                    f22 = fArr[25];
                    if (f17 >= f18 + f22 && f19 > 999.0f) {
                        wg9Var.L3 = fArr[26];
                    }
                    float f65 = (f17 - f18) / f22;
                    wg9Var.D3 = wg9Var.U4 < 1.0f && f65 >= 0.0f && f65 < 1.0f;
                    wg9Var.C3 = an.O(fArr[23]);
                    if (wg9Var.D3) {
                        f23 = 0.35f;
                        fArr2 = fArr;
                        float cos2 = 0.5f - (((float) Math.cos(f65 * 3.141592653589793d)) * 0.5f);
                        i3 = i;
                        float A = (wg9Var.C3 * f12) + w50.A(Math.abs(wg9Var.N3), i2, Math.abs(wg9Var.M3) * i3, f6);
                        wg9Var.B3 = an.V1(-A, A, cos2);
                        wg9Var.J3 = 1.0f;
                    } else {
                        i3 = i;
                        f23 = 0.35f;
                        fArr2 = fArr;
                    }
                    long nanoTime = System.nanoTime();
                    float min2 = wg9Var.Y6 == 0 ? f13 : Math.min(0.1f, (nanoTime - r6) / 1.0E9f);
                    wg9Var.Y6 = nanoTime;
                    if (fArr2[15] >= 0.5f || wg9Var.U4 < 1.0f) {
                        f24 = f23;
                        f25 = 100.0f;
                        fArr3 = fArr2;
                        f26 = 12.0f;
                        f27 = 0.0f;
                        wg9Var.U6 = 0.0f;
                    } else {
                        float max4 = 30.0f / Math.max(1.0f, fArr2[16]);
                        float max5 = Math.max(-1.0f, Math.min(1.0f, wg9Var.J6 * max4));
                        f24 = f23;
                        float max6 = Math.max(-1.0f, Math.min(1.0f, wg9Var.K6 * max4));
                        if (!wg9Var.Z6) {
                            wg9Var.V6 = max5;
                            wg9Var.W6 = max6;
                            wg9Var.Z6 = true;
                        }
                        fArr3 = fArr2;
                        f25 = 100.0f;
                        f26 = 12.0f;
                        float hypot2 = ((float) Math.hypot(max5 - wg9Var.V6, max6 - wg9Var.W6)) / min2;
                        wg9Var.V6 = max5;
                        wg9Var.W6 = max6;
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        if (hypot2 > 0.15f) {
                            wg9Var.X6 = currentAnimationTimeMillis2;
                        }
                        boolean z12 = currentAnimationTimeMillis2 - wg9Var.X6 < 1500;
                        float A2 = uwb.A(max6, -wg9Var.N3, max5 * (-wg9Var.M3), w50.A(Math.abs(wg9Var.N3), i2, Math.abs(wg9Var.M3) * i3, 2.0f) + wg9Var.C3);
                        if (wg9Var.U6 <= 0.001f) {
                            wg9Var.T6 = A2;
                        }
                        float f66 = wg9Var.T6;
                        wg9Var.T6 = jl4.z(1.0f, (float) Math.exp((-min2) / 0.1f), A2 - f66, f66);
                        float f67 = wg9Var.U6;
                        float A3 = z12 ? cz6.A(min2, f15, f67, 1.0f) : wr1.v(min2, f5, f67, 0.0f);
                        wg9Var.U6 = A3;
                        if (A3 > 0.001f) {
                            float B = uwb.B(A3, 2.0f, f12, A3 * A3);
                            if (wg9Var.D3) {
                                wg9Var.B3 = an.V1(wg9Var.B3, wg9Var.T6, B);
                                wg9Var.J3 = an.V1(wg9Var.J3, 1.0f, B);
                            } else {
                                wg9Var.B3 = wg9Var.T6;
                                wg9Var.J3 = B;
                            }
                            wg9Var.D3 = true;
                            if (wg9Var.U6 >= 0.999f) {
                                wg9Var.K3 = wg9Var.A3;
                            }
                        }
                        f27 = 0.0f;
                    }
                    if (wg9Var.D3 && wg9Var.J.a != 0) {
                        f28 = fArr3[46] / f25;
                        if (f28 > f27 && i3 > 0 && i2 > 0) {
                            float M2 = an.M(f26);
                            float f68 = i3;
                            ceil = ((int) Math.ceil(f68 / M2)) + 1;
                            float f69 = i2;
                            ceil2 = ((int) Math.ceil(f69 / M2)) + 1;
                            bitmap = wg9Var.E3;
                            if (bitmap != null || bitmap.getWidth() != ceil || wg9Var.E3.getHeight() != ceil2) {
                                wg9Var.E3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                wg9Var.F3 = new int[ceil * ceil2];
                            }
                            float max7 = Math.max(1.0f, fArr3[45]);
                            float f70 = fArr3[47] / f25;
                            float f71 = f28 * 0.0275f;
                            float M3 = an.M(130.0f);
                            float f72 = wg9Var.A3 * 0.12f;
                            i5 = 0;
                            z5 = false;
                            while (i5 < ceil2) {
                                float f73 = f71;
                                int i13 = 0;
                                while (true) {
                                    f29 = f72;
                                    if (i13 < ceil) {
                                        float f74 = i13 * M2;
                                        int i14 = i13;
                                        float f75 = i5 * M2;
                                        wg9Var.c1(f74, f75, i3, i2);
                                        float f76 = wg9Var.s4 / max7;
                                        if (f76 >= 3.5f || f76 <= -3.5f) {
                                            f30 = 0.0f;
                                        } else {
                                            float exp2 = ((float) Math.exp((-0.5f) * f76 * f76)) * wg9Var.t4;
                                            if (f70 > 0.0f) {
                                                float A4 = w50.A(f75 - (f69 / 2.0f), wg9Var.M3, (f74 - (f68 / 2.0f)) * (-wg9Var.N3), M3);
                                                exp2 = ((((((u1(((A4 * 2.3f) - (1.7f * f29)) + 11.3f) * f24) + (u1(A4 + f29) * 0.65f)) * 2.0f) - 1.0f) * f70) + 1.0f) * exp2;
                                            }
                                            f30 = exp2;
                                        }
                                        int max8 = Math.max(0, Math.min(q28.d4, Math.round(255.0f * f73 * f30)));
                                        if (max8 > 0) {
                                            z5 = true;
                                        }
                                        wg9Var.F3[(i5 * ceil) + i14] = (max8 << 24) | 16777215;
                                        i13 = i14 + 1;
                                        i3 = i;
                                        f72 = f29;
                                    }
                                }
                                i5++;
                                i3 = i;
                                f71 = f73;
                                f72 = f29;
                            }
                            z = false;
                            if (z5) {
                                wg9Var.E3.setPixels(wg9Var.F3, 0, ceil, 0, 0, ceil, ceil2);
                                float f77 = (-M2) / 2.0f;
                                float f78 = M2 / 2.0f;
                                float f79 = (ceil * M2) - f78;
                                float f80 = (ceil2 * M2) - f78;
                                RectF rectF = wg9Var.H3;
                                rectF.set(f77, f77, f79, f80);
                                canvas2.drawBitmap(wg9Var.E3, (Rect) null, rectF, wg9Var.G3);
                            }
                            float f81 = (j - wg9Var.L) / 1000.0f;
                            tg9Var = wg9Var.K;
                            if (tg9Var != null) {
                                if (f81 < (wg9Var.J.h ? 0.6f : 0.3f) + 0.135f + 0.315f) {
                                    z2 = true;
                                    if (!z2 || tg9Var == null) {
                                        tg9Var2 = tg9Var;
                                    } else {
                                        wg9Var.P0(tg9Var);
                                        wg9Var.K = null;
                                        tg9Var2 = null;
                                    }
                                    if (z2) {
                                        i4 = i;
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        if (tg9Var2.a == 1) {
                                            tg9 tg9Var4 = wg9Var.J;
                                            if (tg9Var4.a == 1) {
                                                wg9Var.E(canvas2, i, i2, tg9Var2, tg9Var4, f81, false, false);
                                                if (z6 || !wg9Var.m3) {
                                                    return;
                                                }
                                                wg9Var.y(canvas2, wg9Var.e3);
                                                return;
                                            }
                                        }
                                        i4 = i;
                                    }
                                    if (z2) {
                                        z4 = z;
                                    } else {
                                        tg9 tg9Var5 = wg9Var.J;
                                        if (tg9Var5.h) {
                                            if (wg9Var.s >= 1.0f || wg9Var.r == null) {
                                                wg9Var.P0(tg9Var2);
                                                wg9Var.K = null;
                                                canvas2 = canvas;
                                                wg9Var.F(canvas2, i, i2, wg9Var.J, false, true, 100.0f);
                                                wg9Var = this;
                                            } else {
                                                float f82 = wg9Var.x;
                                                double max9 = Math.max(f82, i4 - f82);
                                                float f83 = wg9Var.y;
                                                float x12 = x1(wg9Var.s) * (((float) Math.hypot(max9, Math.max(f83, i2 - f83))) + an.M(60.0f));
                                                wg9Var.V3.rewind();
                                                wg9Var.V3.addCircle(wg9Var.x, wg9Var.y, x12, Path.Direction.CW);
                                                canvas2.save();
                                                k00.f(canvas2, wg9Var.V3);
                                                boolean z13 = z;
                                                wg9Var.F(canvas2, i4, i2, wg9Var.K, true, wg9Var.J.a == 0 ? z3 : z, -1.0f);
                                                canvas2.restore();
                                                canvas2.save();
                                                canvas2.clipPath(wg9Var.V3);
                                                wg9Var.F(canvas2, i, i2, wg9Var.J, false, wg9Var.K.a == 0 ? z3 : z13, 100.0f);
                                                canvas.restore();
                                                canvas2 = canvas;
                                            }
                                            if (z6) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        z4 = z;
                                        wg9Var = this;
                                        wg9Var.F(canvas, i, i2, tg9Var2, true, tg9Var5.a == 0 ? z3 : z4, f81);
                                        f81 = f81;
                                    }
                                    canvas2 = canvas;
                                    wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f81 : f25);
                                    if (z6) {
                                    }
                                }
                            }
                            z2 = z;
                            if (z2) {
                            }
                            tg9Var2 = tg9Var;
                            if (z2) {
                            }
                            if (z2) {
                            }
                            canvas2 = canvas;
                            wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f81 : f25);
                            if (z6) {
                            }
                        }
                    }
                    z = false;
                    float f812 = (j - wg9Var.L) / 1000.0f;
                    tg9Var = wg9Var.K;
                    if (tg9Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    tg9Var2 = tg9Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f812 : f25);
                    if (z6) {
                    }
                }
            }
            j = currentAnimationTimeMillis;
            f14 = f4;
            f15 = f;
            if (wg9Var.a0) {
            }
            if (wg9Var.b0) {
            }
            fArr = inf.b;
            f16 = fArr[27] / 100.0f;
            while (true) {
                f17 = wg9Var.A3;
                f18 = wg9Var.K3;
                f19 = wg9Var.L3;
                f20 = f18 + f19;
                f21 = 1.5f;
                if (f17 < f20) {
                }
                wg9Var.L3 = Math.max(f63, (wg9Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
                double radians2 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                wg9Var.M3 = (float) Math.cos(radians2);
                wg9Var.N3 = (float) Math.sin(radians2);
            }
            if (!wg9Var.I3) {
            }
            f22 = fArr[25];
            if (f17 >= f18 + f22) {
                wg9Var.L3 = fArr[26];
            }
            float f652 = (f17 - f18) / f22;
            wg9Var.D3 = wg9Var.U4 < 1.0f && f652 >= 0.0f && f652 < 1.0f;
            wg9Var.C3 = an.O(fArr[23]);
            if (wg9Var.D3) {
            }
            long nanoTime2 = System.nanoTime();
            if (wg9Var.Y6 == 0) {
            }
            wg9Var.Y6 = nanoTime2;
            if (fArr2[15] >= 0.5f) {
            }
            f24 = f23;
            f25 = 100.0f;
            fArr3 = fArr2;
            f26 = 12.0f;
            f27 = 0.0f;
            wg9Var.U6 = 0.0f;
            if (wg9Var.D3) {
                f28 = fArr3[46] / f25;
                if (f28 > f27) {
                    float M22 = an.M(f26);
                    float f682 = i3;
                    ceil = ((int) Math.ceil(f682 / M22)) + 1;
                    float f692 = i2;
                    ceil2 = ((int) Math.ceil(f692 / M22)) + 1;
                    bitmap = wg9Var.E3;
                    if (bitmap != null) {
                    }
                    wg9Var.E3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                    wg9Var.F3 = new int[ceil * ceil2];
                    float max72 = Math.max(1.0f, fArr3[45]);
                    float f702 = fArr3[47] / f25;
                    float f712 = f28 * 0.0275f;
                    float M32 = an.M(130.0f);
                    float f722 = wg9Var.A3 * 0.12f;
                    i5 = 0;
                    z5 = false;
                    while (i5 < ceil2) {
                    }
                    z = false;
                    if (z5) {
                    }
                    float f8122 = (j - wg9Var.L) / 1000.0f;
                    tg9Var = wg9Var.K;
                    if (tg9Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    tg9Var2 = tg9Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f8122 : f25);
                    if (z6) {
                    }
                }
            }
            z = false;
            float f81222 = (j - wg9Var.L) / 1000.0f;
            tg9Var = wg9Var.K;
            if (tg9Var != null) {
            }
            z2 = z;
            if (z2) {
            }
            tg9Var2 = tg9Var;
            if (z2) {
            }
            if (z2) {
            }
            canvas2 = canvas;
            wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f81222 : f25);
            if (z6) {
            }
        }
        f8 = f4;
        float f402 = wg9Var.S3;
        if (f8 >= f402) {
        }
        if (z9 <= f4) {
        }
        float f432 = f10 * f402;
        float f442 = wg9Var.R3 + f432;
        wg9Var.R3 = f442;
        float f452 = wg9Var.A3;
        if (wg9Var.Q >= f4) {
        }
        f12 = f3;
        f13 = 0.016f;
        float f472 = wg9Var.Q;
        if (f472 < f4) {
        }
        wg9Var.Q = f452;
        if (min > f4) {
        }
        j = currentAnimationTimeMillis;
        f14 = f4;
        f15 = f;
        if (wg9Var.a0) {
        }
        if (wg9Var.b0) {
        }
        fArr = inf.b;
        f16 = fArr[27] / 100.0f;
        while (true) {
            f17 = wg9Var.A3;
            f18 = wg9Var.K3;
            f19 = wg9Var.L3;
            f20 = f18 + f19;
            f21 = 1.5f;
            if (f17 < f20) {
            }
            wg9Var.L3 = Math.max(f63, (wg9Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
            double radians22 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
            wg9Var.M3 = (float) Math.cos(radians22);
            wg9Var.N3 = (float) Math.sin(radians22);
        }
        if (!wg9Var.I3) {
        }
        f22 = fArr[25];
        if (f17 >= f18 + f22) {
        }
        float f6522 = (f17 - f18) / f22;
        wg9Var.D3 = wg9Var.U4 < 1.0f && f6522 >= 0.0f && f6522 < 1.0f;
        wg9Var.C3 = an.O(fArr[23]);
        if (wg9Var.D3) {
        }
        long nanoTime22 = System.nanoTime();
        if (wg9Var.Y6 == 0) {
        }
        wg9Var.Y6 = nanoTime22;
        if (fArr2[15] >= 0.5f) {
        }
        f24 = f23;
        f25 = 100.0f;
        fArr3 = fArr2;
        f26 = 12.0f;
        f27 = 0.0f;
        wg9Var.U6 = 0.0f;
        if (wg9Var.D3) {
        }
        z = false;
        float f812222 = (j - wg9Var.L) / 1000.0f;
        tg9Var = wg9Var.K;
        if (tg9Var != null) {
        }
        z2 = z;
        if (z2) {
        }
        tg9Var2 = tg9Var;
        if (z2) {
        }
        if (z2) {
        }
        canvas2 = canvas;
        wg9Var.F(canvas2, i, i2, wg9Var.J, false, (z2 || wg9Var.K.a == 0) ? z3 : z4, !z2 ? f812222 : f25);
        if (z6) {
        }
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (an.M(10.0f) << 1)) - an.M(8.0f);
        int i = this.l1;
        if (i != 0) {
            if (i == 1) {
                f = width / 6.0f;
                f2 = 0.0f;
            } else if (h0()) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = width / 3.0f;
                f0 = ((f0() + this.z1.size()) - 1) / f0();
                M = an.M(4.0f) - an.M(32.0f);
                M2 = an.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + an.M(32.0f)) - b1());
        }
        f = width / 6.0f;
        f0 = (x51.b.length + 5) / 6;
        M = an.M(4.0f) - an.M(32.0f);
        M2 = an.M(4.0f);
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + an.M(32.0f)) - b1());
    }
}
