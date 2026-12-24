// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class vad extends View {
    public static int S3;
    public static long W3;
    public static int X3;
    public static int Y3;
    public static float Z3;
    public float A0;
    public final Paint A1;
    public float A2;
    public boolean A3;
    public float B0;
    public float B1;
    public float B2;
    public final Paint B3;
    public float C0;
    public boolean C1;
    public float C2;
    public final Paint C3;
    public long D0;
    public float D1;
    public final RectF D2;
    public final Paint D3;
    public float E0;
    public float E1;
    public Drawable E2;
    public LinearGradient E3;
    public long F0;
    public final String F1;
    public io0 F2;
    public LinearGradient F3;
    public float G0;
    public String G1;
    public boolean G2;
    public LinearGradient G3;
    public final Matrix H;
    public float H0;
    public String H1;
    public boolean H2;
    public final Matrix H3;
    public LinearGradient I;
    public long I0;
    public tz I1;
    public boolean I2;
    public LinearGradient I3;
    public final ud J;
    public float J0;
    public String J1;
    public long J2;
    public LinearGradient J3;
    public io0 K;
    public float K0;
    public String K1;
    public float K2;
    public final Matrix K3;
    public io0 L;
    public float L0;
    public float L1;
    public float[] L2;
    public float L3;
    public float M;
    public float M0;
    public float M1;
    public int M2;
    public final rad M3;
    public float N;
    public boolean N0;
    public float N1;
    public int N2;
    public boolean N3;
    public boolean O;
    public final int O0;
    public float O1;
    public float O2;
    public boolean O3;
    public int P;
    public LinearGradient P0;
    public float P1;
    public float P2;
    public final int[] P3;
    public int Q;
    public final Matrix Q0;
    public float Q1;
    public float Q2;
    public int R;
    public String R0;
    public float R1;
    public float R2;
    public int S;
    public StaticLayout S0;
    public boolean S1;
    public final ArrayList S2;
    public boolean T;
    public StaticLayout T0;
    public final RectF T1;
    public final Paint T2;
    public boolean U;
    public StaticLayout U0;
    public final RectF U1;
    public final RectF U2;
    public boolean V;
    public StaticLayout V0;
    public final RectF V1;
    public final m93 V2;
    public float W;
    public float W0;
    public Drawable W1;
    public final float[] W2;
    public float X0;
    public Drawable X1;
    private final Path X2;
    public int Y0;
    public Drawable Y1;
    public final bfb Y2;
    public final Paint Z0;
    public final int Z1;
    public boolean Z2;
    public final qra a;
    public float a0;
    public final Paint a1;
    public LinearGradient a2;
    public boolean a3;
    public final h8c b;
    public float b0;
    private final Path b1;
    public LinearGradient b2;
    public boolean b3;
    public final yt3 c;
    public float c0;
    private final Path c1;
    public final Matrix c2;
    public long c3;
    public final TextPaint d;
    public float d0;
    public final PathMeasure d1;
    public final TextPaint d2;
    public long d3;
    public final TextPaint e;
    public float e0;
    public long e1;
    public final Matrix e2;
    public float e3;
    public final TextPaint f;
    public float f0;
    public int f1;
    public final TextPaint f2;
    public float f3;
    public float g0;
    public float g1;
    public io0 g2;
    public float g3;
    public int h;
    public int h0;
    public long h1;
    public io0 h2;
    public float h3;
    public long i0;
    public final ArrayList i1;
    public io0 i2;
    public float i3;
    public long j0;
    public boolean j1;
    public String[] j2;
    public float j3;
    public final RectF k0;
    public int[] k1;
    public float k2;
    public float k3;
    public final RectF l0;
    public final ArrayList l1;
    public float l2;
    public float l3;
    public final RectF m0;
    public final Paint m1;
    public float m2;
    public float m3;
    public final TextPaint n;
    public final RectF n0;
    public float n1;
    public long n2;
    public float n3;
    public final RectF o0;
    public boolean o1;
    public LinearGradient o2;
    public float o3;
    public boolean p0;
    public float p1;
    public RadialGradient p2;
    public Bitmap p3;
    public float q0;
    public float q1;
    public LinearGradient q2;
    public float[] q3;
    public final Paint r;
    public float r0;
    public boolean r1;
    public final Paint r2;
    public float[] r3;
    public final Paint s;
    public float s0;
    public int s1;
    public final Paint s2;
    public int s3;
    public float t0;
    public boolean t1;
    public final Paint t2;
    public int t3;
    public float u0;
    public float u1;
    public final Paint u2;
    public int u3;
    public float v0;
    public boolean v1;
    public final Matrix v2;
    public int v3;
    public final Paint w;
    public float w0;
    public final RectF w1;
    public final RectF w2;
    public float w3;
    public final Paint x;
    public float x0;
    private final Path x1;
    public boolean x2;
    public float x3;
    public final Paint y;
    public float y0;
    private final Path y1;
    public boolean y2;
    public float y3;
    public float z0;
    public final Paint z1;
    public long z2;
    public float z3;
    public static final float Q3 = cn.M(19.0f);
    public static final float R3 = cn.M(3.0f);
    public static final float T3 = cn.M(3.0f);
    public static final float U3 = cn.O(0.5f);
    public static final float V3 = cn.M(6.0f);
    public static final m93 a4 = new m93(0.3d, 0.0d, 0.2d, 1.0d);
    public static final m93 b4 = lu3.J;

    public vad(Context context, h8c h8cVar, qra qraVar) {
        super(context);
        this.c = new yt3();
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.h = j38.d4;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        this.H = new Matrix();
        this.M = -1.0f;
        this.N = -1.0f;
        this.S = j38.d4;
        this.h0 = -1;
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new RectF();
        this.o0 = new RectF();
        this.v0 = -1.0f;
        this.E0 = -1.0f;
        this.H0 = -1.0f;
        this.J0 = Float.NaN;
        this.O0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.Q0 = new Matrix();
        this.R0 = "";
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Path();
        this.d1 = new PathMeasure();
        this.g1 = -1.0f;
        this.i1 = new ArrayList();
        this.k1 = new int[0];
        this.l1 = new ArrayList();
        this.m1 = new Paint(1);
        this.o1 = true;
        this.p1 = 1.0f;
        this.q1 = 1.0f;
        this.w1 = new RectF();
        this.x1 = new Path();
        this.y1 = new Path();
        this.z1 = new Paint(1);
        this.A1 = new Paint(1);
        this.D1 = Float.NaN;
        this.F1 = xo6.M0(2131744782, null);
        this.T1 = new RectF();
        this.U1 = new RectF();
        this.V1 = new RectF();
        this.Z1 = cn.M(36.0f);
        this.c2 = new Matrix();
        this.d2 = new TextPaint(1);
        this.e2 = new Matrix();
        this.f2 = new TextPaint(1);
        this.k2 = Float.NaN;
        this.r2 = new Paint(1);
        this.s2 = new Paint(1);
        this.t2 = new Paint(1);
        this.u2 = new Paint(1);
        this.v2 = new Matrix();
        this.w2 = new RectF();
        this.D2 = new RectF();
        this.L2 = new float[0];
        this.S2 = new ArrayList();
        this.T2 = new Paint(1);
        this.U2 = new RectF();
        this.V2 = m93.h;
        this.W2 = new float[2];
        this.X2 = new Path();
        this.Y2 = new bfb(2200);
        this.d3 = 900L;
        this.q3 = new float[0];
        this.r3 = new float[0];
        this.B3 = new Paint();
        this.C3 = new Paint();
        this.D3 = new Paint();
        this.H3 = new Matrix();
        this.K3 = new Matrix();
        this.M3 = new rad(this, (byte) 1);
        this.P3 = new int[2];
        this.b = h8cVar;
        this.a = qraVar;
        ud udVar = new ud(context);
        this.J = udVar;
        udVar.setCallback(this);
        dg9.p(textPaint, cn.M(15.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L();
    }

    public static void I(uad uadVar, float f, float[] fArr) {
        float j = ax2.j(f, uadVar.j, 0.12f, 1.0f, 0.0f);
        float f2 = uadVar.l;
        float f3 = uadVar.d;
        float f4 = f2 - f3;
        if (uadVar.m) {
            fArr[0] = f3;
            fArr[1] = f2 - (f4 * j);
        } else {
            fArr[0] = (f4 * j) + f3;
            fArr[1] = f2;
        }
    }

    public static ArrayList K(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
                i++;
            }
            if (i >= str.length()) {
                break;
            }
            int i2 = i;
            while (i2 < str.length() && !Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            arrayList.add(new int[]{i, i2});
            i = i2;
        }
        return arrayList;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return rl4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
    }

    public static int d(String str, String str2) {
        int min = Math.min(str.length(), str2.length());
        int i = 0;
        while (i < min && str.charAt(i) == str2.charAt(i)) {
            i++;
        }
        while (i > 0 && !Character.isWhitespace(str2.charAt(i - 1))) {
            i--;
        }
        return i;
    }

    public static int t(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iArr.length) {
                return i2;
            }
            i2 += Math.max(0, iArr[i3] - iArr[i]);
            i += 2;
        }
    }

    public final float A(long j) {
        return b4.getInterpolation(Math.max(0.0f, Math.min(1.0f, (j - this.c3) / this.d3)));
    }

    public final float B(float f) {
        float f2 = 0.0f;
        if (this.g3 <= this.f3) {
            return 0.0f;
        }
        float f3 = this.d3 / 1000.0f;
        for (int i = 0; i < 24; i++) {
            float f4 = (f2 + f3) / 2.0f;
            if (x(f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        return Math.min(f3, this.d3 / 1000.0f);
    }

    public final void C() {
        if (this.f1 <= 0) {
            return;
        }
        if (this.R0.isEmpty()) {
            this.S0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.R0);
        ArrayList arrayList = this.i1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tad tadVar = (tad) obj;
            int i2 = tadVar.b;
            if (i2 > tadVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new bv3(tadVar, (byte) 1), tadVar.a, tadVar.b, 33);
            }
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            int[] iArr = this.k1;
            if (i4 >= iArr.length) {
                break;
            }
            int max = Math.max(0, iArr[i3]);
            int min = Math.min(spannableString.length(), this.k1[i4]);
            if (min > max) {
                spannableString.setSpan(new sad((byte) 0), max, min, 33);
            }
            i3 += 2;
        }
        this.S0 = b(spannableString, this.d);
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            int[] iArr2 = this.k1;
            if (i6 >= iArr2.length) {
                return;
            }
            int max2 = Math.max(0, iArr2[i5]);
            int min2 = Math.min(spannableString.length(), this.k1[i6]);
            if (min2 > max2) {
                int lineForOffset = this.S0.getLineForOffset(max2);
                int lineForOffset2 = this.S0.getLineForOffset(min2);
                int i7 = lineForOffset;
                while (i7 <= lineForOffset2) {
                    StaticLayout staticLayout = this.S0;
                    float primaryHorizontal = i7 == lineForOffset ? staticLayout.getPrimaryHorizontal(max2) : staticLayout.getLineLeft(i7);
                    StaticLayout staticLayout2 = this.S0;
                    float primaryHorizontal2 = i7 == lineForOffset2 ? staticLayout2.getPrimaryHorizontal(min2) : staticLayout2.getLineRight(i7);
                    if ((i7 != lineForOffset2 || min2 <= 0 || min2 != this.S0.getLineStart(i7)) && primaryHorizontal2 - primaryHorizontal >= 1.0f) {
                        float f = T3;
                        float lineTop = this.S0.getLineTop(i7);
                        float f2 = U3;
                        arrayList2.add(new RectF(primaryHorizontal - f, lineTop + f2, primaryHorizontal2 + f, this.S0.getLineBottom(i7) - f2));
                    }
                    i7++;
                }
            }
            i5 += 2;
        }
    }

    public final float D() {
        return this.n.measureText(xo6.M0(2131745193, null)) + cn.M(8.0f) + cn.M(22.0f) + cn.M(12.0f) + cn.M(16.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0672  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(ArrayList arrayList, boolean[] zArr, boolean z) {
        long j;
        ArrayList arrayList2;
        long j2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        boolean z2;
        ArrayList arrayList5;
        String str2;
        float f;
        float f2;
        Bitmap bitmap;
        bfb bfbVar;
        float f3;
        int i;
        bfb bfbVar2;
        int i2;
        float f4;
        float f5;
        float f6;
        uad uadVar;
        Bitmap bitmap2;
        Bitmap createBitmap;
        int i3;
        int i4;
        ArrayList arrayList6;
        int i5;
        StaticLayout staticLayout;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList7 = new ArrayList();
        int i6 = 0;
        int i7 = 0;
        while (i7 < arrayList.size()) {
            Object[] objArr = zArr != null && i7 < zArr.length && zArr[i7];
            if (objArr == false || z) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append((String) arrayList.get(i7));
                if (objArr != false) {
                    if (arrayList7.isEmpty() || ((Integer) y50.g(1, arrayList7)).intValue() < length - 1) {
                        arrayList7.add(Integer.valueOf(length));
                        arrayList7.add(Integer.valueOf(sb.length()));
                    } else {
                        arrayList7.set(arrayList7.size() - 1, Integer.valueOf(sb.length()));
                    }
                }
            }
            i7++;
        }
        int size = arrayList7.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = ((Integer) arrayList7.get(i8)).intValue();
        }
        String sb2 = sb.toString();
        boolean equals = Arrays.equals(iArr, this.k1);
        if (t(iArr) > t(this.k1) && sb2.length() <= this.R0.length()) {
            this.o1 = true;
        } else if (sb2.length() > this.R0.length()) {
            this.o1 = false;
        }
        if (sb2.equals(this.R0) && equals) {
            if (!this.Z2 || (staticLayout = this.S0) == null) {
                return;
            }
            this.Z2 = false;
            v(staticLayout, staticLayout);
            invalidate();
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str3 = this.R0;
        Object[] objArr2 = sb2.equals(str3) && t(iArr) < t(this.k1) && this.S0 != null && !this.G2;
        this.k1 = iArr;
        boolean z3 = this.Z2;
        ArrayList arrayList8 = this.i1;
        if (z3 && !str3.isEmpty() && !sb2.equals(str3) && this.S0 != null) {
            this.Z2 = false;
            arrayList8.clear();
            this.T0 = null;
            this.k1 = iArr;
            this.R0 = sb2;
            StaticLayout staticLayout2 = this.S0;
            C();
            v(staticLayout2, this.S0);
            invalidate();
            return;
        }
        if (sb2.equals(str3)) {
            if (objArr2 != false) {
                this.T0 = this.S0;
                this.j1 = true;
                this.e1 = uptimeMillis;
            }
        } else if (sb2.startsWith(str3) || str3.isEmpty()) {
            int min = Math.min(str3.length(), sb2.length());
            int i9 = 0;
            while (i9 < min && str3.charAt(i9) == sb2.charAt(i9)) {
                i9++;
            }
            for (int size2 = arrayList8.size() - 1; size2 >= 0; size2--) {
                tad tadVar = (tad) arrayList8.get(size2);
                if (tadVar.a >= i9 || uptimeMillis - tadVar.c > 1550) {
                    arrayList8.remove(size2);
                } else if (tadVar.b > i9) {
                    tadVar.b = i9;
                }
            }
            while (i9 > 0 && !Character.isWhitespace(sb2.charAt(Math.min(i9, sb2.length()) - 1))) {
                i9--;
            }
            int i10 = 0;
            while (i9 < sb2.length()) {
                int i11 = i9;
                while (i11 < sb2.length() && Character.isWhitespace(sb2.charAt(i11))) {
                    i11++;
                }
                while (i11 < sb2.length() && !Character.isWhitespace(sb2.charAt(i11))) {
                    i11++;
                }
                tad tadVar2 = new tad();
                tadVar2.a = i9;
                tadVar2.b = i11;
                tadVar2.d = i9 < str3.length() ? 1.0f : 0.0f;
                tadVar2.c = (Math.min(i10, 5) * 40) + uptimeMillis;
                arrayList8.add(tadVar2);
                i10++;
                i9 = i11;
            }
        } else {
            if (this.U || !this.V || this.S0 == null || sb2.isEmpty()) {
                j = uptimeMillis;
                arrayList2 = arrayList8;
                j2 = 1550;
            } else {
                StaticLayout staticLayout3 = this.S0;
                j2 = 1550;
                boolean z4 = this.G2;
                ArrayList arrayList9 = this.S2;
                if (z4) {
                    arrayList4 = new ArrayList();
                    int size3 = arrayList9.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj = arrayList9.get(i12);
                        i12++;
                        int i13 = i6;
                        uad uadVar2 = (uad) obj;
                        if (!this.H2 || !uadVar2.b) {
                            float f7 = uadVar2.n;
                            float f8 = uadVar2.o;
                            float[] fArr = new float[2];
                            fArr[i13] = f7;
                            fArr[1] = f8;
                            arrayList4.add(fArr);
                        }
                        i6 = i13;
                    }
                } else {
                    arrayList4 = null;
                }
                int i14 = i6;
                arrayList9.clear();
                ArrayList K = K(str3);
                ArrayList K2 = K(sb2);
                if (K.size() == K2.size() || K.size() > 400 || K2.size() > 400) {
                    j = uptimeMillis;
                    arrayList2 = arrayList8;
                } else {
                    boolean z5 = K2.size() < K.size() ? 1 : i14;
                    if (z5 != 0) {
                        str = sb2;
                        arrayList5 = K;
                        z2 = true;
                        str2 = str3;
                    } else {
                        str = str3;
                        z2 = true;
                        arrayList5 = K2;
                        str2 = sb2;
                        K2 = K;
                    }
                    arrayList2 = arrayList8;
                    boolean[] zArr2 = new boolean[arrayList5.size()];
                    j = uptimeMillis;
                    int i15 = i14;
                    int i16 = i15;
                    while (i16 < arrayList5.size()) {
                        int[] iArr2 = (int[]) arrayList5.get(i16);
                        if (i15 < K2.size()) {
                            int[] iArr3 = (int[]) K2.get(i15);
                            int i17 = iArr2[i14];
                            arrayList6 = K2;
                            int i18 = iArr3[i14];
                            i5 = i16;
                            if (str2.regionMatches(i17, str, i18, iArr3[z2 ? 1 : 0] - i18) && iArr2[z2 ? 1 : 0] - iArr2[i14] == iArr3[z2 ? 1 : 0] - iArr3[i14]) {
                                i15++;
                                i16 = i5 + 1;
                                K2 = arrayList6;
                            }
                        } else {
                            arrayList6 = K2;
                            i5 = i16;
                        }
                        zArr2[i5] = z2;
                        i16 = i5 + 1;
                        K2 = arrayList6;
                    }
                    if (i15 == K2.size()) {
                        this.H2 = z5;
                        for (int i19 = i14; i19 < arrayList5.size(); i19++) {
                            int[] iArr4 = (int[]) arrayList5.get(i19);
                            uad uadVar3 = new uad();
                            uadVar3.n = Float.NaN;
                            uadVar3.o = Float.NaN;
                            uadVar3.a = str2.substring(iArr4[i14], iArr4[z2 ? 1 : 0]);
                            boolean z6 = zArr2[i19];
                            uadVar3.b = z6;
                            uadVar3.c = (z5 == 0 && z6) ? z2 ? 1 : 0 : i14;
                            if (z5 != 0) {
                                int lineForOffset = staticLayout3.getLineForOffset(iArr4[i14]);
                                uadVar3.d = staticLayout3.getPrimaryHorizontal(iArr4[i14]);
                                uadVar3.e = staticLayout3.getLineBaseline(lineForOffset);
                                uadVar3.f = staticLayout3.getLineTop(lineForOffset);
                                uadVar3.g = staticLayout3.getLineBottom(lineForOffset);
                                o(uadVar3, arrayList4, i19);
                            }
                            arrayList9.add(uadVar3);
                        }
                        TextPaint textPaint = this.d;
                        bfb bfbVar3 = this.Y2;
                        if (z5 == 0) {
                            int size4 = arrayList9.size();
                            int i20 = i14;
                            int i21 = i20;
                            f = 4.0f;
                            while (i20 < size4) {
                                Object obj2 = arrayList9.get(i20);
                                i20++;
                                uad uadVar4 = (uad) obj2;
                                if (!uadVar4.c) {
                                    int[] iArr5 = (int[]) K.get(i21);
                                    int lineForOffset2 = staticLayout3.getLineForOffset(iArr5[i14]);
                                    uadVar4.d = staticLayout3.getPrimaryHorizontal(iArr5[i14]);
                                    uadVar4.e = staticLayout3.getLineBaseline(lineForOffset2);
                                    o(uadVar4, arrayList4, i21);
                                    i21++;
                                }
                            }
                            f2 = 2.0f;
                            this.O2 = this.l3;
                            this.P2 = this.m3;
                            this.J2 = SystemClock.uptimeMillis();
                            this.G2 = z2 ? 1 : 0;
                        } else {
                            f = 4.0f;
                            f2 = 2.0f;
                            this.O2 = this.l3;
                            this.P2 = this.m3;
                            this.Q2 = this.n3;
                            this.R2 = Math.max(1.0f, this.o3);
                            SpannableString spannableString = new SpannableString(str3);
                            u(true, 0.0f);
                            for (int i22 = i14; i22 < arrayList9.size(); i22++) {
                                uad uadVar5 = (uad) arrayList9.get(i22);
                                float measureText = textPaint.measureText(uadVar5.a);
                                uadVar5.k = measureText;
                                uadVar5.l = uadVar5.d + measureText;
                                if (uadVar5.b) {
                                    int i23 = i22 + 1;
                                    uad uadVar6 = i23 < arrayList9.size() ? (uad) arrayList9.get(i23) : null;
                                    if (uadVar6 != null && uadVar6.b && Math.abs(uadVar6.f - uadVar5.f) < 1.0f) {
                                        uadVar5.l = uadVar6.d;
                                    }
                                }
                            }
                            bfbVar3.a();
                            bfbVar3.e(this.O);
                            bfbVar3.b = yt3.k(this.O);
                            float f9 = 10.0f;
                            bfbVar3.R = cn.M(10.0f);
                            int size5 = arrayList9.size();
                            int i24 = i14;
                            int i25 = i24;
                            while (i25 < size5) {
                                Object obj3 = arrayList9.get(i25);
                                i25++;
                                uad uadVar7 = (uad) obj3;
                                int indexOf = str3.indexOf(uadVar7.a, i24);
                                int length2 = uadVar7.a.length() + indexOf;
                                if (!uadVar7.b) {
                                    spannableString.setSpan(new ForegroundColorSpan(i14), indexOf, length2, 33);
                                }
                                i24 = length2;
                                i14 = 0;
                            }
                            textPaint.setAlpha(j38.d4);
                            StaticLayout b = b(spannableString, textPaint);
                            try {
                                bitmap = Bitmap.createBitmap(b.getWidth() + cn.M(4.0f), Math.max(1, b.getHeight()), Bitmap.Config.ARGB_8888);
                                try {
                                    b.draw(new Canvas(bitmap));
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    int[] iArr6 = new int[width * height];
                                    try {
                                        bitmap.getPixels(iArr6, 0, width, 0, 0, width, height);
                                        int i26 = width;
                                        int max = Math.max(1, Math.round(cn.p * 0.8f));
                                        int i27 = 0;
                                        for (int i28 = 0; i28 < height; i28 += max) {
                                            for (int i29 = 0; i29 < i26; i29 += max) {
                                                if ((iArr6[(i28 * i26) + i29] >>> 24) > 90) {
                                                    i27++;
                                                }
                                            }
                                        }
                                        float f10 = i27 > 1400 ? 1400.0f / i27 : 1.0f;
                                        float f11 = cn.p;
                                        int i30 = 0;
                                        while (i30 < height) {
                                            float f12 = f9;
                                            float f13 = i30;
                                            float f14 = this.Q2;
                                            float f15 = max;
                                            if (f13 >= f14 - f15 && f13 <= f14 + this.R2 + f15) {
                                                int i31 = 0;
                                                while (i31 < i26) {
                                                    bfbVar = bfbVar3;
                                                    if ((iArr6[(i30 * i26) + i31] >>> 24) > 90) {
                                                        try {
                                                            if (bfbVar.d() <= f10) {
                                                                float f16 = i31;
                                                                int size6 = arrayList9.size();
                                                                i2 = i26;
                                                                int i32 = 0;
                                                                uad uadVar8 = null;
                                                                while (i32 < size6) {
                                                                    Object obj4 = arrayList9.get(i32);
                                                                    int i33 = i32 + 1;
                                                                    uad uadVar9 = (uad) obj4;
                                                                    float f17 = f13;
                                                                    if (uadVar9.b && f17 >= uadVar9.f && f17 <= uadVar9.g && f16 >= uadVar9.d - cn.M(2.0f)) {
                                                                        if (uadVar8 != null) {
                                                                            uadVar = uadVar9;
                                                                            if (uadVar9.d > uadVar8.d) {
                                                                            }
                                                                        } else {
                                                                            uadVar = uadVar9;
                                                                        }
                                                                        uadVar8 = uadVar;
                                                                    }
                                                                    i32 = i33;
                                                                    f13 = f17;
                                                                }
                                                                f4 = f13;
                                                                float f18 = uadVar8 != null ? uadVar8.j : 0.0f;
                                                                if (uadVar8 != null) {
                                                                    float f19 = uadVar8.d;
                                                                    f5 = f18;
                                                                    f6 = Math.max(0.0f, Math.min(1.0f, (f16 - f19) / Math.max(1.0f, uadVar8.l - f19)));
                                                                } else {
                                                                    f5 = f18;
                                                                    f6 = 0.0f;
                                                                }
                                                                if (uadVar8 != null && uadVar8.m) {
                                                                    f6 = 1.0f - f6;
                                                                }
                                                                bfbVar.h(((bfbVar.d() - 0.5f) * f15) + this.O2 + f16, ((bfbVar.d() - 0.5f) * f15) + this.P2 + f4, ((bfbVar.d() * 30.0f) + 8.0f) * f11, (-((bfbVar.d() * 26.0f) + f12)) * f11, (bfbVar.d() * 0.34f) + 0.32f, (f6 * 0.12f) + f5);
                                                                i31 += max;
                                                                bfbVar3 = bfbVar;
                                                                i26 = i2;
                                                                f13 = f4;
                                                            }
                                                        } catch (Throwable unused) {
                                                            bfbVar3 = bfbVar;
                                                            bitmap = bitmap;
                                                            if (bitmap != null) {
                                                                bitmap.recycle();
                                                            }
                                                            this.J2 = SystemClock.uptimeMillis();
                                                            this.G2 = true;
                                                            arrayList2.clear();
                                                            uad uadVar10 = null;
                                                            this.T0 = null;
                                                            this.k1 = iArr;
                                                            this.R0 = sb2;
                                                            C();
                                                            if (this.S0 != null) {
                                                            }
                                                            invalidate();
                                                            return;
                                                        }
                                                    }
                                                    i2 = i26;
                                                    f4 = f13;
                                                    i31 += max;
                                                    bfbVar3 = bfbVar;
                                                    i26 = i2;
                                                    f13 = f4;
                                                }
                                            }
                                            i30 += max;
                                            bfbVar3 = bfbVar3;
                                            f9 = f12;
                                            i26 = i26;
                                        }
                                        bfbVar = bfbVar3;
                                        float M = cn.M(3.0f);
                                        int size7 = arrayList9.size();
                                        int i34 = 0;
                                        while (i34 < size7) {
                                            Object obj5 = arrayList9.get(i34);
                                            i34++;
                                            uad uadVar11 = (uad) obj5;
                                            if (uadVar11.b) {
                                                float f20 = uadVar11.f;
                                                float f21 = U3;
                                                float f22 = f20 + f21;
                                                float f23 = uadVar11.g - f21;
                                                float f24 = this.Q2;
                                                if (f23 >= f24 && f22 <= f24 + this.R2) {
                                                    float f25 = uadVar11.d;
                                                    boolean r = r(uadVar11);
                                                    float f26 = T3;
                                                    float f27 = f25 - (r ? f26 : 0.0f);
                                                    float f28 = uadVar11.l;
                                                    if (!q(uadVar11)) {
                                                        f26 = 0.0f;
                                                    }
                                                    float f29 = f28 + f26;
                                                    float f30 = M / 2.0f;
                                                    float f31 = f22 + f30;
                                                    while (f31 < f23) {
                                                        float f32 = f27 + f30;
                                                        while (f32 < f29) {
                                                            if (bfbVar.d() > 0.5f) {
                                                                f3 = M;
                                                                i = size7;
                                                                bfbVar2 = bfbVar;
                                                            } else {
                                                                f3 = M;
                                                                float f33 = uadVar11.d;
                                                                i = size7;
                                                                float max2 = Math.max(0.0f, Math.min(1.0f, (f32 - f33) / Math.max(1.0f, uadVar11.l - f33)));
                                                                if (uadVar11.m) {
                                                                    max2 = 1.0f - max2;
                                                                }
                                                                bfbVar.h(((bfbVar.d() - 0.5f) * f3) + this.O2 + f32, ((bfbVar.d() - 0.5f) * f3) + this.P2 + f31, ((bfbVar.d() * 22.0f) + 6.0f) * f11, (-((bfbVar.d() * 20.0f) + 8.0f)) * f11, (bfbVar.d() * 0.3f) + 0.26f, (max2 * 0.12f) + uadVar11.j);
                                                                bfbVar2 = bfbVar;
                                                            }
                                                            f32 += f3;
                                                            bfbVar = bfbVar2;
                                                            M = f3;
                                                            size7 = i;
                                                        }
                                                        float f34 = M;
                                                        f31 += f34;
                                                        M = f34;
                                                    }
                                                }
                                            }
                                        }
                                        bfbVar3 = bfbVar;
                                        bitmap.recycle();
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable unused3) {
                                }
                            } catch (Throwable unused4) {
                                bitmap = null;
                            }
                            this.J2 = SystemClock.uptimeMillis();
                            this.G2 = true;
                        }
                        arrayList2.clear();
                        uad uadVar102 = null;
                        this.T0 = null;
                        this.k1 = iArr;
                        this.R0 = sb2;
                        C();
                        if (this.S0 != null) {
                            this.G2 = false;
                        } else {
                            String str4 = this.R0;
                            int size8 = arrayList9.size();
                            int i35 = 0;
                            int i36 = 0;
                            while (true) {
                                if (i36 < size8) {
                                    Object obj6 = arrayList9.get(i36);
                                    i36++;
                                    uad uadVar12 = (uad) obj6;
                                    if (!uadVar12.b || !this.H2) {
                                        int indexOf2 = str4.indexOf(uadVar12.a, i35);
                                        if (indexOf2 < 0) {
                                            this.G2 = false;
                                            break;
                                        }
                                        int length3 = uadVar12.a.length() + indexOf2;
                                        int lineForOffset3 = this.S0.getLineForOffset(indexOf2);
                                        uadVar12.h = this.S0.getPrimaryHorizontal(indexOf2);
                                        uadVar12.i = this.S0.getLineBaseline(lineForOffset3);
                                        uadVar12.p = indexOf2;
                                        uadVar12.k = textPaint.measureText(uadVar12.a);
                                        uadVar12.q = false;
                                        int i37 = 0;
                                        while (true) {
                                            int i38 = i37 + 1;
                                            int[] iArr7 = this.k1;
                                            if (i38 >= iArr7.length) {
                                                break;
                                            }
                                            if (indexOf2 >= iArr7[i37] && indexOf2 < iArr7[i38]) {
                                                uadVar12.q = true;
                                            }
                                            i37 += 2;
                                        }
                                        i35 = length3;
                                    }
                                } else {
                                    this.K2 = 0.48000002f;
                                    this.N2 = 0;
                                    this.M2 = 0;
                                    if (!this.H2) {
                                        int size9 = arrayList9.size();
                                        int i39 = 0;
                                        while (i39 < size9) {
                                            Object obj7 = arrayList9.get(i39);
                                            i39++;
                                            boolean z7 = ((uad) obj7).c;
                                        }
                                        SpannableString spannableString2 = new SpannableString(str4);
                                        u(false, 0.14f);
                                        int size10 = arrayList9.size();
                                        int i40 = 0;
                                        while (i40 < size10) {
                                            Object obj8 = arrayList9.get(i40);
                                            i40++;
                                            uad uadVar13 = (uad) obj8;
                                            if (uadVar13.c) {
                                                this.K2 = Math.max(this.K2, uadVar13.j + 0.26f + 0.12f + 0.45f);
                                            } else {
                                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
                                                int i41 = uadVar13.p;
                                                spannableString2.setSpan(foregroundColorSpan, i41, uadVar13.a.length() + i41, 33);
                                            }
                                        }
                                        bfbVar3.a();
                                        bfbVar3.e(this.O);
                                        bfbVar3.b = yt3.k(this.O);
                                        bfbVar3.R = 0.0f;
                                        textPaint.setAlpha(j38.d4);
                                        StaticLayout b2 = b(spannableString2, textPaint);
                                        try {
                                            createBitmap = Bitmap.createBitmap(b2.getWidth() + cn.M(f), Math.max(1, b2.getHeight()), Bitmap.Config.ARGB_8888);
                                        } catch (Throwable unused5) {
                                            bitmap2 = null;
                                        }
                                        try {
                                            b2.draw(new Canvas(createBitmap));
                                            int width2 = createBitmap.getWidth();
                                            int height2 = createBitmap.getHeight();
                                            int[] iArr8 = new int[width2 * height2];
                                            createBitmap.getPixels(iArr8, 0, width2, 0, 0, width2, height2);
                                            int max3 = Math.max(1, Math.round(cn.p * 0.8f));
                                            int i42 = 0;
                                            for (int i43 = 0; i43 < height2; i43 += max3) {
                                                for (int i44 = 0; i44 < width2; i44 += max3) {
                                                    if ((iArr8[(i43 * width2) + i44] >>> 24) > 90) {
                                                        i42++;
                                                    }
                                                }
                                            }
                                            float f35 = i42 > 1300 ? 1300.0f / i42 : 1.0f;
                                            if (this.L2.length < Math.min(i42, 1340) * 3) {
                                                this.L2 = new float[Math.min(i42, 1340) * 3];
                                            }
                                            int i45 = 0;
                                            while (i45 < height2) {
                                                int i46 = 0;
                                                while (i46 < width2) {
                                                    if ((iArr8[(i45 * width2) + i46] >>> 24) <= 90 || bfbVar3.d() > f35 || (this.M2 + 1) * 3 > this.L2.length) {
                                                        i3 = max3;
                                                    } else {
                                                        int size11 = arrayList9.size();
                                                        uad uadVar14 = uadVar102;
                                                        int i47 = 0;
                                                        while (i47 < size11) {
                                                            Object obj9 = arrayList9.get(i47);
                                                            i47++;
                                                            uad uadVar15 = (uad) obj9;
                                                            if (uadVar15.c) {
                                                                StaticLayout staticLayout4 = this.S0;
                                                                i4 = max3;
                                                                if (i45 >= staticLayout4.getLineTop(staticLayout4.getLineForOffset(uadVar15.p))) {
                                                                    StaticLayout staticLayout5 = this.S0;
                                                                    if (i45 <= staticLayout5.getLineBottom(staticLayout5.getLineForOffset(uadVar15.p)) && i46 >= uadVar15.h - cn.M(f2) && (uadVar14 == null || uadVar15.h > uadVar14.h)) {
                                                                        uadVar14 = uadVar15;
                                                                    }
                                                                }
                                                            } else {
                                                                i4 = max3;
                                                            }
                                                            max3 = i4;
                                                        }
                                                        i3 = max3;
                                                        if (uadVar14 != null) {
                                                            float f36 = i46;
                                                            float max4 = Math.max(0.0f, Math.min(1.0f, (f36 - uadVar14.h) / Math.max(1.0f, uadVar14.k)));
                                                            if (uadVar14.m) {
                                                                max4 = 1.0f - max4;
                                                            }
                                                            float[] fArr2 = this.L2;
                                                            int i48 = this.M2;
                                                            int i49 = i48 * 3;
                                                            fArr2[i49] = f36;
                                                            fArr2[i49 + 1] = i45;
                                                            fArr2[i49 + 2] = (max4 * 0.12f) + uadVar14.j;
                                                            this.M2 = i48 + 1;
                                                        }
                                                    }
                                                    i46 += i3;
                                                    max3 = i3;
                                                    uadVar102 = null;
                                                }
                                                i45 += max3;
                                                uadVar102 = null;
                                            }
                                            float[] fArr3 = this.L2;
                                            Integer[] numArr = new Integer[this.M2];
                                            for (int i50 = 0; i50 < this.M2; i50++) {
                                                numArr[i50] = Integer.valueOf(i50);
                                            }
                                            Arrays.sort(numArr, new ss3(fArr3, (byte) 5));
                                            float[] copyOf = Arrays.copyOf(fArr3, this.M2 * 3);
                                            for (int i51 = 0; i51 < this.M2; i51++) {
                                                int i52 = i51 * 3;
                                                int intValue = numArr[i51].intValue() * 3;
                                                fArr3[i52] = copyOf[intValue];
                                                fArr3[i52 + 1] = copyOf[intValue + 1];
                                                fArr3[i52 + 2] = copyOf[intValue + 2];
                                            }
                                            createBitmap.recycle();
                                        } catch (Throwable unused6) {
                                            bitmap2 = createBitmap;
                                            if (bitmap2 != null) {
                                                bitmap2.recycle();
                                            }
                                            invalidate();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        invalidate();
                        return;
                    }
                }
            }
            if (d(str3, sb2) > 0 || d(str3.toLowerCase(), sb2.toLowerCase()) > 0) {
                long j3 = j;
                int i53 = 0;
                int min2 = Math.min(str3.length(), sb2.length());
                int i54 = 0;
                while (i54 < min2 && Character.toLowerCase(str3.charAt(i54)) == Character.toLowerCase(sb2.charAt(i54))) {
                    i54++;
                }
                int i55 = 0;
                while (i55 < i54 && str3.charAt(i55) == sb2.charAt(i55)) {
                    i55++;
                }
                int size12 = arrayList2.size() - 1;
                while (true) {
                    arrayList3 = arrayList2;
                    if (size12 < 0) {
                        break;
                    }
                    tad tadVar3 = (tad) arrayList3.get(size12);
                    if (tadVar3.a >= i55 || j3 - tadVar3.c > j2) {
                        arrayList3.remove(size12);
                    } else if (tadVar3.b > i55) {
                        tadVar3.b = i55;
                    }
                    size12--;
                    arrayList2 = arrayList3;
                }
                while (i55 > 0 && !Character.isWhitespace(sb2.charAt(Math.min(i55, sb2.length()) - 1))) {
                    i55--;
                }
                while (i55 < sb2.length()) {
                    int i56 = i55;
                    while (i56 < sb2.length() && Character.isWhitespace(sb2.charAt(i56))) {
                        i56++;
                    }
                    while (i56 < sb2.length() && !Character.isWhitespace(sb2.charAt(i56))) {
                        i56++;
                    }
                    tad tadVar4 = new tad();
                    tadVar4.a = i55;
                    tadVar4.b = i56;
                    tadVar4.d = i55 < str3.length() ? 0.8f : 0.0f;
                    tadVar4.c = (Math.min(i53, 5) * 40) + j3;
                    arrayList3.add(tadVar4);
                    i53++;
                    i55 = i56;
                }
            } else {
                arrayList2.clear();
                this.T0 = this.S0;
                this.j1 = false;
                this.e1 = j;
            }
        }
        this.R0 = sb2;
        C();
        invalidate();
    }

    public final void F(long j) {
        if (this.x2) {
            if (this.I3 == null) {
                int e = this.O ? yt3.e(-10777345) : this.Q | (-16777216);
                int e2 = this.O ? yt3.e(-6128385) : or2.f(0.3f, this.Q | (-16777216), -1);
                float f = this.O ? 0.6f : 0.95f;
                int f2 = or2.f(f, this.P, e);
                int f3 = or2.f(f, this.P, e2);
                this.I3 = new LinearGradient(0.0f, 0.0f, cn.M(150.0f), 0.0f, new int[]{this.P, f2, or2.f(0.5f, f2, f3), f3, this.P}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
            }
            float f4 = (j - this.z2) / 1000.0f;
            if (this.J3 == null) {
                int e3 = this.O ? yt3.e(-10777345) : this.Q | (-16777216);
                int e4 = this.O ? yt3.e(-6128385) : or2.f(0.3f, e3, -1);
                float M = cn.M(140.0f);
                int i = this.P;
                this.J3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i, e3, e4, e3, i}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            }
            float max = Math.max(cn.M(140.0f), this.f1);
            float f5 = (f4 % 1.4f) / 1.4f;
            float f6 = (3.0f - (f5 * 2.0f)) * f5 * f5;
            Matrix matrix = this.K3;
            matrix.reset();
            matrix.setRotate(12.0f);
            matrix.postTranslate(xyb.f(max, cn.M(140.0f), f6, -cn.M(140.0f)), 0.0f);
            this.J3.setLocalMatrix(matrix);
            this.d.setShader(this.J3);
        }
    }

    public final void G() {
        if (this.K == null) {
            qra qraVar = this.a;
            this.K = qraVar.n(this);
            this.L = qraVar.n(this);
        }
        if (!this.T) {
            this.T = true;
            this.j0 = SystemClock.uptimeMillis();
            this.p0 = false;
            this.c.f();
            this.a3 = false;
            Bitmap bitmap = this.p3;
            if (bitmap != null) {
                bitmap.recycle();
                this.p3 = null;
            }
            this.G2 = false;
            this.Y2.a();
            this.y2 = false;
            this.B2 = 0.0f;
            this.K1 = null;
            this.J1 = null;
            this.G1 = null;
            this.H1 = null;
            tz tzVar = this.I1;
            if (tzVar == null) {
                tzVar = new tz(this, this.e.getTextSize());
                this.I1 = tzVar;
            }
            tzVar.j(xo6.M0(2131744763, null), false);
            this.U0 = null;
            this.L1 = 0.0f;
            this.x2 = false;
            this.A2 = 0.0f;
            this.m2 = 0.0f;
            this.Z2 = false;
            this.N3 = false;
            this.O3 = false;
        }
        setVisibility(0);
        invalidate();
    }

    public final void H(float f, float f2, float f3, long j, Canvas canvas) {
        bfb bfbVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        uad uadVar;
        float f9;
        char c;
        uad uadVar2;
        int i;
        float f10;
        Canvas canvas2 = canvas;
        float f11 = (j - this.J2) / 1000.0f;
        float f12 = 0.4f;
        float f13 = 1.0f;
        float f14 = 0.0f;
        float interpolation = this.V2.getInterpolation(ax2.j(f11, 0.08f, 0.4f, 1.0f, 0.0f));
        int i2 = this.P;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        ArrayList arrayList = this.S2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            uad uadVar3 = (uad) arrayList.get(i3);
            if (uadVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - uadVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float M = cn.M(10.0f);
                    float f15 = uadVar3.h;
                    float f16 = uadVar3.k;
                    float f17 = (M + f16) * max;
                    float f18 = f17 + f15;
                    f4 = f12;
                    if (uadVar3.m) {
                        f15 += f16;
                    } else {
                        f17 = cn.M(4.0f);
                    }
                    float f19 = f15 - f17;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - uadVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(or2.f(xyb.B(max2, 2.0f, 3.0f, max2 * max2), this.Q, uadVar3.q ? S3 : this.P));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f19, (f2 + uadVar3.i) - cn.M(40.0f), uadVar3.m ? f + uadVar3.h + uadVar3.k + cn.M(4.0f) : f + f18, f2 + uadVar3.i + cn.M(20.0f));
                    canvas2.drawText(uadVar3.a, f + uadVar3.h, f2 + uadVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.P);
                    uadVar3.n = f + uadVar3.h;
                    uadVar3.o = f2 + uadVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (uadVar3.b) {
                    boolean r = r(uadVar3);
                    float[] fArr = this.W2;
                    if (r) {
                        int indexOf = arrayList.indexOf(uadVar3);
                        int i5 = indexOf;
                        while (!q((uad) arrayList.get(i5))) {
                            i5++;
                        }
                        uad uadVar4 = (uad) arrayList.get(i5);
                        float f20 = this.P2;
                        float f21 = uadVar3.f + f20;
                        float f22 = U3;
                        float f23 = f21 + f22;
                        f9 = 0.5f;
                        float f24 = (f20 + uadVar3.g) - f22;
                        float f25 = this.O2;
                        c = 1;
                        float f26 = uadVar3.d + f25;
                        float f27 = T3;
                        float f28 = f25 + uadVar4.l + f27;
                        RectF rectF = this.U2;
                        rectF.set(f26 - f27, f23, f28, f24);
                        this.X2.rewind();
                        Path path = this.X2;
                        float f29 = V3;
                        uad uadVar5 = uadVar3;
                        path.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.X2);
                        int i6 = this.R;
                        float f30 = f23;
                        Paint paint = this.T2;
                        paint.setColor(i6);
                        paint.setAlpha((int) (Color.alpha(this.R) * f3));
                        int i7 = indexOf;
                        while (i7 <= i5) {
                            uad uadVar6 = (uad) arrayList.get(i7);
                            I(uadVar6, f11, fArr);
                            float f31 = fArr[1];
                            float f32 = fArr[0];
                            if (f31 - f32 < 0.5f) {
                                uadVar2 = uadVar5;
                                i = i5;
                                f10 = f30;
                            } else {
                                if (f32 <= uadVar6.d + 0.5f && i7 == indexOf) {
                                    f32 -= f27;
                                }
                                if (f31 >= uadVar6.l - 0.5f && i7 == i5) {
                                    f31 += f27;
                                }
                                float f33 = this.O2;
                                float f34 = f33 + f32;
                                float f35 = f33 + f31;
                                uadVar2 = uadVar5;
                                i = i5;
                                f10 = f30;
                                canvas2 = canvas;
                                canvas2.drawRect(f34, f10, f35, f24, paint);
                            }
                            i7++;
                            f30 = f10;
                            i5 = i;
                            uadVar5 = uadVar2;
                        }
                        uadVar = uadVar5;
                        canvas2.restore();
                    } else {
                        uadVar = uadVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    I(uadVar, f11, fArr);
                    if (Math.min(fArr[c], (uadVar.d + uadVar.k) + cn.M(4.0f)) - Math.max(fArr[0], uadVar.d - cn.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f36 = this.O2;
                        float f37 = fArr[0];
                        float f38 = uadVar.d;
                        if (f37 <= f38 + f9) {
                            f37 = f38 - cn.M(4.0f);
                        }
                        float f39 = f36 + f37;
                        float M2 = (this.P2 + uadVar.f) - cn.M(4.0f);
                        float f40 = this.O2;
                        float f41 = fArr[c];
                        if (f41 >= uadVar.l - f9) {
                            f41 = uadVar.d + uadVar.k + cn.M(4.0f);
                        }
                        canvas2.clipRect(f39, M2, f40 + f41, this.P2 + uadVar.g + cn.M(4.0f));
                        textPaint.setColor(S3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(uadVar.a, this.O2 + uadVar.d, this.P2 + uadVar.e, textPaint);
                        textPaint.setColor(this.P);
                        canvas2.restore();
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                    } else {
                        i3 = i4;
                        f12 = f4;
                        f13 = f5;
                        f14 = 0.0f;
                    }
                } else {
                    float f42 = this.O2 + uadVar3.d;
                    float f43 = this.P2 + uadVar3.e;
                    float f44 = f + uadVar3.h;
                    float f45 = f2 + uadVar3.i;
                    textPaint.setColor((this.H2 || !uadVar3.q) ? this.P : S3);
                    float f46 = 255.0f * f3 * f5;
                    float f47 = f45 - f43;
                    if (Math.abs(f47) > textPaint.getTextSize() * 1.9f) {
                        f8 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f6 = f11;
                        f7 = f5;
                        float j2 = ax2.j(interpolation, 0.25f, 0.55f, f7, 0.0f);
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (f46 * max3));
                            canvas2.drawText(uadVar3.a, f42, f43, textPaint);
                        }
                        if (j2 > 0.0f) {
                            textPaint.setAlpha((int) (f46 * j2));
                            canvas2.drawText(uadVar3.a, f44, f45, textPaint);
                        }
                        textPaint.setColor(this.P);
                        uadVar3.n = f44;
                        uadVar3.o = f45;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float z = rl4.z(f44, f42, interpolation, f42);
                        float f48 = (f47 * interpolation) + f43;
                        textPaint.setAlpha((int) f46);
                        canvas2.drawText(uadVar3.a, z, f48, textPaint);
                        textPaint.setColor(this.P);
                        uadVar3.n = z;
                        uadVar3.o = f48;
                    }
                }
                f13 = f7;
                f14 = f8;
                i3 = i4;
                f11 = f6;
                f12 = f4;
            }
        }
        float f49 = f11;
        float f50 = f12;
        textPaint.setAlpha(j38.d4);
        float f51 = cn.p;
        while (true) {
            int i8 = this.N2;
            int i9 = this.M2;
            bfbVar = this.Y2;
            if (i8 >= i9) {
                break;
            }
            float[] fArr2 = this.L2;
            int i10 = i8 * 3;
            if (fArr2[i10 + 2] > f49) {
                break;
            }
            this.N2 = i8 + 1;
            float f52 = f + fArr2[i10];
            float f53 = f2 + fArr2[i10 + 1];
            RectF rectF2 = this.l0;
            if (f53 >= rectF2.top && f53 <= rectF2.bottom) {
                double d = bfbVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((bfbVar.d() * 18.0f) + 8.0f) * f51;
                this.Y2.i((((float) Math.cos(d)) * d2) + f52, y50.y((float) Math.sin(d), d2, 0.7f, f53), f52, f53, ((bfbVar.d() * f50) + 0.8f) * 0.26f);
            }
        }
        if (f49 >= this.K2) {
            this.G2 = false;
            arrayList.clear();
            bfbVar.R = cn.M(10.0f);
        }
    }

    public final boolean J(uad uadVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = uadVar.f;
            M2 = uadVar.g;
        } else {
            M = uadVar.i - cn.M(14.0f);
            M2 = uadVar.i + cn.M(4.0f);
        }
        if (M2 >= this.n3 - cn.M(2.0f)) {
            return M <= (Math.max(1.0f, this.o3) + this.n3) + ((float) cn.M(2.0f));
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = ((i6b) r6).getBackgroundImage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r6 != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r17 = -16777216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        r10 = 8;
        r9 = android.graphics.Bitmap.createBitmap(8, 8, android.graphics.Bitmap.Config.ARGB_8888);
        r11 = new android.graphics.Canvas(r9);
        r12 = new android.graphics.Rect(r6.getBounds());
        r6.setBounds(0, 0, 8, 8);
        r6.draw(r11);
        r6.setBounds(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x006a, code lost:
    
        r11 = 0;
        r6 = 0;
        r13 = 0;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x006f, code lost:
    
        if (r6 >= r10) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0071, code lost:
    
        r17 = r5;
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0074, code lost:
    
        if (r5 >= r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0076, code lost:
    
        r18 = r9.getPixel(r5, r6);
        r13 = r13 + android.graphics.Color.green(r18);
        r15 = r15 + android.graphics.Color.blue(r18);
        r5 = r5 + 1;
        r11 = r11 + android.graphics.Color.red(r18);
        r10 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b0, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0095, code lost:
    
        r6 = r6 + 1;
        r5 = r17;
        r8 = 0;
        r10 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009d, code lost:
    
        r17 = r5;
        r9.recycle();
        r8 = android.graphics.Color.rgb((int) (r11 / 64), (int) (r13 / 64), (int) (r15 / 64));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b2, code lost:
    
        r17 = -16777216;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        int i;
        int i2;
        int i3 = l8c.X5;
        h8c h8cVar = this.b;
        int u0 = l8c.u0(i3, h8cVar);
        boolean c = yt3.c(u0);
        this.O = c;
        yt3 yt3Var = this.c;
        if (yt3Var.h != c) {
            yt3Var.h = c;
        }
        int i4 = -16777216;
        int u02 = l8c.u0(l8c.Je, h8cVar) | (-16777216);
        yt3.h(u02);
        m93 m93Var = ut3.M0;
        View view = this;
        while (true) {
            i = 0;
            if (view == null) {
                break;
            } else if (view instanceof i6b) {
                break;
            } else {
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
        if (i == 0) {
            i = -6440822;
        }
        yt3Var.g(i, u02);
        this.P = l8c.u0(l8c.Fe, h8cVar) | i2;
        boolean z = this.O;
        this.Q = z ? or2.f(0.12f, u02, -1) : ut3.x(u02, u0, z);
        Z3 = this.O ? cn.M(7.0f) : 0.0f;
        this.R = l8c.q1(this.O ? 0.18f : 0.14f, this.Q);
        S3 = this.Q;
        this.d.setColor(this.P);
        int i5 = l8c.Ge;
        int u03 = l8c.u0(i5, h8cVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(u03);
        this.S = Color.alpha(textPaint.getColor());
        this.Y0 = l8c.u0(i5, h8cVar) | i2;
        int u04 = l8c.u0(l8c.A6, h8cVar);
        TextPaint textPaint2 = this.n;
        textPaint2.setColor(u04);
        this.J.setColorFilter(new PorterDuffColorFilter(textPaint2.getColor(), PorterDuff.Mode.SRC_IN));
        this.x.setColor(u02);
        this.w.setColor(this.Q);
        this.r.setColor(this.O ? -651810255 : -335544321);
        this.s.setColor(this.O ? 654311423 : 335544320);
        io0 io0Var = this.K;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        io0 io0Var2 = this.L;
        if (io0Var2 != null) {
            io0Var2.updateColors();
        }
        this.U0 = null;
        this.P0 = null;
        this.I3 = null;
        this.J3 = null;
        this.o2 = null;
        this.b2 = null;
        textPaint.setShader(null);
        invalidate();
    }

    public final void M() {
        int i;
        int u0;
        int[] iArr;
        if (this.P0 == null) {
            int[] iArr2 = this.c.B;
            boolean z = this.O;
            h8c h8cVar = this.b;
            if (z) {
                i = l8c.Ge;
                u0 = yt3.d(l8c.u0(i, h8cVar));
            } else {
                i = l8c.Ge;
                u0 = l8c.u0(i, h8cVar);
            }
            int i2 = u0 | (-16777216);
            int e = this.O ? yt3.e(-7359233) : or2.f(0.55f, iArr2[0], iArr2[4]);
            int e2 = this.O ? yt3.e(-7411982) : or2.f(0.55f, iArr2[1], iArr2[4]);
            int e3 = this.O ? yt3.e(-4940545) : or2.f(0.55f, iArr2[2], iArr2[4]);
            if (this.O) {
                int e4 = yt3.e(-7359233);
                int e5 = yt3.e(-5650177);
                iArr = new int[]{or2.f(0.58f, i2, e4), or2.f(0.45f, i2, e5), or2.f(0.58f, i2, e4), or2.f(0.45f, i2, e5)};
            } else {
                int u02 = l8c.u0(i, h8cVar);
                int alpha = Color.alpha(u02);
                int[] iArr3 = new int[4];
                iArr3[0] = e;
                iArr3[1] = e2;
                iArr3[2] = e3;
                iArr3[3] = e;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = or2.p(or2.f(0.12f, u02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.P0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.S = j38.d2;
        }
        float M = cn.M(this.O ? 260.0f : 160.0f);
        Matrix matrix = this.Q0;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
        this.P0.setLocalMatrix(matrix);
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, this.f1)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    public final void c() {
        int u0 = l8c.u0(l8c.Je, this.b);
        if (u0 != this.s1) {
            this.s1 = u0;
            L();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        qra qraVar = this.a;
        float max = Math.max(0.0f, Math.min(1.0f, qraVar != null ? qraVar.C() : 0.0f));
        this.u1 = max;
        if (qraVar != null) {
            ebd ebdVar = (ebd) qraVar.e;
            if (ebdVar.e0 != null && Math.abs(max - ebdVar.h0) >= 0.002f) {
                ebdVar.h0 = max;
                if (max <= 0.002f) {
                    ebdVar.e0.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    ebdVar.e0.setLayerType(2, paint);
                }
            }
        }
        if (max <= 0.002f) {
            super.draw(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.draw(canvas);
        canvas.drawColor(Color.argb(Math.round(max * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
        canvas.restoreToCount(saveLayer);
    }

    public final void e(Canvas canvas, String str, float f) {
        RectF rectF = this.m0;
        float centerY = rectF.centerY();
        float M = rectF.left + cn.M(12.0f);
        int i = (int) M;
        ud udVar = this.J;
        udVar.setBounds(i, (int) (centerY - cn.M(12.0f)), cn.M(24.0f) + i, (int) (cn.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        udVar.setAlpha(i2);
        udVar.draw(canvas);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M + cn.M(6.0f) + cn.M(24.0f), ax2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.y1.isEmpty();
        Paint paint = this.z1;
        if (isEmpty) {
            this.y1.moveTo(-cn.O(3.8f), cn.O(1.9f));
            this.y1.lineTo(0.0f, -cn.O(1.9f));
            this.y1.lineTo(cn.O(3.8f), cn.O(1.9f));
            ds1.r(paint, Paint.Style.STROKE, 1.75f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M2 = (((rectF.right - cn.M(10.0f)) - cn.M(14.0f)) - cn.M(8.0f)) - cn.M(1.0f);
        this.B1 = M2;
        int q1 = l8c.q1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.A1;
        paint2.setColor(q1);
        canvas.drawRect(M2, rectF.centerY() - cn.M(10.0f), M2 + cn.M(1.0f), rectF.centerY() + cn.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - cn.M(10.0f)) - cn.M(7.0f), rectF.centerY());
        canvas.drawPath(this.y1, paint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        if (this.O) {
            LinearGradient linearGradient = this.o2;
            Paint paint = this.s2;
            Paint paint2 = this.r2;
            Paint paint3 = this.t2;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{yt3.e(-7447553), yt3.e(-13649665), yt3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
                this.o2 = linearGradient2;
                paint2.setShader(linearGradient2);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
                this.p2 = radialGradient;
                paint.setShader(radialGradient);
                LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
                this.q2 = linearGradient3;
                paint3.setShader(linearGradient3);
                paint3.setStyle(Paint.Style.STROKE);
            }
            float f5 = (j % 5000) / 5000.0f;
            Matrix matrix = this.v2;
            matrix.setTranslate(4.0f * f5, 0.0f);
            float f6 = 2.6f * f3;
            matrix.postScale(f6, f6);
            matrix.postRotate(35.0f);
            matrix.postTranslate(f, f2);
            this.o2.setLocalMatrix(matrix);
            int i = (int) (255.0f * f4);
            paint2.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint2);
            float sin = 0.06f * f3 * ((float) Math.sin(f5 * 3.141592653589793d * 2.0d));
            float f7 = 0.62f * f3;
            matrix.setScale(1.35f * f3, f7);
            matrix.postTranslate(f + sin, f2 - f7);
            this.p2.setLocalMatrix(matrix);
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint);
            matrix.setScale(f3, f3);
            matrix.postTranslate(f, f2);
            this.q2.setLocalMatrix(matrix);
            paint3.setStrokeWidth(Math.max(1.0f, cn.O(0.8f)));
            paint3.setAlpha(i);
            canvas.drawCircle(f, f2, f3 - cn.O(0.4f), paint3);
        }
    }

    public final void g(Canvas canvas, io0 io0Var, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        if (io0Var != null) {
            io0Var.s(height);
            io0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            io0Var.setAlpha((int) (f * 255.0f));
            io0Var.draw(canvas);
            return;
        }
        int i = this.O ? j38.t3 : j38.K3;
        Paint paint = this.r;
        paint.setAlpha((int) (i * f));
        canvas.drawRoundRect(rectF, height, height, paint);
    }

    public float getFieldBottomInWindow() {
        if (getVisibility() != 0 || getAlpha() < 0.05f) {
            return Float.NaN;
        }
        RectF rectF = this.l0;
        if (rectF.isEmpty() || getParent() == null) {
            return Float.NaN;
        }
        getLocationInWindow(new int[2]);
        return r1[1] + rectF.bottom;
    }

    public float getMaxTextHeight() {
        return this.v0;
    }

    public String getShownText() {
        return this.R0;
    }

    public final void h(Canvas canvas, RectF rectF, float f) {
        TextPaint textPaint;
        float f2;
        boolean z;
        if (this.W1 == null) {
            this.W1 = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
        }
        TextPaint textPaint2 = this.n;
        int color = textPaint2.getColor();
        float centerY = rectF.centerY();
        this.W1.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        float f3 = 255.0f * f;
        int i = (int) f3;
        this.W1.setAlpha(i);
        int M = (int) (rectF.left + cn.M(12.0f));
        int M2 = (int) (centerY - cn.M(9.0f));
        this.W1.setBounds(M, M2, cn.M(18.0f) + M, cn.M(18.0f) + M2);
        this.W1.draw(canvas);
        float M3 = (rectF.right - cn.M(13.0f)) - cn.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - cn.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M4 = rectF.left + cn.M(12.0f) + cn.M(18.0f) + cn.M(6.0f);
        boolean z2 = this.G1 == null && this.R1 < 0.99f;
        String str = this.F1;
        TextPaint textPaint3 = this.f2;
        if (z2) {
            f2 = 2.0f;
            if (this.a2 == null) {
                this.a2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
                textPaint3.setTypeface(textPaint2.getTypeface());
            }
            textPaint3.setTextSize(textPaint2.getTextSize());
            float measureText = textPaint2.measureText(str);
            float M5 = cn.M(36.0f);
            textPaint = textPaint3;
            float min = (Math.min(1.0f, (SystemClock.uptimeMillis() % 2200) / 1100.0f) * ((M5 * 2.0f) + measureText)) + (M4 - M5);
            Matrix matrix = this.e2;
            matrix.setScale(M5, 1.0f);
            matrix.postTranslate(min - (M5 / 2.0f), 0.0f);
            this.a2.setLocalMatrix(matrix);
            postInvalidateOnAnimation();
        } else {
            textPaint = textPaint3;
            f2 = 2.0f;
        }
        Paint.FontMetrics fontMetrics = textPaint2.getFontMetrics();
        float B = ax2.B(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z2 && this.O) {
            if (this.b2 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = or2.f(0.4f, color2, yt3.e(-7359233));
                z = z2;
                this.b2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, or2.f(0.28f, color2, yt3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z = z2;
            }
            float M6 = cn.M(200.0f);
            Matrix matrix2 = this.c2;
            matrix2.setScale(M6, 1.0f);
            matrix2.postTranslate((((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M6) + M4, 0.0f);
            this.b2.setLocalMatrix(matrix2);
            Typeface typeface = textPaint2.getTypeface();
            TextPaint textPaint4 = this.d2;
            textPaint4.setTypeface(typeface);
            textPaint4.setTextSize(textPaint2.getTextSize());
            textPaint4.setShader(this.b2);
            textPaint4.setAlpha((int) ((1.0f - this.R1) * 0.62f * f3));
            canvas.drawText(str, M4, B, textPaint4);
            float f5 = this.R1;
            if (f5 > 0.01f && this.G1 != null) {
                textPaint2.setAlpha((int) (f5 * f3));
                canvas.drawText(this.K1, M4, B, textPaint2);
            }
        } else {
            z = z2;
            textPaint2.setAlpha((int) xyb.A(this.R1, 0.5f, 0.5f, f3));
            String str2 = this.K1;
            if (str2 == null) {
                str2 = str;
            }
            canvas.drawText(str2, M4, B, textPaint2);
        }
        if (z && SystemClock.uptimeMillis() % 2200 < 1100) {
            TextPaint textPaint5 = textPaint;
            textPaint5.setShader(this.a2);
            textPaint5.setAlpha((int) ((1.0f - this.R1) * f3 * 0.55f));
            canvas.drawText(str, M4, B, textPaint5);
        }
        textPaint2.setAlpha(alpha);
        canvas.restore();
        boolean isEmpty = this.y1.isEmpty();
        Paint paint = this.z1;
        if (isEmpty) {
            this.y1.moveTo(-cn.O(3.8f), cn.O(1.9f));
            this.y1.lineTo(0.0f, -cn.O(1.9f));
            this.y1.lineTo(cn.O(3.8f), cn.O(1.9f));
            ds1.r(paint, Paint.Style.STROKE, 1.75f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        paint.setColor(color);
        paint.setAlpha(i);
        canvas.save();
        canvas.translate(M3, centerY);
        canvas.drawPath(this.y1, paint);
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float f4;
        float f5;
        this.R1 = a(this.R1, this.G1 != null ? 1.0f : 0.0f, f2, 0.09f);
        this.K1 = this.G1;
        String str = this.J1;
        int i = this.Z1;
        RectF rectF = this.l0;
        TextPaint textPaint = this.n;
        if (str != null) {
            f3 = 6.0f;
            f4 = 22.0f;
            if (textPaint.measureText(this.G1) + cn.M(6.0f) + cn.M(18.0f) + cn.M(12.0f) + cn.M(8.0f) + cn.M(8.0f) + cn.M(13.0f) > (rectF.right - (((rectF.left + cn.M(2.0f)) + i) + cn.M(8.0f))) - ((this.V || !z) ? 0.0f : (textPaint.measureText(xo6.M0(2131745193, null)) + (cn.M(8.0f) + (cn.M(22.0f) + (cn.M(12.0f) + cn.M(8.0f))))) + cn.M(16.0f))) {
                this.K1 = this.J1;
            }
        } else {
            f3 = 6.0f;
            f4 = 22.0f;
        }
        String str2 = this.K1;
        if (str2 == null) {
            str2 = this.F1;
        }
        float measureText = textPaint.measureText(str2);
        float f6 = this.Q1;
        if (f6 > 0.0f) {
            measureText = a(f6, measureText, f2, 0.11f);
        }
        this.Q1 = measureText;
        float M = cn.M(36.0f);
        float M2 = rectF.top - cn.M(8.0f);
        float f7 = this.L1;
        float B = xyb.B(f7, 2.0f, 3.0f, f7 * f7);
        int color = textPaint.getColor();
        float M3 = rectF.left + cn.M(2.0f);
        float f8 = M2 - M;
        RectF rectF2 = this.U1;
        rectF2.set(M3, f8, i + M3, M2);
        io0 io0Var = this.h2;
        qra qraVar = this.a;
        if (io0Var == null) {
            this.h2 = qraVar.n(this);
        }
        canvas.save();
        float f9 = 1.0f - B;
        canvas.translate(0.0f, cn.M(f3) * f9);
        float f10 = (B * 0.1f) + 0.9f;
        float B2 = xyb.B(this.N1, 0.06f, 1.0f, f10);
        canvas.scale(B2, B2, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.h2, rectF2, f);
        Drawable drawable = this.X1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
            this.X1 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        this.X1.setAlpha((int) (f * 255.0f));
        int centerX = (int) rectF2.centerX();
        int centerY = (int) rectF2.centerY();
        int M4 = cn.M(18.5f);
        float f11 = M4 / 2.0f;
        float f12 = centerX - f11;
        float f13 = centerY - f11;
        this.X1.setBounds(Math.round(f12), Math.round(f13), Math.round(f12) + M4, Math.round(f13) + M4);
        float O = cn.O(0.05f);
        int i2 = 0;
        while (i2 < 4) {
            canvas.save();
            canvas.translate(i2 == 0 ? -O : i2 == 1 ? O : 0.0f, i2 == 2 ? -O : i2 == 3 ? O : 0.0f);
            this.X1.draw(canvas);
            canvas.restore();
            i2++;
        }
        canvas.restore();
        float M5 = rectF2.right + cn.M(8.0f);
        float s = s() + M5;
        RectF rectF3 = this.T1;
        rectF3.set(M5, f8, s, M2);
        if (this.S1) {
            s = rectF2.right;
        } else if (this.v1) {
            s = Math.max(s, this.w1.right);
        }
        float max = Math.max(0.0f, 1.0f - (this.c0 * 2.0f));
        if (max < 0.01f && !this.S1) {
            rectF3.setEmpty();
        }
        if (!this.v1 || this.S1) {
            f5 = 0.01f;
            if (!this.S1 && max >= 0.01f) {
                float f14 = max * f;
                if (this.g2 == null) {
                    this.g2 = qraVar.n(this);
                }
                canvas.save();
                canvas.translate(0.0f, cn.M(f3) * f9);
                float B3 = xyb.B(this.M1, 0.04f, 1.0f, f10);
                canvas.scale(B3, B3, rectF3.left + cn.M(18.0f), rectF3.bottom);
                if (!this.r1) {
                    g(canvas, this.g2, rectF3, f14);
                    h(canvas, rectF3, f14);
                }
                canvas.restore();
            }
        } else {
            f5 = 0.01f;
            float v = ds1.v(this.c0, 0.5f, 1.0f, 0.0f);
            if (v > 0.0f) {
                canvas.save();
                canvas.clipPath(this.x1);
                h(canvas, rectF3, xyb.B(v, 2.0f, 3.0f, f * v * v));
                canvas.restore();
            }
        }
        float a = a(this.P1, z ? 1.0f : 0.0f, f2, 0.06f);
        this.P1 = a;
        RectF rectF4 = this.V1;
        if (a <= f5 || this.O3) {
            if (this.O3) {
                return;
            }
            rectF4.setEmpty();
            return;
        }
        String M0 = xo6.M0(2131745193, null);
        float M6 = s + cn.M(8.0f);
        if (this.c0 > 0.0f) {
            RectF rectF5 = this.m0;
            if (!rectF5.isEmpty()) {
                this.k2 = ((cn.M(36.0f) + cn.M(f3)) * this.B2) + rectF5.right + cn.M(8.0f);
                this.l2 = rectF5.bottom;
            } else if (!this.C1 || Float.isNaN(this.k2)) {
                this.k2 = rectF2.right + cn.M(8.0f);
                this.l2 = M2;
            }
            float f15 = this.c0;
            float B4 = xyb.B(f15, 2.0f, 3.0f, f15 * f15);
            M6 = rl4.z(this.k2, M6, B4, M6);
            M2 = rl4.z(this.l2, M2, B4, M2);
        } else {
            this.k2 = Float.NaN;
        }
        rectF4.set(M6, M2 - M, D() + M6, M2);
        if (this.i2 == null) {
            this.i2 = qraVar.n(this);
        }
        float f16 = this.P1;
        float B5 = xyb.B(f16, 2.0f, 3.0f, f16 * f16);
        float f17 = f16 * f;
        canvas.save();
        float B6 = xyb.B(this.O1, 0.04f, 1.0f, (B5 * 0.4f) + 0.6f);
        canvas.scale(B6, B6, rectF4.left, rectF4.centerY());
        g(canvas, this.i2, rectF4, f17);
        Drawable drawable2 = this.Y1;
        if (drawable2 == null) {
            drawable2 = getContext().getResources().getDrawable(R.drawable.voice_field_send_text).mutate();
            this.Y1 = drawable2;
        }
        drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (f17 * 255.0f);
        this.Y1.setAlpha(i3);
        int M7 = (int) (rectF4.left + cn.M(12.0f));
        int centerY2 = (int) (rectF4.centerY() - cn.M(11.0f));
        this.Y1.setBounds(M7, centerY2, cn.M(f4) + M7, cn.M(f4) + centerY2);
        this.Y1.draw(canvas);
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i3);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(M0, rectF4.left + cn.M(12.0f) + cn.M(f4) + cn.M(8.0f), ax2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
        textPaint.setAlpha(alpha);
        canvas.restore();
    }

    public final void j(Canvas canvas, float f) {
        float f2;
        float f3;
        float M;
        float f4 = this.c0;
        float M2 = cn.M(36.0f);
        String M0 = xo6.M0(this.x2 ? 2131744774 : 2131744775, null);
        float m = m();
        RectF rectF = this.l0;
        float M3 = rectF.left + cn.M(2.0f);
        float M4 = rectF.top - cn.M(8.0f);
        qra qraVar = this.a;
        boolean G = qraVar.G();
        int i = this.Z1;
        if (G) {
            float M5 = i + M3 + cn.M(8.0f);
            f2 = 2.0f;
            if (D() + m() + ((!this.y2 || this.x2) ? 0 : cn.M(36.0f) + cn.M(6.0f)) + cn.M(8.0f) + M5 <= rectF.right - cn.M(56.0f)) {
                M3 = M5;
                M = 0.0f;
            } else {
                M = cn.M(8.0f) + M2;
            }
            if (Float.isNaN(this.D1)) {
                this.D1 = M3;
                this.E1 = M;
            } else if (this.V) {
                this.D1 = a(this.D1, M3, 0.016f, 0.07f);
                this.E1 = a(this.E1, M, 0.016f, 0.07f);
                if (Math.abs(this.D1 - M3) > 0.5f || Math.abs(this.E1 - M) > 0.5f) {
                    postInvalidateOnAnimation();
                }
            }
            if (this.c0 < 0.01f) {
                this.D1 = Float.NaN;
            }
            if (!Float.isNaN(this.D1)) {
                M3 = this.D1;
            }
            if (!Float.isNaN(this.D1)) {
                M = this.E1;
            }
            M4 -= M;
        } else {
            f2 = 2.0f;
        }
        RectF rectF2 = this.m0;
        rectF2.set(M3, M4 - M2, M3 + m, M4);
        if (!qraVar.G() || this.S1 || this.r1) {
            f3 = 0.04f;
        } else {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + cn.M(f2)) + i) + cn.M(8.0f))) < 1.0f && Math.abs(M4 - (rectF.top - cn.M(8.0f))) < 1.0f) {
                this.v1 = true;
                float B = xyb.B(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * B) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.w1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.f0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + cn.M(18.0f), rectF2.bottom);
                io0 io0Var = this.L;
                if (io0Var == null) {
                    io0Var = qraVar.n(this);
                    this.L = io0Var;
                }
                g(canvas, io0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.x1.rewind();
                    this.x1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.x1);
                    e(canvas, M0, xyb.B(max, 2.0f, 3.0f, f * max * max));
                    canvas.restore();
                }
                canvas.restore();
                return;
            }
        }
        float f9 = 1.0f - f4;
        float pow = 1.0f - ((float) Math.pow(f9, 3.0d));
        float min = 1.0f - Math.min(1.0f, f4 / 0.55f);
        float sin = ((((float) Math.sin(Math.min(1.0f, f4 / 0.8f) * 3.141592653589793d)) * 0.07f * f9) + ((1.0f - (min * min)) * 0.38f) + 0.62f) * M2;
        float f10 = M2 * 0.62f;
        float max2 = Math.max(sin, ((rectF2.width() - f10) * pow) + f10);
        float min2 = Math.min(1.0f, f4 * 3.0f) * f;
        float max3 = Math.max(0.0f, Math.min(1.0f, (f4 - 0.62f) / 0.38f)) * f;
        boolean z = this.V;
        RectF rectF4 = this.o0;
        if (z) {
            float f11 = rectF2.left;
            float f12 = rectF2.bottom;
            rectF4.set(f11, f12 - sin, max2 + f11, f12);
        } else {
            float width = rectF2.width();
            float B2 = xyb.B(f4, 2.0f, 3.0f, f4 * f4);
            float f13 = f * B2;
            float f14 = (B2 * 0.1f) + 0.9f;
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            float f15 = (width * f14) / 2.0f;
            float f16 = (M2 * f14) / 2.0f;
            rectF4.set(centerX - f15, centerY - f16, centerX + f15, centerY + f16);
            min2 = f13;
            max3 = min2;
        }
        float f17 = 1.0f - (this.f0 * f3);
        canvas.save();
        canvas.scale(f17, f17, rectF2.left + cn.M(18.0f), rectF2.bottom);
        float height = rectF4.height() / 2.0f;
        if (this.L != null) {
            if (Math.abs(this.N - height) > 0.5f) {
                this.N = height;
                this.L.s(height);
            }
            this.L.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            this.L.setAlpha((int) (min2 * 255.0f));
            this.L.draw(canvas);
        } else {
            int i2 = this.O ? j38.t3 : j38.K3;
            Paint paint = this.r;
            paint.setAlpha((int) (i2 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint);
            int i3 = this.O ? 38 : 20;
            Paint paint2 = this.s;
            paint2.setAlpha((int) (i3 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint2);
        }
        if (max3 > 0.0f) {
            e(canvas, M0, max3);
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f) {
        float a = a(this.B2, (!this.y2 || this.x2) ? 0.0f : 1.0f, 0.016f, 0.06f);
        this.B2 = a;
        RectF rectF = this.D2;
        if (a < 0.01f) {
            rectF.setEmpty();
            return;
        }
        Drawable drawable = this.E2;
        qra qraVar = this.a;
        if (drawable == null) {
            this.E2 = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
            io0 n = qraVar.n(this);
            this.F2 = n;
            if (n != null) {
                n.s(cn.M(18.0f));
            }
        }
        float M = cn.M(36.0f);
        RectF rectF2 = this.m0;
        rectF.set(rectF2.right + cn.M(6.0f), rectF2.top, rectF2.right + cn.M(6.0f) + M, rectF2.top + M);
        float j = ax2.j(this.c0, 0.62f, 0.38f, 1.0f, 0.0f);
        float f2 = this.B2;
        float f3 = f * f2 * j;
        if (f3 >= 0.01f) {
            float y = (1.0f - (this.C2 * 0.06f)) * y50.y(f2, 0.3f, j, 0.7f);
            canvas.save();
            canvas.scale(y, y, rectF.centerX(), rectF.centerY());
            io0 io0Var = this.F2;
            if (io0Var != null) {
                io0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.F2.setAlpha((int) (255.0f * f3));
                this.F2.draw(canvas);
            } else {
                int i = this.O ? j38.t3 : j38.K3;
                Paint paint = this.r;
                paint.setAlpha((int) (i * f3));
                float f4 = M / 2.0f;
                canvas.drawRoundRect(rectF, f4, f4, paint);
            }
            ((ebd) qraVar.e).b.getClass();
            this.E2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = cn.M(24.0f) / 2.0f;
            this.E2.setBounds((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
            this.E2.setAlpha((int) (Color.alpha(r0) * f3));
            this.E2.draw(canvas);
            canvas.restore();
            float f5 = this.B2;
            if (f5 <= 0.01f || f5 >= 0.99f) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.u2;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float A = xyb.A(f4, 0.3f, 0.7f, cn.O(8.5f));
        RectF rectF = this.w2;
        rectF.set(f - A, f2 - A, f + A, f2 + A);
        long j2 = j - this.n2;
        float f5 = ((j2 % 1400) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f5);
        float B = xyb.B(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f5 - 1.0f);
        float f6 = ((j2 / 1400) % 18) * 220.0f;
        float B2 = (xyb.B(max, 2.0f, 3.0f, max * max) * 220.0f) + f6;
        canvas.drawArc(rectF, (((((j2 % 6000) / 6000.0f) * 360.0f) * 5.0f) + B2) % 360.0f, (((B * 220.0f) + f6) + 30.0f) - B2, false, paint);
    }

    public final float m() {
        return this.n.measureText(xo6.M0(this.x2 ? 2131744774 : 2131744775, null)) + cn.M(6.0f) + cn.M(24.0f) + cn.M(12.0f) + cn.M(12.0f) + cn.M(1.0f) + cn.M(8.0f) + cn.M(14.0f) + cn.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.i1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((tad) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(uad uadVar, ArrayList arrayList, int i) {
        if (arrayList == null || i >= arrayList.size()) {
            return;
        }
        float[] fArr = (float[]) arrayList.get(i);
        if (Float.isNaN(fArr[0])) {
            return;
        }
        float f = fArr[1] - this.m3;
        float f2 = uadVar.e;
        float f3 = f - f2;
        uadVar.d = fArr[0] - this.l3;
        uadVar.e = f2 + f3;
        uadVar.f += f3;
        uadVar.g += f3;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x03a7, code lost:
    
        if ((r8 - r73.h1) >= 34) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0ff2, code lost:
    
        if (java.lang.Math.abs(r7.n1 - (r7.o1 ? 1.0f : 0.0f)) <= 0.01f) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x1034, code lost:
    
        if (java.lang.Math.abs(r7.P1 - (r12 ? 1.0f : 0.0f)) <= 0.01f) goto L590;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0704 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0b28  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0b78  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0bc4  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0c87  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0ca3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0caa  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0cfa  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0e72  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0e93  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0ea4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0ec6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0ee1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0ef6  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0f08  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0f18  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0f71  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0fa6  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0f55  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0f0b  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0ef9  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0ee7  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0e96  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0e88  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x045d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        long j;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        long j2;
        TextPaint textPaint;
        float f6;
        float a;
        float f7;
        TextPaint textPaint2;
        float x;
        float f8;
        float max;
        long j3;
        float f9;
        RectF rectF;
        float f10;
        float f11;
        float f12;
        RectF rectF2;
        float f13;
        TextPaint textPaint3;
        float f14;
        float f15;
        long j4;
        float f16;
        float f17;
        ArrayList arrayList;
        RectF rectF3;
        ArrayList arrayList2;
        float f18;
        boolean z;
        long j5;
        Canvas canvas2;
        qra qraVar;
        boolean z2;
        float f19;
        vad vadVar;
        bfb bfbVar;
        boolean z3;
        float f20;
        vad vadVar2;
        qra qraVar2;
        float f21;
        boolean z4;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        long j6;
        Canvas canvas3;
        int i;
        float f27;
        float f28;
        boolean z5;
        float f29;
        int i2;
        int i3;
        float f30;
        TextPaint textPaint4;
        float f31;
        float f32;
        float f33;
        TextPaint textPaint5;
        Canvas canvas4;
        TextPaint textPaint6;
        Canvas canvas5;
        float f34;
        int i4;
        int i5;
        StaticLayout staticLayout;
        float M;
        float f35;
        float M2;
        float f36;
        float f37;
        Canvas canvas6;
        float f38;
        float f39;
        ArrayList arrayList3;
        int save;
        float a2;
        float interpolation;
        c();
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.i0 == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis - r2) / 1000.0f);
        this.i0 = uptimeMillis;
        W3 = uptimeMillis;
        X3 = this.Q;
        Y3 = this.P;
        boolean z6 = this.T;
        float f40 = this.b0;
        float A = z6 ? yz6.A(min, 0.3f, f40, 1.0f) : ds1.v(min, 0.26f, f40, 0.0f);
        this.b0 = A;
        boolean z7 = this.T;
        byte b = 0;
        qra qraVar3 = this.a;
        if (!z7 && A <= 0.0f) {
            qraVar3.T(Float.NaN, 0.0f);
            this.i0 = 0L;
            this.p0 = false;
            post(new rad(this, b));
            return;
        }
        boolean z8 = this.V;
        float f41 = this.c0;
        this.c0 = z8 ? yz6.A(min, 0.32f, f41, 1.0f) : ds1.v(min, 0.2f, f41, 0.0f);
        this.d0 = a(this.d0, (this.U && this.T) ? 1.0f : 0.0f, min, 0.14f);
        float f42 = this.x2 ? 0.55f : this.W;
        float f43 = this.a0;
        this.a0 = a(f43, f42, min, f42 > f43 ? 0.12f : 0.4f);
        this.e0 = a(this.e0, this.h0 == 0 ? 1.0f : 0.0f, min, 0.05f);
        float f44 = this.f0;
        int i6 = this.h0;
        this.f0 = a(f44, (i6 == 1 || i6 == 4) ? 1.0f : 0.0f, min, 0.05f);
        this.C2 = a(this.C2, this.h0 == 5 ? 1.0f : 0.0f, min, 0.05f);
        this.g0 = a(this.g0, this.h0 == 2 ? 1.0f : 0.0f, min, 0.05f);
        boolean z9 = qraVar3.y() >= 0.0f;
        float M3 = cn.M(16.0f);
        boolean z10 = this.V;
        float f45 = R3;
        float M4 = M3 + ((!z10 || (!z9 && this.R0.isEmpty()) || !qraVar3.m()) ? 0.0f : (((Q3 * 2.0f) + f45) + cn.M(8.0f)) - cn.M(16.0f));
        boolean z11 = this.V;
        RectF rectF4 = this.k0;
        boolean z12 = qraVar3.z(rectF4, z11);
        boolean z13 = this.p0;
        if (z12) {
            if (!z13) {
                float f46 = rectF4.left;
                this.A0 = f46;
                this.q0 = f46;
                float f47 = rectF4.right;
                this.B0 = f47;
                this.r0 = f47;
                this.s0 = rectF4.bottom;
                this.C0 = M4;
                this.w0 = M4;
                this.D0 = 0L;
            }
            if (Math.abs(rectF4.left - this.A0) > 1.0f || Math.abs(rectF4.right - this.B0) > 1.0f || Math.abs(M4 - this.C0) > 1.0f) {
                this.x0 = this.q0;
                this.y0 = this.r0;
                this.z0 = this.w0;
                this.A0 = rectF4.left;
                this.B0 = rectF4.right;
                this.C0 = M4;
                this.D0 = uptimeMillis;
            }
            j = 0;
            float min2 = this.D0 == 0 ? 1.0f : Math.min(1.0f, (uptimeMillis - r10) / 320.0f);
            float pow = 1.0f - ((float) Math.pow(1.0f - min2, 3.0d));
            float f48 = this.x0;
            float f49 = this.A0;
            this.q0 = rl4.z(f49, f48, pow, f48);
            float f50 = this.y0;
            float f51 = this.B0;
            this.r0 = rl4.z(f51, f50, pow, f50);
            float f52 = this.z0;
            float f53 = this.C0;
            this.w0 = rl4.z(f53, f52, pow, f52);
            if (min2 >= 1.0f) {
                this.q0 = f49;
                this.r0 = f51;
                this.w0 = f53;
            }
            this.t1 = Math.abs(rectF4.bottom - this.s0) > 0.5f;
            this.s0 = rectF4.bottom;
        } else {
            j = 0;
            if (!z13) {
                postInvalidateOnAnimation();
                return;
            }
        }
        float D = qraVar3.D();
        TextPaint textPaint7 = this.d;
        float abs = Math.abs(textPaint7.getTextSize() - D);
        TextPaint textPaint8 = this.e;
        if (abs > 0.5f) {
            textPaint7.setTextSize(D);
            textPaint8.setTextSize(D);
            this.U0 = null;
            this.f1 = 0;
        }
        boolean z14 = qraVar3.y() >= 0.0f;
        boolean z15 = z14 || !this.R0.isEmpty();
        float f54 = this.c0;
        float B = xyb.B(f54, 2.0f, 3.0f, f54 * f54);
        float M5 = cn.M(16.0f);
        float f55 = this.w0;
        float f56 = ((this.B0 - this.A0) - M5) - this.C0;
        long j7 = this.D0;
        boolean z16 = j7 == j || uptimeMillis - j7 >= 320;
        if (this.V || !z16 || uptimeMillis - this.F0 <= 250) {
            f = f56;
        } else {
            f = f56;
            this.E0 = f;
        }
        float M6 = cn.M(40.0f);
        float f57 = this.E0;
        if (f57 > 0.0f) {
            f2 = B;
            f = Math.min(f57, f + (this.V ? 0 : cn.M(400.0f)));
        } else {
            f2 = B;
        }
        int max2 = (int) Math.max(M6, f);
        if (Math.abs(max2 - this.f1) > 1) {
            this.f1 = max2;
            this.U0 = null;
            C();
        }
        StaticLayout staticLayout2 = this.U0;
        TextPaint textPaint9 = this.f;
        if (staticLayout2 == null) {
            this.U0 = b(xo6.L0(2131744763), textPaint8);
            int u0 = l8c.u0(l8c.Ge, this.b);
            textPaint9.setTextSize(textPaint8.getTextSize());
            if (this.O) {
                u0 = or2.f(0.3f, yt3.d(u0) | (-16777216), yt3.e(-7359233));
            }
            textPaint9.setColor(u0);
            this.h = Color.alpha(textPaint9.getColor());
            this.V0 = b(xo6.L0(2131744757), textPaint9);
        }
        float height = this.U0.getHeight();
        float f58 = height * 6.0f;
        this.v0 = f58;
        float C = ax2.C(cn.M(44.0f), height, 2.0f, cn.M(6.0f));
        float y = qraVar3.y();
        if (y >= 0.0f) {
            f3 = Math.max(height, y);
        } else {
            f3 = this.S0 != null ? r3.getHeight() : height;
        }
        float min3 = Math.min(f3, f58);
        float max3 = Math.max(cn.M(44.0f), (C * 2.0f) + min3);
        float f59 = f3;
        if (this.p0) {
            float f60 = this.H0;
            if (f60 >= 0.0f) {
                if (Math.abs(max3 - f60) > 0.5f) {
                    if (Math.abs(max3 - this.g1) > 0.5f) {
                        this.g1 = max3;
                        this.h1 = uptimeMillis;
                    }
                    boolean z17 = this.a3;
                    if (z17 || this.G2) {
                        f4 = min3;
                    } else {
                        f4 = min3;
                    }
                    this.G0 = this.t0;
                    this.H0 = max3;
                    this.I0 = z17 ? Math.max(uptimeMillis, this.c3) : this.G2 ? this.J2 : uptimeMillis;
                    this.I2 = !this.a3 && this.G2;
                    this.g1 = -1.0f;
                } else {
                    f4 = min3;
                    this.g1 = -1.0f;
                }
                if (this.H0 < 0.0f) {
                    j2 = uptimeMillis;
                    float x2 = yz6.x(j2 - this.I0, this.a3 ? this.d3 : 320L, 1.0f, 0.0f);
                    if (this.I2) {
                        textPaint = textPaint7;
                        float f61 = (j2 - this.I0) / 1000.0f;
                        f5 = max3;
                        interpolation = this.V2.getInterpolation(ax2.j(f61, 0.08f, 0.4f, 1.0f, 0.0f));
                        if (f61 >= 0.48000002f) {
                            this.I2 = false;
                        }
                    } else {
                        f5 = max3;
                        textPaint = textPaint7;
                        interpolation = this.a3 ? b4.getInterpolation(x2) : 1.0f - ((float) Math.pow(1.0f - x2, 3.0d));
                    }
                    float f62 = this.G0;
                    this.t0 = rl4.z(this.H0, f62, interpolation, f62);
                } else {
                    f5 = max3;
                    j2 = uptimeMillis;
                    textPaint = textPaint7;
                }
                this.p0 = true;
                this.M0 = Math.max(0.0f, f59 - f4);
                if (!Float.isNaN(this.J0) && !this.N0 && this.J0 >= this.M0 - cn.M(4.0f)) {
                    this.J0 = Float.NaN;
                }
                boolean isNaN = Float.isNaN(this.J0);
                float f63 = this.M0;
                float max4 = !isNaN ? f63 : Math.max(0.0f, Math.min(f63, this.J0));
                if (this.N0) {
                    f6 = min;
                    a = a(this.u0, max4, f6, 0.12f);
                } else {
                    a = max4;
                    f6 = min;
                }
                this.u0 = a;
                float f64 = this.q0;
                float f65 = this.s0;
                float f66 = f65 - this.t0;
                float f67 = this.r0;
                RectF rectF5 = this.l0;
                rectF5.set(f64, f66, f67, f65);
                float min4 = Math.min(cn.M(22.0f), this.t0 / 2.0f);
                float f68 = this.b0;
                float f69 = max4;
                float B2 = xyb.B(f68, 2.0f, 3.0f, f68 * f68);
                this.L3 = a(this.L3, (this.T || !qraVar3.L()) ? 0.0f : 1.0f, f6, 0.04f);
                float f70 = !this.T ? B2 : B2 * B2;
                canvas.save();
                float f71 = f70;
                float B3 = xyb.B(this.g0, 0.015f, 1.0f, (B2 * 0.06f) + 0.94f);
                if (this.T) {
                    f7 = 0.08f;
                    canvas.scale((B2 * 0.08f) + 0.92f, (B2 * 0.65f) + 0.35f, rectF5.centerX(), rectF5.bottom);
                } else {
                    canvas.translate(0.0f, (1.0f - B2) * cn.M(10.0f));
                    canvas.scale(B3, B3, rectF5.left + cn.M(24.0f), rectF5.bottom);
                    f7 = 0.08f;
                }
                if (this.K == null) {
                    if (Math.abs(this.M - min4) > 0.5f) {
                        this.M = min4;
                        this.K.s(min4);
                    }
                    textPaint2 = textPaint9;
                    this.K.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    this.K.setAlpha((int) (f71 * 255.0f));
                    this.K.draw(canvas);
                } else {
                    textPaint2 = textPaint9;
                    int i7 = this.O ? j38.t3 : j38.K3;
                    Paint paint = this.r;
                    paint.setAlpha((int) (i7 * f71));
                    canvas.drawRoundRect(rectF5, min4, min4, paint);
                    int i8 = this.O ? 38 : 20;
                    Paint paint2 = this.s;
                    paint2.setAlpha((int) (i8 * f71));
                    canvas.drawRoundRect(rectF5, min4, min4, paint2);
                }
                this.A2 = a(this.A2, !this.x2 ? 1.0f : 0.0f, f6, 0.12f);
                if (!this.a3 || this.b3) {
                    long j8 = this.c3 + ((long) (this.d3 * 0.87f));
                    x = yz6.x(j2 - j8, 580.0f, 1.0f, 0.0f);
                    float f72 = this.e3;
                    float max5 = j2 >= j8 ? Math.max(f72, Math.min(1.0f, (f6 / 0.12f) + f72)) : Math.min(f72, 1.0f - a4.getInterpolation(x));
                    this.e3 = max5;
                    if (x >= 1.0f) {
                        this.e3 = 0.0f;
                        this.b3 = false;
                        max5 = 0.0f;
                    }
                    f8 = max5;
                } else {
                    f8 = a(this.e3, 0.0f, f6, 0.18f);
                    this.e3 = f8;
                }
                max = Math.max(this.d0, Math.max(this.A2, f8) * 0.85f) * f71;
                if (!this.O || this.d0 >= 0.5f) {
                    if (this.a3) {
                        j3 = j2;
                        if (this.b3) {
                            f9 = 1.0f;
                        }
                    } else {
                        j3 = j2;
                        float A2 = A(j3);
                        this.b3 = true;
                        f9 = A2;
                    }
                    if (max > 0.002f) {
                        yt3 yt3Var = this.c;
                        yt3Var.i();
                        yt3Var.H = dg9.d(1.0f, this.d0, Math.max(this.A2, this.e3), 1.0f);
                        f10 = f7;
                        f11 = f5;
                        f12 = f2;
                        rectF2 = rectF4;
                        f13 = f71;
                        textPaint3 = textPaint2;
                        f15 = 0.4f;
                        j4 = j3;
                        f16 = f58;
                        f17 = f4;
                        f14 = 0.06f;
                        this.c.b(min4, max, f9, this.a0, canvas, rectF5);
                        rectF = rectF5;
                    } else {
                        rectF = rectF5;
                        f10 = f7;
                        f11 = f5;
                        f12 = f2;
                        rectF2 = rectF4;
                        f13 = f71;
                        textPaint3 = textPaint2;
                        f14 = 0.06f;
                        f15 = 0.4f;
                        j4 = j3;
                        f16 = f58;
                        f17 = f4;
                    }
                    float f73 = rectF.left + M5;
                    qraVar3.V(f73, rectF.top + C, Math.min(rectF.right - f55, this.f1 + f73), rectF.bottom - C);
                    boolean m = qraVar3.m();
                    boolean M7 = qra.M();
                    this.W0 = a(this.W0, (!this.V && z15 && m) ? 1.0f : 0.0f, f6, f14);
                    this.X0 = a(this.X0, M7 ? 1.0f : 0.0f, f6, 0.05f);
                    float min5 = Math.min(1.0f, this.W0) * 0.65f;
                    float f74 = this.X0;
                    float f75 = 1.0f - ((1.0f - ((3.0f - (f74 * 2.0f)) * (f74 * f74))) * min5);
                    qraVar3.U(f75);
                    arrayList = this.l1;
                    if (!z14 || this.N3) {
                        rectF3 = rectF;
                        arrayList2 = arrayList;
                        f18 = B2;
                        z = z14;
                        j5 = j4;
                        canvas2 = canvas;
                        qraVar = qraVar3;
                        z2 = z15;
                        f19 = f13;
                        vadVar = this;
                    } else {
                        if (f75 < 0.995f) {
                            arrayList2 = arrayList;
                            rectF3 = rectF;
                            canvas3 = canvas;
                            i = canvas3.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, (int) (f75 * 255.0f), 31);
                        } else {
                            rectF3 = rectF;
                            arrayList2 = arrayList;
                            canvas3 = canvas;
                            i = -1;
                        }
                        canvas3.save();
                        canvas3.clipRect(rectF3.left, rectF3.top + cn.M(2.0f), rectF3.right, rectF3.bottom - cn.M(2.0f));
                        float f76 = this.M0;
                        float f77 = this.u0;
                        float f78 = f76 - f77;
                        boolean z18 = f77 > 1.0f || f78 > 1.0f;
                        int saveLayer = z18 ? canvas3.saveLayer(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, null) : -1;
                        float f79 = rectF3.left + M5;
                        float f80 = rectF3.top + C;
                        float f81 = this.u0;
                        float f82 = f80 - f81;
                        this.l3 = f79;
                        this.m3 = f82;
                        this.n3 = f81;
                        this.o3 = f17;
                        if (this.T0 != null) {
                            f27 = 1.0f;
                            f28 = Math.min(1.0f, (j4 - this.e1) / 220.0f);
                        } else {
                            f27 = 1.0f;
                            f28 = 1.0f;
                        }
                        if (this.T0 == null || f28 < f27) {
                            z5 = false;
                        } else {
                            this.T0 = null;
                            z5 = false;
                            this.j1 = false;
                        }
                        boolean z19 = (this.T0 == null || this.j1) ? z5 : true;
                        if (!z19 || f28 >= 0.5f) {
                            f29 = f82;
                            i2 = saveLayer;
                            i3 = i;
                            f30 = f17;
                            f18 = B2;
                            textPaint4 = textPaint;
                            f31 = f13;
                            f32 = f79;
                            f33 = f28;
                            textPaint5 = textPaint8;
                        } else {
                            int i9 = i;
                            float f83 = f13;
                            float B4 = xyb.B(f28, 2.0f, 1.0f, f83);
                            if (B4 > 0.005f) {
                                f29 = f82;
                                int i10 = (int) (B4 * 255.0f);
                                f31 = f83;
                                f30 = f17;
                                i3 = i9;
                                i2 = saveLayer;
                                f33 = f28;
                                f18 = B2;
                                textPaint5 = textPaint8;
                                f32 = f79;
                                canvas4 = canvas;
                                int saveLayerAlpha = canvas4.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, i10, 31);
                                canvas4.translate(f32, (rectF3.top + C) - Math.max(0.0f, this.T0.getHeight() - f16));
                                textPaint4 = textPaint;
                                textPaint4.setAlpha(j38.d4);
                                this.T0.draw(canvas4);
                                canvas4.restoreToCount(saveLayerAlpha);
                                if (this.S0 != null) {
                                    z = z14;
                                    j5 = j4;
                                    ArrayList arrayList4 = arrayList2;
                                    qraVar = qraVar3;
                                    z2 = z15;
                                    float f84 = f29;
                                    float f85 = f32;
                                    textPaint6 = textPaint4;
                                    Canvas canvas7 = canvas4;
                                    M();
                                    if (this.c0 < 1.0f) {
                                        if (this.I1 == null) {
                                            tz tzVar = new tz(this, textPaint5.getTextSize());
                                            this.I1 = tzVar;
                                            String str = this.H1;
                                            if (str == null) {
                                                str = xo6.L0(2131744763);
                                            }
                                            tzVar.j(str, false);
                                        }
                                        tz tzVar2 = this.I1;
                                        ((io) tzVar2.d).e(tzVar2.b);
                                        arrayList2 = arrayList4;
                                        f29 = f84;
                                        f34 = f85;
                                        f19 = f31;
                                        vadVar = this;
                                        canvas5 = canvas;
                                        this.I1.d(canvas5, f85 + cn.M(4.0f), f85 + this.f1, (height / 2.0f) + rectF3.top + C, textPaint5.getTextSize(), textPaint5.getColor() | (-16777216), textPaint5.getShader(), (int) ((1.0f - this.c0) * this.S * f31));
                                    } else {
                                        canvas5 = canvas7;
                                        arrayList2 = arrayList4;
                                        f29 = f84;
                                        f34 = f85;
                                        f19 = f31;
                                        vadVar = this;
                                    }
                                    float f86 = vadVar.c0;
                                    if (f86 > 0.0f && vadVar.V0 != null) {
                                        textPaint3.setAlpha((int) (vadVar.h * f19 * f86 * (vadVar.O ? 0.8f : 1.0f)));
                                        canvas5.save();
                                        canvas5.translate(f34 + cn.M(4.0f), rectF3.top + C);
                                        vadVar.V0.draw(canvas5);
                                        canvas5.restore();
                                    }
                                } else if (this.G2) {
                                    float f87 = this.H0;
                                    Canvas canvas8 = canvas4;
                                    float f88 = f32;
                                    long j9 = j4;
                                    float f89 = f31;
                                    H(f88, f87 >= 0.0f ? ((this.s0 - f87) + C) - f69 : f29, f89, j9, canvas8);
                                    f34 = f88;
                                    textPaint6 = textPaint4;
                                    qraVar = qraVar3;
                                    z = z14;
                                    z2 = z15;
                                    canvas5 = canvas;
                                    vadVar = this;
                                    f19 = f89;
                                    j5 = j9;
                                } else {
                                    float f90 = f32;
                                    long j10 = j4;
                                    if (this.a3) {
                                        textPaint6 = textPaint4;
                                        float f91 = f31;
                                        canvas5 = canvas;
                                        w(canvas5, j10, f90, f29, f91, rectF3.top + C, f30);
                                        f34 = f90;
                                        qraVar = qraVar3;
                                        z = z14;
                                        z2 = z15;
                                        vadVar = this;
                                        j5 = j10;
                                        f19 = f91;
                                    } else {
                                        textPaint6 = textPaint4;
                                        if (!z19) {
                                            f37 = f31;
                                        } else if (f33 >= 0.5f) {
                                            f37 = Math.min(1.0f, (f33 - 0.5f) * 2.0f) * f31;
                                        } else {
                                            f34 = f90;
                                            qraVar = qraVar3;
                                            z = z14;
                                            z2 = z15;
                                            f19 = f31;
                                            i4 = j38.d4;
                                            canvas5 = canvas;
                                            j5 = j10;
                                            vadVar = this;
                                            textPaint6.setAlpha(i4);
                                            if (vadVar.d0 > 0.01f && vadVar.S0 != null) {
                                                float min6 = Math.min(1.0f, ((((float) Math.cos(((j5 - vadVar.j0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * vadVar.d0 * f19;
                                                staticLayout = vadVar.S0;
                                                if (staticLayout == null) {
                                                    M = vadVar.S0.getLineRight(staticLayout.getLineCount() - 1) + f34 + cn.M(2.0f);
                                                    float lineTop = f29 + vadVar.S0.getLineTop(r2) + cn.M(2.0f);
                                                    float lineBottom = (f29 + vadVar.S0.getLineBottom(r2)) - cn.M(2.0f);
                                                    if (M > rectF3.right - cn.M(10.0f)) {
                                                        M = rectF3.right - cn.M(10.0f);
                                                    }
                                                    M2 = lineBottom;
                                                    f36 = lineTop;
                                                    f35 = 2.0f;
                                                } else {
                                                    M = f34 + cn.M(1.0f);
                                                    f35 = 2.0f;
                                                    float M8 = cn.M(2.0f) + ((rectF3.bottom - C) - height);
                                                    M2 = (rectF3.bottom - C) - cn.M(2.0f);
                                                    f36 = M8;
                                                }
                                                vadVar.w.setAlpha((int) (min6 * 255.0f));
                                                canvas5.drawRoundRect(M, f36, cn.O(f35) + M, M2, cn.M(1.0f), cn.M(1.0f), vadVar.w);
                                            }
                                            if (z18) {
                                                canvas2 = canvas;
                                            } else {
                                                LinearGradient linearGradient = vadVar.I;
                                                Paint paint3 = vadVar.y;
                                                if (linearGradient == null) {
                                                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
                                                    vadVar.I = linearGradient2;
                                                    paint3.setShader(linearGradient2);
                                                }
                                                float M9 = cn.M(18.0f);
                                                Matrix matrix = vadVar.H;
                                                float f92 = 1.0f;
                                                matrix.setScale(1.0f, M9);
                                                matrix.postTranslate(0.0f, rectF3.top + cn.M(2.0f));
                                                vadVar.I.setLocalMatrix(matrix);
                                                float f93 = vadVar.u0;
                                                if (f93 > 1.0f) {
                                                    paint3.setAlpha((int) (Math.min(1.0f, f93 / cn.M(8.0f)) * 255.0f));
                                                    float f94 = rectF3.left;
                                                    float f95 = rectF3.top;
                                                    canvas.drawRect(f94, f95, rectF3.right, cn.M(2.0f) + f95 + M9, paint3);
                                                    f92 = 1.0f;
                                                }
                                                if (f78 > f92) {
                                                    matrix.setScale(f92, -M9);
                                                    matrix.postTranslate(0.0f, rectF3.bottom - cn.M(2.0f));
                                                    vadVar.I.setLocalMatrix(matrix);
                                                    paint3.setAlpha((int) (Math.min(f92, f78 / cn.M(8.0f)) * 255.0f));
                                                    canvas.drawRect(rectF3.left, (rectF3.bottom - cn.M(2.0f)) - M9, rectF3.right, rectF3.bottom, paint3);
                                                    canvas2 = canvas;
                                                } else {
                                                    canvas2 = canvas;
                                                }
                                                canvas2.restoreToCount(i2);
                                            }
                                            canvas2.restore();
                                            i5 = i3;
                                            if (i5 >= 0) {
                                                canvas2.restoreToCount(i5);
                                            }
                                        }
                                        if (f37 > 0.005f) {
                                            if (!z19 || f37 >= f31) {
                                                canvas6 = canvas;
                                                qraVar = qraVar3;
                                                z = z14;
                                                z2 = z15;
                                                f38 = f29;
                                                f39 = f90;
                                                j5 = j10;
                                                save = canvas6.save();
                                            } else {
                                                canvas6 = canvas;
                                                z = z14;
                                                j5 = j10;
                                                qraVar = qraVar3;
                                                z2 = z15;
                                                f38 = f29;
                                                f39 = f90;
                                                save = canvas6.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) (f37 * 255.0f), 31);
                                            }
                                            canvas6.translate(f39, f38);
                                            F(j5);
                                            if (arrayList2.isEmpty()) {
                                                a2 = 0.0f;
                                            } else {
                                                a2 = a(this.n1, this.o1 ? 1.0f : 0.0f, f6, 0.1f);
                                            }
                                            this.n1 = a2;
                                            if (!arrayList2.isEmpty()) {
                                                int i11 = this.R;
                                                Paint paint4 = this.m1;
                                                paint4.setColor(i11);
                                                paint4.setAlpha((int) (Color.alpha(this.R) * f37 * this.n1));
                                                int size = arrayList2.size();
                                                int i12 = 0;
                                                while (i12 < size) {
                                                    Object obj = arrayList2.get(i12);
                                                    i12++;
                                                    int i13 = size;
                                                    float f96 = V3;
                                                    canvas6.drawRoundRect((RectF) obj, f96, f96, paint4);
                                                    size = i13;
                                                }
                                            }
                                            arrayList3 = arrayList2;
                                            textPaint6.setAlpha(z19 ? j38.d4 : (int) (f31 * 255.0f));
                                            this.S0.draw(canvas6);
                                            StaticLayout staticLayout3 = this.T0;
                                            if (staticLayout3 != null && this.j1 && staticLayout3.getText().length() == this.S0.getText().length()) {
                                                float f97 = f31 * 255.0f;
                                                textPaint6.setAlpha((int) ((1.0f - xyb.B(f33, 2.0f, 3.0f, f33 * f33)) * f97));
                                                this.T0.draw(canvas6);
                                                textPaint6.setAlpha((int) f97);
                                            }
                                            textPaint6.setShader(null);
                                            canvas6.restoreToCount(save);
                                        } else {
                                            canvas6 = canvas;
                                            qraVar = qraVar3;
                                            z = z14;
                                            z2 = z15;
                                            f38 = f29;
                                            f39 = f90;
                                            j5 = j10;
                                            arrayList3 = arrayList2;
                                        }
                                        canvas5 = canvas6;
                                        arrayList2 = arrayList3;
                                        f29 = f38;
                                        f34 = f39;
                                        f19 = f31;
                                        i4 = j38.d4;
                                        vadVar = this;
                                        textPaint6.setAlpha(i4);
                                        if (vadVar.d0 > 0.01f) {
                                            float min62 = Math.min(1.0f, ((((float) Math.cos(((j5 - vadVar.j0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * vadVar.d0 * f19;
                                            staticLayout = vadVar.S0;
                                            if (staticLayout == null) {
                                            }
                                            vadVar.w.setAlpha((int) (min62 * 255.0f));
                                            canvas5.drawRoundRect(M, f36, cn.O(f35) + M, M2, cn.M(1.0f), cn.M(1.0f), vadVar.w);
                                        }
                                        if (z18) {
                                        }
                                        canvas2.restore();
                                        i5 = i3;
                                        if (i5 >= 0) {
                                        }
                                    }
                                }
                                i4 = j38.d4;
                                textPaint6.setAlpha(i4);
                                if (vadVar.d0 > 0.01f) {
                                }
                                if (z18) {
                                }
                                canvas2.restore();
                                i5 = i3;
                                if (i5 >= 0) {
                                }
                            } else {
                                f29 = f82;
                                i2 = saveLayer;
                                f31 = f83;
                                f30 = f17;
                                textPaint5 = textPaint8;
                                textPaint4 = textPaint;
                                i3 = i9;
                                f33 = f28;
                                f18 = B2;
                                f32 = f79;
                            }
                        }
                        canvas4 = canvas;
                        if (this.S0 != null) {
                        }
                        i4 = j38.d4;
                        textPaint6.setAlpha(i4);
                        if (vadVar.d0 > 0.01f) {
                        }
                        if (z18) {
                        }
                        canvas2.restore();
                        i5 = i3;
                        if (i5 >= 0) {
                        }
                    }
                    bfbVar = vadVar.Y2;
                    if (bfbVar.E > 0) {
                        bfbVar.b(canvas2, f19);
                    }
                    if (vadVar.a3 || !vadVar.A3) {
                        z3 = vadVar.x2;
                        if (z3 && vadVar.m2 < 0.01f) {
                            vadVar.n2 = j5;
                        }
                        vadVar.m2 = a(vadVar.m2, z3 ? 1.0f : 0.0f, f6, 0.09f);
                    } else {
                        float f98 = vadVar.y3;
                        vadVar.m2 = 1.0f - Math.max(0.0f, Math.min(1.0f, (((j5 - vadVar.c3) / 1000.0f) - f98) / Math.max(0.12f, vadVar.z3 - f98)));
                    }
                    f20 = vadVar.c0;
                    RectF rectF6 = vadVar.n0;
                    if (f20 > 0.0f) {
                        float f99 = vadVar.W0;
                        if (f99 > 0.01f) {
                            float min7 = Math.min(f20, f99);
                            float B5 = xyb.B(min7, 2.0f, 3.0f, min7 * min7);
                            float f100 = rectF3.right - f45;
                            float f101 = Q3;
                            float f102 = f100 - f101;
                            float f103 = (rectF3.bottom - f45) - f101;
                            rectF6.set(f102 - f101, f103 - f101, f102 + f101, f103 + f101);
                            float f104 = (1.0f - (vadVar.e0 * f10)) * ((B5 * f15) + 0.6f);
                            canvas2.save();
                            canvas2.scale(f104, f104, f102, f103);
                            float f105 = vadVar.m2;
                            float f106 = vadVar.X0;
                            float B6 = xyb.B(f106, 2.0f, 3.0f, f106 * f106);
                            float f107 = (1.0f - f105) * B5 * f19;
                            if (B6 < 1.0f) {
                                Paint.Style style = Paint.Style.STROKE;
                                f24 = B6;
                                Paint paint5 = vadVar.Z0;
                                ds1.r(paint5, style, 1.2f);
                                paint5.setColor(vadVar.Y0);
                                paint5.setAlpha((int) ((1.0f - f24) * 127.5f * f107));
                                canvas2.drawCircle(f102, f103, f101 - cn.O(0.6f), paint5);
                            } else {
                                f24 = B6;
                            }
                            if (f24 > 0.0f) {
                                float f108 = f107 * 255.0f;
                                Paint paint6 = vadVar.x;
                                paint6.setAlpha((int) (f108 * f24));
                                canvas2.drawCircle(f102, f103, ((f24 * 0.5f) + 0.5f) * f101, paint6);
                                boolean isEmpty = vadVar.b1.isEmpty();
                                PathMeasure pathMeasure = vadVar.d1;
                                Paint paint7 = vadVar.a1;
                                if (isEmpty) {
                                    f25 = f101;
                                    f26 = f105;
                                    vadVar.b1.moveTo(-cn.O(4.6f), cn.O(f15));
                                    vadVar.b1.lineTo(-cn.O(1.5f), cn.O(3.4f));
                                    vadVar.b1.lineTo(cn.O(4.8f), -cn.O(3.1f));
                                    pathMeasure.setPath(vadVar.b1, false);
                                    ds1.r(paint7, Paint.Style.STROKE, 1.9f);
                                    paint7.setStrokeCap(Paint.Cap.ROUND);
                                    paint7.setStrokeJoin(Paint.Join.ROUND);
                                    paint7.setColor(-1);
                                } else {
                                    f25 = f101;
                                    f26 = f105;
                                }
                                vadVar.c1.rewind();
                                j6 = j5;
                                pathMeasure.getSegment(0.0f, Math.max(0.0f, Math.min(1.0f, (vadVar.X0 - 0.3f) / 0.7f)) * pathMeasure.getLength(), vadVar.c1, true);
                                paint7.setAlpha((int) f108);
                                canvas2.save();
                                canvas2.translate(f102, f103);
                                canvas2.scale(1.45f, 1.45f);
                                canvas2.drawPath(vadVar.c1, paint7);
                                canvas2.restore();
                            } else {
                                f25 = f101;
                                f26 = f105;
                                j6 = j5;
                            }
                            if (f26 > 0.01f) {
                                float f109 = f26 * B5 * f19;
                                vad vadVar3 = vadVar;
                                long j11 = j6;
                                vadVar3.f(canvas2, f102, f103, f25, f109, j11);
                                vadVar3.l(canvas2, f102, f103, f109, f26, j11);
                                vadVar2 = vadVar3;
                            } else {
                                vadVar2 = vadVar;
                            }
                            canvas2.restore();
                            canvas2.restore();
                            if (vadVar2.c0 <= 0.0f) {
                                qraVar2 = qraVar;
                                qraVar2.T((rectF3.top - cn.M(8.0f)) - cn.M(18.0f), f12);
                            } else {
                                qraVar2 = qraVar;
                                qraVar2.T(Float.NaN, 0.0f);
                            }
                            qraVar2.S(!vadVar2.T ? 1.0f : f18 * f18);
                            vadVar2.v1 = false;
                            if (vadVar2.c0 > 0.0f || !z2 || vadVar2.C1 || !qraVar2.F()) {
                                vadVar2.m0.setEmpty();
                            } else {
                                vadVar2.j(canvas2, f19 * vadVar2.q1);
                                vadVar2.k(canvas2, f19);
                            }
                            vadVar2.L1 = a(vadVar2.L1, (vadVar2.T || !qraVar2.G()) ? 0.0f : 1.0f, f6, 0.1f);
                            vadVar2.M1 = a(vadVar2.M1, vadVar2.h0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                            vadVar2.N1 = a(vadVar2.N1, vadVar2.h0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                            vadVar2.O1 = a(vadVar2.O1, vadVar2.h0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                            f21 = vadVar2.L1;
                            if (f21 <= 0.01f) {
                                z4 = z2;
                                vadVar2.i(f19 * f21, f6, canvas2, z4);
                                ku3.b(canvas, vadVar2.j2, cn.M(2.0f) + rectF3.left, ((rectF3.top - cn.M(8.0f)) - cn.M(36.0f)) - cn.M(8.0f), vadVar2.n.getColor(), vadVar2.O, f19 * vadVar2.L1);
                                f22 = 0.0f;
                            } else {
                                z4 = z2;
                                vadVar2.T1.setEmpty();
                                vadVar2.U1.setEmpty();
                                vadVar2.V1.setEmpty();
                                f22 = 0.0f;
                                vadVar2.P1 = 0.0f;
                            }
                            if (vadVar2.b0 >= 1.0f && vadVar2.T && vadVar2.d0 <= 0.01f) {
                                f23 = vadVar2.c0;
                                if ((f23 > f22 || f23 >= 1.0f) && !vadVar2.n() && vadVar2.T0 == null) {
                                    if (Math.abs(vadVar2.W0 - ((!vadVar2.V && z4 && m) ? 1.0f : 0.0f)) <= 0.01f) {
                                        if (Math.abs(vadVar2.X0 - (M7 ? 1.0f : 0.0f)) <= 0.01f && !z && vadVar2.A2 <= 0.01f && !vadVar2.a3 && !vadVar2.b3 && !vadVar2.G2 && vadVar2.e3 <= 0.01f && vadVar2.m2 <= 0.01f && bfbVar.E <= 0) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            if (Math.abs(vadVar2.L1 - ((vadVar2.T && qraVar2.G()) ? 1.0f : 0.0f)) <= 0.01f && vadVar2.M1 <= 0.01f && vadVar2.N1 <= 0.01f && vadVar2.O1 <= 0.01f) {
                                                if (vadVar2.L1 > 0.01f) {
                                                }
                                                if (Math.abs(vadVar2.L3 - ((vadVar2.T && qraVar2.L()) ? 1.0f : 0.0f)) <= 0.01f && !vadVar2.t1 && Math.abs(vadVar2.u1 - qraVar2.C()) <= 0.002f && ((vadVar2.u1 <= 0.0f || !qraVar2.L()) && Math.abs(vadVar2.t0 - f11) <= 0.5f && Math.abs(vadVar2.u0 - f69) <= 0.5f)) {
                                                    RectF rectF7 = rectF2;
                                                    if (Math.abs(vadVar2.q0 - rectF7.left) <= 0.5f && Math.abs(vadVar2.r0 - rectF7.right) <= 0.5f && Math.abs(vadVar2.s0 - rectF7.bottom) <= 0.5f && vadVar2.e0 <= 0.01f && vadVar2.f0 <= 0.01f && vadVar2.g0 <= 0.01f && vadVar2.h0 < 0) {
                                                        vadVar2.i0 = j;
                                                        vadVar2.postInvalidateDelayed(120L);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            vadVar2.postInvalidateOnAnimation();
                        }
                    }
                    vadVar2 = vadVar;
                    rectF6.setEmpty();
                    canvas2.restore();
                    if (vadVar2.c0 <= 0.0f) {
                    }
                    qraVar2.S(!vadVar2.T ? 1.0f : f18 * f18);
                    vadVar2.v1 = false;
                    if (vadVar2.c0 > 0.0f) {
                    }
                    vadVar2.m0.setEmpty();
                    vadVar2.L1 = a(vadVar2.L1, (vadVar2.T || !qraVar2.G()) ? 0.0f : 1.0f, f6, 0.1f);
                    vadVar2.M1 = a(vadVar2.M1, vadVar2.h0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                    vadVar2.N1 = a(vadVar2.N1, vadVar2.h0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                    vadVar2.O1 = a(vadVar2.O1, vadVar2.h0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                    f21 = vadVar2.L1;
                    if (f21 <= 0.01f) {
                    }
                    if (vadVar2.b0 >= 1.0f) {
                        f23 = vadVar2.c0;
                        if (f23 > f22) {
                        }
                        if (Math.abs(vadVar2.W0 - ((!vadVar2.V && z4 && m) ? 1.0f : 0.0f)) <= 0.01f) {
                        }
                    }
                    vadVar2.postInvalidateOnAnimation();
                }
                this.b3 = false;
                j3 = j2;
                f9 = -1.0f;
                if (max > 0.002f) {
                }
                float f732 = rectF.left + M5;
                qraVar3.V(f732, rectF.top + C, Math.min(rectF.right - f55, this.f1 + f732), rectF.bottom - C);
                boolean m2 = qraVar3.m();
                boolean M72 = qra.M();
                this.W0 = a(this.W0, (!this.V && z15 && m2) ? 1.0f : 0.0f, f6, f14);
                this.X0 = a(this.X0, M72 ? 1.0f : 0.0f, f6, 0.05f);
                float min52 = Math.min(1.0f, this.W0) * 0.65f;
                float f742 = this.X0;
                float f752 = 1.0f - ((1.0f - ((3.0f - (f742 * 2.0f)) * (f742 * f742))) * min52);
                qraVar3.U(f752);
                arrayList = this.l1;
                if (z14) {
                }
                rectF3 = rectF;
                arrayList2 = arrayList;
                f18 = B2;
                z = z14;
                j5 = j4;
                canvas2 = canvas;
                qraVar = qraVar3;
                z2 = z15;
                f19 = f13;
                vadVar = this;
                bfbVar = vadVar.Y2;
                if (bfbVar.E > 0) {
                }
                if (vadVar.a3) {
                }
                z3 = vadVar.x2;
                if (z3) {
                    vadVar.n2 = j5;
                }
                vadVar.m2 = a(vadVar.m2, z3 ? 1.0f : 0.0f, f6, 0.09f);
                f20 = vadVar.c0;
                RectF rectF62 = vadVar.n0;
                if (f20 > 0.0f) {
                }
                vadVar2 = vadVar;
                rectF62.setEmpty();
                canvas2.restore();
                if (vadVar2.c0 <= 0.0f) {
                }
                qraVar2.S(!vadVar2.T ? 1.0f : f18 * f18);
                vadVar2.v1 = false;
                if (vadVar2.c0 > 0.0f) {
                }
                vadVar2.m0.setEmpty();
                vadVar2.L1 = a(vadVar2.L1, (vadVar2.T || !qraVar2.G()) ? 0.0f : 1.0f, f6, 0.1f);
                vadVar2.M1 = a(vadVar2.M1, vadVar2.h0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                vadVar2.N1 = a(vadVar2.N1, vadVar2.h0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                vadVar2.O1 = a(vadVar2.O1, vadVar2.h0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                f21 = vadVar2.L1;
                if (f21 <= 0.01f) {
                }
                if (vadVar2.b0 >= 1.0f) {
                }
                vadVar2.postInvalidateOnAnimation();
            }
        }
        f4 = min3;
        this.H0 = max3;
        this.G0 = max3;
        this.t0 = max3;
        this.g1 = -1.0f;
        if (this.H0 < 0.0f) {
        }
        this.p0 = true;
        this.M0 = Math.max(0.0f, f59 - f4);
        if (!Float.isNaN(this.J0)) {
            this.J0 = Float.NaN;
        }
        boolean isNaN2 = Float.isNaN(this.J0);
        float f632 = this.M0;
        if (!isNaN2) {
        }
        if (this.N0) {
        }
        this.u0 = a;
        float f642 = this.q0;
        float f652 = this.s0;
        float f662 = f652 - this.t0;
        float f672 = this.r0;
        RectF rectF52 = this.l0;
        rectF52.set(f642, f662, f672, f652);
        float min42 = Math.min(cn.M(22.0f), this.t0 / 2.0f);
        float f682 = this.b0;
        float f692 = max4;
        float B22 = xyb.B(f682, 2.0f, 3.0f, f682 * f682);
        this.L3 = a(this.L3, (this.T || !qraVar3.L()) ? 0.0f : 1.0f, f6, 0.04f);
        if (!this.T) {
        }
        canvas.save();
        float f712 = f70;
        float B32 = xyb.B(this.g0, 0.015f, 1.0f, (B22 * 0.06f) + 0.94f);
        if (this.T) {
        }
        if (this.K == null) {
        }
        this.A2 = a(this.A2, !this.x2 ? 1.0f : 0.0f, f6, 0.12f);
        if (this.a3) {
        }
        long j82 = this.c3 + ((long) (this.d3 * 0.87f));
        x = yz6.x(j2 - j82, 580.0f, 1.0f, 0.0f);
        float f722 = this.e3;
        float max52 = j2 >= j82 ? Math.max(f722, Math.min(1.0f, (f6 / 0.12f) + f722)) : Math.min(f722, 1.0f - a4.getInterpolation(x));
        this.e3 = max52;
        if (x >= 1.0f) {
        }
        f8 = max52;
        max = Math.max(this.d0, Math.max(this.A2, f8) * 0.85f) * f712;
        if (this.O) {
        }
        if (this.a3) {
        }
        if (max > 0.002f) {
        }
        float f7322 = rectF.left + M5;
        qraVar3.V(f7322, rectF.top + C, Math.min(rectF.right - f55, this.f1 + f7322), rectF.bottom - C);
        boolean m22 = qraVar3.m();
        boolean M722 = qra.M();
        this.W0 = a(this.W0, (!this.V && z15 && m22) ? 1.0f : 0.0f, f6, f14);
        this.X0 = a(this.X0, M722 ? 1.0f : 0.0f, f6, 0.05f);
        float min522 = Math.min(1.0f, this.W0) * 0.65f;
        float f7422 = this.X0;
        float f7522 = 1.0f - ((1.0f - ((3.0f - (f7422 * 2.0f)) * (f7422 * f7422))) * min522);
        qraVar3.U(f7522);
        arrayList = this.l1;
        if (z14) {
        }
        rectF3 = rectF;
        arrayList2 = arrayList;
        f18 = B22;
        z = z14;
        j5 = j4;
        canvas2 = canvas;
        qraVar = qraVar3;
        z2 = z15;
        f19 = f13;
        vadVar = this;
        bfbVar = vadVar.Y2;
        if (bfbVar.E > 0) {
        }
        if (vadVar.a3) {
        }
        z3 = vadVar.x2;
        if (z3) {
        }
        vadVar.m2 = a(vadVar.m2, z3 ? 1.0f : 0.0f, f6, 0.09f);
        f20 = vadVar.c0;
        RectF rectF622 = vadVar.n0;
        if (f20 > 0.0f) {
        }
        vadVar2 = vadVar;
        rectF622.setEmpty();
        canvas2.restore();
        if (vadVar2.c0 <= 0.0f) {
        }
        qraVar2.S(!vadVar2.T ? 1.0f : f18 * f18);
        vadVar2.v1 = false;
        if (vadVar2.c0 > 0.0f) {
        }
        vadVar2.m0.setEmpty();
        vadVar2.L1 = a(vadVar2.L1, (vadVar2.T || !qraVar2.G()) ? 0.0f : 1.0f, f6, 0.1f);
        vadVar2.M1 = a(vadVar2.M1, vadVar2.h0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
        vadVar2.N1 = a(vadVar2.N1, vadVar2.h0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
        vadVar2.O1 = a(vadVar2.O1, vadVar2.h0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
        f21 = vadVar2.L1;
        if (f21 <= 0.01f) {
        }
        if (vadVar2.b0 >= 1.0f) {
        }
        vadVar2.postInvalidateOnAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        rad radVar = this.M3;
        byte b2 = 3;
        byte b3 = 0;
        byte b5 = 1;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                removeCallbacks(radVar);
                int i = this.h0;
                if (i == 3) {
                    i = 2;
                }
                this.h0 = -1;
                if (this.N0) {
                    this.N0 = false;
                    invalidate();
                    return true;
                }
                invalidate();
                if (i >= 0 && p(motionEvent.getX(), motionEvent.getY()) == i) {
                    performHapticFeedback(3);
                    qra qraVar = this.a;
                    if (i == 0) {
                        qraVar.getClass();
                        pq7.f1().edit().putBoolean("voice_field_save_text", !pq7.f1().getBoolean("voice_field_save_text", true)).apply();
                        vad vadVar = ((ebd) qraVar.e).R;
                        if (vadVar != null) {
                            vadVar.invalidate();
                            return true;
                        }
                    } else {
                        if (i == 1) {
                            ebd ebdVar = (ebd) qraVar.e;
                            c cVar = ebdVar.b;
                            yx1 yx1Var = cVar.a.H3;
                            if (yx1Var != null && yx1Var.B()) {
                                return true;
                            }
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            ArrayList N = chatActivityEnterView.F0().N();
                            ebdVar.m(N.isEmpty() ? os3.c : N.get(0));
                            return true;
                        }
                        if (i == 4) {
                            ebd ebdVar2 = (ebd) qraVar.e;
                            if (ebdVar2.R != null && !ebdVar2.n.trim().isEmpty()) {
                                c cVar2 = ebdVar2.b;
                                vad vadVar2 = ebdVar2.R;
                                x8d x8dVar = new x8d(qraVar, b5);
                                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                                i6b i6bVar = chatActivityEnterView2.e2;
                                RectF rectF = new RectF();
                                rectF.set(vadVar2.m0);
                                if (!rectF.isEmpty() && i6bVar != null) {
                                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                    i6bVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    h12 h12Var = new h12(chatActivityEnterView2.getContext(), vadVar2, (byte) 1);
                                    frameLayout.addView(h12Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                    frameLayout.post(new gm7((Object) cVar2, (Object) vadVar2, (Object) frameLayout, (Object) h12Var, (Object) rectF, (Object) x8dVar, (byte) 8));
                                    return true;
                                }
                            }
                        } else {
                            byte b6 = 5;
                            if (i == 5) {
                                ebd ebdVar3 = (ebd) qraVar.e;
                                if (ebdVar3.o0 != null && !ebdVar3.q0) {
                                    tk4.b("VoiceLive: field: back to the text before the style");
                                    if (ebdVar3.p0) {
                                        ebdVar3.m0 = ebdVar3.o0;
                                        ebdVar3.n0 = ebdVar3.a().size();
                                    } else {
                                        ebdVar3.m0 = null;
                                    }
                                    ebdVar3.o0 = null;
                                    vad vadVar3 = ebdVar3.R;
                                    if (vadVar3 != null) {
                                        vadVar3.setRevertShown(false);
                                        ebdVar3.R.setRebuildNext(true);
                                    }
                                    ebdVar3.r();
                                    vad vadVar4 = ebdVar3.R;
                                    if (vadVar4 != null) {
                                        vadVar4.setRebuildNext(false);
                                        return true;
                                    }
                                }
                            } else if (i == 6) {
                                ebd ebdVar4 = (ebd) qraVar.e;
                                if (ebdVar4.R != null && ((b = ebdVar4.c) == 2 || b == 4)) {
                                    String[] c0 = DictationAsr.c0();
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(xo6.M0(2131744786, null));
                                    boolean M = DictationAsr.M();
                                    int i2 = M ? 0 : -1;
                                    for (int i3 = 0; i3 < c0.length; i3++) {
                                        arrayList.add(ut3.t(c0[i3]));
                                        if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                            i2 = i3 + 1;
                                        }
                                    }
                                    yad yadVar = new yad(ebdVar4, c0, b3);
                                    c cVar3 = ebdVar4.b;
                                    vad vadVar5 = ebdVar4.R;
                                    ArrayList z = ebd.z(c0, M, yadVar);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                                    i6b i6bVar2 = chatActivityEnterView3.e2;
                                    RectF rectF2 = new RectF();
                                    rectF2.set(vadVar5.T1);
                                    if (!rectF2.isEmpty() && i6bVar2 != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                        i6bVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                        h12 h12Var2 = new h12(chatActivityEnterView3.getContext(), vadVar5, (byte) 0);
                                        frameLayout2.addView(h12Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                        frameLayout2.post(new g12(cVar3, vadVar5, frameLayout2, h12Var2, rectF2, arrayList, z, i2, yadVar));
                                        return true;
                                    }
                                }
                            } else if (i == 7) {
                                ebd ebdVar5 = (ebd) qraVar.e;
                                c cVar4 = ebdVar5.b;
                                byte b7 = ebdVar5.c;
                                if (b7 == 4) {
                                    ebdVar5.v();
                                    yx1 yx1Var2 = cVar4.a.H3;
                                    if (yx1Var2 != null) {
                                        yx1Var2.presentFragment(new g8b());
                                        return true;
                                    }
                                } else if (b7 == 2) {
                                    cVar4.e();
                                    cn.h3(new wad(ebdVar5, b2), 300L);
                                    return true;
                                }
                            } else if (i == 8) {
                                ebd ebdVar6 = (ebd) qraVar.e;
                                String trim = ebdVar6.n.trim();
                                if (!trim.isEmpty()) {
                                    tk4.b("VoiceLive: field: send " + trim.length() + " chars as text");
                                    ebdVar6.j("field send", true);
                                    ChatActivityEnterView chatActivityEnterView4 = ebdVar6.b.a;
                                    float f2 = ChatActivityEnterView.s9;
                                    chatActivityEnterView4.p3(trim, new my1(chatActivityEnterView4, (byte) 24));
                                    return true;
                                }
                            } else {
                                ebd ebdVar7 = (ebd) qraVar.e;
                                c cVar5 = ebdVar7.b;
                                if (ebdVar7.R != null && ebdVar7.c != 0) {
                                    ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                                    ChatActivityEnterView chatActivityEnterView6 = cVar5.a;
                                    i6b i6bVar3 = chatActivityEnterView5.e2;
                                    if (i6bVar3 != null) {
                                        n7 n7Var = ebdVar7.e0;
                                        if (n7Var != null) {
                                            n7Var.requestFocus();
                                            cn.I3(ebdVar7.e0);
                                            return true;
                                        }
                                        h8c h8cVar = chatActivityEnterView5.N4;
                                        n7 n7Var2 = new n7((byte) 10, ebdVar7.a, ebdVar7);
                                        n7Var2.setBackground(null);
                                        n7Var2.setPadding(0, 0, 0, 0);
                                        n7Var2.setIncludeFontPadding(false);
                                        w02 w02Var = chatActivityEnterView6.I0;
                                        n7Var2.setTextSize(0, w02Var != null ? w02Var.getTextSize() : cn.M(18.0f));
                                        n7Var2.setTextColor(l8c.u0(l8c.Fe, h8cVar));
                                        int i4 = l8c.He;
                                        float f3 = ChatActivityEnterView.s9;
                                        n7Var2.setCursorColor(chatActivityEnterView6.M0(i4) | (-16777216));
                                        n9c.C(n7Var2, l8c.fg, h8cVar);
                                        n9c.l(n7Var2, 36, l8c.gg, h8cVar);
                                        n7Var2.setCursorSize(cn.M(20.0f));
                                        n7Var2.setCursorWidth(2.0f);
                                        n7Var2.setGravity(51);
                                        n7Var2.setVerticalFadingEdgeEnabled(true);
                                        n7Var2.setFadingEdgeLength(cn.M(18.0f));
                                        n7Var2.setInputType(147457);
                                        n7Var2.setImeOptions(TLObject.FLAG_28);
                                        n7Var2.setText(ebdVar7.n);
                                        n7Var2.setSelection(n7Var2.length());
                                        int size = ebdVar7.a().size();
                                        ebdVar7.j0 = size;
                                        ebdVar7.f0 = size;
                                        ebdVar7.g0 = n7Var2.length();
                                        ebdVar7.i0 = "";
                                        n7Var2.addTextChangedListener(new os6(ebdVar7, (byte) 27));
                                        i6bVar3.addView(n7Var2, ebdVar7.R.getParent() == i6bVar3 ? i6bVar3.indexOfChild(ebdVar7.R) + 1 : i6bVar3.getChildCount(), new FrameLayout.LayoutParams(1, 1, 51));
                                        ebdVar7.e0 = n7Var2;
                                        n7Var2.requestFocus();
                                        cn.h3(new a9d(ebdVar7, n7Var2, b6), 50L);
                                        StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                        sb.append(ebdVar7.n.length());
                                        sb.append(" chars, recording ");
                                        sb.append(ebdVar7.c == 2 ? "on" : "paused");
                                        sb.append(")");
                                        tk4.b(sb.toString());
                                        ebdVar7.R.invalidate();
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 2) {
                int i5 = this.h0;
                if ((i5 == 2 || i5 == 3 || this.N0) && this.M0 > 0.0f) {
                    float y = motionEvent.getY() - this.K0;
                    if (!this.N0 && Math.abs(y) > this.O0) {
                        this.N0 = true;
                        this.K0 = motionEvent.getY();
                        this.L0 = this.u0;
                        this.h0 = -1;
                    }
                    if (this.N0) {
                        this.J0 = Math.max(0.0f, Math.min(this.M0, this.L0 - (motionEvent.getY() - this.K0)));
                        invalidate();
                        return true;
                    }
                }
                int i6 = this.h0;
                if (i6 >= 0 && i6 != 3 && p(motionEvent.getX(), motionEvent.getY()) != this.h0) {
                    removeCallbacks(radVar);
                    this.h0 = -1;
                    invalidate();
                    return true;
                }
            } else if (actionMasked == 3) {
                removeCallbacks(radVar);
                this.h0 = -1;
                this.N0 = false;
                invalidate();
                return true;
            }
            return true;
        }
        this.N0 = false;
        int p = p(motionEvent.getX(), motionEvent.getY());
        this.h0 = p;
        if (p >= 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.K0 = motionEvent.getY();
            this.L0 = this.u0;
            int i7 = this.h0;
            if (i7 != 2 || this.V) {
                b2 = i7;
            } else {
                this.h0 = 3;
            }
            if (b2 == 8 && this.V) {
                postDelayed(radVar, ViewConfiguration.getLongPressTimeout());
            }
            invalidate();
            return true;
        }
        return false;
    }

    public final int p(float f, float f2) {
        if (!this.T || this.b0 < 0.6f || this.L3 > 0.3f) {
            return -1;
        }
        float M = cn.M(6.0f);
        if (this.L1 > 0.7f) {
            RectF rectF = this.U1;
            if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + cn.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                return 7;
            }
            if (!this.V) {
                RectF rectF2 = this.T1;
                if (!rectF2.isEmpty() && !this.S1 && f >= rectF2.left - cn.M(4.0f) && f < rectF2.right + cn.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                    return 6;
                }
            }
            if (this.P1 > 0.7f && !this.x2 && !this.O3) {
                RectF rectF3 = this.V1;
                if (!rectF3.isEmpty() && f >= rectF3.left - cn.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                    return 8;
                }
            }
        }
        if (this.c0 > 0.7f && this.W0 > 0.7f && !this.x2) {
            RectF rectF4 = this.n0;
            if (!rectF4.isEmpty() && f >= rectF4.left - M && f <= rectF4.right + M && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M) {
                return 0;
            }
        }
        RectF rectF5 = this.D2;
        if (!rectF5.isEmpty() && this.B2 > 0.7f && f >= rectF5.left - M && f <= rectF5.right + M && f2 >= rectF5.top - M && f2 <= rectF5.bottom + M) {
            return 5;
        }
        boolean z = this.x2;
        RectF rectF6 = this.m0;
        if (z && !rectF6.isEmpty() && rectF6.contains(f, f2)) {
            return -1;
        }
        return (this.c0 <= 0.7f || rectF6.isEmpty() || f < rectF6.left - M || f > rectF6.right + M || f2 < rectF6.top - M || f2 > rectF6.bottom + M) ? this.l0.contains(f, f2) ? 2 : -1 : f >= this.B1 ? 4 : 1;
    }

    public final boolean q(uad uadVar) {
        ArrayList arrayList = this.S2;
        int indexOf = arrayList.indexOf(uadVar) + 1;
        uad uadVar2 = indexOf < arrayList.size() ? (uad) arrayList.get(indexOf) : null;
        return uadVar2 == null || !uadVar2.b || Math.abs(uadVar2.f - uadVar.f) >= 1.0f;
    }

    public final boolean r(uad uadVar) {
        ArrayList arrayList = this.S2;
        int indexOf = arrayList.indexOf(uadVar);
        uad uadVar2 = indexOf > 0 ? (uad) arrayList.get(indexOf - 1) : null;
        return uadVar2 == null || !uadVar2.b || Math.abs(uadVar2.f - uadVar.f) >= 1.0f;
    }

    public final float s() {
        float f = this.Q1;
        if (f <= 0.0f) {
            String str = this.K1;
            if (str == null) {
                str = this.F1;
            }
            f = this.n.measureText(str);
        }
        return cn.M(6.0f) + cn.M(18.0f) + cn.M(12.0f) + f + cn.M(8.0f) + cn.M(8.0f) + cn.M(13.0f);
    }

    public void setBusy(boolean z) {
        if (this.x2 == z) {
            return;
        }
        this.x2 = z;
        if (z) {
            this.z2 = SystemClock.uptimeMillis();
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.j2 = strArr;
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.G1 = charSequence2;
        int lastIndexOf = (charSequence2 == null || !charSequence2.endsWith(")")) ? -1 : this.G1.lastIndexOf(" (");
        this.J1 = lastIndexOf > 0 ? this.G1.substring(0, lastIndexOf) : null;
        this.K1 = this.G1;
        invalidate();
    }

    public void setLanguageMenuUp(boolean z) {
        if (this.r1 == z) {
            return;
        }
        this.r1 = z;
        invalidate();
    }

    public void setLanguagePillAlpha(float f) {
        if (this.p1 == f) {
            return;
        }
        this.p1 = f;
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.S1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.W = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.U = z;
        invalidate();
    }

    public void setPaused(boolean z) {
        if (this.V != z) {
            this.F0 = SystemClock.uptimeMillis();
        }
        this.V = z;
        invalidate();
    }

    public void setPillAlpha(float f) {
        if (this.q1 == f) {
            return;
        }
        this.q1 = f;
        invalidate();
    }

    public void setPillHidden(boolean z) {
        this.C1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.H1)) {
            return;
        }
        this.H1 = str;
        if (str == null) {
            str = xo6.M0(2131744763, null);
        }
        tz tzVar = this.I1;
        if (tzVar == null) {
            tz tzVar2 = new tz(this, this.e.getTextSize());
            this.I1 = tzVar2;
            tzVar2.j(str, false);
        } else {
            tzVar.j(str, true);
        }
        invalidate();
    }

    public void setRebuildNext(boolean z) {
        this.Z2 = z;
    }

    public void setRevertShown(boolean z) {
        this.y2 = z;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(boolean z, float f) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            arrayList = this.S2;
            if (i >= arrayList.size()) {
                break;
            }
            uad uadVar = (uad) arrayList.get(i);
            if (z) {
                i = uadVar.b ? i + 1 : 0;
                if (i3 < 0) {
                    i3 = i;
                }
                i5 = i;
            } else {
                if (uadVar.c) {
                }
                if (i3 < 0) {
                }
                i5 = i;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (0; i2 < arrayList.size(); i2 + 1) {
            uad uadVar2 = (uad) arrayList.get(i2);
            if (z) {
                i2 = uadVar2.b ? 0 : i2 + 1;
                if (i5 >= 0 || i2 < i5) {
                    arrayList2.add(uadVar2);
                }
            } else {
                if (!uadVar2.c) {
                }
                if (i5 >= 0) {
                }
                arrayList2.add(uadVar2);
            }
        }
        for (int size = arrayList.size() - 1; size > i5 && i5 >= 0; size--) {
            ((uad) arrayList.get(size)).m = true;
            arrayList2.add((uad) arrayList.get(size));
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList2.get(i7);
            i7++;
            if (J((uad) obj, z)) {
                i6++;
            }
        }
        int size3 = arrayList2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            uad uadVar3 = (uad) obj2;
            uadVar3.j = y50.B(i4, Math.max(1, i6), 0.16f, f);
            if (J(uadVar3, z)) {
                i4++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x011d, code lost:
    
        if (r2 != null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(StaticLayout staticLayout, StaticLayout staticLayout2) {
        this.a3 = false;
        Bitmap bitmap = this.p3;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            bitmap.recycle();
            this.p3 = null;
        }
        if (staticLayout == null || staticLayout2 == null || !this.p0 || staticLayout.getWidth() <= 0 || staticLayout.getHeight() <= 0) {
            return;
        }
        LinearGradient linearGradient = this.E3;
        Paint paint = this.D3;
        if (linearGradient == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.E3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 0, -16777216, tileMode);
            this.F3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
            this.G3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
            this.C3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        paint.setColorFilter(new PorterDuffColorFilter(yt3.e(this.O ? -7358721 : -15363160), PorterDuff.Mode.SRC_IN));
        this.h3 = this.l3;
        this.i3 = this.m3;
        this.j3 = this.n3;
        this.k3 = Math.max(1.0f, this.o3);
        try {
            int width = staticLayout.getWidth() + cn.M(4.0f);
            int height = staticLayout.getHeight() + 2;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.p3 = Bitmap.createBitmap(width, height, config);
            TextPaint textPaint = this.d;
            textPaint.setAlpha(j38.d4);
            float f = this.h3;
            this.w3 = f - ((float) Math.floor(f));
            float f2 = this.i3;
            this.x3 = f2 - ((float) Math.floor(f2));
            Canvas canvas = new Canvas(this.p3);
            canvas.translate(this.w3, this.x3);
            F(SystemClock.uptimeMillis());
            staticLayout.draw(canvas);
            textPaint.setShader(null);
            this.A3 = this.x2;
            this.s3 = z(1100, this.p3, true);
            this.t3 = 0;
            try {
                bitmap2 = Bitmap.createBitmap(staticLayout2.getWidth() + cn.M(4.0f), Math.max(1, staticLayout2.getHeight()), config);
                staticLayout2.draw(new Canvas(bitmap2));
                this.t3 = z(1000, bitmap2, false);
            } catch (Throwable unused) {
            }
            bitmap2.recycle();
            RectF rectF = this.l0;
            float width2 = rectF.width();
            float centerY = rectF.centerY() - this.i3;
            float f3 = rectF.left;
            float f4 = this.h3;
            float f5 = centerY * 0.9f;
            this.f3 = ((f3 - (0.35f * width2)) - f4) + f5;
            this.g3 = (((width2 * 1.35f) + f3) - f4) + f5;
            this.d3 = Math.max(800L, Math.min(1200L, (Math.max(staticLayout.getLineCount(), staticLayout2.getLineCount()) * 70) + 700));
            float B = B(this.j3 * 0.9f);
            this.y3 = B;
            this.z3 = Math.max(B + 0.12f, B(((this.j3 + this.k3) * 0.9f) + staticLayout.getWidth()) + 0.06f);
            this.v3 = 0;
            this.u3 = 0;
            bfb bfbVar = this.Y2;
            bfbVar.a();
            bfbVar.e(this.O);
            bfbVar.b = yt3.k(this.O);
            bfbVar.R = cn.M(10.0f);
            this.c3 = SystemClock.uptimeMillis();
            float f6 = this.A2;
            if (f6 > 0.05f) {
                this.e3 = Math.max(this.e3, f6);
            }
            this.a3 = true;
        } catch (Throwable unused2) {
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || super.verifyDrawable(drawable);
    }

    public final void w(Canvas canvas, long j, float f, float f2, float f3, float f4, float f5) {
        float f6;
        bfb bfbVar;
        float f7 = (j - this.c3) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = cn.M(22.0f);
        float f8 = -cn.M(8.0f);
        float M2 = cn.M(8.0f) + this.S0.getWidth();
        float f9 = -cn.M(40.0f);
        float M3 = cn.M(40.0f) + this.S0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M3, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.S0.draw(canvas);
        y(this.G3, x2 - cn.M(48.0f), x2);
        LinearGradient linearGradient = this.G3;
        Paint paint = this.D3;
        paint.setShader(linearGradient);
        canvas.drawRect(f8, f9, M2, M3, paint);
        y(this.F3, x2 - M, x2);
        LinearGradient linearGradient2 = this.F3;
        Paint paint2 = this.C3;
        paint2.setShader(linearGradient2);
        canvas.drawRect(f8, f9, M2, M3, paint2);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
        if (this.p3 == null || x - M >= this.g3) {
            f6 = 2.0f;
        } else {
            canvas.save();
            canvas.translate(this.h3, this.i3);
            float max = Math.max(M2, this.p3.getWidth());
            f6 = 2.0f;
            int saveLayer2 = canvas.saveLayer(f8, this.j3 - cn.M(2.0f), max, this.j3 + this.k3 + cn.M(2.0f), null);
            Paint paint3 = this.B3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.p3, -this.w3, -this.x3, paint3);
            y(this.E3, x, M + x);
            paint2.setShader(this.E3);
            canvas.drawRect(f8, f9, max, Math.max(M3, cn.M(40.0f) + this.p3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        }
        float f10 = cn.p;
        long j2 = this.d3;
        float max2 = Math.max(0.05f, Math.min(j2, j2 - (j - this.c3)) / 1000.0f);
        while (true) {
            int i2 = this.u3;
            int i3 = this.s3;
            bfbVar = this.Y2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.q3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            bfbVar.h(this.h3 + fArr[i4], this.i3 + fArr[i4 + 1], ((bfbVar.d() * 34.0f) + 10.0f) * f10, (-((bfbVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (bfbVar.d() * 0.3f) + 0.26f), 0.0f);
            this.u3++;
        }
        float f11 = f4 - f2;
        while (true) {
            int i5 = this.v3;
            if (i5 >= this.t3) {
                break;
            }
            float[] fArr2 = this.r3;
            int i6 = i5 * 3;
            if (fArr2[i6 + 2] > x) {
                break;
            }
            this.v3 = i5 + 1;
            float f12 = fArr2[i6 + 1];
            if (f12 >= f11 - cn.M(f6) && f12 <= f11 + f5 + cn.M(f6)) {
                float f13 = f + this.r3[i6];
                float f14 = f2 + f12;
                bfbVar.i((((bfbVar.d() * 16.0f) + 6.0f) * f10) + f13, ((bfbVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (bfbVar.d() * 0.08f) + 0.099999994f));
            }
        }
        if (f7 * 1000.0f >= this.d3) {
            this.a3 = false;
            Bitmap bitmap = this.p3;
            if (bitmap != null) {
                bitmap.recycle();
                this.p3 = null;
            }
        }
    }

    public final float x(float f) {
        float interpolation = b4.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f * 1000.0f) / (this.d3 - 60.0f))));
        float f2 = this.f3;
        return rl4.z(this.g3, f2, interpolation, f2);
    }

    public final void y(LinearGradient linearGradient, float f, float f2) {
        float f3 = f / 1.3453624f;
        Matrix matrix = this.H3;
        matrix.reset();
        matrix.setScale(Math.max(0.01f, (f2 / 1.3453624f) - f3), 1.0f);
        matrix.postRotate(41.987213f);
        matrix.postTranslate(0.7432941f * f3, f3 * 0.6689647f);
        linearGradient.setLocalMatrix(matrix);
    }

    public final int z(int i, Bitmap bitmap, boolean z) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int max = Math.max(1, Math.round(cn.p * 0.8f));
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += max) {
            if (z) {
                float f = i3;
                float f2 = this.j3;
                float f3 = max;
                if (f >= f2 - f3) {
                    if (f > f2 + this.k3 + f3) {
                    }
                }
            }
            for (int i4 = 0; i4 < width; i4 += max) {
                if ((iArr[(i3 * width) + i4] >>> 24) > 90) {
                    i2++;
                }
            }
        }
        float f4 = i2 > i ? i / i2 : 1.0f;
        int min = Math.min(i2, i + 32) * 3;
        float[] fArr = z ? this.q3 : this.r3;
        if (fArr.length < min) {
            fArr = new float[min];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < height; i6 += max) {
            if (z) {
                float f5 = i6;
                float f6 = this.j3;
                float f7 = max;
                if (f5 >= f6 - f7) {
                    if (f5 > f6 + this.k3 + f7) {
                    }
                }
            }
            for (int i7 = 0; i7 < width; i7 += max) {
                if ((iArr[(i6 * width) + i7] >>> 24) > 90) {
                    bfb bfbVar = this.Y2;
                    if (bfbVar.d() <= f4) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((bfbVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((bfbVar.d() - 0.5f) * f8) + i6;
                            int i9 = i5 * 3;
                            fArr[i9] = d;
                            fArr[i9 + 1] = d2;
                            fArr[i9 + 2] = (d2 * 0.9f) + d;
                            i5 = i8;
                        }
                    }
                }
            }
        }
        Integer[] numArr = new Integer[i5];
        for (int i10 = 0; i10 < i5; i10++) {
            numArr[i10] = Integer.valueOf(i10);
        }
        Arrays.sort(numArr, new ss3(fArr, (byte) 4));
        float[] copyOf = Arrays.copyOf(fArr, i5 * 3);
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 * 3;
            int intValue = numArr[i11].intValue() * 3;
            fArr[i12] = copyOf[intValue];
            fArr[i12 + 1] = copyOf[intValue + 1];
            fArr[i12 + 2] = copyOf[intValue + 2];
        }
        if (z) {
            this.q3 = fArr;
            return i5;
        }
        this.r3 = fArr;
        return i5;
    }
}
