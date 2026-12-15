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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class vxc extends View {
    public static int P3;
    public static long T3;
    public static int U3;
    public static int V3;
    public static float W3;
    public long A0;
    public float A1;
    public final RectF A2;
    public final Paint A3;
    public float B0;
    public float B1;
    public Drawable B2;
    public LinearGradient B3;
    public long C0;
    public final String C1;
    public rm0 C2;
    public LinearGradient C3;
    public float D0;
    public String D1;
    public boolean D2;
    public LinearGradient D3;
    public final Matrix E;
    public float E0;
    public String E1;
    public boolean E2;
    public final Matrix E3;
    public LinearGradient F;
    public long F0;
    public oy F1;
    public boolean F2;
    public LinearGradient F3;
    public final sc G;
    public float G0;
    public String G1;
    public long G2;
    public LinearGradient G3;
    public rm0 H;
    public float H0;
    public String H1;
    public float H2;
    public final Matrix H3;
    public rm0 I;
    public float I0;
    public float I1;
    public float[] I2;
    public float I3;
    public float J;
    public float J0;
    public float J1;
    public int J2;
    public final rxc J3;
    public float K;
    public boolean K0;
    public float K1;
    public int K2;
    public boolean K3;
    public boolean L;
    public final int L0;
    public float L1;
    public float L2;
    public boolean L3;
    public int M;
    public LinearGradient M0;
    public float M1;
    public float M2;
    public final int[] M3;
    public int N;
    public final Matrix N0;
    public float N1;
    public float N2;
    public int O;
    public String O0;
    public float O1;
    public float O2;
    public int P;
    public StaticLayout P0;
    public boolean P1;
    public final ArrayList P2;
    public boolean Q;
    public StaticLayout Q0;
    public final RectF Q1;
    public final Paint Q2;
    public boolean R;
    public StaticLayout R0;
    public final RectF R1;
    public final RectF R2;
    public boolean S;
    public StaticLayout S0;
    public final RectF S1;
    public final f73 S2;
    public float T;
    public float T0;
    public Drawable T1;
    public final float[] T2;
    public float U;
    public float U0;
    public Drawable U1;
    private final Path U2;
    public float V;
    public int V0;
    public Drawable V1;
    public final h5b V2;
    public float W;
    public final Paint W0;
    public final int W1;
    public boolean W2;
    public final Paint X0;
    public LinearGradient X1;
    public boolean X2;
    private final Path Y0;
    public LinearGradient Y1;
    public boolean Y2;
    private final Path Z0;
    public final Matrix Z1;
    public long Z2;
    public final zha a;
    public float a0;
    public final PathMeasure a1;
    public final TextPaint a2;
    public long a3;
    public final yxb b;
    public float b0;
    public long b1;
    public final Matrix b2;
    public float b3;
    public final dq3 c;
    public float c0;
    public int c1;
    public final TextPaint c2;
    public float c3;
    public final TextPaint d;
    public float d0;
    public float d1;
    public rm0 d2;
    public float d3;
    public final TextPaint e;
    public int e0;
    public long e1;
    public rm0 e2;
    public float e3;
    public final TextPaint f;
    public long f0;
    public final ArrayList f1;
    public rm0 f2;
    public float f3;
    public long g0;
    public boolean g1;
    public String[] g2;
    public float g3;
    public int h;
    public final RectF h0;
    public int[] h1;
    public float h2;
    public float h3;
    public final RectF i0;
    public final ArrayList i1;
    public float i2;
    public float i3;
    public final RectF j0;
    public final Paint j1;
    public float j2;
    public float j3;
    public final RectF k0;
    public float k1;
    public long k2;
    public float k3;
    public final RectF l0;
    public boolean l1;
    public LinearGradient l2;
    public float l3;
    public boolean m0;
    public float m1;
    public RadialGradient m2;
    public Bitmap m3;
    public final TextPaint n;
    public float n0;
    public float n1;
    public LinearGradient n2;
    public float[] n3;
    public float o0;
    public boolean o1;
    public final Paint o2;
    public float[] o3;
    public float p0;
    public int p1;
    public final Paint p2;
    public int p3;
    public float q0;
    public boolean q1;
    public final Paint q2;
    public int q3;
    public final Paint r;
    public float r0;
    public float r1;
    public final Paint r2;
    public int r3;
    public final Paint s;
    public float s0;
    public boolean s1;
    public final Matrix s2;
    public int s3;
    public float t0;
    public final RectF t1;
    public final RectF t2;
    public float t3;
    public float u0;
    private final Path u1;
    public boolean u2;
    public float u3;
    public float v0;
    private final Path v1;
    public boolean v2;
    public float v3;
    public final Paint w;
    public float w0;
    public final Paint w1;
    public long w2;
    public float w3;
    public final Paint x;
    public float x0;
    public final Paint x1;
    public float x2;
    public boolean x3;
    public final Paint y;
    public float y0;
    public float y1;
    public float y2;
    public final Paint y3;
    public float z0;
    public boolean z1;
    public float z2;
    public final Paint z3;
    public static final float N3 = bm.M(19.0f);
    public static final float O3 = bm.M(3.0f);
    public static final float Q3 = bm.M(3.0f);
    public static final float R3 = bm.O(0.5f);
    public static final float S3 = bm.M(6.0f);
    public static final f73 X3 = new f73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final f73 Y3 = pq3.J;

    public vxc(Context context, yxb yxbVar, zha zhaVar) {
        super(context);
        this.c = new dq3();
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.h = rv7.d4;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        this.E = new Matrix();
        this.J = -1.0f;
        this.K = -1.0f;
        this.P = rv7.d4;
        this.e0 = -1;
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.s0 = -1.0f;
        this.B0 = -1.0f;
        this.E0 = -1.0f;
        this.G0 = Float.NaN;
        this.L0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.N0 = new Matrix();
        this.O0 = "";
        this.W0 = new Paint(1);
        this.X0 = new Paint(1);
        this.Y0 = new Path();
        this.Z0 = new Path();
        this.a1 = new PathMeasure();
        this.d1 = -1.0f;
        this.f1 = new ArrayList();
        this.h1 = new int[0];
        this.i1 = new ArrayList();
        this.j1 = new Paint(1);
        this.l1 = true;
        this.m1 = 1.0f;
        this.n1 = 1.0f;
        this.t1 = new RectF();
        this.u1 = new Path();
        this.v1 = new Path();
        this.w1 = new Paint(1);
        this.x1 = new Paint(1);
        this.A1 = Float.NaN;
        this.C1 = hi6.M0(2131744892, null);
        this.Q1 = new RectF();
        this.R1 = new RectF();
        this.S1 = new RectF();
        this.W1 = bm.M(36.0f);
        this.Z1 = new Matrix();
        this.a2 = new TextPaint(1);
        this.b2 = new Matrix();
        this.c2 = new TextPaint(1);
        this.h2 = Float.NaN;
        this.o2 = new Paint(1);
        this.p2 = new Paint(1);
        this.q2 = new Paint(1);
        this.r2 = new Paint(1);
        this.s2 = new Matrix();
        this.t2 = new RectF();
        this.A2 = new RectF();
        this.I2 = new float[0];
        this.P2 = new ArrayList();
        this.Q2 = new Paint(1);
        this.R2 = new RectF();
        this.S2 = f73.h;
        this.T2 = new float[2];
        this.U2 = new Path();
        this.V2 = new h5b(2200);
        this.a3 = 900L;
        this.n3 = new float[0];
        this.o3 = new float[0];
        this.y3 = new Paint();
        this.z3 = new Paint();
        this.A3 = new Paint();
        this.E3 = new Matrix();
        this.H3 = new Matrix();
        this.J3 = new rxc(this, (byte) 1);
        this.M3 = new int[2];
        this.b = yxbVar;
        this.a = zhaVar;
        sc scVar = new sc(context);
        this.G = scVar;
        scVar.setCallback(this);
        ps9.o(textPaint, bm.M(15.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L();
    }

    public static void I(uxc uxcVar, float f, float[] fArr) {
        float g = zu2.g(f, uxcVar.j, 0.12f, 1.0f, 0.0f);
        float f2 = uxcVar.l;
        float f3 = uxcVar.d;
        float f4 = f2 - f3;
        if (uxcVar.m) {
            fArr[0] = f3;
            fArr[1] = f2 - (f4 * g);
        } else {
            fArr[0] = (f4 * g) + f3;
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
        return io4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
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
        return Y3.getInterpolation(Math.max(0.0f, Math.min(1.0f, (j - this.Z2) / this.a3)));
    }

    public final float B(float f) {
        float f2 = 0.0f;
        if (this.d3 <= this.c3) {
            return 0.0f;
        }
        float f3 = this.a3 / 1000.0f;
        for (int i = 0; i < 24; i++) {
            float f4 = (f2 + f3) / 2.0f;
            if (x(f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        return Math.min(f3, this.a3 / 1000.0f);
    }

    public final void C() {
        if (this.c1 <= 0) {
            return;
        }
        if (this.O0.isEmpty()) {
            this.P0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.O0);
        ArrayList arrayList = this.f1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            txc txcVar = (txc) obj;
            int i2 = txcVar.b;
            if (i2 > txcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new fr3(txcVar, (byte) 1), txcVar.a, txcVar.b, 33);
            }
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            int[] iArr = this.h1;
            if (i4 >= iArr.length) {
                break;
            }
            int max = Math.max(0, iArr[i3]);
            int min = Math.min(spannableString.length(), this.h1[i4]);
            if (min > max) {
                spannableString.setSpan(new sxc((byte) 0), max, min, 33);
            }
            i3 += 2;
        }
        this.P0 = b(spannableString, this.d);
        ArrayList arrayList2 = this.i1;
        arrayList2.clear();
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            int[] iArr2 = this.h1;
            if (i6 >= iArr2.length) {
                return;
            }
            int max2 = Math.max(0, iArr2[i5]);
            int min2 = Math.min(spannableString.length(), this.h1[i6]);
            if (min2 > max2) {
                int lineForOffset = this.P0.getLineForOffset(max2);
                int lineForOffset2 = this.P0.getLineForOffset(min2);
                int i7 = lineForOffset;
                while (i7 <= lineForOffset2) {
                    StaticLayout staticLayout = this.P0;
                    float primaryHorizontal = i7 == lineForOffset ? staticLayout.getPrimaryHorizontal(max2) : staticLayout.getLineLeft(i7);
                    StaticLayout staticLayout2 = this.P0;
                    float primaryHorizontal2 = i7 == lineForOffset2 ? staticLayout2.getPrimaryHorizontal(min2) : staticLayout2.getLineRight(i7);
                    if ((i7 != lineForOffset2 || min2 <= 0 || min2 != this.P0.getLineStart(i7)) && primaryHorizontal2 - primaryHorizontal >= 1.0f) {
                        float f = Q3;
                        float lineTop = this.P0.getLineTop(i7);
                        float f2 = R3;
                        arrayList2.add(new RectF(primaryHorizontal - f, lineTop + f2, primaryHorizontal2 + f, this.P0.getLineBottom(i7) - f2));
                    }
                    i7++;
                }
            }
            i5 += 2;
        }
    }

    public final float D() {
        return this.n.measureText(hi6.M0(2131745274, null)) + bm.M(8.0f) + bm.M(22.0f) + bm.M(12.0f) + bm.M(16.0f);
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
        h5b h5bVar;
        float f3;
        int i;
        h5b h5bVar2;
        int i2;
        float f4;
        float f5;
        float f6;
        uxc uxcVar;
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
                    if (arrayList7.isEmpty() || ((Integer) o40.h(1, arrayList7)).intValue() < length - 1) {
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
        boolean equals = Arrays.equals(iArr, this.h1);
        if (t(iArr) > t(this.h1) && sb2.length() <= this.O0.length()) {
            this.l1 = true;
        } else if (sb2.length() > this.O0.length()) {
            this.l1 = false;
        }
        if (sb2.equals(this.O0) && equals) {
            if (!this.W2 || (staticLayout = this.P0) == null) {
                return;
            }
            this.W2 = false;
            v(staticLayout, staticLayout);
            invalidate();
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str3 = this.O0;
        Object[] objArr2 = sb2.equals(str3) && t(iArr) < t(this.h1) && this.P0 != null && !this.D2;
        this.h1 = iArr;
        boolean z3 = this.W2;
        ArrayList arrayList8 = this.f1;
        if (z3 && !str3.isEmpty() && !sb2.equals(str3) && this.P0 != null) {
            this.W2 = false;
            arrayList8.clear();
            this.Q0 = null;
            this.h1 = iArr;
            this.O0 = sb2;
            StaticLayout staticLayout2 = this.P0;
            C();
            v(staticLayout2, this.P0);
            invalidate();
            return;
        }
        if (sb2.equals(str3)) {
            if (objArr2 != false) {
                this.Q0 = this.P0;
                this.g1 = true;
                this.b1 = uptimeMillis;
            }
        } else if (sb2.startsWith(str3) || str3.isEmpty()) {
            int min = Math.min(str3.length(), sb2.length());
            int i9 = 0;
            while (i9 < min && str3.charAt(i9) == sb2.charAt(i9)) {
                i9++;
            }
            for (int size2 = arrayList8.size() - 1; size2 >= 0; size2--) {
                txc txcVar = (txc) arrayList8.get(size2);
                if (txcVar.a >= i9 || uptimeMillis - txcVar.c > 1550) {
                    arrayList8.remove(size2);
                } else if (txcVar.b > i9) {
                    txcVar.b = i9;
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
                txc txcVar2 = new txc();
                txcVar2.a = i9;
                txcVar2.b = i11;
                txcVar2.d = i9 < str3.length() ? 1.0f : 0.0f;
                txcVar2.c = (Math.min(i10, 5) * 40) + uptimeMillis;
                arrayList8.add(txcVar2);
                i10++;
                i9 = i11;
            }
        } else {
            if (this.R || !this.S || this.P0 == null || sb2.isEmpty()) {
                j = uptimeMillis;
                arrayList2 = arrayList8;
                j2 = 1550;
            } else {
                StaticLayout staticLayout3 = this.P0;
                j2 = 1550;
                boolean z4 = this.D2;
                ArrayList arrayList9 = this.P2;
                if (z4) {
                    arrayList4 = new ArrayList();
                    int size3 = arrayList9.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj = arrayList9.get(i12);
                        i12++;
                        int i13 = i6;
                        uxc uxcVar2 = (uxc) obj;
                        if (!this.E2 || !uxcVar2.b) {
                            float f7 = uxcVar2.n;
                            float f8 = uxcVar2.o;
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
                        this.E2 = z5;
                        for (int i19 = i14; i19 < arrayList5.size(); i19++) {
                            int[] iArr4 = (int[]) arrayList5.get(i19);
                            uxc uxcVar3 = new uxc();
                            uxcVar3.n = Float.NaN;
                            uxcVar3.o = Float.NaN;
                            uxcVar3.a = str2.substring(iArr4[i14], iArr4[z2 ? 1 : 0]);
                            boolean z6 = zArr2[i19];
                            uxcVar3.b = z6;
                            uxcVar3.c = (z5 == 0 && z6) ? z2 ? 1 : 0 : i14;
                            if (z5 != 0) {
                                int lineForOffset = staticLayout3.getLineForOffset(iArr4[i14]);
                                uxcVar3.d = staticLayout3.getPrimaryHorizontal(iArr4[i14]);
                                uxcVar3.e = staticLayout3.getLineBaseline(lineForOffset);
                                uxcVar3.f = staticLayout3.getLineTop(lineForOffset);
                                uxcVar3.g = staticLayout3.getLineBottom(lineForOffset);
                                o(uxcVar3, arrayList4, i19);
                            }
                            arrayList9.add(uxcVar3);
                        }
                        TextPaint textPaint = this.d;
                        h5b h5bVar3 = this.V2;
                        if (z5 == 0) {
                            int size4 = arrayList9.size();
                            int i20 = i14;
                            int i21 = i20;
                            f = 4.0f;
                            while (i20 < size4) {
                                Object obj2 = arrayList9.get(i20);
                                i20++;
                                uxc uxcVar4 = (uxc) obj2;
                                if (!uxcVar4.c) {
                                    int[] iArr5 = (int[]) K.get(i21);
                                    int lineForOffset2 = staticLayout3.getLineForOffset(iArr5[i14]);
                                    uxcVar4.d = staticLayout3.getPrimaryHorizontal(iArr5[i14]);
                                    uxcVar4.e = staticLayout3.getLineBaseline(lineForOffset2);
                                    o(uxcVar4, arrayList4, i21);
                                    i21++;
                                }
                            }
                            f2 = 2.0f;
                            this.L2 = this.i3;
                            this.M2 = this.j3;
                            this.G2 = SystemClock.uptimeMillis();
                            this.D2 = z2 ? 1 : 0;
                        } else {
                            f = 4.0f;
                            f2 = 2.0f;
                            this.L2 = this.i3;
                            this.M2 = this.j3;
                            this.N2 = this.k3;
                            this.O2 = Math.max(1.0f, this.l3);
                            SpannableString spannableString = new SpannableString(str3);
                            u(true, 0.0f);
                            for (int i22 = i14; i22 < arrayList9.size(); i22++) {
                                uxc uxcVar5 = (uxc) arrayList9.get(i22);
                                float measureText = textPaint.measureText(uxcVar5.a);
                                uxcVar5.k = measureText;
                                uxcVar5.l = uxcVar5.d + measureText;
                                if (uxcVar5.b) {
                                    int i23 = i22 + 1;
                                    uxc uxcVar6 = i23 < arrayList9.size() ? (uxc) arrayList9.get(i23) : null;
                                    if (uxcVar6 != null && uxcVar6.b && Math.abs(uxcVar6.f - uxcVar5.f) < 1.0f) {
                                        uxcVar5.l = uxcVar6.d;
                                    }
                                }
                            }
                            h5bVar3.a();
                            h5bVar3.e(this.L);
                            h5bVar3.b = dq3.k(this.L);
                            float f9 = 10.0f;
                            h5bVar3.R = bm.M(10.0f);
                            int size5 = arrayList9.size();
                            int i24 = i14;
                            int i25 = i24;
                            while (i25 < size5) {
                                Object obj3 = arrayList9.get(i25);
                                i25++;
                                uxc uxcVar7 = (uxc) obj3;
                                int indexOf = str3.indexOf(uxcVar7.a, i24);
                                int length2 = uxcVar7.a.length() + indexOf;
                                if (!uxcVar7.b) {
                                    spannableString.setSpan(new ForegroundColorSpan(i14), indexOf, length2, 33);
                                }
                                i24 = length2;
                                i14 = 0;
                            }
                            textPaint.setAlpha(rv7.d4);
                            StaticLayout b = b(spannableString, textPaint);
                            try {
                                bitmap = Bitmap.createBitmap(b.getWidth() + bm.M(4.0f), Math.max(1, b.getHeight()), Bitmap.Config.ARGB_8888);
                                try {
                                    b.draw(new Canvas(bitmap));
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    int[] iArr6 = new int[width * height];
                                    try {
                                        bitmap.getPixels(iArr6, 0, width, 0, 0, width, height);
                                        int i26 = width;
                                        int max = Math.max(1, Math.round(bm.p * 0.8f));
                                        int i27 = 0;
                                        for (int i28 = 0; i28 < height; i28 += max) {
                                            for (int i29 = 0; i29 < i26; i29 += max) {
                                                if ((iArr6[(i28 * i26) + i29] >>> 24) > 90) {
                                                    i27++;
                                                }
                                            }
                                        }
                                        float f10 = i27 > 1400 ? 1400.0f / i27 : 1.0f;
                                        float f11 = bm.p;
                                        int i30 = 0;
                                        while (i30 < height) {
                                            float f12 = f9;
                                            float f13 = i30;
                                            float f14 = this.N2;
                                            float f15 = max;
                                            if (f13 >= f14 - f15 && f13 <= f14 + this.O2 + f15) {
                                                int i31 = 0;
                                                while (i31 < i26) {
                                                    h5bVar = h5bVar3;
                                                    if ((iArr6[(i30 * i26) + i31] >>> 24) > 90) {
                                                        try {
                                                            if (h5bVar.d() <= f10) {
                                                                float f16 = i31;
                                                                int size6 = arrayList9.size();
                                                                i2 = i26;
                                                                int i32 = 0;
                                                                uxc uxcVar8 = null;
                                                                while (i32 < size6) {
                                                                    Object obj4 = arrayList9.get(i32);
                                                                    int i33 = i32 + 1;
                                                                    uxc uxcVar9 = (uxc) obj4;
                                                                    float f17 = f13;
                                                                    if (uxcVar9.b && f17 >= uxcVar9.f && f17 <= uxcVar9.g && f16 >= uxcVar9.d - bm.M(2.0f)) {
                                                                        if (uxcVar8 != null) {
                                                                            uxcVar = uxcVar9;
                                                                            if (uxcVar9.d > uxcVar8.d) {
                                                                            }
                                                                        } else {
                                                                            uxcVar = uxcVar9;
                                                                        }
                                                                        uxcVar8 = uxcVar;
                                                                    }
                                                                    i32 = i33;
                                                                    f13 = f17;
                                                                }
                                                                f4 = f13;
                                                                float f18 = uxcVar8 != null ? uxcVar8.j : 0.0f;
                                                                if (uxcVar8 != null) {
                                                                    float f19 = uxcVar8.d;
                                                                    f5 = f18;
                                                                    f6 = Math.max(0.0f, Math.min(1.0f, (f16 - f19) / Math.max(1.0f, uxcVar8.l - f19)));
                                                                } else {
                                                                    f5 = f18;
                                                                    f6 = 0.0f;
                                                                }
                                                                if (uxcVar8 != null && uxcVar8.m) {
                                                                    f6 = 1.0f - f6;
                                                                }
                                                                h5bVar.h(((h5bVar.d() - 0.5f) * f15) + this.L2 + f16, ((h5bVar.d() - 0.5f) * f15) + this.M2 + f4, ((h5bVar.d() * 30.0f) + 8.0f) * f11, (-((h5bVar.d() * 26.0f) + f12)) * f11, (h5bVar.d() * 0.34f) + 0.32f, (f6 * 0.12f) + f5);
                                                                i31 += max;
                                                                h5bVar3 = h5bVar;
                                                                i26 = i2;
                                                                f13 = f4;
                                                            }
                                                        } catch (Throwable unused) {
                                                            h5bVar3 = h5bVar;
                                                            bitmap = bitmap;
                                                            if (bitmap != null) {
                                                                bitmap.recycle();
                                                            }
                                                            this.G2 = SystemClock.uptimeMillis();
                                                            this.D2 = true;
                                                            arrayList2.clear();
                                                            uxc uxcVar10 = null;
                                                            this.Q0 = null;
                                                            this.h1 = iArr;
                                                            this.O0 = sb2;
                                                            C();
                                                            if (this.P0 != null) {
                                                            }
                                                            invalidate();
                                                            return;
                                                        }
                                                    }
                                                    i2 = i26;
                                                    f4 = f13;
                                                    i31 += max;
                                                    h5bVar3 = h5bVar;
                                                    i26 = i2;
                                                    f13 = f4;
                                                }
                                            }
                                            i30 += max;
                                            h5bVar3 = h5bVar3;
                                            f9 = f12;
                                            i26 = i26;
                                        }
                                        h5bVar = h5bVar3;
                                        float M = bm.M(3.0f);
                                        int size7 = arrayList9.size();
                                        int i34 = 0;
                                        while (i34 < size7) {
                                            Object obj5 = arrayList9.get(i34);
                                            i34++;
                                            uxc uxcVar11 = (uxc) obj5;
                                            if (uxcVar11.b) {
                                                float f20 = uxcVar11.f;
                                                float f21 = R3;
                                                float f22 = f20 + f21;
                                                float f23 = uxcVar11.g - f21;
                                                float f24 = this.N2;
                                                if (f23 >= f24 && f22 <= f24 + this.O2) {
                                                    float f25 = uxcVar11.d;
                                                    boolean r = r(uxcVar11);
                                                    float f26 = Q3;
                                                    float f27 = f25 - (r ? f26 : 0.0f);
                                                    float f28 = uxcVar11.l;
                                                    if (!q(uxcVar11)) {
                                                        f26 = 0.0f;
                                                    }
                                                    float f29 = f28 + f26;
                                                    float f30 = M / 2.0f;
                                                    float f31 = f22 + f30;
                                                    while (f31 < f23) {
                                                        float f32 = f27 + f30;
                                                        while (f32 < f29) {
                                                            if (h5bVar.d() > 0.5f) {
                                                                f3 = M;
                                                                i = size7;
                                                                h5bVar2 = h5bVar;
                                                            } else {
                                                                f3 = M;
                                                                float f33 = uxcVar11.d;
                                                                i = size7;
                                                                float max2 = Math.max(0.0f, Math.min(1.0f, (f32 - f33) / Math.max(1.0f, uxcVar11.l - f33)));
                                                                if (uxcVar11.m) {
                                                                    max2 = 1.0f - max2;
                                                                }
                                                                h5bVar.h(((h5bVar.d() - 0.5f) * f3) + this.L2 + f32, ((h5bVar.d() - 0.5f) * f3) + this.M2 + f31, ((h5bVar.d() * 22.0f) + 6.0f) * f11, (-((h5bVar.d() * 20.0f) + 8.0f)) * f11, (h5bVar.d() * 0.3f) + 0.26f, (max2 * 0.12f) + uxcVar11.j);
                                                                h5bVar2 = h5bVar;
                                                            }
                                                            f32 += f3;
                                                            h5bVar = h5bVar2;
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
                                        h5bVar3 = h5bVar;
                                        bitmap.recycle();
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable unused3) {
                                }
                            } catch (Throwable unused4) {
                                bitmap = null;
                            }
                            this.G2 = SystemClock.uptimeMillis();
                            this.D2 = true;
                        }
                        arrayList2.clear();
                        uxc uxcVar102 = null;
                        this.Q0 = null;
                        this.h1 = iArr;
                        this.O0 = sb2;
                        C();
                        if (this.P0 != null) {
                            this.D2 = false;
                        } else {
                            String str4 = this.O0;
                            int size8 = arrayList9.size();
                            int i35 = 0;
                            int i36 = 0;
                            while (true) {
                                if (i36 < size8) {
                                    Object obj6 = arrayList9.get(i36);
                                    i36++;
                                    uxc uxcVar12 = (uxc) obj6;
                                    if (!uxcVar12.b || !this.E2) {
                                        int indexOf2 = str4.indexOf(uxcVar12.a, i35);
                                        if (indexOf2 < 0) {
                                            this.D2 = false;
                                            break;
                                        }
                                        int length3 = uxcVar12.a.length() + indexOf2;
                                        int lineForOffset3 = this.P0.getLineForOffset(indexOf2);
                                        uxcVar12.h = this.P0.getPrimaryHorizontal(indexOf2);
                                        uxcVar12.i = this.P0.getLineBaseline(lineForOffset3);
                                        uxcVar12.p = indexOf2;
                                        uxcVar12.k = textPaint.measureText(uxcVar12.a);
                                        uxcVar12.q = false;
                                        int i37 = 0;
                                        while (true) {
                                            int i38 = i37 + 1;
                                            int[] iArr7 = this.h1;
                                            if (i38 >= iArr7.length) {
                                                break;
                                            }
                                            if (indexOf2 >= iArr7[i37] && indexOf2 < iArr7[i38]) {
                                                uxcVar12.q = true;
                                            }
                                            i37 += 2;
                                        }
                                        i35 = length3;
                                    }
                                } else {
                                    this.H2 = 0.48000002f;
                                    this.K2 = 0;
                                    this.J2 = 0;
                                    if (!this.E2) {
                                        int size9 = arrayList9.size();
                                        int i39 = 0;
                                        while (i39 < size9) {
                                            Object obj7 = arrayList9.get(i39);
                                            i39++;
                                            boolean z7 = ((uxc) obj7).c;
                                        }
                                        SpannableString spannableString2 = new SpannableString(str4);
                                        u(false, 0.14f);
                                        int size10 = arrayList9.size();
                                        int i40 = 0;
                                        while (i40 < size10) {
                                            Object obj8 = arrayList9.get(i40);
                                            i40++;
                                            uxc uxcVar13 = (uxc) obj8;
                                            if (uxcVar13.c) {
                                                this.H2 = Math.max(this.H2, uxcVar13.j + 0.26f + 0.12f + 0.45f);
                                            } else {
                                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
                                                int i41 = uxcVar13.p;
                                                spannableString2.setSpan(foregroundColorSpan, i41, uxcVar13.a.length() + i41, 33);
                                            }
                                        }
                                        h5bVar3.a();
                                        h5bVar3.e(this.L);
                                        h5bVar3.b = dq3.k(this.L);
                                        h5bVar3.R = 0.0f;
                                        textPaint.setAlpha(rv7.d4);
                                        StaticLayout b2 = b(spannableString2, textPaint);
                                        try {
                                            createBitmap = Bitmap.createBitmap(b2.getWidth() + bm.M(f), Math.max(1, b2.getHeight()), Bitmap.Config.ARGB_8888);
                                        } catch (Throwable unused5) {
                                            bitmap2 = null;
                                        }
                                        try {
                                            b2.draw(new Canvas(createBitmap));
                                            int width2 = createBitmap.getWidth();
                                            int height2 = createBitmap.getHeight();
                                            int[] iArr8 = new int[width2 * height2];
                                            createBitmap.getPixels(iArr8, 0, width2, 0, 0, width2, height2);
                                            int max3 = Math.max(1, Math.round(bm.p * 0.8f));
                                            int i42 = 0;
                                            for (int i43 = 0; i43 < height2; i43 += max3) {
                                                for (int i44 = 0; i44 < width2; i44 += max3) {
                                                    if ((iArr8[(i43 * width2) + i44] >>> 24) > 90) {
                                                        i42++;
                                                    }
                                                }
                                            }
                                            float f35 = i42 > 1300 ? 1300.0f / i42 : 1.0f;
                                            if (this.I2.length < Math.min(i42, 1340) * 3) {
                                                this.I2 = new float[Math.min(i42, 1340) * 3];
                                            }
                                            int i45 = 0;
                                            while (i45 < height2) {
                                                int i46 = 0;
                                                while (i46 < width2) {
                                                    if ((iArr8[(i45 * width2) + i46] >>> 24) <= 90 || h5bVar3.d() > f35 || (this.J2 + 1) * 3 > this.I2.length) {
                                                        i3 = max3;
                                                    } else {
                                                        int size11 = arrayList9.size();
                                                        uxc uxcVar14 = uxcVar102;
                                                        int i47 = 0;
                                                        while (i47 < size11) {
                                                            Object obj9 = arrayList9.get(i47);
                                                            i47++;
                                                            uxc uxcVar15 = (uxc) obj9;
                                                            if (uxcVar15.c) {
                                                                StaticLayout staticLayout4 = this.P0;
                                                                i4 = max3;
                                                                if (i45 >= staticLayout4.getLineTop(staticLayout4.getLineForOffset(uxcVar15.p))) {
                                                                    StaticLayout staticLayout5 = this.P0;
                                                                    if (i45 <= staticLayout5.getLineBottom(staticLayout5.getLineForOffset(uxcVar15.p)) && i46 >= uxcVar15.h - bm.M(f2) && (uxcVar14 == null || uxcVar15.h > uxcVar14.h)) {
                                                                        uxcVar14 = uxcVar15;
                                                                    }
                                                                }
                                                            } else {
                                                                i4 = max3;
                                                            }
                                                            max3 = i4;
                                                        }
                                                        i3 = max3;
                                                        if (uxcVar14 != null) {
                                                            float f36 = i46;
                                                            float max4 = Math.max(0.0f, Math.min(1.0f, (f36 - uxcVar14.h) / Math.max(1.0f, uxcVar14.k)));
                                                            if (uxcVar14.m) {
                                                                max4 = 1.0f - max4;
                                                            }
                                                            float[] fArr2 = this.I2;
                                                            int i48 = this.J2;
                                                            int i49 = i48 * 3;
                                                            fArr2[i49] = f36;
                                                            fArr2[i49 + 1] = i45;
                                                            fArr2[i49 + 2] = (max4 * 0.12f) + uxcVar14.j;
                                                            this.J2 = i48 + 1;
                                                        }
                                                    }
                                                    i46 += i3;
                                                    max3 = i3;
                                                    uxcVar102 = null;
                                                }
                                                i45 += max3;
                                                uxcVar102 = null;
                                            }
                                            float[] fArr3 = this.I2;
                                            Integer[] numArr = new Integer[this.J2];
                                            for (int i50 = 0; i50 < this.J2; i50++) {
                                                numArr[i50] = Integer.valueOf(i50);
                                            }
                                            Arrays.sort(numArr, new yo3(fArr3, (byte) 5));
                                            float[] copyOf = Arrays.copyOf(fArr3, this.J2 * 3);
                                            for (int i51 = 0; i51 < this.J2; i51++) {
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
                    txc txcVar3 = (txc) arrayList3.get(size12);
                    if (txcVar3.a >= i55 || j3 - txcVar3.c > j2) {
                        arrayList3.remove(size12);
                    } else if (txcVar3.b > i55) {
                        txcVar3.b = i55;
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
                    txc txcVar4 = new txc();
                    txcVar4.a = i55;
                    txcVar4.b = i56;
                    txcVar4.d = i55 < str3.length() ? 0.8f : 0.0f;
                    txcVar4.c = (Math.min(i53, 5) * 40) + j3;
                    arrayList3.add(txcVar4);
                    i53++;
                    i55 = i56;
                }
            } else {
                arrayList2.clear();
                this.Q0 = this.P0;
                this.g1 = false;
                this.b1 = j;
            }
        }
        this.O0 = sb2;
        C();
        invalidate();
    }

    public final void F(long j) {
        if (this.u2) {
            if (this.F3 == null) {
                int e = this.L ? dq3.e(-10777345) : this.N | (-16777216);
                int e2 = this.L ? dq3.e(-6128385) : hp2.f(0.3f, this.N | (-16777216), -1);
                float f = this.L ? 0.6f : 0.95f;
                int f2 = hp2.f(f, this.M, e);
                int f3 = hp2.f(f, this.M, e2);
                this.F3 = new LinearGradient(0.0f, 0.0f, bm.M(150.0f), 0.0f, new int[]{this.M, f2, hp2.f(0.5f, f2, f3), f3, this.M}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
            }
            float f4 = (j - this.w2) / 1000.0f;
            if (this.G3 == null) {
                int e3 = this.L ? dq3.e(-10777345) : this.N | (-16777216);
                int e4 = this.L ? dq3.e(-6128385) : hp2.f(0.3f, e3, -1);
                float M = bm.M(140.0f);
                int i = this.M;
                this.G3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i, e3, e4, e3, i}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            }
            float max = Math.max(bm.M(140.0f), this.c1);
            float f5 = (f4 % 1.4f) / 1.4f;
            float f6 = (3.0f - (f5 * 2.0f)) * f5 * f5;
            Matrix matrix = this.H3;
            matrix.reset();
            matrix.setRotate(12.0f);
            matrix.postTranslate(ps9.u(max, bm.M(140.0f), f6, -bm.M(140.0f)), 0.0f);
            this.G3.setLocalMatrix(matrix);
            this.d.setShader(this.G3);
        }
    }

    public final void G() {
        if (this.H == null) {
            zha zhaVar = this.a;
            this.H = zhaVar.j(this);
            this.I = zhaVar.j(this);
        }
        if (!this.Q) {
            this.Q = true;
            this.g0 = SystemClock.uptimeMillis();
            this.m0 = false;
            this.c.f();
            this.X2 = false;
            Bitmap bitmap = this.m3;
            if (bitmap != null) {
                bitmap.recycle();
                this.m3 = null;
            }
            this.D2 = false;
            this.V2.a();
            this.v2 = false;
            this.y2 = 0.0f;
            this.H1 = null;
            this.G1 = null;
            this.D1 = null;
            this.E1 = null;
            oy oyVar = this.F1;
            if (oyVar == null) {
                oyVar = new oy(this, this.e.getTextSize());
                this.F1 = oyVar;
            }
            oyVar.i(hi6.M0(2131744873, null), false);
            this.R0 = null;
            this.I1 = 0.0f;
            this.u2 = false;
            this.x2 = 0.0f;
            this.j2 = 0.0f;
            this.W2 = false;
            this.K3 = false;
            this.L3 = false;
        }
        setVisibility(0);
        invalidate();
    }

    public final void H(float f, float f2, float f3, long j, Canvas canvas) {
        h5b h5bVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        uxc uxcVar;
        float f9;
        char c;
        uxc uxcVar2;
        int i;
        float f10;
        Canvas canvas2 = canvas;
        float f11 = (j - this.G2) / 1000.0f;
        float f12 = 0.4f;
        float f13 = 1.0f;
        float f14 = 0.0f;
        float interpolation = this.S2.getInterpolation(zu2.g(f11, 0.08f, 0.4f, 1.0f, 0.0f));
        int i2 = this.M;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        ArrayList arrayList = this.P2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            uxc uxcVar3 = (uxc) arrayList.get(i3);
            if (uxcVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - uxcVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float M = bm.M(10.0f);
                    float f15 = uxcVar3.h;
                    float f16 = uxcVar3.k;
                    float f17 = (M + f16) * max;
                    float f18 = f17 + f15;
                    f4 = f12;
                    if (uxcVar3.m) {
                        f15 += f16;
                    } else {
                        f17 = bm.M(4.0f);
                    }
                    float f19 = f15 - f17;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - uxcVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(hp2.f(j4c.z(max2, 2.0f, 3.0f, max2 * max2), this.N, uxcVar3.q ? P3 : this.M));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f19, (f2 + uxcVar3.i) - bm.M(40.0f), uxcVar3.m ? f + uxcVar3.h + uxcVar3.k + bm.M(4.0f) : f + f18, f2 + uxcVar3.i + bm.M(20.0f));
                    canvas2.drawText(uxcVar3.a, f + uxcVar3.h, f2 + uxcVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.M);
                    uxcVar3.n = f + uxcVar3.h;
                    uxcVar3.o = f2 + uxcVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (uxcVar3.b) {
                    boolean r = r(uxcVar3);
                    float[] fArr = this.T2;
                    if (r) {
                        int indexOf = arrayList.indexOf(uxcVar3);
                        int i5 = indexOf;
                        while (!q((uxc) arrayList.get(i5))) {
                            i5++;
                        }
                        uxc uxcVar4 = (uxc) arrayList.get(i5);
                        float f20 = this.M2;
                        float f21 = uxcVar3.f + f20;
                        float f22 = R3;
                        float f23 = f21 + f22;
                        f9 = 0.5f;
                        float f24 = (f20 + uxcVar3.g) - f22;
                        float f25 = this.L2;
                        c = 1;
                        float f26 = uxcVar3.d + f25;
                        float f27 = Q3;
                        float f28 = f25 + uxcVar4.l + f27;
                        RectF rectF = this.R2;
                        rectF.set(f26 - f27, f23, f28, f24);
                        this.U2.rewind();
                        Path path = this.U2;
                        float f29 = S3;
                        uxc uxcVar5 = uxcVar3;
                        path.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.U2);
                        int i6 = this.O;
                        float f30 = f23;
                        Paint paint = this.Q2;
                        paint.setColor(i6);
                        paint.setAlpha((int) (Color.alpha(this.O) * f3));
                        int i7 = indexOf;
                        while (i7 <= i5) {
                            uxc uxcVar6 = (uxc) arrayList.get(i7);
                            I(uxcVar6, f11, fArr);
                            float f31 = fArr[1];
                            float f32 = fArr[0];
                            if (f31 - f32 < 0.5f) {
                                uxcVar2 = uxcVar5;
                                i = i5;
                                f10 = f30;
                            } else {
                                if (f32 <= uxcVar6.d + 0.5f && i7 == indexOf) {
                                    f32 -= f27;
                                }
                                if (f31 >= uxcVar6.l - 0.5f && i7 == i5) {
                                    f31 += f27;
                                }
                                float f33 = this.L2;
                                float f34 = f33 + f32;
                                float f35 = f33 + f31;
                                uxcVar2 = uxcVar5;
                                i = i5;
                                f10 = f30;
                                canvas2 = canvas;
                                canvas2.drawRect(f34, f10, f35, f24, paint);
                            }
                            i7++;
                            f30 = f10;
                            i5 = i;
                            uxcVar5 = uxcVar2;
                        }
                        uxcVar = uxcVar5;
                        canvas2.restore();
                    } else {
                        uxcVar = uxcVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    I(uxcVar, f11, fArr);
                    if (Math.min(fArr[c], (uxcVar.d + uxcVar.k) + bm.M(4.0f)) - Math.max(fArr[0], uxcVar.d - bm.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f36 = this.L2;
                        float f37 = fArr[0];
                        float f38 = uxcVar.d;
                        if (f37 <= f38 + f9) {
                            f37 = f38 - bm.M(4.0f);
                        }
                        float f39 = f36 + f37;
                        float M2 = (this.M2 + uxcVar.f) - bm.M(4.0f);
                        float f40 = this.L2;
                        float f41 = fArr[c];
                        if (f41 >= uxcVar.l - f9) {
                            f41 = uxcVar.d + uxcVar.k + bm.M(4.0f);
                        }
                        canvas2.clipRect(f39, M2, f40 + f41, this.M2 + uxcVar.g + bm.M(4.0f));
                        textPaint.setColor(P3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(uxcVar.a, this.L2 + uxcVar.d, this.M2 + uxcVar.e, textPaint);
                        textPaint.setColor(this.M);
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
                    float f42 = this.L2 + uxcVar3.d;
                    float f43 = this.M2 + uxcVar3.e;
                    float f44 = f + uxcVar3.h;
                    float f45 = f2 + uxcVar3.i;
                    textPaint.setColor((this.E2 || !uxcVar3.q) ? this.M : P3);
                    float f46 = 255.0f * f3 * f5;
                    float f47 = f45 - f43;
                    if (Math.abs(f47) > textPaint.getTextSize() * 1.9f) {
                        f8 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f6 = f11;
                        f7 = f5;
                        float g = zu2.g(interpolation, 0.25f, 0.55f, f7, 0.0f);
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (f46 * max3));
                            canvas2.drawText(uxcVar3.a, f42, f43, textPaint);
                        }
                        if (g > 0.0f) {
                            textPaint.setAlpha((int) (f46 * g));
                            canvas2.drawText(uxcVar3.a, f44, f45, textPaint);
                        }
                        textPaint.setColor(this.M);
                        uxcVar3.n = f44;
                        uxcVar3.o = f45;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float z = io4.z(f44, f42, interpolation, f42);
                        float f48 = (f47 * interpolation) + f43;
                        textPaint.setAlpha((int) f46);
                        canvas2.drawText(uxcVar3.a, z, f48, textPaint);
                        textPaint.setColor(this.M);
                        uxcVar3.n = z;
                        uxcVar3.o = f48;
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
        textPaint.setAlpha(rv7.d4);
        float f51 = bm.p;
        while (true) {
            int i8 = this.K2;
            int i9 = this.J2;
            h5bVar = this.V2;
            if (i8 >= i9) {
                break;
            }
            float[] fArr2 = this.I2;
            int i10 = i8 * 3;
            if (fArr2[i10 + 2] > f49) {
                break;
            }
            this.K2 = i8 + 1;
            float f52 = f + fArr2[i10];
            float f53 = f2 + fArr2[i10 + 1];
            RectF rectF2 = this.i0;
            if (f53 >= rectF2.top && f53 <= rectF2.bottom) {
                double d = h5bVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((h5bVar.d() * 18.0f) + 8.0f) * f51;
                this.V2.i((((float) Math.cos(d)) * d2) + f52, o40.y((float) Math.sin(d), d2, 0.7f, f53), f52, f53, ((h5bVar.d() * f50) + 0.8f) * 0.26f);
            }
        }
        if (f49 >= this.H2) {
            this.D2 = false;
            arrayList.clear();
            h5bVar.R = bm.M(10.0f);
        }
    }

    public final boolean J(uxc uxcVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = uxcVar.f;
            M2 = uxcVar.g;
        } else {
            M = uxcVar.i - bm.M(14.0f);
            M2 = uxcVar.i + bm.M(4.0f);
        }
        if (M2 >= this.k3 - bm.M(2.0f)) {
            return M <= (Math.max(1.0f, this.l3) + this.k3) + ((float) bm.M(2.0f));
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = ((mwa) r6).getBackgroundImage();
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
        int i3 = cyb.X5;
        yxb yxbVar = this.b;
        int u0 = cyb.u0(i3, yxbVar);
        boolean c = dq3.c(u0);
        this.L = c;
        dq3 dq3Var = this.c;
        if (dq3Var.h != c) {
            dq3Var.h = c;
        }
        int i4 = -16777216;
        int u02 = cyb.u0(cyb.Je, yxbVar) | (-16777216);
        dq3.h(u02);
        f73 f73Var = zp3.J0;
        View view = this;
        while (true) {
            i = 0;
            if (view == null) {
                break;
            } else if (view instanceof mwa) {
                break;
            } else {
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
        if (i == 0) {
            i = -6440822;
        }
        dq3Var.g(i, u02);
        this.M = cyb.u0(cyb.Fe, yxbVar) | i2;
        boolean z = this.L;
        this.N = z ? hp2.f(0.12f, u02, -1) : zp3.x(u02, u0, z);
        W3 = this.L ? bm.M(7.0f) : 0.0f;
        this.O = cyb.p1(this.L ? 0.18f : 0.14f, this.N);
        P3 = this.N;
        this.d.setColor(this.M);
        int i5 = cyb.Ge;
        int u03 = cyb.u0(i5, yxbVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(u03);
        this.P = Color.alpha(textPaint.getColor());
        this.V0 = cyb.u0(i5, yxbVar) | i2;
        int u04 = cyb.u0(cyb.A6, yxbVar);
        TextPaint textPaint2 = this.n;
        textPaint2.setColor(u04);
        this.G.setColorFilter(new PorterDuffColorFilter(textPaint2.getColor(), PorterDuff.Mode.SRC_IN));
        this.x.setColor(u02);
        this.w.setColor(this.N);
        this.r.setColor(this.L ? -651810255 : -335544321);
        this.s.setColor(this.L ? 654311423 : 335544320);
        rm0 rm0Var = this.H;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.I;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        this.R0 = null;
        this.M0 = null;
        this.F3 = null;
        this.G3 = null;
        this.l2 = null;
        this.Y1 = null;
        textPaint.setShader(null);
        invalidate();
    }

    public final void M() {
        int i;
        int u0;
        int[] iArr;
        if (this.M0 == null) {
            int[] iArr2 = this.c.B;
            boolean z = this.L;
            yxb yxbVar = this.b;
            if (z) {
                i = cyb.Ge;
                u0 = dq3.d(cyb.u0(i, yxbVar));
            } else {
                i = cyb.Ge;
                u0 = cyb.u0(i, yxbVar);
            }
            int i2 = u0 | (-16777216);
            int e = this.L ? dq3.e(-7359233) : hp2.f(0.55f, iArr2[0], iArr2[4]);
            int e2 = this.L ? dq3.e(-7411982) : hp2.f(0.55f, iArr2[1], iArr2[4]);
            int e3 = this.L ? dq3.e(-4940545) : hp2.f(0.55f, iArr2[2], iArr2[4]);
            if (this.L) {
                int e4 = dq3.e(-7359233);
                int e5 = dq3.e(-5650177);
                iArr = new int[]{hp2.f(0.58f, i2, e4), hp2.f(0.45f, i2, e5), hp2.f(0.58f, i2, e4), hp2.f(0.45f, i2, e5)};
            } else {
                int u02 = cyb.u0(i, yxbVar);
                int alpha = Color.alpha(u02);
                int[] iArr3 = new int[4];
                iArr3[0] = e;
                iArr3[1] = e2;
                iArr3[2] = e3;
                iArr3[3] = e;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = hp2.o(hp2.f(0.12f, u02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.M0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.P = rv7.d2;
        }
        float M = bm.M(this.L ? 260.0f : 160.0f);
        Matrix matrix = this.N0;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
        this.M0.setLocalMatrix(matrix);
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, this.c1)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    public final void c() {
        int u0 = cyb.u0(cyb.Je, this.b);
        if (u0 != this.p1) {
            this.p1 = u0;
            L();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        zha zhaVar = this.a;
        float max = Math.max(0.0f, Math.min(1.0f, zhaVar != null ? zhaVar.F() : 0.0f));
        this.r1 = max;
        if (zhaVar != null) {
            fyc fycVar = (fyc) zhaVar.e;
            if (fycVar.b0 != null && Math.abs(max - fycVar.e0) >= 0.002f) {
                fycVar.e0 = max;
                if (max <= 0.002f) {
                    fycVar.b0.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    fycVar.b0.setLayerType(2, paint);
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
        RectF rectF = this.j0;
        float centerY = rectF.centerY();
        float M = rectF.left + bm.M(12.0f);
        int i = (int) M;
        sc scVar = this.G;
        scVar.setBounds(i, (int) (centerY - bm.M(12.0f)), bm.M(24.0f) + i, (int) (bm.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        scVar.setAlpha(i2);
        scVar.draw(canvas);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M + bm.M(6.0f) + bm.M(24.0f), zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.v1.isEmpty();
        Paint paint = this.w1;
        if (isEmpty) {
            this.v1.moveTo(-bm.O(3.8f), bm.O(1.9f));
            this.v1.lineTo(0.0f, -bm.O(1.9f));
            this.v1.lineTo(bm.O(3.8f), bm.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M2 = (((rectF.right - bm.M(10.0f)) - bm.M(14.0f)) - bm.M(8.0f)) - bm.M(1.0f);
        this.y1 = M2;
        int p1 = cyb.p1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.x1;
        paint2.setColor(p1);
        canvas.drawRect(M2, rectF.centerY() - bm.M(10.0f), M2 + bm.M(1.0f), rectF.centerY() + bm.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - bm.M(10.0f)) - bm.M(7.0f), rectF.centerY());
        canvas.drawPath(this.v1, paint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        if (this.L) {
            LinearGradient linearGradient = this.l2;
            Paint paint = this.p2;
            Paint paint2 = this.o2;
            Paint paint3 = this.q2;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{dq3.e(-7447553), dq3.e(-13649665), dq3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
                this.l2 = linearGradient2;
                paint2.setShader(linearGradient2);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
                this.m2 = radialGradient;
                paint.setShader(radialGradient);
                LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
                this.n2 = linearGradient3;
                paint3.setShader(linearGradient3);
                paint3.setStyle(Paint.Style.STROKE);
            }
            float f5 = (j % 5000) / 5000.0f;
            Matrix matrix = this.s2;
            matrix.setTranslate(4.0f * f5, 0.0f);
            float f6 = 2.6f * f3;
            matrix.postScale(f6, f6);
            matrix.postRotate(35.0f);
            matrix.postTranslate(f, f2);
            this.l2.setLocalMatrix(matrix);
            int i = (int) (255.0f * f4);
            paint2.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint2);
            float sin = 0.06f * f3 * ((float) Math.sin(f5 * 3.141592653589793d * 2.0d));
            float f7 = 0.62f * f3;
            matrix.setScale(1.35f * f3, f7);
            matrix.postTranslate(f + sin, f2 - f7);
            this.m2.setLocalMatrix(matrix);
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint);
            matrix.setScale(f3, f3);
            matrix.postTranslate(f, f2);
            this.n2.setLocalMatrix(matrix);
            paint3.setStrokeWidth(Math.max(1.0f, bm.O(0.8f)));
            paint3.setAlpha(i);
            canvas.drawCircle(f, f2, f3 - bm.O(0.4f), paint3);
        }
    }

    public final void g(Canvas canvas, rm0 rm0Var, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        if (rm0Var != null) {
            rm0Var.s(height);
            rm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rm0Var.setAlpha((int) (f * 255.0f));
            rm0Var.draw(canvas);
            return;
        }
        int i = this.L ? rv7.t3 : rv7.K3;
        Paint paint = this.r;
        paint.setAlpha((int) (i * f));
        canvas.drawRoundRect(rectF, height, height, paint);
    }

    public float getFieldBottomInWindow() {
        if (getVisibility() != 0 || getAlpha() < 0.05f) {
            return Float.NaN;
        }
        RectF rectF = this.i0;
        if (rectF.isEmpty() || getParent() == null) {
            return Float.NaN;
        }
        getLocationInWindow(new int[2]);
        return r1[1] + rectF.bottom;
    }

    public float getMaxTextHeight() {
        return this.s0;
    }

    public String getShownText() {
        return this.O0;
    }

    public final void h(Canvas canvas, RectF rectF, float f) {
        TextPaint textPaint;
        float f2;
        boolean z;
        if (this.T1 == null) {
            this.T1 = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
        }
        TextPaint textPaint2 = this.n;
        int color = textPaint2.getColor();
        float centerY = rectF.centerY();
        this.T1.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        float f3 = 255.0f * f;
        int i = (int) f3;
        this.T1.setAlpha(i);
        int M = (int) (rectF.left + bm.M(12.0f));
        int M2 = (int) (centerY - bm.M(9.0f));
        this.T1.setBounds(M, M2, bm.M(18.0f) + M, bm.M(18.0f) + M2);
        this.T1.draw(canvas);
        float M3 = (rectF.right - bm.M(13.0f)) - bm.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - bm.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M4 = rectF.left + bm.M(12.0f) + bm.M(18.0f) + bm.M(6.0f);
        boolean z2 = this.D1 == null && this.O1 < 0.99f;
        String str = this.C1;
        TextPaint textPaint3 = this.c2;
        if (z2) {
            f2 = 2.0f;
            if (this.X1 == null) {
                this.X1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
                textPaint3.setTypeface(textPaint2.getTypeface());
            }
            textPaint3.setTextSize(textPaint2.getTextSize());
            float measureText = textPaint2.measureText(str);
            float M5 = bm.M(36.0f);
            textPaint = textPaint3;
            float min = (Math.min(1.0f, (SystemClock.uptimeMillis() % 2200) / 1100.0f) * ((M5 * 2.0f) + measureText)) + (M4 - M5);
            Matrix matrix = this.b2;
            matrix.setScale(M5, 1.0f);
            matrix.postTranslate(min - (M5 / 2.0f), 0.0f);
            this.X1.setLocalMatrix(matrix);
            postInvalidateOnAnimation();
        } else {
            textPaint = textPaint3;
            f2 = 2.0f;
        }
        Paint.FontMetrics fontMetrics = textPaint2.getFontMetrics();
        float A = zu2.A(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z2 && this.L) {
            if (this.Y1 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = hp2.f(0.4f, color2, dq3.e(-7359233));
                z = z2;
                this.Y1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, hp2.f(0.28f, color2, dq3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z = z2;
            }
            float M6 = bm.M(200.0f);
            Matrix matrix2 = this.Z1;
            matrix2.setScale(M6, 1.0f);
            matrix2.postTranslate((((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M6) + M4, 0.0f);
            this.Y1.setLocalMatrix(matrix2);
            Typeface typeface = textPaint2.getTypeface();
            TextPaint textPaint4 = this.a2;
            textPaint4.setTypeface(typeface);
            textPaint4.setTextSize(textPaint2.getTextSize());
            textPaint4.setShader(this.Y1);
            textPaint4.setAlpha((int) ((1.0f - this.O1) * 0.62f * f3));
            canvas.drawText(str, M4, A, textPaint4);
            float f5 = this.O1;
            if (f5 > 0.01f && this.D1 != null) {
                textPaint2.setAlpha((int) (f5 * f3));
                canvas.drawText(this.H1, M4, A, textPaint2);
            }
        } else {
            z = z2;
            textPaint2.setAlpha((int) j4c.f(this.O1, 0.5f, 0.5f, f3));
            String str2 = this.H1;
            if (str2 == null) {
                str2 = str;
            }
            canvas.drawText(str2, M4, A, textPaint2);
        }
        if (z && SystemClock.uptimeMillis() % 2200 < 1100) {
            TextPaint textPaint5 = textPaint;
            textPaint5.setShader(this.X1);
            textPaint5.setAlpha((int) ((1.0f - this.O1) * f3 * 0.55f));
            canvas.drawText(str, M4, A, textPaint5);
        }
        textPaint2.setAlpha(alpha);
        canvas.restore();
        boolean isEmpty = this.v1.isEmpty();
        Paint paint = this.w1;
        if (isEmpty) {
            this.v1.moveTo(-bm.O(3.8f), bm.O(1.9f));
            this.v1.lineTo(0.0f, -bm.O(1.9f));
            this.v1.lineTo(bm.O(3.8f), bm.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        paint.setColor(color);
        paint.setAlpha(i);
        canvas.save();
        canvas.translate(M3, centerY);
        canvas.drawPath(this.v1, paint);
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float f4;
        float f5;
        this.O1 = a(this.O1, this.D1 != null ? 1.0f : 0.0f, f2, 0.09f);
        this.H1 = this.D1;
        String str = this.G1;
        int i = this.W1;
        RectF rectF = this.i0;
        TextPaint textPaint = this.n;
        if (str != null) {
            f3 = 6.0f;
            f4 = 22.0f;
            if (textPaint.measureText(this.D1) + bm.M(6.0f) + bm.M(18.0f) + bm.M(12.0f) + bm.M(8.0f) + bm.M(8.0f) + bm.M(13.0f) > (rectF.right - (((rectF.left + bm.M(2.0f)) + i) + bm.M(8.0f))) - ((this.S || !z) ? 0.0f : (textPaint.measureText(hi6.M0(2131745274, null)) + (bm.M(8.0f) + (bm.M(22.0f) + (bm.M(12.0f) + bm.M(8.0f))))) + bm.M(16.0f))) {
                this.H1 = this.G1;
            }
        } else {
            f3 = 6.0f;
            f4 = 22.0f;
        }
        String str2 = this.H1;
        if (str2 == null) {
            str2 = this.C1;
        }
        float measureText = textPaint.measureText(str2);
        float f6 = this.N1;
        if (f6 > 0.0f) {
            measureText = a(f6, measureText, f2, 0.11f);
        }
        this.N1 = measureText;
        float M = bm.M(36.0f);
        float M2 = rectF.top - bm.M(8.0f);
        float f7 = this.I1;
        float z2 = j4c.z(f7, 2.0f, 3.0f, f7 * f7);
        int color = textPaint.getColor();
        float M3 = rectF.left + bm.M(2.0f);
        float f8 = M2 - M;
        RectF rectF2 = this.R1;
        rectF2.set(M3, f8, i + M3, M2);
        rm0 rm0Var = this.e2;
        zha zhaVar = this.a;
        if (rm0Var == null) {
            this.e2 = zhaVar.j(this);
        }
        canvas.save();
        float f9 = 1.0f - z2;
        canvas.translate(0.0f, bm.M(f3) * f9);
        float f10 = (z2 * 0.1f) + 0.9f;
        float z3 = j4c.z(this.K1, 0.06f, 1.0f, f10);
        canvas.scale(z3, z3, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.e2, rectF2, f);
        Drawable drawable = this.U1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
            this.U1 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        this.U1.setAlpha((int) (f * 255.0f));
        int centerX = (int) rectF2.centerX();
        int centerY = (int) rectF2.centerY();
        int M4 = bm.M(18.5f);
        float f11 = M4 / 2.0f;
        float f12 = centerX - f11;
        float f13 = centerY - f11;
        this.U1.setBounds(Math.round(f12), Math.round(f13), Math.round(f12) + M4, Math.round(f13) + M4);
        float O = bm.O(0.05f);
        int i2 = 0;
        while (i2 < 4) {
            canvas.save();
            canvas.translate(i2 == 0 ? -O : i2 == 1 ? O : 0.0f, i2 == 2 ? -O : i2 == 3 ? O : 0.0f);
            this.U1.draw(canvas);
            canvas.restore();
            i2++;
        }
        canvas.restore();
        float M5 = rectF2.right + bm.M(8.0f);
        float s = s() + M5;
        RectF rectF3 = this.Q1;
        rectF3.set(M5, f8, s, M2);
        if (this.P1) {
            s = rectF2.right;
        } else if (this.s1) {
            s = Math.max(s, this.t1.right);
        }
        float max = Math.max(0.0f, 1.0f - (this.W * 2.0f));
        if (max < 0.01f && !this.P1) {
            rectF3.setEmpty();
        }
        if (!this.s1 || this.P1) {
            f5 = 0.01f;
            if (!this.P1 && max >= 0.01f) {
                float f14 = max * f;
                if (this.d2 == null) {
                    this.d2 = zhaVar.j(this);
                }
                canvas.save();
                canvas.translate(0.0f, bm.M(f3) * f9);
                float z4 = j4c.z(this.J1, 0.04f, 1.0f, f10);
                canvas.scale(z4, z4, rectF3.left + bm.M(18.0f), rectF3.bottom);
                if (!this.o1) {
                    g(canvas, this.d2, rectF3, f14);
                    h(canvas, rectF3, f14);
                }
                canvas.restore();
            }
        } else {
            f5 = 0.01f;
            float w = ds1.w(this.W, 0.5f, 1.0f, 0.0f);
            if (w > 0.0f) {
                canvas.save();
                canvas.clipPath(this.u1);
                h(canvas, rectF3, j4c.z(w, 2.0f, 3.0f, f * w * w));
                canvas.restore();
            }
        }
        float a = a(this.M1, z ? 1.0f : 0.0f, f2, 0.06f);
        this.M1 = a;
        RectF rectF4 = this.S1;
        if (a <= f5 || this.L3) {
            if (this.L3) {
                return;
            }
            rectF4.setEmpty();
            return;
        }
        String M0 = hi6.M0(2131745274, null);
        float M6 = s + bm.M(8.0f);
        if (this.W > 0.0f) {
            RectF rectF5 = this.j0;
            if (!rectF5.isEmpty()) {
                this.h2 = ((bm.M(36.0f) + bm.M(f3)) * this.y2) + rectF5.right + bm.M(8.0f);
                this.i2 = rectF5.bottom;
            } else if (!this.z1 || Float.isNaN(this.h2)) {
                this.h2 = rectF2.right + bm.M(8.0f);
                this.i2 = M2;
            }
            float f15 = this.W;
            float z5 = j4c.z(f15, 2.0f, 3.0f, f15 * f15);
            M6 = io4.z(this.h2, M6, z5, M6);
            M2 = io4.z(this.i2, M2, z5, M2);
        } else {
            this.h2 = Float.NaN;
        }
        rectF4.set(M6, M2 - M, D() + M6, M2);
        if (this.f2 == null) {
            this.f2 = zhaVar.j(this);
        }
        float f16 = this.M1;
        float z6 = j4c.z(f16, 2.0f, 3.0f, f16 * f16);
        float f17 = f16 * f;
        canvas.save();
        float z7 = j4c.z(this.L1, 0.04f, 1.0f, (z6 * 0.4f) + 0.6f);
        canvas.scale(z7, z7, rectF4.left, rectF4.centerY());
        g(canvas, this.f2, rectF4, f17);
        Drawable drawable2 = this.V1;
        if (drawable2 == null) {
            drawable2 = getContext().getResources().getDrawable(R.drawable.voice_field_send_text).mutate();
            this.V1 = drawable2;
        }
        drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (f17 * 255.0f);
        this.V1.setAlpha(i3);
        int M7 = (int) (rectF4.left + bm.M(12.0f));
        int centerY2 = (int) (rectF4.centerY() - bm.M(11.0f));
        this.V1.setBounds(M7, centerY2, bm.M(f4) + M7, bm.M(f4) + centerY2);
        this.V1.draw(canvas);
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i3);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(M0, rectF4.left + bm.M(12.0f) + bm.M(f4) + bm.M(8.0f), zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
        textPaint.setAlpha(alpha);
        canvas.restore();
    }

    public final void j(Canvas canvas, float f) {
        float f2;
        float f3;
        float M;
        float f4 = this.W;
        float M2 = bm.M(36.0f);
        String M0 = hi6.M0(this.u2 ? 2131744884 : 2131744885, null);
        float m = m();
        RectF rectF = this.i0;
        float M3 = rectF.left + bm.M(2.0f);
        float M4 = rectF.top - bm.M(8.0f);
        zha zhaVar = this.a;
        boolean J = zhaVar.J();
        int i = this.W1;
        if (J) {
            float M5 = i + M3 + bm.M(8.0f);
            f2 = 2.0f;
            if (D() + m() + ((!this.v2 || this.u2) ? 0 : bm.M(36.0f) + bm.M(6.0f)) + bm.M(8.0f) + M5 <= rectF.right - bm.M(56.0f)) {
                M3 = M5;
                M = 0.0f;
            } else {
                M = bm.M(8.0f) + M2;
            }
            if (Float.isNaN(this.A1)) {
                this.A1 = M3;
                this.B1 = M;
            } else if (this.S) {
                this.A1 = a(this.A1, M3, 0.016f, 0.07f);
                this.B1 = a(this.B1, M, 0.016f, 0.07f);
                if (Math.abs(this.A1 - M3) > 0.5f || Math.abs(this.B1 - M) > 0.5f) {
                    postInvalidateOnAnimation();
                }
            }
            if (this.W < 0.01f) {
                this.A1 = Float.NaN;
            }
            if (!Float.isNaN(this.A1)) {
                M3 = this.A1;
            }
            if (!Float.isNaN(this.A1)) {
                M = this.B1;
            }
            M4 -= M;
        } else {
            f2 = 2.0f;
        }
        RectF rectF2 = this.j0;
        rectF2.set(M3, M4 - M2, M3 + m, M4);
        if (!zhaVar.J() || this.P1 || this.o1) {
            f3 = 0.04f;
        } else {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + bm.M(f2)) + i) + bm.M(8.0f))) < 1.0f && Math.abs(M4 - (rectF.top - bm.M(8.0f))) < 1.0f) {
                this.s1 = true;
                float z = j4c.z(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * z) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.t1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.c0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + bm.M(18.0f), rectF2.bottom);
                rm0 rm0Var = this.I;
                if (rm0Var == null) {
                    rm0Var = zhaVar.j(this);
                    this.I = rm0Var;
                }
                g(canvas, rm0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.u1.rewind();
                    this.u1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.u1);
                    e(canvas, M0, j4c.z(max, 2.0f, 3.0f, f * max * max));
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
        boolean z2 = this.S;
        RectF rectF4 = this.l0;
        if (z2) {
            float f11 = rectF2.left;
            float f12 = rectF2.bottom;
            rectF4.set(f11, f12 - sin, max2 + f11, f12);
        } else {
            float width = rectF2.width();
            float z3 = j4c.z(f4, 2.0f, 3.0f, f4 * f4);
            float f13 = f * z3;
            float f14 = (z3 * 0.1f) + 0.9f;
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            float f15 = (width * f14) / 2.0f;
            float f16 = (M2 * f14) / 2.0f;
            rectF4.set(centerX - f15, centerY - f16, centerX + f15, centerY + f16);
            min2 = f13;
            max3 = min2;
        }
        float f17 = 1.0f - (this.c0 * f3);
        canvas.save();
        canvas.scale(f17, f17, rectF2.left + bm.M(18.0f), rectF2.bottom);
        float height = rectF4.height() / 2.0f;
        if (this.I != null) {
            if (Math.abs(this.K - height) > 0.5f) {
                this.K = height;
                this.I.s(height);
            }
            this.I.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            this.I.setAlpha((int) (min2 * 255.0f));
            this.I.draw(canvas);
        } else {
            int i2 = this.L ? rv7.t3 : rv7.K3;
            Paint paint = this.r;
            paint.setAlpha((int) (i2 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint);
            int i3 = this.L ? 38 : 20;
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
        float a = a(this.y2, (!this.v2 || this.u2) ? 0.0f : 1.0f, 0.016f, 0.06f);
        this.y2 = a;
        RectF rectF = this.A2;
        if (a < 0.01f) {
            rectF.setEmpty();
            return;
        }
        Drawable drawable = this.B2;
        zha zhaVar = this.a;
        if (drawable == null) {
            this.B2 = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
            rm0 j = zhaVar.j(this);
            this.C2 = j;
            if (j != null) {
                j.s(bm.M(18.0f));
            }
        }
        float M = bm.M(36.0f);
        RectF rectF2 = this.j0;
        rectF.set(rectF2.right + bm.M(6.0f), rectF2.top, rectF2.right + bm.M(6.0f) + M, rectF2.top + M);
        float g = zu2.g(this.W, 0.62f, 0.38f, 1.0f, 0.0f);
        float f2 = this.y2;
        float f3 = f * f2 * g;
        if (f3 >= 0.01f) {
            float y = (1.0f - (this.z2 * 0.06f)) * o40.y(f2, 0.3f, g, 0.7f);
            canvas.save();
            canvas.scale(y, y, rectF.centerX(), rectF.centerY());
            rm0 rm0Var = this.C2;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.C2.setAlpha((int) (255.0f * f3));
                this.C2.draw(canvas);
            } else {
                int i = this.L ? rv7.t3 : rv7.K3;
                Paint paint = this.r;
                paint.setAlpha((int) (i * f3));
                float f4 = M / 2.0f;
                canvas.drawRoundRect(rectF, f4, f4, paint);
            }
            ((fyc) zhaVar.e).b.getClass();
            this.B2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = bm.M(24.0f) / 2.0f;
            this.B2.setBounds((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
            this.B2.setAlpha((int) (Color.alpha(r0) * f3));
            this.B2.draw(canvas);
            canvas.restore();
            float f5 = this.y2;
            if (f5 <= 0.01f || f5 >= 0.99f) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.r2;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float f5 = j4c.f(f4, 0.3f, 0.7f, bm.O(8.5f));
        RectF rectF = this.t2;
        rectF.set(f - f5, f2 - f5, f + f5, f2 + f5);
        long j2 = j - this.k2;
        float f6 = ((j2 % 1400) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f6);
        float z = j4c.z(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f6 - 1.0f);
        float f7 = ((j2 / 1400) % 18) * 220.0f;
        float z2 = (j4c.z(max, 2.0f, 3.0f, max * max) * 220.0f) + f7;
        canvas.drawArc(rectF, (((((j2 % 6000) / 6000.0f) * 360.0f) * 5.0f) + z2) % 360.0f, (((z * 220.0f) + f7) + 30.0f) - z2, false, paint);
    }

    public final float m() {
        return this.n.measureText(hi6.M0(this.u2 ? 2131744884 : 2131744885, null)) + bm.M(6.0f) + bm.M(24.0f) + bm.M(12.0f) + bm.M(12.0f) + bm.M(1.0f) + bm.M(8.0f) + bm.M(14.0f) + bm.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((txc) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(uxc uxcVar, ArrayList arrayList, int i) {
        if (arrayList == null || i >= arrayList.size()) {
            return;
        }
        float[] fArr = (float[]) arrayList.get(i);
        if (Float.isNaN(fArr[0])) {
            return;
        }
        float f = fArr[1] - this.j3;
        float f2 = uxcVar.e;
        float f3 = f - f2;
        uxcVar.d = fArr[0] - this.i3;
        uxcVar.e = f2 + f3;
        uxcVar.f += f3;
        uxcVar.g += f3;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x03a7, code lost:
    
        if ((r8 - r73.e1) >= 34) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0ffd, code lost:
    
        if (java.lang.Math.abs(r7.k1 - (r7.l1 ? 1.0f : 0.0f)) <= 0.01f) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x103f, code lost:
    
        if (java.lang.Math.abs(r7.M1 - (r12 ? 1.0f : 0.0f)) <= 0.01f) goto L588;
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
    /* JADX WARN: Removed duplicated region for block: B:297:0x0e7d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0e9e  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0eaf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0ed1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0eec  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0f01  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0f13  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0f23  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0f7c  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0fb1  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0f60  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0f16  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0f04  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0ef2  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0ea1  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0e93  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x045d  */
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
        float d;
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
        zha zhaVar;
        boolean z2;
        float f19;
        vxc vxcVar;
        h5b h5bVar;
        boolean z3;
        float f20;
        vxc vxcVar2;
        zha zhaVar2;
        float f21;
        boolean z4;
        float f22;
        float f23;
        float f24;
        float f25;
        long j6;
        Canvas canvas3;
        int i;
        float f26;
        float f27;
        boolean z5;
        float f28;
        int i2;
        int i3;
        float f29;
        TextPaint textPaint4;
        float f30;
        float f31;
        float f32;
        TextPaint textPaint5;
        Canvas canvas4;
        TextPaint textPaint6;
        Canvas canvas5;
        float f33;
        int i4;
        int i5;
        StaticLayout staticLayout;
        float M;
        float f34;
        float M2;
        float f35;
        float f36;
        Canvas canvas6;
        float f37;
        float f38;
        ArrayList arrayList3;
        int save;
        float a2;
        float interpolation;
        c();
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.f0 == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis - r2) / 1000.0f);
        this.f0 = uptimeMillis;
        T3 = uptimeMillis;
        U3 = this.N;
        V3 = this.M;
        boolean z6 = this.Q;
        float f39 = this.V;
        float w = z6 ? d37.w(min, 0.3f, f39, 1.0f) : ds1.w(min, 0.26f, f39, 0.0f);
        this.V = w;
        boolean z7 = this.Q;
        byte b = 0;
        zha zhaVar3 = this.a;
        if (!z7 && w <= 0.0f) {
            zhaVar3.V(Float.NaN, 0.0f);
            this.f0 = 0L;
            this.m0 = false;
            post(new rxc(this, b));
            return;
        }
        boolean z8 = this.S;
        float f40 = this.W;
        this.W = z8 ? d37.w(min, 0.32f, f40, 1.0f) : ds1.w(min, 0.2f, f40, 0.0f);
        this.a0 = a(this.a0, (this.R && this.Q) ? 1.0f : 0.0f, min, 0.14f);
        float f41 = this.u2 ? 0.55f : this.T;
        float f42 = this.U;
        this.U = a(f42, f41, min, f41 > f42 ? 0.12f : 0.4f);
        this.b0 = a(this.b0, this.e0 == 0 ? 1.0f : 0.0f, min, 0.05f);
        float f43 = this.c0;
        int i6 = this.e0;
        this.c0 = a(f43, (i6 == 1 || i6 == 4) ? 1.0f : 0.0f, min, 0.05f);
        this.z2 = a(this.z2, this.e0 == 5 ? 1.0f : 0.0f, min, 0.05f);
        this.d0 = a(this.d0, this.e0 == 2 ? 1.0f : 0.0f, min, 0.05f);
        boolean z9 = zhaVar3.B() >= 0.0f;
        float M3 = bm.M(16.0f);
        boolean z10 = this.S;
        float f44 = O3;
        float M4 = M3 + ((!z10 || (!z9 && this.O0.isEmpty()) || !zhaVar3.i()) ? 0.0f : (((N3 * 2.0f) + f44) + bm.M(8.0f)) - bm.M(16.0f));
        boolean z11 = this.S;
        RectF rectF4 = this.h0;
        boolean C = zhaVar3.C(rectF4, z11);
        boolean z12 = this.m0;
        if (C) {
            if (!z12) {
                float f45 = rectF4.left;
                this.x0 = f45;
                this.n0 = f45;
                float f46 = rectF4.right;
                this.y0 = f46;
                this.o0 = f46;
                this.p0 = rectF4.bottom;
                this.z0 = M4;
                this.t0 = M4;
                this.A0 = 0L;
            }
            if (Math.abs(rectF4.left - this.x0) > 1.0f || Math.abs(rectF4.right - this.y0) > 1.0f || Math.abs(M4 - this.z0) > 1.0f) {
                this.u0 = this.n0;
                this.v0 = this.o0;
                this.w0 = this.t0;
                this.x0 = rectF4.left;
                this.y0 = rectF4.right;
                this.z0 = M4;
                this.A0 = uptimeMillis;
            }
            j = 0;
            float min2 = this.A0 == 0 ? 1.0f : Math.min(1.0f, (uptimeMillis - r10) / 320.0f);
            float pow = 1.0f - ((float) Math.pow(1.0f - min2, 3.0d));
            float f47 = this.u0;
            float f48 = this.x0;
            this.n0 = io4.z(f48, f47, pow, f47);
            float f49 = this.v0;
            float f50 = this.y0;
            this.o0 = io4.z(f50, f49, pow, f49);
            float f51 = this.w0;
            float f52 = this.z0;
            this.t0 = io4.z(f52, f51, pow, f51);
            if (min2 >= 1.0f) {
                this.n0 = f48;
                this.o0 = f50;
                this.t0 = f52;
            }
            this.q1 = Math.abs(rectF4.bottom - this.p0) > 0.5f;
            this.p0 = rectF4.bottom;
        } else {
            j = 0;
            if (!z12) {
                postInvalidateOnAnimation();
                return;
            }
        }
        float G = zhaVar3.G();
        TextPaint textPaint7 = this.d;
        float abs = Math.abs(textPaint7.getTextSize() - G);
        TextPaint textPaint8 = this.e;
        if (abs > 0.5f) {
            textPaint7.setTextSize(G);
            textPaint8.setTextSize(G);
            this.R0 = null;
            this.c1 = 0;
        }
        boolean z13 = zhaVar3.B() >= 0.0f;
        boolean z14 = z13 || !this.O0.isEmpty();
        float f53 = this.W;
        float z15 = j4c.z(f53, 2.0f, 3.0f, f53 * f53);
        float M5 = bm.M(16.0f);
        float f54 = this.t0;
        float f55 = ((this.y0 - this.x0) - M5) - this.z0;
        long j7 = this.A0;
        boolean z16 = j7 == j || uptimeMillis - j7 >= 320;
        if (this.S || !z16 || uptimeMillis - this.C0 <= 250) {
            f = f55;
        } else {
            f = f55;
            this.B0 = f;
        }
        float M6 = bm.M(40.0f);
        float f56 = this.B0;
        if (f56 > 0.0f) {
            f2 = z15;
            f = Math.min(f56, f + (this.S ? 0 : bm.M(400.0f)));
        } else {
            f2 = z15;
        }
        int max2 = (int) Math.max(M6, f);
        if (Math.abs(max2 - this.c1) > 1) {
            this.c1 = max2;
            this.R0 = null;
            C();
        }
        StaticLayout staticLayout2 = this.R0;
        TextPaint textPaint9 = this.f;
        if (staticLayout2 == null) {
            this.R0 = b(hi6.L0(2131744873), textPaint8);
            int u0 = cyb.u0(cyb.Ge, this.b);
            textPaint9.setTextSize(textPaint8.getTextSize());
            if (this.L) {
                u0 = hp2.f(0.3f, dq3.d(u0) | (-16777216), dq3.e(-7359233));
            }
            textPaint9.setColor(u0);
            this.h = Color.alpha(textPaint9.getColor());
            this.S0 = b(hi6.L0(2131744867), textPaint9);
        }
        float height = this.R0.getHeight();
        float f57 = height * 6.0f;
        this.s0 = f57;
        float B = zu2.B(bm.M(44.0f), height, 2.0f, bm.M(6.0f));
        float B2 = zhaVar3.B();
        if (B2 >= 0.0f) {
            f3 = Math.max(height, B2);
        } else {
            f3 = this.P0 != null ? r3.getHeight() : height;
        }
        float min3 = Math.min(f3, f57);
        float max3 = Math.max(bm.M(44.0f), (B * 2.0f) + min3);
        float f58 = f3;
        if (this.m0) {
            float f59 = this.E0;
            if (f59 >= 0.0f) {
                if (Math.abs(max3 - f59) > 0.5f) {
                    if (Math.abs(max3 - this.d1) > 0.5f) {
                        this.d1 = max3;
                        this.e1 = uptimeMillis;
                    }
                    boolean z17 = this.X2;
                    if (z17 || this.D2) {
                        f4 = min3;
                    } else {
                        f4 = min3;
                    }
                    this.D0 = this.q0;
                    this.E0 = max3;
                    this.F0 = z17 ? Math.max(uptimeMillis, this.Z2) : this.D2 ? this.G2 : uptimeMillis;
                    this.F2 = !this.X2 && this.D2;
                    this.d1 = -1.0f;
                } else {
                    f4 = min3;
                    this.d1 = -1.0f;
                }
                if (this.E0 < 0.0f) {
                    j2 = uptimeMillis;
                    float d2 = d37.d(j2 - this.F0, this.X2 ? this.a3 : 320L, 1.0f, 0.0f);
                    if (this.F2) {
                        textPaint = textPaint7;
                        float f60 = (j2 - this.F0) / 1000.0f;
                        f5 = max3;
                        interpolation = this.S2.getInterpolation(zu2.g(f60, 0.08f, 0.4f, 1.0f, 0.0f));
                        if (f60 >= 0.48000002f) {
                            this.F2 = false;
                        }
                    } else {
                        f5 = max3;
                        textPaint = textPaint7;
                        interpolation = this.X2 ? Y3.getInterpolation(d2) : 1.0f - ((float) Math.pow(1.0f - d2, 3.0d));
                    }
                    float f61 = this.D0;
                    this.q0 = io4.z(this.E0, f61, interpolation, f61);
                } else {
                    f5 = max3;
                    j2 = uptimeMillis;
                    textPaint = textPaint7;
                }
                this.m0 = true;
                this.J0 = Math.max(0.0f, f58 - f4);
                if (!Float.isNaN(this.G0) && !this.K0 && this.G0 >= this.J0 - bm.M(4.0f)) {
                    this.G0 = Float.NaN;
                }
                boolean isNaN = Float.isNaN(this.G0);
                float f62 = this.J0;
                float max4 = !isNaN ? f62 : Math.max(0.0f, Math.min(f62, this.G0));
                if (this.K0) {
                    f6 = min;
                    a = a(this.r0, max4, f6, 0.12f);
                } else {
                    a = max4;
                    f6 = min;
                }
                this.r0 = a;
                float f63 = this.n0;
                float f64 = this.p0;
                float f65 = f64 - this.q0;
                float f66 = this.o0;
                RectF rectF5 = this.i0;
                rectF5.set(f63, f65, f66, f64);
                float min4 = Math.min(bm.M(22.0f), this.q0 / 2.0f);
                float f67 = this.V;
                float f68 = max4;
                float z18 = j4c.z(f67, 2.0f, 3.0f, f67 * f67);
                this.I3 = a(this.I3, (this.Q || !zhaVar3.N()) ? 0.0f : 1.0f, f6, 0.04f);
                float f69 = !this.Q ? z18 : z18 * z18;
                canvas.save();
                float f70 = f69;
                float z19 = j4c.z(this.d0, 0.015f, 1.0f, (z18 * 0.06f) + 0.94f);
                if (this.Q) {
                    f7 = 0.08f;
                    canvas.scale((z18 * 0.08f) + 0.92f, (z18 * 0.65f) + 0.35f, rectF5.centerX(), rectF5.bottom);
                } else {
                    canvas.translate(0.0f, (1.0f - z18) * bm.M(10.0f));
                    canvas.scale(z19, z19, rectF5.left + bm.M(24.0f), rectF5.bottom);
                    f7 = 0.08f;
                }
                if (this.H == null) {
                    if (Math.abs(this.J - min4) > 0.5f) {
                        this.J = min4;
                        this.H.s(min4);
                    }
                    textPaint2 = textPaint9;
                    this.H.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    this.H.setAlpha((int) (f70 * 255.0f));
                    this.H.draw(canvas);
                } else {
                    textPaint2 = textPaint9;
                    int i7 = this.L ? rv7.t3 : rv7.K3;
                    Paint paint = this.r;
                    paint.setAlpha((int) (i7 * f70));
                    canvas.drawRoundRect(rectF5, min4, min4, paint);
                    int i8 = this.L ? 38 : 20;
                    Paint paint2 = this.s;
                    paint2.setAlpha((int) (i8 * f70));
                    canvas.drawRoundRect(rectF5, min4, min4, paint2);
                }
                this.x2 = a(this.x2, !this.u2 ? 1.0f : 0.0f, f6, 0.12f);
                if (!this.X2 || this.Y2) {
                    long j8 = this.Z2 + ((long) (this.a3 * 0.87f));
                    d = d37.d(j2 - j8, 580.0f, 1.0f, 0.0f);
                    float f71 = this.b3;
                    float max5 = j2 >= j8 ? Math.max(f71, Math.min(1.0f, (f6 / 0.12f) + f71)) : Math.min(f71, 1.0f - X3.getInterpolation(d));
                    this.b3 = max5;
                    if (d >= 1.0f) {
                        this.b3 = 0.0f;
                        this.Y2 = false;
                        max5 = 0.0f;
                    }
                    f8 = max5;
                } else {
                    f8 = a(this.b3, 0.0f, f6, 0.18f);
                    this.b3 = f8;
                }
                max = Math.max(this.a0, Math.max(this.x2, f8) * 0.85f) * f70;
                if (!this.L || this.a0 >= 0.5f) {
                    if (this.X2) {
                        j3 = j2;
                        if (this.Y2) {
                            f9 = 1.0f;
                        }
                    } else {
                        j3 = j2;
                        float A = A(j3);
                        this.Y2 = true;
                        f9 = A;
                    }
                    if (max > 0.002f) {
                        dq3 dq3Var = this.c;
                        dq3Var.i();
                        dq3Var.H = d37.z(1.0f, this.a0, Math.max(this.x2, this.b3), 1.0f);
                        f10 = f7;
                        f11 = f5;
                        f12 = f2;
                        rectF2 = rectF4;
                        f13 = f70;
                        textPaint3 = textPaint2;
                        f15 = 0.4f;
                        j4 = j3;
                        f16 = f57;
                        f17 = f4;
                        f14 = 0.06f;
                        this.c.b(min4, max, f9, this.U, canvas, rectF5);
                        rectF = rectF5;
                    } else {
                        rectF = rectF5;
                        f10 = f7;
                        f11 = f5;
                        f12 = f2;
                        rectF2 = rectF4;
                        f13 = f70;
                        textPaint3 = textPaint2;
                        f14 = 0.06f;
                        f15 = 0.4f;
                        j4 = j3;
                        f16 = f57;
                        f17 = f4;
                    }
                    float f72 = rectF.left + M5;
                    zhaVar3.X(f72, rectF.top + B, Math.min(rectF.right - f54, this.c1 + f72), rectF.bottom - B);
                    boolean i9 = zhaVar3.i();
                    boolean O = zha.O();
                    this.T0 = a(this.T0, (!this.S && z14 && i9) ? 1.0f : 0.0f, f6, f14);
                    this.U0 = a(this.U0, O ? 1.0f : 0.0f, f6, 0.05f);
                    float min5 = Math.min(1.0f, this.T0) * 0.65f;
                    float f73 = this.U0;
                    float f74 = 1.0f - ((1.0f - ((3.0f - (f73 * 2.0f)) * (f73 * f73))) * min5);
                    zhaVar3.W(f74);
                    arrayList = this.i1;
                    if (!z13 || this.K3) {
                        rectF3 = rectF;
                        arrayList2 = arrayList;
                        f18 = z18;
                        z = z13;
                        j5 = j4;
                        canvas2 = canvas;
                        zhaVar = zhaVar3;
                        z2 = z14;
                        f19 = f13;
                        vxcVar = this;
                    } else {
                        if (f74 < 0.995f) {
                            arrayList2 = arrayList;
                            rectF3 = rectF;
                            canvas3 = canvas;
                            i = canvas3.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, (int) (f74 * 255.0f), 31);
                        } else {
                            rectF3 = rectF;
                            arrayList2 = arrayList;
                            canvas3 = canvas;
                            i = -1;
                        }
                        canvas3.save();
                        canvas3.clipRect(rectF3.left, rectF3.top + bm.M(2.0f), rectF3.right, rectF3.bottom - bm.M(2.0f));
                        float f75 = this.J0;
                        float f76 = this.r0;
                        float f77 = f75 - f76;
                        boolean z20 = f76 > 1.0f || f77 > 1.0f;
                        int saveLayer = z20 ? canvas3.saveLayer(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, null) : -1;
                        float f78 = rectF3.left + M5;
                        float f79 = rectF3.top + B;
                        float f80 = this.r0;
                        float f81 = f79 - f80;
                        this.i3 = f78;
                        this.j3 = f81;
                        this.k3 = f80;
                        this.l3 = f17;
                        if (this.Q0 != null) {
                            f26 = 1.0f;
                            f27 = Math.min(1.0f, (j4 - this.b1) / 220.0f);
                        } else {
                            f26 = 1.0f;
                            f27 = 1.0f;
                        }
                        if (this.Q0 == null || f27 < f26) {
                            z5 = false;
                        } else {
                            this.Q0 = null;
                            z5 = false;
                            this.g1 = false;
                        }
                        boolean z21 = (this.Q0 == null || this.g1) ? z5 : true;
                        if (!z21 || f27 >= 0.5f) {
                            f28 = f81;
                            i2 = saveLayer;
                            i3 = i;
                            f29 = f17;
                            f18 = z18;
                            textPaint4 = textPaint;
                            f30 = f13;
                            f31 = f78;
                            f32 = f27;
                            textPaint5 = textPaint8;
                        } else {
                            int i10 = i;
                            float f82 = f13;
                            float z22 = j4c.z(f27, 2.0f, 1.0f, f82);
                            if (z22 > 0.005f) {
                                f28 = f81;
                                int i11 = (int) (z22 * 255.0f);
                                f30 = f82;
                                f29 = f17;
                                i3 = i10;
                                i2 = saveLayer;
                                f32 = f27;
                                f18 = z18;
                                textPaint5 = textPaint8;
                                f31 = f78;
                                canvas4 = canvas;
                                int saveLayerAlpha = canvas4.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, i11, 31);
                                canvas4.translate(f31, (rectF3.top + B) - Math.max(0.0f, this.Q0.getHeight() - f16));
                                textPaint4 = textPaint;
                                textPaint4.setAlpha(rv7.d4);
                                this.Q0.draw(canvas4);
                                canvas4.restoreToCount(saveLayerAlpha);
                                if (this.P0 != null) {
                                    z = z13;
                                    j5 = j4;
                                    ArrayList arrayList4 = arrayList2;
                                    zhaVar = zhaVar3;
                                    z2 = z14;
                                    float f83 = f28;
                                    float f84 = f31;
                                    textPaint6 = textPaint4;
                                    Canvas canvas7 = canvas4;
                                    M();
                                    if (this.W < 1.0f) {
                                        if (this.F1 == null) {
                                            oy oyVar = new oy(this, textPaint5.getTextSize());
                                            this.F1 = oyVar;
                                            String str = this.E1;
                                            if (str == null) {
                                                str = hi6.L0(2131744873);
                                            }
                                            oyVar.i(str, false);
                                        }
                                        oy oyVar2 = this.F1;
                                        ((gn) oyVar2.d).d(oyVar2.b);
                                        arrayList2 = arrayList4;
                                        f28 = f83;
                                        f33 = f84;
                                        f19 = f30;
                                        vxcVar = this;
                                        canvas5 = canvas;
                                        this.F1.d(canvas5, f84 + bm.M(4.0f), f84 + this.c1, (height / 2.0f) + rectF3.top + B, textPaint5.getTextSize(), textPaint5.getColor() | (-16777216), textPaint5.getShader(), (int) ((1.0f - this.W) * this.P * f30));
                                    } else {
                                        canvas5 = canvas7;
                                        arrayList2 = arrayList4;
                                        f28 = f83;
                                        f33 = f84;
                                        f19 = f30;
                                        vxcVar = this;
                                    }
                                    float f85 = vxcVar.W;
                                    if (f85 > 0.0f && vxcVar.S0 != null) {
                                        textPaint3.setAlpha((int) (vxcVar.h * f19 * f85 * (vxcVar.L ? 0.8f : 1.0f)));
                                        canvas5.save();
                                        canvas5.translate(f33 + bm.M(4.0f), rectF3.top + B);
                                        vxcVar.S0.draw(canvas5);
                                        canvas5.restore();
                                    }
                                } else if (this.D2) {
                                    float f86 = this.E0;
                                    Canvas canvas8 = canvas4;
                                    float f87 = f31;
                                    long j9 = j4;
                                    float f88 = f30;
                                    H(f87, f86 >= 0.0f ? ((this.p0 - f86) + B) - f68 : f28, f88, j9, canvas8);
                                    f33 = f87;
                                    textPaint6 = textPaint4;
                                    zhaVar = zhaVar3;
                                    z = z13;
                                    z2 = z14;
                                    canvas5 = canvas;
                                    vxcVar = this;
                                    f19 = f88;
                                    j5 = j9;
                                } else {
                                    float f89 = f31;
                                    long j10 = j4;
                                    if (this.X2) {
                                        textPaint6 = textPaint4;
                                        float f90 = f30;
                                        canvas5 = canvas;
                                        w(canvas5, j10, f89, f28, f90, rectF3.top + B, f29);
                                        f33 = f89;
                                        zhaVar = zhaVar3;
                                        z = z13;
                                        z2 = z14;
                                        vxcVar = this;
                                        j5 = j10;
                                        f19 = f90;
                                    } else {
                                        textPaint6 = textPaint4;
                                        if (!z21) {
                                            f36 = f30;
                                        } else if (f32 >= 0.5f) {
                                            f36 = Math.min(1.0f, (f32 - 0.5f) * 2.0f) * f30;
                                        } else {
                                            f33 = f89;
                                            zhaVar = zhaVar3;
                                            z = z13;
                                            z2 = z14;
                                            f19 = f30;
                                            i4 = rv7.d4;
                                            canvas5 = canvas;
                                            j5 = j10;
                                            vxcVar = this;
                                            textPaint6.setAlpha(i4);
                                            if (vxcVar.a0 > 0.01f && vxcVar.P0 != null) {
                                                float min6 = Math.min(1.0f, ((((float) Math.cos(((j5 - vxcVar.g0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * vxcVar.a0 * f19;
                                                staticLayout = vxcVar.P0;
                                                if (staticLayout == null) {
                                                    M = vxcVar.P0.getLineRight(staticLayout.getLineCount() - 1) + f33 + bm.M(2.0f);
                                                    float lineTop = f28 + vxcVar.P0.getLineTop(r2) + bm.M(2.0f);
                                                    float lineBottom = (f28 + vxcVar.P0.getLineBottom(r2)) - bm.M(2.0f);
                                                    if (M > rectF3.right - bm.M(10.0f)) {
                                                        M = rectF3.right - bm.M(10.0f);
                                                    }
                                                    M2 = lineBottom;
                                                    f35 = lineTop;
                                                    f34 = 2.0f;
                                                } else {
                                                    M = f33 + bm.M(1.0f);
                                                    f34 = 2.0f;
                                                    float M7 = bm.M(2.0f) + ((rectF3.bottom - B) - height);
                                                    M2 = (rectF3.bottom - B) - bm.M(2.0f);
                                                    f35 = M7;
                                                }
                                                vxcVar.w.setAlpha((int) (min6 * 255.0f));
                                                canvas5.drawRoundRect(M, f35, bm.O(f34) + M, M2, bm.M(1.0f), bm.M(1.0f), vxcVar.w);
                                            }
                                            if (z20) {
                                                canvas2 = canvas;
                                            } else {
                                                LinearGradient linearGradient = vxcVar.F;
                                                Paint paint3 = vxcVar.y;
                                                if (linearGradient == null) {
                                                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
                                                    vxcVar.F = linearGradient2;
                                                    paint3.setShader(linearGradient2);
                                                }
                                                float M8 = bm.M(18.0f);
                                                Matrix matrix = vxcVar.E;
                                                float f91 = 1.0f;
                                                matrix.setScale(1.0f, M8);
                                                matrix.postTranslate(0.0f, rectF3.top + bm.M(2.0f));
                                                vxcVar.F.setLocalMatrix(matrix);
                                                float f92 = vxcVar.r0;
                                                if (f92 > 1.0f) {
                                                    paint3.setAlpha((int) (Math.min(1.0f, f92 / bm.M(8.0f)) * 255.0f));
                                                    float f93 = rectF3.left;
                                                    float f94 = rectF3.top;
                                                    canvas.drawRect(f93, f94, rectF3.right, bm.M(2.0f) + f94 + M8, paint3);
                                                    f91 = 1.0f;
                                                }
                                                if (f77 > f91) {
                                                    matrix.setScale(f91, -M8);
                                                    matrix.postTranslate(0.0f, rectF3.bottom - bm.M(2.0f));
                                                    vxcVar.F.setLocalMatrix(matrix);
                                                    paint3.setAlpha((int) (Math.min(f91, f77 / bm.M(8.0f)) * 255.0f));
                                                    canvas.drawRect(rectF3.left, (rectF3.bottom - bm.M(2.0f)) - M8, rectF3.right, rectF3.bottom, paint3);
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
                                        if (f36 > 0.005f) {
                                            if (!z21 || f36 >= f30) {
                                                canvas6 = canvas;
                                                zhaVar = zhaVar3;
                                                z = z13;
                                                z2 = z14;
                                                f37 = f28;
                                                f38 = f89;
                                                j5 = j10;
                                                save = canvas6.save();
                                            } else {
                                                canvas6 = canvas;
                                                z = z13;
                                                j5 = j10;
                                                zhaVar = zhaVar3;
                                                z2 = z14;
                                                f37 = f28;
                                                f38 = f89;
                                                save = canvas6.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) (f36 * 255.0f), 31);
                                            }
                                            canvas6.translate(f38, f37);
                                            F(j5);
                                            if (arrayList2.isEmpty()) {
                                                a2 = 0.0f;
                                            } else {
                                                a2 = a(this.k1, this.l1 ? 1.0f : 0.0f, f6, 0.1f);
                                            }
                                            this.k1 = a2;
                                            if (!arrayList2.isEmpty()) {
                                                int i12 = this.O;
                                                Paint paint4 = this.j1;
                                                paint4.setColor(i12);
                                                paint4.setAlpha((int) (Color.alpha(this.O) * f36 * this.k1));
                                                int size = arrayList2.size();
                                                int i13 = 0;
                                                while (i13 < size) {
                                                    Object obj = arrayList2.get(i13);
                                                    i13++;
                                                    int i14 = size;
                                                    float f95 = S3;
                                                    canvas6.drawRoundRect((RectF) obj, f95, f95, paint4);
                                                    size = i14;
                                                }
                                            }
                                            arrayList3 = arrayList2;
                                            textPaint6.setAlpha(z21 ? rv7.d4 : (int) (f30 * 255.0f));
                                            this.P0.draw(canvas6);
                                            StaticLayout staticLayout3 = this.Q0;
                                            if (staticLayout3 != null && this.g1 && staticLayout3.getText().length() == this.P0.getText().length()) {
                                                float f96 = f30 * 255.0f;
                                                textPaint6.setAlpha((int) ((1.0f - j4c.z(f32, 2.0f, 3.0f, f32 * f32)) * f96));
                                                this.Q0.draw(canvas6);
                                                textPaint6.setAlpha((int) f96);
                                            }
                                            textPaint6.setShader(null);
                                            canvas6.restoreToCount(save);
                                        } else {
                                            canvas6 = canvas;
                                            zhaVar = zhaVar3;
                                            z = z13;
                                            z2 = z14;
                                            f37 = f28;
                                            f38 = f89;
                                            j5 = j10;
                                            arrayList3 = arrayList2;
                                        }
                                        canvas5 = canvas6;
                                        arrayList2 = arrayList3;
                                        f28 = f37;
                                        f33 = f38;
                                        f19 = f30;
                                        i4 = rv7.d4;
                                        vxcVar = this;
                                        textPaint6.setAlpha(i4);
                                        if (vxcVar.a0 > 0.01f) {
                                            float min62 = Math.min(1.0f, ((((float) Math.cos(((j5 - vxcVar.g0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * vxcVar.a0 * f19;
                                            staticLayout = vxcVar.P0;
                                            if (staticLayout == null) {
                                            }
                                            vxcVar.w.setAlpha((int) (min62 * 255.0f));
                                            canvas5.drawRoundRect(M, f35, bm.O(f34) + M, M2, bm.M(1.0f), bm.M(1.0f), vxcVar.w);
                                        }
                                        if (z20) {
                                        }
                                        canvas2.restore();
                                        i5 = i3;
                                        if (i5 >= 0) {
                                        }
                                    }
                                }
                                i4 = rv7.d4;
                                textPaint6.setAlpha(i4);
                                if (vxcVar.a0 > 0.01f) {
                                }
                                if (z20) {
                                }
                                canvas2.restore();
                                i5 = i3;
                                if (i5 >= 0) {
                                }
                            } else {
                                f28 = f81;
                                i2 = saveLayer;
                                f30 = f82;
                                f29 = f17;
                                textPaint5 = textPaint8;
                                textPaint4 = textPaint;
                                i3 = i10;
                                f32 = f27;
                                f18 = z18;
                                f31 = f78;
                            }
                        }
                        canvas4 = canvas;
                        if (this.P0 != null) {
                        }
                        i4 = rv7.d4;
                        textPaint6.setAlpha(i4);
                        if (vxcVar.a0 > 0.01f) {
                        }
                        if (z20) {
                        }
                        canvas2.restore();
                        i5 = i3;
                        if (i5 >= 0) {
                        }
                    }
                    h5bVar = vxcVar.V2;
                    if (h5bVar.E > 0) {
                        h5bVar.b(canvas2, f19);
                    }
                    if (vxcVar.X2 || !vxcVar.x3) {
                        z3 = vxcVar.u2;
                        if (z3 && vxcVar.j2 < 0.01f) {
                            vxcVar.k2 = j5;
                        }
                        vxcVar.j2 = a(vxcVar.j2, z3 ? 1.0f : 0.0f, f6, 0.09f);
                    } else {
                        float f97 = vxcVar.v3;
                        vxcVar.j2 = 1.0f - Math.max(0.0f, Math.min(1.0f, (((j5 - vxcVar.Z2) / 1000.0f) - f97) / Math.max(0.12f, vxcVar.w3 - f97)));
                    }
                    f20 = vxcVar.W;
                    RectF rectF6 = vxcVar.k0;
                    if (f20 > 0.0f) {
                        float f98 = vxcVar.T0;
                        if (f98 > 0.01f) {
                            float min7 = Math.min(f20, f98);
                            float z23 = j4c.z(min7, 2.0f, 3.0f, min7 * min7);
                            float f99 = rectF3.right - f44;
                            float f100 = N3;
                            float f101 = f99 - f100;
                            float f102 = (rectF3.bottom - f44) - f100;
                            rectF6.set(f101 - f100, f102 - f100, f101 + f100, f102 + f100);
                            float f103 = (1.0f - (vxcVar.b0 * f10)) * ((z23 * f15) + 0.6f);
                            canvas2.save();
                            canvas2.scale(f103, f103, f101, f102);
                            float f104 = vxcVar.j2;
                            float f105 = vxcVar.U0;
                            float z24 = j4c.z(f105, 2.0f, 3.0f, f105 * f105);
                            float f106 = (1.0f - f104) * z23 * f19;
                            if (z24 < 1.0f) {
                                Paint.Style style = Paint.Style.STROKE;
                                Paint paint5 = vxcVar.W0;
                                paint5.setStyle(style);
                                paint5.setStrokeWidth(bm.O(1.2f));
                                paint5.setColor(vxcVar.V0);
                                paint5.setAlpha((int) (127.5f * f106 * (1.0f - z24)));
                                canvas2.drawCircle(f101, f102, f100 - bm.O(0.6f), paint5);
                            }
                            if (z24 > 0.0f) {
                                float f107 = f106 * 255.0f;
                                Paint paint6 = vxcVar.x;
                                paint6.setAlpha((int) (f107 * z24));
                                canvas2.drawCircle(f101, f102, ((z24 * 0.5f) + 0.5f) * f100, paint6);
                                boolean isEmpty = vxcVar.Y0.isEmpty();
                                PathMeasure pathMeasure = vxcVar.a1;
                                Paint paint7 = vxcVar.X0;
                                if (isEmpty) {
                                    f24 = f100;
                                    f25 = f104;
                                    vxcVar.Y0.moveTo(-bm.O(4.6f), bm.O(f15));
                                    vxcVar.Y0.lineTo(-bm.O(1.5f), bm.O(3.4f));
                                    vxcVar.Y0.lineTo(bm.O(4.8f), -bm.O(3.1f));
                                    pathMeasure.setPath(vxcVar.Y0, false);
                                    paint7.setStyle(Paint.Style.STROKE);
                                    paint7.setStrokeWidth(bm.O(1.9f));
                                    paint7.setStrokeCap(Paint.Cap.ROUND);
                                    paint7.setStrokeJoin(Paint.Join.ROUND);
                                    paint7.setColor(-1);
                                } else {
                                    f24 = f100;
                                    f25 = f104;
                                }
                                vxcVar.Z0.rewind();
                                j6 = j5;
                                pathMeasure.getSegment(0.0f, Math.max(0.0f, Math.min(1.0f, (vxcVar.U0 - 0.3f) / 0.7f)) * pathMeasure.getLength(), vxcVar.Z0, true);
                                paint7.setAlpha((int) f107);
                                canvas2.save();
                                canvas2.translate(f101, f102);
                                canvas2.scale(1.45f, 1.45f);
                                canvas2.drawPath(vxcVar.Z0, paint7);
                                canvas2.restore();
                            } else {
                                f24 = f100;
                                f25 = f104;
                                j6 = j5;
                            }
                            if (f25 > 0.01f) {
                                float f108 = f25 * z23 * f19;
                                vxc vxcVar3 = vxcVar;
                                long j11 = j6;
                                vxcVar3.f(canvas2, f101, f102, f24, f108, j11);
                                vxcVar3.l(canvas2, f101, f102, f108, f25, j11);
                                vxcVar2 = vxcVar3;
                            } else {
                                vxcVar2 = vxcVar;
                            }
                            canvas2.restore();
                            canvas2.restore();
                            if (vxcVar2.W <= 0.0f) {
                                zhaVar2 = zhaVar;
                                zhaVar2.V((rectF3.top - bm.M(8.0f)) - bm.M(18.0f), f12);
                            } else {
                                zhaVar2 = zhaVar;
                                zhaVar2.V(Float.NaN, 0.0f);
                            }
                            zhaVar2.U(!vxcVar2.Q ? 1.0f : f18 * f18);
                            vxcVar2.s1 = false;
                            if (vxcVar2.W > 0.0f || !z2 || vxcVar2.z1 || !zhaVar2.I()) {
                                vxcVar2.j0.setEmpty();
                            } else {
                                vxcVar2.j(canvas2, f19 * vxcVar2.n1);
                                vxcVar2.k(canvas2, f19);
                            }
                            vxcVar2.I1 = a(vxcVar2.I1, (vxcVar2.Q || !zhaVar2.J()) ? 0.0f : 1.0f, f6, 0.1f);
                            vxcVar2.J1 = a(vxcVar2.J1, vxcVar2.e0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                            vxcVar2.K1 = a(vxcVar2.K1, vxcVar2.e0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                            vxcVar2.L1 = a(vxcVar2.L1, vxcVar2.e0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                            f21 = vxcVar2.I1;
                            if (f21 <= 0.01f) {
                                z4 = z2;
                                vxcVar2.i(f19 * f21, f6, canvas2, z4);
                                oq3.b(canvas, vxcVar2.g2, bm.M(2.0f) + rectF3.left, ((rectF3.top - bm.M(8.0f)) - bm.M(36.0f)) - bm.M(8.0f), vxcVar2.n.getColor(), vxcVar2.L, f19 * vxcVar2.I1);
                                f22 = 0.0f;
                            } else {
                                z4 = z2;
                                vxcVar2.Q1.setEmpty();
                                vxcVar2.R1.setEmpty();
                                vxcVar2.S1.setEmpty();
                                f22 = 0.0f;
                                vxcVar2.M1 = 0.0f;
                            }
                            if (vxcVar2.V >= 1.0f && vxcVar2.Q && vxcVar2.a0 <= 0.01f) {
                                f23 = vxcVar2.W;
                                if ((f23 > f22 || f23 >= 1.0f) && !vxcVar2.n() && vxcVar2.Q0 == null) {
                                    if (Math.abs(vxcVar2.T0 - ((!vxcVar2.S && z4 && i9) ? 1.0f : 0.0f)) <= 0.01f) {
                                        if (Math.abs(vxcVar2.U0 - (O ? 1.0f : 0.0f)) <= 0.01f && !z && vxcVar2.x2 <= 0.01f && !vxcVar2.X2 && !vxcVar2.Y2 && !vxcVar2.D2 && vxcVar2.b3 <= 0.01f && vxcVar2.j2 <= 0.01f && h5bVar.E <= 0) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            if (Math.abs(vxcVar2.I1 - ((vxcVar2.Q && zhaVar2.J()) ? 1.0f : 0.0f)) <= 0.01f && vxcVar2.J1 <= 0.01f && vxcVar2.K1 <= 0.01f && vxcVar2.L1 <= 0.01f) {
                                                if (vxcVar2.I1 > 0.01f) {
                                                }
                                                if (Math.abs(vxcVar2.I3 - ((vxcVar2.Q && zhaVar2.N()) ? 1.0f : 0.0f)) <= 0.01f && !vxcVar2.q1 && Math.abs(vxcVar2.r1 - zhaVar2.F()) <= 0.002f && ((vxcVar2.r1 <= 0.0f || !zhaVar2.N()) && Math.abs(vxcVar2.q0 - f11) <= 0.5f && Math.abs(vxcVar2.r0 - f68) <= 0.5f)) {
                                                    RectF rectF7 = rectF2;
                                                    if (Math.abs(vxcVar2.n0 - rectF7.left) <= 0.5f && Math.abs(vxcVar2.o0 - rectF7.right) <= 0.5f && Math.abs(vxcVar2.p0 - rectF7.bottom) <= 0.5f && vxcVar2.b0 <= 0.01f && vxcVar2.c0 <= 0.01f && vxcVar2.d0 <= 0.01f && vxcVar2.e0 < 0) {
                                                        vxcVar2.f0 = j;
                                                        vxcVar2.postInvalidateDelayed(120L);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            vxcVar2.postInvalidateOnAnimation();
                        }
                    }
                    vxcVar2 = vxcVar;
                    rectF6.setEmpty();
                    canvas2.restore();
                    if (vxcVar2.W <= 0.0f) {
                    }
                    zhaVar2.U(!vxcVar2.Q ? 1.0f : f18 * f18);
                    vxcVar2.s1 = false;
                    if (vxcVar2.W > 0.0f) {
                    }
                    vxcVar2.j0.setEmpty();
                    vxcVar2.I1 = a(vxcVar2.I1, (vxcVar2.Q || !zhaVar2.J()) ? 0.0f : 1.0f, f6, 0.1f);
                    vxcVar2.J1 = a(vxcVar2.J1, vxcVar2.e0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                    vxcVar2.K1 = a(vxcVar2.K1, vxcVar2.e0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                    vxcVar2.L1 = a(vxcVar2.L1, vxcVar2.e0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                    f21 = vxcVar2.I1;
                    if (f21 <= 0.01f) {
                    }
                    if (vxcVar2.V >= 1.0f) {
                        f23 = vxcVar2.W;
                        if (f23 > f22) {
                        }
                        if (Math.abs(vxcVar2.T0 - ((!vxcVar2.S && z4 && i9) ? 1.0f : 0.0f)) <= 0.01f) {
                        }
                    }
                    vxcVar2.postInvalidateOnAnimation();
                }
                this.Y2 = false;
                j3 = j2;
                f9 = -1.0f;
                if (max > 0.002f) {
                }
                float f722 = rectF.left + M5;
                zhaVar3.X(f722, rectF.top + B, Math.min(rectF.right - f54, this.c1 + f722), rectF.bottom - B);
                boolean i92 = zhaVar3.i();
                boolean O2 = zha.O();
                this.T0 = a(this.T0, (!this.S && z14 && i92) ? 1.0f : 0.0f, f6, f14);
                this.U0 = a(this.U0, O2 ? 1.0f : 0.0f, f6, 0.05f);
                float min52 = Math.min(1.0f, this.T0) * 0.65f;
                float f732 = this.U0;
                float f742 = 1.0f - ((1.0f - ((3.0f - (f732 * 2.0f)) * (f732 * f732))) * min52);
                zhaVar3.W(f742);
                arrayList = this.i1;
                if (z13) {
                }
                rectF3 = rectF;
                arrayList2 = arrayList;
                f18 = z18;
                z = z13;
                j5 = j4;
                canvas2 = canvas;
                zhaVar = zhaVar3;
                z2 = z14;
                f19 = f13;
                vxcVar = this;
                h5bVar = vxcVar.V2;
                if (h5bVar.E > 0) {
                }
                if (vxcVar.X2) {
                }
                z3 = vxcVar.u2;
                if (z3) {
                    vxcVar.k2 = j5;
                }
                vxcVar.j2 = a(vxcVar.j2, z3 ? 1.0f : 0.0f, f6, 0.09f);
                f20 = vxcVar.W;
                RectF rectF62 = vxcVar.k0;
                if (f20 > 0.0f) {
                }
                vxcVar2 = vxcVar;
                rectF62.setEmpty();
                canvas2.restore();
                if (vxcVar2.W <= 0.0f) {
                }
                zhaVar2.U(!vxcVar2.Q ? 1.0f : f18 * f18);
                vxcVar2.s1 = false;
                if (vxcVar2.W > 0.0f) {
                }
                vxcVar2.j0.setEmpty();
                vxcVar2.I1 = a(vxcVar2.I1, (vxcVar2.Q || !zhaVar2.J()) ? 0.0f : 1.0f, f6, 0.1f);
                vxcVar2.J1 = a(vxcVar2.J1, vxcVar2.e0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
                vxcVar2.K1 = a(vxcVar2.K1, vxcVar2.e0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
                vxcVar2.L1 = a(vxcVar2.L1, vxcVar2.e0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
                f21 = vxcVar2.I1;
                if (f21 <= 0.01f) {
                }
                if (vxcVar2.V >= 1.0f) {
                }
                vxcVar2.postInvalidateOnAnimation();
            }
        }
        f4 = min3;
        this.E0 = max3;
        this.D0 = max3;
        this.q0 = max3;
        this.d1 = -1.0f;
        if (this.E0 < 0.0f) {
        }
        this.m0 = true;
        this.J0 = Math.max(0.0f, f58 - f4);
        if (!Float.isNaN(this.G0)) {
            this.G0 = Float.NaN;
        }
        boolean isNaN2 = Float.isNaN(this.G0);
        float f622 = this.J0;
        if (!isNaN2) {
        }
        if (this.K0) {
        }
        this.r0 = a;
        float f632 = this.n0;
        float f642 = this.p0;
        float f652 = f642 - this.q0;
        float f662 = this.o0;
        RectF rectF52 = this.i0;
        rectF52.set(f632, f652, f662, f642);
        float min42 = Math.min(bm.M(22.0f), this.q0 / 2.0f);
        float f672 = this.V;
        float f682 = max4;
        float z182 = j4c.z(f672, 2.0f, 3.0f, f672 * f672);
        this.I3 = a(this.I3, (this.Q || !zhaVar3.N()) ? 0.0f : 1.0f, f6, 0.04f);
        if (!this.Q) {
        }
        canvas.save();
        float f702 = f69;
        float z192 = j4c.z(this.d0, 0.015f, 1.0f, (z182 * 0.06f) + 0.94f);
        if (this.Q) {
        }
        if (this.H == null) {
        }
        this.x2 = a(this.x2, !this.u2 ? 1.0f : 0.0f, f6, 0.12f);
        if (this.X2) {
        }
        long j82 = this.Z2 + ((long) (this.a3 * 0.87f));
        d = d37.d(j2 - j82, 580.0f, 1.0f, 0.0f);
        float f712 = this.b3;
        float max52 = j2 >= j82 ? Math.max(f712, Math.min(1.0f, (f6 / 0.12f) + f712)) : Math.min(f712, 1.0f - X3.getInterpolation(d));
        this.b3 = max52;
        if (d >= 1.0f) {
        }
        f8 = max52;
        max = Math.max(this.a0, Math.max(this.x2, f8) * 0.85f) * f702;
        if (this.L) {
        }
        if (this.X2) {
        }
        if (max > 0.002f) {
        }
        float f7222 = rectF.left + M5;
        zhaVar3.X(f7222, rectF.top + B, Math.min(rectF.right - f54, this.c1 + f7222), rectF.bottom - B);
        boolean i922 = zhaVar3.i();
        boolean O22 = zha.O();
        this.T0 = a(this.T0, (!this.S && z14 && i922) ? 1.0f : 0.0f, f6, f14);
        this.U0 = a(this.U0, O22 ? 1.0f : 0.0f, f6, 0.05f);
        float min522 = Math.min(1.0f, this.T0) * 0.65f;
        float f7322 = this.U0;
        float f7422 = 1.0f - ((1.0f - ((3.0f - (f7322 * 2.0f)) * (f7322 * f7322))) * min522);
        zhaVar3.W(f7422);
        arrayList = this.i1;
        if (z13) {
        }
        rectF3 = rectF;
        arrayList2 = arrayList;
        f18 = z182;
        z = z13;
        j5 = j4;
        canvas2 = canvas;
        zhaVar = zhaVar3;
        z2 = z14;
        f19 = f13;
        vxcVar = this;
        h5bVar = vxcVar.V2;
        if (h5bVar.E > 0) {
        }
        if (vxcVar.X2) {
        }
        z3 = vxcVar.u2;
        if (z3) {
        }
        vxcVar.j2 = a(vxcVar.j2, z3 ? 1.0f : 0.0f, f6, 0.09f);
        f20 = vxcVar.W;
        RectF rectF622 = vxcVar.k0;
        if (f20 > 0.0f) {
        }
        vxcVar2 = vxcVar;
        rectF622.setEmpty();
        canvas2.restore();
        if (vxcVar2.W <= 0.0f) {
        }
        zhaVar2.U(!vxcVar2.Q ? 1.0f : f18 * f18);
        vxcVar2.s1 = false;
        if (vxcVar2.W > 0.0f) {
        }
        vxcVar2.j0.setEmpty();
        vxcVar2.I1 = a(vxcVar2.I1, (vxcVar2.Q || !zhaVar2.J()) ? 0.0f : 1.0f, f6, 0.1f);
        vxcVar2.J1 = a(vxcVar2.J1, vxcVar2.e0 != 6 ? 1.0f : 0.0f, f6, 0.05f);
        vxcVar2.K1 = a(vxcVar2.K1, vxcVar2.e0 != 7 ? 1.0f : 0.0f, f6, 0.05f);
        vxcVar2.L1 = a(vxcVar2.L1, vxcVar2.e0 != 8 ? 1.0f : 0.0f, f6, 0.05f);
        f21 = vxcVar2.I1;
        if (f21 <= 0.01f) {
        }
        if (vxcVar2.V >= 1.0f) {
        }
        vxcVar2.postInvalidateOnAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        rxc rxcVar = this.J3;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 0;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                removeCallbacks(rxcVar);
                int i = this.e0;
                if (i == 3) {
                    i = 2;
                }
                this.e0 = -1;
                if (this.K0) {
                    this.K0 = false;
                    invalidate();
                    return true;
                }
                invalidate();
                if (i >= 0 && p(motionEvent.getX(), motionEvent.getY()) == i) {
                    performHapticFeedback(3);
                    zha zhaVar = this.a;
                    if (i == 0) {
                        zhaVar.getClass();
                        lj7.e1().edit().putBoolean("voice_field_save_text", !lj7.e1().getBoolean("voice_field_save_text", true)).apply();
                        vxc vxcVar = ((fyc) zhaVar.e).O;
                        if (vxcVar != null) {
                            vxcVar.invalidate();
                            return true;
                        }
                    } else {
                        if (i == 1) {
                            fyc fycVar = (fyc) zhaVar.e;
                            c cVar = fycVar.b;
                            gw1 gw1Var = cVar.a.E3;
                            if (gw1Var != null && gw1Var.z()) {
                                return true;
                            }
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.U7;
                            ArrayList N = chatActivityEnterView.C0().N();
                            fycVar.n(N.isEmpty() ? vo3.c : N.get(0));
                            return true;
                        }
                        if (i == 4) {
                            fyc fycVar2 = (fyc) zhaVar.e;
                            if (fycVar2.O != null && !fycVar2.n.trim().isEmpty()) {
                                c cVar2 = fycVar2.b;
                                vxc vxcVar2 = fycVar2.O;
                                hp9 hp9Var = new hp9(zhaVar, (byte) 28);
                                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                                mwa mwaVar = chatActivityEnterView2.b2;
                                RectF rectF = new RectF();
                                rectF.set(vxcVar2.j0);
                                if (!rectF.isEmpty() && mwaVar != null) {
                                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                    mwaVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    lz1 lz1Var = new lz1(chatActivityEnterView2.getContext(), vxcVar2, (byte) 1);
                                    frameLayout.addView(lz1Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                    frameLayout.post(new zf7((Object) cVar2, (Object) vxcVar2, (Object) frameLayout, (Object) lz1Var, (Object) rectF, (Object) hp9Var, (byte) 8));
                                    return true;
                                }
                            }
                        } else if (i == 5) {
                            fyc fycVar3 = (fyc) zhaVar.e;
                            if (fycVar3.l0 != null && !fycVar3.n0) {
                                bg4.b("VoiceLive: field: back to the text before the style");
                                if (fycVar3.m0) {
                                    fycVar3.j0 = fycVar3.l0;
                                    fycVar3.k0 = fycVar3.b().size();
                                } else {
                                    fycVar3.j0 = null;
                                }
                                fycVar3.l0 = null;
                                vxc vxcVar3 = fycVar3.O;
                                if (vxcVar3 != null) {
                                    vxcVar3.setRevertShown(false);
                                    fycVar3.O.setRebuildNext(true);
                                }
                                fycVar3.r();
                                vxc vxcVar4 = fycVar3.O;
                                if (vxcVar4 != null) {
                                    vxcVar4.setRebuildNext(false);
                                    return true;
                                }
                            }
                        } else if (i == 6) {
                            fyc fycVar4 = (fyc) zhaVar.e;
                            if (fycVar4.O != null && ((b = fycVar4.c) == 2 || b == 4)) {
                                String[] R = DictationAsr.R();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(hi6.M0(2131744896, null));
                                boolean B = DictationAsr.B();
                                int i3 = B ? 0 : -1;
                                for (int i4 = 0; i4 < R.length; i4++) {
                                    arrayList.add(zp3.t(R[i4]));
                                    if (!B && i3 < 0 && DictationAsr.F(R[i4])) {
                                        i3 = i4 + 1;
                                    }
                                }
                                zxc zxcVar = new zxc(fycVar4, R, b4);
                                c cVar3 = fycVar4.b;
                                vxc vxcVar5 = fycVar4.O;
                                ArrayList z = fyc.z(R, B, zxcVar);
                                ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                                mwa mwaVar2 = chatActivityEnterView3.b2;
                                RectF rectF2 = new RectF();
                                rectF2.set(vxcVar5.Q1);
                                if (!rectF2.isEmpty() && mwaVar2 != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                    mwaVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                    lz1 lz1Var2 = new lz1(chatActivityEnterView3.getContext(), vxcVar5, (byte) 0);
                                    frameLayout2.addView(lz1Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                    frameLayout2.post(new gz1(cVar3, vxcVar5, frameLayout2, lz1Var2, rectF2, arrayList, z, i3, zxcVar));
                                    return true;
                                }
                            }
                        } else if (i == 7) {
                            fyc fycVar5 = (fyc) zhaVar.e;
                            c cVar4 = fycVar5.b;
                            byte b5 = fycVar5.c;
                            if (b5 == 4) {
                                fycVar5.v();
                                gw1 gw1Var2 = cVar4.a.E3;
                                if (gw1Var2 != null) {
                                    gw1Var2.presentFragment(new lya());
                                    return true;
                                }
                            } else if (b5 == 2) {
                                cVar4.e();
                                bm.g3(new wxc(fycVar5, b2), 300L);
                                return true;
                            }
                        } else if (i == 8) {
                            fyc fycVar6 = (fyc) zhaVar.e;
                            String trim = fycVar6.n.trim();
                            if (!trim.isEmpty()) {
                                bg4.b("VoiceLive: field: send " + trim.length() + " chars as text");
                                fycVar6.j("field send", true);
                                ChatActivityEnterView chatActivityEnterView4 = fycVar6.b.a;
                                int i5 = ChatActivityEnterView.U7;
                                chatActivityEnterView4.K2(trim, new vw1(chatActivityEnterView4, (byte) 21));
                                return true;
                            }
                        } else {
                            fyc fycVar7 = (fyc) zhaVar.e;
                            c cVar5 = fycVar7.b;
                            if (fycVar7.O != null && fycVar7.c != 0) {
                                ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                                ChatActivityEnterView chatActivityEnterView6 = cVar5.a;
                                mwa mwaVar3 = chatActivityEnterView5.b2;
                                if (mwaVar3 != null) {
                                    n7 n7Var = fycVar7.b0;
                                    if (n7Var != null) {
                                        n7Var.requestFocus();
                                        bm.H3(fycVar7.b0);
                                        return true;
                                    }
                                    yxb yxbVar = chatActivityEnterView5.K4;
                                    n7 n7Var2 = new n7((byte) 10, fycVar7.a, fycVar7);
                                    n7Var2.setBackground(null);
                                    n7Var2.setPadding(0, 0, 0, 0);
                                    n7Var2.setIncludeFontPadding(false);
                                    az1 az1Var = chatActivityEnterView6.F0;
                                    n7Var2.setTextSize(0, az1Var != null ? az1Var.getTextSize() : bm.M(18.0f));
                                    n7Var2.setTextColor(cyb.u0(cyb.Fe, yxbVar));
                                    int i6 = cyb.He;
                                    int i7 = ChatActivityEnterView.U7;
                                    n7Var2.setCursorColor(chatActivityEnterView6.I0(i6) | (-16777216));
                                    ezb.C(n7Var2, cyb.fg, yxbVar);
                                    ezb.l(n7Var2, 36, cyb.gg, yxbVar);
                                    n7Var2.setCursorSize(bm.M(20.0f));
                                    n7Var2.setCursorWidth(2.0f);
                                    n7Var2.setGravity(51);
                                    n7Var2.setVerticalFadingEdgeEnabled(true);
                                    n7Var2.setFadingEdgeLength(bm.M(18.0f));
                                    n7Var2.setInputType(147457);
                                    n7Var2.setImeOptions(TLObject.FLAG_28);
                                    n7Var2.setText(fycVar7.n);
                                    n7Var2.setSelection(n7Var2.length());
                                    int size = fycVar7.b().size();
                                    fycVar7.g0 = size;
                                    fycVar7.c0 = size;
                                    fycVar7.d0 = n7Var2.length();
                                    fycVar7.f0 = "";
                                    n7Var2.addTextChangedListener(new pm6(fycVar7, (byte) 26));
                                    mwaVar3.addView(n7Var2, fycVar7.O.getParent() == mwaVar3 ? mwaVar3.indexOfChild(fycVar7.O) + 1 : mwaVar3.getChildCount(), new FrameLayout.LayoutParams(1, 1, 51));
                                    fycVar7.b0 = n7Var2;
                                    n7Var2.requestFocus();
                                    bm.g3(new xxc(fycVar7, n7Var2, b3), 50L);
                                    StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                    sb.append(fycVar7.n.length());
                                    sb.append(" chars, recording ");
                                    sb.append(fycVar7.c == 2 ? "on" : "paused");
                                    sb.append(")");
                                    bg4.b(sb.toString());
                                    fycVar7.O.invalidate();
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 2) {
                int i8 = this.e0;
                if ((i8 == 2 || i8 == 3 || this.K0) && this.J0 > 0.0f) {
                    float y = motionEvent.getY() - this.H0;
                    if (!this.K0 && Math.abs(y) > this.L0) {
                        this.K0 = true;
                        this.H0 = motionEvent.getY();
                        this.I0 = this.r0;
                        this.e0 = -1;
                    }
                    if (this.K0) {
                        this.G0 = Math.max(0.0f, Math.min(this.J0, this.I0 - (motionEvent.getY() - this.H0)));
                        invalidate();
                        return true;
                    }
                }
                int i9 = this.e0;
                if (i9 >= 0 && i9 != 3 && p(motionEvent.getX(), motionEvent.getY()) != this.e0) {
                    removeCallbacks(rxcVar);
                    this.e0 = -1;
                    invalidate();
                    return true;
                }
            } else if (actionMasked == 3) {
                removeCallbacks(rxcVar);
                this.e0 = -1;
                this.K0 = false;
                invalidate();
                return true;
            }
            return true;
        }
        this.K0 = false;
        int p = p(motionEvent.getX(), motionEvent.getY());
        this.e0 = p;
        if (p >= 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.H0 = motionEvent.getY();
            this.I0 = this.r0;
            int i10 = this.e0;
            if (i10 != 2 || this.S) {
                b2 = i10;
            } else {
                this.e0 = 3;
            }
            if (b2 == 8 && this.S) {
                postDelayed(rxcVar, ViewConfiguration.getLongPressTimeout());
            }
            invalidate();
            return true;
        }
        return false;
    }

    public final int p(float f, float f2) {
        if (!this.Q || this.V < 0.6f || this.I3 > 0.3f) {
            return -1;
        }
        float M = bm.M(6.0f);
        if (this.I1 > 0.7f) {
            RectF rectF = this.R1;
            if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + bm.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                return 7;
            }
            if (!this.S) {
                RectF rectF2 = this.Q1;
                if (!rectF2.isEmpty() && !this.P1 && f >= rectF2.left - bm.M(4.0f) && f < rectF2.right + bm.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                    return 6;
                }
            }
            if (this.M1 > 0.7f && !this.u2 && !this.L3) {
                RectF rectF3 = this.S1;
                if (!rectF3.isEmpty() && f >= rectF3.left - bm.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                    return 8;
                }
            }
        }
        if (this.W > 0.7f && this.T0 > 0.7f && !this.u2) {
            RectF rectF4 = this.k0;
            if (!rectF4.isEmpty() && f >= rectF4.left - M && f <= rectF4.right + M && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M) {
                return 0;
            }
        }
        RectF rectF5 = this.A2;
        if (!rectF5.isEmpty() && this.y2 > 0.7f && f >= rectF5.left - M && f <= rectF5.right + M && f2 >= rectF5.top - M && f2 <= rectF5.bottom + M) {
            return 5;
        }
        boolean z = this.u2;
        RectF rectF6 = this.j0;
        if (z && !rectF6.isEmpty() && rectF6.contains(f, f2)) {
            return -1;
        }
        return (this.W <= 0.7f || rectF6.isEmpty() || f < rectF6.left - M || f > rectF6.right + M || f2 < rectF6.top - M || f2 > rectF6.bottom + M) ? this.i0.contains(f, f2) ? 2 : -1 : f >= this.y1 ? 4 : 1;
    }

    public final boolean q(uxc uxcVar) {
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(uxcVar) + 1;
        uxc uxcVar2 = indexOf < arrayList.size() ? (uxc) arrayList.get(indexOf) : null;
        return uxcVar2 == null || !uxcVar2.b || Math.abs(uxcVar2.f - uxcVar.f) >= 1.0f;
    }

    public final boolean r(uxc uxcVar) {
        ArrayList arrayList = this.P2;
        int indexOf = arrayList.indexOf(uxcVar);
        uxc uxcVar2 = indexOf > 0 ? (uxc) arrayList.get(indexOf - 1) : null;
        return uxcVar2 == null || !uxcVar2.b || Math.abs(uxcVar2.f - uxcVar.f) >= 1.0f;
    }

    public final float s() {
        float f = this.N1;
        if (f <= 0.0f) {
            String str = this.H1;
            if (str == null) {
                str = this.C1;
            }
            f = this.n.measureText(str);
        }
        return bm.M(6.0f) + bm.M(18.0f) + bm.M(12.0f) + f + bm.M(8.0f) + bm.M(8.0f) + bm.M(13.0f);
    }

    public void setBusy(boolean z) {
        if (this.u2 == z) {
            return;
        }
        this.u2 = z;
        if (z) {
            this.w2 = SystemClock.uptimeMillis();
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.g2 = strArr;
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.D1 = charSequence2;
        int lastIndexOf = (charSequence2 == null || !charSequence2.endsWith(")")) ? -1 : this.D1.lastIndexOf(" (");
        this.G1 = lastIndexOf > 0 ? this.D1.substring(0, lastIndexOf) : null;
        this.H1 = this.D1;
        invalidate();
    }

    public void setLanguageMenuUp(boolean z) {
        if (this.o1 == z) {
            return;
        }
        this.o1 = z;
        invalidate();
    }

    public void setLanguagePillAlpha(float f) {
        if (this.m1 == f) {
            return;
        }
        this.m1 = f;
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.P1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.T = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setPaused(boolean z) {
        if (this.S != z) {
            this.C0 = SystemClock.uptimeMillis();
        }
        this.S = z;
        invalidate();
    }

    public void setPillAlpha(float f) {
        if (this.n1 == f) {
            return;
        }
        this.n1 = f;
        invalidate();
    }

    public void setPillHidden(boolean z) {
        this.z1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.E1)) {
            return;
        }
        this.E1 = str;
        if (str == null) {
            str = hi6.M0(2131744873, null);
        }
        oy oyVar = this.F1;
        if (oyVar == null) {
            oy oyVar2 = new oy(this, this.e.getTextSize());
            this.F1 = oyVar2;
            oyVar2.i(str, false);
        } else {
            oyVar.i(str, true);
        }
        invalidate();
    }

    public void setRebuildNext(boolean z) {
        this.W2 = z;
    }

    public void setRevertShown(boolean z) {
        this.v2 = z;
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
            arrayList = this.P2;
            if (i >= arrayList.size()) {
                break;
            }
            uxc uxcVar = (uxc) arrayList.get(i);
            if (z) {
                i = uxcVar.b ? i + 1 : 0;
                if (i3 < 0) {
                    i3 = i;
                }
                i5 = i;
            } else {
                if (uxcVar.c) {
                }
                if (i3 < 0) {
                }
                i5 = i;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (0; i2 < arrayList.size(); i2 + 1) {
            uxc uxcVar2 = (uxc) arrayList.get(i2);
            if (z) {
                i2 = uxcVar2.b ? 0 : i2 + 1;
                if (i5 >= 0 || i2 < i5) {
                    arrayList2.add(uxcVar2);
                }
            } else {
                if (!uxcVar2.c) {
                }
                if (i5 >= 0) {
                }
                arrayList2.add(uxcVar2);
            }
        }
        for (int size = arrayList.size() - 1; size > i5 && i5 >= 0; size--) {
            ((uxc) arrayList.get(size)).m = true;
            arrayList2.add((uxc) arrayList.get(size));
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList2.get(i7);
            i7++;
            if (J((uxc) obj, z)) {
                i6++;
            }
        }
        int size3 = arrayList2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            uxc uxcVar3 = (uxc) obj2;
            uxcVar3.j = o40.B(i4, Math.max(1, i6), 0.16f, f);
            if (J(uxcVar3, z)) {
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
        this.X2 = false;
        Bitmap bitmap = this.m3;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            bitmap.recycle();
            this.m3 = null;
        }
        if (staticLayout == null || staticLayout2 == null || !this.m0 || staticLayout.getWidth() <= 0 || staticLayout.getHeight() <= 0) {
            return;
        }
        LinearGradient linearGradient = this.B3;
        Paint paint = this.A3;
        if (linearGradient == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.B3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 0, -16777216, tileMode);
            this.C3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
            this.D3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
            this.z3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        paint.setColorFilter(new PorterDuffColorFilter(dq3.e(this.L ? -7358721 : -15363160), PorterDuff.Mode.SRC_IN));
        this.e3 = this.i3;
        this.f3 = this.j3;
        this.g3 = this.k3;
        this.h3 = Math.max(1.0f, this.l3);
        try {
            int width = staticLayout.getWidth() + bm.M(4.0f);
            int height = staticLayout.getHeight() + 2;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.m3 = Bitmap.createBitmap(width, height, config);
            TextPaint textPaint = this.d;
            textPaint.setAlpha(rv7.d4);
            float f = this.e3;
            this.t3 = f - ((float) Math.floor(f));
            float f2 = this.f3;
            this.u3 = f2 - ((float) Math.floor(f2));
            Canvas canvas = new Canvas(this.m3);
            canvas.translate(this.t3, this.u3);
            F(SystemClock.uptimeMillis());
            staticLayout.draw(canvas);
            textPaint.setShader(null);
            this.x3 = this.u2;
            this.p3 = z(1100, this.m3, true);
            this.q3 = 0;
            try {
                bitmap2 = Bitmap.createBitmap(staticLayout2.getWidth() + bm.M(4.0f), Math.max(1, staticLayout2.getHeight()), config);
                staticLayout2.draw(new Canvas(bitmap2));
                this.q3 = z(1000, bitmap2, false);
            } catch (Throwable unused) {
            }
            bitmap2.recycle();
            RectF rectF = this.i0;
            float width2 = rectF.width();
            float centerY = rectF.centerY() - this.f3;
            float f3 = rectF.left;
            float f4 = this.e3;
            float f5 = centerY * 0.9f;
            this.c3 = ((f3 - (0.35f * width2)) - f4) + f5;
            this.d3 = (((width2 * 1.35f) + f3) - f4) + f5;
            this.a3 = Math.max(800L, Math.min(1200L, (Math.max(staticLayout.getLineCount(), staticLayout2.getLineCount()) * 70) + 700));
            float B = B(this.g3 * 0.9f);
            this.v3 = B;
            this.w3 = Math.max(B + 0.12f, B(((this.g3 + this.h3) * 0.9f) + staticLayout.getWidth()) + 0.06f);
            this.s3 = 0;
            this.r3 = 0;
            h5b h5bVar = this.V2;
            h5bVar.a();
            h5bVar.e(this.L);
            h5bVar.b = dq3.k(this.L);
            h5bVar.R = bm.M(10.0f);
            this.Z2 = SystemClock.uptimeMillis();
            float f6 = this.x2;
            if (f6 > 0.05f) {
                this.b3 = Math.max(this.b3, f6);
            }
            this.X2 = true;
        } catch (Throwable unused2) {
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.G || super.verifyDrawable(drawable);
    }

    public final void w(Canvas canvas, long j, float f, float f2, float f3, float f4, float f5) {
        float f6;
        h5b h5bVar;
        float f7 = (j - this.Z2) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = bm.M(22.0f);
        float f8 = -bm.M(8.0f);
        float M2 = bm.M(8.0f) + this.P0.getWidth();
        float f9 = -bm.M(40.0f);
        float M3 = bm.M(40.0f) + this.P0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M3, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.P0.draw(canvas);
        y(this.D3, x2 - bm.M(48.0f), x2);
        LinearGradient linearGradient = this.D3;
        Paint paint = this.A3;
        paint.setShader(linearGradient);
        canvas.drawRect(f8, f9, M2, M3, paint);
        y(this.C3, x2 - M, x2);
        LinearGradient linearGradient2 = this.C3;
        Paint paint2 = this.z3;
        paint2.setShader(linearGradient2);
        canvas.drawRect(f8, f9, M2, M3, paint2);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
        if (this.m3 == null || x - M >= this.d3) {
            f6 = 2.0f;
        } else {
            canvas.save();
            canvas.translate(this.e3, this.f3);
            float max = Math.max(M2, this.m3.getWidth());
            f6 = 2.0f;
            int saveLayer2 = canvas.saveLayer(f8, this.g3 - bm.M(2.0f), max, this.g3 + this.h3 + bm.M(2.0f), null);
            Paint paint3 = this.y3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.m3, -this.t3, -this.u3, paint3);
            y(this.B3, x, M + x);
            paint2.setShader(this.B3);
            canvas.drawRect(f8, f9, max, Math.max(M3, bm.M(40.0f) + this.m3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        }
        float f10 = bm.p;
        long j2 = this.a3;
        float max2 = Math.max(0.05f, Math.min(j2, j2 - (j - this.Z2)) / 1000.0f);
        while (true) {
            int i2 = this.r3;
            int i3 = this.p3;
            h5bVar = this.V2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.n3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            h5bVar.h(this.e3 + fArr[i4], this.f3 + fArr[i4 + 1], ((h5bVar.d() * 34.0f) + 10.0f) * f10, (-((h5bVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (h5bVar.d() * 0.3f) + 0.26f), 0.0f);
            this.r3++;
        }
        float f11 = f4 - f2;
        while (true) {
            int i5 = this.s3;
            if (i5 >= this.q3) {
                break;
            }
            float[] fArr2 = this.o3;
            int i6 = i5 * 3;
            if (fArr2[i6 + 2] > x) {
                break;
            }
            this.s3 = i5 + 1;
            float f12 = fArr2[i6 + 1];
            if (f12 >= f11 - bm.M(f6) && f12 <= f11 + f5 + bm.M(f6)) {
                float f13 = f + this.o3[i6];
                float f14 = f2 + f12;
                h5bVar.i((((h5bVar.d() * 16.0f) + 6.0f) * f10) + f13, ((h5bVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (h5bVar.d() * 0.08f) + 0.099999994f));
            }
        }
        if (f7 * 1000.0f >= this.a3) {
            this.X2 = false;
            Bitmap bitmap = this.m3;
            if (bitmap != null) {
                bitmap.recycle();
                this.m3 = null;
            }
        }
    }

    public final float x(float f) {
        float interpolation = Y3.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f * 1000.0f) / (this.a3 - 60.0f))));
        float f2 = this.c3;
        return io4.z(this.d3, f2, interpolation, f2);
    }

    public final void y(LinearGradient linearGradient, float f, float f2) {
        float f3 = f / 1.3453624f;
        Matrix matrix = this.E3;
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
        int max = Math.max(1, Math.round(bm.p * 0.8f));
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += max) {
            if (z) {
                float f = i3;
                float f2 = this.g3;
                float f3 = max;
                if (f >= f2 - f3) {
                    if (f > f2 + this.h3 + f3) {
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
        float[] fArr = z ? this.n3 : this.o3;
        if (fArr.length < min) {
            fArr = new float[min];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < height; i6 += max) {
            if (z) {
                float f5 = i6;
                float f6 = this.g3;
                float f7 = max;
                if (f5 >= f6 - f7) {
                    if (f5 > f6 + this.h3 + f7) {
                    }
                }
            }
            for (int i7 = 0; i7 < width; i7 += max) {
                if ((iArr[(i6 * width) + i7] >>> 24) > 90) {
                    h5b h5bVar = this.V2;
                    if (h5bVar.d() <= f4) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((h5bVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((h5bVar.d() - 0.5f) * f8) + i6;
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
        Arrays.sort(numArr, new yo3(fArr, (byte) 4));
        float[] copyOf = Arrays.copyOf(fArr, i5 * 3);
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 * 3;
            int intValue = numArr[i11].intValue() * 3;
            fArr[i12] = copyOf[intValue];
            fArr[i12 + 1] = copyOf[intValue + 1];
            fArr[i12 + 2] = copyOf[intValue + 2];
        }
        if (z) {
            this.n3 = fArr;
            return i5;
        }
        this.o3 = fArr;
        return i5;
    }
}
